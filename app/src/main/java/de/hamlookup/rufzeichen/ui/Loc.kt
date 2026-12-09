package de.hamlookup.rufzeichen.ui

import de.hamlookup.rufzeichen.data.model.GermanLicenceClass
import java.util.Locale

/**
 * Lightweight in-app localisation. Returns English when the device language is
 * English, otherwise German (the app's default). Kept as a single object so all
 * user-facing UI strings live in one place and can be used from Composables as
 * well as from non-Composable layers (ViewModel / repository).
 */
object Loc {
    private val en: Boolean get() = Locale.getDefault().language == "en"
    private fun s(de: String, en: String): String = if (this.en) en else de
    /** Public bilingual picker for data layers (e.g. band-plan text). */
    fun pick(de: String, en: String): String = s(de, en)

    // ---- navigation / general ------------------------------------------------
    val appBarTitle get() = s("Rufzeichen · Amateurfunk", "Rufzeichen · Amateur Radio")
    val tabSearch get() = s("Suche", "Search")
    val tabFavorites get() = s("Favoriten", "Favorites")
    val tabSettings get() = s("Einstellungen", "Settings")
    val tabBands get() = s("Bänder", "Bands")
    val tabTools get() = s("Werkzeuge", "Tools")
    val amateurRadio get() = s("Amateurfunk", "Amateur Radio")

    // ---- search --------------------------------------------------------------
    val searchLabel get() = s("Rufzeichen", "Call sign")
    val searchPlaceholder get() = s("z. B. DL1ABC, W1AW oder db2*k", "e.g. DL1ABC, W1AW or db2*k")
    val clearInput get() = s("Eingabe löschen", "Clear input")
    val searchHistory get() = s("Suchverlauf", "Search history")
    val searching get() = s("Suche läuft …", "Searching …")
    fun errorPrefix(e: String) = s("Fehler: $e", "Error: $e")
    val emptySearch get() = s(
        "Gib ein Rufzeichen ein. '*' ist als Platzhalter für ein Zeichen erlaubt. " +
            "Beim Tippen erscheint dein Verlauf; das Verlauf-Symbol zeigt die ganze Liste.",
        "Enter a call sign. '*' is a wildcard for one character. Your history appears " +
            "as you type; the history icon shows the full list."
    )
    val noResults get() = s("Keine Treffer gefunden.", "No matches found.")
    val noHistory get() = s("Noch keine Suchanfragen.", "No searches yet.")
    val historyTitle get() = s("Verlauf", "History")
    val clearAll get() = s("Alle löschen", "Clear all")
    fun deleteFromHistory(q: String) = s("„$q“ aus dem Verlauf löschen", "Remove “$q” from history")

    // ---- favorites -----------------------------------------------------------
    val emptyFavorites get() = s(
        "Noch keine Favoriten gespeichert. Tippe in der Detailansicht auf den Stern.",
        "No favorites yet. Tap the star in the detail view."
    )

    // ---- provenance chips ----------------------------------------------------
    fun officialSource(name: String) = s("✓ Offizielle Quelle: $name", "✓ Official source: $name")
    fun communityData(name: String) = s("Community-Daten: $name", "Community data: $name")
    fun sourceGeneric(name: String) = s("Quelle: $name", "Source: $name")

    // ---- detail --------------------------------------------------------------
    val share get() = s("Teilen", "Share")
    val removeFavorite get() = s("Aus Favoriten entfernen", "Remove from favorites")
    val addFavorite get() = s("Zu Favoriten", "Add to favorites")
    val sectionAllocation get() = s("Zuteilungsdaten", "Allocation data")
    val rowHolder get() = s("Inhaber", "Holder")
    val rowClass get() = s("Klasse", "Class")
    val rowStatus get() = s("Status", "Status")
    val rowLocation get() = s("Standort", "Location")
    val rowCountry get() = s("Land", "Country")
    val rowLocator get() = s("Locator", "Locator")
    val callsignLabel get() = s("Rufzeichen", "Call sign")
    val sectionMap get() = s("Standort (Karte)", "Location (map)")
    val mapAttrPrefix get() = s(
        "Karte: © OpenStreetMap-Mitwirkende (ODbL). Position gemäß ",
        "Map: © OpenStreetMap contributors (ODbL). Position based on "
    )
    val mapAttrAddress get() = s("ermittelter Anschrift.", "the resolved address.")
    val mapAttrLocator get() = s("QTH-Locator (ungefähr).", "the QTH locator (approx.).")
    val mapAttrLine get() = s(
        " Blaue Linie: Großkreis von deinem Standort.",
        " Blue line: great-circle path from your location."
    )
    val openInMap get() = s("In Karte öffnen", "Open in map")
    val ownStation get() = s("Das ist dein eigener Standort.", "This is your own location.")
    val sectionDistBearing get() = s("Entfernung & Peilung", "Distance & bearing")
    val rowDistance get() = s("Entfernung", "Distance")
    val rowBearingShort get() = s("Peilung (Kurzpfad)", "Bearing (short path)")
    val rowBearingLong get() = s("Peilung (Langpfad)", "Bearing (long path)")
    val rowFromYourQth get() = s("von deinem Standort", "from your location")
    val tipSetLocator get() = s(
        "Tipp: Hinterlege deinen Standort (Locator) in den Einstellungen, um " +
            "Entfernung und Peilung zu dieser Station zu sehen.",
        "Tip: set your location (locator) in Settings to see distance and bearing to this station."
    )
    val sectionAnalysis get() = s("Rufzeichen-Analyse (offline)", "Call sign analysis (offline)")
    val rowPrefix get() = s("Präfix", "Prefix")
    val rowDigit get() = s("Ziffer", "Digit")
    val rowSuffix get() = s("Suffix", "Suffix")
    val rowCountryItu get() = s("Land (ITU)", "Country (ITU)")
    val rowContinent get() = s("Kontinent", "Continent")
    val rowCqZone get() = s("CQ-Zone", "CQ zone")
    val rowItuZone get() = s("ITU-Zone", "ITU zone")
    val rowClassEstimated get() = s("Klasse (geschätzt)", "Class (estimated)")
    val rowCurrentLocation get() = s("Aktueller Standort", "Current location")
    val rowOperatingMode get() = s("Betriebsart", "Operating mode")
    fun copied(label: String) = s("$label kopiert", "$label copied")

