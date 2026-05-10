package com.bank.app.accounts;

//BankaHesabi sınıfından miras alan YatirimHesabi sınıfı
public class YatirimHesabi extends BankaHesabi {
	private String hesapTuru;

    // Kurucu metot
    public YatirimHesabi(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Yatırım Hesabı";
    }

    // Yatırım hesabına para ekleme metodu
    public void paraEkle(double miktar) {
        this.setBakiye(this.getBakiye() + miktar);
        System.out.println(miktar + " TL hesabınıza başarıyla eklendi. Güncel bakiye: " + this.getBakiye() + " TL");
    }

    // Yatırım hesabından para çekme metodu
    public void paraCek(double miktar) {
        if (this.getBakiye() >= miktar) {
            this.setBakiye(this.getBakiye() - miktar);
            System.out.println(miktar + " TL hesabınızdan çekildi. Güncel bakiye: " + this.getBakiye() + " TL");
        } else {
            System.out.println("Yetersiz bakiye! Çekim işlemi gerçekleştirilemedi.");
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
