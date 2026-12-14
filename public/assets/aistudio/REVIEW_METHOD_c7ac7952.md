# CallBasic bağımsız inceleme paketi — CONT05

Salt okunur belge incelemesi. v0.24.4 özgün arşivi ve SHA-256 BASELINE.json ile sabittir. Paket kanon veya ürün yetkisi vermez.

1. Farklı denetçi ve bağımsız çalışma ortamı kullanın. Ana ZIP'i ayrı konuma indirin; hash, CRC, manifest ve EVIDENCE/ dosyalarının birebir eşliğini doğrulayın. Paket manifestini kontrol edin. Kanona yazmayın.
2. REVIEW_QUEUE.json dosyasının ayrı bir kopyasına karar girin; orijinal boş şablonu değiştirmeyin. RISK kayıtlarında özgün senaryo, kaynak, kriter ve 12 riskin tam kapsamını okuyun. Nedensel bağ için gerekçe; yeni kategori için örtüşme/ayrışma ve ayrı onay; N/A için yazılı kapsam gerekçesi ve bağımsız denetçi gerekir. Kritik test N/A ile ikame edilemez.
3. EXPECTED kayıtlarında ilgili kanıt seviyesini, önkoşulları ve gözlemleri ayırın. Belgesel oracle taslağı ile gerçek ürün sonucu farklıdır. Gerçek test yapılmamışsa NOT_RUN, eksik kanıt OPEN/BLOCKED. Gerçek acil çağrı veya kişisel numara kullanılmaz.
4. CATEGORY kayıtlarında altı taslağın özgün risklerden ayrı olup olmadığını inceleyin; kategori kabulü tekil QA kararını otomatik kapatmaz. Önceki 220 risk önerisi ve 99 expected bağlantısı bağımsız kabul değildir.
5. Karar kopyası, denetçi kimliği için kurum içi referans, bağımsızlık beyanı, tarih, yazılı gerekçe, kanıt digest ve sürümü ile ayrı teslim edilir. Kişisel telefon, çağrı içeriği, IMEI, gizli anahtar veya ham kişisel log paylaşılmaz.
6. Denetçi kanıtı yoksa WAITING_FOR_NEW_EVIDENCE; QA01 OPEN. Çakışan/eksik karar karantinaya alınır, hiçbir otomatik kabul veya kanon yazması yapılmaz. GitHub/Codex/Work, üretim kodu/APK/AAB yasak; gerçek çalışma ve imzalama yetkisi yok.

Yalnız yeni benzersiz kanıt geldiğinde intake açılır; aynı hash ve aynı kapsam yeniden araştırma sayılmaz.
