public class Monster extends Creature {
    private int dano;

    public Monster(String nome, int hp, int dano) {
        super(nome, hp);
        this.dano = dano;
    }

    @Override
    void atacar(Creature creature) {
        creature.receberDano(dano);
    }

    public int getDano() {
        return  dano;
    }
}
