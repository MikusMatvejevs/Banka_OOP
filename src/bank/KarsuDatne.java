
package bank;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class KarsuDatne {

    // ========== Saglabāt kredītkartes ========== //
    public void saglabat(ArrayList<NorekinuKarte> cards,
                         Sifresana sifresana) throws IOException {

        BufferedWriter rakstitajs = new BufferedWriter(
            new FileWriter("kreditkartes.txt")
        );

        for (int i = 0; i < cards.size(); i++) {

            // Pārbauda, vai karte ir kredītkarte
            if (cards.get(i) instanceof Kreditkarte) {

                Kreditkarte kk = (Kreditkarte) cards.get(i);

                // Apvieno visus kredītkartes datus vienā rindā
                String dati =
                    kk.getNumber() + ";"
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

                // Šifrē kredītkartes datus
                String sifretiDati = sifresana.sifret(dati);

                // Ieraksta šifrētos datus teksta datnē
                rakstitajs.write(sifretiDati);
                rakstitajs.newLine();
            }
        }

        rakstitajs.close();

    }// saglabat


    // ========== Ielādēt kredītkartes ========== //
    public ArrayList<NorekinuKarte> ieladet(
            Sifresana sifresana) throws IOException {

        ArrayList<NorekinuKarte> cards = new ArrayList<>();

        File fails = new File("kreditkartes.txt");

        // Ja datne neeksistē, atgriež tukšu sarakstu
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

            // Atšifrē nolasīto rindu
            String dati = sifresana.atsifret(rinda);

            // Sadala datus pa atribūtiem
            String[] lauki = dati.split(";", -1);

            if (lauki.length != 11) {
                lasitajs.close();
                throw new IOException("Nederīgi kredītkartes dati!");
            }

            // Izveido kredītkarti no nolasītajiem datiem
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

        lasitajs.close();

        return cards;

    }// ieladet

}// class
