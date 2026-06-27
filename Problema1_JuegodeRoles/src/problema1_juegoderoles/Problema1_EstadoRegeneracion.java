package problema1_juegoderoles;

public class Problema1_EstadoRegeneracion implements Problema1_IEstadoAlterado {
    private int turnos = 2;
    @Override
    public void aplicarEfecto(Problema1_Personaje p) {
        if (turnos > 0) {
            p.curar(10);
            System.out.println("+ " + p.getNombre() + " regenera 10 de vida.");
            turnos--;
        }
    }
    @Override public boolean haTerminado() { return turnos <= 0; }
}
