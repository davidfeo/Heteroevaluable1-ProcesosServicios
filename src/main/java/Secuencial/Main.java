/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Secuencial;

public class Main {

    public static void main(String[] args) {

        Matriz a = new Matriz();
        Matriz b = new Matriz();

        a.imprimir();
        b.imprimir();

        int total = a.sumarTodo() + b.sumarTodo();

        System.out.println("Total: " + total);
    }
}
