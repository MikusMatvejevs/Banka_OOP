
package bank;

public class Sifresana {

    // ========== Cēzara šifrēšana ========== //
    public String sifret(String teksts) {

        String alfabets = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
                + "0123456789ĀČĒĢĪĶĻŅŠŪŽāčēģīķļņšūž";

        int parvietojums = 3;

        String rezultats = "";

        for (int i = 0; i < teksts.length(); i++) {

            char simbols = teksts.charAt(i);

            int pozicija = alfabets.indexOf(simbols);

            if (pozicija != -1) {

                int jaunaPozicija =
                        (pozicija + parvietojums) % alfabets.length();

                rezultats += alfabets.charAt(jaunaPozicija);

            } else {

                rezultats += simbols;
            }
        }

        return rezultats;
    }


    // ========== Cēzara atšifrēšana ========== //
    public String atsifret(String teksts) {

        String alfabets = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
                + "0123456789ĀČĒĢĪĶĻŅŠŪŽāčēģīķļņšūž";

        int parvietojums = 3;

        String rezultats = "";

        for (int i = 0; i < teksts.length(); i++) {

            char simbols = teksts.charAt(i);

            int pozicija = alfabets.indexOf(simbols);

            if (pozicija != -1) {

                int jaunaPozicija =
                        (pozicija - parvietojums + alfabets.length())
                        % alfabets.length();

                rezultats += alfabets.charAt(jaunaPozicija);

            } else {

                rezultats += simbols;
            }
        }

        return rezultats;
    }

}
