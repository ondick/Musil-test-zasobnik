import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        boolean power = true;
        Zasobnik zasobnik = new Zasobnik();
        zasobnik.vlozit(new Misto("Kuba","America",12));
        zasobnik.vlozit(new Misto("Filipiny","Asie",16));
        zasobnik.vlozit(new Misto("Vatikan","Evropa",2));
        zasobnik.vlozit(new Misto("Solomonské ostrovy","Oceánie",30));
        System.out.println(zasobnik.toString());
        while(power){
            System.out.println("---MENU---");
            System.out.println("1. Přidej místo, které chceš navštívit");
            System.out.println("2. Realizuj cestu na místo, které je v zásobníku na řadě");
            System.out.println("3. Zobraz místo, kam by se měl cestovatel podívat příště");
            System.out.println("4. Vypiš seznam přání cestovatele");
            System.out.println("5. Spočti průměrnou délku pobytu ze zásobníku");
            System.out.println("6. Ulož cesty do souboru");
            System.out.println("0. Ukonči program");
            int choice = input.nextInt();
            input.nextLine();
            if(choice < 0 || choice > 6){
                System.err.println("Zadejte cislo od 0-6");
                return;
            }
            switch(choice){
                case 1:
                    System.out.println("Napis nazev mista: ");
                    String nazev = input.nextLine();
                    System.out.println("Napis kontinent, kde se misto nachazi: ");
                    String kontinent = input.nextLine();
                    System.out.println("Napis na jak dlouhou dobu tam chces jet(DNY): ");
                    int delka = input.nextInt();
                    input.nextLine();
                    zasobnik.vlozit(new Misto(nazev,kontinent,delka));
                    break;
                case 2:
                    zasobnik.vratit();
                    break;
                case 3:
                    zasobnik.nahled();
                    break;
                case 4:
                    zasobnik.zobraz();
                    break;
                case 5:
                    zasobnik.prumernaDelka();
                    break;
                case 6:

                    try(BufferedWriter bw = new BufferedWriter(new FileWriter("cesty.txt"))){
                        while(zasobnik.maDalsi()){
                            bw.write(zasobnik.vypisDoSouboru());
                        }
                    }
                    break;
                case 0:
                    System.out.println("Program se ukoncuje :(");
                    power = false;
                    break;
            }

        }
    }
}