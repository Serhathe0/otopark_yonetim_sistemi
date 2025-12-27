public class AbonelikFactory
{
    public static Abonelik uret(String tur) 
    {
        if (tur == null)
        {
            throw new IllegalArgumentException("Araç türü null olamaz.");
        }

        switch (tur.toLowerCase()) 
        {
            case "binek":
                return new Binek();
            case "buyuk":
                return new BuyukArac();
            default:
                throw new IllegalArgumentException("Bilinmeyen araç tipi: " + tur);
        }
    }
}
