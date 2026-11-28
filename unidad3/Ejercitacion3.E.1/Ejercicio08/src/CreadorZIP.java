public class CreadorZIP extends CreadorCompresor {
    public Compresor crear() { return new CompresorZIP(); }
}
