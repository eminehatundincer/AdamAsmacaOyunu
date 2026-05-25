package com.mycompany.adamasmacaoyunu;

/**
 * Projedeki tüm sabit değerleri ve dosya yollarını tutan sınıf.
 * PDF madde 9 gereği dosya yolları sınıf değişkeni olarak tutulmuştur.
 * PDF madde 10 gereği değiştirilebilir kısım sadece TXT dosya yollarıdır.
 */
public class Sabitler {

    // Ana klasör yolları
    public static final String ANA_KLASOR = "C:\\P2Oyun\\";
    public static final String RESIM_KLASORU = ANA_KLASOR + "Resimler\\";
    public static final String TXT_KLASORU = ANA_KLASOR + "TXTDosyalar\\";

    // TXT dosyaları
    public static final String KELIMELER_DOSYASI = TXT_KLASORU + "kelimeler.txt";
    public static final String SIFRE_DOSYASI = TXT_KLASORU + "sifre.txt";
    public static final String LOG_DOSYASI = TXT_KLASORU + "log.txt";
    public static final String OYUNLAR_DOSYASI = TXT_KLASORU + "oyunlar.txt";

    // Oyun kuralları
    public static final int MAX_YANLIS = 11;        // 11 yanlış tahmin = oyun biter
    public static final int MAX_SIFRE_DENEME = 3;   // 3 hatalı şifre = program kapanır
    public static final int MIN_KELIME_UZUNLUK = 6; // Minimum kelime harf sayısı

    // Tarih-saat formatı (log ve oyunlar dosyası için)
    public static final String TARIH_FORMAT = "dd.MM.yyyy HH:mm:ss";
}