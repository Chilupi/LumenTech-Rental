package com.lumtechrental.lumtechrental;

import com.lumtechrental.lumtechrental.modelo.ClienteDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import java.util.HashMap;

public class HelloController {
    @FXML
    private Label welcomeText;
    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TextField txtEmail;

    private static final int LIMITE_MAXIMO_CLIENTE = 3;
    private final HashMap<String, Integer> conteoPorRut = new HashMap<>();
    private final ClienteDAO clienteDAO = new ClienteDAO();

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle("Aviso - LumenTech Rental");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private int contarEquiposPorRut(String rut) {
        return conteoPorRut.getOrDefault(rut, 0);
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
    @FXML
    private void onAgregar(ActionEvent event) {
        String rut = txtRut.getText().trim();
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String email = txtEmail.getText().trim();
        if (rut.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Falta el RUT, debe ingresar un RUT valido");
        } else if (nombre.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Falta el nombre, debe ingresar su nombre completo");
        } else if (telefono.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Falta el telefono, debe ingresar un número de telefono valido");
        } else if (email.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Falta el correo, debe ingresar una dirección de correo electronico valido");
        } else {
            int equiposCliente = contarEquiposPorRut(rut);
            if (equiposCliente >= LIMITE_MAXIMO_CLIENTE) {
                mostrarAlerta(Alert.AlertType.WARNING, "No se puede agregar: el cliente ya alcanzó el límite máximo de " + LIMITE_MAXIMO_CLIENTE + " equipos");
                return;
            }
            try {
                boolean innsertado = clienteDAO.insertar(rut, nombre, telefono, email);
                if (innsertado) {
                    conteoPorRut.put(rut, equiposCliente + 1);
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Registro agregado correctamente");
                    txtRut.clear();
                    txtNombre.clear();
                    txtTelefono.clear();
                    txtEmail.clear();
                }
                } catch(IllegalArgumentException ex){
                    mostrarAlerta(Alert.AlertType.ERROR, "Error al agregar: " + ex.getMessage());
                }
            }
        }

    @FXML
    private void onActualizar(ActionEvent event) {
        String rut = txtRut.getText().trim();
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String email = txtEmail.getText().trim();
        if (rut.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Falta el RUT, debe ingresar un RUT valido");
        } else if (nombre.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Falta el nombre, debe ingresar su nombre completo");
        } else if (telefono.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Falta el telefono, debe ingresar un número de telefono valido");
        } else if (email.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Falta el correo, debe ingresar una dirección de correo electronico valido");
        } else {
            try {
                boolean actualizado = clienteDAO.actualizar(rut, nombre, telefono, email);
                if (actualizado) {
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Registro actualizado correctamente");
                    txtRut.clear();
                    txtNombre.clear();
                    txtTelefono.clear();
                    txtEmail.clear();
                } else {
                    mostrarAlerta(Alert.AlertType.INFORMATION, "No se encontro un cliente con ese RUT para actualizar");
                }
            } catch (IllegalArgumentException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al actualizar: " + ex.getMessage());
            }
        }
    }

    @FXML
    private void onEliminar(ActionEvent event) {
        String rut = txtRut.getText().trim();
        if (rut.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Falta el RUT, debe ingresar un RUT valido");
        } else {
            try {
                boolean eliminado = clienteDAO.eliminar(rut);
                if (eliminado) {
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Registro eliminado correctamente");
                    txtRut.clear();
                    txtNombre.clear();
                    txtTelefono.clear();
                    txtEmail.clear();
                } else {
                    mostrarAlerta(Alert.AlertType.INFORMATION, "No se encontro un RUT asociado a ese cliente para eliminar");
                }
            } catch (IllegalArgumentException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar: " + ex.getMessage());
            }
        }
    }
}