    fun continentName(code: String) = when (code.uppercase()) {
        "EU" -> s("Europa (EU)", "Europe (EU)")
        "AS" -> s("Asien (AS)", "Asia (AS)")
        "NA" -> s("Nordamerika (NA)", "North America (NA)")
        "SA" -> s("Südamerika (SA)", "South America (SA)")
        "AF" -> s("Afrika (AF)", "Africa (AF)")
        "OC" -> s("Ozeanien (OC)", "Oceania (OC)")
        "AN" -> s("Antarktis (AN)", "Antarctica (AN)")
        else -> code
    }

    // ---- share text ----------------------------------------------------------
    fun shareClass(v: String) = s("Klasse: $v", "Class: $v")
    fun shareCountry(v: String) = s("Land: $v", "Country: $v")
    fun shareLocation(v: String) = s("Standort: $v", "Location: $v")
    fun shareLocator(v: String) = s("Locator: $v", "Locator: $v")
    fun shareCurrentIn(v: String) = s("Aktuell in: $v", "Currently in: $v")
    fun shareMode(v: String) = s("Betriebsart: $v", "Operating mode: $v")
    fun shareSource(name: String, official: Boolean) =
        s("Quelle: $name" + if (official) " (offiziell)" else "",
          "Source: $name" + if (official) " (official)" else "")
    val shareFooter get() = s("via Rufzeichen – Amateurfunk", "via Rufzeichen – Amateur Radio")

