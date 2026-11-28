public class CreadorDrone extends CreadorEnemigo {
    public Enemigo crear() {
        return new Enemigo("Drone", 70, 15, 9, "Vigilancia aérea");
    }
}
