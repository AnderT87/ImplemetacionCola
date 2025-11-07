/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.colaimplement;

/**
 *
 * @author SO_LAB1_PC06
 */
public class Cola {

    private Nodo frente;
    private int tamaño;
    private Nodo ultimo;

    public Cola() {
        this.tamaño = tamaño;
        this.frente = frente;
        this.ultimo = ultimo;
    }

    public boolean itsEmpty() {
        return frente == null;
    }

    public boolean enColar(int Dato) {
        Nodo nuevoNodo = new Nodo(Dato);
        boolean respuesta = false;
        if (itsEmpty()) {
            frente = nuevoNodo;
            ultimo = nuevoNodo;
            respuesta = true;
        } else {
            ultimo.siguiente = nuevoNodo;
            ultimo = nuevoNodo;
            respuesta = true;
        }
        return true;
    }

    public boolean desenColar() {
        if (itsEmpty()) {
            return false;
        } else {
            frente = frente.siguiente;
            return true;
        }
    }

    /*public int itsFull(){
        return 4;
    }*/
 /*public int colaLlena (){
        return 1;
    }*/
    public int peek() {
        return frente.getDatos();
    }

    public void Mostrar() {
        if (itsEmpty()) {
            System.out.println("La cola esta vacia");
        } else {
            Nodo actual = frente;
            System.out.println("Los datos de la cola:");
            while (actual != null) {
                System.out.println(actual.getDatos());
                actual = actual.siguiente;
            }
        }
    }
}
