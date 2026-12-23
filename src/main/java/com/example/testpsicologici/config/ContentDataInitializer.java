package com.example.testpsicologici.config;

import com.example.testpsicologici.persistence.InterpretationEntity;
import com.example.testpsicologici.persistence.InterpretationRepository;
import com.example.testpsicologici.persistence.TestAreaEntity;
import com.example.testpsicologici.persistence.TestAreaRepository;
import com.example.testpsicologici.persistence.TestDefinitionEntity;
import com.example.testpsicologici.persistence.TestDefinitionRepository;
import com.example.testpsicologici.persistence.TestQuestionEntity;
import com.example.testpsicologici.persistence.TestQuestionRepository;
import com.example.testpsicologici.persistence.TestReferenceEntity;
import com.example.testpsicologici.persistence.TestReferenceRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class ContentDataInitializer implements ApplicationRunner {

    private final TestDefinitionRepository testRepository;
    private final TestAreaRepository areaRepository;
    private final TestQuestionRepository questionRepository;
    private final TestReferenceRepository referenceRepository;
    private final InterpretationRepository interpretationRepository;

    public ContentDataInitializer(TestDefinitionRepository testRepository, TestAreaRepository areaRepository,
                                  TestQuestionRepository questionRepository,
                                  TestReferenceRepository referenceRepository,
                                  InterpretationRepository interpretationRepository) {
        this.testRepository = testRepository;
        this.areaRepository = areaRepository;
        this.questionRepository = questionRepository;
        this.referenceRepository = referenceRepository;
        this.interpretationRepository = interpretationRepository;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        removeTest("vera-web-app");
        removeTest("equilibrio-quotidiano");
        seedAutismInformationTest();
        seedAdhdInformationTest();
        seedObsessiveCompulsiveInformationTest();
        seedSelfEsteemInformationTest();
        seedEmotionalDependenceInformationTest();
        seedAssertivenessInformationTest();
        seedEmotionalIntelligenceInformationTest();
        seedPerfectionismInformationTest();
        seedSocialAnxietyInformationTest();
        seedPerceivedNarcissisticRelationshipDynamicsTest();
        seedGeneralizedAnxietyInformationTest();
        seedDepressedMoodInformationTest();
        seedPeoplePleasingInformationTest();
        seedImpostorPhenomenonInformationTest();
        seedSelfSabotageInformationTest();
        seedBorderlineTraitsInformationTest();
        seedFearOfAbandonmentInformationTest();
        seedFomoInformationTest();
        seedLinguisticIntelligenceInformationTest();
        seedIntrapersonalIntelligenceInformationTest();
        seedPsychologicalResilienceInformationTest();
        seedPartnerJealousyInformationTest();
        seedLifeSatisfactionInformationTest();
        seedPtsdInformationTest();
        seedAttachmentStylesInformationTest();
        seedLimerenceInformationTest();
        seedParentificationInformationTest();
        seedGaslightingInformationTest();
        seedLoveBombingInformationTest();
        seedBreadcrumbingInformationTest();
        seedOrbitingInformationTest();
        seedHooveringInformationTest();
        seedCoupleCompatibilityInformationTest();
        seedRelationshipWellbeingInformationTest();
        seedPerceivedEmotionalInvalidationTest();
        seedRelationalTriangulationTest();
        seedParanoidPersonalityTraitsInformationTest();
        seedAvoidantPersonalityTraitsInformationTest();
        seedEmotionalAvailabilityInformationTest();
        seedAlexithymiaInformationTest();
        seedSituationshipInformationTest();
        seedRelationalCodependencyInformationTest();
        seedAceExposureQuestionnaire();
        seedOccupationalBurnoutInformationTest();
        seedPerceivedEmpathyInformationTest();
        seedIntroversionExtraversionTest();
        seedSelfCompassionInformationTest();
        seedMentalRuminationInformationTest();
        seedAppearanceConcernsInformationTest();
        seedNeedForControlInformationTest();
        seedSocialChameleonInformationTest();
        seedPerceivedSelfEfficacyInformationTest();
        seedGoalDirectedHopeInformationTest();
        seedOptimismInformationTest();
        seedGratitudeInformationTest();
        seedSavoringInformationTest();
        seedMeaningInLifeInformationTest();
        seedCuriosityExplorationInformationTest();
        seedFlowExperiencesInformationTest();
        seedEverydayAwarenessInformationTest();
        seedPsychologicalFlexibilityInformationTest();
        seedPerceivedSocialSupportInformationTest();
        seedBodyAppreciationInformationTest();
        seedPersonalGoalMotivationInformationTest();
        seedWorkEngagementInformationTest();
        seedAfterWorkRecoveryInformationTest();
        seedPerceivedStressInformationTest();
        seedSleepRestInformationTest();
        seedAngerExperienceInformationTest();
        seedSocialComparisonInformationTest();
        seedDecisionStylesInformationTest();
        seedFamilyCaregiverBurdenInformationTest();
        seedEmotionalSocialLonelinessInformationTest();
        seedWorkFamilyConflictInformationTest();
        seedPerceivedWorkJusticeInformationTest();
        seedDailyBoredomInformationTest();
        seedPersistentPainInterferenceInformationTest();
        seedClimateWorryInformationTest();
        synchronizeEvidenceReferences();
    }

    private void seedAutismInformationTest() {
        String id = "tratti-autistici-adulti";
        String version = "2.7";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Autismo nell'adulto: tratti associati",
                "Autovalutazione informativa",
                "Questionario informativo per adulti su comunicazione sociale, segnali impliciti, routine, flessibilità, interessi e sensibilità sensoriale.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato. Le esperienze descritte possono avere spiegazioni diverse e il risultato non conferma né esclude l'autismo. Per una valutazione è necessario rivolgersi a professionisti qualificati.",
                version, false, true, 1).withSeo(
                "Test autismo adulti online: questionario | Spazio Test",
                "Questionario informativo per adulti su comunicazione sociale, routine e sensibilità sensoriale. 24 domande, 6 minuti, senza registrazione; non diagnostico.")
                .withResponseInstruction("Pensando a come ti capita abitualmente, con quale frequenza riconosci questa esperienza?"));

        saveReference(id, "Clinical testing and diagnosis for autism spectrum disorder — CDC",
                "https://www.cdc.gov/autism/hcp/diagnosis/index.html", 1);
        saveReference(id, "Autism spectrum disorder in adults: diagnosis and management — NICE CG142",
                "https://www.nice.org.uk/guidance/cg142/chapter/Recommendations", 2);

        saveArea(id, "sociale", "Interazione sociale e reciprocità emotiva", 1);
        saveArea(id, "non_verbale", "Comunicazione non verbale e comprensione implicita", 2);
        saveArea(id, "routine", "Routine, flessibilità e comportamenti ripetitivi", 3);
        saveArea(id, "sensoriale", "Interessi focalizzati e sensibilità sensoriale", 4);

        saveQuestions(id, List.of(
                q("sociale", "Nelle conversazioni di gruppo mi è difficile capire quando è il momento di parlare."),
                q("sociale", "Dopo un incontro sociale ripenso a ciò che ho detto per capire se mi sono comportato come previsto."),
                qe("sociale", "Trovo faticoso mantenere una relazione quando le aspettative reciproche non vengono espresse chiaramente.",
                        "non so quanto spesso cercare l'altra persona, proporre un incontro o mostrare vicinanza."),
                q("sociale", "Quando qualcuno condivide un'emozione, non sempre capisco quale risposta si aspetta da me."),
                qe("sociale", "Durante interazioni sociali prolungate devo mantenere uno sforzo consapevole per partecipare.",
                        "seguo intenzionalmente i turni, preparo le risposte o controllo come sto apparendo."),
                q("sociale", "Quando una conversazione cambia rapidamente tono o argomento, mi è difficile adattare il mio modo di partecipare."),
                q("non_verbale", "Mi è difficile capire cosa prova una persona basandomi soltanto sull'espressione del viso o sul tono di voce."),
                q("non_verbale", "Durante una conversazione devo pensare consapevolmente a quanto contatto visivo mantenere."),
                q("non_verbale", "Interpreto in modo letterale battute, allusioni o richieste formulate indirettamente."),
                q("non_verbale", "Preparo mentalmente parole, espressioni o tono di voce prima di affrontare alcune situazioni sociali."),
                qe("non_verbale", "Gesti, posture o regole sociali non dette possono risultarmi difficili da interpretare.",
                        "devo capire quando salutare, quanto avvicinarmi o quando lasciare spazio."),
                q("non_verbale", "Mi capita di non accorgermi che qualcuno vuole concludere o cambiare una conversazione finché non lo dice chiaramente."),
                q("routine", "Un cambiamento imprevisto nei programmi mi richiede molto tempo per adattarmi."),
                q("routine", "Preferisco svolgere alcune attività seguendo ogni volta lo stesso ordine o la stessa procedura."),
                q("routine", "Passare rapidamente da un'attività a un'altra può essere difficile, anche quando so cosa devo fare."),
                qe("routine", "Ripetere piccoli movimenti o gesti mi aiuta a calmarmi.",
                        "tamburellare con le dita, dondolarmi o manipolare un oggetto."),
                q("routine", "Affronto meglio una situazione nuova quando posso conoscerne in anticipo dettagli e passaggi."),
                q("routine", "Se non posso completare un'attività nel modo che avevo previsto, faccio fatica a lasciarla e passare oltre."),
                q("sensoriale", "Mi concentro su un interesse fino a perdere la percezione del tempo."),
                q("sensoriale", "Alcuni miei interessi occupano molto spazio nei miei pensieri e mi spingono ad approfondire ogni dettaglio."),
                q("sensoriale", "Suoni, luci, odori, tessuti o temperature che altri tollerano possono risultarmi molto intensi o distraenti."),
                q("sensoriale", "Cerco volontariamente particolari sensazioni, movimenti, consistenze o suoni perché mi fanno stare bene."),
                q("sensoriale", "Dedicarmi ai miei interessi più intensi mi dà una sensazione importante di calma, energia o stabilità."),
                q("sensoriale", "Dopo un ambiente molto rumoroso, affollato o luminoso, ho bisogno di tempo in tranquillità per recuperare.")));

        saveGlobal(id, "LOW", "I tratti autistici esplorati sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza le esperienze esplorate nelle quattro aree. Comunicazione sociale, comprensione implicita, bisogno di prevedibilità e sensibilità sensoriale non formano, nelle tue risposte, un insieme ampio e ricorrente.",
                "Questo profilo può indicare che tali esperienze sono occasionali, circoscritte oppure attualmente poco rilevanti nella tua vita. Non esclude caratteristiche non rappresentate dagli item, strategie di adattamento molto consolidate o difficoltà che emergono soltanto in contesti specifici. Per comprendere un eventuale dubbio contano storia dello sviluppo, continuità nel tempo e impatto quotidiano: il risultato non conferma né esclude l'autismo e non sostituisce una valutazione professionale.");
        saveGlobal(id, "MIXED", "I tratti autistici esplorati sembrano presenti in modo variabile",
                "Le tue risposte descrivono esperienze presenti in modo diverso tra comunicazione, segnali impliciti, routine e sensibilità sensoriale. Alcuni aspetti sembrano riconoscibili, mentre altri compaiono poco o soprattutto in determinate situazioni.",
                "Un profilo non uniforme può dipendere dalle richieste dell'ambiente, dalla familiarità delle situazioni, dalla stanchezza o dalle strategie utilizzate per adattarti. Esperienze simili possono inoltre essere condivise con ansia, ADHD, stress, differenze comunicative o sensoriali e non indicano da sole autismo. Osserva quali aree emergono sotto, da quando le riconosci e se richiedono uno sforzo significativo: la distribuzione è più informativa della sola media complessiva.");
        saveGlobal(id, "FOCUSED", "I tratti autistici esplorati sembrano più presenti in una o due aree",
                "Le tue risposte mettono in evidenza esperienze ricorrenti in una o due aree, mentre il resto del profilo appare meno coinvolto. La presenza complessiva dipende quindi soprattutto da aspetti specifici e non da un andamento uniforme tra tutte le dimensioni esplorate.",
                "La lettura delle singole aree può chiarire se il nucleo riguarda soprattutto interazione sociale, comunicazione implicita, flessibilità oppure interessi e sensibilità sensoriale. È utile osservare quando compare, se era riconoscibile anche nelle fasi precedenti della vita e quale costo comporta in contesti diversi. Un'area marcata può meritare attenzione, ma non permette da sola di formulare o escludere una diagnosi di autismo.");
        saveGlobal(id, "BROAD", "I tratti autistici esplorati sembrano frequentemente presenti in più aree",
                "Le tue risposte indicano una presenza frequente delle esperienze esplorate in almeno tre aree del questionario. Il profilo coinvolge quindi più aspetti tra comunicazione sociale, comprensione implicita, prevedibilità, interessi e sensibilità sensoriale, anziché concentrarsi in un solo ambito.",
                "Un andamento ampio rende utile considerare continuità fin dall'infanzia, richieste dei diversi ambienti, strategie di compensazione e conseguenze su energia, relazioni, studio, lavoro o autonomia. Anche ansia, ADHD, stress e altre condizioni possono contribuire a esperienze sovrapposte e devono essere considerate. Se il profilo descrive una fatica significativa o bisogni di supporto, puoi parlarne con un professionista esperto di autismo nell'adulto; il risultato resta informativo e non diagnostico.");

        saveAreaInsights(id, "sociale",
                "Nelle situazioni sociali riferisci generalmente poca difficoltà nel seguire lo scambio e comprendere cosa ci si aspetta reciprocamente.",
                "Le interazioni sociali sembrano richiederti uno sforzo variabile: alcune risultano naturali, mentre altre possono portarti ad analizzare consapevolmente ciò che accade o a recuperare energie dopo.",
                "Le tue risposte indicano che comprendere le aspettative reciproche, trovare il proprio spazio nella conversazione o sostenere interazioni prolungate può richiederti uno sforzo significativo.");
        saveAreaInsights(id, "non_verbale",
                "Tono di voce, espressioni, gesti e significati impliciti sembrano esserti in genere accessibili senza un particolare sforzo consapevole.",
                "In alcune situazioni potresti dover prestare attenzione in modo intenzionale a segnali non verbali, ironia, allusioni o regole sociali non espresse.",
                "Le risposte suggeriscono che interpretare segnali non verbali o impliciti e coordinare consapevolmente il tuo modo di comunicare può essere spesso impegnativo.");
        saveAreaInsights(id, "routine",
                "Cambiamenti, transizioni e modi diversi di svolgere le attività sembrano generalmente gestibili senza un forte bisogno di preparazione o ripetizione.",
                "Prevedibilità e continuità possono aiutarti in alcune circostanze, soprattutto quando cambiamenti o passaggi rapidi richiedono più tempo per essere elaborati.",
                "Le tue risposte mostrano un bisogno marcato di prevedibilità o continuità; routine e azioni ripetitive possono avere un ruolo importante nel ritrovare calma, concentrazione o stabilità.");
        saveAreaInsights(id, "sensoriale",
                "Stimoli sensoriali e interessi personali sembrano incidere in modo contenuto sulla tua attenzione e sull'organizzazione della giornata.",
                "Alcuni stimoli o interessi possono assumere per te una particolare intensità, offrendo benessere oppure richiedendo adattamenti in determinati contesti.",
                "Le risposte indicano interessi molto assorbenti e/o una sensibilità sensoriale significativa; questi aspetti possono essere fonti di benessere e competenza, ma anche richiedere protezione da sovraccarico e interruzioni.");
    }

    private void seedAdhdInformationTest() {
        String id = "tratti-adhd-adulti";
        String version = "2.6";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "ADHD nell'adulto: tratti associati",
                "Autovalutazione informativa",
                "Esplora difficoltà ricorrenti relative ad attenzione, organizzazione, gestione del tempo, impulsività e irrequietezza nell'adulto.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato. Rispondi pensando agli ultimi sei mesi; difficoltà simili possono dipendere anche da sonno, stress o altre condizioni. Una diagnosi di ADHD richiede una valutazione specialistica della storia e dell'impatto in più contesti.",
                version, false, true, 2).withSeo(
                "Test ADHD adulti online: questionario | Spazio Test",
                "Questionario informativo per adulti su attenzione, organizzazione, impulsività e irrequietezza. 24 domande, 6 minuti, senza registrazione; non diagnostico.")
                .withResponseInstruction("Pensando agli ultimi sei mesi, con quale frequenza ti è capitato?"));

        saveReference(id, "Attention deficit hyperactivity disorder: diagnosis and management — NICE NG87",
                "https://www.nice.org.uk/guidance/ng87/chapter/recommendations", 1);
        saveReference(id, "ADHD in adults — NHS",
                "https://www.nhs.uk/conditions/adhd-adults/", 2);

        saveArea(id, "attenzione", "Attenzione sostenuta e distraibilità", 1);
        saveArea(id, "organizzazione", "Organizzazione, memoria operativa e gestione del tempo", 2);
        saveArea(id, "impulsivita", "Impulsività e controllo della risposta", 3);
        saveArea(id, "irrequietezza", "Irrequietezza e bisogno di stimolazione", 4);

        saveQuestions(id, List.of(
                q("attenzione", "Durante una lettura prolungata, la mia mente si sposta altrove anche quando cerco di restare concentrato."),
                q("attenzione", "Rumori, notifiche o pensieri improvvisi interrompono facilmente quello che sto facendo."),
                q("attenzione", "Nelle attività che richiedono precisione mi capita di tralasciare dettagli o commettere errori di distrazione."),
                q("attenzione", "Fatico a mantenere l'attenzione su attività lunghe, ripetitive o poco stimolanti."),
                q("attenzione", "Inizio una nuova attività prima di aver concluso quella precedente perché la mia attenzione si è già spostata."),
                q("attenzione", "Durante spiegazioni o istruzioni articolate perdo alcuni passaggi anche quando sto cercando di ascoltare."),
                q("organizzazione", "Sottovaluto il tempo necessario per completare attività o spostamenti."),
                qe("organizzazione", "Mi è difficile suddividere un compito complesso in passaggi e decidere da dove iniziare.",
                        "devo stabilire il primo passo, l'ordine delle attività e le scadenze intermedie."),
                q("organizzazione", "Dimentico appuntamenti, scadenze o impegni anche quando per me sono importanti."),
                q("organizzazione", "Perdo o cerco spesso oggetti necessari, come chiavi, documenti o telefono."),
                q("organizzazione", "Rimando attività che richiedono concentrazione finché l'urgenza non mi costringe a iniziare."),
                qe("organizzazione", "Mi accorgo troppo tardi che più impegni, attività o scadenze si sovrappongono.",
                        "accetto un impegno e solo dopo noto che coincide con un altro."),
                q("impulsivita", "Interrompo le persone o completo le loro frasi prima che abbiano finito di parlare."),
                q("impulsivita", "Prendo decisioni rapidamente e ne valuto le conseguenze solo dopo."),
                q("impulsivita", "Aspettare il mio turno in una conversazione, una fila o un'attività mi richiede molto autocontrollo."),
                q("impulsivita", "Dico qualcosa d'impulso e poco dopo vorrei averci pensato più a lungo."),
                q("impulsivita", "Abbandono un piano per seguire un'idea o un impulso appena comparso, anche se avevo altre priorità."),
                q("impulsivita", "Nelle discussioni reagisco prima di aver compreso fino in fondo ciò che l'altra persona intende."),
                q("irrequietezza", "Quando devo restare fermo a lungo avverto un'irrequietezza interna difficile da ignorare."),
                q("irrequietezza", "Muovo mani o piedi, cambio spesso posizione o cerco occasioni per alzarmi."),
                qe("irrequietezza", "Mi è difficile riposare senza occuparmi contemporaneamente di qualcos'altro.",
                        "mentre guardo un film o riposo, controllo il telefono o avvio un'altra attività."),
                q("irrequietezza", "Quando un'attività non mi coinvolge, cerco rapidamente novità o stimoli più interessanti."),
                q("irrequietezza", "Attività molto lente o attese prolungate mi fanno sentire impaziente o agitato."),
                q("irrequietezza", "Mi sento come se dovessi essere in movimento o impegnato, anche nei momenti in cui vorrei rallentare.")));

        saveGlobal(id, "LOW", "Le esperienze associate all'ADHD sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza le difficoltà esplorate nelle quattro aree. Distraibilità, organizzazione, gestione del tempo, irrequietezza e impulsività non formano, nelle tue risposte, un insieme ampio e ricorrente.",
                "Questo profilo può indicare che tali difficoltà sono occasionali, ben compensate o limitate ad attività particolari. Non esclude problemi recenti, condizioni ambientali sfavorevoli o aspetti non coperti dalle domande. Per comprendere un dubbio sull'ADHD contano esordio nell'infanzia, persistenza, presenza in più contesti e impatto funzionale: il risultato non conferma né esclude l'ADHD.");
        saveGlobal(id, "MIXED", "Le esperienze associate all'ADHD sembrano presenti in modo variabile",
                "Le tue risposte descrivono difficoltà che cambiano tra attenzione, organizzazione, irrequietezza e impulsività. Alcuni aspetti sembrano presenti, mentre altri emergono poco o soprattutto con attività e situazioni particolari.",
                "Sonno, stress, carico mentale, interesse, struttura dell'ambiente e richieste del compito possono modificare molto attenzione e autoregolazione. Anche ansia, umore, uso di sostanze o condizioni fisiche possono produrre esperienze simili o accentuarle. Osserva quali aree emergono sotto, se il modello era presente già nell'infanzia e se compare in più contesti: le risposte da sole non permettono di formulare una diagnosi.");
        saveGlobal(id, "FOCUSED", "Le esperienze associate all'ADHD sembrano più presenti in una o due aree",
                "Le tue risposte mettono in evidenza difficoltà ricorrenti in una o due aree, mentre gli altri aspetti risultano meno coinvolti. La presenza complessiva dipende quindi soprattutto da un nucleo specifico, non da difficoltà uniformi in tutto il profilo.",
                "Le schede di area possono mostrare se il nucleo riguarda attenzione sostenuta, pianificazione e memoria operativa, irrequietezza oppure impulsività. È utile verificare da quanto tempo è presente, quali supporti lo riducono e quanto incide su lavoro, studio, relazioni o gestione quotidiana. Un profilo circoscritto può comunque essere importante, ma non conferma né esclude l'ADHD.");
        saveGlobal(id, "BROAD", "Le esperienze associate all'ADHD sembrano frequentemente presenti in più aree",
                "Le tue risposte indicano difficoltà frequenti in almeno tre aree tra attenzione, organizzazione, gestione del tempo, irrequietezza e impulsività. Il profilo appare quindi esteso a più processi di autoregolazione e non limitato a una sola situazione.",
                "Per interpretarlo contano l'eventuale presenza fin dall'infanzia, la continuità in ambienti diversi e le conseguenze concrete su responsabilità, relazioni, studio, lavoro o sicurezza. Sonno, stress, ansia, depressione, sostanze e condizioni fisiche possono contribuire e richiedono una lettura distinta. Se le difficoltà sono persistenti e interferiscono con la vita quotidiana, puoi valutare una consulenza con un professionista esperto di ADHD nell'adulto; il risultato resta informativo e non diagnostico.");

        saveAreaInsights(id, "attenzione",
                "Riferisci generalmente una buona continuità dell'attenzione, con distrazioni o cali di concentrazione piuttosto occasionali.",
                "La tua capacità di mantenere l'attenzione sembra variare in base a durata, interesse, complessità e quantità di stimoli presenti.",
                "Le risposte indicano una distraibilità frequente o una marcata difficoltà nel mantenere l'attenzione, soprattutto in attività lunghe, ripetitive o ricche di dettagli.");
        saveAreaInsights(id, "organizzazione",
                "Organizzare passaggi, ricordare impegni e stimare i tempi sembra crearti difficoltà solo occasionalmente.",
                "Gestione del tempo, memoria degli impegni e avvio dei compiti possono richiederti strategie o strumenti esterni in alcune situazioni.",
                "Le tue risposte mostrano difficoltà ricorrenti nell'organizzare attività, stimare i tempi, ricordare impegni o iniziare compiti che richiedono uno sforzo mentale prolungato.");
        saveAreaInsights(id, "impulsivita",
                "Nelle tue risposte emerge generalmente la capacità di attendere e valutare prima di parlare, agire o cambiare programma.",
                "In alcune circostanze potresti rispondere o decidere rapidamente, soprattutto quando sei coinvolto, impaziente o sotto pressione.",
                "Le risposte suggeriscono che trattenere una risposta, attendere il proprio turno o considerare le conseguenze prima di agire può richiederti spesso uno sforzo significativo.");
        saveAreaInsights(id, "irrequietezza",
                "Irrequietezza e bisogno di nuovi stimoli sembrano comparire in modo contenuto e generalmente gestibile.",
                "Il bisogno di movimento o stimolazione può aumentare durante attese, attività lente o momenti poco coinvolgenti.",
                "Le tue risposte indicano una sensazione frequente di irrequietezza o un forte bisogno di movimento, attività e stimolazione, anche nei momenti destinati alla pausa.");
    }

    private void seedObsessiveCompulsiveInformationTest() {
        String id = "tratti-ossessivo-compulsivi";
        String version = "1.7";
        String title = "Disturbo ossessivo-compulsivo (DOC): test informativo";
        String seoTitle = "Test disturbo ossessivo-compulsivo (DOC) online | Spazio Test";
        if (syncPresentationIfSeeded(id, version, title, seoTitle)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                title,
                "Autovalutazione informativa",
                "Esplora pensieri intrusivi, dubbio, bisogno di certezza, contaminazione, controlli e rituali nella vita quotidiana.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato. Rispondi pensando all'ultimo mese; pensieri indesiderati o dubbi non indicano l'intenzione di agire. Una valutazione del DOC considera anche disagio, tempo occupato, interferenza e spiegazioni alternative.",
                version, false, true, 3).withSeo(
                seoTitle,
                "Questionario informativo su pensieri ossessivi, compulsioni, dubbi, controlli e rituali. 24 domande, circa 6 minuti, senza registrazione; non diagnostico.")
                .withResponseInstruction("Pensando all'ultimo mese, con quale frequenza ti è capitato?"));

        saveReference(id, "Obsessive compulsive disorder (OCD): symptoms — NHS",
                "https://www.nhs.uk/mental-health/conditions/obsessive-compulsive-disorder-ocd/symptoms/", 1);
        saveReference(id, "Obsessive-Compulsive Disorder: When Unwanted Thoughts or Repetitive Behaviors Take Over — NIMH",
                "https://www.nimh.nih.gov/health/publications/obsessive-compulsive-disorder-when-unwanted-thoughts-or-repetitive-behaviors-take-over", 2);

        saveArea(id, "intrusioni", "Pensieri intrusivi, dubbio e bisogno di certezza", 1);
        saveArea(id, "contaminazione", "Contaminazione, pulizia ed evitamento", 2);
        saveArea(id, "controllo", "Controllo, responsabilità e prevenzione del danno", 3);
        saveArea(id, "rituali", "Ordine, simmetria, ripetizione e rituali mentali", 4);

        saveQuestions(id, List.of(
                q("intrusioni", "Pensieri, immagini o impulsi indesiderati tornano nella mia mente anche quando cerco di lasciarli andare."),
                q("intrusioni", "Dubito di aver fatto qualcosa correttamente anche dopo averlo verificato."),
                qe("intrusioni", "Mi soffermo sul significato di un pensiero indesiderato e temo che dica qualcosa di negativo su di me.",
                        "temo che averlo pensato significhi che potrei volerlo davvero."),
                q("intrusioni", "Ho bisogno di sentirmi completamente certo prima di considerare chiusa una decisione o una situazione."),
                q("intrusioni", "Cerco rassicurazioni da altre persone per calmare dubbi che tendono a ripresentarsi."),
                q("intrusioni", "Evito persone, luoghi o situazioni perché potrebbero attivare pensieri o dubbi che mi mettono a disagio."),
                q("contaminazione", "Temo che oggetti, superfici o contatti possano contaminarmi anche quando il rischio sembra limitato."),
                q("contaminazione", "Lavo le mani, il corpo o alcuni oggetti più a lungo o più spesso di quanto avevo previsto per sentirmi al sicuro."),
                q("contaminazione", "Dopo essermi lavato o aver pulito qualcosa, il dubbio di non essere davvero pulito tende a tornare."),
                q("contaminazione", "Evito di toccare oggetti comuni o di frequentare alcuni luoghi per paura della contaminazione."),
                q("contaminazione", "Separo o maneggio vestiti e oggetti secondo regole precise per evitare di diffondere sporco o contaminazione."),
                q("contaminazione", "Pulizia, lavaggi o precauzioni contro la contaminazione rallentano o interrompono le mie attività."),
                q("controllo", "Controllo più volte di aver chiuso una porta anche quando so di averlo già verificato."),
                qe("controllo", "Mi sento particolarmente responsabile di impedire eventi negativi, anche quando sono poco probabili.",
                        "se non ricontrollo qualcosa, mi sento responsabile di ciò che potrebbe accadere."),
                q("controllo", "Torno sui miei passi o riapro un'attività per assicurarmi di non aver lasciato un pericolo o un errore."),
                qe("controllo", "Ripercorro mentalmente ciò che ho fatto per verificare di non aver causato danni o conseguenze indesiderate.",
                        "ripasso una conversazione, un tragitto o un'azione per accertarmi di non aver commesso un errore."),
                q("controllo", "Ripeto un controllo finché non provo una sensazione sufficiente di sicurezza, anche se i fatti non sono cambiati."),
                q("controllo", "Uscire di casa o concludere un compito può richiedermi più tempo a causa delle verifiche che sento di dover fare."),
                q("rituali", "Sistemo gli oggetti finché l'ordine o la simmetria non mi sembrano esattamente giusti."),
                q("rituali", "Provo un forte disagio quando qualcosa appare asimmetrico, incompleto o fuori posto."),
                q("rituali", "Conto, ripeto parole o formulo pensieri particolari per neutralizzare un dubbio o ridurre l'ansia."),
                q("rituali", "Ripeto gesti o tocco oggetti secondo una sequenza o un numero preciso di volte."),
                q("rituali", "Se una sequenza viene interrotta o non mi sembra eseguita correttamente, sento il bisogno di ricominciare."),
                q("rituali", "Dedico tempo a rendere un'azione esatta o perfetta anche quando non produce un vantaggio pratico.")));

        saveGlobal(id, "LOW", "Le esperienze ossessivo-compulsive sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza pensieri intrusivi, dubbi, controlli e rituali nelle aree esplorate. Le risposte non descrivono un ciclo ossessivo-compulsivo ampio e ricorrente tra contenuti e comportamenti diversi.",
                "Pensieri indesiderati, ricontrolli e preferenze per l'ordine possono comparire occasionalmente in molte persone. Un profilo contenuto non esclude però esperienze molto specifiche, recenti o non incluse negli item. Per una valutazione contano soprattutto disagio, tempo occupato, difficoltà a interrompere il ciclo ed effetto sulla vita: il risultato non conferma né esclude un disturbo ossessivo-compulsivo.");
        saveGlobal(id, "MIXED", "Le esperienze ossessivo-compulsive sembrano presenti in modo variabile",
                "Le tue risposte descrivono pensieri o comportamenti ripetitivi presenti in modo diverso tra le aree esplorate. Alcuni contenuti sembrano riconoscibili, mentre altri compaiono poco o soprattutto in particolari momenti e situazioni.",
                "Stress, ansia, responsabilità percepita, disgusto e bisogno di certezza possono intensificare dubbi e rituali senza produrre un quadro uniforme. È utile distinguere le abitudini preferite dai comportamenti sentiti come obbligati e osservare sollievo, durata e interferenza. Le schede sotto chiariscono dove si concentra il profilo, ma le risposte da sole non permettono di formulare una diagnosi.");
        saveGlobal(id, "FOCUSED", "Le esperienze ossessivo-compulsive sembrano più presenti in una o due aree",
                "Le tue risposte mettono in evidenza pensieri o comportamenti ricorrenti in una o due aree, mentre il resto del profilo appare meno coinvolto. La presenza complessiva è quindi sostenuta soprattutto da specifici temi o rituali, non da un andamento diffuso.",
                "L'analisi per area può indicare se emergono maggiormente intrusioni e dubbio, contaminazione, controllo oppure ordine e rituali mentali. Osserva quanto tempo richiedono, quale emozione cercano di ridurre e se determinano evitamenti, rassicurazioni o rallentamenti. Un profilo circoscritto può causare comunque sofferenza, ma non conferma né esclude un disturbo ossessivo-compulsivo.");
        saveGlobal(id, "BROAD", "Le esperienze ossessivo-compulsive sembrano frequentemente presenti in più aree",
                "Le tue risposte indicano pensieri intrusivi, dubbi o rituali frequenti in almeno tre aree del questionario. Il profilo coinvolge quindi più contenuti e modalità di neutralizzazione, controllo o evitamento anziché un'unica abitudine circoscritta.",
                "Un andamento ampio rende importante osservare tempo assorbito, sollievo temporaneo, difficoltà a resistere e conseguenze su autonomia e attività quotidiane. Ansia, depressione, stress, tic e altre condizioni possono coesistere o richiedere una spiegazione differente. Se le esperienze provocano forte disagio o interferiscono con relazioni, studio o lavoro, puoi parlarne con un professionista qualificato; il risultato resta informativo e non diagnostico.");

        saveAreaInsights(id, "intrusioni",
                "Pensieri indesiderati e dubbi sembrano generalmente passare senza occupare a lungo la tua attenzione o richiedere particolari rassicurazioni.",
                "In alcune situazioni pensieri intrusivi, dubbi o bisogno di certezza possono tornare e richiederti uno sforzo per lasciarli andare.",
                "Le risposte indicano pensieri intrusivi o dubbi ricorrenti e un forte bisogno di certezza, rassicurazione o evitamento per ridurre il disagio.");
        saveAreaInsights(id, "contaminazione",
                "Timori di contaminazione e attività di pulizia sembrano comparire in modo contenuto e generalmente proporzionato alla situazione.",
                "In alcuni contesti il timore di sporco o contaminazione può portarti a lavare, pulire, separare oggetti o evitare contatti più del previsto.",
                "Le risposte mostrano timori di contaminazione ricorrenti e rituali di pulizia o evitamento che possono richiedere tempo e limitare alcune attività.");
        saveAreaInsights(id, "controllo",
                "Controlli e preoccupazioni di aver causato errori o danni sembrano generalmente limitati e facili da concludere.",
                "In determinate situazioni potresti ripetere verifiche o ripercorrere mentalmente le tue azioni per raggiungere una sensazione sufficiente di sicurezza.",
                "Le risposte indicano controlli ripetuti e un forte senso di responsabilità nel prevenire errori o danni, anche dopo aver già verificato la situazione.");
        saveAreaInsights(id, "rituali",
                "Ordine, simmetria e piccole abitudini ripetitive sembrano incidere poco sul tuo tempo e sulla possibilità di cambiare sequenza.",
                "In alcune circostanze potresti cercare una sensazione di completezza attraverso ordine, conteggi, ripetizioni o rituali mentali.",
                "Le risposte mostrano un bisogno ricorrente di ordine, simmetria o ripetizione; sequenze e rituali mentali possono essere difficili da interrompere finché non sembrano eseguiti nel modo giusto.");
    }

    private void seedSelfEsteemInformationTest() {
        String id = "autostima";
        String version = "1.6";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Autostima",
                "Autovalutazione informativa",
                "Esplora il rapporto con il valore personale, la fiducia in sé, gli errori, le critiche e il confronto con gli altri.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e non clinicamente validato. Non misura il tuo valore come persona: descrive soltanto quanto spesso, negli ultimi tre mesi, hai riconosciuto alcune difficoltà nel rapporto con te stesso. Le risposte possono cambiare nel tempo e nei diversi contesti.",
                version, false,
                "Difficoltà complessive relative all'autostima",
                "Frequenza delle difficoltà",
                true, 4).withSeo(
                "Test autostima online: questionario | Spazio Test",
                "Questionario su valore personale, fiducia in sé, errori, critiche e confronto. 24 domande, 6 minuti, senza registrazione; non misura il tuo valore.")
                .withResponseInstruction("Pensando agli ultimi tre mesi, con quale frequenza ti è capitato?"));

        saveReference(id, "Rosenberg Self-Esteem Scale — University of Maryland",
                "https://socy.umd.edu/about-us/rosenberg-self-esteem-scale", 1);
        saveReference(id, "The Development of Self-Esteem",
                "https://doi.org/10.1177/0963721414547414", 2);

        saveArea(id, "valore", "Valore personale e autoaccettazione", 1);
        saveArea(id, "fiducia", "Fiducia personale ed espressione dei bisogni", 2);
        saveArea(id, "autocritica", "Autocritica e risposta agli errori", 3);
        saveArea(id, "approvazione", "Stabilità, confronto e bisogno di approvazione", 4);

        saveQuestions(id, List.of(
                q("valore", "Mi considero meno degno di rispetto o considerazione rispetto alle altre persone."),
                q("valore", "Quando penso ai miei difetti, faccio fatica a riconoscere anche le mie qualità."),
                q("valore", "Mi è difficile accettare parti di me che non corrispondono a come vorrei essere."),
                q("valore", "Quando ricevo un complimento, tendo a sminuirlo o a pensare che non sia davvero meritato."),
                q("valore", "Penso di avere poco di cui essere orgoglioso nel mio percorso personale."),
                qe("valore", "Parto da un singolo limite o difetto per giudicare negativamente il mio valore complessivo.",
                        "dopo un errore penso “sono incapace”, non soltanto “in questa occasione ho sbagliato”."),
                q("fiducia", "Rinuncio a provare qualcosa che mi interessa perché temo di non esserne capace."),
                q("fiducia", "Dubito delle mie decisioni anche dopo averle valutate con attenzione."),
                q("fiducia", "Ho bisogno che un'altra persona confermi la mia opinione prima di fidarmi del mio giudizio."),
                q("fiducia", "Evito di esprimere ciò che penso per paura che la mia opinione abbia poco valore."),
                q("fiducia", "Faccio fatica a dire di no o a proteggere i miei bisogni perché temo di non avere il diritto di farlo."),
                q("fiducia", "Considero gli errori una prova della mia incapacità, invece di valutarli come eventi specifici."),
                q("autocritica", "Dopo un errore mi rivolgo parole più dure di quelle che userei con una persona a cui voglio bene."),
                q("autocritica", "Ripenso a lungo ai miei sbagli anche quando non posso più modificarli."),
                q("autocritica", "Un insuccesso in un ambito mi fa sentire incapace anche in aspetti non collegati."),
                q("autocritica", "Pretendo da me stesso di non sbagliare anche quando sto imparando qualcosa di nuovo."),
                q("autocritica", "Mi è difficile perdonarmi per decisioni o comportamenti che oggi affronterei diversamente."),
                q("autocritica", "Se non raggiungo standard molto elevati, tendo a considerare privo di valore ciò che ho fatto."),
                qe("approvazione", "L'opinione che ho di me cambia sensibilmente dopo una critica o un commento negativo.",
                        "un commento negativo mi fa mettere in dubbio qualità che fino a poco prima riconoscevo."),
                q("approvazione", "Ho bisogno che i miei risultati vengano riconosciuti per sentirmi adeguato."),
                q("approvazione", "Cambio il mio modo di comportarmi per evitare la disapprovazione, anche quando non mi rappresenta."),
                q("approvazione", "Confrontare la mia vita o i miei risultati con quelli degli altri mi fa sentire inadeguato."),
                q("approvazione", "Cerco rassicurazioni o conferme dagli altri per riuscire a sentirmi a posto con me stesso."),
                qe("approvazione", "Un rifiuto, un'esclusione o un disaccordo mi porta a dubitare del mio valore personale.",
                        "interpreto un no a una mia proposta come un giudizio sul mio valore.")));

        saveGlobal(id, "LOW", "Le difficoltà legate all'autostima sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza le difficoltà relative a valore personale, fiducia, autocritica e bisogno di approvazione. Le risposte descrivono un'immagine di te abbastanza stabile nelle diverse aree, senza una pressione diffusa sul senso di valore personale.",
                "Questo non significa sentirti sempre sicuro o non essere influenzato da errori, confronti e critiche. Il profilo suggerisce però che questi eventi tendono a non definire interamente il modo in cui ti consideri e che riesci generalmente a integrare qualità e limiti. Osserva comunque eventuali ambiti molto specifici non rappresentati dalla media: il questionario descrive le risposte attuali e non misura il tuo valore.");
        saveGlobal(id, "MIXED", "Le difficoltà legate all'autostima sembrano presenti in modo variabile",
                "Le tue risposte descrivono un rapporto con te stesso stabile in alcune aree e più vulnerabile in altre. Valore personale, fiducia, risposta agli errori e bisogno di conferme non si muovono quindi tutti nello stesso modo.",
                "Il tipo di compito, la relazione coinvolta, lo stress e il confronto con gli altri possono modificare temporaneamente il giudizio su di te. Individua nelle schede sotto dove l'equilibrio cambia e quali eventi trasformano un dubbio circoscritto in una valutazione globale della persona. Questa variabilità non definisce un livello fisso di autostima e può essere compresa meglio osservando situazioni e conseguenze concrete.");
        saveGlobal(id, "FOCUSED", "Le difficoltà legate all'autostima sembrano più presenti in una o due aree",
                "Le risposte evidenziano difficoltà ricorrenti in una o due aree, mentre il resto del profilo appare più stabile. La pressione sull'autostima sembra quindi concentrarsi su un meccanismo specifico anziché coinvolgere uniformemente ogni modo di valutarti.",
                "Le analisi per area possono chiarire se emergono soprattutto valore personale, espressione dei bisogni, risposta a errori e critiche oppure confronto e approvazione. Nota quali eventi attivano dubbi o autocritica, quanto durano e se influenzano decisioni che vanno oltre la situazione iniziale. Un nucleo circoscritto può meritare attenzione, ma questo questionario non è una valutazione clinica e non definisce il tuo valore personale.");
        saveGlobal(id, "BROAD", "Le difficoltà legate all'autostima sembrano frequentemente presenti in più aree",
                "Le tue risposte indicano difficoltà frequenti in almeno tre aree del rapporto con te stesso. Riconoscere il tuo valore, fidarti delle tue possibilità, attraversare errori e critiche e mantenere autonomia dal giudizio altrui sembrano quindi richiedere uno sforzo diffuso.",
                "Un profilo ampio può rendere più facile interpretare singoli insuccessi come giudizi sulla persona e sottovalutare risultati o qualità che non coincidono con quella lettura. Relazioni, esperienze passate, stress e condizioni di vita possono contribuire in modi differenti e vanno considerati insieme alle risposte. Se questo modo di guardarti provoca sofferenza, limita scelte e relazioni o porta a rinunce frequenti, parlarne con uno psicologo o psicoterapeuta può aiutarti; il risultato resta informativo e non diagnostico.");

        saveAreaInsights(id, "valore",
                "Riesci generalmente a riconoscere il tuo valore personale anche quando noti difetti, limiti o aspetti di te che vorresti cambiare.",
                "Il senso del tuo valore può indebolirsi in alcune circostanze, soprattutto quando l'attenzione si concentra su difetti, insicurezze o qualità che fai fatica a riconoscere.",
                "Le risposte mostrano una difficoltà frequente nel riconoscere qualità e dignità personale senza lasciare che limiti o difetti definiscano l'immagine complessiva di te.");
        saveAreaInsights(id, "fiducia",
                "Nelle tue risposte emerge generalmente fiducia nel tuo giudizio e la possibilità di esprimere opinioni, decisioni e bisogni anche senza continue conferme.",
                "La fiducia nelle tue capacità e nel diritto di esprimerti sembra variare: novità, decisioni importanti o timore del conflitto possono aumentare dubbi e bisogno di conferme.",
                "Le risposte indicano dubbi ricorrenti sulle tue capacità e decisioni, insieme alla difficoltà di dare spazio alle tue opinioni o proteggere i tuoi bisogni.");
        saveAreaInsights(id, "autocritica",
                "Errori e insuccessi sembrano generalmente restare eventi specifici, senza trasformarsi in un giudizio globale e duraturo sulla tua persona.",
                "In alcune situazioni l'autocritica può diventare severa o prolungata, soprattutto quando un risultato è importante o le aspettative verso te stesso sono elevate.",
                "Le risposte mostrano una risposta spesso dura agli errori: sbagli e insuccessi possono alimentare giudizi globali, rimuginio e difficoltà a perdonarti o riconoscere ciò che hai comunque fatto.");
        saveAreaInsights(id, "approvazione",
                "Critiche, risultati e confronti sembrano influenzarti senza determinare stabilmente il valore che attribuisci a te stesso.",
                "In alcuni contesti l'opinione che hai di te può dipendere maggiormente da risultati, conferme, appartenenza o confronto con le altre persone.",
                "Le risposte indicano che giudizi, rifiuti, risultati e confronto sociale possono modificare spesso e intensamente il modo in cui valuti te stesso.");
    }

    private void seedEmotionalDependenceInformationTest() {
        String id = "dipendenza-affettiva";
        String version = "1.6";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Dipendenza affettiva",
                "Autovalutazione informativa",
                "Esplora paura dell'abbandono, bisogno di rassicurazione, rinunce personali, autonomia e confini nelle relazioni affettive.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato; non stabilisce se una relazione sia sana. Rispondi pensando alla relazione attuale o a una relazione affettiva significativa recente. Non rileva abusi: controllo, minacce e violenza non sono responsabilità di chi li subisce; il 1522 offre aiuto gratuito alle donne vittime di violenza e stalking.",
                version, false,
                "Frequenza complessiva delle dinamiche esplorate",
                "Frequenza delle dinamiche",
                true, 5).withSeo(
                "Test dipendenza affettiva online | Spazio Test",
                "Questionario su paura dell'abbandono, rassicurazione, autonomia e confini nella relazione. 24 domande, 6 minuti, senza registrazione; non diagnostico.")
                .withResponseInstruction("Pensando alla relazione indicata nell'introduzione, con quale frequenza ti è capitato?"));

        saveReference(id, "I disturbi da addiction nelle dipendenze non legate a sostanze — Ministero della Salute",
                "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_3313_allegato.pdf", 1);
        saveReference(id, "Conceptualizing love addiction within the attachment perspective",
                "https://pmc.ncbi.nlm.nih.gov/articles/PMC12284683/", 2);

        saveArea(id, "separazione", "Paura della separazione e bisogno di rassicurazione", 1);
        saveArea(id, "autonomia", "Autonomia, interessi e rete personale", 2);
        saveArea(id, "confini", "Confini, bisogni e reciprocità", 3);
        saveArea(id, "regolazione", "Regolazione emotiva e centralità della relazione", 4);

        saveQuestions(id, List.of(
                q("separazione", "Quando la persona a cui sono legato tarda a rispondere, temo che il suo interesse per me sia diminuito."),
                q("separazione", "Ho bisogno di ricevere conferme frequenti sui sentimenti che l'altra persona prova per me."),
                q("separazione", "La distanza o il tempo trascorso separati mi provocano un'ansia difficile da calmare."),
                q("separazione", "Interpreto silenzi, stanchezza o cambiamenti di tono come possibili segnali di rifiuto o abbandono."),
                q("separazione", "L'idea che la relazione possa finire mi sembra insopportabile anche quando al suo interno sto male."),
                q("separazione", "Dopo un conflitto sento di dover ristabilire subito il contatto, anche se avrei bisogno di tempo per capire cosa provo."),
                q("autonomia", "Cambio o cancello programmi personali per essere disponibile ogni volta che l'altra persona lo desidera."),
                q("autonomia", "Trascuro amicizie, famiglia o interessi per dedicare quasi tutto il mio tempo alla relazione."),
                q("autonomia", "Faccio fatica a godermi attività o momenti piacevoli quando sono senza la persona a cui sono legato."),
                qe("autonomia", "Organizzo decisioni importanti soprattutto in funzione della relazione, anche quando questo mi penalizza.",
                        "rinuncio a un'opportunità o scelgo dove vivere soprattutto per evitare la distanza."),
                q("autonomia", "Quando sono coinvolto in una relazione, obiettivi e progetti personali perdono importanza."),
                q("autonomia", "Se l'altra persona disapprova una mia scelta, tendo ad abbandonarla anche quando per me conta molto."),
                q("confini", "Accetto comportamenti che mi feriscono pur di evitare distanza, tensioni o una possibile rottura."),
                q("confini", "Mi è difficile dire di no all'altra persona quando ciò che chiede supera i miei limiti."),
                qe("confini", "Mi sento responsabile dell'umore e del benessere dell'altra persona anche quando non dipendono da me.",
                        "penso di dover calmare, rassicurare o rendere felice l'altra persona."),
                q("confini", "Metto da parte bisogni o emozioni importanti per non rischiare di compromettere il legame."),
                q("confini", "Giustifico mancanze di rispetto ripetute perché temo di perdere la relazione."),
                q("confini", "Controllo attentamente parole e comportamenti per evitare che l'altra persona si allontani o ritiri il proprio affetto."),
                q("regolazione", "Il mio umore dipende molto dall'attenzione o dalla disponibilità che ricevo dall'altra persona."),
                q("regolazione", "I pensieri sulla relazione occupano così tanto spazio da rendermi difficile concentrarmi su altro."),
                q("regolazione", "Quando temo un allontanamento, cerco ripetutamente di ristabilire il contatto."),
                q("regolazione", "Dopo una rottura o un allontanamento sento un impulso forte a ristabilire il rapporto, anche sapendo che mi faceva stare male."),
                qe("regolazione", "Minimizzo incompatibilità importanti per proteggere l'immagine della relazione.",
                        "metto in secondo piano differenze su valori, progetti o rispetto reciproco."),
                q("regolazione", "Senza una relazione affettiva mi sento privo di direzione.")));

        saveGlobal(id, "LOW", "Le dinamiche di dipendenza affettiva sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza le dinamiche di dipendenza affettiva nelle quattro aree esplorate. Vicinanza, rassicurazione e importanza della relazione sembrano convivere generalmente con autonomia, confini e interessi personali.",
                "Questo non significa vivere ogni legame senza paura, gelosia o bisogno dell'altra persona. Le risposte suggeriscono però che tali esperienze tendono a non determinare stabilmente il tuo valore, le tue scelte o l'accesso alla rete personale. Osserva comunque eventuali relazioni o fasi specifiche che la media può non rappresentare: il risultato non definisce se una relazione sia sana e non rileva abusi o violenza.");
        saveGlobal(id, "MIXED", "Le dinamiche di dipendenza affettiva sembrano presenti in modo variabile",
                "Le tue risposte descrivono un equilibrio relazionale che cambia tra paura della separazione, autonomia, confini e regolazione emotiva. Alcune dinamiche sembrano presenti, mentre altre emergono poco o soprattutto in determinate fasi del legame.",
                "Distanza, conflitti, incertezza o periodi di vulnerabilità possono aumentare il bisogno di rassicurazione e rendere più difficile proteggere i tuoi spazi. Nota con quali persone e circostanze avviene, se la risposta si riduce quando il contesto cambia e quale costo comporta per interessi, riposo e relazioni. La variabilità è più informativa di una singola etichetta e il questionario non stabilisce la qualità complessiva della relazione.");
        saveGlobal(id, "FOCUSED", "Le dinamiche di dipendenza affettiva sembrano più presenti in una o due aree",
                "Una o due aree emergono con maggiore frequenza, mentre negli altri aspetti del legame sembra esserci più equilibrio. La presenza complessiva dipende quindi soprattutto da un meccanismo relazionale specifico e non da una perdita uniforme di autonomia.",
                "Le schede sotto possono chiarire se il nucleo riguarda separazione e rassicurazione, interessi personali, confini e reciprocità oppure stabilità emotiva. Osserva quali situazioni lo attivano, quali rinunce produce e se l'altra persona rispetta bisogni e limiti quando vengono espressi. Il risultato è informativo, non definisce te né la tua relazione e non può riconoscere una situazione abusante.");
        saveGlobal(id, "BROAD", "Le dinamiche di dipendenza affettiva sembrano frequentemente presenti in più aree",
                "Le risposte indicano dinamiche frequenti in almeno tre aree, con possibile riduzione dell'autonomia e forte dipendenza dal legame per sentirti stabile. Paura della separazione, rinunce, difficoltà nei confini e regolazione emotiva sembrano intrecciarsi anziché restare circoscritte a un solo aspetto.",
                "Un andamento ampio rende utile osservare isolamento, perdita di interessi, possibilità reale di dire no e conseguenze del rapporto sul benessere. Se queste dinamiche causano sofferenza o rendono difficile interrompere una relazione che ti fa stare male, confrontarti con uno psicologo o psicoterapeuta può aiutarti a comprenderle senza giudizio. Controllo, minacce e violenza non sono colpa tua: in questi casi la priorità è trovare un aiuto sicuro, indipendentemente dal punteggio; il questionario resta informativo e non diagnostico.");

        saveAreaInsights(id, "separazione",
                "Distanza, silenzi e conflitti sembrano generalmente gestibili senza un bisogno continuo di conferme o il timore immediato di perdere il legame.",
                "In alcune situazioni l'incertezza può aumentare il bisogno di rassicurazione e portarti a interpretare segnali ambigui come possibili indizi di allontanamento.",
                "Le risposte mostrano una paura frequente della separazione o del rifiuto, insieme a un bisogno urgente di conferme e ricontatto quando percepisci distanza.");
        saveAreaInsights(id, "autonomia",
                "La relazione sembra lasciare generalmente spazio ad amicizie, interessi, decisioni e progetti personali.",
                "Il tuo spazio personale può ridursi in alcuni periodi o relazioni, soprattutto quando temi che coltivare interessi e scelte autonome possa creare distanza.",
                "Le risposte indicano che la relazione tende spesso a prevalere su amicizie, attività, decisioni o obiettivi personali, limitando il tuo spazio autonomo.");
        saveAreaInsights(id, "confini",
                "Riesci generalmente a riconoscere i tuoi bisogni, esprimere limiti e distinguere ciò di cui sei responsabile da ciò che appartiene all'altra persona.",
                "In alcune circostanze potresti mettere da parte bisogni o limiti per proteggere il legame, soprattutto quando temi conflitti, disapprovazione o distanza.",
                "Le risposte mostrano una difficoltà frequente nel proteggere confini e bisogni, fino ad accettare rinunce o comportamenti dolorosi per evitare di perdere la relazione.");
        saveAreaInsights(id, "regolazione",
                "Il tuo equilibrio emotivo e la tua attenzione sembrano dipendere in modo contenuto dall'andamento della relazione o dalla disponibilità dell'altra persona.",
                "Pensieri, umore e bisogno di contatto possono diventare più intensi in momenti di incertezza, distanza o rottura, pur lasciando spazio anche ad altri aspetti della vita.",
                "Le risposte indicano che relazione, contatto e disponibilità dell'altra persona possono assorbire spesso pensieri ed emozioni, rendendo difficile ritrovare stabilità in modo autonomo.");
    }

    private void seedAssertivenessInformationTest() {
        String id = "assertivita";
        String version = "1.6";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Assertività",
                "Autovalutazione informativa",
                "Esplora quanto riesci a esprimere opinioni e bisogni, dire di no, proteggere i tuoi confini e affrontare i disaccordi.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato. Rispondi in base a ciò che fai davvero nei diversi contesti, non a ciò che ritieni desiderabile. L'assertività dipende anche da cultura, relazioni e sicurezza: non esporsi in una situazione minacciosa può essere una scelta protettiva.",
                version, false,
                "Frequenza complessiva dei comportamenti assertivi",
                "Frequenza dei comportamenti assertivi",
                true, 6).withSeo(
                "Test assertività online: questionario | Spazio Test",
                "Questionario informativo su opinioni, bisogni, capacità di dire di no, confini e disaccordi. 24 domande, circa 6 minuti e nessuna registrazione.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e ai diversi contesti, con quale frequenza lo hai fatto?"));

        saveReference(id, "A 30-Item Schedule for Assessing Assertive Behavior",
                "https://doi.org/10.1016/S0005-7894(73)80120-0", 1);
        saveReference(id, "Normative studies with the Scale for Interpersonal Behaviour",
                "https://doi.org/10.1016/S0191-8869(98)00252-9", 2);

        saveArea(id, "espressione", "Espressione di opinioni, bisogni ed emozioni", 1);
        saveArea(id, "confini", "Confini, rifiuto e tutela dei propri diritti", 2);
        saveArea(id, "confronto", "Confronto, critiche e gestione del disaccordo", 3);
        saveArea(id, "iniziativa", "Iniziativa, richieste e riconoscimento reciproco", 4);

        saveQuestions(id, List.of(
                q("espressione", "Esprimo la mia opinione anche quando è diversa da quella delle persone presenti."),
                q("espressione", "Comunico ciò di cui ho bisogno prima che il disagio si trasformi in frustrazione o risentimento."),
                qe("espressione", "Descrivo come mi sento parlando della mia esperienza personale.",
                        "dico “mi sono sentito escluso” invece di attribuire intenzioni all'altra persona."),
                q("espressione", "Quando una mia preferenza conta, la esprimo invece di adeguarmi automaticamente alle scelte altrui."),
                q("espressione", "Intervengo quando una mia idea, un contributo o un merito non vengono riconosciuti correttamente."),
                q("espressione", "Se vengo frainteso, chiarisco con calma ciò che intendevo dire o chiedere."),
                q("confini", "Dico di no a una richiesta quando non posso o non voglio accettarla, senza inventare scuse."),
                q("confini", "Segnalo in modo diretto quando un comportamento mi mette a disagio o supera un mio limite."),
                q("confini", "Proteggo il tempo e le energie necessari ai miei impegni anche quando qualcuno vorrebbe che fossi sempre disponibile."),
                q("confini", "Chiedo un trattamento corretto quando un accordo, un servizio o un mio diritto non vengono rispettati."),
                q("confini", "Mantengo un limite importante anche se l'altra persona mostra delusione o insiste perché lo cambi."),
                q("confini", "Chiedo con calma e precisione di modificare un comportamento che continua a crearmi difficoltà."),
                q("confronto", "Durante un disaccordo rimango sul problema concreto senza attaccare la persona o svalutarla."),
                q("confronto", "Ascolto il punto di vista altrui senza sentirmi obbligato ad abbandonare il mio."),
                q("confronto", "Quando ricevo una critica, cerco di valutarne la parte utile prima di difendermi o chiudermi."),
                qe("confronto", "Riconosco un mio errore senza svalutare l'intera mia posizione.",
                        "dico “su questo ho sbagliato” senza concludere che tutto ciò che penso non vale."),
                q("confronto", "Esprimo un disaccordo rispettoso anche con una persona autorevole o importante per me."),
                q("confronto", "Affronto una tensione significativa invece di evitarla a lungo o accumulare risentimento."),
                q("iniziativa", "Formulo richieste chiare anche quando esiste la possibilità che l'altra persona risponda di no."),
                q("iniziativa", "Chiedo aiuto, informazioni o chiarimenti quando ne ho bisogno."),
                q("iniziativa", "Prendo l'iniziativa per iniziare una conversazione o presentarmi in un contesto poco familiare."),
                q("iniziativa", "Esprimo apprezzamento o affetto in modo diretto quando lo provo."),
                q("iniziativa", "Accolgo un complimento o un riconoscimento senza sminuirlo o respingerlo automaticamente."),
                qe("iniziativa", "Nelle decisioni condivise propongo soluzioni che tengono conto anche delle mie priorità.",
                        "concordo tempi o attività includendo anche un mio impegno importante.")));

        saveGlobal(id, "LOW", "Le risorse assertive sembrano poco espresse",
                "Nel complesso hai indicato una frequenza contenuta dei comportamenti assertivi nelle quattro aree esplorate. Esprimere opinioni e bisogni, proteggere i confini, affrontare il confronto e prendere iniziativa sembrano quindi richiedere spesso cautela o rinuncia.",
                "Questo profilo può riflettere timore del conflitto, scarsa abitudine, ruoli gerarchici o conseguenze relazionali concrete, non una mancanza di valore o coraggio. Osserva se la difficoltà è simile con tutte le persone oppure aumenta nei contesti in cui dipendi maggiormente dall'altro o ti senti poco sicuro. L'assertività è un insieme di abilità allenabili gradualmente, ma in situazioni minacciose evitare il confronto può essere una scelta protettiva.");
        saveGlobal(id, "MIXED", "Le risorse assertive sembrano espresse in modo variabile",
                "Le tue risposte descrivono comportamenti assertivi presenti in alcune aree e meno accessibili in altre. La possibilità di esprimerti non appare quindi stabile, ma cambia con il tipo di richiesta, confronto o relazione.",
                "Potresti sentirti libero con alcune persone e trattenerti davanti ad autorità, conflitti, rifiuti o legami importanti. Individua nelle schede sotto se cambia soprattutto l'espressione, la protezione dei confini, la gestione delle critiche o l'iniziativa e quali conseguenze temi. Capire dove la tua voce si riduce permette di scegliere esercizi graduali e realistici, senza trasformare l'assertività in un obbligo a parlare sempre.");
        saveGlobal(id, "FOCUSED", "Le risorse assertive sembrano più espresse in una o due aree",
                "Una o due aree risultano particolarmente solide, mentre le altre sembrano richiedere più intenzionalità o allenamento. Il profilo mostra quindi risorse assertive riconoscibili, ma non ancora distribuite con la stessa continuità tra espressione, confini, confronto e iniziativa.",
                "Le competenze già presenti possono diventare un punto di partenza concreto. Osserva che cosa cambia nei contesti in cui riesci a esprimerti: chiarezza dell'obiettivo, rapporto di fiducia, tempo per prepararti o minore timore delle conseguenze. Trasferire gradualmente questi elementi alle aree meno accessibili può essere più utile che cercare di comportarti nello stesso modo in ogni situazione.");
        saveGlobal(id, "BROAD", "Le risorse assertive sembrano frequentemente espresse in più aree",
                "Le tue risposte indicano comportamenti assertivi frequenti in almeno tre aree del questionario. Esprimere opinioni e bisogni, porre limiti, affrontare disaccordi e prendere iniziativa sembrano risorse disponibili in una varietà di situazioni.",
                "Un profilo ampio non significa parlare sempre, non provare disagio o ottenere ciò che chiedi. Essere assertivi comprende anche ascoltare, negoziare e scegliere consapevolmente quando intervenire, adattando forma e intensità allo scopo. Sicurezza, gerarchie e conseguenze concrete restano importanti: il risultato descrive le tue risposte e non costituisce una valutazione clinica o morale del tuo modo di comunicare.");

        saveAreaInsights(id, "espressione",
                "Potresti trattenere spesso opinioni, emozioni o bisogni e adattarti alle preferenze altrui anche quando per te sarebbe importante esprimerti.",
                "Riesci a esprimere ciò che pensi e senti in diversi contesti, ma alcune persone o situazioni possono renderti più difficile parlare in modo diretto.",
                "Le risposte mostrano una buona capacità di rendere visibili opinioni, preferenze, bisogni ed emozioni senza trasformarli in accuse verso gli altri.");
        saveAreaInsights(id, "confini",
                "Dire di no, segnalare un disagio o mantenere un limite sembra spesso difficile, soprattutto quando temi di deludere o creare tensione.",
                "Sai proteggere alcuni limiti, mentre in altre circostanze insistenza, senso di colpa o timore delle reazioni possono portarti a cedere.",
                "Le risposte indicano una capacità frequente di rifiutare richieste, tutelare tempo e diritti e chiedere cambiamenti in modo diretto e rispettoso.");
        saveAreaInsights(id, "confronto",
                "Critiche e disaccordi possono portarti a evitare il confronto, chiuderti, cedere oppure accumulare tensione prima di affrontare il problema.",
                "In molti confronti riesci a restare presente e rispettoso, ma autorità, critiche o temi emotivamente importanti possono rendere più difficile mantenere la tua posizione.",
                "Le risposte mostrano una buona capacità di affrontare disaccordi e feedback restando sul problema, ascoltando l'altro e conservando il diritto alla tua posizione.");
        saveAreaInsights(id, "iniziativa",
                "Prendere l'iniziativa, chiedere aiuto o riconoscimento ed esprimere apprezzamento può risultarti difficile quando non conosci in anticipo la risposta altrui.",
                "Ti attivi con una certa facilità in situazioni familiari, mentre richieste, nuove interazioni o la possibilità di ricevere un rifiuto possono frenarti.",
                "Le risposte indicano una buona disponibilità a iniziare scambi, formulare richieste, chiedere aiuto e dare o ricevere riconoscimenti in modo aperto.");
    }

    private void seedEmotionalIntelligenceInformationTest() {
        String id = "intelligenza-emotiva";
        String version = "1.6";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Intelligenza emotiva",
                "Autovalutazione informativa",
                "Esplora come riconosci, comprendi, utilizzi e regoli le emozioni proprie e altrui nella vita quotidiana.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato. Non misura un quoziente o un'abilità oggettiva: descrive come valuti alcuni tuoi comportamenti abituali legati alle emozioni. Cultura, esperienze, neurodiversità e contesto possono influenzare le risposte.",
                version, false,
                "Frequenza complessiva delle competenze emotive esplorate",
                "Frequenza delle competenze emotive",
                true, 7).withSeo(
                "Test intelligenza emotiva online | Spazio Test",
                "Questionario su consapevolezza, comprensione e regolazione delle emozioni proprie e altrui. 24 domande, circa 6 minuti; non misura un quoziente emotivo.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e a situazioni diverse, con quale frequenza lo hai fatto?"));

        saveReference(id, "The Ability Model of Emotional Intelligence: Principles and Updates",
                "https://doi.org/10.1177/1754073916639667", 1);
        saveReference(id, "Emotional Intelligence: New Ability or Eclectic Traits?",
                "https://doi.org/10.1037/0003-066X.63.6.503", 2);

        saveArea(id, "percezione", "Percezione e consapevolezza emotiva", 1);
        saveArea(id, "facilitazione", "Uso delle emozioni nel pensiero e nelle decisioni", 2);
        saveArea(id, "comprensione", "Comprensione di cause, sfumature e cambiamenti", 3);
        saveArea(id, "regolazione", "Regolazione ed espressione nelle relazioni", 4);

        saveQuestions(id, List.of(
                qe("percezione", "Mi accorgo dei segnali del corpo che accompagnano un'emozione prima che diventi molto intensa.",
                        "noto cambiamenti nel respiro, tensione alla mandibola o pressione al petto."),
                q("percezione", "Riesco a dare un nome abbastanza preciso a ciò che provo invece di fermarmi a un generico stare bene o stare male."),
                q("percezione", "Riconosco quando un'emozione sta aumentando, diminuendo o lasciando spazio a un'altra."),
                q("percezione", "Noto i segnali emotivi non verbali di una persona senza considerare infallibile la mia impressione."),
                q("percezione", "Mi accorgo quando il mio stato emotivo sta influenzando il mio comportamento."),
                q("percezione", "Quando non sono sicuro di ciò che prova qualcuno, verifico la mia interpretazione con domande rispettose."),
                q("facilitazione", "Considero ciò che provo come un'informazione utile quando devo prendere una decisione importante."),
                q("facilitazione", "Uso interesse, entusiasmo o disagio per capire meglio che cosa conta per me in una situazione."),
                q("facilitazione", "Quando un'emozione intensa riduce la mia lucidità, rimando se possibile le decisioni impulsive finché riesco a valutarle meglio."),
                qe("facilitazione", "Adatto il modo di affrontare un compito al mio stato emotivo.",
                        "se sono agitato, inizio da un passaggio semplice; se sono concentrato, affronto quello più complesso."),
                qe("facilitazione", "Se sono bloccato in un unico punto di vista, cerco una prospettiva emotiva diversa per vedere nuove possibilità.",
                        "mi chiedo come leggerei la situazione se fossi meno spaventato o più fiducioso."),
                q("facilitazione", "Distinguo l'impulso emotivo del momento dagli obiettivi e dai valori che voglio seguire nel lungo periodo."),
                q("comprensione", "Collego ciò che provo a eventi, bisogni, aspettative o interpretazioni che possono averlo attivato."),
                q("comprensione", "Riesco a riconoscere emozioni diverse o contrastanti presenti nello stesso momento."),
                q("comprensione", "Comprendo come un'emozione possa trasformarsi, per esempio da irritazione a delusione o da timore a sollievo."),
                q("comprensione", "Prima di una situazione importante considero come potrei reagire emotivamente."),
                q("comprensione", "Riesco a capire perché lo stesso evento può provocare emozioni diverse in persone diverse."),
                q("comprensione", "Rivedo la mia lettura di una reazione emotiva quando emergono informazioni nuove sul contesto."),
                qe("regolazione", "Riesco a restare in contatto con un'emozione intensa senza dover agire subito o fingere che non esista.",
                        "riconosco la rabbia senza attaccare qualcuno e senza fare finta che non ci sia."),
                q("regolazione", "Scelgo strategie diverse per gestire le emozioni in base alla situazione, invece di usare sempre la stessa risposta."),
                q("regolazione", "Esprimo ciò che provo in modo comprensibile e rispettoso."),
                q("regolazione", "Dopo una reazione emotiva forte riesco a recuperare e riflettere su ciò che è accaduto."),
                q("regolazione", "Quando qualcuno condivide un'emozione, ascolto senza minimizzarla."),
                q("regolazione", "Se il modo in cui sto gestendo un'emozione non aiuta, provo a cambiare strategia o a cercare sostegno.")));

        saveGlobal(id, "LOW", "Le competenze emotive percepite sembrano poco espresse",
                "Nel complesso hai indicato una frequenza contenuta delle competenze emotive percepite nelle quattro aree. Riconoscere, utilizzare, comprendere e regolare le informazioni emotive sembrano quindi processi non sempre accessibili con continuità nella vita quotidiana.",
                "Questo profilo può riflettere difficoltà nel notare i segnali, dare loro un significato o scegliere una risposta quando l'intensità aumenta. Cultura, neurodiversità, stress, sicurezza relazionale e familiarità con il linguaggio emotivo possono influenzare l'autovalutazione. Osserva dove il processo si interrompe nelle schede sotto: queste competenze possono essere sviluppate, ma il risultato riflette la tua percezione e non misura intelligenza, capacità oggettiva o valore personale.");
        saveGlobal(id, "MIXED", "Le competenze emotive percepite sembrano espresse in modo variabile",
                "Le tue risposte descrivono competenze emotive accessibili in alcune aree e meno continue in altre. Potresti quindi riconoscere bene alcuni segnali, ma incontrare più difficoltà nell'usarli, comprenderli o regolarli in particolari situazioni.",
                "Intensità emotiva, pressione, tipo di relazione e tempo disponibile possono modificare il passaggio da una fase all'altra. Le schede sotto aiutano a distinguere se la variabilità riguarda percezione, uso nel pensiero, comprensione o regolazione, evitando di ridurre tutto a un unico punteggio. Il profilo descrive abitudini percepite, non una prova di abilità, e può cambiare con contesto, esperienza e strategie apprese.");
        saveGlobal(id, "FOCUSED", "Le competenze emotive percepite sembrano più espresse in una o due aree",
                "Una o due aree emergono con maggiore continuità, mentre le altre sembrano dipendere maggiormente dal contesto o richiedere allenamento. Il profilo mostra quindi risorse emotive specifiche, senza suggerire lo stesso livello di accessibilità in ogni fase del processo.",
                "Le competenze già presenti possono sostenere quelle meno accessibili: riconoscere un'emozione può aiutare a comprenderla, oppure una buona regolazione può creare spazio per osservarne meglio le cause. Individua nelle schede sotto quale passaggio funziona già e quali condizioni lo rendono possibile. Il risultato resta un'autopercezione informativa e non consente di dedurre una capacità oggettiva generale.");
        saveGlobal(id, "BROAD", "Le competenze emotive percepite sembrano frequentemente espresse in più aree",
                "Le tue risposte indicano competenze emotive percepite con frequenza in almeno tre aree del questionario. Riconoscimento, uso, comprensione e regolazione sembrano quindi risorse abbastanza diffuse, anziché dipendere da un unico passaggio del processo emotivo.",
                "Questo non significa comprendere sempre gli altri, evitare emozioni intense o scegliere in ogni occasione la risposta più utile. Suggerisce piuttosto che disponi di più modi per osservare, interpretare e utilizzare le emozioni senza esserne guidato automaticamente. Contesto, motivazione e qualità delle relazioni continuano a influire sulle azioni; il risultato resta informativo e non è una misura oggettiva di abilità.");

        saveAreaInsights(id, "percezione",
                "Può esserti difficile accorgerti tempestivamente dei segnali emotivi, distinguerli con precisione o verificare ciò che percepisci nelle altre persone.",
                "Riconosci diversi segnali emotivi, ma intensità, fretta o ambiguità possono rendere meno chiaro ciò che provi o ciò che osservi negli altri.",
                "Le risposte indicano una buona attenzione ai segnali corporei, alle variazioni del tuo stato e agli indizi emotivi degli altri, mantenendo spazio per verificare le interpretazioni.");
        saveAreaInsights(id, "facilitazione",
                "Le emozioni possono sembrarti soprattutto qualcosa da seguire o da mettere da parte, rendendo difficile usarle come informazioni nel pensiero e nelle decisioni.",
                "In alcune situazioni utilizzi ciò che provi per orientarti, mentre emozioni intense o pressioni possono avvicinare impulso immediato e decisione.",
                "Le risposte mostrano una buona capacità di integrare le informazioni emotive con ragionamento, priorità e obiettivi senza lasciare che decidano automaticamente al tuo posto.");
        saveAreaInsights(id, "comprensione",
                "Individuare cause, sfumature, emozioni miste o possibili evoluzioni di ciò che provi può risultarti spesso complesso.",
                "Comprendi diverse dinamiche emotive, ma reazioni contrastanti, cambiamenti rapidi o prospettive molto diverse dalla tua possono creare incertezza.",
                "Le risposte indicano una buona capacità di collegare emozioni e contesto, riconoscere stati misti e aggiornare la tua lettura quando emergono nuove informazioni.");
        saveAreaInsights(id, "regolazione",
                "Quando un'emozione diventa intensa potresti agire subito, evitarla o affidarti a una risposta abituale anche quando non è adatta alla situazione.",
                "Disponi di alcune strategie per esprimere e gestire le emozioni, ma sotto pressione può diventare più difficile scegliere con flessibilità o chiedere sostegno.",
                "Le risposte mostrano una buona capacità di accogliere le emozioni, esprimerle con rispetto e modificare strategia quando la prima risposta non aiuta te o la relazione.");
    }

    private void seedPerfectionismInformationTest() {
        String id = "perfezionismo";
        String version = "1.6";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Perfezionismo",
                "Autovalutazione informativa",
                "Esplora standard personali, paura degli errori, pressione del giudizio, dubbi e bisogno di controllo.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato. Obiettivi ambiziosi e cura dei dettagli non sono di per sé problematici: qui si osserva quanto gli standard diventino rigidi o limitanti. Rispondi pensando alla frequenza reale nei diversi ambiti, non soltanto nel lavoro o nello studio.",
                version, false,
                "Frequenza complessiva delle dinamiche perfezionistiche",
                "Frequenza delle dinamiche perfezionistiche",
                true, 8).withSeo(
                "Test perfezionismo online | Spazio Test",
                "Questionario su standard personali, paura degli errori, giudizio, dubbi e controllo. 24 domande, circa 6 minuti, senza registrazione; non diagnostico.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e ai diversi ambiti della tua vita, con quale frequenza ti è capitato?"));

        saveReference(id, "The dimensions of perfectionism",
                "https://doi.org/10.1007/BF01172967", 1);
        saveReference(id, "Perfectionism in the self and social contexts",
                "https://pubmed.ncbi.nlm.nih.gov/2027080/", 2);

        saveArea(id, "standard", "Standard elevati e valore legato ai risultati", 1);
        saveArea(id, "errori", "Paura degli errori, dubbi e autocritica", 2);
        saveArea(id, "giudizio", "Aspettative percepite e giudizio degli altri", 3);
        saveArea(id, "controllo", "Controllo, rigidità e difficoltà a concludere", 4);

        saveQuestions(id, List.of(
                q("standard", "Mi impongo obiettivi molto difficili anche quando un risultato meno ambizioso sarebbe adeguato alla situazione."),
                qe("standard", "Quando raggiungo un buon risultato, lo considero presto il nuovo minimo invece di riconoscerlo come un successo.",
                        "dopo un buon voto o feedback penso subito che la prossima volta dovrò fare almeno altrettanto."),
                q("standard", "Faccio fatica a sentirmi soddisfatto se il risultato presenta anche una piccola imperfezione."),
                qe("standard", "Valuto il mio valore personale soprattutto in base a produttività, risultati o prestazioni.",
                        "una giornata poco produttiva mi fa sentire meno valido come persona."),
                q("standard", "Alzo continuamente gli standard perché ciò che ho raggiunto non mi sembra mai abbastanza."),
                q("standard", "Rinuncio a riposo o tempo personale perché penso che potrei ancora migliorare ciò che sto facendo."),
                q("errori", "Un singolo errore mi porta a considerare fallimentare l'intero lavoro o la mia prestazione."),
                q("errori", "Ripenso a lungo ai miei errori anche dopo averli corretti o quando non posso più intervenire."),
                q("errori", "Dubito della qualità di ciò che ho fatto anche dopo averlo controllato più volte."),
                q("errori", "Rimando la consegna o la condivisione di un lavoro perché non mi sento mai abbastanza sicuro del risultato."),
                q("errori", "Mi critico per un errore con una durezza che non userei verso un'altra persona nella stessa situazione."),
                q("errori", "Evito attività nuove quando temo di non riuscire a farle bene fin dall'inizio."),
                q("giudizio", "Sento che le persone importanti per me si aspettano risultati molto elevati in quasi tutto ciò che faccio."),
                q("giudizio", "Temo che l'opinione che gli altri hanno di me peggiori se commetto un errore."),
                q("giudizio", "Nascondo i miei errori per non apparire meno competente agli occhi degli altri."),
                q("giudizio", "Confronto i miei risultati con le prestazioni migliori degli altri e finisco per sentirmi inadeguato."),
                q("giudizio", "Interpreto un feedback correttivo come la prova che non sono stato all'altezza delle aspettative."),
                q("giudizio", "Sento di dover apparire sempre competente anche quando sono in difficoltà."),
                qe("controllo", "Dedico a dettagli secondari molto più tempo di quanto il loro impatto sul risultato richiederebbe.",
                        "continuo a sistemare formato o ordine quando il contenuto è già adeguato."),
                q("controllo", "Rifaccio o ritocco attività già adeguate perché mi è difficile accettarle come concluse."),
                q("controllo", "Fatico a delegare perché temo che il compito non venga svolto esattamente come ritengo necessario."),
                q("controllo", "Un cambiamento imprevisto nel piano mi provoca una frustrazione intensa perché compromette il modo ideale di procedere."),
                q("controllo", "Rimando l'inizio di un'attività finché non ho trovato il metodo, il momento o le condizioni che considero perfetti."),
                q("controllo", "Mi è difficile prendere una decisione quando restano alternative da valutare.")));

        saveGlobal(id, "LOW", "Le dinamiche perfezionistiche sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza le pressioni perfezionistiche nelle quattro aree esplorate. Standard, timore degli errori, aspettative percepite e bisogno di controllo non formano, nelle tue risposte, un insieme rigido e diffuso.",
                "Puoi avere obiettivi elevati e attenzione alla qualità mantenendo la possibilità di adattare tempi, metodo e livello di precisione. Questo profilo non esclude momenti di forte esigenza né un ambito molto specifico in cui il costo aumenta. Osserva se riesci generalmente a concludere, delegare e separare la prestazione dal valore personale: il risultato descrive tendenze attuali e non rappresenta una valutazione clinica.");
        saveGlobal(id, "MIXED", "Le dinamiche perfezionistiche sembrano presenti in modo variabile",
                "Le tue risposte descrivono pressioni perfezionistiche presenti in alcune aree e contenute in altre. La rigidità sembra quindi dipendere dal tipo di compito, dalla visibilità del risultato o dal significato personale attribuito alla prestazione.",
                "Potresti mantenere flessibilità in molte situazioni ma aumentare controlli, dubbi o autocritica quando temi il giudizio o consideri l'esito particolarmente importante. Le schede sotto aiutano a distinguere quale dimensione cambia e se il costo riguarda tempo, energia, rinvio o relazioni. Osservare quando lo standard smette di essere funzionale è più utile che definirti semplicemente perfezionista.");
        saveGlobal(id, "FOCUSED", "Le dinamiche perfezionistiche sembrano più presenti in una o due aree",
                "Una o due aree emergono con particolare frequenza, mentre negli altri aspetti sembra esserci maggiore flessibilità. La presenza complessiva è quindi sostenuta soprattutto da un meccanismo specifico e non da perfezionismo uniforme in ogni ambito.",
                "Le analisi per area possono mostrare se la pressione nasce soprattutto da standard e valore personale, paura degli errori, aspettative altrui oppure ordine e controllo. Osserva quali situazioni attivano il meccanismo, che beneficio immediato offre e quale costo produce nel concludere o partecipare. Distinguerne la funzione aiuta a capire quando la ricerca della qualità resta utile e quando diventa una regola difficile da adattare.");
        saveGlobal(id, "BROAD", "Le dinamiche perfezionistiche sembrano frequentemente presenti in più aree",
                "Le risposte indicano pressioni perfezionistiche frequenti in almeno tre aree del questionario. Standard, errori, giudizio percepito e controllo sembrano intrecciarsi, rendendo più difficile riconoscere un risultato come sufficiente e separare prestazione e valore personale.",
                "Un profilo ampio può sostenere cicli di preparazione e controllo eccessivi, rinvio, autocritica e ulteriore innalzamento degli standard. È utile considerare in quali ambiti il costo è maggiore e se il meccanismo limita riposo, relazioni, apprendimento o conclusione dei compiti. Se questa pressione causa sofferenza, blocchi, procrastinazione, esaurimento o rinunce importanti, confrontarti con uno psicologo o psicoterapeuta può aiutarti; il risultato resta informativo e non diagnostico.");

        saveAreaInsights(id, "standard",
                "I tuoi obiettivi sembrano generalmente adattabili alla situazione e il valore che riconosci a te stesso non dipende interamente dai risultati.",
                "In alcuni ambiti gli standard possono diventare molto esigenti e rendere più difficile riconoscere successi, riposo o risultati sufficientemente buoni.",
                "Le risposte mostrano standard frequentemente molto elevati e un forte legame tra prestazione e valore personale, con poco spazio per soddisfazione e recupero.");
        saveAreaInsights(id, "errori",
                "Errori e dubbi sembrano generalmente restare informazioni circoscritte, senza trasformarsi in giudizi globali o controlli prolungati.",
                "Alcuni errori o compiti importanti possono attivare autocritica, ripensamenti e bisogno di verificare, soprattutto quando l'esito è incerto.",
                "Le risposte indicano una paura frequente degli errori, accompagnata da dubbi persistenti, autocritica severa o evitamento delle situazioni in cui non puoi garantire un risultato elevato.");
        saveAreaInsights(id, "giudizio",
                "Le aspettative e i feedback degli altri sembrano influenzarti senza definire stabilmente competenza, accettazione o valore personale.",
                "In alcune relazioni o situazioni visibili potresti sentire una pressione maggiore a dimostrarti competente e a nascondere limiti o incertezze.",
                "Le risposte mostrano una forte pressione percepita dal giudizio altrui, con il timore che errori e difficoltà riducano rispetto, approvazione o affetto.");
        saveAreaInsights(id, "controllo",
                "Riesci generalmente a calibrare tempo e precisione, delegare e concludere quando il risultato è adeguato allo scopo.",
                "Dettagli, alternative o cambiamenti possono rallentarti in alcuni compiti, soprattutto quando non è chiaro quale livello di qualità sia sufficiente.",
                "Le risposte indicano un bisogno frequente di controllo e completezza che può portare a ritocchi, indecisione, difficoltà a delegare o rinvio dell'inizio e della conclusione.");
    }

    private void seedSocialAnxietyInformationTest() {
        String id = "ansia-sociale";
        String version = "1.6";
        String title = "Disturbo d'ansia sociale: test informativo";
        String seoTitle = "Test sul disturbo d'ansia sociale | Spazio Test";
        if (syncPresentationIfSeeded(id, version, title, seoTitle)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                title,
                "Autovalutazione informativa",
                "Esplora paura del giudizio, tensione nelle interazioni, autocontrollo, situazioni sotto osservazione ed evitamento sociale.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato. Rispondi pensando agli ultimi mesi e a contesti diversi; timidezza o disagio occasionale non indicano da soli un disturbo. Se ansia o evitamento limitano attività importanti, puoi parlarne con un professionista qualificato.",
                version, false,
                "Frequenza complessiva delle esperienze di ansia sociale",
                "Frequenza delle esperienze",
                true, 9).withSeo(
                seoTitle,
                "Questionario informativo su paura del giudizio, tensione, autocontrollo ed evitamento sociale. 24 domande, circa 6 minuti, senza registrazione; non diagnostico.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e ai diversi contesti sociali, con quale frequenza ti è capitato?"));

        saveReference(id, "Social Anxiety Disorder: More Than Just Shyness — NIMH",
                "https://www.nimh.nih.gov/health/publications/social-anxiety-disorder-more-than-just-shyness", 1);
        saveReference(id, "Social anxiety disorder: assessment and diagnosis for adults — NICE CG159",
                "https://www.nice.org.uk/guidance/cg159/ifp/chapter/assessment-and-diagnosis-for-adults", 2);

        saveArea(id, "valutazione", "Paura del giudizio e dell'imbarazzo", 1);
        saveArea(id, "interazione", "Conversazioni e interazioni sociali", 2);
        saveArea(id, "prestazione", "Prestazione e situazioni sotto osservazione", 3);
        saveArea(id, "evitamento", "Anticipazione, evitamento e ripensamento", 4);

        saveQuestions(id, List.of(
                q("valutazione", "Prima di parlare con altre persone temo di dire qualcosa di imbarazzante."),
                q("valutazione", "Interpreto silenzi, espressioni neutre o risposte brevi come segnali che gli altri mi stanno giudicando negativamente."),
                q("valutazione", "Temo che rossore, tremore, sudorazione, voce incerta o altri segnali d'ansia siano visibili e mi facciano apparire male."),
                q("valutazione", "La possibilità di essere giudicato negativamente mi provoca una forte preoccupazione nelle situazioni sociali."),
                qe("valutazione", "Sento di dover controllare attentamente ciò che dico e faccio per evitare di dare un'impressione negativa.",
                        "mentre parlo controllo mentalmente parole, postura o tono di voce."),
                q("valutazione", "Un piccolo errore sociale mi sembra capace di compromettere a lungo l'opinione che gli altri hanno di me."),
                q("interazione", "Parlare con persone che conosco poco mi provoca una tensione difficile da ignorare."),
                q("interazione", "Mi è difficile iniziare una conversazione, presentarmi o trovare qualcosa da dire con persone nuove."),
                q("interazione", "Quando l'attenzione si sposta su di me durante una conversazione, la mente può diventare vuota o confusa."),
                qe("interazione", "Fare una richiesta in presenza di altre persone mi crea forte disagio.",
                        "chiedere un'informazione o segnalare un problema mentre altre persone ascoltano."),
                q("interazione", "Nei gruppi controllo così tanto come sto apparendo da faticare a seguire e partecipare spontaneamente alla conversazione."),
                q("interazione", "Conoscere nuove persone mi mette in forte soggezione."),
                q("prestazione", "Parlare, presentare un lavoro o esibirmi davanti a un gruppo mi provoca molta ansia."),
                q("prestazione", "Rispondere a una domanda o intervenire durante una riunione, una lezione o un incontro mi fa sentire fortemente esposto."),
                q("prestazione", "Essere osservato mentre scrivo, mangio, lavoro o svolgo un'attività rende più difficile comportarmi con naturalezza."),
                q("prestazione", "Essere presentato, ricevere un riconoscimento o diventare il centro dell'attenzione mi provoca un disagio intenso."),
                q("prestazione", "Colloqui, esami orali o valutazioni faccia a faccia mi preoccupano soprattutto per come potrei apparire agli altri."),
                q("prestazione", "Nelle situazioni di prestazione l'ansia interferisce con la voce, la memoria, la concentrazione o i movimenti."),
                q("evitamento", "Inizio a preoccuparmi per un evento sociale molto prima che accada, immaginando ciò che potrebbe andare storto."),
                q("evitamento", "Rifiuto inviti, opportunità o attività perché temo il disagio o il giudizio che potrei provare."),
                q("evitamento", "Durante le situazioni sociali uso accorgimenti per non farmi notare, come parlare poco, restare al telefono o preparare mentalmente ogni frase."),
                q("evitamento", "Cerco di lasciare presto una situazione sociale a causa dell'ansia."),
                q("evitamento", "Dopo un'interazione ripenso a lungo a ciò che ho detto o fatto, concentrandomi soprattutto sui possibili errori."),
                q("evitamento", "L'ansia sociale condiziona scelte importanti relative a relazioni, studio, lavoro o attività che vorrei svolgere.")));

        saveGlobal(id, "LOW", "Le esperienze di ansia sociale sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza le esperienze di ansia sociale nelle quattro aree esplorate. Paura del giudizio, tensione nelle interazioni, difficoltà di prestazione ed evitamento non formano, nelle tue risposte, un insieme ampio e ricorrente.",
                "Questo non significa sentirti sempre disinvolto: timidezza, tensione e desiderio di fare una buona impressione sono esperienze comuni. Il profilo suggerisce però che giudizio ed esposizione tendono a non limitare stabilmente le tue scelte nei contesti considerati. Situazioni molto specifiche, recenti o non incluse negli item possono comunque avere un peso e vanno valutate per il disagio e l'interferenza che producono.");
        saveGlobal(id, "MIXED", "Le esperienze di ansia sociale sembrano presenti in modo variabile",
                "Le tue risposte descrivono ansia sociale presente in alcune aree e contenuta in altre. La libertà di partecipare sembra quindi cambiare con persone, familiarità, tipo di prestazione e livello di esposizione al giudizio.",
                "Potresti sentirti relativamente a tuo agio in contesti familiari ma provare maggiore tensione quando sei osservato, devi prendere iniziativa o temi una valutazione. Esclusione, discriminazione, differenze linguistiche o ambienti realmente ostili possono inoltre rendere alcuni timori comprensibili e contestuali. Le schede sotto aiutano a riconoscere dove aumentano anticipazione, protezioni ed evitamento, senza trasformare la variabilità in una diagnosi generale.");
        saveGlobal(id, "FOCUSED", "Le esperienze di ansia sociale sembrano più presenti in una o due aree",
                "Una o due aree risultano particolarmente frequenti, mentre negli altri aspetti sembra esserci maggiore libertà. La presenza complessiva dipende quindi soprattutto da un tipo di situazione sociale o da una fase specifica del ciclo dell'ansia.",
                "Le analisi per area possono chiarire se il nucleo riguarda giudizio e imbarazzo, conversazioni, prestazione sotto osservazione oppure anticipazione ed evitamento. Osserva previsioni, segnali fisici, comportamenti protettivi e ripensamento successivo, verificando quali elementi mantengono la difficoltà. Il risultato non stabilisce una diagnosi, ma può aiutarti a descrivere con maggiore precisione ciò che accade e il suo impatto.");
        saveGlobal(id, "BROAD", "Le esperienze di ansia sociale sembrano frequentemente presenti in più aree",
                "Le risposte indicano paura, tensione o evitamento frequenti in almeno tre aree del questionario. Il profilo coinvolge più tipi di interazione e valutazione, con possibili effetti sia prima e durante le situazioni sia nel ripensamento successivo.",
                "Un andamento ampio rende utile osservare quanto la paura modifica partecipazione, opportunità, relazioni, studio o lavoro e quali comportamenti protettivi sembrano indispensabili. Esperienze di esclusione, altre forme d'ansia, depressione e differenze comunicative possono contribuire e richiedono una lettura contestuale. Se la difficoltà causa sofferenza o limitazioni importanti, una valutazione professionale può chiarire il quadro. L'ansia sociale è trattabile, ma questo questionario resta informativo e non diagnostico.");

        saveAreaInsights(id, "valutazione",
                "Il possibile giudizio degli altri sembra generare una preoccupazione contenuta e gli errori sociali tendono a restare episodi circoscritti.",
                "In alcune situazioni potresti controllare molto l'impressione che dai o interpretare segnali ambigui come possibili valutazioni negative.",
                "Le risposte mostrano una paura frequente di essere giudicato, rifiutato o notato per i segnali d'ansia, con forte attenzione a come potresti apparire.");
        saveAreaInsights(id, "interazione",
                "Conversazioni, richieste e nuove conoscenze sembrano generalmente affrontabili senza un'eccessiva sorveglianza di te stesso.",
                "Alcune interazioni, soprattutto con persone nuove, gruppi o interlocutori importanti, possono aumentare tensione e autocontrollo.",
                "Le risposte indicano una forte tensione nelle interazioni, con difficoltà a iniziare, partecipare o esprimerti quando l'attenzione può concentrarsi su di te.");
        saveAreaInsights(id, "prestazione",
                "Situazioni di esposizione o valutazione possono attivare normale tensione senza interferire frequentemente con la tua prestazione.",
                "Parlare in pubblico, essere osservato o affrontare valutazioni può provocarti ansia significativa in alcuni contesti specifici.",
                "Le risposte mostrano un'ansia frequente quando devi esibirti, intervenire o svolgere attività sotto osservazione, con possibile interferenza sulla prestazione.");
        saveAreaInsights(id, "evitamento",
                "Preoccupazione anticipata, strategie per nasconderti e ripensamenti successivi sembrano avere un ruolo contenuto nelle tue scelte sociali.",
                "Puoi anticipare o rielaborare alcune situazioni e talvolta ridurre la partecipazione per gestire il disagio, soprattutto quando l'evento è importante.",
                "Le risposte indicano un ciclo frequente di preoccupazione anticipata, evitamento o comportamenti protettivi e ripensamento negativo dopo gli incontri, con possibile impatto sulle opportunità.");
    }

    private void seedPerceivedNarcissisticRelationshipDynamicsTest() {
        String id = "dinamiche-narcisistiche-partner";
        String version = "1.6";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Dinamiche narcisistiche percepite nella relazione di coppia",
                "Riflessione sulla relazione",
                "Osserva la tua percezione di reciprocità, gestione del confronto, confini e impatto emotivo nella relazione, senza diagnosticare il partner.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e descrive la tua percezione: non può diagnosticare né etichettare il partner. Rispondi pensando a episodi concreti e ricorrenti degli ultimi mesi, non a un singolo litigio. Controllo, umiliazioni, minacce o violenza richiedono attenzione indipendentemente da diagnosi: nelle emergenze chiama il 112; il 1522 aiuta gratuitamente le donne vittime di violenza e stalking.",
                version, false,
                "Frequenza complessiva delle dinamiche osservate",
                "Frequenza delle dinamiche osservate",
                true, 10).withSeo(
                "Test partner narcisista: dinamiche di coppia | Spazio Test",
                "Questionario sulle dinamiche percepite nel partner: reciprocità, confronto, confini e impatto emotivo. 24 domande; non etichetta né diagnostica la persona.")
                .withResponseInstruction("Pensando a episodi concreti degli ultimi tre mesi, con quale frequenza è accaduto?"));

        saveReference(id, "Narcissistic Personality Disorder — Merck Manual Professional Edition",
                "https://www.merckmanuals.com/professional/psychiatric-disorders/personality-disorders/narcissistic-personality-disorder-npd", 1);
        saveReference(id, "Narcissism and Intimate Partner Violence: systematic review and meta-analysis — Oliver e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/37702183/", 2);

        saveArea(id, "reciprocita", "Reciprocità, empatia e spazio emotivo", 1);
        saveArea(id, "centralita", "Centralità, ammirazione e aspettative", 2);
        saveArea(id, "confronto", "Confronto, critica e responsabilità", 3);
        saveArea(id, "confini", "Confini, controllo e impatto sulla relazione", 4);

        saveQuestions(id, List.of(
                q("reciprocita", "Quando racconto un problema, il mio partner riporta presto la conversazione su di sé o sui propri bisogni."),
                q("reciprocita", "Il mio partner svaluta ciò che provo quando le mie emozioni sono scomode per lui o lei."),
                qe("reciprocita", "Il mio partner fatica a riconoscere l'effetto che le sue parole o azioni hanno su di me.",
                        "descrivo di essermi sentito ferito e la conversazione si sposta subito sulle sue intenzioni."),
                q("reciprocita", "Il sostegno del mio partner diminuisce quando ciò di cui ho bisogno entra in conflitto con i suoi programmi o desideri."),
                q("reciprocita", "Nella relazione, i bisogni e gli interessi del mio partner ricevono più spazio dei miei."),
                q("reciprocita", "Mi sento ascoltato soprattutto quando ciò che dico conferma il punto di vista o l'immagine che il mio partner ha di sé."),
                q("centralita", "Il mio partner cerca frequentemente complimenti, rassicurazioni o conferme del proprio valore."),
                q("centralita", "Il mio partner si irrita o si chiude quando l'attenzione, il riconoscimento o il successo vanno a qualcun altro."),
                q("centralita", "Il mio partner presenta spesso capacità, risultati o importanza personale in modo esagerato o competitivo."),
                q("centralita", "Il mio partner si aspetta eccezioni, precedenze o trattamenti speciali che non riconosce agli altri."),
                q("centralita", "Le decisioni di coppia finiscono frequentemente per ruotare intorno alle priorità e all'immagine del mio partner."),
                q("centralita", "Quando ottengo un successo, il mio partner tende a ridimensionarlo, competere o spostare il merito e l'attenzione su di sé."),
                q("confronto", "Il mio partner interpreta osservazioni o richieste ordinarie come attacchi, mancanze di rispetto o umiliazioni."),
                q("confronto", "Di fronte a una critica, il mio partner interrompe a lungo il dialogo."),
                q("confronto", "Durante i conflitti, il mio partner attribuisce a me o ad altri quasi tutta la responsabilità di ciò che è accaduto."),
                qe("confronto", "Il mio partner fatica a scusarsi in modo concreto e a modificare il comportamento che mi ha ferito.",
                        "dice che gli dispiace, ma ripete lo stesso comportamento senza affrontarne l'effetto."),
                q("confronto", "Quando non sono d'accordo, il mio partner svaluta la mia competenza, sensibilità o credibilità invece di discutere il problema."),
                q("confronto", "Dopo un conflitto, mi viene richiesto di rassicurare o riavvicinare il mio partner prima che ci sia spazio per il mio punto di vista."),
                q("confini", "Il mio partner fa pressione perché io modifichi amicizie, attività, abitudini o scelte personali secondo le sue preferenze."),
                qe("confini", "Il mio partner usa il senso di colpa per influenzare le mie decisioni.",
                        "davanti a una mia scelta autonoma insinua che non tengo abbastanza alla relazione."),
                q("confini", "Il mio partner passa dal valorizzarmi molto allo svalutarmi quando non soddisfo le sue aspettative."),
                q("confini", "Il mio partner oltrepassa limiti che ho espresso chiaramente, per esempio riguardo privacy, tempo, denaro, corpo o relazioni sociali."),
                q("confini", "Controllo attentamente ciò che dico o faccio per evitare reazioni sproporzionate del mio partner."),
                q("confini", "Questa relazione mi lascia frequentemente meno libero di riconoscere e proteggere i miei bisogni.")));

        saveGlobal(id, "LOW", "Le dinamiche narcisistiche percepite sembrano poco presenti nella relazione",
                "Nel complesso hai riconosciuto con poca frequenza le dinamiche esplorate nelle quattro aree. Scarsa reciprocità, bisogno di centralità, difficoltà nel confronto e pressioni sui confini non formano, nel tuo resoconto, un modello ampio e ricorrente.",
                "Ogni relazione attraversa momenti di difesa, egoismo o scarsa sintonia e un singolo episodio non definisce il partner. Il profilo suggerisce che i comportamenti considerati non si combinano abitualmente in più aree, ma non esclude problemi diversi o episodi specifici importanti. Il risultato descrive la tua percezione, non valuta direttamente l'altra persona e non riduce l'importanza di controllo, minacce o violenza, che richiedono attenzione indipendentemente dal punteggio.");
        saveGlobal(id, "MIXED", "Le dinamiche narcisistiche percepite sembrano presenti in modo variabile nella relazione",
                "Le risposte descrivono dinamiche presenti in alcune aree e meno riconoscibili in altre. Il funzionamento della relazione sembra quindi cambiare con il tema del confronto, la fase del rapporto o il modo in cui vengono espressi bisogni e limiti.",
                "Può essere utile annotare episodi concreti, frequenza, reazione a un confine e ciò che accade dopo il conflitto. Osserva se esistono ascolto, riparazione e cambiamenti verificabili oppure se alcuni schemi tornano senza coinvolgere ogni aspetto della relazione. La variabilità non permette di attribuire un disturbo di personalità al partner e non stabilisce da sola se la relazione sia sicura.");
        saveGlobal(id, "FOCUSED", "Le dinamiche narcisistiche percepite sembrano più presenti in una o due aree della relazione",
                "Una o due aree mostrano dinamiche frequenti, mentre negli altri aspetti la relazione sembra avere un funzionamento diverso. La presenza complessiva è quindi sostenuta soprattutto da uno specifico modello di reciprocità, centralità, conflitto o controllo.",
                "Concentrarti su comportamenti osservabili, conseguenze e possibilità di cambiamento può aiutarti più di un'etichetta sul partner. Le schede sotto chiariscono dove si concentra il problema e se incide su autostima, libertà di scelta o possibilità di esprimere un limite. Se la dinamica causa sofferenza, confusione o limita la tua autonomia, un confronto individuale con uno psicologo o psicoterapeuta può offrire uno spazio protetto di valutazione.");
        saveGlobal(id, "BROAD", "Le dinamiche narcisistiche percepite sembrano frequentemente presenti in più aree della relazione",
                "Le risposte indicano squilibri frequenti in almeno tre aree tra reciprocità, centralità, confronto e rispetto dei confini. Il resoconto descrive quindi un modello relazionale esteso, con possibile impatto su benessere, libertà di espressione e autonomia.",
                "Questo profilo non dimostra che il partner abbia un disturbo narcisistico di personalità e non spiega le cause dei suoi comportamenti. Indica però che più dinamiche meritano attenzione per il loro effetto concreto su di te, indipendentemente da qualsiasi diagnosi. Cerca sostegno professionale e valuta la tua sicurezza senza attendere un'etichetta: in caso di pericolo immediato chiama il 112; per donne vittime di violenza o stalking è disponibile gratuitamente il 1522, anche via chat.");

        saveAreaInsights(id, "reciprocita",
                "Le tue emozioni e necessità sembrano trovare generalmente ascolto, considerazione e uno spazio paragonabile a quello del partner.",
                "In alcune circostanze la reciprocità può ridursi e potresti sentirti ascoltato soprattutto quando i tuoi bisogni non entrano in conflitto con quelli del partner.",
                "Le risposte descrivono uno squilibrio frequente nello spazio emotivo, con i bisogni del partner spesso centrali e una limitata considerazione dell'effetto dei suoi comportamenti su di te.");
        saveAreaInsights(id, "centralita",
                "Ricerca di riconoscimento e desiderio di attenzione sembrano restare entro una dinamica che lascia spazio anche ai risultati e alle priorità altrui.",
                "In alcuni contesti il bisogno di conferme, attenzione o trattamento speciale del partner può condizionare decisioni e scambi nella coppia.",
                "Le risposte mostrano una richiesta frequente di centralità, ammirazione o trattamento speciale, con possibile competizione quando riconoscimento e successo riguardano te o altre persone.");
        saveAreaInsights(id, "confronto",
                "Disaccordi e osservazioni sembrano poter essere affrontati senza trasformarsi abitualmente in svalutazione, colpevolizzazione o chiusura prolungata.",
                "Alcuni confronti possono attivare reazioni difensive intense e rendere difficile arrivare a una responsabilità condivisa o a una riparazione concreta.",
                "Le risposte indicano reazioni frequenti di rabbia, ritiro, svalutazione o spostamento della colpa, con poco spazio per il tuo punto di vista e per cambiamenti successivi al conflitto.");
        saveAreaInsights(id, "confini",
                "Autonomia, limiti personali e libertà di scelta sembrano generalmente rispettati senza un impatto ricorrente sul tuo senso di sicurezza o valore.",
                "In alcune situazioni potresti adattare scelte, parole o confini per prevenire reazioni e mantenere l'equilibrio della relazione.",
                "Le risposte descrivono pressioni o violazioni dei confini frequenti e un impatto rilevante su libertà, chiarezza o benessere. Questi segnali meritano attenzione indipendentemente da qualsiasi etichetta diagnostica.");
    }

    private void seedGeneralizedAnxietyInformationTest() {
        String id = "ansia-generalizzata";
        String version = "1.6";
        String title = "Disturbo d'ansia generalizzata: test informativo";
        String seoTitle = "Test sul disturbo d'ansia generalizzata | Spazio Test";
        if (syncPresentationIfSeeded(id, version, title, seoTitle)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                title,
                "Autovalutazione informativa",
                "Esplora preoccupazione difficile da controllare, tensione, affaticamento, sonno e interferenza nella vita quotidiana.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato. Rispondi pensando agli ultimi sei mesi; esperienze simili possono dipendere anche da stress, sonno, farmaci o condizioni mediche. Se l'ansia limita la tua vita o i sintomi fisici sono nuovi o intensi, parlane con un professionista qualificato.",
                version, false,
                "Frequenza complessiva delle esperienze di ansia",
                "Frequenza delle esperienze",
                true, 11).withSeo(
                seoTitle,
                "Questionario informativo su preoccupazione diffusa, tensione, affaticamento, sonno e impatto quotidiano. 24 domande, circa 6 minuti; non diagnostico.")
                .withResponseInstruction("Pensando agli ultimi sei mesi, con quale frequenza ti è capitato?"));

        saveReference(id, "Generalized Anxiety Disorder: What You Need to Know — NIMH",
                "https://www.nimh.nih.gov/health/publications/generalized-anxiety-disorder-gad", 1);
        saveReference(id, "Assessing generalised anxiety disorder — NICE CG113",
                "https://www.nice.org.uk/guidance/cg113/chapter/Appendix-Assessing-generalised-anxiety-disorder", 2);

        saveArea(id, "preoccupazione", "Preoccupazione diffusa e difficoltà di controllo", 1);
        saveArea(id, "attivazione", "Tensione fisica e difficoltà a rilassarsi", 2);
        saveArea(id, "risorse", "Concentrazione, affaticamento e irritabilità", 3);
        saveArea(id, "impatto", "Sonno e impatto sulla vita quotidiana", 4);

        saveQuestions(id, List.of(
                q("preoccupazione", "Mi preoccupo nello stesso periodo per molti ambiti diversi, come salute, lavoro, denaro, famiglia o impegni quotidiani."),
                q("preoccupazione", "Quando inizio a preoccuparmi, faccio fatica a fermare o spostare il corso dei pensieri."),
                q("preoccupazione", "Appena una preoccupazione si riduce, la mia mente trova rapidamente un altro possibile problema su cui concentrarsi."),
                q("preoccupazione", "Anticipo conseguenze negative anche quando ho poche informazioni che facciano pensare che accadranno."),
                q("preoccupazione", "Sento il bisogno di prevedere e prepararmi a molti possibili problemi prima di riuscire a sentirmi tranquillo."),
                q("preoccupazione", "Anche quando riconosco che una preoccupazione è sproporzionata, continuo a rimuginarci sopra."),
                q("attivazione", "Mi sento in allerta anche quando non ci sono pericoli immediati."),
                q("attivazione", "Accumulo tensione nei muscoli, per esempio a mandibola, collo, spalle, schiena o mani."),
                q("attivazione", "Faccio fatica a rilassare davvero il corpo anche quando ho tempo libero e non ci sono problemi immediati."),
                q("attivazione", "Rumori, imprevisti o richieste improvvise mi fanno sobbalzare o reagire con una forte tensione."),
                q("attivazione", "Nei periodi di preoccupazione avverto disturbi fisici come mal di testa, fastidi allo stomaco, tremore o sudorazione."),
                qe("attivazione", "Dopo una situazione stressante, il mio corpo rimane attivato a lungo anche quando il problema è terminato.",
                        "ore dopo sento ancora i muscoli tesi o il battito accelerato."),
                q("risorse", "Le preoccupazioni interrompono la concentrazione mentre lavoro, studio, leggo o seguo una conversazione."),
                qe("risorse", "Quando devo risolvere un problema, la mente sembra bloccarsi.",
                        "rileggo le stesse informazioni senza riuscire a scegliere il passo successivo."),
                q("risorse", "Mi sento affaticato anche dopo giornate che non richiederebbero uno sforzo eccezionale."),
                q("risorse", "Le normali richieste quotidiane mi sembrano più faticose perché una parte della mia attenzione resta assorbita dall'ansia."),
                q("risorse", "Quando sono preoccupato divento facilmente irritabile, impaziente o sensibile alle piccole difficoltà."),
                qe("risorse", "Valutare tutti i possibili rischi rende difficile prendere una decisione.",
                        "continuo a confrontare scenari finché rimando anche una scelta semplice."),
                q("impatto", "Faccio fatica ad addormentarmi perché la mente continua a esaminare problemi o scenari futuri."),
                q("impatto", "Mi sveglio durante la notte con pensieri di preoccupazione che rendono difficile riprendere sonno."),
                q("impatto", "Al risveglio mi sento poco riposato perché tensione o pensieri hanno disturbato il sonno."),
                q("impatto", "Rimando decisioni perché l'incertezza mi fa temere conseguenze negative."),
                q("impatto", "La preoccupazione interferisce con lavoro, studio, relazioni, cura di me o gestione delle attività quotidiane."),
                q("impatto", "Fatico a godermi un momento positivo o a essere presente perché sto già pensando a ciò che potrebbe andare storto.")));

        saveGlobal(id, "LOW", "Le esperienze associate all'ansia generalizzata sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza le esperienze di ansia nelle quattro aree esplorate. Preoccupazione difficile da controllare, tensione, affaticamento e interferenza quotidiana non formano, nelle tue risposte, un insieme ampio e persistente.",
                "Questo non significa essere sempre tranquillo: preoccupazione e attivazione possono aumentare durante problemi concreti o periodi impegnativi. Il profilo suggerisce però che tendono a restare circoscritte e a ridursi senza coinvolgere stabilmente più aspetti della vita. Difficoltà recenti, sintomi fisici o temi non coperti dagli item possono comunque meritare attenzione; il risultato non conferma né esclude un disturbo d'ansia.");
        saveGlobal(id, "MIXED", "Le esperienze associate all'ansia generalizzata sembrano presenti in modo variabile",
                "Le tue risposte descrivono ansia presente in alcune aree e più contenuta in altre. Preoccupazione, attivazione fisica, risorse cognitive e funzionamento sembrano quindi cambiare con periodi, temi e condizioni di stress.",
                "Osserva se l'ansia diminuisce quando un problema concreto si risolve oppure continua a spostarsi tra scenari diversi. Sonno, caffeina, salute fisica, carico di responsabilità e altre difficoltà psicologiche possono modificare il profilo e richiedono una lettura contestuale. Durata, controllabilità e impatto sono più informativi della sola media; questo risultato non costituisce una diagnosi.");
        saveGlobal(id, "FOCUSED", "Le esperienze associate all'ansia generalizzata sembrano più presenti in una o due aree",
                "Una o due aree risultano particolarmente frequenti, mentre negli altri aspetti sembra esserci maggiore equilibrio. La presenza complessiva dipende quindi soprattutto da un nucleo di preoccupazione, attivazione o conseguenze quotidiane e non da ansia uniforme in tutto il profilo.",
                "L'analisi specifica può mostrare se emergono soprattutto difficoltà di controllo dei pensieri, tensione fisica, affaticamento cognitivo oppure sonno e funzionamento. Osserva durata, situazioni scatenanti e strategie usate per ottenere certezza o sollievo, verificando se riducono davvero il problema nel tempo. Se la difficoltà persiste, aumenta o causa sofferenza, puoi confrontarti con un professionista qualificato.");
        saveGlobal(id, "BROAD", "Le esperienze associate all'ansia generalizzata sembrano frequentemente presenti in più aree",
                "Le risposte indicano preoccupazione, tensione o conseguenze frequenti in almeno tre aree del questionario. Il profilo coinvolge quindi sia l'esperienza dell'ansia sia le risorse necessarie per concentrarti, riposare e partecipare alle attività quotidiane.",
                "Un andamento ampio rende utile considerare durata, difficoltà di controllo, interferenza e possibili fattori fisici, farmacologici o contestuali. Se le esperienze durano da mesi e limitano sonno, relazioni, studio o lavoro, una valutazione professionale può chiarire il quadro, escludere altre cause e individuare forme di aiuto efficaci. L'ansia è trattabile, ma questo questionario resta informativo e non diagnostico.");

        saveAreaInsights(id, "preoccupazione",
                "Le preoccupazioni sembrano generalmente legate a problemi specifici e tendono a ridursi o a diventare gestibili quando la situazione cambia.",
                "In alcuni periodi i pensieri possono estendersi a più ambiti e risultare difficili da interrompere, soprattutto davanti all'incertezza.",
                "Le risposte descrivono una preoccupazione frequente, diffusa tra temi diversi e difficile da controllare anche quando ne riconosci l'eccesso.");
        saveAreaInsights(id, "attivazione",
                "Il corpo sembra riuscire generalmente a ridurre l'allerta e la tensione una volta terminata una situazione stressante.",
                "In alcuni momenti puoi sentirti irrequieto, contratto o fisicamente attivato, con una certa difficoltà a rilassarti del tutto.",
                "Le risposte indicano uno stato frequente di allerta e tensione fisica che può persistere anche senza un pericolo immediato o dopo la fine dello stress.");
        saveAreaInsights(id, "risorse",
                "Concentrazione, energia e pazienza sembrano generalmente disponibili e non vengono assorbite in modo ricorrente dalle preoccupazioni.",
                "L'ansia può ridurre in alcuni contesti concentrazione ed energia, rendendo più faticose decisioni, impegni o piccoli imprevisti.",
                "Le risposte mostrano un'interferenza frequente su concentrazione, energia e tolleranza alle difficoltà, con possibile blocco decisionale o irritabilità.");
        saveAreaInsights(id, "impatto",
                "Sonno, attività e capacità di vivere il presente sembrano generalmente preservati, anche quando attraversi momenti di preoccupazione.",
                "In alcuni periodi l'ansia può disturbare il riposo, favorire rinvii o rendere più difficile essere presente nelle attività quotidiane.",
                "Le risposte indicano conseguenze frequenti sul sonno e sul funzionamento quotidiano, con possibili rinunce, rinvii o difficoltà a partecipare pienamente alla tua vita.");
    }

    private void seedDepressedMoodInformationTest() {
        String id = "umore-depresso";
        String version = "1.6";
        String title = "Depressione: test informativo sui sintomi";
        String seoTitle = "Test depressione online: umore e sintomi | Spazio Test";
        if (syncPresentationIfSeeded(id, version, title, seoTitle)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                title,
                "Autovalutazione informativa",
                "Esplora umore, perdita di interesse, energia, pensieri su di sé e funzionamento quotidiano nelle ultime due settimane.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato. Rispondi pensando alle ultime due settimane; il risultato non stabilisce un disturbo depressivo e non valuta il rischio suicidario. Se pensi di farti del male o non ti senti al sicuro, non attendere il risultato: chiama il 112 o vai al Pronto Soccorso.",
                version, false,
                "Frequenza complessiva delle esperienze legate all'umore",
                "Frequenza delle esperienze",
                true, 12).withSeo(
                seoTitle,
                "Questionario su umore, interesse, energia e funzionamento nelle ultime due settimane. 24 domande; non diagnostico e non valuta il rischio suicidario.")
                .withResponseInstruction("Pensando alle ultime due settimane, con quale frequenza ti è capitato?"));

        saveReference(id, "Depressive disorder — World Health Organization",
                "https://www.who.int/news-room/fact-sheets/detail/depression", 1);
        saveReference(id, "Depression — National Institute of Mental Health",
                "https://www.nimh.nih.gov/health/publications/depression", 2);

        saveArea(id, "umore", "Tono dell'umore e capacità di provare piacere", 1);
        saveArea(id, "energia", "Energia, motivazione e attivazione", 2);
        saveArea(id, "pensieri", "Autostima, autocritica e prospettiva futura", 3);
        saveArea(id, "funzionamento", "Sonno, appetito, concentrazione e funzionamento", 4);

        saveQuestions(id, List.of(
                q("umore", "Mi sento triste, vuoto o emotivamente abbattuto per gran parte della giornata."),
                q("umore", "Le attività che di solito mi interessano o mi coinvolgono hanno perso attrattiva."),
                q("umore", "Faccio fatica a provare piacere o soddisfazione anche quando accade qualcosa di positivo."),
                q("umore", "Mi sento più irritabile del solito."),
                q("umore", "Tendo a ritirarmi dalle persone perché mi sento emotivamente distante."),
                q("umore", "Il tono dell'umore rimane basso anche quando ricevo sostegno o vivo un momento favorevole."),
                q("energia", "Inizio la giornata con poca energia, come se le mie risorse fossero già ridotte."),
                q("energia", "Attività quotidiane semplici richiedono uno sforzo molto maggiore del solito."),
                qe("energia", "Faccio fatica a iniziare azioni di cura personale, domestiche o lavorative anche quando so che sono necessarie.",
                        "rimando il lavarmi, preparare un pasto o iniziare un compito essenziale."),
                q("energia", "Mi sento rallentato nei pensieri, nei movimenti o nel modo di parlare."),
                q("energia", "Rimango inattivo più a lungo di quanto vorrei perché non riesco a trovare la spinta per muovermi."),
                q("energia", "Ho ridotto o interrotto attività e responsabilità per mancanza di motivazione o di forze."),
                q("pensieri", "Giudico me stesso in modo prevalentemente negativo, anche per caratteristiche o difficoltà comuni."),
                q("pensieri", "Provo un senso di colpa intenso o mi attribuisco responsabilità maggiori di quelle che ho realmente."),
                q("pensieri", "Interpreto errori o risultati deludenti come prove del mio scarso valore personale."),
                q("pensieri", "Mi sento inutile."),
                q("pensieri", "Immagino il futuro come privo di possibilità positive o di cambiamenti significativi."),
                q("pensieri", "Faccio fatica a riconoscere le mie capacità."),
                q("funzionamento", "Faccio fatica ad addormentarmi, mi sveglio spesso o mi sveglio molto prima del previsto."),
                q("funzionamento", "Dormo molto più del solito o faccio fatica ad alzarmi anche dopo molte ore di sonno."),
                q("funzionamento", "Il mio appetito è diminuito o aumentato in modo evidente rispetto al mio equilibrio abituale."),
                q("funzionamento", "Faccio fatica a concentrarmi, ricordare informazioni o seguire un'attività fino alla fine."),
                qe("funzionamento", "Anche decisioni semplici diventano difficili da prendere.",
                        "scegliere cosa mangiare o quale attività iniziare richiede molto tempo e sforzo."),
                q("funzionamento", "Il mio stato emotivo interferisce con lavoro, studio, relazioni, cura personale o gestione della vita quotidiana.")));

        saveGlobal(id, "LOW", "Le esperienze di umore depresso sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza le esperienze legate all'umore depresso nelle quattro aree. Calo del piacere, riduzione dell'energia, pensieri negativi e difficoltà di funzionamento non formano, nelle tue risposte, un insieme frequente e diffuso nelle ultime due settimane.",
                "Questo non esclude giornate difficili, tristezza, lutto o stanchezza, né problemi specifici non inclusi nelle domande. Il profilo descrive il periodo attuale e può cambiare; osserva eventuali peggioramenti, durata e conseguenze sulla cura di te anche se la media è contenuta. Il risultato resta informativo e questo questionario non valuta il rischio suicidario: se pensi di farti del male o non ti senti al sicuro, chiama subito il 112 o vai al Pronto Soccorso.");
        saveGlobal(id, "MIXED", "Le esperienze di umore depresso sembrano presenti in modo variabile",
                "Le risposte descrivono esperienze depressive presenti in alcune aree e meno frequenti in altre. Umore, piacere, energia, pensieri e funzionamento non si muovono quindi tutti nello stesso modo nelle ultime due settimane.",
                "Osserva durata, eventi recenti, sonno, salute, risorse disponibili e capacità di recuperare quando il contesto cambia. Una distribuzione variabile non permette di distinguere stress, lutto, problemi fisici, effetti di sostanze o un disturbo dell'umore, ma può mostrare dove il costo è maggiore. Il risultato resta informativo e questo questionario non valuta il rischio suicidario: se pensi di farti del male o non ti senti al sicuro, chiama subito il 112 o vai al Pronto Soccorso.");
        saveGlobal(id, "FOCUSED", "Le esperienze di umore depresso sembrano più presenti in una o due aree",
                "Una o due aree risultano particolarmente frequenti, mentre negli altri aspetti sembra esserci maggiore equilibrio. La presenza complessiva dipende quindi soprattutto da un nucleo specifico di umore, energia, pensieri o funzionamento, non da un andamento uniforme.",
                "L'analisi per area può chiarire se la difficoltà riguarda soprattutto piacere e partecipazione, attivazione, modo di valutarti oppure attività quotidiane. Osserva da quanto dura, se sta peggiorando e quanto incide su relazioni, responsabilità e cura personale; se persiste o causa sofferenza, parlane con un professionista qualificato. Il risultato resta informativo e questo questionario non valuta il rischio suicidario: se pensi di farti del male o non ti senti al sicuro, chiama subito il 112 o vai al Pronto Soccorso.");
        saveGlobal(id, "BROAD", "Le esperienze di umore depresso sembrano frequentemente presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre aree tra umore e piacere, energia, pensieri e funzionamento. Il profilo appare quindi diffuso nelle ultime due settimane e può incidere contemporaneamente su vissuto emotivo, risorse e partecipazione quotidiana.",
                "È importante considerare durata, cambiamento rispetto al solito, cause mediche o farmacologiche, uso di sostanze ed eventuali periodi passati di energia insolitamente elevata. Se le difficoltà sono presenti per gran parte dei giorni e limitano la tua vita, una valutazione professionale può chiarire il quadro; i problemi depressivi sono trattabili e chiedere sostegno è appropriato. Il risultato resta informativo e questo questionario non valuta il rischio suicidario: se pensi di farti del male o non ti senti al sicuro, chiama subito il 112 o vai al Pronto Soccorso.");

        saveAreaInsights(id, "umore",
                "Interesse, partecipazione emotiva e capacità di provare piacere sembrano generalmente preservati, anche in presenza di giornate difficili.",
                "In alcuni momenti puoi avvertire tristezza, irritabilità, distacco o minore piacere, soprattutto durante periodi impegnativi.",
                "Le risposte descrivono un calo frequente del tono dell'umore e della capacità di interessarti o provare piacere, con possibile ritiro emotivo e sociale.");
        saveAreaInsights(id, "energia",
                "Energia e motivazione sembrano generalmente sufficienti per iniziare e portare avanti le attività quotidiane.",
                "In alcuni periodi compiti e responsabilità possono richiedere più sforzo, con rallentamento o difficoltà a trovare la spinta iniziale.",
                "Le risposte indicano una riduzione frequente di energia e motivazione, con possibile rallentamento, inattività o rinuncia ad attività importanti.");
        saveAreaInsights(id, "pensieri",
                "Il modo in cui valuti te stesso e il futuro sembra generalmente conservare equilibrio, riconoscendo limiti, risorse e possibilità di cambiamento.",
                "Nei momenti difficili possono aumentare autocritica, colpa o pessimismo, rendendo meno accessibili qualità e prospettive positive.",
                "Le risposte mostrano pensieri negativi frequenti su valore personale, responsabilità e futuro, con forte autocritica e difficoltà a riconoscere risorse e possibilità.");
        saveAreaInsights(id, "funzionamento",
                "Sonno, appetito, concentrazione e gestione delle attività sembrano generalmente vicini al tuo equilibrio abituale.",
                "Alcuni cambiamenti del riposo, dell'appetito o della concentrazione possono rendere più difficile mantenere ritmo e responsabilità in determinati periodi.",
                "Le risposte indicano cambiamenti frequenti nel sonno, nell'appetito o nelle capacità cognitive, con un impatto rilevante sulle attività e sulla cura quotidiana.");
    }

    private void seedPeoplePleasingInformationTest() {
        String id = "people-pleasing";
        String version = "1.6";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "People pleasing e bisogno di approvazione",
                "Autovalutazione informativa",
                "Esplora bisogno di approvazione, difficoltà a dire di no, paura del conflitto e spazio riservato ai propri bisogni.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo: “people pleaser” è un'espressione comune, non una diagnosi. Rispondi pensando agli ultimi mesi e a relazioni diverse; contesto e differenze di potere possono influenzare le risposte. In una relazione minacciosa, adattarsi o evitare il conflitto può essere una strategia protettiva.",
                version, false,
                "Frequenza complessiva delle dinamiche di compiacenza",
                "Frequenza delle dinamiche",
                true, 13).withSeo(
                "Test people pleaser: approvazione e confini | Spazio Test",
                "Questionario informativo su people pleasing, bisogno di approvazione, confini e difficoltà a dire di no. 24 domande, circa 6 minuti, senza registrazione.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e a relazioni diverse, con quale frequenza ti è capitato?"));

        saveReference(id, "Distinctions of unmitigated communion from communion",
                "https://pubmed.ncbi.nlm.nih.gov/9686454/", 1);
        saveReference(id, "A theory of unmitigated communion",
                "https://pubmed.ncbi.nlm.nih.gov/15647153/", 2);

        saveArea(id, "approvazione", "Bisogno di approvazione e paura del rifiuto", 1);
        saveArea(id, "confini", "Dire no, porre limiti e tollerare il dispiacere", 2);
        saveArea(id, "silenzio", "Autosilenziamento e gestione del conflitto", 3);
        saveArea(id, "sacrificio", "Sovraresponsabilità e trascuratezza di sé", 4);

        saveQuestions(id, List.of(
                q("approvazione", "Cambio opinione o preferenza quando percepisco che potrebbe non piacere alle persone presenti."),
                q("approvazione", "Cerco conferme che gli altri siano contenti di me prima di sentirmi tranquillo in una relazione."),
                q("approvazione", "Interpreto il disappunto di una persona come un possibile segnale di rifiuto o allontanamento."),
                q("approvazione", "Mi assumo rapidamente la colpa, anche prima di capire se la responsabilità sia davvero mia."),
                q("approvazione", "Il mio umore dipende molto dal sapere che le persone intorno a me sono soddisfatte di ciò che faccio."),
                q("approvazione", "Cerco di essere apprezzato anche da persone la cui opinione, a mente fredda, non è importante per me."),
                q("confini", "Accetto richieste quando vorrei dire di no, per evitare di deludere o sembrare egoista."),
                q("confini", "Fatico a rifiutare una richiesta eccessiva se l'altra persona sembra aver bisogno di me."),
                q("confini", "Quando pongo un limite, sento di doverlo giustificare a lungo perché sia considerato legittimo."),
                q("confini", "Modifico i miei programmi per assecondare gli altri anche quando non è realmente necessario."),
                q("confini", "Dopo aver detto di no provo colpa o ansia e ripenso a lungo alla possibile reazione dell'altra persona."),
                q("confini", "Se qualcuno insiste dopo un mio rifiuto, finisco spesso per cedere anche se il mio limite non è cambiato."),
                q("silenzio", "Evito di esprimere un disaccordo per non creare tensione o cambiare l'immagine positiva che gli altri hanno di me."),
                q("silenzio", "Nascondo la rabbia per mantenere un clima sereno nella relazione."),
                qe("silenzio", "Adatto molto il mio comportamento a ciò che penso gli altri preferiscano.",
                        "in un gruppo cambio tono, opinione o interessi mostrati per sentirmi accettato."),
                q("silenzio", "Rinuncio a chiedere aiuto o sostegno perché non voglio pesare sugli altri."),
                q("silenzio", "Mostro accordo anche quando penso qualcosa di diverso."),
                q("silenzio", "Dopo un conflitto mi concentro sul ristabilire subito l'armonia prima che il mio problema sia stato davvero ascoltato."),
                q("sacrificio", "Mi sento responsabile di migliorare l'umore delle persone a cui tengo."),
                qe("sacrificio", "Cerco di anticipare i bisogni degli altri senza aspettare che vengano espressi, per evitare loro qualsiasi difficoltà.",
                        "offro aiuto o cambio programmi prima che qualcuno me lo chieda."),
                q("sacrificio", "Continuo ad aiutare anche quando sono stanco, sovraccarico o avrei bisogno di fermarmi."),
                q("sacrificio", "Rimando la cura personale per occuparmi delle priorità altrui."),
                qe("sacrificio", "Mi sento particolarmente utile o degno di affetto quando qualcuno ha bisogno di me.",
                        "mi sento più sicuro del legame quando posso risolvere un problema per l'altra persona."),
                q("sacrificio", "Dopo essermi reso molto disponibile, provo risentimento o esaurimento perché i miei bisogni sono rimasti in secondo piano.")));

        saveGlobal(id, "LOW", "Le dinamiche di people pleasing sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza le dinamiche di compiacenza nelle quattro aree esplorate. Bisogno di approvazione, difficoltà nei confini, autosilenziamento e sacrificio personale non formano, nelle tue risposte, un modello ampio e ricorrente.",
                "Puoi essere attento e disponibile senza rinunciare abitualmente alla tua voce, ai tuoi limiti o al recupero. Questo non significa essere sempre assertivo né dover rifiutare l'aiuto agli altri: reciprocità, contesto e libertà di scelta restano centrali. Osserva comunque eventuali relazioni o ruoli specifici in cui dire no ha conseguenze particolari, perché una media contenuta può non rappresentare ogni situazione.");
        saveGlobal(id, "MIXED", "Le dinamiche di people pleasing sembrano presenti in modo variabile",
                "Le risposte descrivono dinamiche di compiacenza presenti in alcune aree e più contenute in altre. La libertà di esprimere preferenze, mantenere limiti e proteggere le tue risorse sembra quindi cambiare con persone, richieste e situazioni.",
                "Potresti mantenere un buon equilibrio in molti rapporti ma adattarti maggiormente davanti a autorità, conflitto, bisogno altrui o rischio di disapprovazione. Nota con chi accade, quale reazione temi e se l'adattamento è una scelta sostenibile oppure lascia ansia, risentimento o stanchezza. Riconoscere questa distribuzione è più utile dell'etichetta “people pleaser” e permette di distinguere disponibilità volontaria, abitudine e risposta a un reale squilibrio di potere.");
        saveGlobal(id, "FOCUSED", "Le dinamiche di people pleasing sembrano più presenti in una o due aree",
                "Una o due aree risultano particolarmente frequenti, mentre negli altri aspetti sembra esserci maggiore libertà. La presenza complessiva dipende quindi soprattutto da uno specifico meccanismo relazionale e non da una tendenza uniforme a compiacere chiunque.",
                "Le schede sotto possono chiarire se il costo nasce soprattutto dalla ricerca di approvazione, dai limiti, dal silenziamento o dall'eccessiva responsabilità verso gli altri. Osserva quali richieste lo attivano, se riesci a cambiare risposta con persone sicure e quali bisogni personali restano esclusi. Il profilo descrive abitudini e condizioni contestuali, non un'identità fissa né una mancanza di carattere.");
        saveGlobal(id, "BROAD", "Le dinamiche di people pleasing sembrano frequentemente presenti in più aree",
                "Le risposte indicano dinamiche frequenti in almeno tre aree, con possibile difficoltà a mantenere visibili bisogni, opinioni, limiti e risorse personali. Ricerca di approvazione, rinunce e responsabilità verso gli altri sembrano quindi rinforzarsi tra loro anziché restare circoscritte a un rapporto isolato.",
                "Un andamento ampio può rendere difficile distinguere la disponibilità scelta dall'adattamento guidato da colpa, paura del rifiuto o bisogno di ristabilire subito l'armonia. Se porta esaurimento, risentimento, ansia o legami poco reciproci, un confronto con uno psicologo o psicoterapeuta può aiutarti a costruire maggiore scelta e confini sostenibili. In situazioni minacciose o con forte squilibrio di potere, valuta prima la sicurezza e cerca un supporto adeguato; il risultato resta informativo e non diagnostico.");

        saveAreaInsights(id, "approvazione",
                "L'apprezzamento degli altri sembra piacevole ma non indispensabile per mantenere opinioni, scelte e una valutazione stabile di te stesso.",
                "In alcune relazioni la disapprovazione può attivare dubbi, scuse o bisogno di rassicurazione, soprattutto quando il legame conta molto.",
                "Le risposte indicano un bisogno frequente di approvazione e una forte sensibilità al possibile rifiuto, con tendenza ad adattare scelte o assumerti colpe per proteggere il legame.");
        saveAreaInsights(id, "confini",
                "Sembri generalmente capace di valutare richieste e limiti senza considerare automaticamente un rifiuto come egoismo o danno alla relazione.",
                "Alcune richieste o reazioni altrui possono rendere più difficile dire no, mantenere un limite o proteggere tempo e riposo.",
                "Le risposte descrivono una difficoltà frequente a rifiutare richieste e mantenere confini davanti a insistenza, colpa o timore di deludere.");
        saveAreaInsights(id, "silenzio",
                "Opinioni, emozioni e richieste sembrano trovare generalmente espressione anche quando potrebbero creare un confronto gestibile.",
                "In alcune situazioni potresti trattenere disaccordo o bisogni per mantenere armonia e una buona immagine nella relazione.",
                "Le risposte indicano un autosilenziamento frequente, con emozioni, opinioni o richieste nascoste per evitare conflitto, distanza o disagio altrui.");
        saveAreaInsights(id, "sacrificio",
                "La cura degli altri sembra generalmente convivere con attenzione alle tue energie, responsabilità e priorità personali.",
                "In alcuni periodi potresti assumerti più responsabilità del necessario e rimandare recupero o obiettivi per occuparti degli altri.",
                "Le risposte mostrano una sovraresponsabilità frequente verso bisogni ed emozioni altrui, con possibile trascuratezza di te, esaurimento o risentimento.");
    }

    private void seedImpostorPhenomenonInformationTest() {
        String id = "sindrome-impostore";
        String version = "1.6";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Sindrome dell'impostore",
                "Autovalutazione informativa",
                "Esplora difficoltà a riconoscere i successi, dubbi sulla propria competenza, perfezionismo e paura di essere smascherati.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo: il fenomeno dell'impostore non è una diagnosi e lo strumento non è clinicamente validato. Rispondi pensando agli ultimi mesi nello studio, nel lavoro o in responsabilità significative. Il risultato non misura la tua competenza reale; ruoli nuovi, aspettative poco chiare, esclusione o discriminazione possono influenzare le risposte.",
                version, false,
                "Frequenza complessiva delle esperienze di impostore",
                "Frequenza delle esperienze",
                true, 14).withSeo(
                "Test sindrome dell'impostore online | Spazio Test",
                "Questionario informativo su successi, dubbi di competenza, perfezionismo e paura di essere smascherati. 24 domande, circa 6 minuti; non diagnostico.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e ai contesti per te significativi, con quale frequenza ti è capitato?"));

        saveReference(id, "The imposter phenomenon in high achieving women",
                "https://doi.org/10.1037/h0086006", 1);
        saveReference(id, "Impostor Phenomenon Measurement Scales: A Systematic Review",
                "https://pmc.ncbi.nlm.nih.gov/articles/PMC6463809/", 2);

        saveArea(id, "attribuzione", "Attribuzione dei successi e riconoscimento delle capacità", 1);
        saveArea(id, "esposizione", "Dubbi di competenza e paura di essere smascherati", 2);
        saveArea(id, "prestazione", "Pressione, perfezionismo e sovrapreparazione", 3);
        saveArea(id, "impatto", "Confronto, feedback e impatto sulle opportunità", 4);

        saveQuestions(id, List.of(
                q("attribuzione", "Dopo un buon risultato penso di aver avuto fortuna o condizioni favorevoli più che capacità."),
                q("attribuzione", "Considero complimenti e riconoscimenti più come gentilezza altrui che come riscontri attendibili sul mio lavoro."),
                q("attribuzione", "Quando valuto la mia competenza, fatico a tenere presenti i risultati positivi già ottenuti."),
                q("attribuzione", "Un successo mi dà sollievo sul momento, ma non aumenta la fiducia con cui affronto il compito successivo."),
                q("attribuzione", "Ridimensiono il mio contributo anche quando il mio apporto è stato importante."),
                q("attribuzione", "Quando raggiungo un obiettivo difficile, alzo subito lo standard successivo."),
                q("esposizione", "Temo che gli altri scoprano che so o valgo meno di quanto pensano."),
                qe("esposizione", "Ho la sensazione di aver dato un'immagine eccessiva delle mie capacità, anche senza aver cercato di ingannare nessuno.",
                        "dopo essere stato scelto per un ruolo penso che abbiano sopravvalutato ciò che so fare."),
                q("esposizione", "Davanti a una nuova responsabilità mi chiedo se merito davvero il ruolo o l'opportunità ricevuta."),
                q("esposizione", "Evito di fare domande o chiedere chiarimenti per paura di apparire incompetente."),
                qe("esposizione", "Interpreto una normale incertezza come prova del fatto che non dovrei trovarmi in quel contesto.",
                        "non conoscere subito una risposta mi fa pensare che non dovrei avere quel ruolo."),
                q("esposizione", "Mi sento fuori posto tra persone che considero competenti, anche quando ho qualifiche o risultati confrontabili."),
                q("prestazione", "Mi preparo molto oltre ciò che il compito richiede per ridurre il rischio che emergano mie presunte mancanze."),
                q("prestazione", "Rimando l'inizio o la consegna di un lavoro perché temo che il risultato non sia abbastanza buono."),
                q("prestazione", "Un piccolo errore mi sembra una prova generale della mia scarsa competenza."),
                q("prestazione", "Fatico a considerare concluso un compito perché continuo a controllarlo o perfezionarlo."),
                q("prestazione", "Solo un risultato quasi impeccabile mi sembra una conferma sufficiente di essere all'altezza."),
                qe("prestazione", "Quando la mia prestazione sarà visibile agli altri, tendo a sovraccaricarmi di lavoro.",
                        "per una breve presentazione lavoro molto più del necessario per evitare che si noti una lacuna."),
                q("impatto", "Confronto i miei dubbi interiori con la sicurezza che gli altri mostrano all'esterno."),
                q("impatto", "Svaluto i feedback positivi e resto concentrato soprattutto su quelli negativi o ambigui."),
                q("impatto", "Rinuncio a candidarmi a un'opportunità finché non mi sento completamente pronto."),
                q("impatto", "Quando devo presentare le mie capacità o i miei risultati, tendo a minimizzarli."),
                q("impatto", "Un successo aumenta soprattutto la pressione a mantenere le aspettative, invece della soddisfazione."),
                q("impatto", "I dubbi sul mio valore mi portano a partecipare meno alle attività che contano per me.")));

        saveGlobal(id, "LOW", "Le esperienze del fenomeno dell'impostore sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza le esperienze associate al fenomeno dell'impostore nelle quattro aree. Attribuzione esterna dei successi, paura di essere smascherato, pressione da prestazione e rinuncia alle opportunità non formano, nelle tue risposte, un modello ampio e ricorrente.",
                "Sembri riuscire generalmente a integrare risultati e feedback nella valutazione delle tue capacità, mantenendo i dubbi in proporzione al contesto. Questo non dimostra una competenza assoluta né esclude incertezze normali, soprattutto quando stai imparando o affrontando un ruolo nuovo. Valuta comunque eventuali ambienti molto competitivi o poco chiari che la media non rappresenta: un dubbio realistico può segnalare bisogno di formazione, feedback o condizioni più eque.");
        saveGlobal(id, "MIXED", "Le esperienze del fenomeno dell'impostore sembrano presenti in modo variabile",
                "Le risposte descrivono esperienze dell'impostore presenti in alcune aree e più contenute in altre. La capacità di riconoscere risultati e competenze sembra quindi cambiare davanti a specifiche persone, compiti, livelli di visibilità o passaggi di ruolo.",
                "Potresti fidarti delle tue capacità in molte situazioni ma dubitarne quando aumentano confronto, novità o ambiguità del feedback. Nota se il dubbio si riduce con esperienza e informazioni concrete oppure persiste anche dopo risultati coerenti e riconoscimenti attendibili. Distinguere i contesti aiuta a separare ciò che richiede apprendimento da ciò che nasce da standard rigidi, scarsa appartenenza o difficoltà a interiorizzare i successi.");
        saveGlobal(id, "FOCUSED", "Le esperienze del fenomeno dell'impostore sembrano più presenti in una o due aree",
                "Una o due aree risultano particolarmente frequenti, mentre negli altri aspetti sembra esserci maggiore equilibrio. La presenza complessiva dipende quindi soprattutto da un meccanismo specifico e non da dubbi uniformi in ogni esperienza di studio, lavoro o responsabilità.",
                "Le schede sotto chiariscono se il costo si concentra nell'attribuzione dei successi, nella paura di essere smascherato, nella pressione da prestazione oppure nella rinuncia a opportunità. Osserva quali compiti lo attivano e se porta a sovrapreparazione, silenzio, evitamento o difficoltà ad accettare riscontri positivi. Il risultato non misura la competenza effettiva e va letto insieme a esperienza reale, qualità dei feedback e caratteristiche dell'ambiente.");
        saveGlobal(id, "BROAD", "Le esperienze del fenomeno dell'impostore sembrano frequentemente presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre aree del modo di leggere risultati, competenza, prestazione e opportunità. Il vissuto dell'impostore appare quindi esteso e non limitato a un singolo compito o a una sola forma di dubbio.",
                "Questo schema può rendere difficile riconoscere prove di capacità, accettare una normale quota di apprendimento e partecipare senza sovraccaricarti. Se alimenta ansia, evitamento, esaurimento o rinunce importanti, un confronto professionale può aiutarti a esaminare pensieri, comportamenti e condizioni del contesto. Considera anche fattori reali come aspettative poco chiare, feedback inadeguati, esclusione o discriminazione: il risultato resta informativo, non diagnostico e non stabilisce quanto sei competente.");

        saveAreaInsights(id, "attribuzione",
                "Sembri generalmente capace di riconoscere il tuo contributo e usare successi e feedback come informazioni credibili sulle tue capacità.",
                "In alcune situazioni potresti attribuire risultati a fortuna, circostanze o aiuto altrui, rendendo meno stabile la fiducia costruita con l'esperienza.",
                "Le risposte indicano una difficoltà frequente a interiorizzare i successi, con tendenza a ridimensionare capacità e contributo personale anche davanti a riscontri positivi.");
        saveAreaInsights(id, "esposizione",
                "Dubbi e lacune sembrano generalmente compatibili con l'apprendimento, senza trasformarsi nella paura stabile di essere scoperto come inadeguato.",
                "Ruoli nuovi, valutazioni o persone considerate molto competenti possono attivare il timore di non meritare il posto o di mostrare limiti.",
                "Le risposte descrivono una paura frequente di essere smascherato come meno competente di quanto gli altri credano, con possibile difficoltà a chiedere chiarimenti o sentirti legittimato nel ruolo.");
        saveAreaInsights(id, "prestazione",
                "Sembri generalmente capace di prepararti e correggere gli errori senza richiedere una prestazione impeccabile per sentirti adeguato.",
                "Alcuni compiti visibili o importanti possono portarti a controllare molto, rimandare o investire più energie del necessario.",
                "Le risposte indicano pressione frequente verso prestazioni quasi perfette, con sovrapreparazione, controlli ripetuti o evitamento usati per proteggerti dal timore di fallire.");
        saveAreaInsights(id, "impatto",
                "Confronto e feedback sembrano generalmente lasciarti spazio per partecipare, presentare i risultati e cogliere opportunità compatibili con la tua esperienza.",
                "In alcuni contesti i dubbi possono rendere più difficile valorizzare feedback positivi, mostrarti o accettare opportunità prima di sentirti del tutto pronto.",
                "Le risposte mostrano un impatto frequente su partecipazione e opportunità, con confronti sfavorevoli, minimizzazione dei risultati e possibile rinuncia o sovraccarico.");
    }

    private void seedSelfSabotageInformationTest() {
        String id = "autosabotaggio";
        String version = "1.6";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Autosabotaggio e ostacoli agli obiettivi",
                "Autovalutazione informativa",
                "Esplora procrastinazione, evitamento e altri ostacoli ricorrenti tra intenzioni, scelte e obiettivi personalmente importanti.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo: “autosabotaggio” è un'espressione comune, non una diagnosi, e non misura volontà o disciplina. Rispondi pensando agli ultimi mesi e a obiettivi scelti davvero da te. Rimandare o abbandonare può essere adattivo quando un obiettivo è imposto, poco sicuro o incompatibile con le risorse disponibili.",
                version, false,
                "Frequenza complessiva degli ostacoli autoalimentati",
                "Frequenza degli ostacoli",
                true, 15).withSeo(
                "Test autosabotaggio online | Spazio Test",
                "Questionario informativo su procrastinazione, evitamento e ostacoli tra intenzioni e obiettivi. 24 domande, circa 6 minuti, senza registrazione.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e a obiettivi scelti da te, con quale frequenza ti è capitato?"));

        saveReference(id, "Self-defeating behavior patterns among normal individuals",
                "https://pubmed.ncbi.nlm.nih.gov/3043527/", 1);
        saveReference(id, "The nature of procrastination: a meta-analytic and theoretical review",
                "https://pubmed.ncbi.nlm.nih.gov/17201571/", 2);

        saveArea(id, "azione", "Avvio, pianificazione e procrastinazione", 1);
        saveArea(id, "protezione", "Paura della valutazione e auto-handicapping", 2);
        saveArea(id, "emozioni", "Emozioni difficili e sollievo immediato", 3);
        saveArea(id, "direzione", "Persistenza, flessibilità e scelte coerenti", 4);

        saveQuestions(id, List.of(
                q("azione", "Rimando l'inizio di attività importanti anche quando avrei tempo e so che il ritardo mi creerà difficoltà."),
                q("azione", "Aspetto di sentirmi pienamente pronto o motivato prima di compiere il primo passo verso un obiettivo."),
                qe("azione", "Mantengo gli obiettivi vaghi, senza tradurli in passi o tempi concreti, anche quando così è più difficile realizzarli.",
                        "penso “devo rimettermi in forma” senza decidere quale primo passo fare e quando."),
                q("azione", "Riempio il tempo con compiti secondari o urgenti per non affrontare quello che considero davvero prioritario."),
                q("azione", "Sottovaluto il tempo necessario e comincio soltanto quando la pressione è già elevata."),
                q("azione", "Non preparo in anticipo gli strumenti che so potrebbero aiutarmi a iniziare."),
                q("protezione", "Quando un risultato potrebbe essere giudicato, investo meno impegno di quanto potrei per non mettere davvero alla prova le mie capacità."),
                q("protezione", "Prima di una prova importante accumulo impegni o condizioni che potranno spiegare un eventuale risultato negativo."),
                q("protezione", "Evito feedback che potrebbero migliorare il risultato perché confrontarmi con le mie lacune mi mette a disagio."),
                q("protezione", "Non provo a cogliere un'opportunità realistica quando comporta il rischio visibile di un rifiuto o di un giudizio."),
                q("protezione", "Dichiaro in anticipo che un obiettivo non mi interessa molto o che andrà male, per proteggermi da un possibile insuccesso."),
                q("protezione", "Scelgo obiettivi troppo facili o quasi impossibili invece di una sfida realistica che permetterebbe di valutare il mio progresso."),
                q("emozioni", "Quando un compito suscita ansia, noia o frustrazione, passo rapidamente a un'attività che mi distrae."),
                qe("emozioni", "Scelgo un sollievo immediato anche quando prevedo che renderà più difficile ciò che conta per me in seguito.",
                        "uso il telefono per allontanare l'ansia anche sapendo che così ritardo il compito importante."),
                q("emozioni", "Dopo un errore, vergogna o autocritica occupano lo spazio che potrei usare per correggere o riprovare."),
                q("emozioni", "Rimando conversazioni scomode finché le conseguenze diventano più difficili da gestire."),
                q("emozioni", "Più un obiettivo è importante per me, più le emozioni che suscita mi portano a evitarlo."),
                q("emozioni", "Quando sono sotto pressione trascuro il riposo, anche se questo peggiora la mia capacità di proseguire."),
                q("direzione", "Inizio cambiamenti molto ambiziosi con grande slancio e li abbandono quando non riesco a sostenerne il ritmo."),
                qe("direzione", "Un'interruzione o un passo mancato diventa per me un motivo per considerare compromesso l'intero percorso.",
                        "dopo aver saltato un giorno considero fallito tutto il programma e smetto di seguirlo."),
                qe("direzione", "Continuo a usare una strategia che non funziona invece di modificarla.",
                        "mantengo lo stesso metodo di studio o lavoro anche quando i risultati mostrano che non mi aiuta."),
                q("direzione", "Abbandono obiettivi ancora realistici prima di aver dedicato loro un impegno abbastanza regolare da valutarli."),
                q("direzione", "Ripeto scelte che entrano prevedibilmente in conflitto con le mie priorità, anche dopo aver riconosciuto lo schema."),
                q("direzione", "Dopo una pausa faccio fatica a riprendere anche con un passo più piccolo.")));

        saveGlobal(id, "LOW", "I meccanismi di autosabotaggio esplorati sembrano poco presenti",
                "Nel complesso hai riconosciuto con poca frequenza gli ostacoli autoalimentati nelle quattro aree esplorate. Difficoltà di avvio, protezione dal giudizio, ricerca di sollievo immediato e rigidità nel percorso non formano, nelle tue risposte, un modello ampio e ricorrente.",
                "Sembri generalmente capace di trasformare intenzioni in passi sostenibili, attraversare il disagio e adattare il percorso quando serve. Questo non significa essere sempre produttivo: riposo, cambi di priorità e abbandono di obiettivi non più realistici possono essere forme sane di autoregolazione. Eventuali blocchi circoscritti possono dipendere dalle caratteristiche dell'obiettivo, dalle risorse disponibili o da ostacoli esterni e meritano una lettura concreta, non moralistica.");
        saveGlobal(id, "MIXED", "I meccanismi di autosabotaggio esplorati sembrano presenti in modo variabile",
                "Le risposte descrivono ostacoli presenti in alcune aree e più contenuti in altre. La continuità tra intenzioni e azioni sembra quindi cambiare con il tipo di obiettivo, le emozioni coinvolte e le condizioni in cui provi a procedere.",
                "Potresti avanzare con regolarità in molti ambiti ma bloccarti quando aumentano pressione, giudizio, incertezza o fatica. Nota quali passaggi interrompono il percorso, quale sollievo immediato ottieni e se strumenti, tempi o richieste dell'ambiente sono realistici. Individuare contesto e funzione è più utile dell'etichetta “autosabotaggio”, perché lo stesso comportamento può derivare da cause differenti.");
        saveGlobal(id, "FOCUSED", "I meccanismi di autosabotaggio esplorati sembrano più presenti in una o due aree",
                "Una o due aree risultano particolarmente frequenti, mentre negli altri aspetti sembra esserci maggiore equilibrio. La presenza complessiva dipende quindi soprattutto da uno specifico punto di interruzione tra obiettivi e azioni, non da difficoltà uniformi in ogni fase del percorso.",
                "Le schede sotto possono mostrare se il meccanismo prevalente riguarda avvio, protezione dal giudizio, sollievo emotivo oppure flessibilità nel mantenere e riprendere il percorso. Osserva antecedenti, conseguenze e condizioni in cui riesci invece a procedere, così da identificare supporti concreti senza trasformare il comportamento in un giudizio su di te. Non attribuisce intenzioni e va letto insieme a risorse disponibili, salute, carico reale e caratteristiche dell'ambiente.");
        saveGlobal(id, "BROAD", "I meccanismi di autosabotaggio esplorati sembrano frequentemente presenti in più aree",
                "Le risposte indicano schemi frequenti in almeno tre aree, con una distanza ricorrente tra ciò che per te conta e le azioni che riesci a sostenere. Avvio, gestione del giudizio e delle emozioni e capacità di adattare il percorso sembrano quindi ostacolarsi a vicenda anziché costituire episodi isolati.",
                "Procrastinazione, protezione dal giudizio, sollievo immediato e difficoltà a riprendere possono rinforzarsi senza essere scelte consapevoli. Se il costo riguarda più ambiti o genera forte autocritica, un confronto professionale può aiutare a comprenderne funzione, sequenza e contesto. Il risultato resta informativo e non diagnostico: non distingue da solo abitudini modificabili, ostacoli esterni, condizioni cliniche o difficoltà esecutive e non misura la tua forza di volontà.");

        saveAreaInsights(id, "azione",
                "Sembri generalmente capace di rendere concreti gli obiettivi e iniziare senza aspettare condizioni perfette, usando supporti quando servono.",
                "Alcuni compiti possono restare vaghi o slittare finché urgenza e pressione rendono più difficile affrontarli con calma.",
                "Le risposte indicano difficoltà frequenti nell'avvio e nella pianificazione, con rinvii, priorità secondarie o supporti non predisposti che aumentano pressione e costi.");
        saveAreaInsights(id, "protezione",
                "Valutazione e possibilità di fallire sembrano generalmente compatibili con un impegno realistico, la richiesta di feedback e l'accesso a opportunità.",
                "Quando un risultato tocca molto l'immagine che hai di te, potresti evitare esposizione o lasciare qualche ostacolo che renda meno diretto il giudizio sulle tue capacità.",
                "Le risposte descrivono un auto-handicapping frequente: riduzione dell'impegno, ostacoli o rinunce possono proteggere temporaneamente dal giudizio, limitando però apprendimento e opportunità.");
        saveAreaInsights(id, "emozioni",
                "Sembri generalmente capace di tollerare il disagio legato ai compiti senza sacrificare sistematicamente ciò che conta per ottenere sollievo immediato.",
                "Ansia, noia, vergogna o frustrazione possono talvolta spostarti verso distrazione e rinvio, soprattutto con obiettivi molto significativi.",
                "Le risposte indicano che il sollievo emotivo immediato prevale spesso sulle conseguenze future, alimentando evitamento, autocritica o trascuratezza delle risorse necessarie a proseguire.");
        saveAreaInsights(id, "direzione",
                "Sembri generalmente capace di mantenere un ritmo sostenibile, riprendere dopo le pause e modificare strategia o obiettivo quando le condizioni cambiano.",
                "Interruzioni, slancio iniziale o strategie poco efficaci possono rendere discontinuo il percorso, pur lasciando spazio a una ripresa.",
                "Le risposte mostrano una difficoltà frequente nel mantenere o adattare il percorso, con cicli di slancio e abbandono, rigidità o scelte ripetute poco coerenti con le priorità dichiarate.");
    }

    private void seedBorderlineTraitsInformationTest() {
        String id = "tratti-borderline-adulti";
        String version = "1.3";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Tratti associati al disturbo borderline di personalità",
                "Autovalutazione informativa",
                "Esplora esperienze recenti legate a emozioni, relazioni, immagine di sé, impulsività e reazioni sotto stress.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e non validato: non può confermare, escludere o stimare un disturbo borderline di personalità. Rispondi pensando agli ultimi tre mesi; esperienze simili possono avere spiegazioni alternative. Non valuta autolesionismo o pensieri suicidari: se pensi di farti del male o c'è un pericolo immediato, chiama il 112 o vai al Pronto Soccorso.",
                version, false,
                "Frequenza complessiva delle esperienze esplorate",
                "Frequenza delle esperienze",
                true, 16).withSeo(
                "Test sui tratti borderline nell'adulto | Spazio Test",
                "Questionario informativo su emozioni, relazioni, immagine di sé e reazioni sotto stress. 24 domande, circa 6 minuti, senza registrazione.")
                .withResponseInstruction("Pensando agli ultimi tre mesi, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "The Italian Version of the Borderline Personality Disorder Severity Index IV — di Giacomo e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/28604275/", 1);
        saveReference(id, "Clinical descriptions and diagnostic requirements for ICD-11 — WHO",
                "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1", 2);
        saveReference(id, "Percorsi di cura per i disturbi gravi di personalità — Ministero della Salute",
                "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_2461_allegato.pdf", 3);
        saveReference(id, "Diagnosi e trattamento del disturbo borderline di personalità — ISS, linea guida in produzione",
                "https://www.iss.it/-/diagnosi-trattamento-disturbo-borderline-personalit%C3%A0_in-prog", 4);

        saveArea(id, "emozioni", "Intensità emotiva e ritorno all'equilibrio", 1);
        saveArea(id, "relazioni", "Relazioni e sensibilità alla distanza", 2);
        saveArea(id, "identita", "Identità, immagine di sé e senso di vuoto", 3);
        saveArea(id, "impulsi", "Impulsività, rabbia e reazioni allo stress", 4);

        saveQuestions(id, List.of(
                q("emozioni", "Le mie emozioni cambiano rapidamente nell'arco della stessa giornata."),
                q("emozioni", "Una reazione emotiva intensa impiega molto tempo ad attenuarsi."),
                q("emozioni", "Durante un disaccordo, la mia reazione emotiva diventa molto intensa."),
                q("emozioni", "Dopo essermi sentito ferito, fatico a ritrovare un equilibrio emotivo."),
                q("emozioni", "Il mio umore cambia in base a ciò che accade nelle relazioni importanti."),
                qe("emozioni", "Durante un'emozione intensa, fatico a considerare informazioni diverse da ciò che sento.",
                        "durante un conflitto non riesco a tenere presenti parole rassicuranti o spiegazioni alternative."),
                q("relazioni", "Un ritardo nella risposta di una persona importante mi fa temere che si stia allontanando."),
                q("relazioni", "Cerco rassicurazioni ripetute quando percepisco distanza in una relazione."),
                q("relazioni", "Passo rapidamente dal sentirmi molto vicino a una persona al sentirmi profondamente deluso da lei."),
                q("relazioni", "Un cambiamento nel tono di una persona importante mi fa dubitare della stabilità del rapporto."),
                q("relazioni", "Quando temo un allontanamento, aumento molto i tentativi di contatto."),
                q("relazioni", "Un conflitto in una relazione importante occupa a lungo i miei pensieri."),
                qe("identita", "Il modo in cui descrivo chi sono cambia molto a seconda della situazione.",
                        "con persone diverse descrivo valori, gusti o qualità personali in modi molto differenti."),
                q("identita", "I miei obiettivi personali cambiano bruscamente da un periodo all'altro."),
                q("identita", "Provo un senso di vuoto anche in giornate che considero tranquille."),
                qe("identita", "Fatico a riconoscere preferenze che sento davvero mie.",
                        "lascio scegliere gli altri e poi non riesco a dire che cosa avrei preferito io."),
                q("identita", "Il giudizio di una persona importante cambia rapidamente il valore che attribuisco a me."),
                q("identita", "Mi sento privo di una direzione personale riconoscibile."),
                q("impulsi", "Durante emozioni intense, agisco prima di considerare le conseguenze."),
                q("impulsi", "Quando sono molto agitato, prendo decisioni importanti d'impulso."),
                q("impulsi", "Quando un impulso è forte, fatico a rimandare l'azione anche per poco."),
                q("impulsi", "La mia rabbia aumenta rapidamente durante un conflitto."),
                q("impulsi", "Sotto forte stress, interpreto le intenzioni altrui come ostili."),
                qe("impulsi", "Sotto forte stress, mi sento distaccato da ciò che accade intorno a me.",
                        "la situazione mi sembra irreale o come se la stessi osservando dall'esterno.")));

        saveGlobal(id, "LOW", "Le esperienze associate ai tratti borderline sembrano poco presenti",
                "Nelle risposte, le esperienze esplorate risultano poco frequenti in tutte e quattro le aree. Non emerge quindi una distribuzione ampia di cambiamenti emotivi, sensibilità relazionale, instabilità dell'immagine di sé o reazioni impulsive e sotto stress.",
                "Questo andamento descrive soltanto gli ultimi tre mesi e non esclude difficoltà circoscritte, recenti o non incluse nelle domande. Può essere utile osservare se alcune esperienze cambiano in particolari relazioni, durante periodi di stress o quando incidono sul funzionamento quotidiano. Il risultato non è una diagnosi e non conferma né esclude un disturbo borderline di personalità. Il questionario non valuta autolesionismo, pensieri suicidari o situazioni di pericolo: se pensi di farti del male o c'è un pericolo immediato, chiama il 112 o raggiungi il Pronto Soccorso più vicino.");
        saveGlobal(id, "MIXED", "Le esperienze associate ai tratti borderline sembrano presenti in modo variabile",
                "Le risposte descrivono esperienze presenti con frequenza diversa tra le quattro aree, senza aree che raggiungano il livello editoriale più alto. Il quadro può quindi cambiare in base al tipo di relazione, all'attivazione emotiva, allo stress e al periodo considerato.",
                "Le schede d'area aiutano a distinguere dove le esperienze sono più presenti senza trasformare piccole differenze in una classifica personale. Osserva situazioni, durata, conseguenze e condizioni in cui riesci invece a ritrovare equilibrio; stress, trauma, ansia, umore, ADHD, sostanze e contesti relazionali possono offrire spiegazioni alternative o concomitanti. Il risultato non è una diagnosi e le soglie usate sono esclusivamente editoriali. Il questionario non valuta autolesionismo, pensieri suicidari o situazioni di pericolo: se pensi di farti del male o c'è un pericolo immediato, chiama il 112 o raggiungi il Pronto Soccorso più vicino.");
        saveGlobal(id, "FOCUSED", "Le esperienze associate ai tratti borderline sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo è quindi concentrato su aspetti specifici e non descrive un andamento uniforme dell'intero funzionamento.",
                "Consulta le schede sotto per capire se emergono soprattutto intensità emotiva, sensibilità alla distanza, immagine di sé oppure impulsività e reazioni allo stress. Nota da quanto tempo accade, in quali contesti, quale interferenza produce e quali risorse aiutano, tenendo presenti anche spiegazioni alternative o concomitanti. Il risultato non è una diagnosi; una o due aree frequenti possono essere approfondite con un professionista se causano sofferenza o limitazioni. Il questionario non valuta autolesionismo, pensieri suicidari o situazioni di pericolo: se pensi di farti del male o c'è un pericolo immediato, chiama il 112 o raggiungi il Pronto Soccorso più vicino.");
        saveGlobal(id, "BROAD", "Le esperienze associate ai tratti borderline sembrano frequentemente presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree esplorate. Cambiamenti emotivi, dinamiche relazionali, immagine di sé e reazioni impulsive o sotto stress possono quindi presentarsi in una distribuzione ampia nel periodo considerato.",
                "Questo profilo invita a osservare ampiezza, persistenza e interferenza concreta, senza interpretare le barre come una misura di gravità. Se le esperienze durano nel tempo, compaiono in più contesti o incidono su relazioni, lavoro, studio o benessere, un confronto con uno psicologo, psicoterapeuta o medico può aiutare a valutarle insieme alla storia personale e alle possibili alternative. Il risultato non è una diagnosi e non stima la presenza di un disturbo borderline di personalità. Il questionario non valuta autolesionismo, pensieri suicidari o situazioni di pericolo: se pensi di farti del male o c'è un pericolo immediato, chiama il 112 o raggiungi il Pronto Soccorso più vicino.");

        saveAreaInsights(id, "emozioni",
                "Le risposte descrivono cambiamenti emotivi intensi o prolungati poco frequenti nel periodo considerato. Questo non esclude reazioni circoscritte in situazioni particolarmente significative.",
                "In alcune situazioni le emozioni possono cambiare rapidamente o richiedere tempo per attenuarsi. Osserva quali eventi le attivano e che cosa facilita il ritorno all'equilibrio.",
                "Le risposte descrivono frequenti cambiamenti emotivi, reazioni intense o difficoltà nel ritorno all'equilibrio. È utile osservare durata, contesti, conseguenze e strategie che aiutano senza attribuire automaticamente queste esperienze a una diagnosi.");
        saveAreaInsights(id, "relazioni",
                "Timore di distanza, ricerca di rassicurazione e persistenza dei conflitti risultano poco frequenti nelle risposte. Una singola relazione o un periodo recente possono comunque avere un andamento diverso.",
                "Alcuni segnali di distanza o conflitto possono attivare dubbi sul legame e bisogno di rassicurazione. Considera se accade con persone o situazioni specifiche e come cambia quando la comunicazione è più chiara.",
                "Le risposte indicano una frequente sensibilità ai segnali di distanza, con rassicurazioni, aumento del contatto o oscillazioni nella percezione del legame. Il contesto e la sicurezza reale della relazione sono essenziali per comprendere queste esperienze.");
        saveAreaInsights(id, "identita",
                "Immagine di sé, preferenze, obiettivi e direzione personale appaiono generalmente stabili nel periodo considerato. Eventuali dubbi circoscritti possono essere compatibili con transizioni e cambiamenti normali.",
                "In alcuni momenti possono emergere vuoto, incertezza sulle preferenze o cambiamenti nel modo di valutarti. Osserva se dipendono soprattutto dal contesto, dal giudizio altrui o da una fase di transizione.",
                "Le risposte descrivono frequenti cambiamenti nell'immagine di sé, negli obiettivi o nel senso di direzione, oppure un ricorrente senso di vuoto. Queste esperienze possono avere significati diversi e vanno comprese nel tempo e nel contesto.");
        saveAreaInsights(id, "impulsi",
                "Azioni impulsive, incremento rapido della rabbia e reazioni di distacco o ostilità sotto stress risultano poco frequenti. Il questionario non valuta comunque tutte le possibili reazioni nelle situazioni critiche.",
                "In alcuni momenti di forte attivazione può essere più difficile rimandare un impulso, valutare conseguenze o interpretare con calma ciò che accade. Nota segnali iniziali, contesti e strategie che creano tempo prima di agire.",
                "Le risposte indicano frequenti difficoltà nel rallentare l'azione, un rapido aumento della rabbia o particolari reazioni percettive sotto forte stress. Poiché l'area riunisce fenomeni diversi, è importante distinguere quali esperienze sono presenti e quale interferenza producono.");
    }

    private void seedFearOfAbandonmentInformationTest() {
        String id = "paura-abbandono";
        String version = "1.3";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Paura dell'abbandono",
                "Autovalutazione informativa",
                "Esplora come vivi segnali di distanza, bisogno di rassicurazione, separazioni temporanee e confini nelle relazioni importanti.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo: non formula diagnosi, non classifica uno stile di attaccamento e non valuta la qualità reale delle relazioni. Rispondi pensando agli ultimi tre mesi e alle relazioni per te importanti. La paura di perdere un legame non giustifica controllo, coercizione o violenza: nelle emergenze chiama il 112; il 1522 aiuta gratuitamente le donne vittime di violenza e stalking.",
                version, false,
                "Frequenza complessiva delle esperienze esplorate",
                "Frequenza delle esperienze",
                true, 17).withSeo(
                "Paura dell'abbandono: test informativo | Spazio Test",
                "Questionario informativo sulla paura dell'abbandono nelle relazioni adulte. 24 domande, circa 6 minuti, senza registrazione.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e alle relazioni per te importanti, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "Italian Validation of the Adult Attachment Scale-Revised — Troisi, Parola e Margherita",
                "https://pubmed.ncbi.nlm.nih.gov/36407970/", 1);
        saveReference(id, "Psychometric properties of the Italian ECR-12 — Brugnera e colleghi",
                "https://pmc.ncbi.nlm.nih.gov/articles/PMC7453162/", 2);
        saveReference(id, "Separation anxiety in a community sample of Italian emerging adults — Iannattone e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/33937113/", 3);
        saveReference(id, "Attachment Theory and Affect Regulation — Mikulincer, Shaver e Pereg",
                "https://doi.org/10.1023/A:1024515519160", 4);

        saveArea(id, "segnali", "Sensibilità ai segnali di distanza", 1);
        saveArea(id, "rassicurazione", "Ricerca di rassicurazione e vicinanza", 2);
        saveArea(id, "distanza", "Pensieri ed emozioni durante la distanza", 3);
        saveArea(id, "confini", "Autonomia e confini quando si teme la perdita", 4);

        saveQuestions(id, List.of(
                q("segnali", "Dopo un ritardo nella risposta di una persona importante, penso che voglia allontanarsi."),
                q("segnali", "Un cambiamento nel tono di una persona importante mi sembra un segnale che il legame sia in pericolo."),
                q("segnali", "Durante un disaccordo, temo che la relazione possa finire."),
                q("segnali", "Quando una persona importante chiede spazio, penso che il suo affetto sia diminuito."),
                q("segnali", "Dopo che una persona importante annulla un programma, dubito del suo interesse."),
                qe("segnali", "Interpreto una minore disponibilità temporanea come segnale di un possibile abbandono.",
                        "una giornata molto impegnata riduce i messaggi e la leggo come possibile perdita del legame."),
                q("rassicurazione", "Chiedo conferme ripetute sull'affetto che una persona importante prova per me."),
                q("rassicurazione", "Controllo spesso se una persona importante ha letto i miei messaggi."),
                q("rassicurazione", "Aumento i tentativi di contatto quando percepisco distanza."),
                q("rassicurazione", "Cerco di sapere con precisione quando rivedrò una persona importante."),
                q("rassicurazione", "Fatico a lasciare spazio a una persona importante quando chiede tempo per sé."),
                q("rassicurazione", "Dopo una rassicurazione sul legame, il dubbio ritorna in breve tempo."),
                q("distanza", "Durante una separazione temporanea, penso a lungo alla possibilità di perdere il legame."),
                q("distanza", "Nei periodi in cui non posso contattare una persona importante, provo una forte agitazione."),
                q("distanza", "La possibilità che una relazione finisca occupa a lungo i miei pensieri."),
                q("distanza", "Prima di una separazione prevista, anticipo mentalmente scenari di rottura."),
                q("distanza", "Durante la distanza da una persona importante, fatico a concentrarmi sulle attività quotidiane."),
                q("distanza", "Dopo un saluto o una partenza, impiego molto tempo a ritrovare calma."),
                q("confini", "Trattengo un disaccordo quando temo che possa allontanare una persona importante."),
                q("confini", "Quando temo di perdere un legame, accetto richieste contrarie ai miei limiti."),
                q("confini", "Cambio programmi importanti quando penso che una persona potrebbe allontanarsi."),
                qe("confini", "Ritiro un confine quando una persona importante reagisce prendendo le distanze.",
                        "dopo aver detto di no, cambio risposta se la persona smette di scrivermi o diventa fredda."),
                q("confini", "Rinuncio a esprimere un bisogno quando temo che la relazione possa essere messa in discussione."),
                q("confini", "Quando temo che la distanza diventi definitiva, ristabilisco subito il contatto.")));

        saveGlobal(id, "LOW", "La paura dell'abbandono sembra poco presente",
                "Nelle risposte, le esperienze collegate al timore di perdere un legame risultano poco frequenti in tutte e quattro le aree. Segnali di distanza, richieste di rassicurazione, separazioni temporanee e scelte sui confini non formano quindi un andamento diffuso nel periodo considerato.",
                "Questo andamento non esclude episodi circoscritti, una relazione con caratteristiche diverse o reazioni comprensibili a segnali reali. Può essere utile osservare eventuali cambiamenti nel tempo, il contesto in cui compaiono e le conseguenze sul benessere e sulle relazioni. Il risultato non diagnostica una condizione e non classifica il tuo stile di attaccamento. La paura di perdere un legame non giustifica né rende accettabili controllo, coercizione o violenza, subiti o agiti: in un pericolo immediato chiama il 112; il 1522 offre supporto gratuito alle donne vittime di violenza e stalking.");
        saveGlobal(id, "MIXED", "La paura dell'abbandono sembra presente in modo variabile",
                "Le risposte descrivono una frequenza variabile tra le quattro aree, senza che una di esse raggiunga il livello editoriale più alto. Il timore può quindi comparire in alcuni passaggi o relazioni e restare più contenuto in altri.",
                "Le schede d'area aiutano a distinguere se il dubbio emerge soprattutto davanti a segnali ambigui, nella ricerca di rassicurazione, durante la distanza o nelle scelte sui confini. Confronta fatti osservabili e interpretazioni e nota se il quadro cambia dopo perdite, tradimenti, stress o in relazioni realmente incoerenti, perché associazioni di gruppo non spiegano il singolo caso. Il risultato non diagnostica una condizione e non classifica il tuo stile di attaccamento; le soglie sono esclusivamente editoriali. La paura di perdere un legame non giustifica né rende accettabili controllo, coercizione o violenza, subiti o agiti: in un pericolo immediato chiama il 112; il 1522 offre supporto gratuito alle donne vittime di violenza e stalking.");
        saveGlobal(id, "FOCUSED", "La paura dell'abbandono sembra più presente in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo è quindi concentrato su modalità specifiche e non descrive allo stesso modo tutte le relazioni o tutti gli aspetti esplorati.",
                "Consulta le schede sotto per riconoscere quali passaggi emergono e in quali situazioni svolgono una funzione di protezione o producono conseguenze indesiderate. Osserva persistenza, interferenza, segnali reali, risorse disponibili e ciò che accade dopo una rassicurazione o una separazione; se la sofferenza è rilevante, un professionista può aiutare a ricostruire il contesto senza ridurlo a un'etichetta. Il risultato non diagnostica una condizione e non classifica il tuo stile di attaccamento. La paura di perdere un legame non giustifica né rende accettabili controllo, coercizione o violenza, subiti o agiti: in un pericolo immediato chiama il 112; il 1522 offre supporto gratuito alle donne vittime di violenza e stalking.");
        saveGlobal(id, "BROAD", "La paura dell'abbandono sembra frequentemente presente in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree esplorate. Nel periodo considerato, sensibilità ai segnali, rassicurazione, vissuti della distanza e scelte su autonomia e confini possono quindi presentarsi con una distribuzione ampia.",
                "Questo profilo invita a considerare ampiezza, persistenza e interferenza concreta, senza leggere le barre come una misura di gravità. Segnali reali, perdite recenti, relazioni incoerenti, stress, lutto, ansia o umore depresso possono offrire contesti alternativi o concomitanti; se le esperienze incidono sulla vita quotidiana, un confronto professionale può aiutare a comprenderle insieme alla storia personale. Il risultato non diagnostica una condizione e non classifica il tuo stile di attaccamento. La paura di perdere un legame non giustifica né rende accettabili controllo, coercizione o violenza, subiti o agiti: in un pericolo immediato chiama il 112; il 1522 offre supporto gratuito alle donne vittime di violenza e stalking.");

        saveAreaInsights(id, "segnali",
                "Ritardi, cambiamenti di tono, disaccordi o richieste di spazio vengono raramente interpretati come segnali di una perdita imminente. Questo non esclude reazioni a eventi specifici o a segnali reali in una particolare relazione.",
                "Alcuni segnali di distanza possono attivare dubbi sul legame, mentre in altri momenti restano compatibili con spiegazioni diverse. Osserva quali fatti precedono il dubbio, quanto dura e se si ripete nelle stesse relazioni o situazioni.",
                "Le risposte descrivono una frequente tendenza a leggere segnali ambigui o temporanei come possibile abbandono. È importante distinguere interpretazioni e fatti osservabili, considerando anche se la relazione presenta davvero incoerenza, svalutazione o insicurezza.");
        saveAreaInsights(id, "rassicurazione",
                "Ricerca ripetuta di conferme, controllo dei messaggi e aumento del contatto risultano poco frequenti. Sembri generalmente in grado di cercare vicinanza lasciando anche spazio all'altra persona.",
                "In alcuni momenti conferme, prevedibilità o maggiore contatto possono diventare particolarmente importanti. Nota quanto dura il sollievo, se la richiesta è condivisa e come cambia quando bisogni e tempi vengono comunicati con chiarezza.",
                "Le risposte indicano una frequente ricerca di rassicurazione o vicinanza, con dubbi che possono tornare rapidamente. Osserva l'effetto sul tuo benessere, sul consenso e sullo spazio reciproco, senza attribuire automaticamente intenzioni all'altra persona.");
        saveAreaInsights(id, "distanza",
                "Separazioni temporanee o periodi senza contatto sono raramente accompagnati da preoccupazione prolungata, forte agitazione o difficoltà a ritrovare calma. Una perdita recente o una situazione specifica possono comunque avere un andamento diverso.",
                "In alcune separazioni possono emergere pensieri persistenti, agitazione o minore concentrazione. Considera durata, prevedibilità, significato del legame e attività o relazioni che aiutano a mantenere continuità durante la distanza.",
                "Le risposte descrivono frequenti pensieri ed emozioni difficili durante separazioni reali o previste. Nota quanto occupano la giornata, quali contesti li intensificano e quali risorse favoriscono il ritorno alla calma, senza equipararli a una diagnosi di ansia di separazione.");
        saveAreaInsights(id, "confini",
                "Il timore di perdere un legame raramente porta a trattenere disaccordi, cambiare programmi o rinunciare a bisogni e limiti. Questo andamento non stabilisce comunque se ogni relazione sia sicura o equilibrata.",
                "In alcune situazioni il timore della distanza può rendere più difficile esprimere un bisogno o mantenere un confine. Osserva quali conseguenze temi, quali scelte restano davvero libere e se puoi chiedere supporto senza isolarti.",
                "Le risposte indicano frequenti cambiamenti di programmi, bisogni o confini per evitare una possibile perdita. Sicurezza e consenso hanno priorità sul mantenimento del legame: paura, pressione, controllo o minacce meritano attenzione indipendentemente dal risultato del test.");
    }

    private void seedFomoInformationTest() {
        String id = "fomo";
        String version = "1.2";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "FOMO (Fear of Missing Out)",
                "Autovalutazione informativa",
                "Esplora la preoccupazione di perdere esperienze, il confronto con alternative e il bisogno di restare aggiornati.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo: la FOMO può comparire online e fuori dai social, ma non è una diagnosi. Rispondi pensando all'ultimo mese; il risultato non dimostra un uso problematico di social, Internet o smartphone. Se queste esperienze incidono su sonno, concentrazione, attività o relazioni, puoi parlarne con un professionista qualificato.",
                version, false,
                "Frequenza complessiva delle esperienze FOMO",
                "Frequenza delle esperienze",
                true, 18).withSeo(
                "Test FOMO: paura di perdersi qualcosa | Spazio Test",
                "Questionario informativo sulla FOMO, il confronto con le esperienze altrui e il bisogno di restare aggiornati. 24 domande, circa 6 minuti.")
                .withResponseInstruction("Pensando all'ultimo mese, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "Italian version of the Fear of Missing Out Scale — Casale e Fioravanti",
                "https://pubmed.ncbi.nlm.nih.gov/31704432/", 1);
        saveReference(id, "Italian version of the Online Fear of Missing Out — Sommantico e colleghi",
                "https://doi.org/10.1016/j.chbr.2024.100374", 2);
        saveReference(id, "Motivational, emotional, and behavioral correlates of fear of missing out — Przybylski e colleghi",
                "https://doi.org/10.1016/j.chb.2013.02.014", 3);
        saveReference(id, "FoMO, digital technology use, and psychological well-being: a scoping review — Groenestein e colleghi",
                "https://doi.org/10.1371/journal.pone.0308643", 4);

        saveArea(id, "inclusione", "Inclusione e appartenenza percepita", 1);
        saveArea(id, "confronto", "Confronto con esperienze alternative", 2);
        saveArea(id, "connessione", "Bisogno di restare aggiornati e connessi", 3);
        saveArea(id, "interferenza", "Interferenza su attenzione e scelte", 4);

        saveQuestions(id, List.of(
                q("inclusione", "Quando scopro che persone importanti hanno condiviso un'esperienza senza di me, mi sento escluso."),
                q("inclusione", "Quando resto fuori da un invito rivolto al mio gruppo, temo che il mio posto sia cambiato."),
                q("inclusione", "Se non posso partecipare a un incontro, temo di perdere vicinanza con chi è presente."),
                q("inclusione", "Quando vedo persone a me vicine insieme in mia assenza, dubito di essere ancora parte del gruppo."),
                q("inclusione", "Quando il gruppo discute un argomento che conosco poco, temo di restare ai margini."),
                q("inclusione", "Sapere che un gruppo si è incontrato senza di me mi fa dubitare della mia importanza per quelle persone."),
                q("confronto", "Penso che le esperienze degli altri siano più appaganti di ciò che sto facendo."),
                q("confronto", "Quando vedo un'attività a cui non partecipo, immagino che sia più interessante della mia."),
                q("confronto", "Dopo aver visto cosa fanno gli altri, considero meno soddisfacente la mia giornata."),
                q("confronto", "Penso di aver scelto l'attività sbagliata quando scopro alternative che sembrano migliori."),
                q("confronto", "Mi preoccupa che gli altri stiano vivendo più occasioni significative di me."),
                q("confronto", "Mentre vivo un'esperienza, penso che altrove potrebbe esserci qualcosa di migliore."),
                q("connessione", "Controllo gli aggiornamenti per sapere cosa stanno facendo le persone che conosco."),
                q("connessione", "Durante un periodo senza accesso ai social, penso a ciò che potrei perdermi."),
                q("connessione", "Tengo attive le notifiche per essere informato subito su ciò che accade."),
                q("connessione", "Torno a controllare gli aggiornamenti anche se li ho appena consultati."),
                q("connessione", "Mi sento inquieto quando per un po' non so cosa stanno facendo gli altri."),
                q("connessione", "Cerco informazioni su attività in corso per capire se sto perdendo qualcosa."),
                q("interferenza", "Interrompo ciò che sto facendo per verificare se ci sono novità."),
                q("interferenza", "Rimando il momento di dormire per restare aggiornato."),
                q("interferenza", "Durante un compito, il pensiero di perdermi qualcosa sposta la mia attenzione."),
                q("interferenza", "Cambio programma quando scopro un'attività che sembra più interessante."),
                q("interferenza", "Accetto un invito principalmente per evitare di perdermi un'esperienza."),
                q("interferenza", "Continuo a seguire aggiornamenti anche quando vorrei dedicare tempo ad altro.")));

        saveGlobal(id, "LOW", "Le esperienze di FOMO sembrano poco presenti",
                "Nelle risposte, le esperienze collegate alla FOMO risultano poco frequenti in tutte e quattro le aree. Preoccupazione per l'inclusione, confronto con alternative, bisogno di aggiornamenti e interferenza sulle scelte non formano quindi un andamento diffuso nell'ultimo mese.",
                "Questo andamento non esclude episodi circoscritti, cambiamenti recenti o situazioni di esclusione realmente vissute. Può essere utile osservare se le risposte cambiano in specifici gruppi, periodi o piattaforme e se alcune occasioni assumono un significato particolare. Il risultato non diagnostica una condizione e non dimostra un uso problematico di social o smartphone. Se queste esperienze incidono in modo rilevante su sonno, concentrazione, attività o relazioni, puoi parlarne con uno psicologo, psicoterapeuta o medico qualificato.");
        saveGlobal(id, "MIXED", "Le esperienze di FOMO sembrano presenti in modo variabile",
                "Le risposte descrivono una frequenza variabile tra le quattro aree, senza che una di esse raggiunga il livello editoriale più alto. La preoccupazione può quindi comparire in alcune situazioni o modalità e restare più contenuta in altre.",
                "Le schede d'area aiutano a distinguere se emergono soprattutto significato sociale dell'assenza, confronto con alternative, bisogno di connessione o conseguenze sulle scelte. Nota quali contesti, persone, orari o tipi di aggiornamento precedono l'esperienza e considera anche transizioni, isolamento reale, stress o un periodo insolitamente ricco di occasioni. Il risultato non diagnostica una condizione e non dimostra un uso problematico di social o smartphone; le soglie sono esclusivamente editoriali. Se queste esperienze incidono in modo rilevante su sonno, concentrazione, attività o relazioni, puoi parlarne con uno psicologo, psicoterapeuta o medico qualificato.");
        saveGlobal(id, "FOCUSED", "Le esperienze di FOMO sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo è quindi concentrato su modalità specifiche e non descrive allo stesso modo il tuo rapporto con ogni gruppo, attività o tecnologia.",
                "Consulta le schede sotto per riconoscere se l'area emergente riguarda appartenenza, confronto, connessione oppure attenzione e scelte. Osserva che cosa accade prima e dopo, quanto dura l'eventuale sollievo ottenuto controllando gli aggiornamenti e quali contesti permettono invece di restare nella scelta presente. Il risultato non diagnostica una condizione e non dimostra un uso problematico di social o smartphone. Se queste esperienze incidono in modo rilevante su sonno, concentrazione, attività o relazioni, puoi parlarne con uno psicologo, psicoterapeuta o medico qualificato.");
        saveGlobal(id, "BROAD", "Le esperienze di FOMO sembrano frequentemente presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree esplorate. Nell'ultimo mese, inclusione, confronto, bisogno di aggiornamenti e interferenza possono quindi essersi presentati con una distribuzione ampia.",
                "Questo profilo invita a considerare ampiezza, persistenza e interferenza concreta senza leggere le barre come una misura di gravità. I social possono rendere più visibili le alternative, ma non sono una causa necessaria o sufficiente; anche eventi, relazioni, transizioni, solitudine o stress possono contribuire al contesto. Il risultato non diagnostica una condizione e non dimostra un uso problematico di social o smartphone. Se queste esperienze incidono in modo rilevante su sonno, concentrazione, attività o relazioni, puoi parlarne con uno psicologo, psicoterapeuta o medico qualificato.");

        saveAreaInsights(id, "inclusione",
                "Esperienze non condivise, inviti mancati o conversazioni del gruppo vengono raramente accompagnati da dubbi sulla tua appartenenza. Questo non esclude situazioni circoscritte o un'esclusione realmente presente.",
                "In alcune situazioni l'assenza da un'esperienza può attivare dubbi sul tuo posto o sulla vicinanza con gli altri. Osserva quali fatti sono presenti, con quali gruppi accade e come cambia dopo un contatto diretto.",
                "Le risposte descrivono frequenti dubbi su inclusione, vicinanza o importanza quando un'esperienza avviene senza di te. È utile distinguere il timore dalla presenza di segnali concreti e considerare la qualità reale delle relazioni coinvolte.");
        saveAreaInsights(id, "confronto",
                "Le esperienze altrui o le alternative disponibili raramente rendono meno soddisfacente ciò che stai vivendo. Singoli momenti di confronto possono comunque comparire senza definire un andamento stabile.",
                "In alcuni momenti ciò che fanno gli altri o un'alternativa non scelta può apparire migliore dell'esperienza presente. Nota quali informazioni alimentano il confronto e se la valutazione cambia quando conosci meglio il contesto.",
                "Le risposte indicano un frequente confronto sfavorevole tra ciò che vivi e le esperienze o alternative percepite. Osserva quanto le rappresentazioni visibili siano complete e come il confronto influisce sulla possibilità di riconoscere valore alla scelta presente.");
        saveAreaInsights(id, "connessione",
                "Controlli, notifiche e momenti senza aggiornamenti risultano raramente accompagnati dal bisogno di sapere subito cosa accade. Questo dato non misura il tempo trascorso online né la qualità delle abitudini digitali.",
                "In alcune situazioni restare aggiornato o controllare nuovamente può diventare particolarmente importante. Nota orari, piattaforme, persone e durata dell'inquietudine, distinguendo una scelta intenzionale da un automatismo.",
                "Le risposte descrivono un frequente bisogno di aggiornamenti o connessione e pensieri su ciò che potresti perderti. Non dimostra una dipendenza tecnologica: sono rilevanti contesto, possibilità di interrompere e conseguenze concrete.");
        saveAreaInsights(id, "interferenza",
                "Il timore di perdere esperienze raramente interrompe attività, sonno o programmi già scelti. Questo non esclude singole decisioni ragionevoli di cambiare piano quando emerge un'occasione importante.",
                "In alcuni momenti aggiornamenti e alternative possono spostare attenzione o modificare una scelta. Osserva se il cambiamento è intenzionale e soddisfacente oppure lascia stanchezza, dispersione o distanza dalle tue priorità.",
                "Le risposte indicano frequenti interruzioni o cambiamenti di attenzione, sonno e programmi collegati al timore di perdere qualcosa. È utile osservare persistenza, libertà della scelta e impatto quotidiano senza trasformare la frequenza in un'etichetta clinica.");
    }

    private void seedLinguisticIntelligenceInformationTest() {
        String id = "intelligenza-linguistica";
        String version = "1.2";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Intelligenza linguistica",
                "Autovalutazione informativa",
                "Esplora come percepisci e usi comprensione, espressione orale, scrittura e flessibilità linguistica.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e riprende la cornice di Howard Gardner, ma non misura un'intelligenza indipendente, il QI o una competenza linguistica oggettiva. Rispondi pensando agli ultimi tre mesi e alle occasioni disponibili. Il risultato non certifica un talento o un limite e può risentire di istruzione, lingue usate, modalità comunicativa e opportunità.",
                version, false,
                "Frequenza complessiva delle risorse linguistiche riferite",
                "Frequenza delle risorse riferite",
                true, 19).withSeo(
                "Test intelligenza linguistica di Gardner | Spazio Test",
                "Questionario informativo sulle risorse linguistiche percepite: comprensione, espressione orale, scrittura e uso flessibile. 24 domande, non misura il QI.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e alle occasioni che hai avuto di usare la lingua, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "The Theory of Multiple Intelligences — Project Zero, Harvard",
                "https://pz.harvard.edu/sites/default/files/Theory%20of%20MI.pdf", 1);
        saveReference(id, "Beyond g: Putting multiple intelligences theory to the test — Visser, Ashton e Vernon",
                "https://doi.org/10.1016/j.intell.2006.02.004", 2);
        saveReference(id, "CEFR Companion Volume: mediation and modes of communication — Council of Europe",
                "https://www.coe.int/en/web/common-european-framework-reference-languages/mediation", 3);
        saveReference(id, "L'indagine PIAAC sulle competenze degli adulti — INAPP",
                "https://www.inapp.gov.it/piaac/conosci-piaac/lindagine-piaac", 4);

        saveArea(id, "comprensione", "Comprensione e sensibilità al significato", 1);
        saveArea(id, "orale", "Espressione orale e adattamento", 2);
        saveArea(id, "scrittura", "Espressione scritta e revisione", 3);
        saveArea(id, "flessibilita", "Apprendimento e uso flessibile delle parole", 4);

        saveQuestions(id, List.of(
                q("comprensione", "Individuo l'idea centrale di un testo o di un discorso articolato."),
                q("comprensione", "Colgo differenze di significato tra parole simili."),
                q("comprensione", "Mi accorgo quando una frase può essere interpretata in più modi."),
                q("comprensione", "Seguo il collegamento tra le diverse parti di una spiegazione."),
                q("comprensione", "Ricavo dal contesto il possibile significato di una parola che non conosco."),
                q("comprensione", "Riconosco come una parola modifica il significato complessivo di una frase."),
                q("orale", "Organizzo ciò che voglio dire in una sequenza comprensibile."),
                q("orale", "Trovo parole precise per esprimere ciò che penso."),
                q("orale", "Spiego un argomento rendendo espliciti i passaggi principali."),
                q("orale", "Adatto il vocabolario alle conoscenze della persona con cui parlo."),
                q("orale", "Racconto un evento mantenendo riconoscibili i passaggi essenziali."),
                q("orale", "Se una spiegazione non viene compresa, la formulo in un altro modo."),
                q("scrittura", "Prima di scrivere, definisco i punti che voglio comunicare."),
                q("scrittura", "Scrivo frasi che rendono chiaro il messaggio principale."),
                q("scrittura", "Scelgo le parole in base alla precisione richiesta dal testo."),
                q("scrittura", "Collego le frasi in modo che il testo proceda con continuità."),
                q("scrittura", "Rileggo un testo per migliorarne chiarezza e ordine."),
                q("scrittura", "Esprimo per iscritto differenze sottili tra idee o punti di vista."),
                q("flessibilita", "Presto attenzione alle parole nuove che incontro."),
                q("flessibilita", "Uso in seguito una parola nuova che ho compreso."),
                q("flessibilita", "Cambio registro linguistico in base alla situazione."),
                q("flessibilita", "Trovo analogie verbali per rendere più accessibile un'idea."),
                q("flessibilita", "Esploro suoni, significati o combinazioni delle parole per creare espressioni nuove."),
                q("flessibilita", "Uso parole o appunti per sviluppare un'idea ancora poco definita.")));

        saveGlobal(id, "LOW", "Le risorse linguistiche percepite sembrano poco espresse",
                "Nelle risposte, i comportamenti linguistici proposti risultano poco frequenti in tutte e quattro le aree. Comprensione percepita, espressione orale, scrittura e uso flessibile delle parole non formano quindi un andamento ricorrente nelle occasioni considerate.",
                "Questo profilo non indica scarsa intelligenza e non esclude competenze che gli item o i contesti recenti non hanno permesso di esprimere. Considera quante occasioni hai avuto, quali lingue e modalità usi, quali richieste erano presenti e se preferisci forme comunicative diverse. Il risultato non misura l'intelligenza generale né una competenza linguistica oggettiva, non certifica un talento o un limite e non diagnostica condizioni. Se un cambiamento o una difficoltà nella comprensione o nell'espressione persiste e interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato.");
        saveGlobal(id, "MIXED", "Le risorse linguistiche percepite sembrano espresse in modo variabile",
                "Le risposte descrivono una frequenza variabile tra le quattro aree, senza che una di esse raggiunga il livello editoriale più alto. Alcune risorse possono quindi comparire in determinati compiti o modalità e restare meno accessibili in altri.",
                "Le schede d'area aiutano a distinguere comprensione, oralità, scrittura e uso flessibile senza trasformarle in una classifica. Osserva lingua, destinatario, familiarità del tema, tempo disponibile e opportunità reali: la variabilità può dipendere dalle richieste del contesto oltre che dall'autopercezione. Il risultato non misura l'intelligenza generale né una competenza linguistica oggettiva, non certifica un talento o un limite e non diagnostica condizioni; le soglie sono esclusivamente editoriali. Se un cambiamento o una difficoltà nella comprensione o nell'espressione persiste e interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato.");
        saveGlobal(id, "FOCUSED", "Le risorse linguistiche percepite sembrano più espresse in una o due aree",
                "Una o due aree raccolgono comportamenti riferiti con maggiore frequenza, mentre le altre risultano più contenute. Il profilo è quindi concentrato su modalità specifiche e non descrive una capacità generale valida in ogni situazione.",
                "Consulta le schede sotto per riconoscere dove l'uso linguistico è più ricorrente, senza definire le aree emergenti come talenti misurati. Può essere utile osservare se queste risorse si trasferiscono tra lingue, destinatari e compiti e quali condizioni rendono più accessibili le modalità usate meno spesso. Il risultato non misura l'intelligenza generale né una competenza linguistica oggettiva, non certifica un talento o un limite e non diagnostica condizioni. Se un cambiamento o una difficoltà nella comprensione o nell'espressione persiste e interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato.");
        saveGlobal(id, "BROAD", "Le risorse linguistiche percepite sembrano frequentemente espresse in più aree",
                "Le risposte indicano comportamenti riferiti con maggiore frequenza in almeno tre delle quattro aree esplorate. Negli ultimi tre mesi, comprensione, espressione, revisione e flessibilità linguistica possono quindi essere state utilizzate in modo ampio nelle occasioni disponibili.",
                "L'ampiezza riguarda la frequenza percepita e non dimostra accuratezza, livello di prestazione o indipendenza di una specifica intelligenza linguistica. Osserva in quali lingue, attività e relazioni queste risorse funzionano, quali richiedono maggiore sforzo e dove esistono ancora barriere o poche occasioni. Il risultato non misura l'intelligenza generale né una competenza linguistica oggettiva, non certifica un talento o un limite e non diagnostica condizioni. Se un cambiamento o una difficoltà nella comprensione o nell'espressione persiste e interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato.");

        saveAreaInsights(id, "comprensione",
                "Riconoscere idee centrali, sfumature, ambiguità e collegamenti risulta poco frequente nelle occasioni considerate. Questo dato non misura la comprensione effettiva e può dipendere da lingua, familiarità, formato, accessibilità e complessità dei contenuti.",
                "Alcuni aspetti del significato e della struttura vengono riconosciuti con una frequenza intermedia. Nota quali testi, discorsi, lingue e argomenti rendono la comprensione più immediata e quali richiedono tempo o supporti.",
                "Le risposte descrivono un frequente riconoscimento di idee centrali, sfumature, ambiguità e collegamenti. È una percezione d'uso, non una prova di accuratezza, velocità, vocabolario o comprensione linguistica oggettiva.");
        saveAreaInsights(id, "orale",
                "Organizzare, precisare e adattare l'espressione orale risulta poco frequente nelle occasioni considerate. Parlare poco, usare comunicazione segnata o preferire altri canali non implica minori capacità linguistiche.",
                "L'espressione orale organizzata e adattata compare in alcune situazioni più che in altre. Osserva l'effetto di destinatario, familiarità, tempo per prepararti, sicurezza del contesto e lingua utilizzata.",
                "Le risposte descrivono un uso frequente di organizzazione, precisione, adattamento e riformulazione nell'espressione orale. Non è una misura di eloquenza, pronuncia, persuasione o prestazione comunicativa.");
        saveAreaInsights(id, "scrittura",
                "Pianificare, collegare e rivedere testi risulta poco frequente nelle occasioni considerate. Il dato può riflettere poche attività di scrittura, strumenti usati, accessibilità o preferenza per altre modalità e non misura competenza.",
                "Pianificazione, precisione e revisione compaiono con una frequenza intermedia. Nota quali tipi di testo, destinatari, lingue, strumenti e tempi facilitano o rendono meno accessibile questo modo di esprimerti.",
                "Le risposte descrivono un uso frequente di pianificazione, precisione, coesione e revisione nella scrittura. Non è una prova di ortografia, velocità, creatività, literacy o qualità oggettiva dei testi.");
        saveAreaInsights(id, "flessibilita",
                "Prestare attenzione a parole nuove, cambiare registro e sperimentare con il linguaggio risulta poco frequente nelle occasioni considerate. Questo non indica minore creatività o capacità di apprendimento e può dipendere da interessi e contesti disponibili.",
                "Apprendimento e uso flessibile delle parole compaiono in alcune situazioni. Osserva quando curiosità, analogie, appunti o cambi di registro aiutano davvero a comprendere o comunicare e quando risultano meno pertinenti.",
                "Le risposte descrivono un frequente uso di parole nuove, registri, analogie e sperimentazione verbale. È una frequenza percepita e non una prova di memoria, creatività, apprendimento linguistico o mediazione.");
    }

    private void seedIntrapersonalIntelligenceInformationTest() {
        String id = "intelligenza-intrapersonale";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Intelligenza intrapersonale",
                "Autovalutazione informativa",
                "Esplora come riconosci stati interni, bisogni, valori e schemi personali e come riferisci di usarli nelle scelte.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e riprende la cornice di Howard Gardner, ma non misura un'intelligenza indipendente, il QI o l'accuratezza della conoscenza di sé. Rispondi pensando agli ultimi tre mesi e alle occasioni disponibili. Il risultato non certifica un talento o un limite: riflettere spesso non equivale necessariamente ad avere una conoscenza accurata di sé.",
                version, false,
                "Frequenza complessiva delle risorse intrapersonali riferite",
                "Frequenza delle risorse riferite",
                true, 20).withSeo(
                "Test intelligenza intrapersonale di Gardner | Spazio Test",
                "Questionario informativo sulle risorse intrapersonali percepite: stati interni, chiarezza personale, riflessione e scelte. 24 domande, non misura il QI.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e alle occasioni in cui hai potuto osservarti o fare una scelta, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "The Theory of Multiple Intelligences — Project Zero, Harvard",
                "https://pz.harvard.edu/sites/default/files/Theory%20of%20MI.pdf", 1);
        saveReference(id, "Beyond g: Putting multiple intelligences theory to the test — Visser, Ashton e Vernon",
                "https://doi.org/10.1016/j.intell.2006.02.004", 2);
        saveReference(id, "The Self-Reflection and Insight Scale — Italian Version — Di Fabio e Svicher",
                "https://doi.org/10.14605/CS1532206", 3);
        saveReference(id, "Interoceptive accuracy and awareness in an Italian sample — Calì e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/26379571/", 4);

        saveArea(id, "stati-interni", "Riconoscimento degli stati interni", 1);
        saveArea(id, "chiarezza", "Chiarezza su bisogni, valori e motivazioni", 2);
        saveArea(id, "riflessione", "Riflessione su schemi e funzionamento personale", 3);
        saveArea(id, "orientamento", "Uso della conoscenza di sé nelle scelte", 4);

        saveQuestions(id, List.of(
                q("stati-interni", "Mi accorgo quando il mio stato emotivo cambia."),
                q("stati-interni", "Distinguo le emozioni che provo nello stesso momento."),
                q("stati-interni", "Noto i segnali del corpo collegati a come sto."),
                q("stati-interni", "Riconosco quando ho bisogno di una pausa."),
                q("stati-interni", "Mi accorgo dei pensieri che ritornano in determinate situazioni."),
                q("stati-interni", "Noto quando una situazione cambia il mio livello di energia."),
                q("chiarezza", "Metto a fuoco ciò che per me conta in una decisione."),
                q("chiarezza", "Distinguo un mio desiderio da ciò che percepisco atteso dagli altri."),
                q("chiarezza", "Identifico il bisogno che accompagna una mia reazione."),
                q("chiarezza", "Formulo il motivo per cui un obiettivo è importante per me."),
                q("chiarezza", "Riconosco le condizioni in cui mi sento a mio agio."),
                q("chiarezza", "Individuo le attività che per me hanno significato."),
                q("riflessione", "Ripercorro una mia reazione per comprenderne i passaggi."),
                q("riflessione", "Riconosco situazioni in cui tendo a reagire in modo simile."),
                q("riflessione", "Confronto ciò che intendevo fare con ciò che ho fatto."),
                q("riflessione", "Uso il feedback di una persona per riesaminare come mi vedo."),
                q("riflessione", "Individuo le condizioni che favoriscono una mia risorsa personale."),
                q("riflessione", "Individuo le condizioni che rendono per me un compito più difficile."),
                q("orientamento", "Tengo conto delle mie priorità quando scelgo come usare il tempo."),
                q("orientamento", "Adatto un obiettivo alle energie che percepisco disponibili."),
                q("orientamento", "Cambio strategia quando noto che una modalità non mi aiuta."),
                q("orientamento", "Comunico un mio limite quando riconosco che è importante farlo."),
                q("orientamento", "Preparo condizioni che mi aiutano ad affrontare un compito."),
                q("orientamento", "Dopo una scelta, osservo se l'esito è coerente con ciò che per me conta.")));

        saveGlobal(id, "LOW", "Le risorse intrapersonali percepite sembrano poco espresse",
                "Nelle risposte, i comportamenti di auto-osservazione e uso delle informazioni su di sé risultano poco frequenti in tutte e quattro le aree. Riconoscimento degli stati interni, chiarezza personale, riflessione e orientamento delle scelte non formano quindi un andamento ricorrente nelle occasioni considerate.",
                "Questo profilo non indica scarsa intelligenza o scarsa conoscenza di sé e non esclude processi rapidi, non verbalizzati o non coperti dagli item. Considera quante occasioni e quanta sicurezza hai avuto per fermarti, quali richieste erano presenti e se preferisci modi diversi di comprenderti. Il risultato non misura l'intelligenza generale né l'accuratezza della conoscenza di sé, non certifica un talento o un limite e non diagnostica condizioni. Se un cambiamento nella percezione di te, confusione, pensieri ripetitivi o difficoltà nelle decisioni causa disagio o interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato.");
        saveGlobal(id, "MIXED", "Le risorse intrapersonali percepite sembrano espresse in modo variabile",
                "Le risposte descrivono una frequenza variabile tra le quattro aree, senza che una di esse raggiunga il livello editoriale più alto. Alcune forme di auto-osservazione possono quindi comparire in determinate situazioni e restare meno accessibili o meno utilizzate in altre.",
                "Le schede d'area aiutano a distinguere ciò che noti, chiarisci, riesamini e usi senza trasformare le differenze in una classifica personale. Osserva tempo, sicurezza, tipo di scelta, stato del momento e feedback disponibili: riflettere e raggiungere un nuovo insight non sono lo stesso processo. Il risultato non misura l'intelligenza generale né l'accuratezza della conoscenza di sé, non certifica un talento o un limite e non diagnostica condizioni; le soglie sono esclusivamente editoriali. Se un cambiamento nella percezione di te, confusione, pensieri ripetitivi o difficoltà nelle decisioni causa disagio o interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato.");
        saveGlobal(id, "FOCUSED", "Le risorse intrapersonali percepite sembrano più espresse in una o due aree",
                "Una o due aree raccolgono comportamenti riferiti con maggiore frequenza, mentre le altre risultano più contenute. Il profilo è quindi concentrato su modalità specifiche di auto-osservazione o scelta e non descrive una capacità generale valida in ogni situazione.",
                "Consulta le schede sotto per riconoscere dove queste risorse ricorrono, senza definire le aree emergenti come talenti misurati o prove di accuratezza. Può essere utile osservare se ciò che noti si traduce in comprensioni verificabili e scelte coerenti in contesti diversi e quali condizioni rendono accessibili le aree meno usate. Il risultato non misura l'intelligenza generale né l'accuratezza della conoscenza di sé, non certifica un talento o un limite e non diagnostica condizioni. Se un cambiamento nella percezione di te, confusione, pensieri ripetitivi o difficoltà nelle decisioni causa disagio o interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato.");
        saveGlobal(id, "BROAD", "Le risorse intrapersonali percepite sembrano frequentemente espresse in più aree",
                "Le risposte indicano comportamenti riferiti con maggiore frequenza in almeno tre delle quattro aree esplorate. Negli ultimi tre mesi, riconoscimento, chiarificazione, riflessione e uso delle informazioni su di sé possono quindi essere comparsi in modo ampio nelle occasioni disponibili.",
                "L'ampiezza riguarda la frequenza percepita e non dimostra che le interpretazioni su di te siano accurate, che le scelte siano efficaci o che esista un'intelligenza intrapersonale indipendente misurata. Osserva se le tue letture cambiano alla luce di comportamenti, esiti e feedback e se la riflessione rimane flessibile anziché ripetitiva. Il risultato non misura l'intelligenza generale né l'accuratezza della conoscenza di sé, non certifica un talento o un limite e non diagnostica condizioni. Se un cambiamento nella percezione di te, confusione, pensieri ripetitivi o difficoltà nelle decisioni causa disagio o interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato.");

        saveAreaInsights(id, "stati-interni",
                "Accorgerti di cambiamenti emotivi, segnali corporei, pensieri ricorrenti, pause ed energia risulta poco frequente nelle occasioni considerate. Il dato può dipendere da contesto, stress, abitudini attentive o possibilità di fermarti e non misura accuratezza emotiva o interocettiva.",
                "Il riconoscimento degli stati interni compare in alcune situazioni più che in altre. Nota quali condizioni facilitano l'attenzione e distingui ciò che percepisci dall'interpretazione che ne dai, senza cercare una lettura perfetta.",
                "Le risposte descrivono un frequente riconoscimento di cambiamenti emotivi, segnali corporei, pensieri, bisogno di pausa ed energia. È una percezione autoriferita e non una prova di accuratezza interocettiva, regolazione emotiva o salute mentale.");
        saveAreaInsights(id, "chiarezza",
                "Mettere a fuoco bisogni, desideri, valori e motivazioni risulta poco frequente nelle occasioni considerate. Questo non indica assenza di valori o autonomia e può riflettere richieste urgenti, attese sociali, cultura o poco spazio per la riflessione.",
                "La chiarezza su ciò che conta compare con frequenza intermedia o dipende dalla situazione. Osserva quali decisioni rendono più facile distinguere bisogni, desideri, attese e significato e quali lasciano maggiore incertezza.",
                "Le risposte descrivono una frequente chiarificazione di bisogni, valori, motivazioni e condizioni personali. Non certifica autenticità, coerenza, indipendenza dalle influenze esterne o qualità delle decisioni.");
        saveAreaInsights(id, "riflessione",
                "Riesaminare reazioni, ricorrenze, intenzioni, feedback e condizioni personali risulta poco frequente. Il dato non implica mancanza di insight: alcune persone elaborano in altri modi o hanno avuto poche occasioni sicure per farlo.",
                "La riflessione sul tuo funzionamento compare in alcune situazioni. Nota quando conduce a una comprensione nuova o a un'ipotesi verificabile e quando invece ripete la stessa spiegazione senza aggiungere informazioni.",
                "Le risposte descrivono un frequente riesame di reazioni, schemi, feedback e condizioni facilitanti o ostacolanti. Riflettere spesso non prova che l'insight sia accurato e non esclude punti ciechi, bias o letture alternative.");
        saveAreaInsights(id, "orientamento",
                "Usare priorità, energie percepite, limiti ed esiti per orientare le scelte risulta poco frequente nelle occasioni considerate. Vincoli reali, urgenze, responsabilità e sicurezza possono ridurre il margine di scelta senza indicare minore capacità.",
                "L'uso delle informazioni su di te nelle scelte compare in alcune situazioni più che in altre. Osserva quali condizioni permettono di adattare obiettivi e strategie e quali richiedono sostegno, tempo o un margine decisionale diverso.",
                "Le risposte descrivono un frequente uso di priorità, limiti, strategie e verifica degli esiti nelle scelte. Non misura efficacia, produttività, autocontrollo o qualità oggettiva delle decisioni.");
    }

    private void seedPsychologicalResilienceInformationTest() {
        String id = "resilienza-psicologica";
        String version = "1.2";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Resilienza psicologica",
                "Autovalutazione informativa",
                "Esplora come hai recuperato, adattato strategie, usato supporti e mantenuto una direzione davanti a difficoltà recenti.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e descrive alcuni comportamenti riferiti davanti a difficoltà reali degli ultimi sei mesi. La resilienza è un processo legato al contesto, non una forza fissa: chiedere aiuto o soffrire non significa esserne privi; senza difficoltà recenti il risultato è poco informativo. Non predice reazioni future né formula diagnosi; in caso di pericolo immediato contatta il 112.",
                version, false,
                "Frequenza complessiva dei comportamenti di adattamento riferiti",
                "Frequenza dei comportamenti riferiti",
                true, 21).withSeo(
                "Test resilienza psicologica online | Spazio Test",
                "Questionario informativo di 24 domande su recupero, flessibilità, supporti e continuità davanti a difficoltà recenti. Non misura un tratto fisso.")
                .withResponseInstruction("Pensando agli ultimi sei mesi e alle difficoltà, pressioni o cambiamenti che hai realmente incontrato, con quale frequenza ti è capitato di comportarti in questo modo?"));

        saveReference(id, "Psychological Resilience: A Review and Critique — Fletcher e Sarkar",
                "https://doi.org/10.1027/1016-9040/a000124", 1);
        saveReference(id, "Resilience definitions, theory, and challenges — Southwick e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/25317257/", 2);
        saveReference(id, "The Resilience Scale for Adults in Italy — Bonfiglio e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/27031088/", 3);
        saveReference(id, "Italian version of the 14-item Resilience Scale — Cuoco e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/34850301/", 4);
        saveReference(id, "A methodological review of resilience measurement scales — Windle e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/21294858/", 5);

        saveArea(id, "recupero", "Recupero e regolazione dopo la difficoltà", 1);
        saveArea(id, "flessibilita", "Adattamento e revisione delle strategie", 2);
        saveArea(id, "risorse", "Accesso alle risorse relazionali e contestuali", 3);
        saveArea(id, "continuita", "Continuità personale e orientamento", 4);

        saveQuestions(id, List.of(
                qe("recupero", "Dopo una difficoltà, individuo quale bisogno affrontare per primo.",
                        "riposo, informazioni, sicurezza o aiuto pratico."),
                q("recupero", "Quando mi accorgo che la tensione sta aumentando, faccio una breve pausa prima di continuare."),
                qe("recupero", "Dopo un evento che ha interrotto le mie abitudini, riprendo gradualmente almeno una routine quotidiana.",
                        "ricomincio da un orario regolare per il sonno, i pasti o un'attività necessaria."),
                q("recupero", "Dopo un'attività che mi ha richiesto molte energie, mi concedo un tempo di recupero."),
                qe("recupero", "Adatto il ritmo delle attività alle energie che sento di avere in quel momento.",
                        "svolgo un compito alla volta oppure riduco ciò che avevo programmato."),
                q("recupero", "Dopo che qualcosa non è andato come speravo, riprendo un'attività quotidiana che avevo interrotto."),
                qe("flessibilita", "Davanti a un problema, individuo l'aspetto su cui le mie azioni possono incidere.",
                        "non posso cambiare una decisione già presa, ma posso decidere a chi chiedere informazioni."),
                q("flessibilita", "Quando una difficoltà ha più parti, la suddivido in azioni più piccole e concrete."),
                q("flessibilita", "Quando le condizioni cambiano e un piano non è più praticabile, modifico il modo di procedere."),
                q("flessibilita", "Quando un primo tentativo non funziona, provo un modo diverso di affrontare lo stesso problema."),
                qe("flessibilita", "Quando emergono nuove informazioni, rivedo ciò che mi aspettavo dalla situazione.",
                        "se servono più tempo o risorse del previsto, modifico le aspettative iniziali."),
                qe("flessibilita", "Quando un tentativo non funziona, individuo che cosa cambiare nel tentativo successivo.",
                        "dopo aver mancato una scadenza, rivedo i tempi o i passaggi del piano."),
                q("risorse", "Individuo una persona a cui posso rivolgermi per una difficoltà."),
                q("risorse", "Quando ho bisogno di aiuto, formulo una richiesta precisa su ciò che mi servirebbe."),
                q("risorse", "Accetto l'aiuto offerto quando corrisponde a ciò di cui ho bisogno."),
                q("risorse", "Quando una responsabilità supera le mie energie, chiedo di dividerla con qualcuno."),
                q("risorse", "Quando non so come procedere, cerco indicazioni presso una fonte competente per quel problema."),
                qe("risorse", "Uso una risorsa disponibile nel contesto in cui mi trovo quando può aiutarmi ad affrontare la difficoltà.",
                        "un servizio, un'agevolazione o un supporto offerto nel luogo di studio o lavoro."),
                q("continuita", "Durante un periodo difficile, continuo a dedicare un po' di tempo a un'attività importante per me."),
                qe("continuita", "Davanti a più richieste, scelgo quale azione fare per prima in base alle mie priorità.",
                        "con poche energie, do precedenza a un bisogno essenziale o a un impegno urgente."),
                q("continuita", "Quando un obiettivo non è più realistico nelle condizioni attuali, ne modifico i tempi o le dimensioni."),
                q("continuita", "Riconosco i passi avanti compiuti anche quando il problema non è ancora risolto."),
                qe("continuita", "Quando qualcosa va male, valuto l'esito senza usarlo come giudizio sul mio valore personale.",
                        "penso \"questa scelta non ha funzionato\" invece di \"io non valgo\"."),
                qe("continuita", "Quando le vecchie abitudini non sono più praticabili, organizzo una nuova routine adatta alla situazione attuale.",
                        "dopo un cambio di orari, stabilisco nuovi momenti per il riposo o le attività necessarie.")));

        saveGlobal(id, "LOW", "Le risorse di resilienza percepite sembrano poco espresse",
                "Nelle risposte, i comportamenti di recupero, adattamento, accesso ai supporti e continuità risultano poco frequenti in tutte e quattro le aree. Questo andamento descrive soltanto le occasioni e le difficoltà considerate negli ultimi sei mesi.",
                "Una frequenza contenuta non dimostra una scarsa resilienza e non esclude risposte efficaci non coperte dalle domande, difficoltà circoscritte o periodi con poche occasioni pertinenti. Osserva anche intensità e durata del carico, sicurezza, salute, condizioni materiali e supporti realmente disponibili: non tutto dipende dall'iniziativa individuale. Il questionario non misura il processo completo di resilienza, non valuta gli esiti e non predice come reagirai in futuro; le soglie sono esclusivamente editoriali. Se una difficoltà causa disagio persistente o interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato. In caso di pericolo immediato, contatta il 112 o i servizi di emergenza.");
        saveGlobal(id, "MIXED", "Le risorse di resilienza percepite sembrano espresse in modo variabile",
                "Le risposte descrivono frequenze diverse tra recupero, adattamento, supporti e continuità, senza aree al livello editoriale più alto. Alcuni comportamenti possono quindi essere stati accessibili in certe situazioni e meno presenti o praticabili in altre.",
                "La variabilità può riflettere il tipo di difficoltà, il momento, le energie, il margine di scelta e le risorse del contesto, non una qualità personale incoerente. Confronta le schede d'area con episodi concreti e considera quali condizioni hanno favorito o ostacolato ciascuna risposta, senza ordinare le aree come una classifica. Il questionario non misura il processo completo di resilienza, non valuta gli esiti e non predice come reagirai in futuro; le soglie sono esclusivamente editoriali. Se una difficoltà causa disagio persistente o interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato. In caso di pericolo immediato, contatta il 112 o i servizi di emergenza.");
        saveGlobal(id, "FOCUSED", "Le risorse di resilienza percepite sembrano più espresse in una o due aree",
                "Una o due aree raccolgono comportamenti riferiti con maggiore frequenza, mentre le altre risultano più contenute. Le risorse descritte appaiono quindi concentrate su alcune modalità o condizioni, non generalizzate a ogni difficoltà.",
                "Consulta le schede d'area per distinguere dove recupero, flessibilità, supporti o continuità sono comparsi più spesso e dove il contesto ha lasciato meno possibilità. Un'area emergente non certifica efficacia, invulnerabilità o capacità stabile; un'area contenuta non attribuisce responsabilità individuale quando mancano sicurezza, tempo o risorse. Il questionario non misura il processo completo di resilienza, non valuta gli esiti e non predice come reagirai in futuro; le soglie sono esclusivamente editoriali. Se una difficoltà causa disagio persistente o interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato. In caso di pericolo immediato, contatta il 112 o i servizi di emergenza.");
        saveGlobal(id, "BROAD", "Le risorse di resilienza percepite sembrano frequentemente espresse in più aree",
                "Le risposte indicano comportamenti riferiti con maggiore frequenza in almeno tre delle quattro aree esplorate. Recupero, adattamento, uso dei supporti e continuità possono quindi essere comparsi in modo ampio davanti alle difficoltà considerate.",
                "L'ampiezza riguarda frequenze autoriferite e non dimostra che le azioni abbiano avuto l'esito desiderato, che la sofferenza sia assente o che queste risorse saranno disponibili in ogni situazione futura. Osserva quali richieste, relazioni e condizioni materiali hanno reso praticabili le risposte e dove rimangono costi, limiti o bisogni di supporto. Il questionario non misura il processo completo di resilienza, non certifica una forza personale e non predice come reagirai in futuro; le soglie sono esclusivamente editoriali. Se una difficoltà causa disagio persistente o interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato. In caso di pericolo immediato, contatta il 112 o i servizi di emergenza.");

        saveAreaInsights(id, "recupero",
                "Riconoscere bisogni immediati, ridurre l'attivazione, regolare il ritmo e riprendere gradualmente attività risulta poco frequente nelle difficoltà considerate. Carico, salute, sicurezza e tempo disponibile possono limitarlo senza indicare una mancanza personale.",
                "I comportamenti di recupero e regolazione compaiono con frequenza intermedia o dipendono dalla situazione. Osserva quali segnali, pause, ritmi e routine sono stati accessibili e quali condizioni hanno reso il recupero più difficile.",
                "Le risposte descrivono un frequente uso di pause, regolazione del ritmo e ripresa graduale dopo la difficoltà. La frequenza non misura rapidità, assenza di sofferenza o qualità del recupero e non impone di tornare alla situazione precedente.");
        saveAreaInsights(id, "flessibilita",
                "Distinguere margini d'azione, suddividere problemi e modificare strategie risulta poco frequente nelle situazioni considerate. Alcuni problemi hanno pochi margini reali o richiedono risorse esterne e non possono essere risolti con la sola flessibilità individuale.",
                "L'adattamento delle strategie compare in alcune situazioni più che in altre. Nota quando informazioni nuove, passi più piccoli o approcci diversi hanno ampliato il margine d'azione e quando il contesto è rimasto vincolante.",
                "Le risposte descrivono un frequente adattamento di piani, aspettative e strategie davanti ai cambiamenti. Questo non prova che ogni modifica sia stata efficace né che insistere o adattarsi sia sempre la scelta più appropriata.");
        saveAreaInsights(id, "risorse",
                "Individuare, chiedere, accettare o usare supporti relazionali e contestuali risulta poco frequente nelle difficoltà considerate. Il dato può riflettere indisponibilità, inaccessibilità o scarsa sicurezza delle risorse, non soltanto una scelta personale.",
                "L'accesso ai supporti compare con frequenza intermedia o varia tra contesti. Osserva quali persone, informazioni e servizi erano realmente disponibili, pertinenti e sicuri e quali ostacoli hanno limitato il loro utilizzo.",
                "Le risposte descrivono un frequente ricorso a persone, informazioni e risorse del contesto quando pertinenti. La frequenza non misura qualità, adeguatezza o continuità del supporto e non significa che ogni bisogno sia stato soddisfatto.");
        saveAreaInsights(id, "continuita",
                "Mantenere attività significative, rivedere obiettivi e riconoscere progressi risulta poco frequente nelle difficoltà considerate. In fasi acute, proteggersi o sospendere attività può essere appropriato e non indica minore resilienza.",
                "La continuità personale e l'orientamento compaiono in alcune situazioni. Nota quali priorità, piccoli passi e nuove routine hanno mantenuto un filo con ciò che conta e quando è stato necessario fermarsi o cambiare direzione.",
                "Le risposte descrivono un frequente mantenimento o adattamento di attività, obiettivi e routine significative. Questo non misura produttività, ottimismo o successo e non richiede di attribuire un significato positivo a ogni difficoltà.");
    }

    private void seedPartnerJealousyInformationTest() {
        String id = "gelosia-partner";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Sono geloso/a nella relazione?",
                "Autovalutazione informativa",
                "Esplora pensieri, emozioni e comportamenti di gelosia riferiti verso il partner attuale.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e riguarda la relazione attuale negli ultimi tre mesi; non stabilisce se i sospetti siano fondati né accerta un'infedeltà. Provare gelosia non giustifica controllare dispositivi, sorvegliare, limitare, minacciare o aggredire. In caso di pericolo immediato chiama il 112; il 1522 offre aiuto gratuito alle donne vittime di violenza e stalking.",
                version, false,
                "Frequenza complessiva delle esperienze di gelosia riferite",
                "Frequenza delle esperienze riferite",
                true, 22).withSeo(
                "Test gelosia di coppia: sono geloso/a? | Spazio Test",
                "Questionario informativo di 24 domande sulla gelosia verso il partner: pensieri, emozioni, verifiche e interferenza. Non accerta infedeltà.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e alla tua relazione attuale, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "Validation of the Italian brief Multidimensional Jealousy Scale — Diotaiuti e colleghi",
                "https://doi.org/10.3389/fpsyg.2022.1013584", 1);
        saveReference(id, "Multidimensional Jealousy — Pfeiffer e Wong",
                "https://doi.org/10.1177/026540758900600203", 2);
        saveReference(id, "A systematic review of romantic jealousy in relationships — Martínez-León e colleghi",
                "https://doi.org/10.4067/S0718-48082017000200203", 3);
        saveReference(id, "Infidelity, romantic jealousy and intimate partner violence — Pichon e colleghi",
                "https://doi.org/10.3390/ijerph17165682", 4);
        saveReference(id, "Understanding and addressing intimate partner violence — WHO",
                "https://www.who.int/publications/i/item/WHO-RHR-12.36", 5);
        saveReference(id, "1522 — Numero antiviolenza e antistalking",
                "https://www.pariopportunita.gov.it/it/numeri-utili/1522-numero-antiviolenza-e-antistalking/", 6);

        saveArea(id, "minaccia", "Interpretazioni e preoccupazione per possibili rivali", 1);
        saveArea(id, "attivazione", "Reazioni emotive alla minaccia percepita", 2);
        saveArea(id, "verifica", "Ricerca di rassicurazione e verifica", 3);
        saveArea(id, "controllo", "Controllo e interferenza nella quotidianità", 4);

        saveQuestions(id, List.of(
                q("minaccia", "Interpreto un cambiamento nel modo di comunicare del partner come possibile interesse per un'altra persona."),
                q("minaccia", "Mi soffermo su segnali che potrebbero indicare attrazione del partner verso un'altra persona."),
                q("minaccia", "Immagino che il partner possa preferire un'altra persona a me."),
                q("minaccia", "Ripenso alle interazioni del partner cercando indizi di interesse reciproco."),
                q("minaccia", "Mi preoccupo quando non so con chi si trova il partner."),
                q("minaccia", "Collego una minore disponibilità del partner alla possibile presenza di un'altra persona."),
                q("attivazione", "Provo agitazione quando il partner dedica attenzione a una persona che considero un possibile rivale."),
                q("attivazione", "Mi sento insicuro/a quando il partner mostra ammirazione per un'altra persona."),
                q("attivazione", "Provo rabbia quando percepisco intimità tra il partner e un'altra persona."),
                q("attivazione", "Mi sento escluso/a quando il partner condivide un momento significativo con un'altra persona."),
                q("attivazione", "Il pensiero di poter perdere la relazione mi provoca paura."),
                q("attivazione", "Fatico a calmarmi dopo una situazione che ha attivato la mia gelosia."),
                q("verifica", "Chiedo al partner di rassicurarmi sul nostro rapporto."),
                q("verifica", "Chiedo dettagli sulle interazioni del partner con una persona che mi preoccupa."),
                q("verifica", "Controllo segnali online per capire con chi interagisce il partner."),
                q("verifica", "Cerco conferme da altre persone su ciò che fa il partner."),
                q("verifica", "Torno sullo stesso episodio dopo aver ricevuto una spiegazione."),
                q("verifica", "Confronto ciò che il partner mi dice con le informazioni che ho già."),
                q("controllo", "Chiedo al partner di ridurre i contatti con una persona che mi preoccupa."),
                q("controllo", "Insisto perché il partner mi comunichi dove si trova."),
                q("controllo", "Cerco di influenzare con chi il partner trascorre il proprio tempo."),
                q("controllo", "Mi presento in una situazione per verificare ciò che fa il partner."),
                q("controllo", "Rinuncio a una mia attività per controllare cosa sta facendo il partner."),
                q("controllo", "La gelosia riduce la mia concentrazione in un'attività quotidiana.")));

        saveGlobal(id, "LOW", "Le esperienze di gelosia verso il partner sembrano poco presenti",
                "Nelle risposte, interpretazioni di minaccia, reazioni emotive, verifiche e interferenza risultano poco frequenti in tutte e quattro le aree. Questo andamento descrive gli ultimi tre mesi e non esclude episodi circoscritti o situazioni non coperte dalle domande.",
                "Una frequenza contenuta non stabilisce che la relazione sia priva di difficoltà e non esclude preoccupazioni fondate, accordi violati o un singolo episodio con grande impatto. Distingui ciò che hai osservato direttamente dalle interpretazioni e considera quali accordi, spiegazioni e condizioni di sicurezza sono presenti. Il risultato non stabilisce se i sospetti siano fondati, non accerta un'infedeltà e non valuta violenza o sicurezza; le soglie sono esclusivamente editoriali. La gelosia non giustifica accessi senza consenso, sorveglianza, limitazioni, minacce o aggressioni. Se temi di poter agire in modo coercitivo o aggressivo, rivolgiti a un professionista qualificato; in caso di pericolo immediato contatta il 112. Per aiuto o consiglio su violenza e stalking è disponibile il 1522.");
        saveGlobal(id, "MIXED", "Le esperienze di gelosia verso il partner sembrano presenti in modo variabile",
                "Le risposte descrivono frequenze diverse tra interpretazioni, emozioni, verifiche e interferenza, senza aree al livello editoriale più alto. La gelosia può quindi comparire in alcune situazioni o modalità e restare meno presente in altre.",
                "La variabilità può dipendere dal tipo di situazione, dagli accordi della relazione, da eventi precedenti, dal grado di ambiguità e dal modo in cui cerchi informazioni o rassicurazione. Consulta le aree senza trasformarle in una classifica e separa fatti osservati, significati attribuiti, emozioni, azioni ed effetti. Il risultato non stabilisce se i sospetti siano fondati, non accerta un'infedeltà e non valuta violenza o sicurezza; le soglie sono esclusivamente editoriali. La gelosia non giustifica accessi senza consenso, sorveglianza, limitazioni, minacce o aggressioni. Se temi di poter agire in modo coercitivo o aggressivo, rivolgiti a un professionista qualificato; in caso di pericolo immediato contatta il 112. Per aiuto o consiglio su violenza e stalking è disponibile il 1522.");
        saveGlobal(id, "FOCUSED", "Le esperienze di gelosia verso il partner sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo è quindi concentrato su specifiche interpretazioni, emozioni o azioni e non descrive ogni aspetto della relazione.",
                "Osserva quali situazioni attivano le aree emergenti e se la risposta resta un vissuto interno, diventa una richiesta condivisa oppure incide su privacy, autonomia e quotidianità. Una reazione emotiva frequente non rende inevitabile un comportamento; una verifica frequente non dimostra che il sospetto sia corretto. Il risultato non stabilisce se i sospetti siano fondati, non accerta un'infedeltà e non valuta violenza o sicurezza; le soglie sono esclusivamente editoriali. La gelosia non giustifica accessi senza consenso, sorveglianza, limitazioni, minacce o aggressioni. Se temi di poter agire in modo coercitivo o aggressivo, rivolgiti a un professionista qualificato; in caso di pericolo immediato contatta il 112. Per aiuto o consiglio su violenza e stalking è disponibile il 1522.");
        saveGlobal(id, "BROAD", "Le esperienze di gelosia verso il partner sembrano frequentemente presenti in più aree",
                "Le risposte indicano esperienze riferite con maggiore frequenza in almeno tre delle quattro aree esplorate. Negli ultimi tre mesi, la gelosia può quindi aver coinvolto in modo ampio pensieri, emozioni, ricerca di informazioni o interferenza nella quotidianità.",
                "L'ampiezza invita a osservare persistenza, contesti ed effetti sulla tua vita e sulla libertà del partner, ma non definisce la gelosia come patologica e non indica automaticamente pericolosità. Può essere utile ricostruire episodi concreti distinguendo eventi, interpretazioni, emozioni, azioni e conseguenze e parlarne con un professionista qualificato se il ciclo è difficile da interrompere. Il risultato non stabilisce se i sospetti siano fondati, non accerta un'infedeltà e non valuta violenza o sicurezza; le soglie sono esclusivamente editoriali. La gelosia non giustifica accessi senza consenso, sorveglianza, limitazioni, minacce o aggressioni. Se temi di poter agire in modo coercitivo o aggressivo, cerca supporto; in caso di pericolo immediato contatta il 112. Per aiuto o consiglio su violenza e stalking è disponibile il 1522.");

        saveAreaInsights(id, "minaccia",
                "Interpretare segnali, disponibilità o informazioni mancanti come possibile interesse per un'altra persona risulta poco frequente. Questo non stabilisce che ogni preoccupazione sia infondata né che gli accordi della relazione siano rispettati.",
                "Le interpretazioni di possibile minaccia compaiono in alcune situazioni più che in altre. Può essere utile distinguere il fatto osservato, le informazioni mancanti e il significato attribuito, senza pretendere certezza dal punteggio.",
                "Le risposte descrivono una frequente attenzione a possibili segnali di interesse o preferenza verso altre persone. La frequenza non misura accuratezza, infedeltà, intenzioni del partner o carattere delirante dei pensieri.");
        saveAreaInsights(id, "attivazione",
                "Agitazione, insicurezza, rabbia, esclusione o paura della perdita risultano poco frequenti nelle situazioni considerate. Un singolo episodio intenso può comunque avere rilievo e non viene rappresentato dalla sola frequenza.",
                "Le reazioni emotive compaiono con frequenza intermedia o dipendono dalla situazione. Osserva evento, intensità, durata, tempo necessario per calmarti e azione successiva, ricordando che emozione e comportamento non coincidono.",
                "Le risposte descrivono frequenti reazioni emotive davanti a possibili minacce alla relazione. Questo non rende inevitabili verifiche o controllo e non misura regolazione emotiva generale, attaccamento o fondatezza della situazione.");
        saveAreaInsights(id, "verifica",
                "Richiedere rassicurazioni, dettagli o conferme e confrontare informazioni risulta poco frequente. Il dato non misura fiducia, trasparenza o qualità della comunicazione e non esclude domande pertinenti su eventi concreti.",
                "Rassicurazione e verifica compaiono in alcune situazioni. Nota se una domanda produce informazioni nuove e condivise o se il dubbio ritorna invariato, mantenendo consenso e privacy come limiti distinti dalla gelosia.",
                "Le risposte descrivono una frequente ricerca di rassicurazioni, dettagli o conferme. La frequenza non dimostra inganno né autorizza accessi senza consenso, investigazioni o sorveglianza del partner.");
        saveAreaInsights(id, "controllo",
                "Richieste che limitano contatti, monitoraggio e interferenza nella quotidianità risultano poco frequenti. Un comportamento raro può comunque incidere su autonomia o sicurezza e va considerato per ciò che accade, non soltanto per il livello dell'area.",
                "Controllo o interferenza compaiono in alcune situazioni. Osserva consenso, pressione esercitata, libertà del partner, impatto sulle attività e possibilità di interrompere il comportamento senza usare la gelosia come giustificazione.",
                "Le risposte descrivono frequenti richieste, verifiche o rinunce che possono interferire con la quotidianità. Il livello non classifica violenza o pericolosità, ma rende importante valutare separatamente autonomia, consenso, impatto e sicurezza.");
    }

    private void seedLifeSatisfactionInformationTest() {
        String id = "soddisfazione-vita";
        String version = "2.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Sono soddisfatto/a della mia vita?",
                "Autovalutazione informativa",
                "Esplora il grado di soddisfazione percepito in otto ambiti: attività, condizioni materiali, legami, salute, equilibrio e futuro.",
                "8 min · 32 domande",
                "Questo questionario per adulti è informativo e riguarda gli ultimi tre mesi. Valuta la tua situazione attuale: per attività principale puoi intendere lavoro, studio, ricerca di lavoro, cura o altro ruolo; per vita affettiva considera anche la condizione di essere single e per famiglia anche la distanza scelta o necessaria. Non è una scala validata e non formula diagnosi; se pensi di farti del male o c'è un pericolo immediato, chiama il 112 o vai al Pronto Soccorso.",
                version, false,
                "Soddisfazione complessiva negli ambiti esplorati",
                "Soddisfazione riferita nell'ambito",
                true, 23).withSeo(
                "Test soddisfazione di vita: sono soddisfatto/a? | Spazio Test",
                "Questionario informativo di 32 domande sulla soddisfazione percepita in otto ambiti della vita. Non è una scala clinica o normativa.")
                .withResponseInstruction("Pensando agli ultimi tre mesi, indica quanto ti senti soddisfatto/a di ciascun aspetto della tua vita.")
                .withAnswerScale("SATISFACTION"));

        saveReference(id, "La Satisfaction With Life Scale: validazione italiana con lavoratori adulti — Di Fabio e Palazzeschi",
                "https://flore.unifi.it/handle/2158/656647", 1);
        saveReference(id, "La soddisfazione dei cittadini per le condizioni di vita — ISTAT",
                "https://www.istat.it/comunicato-stampa/soddisfazione-dei-cittadini-anno-2024/", 2);
        saveReference(id, "The Satisfaction With Life Scale — Diener e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/16367493/", 3);
        saveReference(id, "OECD Guidelines on Measuring Subjective Well-being — 2025 Update",
                "https://www.oecd.org/en/publications/oecd-guidelines-on-measuring-subjective-well-being-2025-update_9203632a-en/full-report/measuring-subjective-well-being_b4b53f27.html", 4);
        saveReference(id, "Core and extended survey modules — OECD Guidelines 2025",
                "https://www.oecd.org/en/publications/oecd-guidelines-on-measuring-subjective-well-being-2025-update_9203632a-en/full-report/core-and-extended-survey-modules_37f842ef.html", 5);
        saveReference(id, "Validazione italiana del WHOQOL-BREF — De Girolamo e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/10859875/", 6);

        saveArea(id, "attivita", "Lavoro, studio e attività principale", 1);
        saveArea(id, "economia", "Condizioni economiche e materiali", 2);
        saveArea(id, "affettivita", "Vita affettiva e intima", 3);
        saveArea(id, "famiglia", "Relazioni familiari", 4);
        saveArea(id, "socialita", "Amicizie e appartenenza sociale", 5);
        saveArea(id, "salute", "Salute fisica ed energia", 6);
        saveArea(id, "equilibrio", "Tempo personale, riposo ed equilibrio con lo stress", 7);
        saveArea(id, "direzione", "Realizzazione, direzione e futuro", 8);

        saveQuestions(id, List.of(
                q("attivita", "Quanto sei soddisfatto/a dell'attività principale che occupa le tue giornate?"),
                q("attivita", "Quanto sei soddisfatto/a delle condizioni in cui svolgi la tua attività principale?"),
                q("attivita", "Quanto sei soddisfatto/a della possibilità di usare le tue competenze nella tua attività principale?"),
                q("attivita", "Quanto sei soddisfatto/a delle possibilità di imparare attraverso la tua attività principale?"),
                q("economia", "Quanto sei soddisfatto/a delle risorse economiche disponibili per i bisogni essenziali?"),
                q("economia", "Quanto sei soddisfatto/a della stabilità della tua situazione economica?"),
                q("economia", "Quanto sei soddisfatto/a della tua attuale situazione abitativa?"),
                q("economia", "Quanto sei soddisfatto/a del margine economico disponibile per affrontare un imprevisto?"),
                q("affettivita", "Quanto sei soddisfatto/a della tua situazione affettiva attuale, che tu sia in coppia o meno?"),
                q("affettivita", "Quanto sei soddisfatto/a dello spazio che affetto e intimità hanno oggi nella tua vita?"),
                q("affettivita", "Quanto sei soddisfatto/a del rispetto dei tuoi bisogni e confini nella tua vita affettiva?"),
                q("affettivita", "Quanto sei soddisfatto/a della possibilità di vivere i legami affettivi nel modo che desideri?"),
                q("famiglia", "Quanto sei soddisfatto/a della configurazione attuale dei tuoi rapporti familiari?"),
                q("famiglia", "Quanto sei soddisfatto/a del rispetto che sperimenti nei rapporti familiari?"),
                q("famiglia", "Quanto sei soddisfatto/a del supporto disponibile nei tuoi rapporti familiari?"),
                q("famiglia", "Quanto sei soddisfatto/a della possibilità di mantenere i confini che desideri nei rapporti familiari?"),
                q("socialita", "Quanto sei soddisfatto/a della qualità delle tue amicizie?"),
                q("socialita", "Quanto sei soddisfatto/a delle occasioni che hai per condividere tempo con altre persone?"),
                q("socialita", "Quanto sei soddisfatto/a della rete di persone su cui puoi contare?"),
                q("socialita", "Quanto sei soddisfatto/a del tuo senso di appartenenza a un contesto sociale?"),
                q("salute", "Quanto sei soddisfatto/a della tua salute fisica attuale?"),
                q("salute", "Quanto sei soddisfatto/a dell'energia che hai a disposizione nelle tue giornate?"),
                q("salute", "Quanto sei soddisfatto/a di come la salute ti permette di svolgere le attività quotidiane?"),
                q("salute", "Quanto sei soddisfatto/a di come riesci a prenderti cura dei tuoi bisogni di salute?"),
                q("equilibrio", "Quanto sei soddisfatto/a di quanto è gestibile il carico di stress nella tua vita quotidiana?"),
                q("equilibrio", "Quanto sei soddisfatto/a del tempo che riesci a dedicare al recupero e al riposo?"),
                q("equilibrio", "Quanto sei soddisfatto/a del tempo libero che hai a disposizione?"),
                q("equilibrio", "Quanto sei soddisfatto/a dell'equilibrio tra le richieste quotidiane e i tuoi bisogni personali?"),
                q("direzione", "Quanto sei soddisfatto/a di ciò che stai realizzando nella tua vita?"),
                q("direzione", "Quanto sei soddisfatto/a dello spazio che riesci a dedicare ai tuoi obiettivi personali?"),
                q("direzione", "Quanto sei soddisfatto/a delle opportunità che hai di imparare e crescere?"),
                q("direzione", "Quanto sei soddisfatto/a delle possibilità che intravedi per il tuo futuro?")));

        saveGlobal(id, "LOW", "La soddisfazione per i principali ambiti della vita sembra poco espressa nelle risposte",
                "Le risposte esprimono una soddisfazione contenuta in tutti gli ambiti esplorati. Il profilo riguarda gli ultimi tre mesi e non esclude risorse o momenti positivi non coperti dalle domande.",
                "Un andamento contenuto può riflettere difficoltà reali, transizioni, salute, carichi, relazioni o condizioni materiali e non indica ingratitudine o fallimento. Osserva quali ambiti hanno più peso per te e se alcune domande erano poco applicabili alla tua situazione. Il risultato non è una misura validata, non stabilisce cause e non valuta salute mentale o sicurezza; aree, pesi e soglie sono editoriali. Se la sofferenza persiste o interferisce con la vita quotidiana puoi rivolgerti a un professionista qualificato. In presenza di pensieri di farti del male, intenzione suicidaria o pericolo immediato, contatta il 112 o recati al pronto soccorso.");
        saveGlobal(id, "MIXED", "La soddisfazione per i principali ambiti della vita sembra moderata o variabile",
                "Le risposte collocano la soddisfazione tra livelli contenuti e intermedi, senza ambiti al livello editoriale più alto. Il profilo mostra differenze tra parti della vita che non devono essere trasformate in una classifica.",
                "La variabilità può dipendere da priorità personali, condizioni concrete e differente applicabilità degli ambiti. Considera separatamente ciò che vorresti proteggere, cambiare o comprendere meglio, senza usare la media per cancellare un problema specifico. Le soglie sono editoriali e il risultato non è una misura di felicità, successo, salute mentale o sicurezza. Il bisogno di supporto non dipende dal livello ottenuto. In presenza di pensieri di farti del male, intenzione suicidaria o pericolo immediato, contatta il 112 o recati al pronto soccorso.");
        saveGlobal(id, "FOCUSED", "La soddisfazione per i principali ambiti della vita sembra più espressa in alcuni ambiti",
                "Uno o più ambiti raccolgono giudizi di soddisfazione elevati, mentre altri risultano intermedi o contenuti. Le fonti di soddisfazione appaiono quindi specifiche e non vanno generalizzate automaticamente all'intera vita.",
                "Le aree, i pesi e le soglie sono editoriali. Le aree più positive possono indicare condizioni o relazioni che desideri preservare; quelle più contenute possono riflettere bisogni, vincoli o priorità differenti. Differenze piccole tra barre non hanno significato psicometrico e l'uguale ponderazione non rappresenta ciò che conta di più per te. Il risultato non certifica qualità oggettiva, successo, salute mentale o assenza di sofferenza. Se una difficoltà persiste puoi cercare supporto indipendentemente dalla media. In presenza di pensieri di farti del male, intenzione suicidaria o pericolo immediato, contatta il 112 o recati al pronto soccorso.");
        saveGlobal(id, "BROAD", "La soddisfazione per i principali ambiti della vita sembra ampiamente espressa",
                "Le risposte esprimono una soddisfazione elevata in almeno sette degli otto ambiti esplorati. La configurazione è ampia, ma non significa che ogni esperienza sia positiva o che non esistano difficoltà circoscritte.",
                "Può essere utile riconoscere quali condizioni, relazioni e possibilità sostengono i giudizi espressi e quali aspetti desideri comunque migliorare. Una risposta elevata non dimostra condizioni oggettivamente favorevoli, felicità costante, stabilità futura o assenza di bisogno. Le aree e le soglie sono editoriali e non equivalgono a SWLS, WHOQOL, PWI o statistiche ufficiali. Il supporto resta appropriato quando serve. In presenza di pensieri di farti del male, intenzione suicidaria o pericolo immediato, contatta il 112 o recati al pronto soccorso.");

        saveAreaInsights(id, "attivita",
                "La soddisfazione per l'attività principale risulta contenuta. Considera condizioni, possibilità reali e applicabilità senza trasformare il dato in una valutazione della tua produttività.",
                "La soddisfazione per l'attività principale è intermedia o varia tra i suoi aspetti. Osserva separatamente condizioni, uso delle competenze e opportunità di apprendimento.",
                "La soddisfazione per l'attività principale risulta elevata. Il dato non certifica prestazione, status, stabilità o assenza di carichi.");
        saveAreaInsights(id, "economia",
                "La soddisfazione per condizioni economiche e materiali risulta contenuta. Risorse, abitazione e imprevisti sono condizioni concrete, non indicatori di merito personale.",
                "La soddisfazione economica e materiale è intermedia o differisce tra bisogni, stabilità, abitazione e margine per imprevisti.",
                "La soddisfazione economica e materiale risulta elevata. Non misura reddito, patrimonio, sicurezza futura o assenza di vulnerabilità.");
        saveAreaInsights(id, "affettivita",
                "La soddisfazione per la vita affettiva attuale risulta contenuta. Il dato non stabilisce se sia desiderabile essere in coppia né valuta consenso o sicurezza.",
                "La soddisfazione affettiva è intermedia o varia tra situazione, intimità, confini e possibilità relazionali.",
                "La soddisfazione per la vita affettiva risulta elevata. Non certifica qualità della relazione, compatibilità o sicurezza.");
        saveAreaInsights(id, "famiglia",
                "La soddisfazione per i rapporti familiari risulta contenuta. Distanza, confini o assenza di contatti possono essere protettivi e non indicano un modo sbagliato di vivere la famiglia.",
                "La soddisfazione familiare è intermedia o varia tra configurazione, rispetto, supporto e confini.",
                "La soddisfazione per i rapporti familiari risulta elevata. Non dimostra che ogni legame sia positivo o che non servano confini.");
        saveAreaInsights(id, "socialita",
                "La soddisfazione per amicizie e appartenenza risulta contenuta. Non misura popolarità, estroversione o valore sociale.",
                "La soddisfazione sociale è intermedia o varia tra qualità dei legami, occasioni, supporto e appartenenza.",
                "La soddisfazione per amicizie e appartenenza risulta elevata. Il dato non misura quantità ottimale di contatti o qualità oggettiva della rete.");
        saveAreaInsights(id, "salute",
                "La soddisfazione per salute ed energia risulta contenuta. Non è una diagnosi e può riflettere condizioni o barriere reali che meritano attenzione appropriata.",
                "La soddisfazione per salute ed energia è intermedia o varia tra salute percepita, energia, attività quotidiane e cura dei bisogni.",
                "La soddisfazione per salute ed energia risulta elevata. Non dimostra assenza di malattia, disabilità o necessità di cure.");
        saveAreaInsights(id, "equilibrio",
                "La soddisfazione per tempo, riposo ed equilibrio con lo stress risulta contenuta. Carichi e possibilità di recupero dipendono anche dal contesto.",
                "La soddisfazione per l'equilibrio quotidiano è intermedia o varia tra stress, recupero, tempo libero e bisogni personali.",
                "La soddisfazione per tempo ed equilibrio risulta elevata. Non certifica capacità di coping né esclude periodi di stress intenso.");
        saveAreaInsights(id, "direzione",
                "La soddisfazione per realizzazione e futuro risulta contenuta. Il dato non predice ciò che accadrà e non definisce il tuo successo o valore.",
                "La soddisfazione per direzione e futuro è intermedia o varia tra risultati, obiettivi, crescita e possibilità percepite.",
                "La soddisfazione per realizzazione e futuro risulta elevata. Non certifica risultati oggettivi, stabilità o successo futuro.");
    }

    private void seedPtsdInformationTest() {
        String id = "ptsd-adulti";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Disturbo post-traumatico da stress (PTSD)",
                "Autovalutazione informativa",
                "Esplora la frequenza di esperienze post-traumatiche riferite a un evento o periodo scelto mentalmente come riferimento.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e non diagnostica il PTSD: scegli mentalmente un solo evento o periodo molto minaccioso, senza scriverlo né descriverlo, e riferisci le risposte all'ultimo mese; senza un evento di riferimento il test non è adatto. Se aumenta troppo il disagio puoi interrompere e non devi esporti autonomamente ai ricordi. In caso di pericolo immediato chiama il 112; per violenza o stalking il 1522 offre aiuto gratuito alle donne.",
                version, false,
                "Frequenza complessiva delle esperienze post-traumatiche riferite",
                "Frequenza delle esperienze riferite",
                true, 24).withSeo(
                "Test PTSD per adulti: esperienze post-traumatiche | Spazio Test",
                "Questionario informativo di 24 domande su intrusioni, evitamento, pensieri e umore, attivazione nell'ultimo mese. Non diagnostica il PTSD.")
                .withResponseInstruction("Pensando all'ultimo mese e all'evento o periodo che hai scelto come riferimento, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "Italian validation of the PTSD Checklist for DSM-5 — Di Tella e colleghi", "https://doi.org/10.3390/ijerph19095282", 1);
        saveReference(id, "Trauma exposure and post-traumatic stress disorder in Italy — Carmassi e colleghi", "https://pubmed.ncbi.nlm.nih.gov/25266475/", 2);
        saveReference(id, "PTSD and DSM-5 — National Center for PTSD", "https://www.ptsd.va.gov/professional/treat/essentials/dsm5_ptsd.asp", 3);
        saveReference(id, "Post-traumatic stress disorder — World Health Organization", "https://www.who.int/news-room/fact-sheets/detail/post-traumatic-stress-disorder", 4);
        saveReference(id, "Post-traumatic stress disorder — NICE NG116", "https://www.nice.org.uk/guidance/ng116/chapter/Recommendations", 5);
        saveReference(id, "Guidelines for conditions specifically related to stress — World Health Organization", "https://www.who.int/publications-detail-redirect/9789241505406", 6);

        saveArea(id, "intrusioni", "Ricordi e reazioni intrusive", 1);
        saveArea(id, "evitamento", "Evitamento di contenuti e richiami", 2);
        saveArea(id, "pensieri_umore", "Cambiamenti nei pensieri e nell'umore", 3);
        saveArea(id, "attivazione", "Attivazione e reattività", 4);

        saveQuestions(id, List.of(
                q("intrusioni", "Ricordi dell'evento sono comparsi senza che volessi richiamarli."),
                q("intrusioni", "Ho fatto sogni disturbanti collegati all'evento."),
                q("intrusioni", "Per alcuni momenti ho avuto la sensazione che l'evento stesse accadendo di nuovo."),
                q("intrusioni", "Davanti a un richiamo dell'evento ho provato una forte reazione emotiva."),
                q("intrusioni", "Davanti a un richiamo dell'evento il mio corpo ha reagito con forte attivazione."),
                q("intrusioni", "Un'immagine legata all'evento ha interrotto ciò che stavo facendo."),
                q("evitamento", "Ho cercato di non pensare all'evento."),
                q("evitamento", "Ho evitato di parlare dell'evento."),
                q("evitamento", "Ho cercato di allontanare le emozioni collegate all'evento."),
                q("evitamento", "Ho evitato luoghi che mi ricordavano l'evento."),
                q("evitamento", "Ho evitato attività che richiamavano l'evento."),
                q("evitamento", "Ho evitato persone associate al ricordo dell'evento."),
                q("pensieri_umore", "Mi sono giudicato/a negativamente a causa dell'evento."),
                q("pensieri_umore", "Ho percepito il mondo come meno sicuro dopo l'evento."),
                q("pensieri_umore", "Mi sono attribuito/a la colpa per ciò che è accaduto."),
                q("pensieri_umore", "Ho perso interesse per attività che prima erano importanti per me."),
                q("pensieri_umore", "Mi sono sentito/a distante dalle persone importanti per me."),
                q("pensieri_umore", "Ho faticato a provare emozioni piacevoli."),
                q("attivazione", "Sono rimasto/a in allerta anche senza segnali immediati di pericolo."),
                q("attivazione", "Ho reagito con forte spavento a uno stimolo improvviso."),
                q("attivazione", "Mi sono irritato/a più facilmente."),
                q("attivazione", "Ho avuto reazioni di rabbia difficili da fermare."),
                q("attivazione", "Ho avuto difficoltà a concentrarmi."),
                q("attivazione", "Ho avuto difficoltà a mantenere un sonno regolare.")));

        saveGlobal(id, "LOW", "Le esperienze post-traumatiche esplorate sembrano poco presenti nelle risposte",
                "Ricordi e reazioni intrusive, evitamento, cambiamenti nei pensieri e nell'umore e attivazione risultano poco frequenti nell'ultimo mese. Questo andamento non esclude un singolo episodio intenso, dissociazione, disagio, interferenza o esperienze non coperte dagli item.",
                "Una frequenza contenuta può dipendere dal tempo trascorso, dai richiami incontrati e dal contesto e non dimostra che l'evento non abbia avuto effetti importanti. Osserva eventuali episodi intensi, limitazioni, sonno e sicurezza senza costringerti a ricostruire l'accaduto o a esporti ai ricordi. Il risultato non stabilisce se l'evento soddisfi i criteri di esposizione, non diagnostica il PTSD, non distingue reazioni acute o altre condizioni e non valuta la sicurezza; le soglie sono esclusivamente editoriali. Se il disagio persiste o interferisce con la vita quotidiana, puoi rivolgerti a un professionista qualificato. In caso di pericolo immediato o impossibilità di mantenerti al sicuro contatta il 112; per aiuto o consiglio su violenza e stalking è disponibile il 1522.");
        saveGlobal(id, "MIXED", "Le esperienze post-traumatiche esplorate sembrano presenti in modo variabile tra le aree",
                "Le esperienze compaiono con frequenze diverse tra intrusioni, evitamento, pensieri e umore, attivazione, senza aree al livello editoriale più alto. La variabilità descrive l'ultimo mese e può riflettere situazioni o richiami differenti.",
                "Il profilo può cambiare con il contesto, il tempo dall'evento, la sicurezza attuale, il sonno, la salute e le condizioni concomitanti. Consulta le aree nel loro ordine teorico senza trasformarle in una classifica o attribuire significato clinico a differenze piccole. Il risultato non stabilisce se l'evento soddisfi i criteri di esposizione, non diagnostica il PTSD, non distingue reazioni acute o altre condizioni e non valuta la sicurezza; le soglie sono esclusivamente editoriali. Se il disagio persiste o interferisce con la vita quotidiana, puoi rivolgerti a un professionista qualificato. In caso di pericolo immediato o impossibilità di mantenerti al sicuro contatta il 112; per aiuto o consiglio su violenza e stalking è disponibile il 1522.");
        saveGlobal(id, "FOCUSED", "Le esperienze post-traumatiche esplorate sembrano più presenti in una o due aree",
                "Una o due famiglie di esperienze risultano più frequenti, mentre le altre sono più contenute o dipendenti dal contesto. Il profilo orienta l'osservazione verso aree specifiche e non descrive automaticamente un quadro generale.",
                "Può essere utile osservare quando compaiono le aree emergenti, da quanto persistono e se incidono su sonno, relazioni, studio, lavoro o attività quotidiane. Un'area frequente non equivale a un criterio clinico e le quattro aree originali non sostituiscono una valutazione di esposizione, durata, interferenza e alternative. Il risultato non stabilisce se l'evento soddisfi i criteri di esposizione, non diagnostica il PTSD, non distingue reazioni acute o altre condizioni e non valuta la sicurezza; le soglie sono esclusivamente editoriali. Se il disagio persiste o interferisce, puoi rivolgerti a un professionista qualificato. In caso di pericolo immediato o impossibilità di mantenerti al sicuro contatta il 112; per aiuto o consiglio su violenza e stalking è disponibile il 1522.");
        saveGlobal(id, "BROAD", "Le esperienze post-traumatiche esplorate sembrano frequentemente presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro famiglie esplorate. Nell'ultimo mese, l'andamento appare quindi ampio tra intrusioni, evitamento, pensieri e umore oppure attivazione, senza rappresentare una misura di gravità.",
                "L'ampiezza rende utile considerare persistenza, interferenza, contesto e sicurezza con un professionista qualificato, senza dedurre una diagnosi o una probabilità dal profilo. Esistono interventi con evidenze per il PTSD, ma richiedono valutazione e professionisti formati: il test non prescrive tecniche e non invita a esporsi autonomamente ai ricordi. Il risultato non stabilisce se l'evento soddisfi i criteri di esposizione, non diagnostica il PTSD, non distingue reazioni acute o altre condizioni e non valuta la sicurezza; le soglie sono esclusivamente editoriali. In caso di pericolo immediato o impossibilità di mantenerti al sicuro contatta il 112; per aiuto o consiglio su violenza e stalking è disponibile il 1522.");

        saveAreaInsights(id, "intrusioni",
                "Ricordi involontari, sogni, sensazione di rivivere e reazioni ai richiami risultano poco frequenti. Un episodio isolato intenso può comunque essere importante e non viene rappresentato dalla sola media.",
                "Ricordi o reazioni intrusive compaiono in alcune occasioni. La frequenza può dipendere dai richiami incontrati e non stabilisce accuratezza del ricordo, dissociazione o causa delle esperienze.",
                "Ricordi o reazioni intrusive risultano frequenti. Questo descrive le risposte nell'ultimo mese e non equivale al relativo criterio diagnostico né distingue PTSD, dissociazione o altre spiegazioni.");
        saveAreaInsights(id, "evitamento",
                "Tentativi di evitare pensieri, emozioni, conversazioni, luoghi, attività o persone associate risultano poco frequenti. Il dato non stabilisce se i richiami siano sicuri né esclude un episodio circoscritto.",
                "L'evitamento compare in alcune situazioni. Può proteggere da un pericolo attuale oppure limitare la vita in contesti ormai sicuri, distinzione che il questionario non effettua.",
                "L'evitamento di contenuti interni o richiami esterni risulta frequente. Non affrontare autonomamente situazioni pericolose o ricordi intensi sulla base del livello mostrato.");
        saveAreaInsights(id, "pensieri_umore",
                "Giudizi negativi, colpa, riduzione dell'interesse, distanza e difficoltà con emozioni piacevoli risultano poco frequenti. Questo non esclude depressione, lutto, dissociazione o altre difficoltà.",
                "Cambiamenti nei pensieri o nell'umore compaiono con frequenza intermedia. Contesto, perdite, salute e altre condizioni possono contribuire senza identificare una causa.",
                "Cambiamenti nei pensieri o nell'umore risultano frequenti. L'area non distingue PTSD, depressione, lutto, dolore, dissociazione o condizioni mediche.");
        saveAreaInsights(id, "attivazione",
                "Allerta, spavento, irritabilità, rabbia, difficoltà di concentrazione e sonno risultano poco frequenti. Il dato non esclude problemi circoscritti o cause diverse.",
                "Attivazione o reattività compaiono in alcune situazioni. Sicurezza attuale, sonno, sostanze, farmaci, dolore e salute possono influire sulle risposte.",
                "Attivazione o reattività risultano frequenti. Questo non misura pericolosità e non distingue PTSD, ansia, insonnia, ADHD, dolore o cause mediche.");
    }

    private void seedAttachmentStylesInformationTest() {
        String id = "stili-attaccamento";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Qual è il mio stile di attaccamento nelle relazioni?",
                "Autovalutazione informativa",
                "Esplora ansia ed evitamento in una relazione e la vicinanza delle risposte a quattro orientamenti di attaccamento adulto.",
                "7 min · 24 domande",
                "Questo questionario per adulti è informativo: scegli la relazione sentimentale attuale o quella significativa più recente e riferisci tutte le risposte alla stessa relazione. Il risultato descrive ansia ed evitamento, non una diagnosi, un'identità fissa o la qualità della relazione. Nessun orientamento giustifica controllo, minacce o violenza: nelle emergenze chiama il 112; il 1522 aiuta gratuitamente le donne vittime di violenza e stalking.",
                version, false,
                "",
                "Rappresentatività nella relazione scelta",
                true, 25).withSeo(
                "Test stile di attaccamento nelle relazioni | Spazio Test",
                "Questionario informativo di 24 domande su ansia, evitamento e quattro orientamenti di attaccamento adulto. Non assegna diagnosi o stili permanenti.")
                .withResponseInstruction("Pensando alla relazione che hai scelto come riferimento, quanto questa affermazione descrive il tuo modo abituale di viverla?")
                .withScoringModel("ATTACHMENT_DIMENSIONAL")
                .withAnswerScale("AGREEMENT"));

        saveReference(id, "Attachment styles among young adults — Bartholomew e Horowitz",
                "https://pubmed.ncbi.nlm.nih.gov/1920064/", 1);
        saveReference(id, "Italian validation of the ECR-R — Busonera e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/25074302/", 2);
        saveReference(id, "Italian validation of the ECR-12 — Brugnera e colleghi",
                "https://pmc.ncbi.nlm.nih.gov/articles/PMC7453162/", 3);
        saveReference(id, "Are adult attachment styles categorical or dimensional? — Fraley e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/25559192/", 4);
        saveReference(id, "Adult Attachment, Stress, and Romantic Relationships — Simpson e Rholes",
                "https://pmc.ncbi.nlm.nih.gov/articles/PMC4845754/", 5);
        saveReference(id, "Within-person variation in attachment — Girme e colleghi",
                "https://pmc.ncbi.nlm.nih.gov/articles/PMC5820166/", 6);

        saveArea(id, "ansia", "Ansia di attaccamento nella relazione", 1);
        saveArea(id, "evitamento", "Evitamento della vicinanza nella relazione", 2);

        saveQuestions(id, List.of(
                q("ansia", "Temo che l'altra persona possa smettere di volere la relazione."),
                q("ansia", "Un segnale di distanza mi porta a dubitare della stabilità del legame."),
                q("ansia", "Ho bisogno di conferme che la relazione continuerà."),
                q("ansia", "Quando non ricevo risposta, penso che l'altra persona si stia allontanando."),
                q("ansia", "Cerco rassicurazioni sul valore che ho per l'altra persona."),
                q("ansia", "Durante un conflitto sento urgente ristabilire subito la vicinanza."),
                q("ansia", "Se percepisco freddezza, aumento i tentativi di contatto."),
                q("ansia", "Fatico a calmarmi finché non ricevo un segnale di disponibilità."),
                q("ansia", "Confronto l'affetto che ricevo con quello che vorrei ricevere."),
                q("ansia", "Interpreto una minore iniziativa come segnale di minore interesse."),
                q("ansia", "Il mio valore nella relazione dipende molto da come l'altra persona mi considera."),
                q("ansia", "Rimango attento/a ai possibili segnali di rifiuto."),
                q("evitamento", "Mi sento a disagio quando la vicinanza emotiva diventa intensa."),
                q("evitamento", "Tengo per me vissuti personali anche quando vorrei essere compreso/a."),
                q("evitamento", "Limito ciò che mostro di vulnerabile all'altra persona."),
                q("evitamento", "Quando l'altra persona cerca maggiore intimità, sento il bisogno di creare distanza."),
                q("evitamento", "Preferisco affrontare da solo/a una difficoltà anziché affidarmi all'altra persona."),
                q("evitamento", "Mi è difficile chiedere conforto all'altra persona."),
                q("evitamento", "Evito di dipendere dall'altra persona anche quando potrebbe aiutarmi."),
                q("evitamento", "Quando l'altra persona conta su di me emotivamente, mi sento sotto pressione."),
                q("evitamento", "Durante un conflitto mi chiudo invece di condividere ciò che provo."),
                q("evitamento", "Ridimensiono l'importanza della relazione quando mi sento molto coinvolto/a."),
                q("evitamento", "Dopo un momento di forte vicinanza, cerco più distanza."),
                q("evitamento", "Quando sento di aver bisogno dell'altra persona, cerco di non pensarci.")));

        String commonLimit = "Il risultato riguarda soltanto la relazione scelta e non assegna uno stile vero, esclusivo o permanente. Non valuta l'altra persona, non spiega le cause e non misura qualità, compatibilità, violenza o sicurezza della relazione; distanza e rassicurazione possono avere significati diversi secondo il contesto reale. Le distanze dai prototipi e i margini usati sono scelte editoriali originali, non cut-off delle ECR e non producono probabilità, percentili o diagnosi. Nessun orientamento giustifica controllo, pressioni o violazioni del consenso; per una difficoltà persistente puoi rivolgerti a un professionista qualificato. In caso di pericolo immediato contatta il 112; per aiuto o consiglio su violenza e stalking è disponibile il 1522.";

        saveGlobal(id, "SECURE", "Le risposte sono più compatibili con un orientamento sicuro nelle relazioni",
                "Rispetto alla relazione scelta, ansia ed evitamento risultano più vicini al vertice basso-basso del modello editoriale. Le affermazioni su preoccupazione persistente e protezione attraverso la distanza descrivono quindi meno il modo abituale riferito di vivere questo legame.",
                "La vicinanza al prototipo sicuro può corrispondere a minore preoccupazione persistente per la disponibilità e minore bisogno di proteggersi dall'intimità. Non certifica fiducia, reciprocità, abilità relazionali o assenza di difficoltà: il questionario contiene item di insicurezza e un valore contenuto non misura direttamente tutte le risorse di una relazione. " + commonLimit);
        saveGlobal(id, "ANXIOUS_PREOCCUPIED", "Le risposte sono più compatibili con un orientamento ansioso-preoccupato nelle relazioni",
                "Ansia di attaccamento più espressa ed evitamento più contenuto avvicinano le risposte al prototipo ansioso-preoccupato. Nella relazione scelta possono risultare più rappresentative attenzione alla disponibilità, timore della distanza e ricerca di vicinanza o rassicurazione.",
                "Questo andamento può emergere soprattutto quando il legame sembra incerto o la risposta dell'altra persona è difficile da leggere. Non stabilisce che le preoccupazioni siano infondate e non attribuisce automaticamente il loro significato alla storia o alla personalità di chi compila. " + commonLimit);
        saveGlobal(id, "DISMISSING_AVOIDANT", "Le risposte sono più compatibili con un orientamento evitante-distanziante nelle relazioni",
                "Evitamento più espresso e ansia più contenuta avvicinano le risposte al prototipo evitante-distanziante. Nella relazione scelta possono risultare più rappresentativi protezione dell'autonomia, minore condivisione della vulnerabilità e riluttanza ad affidarsi.",
                "La distanza può essere una strategia abituale, una risposta al contesto o una protezione davanti a una relazione poco affidabile o non sicura. Il profilo non implica assenza di emozioni, incapacità di amare, introversione o scelta relazionale sbagliata. " + commonLimit);
        saveGlobal(id, "FEARFUL_AVOIDANT", "Le risposte sono più compatibili con un orientamento timoroso-evitante nelle relazioni",
                "Ansia ed evitamento più espressi avvicinano le risposte al prototipo timoroso-evitante. Nella relazione scelta possono coesistere desiderio di vicinanza, preoccupazione per disponibilità o perdita e protezione attraverso distanza o minore vulnerabilità.",
                "La compresenza delle due dimensioni può tradursi in avvicinamento e allontanamento secondo situazione, fiducia e segnali ricevuti. Non equivale ad attaccamento disorganizzato, trauma, disturbo di personalità o impossibilità di costruire relazioni soddisfacenti. " + commonLimit);
        saveGlobal(id, "INTERMEDIATE_SECURE_ANXIOUS", "Le risposte mostrano caratteristiche intermedie tra orientamento sicuro e ansioso-preoccupato",
                "I prototipi sicuro e ansioso-preoccupato risultano troppo vicini per indicarne uno come nettamente prevalente. L'evitamento appare relativamente contenuto, mentre preoccupazione e bisogno di rassicurazione possono descrivere la relazione in modo variabile.",
                "La vicinanza può essere generalmente accessibile e accompagnarsi in alcune situazioni a maggiore vigilanza sulla disponibilità o continuità del legame. Comportamento dell'altra persona, conflitti e momenti di separazione possono spostare le risposte senza trasformarle in un'identità. " + commonLimit);
        saveGlobal(id, "INTERMEDIATE_SECURE_DISMISSING", "Le risposte mostrano caratteristiche intermedie tra orientamento sicuro ed evitante-distanziante",
                "I prototipi sicuro ed evitante-distanziante risultano troppo vicini per indicarne uno come nettamente prevalente. L'ansia appare relativamente contenuta, mentre apertura alla vicinanza e protezione dell'autonomia possono cambiare tra situazioni.",
                "Alcuni momenti possono essere vissuti con agio nella vicinanza e altri con maggiore bisogno di distanza, riservatezza o autosufficienza. Fiducia, richieste reciproche e sicurezza reale sono necessari per comprendere il significato della variazione. " + commonLimit);
        saveGlobal(id, "INTERMEDIATE_ANXIOUS_FEARFUL", "Le risposte mostrano caratteristiche intermedie tra orientamento ansioso-preoccupato e timoroso-evitante",
                "I prototipi ansioso-preoccupato e timoroso-evitante risultano troppo vicini per indicarne uno come nettamente prevalente. L'ansia appare più espressa, mentre la tendenza a cercare o evitare la vicinanza può dipendere dalle situazioni.",
                "La ricerca di rassicurazione può accompagnarsi a maggiore distanza quando aumentano vulnerabilità, conflitto o incertezza. Il questionario non determina se questo andamento dipenda dalla persona, dall'altra parte, dalla loro interazione o da un pericolo reale. " + commonLimit);
        saveGlobal(id, "INTERMEDIATE_DISMISSING_FEARFUL", "Le risposte mostrano caratteristiche intermedie tra orientamento evitante-distanziante e timoroso-evitante",
                "I prototipi evitante-distanziante e timoroso-evitante risultano troppo vicini per indicarne uno come nettamente prevalente. L'evitamento appare più espresso, mentre preoccupazione per perdita o rifiuto può essere contenuta o cambiare secondo il contesto.",
                "La distanza può essere accompagnata da livelli variabili di attenzione alla disponibilità dell'altra persona, anche se tali preoccupazioni non sono sempre mostrate o ricercate consapevolmente. Questo non stabilisce disinteresse, intenzioni o qualità del legame. " + commonLimit);
        saveGlobal(id, "INTERMEDIATE_MULTIPLE", "Le risposte mostrano caratteristiche intermedie tra più orientamenti di attaccamento",
                "La posizione è vicina al centro del modello e le distanze tra i quattro prototipi risultano troppo simili per indicare una prevalenza leggibile. Ansia ed evitamento descrivono quindi in parte la relazione senza avvicinarla nettamente a un singolo vertice.",
                "Questo può riflettere risposte dipendenti dalle situazioni, una combinazione non ben rappresentata dai quattro prototipi o i limiti del set originale di item. Non è un risultato incoerente e non deve essere forzato in una categoria soltanto per ottenere un'etichetta. " + commonLimit);

        saveAreaInsights(id, "ansia",
                "Preoccupazione per disponibilità, rifiuto o perdita e ricerca urgente di rassicurazione risultano poco rappresentative. Questo non certifica sicurezza né esclude timori circoscritti o segnali reali della relazione.",
                "Preoccupazione e ricerca di rassicurazione descrivono in parte il modo di vivere la relazione. Possono variare secondo situazioni, conflitti, separazioni e segnali ricevuti dall'altra persona.",
                "Preoccupazione per il legame, vigilanza ai segnali e bisogno di rassicurazione risultano molto rappresentativi. Il dato non stabilisce se i timori siano fondati né identifica la loro causa.");
        saveAreaInsights(id, "evitamento",
                "Distanza, disagio con intimità e difficoltà ad affidarsi risultano poco rappresentativi. Questo non certifica apertura, reciprocità, fiducia o qualità della relazione.",
                "Protezione dell'autonomia e disponibilità alla vicinanza descrivono la relazione in modo variabile. Fiducia, conflitto, richieste reciproche e sicurezza reale possono incidere.",
                "Distanza, limitazione della vulnerabilità e riluttanza ad affidarsi risultano molto rappresentative. Il dato non implica assenza di affetto, introversione o incapacità relazionale.");

        saveStyle(id, "SECURE", "Prototipo con ansia ed evitamento contenuti: descrive maggiore agio con vicinanza e affidamento senza certificare qualità, reciprocità o sicurezza del legame.");
        saveStyle(id, "ANXIOUS_PREOCCUPIED", "Prototipo con ansia più espressa ed evitamento contenuto: descrive attenzione alla disponibilità e ricerca di vicinanza senza stabilire cause o fondatezza dei timori.");
        saveStyle(id, "DISMISSING_AVOIDANT", "Prototipo con ansia contenuta ed evitamento più espresso: descrive protezione attraverso autonomia e distanza senza implicare disinteresse o assenza di emozioni.");
        saveStyle(id, "FEARFUL_AVOIDANT", "Prototipo con ansia ed evitamento più espressi: descrive possibile coesistenza di bisogno di vicinanza e protezione attraverso distanza, senza equivalere a disorganizzazione o diagnosi.");
    }

    private void seedLimerenceInformationTest() {
        String id = "limerenza";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Limerenza: quando l'innamoramento diventa ossessivo?",
                "Autovalutazione informativa",
                "Esplora quanto pensieri persistenti, bisogno di reciprocità, idealizzazione e impatto quotidiano siano presenti verso una persona specifica.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, non diagnostico né clinicamente validato: riferisci tutte le risposte alla stessa persona e agli ultimi tre mesi. Non stabilisce limerenza, OCD, dipendenza, reciprocità o consenso e un innamoramento intenso non è di per sé patologico. Se temi di non rispettare confini o un rifiuto, interrompi i contatti non desiderati e cerca supporto; in caso di pericolo immediato chiama il 112, mentre chi subisce stalking può rivolgersi al 1522.",
                version, false,
                "Presenza complessiva delle dinamiche esplorate",
                "Presenza delle esperienze nell'area",
                true, 26).withSeo(
                "Test sulla limerenza online: 24 domande | Spazio Test",
                "Questionario informativo sulla limerenza: pensieri persistenti, reciprocità, idealizzazione e impatto quotidiano. 24 domande; non diagnostico.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e alla stessa persona, con quale frequenza ti è capitato?"));

        saveReference(id, "Development and Validation of the Limerence Questionnaire (LQ-11) — Marshall e colleghi",
                "https://doi.org/10.1177/00332941251394980", 1);
        saveReference(id, "Limerence, Hidden Obsession, Fixation, and Rumination — Bradbury, Short e Bleakley",
                "https://doi.org/10.1007/s11896-024-09674-x", 2);
        saveReference(id, "Exploring the Lived-Experience of Limerence — Willmott e Bentley",
                "https://doi.org/10.46743/2160-3715/2015.1420", 3);
        saveReference(id, "What fuels passion? — Carswell e Impett",
                "https://doi.org/10.1111/spc3.12629", 4);
        saveReference(id, "La rete dei servizi per la salute mentale — Ministero della Salute",
                "https://www.salute.gov.it/new/it/tema/salute-mentale/la-rete-dei-servizi-la-salute-mentale/", 5);

        saveArea(id, "focalizzazione", "Pensieri intrusivi e focalizzazione", 1);
        saveArea(id, "reciprocita", "Reciprocità e oscillazioni emotive", 2);
        saveArea(id, "idealizzazione", "Idealizzazione e interpretazione dei segnali", 3);
        saveArea(id, "impatto", "Azioni, confini e impatto quotidiano", 4);

        saveQuestions(id, List.of(
                q("focalizzazione", "I pensieri su questa persona hanno interrotto ciò che stavo facendo."),
                q("focalizzazione", "Ho ripercorso mentalmente conversazioni avute con questa persona."),
                q("focalizzazione", "Questa persona è comparsa nei miei pensieri senza che lo decidessi."),
                q("focalizzazione", "Ho faticato a riportare l'attenzione su altro dopo aver pensato a questa persona."),
                q("focalizzazione", "Ho dedicato molto tempo a immaginare possibili incontri con questa persona."),
                q("focalizzazione", "Mi sono accorto/a che gran parte del mio spazio mentale era occupato da questa persona."),
                q("reciprocita", "Ho sentito un bisogno urgente di sapere cosa provasse questa persona per me."),
                q("reciprocita", "L'attesa di un suo messaggio o contatto mi ha tenuto in tensione."),
                q("reciprocita", "Il mio umore è cambiato in base ai segnali di interesse che percepivo."),
                q("reciprocita", "Un suo gesto di attenzione ha prodotto in me uno slancio emotivo molto forte."),
                q("reciprocita", "Una sua distanza percepita mi ha fatto sentire respinto/a."),
                q("reciprocita", "Ho cercato rassicurazioni sulla possibilità che i miei sentimenti fossero ricambiati."),
                q("idealizzazione", "Ho attribuito un significato romantico a segnali che potevano avere più interpretazioni."),
                q("idealizzazione", "Ho immaginato qualità di questa persona che conoscevo solo in parte."),
                q("idealizzazione", "Ho costruito nella mente scene di una relazione che non erano ancora accadute."),
                q("idealizzazione", "Ho dato più peso agli indizi favorevoli che a quelli contrari alla relazione desiderata."),
                q("idealizzazione", "Ho confrontato altre persone con l'immagine che avevo di questa persona."),
                q("idealizzazione", "Ho mantenuto speranza in una relazione nonostante informazioni che la rendevano poco plausibile."),
                q("impatto", "Ho controllato profili, chat o aggiornamenti per sapere cosa facesse questa persona."),
                q("impatto", "Ho cercato informazioni su questa persona attraverso conoscenze comuni."),
                q("impatto", "Ho modificato i miei programmi sperando di incontrare o sentire questa persona."),
                q("impatto", "Ho cercato un nuovo contatto anche quando quello precedente non aveva ricevuto risposta."),
                q("impatto", "Ho trascurato un'attività importante perché la mia attenzione era rivolta a questa persona."),
                q("impatto", "I pensieri su questa persona hanno reso più difficile dormire.")));

        String commonSafety = "Il risultato non diagnostica limerenza, OCD o dipendenza, non accerta reciprocità o consenso e usa soglie esclusivamente editoriali. "
                + "Se pensieri o azioni causano sofferenza, interferenza o difficoltà a rispettare confini e rifiuti, confrontati con un professionista e interrompi i contatti non desiderati; in caso di pericolo immediato chiama il 112. "
                + "Se subisci controllo, contatti indesiderati o stalking, puoi rivolgerti al 1522.";

        saveGlobal(id, "LOW",
                "Le dinamiche associate alla limerenza sembrano molto poco presenti nelle tue risposte",
                "Pensieri intrusivi, bisogno di reciprocità, idealizzazione e impatto risultano poco frequenti in tutte e quattro le aree. Negli ultimi tre mesi non emerge quindi una configurazione diffusa delle esperienze esplorate verso la persona scelta.",
                "Questo andamento non esclude un episodio intenso, una difficoltà circoscritta o comportamenti non rappresentati dalla media. Considera eventuali momenti specifici, cambiamenti recenti e l'effetto concreto su attenzione, sonno, responsabilità e relazioni. " + commonSafety);
        saveGlobal(id, "MIXED",
                "Le dinamiche associate alla limerenza sembrano presenti in modo variabile",
                "Le risposte descrivono frequenze diverse tra focalizzazione, reciprocità, idealizzazione e impatto, senza aree al livello editoriale più alto. Le esperienze possono quindi dipendere da momenti, segnali o contesti specifici.",
                "La variabilità può riguardare ciò che accade internamente, le informazioni disponibili o il modo in cui reagisci a vicinanza e distanza percepite. Osserva la sequenza tra evento, interpretazione, impulso e conseguenza senza dedurre le intenzioni dell'altra persona. " + commonSafety);
        saveGlobal(id, "FOCUSED",
                "Le dinamiche associate alla limerenza sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta quindi verso aspetti specifici senza descrivere ogni pensiero, emozione o comportamento allo stesso modo.",
                "Consulta le aree emergenti per distinguere focalizzazione mentale, bisogno di reciprocità, interpretazioni e conseguenze concrete. È utile osservare persistenza, possibilità di spostare l'attenzione e rispetto dei limiti, senza trasformare una differenza tra barre in una spiegazione clinica. " + commonSafety);
        saveGlobal(id, "BROAD",
                "Le dinamiche associate alla limerenza sembrano molto presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree esplorate. Focalizzazione, bisogno di reciprocità, idealizzazione oppure impatto possono quindi formare una configurazione ampia negli ultimi tre mesi, senza rappresentare una misura di gravità.",
                "Considera quanto l'andamento persista, quali situazioni lo attivino e se limiti sonno, responsabilità, relazioni o libertà di scelta. Un confronto professionale può aiutare a distinguere innamoramento intenso, ruminazione, ansia, OCD, difficoltà relazionali e altre spiegazioni senza presupporre una causa. " + commonSafety);

        saveAreaInsights(id, "focalizzazione",
                "Pensieri involontari, ripasso mentale e difficoltà a spostare l'attenzione risultano poco frequenti. Un episodio circoscritto può comunque essere significativo e non viene rappresentato dalla sola media.",
                "La persona occupa l'attenzione in alcune situazioni o periodi. Osserva durata, trigger e possibilità di tornare intenzionalmente alle attività senza chiamare questi pensieri ossessioni cliniche.",
                "Pensieri, fantasie o ripassi mentali risultano frequenti e possono assorbire molto spazio attentivo. L'area non diagnostica OCD e non stabilisce cause, controllo volontario o interferenza clinica.");
        saveAreaInsights(id, "reciprocita",
                "Attesa, rassicurazione e variazioni emotive legate alla reciprocità percepita risultano poco frequenti. Questo non accerta ciò che l'altra persona prova o comunica.",
                "In alcuni momenti vicinanza, distanza o attesa influenzano il tono emotivo. È utile distinguere fatti osservabili, interpretazioni e bisogno di certezza senza dedurre intenzioni.",
                "Il bisogno di reciprocità e le reazioni a segnali percepiti risultano frequenti. Il punteggio non dimostra dipendenza, attaccamento ansioso o reciprocità reale e non sostituisce il consenso esplicito.");
        saveAreaInsights(id, "idealizzazione",
                "Scenari immaginati, lettura di segnali ambigui e selezione degli indizi risultano poco frequenti. Non indica che ogni interpretazione sia accurata.",
                "In alcune situazioni l'immagine desiderata della relazione orienta la lettura delle informazioni. Osserva quanto conosci direttamente e quali alternative restano possibili.",
                "Idealizzazione, scenari anticipati o attenzione selettiva ai segnali risultano frequenti. L'area non diagnostica delirio e non giudica la sincerità dei sentimenti, ma invita a separare desiderio e informazioni disponibili.");
        saveAreaInsights(id, "impatto",
                "Controlli, ricerca di contatto e conseguenze su attività o sonno risultano poco frequenti. Anche un singolo contatto non desiderato o il mancato rispetto di un limite resta importante indipendentemente dalla media.",
                "In alcune occasioni attenzione e azioni verso la persona incidono su programmi, contatti o quotidianità. Considera intenzionalità, conseguenze e confini espressi senza usare il livello come autorizzazione.",
                "Controlli, tentativi di contatto o interferenze quotidiane risultano frequenti. Il dato non predice stalking o pericolosità: contatti, sorveglianza o avvicinamenti non desiderati vanno interrotti e discussi subito con un professionista.");
    }

    private void seedParentificationInformationTest() {
        String id = "parentificazione";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Parentificazione: eri il genitore dei tuoi genitori?",
                "Autovalutazione informativa",
                "Ripensa alle responsabilità pratiche ed emotive assunte verso genitori o caregiver durante la crescita e allo spazio rimasto per i tuoi bisogni.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e non validato: ripensa al periodo prima dei 18 anni in cui vivevi con genitori o caregiver. Esplora responsabilità pratiche ed emotive, confini e spazio per i tuoi bisogni; aiutare in famiglia non equivale da solo a parentificazione e il ricordo può essere incompleto. Non formula diagnosi, non attribuisce colpe né dimostra cause degli eventuali vissuti attuali; puoi interromperti e cercare supporto se emergono disagio o ricordi difficili.",
                version, false,
                "Presenza complessiva delle esperienze esplorate",
                "Presenza delle esperienze nell'area",
                true, 27).withSeo(
                "Test sulla parentificazione: 24 domande | Spazio Test",
                "Questionario informativo per adulti sulle responsabilità familiari assunte durante la crescita, l'inversione dei ruoli e lo spazio per i propri bisogni.")
                .withResponseInstruction("Ripensando al periodo prima dei 18 anni in cui vivevi con genitori o caregiver, con quale frequenza ti capitava?"));

        saveReference(id, "Parentification Vulnerability, Reactivity, Resilience, and Thriving — Dariotis e colleghi",
                "https://doi.org/10.3390/ijerph20136197", 1);
        saveReference(id, "Parentification Among Young Carers: A Concept Analysis — Hendricks e colleghi",
                "https://doi.org/10.1007/s10560-021-00784-7", 2);
        saveReference(id, "Assessing Family Caregiving — Hooper e Doehler",
                "https://doi.org/10.1111/j.1752-0606.2011.00258.x", 3);
        saveReference(id, "Polish Parentification Inventory — Borchet e colleghi",
                "https://doi.org/10.1007/s10826-022-02338-6", 4);
        saveReference(id, "Parentification and distress in Italian adult siblings — Levante e colleghi",
                "https://doi.org/10.3389/fpsyt.2022.1079608", 5);
        saveReference(id, "Positive and negative aspects of parentification — Khafi e colleghi",
                "https://doi.org/10.1016/j.childyouth.2022.106709", 6);
        saveReference(id, "La rete dei servizi per la salute mentale — Ministero della Salute",
                "https://www.salute.gov.it/new/it/tema/salute-mentale/la-rete-dei-servizi-la-salute-mentale/", 7);

        saveArea(id, "pratica", "Responsabilità pratiche e organizzative", 1);
        saveArea(id, "emotiva", "Accudimento emotivo e mediazione", 2);
        saveArea(id, "ruoli", "Inversione dei ruoli e obbligo percepito", 3);
        saveArea(id, "spazio", "Spazio per i propri bisogni e riconoscimento", 4);

        saveQuestions(id, List.of(
                q("pratica", "Gestivo in autonomia attività necessarie al funzionamento della casa."),
                q("pratica", "Mi occupavo di risolvere problemi pratici di un genitore o caregiver."),
                q("pratica", "Gestivo appuntamenti, documenti o pagamenti per la famiglia."),
                q("pratica", "Organizzavo aspetti della vita quotidiana di un genitore o caregiver."),
                q("pratica", "Gli adulti contavano su di me per far funzionare le routine familiari."),
                q("pratica", "Prendevo decisioni sulla casa che di solito spettavano agli adulti."),
                q("emotiva", "Un genitore o caregiver mi confidava preoccupazioni personali."),
                q("emotiva", "Cercavo di calmare un genitore o caregiver quando era in crisi."),
                q("emotiva", "Mi occupavo di sostenere emotivamente un genitore o caregiver."),
                q("emotiva", "Facevo da mediatore nei conflitti tra adulti della famiglia."),
                q("emotiva", "Un genitore o caregiver cercava da me rassicurazione."),
                q("emotiva", "Ascoltavo problemi di coppia o familiari come se fossi un adulto."),
                q("ruoli", "Mi sentivo responsabile del benessere di un genitore o caregiver."),
                q("ruoli", "Sentivo di dover essere io la persona forte in famiglia."),
                q("ruoli", "Mi veniva chiesto di capire problemi che superavano la mia età."),
                q("ruoli", "Un genitore o caregiver si affidava a me per decidere cosa fare."),
                q("ruoli", "Sentivo di non potermi sottrarre alle responsabilità familiari."),
                q("ruoli", "Il sostegno nella relazione andava soprattutto da me verso il genitore o caregiver."),
                q("spazio", "Mettevo da parte le mie preoccupazioni per non pesare su un genitore o caregiver."),
                q("spazio", "Rinunciavo ad attività adatte alla mia età per occuparmi della famiglia."),
                q("spazio", "Le responsabilità familiari riducevano il tempo per le attività della mia età."),
                q("spazio", "I miei bisogni passavano dopo quelli di un genitore o caregiver."),
                q("spazio", "Sentivo che le responsabilità erano troppo pesanti per la mia età."),
                q("spazio", "Il mio impegno per la famiglia riceveva poco riconoscimento dagli adulti.")));

        String commonSafety = "Il risultato descrive ricordi retrospettivi e non dimostra parentificazione, trauma, abuso, neglect, colpa o intenzioni familiari, né spiega eventuali difficoltà adulte. "
                + "Aiutare in famiglia può essere adeguato all'età e al contesto: contano durata, obbligo, sostegno, riconoscimento e spazio per i bisogni. "
                + "Se emergono forte disagio o responsabilità attuali che limitano autonomia e benessere, puoi parlarne con un professionista o un Centro di Salute Mentale; in caso di pericolo immediato chiama il 112 e, per violenza o controllo attuali, puoi contattare il 1522.";

        saveGlobal(id, "LOW",
                "Le esperienze associate alla parentificazione sembrano molto poco presenti nelle tue risposte",
                "Responsabilità pratiche, accudimento emotivo, inversione dei ruoli e riduzione dello spazio personale risultano poco frequenti in tutte le aree. Nel ricordo della crescita non emerge quindi una configurazione diffusa delle esperienze esplorate.",
                "Questo andamento non esclude un periodo circoscritto, un compito molto impegnativo o un episodio importante non rappresentato dalla media. Età, durata, scelta, sostegno, riconoscimento e contesto culturale possono cambiare il significato dell'aiuto familiare. " + commonSafety);
        saveGlobal(id, "MIXED",
                "Le esperienze associate alla parentificazione sembrano presenti in modo variabile",
                "Le risposte cambiano tra responsabilità pratiche, sostegno emotivo, inversione dei ruoli e spazio per i propri bisogni, senza aree al livello editoriale più alto. Il vissuto può quindi essere dipeso da compiti, età o fasi familiari differenti.",
                "Osserva quali responsabilità erano occasionali e quali ricorrenti, se erano scelte o obbligate e quale sostegno adulto le accompagnava. Una distribuzione variabile non permette di ricostruire l'intera famiglia né di stabilire conseguenze nel presente. " + commonSafety);
        saveGlobal(id, "FOCUSED",
                "Le esperienze associate alla parentificazione sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze ricordate con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta verso aspetti specifici senza estenderli automaticamente a tutta la crescita o a ogni relazione familiare.",
                "Consulta le aree emergenti per distinguere compiti pratici, cura emotiva, responsabilità per l'adulto e rinunce personali. Considera quando accadevano, quanto duravano e se esistevano scelta, supporto, riconoscimento e possibilità di tornare a un ruolo adeguato all'età. " + commonSafety);
        saveGlobal(id, "BROAD",
                "Le esperienze associate alla parentificazione sembrano molto presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree esplorate. Nel ricordo della crescita, responsabilità concrete ed emotive possono quindi essersi accompagnate a una marcata inversione dei ruoli o a meno spazio per bisogni e attività dell'età.",
                "Considera ampiezza e durata delle responsabilità, il margine di scelta, il sostegno disponibile e ciò che accadeva quando esprimevi un bisogno. Un confronto professionale può aiutare a ricostruire la storia con più contesto, distinguendo aiuto familiare, necessità temporanee, norme culturali e possibili confini intergenerazionali fragili senza partire da un'etichetta. " + commonSafety);

        saveAreaInsights(id, "pratica",
                "Gestione della casa, problemi, documenti, routine e decisioni adulte risultano poco frequenti. Un singolo compito intenso o un periodo circoscritto può comunque essere importante.",
                "Alcune responsabilità pratiche erano presenti durante la crescita. Il loro significato dipende da età, durata, autonomia richiesta, sostegno adulto e compatibilità con le attività dell'età.",
                "Responsabilità pratiche e organizzative normalmente sostenute dagli adulti risultano frequenti. L'area non stabilisce da sola parentificazione né giudica le necessità della famiglia.");
        saveAreaInsights(id, "emotiva",
                "Confidenze adulte, rassicurazione, regolazione emotiva e mediazione risultano poco frequenti. Questo non misura affetto, empatia o qualità complessiva dei rapporti.",
                "In alcune situazioni offrivi sostegno emotivo o mediazione agli adulti. Osserva contenuto, continuità, possibilità di sottrarti e presenza di altri adulti disponibili.",
                "Sostegno emotivo, rassicurazione o mediazione verso gli adulti risultano frequenti. L'area non diagnostica il caregiver e non dimostra che tu fossi responsabile delle sue emozioni.");
        saveAreaInsights(id, "ruoli",
                "Responsabilità per l'adulto, obbligo e direzione invertita del sostegno risultano poco frequenti. Non certifica che ogni confine familiare fosse adeguato.",
                "In alcune fasi potevi sentirti la persona forte o necessaria per un adulto. Considera età, scelta, aspettative e possibilità reale di affidarti a qualcuno.",
                "Obbligo, responsabilità per il benessere dell'adulto e direzione invertita del sostegno risultano frequenti. Il dato descrive il tuo ricordo e non attribuisce colpa o intenzioni.");
        saveAreaInsights(id, "spazio",
                "Rinunce, bisogni messi da parte, carico e scarso riconoscimento risultano poco frequenti. Non esclude episodi importanti o bisogni rimasti senza risposta.",
                "In alcune situazioni le responsabilità riducevano spazio, tempo o riconoscimento. Osserva quali attività o bisogni venivano rimandati e quali sostegni erano disponibili.",
                "Rinunce, priorità date ai bisogni dell'adulto e peso percepito risultano frequenti. L'area non dimostra trauma o neglect e non stabilisce automaticamente conseguenze adulte.");
    }

    private void seedGaslightingInformationTest() {
        String id = "gaslighting";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Ho subito gaslighting?",
                "Autovalutazione informativa",
                "Osserva in una relazione specifica negazione degli eventi, svalutazione della tua credibilità, ribaltamento della responsabilità e possibili effetti sulla fiducia nel tuo giudizio.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e non validato. Scegli una sola persona e una relazione attuale o passata: esplorerai esperienze riferite, non la verità dei fatti né le intenzioni dell'altra persona. Il risultato non dimostra gaslighting, abuso o violenza e non formula diagnosi; puoi interromperti in qualsiasi momento e cercare supporto se emergono disagio, paura o problemi di sicurezza.",
                version, false,
                "Presenza complessiva delle esperienze esplorate",
                "Presenza delle esperienze nell'area",
                true, 28).withSeo(
                "Test gaslighting: 24 domande informative | Spazio Test",
                "Questionario informativo per adulti su negazione degli eventi, svalutazione, ribaltamento e autodubbio in una relazione specifica; non diagnostico.")
                .withResponseInstruction("Pensando agli ultimi sei mesi di contatto significativo con la persona scelta, o all'intero periodo se più breve, con quale frequenza è accaduto?"));

        saveReference(id, "Defining Gaslighting in Gender-Based Violence — Adair",
                "https://doi.org/10.1177/15248380251344316", 1);
        saveReference(id, "The Gaslighting Relationship Exposure Inventory — Tager-Shafrir e colleghi",
                "https://doi.org/10.1177/02654075241266942", 2);
        saveReference(id, "A qualitative analysis of gaslighting in romantic relationships — Klein e colleghi",
                "https://doi.org/10.1111/pere.12510", 3);
        saveReference(id, "The Sociology of Gaslighting — Sweet",
                "https://doi.org/10.1177/0003122419874843", 4);
        saveReference(id, "Gaslighting Exposure During Emerging Adulthood — Bellomare e colleghi",
                "https://doi.org/10.21500/20112084.6306", 5);
        saveReference(id, "Definizioni e indicatori sulla violenza psicologica — Istat",
                "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", 6);
        saveReference(id, "Understanding Psychological Violence against Women — EIGE",
                "https://eige.europa.eu/publications-resources/publications/understanding-psychological-violence-against-women-need-harmonised-definitions-and-data-eu", 7);
        saveReference(id, "1522 — Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 8);

        saveArea(id, "realta", "Negazione e alterazione degli eventi", 1);
        saveArea(id, "credibilita", "Svalutazione di percezioni ed emozioni", 2);
        saveArea(id, "ribaltamento", "Ribaltamento della responsabilità e pressione", 3);
        saveArea(id, "autonomia", "Autodubbio e riduzione dell'autonomia", 4);

        saveQuestions(id, List.of(
                q("realta", "La persona ha negato di aver detto qualcosa che ricordavo."),
                q("realta", "La persona ha negato di aver compiuto un'azione che ricordavo."),
                q("realta", "La persona ha sostenuto che una sua versione precedente non fosse mai stata diversa."),
                q("realta", "La persona ha affermato che avevo immaginato un episodio di cui parlavo."),
                q("realta", "La persona ha messo in dubbio la mia comprensione anche quando ho citato messaggi o altre tracce."),
                q("realta", "La persona ha presentato una propria incoerenza come prova che io avevo frainteso."),
                q("credibilita", "La persona ha descritto la mia memoria come inaffidabile durante un confronto."),
                q("credibilita", "La persona ha definito esagerate le mie percezioni senza discuterne il contenuto."),
                q("credibilita", "La persona ha usato le mie emozioni per sostenere che il mio giudizio non fosse attendibile."),
                q("credibilita", "La persona ha richiamato miei errori passati per screditare ciò che osservavo nel presente."),
                q("credibilita", "La persona ha sostenuto che anche gli altri mi considerassero confuso o poco credibile."),
                q("credibilita", "La persona ha ridicolizzato il modo in cui ricordavo o descrivevo un episodio."),
                q("ribaltamento", "Quando ho chiesto conto di un comportamento, la conversazione si è spostata sui miei difetti."),
                q("ribaltamento", "Dopo aver espresso una preoccupazione, ho finito per scusarmi io."),
                q("ribaltamento", "La persona ha attribuito a me la responsabilità delle proprie azioni."),
                q("ribaltamento", "La persona ha trattato la mia richiesta di chiarimento come un attacco personale."),
                q("ribaltamento", "La persona ha insistito sulla propria versione finché ho rinunciato a esporre la mia."),
                q("ribaltamento", "La persona ha interrotto il confronto quando non ho accettato la sua ricostruzione."),
                q("autonomia", "Dopo i confronti ho controllato messaggi o appunti per verificare la mia memoria."),
                q("autonomia", "Ho cercato conferme da altre persone per capire se la mia percezione fosse ragionevole."),
                q("autonomia", "Ho esitato a raccontare un episodio per timore di essere definito confuso."),
                q("autonomia", "Mi sono affidato/a alla persona per decidere se le mie emozioni fossero giustificate."),
                q("autonomia", "Ho modificato le mie scelte per evitare nuove discussioni su ciò che era accaduto."),
                q("autonomia", "Mi sono sentito/a meno capace di fidarmi del mio giudizio dopo aver parlato con la persona.")));

        String commonSafety = "Il risultato non accerta i fatti e non dimostra gaslighting, abuso, violenza, diagnosi, intenzioni o colpe; differenze di memoria, conflitto e altri contesti possono produrre esperienze simili. "
                + "Se ti senti confuso, limitato o in difficoltà puoi parlarne con un professionista o una persona fidata, senza affrontare direttamente la situazione se non è sicuro. "
                + "Minacce, paura, violenza, isolamento o controllo meritano attenzione indipendentemente dal punteggio: in caso di pericolo immediato chiama il 112; se sei una donna e vivi violenza o stalking, il 1522 offre orientamento gratuito anche via chat.";

        saveGlobal(id, "LOW",
                "Le esperienze associate al gaslighting sembrano molto poco presenti nelle tue risposte",
                "Negazione degli eventi, svalutazione della credibilità, ribaltamento della responsabilità e autodubbio risultano poco frequenti in tutte le aree. Nella relazione scelta non emerge quindi una configurazione diffusa delle esperienze esplorate nel periodo considerato.",
                "Questo andamento non esclude un singolo episodio importante, una condotta non inclusa o altre forme di controllo o violenza. Disaccordi e differenze di memoria possono avere spiegazioni diverse, ma ciò che provoca paura, limita la libertà o compromette la sicurezza merita attenzione indipendentemente dalla media. " + commonSafety);
        saveGlobal(id, "MIXED",
                "Le esperienze associate al gaslighting sembrano presenti in modo variabile",
                "Le risposte cambiano tra alterazione degli eventi, svalutazione, ribaltamento e possibili effetti sulla fiducia in te, senza aree al livello editoriale più alto. Alcune dinamiche possono quindi comparire in momenti o forme specifiche, mentre altre risultano poco frequenti.",
                "Osserva quali episodi si ripetono, che cosa accade quando chiedi un chiarimento e se puoi mantenere il tuo punto di vista senza pressioni o conseguenze. Può essere utile distinguere fatti osservabili, interpretazioni e impatto, cercando confronto esterno soltanto quando è sicuro. " + commonSafety);
        saveGlobal(id, "FOCUSED",
                "Le esperienze associate al gaslighting sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta verso nuclei specifici senza definire l'intera relazione né stabilire che la persona agisca intenzionalmente.",
                "Consulta le aree emergenti per distinguere negazione dei fatti, delegittimazione, pressione nel confronto ed effetti sul tuo giudizio. Considera ripetizione, durata, asimmetria di potere, possibilità di verificare le informazioni e conseguenze concrete sulla tua autonomia. " + commonSafety);
        saveGlobal(id, "BROAD",
                "Le esperienze associate al gaslighting sembrano molto presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree esplorate. Negazione o svalutazione possono quindi accompagnarsi a pressione nel confronto e minore fiducia nel tuo giudizio, formando una configurazione ampia nel periodo considerato.",
                "Considera quanto queste dinamiche siano ripetute, se limitino decisioni, contatti o libertà e se siano presenti paura, minacce o altre forme di controllo. Un professionista o un servizio specializzato può aiutarti a ricostruire episodi, contesto e opzioni senza partire da un'etichetta; non raccogliere prove e non affrontare la persona se questo potrebbe aumentare il pericolo. " + commonSafety);

        saveAreaInsights(id, "realta",
                "Negazioni, cambi di versione e contraddizioni delle tracce risultano poco frequenti. Non stabilisce che ogni ricordo o disaccordo sia stato chiarito correttamente.",
                "In alcune situazioni la ricostruzione degli eventi veniva negata o modificata. Osserva ripetizione, risposta alle informazioni verificabili e possibilità di confrontare versioni senza pressione.",
                "Negazioni, cambi di versione o attribuzioni di fraintendimento risultano frequenti. L'area descrive la tua esperienza e non decide quale versione dei fatti sia oggettivamente corretta.");
        saveAreaInsights(id, "credibilita",
                "Svalutazione di memoria, percezioni ed emozioni risulta poco frequente. Un episodio umiliante o importante può comunque meritare attenzione.",
                "In alcuni confronti la tua credibilità veniva messa in dubbio invece di discutere il contenuto. Considera tono, ricorrenza, potere e conseguenze sulla possibilità di esprimerti.",
                "La delegittimazione di memoria, percezioni o emozioni risulta frequente. L'area non dimostra intenzione manipolativa né una diagnosi della persona indicata.");
        saveAreaInsights(id, "ribaltamento",
                "Spostamento della responsabilità e pressione per abbandonare il confronto risultano poco frequenti. Non valuta la qualità complessiva dei conflitti nella relazione.",
                "In alcuni confronti la questione si spostava sui tuoi difetti o terminava senza chiarimento. Osserva se puoi porre domande, dissentire e interrompere la conversazione in sicurezza.",
                "Ribaltamento, attribuzione delle azioni altrui e pressione nel confronto risultano frequenti. L'area non stabilisce colpa, intenzione o presenza di controllo coercitivo nel suo insieme.");
        saveAreaInsights(id, "autonomia",
                "Verifiche, ricerca di conferme e minore fiducia nel giudizio risultano poco frequenti. Non esclude disagio, paura o conseguenze non esplorate.",
                "In alcune situazioni cercavi conferme o modificavi il tuo comportamento dopo i confronti. Considera quanto questi effetti persistano e se riducano libertà, contatti o decisioni.",
                "Autodubbio, dipendenza da conferme o adattamento delle scelte risultano frequenti. L'area non dimostra che la relazione ne sia l'unica causa e non diagnostica trauma, ansia o depressione.");
    }

    private void seedLoveBombingInformationTest() {
        String id = "love-bombing";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Ho subito love bombing?",
                "Autovalutazione informativa",
                "Osserva in una fase specifica della relazione intensità delle attenzioni, accelerazione del legame, rispetto dei confini e alternanza con possibili effetti sulla tua autonomia.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e non validato. Scegli una sola relazione romantica e la sua fase iniziale o un riavvicinamento significativo: affetto ed entusiasmo intensi non dimostrano da soli love bombing. Il risultato non accerta manipolazione, abuso, intenzioni o diagnosi dell'altra persona; puoi interromperti e cercare supporto se emergono disagio, paura o problemi di sicurezza.",
                version, false,
                "Presenza complessiva delle dinamiche esplorate",
                "Presenza delle dinamiche nell'area",
                true, 29).withSeo(
                "Test love bombing: 24 domande informative | Spazio Test",
                "Questionario informativo per adulti su attenzioni intense, accelerazione, confini e alternanza in una fase di una relazione romantica; non diagnostico.")
                .withResponseInstruction("Pensando ai primi sei mesi della fase scelta, o all'intera fase se più breve, con quale frequenza accadeva?"));

        saveReference(id, "Love-bombing: A Narcissistic Approach to Relationship Formation — Strutzenberg e colleghi",
                "https://doi.org/10.54119/discovery.zxgc9960", 1);
        saveReference(id, "Turkish Adaptation Study of Love Bombing Scale — Çalışkan Sarı",
                "https://doi.org/10.17336/igusbd.1651349", 2);
        saveReference(id, "Women's Experiences of Coercive Control — Choudhury e colleghi",
                "https://doi.org/10.1007/s10896-025-00970-6", 3);
        saveReference(id, "A qualitative analysis of gaslighting in romantic relationships — Klein e colleghi",
                "https://doi.org/10.1111/pere.12510", 4);
        saveReference(id, "Coercive control in intimate partner violence — Hamberger e colleghi",
                "https://doi.org/10.1016/j.avb.2017.08.003", 5);
        saveReference(id, "Definizioni e indicatori sulla violenza psicologica — Istat",
                "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", 6);
        saveReference(id, "Understanding Psychological Violence against Women — EIGE",
                "https://eige.europa.eu/publications-resources/publications/understanding-psychological-violence-against-women-need-harmonised-definitions-and-data-eu", 7);
        saveReference(id, "1522 — Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 8);

        saveArea(id, "intensita", "Intensità di attenzioni e idealizzazione", 1);
        saveArea(id, "accelerazione", "Accelerazione del legame e promesse", 2);
        saveArea(id, "confini", "Pressione, esclusività e rispetto dei confini", 3);
        saveArea(id, "alternanza", "Instabilità delle attenzioni e impatto sull'autonomia", 4);

        saveQuestions(id, List.of(
                q("intensita", "La persona mi contattava con una frequenza che mi lasciava poco spazio."),
                q("intensita", "La persona mi faceva complimenti molto intensi rispetto a quanto ci conoscevamo."),
                q("intensita", "La persona mi dedicava attenzioni continue fin dai primi incontri."),
                q("intensita", "La persona mi descriveva come eccezionale senza conoscermi ancora in modo approfondito."),
                q("intensita", "La persona mi faceva regali molto impegnativi nelle prime fasi."),
                q("intensita", "La persona mi chiedeva di trascorrere insieme gran parte del mio tempo libero."),
                q("accelerazione", "La persona faceva dichiarazioni d'amore nelle primissime fasi."),
                q("accelerazione", "La persona proponeva progetti di vita condivisi quando ci conoscevamo da poco."),
                q("accelerazione", "La persona descriveva il nostro legame come unico o predestinato."),
                q("accelerazione", "La persona mi chiedeva di impegnarmi subito nella relazione."),
                q("accelerazione", "La persona chiedeva confidenze molto personali all'inizio della conoscenza."),
                q("accelerazione", "La persona parlava del nostro futuro come se fosse già deciso."),
                q("confini", "La persona continuava a cercarmi quando chiedevo un po' di spazio."),
                q("confini", "La persona manifestava disappunto quando non potevo dedicarle attenzione."),
                q("confini", "La persona mi chiedeva di rispondere rapidamente ai suoi messaggi."),
                q("confini", "La persona mi chiedeva di ridurre il tempo con amici o familiari per stare insieme."),
                q("confini", "La persona diceva che svolgere attività separate indicava mancanza di affetto."),
                q("confini", "La persona insisteva per ottenere manifestazioni di affetto per cui non mi sentivo pronto."),
                q("alternanza", "Dopo periodi di attenzioni molto intense, la persona diventava improvvisamente distante."),
                q("alternanza", "Dopo un conflitto o un mio tentativo di allontanarmi, le attenzioni intense ricominciavano."),
                q("alternanza", "Le attenzioni della persona cambiavano quando non accettavo una sua richiesta."),
                q("alternanza", "Mi sentivo in debito per le attenzioni o i gesti ricevuti."),
                q("alternanza", "Cambiavo programmi o priorità per mantenere la vicinanza intensa."),
                q("alternanza", "Esitavo a porre un limite perché temevo che le attenzioni diminuissero.")));

        String commonSafety = "Il risultato non dimostra love bombing, manipolazione, abuso, intenzioni, narcisismo, diagnosi o colpe: entusiasmo reciproco, differenze comunicative e altri contesti possono produrre esperienze simili. "
                + "Se ti senti sotto pressione, meno libero o in difficoltà puoi parlarne con un professionista o una persona fidata, senza affrontare direttamente la situazione se non è sicuro. "
                + "Minacce, paura, violenza, isolamento o controllo meritano attenzione indipendentemente dal punteggio: in caso di pericolo immediato chiama il 112; se sei una donna e vivi violenza o stalking, il 1522 offre orientamento gratuito anche via chat.";

        saveGlobal(id, "LOW",
                "Le dinamiche associate al love bombing sembrano molto poco presenti nelle tue risposte",
                "Attenzioni molto intense, accelerazione del legame, pressione sui confini e alternanza risultano poco frequenti in tutte le aree. Nella fase scelta non emerge quindi una configurazione diffusa delle dinamiche esplorate.",
                "Questo andamento non esclude un singolo episodio importante, una condotta non inclusa o altre forme di controllo o violenza. Affetto e progetti condivisi possono essere vissuti in modi diversi: contano reciprocità, libertà di rallentare, stabilità e conseguenze concrete. " + commonSafety);
        saveGlobal(id, "MIXED",
                "Le dinamiche associate al love bombing sembrano presenti in modo variabile",
                "Le risposte cambiano tra intensità, accelerazione, rispetto dei confini e alternanza, senza aree al livello editoriale più alto. Alcune dinamiche possono quindi comparire in momenti o forme specifiche, mentre altre risultano poco frequenti.",
                "Osserva in quali episodi ti sentivi libero di scegliere il ritmo, mantenere i tuoi spazi e dire di no senza perdere affetto o subire pressioni. La variabilità può riflettere entusiasmo reciproco, aspettative diverse oppure un andamento instabile che richiede più contesto. " + commonSafety);
        saveGlobal(id, "FOCUSED",
                "Le dinamiche associate al love bombing sembrano più presenti in una o due aree",
                "Una o due aree raccolgono dinamiche riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta verso nuclei specifici senza definire l'intera relazione né stabilire le motivazioni dell'altra persona.",
                "Consulta le aree emergenti per distinguere intensità delle attenzioni, accelerazione, pressione sui confini e instabilità con effetti sulla tua autonomia. Considera sequenza, durata, possibilità di rallentare, risposta al dissenso e conseguenze su relazioni, attività e decisioni. " + commonSafety);
        saveGlobal(id, "BROAD",
                "Le dinamiche associate al love bombing sembrano molto presenti in più aree",
                "Le risposte indicano dinamiche frequenti in almeno tre delle quattro aree esplorate. Attenzioni e promesse intense possono quindi accompagnarsi a pressione sui confini o instabilità, formando una configurazione ampia nella fase considerata.",
                "Considera se l'intensità fosse reciproca e stabile o se rendesse difficile rallentare, dissentire, mantenere contatti e decidere in autonomia. Un professionista o un servizio specializzato può aiutarti a ricostruire sequenza, contesto e opzioni senza partire da un'etichetta; non affrontare la persona se questo potrebbe aumentare il pericolo. " + commonSafety);

        saveAreaInsights(id, "intensita",
                "Contatti, complimenti, attenzioni e gesti molto intensi risultano poco frequenti. Non stabilisce la qualità o la sincerità dell'affetto presente nella relazione.",
                "In alcune situazioni le attenzioni erano particolarmente intense rispetto alla fase della conoscenza. Considera se il ritmo fosse reciproco e lasciasse spazio alle tue attività.",
                "Contatti, idealizzazione, gesti impegnativi o richieste di tempo risultano frequenti. L'intensità da sola non dimostra love bombing: contano consenso, confini e andamento successivo.");
        saveAreaInsights(id, "accelerazione",
                "Dichiarazioni, promesse e progetti molto precoci risultano poco frequenti. Non definisce quanto rapidamente una relazione dovrebbe svilupparsi.",
                "In alcuni momenti il legame procedeva rapidamente attraverso dichiarazioni, confidenze o progetti. Osserva se potevi scegliere il ritmo senza pressione.",
                "Dichiarazioni, promesse, confidenze o aspettative di impegno precoce risultano frequenti. L'area non dimostra la sincerità dei sentimenti né intenzioni manipolative.");
        saveAreaInsights(id, "confini",
                "Pressione sulla disponibilità, sull'esclusività o sulle manifestazioni di affetto risulta poco frequente. Non valuta ogni confine o forma di controllo possibile.",
                "In alcune situazioni il bisogno di spazio o attività separate incontrava aspettative o reazioni negative. Considera se i limiti venivano poi rispettati.",
                "Pressione su contatti, tempo, esclusività o affetto risulta frequente. Il dato non accerta controllo coercitivo o abuso, ma il rispetto dei confini merita attenzione.");
        saveAreaInsights(id, "alternanza",
                "Distanza improvvisa, ritorno delle attenzioni e adattamenti per mantenerle risultano poco frequenti. Non esclude altri effetti o cambiamenti della relazione.",
                "In alcuni momenti le attenzioni cambiavano o influenzavano limiti e priorità. Osserva la sequenza e se potevi restare autonomo senza temere la distanza.",
                "Instabilità delle attenzioni, senso di debito o cambiamenti delle tue scelte risultano frequenti. L'area non dimostra causalità, dipendenza o un ciclo di abuso.");
    }

    private void seedBreadcrumbingInformationTest() {
        String id = "breadcrumbing";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Ho subito breadcrumbing?",
                "Autovalutazione informativa",
                "Osserva in una relazione o frequentazione specifica intermittenza dei contatti, segnali di interesse, coerenza tra parole e azioni e possibilità di chiarire il rapporto.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e non validato. Scegli una sola relazione o frequentazione romantica degli ultimi 12 mesi e pensa sempre alla stessa persona: segnali intermittenti o ambigui non dimostrano da soli breadcrumbing. Il risultato non accerta manipolazione, abuso, intenzioni o diagnosi; puoi interromperti e cercare supporto se emergono disagio o problemi di sicurezza.",
                version, false,
                "Presenza complessiva delle dinamiche esplorate",
                "Presenza delle dinamiche nell'area",
                true, 30).withSeo(
                "Test breadcrumbing: 24 domande informative | Spazio Test",
                "Questionario informativo per adulti su contatti intermittenti, segnali, seguito concreto e chiarezza in una relazione; non diagnostico.")
                .withResponseInstruction("Pensando agli ultimi 12 mesi della relazione o frequentazione scelta, o all'intero periodo se più breve, con quale frequenza è accaduto?"));

        saveReference(id, "Psychological Correlates of Ghosting and Breadcrumbing Experiences — Navarro e colleghi",
                "https://doi.org/10.3390/ijerph17031116", 1);
        saveReference(id, "Ghosting and breadcrumbing: prevalence and association with online dating — Navarro e colleghi",
                "https://doi.org/10.24310/espsiescpsi.v13i2.9960", 2);
        saveReference(id, "Development and Validation of BREAD-ASR — Rodríguez-García e colleghi",
                "https://doi.org/10.3390/ijerph17249548", 3);
        saveReference(id, "Construcción de una escala de experiencias de breadcrumbing — Simil",
                "https://doi.org/10.34192/cienciaysalud.v7i3.688", 4);
        saveReference(id, "Breadcrumbing Experience Scale: Preliminary Validation in Spain — Navarro e Simil",
                "https://doi.org/10.1080/01639625.2025.2516636", 5);
        saveReference(id, "Breadcrumbing in Young Adults: A Qualitative Study — Khattar e colleghi",
                "https://doi.org/10.3390/soc13020041", 6);
        saveReference(id, "Ghosting, orbiting and breadcrumbing: conceptual distinctions — Schokkenbroek e colleghi",
                "https://doi.org/10.1016/j.chb.2025.108637", 7);
        saveReference(id, "1522 — Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 8);

        saveArea(id, "intermittenza", "Intermittenza dei contatti e riattivazioni", 1);
        saveArea(id, "segnali", "Segnali di interesse e aspettative", 2);
        saveArea(id, "incongruenza", "Coerenza tra parole e azioni", 3);
        saveArea(id, "chiarezza", "Chiarezza, reciprocità e progressione", 4);

        saveQuestions(id, List.of(
                q("intermittenza", "La persona ha alternato periodi di contatto frequente a periodi di silenzio."),
                q("intermittenza", "Dopo essersi allontanata, la persona ha ripreso il contatto."),
                q("intermittenza", "La persona ha inviato brevi messaggi dopo lunghi intervalli senza contatti."),
                q("intermittenza", "Quando ho smesso di cercarla, la persona è tornata a farsi sentire."),
                q("intermittenza", "La persona ha mantenuto il contatto tramite reazioni occasionali ai miei contenuti online."),
                q("intermittenza", "La persona ha avviato una conversazione e poi ha interrotto le risposte."),
                q("segnali", "La persona ha espresso interesse romantico nei miei confronti."),
                q("segnali", "La persona ha detto che avrebbe voluto incontrarmi presto."),
                q("segnali", "La persona ha parlato della possibilità di una relazione tra noi."),
                q("segnali", "La persona ha proposto attività future da fare insieme."),
                q("segnali", "La persona ha usato espressioni affettuose dopo periodi di distanza."),
                q("segnali", "La persona ha accennato a una maggiore vicinanza futura."),
                q("incongruenza", "Le proposte di incontro della persona sono rimaste senza seguito."),
                q("incongruenza", "La persona ha annullato incontri senza proporre una nuova occasione."),
                q("incongruenza", "Le promesse di ricontatto della persona sono rimaste senza seguito."),
                q("incongruenza", "Le attività future nominate dalla persona non sono state poi organizzate."),
                q("incongruenza", "Le dichiarazioni di interesse non hanno portato a una maggiore continuità nei contatti."),
                q("incongruenza", "La disponibilità annunciata è cambiata quando è arrivato il momento di incontrarsi."),
                q("chiarezza", "Quando ho chiesto che significato avesse il rapporto, la persona ha risposto in modo vago."),
                q("chiarezza", "La persona ha rimandato le conversazioni su cosa desiderava dal rapporto."),
                q("chiarezza", "Alle domande sul proseguimento della frequentazione, la persona non ha dato una risposta definita."),
                q("chiarezza", "La persona ha cambiato argomento quando ho parlato delle aspettative reciproche."),
                q("chiarezza", "Gli accordi sul tipo di rapporto sono rimasti indefiniti dopo i nostri confronti."),
                q("chiarezza", "Le mie richieste di decidere come proseguire sono rimaste senza risposta.")));

        String commonSafety = "Il risultato descrive soltanto le risposte riferite: non dimostra breadcrumbing, manipolazione, abuso, intenzioni, diagnosi o colpe, e comportamenti simili possono dipendere anche da aspettative non esplicitate, disponibilità variabile o difficoltà comunicative. "
                + "Se l'incertezza ti provoca sofferenza o limita le tue scelte, puoi parlarne con un professionista o una persona fidata, senza affrontare direttamente la situazione se non è sicuro. "
                + "Paura, minacce, controllo, stalking o violenza meritano attenzione indipendentemente dal punteggio: in caso di pericolo immediato chiama il 112; se sei una donna e vivi violenza o stalking, il 1522 offre orientamento gratuito anche via chat.";

        saveGlobal(id, "LOW",
                "Le dinamiche associate al breadcrumbing sembrano molto poco presenti nelle tue risposte",
                "Intermittenza, segnali mantenuti senza seguito, incongruenza e difficoltà di chiarimento risultano poco frequenti in tutte le aree. Nella relazione scelta non emerge quindi una configurazione diffusa delle dinamiche esplorate.",
                "Questo andamento non esclude un episodio importante, una condotta non inclusa o una difficoltà circoscritta. Relazioni casuali concordate, disponibilità variabile e aspettative diverse possono produrre alcuni degli stessi segnali: contano sequenza, accordi e conseguenze concrete. " + commonSafety);
        saveGlobal(id, "MIXED",
                "Le dinamiche associate al breadcrumbing sembrano presenti in modo variabile",
                "Le risposte cambiano tra intermittenza, segnali di interesse, seguito concreto e possibilità di chiarire il rapporto, senza aree al livello editoriale più alto. Alcune esperienze possono quindi comparire in momenti specifici mentre altre risultano contenute.",
                "Osserva quali episodi alimentavano aspettative e quali portavano invece ad accordi chiari o azioni concrete. La variabilità può riflettere un rapporto casuale concordato, disponibilità mutevole, aspettative non condivise oppure un andamento ambiguo che richiede più contesto. " + commonSafety);
        saveGlobal(id, "FOCUSED",
                "Le dinamiche associate al breadcrumbing sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta verso nuclei specifici senza definire l'intera relazione o le motivazioni dell'altra persona.",
                "Consulta le aree emergenti per distinguere ritorni intermittenti, segnali di interesse, incongruenza tra parole e azioni e possibilità di ottenere chiarezza. Considera durata, sequenza, reciprocità e libertà di scegliere senza restare sospeso nell'attesa. " + commonSafety);
        saveGlobal(id, "BROAD",
                "Le dinamiche associate al breadcrumbing sembrano molto presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree esplorate. Intermittenza e segnali di interesse possono quindi accompagnarsi a scarso seguito concreto o difficoltà di chiarimento, formando una configurazione ampia nel periodo considerato.",
                "Considera se il rapporto lasciasse spazio a scelte reciproche e accordi chiari oppure mantenesse a lungo aspettative senza progressione condivisa. Un professionista può aiutarti a ricostruire sequenza, contesto, effetti e opzioni senza partire da un'etichetta; non affrontare direttamente la situazione se non è sicuro. " + commonSafety);

        saveAreaInsights(id, "intermittenza",
                "Alternanza tra contatti e silenzi, ritorni e conversazioni interrotte risultano poco frequenti. Non esclude un singolo episodio confuso o importante.",
                "In alcune occasioni il contatto si interrompeva e riprendeva. Osserva la sequenza, le spiegazioni disponibili e se l'andamento era condiviso o lasciava in attesa.",
                "Alternanza, riattivazioni o contatti isolati risultano frequenti. L'area descrive un andamento riferito e non dimostra una strategia, un'intenzione o il breadcrumbing.");
        saveAreaInsights(id, "segnali",
                "Dichiarazioni di interesse, proposte e riferimenti a una vicinanza futura risultano poco frequenti. Non stabilisce che cosa provasse l'altra persona.",
                "In alcuni momenti erano presenti segnali affettuosi o prospettive future. Considerali insieme a reciprocità, chiarezza e seguito concreto.",
                "Segnali di interesse, proposte o aspettative future risultano frequenti. Da soli non indicano breadcrumbing e possono appartenere a una relazione chiara e reciproca.");
        saveAreaInsights(id, "incongruenza",
                "Proposte, promesse o disponibilità senza seguito risultano poco frequenti. Non valuta ogni cambiamento di programma o impedimento possibile.",
                "In alcune situazioni parole e seguito concreto non coincidevano. Osserva ricorrenza, motivi comunicati e possibilità di concordare alternative.",
                "Proposte, promesse o dichiarazioni senza seguito concreto risultano frequenti. L'area non dimostra menzogna, colpa o intenzione manipolativa.");
        saveAreaInsights(id, "chiarezza",
                "Risposte vaghe, rinvii e accordi rimasti indefiniti risultano poco frequenti. Non stabilisce quale forma avrebbe dovuto avere il rapporto.",
                "In alcuni confronti era difficile ottenere una posizione condivisa sul rapporto. Considera se tempi, aspettative e possibilità di scelta venivano esplicitati.",
                "Vaghezza, rinvii o richieste di chiarimento senza risposta risultano frequenti. L'area non impone un modello di relazione e non attribuisce intenzioni.");
    }

    private void seedOrbitingInformationTest() {
        String id = "orbiting";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Ho subito orbiting?",
                "Autovalutazione informativa",
                "Osserva, dopo l'interruzione di una relazione o frequentazione, cessazione del contatto diretto e presenza digitale ancora visibile.",
                "3 min · 12 domande",
                "Questo breve questionario per adulti è informativo e non validato. Scegli una sola relazione o frequentazione romantica conclusa o interrotta e pensa ai primi sei mesi successivi: se il contatto diretto non è cessato o le attività social non erano visibili, il risultato ha significato limitato. Visualizzazioni o interazioni online non dimostrano da sole orbiting, intenzioni, manipolazione o stalking; puoi interromperti se emerge disagio.",
                version, false,
                "Presenza complessiva delle dinamiche esplorate",
                "Presenza delle dinamiche nell'area",
                true, 31).withSeo(
                "Test orbiting: 12 domande informative | Spazio Test",
                "Questionario informativo per adulti su interruzione del contatto e presenza digitale visibile dopo una relazione; non diagnostico.")
                .withResponseInstruction("Pensando ai primi sei mesi dopo l'interruzione del contatto diretto con la persona scelta, o all'intero periodo se più breve, con quale frequenza accadeva?"));

        saveReference(id, "Ghosting and orbiting: An analysis of victims' experiences — Pancani e colleghi",
                "https://doi.org/10.1177/02654075211000417", 1);
        saveReference(id, "Relationship dissolution strategies: Comparing ghosting, orbiting, and rejection — Pancani e colleghi",
                "https://doi.org/10.5817/CP2022-2-9", 2);
        saveReference(id, "What is (not) ghosting? — Schokkenbroek e colleghi",
                "https://doi.org/10.1016/j.chb.2025.108637", 3);
        saveReference(id, "Unwanted and unfollowed: Defining ghosting and social media unfollowing — Collins e colleghi",
                "https://doi.org/10.1111/pere.12492", 4);
        saveReference(id, "Facebook surveillance of former romantic partners — Marshall",
                "https://pubmed.ncbi.nlm.nih.gov/22946958/", 5);
        saveReference(id, "1522 — Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 6);

        saveArea(id, "interruzione", "Interruzione e assenza di comunicazione diretta", 1);
        saveArea(id, "presenza-digitale", "Presenza digitale visibile senza contatto diretto", 2);

        saveQuestions(id, List.of(
                q("interruzione", "I miei messaggi diretti rimanevano senza risposta."),
                q("interruzione", "Le conversazioni tra noi si interrompevano senza una spiegazione conclusiva."),
                q("interruzione", "La persona smetteva di avviare conversazioni dirette con me."),
                q("interruzione", "Le mie richieste di chiarire la situazione rimanevano senza risposta."),
                q("interruzione", "I miei tentativi di contatto telefonico non ricevevano risposta."),
                q("interruzione", "La conclusione del rapporto non mi veniva comunicata direttamente."),
                q("presenza-digitale", "La persona visualizzava le mie storie dopo aver interrotto il contatto diretto."),
                q("presenza-digitale", "La persona metteva “Mi piace” ai miei contenuti dopo l'interruzione del contatto."),
                q("presenza-digitale", "La persona reagiva ai miei contenuti senza scrivermi direttamente."),
                q("presenza-digitale", "La persona condivideva contenuti pubblicati da me senza contattarmi direttamente."),
                q("presenza-digitale", "La persona continuava a seguire il mio profilo dopo aver interrotto il contatto."),
                q("presenza-digitale", "La persona interagiva con contenuti online in cui ero presente o taggato.")));

        String commonSafety = "Il risultato descrive soltanto attività riferite e visibili: non dimostra orbiting, ghosting, manipolazione, cyberstalking, abuso, intenzioni o colpe e non rivela visite invisibili al profilo. "
                + "Una conclusione già chiarita, accordi sul contatto online, reti condivise, abitudini d'uso o modalità della piattaforma possono contribuire a esperienze simili. "
                + "Se la situazione provoca sofferenza, paura o limita le tue scelte puoi parlarne con una persona fidata o un professionista, senza affrontare direttamente la persona se non è sicuro. In caso di pericolo immediato chiama il 112; se sei una donna e vivi violenza o stalking, il 1522 offre orientamento gratuito anche via chat.";

        saveGlobal(id, "LOW",
                "Le dinamiche associate all'orbiting sembrano molto poco presenti nelle tue risposte",
                "Interruzione della comunicazione senza chiarimento e presenza digitale visibile risultano poco frequenti in entrambe le aree. Nella fase scelta non emerge quindi una compresenza diffusa delle due componenti esplorate.",
                "Questo andamento non esclude un episodio importante, un canale non osservabile o un contatto indesiderato non incluso. Considera anche se la piattaforma rendesse effettivamente visibili le attività della persona nel periodo scelto. " + commonSafety);
        saveGlobal(id, "MIXED",
                "Le dinamiche associate all'orbiting sembrano presenti in modo variabile",
                "Alcuni aspetti dell'interruzione diretta o della presenza digitale compaiono con frequenza intermedia, ma nessuna area raggiunge il livello editoriale più alto. La configurazione risulta quindi occasionale o variabile nel periodo scelto.",
                "Osserva se la relazione fosse stata conclusa chiaramente e quali attività online fossero davvero visibili, ripetute e successive alla cessazione del contatto. La variabilità non permette di ricostruire da sola una sequenza coerente. " + commonSafety);
        saveGlobal(id, "FOCUSED",
                "Le dinamiche associate all'orbiting sembrano più presenti in una delle due aree",
                "Una delle due componenti risulta frequente, mentre l'altra è più contenuta. Può quindi emergere soprattutto un'interruzione del contatto oppure una presenza digitale, senza la compresenza necessaria per descrivere l'intera configurazione esplorata.",
                "Consulta l'area emergente: la sola cessazione della comunicazione può assomigliare al ghosting o seguire una chiusura già compresa, mentre la sola attività sui social può essere ordinaria o concordata. Conta la sequenza effettiva e non il significato attribuito automaticamente a una visualizzazione o a un “Mi piace”. " + commonSafety);
        saveGlobal(id, "BROAD",
                "Le dinamiche associate all'orbiting sembrano molto presenti in entrambe le aree",
                "Le risposte riferiscono sia una frequente interruzione della comunicazione diretta sia una frequente presenza digitale visibile nello stesso periodo. Le due componenti formano quindi una configurazione ampia e compatibile con le dinamiche esplorate.",
                "Considera quali attività fossero effettivamente visibili, se il rapporto fosse già stato concluso chiaramente e se la presenza online fosse concordata, neutra o indesiderata. La compresenza delle due aree non permette comunque di conoscere intenzioni, visite invisibili al profilo o motivazioni dell'altra persona. " + commonSafety);

        saveAreaInsights(id, "interruzione",
                "Messaggi senza risposta, conversazioni cessate e assenza di un chiarimento risultano poco frequenti. Non stabilisce come sia terminato complessivamente il rapporto.",
                "In alcune occasioni il contatto diretto si interrompeva o restava senza risposta. Considera se la conclusione fosse già stata comunicata o compresa da entrambe le persone.",
                "Interruzione delle risposte e mancanza di un confronto diretto risultano frequenti. Questa componente da sola non dimostra orbiting e può sovrapporsi al ghosting o ad altre conclusioni relazionali.");
        saveAreaInsights(id, "presenza-digitale",
                "Visualizzazioni, reazioni e altre interazioni social visibili risultano poco frequenti. Non esclude attività che la piattaforma non rende osservabile.",
                "In alcune occasioni la persona restava visibile attraverso attività sui social. Considera frequenza, canale, reti condivise e accordi sul contatto online.",
                "Visualizzazioni o interazioni periferiche risultano frequenti senza contatto diretto. L'area non dimostra visite al profilo, sorveglianza, interesse residuo o intenzione di tornare.");
    }

    private void seedHooveringInformationTest() {
        String id = "hoovering";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Ho subito hoovering?",
                "Autovalutazione informativa",
                "Osserva tentativi di riavvicinamento e persistenza dopo la conclusione di una relazione o la richiesta di distanza.",
                "3 min · 12 domande",
                "Questo breve questionario per adulti è informativo e non validato. Scegli una sola relazione o frequentazione romantica conclusa, oppure una dalla quale hai comunicato di volerti allontanare, e pensa ai primi sei mesi successivi. Ricontatti, scuse, promesse o regali non dimostrano da soli hoovering, manipolazione o intenzioni; puoi interromperti se emerge disagio.",
                version, false,
                "Presenza complessiva delle dinamiche esplorate",
                "Presenza delle dinamiche nell'area",
                true, 32).withSeo(
                "Test hoovering: 12 domande informative | Spazio Test",
                "Questionario informativo per adulti su tentativi di riavvicinamento e persistenza dopo una rottura; non diagnostico.")
                .withResponseInstruction("Pensando ai primi sei mesi dopo la conclusione del rapporto o dopo aver comunicato di volerti allontanare, o all'intero periodo se più breve, quante volte è accaduto?")
                .withAnswerScale("OCCURRENCE"));

        saveReference(id, "What Is Hoovering? — Cleveland Clinic",
                "https://health.clevelandclinic.org/hoovering", 1);
        saveReference(id, "When Love Just Ends — Civilotti e colleghi",
                "https://doi.org/10.3389/fpsyg.2021.662237", 2);
        saveReference(id, "Persistence of Attempts to Reconcile a Terminated Romantic Relationship — Cupach e colleghi",
                "https://doi.org/10.1080/08934215.2011.613737", 3);
        saveReference(id, "Breaking Up Is Hard to Do: Unwanted Pursuit Behaviors — Langhinrichsen-Rohling e colleghi",
                "https://doi.org/10.1891/0886-6708.15.1.73", 4);
        saveReference(id, "Relational Goal Pursuit Theory of Intimate Partner Obsessive Relational Intrusion — Brownhalls e colleghi",
                "https://doi.org/10.1177/0886260518822339", 5);
        saveReference(id, "Technology-Facilitated Abuse in Intimate Relationships — Rogers e colleghi",
                "https://doi.org/10.1177/15248380221090218", 6);
        saveReference(id, "Violenza dentro e fuori la famiglia — Istat",
                "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-fenomeno/violenza-dentro-e-fuori-la-famiglia/il-numero-delle-vittime-e-le-forme-di-violenza/", 7);
        saveReference(id, "1522 — Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 8);

        saveArea(id, "riavvicinamento", "Tentativi e proposte di riavvicinamento", 1);
        saveArea(id, "persistenza", "Persistenza dopo distanza, silenzio o rifiuto", 2);

        saveQuestions(id, List.of(
                q("riavvicinamento", "Dopo la conclusione o il mio allontanamento, la persona riprendeva il contatto con me."),
                q("riavvicinamento", "La persona mi chiedeva di riprendere il rapporto."),
                q("riavvicinamento", "La persona prometteva di cambiare comportamenti che avevano creato difficoltà."),
                q("riavvicinamento", "La persona mi inviava messaggi affettuosi dopo la conclusione o il mio allontanamento."),
                q("riavvicinamento", "La persona mi inviava regali dopo la conclusione o il mio allontanamento."),
                q("riavvicinamento", "La persona proponeva un incontro per parlare di una possibile riconciliazione."),
                q("persistenza", "La persona continuava a contattarmi dopo che avevo chiesto distanza."),
                q("persistenza", "La persona ripeteva la proposta di riprendere il rapporto dopo un mio rifiuto."),
                q("persistenza", "La persona usava un altro canale dopo che non avevo risposto."),
                q("persistenza", "La persona chiedeva ad altre persone di recapitarmi messaggi dopo che non avevo risposto."),
                q("persistenza", "La persona si presentava in un luogo in cui sapeva di trovarmi dopo che avevo chiesto distanza."),
                q("persistenza", "Dopo un nuovo periodo di silenzio, la persona tornava a chiedere un riavvicinamento.")));

        String commonSafety = "Il risultato non dimostra hoovering, manipolazione, abuso, stalking, intenzioni, sincerità, narcisismo o diagnosi dell'altra persona. "
                + "Scuse, promesse, regali, contatti necessari per figli o questioni condivise e riconciliazioni reciproche possono avere significati differenti. "
                + "Se hai paura, ricevi minacce o i tuoi confini non vengono rispettati, puoi cercare supporto senza affrontare direttamente la persona se non è sicuro. In caso di pericolo immediato chiama il 112; se sei una donna e vivi violenza o stalking, il 1522 offre orientamento gratuito anche via chat.";

        saveGlobal(id, "LOW",
                "Le dinamiche associate all'hoovering sembrano molto poco presenti nelle tue risposte",
                "Tentativi di riavvicinamento e persistenza risultano poco numerosi in entrambe le aree. Nel periodo scelto non emerge quindi una ricorrenza diffusa degli eventi esplorati.",
                "Questo andamento non esclude un singolo episodio importante, un contatto avvenuto fuori dai canali considerati o una situazione non inclusa negli item. Ricostruisci soprattutto ciò che è accaduto dopo la conclusione o la tua richiesta di distanza. " + commonSafety);
        saveGlobal(id, "MIXED",
                "Le dinamiche associate all'hoovering sembrano presenti in modo variabile",
                "Alcuni eventi compaiono con un numero intermedio, ma nessuna delle due aree raggiunge il livello editoriale più alto. La configurazione risulta quindi occasionale o variabile.",
                "Osserva se i contatti erano reciproci e concordati, se servivano a questioni pratiche e che cosa accadeva dopo una mancata risposta o un rifiuto. Eventi diversi possono avere significati differenti e la media non ricostruisce da sola la sequenza. " + commonSafety);
        saveGlobal(id, "FOCUSED",
                "Le dinamiche associate all'hoovering sembrano più presenti in una delle due aree",
                "Una componente risulta numerosa mentre l'altra è più contenuta. Può emergere soprattutto il riavvicinamento oppure la persistenza dopo distanza o rifiuto, senza una compresenza ampia.",
                "Leggi separatamente l'area emergente. Molte proposte di riavvicinamento possono esistere senza pressione, mentre la persistenza può riguardare anche contatti pratici: reciprocità, necessità, risposta ai confini e contesto aiutano a distinguere le situazioni. " + commonSafety);
        saveGlobal(id, "BROAD",
                "Le dinamiche associate all'hoovering sembrano molto presenti in entrambe le aree",
                "Le risposte riferiscono numerosi tentativi di riavvicinamento insieme a numerosi episodi di persistenza dopo distanza, silenzio o rifiuto. Le due componenti formano quindi una configurazione ampia nel periodo scelto.",
                "Considera la sequenza concreta: quali proposte sono state fatte, come hai risposto, quali confini hai comunicato e se i contatti necessari erano separati da quelli personali. La compresenza non permette comunque di conoscere motivazioni, sincerità o possibilità di cambiamento. " + commonSafety);

        saveAreaInsights(id, "riavvicinamento",
                "Ricontatti, proposte, promesse, messaggi affettuosi o gesti di riavvicinamento risultano poco numerosi. Non esclude un singolo episodio significativo.",
                "Alcuni tentativi di riavvicinamento sono stati riferiti. Considera se erano reciproci, chiari, coerenti e rispettosi della possibilità di scegliere.",
                "Tentativi e proposte di riavvicinamento risultano numerosi. L'area non permette di stabilire sincerità, manipolazione o ciò che sarebbe opportuno decidere.");
        saveAreaInsights(id, "persistenza",
                "Contatti dopo distanza, mancata risposta o rifiuto risultano poco numerosi. Non esclude un episodio minaccioso o un canale non considerato.",
                "In alcune occasioni il contatto è proseguito o ha cambiato forma dopo distanza o mancata risposta. Osserva sequenza, necessità pratiche e confini comunicati.",
                "La persistenza dopo distanza, silenzio o rifiuto risulta numerosa. Questo non accerta intenzioni o stalking, ma i confini e la sicurezza meritano attenzione indipendentemente dall'etichetta.");
    }

    private void seedRelationshipWellbeingInformationTest() {
        String id = "relazione-dannosa-benessere";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "La mia relazione sta danneggiando il mio benessere?",
                "Auto-osservazione informativa",
                "Esplora rispetto, confini, autonomia, pressione, reciprocità e impatto percepito in una relazione romantica specifica.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo e non validato: scegli una relazione romantica attuale o terminata nell'ultimo anno e pensa sempre alla stessa persona; puoi interromperti in qualsiasi momento. Il risultato non stabilisce se la relazione sia tossica, abusante, sicura o da interrompere. In caso di pericolo immediato chiama il 112; se sei una donna che vive violenza o stalking, il 1522 offre orientamento gratuito anche via chat.",
                version, false,
                "Presenza complessiva delle esperienze esplorate",
                "Frequenza delle esperienze nell'area",
                true, 34).withSeo(
                "La mia relazione danneggia il mio benessere? | Spazio Test",
                "Questionario informativo su rispetto, confini, controllo, pressione, reciprocità e impatto percepito nella relazione. 24 domande, senza diagnosi.")
                .withResponseInstruction("Pensando agli ultimi tre mesi della relazione scelta, o all'intero rapporto se è durato meno, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "Italian Validation of the Scale of Psychological Abuse in Intimate Partner Violence — Lausi e colleghi",
                "https://doi.org/10.3390/ijerph182312717", 1);
        saveReference(id, "Definizioni e indicatori sulla violenza psicologica — Istat",
                "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", 2);
        saveReference(id, "Psychological violence — EIGE",
                "https://eige.europa.eu/publications-resources/thesaurus/terms/1241?language_content_entity=en", 3);
        saveReference(id, "Violence against women — World Health Organization",
                "https://www.who.int/health-topics/violence-against-women", 4);
        saveReference(id, "Evaluation of IPV screening instruments: a COSMIN-based systematic review — Li e colleghi",
                "https://doi.org/10.1371/journal.pone.0310297", 5);
        saveReference(id, "The Trauma and Mental Health Impacts of Coercive Control — Lohmann e colleghi",
                "https://doi.org/10.1177/15248380231162972", 6);
        saveReference(id, "Marital Quality and Personal Well-Being: A Meta-Analysis — Proulx e colleghi",
                "https://doi.org/10.1111/j.1741-3737.2007.00393.x", 7);
        saveReference(id, "1522 — Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 8);

        saveArea(id, "rispetto", "Rispetto e svalutazione", 1);
        saveArea(id, "confini", "Autonomia, privacy e consenso", 2);
        saveArea(id, "controllo", "Controllo, isolamento e risorse", 3);
        saveArea(id, "paura", "Paura, pressione e conseguenze nel confronto", 4);
        saveArea(id, "reciprocita", "Reciprocità, responsabilità e riparazione", 5);
        saveArea(id, "impatto", "Impatto percepito sul benessere", 6);

        saveQuestions(id, List.of(
                q("rispetto", "Il partner mi ha insultato o ridicolizzato durante un disaccordo."),
                q("rispetto", "Il partner ha trattato i miei bisogni come poco importanti."),
                q("rispetto", "Il partner mi ha umiliato davanti ad altre persone."),
                q("rispetto", "Il partner ha usato una mia confidenza per ferirmi."),
                q("confini", "Il partner ha insistito dopo che avevo espresso un limite."),
                q("confini", "Il partner ha dato per scontato di poter leggere i miei messaggi o controllare i miei dispositivi."),
                q("confini", "Il partner ha deciso come avrei dovuto usare il mio tempo."),
                q("confini", "Il partner ha fatto pressione perché accettassi un contatto fisico o sessuale che non desideravo."),
                q("controllo", "Il partner ha ostacolato i miei contatti con amici o familiari."),
                q("controllo", "Il partner ha reso difficile dedicarmi al lavoro o allo studio."),
                q("controllo", "Il partner ha controllato i miei spostamenti."),
                q("controllo", "Il partner ha limitato il mio accesso al denaro o alle decisioni economiche che mi riguardavano."),
                q("paura", "Ho modificato ciò che dicevo per evitare una reazione del partner."),
                q("paura", "Ho avuto paura di dire di no al partner."),
                q("paura", "Il partner mi ha minacciato per influenzare una mia decisione."),
                q("paura", "Dopo un disaccordo, la comunicazione è ripresa soltanto quando ho accettato la posizione del partner."),
                q("reciprocita", "Il partner ha attribuito a me la responsabilità dei problemi condivisi."),
                q("reciprocita", "Dopo avermi ferito, il partner ha evitato di riconoscere l'accaduto."),
                q("reciprocita", "Le decisioni che riguardavano entrambi sono state prese senza coinvolgermi."),
                q("reciprocita", "I compromessi hanno richiesto soprattutto mie rinunce."),
                q("impatto", "Dopo le interazioni con il partner, ho dubitato del mio giudizio."),
                q("impatto", "Le tensioni della relazione hanno occupato la mia attenzione durante le attività quotidiane."),
                q("impatto", "Sono rimasto/a in allerta per anticipare una reazione del partner."),
                q("impatto", "Ho rinunciato ad attività importanti per gestire le tensioni della relazione.")));

        String commonSafety = "Il risultato non stabilisce se la relazione sia tossica, abusante, sicura o da interrompere e non accerta fatti, intenzioni, colpe, diagnosi o rischio futuro. "
                + "Minacce, coercizione, paura, violenza o confini violati meritano attenzione indipendentemente dalla media e non vengono compensati dalle parti positive del rapporto. "
                + "Se cerchi supporto, fallo nel modo più sicuro per te e non affrontare il partner se questo potrebbe aumentare il pericolo. In caso di pericolo immediato chiama il 112; se sei una donna che vive violenza o stalking, il 1522 offre orientamento gratuito anche via chat.";

        saveGlobal(id, "LOW",
                "Le esperienze relazionali potenzialmente dannose sembrano poco presenti nelle risposte",
                "Le esperienze esplorate risultano poco frequenti in tutte le sei aree. Nel periodo indicato non emerge quindi una configurazione diffusa di svalutazione, pressione, controllo, squilibrio o impatto percepito.",
                "Questo andamento non esclude un episodio singolo importante, una condotta non inclusa o un cambiamento recente. Un valore contenuto non dimostra che ogni parte della relazione sia rispettosa né sostituisce ciò che sai di un episodio concreto. " + commonSafety);
        saveGlobal(id, "MIXED",
                "Le esperienze relazionali potenzialmente dannose sembrano presenti in modo variabile",
                "Le risposte cambiano tra le sei aree, senza che una raggiunga il livello editoriale più alto. Alcune esperienze possono comparire in situazioni specifiche, mentre altre risultano poco frequenti nel periodo considerato.",
                "Osserva episodi concreti, ripetizione, possibilità di dire no, conseguenze e ciò che accade quando esprimi un bisogno o un confine. Stress e conflitti possono influire, ma non rendono accettabili minacce, coercizione, controllo o violazioni del consenso. " + commonSafety);
        saveGlobal(id, "FOCUSED",
                "Le esperienze relazionali potenzialmente dannose sembrano più presenti in alcuni ambiti",
                "Da una a quattro aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta verso nuclei specifici senza definire automaticamente l'intera relazione.",
                "Consulta le aree emergenti distinguendo comportamenti del partner, tue reazioni e conseguenze sulla libertà o sul benessere. Conta anche se lo schema persiste, aumenta, coinvolge risorse o contatti e rende difficile esprimere limiti; una singola area può essere importante anche senza un profilo ampio. " + commonSafety);
        saveGlobal(id, "BROAD",
                "Le esperienze relazionali potenzialmente dannose sembrano molto presenti in gran parte degli ambiti",
                "Le risposte indicano esperienze frequenti in almeno cinque delle sei aree. Svalutazione, limiti poco rispettati, controllo o paura possono quindi accompagnarsi a squilibrio e impatto sul benessere nel periodo considerato.",
                "Un andamento ampio rende utile considerare persistenza, interferenza, accesso a persone e risorse, libertà di scelta e condizioni di sicurezza. Puoi cercare un aiuto individuale o un servizio specializzato senza dover prima assegnare un'etichetta alla relazione; non raccogliere prove se questo potrebbe aumentare il pericolo. " + commonSafety);

        saveAreaInsights(id, "rispetto",
                "Insulti, umiliazioni e svalutazione dei bisogni risultano poco frequenti. Non esclude un episodio importante o altre forme di mancanza di rispetto.",
                "Svalutazione o umiliazione compaiono in alcune situazioni. Osserva contesto, ripetizione e possibilità di esprimere l'impatto senza ulteriori pressioni.",
                "Insulti, umiliazioni o svalutazione risultano frequenti. L'area descrive le risposte e non stabilisce intenzione, diagnosi o qualità complessiva della relazione.");
        saveAreaInsights(id, "confini",
                "Pressioni su limiti, privacy, tempo o contatto risultano poco frequenti. Il consenso resta necessario in ogni singola situazione.",
                "Alcuni limiti sembrano incontrare insistenza o pressione. Considera se puoi cambiare idea e dire no senza paura o conseguenze.",
                "Pressioni su confini, privacy, tempo o consenso risultano frequenti. Non sono rese accettabili da accordi precedenti o da aspetti positivi del rapporto.");
        saveAreaInsights(id, "controllo",
                "Limitazioni di contatti, attività, spostamenti o risorse risultano poco frequenti. Non esclude singole restrizioni o altre forme di controllo.",
                "Alcune limitazioni compaiono nel periodo scelto. Osserva conseguenze concrete su relazioni, lavoro, studio, movimenti e accesso al denaro.",
                "Controllo, isolamento o limitazioni delle risorse risultano frequenti. La sicurezza e l'accesso a supporti contano indipendentemente dalla media generale.");
        saveAreaInsights(id, "paura",
                "Paura, minacce e adattamento per evitare reazioni risultano poco frequenti. Un singolo episodio può comunque richiedere attenzione e supporto.",
                "In alcune situazioni il confronto sembra accompagnato da paura o pressione. Considera se puoi dissentire, dire no e interrompere una conversazione in sicurezza.",
                "Paura, minacce o pressione nel confronto risultano frequenti. Questa area non misura il pericolo futuro: se temi per la sicurezza, cerca aiuto indipendentemente dal punteggio.");
        saveAreaInsights(id, "reciprocita",
                "Decisioni unilaterali, responsabilità spostata e rinunce sbilanciate risultano poco frequenti. Non certifica reciprocità in ogni aspetto.",
                "Reciprocità e riconoscimento della responsabilità appaiono variabili. Osserva chi può decidere, chi rinuncia e che cosa accade dopo un danno.",
                "Squilibrio nelle decisioni, nelle rinunce o nella responsabilità risulta frequente. L'area non assegna colpa globale né misura la prospettiva del partner.");
        saveAreaInsights(id, "impatto",
                "Autodubbio, allerta e rinunce legate alle tensioni risultano poco frequenti. Non esclude sofferenza o conseguenze non esplorate.",
                "Le tensioni sembrano incidere in alcune situazioni su attenzione, giudizio o attività. Considera durata, recupero e supporti disponibili.",
                "Autodubbio, allerta o rinunce risultano frequenti. Il questionario non dimostra che la relazione sia l'unica causa e non diagnostica ansia, depressione o trauma.");
    }

    private void seedCoupleCompatibilityInformationTest() {
        String id = "compatibilita-coppia";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Quanto siamo compatibili come coppia?",
                "Autovalutazione informativa",
                "Esplora la compatibilità che percepisci con il partner in valori, comunicazione, sostegno, intimità e organizzazione della vita.",
                "8 min · 32 domande",
                "Questo questionario informativo e non validato è rivolto ad adulti in una relazione romantica attuale. Scegli un solo partner e pensa agli ultimi tre mesi, o all'intera relazione se più recente; rispondi solo in base a ciò che hai osservato, perché il risultato descrive la tua percezione e non la voce dell'altra persona. Non decide se la coppia sia compatibile, debba continuare o sia sicura; in caso di pericolo immediato chiama il 112 e, se sei una donna che vive violenza o stalking, puoi contattare il 1522.",
                version, false,
                "Compatibilità complessiva percepita negli ambiti esplorati",
                "Compatibilità percepita nell'ambito",
                true, 33).withSeo(
                "Test compatibilità di coppia: 32 domande | Spazio Test",
                "Questionario informativo sulla compatibilità percepita nella coppia: valori, comunicazione, conflitti, intimità, quotidianità e autonomia.")
                .withResponseInstruction("Pensando agli ultimi tre mesi della relazione attuale, o all'intera relazione se è iniziata più di recente, quanto è vera per te questa affermazione?")
                .withAnswerScale("AGREEMENT"));

        saveReference(id, "Psychometrical Properties of the Dyadic Adjustment Scale with Italian Couples — Garbarini e colleghi",
                "https://iris.unito.it/handle/2318/150383", 1);
        saveReference(id, "La Dyadic Adjustment Scale: una misura dell'adattamento di coppia — Gentili e colleghi",
                "https://www.minervamedica.it/it/riviste/minerva-psychiatry/articolo.php?cod=R17Y2002N02A0107", 2);
        saveReference(id, "The Relationship Quality Interview — Lawrence e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/21280953/", 3);
        saveReference(id, "Does couple communication predict later relationship quality and dissolution? — Kanter e colleghi",
                "https://doi.org/10.1111/jomf.12804", 4);
        saveReference(id, "Goal interdependence and couples' relationship satisfaction — Toma e colleghi",
                "https://doi.org/10.1177/02654075221128994", 5);
        saveReference(id, "Couples' sexual communication and satisfaction — Mallory e colleghi",
                "https://pmc.ncbi.nlm.nih.gov/articles/PMC9153093/", 6);
        saveReference(id, "Financial factors and couple relationship satisfaction — Wilmarth e colleghi",
                "https://doi.org/10.1080/01926187.2025.2610780", 7);
        saveReference(id, "1522 — Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 8);

        saveArea(id, "valori", "Valori, impegno e progetti futuri", 1);
        saveArea(id, "comunicazione", "Comunicazione e comprensione reciproca", 2);
        saveArea(id, "conflitto", "Conflitto, riparazione e soluzione dei problemi", 3);
        saveArea(id, "sostegno", "Sostegno emotivo e responsività", 4);
        saveArea(id, "intimita", "Affetto, intimità e confini", 5);
        saveArea(id, "quotidianita", "Vita quotidiana, ruoli e responsabilità", 6);
        saveArea(id, "denaro", "Denaro e decisioni materiali", 7);
        saveArea(id, "autonomia", "Tempo condiviso, socialità e autonomia", 8);

        saveQuestions(id, List.of(
                q("valori", "Condividiamo priorità simili su ciò che conta nella nostra relazione."),
                q("valori", "Le nostre aspettative sul tipo di impegno desiderato sono conciliabili."),
                q("valori", "I nostri progetti futuri possono trovare spazio nella stessa relazione."),
                q("valori", "I percorsi personali di ciascuno possono essere sostenuti senza mettere in discussione il legame."),
                q("comunicazione", "Riusciamo a dire con chiarezza ciò di cui abbiamo bisogno."),
                q("comunicazione", "Quando uno di noi parla di qualcosa di importante, l'altro cerca di comprenderlo."),
                q("comunicazione", "Prima di trarre conclusioni, possiamo chiederci chiarimenti."),
                q("comunicazione", "Possiamo affrontare argomenti delicati senza evitarli a lungo."),
                q("conflitto", "Durante un disaccordo riusciamo a mantenere rispetto reciproco."),
                q("conflitto", "Dopo una pausa riusciamo a riprendere una discussione rimasta aperta."),
                q("conflitto", "Quando uno di noi ferisce l'altro, può riconoscere la propria responsabilità."),
                q("conflitto", "Sui problemi concreti riusciamo a trovare soluzioni praticabili per entrambi."),
                q("sostegno", "Nei momenti difficili posso contare sulla disponibilità del mio partner."),
                q("sostegno", "Le mie emozioni possono essere accolte senza essere sminuite."),
                q("sostegno", "Possiamo dirci quale tipo di aiuto sarebbe davvero utile."),
                q("sostegno", "I successi personali di ciascuno trovano spazio e riconoscimento nella coppia."),
                q("intimita", "I nostri modi di esprimere affetto sono conciliabili."),
                q("intimita", "Possiamo parlare del livello di vicinanza fisica che ciascuno desidera."),
                q("intimita", "I confini espressi nella sfera affettiva o intima vengono rispettati."),
                q("intimita", "Le differenze nel desiderio di contatto o sessualità possono essere affrontate senza pressione."),
                q("quotidianita", "La distribuzione delle responsabilità quotidiane ci appare sostenibile."),
                q("quotidianita", "Possiamo fare affidamento sugli impegni pratici presi reciprocamente."),
                q("quotidianita", "I nostri ritmi e orari possono essere organizzati senza penalizzare sempre la stessa persona."),
                q("quotidianita", "Le decisioni pratiche che riguardano entrambi vengono condivise."),
                q("denaro", "Possiamo parlare apertamente delle questioni economiche che riguardano la coppia."),
                q("denaro", "Le nostre priorità su spese e risparmio sono conciliabili."),
                q("denaro", "Gli accordi sulle spese comuni sono abbastanza chiari per entrambi."),
                q("denaro", "Le differenze nelle risorse economiche possono essere gestite senza trasformarsi in potere sull'altro."),
                q("autonomia", "La quantità di tempo che trascorriamo insieme è compatibile con i bisogni di entrambi."),
                q("autonomia", "Ciascuno può mantenere interessi e spazi personali senza minacciare il legame."),
                q("autonomia", "Riusciamo a conciliare la vita di coppia con amicizie e altre relazioni importanti."),
                q("autonomia", "Nei periodi di cambiamento possiamo rinegoziare vicinanza e autonomia.")));

        String commonLimits = "Il risultato descrive una sola prospettiva e non dimostra compatibilità oggettiva, reciprocità, soddisfazione del partner, durata futura o sicurezza. "
                + "Differenze, conflitti e bisogni diversi non rendono automaticamente una coppia incompatibile, mentre aree positive non compensano pressioni, paura o confini non rispettati. "
                + "Il questionario non prescrive di restare o separarsi; se vuoi comprendere un problema persistente puoi parlarne con un professionista qualificato, individualmente o in coppia quando è sicuro. In caso di pericolo immediato chiama il 112; se sei una donna che vive violenza o stalking, il 1522 offre supporto gratuito anche via chat.";

        saveGlobal(id, "LOW",
                "La compatibilità percepita nella coppia sembra poco espressa nelle risposte",
                "Le risposte descrivono una compatibilità percepita contenuta in tutti gli otto ambiti esplorati. Il profilo riguarda il periodo recente e la tua prospettiva, senza stabilire il valore o il futuro della relazione.",
                "Differenze ampie possono riguardare bisogni, valori, fase del rapporto o condizioni esterne, ma anche temi ancora poco osservati o mai discussi. Considera quali ambiti sono importanti per te, che cosa è negoziabile e che cosa costituisce un confine; aree, pesi e soglie sono editoriali. " + commonLimits);
        saveGlobal(id, "MIXED",
                "La compatibilità percepita nella coppia sembra moderata o variabile tra gli ambiti",
                "Le risposte collocano la compatibilità percepita tra livelli contenuti e intermedi, senza ambiti al livello editoriale più alto. Alcune parti della relazione possono apparire più conciliabili di altre e meritano una lettura separata.",
                "La variabilità può dipendere da argomenti affrontati in modo diverso, opportunità limitate di osservazione o bisogni che cambiano nel tempo. Può essere utile distinguere una differenza accettata da un accordo solo apparente e osservare se entrambi possono esprimere preferenze; soglie e profili restano editoriali. " + commonLimits);
        saveGlobal(id, "FOCUSED",
                "La compatibilità percepita nella coppia sembra più espressa in alcuni ambiti",
                "Uno o più ambiti raccolgono una compatibilità percepita elevata, mentre altri risultano intermedi o contenuti. Le risorse della coppia appaiono quindi specifiche e non vanno generalizzate automaticamente all'intera relazione.",
                "Gli ambiti più positivi possono indicare accordi o modi di collaborare da proteggere; quelli più contenuti possono riguardare differenze negoziabili, vincoli esterni o confini non conciliabili. Differenze piccole tra barre non hanno significato psicometrico e gli ambiti non hanno necessariamente lo stesso peso per te; la struttura resta editoriale. " + commonLimits);
        saveGlobal(id, "BROAD",
                "La compatibilità percepita nella coppia sembra ampiamente espressa",
                "Le risposte esprimono una compatibilità percepita elevata in almeno sette degli otto ambiti esplorati. La configurazione appare ampia, pur senza significare accordo perfetto o assenza di difficoltà circoscritte.",
                "Può essere utile riconoscere quali dialoghi, accordi e condizioni sostengono questa percezione e come vengono rinegoziati quando il contesto cambia. Un profilo ampio non dimostra che ogni differenza sia risolta; aree, pesi e soglie sono editoriali e non predicono stabilità, fedeltà o benessere futuro. " + commonLimits);

        saveAreaInsights(id, "valori",
                "La conciliabilità percepita di priorità, impegno e progetti risulta contenuta. Può riflettere differenze reali o temi non ancora affrontati e non stabilisce quale scelta sia corretta.",
                "Valori e progetti appaiono conciliabili in parte o in modo variabile. Osserva quali differenze possono essere negoziate e quali riguardano confini importanti.",
                "Valori, aspettative di impegno e progetti appaiono ampiamente conciliabili. Il dato non garantisce che resteranno invariati o che il partner li descriverebbe allo stesso modo.");
        saveAreaInsights(id, "comunicazione",
                "Chiarezza, ascolto e possibilità di affrontare temi delicati risultano poco riconoscibili. Stress, stile comunicativo e sicurezza del confronto possono influire sulla percezione.",
                "La comunicazione appare accessibile in alcune situazioni e più difficile in altre. Considera argomenti, tempi e condizioni che facilitano o ostacolano la comprensione.",
                "Chiarezza, ascolto e confronto sui temi importanti risultano ben riconoscibili. Non significa assenza di incomprensioni o accordo su tutto.");
        saveAreaInsights(id, "conflitto",
                "Rispetto nel disaccordo, ripresa del dialogo e riparazione risultano poco riconoscibili. La frequenza dei conflitti da sola non definisce questa area.",
                "La gestione dei disaccordi appare costruttiva in parte o in modo variabile. Osserva che cosa accade dopo escalation, pause, errori e tentativi di accordo.",
                "Rispetto, responsabilità e ricerca di soluzioni risultano ampiamente riconoscibili durante i disaccordi. Non esclude conflitti intensi o temi ancora aperti.");
        saveAreaInsights(id, "sostegno",
                "Disponibilità, accoglienza emotiva e sostegno adeguato risultano poco riconoscibili. Bisogni diversi o non esplicitati possono contribuire senza rendere irrilevante la mancanza percepita.",
                "Il sostegno appare presente in alcune circostanze e meno adeguato in altre. Può essere utile distinguere quantità di aiuto e corrispondenza con ciò che serve.",
                "Disponibilità, accoglienza e riconoscimento risultano ampiamente presenti nella percezione riferita. Il dato non dimostra che ogni bisogno venga compreso o soddisfatto.");
        saveAreaInsights(id, "intimita",
                "Modalità affettive, dialogo sulla vicinanza e rispetto dei confini risultano poco conciliabili. Non esiste una quantità universale di contatto o sessualità adeguata a ogni coppia.",
                "Affetto e intimità appaiono conciliabili in parte o a seconda del momento. Osserva se desideri e limiti possono essere espressi senza pressione.",
                "Modalità affettive, dialogo sulla vicinanza e rispetto dei confini risultano ampiamente conciliabili. Non certifica consenso in ogni situazione, che deve restare libero e specifico.");
        saveAreaInsights(id, "quotidianita",
                "Divisione delle responsabilità, affidabilità e decisioni pratiche risultano poco conciliabili. Condizioni di lavoro, salute o cura possono incidere sulla distribuzione.",
                "La gestione quotidiana appare sostenibile in parte o con differenze tra compiti e periodi. Considera chiarezza degli accordi e possibilità reale di rinegoziarli.",
                "Responsabilità, impegni e decisioni pratiche risultano ampiamente conciliabili. Non dimostra che il carico sia oggettivamente uguale o immutabile.");
        saveAreaInsights(id, "denaro",
                "Dialogo, priorità e accordi economici risultano poco conciliabili. Le differenze di risorse sono condizioni concrete e non misurano il valore dei partner.",
                "La gestione economica appare condivisa in alcuni aspetti e meno chiara in altri. Osserva priorità, informazioni disponibili e potere nelle decisioni comuni.",
                "Dialogo e accordi sulle questioni economiche risultano ampiamente conciliabili. Non misura stabilità finanziaria, reddito o assenza di vulnerabilità.");
        saveAreaInsights(id, "autonomia",
                "Tempo insieme, spazi personali e relazioni sociali risultano poco conciliabili. Bisogni diversi non sono di per sé sbagliati, ma possono richiedere accordi espliciti.",
                "Vicinanza e autonomia appaiono equilibrate in parte o in modo variabile. Considera se entrambi possono esprimere bisogni e mantenere reti importanti.",
                "Tempo condiviso, socialità e autonomia risultano ampiamente conciliabili. Il dato non stabilisce una quantità ideale né esclude cambiamenti futuri.");
    }

    private void seedPerceivedEmotionalInvalidationTest() {
        String id = "invalidazione-emotiva-subita";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Le mie emozioni vengono invalidate?",
                "Auto-osservazione informativa",
                "Esplora come una persona significativa risponde quando condividi emozioni: minimizzazione, giudizio e chiusura dell'espressione.",
                "5 min · 18 domande",
                "Questo questionario per adulti è informativo, originale e non validato. Pensa sempre alla stessa persona con cui hai avuto contatti regolari e alcune occasioni di condividere emozioni nell'ultimo mese; se queste occasioni sono state poche, il risultato ha significato limitato. Non accerta invalidazione, manipolazione, abuso, intenzioni o diagnosi e puoi interromperti in qualsiasi momento.",
                version, false,
                "Frequenza complessiva delle esperienze esplorate",
                "Frequenza delle esperienze nell'ambito",
                true, 35).withSeo(
                "Le mie emozioni vengono invalidate? Test informativo | Spazio Test",
                "Questionario informativo su minimizzazione, giudizio e rifiuto dell'espressione emotiva in una relazione specifica. 18 domande, senza diagnosi.")
                .withResponseInstruction("Pensando all'ultimo mese e sempre alla stessa persona, quando le hai comunicato un'emozione, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "The Perceived Invalidation of Emotion Scale (PIES) — Zielinski e Veilleux",
                "https://doi.org/10.1037/pas0000584", 1);
        saveReference(id, "The PIES in a Portuguese sample — Brandão e colleghi",
                "https://doi.org/10.1007/s12144-020-01238-6", 2);
        saveReference(id, "Perceived Emotional Invalidation, Psychological Distress and Relationship Satisfaction in Couples — Brandão",
                "https://doi.org/10.1177/00332941241279372", 3);
        saveReference(id, "Perceived Emotion Invalidation Predicts Daily Affect and Stressors — Zielinski e colleghi",
                "https://doi.org/10.1080/10615806.2022.2033973", 4);
        saveReference(id, "The who and what of validation — Kuo e colleghi",
                "https://doi.org/10.1186/s40479-022-00185-x", 5);
        saveReference(id, "Psychometric properties of the Italian PIES — dataset",
                "https://doi.org/10.17632/gx6t7jhjtz.1", 6);
        saveReference(id, "1522 — Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 7);

        saveArea(id, "minimizzazione", "Minimizzazione e mancato ascolto", 1);
        saveArea(id, "giudizio", "Giudizio e correzione dell'emozione", 2);
        saveArea(id, "rifiuto", "Rifiuto dell'espressione emotiva", 3);

        saveQuestions(id, List.of(
                q("minimizzazione", "La persona ha trattato come poco importante l'emozione che ho espresso."),
                q("minimizzazione", "Mi ha invitato a superare in fretta ciò che ho provato."),
                q("minimizzazione", "Ha cambiato argomento durante il mio tentativo di spiegare un'emozione."),
                q("minimizzazione", "Ha confrontato la mia situazione con quella di altri per ridimensionare ciò che ho provato."),
                q("minimizzazione", "Ha descritto la mia reazione emotiva come eccessiva senza chiedermi cosa stesse accadendo."),
                q("minimizzazione", "Ha risposto come se ciò che ho sentito non meritasse di essere preso sul serio."),
                q("giudizio", "Mi ha detto che non avrei dovuto provare quell'emozione."),
                q("giudizio", "Ha stabilito quale emozione avrei dovuto sentire al suo posto."),
                q("giudizio", "Ha giudicato il mio carattere a partire dall'emozione che avevo espresso."),
                q("giudizio", "Ha ridicolizzato il modo in cui ho manifestato un'emozione."),
                q("giudizio", "Ha usato la mia emozione per rendere meno credibile ciò che ho detto."),
                q("giudizio", "Ha presentato il mio bisogno di ascolto emotivo come un difetto personale."),
                q("rifiuto", "Ha mostrato irritazione quando ho nominato ciò che ho provato."),
                q("rifiuto", "Mi ha chiesto di nascondere un'emozione per non metterla a disagio."),
                q("rifiuto", "Ha interrotto la conversazione appena ho espresso un'emozione difficile."),
                q("rifiuto", "Ha ripreso il dialogo soltanto dopo che ho smesso di parlare di ciò che ho provato."),
                q("rifiuto", "È diventata distante dopo che avevo condiviso un'emozione."),
                q("rifiuto", "Mi ha fatto capire che le mie emozioni erano un peso nel rapporto.")));

        String commonLimits = "Il risultato descrive la tua percezione e non accerta invalidazione intenzionale, manipolazione, abuso, diagnosi, colpa o verità dei fatti. "
                + "Riconoscere un'emozione non significa concordare con ogni interpretazione o accettare comportamenti dannosi; una pausa o un limite rispettoso non equivalgono automaticamente a invalidazione. "
                + "Se nel rapporto sono presenti paura, controllo, minacce o violenza, considera la sicurezza indipendentemente dalla media: in pericolo immediato chiama il 112 e, se sei una donna che vive violenza o stalking, puoi contattare il 1522 anche via chat.";

        saveGlobal(id, "LOW",
                "Le esperienze di invalidazione emotiva sembrano poco presenti nelle tue risposte",
                "Le risposte esplorate risultano poco frequenti in tutti e tre gli ambiti. Nell'ultimo mese non emerge quindi una configurazione diffusa di minimizzazione, giudizio o rifiuto dell'espressione emotiva con la persona scelta.",
                "Questo andamento non esclude un episodio importante, altre forme di mancato ascolto o situazioni avvenute fuori dal periodo considerato. Una risposta diversa da quella desiderata o un disaccordo non bastano a definire invalidazione. " + commonLimits);
        saveGlobal(id, "MIXED",
                "Le esperienze di invalidazione emotiva sembrano presenti in modo variabile",
                "Le risposte mostrano una frequenza intermedia o diversa tra gli ambiti, senza che uno raggiunga il livello editoriale più alto. Alcune occasioni possono essere state vissute come poco accoglienti, mentre altre sembrano aver lasciato maggiore spazio all'emozione.",
                "Può essere utile osservare quali emozioni, contesti o conversazioni precedono queste risposte e se la persona riesce poi a comprendere, riconoscere l'impatto o riparare. Stress, incomprensione e differenze comunicative possono contribuire, ma non rendono irrilevante ciò che hai vissuto. " + commonLimits);
        saveGlobal(id, "FOCUSED",
                "Le esperienze di invalidazione emotiva sembrano più presenti in un ambito",
                "Uno dei tre ambiti raccoglie risposte riferite con maggiore frequenza, mentre gli altri risultano più contenuti. Il profilo orienta quindi verso un modo specifico in cui l'espressione emotiva viene ricevuta, senza definire automaticamente l'intera relazione.",
                "Leggi l'ambito emergente tornando agli episodi concreti, alla ripetizione e a ciò che accade dopo che provi a chiarire. Giudizio, ridicolo o chiusura sistematica possono avere un impatto anche se concentrati in un solo ambito. " + commonLimits);
        saveGlobal(id, "BROAD",
                "Le esperienze di invalidazione emotiva sembrano molto presenti in più ambiti",
                "Le risposte indicano esperienze frequenti in almeno due dei tre ambiti. Minimizzazione, giudizio o rifiuto dell'espressione sembrano quindi ricorrere in più modi nel rapporto e nel periodo considerato.",
                "Un andamento ampio rende utile osservare persistenza, impatto sulla disponibilità a parlare e possibilità di ottenere ascolto o riparazione, senza ridurre tutto a una singola etichetta. Le tre aree sono lenti editoriali e non sottotipi validati. " + commonLimits);

        saveAreaInsights(id, "minimizzazione",
                "Sminuire, affrettare o non prendere sul serio l'emozione risulta poco frequente. Non esclude un episodio importante o forme di ascolto non esplorate.",
                "Minimizzazione o mancato ascolto compaiono in alcune occasioni. Osserva contesto, ripetizione e possibilità di tornare sulla conversazione con maggiore attenzione.",
                "Sminuire, affrettare o non prendere sul serio ciò che provi risulta frequente. L'area descrive le risposte riferite e non accerta intenzione o qualità complessiva del rapporto.");
        saveAreaInsights(id, "giudizio",
                "Giudizi, ridicolo o prescrizioni su ciò che dovresti sentire risultano poco frequenti. Non certifica accordo o comprensione in ogni confronto.",
                "In alcune occasioni l'emozione sembra essere giudicata o corretta. Distingui la valutazione dell'emozione dal disaccordo sui fatti o dal limite posto a un comportamento.",
                "Giudizi, ridicolo o tentativi di stabilire ciò che dovresti provare risultano frequenti. Questo non rivela intenzioni né stabilisce la verità della situazione discussa.");
        saveAreaInsights(id, "rifiuto",
                "Irritazione, chiusura o distanza dopo l'espressione emotiva risultano poco frequenti. Non esclude indisponibilità occasionali o situazioni non misurate.",
                "L'espressione emotiva incontra talvolta irritazione, chiusura o distanza. Osserva se una pausa viene spiegata e se il dialogo può riprendere senza negare ciò che provi.",
                "Irritazione, chiusura o distanza dopo che esprimi emozioni risultano frequenti. L'area non distingue da sola una difficoltà comunicativa da un pattern più ampio e non accerta abuso.");
    }

    private void seedRelationalTriangulationTest() {
        String id = "triangolazione-subita";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Ho vissuto dinamiche di triangolazione?",
                "Auto-osservazione informativa",
                "Esplora il coinvolgimento di terze persone nella comunicazione, nei confronti, negli schieramenti e nei confini di una relazione sentimentale.",
                "6 min · 20 domande",
                "Questo questionario per adulti è informativo, originale e non validato; pensa agli ultimi tre mesi e sempre alla stessa relazione sentimentale attuale o recente: se le occasioni pertinenti sono state poche, il risultato ha significato limitato. Coinvolgere altre persone non prova di per sé triangolazione, manipolazione o infedeltà; supporto, mediazione concordata, amicizie e relazioni consensualmente non monogame richiedono una lettura contestuale. Puoi interromperti in qualsiasi momento.",
                version, false,
                "Frequenza complessiva delle dinamiche esplorate",
                "Frequenza delle esperienze nell'area",
                true, 36).withSeo(
                "Ho vissuto dinamiche di triangolazione? Test | Spazio Test",
                "Questionario informativo sul coinvolgimento di terze persone in una relazione sentimentale: comunicazione indiretta, confronti, schieramenti e confini.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e sempre alla stessa relazione sentimentale attuale o recente, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "The Triangulation in Relationships Inventory (TRI) — Bresin e colleghi",
                "https://doi.org/10.1037/cfp0000094", 1);
        saveReference(id, "The Motivations and Behaviors of Jealousy Induction — Mattingly e colleghi",
                "https://doi.org/10.1007/s12144-012-9144-3", 2);
        saveReference(id, "Jealousy and the use of relational influence strategies — Mandal e colleghi",
                "https://doi.org/10.7366/1896180020153306", 3);
        saveReference(id, "Why do people use jealousy induction? — Kaufman-Parks e colleghi",
                "https://doi.org/10.1177/0265407518802451", 4);
        saveReference(id, "Validation of the Italian brief Multidimensional Jealousy Scale — Diotaiuti e colleghi",
                "https://doi.org/10.3389/fpsyg.2022.1013584", 5);
        saveReference(id, "Definizioni e indicatori sulla violenza psicologica — Istat",
                "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", 6);
        saveReference(id, "1522 — Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 7);

        saveArea(id, "mediazione", "Comunicazione indiretta e mediazione", 1);
        saveArea(id, "confronti", "Confronti e rivalità", 2);
        saveArea(id, "alleanze", "Schieramenti e coalizioni", 3);
        saveArea(id, "confini", "Ambiguità e pressione legata a terze persone", 4);

        saveQuestions(id, List.of(
                q("mediazione", "La persona ha affidato a qualcun altro messaggi che riguardavano direttamente il nostro rapporto."),
                q("confronti", "La persona ha confrontato il mio aspetto con quello di un'altra persona."),
                q("alleanze", "La persona mi ha detto che altre persone erano d'accordo con la sua versione di un nostro problema."),
                q("confini", "La persona ha mostrato particolare vicinanza con qualcun altro subito dopo un conflitto tra noi."),
                q("mediazione", "Ho appreso da terzi questioni che la persona ha evitato di discutere con me."),
                q("confronti", "La persona ha confrontato il mio modo di comportarmi con quello di un ex partner."),
                q("alleanze", "Ha invitato qualcuno a prendere posizione in un conflitto tra noi."),
                q("confini", "Ha mantenuto poco chiari i confini con una terza persona anche dopo che avevo chiesto chiarezza."),
                q("mediazione", "La persona ha chiesto a qualcuno di intervenire in un disaccordo prima di cercare un confronto diretto con me."),
                q("confronti", "Durante un disaccordo, ha citato qualcuno che avrebbe gestito meglio la situazione."),
                q("alleanze", "Ha condiviso dettagli di un nostro disaccordo con terzi e ha usato le loro reazioni nel confronto con me."),
                q("confini", "Ha lasciato aperta la possibilità di preferire un'altra persona al nostro rapporto."),
                q("mediazione", "Una terza persona mi ha riferito critiche o richieste provenienti dalla persona."),
                q("confronti", "Ha richiamato l'attenzione ricevuta da altre persone mentre parlavamo del nostro rapporto."),
                q("alleanze", "Mi ha messo di fronte a una scelta tra sostenere la persona e sostenere qualcun altro."),
                q("confini", "Ha richiamato la possibilità di rivolgersi a qualcun altro per farmi accettare una richiesta."),
                q("mediazione", "Per chiarire un problema tra noi, ho dovuto passare attraverso un'altra persona."),
                q("confronti", "Ha presentato una terza persona come esempio di ciò che avrei dovuto essere."),
                q("alleanze", "Ha trattato l'opinione di una terza persona come prova che la mia posizione fosse sbagliata."),
                q("confini", "La presenza di una terza persona ha reso più difficile per me esprimere bisogni o limiti.")));

        String commonLimits = "Il risultato descrive la tua percezione e non accerta triangolazione intenzionale, manipolazione, abuso, infedeltà, accordi violati, colpa o diagnosi. "
                + "Chiedere supporto, avere amicizie, ricorrere a una mediazione concordata o vivere una non-monogamia consensuale non costituisce di per sé una dinamica problematica. "
                + "Se nel rapporto sono presenti paura, isolamento, minacce, coercizione o violenza, considera la sicurezza indipendentemente dalla media: in pericolo immediato chiama il 112 e, se sei una donna che vive violenza o stalking, puoi contattare il 1522 anche via chat.";

        saveGlobal(id, "LOW",
                "Le dinamiche di triangolazione relazionale sembrano poco presenti nelle tue risposte",
                "Le esperienze esplorate risultano poco frequenti in tutte e quattro le aree. Negli ultimi tre mesi non emerge quindi un coinvolgimento diffuso di terze persone nella comunicazione, nei confronti, negli schieramenti o nella pressione sui confini.",
                "Questo andamento non esclude un episodio importante, una dinamica avvenuta fuori dal periodo scelto o forme non esplorate dal questionario. Conta anche se il coinvolgimento di altre persone è concordato, trasparente e rispettoso dei confini. " + commonLimits);
        saveGlobal(id, "MIXED",
                "Le dinamiche di triangolazione relazionale sembrano presenti in modo variabile",
                "Le risposte mostrano frequenze intermedie o differenze tra le aree, senza che una raggiunga il livello editoriale più alto. Il coinvolgimento di terze persone può quindi dipendere dai contesti o assumere forme non costanti.",
                "Può essere utile osservare in quali situazioni compaiono queste esperienze, se vengono spiegate e se resta possibile un confronto diretto. Supporto legittimo e mediazione concordata possono somigliare ad alcuni comportamenti, mentre segretezza, pressione e ripetizione ne cambiano il significato possibile. " + commonLimits);
        saveGlobal(id, "FOCUSED",
                "Le dinamiche di triangolazione relazionale sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta verso modi specifici in cui terze persone entrano nel rapporto, senza definire automaticamente l'intera relazione.",
                "Torna agli episodi concreti dell'area o delle aree emergenti e considera sequenza, trasparenza, accordi e possibilità di riparazione. Anche un andamento circoscritto può avere un impatto se rende difficile parlare direttamente, esprimere limiti o sentirsi al sicuro. " + commonLimits);
        saveGlobal(id, "BROAD",
                "Le dinamiche di triangolazione relazionale sembrano molto presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree. Terze persone sembrano quindi entrare ripetutamente nel rapporto attraverso più canali, pur senza chiarire intenzioni, accordi o significato di ogni episodio.",
                "Un andamento ampio rende utile osservare persistenza, interferenza con il confronto diretto e impatto sulla tua autonomia o sicurezza. Le quattro aree sono lenti editoriali e non sottotipi validati, perciò il risultato va letto insieme al contesto concreto. " + commonLimits);

        saveAreaInsights(id, "mediazione",
                "Messaggi indiretti e interventi di terzi risultano poco frequenti. Non esclude una mediazione occasionale o un episodio importante.",
                "Comunicazione indiretta o mediazione compaiono in alcune occasioni. Osserva se sono concordate e se facilitano davvero un confronto successivo tra voi.",
                "Messaggi affidati a terzi o chiarimenti che richiedono intermediari risultano frequenti. L'area non distingue da sola supporto legittimo, evitamento o pressione intenzionale.");
        saveAreaInsights(id, "confronti",
                "Confronti con altre persone o ex partner risultano poco frequenti. Non certifica assenza di gelosia o sicurezza relazionale in ogni situazione.",
                "Confronti e richiami all'attenzione altrui compaiono in alcune occasioni. Considera tono, contesto e possibilità di spiegare l'impatto senza essere svalutato.",
                "Confronti con altre persone, ex partner o modelli ideali risultano frequenti. Il dato descrive ciò che riferisci e non prova un intento di suscitare rivalità.");
        saveAreaInsights(id, "alleanze",
                "Schieramenti e uso delle opinioni altrui nei conflitti risultano poco frequenti. Non esclude che ciascuno cerchi supporto fuori dalla coppia.",
                "Terze persone vengono talvolta richiamate come alleate o arbitri. Osserva se il loro coinvolgimento chiarisce il problema oppure rende più difficile esprimere una posizione diversa.",
                "Schieramenti, coalizioni o opinioni di terzi usate come prova risultano frequenti. L'area non stabilisce chi abbia ragione né se ogni coinvolgimento sia concordato.");
        saveAreaInsights(id, "confini",
                "Ambiguità o pressione legata a terze persone risultano poco frequenti. Non definisce accordi impliciti o espliciti della relazione.",
                "Confini poco chiari o richiami a terze persone compaiono in alcune occasioni. Può essere utile distinguere accordi condivisi, richieste di chiarezza e reazioni concrete ricevute.",
                "Ambiguità, pressione o difficoltà a esprimere limiti in presenza di terzi risultano frequenti. Il dato non prova infedeltà, abuso o intenzione manipolativa, ma l'impatto riferito merita attenzione.");
    }

    private void seedParanoidPersonalityTraitsInformationTest() {
        String id = "tratti-paranoidi-personalita-adulti";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id, "Tratti associati al disturbo paranoide di personalità", "Autovalutazione informativa",
                "Esplora letture di segnali ambigui, cautela nelle relazioni e persistenza dei dubbi, senza giudicare se siano fondati.",
                "5 min · 18 domande",
                "Questionario originale per adulti, informativo e non validato: pensa agli ultimi sei mesi e a relazioni e ambienti diversi. Le risposte non diagnosticano né escludono un disturbo paranoide di personalità e non stabiliscono se un sospetto sia fondato; minacce, abuso, discriminazione, trauma o violazioni reali dei confini possono rendere la cautela appropriata. Puoi interromperti in qualsiasi momento; se sei in pericolo immediato in Italia chiama il 112.",
                version, false, "Frequenza complessiva delle esperienze riferite", "Frequenza delle esperienze nell'area",
                true, 69).withSeo(
                "Disturbo paranoide di personalità: test informativo | Spazio Test",
                "Questionario informativo sui tratti associati al disturbo paranoide di personalità. 18 domande originali, nessuna diagnosi.")
                .withResponseInstruction("Pensando agli ultimi sei mesi e a relazioni e ambienti diversi, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "In search of hidden threats — Fanti e colleghi", "https://doi.org/10.1002/cpp.2913", 1);
        saveReference(id, "Psychometric Validation of the Italian 8-Item Green Paranoid Thoughts Scale — Preti e colleghi", "https://doi.org/10.1002/mpr.70097", 2);
        saveReference(id, "Explaining paranoia — Freeman e colleghi", "https://pmc.ncbi.nlm.nih.gov/articles/PMC10649488/", 3);
        saveReference(id, "Clinical descriptions and diagnostic requirements for ICD-11 — WHO", "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1", 4);
        saveReference(id, "Mistrustful and Misunderstood — Lee", "https://pubmed.ncbi.nlm.nih.gov/29399432/", 5);
        saveReference(id, "Culture and ICD-11 personality disorder — Hualparuca-Olivera e colleghi", "https://doi.org/10.1177/00207640241288205", 6);

        saveArea(id, "interpretazione", "Lettura di segnali ambigui", 1);
        saveArea(id, "cautela", "Cautela nelle relazioni", 2);
        saveArea(id, "persistenza", "Persistenza dei dubbi", 3);
        saveQuestions(id, List.of(
                q("interpretazione", "Ho pensato che un commento ambiguo contenesse una critica rivolta a me."),
                q("cautela", "Ho evitato di condividere un'informazione personale per timore che venisse usata contro di me."),
                q("persistenza", "Dopo una rassicurazione, ho continuato a dubitare delle intenzioni dell'altra persona."),
                q("interpretazione", "Ho cercato un significato nascosto in una frase detta da qualcuno."),
                q("cautela", "Ho temuto che una persona approfittasse della mia disponibilità."),
                q("persistenza", "Ho ripensato a lungo a un episodio per capire se qualcuno volesse danneggiarmi."),
                q("interpretazione", "Ho interpretato un gesto poco chiaro come segno di ostilità verso di me."),
                q("cautela", "Ho controllato con attenzione ciò che dicevo per timore che fosse riferito ad altri."),
                q("persistenza", "Anche dopo una spiegazione, ho continuato a cercare indizi di un'intenzione ostile."),
                q("interpretazione", "Ho pensato che un'esclusione non spiegata fosse intenzionale."),
                q("cautela", "Ho esitato a chiedere aiuto per timore che mi venisse poi chiesto qualcosa in cambio."),
                q("persistenza", "Un dubbio sulle intenzioni di qualcuno è rimasto nei miei pensieri per molto tempo."),
                q("interpretazione", "Ho letto una battuta ambigua come un possibile attacco personale."),
                q("cautela", "Ho tenuto per me un'opinione per timore che qualcuno la usasse contro di me."),
                q("persistenza", "Dopo aver chiarito un malinteso, ho continuato a chiedermi se ci fosse altro dietro."),
                q("interpretazione", "Ho pensato che un cambiamento nel comportamento di qualcuno nascondesse un'intenzione negativa."),
                q("cautela", "Ho evitato di affidare un compito a qualcuno per timore che agisse contro il mio interesse."),
                q("persistenza", "Ho continuato a osservare il comportamento di qualcuno dopo che un sospetto sembrava risolto.")));

        String limits = "Il profilo e le soglie sono editoriali e non validati: non accertano un disturbo, la fondatezza dei sospetti, le intenzioni altrui o la sicurezza della situazione. "
                + "Minacce, abuso, discriminazione, violazioni dei confini, trauma, stress e altri vissuti possono incidere sulle risposte; una cautela motivata non è un segno clinico. "
                + "Se i dubbi causano sofferenza o limitano la vita quotidiana, puoi parlarne con uno psicologo, psicoterapeuta, medico o servizio di salute mentale a prescindere dal profilo. Se sei in pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le esperienze di sospetto e cautela risultano poco presenti nelle tue risposte",
                "Negli ultimi sei mesi le esperienze esplorate risultano poco frequenti nelle tre aree. Questo profilo descrive soltanto la distribuzione delle risposte.",
                "Un livello contenuto non esclude un episodio importante o una difficoltà circoscritta. La prudenza può variare in base a persone e situazioni. " + limits);
        saveGlobal(id, "MIXED", "Le esperienze di sospetto e cautela risultano presenti in modo variabile",
                "Le frequenze sono intermedie o diverse tra le aree, senza un'area nella fascia editoriale più alta. La variabilità può riguardare contesti e relazioni differenti.",
                "Osserva in quali situazioni compaiono i dubbi e quali informazioni erano disponibili. Le differenze piccole tra barre non indicano cause o stabilità. " + limits);
        saveGlobal(id, "FOCUSED", "Le esperienze di sospetto e cautela emergono in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre sono più contenute. Il profilo orienta verso aspetti specifici senza estendersi a ogni relazione.",
                "Considera episodi concreti, persistenza e interferenza delle aree emerse. Una differenza tra aree non dice se il sospetto fosse giustificato. " + limits);
        saveGlobal(id, "BROAD", "Le esperienze di sospetto e cautela emergono in più aree",
                "Le risposte riferiscono esperienze frequenti di interpretazione, cautela e persistenza dei dubbi. La distribuzione è ampia nelle tre lenti editoriali.",
                "Osserva quanto questi vissuti persistano in contesti diversi e se interferiscano con relazioni o attività. Un quadro ampio non è una diagnosi e non smentisce minacce reali. " + limits);

        saveAreaInsights(id, "interpretazione",
                "Letture negative di segnali ambigui sono poco riferite; non esclude episodi specifici.",
                "Letture negative di segnali ambigui compaiono in parte; il contesto può cambiare il loro significato.",
                "Letture negative di segnali ambigui sono frequenti; l'area non verifica intenzioni o prove disponibili.");
        saveAreaInsights(id, "cautela",
                "Cautela nel condividere e affidarsi è poco riferita; non misura la sicurezza degli ambienti.",
                "Cautela nel condividere e affidarsi compare in alcune situazioni; considera confini e precedenti reali.",
                "Cautela nel condividere e affidarsi è frequente; può essere protettiva in situazioni di minaccia o abuso.");
        saveAreaInsights(id, "persistenza",
                "Dubbi che restano dopo chiarimenti sono poco riferiti; non esclude una preoccupazione importante.",
                "Alcuni dubbi persistono dopo chiarimenti; osserva durata e informazioni successive.",
                "Dubbi che restano dopo chiarimenti sono frequenti; questo non stabilisce se fossero fondati.");
    }

    private void seedAvoidantPersonalityTraitsInformationTest() {
        String id = "tratti-evitanti-personalita-adulti";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Tratti associati al disturbo evitante di personalità",
                "Autovalutazione informativa",
                "Esplora sensibilità al giudizio, percezione di inadeguatezza, evitamento e apertura nelle relazioni.",
                "6 min · 24 domande",
                "Questo questionario per adulti è informativo, originale e non validato: non diagnostica né esclude un disturbo evitante di personalità. Pensa agli ultimi sei mesi e a contesti sociali e relazionali significativi; ansia sociale, introversione, attaccamento, cultura, neurodivergenza, esperienze di rifiuto e barriere reali possono influire sulle risposte. Puoi interromperti in qualsiasi momento.",
                version, false,
                "Frequenza complessiva delle esperienze esplorate",
                "Frequenza delle esperienze nell'area",
                true, 37).withSeo(
                "Tratti evitanti di personalità nell'adulto: test | Spazio Test",
                "Questionario informativo per adulti su sensibilità al giudizio, inadeguatezza percepita, evitamento e apertura relazionale. 24 domande, senza diagnosi.")
                .withResponseInstruction("Pensando agli ultimi sei mesi e ai contesti sociali e relazionali significativi, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "Avoidant personality disorder: current insights — Lampe e Malhi",
                "https://pubmed.ncbi.nlm.nih.gov/29563846/", 1);
        saveReference(id, "Differentiating social phobia from avoidant personality disorder — Lampe",
                "https://pubmed.ncbi.nlm.nih.gov/26129819/", 2);
        saveReference(id, "Social anxiety disorder and avoidant personality disorder from an interpersonal perspective — Frandsen e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/30656823/", 3);
        saveReference(id, "Clinical descriptions and diagnostic requirements for ICD-11 — WHO",
                "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1", 4);
        saveReference(id, "The Italian Version of the Inventory of Interpersonal Problems (IIP-32) — Lo Coco e colleghi",
                "https://doi.org/10.3389/fpsyg.2018.00341", 5);
        saveReference(id, "Percorsi di cura per i disturbi gravi di personalità — Ministero della Salute",
                "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_2461_allegato.pdf", 6);

        saveArea(id, "valutazione", "Sensibilità a critica e rifiuto", 1);
        saveArea(id, "inadeguatezza", "Percezione di inadeguatezza e non appartenenza", 2);
        saveArea(id, "evitamento", "Evitamento e restrizione delle opportunità", 3);
        saveArea(id, "vicinanza", "Inibizione nella vicinanza e nell'apertura", 4);

        saveQuestions(id, List.of(
                q("valutazione", "Prima di parlare in un gruppo, ho avuto timore che ciò che avrei detto sarebbe stato criticato."),
                q("inadeguatezza", "In un gruppo, mi sono sentito/a fuori posto."),
                q("evitamento", "Ho rinunciato a un'attività perché avrei dovuto conoscere persone nuove."),
                q("vicinanza", "Ho condiviso poco di me finché non mi sono sentito/a certo/a di piacere all'altra persona."),
                q("valutazione", "Un'osservazione critica è rimasta a lungo nei miei pensieri."),
                q("inadeguatezza", "Mi sono sentito/a meno capace socialmente delle persone intorno a me."),
                q("evitamento", "Ho lasciato passare un'opportunità per evitare di espormi al giudizio altrui."),
                q("vicinanza", "Mi sono trattenuto/a dal mostrare affetto per timore di essere respinto/a."),
                q("valutazione", "Ho interpretato un'accoglienza poco calorosa come un possibile rifiuto."),
                q("inadeguatezza", "Ho pensato di avere poco da offrire in una relazione."),
                q("evitamento", "Sono rimasto/a ai margini di un gruppo finché non mi sono sentito/a accettato/a."),
                q("vicinanza", "Ho evitato di chiedere vicinanza per timore di una risposta negativa."),
                q("valutazione", "Ho cercato segnali che indicassero se sarei stato/a accettato/a."),
                q("inadeguatezza", "Ho dubitato di essere una persona interessante per gli altri."),
                q("evitamento", "Ho rifiutato inviti per timore di sentirmi inadeguato/a."),
                q("vicinanza", "Ho mantenuto le distanze pur desiderando conoscere meglio qualcuno."),
                q("valutazione", "Mi sono sentito/a molto esposto/a quando il mio comportamento è stato valutato da qualcuno."),
                q("inadeguatezza", "Ho pensato che, conoscendomi meglio, gli altri avrebbero notato i miei difetti."),
                q("evitamento", "Ho evitato di esprimere un'opinione per timore che fosse criticata."),
                q("vicinanza", "Durante conversazioni personali, ho controllato molto ciò che ho detto per non essere giudicato/a."),
                q("valutazione", "Dopo un errore sociale, ho avuto timore che gli altri mi giudicassero negativamente nel complesso."),
                q("inadeguatezza", "Mi sono considerato/a poco adatto/a a situazioni sociali nuove."),
                q("evitamento", "Ho scelto attività familiari per ridurre il rischio di sentirmi in imbarazzo."),
                q("vicinanza", "Ho aspettato segnali chiari di accettazione prima di esprimere un bisogno personale.")));

        String commonLimits = "Il risultato è descrittivo e non accerta un disturbo di personalità, gravità, rischio, abilità sociali o valore personale; aree e soglie sono editoriali e non validate. "
                + "Esperienze di ansia sociale, introversione, attaccamento, cultura, neurodivergenza, discriminazione, rifiuto, umore e condizioni ambientali possono produrre risposte simili, mentre un punteggio contenuto non esclude difficoltà circoscritte. "
                + "Se queste esperienze causano sofferenza o limitano relazioni, studio, lavoro o opportunità, puoi parlarne con uno psicologo, psicoterapeuta, medico o servizio di salute mentale indipendentemente dal livello ottenuto.";

        saveGlobal(id, "LOW",
                "I tratti associati al disturbo evitante di personalità sembrano poco presenti nelle tue risposte",
                "Le esperienze esplorate risultano poco frequenti in tutte e quattro le aree negli ultimi sei mesi. Non emerge quindi una configurazione ampia di timore del giudizio, inadeguatezza percepita, rinuncia e inibizione relazionale.",
                "Questo andamento non esclude un episodio importante, una difficoltà limitata a un contesto o esperienze fuori dal periodo considerato. Preferire ambienti tranquilli o poche relazioni può essere una scelta e non una difficoltà. " + commonLimits);
        saveGlobal(id, "MIXED",
                "I tratti associati al disturbo evitante di personalità sembrano presenti in modo variabile",
                "Le risposte mostrano frequenze intermedie o differenze tra le aree, senza che una raggiunga il livello editoriale più alto. Queste esperienze possono quindi cambiare tra contesti, persone e situazioni.",
                "Può essere utile osservare dove compare la variabilità: familiarità, ruolo, potere, possibilità di prepararsi e accoglienza ricevuta possono modificare il modo di partecipare. Le differenze tra barre non sono una misura di stabilità o causa. " + commonLimits);
        saveGlobal(id, "FOCUSED",
                "I tratti associati al disturbo evitante di personalità sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta quindi verso aspetti specifici e non descrive automaticamente ogni relazione o contesto.",
                "Torna agli episodi concreti delle aree emergenti e considera quanto siano persistenti, quali situazioni li attivino e quali opportunità limitino. Una difficoltà focalizzata può meritare attenzione anche senza un andamento diffuso. " + commonLimits);
        saveGlobal(id, "BROAD",
                "I tratti associati al disturbo evitante di personalità sembrano molto presenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree. Timore del giudizio, percezione di inadeguatezza, evitamento o inibizione sembrano quindi attraversare più aspetti della vita recente.",
                "Un andamento ampio rende utile osservare persistenza, contesti, sofferenza e interferenza con relazioni o opportunità, senza trasformare le barre in una diagnosi. Anche esperienze di esclusione reale o ambienti poco accessibili possono contribuire e richiedono una lettura contestuale. " + commonLimits);

        saveAreaInsights(id, "valutazione",
                "Preoccupazione per critica e rifiuto risulta poco frequente. Non esclude episodi importanti o situazioni specifiche in cui il giudizio pesa di più.",
                "Sensibilità alla valutazione compare in alcune situazioni. Osserva persone, segnali e contesti che aumentano o riducono l'aspettativa di essere criticato/a.",
                "Preoccupazione, monitoraggio e persistenza della critica risultano frequenti. L'area non stabilisce se il giudizio sia reale né distingue da sola ansia sociale o conseguenze di rifiuti vissuti.");
        saveAreaInsights(id, "inadeguatezza",
                "Inadeguatezza e non appartenenza percepite risultano poco frequenti. Non misura sicurezza in ogni ambiente né competenze sociali oggettive.",
                "Valutazioni negative di sé compaiono in parte o in alcuni contesti. Considera se cambiano con familiarità, accoglienza, ruolo e persone presenti.",
                "Inadeguatezza, scarso valore relazionale e non appartenenza risultano frequenti. Queste percezioni non certificano capacità o valore personale e possono essere influenzate da esperienze e ambienti reali.");
        saveAreaInsights(id, "evitamento",
                "Rinunce e restrizioni dovute al timore del giudizio risultano poco frequenti. Non significa che tu debba preferire molte attività o contatti sociali.",
                "Alcune opportunità vengono evitate o affrontate con cautela. Osserva se la scelta protegge un limite oppure riduce possibilità che per te sarebbero importanti.",
                "Rinunce, marginalità e limitazione dell'esposizione risultano frequenti. L'area non distingue da sola evitamento, preferenza personale, stanchezza, accessibilità o prudenza motivata.");
        saveAreaInsights(id, "vicinanza",
                "Trattenersi nell'apertura o nella vicinanza risulta poco frequente. Non certifica intimità o sicurezza in tutte le relazioni.",
                "Apertura, affetto o bisogni vengono trattenuti in alcune situazioni. Può essere utile osservare quali segnali di fiducia rendano più possibile esprimersi.",
                "Distanza, autocontrollo e bisogno di segnali di accettazione risultano frequenti. L'area non equivale ad attaccamento evitante e non valuta reciprocità o qualità complessiva delle relazioni.");
    }

    private void seedEmotionalAvailabilityInformationTest() {
        String id = "disponibilita-emotiva";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Quanto mi è difficile essere emotivamente disponibile in una relazione?",
                "Autovalutazione informativa",
                "Esplora accesso al proprio vissuto, condivisione, vulnerabilità e presenza negli scambi emotivi.",
                "6 min · 24 domande",
                "Questo questionario per adulti è originale, informativo e non validato. Pensa agli ultimi tre mesi e sempre alla stessa relazione sentimentale attuale o recente: privacy, bisogno di tempo, confini e distanza in una relazione non sicura non indicano automaticamente una difficoltà. Le risposte non misurano amore, capacità relazionale, qualità del rapporto o comportamento dell'altra persona, non stabiliscono diagnosi o cause e puoi interromperti in qualsiasi momento.",
                version, false,
                "Frequenza complessiva delle difficoltà esplorate",
                "Frequenza delle difficoltà nell'area",
                true, 38).withSeo(
                "Disponibilità emotiva nella relazione: test | Spazio Test",
                "Questionario informativo su accesso alle emozioni, condivisione, vulnerabilità e presenza in una relazione. 24 domande, senza diagnosi.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e sempre alla stessa relazione sentimentale attuale o recente, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "The Brief Accessibility, Responsiveness, and Engagement (BARE) Scale — Sandberg e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/23230982/", 1);
        saveReference(id, "Intimacy as an interpersonal process — Laurenceau, Barrett e Pietromonaco",
                "https://doi.org/10.1037/0022-3514.74.5.1238", 2);
        saveReference(id, "Perceived Responsiveness and Insensitivity Scale — Crasta e colleghi",
                "https://doi.org/10.1037/pas0000986", 3);
        saveReference(id, "Italian version of the Experience in Close Relationship Scale 12 — Brugnera e colleghi",
                "https://doi.org/10.4081/ripppo.2019.392", 4);
        saveReference(id, "Italian multicenter study of the 20-item Toronto Alexithymia Scale — Bressi e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/9032718/", 5);
        saveReference(id, "Italian version of the Difficulties in Emotion Regulation Scale — Giromini e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/22653763/", 6);
        saveReference(id, "Italian Validation of the Capacity to Love Inventory — Margherita e colleghi",
                "https://doi.org/10.3389/fpsyg.2018.01434", 7);
        saveReference(id, "Emotional availability: theory, research, and intervention — Saunders e colleghi",
                "https://doi.org/10.3389/fpsyg.2015.01069", 8);

        saveArea(id, "accesso", "Riconoscimento e chiarezza del proprio vissuto", 1);
        saveArea(id, "condivisione", "Espressione e condivisione emotiva", 2);
        saveArea(id, "vicinanza", "Vulnerabilità e affidamento nella vicinanza", 3);
        saveArea(id, "presenza", "Presenza e responsività nello scambio", 4);

        saveQuestions(id, List.of(
                q("accesso", "Durante uno scambio importante, ho riconosciuto con ritardo l'emozione provata."),
                q("condivisione", "Ho trattenuto un'emozione che avrei voluto condividere."),
                q("vicinanza", "Ho preso distanza quando lo scambio è diventato emotivamente più vicino."),
                q("presenza", "Ho avuto difficoltà a restare presente quando la persona ha condiviso un'emozione intensa."),
                q("accesso", "Ho faticato a distinguere tra emozioni diverse presenti nello stesso momento."),
                q("condivisione", "Ho dato una risposta generica quando mi è stato chiesto di descrivere il mio stato."),
                q("vicinanza", "Ho provato disagio nel mostrare una parte vulnerabile di me."),
                q("presenza", "Ho cercato di chiudere rapidamente una conversazione emotiva."),
                q("accesso", "Ho avuto difficoltà a trovare parole per il mio vissuto."),
                q("condivisione", "Ho rimandato una conversazione emotiva pur volendo affrontarla."),
                q("vicinanza", "Ho evitato di chiedere conforto alla persona scelta."),
                q("presenza", "Sono passato/a alle soluzioni prima di comprendere il messaggio della persona."),
                q("accesso", "Ho avuto bisogno di molto tempo per capire cosa mi avesse toccato emotivamente."),
                q("condivisione", "Ho parlato di aspetti pratici invece di comunicare un vissuto personale."),
                q("vicinanza", "Ho ridotto il contatto dopo aver condiviso qualcosa di personale."),
                q("presenza", "Mi sono distratto/a quando la persona ha parlato dei propri vissuti."),
                q("accesso", "Durante un confronto, ho perso il contatto con il mio vissuto."),
                q("condivisione", "Ho avuto difficoltà a esprimere un bisogno emotivo alla persona scelta."),
                q("vicinanza", "Mi sono irrigidito/a quando la persona ha cercato maggiore vicinanza emotiva."),
                q("presenza", "Dopo una pausa, ho faticato a riprendere una conversazione emotiva."),
                q("accesso", "Il mio stato emotivo mi è apparso confuso nel tentativo di raccontarlo."),
                q("condivisione", "Ho mostrato poco del mio coinvolgimento affettivo rispetto a ciò che ho sentito."),
                q("vicinanza", "Ho avuto difficoltà ad affidarmi alla persona scelta nei momenti di bisogno."),
                q("presenza", "Ho avuto difficoltà a riconoscere l'emozione espressa dalla persona.")));

        String commonLimits = "Il risultato descrive soltanto la tua prospettiva e non accerta cause, intenzioni, amore, capacità relazionale, qualità del rapporto o caratteristiche dell'altra persona; aree e soglie sono editoriali e non validate. "
                + "Privacy, bisogno di tempo, stile comunicativo, cultura, neurodivergenza, stress, salute e sicurezza della relazione possono influire sulle risposte; porre confini o prendere distanza può essere appropriato quando mancano consenso o sicurezza. "
                + "Se queste esperienze causano sofferenza o interferiscono con relazioni e vita quotidiana, puoi parlarne con uno psicologo, psicoterapeuta o medico indipendentemente dal livello; in presenza di minacce, coercizione o violenza, considera prima la sicurezza.";

        saveGlobal(id, "LOW",
                "Le difficoltà di disponibilità emotiva nella relazione sembrano poco presenti nelle tue risposte",
                "Le esperienze esplorate risultano poco frequenti in tutte e quattro le aree negli ultimi tre mesi. Non emerge quindi una difficoltà diffusa nell'accesso al vissuto, nella condivisione, nella vulnerabilità o nella presenza emotiva con la persona scelta.",
                "Questo andamento non esclude un episodio importante, una difficoltà circoscritta o esperienze fuori dal periodo considerato. Il ritmo con cui ci si apre può inoltre cambiare tra relazioni senza essere problematico. " + commonLimits);
        saveGlobal(id, "MIXED",
                "Le difficoltà di disponibilità emotiva nella relazione sembrano presenti in modo variabile",
                "Le risposte mostrano frequenze intermedie o differenze tra le aree, senza che una raggiunga il livello editoriale più alto. La partecipazione agli scambi emotivi può quindi variare per processo, momento o situazione.",
                "Può essere utile osservare quando compare la variabilità e quali condizioni rendono più facile riconoscere, condividere o accogliere un vissuto. Le differenze tra barre non spiegano la causa e non descrivono da sole l'intera relazione. " + commonLimits);
        saveGlobal(id, "FOCUSED",
                "Le difficoltà di disponibilità emotiva nella relazione sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta quindi verso aspetti specifici dello scambio emotivo senza generalizzare alla persona o al rapporto.",
                "Torna agli episodi concreti delle aree emergenti e considera contesto, persistenza, reciprocità e impatto su ciò che per te conta. Una difficoltà focalizzata può meritare attenzione anche quando le altre aree sono contenute. " + commonLimits);
        saveGlobal(id, "BROAD",
                "Le difficoltà di disponibilità emotiva nella relazione sembrano frequenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree. Difficoltà di accesso, condivisione, vicinanza o presenza sembrano quindi attraversare più aspetti degli scambi recenti con la persona scelta.",
                "Un andamento ampio rende utile osservare persistenza, situazioni e interferenza con il modo in cui desideri vivere la relazione. Le quattro aree restano lenti editoriali e non dimostrano una caratteristica stabile o una causa unica. " + commonLimits);

        saveAreaInsights(id, "accesso",
                "Riconoscere e dare parole al proprio vissuto risulta poco difficile. Non significa avere sempre chiarezza emotiva o comprenderla subito in ogni situazione.",
                "Accesso e chiarezza del vissuto risultano difficili in alcune occasioni. Osserva se cambiano con intensità, tempo disponibile, stanchezza e tipo di confronto.",
                "Riconoscere, distinguere o raccontare il proprio vissuto risulta spesso difficile. L'area non equivale ad alessitimia o a un deficit stabile e non ne stabilisce la causa.");
        saveAreaInsights(id, "condivisione",
                "Trattenere o rimandare la condivisione emotiva risulta poco frequente. Non certifica apertura in ogni rapporto né impone di condividere ciò che vuoi mantenere privato.",
                "Condivisione di emozioni o bisogni viene talvolta trattenuta o spostata. Considera se avevi il desiderio, il tempo e condizioni sufficientemente sicure per esprimerti.",
                "Trattenere, rimandare o rendere generica la condivisione risulta frequente. Il dato non chiarisce se prevalgano protezione, abitudine, difficoltà di accesso o caratteristiche dello scambio.");
        saveAreaInsights(id, "vicinanza",
                "Disagio, distanza o difficoltà ad affidarsi nella vicinanza risultano poco frequenti. Non misura la profondità del legame o il bisogno personale di autonomia.",
                "Vulnerabilità e affidamento risultano difficili in alcune situazioni. Osserva quali segnali di fiducia, consenso e reciprocità modificano la possibilità di avvicinarti.",
                "Distanza, disagio nella vulnerabilità o difficoltà ad affidarsi risultano frequenti. L'area non equivale ad attaccamento evitante e non stabilisce se la relazione sia sicura o adatta.");
        saveAreaInsights(id, "presenza",
                "Restare presenti e riconoscere il vissuto dell'altra persona risulta poco difficile. Non significa comprendere sempre correttamente ciò che l'altra persona prova.",
                "Presenza e responsività risultano difficili in alcuni scambi. Considera intensità, richieste esplicite, pause concordate e possibilità di tornare sulla conversazione.",
                "Restare nello scambio, ascoltare o riprenderlo dopo una pausa risulta spesso difficile. L'area riguarda il tuo resoconto e non misura la percezione o il comportamento dell'altra persona.");
    }

    private void seedAlexithymiaInformationTest() {
        String id = "alessitimia";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Alessitimia, vivo senza emozioni?",
                "Autovalutazione informativa",
                "Esplora riconoscimento, descrizione e attenzione al proprio vissuto emotivo.",
                "5 min · 18 domande",
                "Il titolo riprende una domanda comune, ma l'alessitimia non significa vivere senza emozioni. Questo questionario per adulti è originale, informativo e non validato: esplora difficoltà recenti nel riconoscere, distinguere e descrivere il vissuto, senza riprodurre la TAS-20. Le risposte non stabiliscono diagnosi o cause e possono cambiare con stress, salute, lingua, cultura e contesto.",
                version, false,
                "Frequenza complessiva delle difficoltà esplorate",
                "Frequenza delle difficoltà nell'area",
                true, 39).withSeo(
                "Alessitimia, vivo senza emozioni? Test | Spazio Test",
                "Questionario informativo su riconoscimento, descrizione e attenzione alle emozioni. 18 domande originali, senza diagnosi.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e a situazioni diverse, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "Italian multicenter study of the 20-item Toronto Alexithymia Scale — Bressi e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/9032718/", 1);
        saveReference(id, "Italian Toronto Structured Interview for Alexithymia — Caretti e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/21396720/", 2);
        saveReference(id, "The twenty-item Toronto Alexithymia Scale—I — Bagby, Parker e Taylor",
                "https://pubmed.ncbi.nlm.nih.gov/8126686/", 3);
        saveReference(id, "The twenty-item Toronto Alexithymia Scale—II — Bagby, Taylor e Parker",
                "https://pubmed.ncbi.nlm.nih.gov/8126688/", 4);
        saveReference(id, "The Structure of the Toronto Alexithymia Scale — Schroeders, Kubera e Gnambs",
                "https://pubmed.ncbi.nlm.nih.gov/34311556/", 5);
        saveReference(id, "The Relationship Between Alexithymia and Emotional Awareness — Maroti e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/29713295/", 6);
        saveReference(id, "Subjective interoception and alexithymia — Van Bael e colleghi",
                "https://pubmed.ncbi.nlm.nih.gov/39509403/", 7);
        saveReference(id, "Twenty-five years with the 20-item Toronto Alexithymia Scale — Bagby, Parker e Taylor",
                "https://doi.org/10.1016/j.jpsychores.2020.109940", 8);

        saveArea(id, "riconoscimento", "Riconoscimento e distinzione delle emozioni", 1);
        saveArea(id, "descrizione", "Parole e descrizione del vissuto", 2);
        saveArea(id, "orientamento", "Attenzione e riflessione sul mondo interno", 3);

        saveQuestions(id, List.of(
                q("riconoscimento", "Mi sono accorto/a che il mio stato era cambiato senza capire quale emozione fosse presente."),
                q("descrizione", "Ho capito che qualcosa mi aveva toccato, ma non ho trovato le parole per descriverlo."),
                q("orientamento", "Durante una decisione importante, ho considerato i fatti senza soffermarmi sul mio vissuto."),
                q("riconoscimento", "Durante una reazione intensa, ho avuto difficoltà a distinguere un'emozione da una sensazione fisica."),
                q("descrizione", "Ho usato espressioni generiche quando ho parlato del mio stato emotivo."),
                q("orientamento", "Dopo un evento significativo, sono passato/a subito agli aspetti pratici senza osservare il mio stato emotivo."),
                q("riconoscimento", "Ho riconosciuto ciò che avevo provato solo molto tempo dopo l'episodio."),
                q("descrizione", "Ho interrotto un racconto personale perché non sono riuscito/a a spiegare il vissuto emotivo."),
                q("orientamento", "Ho trovato poco utile riflettere sulle emozioni provate durante la giornata."),
                q("riconoscimento", "Emozioni diverse mi sono sembrate un unico stato confuso."),
                q("descrizione", "Ho avuto bisogno di molto tempo per formulare una descrizione del mio vissuto."),
                q("orientamento", "Quando non ho riconosciuto con chiarezza un'emozione, ho spostato l'attenzione su un'attività concreta."),
                q("riconoscimento", "Ho riconosciuto un'esperienza come piacevole o spiacevole senza riuscire a identificare l'emozione."),
                q("descrizione", "Ho descritto soprattutto i fatti nel tentativo di raccontare l'effetto emotivo di un episodio."),
                q("orientamento", "Nel ripensare a un'esperienza, mi sono concentrato/a sulla sequenza degli eventi più che sul mio vissuto."),
                q("riconoscimento", "Quando il mio umore è cambiato, ho faticato a riconoscere il mio stato emotivo."),
                q("descrizione", "Le parole che ho usato non mi sono sembrate precise rispetto al mio vissuto."),
                q("orientamento", "Ho evitato di dedicare tempo a capire il significato personale di un'emozione.")));

        String commonLimits = "Il risultato non diagnostica alessitimia, non misura quante emozioni provi e non stabilisce cause; item, aree e soglie sono originali, editoriali e non validati. "
                + "Riservatezza, comunicazione sintetica, preferenza per attività concrete e bisogno di tempo non equivalgono da soli a una difficoltà. "
                + "Se riconoscere o comunicare il vissuto causa sofferenza, ostacola le relazioni o rende difficile esprimere sintomi e bisogni, puoi parlarne con uno psicologo, psicoterapeuta o medico indipendentemente dal profilo.";

        saveGlobal(id, "LOW",
                "Le esperienze associate all'alessitimia sembrano poco presenti nelle tue risposte",
                "Le difficoltà esplorate risultano poco frequenti in tutte e tre le aree negli ultimi tre mesi. Riconoscimento, descrizione e attenzione al vissuto non mostrano quindi un andamento diffusamente elevato nelle risposte.",
                "Questo profilo non esclude un episodio importante, una difficoltà circoscritta o esperienze fuori dal periodo considerato. Il modo di accedere alle emozioni può cambiare con situazione, lingua, salute e stress. " + commonLimits);
        saveGlobal(id, "MIXED",
                "Le esperienze associate all'alessitimia emergono in modo variabile nelle tue risposte",
                "Le risposte mostrano frequenze intermedie o differenze tra le tre aree, senza che una raggiunga il livello editoriale più alto. L'accesso al vissuto può quindi cambiare per processo, contesto o momento.",
                "Può essere utile osservare se la variabilità riguarda il riconoscere, il trovare parole o il dedicare attenzione all'esperienza interna. Differenze piccole tra le barre non spiegano la causa e non dimostrano una caratteristica stabile. " + commonLimits);
        saveGlobal(id, "FOCUSED",
                "Le esperienze associate all'alessitimia sembrano concentrate in un'area",
                "Una delle tre aree raccoglie difficoltà riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta verso una componente specifica senza classificare la persona.",
                "Torna agli episodi concreti dell'area emergente e considera quando la difficoltà compare, quanto persiste e quale impatto ha. Una componente può essere rilevante anche senza un andamento ampio. " + commonLimits);
        saveGlobal(id, "BROAD",
                "Le esperienze associate all'alessitimia sembrano frequenti in più aree",
                "Le risposte indicano difficoltà frequenti in almeno due delle tre aree. Riconoscimento, descrizione o attenzione al vissuto sembrano quindi coinvolgere più passaggi del processo emotivo recente.",
                "Un andamento ampio rende utile osservare persistenza, contesti e interferenza con comunicazione, relazioni e cura di sé. Non significa che le emozioni siano assenti o meno intense e non indica una causa unica. " + commonLimits);

        saveAreaInsights(id, "riconoscimento",
                "Riconoscere e distinguere il proprio stato emotivo risulta poco difficile. Non significa identificare subito ogni emozione o interpretare con certezza tutti i segnali corporei.",
                "Il riconoscimento emotivo risulta difficile in alcune situazioni. Osserva se cambia con intensità, tempo, stress, salute e familiarità del contesto.",
                "Riconoscere o distinguere emozioni e sensazioni risulta spesso difficile. L'area non dimostra assenza di emozioni, alessitimia o una causa medica o psicologica.");
        saveAreaInsights(id, "descrizione",
                "Trovare parole abbastanza precise per il vissuto risulta poco difficile. Non impone di condividere emozioni che si preferisce mantenere private.",
                "Descrivere il vissuto risulta difficile in alcune occasioni. Considera tempo disponibile, lingua, interlocutore, sicurezza e complessità dell'esperienza.",
                "Mettere in parole o comunicare il vissuto risulta spesso difficile. Il dato non misura sincerità, volontà di aprirsi o capacità comunicativa generale.");
        saveAreaInsights(id, "orientamento",
                "Soffermarsi sul vissuto interno risulta poco difficile. Non certifica introspezione accurata né svaluta un orientamento concreto e pragmatico.",
                "L'attenzione al mondo interno varia tra situazioni. Osserva quando riflettere sulle emozioni è utile e quando il contesto richiede invece azione immediata.",
                "Spostarsi su fatti e attività senza approfondire il vissuto risulta frequente. L'area non dimostra freddezza, scarsa empatia o assenza di immaginazione.");
    }

    private void seedSituationshipInformationTest() {
        String id = "situationship";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Sto vivendo una situationship?",
                "Autovalutazione informativa",
                "Osserva definizione, reciprocità, direzione, accordi e bisogni in una relazione o frequentazione specifica.",
                "5 min · 20 domande",
                "Situationship è un termine colloquiale per rapporti romantici o sessuali con vicinanza ma definizione o impegno poco chiari. Questo questionario per adulti è originale, informativo e non validato: pensa sempre alla stessa relazione o frequentazione. Una relazione senza etichetta può essere desiderata e condivisa; il risultato non classifica oggettivamente il rapporto, non accerta intenzioni o reciprocità e non indica se mantenerlo o terminarlo.",
                version, false,
                "Frequenza complessiva dell'ambiguità esplorata",
                "Frequenza delle esperienze nell'area",
                true, 40).withSeo(
                "Situationship: test informativo in 20 domande | Spazio Test",
                "Questionario informativo su definizione, reciprocità, accordi e bisogni in una relazione non pienamente definita; senza diagnosi.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e sempre alla stessa relazione o frequentazione, o all'intero rapporto se iniziato più recentemente, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "Development and Validation of the Romantic Experience Uncertainty Scale (REUS) — Colombo e colleghi",
                "https://tpmap.org/submission/index.php/tpm/article/download/4150/3129/9063", 1);
        saveReference(id, "Measuring the sources and content of relational uncertainty — Knobloch e Solomon",
                "https://doi.org/10.1080/10510979909388499", 2);
        saveReference(id, "Defining and Describing Situationships — Langlais e colleghi",
                "https://doi.org/10.1007/s12119-024-10210-6", 3);
        saveReference(id, "Are Situationships situational? — Langlais e colleghi",
                "https://doi.org/10.1007/s12119-025-10402-8", 4);
        saveReference(id, "Sliding versus deciding in relationships — Owen, Rhoades e Stanley",
                "https://doi.org/10.1080/15332691.2013.779097", 5);
        saveReference(id, "1522 — Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 6);

        saveArea(id, "definizione", "Definizione condivisa del rapporto", 1);
        saveArea(id, "reciprocita", "Reciprocità del coinvolgimento", 2);
        saveArea(id, "direzione", "Intenzioni e direzione futura", 3);
        saveArea(id, "accordi", "Accordi e confini", 4);
        saveArea(id, "bisogni", "Espressione dei bisogni e impatto", 5);

        saveQuestions(id, List.of(
                q("definizione", "Ho avuto dubbi su come definire il nostro rapporto."),
                q("definizione", "Ho avuto dubbi su come l'altra persona definisse il nostro rapporto."),
                q("definizione", "La definizione del rapporto è cambiata a seconda del contesto."),
                q("definizione", "Una conversazione sul tipo di rapporto si è conclusa senza un accordo condiviso."),
                q("reciprocita", "Ho avuto dubbi su quanto il mio coinvolgimento fosse ricambiato."),
                q("reciprocita", "Mi è stato difficile capire quale importanza avesse il rapporto per l'altra persona."),
                q("reciprocita", "Ho interpretato singoli segnali per capire quanto l'altra persona fosse coinvolta."),
                q("reciprocita", "Il livello di vicinanza tra noi mi è sembrato diverso dal livello di impegno condiviso."),
                q("direzione", "Ho avuto dubbi su ciò che desideravo dal rapporto."),
                q("direzione", "Ho avuto dubbi su ciò che l'altra persona desiderasse dal rapporto."),
                q("direzione", "Mi è stato difficile capire se entrambi volessimo continuare il rapporto."),
                q("direzione", "I progetti futuri sono rimasti vaghi dopo averne parlato."),
                q("accordi", "Gli accordi sull'esclusività sono rimasti impliciti."),
                q("accordi", "Ho avuto dubbi su quali contatti con altre persone fossero compatibili con il rapporto."),
                q("accordi", "Le aspettative sulla frequenza dei contatti sono rimaste poco chiare."),
                q("accordi", "Ho avuto dubbi su quali impegni reciproci potessi aspettarmi."),
                q("bisogni", "Ho trattenuto un bisogno per timore che una richiesta di chiarezza cambiasse il rapporto."),
                q("bisogni", "Ho accettato una modalità di relazione diversa da quella che desideravo."),
                q("bisogni", "L'incertezza sul rapporto ha occupato la mia attenzione durante altre attività."),
                q("bisogni", "Ho rimandato altre scelte affettive in attesa di capire il rapporto.")));

        String commonLimits = "Il risultato descrive una sola prospettiva e non dimostra una situationship, incompatibilità, inganno, manipolazione, abuso, intenzioni o colpe; item, aree e soglie sono originali e non validati. "
                + "Relazioni senza etichetta, casuali o non monogame possono essere desiderate, consensuali e soddisfacenti quando accordi e confini sono condivisi. "
                + "Se l'incertezza causa sofferenza o limita scelte importanti, puoi parlarne con una persona fidata o un professionista; paura, minacce, controllo, coercizione, stalking o violenza meritano attenzione indipendentemente dal profilo, con il 112 nelle emergenze e il 1522 per donne che vivono violenza o stalking.";

        saveGlobal(id, "LOW",
                "Ambiguità e accordi nella relazione risultano poco problematici nelle tue risposte",
                "Dubbi su definizione, reciprocità, direzione, accordi e bisogni risultano poco frequenti in tutte le aree. Nella relazione scelta non emerge quindi una configurazione diffusa delle esperienze esplorate.",
                "Questo andamento non esclude un episodio importante, un bisogno non espresso o un disallineamento circoscritto. La presenza o assenza di un'etichetta non stabilisce da sola la qualità del rapporto. " + commonLimits);
        saveGlobal(id, "MIXED",
                "Ambiguità e accordi nella relazione emergono in modo variabile nelle tue risposte",
                "Le risposte mostrano frequenze intermedie o differenze tra le cinque aree, senza che una raggiunga il livello editoriale più alto. Chiarezza e accordi possono quindi cambiare secondo il tema o il momento.",
                "Osserva quali aspetti sono condivisi e quali restano impliciti, distinguendo i tuoi desideri da ciò che attribuisci all'altra persona. La variabilità non permette di classificare il rapporto né di prevederne l'evoluzione. " + commonLimits);
        saveGlobal(id, "FOCUSED",
                "Ambiguità e accordi nella relazione sembrano concentrati in alcune aree",
                "Da una a tre aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta quindi verso aspetti specifici senza definire l'intero rapporto.",
                "Consulta le aree emergenti per distinguere definizione, reciprocità, futuro, accordi e bisogni. Considera durata, conversazioni avvenute, libertà di scelta e cambiamenti nel tempo senza dedurre intenzioni. " + commonLimits);
        saveGlobal(id, "BROAD",
                "Ambiguità e accordi nella relazione sembrano coinvolgere molte aree",
                "Le risposte indicano esperienze frequenti in almeno quattro delle cinque aree esplorate. Dubbi e accordi impliciti sembrano quindi attraversare più aspetti della relazione nel periodo considerato.",
                "Un andamento ampio rende utile osservare persistenza, interferenza e possibilità concreta di esprimere bisogni e scegliere. Non significa automaticamente che il rapporto sia dannoso o che una forma più tradizionale sarebbe migliore. " + commonLimits);

        saveAreaInsights(id, "definizione",
                "Dubbi sul modo di definire il rapporto risultano poco frequenti. Non implica l'obbligo di usare un'etichetta o una forma relazionale tradizionale.",
                "La definizione del rapporto è risultata incerta in alcune occasioni. Osserva se entrambi potevate descriverlo in modo comprensibile e modificabile.",
                "Dubbi o confronti senza una definizione condivisa risultano frequenti. L'area non classifica il rapporto e non stabilisce quale nome dovrebbe avere.");
        saveAreaInsights(id, "reciprocita",
                "Dubbi sul coinvolgimento reciproco risultano poco frequenti. Non certifica i sentimenti o l'importanza attribuita dall'altra persona.",
                "La reciprocità è risultata incerta in alcune situazioni. Distingui comportamenti osservati, parole ricevute e interpretazioni personali.",
                "Dubbi sulla corrispondenza del coinvolgimento risultano frequenti. L'area raccoglie la tua percezione e non accerta ciò che l'altra persona prova.");
        saveAreaInsights(id, "direzione",
                "Dubbi su intenzioni e futuro risultano poco frequenti. Non garantisce stabilità né richiede progetti a lungo termine.",
                "La direzione del rapporto è risultata incerta in alcuni momenti. Considera se desideri e possibilità sono stati discussi e aggiornati.",
                "Dubbi su desideri, continuazione o progetti risultano frequenti. L'area non prevede l'esito e non impone impegno, convivenza o matrimonio.");
        saveAreaInsights(id, "accordi",
                "Aspettative implicite su esclusività, contatti e impegni risultano poco frequenti. Non stabilisce quali accordi siano corretti per voi.",
                "Alcuni confini o impegni sono rimasti poco chiari. Osserva se potevano essere discussi senza presupporre monogamia o disponibilità continua.",
                "Accordi impliciti o dubbi sui confini risultano frequenti. L'area non accerta violazioni e non definisce una norma universale per la relazione.");
        saveAreaInsights(id, "bisogni",
                "Bisogni trattenuti, scelte sospese o interferenza risultano poco frequenti. Non esclude un bisogno importante non incluso negli item.",
                "Espressione dei bisogni o impatto dell'incertezza emergono in alcune occasioni. Considera libertà di scelta, conseguenze e condizioni di sicurezza.",
                "Bisogni trattenuti, disallineamento o interferenza risultano frequenti. L'area non dimostra una causa unica né indica automaticamente di terminare il rapporto.");
    }

    private void seedRelationalCodependencyInformationTest() {
        String id = "codipendenza-relazionale";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(
                id,
                "Quanto mi riconosco in dinamiche di codipendenza?",
                "Autovalutazione informativa",
                "Osserva focalizzazione sull'altra persona, sacrificio di sé, controllo relazionale e spazio dato al proprio vissuto.",
                "5 min · 20 domande",
                "Codipendenza è un termine discusso e non una diagnosi autonoma. Questo questionario per adulti è originale, informativo e non validato: pensa a una relazione stretta attuale, sentimentale, familiare o di cura. Il risultato non stabilisce che tu sia codipendente, non giudica la cura o l'interdipendenza e non accerta responsabilità, abuso o intenzioni dell'altra persona.",
                version, false,
                "Frequenza complessiva delle dinamiche esplorate",
                "Frequenza delle esperienze nell'area",
                true, 41).withSeo(
                "Codipendenza relazionale: test informativo | Spazio Test",
                "Questionario informativo in 20 domande su focalizzazione sull'altro, sacrificio di sé, controllo e vissuto personale; non diagnostico.")
                .withResponseInstruction("Pensando agli ultimi tre mesi e sempre alla stessa relazione stretta, con quale frequenza ti è capitata questa esperienza?"));

        saveReference(id, "Co-Dependency Revisited: integrative review - Molina e colleghi",
                "https://pmc.ncbi.nlm.nih.gov/articles/PMC13067074/", 1);
        saveReference(id, "The Role of Differentiation of Self and Dyadic Adjustment in Predicting Codependency - Lampis e colleghi",
                "https://doi.org/10.1007/s10591-017-9403-4", 2);
        saveReference(id, "Development and validation of a revised measure of codependency - Marks e colleghi",
                "https://doi.org/10.1111/j.1742-9536.2011.00034.x", 3);
        saveReference(id, "The Lived Experience of Codependency - Bacon e colleghi",
                "https://doi.org/10.1007/s11469-018-9983-8", 4);
        saveReference(id, "1522 - Numero Anti Violenza e Stalking",
                "https://www.1522.eu/cose-1522/", 5);

        saveArea(id, "altro", "Focalizzazione sull'altra persona", 1);
        saveArea(id, "sacrificio", "Sacrificio di bisogni e scelte", 2);
        saveArea(id, "controllo", "Responsabilità e controllo relazionale", 3);
        saveArea(id, "spazio", "Spazio per identità ed emozioni", 4);

        saveQuestions(id, List.of(
                q("altro", "Ho regolato il mio umore in base a come stava l'altra persona."),
                q("altro", "Ho dedicato molta attenzione a prevedere le reazioni dell'altra persona."),
                q("altro", "Ho cercato segnali dell'approvazione dell'altra persona prima di scegliere."),
                q("altro", "Ho perso di vista ciò che desideravo mentre cercavo di capire l'altra persona."),
                q("altro", "Il benessere dell'altra persona ha occupato gran parte dei miei pensieri."),
                q("sacrificio", "Ho rimandato un mio bisogno per occuparmi dell'altra persona."),
                q("sacrificio", "Ho rinunciato a un'attività importante per mantenere l'equilibrio della relazione."),
                q("sacrificio", "Ho accettato più compiti di quanti potessi sostenere."),
                q("sacrificio", "Ho messo da parte il riposo per rispondere alle necessità dell'altra persona."),
                q("sacrificio", "Ho continuato ad aiutare anche quando ne risentiva il mio benessere."),
                q("controllo", "Mi sono sentito/a responsabile di risolvere i problemi dell'altra persona."),
                q("controllo", "Ho cercato di prevenire conseguenze delle scelte dell'altra persona."),
                q("controllo", "Ho controllato come procedevano situazioni che riguardavano l'altra persona."),
                q("controllo", "Ho assunto decisioni che l'altra persona avrebbe potuto prendere autonomamente."),
                q("controllo", "Mi è stato difficile lasciare all'altra persona la responsabilità delle proprie scelte."),
                q("spazio", "Ho trattenuto un'emozione per non alterare l'equilibrio della relazione."),
                q("spazio", "Ho evitato di esprimere un'opinione diversa da quella dell'altra persona."),
                q("spazio", "Ho avuto poco spazio per interessi che sentivo miei."),
                q("spazio", "Mi è stato difficile descrivere chi fossi al di fuori della relazione."),
                q("spazio", "Ho nascosto una mia difficoltà per restare la persona che sostiene l'altro.")));

        String commonLimits = "Il risultato descrive esperienze riferite in una sola relazione e non dimostra codipendenza, dipendenza affettiva, disturbo di personalità, abuso, intenzioni o colpe; item, aree e soglie sono originali e non validati. "
                + "Cura, reciprocità e interdipendenza possono essere sane quando restano scelte, sostenibili e compatibili con autonomia e confini; cultura, salute, disabilità, responsabilità di cura e condizioni materiali possono influire sulle risposte. "
                + "Se la relazione causa sofferenza o limita la vita quotidiana, puoi parlarne con un professionista; paura, minacce, controllo, coercizione, stalking o violenza meritano attenzione indipendentemente dal profilo, con il 112 nelle emergenze e il 1522 per donne che vivono violenza o stalking.";

        saveGlobal(id, "LOW",
                "Le dinamiche relazionali esplorate sembrano poco presenti",
                "Focalizzazione sull'altra persona, sacrificio di sé, responsabilità e riduzione dello spazio personale risultano poco frequenti in tutte le aree. Nella relazione scelta non emerge quindi una configurazione diffusa delle esperienze esplorate.",
                "Questo andamento non esclude un episodio importante, una fatica circoscritta o esperienze fuori dal periodo considerato. Un aiuto intenso può inoltre essere adeguato al contesto senza definire l'intera relazione. " + commonLimits);
        saveGlobal(id, "MIXED",
                "Le dinamiche relazionali esplorate emergono in modo variabile",
                "Le risposte mostrano frequenze intermedie o differenze tra le quattro aree, senza che una raggiunga il livello editoriale più alto. Il modo di prendersi cura, scegliere e mantenere spazio personale può quindi cambiare secondo la situazione.",
                "Può essere utile osservare quando compare questa variabilità e quali condizioni rendono l'aiuto più libero o più oneroso. Le differenze tra barre non spiegano la causa e non descrivono da sole la relazione. " + commonLimits);
        saveGlobal(id, "FOCUSED",
                "Le dinamiche relazionali esplorate sembrano più presenti in una o due aree",
                "Una o due aree raccolgono esperienze riferite con maggiore frequenza, mentre le altre risultano più contenute. Il profilo orienta quindi verso aspetti specifici senza definire la persona o l'intera relazione.",
                "Torna agli episodi concreti delle aree emergenti e considera scelta, reciprocità, sostenibilità e conseguenze. Una difficoltà focalizzata può meritare attenzione anche quando le altre aree sono contenute. " + commonLimits);
        saveGlobal(id, "BROAD",
                "Le dinamiche relazionali esplorate sembrano frequenti in più aree",
                "Le risposte indicano esperienze frequenti in almeno tre delle quattro aree. Focalizzazione sull'altro, sacrificio, responsabilità e spazio personale sembrano quindi coinvolgere più aspetti della relazione nel periodo considerato.",
                "Un andamento ampio rende utile osservare persistenza, interferenza e libertà concreta di scegliere come partecipare alla relazione. Non trasforma il termine codipendenza in una diagnosi e non stabilisce una causa unica. " + commonLimits);

        saveAreaInsights(id, "altro",
                "La focalizzazione sull'altra persona risulta poco frequente. Non significa disinteresse o assenza di cura.",
                "L'attenzione all'altra persona prevale in alcune situazioni. Osserva se resta compatibile con i tuoi segnali, desideri e decisioni.",
                "La focalizzazione sull'altra persona risulta frequente. L'area non accerta dipendenza né stabilisce perché questo accada.");
        saveAreaInsights(id, "sacrificio",
                "Rinunce e trascuratezza dei bisogni risultano poco frequenti. Non misura la quantità di aiuto offerto.",
                "Bisogni o attività personali vengono messi da parte in alcune occasioni. Considera scelta, durata e possibilità di recupero.",
                "Rinunce e costi per il benessere risultano frequenti. L'area non giudica la cura, ma invita a osservarne sostenibilità e reciprocità.");
        saveAreaInsights(id, "controllo",
                "Responsabilità e controllo sulle scelte altrui risultano poco frequenti. Non indica indifferenza verso le conseguenze.",
                "Ti senti responsabile o intervieni in alcune situazioni. Distingui aiuto concordato, necessità reali e compiti che spettano all'altra persona.",
                "Responsabilità o controllo relazionale risultano frequenti. L'area non accerta intenzioni e non rende chi compila responsabile delle condotte altrui.");
        saveAreaInsights(id, "spazio",
                "Riduzione dello spazio personale ed emotivo risulta poco frequente. Non certifica autonomia o chiarezza emotiva.",
                "Opinioni, emozioni o interessi personali trovano meno spazio in alcune occasioni. Osserva contesto, sicurezza e possibilità di espressione.",
                "Lo spazio per identità, opinioni o emozioni risulta spesso ridotto. L'area non stabilisce una diagnosi o la qualità complessiva della relazione.");
    }

    private void seedAceExposureQuestionnaire() {
        String id = "esperienze-avverse-infanzia";
        String version = "1.1";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Esperienze avverse nell'infanzia: quali ambiti ho vissuto?",
                "Questionario informativo per adulti",
                "Esplora esperienze prima dei 18 anni in casa, nella cura ricevuta, tra pari e nella comunità, senza un punteggio ACE.",
                "8 min · 24 domande",
                "Questo questionario originale, informativo e non validato tratta violenza, contatti sessuali e bisogni di cura prima dei 18 anni; non sono state svolte interviste cognitive né una prova pilota dell'interfaccia, quindi alcune domande potrebbero risultare poco chiare. Puoi saltare ogni domanda o fermarti, senza raccontare dettagli. Le risposte non accertano fatti né prevedono la tua salute; per un pericolo attuale chiama il 112, oppure il 1522 per orientamento su violenza o stalking.",
                version, false, "", "", false, 42)
                .withSeo("Esperienze avverse nell'infanzia: questionario informativo | Spazio Test",
                        "24 domande originali su esperienze prima dei 18 anni. Nessun punteggio ACE, diagnosi o previsione individuale; puoi non rispondere.")
                .withResponseInstruction("Pensando a quando avevi meno di 18 anni, ti è capitata l'esperienza descritta? Puoi scegliere «Non ricordo» o «Preferisco non rispondere» e interrompere in ogni momento.")
                .withScoringModel("ACE_EXPOSURE").withAnswerScale("ACE_PRESENCE"));

        saveArea(id, "A", "Esperienze dirette di maltrattamento", 1);
        saveArea(id, "B", "Bisogni e cura", 2);
        saveArea(id, "C", "Sicurezza e continuità in casa", 3);
        saveArea(id, "D", "Pari e comunità", 4);

        saveQuestions(id, List.of(
                aceQuestion("A01", "Un adulto di riferimento ti ha rivolto insulti in più occasioni?"),
                aceQuestion("A02", "Un adulto di riferimento ti ha umiliato davanti ad altre persone in più occasioni?"),
                aceQuestion("A03", "Un adulto ti ha colpito causando dolore fisico?"),
                aceQuestion("A04", "Un adulto ti ha minacciato di colpirti in più occasioni?"),
                aceQuestion("A05", "Qualcuno ti ha coinvolto in un contatto sessuale che non potevi scegliere liberamente?"),
                aceQuestion("A06", "Qualcuno ti ha costretto a compiere un atto sessuale?"),
                aceQuestion("B01", "Hai vissuto un periodo in cui mancava cibo sufficiente per te?"),
                aceQuestion("B02", "Hai vissuto un periodo senza un posto sicuro in cui dormire?"),
                aceQuestion("B03", "Hai avuto bisogno di cure mediche che non hai ricevuto?"),
                aceQuestion("B04", "Sei rimasto senza supervisione adulta in una situazione in cui avevi bisogno di protezione?"),
                aceQuestion("B05", "Hai chiesto aiuto a un adulto di riferimento senza ricevere risposta in più occasioni?"),
                aceQuestion("B06", "Hai cercato conforto da un adulto di riferimento senza riceverlo in più occasioni?"),
                aceQuestion("C01", "Hai assistito a un adulto che colpiva un'altra persona in casa?"),
                aceQuestion("C02", "Hai sentito minacce di violenza fisica tra persone che vivevano con te?"),
                aceQuestion("C03", "Hai perso cure di cui avevi bisogno durante periodi in cui un adulto di riferimento faceva uso di alcol o droghe?"),
                aceQuestion("C04", "Hai perso cure di cui avevi bisogno durante una grave crisi psicologica di un adulto di riferimento?"),
                aceQuestion("C05", "Durante la detenzione di un adulto di riferimento, hai perso il sostegno quotidiano su cui contavi?"),
                aceQuestion("C06", "Dopo la perdita o la separazione da un adulto di riferimento, sei rimasto a lungo senza il sostegno su cui contavi?"),
                aceQuestion("D01", "Altri ragazzi ti hanno preso di mira ripetutamente con insulti?"),
                aceQuestion("D02", "Altri ragazzi ti hanno aggredito fisicamente in più occasioni?"),
                aceQuestion("D03", "Hai assistito a una grave aggressione nel luogo in cui vivevi?"),
                aceQuestion("D04", "Sei stato aggredito da persone fuori casa?"),
                aceQuestion("D05", "Hai assistito a episodi di guerra o violenza collettiva?"),
                aceQuestion("D06", "Hai dovuto lasciare il luogo in cui vivevi a causa di guerra o violenza collettiva?")));

        String safety = "Questo questionario non è una valutazione clinica: non misura durata, intensità, effetti attuali o sicurezza presente e non permette previsioni personali. Le domande non sono state verificate con interviste cognitive né l'interfaccia con una prova pilota; alcune risposte potrebbero avere un significato incerto. Se le domande riattivano disagio, puoi interromperti e parlarne con una persona fidata o un professionista. In caso di pericolo immediato chiama il 112; il 1522 offre orientamento per violenza e stalking.";
        saveGlobal(id, "NONE_REPORTED", "Nessuna delle esperienze avverse esplorate è stata riferita",
                "Le risposte non riferiscono le esperienze incluse nei quattro ambiti esplorati. Questo descrive soltanto ciò che è stato chiesto e ricordato nel questionario.",
                "L'assenza di risposte affermative non esclude altre esperienze difficili o sofferenza attuale. Ricordi, contesti e bisogni possono essere diversi dalle categorie qui proposte. " + safety);
        saveGlobal(id, "ONE_GROUP", "Esperienze avverse riferite in un ambito esplorato",
                "Almeno un'esperienza è stata riferita in uno dei quattro ambiti. Gli altri ambiti sono descritti separatamente e alcune risposte potrebbero restare indeterminate.",
                "Un solo ambito non significa che l'esperienza sia lieve o trascurabile. Puoi considerare che cosa conta per te oggi senza attribuire automaticamente un effetto all'evento. " + safety);
        saveGlobal(id, "MULTIPLE_GROUPS", "Esperienze avverse riferite in più ambiti esplorati",
                "Le risposte riferiscono esperienze in più di uno dei quattro ambiti. La restituzione mantiene gli ambiti in un ordine fisso, senza graduarli per importanza.",
                "L'ampiezza degli ambiti non stabilisce gravità, conseguenze o una causa della tua situazione attuale. Anche tempi, durata, protezioni e contesto possono avere significati diversi per persone diverse. " + safety);
        saveGlobal(id, "UNDETERMINED", "Alcuni ambiti delle esperienze avverse restano indeterminati",
                "Non sono state riferite esperienze negli ambiti esplorati, ma alcune domande non hanno una risposta utilizzabile. Il risultato non tratta «Non ricordo», una domanda saltata o «Preferisco non rispondere» come un «No».",
                "È legittimo lasciare domande senza risposta e non occorre ricostruire forzatamente i ricordi. Gli ambiti indeterminati non possono essere interpretati come presenza o assenza. " + safety);
    }

    private void seedOccupationalBurnoutInformationTest() {
        String id = "burnout-percepito";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Sto vivendo esperienze lavorative associate al burnout?",
                "Auto-osservazione informativa",
                "Esplora esaurimento, distanza dal lavoro ed efficacia percepita negli ultimi tre mesi di lavoro.",
                "4 min · 15 domande",
                "Questionario informativo originale e non validato per adulti che lavorano: rispondi pensando agli ultimi tre mesi; se non hai lavorato o hai iniziato da poco, il risultato è poco interpretabile. Le risposte non accertano burnout, cause, diagnosi o idoneità al lavoro; sonno, salute, ansia e depressione possono contribuire. Se il disagio persiste, parlane con un professionista; in caso di pericolo immediato o pensieri di farti del male, chiama il 112 o vai al Pronto Soccorso.",
                version, false,
                "Frequenza media delle esperienze esplorate",
                "Frequenza delle esperienze nell'area",
                true, 43)
                .withSeo("Burnout lavorativo: questionario informativo | Spazio Test",
                        "15 domande originali su esaurimento, distanza dal lavoro ed efficacia percepita. Risultati descrittivi, non diagnosi di burnout.")
                .withResponseInstruction("Pensando agli ultimi tre mesi del tuo lavoro, con quale frequenza hai vissuto questa esperienza?"));

        saveArea(id, "esaurimento", "Esaurimento legato al lavoro", 1);
        saveArea(id, "distacco", "Distanza mentale dal lavoro", 2);
        saveArea(id, "efficacia", "Efficacia professionale percepita come ridotta", 3);

        saveQuestions(id, List.of(
                q("esaurimento", "Ho iniziato la giornata lavorativa sentendomi già senza energie."),
                q("esaurimento", "Ho faticato a mantenere energia durante le ore di lavoro."),
                q("esaurimento", "Ho terminato la giornata lavorativa sentendomi svuotato."),
                q("esaurimento", "Ho avuto bisogno di molto tempo per recuperare energia dopo il lavoro."),
                q("esaurimento", "Ho avuto poche energie per attività importanti per me dopo il lavoro."),
                q("distacco", "Ho sentito meno interesse per attività lavorative che in passato mi coinvolgevano."),
                q("distacco", "Ho svolto attività lavorative con distacco emotivo."),
                q("distacco", "Ho percepito le attività lavorative come prive di significato per me."),
                q("distacco", "Ho risposto alle richieste lavorative con indifferenza."),
                q("distacco", "Ho pensato al mio lavoro con sfiducia."),
                q("efficacia", "Ho dubitato della mia capacità di svolgere compiti lavorativi abituali."),
                q("efficacia", "Ho avuto difficoltà a riconoscere i risultati del mio lavoro."),
                q("efficacia", "Ho sentito di contribuire poco agli obiettivi del mio lavoro."),
                q("efficacia", "Ho faticato a vedere progressi nel mio lavoro."),
                q("efficacia", "Ho valutato il mio contributo lavorativo come poco utile.")));

        String limits = "Il questionario originale non è validato: le soglie e le barre sono solo editoriali, non misurano gravità, probabilità o diagnosi di burnout. "
                + "Le risposte non stabiliscono la causa delle esperienze, l'idoneità al lavoro o la qualità della tua prestazione; sonno, condizioni di salute, depressione, ansia e contesto di vita possono contribuire. "
                + "Se il disagio persiste o interferisce con la vita quotidiana, considera un confronto con il medico o un professionista della salute mentale; per un pericolo immediato o pensieri di farti del male chiama il 112 o vai al Pronto Soccorso.";
        saveGlobal(id, "LOW", "Le esperienze lavorative associate al burnout risultano poco frequenti",
                "Le risposte sono poco frequenti in tutte e tre le aree esplorate. Nell'ultimo trimestre lavorativo non emerge una distribuzione ampia di esaurimento, distacco o ridotta efficacia percepita.",
                "Un profilo contenuto non esclude problemi circoscritti, giornate molto difficili o aspetti del lavoro non inclusi nelle domande. Osserva se il recupero e le richieste cambiano nel tempo e se ci sono episodi che meritano attenzione indipendentemente dalla media. " + limits);
        saveGlobal(id, "MIXED", "Le esperienze lavorative associate al burnout sono variabili",
                "Le risposte mostrano frequenze intermedie o differenze tra le tre aree, senza un'area nel livello editoriale più alto. L'andamento può cambiare con compiti, periodi, risorse e possibilità di recupero.",
                "Può essere utile osservare quando si presenta la fatica, se il distacco riguarda alcune attività e quanto la percezione di efficacia dipende dai feedback ricevuti. Le tre aree descrivono esperienze diverse e una media non spiega da sola la situazione lavorativa. " + limits);
        saveGlobal(id, "FOCUSED", "Una delle esperienze lavorative associate al burnout emerge maggiormente",
                "Una delle tre aree raccoglie risposte più frequenti, mentre le altre sono più contenute. Il risultato orienta verso esaurimento, distanza mentale o efficacia percepita senza generalizzare all'intero lavoro.",
                "Guarda l'area emergente e considera da quanto dura, quali condizioni la accompagnano e se interferisce con salute, relazioni o attività importanti. Un'area elevata non equivale a burnout e le altre aree basse non rendono irrilevante il disagio. " + limits);
        saveGlobal(id, "BROAD", "Più esperienze lavorative associate al burnout emergono nelle risposte",
                "Le risposte risultano frequenti in almeno due delle tre aree esplorate. Esaurimento, distanza dal lavoro o ridotta efficacia percepita sembrano quindi coesistere in più modi nel periodo considerato.",
                "Osserva ampiezza, persistenza e interferenza concreta, senza trasformare le soglie editoriali in una diagnosi o in una misura di gravità. Anche problemi organizzativi, salute, sonno e difficoltà fuori dal lavoro meritano una valutazione distinta; non devi gestire tutto da solo. " + limits);

        saveAreaInsights(id, "esaurimento",
                "Le esperienze di esaurimento riferite al lavoro sono poco frequenti; non esclude singole giornate impegnative.",
                "La perdita di energia compare in alcune fasi della giornata o del recupero. Nota richieste, pause, sonno e cambiamenti nel tempo.",
                "L'esaurimento riferito al lavoro compare spesso. Non dimostra da solo burnout né chiarisce se altre condizioni contribuiscano.");
        saveAreaInsights(id, "distacco",
                "Distanza e perdita di interesse verso il lavoro sono poco frequenti; non misura motivazione o valore personale.",
                "Distanza o minor interesse compaiono in alcune attività. Osserva se cambiano con compiti, autonomia e contesto.",
                "Distanza e perdita di interesse verso il lavoro compaiono spesso. L'area non attribuisce colpe o intenzioni.");
        saveAreaInsights(id, "efficacia",
                "La percezione di efficacia ridotta è poco frequente; non certifica la qualità oggettiva del lavoro.",
                "Dubbi sui risultati o sul contributo emergono in alcune occasioni. Considera obiettivi, feedback e risorse disponibili.",
                "La percezione di efficacia ridotta compare spesso. Non misura produttività o competenza reale e non equivale a un giudizio professionale.");
    }

    private void seedPerceivedEmpathyInformationTest() {
        String id = "empatia-percepita";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Come vivo l'empatia verso gli altri?",
                "Auto-osservazione informativa",
                "Esplora la frequenza riferita di attenzione alla prospettiva altrui, partecipazione emotiva e risposta relazionale negli ultimi tre mesi.",
                "4 min · 15 domande",
                "Questionario informativo originale e non validato per adulti: pensa alle interazioni realmente avute negli ultimi tre mesi; con poche occasioni il risultato è poco interpretabile. Le risposte non misurano capacità effettiva, qualità del sostegno, moralità o diagnosi e possono variare con cultura, lingua, modalità comunicative, stress e sicurezza del contesto. Per disagio persistente puoi parlare con un professionista; in caso di pericolo immediato chiama il 112.",
                version, false,
                "Frequenza media delle esperienze riferite",
                "Frequenza delle esperienze nell'area",
                true, 44)
                .withSeo("Empatia percepita: questionario informativo | Spazio Test",
                        "15 domande originali su prospettiva, partecipazione emotiva e risposta relazionale. Risultati descrittivi, non una misura di capacità empatica.")
                .withResponseInstruction("Pensando alle interazioni che hai avuto negli ultimi tre mesi, con quale frequenza hai vissuto questa esperienza?"));

        saveArea(id, "prospettiva", "Attenzione alla prospettiva altrui", 1);
        saveArea(id, "risonanza", "Partecipazione emotiva riferita", 2);
        saveArea(id, "risposta", "Risposta relazionale dichiarata", 3);

        saveQuestions(id, List.of(
                q("prospettiva", "Ho considerato il punto di vista di una persona prima di risponderle."),
                q("prospettiva", "Ho chiesto a una persona come stava vivendo una situazione prima di interpretarla."),
                q("prospettiva", "Ho considerato che una stessa situazione potesse avere un significato diverso per un'altra persona."),
                q("prospettiva", "Ho rivisto una mia interpretazione dopo aver ascoltato la persona interessata."),
                q("prospettiva", "Ho chiesto conferma di una mia impressione sulle emozioni di un'altra persona."),
                q("risonanza", "Ho sentito partecipazione quando una persona mi ha raccontato una difficoltà."),
                q("risonanza", "Ho provato gioia per una buona notizia ricevuta da un'altra persona."),
                q("risonanza", "Mi sono commosso/a ascoltando un'esperienza importante per un'altra persona."),
                q("risonanza", "Ho sentito preoccupazione per una persona che attraversava un momento difficile."),
                q("risonanza", "Ho provato sollievo sapendo che una persona cara stava meglio."),
                q("risposta", "Ho lasciato spazio a una persona per raccontare ciò che stava vivendo."),
                q("risposta", "Ho chiesto a una persona quale tipo di ascolto desiderava."),
                q("risposta", "Ho dedicato tempo a una persona che desiderava parlare."),
                q("risposta", "Ho riconosciuto a parole il vissuto che una persona mi aveva comunicato."),
                q("risposta", "Ho rispettato la scelta di una persona di non approfondire un'esperienza personale.")));

        String limits = "Questo questionario originale non è validato: soglie e barre sono editoriali e non certificano capacità empatiche, accuratezza, qualità delle azioni o valore personale. "
                + "Le occasioni di incontro, la cultura, la lingua, le modalità comunicative, lo stress e la sicurezza del contesto possono cambiare le risposte. "
                + "Se le relazioni o le emozioni ti causano disagio persistente, puoi confrontarti con un professionista; in caso di pericolo immediato chiama il 112.";
        saveGlobal(id, "LOW", "Le esperienze di empatia percepita risultano poco frequenti",
                "Le risposte sono poco frequenti nelle tre aree di prospettiva, partecipazione emotiva e risposta relazionale. Questo descrive soltanto le occasioni ricordate nel periodo considerato.",
                "Un profilo contenuto non esclude sensibilità o gesti attenti in situazioni non esplorate. Considera quante opportunità di interazione hai avuto e se alcune persone o contesti rendono più facile esprimerti. " + limits);
        saveGlobal(id, "MIXED", "Le esperienze di empatia percepita variano tra le aree",
                "Le risposte hanno frequenze intermedie o differiscono tra le tre aree, senza un'area nel livello editoriale più alto. Comprendere, partecipare emotivamente e rispondere non coincidono necessariamente.",
                "Puoi osservare in quali relazioni o situazioni emergono queste differenze senza interpretarle come una misura di capacità. Anche preferenze di comunicazione, confini personali e opportunità concrete possono contribuire alla variabilità. " + limits);
        saveGlobal(id, "FOCUSED", "Una delle esperienze di empatia percepita emerge nelle risposte",
                "Una sola area raccoglie risposte più frequenti, mentre le altre sono più contenute. Il profilo orienta a un aspetto specifico senza generalizzare all'empatia della persona.",
                "Guarda quale area emerge e quali occasioni concrete hai ricordato. Una maggiore frequenza di ascolto, partecipazione o attenzione alla prospettiva non prova accuratezza o qualità del rapporto; anche le aree meno frequenti possono dipendere dal contesto. " + limits);
        saveGlobal(id, "BROAD", "Più esperienze di empatia percepita emergono nelle risposte",
                "Le risposte sono frequenti in almeno due delle tre aree esplorate. L'ampiezza descrive più modi riferiti di prestare attenzione agli altri nel periodo considerato.",
                "Nota se queste esperienze restano presenti in contesti diversi e come si intrecciano con i tuoi confini e bisogni. Un profilo ampio non certifica una capacità empatica, una qualità morale o la percezione delle persone coinvolte. " + limits);

        saveAreaInsights(id, "prospettiva",
                "La considerazione riferita dei punti di vista altrui è poco frequente nel periodo; non misura l'accuratezza nel comprenderli.",
                "L'attenzione alla prospettiva altrui compare in alcune interazioni; osserva quando chiedi chiarimenti invece di supporre.",
                "L'attenzione riferita alla prospettiva altrui compare spesso; questo non certifica la correttezza delle interpretazioni.");
        saveAreaInsights(id, "risonanza",
                "La partecipazione emotiva riferita compare poco; non significa assenza di cura o interesse per gli altri.",
                "La partecipazione emotiva compare in alcune situazioni; intensità e forma del vissuto possono variare.",
                "La partecipazione emotiva riferita compare spesso; sentirla non obbliga a intervenire né misura la qualità dell'aiuto.");
        saveAreaInsights(id, "risposta",
                "Ascolto, riconoscimento e rispetto dei limiti sono riferiti poco nel periodo; potrebbero esserci state poche occasioni.",
                "Le risposte relazionali esplorate compaiono in alcune occasioni; non indicano da sole come siano state ricevute.",
                "Le risposte relazionali esplorate compaiono spesso; sono azioni dichiarate, non una valutazione delle loro motivazioni o effetti.");
    }

    private void seedIntroversionExtraversionTest() {
        String id = "introversione-estroversione";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Sono più introverso/a o estroverso/a?",
                "Auto-osservazione informativa",
                "Esplora socialità, espressione e vitalità riferite negli ultimi sei mesi, senza assegnare un'identità o una diagnosi.",
                "4 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti: pensa agli ultimi sei mesi e alle occasioni realmente avute, considerando contesto, salute e possibilità di incontro. Introversione non equivale ad ansia sociale, timidezza o difficoltà relazionale; estroversione non certifica abilità sociali e le soglie sono editoriali. Se il contatto con gli altri ti causa sofferenza persistente, puoi parlarne con un professionista; per un pericolo immediato chiama il 112.",
                version, false,
                "Frequenza media delle esperienze riferite",
                "Frequenza delle esperienze nell'area",
                true, 45)
                .withScoringModel("PREVALENT_PROFILE")
                .withSeo("Introversione ed estroversione: questionario informativo | Spazio Test",
                        "12 domande originali su socialità, espressione e vitalità. Risultati descrittivi senza etichette rigide o diagnosi.")
                .withResponseInstruction("Pensando agli ultimi sei mesi e alle occasioni che hai avuto, con quale frequenza hai vissuto quanto descritto?"));

        saveArea(id, "socialita", "Socialità", 1);
        saveArea(id, "espressione", "Espressione e iniziativa", 2);
        saveArea(id, "vitalita", "Ritmo e vitalità", 3);
        saveQuestions(id, List.of(
                q("socialita", "Ho proposto di trascorrere del tempo con altre persone."),
                q("socialita", "Ho cercato occasioni per conversare con altre persone."),
                q("socialita", "Ho scelto di partecipare a incontri di gruppo quando ne avevo la possibilità."),
                q("socialita", "Ho trovato piacevole conversare con persone incontrate da poco."),
                q("espressione", "Ho avviato una conversazione in un gruppo."),
                q("espressione", "Ho preso parola davanti a più persone."),
                q("espressione", "Ho proposto una mia idea durante una discussione."),
                q("espressione", "Ho coordinato uno scambio quando serviva organizzarlo."),
                q("vitalita", "Ho affrontato le attività quotidiane con slancio."),
                q("vitalita", "Ho scelto attività dal ritmo vivace."),
                q("vitalita", "Ho partecipato attivamente alle attività condivise."),
                q("vitalita", "Ho cercato occasioni per fare qualcosa di dinamico.")));

        String limits = "Il questionario è originale e non validato: le soglie sono editoriali e non definiscono la tua personalità. "
                + "Opportunità sociali, cultura, lingua, lavoro, salute, stress e sicurezza del contesto possono cambiare le risposte. "
                + "Se il contatto con gli altri ti causa sofferenza persistente, puoi parlarne con un professionista; in caso di pericolo immediato chiama il 112.";
        saveGlobal(id, "INTROVERT_LEANING", "Esperienze esplorate più vicine al polo introverso",
                "Le esperienze di socialità, espressione e vitalità risultano poco frequenti negli ultimi sei mesi. Le risposte descrivono questo periodo, non stabiliscono che tu sia una persona introversa.",
                "Puoi osservare se stare con poche persone o scegliere ritmi tranquilli corrisponde a una preferenza libera e soddisfacente. Poche occasioni, stanchezza o un ambiente poco sicuro possono portare a risposte simili. Una frequenza contenuta non esclude momenti di iniziativa e piacere nello scambio. " + limits);
        saveGlobal(id, "INTERMEDIATE", "Esperienze di introversione–estroversione intermedie",
                "Le frequenze sono prevalentemente intermedie oppure differiscono moderatamente fra socialità, espressione e vitalità. Non emerge un unico polo netto nelle esperienze esplorate dal questionario.",
                "Una persona può cercare compagnia in alcuni momenti e preferire ritmi più quieti in altri. Osserva quali occasioni, relazioni e ambienti favoriscono le esperienze che hai indicato. Il risultato non è una categoria stabile né una media normativa della popolazione. " + limits);
        saveGlobal(id, "FACETED", "Esperienze di introversione–estroversione diverse fra aree",
                "Almeno un'area risulta poco frequente e un'altra frequente. Il profilo mette in luce una distribuzione sfaccettata, senza assegnare un polo prevalente all'intera persona.",
                "Guarda le tre schede d'area senza ordinare differenze minime come una classifica. Cercare contatto, prendere parola e scegliere attività vivaci possono variare indipendentemente nel periodo. Il contesto può rendere un aspetto più accessibile di un altro. " + limits);
        saveGlobal(id, "EXTRAVERT_LEANING", "Esperienze esplorate più vicine al polo estroverso",
                "Le esperienze di socialità, espressione e vitalità risultano frequenti negli ultimi sei mesi. Il profilo descrive la diffusione delle risposte, non certifica che tu sia una persona estroversa.",
                "Nota se queste esperienze sono presenti in contesti diversi e se rispecchiano ciò che scegli. Frequente iniziativa sociale non misura la qualità delle relazioni né elimina il bisogno di momenti tranquilli. Le risposte non predicono come ti comporterai in ogni situazione. " + limits);

        saveAreaInsights(id, "socialita",
                "La ricerca di occasioni di incontro e conversazione è stata poco frequente; non indica da sola isolamento o disagio.",
                "La ricerca di occasioni di incontro e conversazione è comparsa a volte; può dipendere dalle opportunità disponibili.",
                "La ricerca di occasioni di incontro e conversazione è stata frequente; non misura qualità o soddisfazione delle relazioni.");
        saveAreaInsights(id, "espressione",
                "Prendere parola o proporre idee è stato poco frequente; non misura competenza, paura o valore delle idee.",
                "L'iniziativa nello scambio è comparsa a volte; gruppo e contesto possono cambiare la partecipazione.",
                "L'iniziativa nello scambio è stata frequente; non certifica efficacia comunicativa o sicurezza in ogni situazione.");
        saveAreaInsights(id, "vitalita",
                "Slancio e scelta di attività vivaci sono stati poco frequenti; salute e possibilità concrete possono influire.",
                "Slancio e scelta di attività vivaci sono comparsi a volte; il ritmo preferito può variare con i contesti.",
                "Slancio e scelta di attività vivaci sono stati frequenti; questo non definisce un bisogno costante di stimoli.");
    }

    private void seedSelfCompassionInformationTest() {
        String id = "autocompassione";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Quanto pratico l'autocompassione?",
                "Auto-osservazione informativa",
                "Esplora risposte compassionevoli riferite dopo errori, delusioni e difficoltà negli ultimi sei mesi.",
                "4 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti: pensa agli errori, alle delusioni e alle difficoltà vissute negli ultimi sei mesi; se ricordi poche occasioni, il risultato è poco interpretabile. Esplora solo alcune risposte compassionevoli, non misura autocritica, valore personale, capacità emotiva o diagnosi; le soglie sono editoriali. Se la sofferenza persiste puoi parlarne con un professionista; in caso di pericolo immediato chiama il 112.",
                version, false,
                "Frequenza media delle risposte riferite",
                "Frequenza delle risposte nell'area",
                true, 46)
                .withSeo("Autocompassione: questionario informativo | Spazio Test",
                        "12 domande originali su gentilezza verso sé, umanità condivisa e attenzione equilibrata nelle difficoltà. Risultati descrittivi, non validati.")
                .withResponseInstruction("Pensando ai momenti difficili che hai vissuto negli ultimi sei mesi, con quale frequenza hai avuto l'esperienza descritta?"));

        saveArea(id, "gentilezza", "Gentilezza verso di sé", 1);
        saveArea(id, "umanita", "Umanità condivisa", 2);
        saveArea(id, "equilibrio", "Attenzione equilibrata al vissuto", 3);
        saveQuestions(id, List.of(
                q("gentilezza", "Ho usato parole rispettose verso me stesso/a dopo un errore."),
                q("gentilezza", "Ho riconosciuto un mio bisogno di conforto in un momento difficile."),
                q("gentilezza", "Mi sono concesso/a una pausa dopo una delusione."),
                q("gentilezza", "Ho cercato un gesto di cura verso me stesso/a quando ero in difficoltà."),
                q("umanita", "Ho ricordato che anche altre persone commettono errori."),
                q("umanita", "Ho riconosciuto che anche altre persone attraversano momenti dolorosi."),
                q("umanita", "Ho considerato umano aver bisogno di sostegno in una difficoltà."),
                q("umanita", "Ho riconosciuto somiglianze tra una mia difficoltà e quelle di altre persone."),
                q("equilibrio", "Ho riconosciuto un'emozione difficile mentre la vivevo."),
                q("equilibrio", "Ho osservato i miei pensieri mentre affrontavo una difficoltà."),
                q("equilibrio", "Ho osservato come cambiava il mio stato emotivo durante una difficoltà."),
                q("equilibrio", "Ho dedicato attenzione a ciò che provavo prima di decidere come agire.")));

        String limits = "Il questionario è originale e non validato: le soglie e le barre sono editoriali, non misurano una capacità, un valore personale o una diagnosi. "
                + "Numero di occasioni, tempo, sicurezza, salute, lingua e cultura possono influire sulle risposte. "
                + "Se vivi sofferenza persistente, puoi confrontarti con un professionista; per un pericolo immediato chiama il 112.";
        saveGlobal(id, "LOW", "Le risposte di autocompassione esplorate sono poco frequenti",
                "Le risposte compassionevoli riferite risultano poco frequenti nelle tre aree di gentilezza, umanità condivisa e attenzione al vissuto. Questo descrive soltanto le occasioni ricordate negli ultimi sei mesi.",
                "Un profilo contenuto non esclude gesti di cura in situazioni non esplorate né indica una difficoltà stabile. Osserva se sono mancate occasioni, tempo o condizioni sicure per fermarti durante un momento difficile. L'autocompassione non richiede di ignorare errori o responsabilità. " + limits);
        saveGlobal(id, "MIXED", "Le risposte di autocompassione variano tra le aree",
                "Le frequenze sono intermedie oppure differiscono tra le tre aree, senza un'area nel livello editoriale più alto. La variabilità descrive modi diversi di reagire ai momenti difficili, non un giudizio sulla persona.",
                "Puoi notare se trattarti con rispetto, ricordare esperienze condivise e osservare il tuo vissuto diventano più accessibili in contesti diversi. Un'area poco frequente non rende prive di significato le altre risposte. Il risultato non è un confronto con la popolazione e non misura l'intera autocompassione. " + limits);
        saveGlobal(id, "FOCUSED", "Un'area di autocompassione emerge nelle risposte",
                "Una delle tre aree raccoglie risposte più frequenti, mentre le altre restano più contenute. Il profilo orienta a quella lente senza generalizzare alla capacità di prendersi cura di sé.",
                "Guarda quale area emerge e quali episodi specifici hai ricordato, senza trasformare le tre barre in una classifica. Gentilezza, umanità condivisa e attenzione al vissuto possono comparire in tempi diversi. Una risposta frequente in un'area non dimostra benessere o assenza di autocritica. " + limits);
        saveGlobal(id, "BROAD", "Più aree di autocompassione emergono nelle risposte",
                "Le risposte compassionevoli sono frequenti in almeno due delle tre aree esplorate. L'ampiezza descrive più modi riferiti di stare con sé nei momenti difficili del periodo considerato.",
                "Osserva se queste modalità compaiono in situazioni diverse e quali condizioni le rendono possibili. Una frequenza alta non garantisce che ogni difficoltà sia facile né che la sofferenza sia assente. Il profilo non certifica abilità emotiva, guarigione o un tratto permanente. " + limits);

        saveAreaInsights(id, "gentilezza",
                "Parole rispettose e gesti di cura verso di sé sono stati poco frequenti; opportunità e risorse disponibili possono incidere.",
                "Parole rispettose e gesti di cura verso di sé sono comparsi in alcune difficoltà; non misurano il valore personale.",
                "Parole rispettose e gesti di cura verso di sé sono stati frequenti; non implicano assenza di responsabilità.");
        saveAreaInsights(id, "umanita",
                "Riconoscere aspetti condivisi della difficoltà è stato poco frequente; non significa mancanza di empatia.",
                "Riconoscere aspetti condivisi della difficoltà è comparso a volte; le storie personali restano differenti.",
                "Riconoscere aspetti condivisi della difficoltà è stato frequente; questo non riduce il peso della tua esperienza.");
        saveAreaInsights(id, "equilibrio",
                "Osservare emozioni e pensieri durante la difficoltà è stato poco frequente; non misura consapevolezza emotiva stabile.",
                "Osservare emozioni e pensieri durante la difficoltà è comparso a volte; il contesto può cambiare lo spazio disponibile.",
                "Osservare emozioni e pensieri durante la difficoltà è stato frequente; non certifica controllo o accuratezza emotiva.");
    }

    private void seedMentalRuminationInformationTest() {
        String id = "ruminazione-mentale";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Quanto torno con il pensiero a episodi difficili?",
                "Auto-osservazione informativa",
                "Esplora la frequenza di pensieri ripetitivi su episodi spiacevoli già avvenuti nell'ultimo mese.",
                "4 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti: pensa a episodi spiacevoli già avvenuti nell'ultimo mese; se non ricordi episodi pertinenti, il risultato è poco interpretabile. Esplora solo alcuni modi di tornare con il pensiero sul passato, non misura depressione, ossessioni, trauma o preoccupazione per il futuro; le soglie sono editoriali. Se il disagio persiste puoi parlarne con un professionista; per un pericolo immediato chiama il 112.",
                version, false,
                "Frequenza media delle risposte riferite",
                "Frequenza delle risposte nell'area",
                true, 47)
                .withSeo("Pensieri ripetitivi su episodi passati | Spazio Test",
                        "12 domande originali sui pensieri ripetitivi dopo episodi difficili. Risultati descrittivi, non validati e senza diagnosi.")
                .withResponseInstruction("Pensando a episodi spiacevoli già avvenuti nell'ultimo mese, con quale frequenza hai avuto l'esperienza descritta?"));

        saveArea(id, "ritorno", "Ritorno agli episodi", 1);
        saveArea(id, "valutazione", "Valutazione ripetuta", 2);
        saveArea(id, "persistenza", "Persistenza e attenzione", 3);
        saveQuestions(id, List.of(
                q("ritorno", "Ho ripercorso più volte nella mente una conversazione spiacevole."),
                q("ritorno", "Ho ripensato ripetutamente a un errore già commesso."),
                q("ritorno", "Ho rivisto nella mente un episodio spiacevole dopo che era finito."),
                q("ritorno", "Ho ripensato più volte a come mi ero sentito/a in un momento difficile."),
                q("valutazione", "Ho cercato a lungo una spiegazione generale del perché un episodio fosse andato male."),
                q("valutazione", "Ho confrontato ciò che è successo con come avrei voluto agire."),
                q("valutazione", "Ho rivolto a me stesso/a giudizi ripetuti dopo un episodio difficile."),
                q("valutazione", "Ho cercato di capire che cosa un errore dicesse di me come persona."),
                q("persistenza", "Un pensiero su un episodio già avvenuto è tornato mentre svolgevo un'altra attività."),
                q("persistenza", "Ho avuto difficoltà a spostare l'attenzione da un episodio già accaduto."),
                q("persistenza", "Ho continuato a pensare a un fatto passato anche dopo aver deciso cosa fare."),
                q("persistenza", "Ho continuato a ripensare a un episodio mentre avevo un'attività da svolgere.")));

        String limits = "Questo questionario è originale e non validato: soglie e barre sono editoriali, non misurano diagnosi, gravità o probabilità. "
                + "Il contesto, il numero di episodi e le occasioni di riflessione possono cambiare le risposte. "
                + "Se i pensieri causano sofferenza persistente, puoi parlarne con un professionista; in caso di pericolo immediato chiama il 112.";
        saveGlobal(id, "LOW", "I pensieri ripetitivi sul passato sono poco frequenti nelle risposte",
                "Le risposte su ritorno agli episodi, valutazione ripetuta e persistenza dell'attenzione risultano poco frequenti nell'ultimo mese. Questo descrive soltanto le situazioni ricordate e le tre aree esplorate.",
                "Un profilo contenuto non esclude un singolo episodio che abbia occupato molto spazio o difficoltà non rappresentate dagli item. Osserva se il periodo ha offerto poche occasioni pertinenti oppure se i pensieri sono rimasti circoscritti. Il risultato non indica che ogni riflessione sia stata facile o utile. " + limits);
        saveGlobal(id, "MIXED", "I pensieri ripetitivi sul passato variano tra le aree",
                "Le risposte sono intermedie oppure variano tra ritorno agli episodi, valutazione e persistenza, senza un'area nel livello editoriale più alto. La distribuzione può cambiare con gli eventi e non definisce un'abitudine stabile.",
                "Puoi osservare in quali episodi il pensiero è tornato, se ha portato a un'azione concreta e quando invece è rimasto aperto. La frequenza intermedia non dimostra né esclude un problema clinico. Riflessione utile e pensiero ripetitivo possono coesistere nello stesso periodo. " + limits);
        saveGlobal(id, "FOCUSED", "Un'area di pensieri ripetitivi sul passato emerge nelle risposte",
                "Una delle tre aree raccoglie risposte più frequenti, mentre le altre restano più contenute. Questo orienta a un aspetto riferito dell'esperienza, senza generalizzarlo a tutto il modo di pensare.",
                "Guarda quale area emerge e se riguarda pochi episodi importanti oppure situazioni diverse. Tornare su un fatto, valutarlo e faticare a distogliere l'attenzione non hanno necessariamente lo stesso significato. Il profilo non stabilisce cause, diagnosi o la presenza di depressione. " + limits);
        saveGlobal(id, "BROAD", "Più aree di pensieri ripetitivi sul passato emergono nelle risposte",
                "Le risposte risultano frequenti in almeno due delle tre aree riferite agli episodi già avvenuti. L'ampiezza descrive il periodo considerato, non la gravità di una condizione o un destino individuale.",
                "Osserva se i pensieri ritornano in contesti diversi, quanto durano e se occupano tempo che vorresti dedicare ad altro. Anche un profilo ampio non distingue da solo ruminazione, stress, ansia, umore o ricordi difficili. La frequenza non dice se un singolo pensiero abbia aiutato a capire qualcosa. " + limits);

        saveAreaInsights(id, "ritorno",
                "Tornare su conversazioni, errori ed episodi è stato poco frequente; un evento isolato può comunque essere significativo.",
                "Il ritorno a episodi passati è comparso a volte; la funzione dei pensieri può variare secondo l'evento.",
                "Il ritorno a episodi passati è stato frequente; non indica da solo un disturbo o l'inutilità della riflessione.");
        saveAreaInsights(id, "valutazione",
                "Valutare ripetutamente significato e alternative è stato poco frequente; questo non misura capacità di apprendere.",
                "La valutazione ripetuta è comparsa a volte; può intrecciarsi con tentativi concreti di capire o decidere.",
                "La valutazione ripetuta è stata frequente; nota se resta astratta oppure conduce a passi praticabili.");
        saveAreaInsights(id, "persistenza",
                "Il ritorno dei pensieri durante altre attività è stato poco frequente; non esclude distrazioni circoscritte.",
                "La persistenza dei pensieri è comparsa a volte; carico e importanza dell'episodio possono influire.",
                "La persistenza dei pensieri è stata frequente; osserva eventuale interferenza senza attribuirle una causa unica.");
    }

    private void seedAppearanceConcernsInformationTest() {
        String id = "dismorfofobia";
        String version = "1.0";
        String title = "Dismorfofobia: test informativo";
        String seoTitle = "Dismorfofobia: test informativo | Spazio Test";
        if (syncPresentationIfSeeded(id, version, title, seoTitle)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                title,
                "Auto-osservazione informativa",
                "Esplora pensieri, verifiche, gestione e interferenza riferiti all'aspetto nell'ultimo mese.",
                "5 min · 16 domande",
                "Questionario originale, informativo e non validato per adulti sulle esperienze legate all'aspetto nell'ultimo mese. Le quattro aree e le soglie sono editoriali: il risultato non identifica né esclude il disturbo da dismorfismo corporeo, un disturbo alimentare o una condizione medica. Se il disagio o l'interferenza sono importanti puoi parlarne con un professionista indipendentemente dal risultato; in caso di pericolo immediato chiama il 112.",
                version, false,
                "Frequenza media delle risposte riferite",
                "Frequenza delle risposte nell'area",
                true, 48)
                .withSeo(seoTitle,
                        "16 domande originali sulle esperienze legate all'aspetto. Risultati descrittivi e guida sulla dismorfofobia, senza diagnosi.")
                .withResponseInstruction("Nell'ultimo mese, con quale frequenza hai vissuto quanto descritto rispetto al tuo aspetto fisico?"));

        saveArea(id, "pensieri", "Pensieri sull'aspetto", 1);
        saveArea(id, "verifiche", "Verifiche e confronti", 2);
        saveArea(id, "gestione", "Copertura ed evitamento", 3);
        saveArea(id, "interferenza", "Interferenza riferita", 4);
        saveQuestions(id, List.of(
                q("pensieri", "Ho ripensato più volte a un aspetto del mio corpo."),
                q("pensieri", "Ho dedicato molto tempo a pensare al mio aspetto."),
                q("pensieri", "Ho faticato a spostare l'attenzione da un pensiero sul mio aspetto."),
                q("pensieri", "Ho pensato al mio aspetto prima di incontrare altre persone."),
                q("verifiche", "Ho controllato il mio aspetto allo specchio più volte."),
                q("verifiche", "Ho riguardato mie foto per verificare il mio aspetto."),
                q("verifiche", "Ho confrontato il mio aspetto con quello di altre persone."),
                q("verifiche", "Ho chiesto ad altre persone un parere sul mio aspetto più volte."),
                q("gestione", "Ho coperto con i vestiti una parte del corpo che mi preoccupava."),
                q("gestione", "Ho cambiato più volte il mio aspetto prima di uscire."),
                q("gestione", "Ho evitato di comparire in una foto quando ero preoccupato/a per il mio aspetto."),
                q("gestione", "Ho evitato di guardarmi allo specchio quando ero preoccupato/a per il mio aspetto."),
                q("interferenza", "Ho tardato a iniziare un'attività mentre pensavo al mio aspetto."),
                q("interferenza", "Ho perso concentrazione durante un'attività mentre pensavo al mio aspetto."),
                q("interferenza", "Ho rinunciato a un incontro mentre ero preoccupato/a per il mio aspetto."),
                q("interferenza", "Ho provato disagio mentre pensavo al mio aspetto.")));

        String limits = "Il questionario è originale e non validato: le soglie sono editoriali, non sono diagnosi, norme o misure di gravità. "
                + "Aspetto, condizioni mediche, stigma, contesto sociale e occasioni vissute possono influire sulle risposte. "
                + "Se il disagio o l'interferenza sono importanti puoi parlarne con un professionista qualunque sia il profilo; per un pericolo immediato chiama il 112.";
        saveGlobal(id, "LOW", "Le preoccupazioni per l'aspetto sono poco frequenti nelle risposte",
                "Nell'ultimo mese le risposte sono poco frequenti nelle quattro aree esplorate. La distribuzione descrive solo le esperienze chieste e le occasioni ricordate.",
                "Un profilo contenuto non esclude un singolo episodio molto difficile né forme di disagio non rappresentate dalle domande. Osserva se hai avuto poche occasioni pertinenti o se alcuni pensieri sono rimasti circoscritti. Anche con risposte basse può essere utile chiedere sostegno quando qualcosa pesa sulla vita quotidiana. " + limits);
        saveGlobal(id, "MIXED", "Le preoccupazioni per l'aspetto variano tra le aree",
                "Le risposte sono intermedie o distribuite in modo diverso tra pensieri, verifiche, gestione e interferenza, senza aree nel livello editoriale più alto. Questa variabilità non definisce una condizione stabile.",
                "Puoi osservare in quali situazioni compare la preoccupazione e quando invece l'aspetto occupa meno attenzione. Una verifica o una scelta di abbigliamento può avere funzioni diverse secondo il contesto. La variabilità non conferma né esclude sofferenza significativa. " + limits);
        saveGlobal(id, "FOCUSED", "Una o due aree di preoccupazioni per l'aspetto emergono nelle risposte",
                "Una o due delle quattro aree raccolgono risposte più frequenti, mentre le altre restano più contenute. Il profilo orienta verso esperienze riferite, senza estenderle all'intera vita della persona.",
                "Guarda quali aree emergono e se riguardano una situazione particolare o contesti diversi. Pensieri frequenti, verifiche ed evitamento non hanno necessariamente lo stesso significato. Questo profilo non identifica un disturbo e non valuta se una caratteristica fisica richieda cure. " + limits);
        saveGlobal(id, "BROAD", "Più aree di preoccupazioni per l'aspetto emergono nelle risposte",
                "Le risposte sono frequenti in almeno tre delle quattro aree esplorate nell'ultimo mese. L'ampiezza descrive le esperienze riferite, non la gravità o la probabilità di un disturbo.",
                "Osserva se i pensieri e le azioni occupano tempo o interferiscono con attività, relazioni e benessere. Condizioni mediche, pressioni sociali e altre difficoltà possono intrecciarsi con queste esperienze. Un quadro ampio merita attenzione, ma non sostituisce una valutazione professionale. " + limits);

        saveAreaInsights(id, "pensieri",
                "I pensieri sull'aspetto sono stati poco frequenti; questo non esclude preoccupazioni circoscritte.",
                "I pensieri sull'aspetto sono comparsi a volte; durata e contesto possono variare.",
                "I pensieri sull'aspetto sono stati frequenti; la frequenza da sola non identifica un disturbo.");
        saveAreaInsights(id, "verifiche",
                "Verifiche e confronti sono stati poco frequenti; non misura la qualità della cura personale.",
                "Verifiche e confronti sono comparsi a volte; osserva quando ti sono stati utili o meno.",
                "Verifiche e confronti sono stati frequenti; nota il tempo occupato senza trasformarli in un'etichetta clinica.");
        saveAreaInsights(id, "gestione",
                "Copertura ed evitamento sono stati poco frequenti; le opportunità di foto e incontri possono variare.",
                "Copertura ed evitamento sono comparsi a volte; contesto e sicurezza personale sono importanti.",
                "Copertura ed evitamento sono stati frequenti; non indicano da soli una causa o una diagnosi.");
        saveAreaInsights(id, "interferenza",
                "L'interferenza riferita è stata poco frequente; un episodio isolato può comunque pesare.",
                "L'interferenza riferita è comparsa a volte; osserva dove il disagio ha inciso di più.",
                "L'interferenza riferita è stata frequente; il supporto è utile anche senza un'etichetta diagnostica.");
    }

    private void seedNeedForControlInformationTest() {
        String id = "bisogno-controllo";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Bisogno di controllo e prevedibilità: test informativo",
                "Auto-osservazione informativa",
                "Esplora anticipo, gestione diretta e adattamento ai cambiamenti negli ultimi tre mesi.",
                "4 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti: le tre aree e le soglie sono editoriali, non misurano diagnosi, gravità o capacità. Pianificare e assumersi responsabilità può essere utile; occasioni di condividere compiti e imprevisti cambiano secondo il contesto. Se una difficoltà causa sofferenza puoi parlarne con un professionista indipendentemente dal risultato; in caso di pericolo immediato chiama il 112.",
                version, false,
                "Frequenza media delle risposte riferite",
                "Frequenza delle risposte nell'area",
                true, 49)
                .withSeo("Bisogno di controllo e prevedibilità: test | Spazio Test",
                        "12 domande originali su prevedibilità, gestione diretta e imprevisti. Risultati descrittivi, non validati e senza diagnosi.")
                .withResponseInstruction("Negli ultimi tre mesi, con quale frequenza ti è capitato quanto descritto nelle normali attività quotidiane?"));

        saveArea(id, "anticipo", "Anticipo e prevedibilità", 1);
        saveArea(id, "gestione", "Gestione diretta", 2);
        saveArea(id, "cambiamenti", "Adattamento ai cambiamenti", 3);
        saveQuestions(id, List.of(
                q("anticipo", "Ho cercato di conoscere i dettagli di un'attività prima di iniziarla."),
                q("anticipo", "Ho preferito definire in anticipo i passaggi di un'attività quotidiana."),
                q("anticipo", "Ho rimandato una scelta finché non avevo più informazioni sul suo esito."),
                q("anticipo", "Ho preparato più piani per una situazione quotidiana ancora incerta."),
                q("gestione", "Ho preferito occuparmi personalmente di un compito che potevo condividere."),
                q("gestione", "Ho ricontrollato un compito dopo averlo affidato a un'altra persona."),
                q("gestione", "Ho seguito da vicino il modo in cui un'altra persona svolgeva un compito condiviso."),
                q("gestione", "Ho preferito decidere personalmente un dettaglio che poteva essere concordato."),
                q("cambiamenti", "Ho faticato a modificare un programma quando è cambiata una condizione."),
                q("cambiamenti", "Ho avuto bisogno di tempo per riprendere un'attività dopo un imprevisto."),
                q("cambiamenti", "Ho continuato a pensare a un esito diverso da quello previsto."),
                q("cambiamenti", "Ho avuto difficoltà a scegliere un'alternativa dopo un cambio di programma.")));

        String limits = "Il questionario è originale e non validato: le soglie sono editoriali, non norme, diagnosi o misure di gravità. "
                + "Responsabilità, opportunità, risorse e sicurezza possono cambiare le risposte. "
                + "Se queste esperienze causano sofferenza o interferenza puoi chiedere supporto a prescindere dal profilo; per un pericolo immediato chiama il 112.";
        saveGlobal(id, "LOW", "Il bisogno di controllo e prevedibilità compare poco nelle risposte",
                "Negli ultimi tre mesi le esperienze esplorate sono state poco frequenti nelle tre aree. Il profilo descrive soltanto le situazioni ricordate, non la tua capacità di organizzarti.",
                "Una frequenza contenuta non esclude difficoltà circoscritte o un imprevisto particolarmente importante. Osserva quali occasioni hai effettivamente avuto per scegliere, condividere compiti e cambiare programmi. Anche una singola situazione difficile può meritare attenzione. " + limits);
        saveGlobal(id, "MIXED", "Il bisogno di controllo e prevedibilità varia tra le aree",
                "Le risposte sono intermedie oppure diverse fra anticipo, gestione diretta e adattamento, senza un'area nel livello editoriale più alto. Questa variabilità descrive il periodo e non un tratto stabile.",
                "Può essere utile notare in quali contesti organizzarsi è una scelta utile e in quali diventa faticoso cambiare rotta. Ruoli, responsabilità e margini di scelta possono spiegare parte delle differenze. Il profilo non permette di attribuire una causa unica. " + limits);
        saveGlobal(id, "FOCUSED", "Un'area del bisogno di controllo e prevedibilità emerge nelle risposte",
                "Una delle tre aree raccoglie risposte più frequenti, mentre le altre sono più contenute. L'esperienza riferita sembra quindi concentrarsi in un aspetto, non distribuirsi in ogni situazione.",
                "Guarda se emerge soprattutto l'anticipo, la gestione diretta o la fatica davanti ai cambiamenti. Una differenza tra aree può dipendere anche dalle occasioni avute negli ultimi mesi. Un'area frequente non equivale a un disturbo né va generalizzata alla persona. " + limits);
        saveGlobal(id, "BROAD", "Più aree del bisogno di controllo e prevedibilità emergono nelle risposte",
                "Almeno due delle tre aree raccolgono risposte frequenti negli ultimi tre mesi. L'ampiezza riguarda le esperienze chieste, non indica gravità o probabilità di una condizione.",
                "Osserva se le esperienze compaiono in contesti diversi, persistono e interferiscono con scelte o relazioni. Pianificare può anche essere funzionale; imprevisti reali e responsabilità elevate possono aumentare alcune risposte. Se il costo quotidiano è significativo, un confronto professionale può aiutare a distinguere necessità pratiche e margini di flessibilità. " + limits);

        saveAreaInsights(id, "anticipo",
                "L'anticipo dei dettagli è comparso poco; non misura la qualità delle tue decisioni.",
                "L'anticipo dei dettagli è comparso a volte; importanza e contesto delle scelte contano.",
                "L'anticipo dei dettagli è stato frequente; può essere utile o faticoso secondo la situazione.");
        saveAreaInsights(id, "gestione",
                "La preferenza per gestire direttamente è comparsa poco; le occasioni di condividere compiti possono essere state limitate.",
                "La gestione diretta è comparsa a volte; responsabilità e accordi influenzano il significato delle risposte.",
                "La gestione diretta è stata frequente; non indica da sola sfiducia o controllo delle altre persone.");
        saveAreaInsights(id, "cambiamenti",
                "La fatica davanti ai cambiamenti è comparsa poco; un episodio isolato può comunque pesare.",
                "La fatica davanti ai cambiamenti è comparsa a volte; le alternative disponibili non sono sempre uguali.",
                "La fatica davanti ai cambiamenti è stata frequente; osserva contesto e impatto senza attribuirle una causa unica.");
    }

    private void seedSocialChameleonInformationTest() {
        String id = "camaleonte-sociale";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Camaleonte sociale: come adatto il mio modo di presentarmi?",
                "Auto-osservazione informativa",
                "Esplora attenzione al contesto, cambiamenti espressivi e posizioni dichiarate negli ultimi tre mesi.",
                "4 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti: le tre aree e le soglie sono editoriali, non misurano autenticità, capacità sociale, diagnosi o gravità. Adattarsi può essere utile, richiesto o protettivo; le risposte non ne spiegano il motivo. Se queste esperienze causano sofferenza puoi parlarne con un professionista indipendentemente dal risultato; in caso di pericolo immediato chiama il 112.",
                version, false,
                "Frequenza media delle risposte riferite",
                "Frequenza delle risposte nell'area",
                true, 50)
                .withSeo("Camaleonte sociale: test sull'adattamento sociale | Spazio Test",
                        "12 domande originali su segnali sociali, espressione e posizioni dichiarate. Risultati descrittivi, non validati e senza diagnosi.")
                .withResponseInstruction("Negli ultimi tre mesi, con quale frequenza ti è capitato quanto descritto quando eri con persone diverse?"));

        saveArea(id, "segnali", "Attenzione ai segnali sociali", 1);
        saveArea(id, "espressione", "Adattamento del modo di esprimersi", 2);
        saveArea(id, "posizioni", "Posizioni espresse agli altri", 3);
        saveQuestions(id, List.of(
                q("segnali", "Ho osservato il modo di parlare delle persone prima di intervenire."),
                q("segnali", "Ho notato il tono usato dagli altri prima di rispondere."),
                q("segnali", "Ho osservato la reazione degli altri dopo un mio intervento."),
                q("segnali", "Ho cercato di capire le consuetudini di un gruppo prima di partecipare."),
                q("espressione", "Ho cambiato il tono della voce secondo le persone presenti."),
                q("espressione", "Ho cambiato le parole che usavo secondo le persone presenti."),
                q("espressione", "Ho modificato i miei gesti secondo le persone presenti."),
                q("espressione", "Ho reso il mio modo di parlare più formale con alcune persone."),
                q("posizioni", "Ho espresso un'opinione diversa secondo le persone presenti."),
                q("posizioni", "Ho dichiarato una preferenza diversa secondo le persone presenti."),
                q("posizioni", "Ho evitato di esprimere un dissenso davanti ad alcune persone."),
                q("posizioni", "Ho espresso accordo con una proposta che in privato non condividevo.")));

        String limits = "Il questionario è originale e non validato: aree e soglie sono editoriali, non norme o misure di autenticità. "
                + "Ruoli, cultura, sicurezza e occasioni di incontro possono cambiare le risposte. "
                + "Se l'adattamento causa sofferenza o limita le tue scelte puoi chiedere supporto qualunque sia il profilo; in caso di pericolo immediato chiama il 112.";
        saveGlobal(id, "LOW", "L'adattamento della presentazione sociale compare poco nelle risposte",
                "Negli ultimi tre mesi i comportamenti esplorati sono stati poco frequenti nelle tre aree. Il profilo descrive solo le situazioni ricordate, non una capacità o un'identità.",
                "Una frequenza contenuta non esclude un episodio difficile o un adattamento concentrato in un contesto. Considera quali occasioni hai avuto per interagire con persone diverse. Una scelta singola può essere importante anche se non frequente. " + limits);
        saveGlobal(id, "MIXED", "L'adattamento della presentazione sociale varia tra le aree",
                "Le risposte sono intermedie oppure diverse tra attenzione ai segnali, espressione e posizioni dichiarate, senza un'area nel livello editoriale più alto. La variabilità riguarda il periodo, non un tratto fisso.",
                "Potresti osservare se cambiare parole è comune mentre esprimere opinioni diverse lo è meno, o viceversa. Il contesto e le opportunità di incontro possono spiegare parte delle differenze. Il profilo non attribuisce un motivo alle tue scelte. " + limits);
        saveGlobal(id, "FOCUSED", "Un'area dell'adattamento della presentazione sociale emerge nelle risposte",
                "Una delle tre aree raccoglie risposte più frequenti, mentre le altre restano contenute. L'adattamento riferito appare concentrato in un aspetto, non in ogni situazione.",
                "Guarda se emerge soprattutto l'attenzione ai segnali, l'espressione o la posizione dichiarata. Una differenza può dipendere dalle occasioni avute e dalle richieste del contesto. Un'area frequente non significa essere poco autentici o avere un disturbo. " + limits);
        saveGlobal(id, "BROAD", "Più aree dell'adattamento della presentazione sociale emergono nelle risposte",
                "Almeno due delle tre aree raccolgono risposte frequenti negli ultimi tre mesi. L'ampiezza descrive comportamenti riferiti e non indica falsità, gravità o diagnosi.",
                "Osserva se l'adattamento compare in contesti diversi, quanto persiste e se è scelto oppure faticoso. Ruoli, norme sociali e sicurezza possono rendere sensato cambiare presentazione. Se il costo quotidiano o l'interferenza sono importanti, un confronto professionale può aiutare a comprenderli senza colpevolizzarti. " + limits);

        saveAreaInsights(id, "segnali",
                "L'attenzione ai segnali sociali è comparsa poco; le occasioni di incontro possono essere state limitate.",
                "L'attenzione ai segnali sociali è comparsa a volte; osservare gli altri può facilitare la conversazione.",
                "L'attenzione ai segnali sociali è stata frequente; non indica da sola vigilanza o difficoltà.");
        saveAreaInsights(id, "espressione",
                "I cambiamenti espressivi sono comparsi poco; non misura flessibilità o capacità sociale.",
                "I cambiamenti espressivi sono comparsi a volte; ruoli e interlocutori possono richiederli.",
                "I cambiamenti espressivi sono stati frequenti; il risultato non ne stabilisce motivo o costo.");
        saveAreaInsights(id, "posizioni",
                "Le differenze nelle posizioni espresse sono comparse poco; un episodio può comunque contare.",
                "Le differenze nelle posizioni espresse sono comparse a volte; sicurezza e contesto contano.",
                "Le differenze nelle posizioni espresse sono state frequenti; non dimostrano compiacenza o falsità.");
    }

    private void seedPerceivedSelfEfficacyInformationTest() {
        String id = "autoefficacia-percepita";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Autoefficacia percepita: quanto mi sento in grado di affrontare le sfide?",
                "Auto-osservazione informativa",
                "Esplora quanto ti senti in grado oggi di avviare compiti, adattare un piano e riprendere dopo un'interruzione.",
                "4 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti: pensa a compiti concreti della vita attuale e a ciò che ti senti in grado di fare ora, non a quanto spesso lo hai fatto. Aree e soglie sono editoriali; il risultato non certifica competenze, successo futuro o valore personale e dipende anche da salute, tempo, accessibilità e aiuto disponibile. Se il disagio persiste puoi parlarne con un professionista; in caso di pericolo immediato chiama il 112.",
                version, false,
                "Convinzioni riferite nelle situazioni esplorate",
                "Convinzioni riferite nell'area",
                true, 50)
                .withSeo("Autoefficacia percepita: questionario informativo | Spazio Test",
                        "12 domande originali sulla fiducia di poter agire davanti a compiti e ostacoli. Risultati descrittivi, non validati e non diagnostici.")
                .withResponseInstruction("Pensando a compiti e sfide concrete della tua vita attuale, quanto è vera per te questa affermazione?")
                .withAnswerScale("AGREEMENT"));

        saveArea(id, "avvio", "Avviare un compito", 1);
        saveArea(id, "adattamento", "Adattare un piano", 2);
        saveArea(id, "continuita", "Riprendere un'azione", 3);
        saveQuestions(id, List.of(
                q("avvio", "Mi sento in grado di individuare un primo passo per un compito impegnativo."),
                q("avvio", "Mi sento in grado di chiarire ciò che un compito richiede prima di iniziarlo."),
                q("avvio", "Mi sento in grado di cercare le informazioni necessarie per un compito nuovo."),
                q("avvio", "Mi sento in grado di mettere in ordine i passi di un'attività complessa."),
                q("adattamento", "Davanti a un ostacolo, mi sento in grado di considerare un modo diverso di procedere."),
                q("adattamento", "Davanti a una strategia inefficace, mi sento in grado di rivedere il piano."),
                q("adattamento", "Davanti a indicazioni poco chiare, mi sento in grado di chiedere chiarimenti."),
                q("adattamento", "Quando serve un aiuto pratico, mi sento in grado di cercarlo."),
                q("continuita", "Dopo un'interruzione, mi sento in grado di riprendere un compito importante."),
                q("continuita", "Se un compito è troppo ampio, mi sento in grado di scegliere una parte affrontabile."),
                q("continuita", "Dopo un errore, mi sento in grado di tornare al compito."),
                q("continuita", "Se il tempo disponibile cambia, mi sento in grado di riorganizzare i prossimi passi.")));

        String limits = "Il questionario è originale e non validato: aree, soglie e barre sono editoriali, non misurano capacità effettiva, valore personale o probabilità di riuscita. "
                + "Contano compito, esperienza, salute, tempo, accessibilità e supporti; non si può dedurre una disposizione permanente. "
                + "Se il disagio persiste puoi confrontarti con un professionista; per un pericolo immediato chiama il 112.";
        saveGlobal(id, "LOW", "Le convinzioni di autoefficacia esplorate sono contenute nelle risposte",
                "Le affermazioni sul sentirti in grado di agire risultano poco vere per te nelle tre aree esplorate. Questo descrive la tua valutazione attuale, non ciò che sai fare realmente.",
                "Un profilo contenuto non esclude fiducia in compiti o contesti non esplorati. Osserva quali richieste hai tenuto presenti e se mancano informazioni, tempo o aiuto concreto. Non trasformare questa fotografia in un giudizio su di te. " + limits);
        saveGlobal(id, "MIXED", "Le convinzioni di autoefficacia esplorate variano tra le aree",
                "Le affermazioni risultano in parte vere oppure variano tra avvio, adattamento e continuità, senza un'area nel livello editoriale più alto. La variabilità può riflettere sfide e condizioni differenti.",
                "Puoi osservare in quali compiti ti senti più pronto/a e quali richiedono un sostegno diverso. Differenze piccole tra aree non costituiscono una classifica. Il risultato non dice se riuscirai o meno in un'attività futura. " + limits);
        saveGlobal(id, "FOCUSED", "Un'area di autoefficacia percepita emerge nelle risposte",
                "Una delle tre aree raccoglie convinzioni di poter agire più marcate, mentre le altre sono più contenute. Il profilo orienta a quella lente, senza generalizzare a tutte le tue attività.",
                "Guarda quale tipo di azione hai immaginato e quali condizioni ne facilitano la fattibilità. Un'area più alta non annulla ostacoli reali o bisogno di aiuto. Le altre risposte restano importanti e non misurano un deficit. " + limits);
        saveGlobal(id, "BROAD", "Più aree di autoefficacia percepita emergono nelle risposte",
                "Le affermazioni sul sentirti in grado di agire sono molto vere per te in almeno due delle tre aree esplorate. Questo descrive un'ampiezza nelle convinzioni attuali, non una capacità certificata.",
                "Osserva se la fiducia cambia con difficoltà, tempo e aiuto disponibile. Anche una convinzione forte può convivere con errori, impedimenti o un bisogno di supporto. Il profilo non prevede il successo e non indica che tu debba affrontare tutto da solo/a. " + limits);

        saveAreaInsights(id, "avvio",
                "Sentirti in grado di iniziare e organizzare un compito risulta poco vero nelle situazioni immaginate; questo non misura abilità reali.",
                "La fiducia nell'avviare un compito è intermedia; chiarezza della richiesta e risorse disponibili possono cambiare la valutazione.",
                "Ti senti spesso in grado di preparare l'avvio di un compito; questo non garantisce un risultato concreto.");
        saveAreaInsights(id, "adattamento",
                "La fiducia nel rivedere un piano o cercare aiuto è contenuta; ostacoli e supporti disponibili contano.",
                "La fiducia nell'adattare un piano varia o è intermedia; osserva quali impedimenti hai immaginato.",
                "Ti senti in grado di cercare alternative davanti a ostacoli; ciò non significa controllare ogni esito.");
        saveAreaInsights(id, "continuita",
                "Sentirti in grado di riprendere dopo interruzioni è poco vero per te; tempo e carico possono incidere.",
                "La fiducia nel riprendere un'azione è intermedia; le condizioni possono variare da un compito all'altro.",
                "Ti senti in grado di tornare a un compito dopo difficoltà; questo non certifica perseveranza futura.");
    }

    private void seedGoalDirectedHopeInformationTest() {
        String id = "speranza-obiettivi";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Speranza orientata agli obiettivi: quali strade vedo per procedere?",
                "Auto-osservazione informativa",
                "Esplora percorsi possibili e slancio riferiti a un obiettivo personale della vita attuale.",
                "4 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti: scegli mentalmente un obiettivo personale significativo della tua vita attuale e mantienilo come riferimento. Se non trovi un obiettivo pertinente, puoi interrompere; percorsi e motivazione dipendono anche da condizioni materiali, salute e supporti. Le soglie sono editoriali e le risposte non misurano valore personale né probabilità di riuscita; se il disagio persiste puoi parlarne con un professionista.",
                version, false,
                "Risposte riferite all'obiettivo scelto",
                "Risposte riferite all'area",
                true, 51)
                .withSeo("Speranza orientata agli obiettivi: questionario informativo | Spazio Test",
                        "12 domande originali su percorsi e slancio verso un obiettivo personale. Risultati descrittivi, non validati e non predittivi.")
                .withResponseInstruction("Pensando a un obiettivo personale significativo della tua vita attuale, quanto è vera per te questa affermazione?")
                .withAnswerScale("AGREEMENT"));

        saveArea(id, "percorsi", "Vedere percorsi", 1);
        saveArea(id, "slancio", "Sentire slancio", 2);
        saveQuestions(id, List.of(
                q("percorsi", "Per questo obiettivo, riesco a immaginare un primo passo concreto."),
                q("percorsi", "Riesco a immaginare una sequenza di passi verso questo obiettivo."),
                q("percorsi", "Se una strada si interrompe, riesco a immaginare un'alternativa."),
                q("percorsi", "Riesco a individuare un'informazione utile per scegliere come procedere."),
                q("percorsi", "Riesco a individuare una risorsa a cui potrei ricorrere per questo obiettivo."),
                q("percorsi", "Riesco a pensare a una versione più piccola di questo obiettivo."),
                q("slancio", "Sento una spinta a compiere un passo verso questo obiettivo."),
                q("slancio", "Sono disposto/a a dedicare tempo a questo obiettivo."),
                q("slancio", "Dopo una pausa, sento di poter tornare a occuparmi di questo obiettivo."),
                q("slancio", "Mi interessa mantenere questo obiettivo tra le mie priorità attuali."),
                q("slancio", "Davanti a una difficoltà, sento la motivazione a cercare un passo possibile."),
                q("slancio", "Sento di voler scegliere un'azione concreta per questo obiettivo.")));

        String limits = "Il questionario è originale e non validato: aree, soglie e barre sono editoriali, non misurano valore personale, salute mentale o probabilità di raggiungere l'obiettivo. "
                + "Vincoli reali, sicurezza, salute e supporti disponibili possono cambiare le risposte; la media non indica quanta speranza possiedi. "
                + "Se il disagio persiste puoi confrontarti con un professionista; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Percorsi e slancio verso l'obiettivo scelto risultano contenuti",
                "Le affermazioni sui percorsi possibili e sullo slancio sono poco vere per te rispetto all'obiettivo scelto. Questa fotografia riguarda le due aree esplorate adesso e non esclude speranza in altri contesti o obiettivi.",
                "Potresti aver pensato a un obiettivo con ostacoli importanti o a una fase in cui le risorse sono limitate. Osserva se un passo diverso, più tempo o un aiuto concreto cambierebbero le possibilità percepite. Una risposta contenuta non dimostra incapacità o mancanza di volontà. " + limits);
        saveGlobal(id, "MIXED", "Percorsi e slancio verso l'obiettivo scelto variano nelle risposte",
                "Almeno una delle due aree è in una fascia editoriale intermedia e nessuna nella più alta. Le risposte possono variare fra il vedere strade e il sentirsi pronti a seguirle.",
                "Guarda quale dei due aspetti ti sembra più incerto per l'obiettivo che hai scelto. Una differenza piccola non stabilisce una classifica personale e può dipendere dalle condizioni del momento. Puoi osservare se informazioni, tempo o supporto modificano quella valutazione. " + limits);
        saveGlobal(id, "FOCUSED", "Un aspetto della speranza verso l'obiettivo scelto emerge",
                "Una delle due aree raccoglie risposte più alte, mentre l'altra resta più contenuta. Il profilo segnala un aspetto emergente dell'obiettivo scelto, senza generalizzare alla tua vita.",
                "Vedere percorsi e sentire slancio non devono procedere insieme in ogni momento. Osserva se l'area più contenuta riguarda ostacoli concreti, energia disponibile o il valore attuale dell'obiettivo. Una risposta alta in un'area non garantisce che l'obiettivo sarà raggiunto. " + limits);
        saveGlobal(id, "BROAD", "Percorsi e slancio verso l'obiettivo scelto emergono insieme",
                "Le affermazioni risultano molto vere per te in entrambe le aree esplorate. Questo descrive un'ampiezza delle possibilità e della motivazione percepite adesso, non un esito futuro.",
                "Puoi notare quali passi e risorse rendono plausibile questa valutazione. Anche quando percorsi e slancio sono presenti, condizioni esterne e cambiamenti possono interrompere o riorientare un piano. Chiedere aiuto o cambiare obiettivo può restare una scelta appropriata. " + limits);

        saveAreaInsights(id, "percorsi",
                "Le strade verso l'obiettivo scelto risultano poco visibili nelle risposte; ostacoli e informazioni disponibili contano.",
                "Vedi alcune possibilità verso l'obiettivo scelto; puoi osservare quali passaggi restano incerti.",
                "Riferisci diverse possibilità di procedere; questo non garantisce che siano tutte praticabili.");
        saveAreaInsights(id, "slancio",
                "Lo slancio verso l'obiettivo scelto risulta contenuto; energie e priorità attuali possono incidere.",
                "Lo slancio verso l'obiettivo scelto è intermedio; può cambiare con tempi e condizioni.",
                "Riferisci slancio verso l'obiettivo scelto; questo non equivale a un obbligo di procedere.");
    }

    private void seedOptimismInformationTest() {
        String id = "ottimismo";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Ottimismo: quali aspettative ho sul futuro?",
                "Auto-osservazione informativa",
                "Esplora separatamente aspettative favorevoli e sfavorevoli sul futuro.",
                "4 min · 10 domande",
                "Questionario originale, informativo e non validato per adulti: le aspettative favorevoli e sfavorevoli possono coesistere e dipendono anche dalle circostanze concrete. Le soglie sono editoriali, senza punteggio complessivo né previsioni di eventi o salute mentale. Se le preoccupazioni persistono o interferiscono con la vita quotidiana, puoi parlarne con un professionista.",
                version, false,
                "Aspettative sul futuro nella vita attuale",
                "Risposte riferite all'area",
                true, 52)
                .withSeo("Ottimismo: questionario sulle aspettative future | Spazio Test",
                        "10 domande originali su aspettative favorevoli e sfavorevoli. Risultati descrittivi, senza diagnosi o previsioni.")
                .withResponseInstruction("Pensando al futuro dalla tua situazione attuale, quanto è vera per te ciascuna affermazione?")
                .withAnswerScale("AGREEMENT"));

        saveArea(id, "favorevoli", "Aspettative favorevoli", 1);
        saveArea(id, "sfavorevoli", "Aspettative sfavorevoli", 2);
        saveQuestions(id, List.of(
                q("favorevoli", "Nel mio futuro vedo la possibilità di eventi favorevoli."),
                q("sfavorevoli", "Nel mio futuro mi aspetto eventi sfavorevoli."),
                q("favorevoli", "Di fronte ai cambiamenti che mi attendono, immagino anche sviluppi favorevoli."),
                q("sfavorevoli", "Di fronte ai cambiamenti che mi attendono, immagino sviluppi sfavorevoli."),
                q("favorevoli", "Quando penso a situazioni future impreviste, considero possibili esiti favorevoli."),
                q("sfavorevoli", "Quando penso a situazioni future impreviste, considero possibili esiti sfavorevoli."),
                q("favorevoli", "Mi aspetto di incontrare occasioni positive nel tempo che verrà."),
                q("sfavorevoli", "Mi aspetto di incontrare ostacoli nel tempo che verrà."),
                q("favorevoli", "Guardando avanti, intravedo sviluppi che potrebbero andare bene per me."),
                q("sfavorevoli", "Guardando avanti, intravedo sviluppi che potrebbero andare male per me.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, non norme, diagnosi o previsioni. "
                + "Salute, sicurezza, opportunità e condizioni materiali possono influenzare le risposte. "
                + "Se la preoccupazione persiste o interferisce con la vita quotidiana puoi parlarne con un professionista; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Aspettative sul futuro poco definite in entrambe le direzioni",
                "Le frasi su sviluppi favorevoli e sfavorevoli risultano poco vere per te adesso. Questo non esclude aspettative più chiare in situazioni particolari della tua vita.",
                "Potresti avere davanti un futuro difficile da immaginare o una fase di cambiamento. Osserva se ci sono ambiti in cui hai attese più definite. Risposte contenute nelle due aree non indicano assenza di interesse per il futuro. " + limits);
        saveGlobal(id, "MIXED", "Aspettative sul futuro variabili nelle due aree",
                "Almeno un tipo di aspettativa è rappresentato in misura intermedia, senza risposte alte nelle due aree. Le risposte possono cambiare a seconda degli eventi che avevi in mente.",
                "Guarda le due aree separatamente e considera il contesto attuale. Piccole differenze fra barre non stabiliscono quale atteggiamento ti definisca. Puoi osservare quali situazioni rendono più o meno plausibili gli esiti immaginati. " + limits);
        saveGlobal(id, "FOCUSED", "Aspettative sul futuro: un tipo emerge nelle risposte",
                "Una sola area raccoglie risposte più alte: verifica nella scheda se riguarda sviluppi favorevoli o sfavorevoli. L'altra area è più contenuta e non va interpretata come il suo contrario automatico.",
                "Aspettative favorevoli e sfavorevoli possono rispondere a circostanze differenti. Osserva quali fatti, ostacoli o opportunità stai considerando. Un orientamento espresso oggi non determina ciò che accadrà né definisce tutta la tua esperienza. " + limits);
        saveGlobal(id, "BROAD", "Aspettative sul futuro: favorevoli e sfavorevoli coesistono",
                "Entrambe le aree raccolgono risposte alte: descrivono la presenza contemporanea di esiti favorevoli e sfavorevoli immaginati. Questo profilo non significa molto ottimismo né una contraddizione personale.",
                "È possibile intravedere opportunità e ostacoli nello stesso periodo. Osserva se riguardano ambiti o tempi diversi e quanto incidono sulle scelte quotidiane. Il risultato non stabilisce quale aspettativa sia più realistica. " + limits);
        saveAreaInsights(id, "favorevoli",
                "Le aspettative favorevoli compaiono poco nelle risposte; questo non dimostra che manchino opportunità.",
                "Alcune aspettative favorevoli sono presenti; possono dipendere dal contesto.",
                "Riferisci diverse aspettative favorevoli; non sono una previsione di successo.");
        saveAreaInsights(id, "sfavorevoli",
                "Le aspettative sfavorevoli compaiono poco nelle risposte; questo non esclude difficoltà concrete.",
                "Alcune aspettative sfavorevoli sono presenti; osserva a quali situazioni si riferiscono.",
                "Riferisci diverse aspettative sfavorevoli; non equivalgono a un disturbo né a una previsione.");
    }

    private void seedGratitudeInformationTest() {
        String id = "gratitudine";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Gratitudine: che cosa riconosco nella mia vita?",
                "Auto-osservazione informativa",
                "Esplora il riconoscimento di contributi altrui e l'apprezzamento di aspetti della vita attuale.",
                "4 min · 10 domande",
                "Questionario originale, informativo e non validato per adulti: negli ultimi tre mesi, quante volte hai riconosciuto contributi altrui o aspetti della tua esperienza che apprezzi? Le soglie sono editoriali; poche occasioni di aiuto o condizioni difficili possono incidere sulle risposte senza indicare ingratitudine. Nessuno è tenuto a provare riconoscenza verso chi lo ha danneggiato; se il disagio persiste, puoi parlarne con un professionista.",
                version, false,
                "Risposte riferite agli ultimi tre mesi",
                "Risposte riferite all'area",
                true, 53)
                .withSeo("Gratitudine: questionario informativo | Spazio Test",
                        "10 domande originali sul riconoscimento di contributi altrui e sull'apprezzamento della propria esperienza. Risultati descrittivi, non validati.")
                .withResponseInstruction("Negli ultimi tre mesi, con quale frequenza hai vissuto quanto descritto?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "contributi", "Contributi altrui riconosciuti", 1);
        saveArea(id, "esperienza", "Aspetti della vita apprezzati", 2);
        saveQuestions(id, List.of(
                q("contributi", "Ho riconosciuto un aiuto concreto ricevuto da qualcuno."),
                q("esperienza", "Ho notato un aspetto della mia giornata che ho considerato prezioso."),
                q("contributi", "Ho notato un gesto di attenzione rivolto a me."),
                q("esperienza", "Ho apprezzato una possibilità concreta presente nella mia vita."),
                q("contributi", "Ho apprezzato il tempo che una persona mi ha dedicato."),
                q("esperienza", "Ho riconosciuto il valore di una risorsa disponibile nella mia vita."),
                q("contributi", "Ho riconosciuto il contributo di qualcuno a un'esperienza positiva per me."),
                q("esperienza", "Ho dato valore a un momento ordinario della mia vita."),
                q("contributi", "Ho provato riconoscenza per un sostegno ricevuto."),
                q("esperienza", "Ripensando alla mia vita attuale, ho individuato qualcosa che apprezzo.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, non misure del valore personale o norme. "
                + "Occasioni reali, salute, perdite e condizioni materiali possono influenzare le risposte; nessuno deve sentirsi grato verso chi lo ha danneggiato. "
                + "Se il disagio persiste o interferisce con la vita quotidiana puoi parlarne con un professionista; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Riconoscimento e apprezzamento compaiono poco nelle risposte sulla gratitudine",
                "Negli ultimi tre mesi le frasi sui contributi altrui e sugli aspetti apprezzati della vita sono risultate poco frequenti. Questo non esclude esperienze circoscritte e non indica ingratitudine o un difetto personale.",
                "Potresti aver avuto poche occasioni di aiuto o attraversato condizioni difficili. Osserva se alcune frasi erano poco applicabili alla tua situazione e se il periodo scelto è stato particolare. La frequenza riferita non stabilisce la capacità di provare gratitudine. " + limits);
        saveGlobal(id, "MIXED", "Riconoscimento e apprezzamento variano nelle risposte sulla gratitudine",
                "Almeno una delle due aree è in una fascia editoriale intermedia e nessuna nella più alta. Le esperienze riferite possono essere state diverse per contributi altrui e aspetti della propria vita.",
                "Guarda le schede delle aree senza trasformare una piccola differenza fra barre in una classifica. Disponibilità di aiuto, contesto e periodi di fatica possono incidere in modo diverso. Puoi osservare quali episodi avevi in mente senza sentirti tenuto a cercarne altri. " + limits);
        saveGlobal(id, "FOCUSED", "Un'area del riconoscimento emerge nelle risposte sulla gratitudine",
                "Una sola area raccoglie risposte più frequenti: consulta la scheda per capire se riguarda persone o aspetti della vita. L'altra area resta più contenuta e non indica un limite generale della persona.",
                "È possibile apprezzare aspetti della vita anche con poco supporto altrui, oppure riconoscere aiuti ricevuti durante un periodo difficile. Osserva se le due aree avevano occasioni comparabili negli ultimi tre mesi. Una sola area alta non certifica un tratto stabile. " + limits);
        saveGlobal(id, "BROAD", "Riconoscimento e apprezzamento emergono insieme nelle risposte sulla gratitudine",
                "Le frasi sui contributi altrui e sugli aspetti apprezzati della vita risultano frequenti in entrambe le aree. Questo descrive le esperienze riferite negli ultimi tre mesi, non un grado di bontà o benessere.",
                "Puoi distinguere quali occasioni erano legate a persone e quali a risorse o momenti della tua vita. Anche risposte frequenti possono coesistere con perdita, rabbia o sofferenza. Il risultato non impone positività né dimostra che ogni relazione sia sicura. " + limits);
        saveAreaInsights(id, "contributi",
                "Hai riferito pochi contributi altrui riconosciuti; potrebbero esserci state poche occasioni di aiuto.",
                "Hai riferito alcune occasioni di riconoscimento di gesti e sostegni altrui.",
                "Hai riferito frequenti occasioni di riconoscimento di contributi altrui; non implica un obbligo di ricambiare.");
        saveAreaInsights(id, "esperienza",
                "Hai riferito pochi aspetti della vita apprezzati nel periodo considerato; il contesto può incidere.",
                "Hai riferito alcune occasioni di apprezzamento di aspetti della tua esperienza.",
                "Hai riferito frequenti occasioni di apprezzamento della tua esperienza; questo non esclude difficoltà.");
    }

    private void seedSavoringInformationTest() {
        String id = "assaporare-momenti-positivi";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Assaporare i momenti positivi: come vivo le esperienze piacevoli?",
                "Auto-osservazione informativa",
                "Esplora anticipazione, attenzione al momento e ricordo di esperienze piacevoli.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti: negli ultimi tre mesi, con quale frequenza ti sei soffermato/a su esperienze piacevoli prima, durante o dopo averle vissute? Considera soltanto occasioni realmente disponibili: poche occasioni, stress o perdite possono influenzare le risposte. Non misura capacità di essere felici né richiede di trovare qualcosa di positivo in situazioni dolorose.",
                version, false,
                "Risposte riferite agli ultimi tre mesi",
                "Risposte riferite all'area",
                true, 54)
                .withSeo("Assaporare i momenti positivi: questionario | Spazio Test",
                        "12 domande originali sul savoring: anticipazione, momento e ricordo. Risultati descrittivi, non validati.")
                .withResponseInstruction("Negli ultimi tre mesi, con quale frequenza hai vissuto quanto descritto?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "anticipazione", "Anticipazione di esperienze piacevoli", 1);
        saveArea(id, "momento", "Attenzione al momento piacevole", 2);
        saveArea(id, "ricordo", "Ricordo di esperienze piacevoli", 3);
        saveQuestions(id, List.of(
                q("anticipazione", "Ho provato piacere pensando a un'esperienza piacevole prevista."),
                q("momento", "Ho notato una sensazione piacevole mentre vivevo un momento positivo."),
                q("ricordo", "Ho richiamato alla mente un episodio piacevole vissuto."),
                q("anticipazione", "Mi sono soffermato/a su un aspetto piacevole di un'attività che aspettavo."),
                q("momento", "Mi sono soffermato/a su ciò che apprezzavo in un momento piacevole."),
                q("ricordo", "Ho ripensato a un dettaglio piacevole di un'esperienza passata."),
                q("anticipazione", "Ho immaginato un momento piacevole che avevo in programma."),
                q("momento", "Ho dedicato attenzione a un dettaglio piacevole di un'esperienza in corso."),
                q("ricordo", "Ho provato piacere ricordando un momento vissuto."),
                q("anticipazione", "Ho sentito piacere nell'attesa di un'occasione desiderata."),
                q("momento", "Ho lasciato spazio alla sensazione piacevole mentre la vivevo."),
                q("ricordo", "Mi sono soffermato/a sul ricordo di un'esperienza piacevole.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, non misure di abilità o benessere. "
                + "Occasioni reali, salute, stress e condizioni materiali possono influenzare le risposte. "
                + "Se il disagio persiste o interferisce con la vita quotidiana puoi parlarne con un professionista; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Esperienze di savoring poco frequenti nelle tre aree",
                "Negli ultimi tre mesi le frasi su anticipazione, momento e ricordo piacevole sono risultate poco frequenti. Questo non esclude episodi circoscritti e non indica incapacità di provare piacere.",
                "Potresti aver avuto poche occasioni piacevoli o attraversato un periodo impegnativo. Osserva se le tre forme erano davvero disponibili nella tua situazione. Una frequenza contenuta non definisce una caratteristica stabile della persona. " + limits);
        saveGlobal(id, "MIXED", "Esperienze di savoring variabili fra le tre aree",
                "Almeno una delle tre aree si colloca in una fascia editoriale intermedia e nessuna nella più alta. Anticipazione, momento e ricordo possono aver avuto occasioni differenti.",
                "Guarda le schede delle aree senza trasformare piccole differenze fra barre in una classifica. Il periodo, le attività disponibili e il contesto possono spiegare parte della variabilità. Puoi osservare quali episodi avevi in mente mentre rispondevi. " + limits);
        saveGlobal(id, "FOCUSED", "Una forma di savoring emerge nelle risposte",
                "Una sola area raccoglie risposte più frequenti: consulta la scheda per vedere se riguarda anticipazione, momento o ricordo. Le altre aree restano più contenute e non indicano un limite generale.",
                "È possibile ricordare con piacere anche quando il futuro appare incerto, oppure apprezzare momenti presenti senza ripensarci spesso. Osserva quali occasioni erano disponibili per ciascuna forma. Un'area più alta non certifica una capacità stabile. " + limits);
        saveGlobal(id, "BROAD", "Più forme di savoring emergono nelle risposte",
                "Almeno due aree raccolgono risposte più frequenti, tra anticipazione, momento e ricordo. Questo descrive esperienze riferite nel periodo, non il livello di felicità della persona.",
                "Puoi distinguere le occasioni future immaginate, quelle vissute e i ricordi richiamati. Anche risposte frequenti possono coesistere con dolore, stress o difficoltà in altri ambiti. Il risultato non impone positività né prevede benessere futuro. " + limits);
        saveAreaInsights(id, "anticipazione",
                "Hai riferito poche occasioni di piacere nell'attesa; considera quali eventi erano realmente prevedibili.",
                "Hai riferito alcune occasioni di piacere legate all'attesa di esperienze concrete.",
                "Hai riferito frequenti occasioni di piacere nell'attesa; non è una previsione sugli eventi futuri.");
        saveAreaInsights(id, "momento",
                "Hai riferito pochi momenti di attenzione a esperienze piacevoli; il contesto può incidere.",
                "Hai riferito alcune occasioni di attenzione a sensazioni o dettagli piacevoli nel momento.",
                "Hai riferito frequenti occasioni di attenzione al momento piacevole; questo non esclude difficoltà.");
        saveAreaInsights(id, "ricordo",
                "Hai riferito poche occasioni di richiamo piacevole; non misura la qualità della memoria.",
                "Hai riferito alcune occasioni di richiamo di esperienze piacevoli vissute.",
                "Hai riferito frequenti occasioni di richiamo piacevole; non implica una valutazione positiva del passato nel suo insieme.");
    }

    private void seedMeaningInLifeInformationTest() {
        String id = "significato-vita";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Significato nella vita: cosa sento e cosa sto cercando?",
                "Auto-osservazione informativa",
                "Esplora separatamente la presenza percepita e la ricerca di significato nella vita attuale.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti: pensando alla tua vita attuale, quanto senti presenti aspetti significativi e quanto esplori ciò che potrebbe contare per te? Le due aree sono distinte e cercare significato non indica di per sé una mancanza. Scelte possibili, cultura, transizioni e condizioni materiali possono influenzare le risposte; non devi trovare un senso nella sofferenza.",
                version, false,
                "Risposte riferite alla vita attuale",
                "Risposte riferite all'area",
                true, 55)
                .withSeo("Significato nella vita: questionario informativo | Spazio Test",
                        "12 frasi originali su presenza e ricerca di significato. Due risultati separati, descrittivi e non validati.")
                .withResponseInstruction("Pensando alla tua vita attuale, quanto è vera per te ciascuna frase?")
                .withAnswerScale("AGREEMENT"));

        saveArea(id, "presenza", "Presenza percepita di significato", 1);
        saveArea(id, "ricerca", "Ricerca di significato", 2);
        saveQuestions(id, List.of(
                q("presenza", "Riesco a riconoscere un filo conduttore in alcune scelte importanti della mia vita."),
                q("ricerca", "Mi interrogo su ciò che conta di più per me nella vita."),
                q("presenza", "Alcune esperienze della mia vita formano per me una storia comprensibile."),
                q("ricerca", "Rifletto su quali esperienze hanno per me un significato personale."),
                q("presenza", "Ho una direzione personale che orienta alcune mie decisioni."),
                q("ricerca", "Considero diverse direzioni possibili per la mia vita."),
                q("presenza", "Alcuni impegni attuali esprimono la direzione che desidero seguire."),
                q("ricerca", "Esploro attività che potrebbero avere per me un significato personale."),
                q("presenza", "Alcuni aspetti della mia vita hanno per me un valore profondo."),
                q("ricerca", "Rivedo le mie priorità quando penso alla direzione della mia vita."),
                q("presenza", "Riconosco valore in almeno una parte di ciò che faccio."),
                q("ricerca", "Mi domando quale direzione vorrei dare a una parte della mia vita.")));

        String limits = "Il questionario è originale e non validato: barre, aree e soglie sono editoriali, non norme o misure del valore personale. "
                + "Non esiste un punteggio unico: presenza e ricerca di significato non si sommano e nessuna delle due determina salute mentale o qualità delle scelte. "
                + "Se il disagio persiste o interferisce con la vita quotidiana puoi parlarne con un professionista; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Presenza e ricerca di significato poco rappresentate nelle risposte",
                "Le frasi sulla presenza percepita e sulla ricerca di significato risultano poco vere per te nella vita attuale. Questo non esclude aspetti circoscritti che hanno significato per te.",
                "Una fase di pausa, poche possibilità di scelta o il modo in cui intendi la parola significato possono incidere sulle risposte. Osserva se alcuni ambiti della vita erano meno rappresentati dalle frasi. Due aree contenute non definiscono la tua persona né impongono di iniziare una ricerca. " + limits);
        saveGlobal(id, "MIXED", "Presenza e ricerca di significato rappresentate in modo variabile",
                "Almeno una delle due aree è in una fascia editoriale intermedia e nessuna nella più alta. La presenza percepita e la ricerca possono avere un peso diverso nella tua vita attuale.",
                "Guarda le due schede separatamente e considera quali ambiti avevi in mente. Una piccola differenza fra barre non è una classifica e può dipendere dal periodo o dalle parole usate. Puoi osservare se le domande sulla direzione sono pertinenti alla tua situazione concreta. " + limits);
        saveGlobal(id, "FOCUSED", "Presenza o ricerca di significato emerge in una sola area",
                "Una delle due aree raccoglie risposte più alte: la scheda indica se riguarda presenza percepita o ricerca. L'altra area più contenuta non ne è il contrario e non segnala da sola una difficoltà.",
                "Si può cercare pur riconoscendo un senso nella propria vita, oppure sentire una direzione senza esplorarne altre in questo momento. Osserva quale area emerge e quali condizioni favoriscono o limitano le tue scelte. Una sola area alta non certifica una caratteristica stabile. " + limits);
        saveGlobal(id, "BROAD", "Presenza e ricerca di significato coesistono nelle risposte",
                "Entrambe le aree raccolgono risposte più alte: riferisci significato percepito e insieme esplorazione di ciò che conta. Questa compresenza non indica un livello superiore di benessere.",
                "Una direzione già sentita può convivere con nuove domande o cambiamenti. Osserva se la ricerca è vissuta come interesse, transizione o fatica, senza attribuirle automaticamente un valore positivo o negativo. Il risultato non prevede esiti futuri e non misura soddisfazione generale. " + limits);
        saveAreaInsights(id, "presenza",
                "Hai riconosciuto poca presenza di significato nelle frasi proposte; questo non esclude aspetti importanti non descritti.",
                "Hai riconosciuto alcuni aspetti di coerenza, direzione o valore nella tua vita attuale.",
                "Hai riconosciuto diversi aspetti di significato nella vita attuale; questo non esclude difficoltà o nuove domande.");
        saveAreaInsights(id, "ricerca",
                "Hai riferito poca esplorazione del significato nella vita attuale; questo non indica una mancanza.",
                "Hai riferito alcune domande o esplorazioni su ciò che conta per te.",
                "Hai riferito frequenti domande o esplorazioni sul significato; non indicano di per sé disagio.");
    }

    private void seedCuriosityExplorationInformationTest() {
        String id = "curiosita-esplorazione";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Curiosità ed esplorazione: come le vivo nella quotidianità?",
                "Auto-osservazione informativa",
                "Esplora la frequenza di ricerca di informazioni e di piccole esperienze nuove negli ultimi tre mesi.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti: negli ultimi tre mesi, quanto spesso hai cercato di capire qualcosa e provato possibilità nuove alla tua portata? Le due aree descrivono azioni riferite, non intelligenza o apertura certificata. Tempo, risorse, salute, sicurezza e occasioni disponibili possono influenzare le risposte.",
                version, false,
                "Risposte riferite agli ultimi tre mesi",
                "Risposte riferite all'area",
                true, 56)
                .withSeo("Curiosità ed esplorazione: questionario informativo | Spazio Test",
                        "12 domande originali sulla ricerca di informazioni e sull'esplorazione quotidiana, con risultati descrittivi non validati.")
                .withResponseInstruction("Negli ultimi tre mesi, quanto spesso hai fatto quanto descritto?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "informazioni", "Ricerca di informazioni", 1);
        saveArea(id, "possibilita", "Esplorazione di possibilità nuove", 2);
        saveQuestions(id, List.of(
                q("informazioni", "Ho cercato informazioni su un argomento che conoscevo poco."),
                q("possibilita", "Ho provato un'attività per me nuova."),
                q("informazioni", "Ho posto una domanda per capire meglio un argomento."),
                q("possibilita", "Ho sperimentato un modo diverso di svolgere un'attività abituale."),
                q("informazioni", "Ho approfondito un tema oltre la prima spiegazione trovata."),
                q("possibilita", "Ho esplorato un'opzione prima di scegliere come agire."),
                q("informazioni", "Ho cercato una spiegazione di qualcosa che non capivo."),
                q("possibilita", "Ho dedicato tempo a qualcosa fuori dalle mie abitudini."),
                q("informazioni", "Ho seguito un nuovo interesse per saperne di più."),
                q("possibilita", "Ho osservato con attenzione un contesto per me nuovo."),
                q("informazioni", "Ho confrontato spiegazioni diverse su un tema che mi interessava."),
                q("possibilita", "Ho tentato una piccola variazione nella mia routine.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, non norme o misure dell'intelligenza. "
                + "Le risposte non dimostrano un tratto stabile e le due aree non sono sottoscale validate; occasioni e vincoli reali contano. "
                + "Se una difficoltà persistente limita la vita quotidiana puoi parlarne con un professionista; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Ricerca ed esplorazione poco frequenti nelle risposte",
                "Negli ultimi tre mesi hai riferito poche azioni di ricerca di informazioni e poche prove di possibilità nuove tra quelle proposte. Questo non esclude interessi circoscritti o curiosità espressa in altri modi.",
                "Un periodo denso di impegni o opportunità limitate può ridurre le azioni disponibili senza indicare disinteresse. Osserva quali domande avresti voluto porre e quali possibilità erano concretamente accessibili. Le frasi non coprono ogni forma di curiosità. " + limits);
        saveGlobal(id, "MIXED", "Ricerca ed esplorazione variabili nelle risposte",
                "Almeno un'area è nella fascia editoriale intermedia e nessuna in quella più alta. Le due aree possono comparire con frequenze diverse negli ultimi tre mesi.",
                "Guarda le schede separatamente e considera le situazioni a cui hai pensato. Differenze piccole tra barre non stabiliscono una classifica personale. Puoi osservare se alcune occasioni di approfondimento o prova erano più accessibili di altre. " + limits);
        saveGlobal(id, "FOCUSED", "Ricerca o esplorazione emerge in una sola area",
                "Una sola area raccoglie risposte più frequenti: la scheda indica se si tratta di informazioni o possibilità nuove. L'altra area più contenuta non significa minore valore o capacità.",
                "Cercare spiegazioni e sperimentare attività non richiedono le stesse occasioni. Osserva in quale ambito hai avuto spazio di scelta e se l'altro era limitato dal contesto. Un'area alta non certifica una caratteristica permanente. " + limits);
        saveGlobal(id, "BROAD", "Ricerca ed esplorazione frequenti nelle risposte",
                "Negli ultimi tre mesi hai riferito spesso sia ricerca di informazioni sia prove di possibilità nuove. Questa compresenza descrive le tue risposte e non un livello superiore di benessere o intelligenza.",
                "Le occasioni possono essere state favorite da tempo, contesto o interessi specifici. Osserva quali esperienze ti sono risultate utili o piacevoli, senza dover continuare allo stesso ritmo. Il profilo non prevede prestazioni o scelte future. " + limits);
        saveAreaInsights(id, "informazioni",
                "Hai riferito poche ricerche o domande tra quelle proposte; non esclude interessi espressi altrove.",
                "Hai riferito alcune occasioni di domanda o approfondimento negli ultimi tre mesi.",
                "Hai riferito frequenti ricerche e approfondimenti; non misura la qualità delle informazioni trovate.");
        saveAreaInsights(id, "possibilita",
                "Hai riferito poche prove di possibilità nuove; vincoli pratici possono aver limitato le occasioni.",
                "Hai riferito alcune prove o variazioni nelle attività quotidiane.",
                "Hai riferito frequenti prove di possibilità nuove; non implica una maggiore disponibilità al rischio.");
    }

    private void seedFlowExperiencesInformationTest() {
        String id = "esperienze-flow";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Flow: come vivo l'immersione nelle attività?",
                "Auto-osservazione informativa",
                "Esplora tre aspetti delle esperienze di coinvolgimento in una specifica attività svolta negli ultimi tre mesi.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti. Pensa a una specifica attività che hai svolto più volte negli ultimi tre mesi e considera sempre quella stessa attività, per esempio un hobby, lo studio o il lavoro. Le risposte descrivono esperienze riferite, non certificano uno stato di flow o una prestazione; se non hai un'attività adatta, il questionario potrebbe non essere pertinente.",
                version, false,
                "Risposte riferite agli ultimi tre mesi e alla stessa attività",
                "Risposte riferite all'area",
                true, 57)
                .withSeo("Flow nelle attività: questionario informativo | Spazio Test",
                        "12 domande originali su assorbimento, fluidità percepita e gratificazione durante una specifica attività; risultati non validati.")
                .withResponseInstruction("Negli ultimi tre mesi, quanto spesso hai vissuto quanto descritto mentre svolgevi quell'attività?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "assorbimento", "Assorbimento nell'attività", 1);
        saveArea(id, "fluidita", "Fluidità percepita dell'azione", 2);
        saveArea(id, "gratificazione", "Gratificazione durante l'attività", 3);
        saveQuestions(id, List.of(
                q("assorbimento", "Ho mantenuto l'attenzione sull'attività per un periodo continuativo."),
                q("fluidita", "I passaggi dell'attività mi sono sembrati scorrere con fluidità."),
                q("gratificazione", "Ho trovato piacevole svolgere l'attività in sé."),
                q("assorbimento", "Mi sono sentito/a immerso/a in ciò che facevo."),
                q("fluidita", "Ho sentito di poter orientare le mie azioni durante l'attività."),
                q("gratificazione", "Ho provato interesse mentre svolgevo l'attività."),
                q("assorbimento", "Il tempo mi è sembrato passare rapidamente mentre ero impegnato/a nell'attività."),
                q("fluidita", "Sono passato/a da un passaggio al successivo con naturalezza."),
                q("gratificazione", "Ho desiderato continuare l'attività per l'esperienza che stavo vivendo."),
                q("assorbimento", "La mia attenzione è rimasta concentrata sul passaggio che stavo svolgendo."),
                q("fluidita", "Ho adattato il mio modo di agire mentre l'attività proseguiva."),
                q("gratificazione", "Mi sono sentito/a gratificato/a durante lo svolgimento dell'attività.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, non norme o misure di prestazione. "
                + "Le risposte non certificano uno stato di flow; attività, interruzioni e possibilità di scelta possono influenzarle. "
                + "Se un disagio persistente interferisce con la vita quotidiana puoi parlarne con un professionista; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Aspetti dell'esperienza di flow poco riferiti nell'attività scelta",
                "Negli ultimi tre mesi hai riferito poche occasioni di assorbimento, fluidità percepita e gratificazione nell'attività scelta. Questo non esclude singoli momenti significativi o esperienze in altre attività.",
                "L'attività può aver avuto interruzioni, richieste elevate o scarso margine di scelta. Osserva se il contesto ha reso difficile concentrarti o provare piacere durante il fare. Un profilo contenuto non indica una difficoltà personale stabile. " + limits);
        saveGlobal(id, "MIXED", "Aspetti dell'esperienza di flow variabili nell'attività scelta",
                "Almeno un'area è nella fascia editoriale intermedia e nessuna in quella più alta. Assorbimento, fluidità e gratificazione possono comparire con frequenze diverse nella stessa attività.",
                "Guarda le tre schede nell'ordine proposto e considera episodi diversi. Piccole differenze tra barre non individuano una causa o una classifica di abilità. Puoi osservare quali condizioni dell'attività hanno accompagnato le esperienze riferite. " + limits);
        saveGlobal(id, "FOCUSED", "Un aspetto dell'esperienza di flow emerge nell'attività scelta",
                "Una sola area raccoglie risposte più frequenti: la scheda indica quale. Gli altri due aspetti più contenuti non annullano quell'esperienza e non indicano da soli un problema.",
                "Ci si può sentire concentrati senza trovare piacevole l'attività, oppure provare interesse senza fluidità. Osserva quale aspetto è emerso e se la situazione cambiava tra gli episodi. Un'area alta non certifica flow né rendimento. " + limits);
        saveGlobal(id, "BROAD", "Più aspetti dell'esperienza di flow emergono nell'attività scelta",
                "Almeno due delle tre aree raccolgono risposte più frequenti nella stessa attività. Questa ampiezza descrive le esperienze riferite, senza stabilire che lo stato di flow fosse completo o costante.",
                "L'assorbimento può convivere con variazioni nella fluidità o nella gratificazione. Osserva anche l'area meno rappresentata e il tempo di recupero dopo l'attività. Il profilo non misura la qualità della prestazione né predice benessere futuro. " + limits);
        saveAreaInsights(id, "assorbimento",
                "Hai riferito poche occasioni di attenzione assorbita nell'attività scelta; le interruzioni possono incidere.",
                "Hai riferito alcune occasioni di attenzione assorbita durante l'attività.",
                "Hai riferito frequenti occasioni di attenzione assorbita; la concentrazione da sola non certifica flow.");
        saveAreaInsights(id, "fluidita",
                "Hai riferito poca fluidità percepita durante l'attività; non misura le tue abilità.",
                "Hai riferito alcuni momenti in cui l'azione è sembrata scorrere con fluidità.",
                "Hai riferito frequenti momenti di fluidità percepita; non dimostra controllo oggettivo o prestazione.");
        saveAreaInsights(id, "gratificazione",
                "Hai riferito poca gratificazione durante l'attività; non equivale a un giudizio sulla sua utilità.",
                "Hai riferito alcune occasioni di interesse o piacere nello svolgere l'attività.",
                "Hai riferito frequente gratificazione durante l'attività; non misura la soddisfazione di vita generale.");
    }

    private void seedEverydayAwarenessInformationTest() {
        String id = "presenza-mentale";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Presenza mentale: come noto ciò che vivo ogni giorno?",
                "Auto-osservazione informativa",
                "Esplora l'attenzione riferita alle azioni e l'osservazione di sensazioni, pensieri ed emozioni negli ultimi tre mesi.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti. Pensa alle attività e ai momenti ordinari degli ultimi tre mesi: considera ciò che ti è capitato, senza valutare come avresti dovuto comportarti. Le risposte descrivono esperienze riferite e non misurano una capacità, la qualità della meditazione o la mindfulness nel suo insieme.",
                version, false,
                "Esperienze riferite negli ultimi tre mesi",
                "Esperienze riferite nell'area",
                true, 58)
                .withSeo("Presenza mentale quotidiana: test informativo | Spazio Test",
                        "12 domande originali sull'attenzione alle azioni e sull'osservazione di esperienze corporee e mentali; risultati descrittivi non validati.")
                .withResponseInstruction("Negli ultimi tre mesi, quanto spesso ti è capitato quanto descritto?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "azioni", "Attenzione alle azioni", 1);
        saveArea(id, "corpo", "Osservazione corporea", 2);
        saveArea(id, "mente", "Osservazione di pensieri ed emozioni", 3);
        saveQuestions(id, List.of(
                q("azioni", "Ho prestato attenzione a ciò che stavo facendo."),
                q("corpo", "Ho notato sensazioni del corpo durante un'attività quotidiana."),
                q("mente", "Ho notato un pensiero mentre svolgevo un'attività."),
                q("azioni", "Ho notato i passaggi dell'attività che stavo svolgendo."),
                q("corpo", "Ho percepito il ritmo del respiro in un momento di pausa."),
                q("mente", "Ho riconosciuto un'emozione mentre la provavo."),
                q("azioni", "Ho riconosciuto quando la mia attenzione cambiava oggetto."),
                q("corpo", "Ho notato la posizione del corpo durante un'attività."),
                q("mente", "Ho prestato attenzione al tono dei miei pensieri in un momento della giornata."),
                q("azioni", "Ho riportato l'attenzione all'attività in corso."),
                q("corpo", "Ho colto un cambiamento nelle sensazioni corporee durante la giornata."),
                q("mente", "Ho notato un cambiamento nel mio stato emotivo durante la giornata.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, non misure di abilità o norme. "
                + "Le risposte non certificano mindfulness, accuratezza emotiva o salute mentale; salute, interruzioni e contesto possono influenzarle. "
                + "Se un disagio persistente interferisce con la vita quotidiana puoi parlarne con un professionista; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Occasioni di presenza mentale poco riferite nelle attività quotidiane",
                "Negli ultimi tre mesi hai riferito poche occasioni di attenzione alle azioni e osservazione di esperienze corporee e mentali. Questo non esclude momenti circoscritti di presenza o esperienze non rappresentate dalle domande.",
                "Il carico quotidiano, le interruzioni o le condizioni di salute possono incidere sulle opportunità di osservare ciò che accade. Considera le situazioni in cui ti è stato più facile avere attenzione per il momento in corso. Un profilo contenuto non indica un deficit stabile. " + limits);
        saveGlobal(id, "MIXED", "Occasioni di presenza mentale variabili tra le aree quotidiane",
                "Almeno un'area è nella fascia editoriale intermedia e nessuna in quella più alta. La frequenza riferita dell'attenzione alle azioni può differire da quella dell'osservazione corporea o mentale.",
                "Guarda le tre aree nell'ordine proposto, senza leggere piccole differenze come una classifica. Le situazioni e le occasioni di pausa possono cambiare da un giorno all'altro. Osserva quali momenti concreti riconosci nelle risposte. " + limits);
        saveGlobal(id, "FOCUSED", "Un aspetto della presenza mentale emerge nelle attività quotidiane",
                "Una sola area raccoglie risposte più frequenti; le altre due sono più contenute. Questo descrive un aspetto riferito e non generalizza la presenza mentale a tutta la giornata.",
                "Potresti notare più facilmente le azioni che le sensazioni, oppure riconoscere vissuti interni in alcune situazioni. Considera l'area emersa e le condizioni in cui queste occasioni si presentano. Una frequenza alta in un'area non certifica una capacità. " + limits);
        saveGlobal(id, "BROAD", "Più aspetti della presenza mentale emergono nelle attività quotidiane",
                "Almeno due delle tre aree raccolgono risposte più frequenti negli ultimi tre mesi. L'ampiezza riguarda occasioni riferite in diversi ambiti dell'esperienza, non una presenza costante.",
                "Osserva anche l'area meno rappresentata e i momenti in cui l'attenzione cambia. Le risposte possono variare con il contesto e non indicano un livello superiore di persona o di meditazione. Questo profilo non predice benessere futuro. " + limits);
        saveAreaInsights(id, "azioni",
                "Hai riferito poche occasioni di attenzione alle azioni; interruzioni e richieste possono incidere.",
                "Hai riferito alcune occasioni di attenzione all'attività in corso.",
                "Hai riferito frequenti occasioni di attenzione alle azioni; non misura la qualità della prestazione.");
        saveAreaInsights(id, "corpo",
                "Hai riferito poche occasioni di osservazione corporea; condizioni fisiche e opportunità di pausa possono incidere.",
                "Hai riferito alcune occasioni in cui hai notato sensazioni corporee.",
                "Hai riferito frequenti occasioni di osservazione corporea; non indica accuratezza o salute fisica.");
        saveAreaInsights(id, "mente",
                "Hai riferito poche occasioni in cui hai notato pensieri o emozioni; non indica assenza di vissuti.",
                "Hai riferito alcune occasioni in cui hai notato pensieri o emozioni.",
                "Hai riferito frequenti occasioni di osservazione mentale; non misura comprensione o regolazione emotiva.");
    }

    private void seedPsychologicalFlexibilityInformationTest() {
        String id = "flessibilita-psicologica";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Flessibilità psicologica: come rispondo ai vissuti difficili?",
                "Auto-osservazione informativa",
                "Esplora episodi riferiti di apertura ai vissuti, prospettiva sui pensieri e azioni verso obiettivi importanti negli ultimi tre mesi.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti. Pensa agli ultimi tre mesi e a occasioni concrete in cui hai vissuto pensieri, emozioni o sensazioni difficili. Se non ricordi occasioni adatte, il questionario potrebbe non essere pertinente: non usare il risultato per decidere se restare in una situazione non sicura.",
                version, false,
                "Episodi riferiti negli ultimi tre mesi",
                "Episodi riferiti nell'area",
                true, 59)
                .withSeo("Flessibilità psicologica: test informativo | Spazio Test",
                        "12 domande originali su esperienze interne, prospettiva sui pensieri e azioni importanti; risultati descrittivi non validati.")
                .withResponseInstruction("Negli ultimi tre mesi, quanto spesso ti è capitato quanto descritto?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "apertura", "Spazio all'esperienza interna", 1);
        saveArea(id, "prospettiva", "Prospettiva sui pensieri", 2);
        saveArea(id, "azione", "Azione verso ciò che conta", 3);
        saveQuestions(id, List.of(
                q("apertura", "Ho dato spazio a un'emozione spiacevole per qualche momento."),
                q("prospettiva", "Ho riconosciuto un pensiero difficile come una possibile interpretazione."),
                q("azione", "Ho iniziato un'attività importante per me mentre provavo disagio."),
                q("apertura", "Ho lasciato che una sensazione sgradevole fosse presente per un momento."),
                q("prospettiva", "Ho osservato un pensiero difficile prima di decidere come agire."),
                q("azione", "Ho continuato un'attività importante per me mentre avevo pensieri difficili."),
                q("apertura", "Ho permesso a un pensiero difficile di restare presente per qualche momento."),
                q("prospettiva", "Ho considerato un altro modo di guardare un pensiero difficile."),
                q("azione", "Ho ripreso un obiettivo importante dopo un momento emotivamente difficile."),
                q("apertura", "Ho dedicato un momento a sentire un'emozione difficile."),
                q("prospettiva", "Ho preso distanza per un momento da un pensiero insistente."),
                q("azione", "Ho chiesto aiuto per portare avanti un obiettivo importante mentre provavo disagio.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, non norme o misure di abilità. "
                + "Poche occasioni di disagio rendono le risposte difficili da interpretare; fare spazio ai vissuti non significa tollerare abuso, pericolo o condizioni dannose. "
                + "Se un disagio persistente interferisce con la vita quotidiana puoi parlarne con un professionista; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Episodi di flessibilità psicologica poco riferiti nelle tre aree",
                "Negli ultimi tre mesi hai riferito poche occasioni nei tre aspetti esplorati. Questo non esclude risposte utili in situazioni specifiche né indica una difficoltà personale stabile.",
                "Le occasioni reali di vivere disagio e gli spazi di scelta possono variare. Considera se le domande erano applicabili e quali vincoli erano presenti. Anche interrompere un'attività o cercare protezione può essere appropriato. " + limits);
        saveGlobal(id, "MIXED", "Episodi di flessibilità psicologica variabili tra le aree",
                "Almeno un'area è nella fascia editoriale intermedia e nessuna in quella più alta. Apertura ai vissuti, prospettiva sui pensieri e azione verso obiettivi importanti possono avere frequenze diverse.",
                "Guarda le tre aree nell'ordine proposto, senza trattare piccole differenze come una classifica. Le occasioni, il supporto e la sicurezza cambiano fra contesti. Osserva in quali episodi hai potuto scegliere come agire. " + limits);
        saveGlobal(id, "FOCUSED", "Un aspetto della flessibilità psicologica emerge nelle risposte",
                "Una sola area raccoglie episodi più frequenti, mentre le altre due risultano più contenute. Il profilo orienta a quell'aspetto e non generalizza a tutte le situazioni.",
                "Può risultare più frequente stare con un'emozione che agire verso un obiettivo, oppure il contrario. Considera l'area emersa insieme alle opportunità reali e ai limiti del contesto. Una frequenza alta non certifica una capacità. " + limits);
        saveGlobal(id, "BROAD", "Più aspetti della flessibilità psicologica emergono nelle risposte",
                "Almeno due delle tre aree raccolgono episodi più frequenti negli ultimi tre mesi. L'ampiezza riguarda i vissuti e le azioni riferiti, senza indicare flessibilità costante o superiore.",
                "Osserva anche l'area meno rappresentata e le situazioni in cui le scelte erano limitate. La presenza di più aspetti non prova che una decisione sia stata sicura o utile. Il profilo non predice salute o benessere futuro. " + limits);
        saveAreaInsights(id, "apertura",
                "Hai riferito poche occasioni di spazio ai vissuti interni; considera quante occasioni adatte c'erano.",
                "Hai riferito alcune occasioni in cui hai dato spazio a un vissuto difficile.",
                "Hai riferito frequenti occasioni di spazio ai vissuti; questo non richiede di restare in situazioni dannose.");
        saveAreaInsights(id, "prospettiva",
                "Hai riferito poche occasioni di prospettiva sui pensieri; non indica che i tuoi pensieri siano errati.",
                "Hai riferito alcune occasioni in cui hai osservato un pensiero da una certa distanza.",
                "Hai riferito frequenti occasioni di prospettiva sui pensieri; non dimostra che le minacce percepite siano infondate.");
        saveAreaInsights(id, "azione",
                "Hai riferito poche azioni verso obiettivi importanti durante il disagio; vincoli e sicurezza contano.",
                "Hai riferito alcune azioni verso obiettivi importanti in presenza di vissuti difficili.",
                "Hai riferito frequenti azioni verso obiettivi importanti; la frequenza non valuta la qualità delle decisioni.");
    }

    private void seedPerceivedSocialSupportInformationTest() {
        String id = "supporto-sociale-percepito";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Supporto sociale percepito: su quale aiuto sento di poter contare?",
                "Auto-osservazione informativa",
                "Esplora la disponibilità percepita di ascolto, confronto e aiuto pratico nella rete attuale, senza contare i contatti.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti. Pensa alle persone della tua rete attuale, senza limitarti a famiglia o partner, e rispondi in base all'aiuto che credi accessibile in questo periodo. Le risposte non garantiscono che l'aiuto sarà disponibile in una situazione concreta.",
                version, false,
                "Disponibilità percepita in questo periodo",
                "Disponibilità percepita nell'area",
                true, 60)
                .withSeo("Supporto sociale percepito: test informativo | Spazio Test",
                        "12 domande originali su ascolto, confronto e aiuto pratico percepiti; risultati descrittivi non validati.")
                .withResponseInstruction("In questo periodo, quanto è vera per te questa frase?")
                .withAnswerScale("AGREEMENT"));

        saveArea(id, "ascolto", "Ascolto e vicinanza", 1);
        saveArea(id, "orientamento", "Orientamento e confronto", 2);
        saveArea(id, "pratico", "Aiuto pratico", 3);
        saveQuestions(id, List.of(
                q("ascolto", "Penso di avere qualcuno disposto ad ascoltarmi quando sono preoccupato/a."),
                q("orientamento", "Penso di avere qualcuno con cui chiarire un dubbio importante."),
                q("pratico", "Penso di poter chiedere a qualcuno aiuto per una commissione necessaria."),
                q("ascolto", "Sento di poter parlare di un problema personale con qualcuno."),
                q("orientamento", "Sento di poter chiedere un parere su una decisione personale."),
                q("pratico", "Sento di poter chiedere aiuto per raggiungere un luogo importante."),
                q("ascolto", "Penso di avere qualcuno con cui condividere come mi sento."),
                q("orientamento", "Penso di avere qualcuno con cui valutare alternative davanti a un problema."),
                q("pratico", "Penso di poter chiedere aiuto per gestire un imprevisto pratico."),
                q("ascolto", "Sento di poter cercare conforto presso qualcuno."),
                q("orientamento", "Sento di poter chiedere a qualcuno informazioni utili per una scelta."),
                q("pratico", "Sento di poter chiedere aiuto per un compito quotidiano difficile da svolgere da solo/a.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, non norme o garanzie di aiuto. "
                + "La disponibilità percepita non coincide con l'aiuto ricevuto e può cambiare con contesto, accessibilità e sicurezza; poche risorse riferite non sono una colpa personale. "
                + "Se hai bisogno di sostegno puoi rivolgerti a persone fidate o a servizi professionali indipendentemente dal profilo; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Supporto sociale percepito poco accessibile nelle tre aree",
                "Nelle risposte ascolto, confronto e aiuto pratico sembrano poco accessibili in questo periodo. Questo non esclude risorse specifiche o sostegno disponibile fuori dalla rete a cui hai pensato.",
                "La percezione può dipendere da esperienze precedenti, distanza e condizioni attuali. Considera se le situazioni descritte erano pertinenti e quali forme di aiuto ti servirebbero davvero. Una rete piccola può offrire sostegno, e una rete grande può non farlo. " + limits);
        saveGlobal(id, "MIXED", "Supporto sociale percepito variabile tra le aree",
                "Almeno una forma di sostegno risulta parzialmente accessibile e nessuna raggiunge la fascia editoriale più alta. Ascolto, orientamento e aiuto pratico possono essere percepiti in modi diversi.",
                "Guarda le tre aree senza trasformare piccole differenze in una classifica delle relazioni. Le persone disponibili per un confronto potrebbero non poter offrire un aiuto materiale, o viceversa. Osserva quali bisogni sono attuali e quali risorse restano da verificare nella realtà. " + limits);
        saveGlobal(id, "FOCUSED", "Una forma di supporto sociale percepito emerge nelle risposte",
                "Una sola delle tre forme di sostegno appare più accessibile nelle risposte. Le altre risultano più contenute, senza che questo descriva tutta la rete o ogni situazione futura.",
                "L'area emersa suggerisce una possibile risorsa percepita, non una promessa di disponibilità. Considera se le altre forme di sostegno ti servono e quali vincoli incontrano le persone della tua rete. Anche servizi e comunità possono essere risorse da esplorare. " + limits);
        saveGlobal(id, "BROAD", "Più forme di supporto sociale percepito emergono nelle risposte",
                "Almeno due forme di sostegno sembrano accessibili nella rete a cui hai pensato. Il profilo descrive disponibilità percepita in questo periodo, non quantità di contatti o aiuto già ricevuto.",
                "Puoi osservare anche l'area meno rappresentata e distinguere i bisogni concreti dalle possibilità immaginate. Una percezione favorevole non garantisce che ogni persona possa aiutare in ogni momento. La sicurezza e la qualità delle relazioni non sono misurate da queste barre. " + limits);
        saveAreaInsights(id, "ascolto",
                "L'ascolto sembra poco accessibile nelle risposte; questo non descrive il tuo valore o la tua capacità di parlare.",
                "L'ascolto sembra parzialmente accessibile nella rete considerata.",
                "L'ascolto sembra più accessibile; la risposta di una persona in una situazione concreta resta da verificare.");
        saveAreaInsights(id, "orientamento",
                "Il confronto su dubbi e scelte sembra poco accessibile; il risultato non valuta la qualità delle tue decisioni.",
                "Il confronto su dubbi e scelte sembra parzialmente accessibile.",
                "Il confronto su dubbi e scelte sembra più accessibile; i pareri ricevuti non sono necessariamente corretti.");
        saveAreaInsights(id, "pratico",
                "L'aiuto pratico sembra poco accessibile; territorio e condizioni materiali possono incidere.",
                "L'aiuto pratico sembra parzialmente accessibile nelle situazioni proposte.",
                "L'aiuto pratico sembra più accessibile; non equivale ad assistenza effettivamente ricevuta.");
    }

    private void seedBodyAppreciationInformationTest() {
        String id = "apprezzamento-corpo";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Apprezzamento del corpo: come vivo il rapporto con il mio corpo?",
                "Auto-osservazione informativa",
                "Esplora rispetto, cura ed esperienza del corpo in questo periodo, senza giudizi su aspetto o prestazione.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti. Rispondi pensando al tuo rapporto con il corpo in questo periodo. Puoi vivere dolore, disabilità o cambiamenti corporei: le risposte non misurano salute, valore personale o capacità e non identificano disturbi alimentari o dismorfofobia.",
                version, false, "Aspetti riferiti del rapporto con il corpo", "Risposte nell'area", true, 61)
                .withSeo("Apprezzamento del corpo: test informativo | Spazio Test",
                        "12 domande originali su rispetto, cura ed esperienza del corpo; risultati descrittivi non validati.")
                .withResponseInstruction("In questo periodo, quanto è vera per te questa frase?")
                .withAnswerScale("AGREEMENT"));

        saveArea(id, "rispetto", "Accettazione e rispetto", 1);
        saveArea(id, "cura", "Ascolto e cura", 2);
        saveArea(id, "esperienza", "Valore dell'esperienza corporea", 3);
        saveQuestions(id, List.of(
                q("rispetto", "Considero il mio corpo degno di rispetto."),
                q("cura", "Noto quando il mio corpo ha bisogno di una pausa."),
                q("esperienza", "Riconosco sensazioni corporee che fanno parte della mia esperienza."),
                q("rispetto", "Riesco a parlare del mio corpo con rispetto."),
                q("cura", "Cerco una posizione confortevole quando ne ho bisogno."),
                q("esperienza", "Riconosco modi personali in cui il mio corpo partecipa alla mia giornata."),
                q("rispetto", "Accetto che il mio corpo possa cambiare nel tempo."),
                q("cura", "Prendo sul serio un segnale di disagio del mio corpo."),
                q("esperienza", "Apprezzo almeno un'esperienza che vivo attraverso il mio corpo."),
                q("rispetto", "Ritengo che il mio corpo meriti considerazione anche nei giorni difficili."),
                q("cura", "Chiedo un adattamento quando una situazione è scomoda per il mio corpo."),
                q("esperienza", "Trovo valore nel modo in cui il mio corpo mi permette di stare nel mondo.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, senza norme né diagnosi. "
                + "Dolore, disabilità, accessibilità, sicurezza e stigma possono influire sulle risposte senza indicare una carenza personale. "
                + "Se il rapporto con il corpo causa sofferenza o limita la vita quotidiana, puoi parlarne con un professionista indipendentemente dal profilo; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Pochi aspetti di apprezzamento del corpo riferiti nelle tre aree",
                "Le frasi su rispetto, cura ed esperienza corporea risultano poco rappresentative in questo periodo. Questo non esclude singole esperienze positive o risorse non esplorate.",
                "Le risposte possono riflettere momenti, condizioni e contesti diversi. Considera quali frasi risultavano poco pertinenti e quali occasioni di rispetto o comfort sono possibili per te. Il profilo non indica assenza di valore o presenza di un disturbo. " + limits);
        saveGlobal(id, "MIXED", "Apprezzamento del corpo variabile tra le aree",
                "Almeno un aspetto del rapporto con il corpo risulta parzialmente riconosciuto e nessuna area raggiunge la fascia editoriale più alta. Rispetto, cura ed esperienza possono variare in questo periodo.",
                "Osserva le aree separatamente senza ordinarle per piccole differenze. Una frase sulla cura può dipendere dalle possibilità concrete di fermarsi o chiedere adattamenti. La variabilità non definisce il tuo rapporto con il corpo in ogni contesto. " + limits);
        saveGlobal(id, "FOCUSED", "Un aspetto dell'apprezzamento del corpo emerge nelle risposte",
                "Una delle tre aree appare più rappresentativa nelle risposte. Le altre restano meno presenti e non vanno generalizzate a tutto il rapporto con il corpo.",
                "L'area emersa segnala una risorsa percepita, non una capacità certificata. Può essere utile osservare in quali situazioni quella risorsa è accessibile e quali vincoli pesano sulle altre aree. Nessuna area da sola identifica benessere o salute. " + limits);
        saveGlobal(id, "BROAD", "Più aspetti dell'apprezzamento del corpo emergono nelle risposte",
                "Almeno due aree risultano maggiormente rappresentative in questo periodo. Il profilo descrive più forme di rispetto o riconoscimento riferite, senza misurare salute o prestazione.",
                "Anche con risposte favorevoli puoi vivere disagio, dolore o difficoltà legate al corpo. Osserva l'area meno presente e il contesto in cui hai risposto. Un profilo ampio non prova che ogni bisogno sia soddisfatto né esclude il desiderio di supporto. " + limits);
        saveAreaInsights(id, "rispetto",
                "Il rispetto verso il corpo compare poco nelle risposte; questo non definisce il valore del tuo corpo.",
                "Il rispetto verso il corpo compare in parte nelle risposte.",
                "Il rispetto verso il corpo è più rappresentato; può variare tra giorni e contesti.");
        saveAreaInsights(id, "cura",
                "L'ascolto e la cura sono poco rappresentati; accesso, tempo e sicurezza possono limitarli.",
                "L'ascolto e la cura sono rappresentati in parte nelle situazioni proposte.",
                "L'ascolto e la cura sono più rappresentati; non indicano salute o accesso garantito alle cure.");
        saveAreaInsights(id, "esperienza",
                "Il riconoscimento dell'esperienza corporea compare poco; condizioni e cambiamenti possono incidere.",
                "Il riconoscimento dell'esperienza corporea compare in parte nelle risposte.",
                "Il riconoscimento dell'esperienza corporea è più presente; non misura abilità o prestazione.");
    }

    private void seedPersonalGoalMotivationInformationTest() {
        String id = "motivazione-personale";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Motivazione personale: perché perseguo questo obiettivo?",
                "Auto-osservazione informativa",
                "Esplora interesse, valore personale, condizioni esterne e pressione verso di sé per un obiettivo attuale.",
                "6 min · 16 domande",
                "Questionario originale, informativo e non validato per adulti. Scegli mentalmente un solo obiettivo concreto che stai perseguendo adesso e pensa sempre a quello; se non ne hai uno pertinente, puoi interrompere. Le risposte descrivono motivi possibili, non misurano quanto sei motivato/a, la tua capacità o il successo futuro.",
                version, false, "Motivi riferiti per l'obiettivo", "Risposte nell'area", true, 62)
                .withSeo("Motivazione personale: test sui motivi di un obiettivo | Spazio Test",
                        "16 domande originali sui motivi per perseguire un obiettivo attuale; risultati descrittivi non validati.")
                .withResponseInstruction("Pensando allo stesso obiettivo che stai perseguendo adesso, quanto è vera per te questa frase?")
                .withAnswerScale("AGREEMENT"));

        saveArea(id, "interesse", "Interesse per il percorso", 1);
        saveArea(id, "valore", "Valore riconosciuto", 2);
        saveArea(id, "esterno", "Condizioni e riconoscimenti esterni", 3);
        saveArea(id, "pressione", "Pressione verso di sé", 4);
        saveQuestions(id, List.of(
                q("interesse", "Trovo interessante dedicarmi a questo obiettivo."),
                q("valore", "Riconosco un valore personale in questo obiettivo."),
                q("esterno", "Mi aspetto un vantaggio concreto se raggiungo questo obiettivo."),
                q("pressione", "Mi sentirei in colpa se lasciassi questo obiettivo."),
                q("interesse", "Mi incuriosisce imparare qualcosa mentre perseguo questo obiettivo."),
                q("valore", "Questo obiettivo è coerente con una mia priorità attuale."),
                q("esterno", "Il riconoscimento di altre persone conta tra i miei motivi per questo obiettivo."),
                q("pressione", "Sento di dover dimostrare qualcosa attraverso questo obiettivo."),
                q("interesse", "Mi piace almeno una parte del percorso verso questo obiettivo."),
                q("valore", "Vedo un motivo importante per me nel perseguire questo obiettivo."),
                q("esterno", "Una richiesta ricevuta da altri influisce sulla mia scelta di perseguire questo obiettivo."),
                q("pressione", "Mi sento obbligato/a da me stesso/a a continuare questo obiettivo."),
                q("interesse", "Desidero esplorare aspetti nuovi di questo obiettivo."),
                q("valore", "Questo obiettivo contribuisce a qualcosa che conta per me."),
                q("esterno", "Le conseguenze pratiche di fermarmi contano nella mia scelta di continuare."),
                q("pressione", "Penso che interrompere questo obiettivo sarebbe una delusione personale.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, senza norme, diagnosi o previsioni. "
                + "Condizioni materiali, cura di altre persone, salute e sicurezza possono influire sui motivi senza definire il tuo valore o la qualità dell'obiettivo. "
                + "Se l'obiettivo o le pressioni collegate causano sofferenza, puoi parlarne con una persona fidata o un professionista indipendentemente dal profilo; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Pochi motivi per questo obiettivo emergono nelle quattro aree",
                "Le frasi sulle quattro forme di motivo risultano poco rappresentative per l'obiettivo scelto. Questo non esclude motivi personali diversi da quelli chiesti o difficili da nominare ora.",
                "Forse l'obiettivo è recente, poco definito o dipende da circostanze non esplorate. Considera se il riferimento scelto era pertinente e quali ragioni riconosci nella tua situazione. Poche risposte alte non significano pigrizia o assenza di impegno. " + limits);
        saveGlobal(id, "MIXED", "Motivi per questo obiettivo variabili tra le aree",
                "Almeno una forma di motivo risulta in parte rappresentativa e nessuna raggiunge la fascia editoriale più alta. Interesse, valore e pressioni possono comparire in misura diversa.",
                "Osserva le aree separatamente senza trasformare piccole differenze in una classifica. Le ragioni possono variare con il tempo, i vincoli e le persone coinvolte. Il profilo non stabilisce se continuare o cambiare obiettivo. " + limits);
        saveGlobal(id, "FOCUSED", "Una o due aree di motivi emergono per questo obiettivo",
                "Una o due aree risultano più rappresentative per l'obiettivo scelto. Le altre emergono meno nelle risposte e possono comunque contare in situazioni specifiche.",
                "Leggi i nomi delle aree emerse prima di attribuire un significato al profilo. Interesse e valore non garantiscono risultati, mentre condizioni esterne o pressione non rendono automaticamente sbagliato un obiettivo. Osserva quali ragioni desideri mantenere e quali vincoli possono essere discussi. " + limits);
        saveGlobal(id, "BROAD", "Più motivi coesistono per questo obiettivo",
                "Almeno tre aree risultano più rappresentative per l'obiettivo scelto. Le risposte descrivono la coesistenza di diversi motivi, non una quantità superiore di motivazione.",
                "Interesse, valore e pressioni possono convivere anche per obiettivi necessari. Osserva se queste ragioni persistono nel tempo e se pesano sulle scelte o sulle attività quotidiane, senza dedurre automaticamente conflitto o coerenza. Un profilo ampio non certifica benessere, persistenza o successo futuro. " + limits);
        saveAreaInsights(id, "interesse",
                "L'interesse per il percorso compare poco; questo non esclude l'importanza dell'obiettivo.",
                "L'interesse per il percorso compare in parte nelle risposte.",
                "L'interesse per il percorso è più presente; non garantisce che ogni passo sia piacevole.");
        saveAreaInsights(id, "valore",
                "Il valore personale attribuito all'obiettivo compare poco; non indica il valore della persona.",
                "Il valore riconosciuto nell'obiettivo compare in parte nelle risposte.",
                "Il valore riconosciuto nell'obiettivo è più presente; non dimostra che sia sempre perseguibile.");
        saveAreaInsights(id, "esterno",
                "Condizioni e riconoscimenti esterni compaiono poco nei motivi riferiti.",
                "Condizioni e riconoscimenti esterni contano in parte per l'obiettivo scelto.",
                "Condizioni e riconoscimenti esterni contano di più; possono essere opportunità o vincoli, a seconda del contesto.");
        saveAreaInsights(id, "pressione",
                "La pressione verso di sé compare poco nelle frasi proposte; altre fatiche possono restare fuori.",
                "La pressione verso di sé compare in parte nelle risposte.",
                "La pressione verso di sé è più presente; può essere utile osservare come incide sulla tua esperienza.");
    }

    private void seedWorkEngagementInformationTest() {
        String id = "coinvolgimento-lavoro";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Coinvolgimento nel lavoro: come vivo energia, interesse e attenzione?",
                "Auto-osservazione informativa",
                "Esplora energia nel compito, dedizione e attenzione immersa nelle ultime quattro settimane lavorate.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti che hanno lavorato nelle ultime quattro settimane. Se hai più impieghi, pensa sempre a quello a cui hai dedicato più tempo; se non hai lavorato nel periodo, il questionario non è pertinente. Le risposte non misurano prestazione, burnout, dipendenza dal lavoro o valore personale.",
                version, false, "Coinvolgimento riferito nel lavoro", "Risposte nell'area", true, 63)
                .withSeo("Coinvolgimento nel lavoro: test informativo | Spazio Test",
                        "12 domande originali su energia, dedizione e attenzione nel lavoro. Risultati descrittivi non validati, senza valutare prestazione o burnout.")
                .withResponseInstruction("Nelle ultime quattro settimane in cui hai lavorato, con quale frequenza ti è capitato?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "energia", "Energia nel lavoro", 1);
        saveArea(id, "dedizione", "Interesse e valore del lavoro", 2);
        saveArea(id, "attenzione", "Attenzione nel compito", 3);
        saveQuestions(id, List.of(
                q("energia", "Ho sentito energia mentre svolgevo un compito di lavoro."),
                q("dedizione", "Ho riconosciuto uno scopo in un'attività del mio lavoro."),
                q("attenzione", "Mi sono concentrato/a su un compito lavorativo."),
                q("energia", "Ho iniziato un'attività lavorativa con slancio."),
                q("dedizione", "Ho provato interesse per un'attività del mio lavoro."),
                q("attenzione", "Mi sono sentito/a immerso/a nell'attività che svolgevo."),
                q("energia", "Ho mantenuto energia durante un compito impegnativo."),
                q("dedizione", "Ho desiderato contribuire al risultato di un'attività lavorativa."),
                q("attenzione", "Ho seguito con attenzione i passaggi di una mansione."),
                q("energia", "Ho sentito energia anche verso la fine di una sessione di lavoro."),
                q("dedizione", "Ho considerato importante il mio contributo in un compito di lavoro."),
                q("attenzione", "Ho mantenuto il filo di un'attività lavorativa per un periodo continuativo.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, senza norme, diagnosi o valutazioni della prestazione. "
                + "Carichi, turni, risorse, salute e condizioni fuori dal lavoro possono incidere sulle risposte; il risultato non stabilisce cause, idoneità o successo professionale. "
                + "Se la fatica o il disagio persistono o interferiscono con la vita, considera un confronto con il medico o un professionista della salute mentale indipendentemente dal profilo; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Il coinvolgimento nel lavoro è poco riferito nelle tre aree",
                "Nelle ultime quattro settimane hai riferito poche occasioni di energia, dedizione e attenzione immersa nel lavoro. Questo non esclude singoli momenti di interesse o risorse che le domande non hanno esplorato.",
                "Può essere utile osservare se mansioni, orari o condizioni del periodo hanno limitato le occasioni di coinvolgimento. Un profilo contenuto non equivale a pigrizia, scarsa competenza o burnout. Nota eventuali esperienze circoscritte e il loro contesto. " + limits);
        saveGlobal(id, "MIXED", "Il coinvolgimento nel lavoro varia tra le tre aree",
                "Almeno un'area compare con frequenza intermedia, mentre nessuna raggiunge la fascia editoriale più alta. Energia, interesse e attenzione possono distribuirsi in modo diverso tra i compiti.",
                "Osserva quali aspetti cambiano fra mansioni, giorni e richieste. Piccole differenze tra barre non definiscono una causa né una classifica di capacità. Il profilo descrive le risposte attuali, non una caratteristica fissa del lavoratore. " + limits);
        saveGlobal(id, "FOCUSED", "Il coinvolgimento nel lavoro emerge in un'area",
                "Una delle tre aree raccoglie risposte più frequenti; le altre emergono meno nel periodo considerato. La scheda dell'area aiuta a capire se si tratta soprattutto di energia, dedizione o attenzione nel compito.",
                "Una sola area più presente non descrive tutto il rapporto con il lavoro. Considera se il contesto offre occasioni diverse per esprimere gli altri aspetti e se la situazione cambia nel tempo. L'area emergente non certifica rendimento, benessere o assenza di fatica. " + limits);
        saveGlobal(id, "BROAD", "Il coinvolgimento nel lavoro emerge in più aree",
                "Almeno due delle tre aree raccolgono risposte più frequenti nelle ultime quattro settimane lavorate. Questo descrive un coinvolgimento riferito più ampio, senza stabilire che sia continuo o privo di costi.",
                "Osserva quanto queste esperienze persistono e se ore, richieste o difficoltà a staccare interferiscono con recupero e vita fuori dal lavoro. Il coinvolgimento può coesistere con stanchezza o pressioni: non è l'opposto automatico del burnout. Un profilo ampio non certifica salute o prestazione. " + limits);
        saveAreaInsights(id, "energia",
                "Hai riferito poche occasioni di energia nel compito; orari e carichi possono incidere.",
                "Hai riferito energia nel lavoro in alcune occasioni.",
                "Hai riferito energia nel lavoro con più frequenza; questo non esclude stanchezza o bisogno di recupero.");
        saveAreaInsights(id, "dedizione",
                "Interesse e valore attribuiti ai compiti emergono poco; non definiscono il valore del tuo lavoro o della tua persona.",
                "Interesse e valore attribuiti ai compiti emergono in alcune occasioni.",
                "Interesse e valore attribuiti ai compiti emergono più spesso; non indicano lealtà dovuta o obbligo di lavorare di più.");
        saveAreaInsights(id, "attenzione",
                "Hai riferito poche occasioni di attenzione immersa; interruzioni e condizioni del lavoro possono incidere.",
                "Hai riferito attenzione immersa in alcune attività lavorative.",
                "Hai riferito attenzione immersa più spesso; non certifica flow o qualità oggettiva del lavoro.");
    }

    private void seedAfterWorkRecoveryInformationTest() {
        String id = "recupero-dopo-lavoro";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Recupero dopo il lavoro: come vivo il tempo fuori dai turni?",
                "Auto-osservazione informativa",
                "Esplora distacco mentale, calma, attività personali e margine di scelta nelle ultime quattro settimane lavorate.",
                "6 min · 16 domande",
                "Questionario originale, informativo e non validato per adulti che hanno lavorato nelle ultime quattro settimane. Pensa al tempo fuori dal lavoro, dopo i turni o nei giorni liberi. Se hai più impieghi, considera quello a cui hai dedicato più tempo; se non hai lavorato nel periodo, il questionario non è pertinente; turni, reperibilità e cura possono limitare le occasioni di recupero senza indicare un difetto personale.",
                version, false, "Recupero riferito fuori dal lavoro", "Risposte nell'area", true, 64)
                .withSeo("Recupero dopo il lavoro: test informativo | Spazio Test",
                        "16 domande originali su distacco, calma, attività personali e scelta del tempo dopo il lavoro. Risultati descrittivi non validati.")
                .withResponseInstruction("Nelle ultime quattro settimane in cui hai lavorato, pensando al tempo fuori dal lavoro dopo i turni o nei giorni liberi, con quale frequenza ti è capitato?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "distacco", "Distanza mentale dal lavoro", 1);
        saveArea(id, "calma", "Momenti di calma fuori dal lavoro", 2);
        saveArea(id, "attivita", "Attività personali coinvolgenti", 3);
        saveArea(id, "scelta", "Margine di scelta nel tempo fuori dal lavoro", 4);
        saveQuestions(id, List.of(
                q("distacco", "Ho rivolto l'attenzione a qualcosa di diverso dal lavoro."),
                q("calma", "Ho vissuto un momento di calma dopo il lavoro."),
                q("attivita", "Ho dedicato tempo a un'attività che mi interessava."),
                q("scelta", "Ho scelto come usare una parte del mio tempo libero."),
                q("distacco", "Ho smesso di occuparmi mentalmente di un compito lavorativo."),
                q("calma", "Ho rallentato il ritmo in un momento fuori dal lavoro."),
                q("attivita", "Ho esplorato un'attività nuova per me nel tempo libero."),
                q("scelta", "Ho modificato il programma del tempo libero secondo le mie esigenze."),
                q("distacco", "Ho seguito una conversazione su temi diversi dal lavoro."),
                q("calma", "Ho percepito meno tensione in un momento fuori dal lavoro."),
                q("attivita", "Ho imparato qualcosa in un'attività fuori dal lavoro."),
                q("scelta", "Ho deciso a quale attività personale dare tempo."),
                q("distacco", "Ho lasciato da parte un pensiero sul lavoro per dedicarmi ad altro."),
                q("calma", "Ho trovato uno spazio di quiete durante il tempo libero."),
                q("attivita", "Mi sono sentito/a coinvolto/a in un'attività fuori dal lavoro."),
                q("scelta", "Ho organizzato una pausa nel tempo disponibile dopo il lavoro.")));

        String limits = "Il questionario è originale e non validato: aree, barre e soglie sono editoriali, non norme o misure della capacità di recuperare. "
                + "Il risultato non valuta sonno, burnout, salute o qualità del lavoro; turni, reperibilità, cura e risorse possono cambiare le occasioni disponibili. "
                + "Se fatica o disagio persistono o interferiscono con la vita, considera un confronto con il medico o un professionista indipendentemente dal profilo; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le esperienze di recupero dopo il lavoro sono poco riferite nelle quattro aree",
                "Nelle ultime quattro settimane hai riferito poche occasioni di distacco, calma, attività personali coinvolgenti e scelta del tempo disponibile. Questo non esclude singoli momenti di recupero o esperienze fuori dalle domande.",
                "Considera se turni, richieste o responsabilità di cura hanno ridotto il tempo realmente disponibile. Una frequenza contenuta non indica scarsa volontà o incapacità di riposare. Osserva quali occasioni circoscritte sono state praticabili. " + limits);
        saveGlobal(id, "MIXED", "Le esperienze di recupero dopo il lavoro variano tra le quattro aree",
                "Almeno un'area è nella fascia editoriale intermedia e nessuna in quella più alta. Distacco, calma, attività personali e scelta del tempo possono essere comparsi in momenti diversi.",
                "Guarda le aree nell'ordine proposto senza trasformare piccole differenze in una classifica. I turni e le richieste fuori dal lavoro possono rendere alcune occasioni più accessibili di altre. Nota quando e dove la frequenza riferita è cambiata. " + limits);
        saveGlobal(id, "FOCUSED", "Le esperienze di recupero dopo il lavoro emergono in una o due aree",
                "Una o due delle quattro aree raccolgono risposte più frequenti; le altre emergono meno nel periodo. Questo indica aspetti circoscritti del tempo fuori dal lavoro, non un recupero completo.",
                "Puoi trovare calma senza avere grande scelta sul tempo, o dedicarti a un'attività personale pur pensando talvolta al lavoro. Osserva gli aspetti emersi e i vincoli delle altre aree. Il profilo non certifica salute o capacità di gestire il tempo. " + limits);
        saveGlobal(id, "BROAD", "Le esperienze di recupero dopo il lavoro emergono in più aree",
                "Almeno tre delle quattro aree raccolgono risposte più frequenti nelle ultime quattro settimane. L'ampiezza descrive occasioni riferite, senza indicare un recupero continuo o sufficiente in ogni situazione.",
                "Osserva se queste occasioni persistono quando cambiano turni e carichi, e considera l'area meno rappresentata. Il tempo fuori dal lavoro può includere altre richieste e il sonno richiede una valutazione separata. Il profilo non esclude fatica, burnout o bisogno di supporto. " + limits);
        saveAreaInsights(id, "distacco",
                "Hai riferito poche occasioni di distanza mentale dal lavoro; reperibilità e richieste possono incidere.",
                "Hai riferito alcune occasioni in cui l'attenzione si è rivolta fuori dal lavoro.",
                "Hai riferito più occasioni di distanza mentale dal lavoro; non significa dimenticare ogni pensiero lavorativo.");
        saveAreaInsights(id, "calma",
                "Hai riferito pochi momenti di calma fuori dal lavoro; non misura il sonno o uno stato fisiologico.",
                "Hai riferito alcuni momenti di calma fuori dal lavoro.",
                "Hai riferito momenti di calma più frequenti; questo non esclude tensione in altre occasioni.");
        saveAreaInsights(id, "attivita",
                "Hai riferito poche attività personali coinvolgenti; tempo e risorse possono limitarne l'accesso.",
                "Hai riferito alcune attività personali che hanno suscitato interesse.",
                "Hai riferito attività personali coinvolgenti più spesso; non indica produttività o abilità superiore.");
        saveAreaInsights(id, "scelta",
                "Hai riferito poco margine di scelta nel tempo disponibile; vincoli di lavoro e cura possono incidere.",
                "Hai riferito un certo margine di scelta nel tempo fuori dal lavoro.",
                "Hai riferito più occasioni di scelta sul tempo disponibile; non implica assenza di vincoli.");
    }

    private void seedPerceivedStressInformationTest() {
        String id = "stress-percepito";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Stress percepito: come vivo le richieste quotidiane?",
                "Auto-osservazione informativa",
                "Esplora carico, imprevisti e margine percepito di gestione nelle ultime quattro settimane, anche fuori dal lavoro.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti. Pensa alle ultime quattro settimane nella tua vita quotidiana, dentro e fuori dal lavoro. Le risposte non misurano la quantità oggettiva degli eventi, la salute o la capacità personale: lavoro, cura, denaro e sostegno disponibile possono influire sull'esperienza.",
                version, false, "Esperienze riferite di stress percepito", "Risposte nell'area", true, 65)
                .withSeo("Stress percepito: test informativo | Spazio Test",
                        "12 domande originali su richieste quotidiane, imprevisti e margine percepito di gestione. Risultati descrittivi non validati.")
                .withResponseInstruction("Pensando alle ultime quattro settimane nella tua vita quotidiana, con quale frequenza ti è capitato?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "carico", "Richieste percepite come concentrate", 1);
        saveArea(id, "imprevisti", "Imprevedibilità degli impegni", 2);
        saveArea(id, "margine", "Margine percepito di gestione", 3);
        saveQuestions(id, List.of(
                q("carico", "Ho sentito che gli impegni della giornata occupavano più tempo di quello disponibile."),
                q("imprevisti", "Ho faticato a prevedere gli impegni dei giorni successivi."),
                q("margine", "Ho faticato a scegliere da dove iniziare davanti a più richieste."),
                q("carico", "Ho percepito molte richieste concentrate nello stesso momento."),
                q("imprevisti", "Ho faticato a riorganizzare la giornata dopo una richiesta inattesa."),
                q("margine", "Ho sentito di avere poco margine per modificare un impegno quotidiano."),
                q("carico", "Ho faticato a trovare tempo per una necessità personale tra gli impegni."),
                q("imprevisti", "Ho faticato a prevedere quando avrei avuto una pausa."),
                q("margine", "Ho sentito di avere poche opzioni per affrontare una richiesta quotidiana."),
                q("carico", "Ho sentito pressione per completare gli impegni della giornata."),
                q("imprevisti", "Ho sentito incertezza su quando avrei potuto occuparmi di un impegno."),
                q("margine", "Ho avuto poco margine per ridurre un impegno quando le richieste aumentavano.")));

        String limits = "Questo questionario originale non è validato: aree, barre e fasce sono editoriali, non norme o misure cliniche. "
                + "Non distingue ansia, burnout, condizioni mediche o cause delle richieste; carichi di cura, lavoro, denaro e accesso al sostegno possono incidere. "
                + "Se la pressione o la sofferenza persistono o interferiscono con la vita, considera un confronto con il medico o un professionista indipendentemente dal profilo; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le esperienze di stress percepito sono poco riferite nelle tre aree",
                "Nelle ultime quattro settimane hai riferito poche occasioni di carico concentrato, imprevisti e margine ridotto. Questo non esclude singoli episodi difficili o esperienze fuori dalle domande.",
                "Considera se il periodo osservato è stato diverso da altri momenti della tua vita. Un profilo con poche esperienze riferite non certifica assenza di difficoltà. Osserva le situazioni circoscritte che contano per te. " + limits);
        saveGlobal(id, "MIXED", "Le esperienze di stress percepito variano tra le tre aree",
                "Almeno un'area è nella fascia editoriale intermedia e nessuna in quella più alta. Le richieste, gli imprevisti e il margine di gestione possono essere stati vissuti in modi diversi.",
                "Guarda le tre aree nell'ordine proposto senza trasformare piccole differenze in una classifica. Un periodo con cambiamenti può incidere più sulla prevedibilità che sul numero di richieste. Nota quali contesti accompagnano la variabilità. " + limits);
        saveGlobal(id, "FOCUSED", "Le esperienze di stress percepito emergono soprattutto in un'area",
                "Una delle tre aree raccoglie risposte più frequenti; le altre emergono meno nel periodo. La concentrazione in un'area descrive una parte delle richieste quotidiane, non un livello generale di stress.",
                "Potresti aver avuto molte richieste pur mantenendo un certo margine di scelta, oppure il contrario. Osserva l'area emersa e le condizioni che la accompagnano. Il profilo non determina quanto sia sostenibile la situazione. " + limits);
        saveGlobal(id, "BROAD", "Le esperienze di stress percepito emergono in più aree",
                "Almeno due delle tre aree raccolgono risposte più frequenti nelle ultime quattro settimane. L'ampiezza descrive esperienze riferite e non stabilisce durata futura, danno o gravità.",
                "Osserva se le richieste e il margine disponibile cambiano nel tempo e se interferiscono con attività importanti. Le condizioni materiali e relazionali possono contribuire senza che il test ne determini le cause. Un profilo ampio non è una diagnosi e non dice quale intervento sia adatto. " + limits);
        saveAreaInsights(id, "carico",
                "Hai riferito poche occasioni di richieste concentrate; episodi singoli possono comunque contare.",
                "Hai riferito alcune occasioni di pressione legata agli impegni quotidiani.",
                "Hai riferito più occasioni di richieste concentrate; questo non misura il numero oggettivo degli impegni.");
        saveAreaInsights(id, "imprevisti",
                "Hai riferito pochi cambiamenti o incertezze negli impegni considerati dalle domande.",
                "Hai riferito alcune occasioni di imprevisti o incertezza temporale.",
                "Hai riferito più occasioni di imprevisti; non ogni cambiamento è necessariamente dannoso.");
        saveAreaInsights(id, "margine",
                "Hai riferito poche occasioni di margine ridotto; il test non misura abilità personali.",
                "Hai riferito alcune occasioni in cui le possibilità di risposta sembravano limitate.",
                "Hai riferito più occasioni di margine ridotto; risorse e vincoli del contesto possono incidere.");
    }

    private void seedSleepRestInformationTest() {
        String id = "sonno-riposo";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Sonno e riposo: come sto vivendo il mio sonno?",
                "Auto-osservazione informativa",
                "Esplora tempo disponibile, esperienza del sonno e sonnolenza nelle ultime quattro settimane.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti. Pensa alle ultime quattro settimane e ai tuoi consueti periodi di sonno, di notte o di giorno. Le domande non misurano la durata effettiva, non identificano un disturbo e non sostituiscono una valutazione medica.",
                version, false, "Esperienze riferite di sonno e riposo", "Risposte nell'area", true, 66)
                .withSeo("Sonno e riposo: test informativo | Spazio Test",
                        "12 domande originali su tempo disponibile, sonno e sonnolenza diurna. Risultati descrittivi non validati.")
                .withResponseInstruction("Pensando alle ultime quattro settimane e ai tuoi consueti periodi di sonno, di notte o di giorno, con quale frequenza ti è capitato?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "tempo", "Tempo e orari disponibili", 1);
        saveArea(id, "sonno", "Avvio e continuità del sonno", 2);
        saveArea(id, "giorno", "Ristoro e sonnolenza riferiti", 3);
        saveQuestions(id, List.of(
                q("tempo", "Ho avuto meno tempo per dormire di quanto avrei desiderato."),
                q("sonno", "Ho impiegato a lungo ad addormentarmi dopo essermi coricato/a."),
                q("giorno", "Al risveglio mi sono sentito/a ancora stanco/a."),
                q("tempo", "Ho dovuto anticipare la sveglia rispetto al tempo di sonno che desideravo."),
                q("sonno", "Dopo un risveglio durante il sonno, sono rimasto/a sveglio/a a lungo."),
                q("giorno", "Ho provato sonnolenza mentre svolgevo un'attività durante la giornata."),
                q("tempo", "Ho dovuto spostare l'orario del sonno da un giorno all'altro."),
                q("sonno", "Mi sono svegliato/a prima del momento previsto e ho faticato a riprendere sonno."),
                q("giorno", "Mi sono assopito/a mentre volevo restare sveglio/a."),
                q("tempo", "Un impegno ha interrotto il tempo che avevo previsto per dormire."),
                q("sonno", "Il mio periodo di sonno è stato interrotto da risvegli ripetuti."),
                q("giorno", "Poco dopo essermi alzato/a ho sentito bisogno di altro sonno.")));

        String limits = "Questo questionario originale non è validato: aree, barre e fasce sono editoriali, non norme o misure cliniche. "
                + "Non distingue insonnia, apnea, disturbi circadiani, condizioni mediche o cause dei cambiamenti; turni, cura, ambiente, dolore e farmaci possono incidere. "
                + "Se le difficoltà persistono o interferiscono con la vita, parlane con un medico indipendentemente dal profilo. Se ti assopisci alla guida o durante attività pericolose, interrompile in sicurezza e chiedi un parere medico; anche russamento forte o pause respiratorie osservate meritano attenzione. In caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le esperienze di sonno e riposo esplorate sono poco riferite",
                "Nelle ultime quattro settimane hai riferito poche occasioni di tempo ridotto, interruzioni del sonno e sonnolenza. Questo non esclude singoli episodi importanti o esperienze fuori dalle domande.",
                "Osserva se il periodo considerato rispecchia le tue settimane abituali. Una media bassa non certifica un sonno soddisfacente né esclude difficoltà circoscritte. Anche un episodio di assopimento in una situazione pericolosa merita attenzione. " + limits);
        saveGlobal(id, "MIXED", "Le esperienze di sonno e riposo variano tra le tre aree",
                "Almeno un'area è nella fascia editoriale intermedia e nessuna in quella più alta. Tempo disponibile, esperienza del sonno e sonnolenza possono essere variati in modi diversi.",
                "Guarda le tre aree nell'ordine proposto senza trasformare piccole differenze in una classifica. Un orario variabile può dipendere dagli impegni, mentre la sonnolenza ha possibili spiegazioni diverse. Nota quali circostanze accompagnano la variabilità. " + limits);
        saveGlobal(id, "FOCUSED", "Le esperienze di sonno e riposo emergono soprattutto in un'area",
                "Una delle tre aree raccoglie risposte più frequenti; le altre emergono meno nel periodo. La concentrazione in un'area non definisce da sola la qualità complessiva del sonno.",
                "Osserva se l'area emersa riguarda il tempo disponibile, la continuità del sonno o la giornata successiva. Vincoli esterni e condizioni di salute possono contribuire senza che il test ne determini le cause. Anche le esperienze meno frequenti possono avere un impatto importante. " + limits);
        saveGlobal(id, "BROAD", "Le esperienze di sonno e riposo emergono in più aree",
                "Almeno due delle tre aree raccolgono risposte più frequenti nelle ultime quattro settimane. L'ampiezza descrive le esperienze riferite e non stabilisce un disturbo o la sua durata futura.",
                "Osserva se le difficoltà persistono e se interferiscono con attività importanti o con la sicurezza. Orari, condizioni materiali, salute e altri fattori possono contribuire in modi differenti. Il profilo non indica la causa né quale intervento sia adatto. " + limits);
        saveAreaInsights(id, "tempo",
                "Hai riferito poche occasioni di tempo o orari di sonno limitati; vincoli occasionali possono comunque contare.",
                "Hai riferito alcune occasioni in cui tempo o orari disponibili sono cambiati.",
                "Hai riferito più occasioni di tempo o orari limitati; questo non giudica le tue scelte né misura le ore dormite.");
        saveAreaInsights(id, "sonno",
                "Hai riferito poche occasioni di difficoltà nell'avvio o nella continuità del sonno.",
                "Hai riferito alcune occasioni di veglia prolungata o risvegli nel periodo di sonno.",
                "Hai riferito più occasioni di veglia prolungata o risvegli; il test non ne identifica la causa.");
        saveAreaInsights(id, "giorno",
                "Hai riferito poche occasioni di stanchezza al risveglio o sonnolenza; un singolo assopimento può comunque contare.",
                "Hai riferito alcune occasioni di ristoro percepito ridotto o sonnolenza durante la giornata.",
                "Hai riferito più occasioni di sonnolenza o ristoro ridotto; il test non distingue sonnolenza da altre forme di fatica.");
    }

    private void seedAngerExperienceInformationTest() {
        String id = "rapporto-rabbia";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Rabbia: come la vivo e come reagisco?",
                "Auto-osservazione informativa",
                "Esplora comparsa, reazioni e persistenza della rabbia nelle ultime quattro settimane.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti. Pensa alle ultime quattro settimane e alle occasioni in cui hai provato rabbia. Le risposte non definiscono la tua personalità, non prevedono aggressività e non sostituiscono un confronto professionale.",
                version, false, "Esperienze riferite di rabbia", "Risposte nell'area", true, 67)
                .withSeo("Rabbia: test informativo su reazioni e persistenza | Spazio Test",
                        "12 domande originali su attivazione, reazioni nel confronto e persistenza della rabbia. Risultati descrittivi non validati.")
                .withResponseInstruction("Pensando alle ultime quattro settimane, con quale frequenza ti è capitato quanto segue quando hai provato rabbia? Se non hai avuto occasioni, indica Mai.")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "attivazione", "Comparsa e attivazione", 1);
        saveArea(id, "reazioni", "Reazioni nel confronto", 2);
        saveArea(id, "persistenza", "Dopo l'episodio", 3);
        saveQuestions(id, List.of(
                q("attivazione", "Ho sentito la rabbia aumentare rapidamente."),
                q("reazioni", "Ho alzato la voce mentre ero arrabbiato/a."),
                q("persistenza", "Ho continuato a sentirmi arrabbiato/a dopo la fine della situazione."),
                q("attivazione", "Ho sentito tensione nel corpo mentre ero arrabbiato/a."),
                q("reazioni", "Ho interrotto una persona mentre parlava durante un confronto."),
                q("persistenza", "Ho ripensato più volte a un episodio che mi aveva fatto arrabbiare."),
                q("attivazione", "Ho sentito l'urgenza di rispondere subito mentre ero arrabbiato/a."),
                q("reazioni", "Ho usato parole brusche mentre ero arrabbiato/a."),
                q("persistenza", "Ho faticato a riprendere la mia attività dopo un episodio di rabbia."),
                q("attivazione", "Ho faticato a concentrarmi su altro mentre ero arrabbiato/a."),
                q("reazioni", "Mi sono allontanato/a da un confronto mentre ero arrabbiato/a."),
                q("persistenza", "Ho sentito tornare la rabbia ricordando un episodio precedente.")));

        String limits = "Questo questionario originale non è validato: aree, barre e fasce sono editoriali, non norme o misure cliniche. "
                + "La rabbia è un'emozione; le risposte non valutano pericolosità, violenza o sicurezza di un rapporto. Allontanarsi da un confronto può essere una pausa protettiva. "
                + "Se la rabbia o le reazioni ti preoccupano o interferiscono con la vita, considera un confronto con un professionista. Un singolo episodio di minacce o aggressione merita attenzione indipendentemente dal profilo; in caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le esperienze di rabbia esplorate sono poco riferite",
                "Nelle ultime quattro settimane hai riferito poche occasioni di attivazione, reazioni nel confronto e persistenza. Questo può anche dipendere da poche occasioni di rabbia e non esclude un episodio importante.",
                "Osserva se il periodo considerato rispecchia le tue settimane abituali. Le risposte basse non certificano la capacità di gestire la rabbia né cancellano difficoltà circoscritte. Nota il contesto degli episodi che ricordi. " + limits);
        saveGlobal(id, "MIXED", "Le esperienze di rabbia variano tra le tre aree",
                "Almeno un'area è nella fascia editoriale intermedia e nessuna in quella più alta. Attivazione, reazioni nel confronto e persistenza possono comparire con frequenze diverse.",
                "Guarda le aree nell'ordine proposto senza trasformare differenze piccole in una classifica. Parlare con voce alta e prendere distanza sono reazioni diverse, e la seconda può proteggere. Osserva quali situazioni accompagnano questa variabilità. " + limits);
        saveGlobal(id, "FOCUSED", "Le esperienze di rabbia emergono soprattutto in un'area",
                "Una delle tre aree raccoglie risposte più frequenti; le altre emergono meno nel periodo. La concentrazione in un'area non definisce da sola il tuo rapporto complessivo con la rabbia.",
                "Osserva se emerge l'attivazione, la reazione nel confronto o ciò che rimane dopo. Situazioni di minaccia, potere e stress possono cambiare il significato delle stesse risposte. Anche esperienze meno frequenti possono avere conseguenze importanti. " + limits);
        saveGlobal(id, "BROAD", "Le esperienze di rabbia emergono in più aree",
                "Almeno due delle tre aree raccolgono risposte più frequenti nelle ultime quattro settimane. L'ampiezza descrive solo le esperienze riferite, senza indicare aggressività o un tratto stabile.",
                "Osserva persistenza, contesti ed eventuale interferenza nella vita quotidiana. Una maggiore frequenza non spiega perché la rabbia sia comparsa né che cosa fosse giustificato in quella situazione. Il profilo non individua un intervento adatto alla tua storia. " + limits);
        saveAreaInsights(id, "attivazione",
                "Hai riferito poche occasioni di aumento rapido, tensione o urgenza di risposta; il numero di occasioni può essere stato limitato.",
                "Hai riferito alcune occasioni di attivazione mentre provavi rabbia.",
                "Hai riferito più occasioni di attivazione; questo non indica aggressività o perdita di controllo.");
        saveAreaInsights(id, "reazioni",
                "Hai riferito poche occasioni delle reazioni nel confronto esplorate; singoli episodi possono comunque contare.",
                "Hai riferito alcune occasioni di voce alzata, parole brusche, interruzione o allontanamento.",
                "Hai riferito più occasioni delle reazioni esplorate; allontanarsi può essere una pausa protettiva, non un comportamento dannoso in sé.");
        saveAreaInsights(id, "persistenza",
                "Hai riferito poche occasioni in cui la rabbia è rimasta o è tornata dopo un episodio.",
                "Hai riferito alcune occasioni di persistenza o ritorno del pensiero dopo un episodio.",
                "Hai riferito più occasioni in cui la rabbia è rimasta o è tornata; il test non misura la durata né le cause.");
    }

    private void seedSocialComparisonInformationTest() {
        String id = "confronto-sociale";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Confronto sociale: quanto mi confronto con gli altri?",
                "Auto-osservazione informativa",
                "Esplora il confronto con altre persone su risultati e opinioni nelle ultime quattro settimane.",
                "4 min · 10 domande",
                "Questionario originale, informativo e non validato per adulti. Pensa alle ultime quattro settimane. Confrontarsi con gli altri può essere utile, neutro o spiacevole: le risposte non misurano autostima o benessere e non sostituiscono un confronto professionale.",
                version, false, "Confronti riferiti", "Risposte nell'area", true, 68)
                .withSeo("Confronto sociale: test informativo su risultati e opinioni | Spazio Test",
                        "10 domande originali sul confronto sociale di risultati e opinioni. Risultati descrittivi non validati.")
                .withResponseInstruction("Pensando alle ultime quattro settimane, con quale frequenza ti è capitato quanto segue? Considera le occasioni sia online sia offline; se non hai avuto occasioni, indica Mai.")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "risultati", "Confronto di risultati e capacità", 1);
        saveArea(id, "opinioni", "Confronto di opinioni", 2);
        saveQuestions(id, List.of(
                q("risultati", "Ho confrontato un mio risultato con quello di altre persone."),
                q("opinioni", "Ho confrontato una mia opinione con quella di altre persone."),
                q("risultati", "Ho confrontato il mio modo di svolgere un'attività con quello di altre persone."),
                q("opinioni", "Ho cercato di capire se altre persone condividono una mia idea."),
                q("risultati", "Ho usato i progressi altrui per valutare i miei."),
                q("opinioni", "Ho confrontato gli argomenti a favore di una mia opinione con quelli altrui."),
                q("risultati", "Ho confrontato il tempo che impiego per un obiettivo con quello impiegato da altri."),
                q("opinioni", "Ho confrontato la mia interpretazione di un evento con quella di altre persone."),
                q("risultati", "Ho confrontato una tappa del mio percorso con i traguardi raggiunti da altre persone."),
                q("opinioni", "Ho cercato il punto di vista altrui prima di formare la mia opinione su un tema.")));

        String limits = "Questo questionario originale non è validato: aree, barre e fasce sono editoriali, non norme o misure cliniche. "
                + "La frequenza del confronto non dice se ti faccia bene o male: contesto, scopo e opportunità contano. "
                + "Se i confronti ti preoccupano, persistono o interferiscono con la vita, considera un confronto con uno psicologo o psicoterapeuta indipendentemente dal profilo.";
        saveGlobal(id, "LOW", "Il confronto sociale esplorato è poco riferito",
                "Nelle ultime quattro settimane hai riferito poche occasioni di confronto su risultati e opinioni. Questo può riflettere anche poche occasioni e non esclude un confronto singolo importante.",
                "Osserva se il periodo considerato rispecchia le tue settimane abituali. Una frequenza bassa non certifica autonomia di giudizio né assenza di difficoltà circoscritte. Nota quale significato hanno avuto i confronti che ricordi. " + limits);
        saveGlobal(id, "MIXED", "Il confronto sociale varia tra risultati e opinioni",
                "Almeno un'area è nella fascia editoriale intermedia e nessuna in quella più alta. Il confronto sui risultati e quello sulle opinioni possono comparire con frequenze diverse.",
                "Guarda le due aree nell'ordine proposto senza trasformare differenze piccole in una classifica. Cercare idee altrui può essere un modo di informarsi, senza rinunciare al proprio giudizio. Osserva quando il confronto aiuta e quando distrae. " + limits);
        saveGlobal(id, "FOCUSED", "Il confronto sociale emerge soprattutto in un'area",
                "Una delle due aree raccoglie risposte più frequenti; l'altra emerge meno nel periodo. La concentrazione non definisce da sola il tuo rapporto complessivo con gli altri.",
                "Osserva se emerge il confronto dei risultati oppure delle opinioni. Studio, lavoro e accesso alle occasioni di confronto possono cambiare le risposte senza indicare un tratto stabile. Considera come ti senti dopo un confronto concreto. " + limits);
        saveGlobal(id, "BROAD", "Il confronto sociale emerge in entrambe le aree",
                "Risultati e opinioni raccolgono risposte più frequenti nelle ultime quattro settimane. L'ampiezza descrive occasioni riferite, senza indicare disagio o interferenza.",
                "Osserva se il confronto offre informazioni utili o se in alcuni contesti ti lascia insoddisfatto/a. Frequenza, persistenza e interferenza sono cose diverse: questo test misura solo la prima. Non attribuire una causa o un'etichetta a partire dalle barre. " + limits);
        saveAreaInsights(id, "risultati",
                "Hai riferito poche occasioni di confronto su risultati o progressi; ciò può dipendere dalle opportunità del periodo.",
                "Hai riferito alcune occasioni di confronto su risultati, modi di fare o progressi.",
                "Hai riferito più occasioni di confronto su risultati e progressi; la frequenza non dice se sia stato utile o spiacevole.");
        saveAreaInsights(id, "opinioni",
                "Hai riferito poche occasioni di confronto su idee e punti di vista nel periodo.",
                "Hai riferito alcune occasioni di confronto tra le tue idee e quelle altrui.",
                "Hai riferito più occasioni di confronto su opinioni; cercare un punto di vista non equivale ad adottarlo.");
    }

    private void seedDecisionStylesInformationTest() {
        String id = "stili-decisionali";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Stili decisionali: come prendo le mie decisioni?",
                "Auto-osservazione informativa",
                "Esplora cinque modalità riferite nell'affrontare decisioni quotidiane negli ultimi tre mesi.",
                "5 min · 20 domande",
                "Questionario originale, informativo e non validato per adulti. Pensa alle decisioni che hai potuto prendere negli ultimi tre mesi. Le risposte non misurano competenza, correttezza o uno stile permanente; contesto, tempo e possibilità di scelta contano.",
                version, false, "Modalità riferite", "Risposte nell'area", true, 69)
                .withSeo("Stili decisionali: test informativo sulle scelte | Spazio Test",
                        "20 domande originali su analisi, impressioni, consigli, rinvio e rapidità nelle decisioni. Risultato descrittivo non validato.")
                .withResponseInstruction("Pensando alle decisioni che hai potuto prendere negli ultimi tre mesi, con quale frequenza ti è capitato quanto segue? Se non hai avuto occasioni, indica Mai.")
                .withAnswerScale("FREQUENCY")
                .withScoringModel("DECISION_STYLES"));

        saveArea(id, "analisi", "Esame delle alternative", 1);
        saveArea(id, "impressioni", "Ascolto delle impressioni", 2);
        saveArea(id, "consigli", "Consultazione di altre persone", 3);
        saveArea(id, "rinvio", "Rinvio della scelta", 4);
        saveArea(id, "rapidita", "Scelta rapida", 5);
        saveQuestions(id, List.of(
                q("analisi", "Ho raccolto informazioni prima di scegliere tra alternative."),
                q("impressioni", "Ho considerato la mia prima impressione prima di decidere."),
                q("consigli", "Ho chiesto un parere a una persona di fiducia prima di decidere."),
                q("rinvio", "Ho rimandato una decisione che potevo prendere."),
                q("rapidita", "Ho preso una decisione poco dopo aver visto le alternative."),
                q("analisi", "Ho confrontato le conseguenze possibili delle alternative."),
                q("impressioni", "Ho prestato attenzione a come mi sentivo davanti a ciascuna alternativa."),
                q("consigli", "Ho cercato il punto di vista di una persona coinvolta nella scelta."),
                q("rinvio", "Ho lasciato passare un'occasione di decidere per avere più tempo."),
                q("rapidita", "Ho scelto una delle prime opzioni disponibili."),
                q("analisi", "Ho verificato un'informazione rilevante prima della scelta."),
                q("impressioni", "Ho seguito un'impressione maturata durante la scelta."),
                q("consigli", "Ho parlato di una scelta con qualcuno prima di concluderla."),
                q("rinvio", "Ho rinviato una scelta dopo aver considerato le alternative."),
                q("rapidita", "Ho deciso prima di esplorare tutte le opzioni disponibili."),
                q("analisi", "Ho considerato più di un'alternativa prima di scegliere."),
                q("impressioni", "Ho usato la sensazione che una scelta fosse adatta a me per orientarmi."),
                q("consigli", "Ho chiesto un consiglio per orientarmi tra alternative."),
                q("rinvio", "Ho atteso che una scadenza si avvicinasse prima di decidere."),
                q("rapidita", "Ho scelto rapidamente quando si è presentata un'opportunità.")));

        String limits = "Il questionario originale non è validato: aree, barre e soglie sono editoriali, non norme o misure di competenza. "
                + "Non esiste una modalità migliore in ogni situazione e il risultato non giudica le tue scelte. "
                + "Se decidere ti causa disagio persistente o interferisce con la vita, considera un confronto con uno psicologo indipendentemente dal profilo.";
        saveGlobal(id, "FEW", "Poche modalità decisionali esplorate sono riferite",
                "Negli ultimi tre mesi hai riferito poche occasioni delle cinque modalità esplorate. Questo può riflettere anche poche decisioni disponibili o situazioni diverse da quelle descritte.",
                "Osserva quali scelte hai effettivamente potuto fare nel periodo. Risposte basse non certificano facilità nel decidere né assenza di difficoltà circoscritte. Le modalità possono comparire in occasioni non rappresentate dagli item. " + limits);
        saveGlobal(id, "VARIED", "Modalità decisionali variabili nelle risposte",
                "Le cinque modalità compaiono con frequenze vicine o senza una prevalenza chiara secondo le soglie editoriali. Potresti usare approcci diversi secondo la scelta e il contesto.",
                "Guarda le aree nell'ordine proposto senza trasformare differenze piccole in una classifica. Tempo disponibile, posta in gioco e possibilità di consultare altri possono influire su ciò che fai. Nota quando una modalità ti aiuta e quando vorresti più margine. " + limits);
        saveGlobal(id, "ANALYSIS", "Modalità decisionali: esame delle alternative più riferito",
                "L'esame delle alternative emerge più delle altre modalità nelle risposte del periodo. Questo descrive la frequenza riferita, senza stabilire che le decisioni siano migliori.",
                "Raccogliere informazioni può essere utile quando sono disponibili e la scelta lo consente. Osserva se il tempo dedicato è proporzionato a ciò che conta per te. Una modalità più riferita non esclude l'uso delle altre in contesti specifici. " + limits);
        saveGlobal(id, "IMPRESSIONS", "Modalità decisionali: ascolto delle impressioni più riferito",
                "Le impressioni personali emergono più delle altre modalità nelle risposte del periodo. Questo non misura l'accuratezza delle intuizioni né la qualità delle decisioni.",
                "Un'impressione può riassumere esperienza precedente o reagire a una situazione nuova. Osserva quando ti offre un'indicazione utile e quando desideri verificare ulteriori informazioni. Le altre modalità restano possibili anche se qui compaiono meno. " + limits);
        saveGlobal(id, "ADVICE", "Modalità decisionali: consultazione di altre persone più riferita",
                "La consultazione di altre persone emerge più delle altre modalità nelle risposte del periodo. Chiedere pareri non indica di per sé dipendenza o mancanza di autonomia.",
                "Il valore di un consiglio dipende dalla persona, dalla scelta e dal margine che hai per decidere. Osserva quando ascoltare altri amplia le alternative e quando restringe il tuo spazio. Il risultato non dice chi abbia preso la decisione finale. " + limits);
        saveGlobal(id, "POSTPONEMENT", "Modalità decisionali: rinvio più riferito",
                "Il rinvio emerge più delle altre modalità nelle risposte del periodo. Non distingue da solo una pausa utile da una decisione resa difficile dalle circostanze.",
                "Attendere può offrire tempo per informazioni o diventare fonte di pressione quando una scadenza si avvicina. Osserva quali risorse mancavano nelle scelte rinviate e se il rinvio ha avuto conseguenze per te. Non attribuire una causa personale a partire da questa media. " + limits);
        saveGlobal(id, "SPEED", "Modalità decisionali: scelta rapida più riferita",
                "La scelta rapida emerge più delle altre modalità nelle risposte del periodo. Rapidità non equivale automaticamente a impulsività, efficacia o errore.",
                "Talvolta il tempo è poco e talvolta le opzioni sono familiari. Osserva se hai avuto spazio sufficiente per considerare ciò che contava nella scelta concreta. Questo profilo non giudica le conseguenze delle decisioni. " + limits);
        saveAreaInsights(id, "analisi", "Hai riferito poche occasioni di esame delle alternative.", "Hai riferito alcune occasioni di esame delle alternative.", "Hai riferito frequenti occasioni di esame delle alternative; non è una misura di qualità.");
        saveAreaInsights(id, "impressioni", "Hai riferito poche occasioni di ascolto delle impressioni.", "Hai riferito alcune occasioni di ascolto delle impressioni.", "Hai riferito frequenti occasioni di ascolto delle impressioni; non misura accuratezza.");
        saveAreaInsights(id, "consigli", "Hai riferito poche occasioni di consultazione di altre persone.", "Hai riferito alcune occasioni di consultazione di altre persone.", "Hai riferito frequenti occasioni di consultazione; non indica dipendenza.");
        saveAreaInsights(id, "rinvio", "Hai riferito poche occasioni di rinvio.", "Hai riferito alcune occasioni di rinvio.", "Hai riferito frequenti occasioni di rinvio; considera il contesto.");
        saveAreaInsights(id, "rapidita", "Hai riferito poche occasioni di scelta rapida.", "Hai riferito alcune occasioni di scelta rapida.", "Hai riferito frequenti occasioni di scelta rapida; non indica impulsività.");
    }

    private void seedFamilyCaregiverBurdenInformationTest() {
        String id = "carico-caregiver-familiare";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Carico del caregiver familiare: quanto spazio resta per me?",
                "Auto-osservazione informativa",
                "Esplora tempo, fatica fisica e spazio personale mentre assisti un familiare con demenza.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti che hanno assistito regolarmente un familiare con demenza a casa o nella comunità nelle ultime quattro settimane. Se assisti più persone, scegli un solo familiare per tutte le risposte. Le risposte descrivono le tue esperienze durante l'assistenza e non valutano la qualità della cura.",
                version, false, "Esperienze di carico nella cura familiare", "Risposte nell'area", true, 71)
                .withSeo("Carico del caregiver familiare: test informativo | Spazio Test",
                        "12 domande originali su tempo, fatica fisica e spazio personale per chi assiste un familiare con demenza.")
                .withResponseInstruction("Pensando alle ultime quattro settimane di assistenza allo stesso familiare con demenza, con quale frequenza ti è capitato?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "tempo", "Vincoli di tempo", 1);
        saveArea(id, "fatica", "Fatica fisica nella cura", 2);
        saveArea(id, "partecipazione", "Spazio per relazioni e interessi", 3);
        saveQuestions(id, List.of(
                q("tempo", "Ho dovuto programmare la giornata intorno agli orari dell'assistenza."),
                q("fatica", "Ho concluso un compito di assistenza sentendomi fisicamente affaticato."),
                q("partecipazione", "Ho rinunciato a un incontro con amici per un impegno di assistenza."),
                q("tempo", "Ho rimandato una commissione personale per occuparmi dell'assistenza."),
                q("fatica", "Ho avuto bisogno di una pausa fisica mentre prestavo assistenza."),
                q("partecipazione", "Ho interrotto un'attività che mi piaceva per occuparmi dell'assistenza."),
                q("tempo", "Ho dovuto accorciare un'uscita per rientrare a prestare assistenza."),
                q("fatica", "Ho sentito stanchezza fisica prima di riprendere un compito di assistenza."),
                q("partecipazione", "Ho partecipato meno a un gruppo che frequentavo per via dell'assistenza."),
                q("tempo", "Ho dovuto tenere libera una parte della giornata per eventuali necessità di assistenza."),
                q("fatica", "Ho sentito le braccia affaticate dopo un compito di assistenza."),
                q("partecipazione", "Ho messo da parte un interesse personale durante le settimane di assistenza.")));

        String limits = "Questo questionario originale non è validato. Le fasce sono editoriali e descrivono le risposte; non valutano salute, sicurezza, qualità della cura o gravità della demenza. Se la fatica persiste o hai bisogno di un cambio, puoi parlarne con il medico di famiglia, il centro per i disturbi cognitivi e le demenze (CDCD) o i servizi sociali locali, a qualsiasi livello del profilo. In caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le esperienze di carico nella cura familiare sono poco riferite",
                "Nelle ultime quattro settimane hai riportato esperienze poco frequenti nelle tre aree. Anche un singolo compito o un periodo breve possono aver richiesto molto.",
                "Considera quali aiuti o condizioni hanno alleggerito il periodo. Se un compito ti mette in difficoltà, puoi parlarne anche se tendenzialmente hai avuto margine. " + limits);
        saveGlobal(id, "MIXED", "Le esperienze di carico nella cura familiare variano tra le aree",
                "Le risposte mostrano almeno un'area nella fascia intermedia e nessuna nella fascia più alta. Le esigenze di assistenza e gli aiuti possono essere cambiati da una settimana all'altra.",
                "Nota in quali giorni hai avuto meno margine e quale compito o cambiamento ha coinciso con quel momento. Piccole differenze tra barre non indicano che un'area sia più importante di un'altra. " + limits);
        saveGlobal(id, "FOCUSED", "Le esperienze di carico nella cura familiare emergono soprattutto in un'area",
                "Una delle tre aree raccoglie risposte più frequenti, mentre le altre due restano in fasce più contenute. Nelle ultime quattro settimane il carico riferito si concentra soprattutto nelle esperienze di quell'area.",
                "Prendi un episodio concreto dall'area emersa e considera quale aiuto avrebbe fatto differenza in quel momento. Può trattarsi di un cambio, di un compito da condividere o di una possibilità di riposare. " + limits);
        saveGlobal(id, "BROAD", "Le esperienze di carico nella cura familiare emergono in più aree",
                "Almeno due delle tre aree raccolgono risposte più frequenti. La distribuzione descrive difficoltà riferite in aspetti diversi della vita quotidiana durante le ultime quattro settimane.",
                "Osserva se queste esperienze persistono e quali attività importanti stanno diventando difficili da mantenere. Annotare un compito da condividere e un bisogno da portare a un colloquio può aiutarti a rendere concreti i cambiamenti che desideri. " + limits);
        saveAreaInsights(id, "tempo",
                "Hai riferito pochi vincoli di tempo tra quelli esplorati. Una singola giornata impegnativa può comunque contare.",
                "Hai riferito alcuni vincoli di tempo legati alla cura. Osserva quali impegni lasciano meno margine.",
                "Hai riferito vincoli di tempo frequenti. Osserva quali compiti richiedono la tua presenza e quali potrebbero essere condivisi.");
        saveAreaInsights(id, "fatica",
                "Hai riferito poca fatica fisica nelle situazioni esplorate. Singoli compiti possono comunque richiedere aiuto.",
                "Hai riferito fatica fisica in alcune occasioni. Può essere utile annotare in quali momenti o compiti compare.",
                "Hai riferito fatica fisica frequente durante o dopo la cura. Puoi portare esempi concreti al medico o all'équipe che segue il familiare.");
        saveAreaInsights(id, "partecipazione",
                "Hai riferito poche rinunce tra quelle esplorate. Il margine per le attività personali può comunque variare.",
                "Hai riferito qualche rinuncia a incontri o interessi. Nota quali attività desideri poter riprendere.",
                "Hai riferito rinunce frequenti a incontri o interessi. La disponibilità di un cambio e l'accesso ai servizi possono influire sul margine di scelta.");
    }

    private void seedEmotionalSocialLonelinessInformationTest() {
        String id = "solitudine-emotiva-sociale";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);

        saveTest(new TestDefinitionEntity(id,
                "Solitudine emotiva e sociale: quale vicinanza mi manca?",
                "Auto-osservazione informativa",
                "Esplora la mancanza percepita di vicinanza affettiva, compagnia e appartenenza nelle ultime quattro settimane.",
                "4 min · 10 domande",
                "Questionario originale, informativo e non validato per adulti. Pensa alle esperienze delle ultime quattro settimane, anche se hai avuto molti contatti o hai scelto di trascorrere del tempo in solitudine. Il risultato riguarda quanto hai sentito mancare connessione, senza misurare il numero di persone nella rete o il sostegno disponibile.",
                version, false, "Esperienze di solitudine riferite", "Frequenza riferita nell'area", true, 72)
                .withSeo("Solitudine emotiva e sociale: test informativo | Spazio Test",
                        "10 domande originali su vicinanza affettiva e appartenenza desiderate. Risultati descrittivi non validati.")
                .withResponseInstruction("Pensando alle ultime quattro settimane, con quale frequenza ti è capitato quanto segue?")
                .withAnswerScale("FREQUENCY"));

        saveArea(id, "emotiva", "Solitudine emotiva", 1);
        saveArea(id, "sociale", "Solitudine sociale", 2);
        saveQuestions(id, List.of(
                q("emotiva", "Ho sentito la mancanza di un legame affettivo profondo."),
                q("sociale", "Ho sentito la mancanza di occasioni per stare in compagnia."),
                q("emotiva", "Ho desiderato più intimità emotiva nelle relazioni che per me contano."),
                q("sociale", "Ho vissuto con dispiacere la mancanza di un gruppo con cui condividere interessi."),
                q("emotiva", "Ho sentito una distanza affettiva maggiore di quella che avrei desiderato."),
                q("sociale", "Ho sentito il bisogno di più scambi informali nella vita quotidiana."),
                q("emotiva", "Ho avvertito la mancanza di momenti di complicità con qualcuno."),
                q("sociale", "Ho sentito la mancanza di occasioni per partecipare a una vita di gruppo."),
                q("emotiva", "Ho provato nostalgia per la vicinanza emotiva che desideravo condividere."),
                q("sociale", "Ho sentito la mancanza di un senso di appartenenza a una cerchia di persone.")));

        String limits = "Il questionario originale non è validato. Le fasce sono editoriali e si riferiscono alle risposte, senza valutare salute mentale, numero di contatti o valore personale. Lutto, cambiamenti, barriere e condizioni di vita possono incidere sul vissuto. Se la solitudine ti fa soffrire o limita la vita quotidiana, puoi parlarne con una persona fidata, il medico o uno psicologo a prescindere dal profilo. In caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le esperienze di solitudine sono poco riferite nelle due aree",
                "Nelle ultime quattro settimane hai riferito raramente la mancanza di vicinanza emotiva e sociale considerata dalle domande. Questo lascia spazio a singoli momenti di solitudine o esigenze particolari.",
                "Puoi osservare quali forme di relazione ti sono state sufficienti nel periodo. Anche se la maggior parte degli incontri ti soddisfa, un bisogno circoscritto può meritare attenzione. " + limits);
        saveGlobal(id, "MIXED", "Le esperienze di solitudine variano tra le due aree",
                "Almeno una delle due aree raccoglie risposte nella fascia intermedia e nessuna raggiunge la fascia editoriale più alta. Vicinanza affettiva e appartenenza sociale possono avere risposto in misura diversa ai tuoi desideri nel periodo.",
                "Osserva se il vissuto cambia secondo il luogo, il momento della giornata o le persone con cui entri in contatto. Piccole differenze tra barre non stabiliscono quale relazione dovresti cercare. " + limits);
        saveGlobal(id, "FOCUSED", "Le esperienze di solitudine emergono soprattutto in un'area",
                "Una delle due aree raccoglie risposte più frequenti nelle ultime quattro settimane, mentre l'altra rimane in una fascia più contenuta. Il profilo indica quale tipo di connessione hai sentito mancare più spesso nelle situazioni esplorate.",
                "Si può desiderare un rapporto più intimo pur avendo occasioni di partecipazione, oppure il contrario. Guarda quale area emerge e prova a individuare una situazione in cui avresti voluto un'esperienza diversa. " + limits);
        saveGlobal(id, "BROAD", "Le esperienze di solitudine emergono in entrambe le aree",
                "Nelle ultime quattro settimane hai riferito spesso una mancanza sia di vicinanza affettiva sia di compagnia e appartenenza. Entrambe le aree raggiungono la fascia editoriale più alta descrivendo aspetti distinti del tuo vissuto.",
                "Considera se la mancanza persiste e se ostacola attività importanti per te. Può essere utile distinguere il bisogno di una relazione più intima da quello di occasioni accessibili di partecipazione, anche quando i due bisogni si presentano insieme. " + limits);
        saveAreaInsights(id, "emotiva",
                "Hai riferito poche occasioni di mancanza affettiva tra quelle proposte. Possono comunque esserci momenti o relazioni in cui desideri più vicinanza.",
                "Hai riferito momenti di mancanza di intimità emotiva. Puoi osservare quali forme di vicinanza contano per te in questo periodo.",
                "Hai riferito spesso il desiderio di una vicinanza affettiva che sentivi mancare. Può essere utile riconoscere che tipo di legame desideri, nel rispetto delle tue possibilità e dei tuoi confini.");
        saveAreaInsights(id, "sociale",
                "Hai riferito poche occasioni di mancanza di compagnia e appartenenza. Il tempo trascorso da solo può essere una scelta soddisfacente.",
                "Hai riferito in alcuni momenti una distanza tra gli scambi sociali desiderati e quelli vissuti. Puoi riflettere sulle occasioni di partecipazione che ti interessano.",
                "Hai riferito spesso una mancanza di appartenenza o compagnia. Considera quali occasioni di incontro sono accessibili e quali ostacoli rendono difficile partecipare.");
    }

    private void seedWorkFamilyConflictInformationTest() {
        String id = "conflitto-lavoro-famiglia";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);
        saveTest(new TestDefinitionEntity(id,
                "Conflitto tra lavoro e famiglia: in quale direzione si crea più attrito?",
                "Auto-osservazione informativa",
                "Esplora la frequenza delle interferenze percepite tra lavoro retribuito e vita familiare nelle ultime quattro settimane.",
                "4 min · 10 domande",
                "Questionario originale, informativo e non validato per adulti che hanno lavorato e avuto impegni familiari nelle ultime quattro settimane. Considera i legami e le responsabilità familiari che fanno parte della tua vita, anche senza figli o convivenza. Se uno dei due ambiti non era presente nel periodo, il questionario non è adatto.",
                version, false, "Interferenze tra lavoro e famiglia riferite", "Frequenza riferita nell'area", true, 73)
                .withSeo("Conflitto tra lavoro e famiglia: test informativo | Spazio Test",
                        "10 domande originali sulle interferenze nelle due direzioni. Risultati descrittivi non validati.")
                .withResponseInstruction("Pensando alle ultime quattro settimane, con quale frequenza ti è capitato quanto segue?")
                .withAnswerScale("FREQUENCY"));
        saveArea(id, "lavoro-famiglia", "Interferenza del lavoro sulla famiglia", 1);
        saveArea(id, "famiglia-lavoro", "Interferenza della famiglia sul lavoro", 2);
        saveQuestions(id, List.of(
                q("lavoro-famiglia", "Ho dovuto spostare un impegno familiare per un impegno di lavoro."),
                q("famiglia-lavoro", "Ho dovuto spostare un impegno di lavoro per un impegno familiare."),
                q("lavoro-famiglia", "Ho avuto meno tempo per una responsabilità familiare a causa dell'orario di lavoro."),
                q("famiglia-lavoro", "Ho avuto meno tempo per una mansione lavorativa a causa di responsabilità familiari."),
                q("lavoro-famiglia", "Ho rinunciato a un momento familiare per completare un'attività di lavoro."),
                q("famiglia-lavoro", "Ho dovuto ridurre la mia disponibilità lavorativa per esigenze familiari."),
                q("lavoro-famiglia", "Ho avuto difficoltà a concentrarmi su un'attività familiare per pensieri legati al lavoro."),
                q("famiglia-lavoro", "Ho avuto difficoltà a concentrarmi sul lavoro per pensieri legati alla famiglia."),
                q("lavoro-famiglia", "Ho sentito che la stanchezza del lavoro limitava le mie attività familiari."),
                q("famiglia-lavoro", "Ho sentito che la stanchezza legata agli impegni familiari limitava le mie attività lavorative.")));
        String limits = "Il questionario originale non è validato. Le fasce sono editoriali e riguardano le risposte. Vincoli economici, orari, responsabilità di cura e accesso ai servizi possono influenzare le interferenze. Se le difficoltà persistono o incidono sul benessere, puoi confrontarti con il medico, uno psicologo o i servizi di supporto disponibili, indipendentemente dal profilo. In caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le interferenze tra lavoro e famiglia sono poco riferite",
                "Nelle ultime quattro settimane hai riferito poco frequentemente interferenze dal lavoro alla famiglia e nella direzione opposta. Anche con risposte contenute in entrambe le aree possono esserci singoli impegni difficili da conciliare.",
                "Osserva quali accordi, tempi e risorse hanno favorito la gestione degli impegni. Un episodio circoscritto può richiedere attenzione anche quando gli altri momenti sono stati gestibili. " + limits);
        saveGlobal(id, "MIXED", "Le interferenze tra lavoro e famiglia variano tra le aree",
                "Almeno una delle due direzioni raccoglie risposte nella fascia intermedia e nessuna raggiunge quella più alta. Nel periodo le richieste dei due ambiti possono essersi sovrapposte in modo variabile.",
                "Puoi ripensare ai giorni in cui il passaggio da un ambito all'altro ha richiesto più sforzo. Nota quali condizioni pratiche hanno accompagnato gli episodi, evitando di interpretare piccole differenze come una graduatoria. " + limits);
        saveGlobal(id, "FOCUSED", "Le interferenze tra lavoro e famiglia emergono soprattutto in un'area",
                "Una direzione raggiunge la fascia editoriale più alta e l'altra rimane in una fascia più contenuta. Le risposte descrivono una maggiore frequenza di interferenze nel verso indicato dall'area emergente.",
                "Individua quale ambito è stato limitato più spesso dalle richieste dell'altro e in quali circostanze. Puoi riflettere su margini di modifica degli orari, condivisione delle responsabilità o sostegno disponibile, tenendo conto delle possibilità reali. " + limits);
        saveGlobal(id, "BROAD", "Le interferenze tra lavoro e famiglia emergono in entrambe le aree",
                "Nelle ultime quattro settimane hai riferito frequenti interferenze sia del lavoro sulla famiglia sia della famiglia sul lavoro. Le due aree raggiungono entrambe la fascia editoriale più alta e descrivono esperienze distinte.",
                "Considera quanto a lungo si ripetono gli ostacoli e se incidono su attività importanti. Può essere utile riconoscere quali richieste sono modificabili e quali richiedono risorse o accordi più ampi. " + limits);
        saveAreaInsights(id, "lavoro-famiglia",
                "Hai riferito poche interferenze delle richieste lavorative sugli impegni familiari. Alcuni episodi possono comunque meritare attenzione.",
                "Hai riferito interferenze in alcuni momenti. Osserva gli orari, le transizioni e le occasioni familiari interessate.",
                "Hai riferito spesso che richieste o tensioni del lavoro hanno limitato attività familiari. Può essere utile esplorare il margine di modifica delle condizioni lavorative.");
        saveAreaInsights(id, "famiglia-lavoro",
                "Hai riferito poche interferenze degli impegni familiari sul lavoro. Possono comunque esserci richieste specifiche difficili da gestire.",
                "Hai riferito interferenze in alcune situazioni. Osserva le occasioni in cui le responsabilità familiari hanno richiesto di riorganizzare il lavoro.",
                "Hai riferito spesso che impegni o tensioni familiari hanno limitato attività lavorative. Considera le possibilità di condivisione delle responsabilità e di supporto pratico.");
    }

    private void seedPerceivedWorkJusticeInformationTest() {
        String id = "equita-percepita-lavoro";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);
        saveTest(new TestDefinitionEntity(id,
                "Equità percepita al lavoro: come vengono prese e comunicate le decisioni?",
                "Auto-osservazione informativa",
                "Esplora riscontri percepiti di equità nella distribuzione, nelle procedure, nelle interazioni e nelle informazioni.",
                "5 min · 16 domande",
                "Questionario originale, informativo e non validato per adulti che hanno lavorato in un'organizzazione nelle ultime quattro settimane. Se hai più impieghi, pensa sempre allo stesso contesto e rispondi se hai avuto occasioni di osservare gli aspetti esplorati. Il risultato riguarda i riscontri percepiti.",
                version, false, "Equità percepita al lavoro", "Riscontri riferiti nell'area", true, 74)
                .withSeo("Equità percepita al lavoro: test informativo | Spazio Test",
                        "16 domande originali su giustizia organizzativa percepita. Risultati descrittivi non validati.")
                .withResponseInstruction("Pensando alle ultime quattro settimane, con quale frequenza ti è capitato quanto segue?")
                .withAnswerScale("FREQUENCY"));
        saveArea(id, "distribuzione", "Equità nella distribuzione", 1);
        saveArea(id, "procedure", "Equità delle procedure", 2);
        saveArea(id, "rispetto", "Rispetto interpersonale", 3);
        saveArea(id, "informazioni", "Chiarezza delle informazioni", 4);
        saveQuestions(id, List.of(
                q("distribuzione", "Ho percepito una ripartizione sostenibile dei carichi tra persone con compiti comparabili."),
                q("procedure", "Ho avuto occasione di esprimere il mio punto di vista prima di una decisione che mi riguardava."),
                q("rispetto", "Mi sono sentito/a trattato/a con dignità nelle interazioni con chi decide sul mio lavoro."),
                q("informazioni", "Ho ricevuto spiegazioni comprensibili sulle decisioni che mi riguardavano."),
                q("distribuzione", "Ho considerato proporzionato il riconoscimento ricevuto per il mio contributo."),
                q("procedure", "Ho osservato criteri coerenti tra decisioni lavorative simili."),
                q("rispetto", "Ho percepito attenzione al mio punto di vista durante un disaccordo."),
                q("informazioni", "Ho ricevuto informazioni in tempo utile per organizzare il mio lavoro."),
                q("distribuzione", "Ho percepito che le risorse disponibili erano ripartite secondo le esigenze operative."),
                q("procedure", "Ho avuto modo di chiedere il riesame di una decisione lavorativa."),
                q("rispetto", "Ho ricevuto osservazioni sul lavoro espresse con rispetto."),
                q("informazioni", "Ho compreso i criteri comunicati per una scelta organizzativa."),
                q("distribuzione", "Ho ritenuto adeguata la distribuzione delle opportunità di sviluppo professionale."),
                q("procedure", "Ho percepito che le decisioni si basavano su informazioni pertinenti."),
                q("rispetto", "Ho percepito considerazione per i miei confini personali durante le interazioni lavorative."),
                q("informazioni", "Ho ricevuto chiarimenti pertinenti quando erano necessari.")));
        String limits = "Il questionario originale non è validato. Le fasce sono editoriali e si riferiscono a riscontri percepiti, senza accertare violazioni, discriminazione, intenzioni o responsabilità. Se una situazione ti preoccupa puoi cercare un confronto con una persona fidata, un rappresentante dei lavoratori o un professionista qualificato, nel rispetto della tua sicurezza. Se c'è pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "I riscontri di equità percepita al lavoro sono poco frequenti",
                "Nelle ultime quattro settimane le risposte indicano riscontri poco frequenti in tutte e quattro le aree considerate. Possono comunque esserci episodi o interlocutori con cui hai vissuto esperienze positive.",
                "Esplora separatamente le aree e ricorda quali occasioni hai avuto di osservare le decisioni. Una bassa frequenza può riflettere scarsa visibilità delle scelte oppure riscontri poco soddisfacenti. " + limits);
        saveGlobal(id, "MIXED", "I riscontri di equità percepita al lavoro sono variabili",
                "Almeno un'area raccoglie risposte nella fascia intermedia e nessuna raggiunge la fascia editoriale più alta. La distribuzione può rispecchiare differenze tra situazioni, interlocutori o tipi di decisione.",
                "Ripensa a episodi concreti in cui hai percepito criteri, rispetto o spiegazioni differenti. Le piccole differenze tra medie non permettono di stabilire una graduatoria delle aree. " + limits);
        saveGlobal(id, "FOCUSED", "I riscontri di equità percepita al lavoro emergono in alcune aree",
                "Una o due aree raccolgono risposte nella fascia editoriale più alta, mentre le altre mostrano riscontri più contenuti. Le risposte evidenziano aspetti specifici delle decisioni o della loro comunicazione.",
                "Identifica le esperienze nelle aree che emergono e considera se sono legate a particolari situazioni. Puoi osservare quali condizioni contribuiscono a rendere accessibili criteri e chiarimenti. " + limits);
        saveGlobal(id, "BROAD", "I riscontri di equità percepita al lavoro emergono in molte aree",
                "Almeno tre aree raccolgono risposte nella fascia editoriale più alta nelle ultime quattro settimane. Il profilo descrive riscontri frequenti in più aspetti delle decisioni, pur lasciando spazio a situazioni specifiche.",
                "Puoi considerare in quali condizioni queste esperienze si ripetono e quali risorse favoriscono la partecipazione. Se un episodio ti ha creato disagio è utile valutarlo nel suo contesto anche in presenza di molte risposte positive. " + limits);
        saveAreaInsights(id, "distribuzione",
                "Hai riferito pochi riscontri di adeguatezza nella ripartizione. Osserva i criteri e le occasioni effettive di confronto.",
                "Hai percepito riscontri di equità nella ripartizione in alcune situazioni. Puoi distinguere i carichi, i riconoscimenti e le opportunità.",
                "Hai riferito frequentemente riscontri positivi nella ripartizione. Considera quali condizioni e criteri hanno accompagnato queste esperienze.");
        saveAreaInsights(id, "procedure",
                "Hai riferito poche occasioni di osservare procedure eque. Può essere utile distinguere l'accesso ai criteri dalle modalità di decisione.",
                "Hai percepito alcuni riscontri di equità procedurale. Nota dove è stato possibile partecipare o chiedere riesame.",
                "Hai riferito frequenti riscontri di equità nelle procedure. Puoi osservare se sono ricorrenti in diverse decisioni.");
        saveAreaInsights(id, "rispetto",
                "Hai riferito pochi riscontri di rispetto nelle interazioni osservate. Anche un episodio specifico può meritare attenzione.",
                "Hai riconosciuto rispetto in alcune interazioni. Osserva i contesti e le persone coinvolte.",
                "Hai riconosciuto spesso rispetto nelle interazioni. Puoi riflettere su quali condizioni favoriscono questi scambi.");
        saveAreaInsights(id, "informazioni",
                "Hai riferito pochi riscontri di informazioni accessibili. Considera quali spiegazioni avevi occasione di ricevere.",
                "Hai ricevuto in alcuni momenti informazioni utili. Osserva dove avresti desiderato maggior chiarezza.",
                "Hai riferito spesso comunicazioni pertinenti e comprensibili. Nota quali modalità ti hanno consentito di orientarti nel lavoro.");
    }

    private void seedDailyBoredomInformationTest() {
        String id = "noia-attivita-quotidiane";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);
        saveTest(new TestDefinitionEntity(id,
                "Noia nelle attività quotidiane: quando faccio fatica a coinvolgermi?",
                "Auto-osservazione informativa",
                "Esplora la frequenza riferita di disinteresse, difficoltà di attenzione ed esperienza del tempo durante la noia.",
                "5 min · 12 domande",
                "Questionario originale, informativo e non validato per adulti sulle ultime due settimane. Pensa alle attività quotidiane e alle eventuali occasioni in cui ti sei annoiato/a; se non hai vissuto una delle esperienze, scegli Mai. Il risultato riguarda i vissuti recenti e le occasioni in cui si sono presentati.",
                version, false, "Frequenza riferita della noia", "Frequenza riferita nell'area", true, 75)
                .withSeo("Noia nelle attività quotidiane: test informativo | Spazio Test",
                        "12 domande originali su disinteresse, attenzione e tempo nella noia quotidiana. Risultati descrittivi non validati.")
                .withResponseInstruction("Pensando alle ultime due settimane, con quale frequenza ti è capitato quanto segue?")
                .withAnswerScale("FREQUENCY"));
        saveArea(id, "disinteresse", "Disinteresse e coinvolgimento", 1);
        saveArea(id, "attenzione", "Tenuta dell'attenzione nella noia", 2);
        saveArea(id, "tempo", "Il tempo durante la noia", 3);
        saveQuestions(id, List.of(
                q("disinteresse", "Ho provato noia mentre svolgevo un'attività che avrei voluto trovare interessante."),
                q("attenzione", "Durante un'attività noiosa la mia attenzione si è spostata su altro."),
                q("tempo", "Durante un'attività noiosa i minuti mi sono sembrati particolarmente lunghi."),
                q("disinteresse", "Durante un'attività noiosa ho desiderato occuparmi di qualcosa di diverso."),
                q("attenzione", "Ho faticato a seguire i passaggi di una mansione che mi annoiava."),
                q("tempo", "Quando mi sono annoiato/a ho controllato quanto tempo mancava alla fine dell'attività."),
                q("disinteresse", "Ho vissuto con disinteresse una parte delle mie occupazioni quotidiane."),
                q("attenzione", "Mentre mi annoiavo ho perso il filo di ciò che stavo facendo."),
                q("tempo", "Ho vissuto un'attesa noiosa come più lunga di quanto mi aspettassi."),
                q("disinteresse", "Ho avuto la sensazione che un'attività noiosa mi offrisse poco da scoprire."),
                q("attenzione", "Ho fatto fatica a riportare l'attenzione su un'attività che trovavo noiosa."),
                q("tempo", "Durante un'attività che mi annoiava ho desiderato che il tempo passasse più in fretta.")));
        String limits = "Il questionario originale non è validato. Le fasce sono editoriali e si riferiscono agli episodi ricordati, senza valutare motivazione generale, attenzione, umore o valore personale. Se la perdita di interesse si estende alle attività che prima ti davano piacere, oppure le difficoltà sono persistenti o limitano la vita quotidiana, puoi parlarne con il medico o uno psicologo indipendentemente dal profilo. In caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le esperienze di noia sono poco riferite",
                "Nelle ultime due settimane hai riferito raramente le esperienze di disinteresse, attenzione e tempo osservate dal questionario. Puoi comunque aver vissuto singoli momenti di noia o desiderato cambiare qualche attività.",
                "Osserva in quali situazioni hai avuto modo di occuparti di attività che ti interessavano. La frequenza contenuta può anche riflettere la possibilità di scegliere o variare le occupazioni. " + limits);
        saveGlobal(id, "MIXED", "Le esperienze di noia variano tra le aree",
                "Almeno un'area raccoglie risposte nella fascia intermedia e nessuna raggiunge la fascia editoriale più alta. La difficoltà di coinvolgimento può essersi presentata in modi diversi a seconda dell'attività o del momento.",
                "Puoi ripensare alle situazioni in cui hai desiderato dedicarti ad altro e ai contesti in cui sei riuscito a coinvolgerti. Piccole differenze tra barre non autorizzano a individuare la causa della noia. " + limits);
        saveGlobal(id, "FOCUSED", "Le esperienze di noia emergono soprattutto in un'area",
                "Una delle tre aree raccoglie risposte frequenti e le altre rimangono in fasce più contenute. Il risultato indica un aspetto della noia che hai riconosciuto più spesso nelle situazioni esplorate.",
                "Osserva se l'area emergente riguarda soprattutto le occasioni di interesse, il filo dell'attività o l'esperienza del tempo. Puoi considerare quali condizioni erano presenti e quale cambiamento sarebbe alla tua portata. " + limits);
        saveGlobal(id, "BROAD", "Le esperienze di noia emergono in più aree",
                "Nelle ultime due settimane almeno due aree raccolgono risposte nella fascia editoriale più alta. Hai riferito frequentemente diversi aspetti della noia durante le attività quotidiane, con possibili variazioni tra situazioni.",
                "Considera se gli episodi si ripetono in un contesto specifico o in attività differenti e quanto incidono sulla quotidianità. Orari, opportunità accessibili, richieste troppo ripetitive o troppo impegnative e stanchezza possono accompagnare questi vissuti. " + limits);
        saveAreaInsights(id, "disinteresse",
                "Hai riferito poche situazioni di disinteresse legate alla noia. Possono comunque esserci attività che vorresti rendere più coinvolgenti.",
                "In alcuni momenti hai riferito disinteresse durante le occupazioni quotidiane. Osserva i compiti e le possibilità di scelta in quelle situazioni.",
                "Hai riferito frequentemente disinteresse in attività noiose. Può essere utile riconoscere quali attività desideri e quali esigenze sono difficili da soddisfare nel contesto.");
        saveAreaInsights(id, "attenzione",
                "Hai riferito poche difficoltà a mantenere il filo durante attività noiose. Questo risultato riguarda le risposte riferite a quel contesto.",
                "In alcuni episodi di noia hai sperimentato difficoltà a mantenere l'attenzione. Puoi osservare il ruolo delle richieste dell'attività e delle pause.",
                "Hai riferito spesso difficoltà a mantenere o riportare l'attenzione durante attività noiose. Il risultato non valuta la capacità attentiva generale.");
        saveAreaInsights(id, "tempo",
                "Hai riferito poche esperienze di tempo dilatato o attesa della fine durante le attività noiose.",
                "Hai riferito in alcuni episodi un tempo che sembrava scorrere lentamente. Puoi osservare se ciò varia con le attività e le occasioni di attesa.",
                "Hai riferito spesso esperienze di tempo che sembra lungo o desiderio che l'attività finisca. Considera le condizioni dei momenti in cui ti sei annoiato/a.");
    }

    private void seedPersistentPainInterferenceInformationTest() {
        String id = "dolore-persistente-interferenza";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);
        saveTest(new TestDefinitionEntity(id,
                "Dolore persistente: quanto interferisce con la mia vita quotidiana?",
                "Auto-osservazione informativa",
                "Esplora la frequenza delle limitazioni riferite nelle attività quotidiane e nella partecipazione sociale.",
                "4 min · 10 domande",
                "Questionario originale, informativo e non validato per adulti con dolore fisico persistente o ricorrente da oltre tre mesi. Pensa agli ultimi sette giorni e alle attività per cui hai sperimentato un'interferenza; se l'episodio non è avvenuto, scegli Mai. Il risultato riguarda le limitazioni riferite e puoi parlarne con il medico indipendentemente dalle risposte.",
                version, false, "Interferenze del dolore riferite", "Frequenza riferita nell'area", true, 76)
                .withSeo("Dolore persistente: test informativo sull'interferenza | Spazio Test",
                        "10 domande originali sull'interferenza nelle attività quotidiane e nella partecipazione. Risultati descrittivi non validati.")
                .withResponseInstruction("Pensando agli ultimi sette giorni, con quale frequenza ti è capitato quanto segue?")
                .withAnswerScale("FREQUENCY"));
        saveArea(id, "attivita", "Attività e impegni quotidiani", 1);
        saveArea(id, "partecipazione", "Relazioni e partecipazione", 2);
        saveQuestions(id, List.of(
                q("attivita", "Ho dovuto interrompere un'attività quotidiana per il dolore."),
                q("partecipazione", "Ho rinunciato a un incontro a cui desideravo partecipare per il dolore."),
                q("attivita", "Ho impiegato più tempo del previsto in una faccenda quotidiana per il dolore."),
                q("partecipazione", "Ho interrotto un momento di svago condiviso a causa del dolore."),
                q("attivita", "Ho rimandato un'attività di cura personale per il dolore."),
                q("partecipazione", "Ho modificato un programma con altre persone per il dolore."),
                q("attivita", "Ho dovuto ridurre la durata di un impegno quotidiano per il dolore."),
                q("partecipazione", "Ho avuto difficoltà a seguire una conversazione per il dolore."),
                q("attivita", "Ho avuto bisogno di aiuto per completare un compito quotidiano a causa del dolore."),
                q("partecipazione", "Ho dovuto limitare il mio contributo a un'attività di gruppo per il dolore.")));
        String limits = "Il questionario originale non è validato e le fasce sono editoriali. Le risposte descrivono interferenze riferite, senza misurare intensità, causa o gravità clinica. Se hai dolore persistente o sintomi nuovi o cambiati, parlane con il medico indipendentemente dal risultato: può aiutarti a valutare eventuali percorsi nella rete di terapia del dolore. In caso di emergenza sanitaria in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le interferenze del dolore nella vita quotidiana sono poco riferite",
                "Negli ultimi sette giorni hai riferito raramente le limitazioni pratiche e sociali esplorate dalle due aree. Possono comunque esserci episodi dolorosi o attività particolari per cui desideri supporto.",
                "Considera quali condizioni, adattamenti e aiuti ti hanno consentito di svolgere attività importanti. La frequenza contenuta può anche riflettere poche occasioni di partecipazione, e non diminuisce la legittimità del dolore. " + limits);
        saveGlobal(id, "MIXED", "Le interferenze del dolore nella vita quotidiana variano tra le aree",
                "Almeno una delle due aree raccoglie risposte nella fascia intermedia e nessuna raggiunge quella più alta. Le limitazioni riferite possono essere diverse a seconda dell'impegno o delle condizioni in cui hai svolto le attività.",
                "Puoi ripensare alle attività per cui hai avuto bisogno di più tempo, di una pausa o di sostegno. Piccole differenze tra barre non stabiliscono quale difficoltà sia più importante per te. " + limits);
        saveGlobal(id, "FOCUSED", "Le interferenze del dolore nella vita quotidiana emergono soprattutto in un'area",
                "Una delle due aree raggiunge la fascia editoriale più alta e l'altra rimane in una fascia più contenuta. Le risposte indicano un ambito della vita in cui hai riferito limitazioni più frequentemente.",
                "Osserva se emergono attività pratiche oppure relazioni e partecipazione. Può essere utile individuare un bisogno concreto da discutere con chi ti assiste, tenendo conto delle possibilità e delle condizioni di accessibilità. " + limits);
        saveGlobal(id, "BROAD", "Le interferenze del dolore nella vita quotidiana emergono in entrambe le aree",
                "Negli ultimi sette giorni hai riferito frequentemente limitazioni nelle attività quotidiane e nella partecipazione sociale. Le due aree raggiungono la fascia editoriale più alta, descrivendo esperienze distinte.",
                "Considera quanto a lungo le limitazioni persistono e quali occasioni importanti ne risentono. Può essere utile condividere con il medico esempi concreti dei tuoi bisogni, incluse le risorse e gli adattamenti che utilizzi già. " + limits);
        saveAreaInsights(id, "attivita",
                "Hai riferito poche limitazioni nelle attività esplorate. Possono esserci bisogni specifici anche quando riesci a completare molti impegni.",
                "Hai riferito limitazioni in alcune attività quotidiane. Può essere utile riconoscere le situazioni in cui hai avuto bisogno di pause, tempo o aiuto.",
                "Hai riferito frequentemente limitazioni nelle attività pratiche. Puoi descrivere al medico quali compiti richiedono supporto o adattamenti, senza forzarti a svolgerli.");
        saveAreaInsights(id, "partecipazione",
                "Hai riferito poche limitazioni nella partecipazione sociale. Le occasioni disponibili e le preferenze personali possono influire sulle risposte.",
                "Hai riferito in alcuni momenti limitazioni negli incontri o nelle attività condivise. Osserva quali occasioni desidereresti rendere più accessibili.",
                "Hai riferito spesso limitazioni nei contatti e nelle attività condivise. Può essere utile discutere bisogni di supporto e accessibilità nel rispetto delle tue preferenze.");
    }

    private void seedClimateWorryInformationTest() {
        String id = "preoccupazione-clima";
        String version = "1.0";
        if (!requiresSeed(id, version)) return;
        removeTest(id);
        saveTest(new TestDefinitionEntity(id,
                "Preoccupazione per il clima: quanto spazio occupa nella mia giornata?",
                "Auto-osservazione informativa",
                "Esplora separatamente preoccupazioni sul cambiamento climatico e interferenze riferite nella quotidianità.",
                "4 min · 10 domande",
                "Questionario originale, informativo e non validato per adulti sulle ultime quattro settimane. Pensa alle preoccupazioni legate ai cambiamenti climatici e alle eventuali interferenze nelle tue attività; se non hai vissuto una delle esperienze, scegli Mai. Il risultato non giudica la correttezza della preoccupazione o l'impegno ambientale.",
                version, false, "Preoccupazioni climatiche e interferenze riferite", "Frequenza riferita nell'area", true, 77)
                .withSeo("Preoccupazione per il clima ed ecoansia: test informativo | Spazio Test",
                        "10 domande originali su preoccupazione climatica e interferenze quotidiane. Risultati descrittivi non validati.")
                .withResponseInstruction("Pensando alle ultime quattro settimane, con quale frequenza ti è capitato quanto segue?")
                .withAnswerScale("FREQUENCY"));
        saveArea(id, "preoccupazione", "Preoccupazioni sul clima", 1);
        saveArea(id, "interferenza", "Interferenza nella quotidianità", 2);
        saveQuestions(id, List.of(
                q("preoccupazione", "Ho provato preoccupazione per i cambiamenti climatici nella mia zona."),
                q("interferenza", "Ho faticato a riprendere un'attività dopo essermi soffermato/a su preoccupazioni climatiche."),
                q("preoccupazione", "Ho pensato con apprensione alle conseguenze del clima sulle persone vulnerabili."),
                q("interferenza", "Ho avuto difficoltà ad addormentarmi mentre ero preoccupato/a per il clima."),
                q("preoccupazione", "Mi sono preoccupato/a per il futuro degli ecosistemi a causa dei cambiamenti climatici."),
                q("interferenza", "Ho rimandato un impegno perché la preoccupazione per il clima mi occupava la mente."),
                q("preoccupazione", "Ho temuto che gli effetti del cambiamento climatico rendessero più difficili alcune condizioni di vita."),
                q("interferenza", "Ho faticato a godermi un momento di svago mentre pensavo ai cambiamenti climatici con preoccupazione."),
                q("preoccupazione", "Ho provato apprensione pensando alla possibilità di adattarsi ai cambiamenti climatici."),
                q("interferenza", "Ho perso il filo di una conversazione perché ero assorto/a in preoccupazioni sul clima.")));
        String limits = "Il questionario originale non è validato e le fasce sono editoriali. Le risposte descrivono preoccupazioni e interferenze riferite, senza misurare la correttezza delle emozioni, il rischio climatico personale o una condizione clinica. Se le preoccupazioni diventano difficili da gestire o interferiscono con la quotidianità, puoi parlarne con il medico o uno psicologo, indipendentemente dal profilo. In caso di pericolo immediato in Italia chiama il 112.";
        saveGlobal(id, "LOW", "Le preoccupazioni per il clima e le interferenze sono poco riferite",
                "Nelle ultime quattro settimane hai riferito raramente le esperienze di preoccupazione climatica e interferenza considerate. Questo lascia spazio a singoli momenti di apprensione o interesse per i problemi ambientali.",
                "Osserva se il vissuto cambia quando ricevi informazioni o incontri conseguenze concrete nel tuo contesto. Una frequenza contenuta non permette di dedurre la tua sensibilità verso il clima o il bisogno di supporto. " + limits);
        saveGlobal(id, "MIXED", "Le preoccupazioni per il clima e le interferenze variano tra le aree",
                "Almeno un'area raccoglie risposte nella fascia intermedia e nessuna raggiunge quella più alta. La frequenza delle preoccupazioni e quella delle interferenze possono variare in relazione a esperienze e condizioni differenti.",
                "Puoi ripensare ai contesti in cui le preoccupazioni emergono e ai momenti in cui riesci a continuare le attività. Piccole differenze tra barre non stabiliscono quale esperienza abbia maggiore importanza per te. " + limits);
        saveGlobal(id, "FOCUSED", "Le preoccupazioni per il clima o le interferenze emergono soprattutto in un'area",
                "Una delle due aree raggiunge la fascia editoriale più alta e l'altra rimane in una fascia più contenuta. Le risposte indicano che uno dei due aspetti è riferito più frequentemente nel periodo.",
                "Puoi sentirti spesso preoccupato/a per il clima mantenendo le attività quotidiane, oppure riferire momenti di interferenza anche con preoccupazioni meno diffuse. Osserva separatamente che cosa emerge dalle due aree e quali occasioni di sostegno sono disponibili. " + limits);
        saveGlobal(id, "BROAD", "Le preoccupazioni per il clima e le interferenze emergono in entrambe le aree",
                "Nelle ultime quattro settimane hai riferito spesso sia preoccupazioni climatiche sia interferenze nelle attività quotidiane. Entrambe le aree raggiungono la fascia editoriale più alta e descrivono vissuti distinti.",
                "Considera quanto si ripetono gli episodi e se incidono su sonno, impegni o momenti importanti. Puoi riflettere su quali informazioni, relazioni e condizioni ti aiutano a gestire queste esperienze, senza pretendere di risolvere da solo/a un problema collettivo. " + limits);
        saveAreaInsights(id, "preoccupazione",
                "Hai riferito poche preoccupazioni climatiche tra quelle esplorate. Il risultato non indica il tuo interesse o impegno per il clima.",
                "Hai riferito preoccupazioni climatiche in alcune occasioni. Puoi osservare quali aspetti del cambiamento climatico ti coinvolgono e quali informazioni ti sono utili.",
                "Hai riferito frequentemente preoccupazioni climatiche. Si può essere preoccupati per un problema reale anche mantenendo attività e relazioni: considera separatamente l'altra area.");
        saveAreaInsights(id, "interferenza",
                "Hai riferito poche interferenze delle preoccupazioni nelle attività considerate. Un episodio specifico può comunque meritare attenzione.",
                "Hai riferito interferenze in alcuni momenti. Può essere utile osservare quali attività ne risentono e quali risorse ti aiutano.",
                "Hai riferito frequentemente interferenze mentre eri preoccupato/a per il clima. Considera se persistono e in quali contesti compaiono, così da poter discutere eventuali bisogni di supporto.");
    }

    private void synchronizeEvidenceReferences() {
        syncReferences("preoccupazione-clima", List.of(
                ref("Psychometric properties of the Italian version of the climate change worry scale — Innocenti e colleghi (2022)", "https://doi.org/10.1016/j.joclim.2022.100140"),
                ref("A contribution to the validation of the Climate Change Anxiety Scale: evidence from the Italian context — Abate, Punzo e Velotti (2026)", "https://doi.org/10.1007/s10389-026-02841-w"),
                ref("Anxiety and climate change: a validation of the Climate Anxiety Scale in a German-speaking quota sample and an investigation of psychological correlates — Wullenkord e colleghi (2021)", "https://doi.org/10.1007/s10584-021-03234-6"),
                ref("Health, Wellbeing and the Changing Structure of Communities — IPCC, AR6 WGII (2022)", "https://www.ipcc.ch/report/ar6/wg2/chapter/chapter-7/")));

        syncReferences("dolore-persistente-interferenza", List.of(
                ref("Validazione della versione italiana del Brief Pain Inventory nei pazienti con dolore cronico — Bonezzi e colleghi (2002)", "https://pubmed.ncbi.nlm.nih.gov/12244292/"),
                ref("La rete di terapia del dolore — Ministero della Salute", "https://www.salute.gov.it/new/it/tema/cure-palliative-e-terapia-del-dolore/la-rete-di-terapia-del-dolore/"),
                ref("Calibration and Validation of the Dutch-Flemish PROMIS Pain Interference Item Bank in Patients with Chronic Pain — Crins e colleghi (2015)", "https://doi.org/10.1371/journal.pone.0134094"),
                ref("Development of a PROMIS item bank to measure pain interference — Amtmann e colleghi (2010)", "https://pmc.ncbi.nlm.nih.gov/articles/PMC2916053/"),
                ref("Chronic pain (primary and secondary) in over 16s — NICE NG193 (2021)", "https://www.nice.org.uk/guidance/ng193/chapter/Recommendations"),
                ref("Definitions of Chronic Pain Syndromes — IASP", "https://www.iasp-pain.org/advocacy/definitions-of-chronic-pain-syndromes/")));

        syncReferences("noia-attivita-quotidiane", List.of(
                ref("Validation of the Italian version of the Multidimensional State Boredom Scale (MSBS) — Craparo e colleghi (2017)", "https://www.clinicalneuropsychiatry.org/download/validation-of-the-italian-version-of-the-multidimensional-state-boredom-scale-msbs/"),
                ref("Validation of the Spanish version of the Multidimensional State Boredom Scale (MSBS) — Alda e colleghi (2015)", "https://doi.org/10.1186/s12955-015-0252-2"),
                ref("Development and validation of the multidimensional state boredom scale — Fahlman e colleghi (2013)", "https://pubmed.ncbi.nlm.nih.gov/21903683/"),
                ref("Boring thoughts and bored minds: The MAC model of boredom and cognitive engagement — Westgate e Wilson (2018)", "https://pubmed.ncbi.nlm.nih.gov/29963873/")));

        syncReferences("equita-percepita-lavoro", List.of(
                ref("Psychometric properties of the Italian version of Colquitt’s Organizational Justice Scale (OJS) — Spagnoli e colleghi (2017)", "https://doi.org/10.1108/IJOA-01-2017-1113"),
                ref("Organizational Justice and Health: A Survey in Hospital Workers — Magnavita e colleghi (2022)", "https://doi.org/10.3390/ijerph19159739"),
                ref("Test of the Construct and Criteria Validity of a German Measure of Organizational Justice — Streicher e colleghi (2008)", "https://doi.org/10.1027/1015-5759.24.2.131"),
                ref("Organizational justice research: A review, synthesis, and research agenda — Adamovic (2023)", "https://doi.org/10.1111/emre.12564")));

        syncReferences("conflitto-lavoro-famiglia", List.of(
                ref("Work–Family Conflict Scale: Psychometric Properties of the Italian Version — Loscalzo e colleghi (2019)", "https://doi.org/10.1177/2158244019861495"),
                ref("Antecedents and consequences of work-family conflict: a prospective cohort study — Jansen e colleghi (2003)", "https://pubmed.ncbi.nlm.nih.gov/12769054/"),
                ref("A meta-analysis of work-family conflict and various outcomes — Amstad e colleghi (2011)", "https://pubmed.ncbi.nlm.nih.gov/21280939/"),
                ref("European Working Conditions Telephone Survey — Eurofound (2021)", "https://www.eurofound.europa.eu/en/surveys-and-data/surveys/european-working-conditions-survey/ewcts-2021")));

        syncReferences("solitudine-emotiva-sociale", List.of(
                ref("The Relationship Between Loneliness and Psychological Adjustment: Validation of the Italian Version of the IPARLS — Senese e colleghi (2021)", "https://doi.org/10.3389/fpsyg.2021.655410"),
                ref("The De Jong Gierveld short scales for emotional and social loneliness — De Jong Gierveld e Van Tilburg (2010)", "https://doi.org/10.1007/s10433-010-0144-6"),
                ref("EU Loneliness Survey — Commissione europea, Joint Research Centre", "https://joint-research-centre.ec.europa.eu/scientific-activities/survey-methods-and-analysis-centre/loneliness/eu-loneliness-survey_en"),
                ref("From loneliness to social connection — WHO Commission on Social Connection (2025)", "https://www.who.int/groups/commission-on-social-connection/report")));
        syncReferences("carico-caregiver-familiare", List.of(
                ref("The Caregiver Burden Inventory in evaluating the burden of caregivers of elderly demented patients — Marvardi e colleghi (2005)", "https://pubmed.ncbi.nlm.nih.gov/15847122/"),
                ref("Diagnosi e trattamento di demenza e Mild Cognitive Impairment — SNLG ISS (2024)", "https://www.salute.gov.it/new/it/tema/demenze/linee-guida-sulla-diagnosi-e-trattamento-di-demenza-e-mild-cognitive-impairment/"),
                ref("Utilization of Formal and Informal Care by Community-Living People with Dementia — Chiatti e colleghi (2018)", "https://doi.org/10.3390/ijerph15122679"),
                ref("Dementia: assessment, management and support — NICE NG97 (2018)", "https://www.nice.org.uk/guidance/ng97/chapter/recommendations")));
        syncReferences("stili-decisionali", List.of(
                ref("Italian GDMS validation — Gambetti e colleghi", "https://doi.org/10.1016/j.paid.2007.10.017"),
                ref("Italian adolescent GDMS-R study — Baiocco e colleghi", "https://iris.uniroma1.it/handle/11573/143461"),
                ref("Spanish GDMS validation — Alacreu-Crespo e colleghi", "https://doi.org/10.1017/S1930297500005453"),
                ref("Original GDMS development — Scott e Bruce", "https://doi.org/10.1177/0013164495055005017"),
                ref("Italian decision process pilot study — Crivelli e colleghi", "https://doi.org/10.3390/brainsci14070734")));
        syncReferences("confronto-sociale", List.of(
                ref("Italian data in cross-cultural social comparison study — Grönroos e colleghi", "https://doi.org/10.1016/j.actpsy.2026.107491"),
                ref("German INCOM study — Schneider e Schupp", "https://doi.org/10.1007/s11205-012-0227-1"),
                ref("Social comparison orientation — Gibbons e Buunk", "https://pubmed.ncbi.nlm.nih.gov/9972558/"),
                ref("Theory of social comparison processes — Festinger", "https://doi.org/10.1177/001872675400700202"),
                ref("Upward social comparison on social media meta-analysis — McComb, Vanman e Tobin", "https://doi.org/10.1080/15213269.2023.2180647")));
        syncReferences("rapporto-rabbia", List.of(
                ref("Italian Inside the Anger study — Manfredi e colleghi", "https://doi.org/10.1186/s12888-025-07465-0"),
                ref("Dutch STAXI-2 validation — Lievaart, Franken e Hovens", "https://doi.org/10.1002/jclp.22253"),
                ref("Anger and emotion regulation meta-analysis — Pop e colleghi", "https://pubmed.ncbi.nlm.nih.gov/40011764/"),
                ref("Emotion regulation and aggression meta-analysis — Smith e colleghi", "https://doi.org/10.1002/ab.70055"),
                ref("Anger management — Healthdirect Australia", "https://www.healthdirect.gov.au/treatments-and-self-care/anger-management")));
        syncReferences("sonno-riposo", List.of(
                ref("Italian adult sleep survey — Varghese e colleghi", "https://doi.org/10.1038/s41598-020-72612-4"),
                ref("Italian PSQI validation — Curcio e colleghi", "https://pubmed.ncbi.nlm.nih.gov/22526760/"),
                ref("Italian Sleep Condition Indicator validation — Palagini e colleghi", "https://pubmed.ncbi.nlm.nih.gov/26344179/"),
                ref("Italian shift work and sleep study — Lotti e colleghi", "https://doi.org/10.1007/s00394-025-03600-5"),
                ref("Catalan multidimensional sleep survey — Dalmases e colleghi", "https://doi.org/10.1371/journal.pone.0194495"),
                ref("Sleep health conceptual model — Buysse", "https://doi.org/10.5665/sleep.3298"),
                ref("European Insomnia Guideline — Riemann e colleghi", "https://doi.org/10.1111/jsr.14035"),
                ref("Sleep apnea symptoms — NHLBI", "https://www.nhlbi.nih.gov/health/sleep-apnea/symptoms")));
        syncReferences("stress-percepito", List.of(
                ref("Italian Perceived Stress Scale validation in precarious workers — Mondo, Sechi e Cabras", "https://doi.org/10.1007/s12144-019-0132-8"),
                ref("Italian PSS-10 study in teachers — Messineo e Tosto", "https://doi.org/10.3389/fpsyg.2023.1330789"),
                ref("French Perceived Stress Scale study — Lesage, Berjot e Deschamps", "https://pubmed.ncbi.nlm.nih.gov/22528542/"),
                ref("Original Perceived Stress Scale — Cohen, Kamarck e Mermelstein", "https://pubmed.ncbi.nlm.nih.gov/6668417/"),
                ref("PSS systematic review and meta-analytic factor analysis — Yılmaz Koğar e Koğar", "https://doi.org/10.1002/smi.3285"),
                ref("Stress measurement best practices — Crosswell e Lockwood", "https://doi.org/10.1177/2055102920933072"),
                ref("Burn-out classification — World Health Organization", "https://www.who.int/standards/classifications/frequently-asked-questions/burn-out-an-occupational-phenomenon")));
        syncReferences("recupero-dopo-lavoro", List.of(
                ref("Italian work-family recovery study — Molino e colleghi", "https://doi.org/10.1108/CDI-01-2015-0011"),
                ref("Italian banking recovery study — Giorgi e colleghi", "https://doi.org/10.13075/ijomeh.1896.01333"),
                ref("French Recovery Experience Questionnaire validation — Le Moal e colleghi", "https://doi.org/10.3389/fpsyg.2024.1466905"),
                ref("Lithuanian Recovery Experience Questionnaire validation — Kazlauskas e colleghi", "https://doi.org/10.3390/ijerph20032734"),
                ref("Original Recovery Experience Questionnaire — Sonnentag e Fritz", "https://doi.org/10.1037/1076-8998.12.3.204"),
                ref("Recovery from work-related effort meta-analysis — Bennett e colleghi", "https://doi.org/10.1002/job.2217"),
                ref("Recovery experiences and outcomes meta-analysis — Headrick e colleghi", "https://doi.org/10.1007/s10869-022-09821-3"),
                ref("Detachment meta-analysis — Wendsche e Lohmann-Haislah", "https://pubmed.ncbi.nlm.nih.gov/28133454/")));
        syncReferences("coinvolgimento-lavoro", List.of(
                ref("Italian UWES-9 validation — Balducci, Fraccaroli e Schaufeli", "https://doi.org/10.1027/1015-5759/a000020"),
                ref("Italian and Canadian work engagement study — Lo Presti e colleghi", "https://doi.org/10.1285/i20705948v13n3p589"),
                ref("Cross-national UWES-9 study — Schaufeli e colleghi", "https://doi.org/10.1177/0013164405282471"),
                ref("Work engagement review — Hakanen e Kaltiainen", "https://doi.org/10.1146/annurev-orgpsych-020924-064233"),
                ref("Workaholism and engagement — van Beek e colleghi", "https://doi.org/10.1037/a0024392"),
                ref("Job demands and resources meta-analysis — Crawford e colleghi", "https://pubmed.ncbi.nlm.nih.gov/20836586/"),
                ref("Flow inventory — Bakker", "https://doi.org/10.1016/j.jvb.2007.11.007"),
                ref("Burn-out classification — World Health Organization", "https://www.who.int/standards/classifications/frequently-asked-questions/burn-out-an-occupational-phenomenon")));
        syncReferences("motivazione-personale", List.of(
                ref("Italian BREQ-3 validation — Cavicchiolo e colleghi", "https://doi.org/10.3390/ijerph19041937"),
                ref("Autonomous and controlled goal motivation — Koestner e colleghi", "https://doi.org/10.1111/j.1467-6494.2008.00519.x"),
                ref("Self-concordance model — Sheldon e Elliot", "https://pubmed.ncbi.nlm.nih.gov/10101878/"),
                ref("Goal motives systematic review — Sezer e colleghi", "https://doi.org/10.1037/mot0000366"),
                ref("Origins of self-concordant goals — Milyavskaya e colleghi", "https://doi.org/10.1177/0146167214524445")));
        syncReferences("apprezzamento-corpo", List.of(
                ref("Italian BAS-2 validation — Casale e colleghi", "https://doi.org/10.1016/j.bodyim.2021.01.005"),
                ref("Italian Functionality Appreciation Scale — Cerea e colleghi", "https://doi.org/10.1016/j.bodyim.2021.04.007"),
                ref("BAS-2 cross-national invariance — Swami e colleghi", "https://doi.org/10.1016/j.bodyim.2023.07.010"),
                ref("BAS-2 original development — Tylka e Wood-Barcalow", "https://doi.org/10.1016/j.bodyim.2014.09.006"),
                ref("Body appreciation systematic review — Linardon e colleghi", "https://doi.org/10.1016/j.bodyim.2022.07.003"),
                ref("Positive body image in spinal cord injury — Bailey e colleghi", "https://doi.org/10.1016/j.bodyim.2015.04.010")));
        syncReferences("supporto-sociale-percepito", List.of(
                ref("Italian ISEL validation — Moretti e colleghi", "https://doi.org/10.1482/38446"),
                ref("Italian MSPSS in chronic disease — De Maria e colleghi", "https://doi.org/10.4415/ANN_18_04_07"),
                ref("MSPSS cross-cultural systematic review — Dambi e colleghi", "https://doi.org/10.1186/s12955-018-0912-0"),
                ref("OECD social connectedness measurement — OECD", "https://www.oecd.org/content/dam/oecd/en/publications/reports/2024/09/measuring-social-connectedness-in-oecd-countries_02a04f4b/f758bd20-en.pdf"),
                ref("Perceived and received support meta-analysis — Haber e colleghi", "https://doi.org/10.1007/s10464-007-9100-9")));
        syncReferences("flessibilita-psicologica", List.of(
                ref("Italian MPFI validation — Landi e colleghi", "https://doi.org/10.1016/j.jcbs.2021.05.007"),
                ref("Italian MPFI-24 validation — Landi e colleghi", "https://doi.org/10.3390/bs16040510"),
                ref("French and English MPFI-24 validation — Grégoire e colleghi", "https://doi.org/10.1016/j.jcbs.2020.06.004"),
                ref("Psychological inflexibility measure comparison — Ong e colleghi", "https://doi.org/10.1016/j.jcbs.2020.08.007")));
        syncReferences("presenza-mentale", List.of(
                ref("Italian MAAS adaptation — Veneziani e Voci", "https://doi.org/10.1007/s12671-013-0270-2"),
                ref("Italian FFMQ validation — Giovannini e colleghi", "https://doi.org/10.1007/s10862-013-9403-0"),
                ref("Spanish MAAS Rasch validity — Buz e colleghi", "https://doi.org/10.1177/10731911211018855"),
                ref("Mindfulness self-report systematic review — Chems-Maarif e colleghi", "https://doi.org/10.1016/j.cpr.2026.102719")));
        syncReferences("esperienze-flow", List.of(
                ref("Italian DFS-2 validation — Riva e colleghi", "https://doi.org/10.1371/journal.pone.0182201"),
                ref("Polish PFS adaptation — Wojtasiński e colleghi", "https://doi.org/10.1371/journal.pone.0335907"),
                ref("European flow theory analysis — Farrokh e colleghi", "https://doi.org/10.1177/09593543241237492"),
                ref("Psychological Flow Scale development — Norsworthy e colleghi", "https://doi.org/10.1007/s41042-023-00092-8")));
        syncReferences("curiosita-esplorazione", List.of(
                ref("Italian VR curiosity pilot — Eliasson e colleghi", "https://doi.org/10.2196/80120"),
                ref("Spanish CEI-II network revalidation — Navas-León e colleghi", "https://doi.org/10.3389/fpsyg.2025.1514959"),
                ref("Germany and UK 5DCR adaptation — Grüning e Lechner", "https://doi.org/10.1080/00223891.2022.2057318"),
                ref("Original Curiosity and Exploration Inventory-II — Kashdan e colleghi", "https://doi.org/10.1016/j.jrp.2009.04.011")));
        syncReferences("significato-vita", List.of(
                ref("Italian Meaning in Life Questionnaire — Negri, Bassi e Delle Fave", "https://doi.org/10.1177/0033294118821302"),
                ref("MLQ invariance across 17 countries — Schutte e colleghi", "https://doi.org/10.1007/s11482-023-10150-7"),
                ref("The Meaning in Life Questionnaire — Steger e colleghi", "https://doi.org/10.1037/0022-0167.53.1.80"),
                ref("Coherence, purpose and significance — Martela e Steger", "https://doi.org/10.1080/17439760.2015.1137623")));
        syncReferences("assaporare-momenti-positivi", List.of(
                ref("Italian savoring intervention — Villani e colleghi", "https://doi.org/10.1186/s40359-023-01225-z"),
                ref("Italian SBI preprint — Pancini e colleghi", "https://doi.org/10.21203/rs.3.rs-8871514/v1"),
                ref("French SBI factor analysis — Golay e colleghi", "https://doi.org/10.3389/fpsyg.2018.00181"),
                ref("Original Savoring Beliefs Inventory — Bryant", "https://doi.org/10.1080/0963823031000103489")));
        syncReferences("gratitudine", List.of(
                ref("Italian GRAT validation — Di Fabio", "https://doi.org/10.14605/CS921617"),
                ref("Italian GQ-6 study — Di Fabio", "https://doi.org/10.14605/CS1522206"),
                ref("Italian GQ-6 translation and validation — Caputo", "https://doi.org/10.5502/ijw.v6i2.492"),
                ref("Dutch GQ-6 and SGRAT comparison — Jans-Beken e colleghi", "https://doi.org/10.5334/pb.bd"),
                ref("The grateful disposition — McCullough, Emmons e Tsang", "https://pubmed.ncbi.nlm.nih.gov/11811629/")));
        syncReferences("ottimismo", List.of(
                ref("Italian bidimensional LOT-R — Tommasi e Sartori", "https://doi.org/10.14605/CS1722402"),
                ref("LOT-R item analysis in Italian adults — Steca e colleghi", "https://pubmed.ncbi.nlm.nih.gov/25078402/"),
                ref("German population LOT-R study — Glaesmer e colleghi", "https://pubmed.ncbi.nlm.nih.gov/22106985/"),
                ref("Original Life Orientation Test-Revised — Scheier, Carver e Bridges", "https://pubmed.ncbi.nlm.nih.gov/7815302/")));
        syncReferences("speranza-obiettivi", List.of(
                ref("Hope Theory and Adult Hope Scale — Snyder e colleghi", "https://pubmed.ncbi.nlm.nih.gov/2037968/"),
                ref("Career adaptability and hope in Italian adults — Di Maggio e colleghi", "https://doi.org/10.1007/s10902-021-00405-1"),
                ref("Italian Perceived Hope Scale — Regnoli e colleghi", "https://doi.org/10.1007/s12144-025-08801-z"),
                ref("Interdisciplinary systematic review of hope — Pleeging e colleghi", "https://doi.org/10.1007/s11482-021-09967-x")));
        syncReferences("autoefficacia-percepita", List.of(
                ref("Italian New General Self-Efficacy Scale — Rossi e colleghi", "https://doi.org/10.3390/jcm14061988"),
                ref("General Self-Efficacy Scale: multicultural validation — Luszczynska, Scholz e Schwarzer", "https://doi.org/10.3200/JRLP.139.5.439-457"),
                ref("Guide for Constructing Self-Efficacy Scales — Bandura", "https://www.emerald.com/books/edited-volume/18068/chapter-abstract/101339715/Guide-for-Constructing-Self-Efficacy-Scales"),
                ref("Italian adaptation of the General Self-Efficacy Scale — Sibilia, Schwarzer e Jerusalem", "https://userpage.fu-berlin.de/~health/italian.htm")));
        syncReferences("camaleonte-sociale", List.of(
                ref("Italian standardization of the Self Monitoring Scale — Delle Grazie", "https://doi.org/10.1482/26764"),
                ref("Autistic camouflaging systematic review — Cook e colleghi", "https://doi.org/10.1016/j.cpr.2021.102080"),
                ref("Revision of the self-monitoring scale — Lennox e Wolfe", "https://doi.org/10.1037/0022-3514.46.6.1349"),
                ref("Self-monitoring of expressive behavior — Snyder", "https://doi.org/10.1037/h0037039")));
        syncReferences("bisogno-controllo", List.of(
                ref("Italian Beliefs About Losing Control Inventory — Pardini e colleghi", "https://doi.org/10.1371/journal.pmen.0000325"),
                ref("Need for Controllability and Predictability questionnaire — Ramakers e colleghi", "https://doi.org/10.5114/hpr/195733"),
                ref("The desirability of control — Burger e Cooper", "https://doi.org/10.1007/BF00994052"),
                ref("A guide to constructs of control — Skinner", "https://pubmed.ncbi.nlm.nih.gov/8831161/")));
        syncReferences("dismorfofobia", List.of(
                ref("Italian Body Image Concern Inventory — Luca e colleghi", "https://doi.org/10.1016/j.bodyim.2011.04.007"),
                ref("Italian Questionario sul Dismorfismo Corporeo — Cerea e colleghi", "https://doi.org/10.24193/jebp.2017.1.4"),
                ref("NICE OCD and BDD guideline CG31", "https://www.nice.org.uk/guidance/cg31/chapter/Recommendations"),
                ref("COSMIN review of BDD self-report measures — Hogg e colleghi", "https://doi.org/10.1016/j.jocrd.2026.101000"),
                ref("Muscle dysmorphia systematic review — Cooper e colleghi", "https://doi.org/10.1002/eat.23349"),
                ref("BDD treatment consensus — Fineberg e colleghi", "https://doi.org/10.1097/YIC.0000000000000342"),
                ref("WHO ICD-11 clinical descriptions", "https://www.who.int/publications/i/item/9789240077263")));
        syncReferences("ruminazione-mentale", List.of(
                ref("Italian Ruminative Responses Scale — Palmieri, Gasparre e Lanciano", "https://doi.org/10.1285/i17201632vXn17p15"),
                ref("Italian repetitive negative thinking — Ghezzi e colleghi", "https://doi.org/10.1007/s41811-023-00162-4"),
                ref("Belgian RRS factor structure — Griffith e Raes", "https://doi.org/10.1027/1015-5759/a000231"),
                ref("Perseverative Thinking Questionnaire — Ehring e colleghi", "https://doi.org/10.1016/j.jbtep.2010.12.003"),
                ref("Constructive and unconstructive thought — Watkins", "https://doi.org/10.1037/0033-2909.134.2.163"),
                ref("Rethinking Rumination — Nolen-Hoeksema e colleghi", "https://doi.org/10.1111/j.1745-6924.2008.00088.x"),
                ref("Worry and rumination distinction — Hoyer e colleghi", "https://doi.org/10.3205/psm000062")));
        syncReferences("autocompassione", List.of(
                ref("Italian Self-Compassion Scale — Veneziani, Fuochi e Voci", "https://doi.org/10.1016/j.paid.2017.06.028"),
                ref("Italian SCS-SF — Fuochi, Voci e Moè", "https://doi.org/10.1007/s12671-025-02516-9"),
                ref("Self-Compassion Scale Short Form — Raes e colleghi", "https://doi.org/10.1002/cpp.702"),
                ref("Development of the Self-Compassion Scale — Neff", "https://doi.org/10.1080/15298860309027"),
                ref("Self-compassion and self-improvement motivation — Breines e Chen", "https://doi.org/10.1177/0146167212445599")));
        syncReferences("introversione-estroversione", List.of(
                ref("Italian BFI-2-R — Burro, Bianchi e Raccanello", "https://doi.org/10.1007/s12144-025-07584-7"),
                ref("French BFI-2-Fr — Lignier e colleghi", "https://doi.org/10.1007/s12144-022-03648-0"),
                ref("The next Big Five Inventory — Soto e John", "https://doi.org/10.1037/pspp0000096"),
                ref("Individual Differences in Preference for Solitude — Burger", "https://doi.org/10.1006/jrpe.1995.1005"),
                ref("Social anxiety disorder: recognition, assessment and treatment — NICE CG159", "https://www.nice.org.uk/guidance/cg159/chapter/recommendations")));
        syncReferences("empatia-percepita", List.of(
                ref("Italian Empathy Quotient 15-item — Senese e colleghi", "https://doi.org/10.1027/1015-5759/a000348"),
                ref("Italian Brief Interpersonal Reactivity Index — Diotaiuti e colleghi", "https://doi.org/10.3389/fpsyg.2021.773363"),
                ref("Empathy assessment instruments — de Lima e Osório", "https://doi.org/10.3389/fpsyg.2021.781346"),
                ref("Self-report cognitive empathy and task performance — Murphy e Lilienfeld", "https://doi.org/10.1037/pas0000732"),
                ref("Measuring empathy across the adult lifespan — Grainger e colleghi", "https://doi.org/10.1177/10731911221127902"),
                ref("Empathy and prosocial behavior — Davis", "https://doi.org/10.1093/oxfordhb/9780195399813.013.026")));
        syncReferences("burnout-percepito", List.of(
                ref("Burn-out an occupational phenomenon — OMS", "https://www.who.int/standards/classifications/frequently-asked-questions/burn-out-an-occupational-phenomenon"),
                ref("Italian Burnout Assessment Tool — Consiglio, Mazzetti e Schaufeli", "https://doi.org/10.3390/ijerph18189469"),
                ref("Harmonized definition of occupational burnout — Guseva Canu e colleghi", "https://doi.org/10.5271/sjweh.3935"),
                ref("Burnout, depression and anxiety — Koutsimani e colleghi", "https://doi.org/10.3389/fpsyg.2019.00284"),
                ref("Work environment and burnout symptoms — Aronsson e colleghi", "https://doi.org/10.1186/s12889-017-4153-7")));
        syncReferences("tratti-autistici-adulti", List.of(
                ref("Clinical testing and diagnosis for autism spectrum disorder — CDC", "https://www.cdc.gov/autism/hcp/diagnosis/index.html"),
                ref("Autism spectrum disorder in adults: diagnosis and management — NICE CG142", "https://www.nice.org.uk/guidance/cg142/chapter/Recommendations"),
                ref("Diagnosi e trattamento del disturbo dello spettro autistico negli adulti — ISS/SNLG", "https://www.iss.it/documents/20126/8968214/Linea_Guida_ASD_adulti.pdf/b15434a0-3bcd-60c0-46b2-e5b34dc170bd?t=1691389267884")));
        syncReferences("tratti-adhd-adulti", List.of(
                ref("Attention deficit hyperactivity disorder: diagnosis and management — NICE NG87", "https://www.nice.org.uk/guidance/ng87/chapter/recommendations"),
                ref("ADHD in adults — NHS", "https://www.nhs.uk/conditions/adhd-adults/"),
                ref("Validity of the Italian Version of DIVA-5 — Di Lorenzo e colleghi", "https://pubmed.ncbi.nlm.nih.gov/39942433/")));
        syncReferences("tratti-ossessivo-compulsivi", List.of(
                ref("Obsessive compulsive disorder (OCD): symptoms — NHS", "https://www.nhs.uk/mental-health/conditions/obsessive-compulsive-disorder-ocd/symptoms/"),
                ref("Obsessive-Compulsive Disorder — NIMH", "https://www.nimh.nih.gov/health/publications/obsessive-compulsive-disorder-when-unwanted-thoughts-or-repetitive-behaviors-take-over"),
                ref("The Italian version of the Obsessive Compulsive Inventory — Sica e colleghi", "https://pubmed.ncbi.nlm.nih.gov/18701254/")));
        syncReferences("autostima", List.of(
                ref("Rosenberg Self-Esteem Scale — University of Maryland", "https://socy.umd.edu/about-us/rosenberg-self-esteem-scale"),
                ref("The Development of Self-Esteem — Orth e Robins", "https://doi.org/10.1177/0963721414547414"),
                ref("On the factor structure of the Rosenberg Self-Esteem Scale — Alessandri e colleghi", "https://pubmed.ncbi.nlm.nih.gov/25580614/")));
        syncReferences("dipendenza-affettiva", List.of(
                ref("I disturbi da addiction nelle dipendenze non legate a sostanze — Ministero della Salute", "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_3313_allegato.pdf"),
                ref("Conceptualizing love addiction within the attachment perspective", "https://pmc.ncbi.nlm.nih.gov/articles/PMC12284683/"),
                ref("Problematic Love Behaviors: systematic review and meta-analysis — Cavalli e colleghi", "https://pubmed.ncbi.nlm.nih.gov/42029817/")));
        syncReferences("assertivita", List.of(
                ref("A 30-Item Schedule for Assessing Assertive Behavior — Rathus", "https://doi.org/10.1016/S0005-7894(73)80120-0"),
                ref("Normative studies with the Scale for Interpersonal Behaviour — Arrindell e colleghi", "https://doi.org/10.1016/S0191-8869(98)00252-9"),
                ref("Cross-cultural validity of the Scale for Interpersonal Behavior — Nota e colleghi", "https://pubmed.ncbi.nlm.nih.gov/21721362/")));
        syncReferences("intelligenza-emotiva", List.of(
                ref("The Ability Model of Emotional Intelligence: Principles and Updates", "https://doi.org/10.1177/1754073916639667"),
                ref("Emotional Intelligence: New Ability or Eclectic Traits?", "https://doi.org/10.1037/0003-066X.63.6.503"),
                ref("Construct validity of the Italian MSCEIT v2.0 — Curci e colleghi", "https://pubmed.ncbi.nlm.nih.gov/23536991/")));
        syncReferences("perfezionismo", List.of(
                ref("The dimensions of perfectionism — Frost e colleghi", "https://doi.org/10.1007/BF01172967"),
                ref("Perfectionism in the self and social contexts — Hewitt e Flett", "https://pubmed.ncbi.nlm.nih.gov/2027080/"),
                ref("Short Forms of the Multidimensional Perfectionism Scale in Italian samples — Lombardo e colleghi", "https://pubmed.ncbi.nlm.nih.gov/33835908/")));
        syncReferences("ansia-sociale", List.of(
                ref("Social Anxiety Disorder: More Than Just Shyness — NIMH", "https://www.nimh.nih.gov/health/publications/social-anxiety-disorder-more-than-just-shyness"),
                ref("Social anxiety disorder: assessment and diagnosis for adults — NICE CG159", "https://www.nice.org.uk/guidance/cg159/ifp/chapter/assessment-and-diagnosis-for-adults"),
                ref("Psychometric properties of the Italian Social Phobia Inventory — Gori e colleghi", "https://www.clinicalneuropsychiatry.org/download/assessing-social-anxiety-disorder-psychometric-properties-of-the-italian-social-phobia-inventory-i-spin/")));
        syncReferences("dinamiche-narcisistiche-partner", List.of(
                ref("Narcissistic Personality Disorder — Merck Manual Professional Edition", "https://www.merckmanuals.com/professional/psychiatric-disorders/personality-disorders/narcissistic-personality-disorder-npd"),
                ref("Narcissism and Intimate Partner Violence: systematic review and meta-analysis — Oliver e colleghi", "https://pubmed.ncbi.nlm.nih.gov/37702183/"),
                ref("La violenza contro le donne dentro e fuori la famiglia — ISTAT 2025", "https://www.istat.it/wp-content/uploads/2025/11/La-violenza-contro-le-donne-dentro-e-fuori-la-famiglia_Anno-2025.pdf")));
        syncReferences("ansia-generalizzata", List.of(
                ref("Generalized Anxiety Disorder: What You Need to Know — NIMH", "https://www.nimh.nih.gov/health/publications/generalized-anxiety-disorder-gad"),
                ref("Assessing generalised anxiety disorder — NICE CG113", "https://www.nice.org.uk/guidance/cg113/chapter/Appendix-Assessing-generalised-anxiety-disorder"),
                ref("Psychometric properties of the GAD-7 in an Italian population — Bolgeo e colleghi", "https://pubmed.ncbi.nlm.nih.gov/37149049/")));
        syncReferences("umore-depresso", List.of(
                ref("Depressive disorder — World Health Organization", "https://www.who.int/news-room/fact-sheets/detail/depression"),
                ref("Depression — National Institute of Mental Health", "https://www.nimh.nih.gov/health/publications/depression"),
                ref("Consensus sulle terapie psicologiche per ansia e depressione — ISS", "https://www.iss.it/documents/20126/0/Consensus_1_2022_IT.pdf"),
                ref("Psychometric properties of the PHQ-9 in an Italian population — Bolgeo e colleghi", "https://pubmed.ncbi.nlm.nih.gov/39932691/")));
        syncReferences("people-pleasing", List.of(
                ref("Distinctions of unmitigated communion from communion — Fritz e Helgeson", "https://pubmed.ncbi.nlm.nih.gov/9686454/"),
                ref("A theory of unmitigated communion — Helgeson e Fritz", "https://pubmed.ncbi.nlm.nih.gov/15647153/"),
                ref("Self-silencing and women's health: a review — Maji e Dixit", "https://pubmed.ncbi.nlm.nih.gov/30518269/")));
        syncReferences("sindrome-impostore", List.of(
                ref("The imposter phenomenon in high achieving women — Clance e Imes", "https://doi.org/10.1037/h0086006"),
                ref("Impostor Phenomenon Measurement Scales: A Systematic Review", "https://pmc.ncbi.nlm.nih.gov/articles/PMC6463809/"),
                ref("Cross-cultural validation of the Impostor-Profile 30 — Ibrahim e colleghi", "https://doi.org/10.1007/s12144-025-07865-1")));
        syncReferences("autosabotaggio", List.of(
                ref("Self-defeating behavior patterns among normal individuals — Baumeister e Scher", "https://pubmed.ncbi.nlm.nih.gov/3043527/"),
                ref("The nature of procrastination: a meta-analytic and theoretical review — Steel", "https://pubmed.ncbi.nlm.nih.gov/17201571/"),
                ref("On the Measurement of Procrastination in Six European Countries — Svartdal e colleghi", "https://pubmed.ncbi.nlm.nih.gov/27630595/")));
        syncReferences("tratti-borderline-adulti", List.of(
                ref("The Italian Version of the Borderline Personality Disorder Severity Index IV — di Giacomo e colleghi", "https://pubmed.ncbi.nlm.nih.gov/28604275/"),
                ref("Clinical descriptions and diagnostic requirements for ICD-11 — WHO", "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1"),
                ref("Percorsi di cura per i disturbi gravi di personalità — Ministero della Salute", "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_2461_allegato.pdf"),
                ref("Diagnosi e trattamento del disturbo borderline di personalità — ISS, linea guida in produzione", "https://www.iss.it/-/diagnosi-trattamento-disturbo-borderline-personalit%C3%A0_in-prog")));
        syncReferences("paura-abbandono", List.of(
                ref("Italian Validation of the Adult Attachment Scale-Revised — Troisi, Parola e Margherita", "https://pubmed.ncbi.nlm.nih.gov/36407970/"),
                ref("Psychometric properties of the Italian ECR-12 — Brugnera e colleghi", "https://pmc.ncbi.nlm.nih.gov/articles/PMC7453162/"),
                ref("Separation anxiety in a community sample of Italian emerging adults — Iannattone e colleghi", "https://pubmed.ncbi.nlm.nih.gov/33937113/"),
                ref("Attachment Theory and Affect Regulation — Mikulincer, Shaver e Pereg", "https://doi.org/10.1023/A:1024515519160")));
        syncReferences("fomo", List.of(
                ref("Italian version of the Fear of Missing Out Scale — Casale e Fioravanti", "https://pubmed.ncbi.nlm.nih.gov/31704432/"),
                ref("Italian version of the Online Fear of Missing Out — Sommantico e colleghi", "https://doi.org/10.1016/j.chbr.2024.100374"),
                ref("Motivational, emotional, and behavioral correlates of fear of missing out — Przybylski e colleghi", "https://doi.org/10.1016/j.chb.2013.02.014"),
                ref("FoMO, digital technology use, and psychological well-being: a scoping review — Groenestein e colleghi", "https://doi.org/10.1371/journal.pone.0308643")));
        syncReferences("intelligenza-linguistica", List.of(
                ref("The Theory of Multiple Intelligences — Project Zero, Harvard", "https://pz.harvard.edu/sites/default/files/Theory%20of%20MI.pdf"),
                ref("Beyond g: Putting multiple intelligences theory to the test — Visser, Ashton e Vernon", "https://doi.org/10.1016/j.intell.2006.02.004"),
                ref("CEFR Companion Volume: mediation and modes of communication — Council of Europe", "https://www.coe.int/en/web/common-european-framework-reference-languages/mediation"),
                ref("L'indagine PIAAC sulle competenze degli adulti — INAPP", "https://www.inapp.gov.it/piaac/conosci-piaac/lindagine-piaac")));
        syncReferences("intelligenza-intrapersonale", List.of(
                ref("The Theory of Multiple Intelligences — Project Zero, Harvard", "https://pz.harvard.edu/sites/default/files/Theory%20of%20MI.pdf"),
                ref("Beyond g: Putting multiple intelligences theory to the test — Visser, Ashton e Vernon", "https://doi.org/10.1016/j.intell.2006.02.004"),
                ref("The Self-Reflection and Insight Scale — Italian Version — Di Fabio e Svicher", "https://doi.org/10.14605/CS1532206"),
                ref("Interoceptive accuracy and awareness in an Italian sample — Calì e colleghi", "https://pubmed.ncbi.nlm.nih.gov/26379571/")));
        syncReferences("resilienza-psicologica", List.of(
                ref("Psychological Resilience: A Review and Critique — Fletcher e Sarkar", "https://doi.org/10.1027/1016-9040/a000124"),
                ref("Resilience definitions, theory, and challenges — Southwick e colleghi", "https://pubmed.ncbi.nlm.nih.gov/25317257/"),
                ref("The Resilience Scale for Adults in Italy — Bonfiglio e colleghi", "https://pubmed.ncbi.nlm.nih.gov/27031088/"),
                ref("Italian version of the 14-item Resilience Scale — Cuoco e colleghi", "https://pubmed.ncbi.nlm.nih.gov/34850301/"),
                ref("A methodological review of resilience measurement scales — Windle e colleghi", "https://pubmed.ncbi.nlm.nih.gov/21294858/")));
        syncReferences("gelosia-partner", List.of(
                ref("Validation of the Italian brief Multidimensional Jealousy Scale — Diotaiuti e colleghi", "https://doi.org/10.3389/fpsyg.2022.1013584"),
                ref("Multidimensional Jealousy — Pfeiffer e Wong", "https://doi.org/10.1177/026540758900600203"),
                ref("A systematic review of romantic jealousy in relationships — Martínez-León e colleghi", "https://doi.org/10.4067/S0718-48082017000200203"),
                ref("Infidelity, romantic jealousy and intimate partner violence — Pichon e colleghi", "https://doi.org/10.3390/ijerph17165682"),
                ref("Understanding and addressing intimate partner violence — WHO", "https://www.who.int/publications/i/item/WHO-RHR-12.36"),
                ref("1522 — Numero antiviolenza e antistalking", "https://www.pariopportunita.gov.it/it/numeri-utili/1522-numero-antiviolenza-e-antistalking/")));
        syncReferences("soddisfazione-vita", List.of(
                ref("La Satisfaction With Life Scale: validazione italiana con lavoratori adulti — Di Fabio e Palazzeschi", "https://flore.unifi.it/handle/2158/656647"),
                ref("La soddisfazione dei cittadini per le condizioni di vita — ISTAT", "https://www.istat.it/comunicato-stampa/soddisfazione-dei-cittadini-anno-2024/"),
                ref("The Satisfaction With Life Scale — Diener e colleghi", "https://pubmed.ncbi.nlm.nih.gov/16367493/"),
                ref("OECD Guidelines on Measuring Subjective Well-being — 2025 Update", "https://www.oecd.org/en/publications/oecd-guidelines-on-measuring-subjective-well-being-2025-update_9203632a-en/full-report/measuring-subjective-well-being_b4b53f27.html"),
                ref("Core and extended survey modules — OECD Guidelines 2025", "https://www.oecd.org/en/publications/oecd-guidelines-on-measuring-subjective-well-being-2025-update_9203632a-en/full-report/core-and-extended-survey-modules_37f842ef.html"),
                ref("Validazione italiana del WHOQOL-BREF — De Girolamo e colleghi", "https://pubmed.ncbi.nlm.nih.gov/10859875/")));
        syncReferences("ptsd-adulti", List.of(
                ref("Italian validation of the PTSD Checklist for DSM-5 — Di Tella e colleghi", "https://doi.org/10.3390/ijerph19095282"),
                ref("Trauma exposure and post-traumatic stress disorder in Italy — Carmassi e colleghi", "https://pubmed.ncbi.nlm.nih.gov/25266475/"),
                ref("PTSD and DSM-5 — National Center for PTSD", "https://www.ptsd.va.gov/professional/treat/essentials/dsm5_ptsd.asp"),
                ref("Post-traumatic stress disorder — World Health Organization", "https://www.who.int/news-room/fact-sheets/detail/post-traumatic-stress-disorder"),
                ref("Post-traumatic stress disorder — NICE NG116", "https://www.nice.org.uk/guidance/ng116/chapter/Recommendations"),
                ref("Guidelines for conditions specifically related to stress — World Health Organization", "https://www.who.int/publications-detail-redirect/9789241505406")));
        syncReferences("stili-attaccamento", List.of(
                ref("Attachment styles among young adults — Bartholomew e Horowitz", "https://pubmed.ncbi.nlm.nih.gov/1920064/"),
                ref("Italian validation of the ECR-R — Busonera e colleghi", "https://pubmed.ncbi.nlm.nih.gov/25074302/"),
                ref("Italian validation of the ECR-12 — Brugnera e colleghi", "https://pmc.ncbi.nlm.nih.gov/articles/PMC7453162/"),
                ref("Are adult attachment styles categorical or dimensional? — Fraley e colleghi", "https://pubmed.ncbi.nlm.nih.gov/25559192/"),
                ref("Adult Attachment, Stress, and Romantic Relationships — Simpson e Rholes", "https://pmc.ncbi.nlm.nih.gov/articles/PMC4845754/"),
                ref("Within-person variation in attachment — Girme e colleghi", "https://pmc.ncbi.nlm.nih.gov/articles/PMC5820166/")));
        syncReferences("limerenza", List.of(
                ref("Development and Validation of the Limerence Questionnaire (LQ-11) — Marshall e colleghi", "https://doi.org/10.1177/00332941251394980"),
                ref("Limerence, Hidden Obsession, Fixation, and Rumination — Bradbury, Short e Bleakley", "https://doi.org/10.1007/s11896-024-09674-x"),
                ref("Exploring the Lived-Experience of Limerence — Willmott e Bentley", "https://doi.org/10.46743/2160-3715/2015.1420"),
                ref("What fuels passion? — Carswell e Impett", "https://doi.org/10.1111/spc3.12629"),
                ref("La rete dei servizi per la salute mentale — Ministero della Salute", "https://www.salute.gov.it/new/it/tema/salute-mentale/la-rete-dei-servizi-la-salute-mentale/")));
        syncReferences("parentificazione", List.of(
                ref("Parentification Vulnerability, Reactivity, Resilience, and Thriving — Dariotis e colleghi", "https://doi.org/10.3390/ijerph20136197"),
                ref("Parentification Among Young Carers: A Concept Analysis — Hendricks e colleghi", "https://doi.org/10.1007/s10560-021-00784-7"),
                ref("Assessing Family Caregiving — Hooper e Doehler", "https://doi.org/10.1111/j.1752-0606.2011.00258.x"),
                ref("Polish Parentification Inventory — Borchet e colleghi", "https://doi.org/10.1007/s10826-022-02338-6"),
                ref("Parentification and distress in Italian adult siblings — Levante e colleghi", "https://doi.org/10.3389/fpsyt.2022.1079608"),
                ref("Positive and negative aspects of parentification — Khafi e colleghi", "https://doi.org/10.1016/j.childyouth.2022.106709"),
                ref("La rete dei servizi per la salute mentale — Ministero della Salute", "https://www.salute.gov.it/new/it/tema/salute-mentale/la-rete-dei-servizi-la-salute-mentale/")));
        syncReferences("gaslighting", List.of(
                ref("Defining Gaslighting in Gender-Based Violence — Adair", "https://doi.org/10.1177/15248380251344316"),
                ref("The Gaslighting Relationship Exposure Inventory — Tager-Shafrir e colleghi", "https://doi.org/10.1177/02654075241266942"),
                ref("A qualitative analysis of gaslighting in romantic relationships — Klein e colleghi", "https://doi.org/10.1111/pere.12510"),
                ref("The Sociology of Gaslighting — Sweet", "https://doi.org/10.1177/0003122419874843"),
                ref("Gaslighting Exposure During Emerging Adulthood — Bellomare e colleghi", "https://doi.org/10.21500/20112084.6306"),
                ref("Definizioni e indicatori sulla violenza psicologica — Istat", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/"),
                ref("Understanding Psychological Violence against Women — EIGE", "https://eige.europa.eu/publications-resources/publications/understanding-psychological-violence-against-women-need-harmonised-definitions-and-data-eu"),
                ref("1522 — Numero Anti Violenza e Stalking", "https://www.1522.eu/cose-1522/")));
        syncReferences("love-bombing", List.of(
                ref("Love-bombing: A Narcissistic Approach to Relationship Formation — Strutzenberg e colleghi", "https://doi.org/10.54119/discovery.zxgc9960"),
                ref("Turkish Adaptation Study of Love Bombing Scale — Çalışkan Sarı", "https://doi.org/10.17336/igusbd.1651349"),
                ref("Women's Experiences of Coercive Control — Choudhury e colleghi", "https://doi.org/10.1007/s10896-025-00970-6"),
                ref("A qualitative analysis of gaslighting in romantic relationships — Klein e colleghi", "https://doi.org/10.1111/pere.12510"),
                ref("Coercive control in intimate partner violence — Hamberger e colleghi", "https://doi.org/10.1016/j.avb.2017.08.003"),
                ref("Definizioni e indicatori sulla violenza psicologica — Istat", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/"),
                ref("Understanding Psychological Violence against Women — EIGE", "https://eige.europa.eu/publications-resources/publications/understanding-psychological-violence-against-women-need-harmonised-definitions-and-data-eu"),
                ref("1522 — Numero Anti Violenza e Stalking", "https://www.1522.eu/cose-1522/")));
        syncReferences("breadcrumbing", List.of(
                ref("Psychological Correlates of Ghosting and Breadcrumbing Experiences — Navarro e colleghi", "https://doi.org/10.3390/ijerph17031116"),
                ref("Ghosting and breadcrumbing: prevalence and association with online dating — Navarro e colleghi", "https://doi.org/10.24310/espsiescpsi.v13i2.9960"),
                ref("Development and Validation of BREAD-ASR — Rodríguez-García e colleghi", "https://doi.org/10.3390/ijerph17249548"),
                ref("Construcción de una escala de experiencias de breadcrumbing — Simil", "https://doi.org/10.34192/cienciaysalud.v7i3.688"),
                ref("Breadcrumbing Experience Scale: Preliminary Validation in Spain — Navarro e Simil", "https://doi.org/10.1080/01639625.2025.2516636"),
                ref("Breadcrumbing in Young Adults: A Qualitative Study — Khattar e colleghi", "https://doi.org/10.3390/soc13020041"),
                ref("Ghosting, orbiting and breadcrumbing: conceptual distinctions — Schokkenbroek e colleghi", "https://doi.org/10.1016/j.chb.2025.108637"),
                ref("1522 — Numero Anti Violenza e Stalking", "https://www.1522.eu/cose-1522/")));
        syncReferences("orbiting", List.of(
                ref("Ghosting and orbiting: An analysis of victims' experiences — Pancani e colleghi", "https://doi.org/10.1177/02654075211000417"),
                ref("Relationship dissolution strategies: Comparing ghosting, orbiting, and rejection — Pancani e colleghi", "https://doi.org/10.5817/CP2022-2-9"),
                ref("What is (not) ghosting? — Schokkenbroek e colleghi", "https://doi.org/10.1016/j.chb.2025.108637"),
                ref("Unwanted and unfollowed: Defining ghosting and social media unfollowing — Collins e colleghi", "https://doi.org/10.1111/pere.12492"),
                ref("Facebook surveillance of former romantic partners — Marshall", "https://pubmed.ncbi.nlm.nih.gov/22946958/"),
                ref("1522 — Numero Anti Violenza e Stalking", "https://www.1522.eu/cose-1522/")));
        syncReferences("hoovering", List.of(
                ref("What Is Hoovering? — Cleveland Clinic", "https://health.clevelandclinic.org/hoovering"),
                ref("When Love Just Ends — Civilotti e colleghi", "https://doi.org/10.3389/fpsyg.2021.662237"),
                ref("Persistence of Attempts to Reconcile a Terminated Romantic Relationship — Cupach e colleghi", "https://doi.org/10.1080/08934215.2011.613737"),
                ref("Breaking Up Is Hard to Do: Unwanted Pursuit Behaviors — Langhinrichsen-Rohling e colleghi", "https://doi.org/10.1891/0886-6708.15.1.73"),
                ref("Relational Goal Pursuit Theory of Intimate Partner Obsessive Relational Intrusion — Brownhalls e colleghi", "https://doi.org/10.1177/0886260518822339"),
                ref("Technology-Facilitated Abuse in Intimate Relationships — Rogers e colleghi", "https://doi.org/10.1177/15248380221090218"),
                ref("Violenza dentro e fuori la famiglia — Istat", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-fenomeno/violenza-dentro-e-fuori-la-famiglia/il-numero-delle-vittime-e-le-forme-di-violenza/"),
                ref("1522 — Numero Anti Violenza e Stalking", "https://www.1522.eu/cose-1522/")));
        syncReferences("compatibilita-coppia", List.of(
                ref("Psychometrical Properties of the Dyadic Adjustment Scale with Italian Couples — Garbarini e colleghi", "https://iris.unito.it/handle/2318/150383"),
                ref("La Dyadic Adjustment Scale: una misura dell'adattamento di coppia — Gentili e colleghi", "https://www.minervamedica.it/it/riviste/minerva-psychiatry/articolo.php?cod=R17Y2002N02A0107"),
                ref("The Relationship Quality Interview — Lawrence e colleghi", "https://pubmed.ncbi.nlm.nih.gov/21280953/"),
                ref("Does couple communication predict later relationship quality and dissolution? — Kanter e colleghi", "https://doi.org/10.1111/jomf.12804"),
                ref("Goal interdependence and couples' relationship satisfaction — Toma e colleghi", "https://doi.org/10.1177/02654075221128994"),
                ref("Couples' sexual communication and satisfaction — Mallory e colleghi", "https://pmc.ncbi.nlm.nih.gov/articles/PMC9153093/"),
                ref("Financial factors and couple relationship satisfaction — Wilmarth e colleghi", "https://doi.org/10.1080/01926187.2025.2610780"),
                ref("1522 — Numero Anti Violenza e Stalking", "https://www.1522.eu/cose-1522/")));
        syncReferences("relazione-dannosa-benessere", List.of(
                ref("Italian Validation of the Scale of Psychological Abuse in Intimate Partner Violence — Lausi e colleghi", "https://doi.org/10.3390/ijerph182312717"),
                ref("Definizioni e indicatori sulla violenza psicologica — Istat", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/"),
                ref("Psychological violence — EIGE", "https://eige.europa.eu/publications-resources/thesaurus/terms/1241?language_content_entity=en"),
                ref("Violence against women — World Health Organization", "https://www.who.int/health-topics/violence-against-women"),
                ref("Evaluation of IPV screening instruments: a COSMIN-based systematic review — Li e colleghi", "https://doi.org/10.1371/journal.pone.0310297"),
                ref("The Trauma and Mental Health Impacts of Coercive Control — Lohmann e colleghi", "https://doi.org/10.1177/15248380231162972"),
                ref("Marital Quality and Personal Well-Being: A Meta-Analysis — Proulx e colleghi", "https://doi.org/10.1111/j.1741-3737.2007.00393.x"),
                ref("1522 — Numero Anti Violenza e Stalking", "https://www.1522.eu/cose-1522/")));
        syncReferences("invalidazione-emotiva-subita", List.of(
                ref("The Perceived Invalidation of Emotion Scale (PIES) — Zielinski e Veilleux", "https://doi.org/10.1037/pas0000584"),
                ref("The PIES in a Portuguese sample — Brandão e colleghi", "https://doi.org/10.1007/s12144-020-01238-6"),
                ref("Perceived Emotional Invalidation, Psychological Distress and Relationship Satisfaction in Couples — Brandão", "https://doi.org/10.1177/00332941241279372"),
                ref("Perceived Emotion Invalidation Predicts Daily Affect and Stressors — Zielinski e colleghi", "https://doi.org/10.1080/10615806.2022.2033973"),
                ref("The who and what of validation — Kuo e colleghi", "https://doi.org/10.1186/s40479-022-00185-x"),
                ref("Psychometric properties of the Italian PIES — dataset", "https://doi.org/10.17632/gx6t7jhjtz.1"),
                ref("1522 — Numero Anti Violenza e Stalking", "https://www.1522.eu/cose-1522/")));
        syncReferences("triangolazione-subita", List.of(
                ref("The Triangulation in Relationships Inventory (TRI) — Bresin e colleghi", "https://doi.org/10.1037/cfp0000094"),
                ref("The Motivations and Behaviors of Jealousy Induction — Mattingly e colleghi", "https://doi.org/10.1007/s12144-012-9144-3"),
                ref("Jealousy and the use of relational influence strategies — Mandal e colleghi", "https://doi.org/10.7366/1896180020153306"),
                ref("Why do people use jealousy induction? — Kaufman-Parks e colleghi", "https://doi.org/10.1177/0265407518802451"),
                ref("Validation of the Italian brief Multidimensional Jealousy Scale — Diotaiuti e colleghi", "https://doi.org/10.3389/fpsyg.2022.1013584"),
                ref("Definizioni e indicatori sulla violenza psicologica — Istat", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/"),
                ref("1522 — Numero Anti Violenza e Stalking", "https://www.1522.eu/cose-1522/")));
        syncReferences("tratti-paranoidi-personalita-adulti", List.of(
                ref("In search of hidden threats — Fanti e colleghi", "https://doi.org/10.1002/cpp.2913"),
                ref("Psychometric Validation of the Italian 8-Item Green Paranoid Thoughts Scale — Preti e colleghi", "https://doi.org/10.1002/mpr.70097"),
                ref("Explaining paranoia — Freeman e colleghi", "https://pmc.ncbi.nlm.nih.gov/articles/PMC10649488/"),
                ref("Clinical descriptions and diagnostic requirements for ICD-11 — WHO", "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1"),
                ref("Mistrustful and Misunderstood — Lee", "https://pubmed.ncbi.nlm.nih.gov/29399432/"),
                ref("Culture and ICD-11 personality disorder — Hualparuca-Olivera e colleghi", "https://doi.org/10.1177/00207640241288205")));
        syncReferences("tratti-evitanti-personalita-adulti", List.of(
                ref("Avoidant personality disorder: current insights — Lampe e Malhi", "https://pubmed.ncbi.nlm.nih.gov/29563846/"),
                ref("Differentiating social phobia from avoidant personality disorder — Lampe", "https://pubmed.ncbi.nlm.nih.gov/26129819/"),
                ref("Social anxiety disorder and avoidant personality disorder from an interpersonal perspective — Frandsen e colleghi", "https://pubmed.ncbi.nlm.nih.gov/30656823/"),
                ref("Clinical descriptions and diagnostic requirements for ICD-11 — WHO", "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1"),
                ref("The Italian Version of the Inventory of Interpersonal Problems (IIP-32) — Lo Coco e colleghi", "https://doi.org/10.3389/fpsyg.2018.00341"),
                ref("Percorsi di cura per i disturbi gravi di personalità — Ministero della Salute", "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_2461_allegato.pdf")));
        syncReferences("disponibilita-emotiva", List.of(
                ref("The Brief Accessibility, Responsiveness, and Engagement (BARE) Scale — Sandberg e colleghi", "https://pubmed.ncbi.nlm.nih.gov/23230982/"),
                ref("Intimacy as an interpersonal process — Laurenceau, Barrett e Pietromonaco", "https://doi.org/10.1037/0022-3514.74.5.1238"),
                ref("Perceived Responsiveness and Insensitivity Scale — Crasta e colleghi", "https://doi.org/10.1037/pas0000986"),
                ref("Italian version of the Experience in Close Relationship Scale 12 — Brugnera e colleghi", "https://doi.org/10.4081/ripppo.2019.392"),
                ref("Italian multicenter study of the 20-item Toronto Alexithymia Scale — Bressi e colleghi", "https://pubmed.ncbi.nlm.nih.gov/9032718/"),
                ref("Italian version of the Difficulties in Emotion Regulation Scale — Giromini e colleghi", "https://pubmed.ncbi.nlm.nih.gov/22653763/"),
                ref("Italian Validation of the Capacity to Love Inventory — Margherita e colleghi", "https://doi.org/10.3389/fpsyg.2018.01434"),
                ref("Emotional availability: theory, research, and intervention — Saunders e colleghi", "https://doi.org/10.3389/fpsyg.2015.01069")));
        syncReferences("alessitimia", List.of(
                ref("Italian multicenter study of the 20-item Toronto Alexithymia Scale — Bressi e colleghi", "https://pubmed.ncbi.nlm.nih.gov/9032718/"),
                ref("Italian Toronto Structured Interview for Alexithymia — Caretti e colleghi", "https://pubmed.ncbi.nlm.nih.gov/21396720/"),
                ref("The twenty-item Toronto Alexithymia Scale—I — Bagby, Parker e Taylor", "https://pubmed.ncbi.nlm.nih.gov/8126686/"),
                ref("The twenty-item Toronto Alexithymia Scale—II — Bagby, Taylor e Parker", "https://pubmed.ncbi.nlm.nih.gov/8126688/"),
                ref("The Structure of the Toronto Alexithymia Scale — Schroeders, Kubera e Gnambs", "https://pubmed.ncbi.nlm.nih.gov/34311556/"),
                ref("The Relationship Between Alexithymia and Emotional Awareness — Maroti e colleghi", "https://pubmed.ncbi.nlm.nih.gov/29713295/"),
                ref("Subjective interoception and alexithymia — Van Bael e colleghi", "https://pubmed.ncbi.nlm.nih.gov/39509403/"),
                ref("Twenty-five years with the 20-item Toronto Alexithymia Scale — Bagby, Parker e Taylor", "https://doi.org/10.1016/j.jpsychores.2020.109940")));
        syncReferences("situationship", List.of(
                ref("Development and Validation of the Romantic Experience Uncertainty Scale (REUS) — Colombo e colleghi", "https://tpmap.org/submission/index.php/tpm/article/download/4150/3129/9063"),
                ref("Measuring the sources and content of relational uncertainty — Knobloch e Solomon", "https://doi.org/10.1080/10510979909388499"),
                ref("Defining and Describing Situationships — Langlais e colleghi", "https://doi.org/10.1007/s12119-024-10210-6"),
                ref("Are Situationships situational? — Langlais e colleghi", "https://doi.org/10.1007/s12119-025-10402-8"),
                ref("Sliding versus deciding in relationships — Owen, Rhoades e Stanley", "https://doi.org/10.1080/15332691.2013.779097"),
                ref("1522 — Numero Anti Violenza e Stalking", "https://www.1522.eu/cose-1522/")));
        syncReferences("esperienze-avverse-infanzia", List.of(
                ref("Italian adaptation of the ACE-IQ — Muzi, Rogier e Pace", "https://doi.org/10.1007/s12144-025-08250-8"),
                ref("Adverse childhood experiences: systematic review — Pace e colleghi", "https://doi.org/10.1016/j.chiabu.2022.105640"),
                ref("ACE-THL: sviluppo e valutazione in Finlandia — Hietamäki e colleghi", "https://pubmed.ncbi.nlm.nih.gov/37922617/"),
                ref("Adverse Childhood Experiences International Questionnaire — OMS", "https://www.who.int/publications/m/item/adverse-childhood-experiences-international-questionnaire-(ace-iq)"),
                ref("Population vs Individual Prediction of Poor Health From ACE Screening — Baldwin e colleghi", "https://pubmed.ncbi.nlm.nih.gov/33492366/"),
                ref("Agreement Between Prospective and Retrospective Measures of Childhood Maltreatment — Baldwin e colleghi", "https://pubmed.ncbi.nlm.nih.gov/30892562/"),
                ref("1522 — Numero Antiviolenza e Antistalking", "https://www.pariopportunita.gov.it/it/numeri-utili/1522-numero-antiviolenza-e-antistalking/")));
    }

    private void syncReferences(String testId, List<ReferenceSeed> expected) {
        List<TestReferenceEntity> current = referenceRepository.findByTestIdOrderByDisplayOrderAsc(testId);
        boolean alreadySynchronized = current.size() == expected.size();
        for (int index = 0; alreadySynchronized && index < expected.size(); index++) {
            TestReferenceEntity actual = current.get(index);
            ReferenceSeed desired = expected.get(index);
            alreadySynchronized = actual.getDisplayOrder() == index + 1
                    && actual.getTitle().equals(desired.title())
                    && actual.getUrl().equals(desired.url());
        }
        if (alreadySynchronized) return;

        referenceRepository.deleteByTestId(testId);
        for (int index = 0; index < expected.size(); index++) {
            ReferenceSeed reference = expected.get(index);
            saveReference(testId, reference.title(), reference.url(), index + 1);
        }
    }

    private ReferenceSeed ref(String title, String url) {
        return new ReferenceSeed(title, url);
    }

    private boolean syncPresentationIfSeeded(String testId, String version, String title, String seoTitle) {
        if (requiresSeed(testId, version)) return false;
        testRepository.findById(testId).ifPresent(test -> {
            if (!title.equals(test.getTitle()) || !seoTitle.equals(test.getSeoTitle())) {
                test.updatePresentation(title, seoTitle);
                saveTest(test);
            }
        });
        return true;
    }

    private boolean requiresSeed(String testId, String version) {
        return testRepository.findById(testId)
                .map(test -> !version.equals(test.getVersion()))
                .orElse(true);
    }

    private void removeTest(String testId) {
        if (!testRepository.existsById(testId)) return;
        interpretationRepository.deleteByTestId(testId);
        referenceRepository.deleteByTestId(testId);
        questionRepository.deleteByTestId(testId);
        areaRepository.deleteByTestId(testId);
        testRepository.deleteById(testId);
        testRepository.flush();
    }

    private void saveTest(TestDefinitionEntity test) { testRepository.save(test); }
    private void saveReference(String testId, String title, String url, int order) {
        referenceRepository.save(new TestReferenceEntity(testId, title, url, order));
    }
    private void saveArea(String testId, String code, String name, int order) { areaRepository.save(new TestAreaEntity(testId, code, name, order)); }
    private QuestionSeed q(String areaCode, String text) { return new QuestionSeed(areaCode, text, null, null); }
    private QuestionSeed qe(String areaCode, String text, String example) { return new QuestionSeed(areaCode, text, example, null); }
    private QuestionSeed aceQuestion(String indicatorCode, String text) {
        return new QuestionSeed(indicatorCode.substring(0, 1), text, null, indicatorCode);
    }
    private void saveQuestions(String testId, List<QuestionSeed> questions) {
        Map<String, List<QuestionSeed>> questionsByArea = questions.stream()
                .collect(Collectors.groupingBy(QuestionSeed::areaCode, LinkedHashMap::new, Collectors.toList()));
        int longestArea = questionsByArea.values().stream().mapToInt(List::size).max().orElse(0);
        int position = 1;
        for (int offset = 0; offset < longestArea; offset++) {
            for (List<QuestionSeed> areaQuestions : questionsByArea.values()) {
                if (offset < areaQuestions.size()) {
                    QuestionSeed question = areaQuestions.get(offset);
                    questionRepository.save(new TestQuestionEntity(
                            testId, question.areaCode(), position++, question.text(), question.example(),
                            question.indicatorCode()));
                }
            }
        }
    }
    private void saveGlobal(String testId, String code, String title, String description, String detail) {
        interpretationRepository.save(new InterpretationEntity(testId, "GLOBAL", null, code, title, description, detail));
    }
    private void saveAreaInsights(String testId, String areaCode, String low, String medium, String high) {
        interpretationRepository.save(new InterpretationEntity(testId, "AREA", areaCode, "LOW", null, low, null));
        interpretationRepository.save(new InterpretationEntity(testId, "AREA", areaCode, "MEDIUM", null, medium, null));
        interpretationRepository.save(new InterpretationEntity(testId, "AREA", areaCode, "HIGH", null, high, null));
    }
    private void saveStyle(String testId, String styleCode, String description) {
        interpretationRepository.save(new InterpretationEntity(
                testId, "STYLE", styleCode, "PROFILE", null, description, null));
    }

    private record QuestionSeed(String areaCode, String text, String example, String indicatorCode) {
    }

    private record ReferenceSeed(String title, String url) {
    }
}
