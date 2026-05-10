package com.bank.app.service;

import com.bank.app.people.Musteri;
import com.bank.app.accounts.BankaHesabi;
import com.bank.app.cards.KrediKarti;

//İş mantığını gerçekleştiren servis sınıfı
public class BankaService {
	// Müşterinin tüm bilgilerini, hesaplarını ve kartlarını ekrana yazdıran yardımcı metot
    public void musteriOzetiGoster(Musteri musteri) {
        System.out.println("\n ******** MÜŞTERİ ÖZETİ ********");
        System.out.println(musteri.toString());
        
        System.out.println("\n*** Banka Hesapları ***");
        if (musteri.getHesaplar().isEmpty()) {
            System.out.println("Kayıtlı banka hesabı bulunmamaktadır.");
        } else {
            for (BankaHesabi hesap : musteri.getHesaplar()) {
                System.out.println("- " + hesap.toString());
            }
        }
        
        System.out.println("\n*** Kredi Kartları ***");
        if (musteri.getKrediKartlari().isEmpty()) {
            System.out.println("Kayıtlı kredi kartı bulunmamaktadır.");
        } else {
            for (KrediKarti kart : musteri.getKrediKartlari()) {
                System.out.println("- " + kart.toString());
            }
        }
    }
}
