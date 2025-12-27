public class KapaliOtoparkYonetimi {
    private static KapaliOtoparkYonetimi nesne;
    private final int kapasite = 100;
    private int mevcut = 0;

    private KapaliOtoparkYonetimi() 
    {
    }

    //kontrol amaçlı null olmasın diye yazdım
    public static synchronized KapaliOtoparkYonetimi getInstance() 
    {
        if (nesne == null) {
            nesne = new KapaliOtoparkYonetimi();
        }
        return nesne;
    }

    public void araciEkle() 
    {
        if (mevcut < kapasite) 
        {
            mevcut++;
            System.out.println("Araç eklendi. Mevcut: " + mevcut);
        } 
        else 
        {
            System.out.println("Yer kalmadı!");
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
