package org.example;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        CumpleRepo repo = new CumpleRepo();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println(Constantes.STRING);
            System.out.println(Constantes.LISTAR);
            System.out.println(Constantes.BUSCAR_POR_DIA);
            System.out.println(Constantes.BUSCAR_POR_NOMBRE);
            System.out.println(Constantes.ANADIR);
            System.out.println(Constantes.ELIMINAR);
            System.out.println(Constantes.SALIR);

            String Opcion = sc.nextLine();

            switch (Opcion) {
                case "1":
                    for (CumpleAgenda c : repo.getlista()) {
                        System.out.println(c.GetNombre());
                    }
                    break;

                case "2":
                    System.out.print(Constantes.DIA);
                    int dia = Integer.parseInt(sc.nextLine());
                    for (CumpleAgenda c : repo.BuscarPorDia(dia)) {
                        System.out.println(c.GetNombre());
                    }
                    break;

                case "3":
                    System.out.print(Constantes.NOMBRE);
                    CumpleAgenda c = repo.BuscarPorNombre(sc.nextLine());
                    if (c != null) System.out.println(c.GetNombre());
                    break;

                case "4":
                    System.out.print(Constantes.NOMBRE_);
                    String nombre = sc.nextLine();
                    System.out.print(Constantes.DIA_);
                    int d = Integer.parseInt(sc.nextLine());
                    System.out.print(Constantes.MES);
                    int m = Integer.parseInt(sc.nextLine());
                    repo.AddCumple(new CumpleAgenda(nombre, d, m));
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
