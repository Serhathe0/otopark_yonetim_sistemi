public class Musteri 
{
    private String ad;
    private String soyad;
    private String plaka;
    private String abonelik;
    private String adres;
    private String tel;
    private String mail;

    private Musteri(MusteriBuilder m)
    {
        this.ad = m.ad;
        this.soyad = m.soyad;
        this.plaka = m.plaka;
        this.abonelik = m.abonelik;
        this.adres = m.adres;
        this.tel = m.tel;
        this.mail = m.mail;
    }

    
    public String getAd() 
    { return ad; }
    public String getSoyad() 
    { return soyad; }
    public String getPlaka() 
    { return plaka; }
    public String getAbonelik() 
    { return abonelik; }
    public String getAdres() 
    { return adres; }
    public String getTel() 
    { return tel; }
    public String getMail() 
    { return mail; }

    
    @Override
    public String toString() 
    {
        return "Musteri{" +
                "ad='" + ad + '\'' +
                ", soyad='" + soyad + '\'' +
                ", plaka='" + plaka + '\'' +
                ", abonelik='" + abonelik + '\'' +
                ", adres='" + adres + '\'' +
                ", tel='" + tel + '\'' +
                ", mail='" + mail + '\'' +
                '}';
    }

    
    public static class MusteriBuilder 
    {
        private String ad;
        private String soyad;
        private String plaka;
        private String abonelik;
        private String adres;
        private String tel;
        private String mail;

        public MusteriBuilder(String ad, String soyad, String plaka, String abonelik)
        {
            this.ad = ad;
            this.soyad = soyad;
            this.plaka = plaka;
            this.abonelik = abonelik;
        }

        public MusteriBuilder adres(String a)
        {
            this.adres = a;
            return this;
        }

        public MusteriBuilder tel(String t)
        {
            this.tel = t;
            return this;
        }

        public MusteriBuilder mail(String m)
        {
            this.mail = m;
            return this;
        }

        public Musteri build()
        {
            return new Musteri(this);
        }
    }
}
