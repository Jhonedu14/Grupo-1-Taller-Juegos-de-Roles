package problema1_juegoderoles;

public abstract class Problema1_Personaje implements Problema1_IAtacante, Problema1_IDefensor {
    protected String nombre;
    protected int vida;
    protected int experiencia;
    protected int energia;
    protected int cooldown;
    
    protected Problema1_Inventario inventario;
    protected Problema1_GestorEstados gestorEstados;

    public Problema1_Personaje(String nombre) {
        this.nombre = nombre;
        this.vida = 100;
        this.experiencia = 0;
        this.energia = 50;
        this.cooldown = 0;
        this.inventario = new Problema1_Inventario();
        this.gestorEstados = new Problema1_GestorEstados();
    }

    public Problema1_Inventario getInventario() { return inventario; }
    public Problema1_GestorEstados getGestorEstados() { return gestorEstados; }

    @Override
    public void recibirDanoDirecto(int dano) { this.vida -= dano; }
    @Override
    public void curar(int cantidad) { this.vida += cantidad; }
    
    public void procesarTurno() { 
        if(cooldown > 0) cooldown--; 
        energia += 10;
        gestorEstados.procesarEstados(this);
    }
    
    public void subirNivel() {
        experiencia += 15;
        if (experiencia >= 50) {
            vida += 20;
            experiencia = 0;
            System.out.printf("%s ha subido de nivel!\n", nombre);
        }
    }
    
    public boolean estaVivo(){ return vida > 0; }
    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
}