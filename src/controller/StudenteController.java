package controller;

import java.io.*;
import java.util.Scanner;

public class StudenteController {

    private static final String DIR_PATH = "GestioneAule/db/";
    private static final String FILE_PATH = DIR_PATH + "StudentiDB.csv";

    public StudenteController() {
        creaFileSeNonEsiste();
    }

    private void creaFileSeNonEsiste() {
        try {
            File dir = new File(DIR_PATH);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File file = new File(FILE_PATH);
            if (!file.exists()) {
                file.createNewFile();
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                    bw.write("id;nome;cognome;codFiscale;corsoIscritto");
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void inserisciStudente() {
        Scanner input = new Scanner(System.in);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {

            System.out.print("ID Studente: ");
            int id = input.nextInt();
            input.nextLine();
            System.out.print("Nome: ");
            String nome = input.nextLine();
            System.out.print("Cognome: ");
            String cognome = input.nextLine();
            System.out.print("Codice Fiscale: ");
            String codFiscale = input.nextLine();
            System.out.print("ID Corso Iscritto: ");
            int corsoIscritto = input.nextInt();

            bw.write(id + ";" + nome + ";" + cognome + ";" + codFiscale + ";" + corsoIscritto);
            bw.newLine();
            System.out.println("Studente inserito con successo!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void mostraStudenti() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            br.readLine(); // ignora header
            System.out.println("Elenco Studenti:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
