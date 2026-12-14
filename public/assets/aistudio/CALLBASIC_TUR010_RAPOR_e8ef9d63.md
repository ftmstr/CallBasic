# CALLBASIC TUR010 — 2026-12-06

Başlangıç 5/5 çalışma ortamı SHA, Drive metadata ve ham geri alım boyutları eşleşti; ayrı izole uzak bayt karşılaştırması garanti edilmedi. 265/265 eski manifest ve CRC, 266/266 tarihsel dosya korunumu.

# TUR010 — Guardian: açık onay, uyarı, iptal ve yarış güvenliği

Belgesel şartname. Cihaz sahibi gönüllü, bilgilendirilmiş, kişi/numara/hesap bazında ve geri alınabilir onay verir; sistem rolü veya yakının talebi yerine geçmez. Onay yoksa veya anlaşılması belirsizse özellik kapalıdır. Onay ekranı normal görüşme mikrofonu, ortam sesinin duyulması, hoparlör, 3/300/5 önerileri, şebeke sınırları ve kolay kapatmayı açıklamalı. Yerel minimal kayıt, açık revizyon, silme; otomasyon yedekten etkinleşmez. Gizli dinleme/kayıt yok.

CallStyle API31 normal cevap/ret ve tek özel eylem barındırabilir; Guardian iptali ayrı, erişilebilir, aramayı reddetmez. FSI API34 erişim sorgusu izin verir ama ekranın gösterildiğinin kanıtı değil. Activity API27 lockscreen üstünde gösterme ve ekran açma yalnız koşullu; keyguard showing ile device locked farklı. Bildirim izni, kanal önemi, grup/uygulama engeli, DND ve gerçek görünürlük ayrı. API34 DND extra READ_CONTACTS yoksa kaldırılır; eksik değer false sayılmaz; izin kapsamı genişletilmez. DND/silent screening durumları aşılmaz.

Öneri: yerel, kısa ve açık Türkçe sesli uyarı (kimlik iddiası yok), aynı zamanda belirgin yazılı uyarı ve erişilebilir iptal. Bundled audio lisans ve fiziksel test bekler; TTS onDone çalmanın tamamlanmasına işaret eder, algı kanıtı değil. Ağ gerektiren ses yok. Her iki kanal ve iptal kesintisiz hazır olduktan ve sesli mesaj tamamlandıktan sonra monoton saatle en az 5 saniye; yaşlı kullanıcı için doğrulanmış yeterli süre ayrıca gereklidir. Süre dolmadan çağrı sonlanırsa, pencere dolarsa, iptal görünmez/ulaşılamaz olursa, ses kesilirse otomasyon yok. 64dp iptal hedefi öneri; 48dp Android referansı; yüksek kontrast, renk tek gösterge değil, TalkBack/Switch Access, yazı boyutu, kilit ekranı fiziksel test açık. Sessizlik veya kullanıcının tepki vermemesi yeni onay değildir.

İptal, manuel cevap, ret, rol/izin kaybı, acil/eşzamanlı çağrı ve geç callback aynı mantıksal karar alanında değerlendirilir. İptal önce gelirse veya soyut eşzamanlıysa üstün; gerçek Telecom atomiklik kanıtı yok. Call.answer void; kontrol ile istek arasında yarış mümkün. Gelecekte istek gönderilmişse iptal geri alma garantisi yok; otomatik hoparlör/volume durdur, zorla kapatma yok, normal UI açık, retry yok. Fiziksel kabul ve CB-RISK-003/012/004 açık. TUR007 kilitli FSM değişmedi; pozitif sayaç ve cevap yetkisi sıfır.