    // ---- settings ------------------------------------------------------------
    val headMyLocation get() = s("Mein Standort", "My location")
    val myLocationHint get() = s(
        "Für Entfernung und Peilung zu gesuchten Stationen. Der Locator ist ein " +
            "Maidenhead-Kenner (z. B. JN39 oder JN39KF).",
        "For distance and bearing to searched stations. The locator is a Maidenhead " +
            "grid square (e.g. JN39 or JN39KF)."
    )
    val ownCallsignLabel get() = s("Eigenes Rufzeichen (optional)", "Your call sign (optional)")
    val ownLocatorLabel get() = s("Eigener Locator (Maidenhead)", "Your locator (Maidenhead)")
    val locatorPlaceholder get() = s("z. B. JN39KF", "e.g. JN39KF")
    val pickOnMap get() = s("Standort auf Karte wählen", "Choose location on map")
    val headSources get() = s("Datenquellen", "Data sources")
    val toggleServerTitle get() = s("Internationale Suche (Server)", "International search (server)")
    val toggleServerSub get() = s(
        "Erkennt das Land am Präfix und fragt automatisch die beste Quelle ab: " +
            "offiziell für Deutschland (BNetzA), USA (FCC/Callook), Kanada (ISED), " +
            "Finnland (Traficom), Ungarn (NMHH), Tschechien (ČTÚ), Norwegen (Nkom), " +
            "Litauen (RRT), Rumänien (ANCOM) und Polen (UKE). Andere Länder nur, wenn serverseitig " +
            "eine Community-Quelle konfiguriert ist.",
        "Detects the country from the prefix and automatically queries the best source: " +
            "official for Germany (BNetzA), USA (FCC/Callook), Canada (ISED), " +
            "Finland (Traficom), Hungary (NMHH), Czechia (ČTÚ), Norway (Nkom), " +
            "Lithuania (RRT), Romania (ANCOM) and Poland (UKE). Other countries only if a " +
            "community source is configured on the server."
    )
    val toggleBnetzaTitle get() = s("BNetzA-Onlineabfrage (Gerät)", "BNetzA online lookup (device)")
    val toggleBnetzaSub get() = s(
        "Direkte Abfrage der Bundesnetzagentur vom Gerät – auch für die " +
            "Platzhalter-Suche (z. B. db2*k) und als Fallback ohne Server.",
        "Direct lookup at the German regulator (BNetzA) from the device – also for the " +
            "wildcard search (e.g. db2*k) and as a fallback without the server."
    )
    val toggleHamqthTitle get() = s("HamQTH (Gerät, international) – optional", "HamQTH (device, international) – optional")
    val toggleHamqthSub get() = s(
        "Optionale weltweite Community-Datenbank. Nur wenn du dies aktivierst, ist ein " +
            "kostenloses HamQTH-Konto nötig. Die App funktioniert vollständig ohne Anmeldung.",
        "Optional worldwide community database. A free HamQTH account is only needed if you " +
            "enable this. The app works fully without any login."
    )
    val hamqthOptionalHint get() = s(
        "Optional – nur für die internationale Community-Suche. Zum Nutzen der App ist keine " +
            "Anmeldung nötig; alle Kernfunktionen laufen ohne Konto.",
        "Optional – only for the international community search. No login is required to use the " +
            "app; all core features work without an account."
    )
    val hamqthUser get() = s("HamQTH-Benutzername (optional)", "HamQTH username (optional)")
    val hamqthPass get() = s("HamQTH-Passwort (optional)", "HamQTH password (optional)")
    val headOffline get() = s("Offline", "Offline")
    val offlineText get() = s(
        "Die Rufzeichen-Analyse (Präfix, Land, geschätzte Klasse) funktioniert immer offline. " +
            "Zuvor online gefundene Rufzeichen werden lokal gespeichert und sind ohne Internet durchsuchbar.",
        "The call sign analysis (prefix, country, estimated class) always works offline. " +
            "Call signs found online before are stored locally and remain searchable without internet."
    )
    val noteSources get() = s(
        "Hinweis: Offizielle Halterdaten stammen aus den amtlichen Quellen (BNetzA, FCC). " +
            "Community-Datenbanken sind als solche gekennzeichnet und werden nie als „behördlich " +
            "bestätigt“ dargestellt. Ein vorübergehender Ausfall einer Quelle bedeutet nicht, " +
            "dass ein Rufzeichen nicht existiert.",
        "Note: official holder data comes from the official sources (BNetzA, FCC). Community " +
            "databases are marked as such and are never shown as “officially confirmed”. A temporary " +
            "outage of a source does not mean a call sign does not exist."
    )
    val osmAttr get() = s(
        "Geodaten © OpenStreetMap-Mitwirkende (ODbL). Der QTH-Locator wird " +
            "serverseitig aus der Anschrift über OpenStreetMap/Nominatim ermittelt.",
        "Geodata © OpenStreetMap contributors (ODbL). The QTH locator is derived on the " +
            "server from the address via OpenStreetMap/Nominatim."
    )
    val ctyAttr get() = s(
        "Länder-/DXCC-Zuordnung: CTY Country Files von Jim Reisert, AD1C (country-files.com), MIT-Lizenz.",
        "Country/DXCC data: CTY country files by Jim Reisert, AD1C (country-files.com), MIT licence."
    )
    val headAbout get() = s("Über", "About")
    fun versionLine(v: String) = s("Version $v", "Version $v")
    val developedBy get() = s("Entwickelt von Mathias Kasper", "Developed by Mathias Kasper")
    val contactFeedback get() = s("Kontakt & Feedback: app@saarmesh.de", "Contact & feedback: app@saarmesh.de")
    fun feedbackSubject(v: String) = s("Rufzeichen $v – Feedback", "Rufzeichen $v – feedback")
    val privacyPolicy get() = s("Datenschutzerklärung", "Privacy policy")
    val pickTitle get() = s("Standort auf der Karte wählen", "Choose location on the map")
    fun pickHint(sel: String) = s("Tippe auf deine Position. Gewählt: $sel", "Tap your position. Selected: $sel")
    val cancel get() = s("Abbrechen", "Cancel")
    val apply get() = s("Übernehmen", "Apply")

    // ---- messages (repository / viewmodel) -----------------------------------
    val sectionRelated get() = s("Weitere Rufzeichen dieser Person", "Other call signs of this holder")
    val relatedHint get() = s(
        "Gleicher Name und dieselbe Anschrift laut Amt.",
        "Same name and address according to the authority."
    )
    val unknownError get() = s("Unbekannter Fehler", "Unknown error")
    val offlineResults get() = s(
        "Offline – Ergebnisse aus lokalem Cache und Analyse.",
        "Offline – results from local cache and analysis."
    )
    val noOnlineHits get() = s(
        "Keine Online-Treffer – nur Offline-Analyse.",
        "No online matches – offline analysis only."
    )

