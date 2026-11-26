package com.example;

import java.util.*;

public class Biblio {
    private ArrayList<Libro> elenco = new ArrayList<>();

    // TODO: IMPLEMENTA I SEGUENTI METODI
    public void add(Libro l) {
        if (l != null)
            elenco.add(l);
    }

    public Libro get(int index) {
        if (index >= 0 && index < elenco.size())
            return new Libro(elenco.get(index));
        return null; // se non presente
    }

    public Libro find(String isbn) {
        for (Libro l : elenco) {
            if (l.getIsbn().equalsIgnoreCase(isbn)) {
                return new Libro(l);
            }
        }
        return null; // se non presente
    }

    public Libro remove(int index) {
        if (index >= 0 && index < elenco.size())
            return elenco.remove(index);
        return null; // se non presente
    }

    public Libro remove(String isbn) {
        for (Libro l : elenco) {
            if (l.getIsbn().equalsIgnoreCase(isbn)) {
                int index = elenco.indexOf(l);
                return elenco.remove(index);
            }
        }
        return null; // se non presente
    }

    private void print() {
        System.out.println("Elenco Libri");
        for (Libro l : elenco) {
            System.out.println(l);
        }
    }

    public void stampa() {
        Collections.sort(elenco);
        print();
    }

    public void stampaOrdinataPerNumPagine() {
        Collections.sort(elenco, new ComparatorNumPagine());
        print();
    }

    public void stampaOrdinataPerAutore() {
        Collections.sort(elenco, new ComparatorAutore());
        print();
    }

    public boolean update(Libro l) {
        if (elenco.contains(l)) {
            int index = elenco.indexOf(l);
            elenco.set(index, l);
        }
        return false; // se non presente
    }

}
