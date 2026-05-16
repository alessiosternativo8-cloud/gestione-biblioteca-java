package Business.PathOS;

public class PercorsoFactoryProvider {

    public PercorsoFactoryProvider() {
    }

    public static PercorsoAbstractFactory getFactory() {

        String OS = System.getProperty("os.name").toLowerCase();
        if (OS.contains("win"))
            return new PercorsoWindowsFactory();
        else if (OS.contains("mac"))
            return new PercorsoMacFactory();

        return null;
    }

}
