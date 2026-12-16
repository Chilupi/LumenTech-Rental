package com.lumtechrental.lumtechrental.modelo;

public class EquipoAudio extends EquipoArriendo implements IMantenible{
    private double potenciaRmsWatts;
    private String tipoEquipo;

    public EquipoAudio() {
        super();
    }

    public EquipoAudio(String codigo, String marca, String modelo, int anioFabricacion, double horasUsoAcumuladas, double potenciaRmsWatts, String tipoEquipo) {
        super(codigo, marca, modelo, anioFabricacion, horasUsoAcumuladas);
        setPotenciaRmsWatts(potenciaRmsWatts);
        setTipoEquipo(tipoEquipo);
    }

    @Override
    public void setCodigo(String codigo) {
        super.setCodigo(codigo);
        validarPatronCodigo("[A-Z]{3}\\d{3}");
    }

    @Override
    public double calcularValorArriendo() {
        double valor = 30000;
        if (potenciaRmsWatts > 1000) {
            valor += 10000;
        }
        return valor;

    }

    public double getPotenciaRmsWatts() {
        return potenciaRmsWatts;
    }

    public void setPotenciaRmsWatts(double potenciaRmsWatts) {
        if (potenciaRmsWatts < 50 || potenciaRmsWatts > 10000) {
            throw new IllegalArgumentException("La potencia RMS en watts debe estar entre 50 y 10000 W.");
        }
        this.potenciaRmsWatts = potenciaRmsWatts;
    }

    public String getTipoEquipo() {
        return tipoEquipo;
    }

    public void setTipoEquipo(String tipoEquipo) {
        if (tipoEquipo == null || !(
                tipoEquipo.equalsIgnoreCase("Micrófono") ||
                        tipoEquipo.equalsIgnoreCase("Consola") ||
                        tipoEquipo.equalsIgnoreCase("Parlante") ||
                        tipoEquipo.equalsIgnoreCase("Inalámbrico")
        )) {
            throw new IllegalArgumentException("Tipo de equipo inválido. Use: Micrófono, Consola, Parlante o Inalámbrico.");
        }
        this.tipoEquipo = tipoEquipo;
    }

    @Override
    public String toString() {
        return "EquipoAudio{" +
                super.toString() +
                "potenciaRmsWatts=" + potenciaRmsWatts +
                ", tipoEquipo='" + tipoEquipo + '\'' +
                '}';
    }

    @Override
    public boolean reguiereMantencion() {
        return getHorasUsoAcumuladas() >=300;
    }
}