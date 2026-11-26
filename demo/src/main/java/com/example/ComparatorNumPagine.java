package com.example;

import java.util.Comparator;

public class ComparatorNumPagine implements Comparator<Libro>{

    @Override
    public int compare(Libro o1, Libro o2) {
        return o1.getnPag() - o2.getnPag();
    }
        
        

}
