# CALLBASIC TUR016 — 2026-12-10

## Kapsam
Canlı Drive Kanon/Rapor listelerinde ileri tur bulunmadı. Beş referansın metadata SHA, ham geri alım boyutu ve çalışma ortamı SHA eşleşti; bağımsız izole uzak bayt rehash NOT_RUN. 427 üye,426/426 önceki manifest, CRC PASS. İki özgün Zero Cost belgesi korundu. TUR015 6 model/84 hücre ve tüm TUR007–014 modelleri değişmedi.

## Karar
OEM03 yalnız model bazlı belgesel kanıt matrisi PASS; API05/OEM04/05 OPEN. API34 araştırma adayı; primary device UNKNOWN; installed firmware/ROM/region/API/targetSdk unknown. Native HarmonyOS NEXT/5+ mevcut Android mimarisinin dışında; uyumluluk katmanı native Telecom kanıtı değildir. Eski Android uyumlu Huawei sürümleri yalnız exact native API/role doğrulanırsa aday. GMS/HMS zorunlu değil, gerçek bağımsızlık NOT_RUN. Normal telefon ve acil çağrı korunur, yetki belirsizliğinde NORMAL_CALL_ONLY (uyumsuz platformda sistemin kendi telefon uygulaması). Doze/pil/DND/lock/role bypass yok; yeni zorunlu izin yok. No retry/no blind restore/no global ring write/no parallel playback. 3/300/5 önerileri, bütün üretim yetkileri kapalı.

## Yeni kaynaklar
- CB-SRC-106 Pixel hardware specifications — https://support.google.com/pixelphone/answer/7158570?hl=en-GB — Pixel 8a 2024 hardware catalogue; extreme saver and update policy, not installed build. (VERIFIED; turn175217view0)
- CB-SRC-107 Pixel dual SIM — https://support.google.com/pixelphone/answer/9449293/how-to-use-dual-sims-on-your-google-pixel-phone — 87–107: Pixel 8/8 Pro and earlier second SIM calls go to voicemail during active call; Pixel 8a and later conditional concurrent calls with hold, both data enabled, auto data switching and carrier Wi-Fi calling. (VERIFIED; turn151312view7)
- CB-SRC-108 Pixel battery saver — https://support.google.com/pixelphone/answer/6187458?hl=en-GB — Official index describes Extreme Battery Saver pausing apps; direct open unavailable; no dialer-specific inference. (PARTIALLY_VERIFIED; turn204019search20; turn971284view9 failed)
- CB-SRC-109 OPPO A79 5G global specs — https://www.oppo.com/en/smartphones/series-a/a79-5g/specs/ — 132 CPH2557; 331–363 carrier-dependent network, BT5.3, USB-C, 3.5mm, ColorOS13.1; installed API unknown. (VERIFIED; turn151312view3; turn971284view11)
- CB-SRC-110 OPPO battery usage — https://support.oppo.com/en/answer/?aid=2171043 — Official index shows background activity usage; direct open failed; exact ColorOS controls unverified. (PARTIALLY_VERIFIED; turn151312search15; turn386043view4 failed)
- CB-SRC-111 realme 12 5G global specs — https://www.realme.com/global/realme-12-5g/specs — 292–320 USB-C, 3.5mm and realme UI5 Android14. (VERIFIED; turn151312view0)
- CB-SRC-112 realme support FAQ — https://www.realme.com/global/support/faq — 333–337 app notification, background/foreground activity and autolaunch controls; generic FAQ not specific dialer. (VERIFIED; turn386043view3)
- CB-SRC-113 OnePlus Nord 4 global specs — https://www.oneplus.com/global/nord-4/specs — 124 Android14/OxygenOS14.1; 222–228 dual nano-SIM, LTE carrier dependence; 279–293 USB-C earphone, alert slider. (VERIFIED; turn386043view7; turn175217view7)
- CB-SRC-114 vivo V40 TR specs — https://www.vivo.com/tr/products/param/v40 — 28–34 FuntouchOS14 Android14; 147–155 dual nano SIM/eSIM supported, 5G dual standby. Not simultaneous voice proof. (VERIFIED; turn151312view4; turn971284view12)
- CB-SRC-115 vivo X100 China specs — https://www.vivo.com.cn/vivo/param/x100 — 61 V2309A; 255–268 dual nano SIM, carrier/infrastructure/software dependence, conditional China Telecom VoLTE; 291–295 OriginOS4 Android14; 312–318 BT codecs. (VERIFIED; turn971284view2)
- CB-SRC-116 vivo support category — https://www.vivo.com/en/support/questionList?categoryId=10028 — Direct category lists notification privacy; index lists background power management; detailed answers not read. (PARTIALLY_VERIFIED; turn175217view2; turn386043search2)
- CB-SRC-117 Motorola moto g85 5G dual SIM — https://help.motorola.com/hc/3585/15/global/en-us/CGT1501102249.html — 5–9 Android15 model manual, physical SIM/eSIM both can make/receive calls; owner-only SIM settings. No simultaneous voice guarantee. (VERIFIED; turn386043view2)
- CB-SRC-118 Motorola moto g85 5G battery saver — https://help.motorola.com/hc/3585/14/global/en-us/CGjcb703131450.html — Official index: standard saver limits background; maximum saver pauses most apps; direct open failed. (PARTIALLY_VERIFIED; turn204019search1; turn971284view5 failed)
- CB-SRC-119 HONOR 200 MEA specs — https://www.honor.com/sa-en/support/content/en-us15875891/ — 397–399 HONOR200 MagicOS8 based on Android14; regional catalogue, not actual installed OS. (VERIFIED; turn386043view0)
- CB-SRC-120 HONOR app launch — https://www.honor.com/uk/support/content/en-us00414587/ — 369 generic app launch, secondary launch and background controls; no CallBasic-specific behavior. (VERIFIED; turn971284view7)
- CB-SRC-121 Huawei Pura 70 TR specs — https://consumer.huawei.com/tr/phones/pura70/specs/ — 79–81 EMUI14.2; 184–209 ADY-LX9 dual SIM 4G carrier-dependent; 220–236 BT5.2 digital USB-C earphones; Android API not specified. (VERIFIED; turn151312view1; turn175217view6)
- CB-SRC-122 Huawei Pura 70 China support — https://consumer.huawei.com/cn/support/pura70series/ — 15–34 series HarmonyOS4.2 features; does not specify current firmware of any individual device. (VERIFIED; turn175217view1)
- CB-SRC-123 Huawei HMS Core — https://consumer.huawei.com/cn/support/content/zh-cn15841718/ — 17,29–34 EMUI and HarmonyOS2–4.x scope, HMS and GMS can run on AOSP, GMS-dependent apps may fail on HMS. (VERIFIED; turn971284view1)
- CB-SRC-124 Huawei HarmonyOS 5+ app installation — https://consumer.huawei.com/cn/support/content/zh-cn16061787/ — 40–46 Android package installation depends on Zhuoyitong compatibility support; does not document native Android Telecom role. (VERIFIED; turn971284view0)
- CB-SRC-125 Huawei older OS app compatibility — https://consumer.huawei.com/cn/support/content/zh-cn00445315/ — 61–79 Android version and architecture constraints for older devices; not proof of specific EMUI API. (VERIFIED; turn386043view6)
- CB-SRC-126 Huawei EMUI background protection — https://consumer.huawei.com/en/support/content/en-us15850065/ — 17–40 FamCare-specific notification/app launch/background/optimization guidance; not transferable as CallBasic mandatory exemption. (VERIFIED; turn971284view8)
- CB-SRC-127 Huawei community NEXT description — https://consumer.huawei.com/za/community/details/topicId-277441/ — Community post describes pure HarmonyOS without Android apps; community/index lead only, official support compatibility layer is stronger evidence. (PARTIALLY_VERIFIED; turn151312search6)

