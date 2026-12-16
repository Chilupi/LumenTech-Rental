package com.lumtechrental.lumtechrental.modelo;

public class EquipoVideo extends EquipoArriendo implements IMantenible{
    private String resolucionMaxima;
    private String tipoEquipo;

    public EquipoVideo() {
        super();
    }

    public EquipoVideo(String codigo, String marca, String modelo, int anioFabricacion, double horasUsoAcumuladas, String resolucionMaxima, String tipoEquipo) {
        super(codigo, marca, modelo, anioFabricacion, horasUsoAcumuladas);
        setResolucionMaxima(resolucionMaxima);
        setTipoEquipo(tipoEquipo);
    }

    @Override
    public void setCodigo(String codigo) {
        super.setCodigo(codigo);
        validarPatronCodigo("[A-Z]{2}\\d{4}");
    }

    @Override
    public double calcularValorArriendo() {
        double valor = 45000;
        if (resolucionMaxima != null) {
            if (resolucionMaxima.equalsIgnoreCase("8K")) {
                valor += 25000;
            } else if (resolucionMaxima.equalsIgnoreCase("4K")) {
                valor += 15000;
            }
        }
        return valor;
    }
    public String getResolucionMaxima() {
        return resolucionMaxima;
    }

    public void setResolucionMaxima(String resolucionMaxima) {
        if (resolucionMaxima == null || !(
                resolucionMaxima.equalsIgnoreCase("HD") ||
                        resolucionMaxima.equalsIgnoreCase("Full HD") ||
                        resolucionMaxima.equalsIgnoreCase("4K") ||
                        resolucionMaxima.equalsIgnoreCase("8K")
        )) {
            throw new IllegalArgumentException("Resolución máxima inválida. Use: HD, Full HD, 4K o 8K.");
        }
        this.resolucionMaxima = resolucionMaxima;
    }

    public String getTipoEquipo() {
        return tipoEquipo;
    }

    public void setTipoEquipo(String tipoEquipo) {
        if (tipoEquipo == null || !(
                tipoEquipo.equalsIgnoreCase("Cámara") ||
                        tipoEquipo.equalsIgnoreCase("Lente") ||
                        tipoEquipo.equalsIgnoreCase("Monitor") ||
                        tipoEquipo.equalsIgnoreCase("Trípode")
        )) {
            throw new IllegalArgumentException("Tipo de equipo de video inválido. Use: Cámara, Lente, Monitor o Trípode.");
        }
        this.tipoEquipo = tipoEquipo;
    }

    @Override
    public String toString() {
        return "EquipoVideo{" +
                super.toString() +
                "resolucionMaxima='" + resolucionMaxima + '\'' +
                ", tipoEquipo='" + tipoEquipo + '\'' +
                '}';
    }

    @Override
    public boolean reguiereMantencion() {
        return getHorasUsoAcumuladas() >=150;
    }
}
