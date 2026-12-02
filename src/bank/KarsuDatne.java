
package bank;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class KarsuDatne {

    // ========== Saglabāt kartes ========== //
    public void saglabat(ArrayList<NorekinuKarte> cards,
                         Sifresana sifresana) throws IOException {

        BufferedWriter rakstitajs = new BufferedWriter(
            new FileWriter("kreditkartes.txt")
        );

        for (int i = 0; i < cards.size(); i++) {

            NorekinuKarte card = cards.get(i);

            String dati = "";

            // Pārbauda kartes tipu
            if (card instanceof Kreditkarte) {

                Kreditkarte kk = (Kreditkarte) card;

                dati = "K;"
                    + kk.getNumber() + ";"
                    + kk.getOwner() + ";"
                    + kk.getCVC() + ";"
                    + kk.getBalance() + ";"
                    + kk.getPIN1() + ";"
                    + kk.getPIN2() + ";"
                    + kk.getpinKarte() + ";"
                    + kk.getBlocked() + ";"
                    + kk.getOwnerNum() + ";"
                    + kk.getKreditLimits() + ";"
                    + kk.getProcentuLikme();

            } else {

                dati = "N;"
                    + card.getNumber() + ";"
                    + card.getOwner() + ";"
                    + card.getCVC() + ";"
                    + card.getBalance() + ";"
                    + card.getPIN1() + ";"
                    + card.getPIN2() + ";"
                    + card.getpinKarte() + ";"
                    + card.getBlocked() + ";"
                    + card.getOwnerNum();
            }

            // Šifrē kartes datus
            String sifretiDati = sifresana.sifret(dati);

            // Ieraksta datnē
            rakstitajs.write(sifretiDati);
            rakstitajs.newLine();
        }

        rakstitajs.close();

    }// saglabat


    // ========== Ielādēt kartes ========== //
    public ArrayList<NorekinuKarte> ieladet(
            Sifresana sifresana) throws IOException {

        ArrayList<NorekinuKarte> cards = new ArrayList<>();

        File fails = new File("kreditkartes.txt");

        if (!fails.exists()) {
            return cards;
        }

        BufferedReader lasitajs = new BufferedReader(
            new FileReader(fails)
        );

        String rinda;

        while ((rinda = lasitajs.readLine()) != null) {

            if (rinda.trim().isEmpty()) {
                continue;
            }

            // Atšifrē datus
            String dati = sifresana.atsifret(rinda);

            String[] lauki = dati.split(";", -1);

            // ========== Jauna kredītkarte ========== //
            if (lauki[0].equals("K") && lauki.length == 12) {

                Kreditkarte kk = new Kreditkarte(
                    lauki[1],
                    lauki[2],
                    lauki[3],
                    Double.parseDouble(lauki[4]),
                    lauki[5],
                    lauki[6],
                    lauki[7],
                    Boolean.parseBoolean(lauki[8]),
                    lauki[9],
                    Double.parseDouble(lauki[10]),
                    Double.parseDouble(lauki[11])
                );

                cards.add(kk);

            }

            // ========== Jauna norēķinu karte ========== //
            else if (lauki[0].equals("N") && lauki.length == 10) {

                NorekinuKarte card = new NorekinuKarte(
                    lauki[1],
                    lauki[2],
                    lauki[3],
                    Double.parseDouble(lauki[4]),
                    lauki[5],
                    lauki[6],
                    lauki[7],
                    Boolean.parseBoolean(lauki[8]),
                    lauki[9]
                );

                cards.add(card);
            }

            // ========== Vecā datnes formāta kredītkarte ========== //
            else if (lauki.length == 11) {

                Kreditkarte kk = new Kreditkarte(
                    lauki[0],
                    lauki[1],
                    lauki[2],
                    Double.parseDouble(lauki[3]),
                    lauki[4],
                    lauki[5],
                    lauki[6],
                    Boolean.parseBoolean(lauki[7]),
                    lauki[8],
                    Double.parseDouble(lauki[9]),
                    Double.parseDouble(lauki[10])
                );

                cards.add(kk);

            }

            else {

                lasitajs.close();

                throw new IOException(
                    "Nederīgi kartes dati datnē!"
                );
            }
        }

        lasitajs.close();

        return cards;

    }// ieladet

}// class
