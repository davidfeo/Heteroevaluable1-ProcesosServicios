/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Runnable;
import Secuencial.Matriz;
public class MainRunnable {

    public static void main(String[] args) {
        Matriz a = new Matriz();
        Matriz b = new Matriz();

        AlumnoRunnable[] tasks1 = new AlumnoRunnable[Matriz.Filas];
        AlumnoRunnable[] tasks2 = new AlumnoRunnable[Matriz.Filas];
        Thread[] h1 = new Thread[Matriz.Filas];
        Thread[] h2 = new Thread[Matriz.Filas];

        for (int i = 0; i < Matriz.Filas; i++) {
            tasks1[i] = new AlumnoRunnable(a.getFila(i));
            tasks2[i] = new AlumnoRunnable(b.getFila(i));
            h1[i] = new Thread(tasks1[i]);
            h2[i] = new Thread(tasks2[i]);
            h1[i].start();
            h2[i].start();
        }

        int total = 0;

        try {
            for (int i = 0; i < Matriz.Filas; i++) {
                h1[i].join();
                h2[i].join();
                total += tasks1[i].getParcial();
                total += tasks2[i].getParcial();
            }
        } catch (InterruptedException e) {}

        System.out.println("Total: " + total);
        System.out.println("Comprobación: " + (a.sumarTodo() + b.sumarTodo()));
    }
}
