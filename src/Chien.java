public class Chien extends Animal {

    public Chien (String nom,  int age, double poids) {

        super(nom,age,poids);
    }

    public String getType() {
        return "Chien";
    }

    public String faireDuBruit(){
        return "Wouf Wouf ";
    }

    public String toString() {
        return  super.toString();
    }
}
