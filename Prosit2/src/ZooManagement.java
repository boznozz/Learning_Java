import java.util.Scanner;

public class ZooManagement{
    public static void main (String[] args) {

            /*
            /// c'est la partie ou nous utilisons le constructeur par defaut///

            Animal a1 = new Animal();
            a1.family = "sinnawriyet";
            a1.name = "mohsen le lion";
            a1.age = 34;
            a1.isMammal = true;

            Zoo zoo1 = new Zoo();
            zoo1.name = "belvedere";
            zoo1.city = "Tunis";
            zoo1.nbrCages = 20;

            System.out.println("Zoo : " + zoo1.name + " à " + zoo1.city);
            System.out.println("Animal : " + a1.name + " (" + a1.family + ")");
            */

            //now this is the part with the constructeur paramatré//

            Animal a2 = new Animal("sinnawriyet", "aziz le lion", 5, true);
            Zoo zoo2 = new Zoo("parc animal sbitla", "sbitla", 78);

            System.out.println("Animal créé : " + a2.name);
            System.out.println("Zoo créé : " + zoo2.name + " (" + zoo2.city + ")");

            zoo2.displayZoo();
            System.out.println(zoo2);

    }
}