    // ---- band plans ----------------------------------------------------------
    val bandsTitle get() = s("Bandpläne & Rechte", "Band plans & privileges")
    val bandsIntroDE get() = s(
        "Maximale Sendeleistung je Amateurfunkband nach Zeugnisklasse (A / E / N).",
        "Maximum transmit power per amateur band by licence class (A / E / N)."
    )
    val bandsColBand get() = s("Band", "Band")
    val bandsColRange get() = s("Frequenz", "Frequency")
    val bandsClassSummary get() = s("Klassen im Überblick", "Classes at a glance")
    // Class names come from the central GermanLicenceClass definition so the
    // band overview and the call sign search always use the same wording.
    val bandsClassN get() = GermanLicenceClass.N.label + s(
        ", seit 2024: 10 m, 2 m, 70 cm – nur in Deutschland gültig.",
        ", since 2024: 10 m, 2 m, 70 cm – valid in Germany only."
    )
    val bandsClassE get() = GermanLicenceClass.E.label + s(
        ": Kurzwelle (160/80/15/10 m) plus alle UKW-Bänder, bis 100 W. CEPT-Novice.",
        ": HF (160/80/15/10 m) plus all VHF/UHF bands, up to 100 W. CEPT Novice."
    )
    val bandsClassA get() = GermanLicenceClass.A.label + s(
        ": alle Amateurbänder, bis 750 W. CEPT/HAREC (weltweit).",
        ": all amateur bands, up to 750 W. CEPT/HAREC (worldwide)."
    )
    val bandsDisclaimer get() = s(
        "Angaben ohne Gewähr. Maßgeblich ist der amtliche Frequenzplan des jeweiligen Landes " +
            "(DE: BNetzA, US: FCC, CA: ISED).",
        "Provided without guarantee. The authoritative source is each country's official band plan " +
            "(DE: BNetzA, US: FCC, CA: ISED)."
    )

    // ---- favorites: distance & notes -----------------------------------------
    val favSortAdded get() = s("Zuletzt hinzugefügt", "Recently added")
    val favSortDistance get() = s("Nach Entfernung", "By distance")
    val favSortLabel get() = s("Sortierung", "Sort")
    val favNote get() = s("Notiz", "Note")
    val favNoteHint get() = s("Notiz zu diesem Rufzeichen …", "Note for this call sign …")
    val favEditNote get() = s("Notiz bearbeiten", "Edit note")
    val favSave get() = s("Speichern", "Save")
    val favCancel get() = s("Abbrechen", "Cancel")
    fun favDistanceKm(km: Int) = s("$km km entfernt", "$km km away")
    val favEditFavorite get() = s("Favorit bearbeiten", "Edit favorite")
    val favListAll get() = s("Alle", "All")
    val favListLabel get() = s("Liste", "List")
    val favNoList get() = s("Keine", "None")
    val favNewList get() = s("Neue Liste", "New list")
    val favNewListShort get() = s("+ Neu", "+ New")
    val favListNameHint get() = s("Listenname", "List name")
    val favCreate get() = s("Anlegen", "Create")
    val favDelete get() = s("Löschen", "Delete")
    val favDeleteListTitle get() = s("Liste löschen", "Delete list")
    fun favDeleteListMsg(name: String) = s(
        "Liste „$name“ löschen? Die enthaltenen Favoriten bleiben erhalten und werden nur nicht mehr gruppiert.",
        "Delete list “$name”? The favorites in it are kept and simply become ungrouped."
    )
    val favManageHint get() = s("Lange auf eine Liste tippen, um sie zu löschen.", "Long-press a list to delete it.")
    val favNoQth get() = s(
        "Für die Entfernungssortierung im Reiter „Einstellungen\" deinen Standort setzen.",
        "Set your location in the Settings tab to sort favorites by distance."
    )

    // ---- tools hub ----------------------------------------------------------
    val toolsTitle get() = s("Werkzeuge", "Tools")
    val toolBack get() = s("Zurück", "Back")
    val toolCalc get() = s("Rechner", "Calculators")
    val toolCalcSub get() = s("Antenne, Leistung, EIRP/ERP, Koax", "Antenna, power, EIRP/ERP, coax")
    val toolRef get() = s("Referenz", "Reference")
    val toolRefSub get() = s("Q-Codes, RST, NATO-Alphabet", "Q-codes, RST, NATO alphabet")
    val toolBandsSub get() = s("Bandpläne & Rechte nach Klasse", "Band plans & privileges by class")
    val toolLog get() = s("Logbuch", "Logbook")
    val toolLogSub get() = s("QSOs erfassen und als ADIF exportieren", "Log QSOs and export as ADIF")

