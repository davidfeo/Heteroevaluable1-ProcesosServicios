/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Secuencial;

import java.util.Random;

public class Matriz {

    public static final int Filas = 10;
    public static final int Columnas = 5;
    private final int[][] datos;
    private static final Random r = new Random();

    public Matriz() {
        datos = new int[Filas][Columnas];
        for (int i = 0; i < Filas; i++) {
            for (int j = 0; j < Columnas; j++) {
                datos[i][j] = r.nextInt(11);
            }
        }
    }

    public int[] getFila(int i) {
        return datos[i];
    }

    public int sumarTodo() {
        int s = 0;
        for (int i = 0; i < Filas; i++) {
            for (int j = 0; j < Columnas; j++) {
                s += datos[i][j];
            }
        }
        return s;
    }

    public void imprimir() {
        for (int i = 0; i < Filas; i++) {
            for (int j = 0; j < Columnas; j++) {
                System.out.print(datos[i][j] + " ");
            }
            System.out.println();
        }
    }
}
