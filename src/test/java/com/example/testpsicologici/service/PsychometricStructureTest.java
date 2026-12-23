package com.example.testpsicologici.service;

import com.example.testpsicologici.model.PsychologicalTest;
import com.example.testpsicologici.model.TestAttempt;
import com.example.testpsicologici.model.TestResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PsychometricStructureTest {

    private static final Pattern SENTENCE_END = Pattern.compile("[.!?](?=\\s|$)");
    private static final Map<String, String> RESULT_TITLE_SUBJECTS = Map.ofEntries(
            Map.entry("tratti-autistici-adulti", "tratti autistici esplorati"),
            Map.entry("tratti-adhd-adulti", "esperienze associate all'adhd"),
            Map.entry("tratti-ossessivo-compulsivi", "esperienze ossessivo-compulsive"),
            Map.entry("autostima", "difficoltà legate all'autostima"),
            Map.entry("dipendenza-affettiva", "dinamiche di dipendenza affettiva"),
            Map.entry("assertivita", "risorse assertive"),
            Map.entry("intelligenza-emotiva", "competenze emotive percepite"),
            Map.entry("perfezionismo", "dinamiche perfezionistiche"),
            Map.entry("ansia-sociale", "esperienze di ansia sociale"),
            Map.entry("dinamiche-narcisistiche-partner", "dinamiche narcisistiche percepite"),
            Map.entry("ansia-generalizzata", "esperienze associate all'ansia generalizzata"),
            Map.entry("umore-depresso", "esperienze di umore depresso"),
            Map.entry("people-pleasing", "dinamiche di people pleasing"),
            Map.entry("sindrome-impostore", "esperienze del fenomeno dell'impostore"),
            Map.entry("autosabotaggio", "meccanismi di autosabotaggio esplorati"),
            Map.entry("tratti-borderline-adulti", "esperienze associate ai tratti borderline"),
            Map.entry("paura-abbandono", "paura dell'abbandono"),
            Map.entry("fomo", "esperienze di fomo"),
            Map.entry("intelligenza-linguistica", "risorse linguistiche percepite"),
            Map.entry("intelligenza-intrapersonale", "risorse intrapersonali percepite"),
            Map.entry("resilienza-psicologica", "risorse di resilienza percepite"),
            Map.entry("gelosia-partner", "esperienze di gelosia verso il partner"),
            Map.entry("soddisfazione-vita", "soddisfazione per i principali ambiti della vita"),
            Map.entry("ptsd-adulti", "esperienze post-traumatiche esplorate"),
            Map.entry("stili-attaccamento", "orientament"),
            Map.entry("limerenza", "dinamiche associate alla limerenza"),
            Map.entry("parentificazione", "esperienze associate alla parentificazione"),
            Map.entry("gaslighting", "esperienze associate al gaslighting"),
            Map.entry("love-bombing", "dinamiche associate al love bombing"),
            Map.entry("breadcrumbing", "dinamiche associate al breadcrumbing"),
            Map.entry("orbiting", "dinamiche associate all'orbiting"),
            Map.entry("hoovering", "dinamiche associate all'hoovering"),
            Map.entry("compatibilita-coppia", "compatibilità percepita nella coppia"),
            Map.entry("relazione-dannosa-benessere", "esperienze relazionali potenzialmente dannose"),
            Map.entry("invalidazione-emotiva-subita", "esperienze di invalidazione emotiva"),
            Map.entry("triangolazione-subita", "dinamiche di triangolazione relazionale"),
            Map.entry("tratti-evitanti-personalita-adulti", "tratti associati al disturbo evitante di personalità"),
            Map.entry("tratti-paranoidi-personalita-adulti", "esperienze di sospetto e cautela"),
            Map.entry("disponibilita-emotiva", "difficoltà di disponibilità emotiva nella relazione"),
            Map.entry("alessitimia", "esperienze associate all'alessitimia"),
            Map.entry("situationship", "ambiguità e accordi nella relazione"),
            Map.entry("codipendenza-relazionale", "dinamiche relazionali esplorate"),
            Map.entry("burnout-percepito", "esperienze lavorative associate al burnout"),
            Map.entry("empatia-percepita", "esperienze di empatia percepita"),
            Map.entry("introversione-estroversione", "esperienze"),
            Map.entry("autocompassione", "autocompassione"),
            Map.entry("ruminazione-mentale", "pensieri ripetitivi sul passato"),
            Map.entry("dismorfofobia", "preoccupazioni per l'aspetto"),
            Map.entry("bisogno-controllo", "bisogno di controllo e prevedibilità"),
            Map.entry("camaleonte-sociale", "adattamento della presentazione sociale"),
            Map.entry("autoefficacia-percepita", "autoefficacia"),
            Map.entry("speranza-obiettivi", "obiettivo"),
            Map.entry("ottimismo", "aspettative sul futuro"),
            Map.entry("gratitudine", "gratitudine"),
            Map.entry("assaporare-momenti-positivi", "savoring"),
            Map.entry("significato-vita", "significato"),
            Map.entry("curiosita-esplorazione", "esplorazione"),
            Map.entry("esperienze-flow", "flow"),
            Map.entry("presenza-mentale", "presenza mentale"),
            Map.entry("flessibilita-psicologica", "flessibilità psicologica"),
            Map.entry("supporto-sociale-percepito", "supporto sociale percepito"),
            Map.entry("apprezzamento-corpo", "apprezzamento del corpo"),
            Map.entry("motivazione-personale", "motivi"),
            Map.entry("coinvolgimento-lavoro", "coinvolgimento nel lavoro"),
            Map.entry("recupero-dopo-lavoro", "esperienze di recupero dopo il lavoro"),
            Map.entry("preoccupazione-clima", "preoccupazioni per il clima"),
            Map.entry("dolore-persistente-interferenza", "interferenze del dolore nella vita quotidiana"),
            Map.entry("noia-attivita-quotidiane", "esperienze di noia"),
            Map.entry("equita-percepita-lavoro", "equità percepita al lavoro"),
            Map.entry("conflitto-lavoro-famiglia", "interferenze tra lavoro e famiglia"),
            Map.entry("solitudine-emotiva-sociale", "esperienze di solitudine"),
            Map.entry("carico-caregiver-familiare", "esperienze di carico nella cura familiare"),
            Map.entry("stress-percepito", "esperienze di stress percepito"),
            Map.entry("sonno-riposo", "esperienze di sonno e riposo"),
            Map.entry("rapporto-rabbia", "esperienze di rabbia"),
            Map.entry("confronto-sociale", "confronto sociale"),
            Map.entry("stili-decisionali", "modalità decisionali"));

    @Autowired
    private TestCatalogue catalogue;

    @Autowired
    private TestResultService resultService;

    @Test
    void everyQuestionnaireHasACompleteBalancedAndInterleavedBlueprint() {
        assertThat(catalogue.findAll()).hasSize(77).allSatisfy(test -> {
            assertThat(new HashSet<>(test.questions())).hasSize(test.questions().size());

            if ("ACE_EXPOSURE".equals(test.scoringModel())) {
                assertThat(test.questions()).hasSize(24);
                assertThat(test.responseInstruction()).contains("18 anni");
                assertThat(test.answerScale()).isEqualTo("ACE_PRESENCE");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("A", "B", "C", "D");
                assertThat(test.questions()).extracting(question -> question.indicatorCode()).doesNotHaveDuplicates();
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
            } else if ("ATTACHMENT_DIMENSIONAL".equals(test.scoringModel())) {
                assertThat(test.questions()).hasSize(24);
                assertThat(test.responseInstruction()).containsIgnoringCase("descrive");
                assertThat(test.answerScale()).isEqualTo("AGREEMENT");
                assertThat(test.areas()).hasSize(2);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(12));
            } else if ("PREVALENT_PROFILE".equals(test.scoringModel())) {
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultimi sei mesi", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).hasSize(3);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(4));
            } else if ("dismorfofobia".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(16);
                assertThat(test.responseInstruction()).contains("ultimo mese", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("pensieri", "verifiche", "gestione", "interferenza");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(4));
            } else if ("supporto-sociale-percepito".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("questo periodo", "quanto è vera");
                assertThat(test.answerScale()).isEqualTo("AGREEMENT");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("ascolto", "orientamento", "pratico");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("stili-decisionali".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.scoringModel()).isEqualTo("DECISION_STYLES");
                assertThat(test.questions()).hasSize(20);
                assertThat(test.responseInstruction()).contains("ultimi tre mesi", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("analisi", "impressioni", "consigli", "rinvio", "rapidita");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("preoccupazione-clima".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(10);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("preoccupazione", "interferenza");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(5));
            } else if ("dolore-persistente-interferenza".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(10);
                assertThat(test.responseInstruction()).contains("ultimi sette giorni", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("attivita", "partecipazione");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(5));
            } else if ("noia-attivita-quotidiane".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultime due settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("disinteresse", "attenzione", "tempo");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("equita-percepita-lavoro".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(16);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("distribuzione", "procedure", "rispetto", "informazioni");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("conflitto-lavoro-famiglia".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(10);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("lavoro-famiglia", "famiglia-lavoro");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(5));
            } else if ("solitudine-emotiva-sociale".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(10);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("emotiva", "sociale");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(5));
            } else if ("confronto-sociale".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(10);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("risultati", "opinioni");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(5));
            } else if ("rapporto-rabbia".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("attivazione", "reazioni", "persistenza");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("sonno-riposo".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("tempo", "sonno", "giorno");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("carico-caregiver-familiare".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("tempo", "fatica", "partecipazione");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("stress-percepito".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("carico", "imprevisti", "margine");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("recupero-dopo-lavoro".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(16);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("distacco", "calma", "attivita", "scelta");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("coinvolgimento-lavoro".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultime quattro settimane", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("energia", "dedizione", "attenzione");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("motivazione-personale".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(16);
                assertThat(test.responseInstruction()).contains("stesso obiettivo", "quanto è vera");
                assertThat(test.answerScale()).isEqualTo("AGREEMENT");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("interesse", "valore", "esterno", "pressione");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("apprezzamento-corpo".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("questo periodo", "quanto è vera");
                assertThat(test.answerScale()).isEqualTo("AGREEMENT");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("rispetto", "cura", "esperienza");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("flessibilita-psicologica".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultimi tre mesi", "quanto spesso");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("apertura", "prospettiva", "azione");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("presenza-mentale".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultimi tre mesi", "quanto spesso");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("azioni", "corpo", "mente");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("esperienze-flow".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultimi tre mesi", "quell'attività");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("assorbimento", "fluidita", "gratificazione");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("curiosita-esplorazione".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultimi tre mesi", "quanto spesso");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("informazioni", "possibilita");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
            } else if ("significato-vita".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("vita attuale", "quanto è vera per te");
                assertThat(test.answerScale()).isEqualTo("AGREEMENT");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("presenza", "ricerca");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
            } else if ("assaporare-momenti-positivi".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultimi tre mesi", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("anticipazione", "momento", "ricordo");
                assertThat(test.questions()).extracting(question -> question.areaCode())
                        .containsExactly("anticipazione", "momento", "ricordo", "anticipazione", "momento", "ricordo",
                                "anticipazione", "momento", "ricordo", "anticipazione", "momento", "ricordo");
            } else if ("gratitudine".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(10);
                assertThat(test.responseInstruction()).contains("ultimi tre mesi", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("contributi", "esperienza");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(5));
            } else if ("ottimismo".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(10);
                assertThat(test.responseInstruction()).contains("situazione attuale", "quanto è vera per te");
                assertThat(test.answerScale()).isEqualTo("AGREEMENT");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("favorevoli", "sfavorevoli");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(5));
            } else if ("speranza-obiettivi".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("vita attuale", "quanto è vera per te");
                assertThat(test.answerScale()).isEqualTo("AGREEMENT");
                assertThat(test.areas()).extracting(area -> area.code()).containsExactly("percorsi", "slancio");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(6));
            } else if ("autoefficacia-percepita".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("vita attuale", "quanto è vera per te");
                assertThat(test.answerScale()).isEqualTo("AGREEMENT");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("avvio", "adattamento", "continuita");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code())).hasSize(4));
            } else if ("camaleonte-sociale".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultimi tre mesi", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("segnali", "espressione", "posizioni");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(4));
            } else if ("bisogno-controllo".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultimi tre mesi", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("anticipo", "gestione", "cambiamenti");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(4));
            } else if ("ruminazione-mentale".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultimo mese", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("ritorno", "valutazione", "persistenza");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(4));
            } else if ("autocompassione".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).contains("ultimi sei mesi", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).extracting(area -> area.code())
                        .containsExactly("gentilezza", "umanita", "equilibrio");
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(4));
            } else if ("orbiting".equals(test.id())) {
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).isNotBlank().containsIgnoringCase("frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).hasSize(2);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(6));
            } else if ("hoovering".equals(test.id())) {
                assertThat(test.questions()).hasSize(12);
                assertThat(test.responseInstruction()).isNotBlank().containsIgnoringCase("quante volte");
                assertThat(test.answerScale()).isEqualTo("OCCURRENCE");
                assertThat(test.areas()).hasSize(2);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(6));
            } else if ("soddisfazione-vita".equals(test.id())) {
                assertThat(test.questions()).hasSize(32);
                assertThat(test.responseInstruction()).isNotBlank().containsIgnoringCase("quanto ti senti soddisfatto/a");
                assertThat(test.answerScale()).isEqualTo("SATISFACTION");
                assertThat(test.areas()).hasSize(8);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(4));
            } else if ("compatibilita-coppia".equals(test.id())) {
                assertThat(test.questions()).hasSize(32);
                assertThat(test.responseInstruction()).isNotBlank().containsIgnoringCase("quanto è vera per te");
                assertThat(test.answerScale()).isEqualTo("AGREEMENT");
                assertThat(test.areas()).hasSize(8);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(4));
            } else if ("relazione-dannosa-benessere".equals(test.id())) {
                assertThat(test.questions()).hasSize(24);
                assertThat(test.responseInstruction()).isNotBlank().containsIgnoringCase("frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).hasSize(6);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(4));
            } else if ("burnout-percepito".equals(test.id()) || "empatia-percepita".equals(test.id())) {
                assertThat(test.version()).isEqualTo("1.0");
                assertThat(test.questions()).hasSize(15);
                assertThat(test.responseInstruction()).contains("ultimi tre mesi", "frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).hasSize(3);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(5));
            } else if ("invalidazione-emotiva-subita".equals(test.id()) || "alessitimia".equals(test.id()) || "tratti-paranoidi-personalita-adulti".equals(test.id())) {
                assertThat(test.questions()).hasSize(18);
                assertThat(test.responseInstruction()).isNotBlank().containsIgnoringCase("frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).hasSize(3);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(6));
            } else if ("triangolazione-subita".equals(test.id()) || "codipendenza-relazionale".equals(test.id())) {
                assertThat(test.questions()).hasSize(20);
                assertThat(test.responseInstruction()).isNotBlank().containsIgnoringCase("frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).hasSize(4);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(5));
            } else if ("situationship".equals(test.id())) {
                assertThat(test.questions()).hasSize(20);
                assertThat(test.responseInstruction()).isNotBlank().containsIgnoringCase("frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).hasSize(5);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(4));
            } else {
                assertThat(test.questions()).hasSize(24);
                assertThat(test.responseInstruction()).isNotBlank().containsIgnoringCase("frequenza");
                assertThat(test.answerScale()).isEqualTo("FREQUENCY");
                assertThat(test.areas()).hasSize(4);
                test.areas().forEach(area -> assertThat(test.questions())
                        .filteredOn(question -> question.areaCode().equals(area.code()))
                        .hasSize(6));
            }

            for (int index = 1; index < test.questions().size(); index++) {
                assertThat(test.questions().get(index).areaCode())
                        .as("Gli item consecutivi di %s devono appartenere ad aree diverse", test.id())
                        .isNotEqualTo(test.questions().get(index - 1).areaCode());
            }
        });
    }

    @Test
    void descriptiveProfilesDependOnAreaPatternRatherThanAnOpaqueOverallCutoff() {
        assertThat(resultService.profileCode(0, 4, 4)).isEqualTo("LOW");
        assertThat(resultService.profileCode(0, 3, 4)).isEqualTo("MIXED");
        assertThat(resultService.profileCode(1, 3, 4)).isEqualTo("FOCUSED");
        assertThat(resultService.profileCode(3, 1, 4)).isEqualTo("BROAD");
        assertThat(resultService.profileCode(0, 2, 2)).isEqualTo("LOW");
        assertThat(resultService.profileCode(0, 1, 2)).isEqualTo("MIXED");
        assertThat(resultService.profileCode(1, 1, 2)).isEqualTo("FOCUSED");
        assertThat(resultService.profileCode(2, 0, 2)).isEqualTo("BROAD");
        assertThat(resultService.profileCode(1, 2, 3)).isEqualTo("FOCUSED");
        assertThat(resultService.profileCode(2, 1, 3)).isEqualTo("BROAD");
        assertThat(resultService.profileCode(6, 2, 8)).isEqualTo("FOCUSED");
        assertThat(resultService.profileCode(7, 1, 8)).isEqualTo("BROAD");
        assertThat(resultService.profileCode(4, 2, 6)).isEqualTo("FOCUSED");
        assertThat(resultService.profileCode(5, 1, 6)).isEqualTo("BROAD");
    }

    @Test
    void descriptiveThresholdsAreAlignedWithResponseCategoryMidpoints() {
        assertThat(TestResultService.LOW_LIMIT).isEqualTo(2.5);
        assertThat(TestResultService.HIGH_LIMIT).isEqualTo(3.5);
    }

    @Test
    void optionalExamplesRemainSeparateBriefAndNonExhaustive() {
        List<String> examples = catalogue.findAll().stream()
                .flatMap(test -> test.questions().stream())
                .map(question -> question.example())
                .filter(example -> example != null)
                .toList();

        assertThat(examples).hasSize(62).allSatisfy(example -> {
            assertThat(example)
                    .isNotBlank()
                    .hasSizeLessThanOrEqualTo(180)
                    .doesNotContainIgnoringCase("per esempio")
                    .endsWith(".");
            assertThat(Character.isLowerCase(example.codePointAt(0))).isTrue();
        });
    }

    @Test
    void everyOverallProfileProvidesAStandaloneDetailedInterpretation() {
        catalogue.findAll().forEach(test -> {
            if ("ACE_EXPOSURE".equals(test.scoringModel())) return;
            List<TestResult> profiles = List.of(
                    analyzeWithAreaAnswers(test, 1, 1, 1, 1),
                    analyzeWithAreaAnswers(test, 3, 3, 3, 3),
                    analyzeWithAreaAnswers(test, 5, 1, 1, 1),
                    analyzeWithAreaAnswers(test, 5, 5, 5, 5));

            if (!"DECISION_STYLES".equals(test.scoringModel())) {
                assertThat(profiles)
                        .as("I quattro profili complessivi di %s devono essere distinti", test.id())
                        .extracting(result -> result.general().title())
                        .doesNotHaveDuplicates();
            }

            profiles.forEach(result -> {
                String description = result.general().description();
                String detail = result.general().detail();

                assertThat(description)
                        .as("Sintesi complessiva di %s: %s", test.id(), result.general().title())
                        .hasSizeGreaterThanOrEqualTo(150);
                assertThat(sentenceCount(description))
                        .as("La sintesi complessiva di %s deve contenere almeno due frasi", test.id())
                        .isGreaterThanOrEqualTo(2);
                assertThat(detail)
                        .as("Approfondimento complessivo di %s: %s", test.id(), result.general().title())
                        .hasSizeGreaterThanOrEqualTo(260);
                assertThat(sentenceCount(detail))
                        .as("L'approfondimento complessivo di %s deve contenere almeno tre frasi", test.id())
                        .isGreaterThanOrEqualTo(3);
            });
        });
    }

    @Test
    void everyOverallTitleNamesItsSpecificSubjectAndProfileDistribution() {
        assertThat(RESULT_TITLE_SUBJECTS).hasSize(catalogue.findAll().size());

        catalogue.findAll().forEach(test -> {
            if ("ACE_EXPOSURE".equals(test.scoringModel())) return;
            List<TestResult> profiles = List.of(
                    analyzeWithAreaAnswers(test, 1, 1, 1, 1),
                    analyzeWithAreaAnswers(test, 3, 3, 3, 3),
                    analyzeWithAreaAnswers(test, 5, 1, 1, 1),
                    analyzeWithAreaAnswers(test, 5, 5, 5, 5));
            String subject = RESULT_TITLE_SUBJECTS.get(test.id());

            assertThat(subject).as("Descrittore del titolo di %s", test.id()).isNotBlank();
            assertThat(profiles).allSatisfy(result ->
                    assertThat(result.general().title()).containsIgnoringCase(subject));
            if ("PREVALENT_PROFILE".equals(test.scoringModel())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("introverso");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("intermedie");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("diverse fra aree");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("estroverso");
            } else if ("ATTACHMENT_DIMENSIONAL".equals(test.scoringModel())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("sicuro");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("intermedie");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("ansioso-preoccupato");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("timoroso-evitante");
            } else if ("orbiting".equals(test.id()) || "hoovering".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("modo variabile");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("una delle due aree");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("entrambe le aree");
            } else if ("soddisfazione-vita".equals(test.id()) || "compatibilita-coppia".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("moderata o variabile");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("alcuni ambiti");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("ampiamente");
            } else if ("relazione-dannosa-benessere".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("modo variabile");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("alcuni ambiti");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("gran parte degli ambiti");
            } else if ("invalidazione-emotiva-subita".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("modo variabile");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un ambito");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più ambiti");
            } else if ("burnout-percepito".equals(test.id()) || "empatia-percepita".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("vari");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("una delle");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più esperienze");
            } else if ("dismorfofobia".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco frequenti");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("una o due aree");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("supporto-sociale-percepito".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("supporto sociale percepito poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("supporto sociale percepito variabile");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("supporto sociale percepito emerge");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("supporto sociale percepito emergono");
            } else if ("stili-decisionali".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poche");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variabili");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("esame");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("variabili");
            } else if ("preoccupazione-clima".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("entrambe");
            } else if ("dolore-persistente-interferenza".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("entrambe");
            } else if ("noia-attivita-quotidiane".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("equita-percepita-lavoro".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco frequenti");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variabili");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("alcune aree");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("molte aree");
            } else if ("conflitto-lavoro-famiglia".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("entrambe");
            } else if ("solitudine-emotiva-sociale".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("entrambe");
            } else if ("confronto-sociale".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferito");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("varia");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("entrambe");
            } else if ("rapporto-rabbia".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("sonno-riposo".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("carico-caregiver-familiare".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("stress-percepito".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("recupero-dopo-lavoro".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("una o due aree");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("coinvolgimento-lavoro".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco riferito");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("varia");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("motivazione-personale".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("pochi motivi");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variabili");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("una o due aree di motivi");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più motivi");
            } else if ("apprezzamento-corpo".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("apprezzamento del corpo riferiti");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("apprezzamento del corpo variabile");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("apprezzamento del corpo emerge");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("apprezzamento del corpo emergono");
            } else if ("flessibilita-psicologica".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("flessibilità psicologica poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("flessibilità psicologica variabili");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("flessibilità psicologica emerge");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("flessibilità psicologica emergono");
            } else if ("presenza-mentale".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("presenza mentale poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("presenza mentale variabili");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("presenza mentale emerge");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("presenza mentale emergono");
            } else if ("esperienze-flow".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("flow poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("flow variabili");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("flow emerge");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("flow emergono");
            } else if ("curiosita-esplorazione".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("ricerca ed esplorazione");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variabili");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("una sola area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("frequenti");
            } else if ("significato-vita".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco rappresentate");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variabile");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("una sola area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("coesistono");
            } else if ("assaporare-momenti-positivi".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco frequenti");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variabili");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("una forma");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più forme");
            } else if ("gratitudine".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("insieme");
            } else if ("ottimismo".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco definite");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variabili");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un tipo");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("coesistono");
            } else if ("speranza-obiettivi".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("contenuti");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un aspetto");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("insieme");
            } else if ("autoefficacia-percepita".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("contenute");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("camaleonte-sociale".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("compare poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("varia");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("bisogno-controllo".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("compare poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("varia");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("ruminazione-mentale".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco frequenti");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("autocompassione".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco frequenti");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("variano");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("alessitimia".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("modo variabile");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("un'area");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            } else if ("situationship".equals(test.id())) {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("modo variabile");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("alcune aree");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("molte aree");
            } else {
                assertThat(profiles.get(0).general().title()).containsIgnoringCase("poco");
                assertThat(profiles.get(1).general().title()).containsIgnoringCase("modo variabile");
                assertThat(profiles.get(2).general().title()).containsIgnoringCase("una o due aree");
                assertThat(profiles.get(3).general().title()).containsIgnoringCase("più aree");
            }
        });
    }

    private TestResult analyzeWithAreaAnswers(PsychologicalTest test, int... areaAnswers) {
        TestAttempt attempt = new TestAttempt(test.questions().size());
        for (int questionIndex = 0; questionIndex < test.questions().size(); questionIndex++) {
            String areaCode = test.questions().get(questionIndex).areaCode();
            int areaIndex = java.util.stream.IntStream.range(0, test.areas().size())
                    .filter(index -> test.areas().get(index).code().equals(areaCode))
                    .findFirst()
                    .orElseThrow();
            attempt.answer(questionIndex, areaAnswers[Math.min(areaIndex, areaAnswers.length - 1)]);
        }
        return resultService.analyze(test, attempt);
    }

    private long sentenceCount(String text) {
        return SENTENCE_END.matcher(text).results().count();
    }
}
