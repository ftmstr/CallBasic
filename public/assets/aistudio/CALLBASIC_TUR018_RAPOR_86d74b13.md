# CALLBASIC TUR018 — Rakip ve marka araştırması
11.12.2026 | v0.18.0 | DOCUMENTARY ONLY / HARD NO-GO

## Önceki zincir
TUR017 469 dosya, 468/468 manifest, CRC ve dört Drive dosyası + iki özgün politika SHA256 çalışma alanında eşleşti. İleri tur sorgusu sonuçsuz (kapsam sınırlı, atomik kilit yok). 26/26 önceki statik QA tarihsel, 607 ürün adayı ve 42 tarihsel QA NOT_RUN korunur.

## Yöntem
Google Play paket kimliğiyle tekilleştirildi. 25 aday: 9 doğrudan mağaza metni, 16 yalnız indeks özeti; 0 tam alan denetimi. 275 özellik hücresi, bilinmeyenler açık UNKNOWN; fiziksel 0, mağaza yorumu kullanıcı beyanı. Doğrudan liste erişimi bile uygulamanın gerçek davranışı değil. Diğer mağazalar, Türkiye'de gerçek kurulum, güncel fiyat, bağımsız gizlilik politikası tam metni ve tüm yorumlar henüz denetlenmedi. Store metinleri önbellek/locale farkı içerir, başlık/gövde yorum sayıları çelişkileri korunur.

