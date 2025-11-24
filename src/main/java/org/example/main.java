package org.example;

import java.util.List;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        cumpleRepo repo = new cumpleRepo();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            extracted();

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    extracted(repo.GetLista());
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

    private static void extracted1(cumpleRepo repo, Scanner sc) {
        System.out.print("Eliminar nombre: ");
        repo.EliminarPorNombre(sc.nextLine());
    }

    private static void extracted1(Scanner sc, cumpleRepo repo) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Día: ");
        int d = Integer.parseInt(sc.nextLine());
        System.out.print("Mes: ");
        int m = Integer.parseInt(sc.nextLine());
        repo.AddCumple(new cumpleAgenda(nombre, d, m));
    }

    private static void extracted(cumpleRepo repo, Scanner sc) {
        System.out.print("Nombre: ");
        cumpleAgenda c = repo.BuscarPorNombre(sc.nextLine());
        if (c != null) System.out.println(c.GetNombre());
    }

    private static void extracted(Scanner sc, cumpleRepo repo) {
        System.out.print("Día: ");
        int dia = Integer.parseInt(sc.nextLine());
        for (cumpleAgenda c : repo.BuscarPorDia(dia)) {
            System.out.println(c.GetNombre());
        }
    }

    private static void extracted(List<cumpleAgenda> repo) {
        for (cumpleAgenda c : repo) {
            System.out.println(c.GetNombre());
        }
    }

    private static void extracted() {
        System.out.println("\n=== AGENDA ===");
        System.out.println("1. Listar");
        System.out.println("2. Buscar por día");
        System.out.println("3. Buscar por nombre");
        System.out.println("4. Añadir");
        System.out.println("5. Eliminar");
        System.out.println("6. Salir");
    }
}
