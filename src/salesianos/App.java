package salesianos;

import salesianos.sedeInvestigadores.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Matematico matematico = new Matematico(
                "Carlos",
                "Algebra",
                2000
        );

        Biologo biologo = new Biologo(
                "Ana",
                "Microbiologia",
                1400
        );

        Quimico quimico = new Quimico(
                "Luis",
                "Quimica Organica",
                1100
        );

        int opcion = 0;

        do {

            try {

                System.out.println("\n--- SEDE DE INVESTIGADORES ---");
                System.out.println("1. Matematico");
                System.out.println("2. Biologo");
                System.out.println("3. Quimico");
                System.out.println("4. Salir");

                System.out.print("Selecciona una opcion: ");
                opcion = sc.nextInt();

                switch(opcion) {

                    case 1:

                        matematico.identificacion();

                        System.out.println(matematico.estadoSueldo());

                        matematico.trabajar(2);

                        break;

                    case 2:

                        biologo.agregarEspecimen("Virus");
                        biologo.agregarEspecimen("Bacteria");
                        biologo.agregarEspecimen("Elefante");

                        biologo.identificacion();

                        System.out.println(biologo.estadoSueldo());

                        biologo.trabajar();

                        biologo.trabajoDual();

                        break;

                    case 3:

                        quimico.agregarElemento("Hidrogeno");
                        quimico.agregarElemento("Oxigeno");
                        quimico.agregarElemento("Carbono");

                        quimico.identificacion();

                        System.out.println(quimico.estadoSueldo());

                        quimico.trabajar();

                        quimico.trabajoDual();

                        break;

                    case 4:

                        System.out.println("Programa finalizado.");
                        break;

                    default:

                        System.out.println("Opcion incorrecta.");
                }

            } catch (InputMismatchException e) {

                System.out.println("ERROR: Solo puedes introducir numeros.");

                sc.nextLine();

            } finally {

                System.out.println("Operacion terminada.");
            }

        } while(opcion != 4);

        sc.close();
    }
}