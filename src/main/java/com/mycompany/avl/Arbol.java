package com.mycompany.avl;

public class Arbol {

    Nodo raiz;
    String mensajeEstado = "";

    private int altura(Nodo n) {
        return (n == null) ? 0 : n.nivel;
    }

    private int balance(Nodo n) {
        return (n == null) ? 0 : altura(n.hijoIzq) - altura(n.hijoDer);
    }

    private void actualizarNivel(Nodo n) {
        n.nivel = 1 + Math.max(altura(n.hijoIzq), altura(n.hijoDer));
    }

    private Nodo girarDerecha(Nodo nodo) {
        Nodo pivote = nodo.hijoIzq;
        nodo.hijoIzq = pivote.hijoDer;
        pivote.hijoDer = nodo;
        actualizarNivel(nodo);
        actualizarNivel(pivote);
        return pivote;
    }

    private Nodo girarIzquierda(Nodo nodo) {
        Nodo pivote = nodo.hijoDer;
        nodo.hijoDer = pivote.hijoIzq;
        pivote.hijoIzq = nodo;
        actualizarNivel(nodo);
        actualizarNivel(pivote);
        return pivote;
    }

    private Nodo balancear(Nodo nodo, int valor) {
        int b = balance(nodo);

        if (b > 1 && valor < nodo.hijoIzq.dato)
            return girarDerecha(nodo);

        if (b < -1 && valor > nodo.hijoDer.dato)
            return girarIzquierda(nodo);

        if (b > 1 && valor > nodo.hijoIzq.dato) {
            nodo.hijoIzq = girarIzquierda(nodo.hijoIzq);
            return girarDerecha(nodo);
        }

        if (b < -1 && valor < nodo.hijoDer.dato) {
            nodo.hijoDer = girarDerecha(nodo.hijoDer);
            return girarIzquierda(nodo);
        }

        return nodo;
    }

    private Nodo insertar(Nodo nodo, int valor) {
        if (nodo == null) {
            this.mensajeEstado = "Elemento agregado: " + valor;
            return new Nodo(valor);
        }

        if (valor < nodo.dato) {
            nodo.hijoIzq = insertar(nodo.hijoIzq, valor);
        } else if (valor > nodo.dato) {
            nodo.hijoDer = insertar(nodo.hijoDer, valor);
        } else {
            this.mensajeEstado = "El valor ya existe en el árbol.";
            return nodo;
        }

        actualizarNivel(nodo);
        return balancear(nodo, valor);
    }

    public void insertar(int valor) {
        this.raiz = insertar(this.raiz, valor);
    }

    public boolean buscar(int valor) {
        Nodo actual = this.raiz;
        while (actual != null) {
            if (valor == actual.dato) return true;
            actual = (valor < actual.dato) ? actual.hijoIzq : actual.hijoDer;
        }
        return false;
    }
}
