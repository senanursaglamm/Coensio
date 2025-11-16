# 🚀 Coensio Inventory Test Automation

Coensio platformunun **93 soruluk Inventory (Kişilik Envanteri) Modülü** için geliştirilmiş Selenium test otomasyon projesi.

---

## 📋 Proje Hakkında

Bu proje, adayların kişilik envanterini tamamlama sürecinin tüm aşamalarını otomatik olarak test eder:

- ✅ Talimat ekranı ve onay süreçleri
- ✅ 93 sorunun cevaplanması ve navigasyon
- ✅ İlerleme takibi ve veri kalıcılığı
- ✅ Kaydet ve çık fonksiyonu
- ✅ Envanter tamamlama ve gönderim

---

## 🛠️ Kullanılan Teknolojiler

- **Java 11** - Programlama dili
- **Selenium WebDriver 4.15.0** - Web otomasyon
- **TestNG 7.8.0** - Test framework
- **Maven** - Bağımlılık yönetimi
- **Allure 2.24.0** - Test raporlama
- **Page Object Model (POM)** - Tasarım deseni

---

## 📝 Test Senaryoları

### 1. Talimat Ekranı Testleri (5 test)
- İlk kez gelen adayın talimat ekranı kontrolü
- Deadline bilgisi görüntülenmesi
- Gizlilik ve veri işleme onay checkbox'ları
- "Envantere Başla" butonunun validasyonu

### 2. Soru Ekranı Testleri (7 test)
- Devam eden aday ekranı
- Soru ve 5 seçenek (Likert scale) kontrolü
- Otomatik soru geçişi
- Cevap değişikliği ve veri kalıcılığı
- Sidebar görsel göstergeler (yeşil tik, gri nokta)
- "Kaydet ve Çık" fonksiyonu

### 3. Tamamlama Testleri (2 test)
- Tüm 93 sorunun rastgele cevaplanması
- "Gönder" butonu aktivasyonu
- Tamamlama ekranı kontrolü

**Toplam: 14 test senaryosu**

---

## 🏗️ Proje Yapısı

```
Coensio/
├── src/main/java/com/coensio/
│   ├── config/          # Konfigürasyon yönetimi
│   ├── enums/           # Browser ve cevap seçenekleri
│   ├── listeners/       # TestNG listeners
│   ├── pages/           # Page Object sınıfları
│   └── utils/           # WebDriver ve Selenium utils
│
├── src/test/java/com/coensio/
│   ├── base/            # BaseTest sınıfı
│   └── tests/           # Test sınıfları
│
├── src/test/resources/
│   └── config.properties    # Test URL'leri ve ayarlar
│
├── pom.xml              # Maven dependencies
└── testng.xml           # TestNG suite
```

---

## 🔧 Kurulum ve Çalıştırma

### Gereksinimler
- Java JDK 11+
- Maven 3.6+
- Chrome/Firefox/Edge

### Kurulum
```bash
# Projeyi klonlayın
git clone <repository-url>
cd Coensio

# Bağımlılıkları indirin
mvn clean install

# Testleri çalıştırın
mvn clean test

# Allure raporu oluşturun
mvn allure:serve
```

### Farklı Browser'da Çalıştırma
```bash
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### Headless Mode
```bash
mvn test -Dheadless=true
```

---

## 📊 Raporlama

Testler çalıştıktan sonra **Allure** raporları otomatik oluşturulur:

```bash
mvn allure:serve
```

Raporda bulunur:
- Test adımları ve detayları
- Ekran görüntüleri (hata durumunda)
- Test süreleri
- Başarı/Başarısızlık oranları

---

## ⚙️ Konfigürasyon

`src/test/resources/config.properties` dosyasında test URL'leri ve ayarlar bulunur:


**Happy Testing! 🚀**

