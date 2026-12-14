# CALLBASIC TUR022 — QA Master Plan ve dağıtım
12.12.2026 | v0.22.0 | DOCUMENTARY ONLY / HARD NO-GO

## Zincir
Canlı TUR022–024 araması boş; atomik kilit yok. 7/7 ham SHA256, 588 üye CRC, 587/587 manifest, harici manifest ve iki özgün politika eşit. TUR021 25/25 tarihsel statik QA korunur.

## QA envanteri
860 aday ve 42 özgün §31 kaydı ayrı; birleşik 902 benzersiz ID, hepsi NOT_RUN. 107 aday ayrı expected alanı taşımıyor; 359 aday açık risk bağlantısı taşımıyor. Bu alan yokluğu senaryonun yanlışlığı değildir. Alanlar uydurulmadı. Geçerli risk ID dışı: []. Tam payload tekrar grubu (ID hariç): 0. Açıklama eşleşmesi 3 grup/7 üye; RELATED_NOT_EQUIVALENT; ses/zil/yaşam döngüsü bağlamı ayrıdır. Tarihsel 42 ve 860 ayrı sayılır; QA01 OPEN.
- CB-QA-ALIAS-022-01: other call or emergency — CB-QA-252, CB-QA-305, CB-QA-352
- CB-QA-ALIAS-022-02: process death or reboot — CB-QA-255, CB-QA-307
- CB-QA-ALIAS-022-03: manual answer or reject — CB-QA-303, CB-QA-351

## Kanıt seviyeleri
- L0: Document/hash/schema; No runtime claim
- L1: Synthetic decision model; No platform/telecom claim
- L2: Local JVM/unit; No hardware claim
- L3: Instrumented emulator; No SIM/IMS/acoustic/real OEM proof
- L4: Physical lab device; Exact SKU/build/line only
- L5: Primary device with consenting owner; No generalization across devices
- L6: Distribution review; Separate from product safety
- PASS requires actual execution and evidence, no inferred PASS
- NOT_APPLICABLE requires written scope reason and reviewer; never replaces critical test
- Separate document/model/product/device evidence; no inheritance of PASS
- No raw number, logs containing identifiers, audio, screenshots of contacts, or secret keys; no upload of call data
- Product evidence null until run; exact profile only
- Any missing oracle or unresolved risk mapping remains OPEN; no fabricated traceability

## Birincil cihaz protokolü
UNKNOWN; fiziksel NOT_RUN. - No current emergency or reliance on device; separate normal phone available
- Explicit consent by device owner and all test participants; synthetic data for models; dedicated consented test lines for physical lab
- No live emergency-number test: simulator or approved test facility only
- No production automation or permissions in this research; future separately authorized controlled test only
- Manual calling baseline and accessible cancel independently checked first
- Identity and scope capture, no automatic support inference
- Baseline normal incoming/outgoing and manual controls
- Negative scenarios before any positive controlled experiment
- Observe both ends of ordinary consented test call; terminal cause corroboration, not assume MISSED
- Validate Guardian warning/cancel with accessible user observation; >=5s proposal plus user-specific time; uncertainty denies
- Observe audio routes and manual controls; no forced gain or restore
- Lock/power/reboot/permission changes, restore and role loss
- A/B performance and offline comparison; report failures, not exclude
- Owner review and restore normal setup; no unauthorized change
- Any unintended answer
- Manual UI unavailable
- Unclear call identity/outcome
- Warning/cancel unavailable or delayed
- Active/emergency call interference
- Privacy leak or unauthorized setting change
- Device instability or user discomfort

## Profil matrisi
48 önceki model/operatör kapsamı × 3 hat düzeni × 5 aksesuar = 720 planlama hücresi; hepsi UNKNOWN/NOT_RUN. Desteklenmeyen kombinasyonlar kanıtla N/A; 9 önceki sıralı hat çifti ayrı. Yeni ürün QA olarak sayılmadı.

