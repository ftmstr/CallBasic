# CALLBASIC TUR012 — 2026-12-09

## Kapsam ve doğrulama
Canlı Drive ileri tur yok; 5/5 çalışma ortamı SHA-256 + Drive metadata SHA ve ham geri alım boyutları eşleşti; ayrı izole uzak bayt rehash NOT_RUN. Önceki 318/318 manifest, CRC PASS. Mimari B, varsayılan kapalı, normal manuel UI; tüm üretim sayaç/cevap/rota/gain/restore izinleri kapalı.

## Ana sonuç
Görüşme sesi sadece STREAM_VOICE_CALL; zil/medya/notification/mikrofon ayrı. API34+ TUR011 doğrulanmış speaker, tek uygun aktif çağrı, Guardian, ayrı ses onayı ve güvenli cihaz profili olmadan yazım yok. Başlangıç snapshot yalnız gözlem; speaker rota teyidinden sonra aynı kapsamda yazım öncesi yeni snapshot gerekir. Min/max indeks fiziksel güvenlik değil. getStreamVolumeDb sinyal zayıflatma değeridir; 0 dB tipik zayıflatmasız seviye, fiziksel 0 dB SPL değildir. Her cihaz/OS/rota için kalibre akustik kabul ve bağımsız güvenli tavan, sonra kullanıcı tercihinin bu tavan içinde belirlenmesi gerekir. Maksimum, yüzde veya evrensel dB hedefi belirlenmedi. Sabit ses veya belirsizlik, geçersiz tavan, mute/DND, aksesuar veya çakışma halinde NO_WRITE; mevcut >= hedef ise yazım yok. Normal kullanıcı kontrolü korunur. İzin artırımı veya güvenlik aşımı yok.

SetStreamVolume void ve stream kapsamlı; geri okuma sahipliği kanıtlamaz. Bir gözlem aralığında A→B→A mümkündür. Gözlem boşluğu veya manuel/haricî değişiklik sahipliği kalıcı iptal eder. Geri yükleme adaylığı yalnız tek doğrulanmış sahipli yazım, aynı canlı oturum, doğrulanmış aynı rota/range/policy, geçerli onay ve rol, başka çağrı olmaması, mevcut indeksin yazılanla tam eşitliği, geçerli güvenli baseline, eksiksiz provenance ve kanıtlı koşullu atomik işlemin bir arada bulunmasıyla. Çağrı sonu tek başına yeterli değildir; sona erince rota değişebilir. Açık Android dokümanında tam writer provenance/atomik compare-and-set sözleşmesi doğrulanmadı. Bu nedenle restore üretimde kapalı. Süreç kaybı/rol kaybı/reboot sonra kör restore, gecikmiş retry, gizli API veya alternatif stream yok. Hata veya süreç ölümü sonrası eski artış kalabilir; manuel ses kontrolü ve uygun yerel bilgilendirme; risk kapanmadan otomatik gain etkinleşmez.

## Kanıtlar
- CB-SRC-007 https://developer.android.com/reference/android/media/AudioManager — doğrudan 3184–3190,3857–3961,4167–4178,4214–4233,4752–4781. API seviyeleri mevcut resmî indeks ve referans; API28 min/Db. Tam platform writer-attribution veya CAS denetimi yapılmadı.
- CB-SRC-069 https://developer.android.com/media/platform/output — Stream-wide settings can affect other apps sharing the stream; programmatic volume changes discouraged except special UI cases. Direct official guide, section Controlling stream volume programmatically, lines 148–157.
- CB-SRC-070 https://source.android.com/docs/core/audio/sound-dose — Android 14 sound dose concerns cumulative exposure and hardware-dependent measurement, particularly headphones; OEM implementation varies. Not a universal telephone-speaker safety guarantee. Direct official AOSP documentation lines 321–336; no linked source code or standards full text inspected.

