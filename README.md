# Banka_OOP

Šis ir Java OOP projekts, kurā izveidota vienkārša bankas programma.

![description]([https://site.com/image.png](https://i.pinimg.com/736x/7e/67/85/7e678560a059ce7125c173b5a36c3928.jpg))

## Programmas iespējas

- Izveidot norēķinu karti un kredītkarti.
- Pieslēgties kartei ar īpašnieka numuru un PIN1.
- Apskatīt kartes atlikumu.
- Iemaksāt un izņemt naudu.
- Apskatīt kartes PIN kodu.
- Nobloķēt karti.
- Apskatīt visas izveidotās kartes.
- Dzēst karti.

## Programmas klases

**Banka** – galvenā klase, kurā atrodas programmas izvēlne un galvenās darbības.

**Bankomats** – klase, kas paredzēta naudas iemaksai un izņemšanai.

**NorekinuKarte** – klase, kurā glabājas kartes informācija un atrodas galvenās kartes metodes.

**Kreditkarte** – manto `NorekinuKarte` klasi. Tai papildus ir kredītlimits un procentu likme.

**KarsuDatne** – klase, kas saglabā un ielādē karšu datus no teksta datnes.

**Sifresana** – klase, kurā izmantota Cēzara šifrēšana ar simbolu nobīdi par 3.

**SlepenaisTerminals** – papildu klase ar slepeno izvēlni.

## Datu saglabāšana

Karšu dati tiek saglabāti teksta datnē `kreditkartes.txt`. Saglabāšanai un ielādēšanai izmanto `KarsuDatne` klasi. Pirms datu ierakstīšanas tie tiek šifrēti, bet, ielādējot tos atpakaļ, tiek atšifrēti.

## Programmas palaišana

Programmu var palaist Eclipse vidē, atverot `Banka.java` failu un izvēloties **Run As → Java Application** vai palaižot `.jar` failu. 
