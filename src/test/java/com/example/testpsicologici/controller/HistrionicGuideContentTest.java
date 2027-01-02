package com.example.testpsicologici.controller;

import com.example.testpsicologici.service.GuideCatalogue;
import com.example.testpsicologici.service.GuideEditorialHistoryCatalogue;
import com.example.testpsicologici.service.TestCatalogue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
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
class HistrionicGuideContentTest {
    private static final String SLUG = "tratti-istrionici-personalita-adulti";

    @Autowired private WebApplicationContext context;
    @Autowired private GuideCatalogue guides;
    @Autowired private GuideEditorialHistoryCatalogue histories;
    @Autowired private TestCatalogue tests;

    @Test
    void publishesCriticalGuideWithoutQuestionnaireOrTestCallsToAction() throws Exception {
        var guide = guides.findBySlug(SLUG).orElseThrow();
        assertThat(guide.testId()).isEqualTo(SLUG);
        assertThat(guide.sections()).hasSize(5);
        assertThat(guide.references()).extracting(reference -> reference.url()).containsExactly(
                "https://www.msdmanuals.com/it/professionale/disturbi-psichiatrici/disturbi-della-personalit%C3%A0/disturbo-istrionico-della-personalit%C3%A0",
                "https://www.msdmanuals.com/it/professionale/disturbi-psichiatrici/disturbi-della-personalit%C3%A0/panoramica-sui-disturbi-di-personalit%C3%A0",
                "https://pubmed.ncbi.nlm.nih.gov/33834856/",
                "https://pubmed.ncbi.nlm.nih.gov/20728002/",
                "https://pubmed.ncbi.nlm.nih.gov/2708619/");
        assertThat(histories.forSlug(SLUG).publishedOn().toString()).isEqualTo("2027-01-02");
        assertThat(tests.findSuggestionsByIds(List.of(SLUG))).isEmpty();

        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/approfondimenti/{slug}", SLUG))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Disturbo istrionico di personalità")))
                .andExpect(content().string(containsString("/approfondimenti/introversione-estroversione")))
                .andExpect(content().string(containsString("/approfondimenti/disturbo-borderline-personalita")))
                .andExpect(content().string(containsString("non contiene questionario")))
                .andExpect(content().string(containsString("Il peso degli stereotipi di genere")))
                .andExpect(content().string(not(containsString("class=\"guide-test-cta\""))))
                .andExpect(content().string(not(containsString("/test/" + SLUG))));
        mvc.perform(get("/approfondimenti"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("/approfondimenti/" + SLUG)));
        mvc.perform(get("/test/{id}", SLUG)).andExpect(status().isNotFound());
        mvc.perform(get("/sitemap.xml"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("http://localhost/approfondimenti/" + SLUG)))
                .andExpect(content().string(not(containsString("http://localhost/test/" + SLUG))));
    }
}
