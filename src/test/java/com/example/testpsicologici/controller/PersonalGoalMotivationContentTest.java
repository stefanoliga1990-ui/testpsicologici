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
class PersonalGoalMotivationContentTest {
    private static final String ID = "motivazione-personale";

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue tests;
    @Autowired private TestResultService results;
    @Autowired private GuideCatalogue guides;
    @Autowired private TopicClusterCatalogue clusters;

    @Test
    void blueprintAndSourcesAreBalancedAndTraceable() {
        PsychologicalTest test = tests.findById(ID);
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.answerScale()).isEqualTo("AGREEMENT");
        assertThat(test.questions()).hasSize(16).extracting(question -> question.text()).doesNotHaveDuplicates();
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("interesse", "valore", "esterno", "pressione");
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "interesse", "valore", "esterno", "pressione",
                "interesse", "valore", "esterno", "pressione",
                "interesse", "valore", "esterno", "pressione",
                "interesse", "valore", "esterno", "pressione");
        assertThat(test.references()).hasSize(5).extracting(reference -> reference.url())
                .anyMatch(url -> url.contains("ijerph19041937"))
                .allMatch(url -> url.startsWith("https://"));
        assertThat(guides.findBySlug(ID).orElseThrow().references()).hasSize(5);
        assertThat(clusters.findByTestId(ID).orElseThrow().slug()).isEqualTo("autostima-approvazione-e-obiettivi");
        assertThat(clusters.findRelatedTestIds(ID, 3)).containsExactly(
                "autoefficacia-percepita", "autosabotaggio", "perfezionismo");
    }

    @Test
    void profilesDescribeDistributionWithoutRankingMotivation() {
        TestResult low = analyze(1, 1, 1, 1);
        TestResult mixed = analyze(3, 1, 1, 1);
        TestResult focused = analyze(5, 1, 1, 1);
        TestResult externalFocused = analyze(1, 1, 5, 1);
        TestResult broad = analyze(5, 5, 5, 1);
        assertThat(List.of(low, mixed, focused, broad)).extracting(result -> result.general().title())
                .doesNotHaveDuplicates();
        assertThat(low.general().title()).contains("Pochi motivi");
        assertThat(mixed.general().title()).contains("variabili");
        assertThat(focused.general().title()).contains("Una o due");
        assertThat(broad.general().title()).contains("Più motivi");
        assertThat(focused.areaResults()).extracting(area -> area.percentage()).containsExactly(100, 0, 0, 0);
        assertThat(externalFocused.areaResults()).extracting(area -> area.percentage()).containsExactly(0, 0, 100, 0);
        for (TestResult result : List.of(low, mixed, focused, externalFocused, broad)) {
            assertThat(result.general().detail()).contains("non validato", "112", "editoriali");
            assertThat(result.areaResults()).hasSize(4);
        }
        assertThat(analyze(3, 3, 3, 3).general().title()).contains("variabili");
        assertThat(analyze(5, 5, 1, 1).general().title()).contains("Una o due");
    }

    @Test
    void editorialBoundaryValuesKeepTheExpectedProfile() {
        assertThat(analyzeWithInterest(2, 2, 2, 3).general().title()).contains("Pochi motivi");
        assertThat(analyzeWithInterest(2, 2, 3, 3).general().title()).contains("variabili");
        assertThat(analyzeWithInterest(3, 3, 3, 4).general().title()).contains("variabili");
        assertThat(analyzeWithInterest(3, 3, 4, 4).general().title()).contains("Una o due");
    }

    @Test
    void testGuideResultPdfAndSitemapRender() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/test/{id}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Motivazione personale")))
                .andExpect(content().string(containsString("Le quattro aree descrivono motivi")))
                .andExpect(content().string(not(containsString("verdetto sulla coppia"))))
                .andExpect(content().string(containsString("/approfondimenti/" + ID)));
        mvc.perform(get("/approfondimenti/{slug}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Motivazione personale")))
                .andExpect(content().string(containsString("/test/" + ID)));
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) attempt.answer(index, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-" + ID, attempt);
        mvc.perform(get("/test/{id}/risultato", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Interesse per il percorso")));
        MvcResult pdf = mvc.perform(get("/test/{id}/risultato/pdf", ID).session(session))
                .andExpect(status().isOk()).andExpect(content().contentType("application/pdf")).andReturn();
        try (PDDocument document = PDDocument.load(pdf.getResponse().getContentAsByteArray())) {
            assertThat(new PDFTextStripper().getText(document)).contains("Motivazione personale", "Interesse per il percorso")
                    .doesNotContain("quanto spesso", "media delle risposte date alle 16 domande");
        }
        mvc.perform(get("/sitemap.xml")).andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/test/" + ID)))
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + ID)));
    }

    private TestResult analyze(int interest, int value, int external, int pressure) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) {
            int answer = switch (test.questions().get(index).areaCode()) {
                case "interesse" -> interest;
                case "valore" -> value;
                case "esterno" -> external;
                default -> pressure;
            };
            attempt.answer(index, answer);
        }
        return results.analyze(test, attempt);
    }

    private TestResult analyzeWithInterest(int... answers) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        int position = 0;
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("interesse") ? answers[position++] : 1);
        }
        return results.analyze(test, attempt);
    }
}
