package edu.nachhilfe;

public class Bankueberweisung implements Zahlungsart {

    @Override
    public double berechneGesamtbetrag(double betrag) {
        return betrag;
    }

    @Override
    public void bezahlen(double betrag) {
        double gesamtbetrag = berechneGesamtbetrag(betrag);

        System.out.printf(
                "Banküberweisung: %.2f €%n",
                gesamtbetrag
        );
    }
}