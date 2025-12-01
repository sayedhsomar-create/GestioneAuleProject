package main;

import java.util.Scanner;
import controller.CorsoController;
import controller.StudenteController;
import controller.CorsoStudentiController;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        CorsoController corsoController = new CorsoController();
        StudenteController studController = new StudenteController();
        CorsoStudentiController corsoStudController = new CorsoStudentiController();

        int scelta = -1;

        while (scelta != 0) {
            System.out.println("\n===== GESTIONE AULE =====");
            System.out.println("1) Inserisci nuovo corso");
            System.out.println("2) Inserisci nuovo studente");
            System.out.println("3) Mostra tutti i corsi");
            System.out.println("4) Mostra tutti gli studenti");
            System.out.println("5) Registra studente a corso");
            System.out.println("6) Mostra studenti di un corso");
            System.out.println("0) Esci");
            System.out.print("Scelta: ");

            scelta = input.nextInt();
            input.nextLine();

            switch (scelta) {
                case 1:
                    corsoController.inserisciCorso();
                    break;

                case 2:
                    studController.inserisciStudente();
                    break;

                case 3:
                    corsoController.mostraCorsi();
                    break;

                case 4:
                    studController.mostraStudenti();
                    break;

                case 5:
                    System.out.print("ID Corso: ");
                    int idCorso = input.nextInt();
                    System.out.print("ID Studente: ");
                    int idStudente = input.nextInt();
                    corsoStudController.registraStudente(idCorso, idStudente);
                    break;

                case 6:
                    System.out.print("ID Corso: ");
                    int corsoId = input.nextInt();
                    corsoStudController.mostraStudentiCorso(corsoId);
                    break;

                case 0:
                    System.out.println("Uscita...");
                    break;

                default:
                    System.out.println("Scelta non valida!");
            }
        }

        input.close();
    }
}
