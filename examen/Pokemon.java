public class Pokemon {
    //attributs de la classe
    private String nom;
    private int hp;
    private int atk;

    //constructeur basique
    public Pokemon(String nom, int hp, int atk) {
        this.nom = nom;
        this.hp = hp;
        this.atk = atk;
    }

    //vérification que le pokemon a encore des hp
    public boolean isDead() {
        return this.hp <= 0;
    }

    //méthode pour l'attaque
    public void attaquer(Pokemon p) {
        System.out.println(this.nom + " attaque " + p.nom + " ! ");
        p.setHp(p.getHp() - this.atk);
    }

    //infos du pokemon
    @Override
    public String toString() {
        return nom + "(HP: " + (hp > 0 ? hp : 0) + ", ATK " + atk + ")";
    }

    // setters et getters 

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAtk() {
        return atk;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }

}
