public class Jefe {
    private String nombre;
    private int vida;
    private int ataque;

    public Jefe(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public void setVida(int vida) { this.vida = vida; }
    public int getAtaque() { return ataque; }

    public void atacarEspecial() {
        // Lógica de ataque especial del jefe
    }
}