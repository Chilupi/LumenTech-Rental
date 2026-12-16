package com.lumtechrental.lumtechrental.modelo;

public abstract class EquipoArriendo implements IMantenible {
    private String codigo;
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private double horasUsoAcumuladas;
    private EstadoEquipo estado;

    public EstadoEquipo getEstado() {
        return estado;
    }

    public EquipoArriendo(String codigo, String marca, String modelo, int anioFabricacion, double horasUsoAcumuladas) {
        setCodigo(codigo);
        this.marca = marca;
        this.modelo = modelo;
        this.estado = EstadoEquipo.DISPONIBLE;
        setAnioFabricacion(anioFabricacion);
        setHorasUsoAcumuladas(horasUsoAcumuladas);

    }

    public EquipoArriendo() {
        this.estado = EstadoEquipo.DISPONIBLE;
    }

    public abstract double calcularValorArriendo();

    protected void validarRangoDouble(double valor, double min, double max, String nombreCampo) {
        if (Double.isNaN(valor) || Double.isInfinite(valor) || valor < min || valor > max) {
            throw new IllegalArgumentException(
                    "El campo '" + nombreCampo + "' debe estar entre " + min + " y " + max + "."
            );
        }
    }

    public double calcularCostoTotal(int dias) {
        if (dias <= 0) {
            return 0;
        }
        double total = calcularValorArriendo() * dias;
        if (dias >= 5) {
            total *= 0.90;
        }
        return total;
    }

    public double calcularCostoTotal(int dias, double descuentoAdicional) {
        if (dias <= 0) {
            return 0;
        }
        validarRangoDouble(descuentoAdicional, 0.0, 0.50, "descuento adicional");
        double total = calcularCostoTotal(dias);
        return total * (1.0 - descuentoAdicional);
    }

    public void cambiarEstado(EstadoEquipo nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo.");
        }
        this.estado = nuevoEstado;
    }

    @Override
    public void registrarHorasUso(double horas) {
        if (horas <= 0) {
            throw new IllegalArgumentException("Las horas a registrar deben ser mayores a 0.");
        }
        setHorasUsoAcumuladas(this.horasUsoAcumuladas + horas);
    }

    public String getCodigo() {
        return codigo;
    }


    public void setCodigo(String codigo) {
        if (this.codigo != null) {
            throw new IllegalStateException("El código no puede modificarse una vez registrado.");
        }
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede estar nulo ni vacío");
        }
        String codigoLimpio = codigo.trim().toUpperCase();
        if (!codigoLimpio.matches("^[A-Z]{2,4}-\\d{3,4}$")) {
            throw new IllegalArgumentException("Formato de código inválido. Usa el formato letras-números, por ejemplo: EQ-001.");
        }
        this.codigo = codigoLimpio;
    }

    public void setHorasUsoAcumuladas(double horasUsoAcumuladas) {
        validarRangoDouble(horasUsoAcumuladas, 0.0, 100_000.0, "horas de uso acumuladas");
        this.horasUsoAcumuladas = horasUsoAcumuladas;
    }

    protected void validarPatronCodigo(String regex) {
        if (this.codigo == null || !this.codigo.matches(regex)) {
            throw new IllegalArgumentException("El formato del código no es valido");
        }
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        if (anioFabricacion < 1980 || anioFabricacion > 2026) {
            throw new IllegalArgumentException("El año de fabricación debe estar entre 1980 y 2026");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public double getHorasUsoAcumuladas() {
        return horasUsoAcumuladas;
    }

    @Override
    public String toString() {
        return "EquipoArriendo{" +
                "codigo='" + codigo + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anioFabricacion=" + anioFabricacion +
                ", horasUsoAcumuladas=" + horasUsoAcumuladas +
                '}';
    }
}
