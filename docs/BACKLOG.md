# Backlog – Ideen für kommende Versionen

## Status

- **2.0 = v1.14.2 (30)** – als erster Produktions-Release eingereicht (18./19.09.2026), in Prüfung.
  Erste Einreichung (v29) wurde abgelehnt, weil der Prüfer die optionalen HamQTH-Felder als
  Login-Wand gewertet hat → in v30 klar als optional gekennzeichnet + „Anmeldedaten: Nein" gespeichert.

- **v1.15.1 (32)** – am 02.11.2026 als Produktions-Release eingereicht, **gestaffelter Roll-out 20 %**
  (verwaltete Veröffentlichung ist aktiv → nach Googles Freigabe noch manuell „Veröffentlichen“,
  danach bei stabilen Absturzzahlen auf 100 % erhöhen). Download-Größe durch R8: 1,82 MB (−6 MB).
  Produktion ist aktuell nur in **14 Ländern** ausgerichtet (BE, DE, DK, FR, GR, NL, NO, PL, PT, SE,
  CH, ES, CZ, AT) – u. a. USA, Kanada, Finnland, Ungarn, Litauen, Rumänien fehlen. Klären, ob gewollt.
- Play-Hinweise zu v32 (keine Blocker): veraltete Edge-to-Edge-APIs, R8-Optimierung weiter ausbaubar,
  native Debug-Symbole fehlen. Frist Arbeitsspeicher-/DEX-Standards: **Feb. 2027** – geprüft 09.12.2026, erfüllt (s. u.).

- **v1.18.0 (35)** – am 15.11.2026 als Produktions-Release eingereicht (**vollständiger Roll-out**,
  nicht gestaffelt), zusammen mit 7 neuen Ländern, en-US/en-GB-Texten und Datensicherheit.
  v1.15.1 (32) vorher auf 100 % abgeschlossen. v1.17.0 (34) nur im internen Test (übersprungen).
  **Live** (Produktion, vollständiger Roll-out, 21 Länder; Stand 09.12.2026: 138 Installationen auf v35 = 66,7 %).

## Geplant für 2.1

- [x] **R8 aktiviert** in v1.15.1 (32), zusammen mit activity-compose 1.10.1 wegen Edge-to-Edge-Hinweis – (`isMinifyEnabled = true`, `isShrinkResources = true`) inkl. Keep-Regeln für
      Room, osmdroid und JSON-Parsing. Play meldet aktuell: DEX-Optimierung „Niedrig",
      unkomprimierte DEX-Größe 21,8 MB. Mapping-Datei wird dann automatisch mit hochgeladen.
      **Nur mit eigener geschlossener Test-Beta vor Produktion.**
- [x] **Native Debug-Symbole** im Release-Build (`ndk { debugSymbolLevel = "FULL" }`) eingetragen
      (12.11.2026), kommt mit dem nächsten Release. Hinweis: Die .so-Dateien stammen nur aus
      AndroidX-Bibliotheken (graphics.path, datastore) und sind evtl. schon gestrippt – falls Play
      die Warnung weiter zeigt, ist sie harmlos und kann ignoriert werden. **Bestätigt (v34):** AAB enthält
      keine Symbol-Dateien (AndroidX-.so sind gestrippt) → Warnung bleibt, ignorieren.
- [x] **Backend: Rumänien-Import repariert** (15.11.2026): ANCOM liefert seit ~06.11. das
      Zwischenzertifikat nicht mit → `ro_import.py` lädt `certs/GeoTrustTLSRSACAG1.pem` zusätzlich
      (Prüfung bleibt an). Zertifikat läuft 11/2027 ab.
- [x] **Länder-Ausrichtung erweitert** (15.11.2026, zur Prüfung eingereicht): US, CA, FI, HU, LT, RO
      (+1) ergänzt – für diese Länder hat das Backend amtliche Quellen.
- [x] **Datensicherheit** (15.11.2026): „Ungefährer Standort“ = erhoben, nicht geteilt (nutzerinitiiert),
      sitzungsspezifisch, optional, Zweck App-Funktionen. Verschlüsselung: ja; kein Konto.
