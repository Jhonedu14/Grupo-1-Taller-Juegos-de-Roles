package problema1_juegoderoles;

public class Problema1_Mago extends Problema1_Personaje {
    public Problema1_Mago(String nombre) { super(nombre); }
    
    @Override
    public void atacar(Problema1_Personaje enemigo) {
        int dano = 25 + (inventario.getArma() != null ? inventario.getArma().getBonoDano() : 0);
        System.out.printf("+️ %s lanza magia a %s\n", nombre, enemigo.getNombre());
        enemigo.defender(dano);
        subirNivel();
        procesarTurno();
    }

    @Override
    public void defender(int dano) {
        int defensa = 2 + (inventario.getArmadura() != null ? inventario.getArmadura().getBonoDefensa() : 0);
        int danoReducido = Math.max(0, dano - defensa);
        vida -= danoReducido;
        System.out.printf("- %s usa escudo mágico y recibe %d de daño.\n", nombre, danoReducido);
    }

    @Override
    public void usarHabilidadEspecial(Problema1_Personaje enemigo) {
        if (energia >= 25 && cooldown == 0) {
            energia -= 25; cooldown = 4;
            System.out.printf("!!! %s usa BOLA DE FUEGO !!!\n", nombre);
            enemigo.defender(60);
        }
    }
}