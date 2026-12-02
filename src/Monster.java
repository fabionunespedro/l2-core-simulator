public class Monster extends Creature {
    private int dano;

    public Monster(String nome, int hp, int dano) {
        super(nome, hp);
        this.dano = dano;
    }

    public void atacar(Creature alvo) {
        alvo.receberDano(dano);
    }

    public int getDano() {
        return  dano;
    }
}
