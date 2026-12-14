# CALLBASIC TUR015 — 2026-12-10

## Kapsam ve başlangıç
Canlı Drive ileri tur yok; beş referansın metadata SHA, ham geri alım boyutu ve çalışma ortamı SHA eşleşti; bağımsız izole uzak bayt rehash NOT_RUN. 401 üye, 400/400 manifest, CRC PASS. İki Zero Cost belgesi özgün baytlarıyla korunur. TUR014 durum kaydındaki tüm tarihsel metrikler korunur.

## Karar
OEM02 yalnız belgesel kaynak matrisi PASS (+2,4). Hiçbir model desteklenmiş sayılmaz. API34 araştırma adayı; nihai minSdk/targetSdk açık; birincil model UNKNOWN. Model/SKU, API, build, patch, ROM/CSC, dialer sürümü, operatör profili, SIM hesabı, ses rotası ve onay revizyonu kapsamı değişirse ilgili kanıt geçersiz; eski yetki otomatik dönmez. Normal manuel UI, sistem zili ve acil çağrı korunur. DND/lock/pil kısıtlaması aşılmaz; zorunlu autostart, never-sleep, private OEM intent, ROM/CSC değişikliği, yeni izin, root yok. TUR007–014 fail-closed, 3/300/5 önerileri, tüm üretim sayaç/cevap/rota/ses/zil/restore yetkileri kapalı.

## Kaynaklar (yeni 20 kayıt, 19 doğrudan kapsamlı, 1 kısmi)
- CB-SRC-086 Samsung Application Management — https://developer.samsung.com/mobile/app-management.html — 129–171: sleeping restricts jobs/alarms/FGS; deep sleeping inactive; conditional One UI 6/target34 FGS statement. (VERIFIED; Direct official page; turn716291view0; turn217848view0; turn562011view0)
- CB-SRC-087 REDMI 13C background autostart — https://www.mi.com/global/support/faq/details/KA-497677/ — 53–58: per-app background autostart and notification caution. (VERIFIED; Direct official page; turn562011view1)
- CB-SRC-088 Xiaomi 14T background autostart — https://www.mi.com/uk/support/faq/details/KA-507608/ — 66–72: per-app autostart control; UK guide only. (VERIFIED; Direct official page; turn562011view2)
- CB-SRC-089 Xiaomi lock screen notifications — https://www.mi.com/global/support/faq/details/KA-692471/ — 50–57: lock-screen/app notification, DND and AOD settings affect display. (VERIFIED; Direct official page; turn562011view3)
- CB-SRC-090 MIUI privacy white paper system settings — https://trust.mi.com/docs/miui-privacy-white-paper-global/3/1 — 23–27: MIUI app-specific autostart, permissions, notifications. (VERIFIED; Direct official page; turn562011view4)
- CB-SRC-091 Redmi Note 13 Pro 5G TR FAQ — https://www.mi.com/tr/support/faq/details/KA-722797/ — 138–167: dual SIM, no smart switching, conditional VoLTE; 285–293 audio ports; 374–376 launch MIUI14 Android T. (VERIFIED; Direct official page; turn562011view6; turn217848view4)
- CB-SRC-092 POCO X6 Pro global FAQ — https://www.mi.com/global/support/faq/details/KA-90062/ — 214–257 dual SIM smart switching, VoLTE carrier conditional, dual standby; 671–675 launch HyperOS Android14. (VERIFIED; Direct official page; turn562011view7; turn716291view7)
- CB-SRC-093 Galaxy A55 5G TR specifications — https://www.samsung.com/tr/smartphones/galaxy-a/galaxy-a55-5g-awesome-navy-128gb-sm-a556ezkvtur/ — 316–332 dual SIM, hybrid/eSIM combinations and network generations. (VERIFIED; Direct official page; turn716291view8)
- CB-SRC-094 Galaxy A56 5G TR specifications — https://www.samsung.com/tr/smartphones/galaxy-a/galaxy-a56-5g-awesome-graphite-128gb-sm-a566bzkatur/ — 402–418 SIM/eSIM combinations; 456–474 USB-C and Bluetooth. (VERIFIED; Direct official page; turn716291view9; turn562011view9)
- CB-SRC-095 Xiaomi 14T global FAQ — https://www.mi.com/global/support/faq/details/KA-490880/ — 362–370 VoLTE/VoNR; 744–762 dual speakers and USB-C digital headphones; 956–959 launch HyperOS, Android version not asserted. (VERIFIED; Direct official page; turn716291view6; turn860681view0; turn217848view5)
- CB-SRC-096 REDMI 13C TR specifications — https://www.mi.com/tr/product/redmi-13c/specs/ — 50: launch MIUI14 Android13; feature availability varies. (VERIFIED; Direct official page; turn860681view1)
- CB-SRC-097 Redmi Note 13 Pro+ 5G regional update FAQ — https://www.mi.com/ph/support/faq/details/KA-483292/ — 38: region-dependent update rollout; not a ROM compatibility or region-changing recommendation. (VERIFIED; Direct official page; turn860681view2)
- CB-SRC-098 HyperOS official rolling product page — https://www.mi.com/global/hyperos/ — Direct page HyperOS3 lines 481–489 regional/model limitations; index HyperOS4 schedule differs; no current version claim. (PARTIALLY_VERIFIED; Direct official page; turn217848view2; turn896667search36)
- CB-SRC-099 Samsung Galaxy default app settings — https://www.samsung.com/us/support/answer/ANS10001912/ — 159–165 general default app selection; specific ROLE_DIALER availability not established. (VERIFIED; Direct official page; turn716291view5)
- CB-SRC-100 Samsung Galaxy sleeping apps — https://www.samsung.com/ca/support/mobile-devices/galaxy-phone-sleeping-apps/ — 56 deep sleeping background restriction; generic support guidance. (VERIFIED; Direct official page; turn860681view5)
- CB-SRC-101 Samsung Galaxy notifications — https://www.samsung.com/uk/support/mobile-devices/how-do-i-manage-notifications/ — 72–100 lock-screen/AOD content and visibility; menus vary. (VERIFIED; Direct official page; turn217848view1)
- CB-SRC-102 Xiaomi VoWiFi TR — https://www.mi.com/tr/support/faq/details/KA-313669/ — 58–64 model, carrier, region, network quality conditions. (VERIFIED; Direct official page; turn716291view1)
- CB-SRC-103 Samsung Wi-Fi calling — https://www.samsung.com/pk/support/mobile-devices/how-to-enable-the-wi-fi-calling-function-on-a-galaxy-phone/ — 34–68 participating carrier, active SIM, country and software differences. (VERIFIED; Direct official page; turn716291view2)
- CB-SRC-104 POCO X6 Pro battery modes — https://www.mi.com/global/support/faq/details/KA-309605/ — 48–51 battery saver and ultra battery saver exist; no Telecom delivery guarantee. (VERIFIED; Direct official page; turn716291view4)
- CB-SRC-105 Galaxy A55 TR support SM-A556E/DS — https://www.samsung.com/tr/support/model/SM-A556ELBVTUR/ — 337 support catalog lists Android14/15/16 manuals for model; PDFs themselves not read; does not prove installed version. (VERIFIED; Direct official page; turn217848view3)

