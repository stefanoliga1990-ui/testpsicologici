package com.example.testpsicologici.controller;

import com.example.testpsicologici.model.InformationGuide;
import com.example.testpsicologici.service.GuideCatalogue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@SpringBootTest
class GuideOriginalContributionTest {

    private static final List<String> SLUGS = List.of(
            "ansia-generalizzata", "ansia-sociale", "disturbo-ossessivo-compulsivo",
            "umore-depresso", "ptsd-adulti", "esperienze-avverse-infanzia", "disturbo-borderline-personalita",
            "disturbo-evitante-personalita", "disturbo-paranoide-personalita", "adhd-adulti", "autismo-adulti",
            "intelligenza-linguistica", "burnout-lavorativo", "introversione-estroversione", "autocompassione",
            "ruminazione-mentale", "dismorfofobia", "bisogno-controllo", "camaleonte-sociale", "autoefficacia-percepita", "speranza-obiettivi", "ottimismo", "gratitudine", "assaporare-momenti-positivi", "significato-vita", "curiosita-esplorazione", "esperienze-flow", "presenza-mentale", "flessibilita-psicologica", "supporto-sociale-percepito", "apprezzamento-corpo", "motivazione-personale", "coinvolgimento-lavoro", "recupero-dopo-lavoro", "stress-percepito", "sonno-riposo", "rapporto-rabbia", "confronto-sociale", "stili-decisionali", "carico-caregiver-familiare", "solitudine-emotiva-sociale", "conflitto-lavoro-famiglia", "equita-percepita-lavoro", "noia-attivita-quotidiane", "dolore-persistente-interferenza", "preoccupazione-clima");

    private static final List<String> RELATIONSHIP_SLUGS = List.of(
            "stili-attaccamento", "disponibilita-emotiva", "parentificazione",
            "paura-abbandono", "limerenza", "dipendenza-affettiva",
            "compatibilita-coppia", "gelosia-partner", "dinamiche-narcisistiche-coppia",
            "situationship", "codipendenza-relazionale", "emotional-dumping", "lavoro-emotivo", "red-green-beige-flags");

    private static final List<String> AMBIGUOUS_DYNAMICS_SLUGS = List.of(
            "relazione-dannosa-benessere", "gaslighting", "love-bombing",
            "breadcrumbing", "orbiting", "hoovering", "invalidazione-emotiva",
            "triangolazione-relazionale", "stonewalling", "silent-treatment", "trauma-bonding",
            "rinforzo-intermittente-relazioni", "guilt-tripping", "ricatto-emotivo", "blame-shifting", "darvo", "mirroring-relazioni", "fawning-risposta-stress", "weaponized-incompetence");

    private static final List<String> SELF_EVALUATION_SLUGS = List.of(
            "autostima", "sindrome-impostore", "perfezionismo",
            "people-pleasing", "autosabotaggio", "fomo");

    private static final List<String> WELLBEING_SLUGS = List.of(
            "intelligenza-emotiva", "alessitimia", "intelligenza-intrapersonale",
            "assertivita", "resilienza-psicologica", "soddisfazione-vita", "empatia-verso-gli-altri");

    private static final List<String> THEORY_GUIDE_SLUGS = List.of("proiezione-psicologica", "main-character-syndrome", "pick-me-behaviour", "triade-oscura", "lutto-dopo-una-perdita", "attacchi-panico-agorafobia", "misofonia", "gioco-azzardo-danni-supporto", "perimenopausa-benessere-psicologico", "positivita-tossica", "tratti-associati-psicopatia-adulto", "tratti-schizoidi-personalita-adulti", "tratti-schizotipici-personalita-adulti", "tratti-istrionici-personalita-adulti");
    private static final List<String> DIGITAL_GUIDE_SLUGS = List.of("doomscrolling");

    @Autowired
    private GuideCatalogue guides;

    @Autowired
    private WebApplicationContext context;

    @Test
    void selectedGuidesHaveDistinctContributionsVisibleInFallbackAndReactData() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        List<String> contributions = SLUGS.stream()
                .map(slug -> guides.findBySlug(slug).orElseThrow())
                .map(InformationGuide::originalContribution)
                .toList();

        assertThat(contributions).allSatisfy(text -> assertThat(text).isNotBlank());
        assertThat(contributions).doesNotHaveDuplicates();

