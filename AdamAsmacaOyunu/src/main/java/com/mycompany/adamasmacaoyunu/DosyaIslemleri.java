package com.mycompany.adamasmacaoyunu;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Tüm dosya okuma/yazma işlemlerini yöneten yardımcı sınıf.
 * Hiçbir UI bileşeni içermez; sadece dosya I/O yapar.
 */
public class DosyaIslemleri {

    /**
     * Program ilk açıldığında çağrılır.
     * C:\P2Oyun klasörleri yoksa oluşturur, TXT dosyalarını yoksa boş olarak yaratır.
     * Böylece hocanın bilgisayarında klasör yoksa hata almaz.
     */
    public static void klasorVeDosyalariHazirla() {
        // Klasörleri oluştur (varsa zaten dokunmaz)
        new File(Sabitler.ANA_KLASOR).mkdirs();
        new File(Sabitler.RESIM_KLASORU).mkdirs();
        new File(Sabitler.TXT_KLASORU).mkdirs();

        // TXT dosyalarını yoksa oluştur (kelimeler hariç - onu kullanıcı doldurur)
        bosDosyaOlustur(Sabitler.SIFRE_DOSYASI);
        bosDosyaOlustur(Sabitler.LOG_DOSYASI);
        bosDosyaOlustur(Sabitler.OYUNLAR_DOSYASI);
    }

    /**
     * Belirtilen yolda dosya yoksa boş bir tane oluşturur.
     */
    private static void bosDosyaOlustur(String yol) {
        File f = new File(yol);
        if (!f.exists()) {
            try {
                f.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // ============== KELIMELER ==============

    /**
     * kelimeler.txt'i okur ve içindeki tüm kelimeleri liste olarak döndürür.
     * Boş satırları ve 6 harften kısa kelimeleri atlar.
     */
    public static List<String> kelimeleriOku() {
        List<String> kelimeler = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(Sabitler.KELIMELER_DOSYASI))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                satir = satir.trim();  // baştaki/sondaki boşlukları temizle
                if (satir.length() >= Sabitler.MIN_KELIME_UZUNLUK) {
                    kelimeler.add(satir.toLowerCase());  // hepsini küçük harfe çevir
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return kelimeler;
    }

    // ============== SIFRE ==============

    /**
     * Şifre dosyası boş mu? (boşsa ilk kez kullanılıyor demektir)
     */
    public static boolean sifreVarMi() {
        try (BufferedReader br = new BufferedReader(new FileReader(Sabitler.SIFRE_DOSYASI))) {
            String satir = br.readLine();
            return satir != null && !satir.trim().isEmpty();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * sifre.txt'teki şifreyi okur.
     */
    public static String sifreyiOku() {
        try (BufferedReader br = new BufferedReader(new FileReader(Sabitler.SIFRE_DOSYASI))) {
            String satir = br.readLine();
            return satir != null ? satir.trim() : "";
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    /**
     * Yeni şifreyi sifre.txt'e yazar (üzerine yazar, eskisini siler).
     */
    public static void sifreyiKaydet(String sifre) {
        try (FileWriter fw = new FileWriter(Sabitler.SIFRE_DOSYASI, false)) {
            fw.write(sifre);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ============== LOG ==============

    /**
     * log.txt'e bir kayıt ekler. Format: "dd.MM.yyyy HH:mm:ss | etiket"
     * Append modu: eski kayıtları silmez, alta ekler.
     */
    public static void logYaz(String etiket) {
        String tarih = LocalDateTime.now().format(DateTimeFormatter.ofPattern(Sabitler.TARIH_FORMAT));
        try (FileWriter fw = new FileWriter(Sabitler.LOG_DOSYASI, true)) {
            fw.write(tarih + " | " + etiket + System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * log.txt'teki tüm satırları okur.
     */
    public static List<String> loglariOku() {
        return tumSatirlariOku(Sabitler.LOG_DOSYASI);
    }

    // ============== OYUNLAR ==============

    /**
     * Bir oyun sonucu kaydeder.
     * Format: "dd.MM.yyyy HH:mm:ss | süre(sn) | KAZANDI/KAYBETTI | kelime"
     */
    public static void oyunKaydet(int sureSaniye, boolean kazandi, String kelime) {
        String tarih = LocalDateTime.now().format(DateTimeFormatter.ofPattern(Sabitler.TARIH_FORMAT));
        String sonuc = kazandi ? "KAZANDI" : "KAYBETTI";
        try (FileWriter fw = new FileWriter(Sabitler.OYUNLAR_DOSYASI, true)) {
            fw.write(tarih + " | " + sureSaniye + " | " + sonuc + " | " + kelime + System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * oyunlar.txt'teki tüm satırları okur.
     */
    public static List<String> oyunlariOku() {
        return tumSatirlariOku(Sabitler.OYUNLAR_DOSYASI);
    }

    // ============== TEMIZLEME ==============

    /**
     * Belirtilen dosyanın içeriğini tamamen siler (boş bırakır).
     * Eski Skorlar ve Loglar sekmelerindeki "Temizle" butonu için kullanılacak.
     */
    public static void dosyayiTemizle(String yol) {
        try (FileWriter fw = new FileWriter(yol, false)) {
            fw.write("");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ============== YARDIMCI ==============

    /**
     * Verilen dosyanın tüm satırlarını liste olarak döndürür.
     */
    private static List<String> tumSatirlariOku(String yol) {
        List<String> satirlar = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(yol))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                if (!satir.trim().isEmpty()) {
                    satirlar.add(satir);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return satirlar;
    }
}