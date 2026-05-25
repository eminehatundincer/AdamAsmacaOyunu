package com.mycompany.adamasmacaoyunu;
import java.awt.EventQueue;
public class AdamAsmacaOyunu {
    public static void main(String[] args) {

        // 1. Klasörleri ve TXT dosyalarını hazırla (yoksa oluştur)
        DosyaIslemleri.klasorVeDosyalariHazirla();
        // 2. Swing'i UI thread'inde başlat 

        EventQueue.invokeLater(() -> {

            new SifreEkrani().setVisible(true);

        });

    }

}