    // ---- calculators --------------------------------------------------------
    val calcFreqMhz get() = s("Frequenz (MHz)", "Frequency (MHz)")
    val calcAntenna get() = s("Antennenlänge", "Antenna length")
    val calcDipole get() = s("Halbwellen-Dipol (λ/2)", "Half-wave dipole (λ/2)")
    val calcVertical get() = s("Viertelwelle (λ/4)", "Quarter-wave (λ/4)")
    val calcLoop get() = s("Ganzwellen-Schleife", "Full-wave loop")
    val calcWavelength get() = s("Wellenlänge", "Wavelength")
    val calcPower get() = s("Leistung: dBm ↔ Watt", "Power: dBm ↔ watts")
    val calcWatt get() = s("Watt", "Watts")
    val calcEirp get() = s("EIRP / ERP", "EIRP / ERP")
    val calcTxPower get() = s("Sendeleistung (W)", "TX power (W)")
    val calcCableLoss get() = s("Kabeldämpfung (dB)", "Cable loss (dB)")
    val calcGain get() = s("Antennengewinn (dBi)", "Antenna gain (dBi)")
    val calcErp get() = s("ERP (bezogen auf Dipol)", "ERP (over dipole)")
    val calcCoax get() = s("Koax-Dämpfung", "Coax attenuation")
    val calcCable get() = s("Kabel", "Cable")
    val calcLengthM get() = s("Länge (m)", "Length (m)")
    val calcLoss get() = s("Dämpfung", "Loss")
    val calcRemaining get() = s("Leistung am Antennenfuß", "Power at the antenna")
    val calcGuideline get() = s("Richtwerte – ohne Gewähr.", "Guideline values – no guarantee.")
    val calcHintN get() = s(
        "Klasse N: max. 10 W ERP auf 10 m, 6,1 W ERP auf 2 m/70 cm.",
        "Class N: max 10 W ERP on 10 m, 6.1 W ERP on 2 m/70 cm."
    )

    // ---- reference ----------------------------------------------------------
    val refQ get() = s("Q-Codes", "Q-codes")
    val refRst get() = s("RST-System", "RST system")
    val refNato get() = s("NATO-Alphabet", "NATO alphabet")

    // ---- logbook ------------------------------------------------------------
    val logEmpty get() = s("Noch keine QSOs. Tippe auf +, um einen Eintrag anzulegen.", "No QSOs yet. Tap + to add one.")
    val logAdd get() = s("QSO hinzufügen", "Add QSO")
    val logQsoFromDetail get() = s("QSO anlegen", "Log QSO")
    val logSaved get() = s("Im Logbuch gespeichert", "Saved to logbook")
    val logExport get() = s("ADIF exportieren", "Export ADIF")
    val logCallsign get() = s("Rufzeichen", "Call sign")
    val logDate get() = s("Datum (JJJJMMTT)", "Date (YYYYMMDD)")
    val logTime get() = s("Zeit UTC (HHMM)", "Time UTC (HHMM)")
    val logBand get() = s("Band", "Band")
    val logBandNone get() = s("– kein Band –", "– no band –")
    val logFreq get() = s("Frequenz (MHz, optional)", "Frequency (MHz, optional)")
    val logFreqHint get() = s("z. B. 7,074 – das Band wird automatisch gesetzt", "e.g. 7.074 – the band is set automatically")
    fun logFreqBand(band: String) = s("Band $band aus der Frequenz ermittelt", "Band $band derived from frequency")
    val logFreqOutside get() = s("Frequenz liegt in keinem Amateurfunkband", "Frequency is outside the amateur bands")
    val logFreqInvalid get() = s("Bitte eine Zahl in MHz eingeben", "Please enter a number in MHz")
    val logMode get() = s("Betriebsart", "Mode")
    val logRstSent get() = s("RST gesendet", "RST sent")
    val logRstRcvd get() = s("RST empfangen", "RST rcvd")
    val logName get() = s("Name", "Name")
    val logGrid get() = s("Locator", "Locator")
    val logComment get() = s("Bemerkung", "Comment")
    val logDeleteTitle get() = s("QSO löschen", "Delete QSO")
    val logDeleteMsg get() = s("Diesen Logbuch-Eintrag löschen?", "Delete this logbook entry?")
    val logExportEmpty get() = s("Keine QSOs zum Exportieren.", "No QSOs to export.")
    val logShareTitle get() = s("Logbuch (ADIF)", "Logbook (ADIF)")

    // ---- repeater search (repeatermap.de deep link) --------------------------
    val toolRpt get() = s("Relais in der Nähe", "Repeaters nearby")
    val toolRptSub get() = s("Link zur Umkreissuche auf repeatermap.de", "Link to the radius search on repeatermap.de")

