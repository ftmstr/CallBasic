# CALLBASIC TUR014 — 2026-12-10

## Kapsam
Canlı Drive ileri tur yok. Beş metadata SHA ve ham geri alım boyutu ile yerel SHA eşleşti. İzole uzak bayt rehash NOT_RUN. Önceki 374/374 manifest ve CRC PASS. TUR007–013 modelleri ve iki özgün Zero Cost belgesi korunur.

## Karar
- Normal Telecom UI/ring/emergency preserved; no intentional null binding or disable service.
- First unlock is distinct from current screen lock; credential storage stays credential-protected; no automation grants, number list, counters or pending tokens in device-protected storage. Minimal normal-call direct boot implementation is a separate compatibility question.
- On process/service loss, reboot, force stop, permission or role loss, consent revoke, observation gap, or UI recreation without continuity: invalidate generation, counter and pending attempt. New callbacks cannot resurrect authority. On fresh launch allow normal manual UI; no delayed answer/restore.
- A running service, activity resumed, notification posted, FSI permission, isInteractive, unlocked state, TTS completion or time elapsed alone proves neither accessible cancel nor audibility.
- Guardian warning requires verified actual visual and audible presentation and continuously usable cancel, same call/generation and valid consent. At least 5000ms after both ready incl speech completion; before first miss window 300000ms exclusive. Gaps invalidate attempt; never pause/resume or catch up.
- Doze, power-save, App Standby and OEM restrictions: preserve system policy; no exemption prompts, alarms, wake locks, overlay, accessibility service, force-stop workaround or persistent polling selected. No new mandatory permission.
- DND/silent/vibrate or uncertain status prohibits enhancement, system ringing ownership remains.
- No production answer/counter/route/gain/ring/restore. Cancellation is not decline or disconnect. No forced unlock or forced hangup.
- Cancel action scoped to current session and call; stale action never affects another call. No assumption of atomic Telecom commit.
- Normal dialer handling before first unlock and after process/role loss needs separate device validation; do not promise universal system fallback.

## Kaynaklar
- CB-SRC-076 https://developer.android.com/reference/android/os/PowerManager — isInteractive, active idle/light idle maintenance window, power save and allowlist are distinct read-only observations. (2486–2541; 2567–2577; VERIFIED)
- CB-SRC-077 https://developer.android.com/training/monitoring-device-state/doze-standby — Background work deferred; idle alarm rate limits; no precise guardian callback guarantee. (111–153; VERIFIED)
- CB-SRC-078 https://developer.android.com/guide/components/activities/secure-bal — Background launch restrictions; sender target34, creator target35 opt-in; blocked launch may have no direct error. (106–120,136–141,169–172,241–245; VERIFIED)
- CB-SRC-079 https://developer.android.com/privacy-and-security/direct-boot — Credential storage unavailable before first unlock, accessible after unlock until reboot even when screen relocks. (43–54; VERIFIED)
- CB-SRC-080 https://developer.android.com/guide/components/activities/process-lifecycle — Process lifetime controlled by system; onDestroy not guaranteed. (104–107,127–132; VERIFIED)
- CB-SRC-081 https://developer.android.com/about/versions/15/behavior-changes-all — Force stop cancels pending intents on Android 15 regardless of target; explicit user interaction ends stopped state. (53–66; VERIFIED)
- CB-SRC-082 https://developer.android.com/reference/android/os/UserManager — isUserUnlocked API24 tracks credential storage availability, not current screen lock. (4231–4249; VERIFIED)
- CB-SRC-083 https://developer.android.com/develop/ui/views/notifications/time-sensitive — Heads-up may replace FSI while device in use. (226–231; VERIFIED)
- CB-SRC-084 https://developer.android.com/develop/background-work/services/fgs/restrictions-bg-start — Target31+ background FGS limits and exemptions; no generic always-on entitlement. (official guide and official index turn730918search31; PARTIALLY_VERIFIED)
- CB-SRC-085 https://developer.android.com/about/versions/14/behavior-changes-14 — Calling/alarm FSI eligibility and sender BAL delegation restrictions. (official index turn730918search0/1/10; PARTIALLY_VERIFIED)

## Yeniden okuma
- CB-SRC-001: Direct 1924–1926: null binding fallback is system behavior, not intentional fallback.
- CB-SRC-016: Direct 1918–1926: elapsedRealtime includes sleep, uptime and Handler exclude it.
- CB-SRC-024: Direct 212–226: self-managed exemption conditional; no assumption for managed dialer.
- CB-SRC-026: Direct 2503–2511: FSI permission check, denial expanded heads-up.
- CB-SRC-029: Direct 276–298: phoneCall type, role or MANAGE_OWN_CALLS, target35 boot restriction; historical status unchanged.
- CB-SRC-059: Direct 2018–2063: current lock, secure configuration; permission-requiring listeners excluded.
- CB-SRC-060: Direct open failed; official search excerpt recheck only, historical status unchanged.
- CB-SRC-062: Direct 1988–1996: incoming actions and one custom action.

