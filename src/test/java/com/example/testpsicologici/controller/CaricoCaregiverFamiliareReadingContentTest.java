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
class CaricoCaregiverFamiliareReadingContentTest {

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue catalogue;

    @Test
    void guideAndResultShowVerifiedAffiliateReadings() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        PsychologicalTest test = catalogue.findById("carico-caregiver-familiare");
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int i = 0; i < test.questions().size(); i++) attempt.answer(i, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-carico-caregiver-familiare", attempt);

        for (MvcResult page : List.of(
                mvc.perform(get("/approfondimenti/carico-caregiver-familiare")).andExpect(status().isOk()).andReturn(),
                mvc.perform(get("/test/carico-caregiver-familiare/risultato").session(session))
                        .andExpect(status().isOk()).andReturn())) {
            String html = page.getResponse().getContentAsString();
            assertThat(html).contains(
                    "Alzheimer: guida psicologica per il caregiver. Tutto quello che c’è da sapere quando ti prendi cura di una persona con demenza",
                    "Conoscere le prime fasi della demenza. Una ricerca partecipativa con anziani e caregiver",
                    "rel=\"noopener noreferrer sponsored\"",
                    "In qualità di Affiliato Amazon io ricevo un guadagno dagli acquisti idonei.");
            assertThat(html).containsPattern("/dp/8891649988[^\"]*tag=spaziotest-21");
            assertThat(html).containsPattern("/dp/8859020395[^\"]*tag=spaziotest-21");
            assertThat(html.split("rel=\"noopener noreferrer sponsored\"", -1)).hasSize(3);
            assertThat(html.split("recommended-reading-card has-placeholder-cover", -1)).hasSize(3);
            assertThat(html.split("class=\"recommended-reading-cover\"", -1)).hasSize(3);
        }
    }
}