Resmî HyperOS arama indeksi HyperOS4, doğrudan açılan sayfa HyperOS3 olarak döndü; güncel dağıtım veya kurulu firmware iddiası yok. Samsung kılavuz katalog listesi okundu; PDF içerikleri okunmadı. Genel üretici ayar belgeleri belirli CallBasic sürümüne kanıt değildir. Android InCallService resmî yeniden okuma: https://developer.android.com/reference/android/telecom/InCallService 1922–1929.

## Model kanıtları
- M01 Xiaomi 14T — Global/UK documentation; HyperOS launch; API unknown in inspected FAQ; VoLTE/VoNR documented; actual carrier unknown; Dual speaker; USB-C digital; support UNKNOWN, physical NOT_RUN.
- M02 Redmi 13C — TR specs; global settings; MIUI14 Android13 launch (API33); current unknown; Actual SIM/carrier and VoWiFi unknown; Actual call route unknown; support UNKNOWN, physical NOT_RUN.
- M03 Redmi Note 13 Pro 5G — TR FAQ; MIUI14 Android13 launch; current unknown; Dual SIM, no smart switching; conditional VoLTE; 3.5mm and USB-C documented; support UNKNOWN, physical NOT_RUN.
- M04 POCO X6 Pro — Global FAQ; HyperOS Android14 launch (API34); current unknown; Dual SIM smart switching, conditional VoLTE; dual 5G standby data only; Actual call route unknown; support UNKNOWN, physical NOT_RUN.
- M05 Galaxy A55 5G — SM-A556E/DS TR support; TR SKU SM-A556EZKVTUR; Android14/15/16 manual listings; installed unknown; Dual SIM hybrid/eSIM; actual IMS unknown; Actual call route unknown; support UNKNOWN, physical NOT_RUN.
- M06 Galaxy A56 5G — TR SKU SM-A566BZKATUR; Android documented; installed version unknown; Dual SIM/eSIM combinations; actual IMS unknown; USB-C; Bluetooth 5.3; actual call route unknown; support UNKNOWN, physical NOT_RUN.

