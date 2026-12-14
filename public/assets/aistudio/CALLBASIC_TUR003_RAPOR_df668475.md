# CALLBASIC TUR003 — 2026-12-06

Kanon 0.2.0 → 0.3.0. Belgesel araştırma. Önceki 3 ham dosya SHA-256 eşleşti; 105/105 eski manifest ve CRC PASS. 106/106 tarihsel dosya aktif veya HISTORY/TUR002 altında bayt düzeyinde korunmuştur.

# TUR003 — Otomatik cevaplama API araştırması

Belgesel kapsam; üretim, emülatör ve fiziksel test yapılmadı.

- CB-FIND-003-01 [CB-SRC-002] Call.answer API23, void; belirli STATE_RINGING çağrısına yönelik talep, kendi başına başarı değil. Açık: TUR007; fiziksel kabul.
- CB-FIND-003-02 [CB-SRC-003] İki acceptRingingCall overload API26/29 deprecated; çağrı kimliği parametresi bulunmaz. Açık: TUR004.
- CB-FIND-003-03 [CB-SRC-003] Parametresiz legacy yöntem gelen video durumunu kabul edebilir; normal sesli çağrı kapsamıyla uyumsuz. Açık: TUR004.
- CB-FIND-003-04 [CB-SRC-017] ANSWER_PHONE_CALLS dangerous API26; MODIFY_PHONE_STATE üçüncü taraf için değil. Açık: TUR005.
- CB-FIND-003-05 [CB-SRC-017] BIND_INCALL_SERVICE API23 sistem bağlanma koruması; signature|privileged, sıradan runtime izni değil. Açık: TUR005.
- CB-FIND-003-06 [CB-SRC-010] API29 rol mevcudiyeti, sahipliği ve kullanıcı tarafından rol verilmesi ayrı kavramlar. Açık: TUR004/005.
- CB-FIND-003-07 [CB-SRC-003] ACTION_CHANGE_DEFAULT_DIALER API23; Q itibarıyla desteklenmez. Açık: TUR004.
- CB-FIND-003-08 [CB-SRC-001] Dialer ACTION_DIAL ve gelen/aktif UI şartları; null binding sistem fallback, rol şartı kaybında rol kaldırılır; acil arama ön yüklü dialer. Açık: TUR004/005.
- CB-FIND-003-09 [CB-SRC-013] onStateChanged durum gözlemi; ACTIVE tek başına cevabı hangi aktörün başlattığını veya sesin doğruluğunu ispatlamaz. Açık: TUR007/010.
- CB-FIND-003-10 [CB-SRC-001] onCallRemoved ve getCalls servis oturumu kapsamındadır; eski çağrı nesnesi geçersiz sayılmalı. Açık: TUR007.
- CB-FIND-003-11 [CB-SRC-002] STATE_SIMULATED_RINGING API30 ağda zaten aktif çağrıyı ifade eder; normal gelen zil sayılmaz. Açık: TUR006.
- CB-FIND-003-12 [CB-SRC-005] getVideoState API23; video, RTT ve belirsiz çağrı türü otomatik kapsam dışı (ürün güvenlik önerisi). Açık: TUR004/010.
- CB-FIND-003-13 [CB-SRC-019] VideoProfile ses/video ayrımına yardımcıdır; fiziksel kamera veya mikrofon güvenliği kanıtı değildir. Açık: TUR010.
- CB-FIND-003-14 [CB-SRC-020] CallControl.answer API34 ayrı çağrı kontrol sözleşmesi; addCall ile uygulamanın eklediği çağrıya ilişkin, hücresel çağrı devralma yetkisi değildir. Açık: TUR004.
- CB-FIND-003-15 [CB-SRC-004] Screening allow/silence/disallow; çağrı cevaplama aracı değil. Açık: TUR005.
- CB-FIND-003-16 [CB-SRC-021] FEATURE_TELEPHONY_CALLING API33 cihaz özellik sinyalidir; SIM/operatör/OEM gerçek uyumu çıkarılamaz. Açık: TUR015–017.

## Sonuç
Mimari B yalnız aday; legacy yöntemi otomatik fallback olarak kabul etme önerilmez. Türkiye STIR, cevapsızlık, uyarı/iptal, cihaz ve ses güvenliği açık. API05 tamamlanmış sayılmadı. Kaynakların URL ve metot bulguları tutuldu; ham web snapshot yok.

## Kaynaklar
- CB-SRC-001: https://developer.android.com/reference/android/telecom/InCallService — VERIFIED
- CB-SRC-002: https://developer.android.com/reference/android/telecom/Call — VERIFIED
- CB-SRC-003: https://developer.android.com/reference/android/telecom/TelecomManager — VERIFIED
- CB-SRC-004: https://developer.android.com/reference/android/telecom/CallScreeningService — VERIFIED
- CB-SRC-005: https://developer.android.com/reference/android/telecom/Call.Details — VERIFIED
- CB-SRC-006: https://developer.android.com/reference/android/telecom/DisconnectCause — VERIFIED
- CB-SRC-007: https://developer.android.com/reference/android/media/AudioManager — VERIFIED
- CB-SRC-008: https://developer.android.com/reference/android/telecom/CallEndpoint — PARTIALLY_VERIFIED
- CB-SRC-009: https://developer.android.com/develop/connectivity/telecom/dialer-app — VERIFIED
- CB-SRC-010: https://developer.android.com/reference/android/app/role/RoleManager — PARTIALLY_VERIFIED
- CB-SRC-011: https://support.google.com/googleplay/android-developer/answer/10208820 — PARTIALLY_VERIFIED
- CB-SRC-012: https://developer.android.com/about/versions/14/behavior-changes-14 — PARTIALLY_VERIFIED
- CB-SRC-013: https://developer.android.com/reference/android/telecom/Call.Callback — VERIFIED
- CB-SRC-014: https://developer.android.com/reference/android/telecom/CallAudioState — VERIFIED
- CB-SRC-015: https://developer.android.com/reference/android/provider/CallLog.Calls — VERIFIED
- CB-SRC-016: https://developer.android.com/reference/android/os/SystemClock — VERIFIED
- CB-SRC-017: https://developer.android.com/reference/android/Manifest.permission — VERIFIED
- CB-SRC-018: https://developer.android.com/reference/android/telecom/CallEndpointException — PARTIALLY_VERIFIED
- CB-SRC-019: https://developer.android.com/reference/android/telecom/VideoProfile — VERIFIED
- CB-SRC-020: https://developer.android.com/reference/android/telecom/CallControl — VERIFIED
- CB-SRC-021: https://developer.android.com/reference/android/content/pm/PackageManager — VERIFIED

## QA
20/20 statik kontrol PASS, ZIP CRC PASS, 124/124 manifest PASS. 42 tarihsel ürün testi ve 14 aday NOT_RUN; 12 açık risk/5 kritik korunur. 21 kaynak, 45 API. 50 kriter 4 PASS/46 OPEN, ağırlıklı %12,4; tur 3/24. GitHub, üretim, emülatör, fiziksel test ve APK/AAB yok.

## Arşiv
ZIP CALLBASIC_MASTER_CANON_v0.3.0.zip; 144397 bayt; 125 dosya; SHA256 0bb05f3c5a03bb4fbb5c78ca339f9a1b2944a17fcfd004adf4d46d6fefa07a9f. Drive geri okuma kapanışı dış sürümlü PROJECT_STATE ile yapılacak.

## Sonraki tur
TUR004 A/B mimari karşılaştırması; önce canlı ileri tur ve ham arşiv doğrulaması. Mimari B aday; kesin seçim ve minSdk açık.
