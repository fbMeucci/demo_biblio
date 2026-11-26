package com.example;

public class Libro implements Comparable<Libro> {
    private String isbn; // CHIAVE DI RICERCA
    private String titolo;
    private String autore;
    private int nPag;

    public Libro(String isbn, String titolo, String autore, int nPag) {
        this.isbn = isbn;
        this.titolo = titolo;
        this.autore = autore;
        this.nPag = nPag;
    }

    public Libro(Libro l) {
        this.isbn = l.isbn;
        this.titolo = l.titolo;
        this.autore = l.autore;
        this.nPag = l.nPag;
    }

    public int getnPag() {
        return nPag;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getAutore() {
        return autore;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public void setnPag(int nPag) {
        this.nPag = nPag;
    }

    @Override
    public String toString() {
        return isbn + ", " + titolo + ", " + autore  + ", " + nPag;
    }

    @Override
    public boolean equals(Object obj) {
        Libro other = (Libro) obj;
        return other.toString().equals(this.toString());
    }

    @Override
    public int compareTo(Libro o) {
        return this.titolo.compareTo(o.titolo);
    }



}