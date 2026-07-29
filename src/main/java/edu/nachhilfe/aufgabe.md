## Aufgabe: Bezahlsystem mit einem Interface

Ein Onlineshop unterstützt verschiedene Zahlungsarten.
Kundinnen und Kunden können mit Kreditkarte, PayPal oder per Banküberweisung bezahlen.

Alle Zahlungsarten müssen einen Betrag bezahlen können.
Die konkrete Verarbeitung und die zusätzlichen Gebühren unterscheiden sich jedoch.

Dafür soll das Interface `Zahlungsart` verwendet werden.

Das Interface verlangt folgende Methoden:

```java
double berechneGesamtbetrag(double betrag);
void bezahlen(double betrag);
```

Es gibt folgende Zahlungsarten:

### Kreditkarte

Bei einer Kreditkartenzahlung werden `2 %` Gebühren auf den ursprünglichen Betrag aufgeschlagen.

### PayPal

Bei einer PayPal-Zahlung werden `1,5 %` Gebühren und zusätzlich `0,35 €` berechnet.

### Banküberweisung
Bei einer Banküberweisung entstehen keine zusätzlichen Gebühren.

### Aufgaben
1. Erstellen Sie das Interface `Zahlungsart`.
2. Erstellen Sie die Klassen `Kreditkarte`, `PayPal` und `Bankueberweisung`.
3. Alle drei Klassen sollen das Interface implementieren.
4. Implementieren Sie in jeder Klasse eine eigene Preisberechnung.
5. Speichern Sie verschiedene Zahlungsarten in einer `List<Zahlungsart>`.
6. Rufen Sie die Methode `bezahlen()` polymorph auf.
7. Verwenden Sie kein `instanceof`.
