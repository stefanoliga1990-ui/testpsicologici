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
class AfterWorkRecoveryContentTest {
    private static final String ID = "recupero-dopo-lavoro";

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue tests;
    @Autowired private TestResultService results;
    @Autowired private GuideCatalogue guides;
    @Autowired private TopicClusterCatalogue clusters;

    @Test
    void blueprintSourcesAndRelatedContentAreConsistent() {
        PsychologicalTest test = tests.findById(ID);
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("distacco", "calma", "attivita", "scelta");
        assertThat(test.questions()).hasSize(16).extracting(question -> question.text()).doesNotHaveDuplicates();
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "distacco", "calma", "attivita", "scelta", "distacco", "calma", "attivita", "scelta",
                "distacco", "calma", "attivita", "scelta", "distacco", "calma", "attivita", "scelta");
        assertThat(test.references()).hasSize(8).extracting(reference -> reference.url())
                .first().isEqualTo("https://doi.org/10.1108/CDI-01-2015-0011");
        assertThat(guides.findBySlug(ID).orElseThrow().references()).hasSize(8);
        assertThat(clusters.findByTestId(ID).orElseThrow().slug()).isEqualTo("lavoro-studio-e-stress");
        assertThat(clusters.findRelatedTestIds(ID, 3)).containsExactly("stress-percepito", "coinvolgimento-lavoro", "burnout-percepito");
    }

    @Test
    void profilesAndBoundariesRemainDescriptive() {
        TestResult low = analyze(1, 1, 1, 1);
        TestResult mixed = analyze(3, 1, 1, 1);
        TestResult focused = analyze(5, 1, 1, 1);
        TestResult broad = analyze(5, 5, 5, 1);
        assertThat(List.of(low, mixed, focused, broad)).extracting(result -> result.general().title())
                .doesNotHaveDuplicates();
        assertThat(low.general().title()).contains("poco riferite");
        assertThat(mixed.general().title()).contains("variano");
        assertThat(focused.general().title()).contains("una o due aree");
        assertThat(broad.general().title()).contains("più aree");
        assertThat(focused.areaResults()).extracting(area -> area.percentage()).containsExactly(100, 0, 0, 0);
        for (TestResult result : List.of(low, mixed, focused, broad)) {
            assertThat(result.general().detail()).contains("non validato", "editoriali", "112");
            assertThat(result.areaResults()).hasSize(4);
        }
        assertThat(analyzeWithDistacco(2, 2, 2, 3).general().title()).contains("poco riferite");
        assertThat(analyzeWithDistacco(2, 2, 3, 3).general().title()).contains("variano");
        assertThat(analyzeWithDistacco(3, 3, 4, 4).general().title()).contains("una o due aree");
    }

    @Test
    void pagesPdfAndSitemapRenderWithoutGlobalScore() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/test/{id}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Le quattro aree descrivono distacco")))
                .andExpect(content().string(containsString("/approfondimenti/" + ID)));
        mvc.perform(get("/approfondimenti/{slug}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Recupero dopo il lavoro")))
                .andExpect(content().string(containsString("/test/" + ID)));
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) attempt.answer(index, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-" + ID, attempt);
        mvc.perform(get("/test/{id}/risultato", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Distanza mentale dal lavoro")))
                .andExpect(content().string(not(containsString("overall-presence"))));
        MvcResult pdf = mvc.perform(get("/test/{id}/risultato/pdf", ID).session(session))
                .andExpect(status().isOk()).andExpect(content().contentType("application/pdf")).andReturn();
        try (PDDocument document = PDDocument.load(pdf.getResponse().getContentAsByteArray())) {
            assertThat(new PDFTextStripper().getText(document)).contains("Recupero dopo il lavoro", "Distanza mentale dal lavoro");
        }
        mvc.perform(get("/sitemap.xml")).andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/test/" + ID)))
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + ID)));
    }

    private TestResult analyze(int distacco, int calma, int attivita, int scelta) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) {
            int answer = switch (test.questions().get(index).areaCode()) {
                case "distacco" -> distacco;
                case "calma" -> calma;
                case "attivita" -> attivita;
                default -> scelta;
            };
            attempt.answer(index, answer);
        }
        return results.analyze(test, attempt);
    }

    private TestResult analyzeWithDistacco(int... answers) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        int position = 0;
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("distacco") ? answers[position++] : 1);
        }
        return results.analyze(test, attempt);
    }
}
