/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.pfoe.s05.javafx.vargas.juan;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Juan Vargas
 */
public class Logica {

    private List<Asignatura> asignaturas = new ArrayList<>();

    public Logica() {
    }

    public void agregar(Asignatura asignatura) {
        this.asignaturas.add(asignatura);
        System.out.println("Asignatura agregada : " + this.asignaturas.size());
    }

    public Asignatura buscar(String codigo) {
        for (Asignatura a : asignaturas) {
            if (a.getCodigo().equals(codigo)) {
                return a;
            }
        }
        return null;
    }
}
