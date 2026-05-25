/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.adamasmacaoyunu;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Asus
 */
public class AnaEkran extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AnaEkran.class.getName());
  // === OYUN DURUMU ALAN DEĞİŞKENLERİ ===
    private String secilenKelime;          // Rastgele seçilen kelime 
    private char[] gizliHarfler;           // Gösterilen harf dizisi
    private JLabel[] harfLabellari;        // Her harf için ekrandaki JLabel referansları
    private int yanlisSayisi;              // Yanlış tahmin sayısı (0-11)
    private int gecenSure;                 // Saniye cinsinden geçen süre
    private Timer sureTimer;               // Süreyi artıran zamanlayıcı
    private boolean oyunAktif;             // Oyun devam ediyor mu?
    private List<String> tumKelimeler;     // kelimeler.txt'ten okunan tüm liste
    private final Random rastgele = new Random();
    // =====================================

    /**
     * Creates new form AnaEkran
     */
    public AnaEkran() {
        initComponents();
        setTitle("Adam Asmaca Oyunu");
        setLocationRelativeTo(null);  //ekranı ortalıyoruz.
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        DosyaIslemleri.logYaz("Ana Ekran Açıldı");
        
        //Kelime listesini 1 kez oku, bellekte tut
        tumKelimeler = DosyaIslemleri.kelimeleriOku();
        
        if(tumKelimeler.isEmpty()){
            JOptionPane.showMessageDialog(this,
              "kelimeler.txt boş veya en az 6 harfli kelime mevcut değil",
              "Uyarı", JOptionPane.WARNING_MESSAGE);
        }
        
        //Oyun ekranını ilk açılışta sıfırlayalım
        oyunAktif = false;
        lblSonuc.setText("Başlamak için: Oyun > Oyuna Başla"); 
        
        //İlk açılışta skorları yükle
        skorlariYukle();
        loglariYukle();
    }
    
    private void oyunuBaslat(){
       if(tumKelimeler.isEmpty()){
           JOptionPane.showMessageDialog(this,
                   "Kelime listesi boş, oyun başlatılamıyor!");
           return;
       }
    
    //Rastgele kelime seçimi:
    secilenKelime = tumKelimeler.get(rastgele.nextInt(tumKelimeler.size()));
    
    //Gizli harfler dizisini hazırlama (hepsi *):
    gizliHarfler = new char[secilenKelime.length()];
    for(int i = 0 ; i< gizliHarfler.length; i++){
        gizliHarfler[i] = '*';
    }
    
    //Sayaçları sıfırlama:
    yanlisSayisi = 0; 
    gecenSure= 0 ; 
    oyunAktif =true;
    
    //Ekrandaki etiketleri güncelleyelim
    lblYanlis.setText("Yanlış: 0/"+ Sabitler.MAX_YANLIS);
    lblSure.setText("Süre: 0 sn");
    lblSonuc.setText("");
    txtHarf.setText("");
    txtKelime.setText("");
 
    //İlk resmi göster
    resmiGuncelle();
    
    //Harf JLabellarini dinamik olarak oluşturma:
    harfLabellariniOlustur();
    
    //Süre timerını başlat
    sureyiBaslat();
    
    //Log:
    DosyaIslemleri.logYaz("Yeni oyun başladı: " + secilenKelime.length() + "harfli kelime");
    }
    
    private void harfLabellariniOlustur(){
        //Önceki oyundan kalan label'ları temizliyoruz.
        panelHarfler.removeAll();
        
        //Layout'u FlowLayout olarak değiştiriyoruz *'ların gözükmesi için:
        panelHarfler.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER,5,5));
        
        //Yeni boyutta dizi oluşturacağız:
        harfLabellari = new JLabel[secilenKelime.length()];
        
        for(int i = 0; i< secilenKelime.length(); i++){
            JLabel lbl = new JLabel("*");
            //verilen örneklerden dolayı bunları ekledim, kodla yıldızların yerini ayarlıyoruz.
            lbl.setFont(new Font("Tahoma", Font.BOLD, 32));
            lbl.setPreferredSize(new Dimension(40, 50));
            lbl.setHorizontalAlignment(JLabel.CENTER);
            panelHarfler.add(lbl);
            harfLabellari[i] = lbl;
        }
        
        //Panel'i yenşden çiziyoruz: yeni eklenenbileşenlerin görünmesi için.
        panelHarfler.revalidate();
        panelHarfler.repaint();      
    }
    
    //resimleri yanlış sayısıyla kontrol ediyoruz.
    private void resmiGuncelle(){
        if(yanlisSayisi == 0){
            lblResim.setIcon(null); //ilk başta boş
            return;
        }
        
        String yol = Sabitler.RESIM_KLASORU + yanlisSayisi + ".jpg";
        ImageIcon icon = new ImageIcon(yol);
        
        // Resmi label boyutuna ölçeklendiriyoruz, boşluk kalmasın .
    java.awt.Image img = icon.getImage().getScaledInstance(
        lblResim.getWidth(),
        lblResim.getHeight(),
        java.awt.Image.SCALE_SMOOTH); //resmin kaliteli görünmesi için ekliyoruz.
    lblResim.setIcon(new ImageIcon(img));
    }
    
    private void sureyiBaslat() {
    if (sureTimer != null && sureTimer.isRunning()) {
        sureTimer.stop();  // önceki Timer varsa durdur
    }

    sureTimer = new Timer(1000, e -> {
        gecenSure++;
        lblSure.setText("Süre: " + gecenSure + " sn"); //1000 ms'de bir yani sn'de bir ikinci parametre çalışacak. e= lamda , her tetiklemede geçen süreyi 1 arttırıyor.
    });
    sureTimer.start();
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabbedPane = new javax.swing.JTabbedPane();
        panelOyun = new javax.swing.JPanel();
        lblResim = new javax.swing.JLabel();
        lblSure = new javax.swing.JLabel();
        lblYanlis = new javax.swing.JLabel();
        lblHarfEtiket = new javax.swing.JLabel();
        txtHarf = new javax.swing.JTextField();
        btnHarfTahmin = new javax.swing.JButton();
        lblKelimeEtiket = new javax.swing.JLabel();
        txtKelime = new javax.swing.JTextField();
        btnKelimeTahmin = new javax.swing.JButton();
        panelHarfler = new javax.swing.JPanel();
        lblSonuc = new javax.swing.JLabel();
        panelSkorlar = new javax.swing.JPanel();
        scrollSkorlar = new javax.swing.JScrollPane();
        tableSkorlar = new javax.swing.JTable();
        btnSkorlariTemizle = new javax.swing.JButton();
        panelLoglar = new javax.swing.JPanel();
        scrollLoglar = new javax.swing.JScrollPane();
        tableLoglar = new javax.swing.JTable();
        btnLoglariTemizle = new javax.swing.JButton();
        menuBar1 = new javax.swing.JMenuBar();
        menuOyun = new javax.swing.JMenu();
        menuItemBasla = new javax.swing.JMenuItem();
        menuItemYeniden = new javax.swing.JMenuItem();
        menuItemCikis = new javax.swing.JMenuItem();
        menuYardim = new javax.swing.JMenu();
        menuItemHakkinda = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tabbedPane.addChangeListener(this::tabbedPaneStateChanged);

        panelOyun.setBackground(new java.awt.Color(255, 102, 153));

        lblResim.setBackground(new java.awt.Color(255, 255, 255));
        lblResim.setOpaque(true);
        lblResim.setPreferredSize(new java.awt.Dimension(250, 300));

        lblSure.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblSure.setText("Süre: 0 sn");

        lblYanlis.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblYanlis.setText("Yanlış: 0/11");

        lblHarfEtiket.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblHarfEtiket.setText("Harf:");

        btnHarfTahmin.setBackground(new java.awt.Color(255, 255, 51));
        btnHarfTahmin.setText("Tahmin Et");
        btnHarfTahmin.addActionListener(this::btnHarfTahminActionPerformed);

        lblKelimeEtiket.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblKelimeEtiket.setText("Kelime:");

        btnKelimeTahmin.setBackground(new java.awt.Color(255, 255, 51));
        btnKelimeTahmin.setText("Tahmin Et");
        btnKelimeTahmin.addActionListener(this::btnKelimeTahminActionPerformed);

        panelHarfler.setBackground(new java.awt.Color(255, 255, 255));
        panelHarfler.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        javax.swing.GroupLayout panelHarflerLayout = new javax.swing.GroupLayout(panelHarfler);
        panelHarfler.setLayout(panelHarflerLayout);
        panelHarflerLayout.setHorizontalGroup(
            panelHarflerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelHarflerLayout.setVerticalGroup(
            panelHarflerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 82, Short.MAX_VALUE)
        );

        lblSonuc.setBackground(new java.awt.Color(0, 0, 255));
        lblSonuc.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        javax.swing.GroupLayout panelOyunLayout = new javax.swing.GroupLayout(panelOyun);
        panelOyun.setLayout(panelOyunLayout);
        panelOyunLayout.setHorizontalGroup(
            panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOyunLayout.createSequentialGroup()
                .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelOyunLayout.createSequentialGroup()
                        .addGap(147, 147, 147)
                        .addComponent(lblSonuc, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelOyunLayout.createSequentialGroup()
                        .addComponent(lblResim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelOyunLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lblYanlis, javax.swing.GroupLayout.DEFAULT_SIZE, 108, Short.MAX_VALUE)
                                    .addComponent(lblSure, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(panelOyunLayout.createSequentialGroup()
                                .addGap(27, 27, 27)
                                .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblHarfEtiket, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblKelimeEtiket, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(33, 33, 33)
                                .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtHarf, javax.swing.GroupLayout.DEFAULT_SIZE, 273, Short.MAX_VALUE)
                                    .addComponent(txtKelime))
                                .addGap(24, 24, 24)
                                .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnHarfTahmin)
                                    .addComponent(btnKelimeTahmin))))))
                .addContainerGap(161, Short.MAX_VALUE))
            .addComponent(panelHarfler, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        panelOyunLayout.setVerticalGroup(
            panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOyunLayout.createSequentialGroup()
                .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelOyunLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(lblSure, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblYanlis)
                        .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(panelOyunLayout.createSequentialGroup()
                                .addGap(104, 104, 104)
                                .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnHarfTahmin)
                                    .addGroup(panelOyunLayout.createSequentialGroup()
                                        .addGap(1, 1, 1)
                                        .addComponent(lblHarfEtiket))))
                            .addGroup(panelOyunLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtHarf, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(15, 15, 15)
                        .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnKelimeTahmin)
                            .addGroup(panelOyunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtKelime, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblKelimeEtiket, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelOyunLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblResim, javax.swing.GroupLayout.DEFAULT_SIZE, 351, Short.MAX_VALUE)
                        .addGap(77, 77, 77)))
                .addComponent(panelHarfler, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53)
                .addComponent(lblSonuc, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49))
        );

        tabbedPane.addTab("Oyun Oynama", panelOyun);

        tableSkorlar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        scrollSkorlar.setViewportView(tableSkorlar);

        btnSkorlariTemizle.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnSkorlariTemizle.setText("Temizle");
        btnSkorlariTemizle.addActionListener(this::btnSkorlariTemizleActionPerformed);

        javax.swing.GroupLayout panelSkorlarLayout = new javax.swing.GroupLayout(panelSkorlar);
        panelSkorlar.setLayout(panelSkorlarLayout);
        panelSkorlarLayout.setHorizontalGroup(
            panelSkorlarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollSkorlar, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
            .addGroup(panelSkorlarLayout.createSequentialGroup()
                .addGap(297, 297, 297)
                .addComponent(btnSkorlariTemizle)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelSkorlarLayout.setVerticalGroup(
            panelSkorlarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSkorlarLayout.createSequentialGroup()
                .addComponent(scrollSkorlar, javax.swing.GroupLayout.PREFERRED_SIZE, 581, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addComponent(btnSkorlariTemizle)
                .addGap(29, 29, 29))
        );

        tabbedPane.addTab("Eski Skorlar", panelSkorlar);

        tableLoglar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        scrollLoglar.setViewportView(tableLoglar);

        btnLoglariTemizle.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnLoglariTemizle.setText("Temizle");
        btnLoglariTemizle.addActionListener(this::btnLoglariTemizleActionPerformed);

        javax.swing.GroupLayout panelLoglarLayout = new javax.swing.GroupLayout(panelLoglar);
        panelLoglar.setLayout(panelLoglarLayout);
        panelLoglarLayout.setHorizontalGroup(
            panelLoglarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollLoglar)
            .addGroup(panelLoglarLayout.createSequentialGroup()
                .addGap(387, 387, 387)
                .addComponent(btnLoglariTemizle)
                .addContainerGap(428, Short.MAX_VALUE))
        );
        panelLoglarLayout.setVerticalGroup(
            panelLoglarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLoglarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scrollLoglar, javax.swing.GroupLayout.PREFERRED_SIZE, 597, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnLoglariTemizle)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        tabbedPane.addTab("Loglar", panelLoglar);

        menuOyun.setText("Oyun");

        menuItemBasla.setText("Oyuna Başla");
        menuItemBasla.addActionListener(this::menuItemBaslaActionPerformed);
        menuOyun.add(menuItemBasla);

        menuItemYeniden.setText("Oyunu Yeniden Başlat");
        menuItemYeniden.addActionListener(this::menuItemYenidenActionPerformed);
        menuOyun.add(menuItemYeniden);

        menuItemCikis.setText("Çıkış");
        menuItemCikis.addActionListener(this::menuItemCikisActionPerformed);
        menuOyun.add(menuItemCikis);

        menuBar1.add(menuOyun);

        menuYardim.setText("Yardım");

        menuItemHakkinda.setText("Hakkında");
        menuItemHakkinda.addActionListener(this::menuItemHakkindaActionPerformed);
        menuYardim.add(menuItemHakkinda);

        menuBar1.add(menuYardim);

        setJMenuBar(menuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(tabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 900, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void menuItemBaslaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuItemBaslaActionPerformed
        // TODO add your handling code here:
        if(oyunAktif){
            int cevap = JOptionPane.showConfirmDialog(this, "Devam eden bir oyun var, yeniden başlatmak istiyor musunuz?", "Onay" , JOptionPane.YES_NO_OPTION);
         if(cevap != JOptionPane.YES_OPTION) return;
        }
        tabbedPane.setSelectedComponent(panelOyun); //Oyun sekmesine geeçiyoruz
        oyunuBaslat();
    }//GEN-LAST:event_menuItemBaslaActionPerformed

    private void menuItemYenidenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuItemYenidenActionPerformed
        // TODO add your handling code here:
        tabbedPane.setSelectedComponent(panelOyun);
        oyunuBaslat();
    }//GEN-LAST:event_menuItemYenidenActionPerformed

    private void menuItemCikisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuItemCikisActionPerformed
        // TODO add your handling code here:
        int cevap = JOptionPane.showConfirmDialog(this, 
              "Çıkmak istediğinize emin misiniz?",
              "Çıkış",
              JOptionPane.YES_NO_OPTION);
        if(cevap == JOptionPane.YES_OPTION){
            DosyaIslemleri.logYaz("Programdan çıkış");
            System.exit(0);
        }
    }//GEN-LAST:event_menuItemCikisActionPerformed

    private void menuItemHakkindaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuItemHakkindaActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this,
        "Adam Asmaca Oyunu","Hakkında",
        JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_menuItemHakkindaActionPerformed

    private void btnHarfTahminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHarfTahminActionPerformed
        // TODO add your handling code here:
        if(!oyunAktif){
            JOptionPane.showMessageDialog(this, "Önce 'Oyuna Başla' seçin.");
            return;
        }
        
        String girilen = txtHarf.getText().trim().toLowerCase(); //girilen harfi alıyoruz.
        
        if(girilen.length() != 1) //tek bir harf girmesi için kontrol!
        {
            JOptionPane.showMessageDialog(this, "Tek bir harf girin!");
            txtHarf.setText("");
            return;
        }        
        
        char harf = girilen.charAt(0);
        boolean bulundu = false;
        
        //Harfin kelimede bulunduğu yerleri aç
        for(int i = 0 ; i< secilenKelime.length(); i++){
            if(secilenKelime.charAt(i) == harf){
                gizliHarfler[i] = harf;
                harfLabellari[i].setText(String.valueOf(harf).toUpperCase()); // büyük harfe çeviriyoruz
                bulundu = true;
            }
        }
        
        if(!bulundu){
            yanlisSayisi++;
            lblYanlis.setText("Yanlış:" + yanlisSayisi + "/ " + Sabitler.MAX_YANLIS);
            resmiGuncelle();
            oyunBitisKontrolu();
        }else{
            //Kelimenin tamamı açılı mı kontrol et!
            tumHarflerAcildiMi();
        }
        txtHarf.setText("");   
    }//GEN-LAST:event_btnHarfTahminActionPerformed

    private void btnKelimeTahminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKelimeTahminActionPerformed
        // TODO add your handling code here:
        if(!oyunAktif){
            JOptionPane.showMessageDialog(this, "Bir keliem giriniz:");
            return;
        }
        
        String girilen = txtKelime.getText().trim().toLowerCase();
        if(girilen.isEmpty()){
            JOptionPane.showMessageDialog(this,"Bir kelime giriniz!");
            return;
        }
        if(girilen.equals(secilenKelime)){
            //Tüm harfleri aç 
            for(int i = 0 ; i< secilenKelime.length(); i++){
                gizliHarfler[i] = secilenKelime.charAt(i);
                harfLabellari[i].setText(String.valueOf(secilenKelime.charAt(i)).toUpperCase());
            }
            oyunuBitir(true);
        }else{
            yanlisSayisi++;
            lblYanlis.setText("Yanlış:" + yanlisSayisi + "/" + Sabitler.MAX_YANLIS);
            resmiGuncelle();
            oyunBitisKontrolu();
        }
        txtKelime.setText("");
    }//GEN-LAST:event_btnKelimeTahminActionPerformed

    private void btnSkorlariTemizleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSkorlariTemizleActionPerformed
        // TODO add your handling code here:
        //Şifre iste
        javax.swing.JPasswordField pwd = new javax.swing.JPasswordField(15);
        int onay = JOptionPane.showConfirmDialog(this, pwd, "Skorları temizlemek için şifre girin:", JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
        
        if(onay != JOptionPane.OK_OPTION){
            return; //İptal edildi
        }
        
        String girilen = new String(pwd.getPassword());
        String kayitli = DosyaIslemleri.sifreyiOku();
        
        if(girilen.equals(kayitli)){
            DosyaIslemleri.dosyayiTemizle(Sabitler.OYUNLAR_DOSYASI);
            DosyaIslemleri.logYaz("Skorlar Temizlendi.");
            skorlariYukle(); //Tabloyu yeniden yüklüyoruz (artık boş olacak)
            JOptionPane.showMessageDialog(this, "Skorlar başarıyla temizlendi.");
        }else{
            DosyaIslemleri.logYaz("Skor temizleme - yanlış şifre");
            JOptionPane.showMessageDialog(this,"Yanlış şifre! Skorlar temizlenmedi.", "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSkorlariTemizleActionPerformed

    private void btnLoglariTemizleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoglariTemizleActionPerformed
    // TODO add your handling code here:
    javax.swing.JPasswordField pwd = new javax.swing.JPasswordField(15);
    int onay = JOptionPane.showConfirmDialog(this, pwd,
            "Logları temizlemek için şifre girin:",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE);

    if (onay != JOptionPane.OK_OPTION) {
        return;
    }

    String girilen = new String(pwd.getPassword());
    String kayitli = DosyaIslemleri.sifreyiOku();

    if (girilen.equals(kayitli)) {
        DosyaIslemleri.dosyayiTemizle(Sabitler.LOG_DOSYASI);
        //Bu silme işleminin kendisini log'lamayız - log.txt zaten temizlendi
        loglariYukle();
        JOptionPane.showMessageDialog(this, "Loglar başarıyla temizlendi.");
    } else {
        DosyaIslemleri.logYaz("Log temizleme - yanlış şifre");
        JOptionPane.showMessageDialog(this,
                "Yanlış şifre! Loglar temizlenmedi.",
                "Hata", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnLoglariTemizleActionPerformed

    private void tabbedPaneStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_tabbedPaneStateChanged
        // TODO add your handling code here:
        int aktifIndex = tabbedPane.getSelectedIndex();
        if(aktifIndex == 1){
            //Eski Skorlar sekmesi
            skorlariYukle();
        }else if(aktifIndex == 2){
            //Loglar sekmesi
            loglariYukle();
        }
    }//GEN-LAST:event_tabbedPaneStateChanged

    private void skorlariYukle(){
        //Sütun başlıkları
        String[] kolonAdlari = {"Tarih/Saat" , "Süre (sn)","Sonuç", "Kelime"};
        
        //Boş tablo modeli oluştur
        DefaultTableModel model = new DefaultTableModel(kolonAdlari ,0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false; //Kullanıcı tabloyu düzenleyemez
            }
        };
        
        //oyunlar.txt'i satır satır oku , her satırı parçala , tabloya ekle
        List<String> satirlar = DosyaIslemleri.oyunlariOku();
        for(String satir: satirlar){
            String[] parcalar = satir.split("\\|");
            if(parcalar.length == 4){
                //Her parçanın baş ve son boşluklarını temizlemeliyiz
                for(int i = 0 ;i<parcalar.length;i++){
                    parcalar[i] = parcalar[i].trim();
                }
                model.addRow(parcalar);
            }
        }
        tableSkorlar.setModel(model); //yeni veriyi tabloya bağlıyoruz.
    }
 
    private void loglariYukle() {
        String[] kolonAdlari = {"Tarih / Saat", "Etiket"};

         DefaultTableModel model = new DefaultTableModel(kolonAdlari, 0) {
             @Override
             public boolean isCellEditable(int row, int column) {
             return false;
        }
    };

        List<String> satirlar = DosyaIslemleri.loglariOku();
             for (String satir : satirlar) {
                    String[] parcalar = satir.split("\\|");
                           if (parcalar.length == 2) {
                                 for (int i = 0; i < parcalar.length; i++) {
                                      parcalar[i] = parcalar[i].trim(); //boşlukları temizliyoruz
                                } 
             model.addRow(parcalar);
        }
    }

        tableLoglar.setModel(model);
}
    
    private void oyunBitisKontrolu(){
        if(yanlisSayisi >= Sabitler.MAX_YANLIS){
            oyunuBitir(false);
        }
    }
    
    private void tumHarflerAcildiMi(){
        for(char c: gizliHarfler){
            if(c == '*') return; //hala açılmamış harf var demek
        }
        oyunuBitir(true);
    }
    
    private void oyunuBitir(boolean kazandi){
        oyunAktif = false;
        if(sureTimer != null){
            sureTimer.stop();
        }
        DosyaIslemleri.oyunKaydet(gecenSure, kazandi, secilenKelime);
        
        //Tabloyu yeniden yüklemeliyiz , yeni oyunun görünmesi için:
        skorlariYukle();
        
        if(kazandi){
            lblSonuc.setText("Kazandın! Kelime:" + secilenKelime.toUpperCase());
            JOptionPane.showMessageDialog(this, "Tebrikler! Süre:" + gecenSure + "sn", "Kazandın", JOptionPane.INFORMATION_MESSAGE);
        }else{
            lblSonuc.setText("Kaybettin! Kelime: " + secilenKelime.toUpperCase());
            JOptionPane.showMessageDialog(this, "Maalesef kaybettin! \nDoğru kelime: " + secilenKelime , "Kaybettin" , JOptionPane.WARNING_MESSAGE);
        }
        
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new AnaEkran().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHarfTahmin;
    private javax.swing.JButton btnKelimeTahmin;
    private javax.swing.JButton btnLoglariTemizle;
    private javax.swing.JButton btnSkorlariTemizle;
    private javax.swing.JLabel lblHarfEtiket;
    private javax.swing.JLabel lblKelimeEtiket;
    private javax.swing.JLabel lblResim;
    private javax.swing.JLabel lblSonuc;
    private javax.swing.JLabel lblSure;
    private javax.swing.JLabel lblYanlis;
    private javax.swing.JMenuBar menuBar1;
    private javax.swing.JMenuItem menuItemBasla;
    private javax.swing.JMenuItem menuItemCikis;
    private javax.swing.JMenuItem menuItemHakkinda;
    private javax.swing.JMenuItem menuItemYeniden;
    private javax.swing.JMenu menuOyun;
    private javax.swing.JMenu menuYardim;
    private javax.swing.JPanel panelHarfler;
    private javax.swing.JPanel panelLoglar;
    private javax.swing.JPanel panelOyun;
    private javax.swing.JPanel panelSkorlar;
    private javax.swing.JScrollPane scrollLoglar;
    private javax.swing.JScrollPane scrollSkorlar;
    private javax.swing.JTabbedPane tabbedPane;
    private javax.swing.JTable tableLoglar;
    private javax.swing.JTable tableSkorlar;
    private javax.swing.JTextField txtHarf;
    private javax.swing.JTextField txtKelime;
    // End of variables declaration//GEN-END:variables
}
