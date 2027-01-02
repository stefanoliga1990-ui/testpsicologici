package com.example.testpsicologici.service;

import com.example.testpsicologici.model.GuideEditorialHistory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;

import static java.util.Map.entry;

@Service
public class GuideEditorialHistoryCatalogue {

    private static final Map<String, GuideEditorialHistory> HISTORY = Map.ofEntries(
            entry("autismo-adulti", history("2026-08-13", "2026-09-30")),
            entry("adhd-adulti", history("2026-08-13", "2026-08-20")),
            entry("disturbo-ossessivo-compulsivo", history("2026-08-13", "2026-10-05")),
            entry("autostima", history("2026-08-13", "2026-08-20")),
            entry("dipendenza-affettiva", history("2026-08-13", "2026-08-20")),
            entry("assertivita", history("2026-08-14", "2026-08-20")),
            entry("intelligenza-emotiva", history("2026-08-14", "2026-08-20")),
            entry("perfezionismo", history("2026-08-14", "2026-08-20")),
            entry("ansia-sociale", history("2026-08-14", "2026-10-05")),
            entry("dinamiche-narcisistiche-coppia", history("2026-08-14", "2026-08-20")),
            entry("ansia-generalizzata", history("2026-08-14", "2026-10-05")),
            entry("umore-depresso", history("2026-08-14", "2026-10-05")),
            entry("people-pleasing", history("2026-08-14", "2026-08-20")),
            entry("sindrome-impostore", history("2026-08-14", "2026-08-20")),
            entry("autosabotaggio", history("2026-08-14", "2026-08-20")),
            entry("disturbo-borderline-personalita", history("2026-08-20", "2026-08-20")),
            entry("paura-abbandono", history("2026-08-20", "2026-08-20")),
            entry("fomo", history("2026-08-20", "2026-08-20")),
            entry("intelligenza-linguistica", history("2026-08-20", "2026-08-21")),
            entry("intelligenza-intrapersonale", history("2026-08-21", "2026-08-21")),
            entry("resilienza-psicologica", history("2026-08-21", "2026-09-30")),
            entry("gelosia-partner", history("2026-08-24", "2026-09-30")),
            entry("soddisfazione-vita", history("2026-08-25", "2026-09-30")),
            entry("ptsd-adulti", history("2026-08-25", "2026-10-05")),
            entry("stili-attaccamento", history("2026-08-25", "2026-09-30")),
            entry("limerenza", history("2026-08-26", "2026-08-27")),
            entry("parentificazione", history("2026-08-27", "2026-08-28")),
            entry("gaslighting", history("2026-08-28", "2026-08-28")),
            entry("love-bombing", history("2026-08-28", "2026-08-28")),
            entry("breadcrumbing", history("2026-08-28", "2026-08-28")),
            entry("orbiting", history("2026-08-28", "2026-08-28")),
            entry("hoovering", history("2026-08-28", "2026-08-30")),
            entry("compatibilita-coppia", history("2026-08-30", "2026-08-30")),
            entry("relazione-dannosa-benessere", history("2026-08-30", "2026-09-30")),
            entry("invalidazione-emotiva", history("2026-09-02", "2026-09-05")),
            entry("triangolazione-relazionale", history("2026-09-04", "2026-09-04")),
            entry("disturbo-evitante-personalita", history("2026-09-05", "2026-09-07")),
            entry("disturbo-paranoide-personalita", history("2026-12-08", "2026-12-08")),
            entry("disponibilita-emotiva", history("2026-09-07", "2026-09-08")),
            entry("alessitimia", history("2026-09-08", "2026-09-30")),
            entry("situationship", history("2026-09-15", "2026-09-15")),
            entry("codipendenza-relazionale", history("2026-09-17", "2026-09-17")),
            entry("esperienze-avverse-infanzia", history("2026-09-30", "2026-09-30")),
            entry("burnout-lavorativo", history("2026-10-01", "2026-10-01")),
            entry("empatia-verso-gli-altri", history("2026-10-02", "2026-10-02")),
            entry("introversione-estroversione", history("2026-10-03", "2026-10-03")),
            entry("autocompassione", history("2026-10-04", "2026-10-04")),
            entry("ruminazione-mentale", history("2026-10-05", "2026-10-05")),
            entry("dismorfofobia", history("2026-10-05", "2026-10-05")),
            entry("bisogno-controllo", history("2026-10-06", "2026-10-06")),
            entry("camaleonte-sociale", history("2026-10-07", "2026-10-07")),
            entry("stonewalling", history("2026-10-08", "2026-10-08")),
            entry("silent-treatment", history("2026-10-09", "2026-10-09")),
            entry("trauma-bonding", history("2026-10-10", "2026-10-10")),
            entry("rinforzo-intermittente-relazioni", history("2026-10-11", "2026-10-11")),
            entry("guilt-tripping", history("2026-10-12", "2026-10-12")),
            entry("ricatto-emotivo", history("2026-10-13", "2026-10-13")),
            entry("proiezione-psicologica", history("2026-10-14", "2026-10-14")),
            entry("blame-shifting", history("2026-10-15", "2026-10-15")),
            entry("darvo", history("2026-10-16", "2026-10-16")),
            entry("mirroring-relazioni", history("2026-10-17", "2026-10-17")),
            entry("fawning-risposta-stress", history("2026-10-18", "2026-10-18")),
            entry("emotional-dumping", history("2026-10-19", "2026-10-19")),
            entry("main-character-syndrome", history("2026-10-20", "2026-10-20")),
            entry("pick-me-behaviour", history("2026-10-21", "2026-10-21")),
            entry("weaponized-incompetence", history("2026-10-22", "2026-10-22")),
            entry("lavoro-emotivo", history("2026-10-23", "2026-10-23")),
            entry("red-green-beige-flags", history("2026-10-24", "2026-10-24")),
            entry("doomscrolling", history("2026-10-25", "2026-10-25")),
            entry("triade-oscura", history("2026-10-26", "2026-10-26")),
            entry("autoefficacia-percepita", history("2026-11-18", "2026-11-18")),
            entry("speranza-obiettivi", history("2026-11-19", "2026-11-19")),
            entry("ottimismo", history("2026-11-20", "2026-11-20")),
            entry("gratitudine", history("2026-11-21", "2026-11-21")),
            entry("assaporare-momenti-positivi", history("2026-11-22", "2026-11-22")),
            entry("significato-vita", history("2026-11-23", "2026-11-23")),
            entry("curiosita-esplorazione", history("2026-11-24", "2026-11-24")),
            entry("esperienze-flow", history("2026-11-25", "2026-11-25")),
            entry("presenza-mentale", history("2026-11-26", "2026-11-26")),
            entry("flessibilita-psicologica", history("2026-11-27", "2026-11-27")),
            entry("supporto-sociale-percepito", history("2026-11-28", "2026-11-28")),
            entry("apprezzamento-corpo", history("2026-11-29", "2026-11-29")),
            entry("motivazione-personale", history("2026-11-30", "2026-11-30")),
            entry("coinvolgimento-lavoro", history("2026-12-01", "2026-12-01")),
            entry("recupero-dopo-lavoro", history("2026-12-02", "2026-12-02")),
            entry("stress-percepito", history("2026-12-03", "2026-12-03")),
            entry("sonno-riposo", history("2026-12-04", "2026-12-04")),
            entry("rapporto-rabbia", history("2026-12-05", "2026-12-05")),
            entry("confronto-sociale", history("2026-12-06", "2026-12-06")),
            entry("stili-decisionali", history("2026-12-07", "2026-12-07")),
            entry("carico-caregiver-familiare", history("2026-12-17", "2026-12-17")),
            entry("solitudine-emotiva-sociale", history("2026-12-18", "2026-12-18")),
            entry("conflitto-lavoro-famiglia", history("2026-12-19", "2026-12-19")),
            entry("equita-percepita-lavoro", history("2026-12-20", "2026-12-20")),
            entry("noia-attivita-quotidiane", history("2026-12-21", "2026-12-21")),
            entry("dolore-persistente-interferenza", history("2026-12-22", "2026-12-22")),
            entry("preoccupazione-clima", history("2026-12-23", "2026-12-23")),
            entry("lutto-dopo-una-perdita", history("2026-12-25", "2026-12-25")),
            entry("attacchi-panico-agorafobia", history("2026-12-26", "2026-12-26")),
            entry("misofonia", history("2026-12-27", "2026-12-27")),
            entry("gioco-azzardo-danni-supporto", history("2026-12-28", "2026-12-28")),
            entry("perimenopausa-benessere-psicologico", history("2026-12-28", "2026-12-28")),
            entry("positivita-tossica", history("2026-12-29", "2026-12-29")),
            entry("tratti-associati-psicopatia-adulto", history("2026-12-30", "2026-12-30")),
            entry("tratti-schizoidi-personalita-adulti", history("2026-12-31", "2026-12-31")),
            entry("tratti-schizotipici-personalita-adulti", history("2027-01-01", "2027-01-01")),
            entry("tratti-istrionici-personalita-adulti", history("2027-01-02", "2027-01-02"))
    );

    public GuideEditorialHistory forSlug(String slug) {
        GuideEditorialHistory history = HISTORY.get(slug);
        if (history == null) {
            throw new IllegalArgumentException("Date editoriali mancanti per la guida: " + slug);
        }
        return history;
    }

    public Map<String, GuideEditorialHistory> findAll() {
        return HISTORY;
    }

    private static GuideEditorialHistory history(String publishedOn, String revisedOn) {
        return new GuideEditorialHistory(LocalDate.parse(publishedOn), LocalDate.parse(revisedOn));
    }
}
