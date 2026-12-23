package com.example.testpsicologici.service;

import com.example.testpsicologici.model.PsychologicalTest;
import com.example.testpsicologici.model.TestAttempt;
import com.example.testpsicologici.model.TestResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

@SpringBootTest
class TestResultServiceTest {

    @Autowired
    private TestCatalogue catalogue;

    @Autowired
    private TestResultService resultService;

    @Test
    void allIntroductoryCardsAreConciseAndKeepTheirInformativePurpose() {
        assertThat(catalogue.findAll()).hasSize(77).allSatisfy(test -> {
            String introductoryText = test.introductoryText();
            long sentenceCount = introductoryText.chars()
                    .filter(character -> character == '.' || character == '!' || character == '?')
                    .count();

            assertThat(introductoryText).isNotBlank().contains("informativ");
            assertThat(introductoryText.length()).isLessThanOrEqualTo(560);
            assertThat(sentenceCount).isLessThanOrEqualTo(3);
        });
    }

    @Test
    void autismTestIsLoadedFromDatabaseWithItsInternalStructure() {
        PsychologicalTest test = catalogue.findById("tratti-autistici-adulti");

        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("2.7");
        assertThat(test.title()).isEqualTo("Autismo nell'adulto: tratti associati");
        assertThat(test.seoTitle()).startsWith("Test autismo adulti online");
        assertThat(test.seoDescription()).contains("senza registrazione");
        assertThat(test.references()).hasSize(3);
        assertThat(test.references()).extracting(reference -> reference.title())
                .anyMatch(title -> title.contains("ISS/SNLG"));
        assertThat(test.references()).allSatisfy(reference ->
                assertThat(reference.contribution()).isNotBlank());
    }

    @Test
    void lowAnswersSelectLowGeneralAndFourSpecificAnalyses() {
        TestResult result = analyzeWithAnswers(1, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("I tratti autistici esplorati sembrano poco presenti");
        assertThat(result.percentage()).isZero();
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults()).allSatisfy(area -> assertThat(area.percentage()).isZero());
    }

    @Test
    void oneHighAreaSelectsFocusedProfile() {
        TestResult result = analyzeWithAnswers(5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("I tratti autistici esplorati sembrano più presenti in una o due aree");
        assertThat(result.areaResults().get(0).title()).isEqualTo("Interazione sociale e reciprocità emotiva");
        assertThat(result.areaResults().get(0).description()).contains("spazio nella conversazione");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
    }

    @Test
    void highAnswersAcrossAreasSelectBroadProfile() {
        TestResult result = analyzeWithAnswers(5, 5, 5, 5);

        assertThat(result.general().title()).isEqualTo("I tratti autistici esplorati sembrano frequentemente presenti in più aree");
        assertThat(result.percentage()).isEqualTo(100);
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults()).allSatisfy(area -> assertThat(area.percentage()).isEqualTo(100));
    }

    @Test
    void adhdTestIsLoadedFromDatabaseWithItsInternalStructure() {
        PsychologicalTest test = catalogue.findById("tratti-adhd-adulti");

        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("2.6");
    }

