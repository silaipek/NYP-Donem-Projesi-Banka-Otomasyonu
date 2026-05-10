package com.bank.app.people;

import java.util.ArrayList;
import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;

//Müşteri sınıfı Kişi sınıfından miras alıyor.
public class Musteri extends Kisi {
	private String musteriNumarasi;
	
    // Hesapları ve kredi kartlarını saklamak için ArrayList oluşturuyoruz.
    private ArrayList<BankaHesabi> hesaplar;
    private ArrayList<KrediKarti> krediKartlari;

    // Kurucu Metot (Constructor)
    public Musteri(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        
        // Müşteri numarasını random number generator ile otomatik üretiyoruz.
        int randomNo = (int) (Math.random() * 900000) + 100000;
        this.musteriNumarasi = "MUS" + randomNo;
        
        this.hesaplar = new ArrayList<>();
        this.krediKartlari = new ArrayList<>();
    }

    // Müşterinin açmak istediği hesap türüne göre nesne oluşturup listeye ekler.
    public void hesapEkle(String hesapTuru) {
        if (hesapTuru.equalsIgnoreCase("Vadesiz")) { //Kullanıcının büyük-küçük harf fark etmeksizin "vadesiz" girişi yapabilmesi için equalsIgnoreCase kullanıldı.
            VadesizHesap yeniHesap = new VadesizHesap(0.0); // Başlangıç bakiyesi 0
            hesaplar.add(yeniHesap);
            System.out.println("Vadesiz hesap başarıyla eklendi.");
        } else if (hesapTuru.equalsIgnoreCase("Yatirim")) {
            YatirimHesabi yeniHesap = new YatirimHesabi(0.0); // Başlangıç bakiyesi 0
            hesaplar.add(yeniHesap);
            System.out.println("Yatırım hesabı başarıyla eklendi.");
        } else {
            System.out.println("Hatalı işlem! Lütfen 'Vadesiz' veya 'Yatirim' türlerinden birini seçiniz.");
        }
    }

    // KrediKarti sınıfından nesne oluşturup listeye ekler.
    public void krediKartiEkle(double limit) {
        KrediKarti yeniKart = new KrediKarti(limit, 0.0); // Başlangıç güncel borcu 0
        krediKartlari.add(yeniKart);
        System.out.println("Kredi kartı başarıyla eklendi. Limitiniz: " + limit);
    }

    // Hesap silme işlemi.
    public void hesapSil(BankaHesabi hesap) {
        if (hesap.getBakiye() > 0) {
            System.out.println("Lütfen öncelikle bakiyenizi başka bir hesaba aktarınız.");
        } else {
            hesaplar.remove(hesap);
            System.out.println("Hesap başarıyla silindi.");
        }
    }

    // Kredi kartı silme işlemi.
    public void krediKartiSil(KrediKarti kart) {
        if (kart.getGuncelBorc() == 0) {
            krediKartlari.remove(kart);
            System.out.println("Kredi kartı başarıyla silindi.");
        } else {
            System.out.println("Lütfen öncelikle borç ödemesi yapınız.");
        }
    }

    // Getter ve Setter Metotları
    public String getMusteriNumarasi() {
        return musteriNumarasi;
    }

    public void setMusteriNumarasi(String musteriNumarasi) {
        this.musteriNumarasi = musteriNumarasi;
    }

    public ArrayList<BankaHesabi> getHesaplar() {
        return hesaplar;
    }

    public void setHesaplar(ArrayList<BankaHesabi> hesaplar) {
        this.hesaplar = hesaplar;
    }

    public ArrayList<KrediKarti> getKrediKartlari() {
        return krediKartlari;
    }

    public void setKrediKartlari(ArrayList<KrediKarti> krediKartlari) {
        this.krediKartlari = krediKartlari;
    }
   
    public String toString() {
        return super.toString() + ", Müşteri Numarası: " + musteriNumarasi;
    }
}