## Rakipler
- CB-COMP-001 Auto Answer – Hands-Free Calls — DIRECT_LISTING; direct; https://play.google.com/store/apps/details?id=com.slendermind.autoanswerpro; auto_answer: saved contacts; selected contacts premium; trusted_contacts: selected premium; speaker: optional; permissions: contacts; screening role; optional AccessibilityService; privacy: no collection/share, offline, no ads claimed; pricing: one-time premium; delay 0–10s premium; android: 8+ claim; downloads: 500+; updated: 2026-07-27
- CB-COMP-002 Easy Call & Answer — DIRECT_LISTING; direct; https://play.google.com/store/apps/details?id=com.nirotem.easycallandanswer.premium; auto_answer: selected contacts; trusted_contacts: pre-selected contacts; speaker: automatic claimed; lock_screen: custom lock screen claim; not actual locked-device proof; privacy: no third-party sharing declared; collection may occur; pricing: in-app purchases; senior: large view, one tap; downloads: 1K+
- CB-COMP-003 Auto Answer Call — DIRECT_LISTING; direct; https://play.google.com/store/apps/details?id=naveen.autoanswercall; auto_answer: 5/10/15/25/30s delay; speaker: auto loudspeaker; pricing: ads; complaints: 2019-11-13 calls disengaged; 2020-04-02 answer/speaker failure; 2022-05-07 manual and auto answer failure; downloads: 50K+; rating: 1.0; reviews: 370 header / 357 body; updated: 2019-07-12
- CB-COMP-004 Vani Dialer / Answer Calls by Voice — DIRECT_LISTING; adjacent; https://play.google.com/store/apps/details?id=bolo.codeplay.com.bolo; auto_answer: voice-command answer; not repeat-call automatic; speaker: voice command; privacy: newer search index mentions online recognition fallback; direct older page differs; pricing: ads + IAP; complaints: 2020-07-08 voice recognition delayed/failed; another review ringtone interruption; android: dual SIM claim, not verified; senior: touch-free voice controls; downloads: 5M+; rating: 4.2; reviews: 90.1K
- CB-COMP-005 Auto Answer Call — Raise to Ear — DIRECT_LISTING; direct; https://play.google.com/store/apps/details?id=com.phonephreak.motionaccept; auto_answer: proximity gesture; volume: optional ringer reduction; permissions: AccessibilityService accept/end and popup; default_role: claims existing phone app retained; privacy: no data collected/shared declared; pricing: IAP, no ads claim; complaints: 2025-02-06 Pixel 9 Pro answers but no audio; 2024-11-14 premium activation and intermittent answer; 2024-10-09 tutorial freeze; downloads: 100K+; rating: 3.3; reviews: 296 header / 294 body; updated: 2024-10-07
- CB-COMP-006 Simple Phone — DIRECT_LISTING; adjacent; https://play.google.com/store/apps/details?id=ch.heuscher.simplephone; repeat: repeat callers DND exception claimed, not auto answer; speaker: manual audio route choice; default_role: replaces dialer claim; privacy: offline, no ads, no collection/share declared; pricing: no ads claim, price unknown; senior: 48dp+ targets, large text, haptic, confirm call/end; downloads: 1K+; updated: 2026-07-17
- CB-COMP-007 BIG Phone for Seniors — DIRECT_LISTING; adjacent; https://play.google.com/store/apps/details?id=name.kunes.android.launcher.bigphone; trusted_contacts: favorites only, not auto-answer permission; privacy: no data collection/sharing declared; pricing: IAP; free 5 history items and keypad disabled in call; android: family Android 2.2+ claim; actual modern build unknown; senior: large dialer, high contrast, TalkBack, hardware keyboard; downloads: 500K+; updated: 2026-07-02
- CB-COMP-008 Senior Safety Phone – Big Icon — DIRECT_LISTING; adjacent; https://play.google.com/store/apps/details?id=com.senior_safety_phone; pricing: ads/IAP; complaints: 2021-01-23 incoming screen absent; 2022-10-31 subscription/change settings concerns; 2021-04-19 positive usability; android: Android 15 support claimed in changelog; senior: large shortcuts and dark mode; downloads: 100K+; rating: 3.4; reviews: 445 header / 423 body
- CB-COMP-009 BIG Launcher — DIRECT_LISTING; adjacent; https://play.google.com/store/apps/details?id=name.kunes.android.launcher.demo; pricing: IAP; complaints: 2026-07-26 contacts/price concern; 2020-10-05 default dialer handoff concern; developer responses dispute or explain; senior: large home UI; downloads: 1M+; rating: 4.2; reviews: 8.06K
- CB-COMP-010 Auto Answer — INDEX_ONLY; direct; https://play.google.com/store/apps/details?id=com.agswamysoft.autoanswer; auto_answer: delay; speaker: connected headset or speaker
- CB-COMP-011 Ring Guard — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.ringguard.app; trusted_contacts: whitelisted ringing; repeat: repeat caller bypass; permissions: audio settings; android: 8+ claim
- CB-COMP-012 EasyCall: Big Senior Launcher — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.easycall.seniorkids; pricing: IAP; senior: photo buttons; one-touch calls
- CB-COMP-013 Juno Easy Launcher Big Buttons — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.dm.seniorlauncher; pricing: one-time/family library indexed in turn533439search31; senior: big text/buttons, in-call hangup
- CB-COMP-014 Simple Phone: Senior Launcher — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.citizen.app; default_role: claims replaces phone app; actual role unknown; senior: senior home screen and phone app
- CB-COMP-015 Senior phone easy — INDEX_ONLY; direct; https://play.google.com/store/apps/details?id=com.kiltdesign.matherphone; auto_answer: feature claim; permissions: accessibility, notification, overlay or phone may be needed; senior: large buttons/contacts
- CB-COMP-016 Auto Answer – Raise To Answer — INDEX_ONLY; direct; https://play.google.com/store/apps/details?id=com.u09apps.autoanswer.raiseanswer; auto_answer: specific contacts; raise; trusted_contacts: specific contacts; default_role: required per listing
- CB-COMP-017 Chakkyo / 着許｜オート受話 — INDEX_ONLY; direct; https://play.google.com/store/apps/details?id=com.chakkyo.app; auto_answer: registered contacts; +81 formatting claim; trusted_contacts: contacts
- CB-COMP-018 Auto Answer Call—Assistant — INDEX_ONLY; direct; https://play.google.com/store/apps/details?id=com.agecalculator.protoos; auto_answer: saved/unknown toggle; trusted_contacts: saved contacts option; permissions: call screening claim; default_role: claims no change; privacy: call recording advertised; excluded from CallBasic
- CB-COMP-019 Avibrim: Custom Call Vibration — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.avibrim; trusted_contacts: contact settings; repeat: repeat callers; missed reminder; volume: vibration strength only; default_role: caller ID/spam role claim; pricing: one-time Pro
- CB-COMP-020 SimQuiet: Dual SIM Silent — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.simquiet.app; trusted_contacts: starred contacts; repeat: repeat callers can ring; permissions: caller ID/spam role; notification claim; android: 10+ claim
- CB-COMP-021 Contacts Only – Ring Blocker — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.aptora.contactsonly; trusted_contacts: system known/unknown contacts distinction; repeat: persistent caller exception; permissions: claims no contact-list read
- CB-COMP-022 OneTap Call: Big Buttons — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.jxdtw.onetapcall; auto_answer: app calls only; cellular auto-answer not established; privacy: contacts local claim; pricing: one contact free; senior: family dialer
- CB-COMP-023 Sampark: Senior Calling App — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.sampark.call; senior: large buttons, voice dialer, SOS
- CB-COMP-024 Big Phone – Easy Senior Dialer — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.raj.bigphone.seniordialer; volume: loud calls claim; default_role: required claim; pricing: auto-renewing subscription; senior: 6 favorites, large call screen
- CB-COMP-025 Büyük Tuşlu Telefon – Yaşlılar — INDEX_ONLY; adjacent; https://play.google.com/store/apps/details?id=com.kavela.yaslimodu; default_role: home role claim only; senior: large dialpad and incoming answer/reject buttons

