# TELECOM/ROLE_POLICY.md

Durum: DRAFT / araştırma tamamlanmadı. Şartname kapsamı; doğrulanmış uygulama davranışı değildir.

## Şartname §8
ANDROID TEKNİK YAPILABİLİRLİK ARAŞTIRMASI

CallBasic'in en önemli araştırma alanı Android işletim sisteminin telefon görüşmelerini kontrol etmek için sunduğu resmî API'lerdir.

Araştırılacak başlıca teknolojiler:

- Android Telecom Framework
- TelecomManager
- InCallService
- Call
- Call.Callback
- Call.Details
- CallScreeningService
- RoleManager
- ROLE_DIALER
- TelephonyManager
- TelephonyCallback
- PhoneAccount
- PhoneAccountHandle
- SubscriptionManager
- DisconnectCause
- CallLog
- CallEndpoint
- CallAudioState
- AudioManager
- Android bildirim altyapısı
- CallStyle Notification
- Full-screen Intent
- Android güç yönetimi
- Android kilit ekranı politikaları

Her API için:

- API adı
- İşlevi
- Minimum Android API seviyesi
- Kullanımdan kaldırılma durumu
- Gerekli izinler
- Gerekli sistem rolleri
- Üreticiye bağlı sınırlamalar
- Normal uygulama tarafından kullanılabilirlik
- Google Play politikalarıyla uyumluluk
- Güvenlik riskleri
- Alternatif desteklenen yöntemler
- Resmî dokümantasyon bağlantısı
- Fiziksel cihaz testi gereksinimi

kaydedilmelidir.

CallScreeningService gibi API'lerin arama gözlemleme veya filtreleme yeteneği ile gerçek çağrı cevaplama yeteneği birbirine karıştırılmamalıdır.

Kullanımdan kaldırılmış API'ler sürdürülebilir ana mimari olarak kabul edilmemelidir.


## Şartname §9
VARSAYILAN TELEFON UYGULAMASI ARAŞTIRMASI

CallBasic'in cihazın mevcut telefon uygulamasını değiştirmeden güvenilir biçimde çalışıp çalışamayacağı öncelikle araştırılmalıdır.

İki ana mimari değerlendirilecektir.

## Mimari A — Yardımcı uygulama

CallBasic mevcut telefon uygulamasının yerine geçmeden çalışır.

Avantajları:

- Daha basit kullanıcı deneyimi.
- Mevcut telefon uygulamasının korunması.
- Daha düşük işletim sistemi entegrasyon karmaşıklığı.
- Daha az kullanıcı müdahalesi.

Bu mimarinin otomatik cevaplama ve ses yönlendirme yetenekleri güncel Android sürümlerinde gerçekten destekleniyor mu araştırılmalıdır.

## Mimari B — Varsayılan telefon uygulaması

CallBasic gerekli Android telefon uygulaması rolünü üstlenir.

Bu durumda aşağıdaki temel işlevlerin eksiksiz karşılanması gerekebilir:

- Gelen arama ekranı
- Giden arama ekranı
- Telefon tuş takımı
- Arama cevaplama
- Arama reddetme
- Arama sonlandırma
- Hoparlör seçimi
- Ses yönlendirme
- Mikrofonu sessize alma
- DTMF tuşları
- Çağrı bekletme
- Çoklu çağrı yönetimi
- Arama geçmişi
- Kişilerle uyumluluk
- Çift SIM desteği
- Acil aramalarda sistem davranışı

Her iki mimari teknik güvenilirlik, izin gereksinimi, üretici uyumluluğu, geliştirme zorluğu, güvenlik ve kullanıcı deneyimi açısından karşılaştırılmalıdır.

En az yetki gerektiren, resmî olarak desteklenen ve güvenilir biçimde çalışabilen mimari tercih edilmelidir.

Meşru bir API ile uygulanamayan özellikler için sistem güvenliğini aşan alternatifler geliştirilmemelidir.

## TUR002
API29 RoleManager: rol kullanılabilirliği, kullanıcı onayı ve elde tutulan rol ayrı kontroller. BIND_INCALL_SERVICE servis bağlama korumasıdır, sıradan runtime izni değildir. Wearable companion yolunun varlığı CallBasic için yetki sağlamaz. CB-SRC-001/009/010.

## TUR004
Rol sahibi olmak otomasyon onayı değildir. Rol reddi/kaybı otomasyonu durdurur; servis bileşeni kasıtlı olarak devre dışı bırakılmaz. Tam izin matrisi TUR005.

## TUR005 güncel belgesel politika

Rol edinimi, gerçek sahiplik ve ürün onayı ayrı. Hassas veri erişimi her kullanım öncesi kontrol; rol kaybında durdur. Otomatik cevap öncesinde uyarı ve iptal kanıtı zorunlu. API34+ araştırma adayı; API05 açık. Normal manuel UI korunur; acil arama fiziksel kabulü açık. Play onayı yok; 10208820 doğrudan erişim başarısız, resmi arama özetleri var. Ham web snapshot yok. FGS phoneCall alt ayrıntısı açık.

Yetkili karar: GUARDIAN/TUR005_PERMISSION_REVOCATION_POLICY.json ve TELECOM/PERMISSION_MATRIX.json.
