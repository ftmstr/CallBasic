# CALLBASIC TUR006 — 2026-12-06

Önceki 3 dosya Drive metadata SHA ve ham geri alım sonrası çalışma ortamı SHA eşleşti. 168/168 manifest ve CRC PASS. 169/169 tarihsel dosya korundu.

# TUR006 — Çağrı sonlandırma ve gerçek cevapsızlık

Mimari B korunur. Belgesel sonuç: MISSED, MISSED_TYPE ve USER_MISSED_NO_ANSWER birlikte dahi arayanın kapatmasını veya operatör yönlendirmesini kesin dışlamaz. Telefon sahibinin niyeti API ile okunamaz. Bu nedenle hiçbir güncel kanıt kombinasyonu üretim sayacına artış yetkisi vermez. Gerçek cevapsızlık CB-RISK-002 OPEN. CALL-02 yalnız belge tablosu olarak PASS; CALL-03/04/05 ve API05 OPEN.

## Sonlandırma kodları (CB-SRC-006)
- UNKNOWN (0, API 23): Bilinmeyen neden; artış 0.
- ERROR (1, API 23): Hata; şebeke sorunu dahil; artış 0.
- LOCAL (2, API 23): Yerel kullanıcı işlemi; artış 0.
- REMOTE (3, API 23): Aktif çağrıda uzak taraf kapatması veya giden çağrıda cevap yok; artış 0.
- CANCELED (4, API 23): İptal; aktör kesin değil; artış 0.
- MISSED (5, API 23): Gelen çağrıya yanıt yok; erken kapatma ayrımı açık; artış 0.
- REJECTED (6, API 23): Gelen çağrının kullanıcı tarafından reddi; artış 0.
- BUSY (7, API 23): Karşı taraf meşgul; artış 0.
- RESTRICTED (8, API 23): Arama kısıtlaması; artış 0.
- OTHER (9, API 23): Diğer neden; artış 0.
- CONNECTION_MANAGER_NOT_SUPPORTED (10, API 23): Bağlantı yöneticisi desteklemiyor; sistem yeniden deneyebilir; artış 0.
- ANSWERED_ELSEWHERE (11, API 25): Başka cihazda cevaplandı; artış 0.
- CALL_PULLED (12, API 25): Başka cihaza çekildi; artış 0.

## Neden stringleri
- REASON_EMERGENCY_CALL_PLACED (API 30): Acil arama nedeniyle yerel çağrı sonlandırma.
- REASON_EMULATING_SINGLE_CALL (API 31): IMS konferans temsili değişimi; iç iletişim, kullanıcıya gösterilmez.
- REASON_IMS_ACCESS_BLOCKED (API 31): IMS erişimi engelli.
- REASON_WIFI_ON_BUT_WFC_OFF (API 31): Hücresel servis yok ve Wi-Fi arama kapalı.

## MISSED_REASON (CB-SRC-015, API31)
- MISSED_REASON_NOT_MISSED (0): Varsayılan değer; MISSED satırında pozitif kanıt değil.
- AUTO_MISSED_EMERGENCY_CALL (1): Acil çağrı nedeniyle sistem reddi.
- AUTO_MISSED_MAXIMUM_RINGING (2): Çalma kapasitesi dolu.
- AUTO_MISSED_MAXIMUM_DIALING (4): Arama kapasitesi dolu.
- USER_MISSED_NO_ANSWER (65536): Cevap verilmedi işareti; neden ve süre kesin değil.
- USER_MISSED_SHORT_RING (131072): Kısa çalma.
- USER_MISSED_DND_MODE (262144): DND nedeniyle sessiz.
- USER_MISSED_LOW_RING_VOLUME (524288): Düşük zil sesi.
- USER_MISSED_NO_VIBRATE (1048576): Titreşim yok.
- USER_MISSED_CALL_SCREENING_SERVICE_SILENCED (2097152): Screening sessizleştirdi.
- USER_MISSED_CALL_FILTERS_TIMEOUT (4194304): Filtre zaman aşımı.

