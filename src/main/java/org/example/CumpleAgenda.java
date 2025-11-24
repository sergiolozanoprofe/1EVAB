package org.example;
/**
 * @author
 */
public class CumpleAgenda {
    /**
     * Programa para agendar un dia, un mes y con un nombre específico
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
