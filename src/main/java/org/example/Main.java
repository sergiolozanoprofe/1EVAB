package org.example;

import java.util.Scanner;
/**
 * Esta clase nos muestra un menu en el que podemos gestionar una agenda
 en la cual tenemos opciones como listar, consultar datos por dia y/o nombre, añadir o eliminar a la agenda
 * @author Gianfranco Castelli
 */

public class    Main {

    public static void main(String[] args) {

        CumpleRepo repo = new CumpleRepo();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            /**
             * TITULO
             */
            System.out.println("\n=== AGENDA ===");
            /**
             * opcion para crear lista de los datos de la agenda
             */
            System.out.println("1. Listar");
            /**
             * Buscar por dia ya listado en la agenda
             */
            System.out.println("2. Buscar por día");
            /**
             * Buscar por nombre ya listado en la agenda
             */
            System.out.println("3. Buscar por nombre");
            /**
             * Añadir a la agenda
             */
            System.out.println("4. Añadir");
            /**
             * Eliminar de la agenda
             */
            System.out.println("5. Eliminar");
            /**
             * Salir del programa
             */
            System.out.println("6. Salir");

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    for (CumpleAgenda c : repo.GetLista()) {
                        System.out.println(c.GetNombre());
                    }
                    break;

                case "2":
                    System.out.print("Día: ");
                    final int DIA = Integer.parseInt(sc.nextLine());
                    for (CumpleAgenda c : repo.BuscarPorDia(DIA)) {
                        System.out.println(c.GetNombre());
                    }
                    break;

                case "3":
                    System.out.print("Nombre: ");
                    CumpleAgenda c = repo.BuscarPorNombre(sc.nextLine());
                    if (c != null) System.out.println(c.GetNombre());
                    break;

                case "4":
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Día: ");
                    int d = Integer.parseInt(sc.nextLine());
                    System.out.print("Mes: ");
                    final int m = Integer.parseInt(sc.nextLine());
                    repo.AddCumple(new CumpleAgenda(nombre, d, m));
                    break;

                case "5":
                    System.out.print("Eliminar nombre: ");
                    repo.EliminarPorNombre(sc.nextLine());
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }
}
