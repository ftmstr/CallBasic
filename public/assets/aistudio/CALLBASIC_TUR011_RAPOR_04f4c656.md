# CALLBASIC TUR011 — 2026-12-09

## Kapsam ve karar
Mimari B, Guardian, 3/300/5 önerileri, normal manuel UI ve varsayılan kapalı korunur. Şu anda otomatik cevaplama, sayaç, rota ve ses yazımı yetkisi yok. API34 modern Telecom yaklaşımı araştırma tabanı; API23–33 legacy yalnız manuel UI uyumluluk önerisi, başarısız modern isteğe fallback yok. API37 yeni istek callback'i ek araştırma sinyali; nihai Android destek/minSdk/targetSdk kararı değil.

API34 listeden gelen endpoint kullanılır; kendimiz endpoint üretmeyiz. Tek uygun aktif normal hücresel çağrı, doğrulanmış otomatik cevap sahipliği (ACTIVE tek başına yeterli değil), rol/onay/Guardian ve aksesuar güvenliği gereklidir. İstek sonucu, gerçek rota callback ve getter ayrı. Aynı oturumda tam endpoint type/ID, güncel liste, fresh event, sonucu ve yeniden okunan snapshot eşleşir; iki olay sırası varsayılmaz. Zaten speaker ise yeni istek yok; sahiplik veya gain yetkisi çıkarılmaz. API37 onCallEndpointRequested sadece istek; son rota olmayabilir. Endpoint callback Call parametresi taşımaz, çoklu çağrıda per-call garanti yok. Haricî değişim, manuel seçim, ikinci çağrı, hold, emergency, role loss, cancel, mute, timeout ve session loss otomasyonu iptal eder; geç callback yeniden yetki vermez. İstek geri alınabilirliği ve atomik platform commit kanıtlanmadı; retry/fallback yok. Normal görüşme kesilmez. Eski CallAudioState availability mask ile gerçek route ayrılır. Modern SPEAKER=4, legacy SPEAKER=8; legacy 4 WIRED. getRoute tam 8 dışında veya null/karma ise güvenli speaker kanıtı yok. Bluetooth isteğinde farklı cihaza rota mümkün. Aksesuarlar (BT, kablolu/USB, hearing aid, streaming) korunur; belirsiz durumda switch/gain yok. AudioManager setCommunicationDevice/SCO/setMode/setSpeakerphoneOn ile Telecom rota zorlanmaz. Donanım türü ve Telecom enum ayrı. Hoparlör rota teyidi fiziksel ses basıncı, yakın kulak, ortam gizliliği veya güvenli gain ispatı değil; TUR012 açık. Zaman aşımı süresi ölçüm bekler; sabit değer uydurulmadı. İptal/manuel değişiklikten sonra otomatik reassert/restore yok; gerçek geri yükleme politikası TUR012.

## Resmî kanıt ve yeniden doğrulama
- CB-SRC-001 https://developer.android.com/reference/android/telecom/InCallService — satır 2628–2677, 2714–2747, 2790–2800, 2822–2879: API34 liste/istek/güncel rota; API23 eski yol; API28 Bluetooth; API37 istek bildirimi yalnız istek, nihai rota değil.
- CB-SRC-008 https://developer.android.com/reference/android/telecom/CallEndpoint — satır 1942–2000, 2021–2034, 2071–2107: Altı tür ve cihaz içi endpoint kimliği; kimliğin oturumlar arası kalıcılığı kanıtlanmadı.
- CB-SRC-014 https://developer.android.com/reference/android/telecom/CallAudioState — satır 1944–2002, 2090–2147: Eski rota bit maskesi, etkin rota, Bluetooth cihazları ve mute ayrı.
- CB-SRC-018 https://developer.android.com/reference/android/telecom/CallEndpointException — satır 9306–9345, 9387–9399: Dört API34 hata kodu ve getCode.
- CB-SRC-007 https://developer.android.com/reference/android/media/AudioManager — satır 4518–4564, 4689–4700, 4596–4602: İletişim cihazı seçimi ve kabul sonucu; Telecom dışı zorlayıcı fallback seçilmedi.
- CB-SRC-067 https://developer.android.com/reference/android/os/OutcomeReceiver — satır 1898–1920: API31 async result/error, endpoint API34 ayrı.
- CB-SRC-068 https://developer.android.com/reference/android/media/AudioDeviceInfo — satır 2004–2059,2070–2078,2168–2176: BLE kulaklık, SCO, A2DP, işitme cihazı ve dahili speaker ayrı donanım türleri; Telecom enumlarıyla karıştırılmaz.

TUR011 dar kapsamlı doğrudan yeniden okuma ile CB-SRC-008/018 ve CB-API-010 PARTIALLY_VERIFIED→VERIFIED. Tarihsel kayıtlar HISTORY/TUR010 altında özgün baytlarla korunur. Ham web snapshot yok. Diğer tarihsel kaynak durumları değiştirilmedi.

