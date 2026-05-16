package Business.PathOS;

public class PercorsoWindowsFactory implements PercorsoAbstractFactory {


    @Override
    public String indirizzo(String[] cartelle)
    {
        String percorso = cartelle[0];
        for (int i=1; i<cartelle.length; i++)
        {
            percorso = "\\" +percorso+"\\"+cartelle[i]+"\\";
        }
        return System.getProperty("user.home") + percorso;
    }
}