        for (String slug : SLUGS) {
            String contribution = guides.findBySlug(slug).orElseThrow().originalContribution();
            mvc.perform(get("/approfondimenti/{slug}", slug))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("class=\"guide-section guide-original-contribution\"")))
                    .andExpect(content().string(containsString("Il contributo di Spazio Test")))
                    .andExpect(content().string(containsString(contribution)))
                    .andExpect(content().string(containsString("originalContribution")));
        }
    }

    @Test
    void testIntroductionsExplainTheOriginalQuestions() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        for (String slug : SLUGS) {
            if (slug.equals("esperienze-avverse-infanzia")) continue;
            InformationGuide guide = guides.findBySlug(slug).orElseThrow();
            mvc.perform(get("/test/{id}", guide.testId()))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("Le domande sono originali")));
        }
    }

    @Test
    void relationshipGuidesHaveDistinctContributionsInFallbackAndReactData() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        List<String> contributions = RELATIONSHIP_SLUGS.stream()
                .map(slug -> guides.findBySlug(slug).orElseThrow().originalContribution())
                .toList();

        assertThat(contributions).allSatisfy(text -> assertThat(text).isNotBlank());
        assertThat(contributions).doesNotHaveDuplicates();

        for (String slug : RELATIONSHIP_SLUGS) {
            String contribution = guides.findBySlug(slug).orElseThrow().originalContribution();
            mvc.perform(get("/approfondimenti/{slug}", slug))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("class=\"guide-section guide-original-contribution\"")))
                    .andExpect(content().string(containsString("Il contributo di Spazio Test")))
                    .andExpect(content().string(containsString(contribution)))
                    .andExpect(content().string(containsString("originalContribution")))
                    .andExpect(content().string(containsString("Fonti consultate")));
        }
    }

    @Test
    void ambiguousDynamicsGuidesHaveDistinctContributionsInFallbackAndReactData() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        List<String> contributions = AMBIGUOUS_DYNAMICS_SLUGS.stream()
                .map(slug -> guides.findBySlug(slug).orElseThrow().originalContribution())
                .toList();

        assertThat(contributions).allSatisfy(text -> assertThat(text).isNotBlank());
        assertThat(contributions).doesNotHaveDuplicates();

        for (String slug : AMBIGUOUS_DYNAMICS_SLUGS) {
            String contribution = guides.findBySlug(slug).orElseThrow().originalContribution();
            mvc.perform(get("/approfondimenti/{slug}", slug))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("class=\"guide-section guide-original-contribution\"")))
                    .andExpect(content().string(containsString("Il contributo di Spazio Test")))
                    .andExpect(content().string(containsString(contribution)))
                    .andExpect(content().string(containsString("originalContribution")))
                    .andExpect(content().string(containsString("Fonti consultate")));
        }
    }

    @Test
    void selfEvaluationGuidesHaveDistinctContributionsInFallbackAndReactData() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        List<String> contributions = SELF_EVALUATION_SLUGS.stream()
                .map(slug -> guides.findBySlug(slug).orElseThrow().originalContribution())
                .toList();

        assertThat(contributions).allSatisfy(text -> assertThat(text).isNotBlank());
        assertThat(contributions).doesNotHaveDuplicates();

        for (String slug : SELF_EVALUATION_SLUGS) {
            String contribution = guides.findBySlug(slug).orElseThrow().originalContribution();
            mvc.perform(get("/approfondimenti/{slug}", slug))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("class=\"guide-section guide-original-contribution\"")))
                    .andExpect(content().string(containsString("Il contributo di Spazio Test")))
                    .andExpect(content().string(containsString(contribution)))
                    .andExpect(content().string(containsString("originalContribution")))
                    .andExpect(content().string(containsString("Fonti consultate")));
        }
    }

    @Test
    void wellbeingGuidesCompleteSnapshotCoverageAndRenderDistinctContributions() throws Exception {
        MockMvc mvc = webAppContextSetup(context).build();
        List<String> snapshotSlugs = Stream.of(SLUGS, RELATIONSHIP_SLUGS,
                        AMBIGUOUS_DYNAMICS_SLUGS, SELF_EVALUATION_SLUGS, WELLBEING_SLUGS, THEORY_GUIDE_SLUGS, DIGITAL_GUIDE_SLUGS)
                .flatMap(List::stream)
                .toList();
        Set<String> catalogueSlugs = guides.findAll().stream()
                .map(InformationGuide::slug)
                .collect(Collectors.toSet());

        assertThat(snapshotSlugs).hasSize(107).doesNotHaveDuplicates();
        assertThat(catalogueSlugs).containsExactlyInAnyOrderElementsOf(snapshotSlugs);

        List<String> contributions = guides.findAll().stream()
                .map(InformationGuide::originalContribution)
                .toList();
        assertThat(contributions).allSatisfy(text -> assertThat(text).isNotBlank());
        assertThat(contributions).doesNotHaveDuplicates();

        for (String slug : WELLBEING_SLUGS) {
            String contribution = guides.findBySlug(slug).orElseThrow().originalContribution();
            mvc.perform(get("/approfondimenti/{slug}", slug))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("class=\"guide-section guide-original-contribution\"")))
                    .andExpect(content().string(containsString("Il contributo di Spazio Test")))
                    .andExpect(content().string(containsString(contribution)))
                    .andExpect(content().string(containsString("originalContribution")))
                    .andExpect(content().string(containsString("Fonti consultate")));
        }
    }
}
