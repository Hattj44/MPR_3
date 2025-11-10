package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class ZarzadzaniePracownikami {
    private final List<Pracownik> listaPracownikow;

    public ZarzadzaniePracownikami() {
        listaPracownikow = new ArrayList<>();
    }
    //dodaje nowego pracownika
    public boolean addPracownik(Pracownik nowyPracownik) {
        //Walidacja unikalnosci emailu
        boolean emailIstnieje = listaPracownikow.stream()
                .anyMatch(p -> p.getAdresEmail().equals(nowyPracownik.getAdresEmail()));
        if (emailIstnieje) {
            System.out.println("Pracownik z adresem " + nowyPracownik.getAdresEmail() + " istnieje");
            return false;
        }
        listaPracownikow.add(nowyPracownik);
        return true;
    }

    //wyswietla liste wszystkich
    public List<Pracownik> wyswietlWszystkichPracownikow() {
        return Collections.unmodifiableList(listaPracownikow);
    }

    //wyszukanie pracownikow w konkretnej firmie
    public List<Pracownik> wyszukajPracownikowWgFirmy(String nazwaFirmy) {
        return listaPracownikow.stream()
                .filter(p -> p.getNazwaFirmy().equalsIgnoreCase(nazwaFirmy))
                .collect(Collectors.toList());
    }

    //grupowanie pracownikow w kolejnosci alfabetycznej wedlug nazwiska
    public List<Pracownik> posortujPracownikowWgNazwiska() {
        List<Pracownik> posortowanaLista = new ArrayList<>(listaPracownikow);
        //Comporator
        Comparator<Pracownik> comparatorWgNazwiska = (p1, p2) -> {
            String nazwisko1 = p1.getImieNazwisko().substring(p1.getImieNazwisko().lastIndexOf(' ') + 1);
            String nazwisko2 = p2.getImieNazwisko().substring(p2.getImieNazwisko().lastIndexOf(' ') + 1);
            return nazwisko1.compareToIgnoreCase(nazwisko2);
        };

        posortowanaLista.sort(comparatorWgNazwiska);
        return posortowanaLista;
    }

    //grupowanie pracownikow wedlug zajmowanego stanowiska
    public Map<Stanowisko, List<Pracownik>> grupujPracownikowWgStanowiska() {
        return listaPracownikow.stream()
                .collect(Collectors.groupingBy(Pracownik::getStowiskoSluzbowe));
    }

    //zliczanie liczby pracownikow na kazdym stanowisku
    public Map<Stanowisko, Long> zliczPracownikowNaStanowisku() {
        return listaPracownikow.stream()
                .collect(Collectors.groupingBy(Pracownik::getStowiskoSluzbowe, Collectors.counting()));
    }

    //obliczanie sredniego wynagrodzenia w calej organizacji
    public double obliczSrednieWynagrodzenie() {
        if (listaPracownikow.isEmpty()) {
            return 0.0;
        }

        double sumaWynagrodzen = listaPracownikow.stream()
                .mapToDouble(Pracownik::getWynagrodzenie)
                .sum();

        return sumaWynagrodzen / listaPracownikow.size();
    }

    //identyfikacja pracownika z najwyzszym wynagrodzeniem
    public Optional<Pracownik> znajdzPracownikaZNajwyzszymWynagrodzeniem() {
        return listaPracownikow.stream()
                .max(Comparator.comparingDouble(Pracownik::getWynagrodzenie));
    }


}
