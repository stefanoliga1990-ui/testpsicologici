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
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@SpringBootTest
class DecisionStylesContentTest {
    private static final String ID = "stili-decisionali";
    private static final List<String> AREAS = List.of("analisi", "impressioni", "consigli", "rinvio", "rapidita");

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue tests;
    @Autowired private TestResultService results;
    @Autowired private GuideCatalogue guides;
    @Autowired private TopicClusterCatalogue clusters;

    @Test
    void structureSourcesAndRelatedContentAreConsistent() {
        PsychologicalTest test = tests.findById(ID);
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.title()).startsWith("Stili decisionali:");
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.scoringModel()).isEqualTo("DECISION_STYLES");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "frequenza", "Mai");
        assertThat(test.areas()).extracting(area -> area.code()).containsExactlyElementsOf(AREAS);
        assertThat(test.questions()).hasSize(20).extracting(question -> question.text()).doesNotHaveDuplicates();
        for (int i = 0; i < test.questions().size(); i++) {
            assertThat(test.questions().get(i).areaCode()).isEqualTo(AREAS.get(i % AREAS.size()));
        }
        assertThat(test.references()).hasSize(5).allSatisfy(reference -> {
            assertThat(reference.url()).startsWith("https://");
            assertThat(reference.contribution()).hasSizeGreaterThan(40);
        });
        assertThat(guides.findBySlug(ID).orElseThrow().references()).hasSize(5);
        assertThat(clusters.findByTestId(ID).orElseThrow().slug()).isEqualTo("autostima-approvazione-e-obiettivi");
        assertThat(clusters.findRelatedTestIds(ID, 3))
                .containsExactly("autoefficacia-percepita", "motivazione-personale", "autosabotaggio");
    }

    @Test
    void distinctAndCloseProfilesStayDescriptive() {
        assertThat(analyze(Map.of()).general().title()).contains("Poche modalità");
        assertThat(analyze(Map.of("analisi", 5)).general().title()).containsIgnoringCase("esame delle alternative");
        assertThat(analyze(Map.of("impressioni", 5)).general().title()).containsIgnoringCase("ascolto delle impressioni");
        assertThat(analyze(Map.of("consigli", 5)).general().title()).containsIgnoringCase("consultazione");
        assertThat(analyze(Map.of("rinvio", 5)).general().title()).containsIgnoringCase("rinvio");
        assertThat(analyze(Map.of("rapidita", 5)).general().title()).containsIgnoringCase("scelta rapida");
        assertThat(analyze(Map.of("analisi", 5, "impressioni", 5)).general().title()).contains("variabili");
        assertThat(analyze(Map.of("analisi", 3)).general().title()).contains("variabili");
        assertThat(analyze(Map.of("analisi", 5)).areaResults())
                .extracting(area -> area.percentage()).containsExactly(100, 0, 0, 0, 0);
        for (TestResult result : List.of(analyze(Map.of()), analyze(Map.of("analisi", 5)),
                analyze(Map.of("analisi", 5, "impressioni", 5)))) {
            assertThat(result.general().detail()).contains("non è validato", "editoriali", "psicologo");
            assertThat(result.areaResults()).hasSize(5);
        }
    }

    @Test
    void pagesPdfAndSitemapRenderWithoutGlobalScore() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/test/{id}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("/approfondimenti/" + ID)));
        mvc.perform(get("/approfondimenti/{slug}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Stili decisionali")))
                .andExpect(content().string(containsString("/test/" + ID)));
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int i = 0; i < test.questions().size(); i++) attempt.answer(i, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-" + ID, attempt);
        mvc.perform(get("/test/{id}/risultato", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Esame delle alternative")))
                .andExpect(content().string(not(containsString("overall-presence"))));
        MvcResult pdf = mvc.perform(get("/test/{id}/risultato/pdf", ID).session(session))
                .andExpect(status().isOk()).andExpect(content().contentType("application/pdf")).andReturn();
        try (PDDocument document = PDDocument.load(pdf.getResponse().getContentAsByteArray())) {
            assertThat(new PDFTextStripper().getText(document))
                    .contains("Stili decisionali", "Esame delle alternative");
        }
        mvc.perform(get("/sitemap.xml")).andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/test/" + ID)))
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + ID)));
    }

    private TestResult analyze(Map<String, Integer> areaAnswers) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int i = 0; i < test.questions().size(); i++) {
            attempt.answer(i, areaAnswers.getOrDefault(test.questions().get(i).areaCode(), 1));
        }
        return results.analyze(test, attempt);
    }
}
