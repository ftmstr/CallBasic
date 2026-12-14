# CALLBASIC TUR009 — 2026-12-06

Başlangıç 5/5 yerel SHA, Drive metadata ve ham geri alım boyutu eşleşti. İzole uzak bayt karşılaştırması garanti değil. 240/240 eski manifest ve CRC; 241/241 önceki dosya korundu.

# TUR009 — Caller ID ve STIR/SHAKEN

Android API30 durumları 0/1/2: doğrulanmadı/geçti/başarısız. PASSED numaraya ilişkin şebeke sinyali; A/B/C attestation düzeyi, kişinin kimliği, hat kontrolü veya gerçek cevapsızlık kanıtı değil. Connection sağlayıcı tarafı API'si dialer için kendi doğrulamasını üretme yolu değildir. RFC 8224, 8225, 8226 ve 8588 ile ATIS/SIP Forum kavramsal kapsamı incelendi; tam standart uyumluluk/PKI incelemesi yapılmadı.

BTK CLI Usul ve Esaslar m.4–6, PDF sayfa 1–3 metin/görsel incelendi. Tahsisli numara, yanlış CLI yasağı ve şebeke filtreleme yükümlülükleri ve istisnalar mevcut. Bu düzenleme STIR uygulamasının veya Android enumunun kanıtı değildir. Turkcell 04.03.2026 açıklaması BTK koordinasyonu ve sektör işbirliğiyle yabancı kaynaklı sahte CLI filtrelemesini belgeliyor. Aralık 2025 Turkcell yaklaşık 4 milyon engelleme; yaklaşık 10 milyon tüm operatörler tahmini. GSMA indeksinde üç operatör adı var; doğrudan GSMA sayfası erişilemedi. Turkcell/Türk Telekom/Vodafone VoLTE/VoWiFi hizmetleri resmî sayfalarda mevcut; cihaz, SIM, tarife ve şebeke koşulları var. STIR desteği, Android enum dağılımı, her rota ve cihaz için UNKNOWN. Türkiye'de STIR olmadığı iddia edilmez.

24 savunma senaryosu, 24 taşıyıcı/rota hücresi; 135 soyut kombinasyon, 1 numara adayı, 0 üretim izni. Fiziksel test NOT_RUN. CB-MET-SEC-02 belgesel PASS (matris ve Türkiye kanıtı veya engel); CALL04, SEC01, API05 OPEN. 12 risk/5 kritik açık. No GitHub/production/APK/AAB. Haricî doğrulama API'si yok, normal manuel UI korunur.

## Kaynaklar
- CB-SRC-045 https://developer.android.com/reference/android/telecom/Connection — VERIFIED — API30 verification constants 0/1/2 and provider-side getter/setter; setter not a dialer authorization path. — Direct API reference, lines 3031–3057,3193–3208,4025–4040
- CB-SRC-046 https://www.rfc-editor.org/rfc/rfc8224 — VERIFIED — SIP identity assertions and authority; displayed name is not covered by identity check; not proof of physical person. — Direct RFC text, sections 6 and 12.5; updated RFCs not exhaustively reviewed
- CB-SRC-047 https://www.rfc-editor.org/rfc/rfc8225 — VERIFIED — PASSporT protects asserted originating identifier integrity; signer can differ from originator. — Direct RFC text, sections 3 and 5.2
- CB-SRC-048 https://www.rfc-editor.org/rfc/rfc8226 — VERIFIED — Certificates establish authority over telephone numbers; not biometric/person authentication. — Direct RFC abstract; updated by RFC9118; not exhaustive PKI audit
- CB-SRC-049 https://www.rfc-editor.org/rfc/rfc8588 — VERIFIED — SHAKEN extension distinguishes A/B/C attestation; Android three status values are not these levels. — Direct RFC section 4
- CB-SRC-050 https://atis.org/robocalling-and-caller-id-spoofing-detect-mitigate-and-deter/ — VERIFIED — STIR protocol and SHAKEN implementation profile; full/partial/gateway distinctions; traditional PSTN limitations in historical overview. — Direct ATIS overview, 2017-era; not current universal deployment proof
- CB-SRC-051 https://www.btk.gov.tr/uploads/communiques/arayan-hat-bilgisi-kullanimina-iliskin-usul-ve-esaslar.pdf — VERIFIED — Madde 4–6: assigned numbers, misleading CLI prohibited, domestic/international filtering and exceptions; no Android status guarantee. — PDF text + screenshots pages 1–3 of 5; includes 16.12.2025 amendment in article 3; other pages not visually inspected
- CB-SRC-052 https://www.btk.gov.tr/duyurular/arayan-hat-bilgisi-cli-kullanimina-iliskin-usul-ve-esaslar-a-iliskin-kurul-karari — VERIFIED — Historical E.164/CDR requirement and international numbering collision exception. — Direct official announcement; English redirect; 2016/DK/482
- CB-SRC-053 https://medya.turkcell.com.tr/bulletins/gsma-turkcellin-modelini-ornek-uygulama-olarak-secti/ — VERIFIED — BTK-coordinated joint foreign-origin CLI filtering; about 4 million blocked on Turkcell in Dec 2025; all-operator 10 million estimate; no STIR handset enum proof. — Direct dated operator press release; self-reported figures
- CB-SRC-054 https://www.gsma.com/solutions-and-impact/technologies/security/scams/gsma_study/turkcell-tackling-cli-spoofing-scams/ — PARTIALLY_VERIFIED — Index identifies three Turkish operators and BTK in joint overseas CLI anti-spoofing. — Search index; direct access failed
- CB-SRC-055 https://www.turkcell.com.tr/servisler/arama-fatura-tl/hd-ses-ve-video-arama — VERIFIED — Service availability subject to compatible device/line; no STIR guarantee. — Direct operator service page
- CB-SRC-056 https://bireysel.turktelekom.com.tr/dijital-servisler/hd-gorusme-volte-ve-wifi-arama — VERIFIED — Device/SIM/service prerequisites; no STIR guarantee. — Direct operator service page
- CB-SRC-057 https://www.vodafone.com.tr/4-5g/vodafone-vowifi — VERIFIED — WiFi voice availability; standard tariff conditions; no STIR guarantee. — Direct operator service page
- CB-SRC-058 https://www.vodafone.com.tr/4-5g/vodafone-volte — VERIFIED — VoLTE availability with compatible device/subscription; no STIR guarantee. — Direct operator service page

