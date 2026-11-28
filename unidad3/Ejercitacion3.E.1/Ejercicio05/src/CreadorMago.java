public class CreadorMago extends CreadorPersonaje {
    public Personaje crear() {
        return new Personaje("Mago", 80, 35, 8, "Bastón");
    }
}
