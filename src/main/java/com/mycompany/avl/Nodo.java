package com.mycompany.avl;

public class Nodo {

    int dato;
    int nivel;
    Nodo hijoIzq;
    Nodo hijoDer;

    public Nodo(int dato) {
        this.dato = dato;
        this.nivel = 1;
    }
}