## Senaryolar
- CB-ROUTE-011-01 Modern list missing — ABORT; ürün NOT_RUN
- CB-ROUTE-011-02 Speaker not in available list — ABORT; ürün NOT_RUN
- CB-ROUTE-011-03 Two indistinguishable speakers — ABORT; ürün NOT_RUN
- CB-ROUTE-011-04 Constructed endpoint or stale UUID — ABORT; ürün NOT_RUN
- CB-ROUTE-011-05 Already speaker observed — OBSERVE_NO_WRITE; ürün NOT_RUN
- CB-ROUTE-011-06 Success callback only — WAIT_NO_GAIN; ürün NOT_RUN
- CB-ROUTE-011-07 Current speaker callback only after request — WAIT_NO_GAIN; ürün NOT_RUN
- CB-ROUTE-011-08 Result then matching event and fresh getter — HYPOTHETICAL_ROUTE_CANDIDATE; ürün NOT_RUN
- CB-ROUTE-011-09 Event then success and fresh getter — HYPOTHETICAL_ROUTE_CANDIDATE; ürün NOT_RUN
- CB-ROUTE-011-10 Result and event but getter differs — ABORT; ürün NOT_RUN
- CB-ROUTE-011-11 Endpoint gone before confirm — ABORT; ürün NOT_RUN
- CB-ROUTE-011-12 Error 1 endpoint missing — ABORT; ürün NOT_RUN
- CB-ROUTE-011-13 Error 2 request timeout — ABORT; ürün NOT_RUN
- CB-ROUTE-011-14 Error 3 competing request — ABORT; ürün NOT_RUN
- CB-ROUTE-011-15 Error 4 unknown failure — ABORT; ürün NOT_RUN
- CB-ROUTE-011-16 Unknown future error — ABORT; ürün NOT_RUN
- CB-ROUTE-011-17 Local deadline elapsed, late success — ABORT; ürün NOT_RUN
- CB-ROUTE-011-18 Old generation callback — IGNORE_STALE; ürün NOT_RUN
- CB-ROUTE-011-19 Duplicate callback — NO_DUPLICATE_WRITE; ürün NOT_RUN
- CB-ROUTE-011-20 Manual selects earpiece — ABORT; ürün NOT_RUN
- CB-ROUTE-011-21 Manual selects Bluetooth — ABORT; ürün NOT_RUN
- CB-ROUTE-011-22 Manual changes volume — ABORT; ürün NOT_RUN
- CB-ROUTE-011-23 Wired accessory inserted — ABORT; ürün NOT_RUN
- CB-ROUTE-011-24 Bluetooth accessory removed — ABORT; ürün NOT_RUN
- CB-ROUTE-011-25 Hearing aid connected or unknown — ABORT; ürün NOT_RUN
- CB-ROUTE-011-26 Streaming or remote audio — ABORT; ürün NOT_RUN
- CB-ROUTE-011-27 Another active/held/ringing call — ABORT; ürün NOT_RUN
- CB-ROUTE-011-28 Consent or role loss — ABORT; ürün NOT_RUN
- CB-ROUTE-011-29 Call ends before callback — ABORT; ürün NOT_RUN
- CB-ROUTE-011-30 Process restarted / new call — ABORT; ürün NOT_RUN
- CB-ROUTE-011-31 Legacy support mask contains speaker only — MANUAL_ONLY; ürün NOT_RUN
- CB-ROUTE-011-32 Legacy active route 4 wired — MANUAL_ONLY; ürün NOT_RUN
- CB-ROUTE-011-33 Legacy route 8 speaker — MANUAL_ONLY; ürün NOT_RUN
- CB-ROUTE-011-34 Legacy state null or combined route — MANUAL_ONLY; ürün NOT_RUN
- CB-ROUTE-011-35 API37 request callback only — WAIT_NO_GAIN; ürün NOT_RUN
- CB-ROUTE-011-36 Manual answer, no auto-answer provenance — ABORT; ürün NOT_RUN
- CB-ROUTE-011-37 Muted call — ABORT; ürün NOT_RUN
- CB-ROUTE-011-38 API34 error then legacy fallback attempt — ABORT; ürün NOT_RUN

## Model
19 elle beklenti tanımlı soyut olay izi ve 12 enum sınır fixture PASS. 6561 sekiz üç-değerli soyut koşul; 1 aday, 0 üretim izni. Sabit kilit bağımsız güvenlik kanıtı değil. 36 cihaz/sürüm matrisi hücresi; tüm fiziksel NOT_RUN.

## Zero Cost
- monthly_server: 0 TL; actual NOT_VERIFIED
- annual_server: 0 TL; actual NOT_VERIFIED
- api: 0 TL; actual NOT_VERIFIED
- database: 0 TL external; actual NOT_VERIFIED
- storage: 0 TL external; actual NOT_VERIFIED
- license: 0 TL recurring; actual NOT_VERIFIED
- CI_CD: development separate; actual unknown; actual NOT_VERIFIED
- distribution: one-time/optional separate; actual unknown; actual NOT_VERIFIED
ZERO_COST_ACCEPTANCE_GATE BLOCKED. Yeni ücretli servis, zorunlu haricî API, reklam, GitHub, üretim kodu, APK/AAB yok.

## Kabul
AUDIO02 yalnız belgesel PASS (+2,4); AUDIO03/04, API05, SEC01, CALL04 açık. 12/50, %36,8; 12 risk/5 kritik açık. CB-RISK-005/011/012 açık. Fiziksel/emülatör NOT_RUN. TUR012 sonraki.

## Paket ve doğrulama
Başlangıç 5/5 çalışma ortamı SHA256 + Drive metadata + ham fetch boyutları; bağımsız izole uzak bayt rehash NOT_RUN. Önceki 291/291 manifest, CRC PASS; 292/292 tarihsel bayt korunumu.
{"files": 319, "manifest": 318, "checks": 30, "sources": {"VERIFIED": 55, "PARTIALLY_VERIFIED": 13}, "apis": {"VERIFIED": 181, "PARTIALLY_VERIFIED": 1}, "qa_candidates": 177, "zip_sha": "efb1618b7e98c72271cc9c96a42a8b63b55657ad10bed94081a36658550fecf7", "zip_size": 726535}
Yeni ZIP CRC ve manifest tekrar okundu; Drive kapanışı dış durum kaydı ile.