## CallLog türleri
- INCOMING_TYPE (1, API 1): Cevaplanan gelen.
- OUTGOING_TYPE (2, API 1): Giden.
- MISSED_TYPE (3, API 1): Cevapsız kaydı; tek başına yetersiz.
- VOICEMAIL_TYPE (4, API 21): Sesli mesaj kaydı.
- REJECTED_TYPE (5, API 24): Kullanıcı reddi.
- BLOCKED_TYPE (6, API 24): Otomatik engel.
- ANSWERED_EXTERNALLY_TYPE (7, API 25): Başka cihazda cevap.

## Kanıt senaryoları
- Gerçek şebeke zaman aşımı: RINGING→DISCONNECTED/MISSED; MISSED_TYPE + NO_ANSWER olası. Operatör kaynaklı kesin bitiş doğrulanmadı; aday. NOT_RUN.
- Erken kapatma: MISSED ve SHORT_RING olası; REMOTE zorunlu değil. Ayırım garantisi yok. NOT_RUN.
- Uzun süre sonra arayan kapatır: MISSED + NO_ANSWER ile aynı görünebilir. Süre tek başına ispat değil. NOT_RUN.
- Bilinçli ret: REJECTED/REJECTED_TYPE veya yerel ret olayı. Dışla ve sıfırla. NOT_RUN.
- Manuel cevap: ACTIVE/INCOMING_TYPE veya bağlanma kanıtı. Dışla ve sıfırla. NOT_RUN.
- Meşgul veya eşzamanlı çağrı: BUSY, kapasite bitleri, başka çağrı. Dışla. NOT_RUN.
- DND/sessiz/filtre: DND, LOW_RING_VOLUME, NO_VIBRATE, SCREENING_SILENCED, FILTERS_TIMEOUT. Dışla; kullanıcı ayarını değiştirme. NOT_RUN.
- Acil çağrı: AUTO_MISSED_EMERGENCY_CALL/LOCAL + acil neden. Dışla; sistem yolu. NOT_RUN.
- Engellenen çağrı: BLOCKED_TYPE; BLOCK_REASON. Dışla. NOT_RUN.
- Doğrudan sesli mesaj: BLOCK_REASON_DIRECT_TO_VOICEMAIL/VOICEMAIL_TYPE. Dışla; mesaj erişimi yok. NOT_RUN.
- Şebeke yönlendirme: Yerel RINGING veya kesin bitiş olmayabilir. Bilinmiyor; dışla. NOT_RUN.
- Şebeke kaybı/IMS/WFC: ERROR/RESTRICTED/OTHER veya ilgili neden. Dışla. NOT_RUN.
- Başka cihazda cevap: ANSWERED_ELSEWHERE / ANSWERED_EXTERNALLY_TYPE. Dışla. NOT_RUN.
- Başka cihaza çekilme: CALL_PULLED. Dışla. NOT_RUN.
- Simüle zil veya audio processing: STATE_SIMULATED_RINGING. Dışla. NOT_RUN.
- Yön belirsiz/giden: DIRECTION_UNKNOWN/OUTGOING. Dışla. NOT_RUN.
- Çağrı kaydı yok/gecikmeli: READ_CALL_LOG yok veya kayıt henüz görünmüyor. Bekleyen kanıt; sonraki çağrı için geriye dönük izin yok. NOT_RUN.
- Çelişkili kayıt: MISSED + ACTIVE/REJECTED veya birden fazla eşleşme. Dışla ve sıfırla. NOT_RUN.
- Servis yeniden bağlanması/ölüm: Eksik başlangıç veya son olay. Dışla ve sıfırla. NOT_RUN.
- Tekrarlanan olay: Aynı oturum içi kimlik. Bir kez işle; çift sayım yok. NOT_RUN.
- SIM/hesap çakışması: AccountHandle veya satır korelasyonu belirsiz. Dışla; çapraz SIM birleştirme yok. NOT_RUN.
- Bilinmeyen bit/kod: Yeni veya OEM özel değer. Dışla. NOT_RUN.
- İzin/rol kaybı: CB-PERM-008 veya ROLE_DIALER kaybı. Okumayı durdur; bekleyen kanıt geçersiz. NOT_RUN.