## Bulgular
- CB-FIND-018-01 Direct competition: Selected contacts and speaker exist in listings; not unique (CB-SRC-138, CB-SRC-139)
- CB-FIND-018-02 Repeat distinction: Repeat ringing/DND exception is not automatic answer (CB-SRC-143, CB-SRC-148, CB-SRC-157)
- CB-FIND-018-03 Manual continuity: User reports incoming UI missing or calls disengaged; test signal only (CB-SRC-140, CB-SRC-145)
- CB-FIND-018-04 Audio confirmation: Pixel 9 Pro review reports no audio after answer; no causal inference (CB-SRC-142)
- CB-FIND-018-05 Accessibility: Large targets, contrast and TalkBack advertised; independently test (CB-SRC-143, CB-SRC-144)
- CB-FIND-018-06 Voice alternatives: Voice-triggered answer is distinct from repeat caller; newer fallback claim not verified (CB-SRC-141)
- CB-FIND-018-07 Monetization: IAP, ads and subscriptions are market claims, not CallBasic approval (CB-SRC-138, CB-SRC-140, CB-SRC-161)
- CB-FIND-018-08 Historical mark: US serial 74155102 secondary lead; cancellation not primary-confirmed (CB-SRC-170, CB-SRC-171, CB-SRC-172)
- CB-FIND-018-09 National/union search: TR/EU/WIPO name result unavailable; no clearance (CB-SRC-163, CB-SRC-164, CB-SRC-165, CB-SRC-166, CB-SRC-167, CB-SRC-168, CB-SRC-169)
- CB-FIND-018-10 Permissions: No new AccessibilityService or screening approach selected; Play review not approved (CB-SRC-173, CB-SRC-174, CB-SRC-175)
- CB-FIND-018-11 Privacy: Developer disclosure not audit; local no-recording/no external verification retained (CB-SRC-138, CB-SRC-174)
- CB-FIND-018-12 Scope: OneTap app calls not cellular evidence; no VoIP replacement (CB-SRC-159)

## Marka
TÜRKPATENT formu okunabilir fakat sonuç yok; TMview sonuç yok; WIPO doğrulama engeli; USPTO özgün vaka sonucu yok. İkincil iki kaynak 74155102 CALLBASIC BASICOMPUTER CORPORATION; birinde iptal kaydı; kesin hak statüsü veya tescil uygunluğu çıkarılmaz. Nice 9 aday; 38/42 yalnız kapsam gerektirirse. İsim korunur. MARK_CLEARANCE_NOT_VERIFIED.

