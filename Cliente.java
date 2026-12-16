package com.lumtechrental.lumtechrental.modelo;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String rut;
    private String nombre;
    private String telefono;
    private List<EquipoArriendo> equipoArriendos;

    public Cliente(String rut, String nombre, String telefono, List<EquipoArriendo> equipoArriendos) {
        setRut(rut);
        setNombreCompleto(nombre);
        setTelefono(telefono);
        setEquipoArriendos(equipoArriendos);
    }

    public Cliente() {
        this.equipoArriendos = new ArrayList<>();
    }

    public void agregarEquipo(EquipoArriendo equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo.");
        }
        for (EquipoArriendo e : equipoArriendos) {
            if (e.getCodigo().equalsIgnoreCase(equipo.getCodigo())) {
                throw new IllegalArgumentException("El equipo ya está asociado a este cliente.");
            }
        }
        equipoArriendos.add(equipo);
    }

    public double calcularTotalArriendo(int dias) {
        if (dias <= 0 || equipoArriendos == null) {
            return 0;
        }
        double total = 0;
        for (EquipoArriendo equipo : equipoArriendos) {
            if (equipo != null) {
                total += equipo.calcularCostoTotal(dias);
            }
        }
        return total;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty())
            throw new IllegalArgumentException("El campo del rut es obligatorio");
        this.rut = rut;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty())
            throw new IllegalArgumentException("Falta llenar el campo de nombre");
        this.nombre = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.trim().matches("\\d{9}")) {
            throw new IllegalArgumentException("El telefono debe contener 9 digitos");
        }
        this.telefono = telefono;
    }

    public List<EquipoArriendo> getEquipoArriendos() {
        return equipoArriendos;
    }

    public void setEquipoArriendos(List<EquipoArriendo> equipoArriendos) {
        this.equipoArriendos = equipoArriendos != null ? equipoArriendos : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "rut='" + rut + '\'' +
                ", nombreCompleto='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", cantidadEquipos=" + (equipoArriendos != null ? equipoArriendos.size() : 0) +
                '}';
    }
}
