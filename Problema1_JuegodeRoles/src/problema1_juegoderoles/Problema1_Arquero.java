package problema1_juegoderoles;

public class Problema1_Arquero extends Problema1_Personaje {
    public Problema1_Arquero(String nombre) { super(nombre); }
    
    @Override
    public void atacar(Problema1_Personaje enemigo) {
        int dano = 20 + (inventario.getArma() != null ? inventario.getArma().getBonoDano() : 0);
        System.out.printf("+️ %s dispara a %s\n", nombre, enemigo.getNombre());
        enemigo.defender(dano);
        subirNivel();
        procesarTurno();
    }

    @Override
    public void defender(int dano) {
        int defensa = 5 + (inventario.getArmadura() != null ? inventario.getArmadura().getBonoDefensa() : 0);
        int danoReducido = Math.max(0, dano - defensa);
        vida -= danoReducido;
        System.out.printf("- %s esquiva parcialmente y recibe %d de daño.\n", nombre, danoReducido);
    }

    @Override
    public void usarHabilidadEspecial(Problema1_Personaje enemigo) {
        if (energia >= 15 && cooldown == 0) {
            energia -= 15; cooldown = 2;
            System.out.printf("!!! %s usa FLECHA PERFORANTE !!!\n", nombre);
            enemigo.defender(40);
        }
    }
}