package com.example.testpsicologici.controller;

import com.example.testpsicologici.model.PsychologicalTest;
import com.example.testpsicologici.model.TestAttempt;
import com.example.testpsicologici.service.TestCatalogue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@SpringBootTest
class ApprezzamentoCorpoReadingContentTest {

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue catalogue;

    @Test
    void guideAndResultShowVerifiedAffiliateReadings() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        PsychologicalTest test = catalogue.findById("apprezzamento-corpo");
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int i = 0; i < test.questions().size(); i++) attempt.answer(i, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-apprezzamento-corpo", attempt);

        for (MvcResult page : List.of(
                mvc.perform(get("/approfondimenti/apprezzamento-corpo")).andExpect(status().isOk()).andReturn(),
                mvc.perform(get("/test/apprezzamento-corpo/risultato").session(session))
                        .andExpect(status().isOk()).andReturn())) {
            String html = page.getResponse().getContentAsString();
            assertThat(html).contains(
                    "Stare bene con se stessi e con il proprio corpo. Ritrovarsi con l'Acceptance and Commitment Therapy",
                    "Quaderno di esercizi per migliorare la propria immagine corporea",
                    "rel=\"noopener noreferrer sponsored\"",
                    "In qualità di Affiliato Amazon io ricevo un guadagno dagli acquisti idonei.");
            assertThat(html).containsPattern("/dp/8891788430[^\"]*tag=spaziotest-21");
            assertThat(html).containsPattern("/dp/8859046815[^\"]*tag=spaziotest-21");
            assertThat(html.split("rel=\"noopener noreferrer sponsored\"", -1)).hasSize(3);
            assertThat(html.split("recommended-reading-card has-placeholder-cover", -1)).hasSize(3);
            assertThat(html.split("class=\"recommended-reading-cover\"", -1)).hasSize(3);
        }
    }
}
