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
class PerceivedStressContentTest {
    private static final String ID = "stress-percepito";

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue tests;
    @Autowired private TestResultService results;
    @Autowired private GuideCatalogue guides;
    @Autowired private TopicClusterCatalogue clusters;

    @Test
    void blueprintSourcesAndRelatedContentAreConsistent() {
        PsychologicalTest test = tests.findById(ID);
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.title()).startsWith("Stress percepito:");
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("carico", "imprevisti", "margine");
        assertThat(test.questions()).hasSize(12).extracting(question -> question.text()).doesNotHaveDuplicates();
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "carico", "imprevisti", "margine", "carico", "imprevisti", "margine",
                "carico", "imprevisti", "margine", "carico", "imprevisti", "margine");
        assertThat(test.questions()).allSatisfy(question -> assertThat(question.text()).startsWith("Ho "));
        assertThat(test.references()).hasSize(7).extracting(reference -> reference.url())
                .first().isEqualTo("https://doi.org/10.1007/s12144-019-0132-8");
        assertThat(test.references()).allSatisfy(reference -> assertThat(reference.contribution()).isNotBlank());
        assertThat(guides.findBySlug(ID).orElseThrow().references()).hasSize(7);
        assertThat(clusters.findByTestId(ID).orElseThrow().slug()).isEqualTo("lavoro-studio-e-stress");
        assertThat(clusters.findRelatedTestIds(ID, 3)).containsExactly(
                "burnout-percepito", "recupero-dopo-lavoro", "coinvolgimento-lavoro");
    }

    @Test
    void profilesAndBoundariesRemainDescriptive() {
        TestResult low = analyze(1, 1, 1);
        TestResult mixed = analyze(3, 1, 1);
        TestResult focused = analyze(5, 1, 1);
        TestResult broad = analyze(5, 5, 1);
        assertThat(List.of(low, mixed, focused, broad)).extracting(result -> result.general().title())
                .doesNotHaveDuplicates();
        assertThat(low.general().title()).contains("poco riferite");
        assertThat(mixed.general().title()).contains("variano");
        assertThat(focused.general().title()).contains("un'area");
        assertThat(broad.general().title()).contains("più aree");
        assertThat(focused.areaResults()).extracting(area -> area.percentage()).containsExactly(100, 0, 0);
        for (TestResult result : List.of(low, mixed, focused, broad)) {
            assertThat(result.general().detail()).contains("non è validato", "editoriali", "112");
            assertThat(result.areaResults()).hasSize(3);
        }
        assertThat(analyzeWithCarico(2, 2, 2, 3).general().title()).contains("poco riferite");
        assertThat(analyzeWithCarico(2, 2, 3, 3).general().title()).contains("variano");
        assertThat(analyzeWithCarico(3, 3, 4, 4).general().title()).contains("un'area");
    }

    @Test
    void pagesPdfAndSitemapRenderWithoutGlobalScore() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/test/{id}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Le domande sono originali")))
                .andExpect(content().string(containsString("/approfondimenti/" + ID)));
        mvc.perform(get("/approfondimenti/{slug}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Stress percepito")))
                .andExpect(content().string(containsString("/test/" + ID)));
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) attempt.answer(index, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-" + ID, attempt);
        mvc.perform(get("/test/{id}/risultato", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Richieste percepite come concentrate")))
                .andExpect(content().string(not(containsString("overall-presence"))));
        MvcResult pdf = mvc.perform(get("/test/{id}/risultato/pdf", ID).session(session))
                .andExpect(status().isOk()).andExpect(content().contentType("application/pdf")).andReturn();
        try (PDDocument document = PDDocument.load(pdf.getResponse().getContentAsByteArray())) {
            assertThat(new PDFTextStripper().getText(document))
                    .contains("Stress percepito", "Richieste percepite come concentrate");
        }
        mvc.perform(get("/sitemap.xml")).andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/test/" + ID)))
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + ID)));
    }

    private TestResult analyze(int carico, int imprevisti, int margine) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, switch (test.questions().get(index).areaCode()) {
                case "carico" -> carico;
                case "imprevisti" -> imprevisti;
                default -> margine;
            });
        }
        return results.analyze(test, attempt);
    }

    private TestResult analyzeWithCarico(int... answers) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        int position = 0;
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("carico") ? answers[position++] : 1);
        }
        return results.analyze(test, attempt);
    }
}
