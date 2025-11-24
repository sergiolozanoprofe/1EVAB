package org.example;

import java.util.Scanner;
/**
 * @author Cristopher Orellana
 * añadir, buscar y aregar el dia y mes de cumpleaños de una persona  dentro de una lista
 */
public class main {
    public static void main(String[] args) {

        CumpleRepo repo = new CumpleRepo();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            extracted();

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    extracted(repo);
                    break;

                case "2":
                    extracted(sc, repo);
                    break;

                case "3":
                    extracted(repo, sc);
                    break;

                case "4":
                    extracted1(sc, repo);
                    break;

                case "5":
                    extracted1(repo, sc);
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }

    private static void extracted1(CumpleRepo repo, Scanner sc) {
        System.out.print("Eliminar nombre: ");
        repo.EliminarPorNombre(sc.nextLine());
    }

    private static void extracted1(Scanner sc, CumpleRepo repo) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Dia: ");
        int d = Integer.parseInt(sc.nextLine());
        System.out.print("Mes: ");
        int m = Integer.parseInt(sc.nextLine());
        repo.AddCumple(new CumpleAgenda(nombre, d, m));
    }

    private static void extracted(CumpleRepo repo, Scanner sc) {
        System.out.print("Nombre: ");
        CumpleAgenda c = repo.BuscarPorNombre(sc.nextLine());
        if (c != null) System.out.println(c.GetNombre());
        return;
    }

    private static void extracted(Scanner sc, CumpleRepo repo) {
        System.out.print("Dia: ");
        int dia = Integer.parseInt(sc.nextLine());
        for (CumpleAgenda c : repo.BuscarPorDia(dia)) {
            System.out.println(c.GetNombre());
        }
    }

    private static void extracted(CumpleRepo repo) {
        for (CumpleAgenda c : repo.GetLista()) {
            System.out.println(c.GetNombre());
        }
    }

    private static void extracted() {
        System.out.println("\n=== AGENDA ===");
        System.out.println("1. Listar");
        System.out.println("2. Buscar por dia");
        System.out.println("3. Buscar por nombre");
        System.out.println("4. Anadir");
        System.out.println("5. Eliminar");
        System.out.println("6. Salir");
    }
}
