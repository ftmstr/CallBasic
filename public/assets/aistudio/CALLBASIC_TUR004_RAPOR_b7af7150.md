# CALLBASIC TUR004 — 2026-12-06

Kanon 0.3.0 → 0.4.0. Önce canlı Drive listesi: ileri tur yok. Önceki 3 ham dosya SHA256 eşleşti, 124/124 manifest ve CRC PASS. 125/125 önceki dosya aktif veya tarihsel dizinde korunmuştur.

# TUR004 — Mimari karar araştırması

Belgesel karar: B, varsayılan telefon uygulaması, araştırma tabanı olarak seçildi. A yardımcı uygulama için üç çekirdek gereksinimi birlikte güvenli ve güncel resmî API ile karşılama yolu gösterilemedi; mutlak imkânsızlık iddiası değildir. B seçimi üretim veya ürün kabulü değildir. Fiziksel, emülatör, yayın ve devir BLOCKED/NOT_RUN.

## Kritik kapsam ayrımı
Tam dialer tüm Telecom çağrılarının kullanıcı kontrolünü korur. Video, RTT, VoIP, dış/konferans veya türü belirsiz çağrılar otomatik cevaplamadan dışlanır; manuel UI engellenmez. Acil arama ve geri arama davranışı ayrı fiziksel kabul gerektirir. Otomasyon iptali çağrı reddi değildir. Rol reddi/kaybı veya belirsizlikte otomasyon kapalı; sistemin resmî telefon seçimi ve manuel işlemler korunur. Null binding kasıtlı fallback değildir. Cihaz sahibi onayı rol onayından ayrıdır. Legacy otomatik fallback yok; root, gizli API, erişilebilirlik ile yetki aşımı, sahte wearable yok. Kayıt veya bulut aktarımı yok.

## Sürüm kararı
Call.answer API23; ROLE_DIALER API29; numara doğrulama API30; modern durum API31; endpoint API34. API34+ yalnız araştırma otomasyon tabanı adayı, minSdk/targetSdk ve gerçek destek aralığı açık. Android 23–33 manuel destek bile henüz ürün olarak doğrulanmadı. API-04 belgesel mimari karar kriteri PASS; API-05 kesin destek kapsamı açık, OPEN. API-03 TUR005.

## Karşılaştırma
- target_call: A=Legacy global request; modern target-specific path not established; B=Call object in authorized service. [CB-SRC-002,003]
- events: A=Screening limited metadata; no full lifecycle guarantee; B=Telecom call lifecycle callbacks. [CB-SRC-001,004]
- permissions: A=Potential runtime and restricted call-log permissions; not sufficient; B=User-granted dialer role; full permission audit pending. [CB-SRC-010,023]
- privacy: A=Less UI access not necessarily less sensitive permission exposure; B=Broad UI responsibility; minimize collection and no audio recording. [CB-SRC-023]
- oem: A=UNKNOWN; B=UNKNOWN. [CB-SRC-001]
- development: A=Lower UI burden but core infeasible as documented; B=Full dialer UI and lifecycle; high burden. [CB-SRC-001,009]
- emergency: A=Existing system dialer retained; B=Preloaded dialer emergency route; do not interfere. [CB-SRC-001]
- manual_control: A=Existing phone UI; assistant cannot guarantee integration; B=Full manual UI for all Telecom calls; automation separate. [CB-SRC-001,009]
- audio: A=No dependable route contract established; B=Endpoint API34+ documented; physical safety open. [CB-SRC-001]
- usability: A=Familiar UI retained; B=Role change and senior onboarding required. [CB-SRC-001]
- physical_acceptance: A=NOT_RUN; B=NOT_RUN. [PROJECT_STATE.json]

