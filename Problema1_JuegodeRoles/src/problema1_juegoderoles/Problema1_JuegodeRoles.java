package problema1_juegoderoles;

public class Problema1_JuegodeRoles {
    public static void main(String[] args) {
        Problema1_Personaje jugador1 = new Problema1_Guerrero("Arthur");
        Problema1_Personaje jugador2 = new Problema1_Mago("Merlin");
        
        jugador1.getInventario().equiparArma(new Problema1_Arma("Espada", 15));
        jugador2.getGestorEstados().agregarEstado(new Problema1_EstadoEnvenenado());

        jugador1.atacar(jugador2);
        jugador2.usarHabilidadEspecial(jugador1);
    }
}