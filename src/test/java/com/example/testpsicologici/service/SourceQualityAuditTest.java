package com.example.testpsicologici.service;

import com.example.testpsicologici.model.GuideReference;
import com.example.testpsicologici.model.InformationGuide;
import com.example.testpsicologici.model.PsychologicalTest;
import com.example.testpsicologici.model.TestReference;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SourceQualityAuditTest {

    private static final Map<String, String> ITALIAN_OR_EUROPEAN_EVIDENCE = Map.ofEntries(
            Map.entry("tratti-autistici-adulti", "www.iss.it"),
            Map.entry("tratti-adhd-adulti", "39942433"),
            Map.entry("tratti-ossessivo-compulsivi", "18701254"),
            Map.entry("autostima", "25580614"),
            Map.entry("dipendenza-affettiva", "www.salute.gov.it"),
            Map.entry("assertivita", "21721362"),
            Map.entry("intelligenza-emotiva", "23536991"),
            Map.entry("perfezionismo", "33835908"),
            Map.entry("ansia-sociale", "italian-social-phobia-inventory"),
            Map.entry("dinamiche-narcisistiche-partner", "www.istat.it"),
            Map.entry("ansia-generalizzata", "37149049"),
            Map.entry("umore-depresso", "www.iss.it"),
            Map.entry("people-pleasing", "30518269"),
            Map.entry("sindrome-impostore", "s12144-025-07865-1"),
            Map.entry("autosabotaggio", "27630595"),
            Map.entry("tratti-borderline-adulti", "28604275"),
            Map.entry("paura-abbandono", "36407970"),
            Map.entry("fomo", "31704432"),
            Map.entry("intelligenza-linguistica", "www.inapp.gov.it"),
            Map.entry("intelligenza-intrapersonale", "26379571"),
            Map.entry("resilienza-psicologica", "27031088"),
            Map.entry("gelosia-partner", "fpsyg.2022.1013584"),
            Map.entry("soddisfazione-vita", "flore.unifi.it"),
            Map.entry("ptsd-adulti", "ijerph19095282"),
            Map.entry("stili-attaccamento", "25074302"),
            Map.entry("limerenza", "salute.gov.it"),
            Map.entry("parentificazione", "fpsyt.2022.1079608"),
            Map.entry("gaslighting", "20112084.6306"),
            Map.entry("love-bombing", "www.istat.it"),
            Map.entry("breadcrumbing", "2516636"),
            Map.entry("orbiting", "02654075211000417"),
            Map.entry("hoovering", "662237"),
            Map.entry("compatibilita-coppia", "iris.unito.it"),
            Map.entry("relazione-dannosa-benessere", "ijerph182312717"),
            Map.entry("invalidazione-emotiva-subita", "s12144-020-01238-6"),
            Map.entry("triangolazione-subita", "1896180020153306"),
            Map.entry("tratti-evitanti-personalita-adulti", "fpsyg.2018.00341"),
            Map.entry("tratti-paranoidi-personalita-adulti", "10.1002/cpp.2913"),
            Map.entry("disponibilita-emotiva", "ripppo.2019.392"),
            Map.entry("alessitimia", "21396720"),
            Map.entry("situationship", "tpmap.org"),
            Map.entry("codipendenza-relazionale", "s10591-017-9403-4"),
            Map.entry("esperienze-avverse-infanzia", "s12144-025-08250-8"),
            Map.entry("burnout-percepito", "ijerph18189469"),
            Map.entry("empatia-percepita", "a000348"),
            Map.entry("introversione-estroversione", "s12144-025-07584-7"),
            Map.entry("autocompassione", "s12671-025-02516-9"),
            Map.entry("ruminazione-mentale", "s41811-023-00162-4"),
            Map.entry("dismorfofobia", "bodyim.2011.04.007"),
            Map.entry("bisogno-controllo", "journal.pmen.0000325"),
            Map.entry("camaleonte-sociale", "10.1482/26764"),
            Map.entry("autoefficacia-percepita", "jcm14061988"),
            Map.entry("speranza-obiettivi", "s10902-021-00405-1"),
            Map.entry("ottimismo", "CS1722402"),
            Map.entry("gratitudine", "CS921617"),
            Map.entry("assaporare-momenti-positivi", "s40359-023-01225-z"),
            Map.entry("significato-vita", "0033294118821302"),
            Map.entry("curiosita-esplorazione", "10.2196/80120"),
            Map.entry("esperienze-flow", "journal.pone.0182201"),
            Map.entry("presenza-mentale", "s12671-013-0270-2"),
            Map.entry("flessibilita-psicologica", "jcbs.2021.05.007"),
            Map.entry("supporto-sociale-percepito", "10.1482/38446"),
            Map.entry("apprezzamento-corpo", "bodyim.2021.01.005"),
            Map.entry("motivazione-personale", "ijerph19041937"),
            Map.entry("coinvolgimento-lavoro", "1015-5759/a000020"),
            Map.entry("recupero-dopo-lavoro", "CDI-01-2015-0011"),
            Map.entry("preoccupazione-clima", "j.joclim.2022.100140"),
            Map.entry("dolore-persistente-interferenza", "12244292"),
            Map.entry("noia-attivita-quotidiane", "clinicalneuropsychiatry.org/download/validation-of-the-italian-version-of-the-multidimensional-state-boredom-scale-msbs/"),
            Map.entry("equita-percepita-lavoro", "IJOA-01-2017-1113"),
            Map.entry("conflitto-lavoro-famiglia", "2158244019861495"),
            Map.entry("solitudine-emotiva-sociale", "10.3389/fpsyg.2021.655410"),
            Map.entry("carico-caregiver-familiare", "15847122"),
            Map.entry("stress-percepito", "s12144-019-0132-8"),
            Map.entry("sonno-riposo", "s41598-020-72612-4"),
            Map.entry("rapporto-rabbia", "s12888-025-07465-0"),
            Map.entry("confronto-sociale", "107491"),
            Map.entry("stili-decisionali", "paid.2007.10.017")
    );

    @Autowired
    private TestCatalogue testCatalogue;

    @Autowired
    private GuideCatalogue guideCatalogue;

    @Test
    void everyQuestionnaireHasTraceableSourcesAndDocumentedContextualEvidence() {
        assertThat(testCatalogue.findAll()).hasSize(77).allSatisfy(test -> {
            assertThat(test.references()).hasSizeGreaterThanOrEqualTo(3);
            assertThat(test.references()).extracting(TestReference::url)
                    .allMatch(url -> url.startsWith("https://"))
                    .doesNotHaveDuplicates()
                    .anyMatch(url -> url.contains(ITALIAN_OR_EUROPEAN_EVIDENCE.get(test.id())));
            assertThat(test.references()).extracting(TestReference::contribution)
                    .allMatch(contribution -> contribution != null && contribution.length() >= 40)
                    .noneMatch(contribution -> contribution.startsWith("Fonte consultata per definire"));
        });
    }

    @Test
    void everyGuideHasTraceableSpecificSourcesAndNoThirdPartyScientificCopies() {
        assertThat(guideCatalogue.findAll()).hasSize(107).allSatisfy(guide -> {
            assertThat(guide.references()).hasSizeGreaterThanOrEqualTo(3);
            assertThat(guide.references()).extracting(GuideReference::url)
                    .allMatch(url -> url.startsWith("https://"))
                    .doesNotHaveDuplicates()
                    .noneMatch(url -> url.contains("psychologytoday.com"));
            assertThat(guide.references()).extracting(GuideReference::contribution)
                    .allMatch(contribution -> contribution != null && contribution.length() >= 40);
        });
    }

    @Test
    void everyQuestionnaireHasItsOwnGuideAndContextLimitIsVisibleWhereEvidenceIsSparse() {
        assertThat(guideCatalogue.findAll()).extracting(InformationGuide::testId)
                .containsExactlyInAnyOrderElementsOf(java.util.stream.Stream.concat(
                        testCatalogue.findAll().stream().map(PsychologicalTest::id),
                        java.util.stream.Stream.of("esperienze-avverse-infanzia", "stonewalling", "silent-treatment", "trauma-bonding", "rinforzo-intermittente-relazioni", "guilt-tripping", "ricatto-emotivo", "proiezione-psicologica", "blame-shifting", "darvo", "mirroring-relazioni", "fawning-risposta-stress", "emotional-dumping", "main-character-syndrome", "pick-me-behaviour", "weaponized-incompetence", "lavoro-emotivo", "red-green-beige-flags", "doomscrolling", "triade-oscura", "lutto-dopo-una-perdita", "attacchi-panico-agorafobia", "misofonia", "gioco-azzardo-danni-supporto", "perimenopausa-benessere-psicologico", "positivita-tossica", "tratti-associati-psicopatia-adulto", "tratti-schizoidi-personalita-adulti", "tratti-schizotipici-personalita-adulti", "tratti-istrionici-personalita-adulti")).toList());

        InformationGuide peoplePleasing = guideCatalogue.findBySlug("people-pleasing").orElseThrow();
        assertThat(peoplePleasing.sections().stream()
                .flatMap(section -> section.paragraphs().stream()))
                .anyMatch(paragraph -> paragraph.contains("validazione italiana consolidata"));
    }
}
