package org.eliaquinsystems.MENU2;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.layout.StackPane;

public class MenuController {

    @FXML
    private StackPane content;

    // BOTONES definidos en el FXML llaman a estos handlers:
    @FXML
    private void abrirProyecto1() {
        cargarVista("/org/eliaquinsystems/proyecto1/notacionp.fxml");
    }

    @FXML
    private void abrirProyecto2() {
        cargarVista("/org/eliaquinsystems/proyecto2/cuadruplos.fxml");
    }
    @FXML
    private void abrirProyecto3() {
        cargarVista("/org/eliaquinsystems/proyecto3/variables.fxml");
    }
    @FXML
    private void abrirProyecto4() {
        cargarVista("/org/eliaquinsystems/proyecto4/generador.fxml");
    }
    @FXML
    private void abrirProyecto5() {
        cargarVista("/org/eliaquinsystems/proyecto5/expresiones.fxml");
    }
    @FXML
    private void abrirProyecto6() {
        cargarVista("/org/eliaquinsystems/proyecto6/polaca.fxml");
    }
    @FXML
    private void abrirProyecto7() {
        cargarVista("/org/eliaquinsystems/proyecto7/convertidor.fxml");
    }
    @FXML
    private void abrirProyecto8() { cargarVista("/org/eliaquinsystems/proyecto8/Triplos.fxml");}
    @FXML
    private void abrirProyecto9() {
        cargarVista("/org/eliaquinsystems/proyecto9/simbolo.fxml");
    }
    @FXML
    private void abrirProyecto10() {
        cargarVista("/org/eliaquinsystems/proyecto10/secuencia.fxml");
    }
    // Si quieres una pantalla por defecto al iniciar,
    // descomenta esto y elige el proyecto inicial.
    // @FXML
    // private void initialize() {
    //     abrirProyecto1();
    // }

    private void cargarVista(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent view = loader.load();
            content.getChildren().setAll(view);
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("No se pudo cargar la vista");
            alert.setContentText("Revisa la ruta del FXML: " + fxmlPath);
            alert.showAndWait();
        }
    }
}
