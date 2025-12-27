public class Main {
    public static void main(String[] args) {
        
        Abonelik abonelik = AbonelikFactory.uret("binek");

        
        Musteri musteri = new Musteri.MusteriBuilder("Ali", "Yılmaz", "34ABC34", "aylık")
                .adres("İstanbul")
                .tel("0555 123 4567")
                .mail("ali@gmail.com")
                .build();

        
        KapaliOtoparkYonetimi kapali = KapaliOtoparkYonetimi.getInstance();
        kapali.araciEkle();
        System.out.println("Kapalı otoparkta kalan yer: " + kapali.kalanYerSayisi());

        
        AcikOtoparkYonetimi acik = new AcikOtoparkYonetimi();
        acik.araciEkle();
        System.out.println("Açık otoparkta kalan yer: " + acik.kalanYerSayisi());

        
        System.out.println(musteri.getAd() + " " + musteri.getSoyad() +
                " için " + abonelik.getTip() + " abonelik: " + abonelik.aylik() + " TL");

        // Test için ekledim Kullanıma göre modül ekleyeceğim hocam
        for (int i = 0; i < 101; i++) {
            kapali.araciEkle(); 
        }
    }
}