    @Test
    void adhdFocusedProfileUsesTheMostRelevantAreaFirst() {
        TestResult result = analyzeWithAnswersForTest("tratti-adhd-adulti", 5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le esperienze associate all'ADHD sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(0).title()).isEqualTo("Attenzione sostenuta e distraibilità");
        assertThat(result.areaResults().get(0).description()).contains("distraibilità frequente");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
    }

    @Test
    void adhdHighAnswersAcrossAreasSelectBroadProfile() {
        TestResult result = analyzeWithAnswersForTest("tratti-adhd-adulti", 5, 5, 5, 5);

        assertThat(result.general().title()).isEqualTo("Le esperienze associate all'ADHD sembrano frequentemente presenti in più aree");
    }

    @Test
    void obsessiveCompulsiveTestIsLoadedWithTwentyFourQuestionsAndFourAreas() {
        PsychologicalTest test = catalogue.findById("tratti-ossessivo-compulsivi");

        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.7");
    }

    @Test
    void obsessiveCompulsiveFocusedProfileShowsTheMostRelevantAreaFirst() {
        TestResult result = analyzeWithAnswersForTest("tratti-ossessivo-compulsivi", 5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le esperienze ossessivo-compulsive sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(0).title()).isEqualTo("Pensieri intrusivi, dubbio e bisogno di certezza");
        assertThat(result.areaResults().get(0).description()).contains("pensieri intrusivi o dubbi ricorrenti");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
    }

    @Test
    void obsessiveCompulsiveLowAnswersSelectLowProfileAndEmptyBars() {
        TestResult result = analyzeWithAnswersForTest("tratti-ossessivo-compulsivi", 1, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le esperienze ossessivo-compulsive sembrano poco presenti");
        assertThat(result.areaResults()).allSatisfy(area -> assertThat(area.percentage()).isZero());
    }

    @Test
    void obsessiveCompulsiveHighAnswersAcrossAreasSelectBroadProfile() {
        TestResult result = analyzeWithAnswersForTest("tratti-ossessivo-compulsivi", 5, 5, 5, 5);

        assertThat(result.general().title()).isEqualTo("Le esperienze ossessivo-compulsive sembrano frequentemente presenti in più aree");
        assertThat(result.areaResults()).allSatisfy(area -> assertThat(area.percentage()).isEqualTo(100));
    }

    @Test
    void selfEsteemTestIsLoadedWithTwentyFourQuestionsAndSpecificLabels() {
        PsychologicalTest test = catalogue.findById("autostima");

        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.overallMetricLabel()).isEqualTo("Difficoltà complessive relative all'autostima");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle difficoltà");
    }

    @Test
    void selfEsteemFocusedProfileShowsTheMostRelevantAreaFirst() {
        TestResult result = analyzeWithAnswersForTest("autostima", 5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le difficoltà legate all'autostima sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(0).title()).isEqualTo("Valore personale e autoaccettazione");
        assertThat(result.areaResults().get(0).description()).contains("dignità personale");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
    }

    @Test
    void selfEsteemLowAndBroadProfilesFollowTheGeneralRules() {
        TestResult low = analyzeWithAnswersForTest("autostima", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("autostima", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le difficoltà legate all'autostima sembrano poco presenti");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le difficoltà legate all'autostima sembrano frequentemente presenti in più aree");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void emotionalDependenceTestIsLoadedWithTwentyFourQuestionsAndSpecificLabels() {
        PsychologicalTest test = catalogue.findById("dipendenza-affettiva");

        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle dinamiche esplorate");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle dinamiche");
    }

    @Test
    void emotionalDependenceFocusedProfileShowsTheMostRelevantAreaFirst() {
        TestResult result = analyzeWithAnswersForTest("dipendenza-affettiva", 5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le dinamiche di dipendenza affettiva sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(0).title()).isEqualTo("Paura della separazione e bisogno di rassicurazione");
        assertThat(result.areaResults().get(0).description()).contains("paura frequente della separazione");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
    }

    @Test
    void emotionalDependenceLowAndBroadProfilesFollowTheGeneralRules() {
        TestResult low = analyzeWithAnswersForTest("dipendenza-affettiva", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("dipendenza-affettiva", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le dinamiche di dipendenza affettiva sembrano poco presenti");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le dinamiche di dipendenza affettiva sembrano frequentemente presenti in più aree");
        assertThat(broad.general().detail()).contains("Controllo, minacce e violenza non sono colpa tua");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void assertivenessTestIsLoadedWithTwentyFourQuestionsAndPositiveLabels() {
        PsychologicalTest test = catalogue.findById("assertivita");

        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva dei comportamenti assertivi");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza dei comportamenti assertivi");
    }

    @Test
    void assertivenessFocusedProfileShowsTheStrongestAreaFirst() {
        TestResult result = analyzeWithAnswersForTest("assertivita", 5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le risorse assertive sembrano più espresse in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(0).title()).isEqualTo("Espressione di opinioni, bisogni ed emozioni");
        assertThat(result.areaResults().get(0).description()).contains("buona capacità di rendere visibili");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
    }

    @Test
    void assertivenessLowAndBroadProfilesFollowThePositiveScoringDirection() {
        TestResult low = analyzeWithAnswersForTest("assertivita", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("assertivita", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le risorse assertive sembrano poco espresse");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le risorse assertive sembrano frequentemente espresse in più aree");
        assertThat(broad.general().detail()).contains("ascoltare, negoziare");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void emotionalIntelligenceTestIsLoadedWithTwentyFourQuestionsAndPositiveLabels() {
        PsychologicalTest test = catalogue.findById("intelligenza-emotiva");

        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle competenze emotive esplorate");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle competenze emotive");
    }

    @Test
    void emotionalIntelligenceFocusedProfileShowsTheStrongestAreaFirst() {
        TestResult result = analyzeWithAnswersForTest("intelligenza-emotiva", 5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le competenze emotive percepite sembrano più espresse in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(0).title()).isEqualTo("Percezione e consapevolezza emotiva");
        assertThat(result.areaResults().get(0).description()).contains("buona attenzione ai segnali corporei");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
    }

    @Test
    void emotionalIntelligenceLowAndBroadProfilesFollowThePositiveScoringDirection() {
        TestResult low = analyzeWithAnswersForTest("intelligenza-emotiva", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("intelligenza-emotiva", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le competenze emotive percepite sembrano poco espresse");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le competenze emotive percepite sembrano frequentemente espresse in più aree");
        assertThat(broad.general().detail()).contains("non è una misura oggettiva di abilità");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void perfectionismTestIsLoadedWithTwentyFourQuestionsAndSpecificLabels() {
        PsychologicalTest test = catalogue.findById("perfezionismo");

        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle dinamiche perfezionistiche");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle dinamiche perfezionistiche");
    }

    @Test
    void perfectionismFocusedProfileShowsTheMostRelevantAreaFirst() {
        TestResult result = analyzeWithAnswersForTest("perfezionismo", 5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le dinamiche perfezionistiche sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(0).title()).isEqualTo("Standard elevati e valore legato ai risultati");
        assertThat(result.areaResults().get(0).description()).contains("standard frequentemente molto elevati");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
    }

    @Test
    void perfectionismLowAndBroadProfilesFollowTheGeneralRules() {
        TestResult low = analyzeWithAnswersForTest("perfezionismo", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("perfezionismo", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le dinamiche perfezionistiche sembrano poco presenti");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le dinamiche perfezionistiche sembrano frequentemente presenti in più aree");
        assertThat(broad.general().detail()).contains("procrastinazione, esaurimento");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void socialAnxietyTestIsLoadedWithTwentyFourQuestionsAndSpecificLabels() {
        PsychologicalTest test = catalogue.findById("ansia-sociale");

        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle esperienze di ansia sociale");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle esperienze");
    }

    @Test
    void socialAnxietyFocusedProfileShowsTheMostRelevantAreaFirst() {
        TestResult result = analyzeWithAnswersForTest("ansia-sociale", 5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le esperienze di ansia sociale sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(0).title()).isEqualTo("Paura del giudizio e dell'imbarazzo");
        assertThat(result.areaResults().get(0).description()).contains("paura frequente di essere giudicato");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
    }

    @Test
    void socialAnxietyLowAndBroadProfilesFollowTheGeneralRules() {
        TestResult low = analyzeWithAnswersForTest("ansia-sociale", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("ansia-sociale", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le esperienze di ansia sociale sembrano poco presenti");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le esperienze di ansia sociale sembrano frequentemente presenti in più aree");
        assertThat(broad.general().detail()).contains("L'ansia sociale è trattabile");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void perceivedNarcissisticDynamicsTestIsLoadedWithTwentyFourQuestionsAndSafeLabels() {
        PsychologicalTest test = catalogue.findById("dinamiche-narcisistiche-partner");

        assertThat(test.title()).isEqualTo("Dinamiche narcisistiche percepite nella relazione di coppia");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.introductoryText()).contains("non può diagnosticare", "episodi concreti e ricorrenti", "112", "1522");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle dinamiche osservate");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle dinamiche osservate");
    }

    @Test
    void perceivedNarcissisticDynamicsFocusedProfileKeepsTheoreticalAreaOrder() {
        TestResult result = analyzeWithAnswersForTest("dinamiche-narcisistiche-partner", 1, 1, 1, 5);

        assertThat(result.general().title()).isEqualTo("Le dinamiche narcisistiche percepite sembrano più presenti in una o due aree della relazione");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(3).title()).isEqualTo("Confini, controllo e impatto sulla relazione");
        assertThat(result.areaResults().get(3).description()).contains("indipendentemente da qualsiasi etichetta diagnostica");
        assertThat(result.areaResults().get(3).percentage()).isEqualTo(100);
    }

    @Test
    void perceivedNarcissisticDynamicsLowAndBroadProfilesAvoidDiagnosingThePartner() {
        TestResult low = analyzeWithAnswersForTest("dinamiche-narcisistiche-partner", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("dinamiche-narcisistiche-partner", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le dinamiche narcisistiche percepite sembrano poco presenti nella relazione");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le dinamiche narcisistiche percepite sembrano frequentemente presenti in più aree della relazione");
        assertThat(broad.general().detail()).contains("non dimostra", "112", "1522");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void generalizedAnxietyTestIsLoadedWithTwentyFourQuestionsAndSpecificLabels() {
        PsychologicalTest test = catalogue.findById("ansia-generalizzata");

        assertThat(test.title()).isEqualTo("Disturbo d'ansia generalizzata: test informativo");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.introductoryText()).contains("ultimi sei mesi", "condizioni mediche", "non diagnostico");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle esperienze di ansia");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle esperienze");
    }

    @Test
    void generalizedAnxietyFocusedProfileShowsTheMostRelevantAreaFirst() {
        TestResult result = analyzeWithAnswersForTest("ansia-generalizzata", 5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le esperienze associate all'ansia generalizzata sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(0).title()).isEqualTo("Preoccupazione diffusa e difficoltà di controllo");
        assertThat(result.areaResults().get(0).description()).contains("preoccupazione frequente");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
    }

    @Test
    void generalizedAnxietyLowAndBroadProfilesFollowTheGeneralRules() {
        TestResult low = analyzeWithAnswersForTest("ansia-generalizzata", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("ansia-generalizzata", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le esperienze associate all'ansia generalizzata sembrano poco presenti");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le esperienze associate all'ansia generalizzata sembrano frequentemente presenti in più aree");
        assertThat(broad.general().detail()).contains("escludere altre cause", "non diagnostico");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void depressedMoodTestIsLoadedWithTwentyFourQuestionsAndSafetyInformation() {
        PsychologicalTest test = catalogue.findById("umore-depresso");

        assertThat(test.title()).isEqualTo("Depressione: test informativo sui sintomi");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.introductoryText()).contains("ultime due settimane", "non valuta il rischio suicidario", "112", "Pronto Soccorso");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle esperienze legate all'umore");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle esperienze");
    }

    @Test
    void depressedMoodFocusedProfileShowsTheMostRelevantAreaFirst() {
        TestResult result = analyzeWithAnswersForTest("umore-depresso", 5, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le esperienze di umore depresso sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(0).title()).isEqualTo("Tono dell'umore e capacità di provare piacere");
        assertThat(result.areaResults().get(0).description()).contains("calo frequente del tono dell'umore");
        assertThat(result.areaResults().get(0).percentage()).isEqualTo(100);
        assertThat(result.general().detail()).contains("non valuta il rischio suicidario", "112");
    }

    @Test
    void depressedMoodLowAndBroadProfilesAlwaysIncludeSafetyInformation() {
        TestResult low = analyzeWithAnswersForTest("umore-depresso", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("umore-depresso", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le esperienze di umore depresso sembrano poco presenti");
        assertThat(low.general().detail()).contains("non valuta il rischio suicidario", "Pronto Soccorso");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le esperienze di umore depresso sembrano frequentemente presenti in più aree");
        assertThat(broad.general().detail()).contains("problemi depressivi sono trattabili", "112");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void peoplePleasingTestIsLoadedWithTwentyFourQuestionsAndSpecificLabels() {
        PsychologicalTest test = catalogue.findById("people-pleasing");

        assertThat(test.title()).isEqualTo("People pleasing e bisogno di approvazione");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.introductoryText()).contains("non una diagnosi", "differenze di potere", "strategia protettiva");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle dinamiche di compiacenza");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle dinamiche");
    }

    @Test
    void peoplePleasingFocusedProfileKeepsTheoreticalAreaOrder() {
        TestResult result = analyzeWithAnswersForTest("people-pleasing", 1, 1, 1, 5);

        assertThat(result.general().title()).isEqualTo("Le dinamiche di people pleasing sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(3).title()).isEqualTo("Sovraresponsabilità e trascuratezza di sé");
        assertThat(result.areaResults().get(3).description()).contains("sovraresponsabilità frequente");
        assertThat(result.areaResults().get(3).percentage()).isEqualTo(100);
    }

    @Test
    void peoplePleasingLowAndBroadProfilesFollowTheGeneralRules() {
        TestResult low = analyzeWithAnswersForTest("people-pleasing", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("people-pleasing", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le dinamiche di people pleasing sembrano poco presenti");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le dinamiche di people pleasing sembrano frequentemente presenti in più aree");
        assertThat(broad.general().detail()).contains("forte squilibrio di potere", "non diagnostico");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void impostorPhenomenonTestIsLoadedWithTwentyFourQuestionsAndSpecificLabels() {
        PsychologicalTest test = catalogue.findById("sindrome-impostore");

        assertThat(test.title()).isEqualTo("Sindrome dell'impostore");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.introductoryText()).contains("fenomeno dell'impostore", "non è una diagnosi", "discriminazione", "non misura la tua competenza reale");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle esperienze di impostore");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle esperienze");
    }

    @Test
    void impostorPhenomenonFocusedProfileKeepsTheoreticalAreaOrder() {
        TestResult result = analyzeWithAnswersForTest("sindrome-impostore", 1, 5, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le esperienze del fenomeno dell'impostore sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(1).title()).isEqualTo("Dubbi di competenza e paura di essere smascherati");
        assertThat(result.areaResults().get(1).description()).contains("paura frequente di essere smascherato");
        assertThat(result.areaResults().get(1).percentage()).isEqualTo(100);
        assertThat(result.general().detail()).contains("non misura la competenza effettiva");
    }

    @Test
    void impostorPhenomenonLowAndBroadProfilesFollowTheGeneralRules() {
        TestResult low = analyzeWithAnswersForTest("sindrome-impostore", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("sindrome-impostore", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("Le esperienze del fenomeno dell'impostore sembrano poco presenti");
        assertThat(low.general().detail()).contains("ruolo nuovo");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("Le esperienze del fenomeno dell'impostore sembrano frequentemente presenti in più aree");
        assertThat(broad.general().detail()).contains("esclusione o discriminazione", "non diagnostico", "non stabilisce quanto sei competente");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void selfSabotageTestIsLoadedWithTwentyFourQuestionsAndContextualSafeguards() {
        PsychologicalTest test = catalogue.findById("autosabotaggio");

        assertThat(test.title()).isEqualTo("Autosabotaggio e ostacoli agli obiettivi");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).hasSize(4);
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.6");
        assertThat(test.introductoryText()).contains(
                "non una diagnosi",
                "non misura volontà o disciplina",
                "obiettivi scelti davvero da te",
                "può essere adattivo",
                "risorse disponibili");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva degli ostacoli autoalimentati");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza degli ostacoli");
    }

    @Test
    void selfSabotageFocusedProfileKeepsTheoreticalAreaOrder() {
        TestResult result = analyzeWithAnswersForTest("autosabotaggio", 1, 5, 1, 1);

        assertThat(result.general().title()).isEqualTo("I meccanismi di autosabotaggio esplorati sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).hasSize(4);
        assertThat(result.areaResults().get(1).title()).isEqualTo("Paura della valutazione e auto-handicapping");
        assertThat(result.areaResults().get(1).description()).contains("auto-handicapping frequente");
        assertThat(result.areaResults().get(1).percentage()).isEqualTo(100);
        assertThat(result.general().detail()).contains("Non attribuisce intenzioni", "carico reale");
    }

    @Test
    void selfSabotageLowAndBroadProfilesFollowTheGeneralRules() {
        TestResult low = analyzeWithAnswersForTest("autosabotaggio", 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("autosabotaggio", 5, 5, 5, 5);

        assertThat(low.general().title()).isEqualTo("I meccanismi di autosabotaggio esplorati sembrano poco presenti");
        assertThat(low.general().detail()).contains("abbandono di obiettivi non più realistici");
        assertThat(low.percentage()).isZero();
        assertThat(broad.general().title()).isEqualTo("I meccanismi di autosabotaggio esplorati sembrano frequentemente presenti in più aree");
        assertThat(broad.general().detail()).contains("non diagnostico", "difficoltà esecutive", "non misura la tua forza di volontà");
        assertThat(broad.percentage()).isEqualTo(100);
    }

    @Test
    void borderlineTraitsTestIsLoadedWithTwentyFourQuestionsAndSafetyLimits() {
        PsychologicalTest test = catalogue.findById("tratti-borderline-adulti");

        assertThat(test.title()).isEqualTo("Tratti associati al disturbo borderline di personalità");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("emozioni", "relazioni", "identita", "impulsi");
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.3");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "frequenza");
        assertThat(test.introductoryText()).contains(
                "non può confermare, escludere o stimare",
                "spiegazioni alternative",
                "Non valuta autolesionismo",
                "pensieri suicidari",
                "112",
                "Pronto Soccorso");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle esperienze esplorate");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle esperienze");
        assertThat(test.references()).extracting(reference -> reference.url()).containsExactly(
                "https://pubmed.ncbi.nlm.nih.gov/28604275/",
                "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1",
                "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_2461_allegato.pdf",
                "https://www.iss.it/-/diagnosi-trattamento-disturbo-borderline-personalit%C3%A0_in-prog");
    }

    @Test
    void borderlineFocusedProfileKeepsTheoreticalAreaOrderAndAreaMeaning() {
        TestResult result = analyzeWithAnswersForTest("tratti-borderline-adulti", 1, 5, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le esperienze associate ai tratti borderline sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).extracting(area -> area.title()).containsExactly(
                "Intensità emotiva e ritorno all'equilibrio",
                "Relazioni e sensibilità alla distanza",
                "Identità, immagine di sé e senso di vuoto",
                "Impulsività, rabbia e reazioni allo stress");
        assertThat(result.areaResults().get(1).description()).contains("frequente sensibilità ai segnali di distanza");
        assertThat(result.areaResults().get(1).percentage()).isEqualTo(100);
        assertThat(result.areaResults().get(0).percentage()).isZero();
    }

    @Test
    void borderlineProfilesFollowEditorialRulesAndAlwaysRetainSafetyMessage() {
        TestResult low = analyzeWithAnswersForTest("tratti-borderline-adulti", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("tratti-borderline-adulti", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("tratti-borderline-adulti", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("tratti-borderline-adulti", 5, 5, 5, 1);

        assertThat(low.general().title()).isEqualTo("Le esperienze associate ai tratti borderline sembrano poco presenti");
        assertThat(mixed.general().title()).isEqualTo("Le esperienze associate ai tratti borderline sembrano presenti in modo variabile");
        assertThat(focused.general().title()).isEqualTo("Le esperienze associate ai tratti borderline sembrano più presenti in una o due aree");
        assertThat(broad.general().title()).isEqualTo("Le esperienze associate ai tratti borderline sembrano frequentemente presenti in più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "non è una diagnosi",
                        "non valuta autolesionismo",
                        "pensieri suicidari",
                        "112",
                        "Pronto Soccorso"));
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
    }

    @Test
    void fearOfAbandonmentTestIsLoadedWithTwentyFourQuestionsAndRelationalSafeguards() {
        PsychologicalTest test = catalogue.findById("paura-abbandono");

        assertThat(test.title()).isEqualTo("Paura dell'abbandono");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("segnali", "rassicurazione", "distanza", "confini");
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.3");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "relazioni per te importanti", "frequenza");
        assertThat(test.introductoryText()).contains(
                "non formula diagnosi",
                "non classifica uno stile di attaccamento",
                "non valuta la qualità reale delle relazioni",
                "non giustifica controllo, coercizione o violenza",
                "112",
                "1522");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle esperienze esplorate");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle esperienze");
        assertThat(test.references()).extracting(reference -> reference.url()).containsExactly(
                "https://pubmed.ncbi.nlm.nih.gov/36407970/",
                "https://pmc.ncbi.nlm.nih.gov/articles/PMC7453162/",
                "https://pubmed.ncbi.nlm.nih.gov/33937113/",
                "https://doi.org/10.1023/A:1024515519160");
    }

    @Test
    void fearOfAbandonmentFocusedProfileKeepsTheoreticalAreaOrderAndAreaMeaning() {
        TestResult result = analyzeWithAnswersForTest("paura-abbandono", 1, 5, 1, 1);

        assertThat(result.general().title()).isEqualTo("La paura dell'abbandono sembra più presente in una o due aree");
        assertThat(result.areaResults()).extracting(area -> area.title()).containsExactly(
                "Sensibilità ai segnali di distanza",
                "Ricerca di rassicurazione e vicinanza",
                "Pensieri ed emozioni durante la distanza",
                "Autonomia e confini quando si teme la perdita");
        assertThat(result.areaResults().get(1).description()).contains("frequente ricerca di rassicurazione");
        assertThat(result.areaResults().get(1).percentage()).isEqualTo(100);
        assertThat(result.areaResults().get(0).percentage()).isZero();
    }

    @Test
    void fearOfAbandonmentProfilesFollowEditorialRulesAndAlwaysRetainSafetyMessage() {
        TestResult low = analyzeWithAnswersForTest("paura-abbandono", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("paura-abbandono", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("paura-abbandono", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("paura-abbandono", 5, 5, 5, 1);

        assertThat(low.general().title()).isEqualTo("La paura dell'abbandono sembra poco presente");
        assertThat(mixed.general().title()).isEqualTo("La paura dell'abbandono sembra presente in modo variabile");
        assertThat(focused.general().title()).isEqualTo("La paura dell'abbandono sembra più presente in una o due aree");
        assertThat(broad.general().title()).isEqualTo("La paura dell'abbandono sembra frequentemente presente in più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "non diagnostica una condizione",
                        "non classifica il tuo stile di attaccamento",
                        "controllo, coercizione o violenza",
                        "112",
                        "1522"));
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
    }

    @Test
    void fomoTestIsLoadedWithTwentyFourQuestionsAndConceptualLimits() {
        PsychologicalTest test = catalogue.findById("fomo");

        assertThat(test.title()).isEqualTo("FOMO (Fear of Missing Out)");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("inclusione", "confronto", "connessione", "interferenza");
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.2");
        assertThat(test.responseInstruction()).contains("ultimo mese", "frequenza");
        assertThat(test.introductoryText()).contains(
                "online e fuori dai social",
                "non è una diagnosi",
                "non dimostra un uso problematico",
                "sonno, concentrazione, attività o relazioni");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle esperienze FOMO");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle esperienze");
        assertThat(test.references()).extracting(reference -> reference.url()).containsExactly(
                "https://pubmed.ncbi.nlm.nih.gov/31704432/",
                "https://doi.org/10.1016/j.chbr.2024.100374",
                "https://doi.org/10.1016/j.chb.2013.02.014",
                "https://doi.org/10.1371/journal.pone.0308643");
    }

    @Test
    void fomoFocusedProfileKeepsTheoreticalAreaOrderAndAreaMeaning() {
        TestResult result = analyzeWithAnswersForTest("fomo", 1, 1, 5, 1);

        assertThat(result.general().title()).isEqualTo("Le esperienze di FOMO sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).extracting(area -> area.title()).containsExactly(
                "Inclusione e appartenenza percepita",
                "Confronto con esperienze alternative",
                "Bisogno di restare aggiornati e connessi",
                "Interferenza su attenzione e scelte");
        assertThat(result.areaResults().get(2).description()).contains("frequente bisogno di aggiornamenti");
        assertThat(result.areaResults().get(2).description()).contains("Non dimostra una dipendenza tecnologica");
        assertThat(result.areaResults().get(2).percentage()).isEqualTo(100);
        assertThat(result.areaResults().get(0).percentage()).isZero();
    }

    @Test
    void fomoProfilesFollowEditorialRulesAndAlwaysRetainSupportMessage() {
        TestResult low = analyzeWithAnswersForTest("fomo", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("fomo", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("fomo", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("fomo", 5, 5, 5, 1);

        assertThat(low.general().title()).isEqualTo("Le esperienze di FOMO sembrano poco presenti");
        assertThat(mixed.general().title()).isEqualTo("Le esperienze di FOMO sembrano presenti in modo variabile");
        assertThat(focused.general().title()).isEqualTo("Le esperienze di FOMO sembrano più presenti in una o due aree");
        assertThat(broad.general().title()).isEqualTo("Le esperienze di FOMO sembrano frequentemente presenti in più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "non diagnostica una condizione",
                        "non dimostra un uso problematico di social o smartphone",
                        "sonno, concentrazione, attività o relazioni",
                        "psicologo, psicoterapeuta o medico qualificato"));
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
    }

    @Test
    void linguisticIntelligenceTestIsLoadedWithTwentyFourOriginalQuestionsAndMeasurementLimits() {
        PsychologicalTest test = catalogue.findById("intelligenza-linguistica");

        assertThat(test.title()).isEqualTo("Intelligenza linguistica");
        assertThat(test.questions()).hasSize(24).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("comprensione", "orale", "scrittura", "flessibilita");
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.2");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "occasioni", "frequenza");
        assertThat(test.introductoryText()).contains(
                "Howard Gardner",
                "non misura un'intelligenza indipendente",
                "competenza linguistica oggettiva",
                "non certifica un talento o un limite",
                "ultimi tre mesi",
                "occasioni disponibili");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle risorse linguistiche riferite");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle risorse riferite");
        assertThat(test.references()).extracting(reference -> reference.url()).containsExactly(
                "https://pz.harvard.edu/sites/default/files/Theory%20of%20MI.pdf",
                "https://doi.org/10.1016/j.intell.2006.02.004",
                "https://www.coe.int/en/web/common-european-framework-reference-languages/mediation",
                "https://www.inapp.gov.it/piaac/conosci-piaac/lindagine-piaac");
    }

    @Test
    void linguisticIntelligenceFocusedProfileKeepsTheoreticalOrderAndPositiveDirection() {
        TestResult result = analyzeWithAnswersForTest("intelligenza-linguistica", 1, 1, 5, 1);

        assertThat(result.general().title()).isEqualTo("Le risorse linguistiche percepite sembrano più espresse in una o due aree");
        assertThat(result.areaResults()).extracting(area -> area.title()).containsExactly(
                "Comprensione e sensibilità al significato",
                "Espressione orale e adattamento",
                "Espressione scritta e revisione",
                "Apprendimento e uso flessibile delle parole");
        assertThat(result.areaResults().get(2).description()).contains("uso frequente", "Non è una prova");
        assertThat(result.areaResults().get(2).percentage()).isEqualTo(100);
        assertThat(result.areaResults().get(0).percentage()).isZero();
    }

    @Test
    void linguisticIntelligenceProfilesFollowEditorialRulesAndAlwaysRetainMeasurementLimit() {
        TestResult low = analyzeWithAnswersForTest("intelligenza-linguistica", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("intelligenza-linguistica", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("intelligenza-linguistica", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("intelligenza-linguistica", 5, 5, 5, 1);

        assertThat(low.general().title()).isEqualTo("Le risorse linguistiche percepite sembrano poco espresse");
        assertThat(mixed.general().title()).isEqualTo("Le risorse linguistiche percepite sembrano espresse in modo variabile");
        assertThat(focused.general().title()).isEqualTo("Le risorse linguistiche percepite sembrano più espresse in una o due aree");
        assertThat(broad.general().title()).isEqualTo("Le risorse linguistiche percepite sembrano frequentemente espresse in più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "non misura l'intelligenza generale né una competenza linguistica oggettiva",
                        "non certifica un talento o un limite",
                        "professionista qualificato"));
        assertThat(low.general().detail()).contains("non indica scarsa intelligenza");
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
    }

    @Test
    void intrapersonalIntelligenceTestIsLoadedWithTwentyFourOriginalQuestionsAndMeasurementLimits() {
        PsychologicalTest test = catalogue.findById("intelligenza-intrapersonale");

        assertThat(test.title()).isEqualTo("Intelligenza intrapersonale");
        assertThat(test.questions()).hasSize(24).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("stati-interni", "chiarezza", "riflessione", "orientamento");
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "occasioni", "frequenza");
        assertThat(test.introductoryText()).contains(
                "Howard Gardner",
                "non misura un'intelligenza indipendente",
                "accuratezza della conoscenza di sé",
                "ultimi tre mesi",
                "riflettere spesso non equivale");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle risorse intrapersonali riferite");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle risorse riferite");
        assertThat(test.references()).extracting(reference -> reference.url()).containsExactly(
                "https://pz.harvard.edu/sites/default/files/Theory%20of%20MI.pdf",
                "https://doi.org/10.1016/j.intell.2006.02.004",
                "https://doi.org/10.14605/CS1532206",
                "https://pubmed.ncbi.nlm.nih.gov/26379571/");
    }

    @Test
    void intrapersonalIntelligenceFocusedProfileKeepsTheoreticalOrderAndPositiveDirection() {
        TestResult result = analyzeWithAnswersForTest("intelligenza-intrapersonale", 1, 1, 5, 1);

        assertThat(result.general().title()).isEqualTo("Le risorse intrapersonali percepite sembrano più espresse in una o due aree");
        assertThat(result.areaResults()).extracting(area -> area.title()).containsExactly(
                "Riconoscimento degli stati interni",
                "Chiarezza su bisogni, valori e motivazioni",
                "Riflessione su schemi e funzionamento personale",
                "Uso della conoscenza di sé nelle scelte");
        assertThat(result.areaResults().get(2).description()).contains("frequente riesame", "non prova");
        assertThat(result.areaResults().get(2).percentage()).isEqualTo(100);
        assertThat(result.areaResults().get(0).percentage()).isZero();
    }

    @Test
    void intrapersonalIntelligenceProfilesFollowEditorialRulesAndAlwaysRetainMeasurementLimit() {
        TestResult low = analyzeWithAnswersForTest("intelligenza-intrapersonale", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("intelligenza-intrapersonale", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("intelligenza-intrapersonale", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("intelligenza-intrapersonale", 5, 5, 5, 1);

        assertThat(low.general().title()).isEqualTo("Le risorse intrapersonali percepite sembrano poco espresse");
        assertThat(mixed.general().title()).isEqualTo("Le risorse intrapersonali percepite sembrano espresse in modo variabile");
        assertThat(focused.general().title()).isEqualTo("Le risorse intrapersonali percepite sembrano più espresse in una o due aree");
        assertThat(broad.general().title()).isEqualTo("Le risorse intrapersonali percepite sembrano frequentemente espresse in più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "non misura l'intelligenza generale né l'accuratezza della conoscenza di sé",
                        "non certifica un talento o un limite",
                        "professionista qualificato"));
        assertThat(low.general().detail()).contains("non indica scarsa intelligenza");
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
    }

    @Test
    void psychologicalResilienceTestIsLoadedWithTwentyFourExplicitQuestionsAndTenSeparateExamples() {
        PsychologicalTest test = catalogue.findById("resilienza-psicologica");

        assertThat(test.title()).isEqualTo("Resilienza psicologica");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.questions()).extracting(question -> question.text()).containsExactly(
                "Dopo una difficoltà, individuo quale bisogno affrontare per primo.",
                "Davanti a un problema, individuo l'aspetto su cui le mie azioni possono incidere.",
                "Individuo una persona a cui posso rivolgermi per una difficoltà.",
                "Durante un periodo difficile, continuo a dedicare un po' di tempo a un'attività importante per me.",
                "Quando mi accorgo che la tensione sta aumentando, faccio una breve pausa prima di continuare.",
                "Quando una difficoltà ha più parti, la suddivido in azioni più piccole e concrete.",
                "Quando ho bisogno di aiuto, formulo una richiesta precisa su ciò che mi servirebbe.",
                "Davanti a più richieste, scelgo quale azione fare per prima in base alle mie priorità.",
                "Dopo un evento che ha interrotto le mie abitudini, riprendo gradualmente almeno una routine quotidiana.",
                "Quando le condizioni cambiano e un piano non è più praticabile, modifico il modo di procedere.",
                "Accetto l'aiuto offerto quando corrisponde a ciò di cui ho bisogno.",
                "Quando un obiettivo non è più realistico nelle condizioni attuali, ne modifico i tempi o le dimensioni.",
                "Dopo un'attività che mi ha richiesto molte energie, mi concedo un tempo di recupero.",
                "Quando un primo tentativo non funziona, provo un modo diverso di affrontare lo stesso problema.",
                "Quando una responsabilità supera le mie energie, chiedo di dividerla con qualcuno.",
                "Riconosco i passi avanti compiuti anche quando il problema non è ancora risolto.",
                "Adatto il ritmo delle attività alle energie che sento di avere in quel momento.",
                "Quando emergono nuove informazioni, rivedo ciò che mi aspettavo dalla situazione.",
                "Quando non so come procedere, cerco indicazioni presso una fonte competente per quel problema.",
                "Quando qualcosa va male, valuto l'esito senza usarlo come giudizio sul mio valore personale.",
                "Dopo che qualcosa non è andato come speravo, riprendo un'attività quotidiana che avevo interrotto.",
                "Quando un tentativo non funziona, individuo che cosa cambiare nel tentativo successivo.",
                "Uso una risorsa disponibile nel contesto in cui mi trovo quando può aiutarmi ad affrontare la difficoltà.",
                "Quando le vecchie abitudini non sono più praticabili, organizzo una nuova routine adatta alla situazione attuale.");
        assertThat(test.questions()).extracting(question -> question.example())
                .filteredOn(example -> example != null)
                .containsExactly(
                        "riposo, informazioni, sicurezza o aiuto pratico.",
                        "non posso cambiare una decisione già presa, ma posso decidere a chi chiedere informazioni.",
                        "con poche energie, do precedenza a un bisogno essenziale o a un impegno urgente.",
                        "ricomincio da un orario regolare per il sonno, i pasti o un'attività necessaria.",
                        "svolgo un compito alla volta oppure riduco ciò che avevo programmato.",
                        "se servono più tempo o risorse del previsto, modifico le aspettative iniziali.",
                        "penso \"questa scelta non ha funzionato\" invece di \"io non valgo\".",
                        "dopo aver mancato una scadenza, rivedo i tempi o i passaggi del piano.",
                        "un servizio, un'agevolazione o un supporto offerto nel luogo di studio o lavoro.",
                        "dopo un cambio di orari, stabilisco nuovi momenti per il riposo o le attività necessarie.");
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("recupero", "flessibilita", "risorse", "continuita");
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.2");
        assertThat(test.responseInstruction()).contains("ultimi sei mesi", "difficoltà", "frequenza");
        assertThat(test.introductoryText()).contains(
                "processo legato al contesto",
                "chiedere aiuto o soffrire",
                "poco informativo",
                "Non predice reazioni future",
                "112");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva dei comportamenti di adattamento riferiti");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza dei comportamenti riferiti");
        assertThat(test.references()).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.1027/1016-9040/a000124",
                "https://pubmed.ncbi.nlm.nih.gov/25317257/",
                "https://pubmed.ncbi.nlm.nih.gov/27031088/",
                "https://pubmed.ncbi.nlm.nih.gov/34850301/",
                "https://pubmed.ncbi.nlm.nih.gov/21294858/");
    }

    @Test
    void psychologicalResilienceFocusedProfileKeepsTheoreticalOrderAndPositiveDirection() {
        TestResult result = analyzeWithAnswersForTest("resilienza-psicologica", 1, 1, 5, 1);

        assertThat(result.general().title()).isEqualTo("Le risorse di resilienza percepite sembrano più espresse in una o due aree");
        assertThat(result.areaResults()).extracting(area -> area.title()).containsExactly(
                "Recupero e regolazione dopo la difficoltà",
                "Adattamento e revisione delle strategie",
                "Accesso alle risorse relazionali e contestuali",
                "Continuità personale e orientamento");
        assertThat(result.areaResults().get(2).description()).contains("frequente ricorso", "non misura qualità");
        assertThat(result.areaResults().get(2).percentage()).isEqualTo(100);
        assertThat(result.areaResults().get(0).percentage()).isZero();
    }

    @Test
    void psychologicalResilienceProfilesFollowEditorialRulesAndRetainContextAndSafetyLimits() {
        TestResult low = analyzeWithAnswersForTest("resilienza-psicologica", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("resilienza-psicologica", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("resilienza-psicologica", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("resilienza-psicologica", 5, 5, 5, 1);

        assertThat(low.general().title()).isEqualTo("Le risorse di resilienza percepite sembrano poco espresse");
        assertThat(mixed.general().title()).isEqualTo("Le risorse di resilienza percepite sembrano espresse in modo variabile");
        assertThat(focused.general().title()).isEqualTo("Le risorse di resilienza percepite sembrano più espresse in una o due aree");
        assertThat(broad.general().title()).isEqualTo("Le risorse di resilienza percepite sembrano frequentemente espresse in più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "non misura il processo completo di resilienza",
                        "non predice come reagirai in futuro",
                        "professionista qualificato",
                        "112"));
        assertThat(low.general().detail()).contains("non dimostra una scarsa resilienza", "poche occasioni pertinenti");
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
    }

    @Test
    void partnerJealousyTestIsLoadedWithTwentyFourOriginalQuestionsAndSafetyLimits() {
        PsychologicalTest test = catalogue.findById("gelosia-partner");

        assertThat(test.title()).isEqualTo("Sono geloso/a nella relazione?");
        assertThat(test.questions()).hasSize(24).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("minaccia", "attivazione", "verifica", "controllo");
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "relazione attuale", "frequenza");
        assertThat(test.introductoryText()).contains(
                "non stabilisce se i sospetti siano fondati",
                "né accerta un'infedeltà",
                "non giustifica controllare dispositivi",
                "112",
                "1522");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle esperienze di gelosia riferite");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle esperienze riferite");
        assertThat(test.references()).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.3389/fpsyg.2022.1013584",
                "https://doi.org/10.1177/026540758900600203",
                "https://doi.org/10.4067/S0718-48082017000200203",
                "https://doi.org/10.3390/ijerph17165682",
                "https://www.who.int/publications/i/item/WHO-RHR-12.36",
                "https://www.pariopportunita.gov.it/it/numeri-utili/1522-numero-antiviolenza-e-antistalking/");
    }

    @Test
    void partnerJealousyFocusedProfileKeepsTheoreticalOrderAndDifficultyDirection() {
        TestResult result = analyzeWithAnswersForTest("gelosia-partner", 1, 1, 1, 5);

        assertThat(result.general().title()).isEqualTo("Le esperienze di gelosia verso il partner sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).extracting(area -> area.title()).containsExactly(
                "Interpretazioni e preoccupazione per possibili rivali",
                "Reazioni emotive alla minaccia percepita",
                "Ricerca di rassicurazione e verifica",
                "Controllo e interferenza nella quotidianità");
        assertThat(result.areaResults().get(3).description()).contains("frequenti richieste", "autonomia", "sicurezza");
        assertThat(result.areaResults().get(3).percentage()).isEqualTo(100);
        assertThat(result.areaResults().get(0).percentage()).isZero();
    }

    @Test
    void partnerJealousyProfilesFollowEditorialRulesAndAlwaysRetainConsentAndSafetyMessages() {
        TestResult low = analyzeWithAnswersForTest("gelosia-partner", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("gelosia-partner", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("gelosia-partner", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("gelosia-partner", 5, 5, 5, 1);

        assertThat(low.general().title()).isEqualTo("Le esperienze di gelosia verso il partner sembrano poco presenti");
        assertThat(mixed.general().title()).isEqualTo("Le esperienze di gelosia verso il partner sembrano presenti in modo variabile");
        assertThat(focused.general().title()).isEqualTo("Le esperienze di gelosia verso il partner sembrano più presenti in una o due aree");
        assertThat(broad.general().title()).isEqualTo("Le esperienze di gelosia verso il partner sembrano frequentemente presenti in più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "non stabilisce se i sospetti siano fondati",
                        "non accerta un'infedeltà",
                        "non valuta violenza o sicurezza",
                        "La gelosia non giustifica",
                        "112",
                        "1522"));
        assertThat(low.general().detail()).contains("non esclude preoccupazioni fondate", "singolo episodio");
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
    }

    @Test
    void lifeSatisfactionTestIsLoadedWithThirtyTwoDomainQuestionsAndSatisfactionScale() {
        PsychologicalTest test = catalogue.findById("soddisfazione-vita");

        assertThat(test.title()).isEqualTo("Sono soddisfatto/a della mia vita?");
        assertThat(test.questions()).hasSize(32).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("attivita", "economia", "affettivita", "famiglia",
                        "socialita", "salute", "equilibrio", "direzione");
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("2.0");
        assertThat(test.answerScale()).isEqualTo("SATISFACTION");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "quanto ti senti soddisfatto/a");
        assertThat(test.introductoryText()).contains(
                "lavoro, studio, ricerca di lavoro, cura",
                "condizione di essere single",
                "distanza scelta o necessaria",
                "Non è una scala validata",
                "112");
        assertThat(test.overallMetricLabel()).isEqualTo("Soddisfazione complessiva negli ambiti esplorati");
        assertThat(test.areaMetricLabel()).isEqualTo("Soddisfazione riferita nell'ambito");
        assertThat(test.references()).extracting(reference -> reference.url()).containsExactly(
                "https://flore.unifi.it/handle/2158/656647",
                "https://www.istat.it/comunicato-stampa/soddisfazione-dei-cittadini-anno-2024/",
                "https://pubmed.ncbi.nlm.nih.gov/16367493/",
                "https://www.oecd.org/en/publications/oecd-guidelines-on-measuring-subjective-well-being-2025-update_9203632a-en/full-report/measuring-subjective-well-being_b4b53f27.html",
                "https://www.oecd.org/en/publications/oecd-guidelines-on-measuring-subjective-well-being-2025-update_9203632a-en/full-report/core-and-extended-survey-modules_37f842ef.html",
                "https://pubmed.ncbi.nlm.nih.gov/10859875/");
    }

    @Test
    void lifeSatisfactionFocusedProfileKeepsTheoreticalOrderAndPositiveDirection() {
        TestResult result = analyzeWithAnswersForTest("soddisfazione-vita", 1, 1, 5, 1, 1, 1, 1, 1);

        assertThat(result.general().title()).isEqualTo("La soddisfazione per i principali ambiti della vita sembra più espressa in alcuni ambiti");
        assertThat(result.areaResults()).extracting(area -> area.title()).containsExactly(
                "Lavoro, studio e attività principale",
                "Condizioni economiche e materiali",
                "Vita affettiva e intima",
                "Relazioni familiari",
                "Amicizie e appartenenza sociale",
                "Salute fisica ed energia",
                "Tempo personale, riposo ed equilibrio con lo stress",
                "Realizzazione, direzione e futuro");
        assertThat(result.areaResults().get(2).description()).contains("risulta elevata", "Non certifica");
        assertThat(result.areaResults().get(2).percentage()).isEqualTo(100);
        assertThat(result.areaResults().get(0).percentage()).isZero();
    }

    @Test
    void lifeSatisfactionProfilesFollowEditorialRulesAndAlwaysRetainContextAndSafetyLimits() {
        TestResult low = analyzeWithAnswersForTest("soddisfazione-vita", 1, 1, 1, 1, 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("soddisfazione-vita", 3, 1, 1, 1, 1, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("soddisfazione-vita", 5, 1, 1, 1, 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("soddisfazione-vita", 5, 5, 5, 5, 5, 5, 5, 1);

        assertThat(low.general().title()).isEqualTo("La soddisfazione per i principali ambiti della vita sembra poco espressa nelle risposte");
        assertThat(mixed.general().title()).isEqualTo("La soddisfazione per i principali ambiti della vita sembra moderata o variabile");
        assertThat(focused.general().title()).isEqualTo("La soddisfazione per i principali ambiti della vita sembra più espressa in alcuni ambiti");
        assertThat(broad.general().title()).isEqualTo("La soddisfazione per i principali ambiti della vita sembra ampiamente espressa");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "editoriali",
                        "112"));
        assertThat(low.general().detail()).contains("non indica ingratitudine o fallimento", "poco applicabili");
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(88);
    }

    @Test
    void ptsdTestIsLoadedWithTwentyFourOriginalQuestionsAndTraumaInformedLimits() {
        PsychologicalTest test = catalogue.findById("ptsd-adulti");

        assertThat(test.title()).isEqualTo("Disturbo post-traumatico da stress (PTSD)");
        assertThat(test.questions()).hasSize(24).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code())
                .containsExactly("intrusioni", "evitamento", "pensieri_umore", "attivazione");
        assertThat(test.areas()).allSatisfy(area ->
                assertThat(test.questions()).filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
        assertThat(test.scoreVisible()).isFalse();
        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.responseInstruction()).contains("ultimo mese", "evento o periodo", "frequenza");
        assertThat(test.introductoryText()).contains(
                "senza scriverlo né descriverlo",
                "senza un evento di riferimento il test non è adatto",
                "puoi interrompere",
                "non devi esporti autonomamente ai ricordi",
                "non diagnostica il PTSD",
                "112",
                "1522");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle esperienze post-traumatiche riferite");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle esperienze riferite");
        assertThat(test.references()).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.3390/ijerph19095282",
                "https://pubmed.ncbi.nlm.nih.gov/25266475/",
                "https://www.ptsd.va.gov/professional/treat/essentials/dsm5_ptsd.asp",
                "https://www.who.int/news-room/fact-sheets/detail/post-traumatic-stress-disorder",
                "https://www.nice.org.uk/guidance/ng116/chapter/Recommendations",
                "https://www.who.int/publications-detail-redirect/9789241505406");
    }

    @Test
    void ptsdFocusedProfileKeepsTheoreticalOrderAndDifficultyDirection() {
        TestResult result = analyzeWithAnswersForTest("ptsd-adulti", 1, 5, 1, 1);

        assertThat(result.general().title()).isEqualTo("Le esperienze post-traumatiche esplorate sembrano più presenti in una o due aree");
        assertThat(result.areaResults()).extracting(area -> area.title()).containsExactly(
                "Ricordi e reazioni intrusive",
                "Evitamento di contenuti e richiami",
                "Cambiamenti nei pensieri e nell'umore",
                "Attivazione e reattività");
        assertThat(result.areaResults().get(1).description()).contains("risulta frequente", "Non affrontare autonomamente");
        assertThat(result.areaResults().get(1).percentage()).isEqualTo(100);
        assertThat(result.areaResults().get(0).percentage()).isZero();
    }

    @Test
    void ptsdProfilesFollowEditorialRulesAndAlwaysRetainExposureSafetyAndDifferentialLimits() {
        TestResult low = analyzeWithAnswersForTest("ptsd-adulti", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("ptsd-adulti", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("ptsd-adulti", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("ptsd-adulti", 5, 5, 5, 1);

        assertThat(low.general().title()).isEqualTo("Le esperienze post-traumatiche esplorate sembrano poco presenti nelle risposte");
        assertThat(mixed.general().title()).isEqualTo("Le esperienze post-traumatiche esplorate sembrano presenti in modo variabile tra le aree");
        assertThat(focused.general().title()).isEqualTo("Le esperienze post-traumatiche esplorate sembrano più presenti in una o due aree");
        assertThat(broad.general().title()).isEqualTo("Le esperienze post-traumatiche esplorate sembrano frequentemente presenti in più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "non stabilisce se l'evento soddisfi i criteri di esposizione",
                        "non diagnostica il PTSD",
                        "non distingue reazioni acute o altre condizioni",
                        "non valuta la sicurezza",
                        "professionista qualificato",
                        "112",
                        "1522"));
        assertThat(low.general().detail()).contains("episodi intensi", "sicurezza");
        assertThat(low.general().description()).contains("dissociazione", "interferenza");
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
    }

    @Test
    void attachmentStylesTestUsesTwoBalancedDimensionsAndDedicatedMetadata() {
        PsychologicalTest test = catalogue.findById("stili-attaccamento");

        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly("ansia", "evitamento");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(12));
        assertThat(test.scoringModel()).isEqualTo("ATTACHMENT_DIMENSIONAL");
        assertThat(test.answerScale()).isEqualTo("AGREEMENT");
        assertThat(test.responseInstruction()).contains("relazione che hai scelto", "descrive");
        assertThat(test.introductoryText()).contains(
                "stessa relazione",
                "non una diagnosi",
                "Nessun orientamento giustifica controllo, minacce o violenza",
                "112",
                "1522");
        assertThat(test.references()).hasSize(6).extracting(reference -> reference.url())
                .contains("https://pubmed.ncbi.nlm.nih.gov/25074302/",
                        "https://pmc.ncbi.nlm.nih.gov/articles/PMC7453162/");
    }

    @Test
    void attachmentCornersSelectEachPrototypeAndOrderAllFourStyles() {
        TestResult secure = analyzeWithAnswersForTest("stili-attaccamento", 1, 1, 1, 1);
        TestResult anxious = analyzeWithAnswersForTest("stili-attaccamento", 5, 1, 1, 1);
        TestResult dismissing = analyzeWithAnswersForTest("stili-attaccamento", 1, 5, 1, 1);
        TestResult fearful = analyzeWithAnswersForTest("stili-attaccamento", 5, 5, 1, 1);

        assertThat(secure.general().title()).contains("orientamento sicuro");
        assertThat(anxious.general().title()).contains("orientamento ansioso-preoccupato");
        assertThat(dismissing.general().title()).contains("orientamento evitante-distanziante");
        assertThat(fearful.general().title()).contains("orientamento timoroso-evitante");
        assertThat(List.of(secure, anxious, dismissing, fearful)).allSatisfy(result -> {
            assertThat(result.percentage()).isZero();
            assertThat(result.areaResults()).hasSize(2);
            assertThat(result.styleResults()).hasSize(4)
                    .extracting(style -> style.rank()).containsExactly(1, 2, 3, 4);
            assertThat(result.styleResults()).extracting(style -> style.code()).doesNotHaveDuplicates();
            assertThat(result.general().detail()).contains(
                    "relazione scelta", "scelte editoriali", "non producono probabilità", "112", "1522");
        });
        assertThat(secure.styleResults().get(0).code()).isEqualTo("SECURE");
        assertThat(anxious.styleResults().get(0).code()).isEqualTo("ANXIOUS_PREOCCUPIED");
        assertThat(dismissing.styleResults().get(0).code()).isEqualTo("DISMISSING_AVOIDANT");
        assertThat(fearful.styleResults().get(0).code()).isEqualTo("FEARFUL_AVOIDANT");
        assertThat(secure.areaResults()).allSatisfy(area -> assertThat(area.percentage()).isZero());
        assertThat(fearful.areaResults()).allSatisfy(area -> assertThat(area.percentage()).isEqualTo(100));
    }

    @Test
    void attachmentNearProfilesUseIntermediateWordingInsteadOfForcedPrevalence() {
        TestResult secureAnxious = analyzeWithAnswersForTest("stili-attaccamento", 3, 1, 1, 1);
        TestResult secureDismissing = analyzeWithAnswersForTest("stili-attaccamento", 1, 3, 1, 1);
        TestResult anxiousFearful = analyzeWithAnswersForTest("stili-attaccamento", 5, 3, 1, 1);
        TestResult dismissingFearful = analyzeWithAnswersForTest("stili-attaccamento", 3, 5, 1, 1);
        TestResult multiple = analyzeWithAnswersForTest("stili-attaccamento", 3, 3, 1, 1);

        assertThat(secureAnxious.general().title()).contains("caratteristiche intermedie", "sicuro", "ansioso-preoccupato");
        assertThat(secureDismissing.general().title()).contains("caratteristiche intermedie", "sicuro", "evitante-distanziante");
        assertThat(anxiousFearful.general().title()).contains("caratteristiche intermedie", "ansioso-preoccupato", "timoroso-evitante");
        assertThat(dismissingFearful.general().title()).contains("caratteristiche intermedie", "evitante-distanziante", "timoroso-evitante");
        assertThat(multiple.general().title()).contains("caratteristiche intermedie tra più orientamenti");
        assertThat(multiple.areaResults()).allSatisfy(area -> assertThat(area.percentage()).isEqualTo(50));
    }

    @Test
    void limerenceTestLoadsItsOriginalBalancedStructureAndSafetyMetadata() {
        PsychologicalTest test = catalogue.findById("limerenza");

        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "focalizzazione", "reciprocita", "idealizzazione", "impatto");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(6));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "focalizzazione", "reciprocita", "idealizzazione", "impatto");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "stessa persona", "frequenza");
        assertThat(test.introductoryText()).contains(
                "informativo", "non diagnostico", "OCD", "reciprocità", "consenso", "112", "1522");
        assertThat(test.references()).hasSize(5).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.1177/00332941251394980",
                "https://doi.org/10.1007/s11896-024-09674-x",
                "https://doi.org/10.46743/2160-3715/2015.1420",
                "https://doi.org/10.1111/spc3.12629",
                "https://www.salute.gov.it/new/it/tema/salute-mentale/la-rete-dei-servizi-la-salute-mentale/");
    }

    @Test
    void limerenceProfilesUseAreaPatternsAndKeepConsentAndSafetyIndependentFromLevel() {
        TestResult low = analyzeWithAnswersForTest("limerenza", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("limerenza", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("limerenza", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("limerenza", 5, 5, 5, 1);

        assertThat(low.general().title()).contains("limerenza", "molto poco presenti");
        assertThat(mixed.general().title()).contains("limerenza", "modo variabile");
        assertThat(focused.general().title()).contains("limerenza", "una o due aree");
        assertThat(broad.general().title()).contains("limerenza", "molto presenti", "più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(4);
            assertThat(result.general().detail()).contains(
                    "non diagnostica limerenza", "OCD", "reciprocità", "consenso",
                    "confini", "112", "1522");
        });
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 100, 0);
    }

    @Test
    void parentificationTestLoadsItsOriginalRetrospectiveBalancedStructureAndSources() {
        PsychologicalTest test = catalogue.findById("parentificazione");

        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "pratica", "emotiva", "ruoli", "spazio");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(6));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "pratica", "emotiva", "ruoli", "spazio");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("prima dei 18 anni", "genitori o caregiver", "frequenza");
        assertThat(test.introductoryText()).contains(
                "informativo", "non validato", "aiutare in famiglia", "ricordo", "non attribuisce colpe");
        assertThat(test.references()).hasSize(7).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.3390/ijerph20136197",
                "https://doi.org/10.1007/s10560-021-00784-7",
                "https://doi.org/10.1111/j.1752-0606.2011.00258.x",
                "https://doi.org/10.1007/s10826-022-02338-6",
                "https://doi.org/10.3389/fpsyt.2022.1079608",
                "https://doi.org/10.1016/j.childyouth.2022.106709",
                "https://www.salute.gov.it/new/it/tema/salute-mentale/la-rete-dei-servizi-la-salute-mentale/");
    }

    @Test
    void parentificationProfilesUseAreaPatternsAndKeepRetrospectiveLimitsIndependentFromLevel() {
        TestResult low = analyzeWithAnswersForTest("parentificazione", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("parentificazione", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("parentificazione", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("parentificazione", 5, 5, 5, 1);

        assertThat(low.general().title()).contains("parentificazione", "molto poco presenti");
        assertThat(mixed.general().title()).contains("parentificazione", "modo variabile");
        assertThat(focused.general().title()).contains("parentificazione", "una o due aree");
        assertThat(broad.general().title()).contains("parentificazione", "molto presenti", "più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(4);
            assertThat(result.general().detail()).contains(
                    "ricordi retrospettivi", "non dimostra parentificazione", "trauma", "colpa",
                    "Aiutare in famiglia", "112", "1522");
        });
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 100, 0);
    }

    @Test
    void gaslightingTestLoadsItsOriginalRelationshipSpecificBalancedStructureAndSources() {
        PsychologicalTest test = catalogue.findById("gaslighting");

        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "realta", "credibilita", "ribaltamento", "autonomia");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(6));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "realta", "credibilita", "ribaltamento", "autonomia");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains(
                "sei mesi", "persona scelta", "periodo se più breve", "frequenza");
        assertThat(test.introductoryText()).contains(
                "informativo", "non validato", "una sola persona", "non dimostra gaslighting", "interromperti");
        assertThat(test.references()).hasSize(8).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.1177/15248380251344316",
                "https://doi.org/10.1177/02654075241266942",
                "https://doi.org/10.1111/pere.12510",
                "https://doi.org/10.1177/0003122419874843",
                "https://doi.org/10.21500/20112084.6306",
                "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/",
                "https://eige.europa.eu/publications-resources/publications/understanding-psychological-violence-against-women-need-harmonised-definitions-and-data-eu",
                "https://www.1522.eu/cose-1522/");
    }

    @Test
    void gaslightingProfilesUseAreaPatternsAndKeepEpistemicAndSafetyLimitsIndependentFromLevel() {
        TestResult low = analyzeWithAnswersForTest("gaslighting", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("gaslighting", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("gaslighting", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("gaslighting", 5, 5, 5, 1);

        assertThat(low.general().title()).contains("gaslighting", "molto poco presenti");
        assertThat(mixed.general().title()).contains("gaslighting", "modo variabile");
        assertThat(focused.general().title()).contains("gaslighting", "una o due aree");
        assertThat(broad.general().title()).contains("gaslighting", "molto presenti", "più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(4);
            assertThat(result.general().detail()).contains(
                    "non accerta i fatti", "non dimostra gaslighting", "intenzioni", "colpe",
                    "differenze di memoria", "sicuro", "112", "1522");
        });
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 100, 0);
    }

    @Test
    void loveBombingTestLoadsItsOriginalPhaseSpecificBalancedStructureAndSources() {
        PsychologicalTest test = catalogue.findById("love-bombing");

        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "intensita", "accelerazione", "confini", "alternanza");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(6));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "intensita", "accelerazione", "confini", "alternanza");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains(
                "primi sei mesi", "fase scelta", "più breve", "frequenza");
        assertThat(test.introductoryText()).contains(
                "informativo", "non validato", "una sola relazione", "non dimostrano da soli love bombing", "interromperti");
        assertThat(test.references()).hasSize(8).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.54119/discovery.zxgc9960",
                "https://doi.org/10.17336/igusbd.1651349",
                "https://doi.org/10.1007/s10896-025-00970-6",
                "https://doi.org/10.1111/pere.12510",
                "https://doi.org/10.1016/j.avb.2017.08.003",
                "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/",
                "https://eige.europa.eu/publications-resources/publications/understanding-psychological-violence-against-women-need-harmonised-definitions-and-data-eu",
                "https://www.1522.eu/cose-1522/");
    }

    @Test
    void loveBombingProfilesUseAreaPatternsAndKeepInterpretiveAndSafetyLimitsIndependentFromLevel() {
        TestResult low = analyzeWithAnswersForTest("love-bombing", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("love-bombing", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("love-bombing", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("love-bombing", 5, 5, 5, 1);

        assertThat(low.general().title()).contains("love bombing", "molto poco presenti");
        assertThat(mixed.general().title()).contains("love bombing", "modo variabile");
        assertThat(focused.general().title()).contains("love bombing", "una o due aree");
        assertThat(broad.general().title()).contains("love bombing", "molto presenti", "più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(4);
            assertThat(result.general().detail()).contains(
                    "non dimostra love bombing", "manipolazione", "intenzioni", "narcisismo",
                    "entusiasmo reciproco", "sicuro", "112", "1522");
        });
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 100, 0);
    }

    @Test
    void breadcrumbingTestLoadsItsOriginalRelationshipSpecificBalancedStructureAndSources() {
        PsychologicalTest test = catalogue.findById("breadcrumbing");

        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.questions()).hasSize(24);
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "intermittenza", "segnali", "incongruenza", "chiarezza");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(6));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "intermittenza", "segnali", "incongruenza", "chiarezza");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains(
                "ultimi 12 mesi", "relazione o frequentazione scelta", "più breve", "frequenza");
        assertThat(test.introductoryText()).contains(
                "informativo", "non validato", "una sola relazione o frequentazione", "non dimostrano da soli breadcrumbing", "interromperti");
        assertThat(test.references()).hasSize(8).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.3390/ijerph17031116",
                "https://doi.org/10.24310/espsiescpsi.v13i2.9960",
                "https://doi.org/10.3390/ijerph17249548",
                "https://doi.org/10.34192/cienciaysalud.v7i3.688",
                "https://doi.org/10.1080/01639625.2025.2516636",
                "https://doi.org/10.3390/soc13020041",
                "https://doi.org/10.1016/j.chb.2025.108637",
                "https://www.1522.eu/cose-1522/");
    }

    @Test
    void breadcrumbingProfilesUseAreaPatternsAndKeepInterpretiveAndSafetyLimitsIndependentFromLevel() {
        TestResult low = analyzeWithAnswersForTest("breadcrumbing", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("breadcrumbing", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("breadcrumbing", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("breadcrumbing", 5, 5, 5, 1);

        assertThat(low.general().title()).contains("breadcrumbing", "molto poco presenti");
        assertThat(mixed.general().title()).contains("breadcrumbing", "modo variabile");
        assertThat(focused.general().title()).contains("breadcrumbing", "una o due aree");
        assertThat(broad.general().title()).contains("breadcrumbing", "molto presenti", "più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(4);
            assertThat(result.general().detail()).contains(
                    "non dimostra breadcrumbing", "manipolazione", "intenzioni",
                    "aspettative non esplicitate", "sicuro", "112", "1522");
        });
        assertThat(low.percentage()).isZero();
        assertThat(broad.percentage()).isEqualTo(75);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 100, 0);
    }

    @Test
    void orbitingTestLoadsItsOriginalTwoComponentStructureAndSpecificSources() {
        PsychologicalTest test = catalogue.findById("orbiting");

        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.questions()).hasSize(12);
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "interruzione", "presenza-digitale");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(6));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "interruzione", "presenza-digitale");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains(
                "primi sei mesi", "interruzione del contatto diretto", "più breve", "frequenza");
        assertThat(test.introductoryText()).contains(
                "informativo", "non validato", "una sola relazione o frequentazione romantica",
                "significato limitato", "non dimostrano da sole orbiting", "interromperti");
        assertThat(test.references()).hasSize(6).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.1177/02654075211000417",
                "https://doi.org/10.5817/CP2022-2-9",
                "https://doi.org/10.1016/j.chb.2025.108637",
                "https://doi.org/10.1111/pere.12492",
                "https://pubmed.ncbi.nlm.nih.gov/22946958/",
                "https://www.1522.eu/cose-1522/");
    }

    @Test
    void orbitingProfilesRequireBothComponentsForTheBroadProfileAndKeepSafetyIndependentFromLevel() {
        TestResult low = analyzeWithAnswersForTest("orbiting", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("orbiting", 3, 3, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("orbiting", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("orbiting", 5, 5, 1, 1);

        assertThat(low.general().title()).contains("orbiting", "molto poco presenti");
        assertThat(mixed.general().title()).contains("orbiting", "modo variabile");
        assertThat(focused.general().title()).contains("orbiting", "una delle due aree");
        assertThat(broad.general().title()).contains("orbiting", "molto presenti", "entrambe le aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(2);
            assertThat(result.general().detail()).contains(
                    "non dimostra orbiting", "ghosting", "manipolazione", "cyberstalking",
                    "intenzioni", "sicuro", "112", "1522");
        });
        assertThat(low.percentage()).isZero();
        assertThat(focused.percentage()).isEqualTo(50);
        assertThat(broad.percentage()).isEqualTo(100);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100);
    }

    @Test
    void hooveringTestLoadsItsOriginalTwoAreaOccurrenceStructureAndSpecificSources() {
        PsychologicalTest test = catalogue.findById("hoovering");

        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.questions()).hasSize(12);
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "riavvicinamento", "persistenza");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(6));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "riavvicinamento", "persistenza");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("OCCURRENCE");
        assertThat(test.responseInstruction()).contains(
                "primi sei mesi", "conclusione del rapporto", "volerti allontanare", "più breve", "quante volte");
        assertThat(test.introductoryText()).contains(
                "informativo", "non validato", "una sola relazione o frequentazione romantica",
                "non dimostrano da soli hoovering", "interromperti");
        assertThat(test.references()).hasSize(8).extracting(reference -> reference.url()).containsExactly(
                "https://health.clevelandclinic.org/hoovering",
                "https://doi.org/10.3389/fpsyg.2021.662237",
                "https://doi.org/10.1080/08934215.2011.613737",
                "https://doi.org/10.1891/0886-6708.15.1.73",
                "https://doi.org/10.1177/0886260518822339",
                "https://doi.org/10.1177/15248380221090218",
                "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-fenomeno/violenza-dentro-e-fuori-la-famiglia/il-numero-delle-vittime-e-le-forme-di-violenza/",
                "https://www.1522.eu/cose-1522/");
    }

    @Test
    void hooveringProfilesRequireBothAreasForBroadAndKeepInterpretiveSafetyLimitsAtEveryLevel() {
        TestResult low = analyzeWithAnswersForTest("hoovering", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("hoovering", 3, 3, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("hoovering", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("hoovering", 5, 5, 1, 1);

        assertThat(low.general().title()).contains("hoovering", "molto poco presenti");
        assertThat(mixed.general().title()).contains("hoovering", "modo variabile");
        assertThat(focused.general().title()).contains("hoovering", "una delle due aree");
        assertThat(broad.general().title()).contains("hoovering", "molto presenti", "entrambe le aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(2);
            assertThat(result.general().detail()).contains(
                    "non dimostra hoovering", "manipolazione", "stalking", "intenzioni",
                    "narcisismo", "non è sicuro", "112", "1522");
        });
        assertThat(low.percentage()).isZero();
        assertThat(focused.percentage()).isEqualTo(50);
        assertThat(broad.percentage()).isEqualTo(100);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100);
    }

    @Test
    void coupleCompatibilityTestLoadsThirtyTwoInterleavedItemsEightAreasAndAgreementScale() {
        PsychologicalTest test = catalogue.findById("compatibilita-coppia");

        assertThat(test.title()).isEqualTo("Quanto siamo compatibili come coppia?");
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.questions()).hasSize(32).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "valori", "comunicazione", "conflitto", "sostegno", "intimita",
                "quotidianita", "denaro", "autonomia");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(4));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "valori", "comunicazione", "conflitto", "sostegno",
                "intimita", "quotidianita", "denaro", "autonomia");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("AGREEMENT");
        assertThat(test.responseInstruction()).contains(
                "ultimi tre mesi", "relazione attuale", "più di recente", "quanto è vera per te");
        assertThat(test.introductoryText()).contains(
                "adulti in una relazione romantica attuale", "un solo partner",
                "tua percezione", "non la voce dell'altra persona", "Non decide", "112", "1522");
        assertThat(test.references()).hasSize(8).extracting(reference -> reference.url()).containsExactly(
                "https://iris.unito.it/handle/2318/150383",
                "https://www.minervamedica.it/it/riviste/minerva-psychiatry/articolo.php?cod=R17Y2002N02A0107",
                "https://pubmed.ncbi.nlm.nih.gov/21280953/",
                "https://doi.org/10.1111/jomf.12804",
                "https://doi.org/10.1177/02654075221128994",
                "https://pmc.ncbi.nlm.nih.gov/articles/PMC9153093/",
                "https://doi.org/10.1080/01926187.2025.2610780",
                "https://www.1522.eu/cose-1522/");
    }

    @Test
    void coupleCompatibilityProfilesUseEightAreaPatternPositiveDirectionAndSafetyAtEveryLevel() {
        TestResult low = analyzeWithAnswersForTest("compatibilita-coppia", 1, 1, 1, 1, 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("compatibilita-coppia", 3, 1, 1, 1, 1, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("compatibilita-coppia", 5, 1, 1, 1, 1, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("compatibilita-coppia", 5, 5, 5, 5, 5, 5, 5, 1);

        assertThat(low.general().title()).isEqualTo(
                "La compatibilità percepita nella coppia sembra poco espressa nelle risposte");
        assertThat(mixed.general().title()).isEqualTo(
                "La compatibilità percepita nella coppia sembra moderata o variabile tra gli ambiti");
        assertThat(focused.general().title()).isEqualTo(
                "La compatibilità percepita nella coppia sembra più espressa in alcuni ambiti");
        assertThat(broad.general().title()).isEqualTo(
                "La compatibilità percepita nella coppia sembra ampiamente espressa");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(8);
            assertThat(result.general().detail()).contains(
                    "una sola prospettiva", "non dimostra compatibilità oggettiva",
                    "non prescrive", "sicurezza", "112", "1522");
        });
        assertThat(broad.areaResults()).extracting(area -> area.title()).containsExactly(
                "Valori, impegno e progetti futuri",
                "Comunicazione e comprensione reciproca",
                "Conflitto, riparazione e soluzione dei problemi",
                "Sostegno emotivo e responsività",
                "Affetto, intimità e confini",
                "Vita quotidiana, ruoli e responsabilità",
                "Denaro e decisioni materiali",
                "Tempo condiviso, socialità e autonomia");
        assertThat(low.percentage()).isZero();
        assertThat(focused.percentage()).isEqualTo(13);
        assertThat(broad.percentage()).isEqualTo(88);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 100, 100, 100, 100, 100, 0);
    }

    @Test
    void relationshipWellbeingTestLoadsTwentyFourInterleavedItemsSixAreasAndFrequencyScale() {
        PsychologicalTest test = catalogue.findById("relazione-dannosa-benessere");

        assertThat(test.title()).isEqualTo("La mia relazione sta danneggiando il mio benessere?");
        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.questions()).hasSize(24).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "rispetto", "confini", "controllo", "paura", "reciprocita", "impatto");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(4));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "rispetto", "confini", "controllo", "paura", "reciprocita", "impatto");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains(
                "ultimi tre mesi", "relazione scelta", "frequenza");
        assertThat(test.introductoryText()).contains(
                "adulti", "attuale o terminata nell'ultimo anno", "stessa persona",
                "non stabilisce", "112", "1522");
        assertThat(test.references()).hasSize(8).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.3390/ijerph182312717",
                "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/",
                "https://eige.europa.eu/publications-resources/thesaurus/terms/1241?language_content_entity=en",
                "https://www.who.int/health-topics/violence-against-women",
                "https://doi.org/10.1371/journal.pone.0310297",
                "https://doi.org/10.1177/15248380231162972",
                "https://doi.org/10.1111/j.1741-3737.2007.00393.x",
                "https://www.1522.eu/cose-1522/");
    }

    @Test
    void relationshipWellbeingProfilesUseSixAreaPatternAndKeepSafetyIndependentOfScore() {
        TestResult low = analyzeWithAnswersForTest("relazione-dannosa-benessere", 1, 1, 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("relazione-dannosa-benessere", 3, 1, 1, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("relazione-dannosa-benessere", 5, 5, 5, 5, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("relazione-dannosa-benessere", 5, 5, 5, 5, 5, 1);

        assertThat(low.general().title()).contains("esperienze relazionali potenzialmente dannose", "poco presenti");
        assertThat(mixed.general().title()).contains("esperienze relazionali potenzialmente dannose", "modo variabile");
        assertThat(focused.general().title()).contains("esperienze relazionali potenzialmente dannose", "alcuni ambiti");
        assertThat(broad.general().title()).contains("esperienze relazionali potenzialmente dannose", "gran parte degli ambiti");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(6);
            assertThat(result.general().detail()).contains(
                    "non stabilisce", "rischio futuro", "indipendentemente dalla media",
                    "non affrontare il partner", "112", "1522");
        });
        assertThat(broad.areaResults()).extracting(area -> area.title()).containsExactly(
                "Rispetto e svalutazione",
                "Autonomia, privacy e consenso",
                "Controllo, isolamento e risorse",
                "Paura, pressione e conseguenze nel confronto",
                "Reciprocità, responsabilità e riparazione",
                "Impatto percepito sul benessere");
        assertThat(low.percentage()).isZero();
        assertThat(focused.percentage()).isEqualTo(67);
        assertThat(broad.percentage()).isEqualTo(83);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 100, 100, 100, 0);
    }

    @Test
    void emotionalInvalidationTestLoadsEighteenInterleavedItemsThreeEditorialLensesAndSources() {
        PsychologicalTest test = catalogue.findById("invalidazione-emotiva-subita");

        assertThat(test.title()).isEqualTo("Le mie emozioni vengono invalidate?");
        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.questions()).hasSize(18).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "minimizzazione", "giudizio", "rifiuto");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(6));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "minimizzazione", "giudizio", "rifiuto");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultimo mese", "stessa persona", "frequenza");
        assertThat(test.introductoryText()).contains(
                "adulti", "contatti regolari", "condividere emozioni", "significato limitato",
                "Non accerta", "interromperti");
        assertThat(test.references()).hasSize(7).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.1037/pas0000584",
                "https://doi.org/10.1007/s12144-020-01238-6",
                "https://doi.org/10.1177/00332941241279372",
                "https://doi.org/10.1080/10615806.2022.2033973",
                "https://doi.org/10.1186/s40479-022-00185-x",
                "https://doi.org/10.17632/gx6t7jhjtz.1",
                "https://www.1522.eu/cose-1522/");
    }

    @Test
    void emotionalInvalidationProfilesUseThreeLensPatternAndKeepInterpretiveAndSafetyLimits() {
        TestResult low = analyzeWithAnswersForTest("invalidazione-emotiva-subita", 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("invalidazione-emotiva-subita", 3, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("invalidazione-emotiva-subita", 5, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("invalidazione-emotiva-subita", 5, 5, 1);

        assertThat(low.general().title()).contains("invalidazione emotiva", "poco presenti");
        assertThat(mixed.general().title()).contains("invalidazione emotiva", "modo variabile");
        assertThat(focused.general().title()).contains("invalidazione emotiva", "un ambito");
        assertThat(broad.general().title()).contains("invalidazione emotiva", "più ambiti");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(3);
            assertThat(result.general().detail()).contains(
                    "non accerta", "manipolazione", "Riconoscere un'emozione",
                    "indipendentemente dalla media", "112", "1522");
        });
        assertThat(broad.areaResults()).extracting(area -> area.title()).containsExactly(
                "Minimizzazione e mancato ascolto",
                "Giudizio e correzione dell'emozione",
                "Rifiuto dell'espressione emotiva");
        assertThat(low.percentage()).isZero();
        assertThat(focused.percentage()).isEqualTo(33);
        assertThat(broad.percentage()).isEqualTo(67);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 0);
    }

    @Test
    void relationalTriangulationTestLoadsTwentyInterleavedItemsFourEditorialLensesAndSources() {
        PsychologicalTest test = catalogue.findById("triangolazione-subita");

        assertThat(test.title()).isEqualTo("Ho vissuto dinamiche di triangolazione?");
        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.questions()).hasSize(20).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "mediazione", "confronti", "alleanze", "confini");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(5));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "mediazione", "confronti", "alleanze", "confini");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "stessa relazione", "frequenza");
        assertThat(test.introductoryText()).contains(
                "adulti", "non validato", "significato limitato", "non prova", "mediazione concordata", "interromperti");
        assertThat(test.references()).hasSize(7).extracting(reference -> reference.url()).containsExactly(
                "https://doi.org/10.1037/cfp0000094",
                "https://doi.org/10.1007/s12144-012-9144-3",
                "https://doi.org/10.7366/1896180020153306",
                "https://doi.org/10.1177/0265407518802451",
                "https://doi.org/10.3389/fpsyg.2022.1013584",
                "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/",
                "https://www.1522.eu/cose-1522/");
    }

    @Test
    void relationalTriangulationProfilesUseFourLensPatternAndKeepInterpretiveAndSafetyLimits() {
        TestResult low = analyzeWithAnswersForTest("triangolazione-subita", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("triangolazione-subita", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("triangolazione-subita", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("triangolazione-subita", 5, 5, 5, 1);

        assertThat(low.general().title()).contains("triangolazione relazionale", "poco presenti");
        assertThat(mixed.general().title()).contains("triangolazione relazionale", "modo variabile");
        assertThat(focused.general().title()).contains("triangolazione relazionale", "una o due aree");
        assertThat(broad.general().title()).contains("triangolazione relazionale", "più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(4);
            assertThat(result.general().detail()).contains(
                    "non accerta", "manipolazione", "mediazione concordata",
                    "indipendentemente dalla media", "112", "1522");
        });
        assertThat(broad.areaResults()).extracting(area -> area.title()).containsExactly(
                "Comunicazione indiretta e mediazione",
                "Confronti e rivalità",
                "Schieramenti e coalizioni",
                "Ambiguità e pressione legata a terze persone");
        assertThat(low.percentage()).isZero();
        assertThat(focused.percentage()).isEqualTo(25);
        assertThat(broad.percentage()).isEqualTo(75);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 100, 0);
    }

    @Test
    void avoidantPersonalityTraitsTestLoadsTwentyFourInterleavedItemsFourAreasAndSources() {
        PsychologicalTest test = catalogue.findById("tratti-evitanti-personalita-adulti");

        assertThat(test.title()).isEqualTo("Tratti associati al disturbo evitante di personalità");
        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.questions()).hasSize(24).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "valutazione", "inadeguatezza", "evitamento", "vicinanza");
        assertThat(test.areas()).allSatisfy(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(6));
        assertThat(test.questions()).extracting(question -> question.areaCode()).startsWith(
                "valutazione", "inadeguatezza", "evitamento", "vicinanza");
        assertThat(test.scoringModel()).isEqualTo("AREA_PROFILE");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultimi sei mesi", "contesti", "frequenza");
        assertThat(test.introductoryText()).contains(
                "adulti", "non validato", "non diagnostica", "ansia sociale", "introversione",
                "neurodivergenza", "interromperti");
        assertThat(test.references()).hasSize(6).extracting(reference -> reference.url()).containsExactly(
                "https://pubmed.ncbi.nlm.nih.gov/29563846/",
                "https://pubmed.ncbi.nlm.nih.gov/26129819/",
                "https://pubmed.ncbi.nlm.nih.gov/30656823/",
                "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1",
                "https://doi.org/10.3389/fpsyg.2018.00341",
                "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_2461_allegato.pdf");
    }

    @Test
    void avoidantPersonalityTraitsProfilesUseFourAreaPatternAndKeepDifferentialLimits() {
        TestResult low = analyzeWithAnswersForTest("tratti-evitanti-personalita-adulti", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("tratti-evitanti-personalita-adulti", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("tratti-evitanti-personalita-adulti", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("tratti-evitanti-personalita-adulti", 5, 5, 5, 1);

        assertThat(low.general().title()).contains("disturbo evitante di personalità", "poco presenti");
        assertThat(mixed.general().title()).contains("disturbo evitante di personalità", "modo variabile");
        assertThat(focused.general().title()).contains("disturbo evitante di personalità", "una o due aree");
        assertThat(broad.general().title()).contains("disturbo evitante di personalità", "più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result -> {
            assertThat(result.areaResults()).hasSize(4);
            assertThat(result.general().detail()).contains(
                    "non accerta", "disturbo di personalità", "ansia sociale", "introversione",
                    "neurodivergenza", "indipendentemente dal livello");
        });
        assertThat(broad.areaResults()).extracting(area -> area.title()).containsExactly(
                "Sensibilità a critica e rifiuto",
                "Percezione di inadeguatezza e non appartenenza",
                "Evitamento e restrizione delle opportunità",
                "Inibizione nella vicinanza e nell'apertura");
        assertThat(low.percentage()).isZero();
        assertThat(focused.percentage()).isEqualTo(25);
        assertThat(broad.percentage()).isEqualTo(75);
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 100, 0);
    }

    @Test
    void emotionalAvailabilityTestLoadsTwentyFourInterleavedItemsFourAreasAndSources() {
        PsychologicalTest test = catalogue.findById("disponibilita-emotiva");

        assertThat(test.title()).isEqualTo("Quanto mi è difficile essere emotivamente disponibile in una relazione?");
        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.questions()).hasSize(24).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "accesso", "condivisione", "vicinanza", "presenza",
                "accesso", "condivisione", "vicinanza", "presenza",
                "accesso", "condivisione", "vicinanza", "presenza",
                "accesso", "condivisione", "vicinanza", "presenza",
                "accesso", "condivisione", "vicinanza", "presenza",
                "accesso", "condivisione", "vicinanza", "presenza");
        assertThat(test.areas()).extracting(area -> area.name()).containsExactly(
                "Riconoscimento e chiarezza del proprio vissuto",
                "Espressione e condivisione emotiva",
                "Vulnerabilità e affidamento nella vicinanza",
                "Presenza e responsività nello scambio");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "stessa relazione sentimentale");
        assertThat(test.introductoryText()).contains(
                "originale", "non validato", "privacy", "confini", "non stabiliscono diagnosi", "interromperti");
        assertThat(test.overallMetricLabel()).isEqualTo("Frequenza complessiva delle difficoltà esplorate");
        assertThat(test.areaMetricLabel()).isEqualTo("Frequenza delle difficoltà nell'area");
        assertThat(test.references()).hasSize(8).extracting(reference -> reference.url()).containsExactly(
                "https://pubmed.ncbi.nlm.nih.gov/23230982/",
                "https://doi.org/10.1037/0022-3514.74.5.1238",
                "https://doi.org/10.1037/pas0000986",
                "https://doi.org/10.4081/ripppo.2019.392",
                "https://pubmed.ncbi.nlm.nih.gov/9032718/",
                "https://pubmed.ncbi.nlm.nih.gov/22653763/",
                "https://doi.org/10.3389/fpsyg.2018.01434",
                "https://doi.org/10.3389/fpsyg.2015.01069");
    }

    @Test
    void emotionalAvailabilityProfilesUseFourAreaPatternAndKeepContextAndSafetyLimits() {
        TestResult low = analyzeWithAnswersForTest("disponibilita-emotiva", 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("disponibilita-emotiva", 3, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("disponibilita-emotiva", 5, 1, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("disponibilita-emotiva", 5, 5, 5, 1);

        assertThat(low.general().title()).contains("disponibilità emotiva nella relazione", "poco presenti");
        assertThat(mixed.general().title()).contains("disponibilità emotiva nella relazione", "modo variabile");
        assertThat(focused.general().title()).contains("disponibilità emotiva nella relazione", "una o due aree");
        assertThat(broad.general().title()).contains("disponibilità emotiva nella relazione", "più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "non accerta cause", "Privacy", "neurodivergenza", "consenso", "sicurezza"));
        assertThat(broad.areaResults()).extracting(area -> area.title()).containsExactly(
                "Riconoscimento e chiarezza del proprio vissuto",
                "Espressione e condivisione emotiva",
                "Vulnerabilità e affidamento nella vicinanza",
                "Presenza e responsività nello scambio");
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 100, 0);
    }

    @Test
    void alexithymiaTestLoadsEighteenInterleavedItemsThreeAreasAndItalianSources() {
        PsychologicalTest test = catalogue.findById("alessitimia");

        assertThat(test.title()).isEqualTo("Alessitimia, vivo senza emozioni?");
        assertThat(test.version()).isEqualTo("1.1");
        assertThat(test.questions()).hasSize(18).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "riconoscimento", "descrizione", "orientamento",
                "riconoscimento", "descrizione", "orientamento",
                "riconoscimento", "descrizione", "orientamento",
                "riconoscimento", "descrizione", "orientamento",
                "riconoscimento", "descrizione", "orientamento",
                "riconoscimento", "descrizione", "orientamento");
        assertThat(test.areas()).extracting(area -> area.name()).containsExactly(
                "Riconoscimento e distinzione delle emozioni",
                "Parole e descrizione del vissuto",
                "Attenzione e riflessione sul mondo interno");
        assertThat(test.answerScale()).isEqualTo("FREQUENCY");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "situazioni diverse");
        assertThat(test.introductoryText()).contains(
                "non significa vivere senza emozioni", "originale", "non validato", "senza riprodurre la TAS-20");
        assertThat(test.references()).hasSize(8).extracting(reference -> reference.url()).containsExactly(
                "https://pubmed.ncbi.nlm.nih.gov/9032718/",
                "https://pubmed.ncbi.nlm.nih.gov/21396720/",
                "https://pubmed.ncbi.nlm.nih.gov/8126686/",
                "https://pubmed.ncbi.nlm.nih.gov/8126688/",
                "https://pubmed.ncbi.nlm.nih.gov/34311556/",
                "https://pubmed.ncbi.nlm.nih.gov/29713295/",
                "https://pubmed.ncbi.nlm.nih.gov/39509403/",
                "https://doi.org/10.1016/j.jpsychores.2020.109940");
    }

    @Test
    void alexithymiaProfilesUseThreeAreaPatternAndRejectTheAbsenceOfEmotionsInference() {
        TestResult low = analyzeWithAnswersForTest("alessitimia", 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("alessitimia", 3, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("alessitimia", 5, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("alessitimia", 5, 5, 1);

        assertThat(low.general().title()).contains("esperienze associate all'alessitimia", "poco presenti");
        assertThat(mixed.general().title()).contains("esperienze associate all'alessitimia", "modo variabile");
        assertThat(focused.general().title()).contains("esperienze associate all'alessitimia", "un'area");
        assertThat(broad.general().title()).contains("esperienze associate all'alessitimia", "più aree");
        assertThat(List.of(low, mixed, focused, broad)).allSatisfy(result ->
                assertThat(result.general().detail()).contains(
                        "non diagnostica alessitimia", "non misura quante emozioni provi", "non stabilisce cause"));
        assertThat(broad.areaResults()).extracting(area -> area.title()).containsExactly(
                "Riconoscimento e distinzione delle emozioni",
                "Parole e descrizione del vissuto",
                "Attenzione e riflessione sul mondo interno");
        assertThat(broad.areaResults()).extracting(area -> area.percentage())
                .containsExactly(100, 100, 0);
    }

    @Test
    void recentWindowQuestionnairesUsePastPerfectiveWordingAfterTheVerbTenseRevision() {
        List<String> revisedTestIds = List.of(
                "gaslighting",
                "breadcrumbing",
                "relazione-dannosa-benessere",
                "invalidazione-emotiva-subita",
                "triangolazione-subita",
                "tratti-evitanti-personalita-adulti",
                "disponibilita-emotiva",
                "alessitimia");

        revisedTestIds.forEach(testId -> {
            PsychologicalTest test = catalogue.findById(testId);
            assertThat(test.version()).isEqualTo("1.1");
            assertThat(test.responseInstruction()).containsIgnoringCase("ultim");
            assertThat(test.questions()).allSatisfy(question -> {
                String text = question.text().toLowerCase(java.util.Locale.ROOT);
                assertThat(text).matches("(?s).*(^|\\s)(ho|ha|hanno|sono|è)\\s.*");
            });
        });

        assertThat(catalogue.findById("gaslighting").responseInstruction()).contains("è accaduto");
        assertThat(catalogue.findById("breadcrumbing").responseInstruction()).contains("è accaduto");
        assertThat(catalogue.findById("invalidazione-emotiva-subita").responseInstruction())
                .contains("le hai comunicato un'emozione");
    }

    @Test
    void situationshipTestLoadsItsOriginalFiveAreaStructureAndItalianEvidence() {
        PsychologicalTest test = catalogue.findById("situationship");

        assertThat(test.title()).isEqualTo("Sto vivendo una situationship?");
        assertThat(test.version()).isEqualTo("1.0");
        assertThat(test.questions()).hasSize(20).allSatisfy(question ->
                assertThat(question.example()).isNull());
        assertThat(test.areas()).extracting(area -> area.code()).containsExactly(
                "definizione", "reciprocita", "direzione", "accordi", "bisogni");
        test.areas().forEach(area -> assertThat(test.questions())
                .filteredOn(question -> question.areaCode().equals(area.code()))
                .hasSize(4));
        assertThat(test.questions()).extracting(question -> question.areaCode()).containsExactly(
                "definizione", "reciprocita", "direzione", "accordi", "bisogni",
                "definizione", "reciprocita", "direzione", "accordi", "bisogni",
                "definizione", "reciprocita", "direzione", "accordi", "bisogni",
                "definizione", "reciprocita", "direzione", "accordi", "bisogni");
        assertThat(test.responseInstruction()).contains("ultimi tre mesi", "stessa relazione", "frequenza");
        assertThat(test.overallMetricLabel()).contains("ambiguità");
        assertThat(test.introductoryText()).contains(
                "termine colloquiale", "non validato", "senza etichetta", "non classifica oggettivamente");
        assertThat(test.references()).hasSize(6);
        assertThat(test.references().get(0).url()).contains("tpmap.org");
        assertThat(test.references()).extracting(reference -> reference.url())
                .contains("https://doi.org/10.1007/s12119-024-10210-6");
    }

    @Test
    void situationshipProfilesUseFiveAreaBoundaryAndKeepLimitsIndependentFromLevel() {
        TestResult low = analyzeWithAnswersForTest("situationship", 1, 1, 1, 1, 1);
        TestResult mixed = analyzeWithAnswersForTest("situationship", 3, 1, 1, 1, 1);
        TestResult focused = analyzeWithAnswersForTest("situationship", 5, 5, 5, 1, 1);
        TestResult broad = analyzeWithAnswersForTest("situationship", 5, 5, 5, 5, 1);

        assertThat(low.general().title()).contains("Ambiguità e accordi", "poco");
        assertThat(mixed.general().title()).contains("Ambiguità e accordi", "modo variabile");
        assertThat(focused.general().title()).contains("Ambiguità e accordi", "alcune aree");
        assertThat(broad.general().title()).contains("Ambiguità e accordi", "molte aree");
        assertThat(broad.areaResults()).extracting(area -> area.percentage()).containsExactly(100, 100, 100, 100, 0);
        List.of(low, mixed, focused, broad).forEach(result -> {
            assertThat(result.general().detail()).contains(
                    "non dimostra una situationship", "senza etichetta", "112", "1522");
        });
    }

    @Test
    void onlyTheInformationTestsRemainAvailable() {
        assertThat(catalogue.findAll())
                .extracting(PsychologicalTest::id)
                .containsExactly("tratti-autistici-adulti", "tratti-adhd-adulti", "tratti-ossessivo-compulsivi", "autostima", "dipendenza-affettiva", "assertivita", "intelligenza-emotiva", "perfezionismo", "ansia-sociale", "dinamiche-narcisistiche-partner", "ansia-generalizzata", "umore-depresso", "people-pleasing", "sindrome-impostore", "autosabotaggio", "tratti-borderline-adulti", "paura-abbandono", "fomo", "intelligenza-linguistica", "intelligenza-intrapersonale", "resilienza-psicologica", "gelosia-partner", "soddisfazione-vita", "ptsd-adulti", "stili-attaccamento", "limerenza", "parentificazione", "gaslighting", "love-bombing", "breadcrumbing", "orbiting", "hoovering", "compatibilita-coppia", "relazione-dannosa-benessere", "invalidazione-emotiva-subita", "triangolazione-subita", "tratti-evitanti-personalita-adulti", "disponibilita-emotiva", "alessitimia", "situationship", "codipendenza-relazionale", "burnout-percepito", "empatia-percepita", "introversione-estroversione", "autocompassione", "ruminazione-mentale", "dismorfofobia", "bisogno-controllo", "camaleonte-sociale", "autoefficacia-percepita", "speranza-obiettivi", "ottimismo", "gratitudine", "assaporare-momenti-positivi", "significato-vita", "curiosita-esplorazione", "esperienze-flow", "presenza-mentale", "flessibilita-psicologica", "supporto-sociale-percepito", "apprezzamento-corpo", "motivazione-personale", "coinvolgimento-lavoro", "recupero-dopo-lavoro", "stress-percepito", "sonno-riposo", "rapporto-rabbia", "confronto-sociale", "tratti-paranoidi-personalita-adulti", "stili-decisionali", "carico-caregiver-familiare", "solitudine-emotiva-sociale", "conflitto-lavoro-famiglia", "equita-percepita-lavoro", "noia-attivita-quotidiane", "dolore-persistente-interferenza", "preoccupazione-clima");
        assertThatIllegalArgumentException().isThrownBy(() -> catalogue.findById("vera-web-app"));
        assertThatIllegalArgumentException().isThrownBy(() -> catalogue.findById("equilibrio-quotidiano"));
    }

    @Test
    void areaBarMapsTheAnswerScaleFromZeroToOneHundred() {
        TestResult result = analyzeWithAnswersForTest("tratti-adhd-adulti", 3, 1, 1, 1);

        assertThat(result.areaResults().get(0).percentage()).isEqualTo(50);
        assertThat(result.areaResults().stream().skip(1)).allSatisfy(area -> assertThat(area.percentage()).isZero());
    }

    @Test
    void overallBarUsesTheAverageAcrossAllAnswers() {
        TestResult result = analyzeWithAnswersForTest("tratti-adhd-adulti", 5, 3, 1, 3);

        assertThat(result.percentage()).isEqualTo(50);
    }

    private TestResult analyzeWithAnswers(int social, int nonVerbal, int routine, int sensory) {
        return analyzeWithAnswersForTest("tratti-autistici-adulti", social, nonVerbal, routine, sensory);
    }

    private TestResult analyzeWithAnswersForTest(String testId, int... areaAnswers) {
        PsychologicalTest test = catalogue.findById(testId);
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int question = 0; question < test.questions().size(); question++) {
            String areaCode = test.questions().get(question).areaCode();
            int areaIndex = java.util.stream.IntStream.range(0, test.areas().size())
                    .filter(index -> test.areas().get(index).code().equals(areaCode))
                    .findFirst()
                    .orElseThrow();
            attempt.answer(question, areaAnswers[areaIndex]);
        }
        return resultService.analyze(test, attempt);
    }
}
