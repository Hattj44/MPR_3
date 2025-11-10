package org.example;

import java.util.Objects;

public class Pracownik {
    private String imieNazwisko;
    private String adresEmail;
    private String nazwaFirmy;
    private Stanowisko stanowiskoSluzbowe;
    private double wynagrodzenie;


    public Pracownik(String imieNazwisko, String adresEmail, String nazwaFirmy, Stanowisko stanowiskoSluzbowe, double wynagrodzenie) {
        this.imieNazwisko = imieNazwisko;
        this.adresEmail = adresEmail;
        this.nazwaFirmy = nazwaFirmy;
        this.stanowiskoSluzbowe = stanowiskoSluzbowe;
        this.wynagrodzenie = wynagrodzenie;
    }

    public String getImieNazwisko() {
        return imieNazwisko;
    }

    public String getAdresEmail() {
        return adresEmail;
    }

    public String getNazwaFirmy() {
        return nazwaFirmy;
    }

    public Stanowisko getStowiskoSluzbowe() {
        return stanowiskoSluzbowe;
    }

    public double getWynagrodzenie() {
        return wynagrodzenie;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pracownik pracownik = (Pracownik) o;
        return Objects.equals(adresEmail, pracownik.adresEmail);
    }

    @Override
    public int hashCode() {
        return Objects.hash(adresEmail);
    }

    @Override
    public String toString() {
        return "Pracownik{" +
                "imieNazwisko='" + imieNazwisko + '\'' +
                ", adresEmail='" + adresEmail + '\'' +
                ", nazwaFirmy='" + nazwaFirmy + '\'' +
                ", stanowiskoSluzbowe=" + stanowiskoSluzbowe +
                ", wysokoscWynagrodzenia=" + wynagrodzenie +
                '}';
    }

}
