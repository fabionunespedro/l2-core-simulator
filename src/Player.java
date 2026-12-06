public class Player extends Creature{
    private int nivel;
    private int hpMaximo;
    private Arma armaEquipada;
    private int defesa;

    public Player(String nome, int nivel, int hpMaximo, int hp, Arma armaEquipada, int defesa) {
        super(nome, hp);
        this.nivel = nivel;
        this.hpMaximo = hpMaximo;
        this.armaEquipada = armaEquipada;
        this.defesa = defesa;
    }

    @Override
    public void receberDano(int dano) {
        int calculo = dano - defesa;
        int danoReduzido = calculo < 0 ? 0 : calculo;
        super.receberDano(danoReduzido);
    }

    public int calcularPorcentagem() {
        int porcentagem = (int) ((double) this.getHp() / hpMaximo * 100);
        if (porcentagem == 0 && this.getHp() > 0) {
            return 1;
        }
        return porcentagem;
    }

    public String definirEstado() {
        if (calcularPorcentagem() >= 70) {
            return "Saudavel";
        } else if (calcularPorcentagem() >= 30) {
            return "Ferido";
        } else if (calcularPorcentagem() >= 1) {
            return "Critico";
        } else {
            return "Morto";
        }
    }

    @Override
    void atacar(Atacavel atacavel) {
        atacavel.receberDano(armaEquipada.getDano());
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    public int getNivel() {
        return nivel;
    }

    public int getHpMaximo() {
        return hpMaximo;
    }

}
