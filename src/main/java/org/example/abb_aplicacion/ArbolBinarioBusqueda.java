package org.example.abb_aplicacion;

import java.util.LinkedList;
import java.util.Queue;

public class ArbolBinarioBusqueda<T extends Comparable<T>> {

    private Nodo<T> raiz;

    public boolean estaVacio() {
        return raiz == null;
    }

    public Nodo<T> getRaiz() {
        return raiz;
    }


    public void agregar(T dato) {
        raiz = agregarRec(raiz, dato);
    }

    private Nodo<T> agregarRec(Nodo<T> actual, T dato) {
        if (actual == null)
            return new Nodo<>(dato);

        if (dato.compareTo(actual.getValor()) < 0)
            actual.setIzquierda(agregarRec(actual.getIzquierda(), dato));
        else if (dato.compareTo(actual.getValor()) > 0)
            actual.setDerecha(agregarRec(actual.getDerecha(), dato));

        return actual;
    }


    public boolean existe(T dato) {
        return buscarRec(raiz, dato);
    }

    private boolean buscarRec(Nodo<T> actual, T dato) {
        if (actual == null)
            return false;

        int comparacion = dato.compareTo(actual.getValor());

        if (comparacion == 0)
            return true;
        else if (comparacion < 0)
            return buscarRec(actual.getIzquierda(), dato);
        else
            return buscarRec(actual.getDerecha(), dato);
    }


    public void eliminar(T dato) {
        raiz = eliminarRec(raiz, dato);
    }

    private Nodo<T> eliminarRec(Nodo<T> actual, T dato) {
        if (actual == null) return null;

        if (dato.compareTo(actual.getValor()) < 0)
            actual.setIzquierda(eliminarRec(actual.getIzquierda(), dato));
        else if (dato.compareTo(actual.getValor()) > 0)
            actual.setDerecha(eliminarRec(actual.getDerecha(), dato));
        else {
            if (actual.getIzquierda() == null && actual.getDerecha() == null)
                return null;
            else if (actual.getIzquierda() == null)
                return actual.getDerecha();
            else if (actual.getDerecha() == null)
                return actual.getIzquierda();
            else {
                Nodo<T> menor = obtenerMenorRec(actual.getDerecha());
                actual.setValor(menor.getValor());
                actual.setDerecha(eliminarRec(actual.getDerecha(), menor.getValor()));
            }
        }
        return actual;
    }


    public void borrarArbol() {
        raiz = null;
    }

    public T obtenerMenor() {
        if (raiz == null) return null;
        return obtenerMenorRec(raiz).getValor();
    }

    private Nodo<T> obtenerMenorRec(Nodo<T> actual) {
        return (actual.getIzquierda() == null) ? actual : obtenerMenorRec(actual.getIzquierda());
    }

    public T obtenerMayor() {
        if (raiz == null) return null;
        return obtenerMayorRec(raiz).getValor();
    }

    private Nodo<T> obtenerMayorRec(Nodo<T> actual) {
        if (actual.getDerecha() == null) {
            return actual;
        } else {
            return obtenerMayorRec(actual.getDerecha());
        }
    }

    public int contarHojas() {
        return contarHojasRec(raiz);
    }

    private int contarHojasRec(Nodo<T> actual) {
        if (actual == null)
            return 0;
        if (actual.getIzquierda() == null && actual.getDerecha() == null)
            return 1;
        return contarHojasRec(actual.getIzquierda()) + contarHojasRec(actual.getDerecha());
    }

    public int obtenerPeso() {
        return contarNodos(raiz);
    }

    private int contarNodos(Nodo<T> actual) {
        if (actual == null) return 0;
        return 1 + contarNodos(actual.getIzquierda()) + contarNodos(actual.getDerecha());
    }

    public int obtenerAltura() {
        return obtenerAlturaRec(raiz);
    }

    private int obtenerAlturaRec(Nodo<T> actual) {
        if (actual == null) return 0;
        return 1 + Math.max(obtenerAlturaRec(actual.getIzquierda()), obtenerAlturaRec(actual.getDerecha()));
    }


    public int obtenerNivel(T dato) {
        return obtenerNivelRec(raiz, dato, 1);
    }

    private int obtenerNivelRec(Nodo<T> actual, T dato, int nivel) {
        if (actual == null) return -1;
        if (actual.getValor().compareTo(dato) == 0) return nivel;
        if (dato.compareTo(actual.getValor()) < 0)
            return obtenerNivelRec(actual.getIzquierda(), dato, nivel + 1);
        else
            return obtenerNivelRec(actual.getDerecha(), dato, nivel + 1);
    }


    public String obtenerRecorrido(String tipo) {
        StringBuilder sb = new StringBuilder();

        switch (tipo.toLowerCase()) {
            case "inorden":
                obtenerInOrden(raiz, sb);
                break;
            case "preorden":
                obtenerPreOrden(raiz, sb);
                break;
            case "postorden":
                obtenerPostOrden(raiz, sb);
                break;
            case "amplitud":
                obtenerAmplitud(sb);
                break;
            default:
                return "Tipo no válido";
        }
        return sb.toString().trim();
    }

    private void obtenerInOrden(Nodo<T> actual, StringBuilder sb) {
        if (actual != null) {
            obtenerInOrden(actual.getIzquierda(), sb);
            sb.append(actual.getValor()).append(" ");
            obtenerInOrden(actual.getDerecha(), sb);
        }
    }

    private void obtenerPreOrden(Nodo<T> actual, StringBuilder sb) {
        if (actual != null) {
            sb.append(actual.getValor()).append(" ");
            obtenerPreOrden(actual.getIzquierda(), sb);
            obtenerPreOrden(actual.getDerecha(), sb);
        }
    }

    private void obtenerPostOrden(Nodo<T> actual, StringBuilder sb) {
        if (actual != null) {
            obtenerPostOrden(actual.getIzquierda(), sb);
            obtenerPostOrden(actual.getDerecha(), sb);
            sb.append(actual.getValor()).append(" ");
        }
    }

    private void obtenerAmplitud(StringBuilder sb) {
        if (raiz == null) return;
        Queue<Nodo<T>> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            Nodo<T> actual = cola.poll();
            sb.append(actual.getValor()).append(" ");
            if (actual.getIzquierda() != null) cola.add(actual.getIzquierda());
            if (actual.getDerecha() != null) cola.add(actual.getDerecha());
        }
    }
}


