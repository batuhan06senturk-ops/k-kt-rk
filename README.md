# KokturkCore

## Sürümler (30.12.2026 itibarıyla seçildi)
- Minecraft Java / Paper 26.3 (paper-api 26.3.build.278-stable)
- JDK 25
- Gradle 9.9.4
- JUnit 5.13.4

26.4 için Paper henüz alpha olduğundan kullanılmadı.

## Derleme ve test
JDK 25 ve Gradle 9.9.4 kurulu olmalı, internet gerekir.

    gradle wrapper --gradle-version 9.9.4   # bir kez
    ./gradlew build                          # derler ve testleri çalıştırır
    ./gradlew test                           # yalnızca testler

Windows'ta `gradlew.bat build`. Çıktı: `build/libs/KokturkCore-0.1.0.jar`

Kurulum yapmadan: projeyi GitHub'a yükle, Actions > build çalışınca JAR'ı "Artifacts" bölümünden indir.

## Kurulum
1. papermc.io'dan Paper 26.3 STABLE indir, `java -jar <paper>.jar --nogui` ile başlat, eula.txt'yi onayla.
2. JAR'ı `plugins/` klasörüne koy ve sunucuyu yeniden başlat.

## Sunucuda elle test
- [ ] Konsolda "etkinleştirildi" mesajı, hata yok
- [ ] `/kokturk`, `/kokturk bilgi`
- [ ] OP olmayan oyuncu `/kokturk yenile` kullanamıyor
- [ ] config.yml'de sunucu-adi değiştir, `/kokturk yenile`, `bilgi` yeni adı gösteriyor