## Kaynak sicili
- CB-SRC-138 Auto Answer – Hands-Free Calls — https://play.google.com/store/apps/details?id=com.slendermind.autoanswerpro — VERIFIED — turn903521view0
- CB-SRC-139 Easy Call & Answer — https://play.google.com/store/apps/details?id=com.nirotem.easycallandanswer.premium — VERIFIED — turn903521view2
- CB-SRC-140 Auto Answer Call — https://play.google.com/store/apps/details?id=naveen.autoanswercall — VERIFIED — turn903521view3
- CB-SRC-141 Vani Dialer / Answer Calls by Voice — https://play.google.com/store/apps/details?id=bolo.codeplay.com.bolo — VERIFIED — turn903521view4
- CB-SRC-142 Auto Answer Call — Raise to Ear — https://play.google.com/store/apps/details?id=com.phonephreak.motionaccept — VERIFIED — turn741804view3
- CB-SRC-143 Simple Phone — https://play.google.com/store/apps/details?id=ch.heuscher.simplephone — VERIFIED — turn741804view8
- CB-SRC-144 BIG Phone for Seniors — https://play.google.com/store/apps/details?id=name.kunes.android.launcher.bigphone — VERIFIED — turn741804view4
- CB-SRC-145 Senior Safety Phone – Big Icon — https://play.google.com/store/apps/details?id=com.senior_safety_phone — VERIFIED — turn903521view9
- CB-SRC-146 BIG Launcher — https://play.google.com/store/apps/details?id=name.kunes.android.launcher.demo — VERIFIED — turn480770view4
- CB-SRC-147 Auto Answer — https://play.google.com/store/apps/details?id=com.agswamysoft.autoanswer — PARTIALLY_VERIFIED — turn533439search12
- CB-SRC-148 Ring Guard — https://play.google.com/store/apps/details?id=com.ringguard.app — PARTIALLY_VERIFIED — turn533439search35
- CB-SRC-149 EasyCall: Big Senior Launcher — https://play.google.com/store/apps/details?id=com.easycall.seniorkids — PARTIALLY_VERIFIED — turn533439search4
- CB-SRC-150 Juno Easy Launcher Big Buttons — https://play.google.com/store/apps/details?id=com.dm.seniorlauncher — PARTIALLY_VERIFIED — turn533439search17
- CB-SRC-151 Simple Phone: Senior Launcher — https://play.google.com/store/apps/details?id=com.citizen.app — PARTIALLY_VERIFIED — turn533439search41
- CB-SRC-152 Senior phone easy — https://play.google.com/store/apps/details?id=com.kiltdesign.matherphone — PARTIALLY_VERIFIED — turn780820search18
- CB-SRC-153 Auto Answer – Raise To Answer — https://play.google.com/store/apps/details?id=com.u09apps.autoanswer.raiseanswer — PARTIALLY_VERIFIED — turn780820search24
- CB-SRC-154 Chakkyo / 着許｜オート受話 — https://play.google.com/store/apps/details?id=com.chakkyo.app — PARTIALLY_VERIFIED — turn780820search15
- CB-SRC-155 Auto Answer Call—Assistant — https://play.google.com/store/apps/details?id=com.agecalculator.protoos — PARTIALLY_VERIFIED — turn780820search23
- CB-SRC-156 Avibrim: Custom Call Vibration — https://play.google.com/store/apps/details?id=com.avibrim — PARTIALLY_VERIFIED — turn780820search30
- CB-SRC-157 SimQuiet: Dual SIM Silent — https://play.google.com/store/apps/details?id=com.simquiet.app — PARTIALLY_VERIFIED — turn780820search33
- CB-SRC-158 Contacts Only – Ring Blocker — https://play.google.com/store/apps/details?id=com.aptora.contactsonly — PARTIALLY_VERIFIED — turn780820search32
- CB-SRC-159 OneTap Call: Big Buttons — https://play.google.com/store/apps/details?id=com.jxdtw.onetapcall — PARTIALLY_VERIFIED — turn780820search8
- CB-SRC-160 Sampark: Senior Calling App — https://play.google.com/store/apps/details?id=com.sampark.call — PARTIALLY_VERIFIED — turn780820search0
- CB-SRC-161 Big Phone – Easy Senior Dialer — https://play.google.com/store/apps/details?id=com.raj.bigphone.seniordialer — PARTIALLY_VERIFIED — turn780820search2
- CB-SRC-162 Büyük Tuşlu Telefon – Yaşlılar — https://play.google.com/store/apps/details?id=com.kavela.yaslimodu — PARTIALLY_VERIFIED — turn780820search5
- CB-SRC-163 TÜRKPATENT marka araştırma — https://www.turkpatent.gov.tr/research — VERIFIED — turn903521view10
- CB-SRC-164 TÜRKPATENT Nice classification — https://www.turkpatent.gov.tr/marka-nice-siniflandirma — VERIFIED — turn480770view3
- CB-SRC-165 EUIPO availability — https://www.euipo.europa.eu/en/trade-marks/before-applying/availability — PARTIALLY_VERIFIED — turn533439search7; turn903521view11 failed
- CB-SRC-166 TMview — https://www.tmdn.org/tmview/ — PARTIALLY_VERIFIED — turn570146view0
- CB-SRC-167 WIPO Global Brand Database — https://www.wipo.int/en/web/global-brand-database/index — VERIFIED — turn903521view12
- CB-SRC-168 WIPO search interface — https://branddb.wipo.int/en — PARTIALLY_VERIFIED — turn570146view1
- CB-SRC-169 WIPO Nice class 9 — https://www.wipo.int/classifications/nice/nclpub/en/fr/?class_number=9 — PARTIALLY_VERIFIED — turn533439search32; turn903521view13 empty
- CB-SRC-170 CALLBASIC historical lead — https://uspto.report/company/basicomputer-corporation — PARTIALLY_VERIFIED — turn480770search1
- CB-SRC-171 CALLBASIC owner cross-check — https://getcopymark.com/trademark/owner/basicomputer-corporation — PARTIALLY_VERIFIED — turn480770search0
- CB-SRC-172 USPTO TSDR — https://tsdr.uspto.gov/ — PARTIALLY_VERIFIED — turn480770view0
- CB-SRC-173 Google Play AccessibilityService policy — https://support.google.com/googleplay/android-developer/answer/10964491?hl=en — VERIFIED — turn480770view1
- CB-SRC-174 Google Play User Data — https://support.google.com/googleplay/android-developer/answer/10144311 — VERIFIED — turn480770view2
- CB-SRC-175 Google Play call log policy — https://support.google.com/googleplay/android-developer/answer/10208820?hl=en-BZ — PARTIALLY_VERIFIED — turn570146search18

