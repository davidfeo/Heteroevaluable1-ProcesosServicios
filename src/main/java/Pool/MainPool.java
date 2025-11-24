/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import Runnable.AlumnoRunnable;
import Secuencial.Matriz;

public class MainPool {

    public static void main(String[] args) {

        Matriz a = new Matriz();
        Matriz b = new Matriz();

        int filas = Matriz.Filas;
        AlumnoRunnable[] tareas = new AlumnoRunnable[filas * 2];

        ExecutorService pool = Executors.newFixedThreadPool(3);

        int index = 0;

        for (int i = 0; i < filas; i++) {
            tareas[index] = new AlumnoRunnable(a.getFila(i));
            pool.submit(tareas[index]);
            index++;
        }

        for (int i = 0; i < filas; i++) {
            tareas[index] = new AlumnoRunnable(b.getFila(i));
            pool.submit(tareas[index]);
            index++;
        }

        pool.shutdown();

        while (!pool.isTerminated()) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
            }
        }

        int total = 0;
        for (AlumnoRunnable t : tareas) {
            total += t.getParcial();
        }

        System.out.println("Total: " + total);
        System.out.println("Comprobación: " + (a.sumarTodo() + b.sumarTodo()));
    }
}
