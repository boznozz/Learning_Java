/*
public class Zoo {
    Animal[] animals = new Animal[25]; // max 25 animaux
    String name;
    String city;
    int nbrCages;
    public Zoo(){}
    // Constructeur paramétré
    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        this.nbrCages = nbrCages;
    }
    public void displayZoo() {
        System.out.println("Zoo : " + name + ", Ville : " + city + ", Cages : " + nbrCages);
    }
    @Override
    public String toString() {
        return "Zoo [Nom=" + name + ", Ville=" + city + ", Cages=" + nbrCages + "]";
    }
}
*/

public class Zoo{
    Animal[] TA = new Animal[25];
    String name;
    String city;
    int nbrCages;

    //Contructeur parametré
    public Zoo(String n, String c, int nbrC){
        this.name = n;
        this.city = c;
        this.nbrCages = nbrC;
    }

    public void displayZoo(){
        System.out.println("Name: " + name);
        System.out.println("City: " + city);
    }

    @Override
    public String toString() {
        return "Zoo [Name:" + name + " City:" + city + "nombre de cages : " +  nbrCages + "]";
    }
}