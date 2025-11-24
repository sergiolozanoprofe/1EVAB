package org.example;
/**
 * @author
 */

import java.util.List;
import java.util.Scanner;

public class main {
    /**
     * Esta clase es el resumen y uso de los cumples
     */
    public static void main(String[] args) {

        CumpleRepo repo = new CumpleRepo();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            Menu();

            String Opcion = sc.nextLine();

            switch (Opcion) {
                case "1":
                    for (CumpleAgenda c : repo.getlista()) {
                        System.out.println(c.GetNombre());
                    }
                    Case1(repo.getlista());
                    break;

                case "2":
                    System.out.print(Constantes.DIA);
                    int dia = Integer.parseInt(sc.nextLine());
                    for (CumpleAgenda c : repo.BuscarPorDia(dia)) {
                        System.out.println(c.GetNombre());
                    }
                    Case2(sc, repo);
                    break;

                case "3":
                    Case3(repo, sc);
                    System.out.print(Constantes.NOMBRE);
                    CumpleAgenda c = repo.BuscarPorNombre(sc.nextLine());
                    if (c != null) System.out.println(c.GetNombre());
                    break;

                case "4":
                    Case4(sc, repo);
                    break;

                case "5":
                    Case5(repo, sc);
                    break;

                case "6":
                    salir = isSalir();
                    break;
            }
        }
    }

    private static boolean isSalir() {
        boolean salir;
        salir = true;
        return salir;
    }

    public static void Case5(CumpleRepo repo, Scanner sc) {
        System.out.print("Eliminar nombre: ");
        repo.EliminarPorNombre(sc.nextLine());
        return;
    }

    public static void Case4(Scanner sc, CumpleRepo repo) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Día: ");
        int d = Integer.parseInt(sc.nextLine());
        System.out.print("Mes: ");
        int m = Integer.parseInt(sc.nextLine());
        repo.AddCumple(new CumpleAgenda(nombre, d, m));
        return;
    }

    public static void Case3(CumpleRepo repo, Scanner sc) {
        System.out.print("Nombre: ");
        CumpleAgenda c = repo.BuscarPorNombre(sc.nextLine());
        if (c != null) System.out.println(c.GetNombre());
        return;
    }

    public static void Case2(Scanner sc, CumpleRepo repo) {
        System.out.print("Día: ");
        int dia = Integer.parseInt(sc.nextLine());
        Case1(repo.BuscarPorDia(dia));
        return;
    }

    public static void Case1(List<CumpleAgenda> repo) {
        for (CumpleAgenda c : repo) {
            System.out.println(c.GetNombre());
        }
        return;
    }

    public static void Menu() {
        System.out.println("\n=== AGENDA ===");
        System.out.println("1. Listar");
        System.out.println("2. Buscar por día");
        System.out.println("3. Buscar por nombre");
        System.out.println("4. Añadir");
        System.out.println("5. Eliminar");
        System.out.println("6. Salir");
    }
}