## Regresyon
- source/API change
- OS/ROM/security patch
- SIM/carrier/IMS change
- role or permission policy
- dependency/target SDK change
- data schema/backup change
- audio/accessory change
- UI/accessibility change
- signing/distribution change
- All mandatory scoped cases actually PASS, no unresolved critical/high safety defect
- Any unexpected answer, emergency interference, lost cancel, unauthorized audio or settings write, or data leak blocks release
- No retry, no blind restore, no global ring write, no parallel playback
- Revoke automation on ambiguous evidence; preserve normal manual phone
- No waivers for critical safety and no production authority in research
- Require independent review and signed evidence receipt; rollback plan uses platform-authorized path, no automatic downgrade

## Dağıtım
- D01: Target API — API36+ since 31 Aug 2026, official index; direct blocked; recheck before release (CB-SRC-204); NOT_RUN
- D02: Sensitive permission — Default role first; stop on role loss; declaration and review if requested; no new permission (CB-SRC-011/033); NOT_RUN
- D03: FSI/FGS — Core eligibility and declarations; not approval; only if needed (CB-SRC-229); NOT_RUN
- D04: Personal account — After 13 Nov 2023 closed test 12 testers continuously 14 days, apply for production (CB-SRC-225); NOT_RUN
- D05: Organization — D-U-N-S and identity requirements; account type unknown (CB-SRC-227); NOT_RUN
- D06: Device verification — New personal account real device verification; not product acceptance (CB-SRC-228); NOT_RUN
- D07: Internal test — Up to 100; only consented test users; not production approval (CB-SRC-226); NOT_RUN
- D08: Closed/open — Closed selected, open discoverable where eligible; safety gate before broader distribution (CB-SRC-226); NOT_RUN
- D09: Signing — AAB upload signing and Play signing distinct; no secrets in archive; no build (CB-SRC-223); NOT_RUN
- D10: Registration — US$25 one time new Play account; no charge incurred, existing status unknown (CB-SRC-224); NOT_RUN
- D11: Outside Play — Developer verification region/2027 rollout; not exemption; limited device count 50 index only, scope conflict (CB-SRC-230/231/232); NOT_RUN
- D12: Privacy and release — Actual Data safety and permission review, brand, legal and Zero Cost gates separate (CB-SRC-197/174); NOT_RUN