## Model kapsamları
- M07 Google Pixel 8a — UK/global; Android; API installed unknown; Conditional simultaneous calls on two SIMs with first held; carrier Wi-Fi calling and data conditions; Actual route unknown; support UNKNOWN, physical NOT_RUN.
- M08 OPPO A79 5G CPH2557 — Global; ColorOS13.1; API unknown in direct specs; Carrier-dependent live network; exact IMS unknown; BT5.3, USB-C, 3.5mm; support UNKNOWN, physical NOT_RUN.
- M09 realme 12 5G — Global; realme UI5 Android14 documented; SIM/IMS actual unknown; global model distinct from TR 4G; USB-C, 3.5mm; support UNKNOWN, physical NOT_RUN.
- M10 OnePlus Nord 4 — Global; OxygenOS14.1 Android14; Dual nano-SIM; actual IMS unknown; USB-C earphones; alert slider; support UNKNOWN, physical NOT_RUN.
- M11 vivo V40 5G — TR; FuntouchOS14 Android14; Dual nano SIM/eSIM documented; 5G DSDS, not DSDA voice; Actual route unknown; support UNKNOWN, physical NOT_RUN.
- M12 vivo X100 V2309A — China; OriginOS4 Android14; Dual nano SIM; China carrier-specific VoLTE, not TR proof; BT codecs; route unknown; support UNKNOWN, physical NOT_RUN.
- M13 Motorola moto g85 5G — Global Android15 manual; Android15 manual, installed unknown; pSIM/eSIM both make/receive, simultaneous voice not established; Actual route unknown; support UNKNOWN, physical NOT_RUN.
- M14 HONOR 200 — MEA/UK; MagicOS8 Android14; Exact SIM/IMS unverified in direct MEA catalogue; Actual route unknown; support UNKNOWN, physical NOT_RUN.
- M15 Huawei Pura 70 ADY-LX9 — TR; EMUI14.2; actual Android API and role unknown; Dual SIM 4G; carrier-specific functionality; BT5.2/digital USB-C; support UNKNOWN, physical NOT_RUN.
- M16 Huawei Pura 70 series — China; HarmonyOS4.2 historical series docs; exact SKU/installed OS unknown; No transfer of TR modem/IMS support; Actual route unknown; support UNKNOWN, physical NOT_RUN.

