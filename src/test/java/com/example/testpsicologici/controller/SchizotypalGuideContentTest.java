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
class SchizotypalGuideContentTest {
    private static final String SLUG = "tratti-schizotipici-personalita-adulti";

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
                "https://www.msdmanuals.com/it/professionale/disturbi-psichiatrici/disturbi-della-personalit%C3%A0/disturbo-schizotipico-di-personalit%C3%A0",
                "https://pubmed.ncbi.nlm.nih.gov/9050115/",
                "https://www.who.int/publications/i/item/9789240077263",
                "https://pubmed.ncbi.nlm.nih.gov/29567403/",
                "https://www.nhs.uk/symptoms/confusion/");
        assertThat(histories.forSlug(SLUG).publishedOn().toString()).isEqualTo("2027-01-01");
        assertThat(tests.findSuggestionsByIds(List.of(SLUG))).isEmpty();

        MockMvc mvc = webAppContextSetup(context).build();
        mvc.perform(get("/approfondimenti/{slug}", SLUG))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Disturbo schizotipico di personalità")))
                .andExpect(content().string(containsString("/approfondimenti/ansia-sociale")))
                .andExpect(content().string(containsString("/approfondimenti/disturbo-paranoide-personalita")))
                .andExpect(content().string(containsString("non contiene questionario")))
                .andExpect(content().string(containsString("Perché il nome cambia tra DSM e ICD")))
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
