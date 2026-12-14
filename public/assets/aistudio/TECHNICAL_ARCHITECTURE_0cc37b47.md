# ARCHITECTURE/TECHNICAL_ARCHITECTURE.md

Durum: DRAFT / araştırma tamamlanmadı. Şartname kapsamı; doğrulanmış uygulama davranışı değildir.

## Şartname §28
GOOGLE AI STUDIO TEKNİK UYUMLULUĞU

Google AI Studio'nun güncel gerçek Android geliştirme yetenekleri resmî kaynaklardan araştırılmalıdır.

Başlangıç teknik mimari adayları:

- Kotlin
- Jetpack Compose
- Material 3
- AndroidX
- Android Telecom Framework
- InCallService
- RoleManager
- AudioManager
- DataStore
- Room
- Kotlin Coroutines
- Android Keystore
- JUnit
- Android Instrumentation Tests
- Compose UI Testing
- Gradle

Önerilen mimari bileşenleri:

- Call Engine
- Call State Machine
- Trusted Contacts Registry
- Consent Manager
- Guardian Security Engine
- Audio Engine
- Device Compatibility Engine
- Local Settings Repository
- Diagnostic Engine
- Senior UI
- Accessibility Layer

Kesin teknoloji sürümleri, minimum Android sürümü, hedef Android sürümü ve izin listesi araştırma sonucunda belirlenmelidir.

Web uygulaması veya PWA çözümünün normal mobil telefon görüşmelerini kontrol edebileceği varsayılmamalıdır.

CallBasic öncelikle Native Android uygulaması olarak ele alınmalıdır.

Google AI Studio'nun gerçek SIM araması, emülatör araması, Android rol yönetimi, kilit ekranı, hoparlör ve görüşme ses seviyesi testlerini hangi kapsamda gerçekleştirebildiği ayrı ayrı doğrulanmalıdır.


## Şartname §29
PERFORMANS VE GÜVENİLİRLİK

CallBasic sürekli çalışan ağır bir yapay zekâ servisine dönüşmemelidir.

Temel hedefler:

- Düşük RAM tüketimi.
- Düşük batarya tüketimi.
- Gereksiz sürekli işlemci kullanımı olmaması.
- Olay tabanlı çalışma.
- Hızlı çağrı algılama.
- Doğru ve tutarlı arama sayacı.
- Güvenilir izin kontrolü.
- Tek bir arama için tekrarlanan işlem yapılmaması.
- Sistem hatalarından güvenli kurtarma.
- Mevcut telefon işlevlerini bozmama.

Araştırılacak performans metrikleri:

- Arama olayı algılama gecikmesi
- Güvenlik değerlendirme süresi
- Uyarı başlatma gecikmesi
- Çağrı cevaplama sonucu
- Ses yönlendirme başarı oranı
- Ses seviyesi ayarlama başarı oranı
- Arama sayacı doğruluğu
- Yanlış otomatik cevaplama oranı
- RAM kullanımı
- CPU kullanımı
- 24 saatlik batarya tüketimi
- Çökme ve ANR davranışı

Yetkisiz veya reddedilmiş bir çağrının otomatik cevaplanması kritik güvenlik hatası olarak değerlendirilmelidir.

Bu tür bir hata tespit edildiğinde ilgili özellik için yayın kapısı kapalı tutulmalıdır.


## Şartname §30
SİSTEM SAĞLIK VE TANI SİSTEMİ

CallBasic kendi çalışma koşullarını kullanıcıya anlaşılır şekilde gösterebilmelidir.

Araştırılacak kontroller:

- Otomatik cevaplama açık mı?
- Cihaz sahibinin onayı geçerli mi?
- Güvenilir numara kayıtlı mı?
- Gerekli Android izinleri mevcut mu?
- Gerekli telefon rolü mevcut mu?
- Çağrı altyapısı destekleniyor mu?
- Hoparlör yönlendirme destekleniyor mu?
- Güvenli ses seviyesi kontrolü destekleniyor mu?
- Bildirimler etkin mi?
- Pil optimizasyonu çalışmayı etkiliyor mu?
- Son fiziksel test başarılı mı?
- Bilinen cihaz uyumsuzluğu var mı?

Durum önerileri:

READY — Çalışma koşulları karşılanıyor.

LIMITED — Bazı işlevler sınırlı.

ACTION_REQUIRED — Kullanıcı tarafından izin veya ayar işlemi gerekli.

UNSUPPORTED — İlgili cihaz veya işlev desteklenmiyor.

NOT_VERIFIED — Gerçek çalışma henüz doğrulanmadı.

Sistem sağlık kontrolü teorik izin durumunu gerçek arama başarısı gibi göstermemelidir.

## TUR004 güncel belgesel karar
CB-ADR-004: B seçildi; otomasyon yalnız uygun mobil sesli çağrı, normal UI tüm Telecom çağrılarını korur. Üretim/devir/yayın kapalı. minSdk/targetSdk açık.
