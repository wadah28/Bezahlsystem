# Aufgabe: Hochschulverwaltungssystem

Eine Hochschule möchte ein Java-Programm entwickeln, mit dem Fakultäten, Studiengänge, Lehrveranstaltungen, Professoren, Studierende und Prüfungen verwaltet werden können.

Erstellen Sie zuerst aus der folgenden Beschreibung ein UML-Klassendiagramm. Implementieren Sie danach das Klassensystem in Java.

## Fachliche Beschreibung

Die Hochschule besitzt einen Namen und eine Adresse.

Eine Hochschule besteht aus mindestens einer Fakultät. Eine Fakultät kann nicht unabhängig von ihrer Hochschule existieren. Wird die Hochschule gelöscht, sollen auch ihre Fakultäten gelöscht werden.

Jede Fakultät besitzt einen Namen und eine eindeutige Fakultätsnummer. Eine Fakultät bietet mindestens einen Studiengang an. Jeder Studiengang gehört genau zu einer Fakultät.

Ein Studiengang besitzt einen Namen, eine Studiengangsnummer und eine Regelstudienzeit.

An der Hochschule gibt es verschiedene Personen. Jede Person besitzt eine Personalnummer beziehungsweise Matrikelnummer, einen Namen und eine E-Mail-Adresse.

Da eine allgemeine Person nicht direkt erzeugt werden soll, muss `Person` eine abstrakte Klasse sein.

Von `Person` erben die Klassen:

```text
Student
Professor
```

Ein Student besitzt zusätzlich eine Matrikelnummer und ein Fachsemester.

Jeder Student ist genau einem Studiengang zugeordnet. Ein Studiengang kann noch keine oder beliebig viele Studierende besitzen.

Ein Professor besitzt zusätzlich ein Fachgebiet und ein monatliches Gehalt.

Jeder Professor arbeitet genau an einer Fakultät. Eine Fakultät kann keinen, einen oder mehrere Professoren beschäftigen.

Zu jedem Professor gehört genau eine Personalakte. Eine Personalakte gehört immer genau zu einem Professor und darf nicht unabhängig vom Professor existieren.

Die Personalakte besitzt:

```text
aktenNummer
einstellungsDatum
notizen
```

Ein Professor kann keine oder mehrere Lehrveranstaltungen unterrichten. Jede Lehrveranstaltung wird genau von einem Professor unterrichtet.

Eine Lehrveranstaltung besitzt:

```text
veranstaltungsNummer
titel
semester
maximaleTeilnehmerzahl
```

Studierende können an beliebig vielen Lehrveranstaltungen teilnehmen. An einer Lehrveranstaltung können ebenfalls beliebig viele Studierende teilnehmen.

Es ist erlaubt, dass ein Student noch keine Lehrveranstaltung belegt. Eine neue Lehrveranstaltung kann ebenfalls noch keine Teilnehmer besitzen.

Jede Lehrveranstaltung besitzt mindestens eine Prüfung. Eine Prüfung kann nicht ohne die zugehörige Lehrveranstaltung existieren.

Eine Prüfung besitzt:

```text
pruefungsNummer
datum
maximalePunktzahl
```

Ein Student kann an mehreren Prüfungen teilnehmen. An einer Prüfung können mehrere Studierende teilnehmen.

Für jede Teilnahme an einer Prüfung wird ein eigenes Prüfungsergebnis gespeichert.

Das Prüfungsergebnis enthält:

```text
erreichtePunkte
note
bestanden
```

Jedes Prüfungsergebnis gehört genau zu einem Studenten und genau zu einer Prüfung.

Ein Student kann für eine bestimmte Prüfung höchstens ein Prüfungsergebnis besitzen.

Ein Student kann optional ein Semesterticket besitzen. Ein Semesterticket gehört immer genau zu einem Studenten und kann nicht zwischen Studierenden übertragen werden.

Das Semesterticket besitzt:

```text
ticketNummer
gueltigVon
gueltigBis
```

Studierende und Professoren sollen Nachrichten empfangen können. Dafür soll das Interface `Benachrichtigbar` verwendet werden.

Das Interface verlangt die Methode:

```java
void empfangeNachricht(String nachricht);
```

Die Klassen `Student` und `Professor` implementieren dieses Interface jeweils unterschiedlich.

## Teil 1: UML-Klassendiagramm

Erstellen Sie ein vollständiges UML-Klassendiagramm.

Das Diagramm soll mindestens folgende Klassen und Interfaces enthalten:

```text
Hochschule
Fakultaet
Studiengang
Person
Student
Professor
Personalakte
Lehrveranstaltung
Pruefung
Pruefungsergebnis
Semesterticket
Benachrichtigbar
Hochschulverwaltung
```

Tragen Sie ein:

* Attribute mit Datentypen
* Konstruktoren
* wichtige Methoden
* Sichtbarkeiten
* abstrakte Klassen
* abstrakte Methoden
* Interfaces
* Vererbungsbeziehungen
* Interface-Implementierungen
* Assoziationen
* Aggregationen
* Kompositionen
* Rollennamen
* Multiplizitäten

Im Diagramm sollen unter anderem folgende Multiplizitäten vorkommen:

```text
1
0..1
0..*
1..*
```

Leiten Sie selbst aus der Beschreibung ab, an welcher Beziehung welche Multiplizität verwendet werden muss.


Testen Sie folgende Funktionen:

1. Fakultäten zur Hochschule hinzufügen.
2. Studiengänge einer Fakultät zuordnen.
3. Studenten einem Studiengang zuordnen.
4. Professoren einer Fakultät zuordnen.
5. Lehrveranstaltungen einem Professor zuordnen.
6. Studierende für Lehrveranstaltungen anmelden.
7. Prüfungen zu Lehrveranstaltungen hinzufügen.
8. Prüfungsergebnisse erstellen.
9. Alle Personen polymorph ausgeben.
10. Nachrichten über das Interface versenden.

## Zu verwendende UML-Beziehungen

Das fertige Modell soll diese Beziehungskonzepte enthalten:

```text
Vererbung
Interface-Realisierung
einfache Assoziation
unidirektionale Assoziation
bidirektionale Assoziation
Aggregation
Komposition
Eins-zu-eins-Beziehung
optionale Eins-zu-eins-Beziehung
Eins-zu-viele-Beziehung
Viele-zu-viele-Beziehung
Beziehungsklasse
```

## Verständnisfragen

1. Warum ist `Person` abstrakt?
2. Warum wird zwischen `Student` und `Lehrveranstaltung` eine Viele-zu-viele-Beziehung benötigt?
3. Warum ist `Pruefungsergebnis` eine eigene Klasse?
4. Was ist der Unterschied zwischen Aggregation und Komposition?
5. Warum wird eine `Personalakte` beim Löschen eines Professors ebenfalls gelöscht?
6. Warum kann eine Fakultät mehrere Professoren besitzen, ein Professor aber nur einer Fakultät zugeordnet sein?
7. Warum ist das Semesterticket eine optionale Eins-zu-eins-Beziehung?
8. Welche Vorteile bietet das Interface `Benachrichtigbar`?
9. Wie wird eine bidirektionale Beziehung in Java konsistent gehalten?
10. Welche Methoden werden bei der Polymorphie zur Laufzeit ausgeführt?
