package org.example;

public class CumpleAgenda {
    /**
     * esto supongo que crea la lista de la agenda con los dias y el mes correspondiente
     */
    String Nombre;
    int Dia;
    int Mes;

    public CumpleAgenda(String nombre, int dia, int mes) {
        this.Nombre = nombre;
        this.Dia = dia;
        this.Mes = mes;
    }

    public String GetNombre() {
        return Nombre;
    }

    public int GetDia() {
        return Dia;
    }

    public int GetMes() {
        return Mes;
    }
}
