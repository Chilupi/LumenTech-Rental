package com.lumtechrental.lumtechrental.modelo;

public class EquipoIluminacion extends EquipoArriendo implements IMantenible {
    private double potenciaWatts;
    private String tipoLuminaria;

    public EquipoIluminacion() {
        super();
    }

    public EquipoIluminacion(String codigo, String marca, String modelo, int anioFabricacion, double horasUsoAcumuladas, double potenciaWatts, String tipoLuminaria) {
        super(codigo, marca, modelo, anioFabricacion, horasUsoAcumuladas);
        setPotenciaWatts(potenciaWatts);
        setTipoLuminaria(tipoLuminaria);
    }

    @Override
    public void setCodigo(String codigo) {
        super.setCodigo(codigo);
        validarPatronCodigo("[A-Z]{3}\\d{3}");
    }

    @Override
    public double calcularValorArriendo() {
        double valor = 25000;
        if (potenciaWatts > 1000) {
            valor += 8000;
        }
        if (tipoLuminaria != null && tipoLuminaria.equalsIgnoreCase("Led")) {
            valor -= 5000;
        }
        return valor;
    }

    public double getPotenciaWatts() {
        return potenciaWatts;
    }

    public void setPotenciaWatts(double potenciaWatts) {
        if (potenciaWatts < 10 || potenciaWatts > 5000) {
            throw new IllegalArgumentException("La potencia en watts debe estar entre 10 y 5000 W.");
        }
        this.potenciaWatts = potenciaWatts;
    }

    public String getTipoLuminaria() {
        return tipoLuminaria;
    }

    public void setTipoLuminaria(String tipoLuminaria) {
        if (tipoLuminaria == null || !(
                tipoLuminaria.equalsIgnoreCase("LED") ||
                        tipoLuminaria.equalsIgnoreCase("Foco") ||
                        tipoLuminaria.equalsIgnoreCase("Panel") ||
                        tipoLuminaria.equalsIgnoreCase("Cabeza móvil")
        )) {
            throw new IllegalArgumentException("Tipo de luminaria inválido. Use: LED, Foco, Panel o Cabeza móvil.");
        }
        this.tipoLuminaria = tipoLuminaria;
    }

    @Override
    public String toString() {
        return "EquipoIluminacion{" +
                super.toString() +
                "potenciaWatts=" + potenciaWatts +
                ", tipoLuminaria='" + tipoLuminaria + '\'' +
                '}';
    }

    @Override
    public boolean reguiereMantencion() {
        return getHorasUsoAcumuladas() >= 200;
    }
}