- [x] **Relaissuche „in der Nähe" per Deeplink** in v1.16.0 (33): Werkzeuge → „Relais in der Nähe".
      DK3ML hat am 02.11.2026 das Verlinken ausdrücklich erlaubt und das Deeplink-Format vorgeschlagen.
      Die App öffnet `repeatermap.de/aroundme.php?step=2&lat=..&lon=..&radius_km=..&modes[]=..&bands[]=..`
      im Custom Tab, lädt/speichert **keine** Relaisdaten. Positionsquelle: ungefährer Gerätestandort
      (ACCESS_COARSE_LOCATION, kein Play Services), eigene Station aus den Einstellungen, oder Auswahl
      auf der Karte von repeatermap.de. Koordinaten auf 2 Nachkommastellen (~1 km) gerundet.
      Getestet (02.11.2026): Modi und Bänder einzeln und kombiniert funktionieren; Werte sind
      case-sensitiv (`DStar`, nicht `D-Star`/`dmr` → wird ignoriert); Radius nur 25/50/100/150.
      DK3ML (02.11.2026): Text ok; da nur verlinkt wird, als Link beschreiben, nicht als „Relaisdaten“.
      Code: `data/tools/RepeaterMap.kt`, `ui/tools/RepeaterSearchScreen.kt`.
      **Play Console:** Datensicherheit um „Ungefährer Standort" ergänzen (wird nicht vom Entwickler
      erhoben, nur im Link an repeatermap.de übergeben).
