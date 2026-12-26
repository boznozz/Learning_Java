/*
public class Animal {
    String family;
    String name;
    int age;
    boolean isMammal;
    public Animal(){}
    // Constructeur paramétré
    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }
    @Override
    public String toString() {
        return "Animal [Famille=" + family + ", Nom=" + name + ", Âge=" + age + ", Mammifère=" + isMammal + "]";
    }

}
*/

public class Animal {
    String family;
    String name;
    int age;
    boolean isMammal;

    //Constr parametree
    public Animal(String f, String n, int a,boolean mml){
        this.family = f;
        this.name = n;
        this.age = a;
        this.isMammal = mml;
    }

    @Override
    public String toString() {
        return "Animal [Familty = " + family + ", Name = " + name + ", Age = " + age + ", isMammal = " + isMammal+ "]";
    }
}