## Savunma matrisi
- CB-THREAT-009-01: Exact approved number + PASSED — Number signal only; human/line control and actual missed outcome unproven; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-02: Exact approved number + NOT_VERIFIED — No authenticity evidence; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-03: Exact approved number + FAILED — Verification failed; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-04: Unknown or missing enum — Unrecognized platform evidence; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-05: Unapproved number + PASSED — No independent owner grant; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-06: Hidden/restricted presentation — Number not eligible; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-07: Contact display name matches only — Display name is not authentication; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-08: Number suffix match — No exact canonical equality; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-09: Number reassigned or ownership uncertain — Suspend grant and invalidate sequence; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-10: Lost/shared device or compromised line — Number proof does not establish human identity; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-11: SIM/account mismatch — Do not merge counters; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-12: Roaming / international interconnect — Per-route support unverified; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-13: VoLTE enabled only — Transport does not prove verification; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-14: VoWiFi enabled only — Transport does not prove verification; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-15: Legacy voice or route change — Continuity of verification unknown; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-16: Forwarded/redirected call — Original identity and final call context uncertain; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-17: A attestation claimed outside trusted path — Untrusted claim cannot authorize; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-18: B/C attestation or level absent — Do not infer full association; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-19: Stale/duplicate verification event — Session isolation and no resurrection; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-20: PASSED becomes FAILED/unknown — Invalidate pending evidence; no answer; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-21: Late PASSED after terminal/removal — No retrospective authorization; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-22: Consent revoked / role lost — Cancel pending automation; no manual call termination; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-23: All hypothetical conditions positive — Risk001/002/012 remain open; locked model only; NORMAL_CALL_ONLY, NOT_RUN
- CB-THREAT-009-24: External lookup available — Prohibited as mandatory runtime dependency; no transfer; NORMAL_CALL_ONLY, NOT_RUN

## Maliyet
- monthly_server: 0 TL; actual NOT_VERIFIED
- annual_server: 0 TL; actual NOT_VERIFIED
- api: 0 TL; actual NOT_VERIFIED
- database: 0 TL external; actual NOT_VERIFIED
- storage: 0 TL external; actual NOT_VERIFIED
- license: 0 TL recurring; actual NOT_VERIFIED
- CI_CD: development separate; actual unknown; actual NOT_VERIFIED
- distribution: one-time/optional separate; actual unknown; actual NOT_VERIFIED
ZERO_COST_ACCEPTANCE_GATE BLOCKED. Cihaz ve operatör maliyeti ayrı.

## QA / arşiv
{"files": 266, "manifest": 265, "checks": 28, "sources": {"VERIFIED": 43, "PARTIALLY_VERIFIED": 15}, "apis": {"VERIFIED": 134, "PARTIALLY_VERIFIED": 2}, "qa_candidates": 107, "zip_sha": "a38f3c3d7f7dc188cae980a127087575b31f1e125f71c57c65d43525f36f0312", "zip_size": 484858}
42 tarihsel +107 aday NOT_RUN. 10/50 PASS, 40 OPEN, %31,2. TUR010: Guardian açık onay, sesli/görsel uyarı, iptal. Ham web snapshot yok. Drive kapanışı dış sürümlü durum kaydı ile.