- [ ] **Relaisliste in der App selbst** (eigene Anzeige statt Deeplink) – Hybrid:
      - Standardquelle für alle: **repeatermap.de (DK3ML)** – Anfrage auf Datenzugang/API am
        20.10.2026 über das Kontaktformular verschickt. **Absage (Anfang 11/2026):** DK3ML gibt derzeit
        keine API-Keys für Projekte heraus, die die Daten öffentlich anzeigen (Sorge vor Aufsplitterung
        der Community und veralteten Kopien; repeatermap.de hat selbst „Relais im Umkreis").
        Angebot: in ein paar Monaten erneut fragen (frühestens ~02/2027). **Keine Daten von
        repeatermap.de übernehmen oder abgreifen.** Idee: in der App nur auf repeatermap.de verlinken.
        repeatermap.de hat eine JSON-API (repeatermap.de/api.php): Token nur auf Anfrage (Kontaktformular),
        Umkreissuche weltweit, Rate-Limits ohne Zahlen. Endpunkte/Felder/Lizenz nicht öffentlich dokumentiert –
        mit dem Token erfragen. Token gehört auf den eigenen Server, nicht in die App. Import wie die Länderregister
        (`repeaters.sqlite`, wöchentlicher Timer), Endpunkt „Relais in der Nähe" mit
        Entfernung/Peilung, Filter nach Band/Modus, Quellenangabe „Daten: repeatermap.de (DK3ML)".
      - Optional: **RepeaterBook Connect** – On-Device-ContentProvider
        (`content://com.zbm2.repeaterbook.RBContentProvider/repeaters`), nur für Nutzer mit
        installierter RepeaterBook-App + Connect-Abo. Umschalter wie bei HamQTH; Daten verlassen
        das Gerät nicht. Android-11+-Paketsichtbarkeit (`<queries>`) im Manifest nötig.
      - Alternative/Zweitanfrage: DARC-Relaisliste (relaislisten.darc.de, DL3EL / DARC-VUS-Referat).
      - Geprüft: BNetzA „Standorte von automatisch arbeitenden Amateurfunkstellen"
        (ans.bundesnetzagentur.de/Amateurfunk/Standorte.aspx) – Seite zeigt nur „in Vorbereitung", keine Daten.
- [x] **Klassenbezeichnungen vereinheitlicht** (Nutzerhinweis DO6KAP): zentrale Definition
      `data/model/GermanLicenceClass.kt` nach AFuV-Novelle 2024 – N = Einstiegsklasse,
      E = mittlere Stufe, A = volle Klasse. Suche, Detail, Offline-Analyse und Bänder-Übersicht
      nutzen sie; alte Bezeichnungen aus Cache/Favoriten werden beim Lesen umgesetzt.
- [x] **Logbuch: Frequenzfeld** (Nutzerhinweis DO6KAP): optionales Feld „Frequenz (MHz)“,
      Band wird daraus abgeleitet (`data/tools/AmateurBands.kt`), Band als Dropdown mit
      ADIF-Bandnamen, ADIF-Export schreibt BAND und FREQ. DB-Version 5 (Spalte `qso.freqMhz`).
      **Vor Release testen:** Update einer bestehenden Installation mit Logbuch-Einträgen
      (Migration 4→5), damit keine QSOs verloren gehen.
- [x] **Englischer Store-Eintrag (en-US)** aktualisiert (15.11.2026), inkl. Relaissuche und
      Logbuch-Frequenz. Standardsprache ist de-DE; Übersetzungen en-US und en-GB.
- [x] **en-GB-Store-Eintrag** an en-US angeglichen. Alle 4 Änderungen am 15.11.2026 zur Prüfung eingereicht.

## Später (evtl. AGP-Upgrade)

- [x] **AGP 9** in v1.18.1 (36), 09.12.2026: AGP 9.5.3 mit eingebautem Kotlin (kotlin-android-Plugin
      entfernt, `kotlinOptions` → `kotlin { compilerOptions }`), Gradle 9.6.0, Kotlin 2.4.21, KSP 2.3.15,
      Room 2.8.5. Room-Schema-Hash unverändert (v35 = v36), DEX 3,35 MB (vorher 3,45 MB).
- [x] **Play-Anforderungen 02/2027 geprüft** (09.12.2026): DEX-Regel (25 % Optimierung/Verschleierung/
      Verkleinerung) gilt erst ab 10 MB DEX → App hat 3,35 MB, nicht betroffen. 16-KB-Seiten: beide
      nativen Libs (androidx.graphics.path, datastore_shared_counter) auf allen ABIs 16-KB-ausgerichtet.
      Speicher-/Bitmap-Grenzwerte: in Android Vitals im Blick behalten (P90 im Feld).

## Erledigt

- [x] **Koax-Rechner: Kabel „Hyperflex 5"** – umgesetzt in v1.14.0 mit den echten
      Dämpfungswerten aus dem M&P-Datenblatt (28/144/432/1296 MHz = 4,1 / 9,6 / 17,0 / 30,5 dB/100 m).
- [x] **Weitere Rufzeichen derselben Person** – umgesetzt in v1.14.0. Umkehrsuche über
      Name + Anschrift; DE aus der BNetzA-Rufzeichenliste (PDF → `de_afu.sqlite` via pdftotext,
      wöchentlicher Timer), HU/NO/RO/PL aus dem lokalen Halterdatensatz. Feld `related` in der
      API-Antwort, in der Detailansicht verlinkt. Beispiel DK6IEC ↔ DN6IEC bestätigt.
- [x] **QSO aus der Detailansicht anlegen** – umgesetzt in v1.14.1 (vorbelegtes Rufzeichen/Name/Locator).
- [x] **HamQTH-Felder als optional gekennzeichnet** – v1.14.2 (Play-Review-Fix).

## Offen – Werkzeuge / Funktionen

- [x] **DX-Cluster** in v1.19.0 (37), 09.12.2026: Werkzeuge → „DX-Cluster“ (2. Karte).
      Backend `GET /api/v1/dxcluster?band=&mode=&cont=&call=&limit=` (`/opt/hamapi/app/dxcluster.py`,
      Tests `tests/test_dxcluster.py`): HamQTH API v2 (`/api/v2/spots`, frei, kein Key; HamQTH bittet um
      ≥15 s Abstand und Quellenangabe „Data provided by HamQTH.com“) → 1 Abruf/min, rollendes Fenster
      30 min (max. 2000 Spots), Filter serverseitig. App: `DxClusterDataSource.kt`, `ui/tools/DxClusterScreen.kt`,
      Auto-Refresh 60 s, Tippen → Rufzeichen-Detail (`openCallsign` mit „nicht gefunden“-Toast).
- [x] **Funkwetter-Widget** in v1.19.0 (37): `widget/PropagationWidget.kt` (AppWidgetProvider + RemoteViews,
      keine Glance-Abhängigkeit), `updatePeriodMillis` 30 min, letzter Stand in SharedPreferences gecacht,
      Tippen → `MainActivity` mit `EXTRA_OPEN_TOOL=WX` (launchMode singleTop, `onNewIntent`).
      Datensicherheit unverändert (nur Abruf vom eigenen Server, keine Nutzerdaten).
      **Nicht auf Gerät getestet** – Widget-Darstellung/Größen im internen Test prüfen.
- [x] **Offline-Analyse: alle DXCC-Gebiete** in v1.19.1 (38), 09.12.2026 (Testbefund: YB7ONC im DX-Cluster
      „Land unbekannt“). Vorher nur ~45 Präfixe hart codiert. Jetzt `assets/dxcc.csv` aus AD1C cty.csv
      (country-files.com, MIT-Lizenz → `assets/cty-LICENSE.txt` + Hinweis unter Einstellungen),
      Generator `tools/gen_dxcc.py` (ISO-Zuordnung via /usr/share/zoneinfo/iso3166.tab + Aliasliste),
      Parser `data/analyzer/Dxcc.kt` (exakte Calls vor längstem Präfix, Zonen-Overrides, Zonen nur wenn
      eindeutig). Geprüft per Python-Port (YB, VK4, VE2, 9M6, UA2, KH6, 4U1UN …).
      **v1.19.1 (38) stürzte beim Start ab** (interner Test, 09.12.2026): `Regex("\{([A-Z]{2})}")` – JVM ok,
      Androids ICU: U_REGEX_RULE_SYNTAX → ExceptionInInitializerError in Application.onCreate.
      Behoben in **v1.19.2 (39)**: Metazeichen maskiert, Regex lazy, Dxcc komplett try/catch-gesichert.
      **Vor jedem Release:** `python3 tools/check_regex_icu.py` (kompiliert alle Kotlin-Regex mit libicu).
      **Pflege:** cty.csv wird ca. monatlich aktualisiert → vor größeren Releases
      `python3 tools/gen_dxcc.py` laufen lassen und dxcc.csv mitcommitten.
- [ ] Ideen: Logbuch ausbauen (QSO bearbeiten, ADIF-Import, Filter), Rufzeichen per „Teilen“ nachschlagen,
      RBN-Spots (HamQTH API v2) im DX-Cluster.

- [x] **Funkwetter** in v1.17.0 (34), 15.11.2026: Werkzeuge → „Funkwetter“ (erste Karte).
      Backend-Endpunkt `GET /api/v1/propagation` (`/opt/hamapi/app/propagation.py` auf bold-wright,
      Tests in `tests/test_propagation.py`): N0NBH `hamqsl.com/solarxml.php` (Nutzung erlaubt, Credit
      muss erhalten bleiben; N0NBH bittet um wenige Verbindungen → 30 min Server-Cache, App fragt nur
      unser Backend) + NOAA SWPC Kp (48 h) und R/S/G-Skalen (gemeinfrei). Bei Ausfall: letzte gute
      Kopie mit `stale`. App: `data/remote/PropagationDataSource.kt`, `ui/tools/PropagationScreen.kt`,
      Grayline = Sonnenauf-/-untergang am eigenen QTH on-device (`data/tools/SunTimes.kt`, ohne
      java.time wegen minSdk 24; geprüft: Saarbrücken 15.11. 06:42/15:51 UTC).
      Release v1.17.0 auf GitHub, **noch nicht in der Play Console**. Datensicherheit unverändert
      (kein Standort, nur Abruf vom eigenen Server).
- [x] **Locator & Peilung** in v1.18.0 (35), 15.11.2026: Werkzeuge → „Locator & Peilung“.
      `data/tools/Locator.kt` (Maidenhead 2–10 Stellen → Feldmitte, Koordinaten-Parser für
      „49.24, 6.99“ / „49,24 6,99“ / „49.24N 6.99E“ / „N49 E7“ / „;“-getrennt, DMS, Kurz-/Langweg,
      Gegenpeilung, 16-teilige Himmelsrichtung DE/EN), `ui/tools/LocatorToolsScreen.kt`.
      A = eigener QTH (Vorgabe), B frei. Kompass: Rotationsvektor-Sensor, rechtweisend über
      `GeomagneticField`, Glättung, Display-Drehung berücksichtigt. Rechenlogik per Python-Port
      geprüft (JN39LF, FN20XR, QF56OD, Rundreise 10 Stellen). Nicht auf echtem Gerät getestet.
- [ ] Satelliten-Überflüge (TLE/SGP4) – aufwändigster Brocken.
- [x] **DE-Suche robuster** (Backend, 15.11.2026, ohne App-Update wirksam): fällt die Live-Suche
      der BNetzA aus (Timeout/nicht erreichbar), antwortet `app/de_list.py` aus `de_afu.sqlite`
      (wöchentliche BNetzA-Rufzeichenliste) – Quelle „BNetzA-Rufzeichenliste (Stand TT.MM.JJJJ)“,
      offiziell, inkl. Locator und „weitere Rufzeichen“, **nicht gecacht** (nächste Abfrage probiert
      wieder live). Bei definitivem „nicht gefunden“ der Live-Suche kein Rückgriff. BNetzA-Timeout
      je Anfrage 8 s (vorher 12 s). Tests: `tests/test_de_list.py`.

## Offen – Unterstützung / Spenden

- Ko-fi: https://ko-fi.com/saarmesh — externe Unterstützen-Seite unter docs/unterstuetzen.html
  (GitHub Pages). **Bewusst NICHT in der App / nicht auf der app-verlinkten Datenschutzseite**
  (Google-Play-Anti-Steering; vgl. AnkiDroid-Fall). Nur extern teilen.
- [ ] Optional: freiwillige „Unterstützer-Version" über Google Play Billing (Trinkgeld-Kauf +
      kosmetisches Badge im Über-Bereich). Richtlinienkonform, aber Play-Billing-Integration nötig.