    // ---- DX-Cluster ----------------------------------------------------------------
    val toolDx get() = s("DX-Cluster", "DX cluster")
    val toolDxSub get() = s("Wer gerade wo aktiv ist – nach Band, Betriebsart, Kontinent", "Who is on the air now – by band, mode, continent")
    val dxAllBands get() = s("Alle Bänder", "All bands")
    fun dxMode(m: String?) = when (m?.uppercase()) {
        null -> s("Alle Betriebsarten", "All modes")
        "DIGI" -> s("Digital", "Digital")
        else -> m
    }
    fun dxCont(c: String?) = when (c?.uppercase()) {
        null -> s("Alle Kontinente", "All continents")
        "EU" -> s("Europa", "Europe")
        "AF" -> s("Afrika", "Africa")
        "AS" -> s("Asien", "Asia")
        "NA" -> s("Nordamerika", "North America")
        "SA" -> s("Südamerika", "South America")
        "OC" -> s("Ozeanien", "Oceania")
        else -> c
    }
    fun dxCount(n: Int, minutes: Int) = s("$n Spots · letzte $minutes min", "$n spots · last $minutes min")
    val dxLoading get() = s("Lade Spots …", "Loading spots …")
    val dxError get() = s("DX-Cluster konnte nicht geladen werden. Bitte Internetverbindung prüfen.",
        "Could not load the DX cluster. Please check your connection.")
    val dxEmpty get() = s("Keine Spots für diesen Filter in den letzten 30 Minuten.",
        "No spots for this filter in the last 30 minutes.")
    val dxTapHint get() = s("Tippe auf einen Spot, um das Rufzeichen nachzuschlagen. Aktualisiert sich jede Minute.",
        "Tap a spot to look up the call sign. Refreshes every minute.")
    fun dxSource(name: String) = s("Daten: $name", "Data provided by $name")
    fun dxAge(min: Long) = if (min < 1) s("gerade", "now") else s("vor $min min", "$min min ago")
    fun dxNotFound(call: String) = s("$call nicht gefunden", "$call not found")
    val dxOpening get() = s("Suche …", "Looking up …")

    // ---- Locator-Werkzeuge -------------------------------------------------------
    val toolLoc get() = s("Locator & Peilung", "Locator & bearing")
    val toolLocSub get() = s("Locator ↔ Koordinaten, Entfernung, Peilung, Kompass", "Locator ↔ coordinates, distance, bearing, compass")
    val locInputHint get() = s("JN39KF oder 49.24, 6.99", "JN39KF or 49.24, 6.99")
    val locInvalid get() = s("Kein gültiger Locator und keine Koordinaten", "Not a valid locator or coordinates")
    val locCopied get() = s("Kopiert", "Copied")
    val locCopyHint get() = s("Tippe auf einen Wert, um ihn zu kopieren.", "Tap a value to copy it.")
    val locConvertTitle get() = s("Locator ↔ Koordinaten", "Locator ↔ coordinates")
    val locInputLabel get() = s("Locator oder Koordinaten", "Locator or coordinates")
    val locUseOwn get() = s("Eigener Standort", "My QTH")
    val locLocator6 get() = s("Locator (6)", "Locator (6)")
    val locLocator8 get() = s("Locator (8)", "Locator (8)")
    val locDecimal get() = s("Dezimal", "Decimal")
    val locLat get() = s("Breite", "Latitude")
    val locLon get() = s("Länge", "Longitude")
    fun locCellNote(loc: String, size: String) = s(
        "Koordinaten = Mitte des Feldes $loc (ca. $size).",
        "Coordinates = centre of square $loc (approx. $size)."
    )
    val locPathTitle get() = s("Entfernung & Peilung", "Distance & bearing")
    val locFrom get() = s("Von (A)", "From (A)")
    val locTo get() = s("Nach (B)", "To (B)")
    val locSwap get() = s("Tauschen", "Swap")
    val locDistance get() = s("Entfernung", "Distance")
    val locDistanceMi get() = s("Entfernung (Meilen)", "Distance (miles)")
    val locBearing get() = s("Peilung A → B", "Bearing A → B")
    val locReverse get() = s("Gegenpeilung B → A", "Reverse B → A")
    val locLongPath get() = s("Long Path", "Long path")
    val locCenterNote get() = s("Bei Locatoren wird mit der Feldmitte gerechnet.", "Locators are calculated from the centre of the square.")
    val locNoOwn get() = s("Tipp: Mit deinem Locator in den Einstellungen ist A automatisch dein Standort.",
        "Tip: set your locator in the settings and A becomes your QTH automatically.")
    val locCompassTitle get() = s("Kompass zum Ziel", "Compass to target")
    val locNoSensor get() = s("Dieses Gerät hat keinen Kompass-Sensor.", "This device has no compass sensor.")
    val locCompassNeedTarget get() = s("Gib oben A und B ein – dann zeigt der Pfeil die Richtung zu B.",
        "Enter A and B above – the arrow then points towards B.")
    val locOnTarget get() = s("✓ Richtung stimmt", "✓ On target")
    fun locTurnRight(d: Int) = s("$d° nach rechts drehen", "Turn $d° right")
    fun locTurnLeft(d: Int) = s("$d° nach links drehen", "Turn $d° left")
    fun locHeadingNow(h: String, t: String) = s("Gerät zeigt $h · Ziel $t (rechtweisend)", "Device heading $h · target $t (true north)")
    val locCompassHint get() = s(
        "Handy flach halten, Oberkante zeigt die Blickrichtung. Fern von Metall und Magneten; " +
            "bei ungenauer Anzeige das Handy in einer Acht bewegen. Für die Antennenausrichtung nur als Anhaltspunkt.",
        "Hold the phone flat, the top edge is the viewing direction. Keep away from metal and magnets; " +
            "if inaccurate, move the phone in a figure eight. A rough guide for antenna alignment only."
    )

