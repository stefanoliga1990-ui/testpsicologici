package com.example.testpsicologici.service;

import com.example.testpsicologici.model.PsychologicalTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class TopicClusterCatalogueTest {

    @Autowired
    private TopicClusterCatalogue topicClusterCatalogue;

    @Autowired
    private TestCatalogue testCatalogue;

    @Test
    void everyPublishedTestBelongsToExactlyOneCluster() {
        List<String> activeTestIds = testCatalogue.findAll().stream()
                .map(PsychologicalTest::id)
                .toList();
        List<String> clusteredTestIds = topicClusterCatalogue.findAll().stream()
                .flatMap(cluster -> cluster.testIds().stream())
                .toList();

        assertThat(clusteredTestIds).doesNotHaveDuplicates();
        assertThat(clusteredTestIds).containsExactlyInAnyOrderElementsOf(activeTestIds);
    }

    @Test
    void relatedTestsStayInTheSameClusterWithoutIncludingTheCurrentTest() {
        for (PsychologicalTest test : testCatalogue.findAll()) {
            var cluster = topicClusterCatalogue.findByTestId(test.id()).orElseThrow();
            var relatedIds = topicClusterCatalogue.findRelatedTestIds(test.id(), 3);

            if ("burnout-percepito".equals(test.id())) {
                assertThat(cluster.slug()).isEqualTo("lavoro-studio-e-stress");
                assertThat(relatedIds).containsExactly("resilienza-psicologica", "umore-depresso", "soddisfazione-vita");
                continue;
            }

            assertThat(relatedIds)
                    .doesNotContain(test.id())
                    .doesNotHaveDuplicates()
                    .allMatch(cluster.testIds()::contains)
                    .hasSize(Math.min(3, cluster.testIds().size() - 1));
        }
    }

    @Test
    void relationalAmbiguityTestsBelongToTheirDedicatedCluster() {
        var cluster = topicClusterCatalogue.findByTestId("gaslighting").orElseThrow();

        assertThat(cluster.slug()).isEqualTo("ambiguita-e-manipolazione-relazionale");
        assertThat(cluster.title()).isEqualTo("Ambiguità e manipolazione relazionale");
        assertThat(cluster.testIds()).containsExactly("relazione-dannosa-benessere", "gaslighting", "love-bombing", "breadcrumbing", "orbiting", "hoovering", "invalidazione-emotiva-subita", "triangolazione-subita");
        assertThat(topicClusterCatalogue.findByTestId("relazione-dannosa-benessere")).contains(cluster);
        assertThat(topicClusterCatalogue.findByTestId("breadcrumbing")).contains(cluster);
        assertThat(topicClusterCatalogue.findByTestId("love-bombing")).contains(cluster);
        assertThat(topicClusterCatalogue.findByTestId("orbiting")).contains(cluster);
        assertThat(topicClusterCatalogue.findByTestId("hoovering")).contains(cluster);
        assertThat(topicClusterCatalogue.findByTestId("invalidazione-emotiva-subita")).contains(cluster);
        assertThat(topicClusterCatalogue.findByTestId("triangolazione-subita")).contains(cluster);
        assertThat(topicClusterCatalogue.findByTestId("limerenza").orElseThrow().testIds())
                .doesNotContain("relazione-dannosa-benessere", "gaslighting", "love-bombing", "breadcrumbing", "orbiting", "hoovering", "invalidazione-emotiva-subita", "triangolazione-subita");
        assertThat(topicClusterCatalogue.findRelatedTestIds("relazione-dannosa-benessere", 3))
                .containsExactly("gaslighting", "triangolazione-subita", "love-bombing");
        assertThat(topicClusterCatalogue.findRelatedTestIds("triangolazione-subita", 3))
                .containsExactly("relazione-dannosa-benessere", "invalidazione-emotiva-subita", "gaslighting");
    }

    @Test
    void coupleCompatibilityBelongsToRelationshipsAndUsesNearbyRelationalSuggestions() {
        var cluster = topicClusterCatalogue.findByTestId("compatibilita-coppia").orElseThrow();

        assertThat(cluster.slug()).isEqualTo("relazioni-e-attaccamento");
        assertThat(cluster.title()).isEqualTo("Relazioni e attaccamento");
        assertThat(topicClusterCatalogue.findRelatedTestIds("compatibilita-coppia", 3))
                .containsExactly("gelosia-partner", "dipendenza-affettiva", "dinamiche-narcisistiche-partner");
    }

    @Test
    void emotionalAvailabilityBelongsToRelationshipsAndUsesNearbySuggestions() {
        var cluster = topicClusterCatalogue.findByTestId("disponibilita-emotiva").orElseThrow();

        assertThat(cluster.slug()).isEqualTo("relazioni-e-attaccamento");
        assertThat(cluster.title()).isEqualTo("Relazioni e attaccamento");
        assertThat(topicClusterCatalogue.findRelatedTestIds("disponibilita-emotiva", 3))
                .containsExactly("parentificazione", "stili-attaccamento", "paura-abbandono");
    }

    @Test
    void alexithymiaBelongsToEmotionsAndUsesConceptuallyNearbySuggestions() {
        var cluster = topicClusterCatalogue.findByTestId("alessitimia").orElseThrow();

        assertThat(cluster.slug()).isEqualTo("emozioni-risorse-e-benessere");
        assertThat(cluster.title()).isEqualTo("Emozioni, risorse e benessere");
        assertThat(topicClusterCatalogue.findRelatedTestIds("alessitimia", 3))
                .containsExactly("intelligenza-intrapersonale", "intelligenza-emotiva", "assertivita");
    }

    @Test
    void personalityTraitsUseTheirDedicatedClusterAndAreMutuallyRelated() {
        var cluster = topicClusterCatalogue.findByTestId("tratti-evitanti-personalita-adulti").orElseThrow();

        assertThat(cluster.slug()).isEqualTo("personalita-e-tratti");
        assertThat(cluster.title()).isEqualTo("Personalità e tratti");
        assertThat(cluster.testIds()).containsExactly(
                "introversione-estroversione", "tratti-borderline-adulti", "tratti-evitanti-personalita-adulti", "tratti-paranoidi-personalita-adulti");
        assertThat(topicClusterCatalogue.findByTestId("tratti-borderline-adulti")).contains(cluster);
        assertThat(topicClusterCatalogue.findRelatedTestIds("tratti-evitanti-personalita-adulti", 3))
                .containsExactly("tratti-paranoidi-personalita-adulti", "tratti-borderline-adulti", "introversione-estroversione");
    }
}
