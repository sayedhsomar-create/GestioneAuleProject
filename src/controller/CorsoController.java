package controller;

import java.io.*;
import java.util.Scanner;

public class CorsoController {

    private static final String DIR_PATH = "GestioneAule/db/";
    private static final String FILE_PATH = DIR_PATH + "CorsiDB.csv";

    public CorsoController() {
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
                    bw.write("id;titolo;codice;numPartecipanti");
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void inserisciCorso() {
        Scanner input = new Scanner(System.in);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {

            System.out.print("ID Corso: ");
            int id = input.nextInt();
            input.nextLine();
            System.out.print("Titolo Corso: ");
            String titolo = input.nextLine();
            System.out.print("Codice Corso: ");
            String codice = input.nextLine();
            System.out.print("Numero Partecipanti: ");
            int numPartecipanti = input.nextInt();

            bw.write(id + ";" + titolo + ";" + codice + ";" + numPartecipanti);
            bw.newLine();
            System.out.println("Corso inserito con successo!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void mostraCorsi() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            br.readLine(); // ignora header
            System.out.println("Elenco Corsi:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
