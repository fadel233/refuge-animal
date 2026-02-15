public class Oiseau extends Animal {

    public Oiseau (String nom, int age, double poids) {
        super(nom, age, poids);
    }

    public String getType(){
        return "Oiseau";
    }

    public String faireDuBruit(){
        return "Cui Cui";
    }

    public String toString(){
        return super.toString();
    }
}
