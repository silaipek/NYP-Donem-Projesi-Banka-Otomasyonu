package com.bank.app.main;

// Paketteki sınıfları tek tek import ediyoruz
import com.bank.app.people.Musteri;
import com.bank.app.people.BankaPersoneli;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
import com.bank.app.service.BankaService;

public class Main {

    public static void main(String[] args) {

        // İşlemleri ekrana yazdırmak için servis sınıfının örneği oluşturuyoruz.
        BankaService service = new BankaService();

        System.out.println("== 1. MÜŞTERİ OLUŞTURMA ==");
        // Sisteme yeni müşteriler ekliyoruz.
        Musteri m1 = new Musteri("Sıla", "İpek", "sila@ogr.btu.edu.tr", 5551234);
        Musteri m2 = new Musteri("Sena", "Yıldız", "sena@ogr.btu.edu.tr", 5555678);
        System.out.println("Sisteme kayıt edilen müşteriler: " + m1.getAd() + " ve " + m2.getAd());

        System.out.println("\n== 2. PERSONEL OLUŞTURMA VE MÜŞTERİ ATAMASI ==");
        // Banka personeli oluşturulup müşteri listesine ekleme yapıyoruz.
        BankaPersoneli p1 = new BankaPersoneli("Asya", "Uçar", "asya@btu.edu.tr", 2223435);
        p1.getMusteriler().add(m1);
        p1.getMusteriler().add(m2);
        System.out.println("Banka personeli " + p1.getAd() + ", " + m1.getAd() + " ve " + m2.getAd()+" isimli müşteriden sorumlu olarak atanmıştır.");

        System.out.println("\n== 3. MÜŞTERİ ADINA HESAP AÇMA ==");
        // Müşteriler için vadesiz ve yatırım hesapları oluşturuluyor
        m1.hesapEkle("Vadesiz");
        m1.hesapEkle("Yatirim");
        m2.hesapEkle("Vadesiz");

        // Hesaplara özel metotların kullanılabilmesi için tür dönüşümü (casting) işlemi yapıyoruz.
        VadesizHesap m1Vadesiz = (VadesizHesap) m1.getHesaplar().get(0);
        YatirimHesabi m1Yatirim = (YatirimHesabi) m1.getHesaplar().get(1);
        VadesizHesap m2Hesap = (VadesizHesap) m2.getHesaplar().get(0);

        System.out.println("\n== 4. HESAPLARA BAŞLANGIÇ BAKİYESİ YÜKLEME ==");
        // Hesap bakiyeleri güncelleniyor
        m1Vadesiz.setBakiye(5000);
        System.out.println("Sıla isimli müşterinin vadesiz hesabına 5000 TL bakiye tanımlanmıştır.");
        m2Hesap.setBakiye(2000);
        System.out.println("Sena isimli müşterinin vadesiz hesabına 2000 TL bakiye tanımlanmıştır.");

        System.out.println("\n== 5. HESAPLAR ARASI PARA TRANSFERİ ==");
        // Sıla'nın hesabından Sena'nın hesabına transfer işlemi gerçekleştiriliyor.
        System.out.println("Sıla'nın vadesiz hesabından, Sena'nın hesabına 1000 TL transfer talebi:");
        m1Vadesiz.paraTransferi(m2Hesap, m1Vadesiz, 1000);

        System.out.println("\n== 6. YATIRIM HESABI İŞLEMLERİ (PARA EKLEME VE ÇEKME) ==");
        m1Yatirim.paraEkle(3000);
        m1Yatirim.paraCek(500);

        System.out.println("\n== 7. MÜŞTERİYE KREDİ KARTI TANIMLAMA ==");
        m1.krediKartiEkle(10000);
        KrediKarti kart = m1.getKrediKartlari().get(0);

        // Kredi kartında güncel borç oluşturuluyor
        kart.setGuncelBorc(2500);
        System.out.println("Kredi kartından harcama yapılmış olup güncel borç 2500 TL olarak yansıtılmıştır.");

        System.out.println("\n== 8. KREDİ KARTI BORCU ÖDEME İŞLEMİ ==");
        // Vadesiz hesaptaki bakiye ile kredi kartı borcu ödeniyor
        System.out.println("Vadesiz hesaptan 1000 TL kredi kartı borç ödemesi gerçekleştiriliyor:");
        m1Vadesiz.krediKartiBorcOdeme(kart, 1000);

        System.out.println("\n== 9. HESAP SİLME İŞLEMİ TESTİ ==");
        // Bakiye kontrolü yapan hesap silme metodunun testi
        System.out.println("Bakiyesi bulunan hesabın silinme denemesi:");
        m2.hesapSil(m2Hesap); // bakiye var -> silinmez uyarısı vermelidir

        System.out.println("\nHesap bakiyesi sıfırlandıktan sonra silinme denemesi:");
        m2Hesap.setBakiye(0);
        m2.hesapSil(m2Hesap); // bakiye 0 olduğu için silinmelidir

        System.out.println("\n\n====== SİSTEM DURUMU VE MÜŞTERİ ÖZETLERİ ======");
        // Tüm işlemler sonrasında müşterilerin güncel durumları ekrana yazdırılıyor
        service.musteriOzetiGoster(m1);
        service.musteriOzetiGoster(m2);
        
        System.out.println("\n== Personel Bilgisi ==");
        System.out.println(p1.toString());
    }
}