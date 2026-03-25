/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.pfoe.s05.javafx.vargas.juan;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

/**
 *
 * @author Juan Vargas
 */
public class ControladorAsignatura {

    private Logica logica = new Logica();
    @FXML
    private TextField txfCodigo;
    @FXML
    private TextField txfNombre;
    @FXML
    private TextField txfCreditos;
    @FXML
    private TextField txfIntensidad;

    @FXML
    public void guardar() {
        Asignatura asignatura = new Asignatura(
                txfCodigo.getText(),
                txfNombre.getText(),
                Byte.parseByte(txfCreditos.getText()),
                Byte.parseByte(txfIntensidad.getText())
        );
        this.logica.agregar(asignatura);

        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Gestionar Asignaturas");
        alert.setHeaderText("Asignatura guardada");
        alert.showAndWait();

    }

    @FXML
    public void cancelar() {
        txfCodigo.clear();
        txfNombre.clear();
        txfCreditos.clear();
        txfIntensidad.clear();
    }

    @FXML
    public void buscar() {
        String codigo = txfCodigo.getText();

        Asignatura a = logica.buscar(codigo);

        if (a != null) {
            txfNombre.setText(a.getNombre());
            txfCreditos.setText(String.valueOf(a.getCreditos()));
            txfIntensidad.setText(String.valueOf(a.getIntensidad()));
        } else {
            System.out.println("La asignatura no se encuentra");
        }
    }
}
