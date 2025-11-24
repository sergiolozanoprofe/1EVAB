package org.example;
/**
 * Esta clase nos muestra si al buscar en la agenda, se encuentran los datos
 * @author Gianfranco Castelli
 */
public class CumpleAgenda {

   final private String Nombre;
   final private int Dia;
   final private int Mes;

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
