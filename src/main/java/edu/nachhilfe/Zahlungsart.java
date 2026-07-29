package edu.nachhilfe;

public interface Zahlungsart {
    //Methoden in einem Interface sind automatisch public abstract wird bei Interfaces normalerweise weggelassen.
    double berechneGesamtbetrag(double betrag);

    void bezahlen(double betrag);
}