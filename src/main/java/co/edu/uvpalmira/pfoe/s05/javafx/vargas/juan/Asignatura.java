/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.pfoe.s05.javafx.vargas.juan;

/**
 *
 * @author Juan Vargas
 */
public class Asignatura {

    private String codigo;
    private String nombre;
    private short creditos;
    private short intensidad; // HORARIA

    public Asignatura(String codigo, String nombre, short creditos, short intensidad) throws IllegalArgumentException {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Se debe especificar el codigo de la asignatura");
        }    
        if (codigo.length() != 7) {
            throw new IllegalArgumentException("El código debe ser de 7 digitos incluida la letra final");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Se debe especificar el nombre de la asignatura");
        }
        if (!(creditos > 0)) {
            throw new IllegalArgumentException("Se debe especificar los creditos de la asignatura");
        }
        if (!(intensidad > 0)) {
            throw new IllegalArgumentException("Se debe especificar la intesidad horaria de la asignatura y debe ser mayor a cero");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.intensidad = intensidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public short getCreditos() {
        return creditos;
    }

    public short getIntensidad() {
        return intensidad;
    }

}
