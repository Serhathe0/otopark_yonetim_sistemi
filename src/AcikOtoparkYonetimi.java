public class AcikOtoparkYonetimi 
{
    private final int kapasite = 50;
    private int mevcut = 0;

    public void araciEkle() 
    {
        if (mevcut < kapasite) 
        {
            mevcut++;
            System.out.println("Araç eklendi. Mevcut: " + mevcut);
        } 
        else 
        {
            System.out.println("Açık otoparkta yer kalmadı!");
        }
    }

    public void araciCikar() 
    {
        if (mevcut > 0) 
        {
            mevcut--;
            System.out.println("Araç çıkarıldı. Mevcut: " + mevcut);
        } 
        else 
        {
            System.out.println("Çıkarılacak araç yok.");
        }
    }

    public int kalanYerSayisi() 
    {
        return kapasite - mevcut;
    }

    public int getMevcut() 
    {
        return mevcut;
    }

    public int getKapasite() 
    {
        return kapasite;
    }
}
