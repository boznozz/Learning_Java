public class Zoo {
    String name;
    String city;
    int nbrCages;
    Animal[] Tanmx = new Animal[5];
    int nbrAnmxT = 0;

    public Zoo(String n, String c, int nbrC) {
        this.name = n;
        this.city = c;
        this.nbrCages = nbrC;
    }

    public void displayZoo() {
        System.out.println("Name: " + name);
        System.out.println("City: " + city);
    }

    @Override
    public String toString() {
        return "Zoo [Name:" + name + " City:" + city + " nombre de cages : " + nbrCages + "]";
    }

    public boolean addAnimal(Animal a) {
        if (nbrAnmxT < Tanmx.length) {
            Tanmx[nbrAnmxT] = a;
            nbrAnmxT++;
            return true;
        } else {
            System.out.println("Le zoo est plein !");
            return false;
        }
    }
}