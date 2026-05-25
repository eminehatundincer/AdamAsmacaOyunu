# 🎮 Adam Asmaca Oyunu

> Süleyman Demirel Üniversitesi - Programlama Dilleri 2 Dersi 2025-2026 Bahar Dönemi Ödevi  
> Apache NetBeans IDE kullanılarak Java Swing ile geliştirilmiş klasik kelime tahmin oyunu.

---

## 📋 Proje Hakkında

Adam Asmaca; kullanıcının `kelimeler.txt` dosyasından rastgele seçilen bir kelimeyi, 11 yanlış tahmin hakkı içinde harf harf veya tek seferde bulmaya çalıştığı klasik bir kelime oyunudur. Proje **Java Swing** bileşenleri kullanılarak masaüstü uygulaması olarak geliştirilmiştir.

---

## 🎯 Özellikler

### 🔐 Şifre Sistemi
- İlk açılışta kullanıcıdan şifre belirlemesi istenir, şifre `sifre.txt` dosyasına kaydedilir.
- Sonraki açılışlarda kullanıcıdan şifre istenir.
- **3 hatalı denemeden sonra program otomatik olarak kapanır.**
- Her giriş denemesi `log.txt` dosyasına tarih-saat etiketiyle kaydedilir.

### 🎲 Oyun Mantığı
- `kelimeler.txt` içindeki en az 6 harfli kelimelerden rastgele bir tanesi seçilir.
- Seçilen kelimenin her harfi için dinamik **JLabel** oluşturulur; başlangıçta `*` olarak gösterilir.
- Doğru harf tahmininde harfin geçtiği tüm pozisyonlar açılır.
- Kelime tahmini doğruysa oyun anında kazanılır, yanlışsa 1 yanlış sayılır.
- Her yanlış tahminde 1-11 arası numaralı resim sırayla görüntülenir.
- Sayfada **saniye sayacı** ile geçen süre artar.
- Oyun sonucu (kazandı/kaybetti, süre, kelime, tarih-saat) `oyunlar.txt` dosyasına kaydedilir.

### 📊 Kayıt Yönetimi
- **Eski Skorlar** sekmesinde geçmiş oyunlar JTable ile listelenir.
- **Loglar** sekmesinde tüm sistem olayları JTable ile listelenir.
- Her iki sekmenin altında **şifre korumalı "Temizle"** butonu bulunur.

### 🧭 Arayüz
- **JMenuBar** üzerinde "Oyun" ve "Yardım" menüleri.
- **JTabbedPane** ile 3 sekmeli yapı: Oyun Oynama, Eski Skorlar, Loglar.

---

## 📁 Dosya ve Klasör Yapısı

Program çalıştığında aşağıdaki klasör yapısını otomatik olarak oluşturur (yoksa).  
Tüm okuma/yazma işlemleri yalnızca `C:\P2Oyun` dizini üzerinden yapılır.

C:
└── P2Oyun
├── Resimler
│   ├── 1.jpg
│   ├── 2.jpg
│   ├── ...
│   └── 11.jpg
└── TXTDosyalar
├── kelimeler.txt   (En az 6 harfli 30 kelime)
├── sifre.txt       (Belirlenen şifre)
├── log.txt         (Tarih-saatli sistem olayları)
└── oyunlar.txt     (Oyun geçmişi)


> **Not:** Tüm dosya yolları `Sabitler.java` sınıfında sabit (`final`) olarak tanımlanmıştır. Kod içinde dosya yolu sabitleri tek bir yerden yönetilir.

---

## 🛠️ Kullanılan Teknolojiler

- **Java SE** (JDK 17+)
- **Apache NetBeans IDE** 21+
- **Maven** (proje yönetimi)
- **Java Swing** (GUI)
  - `JFrame`, `JPanel`, `JTabbedPane`, `JMenuBar`
  - `JLabel`, `JButton`, `JTextField`, `JPasswordField`
  - `JTable` + `DefaultTableModel`
  - `ImageIcon` (resim yönetimi)
  - `javax.swing.Timer` (saniye sayacı)
