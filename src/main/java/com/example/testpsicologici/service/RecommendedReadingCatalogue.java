package com.example.testpsicologici.service;

import com.example.testpsicologici.model.RecommendedReading;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class RecommendedReadingCatalogue {

    private final Map<String, List<RecommendedReading>> readingsByTestId = Map.ofEntries(
            Map.entry("tratti-autistici-adulti", List.of(
                    new RecommendedReading(
                            "La differenza invisibile",
                            "Julie Dachez e Mademoiselle Caroline",
                            "Una graphic novel sulla vita di Marguerite e sul modo in cui alcune esperienze sociali e sensoriali possono essere vissute nell'età adulta.",
                            "Racconta un'esperienza particolare: non è un test e non serve a stabilire se una persona sia autistica.",
                            "https://www.amazon.it/-/en/differenza-invisibile-Caroline-Mademoiselle/dp/8868956004?crid=2IJUWCYK4HXJF&dib=eyJ2IjoiMSJ9.epShUfSiSkQVueGrdMsLKQ.GS6okDmIatM2p7-iK3JcyplpgiieBP6r_12zBcJLI1Y&dib_tag=se&keywords=9788868956004&qid=1789482441&sprefix=9788868956004%2Caps%2C153&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=d798aa3baaa2f274290edcb540cdc5ec&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Esplorare il proprio autismo",
                            "Chiara Mangione e Francesca Mela",
                            "Un volume dedicato all'esplorazione dell'esperienza di adulti nello spettro, con capitoli tematici e testimonianze.",
                            "È rivolto a un contesto adulto nello spettro e non conferma il risultato del questionario né sostituisce una valutazione professionale.",
                            "https://www.amazon.it/-/en/Esplorare-proprio-autismo-formazione-benessere/dp/B0BT4WCXFB?crid=128Q68GPXJJJ9&dib=eyJ2IjoiMSJ9.f1PNBWyx7VetB2gPq9_EGQ.rG97biUWu2ThECB7p1jpi67jiYiIryxDwV0Kdt03xG4&dib_tag=se&keywords=9791254910689&qid=1789482565&sprefix=9791254910689%2Caps%2C141&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=dc6aa3de7170dc51f979a5b0e09beb6d&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("tratti-adhd-adulti", List.of(
                    new RecommendedReading(
                            "L'anno che ho incontrato il mio cervello",
                            "Matilda Boseley",
                            "Un racconto in prima persona che intreccia l'esperienza dell'autrice, informazioni accessibili e temi come relazioni, studio, lavoro, burnout e cura di sé.",
                            "Racconta il percorso di una persona con diagnosi e non permette di dedurre che chi completa il questionario abbia l'ADHD.",
                            "https://www.amazon.it/-/en/incontrato-cervello-Diario-viaggio-scoperto/dp/8859044669?crid=3PFRX3QPBDULK&dib=eyJ2IjoiMSJ9.QOCxbW2MvIcVRWqZhRQLeQ.yWaO2YjrqjMYInT55owv73pyCrhIgPzhUiKK_mNTAyc&dib_tag=se&keywords=9788859044666&qid=1789503160&sprefix=9788859044666%2Caps%2C160&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=06292617b9f411b0bdcc49b1d3d1d774&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "ADHD negli adulti",
                            "Giovanni Migliarese, Viviana Venturi, Yacob Levin Reibman e Claudio Mencacci",
                            "Un manuale sull'ADHD in età adulta e su un modello di intervento psicoeducativo, con capitoli su manifestazioni, condizioni coesistenti, organizzazione, relazioni e materiali per gli utenti.",
                            "È rivolto principalmente a professionisti e non va presentato come strumento di autodiagnosi o come indicazione di trattamento per chi completa il test.",
                            "https://www.amazon.it/-/en/negli-adulti-modello-lintervento-psicoeducativo/dp/8859030293?dib=eyJ2IjoiMSJ9.Xwfk3JWdyrKgfws-RGVgfw.orwXL2bOHxgTCxRhhS-5s7X2aKxGUPnYLsfpe0FDGgo&dib_tag=se&keywords=9788859030294&qid=1789503354&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=a5799dce98e7af80ff45383edb70cc80&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("tratti-ossessivo-compulsivi", List.of(
                    new RecommendedReading(
                            "Vincere le ossessioni",
                            "Gabriele Melli",
                            "Un testo introduttivo e operativo che presenta le caratteristiche del DOC, i suoi possibili meccanismi di mantenimento e un percorso di auto-aiuto basato sull'approccio cognitivo-comportamentale.",
                            "Un manuale di auto-aiuto non permette di stabilire una diagnosi e non sostituisce una valutazione o un trattamento concordato con un professionista.",
                            "https://www.amazon.it/-/en/Vincere-ossessioni-affrontare-disturbo-ossessivo-compulsivo/dp/8859044634?dib=eyJ2IjoiMSJ9.DzFfu6WwZQocYEfCi53IylV0qpMctNfXIbjh7vDLfg_IKl3VZOOVt3IRYdJdftL-.DVzqnucH4fUOWFe9wBjdm6LcfTpr0HobMjlOg-zOFcs&dib_tag=se&keywords=Vincere+le+ossessioni+Gabriele+Melli&qid=1789505096&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=2513be9f53d87f24a6ea8ffd828402da&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "La mente ossessiva",
                            "Francesco Mancini (a cura di)",
                            "Un volume specialistico che approfondisce un modello cognitivista di comprensione del disturbo ossessivo-compulsivo e della sua cura, collegandolo alla ricerca e alla pratica clinica.",
                            "È un testo tecnico legato a uno specifico modello teorico e non offre una lettura personalizzata delle risposte al questionario.",
                            "https://www.amazon.it/-/en/mente-ossessiva-Curare-disturbo-ossessivo-compulsivo/dp/8860308224?crid=3JTQABH2BWKIB&dib=eyJ2IjoiMSJ9.GEHjRcJvU04sDFt7pE3tCw.wSN9tKHCL6iDN8osFcY4pjwr_qBKdN1T29FqtgNQU_I&dib_tag=se&keywords=9788860308221&qid=1789505129&sprefix=9788860308221%2Caps%2C331&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=68d714a6089fb8ae408370d07a056ed8&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("autostima", List.of(
                    new RecommendedReading(
                            "L'autostima si impara",
                            "Umberto Longoni",
                            "Un manuale pratico che propone esercizi e spunti di riflessione sul rapporto con se stessi, sull'immagine personale e sulla fiducia nelle proprie possibilità.",
                            "Gli esercizi possono offrire spunti personali, ma non misurano l'autostima né sostituiscono un confronto professionale quando la sofferenza è persistente o interferisce con la vita quotidiana.",
                            "https://www.amazon.it/-/en/Lautostima-impara-Esercizi-aumentare-fiducia/dp/8891790311?dib=eyJ2IjoiMSJ9.elWJmHYcVpcXWtYi6v-s8g.nP6d9qDk7bjI7MNQ4dasXwF4NbH4icIZliDd5LuCbTE&dib_tag=se&keywords=9788891790316&qid=1789518041&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=95df3009f0ae3e1518c7623a920b7980&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Mi vado bene?",
                            "Michele Giannantonio",
                            "Un testo di auto-aiuto su autostima e assertività, con esempi e attività dedicate anche a pensieri, critiche e relazioni quotidiane.",
                            "Propone un percorso divulgativo e non permette di dedurre il significato delle singole risposte al questionario né sostituisce un percorso psicoterapeutico.",
                            "https://www.amazon.it/-/en/dp/886137557X?&linkCode=ll2&tag=spaziotest-21&linkId=21827a0d23f8c1408df3538cd6d735eb&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("dipendenza-affettiva", List.of(
                    new RecommendedReading(
                            "Quaderno di esercizi per vincere la dipendenza affettiva",
                            "Antonella Lebruto, Giulia Calamai e Laura Caccico",
                            "Un quaderno operativo che presenta il tema e propone attività strutturate su pensieri, emozioni, evitamenti, bisogni e relazioni.",
                            "È un testo di auto-aiuto: non stabilisce se una persona abbia una dipendenza affettiva e non sostituisce il supporto professionale, soprattutto in presenza di violenza, coercizione o pericolo.",
                            "https://www.amazon.it/-/en/dp/8859043735?&linkCode=ll2&tag=spaziotest-21&linkId=81dd7705e0f71ceb891150be89cccfee&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Dipendenza affettiva",
                            "Antonella Lebruto, Giulia Calamai, Laura Caccico e Valentina Ciorciari",
                            "Un manuale tecnico sul tema, con inquadramento, assessment, trattamento cognitivo-comportamentale e casi clinici.",
                            "È rivolto soprattutto a psicologi e psicoterapeuti; non va usato per interpretare autonomamente il questionario o per formulare una diagnosi.",
                            "https://www.amazon.it/-/en/dp/8859029759?&linkCode=ll2&tag=spaziotest-21&linkId=970a512c8ea1eccc9c7be79465413f8e&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("assertivita", List.of(
                    new RecommendedReading(
                            "Quaderno di esercizi per sviluppare l'assertività",
                            "Federico Betti, Gabriele Costanzo e Simona Carniato",
                            "Un quaderno operativo con una parte introduttiva e attività in sette passaggi su stili di comunicazione, ostacoli, critiche e modi di esprimere i propri bisogni.",
                            "Gli esercizi offrono spunti di auto-osservazione e non misurano l'assertività né sostituiscono un supporto professionale quando le difficoltà relazionali causano sofferenza persistente.",
                            "https://www.amazon.it/-/en/dp/8859044650?&linkCode=ll2&tag=spaziotest-21&linkId=2b9a0fe7df327e34878f89547baa2ab2&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Training di comunicazione assertiva",
                            "Ezio Sanavio e Francesco Sanavio",
                            "Un manuale tecnico con inquadramento teorico e strumenti di osservazione sulla comunicazione assertiva e le relazioni interpersonali.",
                            "È rivolto soprattutto a professionisti e lettori che cercano un approfondimento tecnico; non permette di interpretare il risultato del questionario né di ricavare una valutazione personale.",
                            "https://www.amazon.it/-/en/dp/8859030277?&linkCode=ll2&tag=spaziotest-21&linkId=0a7cc530e5de01ba9b22c4bc22c46e30&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("intelligenza-emotiva", List.of(
                    new RecommendedReading(
                            "Intelligenza emotiva",
                            "Daniel Goleman",
                            "Un saggio divulgativo che mette in relazione emozioni, autocontrollo, empatia e relazioni, ripercorrendo studi e applicazioni nella vita quotidiana, nella scuola e nel lavoro.",
                            "Propone un modello divulgativo, discusso e distinto da altri modelli di intelligenza emotiva; non misura le competenze della persona né permette di interpretare il risultato del questionario.",
                            "https://www.amazon.it/-/en/Intelligenza-emotiva-Daniel-Goleman/dp/8817050164?dib=eyJ2IjoiMSJ9.Cfpwf1tuyGA1wyvCqfstpQ.hDIcI2PVsgBHP9rN-l5WgNiBgnsoIVkUjm1_hrvcR8A&dib_tag=se&keywords=9788817050166&qid=1789550518&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=bda3b4587e8b8cb716b475fbbac6256f&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "L'intelligenza emotiva di tratto",
                            "Giacomo Mancini",
                            "Un manuale sul costrutto dell'intelligenza emotiva di tratto, sui modelli teorici, la misurazione, le evidenze empiriche e le applicazioni nei contesti socioeducativi e psicologici.",
                            "È un testo tecnico su uno specifico modello di intelligenza emotiva: non consente di interpretare il risultato del questionario né di certificare abilità individuali.",
                            "https://www.amazon.it/-/en/Lintelligenza-Prospettive-applicazioni-socioeducative-psicologiche/dp/8859044642?dib=eyJ2IjoiMSJ9.fKVM_VaEe2njomF8NZdysw.jwCuC3u7GxOnq2x6kkxycPu9gB7xg2O49_XNjW1SaR4&dib_tag=se&keywords=9788859044642&qid=1789550599&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=2f4ce82681af9284a72b5c4b6618200a&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("perfezionismo", List.of(
                    new RecommendedReading(
                            "Nessuno è perfetto. Strategie per superare il perfezionismo. Nuova ediz.",
                            "Martin M. Antony e Richard P. Swinson",
                            "Un volume di auto-aiuto che descrive fattori cognitivi e comportamentali collegati al perfezionismo e propone esercizi per osservare standard rigidi, autocritica e abitudini di controllo.",
                            "Le proposte del volume sono spunti di auto-osservazione e pratica; non consentono di interpretare il risultato del questionario, formulare una diagnosi o sostituire una valutazione professionale.",
                            "https://www.amazon.it/dp/8859017513?&linkCode=ll2&tag=spaziotest-21&linkId=80d9fb435c5df5d9498a1ce3ac867f4d&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "La ricerca della perfezione. Smetti di inseguire il perfezionismo",
                            "Tal Ben-Shahar",
                            "Un saggio divulgativo che riflette sulle aspettative di perfezione, sul rapporto con fallimento e successo e propone esercizi di riflessione personale.",
                            "È una proposta divulgativa di auto-riflessione: non permette di interpretare il risultato del questionario, formulare una diagnosi o sostituire una valutazione professionale.",
                            "https://www.amazon.it/-/en/ricerca-perfezione-Smetti-inseguire-perfezionismo/dp/8809975499?dib=eyJ2IjoiMSJ9.pxGjWoQ4AxRjOPhRGsJDqw.Pnh4vICfh2k-iwkdZE9Rbx_xHJmD8Xe7iOJRzfgqIyE&dib_tag=se&keywords=9788809975491&qid=1789572363&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=9c446c9391f22ab143a2015e7eb94e38&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("dinamiche-narcisistiche-partner", List.of(
                    new RecommendedReading(
                            "E questo sarebbe amore?",
                            "Sonja R. e Bärbel Wardetzki",
                            "Una testimonianza accompagnata dall'analisi di una psicoterapeuta, che ripercorre l'escalation di una relazione descritta come narcisistica e le sue conseguenze su forza e autostima.",
                            "Racconta un'esperienza specifica e usa una propria cornice interpretativa: non consente di etichettare un partner, stabilire se una relazione sia abusante o decidere cosa fare in una situazione di pericolo.",
                            "https://www.amazon.it/-/en/questo-sarebbe-amore-B%C3%A4rbel-Wardetzki/dp/8807091593?dib=eyJ2IjoiMSJ9.OY1gjsUwuVo8_uQC8ygi_A.2I9Xgzb_ZI29PXqx4rR96myZoEM45y4TlegYoIlaJUw&dib_tag=se&keywords=9788807091599&qid=1789593986&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=53952ab1c4586f32e4ca127b59da7ee2&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "I mille volti di Narciso. Fragilità e arroganza tra normalità e patologia",
                            "Fabio Madeddu",
                            "Un saggio ampio sul narcisismo, dalle teorie storiche al dibattito contemporaneo, con capitoli dedicati anche a innamoramento, coppia e orientamenti terapeutici.",
                            "È un testo teorico e clinico, con linguaggio anche tecnico: non permette di diagnosticare una persona, interpretare il risultato del questionario o valutare la sicurezza di una relazione.",
                            "https://www.amazon.it/-/en/Narciso-Fragilit%C3%A0-arroganza-normalit%C3%A0-patologia/dp/8832851520?dib=eyJ2IjoiMSJ9.HTIwoU4452J4cCSggZSZmA.I1IoanmGTjxAKeV0DfR99Az2Pa7UX4iA4IH7tzwUz8Y&dib_tag=se&keywords=9788832851526&qid=1789594078&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=93a73b038262154ff11361eb1d951570&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("ansia-generalizzata", List.of(
                    new RecommendedReading(
                            "Quaderno di esercizi per vincere l'ansia generalizzata",
                            "Daniele Piacentini e Daniela Leveni",
                            "Un quaderno di auto-aiuto in undici step con tecniche, strategie e attività dedicate a preoccupazioni ricorrenti, rimuginio, comportamenti disfunzionali e problemi quotidiani.",
                            "Gli esercizi sono materiali di auto-aiuto: non stabiliscono la presenza di un disturbo d'ansia generalizzata, non permettono di interpretare il risultato del questionario e non sostituiscono una valutazione professionale.",
                            "https://www.amazon.it/-/en/Quaderno-esercizi-vincere-lansia-generalizzata/dp/885904118X?dib=eyJ2IjoiMSJ9.8x86z45iKeD_rCr0rtmnVg.I3GFdaZ-DPr5b4xZLRUq1TNQtjQ1tJkiuhz8D--DbEM&dib_tag=se&keywords=9788859041184&qid=1789604773&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=c7f0234e07163b227944fa37506f0343&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Rimuginio. Teoria e terapia del pensiero ripetitivo",
                            "Gabriele Caselli, Giovanni M. Ruggiero e Sandra Sassaroli",
                            "Un saggio che ricapitola ricerca e modelli clinici sul pensiero negativo ripetitivo, sulle credenze metacognitive e sui comportamenti che possono mantenere il rimuginio.",
                            "È un testo teorico e clinico, in parte rivolto a chi lavora nella salute mentale: non consente di diagnosticare un disturbo, valutare una terapia o dedurre il significato delle risposte al questionario.",
                            "https://www.amazon.it/-/en/Rimuginio-Teoria-terapia-pensiero-ripetitivo/dp/8860309026?dib=eyJ2IjoiMSJ9.PHEpTm6OnHEohhblIoMy-A.9flKnlBdTorKbTqfwU-TbMbTtym_olrBk8winVwD8_A&dib_tag=se&keywords=9788860309020&qid=1789604805&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=28fb3d1d1eb7e5b3fb2230cada97dba0&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("umore-depresso", List.of(
                    new RecommendedReading(
                            "Quaderno di esercizi per vincere la depressione",
                            "Daniele Piacentini, Daniela Leveni e Paolo Michielin",
                            "Un quaderno in undici step con informazioni ed esercizi su apatia, pensieri controproducenti, ruminazione, senso di colpa, rete sociale e monitoraggio dei cambiamenti.",
                            "Gli esercizi sono materiali di auto-aiuto: non stabiliscono la presenza di depressione, non consentono di interpretare il risultato del questionario e non sostituiscono una valutazione professionale o un intervento in caso di urgenza.",
                            "https://www.amazon.it/-/en/Quaderno-esercizi-vincere-depressione-Piacentini/dp/8859033527?dib=eyJ2IjoiMSJ9.Ffy0Hde5jMTFOCYZyOe10rJm_6SV0vzn_N1KP30RyIbb9Dxuma_Vdot0ujUfHugixyP3EPU3uQ780NbEJiGav5_B88Yj9jbpywNWZAUyX-vdrW5xn-giy3ZOSUXFLnIAiuDoWFs7SQiXN6k43JTRFS7noxnwt6La5NZvRf4dBawK9qufIw1BVg3VmjK6XCrQh6xPYFi9YtdEMtrqAcJF19U48q0UWsk6kn5saGI2ljg.OBZLAzBeJaKvFmmfsA-FGh5QF7g0nijjbInCemFFW2w&dib_tag=se&keywords=Quaderno+di+esercizi+per+vincere+la+depressione&qid=1789626427&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=63f104df5e7db46226a375d6e2c4996d&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Come sconfiggere la depressione",
                            "Robert L. Leahy",
                            "Un manuale di auto-aiuto che propone riflessioni ed esercizi su pensieri negativi, autocritica, solitudine, paura del fallimento e abitudini quotidiane.",
                            "Il titolo non implica un risultato garantito: il libro non formula diagnosi, non permette di dedurre il significato delle risposte al questionario e non sostituisce supporto professionale o interventi urgenti.",
                            "https://www.amazon.it/Come-sconfiggere-depressione-percorso-autoaiuto/dp/8860304962?__mk_it_IT=%C3%85M%C3%85%C5%BD%C3%95%C3%91&crid=2LZIWVS4SG5F5&dib=eyJ2IjoiMSJ9.iN7K_fjQzNkTsJEUOJ_5xw.AGsiU1LL7groL6Ary6M0lTTg_CFqyu_xP8fhi3P9gXg&dib_tag=se&keywords=9788860304964&qid=1789629863&sprefix=9788860304964%2Caps%2C240&sr=8-1&ufe=app_do%3Aamzn1.fos.8a1562af-dabe-4f1d-8eb5-1ded1ace4ef7&linkCode=ll2&tag=spaziotest-21&linkId=b8f57efb48a06541b223eb319b4716c1&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("people-pleasing", List.of(
                    new RecommendedReading(
                            "Quaderno di esercizi per sviluppare l'assertività",
                            "Federico Betti, Gabriele Costanzo e Simona Carniato",
                            "Un quaderno operativo con una parte introduttiva e attività in sette passaggi su stili di comunicazione, ostacoli, critiche e modi di esprimere i propri bisogni.",
                            "Gli esercizi offrono spunti di auto-osservazione e non misurano quanto una persona compiace gli altri né sostituiscono un supporto professionale quando le difficoltà relazionali causano sofferenza persistente.",
                            "https://www.amazon.it/dp/8859044650?&linkCode=ll2&tag=spaziotest-21&linkId=778b304dde4d5be4b130a097415516ca&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Mi vado bene?",
                            "Michele Giannantonio",
                            "Un testo di auto-aiuto su autostima e assertività, con esempi e attività dedicate anche a pensieri, critiche e relazioni quotidiane.",
                            "Propone un percorso divulgativo e non permette di dedurre il significato delle singole risposte al questionario né sostituisce un percorso psicoterapeutico.",
                            "https://www.amazon.it/-/en/dp/886137557X?&linkCode=ll2&tag=spaziotest-21&linkId=21827a0d23f8c1408df3538cd6d735eb&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("paura-abbandono", List.of(
                    new RecommendedReading(
                            "Quaderno di esercizi per vincere la dipendenza affettiva",
                            "Antonella Lebruto, Giulia Calamai e Laura Caccico",
                            "Un quaderno operativo in 13 step che propone attività di auto-aiuto su dipendenza affettiva, pensieri, emozioni, evitamenti, bisogni e comportamenti nella relazione.",
                            "Il volume affronta la dipendenza affettiva, che non coincide con ogni paura dell'abbandono. Gli esercizi non interpretano il risultato del questionario, non definiscono la causa delle difficoltà individuali e non sostituiscono un supporto professionale.",
                            "https://www.amazon.it/-/en/Quaderno-esercizi-vincere-dipendenza-affettiva/dp/8859043735?dib=eyJ2IjoiMSJ9.irk_ZgbHxtWYpQlHEMJBtg.UBzXjHdrTLyO_2uEuX-sTiftnv6OK_3jaee0S836Ke0&dib_tag=se&keywords=9788859043737&qid=1790834471&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=105ac250eceb8b1a9bc64d6de34c76f2&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Costruzione e rottura dei legami affettivi",
                            "John Bowlby",
                            "Una selezione di lezioni e relazioni di John Bowlby che introduce i principi della teoria dell'attaccamento e il ruolo dei legami familiari nello sviluppo.",
                            "È un testo teorico e storico sullo sviluppo e sull'attaccamento, non una guida per valutare le proprie relazioni. Non permette di collegare automaticamente le esperienze infantili alle difficoltà attuali né di interpretare il risultato del questionario.",
                            "https://www.amazon.it/-/en/Costruzione-rottura-dei-legami-affettivi/dp/8832857928?dib=eyJ2IjoiMSJ9.InKuP-7GNobphDdSO0qYJQ.ET9F_vegG-bY1KmkGJSd-U016RzbGV-0Lr9q7N_NLWk&dib_tag=se&keywords=9788832857924&qid=1790834549&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=fb61acc7e308cfaed7022426c73fe760&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("intelligenza-linguistica", List.of(
                    new RecommendedReading(
                            "Formae mentis",
                            "Howard Gardner",
                            "Il testo di Howard Gardner presenta il modello delle intelligenze multiple, compresa l'intelligenza linguistica, e discute componenti, sviluppo e implicazioni educative.",
                            "È un saggio teorico sul modello delle intelligenze multiple, non un test personale. Non permette di misurare l'intelligenza linguistica, convalidare il questionario o dedurre capacità certificate dalle risposte.",
                            "https://www.amazon.it/-/en/Formae-mentis-Gardner/dp/8807882590?&linkCode=ll2&tag=spaziotest-21&linkId=88d2c865a87803234e80732e81ed7981&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Il cervello sintattico",
                            "Marco Tettamanti",
                            "Un'introduzione ai meccanismi sintattici del linguaggio, con riferimenti a psicolinguistica, neurolinguistica, acquisizione e funzionamento del cervello sintattico.",
                            "Approfondisce un ambito specifico del linguaggio e non misura la competenza linguistica nel suo insieme. Non interpreta le risposte al questionario e non consente di dedurre profili cognitivi o condizioni neurologiche individuali.",
                            "https://www.amazon.it/-/en/cervello-sintattico-Marco-Tettamanti/dp/8843096524?&linkCode=ll2&tag=spaziotest-21&linkId=6af8958af114aca19e783a6e376309a2&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("intelligenza-intrapersonale", List.of(
                    new RecommendedReading(
                            "Conoscere se stessi",
                            "Stephen M. Fleming",
                            "Un saggio divulgativo sulla metacognizione e sui modi in cui le persone valutano pensieri, decisioni e conoscenza di sé.",
                            "Tratta l'autoconsapevolezza e la metacognizione, non misura l'intelligenza intrapersonale e non interpreta le risposte al questionario. Non certifica accuratezza nel conoscere se stessi né sostituisce una valutazione professionale.",
                            "https://www.amazon.it/-/en/Conoscere-stessi-nuova-scienza-dellautoconsapevolezza/dp/8832854244?dib=eyJ2IjoiMSJ9.HUFrmIF3dCcJlbUdUjMJtw.zmPVBRAYM4Hvu4Sr8BDat1FmjmNV3ozj79EX6bkrPs0&dib_tag=se&keywords=9788832854244&qid=1790867502&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=e30aea70d285f9a2774b9f321c66af4e&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "L'identità personale",
                            "Massimo Marraffa e Cristina Meini",
                            "Un saggio di psicologia teorica e filosofia della mente su autocoscienza psicologica, identità narrativa e ruolo delle relazioni nella conoscenza di sé.",
                            "È una trattazione teorica sull'identità personale e sull'autocoscienza. Non propone un test dell'intelligenza intrapersonale, non traduce il risultato del questionario e non fornisce una lettura clinica individuale.",
                            "https://www.amazon.it/-/en/Lidentit%C3%A0-personale-Massimo-Marraffa/dp/884308268X?dib=eyJ2IjoiMSJ9.BPoc_UgYc5s099EHnTwwtg.TnwOrdvwXp8Y60S-Rupk-8t2-oQ3O9dru926hb6eocE&dib_tag=se&keywords=9788843082681&qid=1790867539&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=3456f6f5b3adbc62af06cac0094bf517&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("resilienza-psicologica", List.of(
                    new RecommendedReading(
                            "Resilienza e vulnerabilità psicologica nel corso dello sviluppo",
                            "Cristiano Inguglia e Alida Lo Coco",
                            "Un saggio accademico sulla resilienza e sulla vulnerabilità nel corso dello sviluppo, con attenzione a fattori di rischio e protezione, valutazione e adattamento psicosociale.",
                            "Si concentra sul corso dello sviluppo e sui contesti di vulnerabilità; non misura la resilienza della singola persona e non interpreta le risposte al questionario. Non permette di dedurre come una persona reagirà a un evento difficile.",
                            "https://www.amazon.it/-/en/Resilienza-vulnerabilit%C3%A0-psicologica-corso-sviluppo/dp/8815246010?dib=eyJ2IjoiMSJ9.ETfISa9uHT7RdlvY_UxYsw.JJ6CcwsMQ7PTpWPP6_vnhxhs4QLqYJfod212KA3gvj4&dib_tag=se&keywords=9788815246011&qid=1790877660&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=c94fae30ef4d613adca5a735b9e197c5&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Valutare la resilienza",
                            "Francisco Javier Fiz Pérez, Andrea Laudadio e Lavinia Mazzocchetti",
                            "Un volume che presenta il costrutto della resilienza, i principali modelli teorici e alcuni strumenti derivati da adattamenti italiani della letteratura internazionale.",
                            "È un testo tecnico su teorie e strumenti di valutazione, non una valutazione individuale. Gli strumenti descritti non convalidano il questionario dell’app e non permettono di tradurre il suo risultato in una misura clinica o predittiva.",
                            "https://www.amazon.it/-/en/Valutare-resilienza-Teorie-modelli-strumenti/dp/8843057499?dib=eyJ2IjoiMSJ9.0S3atonXxGGUflf51eSxEg.gj2_8O8lXYYXRzSvNZ_gQeL3lAIO8wMO8kcbUgokiKQ&dib_tag=se&keywords=9788843057498&qid=1790877750&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=7fc5c1988e0989afc8d3468e20760834&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("gelosia-partner", List.of(
                    new RecommendedReading(
                            "Psicologia della gelosia e dell'invidia",
                            "Valentina D'Urso",
                            "Un saggio di psicologia delle emozioni che affronta gelosia e invidia, includendo la gelosia amorosa, il triangolo relazionale, i contesti culturali e alcune strategie per fronteggiarne le conseguenze.",
                            "Tratta la gelosia in più contesti, non valuta una relazione specifica e non interpreta le risposte al questionario. Non consente di stabilire se la gelosia sia giustificata, problematica o causata da un singolo fattore.",
                            "https://www.amazon.it/-/en/Psicologia-della-gelosia-dellinvidia-Valentina/dp/8843069527?dib=eyJ2IjoiMSJ9.7ZeKAu3DFvEYdiI5H5lgTQ.jDzckXcuE0UXLyBnU2GndCYsC_x4ACQQC5ch-KQ_ZXs&dib_tag=se&keywords=9788843069521&qid=1790888457&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=2405d01038819ffa12e283ec1e53651a&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Relazioni d'amore",
                            "Otto F. Kernberg",
                            "Un saggio teorico sulle relazioni di coppia, la passione, la sessualità e le interazioni emotive tra partner, letto attraverso la teoria delle relazioni oggettuali.",
                            "È un testo teorico di orientamento psicoanalitico sulle relazioni amorose. Non misura la gelosia, non determina la qualità o la sicurezza di una relazione e non sostituisce un supporto professionale individuale o di coppia.",
                            "https://www.amazon.it/-/en/Relazioni-damore-Normalit%C3%A0-patologia-Kernberg/dp/8870783723?dib=eyJ2IjoiMSJ9.NWTRKD6LsqM-gsEVNzY2aw.ISItZ-tR3rAUcbz-AngomcmV7bJ1dvF9XiGfKGB-F30&dib_tag=se&keywords=9788870783728&qid=1790888517&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=73ec9f0d753e1a0927ad2e2d18f1f225&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("soddisfazione-vita", List.of(
                    new RecommendedReading(
                            "Psicologia della felicità e dell'infelicità",
                            "Igor Sotgiu",
                            "Un saggio che presenta teorie e ricerche psicologiche su felicità e infelicità, includendo il rapporto tra ricchezza economica e soddisfazione di vita, le emozioni quotidiane e le prospettive edonica ed eudaimonica.",
                            "Tratta concetti e risultati di ricerca a livello generale. Non misura la soddisfazione della singola persona, non determina le sue cause e non traduce il risultato del questionario in felicità, salute mentale o qualità di vita.",
                            "https://www.amazon.it/-/en/Psicologia-della-felicit%C3%A0-dellinfelicit%C3%A0-Nuova/dp/8829024031?dib=eyJ2IjoiMSJ9.MjTEmo39BidhqbOBD74bPQ.FR1TkSAbhB0yBs6mMhEf-mdD-0jR7ujQuM2gieuYBEo&dib_tag=se&keywords=9788829024032&qid=1790899283&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=c74e1335fae966c0c12968252028c1cd&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Filosofia e psicologia del benessere",
                            "Antonella Corradini, Nicolò Gaj e Giuseppe Lo Dico",
                            "Un testo introduttivo che mette in relazione filosofia e psicologia del benessere, discutendo edonismo, appagamento dei desideri, eudaimonia e modi con cui il benessere viene studiato e misurato.",
                            "È un testo teorico e didattico sul benessere. Non offre una lettura individuale del risultato, non stabilisce quali aspetti della vita debbano essere soddisfacenti e non sostituisce un supporto professionale.",
                            "https://www.amazon.it/-/en/Filosofia-psicologia-benessere-prospettiva-integrata/dp/8829023191?dib=eyJ2IjoiMSJ9.RVJ8Zp9xKjOL7ZrFvb6WKQ.0b6K_K6ol_zNwjzg9fxKHs1sj5mBiU2TDw3vlaHRGzc&dib_tag=se&keywords=9788829023196&qid=1790899342&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=f6e544ac601dece5a9ef827536a08d90&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("ptsd-adulti", List.of(
                    new RecommendedReading(
                            "Il disturbo post-traumatico da stress",
                            "Giuseppe Craparo",
                            "Un saggio che raccoglie riflessioni teoriche e dati di ricerca sul trauma e sul disturbo post-traumatico da stress, includendo dissociazione, alessitimia, neurobiologia e diversi approcci al trattamento.",
                            "È un testo teorico e clinico, non un mezzo per riconoscere autonomamente il disturbo post-traumatico da stress. Non conferma diagnosi, non interpreta il risultato del questionario e non sostituisce una valutazione o un percorso professionale.",
                            "https://www.amazon.it/-/en/disturbo-post-traumatico-stress-Giuseppe-Craparo/dp/8843067079?dib=eyJ2IjoiMSJ9.Nf-AD8XYVbS9N7wiJ2ZXFg.tYNV2UbsJePqHWzqmhQ0q1ohaI4Y4iDOosiq6NNNtf8&dib_tag=se&keywords=9788843067077&qid=1790910061&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=b988692eac3f37307616111f6d384696&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Il corpo accusa il colpo",
                            "Bessel van der Kolk",
                            "Un saggio che intreccia ricerca, pratica clinica e neuroscienze per discutere gli effetti del trauma su mente, corpo, memoria, relazioni e capacità di regolazione.",
                            "Presenta una prospettiva ampia sul trauma e sulle pratiche cliniche discusse dall’autore. Non permette di stabilire se una persona abbia un disturbo post-traumatico da stress, non indica un trattamento individuale e non sostituisce una valutazione professionale.",
                            "https://www.amazon.it/-/en/accusa-cervello-nellelaborazione-memorie-traumatiche/dp/8860307589?dib=eyJ2IjoiMSJ9.PREneTqS-iK_FleR5EN8Gg.YcTxNrhIA34URwKdX-GZuslqY-qUTTXe88lOGuIO6-Q&dib_tag=se&keywords=9788860307583&qid=1790910125&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=4da4d9a86b626fca7032fc7ee638772b&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("stili-attaccamento", List.of(
                    new RecommendedReading(
                            "La teoria dell'attaccamento",
                            "Jeremy Holmes",
                            "Un’introduzione alla teoria dell’attaccamento che ripercorre il lavoro di John Bowlby e discute sviluppi successivi, tra cui attaccamento disorganizzato, Adult Attachment Interview e studi sull’età adulta.",
                            "È un testo teorico sulla storia e sugli sviluppi della teoria dell’attaccamento. Non identifica lo stile di attaccamento di una persona, non interpreta il risultato del questionario e non sostituisce una valutazione professionale.",
                            "https://www.amazon.it/-/en/teoria-dellattaccamento-John-Bowlby-scuola/dp/8860309549?dib=eyJ2IjoiMSJ9.86dKY0ioEaXDubTe4WWh6w.ynjDL6SlCoY1G9urfXJpo1gEsSESPKSRVTutloK7IIk&dib_tag=se&keywords=9788860309549&qid=1790920895&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=161d63dfe4b225f702a95372414f0c70&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Una base sicura",
                            "John Bowlby",
                            "Una raccolta di contributi in cui Bowlby presenta la teoria dell’attaccamento, ricerche sullo sviluppo socioemotivo e alcune applicazioni cliniche della prospettiva dell’attaccamento.",
                            "È un testo clinico e teorico, non una guida per definire autonomamente il proprio stile di attaccamento o la qualità di una relazione. Non conferma diagnosi, non indica un trattamento individuale e non sostituisce un percorso professionale.",
                            "https://www.amazon.it/dp/8870780880?&linkCode=ll2&tag=spaziotest-21&linkId=f392f7d17c9023fcb03a53101a112701&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("limerenza", List.of(
                    new RecommendedReading(
                            "La dipendenza affettiva",
                            "Elena Cabras e Valeria Saladino",
                            "Un volume che raccoglie testimonianze e contributi su dipendenza affettiva, bisogno di conferme, dinamiche di manipolazione e violenza nelle relazioni.",
                            "Tratta dipendenza affettiva, manipolazione e violenza in contesti relazionali specifici. Non definisce la limerenza, non stabilisce se una persona abbia una dipendenza affettiva e non interpreta il risultato del questionario.",
                            "https://www.amazon.it/-/en/dipendenza-affettiva-Testimonianze-manipolazione-violenza/dp/8843096931?dib=eyJ2IjoiMSJ9.-oqawFMSyXcDoQ7S2FoyMQ.3gq44WQeZJdWZvSrvu9EHMdDlO_95G85GU9sk1HkWnU&dib_tag=se&keywords=9788843096930&qid=1790931651&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=363f8878e4685e1784128c00b34bf650&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Illusioni d'amore",
                            "Jole Baldaro Verde",
                            "Un saggio sulle motivazioni inconsce nella scelta del partner, sui cambiamenti delle relazioni amorose e su alcuni vissuti legati a innamoramento, sessualità e delusione.",
                            "È una prospettiva psicoanalitica sulle relazioni amorose. Non definisce la limerenza, non stabilisce se pensieri intensi o il legame con una persona configurino una dipendenza e non sostituisce una valutazione professionale.",
                            "https://www.amazon.it/-/en/Illusioni-damore-motivazioni-inconscie-partner/dp/886030475X?&linkCode=ll2&tag=spaziotest-21&linkId=1766a672c25ad065b8147ecfb12c1064&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("parentificazione", List.of(
                    new RecommendedReading(
                            "Riconoscere e superare la parentificazione",
                            "Rosa Il Grande",
                            "Un volume dedicato alla parentificazione, all’inversione dei ruoli nella relazione genitore-figlio e alle conseguenze che possono riguardare i bisogni evolutivi del minore.",
                            "È un testo di approfondimento sul fenomeno e sulle sue possibili conseguenze in contesti familiari diversi. Non permette di ricostruire la propria storia in modo definitivo, attribuire responsabilità individuali o interpretare il risultato del questionario.",
                            "https://www.amazon.it/-/en/Riconoscere-parentificazione-Strumenti-interventi-benessere/dp/8833597555?&linkCode=ll2&tag=spaziotest-21&linkId=a08bfe7b490282cd7e32e1a741e46271&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Young caregiver",
                            "Paola Limongelli",
                            "Una ricerca partecipativa sulle esperienze di bambini, bambine e adolescenti che assumono responsabilità di assistenza verso familiari in difficoltà, con attenzione ai loro bisogni di supporto.",
                            "Il tema degli young caregiver riguarda responsabilità di cura in specifici contesti familiari e non coincide automaticamente con la parentificazione. Il testo non permette di valutare una storia personale né di attribuire cause o colpe a familiari.",
                            "https://www.amazon.it/-/en/caregiver-partecipativa-adolescenti-impegnati-nellassistenza/dp/8859041430?&linkCode=ll2&tag=spaziotest-21&linkId=e87b6b57eee06ce12eefa0dbd07cfd03&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("gaslighting", List.of(
                    new RecommendedReading(
                            "Gabbie di parole",
                            "Carmela Mento, Giovanna Spatari e Maria Rosaria Anna Muscatello (a cura di)",
                            "Un volume sulle forme di violenza psicologica nelle relazioni di coppia, sulle dinamiche di potere e controllo e sui possibili percorsi di prevenzione e intervento.",
                            "È un testo per lo studio e le professioni d’aiuto: non permette di accertare fatti, attribuire intenzioni a una persona o stabilire se una relazione costituisca gaslighting.",
                            "https://www.amazon.it/-/en/Gabbie-parole-linguaggio-violenza-psicologica/dp/8835117976?&linkCode=ll2&tag=spaziotest-21&linkId=213da80691d35427f9fe5cd9a42b4a3c&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Gaslighting. Contro la manipolazione",
                            "Hélène Frappat",
                            "Un saggio che ripercorre il gaslighting dal cinema al dibattito contemporaneo, esaminandone le dimensioni culturali, sociali e politiche.",
                            "Propone una riflessione storico-culturale sul concetto, non una guida per riconoscere o dimostrare una dinamica in una relazione personale né un’alternativa al supporto professionale o ai servizi di tutela.",
                            "https://www.amazon.it/dp/8854530026?&linkCode=ll2&tag=spaziotest-21&linkId=54b3d0f50cfcc98cee17da8c98908b27&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("love-bombing", List.of(
                    new RecommendedReading(
                            "Love bombing. Il codice segreto della manipolazione",
                            "Roberta Lippi",
                            "Un libro che raccoglie sedici storie di love bombing e dinamiche di manipolazione in contesti diversi, dalle relazioni affettive al lavoro, alla famiglia e alle amicizie.",
                            "Racconta storie e contesti diversi: non permette di stabilire se attenzioni intense, un legame o il risultato del questionario dimostrino love bombing o altre forme di abuso.",
                            "https://www.amazon.it/dp/8817185485?&linkCode=ll2&tag=spaziotest-21&linkId=062ac2354277882d2fb782386f4c37b5&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Gabbie di parole",
                            "Carmela Mento, Giovanna Spatari e Maria Rosaria Anna Muscatello (a cura di)",
                            "Un volume sulle forme di violenza psicologica nelle relazioni di coppia, sulle dinamiche di potere e controllo e sui possibili percorsi di prevenzione e intervento.",
                            "È un testo per lo studio e le professioni d’aiuto: tratta il love bombing nel quadro più ampio della violenza psicologica, ma non accerta fatti, intenzioni o il significato di una relazione personale.",
                            "https://www.amazon.it/dp/8835117976?&linkCode=ll2&tag=spaziotest-21&linkId=7e7f77fb0defa14da9f22461c9dd0d18&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("breadcrumbing", List.of(
                    new RecommendedReading(
                            "Amore tecnoliquido",
                            "Tonino Cantelmi e Valeria Carpino",
                            "Un saggio sulle forme contemporanee di relazione mediate dal digitale; nell'indice affronta anche breadcrumbing, ghosting, zombieing, orbiting e benching.",
                            "Offre una lettura generale dei cambiamenti relazionali nell'era digitale. Non permette di stabilire le intenzioni di una persona, etichettare un rapporto o interpretare il risultato del questionario.",
                            "https://www.amazon.it/dp/8891791695?&linkCode=ll2&tag=spaziotest-21&linkId=19b3b2ca4aff212ba96be60c6e21fac9&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "D'amore e non d'accordo",
                            "Julie Schwartz Gottman e John M. Gottman",
                            "Un testo sulle modalità con cui le coppie possono affrontare i conflitti e riconoscere bisogni e comunicazione nella relazione.",
                            "Non riguarda specificamente il breadcrumbing e non permette di dedurre il significato di contatti intermittenti, fare diagnosi di una relazione o interpretare il risultato del questionario.",
                            "https://www.amazon.it/dp/8832857170?&linkCode=ll2&tag=spaziotest-21&linkId=76e36ca5217e13b75a60b97c27ca374a&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("orbiting", List.of(
                    new RecommendedReading(
                            "Amore tecnoliquido",
                            "Tonino Cantelmi e Valeria Carpino",
                            "Un saggio sulle forme contemporanee di relazione mediate dal digitale; nell'indice affronta anche ghosting, zombieing, orbiting, benching e breadcrumbing.",
                            "Offre una lettura generale dei cambiamenti relazionali nell'era digitale. Non permette di stabilire le intenzioni di una persona, etichettare un rapporto o interpretare il risultato del questionario.",
                            "https://www.amazon.it/dp/8891791695?&linkCode=ll2&tag=spaziotest-21&linkId=719dd0c057c512241f3a9a05e4a77b1f&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "La crisi della coppia",
                            "Maurizio Andolfi (a cura di)",
                            "Un volume che affronta costruzione, sviluppo, crisi e rottura delle relazioni di coppia, incluse separazione e divorzio.",
                            "Non riguarda specificamente l'orbiting né consente di dedurre il significato di una presenza online o di definire una situazione personale come crisi di coppia.",
                            "https://www.amazon.it/dp/8870786056?&linkCode=ll2&tag=spaziotest-21&linkId=78c038f0ee9ebc7d3649ae9674a01046&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("fomo", List.of(
                    new RecommendedReading(
                            "Fomo Sapiens",
                            "Patrick J. McGinnis",
                            "Un saggio divulgativo che presenta i concetti di FOMO e FOBO e invita a riflettere su scelte, alternative percepite e social network.",
                            "È una prospettiva divulgativa e di auto-riflessione, non un testo clinico: non stabilisce se una persona abbia un uso problematico dei social e non interpreta le risposte al questionario.",
                            "https://www.amazon.it/-/en/Sapiens-Impara-decidere-travolgere-possibili/dp/8817154695?dib=eyJ2IjoiMSJ9.rtu8DsRBVM9XHiKxMc9bJA.FLu9bzeh6bIzmw2yN87DPAw3PsO7zAouLahWRHJ-z1E&dib_tag=se&keywords=9788817154697&qid=1790845243&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=eecd9fe20e80aca3ab96b9851cb8da7c&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Minimalismo digitale",
                            "Cal Newport",
                            "Un saggio divulgativo sul ripensare il rapporto con tecnologie, dispositivi e distrazioni, attraverso la proposta del minimalismo digitale.",
                            "Non è un libro specifico sulla FOMO e propone una cornice di auto-riflessione: non determina un uso problematico della tecnologia, non interpreta il risultato del questionario e non sostituisce un supporto professionale.",
                            "https://www.amazon.it/-/en/Minimalismo-digitale-Rimettere-propria-distrazioni/dp/8836200680?&linkCode=ll2&tag=spaziotest-21&linkId=f06843b0b7977dd06ed76bb163e8855c&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("tratti-borderline-adulti", List.of(
                    new RecommendedReading(
                            "Superare il Disturbo Borderline di Personalità",
                            "Valerie Porr",
                            "Una guida rivolta soprattutto a familiari e persone vicine, che presenta il disturbo borderline di personalità, i trattamenti psicosociali e alcune strategie di comunicazione e coping.",
                            "È una guida per familiari e clinici, non uno strumento per riconoscere o confermare una diagnosi. Le strategie proposte non sostituiscono una valutazione, un piano di cura o indicazioni professionali individuali.",
                            "https://www.amazon.it/-/en/Superare-disturbo-borderline-personalit%C3%A0-familiari/dp/8859023246?dib=eyJ2IjoiMSJ9.2_fvHdqHEytQ7F-WJAbBZQ.-gwtzzRMNbMD2IjD4rOEWNVzYBdA1D99_dng3vFZ4aE&dib_tag=se&keywords=9788859023241&qid=1790823600&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=8b4fb798187b5fe3a851b6abd4fbd470&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Una vita degna di essere vissuta",
                            "Marsha M. Linehan",
                            "Un'autobiografia in cui Marsha Linehan racconta il proprio percorso personale e professionale e la nascita della terapia dialettico-comportamentale (DBT).",
                            "È un racconto autobiografico, non un manuale di auto-aiuto né una guida per autovalutarsi. La storia dell'autrice non permette di interpretare il risultato del questionario o di indicare un trattamento personale.",
                            "https://www.amazon.it/-/en/Una-vita-degna-essere-vissuta/dp/8832852748?dib=eyJ2IjoiMSJ9.58RRoUggnUMpJxfah6HfbQ._E8-rPynjV8eQVxdr5fWj5Qo7Xq1HsLxElm1Zu7h-WA&dib_tag=se&keywords=9788832852745&qid=1790823665&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=e6b2b432de6199eae87c980f490f60ce&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("autosabotaggio", List.of(
                    new RecommendedReading(
                            "Basta autosabotaggio!",
                            "Judy Ho",
                            "Un manuale divulgativo che propone un percorso in sei passaggi per riconoscere abitudini e pensieri controproducenti e riflettere sui propri obiettivi.",
                            "Le attività proposte sono materiali di auto-aiuto: non interpretano il risultato del questionario, non stabiliscono le cause individuali dell'autosabotaggio e non sostituiscono una valutazione professionale.",
                            "https://www.amazon.it/dp/885902420X?&linkCode=ll2&tag=spaziotest-21&linkId=4090807f63b50972cba6f1d7f91858a1&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Il piccolo sabotatore dentro di noi",
                            "Michaela Muthig",
                            "Una guida divulgativa che usa la metafora del sabotatore interiore per esplorare auto-ostacoli, autocritica e difficoltà a portare avanti progetti importanti.",
                            "La metafora del sabotatore è una cornice divulgativa e non identifica una parte della personalità, una diagnosi o una spiegazione certa delle difficoltà individuali.",
                            "https://www.amazon.it/-/en/piccolo-sabotatore-dentro-noi/dp/8807895331?dib=eyJ2IjoiMSJ9.4n1pMd7_ez6MaPXuVyO6Tg.3gRgcc7HhdINU9-ClJ5LvK_UvJ8zRw7fvFgFUc-jI_0&dib_tag=se&keywords=9788807895333&qid=1790812819&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=8af3aafcf014e4d161c94fa6105a8649&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("sindrome-impostore", List.of(
                    new RecommendedReading(
                            "La sindrome dell'impostore",
                            "Sandi Mann",
                            "Una guida divulgativa che descrive il fenomeno dell'impostore, l'attribuzione dei risultati alla fortuna e il timore di essere smascherati, con spunti pratici di riflessione.",
                            "Il volume propone una cornice divulgativa e non consente di interpretare il risultato del questionario, formulare una diagnosi o dedurre le cause individuali di un senso di inadeguatezza.",
                            "https://www.amazon.it/dp/8807091496?&linkCode=ll2&tag=spaziotest-21&linkId=89257714000222a43ca77fb6a004d832&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Pensavo di essere io...",
                            "Florencia Di Stefano-Abichain",
                            "Un libro che intreccia l'esperienza personale dell'autrice e una proposta divulgativa sulla paura di essere smascherati, l'inadeguatezza e l'autostima.",
                            "Parte da un vissuto personale e da una proposta divulgativa: non permette di interpretare il risultato del questionario né sostituisce una valutazione o un supporto professionale.",
                            "https://www.amazon.it/dp/8850266235?&linkCode=ll2&tag=spaziotest-21&linkId=d00c6c6024dd48c6d63ef4f70b384411&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("triangolazione-subita", List.of(
                    new RecommendedReading(
                            "Perché non ci capiamo?",
                            "Mauro Cason",
                            "Una guida divulgativa sulla comunicazione interpersonale, sui messaggi indiretti e sui giochi relazionali in famiglia, nella coppia e in altri contesti.",
                            "Il volume tratta la comunicazione in generale: non permette di attribuire intenzioni a terze persone o di interpretare il risultato del questionario.",
                            "https://www.amazon.it/-/en/capiamo-relazionali-psicologici-meccanismi-comunicazione/dp/8856836319?crid=1GRPCXKGJ3J5W&dib=eyJ2IjoiMSJ9.ehzf8PHMuIjJucmCpuBa7Q.9YAEy8bXh2Z2MTcnUGdYzFm2rl1A1iT5S16ee_pMtAk&dib_tag=se&keywords=9788856836318&qid=1791378217&sprefix=9788856836%2Caps%2C186&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=cc495fa51ddc232c1e47a4e8652989cf&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "La crisi della coppia",
                            "Maurizio Andolfi (a cura di)",
                            "Un volume specialistico che considera costruzione, crisi e rottura della coppia da una prospettiva sistemico-relazionale.",
                            "Si concentra sulla coppia, non su ogni forma di triangolazione; non consente di stabilire che una terza persona stia manipolando una relazione concreta.",
                            "https://www.amazon.it/-/en/crisi-della-coppia-prospettiva-sistemico-relazionale/dp/8870786056?dib=eyJ2IjoiMSJ9.3A0pavkCxt9f9EexPy4GBg.G2jtVTxDmjzvaysdU_EDg9pifeu_UznC1E9JqX8Qfk0&dib_tag=se&keywords=9788870786057&qid=1791378446&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=1721a2446fbe564737393750396f800b&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("invalidazione-emotiva-subita", List.of(
                    new RecommendedReading(
                            "Relazioni in armonia",
                            "Enrico Cheli",
                            "Una guida divulgativa su ascolto, empatia, espressione dei bisogni e gestione costruttiva dei conflitti nelle relazioni.",
                            "Tratta la comunicazione in generale, non l'invalidazione emotiva come costrutto specifico; gli esercizi non interpretano il risultato del questionario.",
                            "https://www.amazon.it/-/en/Relazioni-armonia-Sviluppare-lintelligenza-comunicative/dp/8846456181?dib=eyJ2IjoiMSJ9.Lbb_6Rqi4d04okoZiU_ueg.9g_XLRST4fIuSan6j8x-5PvQc0g-KkTIGUjwH0X4hDg&dib_tag=se&keywords=9788846456182&qid=1791464581&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=ad4ba4bf9efbf3574b944fbabd77240d&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Gabbie di parole",
                            "Carmela Mento, Giovanna Spatari e Maria Rosaria Anna Muscatello (a cura di)",
                            "Un volume specialistico sul linguaggio della violenza psicologica, sulle dinamiche di potere e controllo nella coppia e sulla prevenzione.",
                            "Esamina situazioni più gravi della comune invalidazione emotiva: una risposta svalutante o un disaccordo non provano abuso, né questo libro consente di valutare una relazione individuale.",
                            "https://www.amazon.it/-/en/Gabbie-parole-linguaggio-violenza-psicologica/dp/8835117976?dib=eyJ2IjoiMSJ9.v66qeXy715yEAn0IwoDIeg.M9NFc-n01b1iRqtLE7GxHRetNbPFwNK85DBVFXg1Nns&dib_tag=se&keywords=9788835117971&qid=1791464626&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=7b2831c8327e2fc26a27fe008e9edca7&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("tratti-evitanti-personalita-adulti", List.of(
                    new RecommendedReading(
                            "Ansia sociale",
                            "Pietro Grimaldi (a cura di)",
                            "Un manuale clinico che tratta sia l'ansia sociale sia il disturbo evitante di personalità, con capitoli sulle differenze e sui percorsi terapeutici.",
                            "È destinato soprattutto a professionisti e non consente di interpretare il risultato del questionario o formulare una diagnosi personale.",
                            "https://www.amazon.it/-/en/sociale-Clinica-prospettiva-cognitivista-integrata/dp/8891788392?dib=eyJ2IjoiMSJ9.OQsxGXYfBpiHVOyVLQ2c7g.vU98dsmcMukDp5r75ptLkn5_T0qiCBOGaf9iZsu3lwY&dib_tag=se&keywords=9788891788399&qid=1791550954&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=1d025102f66d9dc1b09c967078a23e08&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Stop all'ansia sociale. Strategie per affrontare e gestire la timidezza",
                            "Nicola Marsigli",
                            "Una guida di auto-aiuto su timore del giudizio, ansia anticipatoria ed evitamento nelle situazioni sociali, con esercizi basati sulla terapia cognitivo-comportamentale.",
                            "Riguarda l'ansia sociale, che non coincide con il disturbo evitante di personalità; gli esercizi non diagnosticano né sostituiscono un supporto professionale.",
                            "https://www.amazon.it/-/en/allansia-sociale-Strategie-affrontare-timidezza/dp/8859016339?dib=eyJ2IjoiMSJ9.JKTYAqEHzOcxkdSH2jJXyQ.JLCrSqfn71eh-Ztbx8hreFDqgslXUp-tV5NsTrgS1J4&dib_tag=se&keywords=9788859016335&qid=1791550997&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=eeee0b6d6f9ea9fd51c357bde0eff829&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("disponibilita-emotiva", List.of(
                    new RecommendedReading(
                            "Stringimi forte",
                            "Sue Johnson",
                            "Una lettura sulle conversazioni e sugli scambi emotivi nella coppia, con storie ed esercizi ispirati alla terapia focalizzata sulle emozioni.",
                            "Riguarda principalmente la coppia e propone un modello specifico: non misura la disponibilità emotiva individuale né interpreta il risultato del questionario.",
                            "https://www.amazon.it/-/en/Stringimi-forte-Sette-passi-damore/dp/883285449X?dib=eyJ2IjoiMSJ9.DNEfdrvtejL908doTIZGRQ.cgCkGZWWMKJiqorz_TCMrn34v9A8-WUCOVks_4iGf4o&dib_tag=se&keywords=9788832854497&qid=1791637384&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=c8a4a4df58a5894ad6ff11e4be03926a&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Relazioni in armonia",
                            "Enrico Cheli",
                            "Una guida divulgativa sull'ascolto, l'empatia e l'espressione dei bisogni nelle relazioni personali e in altri contesti.",
                            "Tratta la comunicazione in generale; non definisce un livello di disponibilità emotiva, non interpreta il test e non sostituisce un confronto professionale.",
                            "https://www.amazon.it/-/en/Relazioni-armonia-Sviluppare-lintelligenza-comunicative/dp/8846456181?dib=eyJ2IjoiMSJ9.Lbb_6Rqi4d04okoZiU_ueg.9g_XLRST4fIuSan6j8x-5PvQc0g-KkTIGUjwH0X4hDg&dib_tag=se&keywords=9788846456182&qid=1791637432&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=01df2beca0ea24d1f54e01b3d73e6565&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("situationship", List.of(
                    new RecommendedReading(
                            "L'epoca delle relazioni in crisi (e come uscirne)",
                            "Enrico Cheli",
                            "Una lettura sulle trasformazioni delle relazioni e delle aspettative reciproche, con spunti per comunicare anche nella coppia.",
                            "Tratta molti contesti relazionali e non definisce né valuta una situationship; l'assenza di un'etichetta non rende automaticamente problematica una relazione.",
                            "https://www.amazon.it/-/en/Lepoca-relazioni-uscirne-Coppia-famiglia/dp/8820413647?dib=eyJ2IjoiMSJ9.Q6lBg_FxpwcvB62chW8Hhw.4gHmFszEUQ5JJpWkGHNJjsYq7_29hGVjjACs_ebamLY&dib_tag=se&keywords=9788820413644&qid=1791810167&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=1343f5fe9261d105cf3f103b2ab53cf7&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Relazioni in armonia",
                            "Enrico Cheli",
                            "Una guida divulgativa con esercizi su ascolto, espressione dei bisogni, comunicazione assertiva e gestione dei conflitti.",
                            "Riguarda la comunicazione in vari rapporti e non indica quali accordi o quale grado di impegno siano giusti per una relazione specifica.",
                            "https://www.amazon.it/-/en/Relazioni-armonia-Sviluppare-lintelligenza-comunicative/dp/8846456181?dib=eyJ2IjoiMSJ9.Lbb_6Rqi4d04okoZiU_ueg.9g_XLRST4fIuSan6j8x-5PvQc0g-KkTIGUjwH0X4hDg&dib_tag=se&keywords=9788846456182&qid=1791810202&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=8f7295a9db103bd10525de617ee5a51e&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("esperienze-avverse-infanzia", List.of(
                    new RecommendedReading(
                            "Trauma e psicopatologia",
                            "Stefano Vicari (a cura di)",
                            "Un volume specialistico sui possibili effetti delle esperienze traumatiche in età evolutiva e sugli interventi rivolti a bambini e adolescenti.",
                            "È destinato soprattutto a professionisti: le esperienze avverse non comportano necessariamente un trauma o un disturbo e il libro non interpreta una storia individuale.",
                            "https://www.amazon.it/-/en/psicopatologia-Biologia-clinica-prospettive-evolutiva/dp/8859032024?dib=eyJ2IjoiMSJ9.REVefUYuPma55I0iOgwEaA.ml96M06tw5UQyyVa7uCxnlixHalR5faiZ6Jqho1vzrQ&dib_tag=se&keywords=9788859032021&qid=1791982879&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=ab6f22da96b5513d5e76b39ba80477fe&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Il corpo accusa il colpo",
                            "Bessel van der Kolk",
                            "Un saggio divulgativo sulle memorie traumatiche e sulle connessioni tra esperienza, corpo e relazioni, con casi clinici e prospettive di trattamento.",
                            "Tratta il trauma in senso più ampio delle ACEs; i casi e le spiegazioni proposte non prevedono l'esito di una singola storia infantile e non consentono autodiagnosi.",
                            "https://www.amazon.it/-/en/accusa-cervello-nellelaborazione-memorie-traumatiche/dp/8860307589?dib=eyJ2IjoiMSJ9.PREneTqS-iK_FleR5EN8Gg.YcTxNrhIA34URwKdX-GZuslqY-qUTTXe88lOGuIO6-Q&dib_tag=se&keywords=9788860307583&qid=1791982900&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=6aa925969ba42d288a2206393c64e80f&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("codipendenza-relazionale", List.of(
                    new RecommendedReading(
                            "Se la coppia è in crisi",
                            "Russ Harris",
                            "Una guida basata sull'ACT per riflettere su valori, comunicazione, cura di sé e confini nella relazione di coppia.",
                            "Riguarda le difficoltà di coppia attraverso un modello specifico: non definisce la codipendenza, non interpreta il questionario e non indica se restare in una relazione.",
                            "https://www.amazon.it/-/en/riconcilia-differenze-relazione-lAcceptance-Commitment/dp/883517645X?dib=eyJ2IjoiMSJ9.0Rkq-bgm_2HOKZEciCY09g.ZLvj9O-Bqmn__IeRpeg5LVguiFIwGK9rhPX_2j5VNoc&dib_tag=se&keywords=9788835176459&qid=1791896509&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=dd99ca2a9e95223ef5c4c81abfeedfe9&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Rispettati! Affermare se stessi senza sensi di colpa",
                            "Gianfranco Damico",
                            "Una lettura divulgativa sull'assertività e sulla definizione dei propri confini e obiettivi nei rapporti con gli altri.",
                            "Non riguarda specificamente la codipendenza o la coppia: non tutte le concessioni sono dannose e il libro non interpreta il risultato del test.",
                            "https://www.amazon.it/-/en/Rispettati-Affermare-stessi-senza-sensi/dp/8807091526?dib=eyJ2IjoiMSJ9.UQtBZTd0nbybk9VmCH2lbg.lK4dQ7tw4X5pQlJfs4M6NHLqV-X8bq8wHO9XHrac5Jw&dib_tag=se&keywords=9788807091520&qid=1791896548&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=9d4d479f34c5c7571dbc3cd18e3215ec&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("alessitimia", List.of(
                    new RecommendedReading(
                            "Alessitimia. I progressi della ricerca, della teoria e della pratica clinica",
                            "Olivier Luminet, R. Michael Bagby e Graeme J. Taylor (a cura di)",
                            "Un volume specialistico che raccoglie ricerche sul costrutto, sulla sua valutazione e sui rapporti con linguaggio, consapevolezza corporea e regolazione emotiva.",
                            "È rivolto soprattutto a professionisti e ricercatori: non serve a interpretare il risultato del questionario né a formulare un'autodiagnosi.",
                            "https://www.amazon.it/-/en/Alessitimia-progressi-ricerca-pratica-clinica/dp/883625005X?dib=eyJ2IjoiMSJ9.zCPqPxw_OVdIYEZNKK7JVA.u73Z_fMXOsrYgfhAk7vc143WeMegtTFSqlgXcXgKr7Y&dib_tag=se&keywords=9788836250059&qid=1791723733&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=4dcd9ac467fb607944164bfa0a14e623&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Allenamento emotivo",
                            "Sara Salzano e Massimiliano Conson",
                            "Un quaderno di esercizi sulla regolazione delle emozioni che include attività per riconoscerle ed esprimerle.",
                            "Tratta abilità emotive più ampie dell'alessitimia: gli esercizi non misurano il costrutto, non interpretano il test e non sostituiscono un supporto professionale.",
                            "https://www.amazon.it/-/en/Allenamento-Programma-auto-aiuto-regolazione-espansione/dp/8835175941?dib=eyJ2IjoiMSJ9.mTlB618v8arorYoZ2ZS98g.9wPDDotHwQqi2wvpLYaSRUsZT-ONTCuGVyOafP8CXUk&dib_tag=se&keywords=9788835175940&qid=1791723862&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=c5d2e3915da6ed2a38d0e8bdabb3bb8a&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("burnout-percepito", List.of(
                    new RecommendedReading(
                            "Burnout e organizzazione",
                            "Christina Maslach e Michael P. Leiter",
                            "Un'analisi del burnout nel contesto lavorativo, con attenzione al carico, all'autonomia, ai riconoscimenti, alle relazioni, all'equità e ai valori nell'organizzazione.",
                            "È un testo basato su uno specifico modello e rivolto anche a professionisti: non valida il questionario dell'app e non permette di attribuire una causa alle singole risposte.",
                            "https://www.amazon.it/-/en/Burnout-organizzazione-Modificare-strutturali-demotivazione/dp/8879463349?dib=eyJ2IjoiMSJ9.IUgOm1dEiAAoa1T86UMM1A.fVB78PPRuuVcN7ZMzpn6kjzfWCi3O0qvLFgZl3WE38I&dib_tag=se&keywords=9788879463348&qid=1792069368&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=f4327bf1b556b0af183a990b9dd7067d&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Mindful Self-Compassion per il burnout",
                            "Kristin Neff e Christopher Germer",
                            "Una guida con pratiche di auto-compassione per riflettere sul rapporto con lo stress e l'esaurimento, anche nei contesti di lavoro.",
                            "Le pratiche personali non sostituiscono interventi sulle condizioni lavorative né un supporto professionale quando necessario; il libro non interpreta il risultato del test.",
                            "https://www.amazon.it/-/en/self-compassion-burnout-Strumenti-ritrovare-prosciugato/dp/8835187583?dib=eyJ2IjoiMSJ9.rgKMrHEAVx68z2Yibx9woQ.9rjzE6zGhtlPkDtLCqVTq2vuuEdnMfy17fdkI8ogf7c&dib_tag=se&keywords=9788835187585&qid=1792069442&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=4df54de20f9f30b5963afc7ed7fdd054&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("empatia-percepita", List.of(
                    new RecommendedReading(
                            "Sentire l'altro",
                            "Laura Boella",
                            "Una riflessione filosofica sull'empatia e sui diversi modi di incontrare e comprendere l'esperienza di un'altra persona nelle relazioni.",
                            "È un saggio filosofico, non un manuale di valutazione: non misura le capacità empatiche né interpreta le risposte al questionario.",
                            "https://www.amazon.it/-/en/Sentire-laltro-Conoscere-praticare-lempatia/dp/8860300169?dib=eyJ2IjoiMSJ9.3yZ-HtYGJJoSmqz_Xcms7g.fC3EbFyj1BhBEIehf9tNe0vfbuSBDZySuifNLwVJbeU&dib_tag=se&keywords=9788860300164&qid=1792155776&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=5c9fd21dfd67a40cf43f847237609bb4&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Empatia versus benevolenza",
                            "Paolo Contini e Maria Sinatra (a cura di)",
                            "Un volume interdisciplinare che esplora le diverse definizioni di empatia e le distingue da benevolenza, simpatia, compassione e altruismo.",
                            "È una raccolta accademica, non una guida personale: non certifica l'empatia di chi legge e non valida il questionario dell'app.",
                            "https://www.amazon.it/-/en/Empatia-versus-benevolenza-Paolo-Contini/dp/8835174902?dib=eyJ2IjoiMSJ9.U4_quQqk4K3AYPWbg12hmw.CtdGRtNVI65S9HOrsLCFrOY93y1zzSJisppY9Ri1Nm0&dib_tag=se&keywords=9788835174905&qid=1792155798&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=8db41c9f98b9e01e5337894ff238cbfa&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("introversione-estroversione", List.of(
                    new RecommendedReading(
                            "Quiet. Il potere degli introversi in un mondo che non sa smettere di parlare",
                            "Susan Cain",
                            "Un saggio divulgativo su esperienze di introversione e aspettative sociali che spesso privilegiano l'estroversione.",
                            "È una prospettiva narrativa centrata sull'introversione: non descrive tutte le persone, non misura un tratto e non interpreta il risultato del questionario.",
                            "https://www.amazon.it/-/en/Quiet-potere-introversi-smettere-parlare/dp/8845294064?dib=eyJ2IjoiMSJ9.RRpUyuhVn-Z4b1K5zbS8QA.-5c346Pj68Eabc6I1Px_73V-y-U4Qs8mIqhBaFFAXSk&dib_tag=se&keywords=9788845294068&qid=1792242160&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=574739eec7aff000f4754cd9f3ca7b94&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Psicologia della personalità. Prospettive e applicazioni",
                            "Patrizia Steca",
                            "Un manuale che colloca i tratti individuali, inclusa l'estroversione, nel quadro dei modelli e della ricerca sulla personalità.",
                            "È una lettura accademica più ampia del tema introversione-estroversione: non è una guida personale e non valida né interpreta il questionario dell'app.",
                            "https://www.amazon.it/-/en/Psicologia-personalit%C3%A0-Prospettive-applicazioni-espansione/dp/8832855623?dib=eyJ2IjoiMSJ9.nJBhAIKo0RZl51FJjqG9aw.ka0mKZSJP4gfXJkmAKTxEE43jE0WeBblIFij59ZpWHg&dib_tag=se&keywords=9788832855623&qid=1792242177&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=68293ec8a6829375f5f7bab2ef323f53&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("dismorfofobia", List.of(
                    new RecommendedReading(
                            "Disturbo di dismorfismo corporeo. Assessment, diagnosi e trattamento",
                            "Antonio Scarinci e Roberto Lorenzini",
                            "Un manuale clinico italiano dedicato alla comprensione, alla valutazione professionale e al trattamento del disturbo di dismorfismo corporeo.",
                            "È rivolto a professionisti e ricercatori: non è uno strumento per autodiagnosticarsi, non interpreta il questionario dell'app e non sostituisce una valutazione professionale.",
                            "https://www.amazon.it/-/en/Disturbo-dismorfismo-corporeo-Assessment-trattamento/dp/8859008271?dib=eyJ2IjoiMSJ9.DSgGkoTFWsH5gSg7oSwiWg.u-Y452-hOluqXQk7Kl04hc00ZR2XwoL5c4mO_siyK2o&dib_tag=se&keywords=9788859008279&qid=1792501346&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=f604d262fb80f2ba23f2ac6372b8455e&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Sotto la pelle. Psicoanalisi delle modificazioni corporee",
                            "Alessandra Lemma",
                            "Una lettura clinica sull'immagine corporea e sulle modificazioni del corpo, che dedica spazio anche al disturbo di dismorfismo corporeo.",
                            "Adotta una prospettiva psicoanalitica più ampia del tema della pagina: tatuaggi, piercing o chirurgia estetica non indicano di per sé un disturbo e il libro non valida il questionario.",
                            "https://www.amazon.it/-/en/Sotto-pelle-Psicoanalisi-modificazioni-corporee/dp/8860303982?dib=eyJ2IjoiMSJ9.Zvwcj26ubOU7f1jR4Ity4w.nP5kzxzJ7QuHAcBZ4-GsPNFiag-YyF0TuR7ewpfYQG8&dib_tag=se&keywords=9788860303981&qid=1792501383&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=0c53cc18013c32e64a3cee7b1c95d870&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("bisogno-controllo", List.of(
                    new RecommendedReading(
                            "L'incertezza. Imparare a gestire l'ignoto",
                            "Sam Conniff e Katherine Templar-Lewis",
                            "Un saggio divulgativo sul rapporto con l'incertezza quotidiana e sulle reazioni agli eventi che non possiamo prevedere.",
                            "Propone esempi ed esercizi generali: non misura il bisogno di controllo, non interpreta il risultato del questionario e non garantisce benefici individuali.",
                            "https://www.amazon.it/-/en/Lincertezza-Imparare-gestire-lignoto-Conniff/dp/B0GHSYH7CB?dib=eyJ2IjoiMSJ9.9YKwCdV8bA85x6koxl9LHQ.5KOBuZC4C39vReDE_oVRuL8PjPAV7A0VIHyxT_6oXEA&dib_tag=se&keywords=9791255741275&qid=1792587732&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=4b6615b8e9bd205463402533d4857b1f&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Se il mondo ti crolla addosso. Imparare a veleggiare tra le ondate della vita",
                            "Russ Harris, con presentazione all'edizione italiana di Giovambattista Presti",
                            "Una guida basata sull'Acceptance and Commitment Therapy per affrontare cambiamenti e difficoltà imprevisti, distinguendo ciò su cui si può agire da ciò che resta incerto.",
                            "Parla di crisi e dolore in generale, non specificamente del bisogno di prevedibilità: non è un trattamento personalizzato e non valida il questionario.",
                            "https://www.amazon.it/-/en/crolla-addosso-Imparare-veleggiare-ondate/dp/8859026199?dib=eyJ2IjoiMSJ9.P6IoQPOohHxjf4WLqbzz1w.nIFpXzvQhZopbeMfE10MT2gnQjeC8WeMC7EfJxmFT5c&dib_tag=se&keywords=9788859026198&qid=1792587833&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=4196c9a2bc39133d0047da13ac44ae1c&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("camaleonte-sociale", List.of(
                    new RecommendedReading(
                            "Come essere assertivi in ogni situazione",
                            "Sue Hadfield e Gill Hasson",
                            "Una guida pratica su come comunicare bisogni e limiti, gestire aspettative e critiche in contesti personali e professionali.",
                            "Tratta l'assertività, non misura l'adattamento sociale e non implica che cambiare registro sia un problema. Le strategie richiedono attenzione alla sicurezza e al margine di scelta.",
                            "https://www.amazon.it/dp/882041323X?&linkCode=ll2&tag=spaziotest-21&linkId=0af31b59693e585538dfa1e033907cef&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Manuale di assertività. Teoria e pratica delle abilità relazionali: alla scoperta di sé e degli altri",
                            "Roberto Anchisi e Mia Gambotto Dessy",
                            "Un manuale che approfondisce le abilità relazionali e l'espressione di sé senza prevaricare o soffocare i propri bisogni.",
                            "È un testo tecnico, più ampio della presentazione sociale descritta nel test; non interpreta il questionario né rende l'assertività una misura di autenticità.",
                            "https://www.amazon.it/-/en/Manuale-assertivit%C3%A0-pratica-abilit%C3%A0-relazionali/dp/8820414295?dib=eyJ2IjoiMSJ9.RqrSkEC_CKmKX4ORiK7h_A.-PdBQ8mWXkS4P4q4APw794jGMqp4zuYsRhpF8BAvmGw&dib_tag=se&keywords=9788820414290&qid=1792760425&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=51b6de94f726efc01b3b3143cff7eae5&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("rinforzo-intermittente-relazioni", List.of(
                    new RecommendedReading(
                            "Se la coppia è in crisi",
                            "Russ Harris (a cura di Francesca Scaglia e Massimo Ronchei)",
                            "Una guida pratica per osservare i conflitti, chiarire i bisogni e scegliere come rispondere alle differenze nella coppia.",
                            "Non studia il rinforzo intermittente nelle coppie e non permette di attribuire intenzioni al partner. Gli esercizi di confronto non vanno applicati senza considerare la sicurezza in presenza di controllo o violenza.",
                            "https://www.amazon.it/dp/883517645X?th=1&linkCode=ll2&tag=spaziotest-21&linkId=1e5fe6081a1de2f7e916d85fc1cfc99f&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Legami che fanno soffrire",
                            "Patrizia Velotti (a cura di)",
                            "Una raccolta di contributi sulle dinamiche affettive e sui percorsi di intervento nelle relazioni di coppia violente.",
                            "Riguarda situazioni di violenza: non è trasferibile a ogni relazione incerta e non prova che l'alternanza di vicinanza e distanza derivi da rinforzo intermittente o da intenzioni manipolative.",
                            "https://www.amazon.it/dp/8815240357?th=1&linkCode=ll2&tag=spaziotest-21&linkId=035a766dd504710d49c5243648d09de2&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("guilt-tripping", List.of(
                    new RecommendedReading(
                            "Il senso di colpa. Liberarsi dai ricatti morali",
                            "Susan Forward e Donna Frazier",
                            "Una guida divulgativa che esplora come paura, obbligo e senso di colpa possano entrare nelle richieste interpersonali.",
                            "Non ogni richiesta che suscita colpa è una manipolazione; la lettura non permette di stabilire le intenzioni altrui o valutare da sola la sicurezza di una relazione.",
                            "https://www.amazon.it/-/en/senso-colpa-Liberarsi-ricatti-morali/dp/8850276788?dib=eyJ2IjoiMSJ9.09BhrsmLXcwRiZ2uDE9c8w.ZA-BzolnGNRM1qKncMtEHcFG2W4GhRni7Z804tIQkSA&dib_tag=se&keywords=9788850276783&qid=1795096978&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=9be47ce7c829b0f033d58014cacc900d&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Sapersi perdonare",
                            "Grant Dewar",
                            "Un manuale con attività su autocolpevolizzazione, vergogna, valori personali e compassione verso di sé.",
                            "Riguarda la colpa provata da chi legge e non analizza il guilt-tripping come comportamento altrui. Gli esercizi non sostituiscono un supporto professionale.",
                            "https://www.amazon.it/-/en/perdonare-Imparare-accettarsi-mindfulness-compassion/dp/8835174260?dib=eyJ2IjoiMSJ9.L8liz9IEMAG_zpyt8-Hjpg.WeydPmnusZ8R8_trTZCe-l1YQTHuOslxzsAOCInXyRg&dib_tag=se&keywords=9788835174264&qid=1795097030&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=064598206617b583667b15a0e3e217ee&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("ricatto-emotivo", List.of(
                    new RecommendedReading(
                            "Il senso di colpa. Liberarsi dai ricatti morali",
                            "Susan Forward e Donna Frazier",
                            "Una guida divulgativa che esplora come paura, obbligo e senso di colpa possano entrare nelle richieste interpersonali.",
                            "Il linguaggio del ricatto morale non permette di dedurre le intenzioni altrui da un singolo episodio; la lettura non sostituisce una valutazione della sicurezza della relazione.",
                            "https://www.amazon.it/-/en/senso-colpa-Liberarsi-ricatti-morali/dp/8850276788?dib=eyJ2IjoiMSJ9.09BhrsmLXcwRiZ2uDE9c8w.ZA-BzolnGNRM1qKncMtEHcFG2W4GhRni7Z804tIQkSA&dib_tag=se&keywords=9788850276783&qid=1795183152&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=cc072c2872b40cdfe6df31aa8ea0b93a&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Gabbie di parole. Il linguaggio della violenza psicologica: valutazione, prevenzione e intervento",
                            "Carmela Mento, Giovanna Spatari e Maria Rosaria Anna Muscatello (a cura di)",
                            "Un volume specialistico che esamina il linguaggio, la manipolazione affettiva e le dinamiche di potere nelle relazioni di coppia.",
                            "Tratta soprattutto situazioni di violenza psicologica ed è un testo tecnico: non consente di diagnosticare una persona, attribuire intenzioni o classificare ogni pressione emotiva come violenza.",
                            "https://www.amazon.it/-/en/Gabbie-parole-linguaggio-violenza-psicologica/dp/8835117976?dib=eyJ2IjoiMSJ9.v66qeXy715yEAn0IwoDIeg.M9NFc-n01b1iRqtLE7GxHRetNbPFwNK85DBVFXg1Nns&dib_tag=se&keywords=9788835117971&qid=1795183238&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=303df5a5cf11c2b12d3a76a41075286e&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("proiezione-psicologica", List.of(
                    new RecommendedReading(
                            "L'Io e i meccanismi di difesa",
                            "Anna Freud",
                            "Un testo classico sulla teoria delle difese dell'Io e sul loro ruolo nella tradizione psicoanalitica.",
                            "L'impostazione è storica e psicoanalitica; non dimostra da sola la funzione difensiva della proiezione in ogni contesto e non permette di interpretare una persona da un episodio quotidiano.",
                            "https://www.amazon.it/-/en/LIo-Meccanismi-Difesa-Anna-Freud/dp/8809768507?dib=eyJ2IjoiMSJ9.O4AsRZVtDIYw_4_kJb5DuQ.kFVLYTSK_HUWTM0TF-IYZs9-bCnmtzC0-_iQU-ezttI&dib_tag=se&keywords=9788809768505&qid=1795269822&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=3b6ede354860e5f414979bdec653795f&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "I meccanismi di difesa. Teoria, valutazione, clinica",
                            "Vittorio Lingiardi e Fabio Madeddu",
                            "Un manuale aggiornato che collega modelli teorici, ricerca empirica ed esempi clinici sui meccanismi di difesa.",
                            "È rivolto soprattutto a professionisti e studenti; gli strumenti clinici discussi non autorizzano ad attribuire una difesa specifica a un'altra persona sulla base di una conversazione.",
                            "https://www.amazon.it/-/en/meccanismi-difesa-Teoria-valutazione-clinica/dp/8832855607?dib=eyJ2IjoiMSJ9.1SrKjOdXblVUhTMMGxgX1g.RyQf1TgB09JEqZlUPRoUZMZBlh-bCCkOCNutnPeYEXM&dib_tag=se&keywords=9788832855609&qid=1795269862&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=cd0dc47bca6cf88229f22e819548ee61&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("blame-shifting", List.of(
                    new RecommendedReading(
                            "Le parole sono finestre (oppure muri). Introduzione alla Comunicazione Nonviolenta",
                            "Marshall B. Rosenberg (a cura di Vilma Costetti)",
                            "Una guida pratica che distingue osservazioni, emozioni, bisogni e richieste e invita a formulare il confronto senza accuse.",
                            "Non è dedicata al blame shifting e non permette di dedurre le intenzioni di un'altra persona da una conversazione. Gli esercizi di dialogo non sostituiscono la valutazione della propria sicurezza o un supporto qualificato in relazioni coercitive.",
                            "https://www.amazon.it/-/en/parole-finestre-Introduzione-comunicazione-nonviolenta/dp/8896985625?dib=eyJ2IjoiMSJ9.IONsbAUcjYlYSaZMmSMbeA.pdYUqgdHq_XYK1arV9YndMH-7SgR79SDL1Vpn_GrJsg&dib_tag=se&keywords=9788896985625&qid=1795356172&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=55aa022a40d3ccc7fdd445b330cc9451&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "D'amore e non d'accordo. Quando litigare rafforza la coppia",
                            "John M. Gottman e Julie Schwartz Gottman",
                            "Una guida sui modi di affrontare i disaccordi di coppia e sui comportamenti che possono ostacolare il dialogo.",
                            "Si concentra sulla coppia e sul conflitto in generale, non sul blame shifting come categoria autonoma. Non accerta le intenzioni del partner e gli esercizi di confronto non sono appropriati quando vi sono intimidazione o violenza.",
                            "https://www.amazon.it/-/en/Damore-daccordo-Quando-litigare-rafforza/dp/8832857170?dib=eyJ2IjoiMSJ9.Jze9yZztHGbBAkPhIOiOEg.atP9rW19a8pwlVNNeUYOs4DmEse43vQFRxxkrfiR63Y&dib_tag=se&keywords=9788832857177&qid=1795356269&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=79b336e7ba38f34e05f77922499fd312&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("darvo", List.of(
                    new RecommendedReading(
                            "Gabbie di parole. Il linguaggio della violenza psicologica: valutazione, prevenzione e intervento",
                            "Carmela Mento, Giovanna Spatari e Maria Rosaria Anna Muscatello (a cura di)",
                            "Un volume che esamina parole, inganno e manipolazione in alcune relazioni di coppia e discute prevenzione e intervento.",
                            "Tratta prevalentemente situazioni di violenza psicologica e usa anche un lessico clinico specifico. Non definisce DARVO, non permette di attribuire intenzioni o diagnosi a una persona e non classifica ogni conflitto come violenza.",
                            "https://www.amazon.it/-/en/Gabbie-parole-linguaggio-violenza-psicologica/dp/8835117976?dib=eyJ2IjoiMSJ9.v66qeXy715yEAn0IwoDIeg.M9NFc-n01b1iRqtLE7GxHRetNbPFwNK85DBVFXg1Nns&dib_tag=se&keywords=9788835117971&qid=1795442675&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=6b2e58615f5f1525b86df45ea75a734a&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Che genere di violenza. Conoscere e affrontare la violenza contro le donne",
                            "Maria Luisa Bonura (con la collaborazione di Marcella Pirrone)",
                            "Una guida sulle forme e le dinamiche della violenza contro le donne, sugli stereotipi e sulle modalità di ascolto e sostegno.",
                            "È dedicata alla violenza maschile contro le donne, non a ogni relazione o disaccordo e non presenta DARVO come strumento di valutazione. Non consente di stabilire che cosa sia accaduto in un caso individuale.",
                            "https://www.amazon.it/-/en/genere-violenza-Conoscere-affrontare-violenza/dp/8859012295?dib=eyJ2IjoiMSJ9.6rAJNX-3ZJ494IBaWaWsjw._e8zIulWo6kFeLmODmU0AyK2hCBGRdsNwZ2vuP04Yac&dib_tag=se&keywords=9788859012290&qid=1795442715&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=2028c68d2e37dc968eb9c6d9cb5e45df&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("mirroring-relazioni", List.of(
                    new RecommendedReading(
                            "La mente imitativa. Come e perché il nostro comportamento è influenzato dagli altri",
                            "Paola Farneti e Linda Savelli",
                            "Esamina l'imitazione nelle interazioni sociali e nello sviluppo, insieme al rapporto fra imitazione, empatia e osservazione delle azioni.",
                            "Il centro del volume è lo sviluppo e l'apprendimento imitativo, non il mirroring come etichetta delle relazioni sentimentali. Un gesto simile non permette di stabilire motivazioni, accordo o manipolazione.",
                            "https://www.amazon.it/-/en/imitativa-perch%C3%A9-nostro-comportamento-influenzato/dp/8820416395?dib=eyJ2IjoiMSJ9.GhrETPEst33vl-o2tOqCdw.fldYYBffwU2DbPhcxgLRR2zdvUeCmbiTdEBKjSnErJg&dib_tag=se&keywords=9788820416393&qid=1795529071&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=5497576f3a2cfcddc3dab6b8476f667a&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "So quel che fai. Il cervello che agisce e i neuroni specchio",
                            "Giacomo Rizzolatti e Corrado Sinigaglia",
                            "Presenta la ricerca neurofisiologica sui neuroni specchio e sul rapporto fra osservazione delle azioni e comportamento.",
                            "I meccanismi neurali descritti non spiegano da soli la sintonia fra persone né permettono di dedurre intenzioni, empatia o manipolazione da gesti simili. Il volume risale al 2006 e va letto come quadro storico di un filone di ricerca.",
                            "https://www.amazon.it/-/en/quel-cervello-agisce-neuroni-specchio/dp/8860300029?dib=eyJ2IjoiMSJ9.eHSuAknNYvJRXIVpqndihw.zwGPfpukp2Fp6JaYawvLrUJmg8oO83mlXtp_q2C6WMM&dib_tag=se&keywords=9788860300027&qid=1795529118&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=c0f91c0d75e97c7d09b1ae0773545bfb&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("fawning-risposta-stress", List.of(
                    new RecommendedReading(
                            "Il corpo accusa il colpo. Mente, corpo e cervello nell'elaborazione delle memorie traumatiche",
                            "Bessel van der Kolk",
                            "Esamina come esperienze traumatiche possano influire sul corpo, sulla fiducia e sulla sicurezza nelle relazioni.",
                            "Tratta il trauma in generale, non convalida il fawning come risposta specifica e non permette di inferire una storia traumatica da un sì o da un comportamento accomodante. Non sostituisce una valutazione professionale.",
                            "https://www.amazon.it/-/en/accusa-cervello-nellelaborazione-memorie-traumatiche/dp/8860307589?dib=eyJ2IjoiMSJ9.PREneTqS-iK_FleR5EN8Gg.YcTxNrhIA34URwKdX-GZuslqY-qUTTXe88lOGuIO6-Q&dib_tag=se&keywords=9788860307583&qid=1795615389&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=e4bd6e05ab9e5bf6cfce74ad1b3e5520&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Manuale di assertività. Teoria e pratica delle abilità relazionali: alla scoperta di sè e degli altri",
                            "Roberto Anchisi e Mia Gambotto Dessy",
                            "Presenta i principi dell'assertività, l'espressione di bisogni e opinioni e le abilità per comunicare limiti in modo rispettoso.",
                            "Non studia il fawning né dimostra che dire no sia sempre possibile o sicuro. Le tecniche comunicative non vanno usate come prova di forza in situazioni di intimidazione, controllo o ritorsione.",
                            "https://www.amazon.it/-/en/Manuale-assertivit%C3%A0-pratica-abilit%C3%A0-relazionali/dp/8820414295?dib=eyJ2IjoiMSJ9.RqrSkEC_CKmKX4ORiK7h_A.-PdBQ8mWXkS4P4q4APw794jGMqp4zuYsRhpF8BAvmGw&dib_tag=se&keywords=9788820414290&qid=1795615432&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=159b2b1ee0efe3e8f055a8fff96997f7&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("emotional-dumping", List.of(
                    new RecommendedReading(
                            "Sentire l'altro. Conoscere e praticare l'empatia",
                            "Laura Boella",
                            "Un saggio filosofico che esplora l'empatia come attenzione all'esperienza e alla prospettiva dell'altra persona.",
                            "Non studia l'emotional dumping né stabilisce quanto una persona debba ascoltare. L'empatia non richiede disponibilità illimitata o rinuncia ai propri confini.",
                            "https://www.amazon.it/-/en/Sentire-laltro-Conoscere-praticare-lempatia/dp/8860300169?th=1&linkCode=ll2&tag=spaziotest-21&linkId=e5c0482e72b973f254bb50a5e1666bcc&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Assertività e training assertivo. Teoria e pratica per migliorare le capacità relazionali dei pazienti",
                            "Francesca Baggio (a cura di)",
                            "Un manuale per professionisti sulle modalità di esprimere bisogni e sentimenti rispettando sé e gli altri.",
                            "È destinato soprattutto a professionisti e tratta il training assertivo, non l'emotional dumping. Le tecniche non sono regole per giudicare chi chiede sostegno né garantiscono una conversazione sicura in ogni contesto.",
                            "https://www.amazon.it/-/en/Assertivit%C3%A0-training-assertivo-migliorare-relazionali/dp/882041192X?dib=eyJ2IjoiMSJ9.yeH5CR5vBk5nqupKb0c4oA.d4fyralcgzeTJTVSct4jRJTqnEZDUSBtsRUbRE3EF2I&dib_tag=se&keywords=9788820411923&qid=1795701430&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=cb1e9e9a1486b67d719549f075e1ce0b&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("main-character-syndrome", List.of(
                    new RecommendedReading(
                            "Io, noi, loro. Le relazioni nell'era dei social e dell'IA",
                            "Giuseppe Riva",
                            "Esamina come piattaforme digitali e relazioni partecipino alla costruzione dell'identità, mantenendo al centro il rapporto fra io e noi.",
                            "Non studia la main character syndrome e non permette di attribuire narcisismo o scarsa empatia a chi racconta la propria vita online. Le conclusioni generali non descrivono una singola persona.",
                            "https://www.amazon.it/-/en/loro-relazioni-nellera-social-dellIA/dp/8815391460?dib=eyJ2IjoiMSJ9.S-pOhR2MqrDc_5VW6ebEHQ.TgZyazr2cu6AmfWhA460Lk9uYg9qFS_v7fEmdVW3zA0&dib_tag=se&keywords=9788815391469&qid=1795787764&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=b0b5fd9c3842694dba8ae5c29c74b27c&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Turning around the self. Narrazioni identitarie nel social web",
                            "Diana Salzano (a cura di)",
                            "Raccoglie studi italiani sui modi in cui persone e gruppi si autorappresentano e costruiscono narrazioni identitarie tra online e offline.",
                            "È un volume accademico del 2015, legato alle piattaforme e ai dibattiti di allora. Non misura la main character syndrome e non consente di interpretare un post come tratto di personalità.",
                            "https://www.amazon.it/-/en/Turning-around-Narrazioni-identitarie-social/dp/8891714461?dib=eyJ2IjoiMSJ9.7pP32vmKzr8sKQ_0dvojsw.fqEWRJLAziHIvq28R9bxd3UaQXCmAf9BgxB1cnC922o&dib_tag=se&keywords=9788891714466&qid=1795787800&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=0ad4e9ea9fc0b8346ca5289ea9108822&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("pick-me-behaviour", List.of(
                    new RecommendedReading(
                            "Il coraggio di non piacere. Liberati dal giudizio degli altri e trova l'autentica felicità",
                            "Ichiro Kishimi e Fumitake Koga",
                            "Un dialogo divulgativo che invita a riflettere sul bisogno di approvazione e sul confronto con gli altri.",
                            "Propone una lettura filosofica ispirata ad Adler: non studia il pick-me behaviour, non dimostra che basti ignorare il giudizio altrui e non permette di dedurre le intenzioni di una persona.",
                            "https://www.amazon.it/-/en/coraggio-piacere-Liberati-giudizio-lautentica/dp/8851169918?dib=eyJ2IjoiMSJ9.R2pHAU9MmM8O44lt-6FFFg.XvU2bSomWh1c8I7reO6pciHAdzlg32e-UbTYvtRGU4I&dib_tag=se&keywords=9788851169916&qid=1795874675&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=5cbf8a0c1eb7e4d6164690cca6c83423&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Sapersi perdonare. Imparare ad accettarsi e a superare la vergogna con la mindfulness e la self compassion",
                            "Grant Dewar",
                            "Un quaderno di esercizi per esplorare autocritica, vergogna, accettazione di sé e scelte coerenti con i propri valori.",
                            "Non tratta direttamente il confronto o la svalutazione del gruppo e non definisce il pick-me behaviour. Gli esercizi non sostituiscono un percorso professionale quando la sofferenza è intensa.",
                            "https://www.amazon.it/-/en/perdonare-Imparare-accettarsi-mindfulness-compassion/dp/8835174260?dib=eyJ2IjoiMSJ9.L8liz9IEMAG_zpyt8-Hjpg.WeydPmnusZ8R8_trTZCe-l1YQTHuOslxzsAOCInXyRg&dib_tag=se&keywords=9788835174264&qid=1795874717&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=922599a3c4f8e84d4cc85ffd384e9f8b&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("weaponized-incompetence", List.of(
                    new RecommendedReading(
                            "Bastava chiedere! 10 storie di femminismo quotidiano",
                            "Emma",
                            "Un fumetto che rende visibile il lavoro di notare, pianificare e coordinare le faccende domestiche, oltre alla loro esecuzione.",
                            "È una narrazione femminista, non una ricerca che misuri la weaponized incompetence. Gli episodi illustrati non provano l'intenzione di una persona né rappresentano tutte le famiglie.",
                            "https://www.amazon.it/-/en/Bastava-chiedere-storie-femminismo-quotidiano/dp/8858139232?dib=eyJ2IjoiMSJ9.SZXm0YoEYiwrNUA-GaErwg.JJfpmV_ddh20fesqtmaATgPZZe5z5IS2HS0ZiKY_c_k&dib_tag=se&keywords=9788858139233&qid=1795961038&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=15814350842b5ac6578e4b0461202ff2&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Ho scritto questo libro invece di divorziare. Cronaca di liberazione dal carico mentale, e altre conquiste",
                            "Annalisa Monfreda",
                            "Un racconto personale sul carico di organizzazione della vita domestica e familiare e sulla possibilità di rivedere le responsabilità condivise.",
                            "È una testimonianza autobiografica, non una guida validata né una prova che un partner finga incapacità. Le soluzioni descritte non sono trasferibili automaticamente a ogni relazione.",
                            "https://www.amazon.it/-/en/scritto-divorziare-Cronaca-liberazione-conquiste/dp/8807091739?dib=eyJ2IjoiMSJ9.a0vzdw-Hpi9nHafmgux5jA.drCg58MM9rbKXt945OoDu8O6INaNFbI6X5FPhK1anrY&dib_tag=se&keywords=9788807091735&qid=1795961076&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=3b456bb4b1a41f5a2c8671490e2b2baf&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("lavoro-emotivo", List.of(
                    new RecommendedReading(
                            "Lavoro emozionale e struttura sociale",
                            "Arlie Russell Hochschild",
                            "Il saggio introduce una lettura sociologica delle emozioni e del modo in cui le aspettative sociali influenzano ciò che si prova e si mostra.",
                            "È un saggio teorico, non una scala per stimare il carico emotivo personale. Non descrive da solo tutte le professioni o le relazioni contemporanee.",
                            "https://www.amazon.it/-/en/Lavoro-emozionale-struttura-sociale-Hochschild/dp/886677278X?dib=eyJ2IjoiMSJ9.l2f43UmCPAbbbQguf5-aYQ.g7JkCCu2SCycPtLV4J9b8Vq9VKv3RB0-9uKFvw2xJeI&dib_tag=se&keywords=9788866772781&qid=1796047307&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=a2ccaef3d6a84ef43a66ead2becac0d2&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Per amore o per denaro. La commercializzazione della vita intima",
                            "Arlie Russell Hochschild",
                            "Un'analisi del rapporto tra sentimenti, cura e logiche commerciali nella vita quotidiana, con una sezione dedicata al lavoro sui sentimenti.",
                            "Il volume si concentra soprattutto sulla vita intima; non è una guida per valutare tutte le richieste emotive del lavoro retribuito, né misura una singola relazione.",
                            "https://www.amazon.it/-/en/amore-denaro-commercializzazione-della-intima/dp/8815254455?dib=eyJ2IjoiMSJ9.5k8r_xnJTnAL5qhw5wvhaQ.oRnDMXEFUEPheRXLQ4x8fWopxpIcRDGDfIt51Ciyy9E&dib_tag=se&keywords=9788815254450&qid=1796047352&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=bc29c3fb3b724839c6d25e2260fb52a1&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("red-green-beige-flags", List.of(
                    new RecommendedReading(
                            "Non è normale. Se è violenza non è amore. È reato",
                            "Cathy La Torre",
                            "Un testo pratico che descrive forme concrete di violenza, le possibili tutele legali e i canali a cui rivolgersi.",
                            "Tratta comportamenti di violenza, non offre una lista predittiva di red flags né valuta la sicurezza di una singola relazione. Le indicazioni legali richiedono verifica aggiornata e contestuale.",
                            "https://www.amazon.it/-/en/Non-normale-violenza-amore-reato/dp/8807730685?dib=eyJ2IjoiMSJ9.F1o_-XCoQjY34MKayxL68g.ZzovZb9FZJ0B9kwaWXY_F2DHstexaEMJcyvRpWID1iw&dib_tag=se&keywords=9788807730689&qid=1796133746&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=01369647932c0be998ef09243103cb11&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "D'amore e non d'accordo. Quando litigare rafforza la coppia",
                            "John M. Gottman e Julie Schwartz Gottman",
                            "Il volume propone esempi ed esercizi per osservare come una coppia affronta il disaccordo e comunica durante i conflitti.",
                            "Si concentra sulla coppia e sul conflitto, non definisce green flags né garantisce la qualità di una relazione. In presenza di paura, minacce o coercizione, gli esercizi di confronto non sostituiscono il sostegno alla sicurezza.",
                            "https://www.amazon.it/-/en/Damore-daccordo-Quando-litigare-rafforza/dp/8832857170?dib=eyJ2IjoiMSJ9.Jze9yZztHGbBAkPhIOiOEg.atP9rW19a8pwlVNNeUYOs4DmEse43vQFRxxkrfiR63Y&dib_tag=se&keywords=9788832857177&qid=1796133776&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=ff007ee0e9527b2c3d863a146b5923e3&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("doomscrolling", List.of(
                    new RecommendedReading(
                            "Fake news. Vivere e sopravvivere in un mondo post-verità",
                            "Giuseppe Riva",
                            "Un saggio sulla selezione delle notizie nei social, sulla loro fruizione rapida e sul ruolo dell'attenzione nella diffusione della disinformazione.",
                            "Riguarda soprattutto le fake news: non studia specificamente la ricerca ripetuta di notizie negative né valuta le abitudini di chi legge.",
                            "https://www.amazon.it/-/en/news-Vivere-sopravvivere-mondo-post-verit%C3%A0/dp/8815275258?dib=eyJ2IjoiMSJ9.tIqXIERcivVIUFr2wPwu5Q.gvEsW5SpreJCoqF_tmBsRQOH6NtKMJwHi6ZHcsTSB5M&dib_tag=se&keywords=9788815275257&qid=1796220048&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=406a360ef336ac6d7a978a92dfe074fd&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Critica della ragione digitale. Come ci trasforma la rivoluzione tecnologica",
                            "Ermanno Bencivenga",
                            "Una riflessione filosofica sulla velocità dell'informazione e sulle abitudini di lettura e concentrazione nell'ambiente digitale.",
                            "Il libro non analizza empiricamente il doomscrolling e non offre un percorso pratico o clinico per interrompere lo scorrimento continuo.",
                            "https://www.amazon.it/-/en/Critica-ragione-digitale-Ermanno-Bencivenga/dp/8807105500?dib=eyJ2IjoiMSJ9.dVVaTzjq3-xgn39oyyq0pQ.sCygIs54ygnuFakT15GzrqqGcqdznNfwsDf_5ToPkt4&dib_tag=se&keywords=9788807105500&qid=1796220085&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=f16fce5f29df101728c83e5589f60704&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("triade-oscura", List.of(
                    new RecommendedReading(
                            "Psicologia della personalità. Prospettive e applicazioni",
                            "Patrizia Steca",
                            "Un manuale accademico sulle teorie della personalità, sui tratti e sui metodi con cui vengono studiati nei diversi contesti.",
                            "Il libro ha un ambito più ampio della triade oscura: non permette di attribuire etichette o diagnosi a singole persone.",
                            "https://www.amazon.it/-/en/Psicologia-personalit%C3%A0-Prospettive-applicazioni-espansione/dp/8832855623?dib=eyJ2IjoiMSJ9.nJBhAIKo0RZl51FJjqG9aw.ka0mKZSJP4gfXJkmAKTxEE43jE0WeBblIFij59ZpWHg&dib_tag=se&keywords=9788832855623&qid=1796306509&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=f4025f877fa0ddd6129b79d9ca1a587d&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "I mille volti di Narciso. Fragilità e arroganza tra normalità e patologia",
                            "Fabio Madeddu",
                            "Un volume clinico e accademico che distingue diverse concezioni del narcisismo e discute la ricerca sui tratti di personalità.",
                            "Si concentra sul narcisismo, non sull'intera triade; i contenuti clinici non consentono di riconoscere un disturbo o classificare una persona conosciuta.",
                            "https://www.amazon.it/-/en/Narciso-Fragilit%C3%A0-arroganza-normalit%C3%A0-patologia/dp/8832851520?dib=eyJ2IjoiMSJ9.HTIwoU4452J4cCSggZSZmA.I1IoanmGTjxAKeV0DfR99Az2Pa7UX4iA4IH7tzwUz8Y&dib_tag=se&keywords=9788832851526&qid=1796306539&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=5197d8ac3da614d67ad997be9ba24b83&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("autoefficacia-percepita", List.of(
                    new RecommendedReading(
                            "Autoefficacia. Teoria e applicazioni",
                            "Albert Bandura",
                            "Un'opera di riferimento sulla teoria sociocognitiva dell'autoefficacia e sulle sue applicazioni in diversi contesti.",
                            "È una trattazione specialistica: non valida il questionario originale né predice la riuscita di una singola azione.",
                            "https://www.amazon.it/-/en/Autoefficacia-Teoria-applicazioni-Albert-Bandura/dp/8879463527?dib=eyJ2IjoiMSJ9.cDCeMRczWpx9Kqq_9wat_g.cdx1ODOhQvL5v6tNW2YCPD1spj1wYt9vgx1mx8hrDu0&dib_tag=se&keywords=9788879463522&qid=1796392929&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=d2102e38e88095644c42711b0887b7c2&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Capitale psicologico. Un asset chiave del terzo millennio",
                            "Annalisa Rolandi (a cura di)",
                            "Un volume collettaneo sul lavoro con un capitolo dedicato alla teoria, allo sviluppo e alla ricerca sulle convinzioni di efficacia personale.",
                            "Tratta l'autoefficacia nel contesto organizzativo insieme ad altre risorse: non estende le conclusioni a ogni situazione quotidiana e non interpreta il questionario.",
                            "https://www.amazon.it/-/en/Capitale-psicologico-asset-chiave-millennio/dp/8891725609?crid=38NRXNNIUVOJ3&dib=eyJ2IjoiMSJ9.849tS9iwsfN8txpEbA1EdQ.-g5YxxThdF002tvkwa1nowuXJckpE51qAhNiBkDyeuo&dib_tag=se&keywords=9788891725608&qid=1796392966&sprefix=9788891725608%2Caps%2C196&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=4fb32f9ba73904de0f2d21ed5cb2bea1&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("speranza-obiettivi", List.of(
                    new RecommendedReading(
                            "La scienza della felicità. Introduzione alla psicologia positiva",
                            "Ilona Boniwell",
                            "Un'introduzione alla psicologia positiva con capitoli su ottimismo e speranza e su valori, motivazioni e scopi di vita.",
                            "La speranza è uno dei molti temi trattati: il volume non valida le due aree del questionario né predice il raggiungimento di un obiettivo.",
                            "https://www.amazon.it/-/en/scienza-felicit%C3%A0-Introduzione-psicologia-positiva/dp/8815260579?dib=eyJ2IjoiMSJ9.FK-fbPuB6gCRprY7YLnjUQ.RO-FeDzxNlgHXcdjg0EB2WFb46Fw_nmqR0M6oYFORUQ&dib_tag=se&keywords=9788815260574&qid=1796479258&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=08a141d9436cc6283430669de233e390&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Psicologia positiva e psicologia clinica. Una prospettiva integrata",
                            "Chiara Ruini",
                            "Un manuale accademico che colloca ottimismo e speranza fra i temi della psicologia positiva applicata al lavoro clinico.",
                            "Il focus è la psicologia clinica nel suo insieme; la sezione sulla speranza non interpreta il questionario e non offre indicazioni terapeutiche personalizzate.",
                            "https://www.amazon.it/-/en/Psicologia-positiva-psicologia-prospettiva-integrata/dp/8815293388?crid=2Q95CZDG303WV&dib=eyJ2IjoiMSJ9.ks73y5TGOZWvlbfiM6IX8A.DMK6Oo8J4BC1cGBPIJCCWLmHPu2X47ZHXbp6DhweD5M&dib_tag=se&keywords=9788815293381&qid=1796479292&sprefix=9788815293381%2Caps%2C136&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=9875dbc319bcaa0d02739b85f23a65d7&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("ottimismo", List.of(
                    new RecommendedReading(
                            "L'ottimismo",
                            "Luigi Anolli",
                            "Un saggio che esamina le diverse accezioni dell'ottimismo, le aspettative sul futuro e anche le forme irrealistiche.",
                            "È una sintesi del 2005: alcune prospettive di ricerca possono essere cambiate. Non valida il questionario originale né permette di prevedere l'esperienza o la salute di una persona.",
                            "https://www.amazon.it/-/en/Lottimismo-Luigi-Anolli/dp/8815098666?dib=eyJ2IjoiMSJ9.oOJG3dBebVCny-aSDVqdag.Ove1LF3DQHnQtUDettfgtMBbkAHd1oKuxMSSTHJGEWg&dib_tag=se&keywords=9788815098665&qid=1796565754&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=1d2def5add46bfc7c2ac11ff39f63399&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Manuale di psicologia positiva",
                            "Andrea Laudadio e Serena Mancuso",
                            "Un manuale accademico che colloca l'ottimismo nella psicologia positiva e ne distingue prospettive disposizionali, attribuzionali e irrealistiche.",
                            "L'ottimismo è un tema fra molti del manuale; il volume non interpreta le risposte al questionario dell'app e non garantisce benefici individuali.",
                            "https://www.amazon.it/-/en/Manuale-psicologia-positiva-Mancuso-Laudadio/dp/8891710415?crid=OKFE0DWZI1Y4&dib=eyJ2IjoiMSJ9.fh4UFge3UfCJ6h8gfELMsw.vNVck3Rj4HMIQeMp618etq3u6SdSBVwfp-X3P45ikbY&dib_tag=se&keywords=9788891710413&qid=1796565783&sprefix=9788891710413%2Caps%2C146&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=af19d1f70bd2b3e60edd01bea7b513d6&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("assaporare-momenti-positivi", List.of(
                    new RecommendedReading(
                            "Serenità. Piccoli suggerimenti per raggiungere l'equilibrio interiore",
                            "Christophe André",
                            "Un saggio divulgativo sulla serenità che include una sezione dedicata ad assaporare i momenti felici.",
                            "Tratta la serenità in senso ampio e non è un manuale di ricerca sul savoring; non garantisce benessere individuale né interpreta il questionario dell'app.",
                            "https://www.amazon.it/-/en/Serenit%C3%A0-suggerimenti-raggiungere-lequilibrio-interiore/dp/8863805954?dib=eyJ2IjoiMSJ9.sH0bOvQeSfKFRotXNC7zsw.JJNQ_TJsNZW_hquVl2xhpuj83XeqKRQ5T8p8qjrpcC8&dib_tag=se&keywords=9788863805956&qid=1796738703&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=10e331d5f25176f3112da4a684a2cc6a&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "La scienza della felicità. Introduzione alla psicologia positiva",
                            "Ilona Boniwell",
                            "Un'introduzione alla psicologia positiva con capitoli sulle emozioni e sul benessere soggettivo, utili per inquadrare l'attenzione alle esperienze piacevoli.",
                            "Non è dedicato specificamente al savoring e non dimostra l'efficacia di una pratica per il singolo lettore né valida il questionario originale.",
                            "https://www.amazon.it/-/en/scienza-felicit%C3%A0-Introduzione-psicologia-positiva/dp/8815260579?dib=eyJ2IjoiMSJ9.FK-fbPuB6gCRprY7YLnjUQ.RO-FeDzxNlgHXcdjg0EB2WFb46Fw_nmqR0M6oYFORUQ&dib_tag=se&keywords=9788815260574&qid=1796738818&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=1e74de5b229ec76cebd3f608d471fcb5&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("hoovering", List.of(
                    new RecommendedReading(
                            "L’arte di riparare un cuore. Superare la fine di un amore e tornare a vivere felici",
                            "Duccio Baroni",
                            "Propone esercizi per riflettere su ciò che manca dopo una rottura e su ciò che si cerca in una relazione. Sono due domande diverse che possono tornare quando un ex partner si rifà vivo.",
                            "Il libro si concentra sull’esperienza di chi affronta la separazione. Non permette di dedurre le intenzioni di chi riprende i contatti.",
                            "https://www.amazon.it/-/en/riparare-cuore-Superare-tornare-vivere/dp/8859020514?crid=37VH54FXKPOLD&dib=eyJ2IjoiMSJ9.oWVGYUKD0BvsvzCUTeV4XA.Kn6Y9zEa1Qfnhq80_RWGGQC3ftg1ZniknQ9M-V0Vcdg&dib_tag=se&keywords=9788859020516&qid=1798712796&sprefix=9788859020516%2Caps%2C552&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=eeeaca19dd1a3ca9f119813e69da3b42&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Impara a dire di no. L’arte di stabilire dei confini e trasformare la nostra vita",
                            "Nedra Glover Tawwab",
                            "Aiuta a riconoscere quando il timore di deludere qualcuno pesa sulla scelta di rispondere. Gli esempi mostrano come esprimere un limite anche quando dire di no fa sentire in colpa.",
                            "Non è necessario rispondere per ribadire un limite. Se i contatti provocano paura o ci sono minacce, la priorità è la sicurezza e può servire un aiuto specializzato.",
                            "https://www.amazon.it/-/en/Impara-stabilire-confini-trasformare-nostra/dp/8855056220?crid=CU67NG2YNDFZ&dib=eyJ2IjoiMSJ9.PiaC9XNmAkIn1U7U2xE-BA.GmhiLpQPrTy5aUyE1KQqEYn8ak5hCab51LtaPfvjlWU&dib_tag=se&keywords=9788855056229&qid=1798712854&sprefix=9788855056229%2Caps%2C738&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=d3c775f23f20c0f15c34508bd03f2aa7&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("tratti-paranoidi-personalita-adulti", List.of(
                    new RecommendedReading(
                            "La personalità e i suoi disturbi. Valutazione clinica e diagnosi al servizio del trattamento",
                            "Vittorio Lingiardi",
                            "Lingiardi spiega come si ricostruisce la storia di una persona per comprendere il suo modo di stare nelle relazioni. Offre un quadro per distinguere una diffidenza legata alle circostanze da una modalità che ricorre in contesti diversi.",
                            "È un manuale specialistico. Le descrizioni cliniche richiedono un colloquio e non permettono di attribuire una diagnosi a sé o a una persona vicina.",
                            "https://www.amazon.it/-/en/personalit%C3%A0-disturbi-Valutazione-diagnosi-trattamento/dp/8832856786?crid=3RI6EY1CSBIGR&dib=eyJ2IjoiMSJ9.fuq2qOghjhk6vLEtclZXGA.0eT46TkyUPdvgssglQnU8QSqvz7CckrZlWW0PUeDkNQ&dib_tag=se&keywords=9788832856781&qid=1798812129&sprefix=9788832856781%2Caps%2C619&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=ba6d81d9c7a66fa311ba0efcce48f53c&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "I disturbi della personalità. Il funzionamento psichico tra normalità e patologia",
                            "Piero Petrini, Nicoletta Visconti, Anita Casadei, Annamaria Mandese",
                            "Il capitolo di Daniela Veneruso, Piero Petrini e Anita Casadei esamina il ruolo della fiducia nei primi colloqui clinici. Approfondisce come può nascere la richiesta di aiuto quando si teme il giudizio o si dubita delle intenzioni altrui.",
                            "Il volume del 2012 riflette il linguaggio e i modelli clinici dell’epoca. I casi illustrati non servono a interpretare le risposte al test.",
                            "https://www.amazon.it/-/en/disturbi-personalit%C3%A0-funzionamento-normalit%C3%A0-patologia/dp/8856846543?crid=1KZGF2ZQQ0HBY&dib=eyJ2IjoiMSJ9.GFRBFd0Sgr49UyFGeuikhw.XsAiGZWih_A_CxWm2U_1fa6GNFwqmrqaJrT-EiTnTSk&dib_tag=se&keywords=9788856846546&qid=1798812181&sprefix=9788856846546%2Caps%2C409&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=9d8e7326d3945bb121278b51baea3df4&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("carico-caregiver-familiare", List.of(
                    new RecommendedReading(
                            "Alzheimer: guida psicologica per il caregiver. Tutto quello che c’è da sapere quando ti prendi cura di una persona con demenza",
                            "Cristina Vigna",
                            "Come trovare tempo per sé quando un familiare ha bisogno di assistenza ogni giorno? Vigna invita a riconoscere i propri bisogni accanto a quelli della persona assistita, anche quando prendersi una pausa suscita sensi di colpa.",
                            "Il volume si concentra sulla malattia di Alzheimer. Per capire quale aiuto sia concretamente disponibile occorre considerare anche i servizi del territorio e la rete familiare.",
                            "https://www.amazon.it/-/en/Alzheimer-psicologica-caregiver-persona-demenza/dp/8891649988?crid=1VOWIHXKSWGEI&dib=eyJ2IjoiMSJ9.fKEG4_Y_TV34UGs7rr_hWw.-9uY1UNhIZDzgyaPIK0TjLvedWbVAqVu6KwLcfWPZDc&dib_tag=se&keywords=9788891649980&qid=1798907007&sprefix=9788891649980%2Caps%2C406&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=e57dab8886cdb86cd0bcfbfcdc4838fb&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Conoscere le prime fasi della demenza. Una ricerca partecipativa con anziani e caregiver",
                            "Giulia Avancini",
                            "Avancini affianca le voci delle persone anziane a quelle dei familiari che le assistono. Il confronto aiuta a capire perché, nelle prime fasi della demenza, chi offre aiuto e chi lo riceve possano avere idee diverse su cosa delegare.",
                            "La ricerca riguarda le prime fasi della demenza. Le esperienze raccolte non descrivono tutte le famiglie né come cambierà nel tempo il bisogno di assistenza.",
                            "https://www.amazon.it/-/en/Conoscere-demenza-ricerca-partecipativa-caregiver/dp/8859020395?crid=1QSM0FTPK7THU&dib=eyJ2IjoiMSJ9.G99JFlFZgafD7I28jWjEjA.UGnxU5ppswLz7L-ZGulZEmjWE7ExWMHcJrn5VwWypGY&dib_tag=se&keywords=9788859020394&qid=1798907069&sprefix=9788859020394%2Caps%2C453&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=ec93e92c3ac956b86878298f6ab7fd75&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("stili-decisionali", List.of(
                    new RecommendedReading(
                            "Saper decidere. Intuizioni, ragione e impulsività",
                            "Rino Rumiati",
                            "Quando vale la pena cercare altre informazioni? Rumiati esplora come la fatica di scegliere, le emozioni e le prime impressioni entrano nel confronto tra alternative.",
                            "Gli esempi aiutano a ragionare su singole scelte. La rapidità con cui si decide, da sola, non dice se una decisione sia impulsiva.",
                            "https://www.amazon.it/-/en/Saper-decidere-Intuizioni-ragione-impulsivit%C3%A0/dp/881528673X?crid=1CZVFSOBTLE08&dib=eyJ2IjoiMSJ9.rMn0j_8KGY8Hc4aimUC3kA.X7YvukXHpxHlafXb0QebA8rq4G2niBDNWbgNSjwmqnQ&dib_tag=se&keywords=9788815286734&qid=1798725862&sprefix=9788815286734%2Caps%2C322&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=ceab6f2d420dfc86814de6e92af897bc&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Decidere",
                            "Lorenzo Tesio",
                            "Confronta la ricerca della soluzione migliore con la scelta della prima alternativa soddisfacente. Presenta anche la tecnica dell’avvocato del diavolo per mettere alla prova una proposta ascoltando un parere contrario.",
                            "Il volume riguarda soprattutto le organizzazioni. I cinque stili descritti nel libro non sono una chiave per interpretare il risultato del questionario.",
                            "https://www.amazon.it/-/en/Decidere-Lorenzo-Tesio/dp/8870788946?crid=2JXYE8Z81P4ZN&dib=eyJ2IjoiMSJ9._d9v6Ty4aqRvZcLzNyssqg.OZtYusWhe4opTxH_OiBdoxUZEas51BHadrLIYiq-HxQ&dib_tag=se&keywords=9788870788945&qid=1798725907&sprefix=9788870788945%2Caps%2C403&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=89707061681e4b0ef9d0500fd09ac5bc&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("confronto-sociale", List.of(
                    new RecommendedReading(
                            "La vita quotidiana come laboratorio di psicologia sociale",
                            "Guglielmo Gulotta",
                            "Nel capitolo «Il confronto sociale», Georgia Zara esamina come usiamo gli altri come punto di riferimento. È una lettura per chi vuole capire che cosa cambia quando si confrontano risultati o opinioni.",
                            "Il capitolo risale al 2008. Per gli esempi legati alle piattaforme digitali occorre tenere conto di come sono cambiate le occasioni di confronto.",
                            "https://www.amazon.it/-/en/Vita-Quotidiana-Come-Laboratorio-P/dp/8814128979?crid=3SKNLM3415L1C&dib=eyJ2IjoiMSJ9.2HuQO33Khnlc7eq9vd7sRQ.6nEl9f_kccMDH8XcVGrOZCZwddnuMrCZwd1nt6_e-wA&dib_tag=se&keywords=9788814128974&qid=1798711982&sprefix=9788814128974%2Caps%2C450&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=e1984e4814058a109bc787e3b83c6917&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Psicologia di Instagram",
                            "Giuseppe Riva, Clelia Malighetti",
                            "Esplora il ruolo delle immagini nella costruzione dell’identità e dell’autostima. Invita a chiedersi quali aspetti della vita degli altri vediamo quando scorriamo un profilo e quali restano fuori dall’inquadratura.",
                            "Gli esempi riguardano soprattutto i giovani e Instagram nel 2020. Da soli non spiegano come una persona vive il confronto in altri contesti.",
                            "https://www.amazon.it/-/en/Psicologia-Instagram-Giuseppe-Riva/dp/8892221728?crid=2JB6B2C7952XG&dib=eyJ2IjoiMSJ9.xgdu26-7UHJdXN_WyFvDEw.4Vyb5mmOAVd-lmsts5IxjvYeCamQUb8zoDOsqltxgN8&dib_tag=se&keywords=9788892221727&qid=1798712025&sprefix=9788892221727%2Caps%2C443&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=a520d5932bbcfd688a56b06c733562ac&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("sonno-riposo", List.of(
                    new RecommendedReading(
                            "Buonanotte. Esercizi per gestire e superare l’insonnia",
                            "Cristina Marzano, Antonella Montano",
                            "Propone esercizi per osservare cosa si fa prima di andare a letto e quali pensieri emergono quando ci si sveglia di notte.",
                            "Il manuale si concentra sull’insonnia. Un risveglio occasionale o un periodo di sonno breve possono avere spiegazioni diverse.",
                            "https://www.amazon.it/-/en/Buonanotte-Esercizi-gestire-superare-linsonnia/dp/8835138205?crid=3P6M1WZN4Z4SL&dib=eyJ2IjoiMSJ9.q_RaGweNbcfL4iBBhv3XoA.Zf0dHgnabAJlmn60RWrL4Exa1lgsM-zrPmOMsIg4XI4&dib_tag=se&keywords=9788835138204&qid=1798710943&sprefix=9788835138204%2Caps%2C636&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=bd2e3a085f671e0341e07ae9f0124327&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "L’anziano e il sonno",
                            "Fiorenza Giganti, Piero Salzarulo",
                            "Descrive come possono cambiare con l’età i risvegli notturni, i sonnellini e la vigilanza durante il giorno. Aiuta a distinguere la durata del sonno dalla sua continuità.",
                            "Il volume riguarda l’età anziana. Le osservazioni su questa fascia di età non si possono estendere a tutti gli adulti.",
                            "https://www.amazon.it/-/en/Lanziano-sonno-Piero-Salzarulo/dp/8843060147?crid=1TS2O0TKQ0IAZ&dib=eyJ2IjoiMSJ9.lEPgEsYP9RH-b34RGe0tdg.u7IXEfn2DwaFbnevXT9URlqpUbe1sVt7VDvSSH8ELCc&dib_tag=se&keywords=9788843060146&qid=1798710982&sprefix=9788843060146%2Caps%2C642&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=2d9e6597d0f14f548c1b43fefd7056de&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("rapporto-rabbia", List.of(
                    new RecommendedReading(
                            "Che rabbia! Come controllarla prima che lei controlli te",
                            "Albert Ellis, Raymond Chip Tafrate",
                            "Invita a distinguere ciò che è accaduto da ciò che ci siamo detti subito dopo. Gli esempi aiutano a riconoscere i pensieri che tengono viva la rabbia anche a discussione finita.",
                            "Il libro si concentra sul dialogo interiore. Per capire un conflitto contano anche le circostanze e il comportamento delle altre persone.",
                            "https://www.amazon.it/-/en/rabbia-Come-controllarla-prima-controlli/dp/8859003059?crid=3VYT4SA4E6PL4&dib=eyJ2IjoiMSJ9.mBlD8a4V1NqrLG141842qQ.-fQZAEC3WMGyB5vg_bibxSzw3KiWeC0j3SC1sopdjJg&dib_tag=se&keywords=9788859003052&qid=1798709676&sprefix=9788859003052%2Caps%2C767&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=a57d086eab2a8a6a2f6af4d7513c4f06&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Gestire la rabbia. Mindfulness e mandala per imparare a controllare e usare questa emozione travolgente",
                            "Monica Morganti",
                            "Attraverso storie di coppia e di vita familiare, mostra come la rabbia può manifestarsi nel corpo e nel modo di rivolgersi agli altri.",
                            "Le storie raccontate riflettono esperienze individuali. Non permettono di risalire alle cause della propria rabbia né di interpretare il risultato del test.",
                            "https://www.amazon.it/-/en/Mindfulness-imparare-controllare-emozione-travolgente/dp/8891709344?crid=743F9CNT39HJ&dib=eyJ2IjoiMSJ9.RWenzPXcO8K7TAiyKaznnw.2pjo-BsymZQeddcFSGSUqLrfX7Gt9wl9Vo_D3we6PSU&dib_tag=se&keywords=9788891709349&qid=1798709752&sprefix=9788891709349%2Caps%2C916&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=fc0443e3299713ec8d0ccee4b3ae53f9&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("stress-percepito", List.of(
                    new RecommendedReading(
                            "Stop allo stress. Guida pratica per gestire meglio tempo ed energia",
                            "Marcella Danon",
                            "Propone di osservare come si distribuiscono gli impegni nella giornata e quanta energia resta per affrontare gli imprevisti.",
                            "I suggerimenti sulla gestione del tempo dipendono dai margini di scelta personali. Alcune pressioni richiedono cambiamenti nel contesto.",
                            "https://www.amazon.it/-/en/Stop-allo-stress-Marcella-Danon/dp/8807889269?dib=eyJ2IjoiMSJ9.h626RM_Dg4sblk77kv_VLQ.EtzYrsB-Gz84Sq1eoBmns2lYIHcMMWlpUSvQlh6RnTo&dib_tag=se&keywords=9788807889264&qid=1798466509&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=e0d26c68da62791b792c03320fb81185&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Colpire lo stress: il coping. Teorie, ricerche, strumenti",
                            "Andrea Laudadio, Javier Fiz Pérez",
                            "Esamina come cambia il modo di affrontare lo stress quando si può intervenire sul problema o quando resta soprattutto da gestire la risposta emotiva.",
                            "Il volume approfondisce le strategie di risposta. Gli strumenti che presenta misurano aspetti diversi dallo stress percepito e non servono a interpretare il risultato del test.",
                            "https://www.amazon.it/-/en/Colpire-stress-coping-ricerche-strumenti/dp/8856835142?crid=3AXD097WZ2917&dib=eyJ2IjoiMSJ9.ikcjU2lY4eB6gxteJtQCYQ.PChyQhsGT44SLdhOvhb-mHttBNTJU8kMnXk_qhtuWyU&dib_tag=se&keywords=9788856835144&qid=1798466577&sprefix=9788856835144%2Caps%2C276&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=6a1ba02cff00dd754b054ec328622ba6&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("recupero-dopo-lavoro", List.of(
                    new RecommendedReading(
                            "Il potere del riposo. Ottenere di più, lavorando di meno",
                            "Marcella Danon",
                            "Invita a osservare come si alternano impegni e pause e a riconoscere quali attività aiutano a riposare anche dopo una giornata di lavoro.",
                            "Il libro tratta il riposo in generale. La possibilità di ritagliarsi del tempo dipende anche dai turni e dagli impegni di cura.",
                            "https://www.amazon.it/-/en/potere-riposo-Ottenere-lavorando-meno/dp/8807090937?crid=3CSNF4Y3NM9H&dib=eyJ2IjoiMSJ9.MiWwmxzhW_eI7MvCAy0IUw.Z3v5tLPkElG6H3-iNQNlB5bmHvk0q-CH-K92dzoP1Z4&dib_tag=se&keywords=9788807090936&qid=1798380388&sprefix=9788807090936%2Caps%2C228&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=c9499ab5c128a10e28b80dcb3c3b0136&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Lavorare troppo. Riconoscere e contrastare il workaholismo",
                            "Paola Spagnoli, Cristian Balducci",
                            "Esplora come carichi, tecnologie e aspettative di reperibilità possano rendere difficile staccare dal lavoro nel tempo libero.",
                            "Il volume si concentra sul lavoro compulsivo. Pensare al lavoro dopo il turno, da solo, non indica una dipendenza.",
                            "https://www.amazon.it/-/en/Lavorare-troppo-Riconoscere-contrastare-workaholismo/dp/8815388664?dib=eyJ2IjoiMSJ9.cbwqOT-wD9uI3-9Ie_9vfw.PHuId_VLGG9ZsHCEy-JhBIC3RtUqKO31Bdt2YZockTE&dib_tag=se&keywords=9788815388667&qid=1798380332&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=c8f17ecdf0b30bbd6cddc8c1e4fdbf9e&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("coinvolgimento-lavoro", List.of(
                    new RecommendedReading(
                            "Engagement: la passione nel lavoro",
                            "Wilmar B. Schaufeli, Pieternel Dijkstra, Laura Borgogni",
                            "Esamina il ruolo delle richieste e delle risorse professionali nell’entusiasmo per il lavoro e distingue ciò che può fare il singolo da ciò che spetta all’organizzazione.",
                            "Le proposte vanno valutate nel proprio contesto. Chi lavora non sempre può intervenire sui carichi o sulle risorse disponibili.",
                            "https://www.amazon.it/-/en/Engagement-Dijkstra-Pieternel-Borgogni-Schaufeli/dp/8820400715?dib=eyJ2IjoiMSJ9.40EZEMNPyCivlvkhDy7g1A.SkMBQyKsS681zp7gYyKVeNQAkF5dcgECho7K3B_yNgU&dib_tag=se&keywords=9788820400712&qid=1798293361&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=742064f049582f97fa1e0ef31a03a971&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Psicologia del lavoro: dalla teoria alla pratica. Vol. I. L'individuo al lavoro",
                            "Guido Alessandri, Laura Borgogni (a cura di)",
                            "Un capitolo confronta il piacere di dedicarsi al lavoro con la spinta a lavorare in modo compulsivo e discute le differenze tra queste esperienze.",
                            "Il capitolo è parte di un manuale più ampio. Le ore lavorate da sole non bastano a spiegare il rapporto di una persona con il lavoro.",
                            "https://www.amazon.it/-/en/Psicologia-del-lavoro-pratica-individuo/dp/8891778427?crid=23VX3ATO7KXGX&dib=eyJ2IjoiMSJ9.UyIXljwNMUjy3QQpvffaFA.1DgUwmmWwcIokALy9SB83fkLy-SmLdnJcwkS30aXzEI&dib_tag=se&keywords=9788891778420&qid=1798293428&sprefix=9788891778420%2Caps%2C203&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=4ef2614fb473e2965342c921f1905899&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("apprezzamento-corpo", List.of(
                    new RecommendedReading(
                            "Stare bene con se stessi e con il proprio corpo. Ritrovarsi con l'Acceptance and Commitment Therapy",
                            "Emily K. Sandoz, Troy DuFrene",
                            "Propone riflessioni ed esercizi per riconoscere giudizi sul corpo, prestare attenzione alle sensazioni e orientare le proprie scelte.",
                            "Gli esercizi non costituiscono un trattamento individuale; in presenza di sofferenza significativa può essere utile un confronto professionale.",
                            "https://www.amazon.it/-/en/Ritrovarsi-lAcceptance-Commitment-Therapy-download/dp/8891788430?crid=2L2OOEAVAJ6RR&dib=eyJ2IjoiMSJ9.VHAyjabnvjud7LNvswAr8A.vr3DaY4jwK-T38Af7UmgIYzNIrKQ2wGG8xik55QAwFc&dib_tag=se&keywords=9788891788436&qid=1797947928&sprefix=9788891788436%2Caps%2C246&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=90ab898a64eb2d772a42eea405fa251b&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Quaderno di esercizi per migliorare la propria immagine corporea",
                            "Elena Lazzeri, Beatrice Aisa",
                            "Affronta gli standard estetici, le critiche rivolte al corpo, le emozioni e la cura di sé attraverso attività guidate.",
                            "Il quaderno non misura l’apprezzamento corporeo né garantisce miglioramenti; gli esercizi vanno adattati alle proprie esigenze.",
                            "https://www.amazon.it/-/en/Quaderno-esercizi-migliorare-immagine-corporea/dp/8859046815?crid=239WRDR7J4SRJ&dib=eyJ2IjoiMSJ9.7wmqpKZM4bJq6XVD3lNXsg.rFUQkSzQhC52GHsZqCBAj0qk_5hq0dO_iBrdqOl1MoQ&dib_tag=se&keywords=9788859046813&qid=1797947906&sprefix=9788859046813%2Caps%2C373&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=44c5991ba43ac0b06f241cb86888bd9e&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("supporto-sociale-percepito", List.of(
                    new RecommendedReading(
                            "Manuale di psicologia di comunità. Teorie, metodi, esperienze per il benessere delle società contemporanee",
                            "Donata Francescato, Manuela Tomai",
                            "Esamina il sostegno sociale e le reti di relazioni nel contesto della comunità, con implicazioni per il benessere e gli interventi.",
                            "Il manuale tratta anche altri temi e non permette di valutare il sostegno disponibile a una singola persona.",
                            "https://www.amazon.it/-/en/psicologia-comunit%C3%A0-esperienze-benessere-contemporanee/dp/8829021377?crid=1F54VN2CR8M7V&dib=eyJ2IjoiMSJ9.MibkZbhuTCzOlVZUMcuwug.qN4KFJoHuFB6VoAWsBrOTWKuiSmHx0w6fBxrkYrZR3c&dib_tag=se&keywords=9788829021376&qid=1797861936&sprefix=9788829021376%2Caps%2C213&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=3aae841bb4b7d5162646bd4d12287f30&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "L'arte di aiutare (corso base)",
                            "Robert R. Carkhuff",
                            "Presenta abilità di ascolto e comunicazione utili per offrire sostegno e comprendere le esigenze di chi chiede aiuto.",
                            "Il testo riguarda soprattutto chi offre aiuto e non misura il sostegno percepito; le tecniche richiedono attenzione ai propri limiti.",
                            "https://www.amazon.it/-/en/Larte-aiutare-corso-Robert-Carkhuff/dp/8879461087?crid=38FSV5FJ5X1BR&dib=eyJ2IjoiMSJ9.pvu8BW-_MrD5wrBCm2MCVA.JY4s1of32REPXN7wfri5EMmfATc8B2ie9hCDRFMjemQ&dib_tag=se&keywords=9788879461085&qid=1797861914&sprefix=9788829021376%2Caps%2C224&sr=8-1&th=1&linkCode=ll2&tag=spaziotest-21&linkId=ef6358b2359fed4d330b8673fadb0253&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("flessibilita-psicologica", List.of(
                    new RecommendedReading(
                            "La trappola della felicità. Come smettere di tormentarsi e iniziare a vivere",
                            "Russ Harris",
                            "Propone esempi di come rapportarsi a pensieri ed emozioni difficili e scegliere azioni coerenti con ciò che conta.",
                            "Gli esercizi non costituiscono un percorso terapeutico individuale; il libro non garantisce esiti né interpreta il questionario di Spazio Test.",
                            "https://www.amazon.it/-/en/trappola-felicit%C3%A0-smettere-tormentarsi-iniziare/dp/8859030323?dib=eyJ2IjoiMSJ9.n0AJWmpaPQTgcMgLaPOnoA.XtZ9gig9WzH_WXudsPWeBIr5tycUzg_Bff0UO5JwgXg&dib_tag=se&keywords=9788859030324&qid=1797775336&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=0c335a12cff3dd4012acde591017b411&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "ACT. Teoria e pratica dell'Acceptance and Commitment Therapy",
                            "Steve C. Hayes, Kirk D. Strosahl, Kelly G. Wilson",
                            "Approfondisce i sei processi dell'ACT, tra cui accettazione, defusione, attenzione al presente e azioni orientate ai valori.",
                            "Manuale clinico destinato a lettori con preparazione specifica; non fornisce indicazioni terapeutiche individuali né valida il questionario originale dell'app.",
                            "https://www.amazon.it/-/en/Teoria-pratica-dellAcceptance-Commitment-Therapy/dp/8860305942?dib=eyJ2IjoiMSJ9.QU5FCdzBoriX3U9VKanYCQ.W-iSZYhlevA5upo4y5l7g5TDUfwpeHmxadtmJFBaSyM&dib_tag=se&keywords=9788860305947&qid=1797775362&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=7a5f8812a936a61dc6388606c7402200&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("presenza-mentale", List.of(
                    new RecommendedReading(
                            "Meditare con la vita. Tutto quello che c'è da sapere sulla mindfulness",
                            "Antonella Montano e Valentina Iadeluca",
                            "Introduce varie forme di meditazione e propone esempi per osservare l'esperienza nelle attività e nelle relazioni quotidiane.",
                            "Le pratiche sono facoltative e il volume include riferimenti psicoterapeutici; non interpreta il questionario di Spazio Test né garantisce benefici individuali.",
                            "https://www.amazon.it/-/en/Meditare-vita-quello-sapere-mindfulness/dp/8859027470?dib=eyJ2IjoiMSJ9.pEDSigFHhabWo_6l4e_ROw.n8B3mrzyRdfwa9JUwfquLIzA4QcUCRgIdhPGsm-Hj2M&dib_tag=se&keywords=9788859027478&qid=1797688703&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=34b7aa8e8865b0f0f08437c9250c20af&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Mindfulness per principianti",
                            "Jon Kabat-Zinn",
                            "Presenta in modo introduttivo l'attenzione al presente e le pratiche di consapevolezza proposte dall'autore.",
                            "È una guida alla pratica meditativa; la presenza mentale quotidiana non richiede meditazione e il libro non valida il questionario dell'app.",
                            "https://www.amazon.it/-/en/Mindfulness-principianti-Contenuto-digitale-accesso/dp/885754396X?dib=eyJ2IjoiMSJ9.ebkmcq1qB4EZf_D5O1WwfA.p8hZwj1qcykifPOguOnsSL4ixvlg6bt8JilQl9ZTo64&dib_tag=se&keywords=9788857543963&qid=1797688728&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=8d5a4b502b8cc7dbea86f94ecc966d41&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("curiosita-esplorazione", List.of(
                    new RecommendedReading(
                            "Curiosi. L'arte di fare le domande giuste nella scienza e nella vita",
                            "Mario Livio",
                            "Una divulgazione scientifica su come nasce la curiosità, con esempi di domande e scoperte dalla storia della scienza.",
                            "Privilegia scienza, creatività e casi biografici; non offre una misura della curiosità quotidiana né indicazioni sul profilo di una persona.",
                            "https://www.amazon.it/-/en/Curiosi-Larte-domande-giuste-scienza/dp/8817096008?dib=eyJ2IjoiMSJ9.NCBp3JHJGlXHau9Zr4iI9Q.t6JhE9B2qNeWqIXz7nuf8S3p6LHMFOaDVw9iH30hlNQ&dib_tag=se&keywords=9788817096003&qid=1796941099&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=3a9a3d70dd972d6887028de48d3e7494&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Una storia naturale della curiosità",
                            "Alberto Manguel",
                            "Un saggio letterario che esplora come le domande aprano nuove prospettive attraverso la lettura, a partire da Dante.",
                            "È una riflessione letteraria, non un manuale di psicologia sperimentale; non interpreta il questionario dell'app.",
                            "https://www.amazon.it/-/en/Una-storia-naturale-della-curiosit%C3%A0/dp/8807491931?dib=eyJ2IjoiMSJ9.Fl591vGurtQRmTdZVzEsNw.OEEZpatXwDHS4AvxKGVdxYa5vh9sODeFeKxNmOeQlnM&dib_tag=se&keywords=9788807491931&qid=1796941240&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=3bd753bac6a692a94a738c4ea21b8405&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("significato-vita", List.of(
                    new RecommendedReading(
                            "Il senso della vita tra logoterapia e cognitivismo esistenziale. Un approccio umanistico-esistenziale alla psicologia clinica",
                            "Aureliano Pacciolla e Giuseppe Crea (a cura di)",
                            "Un volume collettaneo di studi sul senso della vita e sulla ricerca di significato nel contesto della logoterapia e del cognitivismo esistenziale.",
                            "Il contesto è clinico e teorico; i modelli presentati non validano il questionario dell'app né permettono diagnosi o indicazioni individuali.",
                            "https://www.amazon.it/-/en/logoterapia-cognitivismo-esistenziale-umanistico-esistenziale-psicologia/dp/883511893X?dib=eyJ2IjoiMSJ9.eYjWBR8HtLXwRF0NRiKJ0A.T8e3ngumwqXeB9aquSzomNFg6Jupoes7K3XaAn8taMM&dib_tag=se&keywords=9788835118930&qid=1796824745&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=e8059c8377a39993eddc8bb9d935a921&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Orientamento e ricerca di senso. La prospettiva di Viktor E. Frankl",
                            "Pina Del Core e Daniela Pavoncello (a cura di)",
                            "Una raccolta di saggi ed esperienze sulla ricerca di senso nella progettualità futura e nell'orientamento educativo e professionale.",
                            "È centrata sull'orientamento in contesti specifici; non descrive ogni forma di significato nella vita e non interpreta il test dell'app.",
                            "https://www.amazon.it/-/en/Orientamento-ricerca-senso-prospettiva-Viktor/dp/8835149606?dib=eyJ2IjoiMSJ9.Wc9XVmnhmSKDZwpwyJ1--A.G_8LZzOPJnsraLKhJbQN5cZwdJoWsiweql6vG49c3rs&dib_tag=se&keywords=9788835149606&qid=1796824782&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=f3b7d1d803480401795839a9d5e5713f&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("gratitudine", List.of(
                    new RecommendedReading(
                            "Saper dire grazie. Perché conviene",
                            "Camillo Regalia e Giorgia Paleari",
                            "Un saggio introduttivo che presenta che cosa si intende per gratitudine, quando si prova e come si lega alle relazioni nelle diverse fasi della vita.",
                            "È una sintesi divulgativa; non implica che si debba provare gratitudine in ogni relazione e non valida o interpreta il questionario originale dell'app.",
                            "https://www.amazon.it/-/en/Saper-dire-grazie-Perch%C3%A9-conviene/dp/8815263721?dib=eyJ2IjoiMSJ9.x_sZQzVDX-BvoUqzXsQ-QA.wEIEBaISnxXm4hz2PnoKAQLMyEc803Om4oMJ4bi_L1U&dib_tag=se&keywords=9788815263728&qid=1796651824&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=6d9807fe5cdac5238bc68e46171fed50&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "«Io ti ringrazio». Coltivare la gratitudine per il benessere di tutti",
                            "Camillo Regalia e Francesca Danioni",
                            "Un saggio divulgativo sull'esperienza della gratitudine e sulla reciprocità nelle relazioni familiari e sociali.",
                            "Ha un'enfasi sui benefici relazionali; la gratitudine non è un obbligo verso chi ha arrecato danno e il libro non garantisce benessere né interpreta il test dell'app.",
                            "https://www.amazon.it/-/en/%C2%ABIo-ti-ringrazio%C2%BB-Camillo-Regalia/dp/8892223593?dib=eyJ2IjoiMSJ9.MJf2778jBwG5VvKQFx6Mwg.JOX6OkpaJPP5EN-Ei7SkfyGAW0MbLGzoLzmQmhXAEvQ&dib_tag=se&keywords=9788892223592&qid=1796651880&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=3d8c1408aea48e85d0fc2ec1ce820178&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("stonewalling", List.of(
                    new RecommendedReading(
                            "D'amore e non d'accordo. Quando litigare rafforza la coppia",
                            "John M. Gottman e Julie Schwartz Gottman",
                            "Una guida che affronta i modi in cui le coppie litigano e propone esercizi per riconoscere comportamenti che bloccano il dialogo.",
                            "Il volume è centrato sul conflitto di coppia, non identifica lo stonewalling in una persona e non accerta le intenzioni del partner. In presenza di intimidazione o violenza, la sicurezza viene prima degli esercizi di confronto.",
                            "https://www.amazon.it/dp/8832857170?&linkCode=ll2&tag=spaziotest-21&linkId=d34def9f3e23e539476227f0e1cc42ee&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Se la coppia è in crisi. Smetti di lottare, riconcilia le differenze e rafforza la relazione con l'Acceptance and Commitment Therapy",
                            "Russ Harris (a cura di Francesca Scaglia e Massimo Ronchei)",
                            "Una guida pratica per osservare i conflitti, distinguere differenze e scegliere come rispondere nelle relazioni di coppia.",
                            "Riguarda le difficoltà di coppia in generale, non specificamente lo stonewalling; non interpreta il comportamento del partner né sostituisce un supporto professionale o una valutazione della sicurezza.",
                            "https://www.amazon.it/dp/883517645X?&linkCode=ll2&tag=spaziotest-21&linkId=f4af1656ef804adf4bf0d32ca7506791&gaOptInStatus=true&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("ruminazione-mentale", List.of(
                    new RecommendedReading(
                            "Catene mentali. Psicologia e psicopatologia della ruminazione",
                            "Carmela Mento, Clara Lombardo, Chiara La Barbiera e Maria Rosaria Anna Muscatello (a cura di)",
                            "Un volume scientifico che esamina la ruminazione e il rimuginio in diversi contesti clinici e di ricerca.",
                            "È un testo tecnico destinato soprattutto a professionisti e studenti: non permette di interpretare il questionario né di attribuire un disturbo a chi legge.",
                            "https://www.amazon.it/-/en/Catene-mentali-Psicologia-psicopatologia-ruminazione/dp/8835188202?dib=eyJ2IjoiMSJ9.C5TXGbXbeC7u33xW_NQq4g.z8XAuJ_8obDaTa-rhQmP8xuTe4CXlnO2ErKZzusIlBo&dib_tag=se&keywords=9788835188209&qid=1792414900&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=2ded8748a0c32dedefbca0ca9deb91f4&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Rimuginio. Teoria e terapia del pensiero ripetitivo",
                            "Gabriele Caselli, Giovanni M. Ruggiero e Sandra Sassaroli",
                            "Una trattazione teorica, empirica e clinica del pensiero negativo ripetitivo, che include rimuginio e ruminazione.",
                            "Il focus è più ampio della ruminazione mentale e il testo è rivolto soprattutto a lettori con interesse clinico: non è una guida di autodiagnosi o un'interpretazione del risultato.",
                            "https://www.amazon.it/-/en/Rimuginio-Teoria-terapia-pensiero-ripetitivo/dp/8860309026?dib=eyJ2IjoiMSJ9.PHEpTm6OnHEohhblIoMy-A.9flKnlBdTorKbTqfwU-TbMbTtym_olrBk8winVwD8_A&dib_tag=se&keywords=9788860309020&qid=1792414974&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=8270e5432ee43bf609dfed9c87b2dc82&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("autocompassione", List.of(
                    new RecommendedReading(
                            "La self-compassion. Il potere dell'essere gentili con se stessi",
                            "Kristin Neff (a cura di Gina Siddu Pilia)",
                            "Un saggio introduttivo sulla gentilezza verso di sé, sull'umanità condivisa e sulla consapevolezza nei momenti difficili.",
                            "Alterna ricerca, esperienze personali ed esercizi: non interpreta le risposte al questionario e non garantisce un cambiamento o sostituisce un supporto professionale.",
                            "https://www.amazon.it/-/en/self-compassion-potere-dellessere-gentili-stessi/dp/8891781673?dib=eyJ2IjoiMSJ9.60gUAXji3OKZMEQvQZJUzA.uTXx2J7N_94xJbuJ2sZ0B6eL4VGncKfUglH_ZMlk2vA&dib_tag=se&keywords=9788891781673&qid=1792328557&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=b83394609ea239915e4df2743d5b79b7&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Programma di autocompassione e mindfulness. Esercizi e meditazioni guidate",
                            "Christopher Germer e Kristin Neff (a cura di Fabio Giommi e Antonella Commellato)",
                            "Un percorso pratico basato sul programma Mindful Self-Compassion, con esercizi e meditazioni guidate da svolgere secondo le proprie possibilità.",
                            "Il libro propone attività personali, non una valutazione individuale: non valida né interpreta il questionario e non sostituisce un percorso professionale quando necessario.",
                            "https://www.amazon.it/-/en/Programma-autocompassione-mindfulness-Esercizi-meditazioni/dp/882145505X?dib=eyJ2IjoiMSJ9.nVBuPFxvqoWUVUJLhwm9dw.C-Jn3LUx_JPcE0EQO7nn9xFOsqSSpc44Vjk6LfUIblY&dib_tag=se&keywords=9788821455056&qid=1792328601&sr=8-1&linkCode=ll2&tag=spaziotest-21&linkId=3d36111d7cc0cf045547b553a7c1c3f5&ref_=as_li_ss_tl",
                            true
                    )
            )),
            Map.entry("ansia-sociale", List.of(
                    new RecommendedReading(
                            "Stop all'ansia sociale. Strategie per affrontare e gestire la timidezza",
                            "Nicola Marsigli",
                            "Un manuale di auto-aiuto basato sulla terapia cognitivo-comportamentale, con strategie ed esercizi su ansia anticipatoria, valutazione post-evento, pensieri e graduale esposizione alle situazioni sociali.",
                            "È una risorsa editoriale di auto-aiuto: non interpreta il risultato del questionario, non formula una diagnosi e non sostituisce un percorso con un professionista.",
                            "https://www.amazon.it/-/en/allansia-sociale-Strategie-affrontare-timidezza/dp/8859016339?dib=eyJ2IjoiMSJ9.JKTYAqEHzOcxkdSH2jJXyQ.JLCrSqfn71eh-Ztbx8hreFDqgslXUp-tV5NsTrgS1J4&dib_tag=se&keywords=9788859016335&qid=1789583144&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=60976a536df3aea65e7b043352cff207&ref_=as_li_ss_tl",
                            true
                    ),
                    new RecommendedReading(
                            "Quaderno di esercizi per vincere l'ansia sociale",
                            "Duccio Baroni, Laura Caccico, Serena Ciandri e altri autori",
                            "Un quaderno operativo di auto-aiuto con dieci step, esercizi e attività per esplorare paura del giudizio, pensieri e comportamenti di evitamento nelle situazioni sociali.",
                            "Gli esercizi sono materiali di auto-aiuto e non sono una valutazione individuale: non permettono di interpretare il risultato del questionario, formulare una diagnosi o sostituire un supporto professionale.",
                            "https://www.amazon.it/-/en/Quaderno-esercizi-vincere-lansia-sociale/dp/8859025877?dib=eyJ2IjoiMSJ9.szV2dvrpHaRj-aDX8xH4Rw.qdbTHnEk_1DVb1sQ8fO65rQqmyoSPdpJKfl_Br4Wznw&dib_tag=se&keywords=9788859025870&qid=1789583183&s=books&sr=1-1&linkCode=ll2&tag=spaziotest-21&linkId=6c67db138cb6455a94d1573dbe54043e&ref_=as_li_ss_tl",
                            true
                    )
            ))
    );

    public List<RecommendedReading> findByTestId(String testId) {
        return readingsByTestId.getOrDefault(testId, List.of());
    }
}
