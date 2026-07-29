package edu.nachhilfe;

public class PayPal implements Zahlungsart {

    private static final double PROZENTUALE_GEBUEHR = 0.015;
    private static final double FESTE_GEBUEHR = 0.35;

    @Override
    public double berechneGesamtbetrag(double betrag) {
        return betrag
                + betrag * PROZENTUALE_GEBUEHR
                + FESTE_GEBUEHR;
    }

    @Override
    public void bezahlen(double betrag) {
        double gesamtbetrag = berechneGesamtbetrag(betrag);

        System.out.printf(
                "PayPal-Zahlung: %.2f €%n",
                gesamtbetrag
        );
    }
}