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
class ClimateWorryContentTest {
    private static final String ID = "preoccupazione-clima";

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue tests;
    @Autowired private TestResultService results;
    @Autowired private GuideCatalogue guides;
    @Autowired private TopicClusterCatalogue clusters;

    @Test
    void blueprintSourcesAndRelatedContentAreConsistent() {
        PsychologicalTest test = tests.findById(ID);
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.title()).startsWith("Preoccupazione per il clima:");
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("preoccupazione", "interferenza");
        assertThat(test.questions()).hasSize(10).extracting(question -> question.text()).doesNotHaveDuplicates();
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "preoccupazione", "interferenza", "preoccupazione", "interferenza", "preoccupazione", "interferenza",
                "preoccupazione", "interferenza", "preoccupazione", "interferenza");
        assertThat(test.references()).hasSize(4).extracting(reference -> reference.url())
                .containsExactly(
                        "https://doi.org/10.1016/j.joclim.2022.100140",
                        "https://doi.org/10.1007/s10389-026-02841-w",
                        "https://doi.org/10.1007/s10584-021-03234-6",
                        "https://www.ipcc.ch/report/ar6/wg2/chapter/chapter-7/");
        assertThat(test.references()).allSatisfy(reference -> assertThat(reference.contribution()).isNotBlank());
        assertThat(guides.findBySlug(ID).orElseThrow().references()).hasSize(4);
        assertThat(clusters.findByTestId(ID).orElseThrow().slug()).isEqualTo("emozioni-risorse-e-benessere");
        assertThat(clusters.findRelatedTestIds(ID, 3)).containsExactly(
                "flessibilita-psicologica", "presenza-mentale", "autocompassione");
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
            assertThat(result.general().detail()).contains("non è validato", "editoriali", "medico", "indipendentemente dal profilo", "112");
            assertThat(result.areaResults()).hasSize(2);
        }
        assertThat(analyzeWithWorry(2, 2, 2, 3, 3).general().title()).contains("poco riferite");
        assertThat(analyzeWithWorry(2, 2, 3, 3, 3).general().title()).contains("variano");
        assertThat(analyzeWithWorry(3, 3, 3, 4, 4).general().title()).contains("variano");
        assertThat(analyzeWithWorry(3, 3, 4, 4, 4).general().title()).contains("un'area");
        assertThat(analyze(1, 5).areaResults()).extracting(area -> area.percentage()).containsExactly(0, 100);
    }

    @Test
    void pagesPdfAndSitemapRenderWithoutGlobalScore() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/test/{id}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Le domande sono originali")))
                .andExpect(content().string(containsString("/approfondimenti/" + ID)));
        mvc.perform(get("/approfondimenti/{slug}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Preoccupazione per il clima")))
                .andExpect(content().string(containsString("/test/" + ID)));
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) attempt.answer(index, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-" + ID, attempt);
        mvc.perform(get("/test/{id}/domanda/1", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("ultime quattro settimane")));
        mvc.perform(get("/test/{id}/risultato", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Preoccupazioni sul clima")))
                .andExpect(content().string(not(containsString("overall-presence"))));
        MvcResult pdf = mvc.perform(get("/test/{id}/risultato/pdf", ID).session(session))
                .andExpect(status().isOk()).andExpect(content().contentType("application/pdf")).andReturn();
        try (PDDocument document = PDDocument.load(pdf.getResponse().getContentAsByteArray())) {
            assertThat(new PDFTextStripper().getText(document))
                    .contains("Preoccupazione per il clima", "Preoccupazioni sul clima")
                    .doesNotContain("Preoccupazioni climatiche e interferenze riferite");
        }
        mvc.perform(get("/sitemap.xml")).andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/test/" + ID)))
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + ID)));
    }

    private TestResult analyze(int preoccupazione, int interferenza) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("preoccupazione") ? preoccupazione : interferenza);
        }
        return results.analyze(test, attempt);
    }

    private TestResult analyzeWithWorry(int... answers) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        int position = 0;
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("preoccupazione") ? answers[position++] : 1);
        }
        return results.analyze(test, attempt);
    }
}