## Kaynak bulguları
- CB-FIND-004-01 [CB-SRC-022] Telecom aracı katmandır; taşıyıcı ConnectionService ile InCallService UI ayrıdır.
- CB-FIND-004-02 [CB-SRC-009] Dialer tüm Telecom çağrılarını kullanıcıya sunmalı; SIM varsayımı veya video çağrıların genel kısıtlanması yapılmamalı.
- CB-FIND-004-03 [CB-SRC-001] ACTION_DIAL, gelen ve devam eden çağrı UI zorunludur; kullanıcı tek varsayılan dialer seçer.
- CB-FIND-004-04 [CB-SRC-003] Legacy acceptRingingCall API26/29 deprecated; hedef Call nesnesi parametresi yok; otomatik fallback yok.
- CB-FIND-004-05 [CB-SRC-004] Screening yalnız izin/sessiz/engelle kararı; 5 saniyelik sistem süresi, sınırlı veri ve rehber kapsamı; cevaplama yetkisi değil.
- CB-FIND-004-06 [CB-SRC-001] Fiziksel wearable companion yolu gerçek cihaz eşleştirme şartına bağlı; proje kapsamı dışı.
- CB-FIND-004-07 [CB-SRC-001] Null binding sistem dialer fallback; bu tasarlanan normal çalışma veya rol şartı aşma yöntemi değildir.
- CB-FIND-004-08 [CB-SRC-001] Rol koşulu kaybında rol kaldırılabilir; otomasyon durur, kullanıcı kontrolü korunur.
- CB-FIND-004-09 [CB-SRC-001] Acil giden çağrıda ön yüklü dialer; normal giden çağrılarda da TelecomManager.placeCall önerilir.
- CB-FIND-004-10 [CB-SRC-003] UI ve zil metadata farklı sorumluluklar; zil özelleştirmesi zorunlu değildir.
- CB-FIND-004-11 [CB-SRC-023] Varsayılan handler hassas izinler için rolü önce edinmeli; gizlilik politikası ve gerçek işlev gerekli; Play onayı değildir.
- CB-FIND-004-12 [CB-SRC-002] Call.answer belirli çağrı için API23, void; normal sesli otomasyon kapsamı diğer çağrıların manuel UI işlevini kısıtlamaz.
- CB-FIND-004-13 [CB-SRC-010] Rol mevcut/sahip/kullanıcı talebi ayrıdır; role sahip olmak otomatik cevap onayı değildir.
- CB-FIND-004-14 [CB-SRC-001] Modern endpoint API34; ses rotası istek sonucu ile fiziksel ses güvenliği ayrı.
- CB-FIND-004-15 [CB-SRC-020] CallControl kendi uygulamasının eklediği çağrılar içindir; mevcut hücresel aramalar için genel ikame değil.

## Açık güvenlik kapıları
Türkiye STIR, gerçek cevapsızlık ayrımı, kilit ekranında sesli/görsel uyarı ve iptal, OEM ve birincil cihaz, güvenli ses, acil çağrı ve rol kaybı. Google Play sayfası doğrudan erişilemedi; arama özeti yeniden görüldü; önceki PARTIALLY_VERIFIED korunur. Ham web snapshot yok.

## QA ve ilerleme
23/23 statik kontrol PASS; ZIP CRC PASS; 146/146 manifest PASS; 147 dosya. 23 kaynak (18 VERIFIED/5 PARTIALLY_VERIFIED), 51 API (49 VERIFIED/2 PARTIALLY_VERIFIED), 42 tarihsel QA + 22 aday NOT_RUN. 12 açık risk/5 kritik. 5/50 PASS, 45 OPEN, %16,0 belgesel teslimat (önceki %12,4); TUR004/24. API04 +3,6; API05 ve API03 OPEN. Ağırlıklar değiştirilmedi.

Önceki MASTER_CANON.md başlığı v0.2.0 olarak kalmıştı; v0.4.0 başlığı düzeltildi, tarihsel baytlar korundu.

## Arşiv
CALLBASIC_MASTER_CANON_v0.4.0.zip; 184209 bayt; SHA256 38385d7ce806ea0a101929ebfae606ed6ad2b47ec27cd011105edbf4e635e965. Drive yükleme/geri okuma kapanışı dış PROJECT_STATE dosyasında.

## Devam
TUR005: ayrıntılı izin ve rol matrisi, ret/geri alma, Play politika kanıtı, minimum yetki; B araştırma tabanı. GitHub, üretim kodu, APK/AAB yasak.
