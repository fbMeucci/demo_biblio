package com.example;

import java.util.Comparator;

public class CompatorAutore implements Comparator<Libro>{

    @Override
    public int compare(Libro o1, Libro o2) {
        return o1.getAutore().compareTo(o2.getAutore());
    }


}
