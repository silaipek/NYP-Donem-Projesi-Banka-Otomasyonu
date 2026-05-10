package com.bank.app.cards;

//Müşterilerin sahip olabileceği kredi kartı sınıfı
public class KrediKarti {
	private String kartNumarasi;
    private double limit;
    private double guncelBorc;
    private double kullanilabilirLimit;

    // Kurucu metot (Constructor)
    public KrediKarti(double limit, double guncelBorc) {
        this.limit = limit;
        this.guncelBorc = guncelBorc;
        this.kullanilabilirLimit = limit - guncelBorc; // Kullanılabilir limit hesaplanıyor
        
        // 16 haneli rastgele bir kart numarası oluşturuyoruz
        long randomKartNo = (long) (Math.random() * 9000000000000000L) + 1000000000000000L;
        this.kartNumarasi = String.valueOf(randomKartNo);
    }

    // Getter ve Setter metotları
    public String getKartNumarasi() {
        return kartNumarasi;
    }

    public void setKartNumarasi(String kartNumarasi) {
        this.kartNumarasi = kartNumarasi;
    }

    public double getLimit() {
        return limit;
    }

    public void setLimit(double limit) {
        this.limit = limit;
        
        // Limit değişirse kullanılabilir limit de güncellenmeli
        this.kullanilabilirLimit = this.limit - this.guncelBorc; 
    }

    public double getGuncelBorc() {
        return guncelBorc;
    }

    public void setGuncelBorc(double guncelBorc) {
        this.guncelBorc = guncelBorc;
        
        // Borç değişirse kullanılabilir limit de güncellenmeli
        this.kullanilabilirLimit = this.limit - this.guncelBorc;
    }

    public double getKullanilabilirLimit() {
        return kullanilabilirLimit;
    }

    public void setKullanilabilirLimit(double kullanilabilirLimit) {
        this.kullanilabilirLimit = kullanilabilirLimit;
    }

    public String toString() {
        return "Kart Numarası: " + kartNumarasi + ", Limit: " + limit + " TL, Güncel Borç: " + guncelBorc + " TL, Kullanılabilir Limit: " + kullanilabilirLimit + " TL";
    }
}