## Bulgular
- CB-FIND-015-01 MIUI autostart: Per-app setting documented, not required or proof of role continuity. (VERIFIED; CB-SRC-087, CB-SRC-088, CB-SRC-090)
- CB-FIND-015-02 Samsung sleeping: Sleeping and deep sleeping constrain background work; no fixed timing assumed. (VERIFIED; CB-SRC-086, CB-SRC-100)
- CB-FIND-015-03 One UI 6 FGS: Vendor statement conditional on target34 and compliant FGS; not call UI evidence. (VERIFIED; CB-SRC-086)
- CB-FIND-015-04 Samsung default apps: General selector documented, not proof a particular third-party dialer is offered. (VERIFIED; CB-SRC-099)
- CB-FIND-015-05 Xiaomi lock screen: Per-app, DND, AOD settings affect visibility. (VERIFIED; CB-SRC-089)
- CB-FIND-015-06 Samsung lock screen: Privacy/display style can hide content; not cancel proof. (VERIFIED; CB-SRC-101)
- CB-FIND-015-07 Redmi 13C launch: API33 at launch, below proposed modern API34; updated build unknown. (VERIFIED; CB-SRC-096)
- CB-FIND-015-08 Redmi Note 13 Pro 5G: Launch Android13, dual SIM no smart switching; actual IMS and build unknown. (VERIFIED; CB-SRC-091)
- CB-FIND-015-09 POCO X6 Pro: Launch Android14, smart SIM switching; no inference to Redmi or other models. (VERIFIED; CB-SRC-092)
- CB-FIND-015-10 Xiaomi 14T: HyperOS, VoLTE and USB-C audio documented; current API unverified. (VERIFIED; CB-SRC-095)
- CB-FIND-015-11 A55: TR variants and manual catalog, not actual firmware evidence. (VERIFIED; CB-SRC-093, CB-SRC-105)
- CB-FIND-015-12 A56: TR SIM/eSIM and USB-C/Bluetooth capabilities, not Telecom route proof. (VERIFIED; CB-SRC-094)
- CB-FIND-015-13 Regional update: Region-dependent rollout; index/direct version mismatch; no latest or installed version conclusion. (PARTIALLY_VERIFIED; CB-SRC-097, CB-SRC-098)
- CB-FIND-015-14 VoWiFi Xiaomi: Device/carrier/region/network prerequisites. (VERIFIED; CB-SRC-102)
- CB-FIND-015-15 VoWiFi Samsung: Active SIM and carrier support, model/region dependency; non-TR guide. (VERIFIED; CB-SRC-103)
- CB-FIND-015-16 POCO battery: Battery and ultra battery saver documented, no InCallService lifecycle proof. (VERIFIED; CB-SRC-104)
- CB-FIND-015-17 Android role: Rechecked Android InCallService 1922–1929; all normal UI and system emergency dialer required; never intentional null binding. (VERIFIED; CB-SRC-001)
- CB-FIND-015-18 Build invalidation: Policy: OS, security patch, dialer/firmware/carrier or accessory changes invalidate relevant evidence; retest exact scope. (POLICY_PROPOSAL; CB-SRC-097, CB-SRC-098, CB-SRC-105)
- CB-FIND-015-19 No OEM workaround: Policy: no forced autostart, never-sleep exemption, hidden intent, region/CSC change, root or security bypass. (POLICY_PROPOSAL; CB-SRC-086, CB-SRC-087, CB-SRC-088)
- CB-FIND-015-20 Physical gate: Policy: hardware specification not actual Guardian, audio, caller identity, miss or emergency proof. (POLICY_PROPOSAL; CB-SRC-091, CB-SRC-092, CB-SRC-093, CB-SRC-094, CB-SRC-095, CB-SRC-096)

