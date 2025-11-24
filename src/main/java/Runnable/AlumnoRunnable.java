/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Runnable;

public class AlumnoRunnable implements Runnable {

    private final int[] fila;
    private int parcial;

    public AlumnoRunnable(int[] fila) {
        this.fila = fila;
    }

    @Override
    public void run() {
        int s = 0;
        for (int n : fila) {
            s += n;
        }
        parcial = s;
    }

    public int getParcial() {
        return parcial;
    }
}
