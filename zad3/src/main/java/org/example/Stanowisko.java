package org.example;

public enum Stanowisko {
    PREZES(25000, 5),
    WICEPREZES(18000, 4),
    MANAGER(12000, 3),
    PROGRAMISTA(8000, 2),
    STAZYSTA(3000, 1);

    private final int bazowaPensja;
    private final int pozjomHierarchii;

    Stanowisko(int bazowaPensja, int pozjomHierarchii) {
        this.bazowaPensja = bazowaPensja;
        this.pozjomHierarchii = pozjomHierarchii;
    }

    public int getBazowaPensja() {
        return bazowaPensja;
    }

    public int getPozjomHierarchii() {
        return pozjomHierarchii;
    }
}