## Bulgular
- Lock state: Keyguard visibility, authentication lock, secure configuration and post-boot credential storage are different.
- Screen: Interactive is not physical visibility; proximity, ambient display and occlusion matter.
- Activity: ShowWhenLocked/TurnScreenOn are presentation requests not unlock or visibility proof; source index only this turn.
- Doze: Idle mode false during maintenance; no continuous observation or timer guarantee.
- App standby: Background execution deferred; no persistent keepalive design.
- Power saver: No new power exemption, wakelock, exact-alarm or remote push dependency for Guardian.
- BAL: Target34 sender and target35 creator restrictions; denied launch may be silent to caller.
- FSI: Availability and posting are not actual visible, audible, actionable UI; heads-up may replace fullscreen.
- Notification permission: Self-managed CallStyle exception needs all three documented prerequisites; managed dialer not assumed exempt.
- CallStyle: Normal answer/decline independent; custom cancel must be actually reachable.
- Binding: System role and bound service do not guarantee lifetime; null binding is not planned fallback.
- FGS: phoneCall is conditional for ongoing call; target35 cannot start it from BOOT_COMPLETED; not an always-on Guardian.
- Process loss: onDestroy not guaranteed; invalidate ephemeral capability before any new candidate.
- Force stop: Android 15 cancels all pending intents; user action restores stopped package, not automation authorization.
- Direct boot: Credential-encrypted storage unavailable before first unlock; no automation authority in device-encrypted storage.
- Clock: elapsedRealtime spans sleep; uptime and delayed callbacks are not deadline proof.
- Evidence continuity: Any gap, occlusion, inaccessible cancel, unsafe sound or stale event permanently invalidates current attempt.
- Restart: No persisted pending authorization; fresh session/consent/role and new verified miss sequence; normal manual UI only.
- Race: App-side final check cannot prove atomic platform answer/cancel; no retries, no forced hangup.
- Min SDK candidate: API34 as research-only automation and candidate minimum for a single modern product; API23–33 manual-only alternative evaluation, no final minSdk/targetSdk.

## Android sürüm matrisi
- API 23: Telecom InCallService; legacy route; Doze/App Standby; current device lock; physical NOT_RUN
- API 24–26: Direct Boot, user unlock API24; API26 legacy answer and notification channels; physical NOT_RUN
- API 27–28: API27 showWhenLocked/turnScreenOn; API28 min volume/dB; legacy route; physical NOT_RUN
- API 29–30: BAL restrictions and ROLE_DIALER API29; API30 caller verification; legacy answer deprecated29; physical NOT_RUN
- API 31–32: CallStyle API31; FGS background restrictions target31+; call details state API31; physical NOT_RUN
- API 33: POST_NOTIFICATIONS; light idle query; process execution limits; physical NOT_RUN
- API 34: Modern CallEndpoint, FSI access check, phoneCall FGS type permission for target34, sender BAL rules; physical NOT_RUN
- API 35: Force-stop pending intents canceled on OS35; creator BAL target35; phoneCall boot FGS restriction target35; physical NOT_RUN
- API 36: Additional safer BAL visibility mode documented; no universal launch guarantee; physical NOT_RUN
- API 37: New endpoint request/account ringtone APIs from earlier registry; availability/device release not independently verified; physical NOT_RUN

API34 minSdk araştırma adayı, nihai minSdk/targetSdk ve OEM desteği onaylanmadı. API37 eski envanterden taşındı, gerçek kullanılabilirlik yeniden doğrulanmadı.

