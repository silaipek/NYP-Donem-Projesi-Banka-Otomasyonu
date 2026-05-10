package com.bank.app.accounts;
import com.bank.app.cards.KrediKarti;

//BankaHesabi sınıfından miras alan VadesizHesap sınıfı
public class VadesizHesap extends BankaHesabi {
	private String hesapTuru;

    // Kurucu metot
    public VadesizHesap(double bakiye) {
        super(bakiye); // Üst sınıfın kurucusuna bakiyeyi gönderiyoruz
        this.hesapTuru = "Vadesiz Hesap";
    }

    // Para transferi metodu
    public void paraTransferi(BankaHesabi aliciHesap, BankaHesabi gonderenHesap, double miktar) {
        // Gönderen hesabın bakiyesinden bu miktar düşülmeli, alıcı hesabın bakiyesine bu miktar eklenmelidir.
        if (gonderenHesap.getBakiye() >= miktar) {
            gonderenHesap.setBakiye(gonderenHesap.getBakiye() - miktar);
            aliciHesap.setBakiye(aliciHesap.getBakiye() + miktar);
            System.out.println("Transfer başarılı. Gönderilen miktar: " + miktar + " TL");
        } else {
            System.out.println("Yetersiz bakiye! Transfer gerçekleştirilemedi.");
        }
    }

    // Kredi kartı borç ödeme metodu
    public void krediKartiBorcOdeme(KrediKarti kart, double miktar) {
        // Hesabın bakiyesinden bu miktar düşülmeli, kredi kartının guncelBorc değeri de miktar kadar azaltılmalı.
        if (this.getBakiye() >= miktar) {
            this.setBakiye(this.getBakiye() - miktar);
            kart.setGuncelBorc(kart.getGuncelBorc() - miktar);
            System.out.println("Borç başarıyla ödendi. Ödenen tutar: " + miktar + " TL");
        } else {
            System.out.println("Yetersiz bakiye! Ödeme gerçekleştirilemedi.");
        }
    }

    // Getter ve Setter metotları
    public String getHesapTuru() {
        return hesapTuru;
    }

    public void setHesapTuru(String hesapTuru) {
        this.hesapTuru = hesapTuru;
    }

    public String toString() {
        return super.toString() + ", Hesap Türü: " + hesapTuru;
    }
}

