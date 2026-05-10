package com.bank.app.accounts;
//Vadesiz ve Yatırım hesaplarının ortak özelliklerini barındıran sınıf.
public class BankaHesabi {
	private String iban;
    private double bakiye;

    // Kurucu metot (Constructor)
    public BankaHesabi(double bakiye) {
        this.bakiye = bakiye;
        
        // Rastgele bir IBAN oluşturuyoruz
        long randomIban = (long) (Math.random() * 900000000000L) + 100000000000L;
        this.iban = "TR" + randomIban;
    }

    // Getter ve Setter metotları
    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public double getBakiye() {
        return bakiye;
    }

    public void setBakiye(double bakiye) {
        this.bakiye = bakiye;
    }

    public String toString() {
        return "IBAN: " + iban + ", Bakiye: " + bakiye + " TL";
    }

}
