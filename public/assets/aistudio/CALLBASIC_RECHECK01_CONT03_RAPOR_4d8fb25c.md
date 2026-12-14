# CALLBASIC RECHECK-01-CONT-03 — Gereksinim ve kabul kriteri izlenebilirliği
12.12.2026 | v0.24.3 | DOCUMENTARY ONLY / HARD NO-GO

## Zincir
Canlı ileri tur sorgusunda yalnız önceki CONT02 raporu döndü; ileri kayıt tespit edilmedi. 7/7 ham SHA256, 699 CRC, 698/698 manifest, harici manifest ve iki özgün politika bayt eşit. 8/8 modüler ZIP, 338/338 manifest; atomik kilit yok.

## QA
Özgün QA Master Plan §31/39 her aday için ayrı risk ID şartını açıkça belirtmez. TUR022 kanıt sözleşmesi risk ID veya gerekçeli N/A ve denetçi ister; kritik testlerin yerine geçmez. QA01 tanımı: QA senaryoları ve izlenebilir kabul matrisi tamam. 139 açık risk kaydı için özgün kaynak/selector ve SHA kontrolü: 240 referans. 323 kriter kapsam ilişkisi, 13 farklı kriter, 19 çekirdek gereksinim bağlam ilişkisi, 14 tarihsel QA bağlamı, 4 bağımsız Zero Cost kapısı bağlantısı. Bunlar önerilen kapsam ilişkileridir, doğrudan gereksinim kimliği kabulü 0. N/A ve risk ataması yok; 139 açık kalır. 92 UX/18 bağımlılık/18 veri/5 performans/3 Telecom/3 Zero Cost korunur. 99/107 expected ve 220/359 risk önerisi değişmez; 8 expected açık. 860+42 NOT_RUN; 95 tarihsel overlay ve 3 alias/7 kayıt korunur. 348 alan/620 kaynak referansı ve 37/37 CONT02 tarihsel sayaçları ayrı.

## Kalan expected
- CB-QA-050: L4/L5: role denied and lost separately; normal manual call preserved; exact profile and event evidence. No forced role loss in live calls.
- CB-QA-070: L3/L4: denial and actual selected handler; no unauthorized call; normal manual path; no emergency number dial.
- CB-QA-074: L0 design justification plus authorized L3/L4 actual manifest and permission/role state; no new FGS approved.
- CB-QA-100: L4/L5: continuous audible warning and accessible cancellation observation through sleep; no inferred completion, no actual call content recorded.
- CB-QA-110: Pinned authoritative allocation dataset, exact four original fixture inputs and expected output; no live personal numbers, no positive authorization.
- CB-QA-123: L4: internet disabled with carrier separately available; offline core coverage; carrier absent behavior distinct.
- CB-QA-124: Actual authorized resolved graph, direct/transitive versions, artifact digests, POM/NOTICE/licenses, SBOM and reviewer.
- CB-QA-125: Actual dependency inventory, no required external service/account, offline evidence and eight cost categories; no runtime dependency introduced.

## Resmî kaynak takibi
- W03-01 https://developer.android.com/develop/connectivity/telecom/dialer-app?hl=en (turn368540view0) DIRECT: Null binding fallback and loss of role on unmet requirements are specific conditions; not general proof.
- W03-02 https://developer.android.com/guide/components/intents-common (turn368540view7) DIRECT: Intent routing is not proof of a particular preloaded dialer route.
- W03-03 https://developer.android.com/develop/background-work/services/fgs/service-types?hl=en (turn368540view1) DIRECT: API34 type permission; phoneCall type prerequisites; target35 boot restriction; necessity not established.
- W03-04 https://developer.android.com/training/monitoring-device-state/doze-standby (turn368540view2) DIRECT: Idle execution restrictions; no continuous accessibility evidence.
- W03-05 https://developer.android.com/reference/android/os/SystemClock (turn368540view3) DIRECT: Monotonic elapsed time is not proof of audible warning or accessible cancellation.
- W03-06 https://btk.gov.tr/ulusal-numaralandirma-plani (turn474033search5; turn368540view4) INDEX_ONLY_DIRECT_BLOCKED: Official allocation index; exact pinned data not acquired.
- W03-07 https://docs.gradle.org/current/userguide/dependency_verification.html (turn368540view5) DIRECT: Verification metadata needs review; not proof of license audit.
- W03-08 https://docs.gradle.org/current/userguide/dependency_locking.html (turn368540view6) DIRECT: Lock resolved direct/transitive versions; actual project not present.

Kaynak sicili 234/233 URL, 170 VERIFIED/64 PARTIALLY_VERIFIED; takip kaydı ayrı. No production code, GitHub, Codex, Work, APK/AAB, no paid services. 36/50, %73.4; 24/24 draft, RECHECK acceptance 0/10. 12 risk/5 critical, 720 profiles, 23/17 screens, 24 SVG, 36 contrast, 12 OEM/16 model/244 cells, 19683/1/0 historical. B and Guardian 3/300/5 proposal, default off, normal manual UI, fail-closed/no retry/no blind restore/no global ring write/no parallel playback; no positive production authorization. Primary UNKNOWN, physical NOT_RUN, HANDOFF_BLOCKED, MARK_CLEARANCE_NOT_VERIFIED. Both policies unchanged; eight actual cost categories NOT_VERIFIED (monthly/yearly server, API, DB, storage, license, CI/CD, distribution); device/carrier and one-off costs separate; ZERO_COST_NOT_VERIFIED/BLOCKED.

## Arşiv
714 üye, 713 manifest, 45/45 gerçek statik kontrol (ZIP son kontrol ayrı), 699/699 önceki dosya korunur. Bağımsız reviewer/ortam yok; RECHECK-02 açılmadı. MASTER_CANON.json önceki 0.24.1 başlığı güncellendi, özgün saklandı. Sonraki CONT04: bağımsız inceleme gerektiren kapsam kararlarını ve gerçek kanıt engellerini ayrı listele, sahte N/A verme.
