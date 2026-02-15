import java.util.List;
import java.util.ArrayList;

public class Refuge {
    private String nomRefuge;
    private List<Animal> animaux;

    public Refuge(String nomRefuge) {
        this.nomRefuge = nomRefuge;
        this.animaux = new ArrayList<>();
    }

    // Ajouter un animal
    public void ajouterAnimal(Animal animal) {
        animaux.add(animal);
        System.out.println(animal.getNom() + " a été ajouté au refuge.");
    }

    // Afficher tous les animaux
    public void afficherAnimaux() {
        if (animaux.isEmpty()) {
            System.out.println("Le refuge est vide.");
            return;
        }
        System.out.println("=== Animaux du refuge " + nomRefuge + " ===");
        for (Animal animal : animaux) {
            System.out.println(animal.toString());
            System.out.println("Type : " + animal.getType());
            System.out.println("---");
        }
    }

    // Chercher un animal par nom
    public Animal chercherParNom(String nom) {
        for (Animal animal : animaux) {
            if (animal.getNom().equalsIgnoreCase(nom)) {
                return animal;
            }
        }
        return null;
    }

    // Faire parler tous les animaux (polymorphisme)
    public void faireParleTout() {
        for (Animal animal : animaux) {
            System.out.println(animal.getNom() + " fait : " + animal.faireDuBruit());
        }
    }

    // Nombre d'animaux dans le refuge
    public int getNombreAnimaux() {
        return animaux.size();
    }
}