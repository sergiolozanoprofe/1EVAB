package org.example;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        cumpleRepo repo = new cumpleRepo();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println(Constantes.AGENDA);
            System.out.println(Constantes.LISTAR);
            System.out.println(Constantes.BUSCAR_POR_DÍA);
            System.out.println(Constantes.BUSCAR_POR_NOMBRE);
            System.out.println(Constantes.AÑADIR);
            System.out.println(Constantes.ELIMINAR);
            System.out.println(Constantes.SALIR);

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    for (cumpleAgenda c : repo.GetLista()) {
                        System.out.println(c.GetNombre());
                    }
                    break;

                case "2":
                    System.out.print(Constantes.DÍA);
                    int dia = Integer.parseInt(sc.nextLine());
                    for (cumpleAgenda c : repo.BuscarPorDia(dia)) {
                        System.out.println(c.GetNombre());
                    }
                    break;

                case "3":
                    System.out.print(Constantes.NOMBRE);
                    cumpleAgenda c = repo.BuscarPorNombre(sc.nextLine());
                    if (c != null) System.out.println(c.GetNombre());
                    break;

                case "4":
                    System.out.print(Constantes.NOMBRE);
                    String nombre = sc.nextLine();
                    System.out.print(Constantes.DÍA);
                    int d = Integer.parseInt(sc.nextLine());
                    System.out.print(Constantes.MES);
                    int m = Integer.parseInt(sc.nextLine());
                    repo.AddCumple(new cumpleAgenda(nombre, d, m));
                    break;

                case "5":
                    System.out.print(Constantes.ELIMINAR_NOMBRE);
                    repo.EliminarPorNombre(sc.nextLine());
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }
}