- CB-FIND-010-01 [CB-SRC-001/010/025]: Role and OS permissions are distinct from explicit owner approval; default off; no consent by silence.
- CB-FIND-010-02 [CB-SRC-024/026]: POST_NOTIFICATIONS API33; self-managed exception not assumed for B; package setting and permission not actual delivery.
- CB-FIND-010-03 [CB-SRC-061]: Channel importance and sound do not establish presentation; parent group/app can block.
- CB-FIND-010-04 [CB-SRC-026]: API34 canUseFullScreenIntent; denied may yield heads-up; not actual UI or cancel proof.
- CB-FIND-010-05 [CB-SRC-059/060]: Showing over keyguard is not unlocking; screen-on conditional; no bypass.
- CB-FIND-010-06 [CB-SRC-062]: API31 normal answer/decline plus one custom action; automation cancel is distinct and must remain accessible.
- CB-FIND-010-07 [CB-SRC-063]: Immutable token restricts invoker, not creator update; validate current call/session/consent revision; stale action never affects another call.
- CB-FIND-010-08 [CB-SRC-026/002]: Global filter and API34 per-call suppression; suppression extra removed without READ_CONTACTS; missing not false. Never change DND.
- CB-FIND-010-09 [CB-SRC-002]: API29 screening silence must be respected; no warning bypass.
- CB-FIND-010-10 [CB-SRC-064/065]: 48dp reference minimum, clear label, focus order, TalkBack and Switch Access manual tests; larger target proposal 64dp.
- CB-FIND-010-11 [CB-SRC-066]: TTS onDone audible playback complete not user perception; errors/route change/missing local asset fail closed. Prefer bundled offline audio candidate.
- CB-FIND-010-12 [CB-SRC-016/036]: Monotonic elapsedRealtime; handler delay not deadline proof; continuous opportunity after both modalities ready and audio message completed.
- CB-FIND-010-13 [CB-SRC-002/013]: Call.answer void for ringing call, no atomic conditional commit or cancellation guarantee established; no retries, no forced disconnect.
- CB-FIND-010-14 [POLICY/EMBASIC_ZERO_COST_MASTER_POLICY_V1.0.md]: Bundled warning candidate, no external TTS/API/account, no ad SDK; actual cost and physical tests pending.

## Kaynaklar
- CB-SRC-059 https://developer.android.com/reference/android/app/KeyguardManager — isKeyguardLocked API16: keyguard showing, including occluded; not visibility of cancel UI. (Direct official text; 2055–2077)
- CB-SRC-060 https://developer.android.com/reference/android/app/Activity — setShowWhenLocked and setTurnScreenOn API27: resumed activity, conditional visibility; no unlocking or delivery guarantee. (Direct official text; 6628–6633;6720–6725)
- CB-SRC-061 https://developer.android.com/reference/android/app/NotificationChannel — getImportance/getSound API26; channel importance alone insufficient if parent group/app blocked. (Direct official text; 2240–2255;2324–2334)
- CB-SRC-062 https://developer.android.com/reference/android/app/Notification.CallStyle — forIncomingCall API31 has answer and decline, permits one custom action; no proof of actual accessibility. (Direct official text; 1988–1996)
- CB-SRC-063 https://developer.android.com/reference/android/app/PendingIntent — FLAG_IMMUTABLE API23 restricts invoker modification, creator may update; one-shot API1; session validation needed. (Direct official text; 1998–2035)
- CB-SRC-064 https://developer.android.com/guide/topics/ui/accessibility/apps — 48dp example and semantic descriptions; not a user-level acceptance result. (Direct official text; 79–117)
- CB-SRC-065 https://developer.android.com/guide/topics/ui/accessibility/testing — Manual TalkBack navigation, spoken feedback and alerts; Switch Access testing. (Direct official text; 66–118)
- CB-SRC-066 https://developer.android.com/reference/android/speech/tts/UtteranceProgressListener — onDone API15 playback completed for audible output; onError(String,int) API21; no proof person heard it. (Direct official text; 2028–2064)
- CB-SRC-024/028 recheck: https://developer.android.com/develop/ui/compose/notifications/notification-permission ; https://developer.android.com/develop/ui/compose/notifications/call-style
- CB-SRC-026 recheck: https://developer.android.com/reference/android/app/NotificationManager
- CB-SRC-002 recheck: https://developer.android.com/reference/android/telecom/Call
- CB-SRC-016/036 prior timing evidence retained. Ham web snapshot yok; Android test edilmedi.