## Politika
- incoming direction; ordinary managed cellular audio only
- complete local ringing lifecycle; no ACTIVE/HOLDING/answer/reject/cancel evidence
- terminal DISCONNECTED and consistent MISSED cause
- if justified and authorized: uniquely correlated MISSED_TYPE and NO_ANSWER only, no contrary/unknown bits
- independent validated device/carrier evidence excluding early/late caller hangup, voicemail and forwarding
- all Guardian/consent/identity/role/device gates pass
- onCallAdded snapshot; register callback; do not assume past lifecycle was observed
- onStateChanged and onDetailsChanged are separate; terminal state not necessarily final callback
- onCallDestroyed final notification guidance; onCallRemoved stop UI/listeners; missing terminal evidence invalidates candidate
- duplicates and conflicting evidence cannot increment; stale callbacks never resurrect
- monotonic timing only; wall timestamps for correlation only; reboot/role loss/uncertainty resets affected sequence
- READ_CALL_LOG conditional; active role, actual grant and platform allowlist + distribution policy; no permission expansion automatically
- only relevant minimal fields TYPE, MISSED_REASON, DATE, account and number presentation/identifier when needed; no voicemail content, transcripts or bulk histories
- getCreationTimeMillis matches call log DATE per docs; not unique alone; account and number alone not unique
- DURATION is call duration not a documented ring-duration guarantee; zero is not proof
- no claim of write timing or guaranteed one-to-one link; no ambiguous match, no retrospective authorization
- no raw real phone numbers in archives; no WRITE_CALL_LOG or voicemail permissions

## Kaynaklar ve sınırlar
- CB-SRC-001: onCallRemoved; oturum ve dinleyici sonu; https://developer.android.com/reference/android/telecom/InCallService
- CB-SRC-002: STATE_SIMULATED_RINGING, getState deprecated; https://developer.android.com/reference/android/telecom/Call
- CB-SRC-005: getDisconnectCause, direction, connect/creation timestamps; https://developer.android.com/reference/android/telecom/Call.Details
- CB-SRC-006: 13 kod, 4 neden, getCode; https://developer.android.com/reference/android/telecom/DisconnectCause
- CB-SRC-013: onDetailsChanged, onCallDestroyed final event; https://developer.android.com/reference/android/telecom/Call.Callback
- CB-SRC-015: 7 tür, 10 bit/0 default, DATE/DURATION/account; https://developer.android.com/reference/android/provider/CallLog.Calls
- CB-SRC-034/035: pinned AOSP arama özeti; doğrudan erişim başarısız, PARTIALLY_VERIFIED. GitHub yok. Ham web snapshot yok. Emülatör ve fiziksel test yok.

## QA ve ilerleme
{"files": 189, "manifest": 188, "checks": 29, "sources": {"VERIFIED": 24, "PARTIALLY_VERIFIED": 11}, "apis": {"VERIFIED": 111, "PARTIALLY_VERIFIED": 2}, "qa": 55, "zip_size": 272888, "zip_sha": "4f817aa09ec40f8537ecd5d5e0e8f4207c2b860d122a1b9a8183df3bee9c9a3b"}

42 tarihsel QA + 55 aday NOT_RUN; 12 açık risk/5 kritik. 7/50 PASS, 43 OPEN, %22,4 ağırlıklı belge teslimatı; CALL02 +2,8. Fiziksel, emülatör, üretim ve devir yok.

Drive kapanışı dış PROJECT_STATE v0.6.0 ile. TUR007 yalnız şartname FSM; pozitif üretim yolu kapalı.
