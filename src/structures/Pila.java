package structures;

import model.Nodo;

public class Pila {
    private Nodo cima;
    private int tamano;

    public Pila() {
        this.cima = null;
        this.tamano = 0;
    }

    public void apilar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        tamano++;
    }

    public Object desapilar() {
        if (esVacia()) {
            return null;
        }
        Object dato = cima.getDato();
        cima = cima.getSiguiente();
        tamano--;
        return dato;
    }

    public Object peek() {
        if (esVacia()) {
            return null;
        }
        return cima.getDato();
    }

    public int tamanio() {
        return tamano;
    }

    public boolean esVacia() {
        return cima == null;
    }

    public boolean contiene(Object dato) {
        Nodo actual = cima;
        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public void limpiar() {
        cima = null;
        tamano = 0;
    }

    public void mostrar() {
        if (esVacia()) {
            System.out.println("El historial de la pila está vacío.");
            return;
        }
        Nodo actual = cima;
        while (actual != null) {
            System.out.println(actual.getDato());
            actual = actual.getSiguiente();
        }
    }

    public Object buscar(Object dato) {
        Nodo actual = cima;
        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return actual.getDato();
            }
            actual = actual.getSiguiente();
        }
        return null;
    }
}