public abstract class Animal {
     protected String nom ;
     protected int age;
     protected double poids;

    /**
     *
     * @param nom : nom  de l'animal
     * @param age : l'age de l'animal
     * @param poids : le poids de l'animal
     */
     public Animal (String nom, int age, double poids) {
         this.nom = nom;
         this.age=age;
         this.poids =poids;
     }

    /**
     * Getters et  Setters
     */

    public String getNom() {
         return  nom;
     }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getAge() {
         return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getPoids() {
        return poids;

    }

    /**
     * Méthodes abstraites de la classe animal
     */
    public abstract String  getType() ;

    public abstract String faireDuBruit();

    /**
     * La toStrin() de la classe Animal
     * @return les attributs de l'objet
     */

    public String toString() {
        return  "Nom de l'animal : " + nom +
                 "\n L'age de l'animal:" +age+ "ans" +
                 "\n Le poids de l'animal :" +poids ;

    }

}
