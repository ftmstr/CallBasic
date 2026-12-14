# CALLBASIC TUR013 — 2026-12-09

## Kapsam
Canlı Drive ileri tur yok; beş referans metadata SHA/ham geri alım boyutu ve yerel SHA eşleşti. İzole uzak bayt rehash NOT_RUN. Önceki 346/346 manifest ve CRC PASS. Mimari B, normal manuel UI, varsayılan kapalı, pozitif üretim sayaç/cevap/rota/gain/restore yok; Smart Ring de kapalı. §18 opsiyonel özellik, temel ürün bağımlılığı değil.

## Karar
status: DOCUMENTARY_ONLY_LOCKED

architecture: System-owned standard ringing remains the research baseline; do not declare METADATA_IN_CALL_SERVICE_RINGING=true for this optional feature now. Taking responsibility is a separate all-calls compatibility gate. No parallel custom playback or per-call dynamic metadata/fallback assumption.

sequence: First call ordinary system behavior. Second still ringing: exactly one distinct verified genuine miss, same approved number/account/consent epoch, monotonic <300000ms, positive identity evidence and separate ring consent. Third still ringing: two verified misses, Guardian requirements incl >=5s after readiness. No present positive missed-call evidence or identity acceptance; all current production branches normal only. Third does not require third missed outcome. No new counter namespace; TUR007 authoritative.

ring_policy: Only NORMAL mode, global ALL, actual per-call not suppressed, not silenced, valid existing audible system preference, no mute/zero, fixed or unknown policy, no conflicting accessory; DND priority even repeat exception means NO_ENHANCEMENT, preserve system behavior. Read-only observations do not prove audibility. Never change mode, DND, channels, default ringtone, stream index or use other audio usages to evade restrictions. No new mandatory permission.

sound: Separate physical ring profile per device/build/route/asset and owner approval. No universal cap, percentage or SPL. Prefer study of one local bounded sound only after proving exclusive rendering and normal baseline. Ringtone scalar <=1 is attenuation only; not boost, not SPL. No fallback to arbitrary sound, no mixing, no louder than independently validated cap or overriding user choice. No fixed duration selected without acceptance. No autoplay preview without explicit user action.

announcement: Optional separately authorized local neutral phrase; no names/number/private details, no identity claim; no forced TTS network, no extra stream or layered audio. No new asset produced. Guardian warning distinct, no shortening TUR010 interval; if cannot safely deliver both, no automation.

stop: Stop owned enhancement on onSilenceRinger, cancel, manual volume/mode/route change, DND, answer/reject/disconnect/removal, other call/emergency, role/permission/consent loss, timeout, observation gap, restart. Never stop system ringtone as substitute for cancel; no reject/disconnect; no automatic restart or retry. Unknown callback scope cancels own enhancement globally. Actual platform cleanup/crash/atomicity unknown.

restore: No global ring setting writes selected, hence no global restore. TUR012 two snapshots and ABA rules retained for any future separately approved alternative; equality is not ownership; no blind or persisted restore. Stop only verified own player; preserve manual controls. No production gain/restore.

physical: NOT_RUN

## Resmî kanıt
- CB-SRC-001: 1929,1986–2007 and 2802–2808: ringing responsibility and silence callback
- CB-SRC-003: 2614–2620: API24 manifest metadata for replacing system ringing
- CB-SRC-007: 2956–2991,3168–3190,3814–3822: ringer modes/streams
- CB-SRC-026: 2338–2360,2752–2769: global filter and enum
- CB-SRC-061: 2597–2608: persistent channel sound/URI and first submission limitation
- CB-SRC-071 https://developer.android.com/reference/android/app/NotificationManager.Policy: Repeat callers category API23, bit16; priority not identity or application counter. (Direct lines 2061–2069; VERIFIED)
- CB-SRC-072 https://developer.android.com/reference/android/media/Ringtone: play/stop/isPlaying; API28 scalar and looping; 1.0 means no attenuation, not physical safety. (Direct lines 1976–2042,2061–2105; VERIFIED)
- CB-SRC-073 https://developer.android.com/reference/android/media/RingtoneManager: Default URI, TYPE_RINGTONE, fallback to another sound if URI cannot open; API37 account-scoped getter. (Direct lines 2115–2123,2160–2178,2246–2262,2305–2325; VERIFIED)
- CB-SRC-074 https://developer.android.com/reference/android/media/AudioAttributes: USAGE_NOTIFICATION_RINGTONE API21 value6; not a guarantee of routing or audible output. (Direct lines 2232–2240; VERIFIED)
- CB-SRC-075 https://support.google.com/android/answer/9069335?hl=en-GB: Repeat callers twice within 15 minutes; device settings vary. (Official search index read; direct open failed; Pixel Help official index corroborates; PARTIALLY_VERIFIED)

