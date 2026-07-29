package edu.nachhilfe;

import java.util.ArrayList;
import java.util.List;

public class Onlineshop {

    public static void main(String[] args) {

        List<Zahlungsart> zahlungsarten = new ArrayList<>();

        zahlungsarten.add(new Kreditkarte());
        zahlungsarten.add(new PayPal());
        zahlungsarten.add(new Bankueberweisung());

        double betrag = 100.0;

        for (Zahlungsart zahlungsart : zahlungsarten) {
            zahlungsart.bezahlen(betrag);
        }
    }
}