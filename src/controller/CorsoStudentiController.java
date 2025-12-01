package controller;

import java.io.*;

public class CorsoStudentiController {

    private static final String DIR_PATH = "GestioneAule/db/";
    private static final String FILE_PATH = DIR_PATH + "CorsoStudentiDB.csv";

    public CorsoStudentiController() {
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
                    bw.write("id_corso;id_studente");
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void registraStudente(int idCorso, int idStudente) {
        if (isStudenteIscritto(idCorso, idStudente)) {
            System.out.println("Questo studente è già registrato in questo corso!");
            return;
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            bw.write(idCorso + ";" + idStudente);
            bw.newLine();
            System.out.println("Studente registrato con successo!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean isStudenteIscritto(int idCorso, int idStudente) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            br.readLine(); // ignora header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                int corsoId = Integer.parseInt(parts[0]);
                int studenteId = Integer.parseInt(parts[1]);
                if (corsoId == idCorso && studenteId == idStudente) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void mostraStudentiCorso(int idCorso) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            br.readLine(); // ignora header
            System.out.println("Studenti iscritti al corso " + idCorso + ":");
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                int corsoId = Integer.parseInt(parts[0]);
                int studenteId = Integer.parseInt(parts[1]);
                if (corsoId == idCorso) {
                    System.out.println("- Studente ID: " + studenteId);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
