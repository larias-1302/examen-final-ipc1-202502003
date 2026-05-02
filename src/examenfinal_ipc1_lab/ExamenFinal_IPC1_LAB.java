package examenfinal_ipc1_lab;

import java.util.Scanner;

public class ExamenFinal_IPC1_LAB {
    abstract static class ElementoAudio {
        protected String nombre;
        protected int tiempo;

        public ElementoAudio(String nombre, int tiempo) {
            this.nombre = nombre;
            this.tiempo = tiempo;
        }
        public abstract void ejecutar();
    }
    
    static class Pista extends ElementoAudio {
        private String interprete;

        public Pista(String nombre, int tiempo, String interprete) {
            this.interprete = interprete;
            super(nombre, tiempo);
        }

        @Override
        public void ejecutar() {
            System.out.println("Sonando: " + nombre + " - " + interprete + " (" + tiempo + " Min)");
        }
    }
    
    static class Celda {
        Pista contenido;
        Celda anterior;
        Celda siguiente;

        public Celda(Pista contenido) {
            this.contenido = contenido;
        }
    }
    
    static class ListaReproduccion {
    private Celda inicio;
    private Celda fin;
    private Celda cursor;

    public void insertar(Pista nueva) {
        Celda nuevoNodo = new Celda(nueva);

        if (inicio == null) {
            inicio = fin = cursor = nuevoNodo;
        } else {
            fin.siguiente = nuevoNodo;
            nuevoNodo.anterior = fin;
            fin = nuevoNodo;
        }
    }

    public void reproducirActual() {
        if (cursor != null) {
            cursor.contenido.ejecutar();
        } else {
            System.out.println("No hay canciones disponibles.");
        }
    }

    public void avanzar() {
        if (cursor != null && cursor.siguiente != null) {
            cursor = cursor.siguiente;
            reproducirActual();
        } else {
            System.out.println("Ya estas en la ultima pista.");
        }
    }

    public void retroceder() {
        if (cursor != null && cursor.anterior != null) {
            cursor = cursor.anterior;
            reproducirActual();
        } else {
            System.out.println("Ya estas en la primera pista.");
        }
    }

    public void borrarActual() {
        if (cursor == null) return;

        if (inicio == fin) {
            inicio = fin = cursor = null;
            return;
        }

        if (cursor == inicio) {
            inicio = inicio.siguiente;
            inicio.anterior = null;
            cursor = inicio;
        } else if (cursor == fin) {
            fin = fin.anterior;
            fin.siguiente = null;
            cursor = fin;
        } else {
            cursor.anterior.siguiente = cursor.siguiente;
            cursor.siguiente.anterior = cursor.anterior;
            cursor = cursor.siguiente;
        }
    }

        public void mostrarLista() {
            Celda temp = inicio;
            System.out.println("\n--- LISTA ---");
            while (temp != null) {
                System.out.println(temp.contenido.nombre);
                temp = temp.siguiente;
            }
        }
    }
    
    public static void main(String[] args) {
        // Crear canciones
        Pista uno = new Pista("You Only Live Once", 3, "The Strokes");
        Pista dos = new Pista("Creep", 2, "Radiohead");
        Pista tres = new Pista("Selfless", 4, "The Strokes");

        // Crear lista
        ListaReproduccion sistema = new ListaReproduccion();

        // Agregar canciones
        sistema.insertar(uno);
        sistema.insertar(dos);
        sistema.insertar(tres);

        // Mostrar lista
        sistema.mostrarLista();

        // Navegacion
        sistema.avanzar();
        sistema.avanzar();
        sistema.retroceder();

        // Eliminar actual
        sistema.borrarActual();

        // Mostrar final
        sistema.mostrarLista();
    }
}