## Senaryolar
- CB-LIFE-014-01: First boot before unlock — INVALIDATE; ürün NOT_RUN
- CB-LIFE-014-02: User unlocks first time — NEW_SESSION_MANUAL; ürün NOT_RUN
- CB-LIFE-014-03: Relock after first unlock — ABORT_IF_WARNING_GAP; ürün NOT_RUN
- CB-LIFE-014-04: Secure screen lock — REQUIRE_ACTUAL_WARNING; ürün NOT_RUN
- CB-LIFE-014-05: Nonsecure swipe lock — REQUIRE_ACTUAL_WARNING; ürün NOT_RUN
- CB-LIFE-014-06: Interactive but proximity dark — ABORT; ürün NOT_RUN
- CB-LIFE-014-07: Ambient display only — ABORT; ürün NOT_RUN
- CB-LIFE-014-08: Screen turns off mid-warning — ABORT; ürün NOT_RUN
- CB-LIFE-014-09: App background / UI hidden — ABORT; ürün NOT_RUN
- CB-LIFE-014-10: Activity recreation no continuity — ABORT; ürün NOT_RUN
- CB-LIFE-014-11: Activity resumed but occluded — ABORT; ürün NOT_RUN
- CB-LIFE-014-12: Notification posted only — NO_PROOF; ürün NOT_RUN
- CB-LIFE-014-13: FSI denied — ABORT; ürün NOT_RUN
- CB-LIFE-014-14: FSI allowed but heads-up only — NO_PROOF; ürün NOT_RUN
- CB-LIFE-014-15: Notification permission denied — ABORT; ürün NOT_RUN
- CB-LIFE-014-16: Channel blocked — ABORT; ürün NOT_RUN
- CB-LIFE-014-17: CallStyle custom action hidden — ABORT; ürün NOT_RUN
- CB-LIFE-014-18: TalkBack cancel unreachable — ABORT; ürün NOT_RUN
- CB-LIFE-014-19: Sound completion but muted — ABORT; ürün NOT_RUN
- CB-LIFE-014-20: DND or silent enabled — ABORT; ürün NOT_RUN
- CB-LIFE-014-21: Doze active — ABORT; ürün NOT_RUN
- CB-LIFE-014-22: Maintenance window false idle flag — NO_PROOF; ürün NOT_RUN
- CB-LIFE-014-23: App standby delayed event — ABORT; ürün NOT_RUN
- CB-LIFE-014-24: Power saver or unknown restriction — ABORT; ürün NOT_RUN
- CB-LIFE-014-25: BAL silently blocked — ABORT; ürün NOT_RUN
- CB-LIFE-014-26: FGS start rejected — ABORT; ürün NOT_RUN
- CB-LIFE-014-27: Role held but service unbound — ABORT; ürün NOT_RUN
- CB-LIFE-014-28: Null binding system fallback — PRESERVE_SYSTEM; ürün NOT_RUN
- CB-LIFE-014-29: Process killed without onDestroy — INVALIDATE; ürün NOT_RUN
- CB-LIFE-014-30: Force stop during warning — INVALIDATE; ürün NOT_RUN
- CB-LIFE-014-31: Android15 pending intent canceled — INVALIDATE; ürün NOT_RUN
- CB-LIFE-014-32: Rebind old call after kill — NEW_SESSION_MANUAL; ürün NOT_RUN
- CB-LIFE-014-33: Reboot with persisted snapshot — INVALIDATE; ürün NOT_RUN
- CB-LIFE-014-34: Wall clock changed — USE_MONOTONIC; ürün NOT_RUN
- CB-LIFE-014-35: Deep sleep spans deadline — ABORT; ürün NOT_RUN
- CB-LIFE-014-36: Late timer after deadline — ABORT; ürün NOT_RUN
- CB-LIFE-014-37: Old-generation ready callback — IGNORE_STALE; ürün NOT_RUN
- CB-LIFE-014-38: Duplicate ready callback — NO_DUPLICATE; ürün NOT_RUN
- CB-LIFE-014-39: User cancel at boundary — ABORT; ürün NOT_RUN
- CB-LIFE-014-40: Manual answer or reject — PRESERVE_MANUAL; ürün NOT_RUN
- CB-LIFE-014-41: Other call or emergency — ABORT; ürün NOT_RUN
- CB-LIFE-014-42: Consent or role revoked — ABORT; ürün NOT_RUN
- CB-LIFE-014-43: All fictional readiness continuous — LOCKED_CANDIDATE; ürün NOT_RUN
- CB-LIFE-014-44: Notification privacy hidden content — ABORT; ürün NOT_RUN
- CB-LIFE-014-45: New call after old cancel token — IGNORE_STALE; ürün NOT_RUN
- CB-LIFE-014-46: Unexpected audio route change — ABORT; ürün NOT_RUN

## Model
14/14 süre fixture,24/24 olay izi;108 bağlam hücresi,2 varsayımsal aday;19683 üç değerli kombinasyon/1 aday/0 üretim yetkisi. Sabit kilit ve soyut model Android kabulü değildir. 14 fiziksel profil NOT_RUN.

## Maliyet
- monthly_server: 0 TL; actual NOT_VERIFIED
- annual_server: 0 TL; actual NOT_VERIFIED
- api: 0 TL; actual NOT_VERIFIED
- database: 0 TL external; actual NOT_VERIFIED
- storage: 0 TL external; actual NOT_VERIFIED
- license: 0 TL recurring; actual NOT_VERIFIED
- CI_CD: development separate; actual unknown; actual NOT_VERIFIED
- distribution: one-time/optional separate; actual unknown; actual NOT_VERIFIED
ZERO_COST_ACCEPTANCE_GATE BLOCKED. No paid services, runtime external APIs, GitHub/Codex/Work, production code or APK/AAB.

## Kabul
OEM01 belgesel sürüm matrisi ve minSdk adayı PASS (+2,4). API05/SEC01/SEC04/SEC05/UX04/CALL04 ve OEM02–05 OPEN; fiziksel uyarı/iptal, normal çağrı sürekliliği ve yarış güvenliği NOT_RUN. 16/50 PASS,34 OPEN,%46,4. 12 risk/5 kritik açık. TUR015 sonraki. Ham web snapshot yok.

## Paket
{"files": 401, "manifest": 400, "checks": 28, "sources": {"VERIFIED": 69, "PARTIALLY_VERIFIED": 16}, "apis": {"VERIFIED": 216, "PARTIALLY_VERIFIED": 1}, "qa_candidates": 315, "zip_sha": "82b1d79b542f74d8681fc8c38b9b5af54eb188d6d7818e55f1737d4ff4513e7e", "zip_size": 1024829}
375/375 tarihsel dosya korunumu; yeni CRC ve manifest tekrar okundu. Drive kapanışı dış durum kaydıyla.
