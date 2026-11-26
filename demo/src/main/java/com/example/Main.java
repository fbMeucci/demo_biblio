package com.example;

public class Main {
    public static void main(String[] args) {
        Biblio b = new Biblio();

        Libro l1 = new Libro("1000", "I promessi sposi", "Manzoni",410);
        Libro l2 = new Libro("2000", "Commissario Montalbano", "Camilleri",256);
        Libro l3 = new Libro("3000", "Il nome della rosa", "Eco", 320);
        b.add(l1);
        b.add(l2);
        b.add(l3);
        b.add(new Libro("4000", "Sandokan", "Salgari", 290));

        b.stampa();
        b.remove("2000");
        b.stampa();
        l1.setAutore("Manzoni Alessandro");
        b.update(l1);

        b.stampa();

        b.stampaOrdinataPerAutore();

        b.stampaOrdinataPerNumPagine();

    }
}