    // ---- Funkwetter ------------------------------------------------------------
    val toolWx get() = s("Funkwetter", "Propagation")
    val toolWxSub get() = s("Sonnenflux, K-/A-Index, Bandbedingungen, Grayline", "Solar flux, K/A index, band conditions, grayline")
    val wxLoading get() = s("Lade Funkwetter …", "Loading propagation …")
    val wxError get() = s("Funkwetter konnte nicht geladen werden. Bitte Internetverbindung prüfen.",
        "Could not load propagation data. Please check your connection.")
    val wxRetry get() = s("Erneut versuchen", "Retry")
    val wxWidgetError get() = s("Keine Daten – tippen zum Öffnen", "No data – tap to open")
    val wxWidgetStale get() = s("Daten evtl. veraltet", "Data may be outdated")
    val wxRefresh get() = s("Aktualisieren", "Refresh")
    fun wxUpdated(t: String) = s("Stand: $t", "Updated: $t")
    val wxStale get() = s("Daten evtl. veraltet – Quelle gerade nicht erreichbar.", "Data may be outdated – source currently unreachable.")
    val wxSolar get() = s("Sonne & Erdmagnetfeld", "Sun & geomagnetic field")
    val wxSfi get() = s("Sonnenflux (SFI)", "Solar flux (SFI)")
    val wxSsn get() = s("Sonnenflecken", "Sunspots")
    val wxA get() = s("A-Index", "A index")
    val wxK get() = s("K-Index", "K index")
    val wxXray get() = s("Röntgen", "X-ray")
    val wxWind get() = s("Sonnenwind", "Solar wind")
    val wxBz get() = s("Bz", "Bz")
    val wxGeomag get() = s("Magnetfeld", "Geomag. field")
    val wxNoise get() = s("Störpegel", "Noise level")
    val wxHf get() = s("KW-Bedingungen", "HF conditions")
    val wxBand get() = s("Bänder", "Bands")
    val wxDay get() = s("Tag", "Day")
    val wxNight get() = s("Nacht", "Night")
    val wxVhf get() = s("UKW-Phänomene", "VHF phenomena")
    val wxKpTitle get() = s("Kp-Index, letzte 48 h", "Kp index, last 48 h")
    val wxKpHint get() = s("Kp 0–3 ruhig · 4 unruhig · ab 5 Sturm (Kurzwelle gestört, Aurora möglich)",
        "Kp 0–3 quiet · 4 unsettled · 5+ storm (HF disturbed, aurora possible)")
    val wxScales get() = s("NOAA-Skalen", "NOAA scales")
    val wxScalesHint get() = s("R = Funk-Blackout · S = Strahlungssturm · G = geomagnetischer Sturm (0 = keiner)",
        "R = radio blackout · S = radiation storm · G = geomagnetic storm (0 = none)")
    val wxGray get() = s("Grayline an deinem Standort (UTC)", "Grayline at your location (UTC)")
    val wxGrayNoQth get() = s("Trage in den Einstellungen deinen Locator ein, dann siehst du hier Sonnenauf- und -untergang für die Grayline.",
        "Set your locator in the settings to see sunrise and sunset for grayline here.")
    val wxSunrise get() = s("Sonnenaufgang", "Sunrise")
    val wxSunset get() = s("Sonnenuntergang", "Sunset")
    val wxGrayHint get() = s("Rund ±30 min um Sonnenauf- und -untergang ist die Dämpfung auf den unteren KW-Bändern besonders gering – gut für DX auf 160–40 m.",
        "Around ±30 min of sunrise and sunset absorption on the low HF bands is especially low – good for DX on 160–40 m.")
    val wxPolarDay get() = s("Polartag – kein Sonnenuntergang", "Polar day – no sunset")
    val wxPolarNight get() = s("Polarnacht – kein Sonnenaufgang", "Polar night – no sunrise")
    val wxSources get() = s("Daten", "Data")
    val wxCalcNote get() = s("Bandbedingungen sind berechnete Richtwerte für die Nordhalbkugel.",
        "Band conditions are calculated estimates for the northern hemisphere.")

