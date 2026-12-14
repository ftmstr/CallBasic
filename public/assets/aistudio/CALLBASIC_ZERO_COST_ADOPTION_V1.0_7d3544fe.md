# CALLBASIC — ZERO COST POLICY ADOPTION V1.0

Tarih: 2026-12-06. Kullanıcının EMBASIC ZERO COST & SERVERLESS MASTER POLICY V1.0 talimatı bağlayıcıdır. Bu dosya CallBasic'e özel uygulama kaydıdır; ana politika metnini değiştirmez.

## Başlangıç durumu
- TUR007 v0.7.0 tarihsel arşivi değiştirilmez. ZIP: 1Y51WGaSc-4_NG8MfQn-tQE4iovfuh5WY, SHA256 adc362a54b42d3aacc7a4b6289eab3971c7130613f512d8da043423cf4906012.
- PROJECT_STATE v0.7.0: 12c0jZT08929UgxisfmNGeFCJa9LSPHeh. Sonraki tur TUR008; bu ek kayıt yeni araştırma turu değildir.
- Ağırlıklı belgesel teslimat %28,0; 9/50 kriter; 12 açık risk/5 kritik; 109 ürün QA NOT_RUN. Yeni politika için kabul puanı verilmez.
- ZERO_COST_REQUIRED; ZERO_COST_VERIFIED: NOT_VERIFIED; kabul kapısı BLOCKED. Üretim, devir ve yayın kapıları değişmez.

## CallBasic uygulama sınırları
- CB-ADR-004 Mimari B, Android Telecom ve sistemin yetkilendirdiği yerel telefon servisi korunur. Sunucu, haricî AI API'si, bulut hesabı, uzak doğrulama servisi, ücretsiz kota dahil zorunlu bulut altyapısı yok.
- Smart Call Engine, Guardian, izinli numaralar, sayaç ve ses politikası cihazda; varsayılan otomasyon kapalı; CB-RISK-002 ve 012 açık. Yeni maliyet politikası hiçbir güvenlik önkoşulunu gevşetmez.
- Android Telecom ve operatörün normal çağrı hizmeti, uygulamaya ait özel sunucu değildir. İnternet bağımsızlığı, operatör bağlantısı olmadan hücresel arama yapılabileceği anlamına gelmez. SIM/hat/operatör ücretleri ve cihaz maliyetleri uygulama işletme altyapısından ayrı raporlanır.
- Çekirdek INTERNET izni dışarıda kalır; çağrı/rehber verileri dışarı aktarılmaz; kayıt yok. Numara doğrulaması için ücretli veya ücretsiz kotaya bağlı dış servis eklenmez. Güvenilir kimlik kanıtı yoksa otomasyon kapalı.
- Reklam istisnası CallBasic için onaylanmış değildir; reklam SDK'sı eklenmez. Yedekleme ve eşitleme zorunlu değildir; yerel şifreli seçenekler ancak güvenlik araştırmasıyla ve açık onayla değerlendirilebilir. Otomasyon onayı ve geçici sayaçlar yedekten kendiliğinden etkinleşmez.
- Kotlin/Native Android, Compose, Room/SQLite, DataStore, Keystore, yerel veri dosyaları adaydır; kesin seçim, lisans ve transitive bağımlılık denetimi açık. Diğer platformlardaki projelere Android teknolojisi zorunlu tutulmaz.
- Mevcut araştırma ve geliştirme araçları ürün çalışma bağımlılığı değildir. CallBasic araştırmasında GitHub erişimi/üretim kodu/APK/AAB yasağı korunur. Yeni ücretli geliştirme hizmetleri için kullanıcı onayı gerekir.

## Her turda maliyet kaydı (başlangıç tasarım hedefleri, gerçek kabul değil)
| Kalem | Zorunlu işletme hedefi | Kanıt durumu |
|---|---|---|
| Aylık sunucu | 0 TL | Tasarım hedefi |
| Yıllık sunucu | 0 TL | Tasarım hedefi |
| API | 0 TL | Tasarım hedefi |
| Veri tabanı | 0 TL, yerel | Tasarım hedefi |
| Depolama | 0 TL haricî zorunlu servis | Tasarım hedefi |
| Lisans | 0 TL zorunlu sürekli lisans | Bağımlılık/lisans denetimi NOT_RUN |
| CI/CD | Ürün çalışmasından bağımsız | Geliştirme maliyeti ayrıca, doğrulanmadı |
| Dağıtım | Ürün çalışmasından bağımsız | Tek seferlik/isteğe bağlı ücretler ayrıca, doğrulanmadı |

## Kabul kapısı
Zorunlu özel sunucu, ücretli API, bulut veri tabanı, kullanıcı aboneliği: her biri 0; zorunlu aylık/yıllık altyapı maliyeti 0 TL; temel çevrimdışı işlevlerin kabulü %100. Henüz tümü NOT_VERIFIED/NOT_RUN. Gelecekte gerçek bağımlılık ve lisans envanteri, ağ erişimi kesik test, dış servisler devre dışı test, yerel veri güvenliği testi, telefon şebekesi mevcutken internet olmadan çağrı işlevleri testi ve maliyet denetimi gerekir. Şebeke yokken güvenli normal davranış ayrıca test edilir. Mevcut güvenlik ve fiziksel kabul şartları ayrı ve zorunludur.

## Sonraki tur
TUR008, canlı ileri tur kontrolünde bu politika ve uygulama ekini de okuyup v0.8.0 kanonuna tarihsel v0.7.0 arşivini bozmadan eklemelidir. Sonraki her raporda sekiz maliyet kalemi, hedef/kanıt farkı, tek seferlik ve isteğe bağlı ücretler ile ZERO_COST_ACCEPTANCE_GATE durumu ayrı gösterilir. 50 kriterin mevcut ağırlıkları değiştirilmez; maliyet kapısı ek bağımsız kabul şartıdır.
