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


            //now this is the part with the constructeur paramatré//

            Animal a2 = new Animal("sinnawriyet", "aziz le lion", 5, true);


            System.out.println("Animal créé : " + a2.name);
            System.out.println("Zoo créé : " + zoo2.name + " (" + zoo2.city + ")");
        */
        Zoo zoo2 = new Zoo("parc animal sbitla", "sbitla", 78);
        zoo2.displayZoo();
        System.out.println(zoo2);


            //instruction10
        Animal a1 = new Animal("mammifere", "lion", 3, true);
        Animal a2 = new Animal("mammifere", "tigre", 4, true);
        Animal a3 = new Animal("oiseau", "aigle", 2, false);
        Animal a4 = new Animal("reptile", "serpent", 1, false);
        Animal a5 = new Animal("mammifere", "ours", 5, true);
        Animal a6 = new Animal("mammifere", "loup", 6, true);

        zoo2.addAnimal(a1);
        zoo2.addAnimal(a2);
        zoo2.addAnimal(a3);
        zoo2.addAnimal(a4);
        zoo2.addAnimal(a5);
        zoo2.addAnimal(a6);
    }
}