## Bulgular
- CB-FIND-012-01: STREAM_VOICE_CALL — 0; separate voice stream; ring and media are not substitutes. (CB-SRC-007; VERIFIED)
- CB-FIND-012-02: Index bounds — Min/max/current are integer indices. API28 min query, no zero assumption. (CB-SRC-007; VERIFIED)
- CB-FIND-012-03: Fixed volume — isVolumeFixed API21; true makes setter ineffective; false does not prove OEM support. (CB-SRC-007; VERIFIED)
- CB-FIND-012-04: Setter scope — setStreamVolume void; stream-wide not call-scoped; readback not causation. (CB-SRC-007/069; VERIFIED)
- CB-FIND-012-05: DND — From N, adjustments triggering DND change may be rejected without policy access; no DND changes or extra access. (CB-SRC-007; VERIFIED)
- CB-FIND-012-06: Relative dB — getStreamVolumeDb API28 returns signal attenuation by stream/index/device type; typical max 0 dB is not 0 dB SPL. (CB-SRC-007; VERIFIED)
- CB-FIND-012-07: Exposure — Android 14 sound dose is hardware/exposure dependent; no proof of universal safe voice speaker level. (CB-SRC-070; VERIFIED)
- CB-FIND-012-08: Mute separation — isStreamMute is stream mute; microphone mute and route safety are distinct. Never auto unmute. (CB-SRC-007; VERIFIED)
- CB-FIND-012-09: Ownership limitation — Reviewed public AudioManager reference did not establish an atomic compare-and-set or complete writer-attribution stream; no hidden VOLUME_CHANGED_ACTION reliance. This is a scoped negative finding, not proof of impossibility. (CB-SRC-007; PARTIALLY_VERIFIED)
- CB-FIND-012-10: Pre-route snapshot — Initial observation must never be a restore value for a different route. Re-snapshot verified speaker immediately before any proposed write. (CB-SRC-007/001; POLICY_PROPOSAL)
- CB-FIND-012-11: Owner limit — Separate consent and physically validated route-specific cap; no target percentage or fixed dB without evidence. (CB-SRC-007/070; POLICY_PROPOSAL)
- CB-FIND-012-12: Write once — No write when current >= target; never raise to max by default; no silent clamp of invalid data; no retry or alternative stream. (CB-SRC-007/069; POLICY_PROPOSAL)
- CB-FIND-012-13: Readback — Exact readback needed but not sufficient for ownership; clamp/exception/timeout means uncertain write, no retry or blind rollback. (CB-SRC-007; POLICY_PROPOSAL)
- CB-FIND-012-14: ABA — A→B→A between observations cannot prove absence of manual change. A permanent ownership invalidation latch on any known change; missing observation also disqualifies. (CB-SRC-007/069; POLICY_PROPOSAL)
- CB-FIND-012-15: End and restore — Only same live session, same verified route/range/policy, actual ownership and no concurrent changes, valid authorization, quiescent call inventory and proven safe atomic conditional operation. No current public proof. (CB-SRC-001/007; POLICY_PROPOSAL)
- CB-FIND-012-16: Crash and role loss — No persisted restore authority; session invalidated. Residual volume change may remain; tell owner via normal UI where appropriate, manual control; no forced reset. (CB-SRC-007/016; POLICY_PROPOSAL)