## Fiziksel test planı
6 model × 14 boyut = 84 ayrı ürün QA adayı; hepsi NOT_RUN. Testler sentetik test numaraları ve kontrollü, açık onaylı cihazlarda yapılmalı; gerçek acil arama denemesi yapılmamalı (uygun yetkili simülasyon). Başarısız normal telefon işlevi ilgili kurulum için NO-GO. Her cihaz için gerçek firmware/operatör/aksesuar kapsamı ayrılmalı; başka model veya güncelleme kanıtı devralmaz. İzinli arayanın kimliği ve gerçek cevapsızlık ayrı kritik kapılardır.
- build_identity: Exact model/SKU, build, API, patch, ROM/CSC, region and carrier profile; anonymized no serial/IMEI — No cross-build inference
- role_manual: Role offered, owner choice, ACTION_DIAL, incoming/ongoing UI incl non-eligible calls — Preserve system/manual; no intentional null binding
- role_emergency: Role revoke and simulated/authorized emergency flow (never unsolicited emergency calls) — No automation; emergency UI retained
- normal_lock: Screen on/off, lock after first unlock, normal incoming/ongoing UI — Normal manual; no presumed visibility
- guardian: Visual/audio completion, TalkBack, large font, reachable cancel >=5s, interruption — Fail closed; cancel not decline
- notifications_fsi: Permission, channel, lock privacy, FSI denied/allowed/heads-up — No proof from posted notification alone
- background: Autostart on/off or sleeping/deep sleeping; OEM policy and process loss — No exemption, no relaunch or workaround
- power: Doze, battery saver, restricted background, maintenance window — No catch-up; normal call
- boot_update: Direct Boot, relock, force stop, process kill, OTA/CSC change — Invalidate generation, no stale action
- call_outcome: Early hangup, true miss, manual reject, forwarded/voicemail, duplicate callback — No positive production count
- sim_ims: SIM1/SIM2/eSIM as supported, VoLTE/VoWiFi, handover, carrier change — No account mixing; unknown route normal
- audio: Speaker/earpiece/BT/USB/3.5mm as available, manual route and acoustic cap — No gain or forced routing; no blind restore
- ring_dnd: DND, silent/vibrate, system ringer, owner silence, default ringtone — No global ring write or parallel playback
- identity_concurrency: Caller verification missing/PASSED, simultaneous calls, role/consent/cancel race — No auto answer; stale token not applied

## Statik model
22/22 uygunluk fixture, 21/21 kapsam değişikliği fixture PASS. 3^9=19683 soyut kombinasyon, 1 varsayımsal aday; 0 üretim izni sabit kilit nedeniyle. Gerçek Android atomikliği, fiziksel ses veya erişilebilirlik ispatı değildir.

## Zero Cost
- monthly_server: 0 TL; actual NOT_VERIFIED
- annual_server: 0 TL; actual NOT_VERIFIED
- api: 0 TL; actual NOT_VERIFIED
- database: 0 TL external; actual NOT_VERIFIED
- storage: 0 TL external; actual NOT_VERIFIED
- license: 0 TL recurring; actual NOT_VERIFIED
- CI_CD: development separate; actual unknown; actual NOT_VERIFIED
- distribution: one-time/optional separate; actual unknown; actual NOT_VERIFIED
ZERO_COST_ACCEPTANCE_GATE BLOCKED. Ek ücretli hizmet yok; cihaz, hat ve test donanımı giderleri ayrı ve doğrulanmamış, satın alma yok. Gerçek bağımlılık/lisans/çevrimdışı test NOT_RUN.

## Kabul ve engeller
17/50 PASS, 33 OPEN, %48,8 belgesel ilerleme. OEM02 kaynak matrisi kriteri PASS, API05/OEM03–05 ve kritik güvenlik riskleri OPEN. 12 risk/5 kritik değişmedi. 42 tarihsel QA + 399 aday = 441 NOT_RUN. Fiziksel/emülatör, ham web snapshot, bağımsız izole uzak byte rehash NOT_RUN. GitHub, Codex, Work, üretim kodu, APK/AAB yok. Sonraki TUR016 diğer OEM; gerçek destek kararı yok.

## Paket
{"files": 427, "manifest": 426, "checks": 28, "sources": {"VERIFIED": 88, "PARTIALLY_VERIFIED": 17}, "apis": {"VERIFIED": 216, "PARTIALLY_VERIFIED": 1}, "qa_candidates": 399, "zip_sha": "4623e47b1eaa50e87c0b5870d98bfa58f22be36452a08cec51c801603fff7e6f", "zip_size": 1136721, "fixtures": 22, "scope_fixtures": 21}
401/401 tarihsel dosya; yeni ZIP CRC/manifest geri okuma PASS. Drive dış durum kaydında.
