package sk.marexooo;

/** Co je zapnute a co nie. Vsetko sa uklada na disk. */
public final class Settings {
    public static volatile boolean showIp = false;
    public static volatile boolean showCoords = false;
    public static volatile boolean showFps = true;
    public static volatile boolean showParticles = true;
    public static volatile boolean showChunks = false;
    /** FreeLook je na DonutSMP zakazany, preto je len na ukazku a nic nerobi. */
    public static volatile boolean freeLook = false;

    private Settings() { }
}