## Senaryo matrisi
- CB-GUARD-010-01: Owner absent or uncertain — GLOBAL_OFF, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-02: Only OS dialer role granted — GLOBAL_OFF, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-03: Individual number approval missing — SCOPED_RESET, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-04: Consent withdrawn during warning — GLOBAL_OFF, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-05: Number/account changes — SCOPED_RESET, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-06: POST_NOTIFICATIONS denied — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-07: App notifications blocked or paused — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-08: Channel or group blocked — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-09: FSI denied; heads-up only — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-10: Secure lock screen obscures cancel — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-11: Screen off or activity not visible — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-12: DND filter restrictive or unknown — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-13: DND extra missing or true — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-14: Screening silence requested — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-15: Audio asset missing or output error — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-16: Audio routed to unverified headset — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-17: TTS done only; audible perception unverified — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-18: TalkBack cancel unreachable or obscured — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-19: Switch Access traversal exceeds interval — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-20: Font scaling clips button — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-21: 4999ms since full warning readiness — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-22: Five seconds elapsed but original window expired — SCOPED_RESET, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-23: Visual or cancel interrupted after readiness — ABORT, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-24: Manual answer during warning — GLOBAL_RESET, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-25: Manual reject during warning — SCOPED_RESET, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-26: Cancel before or concurrent with deadline in model — SCOPED_RESET, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-27: Cancel received after hypothetical answer dispatch — NO_RETRY_KEEP_MANUAL_UI, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-28: Other call or emergency appears — GLOBAL_RESET, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-29: Stale cancel token for another session — IGNORE_STALE, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-30: Duplicate current cancel — SCOPED_RESET, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-31: Process restart or reboot — GLOBAL_RESET, NORMAL_CALL_ONLY, NOT_RUN
- CB-GUARD-010-32: All hypothetical conditions true — LOCKED_CANDIDATE_ONLY, NORMAL_CALL_ONLY, NOT_RUN

## Model ve kabul
32 senaryo şartnamesi; 19683 üç-değerli soyut kombinasyon, 1 aday, 0 üretim izni; 12 zaman sınırı aritmetik testi PASS. Kilit sabit, gerçek Android yarış testi değil. SEC03 belgesel PASS, diğer kriterler değişmedi; 11/50, %34,4. 12 risk/5 kritik açık. 42 tarihsel +139 aday NOT_RUN. TUR011 sonraki.

## Zero Cost
- monthly_server: 0 TL; actual NOT_VERIFIED
- annual_server: 0 TL; actual NOT_VERIFIED
- api: 0 TL; actual NOT_VERIFIED
- database: 0 TL external; actual NOT_VERIFIED
- storage: 0 TL external; actual NOT_VERIFIED
- license: 0 TL recurring; actual NOT_VERIFIED
- CI_CD: development separate; actual unknown; actual NOT_VERIFIED
- distribution: one-time/optional separate; actual unknown; actual NOT_VERIFIED
ZERO_COST_ACCEPTANCE_GATE BLOCKED; 2 özgün belge korundu; yeni ücretli hizmet yok. GitHub, üretim kodu, APK/AAB, fiziksel/emülatör test yok.

## Paket
{"files": 292, "manifest": 291, "checks": 30, "sources": {"VERIFIED": 51, "PARTIALLY_VERIFIED": 15}, "apis": {"VERIFIED": 149, "PARTIALLY_VERIFIED": 2}, "qa_candidates": 139, "zip_sha": "e5ee558e8f67972b89c3c7fb5db52378840fbb94bc2a5b55202587e07883bf2c", "zip_size": 629348}
Drive kapanışı dış sürümlü durum kaydı ile.