## Geprüft & verworfen

- **Gesamtkarte aller Rufzeicheninhaber (DE)**: nicht umsetzen. BNetzA-Liste ist Opt-out (Anschrift
  nur ohne Widerspruch), aber eine durchblätterbare Wohnort-Karte wäre eine neue Verarbeitung
  (Zweckbindung/DSGVO) und riskant bei Google Play. Alternativen: Dichte-Heatmap pro
  Locator-Feld oder Karte nur mit Klubstationen.
- **OpenStreetMap als Repeater-Quelle**: Overpass-Abfrage für ganz DE (09/2026) liefert nur 4
  Repeater-Objekte, keines mit Frequenz → unbrauchbar.
- **RepeaterBook Export-API (HTTP)**: Genehmigung nötig; Bedingungen verbieten Caching,
  Spiegelung und Weiterverteilung, erlauben nur private Ansicht → passt nicht zu unserem
  Server-Import/Proxy.
- Australien: seit 2024 Klassenlizenz → einzelne Halter nicht mehr im Register; nur Repeater/Baken
  und ~260 zugeteilte Calls. Nicht als offizielle Einzelabfrage-Quelle geeignet.
- Neuseeland, Dänemark, Kroatien, Slowenien, Irland, Belgien, Estland, Lettland: keine
  skriptbare Massenquelle (nur Einzelsuche oder aus Datenschutzgründen keine Halterdaten).
- Globaler Community-Layer (HamQTH/QRZ): pausiert – benötigt ein kostenloses HamQTH-Konto,
  das ein eigenes Rufzeichen/Lizenz voraussetzt.
