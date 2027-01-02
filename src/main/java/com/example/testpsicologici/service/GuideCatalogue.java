package com.example.testpsicologici.service;

import com.example.testpsicologici.model.GuideReference;
import com.example.testpsicologici.model.GuideSection;
import com.example.testpsicologici.model.InformationGuide;
import com.example.testpsicologici.model.GuideSuggestion;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class GuideCatalogue {

    private final List<InformationGuide> guides = List.of(
            new InformationGuide(
                    "autismo-adulti",
                    "tratti-autistici-adulti",
                    "Autismo nell'adulto",
                    "Autismo nell'adulto: caratteristiche, segnali e valutazione",
                    "Autismo negli adulti: caratteristiche e segnali | Spazio Test",
                    "Una guida concisa all'autismo nell'adulto: caratteristiche, differenze sensoriali, masking, valutazione specialistica e limiti dei test online.",
                    "L'autismo è una condizione del neurosviluppo che può influenzare comunicazione, interazione, flessibilità, interessi e percezione sensoriale. Nell'adulto può essere riconosciuto tardi e presentarsi in modi molto diversi da persona a persona.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è l'autismo",
                                    List.of(
                                            "L'autismo è una differenza del neurosviluppo presente fin dalle prime fasi della vita. Non è una malattia acquisita e non coincide con un unico modo di pensare, comunicare o vivere le relazioni.",
                                            "Si parla di spettro perché caratteristiche, bisogni di supporto, punti di forza e difficoltà possono combinarsi con intensità molto diverse. Una persona può essere autonoma in molte aree e incontrare comunque fatica in contesti sociali, sensoriali o poco prevedibili."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esperienze possibili",
                                    "Come può manifestarsi nell'adulto",
                                    List.of(
                                            "Le caratteristiche non sono identiche per tutti e non devono essere tutte presenti nello stesso modo. Alcuni adulti sviluppano strategie per adattarsi alle aspettative sociali: questo processo, spesso chiamato masking, può rendere i segnali meno visibili e richiedere molta energia."
                                    ),
                                    List.of(
                                            "Comunicazione e reciprocità: interpretare tono, gesti, sottintesi o turni della conversazione può richiedere attenzione consapevole.",
                                            "Routine e cambiamenti: programmare in anticipo e mantenere una certa prevedibilità può aiutare a sentirsi più stabili.",
                                            "Interessi e attenzione: alcuni argomenti possono essere vissuti con particolare intensità, precisione e continuità.",
                                            "Percezione sensoriale: suoni, luci, odori, consistenze, temperature o contatto fisico possono essere avvertiti in modo più o meno intenso."
                                    )
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Singole caratteristiche non bastano per una diagnosi",
                                    List.of(
                                            "Preferire la routine, sentirsi affaticati dopo una situazione sociale o essere sensibili ai rumori non significa automaticamente essere autistici. Esperienze simili possono comparire anche in relazione ad ansia, ADHD, difficoltà comunicative, stress, depressione, disturbi ossessivo-compulsivi o condizioni fisiche e sensoriali.",
                                            "Per questo contano la storia dello sviluppo, la presenza delle caratteristiche in più contesti, il loro andamento nel tempo e l'impatto concreto sulla vita. Anche eventuali condizioni coesistenti devono essere considerate senza attribuire ogni esperienza a un'unica spiegazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Valutazione",
                                    "Che cosa considera un percorso specialistico",
                                    List.of(
                                            "Una valutazione dell'autismo nell'adulto è un processo complessivo condotto da professionisti con competenze specifiche. Può includere colloqui, strumenti strutturati, osservazione, informazioni sulla vita attuale e, quando disponibili e pertinenti, elementi relativi all'infanzia.",
                                            "L'obiettivo non è contare alcuni segnali isolati, ma comprendere comunicazione sociale, comportamenti e interessi, sensibilità sensoriale, funzionamento quotidiano, bisogni di supporto e possibili spiegazioni alternative. Un questionario online, compreso quello di Spazio Test, non può confermare né escludere una diagnosi."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esempio guidato",
                                    "Una riunione rumorosa: osservare ambiente e comunicazione",
                                    List.of(
                                            "Immagina una riunione con più persone che parlano insieme, luci intense e cambi di programma. Puoi seguire meglio lo scambio quando il turno di parola è chiaro o l'ordine del giorno è disponibile; la fatica in quella stanza, da sola, non indica autismo. Rumore, stress, sonno e familiarità con il gruppo possono cambiare l'esperienza.",
                                            "Confronta la stessa attività in ambienti diversi e, se ti è utile, chiedi un'informazione scritta o un luogo meno rumoroso. Osservare che cosa cambia può aiutarti a descrivere un bisogno pratico; non ricostruisce la storia dello sviluppo e non sostituisce una valutazione specialistica."
                                    ),
                                    List.of(
                                            "Quale parte della riunione è stata difficile: rumore, turni, cambiamento o altro?",
                                            "Che cosa è cambiato in un contesto più prevedibile o meno intenso sul piano sensoriale?",
                                            "Se vuoi chiedere un adattamento, indica una modifica concreta utile per quella situazione, senza dover attribuire subito una causa alla difficoltà."
                                    )
                            ),
                            new GuideSection(
                                    "Supporto",
                                    "Quando può essere utile parlarne con qualcuno",
                                    List.of(
                                            "Può essere utile chiedere un confronto qualificato se queste esperienze sono presenti da molto tempo, richiedono uno sforzo significativo o incidono su relazioni, studio, lavoro, autonomia o benessere. Un primo passo può essere parlarne con il medico di base o informarsi sui servizi specializzati disponibili nel proprio territorio.",
                                            "Cercare una valutazione non serve a dimostrare qualcosa partendo da un risultato online: può invece aiutare a comprendere meglio la propria storia, distinguere spiegazioni diverse e individuare eventuali forme di supporto."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, comunicazione sociale, segnali impliciti, routine, flessibilità, interessi e sensibilità sensoriale. Le risposte offrono una traccia di auto-osservazione e non una conclusione clinica.",
                    "La guida mette in relazione comunicazione, routine e sensibilità sensoriale con la varietà delle esperienze adulte. Invita a considerare storia dello sviluppo, contesti e possibili spiegazioni alternative prima di attribuire un significato a singole caratteristiche o alle risposte al questionario.",
                    List.of(
                            new GuideReference(
                                    "What is autism? — NHS",
                                    "https://www.nhs.uk/conditions/autism/what-is-autism/",
                                    "Riferimento per descrivere l'autismo come differenza del neurosviluppo e chiarire la varietà delle esperienze e delle condizioni che possono coesistere."
                            ),
                            new GuideReference(
                                    "Signs of autism in adults — NHS",
                                    "https://www.nhs.uk/conditions/autism/signs-in-adults/",
                                    "Riferimento per comunicazione, linguaggio implicito, routine, interessi, differenze sensoriali e masking nell'età adulta."
                            ),
                            new GuideReference(
                                    "Autism spectrum disorder in adults: diagnosis and management — NICE CG142",
                                    "https://www.nice.org.uk/guidance/cg142/chapter/Recommendations",
                                    "Riferimento per storia dello sviluppo, funzionamento nei diversi contesti, valutazione complessiva e possibili condizioni alternative o coesistenti."
                            ),
                            new GuideReference(
                                    "Clinical testing and diagnosis for autism spectrum disorder — CDC",
                                    "https://www.cdc.gov/autism/hcp/diagnosis/index.html",
                                    "Riferimento per le aree della comunicazione e interazione sociale, i comportamenti ripetitivi, gli interessi, la flessibilità e la reattività sensoriale."
                            ),
                            new GuideReference(
                                    "Diagnosi e trattamento del disturbo dello spettro autistico negli adulti — ISS/SNLG",
                                    "https://www.iss.it/documents/20126/8968214/Linea_Guida_ASD_adulti.pdf/b15434a0-3bcd-60c0-46b2-e5b34dc170bd?t=1691389267884",
                                    "Linea guida italiana consultata per valutazione complessiva, diagnosi differenziale, condizioni coesistenti e organizzazione del supporto nell'adulto; non valida il questionario dell'app."
                            )
                    )
            ),
            new InformationGuide(
                    "adhd-adulti",
                    "tratti-adhd-adulti",
                    "ADHD nell'adulto",
                    "ADHD nell'adulto: caratteristiche, segnali e valutazione",
                    "ADHD negli adulti: sintomi e caratteristiche | Spazio Test",
                    "Una guida concisa all'ADHD nell'adulto: disattenzione, irrequietezza, impulsività, valutazione specialistica e limiti dei test online.",
                    "L'ADHD è una condizione del neurosviluppo associata a modalità persistenti di disattenzione e/o iperattività-impulsività. Nell'adulto può incidere su organizzazione, gestione del tempo, continuità nelle attività, relazioni e lavoro, ma si presenta in modi diversi da persona a persona.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è l'ADHD",
                                    List.of(
                                            "L'ADHD, o disturbo da deficit di attenzione e iperattività, è una condizione del neurosviluppo. Le sue caratteristiche iniziano nell'infanzia, anche quando vengono riconosciute soltanto in età adulta, e possono cambiare nel modo in cui si manifestano nel corso della vita.",
                                            "Non tutte le persone presentano lo stesso profilo: per alcune prevalgono le difficoltà attentive e organizzative, per altre irrequietezza e impulsività, mentre molte riconoscono aspetti di entrambe le aree."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esperienze possibili",
                                    "Come può manifestarsi nell'adulto",
                                    List.of(
                                            "Nell'adulto l'iperattività non coincide necessariamente con un movimento evidente e continuo: può essere vissuta come irrequietezza interna o difficoltà a rallentare. Alcune persone sviluppano inoltre strategie di compensazione che rendono le difficoltà meno visibili, pur richiedendo molto impegno."
                                    ),
                                    List.of(
                                            "Attenzione: distrarsi facilmente, perdere il filo, dimenticare informazioni o faticare a mantenere la concentrazione su compiti poco stimolanti.",
                                            "Organizzazione e tempo: iniziare o completare attività, stabilire priorità, rispettare scadenze e ricordare appuntamenti può richiedere uno sforzo particolare.",
                                            "Irrequietezza: sentirsi spesso in movimento, cercare stimoli, parlare molto o trovare difficile restare fermi e attendere.",
                                            "Impulsività: interrompere, rispondere prima del tempo o prendere decisioni rapide senza riuscire a considerare pienamente le conseguenze."
                                    )
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Distrazione e impulsività non indicano sempre ADHD",
                                    List.of(
                                            "Dimenticare un appuntamento, rimandare un compito o attraversare un periodo di scarsa concentrazione è comune e non basta per parlare di ADHD. Stress, sonno insufficiente, ansia, depressione, uso di sostanze, condizioni fisiche o altri profili neurodivergenti possono produrre esperienze simili o coesistere con l'ADHD.",
                                            "In una valutazione contano la persistenza nel tempo, l'esordio nell'infanzia, la presenza in più contesti e l'interferenza con aspetti importanti della vita. Le difficoltà non vengono interpretate come mancanza di volontà o di interesse."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Valutazione",
                                    "Che cosa considera un percorso specialistico",
                                    List.of(
                                            "La diagnosi viene formulata da un professionista qualificato attraverso una valutazione clinica e psicosociale complessiva. Il percorso considera storia dello sviluppo, esperienze scolastiche e lavorative, funzionamento attuale, salute fisica e mentale e manifestazioni nei diversi ambienti di vita.",
                                            "Questionari e scale possono offrire informazioni aggiuntive, ma non sono sufficienti da soli. È necessario valutare anche possibili spiegazioni alternative e condizioni coesistenti. Il questionario di Spazio Test non può quindi confermare né escludere l'ADHD."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto",
                                    "Quando può essere utile chiedere un confronto",
                                    List.of(
                                            "Può essere utile parlarne con un professionista se queste esperienze erano presenti già nell'infanzia, compaiono in più situazioni e interferiscono con studio, lavoro, relazioni, gestione domestica, sicurezza o benessere. Un primo passo può essere rivolgersi al medico di base o informarsi sui servizi specializzati disponibili nel proprio territorio.",
                                            "Una valutazione accurata può aiutare a comprendere il proprio profilo, distinguere cause diverse e individuare strategie, adattamenti o forme di supporto appropriate alla situazione individuale."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, attenzione, organizzazione, gestione del tempo, irrequietezza e impulsività. Le risposte aiutano a osservare la frequenza percepita di queste esperienze e non costituiscono uno screening validato o una diagnosi.",
                    "La guida distingue le difficoltà di attenzione e organizzazione che una persona può osservare dalla valutazione dell'ADHD nell'adulto. Collega irrequietezza e impulsività al funzionamento quotidiano, ricordando che storia personale, contesti e altre spiegazioni richiedono un confronto specialistico.",
                    List.of(
                            new GuideReference(
                                    "ADHD in adults — NHS",
                                    "https://www.nhs.uk/conditions/adhd-adults/",
                                    "Riferimento per disattenzione, organizzazione, irrequietezza, impulsività, variabilità dei profili e possibili condizioni alternative o coesistenti."
                            ),
                            new GuideReference(
                                    "Attention deficit hyperactivity disorder: diagnosis and management — NICE NG87",
                                    "https://www.nice.org.uk/guidance/ng87/chapter/recommendations",
                                    "Riferimento per esordio nell'infanzia, presenza in più contesti, impatto sul funzionamento e valutazione clinica e psicosociale specialistica."
                            ),
                            new GuideReference(
                                    "Attention-Deficit/Hyperactivity Disorder: What You Need to Know — NIMH",
                                    "https://www.nimh.nih.gov/health/publications/attention-deficit-hyperactivity-disorder-what-you-need-to-know",
                                    "Riferimento per manifestazioni nell'adulto, andamento nel corso della vita, raccolta della storia personale e necessità di considerare sonno, stress, salute mentale e condizioni fisiche."
                            ),
                            new GuideReference(
                                    "Validity of the Italian Version of DIVA-5 — Di Lorenzo e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/39942433/",
                                    "Studio italiano recente su un'intervista clinica per adulti, consultato per il contesto nazionale e la valutazione strutturata; il campione specialistico e lo strumento diverso impediscono di trasferire proprietà al test online."
                            )
                    )
            ),
            new InformationGuide(
                    "disturbo-ossessivo-compulsivo",
                    "tratti-ossessivo-compulsivi",
                    "Disturbo ossessivo-compulsivo (DOC)",
                    "Disturbo ossessivo-compulsivo (DOC): pensieri e compulsioni",
                    "Disturbo ossessivo-compulsivo (DOC): sintomi | Spazio Test",
                    "Una guida concisa al disturbo ossessivo-compulsivo: ossessioni, compulsioni, rituali mentali, impatto quotidiano e possibilità di supporto.",
                    "Il disturbo ossessivo-compulsivo (DOC) è caratterizzato da ossessioni, compulsioni o entrambe. I pensieri, le immagini o gli impulsi intrusivi possono provocare forte disagio; i comportamenti o gli atti mentali ripetitivi cercano di ridurlo, ma spesso alimentano un ciclo che tende a ripresentarsi.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cosa sono ossessioni e compulsioni",
                                    List.of(
                                            "Le ossessioni sono pensieri, immagini, impulsi o dubbi ricorrenti, indesiderati e intrusivi. Possono riguardare contaminazione, responsabilità e paura di causare danni, ordine, simmetria o contenuti percepiti come inaccettabili.",
                                            "Le compulsioni sono comportamenti o atti mentali ripetitivi che la persona sente di dover eseguire. Controllare, lavarsi, contare, riordinare, ripetere parole mentalmente, cercare rassicurazioni o evitare determinate situazioni sono alcuni esempi possibili. Non tutte le compulsioni sono visibili agli altri."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Il meccanismo",
                                    "Come può mantenersi il ciclo ossessivo-compulsivo",
                                    List.of(
                                            "Un'ossessione può generare ansia, disgusto, colpa o una forte sensazione di incertezza. La compulsione viene messa in atto per neutralizzare il pensiero, prevenire una conseguenza temuta o ottenere la sensazione che qualcosa sia finalmente a posto.",
                                            "Il sollievo prodotto dal rituale è generalmente temporaneo. Quando il dubbio o il disagio ritornano, la persona può sentire il bisogno di ripetere il comportamento, rafforzando il ciclo tra ossessione e compulsione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Un pensiero intrusivo non è un'intenzione",
                                    List.of(
                                            "Pensieri indesiderati, anche insoliti o disturbanti, possono comparire in molte persone. Avere un'immagine mentale violenta, sessuale o offensiva non significa desiderarla né essere sul punto di agire: nel DOC questi contenuti sono spesso vissuti proprio come estranei, spaventosi o contrari ai propri valori.",
                                            "Anche ricontrollare occasionalmente una porta o preferire un certo ordine non indica di per sé un disturbo. Diventano rilevanti la persistenza, la difficoltà a interrompere il ciclo, il tempo assorbito, il disagio e l'interferenza con relazioni, studio, lavoro o attività quotidiane."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Valutazione",
                                    "Che cosa considera un percorso specialistico",
                                    List.of(
                                            "Una valutazione considera la natura di ossessioni e compulsioni, il tempo che occupano, il livello di sofferenza, gli evitamenti e il loro effetto sul funzionamento. Esplora inoltre l'andamento nel tempo, la salute generale e l'eventuale presenza di ansia, depressione, tic o altre condizioni che possono coesistere o richiedere una lettura differente.",
                                            "Un questionario può aiutare a descrivere alcune esperienze, ma non basta a formulare o escludere una diagnosi. Il risultato del test di Spazio Test deve quindi essere letto esclusivamente come spunto di auto-osservazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto",
                                    "Quando può essere utile chiedere un confronto",
                                    List.of(
                                            "Può essere utile rivolgersi a un professionista se pensieri intrusivi, rituali, richieste di rassicurazione o evitamenti provocano forte disagio, richiedono molto tempo o limitano la vita quotidiana. Parlare apertamente dei contenuti può essere difficile, ma i sintomi del DOC sono involontari e non costituiscono una colpa personale.",
                                            "Esistono trattamenti specifici. Le linee guida includono tra le opzioni la terapia cognitivo-comportamentale con esposizione e prevenzione della risposta (ERP) e, secondo le necessità valutate con un professionista, trattamenti farmacologici. Il percorso più appropriato dipende dalla situazione individuale."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, pensieri intrusivi e dubbio, contaminazione e pulizia, controlli, responsabilità, ordine, ripetizione e rituali mentali. Non misura da solo disagio, storia personale e funzionamento necessari per una valutazione clinica.",
                    "La guida separa il contenuto di un pensiero intrusivo dall'intenzione di agire e descrive il rapporto tra dubbio, sollievo temporaneo e rituali. Questa distinzione aiuta a leggere le risposte al questionario senza scambiare la presenza di un pensiero per una conclusione sulla persona.",
                    List.of(
                            new GuideReference(
                                    "Symptoms – Obsessive compulsive disorder (OCD) — NHS",
                                    "https://www.nhs.uk/mental-health/conditions/obsessive-compulsive-disorder-ocd/symptoms/",
                                    "Riferimento per distinguere ossessioni, disagio e compulsioni, descrivere il sollievo temporaneo dei rituali e chiarire che un pensiero intrusivo non equivale all'intenzione di agire."
                            ),
                            new GuideReference(
                                    "Obsessive-Compulsive Disorder: When Unwanted Thoughts or Repetitive Behaviors Take Over — NIMH",
                                    "https://www.nimh.nih.gov/health/publications/obsessive-compulsive-disorder-when-unwanted-thoughts-or-repetitive-behaviors-take-over",
                                    "Riferimento per esempi di ossessioni e compulsioni e per considerare controllo, tempo occupato, sollievo temporaneo, disagio e interferenza nella vita quotidiana."
                            ),
                            new GuideReference(
                                    "Obsessive-compulsive disorder and body dysmorphic disorder: treatment — NICE CG31",
                                    "https://www.nice.org.uk/guidance/cg31/chapter/Recommendations",
                                    "Riferimento per la natura involontaria dei sintomi, la valutazione del disagio e del funzionamento e le opzioni di trattamento per gli adulti, inclusa la CBT con ERP."
                            ),
                            new GuideReference(
                                    "The Italian version of the Obsessive Compulsive Inventory — Sica e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/18701254/",
                                    "Validazione italiana su campioni comunitario e clinico consultata per multidimensionalità e sensibilità al livello di istruzione; punteggi e proprietà dell'OCI-R non sono trasferiti al questionario dell'app."
                            )
                    )
            ),
            new InformationGuide(
                    "autostima",
                    "autostima",
                    "Autostima",
                    "Autostima: che cos'è, come cambia e come sostenerla",
                    "Autostima: cos'è e come migliorarla | Spazio Test",
                    "Una guida concisa all'autostima: valore personale, fiducia, autocritica, confronto con gli altri e modi concreti per costruire un rapporto più equilibrato con sé.",
                    "L'autostima riguarda la valutazione soggettiva del proprio valore come persona. Non coincide con l'essere sempre sicuri, con il riuscire in tutto o con il sentirsi superiori agli altri: una base sufficientemente solida permette di riconoscere qualità e limiti senza far dipendere il proprio valore da un singolo risultato o giudizio.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è l'autostima",
                                    List.of(
                                            "L'autostima comprende il modo in cui una persona considera, accetta e rispetta sé stessa. È una valutazione interna e non una misura oggettiva di capacità, risultati, aspetto o approvazione ricevuta dagli altri.",
                                            "Avere un'autostima equilibrata non significa pensarsi perfetti. Significa riuscire a mantenere un senso di dignità e valore anche quando si commette un errore, si riceve una critica o si incontra un limite."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni utili",
                                    "Autostima e fiducia in sé non sono la stessa cosa",
                                    List.of(
                                            "La fiducia personale può riferirsi a un compito o a una situazione specifica: ci si può sentire competenti nel lavoro e insicuri nelle relazioni, oppure avere dubbi su una capacità mantenendo comunque un senso di valore personale.",
                                            "Anche autostima e narcisismo non coincidono. Riconoscersi degni di rispetto non richiede di considerarsi migliori degli altri né di ignorare i propri limiti."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esperienze possibili",
                                    "Come può manifestarsi una bassa autostima",
                                    List.of(
                                            "Tutti attraversano momenti di insicurezza. Quando però il giudizio negativo diventa abituale, può portare a leggere errori e critiche come prove di scarso valore, svalutare i risultati positivi o dipendere molto da confronto, conferme e approvazione.",
                                            "Evitare sfide, relazioni o occasioni per paura di fallire può offrire sollievo nel breve periodo, ma nel tempo può rafforzare i dubbi e ridurre le opportunità di costruire esperienze diverse."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Da che cosa può essere influenzata",
                                    List.of(
                                            "L'autostima può risentire dei messaggi ricevuti durante la crescita, delle aspettative proprie e altrui, delle relazioni, del confronto sociale, dello stress e di eventi difficili come perdite, malattie o cambiamenti importanti. Non esiste però una causa unica valida per tutti.",
                                            "Gli studi longitudinali la descrivono come relativamente stabile, ma non immutabile: può evolvere nel corso della vita e cambiare attraverso nuove esperienze, relazioni e modi diversi di interpretare sé stessi."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Strumenti e supporto",
                                    "Come costruire un rapporto più equilibrato con sé",
                                    List.of(
                                            "Può essere utile osservare le convinzioni negative automatiche e verificare se descrivono davvero l'intera situazione; riconoscere qualità e progressi senza negare le difficoltà; rivolgersi a sé con la stessa misura che si userebbe con una persona cara; esercitare confini e assertività; affrontare obiettivi realistici per passi graduali.",
                                            "Non si tratta di imporsi pensieri positivi o di eliminare ogni insicurezza. Se autocritica, vergogna, evitamento o bisogno di approvazione provocano sofferenza persistente o limitano scelte e relazioni, un confronto con uno psicologo o psicoterapeuta può aiutare a comprenderne le origini e i meccanismi."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, valore personale e autoaccettazione, fiducia ed espressione dei bisogni, risposta a errori e critiche, confronto e bisogno di approvazione. Non misura il valore della persona e non costituisce una valutazione clinica.",
                    "La guida distingue il valore che una persona attribuisce a sé dalla fiducia in un compito specifico: un errore o una critica possono toccare entrambi, ma non li rendono equivalenti. Propone di osservare se il giudizio su un episodio si estende all'intera persona, lasciando spazio al contesto e ai cambiamenti nel tempo.",
                    List.of(
                            new GuideReference(
                                    "Rosenberg Self-Esteem Scale — University of Maryland",
                                    "https://socy.umd.edu/about-us/rosenberg-self-esteem-scale",
                                    "Riferimento per il costrutto di autostima globale e per considerare insieme valutazioni positive di sé e tendenze all'autosvalutazione."
                            ),
                            new GuideReference(
                                    "The Development of Self-Esteem — Orth e Robins",
                                    "https://doi.org/10.1177/0963721414547414",
                                    "Revisione di studi longitudinali consultata per definire l'autostima come valutazione soggettiva del proprio valore, distinta da capacità oggettive e narcisismo, e relativamente stabile ma modificabile nel tempo."
                            ),
                            new GuideReference(
                                    "Raising low self-esteem — NHS",
                                    "https://www.nhs.uk/mental-health/self-help/tips-and-support/raise-low-self-esteem/",
                                    "Riferimento per oscillazioni comuni, possibili influenze, evitamento, autocritica, assertività, obiettivi graduali e possibilità di ricorrere a un supporto professionale."
                            ),
                            new GuideReference(
                                    "On the factor structure of the Rosenberg Self-Esteem Scale — Alessandri e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/25580614/",
                                    "Studio con campioni italiano ed europei consultato per struttura e invarianza della misura di Rosenberg; non fornisce norme o soglie applicabili a Spazio Test."
                            )
                    )
            ),
            new InformationGuide(
                    "dipendenza-affettiva",
                    "dipendenza-affettiva",
                    "Dipendenza affettiva",
                    "Dipendenza affettiva: segnali, confini e autonomia",
                    "Dipendenza affettiva: segnali e relazioni | Spazio Test",
                    "Una guida concisa alla dipendenza affettiva: paura dell'abbandono, rassicurazione, autonomia, confini, attaccamento e differenza tra difficoltà relazionali e violenza.",
                    "L'espressione “dipendenza affettiva” viene usata per descrivere dinamiche in cui la relazione assume una centralità rigida e il bisogno dell'altra persona limita autonomia, benessere o capacità di proteggere i propri confini. Non esiste però una definizione diagnostica condivisa: è più utile osservare esperienze, contesto e conseguenze concrete che applicare un'etichetta.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cosa si intende per dipendenza affettiva",
                                    List.of(
                                            "Nella letteratura si incontrano espressioni come dipendenza affettiva, dipendenza emotiva e love addiction. Il costrutto è ancora eterogeneo e non dispone di criteri diagnostici ufficiali condivisi; un questionario online non può quindi stabilire la presenza di un disturbo.",
                                            "Il termine può comunque aiutare a parlare di pattern relazionali che persistono nonostante sofferenza, rinunce o conseguenze negative, purché non trasformi il normale bisogno di vicinanza in qualcosa di automaticamente patologico."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Relazioni",
                                    "Legame e interdipendenza non significano perdere sé stessi",
                                    List.of(
                                            "Avere bisogno di affetto, sostegno e rassicurazione è parte delle relazioni. In un'interdipendenza equilibrata, vicinanza e reciprocità possono convivere con interessi, amicizie, decisioni e spazi personali.",
                                            "Una dinamica può diventare limitante quando la paura della separazione domina le scelte, il proprio valore dipende quasi interamente dall'altro o preservare il rapporto richiede rinunce continue e la soppressione dei propri bisogni."
                                    ),
                                    List.of(
                                            "Cercare conferme continue o vivere distanze e ritardi come segnali di abbandono.",
                                            "Ridurre interessi, amicizie, obiettivi o autonomia per mantenere la relazione.",
                                            "Faticare a dire no, esprimere bisogni o riconoscere mancanze di reciprocità.",
                                            "Sentire che umore, stabilità e identità dipendono quasi interamente dalla disponibilità dell'altra persona."
                                    )
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Il ruolo dell'attaccamento",
                                    List.of(
                                            "Una revisione sistematica ha rilevato una relazione tra le misure di love addiction e l'attaccamento ansioso, che può comprendere paura dell'abbandono e intenso bisogno di rassicurazione. Si tratta di un'associazione statistica, non di una causa certa né di una diagnosi individuale.",
                                            "Storia personale, autostima, esperienze relazionali, stress e caratteristiche della relazione attuale possono intrecciarsi in modi diversi. Riconoscere un pattern di attaccamento non significa essere destinati a ripeterlo: nuove esperienze e un percorso di consapevolezza possono modificare il modo di vivere i legami."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Sicurezza",
                                    "Dipendenza relazionale, controllo e violenza non sono la stessa cosa",
                                    List.of(
                                            "Paura della perdita e difficoltà nei confini descrivono l'esperienza di chi risponde; minacce, umiliazioni, isolamento imposto, controllo economico, sessuale o digitale e violenza descrivono invece comportamenti dell'altra persona. Nessuna dinamica di dipendenza rende qualcuno responsabile della violenza che subisce.",
                                            "Questo questionario non può riconoscere o valutare una situazione abusante. Se temi per la tua sicurezza, cerca supporto senza esporti a ulteriori rischi. In Italia il 1522 offre gratuitamente, ogni giorno e a ogni ora, ascolto e orientamento alle donne vittime di violenza e stalking; in caso di pericolo immediato contatta i servizi di emergenza."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto",
                                    "Quando può essere utile chiedere un confronto",
                                    List.of(
                                            "Può essere utile parlare con uno psicologo o psicoterapeuta se la relazione occupa quasi tutto lo spazio mentale, provoca isolamento o rinunce importanti, rende difficile proteggere bisogni e confini oppure continua a causare sofferenza pur sembrando impossibile allontanarsi.",
                                            "Un percorso non serve ad assegnare colpe o a imporre una decisione sulla relazione. Può aiutare a comprendere i meccanismi coinvolti, rafforzare autonomia e rete personale, riconoscere i propri bisogni e costruire modi più flessibili e sicuri di stare in relazione."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, paura della separazione e bisogno di rassicurazione, autonomia e interessi personali, confini e reciprocità, regolazione emotiva e centralità della relazione. Non formula diagnosi, non definisce se una relazione sia sana e non rileva abusi o violenza.",
                    "La guida separa il desiderio di vicinanza dalla centralità del legame quando autonomia e confini si restringono. Legge questi temi nel contesto della relazione e della sicurezza, senza usare l'etichetta di dipendenza come diagnosi o spiegazione della persona.",
                    List.of(
                            new GuideReference(
                                    "I disturbi da addiction nelle dipendenze non legate a sostanze — Ministero della Salute",
                                    "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_3313_allegato.pdf",
                                    "Documento del Consiglio Superiore di Sanità consultato per l'inquadramento della cosiddetta love addiction tra le dipendenze comportamentali emergenti e per le dinamiche di centralità, persistenza e conseguenze negative."
                            ),
                            new GuideReference(
                                    "Conceptualizing love addiction within the attachment perspective — Cavalli e colleghi",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC12284683/",
                                    "Revisione sistematica e meta-analisi consultata per l'assenza di una definizione condivisa, l'eterogeneità del costrutto e l'associazione tra love addiction e dimensioni dell'attaccamento insicuro."
                            ),
                            new GuideReference(
                                    "Problematic Love Behaviors: systematic review and meta-analysis — Cavalli e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/42029817/",
                                    "Sintesi recente consultata per distinguere dipendenza emotiva, love addiction e amore maniacale e descrivere correlati senza trasformare associazioni in cause o diagnosi individuali."
                            ),
                            new GuideReference(
                                    "Il 1522 — Dipartimento per le Pari Opportunità",
                                    "https://www.1522.eu/cose-1522/",
                                    "Riferimento istituzionale per il servizio pubblico gratuito di ascolto e orientamento dedicato alle donne vittime di violenza e stalking, attivo ogni giorno e a ogni ora."
                            )
                    )
            ),
            new InformationGuide(
                    "assertivita",
                    "assertivita",
                    "Assertività",
                    "Assertività: comunicare bisogni, limiti e opinioni",
                    "Assertività: significato ed esempi pratici | Spazio Test",
                    "Una guida concisa all'assertività: differenze tra comunicazione passiva, aggressiva e assertiva, confini, capacità di dire no, critiche e strategie pratiche.",
                    "L'assertività è la capacità di esprimere in modo chiaro e diretto opinioni, emozioni, bisogni e limiti, rispettando contemporaneamente i diritti e la dignità delle altre persone. Non significa ottenere sempre ciò che si vuole, evitare ogni conflitto o parlare in qualsiasi circostanza.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è l'assertività",
                                    List.of(
                                            "Essere assertivi significa rendere visibile il proprio punto di vista senza presentarlo come l'unico possibile. Include saper formulare richieste, rifiutare, esprimere disaccordo, chiedere chiarimenti e riconoscere sia i propri diritti sia quelli altrui.",
                                            "È un insieme di comportamenti che può essere appreso e allenato. Una persona può esprimersi con facilità in alcuni rapporti e bloccarsi in altri, soprattutto quando teme giudizio, conflitto, rifiuto o conseguenze concrete."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Stili comunicativi",
                                    "Passività, aggressività e assertività",
                                    List.of(
                                            "Nella comunicazione passiva i propri bisogni e limiti tendono a restare in secondo piano; questo può ridurre la tensione immediata, ma nel tempo favorire frustrazione, sovraccarico o risentimento.",
                                            "Nella comunicazione aggressiva il proprio obiettivo viene perseguito ignorando, svalutando o forzando l'altra persona. L'assertività cerca invece chiarezza e fermezza senza minacce, umiliazioni o pretese di controllo."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Le diverse forme dell'assertività",
                                    List.of(
                                            "Gli strumenti di ricerca sull'assertività mostrano che non esiste una sola abilità generale. Contano sia la probabilità di mettere in atto un comportamento sia il disagio provato nel farlo: si può riuscire a dire no sentendosi comunque molto in ansia, oppure sentirsi tranquilli ma scegliere di non intervenire."
                                    ),
                                    List.of(
                                            "Espressione: comunicare opinioni, preferenze, emozioni e bisogni in modo comprensibile.",
                                            "Confini: dire no, proteggere tempo e risorse e chiedere che un comportamento cambi.",
                                            "Confronto: affrontare disaccordi, dare o ricevere critiche e riconoscere un errore senza annullarsi o attaccare.",
                                            "Iniziativa: fare richieste, chiedere aiuto, iniziare una conversazione ed esprimere o accogliere apprezzamento."
                                    )
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Non parlare è sempre mancanza di assertività?",
                                    List.of(
                                            "No. Scegliere consapevolmente di rimandare una conversazione, non condividere un'informazione o non esporsi può essere appropriato. L'assertività comprende anche valutare obiettivi, momento, interlocutore e possibili conseguenze.",
                                            "Cultura, ruoli, dipendenza economica, gerarchie e sicurezza influenzano ciò che è possibile esprimere. In un contesto minaccioso o con un forte squilibrio di potere, adattarsi o evitare il confronto può essere una strategia protettiva e non una carenza personale."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Allenamento",
                                    "Strategie per comunicare in modo più assertivo",
                                    List.of(
                                            "Può aiutare descrivere il fatto concreto, parlare in prima persona, spiegare l'effetto che produce e formulare una richiesta specifica. Un rifiuto può essere breve e rispettoso, senza lunghe giustificazioni; se l'altra persona insiste, ripetere con calma lo stesso limite evita di entrare in una discussione infinita.",
                                            "È utile iniziare da situazioni gestibili, preparare le parole, osservare tono e postura e valutare dopo che cosa ha funzionato. Se paura del conflitto, difficoltà nei confini o reazioni aggressive compromettono relazioni e benessere, un confronto con uno psicologo o psicoterapeuta può aiutare ad allenare queste abilità in modo adatto al contesto."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, espressione di opinioni, bisogni ed emozioni, capacità di dire no e proteggere i confini, gestione di critiche e disaccordi, richieste, iniziativa e riconoscimento reciproco. Non misura valore, forza o coraggio e non costituisce una valutazione clinica.",
                    "La guida distingue ciò che una persona riesce a dire dal disagio che prova nel dirlo e dalla scelta di aspettare un momento più sicuro. Propone di osservare richiesta, rifiuto e confronto nel contesto concreto, senza chiamare carenza personale ogni silenzio.",
                    List.of(
                            new GuideReference(
                                    "A 30-Item Schedule for Assessing Assertive Behavior — Rathus",
                                    "https://doi.org/10.1016/S0005-7894(73)80120-0",
                                    "Riferimento storico per la valutazione comportamentale e situazionale dell'assertività e per esempi relativi a espressione, iniziativa, richieste e confronto interpersonale."
                            ),
                            new GuideReference(
                                    "Normative studies with the Scale for Interpersonal Behaviour — Arrindell e colleghi",
                                    "https://doi.org/10.1016/S0191-8869(98)00252-9",
                                    "Riferimento per la natura multidimensionale dell'assertività e per distinguere comportamento e disagio nelle aree di espressione, limiti, iniziativa e assertività positiva."
                            ),
                            new GuideReference(
                                    "Cross-cultural validity of the Scale for Interpersonal Behavior — Nota e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/21721362/",
                                    "Validazione su un ampio campione studentesco italiano consultata per struttura e differenze culturali rispetto al campione olandese; non viene usata per norme individuali."
                            ),
                            new GuideReference(
                                    "Improving Assertiveness — Centre for Clinical Interventions",
                                    "https://www.cci.health.wa.gov.au/en/Resources/Looking-After-Yourself/Assertiveness",
                                    "Risorsa istituzionale consultata per la definizione di comunicazione chiara e rispettosa, la distinzione tra stili comunicativi e le strategie pratiche su rifiuto, critiche e allenamento graduale."
                            )
                    )
            ),
            new InformationGuide(
                    "intelligenza-emotiva",
                    "intelligenza-emotiva",
                    "Intelligenza emotiva",
                    "Intelligenza emotiva: riconoscere, comprendere e regolare le emozioni",
                    "Intelligenza emotiva: cos'è e come svilupparla | Spazio Test",
                    "Una guida concisa all'intelligenza emotiva: significato, quattro aree del modello di abilità, differenze rispetto ai tratti personali e strategie pratiche.",
                    "L'intelligenza emotiva descrive la capacità di ragionare sulle emozioni e di usare le informazioni emotive nel pensiero. Nel modello di abilità comprende percezione, uso, comprensione e regolazione delle emozioni: aree collegate, ma non equivalenti a essere sempre calmi, socievoli o empatici.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è l'intelligenza emotiva",
                                    List.of(
                                            "Le emozioni forniscono informazioni su ciò che accade dentro di noi e nelle relazioni. L'intelligenza emotiva riguarda il modo in cui queste informazioni vengono riconosciute, interpretate e integrate nel ragionamento e nelle decisioni.",
                                            "Non sostituisce l'intelligenza generale e non coincide con personalità, autostima, ottimismo, gentilezza o maturità morale. Una persona può comprendere bene un'emozione e scegliere comunque un comportamento poco utile, perché sulle azioni influiscono anche obiettivi, abitudini, contesto e motivazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Modelli e misure",
                                    "Non esiste un unico modo di definire e misurare il costrutto",
                                    List.of(
                                            "Nella ricerca convivono modelli diversi. Il modello di abilità considera l'intelligenza emotiva una forma di ragionamento su emozioni e informazioni collegate; altri approcci includono invece competenze, disposizioni e tratti personali più ampi. Risultati ottenuti con strumenti basati su modelli differenti non sono quindi direttamente intercambiabili.",
                                            "Una prova di abilità propone problemi da risolvere e valuta le risposte secondo criteri definiti. Un questionario di autovalutazione, come quello di Spazio Test, descrive invece come la persona percepisce le proprie abitudini: è utile per riflettere, ma non fornisce un quoziente emotivo né una misura oggettiva delle capacità."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le quattro aree",
                                    "Percepire, usare, comprendere e regolare le emozioni",
                                    List.of(
                                            "Il modello di abilità organizza il ragionamento emotivo in quattro aree. Non sono gradini rigidi e nella vita quotidiana vengono spesso utilizzate insieme."
                                    ),
                                    List.of(
                                            "Percezione: riconoscere segnali emotivi nelle proprie sensazioni, nei pensieri, nella voce, nelle espressioni e nel contesto, evitando di trattare una prima impressione come una certezza.",
                                            "Uso nel pensiero: considerare come gli stati emotivi orientano attenzione, priorità e prospettive e impiegare queste informazioni senza lasciare che decidano automaticamente al posto nostro.",
                                            "Comprensione: distinguere sfumature, possibili cause, combinazioni e cambiamenti delle emozioni, ampliando il vocabolario con cui vengono descritte.",
                                            "Regolazione: scegliere come rispondere alle emozioni proprie e altrui, modulandone espressione e intensità quando è utile. Regolare non significa reprimere ogni emozione spiacevole o controllare ciò che provano gli altri."
                                    )
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Riconoscere un'emozione non significa leggere la mente",
                                    List.of(
                                            "Espressioni, tono e comportamento possono avere più interpretazioni. Cultura, esperienza, caratteristiche individuali e neurodivergenze influenzano sia il modo di esprimere le emozioni sia quello di riconoscerle; con le altre persone, formulare un'ipotesi e verificarla con rispetto è più affidabile che presumere di sapere cosa provano.",
                                            "Stress, stanchezza, salute e condizioni di sicurezza possono rendere più difficile identificare o regolare ciò che si prova. Una difficoltà in un momento o in un contesto non definisce il valore della persona e non dimostra, da sola, una carenza stabile."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Allenamento",
                                    "Strategie per sviluppare consapevolezza e regolazione",
                                    List.of(
                                            "Può essere utile fermarsi e descrivere separatamente sensazioni fisiche, emozione, possibile causa, bisogno e impulso ad agire. Dare un nome più preciso a ciò che si prova, distinguere il sentimento dall'azione e osservare a posteriori l'effetto di una risposta aiuta a costruire alternative.",
                                            "Nelle relazioni, ascoltare, chiedere chiarimenti e restituire con parole proprie ciò che si è compreso permette di correggere interpretazioni affrettate. Per la regolazione si possono sperimentare pause, respirazione, movimento, riformulazione del problema, supporto sociale e pianificazione, valutando quale strategia è adatta alla situazione. Se le difficoltà emotive provocano sofferenza persistente o interferiscono con relazioni, studio o lavoro, può essere utile parlarne con uno psicologo o psicoterapeuta."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, la percezione delle proprie abitudini nelle quattro aree del modello: riconoscere le emozioni, utilizzarne le informazioni, comprenderne cause e cambiamenti e regolarne espressione e intensità. Non è una prova di abilità, non assegna un quoziente emotivo e non costituisce una valutazione clinica.",
                    "La guida usa le quattro aree del modello di abilità come mappa per riflettere su episodi quotidiani, ma separa la percezione delle proprie abitudini dalla prestazione in una prova. Invita a verificare le ipotesi sulle emozioni altrui e a considerare contesto e stanchezza prima di attribuire una capacità stabile.",
                    List.of(
                            new GuideReference(
                                    "The Ability Model of Emotional Intelligence: Principles and Updates — Mayer, Caruso e Salovey",
                                    "https://doi.org/10.1177/1754073916639667",
                                    "Fonte primaria per la definizione dell'intelligenza emotiva come abilità, le quattro aree di percezione, uso, comprensione e regolazione e la distinzione tra prove di abilità e autovalutazioni."
                            ),
                            new GuideReference(
                                    "Emotional Intelligence: New Ability or Eclectic Traits? — Mayer, Salovey e Caruso",
                                    "https://doi.org/10.1037/0003-066X.63.6.503",
                                    "Approfondimento scientifico consultato per distinguere il modello di abilità dagli approcci che riuniscono tratti e qualità personali più ampie sotto la stessa etichetta."
                            ),
                            new GuideReference(
                                    "Construct validity of the Italian MSCEIT v2.0 — Curci e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/23536991/",
                                    "Validazione italiana consultata per struttura e distinzione tra abilità emotiva, intelligenza e personalità; il MSCEIT è una prova di abilità e non valida l'autovalutazione dell'app."
                            )
                    )
            ),
            new InformationGuide(
                    "perfezionismo",
                    "perfezionismo",
                    "Perfezionismo",
                    "Perfezionismo: quando gli standard diventano una pressione",
                    "Perfezionismo: cos'è e come gestirlo | Spazio Test",
                    "Una guida concisa al perfezionismo: differenza dagli standard elevati, paura degli errori, rigidità, procrastinazione e strategie pratiche.",
                    "Il perfezionismo non coincide semplicemente con ambizione, precisione o desiderio di migliorare. Diventa fonte di difficoltà quando gli standard sono rigidi e incessanti, il valore personale dipende soprattutto dai risultati e la ricerca della prestazione ideale continua nonostante stress, blocchi o rinunce.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è il perfezionismo",
                                    List.of(
                                            "La ricerca descrive il perfezionismo come un insieme di dimensioni personali e sociali. Possono essere presenti standard molto elevati, forte preoccupazione per gli errori, dubbi sulla qualità delle proprie azioni, bisogno di ordine e la percezione che gli altri si aspettino prestazioni impeccabili.",
                                            "Non è una diagnosi e non si manifesta allo stesso modo in ogni ambito. Una persona può essere molto esigente nel lavoro o nello studio e più flessibile nelle relazioni, nell'aspetto personale o nelle attività quotidiane."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Standard elevati e perfezionismo problematico non sono la stessa cosa",
                                    List.of(
                                            "Uno standard elevato può orientare l'impegno restando adattabile allo scopo, al tempo e alle risorse disponibili. Consente di imparare dagli errori, riconoscere un risultato adeguato, cambiare metodo e separare la qualità di una prestazione dal valore della persona.",
                                            "La pressione perfezionistica tende invece a trasformare preferenze e obiettivi in regole assolute: il risultato deve essere impeccabile, l'errore sembra dimostrare incapacità e concludere, delegare o mostrarsi prima di sentirsi completamente pronti diventa difficile. È il costo complessivo, non l'ambizione in sé, a rendere importante osservare il meccanismo."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Dimensioni",
                                    "Le diverse forme della pressione perfezionistica",
                                    List.of(
                                            "I principali modelli mostrano che non esiste un solo perfezionismo. Le dimensioni possono sovrapporsi, ma distinguerle aiuta a capire quale processo pesa maggiormente in una determinata situazione."
                                    ),
                                    List.of(
                                            "Standard e valore personale: obiettivi molto esigenti diventano il principale criterio con cui valutarsi.",
                                            "Errori, dubbi e autocritica: un'imprecisione viene interpretata come fallimento e il lavoro continua a sembrare incompleto o insufficiente.",
                                            "Aspettative sociali: si percepisce che approvazione, rispetto o appartenenza dipendano dal soddisfare richieste molto elevate degli altri.",
                                            "Ordine e controllo: pianificazione, dettagli, verifiche e procedure diventano rigidi, rendendo più difficile adattarsi, delegare o terminare.",
                                            "Perfezionismo rivolto agli altri: aspettative inflessibili verso le prestazioni altrui possono alimentare frustrazione, critica e tensioni nelle relazioni."
                                    )
                            ),
                            new GuideSection(
                                    "Ciclo",
                                    "Perché controllo e procrastinazione possono mantenere il problema",
                                    List.of(
                                            "Di fronte a uno standard rigido, il timore di sbagliare può portare a preparazione eccessiva, controlli ripetuti, ricerca continua di rassicurazioni oppure evitamento e rinvio. Queste strategie riducono temporaneamente l'incertezza, ma impediscono di verificare se un risultato meno che perfetto sarebbe stato comunque adeguato.",
                                            "Quando il compito riesce, il successo può essere attribuito proprio al controllo estremo e lo standard viene alzato ancora; quando qualcosa non riesce, l'errore sembra confermare la necessità di essere più severi. Per questo perfezionismo e procrastinazione possono convivere, anche se dall'esterno appaiono opposti."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Strategie",
                                    "Come rendere gli standard più flessibili",
                                    List.of(
                                            "Può aiutare definire in anticipo lo scopo del compito, un livello sufficientemente adeguato, il tempo disponibile e il numero di controlli. Piccoli esperimenti in situazioni sicure — consegnare un lavoro adeguato senza un'ultima revisione, delegare una parte o iniziare prima che tutte le condizioni siano ideali — permettono di confrontare le conseguenze temute con quelle reali.",
                                            "È utile trasformare le regole assolute in preferenze, valutare costi e benefici dello standard, includere risultati positivi e limiti reali nel giudizio e coltivare fonti di valore personale diverse dalla prestazione. L'obiettivo non è rinunciare alla qualità, ma scegliere quando l'impegno aggiuntivo è davvero utile. Se rigidità, autocritica o rinvii causano sofferenza persistente o interferiscono con salute, relazioni, studio o lavoro, un confronto con uno psicologo o psicoterapeuta può offrire un percorso adatto alla situazione."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, standard elevati e valore legato ai risultati, paura degli errori e dubbi, aspettative e giudizio percepiti, ordine e controllo. Descrive la frequenza di alcune dinamiche riferite dalla persona, ma non misura capacità o valore e non costituisce una valutazione clinica.",
                    "La guida confronta uno standard elevato ma adattabile con la pressione a ottenere un risultato impeccabile. Invita a guardare il costo dei controlli, dei rinvii e della difficoltà a concludere, senza trattare ambizione o precisione come problemi in sé.",
                    List.of(
                            new GuideReference(
                                    "The dimensions of perfectionism — Frost e colleghi",
                                    "https://doi.org/10.1007/BF01172967",
                                    "Fonte primaria per la natura multidimensionale del perfezionismo e per le aree di standard personali, errori, dubbi, aspettative, critica, ordine e organizzazione."
                            ),
                            new GuideReference(
                                    "Perfectionism in the self and social contexts — Hewitt e Flett",
                                    "https://pubmed.ncbi.nlm.nih.gov/2027080/",
                                    "Fonte primaria per distinguere perfezionismo orientato verso di sé, rivolto agli altri e socialmente prescritto."
                            ),
                            new GuideReference(
                                    "Perfectionism Self-Help Resources — Centre for Clinical Interventions",
                                    "https://www.cci.health.wa.gov.au/resources/looking-after-yourself/perfectionism",
                                    "Risorsa istituzionale consultata per distinguere standard elevati utili e standard incessanti, comprendere il ciclo di mantenimento e proporre strategie graduali e concrete."
                            ),
                            new GuideReference(
                                    "Short Forms of the Multidimensional Perfectionism Scale in Italian samples — Lombardo e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/33835908/",
                                    "Confronto psicometrico italiano consultato per multidimensionalità e per i risultati misti sulla struttura delle forme brevi; nessuna soglia viene trasferita al test."
                            )
                    )
            ),
            new InformationGuide(
                    "ansia-sociale",
                    "ansia-sociale",
                    "Disturbo d'ansia sociale",
                    "Disturbo d'ansia sociale: paura del giudizio ed evitamento",
                    "Disturbo d'ansia sociale: sintomi e guida | Spazio Test",
                    "Una guida concisa all'ansia sociale: differenze dalla timidezza, paura del giudizio, sintomi, evitamento, ciclo di mantenimento e possibili aiuti.",
                    "L'ansia sociale riguarda una paura intensa di essere osservati, valutati, umiliati o rifiutati nelle interazioni e nelle situazioni di prestazione. Un certo disagio sociale è comune; diventa importante chiedere aiuto quando la paura persiste, causa forte sofferenza o limita relazioni, studio, lavoro e attività desiderate.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è l'ansia sociale",
                                    List.of(
                                            "La paura può comparire durante conversazioni, incontri con persone nuove, richieste, appuntamenti, colloqui, lezioni, riunioni o attività svolte sotto lo sguardo altrui. In alcune persone riguarda molti contesti; in altre emerge soprattutto quando devono parlare, esibirsi o essere valutate.",
                                            "Una diagnosi di disturbo d'ansia sociale non si basa su un singolo episodio o su un questionario online. Richiede una valutazione della durata, dell'intensità, della proporzione rispetto alla situazione, dell'evitamento e dell'impatto sulla vita, considerando anche possibili spiegazioni alternative o condizioni associate."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Manifestazioni",
                                    "Come può presentarsi prima, durante e dopo una situazione sociale",
                                    List.of(
                                            "Prima dell'evento possono comparire previsioni negative e immagini di ciò che potrebbe andare storto. Durante la situazione, l'attenzione può concentrarsi su voce, postura, parole e segnali fisici; rossore, tremore, sudorazione, nausea, battito accelerato o la sensazione di avere la mente vuota possono aumentare il timore che l'ansia sia visibile.",
                                            "Dopo, è possibile ripercorrere a lungo la conversazione selezionando pause, frasi o espressioni considerate sbagliate e sottovalutando i segnali neutri o positivi. Questo ripensamento non dimostra che l'interazione sia realmente andata male."
                                    ),
                                    List.of(
                                            "Giudizio: paura di apparire incompetenti, noiosi, strani, impacciati o visibilmente ansiosi.",
                                            "Interazione: difficoltà a iniziare o mantenere conversazioni, esprimere opinioni, fare richieste o conoscere persone.",
                                            "Prestazione: ansia nel parlare in pubblico, rispondere, sostenere un colloquio, essere osservati o diventare il centro dell'attenzione.",
                                            "Anticipazione ed evitamento: preoccupazione prolungata, rinuncia a opportunità, uscita anticipata e analisi critica successiva."
                                    )
                            ),
                            new GuideSection(
                                    "Ciclo",
                                    "Come evitamento e comportamenti protettivi mantengono la paura",
                                    List.of(
                                            "Evitare una situazione o usare accorgimenti per non farsi notare — parlare pochissimo, preparare ogni frase, controllare continuamente il proprio aspetto, restare al telefono o cercare sempre una via d'uscita — può ridurre l'ansia nell'immediato.",
                                            "Il sollievo, però, può rafforzare l'idea che senza quelle protezioni sarebbe accaduto qualcosa di grave. Inoltre l'attenzione rivolta a sé rende più difficile seguire lo scambio e raccogliere informazioni reali sulle reazioni altrui, mentre anticipazione e ripensamento mantengono disponibili soprattutto le interpretazioni negative."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Ansia sociale, timidezza e contesto non sono la stessa cosa",
                                    List.of(
                                            "La timidezza è una caratteristica comune e non implica necessariamente sofferenza o limitazioni. Anche introversione e preferenza per gruppi piccoli non sono disturbi: il punto non è quanto una persona sia socievole, ma quanta libertà conserva nel partecipare alle situazioni che per lei contano.",
                                            "Esperienze di esclusione, bullismo, discriminazione o ambienti realmente ostili possono rendere il timore del giudizio comprensibile e fondato. Trauma, depressione, altre forme d'ansia, neurodivergenze, differenze culturali o linguistiche e difficoltà comunicative possono inoltre produrre esperienze simili; una lettura professionale considera la persona e il contesto, non soltanto i sintomi."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esempio guidato",
                                    "Una domanda in riunione: distinguere previsione e risposta",
                                    List.of(
                                            "Immagina di voler fare una domanda in riunione. Prima temi di sembrare impreparato/a; durante controlli la voce e rinunci a intervenire; dopo interpreti un'espressione neutra come critica. Questa sequenza può aiutarti a distinguere previsione, comportamento e ricordo, ma non dimostra che gli altri ti abbiano giudicato né identifica un disturbo.",
                                            "Confronta l'episodio con ciò che era osservabile: il tempo disponibile per parlare, le risposte ricevute e le regole del gruppo. In un ambiente dove si viene davvero derisi o esclusi, cercare sostegno o cambiare condizioni può essere più pertinente che chiedersi soltanto come ridurre l'ansia. Un piccolo passo scelto da te, se il contesto è sicuro, può essere preparare una domanda breve; se il disagio limita la vita, valuta un confronto professionale."
                                    ),
                                    List.of(
                                            "Che cosa temevi prima e quali fatti hai potuto osservare durante lo scambio?",
                                            "Hai rinunciato, chiesto chiarimenti o usato un accorgimento per sentirti più al sicuro?",
                                            "Se vuoi annotare l'episodio, separa la previsione iniziale da ciò che è successo e da come lo hai ricordato dopo."
                                    )
                            ),
                            new GuideSection(
                                    "Possibili aiuti",
                                    "Affrontare gradualmente ciò che conta",
                                    List.of(
                                            "Può essere utile osservare situazione, previsione temuta, segnali fisici, attenzione e comportamento adottato, distinguendo i fatti dalle interpretazioni. Suddividere una difficoltà in passi gestibili, riportare l'attenzione sulla conversazione e ridurre gradualmente un comportamento protettivo permette di raccogliere nuove informazioni, senza pretendere di eliminare l'ansia prima di agire.",
                                            "La terapia cognitivo-comportamentale specifica per l'ansia sociale e l'autoaiuto guidato basato sulla CBT sono interventi raccomandati; l'esposizione graduale può farne parte. Se la paura è intensa, è preferibile pianificare questi passi con un professionista, rispettando sicurezza e condizioni personali. Quando ansia o evitamento limitano la vita, uno psicologo, psicoterapeuta o medico può effettuare una valutazione completa e discutere le opzioni, incluse quelle farmacologiche quando appropriate."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, paura del giudizio e dell'imbarazzo, tensione nelle interazioni, situazioni di prestazione o osservazione e ciclo di anticipazione, protezione, evitamento e ripensamento. Descrive esperienze riferite dalla persona, ma non stabilisce la presenza di un disturbo d'ansia sociale e non sostituisce una valutazione professionale.",
                    "La guida segue ciò che può accadere prima, durante e dopo un incontro sociale, includendo anticipazione, comportamenti protettivi e ripensamento. Distingue queste esperienze dalla timidezza e considera il contesto, così che le risposte non diventino un'etichetta isolata.",
                    List.of(
                            new GuideReference(
                                    "Social Anxiety Disorder: What You Need to Know — NIMH",
                                    "https://www.nimh.nih.gov/health/publications/social-anxiety-disorder-more-than-just-shyness",
                                    "Fonte istituzionale per definizione, situazioni temute, segnali fisici e cognitivi, evitamento, criteri considerati nella diagnosi e possibilità di trattamento."
                            ),
                            new GuideReference(
                                    "Social anxiety disorder: recognition, assessment and treatment — NICE CG159",
                                    "https://www.nice.org.uk/guidance/cg159",
                                    "Linea guida clinica consultata per valutazione di paura, evitamento e impatto, ciclo di attenzione e comportamenti protettivi e interventi raccomandati per gli adulti."
                            ),
                            new GuideReference(
                                    "Social anxiety (social phobia) — NHS",
                                    "https://www.nhs.uk/mental-health/conditions/social-anxiety/",
                                    "Risorsa del servizio sanitario britannico consultata per distinguere ansia sociale e timidezza, descrivere manifestazioni comuni e proporre primi passi graduali e opzioni di aiuto."
                            ),
                            new GuideReference(
                                    "Psychometric properties of the Italian Social Phobia Inventory — Gori e colleghi",
                                    "https://www.clinicalneuropsychiatry.org/download/assessing-social-anxiety-disorder-psychometric-properties-of-the-italian-social-phobia-inventory-i-spin/",
                                    "Studio peer-reviewed sulla versione italiana dello SPIN consultato per pertinenza linguistica e culturale; non autorizza a trasferire cut-off o proprietà al questionario dell'app."
                            )
                    )
            ),
            new InformationGuide(
                    "dinamiche-narcisistiche-coppia",
                    "dinamiche-narcisistiche-partner",
                    "Dinamiche narcisistiche nella coppia",
                    "Dinamiche narcisistiche nella coppia: osservare comportamenti e impatto",
                    "Dinamiche narcisistiche nella coppia: segnali | Spazio Test",
                    "Una guida alle dinamiche narcisistiche percepite nella coppia: reciprocità, bisogno di ammirazione, conflitti, confini, controllo e sicurezza.",
                    "L'espressione “partner narcisista” viene spesso usata per spiegare relazioni sbilanciate o dolorose, ma non consente di sapere se una persona abbia un disturbo narcisistico di personalità. È più affidabile osservare comportamenti ricorrenti, possibilità di confronto, rispetto dei confini e conseguenze della relazione sul benessere e sulla libertà di entrambi.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cosa si intende per dinamiche narcisistiche nella coppia",
                                    List.of(
                                            "Il termine può descrivere scambi in cui bisogno di centralità, ammirazione o trattamento speciale, scarsa considerazione dell'esperienza altrui e forte sensibilità alla critica condizionano ripetutamente la relazione. Possono emergere competizione, svalutazione, difficoltà a riconoscere responsabilità e poco spazio per bisogni diversi dai propri.",
                                            "Un singolo litigio, una reazione difensiva o un comportamento egoista non definiscono una persona. Contano frequenza, rigidità, presenza in contesti diversi, possibilità di riparare e cambiare e impatto concreto sulla relazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Diagnosi",
                                    "Si può capire se il partner è narcisista?",
                                    List.of(
                                            "No, non attraverso un questionario compilato dall'altra persona. Il disturbo narcisistico di personalità è un quadro clinico pervasivo caratterizzato da grandiosità, bisogno di ammirazione e difficoltà empatiche; la diagnosi considera criteri specifici, storia personale, funzionamento in più contesti e possibili spiegazioni alternative.",
                                            "Tratti come ricerca di conferme, egocentrismo o sensibilità alle critiche possono comparire anche senza un disturbo di personalità. Una meta-analisi ha rilevato un'associazione debole, a livello di gruppo, tra narcisismo e violenza di coppia: non consente di spiegare un singolo comportamento né di dedurre una diagnosi. Una valutazione attendibile richiede il coinvolgimento diretto della persona interessata e un professionista qualificato: la percezione del partner può descrivere la relazione, non stabilire una diagnosi."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Quali aspetti della relazione può essere utile osservare",
                                    List.of(
                                            "Concentrarsi su episodi verificabili e modelli ricorrenti riduce il rischio di trasformare un'etichetta in una spiegazione universale. Quattro aree aiutano a descrivere che cosa accade nella coppia."
                                    ),
                                    List.of(
                                            "Reciprocità: emozioni, bisogni e successi di entrambi ricevono ascolto e spazio, anche quando sono scomodi o differenti.",
                                            "Centralità e aspettative: attenzione, decisioni ed eccezioni ruotano stabilmente intorno a una sola persona oppure possono essere negoziate.",
                                            "Confronto e responsabilità: critiche e disaccordi portano a dialogo, scuse e cambiamenti concreti oppure a rabbia, disprezzo, ritiro, svalutazione e attribuzione costante della colpa.",
                                            "Confini e autonomia: limiti su privacy, corpo, denaro, tempo, amicizie e scelte vengono rispettati oppure pressioni e reazioni inducono a restringere la propria libertà."
                                    )
                            ),
                            new GuideSection(
                                    "Sicurezza",
                                    "Narcisismo, conflitto e abuso non sono sinonimi",
                                    List.of(
                                            "Una comunicazione difficile o una dinamica sbilanciata non dimostrano automaticamente abuso; allo stesso tempo, umiliazioni, minacce, coercizione sessuale, isolamento imposto, controllo economico o digitale e violenza non diventano meno importanti se il partner non ha alcuna diagnosi. Sono i comportamenti e il loro effetto sulla sicurezza e sulla libertà a richiedere attenzione.",
                                            "In una relazione abusante la responsabilità appartiene a chi mette in atto la violenza o il controllo. Se esprimere un limite o annunciare una separazione potrebbe aumentare il pericolo, è prudente non affrontare la situazione da soli e cercare prima un sostegno individuale e specializzato."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Orientamento",
                                    "Come riflettere sulla relazione e cercare supporto",
                                    List.of(
                                            "Può essere utile annotare episodi concreti, contesto, frequenza, reazione a un limite e ciò che accade dopo il conflitto: esistono ascolto, riparazione e cambiamenti osservabili oppure il modello si ripete? Considera anche come la relazione incide su autostima, lucidità, relazioni sociali, autonomia economica, possibilità di dire no e senso di sicurezza.",
                                            "Un confronto individuale con uno psicologo o psicoterapeuta può aiutare a ordinare le esperienze senza dover prima definire il partner. In presenza di controllo, minacce o violenza, è indicato rivolgersi a servizi specializzati e valutare la sicurezza prima di un confronto di coppia. In caso di pericolo immediato chiama il 112; in Italia il 1522 offre gratuitamente e in forma anonima, ogni giorno e a ogni ora, ascolto e orientamento alle donne vittime di violenza e stalking, anche tramite chat."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, la percezione di reciprocità ed empatia, centralità e bisogno di ammirazione, gestione di critiche e responsabilità, confini, controllo e impatto emotivo nella relazione. Non valuta direttamente il partner, non diagnostica un disturbo narcisistico di personalità e non può stabilire se una relazione sia abusante o sicura.",
                    "La guida sposta l'attenzione dall'etichetta del partner a episodi osservabili di reciprocità, confronto, confini e impatto. Distingue il conflitto dai comportamenti di controllo e mantiene la sicurezza rilevante indipendentemente da qualsiasi ipotesi diagnostica.",
                    List.of(
                            new GuideReference(
                                    "Narcissistic Personality Disorder — Merck Manual Professional Edition",
                                    "https://www.merckmanuals.com/professional/psychiatric-disorders/personality-disorders/narcissistic-personality-disorder-npd",
                                    "Riferimento clinico per il carattere pervasivo del disturbo, grandiosità, bisogno di ammirazione, empatia, sensibilità alla critica e necessità di una diagnosi professionale basata su criteri."
                            ),
                            new GuideReference(
                                    "Narcissism and Intimate Partner Violence: systematic review and meta-analysis — Oliver e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/37702183/",
                                    "Meta-analisi consultata per descrivere un'associazione debole a livello di gruppo e per evitare di usare il narcisismo come diagnosi del partner o spiegazione del singolo comportamento abusante."
                            ),
                            new GuideReference(
                                    "La violenza contro le donne dentro e fuori la famiglia — ISTAT 2025",
                                    "https://www.istat.it/wp-content/uploads/2025/11/La-violenza-contro-le-donne-dentro-e-fuori-la-famiglia_Anno-2025.pdf",
                                    "Fonte statistica italiana per descrivere isolamento, controllo, svalorizzazione, minacce e violenza economica come comportamenti osservabili nel contesto della coppia."
                            ),
                            new GuideReference(
                                    "Violence against women — World Health Organization",
                                    "https://www.who.int/news-room/fact-sheets/detail/violence-against-women",
                                    "Fonte istituzionale per distinguere i tratti di personalità dalla violenza del partner, che può includere aggressione, coercizione sessuale, abuso psicologico e comportamenti di controllo."
                            ),
                            new GuideReference(
                                    "Il 1522 — Dipartimento per le Pari Opportunità",
                                    "https://www.1522.eu/cose-1522/",
                                    "Riferimento istituzionale per il servizio pubblico gratuito e anonimo di ascolto e orientamento dedicato alle donne vittime di violenza e stalking, attivo ogni giorno e a ogni ora."
                            )
                    )
            ),
            new InformationGuide(
                    "ansia-generalizzata",
                    "ansia-generalizzata",
                    "Disturbo d'ansia generalizzata",
                    "Disturbo d'ansia generalizzata: preoccupazione e tensione persistenti",
                    "Disturbo d'ansia generalizzata: sintomi | Spazio Test",
                    "Una guida concisa all'ansia generalizzata: differenze dalla normale preoccupazione, sintomi fisici e cognitivi, sonno e possibili forme di aiuto.",
                    "Preoccuparsi è una risposta comune davanti a problemi e incertezze. Nell'ansia generalizzata, però, la preoccupazione tende a riguardare molti ambiti, a presentarsi con frequenza, a essere difficile da controllare e ad accompagnarsi a tensione, affaticamento o difficoltà quotidiane.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è l'ansia generalizzata",
                                    List.of(
                                            "L'ansia generalizzata è caratterizzata da preoccupazione e ansia eccessive su diversi aspetti della vita, come salute, lavoro, relazioni, denaro o responsabilità. I pensieri possono passare rapidamente da un tema all'altro e risultare difficili da interrompere anche quando non esiste un pericolo immediato.",
                                            "Una diagnosi non dipende da un singolo sintomo o da un questionario online. Un professionista considera nel complesso durata e frequenza — in genere ansia presente per gran parte del tempo per almeno sei mesi — difficoltà di controllo, sintomi associati, impatto sul funzionamento e possibili spiegazioni alternative, comprese condizioni fisiche o altre difficoltà psicologiche."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Preoccupazione utile e preoccupazione difficile da controllare",
                                    List.of(
                                            "Una preoccupazione può essere utile quando segnala un problema concreto, porta a individuare un'azione possibile e si riduce dopo averla pianificata. Diventa più problematica quando è sproporzionata, continua a generare scenari ipotetici e ricerca di certezza senza arrivare a una conclusione praticabile.",
                                            "Nell'ansia generalizzata la mente può tentare di prevenire ogni esito negativo attraverso anticipazione, controllo o preparazione continua. Non è mancanza di volontà: il sollievo cercato tende a essere breve e l'incertezza riapre presto una nuova catena di domande e timori."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Manifestazioni",
                                    "Pensieri, corpo e risorse quotidiane",
                                    List.of(
                                            "L'ansia generalizzata non riguarda soltanto i pensieri. Può coinvolgere attivazione fisica, qualità del sonno, energia e capacità di concentrarsi, con combinazioni e intensità diverse da persona a persona."
                                    ),
                                    List.of(
                                            "Preoccupazione: timori su più ambiti, sequenze di scenari negativi, bisogno di rassicurazioni o difficoltà a tollerare di non sapere.",
                                            "Attivazione: irrequietezza, sensazione di essere sul chi va là, tensione muscolare, mal di testa o disturbi gastrointestinali.",
                                            "Risorse: affaticamento, irritabilità, indecisione e difficoltà a mantenere l'attenzione quando molta energia è assorbita dai timori.",
                                            "Impatto: difficoltà ad addormentarsi o restare addormentati, rinvii, evitamenti e minore presenza nel lavoro, nello studio o nelle relazioni."
                                    )
                            ),
                            new GuideSection(
                                    "Ciclo",
                                    "Come può mantenersi il ciclo della preoccupazione",
                                    List.of(
                                            "Un dubbio può attivare scenari del tipo «e se...?», seguiti da analisi ripetute, controlli, rassicurazioni o evitamento. Queste risposte possono ridurre temporaneamente la tensione, ma anche rendere più credibile l'idea che l'incertezza sia pericolosa e debba essere eliminata prima di agire.",
                                            "Distinguere un problema attuale da uno ipotetico aiuta a orientarsi: per il primo si può definire un passo concreto, realistico e circoscritto; per il secondo può essere più utile riconoscere che non esiste un'azione risolutiva nel presente e riportare gradualmente l'attenzione a ciò che si sta facendo."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Orientamento",
                                    "Strategie quotidiane e quando chiedere aiuto",
                                    List.of(
                                            "Può essere utile annotare situazione, pensiero, intensità e risposta adottata, separare ciò che è modificabile da ciò che non lo è e trasformare i problemi concreti in passi limitati. Sonno regolare, movimento, tecniche di rilassamento o mindfulness e riduzione dell'eccesso di caffeina possono sostenere la gestione dell'ansia, ma non sostituiscono un trattamento quando la difficoltà è significativa.",
                                            "Se preoccupazione, tensione o sonno limitano stabilmente la vita quotidiana, è indicato parlarne con il medico o con un professionista della salute mentale. La terapia cognitivo-comportamentale è tra gli interventi più studiati; eventuali farmaci richiedono una valutazione medica individuale. Sintomi fisici nuovi, intensi o insoliti non vanno attribuiti automaticamente all'ansia e meritano un confronto sanitario."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, ampiezza e controllabilità della preoccupazione, tensione e attivazione, concentrazione, affaticamento, irritabilità, sonno e interferenza nella vita quotidiana negli ultimi sei mesi. Non formula una diagnosi e non permette di distinguere da solo ansia generalizzata, stress, altre difficoltà psicologiche o condizioni fisiche.",
                    "La guida distingue la preoccupazione utile da quella difficile da controllare e collega pensieri, tensione e risorse quotidiane in un possibile ciclo. Le aree del questionario servono a osservare come queste esperienze si distribuiscono, senza trasformare la loro frequenza in una diagnosi.",
                    List.of(
                            new GuideReference(
                                    "Generalized Anxiety Disorder: What You Need to Know — NIMH",
                                    "https://www.nimh.nih.gov/health/publications/generalized-anxiety-disorder-gad",
                                    "Fonte istituzionale per definizione, differenza dalla normale preoccupazione, sintomi cognitivi e fisici, durata e impatto considerati nella diagnosi e possibilità di trattamento e supporto."
                            ),
                            new GuideReference(
                                    "Generalised anxiety disorder and panic disorder in adults: management — NICE CG113",
                                    "https://www.nice.org.uk/guidance/cg113",
                                    "Linea guida clinica consultata per valutazione di gravità, sofferenza e compromissione funzionale e per gli interventi psicologici e sanitari raccomandati negli adulti."
                            ),
                            new GuideReference(
                                    "Generalised anxiety disorder (GAD) — NHS",
                                    "https://www.nhs.uk/mental-health/conditions/generalised-anxiety-disorder-gad/",
                                    "Risorsa del servizio sanitario britannico consultata per manifestazioni comuni, criteri considerati nella valutazione, opzioni di aiuto e accorgimenti quotidiani prudenti."
                            ),
                            new GuideReference(
                                    "Psychometric properties of the GAD-7 in an Italian population — Bolgeo e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/37149049/",
                                    "Studio italiano su struttura e invarianza del GAD-7; il campione cardiologico e prevalentemente maschile limita la generalizzazione e non fornisce soglie per il questionario dell'app."
                            )
                    )
            ),
            new InformationGuide(
                    "umore-depresso",
                    "umore-depresso",
                    "Depressione: umore e sintomi depressivi",
                    "Depressione: sintomi, valutazione e supporto",
                    "Depressione: sintomi e segnali da conoscere | Spazio Test",
                    "Una guida a umore depresso e sintomi della depressione: perdita di interesse, energia, sonno, pensieri, funzionamento, trattamenti e richiesta di aiuto.",
                    "Sentirsi tristi o scarichi in alcuni periodi fa parte dell'esperienza umana. Un quadro depressivo coinvolge invece un cambiamento più persistente dell'umore o della capacità di provare interesse e piacere, insieme ad altri sintomi che possono incidere sulla vita quotidiana.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Tristezza, umore depresso e depressione non sono la stessa cosa",
                                    List.of(
                                            "Tristezza e calo dell'umore possono comparire durante stress, perdite o cambiamenti e spesso si modificano con il tempo e il contesto. In un episodio depressivo, umore depresso oppure perdita di interesse o piacere sono presenti per gran parte del giorno, quasi ogni giorno, per almeno due settimane, insieme ad altri sintomi e a sofferenza o difficoltà nel funzionamento.",
                                            "Un singolo segnale o un questionario online non permettono di formulare una diagnosi. La valutazione considera frequenza, durata, intensità e impatto, storia personale, lutti e condizioni di vita, oltre a possibili cause mediche, effetti di farmaci o sostanze e altre condizioni psicologiche."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Manifestazioni",
                                    "Come possono presentarsi i sintomi depressivi",
                                    List.of(
                                            "La depressione non si manifesta nello stesso modo in tutte le persone e non coincide necessariamente con una tristezza evidente. Irritabilità, distacco, rallentamento o sintomi fisici possono essere più riconoscibili del tono dell'umore."
                                    ),
                                    List.of(
                                            "Umore e piacere: tristezza, vuoto, irritabilità, distacco oppure minore interesse e difficoltà a provare piacere.",
                                            "Energia e attivazione: stanchezza, rallentamento, minore motivazione e grande sforzo anche per attività semplici o di cura personale.",
                                            "Pensieri: colpa eccessiva, autosvalutazione, senso di inutilità o di essere un peso e visione del futuro senza possibilità di cambiamento.",
                                            "Funzionamento: cambiamenti nel sonno o nell'appetito, difficoltà di concentrazione e decisione, ritiro e interferenza con lavoro, studio, relazioni o responsabilità."
                                    )
                            ),
                            new GuideSection(
                                    "Valutazione",
                                    "Perché è importante osservare il quadro completo",
                                    List.of(
                                            "Sintomi simili possono accompagnare un lutto, stress prolungato, dolore cronico, disturbi del sonno o condizioni mediche; possono inoltre essere influenzati da farmaci, alcol o altre sostanze. Questo non rende la sofferenza meno reale, ma mostra perché è utile evitare autodiagnosi e considerare spiegazioni e bisogni diversi.",
                                            "È importante riferire al professionista anche eventuali periodi passati di umore insolitamente elevato o molto irritabile, forte aumento di energia o attività, ridotto bisogno di dormire, pensieri accelerati o comportamenti impulsivi. Queste esperienze possono orientare verso un quadro differente e incidere sulle scelte di trattamento."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Primi passi",
                                    "Ridurre il ritiro senza trasformare tutto in una prova",
                                    List.of(
                                            "Quando energia e piacere diminuiscono, è naturale ridurre attività e contatti. Nel tempo, però, il ritiro può lasciare ancora meno occasioni di movimento, relazione, efficacia o significato e contribuire al mantenimento del calo dell'umore. Non è pigrizia né mancanza di volontà.",
                                            "Può aiutare scegliere un'azione molto piccola e realistica, come alzarsi a un orario sostenibile, fare una breve passeggiata, consumare un pasto regolare o contattare una persona fidata. Annotare sintomi, durata, sonno, appetito e impatto può facilitare il confronto con un professionista. Questi accorgimenti possono sostenere, ma non sostituiscono una cura quando i sintomi persistono o limitano la vita."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aiuto e sicurezza",
                                    "Trattamenti disponibili e segnali da non affrontare da soli",
                                    List.of(
                                            "La depressione è trattabile. Gli interventi possono comprendere psicoterapia, strategie guidate e, quando indicato, farmaci prescritti e monitorati da un medico; la scelta dipende da gravità, storia, preferenze e condizioni della persona. È opportuno chiedere aiuto se i sintomi durano, peggiorano o interferiscono con attività, relazioni o cura di sé.",
                                            "Pensieri di morte, di non voler vivere o di farsi del male richiedono attenzione indipendentemente dal risultato di qualsiasi test. Se temi un pericolo immediato o non ti senti al sicuro, chiama subito il 112 o vai al Pronto Soccorso e, se possibile, resta con una persona di fiducia. Se non c'è un pericolo immediato ma questi pensieri sono presenti, parlane al più presto con un medico o un professionista della salute mentale e con qualcuno di cui ti fidi."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, umore e capacità di provare piacere, energia e attivazione, pensieri su di sé e sul futuro, sonno, appetito, concentrazione e funzionamento nelle ultime due settimane. Non formula una diagnosi e non valuta pensieri suicidari o rischio di autolesionismo: un risultato basso non esclude la necessità di chiedere aiuto.",
                    "La guida distingue tristezza, umore depresso e depressione e invita a osservare insieme piacere, energia, pensieri e funzionamento. Propone di leggere il ritiro nel suo contesto e mantiene separati i segnali che richiedono aiuto immediato dal risultato del questionario.",
                    List.of(
                            new GuideReference(
                                    "Depressive disorder (depression) — World Health Organization",
                                    "https://www.who.int/news-room/fact-sheets/detail/depression",
                                    "Fonte istituzionale per differenza dalle comuni variazioni dell'umore, sintomi, durata, impatto sul funzionamento, trattabilità, strategie di cura di sé e indicazioni di sicurezza."
                            ),
                            new GuideReference(
                                    "Depression — National Institute of Mental Health",
                                    "https://www.nimh.nih.gov/health/publications/depression",
                                    "Fonte istituzionale per varietà delle manifestazioni, perdita di interesse, energia, colpa, sonno, appetito, possibili cause alternative, valutazione e trattamenti."
                            ),
                            new GuideReference(
                                    "Depression in adults — NHS",
                                    "https://www.nhs.uk/mental-health/conditions/depression-in-adults/overview/",
                                    "Risorsa del servizio sanitario britannico consultata per distinguere il calo temporaneo dell'umore dalla depressione e descrivere richiesta di aiuto, supporto e opzioni di trattamento."
                            ),
                            new GuideReference(
                                    "Il numero 118 e il Numero di emergenza unico europeo (112) — Ministero della Salute",
                                    "https://www.salute.gov.it/new/it/tema/112-118-e-pronto-soccorso/il-numero-118-e-il-numero-di-emergenza-unico-europeo-112/",
                                    "Riferimento istituzionale italiano per il ricorso immediato ai servizi di emergenza e al Pronto Soccorso quando la persona è in pericolo o non si sente al sicuro."
                            ),
                            new GuideReference(
                                    "Consensus sulle terapie psicologiche per ansia e depressione — ISS",
                                    "https://www.iss.it/documents/20126/0/Consensus_1_2022_IT.pdf",
                                    "Documento istituzionale consultato per il contesto italiano dell'accesso e degli interventi psicologici; non sostiene lo scoring o la validità del questionario."
                            ),
                            new GuideReference(
                                    "Psychometric properties of the PHQ-9 in an Italian population — Bolgeo e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/39932691/",
                                    "Studio italiano su struttura e invarianza del PHQ-9 in persone con cardiopatia; il campione clinico specifico impedisce di trasferire norme e cut-off alla popolazione generale o a Spazio Test."
                            )
                    )
            ),
            new InformationGuide(
                    "people-pleasing",
                    "people-pleasing",
                    "People pleasing e bisogno di approvazione",
                    "People pleasing: bisogno di approvazione, confini e reciprocità",
                    "People pleasing: segnali e confini | Spazio Test",
                    "Una guida al people pleasing: differenze dalla gentilezza, bisogno di approvazione, difficoltà a dire no, autosilenziamento e confini più sostenibili.",
                    "“People pleasing” descrive l'abitudine a dare priorità alla soddisfazione altrui per evitare disapprovazione, rifiuto o conflitto, anche quando questo richiede di nascondere bisogni e opinioni o superare i propri limiti. Non è una diagnosi né un'identità fissa.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è il people pleasing",
                                    List.of(
                                            "People pleaser è un'espressione comune, non una categoria clinica. Può indicare un insieme di comportamenti come cercare conferme, dire sì controvoglia, adattare molto il proprio modo di mostrarsi, assumersi rapidamente la colpa o sentirsi responsabili delle emozioni degli altri.",
                                            "Nella ricerca, un concetto vicino è la “comunione non mitigata”: una focalizzazione sugli altri a esclusione di sé, distinta dalla positiva disponibilità alla cura perché comprende sovracoinvolgimento, dipendenza dalla valutazione esterna e trascuratezza dei propri bisogni."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Gentilezza, cura e compiacenza non sono la stessa cosa",
                                    List.of(
                                            "Aiutare, collaborare e fare sacrifici può essere libero, coerente con i propri valori e importante per una relazione. La cura tende a essere sostenibile quando lascia spazio a scelta, reciprocità, riposo, possibilità di chiedere aiuto e libertà di esprimere un limite senza temere di perdere automaticamente il legame.",
                                            "La stessa azione può avere significati diversi: dire sì perché lo si desidera non equivale a farlo perché il senso di valore dipende dall'approvazione o perché un rifiuto sembra intollerabile. È quindi utile osservare motivazione, libertà percepita, costo personale e risposta dell'altra persona ai propri bisogni."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Quali dinamiche può essere utile osservare",
                                    List.of(
                                            "Il people pleasing può comparire in alcune relazioni e non in altre. Descrivere il meccanismo concreto è più utile che applicarsi un'etichetta generale."
                                    ),
                                    List.of(
                                            "Approvazione: il disappunto altrui viene vissuto come possibile rifiuto e la valutazione di sé dipende molto dalle conferme ricevute.",
                                            "Confini: dire no, mantenere una decisione o proteggere tempo, riposo e priorità suscita colpa, ansia o lunghe giustificazioni.",
                                            "Autosilenziamento: opinioni, rabbia, delusione o richieste vengono nascoste per preservare armonia e immagine positiva.",
                                            "Sovraresponsabilità: ci si sente incaricati di anticipare bisogni e risolvere emozioni o problemi altrui, fino a trascurarsi e provare esaurimento o risentimento."
                                    )
                            ),
                            new GuideSection(
                                    "Ciclo",
                                    "Come può mantenersi la ricerca di approvazione",
                                    List.of(
                                            "Una richiesta o un segnale di disappunto può attivare il timore di deludere. Dire subito sì, scusarsi, tacere o intervenire per sistemare la situazione riduce la tensione nel breve periodo e talvolta porta approvazione; questo sollievo può rinforzare l'idea che il legame dipenda dal continuare ad adattarsi.",
                                            "Nel tempo possono aumentare sovraccarico, distanza dai propri bisogni e risentimento. Se poi la fatica viene interpretata come egoismo o insufficienza, la persona può cercare ancora più conferme e disponibilità, invece di riconoscere che il modello è diventato poco sostenibile."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Pratica",
                                    "Costruire più scelta e confini sostenibili",
                                    List.of(
                                            "Un primo passo è creare una pausa prima di rispondere: «Controllo e ti faccio sapere» permette di valutare desiderio, energie, priorità e conseguenze reali. Si può iniziare da situazioni a basso rischio, con risposte brevi e rispettose come «Non riesco questa volta» oppure «Posso aiutarti in questo modo, non in quello».",
                                            "Esprimere un'opinione, fare una richiesta o tollerare un piccolo disappunto offre informazioni sulla relazione. Un confine non garantisce che l'altro sia contento e non serve a controllarne la reazione: chiarisce ciò che si è disponibili a fare e ciò che si farà per proteggere il proprio limite. Procedere gradualmente è più utile che trasformare ogni interazione in una prova di assertività."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Potere, sicurezza e richiesta di supporto",
                                    List.of(
                                            "Cultura, ruoli familiari e di cura, gerarchie lavorative, dipendenza economica, disabilità e altre differenze di potere influenzano quanto sia realmente possibile rifiutare o negoziare. Adattarsi in una situazione minacciosa può essere una strategia di protezione, non una carenza personale da correggere con maggiore fermezza.",
                                            "Non è disponibile una validazione italiana consolidata del people pleasing come costrutto unitario: le fonti descrivono costrutti vicini, come comunione non mitigata e autosilenziamento, sensibili a genere e cultura. Se porre un limite può provocare minacce, controllo o violenza, è prudente cercare prima un sostegno individuale e specializzato. In Italia, in caso di pericolo immediato chiama il 112; il 1522 offre gratuitamente e in forma anonima ascolto e orientamento alle donne vittime di violenza e stalking. Se invece il modello causa ansia, esaurimento, risentimento o relazioni poco reciproche, uno psicologo o psicoterapeuta può aiutare a comprenderne funzioni e contesto e ad ampliare gradualmente le possibilità di scelta."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, bisogno di approvazione e paura del rifiuto, difficoltà a dire no e mantenere confini, autosilenziamento nel conflitto e sovraresponsabilità verso gli altri. Non formula una diagnosi, non misura quanto una persona sia gentile e non può stabilire da solo se un comportamento sia libero, imposto dal ruolo o necessario per la sicurezza.",
                    "La guida distingue la cura scelta liberamente dall'adattamento che lascia poco spazio ai propri bisogni. Per leggere un sì o un silenzio suggerisce di considerare desiderio, costo personale, potere e sicurezza nella relazione, senza attribuire alla persona un'identità fissa di people pleaser.",
                    List.of(
                            new GuideReference(
                                    "Distinctions of unmitigated communion from communion: self-neglect and overinvolvement with others — Fritz e Helgeson",
                                    "https://pubmed.ncbi.nlm.nih.gov/9686454/",
                                    "Studio di riferimento per distinguere la cura positiva degli altri dalla focalizzazione sugli altri a esclusione di sé e per i legami con valutazione esterna, sovracoinvolgimento, trascuratezza di sé e disagio."
                            ),
                            new GuideReference(
                                    "A theory of unmitigated communion — Helgeson e Fritz",
                                    "https://pubmed.ncbi.nlm.nih.gov/15647153/",
                                    "Riferimento teorico per caratteristiche cognitive e comportamentali della comunione non mitigata e possibili implicazioni per il benessere psicologico e fisico."
                            ),
                            new GuideReference(
                                    "Self-silencing and women's health: a review — Maji e Dixit",
                                    "https://pubmed.ncbi.nlm.nih.gov/30518269/",
                                    "Revisione consultata per autosilenziamento, relazioni, genere e cultura; non viene presentata come validazione italiana del people pleasing né come prova causale."
                            ),
                            new GuideReference(
                                    "Improving Assertiveness — Centre for Clinical Interventions",
                                    "https://www.cci.health.wa.gov.au/Resources/Looking-After-Yourself/Assertiveness",
                                    "Risorsa clinico-educativa consultata per comunicazione chiara e rispettosa, difficoltà a dire no, pensieri che ostacolano i limiti e pratica assertiva adattata al contesto."
                            ),
                            new GuideReference(
                                    "Il 1522 — Dipartimento per le Pari Opportunità",
                                    "https://www.1522.eu/cose-1522/",
                                    "Riferimento istituzionale per il servizio pubblico gratuito e anonimo di ascolto e orientamento dedicato alle donne vittime di violenza e stalking."
                            )
                    )
            ),
            new InformationGuide(
                    "sindrome-impostore",
                    "sindrome-impostore",
                    "Sindrome dell'impostore",
                    "Sindrome dell'impostore: comprendere il fenomeno e i suoi effetti",
                    "Sindrome dell'impostore: cos'è e segnali | Spazio Test",
                    "Una guida alla sindrome dell'impostore: difficoltà a riconoscere i successi, paura di essere smascherati, perfezionismo, contesto e strategie utili.",
                    "La cosiddetta sindrome dell'impostore descrive il vissuto di non meritare risultati, ruoli o riconoscimenti e il timore che gli altri scoprano una presunta incompetenza, anche quando esistono prove concrete di capacità. Nella ricerca si parla più spesso di fenomeno dell'impostore, perché non è una diagnosi.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è il fenomeno dell'impostore",
                                    List.of(
                                            "Il fenomeno dell'impostore comprende difficoltà a interiorizzare i successi, attribuzione dei risultati a fortuna, circostanze, aiuto o sforzo eccezionale e paura di non riuscire a ripetere la prestazione. Complimenti e risultati positivi possono dare sollievo senza modificare stabilmente la percezione della propria competenza.",
                                            "Non è un disturbo riconosciuto né una categoria diagnostica. Gli strumenti disponibili misurano esperienze soggettive con definizioni e proprietà differenti; un punteggio non stabilisce quanto una persona sia competente, preparata o adatta a un ruolo."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Dubbio realistico e vissuto dell'impostore non coincidono",
                                    List.of(
                                            "Dubbi, bisogno di imparare e richiesta di feedback sono appropriati quando un compito è nuovo, le aspettative sono poco chiare o mancano conoscenze necessarie. Riconoscere una lacuna concreta permette di cercare informazioni, formazione o supervisione e non implica svalutare l'intera competenza personale.",
                                            "Nel vissuto dell'impostore, invece, una normale incertezza viene facilmente interpretata come prova di non meritare il ruolo, mentre successi, qualifiche e riscontri vengono esclusi o spiegati soltanto con cause esterne. Sentirsi competenti e possedere competenze non sono la stessa cosa: entrambi vanno valutati con evidenze specifiche e contestuali."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Come può manifestarsi il fenomeno dell'impostore",
                                    List.of(
                                            "Le esperienze possono concentrarsi in un solo contesto o comparire soprattutto durante passaggi di ruolo, maggiore visibilità e confronto con persone percepite come molto competenti."
                                    ),
                                    List.of(
                                            "Attribuzione: successi e feedback positivi vengono ridimensionati, mentre fortuna, circostanze e aiuto altrui spiegano quasi interamente il risultato.",
                                            "Esposizione: emerge il timore di essere smascherati, con difficoltà a fare domande, ammettere di non sapere o sentirsi legittimati nel ruolo.",
                                            "Prestazione: perfezionismo, sovrapreparazione, controlli ripetuti o procrastinazione servono a ridurre il rischio di una valutazione negativa.",
                                            "Impatto: confronto sfavorevole, minimizzazione dei risultati e bisogno di sentirsi completamente pronti possono limitare partecipazione, riposo e accesso a opportunità."
                                    )
                            ),
                            new GuideSection(
                                    "Ciclo",
                                    "Perché un successo può non correggere il dubbio",
                                    List.of(
                                            "Davanti a una prova, la paura di fallire può portare a prepararsi molto oltre il necessario oppure a rimandare finché l'urgenza impone di agire. Se il risultato è positivo, viene spiegato con lo sforzo eccessivo, la fortuna o aspettative basse; se è imperfetto, diventa conferma dell'inadeguatezza temuta.",
                                            "In entrambi i casi la valutazione di sé cambia poco. Il successo può persino aumentare la pressione a mantenere aspettative percepite come immeritate, riavviando sovraccarico, evitamento e paura di esporsi alla prova successiva."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Non tutto nasce dentro la persona",
                                    List.of(
                                            "Feedback vaghi o incoerenti, ruoli senza criteri chiari, culture molto competitive, scarsa rappresentazione e transizioni con poco supporto possono rendere più difficile capire se si sta procedendo adeguatamente. Stereotipi, esclusione, microaggressioni e discriminazione possono inoltre comunicare che una persona non appartiene davvero al contesto.",
                                            "Attribuire automaticamente queste esperienze a una fragilità individuale rischia di ignorare problemi reali dell'ambiente. Una lettura equilibrata considera insieme il modo in cui la persona interpreta le prove e la qualità concreta di accesso, feedback, riconoscimento, sicurezza e appartenenza offerta dal contesto. Uno studio europeo recente ha inoltre rilevato deviazioni nel campione italiano di una misura dell'impostore: è un motivo in più per non importare norme o interpretazioni da altri Paesi."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Primi passi",
                                    "Trasformare il dubbio in informazioni più verificabili",
                                    List.of(
                                            "Può essere utile separare fatti e interpretazioni: annotare risultato, proprio contributo, aiuti ricevuti, competenze utilizzate e aspetti ancora da apprendere costruisce un'attribuzione più completa, senza negare né il contesto né il merito personale. Prima di un compito, definire che cosa significhi “abbastanza buono” può limitare controlli e preparazione senza fine.",
                                            "Chiedere feedback specifici — che cosa ha funzionato, che cosa migliorare e quale standard è atteso — è più informativo di una rassicurazione generale. Condividere il vissuto con una persona fidata, un pari o un supervisore disponibile può ridurre l'isolamento e rendere visibili dubbi comuni. Se paura, perfezionismo o autosvalutazione causano ansia, umore depresso, esaurimento o rinunce importanti, uno psicologo o psicoterapeuta può aiutare a lavorare sui problemi associati; le prove su interventi specifici per il solo fenomeno dell'impostore sono ancora limitate."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, attribuzione dei successi, paura di essere smascherati, pressione perfezionistica e impatto di confronto e feedback sulle opportunità. Non formula una diagnosi e non misura competenza, preparazione o adeguatezza reale: il risultato va letto insieme a evidenze concrete, qualità dei riscontri e caratteristiche dell'ambiente.",
                    "La guida separa il vissuto di non meritare un risultato dalle prove disponibili su competenze e contributi concreti. Accosta attribuzioni personali, qualità del feedback e condizioni dell'ambiente, così il dubbio non diventa automaticamente una misura di incapacità o una spiegazione individuale di ostacoli reali.",
                    List.of(
                            new GuideReference(
                                    "The imposter phenomenon in high achieving women — Clance e Imes",
                                    "https://doi.org/10.1037/h0086006",
                                    "Lavoro originario sul fenomeno dell'impostore, sulla difficoltà a interiorizzare i successi e sull'attribuzione dei risultati a cause esterne nonostante riscontri di capacità."
                            ),
                            new GuideReference(
                                    "Impostor Phenomenon Measurement Scales: A Systematic Review — Mak, Kleitman e Abbott",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC6463809/",
                                    "Revisione sistematica delle definizioni e delle proprietà delle principali misure, consultata per chiarire che il fenomeno non è diagnosticabile e non dispone di un unico strumento di riferimento."
                            ),
                            new GuideReference(
                                    "Contextualizing the Impostor “Syndrome” — Feenstra e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/33312149/",
                                    "Contributo scientifico per integrare il ruolo di sottorappresentazione, stereotipi, trattamento diseguale e contesto istituzionale, evitando di collocare cause e soluzioni soltanto nell'individuo."
                            ),
                            new GuideReference(
                                    "Interventions addressing the impostor phenomenon: a scoping review — Para e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/38605843/",
                                    "Revisione degli interventi in ambito professionale, consultata per educazione sul fenomeno, supporto di gruppo e limiti ed eterogeneità delle prove disponibili."
                            ),
                            new GuideReference(
                                    "Cross-cultural validation of the Impostor-Profile 30 — Ibrahim e colleghi",
                                    "https://doi.org/10.1007/s12144-025-07865-1",
                                    "Studio europeo con versione italiana consultato per invarianza culturale; le deviazioni osservate nel campione italiano impediscono di assumere equivalenza piena o trasferire norme al test dell'app."
                            )
                    )
            ),
            new InformationGuide(
                    "autosabotaggio",
                    "autosabotaggio",
                    "Autosabotaggio e ostacoli agli obiettivi",
                    "Autosabotaggio e ostacoli agli obiettivi: capire i meccanismi",
                    "Autosabotaggio: segnali e strategie utili | Spazio Test",
                    "Una guida all'autosabotaggio: procrastinazione, paura del giudizio, sollievo immediato, ostacoli reali e strategie per avvicinarsi ai propri obiettivi.",
                    "“Autosabotaggio” è un'espressione comune usata quando alcune azioni aumentano ripetutamente la distanza da obiettivi importanti. Non indica necessariamente una scelta consapevole: spesso descrive tentativi di ridurre disagio, proteggersi dal giudizio o procedere con strategie che funzionano nel breve periodo ma presentano costi successivi.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cosa si intende per autosabotaggio",
                                    List.of(
                                            "Il termine può comprendere procrastinare, evitare feedback o opportunità, ridurre l'impegno quando si teme una valutazione, iniziare con ritmi insostenibili o continuare a usare una strategia inefficace. Questi comportamenti non formano un'unica diagnosi e possono avere funzioni e cause differenti.",
                                            "La ricerca sui comportamenti controproducenti distingue il danno deliberato dai compromessi che privilegiano un beneficio immediato e dalle strategie che producono conseguenze non desiderate. Nelle comuni esperienze quotidiane non emerge una chiara intenzione generale di danneggiare sé stessi: parlare di ostacoli autoalimentati è spesso più preciso e meno colpevolizzante."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Rimandare o abbandonare non è sempre autosabotaggio",
                                    List.of(
                                            "Posticipare può essere ragionevole quando mancano informazioni, tempo, salute, denaro o sicurezza; ridurre un impegno può proteggere energie limitate; abbandonare un obiettivo può essere una scelta sana se non è più significativo, realistico o veramente proprio. La produttività continua non è il criterio del benessere.",
                                            "Per capire se esiste un ostacolo ricorrente è utile chiedersi: l'obiettivo conta ancora per me? Le risorse e le condizioni sono sufficienti? Il comportamento offre un beneficio immediato? Quale costo prevedibile produce? Lo stesso rinvio può segnalare evitamento, riposo necessario, conflitto di priorità oppure un problema pratico da risolvere."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Quali meccanismi possono ostacolare gli obiettivi",
                                    List.of(
                                            "Descrivere il meccanismo specifico permette di scegliere una risposta più adatta rispetto a giudicarsi semplicemente poco motivati o disciplinati."
                                    ),
                                    List.of(
                                            "Azione: obiettivi vaghi, difficoltà a iniziare, sottostima dei tempi e attesa di sentirsi completamente pronti o motivati.",
                                            "Protezione dal giudizio: rinuncia, minore impegno o ostacoli creati prima della prova possono rendere meno diretto il confronto con le proprie capacità, ma riducono apprendimento e opportunità.",
                                            "Sollievo emotivo: distrazione ed evitamento allontanano temporaneamente ansia, noia, vergogna o frustrazione, anche se aumentano pressione e costi futuri.",
                                            "Direzione: ritmi iniziali eccessivi, lettura di una pausa come fallimento, rigidità della strategia e difficoltà a riprendere con un passo più piccolo."
                                    )
                            ),
                            new GuideSection(
                                    "Ciclo",
                                    "Come sollievo immediato e autocritica mantengono il blocco",
                                    List.of(
                                            "Un compito importante può attivare disagio, regole rigide o paura di fallire. Passare a qualcosa di più semplice, rimandare o non esporsi riduce rapidamente quella sensazione; proprio questo sollievo rende più probabile ripetere la stessa risposta davanti a un disagio simile.",
                                            "Con il tempo aumentano urgenza, conseguenze e autocritica, e il compito diventa ancora più minaccioso. Criticarsi duramente può sembrare un modo per recuperare controllo, ma spesso aggiunge vergogna e rende più difficile tornare all'azione. Interrompere il ciclo significa modificare sia il compito sia il modo di attraversare il disagio, non aspettare che ogni emozione scomoda scompaia."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Pratica",
                                    "Rendere il passo successivo più chiaro e sostenibile",
                                    List.of(
                                            "Dopo aver verificato che l'obiettivo sia ancora scelto e praticabile, può essere utile definirne la prossima azione osservabile: non “lavorare al progetto”, ma aprire il documento e scrivere tre punti; non “rimettersi in forma”, ma preparare ciò che serve per una breve attività. Stabilire quando, dove e per quanto tempo riduce decisioni e ambiguità al momento di iniziare.",
                                            "Preparare in anticipo materiali, promemoria, ambiente e supporti riduce l'attrito. Si può anche prevedere il disagio — «potrei sentirmi annoiato o inadeguato» — e scegliere una risposta breve, come restare sul compito per pochi minuti prima di rivalutare. Alla fine, osservare che cosa ha aiutato e adattare il piano trasforma il tentativo in informazione, invece che in un giudizio definitivo sul proprio valore."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Quando guardare oltre le abitudini",
                                    List.of(
                                            "Stress elevato, sonno insufficiente, dolore o malattie, carichi di cura, difficoltà economiche, ambienti caotici o poco sicuri possono ridurre le risorse necessarie per iniziare e perseverare. Ansia, umore depresso, trauma, ADHD e altre difficoltà esecutive possono produrre esperienze simili e richiedono una valutazione distinta, non un'etichetta sulla volontà.",
                                            "Se i blocchi compaiono in molti ambiti, durano nel tempo o compromettono studio, lavoro, relazioni, salute o cura personale, un confronto con uno psicologo, psicoterapeuta o medico può aiutare a chiarire i fattori coinvolti e individuare supporti adeguati. L'obiettivo non è diventare sempre produttivi, ma aumentare libertà di scelta e coerenza con priorità sostenibili."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, avvio e pianificazione, protezione dal giudizio e auto-handicapping, ricerca di sollievo emotivo e capacità di mantenere o adattare il percorso. Non formula una diagnosi, non attribuisce intenzioni e non distingue da solo abitudini modificabili, ostacoli ambientali, condizioni di salute o difficoltà esecutive; non misura volontà, disciplina o valore personale.",
                    "La guida usa l'etichetta autosabotaggio solo come punto di partenza e chiede prima se l'obiettivo sia ancora proprio e praticabile. Distingue il sollievo breve di un rinvio da riposo necessario, mancanza di risorse e cambiamento sensato di priorità, senza presumere una volontà di farsi del male.",
                    List.of(
                            new GuideReference(
                                    "Self-defeating behavior patterns among normal individuals — Baumeister e Scher",
                                    "https://pubmed.ncbi.nlm.nih.gov/3043527/",
                                    "Revisione di riferimento per distinguere danno deliberato, compromessi con benefici immediati e strategie controproducenti, mantenendo una lettura non intenzionale e non moralistica delle comuni esperienze."
                            ),
                            new GuideReference(
                                    "The nature of procrastination: a meta-analytic and theoretical review — Steel",
                                    "https://pubmed.ncbi.nlm.nih.gov/17201571/",
                                    "Meta-analisi di riferimento per definizione della procrastinazione, autoregolazione, avversione al compito, impulsività, tempi e divario tra intenzione e azione."
                            ),
                            new GuideReference(
                                    "Procrastination and Stress: A Conceptual Review of Why Context Matters — Sirois",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC10049005/",
                                    "Revisione consultata per il ruolo di stress, risorse di coping, emozioni legate al compito e sollievo a breve termine, con una lettura più contestuale e compassionevole della procrastinazione."
                            ),
                            new GuideReference(
                                    "Procrastination Self-Help Resources — Centre for Clinical Interventions",
                                    "https://www.cci.health.wa.gov.au/Resources/Looking-After-Yourself/Procrastination",
                                    "Risorsa clinico-educativa per ciclo della procrastinazione, regole e giustificazioni, tolleranza del disagio, motivazione non critica e strategie pratiche di avvio e mantenimento."
                            ),
                            new GuideReference(
                                    "On the Measurement of Procrastination in Six European Countries — Svartdal e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/27630595/",
                                    "Confronto psicometrico in sei Paesi europei, inclusa l'Italia, consultato per la misura della procrastinazione; non valida un costrutto unitario di autosabotaggio."
                            )
                    )
            ),
            new InformationGuide(
                    "disturbo-borderline-personalita",
                    "tratti-borderline-adulti",
                    "Disturbo borderline di personalità",
                    "Disturbo borderline di personalità: caratteristiche, valutazione e supporto",
                    "Disturbo borderline di personalità: caratteristiche | Spazio Test",
                    "Una guida al disturbo borderline di personalità: emozioni, relazioni, immagine di sé, valutazione professionale, supporto e limiti dei test online.",
                    "Il disturbo borderline di personalità riguarda un pattern duraturo e diffuso di difficoltà nella regolazione delle emozioni, nelle relazioni, nell'immagine di sé e nel controllo delle azioni. Le esperienze possono combinarsi in modi differenti e il nome del disturbo non definisce l'identità, il valore o tutte le caratteristiche di una persona.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è il disturbo borderline di personalità",
                                    List.of(
                                            "Il termine descrive un modo di funzionare che coinvolge più aree della vita e che viene valutato nel suo andamento nel tempo. Non coincide con avere emozioni intense, attraversare una relazione difficile o reagire impulsivamente in un singolo periodo.",
                                            "Le classificazioni cliniche considerano il funzionamento complessivo della persona, la persistenza, la diffusione nei contesti e le conseguenze concrete. Il pattern borderline può includere particolare instabilità emotiva e relazionale, difficoltà nell'immagine di sé, impulsività e reazioni insolite sotto forte stress, ma la combinazione varia da persona a persona."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esperienze possibili",
                                    "Quattro domini utili per orientarsi, non una checklist",
                                    List.of(
                                            "Raggruppare le esperienze in domini aiuta a parlarne con più precisione, ma non permette di contare criteri o formulare una diagnosi. Un singolo dominio può essere rilevante anche in molte altre condizioni o fasi di vita."
                                    ),
                                    List.of(
                                            "Emozioni: cambiamenti rapidi, reazioni intense e tempo necessario per ritrovare un equilibrio dopo un evento significativo.",
                                            "Relazioni: forte sensibilità ai segnali di distanza, ricerca di rassicurazione e oscillazioni nel modo di percepire un legame importante.",
                                            "Identità: immagine di sé, obiettivi o preferenze che possono apparire instabili, insieme a momenti di vuoto o scarsa direzione personale.",
                                            "Azioni e stress: difficoltà a creare una pausa prima di agire, rapido aumento della rabbia e, sotto forte stress, percezioni di ostilità o distacco da ciò che accade."
                                    )
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Frequenza recente e pattern duraturo non sono la stessa cosa",
                                    List.of(
                                            "Una diagnosi di personalità non si basa soltanto su ciò che è accaduto negli ultimi mesi. Servono storia nel tempo, presenza in più contesti, funzionamento, sofferenza, risorse e relazione tra le diverse esperienze; fasi di transizione o crisi possono rendere alcuni fenomeni più visibili senza indicare un pattern stabile.",
                                            "Stress intenso, lutto, trauma, ansia, depressione, disturbi dell'umore, ADHD, uso di sostanze, condizioni dissociative, neurodivergenza e contesti relazionali instabili o non sicuri possono produrre esperienze sovrapposte. Le associazioni osservate nei gruppi non spiegano il singolo caso e condizioni differenti possono anche coesistere."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Valutazione",
                                    "Che cosa considera un percorso professionale",
                                    List.of(
                                            "Una valutazione viene svolta da professionisti qualificati attraverso colloqui clinici e, quando opportuno, strumenti strutturati. Considera andamento dall'adolescenza all'età adulta, situazioni in cui le difficoltà compaiono, interferenza, salute fisica e mentale, uso di sostanze, esperienze traumatiche, condizioni concomitanti, risorse e obiettivi della persona.",
                                            "Il percorso non dovrebbe ridursi a un'etichetta o al conteggio automatico di alcune esperienze. Serve a costruire una comprensione condivisa e a distinguere spiegazioni diverse; una validazione italiana di un'intervista clinica non rende valido il questionario originale di Spazio Test e non permette di trasferirne punteggi o soglie."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto",
                                    "Esistono percorsi di cura e possibilità di cambiamento",
                                    List.of(
                                            "Un confronto professionale può essere utile quando le difficoltà persistono, compaiono in più ambiti o incidono su benessere, relazioni, studio, lavoro o cura di sé. In Italia un primo orientamento può passare dal medico di base, dai servizi territoriali di salute mentale o da uno psicologo, psicoterapeuta o psichiatra con esperienza nel funzionamento di personalità.",
                                            "La ricerca ha studiato diverse psicoterapie strutturate. Una revisione Cochrane ha rilevato benefici possibili rispetto alla cura abituale, ma la certezza varia tra gli esiti, i campioni erano soprattutto femminili e non emerge una soluzione unica adatta a ogni persona. La scelta del percorso richiede quindi valutazione individuale, obiettivi condivisi e monitoraggio nel tempo."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Sicurezza",
                                    "Quando serve un aiuto immediato",
                                    List.of(
                                            "Autolesionismo e pensieri suicidari possono comparire in persone con storie e diagnosi molto diverse. Non vanno usati per autodiagnosticarsi e non sono valutati dal questionario collegato, perché un flusso automatico non può comprendere urgenza, intenzione, mezzi disponibili, protezioni o supporti.",
                                            "Se pensi di farti del male, non riesci a restare al sicuro o c'è un pericolo immediato, chiama il 112 o raggiungi il Pronto Soccorso più vicino. Se non c'è un'emergenza immediata ma queste esperienze sono presenti, parlane quanto prima con un professionista sanitario o con un servizio di salute mentale, coinvolgendo se possibile una persona fidata."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Limiti",
                                    "Come leggere le informazioni e il questionario",
                                    List.of(
                                            "Le fonti italiane disponibili aiutano a inquadrare domini clinici e percorsi di cura, ma non validano le 24 domande, le quattro aree o le soglie editoriali di Spazio Test. La linea guida ISS specifica sul disturbo borderline è ancora in produzione, perciò non viene presentata come fonte di raccomandazioni definitive.",
                                            "Il risultato del questionario descrive soltanto frequenza e distribuzione delle risposte negli ultimi tre mesi. Le barre non sono percentuali della persona, probabilità, percentili o misure di gravità e non possono confermare né escludere una diagnosi."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, intensità emotiva e ritorno all'equilibrio, sensibilità alla distanza nelle relazioni, immagine di sé e senso di vuoto, impulsività e reazioni sotto stress. Non è validato, non conta criteri clinici, non valuta autolesionismo o pensieri suicidari e non può confermare, escludere o stimare la presenza di un disturbo borderline di personalità.",
                    "La guida organizza emozioni, relazioni, immagine di sé e reazioni sotto stress come domini di lettura, senza usarli come checklist diagnostica. Distingue la frequenza recente delle risposte da un pattern duraturo e presenta il supporto professionale e la sicurezza indipendentemente dal profilo ottenuto.",
                    List.of(
                            new GuideReference(
                                    "The Italian Version of the Borderline Personality Disorder Severity Index IV — di Giacomo e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/28604275/",
                                    "Validazione multicentrica italiana di un'intervista strutturata consultata per eterogeneità e domini affettivi, comportamentali, impulsivi e relazionali; non valida il questionario dell'app."
                            ),
                            new GuideReference(
                                    "Clinical descriptions and diagnostic requirements for ICD-11 — World Health Organization",
                                    "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1",
                                    "Descrizioni cliniche internazionali consultate per funzionamento complessivo di personalità, andamento nel tempo e pattern borderline; l'applicazione al singolo caso richiede valutazione professionale."
                            ),
                            new GuideReference(
                                    "Percorsi di cura per i disturbi gravi di personalità — Ministero della Salute",
                                    "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_2461_allegato.pdf",
                                    "Documento tecnico italiano consultato per valutazione clinica e dimensionale, funzionamento, condizioni concomitanti e organizzazione dei percorsi nei servizi di salute mentale."
                            ),
                            new GuideReference(
                                    "Borderline personality disorder: recognition and management — NICE CG78",
                                    "https://www.nice.org.uk/guidance/cg78",
                                    "Linea guida europea consultata per riconoscimento, valutazione, comunicazione, organizzazione della presa in carico e necessità di un percorso strutturato."
                            ),
                            new GuideReference(
                                    "Psychological therapies for people with borderline personality disorder — Storebø e colleghi",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC7199382/",
                                    "Revisione sistematica Cochrane di 75 studi randomizzati consultata per benefici e limiti delle psicoterapie; molti esiti hanno certezza bassa e i campioni erano prevalentemente femminili."
                            ),
                            new GuideReference(
                                    "Il numero 118 e il Numero di emergenza unico europeo (112) — Ministero della Salute",
                                    "https://www.salute.gov.it/new/it/tema/112-118-e-pronto-soccorso/il-numero-118-e-il-numero-di-emergenza-unico-europeo-112/",
                                    "Riferimento istituzionale italiano per l'indicazione di chiamare il 112 nelle situazioni di pericolo immediato e per l'attivazione del soccorso sanitario."
                            ),
                            new GuideReference(
                                    "Diagnosi e trattamento del disturbo borderline di personalità — ISS, linea guida in produzione",
                                    "https://www.iss.it/-/diagnosi-trattamento-disturbo-borderline-personalit%C3%A0_in-prog",
                                    "Pagina ISS consultata per documentare lo sviluppo di una linea guida italiana specifica; non essendo ancora conclusa, non sostiene raccomandazioni definitive."
                            )
                    )
            ),
            new InformationGuide(
                    "paura-abbandono",
                    "paura-abbandono",
                    "Paura dell'abbandono",
                    "Paura dell'abbandono: comprenderla nelle relazioni adulte",
                    "Paura dell'abbandono: segnali e significato | Spazio Test",
                    "Una guida informativa alla paura dell'abbandono nelle relazioni adulte: segnali di distanza, rassicurazione, separazioni, confini e supporto.",
                    "La paura dell'abbandono descrive la preoccupazione ricorrente che una persona importante possa rifiutare, ridurre la vicinanza o interrompere il legame. Può coinvolgere il modo di interpretare i segnali, cercare rassicurazione, vivere la distanza e proteggere i propri bisogni e confini.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cosa si intende per paura dell'abbandono",
                                    List.of(
                                            "Paura dell'abbandono è un'espressione descrittiva, non il nome di una diagnosi autonoma. In questa guida indica un insieme di pensieri, emozioni e comportamenti che possono attivarsi quando un legame importante sembra meno disponibile o in pericolo.",
                                            "Le ricerche sull'attaccamento adulto descrivono una dimensione di ansia legata a disponibilità, affetto e possibile rifiuto. Questa vicinanza teorica aiuta a comprendere alcune esperienze, ma non permette di classificare automaticamente lo stile di attaccamento di una persona né di ricostruirne le cause."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Non è una diagnosi né uno stile completo",
                                    List.of(
                                            "L'ansia di attaccamento comprende un insieme più ampio di aspettative e strategie relazionali; la paura dell'abbandono ne rappresenta soltanto un possibile aspetto. Il disturbo d'ansia di separazione nell'adulto richiede invece una valutazione specifica di sintomi, durata, contesto e interferenza.",
                                            "La stessa esperienza non equivale a dipendenza affettiva, disturbo borderline di personalità o disturbo dipendente di personalità. Questi concetti hanno confini diversi e non possono essere dedotti dalla frequenza di alcune risposte online."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Quattro passaggi utili per osservare l'esperienza",
                                    List.of(
                                            "Le quattro aree del questionario organizzano l'auto-osservazione senza costituire sottoscale cliniche. Possono aiutare a distinguere dove si attiva il timore e che cosa accade dopo, evitando di trasformare piccole differenze in una classifica personale."
                                    ),
                                    List.of(
                                            "Segnali di distanza: come vengono interpretati ritardi, cambiamenti di tono, disaccordi, programmi annullati o richieste di spazio.",
                                            "Rassicurazione e vicinanza: conferme, controllo dei messaggi, prevedibilità e aumento del contatto quando emerge un dubbio.",
                                            "Esperienza della distanza: pensieri, agitazione, concentrazione e ritorno alla calma durante separazioni reali o previste.",
                                            "Autonomia e confini: espressione di bisogni e disaccordi, programmi personali e mantenimento dei limiti quando si teme di perdere il legame."
                                    )
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Segnali reali e interpretazioni non sono la stessa cosa",
                                    List.of(
                                            "Un ritardo o una richiesta di spazio possono avere molte spiegazioni, ma esistono anche relazioni realmente incoerenti, svalutanti o non sicure. Osservare la paura non significa attribuirla automaticamente a una vulnerabilità interna né ignorare fatti, promesse disattese, minacce o comportamenti di controllo.",
                                            "Perdite, tradimenti, separazioni e cambiamenti recenti possono aumentare temporaneamente la sensibilità alla distanza. Stress, lutto, ansia, umore depresso e altre difficoltà possono inoltre sovrapporsi; le associazioni trovate negli studi di gruppo non spiegano il singolo caso e non stabiliscono causalità."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Possibile ciclo",
                                    "Quando la rassicurazione dà sollievo solo per poco",
                                    List.of(
                                            "In alcuni casi un segnale incerto può aumentare l'attenzione verso il legame, portare a cercare contatto o conferme e produrre un sollievo temporaneo. Se il dubbio ritorna presto, il ciclo può ripetersi e occupare sempre più attenzione.",
                                            "Questo è un modello possibile, non una spiegazione inevitabile. Chiedere vicinanza è una parte normale delle relazioni; diventano importanti la libertà reciproca, il consenso, la proporzione rispetto ai fatti e le conseguenze per entrambe le persone."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Auto-osservazione",
                                    "Domande concrete da portare nel quotidiano",
                                    List.of(
                                            "Può essere utile separare ciò che hai osservato dall'interpretazione che ne è seguita, annotando situazione, pensiero, emozione, azione e conseguenza. Nota anche le eccezioni: relazioni o momenti in cui riesci a tollerare l'incertezza, comunicare una richiesta specifica e riprendere le tue attività.",
                                            "Osserva se una rassicurazione risponde davvero al bisogno, quanto dura il sollievo e se programmi, bisogni o confini restano scelti liberamente. Questi spunti non sono un trattamento e non sostituiscono una comprensione condivisa della relazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto",
                                    "Quando può essere utile parlarne con un professionista",
                                    List.of(
                                            "Un confronto con uno psicologo, psicoterapeuta o medico può essere utile quando la preoccupazione persiste, occupa molto tempo, interferisce con sonno, concentrazione o attività, oppure rende difficile mantenere relazioni, autonomia e confini. Il percorso dovrebbe considerare storia personale, eventi recenti, sicurezza reale delle relazioni, risorse e possibili condizioni concomitanti.",
                                            "Lo scopo non è assegnare automaticamente un'etichetta, ma comprendere funzioni e contesti dell'esperienza e definire obiettivi utili per la persona. Una validazione italiana di scale sull'attaccamento non rende valido il questionario originale di Spazio Test e non consente di trasferirne punteggi o soglie."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Sicurezza",
                                    "Paura, pressione e violenza richiedono letture distinte",
                                    List.of(
                                            "La paura di perdere una relazione non giustifica controllo dei dispositivi, isolamento, minacce, coercizione, stalking o violenza, subiti o agiti. Sicurezza e consenso hanno priorità sul mantenimento del legame e il risultato del test non valuta il pericolo né stabilisce la responsabilità di ciò che accade.",
                                            "Se c'è un pericolo immediato chiama il 112. Il 1522 è un servizio pubblico gratuito, attivo 24 ore su 24, rivolto alle donne vittime di violenza e stalking; può offrire ascolto e orientamento, ma non va presentato come un servizio universale per ogni situazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Limiti",
                                    "Come leggere fonti, guida e questionario",
                                    List.of(
                                            "Le evidenze italiane disponibili riguardano soprattutto adattamenti di altri strumenti e campioni prevalentemente giovani, non la paura dell'abbandono come test autonomo. Gli studi internazionali aiutano a descrivere associazioni medie tra attaccamento e relazioni, ma non prevedono la storia o il comportamento del singolo individuo.",
                                            "Le 24 domande, le quattro aree e le soglie di Spazio Test sono originali, editoriali e non validate. Le barre mostrano soltanto la frequenza relativa delle risposte: non sono percentuali della persona, probabilità, percentili o misure cliniche."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, sensibilità ai segnali di distanza, ricerca di rassicurazione, pensieri ed emozioni durante la distanza e autonomia nei confini. Non è validato, non classifica uno stile di attaccamento e non può confermare, escludere o stimare una condizione psicologica o la qualità reale di una relazione.",
                    "La guida segue il passaggio da un segnale di distanza alla sua interpretazione, alla richiesta di rassicurazione e allo spazio rimasto per i propri confini. Mantiene aperta la possibilità che nel rapporto vi siano fatti concreti da considerare, senza dedurre uno stile di attaccamento dalle risposte.",
                    List.of(
                            new GuideReference(
                                    "Italian Validation of the Adult Attachment Scale-Revised — Troisi, Parola e Margherita",
                                    "https://pubmed.ncbi.nlm.nih.gov/36407970/",
                                    "Validazione su 1.546 adulti italiani consultata per la dimensione di ansia dell'attaccamento e i timori di rifiuto e abbandono; strumento e punteggi non sono trasferibili all'app."
                            ),
                            new GuideReference(
                                    "Psychometric properties of the Italian ECR-12 — Brugnera e colleghi",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC7453162/",
                                    "Validazione su 1.197 adulti madrelingua italiani consultata per distinguere ansia ed evitamento e per le associazioni con ruminazione e difficoltà interpersonali; il campione era giovane e prevalentemente femminile."
                            ),
                            new GuideReference(
                                    "Attachment Theory and Affect Regulation — Mikulincer, Shaver e Pereg",
                                    "https://doi.org/10.1023/A:1024515519160",
                                    "Revisione teorica consultata per attenzione alla disponibilità, strategie di prossimità e regolazione affettiva; non dimostra cause individuali né valida item o interventi."
                            ),
                            new GuideReference(
                                    "How anxious and avoidant attachment affect romantic relationship quality differently — Li e Chan",
                                    "https://doi.org/10.1002/ejsp.1842",
                                    "Meta-analisi di 73 studi consultata per le differenti associazioni tra ansia, evitamento, conflitto e qualità relazionale; risultati di gruppo, prevalentemente romantici e non applicabili automaticamente al singolo legame."
                            ),
                            new GuideReference(
                                    "Attachment and social support in romantic dyads — Gajwani e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/31566266/",
                                    "Revisione sistematica di 43 studi consultata per ricerca e interpretazione del supporto nelle coppie; non copre tutte le relazioni importanti e non indica una strategia universale."
                            ),
                            new GuideReference(
                                    "Separation anxiety in a community sample of Italian emerging adults — Iannattone e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/33937113/",
                                    "Studio correlazionale italiano consultato per distinguere ansia di separazione, ansia generale e dimensioni borderline; il campione di studenti giovani limita la generalizzazione."
                            ),
                            new GuideReference(
                                    "Il numero 118 e il Numero di emergenza unico europeo (112) — Ministero della Salute",
                                    "https://www.salute.gov.it/new/it/tema/112-118-e-pronto-soccorso/il-numero-118-e-il-numero-di-emergenza-unico-europeo-112/",
                                    "Riferimento istituzionale italiano per l'indicazione di chiamare il 112 nelle situazioni di pericolo immediato."
                            ),
                            new GuideReference(
                                    "Cos'è il 1522 — Dipartimento per le Pari Opportunità",
                                    "https://www.1522.eu/cose-1522/",
                                    "Riferimento istituzionale per descrivere correttamente il servizio pubblico gratuito rivolto alle donne vittime di violenza e stalking."
                            )
                    )
            ),
            new InformationGuide(
                    "fomo",
                    "fomo",
                    "FOMO (Fear of Missing Out)",
                    "FOMO: comprendere la paura di perdersi qualcosa",
                    "FOMO: significato, social e segnali | Spazio Test",
                    "Una guida informativa alla FOMO: significato, confronto sociale, bisogno di aggiornamenti, rapporto con i social e limiti dei test online.",
                    "FOMO significa Fear of Missing Out e descrive la preoccupazione di perdere esperienze rilevanti vissute da altre persone, insieme al desiderio di restare aggiornati e connessi. Può comparire attraverso i social media, ma anche quando si viene a conoscenza direttamente di incontri, conversazioni o opportunità a cui non si partecipa.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è la FOMO",
                                    List.of(
                                            "La FOMO è un'esperienza psicologica descrittiva, non una diagnosi. La formulazione più citata unisce la preoccupazione che altri stiano vivendo esperienze gratificanti in propria assenza al desiderio di restare continuamente informati su ciò che fanno.",
                                            "La ricerca non ha ancora risolto in modo uniforme se la FOMO sia soprattutto una disposizione relativamente stabile, uno stato che cambia nelle situazioni o una combinazione delle due. Anche gli stati emotivi, i confini con il confronto sociale e la struttura delle misure variano tra gli studi."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "FOMO e uso problematico non sono la stessa cosa",
                                    List.of(
                                            "Controllare aggiornamenti o voler partecipare a esperienze importanti non costituisce di per sé un problema psicologico. FOMO, tempo online, uso problematico dei social, dipendenza da smartphone, ansia sociale, invidia ed esclusione reale sono concetti distinti, anche quando risultano associati negli studi.",
                                            "Una correlazione non stabilisce che la FOMO provochi un certo uso della tecnologia o che l'uso della tecnologia provochi la FOMO. Le relazioni possono variare tra persone e periodi, essere reciproche oppure dipendere da condizioni non misurate."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Quattro passaggi utili per osservare l'esperienza",
                                    List.of(
                                            "Il questionario organizza l'auto-osservazione in quattro aree editoriali. Non sono sottoscale cliniche e non riproducono la struttura di FoMOs o ON-FoMO."
                                    ),
                                    List.of(
                                            "Inclusione e appartenenza: il significato attribuito a inviti, incontri e conversazioni avvenuti in propria assenza.",
                                            "Confronto con alternative: come ciò che fanno gli altri o le possibilità non scelte cambiano la valutazione dell'esperienza presente.",
                                            "Aggiornamento e connessione: controlli, notifiche, ricerca di informazioni e vissuti dei momenti senza accesso.",
                                            "Attenzione e scelte: eventuali interruzioni, rinvii del sonno o cambiamenti nei programmi collegati al timore di perdere qualcosa."
                                    )
                            ),
                            new GuideSection(
                                    "Online e offline",
                                    "I social rendono visibili le alternative, ma non sono necessari",
                                    List.of(
                                            "Le piattaforme possono mostrare molte esperienze alternative quasi in tempo reale, spesso attraverso selezioni brevi e curate. Questo può aumentare le occasioni di confronto e la sensazione che altrove stia accadendo qualcosa di più rilevante, ma non dimostra che la piattaforma sia la causa dell'esperienza.",
                                            "Studi quotidiani suggeriscono che la FOMO può comparire anche quando l'informazione arriva senza social e tende a essere più presente per attività sociali. Il significato personale dell'occasione, il gruppo coinvolto e ciò che si sta facendo nel momento possono essere più informativi del semplice tempo online."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Possibile ciclo",
                                    "Dal segnale al controllo degli aggiornamenti",
                                    List.of(
                                            "In alcuni casi un invito mancato, un post o una conversazione possono attivare confronto e preoccupazione. Controllare aggiornamenti può ridurre per poco l'incertezza, ma può anche mostrare nuove alternative e riportare l'attenzione su ciò che non si sta vivendo.",
                                            "Questo ciclo è un'ipotesi descrittiva, non una sequenza inevitabile né una spiegazione causale. Per comprenderlo sono utili ciò che accade prima, la durata del sollievo, la possibilità di interrompere e le conseguenze sulla scelta presente."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Auto-osservazione",
                                    "Fatti, interpretazioni e conseguenze",
                                    List.of(
                                            "Può essere utile annotare il segnale osservato, l'interpretazione, l'emozione, l'azione successiva e ciò che cambia dopo. Distingui, per esempio, il fatto di non aver ricevuto un invito dal significato attribuito al tuo posto nel gruppo, senza ignorare eventuali pattern reali di esclusione.",
                                            "Nota quando notifiche e controlli sono scelti intenzionalmente e quando invece interrompono sonno, concentrazione o attività a cui vuoi dedicarti. Osserva anche le eccezioni: momenti in cui resti presente nella tua scelta, tolleri di non sapere subito o chiedi direttamente informazioni rilevanti. Questi spunti non costituiscono un trattamento."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto",
                                    "Quando può essere utile parlarne",
                                    List.of(
                                            "Un confronto con uno psicologo, psicoterapeuta o medico può essere utile quando preoccupazione e controlli persistono, occupano molto tempo o incidono in modo rilevante su sonno, concentrazione, lavoro, studio, relazioni o possibilità di scegliere liberamente le proprie attività.",
                                            "Una valutazione individuale considera storia recente, relazioni e gruppi, isolamento o esclusione reali, umore, ansia, stress, abitudini digitali e risorse. Non parte automaticamente dall'idea che il problema sia il telefono o da una classificazione ottenuta online."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Limiti",
                                    "Come leggere ricerca e questionario",
                                    List.of(
                                            "Le validazioni italiane disponibili riguardano strumenti diversi e soprattutto adolescenti, adulti emergenti o giovani adulti. Le revisioni includono studi molto eterogenei e in gran parte trasversali, perciò descrivono associazioni medie senza spiegare cause o conseguenze nel singolo caso.",
                                            "Le 24 domande, le quattro aree e le soglie di Spazio Test sono originali, editoriali e non validate. Le barre mostrano soltanto la frequenza relativa delle risposte nell'ultimo mese: non sono percentuali della persona, probabilità, percentili o misure cliniche."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato esplora, con finalità esclusivamente informative, inclusione percepita, confronto con alternative, bisogno di restare aggiornati e possibile interferenza su attenzione e scelte. Non è validato, non diagnostica una condizione e non dimostra un uso problematico di social media, Internet o smartphone.",
                    "La guida scompone la FOMO in ciò che è accaduto, il significato attribuito all'assenza, il controllo degli aggiornamenti e l'effetto sulla scelta presente. Tiene distinti esclusione reale, confronto e abitudini digitali: il tempo online da solo non spiega l'esperienza né identifica un problema.",
                    List.of(
                            new GuideReference(
                                    "Factor structure and psychometric properties of the Italian version of the Fear of Missing Out Scale — Casale e Fioravanti",
                                    "https://pubmed.ncbi.nlm.nih.gov/31704432/",
                                    "Validazione italiana consultata per i nuclei di preoccupazione e desiderio di connessione; riguarda adolescenti e adulti emergenti, uno strumento diverso e una struttura non trasferibile all'app."
                            ),
                            new GuideReference(
                                    "Factor structure and psychometric properties of the Italian version of the Online Fear of Missing Out — Sommantico e colleghi",
                                    "https://doi.org/10.1016/j.chbr.2024.100374",
                                    "Due studi italiani su giovani adulti consultati per appartenenza, riconoscimento, disconnessione e conseguenze dell'uso online; item, fattori e punteggi non validano il questionario dell'app."
                            ),
                            new GuideReference(
                                    "Psychometric properties of the Italian State Fear of Missing Out Inventory — Servidio, Soraci e Holte",
                                    "https://pubmed.ncbi.nlm.nih.gov/41987296/",
                                    "Validazione italiana del 2026 consultata per la distinzione tra esperienza di stato e disposizione; i campioni erano giovani adulti e lo strumento è diverso."
                            ),
                            new GuideReference(
                                    "Motivational, emotional, and behavioral correlates of fear of missing out — Przybylski e colleghi",
                                    "https://doi.org/10.1016/j.chb.2013.02.014",
                                    "Lavoro fondativo consultato per definizione, bisogni psicologici e associazioni con coinvolgimento nei social; non offre inferenze causali né validazione italiana."
                            ),
                            new GuideReference(
                                    "The relationship between fear of missing out, digital technology use, and psychological well-being — Groenestein e colleghi",
                                    "https://doi.org/10.1371/journal.pone.0308643",
                                    "Scoping review preregistrata di 106 studi consultata per eterogeneità concettuale, stato-tratto, confini online e offline e limiti delle interpretazioni causali."
                            ),
                            new GuideReference(
                                    "Fear of missing out and internet use: a systematic review and meta-analysis — Akbari e colleghi",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC8987430/",
                                    "Sintesi di 86 effetti e 55.134 partecipanti consultata per la variabilità dell'associazione tra FOMO e uso di Internet; campioni prevalentemente giovani e nessuna bidirezionalità dimostrata."
                            ),
                            new GuideReference(
                                    "Fear of missing out and social networking sites use and abuse: a meta-analysis — Fioravanti e colleghi",
                                    "https://doi.org/10.1016/j.chb.2021.106839",
                                    "Meta-analisi di 33 campioni consultata per le associazioni con uso e uso problematico dei social; le correlazioni di gruppo non identificano cause o condizioni individuali."
                            ),
                            new GuideReference(
                                    "Fear of missing out: prevalence, dynamics, and consequences — Milyavskaya e colleghi",
                                    "https://doi.org/10.1007/s11031-018-9683-5",
                                    "Studio con vignette e rilevazioni quotidiane consultato per la natura situazionale e la possibilità di FOMO anche fuori dai social; il campione era composto soprattutto da matricole molto giovani."
                            )
                    )
            ),
            new InformationGuide(
                    "intelligenza-linguistica",
                    "intelligenza-linguistica",
                    "Intelligenza linguistica",
                    "Intelligenza linguistica: significato, teoria e limiti",
                    "Intelligenza linguistica di Gardner: significato | Spazio Test",
                    "Una guida all'intelligenza linguistica nella teoria di Gardner, al dibattito scientifico e alla differenza tra autopercezione e competenza misurata.",
                    "L'intelligenza linguistica è uno dei domini proposti da Howard Gardner nella teoria delle intelligenze multiple. Indica, nella sua cornice, la sensibilità al linguaggio parlato e scritto e la possibilità di usarlo per comprendere, esprimere e raggiungere scopi; non è però una capacità indipendente che questo questionario possa misurare oggettivamente.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cosa intende Gardner per intelligenza linguistica",
                                    List.of(
                                            "Gardner ha proposto una visione pluralistica dell'intelligenza, distinguendo domini nei quali le persone possono mostrare combinazioni diverse di risorse. Il dominio linguistico riguarda la sensibilità a parole, significati e usi della lingua, non soltanto il parlare molto o conoscere molte parole.",
                                            "La teoria può offrire una cornice per osservare modalità differenti di partecipazione e apprendimento. Questo valore descrittivo o educativo non equivale però alla dimostrazione che ogni dominio sia un'intelligenza psicometricamente indipendente."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Una precisazione",
                                    "Otto intelligenze o nove?",
                                    List.of(
                                            "La teoria originaria del 1983 presentava sette intelligenze; la naturalistica è stata aggiunta in seguito. La sintesi ufficiale di Project Zero elenca otto intelligenze identificate.",
                                            "Gardner ha discusso l'intelligenza esistenziale come possibile nona candidata, senza collocarla nello stesso modo tra quelle identificate. Dire semplicemente che esistono nove intelligenze è quindi una semplificazione popolare, non una conclusione scientifica definitiva."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Evidenze",
                                    "Una teoria discussa, non un test di abilità",
                                    List.of(
                                            "In uno studio su 200 adulti, prove costruite per rappresentare otto domini mostravano correlazioni importanti e, per diversi domini cognitivi, forti legami con un fattore generale. Gli autori trovarono soltanto un supporto modesto per componenti specifiche ai domini; Gardner ha contestato che quei compiti rappresentassero adeguatamente la propria teoria.",
                                            "Il dibattito riguarda dunque anche come trasformare una teoria ampia in misure verificabili. In assenza di validazione dello strumento dell'app, il risultato deve restare un'autodescrizione di comportamenti e non una conferma, graduatoria o percentuale d'intelligenza."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Autopercezione, uso e prestazione non coincidono",
                                    List.of(
                                            "Dire che spesso si trova una formulazione chiara descrive un'esperienza percepita; dimostrare accuratezza o competenza richiede invece compiti osservabili, criteri e procedure adatte allo scopo. PIAAC, per esempio, misura la literacy adulta con prove cognitive e raccoglie separatamente informazioni sull'uso delle competenze nella vita quotidiana.",
                                            "Il QCER descrive inoltre l'attività linguistica attraverso ricezione, produzione, interazione e mediazione e riconosce repertori plurilingui. Nessuno di questi quadri coincide con l'intelligenza linguistica di Gardner o valida le quattro aree editoriali del questionario."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Quattro prospettive per l'auto-osservazione",
                                    List.of(
                                            "Le quattro aree organizzano comportamenti quotidiani e non sono fattori scientificamente confermati. Non devono essere usate per mettere in classifica modalità o persone."
                                    ),
                                    List.of(
                                            "Comprensione e sensibilità al significato: idee centrali, sfumature, ambiguità e collegamenti percepiti.",
                                            "Espressione orale e adattamento: ordine, precisione, spiegazione e riformulazione nel parlato pertinente alla persona.",
                                            "Espressione scritta e revisione: pianificazione, coesione, scelta delle parole e rilettura dei testi.",
                                            "Apprendimento e uso flessibile: attenzione a parole nuove, registri, analogie e sperimentazione verbale."
                                    )
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Lingue, modalità e opportunità cambiano ciò che emerge",
                                    List.of(
                                            "Istruzione, professione, abitudini, familiarità con un argomento, tempo disponibile e sicurezza del contesto cambiano le occasioni di usare determinate risorse. Una persona può comprendere bene ma parlare poco, oppure scrivere spesso per necessità senza preferire quella modalità.",
                                            "Plurilinguismo, lingua della compilazione, comunicazione segnata, strumenti assistivi, disabilità e neurodivergenza richiedono letture non gerarchiche. Una frequenza contenuta non significa bassa intelligenza; una frequenza elevata non certifica talento, correttezza o superiorità."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Auto-osservazione",
                                    "Osservare compiti e condizioni, non cercare un'etichetta",
                                    List.of(
                                            "Può essere utile annotare in quale lingua e attività comprendi o ti esprimi con maggiore facilità, quale destinatario è presente, quanto tempo hai e quali strumenti usi. Cerca anche le eccezioni: un compito difficile in un contesto può diventare accessibile con preparazione, un formato diverso o un argomento familiare.",
                                            "Per esplorare le risorse puoi confrontare versioni diverse di una spiegazione, rivedere un testo dopo una pausa, raccogliere parole nuove o provare a rendere accessibile un'idea. Sono attività di osservazione e pratica, non trattamenti né metodi dimostrati per aumentare un tipo di intelligenza."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e limiti",
                                    "Quando serve una valutazione diversa",
                                    List.of(
                                            "Se noti un cambiamento nuovo o persistente nella comprensione, nel trovare parole, nel parlare, nello scrivere o nel comunicare e questo interferisce con la vita quotidiana, parlane con un medico o altro professionista qualificato. Una valutazione appropriata considera storia, lingue, modalità, accessibilità e usa strumenti scelti per la domanda specifica.",
                                            "La ricerca non ha fornito una validazione italiana pertinente di questo self-report adulto sull'intelligenza linguistica. Le 24 domande, le quattro aree e le soglie di Spazio Test sono originali e non validate; le barre mostrano soltanto frequenze relative, non intelligenza, competenza, probabilità, percentili o confronti con altre persone."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa la cornice di Gardner soltanto come punto di partenza per osservare la frequenza percepita di comprensione, espressione orale, scrittura e flessibilità linguistica. Non misura intelligenza generale o competenza, non certifica talenti o limiti e non diagnostica condizioni.",
                    "La guida usa la cornice di Gardner per proporre quattro prospettive di auto-osservazione, ma distingue autopercezione, uso della lingua e prestazione. Considera anche lingue, modalità e opportunità, evitando di trattare le risposte come una misura dell'intelligenza.",
                    List.of(
                            new GuideReference(
                                    "The Theory of Multiple Intelligences — Project Zero, Harvard",
                                    "https://pz.harvard.edu/sites/default/files/Theory%20of%20MI.pdf",
                                    "Sintesi istituzionale consultata per la definizione del dominio linguistico e l'elenco di otto intelligenze identificate; presenta la teoria e non costituisce una validazione indipendente."
                            ),
                            new GuideReference(
                                    "A Resurgence of Interest in Existential Intelligence: Why Now? — Howard Gardner",
                                    "https://www.howardgardner.com/howards-blog/a-resurgence-of-interest-in-existential-intelligence-why-now",
                                    "Fonte primaria dell'autore consultata per precisare che l'intelligenza esistenziale fu proposta come possibile nona candidata, senza trattare il numero nove come conclusione empirica."
                            ),
                            new GuideReference(
                                    "Beyond g: Putting multiple intelligences theory to the test — Visser, Ashton e Vernon",
                                    "https://doi.org/10.1016/j.intell.2006.02.004",
                                    "Studio su prove di prestazione in adulti consultato per correlazioni tra domini, fattore generale e modesto supporto specifico; il campione canadese e l'operazionalizzazione sono limiti espliciti."
                            ),
                            new GuideReference(
                                    "The Science of Multiple Intelligences Theory: A Response to Lynn Waterhouse — Gardner e Moran",
                                    "https://doi.org/10.1207/s15326985ep4104_2",
                                    "Risposta teorica consultata per rappresentare la posizione degli autori sulle finalità e sull'operazionalizzazione della teoria; non è una conferma indipendente della sua struttura."
                            ),
                            new GuideReference(
                                    "g and the measurement of Multiple Intelligences: A response to Gardner — Visser, Ashton e Vernon",
                                    "https://doi.org/10.1016/j.intell.2006.04.006",
                                    "Replica metodologica consultata per rendere visibile il dibattito su fattore generale e contenuto dei compiti, senza presentare un singolo studio come verdetto definitivo."
                            ),
                            new GuideReference(
                                    "CEFR Companion Volume — Council of Europe",
                                    "https://book.coe.int/en/education-and-modern-languages/8152-common-european-framework-of-reference-for-languages-learning-teaching-assessment-companion-volume.html",
                                    "Quadro europeo consultato per ricezione, produzione, interazione, mediazione e repertori plurilingui; descrive competenze linguistiche e non l'intelligenza di Gardner."
                            ),
                            new GuideReference(
                                    "PIAAC Cycle 2 assessment framework: Literacy — OECD",
                                    "https://www.oecd.org/en/publications/the-assessment-frameworks-for-cycle-2-of-the-programme-for-the-international-assessment-of-adult-competencies_4bc2342d-en/full-report/component-5.html",
                                    "Framework consultato per distinguere prove cognitive di literacy e autodescrizioni d'uso; riguarda soprattutto testi scritti e non misura il costrutto dell'app."
                            ),
                            new GuideReference(
                                    "L'indagine PIAAC — INAPP",
                                    "https://www.inapp.gov.it/piaac/conosci-piaac/lindagine-piaac",
                                    "Fonte istituzionale italiana consultata per la distinzione tra prove cognitive autosomministrate e questionario sugli usi delle competenze nella popolazione adulta 16–65; nessun livello è trasferito."
                            )
                    )
            ),
            new InformationGuide(
                    "intelligenza-intrapersonale",
                    "intelligenza-intrapersonale",
                    "Intelligenza intrapersonale",
                    "Intelligenza intrapersonale: significato, teoria e limiti",
                    "Intelligenza intrapersonale di Gardner: significato | Spazio Test",
                    "Una guida all'intelligenza intrapersonale nella teoria di Gardner e alla differenza tra auto-osservazione, insight e conoscenza accurata di sé.",
                    "L'intelligenza intrapersonale è uno dei domini proposti da Howard Gardner nella teoria delle intelligenze multiple. Nella sua cornice riguarda il distinguere e usare informazioni su di sé; non è però una capacità indipendente che questo questionario possa misurare oggettivamente, né una garanzia di insight accurato.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cosa intende Gardner per intelligenza intrapersonale",
                                    List.of(
                                            "Gardner ha proposto una visione pluralistica dell'intelligenza, distinguendo domini nei quali le persone possono mostrare combinazioni diverse di risorse. La sintesi di Project Zero descrive il dominio intrapersonale come la possibilità di distinguere e usare informazioni su di sé, collegando comprensione personale e regolazione del comportamento orientato a obiettivi.",
                                            "Questa cornice può offrire un linguaggio per osservare come una persona nota stati interni e tiene conto di ciò che sa di sé. Il suo valore descrittivo o educativo non equivale però alla dimostrazione che il dominio sia un'intelligenza psicometricamente indipendente."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Una precisazione",
                                    "Otto intelligenze o nove?",
                                    List.of(
                                            "La teoria originaria del 1983 presentava sette intelligenze; la naturalistica è stata aggiunta in seguito. La sintesi ufficiale di Project Zero elenca otto intelligenze identificate, tra cui quella intrapersonale.",
                                            "Gardner ha discusso l'intelligenza esistenziale come possibile nona candidata, senza collocarla nello stesso modo tra quelle identificate. Parlare semplicemente di nove intelligenze è quindi una semplificazione popolare, non una conclusione scientifica definitiva."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Evidenze",
                                    "Una teoria discussa, non un test di autoconsapevolezza",
                                    List.of(
                                            "In uno studio su 200 adulti, prove costruite per rappresentare otto domini mostravano correlazioni importanti e un fattore generale per diverse abilità. Gli autori trovarono soltanto un supporto modesto per componenti specifiche ai domini; Gardner ha contestato che quei compiti rappresentassero adeguatamente la propria teoria.",
                                            "Il dibattito riguarda anche come rendere verificabile una teoria ampia. In assenza di validazione dello strumento dell'app, il risultato deve restare un'autodescrizione di comportamenti e non una conferma, graduatoria o percentuale d'intelligenza intrapersonale."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Guardarsi dentro, ottenere insight ed essere accurati non coincidono",
                                    List.of(
                                            "La Self-Reflection and Insight Scale distingue il processo di esaminare pensieri, emozioni e azioni dall'insight che può derivarne. Il primo studio della versione italiana ha ritrovato due fattori in 112 studenti toscani, ma il campione è ristretto e lo strumento non misura il dominio di Gardner.",
                                            "Inoltre, l'accesso ai propri pensieri non rende infallibili le spiegazioni sulle loro cause. Comportamenti osservati, esiti nel tempo e feedback possono integrare l'introspezione; una lettura personale resta un'ipotesi rivedibile, non una verità certificata dal punteggio."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Quattro prospettive per l'auto-osservazione",
                                    List.of(
                                            "Le quattro aree organizzano comportamenti quotidiani e non sono fattori scientificamente confermati. Seguono la sequenza editoriale notare, chiarire, riesaminare e usare, senza formare una gerarchia o una classifica personale."
                                    ),
                                    List.of(
                                            "Riconoscimento degli stati interni: cambiamenti emotivi, segnali corporei, pensieri, bisogno di pausa ed energia percepita.",
                                            "Chiarezza su bisogni, valori e motivazioni: ciò che conta, desideri, attese percepite, condizioni di agio e significato.",
                                            "Riflessione su schemi e funzionamento personale: reazioni ricorrenti, intenzioni, azioni, feedback e condizioni che facilitano o ostacolano.",
                                            "Uso della conoscenza di sé nelle scelte: priorità, adattamento degli obiettivi, strategie, limiti, preparazione e verifica degli esiti."
                                    )
                            ),
                            new GuideSection(
                                    "Corpo e contesto",
                                    "Percepire un segnale non significa interpretarlo con precisione",
                                    List.of(
                                            "Uno studio italiano sull'interocezione ha distinto la consapevolezza corporea autoriferita dall'accuratezza in un compito sul battito cardiaco, trovando una sostanziale indipendenza tra le misure. Il campione era formato soprattutto da studentesse di psicologia e non rappresenta tutti gli adulti italiani, ma mostra perché una risposta soggettiva non va trasformata in prova di accuratezza.",
                                            "Tempo, privacy, sicurezza, cultura, lingua, stress, umore, sonno, dolore, neurodivergenza e disabilità cambiano ciò che è disponibile all'attenzione. In un contesto minaccioso o urgente, concentrarsi sull'esterno può essere appropriato; una frequenza bassa non significa bassa intelligenza."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Auto-osservazione",
                                    "Confrontare ipotesi, azioni ed esiti",
                                    List.of(
                                            "Può essere utile annotare separatamente situazione, stato percepito, interpretazione, azione ed esito. Tornare in seguito sulla nota permette di vedere se una spiegazione regge, cambia o richiede informazioni diverse, senza cercare una coerenza perfetta.",
                                            "Puoi anche confrontare ciò che avevi previsto con ciò che è accaduto o chiedere un feedback specifico a una persona affidabile. Sono pratiche di osservazione, non trattamenti né metodi dimostrati per aumentare un tipo di intelligenza; se la riflessione diventa ripetitiva e non aggiunge informazioni, fermarsi o cambiare canale può essere più utile che insistere."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e limiti",
                                    "Quando serve una valutazione diversa",
                                    List.of(
                                            "Se noti un cambiamento nella percezione di te, confusione persistente, pensieri ripetitivi o difficoltà nelle decisioni e questo causa disagio o interferisce con la vita quotidiana, parlane con uno psicologo, psicoterapeuta, medico o altro professionista qualificato. Una valutazione appropriata considera storia, contesto, sicurezza e obiettivi e usa strumenti scelti per la domanda specifica.",
                                            "La ricerca non ha fornito una validazione italiana pertinente di questo self-report adulto sull'intelligenza intrapersonale. Le 24 domande, le quattro aree e le soglie di Spazio Test sono originali e non validate; le barre mostrano soltanto frequenze relative, non intelligenza, accuratezza, benessere, probabilità, percentili o confronti con altre persone."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa la cornice di Gardner soltanto come punto di partenza per osservare la frequenza percepita di riconoscimento, chiarezza, riflessione e uso delle informazioni su di sé. Non misura intelligenza generale o accuratezza, non certifica talenti o limiti e non diagnostica condizioni.",
                    "La guida mette alla prova l'utilità dell'auto-osservazione confrontando ciò che si pensava, ciò che si è fatto e ciò che è accaduto. Separa riflessione e insight dall'accuratezza delle spiegazioni che diamo a noi stessi, senza trasformare una frequenza riferita in una misura di intelligenza.",
                    List.of(
                            new GuideReference(
                                    "The Theory of Multiple Intelligences — Project Zero, Harvard",
                                    "https://pz.harvard.edu/sites/default/files/Theory%20of%20MI.pdf",
                                    "Sintesi istituzionale consultata per la definizione del dominio intrapersonale e l'elenco di otto intelligenze identificate; presenta la teoria e non costituisce una validazione indipendente."
                            ),
                            new GuideReference(
                                    "A Resurgence of Interest in Existential Intelligence: Why Now? — Howard Gardner",
                                    "https://www.howardgardner.com/howards-blog/a-resurgence-of-interest-in-existential-intelligence-why-now",
                                    "Fonte primaria dell'autore consultata per precisare che l'intelligenza esistenziale fu proposta come possibile nona candidata, senza trattare il numero nove come conclusione empirica."
                            ),
                            new GuideReference(
                                    "Beyond g: Putting multiple intelligences theory to the test — Visser, Ashton e Vernon",
                                    "https://doi.org/10.1016/j.intell.2006.02.004",
                                    "Studio su prove di prestazione in adulti consultato per correlazioni tra domini, fattore generale e modesto supporto specifico; campione canadese e operazionalizzazione sono limiti espliciti."
                            ),
                            new GuideReference(
                                    "The Science of Multiple Intelligences Theory: A Response to Lynn Waterhouse — Gardner e Moran",
                                    "https://doi.org/10.1207/s15326985ep4104_2",
                                    "Risposta teorica consultata per rappresentare la posizione degli autori sulle finalità e sull'operazionalizzazione della teoria; non è una conferma indipendente della sua struttura."
                            ),
                            new GuideReference(
                                    "The Self-Reflection and Insight Scale — Grant, Franklin e Langford",
                                    "https://doi.org/10.2224/sbp.2002.30.8.821",
                                    "Studio originario consultato per distinguere autoriflessione e insight nel processo di autoregolazione; la scala e i suoi item non sono stati copiati né adattati."
                            ),
                            new GuideReference(
                                    "The Self-Reflection and Insight Scale — Italian Version — Di Fabio e Svicher",
                                    "https://doi.org/10.14605/CS1532206",
                                    "Primo studio italiano consultato per la distinzione tra riflessione e insight; i 112 studenti toscani e il disegno esplorativo limitano la trasferibilità."
                            ),
                            new GuideReference(
                                    "The Introspection Illusion — Pronin",
                                    "https://doi.org/10.1016/S0065-2601(08)00401-2",
                                    "Revisione teorica consultata per i limiti dell'accesso introspettivo alle cause di giudizi e comportamenti; non implica che ogni introspezione sia errata o inutile."
                            ),
                            new GuideReference(
                                    "Investigating interoceptive accuracy and awareness — Calì e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/26379571/",
                                    "Studio italiano consultato per distinguere consapevolezza corporea autoriferita e accuratezza a un compito; il campione studentesco prevalentemente femminile non è rappresentativo."
                            ),
                            new GuideReference(
                                    "Psychometric validation of the Italian Emotional Style Questionnaire — Malandrone e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/36459526/",
                                    "Validazione italiana consultata per contestualizzare la self-awareness come componente di un altro modello emotivo; struttura e risultati non sono trasferiti al test dell'app."
                            )
                    )
            ),
            new InformationGuide(
                    "resilienza-psicologica",
                    "resilienza-psicologica",
                    "Resilienza psicologica",
                    "Resilienza psicologica: significato, risorse e limiti",
                    "Resilienza psicologica: significato e risorse | Spazio Test",
                    "Una guida alla resilienza come processo dinamico e contestuale, alle risorse personali e ambientali e ai limiti delle autovalutazioni.",
                    "La resilienza psicologica riguarda i processi attraverso cui persone e contesti affrontano difficoltà significative e mantengono o recuperano un adattamento possibile. Non equivale a invulnerabilità, assenza di sofferenza, rapido ritorno alla normalità o forza individuale fissa.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è la resilienza psicologica",
                                    List.of(
                                            "Le definizioni scientifiche più ricorrenti mettono insieme due elementi: l'esposizione a una difficoltà significativa e un adattamento che si sviluppa nel tempo. La resilienza non può quindi essere dedotta da una risposta isolata né osservata senza considerare che cosa la persona ha incontrato e quali esiti o funzioni sono in gioco.",
                                            "Le revisioni la descrivono come un fenomeno dinamico al quale contribuiscono processi biologici, psicologici, sociali e culturali. Parlare di processo aiuta a evitare l'idea di una dote immutabile posseduta o assente una volta per tutte."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Risorsa, processo ed esito non sono la stessa cosa",
                                    List.of(
                                            "Una risorsa è qualcosa che può sostenere l'adattamento, come una relazione affidabile, un servizio accessibile, una strategia flessibile o condizioni materiali sufficienti. Il processo riguarda il modo in cui risorse, richieste e azioni interagiscono; l'esito riguarda ciò che viene mantenuto o recuperato in un determinato ambito e momento.",
                                            "Un questionario autoriferito può descrivere la frequenza percepita di alcune azioni o risorse, ma non osserva da solo il processo completo né stabilisce se l'esito sia positivo. Per questo le barre del test non sono percentuali di resilienza e non predicono risposte future."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "La resilienza non dipende soltanto dalla persona",
                                    List.of(
                                            "Natura, intensità e durata delle difficoltà cambiano il carico da affrontare. Anche salute, sicurezza, reddito, abitazione, discriminazioni, responsabilità di cura, qualità delle relazioni e accesso ai servizi possono aprire o chiudere possibilità concrete.",
                                            "Includere le risorse relazionali e contestuali evita di attribuire all'individuo la responsabilità di condizioni che non controlla. La stessa persona può mostrare adattamenti diversi tra momenti e ambiti perché cambiano richieste, supporti e margine d'azione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Misurazione",
                                    "Misure diverse raccontano aspetti diversi",
                                    List.of(
                                            "Una revisione metodologica delle scale di resilienza ha rilevato differenze importanti nella definizione e nei contenuti misurati, senza individuare un unico standard valido per ogni popolazione e uso. Alcuni strumenti privilegiano risorse personali, altri includono famiglia, supporto sociale o adattamento osservato.",
                                            "Studi italiani su scale esistenti hanno trovato strutture che distinguono risorse personali e contestuali o fattori parzialmente diversi. Questi risultati aiutano a progettare con prudenza, ma non validano le 24 domande originali di Spazio Test e non autorizzano a trasferire norme o soglie."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Quattro prospettive per l'auto-osservazione",
                                    List.of(
                                            "Le quattro aree organizzano comportamenti osservabili riferiti negli ultimi sei mesi. Sono una scelta editoriale informata dalla letteratura, non sottoscale validate né tappe obbligatorie di un unico percorso."
                                    ),
                                    List.of(
                                            "Recupero e regolazione dopo la difficoltà: riconoscere bisogni immediati, regolare il ritmo, concedersi tempo e riprendere gradualmente attività.",
                                            "Adattamento e revisione delle strategie: distinguere margini d'azione, suddividere problemi, modificare piani e apprendere dai tentativi.",
                                            "Accesso alle risorse relazionali e contestuali: individuare, chiedere, accettare e usare persone, informazioni o servizi pertinenti.",
                                            "Continuità personale e orientamento: mantenere o ricostruire attività significative, rivedere obiettivi e riconoscere passi compiuti."
                                    )
                            ),
                            new GuideSection(
                                    "Falsi miti",
                                    "Soffrire o chiedere aiuto non significa non essere resilienti",
                                    List.of(
                                            "La resilienza non richiede di restare calmi, produttivi o ottimisti durante ogni difficoltà. Paura, tristezza, rabbia, stanchezza e bisogno di una pausa possono coesistere con processi di adattamento; chiedere aiuto può esserne una parte, non il contrario.",
                                            "Non ogni avversità produce crescita e nessuno è tenuto a trovare un significato positivo in ciò che è accaduto. Protezione, riposo, cambiamento di obiettivo o uscita da una situazione dannosa possono essere risposte appropriate anche quando non assomigliano al ritorno rapido a una condizione precedente."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Auto-osservazione",
                                    "Osservare carico, azioni, supporti ed esiti",
                                    List.of(
                                            "Per comprendere un episodio può essere utile annotare separatamente la difficoltà, il carico percepito, le azioni tentate, i supporti disponibili e ciò che è cambiato nel tempo. Questa distinzione riduce il rischio di attribuire ogni esito alla sola volontà personale.",
                                            "Confrontare contesti diversi può mostrare dove una risorsa era accessibile e dove mancavano sicurezza, tempo o aiuti adeguati. È un esercizio descrittivo, non un trattamento né una tecnica che garantisce di diventare più resilienti."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esempio guidato",
                                    "Una difficoltà di cura: distinguere impegno e condizioni",
                                    List.of(
                                            "Immagina alcune settimane in cui devi assistere una persona vicina mentre gli orari di lavoro cambiano. Ridurre temporaneamente un'attività può essere una scelta di adattamento, non la prova di una minore resilienza. Se un familiare può aiutare o un servizio è accessibile, cambia il margine d'azione: l'esito non dipende soltanto dal tuo impegno.",
                                            "Per leggere l'episodio, confronta ciò che era richiesto, le opzioni realmente disponibili e ciò che è cambiato nel tempo. Riprendere tutto subito, rallentare e chiedere sostegno non sono gradini di una scala personale; la loro utilità dipende dal carico e dalla sicurezza del contesto. Questo confronto non valuta la tua capacità futura."
                                    ),
                                    List.of(
                                            "Quale richiesta concreta assorbiva tempo o energie, e quali attività potevano attendere?",
                                            "Quali aiuti erano disponibili, quali mancavano e quali potevi usare senza aumentare il carico?",
                                            "Se vuoi fare un passo pratico, annota un bisogno circoscritto da comunicare a una persona o a un servizio pertinente; non usarlo come prova di resilienza."
                                    )
                            ),
                            new GuideSection(
                                    "Supporto e limiti",
                                    "Quando il questionario non basta",
                                    List.of(
                                            "Se una difficoltà, una perdita o una condizione prolungata causa disagio persistente o interferisce con sonno, lavoro, relazioni, cura di te o attività quotidiane, puoi parlarne con uno psicologo, psicoterapeuta, medico o altro professionista qualificato. In caso di pericolo immediato per te o per altre persone, contatta il 112 o i servizi di emergenza.",
                                            "Il questionario non è validato e non misura diagnosi, esiti, efficacia delle strategie o capacità futura. Se negli ultimi sei mesi non hai incontrato difficoltà significative o hai avuto poche occasioni pertinenti, il risultato ha un significato molto limitato; le soglie e le quattro aree restano scelte editoriali."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato descrive la frequenza riferita di alcuni comportamenti di recupero, adattamento, accesso ai supporti e continuità davanti a difficoltà recenti. Non misura una forza personale fissa, non osserva il processo completo né gli esiti e non predice il futuro.",
                    "La guida legge un episodio difficile distinguendo carico, azioni tentate, sostegni disponibili e cambiamenti nel tempo. Così le risorse riferite restano legate alle opportunità del contesto e non diventano una qualità personale certificata o una previsione dell'esito.",
                    List.of(
                            new GuideReference(
                                    "Psychological Resilience: A Review and Critique — Fletcher e Sarkar",
                                    "https://doi.org/10.1027/1016-9040/a000124",
                                    "Revisione critica consultata per la ricorrenza di avversità e adattamento nelle definizioni e per la natura dinamica del costrutto; non stabilisce una definizione o una misura universale."
                            ),
                            new GuideReference(
                                    "Resilience definitions, theory, and challenges — Southwick e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/25317257/",
                                    "Sintesi interdisciplinare consultata per distinguere resilienza come tratto, processo ed esito e includere livelli biologici, psicologici, sociali e culturali; non valida il test dell'app."
                            ),
                            new GuideReference(
                                    "The resilience framework as a strategy to combat stress-related disorders — Kalisch e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/31024125/",
                                    "Cornice teorica consultata per considerare la resilienza come mantenimento dinamico della salute mentale sotto stress; il modello non viene trasformato in soglie individuali."
                            ),
                            new GuideReference(
                                    "A methodological review of resilience measurement scales — Windle e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/21294858/",
                                    "Revisione metodologica consultata per eterogeneità delle definizioni, qualità variabile delle scale e assenza di un unico gold standard; non autorizza confronti normativi."
                            ),
                            new GuideReference(
                                    "The Resilience Scale for Adults in Italy — Bonfiglio e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/27031088/",
                                    "Validazione italiana della RSA consultata per l'inclusione di risorse individuali, familiari e sociali; campioni clinico e non clinico e strumento differente non validano gli item dell'app."
                            ),
                            new GuideReference(
                                    "A brief version of the Resilience Scale for Adults in an Italian university sample — Rossi e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/34927625/",
                                    "Studio italiano su 500 studenti universitari consultato per la distinzione tra risorse personali e contestuali; popolazione e misura limitano la trasferibilità agli adulti in generale."
                            ),
                            new GuideReference(
                                    "Italian version of the 14-item Resilience Scale — Cuoco e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/34850301/",
                                    "Studio italiano su 300 volontari adulti consultato per la struttura di una diversa scala di resilienza; i due fattori osservati e i punteggi non sono trasferiti al questionario originale."
                            ),
                            new GuideReference(
                                    "Intervention studies to foster resilience: a systematic review and proposal — Chmitorz e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/29167029/",
                                    "Revisione sistematica di 43 studi randomizzati consultata per i limiti delle evidenze sugli interventi e la necessità di misure coerenti; non sostiene promesse di efficacia individuale."
                            )
                    )
            ),
            new InformationGuide(
                    "gelosia-partner",
                    "gelosia-partner",
                    "Gelosia nella relazione",
                    "Gelosia verso il partner: emozioni, verifiche e confini",
                    "Gelosia verso il partner: significato e confini | Spazio Test",
                    "Una guida alla gelosia nella relazione, alle sue componenti cognitive, emotive e comportamentali e al confine tra vissuto, verifica e controllo.",
                    "La gelosia verso il partner può comprendere interpretazioni, emozioni e azioni davanti a una minaccia percepita alla relazione. La minaccia può essere reale, possibile o immaginata: riconoscere il vissuto non permette di stabilire i fatti e non rende accettabile limitare l'autonomia dell'altra persona.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è la gelosia romantica",
                                    List.of(
                                            "La ricerca descrive la gelosia romantica come una risposta complessa a una minaccia percepita verso una relazione importante. Può coinvolgere l'idea che il partner sia interessato a un'altra persona, emozioni come paura, rabbia o insicurezza e azioni rivolte a ottenere informazioni o proteggere il legame.",
                                            "La parola “percepita” non significa necessariamente falsa: una preoccupazione può nascere da un cambiamento ambiguo, da una violazione reale degli accordi o da esperienze precedenti. Un questionario sulle reazioni della persona non può decidere quale di queste spiegazioni corrisponda ai fatti."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Gelosia, invidia e paura dell'abbandono non coincidono",
                                    List.of(
                                            "La gelosia riguarda una relazione percepita come minacciata dalla possibile presenza di un'altra persona. L'invidia riguarda invece qualcosa che un'altra persona possiede o rappresenta; confronto e invidia possono accompagnare la gelosia, ma non sono lo stesso processo.",
                                            "Anche paura dell'abbandono, attaccamento, dipendenza affettiva, fiducia e autostima possono associarsi alle risposte senza essere equivalenti. Le associazioni osservate nei gruppi non identificano la causa della gelosia nel singolo caso e non permettono di descrivere uno stile o una condizione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Componenti",
                                    "Pensieri, emozioni e comportamenti possono seguire andamenti diversi",
                                    List.of(
                                            "La Multidimensional Jealousy Scale ha organizzato la gelosia in componenti cognitive, emotive e comportamentali. Una validazione italiana del 2022 su 2.928 adulti ha sostenuto una forma breve a tre fattori e l'invarianza di misura per genere, usando formulazioni non limitate alle sole coppie eterosessuali.",
                                            "Questa evidenza riguarda uno strumento diverso: non rende le tre componenti categorie cliniche e non valida Spazio Test. Una persona può riferire una forte reazione emotiva senza controllare il partner, oppure verificare spesso pur descrivendo emozioni meno frequenti."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree",
                                    "Perché il questionario mostra quattro prospettive",
                                    List.of(
                                            "L'app divide la componente comportamentale in rassicurazione/verifica e controllo/interferenza. La separazione serve a rendere visibili consenso, autonomia e impatto, ma è una scelta editoriale originale: non dimostra un quarto fattore e dovrà essere confrontata empiricamente con la struttura tridimensionale."
                                    ),
                                    List.of(
                                            "Interpretazioni e preoccupazione: significati attribuiti a cambiamenti, segnali, informazioni mancanti e possibili rivali.",
                                            "Reazioni emotive: agitazione, insicurezza, rabbia, esclusione, paura della perdita e tempo per calmarsi.",
                                            "Rassicurazione e verifica: domande, conferme, segnali online, ritorno sugli episodi e confronto delle informazioni.",
                                            "Controllo e interferenza: richieste sulle frequentazioni o sulla posizione, monitoraggio e conseguenze sulle attività quotidiane."
                                    )
                            ),
                            new GuideSection(
                                    "Fatti e accordi",
                                    "Una preoccupazione non dimostra né esclude un problema reale",
                                    List.of(
                                            "Per comprendere una situazione occorre conoscere gli accordi effettivi della relazione, ciò che è stato osservato, le spiegazioni disponibili e la storia del rapporto. Monogamia, non monogamia consensuale e altre configurazioni possono avere confini differenti: non è la forma della relazione a determinare da sola fiducia o rispetto.",
                                            "Ridurre ogni dubbio a insicurezza personale può ignorare una violazione concreta; trattare ogni ambiguità come prova può invece rendere certe interpretazioni non verificate. Il test misura soltanto frequenze autoriferite e non valuta il partner, la verità dei fatti o la compatibilità degli accordi."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Autonomia e consenso",
                                    "Provare gelosia non autorizza il controllo",
                                    List.of(
                                            "Emozione e azione non coincidono. Chiedere chiarimenti in una conversazione condivisa è diverso dall'accedere senza consenso a dispositivi o account, localizzare o seguire una persona, imporre dove possa andare o chi possa frequentare, minacciare, umiliare o costringere.",
                                            "L'Organizzazione Mondiale della Sanità include isolamento, monitoraggio degli spostamenti e restrizioni delle risorse tra i comportamenti di controllo rilevanti nella violenza di coppia. La gelosia non ne costituisce una giustificazione e il livello del test non sostituisce una valutazione specifica della sicurezza."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Auto-osservazione",
                                    "Separare evento, interpretazione, emozione, azione ed effetto",
                                    List.of(
                                            "Per esaminare un episodio può essere utile annotare cinque passaggi: il fatto osservabile, ciò che hai interpretato, l'emozione percepita, l'azione compiuta e l'effetto su entrambi. La separazione non decide chi abbia ragione, ma rende più chiaro dove mancano informazioni e dove esiste una possibilità di scelta.",
                                            "Puoi inoltre chiederti se una conversazione ha prodotto informazioni nuove, se il dubbio ritorna invariato e se l'azione rispetta consenso e autonomia. È uno spunto descrittivo, non una tecnica che garantisce fiducia, fedeltà o sicurezza e non va usato per affrontare insieme una persona quando temi una reazione violenta."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esempio guidato",
                                    "Un messaggio senza risposta: dal dubbio alla scelta",
                                    List.of(
                                            "Immagina di avere scritto al partner e di non ricevere risposta per alcune ore. Il fatto osservato è il tempo trascorso; “mi nasconde qualcosa” è un'interpretazione possibile, non una verifica. Puoi provare agitazione senza sapere ancora perché l'altra persona non risponda.",
                                            "Un chiarimento concordato può riguardare tempi e aspettative di comunicazione. Accedere all'account dell'altra persona o seguirne gli spostamenti senza consenso è invece un comportamento di controllo: il dubbio non lo autorizza. Se temi una reazione violenta, non usare questo schema per avviare un confronto diretto."
                                    ),
                                    List.of(
                                            "Quale accordo concreto sulla comunicazione esisteva prima dell'episodio, e quali informazioni mancano?",
                                            "Che cosa hai fatto dopo il dubbio? La scelta ha rispettato autonomia e consenso?",
                                            "Per un episodio successivo, annota soltanto fatto, interpretazione, emozione e azione: il confronto fra episodi può chiarire un andamento, senza dimostrare fedeltà o intenzioni."
                                    )
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Quando serve un aiuto diverso dal questionario",
                                    List.of(
                                            "Se pensieri o emozioni sono persistenti, interferiscono con la vita quotidiana o il ciclo di verifica e conflitto è difficile da interrompere, puoi parlarne con uno psicologo, psicoterapeuta, medico o altro professionista qualificato. Se temi di poter agire in modo intimidatorio, coercitivo o aggressivo, interrompi l'escalation, crea distanza immediata quando possibile e cerca un supporto competente.",
                                            "In caso di pericolo immediato per te o altre persone, contatta il 112. Per aiuto o anche solo consiglio su violenza e stalking, il 1522 è un servizio pubblico gratuito attivo 24 ore su 24; non è un numero di emergenza. Le 24 domande, le quattro aree e le soglie di Spazio Test sono originali e non validate e non accertano infedeltà, violenza o sicurezza."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato descrive la frequenza riferita di interpretazioni, reazioni emotive, verifiche e interferenza verso il partner attuale. Non stabilisce se i sospetti siano fondati, non accerta infedeltà e non classifica gelosia, violenza o sicurezza.",
                    "La guida separa ciò che è accaduto dall'interpretazione, dall'emozione e dalla risposta scelta, distinguendo la ricerca di chiarimenti dal controllo. Tiene presenti gli accordi effettivi e il consenso senza presumere infedeltà né ridurre ogni preoccupazione a insicurezza personale.",
                    List.of(
                            new GuideReference(
                                    "Validation study of the Italian brief Multidimensional Jealousy Scale — Diotaiuti e colleghi",
                                    "https://doi.org/10.3389/fpsyg.2022.1013584",
                                    "Validazione italiana su 2.928 adulti consultata per la struttura cognitiva, emotiva e comportamentale e l'invarianza per genere; campionamento e strumento diversi non validano l'app."
                            ),
                            new GuideReference(
                                    "The romantic jealousy as multidimensional construct — Tani e Ponti",
                                    "https://doi.org/10.2174/1874350101609010111",
                                    "Primo adattamento italiano breve consultato per la multidimensionalità; il campione di 361 persone, il reclutamento e la scala differente limitano la trasferibilità."
                            ),
                            new GuideReference(
                                    "Multidimensional Jealousy — Pfeiffer e Wong",
                                    "https://doi.org/10.1177/026540758900600203",
                                    "Studio originario consultato per distinguere componenti cognitive, emotive e comportamentali; nessun item è stato copiato e la struttura non dimostra categorie cliniche."
                            ),
                            new GuideReference(
                                    "A systematic review of romantic jealousy in relationships — Martínez-León e colleghi",
                                    "https://doi.org/10.4067/S0718-48082017000200203",
                                    "Revisione consultata per fattori personali, interpersonali e socioculturali; studi soprattutto ex post facto e universitari e ricerca limitata ai titoli riducono la generalizzabilità."
                            ),
                            new GuideReference(
                                    "Measuring jealousy in intimate relationships — Mancini e colleghi",
                                    "https://doi.org/10.1007/s12144-025-08635-9",
                                    "Revisione sistematica recente consultata per eterogeneità degli strumenti, copertura e qualità psicometrica; non individua una misura universale né valida il questionario originale."
                            ),
                            new GuideReference(
                                    "Infidelity, romantic jealousy and intimate partner violence — Pichon e colleghi",
                                    "https://doi.org/10.3390/ijerph17165682",
                                    "Revisione mixed-methods di 51 studi consultata per distinguere infedeltà reale, sospetta e accusata e per l'associazione con violenza; non consente causalità o previsione individuale."
                            ),
                            new GuideReference(
                                    "Understanding and addressing intimate partner violence — WHO",
                                    "https://www.who.int/publications/i/item/WHO-RHR-12.36",
                                    "Fonte istituzionale consultata per distinguere isolamento, monitoraggio e restrizioni come comportamenti di controllo; non è una scala di gelosia né classifica il singolo episodio."
                            ),
                            new GuideReference(
                                    "1522 — Numero antiviolenza e antistalking",
                                    "https://www.pariopportunita.gov.it/it/numeri-utili/1522-numero-antiviolenza-e-antistalking/",
                                    "Pagina ufficiale italiana consultata per destinazione, gratuità e disponibilità continuativa del servizio; il 1522 offre aiuto e consiglio ma non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "soddisfazione-vita",
                    "soddisfazione-vita",
                    "Soddisfazione di vita",
                    "Soddisfazione di vita: giudizio personale, contesto e limiti",
                    "Soddisfazione di vita: significato e misura | Spazio Test",
                    "Una guida alla soddisfazione per la propria vita, alla distinzione da felicità e salute mentale e ai limiti delle misure autoriferite.",
                    "La soddisfazione di vita è una valutazione riflessiva e soggettiva della propria vita. Dipende dai criteri che la persona considera pertinenti e dalle condizioni concrete, e non coincide con un'emozione momentanea, con l'assenza di difficoltà o con una diagnosi di salute mentale.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cos'è la soddisfazione di vita",
                                    List.of(
                                            "Nella ricerca sul benessere soggettivo, la soddisfazione di vita indica il giudizio cognitivo che una persona formula sulla propria vita nel complesso. È un'autovalutazione: non richiede che un osservatore esterno stabilisca quale vita dovrebbe essere considerata soddisfacente.",
                                            "Il giudizio può tenere conto della situazione attuale, del percorso e di criteri personali. Non è però una fotografia completa di salute, relazioni, condizioni materiali o funzionamento e non permette, da solo, di spiegare perché una persona risponda in un certo modo."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Soddisfazione, felicità e salute mentale non coincidono",
                                    List.of(
                                            "L'OECD distingue la valutazione della vita dagli affetti, cioè dalle emozioni piacevoli o spiacevoli vissute in un certo momento, e dall'eudaimonia, che riguarda significato, scopo e funzionamento percepito. Queste componenti possono associarsi ma non sono intercambiabili.",
                                            "Una persona può valutare positivamente la propria vita e attraversare dolore, stress o un problema circoscritto; può anche provare emozioni piacevoli e restare insoddisfatta della direzione complessiva. Un risultato basso non diagnostica depressione e uno alto non dimostra salute mentale o assenza di bisogno."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Criteri e contesto",
                                    "Il giudizio è personale, ma non nasce nel vuoto",
                                    List.of(
                                            "Le persone possono confrontare la propria vita con criteri che ritengono appropriati: priorità, aspettative, esperienze precedenti o condizioni desiderate. Questi criteri non sono sempre espliciti e possono cambiare con età, cultura, eventi e nuove informazioni.",
                                            "Salute, dolore, lutto, relazioni, reddito, abitazione, lavoro, discriminazione, cura di altre persone, sicurezza e accesso ai servizi incidono sulle possibilità concrete. Invitare semplicemente a essere più positivi o grati può oscurare difficoltà reali e attribuire all'individuo responsabilità che appartengono anche al contesto."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Globale e specifico",
                                    "La vita nel complesso non è la somma automatica dei suoi ambiti",
                                    List.of(
                                            "ISTAT rileva sia la soddisfazione per la vita nel complesso sia giudizi su relazioni, salute, tempo libero, lavoro e situazione economica. Le valutazioni dei singoli ambiti possono contribuire al bilancio generale, ma il peso assegnato a ciascuno varia tra persone e periodi.",
                                            "Un'area difficile può avere un impatto importante senza cancellare tutto ciò che funziona; allo stesso modo, un ambito soddisfacente non rende irrilevanti gli altri. Il questionario non calcola un indice oggettivo dei domini e non decide quali parti della vita dovrebbero contare di più."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree del questionario",
                                    "Perché Spazio Test mostra otto ambiti",
                                    List.of(
                                            "ISTAT rileva separatamente famiglia, amicizie, salute, tempo libero, lavoro ed economia; il modulo OECD aggiunge tenore di vita, realizzazione, sicurezza, comunità, futuro e ambiente. Spazio Test sintetizza queste cornici in otto ambiti per rendere la restituzione più specifica.",
                                            "La separazione tra vita affettiva, famiglia e amicizie e l'accorpamento di alcuni temi sono decisioni editoriali. Gli ambiti non sono fattori confermati, non hanno necessariamente la stessa importanza personale e la loro media non equivale a SWLS, WHOQOL-BREF, PWI o statistiche ufficiali."
                                    ),
                                    List.of(
                                            "Lavoro, studio e attività principale; condizioni economiche e materiali.",
                                            "Vita affettiva e intima; relazioni familiari; amicizie e appartenenza sociale.",
                                            "Salute fisica ed energia; tempo personale, riposo ed equilibrio con lo stress.",
                                            "Realizzazione, direzione e possibilità future."
                                    )
                            ),
                            new GuideSection(
                                    "Come si misura",
                                    "Il test chiede un grado di soddisfazione, non una frequenza",
                                    List.of(
                                            "OECD e ISTAT chiedono generalmente quanto una persona sia soddisfatta della propria vita su una scala da 0 a 10; la SWLS usa più affermazioni valutative con un proprio formato. Queste misure non sono convertibili nella barra di Spazio Test.",
                                            "La versione 2 dell'app usa cinque categorie da Per nulla soddisfatto/a a Pienamente soddisfatto/a e chiede di considerare gli ultimi tre mesi. La barra è soltanto la trasformazione lineare di queste risposte: non è una percentuale di soddisfazione, un percentile o un confronto con la popolazione italiana."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Auto-osservazione",
                                    "Separare giudizio, criterio, contesto e cambiamento",
                                    List.of(
                                            "Per approfondire una risposta puoi annotare quale giudizio hai formulato, quale criterio stavi usando, quali condizioni concrete erano presenti e se qualcosa è cambiato nel periodo considerato. Questo aiuta a distinguere un bilancio globale da una difficoltà specifica senza imporre una lettura positiva.",
                                            "Può essere utile osservare anche ciò che vorresti proteggere, modificare o discutere con qualcuno. È uno spunto descrittivo: non garantisce un aumento della soddisfazione e non sostituisce interventi su salute, sicurezza, relazioni o condizioni materiali."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esempio guidato",
                                    "Un ambito che pesa senza cancellare gli altri",
                                    List.of(
                                            "Immagina di apprezzare le relazioni con gli amici e, nello stesso periodo, di sentirti poco soddisfatto/a della situazione economica dopo alcune spese impreviste. I due giudizi possono coesistere. La soddisfazione per la vita nel complesso è un'altra domanda: non si ottiene sommando automaticamente queste due risposte.",
                                            "Il confronto utile riguarda anche il criterio: per te conta di più la stabilità delle spese, il margine per scegliere o la possibilità di chiedere aiuto? Le condizioni concrete possono limitare le possibilità, senza che un giudizio poco soddisfatto sia un errore da correggere. Le otto aree dell'app non stabiliscono quali priorità dovresti avere."
                                    ),
                                    List.of(
                                            "Quale ambito stai valutando e quale criterio personale stai usando oggi?",
                                            "Che cosa è cambiato negli ultimi tre mesi: la condizione concreta, il criterio o entrambi?",
                                            "Se desideri parlarne, scegli un bisogno specifico da portare a una persona o a un servizio adatto; non trasformare la barra in un obiettivo numerico."
                                    )
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Quando il questionario non basta",
                                    List.of(
                                            "Se insoddisfazione o sofferenza persistono, interferiscono con la vita quotidiana oppure si accompagnano a cambiamenti importanti di sonno, energia, interesse o funzionamento, puoi parlarne con uno psicologo, psicoterapeuta, medico o altro professionista qualificato. Il livello del test non determina da solo la necessità di aiuto.",
                                            "In presenza di pensieri di farti del male, intenzione suicidaria o pericolo immediato, contatta subito il 112 o recati al pronto soccorso. Le 32 domande, la scala di soddisfazione, gli otto ambiti e le soglie di Spazio Test sono originali e non validati e non valutano rischio o sicurezza."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato descrive il grado di soddisfazione riferito in otto ambiti negli ultimi tre mesi. Non è SWLS, WHOQOL-BREF, PWI o una rilevazione ufficiale e non misura felicità, salute mentale, qualità di vita oggettiva o sicurezza.",
                    "La guida separa il giudizio complessivo sulla vita dalla soddisfazione per singoli ambiti e invita a esplicitare quali criteri personali contano oggi. Gli otto ambiti aiutano a localizzare ciò che pesa nel racconto, senza sommarli in una misura ufficiale di felicità o benessere.",
                    List.of(
                            new GuideReference(
                                    "La Satisfaction With Life Scale: un contributo alla validazione italiana con lavoratori adulti — Di Fabio e Palazzeschi",
                                    "https://flore.unifi.it/handle/2158/656647",
                                    "Studio su 676 lavoratori italiani consultato per distinguere soddisfazione globale e profilo per domini; campione, item, scala e punteggi differenti non validano gli otto ambiti dell'app."
                            ),
                            new GuideReference(
                                    "La soddisfazione dei cittadini per le condizioni di vita — Anno 2024 — ISTAT",
                                    "https://www.istat.it/comunicato-stampa/soddisfazione-dei-cittadini-anno-2024/",
                                    "Fonte statistica ufficiale italiana consultata per distinguere valutazione complessiva e ambiti specifici; scala 0–10, soglie e stime di popolazione non sono trasferite."
                            ),
                            new GuideReference(
                                    "The Satisfaction With Life Scale — Diener e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/16367493/",
                                    "Studio fondativo consultato per la definizione della soddisfazione globale come componente cognitiva distinta da affetti e solitudine; nessun item è stato copiato."
                            ),
                            new GuideReference(
                                    "OECD Guidelines on Measuring Subjective Well-being — 2025 Update",
                                    "https://www.oecd.org/en/publications/oecd-guidelines-on-measuring-subjective-well-being-2025-update_9203632a-en/full-report/measuring-subjective-well-being_b4b53f27.html",
                                    "Linee guida consultate per distinguere valutazione della vita, affetti, eudaimonia e benessere oggettivo; non sostengono le aree, i pesi o le soglie originali dell'app."
                            ),
                            new GuideReference(
                                    "Core and extended survey modules — OECD Guidelines 2025",
                                    "https://www.oecd.org/en/publications/oecd-guidelines-on-measuring-subjective-well-being-2025-update_9203632a-en/full-report/core-and-extended-survey-modules_37f842ef.html",
                                    "Modulo metodologico consultato per tenore di vita, salute, realizzazione, relazioni, sicurezza, comunità, futuro, tempo, ambiente e lavoro; le domande 0–10 non sono copiate o convertite."
                            ),
                            new GuideReference(
                                    "Validazione italiana del WHOQOL-BREF — De Girolamo e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/10859875/",
                                    "Studio italiano consultato per la distinzione tra domini fisico, psicologico, sociale e ambientale; qualità di vita, campione sanitario e strumento non validano il profilo dell'app."
                            ),
                            new GuideReference(
                                    "Review of the Satisfaction With Life Scale — Pavot e Diener",
                                    "https://doi.org/10.1037/1040-3590.5.2.164",
                                    "Revisione consultata per il ruolo dei criteri personali nel giudizio riflessivo e per i limiti della misura; non definisce gli otto ambiti editoriali."
                            ),
                            new GuideReference(
                                    "Measurement invariance of the Satisfaction with Life Scale — Emerson e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/28324322/",
                                    "Revisione di 27 studi consultata per la cautela nei confronti tra culture ed età; riguarda la SWLS e non consente inferenze normative individuali nell'app."
                            ),
                            new GuideReference(
                                    "Life satisfaction around the world — Jebb e colleghi",
                                    "https://doi.org/10.1371/journal.pone.0313107",
                                    "Studio recente in 65 nazioni e 40 lingue consultato per la trasferibilità culturale della misura; campioni e strumento differenti non validano questo questionario."
                            )
                    )
            ),
            new InformationGuide(
                    "ptsd-adulti",
                    "ptsd-adulti",
                    "Disturbo da stress post-traumatico",
                    "Disturbo da stress post-traumatico nell'adulto: esperienze, valutazione e supporto",
                    "Disturbo da stress post-traumatico nell'adulto | Spazio Test",
                    "Una guida prudente a evento potenzialmente traumatico, quattro famiglie di esperienze, valutazione professionale, supporto e limiti dei test online.",
                    "Il disturbo da stress post-traumatico può comparire dopo specifiche forme di esposizione a eventi traumatici. È possibile che emergano alcuni sintomi come reazioni a traumi ed eventi minacciosi, ma questi non equivalgono automaticamente a PTSD. È richiesta una valutazione complessiva che includa tipologia del trauma, esposizione, andamento, durata, interferenza con la routine, sicurezza e altre spiegazioni.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Evento, reazione e PTSD non sono la stessa cosa",
                                    List.of(
                                            "Molte persone attraversano ricordi disturbanti, allerta, difficoltà del sonno o bisogno di evitare alcuni richiami dopo eventi molto minacciosi. Secondo l'OMS, la maggior parte delle persone esposte a eventi potenzialmente traumatici non sviluppa PTSD; la presenza di una singola esperienza non permette quindi una conclusione diagnostica.",
                                            "Il significato delle reazioni dipende anche dal tipo di esposizione, dal tempo trascorso, da eventuali eventi ripetuti, dalla sicurezza attuale, dalla salute e dal sostegno disponibile. Le associazioni osservate nei gruppi non spiegano automaticamente il singolo caso."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Valutazione",
                                    "Che cosa deve considerare una valutazione del PTSD",
                                    List.of(
                                            "Una valutazione professionale verifica la natura dell'esposizione, le diverse famiglie di sintomi, la durata superiore a un mese, il disagio o l'interferenza e possibili spiegazioni alternative. Considera inoltre decorso, condizioni concomitanti, dissociazione, sostanze, farmaci, salute fisica e situazione di sicurezza.",
                                            "Un questionario online non può accertare da solo che l'evento scelto soddisfi i criteri di esposizione, collegare causalmente ogni esperienza a quell'evento o distinguere PTSD da altre condizioni. Anche un risultato contenuto non esclude un episodio intenso, interferenza significativa o bisogno di supporto."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esperienze possibili",
                                    "Quattro famiglie usate per orientare il colloquio clinico",
                                    List.of(
                                            "Le descrizioni diagnostiche raggruppano molte esperienze in intrusioni, evitamento, cambiamenti nei pensieri e nell'umore, attivazione e reattività. Questa suddivisione aiuta a organizzare le informazioni, ma non significa che ogni persona presenti lo stesso profilo o che i gruppi abbiano tutti lo stesso peso."
                                    ),
                                    List.of(
                                            "Intrusioni: ricordi involontari, sogni, sensazione di rivivere e reazioni emotive o fisiche ai richiami.",
                                            "Evitamento: tentativi di allontanare pensieri ed emozioni o di evitare persone, attività, luoghi e conversazioni associate.",
                                            "Pensieri e umore: cambiamenti nel modo di valutare sé, mondo ed evento, interesse, vicinanza e accesso a emozioni piacevoli.",
                                            "Attivazione e reattività: allerta, spavento, irritabilità, rabbia e difficoltà di concentrazione o sonno."
                                    )
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Esperienze simili possono avere spiegazioni diverse",
                                    List.of(
                                            "Nelle prime settimane dopo l'evento si considerano anche reazioni acute. PTSD complesso e presentazioni dissociative richiedono valutazioni specifiche; depressione, ansia, lutto, dolore, insonnia, sostanze, lesioni cerebrali e condizioni mediche possono produrre esperienze sovrapposte.",
                                            "Per questo non basta sommare frequenze. Servono storia, sequenza temporale, interferenza e osservazione delle alternative, evitando di interpretare colpa, memoria, rabbia o distanza relazionale come prove isolate di una condizione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Sicurezza attuale",
                                    "Quando allerta ed evitamento possono essere protettivi",
                                    List.of(
                                            "Se una minaccia, una violenza o uno stalking sono ancora presenti, controllare l'ambiente o evitare una situazione può avere una funzione di sicurezza. In questi casi la priorità non è ridurre automaticamente allerta o evitamento, ma valutare il pericolo e costruire supporto senza affrontare la persona o la situazione sulla base di un test.",
                                            "Il questionario non classifica violenza o pericolosità. In caso di pericolo immediato, pensieri di farti del male o di fare del male a qualcuno, o impossibilità di mantenerti al sicuro, contatta il 112 o recati al pronto soccorso; per aiuto e consiglio su violenza e stalking è disponibile il servizio pubblico gratuito 1522, che non sostituisce il 112 nelle emergenze."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aree del questionario",
                                    "Perché Spazio Test mostra quattro aree",
                                    List.of(
                                            "Le quattro aree riprendono un'organizzazione teorica dei sintomi e rendono leggibile la restituzione, ma non sono state confermate per i 24 item originali. Nella validazione italiana della PCL-5 su 601 adulti, il modello DSM a quattro fattori aveva un adattamento adeguato, mentre un modello ibrido a sette fattori risultava migliore: la struttura può quindi essere più articolata.",
                                            "Spazio Test non copia la PCL-5 e assegna sei item a ciascuna area soltanto per equilibrio editoriale. Le medie non rappresentano criteri clinici equivalenti, le soglie sono descrittive e la barra non è probabilità, gravità, rischio, percentile o confronto con la popolazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Auto-osservazione",
                                    "Non è necessario raccontare o rivivere l'evento",
                                    List.of(
                                            "Per compilare il questionario basta scegliere mentalmente un riferimento: non viene richiesto di scrivere dettagli. Se una domanda aumenta troppo il disagio, puoi interrompere, guardare ciò che ti circonda, riconoscere dove ti trovi e cercare una persona o un luogo sicuro; completare il test non è necessario.",
                                            "Non usare il risultato per esporti da solo/a ai ricordi, visitare luoghi non sicuri o confrontare una persona pericolosa. La Psychological First Aid della WHO raccomanda un aiuto rispettoso e pratico senza fare pressione perché una persona racconti l'evento."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esempio guidato",
                                    "Un rumore improvviso: distinguere richiamo e sicurezza attuale",
                                    List.of(
                                            "Immagina un rumore improvviso che ti mette in allerta dopo un evento molto difficile. La reazione, da sola, non dice se in quel momento esista un pericolo né permette di stabilire un PTSD. Prima di interpretarla, conta ciò che accade qui e ora: un richiamo in un luogo sicuro e una minaccia ancora presente richiedono attenzioni diverse.",
                                            "Se c'è un pericolo attuale, cerca un luogo sicuro e aiuto immediato. Se non c'è un pericolo immediato ma leggere questa pagina aumenta il disagio, puoi fermarti senza descrivere l'evento. Puoi chiedere a una persona di fiducia o a un professionista di aiutarti a valutare i prossimi passi, anche dicendo soltanto che hai bisogno di sostegno."
                                    ),
                                    List.of(
                                            "Che cosa puoi verificare della sicurezza presente, senza ricostruire l'evento passato?",
                                            "Ti è utile interrompere ora la lettura o chiedere compagnia in un luogo sicuro?",
                                            "Se vuoi chiedere aiuto, puoi formulare una richiesta breve come: «Vorrei parlare di come sto, senza raccontare adesso i dettagli»."
                                    )
                            ),
                            new GuideSection(
                                    "Supporto",
                                    "Trattamenti e aiuto richiedono una valutazione personale",
                                    List.of(
                                            "Esistono trattamenti psicologici con evidenze per il PTSD, tra cui interventi focalizzati sul trauma svolti da professionisti formati. Una linea guida non prescrive però automaticamente il percorso adatto a una singola persona: preferenze, sicurezza, condizioni concomitanti, accessibilità e valutazione clinica contano.",
                                            "Se le esperienze persistono, causano forte disagio o interferiscono con sonno, relazioni, studio, lavoro o attività quotidiane, puoi rivolgerti a uno psicologo, psicoterapeuta, medico, psichiatra o servizio qualificato. La richiesta di aiuto non dipende dal livello ottenuto nel test."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato descrive la frequenza nell'ultimo mese di esperienze riferite a un evento scelto mentalmente. Non accerta l'esposizione, non è la PCL-5, non diagnostica il PTSD e non valuta durata complessiva, interferenza o sicurezza.",
                    "La guida distingue evento, reazione e valutazione del PTSD e spiega perché quattro famiglie di esperienze sono soltanto una traccia di auto-osservazione. Non occorre esporsi raccontando l'evento. E ricorda che la tua salute, la tua sicurezza e il supporto che ricevi non dipendono dal risultato del questionario.",
                    List.of(
                            new GuideReference(
                                    "Italian validation of the PTSD Checklist for DSM-5 — Di Tella e colleghi",
                                    "https://doi.org/10.3390/ijerph19095282",
                                    "Studio su 601 adulti italiani consultato per finestra temporale e struttura dei sintomi; il migliore adattamento del modello ibrido a sette fattori invita a non assumere universale la divisione in quattro aree."
                            ),
                            new GuideReference(
                                    "Trauma exposure and post-traumatic stress disorder in Italy — Carmassi e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/25266475/",
                                    "Indagine probabilistica italiana consultata per esposizione e contesto epidemiologico; stime di gruppo e procedura CIDI non producono inferenze sul singolo utente."
                            ),
                            new GuideReference(
                                    "Post-traumatic stress disorder — World Health Organization",
                                    "https://www.who.int/news-room/fact-sheets/detail/post-traumatic-stress-disorder",
                                    "Sintesi istituzionale consultata per esposizione, famiglie di esperienze, interferenza, varietà delle reazioni e possibilità di trattamento; i dati globali non sono norme individuali."
                            ),
                            new GuideReference(
                                    "PTSD and DSM-5 — National Center for PTSD",
                                    "https://www.ptsd.va.gov/professional/treat/essentials/dsm5_ptsd.asp",
                                    "Sintesi istituzionale consultata per esposizione, quattro cluster, durata, interferenza ed esclusioni; non sostituisce una valutazione clinica italiana."
                            ),
                            new GuideReference(
                                    "Post-traumatic stress disorder — NICE NG116",
                                    "https://www.nice.org.uk/guidance/ng116/chapter/Recommendations",
                                    "Linea guida consultata per riconoscimento, valutazione, dissociazione, contesto, sicurezza e interventi; l'organizzazione sanitaria britannica limita la trasferibilità diretta."
                            ),
                            new GuideReference(
                                    "Psychological interventions for adults with PTSD — World Health Organization",
                                    "https://www.who.int/teams/mental-health-and-substance-use/treatment-care/mental-health-gap-action-programme/evidence-centre/conditions-related-to-stress/posttraumatic-stress-disorder-%28ptsd%29--psychological-interventions---adults",
                                    "Raccomandazioni consultate per l'esistenza di interventi psicologici con evidenze; non prescrivono una tecnica al singolo utente dell'app."
                            ),
                            new GuideReference(
                                    "Psychological first aid: Guide for field workers — World Health Organization",
                                    "https://www.who.int/publications/i/item/9789241548205",
                                    "Guida consultata per un approccio rispettoso che non faccia pressione a raccontare l'evento; non è un trattamento del PTSD né una validazione del questionario."
                            ),
                            new GuideReference(
                                    "1522 — Numero antiviolenza e antistalking",
                                    "https://www.pariopportunita.gov.it/it/numeri-utili/1522-numero-antiviolenza-e-antistalking/",
                                    "Pagina ufficiale italiana consultata per destinazione, gratuità e disponibilità continuativa del servizio; il 1522 non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "stili-attaccamento",
                    "stili-attaccamento",
                    "Stili di attaccamento nelle relazioni",
                    "Stili di attaccamento nelle relazioni: due dimensioni, quattro orientamenti",
                    "Stili di attaccamento nelle relazioni | Spazio Test",
                    "Una guida ad ansia, evitamento e quattro prototipi dell'attaccamento romantico adulto, con limiti dei test online e attenzione al contesto.",
                    "Nell'adulto l'attaccamento romantico viene spesso descritto attraverso ansia ed evitamento. I noti stili sicuro, ansioso-preoccupato, evitante-distanziante e timoroso-evitante sono prototipi utili per leggere combinazioni delle due dimensioni, non identità rigide o diagnosi.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Che cosa descrive l'attaccamento romantico adulto",
                                    List.of(
                                            "La teoria dell'attaccamento studia come le persone cercano vicinanza, sostegno e sicurezza nelle relazioni significative, soprattutto quando avvertono minaccia, separazione o incertezza. Nell'età adulta queste aspettative possono riguardare partner romantici, ma non coincidono automaticamente con le classificazioni dell'attaccamento infantile.",
                                            "Un orientamento descrive tendenze in pensieri, emozioni e strategie relazionali. Non stabilisce quanto una persona sappia amare, se una coppia sia compatibile o quale partner abbia ragione in un conflitto."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le due dimensioni",
                                    "Ansia ed evitamento sono continui, non interruttori",
                                    List.of(
                                            "L'ansia di attaccamento riguarda preoccupazione per disponibilità, rifiuto o perdita e tendenza ad aumentare vigilanza, contatto o rassicurazione quando il legame sembra minacciato. L'evitamento riguarda disagio con intimità, vulnerabilità e dipendenza reciproca e tendenza a proteggersi attraverso distanza o minore condivisione.",
                                            "Entrambe variano lungo un continuum. Le validazioni italiane ECR-R ed ECR-12 hanno sostenuto questa organizzazione bifattoriale, ma riguardano strumenti diversi: non validano le 24 domande, la scala a cinque categorie o lo scoring di Spazio Test."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "I quattro orientamenti",
                                    "Quattro prototipi derivati dalle combinazioni",
                                    List.of(
                                            "Il modello a quattro prototipi combina livelli relativamente bassi o alti delle due dimensioni. La ricerca taxometrica favorisce però una lettura dimensionale: due persone collocate nello stesso quadrante possono avere valori e vissuti molto diversi, mentre una persona può trovarsi tra due prototipi."
                                    ),
                                    List.of(
                                            "Sicuro: ansia ed evitamento relativamente contenuti; maggiore agio con vicinanza e affidamento nel modello prototipico.",
                                            "Ansioso-preoccupato: ansia più espressa ed evitamento contenuto; maggiore attenzione a disponibilità, continuità e rassicurazione.",
                                            "Evitante-distanziante: ansia contenuta ed evitamento più espresso; maggiore protezione attraverso autonomia, riservatezza o distanza.",
                                            "Timoroso-evitante: ansia ed evitamento più espressi; possibile coesistenza di desiderio di vicinanza e protezione attraverso distanza."
                                    )
                            ),
                            new GuideSection(
                                    "Una distinzione importante",
                                    "Timoroso-evitante non significa automaticamente disorganizzato",
                                    List.of(
                                            "Nella divulgazione il profilo timoroso-evitante viene talvolta chiamato disorganizzato. È una semplificazione problematica: la disorganizzazione è studiata anche con procedure osservative o interviste e non può essere accertata dalla posizione alta-alta di un self-report originale.",
                                            "Spazio Test usa quindi il nome timoroso-evitante e lo presenta soltanto come prototipo adulto-romantico. Il risultato non permette di dedurre trauma, dissociazione, diagnosi o storia infantile."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Relazione e contesto",
                                    "Lo stesso modo di stare in relazione non emerge sempre allo stesso modo",
                                    List.of(
                                            "Rappresentazioni generali, orientamenti nel dominio romantico e risposte verso una persona specifica non sono identici. Studi longitudinali mostrano relativa stabilità ma anche fluttuazioni con partner, eventi, durata del legame, transizioni e momenti di stress.",
                                            "Per questo il questionario chiede di scegliere una sola relazione attuale o recente. Il risultato non deve essere esteso automaticamente ad altre relazioni e non descrive un'identità permanente."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Alternative e confini",
                                    "Il contesto reale può cambiare il significato delle risposte",
                                    List.of(
                                            "Richiedere rassicurazione può rispondere a comunicazione ambigua, separazione o indisponibilità reale. Creare distanza può essere una scelta di autonomia, una reazione a richieste eccessive oppure una protezione necessaria in un contesto non sicuro.",
                                            "Il test non misura comportamento o intenzioni del partner, qualità della relazione, tradimento, gelosia, dipendenza affettiva, disturbi di personalità o compatibilità. Nessun profilo spiega da solo un comportamento concreto."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esempio guidato",
                                    "Un ritardo nella risposta non definisce uno stile",
                                    List.of(
                                            "Immagina un messaggio importante rimasto senza risposta. Una persona può cercare più rassicurazione; un'altra può scegliere di prendere distanza. Sono esempi di possibili risposte in quel momento, non prove di uno stile ansioso o evitante. Conta anche sapere se c'era un accordo sui tempi, se l'assenza è abituale e se la relazione è sicura.",
                                            "Per confrontare le due dimensioni, chiediti separatamente quanto temi una perdita del legame e quanto ti è difficile affidarti o condividere il bisogno. La stessa risposta può cambiare con la persona e il contesto; nessuna delle due dimensioni misura il comportamento del partner."
                                    ),
                                    List.of(
                                            "Che cosa è accaduto prima della tua risposta, e quali accordi erano espliciti?",
                                            "Cercavi contatto, prendevi distanza o entrambe le cose in momenti diversi?",
                                            "Se ti è utile, descrivi un secondo episodio nella stessa relazione e confronta contesto e bisogni, senza assegnarti un'etichetta permanente."
                                    )
                            ),
                            new GuideSection(
                                    "Come leggere il risultato",
                                    "Due barre e quattro vicinanze, senza un punteggio generale",
                                    List.of(
                                            "Spazio Test calcola separatamente la media dei dodici item di ansia e dei dodici item di evitamento. La posizione viene confrontata con i quattro vertici del modello e gli orientamenti vengono ordinati per vicinanza; se i primi sono troppo simili, il titolo parla di caratteristiche intermedie invece di forzare una prevalenza.",
                                            "Le barre e l'ordine sono trasformazioni editoriali, non percentuali della persona, probabilità, percentili o cut-off ECR. Un profilo vicino al vertice sicuro deriva da ansia ed evitamento contenuti negli item e non certifica tutte le risorse, la reciprocità o la sicurezza di una relazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Un orientamento non giustifica controllo o violenza",
                                    List.of(
                                            "Nessuno stile giustifica sorveglianza, isolamento, pressioni, minacce, aggressioni o violazioni del consenso. Se esiste un pericolo immediato per te o altre persone, contatta il 112; per aiuto o consiglio su violenza e stalking è disponibile il servizio pubblico gratuito 1522, che non sostituisce il 112 nelle emergenze.",
                                            "Se preoccupazione, distanza o conflitti persistono e interferiscono con la vita, puoi parlarne con uno psicologo, psicoterapeuta, medico o altro professionista qualificato. Il livello del questionario non decide da solo se chiedere supporto."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 24 item originali, una scala di rappresentatività e uno scoring dimensionale editoriale. Non è l'ECR-R o l'ECR-12, non assegna uno stile permanente e non valuta partner, qualità o sicurezza della relazione.",
                    "La guida tiene separate le dimensioni di ansia ed evitamento dai quattro prototipi che ne riassumono le combinazioni. Mostra perché un profilo vicino a più orientamenti e il contesto di una relazione specifica non vanno trasformati in un'identità stabile.",
                    List.of(
                            new GuideReference(
                                    "Attachment styles among young adults — Bartholomew e Horowitz",
                                    "https://pubmed.ncbi.nlm.nih.gov/1920064/",
                                    "Studio fondativo consultato per quattro prototipi derivati dai modelli di sé e degli altri; campioni storici e metodo diverso non validano l'algoritmo dell'app."
                            ),
                            new GuideReference(
                                    "Psychometric properties of an Italian ECR-R — Busonera e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/25074302/",
                                    "Validazione su 1.363 adulti italiani consultata per la struttura ansia/evitamento; i 36 item, la scala a sette categorie e i punteggi non vengono trasferiti."
                            ),
                            new GuideReference(
                                    "Italian version of the ECR-12 — Brugnera e colleghi",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC7453162/",
                                    "Validazione su 1.197 adulti italiani consultata per la forma breve bifattoriale e l'invarianza di genere; campione giovane e strumento diverso limitano il trasferimento."
                            ),
                            new GuideReference(
                                    "Are adult attachment styles categorical or dimensional? — Fraley e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/25559192/",
                                    "Analisi taxometrica in due campioni consultata per preferire dimensioni continue a tipi naturali; non definisce vertici, margini o classificazioni per l'app."
                            ),
                            new GuideReference(
                                    "Adult Attachment, Stress, and Romantic Relationships — Simpson e Rholes",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC4845754/",
                                    "Revisione consultata per strategie associate ad ansia ed evitamento sotto stress; associazioni di gruppo non spiegano il comportamento individuale."
                            ),
                            new GuideReference(
                                    "The Ebbs and Flows of Attachment — Girme e colleghi",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC5820166/",
                                    "Studi longitudinali consultati per variazioni entro la persona e verso partner specifici; risultati internazionali non sono norme per gli utenti italiani."
                            ),
                            new GuideReference(
                                    "Testing within-subject variation in attachment security — Dugan e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/38059981/",
                                    "Studio longitudinale su 1.741 adulti consultato per relazione tra durata del legame e fluttuazioni specifiche; non produce previsioni individuali."
                            ),
                            new GuideReference(
                                    "1522 — Numero antiviolenza e antistalking",
                                    "https://www.pariopportunita.gov.it/it/numeri-utili/1522-numero-antiviolenza-e-antistalking/",
                                    "Pagina ufficiale consultata per destinazione, gratuità e disponibilità continuativa del servizio; il 1522 non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "limerenza",
                    "limerenza",
                    "Limerenza e innamoramento ossessivo",
                    "Limerenza: quando una persona occupa quasi tutto lo spazio mentale",
                    "Limerenza e innamoramento ossessivo | Spazio Test",
                    "Che cosa indica la limerenza, come distinguerla dall'innamoramento intenso e perché reciprocità, consenso, confini e impatto contano più di un'etichetta.",
                    "Limerenza è un termine descrittivo per una focalizzazione intensa e persistente verso una persona, spesso accompagnata da desiderio di reciprocità, pensieri intrusivi e oscillazioni emotive. Non è una diagnosi autonoma e la ricerca, soprattutto nella popolazione italiana, è ancora limitata.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Un costrutto emergente, non una diagnosi",
                                    List.of(
                                            "Il termine limerenza è stato proposto per descrivere un'esperienza in cui l'attenzione si concentra fortemente su una persona e la possibilità di essere ricambiati diventa centrale. Possono comparire fantasie, ripasso delle interazioni, ricerca di significati e forti reazioni alla vicinanza o alla distanza percepite.",
                                            "Non esiste però una diagnosi autonoma di limerenza. Gli studi sono ancora pochi, usano definizioni e campioni differenti e non consentono di stabilire criteri clinici, prevalenze affidabili o una traiettoria valida per ogni persona."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esperienza e contesto",
                                    "Innamoramento intenso e limerenza non sono separati da una linea netta",
                                    List.of(
                                            "All'inizio di un innamoramento sono comuni attenzione intensa, desiderio, energia e pensieri frequenti. Un singolo segnale non rende patologico un sentimento: acquistano rilievo la configurazione complessiva, la persistenza, la capacità di tornare alle attività, l'interferenza e il rispetto della realtà relazionale.",
                                            "La teoria della limerenza attribuisce un ruolo importante all'incertezza sulla reciprocità, ma la revisione delle teorie della passione romantica trova risultati empirici misti. L'ambiguità può alimentare il pensiero in alcune situazioni, ma non è una causa necessaria o sufficiente."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le quattro aree",
                                    "Come è organizzato il questionario",
                                    List.of(
                                            "Spazio Test divide le domande in quattro aree per rendere la restituzione più leggibile. Questa organizzazione è editoriale: non riproduce l'LQ-11 e non è stata confermata come struttura fattoriale in adulti italiani."
                                    ),
                                    List.of(
                                            "Pensieri intrusivi e focalizzazione: comparsa involontaria, ripasso mentale, fantasie e difficoltà a spostare l'attenzione.",
                                            "Reciprocità e oscillazioni emotive: attesa, bisogno di sapere, rassicurazione e reazioni a vicinanza o distanza percepite.",
                                            "Idealizzazione e interpretazione: scenari immaginati, lettura di segnali ambigui e maggiore peso agli indizi coerenti con il desiderio.",
                                            "Azioni, confini e impatto: controlli, ricerca di contatto, cambiamenti dei programmi e conseguenze su attività o sonno."
                                    )
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Non coincide con OCD, attaccamento ansioso o dipendenza affettiva",
                                    List.of(
                                            "Pensieri ripetitivi possono comparire nella limerenza e nell'OCD, ma la somiglianza non permette una diagnosi. Una valutazione dell'OCD considera natura delle ossessioni e compulsioni, disagio, tempo, interferenza, storia e alternative; il questionario non svolge questa valutazione.",
                                            "Paura del rifiuto e ricerca di rassicurazione possono sovrapporsi all'ansia di attaccamento, mentre trascurare sé e altre relazioni può ricordare ciò che viene chiamato dipendenza affettiva. Sono costrutti distinti e non intercambiabili. Limerenza non equivale inoltre all'erotomania: il test non valuta convinzioni deliranti né accerta ciò che l'altra persona prova."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Fatti e interpretazioni",
                                    "Desiderare reciprocità non dimostra reciprocità",
                                    List.of(
                                            "Un messaggio, un sorriso, una pausa o un contatto possono avere più significati. Quando l'attenzione è molto focalizzata, gli indizi favorevoli possono risultare più salienti e gli scenari immaginati possono riempire le informazioni mancanti.",
                                            "Questo non significa che i sentimenti siano falsi o che ogni interpretazione sia sbagliata. Significa che desiderio, fatti osservabili e comunicazione esplicita sono livelli diversi: il risultato non può parlare a nome dell'altra persona."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Consenso e confini",
                                    "L'esperienza interna non autorizza azioni verso l'altra persona",
                                    List.of(
                                            "Pensare spesso a qualcuno non equivale a perseguitarlo. Diventano però rilevanti contatti ripetuti e indesiderati, sorveglianza, ricerca insistente di informazioni, appostamenti, pressioni o mancato rispetto di un rifiuto: il desiderio di chiarire o essere ricambiati non rende queste condotte accettabili.",
                                            "Se temi di non riuscire a rispettare una richiesta di distanza, interrompi i contatti non richiesti e cerca subito il sostegno di un professionista o di una persona affidabile che possa aiutarti a mantenere i confini. Non usare un risultato basso come rassicurazione sulla liceità o sull'effetto di un comportamento concreto."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Auto-osservazione",
                                    "Guardare la sequenza, non soltanto l'intensità",
                                    List.of(
                                            "Può essere utile annotare in quali situazioni compare la focalizzazione, quali informazioni erano disponibili, quale interpretazione è emersa, quale impulso è seguito e che effetto ha avuto su attenzione, sonno, responsabilità o relazioni. Questo aiuta a distinguere esperienza interna e comportamento senza attribuire automaticamente una causa.",
                                            "Osserva anche cosa consente di tornare alle attività, quali contesti aumentano l'incertezza e se la relazione immaginata occupa più spazio della conoscenza diretta. Sono spunti di riflessione, non una tecnica terapeutica o una promessa di cambiamento."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Quando parlarne con un professionista",
                                    List.of(
                                            "Se i pensieri persistono, causano sofferenza o interferiscono con sonno, studio, lavoro, responsabilità o altre relazioni, puoi parlarne con uno psicologo, psicoterapeuta, medico o Centro di Salute Mentale. Una valutazione può considerare il contesto e distinguere tra innamoramento intenso, ruminazione, ansia, OCD, umore, trauma e altre spiegazioni.",
                                            "In caso di pericolo immediato per te o altre persone chiama il 112. Se subisci contatti indesiderati, controllo, minacce o stalking, il servizio pubblico 1522 offre aiuto e consiglio gratuitamente, anche via chat; non sostituisce il 112 nelle emergenze."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 24 item originali, quattro aree editoriali e soglie descrittive. Non è l'LQ-11, non diagnostica limerenza, OCD o dipendenza e non accerta reciprocità, consenso, intenzioni dell'altra persona o pericolosità.",
                    "La guida distingue la focalizzazione verso una persona dalla reciprocità osservabile e dalle azioni compiute. Riporta l'attenzione su consenso, confini e impatto quotidiano senza equiparare pensieri insistenti a una diagnosi o alle intenzioni dell'altra persona.",
                    List.of(
                            new GuideReference(
                                    "Development and Validation of the Limerence Questionnaire (LQ-11) — Marshall e colleghi",
                                    "https://doi.org/10.1177/00332941251394980",
                                    "Studio di sviluppo in due campioni internazionali autoselezionati consultato per definizione e temi generali; item, due fattori e punteggi non vengono trasferiti all'app."
                            ),
                            new GuideReference(
                                    "Limerence, Hidden Obsession, Fixation, and Rumination — Bradbury, Short e Bleakley",
                                    "https://doi.org/10.1007/s11896-024-09674-x",
                                    "Rapid scoping review consultata per limiti della letteratura e distinzione tra focalizzazione e condotte intrusive; non dimostra una progressione individuale verso stalking."
                            ),
                            new GuideReference(
                                    "Exploring the Lived-Experience of Limerence — Willmott e Bentley",
                                    "https://doi.org/10.46743/2160-3715/2015.1420",
                                    "Studio qualitativo su sei partecipanti consultato per ruminazione, idealizzazione e vissuto del sé; campione piccolo e autoselezionato non consente generalizzazioni."
                            ),
                            new GuideReference(
                                    "What fuels passion? — Carswell e Impett",
                                    "https://doi.org/10.1111/spc3.12629",
                                    "Revisione integrativa consultata per distinguere limerenza e passione romantica e per le evidenze miste sul ruolo dell'incertezza nella reciprocità."
                            ),
                            new GuideReference(
                                    "La rete dei servizi per la salute mentale — Ministero della Salute",
                                    "https://www.salute.gov.it/new/it/tema/salute-mentale/la-rete-dei-servizi-la-salute-mentale/",
                                    "Pagina istituzionale italiana consultata per Centri di Salute Mentale e rete territoriale; non fornisce una valutazione o un trattamento personalizzato."
                            ),
                            new GuideReference(
                                    "Vademecum anti-stalking — Polizia di Stato",
                                    "https://questure.poliziadistato.it/it/LAquila/articolo/5730df743d5ea375992994",
                                    "Fonte istituzionale consultata per distinguere pensieri da condotte ripetute, intrusive e indesiderate; non è uno strumento psicometrico e non predice il singolo caso."
                            ),
                            new GuideReference(
                                    "1522 — Numero antiviolenza e antistalking",
                                    "https://www.pariopportunita.gov.it/it/numeri-utili/1522-numero-antiviolenza-e-antistalking/",
                                    "Pagina ufficiale consultata per destinazione, gratuità e disponibilità continuativa del servizio; il 1522 non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "parentificazione",
                    "parentificazione",
                    "Parentificazione e inversione dei ruoli",
                    "Quando un figlio si sente responsabile dei propri genitori",
                    "Parentificazione: significato e limiti | Spazio Test",
                    "Che cosa indica la parentificazione, come distinguerla dal normale aiuto familiare e perché età, obbligo, sostegno e spazio per i bisogni cambiano il significato dell'esperienza.",
                    "La parentificazione descrive una possibile inversione delle responsabilità durante la crescita, quando un figlio sostiene compiti o bisogni dell'adulto in modo non adeguato alla propria età. Non è una diagnosi e non ogni aiuto dato in famiglia ha questo significato.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Responsabilità da adulto durante la crescita",
                                    List.of(
                                            "La letteratura usa il termine parentificazione per descrivere situazioni in cui bambini o adolescenti assumono ruoli pratici, emotivi o decisionali normalmente sostenuti dagli adulti. Può riguardare la cura di un genitore, la gestione della casa, la mediazione dei conflitti o il sentirsi responsabili della stabilità familiare.",
                                            "Il termine descrive una dinamica relazionale, non una diagnosi della persona o della famiglia. Un questionario retrospettivo non può accertare che cosa sia realmente accaduto, stabilire intenzioni o attribuire colpe."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Aiuto o inversione dei ruoli",
                                    "Non ogni responsabilità familiare è parentificazione",
                                    List.of(
                                            "Collaborare in casa, imparare compiti pratici o aiutare un familiare può essere adeguato e perfino valorizzante. Contano l'età, la durata, la possibilità di scegliere o fermarsi, il sostegno degli adulti, il riconoscimento e la compatibilità con scuola, riposo, amicizie e sviluppo.",
                                            "La parentificazione diventa una lente più pertinente quando la responsabilità è persistente, obbligata o sproporzionata e quando il figlio deve sostenere l'adulto mettendo regolarmente da parte i propri bisogni. Anche in quel caso il contesto va ricostruito, non dedotto da un singolo comportamento."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le quattro aree",
                                    "Come è organizzato il questionario",
                                    List.of(
                                            "Spazio Test organizza 24 item originali in quattro aree editoriali per rendere leggibile la restituzione. Le aree non riproducono PQ, PI, FRS-A o altre scale e non sono state confermate come struttura fattoriale negli adulti italiani."
                                    ),
                                    List.of(
                                            "Responsabilità pratiche e organizzative: casa, problemi, documenti, routine e decisioni normalmente sostenute dagli adulti.",
                                            "Accudimento emotivo e mediazione: confidenze, rassicurazione, regolazione delle crisi e conflitti tra adulti.",
                                            "Inversione dei ruoli e obbligo percepito: sentirsi responsabili, indispensabili o impossibilitati a sottrarsi.",
                                            "Spazio per i propri bisogni e riconoscimento: rinunce, tempo sottratto, peso percepito e risposta degli adulti all'impegno."
                                    )
                            ),
                            new GuideSection(
                                    "Famiglia e cultura",
                                    "Lo stesso compito può avere significati diversi",
                                    List.of(
                                            "Condizioni economiche, migrazione, malattia, disabilità, separazioni o assenze possono modificare la distribuzione delle responsabilità. Norme culturali e familiari influenzano inoltre ciò che viene considerato normale, doveroso o valorizzante.",
                                            "Questi fattori non rendono automaticamente innocua o dannosa un'esperienza. Le revisioni indicano che supporto, equità percepita, riconoscimento, relazioni positive e adeguatezza all'età possono modificare le associazioni osservate, ma non permettono una previsione sul singolo caso."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricordo retrospettivo",
                                    "La memoria non è una registrazione completa",
                                    List.of(
                                            "Rispondere da adulti richiede di sintetizzare anni e fasi familiari diverse. I ricordi possono essere incompleti, cambiare con nuove informazioni o essere interpretati alla luce delle relazioni presenti; questo non li rende falsi, ma limita ciò che un punteggio può concludere.",
                                            "Può essere più utile distinguere periodi, persone, compiti e conseguenze concrete che cercare un'unica etichetta per tutta l'infanzia. Il risultato rappresenta il modo in cui oggi ricordi la frequenza delle esperienze formulate."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Possibili associazioni",
                                    "Gli esiti non sono uguali per tutti e non dimostrano causalità",
                                    List.of(
                                            "Gli studi hanno esaminato associazioni con distress, relazioni, identità, sintomi internalizzanti, competenze e benefici percepiti. I risultati variano secondo tipo di responsabilità, campione, misura, sostegno e contesto; gran parte delle ricerche è trasversale o retrospettiva.",
                                            "Un vissuto attuale di iper-responsabilità, difficoltà a chiedere aiuto o attenzione costante ai bisogni altrui può avere molte origini. La parentificazione passata non può essere considerata la causa senza una valutazione più ampia."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Spunti di osservazione",
                                    "Ricostruire responsabilità, possibilità e sostegni",
                                    List.of(
                                            "Puoi annotare in quale periodo assumevi una responsabilità, chi avrebbe dovuto sostenerla, quanto margine avevi per rifiutare e che cosa accadeva ai tuoi bisogni. Può essere utile distinguere ciò che facevi da ciò che sentivi di dover fare.",
                                            "Osserva anche le risorse: adulti disponibili, riconoscimento, momenti in cui potevi tornare a essere figlio o figlia, attività preservate e competenze sviluppate. Sono elementi di contesto, non prove a favore o contro un'etichetta."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Quando può essere utile parlarne",
                                    List.of(
                                            "Se i ricordi suscitano forte disagio, incidono sul presente o le responsabilità familiari attuali limitano autonomia e benessere, puoi parlarne con uno psicologo, psicoterapeuta, medico o Centro di Salute Mentale. Un professionista può aiutare a ricostruire contesto, bisogni, risorse e confini senza partire da una conclusione automatica.",
                                            "In caso di pericolo immediato chiama il 112. Se vivi violenza, minacce o controllo in una relazione familiare o di coppia, il servizio pubblico 1522 offre aiuto e consiglio gratuitamente, anche via chat; non sostituisce il 112 nelle emergenze."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 24 item originali, una finestra retrospettiva e quattro aree editoriali. Non è una scala clinica, non diagnostica parentificazione o trauma, non attribuisce colpe e non dimostra cause degli eventuali vissuti adulti.",
                    "La guida mette a confronto l'aiuto familiare con responsabilità che possono diventare sproporzionate per età, obbligo e scarso sostegno. Invita a ricostruire periodi e possibilità concrete prima di leggere un ricordo adulto come prova delle intenzioni dei genitori o causa di difficoltà attuali.",
                    List.of(
                            new GuideReference(
                                    "Parentification Vulnerability, Reactivity, Resilience, and Thriving — Dariotis e colleghi",
                                    "https://doi.org/10.3390/ijerph20136197",
                                    "Revisione sistematica mixed-methods di 95 studi consultata per multidimensionalità, contesto, sostegno e risultati eterogenei; non valida aree o soglie dell'app."
                            ),
                            new GuideReference(
                                    "Parentification Among Young Carers: A Concept Analysis — Hendricks e colleghi",
                                    "https://doi.org/10.1007/s10560-021-00784-7",
                                    "Concept analysis consultata per responsabilità emotive e strumentali, obbligo, equità, riconoscimento e cultura; il perimetro riguarda soprattutto giovani caregiver."
                            ),
                            new GuideReference(
                                    "Assessing Family Caregiving — Hooper e Doehler",
                                    "https://doi.org/10.1111/j.1752-0606.2011.00258.x",
                                    "Confronto di tre misure retrospettive consultato per eterogeneità degli strumenti e limiti psicometrici; item e punteggi non vengono trasferiti."
                            ),
                            new GuideReference(
                                    "An Investigation of a Polish Version of the Parentification Inventory — Borchet e colleghi",
                                    "https://doi.org/10.1007/s10826-022-02338-6",
                                    "Adattamento in due campioni polacchi consultato per dipendenza culturale e necessità di riverifica; non dimostra equivalenza linguistica o culturale italiana."
                            ),
                            new GuideReference(
                                    "Parentification and distress in Italian adult siblings — Levante e colleghi",
                                    "https://doi.org/10.3389/fpsyt.2022.1079608",
                                    "Studio su 605 giovani adulti italiani fratelli di persone con disabilità consultato per distress, sostegno e benefici; campione speciale e disegno correlazionale limitano la generalizzazione."
                            ),
                            new GuideReference(
                                    "The positive and negative aspects of parentification — Khafi e colleghi",
                                    "https://doi.org/10.1016/j.childyouth.2022.106709",
                                    "Revisione integrata consultata per distinguere responsabilità gravose da compiti adeguati, sostenuti e riconosciuti; non fornisce criteri individuali."
                            ),
                            new GuideReference(
                                    "La rete dei servizi per la salute mentale — Ministero della Salute",
                                    "https://www.salute.gov.it/new/it/tema/salute-mentale/la-rete-dei-servizi-la-salute-mentale/",
                                    "Pagina istituzionale italiana consultata per Centri di Salute Mentale e rete territoriale; non fornisce una valutazione personalizzata."
                            ),
                            new GuideReference(
                                    "1522 — Numero antiviolenza e antistalking",
                                    "https://www.pariopportunita.gov.it/it/numeri-utili/1522-numero-antiviolenza-e-antistalking/",
                                    "Pagina ufficiale consultata per destinazione, gratuità e disponibilità continuativa del servizio; il 1522 non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "gaslighting",
                    "gaslighting",
                    "Gaslighting nelle relazioni",
                    "Quando la fiducia nella propria percezione viene messa in dubbio",
                    "Gaslighting: significato, segnali e limiti | Spazio Test",
                    "Che cosa indica il gaslighting, come distinguerlo da un disaccordo e perché ripetizione, potere, conseguenze e sicurezza contano più di una singola frase.",
                    "Il gaslighting descrive un possibile andamento relazionale ripetuto che mina la fiducia di una persona nei propri ricordi, percezioni o giudizi. Il termine non è una diagnosi e non ogni conflitto, bugia o differenza di memoria rientra in questa dinamica.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Un andamento relazionale, non una singola frase",
                                    List.of(
                                            "Nella letteratura il nucleo del gaslighting riguarda il tentativo, riuscito o meno, di rendere l'altra persona meno fiduciosa nella propria capacità di conoscere ciò che è accaduto. Può includere negazioni, riscrittura degli eventi, svalutazione della credibilità e uso del potere per rendere dominante una sola versione.",
                                            "L'uso comune del termine è diventato molto ampio. Per questo è più prudente descrivere comportamenti, ripetizione, contesto ed effetti che usare subito un'etichetta sulla relazione o sulla persona."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni utili",
                                    "Disaccordo, inganno e gaslighting non sono sinonimi",
                                    List.of(
                                            "Due persone possono ricordare diversamente un episodio o comunicare in modo difensivo senza che una stia cercando di minare il giudizio dell'altra. Anche una bugia o una svalutazione isolata può essere dannosa, ma non dimostra da sola un andamento di gaslighting.",
                                            "Diventano rilevanti la ripetizione, il rifiuto sistematico di informazioni verificabili, l'attacco alla credibilità invece del contenuto, l'asimmetria di potere e la progressiva difficoltà a fidarsi del proprio giudizio. Nessun singolo indicatore permette comunque di accertare intenzioni o fatti."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le quattro aree",
                                    "Come è organizzato il questionario",
                                    List.of(
                                            "Spazio Test organizza 24 item originali in quattro lenti editoriali. Non riproducono il GREI o altri strumenti, non sono fattori confermati negli adulti italiani e la barra complessiva non rappresenta una percentuale di gaslighting."
                                    ),
                                    List.of(
                                            "Negazione e alterazione degli eventi: parole, azioni, versioni e tracce messe in discussione.",
                                            "Svalutazione di percezioni ed emozioni: memoria, osservazioni o vissuti usati per ridurre la credibilità.",
                                            "Ribaltamento della responsabilità e pressione: il confronto si sposta, viene chiuso o porta l'altra persona a rinunciare.",
                                            "Autodubbio e riduzione dell'autonomia: verifiche, ricerca di conferme, esitazione e minore fiducia nel proprio giudizio."
                                    )
                            ),
                            new GuideSection(
                                    "Potere e contesto",
                                    "La dinamica non è soltanto individuale",
                                    List.of(
                                            "Le analisi sociologiche mostrano che stereotipi, dipendenza economica, isolamento e disuguaglianze istituzionali possono essere usati per rendere meno credibile una persona. Nelle relazioni di coppia il gaslighting può comparire dentro un quadro più ampio di abuso emotivo o controllo, ma i due concetti non sono perfettamente sovrapponibili.",
                                            "Gran parte della ricerca riguarda donne e relazioni romantiche. Il fenomeno viene discusso anche in famiglie, amicizie, lavoro e assistenza sanitaria, ma le evidenze non sono ugualmente sviluppate e non autorizzano a trasferire automaticamente risultati tra contesti."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Cosa osservare",
                                    "Episodi, ripetizione, risposta al confronto e conseguenze",
                                    List.of(
                                            "Può essere utile distinguere ciò che ricordi, quali informazioni sono disponibili, come l'altra persona risponde a una domanda e che cosa cambia dopo il confronto. Osserva se puoi dissentire, chiedere un chiarimento e parlare con altre persone senza paura o conseguenze.",
                                            "Appunti o confronti esterni non sono prove definitive e vanno cercati soltanto se è sicuro. Se temi ritorsioni, controllo del telefono, minacce o escalation, privilegia la sicurezza e chiedi orientamento prima di affrontare direttamente la persona."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Effetti e alternative",
                                    "L'autodubbio può avere più spiegazioni",
                                    List.of(
                                            "Confusione, bisogno di verificare, minore fiducia in sé e difficoltà decisionali sono stati descritti nelle ricerche sul gaslighting. Sono però esperienze non specifiche, che possono dipendere anche da stress, ansia, trauma precedente, conflitto, condizioni di salute o altri fattori.",
                                            "Le associazioni osservate nei gruppi non dimostrano che una relazione sia la causa unica del vissuto individuale. Una ricostruzione professionale considera storia, contesto, risorse, potere e sicurezza senza chiedere al questionario di decidere chi abbia ragione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Il bisogno di aiuto non dipende dal punteggio",
                                    List.of(
                                            "Se la relazione ti lascia spesso confuso, impaurito o meno libero, puoi parlarne con uno psicologo, psicoterapeuta, medico, Centro di Salute Mentale o servizio competente. Una persona fidata può offrire un punto di vista esterno, purché contattarla non aumenti il rischio.",
                                            "In caso di pericolo immediato chiama il 112. Se sei una donna e vivi violenza o stalking, il servizio pubblico 1522 è gratuito, attivo 24 ore su 24 e disponibile anche via chat; può orientarti verso servizi territoriali e non sostituisce il 112 nelle emergenze."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 24 item originali riferiti a una sola relazione e quattro aree editoriali. Non accerta i fatti, non dimostra gaslighting, abuso o violenza, non attribuisce intenzioni o diagnosi e non sostituisce una valutazione o un supporto professionale.",
                    "La guida separa un disaccordo o una bugia isolata da un andamento ripetuto che mette in discussione la credibilità di chi racconta i fatti. Propone di osservare insieme episodi, asimmetrie di potere e spazio per il confronto, senza ricostruire le intenzioni dell'altra persona dalle sole risposte.",
                    List.of(
                            new GuideReference(
                                    "Defining Gaslighting in Gender-Based Violence — Adair",
                                    "https://doi.org/10.1177/15248380251344316",
                                    "Revisione sistematica mixed-methods di 96 record consultata per definizione, tattiche, potere ed effetti; l'eterogeneità e il perimetro di violenza di genere non convalidano il questionario."
                            ),
                            new GuideReference(
                                    "The Gaslighting Relationship Exposure Inventory — Tager-Shafrir e colleghi",
                                    "https://doi.org/10.1177/02654075241266942",
                                    "Due studi su partner romantici in Israele e Stati Uniti consultati per misurazione dell'esposizione riferita; il GREI è unifattoriale e item, proprietà e soglie non vengono trasferiti."
                            ),
                            new GuideReference(
                                    "A qualitative analysis of gaslighting in romantic relationships — Klein e colleghi",
                                    "https://doi.org/10.1111/pere.12510",
                                    "Studio qualitativo su 65 adulti autoselezionati consultato per fiducia epistemica, contesto, controllo ed effetti riferiti; non stima prevalenza, causalità o criteri individuali."
                            ),
                            new GuideReference(
                                    "The Sociology of Gaslighting — Sweet",
                                    "https://doi.org/10.1177/0003122419874843",
                                    "Analisi sociologica consultata per il ruolo di potere, genere, vulnerabilità e istituzioni; non è una misura psicometrica e non prova la dinamica nel singolo rapporto."
                            ),
                            new GuideReference(
                                    "Gaslighting Exposure During Emerging Adulthood — Bellomare e colleghi",
                                    "https://doi.org/10.21500/20112084.6306",
                                    "Studio su 177 universitari italiani consultato come evidenza locale limitata; misura non formalmente validata in Italia, campione ristretto e disegno correlazionale."
                            ),
                            new GuideReference(
                                    "Definizioni e indicatori sulla violenza psicologica — Istat",
                                    "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/",
                                    "Fonte istituzionale italiana consultata per denigrazione, controllo, isolamento e intimidazione; riguarda soprattutto violenza contro le donne nella coppia e non definisce il gaslighting."
                            ),
                            new GuideReference(
                                    "Understanding Psychological Violence against Women — EIGE",
                                    "https://eige.europa.eu/publications-resources/publications/understanding-psychological-violence-against-women-need-harmonised-definitions-and-data-eu",
                                    "Sintesi europea consultata per collocare il gaslighting nell'abuso emotivo e nel quadro della violenza psicologica; non è una scala né una valutazione individuale."
                            ),
                            new GuideReference(
                                    "1522 — Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Pagina ufficiale consultata per destinatari, gratuità, disponibilità continuativa e orientamento territoriale; il servizio non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "love-bombing",
                    "love-bombing",
                    "Love bombing nelle relazioni",
                    "Quando l'intensità iniziale incontra pressione e perdita di autonomia",
                    "Love bombing: significato, segnali e limiti | Spazio Test",
                    "Che cosa indica il love bombing, come distinguerlo da un coinvolgimento intenso e perché consenso, ritmo, confini, stabilità e sicurezza contano più dei singoli gesti.",
                    "Love bombing è un termine emergente usato per descrivere una possibile configurazione di attenzioni, idealizzazione e promesse molto intense, soprattutto all'inizio di una relazione, che può accompagnarsi a pressione o controllo. Non è una diagnosi e affetto, entusiasmo o romanticismo non sono di per sé prove di manipolazione.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Un'etichetta emergente, non una diagnosi",
                                    List.of(
                                            "La ricerca specifica sul love bombing è ancora ridotta. Il primo studio quantitativo ha osservato comunicazione intensa nelle fasi iniziali e associazioni con altre caratteristiche, mentre una revisione qualitativa sul controllo coercitivo ha ritrovato in alcuni studi racconti di affetto travolgente nelle prime settimane o mesi.",
                                            "Questi risultati aiutano a formulare domande, ma non stabiliscono una definizione clinica, una sequenza universale o un modo per riconoscere le intenzioni di una persona. Per questo è più prudente descrivere comportamenti, ritmo, confini ed effetti che attribuire subito un'etichetta."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni utili",
                                    "Affetto intenso e love bombing non sono sinonimi",
                                    List.of(
                                            "Una relazione può iniziare con molti messaggi, complimenti, regali o progetti ed essere comunque reciproca e rispettosa. Non esiste una velocità universalmente corretta: contano il significato condiviso, la possibilità di rallentare e la libertà di mantenere attività e relazioni proprie.",
                                            "Diventano più rilevanti una pressione ripetuta, limiti ignorati, esclusività richiesta, attenzioni condizionate al consenso o un'alternanza che rende difficile decidere autonomamente. Anche questi elementi richiedono contesto e non consentono di accertare intenzione, manipolazione o abuso attraverso un test online."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le quattro aree",
                                    "Come è organizzato il questionario",
                                    List.of(
                                            "Spazio Test organizza 24 item originali in quattro lenti editoriali. Non riproducono la Love Bombing Scale, non sono fattori confermati negli adulti italiani e la barra complessiva non rappresenta una percentuale di love bombing."
                                    ),
                                    List.of(
                                            "Intensità di attenzioni e idealizzazione: contatti, complimenti, gesti e richieste di tempo rispetto alla fase della conoscenza.",
                                            "Accelerazione del legame e promesse: dichiarazioni, confidenze, progetti e aspettative d'impegno molto precoci.",
                                            "Pressione, esclusività e rispetto dei confini: reazioni allo spazio, alla disponibilità, alle attività separate e alle manifestazioni di affetto.",
                                            "Instabilità delle attenzioni e impatto sull'autonomia: distanza e ritorno delle attenzioni, senso di debito e adattamento di limiti o priorità."
                                    )
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Le evidenze disponibili non offrono una soglia italiana",
                                    List.of(
                                            "La prima scala pubblicata è nata in un campione di studenti di un solo ateneo statunitense. Un adattamento turco del 2026 su adulti emergenti ha eliminato item, trovato una struttura diversa e riportato indici di consistenza interna modesti: segnali che sconsigliano di trattare il costrutto come già stabile.",
                                            "Non è stata individuata una validazione italiana peer-reviewed specifica sul love bombing. Le fonti italiane ed europee sulla violenza psicologica aiutano a comprendere controllo e sicurezza, ma non validano le quattro aree, gli item o le soglie descrittive di Spazio Test."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Cosa osservare",
                                    "Sequenza, reciprocità, confini e conseguenze",
                                    List.of(
                                            "Può essere utile ricostruire una fase concreta: che cosa accadeva, se potevi scegliere il ritmo, come veniva accolto un no e se le attenzioni restavano stabili quando mantenevi i tuoi spazi. Un gesto isolato dice meno della sequenza e della possibilità effettiva di dissentire.",
                                            "Osserva anche eventuali cambiamenti nel tempo dedicato ad amici, famiglia, interessi, lavoro o studio e se comparivano paura, senso di debito o pressione. Appunti e confronti con persone fidate vanno cercati soltanto se è sicuro farlo."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto e alternative",
                                    "L'intensità può avere significati diversi",
                                    List.of(
                                            "Entusiasmo reciproco, stili personali o culturali, distanza geografica e aspettative non esplicitate possono produrre comportamenti simili ad alcuni item. D'altra parte, affetto e dichiarazioni positive possono anche comparire dentro dinamiche di controllo: nessuna delle due conclusioni può essere tratta automaticamente.",
                                            "Le associazioni tra love bombing, narcisismo, attaccamento o autostima sono risultati di gruppo e non spiegano il singolo caso. Il questionario non può diagnosticare il partner, stabilire la sincerità dei sentimenti o attribuire la causa dei tuoi vissuti alla relazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Il bisogno di aiuto non dipende dal punteggio",
                                    List.of(
                                            "Se ti senti spesso sotto pressione, impaurito o meno libero, puoi parlarne con uno psicologo, psicoterapeuta, medico, Centro di Salute Mentale o servizio competente. Una persona fidata può aiutarti a considerare il contesto, purché contattarla non aumenti il rischio.",
                                            "In caso di pericolo immediato chiama il 112. Se sei una donna e vivi violenza o stalking, il servizio pubblico 1522 è gratuito, attivo 24 ore su 24 e disponibile anche via chat; può orientarti verso servizi territoriali e non sostituisce il 112 nelle emergenze."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 24 item originali riferiti a una sola fase di una relazione romantica e quattro aree editoriali. Non dimostra love bombing, manipolazione, abuso o controllo, non attribuisce intenzioni o diagnosi e non sostituisce una valutazione o un supporto professionale.",
                    "La guida legge l'intensità iniziale alla luce del ritmo scelto da entrambe le persone: distingue gesti affettuosi da pressioni sui confini e osserva se lo spazio personale resta possibile nel tempo. La sequenza aiuta l'auto-osservazione senza trasformare attenzioni o promesse in prove di manipolazione.",
                    List.of(
                            new GuideReference(
                                    "Love-bombing: A Narcissistic Approach to Relationship Formation — Strutzenberg e colleghi",
                                    "https://doi.org/10.54119/discovery.zxgc9960",
                                    "Studio trasversale su 484 studenti statunitensi consultato per la prima operazionalizzazione specifica; singolo ateneo, disegno correlazionale e pubblicazione studentesca non provano intenzione né validano l'app."
                            ),
                            new GuideReference(
                                    "Turkish Adaptation Study of Love Bombing Scale — Çalışkan Sarı",
                                    "https://doi.org/10.17336/igusbd.1651349",
                                    "Adattamento turco su adulti emergenti consultato per instabilità della struttura e affidabilità modesta; campione non italiano e fascia 18–29 non consentono trasferimenti all'app."
                            ),
                            new GuideReference(
                                    "Women's Experiences of Coercive Control — Choudhury e colleghi",
                                    "https://doi.org/10.1007/s10896-025-00970-6",
                                    "Revisione sistematica qualitativa di 31 studi consultata per intensità iniziale, agency e contesto; il sottotema compare in pochi studi su donne che riferiscono controllo coercitivo."
                            ),
                            new GuideReference(
                                    "A qualitative analysis of gaslighting in romantic relationships — Klein e colleghi",
                                    "https://doi.org/10.1111/pere.12510",
                                    "Studio qualitativo su 65 adulti autoselezionati consultato per il possibile ritorno delle attenzioni dopo conflitto o distanza; il love bombing non era il costrutto primario."
                            ),
                            new GuideReference(
                                    "Coercive control in intimate partner violence — Hamberger e colleghi",
                                    "https://doi.org/10.1016/j.avb.2017.08.003",
                                    "Revisione concettuale consultata per distinguere singoli comportamenti da controllo coercitivo, che richiede intenzionalità, percezione e minaccia; non valida una misura di love bombing."
                            ),
                            new GuideReference(
                                    "Definizioni e indicatori sulla violenza psicologica — Istat",
                                    "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/",
                                    "Fonte istituzionale italiana consultata per denigrazione, controllo, isolamento e intimidazione; riguarda soprattutto violenza contro le donne nella coppia e non definisce il love bombing."
                            ),
                            new GuideReference(
                                    "Understanding Psychological Violence against Women — EIGE",
                                    "https://eige.europa.eu/publications-resources/publications/understanding-psychological-violence-against-women-need-harmonised-definitions-and-data-eu",
                                    "Sintesi europea consultata per il quadro più ampio della violenza psicologica; non è una scala, non identifica il love bombing e non copre tutti i generi."
                            ),
                            new GuideReference(
                                    "1522 — Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Pagina ufficiale consultata per destinatari, gratuità, disponibilità continuativa e orientamento territoriale; il servizio non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "breadcrumbing",
                    "breadcrumbing",
                    "Breadcrumbing nelle relazioni",
                    "Quando i segnali di interesse restano intermittenti e ambigui",
                    "Breadcrumbing: significato, segnali e limiti | Spazio Test",
                    "Che cosa indica il breadcrumbing, come distinguerlo da altre dinamiche relazionali e perché sequenza, reciprocità, seguito concreto e chiarezza contano più di un singolo messaggio.",
                    "Breadcrumbing è un termine emergente usato per descrivere contatti o segnali di interesse intermittenti che possono mantenere aperta un'aspettativa senza una progressione chiara e condivisa. Non è una diagnosi e da un questionario non si possono conoscere le intenzioni dell'altra persona.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Un andamento osservabile, non una lettura delle intenzioni",
                                    List.of(
                                            "La ricerca descrive il breadcrumbing attraverso comunicazioni sporadiche, ritorni e segnali di interesse che possono sostenere un'aspettativa mentre la relazione resta poco definita o non progredisce. Il fenomeno può avvenire tramite messaggi e social, ma non è limitato ai canali digitali.",
                                            "Definizioni comuni includono talvolta lo scopo di mantenere interessata l'altra persona. Chi riceve i contatti, però, può osservare soltanto comportamenti e sequenze: il test non attribuisce una strategia, una motivazione o una colpa."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni utili",
                                    "Breadcrumbing, ghosting e disponibilità variabile non sono sinonimi",
                                    List.of(
                                            "Nel ghosting la comunicazione viene interrotta unilateralmente; nel breadcrumbing il contatto tende invece a riapparire in forma intermittente. L'orbiting indica soprattutto una presenza periferica online dopo un allontanamento e può sovrapporsi ad alcuni episodi, senza essere automaticamente lo stesso fenomeno.",
                                            "Ritardi, rinvii, periodi impegnativi o una frequentazione casuale concordata possono produrre singoli segnali simili. Sono più informativi l'andamento ripetuto, la corrispondenza tra parole e azioni, la possibilità di chiarire aspettative e la libertà di scegliere, non un gesto isolato."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le aree esplorate",
                                    "Come è organizzato il questionario",
                                    List.of(
                                            "Spazio Test usa 24 item originali e quattro lenti editoriali. Non riproducono BREAD-ASR o CEB, non sono fattori confermati negli adulti italiani e le barre non rappresentano percentuali o prove di breadcrumbing."
                                    ),
                                    List.of(
                                            "Intermittenza dei contatti e riattivazioni: alternanza, ritorni, messaggi isolati e conversazioni interrotte.",
                                            "Segnali di interesse e aspettative: proposte, espressioni affettuose e riferimenti a una possibile vicinanza futura.",
                                            "Coerenza tra parole e azioni: seguito concreto di incontri, ricontatti, progetti e disponibilità annunciata.",
                                            "Chiarezza, reciprocità e progressione: risposte alle richieste di definire aspettative e modalità di proseguimento."
                                    )
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Non esiste una soglia validata per gli adulti italiani",
                                    List.of(
                                            "Gli studi disponibili riguardano soprattutto giovani adulti spagnoli, un piccolo campione qualitativo, adolescenti che riferivano condotte agite e scale preliminari sviluppate in Argentina o Spagna. Le strutture delle misure non coincidono e gli effetti osservati sono associazioni di gruppo, non spiegazioni causali del singolo caso.",
                                            "Non è stata individuata una validazione peer-reviewed italiana specifica per il breadcrumbing ricevuto. Fonti e misure esistenti hanno guidato confini e cautele, ma non validano i 24 item, le quattro aree, le soglie editoriali o le interpretazioni di Spazio Test."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Cosa osservare",
                                    "Sequenza, seguito concreto e possibilità di scegliere",
                                    List.of(
                                            "Può essere utile ricostruire episodi concreti: quando il contatto riprendeva, quali aspettative si formavano, che cosa accadeva alle proposte e se era possibile ottenere una risposta comprensibile sul rapporto. Un singolo messaggio affettuoso dice meno della sequenza ripetuta.",
                                            "Osserva anche se entrambe le persone potevano proporre tempi e modalità, se gli accordi venivano rispettati e se l'incertezza limitava altre scelte. I segnali di interesse, anche frequenti, non indicano da soli breadcrumbing quando esistono reciprocità, chiarezza e seguito."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto e alternative",
                                    "Comportamenti simili possono avere significati diversi",
                                    List.of(
                                            "Aspettative non esplicitate, distanza, lavoro, salute, eventi personali, difficoltà comunicative, cambiamento di interesse o una relazione casuale reciprocamente concordata possono contribuire a un andamento discontinuo. Queste alternative richiedono contesto e non sono automaticamente spiegazioni corrette.",
                                            "Allo stesso modo, ansia, solitudine o dubbi su di sé non provano che il rapporto ne sia la causa unica. Il questionario non diagnostica la persona indicata, non valuta sincerità o stile di attaccamento e non decide quale forma avrebbe dovuto assumere la relazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Il bisogno di aiuto non dipende dal punteggio",
                                    List.of(
                                            "Se l'incertezza ti provoca sofferenza, interferisce con le tue scelte o rende difficile rispettare i tuoi confini, puoi parlarne con una persona fidata, uno psicologo, psicoterapeuta, medico o servizio competente. Non è necessario ottenere un'etichetta per chiedere supporto.",
                                            "Paura, minacce, controllo, stalking o violenza meritano attenzione indipendentemente dal risultato. In caso di pericolo immediato chiama il 112; se sei una donna e vivi violenza o stalking, il 1522 è gratuito, attivo 24 ore su 24 e disponibile anche via chat."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 24 item originali riferiti a una sola relazione o frequentazione e quattro aree editoriali. Non dimostra breadcrumbing, manipolazione o abuso, non attribuisce intenzioni o diagnosi e non sostituisce una valutazione o un supporto professionale.",
                    "La guida distingue la semplice disponibilità variabile dall'alternanza fra segnali di interesse e scarso seguito concreto. Invita a confrontare messaggi, proposte e possibilità di chiarire le aspettative in una stessa frequentazione, senza attribuire una strategia all'altra persona.",
                    List.of(
                            new GuideReference(
                                    "Psychological Correlates of Ghosting and Breadcrumbing Experiences — Navarro e colleghi",
                                    "https://doi.org/10.3390/ijerph17031116",
                                    "Studio trasversale su adulti spagnoli consultato per definizione e associazioni con benessere; il disegno non prova causalità e il criterio di frequenza non diventa un cutoff dell'app."
                            ),
                            new GuideReference(
                                    "Ghosting and breadcrumbing: prevalence and association with online dating — Navarro e colleghi",
                                    "https://doi.org/10.24310/espsiescpsi.v13i2.9960",
                                    "Studio spagnolo consultato per finestra annuale e contesto digitale; campione e metodo non producono stime o soglie per gli adulti italiani."
                            ),
                            new GuideReference(
                                    "Development and Validation of BREAD-ASR — Rodríguez-García e colleghi",
                                    "https://doi.org/10.3390/ijerph17249548",
                                    "Strumento sulle condotte agite sviluppato in adolescenti spagnoli; ruolo, popolazione e costrutto operativo sono diversi e nessun item viene trasferito."
                            ),
                            new GuideReference(
                                    "Construcción de una escala de experiencias de breadcrumbing — Simil",
                                    "https://doi.org/10.34192/cienciaysalud.v7i3.688",
                                    "Prima CEB su adulti giovani argentini consultata per esperienza, aspettative ed emozioni; campione locale e struttura non validano le aree dell'app."
                            ),
                            new GuideReference(
                                    "Breadcrumbing Experience Scale: Preliminary Validation in Spain — Navarro e Simil",
                                    "https://doi.org/10.1080/01639625.2025.2516636",
                                    "Tre studi su adulti emergenti spagnoli consultati per la struttura preliminare differente; non dimostrano equivalenza italiana né soglie individuali."
                            ),
                            new GuideReference(
                                    "Breadcrumbing in Young Adults: A Qualitative Study — Khattar e colleghi",
                                    "https://doi.org/10.3390/soc13020041",
                                    "Studio qualitativo consultato per intermittenza, aspettative, incongruenza e incertezza; nove partecipanti non rappresentano la popolazione generale."
                            ),
                            new GuideReference(
                                    "Ghosting, orbiting and breadcrumbing: conceptual distinctions — Schokkenbroek e colleghi",
                                    "https://doi.org/10.1016/j.chb.2025.108637",
                                    "Analisi teorica consultata per distinguere fenomeni correlati; non valida item, fattori o interpretazioni individuali."
                            ),
                            new GuideReference(
                                    "1522 — Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Pagina ufficiale consultata per destinatari, gratuità, disponibilità continuativa e orientamento territoriale; il servizio non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "orbiting",
                    "orbiting",
                    "Orbiting dopo una relazione",
                    "Quando il contatto diretto finisce ma la presenza sui social continua",
                    "Orbiting: significato, segnali e limiti | Spazio Test",
                    "Che cosa indica l'orbiting, come distinguerlo da ghosting, normale presenza online e cyberstalking e perché sono necessarie due componenti osservabili.",
                    "Orbiting è un termine emergente per descrivere una situazione in cui una persona interrompe la comunicazione diretta dopo una relazione o frequentazione, ma rimane visibilmente presente attraverso visualizzazioni o interazioni sui social. Non è una diagnosi e l'attività online non rivela da sola intenzioni, interesse o sorveglianza.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Due componenti che devono essere lette insieme",
                                    List.of(
                                            "Gli studi italiani disponibili descrivono l'orbiting come molto vicino al ghosting, con una differenza centrale: dopo aver cessato il contatto diretto, la persona continua a comparire in modo visibile nella vita social dell'altra attraverso storie, reazioni, condivisioni o “Mi piace”.",
                                            "Una sola componente non basta. La cessazione della comunicazione può descrivere ghosting o una conclusione già compresa; continuare a seguire o vedere contenuti può essere un comportamento online ordinario, concordato o favorito dalla piattaforma."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni utili",
                                    "Orbiting, ghosting, breadcrumbing e cyberstalking non sono sinonimi",
                                    List.of(
                                            "Nel ghosting prevale la cessazione della comunicazione; nell'orbiting questa si accompagna a una presenza social visibile senza ripresa del contatto diretto. Nel breadcrumbing ricompaiono invece segnali diretti o proposte intermittenti che mantengono aperta un'aspettativa.",
                                            "Il cyberstalking comprende condotte intrusive o minacciose più ampie e non può essere accertato o escluso da questo test. Paura, contatti indesiderati ripetuti, minacce, impersonificazione o sorveglianza invasiva meritano attenzione indipendentemente dall'etichetta e dal punteggio."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le aree esplorate",
                                    "Perché questo questionario è più breve",
                                    List.of(
                                            "Spazio Test usa 12 item originali e due lenti editoriali perché il fenomeno è ristretto e la ricerca specifica è ancora scarsa. Le aree non sono fattori validati e le barre non rappresentano percentuali o prove di orbiting."
                                    ),
                                    List.of(
                                            "Interruzione e assenza di comunicazione diretta: messaggi, chiamate, conversazioni e richieste di chiarimento dopo la conclusione o l'allontanamento.",
                                            "Presenza digitale visibile senza contatto diretto: visualizzazioni, reazioni, “Mi piace”, condivisioni e connessioni social osservabili nello stesso periodo."
                                    )
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Esistono studi italiani, ma non una scala validata",
                                    List.of(
                                            "Una ricerca qualitativa e un successivo confronto tra orbiting, ghosting e rifiuto sono stati condotti da ricercatori di università italiane. I campioni erano giovani, i compiti chiedevano di ricordare episodi e includevano anche relazioni amicali; non è stata costruita o validata una misura di frequenza per adulti italiani.",
                                            "La letteratura non dimostra soglie, fattori, prevalenze individuali o conseguenze specifiche e inevitabili. Gli studi guidano la definizione e le cautele, ma non validano i 12 item, le due aree o le interpretazioni di Spazio Test."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Cosa osservare",
                                    "Attività visibile, sequenza e impostazioni della piattaforma",
                                    List.of(
                                            "Ricostruisci una fase concreta: quando è cessato il contatto diretto, se vi era stata una conclusione esplicita e quali interazioni online comparivano davvero dopo quel momento. Conta ciò che era osservabile, non supposizioni su visite al profilo o accessi che la piattaforma non mostra.",
                                            "Considera anche frequenza, durata, canale, reti condivise e impostazioni di privacy. Suggerimenti automatici, visualizzazioni accidentali o uso abituale possono influenzare singoli episodi e non permettono di conoscere il significato attribuito dall'altra persona."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto e alternative",
                                    "Una presenza online può avere significati differenti",
                                    List.of(
                                            "Alcune persone mantengono volontariamente una connessione social dopo una separazione; altre non modificano le liste dei contatti o incontrano contenuti attraverso amici e interessi comuni. Una chiusura esplicita e accordi reciproci cambiano il contesto anche quando le attività visibili sono frequenti.",
                                            "Confusione, speranza, rabbia o tristezza sono reazioni possibili, ma non rivelano la motivazione dell'altra persona e non dimostrano che i social ne siano l'unica causa. Per questo tali vissuti non entrano nel punteggio del questionario."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Confini digitali e aiuto non dipendono dal risultato",
                                    List.of(
                                            "Silenziare, rimuovere, bloccare o modificare le impostazioni di privacy sono possibilità personali, non prescrizioni. Se la situazione interferisce con il benessere o rende difficile sentirti libero nelle tue scelte, puoi parlarne con una persona fidata o un professionista.",
                                            "Paura, minacce, contatti indesiderati o sorveglianza meritano attenzione anche con un risultato basso; evita confronti diretti se potrebbero aumentare il pericolo. In caso di pericolo immediato chiama il 112; se sei una donna e vivi violenza o stalking, il 1522 è gratuito, attivo 24 ore su 24 e disponibile anche via chat."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 12 item originali riferiti ai primi sei mesi dopo l'interruzione di una sola relazione o frequentazione e due aree editoriali congiunte. Non dimostra orbiting, ghosting, manipolazione o cyberstalking, non attribuisce intenzioni e non sostituisce un supporto professionale.",
                    "La guida tiene distinte due osservazioni che possono coesistere dopo una rottura: la fine del contatto diretto e una presenza online visibile. Se una delle due manca, l'etichetta orbiting descrive meno bene la situazione; visualizzazioni e reazioni sui social non rivelano da sole interesse, controllo o intenzioni.",
                    List.of(
                            new GuideReference(
                                    "Ghosting and orbiting: An analysis of victims' experiences — Pancani e colleghi",
                                    "https://doi.org/10.1177/02654075211000417",
                                    "Studio qualitativo condotto da ricercatori di università italiane consultato per definizione, presenza visibile sui social e reazioni riferite; campione giovane e nessuna scala validata."
                            ),
                            new GuideReference(
                                    "Relationship dissolution strategies: Comparing ghosting, orbiting, and rejection — Pancani e colleghi",
                                    "https://doi.org/10.5817/CP2022-2-9",
                                    "Studio su giovani adulti soprattutto italiani consultato per le due componenti e il confronto degli esiti; compito di richiamo, episodi anche amicali e nessuna soglia individuale."
                            ),
                            new GuideReference(
                                    "What is (not) ghosting? — Schokkenbroek e colleghi",
                                    "https://doi.org/10.1016/j.chb.2025.108637",
                                    "Analisi teorica consultata per distinguere ghosting e concetti vicini come orbiting e breadcrumbing; non è una validazione psicometrica."
                            ),
                            new GuideReference(
                                    "Unwanted and unfollowed: Defining ghosting and social media unfollowing — Collins e colleghi",
                                    "https://doi.org/10.1111/pere.12492",
                                    "Studio statunitense consultato per cessazione della comunicazione e connessioni social post-rottura; riguarda il ghosting e un campione soprattutto studentesco."
                            ),
                            new GuideReference(
                                    "Facebook surveillance of former romantic partners — Marshall",
                                    "https://pubmed.ncbi.nlm.nih.gov/22946958/",
                                    "Studio britannico consultato per il contesto dell'osservazione social post-rottura; riguarda chi osserva l'ex, non chi riceve la presenza digitale, e non dimostra causalità."
                            ),
                            new GuideReference(
                                    "1522 — Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Pagina ufficiale consultata per destinatari, gratuità, disponibilità continuativa e orientamento territoriale; il servizio non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "hoovering",
                    "hoovering",
                    "Hoovering dopo una relazione",
                    "Quando una persona cerca di riavvicinarsi dopo una rottura o una richiesta di distanza",
                    "Hoovering: significato, confini e limiti | Spazio Test",
                    "Che cosa viene chiamato hoovering, perché non è un termine clinico e come distinguere tentativi di riconciliazione, persistenza e situazioni di sicurezza.",
                    "Hoovering è un'etichetta divulgativa usata per tentativi di riportare una persona in un rapporto o contatto dal quale si era allontanata. Non è una diagnosi né un fenomeno formalmente definito dalla ricerca, e nessun singolo messaggio, regalo, scusa o promessa permette di conoscere le intenzioni dell'altra persona.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Un termine comune, non una categoria clinica",
                                    List.of(
                                            "Il termine viene spesso usato online per interpretare il ritorno di un ex partner con messaggi affettuosi, promesse, scuse o richieste di riconciliazione. Le fonti clinico-divulgative precisano però che non è una diagnosi o un concetto psicologico formalmente riconosciuto.",
                                            "Per questo è più prudente descrivere eventi e sequenze. Spazio Test non decide se la persona volesse manipolare, riprendere il controllo, riparare sinceramente il rapporto o gestire una questione pratica."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le aree esplorate",
                                    "Riavvicinamento e persistenza devono restare distinti",
                                    List.of(
                                            "Il questionario usa 12 item originali e due aree editoriali. La prima raccoglie proposte e gesti di riavvicinamento; la seconda osserva se i contatti proseguivano o cambiavano forma dopo distanza, mancata risposta o rifiuto.",
                                            "Le aree non sono fattori validati. Una frequenza alta di riavvicinamenti non prova pressione, e una frequenza alta di persistenza non rivela da sola motivazioni, pericolo o un reato."
                                    ),
                                    List.of(
                                            "Tentativi e proposte di riavvicinamento: ricontatti, richieste di riprendere il rapporto, promesse, messaggi affettuosi, regali e proposte di incontro.",
                                            "Persistenza dopo distanza, silenzio o rifiuto: contatti ripetuti, cambio di canale, ricorso a terze persone o nuove richieste dopo un confine."
                                    )
                            ),
                            new GuideSection(
                                    "Scala di risposta",
                                    "Perché si chiede quante volte è accaduto",
                                    List.of(
                                            "Eventi come un regalo o il coinvolgimento di un'altra persona non hanno un insieme chiaro di occasioni rispetto al quale rispondere “quasi sempre”. Il test usa quindi Mai, Una volta, Poche volte, Diverse volte e Molte volte.",
                                            "Sono categorie ordinali editoriali, non intervalli numerici standardizzati. La stessa etichetta può essere interpretata diversamente per messaggi, incontri o regali e dovrà essere studiata con interviste cognitive e dati pilota."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni utili",
                                    "Riconciliazione, hoovering e contatto indesiderato non sono sinonimi",
                                    List.of(
                                            "Una riconciliazione può includere scuse, cambiamenti verificabili e contatti reciproci rispettosi di un rifiuto. L'etichetta hoovering viene invece usata quando il riavvicinamento è interpretato come parte di un andamento manipolativo, ma un questionario compilato da una sola persona non può accertare tale intenzione.",
                                            "Breadcrumbing riguarda soprattutto contatti intermittenti che mantengono aspettative; orbiting indica presenza social senza contatto diretto; stalking e abuso post-separazione hanno perimetri più seri e specifici. Questi concetti possono sovrapporsi, ma non vanno dedotti l'uno dall'altro."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Le evidenze riguardano soprattutto costrutti vicini",
                                    List.of(
                                            "Uno studio condotto da ricercatori di università italiane ha esaminato telefonate, messaggi, minacce e invio di oggetti da parte di adulti lasciati nei sei mesi precedenti. Altri studi hanno analizzato tentativi persistenti di riconciliazione e unwanted pursuit, soprattutto dalla prospettiva di chi agisce e in campioni nordamericani o studenteschi.",
                                            "Non è stata individuata una scala peer-reviewed specifica per l'hoovering ricevuto, italiana o internazionale. Le fonti aiutano a delimitare gli eventi e le cautele, ma non validano item, aree, ancore, soglie o risultati di Spazio Test."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto e alternative",
                                    "Sequenza, reciprocità e necessità pratiche cambiano la lettura",
                                    List.of(
                                            "Considera se il rapporto era stato concluso chiaramente, se desideravi il contatto, come avevi risposto e che cosa accadeva dopo un rifiuto. Scuse sincere, una riconciliazione reciproca, figli, lavoro, beni condivisi o oggetti da restituire possono richiedere contatti senza costituire hoovering.",
                                            "Promesse e dichiarazioni non dimostrano da sole né cambiamento né inganno. Coerenza nel tempo, responsabilità, libertà di scegliere e rispetto dei confini sono informazioni contestuali che la barra non può riassumere."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Un singolo episodio può contare più della media",
                                    List.of(
                                            "Minacce, paura, presenza fisica indesiderata, sorveglianza o contatti che continuano nonostante limiti chiari meritano attenzione indipendentemente dall'etichetta e dal risultato. Non è necessario affrontare direttamente la persona se potrebbe aumentare il pericolo.",
                                            "Puoi valutare confini, privacy e supporto con persone fidate, professionisti o servizi competenti. In caso di pericolo immediato chiama il 112; se sei una donna e vivi violenza o stalking, il 1522 è gratuito, attivo 24 ore su 24 e disponibile anche via chat."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 12 item originali, due aree editoriali e una scala di occorrenza riferita ai primi sei mesi dopo una conclusione o richiesta di distanza. Non dimostra hoovering, manipolazione, abuso o stalking, non attribuisce intenzioni e non sostituisce un supporto professionale.",
                    "La guida sposta l'attenzione dal nome colloquiale hoovering alla differenza fra un tentativo di riconciliazione e contatti che proseguono dopo una richiesta di distanza. Mette al centro la risposta ai confini espressi e la sicurezza, senza dedurre sincerità, manipolazione o pericolo dal numero di ricontatti.",
                    List.of(
                            new GuideReference(
                                    "What Is Hoovering? — Cleveland Clinic",
                                    "https://health.clevelandclinic.org/hoovering",
                                    "Pagina clinico-divulgativa consultata per l'uso corrente del termine e la sua natura non clinica; non definisce fattori, soglie o valutazioni individuali."
                            ),
                            new GuideReference(
                                    "When Love Just Ends — Civilotti e colleghi",
                                    "https://doi.org/10.3389/fpsyg.2021.662237",
                                    "Studio di ricercatori di università italiane consultato per comportamenti dopo una rottura recente; prospettiva di chi agisce, eventi eterogenei e nessuna scala sull'hoovering ricevuto."
                            ),
                            new GuideReference(
                                    "Persistence of Attempts to Reconcile a Terminated Romantic Relationship — Cupach e colleghi",
                                    "https://doi.org/10.1080/08934215.2011.613737",
                                    "Studio consultato per la persistenza dei tentativi di riconciliazione; modello motivazionale e prospettiva di chi agisce non consentono inferenze sull'ex partner."
                            ),
                            new GuideReference(
                                    "Breaking Up Is Hard to Do: Unwanted Pursuit Behaviors — Langhinrichsen-Rohling e colleghi",
                                    "https://doi.org/10.1891/0886-6708.15.1.73",
                                    "Studio statunitense consultato per l'eterogeneità dei contatti post-rottura; campione studentesco e costrutto più ampio non validano il test."
                            ),
                            new GuideReference(
                                    "Relational Goal Pursuit Theory of Intimate Partner Obsessive Relational Intrusion — Brownhalls e colleghi",
                                    "https://doi.org/10.1177/0886260518822339",
                                    "Studio nordamericano consultato per tentativi ripetuti e indesiderati; riguarda chi agisce e un fenomeno più ampio, senza equivalenza con l'hoovering."
                            ),
                            new GuideReference(
                                    "Technology-Facilitated Abuse in Intimate Relationships — Rogers e colleghi",
                                    "https://doi.org/10.1177/15248380221090218",
                                    "Scoping review consultata per canali digitali, contatti post-separazione e sicurezza; definizioni eterogenee e nessuna equivalenza tra ricontatto e abuso."
                            ),
                            new GuideReference(
                                    "Violenza dentro e fuori la famiglia — Istat",
                                    "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-fenomeno/violenza-dentro-e-fuori-la-famiglia/il-numero-delle-vittime-e-le-forme-di-violenza/",
                                    "Fonte istituzionale italiana consultata per distinguere stalking e violenza psicologica; dati sulle donne non sono soglie o valutazioni per l'app."
                            ),
                            new GuideReference(
                                    "1522 — Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Pagina ufficiale consultata per destinatari, gratuità, disponibilità continuativa e orientamento territoriale; il servizio non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "compatibilita-coppia",
                    "compatibilita-coppia",
                    "Compatibilità di coppia",
                    "Compatibilità di coppia: differenze, accordi e contesto",
                    "Compatibilità di coppia: cosa significa | Spazio Test",
                    "Che cosa può indicare la compatibilità percepita, quali ambiti considerare e perché un risultato individuale non è un verdetto sulla relazione.",
                    "La compatibilità di coppia non richiede di essere uguali o di non discutere mai. Riguarda il modo in cui differenze, bisogni e progetti risultano conciliabili nella relazione concreta; una sola persona può però descriverne soltanto la propria percezione.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Compatibilità non significa somiglianza perfetta",
                                    List.of(
                                            "Nella ricerca non esiste un'unica definizione di compatibilità romantica. Adattamento, qualità e soddisfazione di coppia vengono misurati con strutture diverse e non sono sinonimi perfetti.",
                                            "Partner con caratteristiche differenti possono costruire accordi soddisfacenti, mentre somiglianze apparenti non garantiscono ascolto, reciprocità o rispetto. Per questo è più utile osservare ambiti concreti che cercare un'etichetta complessiva."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le aree esplorate",
                                    "Otto ambiti, senza una gerarchia universale",
                                    List.of(
                                            "Il questionario usa 32 item originali e otto aree editoriali da quattro item. La struttura integra domini ricorrenti nella DAS studiata in Italia, nella Relationship Quality Interview e nelle ricerche su comunicazione, obiettivi, intimità e denaro, ma non riproduce nessuno di questi strumenti.",
                                            "Le aree hanno peso uguale solo per rendere trasparente il calcolo. Nella vita reale possono avere importanza diversa per persone e coppie differenti; una media non annulla un confine o una divergenza decisiva."
                                    ),
                                    List.of(
                                            "Valori, impegno e progetti futuri.",
                                            "Comunicazione e comprensione reciproca.",
                                            "Conflitto, riparazione e soluzione dei problemi.",
                                            "Sostegno emotivo e responsività.",
                                            "Affetto, intimità e confini.",
                                            "Vita quotidiana, ruoli e responsabilità.",
                                            "Denaro e decisioni materiali.",
                                            "Tempo condiviso, socialità e autonomia."
                                    )
                            ),
                            new GuideSection(
                                    "Come leggere il risultato",
                                    "Una prospettiva individuale, non la voce della coppia",
                                    List.of(
                                            "Chi compila risponde in base a ciò che ha osservato negli ultimi tre mesi, o nell'intera relazione se più recente. Il partner potrebbe descrivere gli stessi episodi in modo diverso e il test non misura concordanza tra le due prospettive.",
                                            "Le barre trasformano le risposte da 1–5 a 0–100 per facilitarne la lettura. Non sono percentuali di compatibilità, probabilità che la relazione duri, confronti normativi o indicazioni su ciò che dovresti decidere."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Differenze e conflitti",
                                    "Conta anche come una differenza viene gestita",
                                    List.of(
                                            "La meta-analisi sulla comunicazione di coppia trova associazioni affidabili ma piccole con la qualità relazionale successiva. Una singola valutazione della comunicazione ha quindi un potere predittivo modesto e non autorizza conclusioni sul futuro della coppia.",
                                            "Un disaccordo può essere compatibile con una buona relazione quando resta possibile ascoltarsi, fare pause, assumersi responsabilità e cercare accordi. Al contrario, un accordo ottenuto attraverso paura, pressione o rinuncia sistematica non equivale a compatibilità."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Intimità e vita pratica",
                                    "Non esiste un unico modello corretto di coppia",
                                    List.of(
                                            "Affetto e intimità possono includere modalità diverse e non richiedono attività sessuale. È più informativo osservare se desideri e limiti possono essere comunicati senza pressione che confrontare la coppia con una frequenza ideale.",
                                            "Convivenza, distanza, figli, lavoro, salute e risorse economiche modificano le possibilità concrete. La compatibilità pratica riguarda chiarezza e negoziazione degli accordi, non divisioni identiche, reddito elevato o ruoli prestabiliti."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Le fonti orientano i domini, non validano questo test",
                                    List.of(
                                            "Studi italiani hanno esaminato la struttura della Dyadic Adjustment Scale in coppie prevalentemente coniugate. La Relationship Quality Interview ha invece distinto cinque domini attraverso un'intervista, e meta-analisi internazionali hanno studiato comunicazione, obiettivi condivisi, intimità e fattori finanziari.",
                                            "Non è stata individuata una validazione italiana di una misura identica alla compatibilità proposta qui. Differenze di campione, cultura, forma relazionale e metodo impediscono di trasferire fattori, item, norme o soglie alle otto aree di Spazio Test."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Una barra positiva non rende sicura una relazione",
                                    List.of(
                                            "Il test non valuta violenza, controllo coercitivo o consenso. Minacce, paura, isolamento, sorveglianza, pressione sessuale o economica e confini non rispettati meritano attenzione indipendentemente dal punteggio e non vengono compensati da altri ambiti positivi.",
                                            "Puoi cercare supporto individuale anche senza coinvolgere il partner, soprattutto se un confronto potrebbe aumentare il pericolo. In caso di pericolo immediato chiama il 112; se sei una donna che vive violenza o stalking, il 1522 è gratuito, attivo 24 ore su 24 e disponibile anche via chat."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 32 item originali, otto aree editoriali e una scala di rappresentatività riferita alla relazione attuale. Descrive la prospettiva di chi compila, non stabilisce compatibilità oggettiva, durata o sicurezza e non prescrive decisioni sulla relazione.",
                    "La guida mette in fila domini concreti, come comunicazione, conflitto, sostegno e scelte quotidiane, per rendere discutibili differenze e accordi. Ricorda che la risposta di una persona descrive la sua prospettiva e non stabilisce da sola la compatibilità della coppia o il punto di vista del partner.",
                    List.of(
                            new GuideReference(
                                    "Psychometrical Properties of the Dyadic Adjustment Scale with Italian Couples — Garbarini e colleghi",
                                    "https://iris.unito.it/handle/2318/150383",
                                    "Studio psicometrico su 896 partecipanti italiani consultato per consenso, soddisfazione, coesione ed espressione affettiva; la DAS e il campione prevalentemente coniugato non validano le otto aree dell'app."
                            ),
                            new GuideReference(
                                    "La Dyadic Adjustment Scale: una misura dell'adattamento di coppia — Gentili e colleghi",
                                    "https://www.minervamedica.it/it/riviste/minerva-psychiatry/articolo.php?cod=R17Y2002N02A0107",
                                    "Precedente contributo italiano consultato per adattamento e misurazione diadica; non autorizza il trasferimento di item, soglie o interpretazioni."
                            ),
                            new GuideReference(
                                    "The Relationship Quality Interview — Lawrence e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/21280953/",
                                    "Studio consultato per i domini di intimità emotiva, sessualità, sostegno, potere e conflitto; usa un'intervista e coppie sposate statunitensi, non un questionario di compatibilità."
                            ),
                            new GuideReference(
                                    "Does couple communication predict later relationship quality and dissolution? — Kanter e colleghi",
                                    "https://doi.org/10.1111/jomf.12804",
                                    "Meta-analisi di 64 studi diadici consultata per comunicazione e limiti predittivi; gli effetti medi piccoli non consentono previsioni sulla singola coppia."
                            ),
                            new GuideReference(
                                    "Goal interdependence and couples' relationship satisfaction — Toma e colleghi",
                                    "https://doi.org/10.1177/02654075221128994",
                                    "Meta-analisi consultata per congruenza, sostegno e conflitto tra obiettivi; associazioni di gruppo non definiscono valori corretti o compatibilità individuale."
                            ),
                            new GuideReference(
                                    "Couples' sexual communication and satisfaction — Mallory e colleghi",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC9153093/",
                                    "Meta-analisi consultata per qualità della comunicazione intima; non implica attività sessuale, una frequenza ideale o causalità individuale."
                            ),
                            new GuideReference(
                                    "Financial factors and couple relationship satisfaction — Wilmarth e colleghi",
                                    "https://doi.org/10.1080/01926187.2025.2610780",
                                    "Revisione sistematica di 29 studi consultata per il dominio economico; eterogeneità e pubblicazione recente non definiscono soglie o consigli finanziari."
                            ),
                            new GuideReference(
                                    "1522 — Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Pagina ufficiale consultata per destinatari, gratuità, disponibilità continuativa e orientamento territoriale; il servizio non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "relazione-dannosa-benessere",
                    "relazione-dannosa-benessere",
                    "Relazione e benessere",
                    "Quando una relazione incide sul benessere: segnali, contesto e sicurezza",
                    "Relazione e benessere: segnali da osservare | Spazio Test",
                    "Come osservare rispetto, confini, controllo, paura, reciprocità e impatto senza assegnare diagnosi o etichette automatiche alla relazione.",
                    "«Relazione tossica» è un'espressione colloquiale, non una diagnosi né un verdetto. È più utile osservare comportamenti concreti, ripetizione, conseguenze, libertà di scelta e condizioni di sicurezza, senza aspettare che una media confermi ciò che è già importante.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Non serve un'etichetta per osservare ciò che accade",
                                    List.of(
                                            "Conflitti, stress e incompatibilità possono pesare sul benessere, ma non sono equivalenti a controllo, coercizione o violenza. La differenza non dipende da una parola sola: contano comportamenti, contesto, possibilità di dissentire e conseguenze concrete.",
                                            "Il questionario collegato descrive soltanto ciò che una persona riferisce su una relazione scelta. Non ricostruisce i fatti, non misura il partner e non decide se restare, separarsi o confrontarlo."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le aree esplorate",
                                    "Sei lenti editoriali, non criteri clinici",
                                    List.of(
                                            "I 24 item originali sono distribuiti in sei aree da quattro item. Le aree rendono leggibile il profilo, ma non sono fattori validati e hanno uguale peso solo per trasparenza di calcolo.",
                                            "L'ordine del risultato resta teorico: differenze minime tra barre non stabiliscono una graduatoria di importanza. Un episodio serio può meritare attenzione anche quando l'area o la media complessiva sono contenute."
                                    ),
                                    List.of(
                                            "Rispetto e svalutazione.",
                                            "Autonomia, privacy e consenso.",
                                            "Controllo, isolamento e risorse.",
                                            "Paura, pressione e conseguenze nel confronto.",
                                            "Reciprocità, responsabilità e riparazione.",
                                            "Impatto percepito sul benessere."
                                    )
                            ),
                            new GuideSection(
                                    "Conflitto e danno",
                                    "Un disaccordo non è automaticamente una dinamica dannosa",
                                    List.of(
                                            "In una relazione possono esserci divergenze, emozioni intense e riparazioni imperfette. È informativo osservare se rimane possibile dire no, fare una pausa, mantenere contatti e risorse, esprimere un bisogno e tornare sull'accaduto senza minacce o ritorsioni.",
                                            "Stress, salute, lavoro o difficoltà economiche possono influire sulle interazioni, ma non rendono accettabili coercizione, sorveglianza, isolamento, umiliazione o violazioni del consenso."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Autonomia e sicurezza",
                                    "Quando controllo e paura richiedono una lettura separata",
                                    List.of(
                                            "Istat ed EIGE includono nella violenza psicologica comportamenti come denigrazione, intimidazione, isolamento e controllo. Queste definizioni orientano il linguaggio, ma il test non è uno screening validato e non può accertare abuso o prevedere pericolo.",
                                            "Minacce, pressione sessuale, limitazioni economiche, sorveglianza o paura di una reazione non vengono compensate da altre parti positive del rapporto. La sicurezza va considerata indipendentemente dalla barra generale."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Benessere percepito",
                                    "L'impatto è reale anche quando la causa non è dimostrata",
                                    List.of(
                                            "Autodubbio, allerta, difficoltà di concentrazione e rinunce possono accompagnare tensioni relazionali. Le associazioni osservate nella ricerca non dimostrano però che la relazione sia l'unica causa né permettono di diagnosticare ansia, depressione o trauma.",
                                            "Può aiutare annotare episodi, contesto, frequenza e conseguenze soltanto se farlo è sicuro. Una conversazione con una persona fidata o un professionista può offrire prospettiva senza richiedere subito una decisione definitiva."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esempio guidato",
                                    "Una scelta quotidiana: distinguere disaccordo e controllo",
                                    List.of(
                                            "Immagina di voler incontrare un'amica o un amico. Un disaccordo sull'orario può essere discusso; richieste ripetute di mostrare i messaggi, minacce o ostacoli ai contatti riguardano invece privacy, libertà e sicurezza. Lo scenario non accerta che cosa sia accaduto nella tua relazione né attribuisce intenzioni all'altra persona.",
                                            "Per orientarti, considera se puoi dire no, mantenere contatti e scegliere senza temere conseguenze. Anche un solo episodio che ti fa temere per la sicurezza merita attenzione indipendentemente dal risultato del test. Se temi una reazione, evita di affrontare la persona o conservare appunti accessibili: chiedi un confronto riservato a un servizio competente quando puoi farlo in sicurezza."
                                    ),
                                    List.of(
                                            "Quale comportamento concreto hai osservato e quale possibilità di scelta avevi?",
                                            "Dire no o cercare supporto avrebbe potuto esporre te o altre persone a conseguenze?",
                                            "Se hai bisogno di aiuto, valuta un contatto sicuro con un servizio competente; in pericolo immediato chiama il 112."
                                    )
                            ),
                            new GuideSection(
                                    "Come leggere il risultato",
                                    "Una media non annulla un episodio importante",
                                    List.of(
                                            "Le risposte da 1 a 5 vengono mediate e trasformate in barre da 0 a 100. Le barre non sono percentuali di danno, abuso, sicurezza, gravità o probabilità e le soglie LOW, MIXED, FOCUSED e BROAD sono editoriali.",
                                            "Il profilo complessivo descrive la distribuzione tra aree; le schede specifiche aiutano a tornare ai comportamenti. Se una risposta riguarda violenza, coercizione o paura, considera quell'esperienza per ciò che è, senza attendere un punteggio elevato."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Le fonti orientano, non validano questo test",
                                    List.of(
                                            "Una validazione italiana dell'EAPA-P e fonti istituzionali aiutano a delimitare comportamenti di pressione, manipolazione e controllo. Revisioni internazionali mostrano però che anche gli strumenti di screening esistenti hanno limiti e non autorizzano il trasferimento di item o soglie.",
                                            "Non esistono dati che validino questi 24 item, le sei aree o le interpretazioni negli adulti italiani. Popolazioni prevalentemente femminili, campioni online e definizioni differenti limitano ulteriormente la trasferibilità."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Cercare aiuto senza aumentare il pericolo",
                                    List.of(
                                            "Puoi chiedere un confronto individuale senza coinvolgere il partner. Se temi una reazione, evita confronti, raccolta di prove o cambiamenti visibili che potrebbero aumentare il pericolo e valuta un piano con un servizio competente.",
                                            "In caso di pericolo immediato chiama il 112. Se sei una donna che vive violenza o stalking, il 1522 offre orientamento gratuito, è attivo 24 ore su 24 ed è disponibile anche via chat."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato è un'autovalutazione informativa originale e non validata. Non stabilisce se la relazione sia tossica, abusante, sicura o da interrompere, non accerta fatti, intenzioni o colpe e non sostituisce supporto professionale o servizi di emergenza.",
                    "La guida sostituisce l'etichetta generica di relazione tossica con sei osservazioni separate su rispetto, confini, controllo, paura, reciprocità e impatto sul benessere. Ricorda che paura e sicurezza meritano attenzione anche quando la media delle risposte è contenuta, senza chiedere al questionario un verdetto sulla relazione.",
                    List.of(
                            new GuideReference(
                                    "Italian Validation of the Scale of Psychological Abuse in Intimate Partner Violence — Lausi e colleghi",
                                    "https://doi.org/10.3390/ijerph182312717",
                                    "Validazione italiana consultata per il perimetro di pressione, manipolazione e controllo; strumento, fattori, item e punteggi non vengono trasferiti."
                            ),
                            new GuideReference(
                                    "Definizioni e indicatori sulla violenza psicologica — Istat",
                                    "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/",
                                    "Fonte italiana consultata per denigrazione, isolamento, controllo, intimidazione e restrizioni economiche; il perimetro riguarda donne e coppia."
                            ),
                            new GuideReference(
                                    "Psychological violence — EIGE",
                                    "https://eige.europa.eu/publications-resources/thesaurus/terms/1241?language_content_entity=en",
                                    "Definizione europea consultata per pattern, coercizione, minacce, isolamento e umiliazione; non è una misura individuale e può essere aggiornata."
                            ),
                            new GuideReference(
                                    "Violence against women — World Health Organization",
                                    "https://www.who.int/health-topics/violence-against-women",
                                    "Fonte istituzionale consultata per danno psicologico, coercizione e comportamenti controllanti; riguarda soprattutto violenza contro le donne."
                            ),
                            new GuideReference(
                                    "Evaluation of IPV screening instruments: a COSMIN-based systematic review — Li e colleghi",
                                    "https://doi.org/10.1371/journal.pone.0310297",
                                    "Revisione consultata per i limiti di validità di contenuto e criterio degli strumenti di screening disponibili; non valida il questionario dell'app."
                            ),
                            new GuideReference(
                                    "The Trauma and Mental Health Impacts of Coercive Control — Lohmann e colleghi",
                                    "https://doi.org/10.1177/15248380231162972",
                                    "Meta-analisi consultata per associazioni tra controllo coercitivo e salute mentale; i disegni osservazionali non dimostrano causalità nel singolo caso."
                            ),
                            new GuideReference(
                                    "Marital Quality and Personal Well-Being: A Meta-Analysis — Proulx e colleghi",
                                    "https://doi.org/10.1111/j.1741-3737.2007.00393.x",
                                    "Meta-analisi consultata per l'associazione tra qualità relazionale e benessere; campioni soprattutto coniugati e nessuna inferenza causale individuale."
                            ),
                            new GuideReference(
                                    "1522 — Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Pagina istituzionale italiana consultata per destinatari, gratuità, continuità e orientamento; non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "triangolazione-relazionale",
                    "triangolazione-subita",
                    "Triangolazione relazionale",
                    "Triangolazione relazionale: quando una terza persona entra nella dinamica",
                    "Triangolazione relazionale: significato e segnali | Spazio Test",
                    "Che cosa indica il termine triangolazione relazionale, quali comportamenti osservare e come distinguere pressione, supporto e mediazione concordata.",
                    "La triangolazione relazionale è un'etichetta ampia per situazioni in cui una terza persona entra nella comunicazione o nella tensione tra due persone. Il significato non dipende dalla sola presenza di qualcuno: contano accordi, trasparenza, ripetizione, funzione e impatto sul confronto diretto.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Una configurazione, non una diagnosi",
                                    List.of(
                                            "Nella teoria sistemica, triangolazione può descrivere il coinvolgimento di una terza persona nella tensione tra due membri di una relazione. Nella ricerca romantica si studiano anche comportamenti che evocano confronti o gelosia, ma questi filoni non coincidono e non definiscono un disturbo.",
                                            "Il questionario usa il termine in senso descrittivo e limitato: osserva messaggi indiretti, confronti, schieramenti e confini legati a terze persone. Non può stabilire intenzioni, tradimento, manipolazione o chi abbia ragione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le aree esplorate",
                                    "Quattro lenti editoriali sui comportamenti riferiti",
                                    List.of(
                                            "I 20 item originali sono distribuiti in quattro aree da cinque item e presentati in ordine intercalato. Le aree organizzano il feedback, non sono fattori validati o sottotipi scientifici della triangolazione.",
                                            "Le barre hanno uguale peso e restano nell'ordine teorico. Differenze piccole tra aree non stabiliscono quale dinamica sia dominante e una media bassa non annulla un episodio importante."
                                    ),
                                    List.of(
                                            "Comunicazione indiretta e mediazione.",
                                            "Confronti e rivalità.",
                                            "Schieramenti e coalizioni.",
                                            "Ambiguità e pressione legata a terze persone."
                                    )
                            ),
                            new GuideSection(
                                    "Che cosa non basta",
                                    "Supporto e terze persone possono avere funzioni diverse",
                                    List.of(
                                            "Parlare con una persona fidata, chiedere consiglio o usare una mediazione scelta da entrambi può proteggere e facilitare il dialogo. Anche amicizie, legami familiari e relazioni consensualmente non monogame non indicano di per sé pressione o violazione dei confini.",
                                            "Diventa utile guardare se il coinvolgimento è trasparente e concordato, se apre o chiude il confronto e se le opinioni altrui vengono usate per informare oppure per rendere impossibile una posizione diversa."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Sequenza e contesto",
                                    "Osservare che cosa accade prima e dopo",
                                    List.of(
                                            "Un confronto isolato può nascere da goffaggine, stress o un tentativo maldestro di spiegarsi. La ripetizione dopo conflitti, la segretezza, il mancato rispetto di richieste chiare e l'effetto sulla libertà di parlare offrono informazioni contestuali più utili dell'etichetta.",
                                            "Può aiutare annotare il comportamento concreto, la persona coinvolta, l'accordo esistente e la risposta ricevuta quando chiedi chiarezza. Questo non trasforma un diario in una prova delle intenzioni altrui, ma rende l'esperienza meno vaga."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Come leggere il risultato",
                                    "Frequenze editoriali, non una percentuale di manipolazione",
                                    List.of(
                                            "Le risposte da 1 a 5 vengono mediate e trasformate in barre da 0 a 100. Le barre non sono percentuali di triangolazione, abuso, certezza, rischio o gravità e le soglie LOW, MIXED, FOCUSED e BROAD sono scelte editoriali.",
                                            "Il profilo complessivo descrive come le frequenze si distribuiscono tra le quattro lenti. Il risultato non stabilisce la qualità complessiva della relazione, una violazione degli accordi o quale decisione prendere."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Le fonti sono pertinenti ma indirette",
                                    List.of(
                                            "Il TRI studia soprattutto il coinvolgimento dei figli nei conflitti genitoriali, mentre gli studi sull'induzione della gelosia osservano principalmente chi mette in atto quei comportamenti. Una validazione italiana della gelosia romantica riguarda invece pensieri, emozioni e azioni di chi risponde, non l'esposizione a terze persone nel partner.",
                                            "Non è stata individuata una misura italiana o europea validata che coincida con questi 20 item recipient-side. Le fonti orientano definizioni e limiti, ma non validano aree, soglie o restituzioni di Spazio Test."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "L'impatto conta anche senza un'etichetta",
                                    List.of(
                                            "Se queste dinamiche ti fanno soffrire o limitano la possibilità di esprimere bisogni e confini, puoi parlarne con una persona fidata o un professionista. Un confronto con la persona coinvolta è solo una possibilità e non è necessario quando temi conseguenze o non ti senti al sicuro.",
                                            "Paura, isolamento, minacce, coercizione o violenza vanno considerate indipendentemente dal risultato. In caso di pericolo immediato chiama il 112; se sei una donna che vive violenza o stalking, il 1522 offre orientamento gratuito ed è disponibile anche via chat."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 20 item originali, quattro lenti editoriali e una finestra di tre mesi riferita a una sola relazione sentimentale attuale o recente. È informativo e non validato: non accerta triangolazione intenzionale, manipolazione, abuso, infedeltà, accordi violati, colpa o diagnosi.",
                    "La guida distingue il coinvolgimento di una terza persona come supporto o mediazione concordata dalle situazioni in cui confronti, messaggi indiretti o richieste di schieramento rendono più difficile il dialogo diretto. Accordi e contesto restano necessari per interpretare l'episodio, senza dedurre un'intenzione manipolativa.",
                    List.of(
                            new GuideReference(
                                    "The Triangulation in Relationships Inventory (TRI) — Bresin e colleghi",
                                    "https://doi.org/10.1037/cfp0000094",
                                    "Sviluppo del TRI consultato per forme di coinvolgimento di una terza persona; riguarda soprattutto conflitti genitoriali riferiti retrospettivamente e non valida il test di coppia."
                            ),
                            new GuideReference(
                                    "The Motivations and Behaviors of Jealousy Induction — Mattingly e colleghi",
                                    "https://doi.org/10.1007/s12144-012-9144-3",
                                    "Studio consultato per comportamenti e motivazioni di induzione della gelosia; prospettiva di chi agisce e campione soprattutto studentesco limitano il trasferimento."
                            ),
                            new GuideReference(
                                    "Jealousy and the use of relational influence strategies — Mandal e colleghi",
                                    "https://doi.org/10.7366/1896180020153306",
                                    "Studio polacco consultato come evidenza europea su gelosia e strategie di influenza; disegno correlazionale e prospettiva actor-side non validano l'app."
                            ),
                            new GuideReference(
                                    "Why do people use jealousy induction? — Kaufman-Parks e colleghi",
                                    "https://doi.org/10.1177/0265407518802451",
                                    "Studio consultato per associazioni relazionali e violenza di coppia; dati trasversali e regionali non dimostrano causalità o intenzione individuale."
                            ),
                            new GuideReference(
                                    "Validation of the Italian brief Multidimensional Jealousy Scale — Diotaiuti e colleghi",
                                    "https://doi.org/10.3389/fpsyg.2022.1013584",
                                    "Validazione italiana consultata per il contesto nazionale della gelosia romantica; misura il rispondente e non l'esposizione a comportamenti del partner."
                            ),
                            new GuideReference(
                                    "Definizioni e indicatori sulla violenza psicologica — Istat",
                                    "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/",
                                    "Fonte istituzionale italiana consultata per distinguere controllo, isolamento e denigrazione; non definisce la triangolazione e il perimetro riguarda soprattutto le donne."
                            ),
                            new GuideReference(
                                    "1522 — Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Pagina ufficiale italiana consultata per destinatari, gratuità e orientamento; non è evidenza sul costrutto e non sostituisce il 112."
                            )
                    )
            ),
            new InformationGuide(
                    "invalidazione-emotiva",
                    "invalidazione-emotiva-subita",
                    "Invalidazione emotiva",
                    "Invalidazione emotiva: riconoscere le risposte che sminuiscono ciò che provi",
                    "Invalidazione emotiva: significato e segnali | Spazio Test",
                    "Che cos'è l'invalidazione emotiva percepita, come distinguerla da disaccordo e confini e perché contesto, ripetizione e riparazione contano.",
                    "L'invalidazione emotiva descrive risposte vissute come comunicazioni che un'emozione sia sbagliata, esagerata, irrilevante o non degna di ascolto. Non ogni incomprensione o disaccordo ha questo significato: contano ciò che accade, quanto si ripete e se rimane possibile chiarire e riparare.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "L'emozione può essere riconosciuta senza dare ragione su tutto",
                                    List.of(
                                            "Validare significa riconoscere che un'emozione esiste e può essere comprensibile dal punto di vista di chi la prova. Non obbliga a condividere la ricostruzione dei fatti, approvare una decisione o accettare urla, insulti, minacce o altri comportamenti dannosi.",
                                            "L'invalidazione percepita riguarda invece risposte che comunicano o sembrano comunicare che l'emozione sia sbagliata, inappropriata o non importante. È un'esperienza interpersonale: il questionario descrive la percezione di chi compila e non può leggere le intenzioni dell'altra persona."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le aree esplorate",
                                    "Tre lenti editoriali per tornare ai comportamenti",
                                    List.of(
                                            "I 18 item originali sono distribuiti in tre aree da sei item. La ricerca sulla PIES sostiene prevalentemente una struttura unidimensionale: le aree di Spazio Test servono soltanto a organizzare il feedback e non sono sottoscale validate o tipi clinici di invalidazione.",
                                            "Le barre hanno uguale peso per trasparenza e restano nell'ordine teorico. Differenze piccole non definiscono quale ambito sia più importante e una media contenuta non annulla un episodio che ha avuto un impatto significativo."
                                    ),
                                    List.of(
                                            "Minimizzazione e mancato ascolto.",
                                            "Giudizio e correzione dell'emozione.",
                                            "Rifiuto dell'espressione emotiva."
                                    )
                            ),
                            new GuideSection(
                                    "Disaccordo e confini",
                                    "Che cosa non basta per parlare di invalidazione",
                                    List.of(
                                            "Due persone possono ricordare un fatto in modo diverso, non condividere una valutazione o provare emozioni differenti. Anche chiedere una pausa, dichiarare di non avere risorse in quel momento o porre un limite a un comportamento aggressivo può essere rispettoso, soprattutto quando viene spiegato e il dialogo può riprendere.",
                                            "La PIES originale include esperienze ampie come non sentirsi rispecchiati o sostenuti. Per ridurre ambiguità, il questionario dell'app non attribuisce punteggio al semplice mancato accordo, al mancato schieramento o al fatto che l'altra persona non provi la stessa emozione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Pattern e contesto",
                                    "Osservare sequenza, ripetizione e riparazione",
                                    List.of(
                                            "Un episodio può nascere da fretta, stress, incomprensione o differenze comunicative. Può essere utile osservare quale emozione stavi condividendo, come è stata espressa, che risposta hai ricevuto e se in seguito la persona ha cercato di capire o riconoscere l'impatto.",
                                            "Quando minimizzazione, giudizio o chiusura si ripetono, può diventare più difficile parlare apertamente o chiedere supporto. Questa possibilità non dimostra una strategia manipolativa e non consente di attribuire una causa unica a eventuale sofferenza."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Come leggere il risultato",
                                    "Frequenze editoriali, non una percentuale di invalidazione",
                                    List.of(
                                            "Le risposte da 1 a 5 vengono mediate e trasformate in barre da 0 a 100. Le barre non sono percentuali di invalidazione, abuso, gravità, certezza o rischio e le soglie LOW, MIXED, FOCUSED e BROAD sono scelte editoriali.",
                                            "Il profilo complessivo descrive la distribuzione tra le tre lenti; le schede specifiche riportano ai comportamenti. Il risultato non stabilisce chi abbia ragione, se la relazione sia sana o abusante, né che cosa dovresti fare."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Le fonti orientano, ma non validano questo questionario",
                                    List.of(
                                            "La PIES è stata sviluppata in più studi statunitensi e valutata anche in un campione portoghese, con risultati che sostengono un costrutto unitario. Studi quotidiani e sperimentali suggeriscono associazioni con l'esperienza emotiva, ma non spiegano automaticamente ciò che avviene in una relazione specifica.",
                                            "Sono disponibili dati italiani preliminari depositati dagli autori, ma al momento della ricerca l'articolo di validazione risultava ancora in revisione. Nessuna fonte valida i 18 item, le tre aree, le soglie o le interpretazioni originali di Spazio Test."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Scegliere un confronto che rispetti i tuoi confini",
                                    List.of(
                                            "Se questa esperienza ti fa soffrire o limita la possibilità di esprimerti, puoi parlarne con una persona fidata o un professionista. Un confronto con la persona coinvolta è solo una possibilità e non è necessario quando non ti senti al sicuro o temi conseguenze.",
                                            "Paura, controllo, minacce, coercizione o violenza vanno considerate indipendentemente dal risultato. In caso di pericolo immediato chiama il 112; se sei una donna che vive violenza o stalking, il 1522 offre orientamento gratuito ed è disponibile anche via chat."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 18 item originali, tre lenti editoriali e una finestra di un mese riferita a una sola persona. È informativo e non validato: non accerta invalidazione, manipolazione, abuso, intenzioni, diagnosi o verità dei fatti e non sostituisce supporto professionale.",
                    "La guida separa il riconoscimento di un'emozione dall'accordo sui fatti o dalle scelte di comportamento. Suggerisce di osservare risposta, ripetizione e possibilità di riparazione, così un disaccordo o un confine rispettoso non diventano automaticamente invalidazione.",
                    List.of(
                            new GuideReference(
                                    "The Perceived Invalidation of Emotion Scale (PIES) — Zielinski e Veilleux",
                                    "https://doi.org/10.1037/pas0000584",
                                    "Sviluppo in cinque studi consultato per definizione, finestra attuale e struttura unidimensionale; item, proprietà e punteggi non vengono trasferiti."
                            ),
                            new GuideReference(
                                    "The PIES in a Portuguese sample — Brandão e colleghi",
                                    "https://doi.org/10.1007/s12144-020-01238-6",
                                    "Valutazione psicometrica europea consultata per la struttura unidimensionale; campione e lingua differenti non validano l'app italiana."
                            ),
                            new GuideReference(
                                    "Perceived Emotional Invalidation, Psychological Distress and Relationship Satisfaction in Couples — Brandão",
                                    "https://doi.org/10.1177/00332941241279372",
                                    "Studio diadico portoghese consultato per associazioni relazionali e differenze tra partner; disegno trasversale e misura generale non consentono causalità."
                            ),
                            new GuideReference(
                                    "Perceived Emotion Invalidation Predicts Daily Affect and Stressors — Zielinski e colleghi",
                                    "https://doi.org/10.1080/10615806.2022.2033973",
                                    "Studio quotidiano consultato per il legame preliminare con affetto e stress; campione piccolo e giovane e risultati non uniformi dopo i controlli."
                            ),
                            new GuideReference(
                                    "The who and what of validation — Kuo e colleghi",
                                    "https://doi.org/10.1186/s40479-022-00185-x",
                                    "Esperimento consultato per gli effetti di feedback validanti e invalidanti; la manipolazione breve non rappresenta una relazione né definisce soglie."
                            ),
                            new GuideReference(
                                    "Psychometric properties of the Italian PIES — dataset",
                                    "https://doi.org/10.17632/gx6t7jhjtz.1",
                                    "Dati italiani preliminari consultati per trasferibilità linguistica; il deposito non è una pubblicazione peer-reviewed e non valida il questionario dell'app."
                            ),
                            new GuideReference(
                                    "1522 — Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Pagina ufficiale italiana consultata per destinatari, gratuità e orientamento; non è evidenza sull'invalidazione e non sostituisce il 112."
                            )
                    )
            ),
            new InformationGuide(
                    "disturbo-paranoide-personalita",
                    "tratti-paranoidi-personalita-adulti",
                    "Disturbo paranoide di personalità",
                    "Disturbo paranoide di personalità: sospetto, contesto e valutazione",
                    "Disturbo paranoide di personalità: caratteristiche | Spazio Test",
                    "Una guida ai tratti associati al disturbo paranoide di personalità, ai limiti dell'autovalutazione e all'importanza delle minacce reali e del contesto.",
                    "Il disturbo paranoide di personalità è una categoria clinica descritta da un pattern ampio di sfiducia e sospettosità. Un dubbio, un'esperienza di minaccia o un test online non stabiliscono un disturbo.",
                    List.of(
                            new GuideSection("In breve", "Tratti riferiti e diagnosi richiedono letture diverse",
                                    List.of(
                                            "Cautela e sospetto possono comparire quando le informazioni sono incomplete. Una valutazione clinica considera durata, funzionamento, storia, contesto sociale e spiegazioni alternative, non conta semplicemente le risposte a domande online.",
                                            "L'ICD-11 descrive i disturbi di personalità con una valutazione dimensionale del funzionamento e dei tratti; non conserva una categoria separata di disturbo paranoide di personalità. Il questionario collegato non conferma né esclude una diagnosi."), List.of()),
                            new GuideSection("Esperienze", "Tre lenti editoriali sulle risposte",
                                    List.of(
                                            "Le domande esplorano la lettura di segnali ambigui, la cautela nel condividere o affidarsi e la persistenza dei dubbi dopo chiarimenti. Le tre aree servono a organizzare la lettura, ma non sono fattori psicometrici validati.",
                                            "Le risposte chiedono la frequenza di esperienze negli ultimi sei mesi. Non verificano se un'altra persona avesse intenzioni ostili o se la protezione fosse necessaria."), List.of()),
                            new GuideSection("Contesto", "Un sospetto può rispondere a fatti reali",
                                    List.of(
                                            "Abuso, minacce, discriminazione, bullismo, coercizione, violazioni dei confini e precedenti relazionali possono rendere prudente una persona. Definire un dubbio infondato senza conoscere le circostanze può negare un'esperienza reale di pericolo.",
                                            "Anche trauma, stress, ansia, depressione, altre condizioni cliniche e fattori culturali possono influire sulla fiducia. Il significato di un'esperienza non si ricava dalla sola frequenza con cui viene riferita."), List.of()),
                            new GuideSection("Risultati", "Come leggere barre e profili",
                                    List.of(
                                            "Le risposte da 1 a 5 sono mediate per area e riportate in barre da 0 a 100. Le fasce LOW, MIXED, FOCUSED e BROAD descrivono una distribuzione editoriale: non sono percentuali di disturbo, probabilità, gravità o misure di sicurezza.",
                                            "Un profilo contenuto non esclude un problema in una situazione specifica. Un profilo ampio non dice che i sospetti siano irragionevoli; sono necessari episodi concreti, contesto e dialogo per comprenderli."), List.of()),
                            new GuideSection("Supporto", "Quando parlare con qualcuno",
                                    List.of(
                                            "Se il dubbio o la tensione nelle relazioni causano sofferenza o limitano la vita quotidiana, puoi parlarne con uno psicologo, psicoterapeuta, medico o servizio di salute mentale indipendentemente dal risultato. Un professionista può considerare insieme storia, contesto e bisogni di sicurezza.",
                                            "Se c'è una minaccia attuale, la priorità è la sicurezza: in Italia chiama il 112 in caso di pericolo immediato. Il questionario non valuta emergenze e non sostituisce un aiuto concreto."), List.of()),
                            new GuideSection("Ricerca e limiti", "Fonti utili, test originale non validato",
                                    List.of(
                                            "Una revisione italiana documenta l'eterogeneità delle manifestazioni paranoidi nei disturbi di personalità. La ricerca italiana su un'altra scala di pensieri paranoidi non valida gli item originali di questa app né permette di trasferirne norme o soglie.",
                                            "Le fonti servono a delimitare il tema e a rendere prudente il linguaggio. Questo questionario richiede ancora revisione di esperti e utenti, interviste cognitive, pilota e studi psicometrici prima di qualsiasi affermazione di affidabilità o validità."), List.of())
                    ),
                    "Questionario originale per adulti, informativo e non validato. Non stabilisce disturbo paranoide di personalità, fondatezza dei sospetti, intenzioni altrui o sicurezza. Le soglie sono editoriali.",
                    "La guida distingue esperienze riferite, contesti di minaccia e valutazione clinica. Un risultato non può confermare né smentire una situazione reale.",
                    List.of(
                            new GuideReference("In search of hidden threats — Fanti e colleghi", "https://doi.org/10.1002/cpp.2913", "Revisione italiana sulle diverse manifestazioni paranoidi nella patologia di personalità; non valida gli item dell'app."),
                            new GuideReference("Psychometric Validation of the Italian 8-Item Green Paranoid Thoughts Scale — Preti e colleghi", "https://doi.org/10.1002/mpr.70097", "Validazione italiana in 243 studenti di uno strumento diverso sulle idee paranoidi; non valida questo questionario né rappresenta tutti gli adulti."),
                            new GuideReference("Explaining paranoia — Freeman e colleghi", "https://pmc.ncbi.nlm.nih.gov/articles/PMC10649488/", "Studio sui processi cognitivi e sociali; le associazioni di gruppo non spiegano un singolo caso."),
                            new GuideReference("Clinical descriptions and diagnostic requirements for ICD-11 — WHO", "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1", "Descrizioni cliniche per il modello dimensionale della personalità; non sono una scala di autovalutazione."),
                            new GuideReference("Mistrustful and Misunderstood — Lee", "https://pubmed.ncbi.nlm.nih.gov/29399432/", "Revisione clinica sui confini del disturbo e sul ruolo degli stress sociali; non fornisce soglie online."),
                            new GuideReference("Culture and ICD-11 personality disorder — Hualparuca-Olivera e colleghi", "https://doi.org/10.1177/00207640241288205", "Revisione sui fattori culturali; non interpreta i sospetti di una singola persona.")
                    )
            ),
            new InformationGuide(
                    "disturbo-evitante-personalita",
                    "tratti-evitanti-personalita-adulti",
                    "Disturbo evitante di personalità",
                    "Disturbo evitante di personalità: caratteristiche, confini e valutazione",
                    "Disturbo evitante di personalità: caratteristiche | Spazio Test",
                    "Una guida ai tratti associati al disturbo evitante di personalità, alle differenze da ansia sociale, introversione e attaccamento e ai limiti dei test online.",
                    "Il disturbo evitante di personalità riguarda un pattern ampio e persistente di inibizione sociale, inadeguatezza percepita e sensibilità alla valutazione negativa. Singole esperienze o un risultato online non permettono di stabilire una diagnosi.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Tratti, funzionamento e diagnosi non sono la stessa cosa",
                                    List.of(
                                            "Timore della critica, sensazione di non essere adeguati e rinuncia a esporsi possono comparire in molte persone e in periodi specifici. In una valutazione clinica contano invece durata, pervasività, storia, contesto, sofferenza e interferenza con il funzionamento.",
                                            "Le classificazioni contemporanee considerano il funzionamento del sé e interpersonale insieme ai tratti. Per questo non basta contare comportamenti isolati e una compilazione online non può confermare o escludere un disturbo di personalità."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esperienze esplorate",
                                    "Quattro lenti editoriali, non quattro criteri clinici",
                                    List.of(
                                            "Il questionario collegato organizza l'auto-osservazione in sensibilità a critica e rifiuto, inadeguatezza e non appartenenza percepite, evitamento di opportunità e inibizione nell'apertura relazionale.",
                                            "Queste lenti derivano da nuclei ricorrenti in letteratura, ma non sono fattori validati o sottotipi. Una persona può riconoscersi in un'area e non nelle altre, e il significato dipende dalle circostanze concrete."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Ansia sociale, introversione e attaccamento evitante",
                                    List.of(
                                            "Ansia sociale e disturbo evitante possono condividere paura del giudizio ed evitamento; gli studi mostrano una forte sovrapposizione e non sostengono una distinzione affidabile basata su poche risposte. Una valutazione approfondisce ampiezza del pattern, concetto di sé, storia e funzionamento.",
                                            "L'introversione può indicare preferenza per meno stimoli o relazioni senza implicare paura, inadeguatezza o compromissione. L'attaccamento evitante descrive invece una dimensione delle relazioni e non equivale al disturbo evitante di personalità."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Il comportamento sociale non nasce nel vuoto",
                                    List.of(
                                            "Cultura, lingua, neurodivergenza, accessibilità, salute, discriminazione, bullismo, rifiuti reali e ambienti poco accoglienti possono influenzare partecipazione e fiducia. Ridurre tutto a un tratto individuale farebbe perdere informazioni importanti.",
                                            "Anche depressione, ansia, trauma o periodi di stress possono produrre esperienze simili. Le risposte descrivono ciò che è accaduto negli ultimi sei mesi, non la causa né una caratteristica immutabile."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Come leggere il risultato",
                                    "Frequenze editoriali, non una probabilità diagnostica",
                                    List.of(
                                            "Le risposte da 1 a 5 vengono mediate e trasformate in barre da 0 a 100. Le barre non sono percentuali di disturbo, gravità, rischio, certezza, capacità sociale o valore personale; anche le soglie LOW, MIXED, FOCUSED e BROAD sono scelte editoriali.",
                                            "Il profilo globale descrive come le frequenze si distribuiscono tra le quattro aree. Differenze piccole non hanno significato psicometrico e un livello contenuto non esclude una difficoltà importante in un contesto specifico."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Valutazione e supporto",
                                    "Quando può essere utile un confronto professionale",
                                    List.of(
                                            "Se timore del giudizio, svalutazione di sé o rinunce causano sofferenza o limitano relazioni, studio, lavoro o opportunità, puoi parlarne con uno psicologo, psicoterapeuta, medico o servizio di salute mentale. Non serve aspettare un risultato alto per chiedere aiuto.",
                                            "Un percorso professionale può ricostruire storia e contesti, distinguere spiegazioni sovrapposte e concordare obiettivi rilevanti per la persona. Non esiste un'unica lettura adatta a tutti e il questionario non prescrive un trattamento."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Le fonti delimitano il tema, ma non validano il test",
                                    List.of(
                                            "Revisioni e studi clinici descrivono sovrapposizione con l'ansia sociale e problemi interpersonali eterogenei. La validazione italiana dell'IIP-32 offre dati su una misura generale dei problemi interpersonali, non su questo questionario o su una diagnosi di disturbo evitante.",
                                            "Non sono state trovate validazioni italiane di questi 24 item, delle quattro lenti o delle soglie. Tutte le domande e interpretazioni di Spazio Test sono originali, informative e da sottoporre a revisione ed evidenza empirica."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 24 item originali, quattro lenti editoriali e una finestra di sei mesi. È informativo e non validato: non stabilisce diagnosi, probabilità, gravità, abilità sociale o valore personale e non sostituisce una valutazione professionale.",
                    "La guida presenta quattro lenti editoriali e le confronta con ansia sociale, introversione e attaccamento evitante. Mette le risposte nel contesto delle opportunità e delle condizioni relazionali, senza ricavarne una probabilità diagnostica o un giudizio sul valore personale.",
                    List.of(
                            new GuideReference(
                                    "Avoidant personality disorder: current insights — Lampe e Malhi",
                                    "https://pubmed.ncbi.nlm.nih.gov/29563846/",
                                    "Revisione consultata per i nuclei del costrutto, l'impatto e i problemi di distinzione; non valida aree, item o soglie dell'app."
                            ),
                            new GuideReference(
                                    "Differentiating social phobia from avoidant personality disorder — Lampe",
                                    "https://pubmed.ncbi.nlm.nih.gov/26129819/",
                                    "Revisione clinica consultata per concetto di sé, significato del rifiuto e non appartenenza; non fornisce una regola diagnostica applicabile online."
                            ),
                            new GuideReference(
                                    "Social anxiety disorder and avoidant personality disorder from an interpersonal perspective — Frandsen e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/30656823/",
                                    "Studio clinico europeo consultato per sovrapposizione e problemi interpersonali; campione danese e disegno trasversale non consentono inferenze individuali."
                            ),
                            new GuideReference(
                                    "Clinical descriptions and diagnostic requirements for ICD-11 — WHO",
                                    "https://iris.who.int/bitstream/handle/10665/375767/9789240077263-eng.pdf?sequence=1",
                                    "Descrizioni cliniche consultate per funzionamento e necessità di una valutazione ampia; non sono una guida alla costruzione di autocompilati."
                            ),
                            new GuideReference(
                                    "The Italian Version of the Inventory of Interpersonal Problems (IIP-32) — Lo Coco e colleghi",
                                    "https://doi.org/10.3389/fpsyg.2018.00341",
                                    "Validazione italiana di una misura generale consultata per inibizione e difficoltà interpersonali; campioni, struttura e punteggi non validano il test dell'app."
                            ),
                            new GuideReference(
                                    "Percorsi di cura per i disturbi gravi di personalità — Ministero della Salute",
                                    "https://www.salute.gov.it/new/sites/default/files/imported/C_17_pubblicazioni_2461_allegato.pdf",
                                    "Documento italiano consultato per la natura multidimensionale della valutazione e dei percorsi; non riguarda questionari online per la popolazione generale."
                            )
                    )
            ),
            new InformationGuide(
                    "disponibilita-emotiva",
                    "disponibilita-emotiva",
                    "Disponibilità emotiva",
                    "Disponibilità emotiva nella relazione: significato, confini e contesto",
                    "Disponibilità emotiva nella relazione | Spazio Test",
                    "Una guida a riconoscimento emotivo, condivisione, vulnerabilità e presenza nella relazione, con distinzioni da privacy, attaccamento e alessitimia.",
                    "Essere emotivamente disponibili non è un interruttore acceso o spento né una diagnosi. È un modo colloquiale per riunire processi diversi che cambiano tra persone, relazioni e momenti.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Un'etichetta comune, non un unico costrutto clinico",
                                    List.of(
                                            "Nella vita quotidiana, disponibilità emotiva può indicare il riuscire a riconoscere ciò che si prova, comunicarlo, tollerare la vulnerabilità e restare coinvolti quando l'altra persona porta un vissuto. La ricerca studia questi processi con costrutti diversi, non con una definizione universale di persona emotivamente indisponibile.",
                                            "Per questo il questionario collegato non attribuisce un'identità stabile. Descrive soltanto quanto spesso alcune difficoltà sono state riferite negli ultimi tre mesi con una persona scelta."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "I processi",
                                    "Quattro lenti per osservare lo scambio emotivo",
                                    List.of(
                                            "La prima lente riguarda accesso e chiarezza del proprio vissuto; la seconda riguarda esprimere emozioni e bisogni. La terza osserva vulnerabilità e possibilità di affidarsi, mentre la quarta riguarda presenza, ascolto e ritorno allo scambio dopo una pausa.",
                                            "Queste lenti aiutano a separare esperienze che possono coesistere oppure no. Non sono sottotipi validati e una barra più alta non dimostra che un processo causi gli altri."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Natura relazionale",
                                    "Intimità e responsività si costruiscono nello scambio",
                                    List.of(
                                            "Gli studi sul processo d'intimità collegano condivisione personale e responsività percepita negli scambi quotidiani. Altri lavori distinguono accessibilità, responsività e coinvolgimento nella coppia: ciò che accade dipende quindi anche dalla sequenza tra le persone, non soltanto da una caratteristica individuale.",
                                            "Questo test raccoglie una sola prospettiva. Non misura ciò che l'altra persona prova, non stabilisce chi abbia ragione e non valuta reciprocità o qualità complessiva della relazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Confini",
                                    "Privacy, gradualità e sicurezza non sono indisponibilità",
                                    List.of(
                                            "Ognuno può scegliere cosa condividere e con quale ritmo. Avere bisogno di tempo, proteggere la privacy, chiedere una pausa o non affidarsi a una persona poco sicura possono essere confini appropriati e non segnali di una difficoltà.",
                                            "Il significato cambia se l'apertura è desiderata ma ripetutamente difficile, se lo scambio resta bloccato o se ciò interferisce con il modo in cui si vorrebbe vivere la relazione. Anche in quel caso le risposte non identificano da sole la causa."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Attaccamento evitante, alessitimia e regolazione emotiva",
                                    List.of(
                                            "L'evitamento dell'attaccamento riguarda modi di gestire vicinanza e dipendenza nelle relazioni. L'alessitimia riguarda soprattutto difficoltà nell'identificare e descrivere emozioni, mentre la regolazione emotiva comprende processi più ampi di consapevolezza, accettazione e gestione delle risposte.",
                                            "Questi costrutti possono condividere alcune esperienze ma non sono sinonimi di disponibilità emotiva. Le validazioni italiane di ECR-12, TAS-20 e DERS riguardano strumenti diversi e non rendono valido il questionario di Spazio Test."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Le risposte possono cambiare tra relazioni e periodi",
                                    List.of(
                                            "Stress, lutto, salute, stanchezza, cultura, lingua, neurodivergenza ed esperienze precedenti possono influire sul modo di riconoscere e condividere emozioni. Anche fiducia, consenso, potere e reazioni ricevute nella relazione contano.",
                                            "È quindi più utile tornare a episodi concreti che trasformare il risultato in un'etichetta. Osservare quando lo scambio diventa più facile o più difficile può offrire informazioni che una media non contiene."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Come leggere il risultato",
                                    "Frequenze editoriali, non percentuali di disponibilità",
                                    List.of(
                                            "Le risposte da 1 a 5 vengono mediate e trasformate in barre da 0 a 100. Le barre non sono percentuali di disponibilità emotiva, amore, capacità relazionale o qualità della coppia; anche le soglie LOW, MIXED, FOCUSED e BROAD sono scelte editoriali.",
                                            "Il profilo descrive la distribuzione delle frequenze tra quattro aree e mantiene il loro ordine teorico. Differenze piccole non hanno un significato psicometrico dimostrato e un livello contenuto non esclude un episodio o una difficoltà circoscritta."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Confronto e supporto",
                                    "Dal risultato a una conversazione contestuale",
                                    List.of(
                                            "Se desideri parlarne con la persona coinvolta, può essere più chiaro descrivere un episodio, il suo impatto e ciò che vorresti chiedere, lasciando spazio alla prospettiva reciproca. Non esiste però un obbligo di aprirsi né una formula adatta a ogni rapporto.",
                                            "Se la difficoltà causa sofferenza o interferisce con le relazioni, puoi parlarne con uno psicologo, psicoterapeuta o medico indipendentemente dal profilo. In presenza di controllo, minacce, coercizione o violenza, considera prima la sicurezza e cerca un supporto adeguato alla situazione."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Le fonti delimitano il tema, ma non validano il test",
                                    List.of(
                                            "La letteratura offre misure su responsività di coppia, attaccamento, alessitimia e regolazione emotiva. Una review sulla emotional availability riguarda però soprattutto relazioni genitore-figlio, mostrando perché non sia responsabile trasferirne direttamente dimensioni e interpretazioni alla coppia adulta.",
                                            "Non sono state trovate validazioni italiane di questi 24 item, delle quattro lenti o delle soglie. Item e restituzioni sono originali e richiedono revisione di esperti e utenti, interviste cognitive, studi psicometrici e replica indipendente prima di qualunque affermazione di validità."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 24 item originali, quattro lenti editoriali e una finestra di tre mesi riferita a una relazione. È informativo e non validato: non stabilisce diagnosi, cause, intenzioni, amore, capacità relazionale, comportamento dell'altra persona o qualità del rapporto.",
                    "La guida scompone la disponibilità emotiva in accesso al proprio vissuto, condivisione, vulnerabilità e presenza nello scambio. Confronta queste lenti con privacy, ritmo personale e sicurezza della relazione, evitando di attribuire la difficoltà a una sola persona.",
                    List.of(
                            new GuideReference(
                                    "The Brief Accessibility, Responsiveness, and Engagement (BARE) Scale — Sandberg e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/23230982/",
                                    "Sviluppo del BARE consultato per accessibilità, responsività e coinvolgimento nelle coppie; misura, item, campioni e proprietà non vengono trasferiti al questionario originale."
                            ),
                            new GuideReference(
                                    "Intimacy as an interpersonal process — Laurenceau, Barrett e Pietromonaco",
                                    "https://doi.org/10.1037/0022-3514.74.5.1238",
                                    "Due studi con diario consultati per condivisione emotiva e responsività percepita nell'intimità; associazioni e campioni statunitensi non stabiliscono cause individuali."
                            ),
                            new GuideReference(
                                    "Perceived Responsiveness and Insensitivity Scale — Crasta e colleghi",
                                    "https://doi.org/10.1037/pas0000986",
                                    "Sviluppo della PRIS consultato per distinguere responsività e insensibilità; valuta la percezione del partner e non l'auto-disponibilità emotiva."
                            ),
                            new GuideReference(
                                    "Italian version of the Experience in Close Relationship Scale 12 — Brugnera e colleghi",
                                    "https://doi.org/10.4081/ripppo.2019.392",
                                    "Validazione italiana dell'ECR-12 consultata per distinguere l'evitamento dell'attaccamento; un altro strumento non convalida il test dell'app."
                            ),
                            new GuideReference(
                                    "Italian multicenter study of the 20-item Toronto Alexithymia Scale — Bressi e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/9032718/",
                                    "Studio multicentrico italiano consultato per identificazione e descrizione delle emozioni; alessitimia, campioni e punteggi non sono trasferiti."
                            ),
                            new GuideReference(
                                    "Italian version of the Difficulties in Emotion Regulation Scale — Giromini e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/22653763/",
                                    "Adattamento italiano della DERS consultato per consapevolezza e chiarezza; campioni specifici e costrutto diverso non validano il questionario relazionale."
                            ),
                            new GuideReference(
                                    "Italian Validation of the Capacity to Love Inventory — Margherita e colleghi",
                                    "https://doi.org/10.3389/fpsyg.2018.01434",
                                    "Validazione italiana preliminare consultata per fiducia, interesse e intimità; il diverso costrutto psicodinamico non convalida questa operazionalizzazione."
                            ),
                            new GuideReference(
                                    "Emotional availability: theory, research, and intervention — Saunders e colleghi",
                                    "https://doi.org/10.3389/fpsyg.2015.01069",
                                    "Mini-review consultata per natura diadica e prevalenza della ricerca genitore-figlio; non giustifica il trasferimento delle dimensioni EAS alle coppie adulte."
                            )
                    )
            ),
            new InformationGuide(
                    "alessitimia",
                    "alessitimia",
                    "Alessitimia",
                    "Alessitimia: emozioni presenti, parole difficili",
                    "Alessitimia: significato, caratteristiche e limiti | Spazio Test",
                    "Una guida alle difficoltà nel riconoscere e descrivere le emozioni, all'orientamento esterno e ai limiti dei test di autovalutazione.",
                    "Alessitimia non significa essere senza emozioni. Riguarda soprattutto la difficoltà di riconoscerle, distinguerle, rappresentarle e descriverle.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "No: alessitimia non significa vivere senza emozioni",
                                    List.of(
                                            "Una persona può provare attivazione, piacere, disagio o emozioni intense e avere difficoltà a capire quale emozione sia presente o a metterla in parole. Il termine, nato nella ricerca psicosomatica, significa letteralmente mancanza di parole per le emozioni, ma non descrive un vuoto emotivo.",
                                            "L'alessitimia viene studiata come costrutto dimensionale e multifattoriale, non come identità che divide le persone in due gruppi naturali. Un questionario informativo non può stabilire da solo se una persona sia alessitimica."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le componenti",
                                    "Riconoscere, descrivere e rivolgere attenzione al vissuto",
                                    List.of(
                                            "Il modello più studiato distingue difficoltà nell'identificare le emozioni, difficoltà nel descriverle e uno stile di pensiero più orientato a fatti ed eventi esterni. Le componenti sono correlate, ma possono emergere con intensità diverse.",
                                            "Il test collegato mantiene queste tre lenti con 18 item originali. Non riproduce la TAS-20, non usa il suo punteggio e non eredita le proprietà delle scale pubblicate."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Corpo ed emozioni",
                                    "I segnali fisici non hanno un'unica traduzione",
                                    List.of(
                                            "Le emozioni possono accompagnarsi a cambiamenti corporei, ma tensione, battito, calore o stanchezza possono avere anche spiegazioni non emotive. La difficoltà può riguardare il collegamento tra sensazione, contesto e rappresentazione dell'emozione, non l'assenza di una risposta del corpo.",
                                            "Le revisioni sull'interocezione mostrano risultati che cambiano secondo la misura usata. Un'autovalutazione non verifica quindi l'accuratezza fisiologica e non sostituisce una valutazione medica quando compaiono sintomi fisici nuovi o preoccupanti."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Parole e comunicazione",
                                    "Sapere di essere coinvolti non sempre basta per descriversi",
                                    List.of(
                                            "A volte una persona riconosce che qualcosa l'ha colpita ma trova soltanto parole generiche, ha bisogno di tempo o racconta soprattutto i fatti. Lingua, abitudini familiari, sicurezza dell'interlocutore e complessità dell'esperienza possono modificare ciò che riesce a dire.",
                                            "La riservatezza non è alessitimia e nessuno è obbligato a condividere il proprio vissuto. La lente descrittiva riguarda la difficoltà a trovare parole quando si desidera comprendere o comunicare l'esperienza."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Non è sinonimo di freddezza, scarsa empatia o bassa intelligenza emotiva",
                                    List.of(
                                            "Alessitimia, empatia, riconoscimento delle emozioni altrui, regolazione emotiva e intelligenza emotiva si sovrappongono solo in parte. Una difficoltà introspettiva non dimostra disinteresse per gli altri, mancanza di affetto o incapacità di regolare ogni emozione.",
                                            "Anche immaginazione e pensiero concreto sono temi discussi nella storia del costrutto, ma non vanno dedotti automaticamente da un profilo online. Il risultato descrive soltanto le esperienze formulate."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Contesto",
                                    "Stress, salute, lingua e neurodivergenze possono cambiare le risposte",
                                    List.of(
                                            "Difficoltà simili possono comparire insieme a depressione, ansia, trauma, condizioni neurologiche, dolore, uso di sostanze o neurodivergenze. Le associazioni di gruppo non spiegano però il singolo caso e non autorizzano diagnosi indirette.",
                                            "Il questionario usa gli ultimi tre mesi proprio per evitare di trasformare automaticamente uno stato recente in una caratteristica permanente. Cultura, istruzione emotiva, lingua e contesto relazionale restano alternative da considerare."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Esempio guidato",
                                    "Da una sensazione a parole possibili, senza forzare un nome",
                                    List.of(
                                            "Immagina che, dopo un colloquio difficile, tu noti tensione alle spalle ma sappia dire soltanto “non sto bene”. La tensione è una sensazione; il nome di un'emozione è un'ipotesi ancora aperta. Stanchezza, postura e altri fattori fisici possono contribuire: il segnale non ha una traduzione emotiva obbligatoria.",
                                            "Potresti voler capire meglio ciò che provi senza volerlo raccontare a nessuno. Identificare il vissuto, trovare parole e scegliere di comunicarle sono passaggi distinti; avere bisogno di tempo o preferire la riservatezza non equivale da solo ad alessitimia."
                                    ),
                                    List.of(
                                            "Che cosa hai notato nel corpo e nella situazione, senza attribuire subito una causa?",
                                            "Quali parole erano disponibili allora, e quali ti sembrano possibili solo ripensandoci?",
                                            "Se lo desideri, annota un episodio analogo e confronta parole e contesto; per sintomi fisici nuovi o preoccupanti rivolgiti a un medico."
                                    )
                            ),
                            new GuideSection(
                                    "Limiti della misura",
                                    "Un self-report sull'auto-osservazione ha un limite interno",
                                    List.of(
                                            "Per rispondere occorre osservare capacità che il questionario stesso prova a esplorare. Una meta-analisi ha trovato una convergenza debole tra TAS-20 e una misura osservativa della consapevolezza emotiva, mentre la validazione italiana dell'intervista TSIA sostiene l'utilità di integrare metodi diversi.",
                                            "Per questo le barre non certificano né escludono alessitimia. Colloquio, esempi concreti, prospettive esterne e valutazione del contesto possono aggiungere informazioni che un'autovalutazione non contiene."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Come leggere il risultato",
                                    "Frequenze editoriali, non un punteggio TAS-20",
                                    List.of(
                                            "Le risposte da 1 a 5 vengono mediate per area e trasformate in barre da 0 a 100. Le barre non sono percentuali di alessitimia, quantità di emozioni, percentili o probabilità; anche le soglie LOW, MIXED, FOCUSED e BROAD sono editoriali.",
                                            "Un profilo focalizzato indica una sola area con frequenze alte, mentre un profilo ampio ne indica almeno due. Differenze piccole non hanno significato psicometrico dimostrato e un livello contenuto non esclude difficoltà specifiche."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Osservazione e supporto",
                                    "Partire dagli episodi, non dall'etichetta",
                                    List.of(
                                            "Può essere utile annotare separatamente situazione, segnali corporei, parole disponibili, azioni e ciò che si comprende in seguito. Questa osservazione non è un trattamento e non serve a trovare per forza un'etichetta, ma può rendere più concreto ciò che si vuole comunicare.",
                                            "Se la difficoltà causa sofferenza, ostacola le relazioni o rende difficile esprimere sintomi e bisogni, puoi parlarne con uno psicologo, psicoterapeuta o medico. La ricerca sugli interventi è in sviluppo e non giustifica una tecnica universale basata sul solo risultato online."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 18 item originali, tre lenti editoriali e una finestra di tre mesi. È informativo e non validato: non è la TAS-20, non diagnostica alessitimia e non misura quante emozioni una persona provi.",
                    "La guida separa il sentire un cambiamento corporeo dal trovare parole per descriverlo e dal decidere se comunicarlo. Invita a partire da episodi concreti e da spiegazioni alternative, ricordando che riservatezza e difficoltà di descrizione non indicano assenza di emozioni.",
                    List.of(
                            new GuideReference(
                                    "Italian multicenter study of the 20-item Toronto Alexithymia Scale — Bressi e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/9032718/",
                                    "Validazione italiana consultata per la struttura a tre fattori; item, punteggi, cut-off e proprietà non vengono trasferiti al questionario originale."
                            ),
                            new GuideReference(
                                    "Italian Toronto Structured Interview for Alexithymia — Caretti e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/21396720/",
                                    "Validazione italiana dell'intervista consultata per il valore della valutazione multimodale; campioni e metodo sono diversi dall'autovalutazione dell'app."
                            ),
                            new GuideReference(
                                    "The twenty-item Toronto Alexithymia Scale—I — Bagby, Parker e Taylor",
                                    "https://pubmed.ncbi.nlm.nih.gov/8126686/",
                                    "Sviluppo della TAS-20 consultato per le tre componenti ricorrenti; nessun item viene copiato, adattato o parafrasato."
                            ),
                            new GuideReference(
                                    "The twenty-item Toronto Alexithymia Scale—II — Bagby, Taylor e Parker",
                                    "https://pubmed.ncbi.nlm.nih.gov/8126688/",
                                    "Studio di validità consultato per distinguere costrutti collegati e ricordare che la convergenza richiede evidenze sullo specifico strumento."
                            ),
                            new GuideReference(
                                    "The Structure of the Toronto Alexithymia Scale — Schroeders, Kubera e Gnambs",
                                    "https://pubmed.ncbi.nlm.nih.gov/34311556/",
                                    "Meta-analisi fattoriale consultata per la soluzione a tre dimensioni e i problemi di generalizzazione tra lingue e culture."
                            ),
                            new GuideReference(
                                    "The Relationship Between Alexithymia and Emotional Awareness — Maroti e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/29713295/",
                                    "Meta-analisi consultata per la debole convergenza tra self-report e misura osservativa; i due metodi non sono equivalenti."
                            ),
                            new GuideReference(
                                    "Subjective interoception and alexithymia — Van Bael e colleghi",
                                    "https://pubmed.ncbi.nlm.nih.gov/39509403/",
                                    "Revisione sistematica consultata per il rapporto variabile tra misure interocettive autoriferite e componenti dell'alessitimia."
                            ),
                            new GuideReference(
                                    "Twenty-five years with the 20-item Toronto Alexithymia Scale — Bagby, Parker e Taylor",
                                    "https://doi.org/10.1016/j.jpsychores.2020.109940",
                                    "Review degli sviluppatori consultata per stato della misura, componenti e influenza di affettività negativa e contesto."
                            )
                    )
            ),
            new InformationGuide(
                    "codipendenza-relazionale",
                    "codipendenza-relazionale",
                    "Codipendenza relazionale",
                    "Codipendenza relazionale: un concetto discusso da leggere con cautela",
                    "Codipendenza relazionale: significato e limiti | Spazio Test",
                    "Una guida a focalizzazione sull'altro, sacrificio di sé, controllo e spazio personale, distinguendo cura, interdipendenza e abuso.",
                    "Codipendenza è un termine diffuso ma non una diagnosi autonoma. La ricerca descrive temi ricorrenti, mentre definizioni, modelli e strumenti restano eterogenei: per questo è più utile osservare esperienze concrete che applicare un'etichetta alla persona.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Un'etichetta ampia, non una diagnosi",
                                    List.of(
                                            "Il termine nacque nel contesto delle famiglie coinvolte da problemi di alcol e sostanze e in seguito è stato esteso a molte difficoltà relazionali. La revisione integrativa più recente conferma che il costrutto è multidimensionale e clinicamente discusso, ma ancora frammentato tra prospettive diverse.",
                                            "Non esistono criteri diagnostici formali condivisi. Riconoscersi in alcune esperienze non significa quindi essere una persona codipendente e non permette di spiegare una relazione con una causa unica."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Temi ricorrenti",
                                    "Focalizzazione sull'altro, sacrificio, controllo e spazio personale",
                                    List.of(
                                            "Studi e strumenti diversi ricorrono a temi come attenzione prevalente ai bisogni altrui, rinuncia ai propri bisogni, tentativi di gestire ciò che accade nella relazione e difficoltà a dare spazio a emozioni e identità personali.",
                                            "Le quattro aree del questionario sono lenti editoriali ispirate a questi temi, non sottotipi validati. Possono comparire separatamente e non vanno sommate per attribuire un'identità alla persona."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Evidenze italiane",
                                    "Uno studio sulla differenziazione del sé non valida un test italiano",
                                    List.of(
                                            "Uno studio condotto da ricercatrici italiane su 318 adulti non clinici ha rilevato associazioni tra comportamenti definiti codipendenti e dimensioni della differenziazione del sé. Il disegno correlazionale non stabilisce cause e il campione non fornisce norme per la popolazione italiana.",
                                            "Non è stata individuata una validazione italiana consolidata di una misura unitaria della codipendenza. I 20 item di Spazio Test sono originali e non ereditano affidabilità, fattori o soglie dagli strumenti citati."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Cura e interdipendenza",
                                    "Dipendere dagli altri non è di per sé un problema",
                                    List.of(
                                            "Le relazioni includono normalmente sostegno, responsabilità condivise e periodi in cui una persona offre più aiuto. Malattia, disabilità, genitorialità, lavoro di cura, cultura e condizioni materiali possono cambiare temporaneamente l'equilibrio senza indicare patologia.",
                                            "Sono più informative domande su scelta, reciprocità, sostenibilità e possibilità di mantenere bisogni, relazioni e attività proprie. Anche l'interdipendenza può essere sana quando entrambe le persone conservano voce e confini."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Codipendenza, dipendenza affettiva e people pleasing non coincidono",
                                    List.of(
                                            "La dipendenza affettiva viene spesso riferita soprattutto alla paura della perdita, alla centralità del legame romantico e alle difficoltà di separazione. Il people pleasing riguarda invece il compiacere e l'approvazione in relazioni e contesti diversi.",
                                            "La codipendenza è stata usata in modo più ampio per descrivere configurazioni di cura, autosacrificio, controllo e identità. La sovrapposizione resta notevole: il risultato va letto per area e non come prova di un costrutto distinto."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Come leggere il risultato",
                                    "Frequenze editoriali, non livelli clinici",
                                    List.of(
                                            "Le risposte da 1 a 5 vengono mediate per area e trasformate in barre da 0 a 100. Le barre non sono percentuali di codipendenza, gravità, rischio, probabilità o norme; anche le soglie LOW, MIXED, FOCUSED e BROAD sono editoriali.",
                                            "Un profilo ampio indica frequenze alte in almeno tre aree, non una diagnosi. Un livello contenuto non esclude un episodio importante, una situazione di abuso o una fatica non inclusa negli item."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Supporto e sicurezza",
                                    "Osservare conseguenze e libertà di scelta",
                                    List.of(
                                            "Può essere utile annotare episodi concreti: che cosa è stato chiesto, che cosa hai scelto, quali costi hai sostenuto e se potevi dire no o chiedere aiuto. Un confronto professionale può aiutare quando la relazione assorbe molte energie, limita la vita quotidiana o rende difficile riconoscere i propri bisogni.",
                                            "La responsabilità della violenza appartiene a chi la esercita. In presenza di paura, minacce, controllo, coercizione, stalking o violenza, considera prima la sicurezza: chiama il 112 nelle emergenze; se sei una donna, il 1522 offre orientamento gratuito anche via chat."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Le definizioni restano frammentate",
                                    List.of(
                                            "La revisione integrativa del 2026 ha incluso studi quantitativi, qualitativi e teorici e ha proposto cornici preliminari, ma segnala ancora ambiguità concettuale, limitata contestualizzazione culturale e sovrapposizione con dipendenza affettiva e altri costrutti.",
                                            "Prima di descrivere il questionario come affidabile o valido servono revisione di esperti e utenti, interviste cognitive, pilotaggio, studi fattoriali, affidabilità, errore di misura, validità, equità e replica indipendente."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 20 item originali, quattro lenti editoriali e una finestra di tre mesi riferita a una sola relazione stretta. È informativo e non validato: non attribuisce un'identità, non giudica la cura e non accerta abuso o intenzioni.",
                    "La guida confronta cura e interdipendenza con sacrificio di sé, tentativi di controllo e riduzione dello spazio personale. Esplicita le sovrapposizioni con dipendenza affettiva e people pleasing, così le risposte restano esperienze da discutere e non un'identità assegnata alla persona.",
                    List.of(
                            new GuideReference(
                                    "Co-Dependency Revisited: An Integrative Review of Conceptualisations and Mental Health Outcomes - Molina e colleghi",
                                    "https://pmc.ncbi.nlm.nih.gov/articles/PMC13067074/",
                                    "Revisione integrativa preregistrata consultata per prospettive, temi ricorrenti, esiti associati e persistente frammentazione concettuale; le cornici proposte sono preliminari."
                            ),
                            new GuideReference(
                                    "The Role of Differentiation of Self and Dyadic Adjustment in Predicting Codependency - Lampis e colleghi",
                                    "https://doi.org/10.1007/s10591-017-9403-4",
                                    "Studio italiano su 318 adulti non clinici consultato per differenziazione del sé e funzionamento di coppia; associazioni trasversali e campione non forniscono norme o causalità."
                            ),
                            new GuideReference(
                                    "Development and validation of a revised measure of codependency - Marks e colleghi",
                                    "https://doi.org/10.1111/j.1742-9536.2011.00034.x",
                                    "Sviluppo della Composite Codependency Scale consultato per controllo interpersonale, sacrificio di sé e soppressione emotiva; item, fattori e punteggi non vengono trasferiti."
                            ),
                            new GuideReference(
                                    "The Lived Experience of Codependency - Bacon e colleghi",
                                    "https://doi.org/10.1007/s11469-018-9983-8",
                                    "Studio qualitativo britannico consultato per esperienza vissuta e quattro temi ricorrenti; piccolo campione autoidentificato e analisi idiografica limitano la generalizzazione."
                            ),
                            new GuideReference(
                                    "1522 - Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Fonte istituzionale italiana consultata per orientamento e sicurezza; non è evidenza sul costrutto e non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "situationship",
                    "situationship",
                    "Situationship",
                    "Situationship: quando vicinanza e definizione non coincidono",
                    "Situationship: significato, accordi e confini | Spazio Test",
                    "Una guida a definizione, reciprocità, direzione, accordi e bisogni nelle relazioni non pienamente definite, senza imporre etichette o impegno.",
                    "Situationship è un termine colloquiale, non una diagnosi o una forma di relazione necessariamente problematica. La questione centrale non è l'etichetta in sé, ma quanto aspettative, confini e possibilità di scelta siano comprensibili e condivisi.",
                    List.of(
                            new GuideSection(
                                    "In breve",
                                    "Un rapporto vicino ma non pienamente definito",
                                    List.of(
                                            "La ricerca recente usa situationship per descrivere rapporti romantici o sessuali in cui possono esserci affetto, intimità e tempo condiviso senza una definizione o un impegno altrettanto chiari. È un'etichetta emergente e i confini cambiano tra studi, culture e persone.",
                                            "L'assenza di un'etichetta non rende automaticamente problematica una relazione. Può funzionare quando entrambe le persone desiderano una forma flessibile e comprendono in modo simile aspettative, limiti e possibilità future."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Le lenti",
                                    "Definizione, reciprocità, direzione, accordi e bisogni",
                                    List.of(
                                            "Il questionario collegato separa cinque aspetti: come viene definito il rapporto, quanto il coinvolgimento sembra reciproco, quale direzione viene immaginata, quali accordi regolano i confini e che spazio hanno bisogni e scelte personali.",
                                            "Le aree sono lenti editoriali, non sottotipi di situationship. Possono emergere insieme oppure no e non permettono di conoscere direttamente pensieri o intenzioni dell'altra persona."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricerca italiana",
                                    "La REUS studia incertezza e ambiguità romantica",
                                    List.of(
                                            "Nel 2026 ricercatrici e ricercatori dell'Università Cattolica di Milano hanno sviluppato la Romantic Experience Uncertainty Scale con focus group, pilotaggio, EFA e CFA su adolescenti e giovani adulti italiani. Sono emersi tre fattori: incertezza sul coinvolgimento, incertezza sul rapporto e ambiguità comportamentale.",
                                            "La REUS riguarda un costrutto più ampio della situationship e il campione arrivava a 30 anni. La sua validazione non rende validi i 20 item di Spazio Test e non autorizza a trasferire punteggi, fattori o soglie."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Definizione e reciprocità",
                                    "Il nome del rapporto e la corrispondenza del coinvolgimento sono distinti",
                                    List.of(
                                            "Due persone possono evitare un'etichetta e avere comunque una comprensione condivisa del legame. Al contrario, possono usare la stessa parola ma attribuirle aspettative diverse: definizione, sentimenti e impegno non coincidono automaticamente.",
                                            "Per questo è utile distinguere ciò che è stato detto, i comportamenti osservati e l'interpretazione personale. Un'autovalutazione raccoglie soltanto una prospettiva e non accerta quanto l'altra persona sia coinvolta."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Direzione e decisioni",
                                    "Restare nel presente può essere una scelta oppure un passaggio non discusso",
                                    List.of(
                                            "Non tutte le relazioni devono orientarsi a convivenza, matrimonio o lunga durata. La chiarezza riguarda piuttosto la possibilità di dire che cosa si desidera ora, rivedere gli accordi e sapere se le direzioni immaginate sono compatibili.",
                                            "La ricerca su sliding versus deciding distingue le transizioni discusse da quelle che avvengono per inerzia, ma non stabilisce una forma relazionale universalmente migliore. Contano consenso, alternative reali e possibilità di cambiare idea."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Accordi e confini",
                                    "Esclusività, contatti e privacy non si possono presumere",
                                    List.of(
                                            "Monogamia, rapporti aperti, frequenza dei messaggi, visibilità sociale e privacy richiedono accordi comprensibili alle persone coinvolte. L'assenza di una definizione formale non elimina il bisogno di consenso e non rende implicita una regola unica.",
                                            "Un disaccordo non dimostra inganno o abuso. Diventa però importante osservare se i confini possono essere espressi e rinegoziati, se un no viene rispettato e se entrambe le persone mantengono libertà di scelta."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Bisogni e impatto",
                                    "L'incertezza non ha lo stesso effetto per tutti",
                                    List.of(
                                            "Alcune persone apprezzano flessibilità e minori aspettative; altre desiderano più continuità, riconoscimento o progettualità. Gli studi specifici sulle situationship sono ancora pochi e soprattutto statunitensi, quindi non sostengono l'idea che queste relazioni producano sempre lo stesso esito.",
                                            "Può essere utile osservare se si trattengono bisogni, si sospendono altre scelte o l'incertezza occupa molta attenzione. Queste esperienze non provano da sole una causa e vanno lette insieme a durata, contesto e alternative disponibili."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Distinzioni",
                                    "Situationship, breadcrumbing e compatibilità non sono sinonimi",
                                    List.of(
                                            "Nel breadcrumbing il nucleo riguarda contatti intermittenti e segnali che possono mantenere aspettative senza seguito. Una situationship può invece avere contatti regolari e vicinanza, mentre restano poco definiti status, impegno o accordi.",
                                            "La compatibilità riguarda domini più ampi della vita di coppia e non è deducibile dalla sola chiarezza del rapporto. Anche attaccamento, disponibilità emotiva e paura dell'abbandono sono costrutti distinti, sebbene possano influire su come viene vissuta l'incertezza."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Come leggere il risultato",
                                    "Frequenze editoriali, non una classificazione del rapporto",
                                    List.of(
                                            "Le risposte da 1 a 5 vengono mediate per area e trasformate in barre da 0 a 100. Le barre non sono percentuali di situationship, soddisfazione, amore o compatibilità; anche le soglie LOW, MIXED, FOCUSED e BROAD sono editoriali.",
                                            "Un profilo ampio indica frequenze alte in almeno quattro aree, non che il rapporto appartenga oggettivamente a una categoria. Un livello contenuto non esclude un episodio importante, una differenza di desideri o un problema di sicurezza."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Confronto e supporto",
                                    "Partire da richieste concrete e dalla sicurezza",
                                    List.of(
                                            "Se vuoi parlarne e la situazione è sicura, puoi distinguere ciò che osservi, come ti senti, che cosa desideri e quale accordo vorresti discutere. La risposta dell'altra persona fornisce informazioni, ma nessuno è obbligato a negoziare restando in una situazione che non desidera.",
                                            "Se l'incertezza causa sofferenza o limita scelte importanti, puoi parlarne con una persona fidata o un professionista. In presenza di paura, minacce, controllo, coercizione, stalking o violenza, considera prima la sicurezza: chiama il 112 nelle emergenze; se sei una donna, il 1522 offre orientamento gratuito anche via chat."
                                    ),
                                    List.of()
                            ),
                            new GuideSection(
                                    "Ricerca e limiti",
                                    "Un campo recente che richiede cautela",
                                    List.of(
                                            "Gli studi specifici sulla situationship disponibili sono esplorativi, recenti e concentrati soprattutto su giovani adulti statunitensi. La REUS italiana rafforza la base su incertezza e ambiguità romantica, ma non è stata progettata per classificare una situationship in tutti gli adulti.",
                                            "Non esistono dati sui 20 item, sulle cinque aree o sulle soglie di Spazio Test. Prima di parlare di validità servono revisione di esperti e utenti, interviste cognitive, studi fattoriali, affidabilità, validità, equità e replica indipendente."
                                    ),
                                    List.of()
                            )
                    ),
                    "Il questionario collegato usa 20 item originali, cinque lenti editoriali e una finestra di tre mesi riferita a una sola relazione o frequentazione. È informativo e non validato: non classifica oggettivamente il rapporto, non accerta intenzioni o reciprocità e non prescrive una forma relazionale.",
                    "La guida distingue il nome dato al rapporto dagli accordi, dal coinvolgimento percepito e dai bisogni di ciascuno. Permette di osservare se l'incertezza lascia spazio a scelte e confini condivisi, senza considerare l'assenza di un'etichetta un problema in sé.",
                    List.of(
                            new GuideReference(
                                    "Development and Validation of the Romantic Experience Uncertainty Scale (REUS) — Colombo e colleghi",
                                    "https://tpmap.org/submission/index.php/tpm/article/download/4150/3129/9063",
                                    "Sviluppo italiano con focus group, pilot, EFA e CFA consultato per incertezza sul coinvolgimento, sul rapporto e ambiguità comportamentale; partecipanti fino a 30 anni e strumento diverso non validano l'app."
                            ),
                            new GuideReference(
                                    "Measuring the sources and content of relational uncertainty — Knobloch e Solomon",
                                    "https://doi.org/10.1080/10510979909388499",
                                    "Studio fondativo consultato per distinguere desideri, valutazioni, obiettivi, norme, reciprocità, definizione e futuro; campione statunitense, item e struttura non vengono trasferiti."
                            ),
                            new GuideReference(
                                    "Defining and Describing Situationships — Langlais e colleghi",
                                    "https://doi.org/10.1007/s12119-024-10210-6",
                                    "Studio esplorativo mixed-methods consultato per la combinazione di vicinanza romantica, bassa chiarezza e impegno; campioni di convenienza e definizione emergente limitano la generalizzazione."
                            ),
                            new GuideReference(
                                    "Are Situationships situational? — Langlais e colleghi",
                                    "https://doi.org/10.1007/s12119-025-10402-8",
                                    "Studio mixed-methods consultato per esclusività, investimento, bisogni, comunicazione sul futuro, sforzo e fiducia; associazioni e campione statunitense non provano causalità o esiti universali."
                            ),
                            new GuideReference(
                                    "Sliding versus deciding in relationships — Owen, Rhoades e Stanley",
                                    "https://doi.org/10.1080/15332691.2013.779097",
                                    "Studio osservazionale consultato per distinguere passaggi discussi e inerzia relazionale; non misura situationship e non prescrive etichette o impegno."
                            ),
                            new GuideReference(
                                    "1522 — Numero Anti Violenza e Stalking",
                                    "https://www.1522.eu/cose-1522/",
                                    "Fonte istituzionale italiana consultata per orientamento e sicurezza; non è evidenza sul costrutto e non sostituisce il 112 nelle emergenze."
                            )
                    )
            ),
            new InformationGuide(
                    "empatia-verso-gli-altri", "empatia-percepita",
                    "Empatia verso gli altri",
                    "Empatia verso gli altri: capire, sentire e rispondere",
                    "Empatia: aspetti cognitivi, emotivi e relazionali | Spazio Test",
                    "Una guida alle diverse componenti dell'empatia e ai limiti dei questionari di autovalutazione.",
                    "L'empatia non è un valore unico: considerare il punto di vista altrui, partecipare emotivamente e rispondere con attenzione sono esperienze connesse ma diverse. Nessun questionario online può certificare quanto accuratamente comprendiamo un'altra persona.",
                    List.of(
                            new GuideSection("In breve", "Un'esperienza con più componenti", List.of(
                                    "La ricerca distingue comunemente una componente cognitiva, legata alla prospettiva altrui, e una affettiva, legata alla risposta emotiva. Gli strumenti differiscono su come le definiscono e misurano; non esiste una singola misura riconosciuta come standard per ogni uso.",
                                    "L'empatia non è una qualità morale tutto-o-nulla. Può variare con la relazione, la situazione, il carico emotivo e le opportunità di ascolto."), List.of()),
                            new GuideSection("Comprendere", "Prospettiva non significa indovinare", List.of(
                                    "Chiedere chiarimenti e tenere aperte più interpretazioni può aiutare a considerare il punto di vista di un'altra persona. Pensare di aver capito non equivale però a conoscere con precisione il suo vissuto.",
                                    "Le ricerche che confrontano autovalutazione e compiti comportamentali trovano una convergenza molto debole per l'empatia cognitiva. Il questionario collegato descrive quindi quanto spesso riferisci certi modi di prestare attenzione, non quanto correttamente riconosci le emozioni altrui."), List.of()),
                            new GuideSection("Sentire", "Partecipazione emotiva e differenze personali", List.of(
                                    "Partecipare a una difficoltà o a una gioia altrui può assumere forme diverse. La preoccupazione per un'altra persona va distinta dal disagio personale provato davanti alla sua sofferenza.",
                                    "Una risposta emotiva meno intensa o meno visibile non dimostra assenza di cura; una risposta intensa non garantisce di aver compreso bene la situazione. Cultura, modalità comunicative, stress e sicurezza possono incidere su ciò che viene sentito o mostrato."), List.of()),
                            new GuideSection("Rispondere", "L'attenzione si esprime anche nelle azioni", List.of(
                                    "Ascoltare, chiedere quale sostegno è desiderato e rispettare un limite sono possibili risposte relazionali. Sono comportamenti connessi al tema, ma non una terza capacità empatica certificata.",
                                    "Un gesto di aiuto può nascere da motivazioni diverse e non sempre chi prova empatia può intervenire. Contano anche consenso, risorse disponibili e ciò che l'altra persona considera utile."), List.of()),
                            new GuideSection("Il questionario", "Come leggere le tre aree", List.of(
                                    "I 15 item originali chiedono con quale frequenza sono state riferite esperienze negli ultimi tre mesi. Le aree editoriali riguardano prospettiva, partecipazione emotiva e risposta relazionale; la media non è un quoziente di empatia e le soglie non sono cliniche o normative.",
                                    "La validazione italiana di EQ-15 e IRI breve riguarda quegli strumenti, non le domande di Spazio Test. Poche occasioni sociali possono abbassare la frequenza anche quando una persona sarebbe disponibile ad ascoltare."), List.of()),
                            new GuideSection("Contesto e supporto", "Dare significato senza etichette", List.of(
                                    "Se un risultato sorprende, puoi osservare quali interazioni hai ricordato e, quando appropriato, chiedere riscontro a persone fidate. Il loro punto di vista può essere diverso dal tuo e non diventa a sua volta un verdetto.",
                                    "Se le relazioni o le emozioni provocano disagio persistente, puoi parlarne con un professionista. Un pericolo immediato richiede aiuto indipendentemente dal risultato: in Italia chiama il 112."), List.of())
                    ),
                    "Il questionario collegato è originale e non validato. Le tre aree descrivono solo frequenze riferite: non certificano capacità empatica, accuratezza o qualità morale.",
                    "Questa guida separa aspetti cognitivi, emotivi e comportamentali e spiega perché l'autovalutazione non può descrivere da sola come l'altra persona vive l'incontro.",
                    List.of(
                            new GuideReference("Italian Empathy Quotient 15-item — Senese e colleghi", "https://doi.org/10.1027/1015-5759/a000348", "Studio su 633 adulti italiani consultato per distinguere aspetti cognitivi, emotivi e sociali; non valida il questionario originale dell'app."),
                            new GuideReference("Italian Brief Interpersonal Reactivity Index — Diotaiuti e colleghi", "https://doi.org/10.3389/fpsyg.2021.773363", "Validazione su giovani universitari italiani consultata per prospettiva, preoccupazione empatica e disagio personale; campione e struttura non sono trasferibili."),
                            new GuideReference("Empathy assessment instruments — de Lima e Osório", "https://doi.org/10.3389/fpsyg.2021.781346", "Revisione sistematica consultata per eterogeneità delle misure e limiti di validità; non propone norme per questo test."),
                            new GuideReference("Self-report cognitive empathy and task performance — Murphy e Lilienfeld", "https://doi.org/10.1037/pas0000732", "Meta-analisi consultata per la debole convergenza fra autovalutazione cognitiva e compiti comportamentali; non misura l'accuratezza individuale."),
                            new GuideReference("Measuring empathy across the adult lifespan — Grainger e colleghi", "https://doi.org/10.1177/10731911221127902", "Studio su adulti consultato per le differenze tra autovalutazione, compiti e informatori; campione non italiano."),
                            new GuideReference("Empathy and prosocial behavior — Davis", "https://doi.org/10.1093/oxfordhb/9780195399813.013.026", "Revisione consultata per il rapporto, non l'equivalenza, tra preoccupazione empatica e azioni prosociali.")
                    )
            ),
            new InformationGuide(
                    "burnout-lavorativo", "burnout-percepito",
                    "Burnout lavorativo",
                    "Burnout lavorativo: esaurimento, distanza ed efficacia percepita",
                    "Burnout lavorativo: significato e segnali | Spazio Test",
                    "Una guida al burnout come fenomeno occupazionale, alle sue dimensioni e ai limiti dei questionari online.",
                    "Il burnout riguarda il contesto lavorativo. Esaurimento, distanza mentale dal lavoro e ridotta efficacia percepita possono essere segnali da comprendere nel contesto, non una diagnosi che un questionario online possa stabilire.",
                    List.of(
                            new GuideSection("In breve", "Un fenomeno del lavoro, non una diagnosi online", List.of(
                                    "Nell'ICD-11 l'OMS descrive il burn-out come fenomeno occupazionale associato a stress lavorativo cronico non gestito con successo; non lo classifica come condizione medica. La definizione riguarda il lavoro e non si estende automaticamente allo studio o ad altri compiti di vita.",
                                    "Sentirsi stanchi dopo una settimana intensa non basta a parlare di burnout. Conta osservare se le esperienze si ripetono, come cambia il recupero e quale interferenza hanno sulla vita quotidiana."), List.of()),
                            new GuideSection("Tre aree", "Come leggere esaurimento, distanza ed efficacia", List.of(
                                    "L'esaurimento riguarda l'energia disponibile prima, durante e dopo il lavoro. La distanza mentale riguarda interesse e rapporto con le attività, non il valore morale o la dedizione della persona.",
                                    "La ridotta efficacia professionale descrive il modo in cui vengono percepiti competenza e contributo. Una percezione negativa non misura la qualità reale delle prestazioni; richieste, obiettivi poco chiari e feedback possono influenzarla."), List.of()),
                            new GuideSection("Contesto", "Guardare anche alle condizioni di lavoro", List.of(
                                    "Carichi, autonomia, risorse, sostegno, conflitti e possibilità di recupero possono essere pertinenti. Gli studi sui gruppi non permettono però di attribuire una causa certa alla situazione di una singola persona.",
                                    "Osservare compiti, orari e cambiamenti concreti può aiutare a formulare una richiesta di supporto. Il questionario non assegna responsabilità al lavoratore o all'organizzazione e non indica da solo una decisione su dimissioni o permanenza."), List.of()),
                            new GuideSection("Distinzioni", "Burnout, stress, depressione e salute fisica", List.of(
                                    "La ricerca trova associazioni tra burnout, depressione e ansia, ma i confini non si risolvono con un punteggio. Sonno insufficiente, problemi di salute o difficoltà fuori dal lavoro possono produrre o amplificare esperienze simili.",
                                    "Se il disagio si estende oltre il lavoro, dura nel tempo o limita il funzionamento, un medico o un professionista della salute mentale può aiutare a valutare spiegazioni diverse e bisogni di cura."), List.of()),
                            new GuideSection("Risultati", "Che cosa descrive il questionario collegato", List.of(
                                    "I 15 item originali chiedono la frequenza negli ultimi tre mesi di lavoro. Le tre barre e la media complessiva sono trasformazioni editoriali delle risposte, non percentuali di burnout, norme, cut-off clinici o misure di gravità.",
                                    "LOW, MIXED, FOCUSED e BROAD descrivono soltanto la distribuzione delle aree. Il questionario non è stato validato e non è una versione breve del BAT o del MBI; la validazione italiana del BAT non si trasferisce alle domande di Spazio Test."), List.of()),
                            new GuideSection("Supporto", "Quando chiedere un confronto", List.of(
                                    "Se la fatica persiste, considera un confronto con il medico, uno psicologo o psicoterapeuta e, se pertinente, con il medico competente o con figure di tutela della salute sul lavoro. Scegli il percorso in base alla tua sicurezza e alle possibilità concrete, senza affidarti a un solo numero.",
                                    "Un malessere acuto o pensieri di farti del male richiedono attenzione indipendentemente dal risultato: in caso di pericolo immediato chiama il 112 o raggiungi il Pronto Soccorso."), List.of())
                    ),
                    "Il questionario collegato è originale, informativo e non validato. Osserva tre aree riferite al lavoro; non accerta burnout, cause, malattie o idoneità professionale.",
                    "La guida circoscrive il tema al lavoro e separa le esperienze riferite da una valutazione clinica o organizzativa. Invita a considerare durata, contesto, recupero e alternative senza ridurre tutto alla media delle risposte.",
                    List.of(
                            new GuideReference("Burn-out an occupational phenomenon — OMS", "https://www.who.int/standards/classifications/frequently-asked-questions/burn-out-an-occupational-phenomenon", "Classificazione istituzionale consultata per contesto occupazionale e tre dimensioni; non fornisce soglie per il questionario."),
                            new GuideReference("Italian Burnout Assessment Tool — Consiglio, Mazzetti e Schaufeli", "https://doi.org/10.3390/ijerph18189469", "Validazione italiana su 738 lavoratori consultata per la trasferibilità del tema, non per validare gli item originali o trasferire fattori e punteggi."),
                            new GuideReference("Harmonized definition of occupational burnout — Guseva Canu e colleghi", "https://doi.org/10.5271/sjweh.3935", "Consenso europeo consultato per la variabilità delle definizioni e il legame con esposizione prolungata a problemi lavorativi; non definisce un test individuale."),
                            new GuideReference("Burnout, depression and anxiety — Koutsimani e colleghi", "https://doi.org/10.3389/fpsyg.2019.00284", "Revisione consultata per le associazioni e i limiti della distinzione da depressione e ansia; non consente diagnosi differenziale del singolo."),
                            new GuideReference("Work environment and burnout symptoms — Aronsson e colleghi", "https://doi.org/10.1186/s12889-017-4153-7", "Meta-analisi consultata per il ruolo possibile dell'ambiente di lavoro; le associazioni di gruppo non identificano una causa individuale.")
                    )
            ),
            new InformationGuide(
                    "esperienze-avverse-infanzia", "esperienze-avverse-infanzia",
                    "Esperienze avverse nell'infanzia (ACEs)",
                    "Adverse Childhood Experiences (ACEs): capire le esperienze avverse nell'infanzia",
                    "Adverse Childhood Experiences (ACEs): guida | Spazio Test",
                    "Una guida alle Adverse Childhood Experiences (ACEs), ai limiti del ricordo retrospettivo e del conteggio, senza ridurre una storia personale a un numero.",
                    "Le Adverse Childhood Experiences (ACEs), o esperienze avverse nell'infanzia, comprendono eventi e condizioni molto diversi prima dei 18 anni. Questa guida aiuta a comprenderli senza trasformare una storia personale in un punteggio o in una previsione di salute.",
                    List.of(
                            new GuideSection("In breve", "Che cosa indica ACE", List.of(
                                    "L'espressione Adverse Childhood Experiences (ACEs) indica una cornice di ricerca che comprende esperienze di maltrattamento, bisogni non soddisfatti, difficoltà di sicurezza in casa e violenza tra pari o nella comunità. Non è una diagnosi della persona né un unico tratto psicologico.",
                                    "Gli studi hanno osservato associazioni tra alcune esposizioni e salute in gruppi di persone. Queste associazioni non dimostrano che una specifica esperienza abbia causato un particolare esito nella vita di un individuo."), List.of()),
                            new GuideSection("Ambiti", "Esperienze diverse richiedono contesto", List.of(
                                    "La ricerca distingue azioni rivolte direttamente al minore, bisogni di cura, sicurezza e continuità in casa, ed esperienze tra pari o fuori casa. Questi ambiti aiutano a leggere esperienze diverse senza ordinarle per importanza.",
                                    "Una separazione, una malattia o l'uso di sostanze di un adulto non bastano da soli a descrivere ciò che ha vissuto un bambino. Conta la cura effettivamente disponibile, insieme al contesto materiale, culturale e storico; non si possono attribuire automaticamente colpe o diagnosi ai familiari."), List.of()),
                            new GuideSection("Memoria e scelta", "Non ricordare o non raccontare è legittimo", List.of(
                                    "Ricordare retrospettivamente l'infanzia è diverso dal registrare eventi mentre accadono. Un ricordo può essere incompleto o difficile da collocare: non occorre ricostruirlo forzatamente.",
                                    "Se un'esperienza non viene ricordata o raccontata, non possiamo concludere che non sia accaduta. È legittimo scegliere quanto condividere e con chi."), List.of()),
                            new GuideSection("Interpretazione", "Perché un punteggio ACE non racconta una storia", List.of(
                                    "Un conteggio può essere utile in alcune analisi di popolazione, ma non descrive durata, intensità, relazioni, protezioni o significato delle esperienze. Anche dove un numero è associato a esiti di gruppo, la sua capacità di prevedere la salute della singola persona è limitata.",
                                    "Un totale, una fascia di gravità o una probabilità personale non si ricavano responsabilmente da una semplice lista di esperienze. Non riferire una particolare esperienza non esclude altre difficoltà, e più ambiti non determinano il futuro."), List.of()),
                            new GuideSection("Distinzioni", "ACE non equivale a PTSD o parentificazione", List.of(
                                    "Le ACE riguardano esperienze prima dei 18 anni; il PTSD riguarda un insieme di sintomi attuali che richiede una valutazione clinica distinta. Avere vissuto un'esperienza avversa non implica PTSD, e non riferire un'esperienza ACE non esclude sofferenza presente.",
                                    "La parentificazione descrive un particolare assetto di responsabilità familiari. Può intrecciarsi con alcune avversità, ma non coincide con l'insieme delle esperienze esplorate qui."), List.of()),
                            new GuideSection("Protezione e supporto", "Che cosa puoi fare con queste informazioni", List.of(
                                    "Relazioni sicure e risorse di sostegno possono contare nel percorso di una persona, ma non cancellano quanto vissuto né garantiscono un esito specifico. Se questi temi riattivano forte disagio, interrompi la lettura e valuta un confronto con una persona fidata o un professionista.",
                                    "Per un pericolo immediato in Italia chiama il 112. Se vivi violenza o stalking, il 1522 offre orientamento e non sostituisce le emergenze."), List.of()),
                            new GuideSection("Ricerca e limiti", "Che cosa dicono e non dicono gli studi", List.of(
                                    "Esistono studi italiani ed europei su questionari ACE, ma le loro proprietà dipendono dagli strumenti, dai campioni e dagli usi studiati. Non esiste un punteggio che da solo descriva il significato delle esperienze per una persona.",
                                    "Le associazioni osservate a livello di gruppo non permettono di attribuire un esito individuale a una singola esperienza. Per capire una situazione personale possono essere importanti contesto, protezioni disponibili, vissuto attuale e, se desiderato, un confronto professionale."), List.of())
                    ),
                    "Il questionario originale di Spazio Test su questo tema è temporaneamente non disponibile. La guida resta autonoma e non offre punteggi, diagnosi o previsioni individuali.",
                    "Questa guida separa le associazioni di popolazione dalla storia individuale e spiega perché un conteggio non basta a interpretare le esperienze. Considera memoria, contesto, sicurezza e supporto senza forzare interpretazioni.",
                    List.of(
                            new GuideReference("Italian adaptation of the ACE-IQ — Muzi, Rogier e Pace", "https://doi.org/10.1007/s12144-025-08250-8", "Studio psicometrico italiano consultato per limiti di struttura e invarianza; non valida questa guida come strumento di valutazione."),
                            new GuideReference("Adverse childhood experiences: systematic review — Pace e colleghi", "https://doi.org/10.1016/j.chiabu.2022.105640", "Revisione consultata per eterogeneità di campioni e stime; non fornisce norme per interpretare la storia individuale."),
                            new GuideReference("ACE-THL — Hietamäki e colleghi", "https://pubmed.ncbi.nlm.nih.gov/37922617/", "Sviluppo finlandese consultato per la necessità di curare contenuto e opzioni; nessun punteggio è trasferito."),
                            new GuideReference("Adverse Childhood Experiences International Questionnaire — OMS", "https://www.who.int/publications/m/item/adverse-childhood-experiences-international-questionnaire-(ace-iq)", "Cornice istituzionale per l'ampiezza degli ambiti e l'età di riferimento; la guida non somministra l'ACE-IQ."),
                            new GuideReference("Population vs Individual Prediction — Baldwin e colleghi", "https://pubmed.ncbi.nlm.nih.gov/33492366/", "Studio longitudinale consultato per distinguere associazioni di gruppo e previsione individuale."),
                            new GuideReference("Prospective and Retrospective Measures — Baldwin e colleghi", "https://pubmed.ncbi.nlm.nih.gov/30892562/", "Meta-analisi consultata per i limiti della ricostruzione retrospettiva; non giudica il ricordo individuale."),
                            new GuideReference("Risk and Protective Factors — CDC", "https://www.cdc.gov/aces/risk-factors/index.html", "Sintesi istituzionale sul contesto protettivo; non implica compensazione numerica o immunità."),
                            new GuideReference("1522 — Dipartimento per le Pari Opportunità", "https://www.pariopportunita.gov.it/it/numeri-utili/1522-numero-antiviolenza-e-antistalking/", "Servizio italiano di orientamento per violenza e stalking; non sostituisce il 112 nelle emergenze.")
                    )
            ),
            new InformationGuide(
                    "introversione-estroversione", "introversione-estroversione",
                    "Introversione ed estroversione",
                    "Introversione ed estroversione: un continuum, non due etichette",
                    "Introversione ed estroversione: guida | Spazio Test",
                    "Capire il continuum introversione–estroversione, le sue diverse sfaccettature e i limiti di un questionario informativo.",
                    "Introversione ed estroversione descrivono differenze di tratto, non qualità migliori o peggiori. Socialità, iniziativa nello scambio e vitalità possono combinarsi in modi diversi.",
                    List.of(
                            new GuideSection("In breve", "Un continuum di personalità", List.of(
                                    "Nella ricerca sui Big Five l'estroversione è un tratto ampio. Il polo introverso non indica assenza di interesse per le persone, né una difficoltà psicologica di per sé.",
                                    "I tratti descrivono tendenze, non un comportamento obbligato in ogni situazione. Una persona può apprezzare gli incontri e scegliere anche molto tempo tranquillo."), List.of()),
                            new GuideSection("Tre sfaccettature", "Socialità, iniziativa e vitalità", List.of(
                                    "Il BFI-2 distingue socialità, assertività e livello di energia. Il questionario originale collegato usa tre aree editoriali ispirate a questa distinzione, ma non è una forma abbreviata o validata del BFI-2.",
                                    "Cercare incontri, prendere parola e preferire attività vivaci non devono avere la stessa frequenza. Guardare le tre aree separatamente evita di ridurre ogni esperienza a un'etichetta unica."), List.of()),
                            new GuideSection("Distinzioni", "Solitudine scelta, timidezza e ansia sociale", List.of(
                                    "Preferire momenti da soli non coincide necessariamente con bassa estroversione: la solitudine può avere funzioni e significati diversi. Neppure il numero di contatti descrive da solo la soddisfazione relazionale.",
                                    "La timidezza può comprendere esitazione o disagio; nell'ansia sociale diventano importanti paura, evitamento, sofferenza e interferenza. Un profilo di tratto non identifica né esclude questi vissuti."), List.of()),
                            new GuideSection("Contesto", "Le occasioni contano", List.of(
                                    "Lavoro, salute, lingua, cultura, relazioni disponibili e sicurezza possono cambiare le opportunità di incontrare persone e prendere parola. Un periodo di stanchezza o isolamento non definisce da solo la personalità.",
                                    "Può essere più utile domandarsi quali situazioni si scelgono liberamente e quali invece si evitano per paura, ostacoli pratici o mancanza di occasioni."), List.of()),
                            new GuideSection("Risultati", "Come leggere il questionario collegato", List.of(
                                    "Le 12 domande originali esplorano esperienze riferite negli ultimi sei mesi. I profili descrivono frequenze simili al polo introverso o estroverso, intermedie o sfaccettate; non assegnano una identità stabile.",
                                    "Le soglie sono editoriali, non norme. Il questionario non è validato, non misura abilità sociali e non indica quale stile sia preferibile."), List.of()),
                            new GuideSection("Supporto", "Quando può servire un confronto", List.of(
                                    "Se le relazioni o le situazioni sociali ti causano sofferenza persistente, un professionista può aiutarti a distinguere preferenze, timore, contesto e bisogni di supporto. Non occorre aspettare un particolare risultato online.",
                                    "Se preferisci pochi scambi e questo ti soddisfa, non c'è alcun obbligo di diventare più espansivo/a. In caso di pericolo immediato chiama il 112."), List.of())
                    ),
                    "Il questionario è originale, informativo e non validato; esplora tre aree senza diagnosticare, classificare rigidamente o confrontare con norme.",
                    "Questa guida distingue il tratto dalla paura sociale e dalla solitudine scelta, considera opportunità e contesti e spiega i limiti delle soglie editoriali.",
                    List.of(
                            new GuideReference("Italian BFI-2-R — Burro, Bianchi e Raccanello", "https://doi.org/10.1007/s12144-025-07584-7", "Studio italiano su 5.362 adulti consultato per la struttura in tre faccette; campione di convenienza e strumento diverso non validano il questionario."),
                            new GuideReference("French BFI-2-Fr — Lignier e colleghi", "https://doi.org/10.1007/s12144-022-03648-0", "Adattamento francese consultato per la struttura gerarchica; lingua e misura non sono trasferibili automaticamente."),
                            new GuideReference("The next Big Five Inventory — Soto e John", "https://doi.org/10.1037/pspp0000096", "Studio fondativo del BFI-2 consultato per le faccette dell'estroversione; nessun item o punteggio è copiato."),
                            new GuideReference("Individual Differences in Preference for Solitude — Burger", "https://doi.org/10.1006/jrpe.1995.1005", "Ricerca primaria consultata per distinguere preferenza per la solitudine dal solo continuum di estroversione."),
                            new GuideReference("Social anxiety disorder — NICE CG159", "https://www.nice.org.uk/guidance/cg159/chapter/recommendations", "Linea guida usata per distinguere paura, evitamento, sofferenza e interferenza dal tratto; non fornisce soglie per questo questionario.")
                    )
            ),
            new InformationGuide(
                    "autocompassione", "autocompassione",
                    "Autocompassione",
                    "Autocompassione: come mi tratto nei momenti difficili?",
                    "Autocompassione: guida | Spazio Test",
                    "Una guida alle risposte compassionevoli verso di sé, ai loro limiti e alle differenze da autostima e indulgenza.",
                    "L'autocompassione riguarda il modo in cui ci si rivolge a sé quando qualcosa è difficile. Gentilezza, riconoscimento di esperienze umane condivise e attenzione equilibrata possono comparire in misura diversa, senza definire il valore di una persona.",
                    List.of(
                            new GuideSection("In breve", "Una risposta alla difficoltà, non un giudizio sul valore", List.of(
                                    "Nella cornice teorica di Neff, l'autocompassione comprende gentilezza verso di sé, senso di umanità condivisa e attenzione equilibrata all'esperienza. Non richiede di stare bene né di apprezzare ogni propria scelta.",
                                    "La ricerca italiana distingue le risposte compassionevoli da quelle autocritiche: non è corretto trattarle automaticamente come estremi opposti di un unico punteggio. Il questionario collegato esplora soltanto alcune risposte compassionevoli riferite."), List.of()),
                            new GuideSection("Tre lenti", "Gentilezza, umanità condivisa ed equilibrio", List.of(
                                    "La gentilezza può apparire nel linguaggio usato con sé e nel concedersi una pausa. L'umanità condivisa consiste nel ricordare che difficoltà ed errori fanno parte dell'esperienza umana, senza minimizzare la propria situazione.",
                                    "L'attenzione equilibrata riguarda il riconoscere ciò che si prova senza esserne completamente assorbiti. Le tre aree del questionario sono lenti editoriali, non fattori psicometrici dimostrati per questi item."), List.of()),
                            new GuideSection("Distinzioni", "Non coincide con autostima o indulgenza", List.of(
                                    "L'autostima riguarda la valutazione del proprio valore o delle proprie capacità; l'autocompassione riguarda la risposta a sé in una difficoltà. I due aspetti possono intrecciarsi, ma non sono identici.",
                                    "Trattarsi con rispetto non equivale a evitare responsabilità o rinunciare a migliorare. Alcuni esperimenti hanno studiato la motivazione dopo un errore, ma non dimostrano che ogni persona diventi più motivata in ogni contesto."), List.of()),
                            new GuideSection("Contesto", "Le circostanze cambiano le possibilità", List.of(
                                    "Stanchezza, stress, isolamento, norme culturali e qualità delle relazioni possono influenzare il modo in cui una persona si tratta. Una risposta poco frequente negli ultimi mesi non identifica un tratto immutabile.",
                                    "Essere gentili con sé non sostituisce sostegno concreto, protezione o cambiamenti nelle condizioni che producono difficoltà. Osservare quando una risposta è possibile e quando manca può essere più utile che giudicarsi."), List.of()),
                            new GuideSection("Risultati", "Come leggere il questionario collegato", List.of(
                                    "Le 12 domande originali chiedono quanto spesso, negli ultimi sei mesi, sono comparse alcune risposte compassionevoli. I risultati descrivono la distribuzione delle risposte tra tre aree; non misurano l'intera autocompassione o l'autocritica.",
                                    "Le soglie sono editoriali, senza norme o cut-off validati. Questo strumento non è una forma breve della Self-Compassion Scale e non permette diagnosi, graduatorie o confronti clinici."), List.of()),
                            new GuideSection("Supporto", "Quando parlarne con qualcuno", List.of(
                                    "Se la sofferenza o l'autocritica interferiscono con la vita quotidiana, un professionista può aiutarti a comprendere la situazione nel suo contesto, indipendentemente da questo risultato.",
                                    "Una frequenza elevata di risposte gentili non esclude altre difficoltà o il bisogno di aiuto. Se sei in pericolo immediato in Italia, chiama il 112."), List.of())
                    ),
                    "Questionario originale, informativo e non validato: esplora solo alcune risposte compassionevoli verso di sé, senza misurare l'intero costrutto né assegnare valori clinici.",
                    "Questa guida separa le risposte compassionevoli dall'autocritica, distingue autocompassione da autostima e indulgenza e contestualizza le soglie editoriali del questionario.",
                    List.of(
                            new GuideReference("Italian self-compassion structure — Fuochi, Voci e Moè", "https://doi.org/10.1007/s12671-025-02516-9", "Sei campioni italiani consultati per distinguere risposte compassionevoli e non compassionevoli; non validano gli item originali."),
                            new GuideReference("Italian Self-Compassion Scale — Veneziani, Fuochi e Voci", "https://doi.org/10.1016/j.paid.2017.06.028", "Studio italiano consultato per la struttura dello strumento esistente e la distinzione dall'autostima; non fornisce norme per questo questionario."),
                            new GuideReference("Self-Compassion Scale short form — Raes e colleghi", "https://doi.org/10.1002/cpp.702", "Studio europeo consultato per la cautela nell'interpretazione di una forma breve; misura e campioni diversi non sono trasferibili."),
                            new GuideReference("Self-Compassion — Neff", "https://doi.org/10.1080/15298860309027", "Lavoro fondativo consultato per le tre componenti teoriche; nessun item della scala è riprodotto."),
                            new GuideReference("Self-compassion and motivation — Breines e Chen", "https://doi.org/10.1177/0146167212445599", "Esperimenti consultati per non equiparare gentilezza e rinuncia a migliorare; effetti di gruppo non garantiscono esiti individuali.")
                    )
            ),
            new InformationGuide(
                    "ruminazione-mentale", "ruminazione-mentale",
                    "Pensieri ripetitivi sul passato",
                    "Ruminazione mentale: quando il pensiero torna agli episodi difficili",
                    "Ruminazione mentale: guida | Spazio Test",
                    "Comprendere il ritorno ripetuto a esperienze già avvenute, distinguendo riflessione, preoccupazione futura e limiti di un questionario informativo.",
                    "Ripensare a un errore o a una conversazione può aiutare a capire e scegliere. A volte, però, gli stessi temi ritornano senza aggiungere informazioni o un passo concreto: questa guida esplora il processo senza attribuire una diagnosi.",
                    List.of(
                            new GuideSection("In breve", "Che cosa intendiamo qui per ruminazione", List.of(
                                    "Il termine può indicare forme diverse di pensiero ripetitivo. Qui ci riferiamo soprattutto al ritorno su episodi spiacevoli già avvenuti, alle valutazioni che ne seguono e alla difficoltà di distogliere l'attenzione.",
                                    "La ricerca sulla ruminazione depressiva e sul pensiero negativo ripetitivo usa strumenti e popolazioni differenti. Un pensiero frequente non identifica da solo depressione, ansia o un disturbo ossessivo."), List.of()),
                            new GuideSection("Tre lenti", "Ritorno, valutazione e persistenza", List.of(
                                    "Si può tornare mentalmente su un episodio, chiedersi che cosa significhi e poi notare che quel tema occupa attenzione durante altre attività. Questi passaggi non devono essere presenti insieme né nella stessa misura.",
                                    "Le tre aree del questionario collegato sono lenti editoriali: gli studi su RRS e PTQ non ne convalidano la struttura, gli item o le soglie. Piccole differenze tra barre non rappresentano una classifica personale."), List.of()),
                            new GuideSection("Distinzioni", "Riflessione utile e preoccupazione futura", List.of(
                                    "Tornare a un fatto può servire a comprenderlo, imparare o decidere un'azione. Contano contenuto, contesto e modalità concreta o astratta, non soltanto il numero di volte in cui il pensiero compare.",
                                    "La preoccupazione riguarda spesso ciò che potrebbe accadere; la guida e il test qui collegati delimitano il focus a ciò che è già avvenuto. Le esperienze possono sovrapporsi, ma i risultati non distinguono clinicamente ruminazione e rimuginio."), List.of()),
                            new GuideSection("Contesto", "Perché un episodio può restare aperto", List.of(
                                    "Un conflitto irrisolto, un cambiamento importante, stress, dolore o mancanza di informazioni possono far tornare un pensiero. Il questionario non stabilisce se la situazione sia stata ingiusta né se il problema abbia una soluzione semplice.",
                                    "Anche sonno, tempo disponibile, sostegno e condizioni di sicurezza possono influenzare l'attenzione. Un risultato non attribuisce a chi risponde la responsabilità delle circostanze che sta vivendo."), List.of()),
                            new GuideSection("Risultati", "Come leggere il questionario", List.of(
                                    "Le 12 domande originali chiedono frequenza nell'ultimo mese e restituiscono tre aree descrittive. Il punteggio globale non è mostrato e le soglie sono editoriali, non norme, percentili o valori clinici.",
                                    "Lo strumento non è validato, non è una forma breve della RRS o del PTQ e non misura la qualità delle conclusioni raggiunte. Una risposta bassa non esclude un episodio molto difficile; una risposta alta non prova una condizione clinica."), List.of()),
                            new GuideSection("Supporto", "Se i pensieri occupano troppo spazio", List.of(
                                    "Se i pensieri causano sofferenza persistente o interferiscono con sonno, attività e relazioni, puoi parlarne con un medico o un professionista della salute mentale. Il confronto può considerare eventi, contesto, altri sintomi e possibilità di sostegno senza affidarsi a una scheda online.",
                                    "Il test non rileva pensieri suicidari né valuta la sicurezza. In caso di pericolo immediato in Italia chiama il 112; non aspettare un particolare profilo del questionario."), List.of())
                    ),
                    "Questionario originale, informativo e non validato: descrive alcune esperienze nell'ultimo mese senza diagnosi, punteggio clinico o norme.",
                    "La guida distingue pensiero sul passato e preoccupazione futura, chiarisce che la riflessione può essere utile e spiega i limiti delle tre aree editoriali.",
                    List.of(
                            new GuideReference("Italian Ruminative Responses Scale — Palmieri, Gasparre e Lanciano", "https://doi.org/10.1285/i17201632vXn17p15", "Studio italiano di 462 studenti consultato per componenti della ruminazione depressiva; campione, misura e metodo non validano il questionario originale."),
                            new GuideReference("Italian repetitive negative thinking — Ghezzi e colleghi", "https://doi.org/10.1007/s41811-023-00162-4", "Studio trasversale italiano su 324 adulti consultato per il processo ripetitivo; campione di convenienza e associazioni non dimostrano causalità."),
                            new GuideReference("Belgian RRS factor structure — Griffith e Raes", "https://doi.org/10.1027/1015-5759/a000231", "Analisi europea consultata per la struttura non uniforme di brooding e reflection; non fornisce fattori o punteggi trasferibili."),
                            new GuideReference("Perseverative Thinking Questionnaire — Ehring e colleghi", "https://doi.org/10.1016/j.jbtep.2010.12.003", "Sviluppo del PTQ consultato per ripetizione, intrusione e distacco dell'attenzione; include contenuti futuri e non valida questi item."),
                            new GuideReference("Constructive and unconstructive thought — Watkins", "https://doi.org/10.1037/0033-2909.134.2.163", "Revisione consultata per distinguere riflessione costruttiva e ripetizione meno utile; non consente di giudicare il singolo episodio."),
                            new GuideReference("Rethinking Rumination — Nolen-Hoeksema e colleghi", "https://doi.org/10.1111/j.1745-6924.2008.00088.x", "Revisione consultata per confini con depressione e preoccupazione; risultati di gruppo non si trasferiscono a diagnosi individuali."),
                            new GuideReference("Worry and rumination distinction — Hoyer e colleghi", "https://doi.org/10.3205/psm000062", "Studio tedesco di studenti consultato per la distinzione imperfetta dei termini quotidiani; non stabilisce confini clinici netti.")
                    )
            ),
            new InformationGuide(
                    "dismorfofobia", "dismorfofobia",
                    "Dismorfofobia (disturbo da dismorfismo corporeo)",
                    "Dismorfofobia e disturbo da dismorfismo corporeo: che cosa osservare",
                    "Dismorfofobia: guida sul dismorfismo corporeo | Spazio Test",
                    "Pensieri sull'aspetto, verifiche, evitamento e impatto quotidiano: una guida prudente al disturbo da dismorfismo corporeo e ai limiti del questionario.",
                    "Le preoccupazioni sull'aspetto sono esperienze umane diverse. Quando occupano molto tempo o interferiscono con la vita quotidiana, meritano ascolto e una valutazione contestuale, non una diagnosi ricavata da un test online.",
                    List.of(
                            new GuideSection("In breve", "Dismorfofobia e diagnosi non sono sinonimi di disagio per l'aspetto", List.of(
                                    "Dismorfofobia è un termine usato per parlare del disturbo da dismorfismo corporeo. La valutazione clinica considera preoccupazioni persistenti per caratteristiche percepite dell'aspetto, comportamenti ripetitivi o evitamento, disagio o interferenza e possibili spiegazioni alternative.",
                                    "Questa guida non può stabilire se una caratteristica fisica sia visibile agli altri né se una persona abbia il disturbo. Disagio e bisogno di aiuto sono reali anche quando una diagnosi non è presente o non è nota."), List.of()),
                            new GuideSection("Esperienze", "Pensieri, verifiche e scelte quotidiane", List.of(
                                    "Alcune persone tornano spesso con il pensiero a un aspetto del corpo, controllano immagini o specchi, cercano pareri oppure evitano certe situazioni. Verifica ed evitamento possono comparire in momenti diversi nella stessa persona.",
                                    "Nessuna di queste azioni, presa da sola, dimostra un disturbo: contano tempo occupato, disagio, interferenza, contesto e significato per chi le vive. Vestirsi, curarsi e fare sport non sono comportamenti patologici in sé."), List.of()),
                            new GuideSection("Confini", "Muscolatura, salute e disturbi alimentari", List.of(
                                    "La preoccupazione può riguardare qualunque aspetto, inclusa la muscolatura; non è necessario praticare bodybuilding e il questionario non presume un focus corporeo specifico. La ricerca sulla dismorfia muscolare non risolve ancora del tutto la sua collocazione rispetto ad altri quadri.",
                                    "Condizioni dermatologiche o mediche, cambiamenti del corpo, stigma e disturbi alimentari possono richiedere percorsi differenti o coesistere. Un professionista può esplorare anche questi aspetti; un questionario generico non può distinguerli in modo affidabile."), List.of()),
                            new GuideSection("Ricerca", "Che cosa mostrano gli studi italiani", List.of(
                                    "In Italia sono stati studiati il Body Image Concern Inventory in un campione volontario del Centro e Sud e il Questionario sul Dismorfismo Corporeo in un campione di comunità. Sono strumenti diversi da quello di Spazio Test, con campioni e proprietà specifici.",
                                    "Una revisione metodologica del 2026 ha trovato strumenti self-report promettenti, ma poca evidenza su equivalenza fra gruppi ed errore di misura. Nessuno studio citato convalida le quattro aree, i 16 item o le soglie di questo questionario."), List.of()),
                            new GuideSection("Risultati", "Come leggere il questionario collegato", List.of(
                                    "Le domande originali descrivono la frequenza nell'ultimo mese di pensieri, verifiche, gestione ed interferenza riferita. Le barre delle quattro aree sono trasformazioni delle risposte; le soglie sono editoriali, non valori clinici o confronti con altre persone.",
                                    "Il risultato non identifica né esclude il disturbo da dismorfismo corporeo, non valuta la sicurezza e non sostituisce una visita. Un profilo basso non cancella una difficoltà importante; un profilo alto non stabilisce la causa o una diagnosi."), List.of()),
                            new GuideSection("Supporto", "Quando chiedere un confronto", List.of(
                                    "Se i pensieri sull'aspetto causano disagio o interferiscono con attività, relazioni, sonno o salute, parlane con un medico o un professionista della salute mentale indipendentemente dal profilo ottenuto. Una valutazione può considerare anche condizioni fisiche, alimentazione, contesto sociale e sicurezza.",
                                    "Per il disturbo da dismorfismo corporeo esistono percorsi di cura studiati, tra cui interventi psicologici specifici secondo le linee guida NICE. Il questionario non propone un trattamento personalizzato né rileva pensieri di autolesionismo; se c'è un pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale, informativo e non validato: non diagnostica il disturbo da dismorfismo corporeo né esclude altre cause di disagio.",
                    "La guida distingue preoccupazioni per l'aspetto, disturbo clinico e possibili contesti alternativi, spiegando quando il sostegno professionale può essere utile.",
                    List.of(
                            new GuideReference("Italian Body Image Concern Inventory — Luca e colleghi", "https://doi.org/10.1016/j.bodyim.2011.04.007", "Studio psicometrico su 412 volontari italiani consultato per il contesto linguistico; campione non clinico e regionale, nessuna proprietà trasferita."),
                            new GuideReference("Italian Questionario sul Dismorfismo Corporeo — Cerea e colleghi", "https://doi.org/10.24193/jebp.2017.1.4", "Studio su 615 persone di comunità italiane consultato per la misurazione locale; struttura, item e cut-off non sono trasferibili."),
                            new GuideReference("NICE OCD and BDD guideline CG31", "https://www.nice.org.uk/guidance/cg31/chapter/Recommendations", "Linea guida consultata per valutazione contestuale, attenzione all'interferenza e orientamento ai servizi; non convalida il test."),
                            new GuideReference("COSMIN review of BDD self-report measures — Hogg e colleghi", "https://doi.org/10.1016/j.jocrd.2026.101000", "Revisione di 42 studi consultata per limiti di invarianza ed errore di misura; non include questo questionario."),
                            new GuideReference("Muscle dysmorphia systematic review — Cooper e colleghi", "https://doi.org/10.1002/eat.23349", "Revisione di 40 studi consultata per includere la muscolatura nel tema senza farne una diagnosi o sottoscala separata."),
                            new GuideReference("BDD treatment consensus — Fineberg e colleghi", "https://doi.org/10.1097/YIC.0000000000000342", "Consenso clinico consultato per il valore del supporto professionale; nessun trattamento viene dedotto dal risultato individuale."),
                            new GuideReference("WHO ICD-11 clinical descriptions", "https://www.who.int/publications/i/item/9789240077263", "Manuale clinico consultato per confini diagnostici e necessità di valutazione professionale; non è uno strumento di screening dell'app.")
                    )
            ),
            new InformationGuide(
                    "bisogno-controllo", "bisogno-controllo",
                    "Bisogno di controllo e prevedibilità",
                    "Bisogno di controllo: quando cercare prevedibilità diventa faticoso",
                    "Bisogno di controllo e prevedibilità: guida | Spazio Test",
                    "Prevedibilità, responsabilità e cambiamenti quotidiani: come distinguere una scelta utile da una rigidità che pesa.",
                    "Cercare informazioni, pianificare e preferire una certa autonomia sono spesso risposte ragionevoli. Può essere utile osservare quando la ricerca di controllo sostiene una scelta e quando invece rende difficile condividerla o adattarla.",
                    List.of(
                            new GuideSection("In breve", "Che cosa significa qui bisogno di controllo", List.of(
                                    "Il desiderio di influire sugli eventi della propria vita è diverso dalla possibilità effettiva di farlo. La ricerca distingue anche il bisogno di controllabilità dalla prevedibilità di ciò che accade: sono temi vicini, ma non identici in ogni situazione.",
                                    "Questa guida riguarda attività quotidiane e margini di scelta personali. Non identifica un disturbo e non valuta il controllo esercitato su altre persone."), List.of()),
                            new GuideSection("Tre lenti", "Anticipo, gestione diretta e cambiamenti", List.of(
                                    "Prima di agire si possono cercare dettagli e programmare passaggi. Durante un'attività si può preferire occuparsi personalmente delle decisioni o ricontrollare un compito condiviso. Dopo un imprevisto si può aver bisogno di tempo per trovare un'alternativa.",
                                    "Sono tre lenti editoriali del questionario collegato, non tre fattori scientificamente dimostrati per questi item. Le occasioni di delegare, decidere e incontrare imprevisti non sono distribuite allo stesso modo tra le persone."), List.of()),
                            new GuideSection("Distinzioni", "Non è sinonimo di ansia, perfezionismo o compulsioni", List.of(
                                    "Una pianificazione frequente può dipendere da responsabilità concrete, richieste di lavoro, salute o poca prevedibilità dell'ambiente. L'intolleranza dell'incertezza riguarda la risposta all'ignoto; il perfezionismo gli standard; le compulsioni hanno caratteristiche e contesti specifici. Un comportamento visibile può avere funzioni diverse.",
                                    "La ricerca italiana sulla paura di perdere il controllo considera soprattutto pensieri, emozioni, corpo e comportamento. Non convalida una misura generale del desiderio di controllare gli eventi quotidiani e non autorizza a trasferirne punteggi."), List.of()),
                            new GuideSection("Contesto", "Il controllo possibile non è uguale per tutti", List.of(
                                    "Un imprevisto costoso, poche risorse, obblighi di cura o un ambiente instabile possono rendere prudente verificare dettagli e preparare alternative. Al contrario, in una situazione sicura, delegare o cambiare piano può essere più semplice.",
                                    "Chiedersi quale scelta fosse realisticamente disponibile è più informativo che giudicare una risposta isolata. Il questionario non misura la qualità delle decisioni né attribuisce responsabilità per circostanze esterne."), List.of()),
                            new GuideSection("Risultati", "Come leggere il test collegato", List.of(
                                    "Le dodici domande originali riguardano gli ultimi tre mesi e descrivono la frequenza delle risposte in tre aree. Le barre trasformano le risposte; le soglie sono editoriali, non norme, cut-off o percentili.",
                                    "Il questionario non è validato, non è una versione breve di DCS o NCP-q e non mostra un punteggio globale. Un profilo contenuto non esclude una difficoltà circoscritta; uno ampio non indica una diagnosi."), List.of()),
                            new GuideSection("Supporto", "Quando confrontarsi con qualcuno", List.of(
                                    "Se anticipare, verificare o affrontare cambiamenti richiede molto tempo, provoca sofferenza o limita attività e relazioni, puoi parlarne con un professionista indipendentemente dal risultato. Un confronto considera contesto, durata, funzione dei comportamenti e alternative praticabili.",
                                    "Questo test non valuta la sicurezza né suggerisce trattamenti individuali. In caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale, informativo e non validato: descrive alcune risposte di controllo e prevedibilità senza diagnosi, norme o misura di gravità.",
                    "La guida distingue desiderio e possibilità di controllo, contestualizza pianificazione e imprevisti e chiarisce la differenza rispetto ad ansia, perfezionismo e compulsioni.",
                    List.of(
                            new GuideReference("Italian Beliefs About Losing Control Inventory — Pardini e colleghi", "https://doi.org/10.1371/journal.pmen.0000325", "Studio italiano su paura di perdere il controllo, distinto dalla preferenza per prevedibilità quotidiana; non valida il questionario originale."),
                            new GuideReference("Need for Controllability and Predictability questionnaire — Ramakers e colleghi", "https://doi.org/10.5114/hpr/195733", "Studio belga sul bisogno di controllabilità e prevedibilità consultato per delimitare il tema; lingua, campioni e struttura non si trasferiscono."),
                            new GuideReference("The desirability of control — Burger e Cooper", "https://doi.org/10.1007/BF00994052", "Studio fondativo consultato per distinguere motivazione al controllo e locus of control; non fornisce item o soglie per l'app."),
                            new GuideReference("A guide to constructs of control — Skinner", "https://pubmed.ncbi.nlm.nih.gov/8831161/", "Revisione concettuale consultata per distinguere controllo possibile e percepito; non costituisce validazione psicometrica."))
            ),
            new InformationGuide(
                    "camaleonte-sociale", "camaleonte-sociale",
                    "Camaleonte sociale: adattarsi agli altri",
                    "Camaleonte sociale: quando cambia il modo di presentarsi",
                    "Camaleonte sociale e adattamento sociale: guida | Spazio Test",
                    "Che cosa significa adattare il modo di parlare e presentarsi agli altri, quando può essere utile e quando può pesare.",
                    "Cambiare tono, parole o ciò che si dichiara in contesti diversi è comune. La metafora del camaleonte sociale aiuta a osservare queste differenze, ma non descrive una diagnosi o una personalità falsa.",
                    List.of(
                            new GuideSection("In breve", "Che cosa significa camaleonte sociale", List.of(
                                    "La ricerca sull'auto-monitoraggio sociale studia come alcune persone osservano i segnali del contesto e regolano la propria presentazione. I modelli psicometrici non coincidono perfettamente: anche uno studio italiano ha trovato componenti distinte, anziché un'unica dimensione semplice.",
                                    "Nel linguaggio comune 'camaleonte sociale' può comprendere sia cambiamenti utili alla comunicazione sia scelte vissute come costose. Questa guida non equipara la frequenza dell'adattamento a inautenticità."), List.of()),
                            new GuideSection("Tre lenti", "Segnali, espressione e posizioni dichiarate", List.of(
                                    "Si può osservare il tono delle persone presenti, cambiare il proprio registro linguistico o scegliere se dichiarare un'opinione. Sono comportamenti differenti: notare un segnale non significa necessariamente cambiare posizione.",
                                    "Le tre aree del questionario collegato sono scelte editoriali per descrivere risposte, non fattori validati. Una posizione dichiarata diversa può anche riflettere un reale ripensamento, oppure una scelta prudente in un contesto poco sicuro."), List.of()),
                            new GuideSection("Distinzioni", "Adattamento, compiacenza e camuffamento non coincidono", List.of(
                                    "Il people pleasing riguarda soprattutto la priorità data all'approvazione altrui, spesso con difficoltà a proteggere i propri bisogni. Cambiare modo di parlare, invece, può semplicemente rendere un messaggio comprensibile a interlocutori diversi.",
                                    "Il camuffamento autistico è studiato in un ambito specifico, con esperienze e possibili costi propri. Il questionario qui proposto non identifica neurodivergenza né deduce camuffamento da una risposta frequente."), List.of()),
                            new GuideSection("Contesto", "Quando l'adattamento è scelto e quando pesa", List.of(
                                    "Lavoro, lingua, cultura, rapporti gerarchici e sicurezza possono richiedere registri diversi. Osservare il margine di scelta reale è più utile che etichettare un gesto come sincero o falso.",
                                    "Se dopo alcune interazioni rimangono fatica, sensazione di non poter esprimere dissenso o timore delle conseguenze, può essere utile riflettere su quali contesti lo provocano. Non tutte le persone possono esporsi allo stesso modo senza rischi."), List.of()),
                            new GuideSection("Risultati", "Come leggere il test collegato", List.of(
                                    "Le dodici domande originali chiedono la frequenza negli ultimi tre mesi in tre aree. Le barre sono trasformazioni delle risposte e le soglie sono editoriali; non esistono norme, cut-off o punteggi clinici per questo questionario.",
                                    "Non viene mostrato un punteggio globale: aree diverse non vengono sommate come se fossero una sola qualità. Un profilo basso non esclude un episodio importante e uno ampio non implica falsità o disagio."), List.of()),
                            new GuideSection("Supporto", "Quando chiedere un confronto", List.of(
                                    "Se adattarti agli altri richiede molta energia, limita ciò che puoi dire o interferisce con relazioni e benessere, puoi parlarne con un professionista indipendentemente dal risultato. Esplorare contesto, sicurezza e alternative disponibili conta più di una soglia editoriale.",
                                    "Il questionario non valuta la sicurezza né suggerisce una causa individuale. Se temi una reazione violenta al dissenso, cerca sostegno adatto al contesto; per un pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale, informativo e non validato: descrive alcuni modi di adattare la presentazione sociale, senza misurare autenticità o formulare diagnosi.",
                    "La guida distingue adattamento sociale, people pleasing e camuffamento autistico, considerando scelta, contesto e sicurezza.",
                    List.of(
                            new GuideReference("Italian standardization of the Self Monitoring Scale — Delle Grazie", "https://doi.org/10.1482/26764", "Studio italiano su 291 persone consultato per la struttura non unidimensionale dell'auto-monitoraggio; la scala diversa non valida il test originale."),
                            new GuideReference("Autistic camouflaging systematic review — Cook e colleghi", "https://doi.org/10.1016/j.cpr.2021.102080", "Revisione europea di 29 studi consultata per distinguere il camuffamento autistico dall'adattamento sociale generico; non identifica neurodivergenza nel singolo."),
                            new GuideReference("Revision of the self-monitoring scale — Lennox e Wolfe", "https://doi.org/10.1037/0022-3514.46.6.1349", "Revisione statunitense consultata per distinguere attenzione ai segnali, modifica della presentazione e preoccupazione per l'appropriatezza; nessun fattore è trasferito."),
                            new GuideReference("Self-monitoring of expressive behavior — Snyder", "https://doi.org/10.1037/h0037039", "Lavoro fondativo consultato per l'idea di regolazione della presentazione secondo i segnali sociali; non valida item o soglie dell'app."))
            ),
            new InformationGuide(
                    "stonewalling", "stonewalling",
                    "Stonewalling nelle relazioni",
                    "Stonewalling: quando il dialogo si interrompe durante un conflitto",
                    "Stonewalling nelle relazioni: significato e limiti | Spazio Test",
                    "Che cosa descrive lo stonewalling, come distinguerlo da una pausa e perché il contesto conta più di un'etichetta.",
                    "Stonewalling è una parola usata per descrivere il ritiro dal dialogo durante un conflitto. Una conversazione interrotta può avere significati diversi: osservare come avviene e se si riesce a riprenderla è più utile che indovinare le intenzioni dell'altra persona.",
                    List.of(
                            new GuideSection("In breve", "Un comportamento nel conflitto, non una diagnosi", List.of(
                                    "Nella ricerca sulle coppie il ritiro dall'interazione è studiato spesso insieme alle richieste di confronto o cambiamento dell'altro partner. Stonewalling descrive la chiusura del dialogo in quel contesto, ma non è una diagnosi né una prova di indifferenza o manipolazione.",
                                    "Una risposta breve, il silenzio o l'allontanamento non bastano da soli a stabilire che cosa stia accadendo. Contano la situazione, la possibilità di interrompersi in sicurezza e ciò che succede quando il conflitto si è calmato."), List.of()),
                            new GuideSection("Dinamica", "Quando il confronto si blocca", List.of(
                                    "Può accadere che una persona chieda di discutere un problema mentre l'altra smette di rispondere, cambia argomento o si allontana. Se il confronto resta irrisolto e il ritiro si ripete, entrambe possono vivere più fatica nel comunicare.",
                                    "Uno studio italiano e una meta-analisi hanno trovato associazioni tra la dinamica richiesta–ritiro e la soddisfazione di coppia. Non dimostrano che una persona causi da sola il problema, né permettono di prevedere l'esito di una relazione."), List.of()),
                            new GuideSection("Distinzioni", "Pausa, sovraccarico e silenzio punitivo", List.of(
                                    "Una pausa comunicata per calmarsi, con la possibilità di concordare quando riprendere, è diversa dal lasciare sistematicamente senza risposta una questione importante. Anche il sovraccarico emotivo può accompagnare un conflitto: non se ne può dedurre la causa da ciò che si vede dall'esterno.",
                                    "Il silent treatment indica spesso un silenzio usato come esclusione o pressione; stonewalling, nel senso qui usato, riguarda il ritiro durante il conflitto. I due termini possono sovrapporsi nel linguaggio comune, ma nessuno dei due consente di accertare intenzioni punitive in un caso specifico."), List.of()),
                            new GuideSection("Contesto", "Osservare senza attribuire colpe", List.of(
                                    "Può essere utile chiedersi se il dialogo riprende, se entrambi possono fare una pausa, se il tema viene poi affrontato e se è possibile esprimere un disaccordo senza paura. Un solo episodio non definisce l'intera relazione.",
                                    "L'età, la durata della relazione, le condizioni di stress e la sicurezza possono cambiare il modo in cui una coppia affronta il conflitto. Gli studi citati riguardano soprattutto coppie e non forniscono regole universali per ogni relazione o persona."), List.of()),
                            new GuideSection("Supporto", "Quando la sicurezza viene prima del confronto", List.of(
                                    "Se i conflitti restano bloccati e questo causa sofferenza, un confronto con un professionista può aiutare a comprendere il contesto e le possibilità concrete, senza trasformare un'etichetta in una diagnosi. Non è necessario forzare una conversazione quando non ci si sente al sicuro.",
                                    "Controllo, intimidazione, isolamento o minacce richiedono attenzione indipendentemente dalla presenza di silenzio. In Italia, in caso di pericolo immediato chiama il 112; per violenza di genere o stalking il servizio pubblico 1522 offre orientamento."), List.of()),
                            new GuideSection("Ricerca e limiti", "Che cosa gli studi non possono dirti", List.of(
                                    "Le ricerche italiane ed europee consultate studiano principalmente la dinamica richiesta–ritiro nelle coppie, non una misura autonoma dello stonewalling. Gli studi internazionali distinguono forme di disimpegno e riportano associazioni, ma non leggono le intenzioni della persona di cui stai pensando.",
                                    "Questa guida è informativa: non offre domande, punteggi o un test e non accerta se una relazione sia sana o dannosa. Le esperienze individuali richiedono ascolto e contesto, soprattutto quando sono presenti paura o limitazioni della libertà."), List.of())
                    ),
                    null,
                    "Questa guida distingue il ritiro nel conflitto dalla pausa comunicata e dal silenzio usato come pressione, mantenendo separati comportamento osservabile, contesto e intenzioni non verificabili.",
                    List.of(
                            new GuideReference("Demand-withdraw, couple satisfaction and relationship duration — Donato e colleghi", "https://doi.org/10.1016/j.sbspro.2014.04.410", "Studio italiano longitudinale su 176 coppie consultato per la dinamica richiesta–ritiro e le sue associazioni; non identifica cause o intenzioni individuali."),
                            new GuideReference("Spouses' demand and withdrawal during marital conflict — Siffert e Schwarz", "https://doi.org/10.1177/0265407510382061", "Studio europeo su 126 coppie consultato per distinguere comportamenti dei partner e benessere riferito; non stabilisce colpe o causalità."),
                            new GuideReference("Demand/withdraw meta-analysis — Schrodt, Witt e Shimkowski", "https://doi.org/10.1080/03637751.2013.813632", "Meta-analisi di 74 studi consultata per l'associazione con esiti relazionali e comunicativi; non consente previsioni sul singolo rapporto."),
                            new GuideReference("Two types of disengagement during couples' conflicts — Nichols e colleghi", "https://doi.org/10.1037/pas0000045", "Tre studi statunitensi consultati per distinguere ritiro e immobilità passiva; lo strumento studiato non viene trasferito all'app."),
                            new GuideReference("Emotional flooding in couple conflicts — Malik, Heyman e Slep", "https://doi.org/10.1037/fam0000584", "Studio statunitense su 233 coppie consultato per il ruolo possibile del sovraccarico emotivo; non dimostra la causa del ritiro individuale."),
                            new GuideReference("Violenza psicologica: definizioni e indicatori — ISTAT", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni italiane consultate per distinguere controllo, intimidazione e isolamento dal solo ritiro nel conflitto; dati riferiti alle donne."),
                            new GuideReference("Psychological violence — EIGE", "https://eige.europa.eu/publications-resources/thesaurus/terms/1241", "Definizione istituzionale europea consultata per mantenere la sicurezza distinta dall'etichetta stonewalling; non classifica un singolo episodio."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Servizio pubblico italiano citato per l'orientamento in situazioni di violenza di genere o stalking; non sostituisce il 112 nelle emergenze."))
            ),
            new InformationGuide(
                    "silent-treatment", "silent-treatment",
                    "Silent treatment nelle relazioni",
                    "Silent treatment: quando il silenzio diventa esclusione",
                    "Silent treatment: significato, effetti e limiti | Spazio Test",
                    "Che cosa indica il silent treatment, come distinguerlo da una pausa e quando considerare contesto e sicurezza.",
                    "Essere ignorati da una persona significativa può lasciare domande senza risposta. Silent treatment è un nome per questa esperienza di esclusione comunicativa, non una diagnosi né una prova delle intenzioni dell'altra persona.",
                    List.of(
                            new GuideSection("In breve", "Che cosa si intende per silent treatment", List.of(
                                    "Si parla di silent treatment quando in una relazione stretta una persona smette di rispondere o di rivolgersi all'altra e quest'ultima vive il silenzio come esclusione. Il termine descrive una dinamica possibile, non dice da solo perché accade o chi ne sia responsabile.",
                                    "La ricerca disponibile riguarda soprattutto relazioni adulte e riporta esperienze diverse. Per capire un episodio contano durata, ripetizione, circostanze e ciò che accade dopo, non soltanto l'assenza di parole."), List.of()),
                            new GuideSection("Esperienza", "Incertezza e reazioni possibili", List.of(
                                    "Quando mancano spiegazioni può essere difficile capire se e quando il dialogo riprenderà. Tristezza, rabbia, colpa o il desiderio di cercare una risposta sono reazioni possibili, non una misura della causa del silenzio.",
                                    "Due studi italiani hanno esaminato emozioni associate a episodi ricordati o a scenari di silent treatment. Non permettono di dedurre l'intenzione di una persona concreta né di prevedere l'effetto a lungo termine su una relazione."), List.of()),
                            new GuideSection("Distinzioni", "Non ogni silenzio è esclusione", List.of(
                                    "Una pausa comunicata per calmarsi, il silenzio condiviso senza disagio e la scelta di interrompere contatti per proteggersi non equivalgono automaticamente al silent treatment. Anche differenze culturali, stanchezza o difficoltà a parlare possono contare: il motivo non è leggibile dall'esterno.",
                                    "Lo stonewalling, trattato in una guida separata, riguarda soprattutto il ritiro dal confronto durante un conflitto. Le situazioni possono sovrapporsi, ma qui il fuoco è l'esperienza di essere lasciati senza comunicazione o chiarimento, anche fuori da una discussione."), List.of()),
                            new GuideSection("Contesto", "Osservare il modello, non attribuire intenzioni", List.of(
                                    "Può essere utile notare se il silenzio ricorre dopo alcune richieste o divergenze, quanto dura, se è possibile concordare una ripresa e come incide sulla libertà di esprimersi. Sono osservazioni personali, non criteri per classificare una persona o una relazione.",
                                    "Se il contesto è sicuro, si può chiedere con chiarezza se serve una pausa e quando sia possibile tornare a parlare. Non è un obbligo inseguire una risposta: proteggere i propri confini e cercare sostegno sono alternative legittime."), List.of()),
                            new GuideSection("Sicurezza", "Quando il silenzio si accompagna ad altri segnali", List.of(
                                    "Se oltre al silenzio ci sono minacce, isolamento, controllo o paura delle conseguenze del dissenso, la priorità è la sicurezza. Le definizioni ISTAT considerano queste condotte nel loro insieme; una mancata risposta, da sola, non prova violenza psicologica.",
                                    "In Italia il 1522 offre orientamento per violenza di genere e stalking; per un pericolo immediato chiama il 112. Non tentare un confronto se potrebbe esporti a un rischio maggiore."), List.of()),
                            new GuideSection("Limiti", "Una guida, non una valutazione della relazione", List.of(
                                    "La revisione disponibile riunisce pochi studi eterogenei, spesso basati su racconti dei partecipanti. Le evidenze italiane specifiche non bastano per applicare categorie o previsioni a una coppia adulta individuale.",
                                    "Questa scheda non contiene un test, domande o punteggi e non stabilisce se qualcuno agisca per punire. Se l'esperienza si ripete o pesa sul benessere, parlarne con una persona fidata o un professionista può aiutare a considerare il contesto senza affidarsi a un'etichetta."), List.of())
                    ),
                    null,
                    "Questa guida distingue il silenzio vissuto come esclusione da pause, silenzi condivisi e confini di sicurezza, mantenendo separati impatto riferito e intenzioni non verificabili.",
                    List.of(
                            new GuideReference("Silent treatment in close adult relationships — Dubey e colleghi", "https://doi.org/10.3389/fpsyg.2026.1659694", "Revisione sistematica di 15 studi consultata per la descrizione e i limiti delle associazioni relazionali; non chiarisce intenzioni individuali."),
                            new GuideReference("Emotional reactions following silent treatment — Scarci e colleghi", "https://doi.org/10.1080/00224545.2026.2679679", "Due studi italiani consultati per le emozioni riportate o evocate dall'esclusione; ricordi e scenari non sono generalizzabili a ogni coppia adulta."),
                            new GuideReference("Intimate sounds of silence — Weinstein e colleghi", "https://doi.org/10.1007/s11031-024-10078-x", "Quattro studi consultati per distinguere funzioni diverse del silenzio tra partner; non identificano il motivo di un episodio di esclusione."),
                            new GuideReference("Violenza psicologica: definizioni e indicatori — ISTAT", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni italiane consultate per distinguere controllo, isolamento e minacce dalla sola mancata risposta; rilevazioni riferite alle donne."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Servizio pubblico italiano citato per l'orientamento in situazioni di violenza di genere o stalking; non sostituisce il 112 nelle emergenze."))
            ),
            new InformationGuide(
                    "trauma-bonding", "trauma-bonding",
                    "Trauma bonding nelle relazioni",
                    "Trauma bonding: comprendere il legame in una relazione abusiva",
                    "Trauma bonding nelle relazioni: significato e limiti | Spazio Test",
                    "Che cosa indica il trauma bonding nelle relazioni abusive, quali sono i limiti della ricerca e perché la sicurezza viene prima delle etichette.",
                    "Provare affetto o desiderare vicinanza verso una persona che ha fatto del male può sembrare contraddittorio. Trauma bonding è un termine usato per studiare questo legame in contesti di abuso e controllo, non una diagnosi né una spiegazione automatica della storia di qualcuno.",
                    List.of(
                            new GuideSection("In breve", "Un legame possibile, non una diagnosi", List.of(
                                    "Nella ricerca, trauma bonding descrive un attaccamento verso una persona che esercita violenza o controllo nella relazione. Alcuni studi hanno considerato l'asimmetria di potere e l'alternanza tra maltrattamento e momenti di vicinanza, ma non ogni persona in una relazione abusiva sviluppa lo stesso legame.",
                                    "Il termine non significa che due persone si avvicinino perché condividono un trauma. Non permette neppure di dedurre abuso da un sentimento intenso o da una relazione difficile: contano le condotte concrete e il contesto."), List.of()),
                            new GuideSection("Dinamica", "Perché l'attaccamento può coesistere con il danno", List.of(
                                    "Uno studio fondativo su donne recentemente uscite da relazioni abusive ha trovato associazioni tra attaccamento successivo alla separazione, maltrattamento intermittente e differenze di potere. È una possibile lente di lettura, non la prova che un ciclo identico si verifichi in ogni relazione.",
                                    "Affetto, ricordi positivi, speranza di cambiamento e paura possono coesistere. Il controllo, l'isolamento, le risorse economiche, i figli e la sicurezza possono restringere le alternative disponibili: restare o tornare non dimostra consenso alla violenza né una mancanza di volontà."), List.of()),
                            new GuideSection("Distinzioni", "Non confondere il legame con un'etichetta per ogni alternanza", List.of(
                                    "Attenzioni discontinue o conflitti non bastano per parlare di trauma bonding. In questa guida il contesto rilevante è quello di violenza o controllo, non la sola incertezza di una frequentazione. La guida su situazioni relazionali ambigue tratta un problema diverso.",
                                    "Neppure uno stile di attaccamento o un'esperienza infantile spiegano da soli ciò che accade oggi. Uno studio italiano ha esaminato attaccamento e storia di avversità in donne che avevano subito violenza, senza misurare direttamente il trauma bonding e senza attribuire loro la responsabilità degli abusi."), List.of()),
                            new GuideSection("Evidenze", "Che cosa gli studi non possono stabilire", List.of(
                                    "Gli studi specifici sul trauma bonding hanno campioni selezionati e non forniscono un criterio per riconoscerlo online o prevedere chi lascerà una relazione. Le associazioni con esperienze infantili o sintomi post-traumatici non dimostrano una causa nel singolo caso.",
                                    "La ricerca sul controllo coercitivo riporta associazioni con sofferenza psicologica, ma studia un fenomeno più ampio del trauma bonding. Non esiste qui un test, un punteggio o una soglia: un'etichetta non sostituisce l'ascolto della persona e la valutazione delle sue possibilità concrete."), List.of()),
                            new GuideSection("Sicurezza", "Quando cercare sostegno", List.of(
                                    "Minacce, isolamento, controllo degli spostamenti o delle risorse, paura e limitazioni della libertà meritano attenzione indipendentemente da quanto forte sia il legame. Se temi una reazione, non è necessario affrontare l'altra persona o interrompere la relazione secondo un piano suggerito online.",
                                    "Un servizio competente può aiutarti a considerare sicurezza, bisogni pratici e sostegno senza imporre decisioni. In Italia il 1522 offre orientamento per violenza di genere e stalking; se c'è un pericolo immediato chiama il 112. Se il contatto potrebbe essere controllato, valuta un momento e un mezzo sicuri per chiedere aiuto."), List.of()),
                            new GuideSection("Limiti", "Usare il termine senza colpevolizzare", List.of(
                                    "Trauma bonding non è una caratteristica della persona né una diagnosi del partner. Non è necessario riconoscersi nella definizione per prendere sul serio una condotta violenta o chiedere aiuto.",
                                    "Questa scheda è informativa e non decide se una relazione sia abusiva, se andarsene o quale percorso seguire. Un confronto con professionisti o servizi adatti al proprio contesto può tenere insieme vissuti, vincoli materiali, sicurezza e scelte della persona."), List.of())
                    ),
                    null,
                    "Questa guida separa l'attaccamento possibile in un contesto di abuso dai comportamenti di controllo e dai vincoli concreti, evitando di attribuire alla persona che subisce violenza la responsabilità del legame o della permanenza.",
                    List.of(
                            new GuideReference("Violenza psicologica: definizioni e indicatori — ISTAT", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni italiane consultate per descrivere isolamento, controllo e intimidazione; non misurano il trauma bonding né classificano una relazione individuale."),
                            new GuideReference("Complex trauma and attachment in IPV — Speranza e colleghi", "https://doi.org/10.3389/fpsyg.2021.769584", "Studio italiano su 98 donne reclutate nei servizi e 81 controlli consultato per distinguere storia di attaccamento e responsabilità della violenza; non misura il trauma bonding."),
                            new GuideReference("Emotional attachments in abusive relationships — Dutton e Painter", "https://pubmed.ncbi.nlm.nih.gov/8193053/", "Studio canadese su 75 donne consultato per le associazioni tra intermittenza, potere e attaccamento dopo la separazione; non prevede il singolo caso."),
                            new GuideReference("Risk factors for traumatic bonding — Shaughnessy e colleghi", "https://doi.org/10.1016/j.chiabu.2023.106390", "Studio statunitense su 354 persone in relazioni abusive consultato per le associazioni con attaccamento e sintomi post-traumatici; il modello non prova causalità."),
                            new GuideReference("Coercive control and mental health — Lohmann e colleghi", "https://doi.org/10.1177/15248380231162972", "Meta-analisi consultata per le associazioni tra controllo coercitivo e salute mentale; non studia direttamente il trauma bonding e non diagnostica individui."),
                            new GuideReference("Health care for women subjected to IPV — WHO", "https://www.who.int/publications/i/item/WHO-RHR-14.26", "Manuale clinico consultato per il principio di sostegno centrato sulla persona e sulla sicurezza; non prescrive decisioni individuali dalla guida."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Servizio pubblico italiano citato per l'orientamento in situazioni di violenza di genere o stalking; non sostituisce il 112 nelle emergenze."))
            ),
            new InformationGuide(
                    "rinforzo-intermittente-relazioni", "rinforzo-intermittente-relazioni",
                    "Rinforzo intermittente nelle relazioni",
                    "Rinforzo intermittente nelle relazioni: significato e limiti",
                    "Rinforzo intermittente nelle relazioni: significato e limiti | Spazio Test",
                    "Che cosa significa rinforzo intermittente, perché non spiega da solo una relazione e come distinguere incertezza e segnali di controllo.",
                    "Attenzioni e distanza possono alternarsi e lasciare incertezza. 'Rinforzo intermittente' è un termine della psicologia dell'apprendimento spesso usato per raccontare queste esperienze, ma non è una diagnosi né una prova del perché una persona resti coinvolta.",
                    List.of(
                            new GuideSection("In breve", "Dal laboratorio alle relazioni: un passaggio da non dare per scontato", List.of(
                                    "Negli esperimenti di apprendimento, un comportamento può ricevere una conseguenza favorevole solo alcune volte. In certe condizioni questa storia di rinforzo parziale rende la risposta più persistente, ma la ricerca descrive anche eccezioni.",
                                    "In una relazione non conosciamo un programma di ricompense definito dal ricercatore: persone, accordi e circostanze cambiano. Chiamare rinforzo intermittente un'alternanza di vicinanza e distanza può aiutare a formulare una domanda, non a dimostrare un meccanismo o un'intenzione."), List.of()),
                            new GuideSection("Evidenze", "Che cosa mostrano gli studi sulle coppie", List.of(
                                    "In un piccolo studio su coppie non sposate, la minore prevedibilità del partner non era associata a maggiore coesione come ipotizzato: il risultato semplice andava nella direzione opposta. Non basta dunque ripetere che l'imprevedibilità lega sempre di più.",
                                    "La ricerca su rotture e riconciliazioni documenta l'instabilità di alcune relazioni, ma non misura il rinforzo di un comportamento. Gli studi disponibili non permettono di spiegare dall'esterno perché una persona sia coinvolta in una specifica relazione."), List.of()),
                            new GuideSection("Distinzioni", "Incostanza, ambiguità e abuso non sono la stessa cosa", List.of(
                                    "Disponibilità variabile può dipendere da bisogni, eventi e aspettative differenti. Contatti che riprendono senza chiarire la direzione della frequentazione sono il tema della guida sul breadcrumbing; un ciclo di separazioni e riconciliazioni è ancora un fenomeno diverso.",
                                    "In relazioni abusive, un vecchio studio ha osservato associazioni tra maltrattamento intermittente, differenze di potere e attaccamento dopo la separazione. Non autorizza a chiamare abuso ogni oscillazione affettiva né a spiegare la permanenza di una persona con una sola causa: la guida sul trauma bonding riguarda quel contesto specifico."), List.of()),
                            new GuideSection("Osservare", "Partire dai fatti e dai propri bisogni", List.of(
                                    "Può essere utile distinguere ciò che è accaduto da ciò che si immagina: con quale frequenza cambiano i contatti, se gli accordi vengono rispettati, se i chiarimenti sono possibili e come ci si sente nel tempo. Nessuno di questi elementi, isolato, rivela uno scopo nascosto.",
                                    "Se la situazione è sicura, esprimere con chiarezza il proprio bisogno di continuità o di spazio può aiutare a verificare se le aspettative siano compatibili. Non è necessario attendere una spiegazione scientifica per prendere sul serio un disagio o chiedere sostegno."), List.of()),
                            new GuideSection("Sicurezza", "Quando l'attenzione deve spostarsi sulla protezione", List.of(
                                    "Controllo degli spostamenti o delle risorse, isolamento, minacce e paura non sono semplici varianti di disponibilità incostante. Le definizioni italiane di violenza psicologica considerano queste condotte, non la sola alternanza fra messaggi e silenzi.",
                                    "Se temi conseguenze per un confronto o per una scelta, cerca supporto con un mezzo e in un momento sicuri. In Italia il 1522 offre orientamento per violenza di genere e stalking; in un'emergenza chiama il 112. Una guida online non può valutare la sicurezza della tua situazione."), List.of()),
                            new GuideSection("Limiti", "Una lente possibile, non una legge delle relazioni", List.of(
                                    "La ricerca italiana ed europea esaminata non conferma un modello generale di 'rinforzo intermittente' applicabile alle coppie adulte. I risultati sperimentali, lo studio sulle coppie e quello sulle relazioni abusive riguardano situazioni e popolazioni diverse.",
                                    "Questa scheda non include un test o un punteggio, non attribuisce una dipendenza e non stabilisce se qualcuno stia manipolando l'altra persona. Il contesto, la libertà di scelta, il benessere e la sicurezza contano più dell'etichetta."), List.of())
                    ),
                    null,
                    "Questa guida separa il concetto sperimentale di rinforzo parziale dall'uso colloquiale nelle relazioni e mette in primo piano uno studio sulle coppie che non conferma la previsione più diffusa, evitando deduzioni causali o colpevolizzanti.",
                    List.of(
                            new GuideReference("The two paradigms of persistence — Pittenger", "https://pubmed.ncbi.nlm.nih.gov/12401034/", "Revisione consultata per l'effetto di rinforzo parziale e le sue eccezioni nei compiti di apprendimento; non studia direttamente le coppie."),
                            new GuideReference("Exchange, perceived alternatives, and reinforcement schedule — Alessio", "https://doi.org/10.1080/00223980.1984.9712598", "Studio su 60 coppie non sposate consultato per il risultato contrario all'ipotesi che la minore prevedibilità aumenti la coesione; è storico e correlazionale."),
                            new GuideReference("Relationship churning in emerging adulthood — Halpern-Meekin e colleghi", "https://doi.org/10.1177/0743558412464524", "Studio statunitense su giovani adulti consultato per distinguere rotture e riconciliazioni da un programma di rinforzo; non accerta motivi individuali."),
                            new GuideReference("Emotional attachments in abusive relationships — Dutton e Painter", "https://pubmed.ncbi.nlm.nih.gov/8193053/", "Studio canadese su 75 donne consultato per l'associazione tra intermittenza del maltrattamento, potere e attaccamento; non è trasferibile a ogni relazione incerta."),
                            new GuideReference("Violenza psicologica: definizioni e indicatori — ISTAT", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni italiane consultate per distinguere controllo, isolamento e intimidazione dalla sola discontinuità delle attenzioni; non classificano coppie individuali."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Servizio pubblico italiano citato per l'orientamento in situazioni di violenza di genere o stalking; non sostituisce il 112 nelle emergenze."))
            ),
            new InformationGuide(
                    "guilt-tripping", "guilt-tripping",
                    "Guilt-tripping nelle relazioni",
                    "Guilt-tripping: quando la colpa pesa sulle scelte",
                    "Guilt-tripping nelle relazioni: significato e limiti | Spazio Test",
                    "Che cosa si intende per guilt-tripping, come distinguere responsabilità e pressione e quando dare priorità alla sicurezza.",
                    "Sentirsi in colpa dopo una richiesta non significa necessariamente che qualcuno stia manipolando. Guilt-tripping è un'espressione colloquiale per descrivere scambi in cui la colpa viene usata come leva; contesto e possibilità di scelta contano più dell'etichetta.",
                    List.of(
                            new GuideSection("In breve", "Una pressione possibile, non una diagnosi", List.of(
                                    "Guilt-tripping indica l'uso di parole o gesti che richiamano la colpa per orientare la scelta di un'altra persona. Gli studi parlano di induzione di colpa e appelli alla colpa, ma non forniscono un criterio clinico per riconoscere il guilt-tripping in una relazione.",
                                    "Conta osservare che cosa viene chiesto, come viene presentata la responsabilità, se si può dissentire e se lo scambio si ripete. Una frase isolata non rivela un'intenzione nascosta."), List.of()),
                            new GuideSection("Distinzioni", "Responsabilità e riparazione non sono la stessa cosa della pressione", List.of(
                                    "Il senso di colpa può accompagnare il riconoscimento di un danno concreto e il desiderio di ripararlo. Chiedere scusa o parlare di un bisogno non equivale automaticamente a esercitare pressione.",
                                    "La situazione cambia quando ogni limite viene trattato come prova di scarso affetto o quando una richiesta lascia poco spazio a un rifiuto senza colpevolizzazione. Anche qui serve considerare i fatti e il contesto: non si può stabilire dall'esterno chi abbia ragione."), List.of()),
                            new GuideSection("Ricerca", "Gli effetti non sono uguali in tutte le coppie", List.of(
                                    "Studi sulle relazioni romantiche hanno esaminato l'induzione di colpa durante richieste di cambiamento e conflitti. Riportano esiti diversi secondo le persone e il contesto, e in alcuni casi costi per la soddisfazione del partner.",
                                    "Questi risultati riguardano gruppi e situazioni studiate, soprattutto fuori dall'Italia. Non dimostrano che una specifica frase sia stata detta per manipolare né predicono che cosa accadrà in una coppia."), List.of()),
                            new GuideSection("Osservare", "Domande utili senza etichettare una persona", List.of(
                                    "Può essere utile chiedersi se la richiesta riguarda una responsabilità concreta, se è possibile spiegare un limite, se il disaccordo viene ascoltato e se dopo il confronto rimane libertà di scelta. Notare frequenza e conseguenze aiuta a descrivere l'esperienza senza trasformarla in un verdetto.",
                                    "Se è sicuro farlo, si può distinguere il bisogno espresso dal modo in cui viene chiesto e dire quale forma di confronto è sostenibile. Cercare un parere fidato può aiutare quando colpa e responsabilità restano difficili da separare."), List.of()),
                            new GuideSection("Sicurezza", "Quando la questione è più ampia della colpa", List.of(
                                    "Minacce, controllo, isolamento, intimidazione o paura delle conseguenze del dissenso richiedono attenzione indipendentemente dall'etichetta guilt-tripping. Le definizioni ISTAT di violenza psicologica riguardano condotte e contesti più ampi, non il solo sentirsi in colpa.",
                                    "Non è necessario affrontare l'altra persona se questo potrebbe aumentare il pericolo. In Italia il 1522 offre orientamento per violenza di genere e stalking; se c'è un pericolo immediato chiama il 112. Per chiedere aiuto scegli, se possibile, un momento e un mezzo sicuri."), List.of()),
                            new GuideSection("Limiti", "Una guida non decide al posto tuo", List.of(
                                    "Non sono emerse evidenze italiane sufficienti per trattare il guilt-tripping come una categoria validata nelle relazioni adulte. Una revisione europea riguarda gli appelli alla colpa in contesti più ampi, mentre gli studi di coppia citati provengono soprattutto da altri Paesi.",
                                    "Questa scheda non contiene un test, domande o punteggi, non attribuisce intenzioni e non classifica una relazione. Se la pressione si ripete o pesa sul benessere, un confronto con una persona fidata o un professionista può tenere insieme vissuti, fatti e sicurezza."), List.of())
                    ),
                    null,
                    "Questa guida distingue la colpa legata a una responsabilità concreta dalla pressione ripetuta nelle richieste, senza dedurre intenzioni o confondere il fenomeno con il più ampio controllo coercitivo.",
                    List.of(
                            new GuideReference("Violenza psicologica: definizioni e indicatori — ISTAT", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni italiane consultate per distinguere controllo e intimidazione dalla sola esperienza della colpa; non classificano una relazione individuale."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Servizio pubblico italiano citato per l'orientamento in situazioni di violenza di genere o stalking; non sostituisce il 112 nelle emergenze."),
                            new GuideReference("A theory of guilt appeals — Graton e Mailliez", "https://doi.org/10.3390/bs9120117", "Revisione teorica europea sugli appelli alla colpa consultata per il ruolo del contesto e della responsabilità percepita; non studia direttamente le coppie italiane."),
                            new GuideReference("Attachment insecurity and inducing guilt — Jayamaha, Antonellis e Overall", "https://doi.org/10.1111/pere.12128", "Tre studi sulle relazioni romantiche consultati per l'eterogeneità delle risposte all'induzione di colpa; non permettono conclusioni sulla singola coppia."),
                            new GuideReference("Attachment anxiety and reactions to relationship threat — Overall e colleghi", "https://pubmed.ncbi.nlm.nih.gov/24079298/", "Studi di diario e osservazione del conflitto consultati per i possibili costi relazionali dell'induzione di colpa; non identificano motivazioni individuali."),
                            new GuideReference("Personal narratives about guilt — Baumeister, Stillwell e Heatherton", "https://doi.org/10.1080/01973533.1995.9646138", "Studi sulle narrazioni della colpa consultati per distinguere riparazione e influenza interpersonale; ricordi e autodescrizioni non sono criteri diagnostici."),
                            new GuideReference("Making people feel guilty in conversations — Vangelisti, Daly e Rudnick", "https://doi.org/10.1111/j.1468-2958.1991.tb00527.x", "Quattro studi sulle conversazioni consultati per la descrizione dell'induzione di colpa; sono storici e non stabiliscono intenzioni in scambi individuali."))
            ),
            new InformationGuide(
                    "ricatto-emotivo", "ricatto-emotivo",
                    "Ricatto emotivo nelle relazioni",
                    "Ricatto emotivo nelle relazioni: pressioni, minacce e confini",
                    "Ricatto emotivo nelle relazioni: significato e limiti | Spazio Test",
                    "Come riconoscere richieste condizionali e minacce senza confonderle con ogni conflitto; contesto, autonomia e sicurezza.",
                    "Una richiesta può lasciare spazio a una scelta oppure legare il rifiuto a una conseguenza temuta. 'Ricatto emotivo' è un'espressione comune per parlare di questa pressione, non una diagnosi o una prova delle intenzioni di qualcuno.",
                    List.of(
                            new GuideSection("In breve", "Che cosa descrive l'espressione", List.of(
                                    "Si usa ricatto emotivo per descrivere una pressione in cui una persona presenta una scelta come condizione per evitare una perdita, una punizione o una colpa. La ricerca specifica sulle coppie ha studiato paura e obbligo/colpa in un piccolo campione, ma non offre criteri universali per classificare uno scambio.",
                                    "È utile partire da ciò che viene detto e fatto: quale scelta viene richiesta, che cosa accadrebbe secondo l'altra persona, se il rifiuto è possibile e se le conseguenze sono concrete. Non è necessario stabilire uno scopo nascosto per prendere sul serio l'effetto di una minaccia."), List.of()),
                            new GuideSection("Distinzioni", "Richieste, confini e pressioni non sono equivalenti", List.of(
                                    "Dire che cosa si desidera, spiegare un limite personale o comunicare una conseguenza reale non costituisce automaticamente un ricatto. Un disaccordo può essere doloroso per entrambe le persone senza che una stia costringendo l'altra.",
                                    "La pressione diventa una questione diversa quando il dissenso è associato a minacce, perdita di libertà o punizioni usate per ottenere conformità. Conta il contesto di potere e quanto spazio resta per scegliere; il solo sentirsi in colpa non dimostra un ricatto. La guida sul guilt-tripping approfondisce specificamente la leva della colpa."), List.of()),
                            new GuideSection("Contesto", "Quando l'intimidazione entra nella relazione", List.of(
                                    "Nelle definizioni ISTAT di violenza psicologica, le intimidazioni includono ricatti come minacciare di portare via i figli, fare del male a persone care o animali, danneggiare oggetti o suicidarsi. Sono esempi di situazioni serie, non un elenco da usare per diagnosticare una relazione online.",
                                    "Una ricerca su donne che avevano richiesto ordini di protezione ha trovato forme diverse di minacce e paura nel contesto di relazioni abusive. Quel campione non rappresenta tutte le coppie: una guida non può stimare quanto sia probabile una conseguenza in un caso personale."), List.of()),
                            new GuideSection("Osservare", "Descrivere i fatti senza cercare un verdetto immediato", List.of(
                                    "Può aiutare distinguere la richiesta dalla conseguenza prospettata, notare se lo scambio si ripete, se gli accordi possono essere discussi e se la propria autonomia si restringe. Anche una minaccia grave isolata merita attenzione: non serve aspettare che diventi un'abitudine per cercare sostegno.",
                                    "Se la situazione è sicura, parlare con una persona fidata o un professionista può aiutare a considerare bisogni, alternative e confini. Non è necessario confrontare direttamente chi ha fatto una minaccia se questo potrebbe aumentare il pericolo."), List.of()),
                            new GuideSection("Sicurezza", "Le minacce richiedono una risposta proporzionata", List.of(
                                    "Minacce di fare del male a te, ad altre persone o a sé stessi vanno prese sul serio. Chi le riceve non è responsabile di gestirle da solo né di accettare una richiesta per impedirle. Se c'è un pericolo immediato, chiama il 112.",
                                    "In Italia il 1522 offre orientamento per violenza di genere e stalking. Se temi che comunicazioni o spostamenti siano controllati, scegli un momento e un mezzo sicuri per chiedere aiuto. Il supporto deve rispettare le decisioni della persona e considerare i bisogni pratici e la sicurezza."), List.of()),
                            new GuideSection("Limiti", "L'etichetta non sostituisce il contesto", List.of(
                                    "Le fonti italiane ed europee sostengono la descrizione di minacce, coercizione e violenza psicologica, ma non validano il ricatto emotivo come categoria autonoma per adulti italiani. Lo studio specifico sulle coppie è esplorativo e svolto a Hong Kong; lo strumento italiano EAPA-P studia un fenomeno più ampio.",
                                    "Questa guida non include un test, domande o punteggi e non accerta abuso, intenzioni o responsabilità giuridiche. Una ricerca sul controllo coercitivo riferisce associazioni con sofferenza mentale a livello di gruppo, non spiega il singolo caso. Il disagio e il bisogno di sostegno restano importanti anche senza un'etichetta."), List.of())
                    ),
                    null,
                    "Questa guida delimita il ricatto emotivo come pressione condizionale, lo distingue dal solo senso di colpa e da un normale conflitto e mette in primo piano le minacce concrete e la sicurezza senza attribuire intenzioni o diagnosticare una relazione.",
                    List.of(
                            new GuideReference("Violenza psicologica: definizioni e indicatori — ISTAT", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni italiane consultate per gli esempi di intimidazione e ricatto e per distinguerli da un disaccordo; riguardano la violenza contro le donne, non classificano ogni coppia."),
                            new GuideReference("Italian validation of EAPA-P — Lausi e colleghi", "https://pubmed.ncbi.nlm.nih.gov/34886443/", "Validazione italiana su 343 donne italofone consultata per il perimetro più ampio della violenza psicologica; non convalida il ricatto emotivo come categoria autonoma."),
                            new GuideReference("Psychological violence — EIGE", "https://eige.europa.eu/publications-resources/thesaurus/terms/1241", "Definizione istituzionale europea consultata per coercizione, minacce e pattern nel tempo; non permette di qualificare un episodio individuale."),
                            new GuideReference("Measurement of emotional blackmail in couple relationships in Hong Kong — Karnani e Zelman", "https://doi.org/10.1037/cfp0000126", "Studio esplorativo su 199 adulti in coppia consultato per paura e obbligo/colpa; campione, fattori e scala non sono trasferibili agli adulti italiani."),
                            new GuideReference("Explicit threats in the context of coercive control — Logan", "https://pubmed.ncbi.nlm.nih.gov/28234202/", "Studio su 210 donne statunitensi con ordini di protezione consultato per le forme delle minacce; il campione selezionato non predice esiti individuali."),
                            new GuideReference("Coercive control and mental health — Lohmann e colleghi", "https://doi.org/10.1177/15248380231162972", "Meta-analisi di studi osservazionali consultata per le associazioni tra controllo coercitivo e salute mentale; non dimostra causalità né misura il ricatto emotivo isolato."),
                            new GuideReference("Health care for women subjected to IPV — WHO", "https://www.who.int/publications/i/item/WHO-RHR-14.26", "Manuale clinico consultato per ascolto, autonomia e sicurezza nel sostegno; è rivolto ai professionisti e non offre un algoritmo per una pagina online."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Servizio pubblico italiano citato per l'orientamento in situazioni di violenza di genere o stalking; non sostituisce il 112 nelle emergenze."))
            ),
            new InformationGuide(
                    "proiezione-psicologica", "proiezione-psicologica",
                    "Proiezione psicologica",
                    "Proiezione psicologica: che cos'è e cosa non possiamo dedurre",
                    "Proiezione psicologica: significato e limiti | Spazio Test",
                    "Significato della proiezione psicologica, differenza dalla proiezione sociale e limiti nell'interpretare gli altri.",
                    "La proiezione psicologica indica, in una tradizione teorica, l'attribuzione ad altri di vissuti propri difficili da riconoscere. La ricerca usa anche 'proiezione sociale' per un fenomeno diverso: partire da sé per prevedere gli altri. Nessuno dei due concetti permette di leggere la mente di una persona da una frase.",
                    List.of(
                            new GuideSection("In breve", "Due usi diversi della parola proiezione", List.of(
                                    "Nel modello psicodinamico delle difese, la proiezione descrive l'attribuzione ad altri di sentimenti o caratteristiche proprie che possono essere difficili da riconoscere. È un'ipotesi sul funzionamento psicologico, non un'etichetta da applicare dopo un disaccordo.",
                                    "Nella psicologia sociale, proiezione può indicare l'uso della propria esperienza per stimare ciò che pensano o farebbero altre persone. Questo non implica necessariamente una difesa, un'emozione negata o un intento di ingannare."), List.of()),
                            new GuideSection("Ricerca", "Che cosa mostrano gli studi", List.of(
                                    "La proiezione come difesa compare in strumenti di ricerca sui meccanismi difensivi studiati anche in Italia. La validazione preliminare italiana della DMRS-SR-30 riguarda soprattutto il funzionamento difensivo generale: non autorizza a identificare una difesa specifica da una frase o da un singolo comportamento.",
                                    "Studi sperimentali hanno osservato effetti compatibili con una funzione difensiva in condizioni controllate, mentre una revisione critica ha rilevato che il ruolo difensivo classico non è dimostrato in modo uniforme. Risultati medi di laboratorio e valutazioni cliniche strutturate non sono prove sulla motivazione di una persona concreta."), List.of()),
                            new GuideSection("Distinzioni", "Somiglianza presunta non significa difesa inconscia", List.of(
                                    "Quando immaginiamo come reagirebbe qualcun altro, usare noi stessi come punto di partenza può essere una scorciatoia utile, ma può anche portarci a trascurare differenze importanti. La ricerca sulla proiezione sociale studia questi giudizi, non diagnostica un meccanismo di difesa.",
                                    "Una somiglianza tra ciò che una persona pensa e ciò che attribuisce agli altri non basta neppure a dimostrare che abbia usato sé stessa come modello: potrebbe basarsi su informazioni reali sull'altra persona o su conoscenze generali. Questo limite metodologico rende ancora meno giustificato dedurre motivazioni nascoste da uno scambio quotidiano."), List.of()),
                            new GuideSection("Nelle relazioni", "Partire dai fatti prima delle spiegazioni", List.of(
                                    "Se qualcuno ti attribuisce un'emozione o un'intenzione che non riconosci, puoi distinguere le parole pronunciate, il comportamento osservato e l'interpretazione proposta. Chiedere su quali elementi si basi un'affermazione può chiarire il confronto quando è sicuro farlo.",
                                    "Dire 'stai proiettando' non confuta una critica e non sostituisce l'ascolto dei fatti. Viceversa, ricevere un'accusa di proiezione non significa che la tua preoccupazione sia falsa. Quando ci sono intimidazioni o paura, la sicurezza e il sostegno contano più della ricerca di un'etichetta psicologica."), List.of()),
                            new GuideSection("Riflessione", "Tenere aperte più ipotesi", List.of(
                                    "Può essere utile chiedersi che cosa si è osservato direttamente, che cosa è stato inferito e quali altre spiegazioni sono plausibili. L'altra persona potrebbe aver colto qualcosa di reale, essersi sbagliata o usare informazioni incomplete; una guida non può scegliere fra queste ipotesi.",
                                    "Se le attribuzioni reciproche diventano ripetitive o dolorose, un confronto con una persona fidata o un professionista può aiutare a distinguere esperienze, comunicazione e confini. Non serve attribuire una difesa inconscia a qualcuno per riconoscere il proprio disagio."), List.of()),
                            new GuideSection("Limiti", "Una spiegazione non è una prova", List.of(
                                    "Le evidenze italiane citate riguardano strumenti e contesti di ricerca specifici; non esiste qui una regola validata per riconoscere la proiezione nelle conversazioni quotidiane. Gli studi europei sulla proiezione sociale esaminano un uso diverso della parola.",
                                    "Questa pagina non comprende un test, domande o punteggi, non identifica diagnosi né stabilisce chi abbia ragione in una relazione. Il concetto può aiutare a formulare domande, non a squalificare l'esperienza altrui o a spiegare con certezza il comportamento di un individuo."), List.of())
                    ),
                    null,
                    "Questa guida separa la proiezione come ipotesi psicodinamica dalla proiezione sociale studiata sperimentalmente e mostra perché nessuna delle due permette di attribuire con certezza motivi inconsci in un conflitto.",
                    List.of(
                            new GuideReference("Italian DMRS-SR-30 preliminary validation — Di Giuseppe e colleghi", "https://doi.org/10.3389/fpsyt.2020.00870", "Studio italiano consultato per la collocazione della proiezione fra le difese e per i limiti delle sottoscale; non valida valutazioni informali della singola persona."),
                            new GuideReference("DMRS-Q defense mechanisms hierarchy — Di Giuseppe e Perry", "https://doi.org/10.3389/fpsyg.2021.718440", "Lavoro italiano consultato per il metodo osservativo delle difese; la valutazione strutturata non è equivalente all'interpretazione di una frase isolata."),
                            new GuideReference("Social projection: simulation or theory? — Bazinger e Kühberger", "https://doi.org/10.1016/j.newideapsych.2012.01.002", "Analisi metodologica europea consultata per distinguere l'uso di sé come modello dalla semplice correlazione tra giudizi; non studia difese cliniche."),
                            new GuideReference("From social projection to social behaviour — Krueger", "https://doi.org/10.1080/10463280701284645", "Revisione consultata per utilità e limiti delle inferenze basate su sé; riguarda la cognizione sociale e non una diagnosi individuale."),
                            new GuideReference("Freudian defense mechanisms and empirical findings — Baumeister, Dale e Sommer", "https://doi.org/10.1111/1467-6494.00043", "Revisione critica consultata per la cautela sulla funzione difensiva classica; è storica e non risolve ogni interpretazione della proiezione."),
                            new GuideReference("Projection of a feared trait — Schimel, Greenberg e Martens", "https://pubmed.ncbi.nlm.nih.gov/15189616/", "Due esperimenti consultati come evidenza circoscritta della funzione difensiva sotto manipolazione; gli effetti di gruppo non identificano motivi individuali."))
            ),
            new InformationGuide(
                    "blame-shifting", "blame-shifting",
                    "Blame shifting nelle relazioni",
                    "Blame shifting: quando la responsabilità viene spostata sull'altro",
                    "Blame shifting: significato e limiti | Spazio Test",
                    "Che cosa significa spostare la colpa in una discussione, come distinguere fatti e responsabilità e quando cercare sostegno.",
                    "Si parla di blame shifting quando una discussione su un comportamento si sposta sulla presunta colpa dell'altra persona, senza chiarire la responsabilità del comportamento iniziale. È una descrizione dello scambio, non una diagnosi né una prova delle intenzioni di qualcuno.",
                    List.of(
                            new GuideSection("In breve", "Che cosa descrive il termine", List.of(
                                    "Blame shifting significa letteralmente spostamento della colpa. Può descrivere uno scambio in cui, dopo una richiesta di chiarimento su un'azione, la risposta concentra l'attenzione su quello che l'altra persona avrebbe detto o fatto, lasciando in sospeso la domanda iniziale.",
                                    "Le persone possono ricordare e interpretare diversamente un evento. Per questo un singolo disaccordo non dimostra uno schema, un intento manipolativo o una responsabilità già accertata."), List.of()),
                            new GuideSection("Responsabilità", "Spiegare un comportamento non equivale a scaricarne la responsabilità", List.of(
                                    "Contesto, emozioni e contributi reciproci possono essere rilevanti per capire un conflitto. Una spiegazione consente di discutere ciò che è successo; non cancella automaticamente la possibilità di riconoscere la propria azione e il suo effetto.",
                                    "La differenza può emergere da ciò che accade dopo: si torna al comportamento contestato, si ascolta l'effetto riferito e si considerano eventuali riparazioni, oppure la conversazione si chiude ogni volta con la colpa attribuita soltanto a chi ha sollevato il problema? Queste sono domande di osservazione, non criteri per classificare una persona."), List.of()),
                            new GuideSection("Ricerca", "Che cosa sappiamo e a chi si riferiscono gli studi", List.of(
                                    "Una revisione sistematica britannica ha esaminato negazione, minimizzazione, giustificazione e colpevolizzazione in uomini che avevano commesso violenza su partner donne. Le funzioni proposte erano diverse e intrecciate: non è possibile dedurre da una frase se qualcuno stia proteggendo la propria immagine o perseguendo uno scopo preciso.",
                                    "Gli studi sulle attribuzioni durante i conflitti di coppia mostrano che il giudizio di responsabilità può essere legato al singolo episodio. Una meta-analisi più ampia non sostiene l'idea semplice che le persone, in ogni situazione, scusino sé stesse e incolpino gli altri. Questi risultati non stabiliscono chi abbia ragione in un conflitto concreto."), List.of()),
                            new GuideSection("Distinzioni", "Colpa, pressione e sicurezza non sono la stessa cosa", List.of(
                                    "Il guilt-tripping riguarda la colpa richiamata per orientare una scelta; il ricatto emotivo aggiunge una pressione condizionale o una conseguenza temuta. Nel blame shifting il punto centrale è dove finisce la responsabilità di un comportamento discusso. I fenomeni possono sovrapporsi, ma nessuna di queste etichette basta da sola a descrivere una relazione.",
                                    "Quando si parla di minacce, controllo, isolamento o intimidazione, la sicurezza merita attenzione indipendentemente da come viene distribuita la colpa nella conversazione. Responsabilità condivise per un litigio non significano responsabilità condivisa per una minaccia o una violenza: di quella risponde chi la compie."), List.of()),
                            new GuideSection("Osservare", "Tornare a fatti, effetti e possibilità di confronto", List.of(
                                    "Se è sicuro farlo, può aiutare formulare in modo concreto quale azione si sta discutendo, che cosa si è osservato e quale effetto ha avuto. Si può anche notare se la risposta chiarisce quell'azione oppure cambia ripetutamente argomento verso una colpa attribuita all'altro.",
                                    "Non serve vincere una discussione per riconoscere un disagio. Se il confronto è bloccato o ti senti sotto pressione, una persona fidata o un professionista può aiutare a valutare contesto, confini e alternative senza imporre un verdetto immediato."), List.of()),
                            new GuideSection("Limiti e supporto", "L'etichetta non decide il caso", List.of(
                                    "La letteratura italiana individuata riguarda soprattutto la colpevolizzazione delle vittime di violenza da parte di osservatori, non una misura del blame shifting nelle coppie italiane. La revisione sulle persone che hanno commesso violenza non si trasferisce ai conflitti ordinari. Questa guida non contiene un test, domande o punteggi e non attribuisce intenzioni né stabilisce chi abbia ragione.",
                                    "Se temi conseguenze per la tua sicurezza, non devi affrontare direttamente l'altra persona. In Italia il 1522 offre orientamento per violenza di genere e stalking; se c'è un pericolo immediato chiama il 112. Le tue esperienze meritano ascolto anche senza una definizione definitiva della dinamica."), List.of())
                    ),
                    null,
                    "Questa guida distingue lo spostamento della responsabilità da una spiegazione o da un disaccordo, collega le attribuzioni al contesto e chiarisce perché gli studi sulla violenza non permettono di etichettare ogni conflitto.",
                    List.of(
                            new GuideReference("Attribution of blame to gender violence victims — Penone e Spaccatini", "https://doi.org/10.1482/94264", "Revisione italiana consultata per antecedenti e conseguenze del victim blaming; riguarda soprattutto osservatori e violenza di genere, non una misura di blame shifting di coppia."),
                            new GuideReference("Violenza psicologica: definizioni e indicatori — ISTAT", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni italiane consultate per distinguere controllo e intimidazione da un normale disaccordo; non classificano una relazione individuale."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Servizio pubblico italiano citato per orientamento su violenza di genere e stalking; il numero di emergenza per un pericolo immediato resta il 112."),
                            new GuideReference("Denial, minimization, justifying and blaming in intimate partner abuse — Smyth, Teicher e Wilde", "https://pubmed.ncbi.nlm.nih.gov/37702188/", "Revisione sistematica di 31 studi consultata per la complessità di queste attribuzioni in uomini autori di violenza; il campione non rappresenta ogni relazione."),
                            new GuideReference("Context-specific attributions in couples' conflict — Backer-Fulghum, Anders e Sanford", "https://pubmed.ncbi.nlm.nih.gov/27507789/", "Due studi sulle attribuzioni durante conflitti di coppia consultati per il carattere situato del giudizio; non accertano intenzioni o responsabilità reali."),
                            new GuideReference("Actor-observer asymmetry in attribution — Malle", "https://pubmed.ncbi.nlm.nih.gov/17073526/", "Meta-analisi consultata per evitare la generalizzazione che ogni conflitto segua lo stesso schema attributivo; non studia specificamente il blame shifting."))
            ),
            new InformationGuide(
                    "darvo", "darvo",
                    "DARVO nelle relazioni",
                    "DARVO: negare, attaccare e ribaltare vittima e responsabile",
                    "DARVO: significato, ricerca e limiti | Spazio Test",
                    "Che cosa descrive DARVO, che cosa mostrano gli studi e perché non basta un'etichetta per giudicare una relazione.",
                    "DARVO è l'acronimo di Deny, Attack, Reverse Victim and Offender: negare un comportamento contestato, attaccare la credibilità di chi lo segnala e presentarsi come parte lesa. È un modello descrittivo di una possibile risposta alla contestazione, non una prova automatica di colpa o intenzione.",
                    List.of(
                            new GuideSection("In breve", "Le tre componenti dell'acronimo", List.of(
                                    "Deny indica la negazione o minimizzazione del comportamento contestato; Attack è un attacco alla credibilità di chi ne parla; Reverse Victim and Offender è il ribaltamento dei ruoli, in cui chi è chiamato a rispondere si presenta come vittima e descrive l'altra persona come responsabile del torto.",
                                    "Il modello riguarda la risposta a una contestazione, non un tratto di personalità. L'ordine delle parole aiuta a riconoscere le componenti, ma non è un elenco di criteri con cui accertare che cosa sia successo in un caso concreto."), List.of()),
                            new GuideSection("Distinzioni", "Una negazione non basta a stabilire DARVO", List.of(
                                    "Una persona può negare un'accusa perché la ritiene falsa, correggere un ricordo o descrivere un proprio danno reale. Anche due persone coinvolte in un conflitto possono vivere aspetti diversi dello stesso episodio. Il solo disaccordo non dimostra un ribaltamento deliberato dei ruoli.",
                                    "La guida sul blame shifting riguarda più in generale lo spostamento della responsabilità. DARVO descrive una combinazione più specifica: negazione, attacco alla credibilità e inversione di vittima e responsabile. Nessuna delle due etichette sostituisce l'esame dei fatti o la valutazione della sicurezza."), List.of()),
                            new GuideSection("Ricerca", "Che cosa mostrano gli studi e dove si fermano", List.of(
                                    "In uno studio statunitense, studenti che ricordavano una contestazione hanno riferito componenti di DARVO associate a maggiore auto-colpevolizzazione. Il disegno retrospettivo non permette di dire che DARVO abbia causato quell'esperienza né quanto sia comune nella popolazione italiana.",
                                    "In esperimenti con vignette di violenza, studenti esposti a risposte DARVO hanno valutato in modo diverso credibilità e responsabilità delle persone descritte rispetto ad altri studenti. Sono effetti su giudizi di osservatori in scenari fittizi, non prove che una frase reale produca lo stesso esito o riveli le intenzioni di chi la pronuncia."), List.of()),
                            new GuideSection("Osservare", "Separare la contestazione dalla risposta", List.of(
                                    "Per orientarti può aiutare distinguere: quale comportamento è stato segnalato, che cosa viene negato, se la risposta porta elementi verificabili, se compare un attacco alla credibilità e se la conversazione si sposta su chi sarebbe la vera parte lesa. Queste domande aiutano a descrivere lo scambio, non a formulare un verdetto.",
                                    "Se il confronto è sicuro, una persona fidata o un professionista può aiutare a ricostruire il contesto e considerare più spiegazioni. Non serve convincere l'altra persona dell'etichetta DARVO per prendere sul serio il proprio disagio o chiedere sostegno."), List.of()),
                            new GuideSection("Sicurezza", "La protezione non dipende dall'acronimo", List.of(
                                    "Minacce, isolamento, controllo e intimidazione meritano attenzione anche quando non compaiono tutte e tre le componenti di DARVO. Le definizioni ISTAT ed EIGE riguardano forme più ampie di violenza psicologica e non autorizzano a classificare una relazione da questa pagina.",
                                    "Se temi una reazione pericolosa, non è necessario affrontare direttamente l'altra persona o conservare prove in modi che ti espongano. In Italia il 1522 offre orientamento per violenza di genere e stalking; per un pericolo immediato chiama il 112. Puoi scegliere un momento e un mezzo sicuri per chiedere aiuto."), List.of()),
                            new GuideSection("Limiti", "Una guida non determina ruoli o intenzioni", List.of(
                                    "Non sono state individuate evidenze italiane sufficienti che validino DARVO come strumento per valutare scambi nelle relazioni italiane. Gli studi specifici citati coinvolgono soprattutto studenti statunitensi, ricordi di contestazioni o vignette di violenza; le fonti istituzionali italiane ed europee forniscono il contesto di sicurezza, non una conferma del modello in ogni situazione.",
                                    "Questa guida non contiene un test, domande o punteggi, non diagnostica una persona e non stabilisce chi sia vittima o responsabile. Anche quando un episodio non corrisponde al modello, il disagio, i confini e la necessità di supporto restano importanti."), List.of())
                    ),
                    null,
                    "Questa guida spiega le tre componenti di DARVO e le distingue da una negazione o da un conflitto ordinario, senza usare un'etichetta per decidere i fatti o attribuire intenzioni.",
                    List.of(
                            new GuideReference("Violenza psicologica: definizioni e indicatori — ISTAT", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni italiane consultate per separare denigrazione, controllo e intimidazione da una semplice etichetta relazionale; non misurano DARVO."),
                            new GuideReference("Psychological violence — EIGE", "https://eige.europa.eu/publications-resources/thesaurus/terms/1241", "Glossario istituzionale europeo consultato per il contesto della violenza psicologica e dei pattern; non valida DARVO e alcune definizioni potrebbero essere datate."),
                            new GuideReference("Perpetrator responses to victim confrontation — Harsey, Zurbriggen e Freyd", "https://doi.org/10.1080/10926771.2017.1320777", "Studio retrospettivo su 138 studenti consultato per componenti di DARVO e associazione con auto-colpevolizzazione; non prova causalità né trasferibilità all'Italia."),
                            new GuideReference("DARVO and perceived perpetrator and victim credibility — Harsey e Freyd", "https://doi.org/10.1080/10926771.2020.1774695", "Esperimento su vignette di violenza con 316 studenti consultato per i giudizi degli osservatori; non osserva interazioni reali o intenzioni individuali."),
                            new GuideReference("DARVO and insincere apologies in sexual assault perceptions — Harsey e Freyd", "https://doi.org/10.1177/08862605231169751", "Esperimento con vignette e 230 studenti consultato per i giudizi su credibilità e responsabilità; lo scenario di violenza sessuale non rappresenta ogni conflitto."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Servizio pubblico italiano citato per l'orientamento su violenza di genere e stalking; non sostituisce il 112 nelle emergenze."))
            ),
            new InformationGuide(
                    "mirroring-relazioni", "mirroring-relazioni",
                    "Mirroring nelle relazioni",
                    "Mirroring nelle relazioni: imitazione, sintonia e limiti",
                    "Mirroring nelle relazioni: significato e ricerca | Spazio Test",
                    "Che cos'è il mirroring nelle relazioni, cosa sappiamo sull'imitazione spontanea e perché la somiglianza non prova una strategia nascosta.",
                    "Mirroring è un termine usato per l'imitazione di gesti e comportamenti, ma talvolta anche per la somiglianza dichiarata di gusti e valori. Le ricerche qui citate studiano soprattutto l'imitazione motoria, spesso spontanea: non permettono di dedurre che una persona stia creando intenzionalmente un'affinità.",
                    List.of(
                            new GuideSection("In breve", "Che cosa può voler dire mirroring", List.of(
                                    "Nella ricerca sulla mimica comportamentale, mirroring può indicare il riprendere gesti, posture o azioni dell'altra persona durante un'interazione. Questo può avvenire senza un piano consapevole e non è, di per sé, un segno di manipolazione.",
                                    "Nel linguaggio comune si usa la parola anche quando qualcuno dichiara gusti, interessi o valori simili ai nostri. Condividere un interesse, adattare il proprio modo di parlare o imitare un movimento sono fenomeni diversi: non vanno trattati come un unico indicatore."), List.of()),
                            new GuideSection("Ricerca", "Che cosa mostrano gli studi", List.of(
                                    "Uno studio italiano ha osservato l'imitazione nell'uso dello smartphone in contesti naturali: era più frequente fra persone familiari che fra estranei. Riguardava un comportamento specifico e un periodo successivo al lockdown, non la formazione di coppie o la sincerità dei valori condivisi.",
                                    "In uno studio britannico di laboratorio, l'imitazione motoria automatica era maggiore verso il partner romantico che verso una persona vicina non partner. Una meta-analisi europea di esperimenti ha trovato un'associazione media fra essere imitati e apprezzare l'interlocutore, ma con ampia variabilità legata anche al modo in cui era costruito il confronto. Nessuno di questi risultati identifica un intento nascosto nel singolo incontro."), List.of()),
                            new GuideSection("Distinzioni", "Somiglianza, sintonia e strategia non coincidono", List.of(
                                    "Due persone possono avere davvero preferenze simili, scoprire interessi comuni nel tempo o influenzarsi reciprocamente. Possono anche presentarsi in modo da piacere all'altro. Una somiglianza iniziale, da sola, non distingue fra queste possibilità e non misura la compatibilità di lungo periodo.",
                                    "Se alcune affermazioni cambiano, può essere utile descrivere quali, quando e in quale contesto, senza concludere automaticamente che la somiglianza precedente fosse falsa. A differenza del love bombing, il mirroring riguarda l'imitazione o la somiglianza percepita, non il ritmo e l'intensità dell'attenzione."), List.of()),
                            new GuideSection("Osservare", "Guardare la relazione nel suo insieme", List.of(
                                    "Se ti chiedi quanto sia autentica un'affinità, puoi notare se rimane spazio per differenze, dissenso e scelte autonome, e se le dichiarazioni si accordano con i comportamenti nel tempo. Sono spunti di riflessione, non una lista di segnali che permetta di classificare qualcuno.",
                                    "Se è sicuro, una conversazione concreta su aspettative e differenze può essere più utile che cercare di attribuire una tecnica all'altra persona. Se ti senti confuso o sotto pressione, confrontarti con una persona fidata o un professionista può aiutarti a valutare i fatti e i tuoi confini."), List.of()),
                            new GuideSection("Sicurezza", "Il controllo conta più dell'etichetta", List.of(
                                    "Minacce, intimidazione, isolamento o controllo del comportamento meritano attenzione indipendentemente dalla presenza di somiglianze o imitazioni. Le definizioni ISTAT riguardano queste forme di violenza psicologica; non trasformano il mirroring in una prova di abuso.",
                                    "Se temi una reazione pericolosa, non devi affrontare direttamente l'altra persona. In Italia il 1522 offre orientamento per violenza di genere e stalking; in caso di pericolo immediato chiama il 112. Scegli un momento e un mezzo sicuri per chiedere aiuto se temi che le comunicazioni siano controllate."), List.of()),
                            new GuideSection("Limiti", "Nessuna scorciatoia per leggere le intenzioni", List.of(
                                    "Le evidenze italiane ed europee qui citate riguardano comportamenti osservati o compiti sperimentali. Non è stata individuata una prova che consenta di interpretare l'imitazione di gusti e valori come una strategia deliberata per creare rapidamente affinità nelle relazioni italiane.",
                                    "Questa guida non contiene un test, domande o punteggi, non diagnostica persone e non stabilisce la sincerità o le intenzioni di qualcuno. Può aiutare a distinguere ciò che hai osservato dalle ipotesi: il tuo disagio resta importante anche se non è possibile dare un nome certo alla dinamica."), List.of())
                    ),
                    null,
                    "Questa guida distingue l'imitazione motoria studiata dalla ricerca dalla somiglianza di gusti e valori nel linguaggio comune, evitando di attribuire intenzioni nascoste da una semplice affinità.",
                    List.of(
                            new GuideReference("Social Isolation Affects the Mimicry Response in the Use of Smartphones — Maglieri e colleghi", "https://iris.unito.it/handle/2318/2053390", "Studio italiano naturalistico su 248 persone consultato per il rapporto fra familiarità e imitazione di un'azione; non studia valori, coppie o intenzioni."),
                            new GuideReference("Intimate imitation — Maister e Tsakiris", "https://pubmed.ncbi.nlm.nih.gov/27045464/", "Studio britannico sull'imitazione motoria automatica in partner romantici consultato per la distinzione fra sintonia motoria e imitazione strategica di gusti."),
                            new GuideReference("Confederate Motor Behavior and Liking — Trzmielewska e Rak", "https://link.springer.com/article/10.1007/s10919-026-00528-0", "Meta-analisi europea di esperimenti consultata per l'associazione media e l'eterogeneità dell'effetto sul gradimento; non descrive incontri romantici reali."),
                            new GuideReference("The antecedents and consequences of human behavioral mimicry — Chartrand e Lakin", "https://pubmed.ncbi.nlm.nih.gov/23020640/", "Revisione consultata per la definizione di mimica comportamentale e la sua componente spontanea; non fornisce criteri individuali di manipolazione."),
                            new GuideReference("Violenza psicologica: definizioni e indicatori — ISTAT", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni italiane consultate per distinguere controllo e intimidazione dalla semplice somiglianza; non misurano il mirroring."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Servizio pubblico italiano citato per l'orientamento su violenza di genere e stalking; non sostituisce il 112 nelle emergenze."))
            ),
            new InformationGuide(
                    "fawning-risposta-stress", "fawning-risposta-stress",
                    "Fawning e risposta allo stress",
                    "Fawning: compiacere in situazioni di pressione o minaccia",
                    "Fawning: significato, ricerca e limiti | Spazio Test",
                    "Che cosa si intende per fawning, come distinguerlo dal people pleasing e perché un comportamento accomodante non prova un trauma.",
                    "Fawning è un termine usato per descrivere l'accomodarsi ai desideri altrui quando si percepiscono conflitto o minaccia. È una possibile lettura del comportamento, non una diagnosi o una risposta universale al trauma: per capire un episodio contano potere, alternative disponibili e sicurezza.",
                    List.of(
                            new GuideSection("In breve", "Una parola per una possibile funzione, non per una persona", List.of(
                                    "Il termine fawning viene usato quando un sì, una scusa, un gesto di disponibilità o il tacere un bisogno sembrano servire a ridurre tensione o pericolo. Descrivere ciò che è accaduto è più solido che concludere perché la persona lo abbia fatto: lo stesso gesto può avere motivazioni e significati diversi.",
                                    "Non esiste qui un elenco di segnali che identifichi una risposta fawn. Compiacere qualcuno non dimostra un trauma passato, un tratto fisso, consenso libero o una specifica reazione del sistema nervoso."), List.of()),
                            new GuideSection("Contesto", "La possibilità di scegliere cambia il significato del gesto", List.of(
                                    "Un adattamento può essere una scelta affettuosa o pratica. Può anche avvenire mentre una persona teme rabbia, ritorsioni, perdita di risorse o altre conseguenze. Dipendenza economica, gerarchie, isolamento e sostegno disponibile modificano le alternative reali: non sono dettagli da ignorare per giudicare la risposta individuale.",
                                    "In una situazione di violenza o intimidazione, assecondare una richiesta può essere un tentativo di attraversare quel momento con meno danni. Non va scambiato per approvazione della violenza né trattato come una colpa della persona che cerca di proteggersi."), List.of()),
                            new GuideSection("Ricerca", "Una cornice discussa, con evidenze ancora limitate", List.of(
                                    "Un articolo teorico propone il termine appeasement per le condotte di pacificazione in forti asimmetrie di potere e lo distingue da fawning. Una risposta pubblicata nella stessa rivista contesta che i due concetti siano così separati. Questa discussione non costituisce una misura validata né prova che un comportamento osservato riveli un preciso meccanismo biologico.",
                                    "Una revisione del 2026 include fawn fra le risposte possibili all'avversità, ma sottolinea la necessità di teorie e misure migliori; riguarda soprattutto l'uso di sostanze. Uno studio qualitativo italiano su donne seguite da centri antiviolenza mostra quanto i percorsi di sicurezza e autonomia dipendano anche da risorse e istituzioni, senza misurare fawning. Non possiamo trasferire quei risultati a ogni relazione o dedurre cause individuali."), List.of()),
                            new GuideSection("Distinzioni", "People pleasing, trauma bonding e fawning non sono sinonimi", List.of(
                                    "Il people pleasing descrive più in generale la tendenza a dare priorità alla soddisfazione altrui, anche per evitare disapprovazione. Parlare di fawning aggiunge un'ipotesi sul ruolo della pressione o della minaccia: non basta osservare che qualcuno dice spesso sì per confermarla.",
                                    "Trauma bonding è usato per discutere la persistenza di un legame in condizioni di abuso. Fawning riguarda invece possibili comportamenti in una situazione di pressione. Nessuna delle due etichette dimostra affetto per chi fa del male, né obbliga a spiegare perché una persona resti, se ne vada o torni."), List.of()),
                            new GuideSection("Orientarsi", "Partire da fatti, scelte possibili e bisogni", List.of(
                                    "Può essere utile distinguere che cosa è stato chiesto, quale risposta è stata data, che cosa si temeva potesse succedere e quali alternative erano realisticamente disponibili. Queste domande servono a capire il contesto, non a ricostruire una storia traumatica da un singolo episodio.",
                                    "Quando il contesto è sicuro, parlare con una persona fidata o un professionista può aiutare a riconoscere bisogni e ampliare le possibilità di scelta. Se porre un limite comporta un pericolo, non è necessario usarlo come prova di assertività: la sicurezza viene prima dell'esperimento relazionale."), List.of()),
                            new GuideSection("Sicurezza e limiti", "Il sostegno non dipende dall'etichetta", List.of(
                                    "Controllo, isolamento, denigrazione e intimidazione sono forme di violenza psicologica descritte da ISTAT; meritano attenzione indipendentemente dal fatto che qualcuno usi il termine fawning. Un sostegno rispettoso ascolta la persona, tutela riservatezza e autonomia e considera la sicurezza, senza imporre decisioni immediate.",
                                    "Questa guida non contiene un test, domande o punteggi; non diagnostica trauma, PTSD o altri disturbi e non stabilisce se un comportamento fosse volontario. In Italia il 1522 offre orientamento per violenza di genere e stalking; per un pericolo immediato chiama il 112. Se temi un controllo delle comunicazioni, scegli un momento e un mezzo sicuri per chiedere aiuto."), List.of())
                    ),
                    null,
                    "Questa guida usa fawning come ipotesi contestuale e non come etichetta clinica: distingue la compiacenza scelta dall'adattamento sotto pressione, segnala il dibattito scientifico e mette la sicurezza davanti all'assertività.",
                    List.of(
                            new GuideReference("Violenza psicologica: definizioni e indicatori — ISTAT", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni italiane consultate per distinguere controllo, isolamento e intimidazione da un conflitto; non misurano fawning."),
                            new GuideReference("Resilience and Empowerment in IPV Survivors' Recovery Processes — Rochira e colleghi", "https://onlinelibrary.wiley.com/doi/10.1002/casp.70336", "Studio qualitativo italiano su 18 donne seguite da sei centri antiviolenza consultato per il ruolo di contesto e autonomia; non studia fawning."),
                            new GuideReference("Appeasement: replacing Stockholm syndrome — Bailey e colleghi", "https://pmc.ncbi.nlm.nih.gov/articles/PMC9858395/", "Proposta teorica consultata per la distinzione fra pacificazione e fawning in forti asimmetrie; non dimostra un meccanismo biologico individuale."),
                            new GuideReference("History of the term appeasement — Schlote", "https://doi.org/10.1080/20008066.2023.2183005", "Lettera critica in rivista europea consultata per documentare il dibattito sulla distinzione fra fawning e appeasement; non è uno studio empirico."),
                            new GuideReference("Fight, Flight, Fawn, Freeze — Algarin, Lee e Zhan", "https://pubmed.ncbi.nlm.nih.gov/41799312/", "Revisione narrativa consultata per lo stato ancora poco sviluppato della teoria e delle misure del fawn; riguarda avversità e uso di sostanze."),
                            new GuideReference("Caring for women subjected to violence — OMS", "https://www.who.int/publications/i/item/9789240039803/", "Materiale istituzionale per professionisti consultato per ascolto, autonomia e sicurezza nel supporto; non è una guida specifica sul fawning."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Servizio pubblico italiano citato per orientamento su violenza di genere e stalking; non sostituisce il 112 nelle emergenze."))
            ),
            new InformationGuide(
                    "emotional-dumping", "emotional-dumping",
                    "Emotional dumping e ascolto reciproco",
                    "Emotional dumping: condividere emozioni e rispettare la disponibilità all'ascolto",
                    "Emotional dumping: significato e limiti | Spazio Test",
                    "Cosa significa emotional dumping, come distinguerlo dalla normale richiesta di sostegno e cosa dice la ricerca su condivisione emotiva e co-ruminazione.",
                    "Emotional dumping è un'espressione colloquiale per una condivisione emotiva percepita come poco attenta alla disponibilità di chi ascolta. Non è una diagnosi né una misura scientifica: parlare di un problema, anche più volte, non rende una persona «troppo pesante» o sbagliata.",
                    List.of(
                            new GuideSection("In breve", "Una parola colloquiale, non un'etichetta per le persone", List.of(
                                    "Chiedere ascolto quando si sta male è una parte ordinaria delle relazioni. L'espressione emotional dumping viene talvolta usata quando la conversazione arriva senza preavviso, occupa molto spazio o prosegue anche se chi ascolta non può esserci in quel momento. Sono esperienze da descrivere e chiarire, non criteri diagnostici.",
                                    "Il bisogno di parlare e la disponibilità ad ascoltare possono essere entrambi reali. Una persona può avere poco tempo o energia senza sminuire il problema dell'altra; chi cerca sostegno può aver bisogno di più di quanto un singolo interlocutore possa offrire."), List.of()),
                            new GuideSection("Ricerca", "Condivisione emotiva e co-ruminazione non sono la stessa cosa", List.of(
                                    "La ricerca europea sulla condivisione sociale delle emozioni mostra che parlarne è un processo interpersonale, con effetti diversi a seconda del contesto: non equivale a una semplice «scarica» che risolve automaticamente il disagio.",
                                    "La co-ruminazione studia conversazioni ripetute e molto focalizzate su problemi ed emozioni negative. Una ricerca italiana sulla misura di questo processo distingue modi diversi di tornarvi; un'indagine britannica sugli adulti ha trovato associazioni sia con un maggiore benessere relazionale sia con più ansia, generalmente di piccola entità. Non è una prova che ogni conversazione ripetuta faccia male, né che chi parla sia responsabile del malessere altrui."), List.of()),
                            new GuideSection("Distinzioni", "Non confondere ripetizione, mancanza di ascolto e richiesta di aiuto", List.of(
                                    "Co-ruminare può essere un processo a due, sostenuto da entrambi; emotional dumping mette invece l'accento sulla disponibilità percepita dell'ascoltatore. Le ricerche su co-ruminazione non validano questa seconda etichetta e non fissano una quantità «giusta» di condivisione.",
                                    "Parlare più volte di un lutto, di un evento difficile o di una crisi può essere comprensibile. Se qualcuno risponde con un limite, non significa necessariamente invalidazione emotiva; se qualcuno ha un bisogno urgente di sostegno, una pausa dell'altra persona non significa che quel bisogno sia irrilevante."), List.of()),
                            new GuideSection("Orientarsi", "Rendere esplicite disponibilità e necessità", List.of(
                                    "Quando il contesto è sicuro, può aiutare chiedere se l'altra persona ha spazio per ascoltare ora, dire se si desidera soprattutto ascolto o un confronto, e concordare un altro momento se quello presente non è adatto. Sono possibilità pratiche, non regole cliniche o obblighi da applicare in ogni rapporto.",
                                    "Chi ascolta può nominare con rispetto un proprio limite concreto, per esempio tempo o energia, senza giudicare la persona. Se la stessa difficoltà resta molto intensa o torna spesso, ampliare la rete di sostegno o parlarne con un professionista può offrire uno spazio aggiuntivo: non è un modo per sostituire automaticamente le relazioni."), List.of()),
                            new GuideSection("Contesto", "La sicurezza viene prima della negoziazione", List.of(
                                    "Potere, dipendenza, isolamento e accesso al supporto cambiano ciò che è possibile dire o chiedere. In una relazione con minacce, controllo o paura, suggerire un confronto diretto sui confini può non essere sicuro; è più importante cercare un sostegno adatto alla situazione.",
                                    "Un'emergenza o una sofferenza intensa non vanno ridotte all'etichetta emotional dumping. Se temi un pericolo immediato, chiama il 112; per un bisogno di sostegno psicologico non urgente, puoi rivolgerti ai servizi sanitari o a un professionista qualificato."), List.of()),
                            new GuideSection("Limiti", "Nessun test decide quanta condivisione sia eccessiva", List.of(
                                    "Gli studi italiani ed europei citati riguardano condivisione emotiva e co-ruminazione, non validano emotional dumping come costrutto autonomo. I risultati ottenuti in campioni specifici o in altri Paesi non permettono di classificare una singola conversazione o dedurre le intenzioni di chi parla.",
                                    "Questa guida non contiene un test, domande, punteggi o profili. Può offrire parole per discutere tempi, reciprocità e bisogni, senza attribuire colpe o stabilire chi abbia ragione in una relazione."), List.of())
                    ),
                    null,
                    "Questa guida distingue l'etichetta colloquiale emotional dumping dalla co-ruminazione studiata e propone una lettura reciproca di bisogno di sostegno e disponibilità all'ascolto, senza patologizzare chi parla.",
                    List.of(
                            new GuideReference("Validazione della versione italiana del Co-Rumination Questionnaire — Balsamo e colleghi", "https://rivistedigitali.erickson.it/psicoterapia-cognitiva-comportamentale/en/archivio/vol-22-n-1/validazione-della-versione-italiana-del-co-rumination-questionnaire-risultati-preliminari/", "Studio italiano su 570 persone non cliniche consultato per la distinzione delle componenti della co-ruminazione; non valida emotional dumping."),
                            new GuideReference("Co-rumination, anxiety, and maladaptive cognitive schemas — Carlucci e colleghi", "https://pubmed.ncbi.nlm.nih.gov/29692638/", "Studio correlazionale italiano su 461 giovani adulti consultato per il legame di gruppo con l'ansia; non misura il carico dell'ascoltatore."),
                            new GuideReference("Intrapersonal, interpersonal, and social outcomes of the social sharing of emotion — Rimé e colleghi", "https://pubmed.ncbi.nlm.nih.gov/31590107/", "Revisione europea consultata per la natura interpersonale e gli esiti non univoci della condivisione emotiva; non definisce soglie."),
                            new GuideReference("Investigating links between co-rumination and personality, social functioning, and emotional well-being in a representative sample of adults — Denson e colleghi", "https://doi.org/10.1371/journal.pone.0349391", "Indagine britannica trasversale sugli adulti consultata per associazioni piccole e di direzione diversa con benessere relazionale e ansia; non prova causalità."),
                            new GuideReference("Reconceptualizing co-rumination — DiGiovanni, Tudder e Peters", "https://pubmed.ncbi.nlm.nih.gov/41538206/", "Revisione concettuale consultata per il carattere diadico ed eterogeneo della co-ruminazione; non classifica gli scambi individuali."))
            ),
            new InformationGuide(
                    "main-character-syndrome", "main-character-syndrome",
                    "Main character syndrome: significato e limiti",
                    "Main character syndrome: cosa descrive davvero questa espressione social?",
                    "Main character syndrome: significato e ricerca | Spazio Test",
                    "Che cosa significa main character syndrome, cosa dice la ricerca iniziale e perché non è una diagnosi né un sinonimo di narcisismo.",
                    "Main character syndrome è un'espressione nata nei social per parlare di una vita raccontata come se si fosse il personaggio principale. Può essere usata con ironia o come critica, ma non è una diagnosi: il modo di raccontarsi non basta per descrivere come una persona sta o tratta gli altri.",
                    List.of(
                            new GuideSection("In breve", "Un'espressione social, non una diagnosi", List.of(
                                    "L'idea di essere il «personaggio principale» può indicare il desiderio di dare senso alla propria esperienza, la scelta di come mostrarsi online oppure una critica al modo in cui qualcuno occupa lo spazio nelle relazioni. Questi significati non sono equivalenti e la stessa frase può cambiare senso da un contesto all'altro.",
                                    "Main character syndrome non è una diagnosi clinica. Non basta un video, un post o un'impressione per attribuire a una persona un tratto stabile o un disturbo di personalità."), List.of()),
                            new GuideSection("Identità", "Raccontare la propria vita è diverso dal mettersi al centro di tutto", List.of(
                                    "La ricerca sull'identità narrativa descrive il modo in cui le persone collegano ricordi, presente e futuro in una storia personale in evoluzione. Avere un punto di vista sulla propria vita è quindi un processo umano studiato, non un segnale di patologia.",
                                    "La ricerca italiana sulle Instagram Stories mostra anche che condividere momenti quotidiani può avere a che fare con il pubblico a cui ci si rivolge e con il controllo della propria visibilità. Quello studio non dice che pubblicare una storia significhi cercare di dominare l'attenzione altrui."), List.of()),
                            new GuideSection("Ricerca", "Una misura iniziale, con confini ancora stretti", List.of(
                                    "Nel 2026 è stata pubblicata una prima ricerca che propone una scala di dieci domande sul cosiddetto main character syndrome. Gli autori l'hanno studiata in due campioni di giovani adulti libanesi e hanno osservato associazioni con altre misure di identità, uso problematico dei social e narcisismo.",
                                    "Sono correlazioni di gruppo, non prove che un comportamento online causi difficoltà psicologiche o che le persone con certi post abbiano un disturbo. Lo studio non fornisce una validazione italiana né soglie cliniche; una scala di ricerca proposta dagli autori non è un test disponibile su Spazio Test."), List.of()),
                            new GuideSection("Distinzioni", "Non confonderlo con il narcisismo", List.of(
                                    "Nello studio iniziale l'espressione e la misura del narcisismo sono correlate ma distinte. Usare «main character» come sinonimo di disturbo narcisistico di personalità cancellerebbe questa distinzione e trasformerebbe una critica colloquiale in una diagnosi impropria.",
                                    "Anche la ricerca europea sull'identità online suggerisce di guardare a ciò che le persone fanno e al contesto, non soltanto al tempo trascorso sui social. Una presentazione curata di sé non dimostra scarsa considerazione degli altri; allo stesso modo, difficoltà concrete nelle relazioni non diventano irrilevanti solo perché l'etichetta è imprecisa."), List.of()),
                            new GuideSection("Orientarsi", "Osservare comportamenti e reciprocità", List.of(
                                    "Se una relazione lascia poco spazio alle tue esperienze, può essere più utile descrivere episodi specifici: quando provi a parlare, l'altra persona ascolta? I bisogni di entrambi trovano posto? Il modo di stare insieme cambia secondo la situazione? Sono domande per riflettere, non criteri di un test.",
                                    "Quando è possibile e sicuro, parlare di un episodio e del proprio bisogno può essere più chiaro che definire l'altra persona «main character». Se il disagio è persistente o riguarda controllo, paura o isolamento, cercare sostegno qualificato è possibile senza dover prima trovare un'etichetta."), List.of()),
                            new GuideSection("Limiti", "Che cosa questa guida non può stabilire", List.of(
                                    "Non esiste qui una valutazione individuale del main character syndrome. Le evidenze dirette sono iniziali e provengono da due campioni libanesi; gli studi italiani ed europei citati riguardano la presentazione di sé e l'identità, non validano questa etichetta per la popolazione italiana.",
                                    "Questa scheda non contiene questionario, punteggi o profili. Non permette di dedurre intenzioni, empatia o diagnosi da un post o da una singola conversazione; se una situazione ti provoca sofferenza, contano il contesto e i fatti concreti, non il nome social attribuito."), List.of())
                    ),
                    null,
                    "Questa guida separa identità narrativa, presentazione di sé online e reciprocità nelle relazioni, chiarendo perché la ricerca iniziale sul main character syndrome non autorizza diagnosi o etichette personali.",
                    List.of(
                            new GuideReference("Narrative Identity — McAdams e McLean", "https://www.psychologicalscience.org/journals/current-directions/0963721413475622/", "Rassegna sulla costruzione di una storia personale in evoluzione; non studia l'etichetta main character syndrome né giudica relazioni individuali."),
                            new GuideReference("Development and validation of the main character syndrome scale — Chaaban, Kheir e Tohme", "https://pubmed.ncbi.nlm.nih.gov/42696901/", "Studio psicometrico iniziale in due campioni di giovani libanesi consultato per la definizione operativa e le correlazioni; non offre soglie cliniche o validazione italiana."),
                            new GuideReference("Riorganizzazione continua dell'identità online — Marino", "https://ora.uniurb.it/handle/11576/2673820", "Tesi italiana a metodi misti sulla presentazione di sé tramite Instagram Stories; non misura main character syndrome e usa un campione non rappresentativo."),
                            new GuideReference("A Systematic Review of Social Media Use and Adolescent Identity Development — Avci, Baams e Kretschmer", "https://pubmed.ncbi.nlm.nih.gov/40385471/", "Revisione sistematica europea su identità e attività online in adolescenti; non studia direttamente l'etichetta né è trasferibile automaticamente agli adulti italiani."))
            ),
            new InformationGuide(
                    "pick-me-behaviour", "pick-me-behaviour",
                    "Pick-me behaviour: significato e limiti",
                    "Pick-me behaviour: approvazione, confronto e stereotipi di genere",
                    "Pick-me behaviour: significato e limiti | Spazio Test",
                    "Che cosa significa pick-me behaviour, come distinguere preferenze e svalutazione altrui e perché l'etichetta non descrive una persona o una diagnosi.",
                    "Pick-me è un'etichetta colloquiale usata soprattutto online quando qualcuno sembra distinguersi da altre persone del proprio gruppo per ottenere approvazione. La ricerca diretta riguarda in particolare l'espressione «pick me girl» nei commenti TikTok: non permette di leggere le intenzioni di una persona né di definirne il carattere.",
                    List.of(
                            new GuideSection("In breve", "Un'etichetta social, non un tipo di persona", List.of(
                                    "L'espressione «pick me girl» viene spesso usata per criticare chi prende le distanze da altre donne, o le svaluta, cercando approvazione maschile. Nel linguaggio quotidiano l'etichetta viene anche estesa ad altri contesti, ma questa estensione non la rende un costrutto psicologico misurato.",
                                    "Preferire certi interessi, avere amici uomini, non riconoscersi in uno stereotipo femminile o desiderare di piacere non dimostra di per sé la volontà di sminuire altre persone. Un singolo post non consente di conoscere motivazioni, valori o relazioni di chi lo pubblica."), List.of()),
                            new GuideSection("Contesto", "Il peso delle aspettative di genere", List.of(
                                    "Uno studio italiano ha rilevato che stereotipi su attività, professioni e caratteristiche attribuite a donne e uomini circolano ancora tra le persone intervistate. Il campione era sbilanciato verso donne istruite e residenti nel Nord Italia: non rappresenta tutta la popolazione e non ha studiato il comportamento pick-me.",
                                    "Quando alcuni modi di essere vengono premiati e altri ridicolizzati, distinguersi dal proprio gruppo può avere significati diversi. Il contesto può aiutare a capire una frase, ma non prova che la persona abbia interiorizzato uno stereotipo o che cerchi deliberatamente approvazione."), List.of()),
                            new GuideSection("Ricerca", "Anche chiamare qualcuno «pick-me» può essere un giudizio", List.of(
                                    "Una ricerca qualitativa pubblicata nel 2026 ha analizzato commenti raccolti da 360 video TikTok con l'hashtag #pickmegirl. Ha individuato sia critiche alla ricerca di approvazione maschile sia modi in cui gli stessi commenti stabiliscono quale femminilità sia accettabile e spingono all'autosorveglianza.",
                                    "Lo studio riguarda conversazioni online, non persone valutate clinicamente. Non mostra quante persone siano «pick-me», non accerta le intenzioni dei soggetti nei video e non autorizza a trasformare un commento in una diagnosi o in un profilo stabile."), List.of()),
                            new GuideSection("Distinzioni", "Differenze, confronto e svalutazione non sono la stessa cosa", List.of(
                                    "Dire «mi piace questa attività» è diverso dal dire «le altre donne valgono meno perché non la fanno». La seconda frase può riprodurre uno stereotipo o svalutare altre persone; per discuterne è più preciso riferirsi alle parole e alle conseguenze concrete che attribuire un'identità «pick-me».",
                                    "Studi europei su manager in specifici contesti lavorativi mostrano che prendere le distanze da altre donne può essere legato a condizioni e percorsi di carriera, non a una presunta competitività femminile naturale. Quei risultati non spiegano TikTok né il comportamento di una singola persona."), List.of()),
                            new GuideSection("Orientarsi", "Parlare del comportamento senza fissare un'etichetta", List.of(
                                    "Se una frase svaluta un gruppo, si può chiedere quale idea comunica e chi esclude, senza indovinare il motivo per cui è stata detta. Se l'etichetta viene usata contro di te, può essere utile chiedere quale comportamento preciso l'altra persona intenda: avere gusti diversi non richiede una giustificazione.",
                                    "Queste sono possibilità di conversazione, non tecniche validate per «pick-me behaviour». Quando una discussione online diventa derisione o molestia, prendere distanza e cercare supporto può essere più utile che difendersi da una definizione vaga."), List.of()),
                            new GuideSection("Limiti", "Nessun test può dire chi sia «pick-me»", List.of(
                                    "Le fonti italiane ed europee citate studiano stereotipi e contesti sociali vicini al tema, non validano l'etichetta. La ricerca diretta sui commenti TikTok non può stabilire prevalenza, cause o caratteristiche psicologiche di chi riceve quel nome; i risultati non si trasferiscono automaticamente alle interazioni in italiano.",
                                    "Questa guida non contiene questionario, domande, punteggi o profili. Il suo scopo è distinguere la critica a parole svalutanti dal giudizio sulla persona e ricordare che preferenze, amicizie e abbigliamento non rivelano intenzioni nascoste."), List.of())
                    ),
                    null,
                    "Questa guida distingue la critica a una svalutazione concreta dall'etichetta rivolta alla persona e mostra come il discorso «pick-me» possa anche sorvegliare le scelte di genere, senza attribuire motivazioni non verificabili.",
                    List.of(
                            new GuideReference("Everything changes but nothing changes: gender stereotypes in the Italian population — Carvalho Silva e colleghi", "https://pmc.ncbi.nlm.nih.gov/articles/PMC11230945/", "Indagine italiana su stereotipi di genere in 1.854 rispondenti, consultata per il contesto culturale; campione non rappresentativo e nessuna misura di pick-me behaviour."),
                            new GuideReference("Between Feminism and Misogyny: The Pick Me Girl Discourse and Gender Policing Among Women on TikTok — Büyükkağnıcı", "https://journals.sagepub.com/doi/10.1177/08861099261451872", "Analisi qualitativa dei commenti a 360 video TikTok consultata per il doppio uso dell'etichetta, critica e sorveglianza; non valuta persone o intenzioni."),
                            new GuideReference("Nothing Changes, Really: Why Women Who Break Through the Glass Ceiling End Up Reinforcing It — Faniko e colleghi", "https://pubmed.ncbi.nlm.nih.gov/28903635/", "Due studi europei su manager consultati per il ruolo del contesto nella differenziazione dalle altre donne; non studiano social o pick-me behaviour."))
            ),
            new InformationGuide(
                    "weaponized-incompetence", "weaponized-incompetence",
                    "Weaponized incompetence: significato e limiti",
                    "Weaponized incompetence: compiti, responsabilità e intenzioni",
                    "Weaponized incompetence: significato e limiti | Spazio Test",
                    "Che cosa significa weaponized incompetence, come osservare il carico domestico e perché un compito svolto male non dimostra una finzione intenzionale.",
                    "Weaponized incompetence è un'espressione per la presunta incapacità mostrata allo scopo di lasciare un compito a un'altra persona. Le ricerche documentano divisioni diseguali del lavoro domestico e del carico di pianificazione, ma un singolo episodio non permette di conoscere l'intenzione di chi lo compie.",
                    List.of(
                            new GuideSection("In breve", "Il nome suggerisce un'intenzione che non si vede direttamente", List.of(
                                    "Nel linguaggio comune la formula indica il fare male un compito, o dichiararsi incapaci, affinché qualcun altro se ne occupi. Non è una diagnosi né un profilo psicologico. La ricerca sul lavoro domestico non offre una prova semplice per distinguere una finzione da poca esperienza, standard diversi, stanchezza o difficoltà reali.",
                                    "Questo limite non rende irrilevante l'effetto: se una persona finisce regolarmente per organizzare e rifare il lavoro, il carico può restare sbilanciato indipendentemente dal motivo dell'altra persona."), List.of()),
                            new GuideSection("Contesto", "Chi svolge il lavoro domestico in Italia", List.of(
                                    "Secondo l'Istat, nel 2023, anche nelle coppie occupate di 25-64 anni le donne dedicavano in media più tempo degli uomini al lavoro domestico e di cura. Sono dati sulla distribuzione dei compiti nella popolazione, non un modo per classificare una coppia o stabilire che qualcuno finga di non saper fare.",
                                    "L'indagine europea EIGE mostra che cura non retribuita e faccende domestiche sono temi che riguardano i Paesi dell'Unione. Le medie di genere aiutano a vedere il contesto sociale, ma non spiegano automaticamente le scelte, la salute o le possibilità di ogni famiglia."), List.of()),
                            new GuideSection("Lavoro invisibile", "Fare un compito non è sempre farsene carico", List.of(
                                    "Nella ricerca sul lavoro cognitivo domestico, occuparsi di una necessità include accorgersene, cercare come affrontarla, decidere e verificare che sia stata risolta. Chi esegue una faccenda su richiesta può non portare anche questa parte di organizzazione.",
                                    "Uno studio su dati di dieci Paesi europei ha trovato un'associazione tra una quota maggiore di lavoro cognitivo domestico e conflitto tra famiglia e lavoro per le donne del campione. Non dimostra che la disparità causi da sola un esito per una persona, né che nasca da incapacità simulata."), List.of()),
                            new GuideSection("Distinzioni", "Difficoltà, apprendimento ed evitamento ripetuto", List.of(
                                    "Sbagliare un'attività nuova non equivale a usare strategicamente l'incapacità. Può essere utile osservare se i compiti vengono concordati, se esistono condizioni per imparare e se, dopo un confronto, la responsabilità resta sempre alla stessa persona. Anche il tempo disponibile, la disabilità e altri vincoli concreti contano.",
                                    "Interviste a genitori statunitensi descrivono forme di resistenza alla condivisione del lavoro cognitivo; non costituiscono però un test delle intenzioni nella tua relazione. Parlare di compiti ed effetti osservabili è più preciso che assegnare un'etichetta alla persona."), List.of()),
                            new GuideSection("Orientarsi", "Rendere visibile la responsabilità, non solo la faccenda", List.of(
                                    "Se è possibile e sicuro parlarne, si può partire da un esempio concreto: chi si accorge del bisogno, chi pianifica, chi esegue e chi controlla? Mettere per iscritto le responsabilità concordate può rendere visibile anche il lavoro che precede e segue l'azione materiale.",
                                    "Non si tratta di una tecnica clinica validata per identificare weaponized incompetence. Se il confronto si trasforma in paura, controllo o pressione, la priorità è cercare supporto affidabile e proteggere la propria sicurezza, non dimostrare quale sia il motivo dell'altra persona."), List.of()),
                            new GuideSection("Limiti", "Che cosa non si può concludere", List.of(
                                    "Le fonti italiane ed europee descrivono disuguaglianze e carico cognitivo; non validano «weaponized incompetence» come categoria misurabile né rivelano l'intenzione individuale. Le evidenze qualitative su resistenze provengono da campioni circoscritti, in particolare di genitori eterosessuali statunitensi, e non si trasferiscono automaticamente ad altre famiglie.",
                                    "Questa guida non contiene questionario, punteggi o profili. Può aiutare a nominare un possibile squilibrio, ma non a stabilire se qualcuno stia fingendo, se vi sia un abuso o quale soluzione funzioni per ogni relazione."), List.of())
                    ),
                    null,
                    "Questa guida separa il nome colloquiale, che presuppone intenzionalità, dai fatti osservabili: chi nota, pianifica, svolge e verifica i compiti e su chi ricade il carico quando una faccenda non viene completata.",
                    List.of(
                            new GuideReference("Tempi di lavoro e disuguaglianze di genere in Italia. Anni 2003-2023 — Istat", "https://www.istat.it/comunicato-stampa/tempi-di-lavoro-e-disuguaglianze-di-genere-in-italia-anni-2003-2023/", "Analisi italiana sull'uso del tempo e sul divario nel lavoro familiare anche tra coppie occupate; non misura l'intenzione individuale."),
                            new GuideReference("Sharing care, closing gender gaps: CARE Survey 2024 — EIGE", "https://eige.europa.eu/publications-resources/publications/sharing-care-closing-gender-gaps-care-survey-2024", "Indagine nei 27 Paesi UE sulla cura non retribuita e sulle faccende domestiche; offre contesto aggregato, non diagnosi delle dinamiche di coppia."),
                            new GuideReference("The Cognitive Dimension of Household Labor — Daminger", "https://journals.sagepub.com/doi/10.1177/0003122419859007", "Interviste a coppie statunitensi usate per distinguere anticipazione, ricerca, decisione e monitoraggio dall'esecuzione materiale; non prova una finzione."),
                            new GuideReference("The gendered division of cognitive household labor, mental load, and family–work conflict in European countries — Haupt e Gelbgiser", "https://www.tandfonline.com/doi/full/10.1080/14616696.2023.2271963", "Studio osservazionale europeo sulla relazione tra divisione del lavoro cognitivo e conflitto famiglia-lavoro; non identifica cause o intenzioni individuali."),
                            new GuideReference("Cognitive Labor, Power, and Patriarchal Bargains: Not-so-Invisible Barriers to Gendered Change — Ocobock", "https://journals.sagepub.com/doi/10.1177/08912432251342260", "Interviste qualitative statunitensi su consapevolezza e resistenze nella divisione del lavoro cognitivo; non valida il termine weaponized incompetence come misura."))
            ),
            new InformationGuide(
                    "lavoro-emotivo", "lavoro-emotivo",
                    "Lavoro emotivo: significato e contesti",
                    "Lavoro emotivo: che cosa significa nel lavoro e nelle relazioni",
                    "Lavoro emotivo: significato, lavoro e relazioni | Spazio Test",
                    "Che cos'è il lavoro emotivo, come cambia significato tra professioni e relazioni e perché non è un test né una misura del carico personale.",
                    "Lavoro emotivo può indicare la gestione dei sentimenti secondo aspettative sociali, le richieste emotive di un impiego o la cura del clima nelle relazioni. Questi usi sono collegati, ma non coincidono. La guida li distingue senza trasformare un'etichetta in un giudizio su una persona.",
                    List.of(
                            new GuideSection("In breve", "Una parola, contesti diversi", List.of(
                                    "Nel saggio fondativo di Hochschild, emotion work riguarda il lavoro sui propri sentimenti quando le situazioni suggeriscono che cosa sarebbe appropriato provare o mostrare. Emotional labour viene usato più precisamente per richieste legate a un ruolo retribuito. Nell'uso corrente italiano entrambi possono diventare «lavoro emotivo», ma la distinzione evita di confondere un impiego con la vita privata.",
                                    "Ascoltare qualcuno o provare empatia non è automaticamente un carico. Conta se vi sono aspettative ricorrenti di contenere le proprie reazioni, rassicurare o mantenere un certo clima e se queste responsabilità sono condivise e sostenibili."), List.of()),
                            new GuideSection("Lavoro retribuito", "Quando mostrare un'emozione fa parte del ruolo", List.of(
                                    "In alcuni servizi è richiesto di mostrare calma, disponibilità o cordialità anche quando ciò non corrisponde a ciò che si prova. Uno studio italiano ha esaminato queste richieste tra infermieri di due ospedali; la scala costruita in quello studio riguarda quel contesto professionale, non tutte le persone o le relazioni.",
                                    "Un'analisi di lavoratori in 35 Paesi europei ha rilevato associazioni tra richieste emotive dell'impiego e indicatori di stress e benessere. I dati sono trasversali: non dimostrano che il lavoro emotivo sia la causa del disagio di una singola persona e non misurano ciò che avviene a casa."), List.of()),
                            new GuideSection("Relazioni", "Anche la cura del clima può richiedere lavoro", List.of(
                                    "Nelle relazioni, ricordare bisogni emotivi, cercare di mantenere il dialogo o modulare ciò che si dice può richiedere attenzione. Uno studio qualitativo su coppie dell'area torinese in attesa del primo figlio ha descritto il rapporto tra aspettative di genere e lavoro sulle emozioni; una ricerca spagnola ha studiato dinamiche simili tra giovani coppie eterosessuali.",
                                    "Questi studi aiutano a vedere responsabilità che possono restare poco visibili, ma i loro campioni sono circoscritti. Non dicono che ogni gesto di cura sia una prestazione, che una relazione debba essere perfettamente simmetrica o che il partner agisca con una certa intenzione."), List.of()),
                            new GuideSection("Distinzioni", "Non coincide con ogni altro «carico invisibile»", List.of(
                                    "Il lavoro cognitivo domestico riguarda, per esempio, accorgersi di un compito, pianificarlo e verificarlo. Il lavoro emotivo riguarda più direttamente le aspettative su sentimenti, espressione e clima interpersonale. Le due cose possono convivere, ma non sono la stessa attività.",
                                    "La guida sull'emotional dumping parla invece del modo in cui si condividono emozioni intense e della disponibilità di chi ascolta. Parlare molto di un problema non dimostra da solo uno squilibrio di lavoro emotivo; sostenere qualcuno non obbliga a essere sempre disponibili."), List.of()),
                            new GuideSection("Orientarsi", "Rendere osservabili aspettative e reciprocità", List.of(
                                    "Può essere utile chiedersi quali richieste sono esplicite e quali vengono date per scontate: chi nota quando la conversazione si interrompe, chi propone un momento per riprenderla e chi può dire di non avere energie? Nel lavoro, le possibilità di scelta dipendono anche da ruolo, orari e organizzazione; in casa, da tempo, salute e accordi tra le persone.",
                                    "Se è possibile e sicuro, descrivere un episodio e chiedere come redistribuire un compito può essere più chiaro che assegnare un'etichetta. Sono spunti per parlare, non una tecnica clinica validata. Quando prevalgono paura, controllo o coercizione, la priorità è la sicurezza e il sostegno adeguato, non misurare la reciprocità."), List.of()),
                            new GuideSection("Limiti", "Che cosa la ricerca non permette di concludere", List.of(
                                    "La ricerca italiana citata riguarda infermieri e un piccolo gruppo di futuri genitori; lo studio spagnolo riguarda giovani coppie eterosessuali. L'analisi europea sul lavoro retribuito non si trasferisce automaticamente alla famiglia. Un articolo concettuale sulla terapia di coppia propone una cornice, non una misura o una cura già dimostrata.",
                                    "Questa guida non contiene questionario, punteggi o profili. Non stabilisce quanto «lavoro emotivo» svolga una persona, se una relazione sia equa o quale sia la causa di un disagio. Se la fatica persiste, si può cercare confronto con persone fidate o professionisti senza dover prima trovare un'etichetta."), List.of())
                    ),
                    null,
                    "Questa guida mette a confronto richieste emotive di un impiego e cura del clima nelle relazioni, distinguendole dal lavoro cognitivo domestico e dall'emotional dumping senza attribuire colpe o misurare le persone.",
                    List.of(
                            new GuideReference("Emotion Work, Feeling Rules, and Social Structure — Hochschild", "https://www.journals.uchicago.edu/doi/10.1086/227049", "Saggio teorico fondativo su gestione delle emozioni e regole sociali; non misura il carico personale né descrive tutte le relazioni italiane."),
                            new GuideReference("Development and validation of Emotional Labour in Nursing Scale in Italy — Badolamenti e colleghi", "https://pubmed.ncbi.nlm.nih.gov/30556535/", "Studio italiano su infermieri di due ospedali consultato per le richieste emotive professionali; la scala non si applica alla guida o alle coppie."),
                            new GuideReference("Emotional labor demands, stratification, and mental health pathways in Europe — Antonakakis", "https://pubmed.ncbi.nlm.nih.gov/41887035/", "Studio trasversale su 43.850 lavoratori europei consultato per le associazioni con stress e benessere; non prova causalità né descrive la vita privata."),
                            new GuideReference("A very strong emotion: transition to parenthood — Naldini e Torrioni", "https://rivisteweb.it/doi/10.1423/78749", "Studio qualitativo italiano su 26 coppie a doppio reddito nell'area torinese; illustra aspettative e lavoro emotivo, non la prevalenza nazionale."),
                            new GuideReference("El trabajo emocional en las parejas jóvenes heterosexuales — Vicente Olmo", "https://recyt.fecyt.es/index.php/res/article/view/65604", "Studio qualitativo spagnolo su giovani coppie eterosessuali consultato per la divisione del lavoro emotivo; non rappresenta ogni relazione."),
                            new GuideReference("The third shift: Addressing emotion work in couple therapy — Smoliak e colleghi", "https://onlinelibrary.wiley.com/doi/10.1111/famp.12906", "Articolo concettuale sulle dimensioni di genere della cura emotiva nella coppia; non è uno studio di efficacia o una misura individuale."))
            ),
            new InformationGuide(
                    "red-green-beige-flags", "red-green-beige-flags",
                    "Red, green e beige flags: significato e limiti",
                    "Red, green e beige flags nelle relazioni: come leggere i segnali",
                    "Red, green e beige flags: significato e limiti | Spazio Test",
                    "Red, green e beige flags nelle relazioni: cosa descrivono, perché il contesto conta e quando un comportamento richiede attenzione senza aspettare altri segnali.",
                    "Red, green e beige flags sono metafore usate per parlare di segnali nelle relazioni. Possono avviare una riflessione, ma non sono una scala di sicurezza: contano i comportamenti concreti, il loro effetto e il contesto, soprattutto quando emergono controllo, coercizione o paura.",
                    List.of(
                            new GuideSection("In breve", "Tre colori non sono un verdetto", List.of(
                                    "Nel linguaggio comune «red» segnala qualcosa che preoccupa, «green» qualcosa che appare favorevole e «beige» una particolarità percepita come né positiva né negativa. Sono parole elastiche, non categorie cliniche né un metodo validato per decidere se una persona sia adatta, sicura o pericolosa.",
                                    "Un episodio può avere spiegazioni diverse, ma non tutto è una semplice preferenza: minacce, coercizione e limitazioni dell'autonomia meritano attenzione per ciò che sono. Al contrario, un'abitudine insolita ma rispettosa dei confini non diventa problematica solo perché qualcuno la chiama «flag»."), List.of()),
                            new GuideSection("Red flags", "Distinguere dubbi e comportamenti dannosi", List.of(
                                    "Uno studio nordamericano ha seguito per sei mesi persone che descrivevano segnali precoci nelle relazioni: nel campione, numero e frequenza di alcuni segnali erano associati a successive esperienze di violenza. È un risultato di gruppo, non un elenco capace di prevedere ciò che farà un partner specifico, e non è stato validato per le coppie italiane.",
                                    "L'Istat descrive invece comportamenti concreti di violenza psicologica, fra cui controllo, isolamento, svalorizzazione e intimidazione. Quando una persona ti impedisce di vedere altri, ti minaccia o limita le tue scelte, non serve aspettare altri «segnali» o una soglia numerica per prendere sul serio la situazione. Non è responsabilità di chi subisce dimostrare di aver riconosciuto tutto in anticipo."), List.of()),
                            new GuideSection("Green flags", "Ascolto, rispetto e possibilità di dissentire", List.of(
                                    "La ricerca sulla responsività nella coppia studia l'esperienza di sentirsi compresi, validati e considerati quando si comunica un bisogno. Uno studio italiano su coppie sposate ha inoltre esaminato come le percezioni dei modi di gestire il conflitto si colleghino al benessere coniugale. Sono temi utili da osservare, non una lista ufficiale di «green flags».",
                                    "Per esempio, si può chiedere se si riesce a esprimere un disaccordo senza paura e se gli accordi vengono rispettati nel tempo. Un gesto premuroso non certifica la sicurezza di una relazione e non compensa controllo, minacce o coercizione. Anche la qualità di una relazione può cambiare; nessun colore la riassume una volta per tutte."), List.of()),
                            new GuideSection("Beige flags", "Peculiarità, non criteri scientifici", List.of(
                                    "«Beige flag» è un'etichetta colloquiale per un'abitudine che qualcuno trova curiosa o insolita senza considerarla di per sé positiva o negativa. Non è stata individuata una struttura scientifica convalidata di «beige flags» né una misura italiana o europea da applicare alle coppie.",
                                    "Chiamare beige qualcosa non lo rende automaticamente innocuo. Una preferenza sul modo di organizzare la giornata può essere solo una differenza; un comportamento che restringe le tue scelte o ignora un limite espresso richiede invece di guardare a fatti ed effetti. Il giudizio non può dipendere dal colore scelto in un post."), List.of()),
                            new GuideSection("Orientarsi", "Passare dalle etichette agli episodi", List.of(
                                    "Se un comportamento ti lascia perplesso, può aiutare descriverlo senza etichettare la persona: che cosa è successo, quante volte, come hai potuto rispondere e che effetto ha avuto? C'è spazio per parlarne e per un eventuale cambiamento? Sono domande di auto-osservazione, non criteri di un test o una procedura che preveda il futuro.",
                                    "Se è possibile e sicuro, un confronto su un episodio può chiarire aspettative e confini. Se però il confronto suscita paura o ci sono minacce e controllo, non è necessario affrontarlo da soli: cercare sostegno affidabile e valutare la propria sicurezza viene prima di classificare la relazione. Il servizio 1522 è rivolto alle donne che vivono violenza di genere o stalking in Italia; in un'emergenza chiama il 112."), List.of()),
                            new GuideSection("Limiti", "Nessuna lista di colori decide per te", List.of(
                                    "Lo studio sui segnali precoci della violenza ha campioni nordamericani; lo studio italiano sul conflitto riguarda coppie sposate; la revisione sulla responsività non convalida le «green flags». Le definizioni istituzionali di violenza riguardano comportamenti, non punteggi a colori. «Beige flag» resta una parola del linguaggio corrente, senza una base empirica autonoma qui identificata.",
                                    "Questa guida non contiene questionario, punteggi o profili e non può stabilire se una relazione sia sicura, se migliorerà o quale decisione prendere. Anche un solo episodio grave può contare, mentre molte qualità positive non annullano una minaccia. Chiedere aiuto non richiede una diagnosi né il consenso della persona che ti preoccupa."), List.of())
                    ),
                    null,
                    "Questa guida separa le metafore red, green e beige dai comportamenti verificabili: non conta segnali, distingue i possibili indizi di una difficoltà dagli atti già dannosi e mantiene la sicurezza indipendente dai colori.",
                    List.of(
                            new GuideReference("Definizioni e indicatori della violenza sulle donne — Istat", "https://www.istat.it/statistiche-per-temi/focus/violenza-sulle-donne/il-contesto/definizioni-e-indicatori/", "Definizioni istituzionali italiane di controllo, isolamento, svalorizzazione e intimidazione; non sono una checklist diagnostica per la singola coppia."),
                            new GuideReference("Psychological violence — EIGE", "https://eige.europa.eu/publications-resources/thesaurus/terms/1241", "Definizione europea della violenza psicologica e dei suoi comportamenti; non attribuisce punteggi o colori a una relazione individuale."),
                            new GuideReference("The Predictive Validity of Intimate Partner Violence Warning Signs — Charlot, Joel e Campbell", "https://journals.sagepub.com/doi/full/10.1177/19485506231209076", "Studi nordamericani trasversali e prospettici sui segnali precoci della violenza; associazioni di gruppo non equivalgono a una previsione per una persona italiana."),
                            new GuideReference("Responsiveness in romantic partners’ interactions — Arican-Dinc e Gable", "https://pubmed.ncbi.nlm.nih.gov/37515977/", "Revisione sulla responsività percepita nella coppia; non definisce una lista di green flags né certifica la sicurezza di una relazione."),
                            new GuideReference("Percezione del conflitto e soddisfazione coniugale — Bertoni e Iafrate", "https://www.rivisteweb.it/doi/10.1421/20641", "Studio italiano su 226 coppie sposate sui modi percepiti di gestire il conflitto e il benessere coniugale; non misura le flags e non dimostra causalità."),
                            new GuideReference("Il 1522 — Dipartimento per le Pari Opportunità", "https://www.1522.eu/cose-1522/", "Pagina ufficiale sul servizio gratuito per donne vittime di violenza di genere e stalking in Italia; orientamento, non valutazione automatica della sicurezza."))
            ),
            new InformationGuide(
                    "doomscrolling", "doomscrolling",
                    "Doomscrolling: notizie negative e scorrimento continuo",
                    "Doomscrolling: quando le notizie negative diventano difficili da interrompere",
                    "Doomscrolling: significato, ricerca e limiti | Spazio Test",
                    "Doomscrolling: che cosa significa continuare a scorrere notizie negative, che cosa sappiamo sul rapporto con il benessere e come osservare le proprie abitudini senza colpevolizzarsi.",
                    "Il doomscrolling descrive il continuare a cercare o scorrere notizie negative online anche quando si vorrebbe smettere. Non coincide con ogni uso dei social né con l'informarsi su temi difficili: la ricerca segnala associazioni con il disagio, ma non permette di attribuire automaticamente cause o fare diagnosi.",
                    List.of(
                            new GuideSection("In breve", "Più preciso di «stare troppo al telefono»", List.of(
                                    "Nella ricerca, doomscrolling indica un consumo ripetuto e difficile da interrompere di notizie spiacevoli o allarmanti online, spesso attraverso feed social. Lo scorrimento continuo è un mezzo, non l'intero fenomeno: si può usare a lungo uno schermo per lavoro o contatto con altri senza fare doomscrolling.",
                                    "Informarsi su una crisi può essere necessario e significativo. La differenza da osservare non è una soglia universale di minuti, ma se si continua senza uno scopo chiaro, se diventa difficile interrompersi e che spazio resta per il riposo o per altre attività."), List.of()),
                            new GuideSection("Ricerca", "Associazioni, non una causa dimostrata", List.of(
                                    "Uno studio italiano su 300 adulti reclutati online ha trovato associazioni tra i punteggi di una scala sul doomscrolling, più disagio psicologico e minore benessere riferito. Una revisione internazionale ha osservato direzioni simili per ansia, umore e benessere, ma ha giudicato molto bassa la certezza degli esiti e alta l'eterogeneità tra gli studi.",
                                    "La maggior parte delle ricerche è trasversale: non chiarisce se le notizie negative contribuiscano al disagio, se chi sta già male cerchi più aggiornamenti o se agiscano altri fattori. I risultati medi non descrivono l'esperienza di una singola persona e non autorizzano diagnosi di ansia, depressione o dipendenza digitale."), List.of()),
                            new GuideSection("Contesto digitale", "Non dipende solo dalla volontà individuale", List.of(
                                    "La Commissione europea ha richiamato, in una valutazione preliminare su una piattaforma, lo scorrimento infinito, la riproduzione automatica e gli avvisi come caratteristiche che possono favorire un uso più prolungato. Il rilievo riguarda quel contesto e non dimostra che un algoritmo causi il comportamento di ogni utente.",
                                    "Anche l'incertezza, il bisogno di capire che cosa succede e la rilevanza personale di una notizia possono contare. Dire semplicemente «basta spegnere il telefono» ignora sia le ragioni per informarsi sia le caratteristiche dell'ambiente digitale."), List.of()),
                            new GuideSection("Distinzioni", "Doomscrolling, FOMO e ruminazione non sono sinonimi", List.of(
                                    "La FOMO riguarda il timore di perdere esperienze o opportunità vissute da altri; il doomscrolling è centrato sul seguire contenuti negativi o minacciosi. Possono comparire insieme, ma uno non prova l'altro. La ruminazione riguarda il tornare mentalmente su episodi difficili già avvenuti, anche senza uno schermo.",
                                    "Lo studio italiano ha esaminato una scala specifica, non ogni tipo di scorrimento. Un adattamento polacco della stessa scala ha trovato problemi per la versione più breve, ricordando che misure e interpretazioni non si trasferiscono automaticamente tra contesti."), List.of()),
                            new GuideSection("Orientarsi", "Scegliere come informarsi", List.of(
                                    "Può essere utile notare quando si apre un feed, che cosa si cerca e come ci si sente dopo. Se si desidera sperimentare un cambiamento, si possono scegliere alcune fonti affidabili, un momento dedicato agli aggiornamenti, una pausa o meno notifiche non essenziali. Sono possibilità pratiche, non una cura dimostrata né un dovere di evitare le notizie difficili.",
                                    "Conta anche ciò che l'abitudine sottrae o aggiunge: informazione utile e senso di partecipazione possono convivere con stanchezza o difficoltà a dormire. Se il disagio persiste o interferisce con la vita quotidiana, parlarne con una persona fidata o un professionista può aiutare a considerare il quadro più ampio."), List.of()),
                            new GuideSection("Limiti", "Nessun test o verdetto personale", List.of(
                                    "La ricerca italiana citata usa un campione online autoselezionato, in prevalenza femminile; la revisione include misure e Paesi diversi e non stabilisce un nesso causale. La validazione italiana di una scala non valida questa scheda e non offre una soglia per decidere quando una persona debba preoccuparsi.",
                                    "Questa guida non contiene questionario, punteggi o profili. Non misura una dipendenza, non spiega da sola l'origine di ansia o tristezza e non stabilisce quanto tempo online sia giusto per tutti. In caso di pericolo immediato in Italia si può chiamare il 112."), List.of())
                    ),
                    null,
                    "Questa guida separa il consumo ripetuto di notizie negative dallo scorrimento digitale generico, distingue associazioni da cause e propone un'osservazione non colpevolizzante dell'uso dei feed.",
                    List.of(
                            new GuideReference("Psychometric analysis of the Italian Doomscrolling Scale — Soraci e colleghi", "https://link.springer.com/article/10.1007/s12144-025-07976-9", "Validazione italiana su 300 adulti online e associazioni con disagio e benessere; campione autoselezionato e disegno trasversale, senza causalità né soglie applicabili alla guida."),
                            new GuideReference("Validation and Polish Adaptation of the Doomscrolling Scale — Rogowska, Marengo e Chlebowska", "https://pubmed.ncbi.nlm.nih.gov/42344097/", "Adattamento europeo su 585 adulti polacchi, consultato per la distinzione da FOMO e uso problematico dei social e per i limiti di trasferibilità della versione breve."),
                            new GuideReference("Doomscrolling, mental health, and psychological well-being — Yin e colleghi", "https://www.frontiersin.org/journals/psychology/articles/10.3389/fpsyg.2026.1893800/full", "Revisione sistematica e meta-analisi internazionale: associazioni con disagio e benessere, certezza molto bassa, elevata eterogeneità e assenza di prova causale."),
                            new GuideReference("Commission preliminarily finds TikTok's addictive design in breach of the Digital Services Act — Commissione europea", "https://digital-strategy.ec.europa.eu/en/news/commission-preliminarily-finds-tiktoks-addictive-design-breach-digital-services-act", "Valutazione istituzionale preliminare su scorrimento infinito e altre caratteristiche di una piattaforma; non prova una causa individuale né anticipa l'esito dell'indagine."),
                            new GuideReference("Protecting your mental health — Commissione europea", "https://commission.europa.eu/digital-life/protecting-your-mental-health_en", "Orientamento istituzionale su notifiche, scelta dei contenuti, pause e sonno; suggerimenti generali, non interventi clinici verificati per il doomscrolling."))
            ),
            new InformationGuide(
                    "tratti-istrionici-personalita-adulti", "tratti-istrionici-personalita-adulti",
                    "Disturbo istrionico di personalità",
                    "Disturbo istrionico di personalità: espressività, attenzione e stereotipi",
                    "Disturbo istrionico di personalità: cosa significa | Spazio Test",
                    "Come distinguere il piacere di stare al centro della scena da una difficoltà persistente nelle relazioni, tenendo conto delle aspettative di genere e del contesto culturale.",
                    "A un compleanno una persona improvvisa un brindisi, imita la voce di un vecchio amico e fa ridere tutta la tavolata. Da quella scena sappiamo che ha attirato l’attenzione. Per capire come vive i rapporti con gli altri sarebbe utile sapere anche cosa succede quando la festa finisce e a parlare è qualcun altro. Questa guida non contiene questionario, punteggi o profili.",
                    List.of(
                            new GuideSection("Espressività", "La differenza tra prendere la parola e aver bisogno della scena", List.of(
                                    "Può piacerti raccontare storie davanti a un gruppo e poi passare il resto della sera ad ascoltare. Nella guida sull’introversione e sull’estroversione trovi esempi di come varia il piacere della compagnia. Qui ci interessa soprattutto la libertà di cambiare ruolo quando la situazione lo richiede.",
                                    "Il disturbo istrionico di personalità è una diagnosi del DSM-5-TR che descrive una modalità persistente di ricerca di attenzione ed espressione emotiva intensa in diversi contesti, riconoscibile fin dalla prima età adulta. Per valutarla contano anche il disagio significativo o le difficoltà che la persona incontra nelle relazioni, al lavoro o in altri ambiti importanti."), List.of()),
                            new GuideSection("Relazioni", "Il giorno dopo il brindisi", List.of(
                                    "Un’amica telefona per raccontare che ha perso il lavoro. Chi ha fatto il brindisi ricorda una propria esperienza simile e si mette a raccontarla. L’amica interviene: «Vorrei finire di spiegarti cosa è successo». A questo punto la conversazione può prendere strade diverse.",
                                    "Può bastare una pausa per riprendere il filo del racconto dell’amica. Oppure, anche dopo aver provato a lasciarle spazio, chi ascolta si sente così a disagio da riportare più volte il discorso su di sé. Può succedere per imbarazzo, per il desiderio di aiutare o per altri motivi. Da una telefonata non si può dedurre l’intenzione di chi parla.",
                                    "Se nel tempo amici, familiari e colleghi smettono di confidarsi perché faticano a farsi ascoltare, una conseguenza concreta merita attenzione. La persona che cerca il contatto potrebbe ritrovarsi con meno occasioni di vicinanza proprio quando ne desidera di più."), List.of()),
                            new GuideSection("Contesto", "Il peso degli stereotipi di genere", List.of(
                                    "Immagina che due persone raccontino lo stesso episodio con entusiasmo, alzando la voce e gesticolando. Chi osserva potrebbe definire una persona carismatica e l’altra teatrale. Le parole scelte esprimono anche le aspettative di chi guarda. Il genere attribuito alla persona può influenzare il giudizio.",
                                    "Nel 1989 Ford e Widiger presentarono a 354 psicologi casi scritti in cui il sesso della persona era indicato come maschile o femminile oppure veniva omesso. Trovarono differenze legate al sesso nella diagnosi complessiva, ma non nella valutazione dei singoli criteri. Lo studio utilizzava il DSM-III e casi simulati. Non misura quanto spesso questo accada oggi.",
                                    "Anche le abitudini di conversazione cambiano. In alcune famiglie sovrapporre le voci è un modo per partecipare al racconto, in altre si aspetta una pausa. Per capire l’effetto di un’interruzione è utile sapere che cosa significa per chi è presente e se è possibile chiedere spazio ed essere ascoltati."), List.of()),
                            new GuideSection("Valutazione", "Perché il professionista ricostruisce più situazioni", List.of(
                                    "Un colloquio può partire da episodi lontani tra loro e ricostruire da quanto tempo si ripetono, in quali rapporti compaiono e quando invece la persona riesce a cambiare modo di fare. Il professionista considera anche eventuali cambiamenti recenti dell’umore e altre possibili spiegazioni.",
                                    "In uno studio sulla versione italiana di un’intervista clinica, Somma e colleghi hanno esaminato il funzionamento della personalità e i tratti di 88 adulti in psicoterapia. Il lavoro riguarda il modello alternativo del DSM-5. Aiuta a capire perché descrivere uno stile e valutare quanto ostacoli la vita quotidiana siano due passaggi distinti.",
                                    "In Norvegia Bakkevig e Karterud hanno studiato 2289 pazienti in day hospital e hanno messo in discussione quanto i criteri istrionici del DSM-IV identificassero un quadro autonomo. Il risultato riguarda una versione precedente del manuale e un gruppo clinico specifico. È un motivo per essere prudenti quando si cerca di spiegare una relazione con una sola etichetta."), List.of()),
                            new GuideSection("Dialogo", "Tornare alla telefonata senza accusarsi", List.of(
                                    "Se ti accorgi di aver interrotto l’amica, puoi dirle «Ieri ti ho raccontato subito la mia esperienza. Mi sono persa la parte che volevi raccontarmi. Se ti va, adesso ti ascolto». Se invece sei tu a cercare spazio, puoi dire «Prima di passare ai consigli vorrei finire il racconto».",
                                    "Quando lo stesso conflitto si ripete in diversi rapporti e ti pesa, puoi portare a uno psicologo o a uno psichiatra un esempio di quando è successo e uno di quando siete riusciti a capirvi. Se la difficoltà riguarda soprattutto la paura di perdere un legame, la guida sul disturbo borderline di personalità approfondisce quel tema. La sola paura di essere lasciati non permette di distinguere i due disturbi."), List.of())
                    ),
                    null,
                    "La guida segue la stessa persona al centro di un brindisi e poi al telefono con un’amica in difficoltà. Il cambio di scena permette di osservare la capacità di lasciare spazio e di riprendere il dialogo, insieme ai giudizi che chi guarda può aggiungere al gesto.",
                    List.of(
                            new GuideReference("Disturbo istrionico della personalità — Mark Zimmerman, Manuale MSD professionale (2023)", "https://www.msdmanuals.com/it/professionale/disturbi-psichiatrici/disturbi-della-personalit%C3%A0/disturbo-istrionico-della-personalit%C3%A0", "Sintesi clinica in italiano del DSM-5-TR su ricerca di attenzione ed espressione emotiva. Una scena osservata da fuori non consente una diagnosi."),
                            new GuideReference("Panoramica sui disturbi di personalità — Manuale MSD professionale", "https://www.msdmanuals.com/it/professionale/disturbi-psichiatrici/disturbi-della-personalit%C3%A0/panoramica-sui-disturbi-di-personalit%C3%A0", "Sintesi dei requisiti generali di persistenza, rigidità e difficoltà significative in più ambiti. Non determina la causa di un comportamento."),
                            new GuideReference("The Inter-Rater Reliability and Validity of the Italian Translation of the Structured Clinical Interview for DSM-5 Alternative Model for Personality Disorders Module I and Module II — Somma e colleghi (2020)", "https://pubmed.ncbi.nlm.nih.gov/33834856/", "Studio preliminare italiano su 88 adulti in psicoterapia. Esamina il funzionamento e i tratti nel modello alternativo, senza validare una categoria istrionica autonoma."),
                            new GuideReference("Is the Diagnostic and Statistical Manual of Mental Disorders, Fourth Edition, histrionic personality disorder category a valid construct? — Bakkevig e Karterud (2010)", "https://pubmed.ncbi.nlm.nih.gov/20728002/", "Studio norvegese su 2289 pazienti in day hospital sulla validità della categoria DSM-IV. Il campione clinico e i criteri storici limitano la generalizzazione."),
                            new GuideReference("Sex bias in the diagnosis of histrionic and antisocial personality disorders — Ford e Widiger (1989)", "https://pubmed.ncbi.nlm.nih.gov/2708619/", "Esperimento con 354 psicologi su casi scritti secondo il DSM-III. Distingue il giudizio diagnostico dalla valutazione dei criteri. Non stima la frequenza dei pregiudizi nella pratica attuale."))
            ),
            new InformationGuide(
                    "tratti-schizotipici-personalita-adulti", "tratti-schizotipici-personalita-adulti",
                    "Disturbo schizotipico di personalità",
                    "Disturbo schizotipico di personalità: esperienze insolite e contesto culturale",
                    "Disturbo schizotipico di personalità: come orientarsi | Spazio Test",
                    "Come distinguere un ricordo evocato da una coincidenza dalla sensazione di ricevere un messaggio personale e quando chiedere un confronto clinico.",
                    "In radio passa la canzone che ascoltavi con tuo padre proprio nel giorno del suo compleanno. Puoi sentire che quel momento ha un significato speciale per te. È diverso pensare che il conduttore abbia scelto il brano per comunicarti qualcosa, anche se non vi conoscete. Questa guida non contiene questionario, punteggi o profili.",
                    List.of(
                            new GuideSection("Significato", "Dal ricordo personale al messaggio rivolto a sé", List.of(
                                    "Un ricordo può rendere una coincidenza molto intensa. In clinica si parla di idee di riferimento quando una persona interpreta fatti comuni, come una frase alla radio o un gesto tra passanti, come se fossero diretti proprio a lei. Può restare il dubbio di aver frainteso la situazione.",
                                    "Le esperienze percettive insolite riguardano invece ciò che si avverte. Per esempio, una persona può avere la sensazione che qualcuno le sia accanto mentre è sola. Per parlarne con un professionista è utile distinguere la sensazione iniziale dal significato che le si è dato in seguito. Un singolo episodio non basta per riconoscere un disturbo."), List.of()),
                            new GuideSection("Cultura", "Il significato condiviso di una ricorrenza", List.of(
                                    "In una famiglia può esserci l’abitudine di ascoltare una canzone per ricordare chi è morto. Qualcuno vive quel momento come un segno di vicinanza spirituale. Chi ascolta il racconto può avere convinzioni diverse e rischiare di scambiare per insolita una pratica familiare alla comunità di chi parla.",
                                    "Durante una valutazione conta capire come la persona e il suo gruppo interpretano l’esperienza, quanto spazio resta per altre spiegazioni e quali conseguenze ci sono nella vita di ogni giorno. Le convinzioni religiose condivise e le consuetudini culturali vanno considerate nel loro contesto.",
                                    "Fonseca-Pedrero e colleghi hanno osservato differenze nei tratti schizotipici riferiti da partecipanti di dodici Paesi. I dati riguardano gruppi e risposte a uno strumento di ricerca. Le differenze tra Paesi non spiegano da sole l’esperienza di una singola persona."), List.of()),
                            new GuideSection("Relazioni", "Quando due persone lasciano la stessa cena", List.of(
                                    "Una persona esce presto perché teme che gli altri la giudichino impacciata. Un’altra nota che due invitati abbassano la voce e si chiede se stiano alludendo a lei. Il primo esempio riguarda il timore del giudizio descritto nella guida sull’ansia sociale. Nel secondo è utile ricostruire anche ciò che i presenti hanno effettivamente detto o fatto.",
                                    "Se in passato ci sono state prese in giro, la cautela può avere ragioni concrete. La guida sul disturbo paranoide di personalità approfondisce il tema della diffidenza. Nel quadro schizotipico il professionista considera insieme la qualità dei rapporti, il modo di esprimersi, le percezioni e le interpretazioni ricorrenti. La sola sospettosità offre poche informazioni per distinguerli."), List.of()),
                            new GuideSection("Classificazioni", "Perché il nome cambia tra DSM e ICD", List.of(
                                    "Il DSM-5-TR descrive il disturbo schizotipico di personalità tra i disturbi di personalità. Considera un insieme persistente di difficoltà nella vicinanza agli altri, particolarità del pensiero o della percezione e comportamenti insoliti che si manifestano in diversi contesti fin dalla prima età adulta.",
                                    "Nell’ICD-11 l’Organizzazione mondiale della sanità colloca il disturbo schizotipico, codice 6A22, nel gruppo della schizofrenia e degli altri disturbi psicotici primari. Il fatto che le due condizioni siano nello stesso gruppo non equivale a una diagnosi di schizofrenia. L’ICD-11 considera anche la durata di almeno due anni, la sofferenza o le difficoltà nel funzionamento e le possibili spiegazioni alternative.",
                                    "In Italia Battaglia e colleghi hanno studiato con interviste cliniche 538 pazienti ambulatoriali e un secondo gruppo di 225 persone. Lo studio ha esaminato come si raggruppavano caratteristiche diverse del quadro schizotipico. Utilizzava criteri precedenti a quelli attuali e non permette di classificare chi legge a partire da un solo tratto."), List.of()),
                            new GuideSection("Sostegno", "Come raccontare un’esperienza che preoccupa", List.of(
                                    "Se inizi a evitare i mezzi pubblici perché le conversazioni intorno a te sembrano riguardarti, puoi parlarne con il medico di famiglia, uno psichiatra o il Centro di Salute Mentale della tua ASL. Puoi chiedere aiuto appena l’esperienza ti spaventa o limita le tue attività, senza aspettare i tempi previsti per una diagnosi.",
                                    "Puoi iniziare così: «Martedì sul bus ho sentito due persone ridere. Ho pensato che parlassero di me e sono sceso prima. Anche a casa mi è rimasto il dubbio». Racconta da quando succede, come hai dormito e se ci sono stati cambiamenti di farmaci o uso di sostanze. Se compare confusione improvvisa, per esempio se di colpo non sai più dove ti trovi, serve assistenza medica immediata. In Italia chiama il 112."), List.of())
                    ),
                    null,
                    "La guida riprende la stessa canzone alla radio per separare il ricordo di un familiare, il valore di un rito condiviso e l’idea che il conduttore si rivolga a chi ascolta. L’esempio sul bus mostra come descrivere a un professionista il fatto, la propria interpretazione e la conseguenza sul tragitto.",
                    List.of(
                            new GuideReference("Disturbo schizotipico di personalità — Mark Zimmerman, Manuale MSD professionale (2023)", "https://www.msdmanuals.com/it/professionale/disturbi-psichiatrici/disturbi-della-personalit%C3%A0/disturbo-schizotipico-di-personalit%C3%A0", "Sintesi clinica in italiano sul DSM-5-TR, sulle idee di riferimento e sulle difficoltà sociali. Gli esempi non consentono di riconoscere una diagnosi individuale."),
                            new GuideReference("The structure of DSM-III-R schizotypal personality disorder diagnosed by direct interviews — Battaglia e colleghi (1997)", "https://pubmed.ncbi.nlm.nih.gov/9050115/", "Studio italiano con interviste su due campioni di 538 e 225 persone. Esamina più dimensioni con criteri storici, senza convalidare classificazioni personali online."),
                            new GuideReference("Clinical descriptions and diagnostic requirements for ICD-11 mental, behavioural and neurodevelopmental disorders — OMS (2024)", "https://www.who.int/publications/i/item/9789240077263", "Manuale clinico internazionale, voce 6A22. Descrive durata, contesto culturale e impatto del disturbo schizotipico. Richiede interpretazione professionale del singolo caso."),
                            new GuideReference("Comparisons of schizotypal traits across 12 countries: Results from the International Consortium for Schizotypy Research — Fonseca-Pedrero e colleghi (2018)", "https://pubmed.ncbi.nlm.nih.gov/29567403/", "Confronto internazionale di tratti autoriferiti in dodici Paesi. Le differenze osservate tra gruppi non dimostrano che la cultura determini le esperienze di una persona."),
                            new GuideReference("Sudden confusion (delirium) — NHS", "https://www.nhs.uk/symptoms/confusion/", "Indicazioni sanitarie britanniche sulla necessità di assistenza immediata per la confusione improvvisa. I riferimenti ai servizi sono adattati al contesto italiano."))
            ),
            new InformationGuide(
                    "tratti-schizoidi-personalita-adulti", "tratti-schizoidi-personalita-adulti",
                    "Disturbo schizoide di personalità",
                    "Disturbo schizoide di personalità: come distinguerlo dall’introversione e dal timore del rifiuto",
                    "Disturbo schizoide di personalità e introversione | Spazio Test",
                    "Come interpretare il desiderio di vicinanza, il tempo da soli e la paura del giudizio considerando la storia della persona e la vita quotidiana.",
                    "Tre persone declinano lo stesso invito a cena. Una vorrebbe vedere l’amica da sola, un’altra teme di sentirsi fuori posto, la terza ha poco interesse a incontrarsi. Per chi ha organizzato la cena il messaggio è identico: «Grazie, stasera passo». Questa guida non contiene questionario, punteggi o profili.",
                    List.of(
                            new GuideSection("Solitudine scelta", "Una serata tranquilla dopo una settimana intensa", List.of(
                                    "La prima persona ha passato la settimana a parlare con i clienti. A casa si gode il silenzio e il mattino dopo propone all’amica una passeggiata a due. Preferire incontri meno affollati può convivere con un forte desiderio di intimità. La guida «Introversione ed estroversione» approfondisce le differenze nel modo di stare in compagnia.",
                                    "In una ricerca del 2023, 178 persone hanno raccontato per 21 giorni come trascorrevano il tempo. I ricercatori non hanno trovato una proporzione di ore da soli e in compagnia che andasse bene per tutti. Quando stare da soli era una scelta, il legame tra tempo in solitudine e senso di solitudine era meno marcato."), List.of()),
                            new GuideSection("Timore del rifiuto", "Desiderare un incontro e temere il giudizio", List.of(
                                    "La seconda persona ha già pensato a cosa raccontare a cena. Poi immagina che gli altri la trovino noiosa e rinuncia. Quando vede le foto della serata le dispiace essere rimasta a casa. In questo esempio la paura del giudizio ostacola un incontro desiderato.",
                                    "La guida sul disturbo evitante di personalità descrive come il timore della critica possa frenare la ricerca di vicinanza. Anche una persona introversa può temere il rifiuto. Per capire quanto pesi quella paura conta sapere se nel tempo ha portato a rinunciare a relazioni importanti."), List.of()),
                            new GuideSection("Distacco", "Quando anche un incontro gradito agli altri interessa poco", List.of(
                                    "La terza persona si sente ben accolta dal gruppo. Anche potendo scegliere luogo e orario, preferisce dedicarsi da sola a un progetto e non sente il bisogno di organizzare un altro incontro. Questa preferenza può essere del tutto soddisfacente per lei.",
                                    "Nel disturbo schizoide di personalità il distacco dai rapporti sociali e la limitata espressione delle emozioni nelle interazioni costituiscono un modo di funzionare persistente che si osserva in più contesti fin dalla prima età adulta. Il clinico considera anche le conseguenze per la vita della persona. Una voce poco espressiva rivela ben poco su quanto una persona provi dentro di sé."), List.of()),
                            new GuideSection("Valutazione", "La differenza tra una preferenza e una difficoltà persistente", List.of(
                                    "Un professionista può ricostruire quali rapporti la persona desidera, quali riesce a mantenere e se il suo modo di prendere le distanze le crea difficoltà. Per esempio, una persona può apprezzare il lavoro autonomo ma trovarsi in difficoltà ogni volta che deve coordinarsi con i colleghi. Un ritiro recente dopo un cambiamento dell’umore richiede una lettura diversa da una preferenza presente da molti anni.",
                                    "In Italia Somma e colleghi hanno studiato su 88 adulti in psicoterapia un’intervista che esamina separatamente il funzionamento della personalità e i tratti. Lo studio riguardava un modello alternativo di valutazione. Non dimostra che un singolo tratto identifichi il disturbo schizoide.",
                                    "Uno studio norvegese su 2619 pazienti ha riscontrato una scarsa coerenza tra i criteri della categoria schizoide del DSM-IV, una precedente edizione del manuale diagnostico. È un motivo per mantenere distinte osservazioni come uscire raramente, desiderare pochi rapporti stretti e mostrare poco le emozioni."), List.of()),
                            new GuideSection("Relazioni", "Come rispondere a un invito rifiutato", List.of(
                                    "Se hai organizzato la cena puoi scrivere «Mi fa piacere vederti. Se preferisci una passeggiata noi due, sabato sono libera». Lascia spazio anche alla possibilità che l’altra persona non desideri un altro appuntamento. Puoi dire che ti manca senza chiederle di giustificarsi.",
                                    "Se invece sei tu a rinunciare spesso a incontri che desideri o se il distacco ti rende difficile chiedere aiuto quando ne hai bisogno, puoi parlarne con uno psicologo, uno psichiatra o il medico di famiglia. Puoi partire da un rapporto che vorresti vivere diversamente e da ciò che succede quando provi ad avvicinarti."), List.of())
                    ),
                    null,
                    "La guida segue lo stesso invito a cena attraverso tre esperienze possibili. Il racconto di ciò che accade prima e dopo il messaggio permette di distinguere la preferenza per un incontro a due, il timore del giudizio e lo scarso desiderio di contatto, lasciando aperta la possibilità che si combinino.",
                    List.of(
                            new GuideReference("Disturbo schizoide di personalità — Mark Zimmerman, Manuale MSD professionale (2023)", "https://www.msdmanuals.com/it/professionale/disturbi-psichiatrici/disturbi-della-personalit%C3%A0/disturbo-schizoide-di-personalit%C3%A0", "Sintesi clinica in italiano sul distacco persistente, sull’espressione emotiva e sulle differenze rispetto alla personalità evitante. I singoli comportamenti non bastano per una diagnosi."),
                            new GuideReference("The Inter-Rater Reliability and Validity of the Italian Translation of the Structured Clinical Interview for DSM-5 Alternative Model for Personality Disorders Module I and Module II: A Preliminary Report on Consecutively Admitted Psychotherapy Outpatients — Somma e colleghi (2020)", "https://pubmed.ncbi.nlm.nih.gov/33834856/", "Studio preliminare italiano su 88 adulti in psicoterapia. Illustra la valutazione del funzionamento e dei tratti nel modello alternativo. Non verifica la specificità della categoria schizoide."),
                            new GuideReference("Poor Validity of the DSM-IV Schizoid Personality Disorder Construct as a Diagnostic Category — Hummelen e colleghi (2015)", "https://pubmed.ncbi.nlm.nih.gov/25248009/", "Analisi su 2619 pazienti in Norvegia sui limiti della coerenza dei criteri DSM-IV. Il campione clinico e la versione del manuale limitano la generalizzazione."),
                            new GuideReference("Balance between solitude and socializing: everyday solitude time both benefits and harms well-being — Weinstein e colleghi (2023)", "https://pubmed.ncbi.nlm.nih.gov/38052821/", "Diari di 178 partecipanti per 21 giorni sul tempo da soli e sulla libertà di sceglierlo. Lo studio non fornisce una soglia clinica di isolamento."))
            ),
            new InformationGuide(
                    "tratti-associati-psicopatia-adulto", "tratti-associati-psicopatia-adulto",
                    "Psicopatia e disturbo antisociale di personalità",
                    "Psicopatia e disturbo antisociale di personalità: perché i termini non sono sinonimi",
                    "Psicopatia e disturbo antisociale: differenze | Spazio Test",
                    "Che cosa distingue una diagnosi da una misura di tratti psicopatici e quali limiti incontra chi cerca di prevedere un comportamento futuro.",
                    "Una persona ha falsificato più volte le ricevute di un pagamento. Chi ha perso denaro vuole sapere se può fidarsi ancora. Che cosa aggiungerebbe chiamare quella persona «psicopatica»? Per orientarsi conviene distinguere il fatto documentato, la storia clinica e ciò che potrebbe succedere domani. Questa guida non contiene questionario, punteggi o profili.",
                    List.of(
                            new GuideSection("Parole", "Perché due descrizioni possono sovrapporsi", List.of(
                                    "Il disturbo antisociale di personalità è una diagnosi che, nel sistema DSM-5-TR, riguarda un modo persistente di ignorare o violare i diritti altrui. Nel linguaggio clinico, antisociale ha quindi un significato diverso dall’uso quotidiano di questa parola per descrivere chi preferisce stare da solo.",
                                    "Con psicopatia si indica un insieme di caratteristiche che la ricerca ha descritto con modelli diversi. Alcuni danno particolare rilievo al modo di rapportarsi alle altre persone e di reagire alla loro sofferenza. Altri considerano anche la capacità di mantenere la calma davanti a un pericolo. Nel DSM-5-TR la psicopatia non è una diagnosi autonoma con criteri propri nella classificazione principale."), List.of()),
                            new GuideSection("Valutazione clinica", "Perché conta la storia precedente", List.of(
                                    "Per valutare il disturbo antisociale di personalità il professionista ricostruisce come si sono manifestati i comportamenti nel tempo e in ambiti diversi. Nel DSM-5-TR la diagnosi richiede almeno 18 anni di età ed evidenze di un disturbo della condotta con esordio prima dei 15 anni.",
                                    "Nel caso delle ricevute, anche una ricostruzione esatta di tutti i pagamenti potrebbe lasciare aperto un punto decisivo. I documenti descrivono una serie di episodi recenti. Da soli non raccontano come la persona si comportava durante lo sviluppo o quali altre spiegazioni vadano considerate."), List.of()),
                            new GuideSection("Ricerca", "Che cosa cambia quando si misura la psicopatia", List.of(
                                    "In uno studio su 504 adulti italiani, Tommasi e colleghi hanno confrontato due questionari brevi sulla Triade oscura. Gli strumenti attribuivano peso diverso ad alcuni aspetti dei tratti studiati. Per capire il significato di un risultato serve sapere quali caratteristiche lo strumento ha scelto di includere.",
                                    "In ambito forense uno strumento come la Psychopathy Checklist-Revised, abbreviata in PCL-R, richiede una valutazione professionale che può integrare colloquio e documentazione. Le informazioni disponibili a un valutatore sono diverse da quelle che una persona fornisce descrivendo se stessa in poche risposte.",
                                    "Per approfondire lo studio dei tratti subclinici nella popolazione generale puoi leggere la guida «Triade oscura: narcisismo, machiavellismo e psicopatia»."), List.of()),
                            new GuideSection("Confronto", "Il caso dell’audacia", List.of(
                                    "Una persona può sentirsi a proprio agio sotto pressione e prendere la parola con sicurezza in situazioni difficili. Nel modello a tre componenti della psicopatia queste caratteristiche rientrano nell’audacia. Il loro ruolo nella definizione della psicopatia è dibattuto.",
                                    "Venables e colleghi hanno confrontato due gruppi di uomini in contesti penitenziari, rispettivamente di 157 e 169 persone. Nel loro studio l’audacia contribuiva a distinguere la psicopatia misurata con la PCL-R dal disturbo antisociale valutato secondo i criteri del DSM-IV. Il confronto riguarda quegli strumenti e quei gruppi. La sicurezza di un collega durante una riunione non permette di dedurre come tratti gli altri."), List.of()),
                            new GuideSection("Sicurezza", "Che cosa si può decidere conoscendo i fatti", List.of(
                                    "Stimare la possibilità di un episodio violento richiede di precisare quale evento si considera, in quale periodo e in quali circostanze. Una revisione di 73 campioni ha mostrato che anche strumenti specifici per la valutazione del rischio possono classificare come ad alto rischio persone che poi non manifestano l’esito previsto. Una diagnosi da sola non stabilisce se una persona sarà violenta.",
                                    "Torniamo alle ricevute. Puoi controllare gli accrediti prima di accettare un nuovo pagamento e conservare la documentazione delle discrepanze. Per prendere queste precauzioni basta sapere che le ricevute precedenti erano false. Se ci sono minacce o un pericolo immediato, cerca un luogo sicuro e chiama il 112 in Italia."), List.of())
                    ),
                    null,
                    "La guida segue lo stesso episodio di falsificazione delle ricevute attraverso tre domande distinte. Mostra quali fatti bastano per proteggere un pagamento, quali informazioni mancano per una valutazione clinica e perché prevedere violenza richiede un esame separato.",
                    List.of(
                            new GuideReference("Disturbo antisociale di personalità — Zimmerman, Manuale MSD professionale (2023)", "https://www.msdmanuals.com/it/professionale/disturbi-psichiatrici/disturbi-della-personalit%C3%A0/disturbo-antisociale-di-personalit%C3%A0", "Sintesi clinica in italiano sui criteri DSM-5-TR e sulla storia del disturbo della condotta. Non consente di diagnosticare una persona a partire da un racconto."),
                            new GuideReference("Unveiling the dark: Exploring the nomological consistency of the Short Dark Triad and Dirty Dozen scales — Tommasi, Lauriola e Saggino (2025)", "https://www.psycharchives.org/en/item/67e3c14c-1154-4c69-80d2-4898970a676b", "Confronto italiano tra due questionari in 504 adulti della popolazione generale. Studia le differenze fra misure e non la diagnosi di disturbo antisociale."),
                            new GuideReference("Differentiating psychopathy from antisocial personality disorder: a triarchic model perspective — Venables, Hall e Patrick (2014)", "https://pubmed.ncbi.nlm.nih.gov/23834781/", "Confronto tra PCL-R e criteri DSM-IV in due campioni maschili in contesti penitenziari. Il risultato sull’audacia dipende dal modello e dal campione."),
                            new GuideReference("Use of risk assessment instruments to predict violence and antisocial behaviour in 73 samples involving 24 827 people — Fazel e colleghi (2012)", "https://pubmed.ncbi.nlm.nih.gov/22833604/", "Revisione sistematica e metanalisi di strumenti per diversi esiti. Documenta i limiti delle previsioni positive in contesti selezionati. Non stima il rischio di una persona specifica."))
            ),
            new InformationGuide(
                    "positivita-tossica", "positivita-tossica",
                    "Positività tossica",
                    "Positività tossica: quando incoraggiare fa sentire inascoltati",
                    "Positività tossica: come offrire conforto | Spazio Test",
                    "Come rispondere a una delusione, lasciare spazio alle emozioni e riprendere la conversazione dopo un consiglio arrivato troppo presto.",
                    "Un’amica ti scrive che il suo contratto è finito. Rispondi «Vedrai che troverai di meglio». Lei aggiunge «A me piaceva lavorare lì». In quella seconda frase c’è un’occasione per tornare ad ascoltare. Questa guida non contiene questionario, punteggi o profili.",
                    List.of(
                            new GuideSection("Significato", "Quando sentirsi meglio diventa un obbligo", List.of(
                                    "Si parla di positività tossica quando la richiesta di trovare il lato buono di una situazione lascia così poco spazio alla tristezza, alla rabbia o alla paura che esprimerle diventa difficile. Può succedere anche tra persone che si vogliono bene.",
                                    "Una revisione del 2026 ha esaminato 59 studi e ha trovato definizioni ancora poco uniformi e pochi strumenti di misura validati. Una frase pronunciata in un momento di imbarazzo dice poco sulle intenzioni di chi la usa. È più utile osservare come prosegue lo scambio, soprattutto quando l’altra persona prova a spiegare che cosa le è mancato."), List.of()),
                            new GuideSection("Distinzioni", "Chi sceglie di guardare il lato positivo", List.of(
                                    "Se la tua amica dice «Mi dispiace lasciare i colleghi e sono contenta di averli conosciuti», sta dando spazio a due sentimenti. Se le dici «Dovresti essere grata di aver avuto quel lavoro» mentre racconta la perdita, potrebbe sentirsi in dovere di giustificare la propria tristezza.",
                                    "L’ottimismo riguarda ciò che ci aspettiamo dal futuro. La gratitudine può riguardare qualcosa di prezioso che abbiamo ricevuto. Entrambe possono accompagnare il dolore. La difficoltà nasce quando, per continuare a essere ascoltati, sembra necessario mostrare di avere già trovato qualcosa di positivo."), List.of()),
                            new GuideSection("Ascolto", "Riprendere le parole che contano", List.of(
                                    "Prima di proporre soluzioni puoi riprendere un dettaglio. «Mi avevi raccontato che con quella squadra ti trovavi bene. Ti mancherà lavorare con loro». Poi lascia una pausa. Se l’amica risponde «In realtà mi pesa soprattutto dover ricominciare da zero», ora hai un punto di partenza più preciso.",
                                    "Riformulare significa restituire con parole tue quello che hai capito, lasciando a chi parla la possibilità di correggerti. Se invece l’amica ti chiede subito aiuto per il curriculum, puoi seguire la sua richiesta. Anche un gesto pratico può essere un modo di ascoltare."), List.of()),
                            new GuideSection("Riparazione", "Come tornare su una frase detta troppo in fretta", List.of(
                                    "Puoi ripartire dalla tua risposta. «Prima ti ho detto che troverai di meglio. Ho saltato la parte in cui mi dicevi quanto ci tenevi. Mi dispiace. Se ti va, ti ascolto». Fermati qui per lasciare all’altra persona la scelta di riprendere il discorso.",
                                    "Se ti viene da aggiungere «Volevo solo aiutarti», prova a rimandare la spiegazione. Potrebbe essere la tua amica a sentirsi ora in dovere di rassicurarti. Se preferisce chiudere la conversazione, puoi rispettare la pausa e scriverle il giorno dopo: «Ho pensato a te. Se ti va di fare due passi, oggi ci sono»."), List.of()),
                            new GuideSection("Ricerca", "Quanto pesa sentirsi tenuti a essere felici", List.of(
                                    "In uno studio su 7443 persone in 40 Paesi, chi avvertiva una pressione sociale più forte a essere felice e a evitare la tristezza tendeva a riferire un benessere minore. L’associazione variava tra Paesi. Lo studio ha raccolto le risposte in un unico momento e non permette di stabilire se la pressione abbia causato il disagio.",
                                    "La ricerca riguardava il clima sociale percepito. Per orientarti in una conversazione concreta puoi osservare se, dopo il tuo incoraggiamento, l’altra persona ha ancora spazio per dire «Oggi sto male». Se è lei a chiederti una parola di speranza, puoi offrirla anche senza fare previsioni: «Non so quando arriverà una nuova occasione. Intanto possiamo cercarla insieme»."), List.of())
                    ),
                    null,
                    "La guida segue lo stesso scambio tra amiche dopo la fine di un contratto. Confronta la gratitudine espressa spontaneamente con quella richiesta da chi ascolta e mostra come tornare sulla prima risposta senza chiedere rassicurazioni.",
                    List.of(
                            new GuideReference("Il valore aggiunto delle competenze di counselling per una comunicazione efficace in ambito professionale — EpiCentro, Istituto Superiore di Sanità", "https://www.epicentro.iss.it/guadagnare-salute/formazione/materiali/GS_valore_aggiunto_competenze_counselling.pdf", "Materiale formativo italiano su ascolto attivo e riformulazione. Le conversazioni tra amici sono esempi editoriali, con ruoli diversi da un colloquio professionale."),
                            new GuideReference("Perceiving societal pressure to be happy is linked to poor well-being, especially in happy nations — Dejonckheere e colleghi (2022)", "https://pubmed.ncbi.nlm.nih.gov/35177625/", "Indagine trasversale su 7443 persone in 40 Paesi. Riguarda la pressione sociale percepita e il benessere. Non stabilisce la causa del disagio individuale."),
                            new GuideReference("Conceptualising toxic positivity — Premlal e colleghi (2026)", "https://pubmed.ncbi.nlm.nih.gov/42531487/", "Revisione esplorativa di 59 studi sulle definizioni e sui limiti delle misure disponibili. Inquadra la pressione a mostrare felicità senza attribuire tratti stabili a chi parla."))
            ),
            new InformationGuide(
                    "perimenopausa-benessere-psicologico", "perimenopausa-benessere-psicologico",
                    "Perimenopausa e benessere psicologico",
                    "Perimenopausa e benessere psicologico: umore, sonno e vita quotidiana",
                    "Perimenopausa: umore, sonno e vita quotidiana | Spazio Test",
                    "Come possono cambiare il ciclo, il sonno e l’umore in perimenopausa e quali esempi portare al medico per parlare di ciò che pesa di più.",
                    "Ti svegli accaldata nel cuore della notte. Al mattino devi rileggere più volte una mail che di solito avresti scritto in pochi minuti. Altre volte dormi bene eppure ti senti giù. Raccontare anche queste differenze aiuta a capire da dove partire. Questa guida non contiene questionario, punteggi o profili.",
                    List.of(
                            new GuideSection("Transizione", "I cambiamenti possono iniziare mentre hai ancora le mestruazioni", List.of(
                                    "La perimenopausa è il periodo di transizione intorno all’ultima mestruazione. Puoi notare che tra un ciclo e il successivo passano meno giorni del solito, poi più settimane. In questa fase possono comparire vampate di calore o sudorazioni notturne. I cambiamenti possono presentarsi in momenti diversi.",
                                    "Dai 45 anni, se sei in buona salute e insieme a cambiamenti del ciclo sono comparse da poco vampate o sudorazioni, il medico può spesso riconoscere la perimenopausa attraverso il colloquio, senza esami ormonali di routine. Se hai meno di 45 anni o usi contraccettivi ormonali, segnalalo al medico perché può cambiare il modo di valutare questi segnali."), List.of()),
                            new GuideSection("Sonno", "Che cosa succede dopo il risveglio", List.of(
                                    "Una sudorazione può costringerti a cambiare la maglietta e poi lasciarti sveglia a lungo. In altre notti puoi aprire gli occhi senza avvertire caldo. Per chi ti ascolta è utile sapere sia cosa ricordi del risveglio sia quanto ti è stato difficile riprendere sonno.",
                                    "Il giorno dopo la stanchezza può rendere più faticoso concentrarsi o seguire una conversazione. Se dormi male anche nelle notti senza vampate, racconta anche quelle. Il medico potrà considerare altre possibili ragioni del sonno interrotto."), List.of()),
                            new GuideSection("Umore", "Quando la tristezza si fa sentire anche dopo una buona notte", List.of(
                                    "In alcune giornate puoi sentirti più irritabile dopo aver dormito poco. In altre puoi perdere interesse per attività che di solito aspetti con piacere, anche quando ti senti riposata. Vale la pena descrivere quanto durano questi cambiamenti e se incidono sui rapporti o sugli impegni quotidiani.",
                                    "Una revisione del 2024 ha riunito 17 studi che hanno seguito nel tempo oltre 16 mila donne. Nel confronto con la fase precedente, durante la perimenopausa sono risultati più frequenti i sintomi depressivi o le diagnosi di depressione. Gli studi hanno usato criteri diversi per definire le fasi. Questa associazione di gruppo non spiega perché una singola persona si senta giù."), List.of()),
                            new GuideSection("Colloquio", "Un esempio da portare alla visita", List.of(
                                    "Puoi iniziare da una settimana concreta. «Da qualche mese il ciclo è meno regolare. Questa settimana mi sono svegliata tre notti, due volte sudata. Dopo quelle notti ho fatto fatica a concentrarmi al lavoro. Domenica avevo dormito bene, ma ho rinunciato alla passeggiata con le amiche perché non ne avevo voglia».",
                                    "Per prepararti puoi annotare le date delle mestruazioni che ricordi, i risvegli e un’attività che è diventata più difficile. Aggiungi eventuali cambiamenti nei turni di lavoro, nelle responsabilità familiari o nei farmaci che assumi. Puoi andare alla visita anche se hai solo un episodio da raccontare."), List.of()),
                            new GuideSection("Sostegno", "Quando chiedere aiuto per il sonno o per l’umore", List.of(
                                    "Se la stanchezza limita le tue giornate o se la tristezza e la perdita di interesse persistono, parlane con il medico di famiglia. Puoi rivolgerti anche al consultorio o al ginecologo per i cambiamenti del ciclo e le vampate. Puoi chiedere sostegno mentre hai ancora le mestruazioni.",
                                    "Se l’umore è la difficoltà principale, dillo all’inizio della visita. Il medico può valutare con te se serve un approfondimento per depressione e discutere le opzioni di cura tenendo conto anche del sonno e delle tue preferenze. Uno psicologo può aiutarti a esplorare come questi cambiamenti incidono sulla tua vita."), List.of())
                    ),
                    null,
                    "La guida mette a confronto una mattina di lavoro dopo un risveglio con sudorazione e una domenica di scarso interesse dopo una notte tranquilla. L’esempio mostra come raccontare al medico anche gli episodi che seguono andamenti diversi.",
                    List.of(
                            new GuideReference("Età post fertile — Ministero della Salute", "https://www.salute.gov.it/new/it/tema/salute-della-donna/eta-post-fertile/", "Pagina istituzionale italiana sui cambiamenti del ciclo che possono precedere la menopausa. Non permette di attribuire una singola irregolarità alla transizione."),
                            new GuideReference("Menopause: identification and management — NICE NG23 (2015, aggiornamento 2026)", "https://www.nice.org.uk/guidance/ng23/resources/menopause-identification-and-management-pdf-1837330217413", "Linea guida britannica sul riconoscimento clinico dopo i 45 anni, sui risvegli e sulla distinzione tra sintomi depressivi e depressione. Il percorso individuale richiede una valutazione."),
                            new GuideReference("The risk of depression in the menopausal stages: A systematic review and meta-analysis — Badawy e colleghi (2024)", "https://pubmed.ncbi.nlm.nih.gov/38642901/", "Revisione di 17 coorti prospettiche sulle diverse fasi della transizione. Le differenze nelle definizioni e nelle misure limitano il confronto e la previsione individuale."),
                            new GuideReference("Symptoms of menopause and perimenopause — NHS", "https://www.nhs.uk/conditions/menopause-and-perimenopause/symptoms/", "Sintesi sanitaria britannica su sudorazioni notturne, sonno, stanchezza e concentrazione. Descrive esperienze possibili senza stabilirne la causa individuale."))
            ),
            new InformationGuide(
                    "gioco-azzardo-danni-supporto", "gioco-azzardo-danni-supporto",
                    "Gioco d’azzardo",
                    "Gioco d’azzardo: riconoscere i danni e trovare supporto",
                    "Gioco d’azzardo: perdite e aiuto in Italia | Spazio Test",
                    "Come riconoscere la rincorsa delle perdite, proteggere le spese quotidiane e trovare aiuto in Italia per chi gioca e per i familiari.",
                    "Dopo aver perso i soldi della bolletta, una nuova puntata può sembrare il modo più rapido per rimetterli sul conto. È proprio in quel momento che fermarsi e parlare con qualcuno può fare la differenza. Questa guida non contiene questionario, punteggi o profili.",
                    List.of(
                            new GuideSection("Contatti", "Dove trovare aiuto in Italia", List.of(
                                    "Puoi chiamare il Telefono Verde dell’Istituto Superiore di Sanità al numero 800 558822. Il servizio è gratuito e anonimo, attivo dal lunedì al venerdì, esclusi i festivi, dalle 10 alle 16. Puoi chiamare anche se a giocare è una persona a te vicina.",
                                    "Puoi iniziare così: «Ho usato per il gioco dei soldi che mi servono questa settimana e ho paura di rifarlo». Chi risponde può aiutarti a individuare un servizio vicino a casa. Puoi anche rivolgerti al servizio per le dipendenze della tua ASL, chiamato spesso SerD, o al medico di famiglia.",
                                    "Se dopo una perdita pensi di toglierti la vita, cerca subito aiuto e chiedi a una persona fidata di restare con te. In caso di pericolo immediato in Italia chiama il 112 o vai al pronto soccorso senza aspettare che apra il Telefono Verde."), List.of()),
                            new GuideSection("Perdite", "Quando lo scopo diventa tornare in pari", List.of(
                                    "Prima della partita avevi deciso di spendere una certa cifra. Dopo averla persa, quella cifra diventa la somma che senti di dover rivincere. Questo cambiamento di obiettivo si chiama rincorsa delle perdite. Può avvenire in pochi minuti oppure portarti a riaprire il conto di gioco il giorno dopo.",
                                    "La perdita precedente non rende più probabile una vincita al giro successivo di una roulette regolare. Se usi il denaro rimasto per tentare di recuperare quello che manca, esponi a un’altra perdita anche la parte che potevi ancora usare per pagare la bolletta."), List.of()),
                            new GuideSection("Conseguenze", "Il costo di una scadenza rimandata", List.of(
                                    "La stessa cifra può avere effetti molto diversi a seconda di quali spese deve coprire. Un pagamento saltato può comportare una penale, un prestito può impegnare lo stipendio successivo e una spesa per la salute può essere rinviata. È possibile chiedere sostegno già al primo danno concreto.",
                                    "Anche il tempo conta. Passare la sera a controllare le quote può togliere spazio al sonno o alla cura dei figli. Se il denaro è condiviso, scoprire che manca solo al momento di pagare può compromettere la fiducia anche quando il debito viene poi saldato."), List.of()),
                            new GuideSection("Protezione", "Separare la bolletta dalla prossima puntata", List.of(
                                    "Prima di fare un altro versamento, chiudi l’app e annota quanto hai ancora a disposizione, quali pagamenti scadono e quanto manca per coprirli. Se puoi, paga direttamente le spese essenziali. Se la cifra non basta, contatta il fornitore per conoscere le possibilità di rateizzazione.",
                                    "Puoi disattivare i messaggi promozionali, attivare strumenti di autoesclusione e chiedere alla banca se offre un blocco dei pagamenti verso operatori di gioco. Un blocco sulla carta può lasciare aperti altri canali, come il contante. Parlane con il servizio che ti segue per capire quali situazioni restano difficili."), List.of()),
                            new GuideSection("Familiari", "Offrire aiuto e mettere un limite ai prestiti", List.of(
                                    "Scegli un momento tranquillo e parti da un fatto verificabile. Per esempio, «Ho visto che la bolletta è scaduta. Posso chiamare il fornitore insieme a te, ma non posso prestarti altro denaro». Puoi offrire compagnia durante la telefonata al servizio e proteggere le spese di casa.",
                                    "Se vivi nell’incertezza per i debiti o fai fatica a dormire, puoi chiedere sostegno per te anche se chi gioca rifiuta aiuto. Se temi minacce o violenza, dai priorità alla tua sicurezza ed evita di affrontare da solo la discussione sul denaro. In caso di pericolo immediato chiama il 112."), List.of())
                    ),
                    null,
                    "La guida segue una bolletta rimasta scoperta dalla tentazione di recuperare la perdita fino alla telefonata al fornitore. Mostra come un familiare possa offrire un aiuto concreto e fissare un limite ai prestiti nella stessa conversazione.",
                    List.of(
                            new GuideReference("Telefono Verde Nazionale per le problematiche legate al Gioco d’Azzardo — Istituto Superiore di Sanità (2023)", "https://amministrazionetrasparente.iss.it/wp-content/uploads/2020/06/23052023Telefono-Verde-Gioco-dAzzardo.pdf", "Scheda italiana sul numero gratuito, sugli orari e sul servizio di orientamento. Le disponibilità dei centri territoriali possono cambiare."),
                            new GuideReference("Il banco vince sempre — Regione Emilia-Romagna", "https://salute.regione.emilia-romagna.it/dipendenze-patologiche/Ilbancovincesempre_RegioneER_web.pdf/%40%40download/file/Ilbancovincesempre_RegioneER_web.pdf", "Materiale italiano di prevenzione sulle perdite e sulle difficoltà dei familiari. Le indicazioni regionali sui servizi non valgono automaticamente in tutta Italia."),
                            new GuideReference("Gambling-related harms: identification, assessment and management — NICE NG248 (2025)", "https://www.nice.org.uk/guidance/ng248/resources/gamblingrelated-harms-identification-assessment-and-management-pdf-66143963317957", "Linea guida britannica sulle barriere di accesso al gioco, sul supporto ai familiari e sulla sicurezza dopo una perdita. I percorsi di cura sono locali."),
                            new GuideReference("Gambling — Organizzazione mondiale della sanità (2024)", "https://www.who.int/news-room/fact-sheets/detail/gambling", "Sintesi internazionale sui danni economici e relazionali anche sotto la soglia diagnostica. I dati globali non descrivono il singolo caso."))
            ),
            new InformationGuide(
                    "misofonia", "misofonia",
                    "Misofonia",
                    "Misofonia: quando suoni specifici provocano reazioni intense",
                    "Misofonia: suoni, reazioni e vita quotidiana | Spazio Test",
                    "Perché un suono anche lieve può suscitare rabbia o disgusto, come cambia la reazione con il contesto e quando chiedere sostegno.",
                    "A cena riesci a seguire la conversazione anche con la radio accesa. Poi qualcuno inizia a masticare vicino a te e, per quanto il rumore sia lieve, fai fatica a sentire altro. Questa guida non contiene questionario, punteggi o profili.",
                    List.of(
                            new GuideSection("Il suono", "Quando il volume spiega poco", List.of(
                                    "La misofonia è una ridotta tolleranza a suoni specifici. A suscitare una reazione intensa può essere il modo in cui un suono si ripete o il significato che assume per chi lo ascolta. Anche un rumore piano, come il clic di una penna, può diventare difficile da sopportare.",
                                    "Se a dare fastidio sono molti rumori diversi appena superano una certa intensità, vale la pena descrivere questo aspetto al medico. La sensibilità al volume e la reazione selettiva a un suono possono coesistere. Un esempio isolato non basta a distinguerle."), List.of()),
                            new GuideSection("La reazione", "Dal primo rumore al bisogno di allontanarsi", List.of(
                                    "Puoi provare irritazione, rabbia, ansia o disgusto e accorgerti che i muscoli si tendono. A volte l’attenzione resta agganciata al suono e cominci ad aspettare la prossima ripetizione. Può venirti voglia di interrompere il rumore o di uscire dalla stanza.",
                                    "In uno studio italiano i ricercatori hanno osservato come reagiva il corpo durante l’ascolto di alcuni suoni, confrontando 11 adulti con misofonia e 44 persone di controllo. Il campione era piccolo. Il battito accelerato, preso da solo, non permette di riconoscere la misofonia."), List.of()),
                            new GuideSection("Il contesto", "La stessa penna in due situazioni", List.of(
                                    "Può capitare che il clic della penna che tieni in mano ti lasci indifferente e che lo stesso gesto fatto da un collega ti renda difficile seguire la riunione. Possono contare chi produce il suono, il rapporto con quella persona e quanto senti di poter intervenire.",
                                    "Il collega potrebbe non accorgersi del gesto. Il fatto che la reazione cambi a seconda della persona non dimostra che ci sia un conflitto fra voi o che qualcuno ti stia provocando di proposito."), List.of()),
                            new GuideSection("Vita quotidiana", "Quanto cambia la giornata prima ancora del rumore", List.of(
                                    "Un conto è perdere il filo per qualche istante durante il pranzo. Un altro è cominciare a saltare la pausa con i colleghi per paura dei rumori e ritrovarsi esclusi dalle conversazioni a cui si teneva. Anche il tempo speso a organizzare la giornata per evitare un suono può pesare.",
                                    "Una ricerca britannica ha esaminato separatamente le emozioni suscitate dai suoni, i comportamenti di evitamento e le difficoltà nella vita quotidiana. Per raccontare la tua esperienza può essere più utile descrivere ciò a cui stai rinunciando che fare un lungo elenco di rumori."), List.of()),
                            new GuideSection("Sostegno", "Come parlarne senza attribuire colpe", List.of(
                                    "In un momento tranquillo puoi spiegare cosa succede e proporre un accordo concreto. Per esempio, «Quando sento il clic perdo il filo. Ti andrebbe di usare la penna con il cappuccio durante la riunione?». È una richiesta da discutere insieme, non una regola che tutti devono seguire.",
                                    "Se il disagio condiziona spesso lo studio, il lavoro o le relazioni, puoi parlarne con il medico di famiglia o con uno psicologo. Se i suoni provocano dolore o avverti cambiamenti dell’udito, riferiscilo al medico per valutare anche gli aspetti uditivi."), List.of())
                    ),
                    null,
                    "La guida segue il clic di una penna dalla propria mano a quella di un collega e mostra come descrivere la difficoltà a seguire una riunione senza attribuire intenzioni a chi produce il suono.",
                    List.of(
                            new GuideReference("Misophonia: Analysis of the neuroanatomic patterns at the basis of psychiatric symptoms and changes of the orthosympathetic/ parasympathetic balance — Frontiers in Neuroscience (2022)", "https://doi.org/10.3389/fnins.2022.827998", "Studio italiano su 11 adulti con misofonia e 44 controlli. Esamina le risposte corporee a suoni specifici. Il piccolo campione non permette di riconoscere il disturbo da una reazione fisica."),
                            new GuideReference("Misophonia in the UK: Prevalence and norms from the S-Five in a UK representative sample — Vitoratou e colleghi (2023)", "https://pubmed.ncbi.nlm.nih.gov/36947525/", "Studio britannico con questionari e colloqui su un sottogruppo. Distingue emozioni, evitamento e impatto sulle attività. Le stime britanniche non sono trasferite in Italia."),
                            new GuideReference("Consensus Definition of Misophonia: A Delphi Study — Swedo e colleghi (2022)", "https://pubmed.ncbi.nlm.nih.gov/35368272/", "Consenso internazionale sul ruolo della configurazione del suono, del significato e del contesto. La definizione condivisa non costituisce un criterio diagnostico individuale."))
            ),
            new InformationGuide(
                    "attacchi-panico-agorafobia", "attacchi-panico-agorafobia",
                    "Attacchi di panico e agorafobia",
                    "Attacchi di panico e agorafobia: cosa succede durante e dopo un episodio",
                    "Attacchi di panico e agorafobia: sintomi e aiuto | Spazio Test",
                    "Come distinguere un attacco di panico dalla paura che ritorni, capire perché si evitano alcuni luoghi e riconoscere quando serve assistenza urgente.",
                    "Sul bus il cuore accelera all’improvviso e senti un bisogno urgente di scendere. Il giorno dopo, già alla fermata, ti chiedi come farai se dovesse ricapitare. L’episodio e la paura di riviverlo sono due esperienze diverse. Questa guida non contiene questionario, punteggi o profili.",
                    List.of(
                            new GuideSection("Sicurezza", "Quando chiamare subito il 112", List.of(
                                    "Se hai dolore al petto, una grave difficoltà a respirare o una persona accanto a te perde conoscenza, chiama subito il 112 in Italia. Descrivi dove ti trovi e cosa sta succedendo. Segui le indicazioni dell’operatore.",
                                    "Palpitazioni e fiato corto possono comparire anche in altre condizioni. Se è la prima volta che avverti questi sintomi o se sono diversi dal solito, chiedi una valutazione medica tempestiva, anche se nel frattempo ti senti meglio. Aver già avuto attacchi di panico non esclude un problema fisico."), List.of()),
                            new GuideSection("Durante", "La paura cresce in pochi minuti", List.of(
                                    "Un attacco di panico è un’ondata improvvisa di paura o disagio intenso che raggiunge il picco in pochi minuti. Puoi sentire il cuore battere forte, tremare, sudare o avere la sensazione che quello che ti circonda sia irreale. A volte il pensiero dominante è di morire o perdere il controllo.",
                                    "Il picco e il ritorno alla calma possono avere tempi diversi. Se sei accanto a qualcuno che sta male, puoi dire «Sono qui con te» e chiedere di che cosa ha bisogno. Evita di assicurargli che si tratta soltanto di ansia quando la causa è incerta."), List.of()),
                            new GuideSection("Dopo", "La paura che succeda ancora", List.of(
                                    "Un singolo attacco può restare un episodio isolato. Per alcune persone, invece, anche quando il battito è tornato regolare inizia un periodo di attesa inquieta. Durante il tragitto possono controllare spesso il polso o cercare un posto vicino alla porta.",
                                    "Per valutare il disturbo di panico, il professionista considera se gli attacchi si ripetono in modo inatteso e se per almeno un mese persistono preoccupazioni per altri episodi o cambiamenti significativi nelle abitudini legati agli attacchi. Puoi chiedere aiuto anche prima di quel termine."), List.of()),
                            new GuideSection("Agorafobia", "Che cosa rende difficile prendere il bus", List.of(
                                    "Nell’agorafobia si temono più situazioni in cui sembra difficile allontanarsi o ricevere aiuto se ci si sente male. Può succedere in fila alla cassa, in una piazza aperta, in un cinema o uscendo di casa da soli. L’agorafobia può presentarsi anche senza un disturbo di panico.",
                                    "Immagina due tragitti della stessa durata. Su uno ci sono fermate frequenti, sull’altro un lungo tratto senza soste. Se a pesare è il pensiero di dover aspettare per scendere, anche un bus quasi vuoto può fare paura. Se invece temi soprattutto che gli altri ti vedano tremare e ti giudichino, il motivo del disagio può essere diverso. Le due paure possono coesistere."), List.of()),
                            new GuideSection("Sostegno", "Portare al colloquio un esempio concreto", List.of(
                                    "Se per evitare un altro episodio rinunci a lezioni, visite o incontri, parlane con il medico di famiglia. Puoi raccontare che cosa hai sentito, quanto è durato e quali percorsi hai cambiato da allora. È utile segnalare anche eventuali farmaci assunti e l’uso di sostanze stimolanti.",
                                    "Dopo la valutazione puoi discutere con un professionista le possibilità di cura. Tra queste c’è la terapia cognitivo-comportamentale, che può includere un lavoro graduale e concordato sulle situazioni evitate. Un obiettivo concreto potrebbe essere tornare a raggiungere un amico con i mezzi pubblici."), List.of())
                    ),
                    null,
                    "Il confronto tra due linee di autobus con fermate diverse mostra come la possibilità percepita di scendere possa cambiare la paura anche a parità di durata del viaggio e di affollamento.",
                    List.of(
                            new GuideReference("Domande frequenti — Regione Emilia-Romagna, Emergenza urgenza", "https://salute.regione.emilia-romagna.it/emergenzaurgenza/domande-frequenti", "Indicazioni italiane sulla presa in carico urgente del dolore toracico e della grave difficoltà respiratoria. Organizzazione regionale, non una diagnosi a distanza."),
                            new GuideReference("Generalised anxiety disorder and panic disorder in adults: management — NICE CG113 (2011, aggiornamento 2020)", "https://www.nice.org.uk/guidance/cg113/resources/generalised-anxiety-disorder-and-panic-disorder-in-adults-management-pdf-35109387756997", "Linea guida britannica per adulti, paragrafi 1.3.6 e 1.3.7 sulla valutazione in emergenza e sezione 1.3 sulle cure. I servizi locali possono differire."),
                            new GuideReference("Agoraphobia — NHS", "https://www.nhs.uk/mental-health/conditions/agoraphobia/", "Scheda sanitaria britannica sulle situazioni temute e sulla difficoltà percepita di uscire o trovare aiuto. Gli esempi non sono criteri sufficienti."),
                            new GuideReference("Panic Disorder: What You Need to Know — National Institute of Mental Health", "https://www.nimh.nih.gov/health/publications/panic-disorder-when-fear-overwhelms", "Sintesi istituzionale statunitense sui sintomi, sugli episodi inattesi e sulla paura successiva. Non permette di attribuire i sintomi fisici al panico."))
            ),
            new InformationGuide(
                    "lutto-dopo-una-perdita", "lutto-dopo-una-perdita",
                    "Lutto dopo una perdita",
                    "Lutto dopo una perdita: come può cambiare nel tempo e quando cercare sostegno",
                    "Lutto dopo una perdita: reazioni e sostegno | Spazio Test",
                    "Come convivere con la mancanza di una persona cara, affrontare le giornate difficili e capire quando chiedere aiuto.",
                    "Questa guida non contiene questionario, punteggi o profili. Dopo la morte di una persona cara puoi riuscire a sbrigare le pratiche più complicate e poi fermarti davanti a un gesto semplice, come preparare il caffè per due. La mancanza può farsi sentire proprio nelle abitudini che condividevate.",
                    List.of(
                            new GuideSection("Reazioni", "Quando il dolore torna a ondate", List.of(
                                    "Nei primi giorni puoi sentirti incredulo, triste, arrabbiato o come se le emozioni fossero lontane. Non c’è una sequenza di fasi che tutti devono attraversare. Anche la stessa persona può passare dal pianto a un momento di serenità in poche ore.",
                                    "Una canzone o la prima ricorrenza senza quella persona possono riaccendere la nostalgia dopo un periodo più tranquillo. Quel momento da solo dice poco su come stai affrontando la perdita. Puoi provare a ricordare anche come sono andate le giornate intorno a quella data."), List.of()),
                            new GuideSection("Quotidianità", "Riconoscere che cosa manca in un momento preciso", List.of(
                                    "Se la sera è il momento più difficile, prova a distinguere la mancanza della telefonata abituale dalla fatica di organizzare da solo la cena. Possono esserci entrambe. Per la prima potresti desiderare qualcuno con cui ricordare la persona, per la seconda un aiuto pratico.",
                                    "Puoi chiedere a un amico «Ti va di cenare con me giovedì?» oppure «Oggi vorrei raccontarti una cosa di lei». Se preferisci restare in silenzio, puoi chiedere compagnia anche senza raccontare la perdita. Chi offre aiuto può proporre un gesto preciso e lasciare spazio a un rifiuto."), List.of()),
                            new GuideSection("Contesto", "Modi diversi di mantenere un legame", List.of(
                                    "In alcune famiglie si raccontano spesso episodi della vita di chi è morto. In altre il ricordo passa attraverso un rito, una visita o una ricetta. Anche tra persone cresciute insieme possono esserci bisogni diversi di condivisione e riservatezza.",
                                    "Se una ricorrenza ti pesa, puoi decidere in anticipo a quale parte partecipare e con chi uscire prima, se ne avrai bisogno. Il modo in cui esprimi il dolore in pubblico non misura la profondità del legame."), List.of()),
                            new GuideSection("Lutto prolungato", "Che cosa valuta un professionista", List.of(
                                    "Quando la nostalgia intensa o i pensieri sulla persona morta occupano a lungo gran parte della giornata e rendono molto difficile riprendere la vita quotidiana, un professionista può valutare un disturbo da lutto prolungato. Considera il tempo trascorso, la persistenza del dolore e le consuetudini sociali, culturali e religiose della persona. Il calendario da solo non basta per una diagnosi.",
                                    "In uno studio italiano del 2025 su 1603 adulti in lutto, chi riferiva sintomi più intensi di lutto prolungato tendeva a riferire anche più sintomi depressivi. I partecipanti hanno compilato questionari online in un unico momento. Lo studio non stabilisce che cosa abbia causato il disagio né consente di prevedere il percorso di una persona."), List.of()),
                            new GuideSection("Sostegno", "Come iniziare a parlarne", List.of(
                                    "Puoi chiedere aiuto fin dai primi giorni. Se fai fatica a prenderti cura di te, ti senti isolato o il dolore ti sembra insostenibile, puoi rivolgerti al medico di famiglia o a uno psicologo. Puoi partire da un esempio concreto, come le notti passate sveglio o i pasti che fai fatica a preparare.",
                                    "Se pensi di farti del male, cerca subito il sostegno di una persona fidata e di un professionista. Se sei in pericolo immediato in Italia, chiama il 112 o vai al pronto soccorso."), List.of())
                    ),
                    null,
                    "La guida usa la cena e la telefonata serale per distinguere due bisogni che possono emergere nello stesso momento del lutto, la vicinanza di qualcuno e un aiuto pratico.",
                    List.of(
                            new GuideReference("Prevalence and correlates of prolonged grief disorder symptom severity in a large sample of Italian adults — Musetti e colleghi (2025)", "https://pubmed.ncbi.nlm.nih.gov/40744471/", "Studio trasversale su 1603 adulti italiani in lutto. Documenta associazioni con il disagio riferito, senza colloqui diagnostici o previsioni individuali."),
                            new GuideReference("Get help with grief after bereavement or loss — NHS", "https://www.nhs.uk/mental-health/feelings-symptoms-behaviours/feelings-and-symptoms/grief-bereavement-loss/", "Orientamento sanitario britannico sulla varietà delle reazioni e sui piccoli passi quotidiani. I percorsi di accesso locali sono diversi."),
                            new GuideReference("Diagnosis and classification of disorders specifically associated with stress: proposals for ICD-11 — World Psychiatry (2013)", "https://pmc.ncbi.nlm.nih.gov/articles/PMC3799241/", "Proposta di classificazione che chiarisce il ruolo del contesto culturale e del funzionamento. Documento storico, non una procedura di autodiagnosi."))
            ),
            new InformationGuide(
                    "triade-oscura", "triade-oscura",
                    "Triade oscura: narcisismo, machiavellismo e psicopatia",
                    "Triade oscura: cosa sono i tre tratti e quali sono i limiti della ricerca",
                    "Triade oscura: significato e limiti dei tre tratti | Spazio Test",
                    "Triade oscura: che cosa indicano narcisismo, machiavellismo e tratti psicopatici nella ricerca, come vengono studiati e perché non sono diagnosi di una persona.",
                    "La triade oscura è un modello di ricerca su tre tratti di personalità parzialmente sovrapposti: machiavellismo, narcisismo e tratti psicopatici. Le parole possono impressionare, ma non sono tre diagnosi né un modo affidabile per identificare una persona da pochi episodi. Questa guida spiega anche i limiti delle misure e delle conclusioni individuali.",
                    List.of(
                            new GuideSection("In breve", "Tre tratti di ricerca, non un tipo di persona", List.of(
                                    "Paulhus e Williams hanno proposto di studiare insieme machiavellismo, narcisismo subclinico e psicopatia subclinica in persone non selezionate per una diagnosi. Nel loro campione studentesco i tratti erano associati, ma non coincidevano. «Triade oscura» è il nome del modello, non una categoria clinica e neppure un'identità da attribuire a qualcuno.",
                                    "Le etichette della ricerca descrivono dimensioni misurate con strumenti specifici. Non dicono, da sole, che una persona farà del male, che abbia un disturbo di personalità o che le sue intenzioni siano note a chi la osserva."), List.of()),
                            new GuideSection("I tre tratti", "Che cosa indicano, senza ridurre una persona a un'etichetta", List.of(
                                    "Nel modello, machiavellismo riguarda soprattutto uno stile interpersonale strategico e strumentale; narcisismo riguarda aspetti dell'immagine di sé e della ricerca di riconoscimento, spesso nella forma grandiosa studiata dalle scale brevi; i tratti psicopatici riguardano caratteristiche come minore considerazione degli altri e disinibizione. Sono descrizioni dei costrutti studiati, non criteri per giudicare una persona dopo una conversazione.",
                                    "Il significato di «narcisismo» cambia anche secondo lo strumento: nello studio italiano due scale brevi convergevano meno su questo tratto che su machiavellismo e psicopatia. Neppure la stessa parola garantisce quindi che ricerche diverse stiano misurando esattamente la stessa cosa."), List.of()),
                            new GuideSection("Come si studia", "La misura conta quanto il nome", List.of(
                                    "Uno studio su 504 adulti italiani ha confrontato Short Dark Triad e Dirty Dozen: i risultati non erano pienamente intercambiabili. In 969 partecipanti tedeschi, una ricerca su una versione della Short Dark Triad ha trovato più adatto un modello con tre fattori separati rispetto ad alternative considerate. Sono risultati riferiti a quegli strumenti e campioni, non norme applicabili a tutti gli italiani.",
                                    "Una revisione critica segnala sovrapposizioni tra misure di machiavellismo e psicopatia, componenti interne ai tratti e l'uso frequente di questionari e campioni di convenienza. Perciò un numero unico sulla «triade oscura» perderebbe distinzioni importanti, e una risposta isolata non può sostenere un verdetto individuale."), List.of()),
                            new GuideSection("Nelle relazioni", "Guardare i fatti prima delle etichette", List.of(
                                    "Se un'interazione preoccupa, può essere più utile descrivere che cosa è accaduto, se si ripete, come vengono rispettati i confini e quale effetto ha su di te. La triade oscura non permette di leggere le intenzioni di un partner, spiegare ogni conflitto o stabilire a distanza se vi sia abuso. La guida sulle dinamiche narcisistiche nella coppia riguarda esperienze riferite nella relazione, non la misura di questi tratti nell'altra persona.",
                                    "Una persona può avere comportamenti dannosi senza corrispondere a un'etichetta, e un'etichetta non sostituisce l'osservazione dei comportamenti. Se ci sono minacce, coercizione, controllo o paura, vale la pena cercare supporto affidabile e proteggere la propria sicurezza senza attendere una classificazione psicologica."), List.of()),
                            new GuideSection("Orientarsi", "Domande sul contesto, non sull'identità dell'altro", List.of(
                                    "Si può partire da episodi concreti: che cosa è stato detto o fatto, che possibilità avevi di dissentire, che cosa è cambiato dopo un confronto? Considerare anche il contesto e la frequenza aiuta a non trasformare una singola impressione in una conclusione stabile su qualcuno. Queste domande sono spunti di riflessione, non una procedura validata per riconoscere i tratti.",
                                    "Se il tema riguarda te e crea disagio persistente, un professionista può aiutarti a esplorare comportamenti e relazioni nel loro insieme. Se riguarda la sicurezza in una relazione, puoi chiedere sostegno anche senza sapere come chiamare la personalità dell'altra persona."), List.of()),
                            new GuideSection("Limiti", "Che cosa questa guida non può stabilire", List.of(
                                    "Lo studio fondativo coinvolgeva studenti canadesi; quello tedesco una specifica versione di scala; quello italiano confrontava due strumenti brevi in adulti di comunità. I risultati non forniscono diagnosi, soglie per il pubblico italiano, previsioni della condotta individuale o prove della causa di un comportamento. La critica metodologica non rende inutili i costrutti, ma chiede cautela nel trasferirli fuori dai campioni e dalle misure studiate.",
                                    "Questa guida non contiene questionario, punteggi o profili. Non identifica persone «oscure», non distingue da sola difficoltà relazionali e disturbi clinici e non sostituisce una valutazione professionale. Il bisogno di aiuto o protezione non dipende dal livello ipotizzato di nessuno dei tre tratti."), List.of())
                    ),
                    null,
                    "Questa guida distingue il modello di ricerca dalle diagnosi, confronta ciò che gli studi italiani ed europei mostrano sulle misure e riporta l'attenzione dai nomi dei tratti ai comportamenti osservabili e ai loro effetti.",
                    List.of(
                            new GuideReference("Unveiling the dark: Exploring the nomological consistency of the Short Dark Triad and Dirty Dozen scales — Tommasi, Lauriola e Saggino", "https://www.psycharchives.org/en/item/67e3c14c-1154-4c69-80d2-4898970a676b", "Studio italiano peer-reviewed del 2025 su 504 adulti: confronto fra due scale, minore convergenza sul narcisismo e limiti della loro intercambiabilità; non valida questa guida come misura."),
                            new GuideReference("Validation of the Short Dark Triad in a German Sample — Wehner e colleghi", "https://doi.org/10.1027/1015-5759/a000617", "Studio tedesco del 2021 su 969 persone: confronto di modelli che sostiene tre fattori per lo strumento esaminato; non stabilisce norme universali o italiane."),
                            new GuideReference("The Dark Triad of personality: Narcissism, Machiavellianism, and psychopathy — Paulhus e Williams", "https://doi.org/10.1016/S0092-6566(02)00505-6", "Studio fondativo del 2002 su 245 studenti: definisce i tre costrutti subclinici e ne documenta sovrapposizione senza equivalenza; il campione non rappresenta gli adulti italiani."),
                            new GuideReference("A Critical Appraisal of the Dark-Triad Literature and Suggestions for Moving Forward — Miller e colleghi", "https://www.psychologicalscience.org/journals/current-directions/0963721419838233/", "Revisione critica del 2019 su multidimensionalità, sovrapposizione delle misure e limiti di campionamento e metodo; non diagnostica né predice il singolo caso."))
            ),
            new InformationGuide(
                    "autoefficacia-percepita", "autoefficacia-percepita",
                    "Autoefficacia percepita",
                    "Autoefficacia percepita: sentirsi in grado di agire",
                    "Autoefficacia percepita: significato e limiti | Spazio Test",
                    "Che cosa significa autoefficacia percepita, come si distingue da autostima e competenza e come leggere un questionario informativo senza considerarlo una previsione.",
                    "L'autoefficacia percepita riguarda la convinzione di poter compiere azioni specifiche davanti a richieste concrete. Può cambiare tra situazioni e nel tempo: non è una misura del valore personale né una garanzia di riuscita.",
                    List.of(
                            new GuideSection("In breve", "Sentirsi in grado non è avere già dimostrato", List.of(
                                    "Nella teoria di Bandura, l'autoefficacia riguarda ciò che una persona ritiene di poter fare rispetto a compiti e impedimenti. La convinzione è diversa sia dall'intenzione di agire sia dal risultato atteso: sentirsi pronti non garantisce un esito e un'incertezza non prova incapacità.",
                                    "La domanda utile non è «quanto valgo?», ma «in quale azione, davanti a quale richiesta, mi sento in grado di procedere oggi?». Tempo, informazioni, salute e sostegno disponibile possono cambiare la risposta."), List.of()),
                            new GuideSection("Ricerca", "Esistono scale studiate, ma non sono questo questionario", List.of(
                                    "Uno studio italiano del 2025 ha esaminato la New General Self-Efficacy Scale in 811 adulti reclutati online e ne ha sostenuto una struttura unidimensionale nel campione. Uno studio precedente ha confrontato la General Self-Efficacy Scale in Germania, Polonia e Corea del Sud. Sono strumenti diversi dalle dodici domande originali di Spazio Test.",
                                    "I campioni online e quelli di Paesi diversi non offrono automaticamente norme per tutti gli adulti italiani. Le proprietà psicometriche e le associazioni osservate per quelle scale non si trasferiscono al questionario collegato."), List.of()),
                            new GuideSection("Distinzioni", "Auto-efficacia, autostima e resilienza", List.of(
                                    "L'autostima riguarda una valutazione di sé; l'autoefficacia, una convinzione su azioni possibili. La resilienza descrive processi di adattamento quando una difficoltà è vissuta: non coincide con la fiducia espressa prima di agire. Neppure motivazione e ottimismo sono la stessa cosa: desiderare un obiettivo o sperare in un esito favorevole non dice quanto ci si sente capaci di compiere un passo preciso.",
                                    "Una persona può sentirsi capace di organizzare un'attività e avere comunque bisogno di aiuto o incontrare un ostacolo non controllabile. Il contesto non è un dettaglio da sottrarre al risultato."), List.of()),
                            new GuideSection("Tre lenti", "Avvio, adattamento e continuità", List.of(
                                    "Il questionario invita a pensare a compiti concreti della vita attuale. Chiede quanto è vera la convinzione di poter preparare un'azione, rivedere una strada davanti a un ostacolo o riprendere dopo un'interruzione. Non chiede quante volte queste azioni siano state realmente svolte.",
                                    "Le tre aree sono lenti editoriali per leggere risposte differenti, non sottoscale validate. La NGSES italiana è stata studiata come misura unidimensionale: non fornisce una prova che avvio, adattamento e continuità siano fattori separati nell'app."), List.of()),
                            new GuideSection("Orientarsi", "Scegliere un compito e una condizione reale", List.of(
                                    "Se una risposta ti sorprende, puoi chiederti quale compito avevi in mente e quale ostacolo sembrava più rilevante. Un passo più piccolo, informazioni migliori o una persona di supporto possono cambiare la situazione; sono possibilità pratiche, non interventi clinici dimostrati da questo questionario.",
                                    "Se la sfiducia in te stesso/a si accompagna a sofferenza persistente o interferisce con la vita quotidiana, puoi discuterne con un professionista. Non serve una soglia del test per chiedere aiuto."), List.of()),
                            new GuideSection("Limiti", "Una fotografia delle risposte, non una previsione", List.of(
                                    "Le dodici domande sono originali e non validate. Le soglie e i profili sono editoriali; le barre non sono percentuali di capacità, percentili o stime di successo. Piccole differenze fra aree non definiscono una classifica delle tue abilità e non autorizzano confronti con la popolazione.",
                                    "Una risposta bassa non dimostra incompetenza; una risposta alta non certifica prestazione futura. Condizioni materiali, discriminazione, disabilità e opportunità possono limitare ciò che è possibile indipendentemente dalla convinzione personale. In un pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale informativo di dodici affermazioni: le tre aree e le soglie sono editoriali, non misure validate di capacità o successo futuro.",
                    "Questa guida separa convinzione di poter agire, competenza osservata e condizioni concrete, mostrando perché i risultati delle scale italiane ed europee non si trasferiscono al questionario originale.",
                    List.of(
                            new GuideReference("The Italian Version of the New General Self-Efficacy Scale — Rossi e colleghi", "https://doi.org/10.3390/jcm14061988", "Validazione italiana del 2025 su 811 adulti reclutati online: struttura dello strumento esistente, non delle tre aree o degli item originali dell'app."),
                            new GuideReference("The General Self-Efficacy Scale: Multicultural Validation Studies — Luszczynska, Scholz e Schwarzer", "https://doi.org/10.3200/JRLP.139.5.439-457", "Studio comparativo del 2005 con campioni tedeschi, polacchi e sudcoreani; associazioni e misura non forniscono norme italiane per l'app."),
                            new GuideReference("Guide for Constructing Self-Efficacy Scales — Bandura", "https://www.emerald.com/books/edited-volume/18068/chapter-abstract/101339715/Guide-for-Constructing-Self-Efficacy-Scales", "Capitolo metodologico del 2006 usato per distinguere capacità percepita, intenzione, autostima ed esiti e per legare le frasi a compiti e ostacoli."),
                            new GuideReference("Italian Adaptation of the General Self-Efficacy Scale — Sibilia, Schwarzer e Jerusalem", "https://userpage.fu-berlin.de/~health/italian.htm", "Pagina degli autori dell'adattamento italiano storico, distinta dalla NGSES e dal questionario originale; nessun item è riprodotto."))
            ),
            new InformationGuide(
                    "speranza-obiettivi", "speranza-obiettivi",
                    "Speranza orientata agli obiettivi",
                    "Speranza orientata agli obiettivi: percorsi e slancio",
                    "Speranza orientata agli obiettivi: percorsi e slancio | Spazio Test",
                    "Che cosa significa speranza orientata agli obiettivi, come distinguerla da ottimismo e autoefficacia e come leggere un questionario informativo.",
                    "La speranza orientata agli obiettivi riguarda le strade che una persona intravede e lo slancio che sente nel percorrerle. Non promette risultati e non esaurisce ogni significato della parola speranza.",
                    List.of(
                            new GuideSection("In breve", "Un obiettivo, strade possibili e slancio", List.of(
                                    "La teoria di Snyder descrive la speranza rivolta agli obiettivi attraverso due aspetti collegati: la possibilità percepita di trovare percorsi e la spinta a seguirli. Si tratta di una definizione specifica, non dell'unico modo di intendere la speranza.",
                                    "Un obiettivo può essere importante e allo stesso tempo difficile da raggiungere. Condizioni materiali, salute, sicurezza, opportunità e aiuti disponibili incidono sulle strade praticabili: una difficoltà reale non è prova di poca volontà."), List.of()),
                            new GuideSection("Distinzioni", "Speranza, ottimismo e autoefficacia", List.of(
                                    "L'ottimismo riguarda più ampiamente le aspettative sugli esiti futuri. L'autoefficacia percepita riguarda il sentirsi in grado di compiere azioni. Nel modello di Snyder la speranza mette insieme percorsi immaginati e slancio verso un obiettivo: questi concetti si possono sovrapporre, ma non sono equivalenti.",
                                    "Sentire slancio non obbliga ad agire e immaginare un percorso non dimostra che sia disponibile. Cambiare o abbandonare un obiettivo in condizioni sfavorevoli può essere una scelta sensata, non un difetto personale."), List.of()),
                            new GuideSection("Ricerca italiana", "Misure diverse, campioni diversi", List.of(
                                    "Uno studio italiano ha usato la Adult Hope Scale in 185 adulti con disturbo da uso di sostanze e 185 senza; le associazioni con la soddisfazione di vita sono risultati di gruppo in un contesto specifico. Non prevedono ciò che accadrà alla singola persona.",
                                    "Una validazione italiana del 2026 ha studiato la Perceived Hope Scale in due campioni di giovani adulti tra 18 e 30 anni. Quella scala usa una concezione più generale e un fattore unico: non convalida le due aree di questo questionario originale."), List.of()),
                            new GuideSection("Altre prospettive", "La speranza non ha una sola definizione", List.of(
                                    "Una revisione sistematica europea ha trovato definizioni diverse della speranza tra discipline. Alcune includono fiducia, relazioni, emozioni o significati oltre alla pianificazione di obiettivi. Qui esploriamo soltanto la prospettiva dei percorsi e dello slancio verso un obiettivo personale.",
                                    "La scelta di un obiettivo concreto aiuta a rispondere con un riferimento comune, ma restringe l'interpretazione. Le risposte potrebbero cambiare scegliendo un altro obiettivo o in un altro momento."), List.of()),
                            new GuideSection("Leggere le risposte", "Le due aree restano descrittive", List.of(
                                    "Il questionario chiede quanto dodici frasi originali siano vere per te adesso, pensando sempre allo stesso obiettivo. Sei frasi riguardano i percorsi e sei lo slancio. Le aree, le soglie e i profili sono scelte editoriali, non sottoscale validate.",
                                    "Una barra più alta non è una percentuale di speranza, una previsione di successo o una classifica delle tue capacità. Puoi chiederti quale passo o condizione avevi in mente quando hai risposto e quali risorse concrete sono disponibili."), List.of()),
                            new GuideSection("Supporto e limiti", "Quando fermarsi o chiedere aiuto", List.of(
                                    "Se non hai un obiettivo pertinente, puoi interrompere il questionario. Se un obiettivo non è più sicuro o realistico, rivederlo non richiede alcun permesso del test. Una risposta bassa non equivale a una diagnosi o a una misura di disperazione clinica.",
                                    "Se sentimenti di vuoto o sfiducia persistono o interferiscono con la vita quotidiana, puoi parlarne con un professionista. Il questionario non valuta il pericolo immediato; se sei in pericolo in Italia chiama il 112."), List.of())
                    ),
                    "Questionario informativo originale su percorsi e slancio verso un solo obiettivo: non validato, senza norme o previsioni individuali.",
                    "Questa guida delimita la speranza orientata agli obiettivi rispetto ad altre definizioni e chiarisce perché evidenze italiane su scale diverse non validano i dodici item dell'app.",
                    List.of(
                            new GuideReference("The will and the ways — Snyder e colleghi", "https://pubmed.ncbi.nlm.nih.gov/2037968/", "Studio fondativo del 1991 su agency e pathways; non fornisce item, norme o soglie al questionario originale dell'app."),
                            new GuideReference("Career Adaptability, Hope, and Life Satisfaction — Di Maggio e colleghi", "https://doi.org/10.1007/s10902-021-00405-1", "Studio italiano del 2021 su due gruppi da 185 adulti, uno con disturbo da uso di sostanze; associazioni di gruppo e campioni specifici."),
                            new GuideReference("Towards a new conceptualization of hope in Italy — Regnoli e colleghi", "https://doi.org/10.1007/s12144-025-08801-z", "Validazione italiana del 2026 della PHS su 200 e 405 giovani adulti: costrutto e struttura diversi dal questionario dell'app."),
                            new GuideReference("Characterizing Hope — Pleeging, van Exel e Burger", "https://doi.org/10.1007/s11482-021-09967-x", "Revisione sistematica concettuale del 2021 che documenta definizioni diverse della speranza; non valida punteggi individuali."))
            ),
            new InformationGuide(
                    "ottimismo", "ottimismo",
                    "Ottimismo",
                    "Ottimismo: aspettative favorevoli e sfavorevoli sul futuro",
                    "Ottimismo: aspettative sul futuro | Spazio Test",
                    "Che cos'è l'ottimismo disposizionale, perché aspettative favorevoli e sfavorevoli possono coesistere e come leggere il questionario informativo.",
                    "Pensare al futuro può includere possibilità desiderate e difficoltà temute. L'ottimismo riguarda le aspettative sugli esiti, non l'obbligo di sentirsi positivi.",
                    List.of(
                            new GuideSection("In breve", "Che cosa si intende per ottimismo", List.of(
                                    "Nella ricerca sull'ottimismo disposizionale contano le aspettative generalizzate sugli esiti futuri. Avere aspettative favorevoli non significa prevedere correttamente gli eventi né controllarli.",
                                    "Le aspettative possono cambiare con salute, risorse economiche, sicurezza e opportunità. Riconoscere un ostacolo concreto non è una carenza personale e non obbliga a pensare positivo."), List.of()),
                            new GuideSection("Due direzioni", "Ottimismo e pessimismo possono coesistere", List.of(
                                    "La struttura della Life Orientation Test-Revised è dibattuta: alcuni studi trattano ottimismo e pessimismo come estremi di un continuum, altri trovano due fattori. Uno studio italiano del 2024 su universitari ha sostenuto la seconda lettura, che resta specifica di quello strumento e campione.",
                                    "Per questo il nostro questionario mostra separatamente aspettative favorevoli e sfavorevoli. Puoi immaginare opportunità in un ambito e difficoltà in un altro. Le due barre non si sottraggono per ottenere un punteggio unico."), List.of()),
                            new GuideSection("Ricerca italiana ed europea", "Evidenze su strumenti esistenti", List.of(
                                    "Uno studio su 2.862 adulti italiani ha analizzato le proprietà degli item della LOT-R e possibili differenze di funzionamento per età e genere. Uno studio in una popolazione tedesca ha sostenuto la lettura separata delle due direzioni.",
                                    "Questi lavori riguardano la LOT-R, non le dieci frasi originali di Spazio Test. Campioni, lingua, item e scopi differiscono: non possiamo trasferire norme, affidabilità o interpretazioni individuali."), List.of()),
                            new GuideSection("Distinzioni", "Ottimismo non è speranza o autoefficacia", List.of(
                                    "La speranza orientata agli obiettivi riguarda strade possibili e slancio verso un obiettivo scelto. L'autoefficacia percepita riguarda il sentirsi in grado di compiere azioni. L'ottimismo qui riguarda le aspettative più generali sugli esiti futuri.",
                                    "Una persona può sentirsi capace di agire e aspettarsi comunque ostacoli esterni. Nessuno di questi concetti attribuisce colpa per condizioni sfavorevoli."), List.of()),
                            new GuideSection("Leggere le risposte", "Due aree senza una previsione", List.of(
                                    "Le dieci frasi chiedono quanto siano vere per te dalla situazione attuale. Cinque riguardano esiti favorevoli e cinque esiti sfavorevoli. Le soglie e i profili sono scelte editoriali, non una misura validata.",
                                    "Un profilo con entrambe le aree alte descrive coesistenza, non molto ottimismo. Una barra non è una percentuale della persona o la probabilità di un evento. Chiediti quali situazioni concrete avevi in mente quando hai risposto."), List.of()),
                            new GuideSection("Supporto e limiti", "Quando cercare un confronto", List.of(
                                    "Aspettative sfavorevoli non equivalgono a un disturbo e aspettative favorevoli non garantiscono benessere. Se i pensieri sul futuro causano sofferenza persistente o interferiscono con la vita quotidiana, puoi parlarne con un professionista.",
                                    "Il questionario non valuta urgenze o sicurezza personale. In caso di pericolo immediato in Italia chiama il 112. Non serve una soglia del test per chiedere aiuto."), List.of())
                    ),
                    "Questionario originale informativo su aspettative favorevoli e sfavorevoli: non validato, senza punteggio unico, norme o previsioni.",
                    "Questa guida spiega la scelta di mostrare due direzioni dell'aspettativa e separa i risultati dell'app dalle evidenze italiane ed europee sulla LOT-R.",
                    List.of(
                            new GuideReference("Bidimensional Life Orientation Test-Revised — Tommasi e Sartori", "https://doi.org/10.14605/CS1722402", "Studio italiano del 2024 su 161 universitari a sostegno di due fattori nella LOT-R; campione specifico e strumento diverso dall'app."),
                            new GuideReference("LOT-R item response analysis — Steca e colleghi", "https://pubmed.ncbi.nlm.nih.gov/25078402/", "Studio del 2015 su 2.862 adulti italiani e funzionamento degli item della LOT-R; non valida gli item originali."),
                            new GuideReference("Psychometric properties and population-based norms of the LOT-R — Glaesmer e colleghi", "https://pubmed.ncbi.nlm.nih.gov/22106985/", "Studio tedesco di popolazione che sostiene la bidimensionalità della LOT-R; le sue norme non sono trasferibili."),
                            new GuideReference("Distinguishing optimism from neuroticism (and trait anxiety, self-mastery, and self-esteem): a reevaluation of the Life Orientation Test — Scheier, Carver e Bridges", "https://pubmed.ncbi.nlm.nih.gov/7815302/", "Studio fondativo del 1994 sulla revisione della LOT e le aspettative generalizzate; nessun item o punteggio è copiato."))
            ),
            new InformationGuide(
                    "gratitudine", "gratitudine",
                    "Gratitudine",
                    "Gratitudine: riconoscere contributi e apprezzare la propria esperienza",
                    "Gratitudine: contributi e aspetti della vita | Spazio Test",
                    "Che cosa si intende per gratitudine, quali forme di riconoscimento sono state studiate e come leggere un questionario informativo senza giudizi morali.",
                    "La gratitudine può riguardare un contributo ricevuto da qualcuno o il valore attribuito a un aspetto della propria esperienza. Non è un obbligo verso gli altri né un requisito per stare bene.",
                    List.of(
                            new GuideSection("In breve", "Riconoscere ciò che ha valore", List.of(
                                    "La ricerca ha descritto la gratitudine come riconoscimento e risposta emotiva a un beneficio ricevuto, spesso da altre persone. Altri modelli includono l'apprezzamento di aspetti semplici della vita. Le definizioni e gli strumenti non coincidono del tutto.",
                                    "Notare un contributo o una risorsa non cancella ostacoli, perdite o ingiustizie. Nessuno è tenuto a ringraziare una persona che ha fatto del male, né a trovare qualcosa di positivo in una situazione dannosa."), List.of()),
                            new GuideSection("Modelli diversi", "Una misura generale e una multidimensionale", List.of(
                                    "La GQ-6 descrive una disposizione generale alla gratitudine. La GRAT distingue apprezzamento degli altri, apprezzamento semplice e senso di abbondanza. Il nostro questionario originale esplora solo i primi due temi in modo editoriale e non è una forma breve di nessuna delle due scale.",
                                    "Il riconoscimento di un aiuto dipende anche dall'averlo ricevuto. L'apprezzamento di una risorsa può dipendere dalle opportunità effettivamente disponibili. Le due aree non autorizzano a classificare le persone come grate o ingrate."), List.of()),
                            new GuideSection("Ricerca italiana ed europea", "Che cosa mostrano gli studi sulle scale esistenti", List.of(
                                    "Due studi italiani della GQ-6 hanno esaminato una struttura unidimensionale: uno in 204 adulti reclutati online e uno in 321 adulti della Toscana. Uno studio italiano della GRAT ha esaminato tre dimensioni in 319 adulti. Questi campioni non rappresentano automaticamente tutti gli adulti italiani.",
                                    "Un confronto in adulti di lingua neerlandese ha valutato la GQ-6 e la SGRAT. Le proprietà psicometriche di queste scale, in quelle lingue e popolazioni, non si trasferiscono alle dieci frasi originali di Spazio Test."), List.of()),
                            new GuideSection("Distinzioni", "Gratitudine, piacere e soddisfazione", List.of(
                                    "Apprezzare un aspetto della propria vita non equivale a prolungare un momento piacevole: quest'ultimo è più vicino al savoring. La soddisfazione di vita riguarda una valutazione più ampia della propria esistenza. Provare riconoscenza per un aiuto è ancora diverso dal giudicare complessivamente la relazione con chi lo ha offerto.",
                                    "Le risposte possono variare durante lutti, malattie, precarietà o periodi con poche occasioni di supporto. Una frequenza contenuta non dimostra un tratto stabile o una mancanza di sensibilità."), List.of()),
                            new GuideSection("Leggere le risposte", "Due aree e limiti del questionario", List.of(
                                    "Dieci frasi originali chiedono la frequenza negli ultimi tre mesi: cinque sui contributi altrui e cinque su aspetti della propria esperienza. Le soglie, le barre e i quattro profili sono editoriali; non esiste un totale visibile o una norma per questo strumento.",
                                    "Osserva se avevi davvero occasioni pertinenti per rispondere alle frasi. Differenze piccole fra barre non sono una classifica. Puoi interrompere se le domande non descrivono la tua situazione; non devi cambiare il modo in cui ti senti per ottenere un risultato diverso."), List.of()),
                            new GuideSection("Supporto", "Quando chiedere un confronto", List.of(
                                    "La gratitudine può coesistere con sofferenza e la sua assenza nelle risposte non è una diagnosi. Se il disagio persiste o interferisce con la vita quotidiana, puoi parlarne con un professionista senza attendere alcuna soglia del questionario.",
                                    "Questo strumento non valuta urgenze o sicurezza personale. In caso di pericolo immediato in Italia chiama il 112. Le indicazioni di supporto valgono per qualunque profilo."), List.of())
                    ),
                    "Questionario originale di dieci frasi su contributi altrui e aspetti della propria vita: non validato, senza norme o giudizi morali.",
                    "Questa guida mette a confronto definizioni diverse della gratitudine e chiarisce come opportunità reali e contesto limitino l'interpretazione delle risposte.",
                    List.of(
                            new GuideReference("Gratitude Resentment and Appreciation Test: Primo contributo alla validazione della versione italiana — Di Fabio", "https://doi.org/10.14605/CS921617", "Studio italiano del 2016 su 319 adulti e tre dimensioni della GRAT; non valida le due aree originali dell'app."),
                            new GuideReference("Gratitude Questionnaire-6: Proprietà psicometriche della versione italiana — Di Fabio", "https://doi.org/10.14605/CS1522206", "Studio del 2022 su 321 adulti della Toscana e struttura unidimensionale GQ-6; campione regionale e strumento diverso."),
                            new GuideReference("Italian translation and validation of the Gratitude Questionnaire (GQ-6) — Caputo", "https://doi.org/10.5502/ijw.v6i2.492", "Studio del 2016 su 204 adulti italiani reclutati online; non trasferisce struttura o punteggi alle frasi dell'app."),
                            new GuideReference("Measuring Gratitude: A Comparative Validation of the Dutch GQ6 and SGRAT — Jans-Beken e colleghi", "https://doi.org/10.5334/pb.bd", "Confronto del 2015 in adulti di lingua neerlandese fra due scale esistenti; nessuna norma italiana per l'app."),
                            new GuideReference("The grateful disposition: a conceptual and empirical topography — McCullough, Emmons e Tsang", "https://pubmed.ncbi.nlm.nih.gov/11811629/", "Studio fondativo del 2002 sulla disposizione alla gratitudine e la GQ-6; nessun item o cut-off è copiato."))
            ),
            new InformationGuide(
                    "assaporare-momenti-positivi", "assaporare-momenti-positivi",
                    "Assaporare i momenti positivi",
                    "Savoring: anticipare, vivere e ricordare esperienze piacevoli",
                    "Savoring e momenti positivi | Spazio Test",
                    "Che cosa significa assaporare un'esperienza piacevole e come leggere un questionario informativo sulle tre prospettive temporali.",
                    "Il savoring riguarda l'attenzione rivolta a un'esperienza piacevole prima, durante o dopo il suo verificarsi. Non è un obbligo di sentirsi bene.",
                    List.of(
                            new GuideSection("In breve", "Tre modi di soffermarsi sul piacevole", List.of(
                                    "Si può provare piacere nell'attesa di un'occasione concreta, prestare attenzione a un'esperienza positiva mentre accade e richiamarne il ricordo. Le tre forme sono distinte nella ricerca sul savoring, ma non devono comparire con la stessa frequenza in ogni persona.",
                                    "Le occasioni piacevoli non sono distribuite in modo uguale. Salute, perdite, stress e condizioni materiali possono ridurle; non è necessario trovare aspetti positivi in esperienze dolorose."), List.of()),
                            new GuideSection("Modelli e misure", "Convinzioni e vissuti non sono la stessa cosa", List.of(
                                    "La Savoring Beliefs Inventory studia le convinzioni sulla propria capacità di trarre piacere dall'anticipazione, dal momento e dal ricordo. Il questionario originale di Spazio Test chiede invece con quale frequenza la persona riferisce esperienze concrete negli ultimi tre mesi.",
                                    "Le nostre tre aree sono una scelta editoriale ispirata al modello temporale: non copiano gli item SBI, non ne riproducono punteggi e non hanno una struttura fattoriale dimostrata."), List.of()),
                            new GuideSection("Ricerca italiana ed europea", "Evidenze pertinenti e limiti", List.of(
                                    "Uno studio italiano del 2023 ha valutato preliminarmente un intervento online sul savoring in giovani adulti durante la pandemia. Gli autori segnalano campionamento di convenienza, controllo passivo e misure allora non validate in italiano; il risultato non si estende automaticamente alla popolazione adulta generale.",
                                    "Un preprint del 2026 su 553 giovani italiani di 17–31 anni propone un adattamento della SBI, ma non è ancora una validazione peer-reviewed. Uno studio francofono su 335 partecipanti ha trovato sostegno per i tre orientamenti temporali della SBI; il campione era soprattutto giovane e femminile. Nessuno dei due studi valida le frasi di questa pagina."), List.of()),
                            new GuideSection("Distinzioni", "Savoring, gratitudine e soddisfazione", List.of(
                                    "La gratitudine può riguardare il riconoscimento di un beneficio o di un contributo altrui. Il savoring riguarda l'attenzione al vissuto piacevole, anche quando non è legato a un aiuto ricevuto. La soddisfazione di vita è una valutazione più ampia della propria esperienza.",
                                    "Si può apprezzare un momento e avere comunque problemi importanti, oppure ricordare un'esperienza gradevole senza giudicare positivo un intero periodo della vita."), List.of()),
                            new GuideSection("Leggere le risposte", "Tre aree descrittive, nessuna norma", List.of(
                                    "Dodici frasi originali chiedono la frequenza riferita negli ultimi tre mesi: quattro per l'anticipazione, quattro per il momento e quattro per il ricordo. I profili e le barre sono scelte editoriali; non misurano abilità, percentili o benessere.",
                                    "Una frequenza bassa può riflettere poche occasioni reali. Differenze piccole fra barre non stabiliscono quale forma ti caratterizzi. Puoi decidere di non completare il questionario se le occasioni descritte non sono state disponibili."), List.of()),
                            new GuideSection("Supporto", "Quando cercare un confronto", List.of(
                                    "Se la difficoltà a provare piacere persiste o interferisce con la vita quotidiana, puoi parlarne con un professionista qualificato. Il questionario non distingue le possibili cause e non sostituisce una valutazione.",
                                    "Le indicazioni di supporto valgono per ogni profilo. In caso di pericolo immediato in Italia chiama il 112; non serve attendere alcuna soglia del questionario."), List.of())
                    ),
                    "Questionario informativo originale di dodici frasi sul savoring; non validato e senza norme.",
                    "Questa guida distingue esperienze riferite e convinzioni di capacità, mostrando anche i limiti delle evidenze italiane ed europee.",
                    List.of(
                            new GuideReference("Savoring life during pandemic: an online intervention to promote well-being in emerging adults — Villani e colleghi", "https://doi.org/10.1186/s40359-023-01225-z", "Studio italiano preliminare del 2023 su giovani adulti durante la pandemia; misure allora non validate in italiano e generalizzabilità limitata."),
                            new GuideReference("Validation of an Italian Version of the Savoring Beliefs Inventory — Pancini e colleghi", "https://doi.org/10.21203/rs.3.rs-8871514/v1", "Preprint italiano del 2026 su 553 giovani di 17–31 anni: non peer-reviewed e relativo a convinzioni, non agli item originali dell'app."),
                            new GuideReference("Confirmatory Factor Analysis of the French Version of the Savoring Beliefs Inventory — Golay e colleghi", "https://doi.org/10.3389/fpsyg.2018.00181", "Studio francofono del 2018 su 335 partecipanti, prevalentemente giovani donne; sostiene tre orientamenti della SBI, non le aree originali dell'app."),
                            new GuideReference("Savoring Beliefs Inventory: A scale for measuring beliefs about savouring — Bryant", "https://doi.org/10.1080/0963823031000103489", "Studio fondativo del 2003 sulla SBI e sulle tre prospettive temporali; nessun item o punteggio è trasferito."))
            ),
            new InformationGuide(
                    "significato-vita", "significato-vita",
                    "Significato nella vita",
                    "Significato nella vita: ciò che sentiamo e ciò che cerchiamo",
                    "Significato nella vita: presenza e ricerca | Spazio Test",
                    "Una guida alla presenza percepita e alla ricerca di significato, con i limiti del questionario informativo e delle fonti scientifiche.",
                    "Riconoscere aspetti significativi della propria vita e interrogarsi su nuove direzioni sono esperienze distinte. La ricerca non è necessariamente un segno di mancanza.",
                    List.of(
                            new GuideSection("In breve", "Presenza e ricerca", List.of(
                                    "La presenza di significato riguarda il modo in cui una persona percepisce coerenza, direzione o valore nella propria vita. La ricerca riguarda domande e tentativi di capire meglio ciò che conta. Si possono vivere entrambe, una sola o nessuna in un dato periodo.",
                                    "Non esiste un unico significato corretto da trovare. Cultura, relazioni, transizioni e opportunità reali influenzano quali domande si pongono e quali possibilità si possono esplorare."), List.of()),
                            new GuideSection("Modelli e misure", "Due dimensioni, altri modi di definire il significato", List.of(
                                    "La Meaning in Life Questionnaire distingue presenza e ricerca come dimensioni separate. Una cornice teorica più ampia distingue coerenza delle esperienze, direzione e percezione di valore: sono temi utili a descrivere la presenza, non tre punteggi del questionario di Spazio Test.",
                                    "Le dodici frasi dell'app sono originali. Non riproducono la MLQ, non ne usano le norme e non permettono di stabilire se la propria vita abbia oggettivamente un senso."), List.of()),
                            new GuideSection("Ricerca italiana ed europea", "Che cosa si può trasferire e che cosa no", List.of(
                                    "Uno studio su 464 adulti italiani di 20–60 anni ha sostenuto la struttura a due fattori della MLQ. Si tratta di una scala diversa, studiata in un campione specifico: le sue proprietà non validano i nostri item o le nostre soglie.",
                                    "Un'analisi della MLQ in 3.867 adulti di 17 Paesi, inclusa l'Italia, ha trovato maggiore variabilità nel funzionamento della dimensione ricerca. I campioni locali non erano rappresentativi. Per questo evitiamo confronti fra persone o culture e non trattiamo la ricerca come deficit."), List.of()),
                            new GuideSection("Distinzioni", "Significato, soddisfazione, speranza e conoscenza di sé", List.of(
                                    "La soddisfazione di vita è una valutazione generale di come vanno le cose. La speranza orientata agli obiettivi riguarda percorsi e slancio verso mete concrete. L'autoriflessione riguarda l'osservazione di sé. Nessuno di questi concetti coincide automaticamente con il significato attribuito alla propria vita.",
                                    "Una persona può sentire significato in un'attività e non essere soddisfatta della propria situazione. Può cercare una nuova direzione senza essere in crisi. Le risposte non identificano cause o esiti futuri."), List.of()),
                            new GuideSection("Leggere i risultati", "Due aree senza punteggio unico", List.of(
                                    "Le dodici frasi chiedono quanto ciascuna sia vera per te nella vita attuale: sei riguardano la presenza percepita e sei la ricerca. Le due aree sono mostrate separatamente e non si sommano. Soglie e profili sono descrittivi ed editoriali.",
                                    "Una barra alta nella ricerca non significa automaticamente disagio; una bassa non significa assenza di interesse. Anche il profilo con entrambe le barre alte non è una graduatoria di benessere. Considera quali scelte e opportunità erano realmente disponibili quando hai risposto."), List.of()),
                            new GuideSection("Supporto", "Quando parlarne con qualcuno", List.of(
                                    "Non sei tenuto a trovare un senso nella sofferenza. Se domande sul significato o difficoltà persistenti ti causano disagio o interferiscono con la vita quotidiana, puoi parlarne con un professionista qualificato senza attendere alcuna soglia del test.",
                                    "Il questionario non valuta sicurezza o urgenze. In caso di pericolo immediato in Italia chiama il 112; questa indicazione vale per ogni profilo."), List.of())
                    ),
                    "Questionario originale informativo su presenza e ricerca di significato, senza punteggio unico, norme o validazione.",
                    "Questa guida distingue due aspetti del significato, discute le evidenze italiane e internazionali e chiarisce perché la ricerca non è un deficit.",
                    List.of(
                            new GuideReference("Italian Validation of the Meaning in Life Questionnaire — Negri, Bassi e Delle Fave", "https://doi.org/10.1177/0033294118821302", "Studio italiano del 2020 su 464 adulti di 20–60 anni e struttura a due fattori MLQ; non valida gli item originali dell'app."),
                            new GuideReference("Measurement Invariance of the Meaning in Life Questionnaire Across 17 Countries — Schutte e colleghi", "https://doi.org/10.1007/s11482-023-10150-7", "Studio del 2023 su 3.867 adulti in 17 Paesi, inclusa l'Italia; la ricerca è meno invariante e i campioni non sono rappresentativi."),
                            new GuideReference("The Meaning in Life Questionnaire: Assessing the Presence of and Search for Meaning in Life — Steger e colleghi", "https://doi.org/10.1037/0022-0167.53.1.80", "Studio fondativo del 2006 sulle due dimensioni MLQ; nessun item, punteggio o norma è trasferito all'app."),
                            new GuideReference("The three meanings of meaning in life: Distinguishing coherence, purpose, and significance — Martela e Steger", "https://doi.org/10.1080/17439760.2015.1137623", "Analisi teorica del 2016 su coerenza, direzione e valore; non dimostra la struttura dei nostri item."))
            ),
            new InformationGuide(
                    "curiosita-esplorazione", "curiosita-esplorazione",
                    "Curiosità ed esplorazione",
                    "Curiosità ed esplorazione nella vita quotidiana",
                    "Curiosità ed esplorazione: guida | Spazio Test",
                    "Come distinguerne alcune manifestazioni quotidiane, leggere le ricerche italiane ed europee e interpretare con prudenza il questionario informativo.",
                    "La curiosità può comparire nel cercare spiegazioni e nel provare possibilità nuove. Le occasioni concrete contano quanto le preferenze personali.",
                    List.of(
                            new GuideSection("In breve", "Domande e possibilità", List.of(
                                    "Cercare di capire un argomento e sperimentare un'attività sono due modi possibili di esplorare. Il questionario li descrive in aree editoriali separate, senza dire quale sia migliore.",
                                    "Curiosità non significa intelligenza, cultura generale o socievolezza. Può esserci interesse anche quando tempo, salute, denaro o sicurezza impediscono di agire."), List.of()),
                            new GuideSection("Modelli e misure", "Un costrutto con più definizioni", List.of(
                                    "La Curiosity and Exploration Inventory-II ha proposto ricerca di conoscenze ed esperienze e disponibilità verso la novità. La 5DCR distingue ancora più sfaccettature. Questi modelli riguardano strumenti diversi e non validano le due aree originali dell'app.",
                                    "Uno studio spagnolo recente ha messo in discussione la separazione delle sottoscale CEI-II nel suo campione. Perciò non presentiamo le nostre due aree come fattori psicometrici accertati."), List.of()),
                            new GuideSection("Ricerca italiana ed europea", "Cosa mostrano i campioni disponibili", List.of(
                                    "Un pilota svolto a Padova con 100 volontari di 18–35 anni ha usato una traduzione italiana della CEI-II e osservazioni in realtà virtuale. Il legame fra autorisposte e comportamento esplorativo è risultato limitato: il pilota non costituisce una validazione generale della traduzione né del nostro questionario.",
                                    "Un'analisi di 849 studenti spagnoli ha favorito una soluzione unidimensionale per la CEI-II; uno studio Germania–Regno Unito sulla diversa 5DCR ha invece esaminato più sfaccettature. Campioni, misure e modelli diversi non forniscono norme applicabili agli adulti italiani."), List.of()),
                            new GuideSection("Distinzioni", "Curiosità, opportunità e disagio", List.of(
                                    "Una frequenza bassa di prove nuove può riflettere vincoli o una scelta ragionevole, non assenza di curiosità. Una frequenza alta non implica prestazioni, benessere o disponibilità al rischio.",
                                    "L'interesse per nuove informazioni può restare privato e non richiedere interazioni sociali. Il test non valuta motivazione scolastica, creatività, depressione o capacità cognitive."), List.of()),
                            new GuideSection("Leggere i risultati", "Due aree descrittive", List.of(
                                    "Le dodici domande riguardano gli ultimi tre mesi: sei chiedono azioni di ricerca di informazioni e sei prove di possibilità nuove. Le aree sono mostrate separatamente, senza punteggio unico visibile. Soglie e profili sono editoriali, non confronti normativi.",
                                    "Una differenza fra barre può dipendere dalle occasioni disponibili. Il profilo con entrambe le aree alte non equivale a maggiore valore personale. Considera che cosa avevi concretamente modo di fare nel periodo."), List.of()),
                            new GuideSection("Supporto", "Se una difficoltà pesa", List.of(
                                    "Il questionario non misura salute mentale. Se una difficoltà persistente limita la vita quotidiana, puoi parlarne con un professionista senza attendere alcuna soglia del test.",
                                    "In caso di pericolo immediato in Italia chiama il 112; questa indicazione non dipende dal risultato."), List.of())
                    ),
                    "Questionario originale informativo su ricerca di informazioni e prove di possibilità nuove, senza validazione o norme.",
                    "Questa guida chiarisce i limiti degli studi italiani ed europei e perché le opportunità concrete influiscono sulle azioni esplorative.",
                    List.of(
                            new GuideReference("Curiosity in a Novel Virtual Reality Scenario and Its Association With Symptoms of Depression — Eliasson e colleghi", "https://doi.org/10.2196/80120", "Pilota osservazionale del 2026 a Padova su 100 volontari selezionati di 18–35 anni; traduzione italiana CEI-II nello studio, non validazione generale; legame autorisposta–comportamento limitato."),
                            new GuideReference("Revalidation of the Curiosity and Exploration Inventory-II Using Network Analysis — Navas-León e colleghi", "https://doi.org/10.3389/fpsyg.2025.1514959", "Studio spagnolo del 2025 su 849 universitari: soluzione unidimensionale CEI-II nel campione, non proprietà degli item dell'app."),
                            new GuideReference("Measuring Six Facets of Curiosity in Germany and the UK — Grüning e Lechner", "https://doi.org/10.1080/00223891.2022.2057318", "Adattamento europeo della diversa 5DCR, pubblicato nel 2023; campione tedesco di 486 adulti e confronto britannico, non norme per l'app."),
                            new GuideReference("The Curiosity and Exploration Inventory-II: Development, Factor Structure, and Psychometrics — Kashdan e colleghi", "https://doi.org/10.1016/j.jrp.2009.04.011", "Studio fondativo del 2009 su curiosità ed esplorazione; nessun item, fattore o punteggio trasferito."))
            ),
            new InformationGuide(
                    "esperienze-flow", "esperienze-flow",
                    "Flow",
                    "Flow: immersione, fluidità e gratificazione nelle attività",
                    "Flow nelle attività: guida | Spazio Test",
                    "Una guida alle esperienze di flow, ai modelli di ricerca italiani ed europei e ai limiti del questionario informativo.",
                    "Il flow è descritto come un'esperienza di coinvolgimento assorbente e gratificante. Conta l'attività concreta, non un talento o una prestazione certificata.",
                    List.of(
                            new GuideSection("In breve", "Che cosa si intende per flow", List.of(
                                    "Il termine flow indica un'esperienza in cui una persona si sente molto coinvolta in ciò che sta facendo. Attenzione, fluidità percepita e gratificazione sono modi di descriverla, ma nessuna singola risposta conferma uno stato di flow.",
                                    "Le esperienze possono comparire in attività ricreative, creative, fisiche, di studio o di lavoro. La possibilità di scegliere, le interruzioni e i vincoli quotidiani cambiano le occasioni di viverle."), List.of()),
                            new GuideSection("Modelli e misure", "Esperienza e condizioni favorenti", List.of(
                                    "Alcuni modelli considerano chiarezza degli obiettivi, feedback e rapporto tra richieste e abilità come condizioni che possono favorire il flow. Assorbimento, fluidità e gratificazione descrivono invece ciò che si vive durante l'attività. La distinzione non dimostra una catena causale nel singolo caso.",
                                    "Le scale DFS-2 e PFS studiano aspetti del flow con strutture diverse. Il nostro questionario usa dodici frasi originali e tre aree editoriali: non è una loro versione breve e non ne eredita validità o norme."), List.of()),
                            new GuideSection("Ricerca italiana ed europea", "Dove arrivano le evidenze", List.of(
                                    "Uno studio italiano su 843 persone di 15–74 anni, tra atleti, studenti e lavoratori, ha valutato la DFS-2 italiana, una scala disposizionale diversa. La varietà delle attività mostra l'importanza del contesto ma non valida le nostre aree o soglie.",
                                    "Un adattamento polacco della PFS ha studiato assorbimento, fluidità e gratificazione con misure ripetute. Un'analisi teorica europea discute ancora come spiegare il flow. Questi lavori non forniscono frequenze attese o confronti per utenti italiani dell'app."), List.of()),
                            new GuideSection("Distinzioni", "Flow, concentrazione e rendimento", List.of(
                                    "Essere concentrati può accadere anche senza piacere; trovare piacevole un'attività non implica immersione. Il flow non equivale a lavorare senza pause, a produrre di più o a controllare perfettamente un compito.",
                                    "Il test non valuta ADHD, burnout, sonno, abilità sportive o qualità del lavoro. Le risposte riferite non spiegano cause né prevedono risultati futuri."), List.of()),
                            new GuideSection("Leggere i risultati", "Una stessa attività, tre aree", List.of(
                                    "Per rispondere, scegli mentalmente una specifica attività svolta più volte negli ultimi tre mesi e considera sempre quella. Le dodici frasi riguardano la frequenza di esperienze durante quell'attività. Se non hai un'attività adatta, il questionario potrebbe non essere pertinente.",
                                    "Le tre aree sono mostrate separatamente; soglie e profili sono editoriali e nessun totale è interpretato. Due aree alte non certificano uno stato completo di flow. Guarda anche l'area meno rappresentata e le condizioni concrete dell'attività."), List.of()),
                            new GuideSection("Supporto", "Quando chiedere aiuto", List.of(
                                    "Non occorre provare flow per vivere bene o svolgere un'attività con valore. Se un disagio persistente interferisce con la vita quotidiana, puoi parlarne con un professionista indipendentemente dal risultato.",
                                    "Il questionario non valuta urgenze; in caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale informativo su esperienze riferite in una singola attività, senza validazione o norme.",
                    "Questa guida distingue esperienza e condizioni favorenti, discute gli studi italiani ed europei e spiega i limiti delle tre aree editoriali.",
                    List.of(
                            new GuideReference("Measuring Dispositional Flow: Validity and reliability of the Dispositional Flow State Scale 2, Italian version — Riva e colleghi", "https://doi.org/10.1371/journal.pone.0182201", "Validazione italiana del 2017 su 843 persone di 15–74 anni tra atleti, studenti e lavoratori; strumento disposizionale differente, nessuna proprietà trasferita."),
                            new GuideReference("The flow experience: Polish adaptation and validation of the psychological flow scale — Wojtasiński e colleghi", "https://doi.org/10.1371/journal.pone.0335907", "Adattamento polacco PFS del 2025 con misure ripetute; riguarda uno strumento e un contesto diversi, non norme italiane."),
                            new GuideReference("Why isn't flow flowing? Metatheoretical issues in explanations of flow — Farrokh e colleghi", "https://doi.org/10.1177/09593543241237492", "Analisi teorica del 2024 sui limiti delle spiegazioni causali del flow; non è una validazione di item o profili."),
                            new GuideReference("Psychological Flow Scale: Development and Preliminary Validation — Norsworthy e colleghi", "https://doi.org/10.1007/s41042-023-00092-8", "Sviluppo preliminare PFS del 2023 su 936 partecipanti; tre temi esperienziali, senza trasferire fattori o punteggi all'app."))
            ),
            new InformationGuide(
                    "presenza-mentale", "presenza-mentale",
                    "Presenza mentale",
                    "Presenza mentale: attenzione ed esperienza quotidiana",
                    "Presenza mentale quotidiana: guida | Spazio Test",
                    "Una guida all'attenzione nel momento presente, alle ricerche italiane ed europee e ai limiti di un questionario descrittivo.",
                    "Notare ciò che si sta facendo o vivendo può assumere forme diverse. Il questionario riguarda occasioni riferite nella vita quotidiana, senza valutare la qualità della persona.",
                    List.of(
                            new GuideSection("In breve", "Che cosa si intende per presenza mentale", List.of(
                                    "Qui presenza mentale indica attenzione alle azioni e osservazione di sensazioni, pensieri ed emozioni mentre si presentano. Il termine è vicino a una parte della mindfulness, ma non ne comprende tutte le componenti, come il modo in cui ci si rapporta all'esperienza.",
                                    "L'attenzione cambia normalmente nel corso della giornata. La frequenza di alcuni momenti riferiti non dimostra una capacità costante o un tratto stabile."), List.of()),
                            new GuideSection("Modelli e misure", "Perché non esiste una sola misura", List.of(
                                    "La MAAS studia attenzione e consapevolezza nella vita quotidiana; la FFMQ propone più facce, comprese modalità di risposta all'esperienza. Sono strumenti diversi per struttura e item.",
                                    "Il nostro questionario usa dodici frasi originali e tre aree editoriali. Non è una versione breve di MAAS o FFMQ e non ne eredita validità, punteggi o soglie."), List.of()),
                            new GuideSection("Ricerca italiana ed europea", "Che cosa sostengono gli studi", List.of(
                                    "Sono disponibili adattamenti italiani di MAAS e FFMQ. La FFMQ italiana è stata esaminata in 559 volontari e poi in 43 studenti per il test–retest; quei campioni non rappresentano ogni utente italiano.",
                                    "Uno studio spagnolo ha esaminato la MAAS con un modello Rasch in 812 persone. Strumento, lingua e campione differenti non autorizzano conclusioni psicometriche sul questionario dell'app."), List.of()),
                            new GuideSection("Distinzioni", "Attenzione, meditazione e contesto", List.of(
                                    "Notare una sensazione non indica automaticamente che la si interpreti correttamente. Essere presenti durante un'attività non equivale a meditare, a lavorare meglio o a non avere pensieri distraenti.",
                                    "Dolore, stanchezza, neurodivergenza, carichi di cura, sicurezza e possibilità di pause possono influire sulle opportunità di notare ciò che accade. Il test non misura salute mentale, flessibilità psicologica o intelligenza intrapersonale."), List.of()),
                            new GuideSection("Leggere i risultati", "Tre aree descrittive", List.of(
                                    "Le risposte riguardano gli ultimi tre mesi. Le tre aree sono attenzione alle azioni, osservazione corporea e osservazione di pensieri ed emozioni; sono mostrate nell'ordine teorico senza un totale interpretabile.",
                                    "Barre e soglie sono editoriali, non percentili o abilità certificate. Una revisione sistematica recente delle scale self-report di mindfulness rileva limiti concettuali e psicometrici anche negli strumenti studiati: la cautela è ancora più necessaria per questo questionario originale."), List.of()),
                            new GuideSection("Supporto", "Quando parlarne con qualcuno", List.of(
                                    "Non occorre essere sempre attenti al presente per stare bene. Se un disagio persistente interferisce con la vita quotidiana, puoi parlarne con un professionista indipendentemente dal profilo.",
                                    "Il questionario non valuta urgenze; in caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato sulla frequenza riferita di esperienze quotidiane; non misura la mindfulness complessiva.",
                    "Questa guida distingue attenzione, osservazione e altre componenti della mindfulness e documenta la non trasferibilità dei risultati di scale diverse.",
                    List.of(
                            new GuideReference("The Italian Adaptation of the Mindful Awareness Attention Scale and its Relation with Individual Differences and Quality of Life Indexes — Veneziani e Voci", "https://doi.org/10.1007/s12671-013-0270-2", "Adattamento italiano MAAS pubblicato nel 2015; riguarda una scala prevalentemente unidimensionale diversa dal questionario dell'app."),
                            new GuideReference("The Italian Five Facet Mindfulness Questionnaire: A Contribution to its Validity and Reliability — Giovannini e colleghi", "https://doi.org/10.1007/s10862-013-9403-0", "Studio italiano del 2014 su 559 volontari e 43 studenti per test–retest; cinque facce non trasferibili alle tre aree editoriali."),
                            new GuideReference("Validity Evidence of the Spanish Version of the Mindful Attention Awareness Scale Using the Rasch Measurement Model — Buz e colleghi", "https://doi.org/10.1177/10731911211018855", "Studio spagnolo pubblicato nel 2022 su 812 persone ispanofone; non prova invarianza italiana né validità degli item originali."),
                            new GuideReference("Measuring mindfulness: A systematic review and evaluation of self-report mindfulness scales — Chems-Maarif e colleghi", "https://doi.org/10.1016/j.cpr.2026.102719", "Revisione del 2026 di 21 scale inglesi per adulti: segnala limiti concettuali e psicometrici, senza valutare l'app."))
            ),
            new InformationGuide(
                    "flessibilita-psicologica", "flessibilita-psicologica",
                    "Flessibilità psicologica",
                    "Flessibilità psicologica: vissuti difficili e azioni importanti",
                    "Flessibilità psicologica: guida | Spazio Test",
                    "Una guida ai processi di flessibilità psicologica, alle ricerche italiane ed europee e ai limiti del questionario informativo.",
                    "La flessibilità psicologica riguarda il rapporto con l'esperienza interna e le scelte nel contesto. Non equivale a sopportare situazioni dannose o a sentirsi sempre bene.",
                    List.of(
                            new GuideSection("In breve", "Che cosa si intende per flessibilità psicologica", List.of(
                                    "Nel modello ACT la flessibilità psicologica riguarda la possibilità di restare in contatto con l'esperienza presente e orientare le azioni verso ciò che conta, anche in presenza di pensieri o emozioni difficili. È un processo contestuale, non un tratto morale o una capacità certificata online.",
                                    "Le occasioni di scelta dipendono da sicurezza, salute, tempo, risorse e relazioni. Una risposta diversa da quelle suggerite dal modello può essere adeguata alla situazione concreta."), List.of()),
                            new GuideSection("Modelli e misure", "Più processi, non un solo punteggio", List.of(
                                    "Il MPFI distingue diversi processi di flessibilità e inflessibilità; una forma breve italiana continua a esaminare molte componenti. Il nostro questionario sceglie soltanto tre temi editoriali: spazio ai vissuti, prospettiva sui pensieri e azioni importanti.",
                                    "Non è una versione breve del MPFI o del CompACT. Le dodici frasi originali non ereditano fattori, affidabilità, norme o interpretazioni cliniche dalle scale studiate."), List.of()),
                            new GuideSection("Ricerca italiana ed europea", "Che cosa mostrano le validazioni", List.of(
                                    "Una validazione italiana del MPFI ha coinvolto 1542 adulti in una rilevazione online; circa sette su dieci erano donne. Un successivo studio italiano del MPFI-24 ha utilizzato due campioni analitici, il secondo indipendente, per esaminare struttura e relazioni con altre misure.",
                                    "La forma breve è stata studiata anche in inglese e francese. Questi risultati riguardano questionari specifici e non dimostrano che tre aree editoriali siano fattori nella popolazione italiana."), List.of()),
                            new GuideSection("Distinzioni", "Apertura non significa sopportare un danno", List.of(
                                    "Dare spazio a un'emozione non significa accettare abuso, violenza, discriminazione o condizioni di lavoro non sicure. Allontanarsi, porre limiti, cambiare obiettivo o chiedere aiuto possono essere scelte coerenti con ciò che conta.",
                                    "Il test non misura mindfulness, resilienza, forza di volontà, qualità delle decisioni o salute mentale. Studi sulle misure di inflessibilità mostrano che alcuni punteggi possono sovrapporsi al disagio generale: le nostre risposte non vanno lette come una diagnosi."), List.of()),
                            new GuideSection("Leggere i risultati", "Tre aree descrittive", List.of(
                                    "Pensa a occasioni concrete negli ultimi tre mesi in cui erano presenti vissuti difficili. Se non ne ricordi, il questionario potrebbe non essere pertinente e una risposta «Mai» non indica minore flessibilità.",
                                    "Le tre aree restano separate; soglie e barre sono editoriali, senza un totale interpretabile. Un profilo ampio descrive più episodi riferiti, non una capacità superiore né la necessità di perseverare in ogni situazione."), List.of()),
                            new GuideSection("Supporto", "Quando cercare confronto", List.of(
                                    "Se il disagio persiste o limita la vita quotidiana, puoi parlare con un professionista indipendentemente dal profilo. Se una situazione è dannosa, considera il supporto e la sicurezza prima del questionario.",
                                    "Il test non valuta urgenze; in caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato su tre aspetti riferiti della flessibilità psicologica; nessuna diagnosi o misura generale.",
                    "La guida chiarisce il modello, le evidenze italiane ed europee e la differenza tra apertura ai vissuti e tolleranza di condizioni dannose.",
                    List.of(
                            new GuideReference("Italian validation of the Italian multidimensional psychological flexibility inventory — Landi e colleghi", "https://doi.org/10.1016/j.jcbs.2021.05.007", "Validazione italiana MPFI del 2021 su 1542 adulti online, circa 71% donne; modello e punteggi non trasferibili all'app."),
                            new GuideReference("Validation of the Italian Multidimensional Psychological Flexibility Inventory Short Form (MPFI-24) — Landi e colleghi", "https://doi.org/10.3390/bs16040510", "Validazione italiana del 2026 con campioni analitici di 1542 e 728 adulti; forma breve diversa dalle tre aree editoriali."),
                            new GuideReference("Validation of the English and French Versions of the Multidimensional Psychological Flexibility Inventory Short Form (MPFI-24) — Grégoire e colleghi", "https://doi.org/10.1016/j.jcbs.2020.06.004", "Studio del 2020 sulle versioni inglese e francese del MPFI-24; nessuna norma o proprietà trasferita al questionario italiano originale."),
                            new GuideReference("A psychometric comparison of psychological inflexibility measures: Discriminant validity and item performance — Ong e colleghi", "https://doi.org/10.1016/j.jcbs.2020.08.007", "Confronto psicometrico del 2020 fra quattro misure di inflessibilità, utile per distinguere i limiti discriminanti e il disagio generale; non valida l'app."))
            ),
            new InformationGuide(
                    "supporto-sociale-percepito", "supporto-sociale-percepito",
                    "Supporto sociale percepito",
                    "Supporto sociale percepito: ascolto, confronto e aiuto pratico",
                    "Supporto sociale percepito: guida | Spazio Test",
                    "Che cosa significa sentire di poter contare su qualcuno, quali forme può assumere il sostegno e come leggere un questionario informativo.",
                    "Il supporto sociale percepito riguarda l'aiuto che crediamo accessibile se ne avessimo bisogno. Non coincide con il numero di persone conosciute o con l'aiuto già ricevuto.",
                    List.of(
                            new GuideSection("In breve", "Che cosa significa supporto percepito", List.of(
                                    "Riguarda la percezione che un sostegno possa essere disponibile quando serve. Può provenire da persone diverse e riguardare ascolto, informazioni o aiuto concreto.",
                                    "Una persona può avere molti contatti e sentirsi poco sostenuta, oppure pochi legami e sentirsi aiutata. La percezione non garantisce che ogni persona sarà disponibile in una situazione futura."), List.of()),
                            new GuideSection("Forme di sostegno", "Ascolto, orientamento e aiuto pratico", List.of(
                                    "L'ascolto emotivo offre uno spazio per parlare; il confronto informativo aiuta a valutare dubbi e scelte; l'aiuto pratico riguarda compiti concreti. Le tre funzioni sono temi editoriali ispirati alla distinzione usata nelle indagini sociali.",
                                    "Non sono i fattori empirici della MSPSS o dell'ISEL. Una relazione può offrire alcune forme di sostegno e non altre; la qualità dell'aiuto dipende dal bisogno e dal contesto."), List.of()),
                            new GuideSection("Evidenze italiane ed europee", "Che cosa mostrano gli studi", List.of(
                                    "Uno studio italiano dell'ISEL ha coinvolto 308 adulti; uno studio italiano della MSPSS ha esaminato 236 persone con malattie croniche. Questi lavori riguardano strumenti specifici e campioni diversi dalla popolazione generale dell'app.",
                                    "Una revisione degli adattamenti della MSPSS, inclusi studi europei, ha rilevato qualità metodologica variabile e risultati non uniformi tra lingue. Non si possono importare fattori, soglie o proprietà psicometriche nel nostro questionario originale."), List.of()),
                            new GuideSection("Distinzioni", "Percepito non significa ricevuto", List.of(
                                    "Una meta-analisi ha trovato un'associazione tra sostegno percepito e aiuto ricevuto, senza identificarli come la stessa cosa. Le indagini istituzionali distinguono anche disponibilità ipotetica, esperienza concreta e dimensione della rete.",
                                    "Non chiedere aiuto può dipendere da sicurezza, accessibilità, risorse e precedenti esperienze, senza implicare una mancanza personale. Il test non valuta intenzioni altrui, reciprocità, solitudine o salute mentale."), List.of()),
                            new GuideSection("Leggere i risultati", "Tre aree, nessuna garanzia", List.of(
                                    "Rispondi pensando alla rete attuale e a chiunque consideri accessibile, senza presumere famiglia o partner. Le risposte descrivono quanto le frasi sembrano vere per te in questo periodo, non eventi di aiuto già accaduti.",
                                    "Le aree restano separate e le soglie delle barre sono editoriali. Un profilo ampio non prova che la rete sia sicura; un profilo basso non esclude risorse concrete o servizi esterni."), List.of()),
                            new GuideSection("Supporto", "Quando cercare altre risorse", List.of(
                                    "Se ti manca un aiuto necessario, puoi considerare persone fidate, servizi territoriali o un professionista indipendentemente dal profilo. Se una relazione è dannosa, protezione e confini contano più di una barra.",
                                    "Il questionario non valuta urgenze; in caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato su tre forme di disponibilità percepita; nessuna misura della rete reale o della salute mentale.",
                    "La guida distingue sostegno percepito e ricevuto, documenta studi italiani ed europei e spiega i limiti delle aree editoriali.",
                    List.of(
                            new GuideReference("Interpersonal Support Evaluation List (ISEL): validation and application in an Italian sample — Moretti e colleghi", "https://doi.org/10.1482/38446", "Studio italiano del 2012 su 308 adulti; proprietà dell'ISEL, non delle tre aree originali dell'app."),
                            new GuideReference("Psychometric evaluation of the Multidimensional Scale of Perceived Social Support (MSPSS) in people with chronic diseases — De Maria e colleghi", "https://doi.org/10.4415/ANN_18_04_07", "Studio italiano del 2018 su 236 pazienti con malattie croniche; fattori per fonte e campione clinico non trasferibili."),
                            new GuideReference("A systematic review of the psychometric properties of the cross-cultural translations and adaptations of the MSPSS — Dambi e colleghi", "https://doi.org/10.1186/s12955-018-0912-0", "Revisione del 2018 di adattamenti linguistici, inclusi quelli europei; evidenza non uniforme e relativa alla MSPSS."),
                            new GuideReference("Measuring social connectedness in OECD countries — OECD", "https://www.oecd.org/content/dam/oecd/en/publications/reports/2024/09/measuring-social-connectedness-in-oecd-countries_02a04f4b/f758bd20-en.pdf", "Scoping review istituzionale del 2024 che distingue forme e indicatori del sostegno, senza validare le aree dell'app."),
                            new GuideReference("The relationship between self-reported received and perceived social support: A meta-analytic review — Haber e colleghi", "https://doi.org/10.1007/s10464-007-9100-9", "Meta-analisi del 2007 di 23 studi: sostiene la distinzione fra percezione e aiuto ricevuto, non una previsione individuale."))
            ),
            new InformationGuide(
                    "apprezzamento-corpo", "apprezzamento-corpo",
                    "Apprezzamento del corpo",
                    "Apprezzamento del corpo: rispetto, cura ed esperienza",
                    "Apprezzamento del corpo: guida | Spazio Test",
                    "Che cosa comprende l'apprezzamento del corpo, come distinguerlo dall'assenza di preoccupazioni e quali limiti ha un questionario informativo.",
                    "Apprezzare il corpo può significare riconoscerlo e trattarlo con rispetto, anche quando cambia o presenta difficoltà. Non richiede di trovarlo sempre bello o di essere in salute.",
                    List.of(
                            new GuideSection("In breve", "Che cosa significa apprezzamento del corpo", List.of(
                                    "Nella ricerca l'apprezzamento del corpo riguarda accettazione, atteggiamenti favorevoli e rispetto verso il proprio corpo. Può convivere con ambivalenza, dolore o giornate difficili.",
                                    "Non coincide con l'assenza di preoccupazioni per l'aspetto. Una persona può riconoscere qualcosa di valore nel corpo e continuare a vivere disagio in certi contesti."), List.of()),
                            new GuideSection("Tre prospettive", "Rispetto, cura ed esperienza", List.of(
                                    "Il rispetto riguarda il modo di considerare e descrivere il corpo. La cura riguarda l'ascolto di bisogni e segnali, quando il contesto permette di rispondere. L'esperienza corporea comprende modi personali di sentire e partecipare alla vita quotidiana.",
                                    "Queste sono tre prospettive editoriali per leggere le risposte, non fattori dimostrati. La BAS-2 italiana è stata studiata prevalentemente come misura unidimensionale; la FAS studia invece l'apprezzamento della funzionalità come costrutto distinto."), List.of()),
                            new GuideSection("Evidenze", "Studi italiani e confronto internazionale", List.of(
                                    "La validazione italiana della BAS-2 ha esaminato 601 adulti comunitari, in media giovani. Le proprietà osservate riguardano quella scala; non validano le frasi, le aree o le soglie del test originale di Spazio Test.",
                                    "Uno studio internazionale ha esaminato l'invarianza della BAS-2 tra Paesi e lingue. Anche questi risultati non autorizzano confronti tra persone mediante il nostro questionario. Una revisione di 240 articoli ha trovato associazioni con aspetti del benessere, ma gli studi erano soprattutto trasversali: non spiegano il singolo caso né dimostrano un effetto causale."), List.of()),
                            new GuideSection("Corpi diversi", "Nessuna norma di bellezza o prestazione", List.of(
                                    "Il corpo può cambiare per età, malattia, disabilità, eventi di vita o altri motivi. Uno studio qualitativo in persone con lesione midollare ha descritto accettazione, ascolto e cura come esperienze possibili, senza ridurre il valore del corpo alla prestazione.",
                                    "Quello studio non rappresenta tutte le disabilità. Anche la possibilità di chiedere pause o adattamenti dipende da accessibilità, relazioni e sicurezza: una risposta bassa non dimostra una carenza personale."), List.of()),
                            new GuideSection("Leggere il test", "Risultati descrittivi", List.of(
                                    "Le dodici frasi chiedono quanto sembrano vere in questo periodo. Le tre aree restano separate; le barre e le fasce sono scelte editoriali, senza un punteggio globale interpretabile.",
                                    "Un profilo con più aree rappresentate non certifica benessere o salute. Un profilo con poche aree rappresentate non identifica un disturbo alimentare, dismorfofobia o un'altra condizione. Il test sulla dismorfofobia esplora preoccupazioni e azioni differenti."), List.of()),
                            new GuideSection("Supporto", "Quando parlarne", List.of(
                                    "Se il rapporto con il corpo provoca sofferenza o limita la vita quotidiana, puoi confrontarti con un professionista, indipendentemente dal risultato. Puoi anche cercare sostegno per dolore, accessibilità o esperienze di stigma senza attendere una certa fascia del test.",
                                    "Il questionario non valuta urgenze; in caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato sull'apprezzamento del corpo; nessuna diagnosi, norma o misura della salute.",
                    "La guida distingue apprezzamento, funzionalità e preoccupazione per l'aspetto, con studi italiani e limiti espliciti.",
                    List.of(
                            new GuideReference("Translation and validation of an Italian version of the Body Appreciation Scale-2 — Casale e colleghi", "https://doi.org/10.1016/j.bodyim.2021.01.005", "Validazione italiana del 2021 su 601 adulti comunitari: la BAS-2 è prevalentemente unidimensionale; non valida le tre aree dell'app."),
                            new GuideReference("Psychometric properties of an Italian translation of the Functionality Appreciation Scale — Cerea e colleghi", "https://doi.org/10.1016/j.bodyim.2021.04.007", "Studio italiano del 2021 sulla FAS, un costrutto vicino ma distinto; nessuna proprietà trasferita all'app."),
                            new GuideReference("Body appreciation around the world: Measurement invariance of the BAS-2 — Swami e colleghi", "https://doi.org/10.1016/j.bodyim.2023.07.010", "Studio del 2023 su 65 nazioni e 40 lingue riferito alla BAS-2, non al questionario originale."),
                            new GuideReference("The Body Appreciation Scale-2: Item refinement and psychometric evaluation — Tylka e Wood-Barcalow", "https://doi.org/10.1016/j.bodyim.2014.09.006", "Studio fondativo pubblicato nel 2015; definisce il costrutto senza fornire validità alle aree o agli item dell'app."),
                            new GuideReference("Body appreciation and its psychological correlates: A systematic review and meta-analysis — Linardon e colleghi", "https://doi.org/10.1016/j.bodyim.2022.07.003", "Revisione del 2022 di 240 articoli, soprattutto trasversali: associazioni di gruppo, non causalità individuale."),
                            new GuideReference("It's all about acceptance: Positive body image for people with spinal cord injury — Bailey e colleghi", "https://doi.org/10.1016/j.bodyim.2015.04.010", "Studio qualitativo del 2015 in un gruppo con lesione midollare; prospettiva inclusiva ma non generalizzabile a tutte le disabilità."))
            ),
            new InformationGuide(
                    "motivazione-personale", "motivazione-personale",
                    "Motivazione personale",
                    "Motivazione personale: i motivi per un obiettivo",
                    "Motivazione personale: guida | Spazio Test",
                    "Interesse, valore personale, ricompense e pressioni possono coesistere quando si persegue un obiettivo. Come leggere un questionario informativo.",
                    "La motivazione verso un obiettivo riguarda le ragioni per cui lo perseguiamo, non una qualità fissa della persona. Anche per lo stesso obiettivo possono coesistere interesse, valore e vincoli.",
                    List.of(
                            new GuideSection("In breve", "Un obiettivo, motivi diversi", List.of(
                                    "Per capire i motivi di un'azione è utile riferirsi a un obiettivo concreto della vita attuale. Il medesimo obiettivo può essere interessante, importante e insieme collegato a esigenze pratiche o aspettative altrui.",
                                    "Le ragioni possono cambiare nel tempo. Nessuna risposta stabilisce se la persona sia motivata, pigra o destinata a riuscire."), List.of()),
                            new GuideSection("Distinzioni", "Interesse, valore e pressioni", List.of(
                                    "L'interesse riguarda il coinvolgimento nel percorso. Il valore riconosciuto riguarda ciò che conta personalmente anche se il percorso non piace in ogni momento. Ricompense, richieste e conseguenze pratiche sono condizioni esterne; colpa e obbligo verso di sé sono forme di pressione interna.",
                                    "La teoria dell'autodeterminazione distingue modi diversi di regolazione, ma le quattro aree del test sono scelte editoriali e non fattori validati. Una ricompensa non rende automaticamente controllato un obiettivo, e un dovere concreto non è una colpa."), List.of()),
                            new GuideSection("Evidenze", "Che cosa sostengono gli studi", List.of(
                                    "Una validazione italiana della BREQ-3 ha esaminato 2222 adulti, ma riguarda la motivazione all'esercizio fisico. Non fornisce una struttura o norme per qualsiasi obiettivo personale.",
                                    "Studi su obiettivi personali e una revisione recente distinguono ragioni autonome e controllate, ma descrivono associazioni di gruppo. Non possono predire il progresso di chi compila né validare gli item di Spazio Test. La ricerca italiana specifica sugli obiettivi personali generali è insufficiente per trasferire interpretazioni di altre scale."), List.of()),
                            new GuideSection("Contesti", "Responsabilità e vincoli contano", List.of(
                                    "Lavoro, cura, denaro, salute e sicurezza possono rendere un obiettivo necessario anche quando suscita poco interesse. Una risposta alta alle condizioni esterne non è automaticamente un segnale negativo.",
                                    "Anche la possibilità di scegliere, fermarsi o modificare un obiettivo varia con risorse e relazioni. Il questionario non conosce queste circostanze e non dice quale decisione prendere."), List.of()),
                            new GuideSection("Leggere i risultati", "Quattro aree separate", List.of(
                                    "Le sedici frasi chiedono quanto sembrano vere per lo stesso obiettivo attuale. Le barre descrivono ciascuna area: non esiste un totale interpretabile né una sottrazione fra motivi buoni e cattivi.",
                                    "Le fasce sono editoriali e non misurano una quantità di motivazione. Questo test riguarda il perché; quello sulla speranza orientata agli obiettivi riguarda percorsi e slancio, quello sull'autoefficacia percepita riguarda il sentirsi in grado di agire."), List.of()),
                            new GuideSection("Supporto", "Quando cercare confronto", List.of(
                                    "Se l'obiettivo o le pressioni associate causano sofferenza, puoi confrontarti con una persona fidata o un professionista indipendentemente dalle risposte. Anche discutere condizioni materiali o richieste altrui può essere utile senza attribuirsi un difetto personale.",
                                    "Il test non valuta urgenze; in caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato sui motivi riferiti per un obiettivo attuale; nessuna misura della motivazione generale.",
                    "La guida distingue interesse, valore e pressioni e chiarisce perché gli studi di altri domini non validano il test originale.",
                    List.of(
                            new GuideReference("The Psychometric Properties of the Behavioural Regulation in Exercise Questionnaire (BREQ-3): Italian Context — Cavicchiolo e colleghi", "https://doi.org/10.3390/ijerph19041937", "Validazione italiana del 2022 su 2222 adulti relativa all'esercizio fisico; nessuna norma trasferibile a obiettivi generali."),
                            new GuideReference("Autonomous Motivation, Controlled Motivation, and Goal Progress — Koestner e colleghi", "https://doi.org/10.1111/j.1467-6494.2008.00519.x", "Tre studi e meta-analisi del 2008 su motivi distinti per obiettivi personali; campioni nordamericani e nessuna previsione individuale."),
                            new GuideReference("Goal Striving, Need Satisfaction, and Longitudinal Well-Being — Sheldon e Elliot", "https://pubmed.ncbi.nlm.nih.gov/10101878/", "Studio fondativo longitudinale del 1999 sulla concordanza di interessi e valori con obiettivi; non valida le aree dell'app."),
                            new GuideReference("Goal Motives, Goal-Regulatory Processes, Psychological Needs, and Well-Being — Sezer e colleghi", "https://doi.org/10.1037/mot0000366", "Revisione sistematica e meta-analisi pubblicata nel 2025 sui motivi degli obiettivi; domini eterogenei e nessuna causalità individuale."),
                            new GuideReference("Where Do Self-Concordant Goals Come From? — Milyavskaya e colleghi", "https://doi.org/10.1177/0146167214524445", "Studi del 2014 sulle ragioni autonome e controllate di obiettivi personali; non costituiscono adattamento italiano."))
            ),
            new InformationGuide(
                    "coinvolgimento-lavoro", "coinvolgimento-lavoro",
                    "Coinvolgimento nel lavoro",
                    "Coinvolgimento nel lavoro: energia, dedizione e attenzione",
                    "Coinvolgimento nel lavoro: guida | Spazio Test",
                    "Che cosa significa sentirsi coinvolti nel lavoro, quali fattori possono accompagnarlo e come leggere un questionario informativo.",
                    "Il coinvolgimento nel lavoro descrive esperienze di energia, dedizione e assorbimento durante l'attività lavorativa. Non coincide con il numero di ore, con la prestazione o con il valore di una persona.",
                    List.of(
                            new GuideSection("In breve", "Che cosa significa coinvolgimento nel lavoro", List.of(
                                    "La ricerca sul work engagement distingue vigore, dedizione e assorbimento. Nel nostro questionario queste idee orientano tre aree editoriali: energia nel compito, interesse e valore del lavoro, attenzione durante l'attività.",
                                    "Le esperienze possono cambiare tra compiti, giornate e periodi della vita lavorativa. Essere coinvolti non impone di amare ogni mansione o di sacrificare pause e vita personale."), List.of()),
                            new GuideSection("Evidenze italiane ed europee", "Che cosa mostrano gli studi", List.of(
                                    "Una validazione della UWES-9 ha esaminato 668 impiegati italiani e 2213 olandesi: la struttura studiata riguarda quella scala e quei campioni. L'invarianza metrica è stata sostenuta, quella scalare no; il confronto diretto dei livelli tra Paesi richiede cautela.",
                                    "Uno studio su lavoratori italiani e canadesi ha distinto coinvolgimento e lavoro compulsivo. Queste evidenze non validano le dodici frasi originali di Spazio Test e non forniscono norme per tutti i lavori italiani."), List.of()),
                            new GuideSection("Contesto lavorativo", "Le condizioni contano", List.of(
                                    "Richieste, risorse, autonomia, turni, salute, interruzioni e possibilità di recupero possono accompagnare le risposte. Le associazioni osservate nei gruppi non permettono di attribuire una causa alla situazione di una singola persona.",
                                    "Un periodo con energia riferita più bassa non dimostra scarso impegno. Al contrario, molte ore o disponibilità continua non dimostrano maggiore coinvolgimento."), List.of()),
                            new GuideSection("Distinzioni", "Burnout, flow e lavoro eccessivo", List.of(
                                    "Il burnout è descritto dall'OMS come fenomeno occupazionale legato allo stress cronico lavorativo non gestito; non può essere stabilito da questo test. Coinvolgimento e fatica possono coesistere e meritano attenzione separata.",
                                    "Il flow riguarda episodi di immersione in un'attività, anche fuori dal lavoro. Il lavoro compulsivo riguarda un altro modello: difficoltà a staccare e ore eccessive non sono indicatori positivi in queste domande."), List.of()),
                            new GuideSection("Leggere i risultati", "Tre aree senza totale", List.of(
                                    "Le dodici frasi si riferiscono alle ultime quattro settimane lavorate. Se non hai lavorato in quel periodo, il questionario non è pertinente; con più impieghi considera sempre quello a cui hai dedicato più tempo.",
                                    "Le tre barre descrivono frequenze riferite e restano nell'ordine energia, dedizione, attenzione. Le fasce sono editoriali, non norme o percentili; nessun totale indica quanto sei un buon lavoratore o quale sia la tua salute."), List.of()),
                            new GuideSection("Supporto", "Quando confrontarsi", List.of(
                                    "Se il lavoro comporta fatica persistente, sofferenza o interferenze nella vita quotidiana, puoi parlarne con un professionista o con figure di supporto sul lavoro indipendentemente dal profilo. Le condizioni organizzative possono richiedere interventi che non dipendono solo dalla persona.",
                                    "Il questionario non valuta urgenze o sicurezza sul lavoro; in caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato su esperienze riferite nel lavoro retribuito; nessuna diagnosi, norma o misura di prestazione.",
                    "La guida distingue coinvolgimento, burnout, flow e lavoro compulsivo e chiarisce limiti degli studi italiani ed europei.",
                    List.of(
                            new GuideReference("The Utrecht Work Engagement Scale (UWES-9): Italian validation — Balducci, Fraccaroli e Schaufeli", "https://doi.org/10.1027/1015-5759/a000020", "Validazione del 2010 su 668 impiegati italiani e 2213 olandesi; invarianza scalare non sostenuta, item dell'app non validati."),
                            new GuideReference("A cross-cultural study of workaholism and work engagement — Lo Presti, Kertechian e Landolfi", "https://doi.org/10.1285/i20705948v13n3p589", "Studio trasversale del 2020 su 412 lavoratori italiani e 416 canadesi; distingue i costrutti senza classificare individui."),
                            new GuideReference("The Measurement of Work Engagement With a Short Questionnaire — Schaufeli, Bakker e Salanova", "https://doi.org/10.1177/0013164405282471", "Sviluppo UWES-9 del 2006 in dieci Paesi; la struttura della scala non valida le aree editoriali dell'app."),
                            new GuideReference("Workaholic and work engaged employees — van Beek, Taris e Schaufeli", "https://doi.org/10.1037/a0024392", "Studio olandese trasversale del 2011; coinvolgimento e lavoro compulsivo possono coesistere."),
                            new GuideReference("Linking job demands and resources to employee engagement and burnout — Crawford, LePine e Rich", "https://pubmed.ncbi.nlm.nih.gov/20836586/", "Meta-analisi del 2010 sulle associazioni tra richieste, risorse, engagement e burnout; nessuna spiegazione individuale."),
                            new GuideReference("Work Engagement: Feeling Happy, Motivated, and Resilient at Work — Hakanen e Kaltiainen", "https://doi.org/10.1146/annurev-orgpsych-020924-064233", "Revisione del 2026 sul coinvolgimento nel lavoro; non valida gli item originali italiani."),
                            new GuideReference("Burn-out an occupational phenomenon — OMS", "https://www.who.int/standards/classifications/frequently-asked-questions/burn-out-an-occupational-phenomenon", "Chiarimento istituzionale ICD-11 sui confini del burnout; non fornisce soglie per questo test."),
                            new GuideReference("The work-related flow inventory — Bakker", "https://doi.org/10.1016/j.jvb.2007.11.007", "Studio del 2008 sul flow lavorativo, distinto dall'engagement riferito su quattro settimane; nessun item riprodotto."))
            ),
            new InformationGuide(
                    "recupero-dopo-lavoro", "recupero-dopo-lavoro",
                    "Recupero dopo il lavoro",
                    "Recupero dopo il lavoro: distacco, calma, attività e scelta",
                    "Recupero dopo il lavoro: guida | Spazio Test",
                    "Il recupero fuori dal lavoro comprende esperienze diverse. Evidenze, limiti e lettura di un questionario informativo.",
                    "Fuori dal lavoro si possono trovare momenti di distanza mentale dai compiti, calma, attività interessanti e scelta del tempo disponibile. Le occasioni dipendono anche da turni, reperibilità e responsabilità di cura.",
                    List.of(
                            new GuideSection("In breve", "Esperienze diverse di recupero", List.of(
                                    "La ricerca sul recupero distingue distacco psicologico, rilassamento, attività che coinvolgono e controllo del tempo libero. Sono esperienze differenti: una persona può trovare calma senza avere molto margine di scelta, o svolgere attività interessanti pur pensando talvolta al lavoro.",
                                    "Il recupero non è un obbligo di essere produttivi nel tempo libero. Pensare occasionalmente al lavoro non indica di per sé un problema."), List.of()),
                            new GuideSection("Evidenze italiane ed europee", "Che cosa sappiamo dai campioni studiati", List.of(
                                    "Uno studio trasversale su 597 lavoratori italiani ha esaminato recupero e conflitto lavoro-famiglia; il reclutamento a valanga e l'alta quota di laureati limitano la generalizzazione. Uno studio su 6588 bancari italiani riguarda invece un settore e una misura diversi dal questionario di questa app.",
                                    "Un adattamento francese del Recovery Experience Questionnaire ha coinvolto imprenditori e lavoratori agricoli; uno studio lituano ha esaminato sanitari che cercavano supporto. Gli strumenti e i campioni studiati non validano le sedici frasi originali di Spazio Test. Non abbiamo evidenze italiane sufficienti per attribuire loro norme o proprietà psicometriche."), List.of()),
                            new GuideSection("Contesti", "Turni, cura e tempo disponibile", List.of(
                                    "Turni, reperibilità, carichi, spostamenti, cura familiare, salute e risorse economiche possono cambiare le occasioni di recupero. Le associazioni osservate nei gruppi non spiegano la causa delle risposte di una persona.",
                                    "Una frequenza bassa non indica scarsa volontà. Anche chi desidera riposare può avere poche pause o poco controllo sul tempo."), List.of()),
                            new GuideSection("Distinzioni", "Sonno, burnout e coinvolgimento", List.of(
                                    "Il questionario riguarda esperienze riferite nel tempo fuori dal lavoro, non la durata o qualità del sonno. Non identifica burnout né stabilisce se il lavoro sia sostenibile o sicuro.",
                                    "Il test sul coinvolgimento nel lavoro osserva energia, dedizione e attenzione durante il lavoro. Coinvolgimento e bisogno di recupero possono coesistere; nessuno dei due risultati sostituisce una valutazione individuale."), List.of()),
                            new GuideSection("Leggere i risultati", "Quattro aree senza totale", List.of(
                                    "Le sedici frasi riguardano le ultime quattro settimane lavorate. Se non hai lavorato in quel periodo, il questionario non è pertinente; con più impieghi considera quello a cui hai dedicato più tempo.",
                                    "Le quattro barre restano nell'ordine distacco, calma, attività personali e margine di scelta. Le fasce sono editoriali e descrivono frequenze riferite, senza un totale, norme o soglie cliniche. Un profilo ampio non esclude fatica e uno con poche occasioni non esclude momenti utili di recupero."), List.of()),
                            new GuideSection("Supporto", "Quando cercare confronto", List.of(
                                    "Se fatica o disagio persistono o interferiscono con la vita, puoi parlare con il medico, un professionista o figure di supporto sul lavoro indipendentemente dal profilo. Le condizioni organizzative possono richiedere cambiamenti che non dipendono solo dalla persona.",
                                    "Il questionario non valuta urgenze o sicurezza sul lavoro; in caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato sulle esperienze fuori dal lavoro; nessuna diagnosi o misura della capacità di recuperare.",
                    "La guida distingue quattro esperienze di recupero, sonno, burnout e coinvolgimento, con limiti di trasferibilità delle evidenze.",
                    List.of(
                            new GuideReference("Recovery experiences, work-family conflict and work engagement — Molino e colleghi", "https://doi.org/10.1108/CDI-01-2015-0011", "Studio italiano del 2015 su 597 lavoratori reclutati a valanga; associazioni, non causalità o validazione dell'app."),
                            new GuideReference("Recovery, organizational conditions and well-being in bank workers — Giorgi e colleghi", "https://doi.org/10.13075/ijomeh.1896.01333", "Studio italiano del 2019 su 6588 bancari; settore e misura specifici, non norme per l'app."),
                            new GuideReference("French validation of the Recovery Experience Questionnaire — Le Moal e colleghi", "https://doi.org/10.3389/fpsyg.2024.1466905", "Adattamento francese del 2024 in imprenditori e lavoratori agricoli; non valida gli item originali italiani."),
                            new GuideReference("Recovery Experience Questionnaire among Lithuanian healthcare workers — Kazlauskas e colleghi", "https://doi.org/10.3390/ijerph20032734", "Studio del 2023 in 471 sanitari lituani che cercavano supporto; trasferibilità limitata."),
                            new GuideReference("The Recovery Experience Questionnaire — Sonnentag e Fritz", "https://doi.org/10.1037/1076-8998.12.3.204", "Sviluppo del 2007 del modello a quattro esperienze; nessun item o punteggio è copiato."),
                            new GuideReference("Recovery from work-related effort: A meta-analysis — Bennett e colleghi", "https://doi.org/10.1002/job.2217", "Meta-analisi del 2018 su 54 campioni: associazioni di gruppo, non spiegazioni individuali."),
                            new GuideReference("Recovery experiences and outcomes: A meta-analysis — Headrick e colleghi", "https://doi.org/10.1007/s10869-022-09821-3", "Meta-analisi del 2023 su 316 campioni: le esperienze hanno legami differenti con gli esiti, senza giustificare un totale nell'app."),
                            new GuideReference("Psychological detachment from work: A meta-analysis — Wendsche e Lohmann-Haislah", "https://pubmed.ncbi.nlm.nih.gov/28133454/", "Meta-analisi del 2017 sul distacco, che da solo non equivale al recupero complessivo."))
            ),
            new InformationGuide(
                    "preoccupazione-clima", "preoccupazione-clima",
                    "Preoccupazione per il clima ed ecoansia",
                    "Preoccupazione per il clima ed ecoansia: vissuti, interferenza e supporto",
                    "Preoccupazione per il clima ed ecoansia | Spazio Test",
                    "Distinguere preoccupazioni per i cambiamenti climatici e interferenze riferite nella vita quotidiana.",
                    "I cambiamenti climatici possono suscitare apprensione rispetto al presente e al futuro. Questa guida considera la frequenza riferita delle preoccupazioni e il modo in cui si intrecciano con le attività quotidiane.",
                    List.of(
                            new GuideSection("In breve", "Preoccupazione e interferenza", List.of(
                                    "La preoccupazione climatica riguarda un problema reale. Può accompagnare l'interesse per le soluzioni e la protezione delle comunità. La ricerca usa anche il termine ecoansia per esperienze emotive legate alle minacce ambientali.",
                                    "Le preoccupazioni possono presentarsi con o senza difficoltà nelle attività quotidiane. La frequenza riferita non definisce da sola una condizione clinica e non dice quanto una persona tenga all'ambiente."), List.of()),
                            new GuideSection("Le evidenze", "Studi italiani ed europei", List.of(
                                    "Nel 2022 Innocenti e colleghi hanno studiato la CCWS italiana in 130 adulti, con risultati compatibili con una struttura a un fattore. Nel 2026 Abate, Punzo e Velotti hanno esaminato la CCAS in 1444 adulti italiani reclutati online, trovando sostegno per la distinzione tra aspetti cognitivo-emotivi e funzionali.",
                                    "Wullenkord e colleghi non hanno replicato i due fattori originari della CAS in 1011 persone di lingua tedesca. Le differenze di struttura e campionamento invitano a distinguere i risultati della ricerca dalle due aree editoriali del questionario originale."), List.of()),
                            new GuideSection("Contesti", "Esposizioni e possibilità di partecipazione", List.of(
                                    "L'IPCC documenta effetti del cambiamento climatico sulla salute e sul benessere attraverso esperienze dirette e indirette. Le condizioni materiali, l'esposizione agli eventi e le possibilità di adattamento variano tra persone e comunità.",
                                    "Le preoccupazioni possono cambiare con le notizie, le esperienze locali e i bisogni delle persone vicine. L'azione climatica e il sostegno collettivo possono avere significati diversi per ciascuno; non si deducono dalle risposte."), List.of()),
                            new GuideSection("Il risultato", "Due aree di auto-osservazione", List.of(
                                    "Le dieci domande originali si riferiscono alle ultime quattro settimane. Una barra descrive la frequenza delle preoccupazioni climatiche e l'altra quella delle interferenze in situazioni quotidiane.",
                                    "Il questionario non è validato e le fasce sono editoriali. La restituzione separata aiuta a riflettere sulle risposte senza produrre un totale di ecoansia o una valutazione clinica."), List.of()),
                            new GuideSection("Supporto", "Dare spazio ai vissuti e cercare risorse", List.of(
                                    "Può essere utile riconoscere le proprie reazioni, scegliere occasioni sostenibili per informarsi o partecipare e condividere le esperienze con persone fidate. Le responsabilità e le possibilità di azione sono anche collettive.",
                                    "Se le preoccupazioni diventano persistenti, dolorose o interferiscono con la vita quotidiana, puoi parlarne con il medico o uno psicologo indipendentemente dal risultato. In caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale informativo e non validato. Descrive separatamente preoccupazioni per il clima e interferenze riferite.",
                    "La guida introduce la distinzione tra preoccupazioni climatiche e limitazioni quotidiane, considerando la realtà del problema e le diverse condizioni in cui le persone vivono e partecipano.",
                    List.of(
                            new GuideReference("Psychometric properties of the Italian version of the climate change worry scale — Innocenti e colleghi (2022)", "https://doi.org/10.1016/j.joclim.2022.100140", "Studio psicometrico della CCWS in 130 adulti italiani: sostiene lo studio della preoccupazione climatica separatamente dall'interferenza. Nessuna proprietà trasferita."),
                            new GuideReference("A contribution to the validation of the Climate Change Anxiety Scale: evidence from the Italian context — Abate, Punzo e Velotti (2026)", "https://doi.org/10.1007/s10389-026-02841-w", "Studio trasversale e fattoriale della CCAS su 1444 adulti italiani reclutati online per convenienza. Distingue aspetti cognitivo-emotivi e funzionali; non valida gli item originali."),
                            new GuideReference("Anxiety and climate change: a validation of the Climate Anxiety Scale in a German-speaking quota sample and an investigation of psychological correlates — Wullenkord e colleghi (2021)", "https://doi.org/10.1007/s10584-021-03234-6", "Studio in 1011 persone di lingua tedesca con campionamento per quote: non ha replicato le due dimensioni originarie della CAS. Sostiene cautela nella scelta delle aree."),
                            new GuideReference("Health, Wellbeing and the Changing Structure of Communities — IPCC, AR6 WGII (2022)", "https://www.ipcc.ch/report/ar6/wg2/chapter/chapter-7/", "Valutazione internazionale delle evidenze su salute e clima, comprese esposizioni dirette, indirette e fattori contestuali. Non fornisce norme per i punteggi individuali."))
            ),
            new InformationGuide(
                    "dolore-persistente-interferenza", "dolore-persistente-interferenza",
                    "Dolore persistente",
                    "Dolore persistente: interferenza nella vita quotidiana, partecipazione e supporto",
                    "Dolore persistente: interferenza quotidiana | Spazio Test",
                    "Come esplorare le limitazioni riferite nelle attività quotidiane e nella partecipazione sociale con dolore persistente.",
                    "Vivere con un dolore che persiste o ricorre può comportare cambiamenti nelle attività e nelle relazioni. La guida considera le esperienze riferite, le esigenze di supporto e la valutazione sanitaria.",
                    List.of(
                            new GuideSection("In breve", "Interferenza e intensità del dolore", List.of(
                                    "Le definizioni IASP descrivono come cronico il dolore che persiste o ricorre per oltre tre mesi. Esistono diverse condizioni di dolore cronico, che richiedono un inquadramento sanitario.",
                                    "L'interferenza riguarda le limitazioni vissute nelle attività e nella partecipazione. Persone con un'intensità di dolore simile possono riferire esperienze differenti. Le limitazioni e il dolore meritano ascolto indipendentemente da un punteggio."), List.of()),
                            new GuideSection("Le evidenze", "Come si studia l'impatto del dolore", List.of(
                                    "Lo studio di Bonezzi e colleghi del 2002 ha esaminato la versione italiana del BPI in 113 pazienti con dolore cronico non oncologico, distinguendo intensità e interferenze. Una ricerca dei Paesi Bassi del 2015 ha esaminato l'interferenza con la misura PROMIS-PI in 1085 pazienti.",
                                    "Il lavoro di Amtmann e colleghi considera anche attività fisiche, mentali e sociali. Gli strumenti citati hanno strutture e finalità proprie. Le due aree del questionario originale sono lenti editoriali e non sottoscale validate."), List.of()),
                            new GuideSection("Contesti", "Attività, relazioni e condizioni materiali", List.of(
                                    "Dolore, accessibilità degli ambienti, risorse, sostegno e occasioni di partecipazione possono accompagnare esperienze diverse. Un adattamento come una pausa o la richiesta di aiuto può essere utile e non rappresenta una colpa.",
                                    "La valutazione centrata sulla persona raccomandata da NICE considera gli effetti del dolore sulla vita e i bisogni individuali. Il dolore è un'esperienza reale e la presenza di fattori psicologici non permette di attribuirgli automaticamente una causa."), List.of()),
                            new GuideSection("Il risultato", "Due frequenze riferite negli ultimi sette giorni", List.of(
                                    "Il questionario originale si rivolge ad adulti con dolore persistente o ricorrente da oltre tre mesi. Le dieci domande descrivono esperienze di interferenza pratica e sociale nell'ultima settimana.",
                                    "Le fasce e le barre sono editoriali, senza un totale. Il questionario non è validato e non misura intensità clinica, diagnosi o invalidità. Poche occasioni di partecipazione possono ridurre il significato della frequenza."), List.of()),
                            new GuideSection("Supporto", "Cercare una valutazione adeguata", List.of(
                                    "Parlane con il medico di medicina generale, che può valutare il dolore e indirizzarti, quando appropriato, alla rete di terapia del dolore descritta dal Ministero della Salute. Può essere utile portare esempi di limitazioni e risorse che hai osservato.",
                                    "Se il dolore è nuovo, cambia o peggiora, richiedi una valutazione sanitaria; il risultato non indirizza modifiche dei trattamenti. In caso di emergenza sanitaria in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale informativo e non validato. Esplora la frequenza di interferenze riferite negli ultimi sette giorni.",
                    "La guida collega le due aree alle attività e ai contesti di vita, riconoscendo il ruolo degli adattamenti e offrendo indicazioni per il confronto con i servizi sanitari italiani.",
                    List.of(
                            new GuideReference("Validazione della versione italiana del Brief Pain Inventory nei pazienti con dolore cronico — Bonezzi e colleghi (2002)", "https://pubmed.ncbi.nlm.nih.gov/12244292/", "Studio psicometrico in 113 pazienti italiani con dolore cronico non oncologico. Distingue intensità e interferenze; le aree e i punteggi originali non sono trasferiti."),
                            new GuideReference("La rete di terapia del dolore — Ministero della Salute", "https://www.salute.gov.it/new/it/tema/cure-palliative-e-terapia-del-dolore/la-rete-di-terapia-del-dolore/", "Informazioni istituzionali italiane sull'accesso alla rete tramite il medico di medicina generale e sulla continuità assistenziale."),
                            new GuideReference("Calibration and Validation of the Dutch-Flemish PROMIS Pain Interference Item Bank in Patients with Chronic Pain — Crins e colleghi (2015)", "https://doi.org/10.1371/journal.pone.0134094", "Studio su 1085 pazienti olandesi con dolore cronico. Calibra un'altra misura dell'interferenza con supporto per unidimensionalità; nessuna norma o soglia trasferita."),
                            new GuideReference("Development of a PROMIS item bank to measure pain interference — Amtmann e colleghi (2010)", "https://pmc.ncbi.nlm.nih.gov/articles/PMC2916053/", "Sviluppo di una misura dell'interferenza che comprende attività fisiche, mentali e sociali; non attribuisce validità agli item originali dell'app."),
                            new GuideReference("Chronic pain (primary and secondary) in over 16s — NICE NG193 (2021)", "https://www.nice.org.uk/guidance/ng193/chapter/Recommendations", "Linea guida per valutazione centrata sulla persona, impatto sulle attività e rivalutazione delle variazioni dei sintomi. Le indicazioni terapeutiche richiedono valutazione clinica."),
                            new GuideReference("Definitions of Chronic Pain Syndromes — IASP", "https://www.iasp-pain.org/advocacy/definitions-of-chronic-pain-syndromes/", "Definizioni di dolore persistente o ricorrente oltre tre mesi e distinzione delle condizioni croniche; non autorizzano classificazione tramite autorisposte."))
            ),
            new InformationGuide(
                    "noia-attivita-quotidiane", "noia-attivita-quotidiane",
                    "Noia nelle attività quotidiane",
                    "Noia nelle attività quotidiane: interesse, attenzione e percezione del tempo",
                    "Noia nelle attività quotidiane | Spazio Test",
                    "Come riconoscere la noia situazionale e distinguere interesse, attenzione e vissuto del tempo.",
                    "Durante un'attività può capitare di desiderare maggiore coinvolgimento e di sentire il tempo passare lentamente. La guida esplora queste esperienze e il ruolo delle situazioni in cui si presentano.",
                    List.of(
                            new GuideSection("In breve", "La noia come esperienza situazionale", List.of(
                                    "La noia può emergere quando è difficile trovare coinvolgimento soddisfacente in ciò che si sta facendo. Si distingue dalla disposizione abituale ad annoiarsi, che riguarda una tendenza valutata in situazioni diverse.",
                                    "La noia può accompagnarsi a disinteresse, difficoltà a mantenere l'attenzione e vissuti di tempo che sembra dilatarsi. Questi aspetti possono presentarsi in combinazioni differenti."), List.of()),
                            new GuideSection("Le evidenze", "Come è stata studiata", List.of(
                                    "Nel 2017 Craparo e colleghi hanno studiato la MSBS in 690 studenti universitari italiani di età compresa tra 18 e 50 anni. Lo studio sostiene la struttura della scala tradotta. Il campione studentesco limita la generalizzazione.",
                                    "Alda e colleghi hanno studiato la MSBS in 303 utenti delle cure primarie in Spagna. La misura originale descrive cinque componenti, comprese due relative all'attivazione; il questionario di Spazio Test usa tre sole aree editoriali riferite a episodi recenti."), List.of()),
                            new GuideSection("Contesti", "Attenzione, interesse e condizioni concrete", List.of(
                                    "Il modello di Westgate e Wilson considera la relazione fra richieste di attenzione, risorse disponibili e significato dell'attività. Un compito può sembrare poco coinvolgente perché è troppo ripetitivo oppure troppo impegnativo; la situazione concreta conta.",
                                    "La noia può presentarsi anche in attività che hanno valore per te. La frequenza riferita non esprime una capacità attentiva generale, né coincide con la presenza mentale, la motivazione o la perdita diffusa del piacere."), List.of()),
                            new GuideSection("Il risultato", "Tre frequenze nelle ultime due settimane", List.of(
                                    "Le dodici domande originali chiedono con quale frequenza hai riconosciuto aspetti della noia: disinteresse, difficoltà nel mantenere il filo e percezione del tempo. Non misurano lo stato nell'istante di compilazione.",
                                    "Le barre e le fasce sono editoriali, il questionario non è validato e le aree restano separate. La frequenza dipende anche dalle occasioni in cui hai svolto attività o atteso; nessun risultato descrive quanto sei interessante o capace."), List.of()),
                            new GuideSection("Supporto", "Osservare occasioni e bisogni", List.of(
                                    "Può essere utile notare quali attività, momenti e condizioni accompagnano gli episodi e considerare se sono possibili pause, variazioni del compito o modi diversi di partecipare, nel rispetto dei vincoli della propria situazione.",
                                    "Se l'interesse per attività prima piacevoli si riduce diffusamente, oppure le difficoltà persistono o limitano la vita quotidiana, puoi confrontarti con il medico o uno psicologo indipendentemente dal profilo. In caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale informativo e non validato. Descrive episodi riferiti nelle ultime due settimane.",
                    "La guida collega le tre aree a situazioni quotidiane concrete e distingue l'esperienza riferita di noia da una tendenza stabile, considerando il margine di scelta e le occasioni di coinvolgimento.",
                    List.of(
                            new GuideReference("Validation of the Italian version of the Multidimensional State Boredom Scale (MSBS) — Craparo e colleghi (2017)", "https://www.clinicalneuropsychiatry.org/download/validation-of-the-italian-version-of-the-multidimensional-state-boredom-scale-msbs/", "Validazione italiana della MSBS su 690 studenti universitari, tra 18 e 50 anni. Sostiene lo studio distinto dei vissuti della noia di stato, senza validare questi item."),
                            new GuideReference("Validation of the Spanish version of the Multidimensional State Boredom Scale (MSBS) — Alda e colleghi (2015)", "https://doi.org/10.1186/s12955-015-0252-2", "Studio psicometrico in 303 utenti delle cure primarie spagnole. Esamina la struttura a cinque fattori della MSBS; il campione e la misura differiscono da quelli dell'app."),
                            new GuideReference("Development and validation of the multidimensional state boredom scale — Fahlman e colleghi (2013)", "https://pubmed.ncbi.nlm.nih.gov/21903683/", "Sviluppo della MSBS con analisi su campioni indipendenti e confronti sperimentali. Distingue disinteresse, attenzione, percezione temporale e attivazione."),
                            new GuideReference("Boring thoughts and bored minds: The MAC model of boredom and cognitive engagement — Westgate e Wilson (2018)", "https://pubmed.ncbi.nlm.nih.gov/29963873/", "Modello teorico con riscontri empirici su attenzione e significato nell'esperienza di noia; considera richieste troppo basse o alte. Non permette inferenze causali sul singolo."))
            ),
            new InformationGuide(
                    "equita-percepita-lavoro", "equita-percepita-lavoro",
                    "Equità percepita al lavoro",
                    "Equità percepita al lavoro: giustizia organizzativa, decisioni e rispetto",
                    "Equità percepita al lavoro | Spazio Test",
                    "Quattro aspetti della giustizia organizzativa percepita e delle decisioni sul lavoro.",
                    "La percezione di equità può riguardare gli esiti delle decisioni, il modo in cui sono prese e le interazioni che le accompagnano. La guida aiuta a riflettere su episodi e condizioni concrete.",
                    List.of(
                            new GuideSection("In breve", "Quattro aspetti della giustizia organizzativa", List.of(
                                    "La ricerca distingue equità distributiva, procedurale, interpersonale e informativa. La prima riguarda la ripartizione di risorse, oneri e riconoscimenti. La seconda riguarda i criteri e le modalità usate nelle decisioni.",
                                    "Le interazioni possono essere percepite come rispettose o poco rispettose. Le informazioni possono essere più o meno accessibili e utili: si tratta di aspetti distinti, anche quando si presentano nello stesso episodio."), List.of()),
                            new GuideSection("Studi italiani ed europei", "Come si studia la percezione di equità", List.of(
                                    "Spagnoli e colleghi hanno studiato la versione italiana della OJS nel 2017, trovando sostegno per quattro dimensioni; anche un modello di secondo ordine ha mostrato adattamento adeguato. Studi sulla versione tedesca hanno esplorato le relazioni con comportamenti dei supervisori e atteggiamenti dei dipendenti.",
                                    "Magnavita e colleghi hanno osservato associazioni con stress e salute in 218 operatori di un ospedale del Lazio. Il disegno trasversale e il contesto settoriale limitano le conclusioni sul singolo caso."), List.of()),
                            new GuideSection("Contesti", "Decisioni, norme e risorse", List.of(
                                    "Una scelta può essere percepita come adeguata nel risultato ma poco chiara nei criteri. Può essere utile distinguere informazioni effettivamente ricevute, occasioni di partecipazione e interpretazioni personali.",
                                    "La revisione di Adamovic richiama anche il ruolo del gruppo e del contesto culturale. Le percezioni individuali non accertano legalità, intenzioni, discriminazione o qualità complessiva dell'organizzazione."), List.of()),
                            new GuideSection("Il risultato", "Quattro aree e nessun totale", List.of(
                                    "Il questionario originale usa sedici domande riferite alle ultime quattro settimane per descrivere quattro insiemi di riscontri percepiti. Le barre e le fasce sono editoriali e il questionario non è validato.",
                                    "Una frequenza contenuta può riflettere anche poche occasioni di osservare le decisioni. Le risposte non certificano la correttezza dell'organizzazione; una situazione specifica può essere rilevante indipendentemente dal profilo."), List.of()),
                            new GuideSection("Supporto", "Riflettere sui riscontri concreti", List.of(
                                    "Se è utile e possibile, annota per uso personale l'episodio, ciò che è stato comunicato e quali informazioni avresti desiderato. Valuta in un contesto sicuro la possibilità di confrontarti con una persona fidata o una rappresentanza dei lavoratori.",
                                    "Se le difficoltà incidono sul benessere, confrontati con un professionista qualificato. Il questionario non sostituisce una valutazione sul lavoro; in caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale informativo e non validato. Esplora la prospettiva del lavoratore su quattro aspetti di equità percepita.",
                    "La guida collega le quattro dimensioni a decisioni e riscontri osservabili, considerando i limiti di accesso alle informazioni e la differenza tra esperienza individuale e situazione organizzativa.",
                    List.of(
                            new GuideReference("Psychometric properties of the Italian version of Colquitt’s Organizational Justice Scale (OJS) — Spagnoli e colleghi (2017)", "https://doi.org/10.1108/IJOA-01-2017-1113", "Studio psicometrico della traduzione italiana: sostiene quattro dimensioni; anche il modello di secondo ordine ha ottenuto adattamento adeguato. Non valida le domande originali."),
                            new GuideReference("Organizational Justice and Health: A Survey in Hospital Workers — Magnavita e colleghi (2022)", "https://doi.org/10.3390/ijerph19159739", "Studio trasversale su 218 operatori in un ospedale del Lazio; associazioni tra percezioni, stress e salute. Nessuna causalità o generalizzazione individuale."),
                            new GuideReference("Test of the Construct and Criteria Validity of a German Measure of Organizational Justice — Streicher e colleghi (2008)", "https://doi.org/10.1027/1015-5759.24.2.131", "Due studi sulla versione tedesca e sulle relazioni con percezioni dei supervisori e atteggiamenti dei lavoratori; non trasferiscono norme o punteggi italiani."),
                            new GuideReference("Organizational justice research: A review, synthesis, and research agenda — Adamovic (2023)", "https://doi.org/10.1111/emre.12564", "Revisione semi-sistematica del campo: descrive prospettive individuali, di gruppo e organizzative e il ruolo del contesto culturale; selezione non esaustiva."))
            ),
            new InformationGuide(
                    "conflitto-lavoro-famiglia", "conflitto-lavoro-famiglia",
                    "Conflitto tra lavoro e famiglia",
                    "Conflitto tra lavoro e famiglia: riconoscere le interferenze tra ruoli",
                    "Conflitto tra lavoro e famiglia: guida | Spazio Test",
                    "Due direzioni di interferenza tra lavoro e famiglia, con attenzione a tempo, tensione e risorse.",
                    "Quando richieste lavorative e familiari si sovrappongono, trovare spazio per entrambe può richiedere sforzo. La guida esplora il vissuto concreto e le condizioni che lo accompagnano.",
                    List.of(
                            new GuideSection("In breve", "Due direzioni di interferenza", List.of(
                                    "Le richieste di lavoro possono limitare le occasioni e le responsabilità familiari. Anche esigenze familiari possono ridurre il tempo o l'attenzione disponibili per il lavoro.",
                                    "Le due direzioni possono presentarsi insieme o in periodi diversi. La ricerca distingue anche forme legate al tempo, alla tensione e ai comportamenti richiesti dai ruoli."), List.of()),
                            new GuideSection("Le evidenze", "Studi italiani ed europei", List.of(
                                    "Lo studio italiano di Loscalzo e colleghi ha esaminato la struttura della WFCS in 684 adulti, in prevalenza del Centro e Sud Italia. Ha sostenuto una struttura a sei fattori che incrocia tre forme di interferenza e due direzioni.",
                                    "Una meta-analisi di Amstad e colleghi ha trovato associazioni tra entrambe le direzioni e diversi esiti lavorativi, familiari e generali. Non permette di attribuire una causa o prevedere il singolo caso."), List.of()),
                            new GuideSection("Contesti", "Tempo, tensione e risorse", List.of(
                                    "Turni, spostamenti, orari poco modificabili, responsabilità domestiche e necessità di assistenza possono rendere più difficile conciliare i compiti. La ricerca prospettica nei Paesi Bassi e le indagini europee sulle condizioni di lavoro invitano a considerare queste circostanze.",
                                    "L'interferenza percepita può cambiare senza che cambino l'affetto per i familiari o l'interesse per il lavoro. Il recupero fuori dal lavoro, il carico di cura e il sostegno percepito sono aspetti collegati con finalità di osservazione differenti."), List.of()),
                            new GuideSection("Il risultato", "Interpretare separatamente le aree", List.of(
                                    "Il questionario originale riguarda le ultime quattro settimane con dieci domande riferite alle interferenze temporali e di tensione. Si rivolge ad adulti con entrambi gli ambiti presenti, anche senza figli.",
                                    "Le due barre riassumono frequenze riferite con fasce editoriali. Non viene mostrato un totale; la restituzione non valida la qualità della relazione o della prestazione lavorativa e non comprende tutte le forme del costrutto."), List.of()),
                            new GuideSection("Supporto", "Esplorare le possibilità di conciliazione", List.of(
                                    "Può essere utile individuare situazioni ricorrenti, distinguere responsabilità modificabili e vincoli materiali, e discutere accordi sostenibili con chi condivide gli impegni o con il datore di lavoro quando possibile.",
                                    "Se la difficoltà persiste o limita il benessere, puoi cercare supporto professionale, organizzativo o sociale indipendentemente dal risultato. In caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale informativo e non validato. Riguarda le interferenze percepite tra lavoro e famiglia.",
                    "La guida usa la distinzione direzionale per collegare le risposte a episodi concreti, mettendo in luce il ruolo di orari, condivisione degli impegni e condizioni materiali.",
                    List.of(
                            new GuideReference("Work–Family Conflict Scale: Psychometric Properties of the Italian Version — Loscalzo e colleghi (2019)", "https://doi.org/10.1177/2158244019861495", "Studio psicometrico su 684 adulti prevalentemente italiani, con maggiore rappresentazione del Centro-Sud. Sostiene la distinzione tra direzioni e forme, senza validare gli item dell'app."),
                            new GuideReference("Antecedents and consequences of work-family conflict: a prospective cohort study — Jansen e colleghi (2003)", "https://pubmed.ncbi.nlm.nih.gov/12769054/", "Studio prospettico su lavoratori nei Paesi Bassi. Informa il ruolo di orari, richieste domestiche e sostegno, senza spiegare la causa del singolo caso."),
                            new GuideReference("A meta-analysis of work-family conflict and various outcomes — Amstad e colleghi (2011)", "https://pubmed.ncbi.nlm.nih.gov/21280939/", "Meta-analisi di 427 dimensioni di effetto in due direzioni. Sostiene una lettura distinta delle interferenze e delle associazioni con esiti lavorativi e familiari."),
                            new GuideReference("European Working Conditions Telephone Survey — Eurofound (2021)", "https://www.eurofound.europa.eu/en/surveys-and-data/surveys/european-working-conditions-survey/ewcts-2021", "Indagine comparativa europea sulle condizioni di lavoro, inclusi orari e conciliazione. Il contesto del 2021 e le differenze nazionali limitano il trasferimento."))
            ),
            new InformationGuide(
                    "solitudine-emotiva-sociale", "solitudine-emotiva-sociale",
                    "Solitudine emotiva e sociale",
                    "Solitudine emotiva e sociale: legami, appartenenza e sostegno",
                    "Solitudine emotiva e sociale: guida | Spazio Test",
                    "Distinguere solitudine emotiva, solitudine sociale, isolamento e sostegno percepito.",
                    "Ci sono molti modi di essere in relazione. Questa guida esplora la mancanza di vicinanza affettiva e di appartenenza, con attenzione alle possibilità e ai bisogni della persona.",
                    List.of(
                            new GuideSection("In breve", "Il divario tra vicinanza desiderata e vissuta", List.of(
                                    "La solitudine può emergere quando i legami che vivi ti offrono meno connessione di quella che desideri. Può riguardare anche una persona con molti contatti, mentre chi passa molto tempo da solo può essere soddisfatto.",
                                    "La solitudine emotiva riguarda la profondità e l'intimità dei legami. La solitudine sociale riguarda la compagnia e la sensazione di partecipare a una cerchia o comunità. Possono presentarsi separatamente o insieme."), List.of()),
                            new GuideSection("Le evidenze", "Come si studia la solitudine", List.of(
                                    "Due studi italiani sulla misura IPARLS hanno esplorato solitudine interpersonale e adattamento. La prima ricerca comprendeva 688 adulti reclutati per convenienza in Campania, mentre una seconda ha coinvolto 205 adulti. La validazione riguarda quella misura, non le domande originali dell'app.",
                                    "Uno studio dei Paesi Bassi ha esaminato la distinzione tra le due forme di solitudine con una scala breve in sette Paesi, che non includevano l'Italia. L'indagine europea JRC ha raccolto anche dati italiani; i diversi disegni di campionamento richiedono attenzione nel confrontare gli esiti."), List.of()),
                            new GuideSection("Contesti", "Perché il vissuto può cambiare", List.of(
                                    "Un trasferimento, un lutto, orari difficili, disabilità, distanza geografica o ambienti poco accoglienti possono ridurre le occasioni di essere in relazione. Una preferenza per la tranquillità e una mancanza vissuta di connessione sono esperienze diverse.",
                                    "L'isolamento descrive caratteristiche osservabili della rete, mentre la solitudine descrive un vissuto. Il supporto sociale percepito riguarda la disponibilità attesa di aiuto; qui interessa quanto senti mancare un tipo di connessione."), List.of()),
                            new GuideSection("Leggere il risultato", "Due aree distinte senza una misura totale", List.of(
                                    "Le dieci frasi chiedono la frequenza riferita nelle ultime quattro settimane. Le due barre rappresentano quanto hai riconosciuto esperienze di solitudine emotiva e sociale rispettivamente. Le fasce sono editoriali e il questionario originale non è validato.",
                                    "Puoi ripensare ai contesti in cui avresti desiderato una vicinanza diversa o la possibilità di partecipare. Una differenza tra barre non indica una causa, una carenza personale o la qualità oggettiva dei tuoi rapporti."), List.of()),
                            new GuideSection("Supporto", "Dare spazio al bisogno di connessione", List.of(
                                    "Il rapporto OMS sulla connessione sociale invita a considerare sia le possibilità individuali sia le condizioni che rendono gli incontri accessibili. Può essere utile individuare un'occasione sostenibile di contatto, un gruppo legato a un interesse o una persona con cui condividere un vissuto, rispettando i propri tempi e confini.",
                                    "Se la solitudine diventa persistente o dolorosa, puoi discuterne con il medico o uno psicologo indipendentemente dal risultato. In caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato. Descrive esperienze riferite di solitudine nelle ultime quattro settimane.",
                    "La guida collega la distinzione tra due forme di solitudine a esempi di riflessione sulle occasioni di connessione ed esplicita il confine con i contenuti sul supporto sociale.",
                    List.of(
                            new GuideReference("The Relationship Between Loneliness and Psychological Adjustment: Validation of the Italian Version of the IPARLS — Senese e colleghi (2021)", "https://doi.org/10.3389/fpsyg.2021.655410", "Due studi italiani su solitudine interpersonale e adattamento. La validazione IPARLS su adulti campani informa il vissuto soggettivo, non questa struttura né i punteggi."),
                            new GuideReference("The De Jong Gierveld short scales for emotional and social loneliness — De Jong Gierveld e Van Tilburg (2010)", "https://doi.org/10.1007/s10433-010-0144-6", "Analisi di due dimensioni su campioni di adulti di sette Paesi, inclusi Paesi europei. La struttura studiata riguarda una scala diversa e non fornisce norme italiane."),
                            new GuideReference("EU Loneliness Survey — Commissione europea, Joint Research Centre", "https://joint-research-centre.ec.europa.eu/scientific-activities/survey-methods-and-analysis-centre/loneliness/eu-loneliness-survey_en", "Indagine europea sulla solitudine con campioni a reclutamento diverso, incluso un campione italiano nel disegno EU4. Informa il contesto, senza trasferire stime individuali."),
                            new GuideReference("From loneliness to social connection — WHO Commission on Social Connection (2025)", "https://www.who.int/groups/commission-on-social-connection/report", "Rapporto istituzionale internazionale che distingue disconnessione soggettiva, isolamento e aspetti delle relazioni e discute azioni di sostegno."))
            ),
            new InformationGuide(
                    "carico-caregiver-familiare", "carico-caregiver-familiare",
                    "Carico del caregiver familiare",
                    "Carico del caregiver familiare nella demenza: tempo, fatica e sostegno",
                    "Carico del caregiver familiare nella demenza: guida | Spazio Test",
                    "Come osservare il carico quotidiano nell'assistenza a un familiare con demenza e orientarsi verso il sostegno.",
                    "Assistere un familiare con demenza può cambiare la giornata di chi se ne occupa. Questa guida aiuta a nominare i vincoli di tempo, la fatica fisica e le rinunce a incontri o interessi per parlarne con chi può offrire sostegno.",
                    List.of(
                            new GuideSection("In breve", "Che cosa osserva il carico della cura", List.of(
                                    "Prestare assistenza può occupare tempo, richiedere energie fisiche e ridurre le occasioni per attività che contano. Il questionario riguarda adulti che assistono regolarmente un familiare con demenza a casa o nella comunità.",
                                    "Le domande si riferiscono a un solo familiare e alle ultime quattro settimane. Offrono spunti per descrivere esigenze concrete a chi può condividere la cura o organizzare un sostegno."), List.of()),
                            new GuideSection("Le evidenze", "Che cosa sappiamo dai campioni studiati", List.of(
                                    "Uno studio italiano ha studiato più aspetti del carico in 419 coppie di persone con demenza e caregiver, reclutate in 16 centri geriatrici. Le tre aree editoriali dell'app selezionano una parte di quelle esperienze e usano domande originali.",
                                    "Nel confronto osservazionale tra campioni italiani e svedesi, l'uso dei servizi e il tempo di assistenza differivano. Le caratteristiche delle persone e le modalità di rilevazione non erano identiche. Il confronto non spiega il carico di una singola persona."), List.of()),
                            new GuideSection("Il contesto", "Assistenza, risorse e possibilità di riposo", List.of(
                                    "Organizzare appuntamenti e tenersi disponibili può frammentare la giornata anche quando non si presta assistenza continua. Convivenza, condizioni di salute, aiuti di altri familiari e servizi raggiungibili possono cambiare il margine per una pausa.",
                                    "Il carico qui riguarda compiti di assistenza informale. Lo stress percepito descrive richieste più generali e il burnout lavorativo si riferisce al lavoro. Le domande non permettono di trarre conclusioni sulla relazione con il familiare."), List.of()),
                            new GuideSection("Leggere il risultato", "Tre aree da leggere separatamente", List.of(
                                    "Le barre mostrano la frequenza riferita per vincoli di tempo, fatica fisica e spazio per relazioni e interessi. Le fasce sono editoriali e il questionario originale non è validato.",
                                    "Puoi partire da un esempio concreto: un rientro anticipato, un compito fisicamente faticoso o un'attività che vorresti riprendere. Anche una difficoltà isolata merita attenzione."), List.of()),
                            new GuideSection("Supporto", "A chi portare queste osservazioni", List.of(
                                    "Se l'assistenza interferisce con salute, riposo o attività importanti, puoi discuterne con il medico di famiglia, il CDCD o i servizi sociali del territorio. Puoi chiedere quali possibilità di formazione, sostegno o sollievo siano disponibili nella tua zona.",
                                    "La linea guida italiana prevede il coinvolgimento del familiare e sostegno adattato alle esigenze di chi assiste. Puoi chiedere un confronto indipendentemente dal risultato. In caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato per adulti che assistono un familiare con demenza. Le risposte descrivono esperienze delle ultime quattro settimane.",
                    "La guida collega tre aspetti concreti del carico a domande da portare a un colloquio e distingue le osservazioni personali dagli esiti degli studi.",
                    List.of(
                            new GuideReference("The Caregiver Burden Inventory in evaluating the burden of caregivers of elderly demented patients — Marvardi e colleghi (2005)", "https://pubmed.ncbi.nlm.nih.gov/15847122/", "Studio trasversale italiano su 419 coppie di persone con demenza e caregiver in 16 centri geriatrici. Informa la distinzione tra aspetti del carico, senza convalidare gli item dell'app."),
                            new GuideReference("Diagnosi e trattamento di demenza e Mild Cognitive Impairment — SNLG ISS (2024)", "https://www.salute.gov.it/new/it/tema/demenze/linee-guida-sulla-diagnosi-e-trattamento-di-demenza-e-mild-cognitive-impairment/", "Inquadra in Italia il coinvolgimento del caregiver, la formazione e il sostegno personalizzato nella presa in carico."),
                            new GuideReference("Utilization of Formal and Informal Care by Community-Living People with Dementia — Chiatti e colleghi (2018)", "https://doi.org/10.3390/ijerph15122679", "Il confronto osservazionale tra campioni italiani e svedesi informa il ruolo dei servizi e del tempo di assistenza. Campioni e misure differiscono tra Paesi."),
                            new GuideReference("Dementia: assessment, management and support — NICE NG97 (2018)", "https://www.nice.org.uk/guidance/ng97/chapter/recommendations", "Le raccomandazioni per i caregiver sostengono formazione e supporto adattati ai bisogni. I percorsi di accesso descritti sono britannici."))
            ),
            new InformationGuide(
                    "stress-percepito", "stress-percepito",
                    "Stress percepito",
                    "Stress percepito: richieste quotidiane e margine di gestione",
                    "Stress percepito: guida | Spazio Test",
                    "Che cosa significa percepire le richieste quotidiane come pressanti, imprevedibili o difficili da gestire. Evidenze e limiti del questionario.",
                    "Lo stress percepito riguarda il modo in cui si vivono le richieste rispetto alle possibilità disponibili. Carico, cambiamenti e margine di risposta possono variare tra persone e periodi senza indicare un difetto personale.",
                    List.of(
                            new GuideSection("In breve", "Che cosa osserva lo stress percepito", List.of(
                                    "La ricerca distingue gli eventi o le condizioni che richiedono un adattamento dal modo in cui una persona li valuta e dalle risposte che ne seguono. Due persone possono vivere richieste simili in contesti e con risorse diverse.",
                                    "Il nostro questionario osserva tre aspetti riferiti nelle ultime quattro settimane: carico concentrato, imprevisti e margine percepito di gestione. Sono aree editoriali, non sottoscale validate."), List.of()),
                            new GuideSection("Evidenze italiane ed europee", "Che cosa mostrano gli studi", List.of(
                                    "La Perceived Stress Scale (PSS) è stata studiata in 649 lavoratori precari italiani e, in un'altra versione italiana, in 1179 insegnanti durante la pandemia. In questi campioni il modello a due fattori della PSS ha trovato maggiore sostegno di quello a un fattore. I risultati riguardano quella scala e quei gruppi, non i dodici item originali di Spazio Test.",
                                    "Uno studio francese in lavoratori e una revisione fattoriale internazionale mostrano che lingua, campione e struttura della misura richiedono attenzione. Non esistono norme italiane generali per questo questionario dell'app e le sue tre aree non riproducono i fattori PSS."), List.of()),
                            new GuideSection("Contesti", "Le richieste non dipendono solo dalla persona", List.of(
                                    "Lavoro, studio, cura, salute, denaro, alloggio e accesso al sostegno possono influire su carico e possibilità di scelta. Un'area con risposte frequenti non dimostra incapacità di organizzarsi o una causa individuale.",
                                    "La frequenza delle risposte descrive il periodo osservato. Non conta gli eventi e non stabilisce quanto sia oggettivamente difficile una situazione."), List.of()),
                            new GuideSection("Distinzioni", "Ansia, burnout e recupero", List.of(
                                    "Stress percepito e ansia possono sovrapporsi nell'esperienza, ma questo test non identifica un disturbo d'ansia. Il burnout, secondo l'OMS, riguarda specificamente lo stress cronico nel contesto occupazionale; il questionario qui include anche la vita fuori dal lavoro e non lo determina.",
                                    "Il test sul recupero dopo il lavoro osserva esperienze nel tempo fuori dai turni. La presenza di pause o di pressione quotidiana non basta, da sola, a descrivere la salute o il bisogno di sostegno."), List.of()),
                            new GuideSection("Leggere i risultati", "Tre aree senza punteggio totale", List.of(
                                    "Le dodici frasi chiedono la frequenza nelle ultime quattro settimane. Le barre restano nell'ordine carico, imprevisti e margine percepito; una barra più alta indica solo più risposte frequenti a quelle frasi.",
                                    "Le fasce e i quattro profili sono editoriali. Non sono norme, percentili, diagnosi, previsioni o misure della capacità di gestire la vita; differenze piccole tra aree non vanno trasformate in una classifica."), List.of()),
                            new GuideSection("Supporto", "Quando confrontarsi", List.of(
                                    "Se pressione o sofferenza persistono, interferiscono con la vita o sembrano difficili da sostenere, puoi parlarne con il medico o un professionista indipendentemente dal profilo. Anche rivedere richieste, sostegno e condizioni materiali può essere utile senza attribuirsi una colpa.",
                                    "Il questionario non valuta urgenze; in caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato su esperienze riferite di stress percepito; nessuna diagnosi, norma o valutazione della capacità personale.",
                    "La guida distingue richieste, valutazione soggettiva e contesto, e chiarisce perché le validazioni PSS non si trasferiscono agli item originali dell'app.",
                    List.of(
                            new GuideReference("Psychometric evaluation of three versions of the Italian Perceived Stress Scale — Mondo, Sechi e Cabras", "https://doi.org/10.1007/s12144-019-0132-8", "Studio italiano pubblicato nel 2021 su 649 lavoratori precari; struttura della PSS, non delle tre aree editoriali dell'app."),
                            new GuideReference("Evaluation of the psychometric properties of the Italian PSS-10 in teachers — Messineo e Tosto", "https://doi.org/10.3389/fpsyg.2023.1330789", "Studio italiano del 2024 su 1179 insegnanti durante la pandemia; campione specifico e item diversi."),
                            new GuideReference("Psychometric properties of the French versions of the Perceived Stress Scale — Lesage, Berjot e Deschamps", "https://pubmed.ncbi.nlm.nih.gov/22528542/", "Studio francese del 2012 in lavoratori; non fornisce norme italiane o struttura per l'app."),
                            new GuideReference("A global measure of perceived stress — Cohen, Kamarck e Mermelstein", "https://pubmed.ncbi.nlm.nih.gov/6668417/", "Studio fondativo del 1983 sulla valutazione delle situazioni come stressanti; nessun item o punteggio è copiato."),
                            new GuideReference("A systematic review and meta-analytic confirmatory factor analysis of the perceived stress scale — Yılmaz Koğar e Koğar", "https://doi.org/10.1002/smi.3285", "Revisione del 2024 su 76 campioni PSS-10/14; il modello a due fattori non valida le aree originali dell'app."),
                            new GuideReference("Best practices for stress measurement — Crosswell e Lockwood", "https://doi.org/10.1177/2055102920933072", "Revisione metodologica del 2020: distingue esposizione, valutazione e risposta senza certificare questa misura."),
                            new GuideReference("Burn-out an occupational phenomenon — OMS", "https://www.who.int/standards/classifications/frequently-asked-questions/burn-out-an-occupational-phenomenon", "Chiarimento istituzionale ICD-11 sui confini occupazionali del burnout, non soglia per lo stress percepito."))
            ),
            new InformationGuide(
                    "sonno-riposo", "sonno-riposo",
                    "Sonno e riposo",
                    "Sonno e riposo: tempo, continuità e sonnolenza",
                    "Sonno e riposo: guida | Spazio Test",
                    "Come leggere tempo disponibile, esperienza del sonno e sonnolenza durante la giornata, con i limiti di un questionario informativo.",
                    "Il sonno non si riassume in un numero di ore. Tempo disponibile, addormentamento, risvegli e sensazione di ristoro possono cambiare per motivi diversi e meritano una lettura separata.",
                    List.of(
                            new GuideSection("In breve", "Tre aspetti del sonno riferito", List.of(
                                    "La ricerca sulla salute del sonno considera più dimensioni oltre la durata. Le nostre tre aree editoriali osservano tempo e orari disponibili, esperienza del periodo di sonno, ristoro e sonnolenza durante la giornata.",
                                    "Le dodici domande riguardano le ultime quattro settimane e si applicano anche a chi dorme di giorno. Non stimano quante ore siano state dormite né osservano la respirazione o le fasi del sonno."), List.of()),
                            new GuideSection("Evidenze italiane ed europee", "Che cosa sappiamo e che cosa non trasferiamo", List.of(
                                    "Un'indagine su 3120 adulti italiani ha rilevato che soddisfazione e durata riferite non coincidono sempre e variano con condizioni sociali. Le associazioni osservate non spiegano il singolo caso. La PSQI italiana è stata studiata in cinque piccoli gruppi, mentre lo Sleep Condition Indicator italiano è stato studiato in gruppi clinici: nessuna delle due validazioni riguarda le nostre domande.",
                                    "In Catalogna un'indagine su 4385 persone ha considerato più dimensioni della salute del sonno, escludendo chi lavorava nel turno notturno. Non trasferiamo i punteggi di quella ricerca, né le soglie o i fattori degli strumenti esistenti, alle tre aree dell'app."), List.of()),
                            new GuideSection("Contesto", "Orari, salute e ambiente", List.of(
                                    "Turni, impegni di cura, rumore, abitazione, dolore, farmaci, sostanze e condizioni di salute possono incidere sul tempo disponibile o sull'esperienza del sonno. Uno studio trasversale italiano sui lavoratori mostra differenze riferite tra turnisti e non turnisti, senza stabilire cause individuali.",
                                    "Un orario variabile non equivale automaticamente a insonnia; anche dormire abbastanza ore secondo una regola generale non garantisce di sentirsi riposati. Il questionario non attribuisce responsabilità alla persona."), List.of()),
                            new GuideSection("Distinzioni", "Quando serve una valutazione diversa", List.of(
                                    "L'insonnia persistente richiede una valutazione clinica che consideri storia del sonno e salute, e può usare un diario del sonno. Il nostro profilo non identifica insonnia, apnea, disturbi circadiani o altre condizioni.",
                                    "Russamento forte, pause respiratorie osservate e sonnolenza possono essere motivi per parlarne con un medico. Il test non pone queste domande in modo sufficiente per valutare l'apnea e una risposta bassa non la esclude."), List.of()),
                            new GuideSection("Risultati", "Come leggere le tre aree", List.of(
                                    "Le barre mostrano solo la frequenza riferita degli item di ogni area, nell'ordine tempo, sonno e giornata. Le fasce e i quattro profili sono editoriali: non sono diagnosi, norme, percentili o misure della qualità complessiva del sonno.",
                                    "Un'area alta invita a osservare quelle esperienze e il loro contesto. Un'area bassa non annulla un singolo episodio importante, soprattutto se la sonnolenza ha coinvolto attività che richiedono attenzione."), List.of()),
                            new GuideSection("Supporto", "Quando parlarne", List.of(
                                    "Se il sonno o la sonnolenza interferiscono con la vita, persistono o ti preoccupano, parlane con il medico indipendentemente dal profilo. Annotare per alcuni giorni orari, risvegli e sonnolenza può rendere più concreto il confronto, senza fare autodiagnosi.",
                                    "Se ti assopisci alla guida o durante attività pericolose, interrompile in sicurezza e chiedi un parere medico. In caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato su esperienze riferite di sonno e riposo; nessuna diagnosi o soglia clinica.",
                    "La guida separa vincoli sugli orari, esperienza notturna e sonnolenza, e spiega perché le scale esistenti non validano le domande originali dell'app.",
                    List.of(
                            new GuideReference("Sleep dissatisfaction and insufficient sleep duration in the Italian population — Varghese e colleghi", "https://doi.org/10.1038/s41598-020-72612-4", "Indagine trasversale del 2020 su 3120 adulti italiani: descrive differenze sociali senza stabilire cause individuali."),
                            new GuideReference("Validity of the Italian version of the Pittsburgh Sleep Quality Index — Curcio e colleghi", "https://pubmed.ncbi.nlm.nih.gov/22526760/", "Studio italiano del 2013 in cinque gruppi di dieci persone; valida la PSQI, non i nostri item o le nostre soglie."),
                            new GuideReference("Italian validation of the Sleep Condition Indicator: A clinical screening tool to evaluate Insomnia Disorder — Palagini e colleghi", "https://pubmed.ncbi.nlm.nih.gov/26344179/", "Studio del 2015 in gruppi con insonnia, apnea e controlli; riguarda uno strumento clinico distinto."),
                            new GuideReference("Association between shift work and eating behaviours, sleep quality, and mental health among Italian workers — Lotti e colleghi", "https://doi.org/10.1007/s00394-025-03600-5", "Studio trasversale del 2025 su 322 lavoratori: il turno è un contesto possibile, non una causa dimostrata nel singolo caso."),
                            new GuideReference("Assessing sleep health in a European population — Dalmases e colleghi", "https://doi.org/10.1371/journal.pone.0194495", "Indagine catalana del 2018 su 4385 persone, senza turnisti notturni; non fornisce norme per l'app."),
                            new GuideReference("Sleep health: can we define it? Does it matter? — Buysse", "https://doi.org/10.5665/sleep.3298", "Proposta concettuale del 2014 sulla multidimensionalità del sonno, non validazione delle nostre aree."),
                            new GuideReference("The European Insomnia Guideline — Riemann e colleghi", "https://doi.org/10.1111/jsr.14035", "Linea guida europea del 2023 sulla valutazione e il trattamento dell'insonnia cronica, distinta dal nostro questionario generale."),
                            new GuideReference("Sleep apnea symptoms — NHLBI/NIH", "https://www.nhlbi.nih.gov/health/sleep-apnea/symptoms", "Fonte istituzionale per russamento, pause respiratorie e sonnolenza; i sintomi non bastano per una diagnosi."))
            ),
            new InformationGuide(
                    "confronto-sociale", "confronto-sociale",
                    "Confronto sociale",
                    "Confronto sociale: risultati, opinioni e contesto",
                    "Confronto sociale: significato e test informativo | Spazio Test",
                    "Guida al confronto con gli altri: quando riguarda risultati o opinioni, cosa mostrano gli studi e come leggere risposte descrittive.",
                    "Confrontarsi con gli altri può aiutare a orientarsi, ma il significato dipende dal contesto. Frequenza del confronto e benessere non sono la stessa cosa.",
                    List.of(
                            new GuideSection("In breve", "Che cos'è il confronto sociale", List.of(
                                    "Il confronto sociale usa persone o gruppi come riferimento per valutare capacità, risultati o opinioni. La teoria di Festinger distingue capacità e opinioni; non implica che ogni confronto sia dannoso.",
                                    "Guardare un risultato altrui può offrire informazioni, ispirazione o suscitare disagio. Confrontare opinioni può servire a capire un tema senza dover adottare il parere degli altri."), List.of()),
                            new GuideSection("Evidenze", "Che cosa sappiamo in Italia e in Europa", List.of(
                                    "L'INCOM è stata studiata nei Paesi Bassi e negli Stati Uniti e analizzata anche in Germania. Questi strumenti riguardano un orientamento al confronto e non validano le dieci domande originali di Spazio Test.",
                                    "Uno studio interculturale del 2026 ha riportato un'affidabilità bassa per la sottoscala breve sul confronto di capacità nel campione italiano, escludendolo dalle analisi. Il risultato riguarda quella misura e quel campione, ma invita a non trasferire strutture o norme da altri Paesi."), List.of()),
                            new GuideSection("Contesti", "Online, offline e direzione del confronto", List.of(
                                    "I confronti possono avvenire in famiglia, a scuola, al lavoro e sui social. Le opportunità e la posizione delle persone coinvolte contano. Le domande non separano la direzione verso persone percepite meglio o peggio di sé.",
                                    "Una meta-analisi di esperimenti sui social ha trovato effetti medi negativi dell'esposizione a confronti verso l'alto sulle autovalutazioni e sulle emozioni. Non significa che ogni confronto, online o offline, abbia lo stesso effetto nel singolo caso."), List.of()),
                            new GuideSection("Confini", "Che cosa il test non misura", List.of(
                                    "La FOMO riguarda il timore di restare fuori da esperienze, l'autostima la valutazione di sé, il perfezionismo gli standard e il camaleonte sociale l'adattamento della propria espressione. Possono coesistere con il confronto, ma non sono deducibili dalla sua frequenza.",
                                    "Le domande non misurano motivi, umore successivo, interferenza, soddisfazione o conformismo. Un confronto raro può pesare molto e un confronto frequente può essere utile."), List.of()),
                            new GuideSection("Risultati", "Come leggere le due aree", List.of(
                                    "Le barre descrivono soltanto frequenze riferite di confronto su risultati e opinioni nelle ultime quattro settimane. Fasce e profili sono editoriali: non sono diagnosi, norme, percentili o misure del benessere. Non esiste un totale di confronto interpretabile.",
                                    "Se hai avuto poche opportunità di confronto, le risposte possono essere basse. Se ne hai avute molte, possono essere alte senza indicare un problema. Osserva episodi concreti, contesto e significato personale."), List.of()),
                            new GuideSection("Supporto", "Quando parlarne", List.of(
                                    "Se il confronto con gli altri ti preoccupa, persiste in situazioni che vorresti vivere diversamente o interferisce con le tue scelte e relazioni, puoi parlarne con uno psicologo o psicoterapeuta indipendentemente dal profilo.",
                                    "Osservare quando il confronto informa e quando porta a svalutarsi può aiutare a formulare una domanda più precisa, senza trarre una diagnosi dalle risposte."), List.of())
                    ),
                    "Questionario originale e non validato sulla frequenza riferita di confronti su risultati e opinioni; nessuna diagnosi o classificazione personale.",
                    "La guida distingue l'atto di confronto dai possibili effetti e documenta i limiti di trasferibilità italiana delle misure esistenti.",
                    List.of(
                            new GuideReference("Mapping the social contours of social comparison orientation — Grönroos e colleghi", "https://doi.org/10.1016/j.actpsy.2026.107491", "Studio interculturale 2026: bassa affidabilità della sottoscala breve di capacità in Italia; non riguarda il test originale dell'app."),
                            new GuideReference("Individual Differences in Social Comparison and its Consequences for Life Satisfaction — Schneider e Schupp", "https://doi.org/10.1007/s11205-012-0227-1", "Studio tedesco INCOM su 1058 partecipanti; struttura e norme non trasferibili."),
                            new GuideReference("Individual differences in social comparison — Gibbons e Buunk", "https://pubmed.ncbi.nlm.nih.gov/9972558/", "Sviluppo INCOM in Stati Uniti e Paesi Bassi; informa il costrutto, non valida gli item originali."),
                            new GuideReference("A Theory of Social Comparison Processes — Festinger", "https://doi.org/10.1177/001872675400700202", "Teoria fondativa 1954 sul confronto di capacità e opinioni, non uno studio di validazione dell'app."),
                            new GuideReference("A Meta-Analysis of the Effects of Social Media Exposure to Upward Comparison Targets — McComb, Vanman e Tobin", "https://doi.org/10.1080/15213269.2023.2180647", "Sintesi sperimentale di 48 articoli sui confronti online verso l'alto; gli effetti medi non valgono per ogni confronto."))
            ),
            new InformationGuide(
                    "stili-decisionali", "stili-decisionali",
                    "Stili decisionali",
                    "Stili decisionali: analisi, impressioni, consigli e tempi della scelta",
                    "Stili decisionali: come prendiamo le decisioni | Spazio Test",
                    "Guida alle modalità decisionali, alle evidenze italiane ed europee e ai limiti del test informativo.",
                    "Prendere una decisione può voler dire cercare informazioni, ascoltare un'impressione, chiedere consiglio, attendere o scegliere rapidamente. Le stesse persone possono usare modalità diverse secondo la situazione.",
                    List.of(
                            new GuideSection("In breve", "Cinque modalità, non cinque tipi di persona", List.of(
                                    "La ricerca sul General Decision-Making Style distingue un approccio razionale, intuitivo, dipendente, evitante e spontaneo. Qui usiamo termini più descrittivi: esame delle alternative, impressioni, consultazione, rinvio e scelta rapida.",
                                    "Sono modi possibili di affrontare scelte, non identità fisse o diagnosi. Analizzare e ascoltare un'impressione possono coesistere; chiedere un consiglio non significa rinunciare alla decisione."), List.of()),
                            new GuideSection("Ricerca italiana", "Che cosa sostiene la cornice", List.of(
                                    "Gambetti e colleghi hanno studiato la struttura del GDMS in italiano e riportato un adattamento a cinque fattori. Uno studio italiano del GDMS-R su 500 studenti di scuola secondaria ha esaminato le stesse cinque modalità in adolescenza.",
                                    "Le due ricerche riguardano strumenti e campioni specifici. Non forniscono norme per gli adulti italiani né convalidano le venti domande originali di questa app."), List.of()),
                            new GuideSection("Ricerca europea", "Le modalità possono essere correlate", List.of(
                                    "Una validazione spagnola ha sostenuto cinque fattori correlati e ha esaminato l'invarianza per sesso. Due item della scala studiata sono stati eliminati durante le analisi: anche in strumenti consolidati, struttura e formulazioni vanno verificate empiricamente.",
                                    "Le associazioni riportate tra stili, coping e personalità sono di gruppo. Non spiegano perché una persona abbia preso una scelta specifica e non dimostrano che una modalità sia sempre la migliore."), List.of()),
                            new GuideSection("Contesto", "Quando tempo e possibilità cambiano la scelta", List.of(
                                    "Una scelta urgente può richiedere rapidità; una scelta con conseguenze ampie può richiedere più informazioni. Consultare altre persone dipende anche da chi è disponibile e da chi è coinvolto nelle conseguenze.",
                                    "Rinviare può dare tempo per chiarire un'informazione oppure aumentare la pressione vicino a una scadenza. Le risposte non distinguono completamente questi casi e non misurano il potere reale di decidere."), List.of()),
                            new GuideSection("Risultati", "Come leggere il profilo informativo", List.of(
                                    "Le cinque barre descrivono frequenze riferite negli ultimi tre mesi. Il profilo nomina una modalità soltanto se emerge con un margine editoriale rispetto alle altre; altrimenti parla di variabilità. Se tutte le aree sono basse, considera anche quante occasioni di scelta hai avuto.",
                                    "Non c'è un totale di competenza, né un percentile, una norma o una previsione sulla qualità delle decisioni. Una modalità più frequente nel periodo non è uno stile permanente: osserva le scelte concrete e il loro contesto."), List.of()),
                            new GuideSection("Supporto", "Quando parlarne con qualcuno", List.of(
                                    "Se il processo di scegliere ti causa disagio persistente o interferisce con attività e relazioni, parlarne con uno psicologo può aiutare a distinguere richieste, vincoli e margini disponibili.",
                                    "Per scelte cliniche, legali o finanziarie importanti servono informazioni e professionisti competenti per quel campo. Questo test non indica quale decisione prendere."), List.of())
                    ),
                    "Questionario originale e non validato su cinque modalità decisionali riferite; nessuna valutazione di competenza, stile stabile o qualità delle scelte.",
                    "La guida distingue modalità di scelta e qualità dell'esito, includendo il ruolo del contesto e i limiti delle evidenze italiane ed europee.",
                    List.of(
                            new GuideReference("A contribution to the Italian validation of the General Decision-making Style Inventory — Gambetti e colleghi", "https://doi.org/10.1016/j.paid.2007.10.017", "Studio italiano del 2008 sulla struttura del GDMS; non convalida item, profili o soglie dell'app."),
                            new GuideReference("La valutazione degli stili nella presa di decisione in adolescenza — Baiocco e colleghi", "https://iris.uniroma1.it/handle/11573/143461", "Studio italiano del 2007 su 500 studenti; non è una norma per gli adulti."),
                            new GuideReference("Spanish validation of General Decision-Making Style scale — Alacreu-Crespo e colleghi", "https://doi.org/10.1017/S1930297500005453", "Validazione spagnola con cinque fattori correlati e invarianza per sesso; struttura non trasferibile all'app."),
                            new GuideReference("Decision-Making Style: The Development and Assessment of a New Measure — Scott e Bruce", "https://doi.org/10.1177/0013164495055005017", "Sviluppo originario del GDMS in quattro campioni; informa le categorie, non gli item originali."),
                            new GuideReference("Emotional and Cognitive ‘Route’ in Decision-Making Process — Crivelli, Acconito e Balconi", "https://doi.org/10.3390/brainsci14070734", "Pilota italiano del 2024 su autodescrizione e scenari decisionali; correlazioni esplorative, non misura di competenza."))
            ),
            new InformationGuide(
                    "rapporto-rabbia", "rapporto-rabbia",
                    "Rabbia",
                    "Rabbia: come nasce, si esprime e persiste",
                    "Rabbia: esperienze e reazioni | Spazio Test",
                    "Guida per distinguere l'emozione della rabbia, le reazioni durante un confronto e ciò che resta dopo, senza etichette o diagnosi.",
                    "Provare rabbia non equivale ad agire in modo aggressivo. Le occasioni, le reazioni e il tempo necessario per ritrovare calma possono variare: il contesto conta quanto le risposte riferite.",
                    List.of(
                            new GuideSection("In breve", "Emozione, azione e contesto", List.of(
                                    "La rabbia è un'emozione comune. Può accompagnare un torto percepito, un limite violato o una minaccia reale; la sua presenza non dice da sola se una reazione sia appropriata o pericolosa.",
                                    "Alzare la voce, interrompere o prendere distanza sono azioni diverse. Una pausa può aiutare a non intensificare un confronto, soprattutto quando viene comunicata e ripresa in condizioni sicure."), List.of()),
                            new GuideSection("Evidenze italiane ed europee", "Che cosa mostrano gli studi", List.of(
                                    "Uno studio italiano ha sviluppato lo strumento InAn su un campione soprattutto di dipendenti comunali di Brescia. La sua analisi fattoriale ha riguardato 381 persone e non convalida le dodici domande originali di questa app. Anche l'adattamento italiano della STAXI-2 è uno strumento differente.",
                                    "Uno studio olandese sulla STAXI-2 distingue esperienza, espressione e controllo della rabbia in campioni di studenti, popolazione generale e pazienti. Alcuni fattori di controllo differivano dalla struttura proposta originariamente: per questo non trasferiamo fattori o norme all'app."), List.of()),
                            new GuideSection("Prima e durante", "Che cosa osservare", List.of(
                                    "Può essere utile distinguere situazione, sensazioni corporee, urgenza di risposta e azioni compiute. Le dodici domande chiedono la frequenza riferita nelle ultime quattro settimane; non raccolgono la gravità dell'episodio né il punto di vista delle altre persone.",
                                    "Una minaccia, una discriminazione, un contesto coercitivo, stress, dolore o poco sonno possono cambiare le possibilità di risposta. Non usare il profilo per attribuire colpa a chi prova rabbia o per giustificare minacce e aggressioni."), List.of()),
                            new GuideSection("Dopo", "Quando la rabbia rimane", List.of(
                                    "Pensare ancora a un episodio e sentire riaccendersi la rabbia sono esperienze distinte dalle reazioni nel confronto. Una meta-analisi su adulti ha studiato associazioni tra rabbia e strategie come ruminazione e soppressione; i dati erano soprattutto trasversali e non spiegano il singolo caso.",
                                    "Il questionario sulla ruminazione mentale tratta pensieri ripetitivi di molti contenuti; qui il riferimento è soltanto a episodi di rabbia. Né questo confronto né le medie dell'app stabiliscono un disturbo."), List.of()),
                            new GuideSection("Risultati", "Come leggere tre aree separate", List.of(
                                    "Le barre rappresentano frequenze riferite di attivazione, reazioni nel confronto e persistenza. Fasce e profili sono editoriali, non norme, percentili, diagnosi o previsioni di aggressività. Non esiste un totale di rabbia interpretabile.",
                                    "Risposte basse possono riflettere poche occasioni di rabbia e non certificano autocontrollo. Risposte alte nell'area delle reazioni includono anche l'allontanamento, che può essere protettivo. Una media non cancella un singolo episodio dannoso."), List.of()),
                            new GuideSection("Supporto", "Quando chiedere aiuto", List.of(
                                    "Se episodi o reazioni ti preoccupano, persistono o interferiscono con la vita, considera un confronto con uno psicologo, psicoterapeuta o medico. Se temi di minacciare o ferire qualcuno, interrompi il confronto in sicurezza e cerca supporto competente indipendentemente dal risultato.",
                                    "Se subisci minacce, controllo o aggressioni, la tua sicurezza conta indipendentemente dalle risposte dell'altra persona. In caso di pericolo immediato in Italia chiama il 112."), List.of())
                    ),
                    "Questionario originale e non validato su esperienze riferite di rabbia; nessuna diagnosi, classificazione personale o previsione di violenza.",
                    "La guida distingue emozione, reazioni e persistenza e spiega perché gli strumenti di ricerca non convalidano i dodici item originali.",
                    List.of(
                            new GuideReference("Inside the anger: development and validation of a new questionnaire — Manfredi e colleghi", "https://doi.org/10.1186/s12888-025-07465-0", "Studio italiano del 2025: 381 persone nell'analisi fattoriale, soprattutto dipendenti comunali di Brescia; non valida gli item dell'app."),
                            new GuideReference("Anger Assessment in Clinical and Nonclinical Populations — Lievaart, Franken e Hovens", "https://doi.org/10.1002/jclp.22253", "Studio olandese del 2016 su STAXI-2 in tre campioni; informa le distinzioni concettuali, non la struttura editoriale dell'app."),
                            new GuideReference("Anger and emotion regulation strategies: a meta-analysis — Pop e colleghi", "https://pubmed.ncbi.nlm.nih.gov/40011764/", "Meta-analisi del 2025 su 81 studi adulti, prevalentemente trasversali; associazioni non causali."),
                            new GuideReference("Emotion Regulation and Aggression: A Systematic Review and Meta-Analysis — Smith e colleghi", "https://doi.org/10.1002/ab.70055", "Meta-analisi del 2026: distingue esiti di aggressione da esperienza della rabbia; nessuna previsione individuale."),
                            new GuideReference("Anger management — Healthdirect Australia", "https://www.healthdirect.gov.au/treatments-and-self-care/anger-management", "Fonte istituzionale secondaria sulla distinzione tra emozione, aggressione e violenza; non informa scoring o fattori."))
            )
    );

    public List<InformationGuide> findAll() {
        return guides;
    }

    public Optional<InformationGuide> findBySlug(String slug) {
        return guides.stream().filter(guide -> guide.slug().equals(slug)).findFirst();
    }

    public Optional<InformationGuide> findByTestId(String testId) {
        return guides.stream().filter(guide -> guide.testId().equals(testId)).findFirst();
    }

    public List<GuideSuggestion> findSuggestionsByTestIds(List<String> testIds) {
        Map<String, InformationGuide> guidesByTestId = guides.stream()
                .collect(Collectors.toMap(InformationGuide::testId, Function.identity()));
        return testIds.stream()
                .map(guidesByTestId::get)
                .filter(java.util.Objects::nonNull)
                .map(guide -> new GuideSuggestion(
                        guide.slug(), guide.testId(), guide.cardTitle(), guide.summary()))
                .toList();
    }
}