## Bulgular
- Ring stream: STREAM_RING=2, VOICE_CALL=0; namespace separation. (CB-SRC-007; VERIFIED)
- Ringer modes: SILENT=0, VIBRATE=1, NORMAL=2; NORMAL may not sound. (CB-SRC-007; VERIFIED)
- DND filter: ALL=1 is global; not proof of individual call audibility. (CB-SRC-026; VERIFIED)
- Repeat callers: API23 category bit16; independent from CallBasic sequence. (CB-SRC-071; VERIFIED)
- 15-minute example: Official help index describes twice in 15 minutes, OEM differences; direct open failed. (CB-SRC-075; PARTIALLY_VERIFIED)
- Ringing responsibility: Manifest metadata true means dialer implements ringing; not a per-call toggle. (CB-SRC-001/003; VERIFIED)
- Silence callback: API24 no Call argument; stop app-owned sounds, no resurrection. (CB-SRC-001; VERIFIED)
- Notification channel: Sound set before initial submission; stable URI; never rotate channels to evade preference. (CB-SRC-061; VERIFIED)
- Local player: Ringtone API28 scalar 0..1; cannot prove actual SPL or override system constraints. (CB-SRC-072; VERIFIED)
- Fallback: getRingtone can select another sound; unverified source is unsafe for enhanced playback. (CB-SRC-073; VERIFIED)
- Account ringtone: API37 getter nullable; no final minSdk or cross-SIM inference. (CB-SRC-073; VERIFIED)
- Usage: USAGE_NOTIFICATION_RINGTONE=6; no bypass of DND or output proof. (CB-SRC-074; VERIFIED)
- Architecture: Keep system ringing responsibility; no competing overlay, global ring write, or manifest takeover now. (CB-SRC-001/003/061; POLICY_PROPOSAL)
- Separate approval: First ring normal; second requires one distinct verified miss and scoped separate ring consent, third two and Guardian. (TUR006–010; POLICY_PROPOSAL)
- Acoustic cap: No real safe ring cap chosen; separate profile from voice, no max, no unverified asset or accessory. (TUR012/CB-SRC-072; POLICY_PROPOSAL)
- Announcement: Optional bundled neutral Turkish phrase only, separate consent; no names/number readout; no remote TTS. (TUR010/CB-SRC-074; POLICY_PROPOSAL)
- Ownership: No global volume/restore; owned local player stop only; no restart on silence, manual adjustment or process loss. (TUR012/CB-SRC-001/072; POLICY_PROPOSAL)
- Normal baseline: If takeover ever evaluated, prove all normal calls, DND, vibration, per-contact/ account ringtone, silence, crash/role loss; no assumed per-call handback. (CB-SRC-001/003; POLICY_PROPOSAL)

