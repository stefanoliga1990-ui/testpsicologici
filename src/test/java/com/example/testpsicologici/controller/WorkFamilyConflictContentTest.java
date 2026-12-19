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
class WorkFamilyConflictContentTest {
    private static final String ID = "conflitto-lavoro-famiglia";

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue tests;
    @Autowired private TestResultService results;
    @Autowired private GuideCatalogue guides;
    @Autowired private TopicClusterCatalogue clusters;

    @Test
    void blueprintSourcesAndRelatedContentAreConsistent() {
        PsychologicalTest test = tests.findById(ID);
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.title()).startsWith("Conflitto tra lavoro e famiglia:");
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("lavoro-famiglia", "famiglia-lavoro");
        assertThat(test.questions()).hasSize(10).extracting(question -> question.text()).doesNotHaveDuplicates();
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "lavoro-famiglia", "famiglia-lavoro", "lavoro-famiglia", "famiglia-lavoro", "lavoro-famiglia", "famiglia-lavoro",
                "lavoro-famiglia", "famiglia-lavoro", "lavoro-famiglia", "famiglia-lavoro");
        assertThat(test.questions()).allSatisfy(question -> assertThat(question.text()).startsWith("Ho "));
        assertThat(test.references()).hasSize(4).extracting(reference -> reference.url())
                .containsExactly(
                        "https://doi.org/10.1177/2158244019861495",
                        "https://pubmed.ncbi.nlm.nih.gov/12769054/",
                        "https://pubmed.ncbi.nlm.nih.gov/21280939/",
                        "https://www.eurofound.europa.eu/en/surveys-and-data/surveys/european-working-conditions-survey/ewcts-2021");
        assertThat(test.references()).allSatisfy(reference -> assertThat(reference.contribution()).isNotBlank());
        assertThat(guides.findBySlug(ID).orElseThrow().references()).hasSize(4);
        assertThat(clusters.findByTestId(ID).orElseThrow().slug()).isEqualTo("lavoro-studio-e-stress");
        assertThat(clusters.findRelatedTestIds(ID, 3)).containsExactly(
                "recupero-dopo-lavoro", "stress-percepito", "burnout-percepito");
    }

    @Test
    void profilesAndBoundariesRemainDescriptive() {
        TestResult low = analyze(1, 1);
        TestResult mixed = analyze(3, 1);
        TestResult focused = analyze(5, 1);
        TestResult broad = analyze(5, 5);
        assertThat(List.of(low, mixed, focused, broad)).extracting(result -> result.general().title())
                .doesNotHaveDuplicates();
        assertThat(low.general().title()).contains("poco riferite");
        assertThat(mixed.general().title()).contains("variano");
        assertThat(focused.general().title()).contains("un'area");
        assertThat(broad.general().title()).contains("entrambe");
        assertThat(focused.areaResults()).extracting(area -> area.percentage()).containsExactly(100, 0);
        for (TestResult result : List.of(low, mixed, focused, broad)) {
            assertThat(result.general().detail()).contains("non è validato", "editoriali", "112");
            assertThat(result.areaResults()).hasSize(2);
        }
        assertThat(analyzeWithWorkFamily(2, 2, 2, 3, 3).general().title()).contains("poco riferite");
        assertThat(analyzeWithWorkFamily(2, 2, 3, 3, 3).general().title()).contains("variano");
        assertThat(analyzeWithWorkFamily(3, 3, 3, 4, 4).general().title()).contains("variano");
        assertThat(analyzeWithWorkFamily(3, 3, 4, 4, 4).general().title()).contains("un'area");
        assertThat(analyze(1, 5).areaResults()).extracting(area -> area.percentage()).containsExactly(0, 100);
    }

    @Test
    void pagesPdfAndSitemapRenderWithoutGlobalScore() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/test/{id}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Le domande sono originali")))
                .andExpect(content().string(containsString("/approfondimenti/" + ID)));
        mvc.perform(get("/approfondimenti/{slug}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Conflitto tra lavoro e famiglia")))
                .andExpect(content().string(containsString("/test/" + ID)));
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) attempt.answer(index, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-" + ID, attempt);
        mvc.perform(get("/test/{id}/domanda/1", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("ultime quattro settimane")));
        mvc.perform(get("/test/{id}/risultato", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Interferenza del lavoro sulla famiglia")))
                .andExpect(content().string(not(containsString("overall-presence"))));
        MvcResult pdf = mvc.perform(get("/test/{id}/risultato/pdf", ID).session(session))
                .andExpect(status().isOk()).andExpect(content().contentType("application/pdf")).andReturn();
        try (PDDocument document = PDDocument.load(pdf.getResponse().getContentAsByteArray())) {
            assertThat(new PDFTextStripper().getText(document))
                    .contains("Conflitto tra lavoro e famiglia", "Interferenza del lavoro sulla famiglia")
                    .doesNotContain("Interferenze tra lavoro e famiglia riferite");
        }
        mvc.perform(get("/sitemap.xml")).andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/test/" + ID)))
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + ID)));
    }

    private TestResult analyze(int lavoroFamiglia, int famigliaLavoro) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("lavoro-famiglia") ? lavoroFamiglia : famigliaLavoro);
        }
        return results.analyze(test, attempt);
    }

    private TestResult analyzeWithWorkFamily(int... answers) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        int position = 0;
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("lavoro-famiglia") ? answers[position++] : 1);
        }
        return results.analyze(test, attempt);
    }
}
