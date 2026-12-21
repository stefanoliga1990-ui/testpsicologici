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
class SupportoSocialePercepitoReadingContentTest {

    @Autowired private WebApplicationContext context;
    @Autowired private TestCatalogue catalogue;

    @Test
    void guideAndResultShowVerifiedAffiliateReadings() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        PsychologicalTest test = catalogue.findById("supporto-sociale-percepito");
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int i = 0; i < test.questions().size(); i++) attempt.answer(i, 3);
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("test-attempt-supporto-sociale-percepito", attempt);

        for (MvcResult page : List.of(
                mvc.perform(get("/approfondimenti/supporto-sociale-percepito")).andExpect(status().isOk()).andReturn(),
                mvc.perform(get("/test/supporto-sociale-percepito/risultato").session(session))
                        .andExpect(status().isOk()).andReturn())) {
            String html = page.getResponse().getContentAsString();
            assertThat(html).contains(
                    "Manuale di psicologia di comunità. Teorie, metodi, esperienze per il benessere delle società contemporanee",
                    "L'arte di aiutare (corso base)",
                    "rel=\"noopener noreferrer sponsored\"",
                    "In qualità di Affiliato Amazon io ricevo un guadagno dagli acquisti idonei.");
            assertThat(html).containsPattern("/dp/8829021377[^\"]*tag=spaziotest-21");
            assertThat(html).containsPattern("/dp/8879461087[^\"]*tag=spaziotest-21");
            assertThat(html.split("rel=\"noopener noreferrer sponsored\"", -1)).hasSize(3);
            assertThat(html.split("recommended-reading-card has-placeholder-cover", -1)).hasSize(3);
            assertThat(html.split("class=\"recommended-reading-cover\"", -1)).hasSize(3);
        }
    }
}