    fun wxCondition(v: String?): String = when (v?.trim()?.lowercase()) {
        "good" -> s("Gut", "Good")
        "fair" -> s("Mittel", "Fair")
        "poor" -> s("Schlecht", "Poor")
        "band closed" -> s("Geschlossen", "Closed")
        null, "" -> "–"
        else -> v
    }

    fun wxGeomagText(v: String?): String = when (v?.trim()?.uppercase()) {
        "VR QUIET" -> s("Sehr ruhig", "Very quiet")
        "QUIET" -> s("Ruhig", "Quiet")
        "UNSETTLD", "UNSETTLED" -> s("Unruhig", "Unsettled")
        "ACTIVE" -> s("Aktiv", "Active")
        "MIN STORM" -> s("Leichter Sturm", "Minor storm")
        "MAJ STORM" -> s("Starker Sturm", "Major storm")
        "SEV STORM" -> s("Schwerer Sturm", "Severe storm")
        "EXT STORM" -> s("Extremer Sturm", "Extreme storm")
        null, "" -> "–"
        else -> v
    }

    fun wxVhfName(name: String, location: String): String = when (name.lowercase() to location.lowercase()) {
        "vhf-aurora" to "northern_hemi" -> s("Aurora (Nordhalbkugel)", "Aurora (northern hemisphere)")
        "e-skip" to "europe" -> s("Es Europa 2 m", "Es Europe 2 m")
        "e-skip" to "europe_4m" -> s("Es Europa 4 m", "Es Europe 4 m")
        "e-skip" to "europe_6m" -> s("Es Europa 6 m", "Es Europe 6 m")
        "e-skip" to "north_america" -> s("Es Nordamerika 2 m", "Es North America 2 m")
        else -> "$name ($location)"
    }
    val rptIntro get() = s(
        "Sucht Relais im Umkreis auf repeatermap.de und zeigt das Ergebnis direkt im Browser an.",
        "Searches repeaters around you on repeatermap.de and shows the result in the browser."
    )
    val rptPosition get() = s("Standort", "Position")
    val rptSrcGps get() = s("Aktueller Standort", "Current location")
    val rptSrcOwn get() = s("Eigene Station", "Own station")
    val rptSrcMap get() = s("Auf der Karte wählen", "Pick on map")
    val rptSrcGpsSub get() = s("Ungefährer Standort des Geräts", "Approximate device location")
    fun rptSrcOwnSub(loc: String?) = if (loc != null) s("Aus den Einstellungen ($loc)", "From settings ($loc)")
        else s("Aus den Einstellungen", "From settings")
    val rptSrcOwnMissing get() = s(
        "Noch nicht gesetzt – im Reiter „Einstellungen“ festlegen",
        "Not set yet – set it in the Settings tab"
    )
    val rptSrcMapSub get() = s("Position auf repeatermap.de setzen", "Set the position on repeatermap.de")
    val rptModes get() = s("Betriebsarten", "Modes")
    val rptBands get() = s("Bänder", "Bands")
    val rptRadius get() = s("Umkreis", "Radius")
    val rptAllHint get() = s("Nichts ausgewählt = alle", "Nothing selected = all")
    val rptReset get() = s("Filter zurücksetzen", "Reset filters")
    val rptBandOther get() = s("Sonstige", "Other")
    val rptShow get() = s("Relais anzeigen", "Show repeaters")
    val rptLocating get() = s("Standort wird ermittelt …", "Getting location …")
    val rptNoPermission get() = s(
        "Ohne Standortfreigabe kannst du „Eigene Station“ oder „Auf der Karte wählen“ nutzen.",
        "Without location access you can use “Own station” or “Pick on map”."
    )
    val rptLocationOff get() = s(
        "Standort nicht verfügbar. Ist die Standortermittlung im Gerät eingeschaltet?",
        "Location unavailable. Is location turned on in the device settings?"
    )
    val rptNoBrowser get() = s("Kein Browser zum Öffnen gefunden.", "No browser found to open the link.")
    val rptCredit get() = s(
        "Öffnet die Umkreissuche auf repeatermap.de (DK3ML) im Browser. Die App selbst lädt " +
            "und speichert keine Relaisdaten; dein Standort wird auf ca. 1 km gerundet im Link übergeben.",
        "Opens the radius search on repeatermap.de (DK3ML) in the browser. The app itself does not " +
            "load or store any repeater data; your position is passed in the link, rounded to about 1 km."
    )
}
