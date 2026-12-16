package com.lumtechrental.lumtechrental.modelo;

public interface IMantenible {
    void registrarHorasUso(double horas);
    boolean reguiereMantencion();
}
