package structures;

import model.Nodo;

public class Lista {
    private Nodo inicio;
    private Nodo fin;
    private int tamano;

    public Lista() {
        this.inicio = null;
        this.fin = null;
        this.tamano = 0;
    }

    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            fin.setSiguiente(nuevo);
        }
        fin = nuevo;
        tamano++;
    }

    public void agregarAlInicio(Object dato) {
        Nodo nuevo = new Nodo(dato, inicio);
        inicio = nuevo;
        if (fin == null) {
            fin = nuevo; // Si estaba vacía, el nuevo también es el fin
        }
        tamano++;
    }

    public void agregarEnPosicion(int indice, Object dato) {
        if (indice < 0 || indice > tamano) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }
        if (indice == 0) {
            agregarAlInicio(dato);
        } else if (indice == tamano) {
            agregar(dato);
        } else {
            Nodo actual = inicio;
            for (int i = 0; i < indice - 1; i++) {
                actual = actual.getSiguiente();
            }
            Nodo nuevo = new Nodo(dato, actual.getSiguiente());
            actual.setSiguiente(nuevo);
            tamano++;
        }
    }

    public void eliminarPrimero() {
        if (inicio != null) {
            inicio = inicio.getSiguiente();
            if (inicio == null) {
                fin = null; // Si quedó vacía
            }
            tamano--;
        }
    }

    public void eliminarUltimo() {
        if (inicio == null) return;

        if (inicio == fin) {
            inicio = null;
            fin = null;
        } else {
            Nodo actual = inicio;
            while (actual.getSiguiente() != fin) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(null);
            fin = actual;
        }
        tamano--;
    }

    public void eliminarEnPosicion(int indice) {
        if (indice < 0 || indice >= tamano) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }
        if (indice == 0) {
            eliminarPrimero();
        } else if (indice == tamano - 1) {
            eliminarUltimo();
        } else {
            Nodo actual = inicio;
            for (int i = 0; i < indice - 1; i++) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
            tamano--;
        }
    }

    public Object buscarDato(int indice) {
        if (indice < 0 || indice >= tamano) {
            return null;
        }
        Nodo actual = inicio;
        for (int i = 0; i < indice; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getDato();
    }

    public Object buscarDato(Object dato) {
        Nodo actual = inicio;
        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return actual.getDato();
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    public boolean contains(Object dato) {
        return buscarDato(dato) != null;
    }

    public boolean contiene(Object dato) {
        return buscarDato(dato) != null;
    }

    public int cuentaElementos() {
        return tamano;
    }

    public void limpiar() {
        inicio = null;
        fin = null;
        tamano = 0;
    }

    public void mostrarAdelante() {
        if (inicio == null) {
            System.out.println("La lista está vacía.");
            return;
        }
        Nodo actual = inicio;
        while (actual != null) {
            System.out.println(actual.getDato());
            actual = actual.getSiguiente();
        }
    }

    public void mostrarAtras() {
        if (inicio == null) {
            System.out.println("La lista está vacía.");
            return;
        }
        mostrarAtrasRecursivo(inicio);
    }

    private void mostrarAtrasRecursivo(Nodo actual) {
        if (actual == null) return;
        mostrarAtrasRecursivo(actual.getSiguiente());
        System.out.println(actual.getDato());
    }
}