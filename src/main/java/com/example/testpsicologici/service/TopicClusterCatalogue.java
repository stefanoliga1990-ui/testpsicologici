package com.example.testpsicologici.service;

import com.example.testpsicologici.model.TopicCluster;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TopicClusterCatalogue {

    private static final List<TopicCluster> CLUSTERS = List.of(
            new TopicCluster(
                    "ansia-umore-e-trauma",
                    "Ansia, umore e trauma",
                    "Esperienze legate a preoccupazione, umore, pensieri ricorrenti e reazioni a eventi difficili.",
                    List.of(
                            "ansia-generalizzata",
                            "ansia-sociale",
                            "tratti-ossessivo-compulsivi",
                            "umore-depresso",
                            "ruminazione-mentale",
                            "bisogno-controllo",
                            "dismorfofobia",
                            "ptsd-adulti"
                    )),
            new TopicCluster(
                    "relazioni-e-attaccamento",
                    "Relazioni e attaccamento",
                    "Modi di vivere vicinanza, autonomia, fiducia, confini e sicurezza nelle relazioni.",
                    List.of(
                            "stili-attaccamento",
                            "disponibilita-emotiva",
                            "parentificazione",
                            "paura-abbandono",
                            "limerenza",
                            "dipendenza-affettiva",
                            "compatibilita-coppia",
                            "gelosia-partner",
                            "dinamiche-narcisistiche-partner",
                            "situationship",
                            "codipendenza-relazionale",
                            "supporto-sociale-percepito"
                    )),
            new TopicCluster(
                    "personalita-e-tratti",
                    "Personalità e tratti",
                    "Pattern di esperienza e relazione da osservare nel tempo e nei contesti, senza trasformarli in diagnosi online.",
                    List.of(
                            "introversione-estroversione",
                            "tratti-borderline-adulti",
                            "tratti-evitanti-personalita-adulti",
                            "tratti-paranoidi-personalita-adulti"
                    )),
            new TopicCluster(
                    "ambiguita-e-manipolazione-relazionale",
                    "Ambiguità e manipolazione relazionale",
                    "Dinamiche di comunicazione, attenzione e controllo che possono generare ambiguità, pressione o perdita di autonomia.",
                    List.of(
                            "relazione-dannosa-benessere",
                            "gaslighting",
                            "love-bombing",
                            "breadcrumbing",
                            "orbiting",
                            "hoovering",
                            "invalidazione-emotiva-subita",
                            "triangolazione-subita"
                    )),
            new TopicCluster(
                    "autostima-approvazione-e-obiettivi",
                    "Autostima, approvazione e obiettivi",
                    "Rapporto con il proprio valore, aspettative, giudizio altrui e ostacoli nel perseguire obiettivi.",
                    List.of(
                            "autostima",
                            "sindrome-impostore",
                            "perfezionismo",
                            "people-pleasing",
                            "camaleonte-sociale",
                            "autosabotaggio",
                            "autoefficacia-percepita",
                            "motivazione-personale",
                            "stili-decisionali",
                            "confronto-sociale",
                            "fomo"
                    )),
            new TopicCluster(
                    "emozioni-risorse-e-benessere",
                    "Emozioni, risorse e benessere",
                    "Consapevolezza emotiva, comunicazione, adattamento e percezione del proprio benessere.",
                    List.of(
                            "autocompassione",
                            "intelligenza-emotiva",
                            "alessitimia",
                            "intelligenza-intrapersonale",
                            "assertivita",
                            "resilienza-psicologica",
                            "speranza-obiettivi",
                            "ottimismo",
                            "gratitudine",
                            "assaporare-momenti-positivi",
                            "significato-vita",
                            "curiosita-esplorazione",
                            "esperienze-flow",
                            "presenza-mentale",
                            "flessibilita-psicologica",
                            "apprezzamento-corpo",
                            "soddisfazione-vita",
                            "empatia-percepita",
                            "sonno-riposo",
                            "rapporto-rabbia",
                            "carico-caregiver-familiare",
                            "solitudine-emotiva-sociale",
                            "noia-attivita-quotidiane",
                            "dolore-persistente-interferenza",
                            "preoccupazione-clima"
                    )),
            new TopicCluster(
                    "lavoro-studio-e-stress",
                    "Lavoro, studio e stress",
                    "Esperienze legate alle richieste quotidiane, al lavoro e al recupero, senza diagnosi online.",
                    List.of("burnout-percepito", "coinvolgimento-lavoro", "recupero-dopo-lavoro", "stress-percepito", "conflitto-lavoro-famiglia", "equita-percepita-lavoro")),
            new TopicCluster(
                    "neurosviluppo-attenzione-e-linguaggio",
                    "Neurosviluppo, attenzione e linguaggio",
                    "Caratteristiche legate ad attenzione, comunicazione, flessibilità e uso del linguaggio.",
                    List.of(
                            "tratti-adhd-adulti",
                            "tratti-autistici-adulti",
                            "intelligenza-linguistica"
                    ))
    );

    public List<TopicCluster> findAll() {
        return CLUSTERS;
    }

    public Optional<TopicCluster> findByTestId(String testId) {
        return CLUSTERS.stream()
                .filter(cluster -> cluster.testIds().contains(testId))
                .findFirst();
    }

    public Optional<TopicCluster> findForGuide(String guideId) {
        if (List.of("tratti-schizoidi-personalita-adulti", "tratti-schizotipici-personalita-adulti",
                "tratti-istrionici-personalita-adulti").contains(guideId)) {
            return CLUSTERS.stream().filter(cluster -> "personalita-e-tratti".equals(cluster.slug())).findFirst();
        }
        return findByTestId(guideId);
    }

    public List<String> findRelatedTestIds(String testId, int maximum) {
        if (maximum <= 0) {
            return List.of();
        }
        if ("tratti-istrionici-personalita-adulti".equals(testId)) {
            return List.of("introversione-estroversione", "tratti-borderline-adulti").stream().limit(maximum).toList();
        }
        if ("tratti-schizotipici-personalita-adulti".equals(testId)) {
            return List.of("ansia-sociale", "tratti-paranoidi-personalita-adulti").stream().limit(maximum).toList();
        }
        if ("tratti-schizoidi-personalita-adulti".equals(testId)) {
            return List.of("introversione-estroversione", "tratti-evitanti-personalita-adulti").stream().limit(maximum).toList();
        }
        if ("preoccupazione-clima".equals(testId)) {
            return List.of("flessibilita-psicologica", "presenza-mentale", "autocompassione").stream().limit(maximum).toList();
        }
        if ("dolore-persistente-interferenza".equals(testId)) {
            return List.of("sonno-riposo", "soddisfazione-vita", "autocompassione").stream().limit(maximum).toList();
        }
        if ("noia-attivita-quotidiane".equals(testId)) {
            return List.of("esperienze-flow", "curiosita-esplorazione", "soddisfazione-vita").stream().limit(maximum).toList();
        }
        if ("equita-percepita-lavoro".equals(testId)) {
            return List.of("coinvolgimento-lavoro", "stress-percepito", "burnout-percepito").stream().limit(maximum).toList();
        }
        if ("conflitto-lavoro-famiglia".equals(testId)) {
            return List.of("recupero-dopo-lavoro", "stress-percepito", "burnout-percepito").stream().limit(maximum).toList();
        }
        if ("recupero-dopo-lavoro".equals(testId)) {
            return List.of("stress-percepito", "coinvolgimento-lavoro", "burnout-percepito", "conflitto-lavoro-famiglia")
                    .stream().limit(maximum).toList();
        }
        if ("stress-percepito".equals(testId)) {
            return List.of("burnout-percepito", "recupero-dopo-lavoro", "coinvolgimento-lavoro", "conflitto-lavoro-famiglia")
                    .stream().limit(maximum).toList();
        }
        if ("coinvolgimento-lavoro".equals(testId)) {
            return List.of("recupero-dopo-lavoro", "burnout-percepito", "stress-percepito", "conflitto-lavoro-famiglia")
                    .stream().limit(maximum).toList();
        }
        if ("solitudine-emotiva-sociale".equals(testId)) {
            return List.of("soddisfazione-vita", "autocompassione", "resilienza-psicologica")
                    .stream().limit(maximum).toList();
        }
        if ("carico-caregiver-familiare".equals(testId)) {
            return List.of("sonno-riposo", "autocompassione", "resilienza-psicologica")
                    .stream().limit(maximum).toList();
        }
        if ("burnout-percepito".equals(testId)) {
            return List.of("resilienza-psicologica", "umore-depresso", "soddisfazione-vita")
                    .stream().limit(maximum).toList();
        }
        if ("sonno-riposo".equals(testId)) {
            return List.of("soddisfazione-vita", "resilienza-psicologica", "autocompassione")
                    .stream().limit(maximum).toList();
        }
        if ("rapporto-rabbia".equals(testId)) {
            return List.of("intelligenza-emotiva", "autocompassione", "flessibilita-psicologica")
                    .stream().limit(maximum).toList();
        }
        if ("confronto-sociale".equals(testId)) {
            return List.of("fomo", "autostima", "camaleonte-sociale")
                    .stream().limit(maximum).toList();
        }
        if ("stili-decisionali".equals(testId)) {
            return List.of("autoefficacia-percepita", "motivazione-personale", "autosabotaggio")
                    .stream().limit(maximum).toList();
        }
        if ("autocompassione".equals(testId)) {
            return List.of("resilienza-psicologica", "intelligenza-intrapersonale", "empatia-percepita")
                    .stream().limit(maximum).toList();
        }
        if ("ruminazione-mentale".equals(testId)) {
            return List.of("umore-depresso", "ansia-generalizzata", "tratti-ossessivo-compulsivi")
                    .stream().limit(maximum).toList();
        }
        if ("bisogno-controllo".equals(testId)) {
            return List.of("ansia-generalizzata", "tratti-ossessivo-compulsivi", "ruminazione-mentale")
                    .stream().limit(maximum).toList();
        }
        if ("camaleonte-sociale".equals(testId)) {
            return List.of("people-pleasing", "autostima", "sindrome-impostore")
                    .stream().limit(maximum).toList();
        }
        if ("dismorfofobia".equals(testId)) {
            return List.of("tratti-ossessivo-compulsivi", "ansia-sociale", "umore-depresso")
                    .stream().limit(maximum).toList();
        }
        if ("speranza-obiettivi".equals(testId)) {
            return List.of("resilienza-psicologica", "soddisfazione-vita", "autocompassione")
                    .stream().limit(maximum).toList();
        }
        if ("ottimismo".equals(testId)) {
            return List.of("speranza-obiettivi", "soddisfazione-vita", "resilienza-psicologica")
                    .stream().limit(maximum).toList();
        }
        if ("gratitudine".equals(testId)) {
            return List.of("soddisfazione-vita", "autocompassione", "speranza-obiettivi")
                    .stream().limit(maximum).toList();
        }
        if ("assaporare-momenti-positivi".equals(testId)) {
            return List.of("gratitudine", "soddisfazione-vita", "autocompassione")
                    .stream().limit(maximum).toList();
        }
        if ("significato-vita".equals(testId)) {
            return List.of("soddisfazione-vita", "speranza-obiettivi", "intelligenza-intrapersonale")
                    .stream().limit(maximum).toList();
        }
        if ("curiosita-esplorazione".equals(testId)) {
            return List.of("significato-vita", "intelligenza-intrapersonale", "assaporare-momenti-positivi")
                    .stream().limit(maximum).toList();
        }
        if ("esperienze-flow".equals(testId)) {
            return List.of("assaporare-momenti-positivi", "curiosita-esplorazione", "significato-vita")
                    .stream().limit(maximum).toList();
        }
        if ("presenza-mentale".equals(testId)) {
            return List.of("intelligenza-intrapersonale", "esperienze-flow", "autocompassione")
                    .stream().limit(maximum).toList();
        }
        if ("flessibilita-psicologica".equals(testId)) {
            return List.of("resilienza-psicologica", "presenza-mentale", "autocompassione")
                    .stream().limit(maximum).toList();
        }
        if ("supporto-sociale-percepito".equals(testId)) {
            return List.of("stili-attaccamento", "disponibilita-emotiva", "paura-abbandono")
                    .stream().limit(maximum).toList();
        }
        if ("apprezzamento-corpo".equals(testId)) {
            return List.of("autocompassione", "presenza-mentale", "soddisfazione-vita")
                    .stream().limit(maximum).toList();
        }
        if ("autoefficacia-percepita".equals(testId)) {
            return List.of("fomo", "autosabotaggio", "autostima")
                    .stream().limit(maximum).toList();
        }
        if ("motivazione-personale".equals(testId)) {
            return List.of("autoefficacia-percepita", "autosabotaggio", "perfezionismo")
                    .stream().limit(maximum).toList();
        }
        return findByTestId(testId)
                .map(cluster -> nearestNeighbours(cluster.testIds(), testId, maximum))
                .orElseGet(List::of);
    }

    private List<String> nearestNeighbours(List<String> ids, String testId, int maximum) {
        int currentIndex = ids.indexOf(testId);
        List<String> related = new ArrayList<>();
        for (int distance = 1; related.size() < Math.min(maximum, ids.size() - 1); distance++) {
            addIfNew(related, ids.get(Math.floorMod(currentIndex + distance, ids.size())), testId);
            if (related.size() < maximum) {
                addIfNew(related, ids.get(Math.floorMod(currentIndex - distance, ids.size())), testId);
            }
        }
        return List.copyOf(related);
    }

    private void addIfNew(List<String> related, String candidate, String testId) {
        if (!candidate.equals(testId) && !related.contains(candidate)) {
            related.add(candidate);
        }
    }
}
