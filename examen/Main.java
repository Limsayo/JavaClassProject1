public class Main {
    public static void main(String[] args) {
        // 1. Instanciation des Pokémon (selon l'exemple du scénario)
        Pokemon salameche = new PokemonFeu("Salamèche", 100, 20);
        Pokemon carapuce = new PokemonEau("Carapuce", 100, 20);

        System.out.println("--- DÉBUT DU COMBAT ---");
        System.out.println(salameche);
        System.out.println(carapuce);
        System.out.println("-----------------------");

        // 2. Boucle de combat (Simuler le combat jusqu'au KO)
        int tour = 1;
        while (!salameche.isDead() && !carapuce.isDead()) {
            System.out.println("\nTour " + tour + " :");

            // Salamèche attaque en premier
            salameche.attaquer(carapuce);
            
            // On vérifie si Carapuce est toujours debout avant qu'il ne contre-attaque
            if (!carapuce.isDead()) {
                carapuce.attaquer(salameche);
            }

            // Affichage de l'état après chaque tour
            System.out.println("État : " + salameche + " | " + carapuce);
            tour++;
        }

        // 3. Déterminer le vainqueur
        System.out.println("\n--- RÉSULTAT FINAL ---");
        if (salameche.isDead()) {
            System.out.println("Le vainqueur est : " + carapuce.getNom() + " !");
        } else {
            System.out.println("Le vainqueur est : " + salameche.getNom() + " !");
        }
    }
}