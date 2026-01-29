# Java Beginner Challenge -- Policy Analyzer (Console App)

Dieses Projekt ist eine einfache Java-Console-Anwendung, die
strukturierte Vertragsdaten aus einer Textdatei einliest und
grundlegende Auswertungen berechnet.

Es richtet sich an Einsteiger mit grundlegenden Java-Kenntnissen und
soll als Lern- und Übungsprojekt dienen.

------------------------------------------------------------------------

## Überblick

Die Anwendung:

-   liest Vertragsdaten aus einer Datei (`policies.txt`)
-   zählt Verträge
-   berechnet Summen und Durchschnittswerte
-   ermittelt die Top‑Kunden nach Prämie
-   gibt Warnungen bei auffälligen Datensätzen aus

------------------------------------------------------------------------

## Technologie

-   Java (Standard Library)
-   Keine externen Abhängigkeiten
-   Ausführung in Docker / Docker Compose

------------------------------------------------------------------------

## Projekt starten

Voraussetzungen:

-   Docker
-   Docker Compose

Start:

``` bash
docker compose up --build
```

------------------------------------------------------------------------

## Datenformat

Die Datei `policies.txt` enthält zeilenweise Vertragsdaten im folgenden
Format:

    POLICY_ID|CUSTOMER_NAME|YEARLY_PREMIUM|START_DATE

Beispiel:

    P-1001|Max Mustermann|1200.50|2022-01-01
    P-1002|Erika Musterfrau|980.00|2023-03-15

------------------------------------------------------------------------

## Ausgabe

Beim Start gibt das Programm u.a. aus:

-   Anzahl der Verträge
-   Gesamtsumme der Prämien
-   Durchschnittsprämie
-   Top‑3 Kunden nach Prämie
-   Hinweise auf ungültige oder auffällige Datensätze

------------------------------------------------------------------------

## Hinweise

⚠️ Dieses Projekt ist bewusst einfach gehalten und **nicht**
produktionsreif.

Unter anderem sind:

-   Validierung nur rudimentär umgesetzt
-   Parsing‑Logik vereinfacht
-   Strukturierung der Klassen ausbaufähig
-   keine automatisierten Tests vorhanden

Das Projekt soll als Ausgangspunkt für Verbesserungen, Refactorings und
Lernzwecke dienen.

------------------------------------------------------------------------

## Zielsetzung

-   Einstieg in Java‑Programme
-   Umgang mit Dateien
-   Arbeiten mit einfachen Datenstrukturen
-   Verständnis für sauberen Code entwickeln
-   Vorbereitung auf weiterführende Backend‑Themen

------------------------------------------------------------------------

## Lizenz

Dieses Projekt steht unter der MIT‑Lizenz.