## Model ve bölge ayrımı
Pixel 8a koşullu ikinci SIM çağrısı/hold davranışı, Pixel 8/8 Pro ve öncesinden farklı. Vivo X100 China OriginOS ile TR V40 FuntouchOS ayrı; Çin operatör bilgisi Türkiye’ye taşınamaz. Huawei TR EMUI 14.2 ile Çin Pura70 serisi HarmonyOS4.2 ayrı kapsam; HarmonyOS5+ Android paketlerini uyumluluk çözümüne bağlar. Native Android Telecom rolü ispatlanmamış. HONOR Global doğrudan teknik değerleri boş geldi; MEA katalog doğrulaması kullanıldı. Pixel saver, OPPO battery, Motorola saver, vivo ayrıntılı arka plan, Huawei community PARTIAL; OnePlus background, model-specific role/FSI/lock/Guardian davranışı ve actual VoLTE/VoWiFi unknown. Hiçbir model desteklenmiş sayılmaz.

## Fiziksel plan
10 model/bölge kapsamı × 16 boyut = 160 hücre; hepsi NOT_RUN. TUR015 14 boyut korundu; native platform ve GMS/HMS bağımsızlığı eklendi. Testler açık onaylı kontrollü cihazlar ve sentetik numaralarla; acil çağrı yalnız yetkili simülasyon; gerçek numara, IMEI, seri, görüşme içeriği arşivlenmez. Firmware/patch/ROM/CSC/operatör/aksesuar/onay değişikliği önceki kabulü geçersiz kılar. Model bazlı kesin ROLE_DIALER/InCallService, FSI, kilit, ses, gerçek cevapsızlık ve kimlik kanıtı yok.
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
- native_platform: Verify actual OS/API and native Telecom service; exclude compatibility container, unsupported platform or unknown — No Android installation or role claim on incompatible OS
- service_independence: Verify local core with GMS/HMS unavailable and internet off, with carrier network where needed — No mandatory external service; normal call behavior preserved

## Sentetik model
26 uygunluk fixture ve 21 kapsam fixture PASS; 19683 kombinasyon/1 varsayımsal aday/0 üretim izni. Sabit üretim kilidi bağımsız Android güvenlik kanıtı değildir.

## Maliyet
- monthly_server: 0 TL; gerçek NOT_VERIFIED
- annual_server: 0 TL; gerçek NOT_VERIFIED
- api: 0 TL; gerçek NOT_VERIFIED
- database: 0 TL external; gerçek NOT_VERIFIED
- storage: 0 TL external; gerçek NOT_VERIFIED
- license: 0 TL recurring; gerçek NOT_VERIFIED
- CI_CD: development separate; actual unknown; gerçek NOT_VERIFIED
- distribution: one-time/optional separate; actual unknown; gerçek NOT_VERIFIED
ZERO_COST_NOT_VERIFIED; bağımsız kapı BLOCKED. Ek ücretli hizmet/satın alma yok. Hat, cihaz ve ölçüm donanımı ayrı, gerçek maliyet doğrulanmadı.

## Kabul ve engeller
18/50 PASS,32 OPEN,%51,2 ağırlıklı belge teslimatı. 12 risk/5 kritik açık. 42 tarihsel QA + 559 aday =601 NOT_RUN. Fiziksel/emülatör/ham web snapshot/izole uzak bayt rehash NOT_RUN. GitHub, Codex, Work, üretim kodu, APK/AAB yok. TUR017 Türkiye operatörleri, çift SIM, VoLTE/VoWiFi ve hat izolasyonu sonraki.

## Paket
{"files": 449, "manifest": 448, "checks": 29, "sources": {"VERIFIED": 105, "PARTIALLY_VERIFIED": 22}, "api_count": 217, "qa_candidates": 559, "zip_sha": "f1f0710116621f56bc58d8d49d622382ce0e0290bb16c39c1ace4c451c911b35", "zip_size": 1235047, "fixtures": 26, "scope_fixtures": 21, "findings": 27}
427/427 tarihsel dosya, yeni ZIP CRC ve manifest geri okuma PASS. Drive dış durum kaydıyla.
