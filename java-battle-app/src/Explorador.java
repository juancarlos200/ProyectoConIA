public class Explorador {
    private String nombre;
    private int vida;
    private int ataque;

    public Explorador(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void explorar() {
        // Método para explorar el entorno
    }

    public void usarItem(Item item) {
        // Método para usar un objeto
    }

    public void descansar() {
        // Método para descansar y recuperar vida
    }
}