import { useCallback } from 'react';
import AsyncError from '../components/AsyncError';
import Button from '../components/Button';
import Card from '../components/Card';
import Footer from '../components/Footer';
import Navbar from '../components/Navbar';
import ReferenceList from '../components/ReferenceList';
import RelatedTests from '../components/RelatedTests';
import useAsyncAction from '../hooks/useAsyncAction';
import { startTest } from '../services/api';

export default function IntroductionPage({ guide, relatedTests, test, topicCluster }) {
  const action = useCallback((signal) => startTest(test.id, signal), [test.id]);
  const { error, loading, run } = useAsyncAction(action);
  const isAttachmentStyles = test.scoringModel === 'ATTACHMENT_DIMENSIONAL';
  const isAceExposure = test.scoringModel === 'ACE_EXPOSURE';
  const isOccurrenceScale = test.answerScale === 'OCCURRENCE';
  const isSatisfactionScale = test.answerScale === 'SATISFACTION';
  const isAgreementScale = test.answerScale === 'AGREEMENT';
  const isPerceivedSocialSupport = test.id === 'supporto-sociale-percepito';
  const isBodyAppreciation = test.id === 'apprezzamento-corpo';
  const isPersonalGoalMotivation = test.id === 'motivazione-personale';
  const isWorkEngagement = test.id === 'coinvolgimento-lavoro';
  const isAfterWorkRecovery = test.id === 'recupero-dopo-lavoro';
  const isPerceivedStress = test.id === 'stress-percepito';
  const isSleepRest = test.id === 'sonno-riposo';
  const isAngerExperience = test.id === 'rapporto-rabbia';
  const isSocialComparison = test.id === 'confronto-sociale';
  const isDecisionStyles = test.id === 'stili-decisionali';
  const isClimateWorry = test.id === 'preoccupazione-clima';
  const isPainInterference = test.id === 'dolore-persistente-interferenza';
  const isDailyBoredom = test.id === 'noia-attivita-quotidiane';
  const isWorkJustice = test.id === 'equita-percepita-lavoro';
  const isWorkFamilyConflict = test.id === 'conflitto-lavoro-famiglia';
  const isLoneliness = test.id === 'solitudine-emotiva-sociale';
  const attachmentStyles = [
    'Orientamento sicuro',
    'Orientamento ansioso-preoccupato',
    'Orientamento evitante-distanziante',
    'Orientamento timoroso-evitante'
  ];

  return (
    <main className="intro-shell">
      <Navbar />
      <Card className="intro-card">
        <p className="eyebrow">{test.eyebrow}</p>
        <h1>{test.title}</h1>
        <p className="intro-description">{test.description}</p>
        <a className="editorial-byline" href="/il-progetto">A cura di Spazio Test</a>
        <div className="intro-facts"><span>{test.duration}</span><span>Nessun account richiesto</span></div>
        <div className="notice-box">
          <span aria-hidden="true">i</span>
          <p><strong>Prima di iniziare</strong><span>{test.introductoryText}</span></p>
        </div>
        <form onSubmit={(event) => { event.preventDefault(); run(); }} aria-busy={loading}>
          <Button className="button-primary" type="submit" loading={loading}>
            {loading ? 'Avvio in corso' : 'Inizia il questionario'} {!loading && <span aria-hidden="true">→</span>}
          </Button>
          <AsyncError message={error} />
        </form>
        {guide && (
          <Button as="a" className="button-secondary intro-guide-link" href={`/approfondimenti/${guide.slug}`}>
            Approfondisci l'argomento <span aria-hidden="true">→</span>
          </Button>
        )}
      </Card>
      <RelatedTests className="intro-related-content" relatedTests={relatedTests} topicCluster={topicCluster} />

      <section className="intro-editorial" aria-label="Informazioni sul questionario">
        <div className="editorial-heading">
          <p className="eyebrow">Prima di rispondere</p>
          <h2>Che cosa esplora questo questionario</h2>
          <p>{isClimateWorry
            ? 'Le due aree esplorano preoccupazioni per il clima e interferenze riferite nelle ultime quattro settimane.'
            : isPainInterference
            ? 'Le due aree esplorano limitazioni riferite nelle attività quotidiane e nella partecipazione sociale negli ultimi sette giorni.'
            : isDailyBoredom
            ? 'Le tre aree esplorano disinteresse, tenuta dell’attenzione e vissuto del tempo durante la noia nelle ultime due settimane.'
            : isWorkJustice
            ? 'Le quattro aree esplorano riscontri percepiti di equità nelle decisioni lavorative, nelle interazioni e nelle informazioni.'
            : isWorkFamilyConflict
            ? 'Le due aree esplorano interferenze dal lavoro alla famiglia e dalla famiglia al lavoro nelle ultime quattro settimane.'
            : isLoneliness
            ? 'Le due aree esplorano la mancanza riferita di vicinanza affettiva e appartenenza sociale nelle ultime quattro settimane.'
            : isDecisionStyles
            ? 'Le cinque aree descrivono modalità riferite nell’affrontare decisioni negli ultimi tre mesi. Non misurano competenza, correttezza o uno stile permanente.'
            : isPerceivedSocialSupport
            ? 'Le tre aree descrivono quanto ascolto, confronto e aiuto pratico sembrano accessibili nella rete attuale. Non valutano il numero o la qualità delle relazioni.'
            : isWorkEngagement
            ? 'Le tre aree descrivono energia, interesse e attenzione riferiti alle ultime quattro settimane lavorate. Non misurano prestazione, burnout o disponibilità a lavorare senza pause.'
            : isAfterWorkRecovery
            ? 'Le quattro aree descrivono distacco, calma, attività personali e margine di scelta nel tempo fuori dal lavoro. Non misurano sonno, burnout o capacità di riposare.'
            : isPerceivedStress
            ? 'Le tre aree descrivono carico, imprevisti e margine percepito nelle ultime quattro settimane. Non misurano eventi oggettivi, ansia o capacità personale.'
            : isSleepRest
            ? 'Le tre aree descrivono tempo e orari disponibili, esperienza del sonno e sonnolenza nelle ultime quattro settimane. Non identificano insonnia, apnea o cause mediche.'
            : isAngerExperience
            ? 'Le tre aree descrivono attivazione, reazioni nel confronto e persistenza della rabbia nelle ultime quattro settimane. Non misurano aggressività o pericolosità.'
            : isSocialComparison
            ? 'Le due aree descrivono la frequenza dei confronti su risultati e opinioni nelle ultime quattro settimane. Non misurano autostima, benessere o conformismo.'
            : isPersonalGoalMotivation
            ? 'Le quattro aree descrivono motivi riferiti a un solo obiettivo attuale. Non misurano quanta motivazione hai né definiscono la qualità della persona.'
            : isBodyAppreciation
            ? 'Le tre aree aiutano a osservare rispetto, cura ed esperienza del corpo in questo periodo. Non misurano salute, bellezza o prestazione e non sono sottoscale validate.'
            : isAceExposure
            ? 'Le domande riguardano esperienze e condizioni riferite al periodo prima dei 18 anni. Gli ambiti servono a organizzare la lettura, non sono sottoscale cliniche o una misura della gravità.'
            : isAttachmentStyles
            ? 'Le affermazioni esplorano ansia relazionale ed evitamento della vicinanza. La loro combinazione permette una lettura orientativa dei quattro stili descritti qui sotto, senza assegnare diagnosi o identità definitive.'
            : isSatisfactionScale
              ? 'Le domande sono organizzate negli ambiti indicati qui sotto. La restituzione aiuta a osservare dove la soddisfazione è più o meno espressa, senza stabilire quali parti della vita dovrebbero contare di più.'
              : isAgreementScale
                ? 'Le affermazioni sono organizzate negli ambiti indicati qui sotto. La restituzione aiuta a osservare quanto descrivono la relazione dalla tua prospettiva, senza trasformare il risultato nella voce del partner o in un verdetto sulla coppia.'
              : isOccurrenceScale
              ? 'Le affermazioni sono organizzate nelle aree indicate qui sotto. La restituzione aiuta a osservare quanti eventi riconosci nel periodo scelto, senza assegnare diagnosi o etichette.'
              : 'Le affermazioni sono organizzate nelle aree indicate qui sotto. La restituzione aiuta a osservare quali esperienze riconosci più spesso, senza assegnare diagnosi o etichette.'}</p>
        </div>
        <ul className="explored-areas">{(isAttachmentStyles ? attachmentStyles : test.areas.map((area) => area.name))
          .map((name) => <li key={name}>{name}</li>)}</ul>
        <div className="editorial-grid">
          <Card className="editorial-card"><p className="eyebrow">Come funziona</p><h2>Una risposta alla volta</h2><p>{isAceExposure
            ? 'Per ogni domanda puoi scegliere “Sì”, “No”, “Non ricordo” o “Preferisco non rispondere”. Puoi anche procedere senza selezionare nulla e interrompere il percorso quando desideri.'
            : isAttachmentStyles
            ? 'Per ogni affermazione indicherai quanto descrive il tuo modo abituale di vivere la relazione scelta come riferimento, da “Per nulla vero per me” a “Del tutto vero per me”. Puoi tornare alla domanda precedente e completare le 24 domande senza creare un account.'
            : isSatisfactionScale
              ? 'Per ogni domanda indicherai il tuo grado di soddisfazione, da “Per nulla soddisfatto/a” a “Pienamente soddisfatto/a”, pensando agli ultimi tre mesi. Puoi tornare alla domanda precedente e completare il percorso senza creare un account.'
              : isAgreementScale
                ? 'Per ogni affermazione indicherai quanto è vera per te, da “Per nulla vero per me” a “Del tutto vero per me”, nel periodo indicato. Puoi tornare alla domanda precedente e completare il percorso senza creare un account.'
              : isOccurrenceScale
              ? 'Per ogni affermazione indicherai quante volte è accaduta, da “Mai” a “Molte volte”, nel periodo indicato. Puoi tornare alla domanda precedente e completare il percorso in pochi minuti, senza creare un account.'
              : 'Per ogni affermazione indicherai una frequenza da “Mai” a “Quasi sempre”, riferita al periodo indicato. Puoi tornare alla domanda precedente e completare il percorso in pochi minuti, senza creare un account.'}</p></Card>
          <Card className="editorial-card"><p className="eyebrow">Il risultato</p><h2>Una lettura orientativa</h2><p>{isClimateWorry
            ? 'Il risultato riporta due frequenze separate senza un totale. Le fasce sono editoriali e la preoccupazione non è di per sé un problema.'
            : isPainInterference
            ? 'Il risultato riporta due frequenze separate senza un totale. Le fasce sono editoriali e il dolore merita attenzione indipendentemente dal risultato.'
            : isDailyBoredom
            ? 'Il risultato riporta tre frequenze separate senza un totale. Le fasce sono editoriali e descrivono gli episodi riferiti.'
            : isWorkJustice
            ? 'Il risultato riporta quattro aree separate senza un totale. Le fasce sono editoriali e descrivono i riscontri percepiti.'
            : isWorkFamilyConflict
            ? 'Il risultato riporta separatamente le due direzioni, senza un totale. Le fasce sono editoriali.'
            : isLoneliness
            ? 'Il risultato mostra due frequenze riferite, senza un totale. Le barre e le fasce sono editoriali.'
            : isDecisionStyles
            ? 'Il risultato mostra cinque frequenze riferite, senza un totale di competenza. Una modalità è nominata solo se emerge chiaramente; le soglie sono editoriali e non indicano la qualità delle decisioni.'
            : isPerceivedSocialSupport
            ? 'Il risultato descrive tre forme di supporto percepito, senza un totale interpretabile. Le barre sono editoriali: non garantiscono aiuto futuro e non misurano solitudine o salute mentale.'
            : isWorkEngagement
            ? 'Il risultato descrive tre esperienze riferite nel lavoro, senza un totale interpretabile. Le barre e le fasce sono editoriali: non certificano rendimento, salute o assenza di fatica.'
            : isAfterWorkRecovery
            ? 'Il risultato descrive quattro esperienze riferite fuori dal lavoro, senza un totale interpretabile. Le barre e le fasce sono editoriali, non norme o misure della capacità di recuperare.'
            : isPerceivedStress
            ? 'Il risultato descrive tre esperienze riferite di stress percepito, senza un totale interpretabile. Le barre e le fasce sono editoriali, non norme o misure cliniche.'
            : isSleepRest
            ? 'Il risultato descrive tre aspetti riferiti del sonno e del riposo, senza un totale interpretabile. Le barre e le fasce sono editoriali, non norme o diagnosi.'
            : isAngerExperience
            ? 'Il risultato descrive frequenze riferite in tre aree, senza un totale di rabbia. Le fasce sono editoriali: allontanarsi da un confronto può essere una pausa protettiva.'
            : isSocialComparison
            ? 'Il risultato descrive frequenze riferite in due aree, senza un totale di confronto sociale. Le fasce sono editoriali: confrontarsi spesso non indica un problema in sé.'
            : isPersonalGoalMotivation
            ? 'Il risultato descrive quattro forme di motivo senza un totale interpretabile. Le barre e le fasce sono editoriali, non previsioni di successo o giudizi sull’obiettivo.'
            : isBodyAppreciation
            ? 'Il risultato descrive tre aspetti riferiti del rapporto con il corpo, senza un totale interpretabile. Le barre sono editoriali e non misurano salute, valore personale o disturbi.'
            : isAceExposure
            ? 'Il risultato descrive soltanto gli ambiti riferiti e segnala le risposte mancanti. Non presenta un punteggio ACE, percentuali, fasce o previsioni sulla salute individuale.'
            : isAttachmentStyles
            ? 'Il risultato mostra le due dimensioni esplorate e ordina i quattro orientamenti per vicinanza al profilo delle risposte. Se due orientamenti risultano vicini, la restituzione parla di caratteristiche intermedie; non sono percentuali, categorie cliniche o etichette stabili.'
            : isSatisfactionScale
              ? "Il risultato riassume il grado di soddisfazione generale e negli ambiti esplorati. Le barre sono trasformazioni editoriali delle risposte: non sono percentuali normative, confronti con altre persone o misure di salute mentale."
              : isAgreementScale
                ? "Il risultato riassume quanto le affermazioni descrivono la relazione nel complesso e negli ambiti esplorati. Le barre sono trasformazioni editoriali delle tue risposte: non sono percentuali di compatibilità, predizioni o valutazioni condivise dal partner."
              : isOccurrenceScale
              ? "Il risultato riassume l'andamento generale e le aree esplorate. Le barre descrivono il numero riferito degli eventi: non sono percentili, probabilità diagnostiche o misure di gravità clinica."
              : "Il risultato riassume l'andamento generale e le aree esplorate. Le barre descrivono la frequenza delle risposte: non sono percentili, probabilità diagnostiche o misure di gravità clinica."}</p></Card>
        </div>
        <section className="method-card">
          <div><p className="eyebrow">Metodo e trasparenza</p><h2>Contenuto editoriale, non scala clinica</h2></div>
          <div>
            <p>Le domande sono originali e costruite per finalità informative a partire dai temi descritti nelle fonti consultate. Non riproducono né sostituiscono un test psicologico validato o una valutazione condotta da un professionista.</p>
            <p>{isAceExposure
              ? 'Gli stati delle risposte servono soltanto a comporre una restituzione descrittiva; non vengono applicate soglie o punteggi clinici.'
              : 'Le soglie e i testi del risultato servono esclusivamente a comporre una restituzione comprensibile.'} <a href="/metodo-e-fonti">Scopri il metodo editoriale</a>.</p>
          </div>
        </section>
        {test.references.length > 0 && (
          <section className="references-card">
            <p className="eyebrow">Fonti consultate</p><h2>Per approfondire</h2>
            <ReferenceList references={test.references} />
            <p>Le fonti orientano la struttura editoriale e il linguaggio del questionario; non ne costituiscono una validazione psicometrica. Consulta anche la pagina completa su <a href="/metodo-e-fonti">metodo e fonti</a>.</p>
          </section>
        )}
      </section>
      <Footer />
    </main>
  );
}