## Kaynaklar
- CB-SRC-220 Android test fundamentals — https://developer.android.com/training/testing/fundamentals — VERIFIED; Unit, integration, end-to-end and environment distinctions; automated plus manual coverage. (turn822016view5)
- CB-SRC-221 Android instrumented tests — https://developer.android.com/training/testing/instrumented-tests — VERIFIED; Instrumentation AndroidJUnitRunner; device or emulator; not physical SIM proof. (turn861507view5)
- CB-SRC-222 Emulator controls — https://developer.android.com/studio/run/emulator-extended-controls — VERIFIED; Simulated peripheral/sensor controls; phone control section not independently reopened; no physical acoustics or carrier proof. (turn861507view3)
- CB-SRC-223 App signing — https://developer.android.com/studio/publish/app-signing — VERIFIED; Play App Signing separates upload key and distribution key; new Play apps use it; never archive private keys. (turn861507view2)
- CB-SRC-224 Play Console registration — https://support.google.com/googleplay/android-developer/answer/6112435 — VERIFIED; One-time US$25 registration; age 18+, identity, account type; no purchase. (turn822016view0)
- CB-SRC-225 Personal account closed test — https://support.google.com/googleplay/android-developer/answer/14151465 — VERIFIED; Personal accounts created after 13 November 2023: at least 12 testers continuously opted in for 14 days, then apply for production access. (turn822016view1)
- CB-SRC-226 Play testing tracks — https://support.google.com/googleplay/android-developer/answer/9845334?hl=en-en — PARTIALLY_VERIFIED; Internal up to 100 testers; closed selected; open publicly accessible where eligible. Direct page blocked. (turn861507search1; turn861507search0; turn822016view2 blocked)
- CB-SRC-227 Play account type — https://support.google.com/googleplay/android-developer/answer/13634885?hl=en-EN — PARTIALLY_VERIFIED; Personal/organization; organization D-U-N-S required generally; government exception support; no account selected. (turn861507search18; turn822016view3 blocked)
- CB-SRC-228 Personal device verification — https://support.google.com/googleplay/android-developer/answer/14316361?hl=en — PARTIALLY_VERIFIED; New personal accounts need access to real Android device and Play Console mobile app; account unknown. (turn861507search2; turn822016view4 blocked)
- CB-SRC-229 FSI and foreground service declarations — https://support.google.com/googleplay/android-developer/answer/13392821?hl=en — PARTIALLY_VERIFIED; FSI on Android 14 special access; core calling/alarm eligibility and declaration, not automatic approval; FGS scope declaration if used. (turn522011search20; turn861507view4 blocked)
- CB-SRC-230 Android developer verification — https://developer.android.com/developer-verification — VERIFIED; Regional rollout September 30 2026; global 2027 plan. Direct snapshot API25 vs current index API26; scope conflict, recheck. (turn239920view4; turn822016search0)
- CB-SRC-231 Developer verification 2027 update — https://developer.android.com/blog/posts/android-developer-verification-2027?hl=en — PARTIALLY_VERIFIED; Recent official index says limited distribution expanded from 20 to 50 authorized devices; direct text blocked, not selected nor guaranteed. (turn822016search8; turn239920view3 blocked)
- CB-SRC-232 Android Developer Console registration — https://support.google.com/android-developer-console/answer/16604405?hl=en — PARTIALLY_VERIFIED; Separate non-Play full distribution account one-time US$25 per index; limited option distinct; no enrollment. (turn861507search6)
CB-SRC-204/011/033 yeniden indeks kontrolü; özgün doğrudan erişim açığı korunur. Ham HTML arşivlenmedi.

## Kabul
QA02/03/04 yalnız belge PASS; QA01/OEM05/HANDOFF02 OPEN. 34/50, %71.4, 22/24 taslak tur. 232 kaynak/231 URL, {'VERIFIED': 168, 'PARTIALLY_VERIFIED': 64}. 860 ürün adayı ve 42 tarihsel NOT_RUN. 12 risk/5 kritik, 0 üretim yetkisi. ARCH02/API05/HANDOFF01, SEC01/04/05,CALL04,MARKET02,MARK_CLEARANCE_NOT_VERIFIED açık. Mimari B, Guardian 3/300/5 öneri, varsayılan kapalı, normal manuel UI, fail-closed/no retry/no blind restore/no global ring write/no parallel playback. 12 OEM aile/16 model/244 hücre ve önceki modeller korunur.

## Zero Cost
- monthly_server: 0 TL; NOT_VERIFIED
- annual_server: 0 TL; NOT_VERIFIED
- api: 0 TL; NOT_VERIFIED
- database: local; NOT_VERIFIED
- storage: local; NOT_VERIFIED
- license: 0 TL recurring; NOT_VERIFIED
- CI_CD: development separate; NOT_VERIFIED
- distribution: one-time/optional separate; NOT_VERIFIED
Play new account one-time US$25 documented, existing account UNKNOWN. No purchase; alternate limited distribution not selected. Devices, lines, testing, CI, distribution separate; all actual NOT_VERIFIED.
ZERO_COST_NOT_VERIFIED/BLOCKED. GitHub/Codex/Work/üretim kodu/APK/AAB yok.

## Sonraki
TUR023 bağımsız çapraz kanon denetimi; QA01 ve dağıtım kaynak açıkları dahil.

## Yerel QA
27/27 statik kontrol; başarısız []. QA01 eksik alanlar nedeniyle OPEN; bu sayım belge kontrolüdür.

## Paket
615 üye, 614/614 manifest, CRC PASS, 588/588 korunma; 575 özgün yol, 13 tarihsel snapshot.
