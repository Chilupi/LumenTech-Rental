package com.lumtechrental.lumtechrental.modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ClienteDAO {

    public boolean insertar(String rut, String nombre, String telefono, String email) {
        validarDatosCliente(rut, nombre, telefono, email);
        String sql = "INSERT INTO cliente(rut, nombre, telefono, email) VALUES (?,?,?,?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, rut);
            ps.setString(2, nombre);
            ps.setString(3, telefono);
            ps.setString(4, email);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar cliente: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(String rut, String nombre, String telefono, String email) {
        validarDatosCliente(rut, nombre, telefono, email);
        String sql = "UPDATE cliente SET nombre = ?, telefono = ?, email = ? WHERE rut = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, telefono);
            ps.setString(3, email);
            ps.setString(4, rut);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar el cliente: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String rut) {
        String sql = "DELETE FROM cliente WHERE rut = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, rut);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar cliente: " + e.getMessage());
            return false;
        }
    }

    private void validarDatosCliente(String rut, String nombre, String telefono, String email) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT es obligatorio");
        }
            if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono es obligatorio. Escribe un número de teléfono.");
        }
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new IllegalArgumentException("El nombre es obligatorio, Ingresa el nombre completo del cliente.");
            }
            if (telefono.trim().length() < 9) {
                throw new IllegalArgumentException("El teléfono es muy corto. Escribe al menos 9 dígitos.");
            }
            if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio.");
        }
            if (!email.contains("@") || !email.contains(".")) {
                throw new IllegalArgumentException("El correo no es válido. Debe incluir '@' y un punto (ej: nombre@correo.cl).");
            }
        }
    }