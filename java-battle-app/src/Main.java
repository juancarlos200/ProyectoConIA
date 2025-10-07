public class Main {
    public static void main(String[] args) {
        // Ejemplo de creación de objetos y uso de clases
        Jugador jugador = new Jugador("Carlos", 100, 20);
        Enemigo enemigo = new Enemigo("Goblin", 50, 10);
        Jefe jefe = new Jefe("Dragón", 200, 30);
        Guerrero guerrero = new Guerrero("Leon", 120, 25);
        Explorador explorador = new Explorador("Ana", 90, 15);
        Item pocion = new Item("Poción de Vida", 0, 1);
        Batalla batalla = new Batalla(jugador, enemigo);
        VistaBatalla vista = new VistaBatalla();

        Controlador controlador = new Controlador();
        // Aquí puedes agregar lógica para probar los métodos
        vista.mostrarMensaje("¡Bienvenido al juego de batalla!");
        vista.mostrarEstado(batalla);
    }
}