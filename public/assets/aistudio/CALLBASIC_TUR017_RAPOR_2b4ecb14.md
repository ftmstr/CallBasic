# CALLBASIC TUR017 — Operatör, IMS ve çift SIM güvenliği
11.12.2026 | v0.17.0 | DOCUMENTARY ONLY / HARD NO-GO

## Önceki tur
TUR016 ZIP, rapor, durum ve iki özgün politika Drive'dan ham indirildi; SHA256 yeniden hesaplandı. 449 üye, CRC PASS, 448/448 manifest. İleri tur Drive sorgusu sonuçsuz; kapsam sınırlı, kesin eşzamanlı kilit yok. 29/29 TUR016 statik QA, 427/427 tarihsel dosya önceki kayıt; 42 tarihsel QA, 559 aday NOT_RUN korundu.

## Bulgular (28)
- **CB-FIND-017-01 — Turkcell VoLTE/VoWiFi:** Servis belgede var; tarife ses hakkı ve Wi-Fi kotası ayrı. Uçak modu+Wi-Fi ve dolaşım koşullu. (CB-SRC-055)
- **CB-FIND-017-02 — Türk Telekom VoLTE/VoWiFi:** Uyumlu cihaz/SIM ve aktivasyon gerekir; Türkiye garantisi uyarısı; Wi-Fi arama için HD+ önkoşulu. (CB-SRC-056)
- **CB-FIND-017-03 — Vodafone VoWiFi:** Uçak modunda Wi-Fi ile çağrı mümkün; yurt dışı tarifesi geçerli olabilir; acil arama servis dışında açıklanmış. (CB-SRC-057)
- **CB-FIND-017-04 — Vodafone VoLTE:** 4.5G üzerinden ses hizmeti ve uyumluluk koşulları var. (CB-SRC-058)
- **CB-FIND-017-05 — Pixel 8a ve sonrası:** İkinci SIM üzerinden çağrı koşullu; ilk çağrı beklemeye alınır. Operatör Wi-Fi arama ve veri koşulları gerekir; genel DSDA kanıtı değil. (CB-SRC-107)
- **CB-FIND-017-06 — BTK CLI:** E.164 ve abone kütüğü yükümlülüğü, uçtaki arayan kişinin kimliği veya Türkiye STIR dağıtımı kanıtı değil. (CB-SRC-052)
- **CB-FIND-017-07 — Call.Details:** Çağrı hesabı, numara doğrulama durumu ve sonlanma nedeni ayrı alanlar; hiçbiri tek başına Guardian izni değildir. (CB-SRC-005)
- **CB-FIND-017-08 — DisconnectCause:** MISSED ve ANSWERED_ELSEWHERE farklıdır; OEM/carrier dönüşümünün doğruluğu fiziksel test gerektirir. (CB-SRC-006)
- **CB-FIND-017-09 — PhoneAccountHandle:** Opaque servis tanımlayıcısı; SIM yuvası, telefon numarası veya kalıcı SIM kimliği olarak yorumlanmaz. (CB-SRC-037)
- **CB-FIND-017-10 — Turkcell telesekreter:** Cevap yok ve ulaşılamama için ayrı sesli mesaj yönlendirmesi. (CB-SRC-128)
- **CB-FIND-017-11 — Turkcell çağrı bekletme:** Meşgulken ikinci çağrı uyarısı; servis ücretsiz olarak tarif edilmiş. (CB-SRC-129)
- **CB-FIND-017-12 — Turkcell Yönlendir:** Koşullu yönlendirme ve dolaşımda ayrı ücret riski; ürün maliyeti değil. (CB-SRC-130)
- **CB-FIND-017-13 — Türk Telekom mobil yönlendirme:** Meşgul, ulaşılamayan, cevaplanmayan ve kapalı telefon koşulları. (CB-SRC-131)
- **CB-FIND-017-14 — Türk Telekom mobil telesekreter:** Meşgul yönlendirmesi bekletme kapalıyken; standart 20 saniye yönlendirme süresi; mesaj ücretleri ayrıdır. (CB-SRC-132)
- **CB-FIND-017-15 — Vodafone telesekreter:** Kapalı telefon için varsayılan telesekreter tanımlanabildiği açıklanıyor. (CB-SRC-133)
- **CB-FIND-017-16 — Vodafone Kim Bu:** Koşullu yönlendirmelerden SMS bildirimi; abonelikli ücretli servis, zorunlu bağımlılık yasak. (CB-SRC-134)
- **CB-FIND-017-17 — Vodafone meşgulken gelen arama:** Operatör blogunda çağrı bekletme açıklanıyor; kesin hat aktivasyon sözleşmesi değil. (CB-SRC-135)
- **CB-FIND-017-18 — AOSP IMS entitlement:** Android 12 TS.43 kapsamı; sistem/operatör entitlement, uygulama için dış API eklenmez. (CB-SRC-136)
- **CB-FIND-017-19 — TelephonyManager handle mapping:** PhoneAccountHandle ile subscription eşlemesi API belgelerinde mevcut; izin ve invalid ID sınırları incelenmeli. (CB-SRC-137)
- **CB-FIND-017-20 — STIR Türkiye:** Üç operatör için uçtan uca STIR/SHAKEN kapsamı, attestation veya handset delivery doğrulanmadı. UNKNOWN; PASSED bile insan kimliği değil. (CB-SRC-005, CB-SRC-006, CB-SRC-052, CB-SRC-055, CB-SRC-056, CB-SRC-057, CB-SRC-107)
- **CB-FIND-017-21 — Hat izolasyonu:** Yerel çağrı hesabı + doğrulanmış abonelik bağlamı + consent revision + boot/session epoch + normalize numara; eşleme belirsizse sayaç/otomasyon kapalı. (CB-SRC-005, CB-SRC-006, CB-SRC-052, CB-SRC-055, CB-SRC-056, CB-SRC-057, CB-SRC-107)
- **CB-FIND-017-22 — Şebeke geçişi:** IMS/Wi-Fi/hücresel değişimi tek çağrının yeniden olaylanmasına yol açabilir; gerçek çağrı kimliği kanıtı yoksa dedup başarısız say ve zinciri geçersiz kıl. (CB-SRC-005, CB-SRC-006, CB-SRC-052, CB-SRC-055, CB-SRC-056, CB-SRC-057, CB-SRC-107)
- **CB-FIND-017-23 — Gerçek cevapsızlık:** RINGING görüldü + terminal MISSED + never active + tekil olay + hesap/izin/kimlik uygunluğu gerekir, ancak fiziksel ground truth yokken aday bile üretim yetkisi değildir. (CB-SRC-005, CB-SRC-006, CB-SRC-052, CB-SRC-055, CB-SRC-056, CB-SRC-057, CB-SRC-107)
- **CB-FIND-017-24 — SMS/voicemail:** Operatör bildirimleri, yönlendirme ve uzak cevaplar gerçek lokal cevapsızlık delili değildir. (CB-SRC-005, CB-SRC-006, CB-SRC-052, CB-SRC-055, CB-SRC-056, CB-SRC-057, CB-SRC-107)
- **CB-FIND-017-25 — OEM sınırı:** OriginOS/FuntouchOS ve EMUI/HarmonyOS ayrı; native HarmonyOS kapsam dışı, GMS/HMS zorunlu değil. 12 aile/16 model kapsamı korunur. (CB-SRC-114, CB-SRC-122, CB-SRC-125)
- **CB-FIND-017-26 — Çevrimdışı sınır:** VoWiFi için operatörün internet bağlantısı gerekir; uygulama INTERNET izni veya harici API gerektirmez. Şebeke yoksa normal manuel davranış. (CB-SRC-005, CB-SRC-006, CB-SRC-052, CB-SRC-055, CB-SRC-056, CB-SRC-057, CB-SRC-107)
- **CB-FIND-017-27 — Ücret güvenliği:** Roaming gelen çağrı ve yönlendirme ücretleri ürün altyapısından ayrıdır; belirsiz roaming bağlamı otomasyona izin vermez. (CB-SRC-005, CB-SRC-006, CB-SRC-052, CB-SRC-055, CB-SRC-056, CB-SRC-057, CB-SRC-107)
- **CB-FIND-017-28 — Servis çelişkisi:** Turkcell/TT HD ses ve operatörler arası kullanım ifadeleri kapsam/kalite ayrımı gerektirir; çapraz operatör HD/IMS kabulü UNKNOWN. (CB-SRC-005, CB-SRC-006, CB-SRC-052, CB-SRC-055, CB-SRC-056, CB-SRC-057, CB-SRC-107)

