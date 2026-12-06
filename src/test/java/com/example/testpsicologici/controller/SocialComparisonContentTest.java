package com.example.testpsicologici.controller;

import com.example.testpsicologici.model.PsychologicalTest;
import com.example.testpsicologici.model.TestAttempt;
import com.example.testpsicologici.model.TestResult;
import com.example.testpsicologici.service.GuideCatalogue;
import com.example.testpsicologici.service.TestCatalogue;
import com.example.testpsicologici.service.TestResultService;
import com.example.testpsicologici.service.TopicClusterCatalogue;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@SpringBootTest
class SocialComparisonContentTest {
    private static final String ID = "confronto-sociale";

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue tests;
    @Autowired private TestResultService results;
    @Autowired private GuideCatalogue guides;
    @Autowired private TopicClusterCatalogue clusters;

    @Test
    void structureSourcesAndRelatedContentAreConsistent() {
        PsychologicalTest test = tests.findById(ID);
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.title()).startsWith("Confronto sociale:");
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza", "Mai");
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly("risultati", "opinioni");
        assertThat(test.questions()).hasSize(10).extracting(question -> question.text()).doesNotHaveDuplicates();
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "risultati", "opinioni", "risultati", "opinioni", "risultati", "opinioni",
                "risultati", "opinioni", "risultati", "opinioni");
        assertThat(test.references()).hasSize(5).extracting(reference -> reference.url())
                .first().isEqualTo("https://doi.org/10.1016/j.actpsy.2026.107491");
        assertThat(test.references()).allSatisfy(reference -> assertThat(reference.contribution()).isNotBlank());
        assertThat(guides.findBySlug(ID).orElseThrow().references()).hasSize(5);
        assertThat(clusters.findByTestId(ID).orElseThrow().slug()).isEqualTo("autostima-approvazione-e-obiettivi");
        assertThat(clusters.findRelatedTestIds(ID, 3)).containsExactly("fomo", "autostima", "camaleonte-sociale");
    }

    @Test
    void profilesAndBoundariesRemainDescriptive() {
        TestResult low = analyze(1, 1);
        TestResult mixed = analyze(3, 1);
        TestResult focused = analyze(5, 1);
        TestResult broad = analyze(5, 5);
        assertThat(List.of(low, mixed, focused, broad)).extracting(result -> result.general().title())
                .doesNotHaveDuplicates();
        assertThat(low.general().title()).contains("poco riferito");
        assertThat(mixed.general().title()).contains("varia");
        assertThat(focused.general().title()).contains("un'area");
        assertThat(broad.general().title()).contains("entrambe");
        assertThat(focused.areaResults()).extracting(area -> area.percentage()).containsExactly(100, 0);
        for (TestResult result : List.of(low, mixed, focused, broad)) {
            assertThat(result.general().detail()).contains("non è validato", "editoriali", "contesto", "psicologo");
            assertThat(result.areaResults()).hasSize(2);
        }
        assertThat(analyzeWithResults(2, 2, 2, 3, 3).general().title()).contains("poco riferito");
        assertThat(analyzeWithResults(3, 3, 3, 3, 4).general().title()).contains("varia");
        assertThat(analyzeWithResults(3, 3, 3, 4, 5).general().title()).contains("un'area");
    }

    @Test
    void pagesPdfAndSitemapRenderWithoutGlobalScore() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/test/{id}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Le domande sono originali")))
                .andExpect(content().string(containsString("/approfondimenti/" + ID)));
        mvc.perform(get("/approfondimenti/{slug}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Confronto sociale")))
                .andExpect(content().string(containsString("/test/" + ID)));
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) attempt.answer(index, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-" + ID, attempt);
        mvc.perform(get("/test/{id}/risultato", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Confronto di risultati e capacità")))
                .andExpect(content().string(not(containsString("overall-presence"))));
        MvcResult pdf = mvc.perform(get("/test/{id}/risultato/pdf", ID).session(session))
                .andExpect(status().isOk()).andExpect(content().contentType("application/pdf")).andReturn();
        try (PDDocument document = PDDocument.load(pdf.getResponse().getContentAsByteArray())) {
            assertThat(new PDFTextStripper().getText(document))
                    .contains("Confronto sociale", "Confronto di risultati");
        }
        mvc.perform(get("/sitemap.xml")).andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/test/" + ID)))
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + ID)));
    }

    private TestResult analyze(int resultsValue, int opinionsValue) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("risultati") ? resultsValue : opinionsValue);
        }
        return results.analyze(test, attempt);
    }

    private TestResult analyzeWithResults(int... answers) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        int position = 0;
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("risultati") ? answers[position++] : 1);
        }
        return results.analyze(test, attempt);
    }
}
