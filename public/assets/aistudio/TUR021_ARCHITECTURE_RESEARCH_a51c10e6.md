# CALLBASIC TUR021 — Nihai teknik mimari ve Google AI Studio uygunluğu
11.12.2026 | v0.21.0 | DOCUMENTARY ONLY / HARD NO-GO

## Zincir
Canlı TUR021–024 sorgusu boş; atomik kilit doğrulanmadı. TUR020 7 özgün SHA256, CRC, 566/566 manifest ve iki özgün politika eşleşti. 28/28 TUR020 ve 35/36 TUR019 tarihsel QA korunur.

## Kaynaklar
- CB-SRC-202 [Google AI Studio Build Mode](https://ai.google.dev/gemini-api/docs/aistudio-build-mode) — VERIFIED; Native Android Kotlin/Compose, cloud emulator, browser ADB and internal test publication documented; Firebase integration optional in newer summary; no Telecom proof. (turn206497view9)
- CB-SRC-203 [AI Studio Android guide](https://ai.google.dev/gemini-api/docs/aistudio-android) — VERIFIED; Direct older guide lines 103–122: native Kotlin/Compose, rebuild, emulator and physical installation; older guide says client-side only; newer Build Mode mentions Firebase. Treat provision scope as changing; no Firebase selected. (turn885511view1)
- CB-SRC-204 [Play target API](https://support.google.com/googleplay/android-developer/answer/11926878?hl=tr) — PARTIALLY_VERIFIED; Official current index: since 31 Aug 2026 new mobile apps/updates target API36 or higher; direct page blocked; recheck before release. (turn335937search8; turn341484view3 blocked)
- CB-SRC-205 [AGP 9.4 compatibility](https://developer.android.com/build/releases/agp-9-4-0-release-notes) — VERIFIED; AGP 9.4 supports API37; Gradle 9.6.0 and JDK17, Build Tools36.0.0 documented. Candidate, not latest or compiled. (turn816957view1)
- CB-SRC-206 [Compose compiler and BOM](https://developer.android.com/develop/ui/compose/setup-compose-dependencies-and-compiler) — VERIFIED; Direct snapshot BOM2026.06.01; current index 2026.12.00, difference unresolved. Compose1.12+ requires compileSdk37 and AGP9; compiler tied to Kotlin. (turn206497view1; turn341484search0)
- CB-SRC-207 [AndroidX stable releases](https://developer.android.com/jetpack/androidx/versions/stable-channel) — PARTIALLY_VERIFIED; Index Dec 2 2026 Material3 1.5.0 and DataStore1.3.0; direct snapshot older; no current artifact resolution. (turn335937search4; turn341484view2)
- CB-SRC-208 [Room releases](https://developer.android.com/jetpack/androidx/releases/room) — VERIFIED; Room2.8.5 stable September 9 2026 in direct table; Kotlin uses KSP; no migration to Room3 without separate review. (turn816957view2)
- CB-SRC-209 [DataStore releases](https://developer.android.com/jetpack/androidx/releases/datastore) — VERIFIED; Direct snapshot July 29 stable1.2.1; December index shows 1.3.0; version choice pending. (turn816957view3)
- CB-SRC-210 [Material3 releases](https://developer.android.com/jetpack/androidx/releases/compose-material3) — PARTIALLY_VERIFIED; Official index stable1.5.0 Dec 2; direct inaccessible. (turn816957search0; turn206497view4 blocked)
- CB-SRC-211 [Kotlin release process](https://kotlinlang.org/releases.html) — PARTIALLY_VERIFIED; Index Kotlin2.4.21 October 8; not final/latest proof. (turn341484search3; turn206497view5 empty)
- CB-SRC-212 [Kotlin FAQ and license](https://kotlinlang.org/docs/faq.html) — VERIFIED; Kotlin Apache2.0, older direct version2.4.10 July14; artifact-specific licenses pending. (turn885511view3)
- CB-SRC-213 [Coroutines basics](https://kotlinlang.org/docs/coroutines-basics.html) — VERIFIED; Example core1.11.0; Android counterpart and resolved dependency license pending. (turn206497view6)
- CB-SRC-214 [Gradle dependency verification](https://developer.android.com/build/dependency-verification) — VERIFIED; Verification metadata and signatures; generated baseline alone is not trust evidence. (turn206497view7)
- CB-SRC-215 [Gradle version locking](https://docs.gradle.org/current/userguide/dependency_locking.html) — VERIFIED; Resolved-version lock files; no real project resolution performed. (turn885511view4)
- CB-SRC-216 [SQLite copyright](https://www.sqlite.org/copyright.html) — VERIFIED; Upstream deliverable SQLite public domain; bundled variants, local legal scope and build-tool obligations separate. (turn885511view2)
- CB-SRC-217 [Android17 changes](https://developer.android.com/about/versions/17/summary) — VERIFIED; API37 behavior changes including resizing/notification/Keystore scope; independent target37 regression needed. (turn885511view6)
- CB-SRC-218 [Built-in Kotlin migration](https://developer.android.com/build/migrate-to-built-in-kotlin) — PARTIALLY_VERIFIED; AGP9 built-in Kotlin; avoid blindly applying legacy plugin; exact KGP pairing pending. (turn619512search1; turn619512search22)
- CB-SRC-219 [KSP migration](https://developer.android.com/build/migrate-to-ksp?hl=en) — PARTIALLY_VERIFIED; KSP compatibility depends on AGP/KGP; exact version unselected. (turn619512search10)

CB-SRC-009 yeniden açıldı: ACTION_DIAL, normal gelen ve devam eden çağrı UI zorunlu; acil çağrı sistem dialer; bilinçli null binding veya rol atlatma yok. Mimari B korunur. API34 CallEndpoint araştırma tabanı; target36 Play güncel indeks tabanı, compile37 aday. Kesin min/target/compile SDK seçilmedi. API37 davranışları ayrıca test. Native HarmonyOS kapsam dışı.

## Bileşenler ve veri akışı
- UI Senior UI: Manual incoming/ongoing/outgoing, dial pad and settings; no autonomous command; dependencies ACCESSIBILITY, SETTINGS, TELECOM
- ACCESSIBILITY Accessibility Layer: Semantics, focus, large targets, accessible cancel; no AccessibilityService automation; dependencies none
- TELECOM Telecom adapter: Native managed call snapshots, role validity and manual actions only; platform owns call truth; dependencies none
- ENGINE Call Engine: Observe normalized lifecycle; serial per-call context; no positive runtime authorization; dependencies TELECOM, FSM
- FSM Call State Machine: Locked documentary transitions; stale/ambiguous events fail closed; RAM counters only; dependencies none
- CONTACTS Trusted Contacts Registry: Local number/line scope, no imported authorization; dependencies DATA
- CONSENT Consent Manager: Owner consent revision and revoke; restore never enables; dependencies DATA
- GUARDIAN Guardian Security Engine: Check policy and warning/cancel readiness; output documentary candidate or deny only; dependencies FSM, CONTACTS, CONSENT, COMPAT
- AUDIO Audio Engine: Observe route and manual control; no automatic gain/route/restore/ring writes; dependencies TELECOM
- COMPAT Device Compatibility Engine: Exact SKU/build/API/role/line evidence; unknown means no automation; dependencies TELECOM
- SETTINGS Local Settings Repository: Presentation preferences only; not permission authority; dependencies DATA
- DIAG Diagnostic Engine: Bounded local enum events, no personal identifiers or upload; dependencies none
- DATA Local Data and Key Boundary: CE storage, Room and Keystore candidates, transaction scope local, fail closed; dependencies none

- F01 TELECOM → ENGINE: Observed call lifecycle; no manufactured outcome
- F02 ENGINE → FSM: Per-call and line context; monotonic observation; no retry
- F03 DATA → CONTACTS: Read local eligible scope; unknown denies
- F04 DATA → CONSENT: Consent revision; revoked or restored record denies
- F05 FSM → GUARDIAN: Documentary state candidate only
- F06 CONTACTS → GUARDIAN: Scope evidence; not proof of identity
- F07 CONSENT → GUARDIAN: Current owner consent; not sufficient alone
- F08 COMPAT → GUARDIAN: Exact device profile evidence; unknown denies
- F09 GUARDIAN → UI: Warning/deny state display; no runtime action
- F10 UI → TELECOM: Explicit manual answer/reject/place/end only through system-authorized path
- F11 TELECOM → AUDIO: Observed route state; not success from request alone
- F12 UI → CONSENT: Revoke / disable; no extra confirmation for disable
- F13 SETTINGS → UI: Non-authorizing presentation preferences
- F14 ACCESSIBILITY → UI: Semantic labels and cancel availability
- F15 ENGINE → DIAG: Redacted event enum; no raw number or content

Mimari B; normal manual UI; 3/300/5 öneri, varsayılan kapalı, fail-closed, no retry/no blind restore/no global ring write/no parallel playback. 0 pozitif üretim yetkisi; sayaç, cevap, rota, ses, zil, restore yetkisi yok. 12 OEM ailesi/16 model/244 hücre; 19683/1/0 tarihsel model.

## Teknoloji ve lisans matrisi
- minSdk: 34; Candidate; API34 endpoint and font/FSI behavior; device coverage unknown; Platform SDK terms
- targetSdk: 36; Candidate floor per current Play index; release recheck and API37 behavior test; Platform SDK terms
- compileSdk: 37; Candidate; Compose1.12+ requirement; AGP9.4 supports API37; Platform SDK terms
- AGP: 9.4.0; Direct documented matrix; not latest or compiled; Artifact LICENSE/NOTICE pending
- Gradle: 9.6.0; AGP9.4 documented minimum/default; Distribution license pending
- JDK: 17; AGP documented baseline; exact vendor/patch pending; Vendor distribution terms pending
- Build Tools: 36.0.0; AGP documented default; SDK terms pending
- Kotlin/KGP: 2.4.21 index; 2.4.10 older direct; Built-in Kotlin pairing unresolved; Apache-2.0 project; artifact pending
- Compose BOM: 2026.12.00 index; 2026.06.01 direct; Snapshot conflict; no resolution; Artifact license pending
- Compose compiler: KGP-aligned, exact TBD; Match chosen Kotlin; no independent version guess; Artifact license pending
- Material3: 1.5.0 index; Direct release page blocked; BOM mapping pending; Artifact license pending
- Room runtime/compiler: 2.8.5; Direct release evidence; KSP and transitive pending; Artifact license pending
- DataStore preferences: 1.2.1 direct / 1.3.0 index; Candidate alternatives; only non-authorizing prefs; Artifact license pending
- Coroutines core/android: 1.11.0 core example; Android artifact exact pairing and license pending; Artifact license pending
- SQLite platform: OS-dependent; No separate bundled engine selected; Upstream public domain; device build pending
- Keystore: Platform API; No external SDK; exact hardware unknown; Platform terms
- AndroidX core/activity/lifecycle/navigation: TBD; Resolve compatible stable artifacts before pin; Artifact license pending
- KSP: TBD; Match AGP/KGP and Room compiler; Artifact license pending
- JUnit / AndroidX Test / Compose UI Test: TBD; Test-only, no production package proof; Artifact license pending

Resmî belgelerin snapshot tarihleri farklıdır. Kesin sürüm/bağımlılık/NOTICE denetimi yapılmadı; çözülmüş bağımlılık ağacı, POM, artifact hash, SBOM yok. Kotlin Apache2.0 proje beyanı ve SQLite public domain upstream doğrulanmış; bütün paket lisanslarına genellenmez. No dynamic versions, no mandatory runtime SDK, no unapproved build scan.

## AI Studio
- Native Kotlin/Compose generation: DOCUMENTED; No actual project generated; actual NOT_RUN
- Cloud emulator preview/rebuild: DOCUMENTED; No account session/emulator tested; actual NOT_RUN
- Physical install via browser ADB: DOCUMENTED; No physical device connected; actual NOT_RUN
- Play internal testing publication: DOCUMENTED; No account or publication tested; actual NOT_RUN
- Custom native Telecom service and role: UNKNOWN; Actual role grant/binding required; actual NOT_RUN
- Emulated incoming/outgoing calls: UNKNOWN; Specific simulator controls not verified; actual NOT_RUN
- SIM/IMS/DSDS/carrier calls: UNKNOWN; Physical device/line required; actual NOT_RUN
- Locked screen/FSI and process lifecycle: UNKNOWN; Native OS and OEM tests required; actual NOT_RUN
- Speaker/BT/USB acoustic and volume: UNKNOWN; Physical routing and acoustic test required; actual NOT_RUN
- Gradle terminal, arbitrary plugin, full build logs: UNKNOWN; Account capability and exact toolchain not verified; actual NOT_RUN
- Dependency graph and notices export: UNKNOWN; No project/lockfile/SBOM; actual NOT_RUN
- Native source export and reproduction: UNKNOWN; Actual export and independent build needed; actual NOT_RUN
- PWA normal cellular call handling: NOT_EQUIVALENT; Browser UI is not native Telecom role; actual NOT_RUN
- Firebase/AI runtime: EXCLUDED; Newer docs mention optional integration; no mandatory service, no provisioning; actual NOT_RUN

Eski Android rehberi Firebase'i web-only diye tanımlarken daha yeni Build Mode dokümanı Android Firebase entegrasyonlarını listeler. Çelişki tarihsel kapsam farkı olarak kaydedildi; CallBasic için tüm bu servisler kapsam dışı. PWA native dialer eşdeğeri değil. Hiçbir AI Studio hesabına giriş, gerçek build, emülatör, cihaz bağlantısı, Play işlemi yapılmadı.

## Hukuki takip
GDPR alternatif EUR-Lex ojv adresi robot engeline takıldı; SEC04 OPEN. KVKK güncel Türkçe metin ve hukuki rol açık. MARK_CLEARANCE_NOT_VERIFIED.

## Kabul
ARCH01 belge PASS; ARCH02/API05/HANDOFF01 OPEN. ARCH03/04, UX01–05, AUDIO01–05 önceki belge PASS; OEM04 plan PASS. SEC01/04/05, CALL04, OEM05, MARKET02 OPEN. 12 risk/5 kritik; fiziksel NOT_RUN; primary UNKNOWN.

31/50 kriter, %68.4 ağırlıklı belge, 21/24 taslak tur. 219 kaynak kaydı/218 benzersiz URL; {'VERIFIED': 161, 'PARTIALLY_VERIFIED': 58}; 35 yeni QA adayı, 860 toplam NOT_RUN. 42 tarihsel QA korunur.

## Zero Cost
Sekiz maliyet kalemi NOT_VERIFIED; ZERO_COST_NOT_VERIFIED/BLOCKED. GitHub/Codex/Work/üretim kodu/APK/AAB yok.

## Sonraki tur
TUR022 QA Master Plan, fiziksel cihaz kabul planı ve dağıtım politikası.
