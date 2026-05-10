package com.bank.app.people;

import java.util.ArrayList;

//Kisi sınıfından miras alan BankaPersoneli sınıfı
public class BankaPersoneli extends Kisi{
	private String personelID;
    private ArrayList<Musteri> musteriler; // Personelin müşterilerini tutan liste

    // Constructor
    public BankaPersoneli(String ad, String soyad, String email, int telefonNumarasi) {
        // Üst sınıfın (Kisi) constructor'ını çağırıyoruz
        super(ad, soyad, email, telefonNumarasi);
        
        // Random number generator ile 1000 ile 9999 arasında rastgele ID ataması yapıyoruz.
        int randomId = (int) (Math.random() * 9000) + 1000; 
        this.personelID = "PER" + randomId;
        
        // Müşteri listesini başlatıyoruz
        this.musteriler = new ArrayList<>();
    }

    // Getter ve Setter metotları
    public String getPersonelID() {
        return personelID;
    }

    public void setPersonelID(String personelID) {
        this.personelID = personelID;
    }

    public ArrayList<Musteri> getMusteriler() {
        return musteriler;
    }

    public void setMusteriler(ArrayList<Musteri> musteriler) {
        this.musteriler = musteriler;
    }

    public String toString() {
        return super.toString() + ", Personel ID: " + personelID + ", Atanan Müşteri Sayısı: " + musteriler.size();
    }

}