- **java.io** (Dosya işlemleri: `BufferedReader`, `FileWriter`)
- **java.time** (`LocalDateTime`, `DateTimeFormatter` ile tarih-saat formatı)

---

## 🚀 Kurulum ve Çalıştırma

### Gereksinimler
- Java JDK 17 veya üstü
- Apache NetBeans IDE 21+
- Windows işletim sistemi (proje `C:\P2Oyun` yolunu kullanır)

### Adımlar

1. Bu repoyu klonlayın:
```bash
   git clone [REPO_LINKINIZ]
```
2. **`C:\P2Oyun\Resimler\`** klasörüne 1.jpg - 11.jpg adlı **11 resim** koyun.
3. **`C:\P2Oyun\TXTDosyalar\kelimeler.txt`** dosyasına en az 6 harfli, satır başı bir kelime olacak şekilde **30 kelime** yazın.
4. Apache NetBeans'te projeyi açın: `File > Open Project`
5. `AdamAsmacaOyunu.java` dosyasını seçip **Shift+F6** ile çalıştırın.

> Diğer txt dosyaları (sifre.txt, log.txt, oyunlar.txt) program tarafından otomatik olarak oluşturulur.

---

## 🖼️ Ekran Görüntüleri

### 1️⃣ Şifre Giriş Ekranı
![Şifre Giriş](screenshots/01-sifre-giris.png)

### 2️⃣ Oyun Başlat Ekranı
![Oyun Ekranı](screenshots/02-oyun-baslat.png)

### 3️⃣ Ana Oyun Ekranı
![Oyun Ekranı](screenshots/03-oyun-ekrani.png)

### 4️⃣ Kaybettin Ekranı
![Loglar](screenshots/04-kaybettin.png)

### 5️⃣ Eski Skorlar Sekmesi
![Eski Skorlar](screenshots/05-eski-skorlar.png)

### 5️⃣ Loglar Sekmesi
![Loglar](screenshots/06-loglar.png)

---

## 📐 Proje Yapısı (Sınıflar)

| Sınıf | Açıklama |
|---|---|
| **AdamAsmacaOyunu.java** | Programın `main` metodunu içerir. Klasör ve dosyaları hazırlayıp şifre ekranını açar. |
| **Sabitler.java** | Dosya yolları, oyun kuralları (MAX_YANLIS=11, MAX_SIFRE_DENEME=3) gibi tüm sabitleri tutar. |
| **DosyaIslemleri.java** | Tüm dosya okuma/yazma işlemlerini yöneten yardımcı sınıf. UI bilmez, sadece I/O yapar. |
| **SifreEkrani.java** | Şifre belirleme ve şifre girişi ekranı. `JPasswordField` kullanılır. |
| **AnaEkran.java** | Menü, sekmeler ve oyun mantığını barındıran ana pencere. |

---

## 🎮 Kullanım

1. Program açıldığında şifre ekranı görünür.
2. İlk kez kullanıyorsanız yeni şifre belirleyin; sonraki açılışlarda bu şifreyle giriş yapın.
3. Ana ekranda menüden **Oyun > Oyuna Başla** ile yeni oyun başlatın.
4. Klavyeden harf tahmini yapın veya doğrudan kelimeyi tahmin etmeyi deneyin.
5. 11 yanlış tahminden önce kelimeyi bulursanız **kazanırsınız** 🎉.
6. **Eski Skorlar** sekmesinde geçmiş oyunlarınızı, **Loglar** sekmesinde sistem olaylarını görüntüleyebilirsiniz.

---

## 👨‍💻 Geliştirici

**Ad Soyad:** Emine Hatun DİNÇER 
**Öğrenci No:** 2416501080
**Bölüm:** Bilgisayar Mühendisliği
**Ders:** Programlama Dilleri 2  
**Dönem:** 2025-2026 Bahar  
**Üniversite:** Süleyman Demirel Üniversitesi

---

## 📝 Lisans

Bu proje, eğitim amaçlı geliştirilmiştir.