## Senaryolar
- CB-VOL-012-01: Current greater than target — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-02: Current equals target — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-03: Valid hypothetical target below cap — LOCKED_CANDIDATE; ürün NOT_RUN
- CB-VOL-012-04: Target missing — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-05: Acoustic cap missing — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-06: Owner cap stale after OS update — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-07: Target above approved cap — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-08: Invalid bounds or current — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-09: Fixed volume true — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-10: Fixed volume unknown — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-11: Mute or unknown mute — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-12: DND or policy change — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-13: Earpiece — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-14: Bluetooth — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-15: Wired or USB — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-16: Hearing aid or BLE — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-17: Unknown or streaming route — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-18: Speaker listed but not confirmed — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-19: Manual answer only — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-20: Snapshot from earpiece — NO_WRITE; ürün NOT_RUN
- CB-VOL-012-21: Same index across different routes — NO_RESTORE; ürün NOT_RUN
- CB-VOL-012-22: Getter equals target without writer proof — NO_RESTORE; ürün NOT_RUN
- CB-VOL-012-23: Setter throws — NO_RETRY_NO_RESTORE; ürün NOT_RUN
- CB-VOL-012-24: Setter clamped or mismatch — NO_RETRY_NO_RESTORE; ürün NOT_RUN
- CB-VOL-012-25: Late readback — NO_RESTORE; ürün NOT_RUN
- CB-VOL-012-26: User adjusts volume down — INVALIDATE; ürün NOT_RUN
- CB-VOL-012-27: User adjusts volume up — INVALIDATE; ürün NOT_RUN
- CB-VOL-012-28: ABA between reads — NO_RESTORE; ürün NOT_RUN
- CB-VOL-012-29: Observation gap — INVALIDATE; ürün NOT_RUN
- CB-VOL-012-30: Other app changes index — INVALIDATE; ürün NOT_RUN
- CB-VOL-012-31: User changes route — INVALIDATE; ürün NOT_RUN
- CB-VOL-012-32: System safety lowers volume — INVALIDATE; ürün NOT_RUN
- CB-VOL-012-33: Other call or emergency — INVALIDATE; ürün NOT_RUN
- CB-VOL-012-34: Role loss — INVALIDATE; ürün NOT_RUN
- CB-VOL-012-35: Consent revoked or cancel — INVALIDATE; ürün NOT_RUN
- CB-VOL-012-36: Process death or reboot — INVALIDATE; ürün NOT_RUN
- CB-VOL-012-37: End with no written value — NO_RESTORE; ürün NOT_RUN
- CB-VOL-012-38: End with same scope but no atomic proof — NO_RESTORE; ürün NOT_RUN
- CB-VOL-012-39: End with changed route — NO_RESTORE; ürün NOT_RUN
- CB-VOL-012-40: End then new call — NO_RESTORE; ürün NOT_RUN
- CB-VOL-012-41: All fictional restore proofs positive — LOCKED_CANDIDATE; ürün NOT_RUN
- CB-VOL-012-42: Restore readback mismatch or exception — NO_RETRY; ürün NOT_RUN
- CB-VOL-012-43: Duplicate end event — NO_DUPLICATE; ürün NOT_RUN
- CB-VOL-012-44: Stale event or token — NO_RESURRECTION; ürün NOT_RUN
- CB-VOL-012-45: Residual elevated index after crash — MANUAL_ONLY_NOTICE; ürün NOT_RUN
- CB-VOL-012-46: Normal user volume buttons — PRESERVE_MANUAL; ürün NOT_RUN

## Model
20/20 sentetik indeks aritmetiği, 29/29 olay izi, 2 gözlem ayırt edilemez ABA geçmişi; 6561 üç değerli kombinasyon, 1 varsayımsal aday, 0 üretim izni. Sabit kilit bağımsız Android güvenlik ispatı değil. 10 fiziksel kabul profili NOT_RUN. 46 yeni ürün QA adayı.

## Zero Cost
- monthly_server: 0 TL; actual NOT_VERIFIED
- annual_server: 0 TL; actual NOT_VERIFIED
- api: 0 TL; actual NOT_VERIFIED
- database: 0 TL external; actual NOT_VERIFIED
- storage: 0 TL external; actual NOT_VERIFIED
- license: 0 TL recurring; actual NOT_VERIFIED
- CI_CD: development separate; actual unknown; actual NOT_VERIFIED
- distribution: one-time/optional separate; actual unknown; actual NOT_VERIFIED
ZERO_COST_ACCEPTANCE_GATE BLOCKED; iki özgün belge korunur. Yeni ücretli servis yok; fiziksel ölçüm donanımı/sertifikasyon varsa ayrı maliyet ve onay. GitHub, üretim kodu, APK/AAB yok.

## Kabul
AUDIO03 ve AUDIO04 ayrıntılı belgesel şartname/karar PASS (+4,8); gerçek güvenli tavan, ownership/atomicity, fiziksel/emülatör kabul NOT_RUN/NOT_VERIFIED. 14/50 PASS,36 OPEN,%41,6. 12 risk/5 kritik açık; CB-RISK-005/006/011/012 açık. TUR013 Smart Ring sonraki. Ham web snapshot yok.

## Paket
{"files": 347, "manifest": 346, "checks": 29, "sources": {"VERIFIED": 57, "PARTIALLY_VERIFIED": 13}, "apis": {"VERIFIED": 187, "PARTIALLY_VERIFIED": 1}, "qa_candidates": 223, "zip_sha": "aa214fc9320e4e8a5c96a09bbefd3a6dbdcf9779343635f725e5abd336f0522a", "zip_size": 816116}
319/319 tarihsel dosya korunumu; yeni CRC ve manifest tekrar okundu. Drive kapanışı dış durum kaydıyla.