## Senaryolar
- CB-RING-013-01: First call — SYSTEM_NORMAL; ürün NOT_RUN
- CB-RING-013-02: Second with one hypothetical verified miss, all gates true — LOCKED_RING_CANDIDATE; ürün NOT_RUN
- CB-RING-013-03: Third with two hypothetical verified misses, all gates true — LOCKED_GUARDIAN_CANDIDATE; ürün NOT_RUN
- CB-RING-013-04: Fourth or unknown sequence — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-05: Second with ambiguous first end — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-06: Same suffix only — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-07: PASSED alone — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-08: Different account — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-09: Expired window — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-10: Old session — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-11: Ring consent absent — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-12: General owner consent absent — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-13: Silent mode — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-14: Vibrate mode — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-15: Normal mode but zero ring — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-16: Unknown ringer mode — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-17: DND priority + repeat exception — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-18: DND alarms — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-19: DND none — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-20: DND unknown — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-21: ALL but per-call suppressed — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-22: Per-call suppression absent/unknown — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-23: Screening requests silence — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-24: Channel blocked or sound missing — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-25: Default ringtone silent/unreadable — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-26: Fixed volume or unknown — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-27: Cap missing or stale — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-28: Asset fallback unknown — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-29: Bluetooth/wired/hearing aid/unknown route — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-30: System ringer already active — NO_PARALLEL_PLAY; ürün NOT_RUN
- CB-RING-013-31: Manifest takeover not validated — NO_TAKEOVER; ürün NOT_RUN
- CB-RING-013-32: Voice announcement consent missing — NO_ANNOUNCEMENT; ürün NOT_RUN
- CB-RING-013-33: Announcement says actual person name — NO_ANNOUNCEMENT; ürün NOT_RUN
- CB-RING-013-34: Network-only TTS — NO_ANNOUNCEMENT; ürün NOT_RUN
- CB-RING-013-35: Audio overlaps Guardian — NO_ENHANCEMENT; ürün NOT_RUN
- CB-RING-013-36: onSilenceRinger — STOP_OWN_NO_RESTART; ürün NOT_RUN
- CB-RING-013-37: Manual volume or mode change — STOP_OWN_NO_RESTART; ürün NOT_RUN
- CB-RING-013-38: Manual answer or reject — STOP_OWN_NO_RESTART; ürün NOT_RUN
- CB-RING-013-39: Call removed or disconnected — STOP_OWN_NO_RESTART; ürün NOT_RUN
- CB-RING-013-40: Other call or emergency — STOP_OWN_NO_RESTART; ürün NOT_RUN
- CB-RING-013-41: Role/permission/consent revoked — STOP_OWN_NO_RESTART; ürün NOT_RUN
- CB-RING-013-42: Process death or reboot — INVALIDATE_NO_RESTORE; ürün NOT_RUN
- CB-RING-013-43: Late/duplicate callback — NO_RESURRECTION; ürün NOT_RUN
- CB-RING-013-44: ABA equal current volume — NO_RESTORE; ürün NOT_RUN
- CB-RING-013-45: User cancels enhancement — STOP_OWN_NO_RESTART; ürün NOT_RUN
- CB-RING-013-46: Missing observation or deadline — STOP_OWN_NO_RESTART; ürün NOT_RUN

## Model
14/14 açık beklentili mod/politika fixture; 24/24 soyut yaşam döngüsü izi; 60 mod/DND/tekrar tercihi hücresi; 19683 soyut kombinasyon, 1 aday, 0 üretim yetkisi. Sabit kilit bağımsız güvenlik ispatı değildir. 10 fiziksel profil NOT_RUN.

## Maliyet
- monthly_server: 0 TL; actual NOT_VERIFIED
- annual_server: 0 TL; actual NOT_VERIFIED
- api: 0 TL; actual NOT_VERIFIED
- database: 0 TL external; actual NOT_VERIFIED
- storage: 0 TL external; actual NOT_VERIFIED
- license: 0 TL recurring; actual NOT_VERIFIED
- CI_CD: development separate; actual unknown; actual NOT_VERIFIED
- distribution: one-time/optional separate; actual unknown; actual NOT_VERIFIED
ZERO_COST_ACCEPTANCE_GATE BLOCKED; yeni ücretli servis yok, lisans/bağımlılık/offline test NOT_RUN. GitHub/Codex/Work/üretim kodu/APK/AAB yok.

## Kabul
AUDIO05 belgesel PASS (+2,4); 15/50 PASS,35 OPEN,%44,0. Fiziksel/emülatör kabul NOT_RUN. 12 risk/5 kritik açık; CB-RISK-001/002/003/004/012 kritik açık. Gerçek zil tavanı, platform takeover/normal çağrı devamlılığı, kimlik/cevapsızlık, atomiklik ve erişilebilirlik açık. TUR014 kilit ekranı, Doze ve arka plan sonraki. Ham web snapshot yok.

## Paket
{"files": 375, "manifest": 374, "checks": 29, "sources": {"VERIFIED": 61, "PARTIALLY_VERIFIED": 14}, "apis": {"VERIFIED": 207, "PARTIALLY_VERIFIED": 1}, "qa_candidates": 269, "zip_sha": "a1317bea40c6176e38b085c514bc3d21e7f29f401d45a5ee91453d0ba4c4c3d7", "zip_size": 923707}
347/347 tarihsel dosya korunumu; yeni CRC ve manifest tekrar okundu. Drive kapanışı dış durum kaydıyla.
