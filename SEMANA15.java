/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana15;
import java.util.ArrayList;
/**
 *
 * @author z1994
 */
public class SEMANA15 {

    public static void main(String[] args) {
        ArrayList<String>estudiantes = new ArrayList<>();
        estudiantes.add("Juan");
        estudiantes.add("Maria");
        estudiantes.add("Pedro");

        System.out.println("Lista de estudiantes:");
        for (String e : estudiantes) {
            System.out.println(e);
        }

        estudiantes.remove("Pedro");

        System.out.println("\nLista actualizada:");
        for (String e : estudiantes) {
            System.out.println(e);
        }
    }       
}
