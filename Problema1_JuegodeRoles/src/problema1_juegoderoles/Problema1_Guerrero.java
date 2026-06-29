package problema1_juegoderoles;

public class Problema1_Guerrero extends Problema1_Personaje {
    public Problema1_Guerrero(String nombre) { super(nombre); }
    
    @Override
    public void atacar(Problema1_Personaje enemigo) {
        int dano = 30 + (inventario.getArma() != null ? inventario.getArma().getBonoDano() : 0);
        System.out.printf("+️ %s ataca a %s\n", nombre, enemigo.getNombre());
        enemigo.defender(dano);
        subirNivel();
        procesarTurno();
    }

    @Override
    public void defender(int dano) {
        int defensa = 10 + (inventario.getArmadura() != null ? inventario.getArmadura().getBonoDefensa() : 0);
        int danoReducido = Math.max(0, dano - defensa);
        vida -= danoReducido;
        System.out.printf("- %s recibe %d de daño.\n", nombre, danoReducido);
    }

    @Override
    public void usarHabilidadEspecial(Problema1_Personaje enemigo) {
        if (energia >= 20 && cooldown == 0) {
            energia -= 20; cooldown = 3;
            System.out.printf("!!! %s usa GOLPE DEMOLEDOR !!!\n", nombre);
            enemigo.defender(50);
        }
    }
}