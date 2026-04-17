/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.diegotorres.system;
import org.diegotorres.model.Perro;
/**
 *
 * @author informatica
 */
public class Principal {
    //main
    public static void main(String[] args) {
        //sout
        System.out.println("Hola mundo estoy en kinal");
        Perro perro1 = new Perro();
        perro1.setNombre("chuleta");
        System.out.println("Elv nombrec del perro es:"+ perro1.getNombre);
    }
}

