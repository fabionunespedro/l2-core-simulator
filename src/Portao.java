public class Portao implements Atacavel{
    private String nome;
    private int hp;

    public Portao(String nome, int hp) {
        this.nome = nome;
        this.hp = hp;
    }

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
