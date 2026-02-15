public class Chat extends Animal{

    public Chat(String nom, int age,  double poids) {
        super(nom, age, poids);
    }

    public String getType(){
        return "Chat";
    }

    public String faireDuBruit(){
        return "Miaou Miaou";
    }

    public String toString(){
        return  super.toString();
    }
}


