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
class PerceivedWorkJusticeContentTest {
    private static final String ID = "equita-percepita-lavoro";
    private static final List<String> AREAS = List.of("distribuzione", "procedure", "rispetto", "informazioni");

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue tests;
    @Autowired private TestResultService results;
    @Autowired private GuideCatalogue guides;
    @Autowired private TopicClusterCatalogue clusters;

    @Test
    void blueprintSourcesAndRelatedContentAreConsistent() {
        PsychologicalTest test = tests.findById(ID);
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.title()).startsWith("Equità percepita al lavoro:");
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
        assertThat(test.areas()).extracting(area -> area.code()).containsExactlyElementsOf(AREAS);
        assertThat(test.questions()).hasSize(16).extracting(question -> question.text()).doesNotHaveDuplicates();
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "distribuzione", "procedure", "rispetto", "informazioni",
                "distribuzione", "procedure", "rispetto", "informazioni",
                "distribuzione", "procedure", "rispetto", "informazioni",
                "distribuzione", "procedure", "rispetto", "informazioni");
        assertThat(test.references()).hasSize(4).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.1108/IJOA-01-2017-1113",
                "https://doi.org/10.3390/ijerph19159739",
                "https://doi.org/10.1027/1015-5759.24.2.131",
                "https://doi.org/10.1111/emre.12564");
        assertThat(test.references()).allSatisfy(reference -> assertThat(reference.contribution()).isNotBlank());
        assertThat(guides.findBySlug(ID).orElseThrow().references()).hasSize(4);
        assertThat(clusters.findByTestId(ID).orElseThrow().slug()).isEqualTo("lavoro-studio-e-stress");
        assertThat(clusters.findRelatedTestIds(ID, 3)).containsExactly("coinvolgimento-lavoro", "stress-percepito", "burnout-percepito");
    }

    @Test
    void profilesAndBoundariesRemainDescriptive() {
        TestResult low = analyze(1, 1, 1, 1);
        TestResult mixed = analyze(3, 1, 1, 1);
        TestResult focused = analyze(5, 5, 1, 1);
        TestResult broad = analyze(5, 5, 5, 1);
        assertThat(List.of(low, mixed, focused, broad)).extracting(result -> result.general().title()).doesNotHaveDuplicates();
        assertThat(low.general().title()).contains("poco frequenti");
        assertThat(mixed.general().title()).contains("variabili");
        assertThat(focused.general().title()).contains("alcune aree");
        assertThat(broad.general().title()).contains("molte aree");
        assertThat(focused.areaResults()).extracting(area -> area.percentage()).containsExactly(100, 100, 0, 0);
        for (TestResult result : List.of(low, mixed, focused, broad)) {
            assertThat(result.general().detail()).contains("non è validato", "editoriali", "112");
            assertThat(result.areaResults()).hasSize(4);
        }
        assertThat(analyzeDistribution(2, 2, 2, 3).general().title()).contains("poco frequenti");
        assertThat(analyzeDistribution(2, 2, 3, 3).general().title()).contains("variabili");
        assertThat(analyzeDistribution(3, 3, 3, 4).general().title()).contains("variabili");
        assertThat(analyzeDistribution(3, 3, 4, 4).general().title()).contains("alcune aree");
    }

    @Test
    void pagesPdfAndSitemapRenderWithoutGlobalScore() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/test/{id}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Le domande sono originali")))
                .andExpect(content().string(containsString("/approfondimenti/" + ID)));
        mvc.perform(get("/approfondimenti/{slug}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Equità percepita al lavoro")))
                .andExpect(content().string(containsString("/test/" + ID)));
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) attempt.answer(index, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-" + ID, attempt);
        mvc.perform(get("/test/{id}/domanda/1", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("ultime quattro settimane")));
        mvc.perform(get("/test/{id}/risultato", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Equità nella distribuzione")))
                .andExpect(content().string(not(containsString("overall-presence"))));
        MvcResult pdf = mvc.perform(get("/test/{id}/risultato/pdf", ID).session(session))
                .andExpect(status().isOk()).andExpect(content().contentType("application/pdf")).andReturn();
        try (PDDocument document = PDDocument.load(pdf.getResponse().getContentAsByteArray())) {
            assertThat(new PDFTextStripper().getText(document)).contains("Equità percepita al lavoro", "Equità nella distribuzione");
        }
        mvc.perform(get("/sitemap.xml")).andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/test/" + ID)))
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + ID)));
    }

    private TestResult analyze(int... answers) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, answers[AREAS.indexOf(test.questions().get(index).areaCode())]);
        }
        return results.analyze(test, attempt);
    }

    private TestResult analyzeDistribution(int... answers) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        int position = 0;
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("distribuzione") ? answers[position++] : 1);
        }
        return results.analyze(test, attempt);
    }
}
