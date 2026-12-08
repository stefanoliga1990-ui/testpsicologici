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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@SpringBootTest
class ParanoidPersonalityTraitsContentTest {
    private static final String ID = "tratti-paranoidi-personalita-adulti";
    private static final String GUIDE = "disturbo-paranoide-personalita";
    private static final List<String> AREAS = List.of("interpretazione", "cautela", "persistenza");

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue tests;
    @Autowired private TestResultService results;
    @Autowired private GuideCatalogue guides;
    @Autowired private TopicClusterCatalogue clusters;

    @Test
    void structureSourcesAndSafetyTextAreConsistent() {
        PsychologicalTest test = tests.findById(ID);
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.title()).contains("disturbo paranoide di personalità");
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultimi sei mesi", "frequenza");
        assertThat(test.introductoryText()).contains("non validato", "non stabiliscono se un sospetto sia fondato", "112");
        assertThat(test.areas()).extracting(area -> area.code()).containsExactlyElementsOf(AREAS);
        assertThat(test.questions()).hasSize(18).extracting(question -> question.text()).doesNotHaveDuplicates();
        for (int i = 0; i < test.questions().size(); i++) {
            assertThat(test.questions().get(i).areaCode()).isEqualTo(AREAS.get(i % AREAS.size()));
            assertThat(test.questions().get(i).example()).isNull();
        }
        assertThat(test.references()).hasSize(6).allSatisfy(reference -> {
            assertThat(reference.url()).startsWith("https://");
            assertThat(reference.contribution()).hasSizeGreaterThan(40);
        });
        assertThat(guides.findBySlug(GUIDE).orElseThrow().references()).hasSize(6);
        assertThat(clusters.findByTestId(ID).orElseThrow().slug()).isEqualTo("personalita-e-tratti");
        assertThat(clusters.findRelatedTestIds(ID, 3))
                .contains("tratti-borderline-adulti", "tratti-evitanti-personalita-adulti");
    }

    @Test
    void allProfilePatternsRemainDescriptiveAndSafetyIsIndependentOfLevel() {
        assertThat(analyze(Map.of()).general().title()).contains("poco presenti");
        assertThat(analyze(Map.of("interpretazione", 3)).general().title()).contains("modo variabile");
        assertThat(analyze(Map.of("interpretazione", 5)).general().title()).contains("una o due aree");
        assertThat(analyze(Map.of("interpretazione", 5, "cautela", 5, "persistenza", 5))
                .general().title()).contains("più aree");
        assertThat(analyze(Map.of()).areaResults()).extracting(area -> area.percentage())
                .containsExactly(0, 0, 0);
        assertThat(analyze(Map.of("interpretazione", 5)).areaResults())
                .extracting(area -> area.percentage()).containsExactly(100, 0, 0);
        for (TestResult result : List.of(analyze(Map.of()), analyze(Map.of("interpretazione", 3)),
                analyze(Map.of("interpretazione", 5)),
                analyze(Map.of("interpretazione", 5, "cautela", 5, "persistenza", 5)))) {
            assertThat(result.general().detail()).contains("editoriali", "non accertano", "112");
        }
    }

    @Test
    void questionnaireGuidePdfAndSitemapRender() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/test/{id}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("/approfondimenti/" + GUIDE)));
        mvc.perform(get("/approfondimenti/{slug}", GUIDE)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Disturbo paranoide di personalità")))
                .andExpect(content().string(containsString("/test/" + ID)));
        MockHttpSession session = new MockHttpSession();
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int i = 0; i < test.questions().size(); i++) attempt.answer(i, 3);
        session.setAttribute("test-attempt-" + ID, attempt);
        mvc.perform(get("/test/{id}/risultato", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("esperienze di sospetto e cautela")));
        MvcResult pdf = mvc.perform(get("/test/{id}/risultato/pdf", ID).session(session))
                .andExpect(status().isOk()).andExpect(content().contentType("application/pdf")).andReturn();
        try (PDDocument document = PDDocument.load(pdf.getResponse().getContentAsByteArray())) {
            assertThat(new PDFTextStripper().getText(document)).contains("Tratti associati al disturbo paranoide");
        }
        mvc.perform(get("/sitemap.xml")).andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/test/" + ID)))
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + GUIDE)));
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
