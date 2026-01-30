public class PokemonFeu extends Pokemon {

    public PokemonFeu(String nom, int hp, int atk) {
        super(nom, hp, atk);
    }

    // Calcul des dégats + nouveau hp après attaque
    @Override
    public void attaquer(Pokemon p) {
        double mult = 1.0; // Multiplicateur par défaut

        // Logique d'efficacité selon le type de la cible
        if (p instanceof PokemonPlante) {
            mult = 2.0;
            System.out.println("C'est super efficace !");
        } else if (p instanceof PokemonEau) {
            mult = 0.5;
            System.out.println("Ce n'est pas très efficace...");
        } else if (p instanceof PokemonPlante) {
            mult = 1;
            System.out.println("Ca n'a pas beaucoup d'effet");
        }

        int degats = (int) (this.getAtk() * mult);
        int newHp = p.getHp() - degats; // calcul des hp
        p.setHp(newHp); // Réduction des points de vie

        System.out.println(this.getNom() + " inflige " + degats + " dégâts à " + p.getNom() + ".");
        System.out.println("Les Hp de " + p.getNom() + "Baissent à " + newHp);
    }

}