## Kaynaklar
- CB-SRC-005 [Call.Details](https://developer.android.com/reference/android/telecom/Call.Details) — VERIFIED; Resmî web belgesi; S008/S010 referans sayfası erişimi, S011/S012 arama özeti
- CB-SRC-006 [DisconnectCause](https://developer.android.com/reference/android/telecom/DisconnectCause) — VERIFIED; Resmî web belgesi; S008/S010 referans sayfası erişimi, S011/S012 arama özeti
- CB-SRC-037 [PhoneAccountHandle](https://developer.android.com/reference/android/telecom/PhoneAccountHandle) — VERIFIED; Resmî API metni doğrudan incelendi
- CB-SRC-052 [BTK 2016 CLI Kurul Kararı](https://www.btk.gov.tr/duyurular/arayan-hat-bilgisi-cli-kullanimina-iliskin-usul-ve-esaslar-a-iliskin-kurul-karari) — VERIFIED; Direct official announcement; English redirect; 2016/DK/482
- CB-SRC-055 [Turkcell VoLTE/VoWiFi](https://www.turkcell.com.tr/servisler/arama-fatura-tl/hd-ses-ve-video-arama) — VERIFIED; Direct operator service page
- CB-SRC-056 [Türk Telekom VoLTE/VoWiFi](https://bireysel.turktelekom.com.tr/dijital-servisler/hd-gorusme-volte-ve-wifi-arama) — VERIFIED; Direct operator service page
- CB-SRC-057 [Vodafone VoWiFi](https://www.vodafone.com.tr/4-5g/vodafone-vowifi) — VERIFIED; Direct operator service page
- CB-SRC-058 [Vodafone VoLTE](https://www.vodafone.com.tr/4-5g/vodafone-volte) — VERIFIED; Direct operator service page
- CB-SRC-107 [Pixel dual SIM](https://support.google.com/pixelphone/answer/9449293/how-to-use-dual-sims-on-your-google-pixel-phone) — VERIFIED; turn151312view7
- CB-SRC-114 [vivo V40 TR specs](https://www.vivo.com/tr/products/param/v40) — VERIFIED; turn151312view4; turn971284view12
- CB-SRC-122 [Huawei Pura 70 China support](https://consumer.huawei.com/cn/support/pura70series/) — VERIFIED; turn175217view1
- CB-SRC-125 [Huawei older OS app compatibility](https://consumer.huawei.com/cn/support/content/zh-cn00445315/) — VERIFIED; turn386043view6
- CB-SRC-128 [Turkcell telesekreter](https://www.turkcell.com.tr/destek/servisler-ve-internet/servisler/hattimi-telesekretere-nasil-yonlendirebilirim) — VERIFIED; turn982495view0
- CB-SRC-129 [Turkcell çağrı bekletme](https://www.turkcell.com.tr/servisler/arama-fatura-tl/cagri-bekletme) — VERIFIED; turn982495view4
- CB-SRC-130 [Turkcell Yönlendir](https://www.turkcell.com.tr/servisler/arama-fatura-tl/yonlendir) — VERIFIED; turn982495view5
- CB-SRC-131 [Türk Telekom mobil yönlendirme](https://bireysel.turktelekom.com.tr/dijital-servisler/arama-servisleri/cagri-yonlendirme) — VERIFIED; turn982495view1
- CB-SRC-132 [Türk Telekom mobil telesekreter](https://bireysel.turktelekom.com.tr/dijital-servisler/tum-hizmet-servisleri/cepte-telesekreter) — VERIFIED; turn982495view3
- CB-SRC-133 [Vodafone telesekreter](https://www.vodafone.com.tr/servisler/telesekreter-servisi) — VERIFIED; turn982495view2
- CB-SRC-134 [Vodafone Kim Bu](https://www.vodafone.com.tr/servisler/kim-bu) — VERIFIED; turn982495view6
- CB-SRC-135 [Vodafone meşgulken gelen arama](https://www.vodafone.com.tr/mobil-hat/blog/telefon-mesgulken-gelen-aramalari-nasil-gorebilirim) — PARTIALLY_VERIFIED; turn982495search16
- CB-SRC-136 [AOSP IMS entitlement](https://source.android.com/docs/core/connect/ims-service-entitlement) — PARTIALLY_VERIFIED; turn982495search0
- CB-SRC-137 [TelephonyManager handle mapping](https://developer.android.com/reference/android/telephony/TelephonyManager.html) — PARTIALLY_VERIFIED; turn982495search1

## Kabul planı
48 operatör/senaryo, 48 model/operatör profili, 9 sıralı hat çifti; hepsi NOT_RUN. Her fiziksel oturumda exact SKU, OS/API, ROM/CSC, firmware, patch, dialer, SIM/eSIM, abonelik profili, IMS, roaming, çağrı yönlendirme ve bekletme durumları kayıt altına alınır; kişisel numara/IMEI/çağrı içeriği kaydedilmez. İki test hattı ve iki uçta bağımsız gözlem; üçüncü hat gerekirse, gerçek cihazda kullanıcı onayı ve maliyet kontrolü ile. Üretim kodu yok.
OEM04 yalnızca Türkiye operatör ve hat ayrımı PLAN teslimi açısından PASS; CALL04, OEM05, API05 OPEN. STIR dağıtımı UNKNOWN; birincil cihaz UNKNOWN. Guardian 3/300/5 öneri; varsayılan kapalı, normal manuel UI; fail-closed/no retry/no blind restore/no global ring write/no parallel playback. 12 aile/16 model bölgesi ve 244 OEM hücresi tarihsel. AUDIO01–05 belgesel PASS. 19683/1/0 tarihsel Guardian/OEM model sınırı korunur. Native HarmonyOS hariç, OriginOS/FuntouchOS ve EMUI/HarmonyOS ayrıdır.

## Zero Cost
8 maliyet kalemi NOT_VERIFIED; 0 TL hedef gerçek kanıt değildir; operator, cihaz ve Wi-Fi hizmeti maliyetleri ayrı. Hiçbir zorunlu ücretli/ücretsiz kota tabanlı dış hizmet veya reklam SDK seçilmedi. ZERO_COST_NOT_VERIFIED/BLOCKED.

## QA ve ilerleme
26/26 gerçek statik belge/şema kontrolü; ürün testi 0; 48 yeni ürün adayı NOT_RUN. 19/50 kriter, %53.6 ağırlıklı belge teslimatı, 17/24 yerel araştırma turu. 12 açık risk/5 kritik, nihai araştırma ve kanon kabulü %0; devir ve yayın BLOCKED. Kaynak toplam 137: {'VERIFIED': 112, 'PARTIALLY_VERIFIED': 25}; API 217 tarihsel. Ham kaynak HTML snapshot saklanmadı; kısmi kaynaklar yeniden açılmalı. Drive yükleme bu dosyanın hazırlanması sırasında henüz doğrulanmadı.
