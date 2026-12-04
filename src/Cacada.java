public class Cacada {
    public void executar(Player player) {
        Monster goblin = new Monster("Goblin", 250, 20);
        Monster orc = new Monster("Orc", 180, 30);
        Monster lobo = new Monster("Lobo", 90, 8);

        Monster[] monsters = {goblin, orc, lobo};

        int contadorDerrotados = 0;
        int limiteDeTurnos = 20;
        int turnosDaCacada = 0;
        if (player.getArmaEquipada().getDano() <= 0) {
            System.out.println("Dano inválido");
        } else {
            for (int i = 0; i < monsters.length && limiteDeTurnos > turnosDaCacada && !player.estaMorto(); i++) {
                while (!monsters[i].estaMorto() && turnosDaCacada < limiteDeTurnos) {
                    turnosDaCacada++;
                    if (errouGolpe(turnosDaCacada)) {
                        System.out.println("Turno " + turnosDaCacada + ": " + player.getNome() + " errou o golpe!");
                    } else {
                        player.atacar(monsters[i]);
                        System.out.println("Turno " + turnosDaCacada + ": " + monsters[i].getNome() + " recebeu " + player.getArmaEquipada().getDano() + " de dano (HP restante: " + monsters[i].getHp() + ")");
                    }

                    if (!monsters[i].estaMorto()) {
                        int hpPersonagem = player.getHp();
                        monsters[i].atacar(player);
                        System.out.println(monsters[i].getNome() + " atacou " + player.getNome() + ": " + (hpPersonagem - player.getHp()) + " de dano (HP da " + player.getNome() + ": " + player.getHp());
                    }

                    if (player.estaMorto()){
                        System.out.println(player.getNome() + " foi derrotada!");
                        break;
                    }
                }
                if (monsters[i].estaMorto()) {
                    contadorDerrotados++;
                    System.out.println(monsters[i].getNome() + " derrotado no turno " + turnosDaCacada);
                } else {
                    System.out.println(monsters[i].getNome() + " fugiu!");
                }

            }
            System.out.println(contadorDerrotados + "/" + monsters.length + " monstros derrotados em " + turnosDaCacada + " turnos!");
        }
    }

    private boolean errouGolpe(int turnoPorCombate) {
        return turnoPorCombate % 3 == 0;
    }

}
