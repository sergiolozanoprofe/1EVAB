package org.example;
/**
 * @author
 */
import java.util.ArrayList;
import java.util.List;

public class CumpleRepo {
    /**
     * Programa para recibir nombre, guardar en lista, y solicitar el nombre al usuario si quiere saber si está añadido en la lista o no
     */
    public List<CumpleAgenda> Lista = new ArrayList<>();

    public List<CumpleAgenda> getlista() {
        return Lista;
    }

    public void AddCumple(CumpleAgenda cumple) {
        Lista.add(cumple);
    }

    public CumpleAgenda BuscarPorNombre(String nombre) {
        for (CumpleAgenda c : Lista) {
            if (c.GetNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public List<CumpleAgenda> BuscarPorDia(int dia) {
        List<CumpleAgenda> resultado = new ArrayList<>();
        for (CumpleAgenda c : Lista) {
            if (c.GetDia() == dia) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public boolean EliminarPorNombre(String nombre) {
        CumpleAgenda encontrado = BuscarPorNombre(nombre);
        if (encontrado != null) {
            Lista.remove(encontrado);
            return true;
        }
        return false;
    }

}
