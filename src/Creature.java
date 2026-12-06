abstract class Creature implements Atacavel {
    private String nome;
    private int hp;

    public Creature(String nome, int hp) {
        this.nome = nome;
        this.hp = hp;
    }

    abstract void atacar(Atacavel atacavel);

    @Override
    public void receberDano(int dano) {
        hp -= dano;
        if (hp < 0) {
            hp = 0;
        }
    }

    @Override
    public boolean estaMorto() {
        return hp <= 0;
    }

    public String getNome() {
        return nome;
    }

    public int getHp() {
        return hp;
    }
}
