package org.example;

import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        ZarzadzaniePracownikami pracownik = new ZarzadzaniePracownikami();
        pracownik.addPracownik(new Pracownik("Roman Świtała", "roman@gmail.com", "TechCorp", Stanowisko.PROGRAMISTA, 9500.0));
        pracownik.addPracownik(new Pracownik("Zenon Kropidłowski", "zenon@gmail.com", "NanoCorp", Stanowisko.MANAGER, 15000.0));
        pracownik.addPracownik(new Pracownik("Wojsław Ciak", "wojslaw@gmail.com", "TechCorp", Stanowisko.PREZES, 30000.0));
        pracownik.addPracownik(new Pracownik("Oliwia Kiel", "oliwia@gmail.com", "TechCorp", Stanowisko.PROGRAMISTA, 8000.0));
        pracownik.addPracownik(new Pracownik("Bianka Jezierska", "bianka@gmail.com", "NanoCorp", Stanowisko.STAZYSTA, 3000.0));
        pracownik.addPracownik(new Pracownik("Alfons Gromek", "roman@gmail.com", "TechCorp", Stanowisko.PROGRAMISTA, 9000.0));


        System.out.println("Lista pracownikow");
        pracownik.wyswietlWszystkichPracownikow().forEach(System.out::println);

        System.out.println("Wyszukiwanie pracownikow");
        pracownik.wyszukajPracownikowWgFirmy("TechCorp").forEach(System.out::println);

        System.out.println("Prezentacja pracowników w kolejności alfabetycznej według nazwiska");
        pracownik.posortujPracownikowWgNazwiska().forEach(System.out::println);

        System.out.println("Grupowanie pracowników według zajmowanego stanowiska");
        pracownik.grupujPracownikowWgStanowiska().forEach((stanowisko, lista) ->
                System.out.println(stanowisko + ": " + lista.stream().map(Pracownik::getImieNazwisko).collect(Collectors.joining(", ")))
        );

        System.out.println("Zliczanie liczby pracowników na każdym stanowisku");
        pracownik.zliczPracownikowNaStanowisku().forEach((stanowisko, liczba) ->
                System.out.println(stanowisko + ": " + liczba)
        );


        System.out.printf("Średnie Wynagrodzenie w organizacji: %.2f\n", pracownik.obliczSrednieWynagrodzenie());

        pracownik.znajdzPracownikaZNajwyzszymWynagrodzeniem()
                .ifPresent(p -> System.out.println("Pracownik z Najwyższym Wynagrodzeniem: " + p.getImieNazwisko() + " (" + p.getWynagrodzenie() + ")"));



    }
}