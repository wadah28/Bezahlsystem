package edu.nachhilfe;

public class Kreditkarte implements Zahlungsart {

    private static final double GEBUEHR = 0.02;

    @Override
    public double berechneGesamtbetrag(double betrag) {
        return betrag + betrag * GEBUEHR;
    }

    @Override
    public void bezahlen(double betrag) {
        double gesamtbetrag = berechneGesamtbetrag(betrag);

        System.out.printf(
                "Kreditkartenzahlung: %.2f €%n",
                gesamtbetrag
        );
    }
}