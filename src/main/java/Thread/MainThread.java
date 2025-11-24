/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Thread;

import Secuencial.Matriz;

public class MainThread {

    public static void main(String[] args) {
        Matriz a = new Matriz();
        Matriz b = new Matriz();

        AlumnoThread[] h1 = new AlumnoThread[Matriz.Filas];
        AlumnoThread[] h2 = new AlumnoThread[Matriz.Filas];

        for (int i = 0; i < Matriz.Filas; i++) {
            h1[i] = new AlumnoThread(a.getFila(i));
            h2[i] = new AlumnoThread(b.getFila(i));
            h1[i].start();
            h2[i].start();
        }

        int total = 0;

        try {
            for (int i = 0; i < Matriz.Filas; i++) {
                h1[i].join();
                h2[i].join();
                total += h1[i].getParcial();
                total += h2[i].getParcial();
            }
        } catch (InterruptedException e) {
        }

        System.out.println("Total: " + total);
        System.out.println("Comprobación: " + (a.sumarTodo() + b.sumarTodo()));
    }
}
