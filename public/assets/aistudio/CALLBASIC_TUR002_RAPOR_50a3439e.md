# CALLBASIC TUR002 — 2026-12-06

Kanon 0.1.0 → 0.2.0; CANON_IN_PROGRESS. Canlı Drive listesinde daha ileri tur yok; üç önceki dosya sağlayıcı SHA256 ve yerel hash eşleşti. Eski ZIP CRC ve 80/80 manifest PASS.

## Bulgular
- CB-FIND-002-01 [CB-SRC-001] InCallService, varsayılan dialer ve sistem bağlı servis; üçüncü taraf fiziksel wearable companion yolu ayrı belgelenmiş, CallBasic için yetki dolanma yolu değildir. Açık: TUR004/005.
- CB-FIND-002-02 [CB-SRC-002] Call.answer yalnız STATE_RINGING çağrı için bir istek; ACTIVE olayından önce cevap kesinleşmiş sayılmaz. Açık: TUR003/007.
- CB-FIND-002-03 [CB-SRC-003] acceptRingingCall API26, API29 deprecated; ANSWER_PHONE_CALLS veya MODIFY_PHONE_STATE şartı; mimari A sürdürülebilirliği açık. Açık: TUR003/004.
- CB-FIND-002-04 [CB-SRC-004] Screening yanıtı 5 saniye; rehberdeki aramalar READ_CONTACTS yoksa genellikle kapsam dışı; filtre API cevaplama API değildir. Açık: TUR005.
- CB-FIND-002-05 [CB-SRC-005] Call.Details.getState API31, direction API29, doğrulama API30, getId API35 ve reboot boyunca kalıcı değil. Açık: TUR006/007/009.
- CB-FIND-002-06 [CB-SRC-006] MISSED kodu cevapsız gelen çağrı anlamındadır; OEM/operatör erken kapatma ayrımı kanıtlanmadı. Açık: TUR006.
- CB-FIND-002-07 [CB-SRC-015] MISSED_REASON API31 sistem kaynaklı ve kullanıcı kaynaklı kaçırmaları ayıran etkenler sunar; kısa zil göstergesi dahi kesin arayan niyeti değildir. Açık: TUR006.
- CB-FIND-002-08 [CB-SRC-001] API34 endpoint değişikliği yalnız geçerli listeden istenir; istek sonucu ve güncel rota farklı kanıtlardır. Açık: TUR011.
- CB-FIND-002-09 [CB-SRC-007] Sabit ses politikası setStreamVolume etkisini kaldırabilir; fiziksel güvenli seviye çıkarılamaz. Açık: TUR012.
- CB-FIND-002-10 [CB-SRC-009] Varsayılan dialer ACTION_DIAL ve tam gelen/aktif UI sağlar; acil aramada sistemin ön yüklü dialer yolu korunur. Açık: TUR004.
- CB-FIND-002-11 [CB-SRC-016] Monoton zaman aralığı için elapsedRealtime belgesel aday; yeniden başlatma sonrası geçersiz. Açık: TUR007.
- CB-FIND-002-12 [CB-SRC-017] MODIFY_AUDIO_SETTINGS normal izin; bu izin OEM/rota kontrolü veya ses güvenliği garantisi değildir. Açık: TUR005/012.

## Resmî kaynaklar
- CB-SRC-001: https://developer.android.com/reference/android/telecom/InCallService (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-002: https://developer.android.com/reference/android/telecom/Call (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-003: https://developer.android.com/reference/android/telecom/TelecomManager (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-004: https://developer.android.com/reference/android/telecom/CallScreeningService (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-005: https://developer.android.com/reference/android/telecom/Call.Details (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-006: https://developer.android.com/reference/android/telecom/DisconnectCause (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-007: https://developer.android.com/reference/android/media/AudioManager (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-008: https://developer.android.com/reference/android/telecom/CallEndpoint (PARTIALLY_VERIFIED; tarihsel kayıt korunur)
- CB-SRC-009: https://developer.android.com/develop/connectivity/telecom/dialer-app (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-010: https://developer.android.com/reference/android/app/role/RoleManager (PARTIALLY_VERIFIED; tarihsel kayıt korunur)
- CB-SRC-011: https://support.google.com/googleplay/android-developer/answer/10208820 (PARTIALLY_VERIFIED; tarihsel kayıt korunur)
- CB-SRC-012: https://developer.android.com/about/versions/14/behavior-changes-14 (PARTIALLY_VERIFIED; tarihsel kayıt korunur)
- CB-SRC-013: https://developer.android.com/reference/android/telecom/Call.Callback (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-014: https://developer.android.com/reference/android/telecom/CallAudioState (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-015: https://developer.android.com/reference/android/provider/CallLog.Calls (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-016: https://developer.android.com/reference/android/os/SystemClock (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-017: https://developer.android.com/reference/android/Manifest.permission (VERIFIED; tarihsel kayıt korunur)
- CB-SRC-018: https://developer.android.com/reference/android/telecom/CallEndpointException (PARTIALLY_VERIFIED; tarihsel kayıt korunur)

## QA ve açıklar
18/18 statik PASS; 105/105 manifest PASS; CRC PASS; 81 tarihsel dosya bayt düzeyinde mevcut (değişen 17 dosya HISTORY/TUR001 altında korunur). 42 tarihsel ürün QA ve 6 aday NOT_RUN. 12 risk/5 kritik açık. Türkiye STIR, erken kapatma ayrımı, kilit ekranı, cihaz modeli ve ses güvenliği çözülmedi. Mimari B yalnız aday. GitHub, üretim kodu, APK/AAB, emülatör ve fiziksel test yok.

## İlerleme
50 araştırma alt kriteri, 4 PASS/46 OPEN; ağırlıklı belge teslimatı %12,4 (eşit alt ağırlık önerisi); nihai araştırma/kanon/devir/ürün kabulü %0. Tur bazlı 2/24.

## Arşiv
ZIP: CALLBASIC_MASTER_CANON_v0.2.0.zip; 112632 bayt; 106 dosya; SHA256 9e8a5f20ef6d2a2c8088e0f9c36600d75f7e9bac4ce5dff019db610ab760c59a. Bu rapor paketleme anında oluşturuldu, Drive yükleme ve kapanış teyidi ayrı PROJECT_STATE kaydına yazılacak.

## Devam
TUR003: Otomatik cevaplama API'leri, sürüm ve izin sınırları, legacy ve modern yolların belgesel ayrımı. Önce canlı ileri tur kontrolü.