## Kabul
MARKET01/03/04/05 yalnız belge teslimi PASS; MARKET02 OPEN. 23/50, %56.8 ağırlıklı, 18/24 taslak tur. OEM04 plan PASS; CALL04/OEM05/API05 OPEN; AUDIO01–05 belgesel PASS. 12 risk/5 kritik, primary device UNKNOWN. 12 üretici/16 model bölgesi,244 OEM hücresi ve TUR007–017 tüm modeller korunur. Guardian, 3/300/5 önerileri, Mimari B, manuel UI, varsayılan kapalı, fail-closed/no retry/no blind restore/no global ring write/no parallel playback. 0 üretim yetkisi, fiziksel NOT_RUN. Marka ayrı yayın engeli; risk sicili yeniden sayılmadı.

## Zero Cost
- monthly_server: 0 TL; actual NOT_VERIFIED
- annual_server: 0 TL; actual NOT_VERIFIED
- api: 0 TL; actual NOT_VERIFIED
- database: local; actual NOT_VERIFIED
- storage: local; actual NOT_VERIFIED
- license: 0 TL recurring target; actual NOT_VERIFIED
- CI_CD: separate development cost; actual NOT_VERIFIED
- distribution: separate one-time/optional cost; actual NOT_VERIFIED
ZERO_COST_NOT_VERIFIED/BLOCKED. Operatör/cihaz ve isteğe bağlı marka tescil maliyeti ayrı; ücretli işlem yok; reklam SDK yok.

## Sonraki
TUR019 Senior Mode / erişilebilirlik; MARKET02 takip açık. GitHub, Codex, Work, üretim kodu, APK/AAB yok. Ham HTML snapshot, fiziksel, izole ikinci uzak bayt doğrulaması NOT_RUN.
