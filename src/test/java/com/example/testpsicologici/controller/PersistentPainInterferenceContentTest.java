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
class PersistentPainInterferenceContentTest {
    private static final String ID = "dolore-persistente-interferenza";

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue tests;
    @Autowired private TestResultService results;
    @Autowired private GuideCatalogue guides;
    @Autowired private TopicClusterCatalogue clusters;

    @Test
    void blueprintSourcesAndRelatedContentAreConsistent() {
        PsychologicalTest test = tests.findById(ID);
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.title()).startsWith("Dolore persistente:");
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultimi sette giorni", "frequenza");
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("attivita", "partecipazione");
        assertThat(test.questions()).hasSize(10).extracting(question -> question.text()).doesNotHaveDuplicates();
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "attivita", "partecipazione", "attivita", "partecipazione", "attivita", "partecipazione",
                "attivita", "partecipazione", "attivita", "partecipazione");
        assertThat(test.questions()).allSatisfy(question -> assertThat(question.text()).startsWith("Ho "));
        assertThat(test.references()).hasSize(6).extracting(reference -> reference.url())
                .containsExactly(
                        "https://pubmed.ncbi.nlm.nih.gov/12244292/",
                        "https://www.salute.gov.it/new/it/tema/cure-palliative-e-terapia-del-dolore/la-rete-di-terapia-del-dolore/",
                        "https://doi.org/10.1371/journal.pone.0134094",
                        "https://pmc.ncbi.nlm.nih.gov/articles/PMC2916053/",
                        "https://www.nice.org.uk/guidance/ng193/chapter/Recommendations",
                        "https://www.iasp-pain.org/advocacy/definitions-of-chronic-pain-syndromes/");
        assertThat(test.references()).allSatisfy(reference -> assertThat(reference.contribution()).isNotBlank());
        assertThat(guides.findBySlug(ID).orElseThrow().references()).hasSize(6);
        assertThat(clusters.findByTestId(ID).orElseThrow().slug()).isEqualTo("emozioni-risorse-e-benessere");
        assertThat(clusters.findRelatedTestIds(ID, 3)).containsExactly(
                "sonno-riposo", "soddisfazione-vita", "autocompassione");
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
            assertThat(result.general().detail()).contains("non è validato", "editoriali", "medico", "sintomi nuovi o cambiati", "112");
            assertThat(result.areaResults()).hasSize(2);
        }
        assertThat(analyzeWithActivities(2, 2, 2, 3, 3).general().title()).contains("poco riferite");
        assertThat(analyzeWithActivities(2, 2, 3, 3, 3).general().title()).contains("variano");
        assertThat(analyzeWithActivities(3, 3, 3, 4, 4).general().title()).contains("variano");
        assertThat(analyzeWithActivities(3, 3, 4, 4, 4).general().title()).contains("un'area");
        assertThat(analyze(1, 5).areaResults()).extracting(area -> area.percentage()).containsExactly(0, 100);
    }

    @Test
    void pagesPdfAndSitemapRenderWithoutGlobalScore() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/test/{id}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Le domande sono originali")))
                .andExpect(content().string(containsString("/approfondimenti/" + ID)));
        mvc.perform(get("/approfondimenti/{slug}", ID)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Dolore persistente")))
                .andExpect(content().string(containsString("/test/" + ID)));
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) attempt.answer(index, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-" + ID, attempt);
        mvc.perform(get("/test/{id}/domanda/1", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("ultimi sette giorni")));
        mvc.perform(get("/test/{id}/risultato", ID).session(session)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Attività e impegni quotidiani")))
                .andExpect(content().string(not(containsString("overall-presence"))));
        MvcResult pdf = mvc.perform(get("/test/{id}/risultato/pdf", ID).session(session))
                .andExpect(status().isOk()).andExpect(content().contentType("application/pdf")).andReturn();
        try (PDDocument document = PDDocument.load(pdf.getResponse().getContentAsByteArray())) {
            assertThat(new PDFTextStripper().getText(document))
                    .contains("Dolore persistente", "Attività e impegni quotidiani")
                    .doesNotContain("Interferenze del dolore riferite");
        }
        mvc.perform(get("/sitemap.xml")).andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/test/" + ID)))
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + ID)));
    }

    private TestResult analyze(int attivita, int partecipazione) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("attivita") ? attivita : partecipazione);
        }
        return results.analyze(test, attempt);
    }

    private TestResult analyzeWithActivities(int... answers) {
        PsychologicalTest test = tests.findById(ID);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        int position = 0;
        for (int index = 0; index < test.questions().size(); index++) {
            attempt.answer(index, test.questions().get(index).areaCode().equals("attivita") ? answers[position++] : 1);
        }
        return results.analyze(test, attempt);
    }
}
