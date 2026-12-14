# CALLBASIC TUR007 — 2026-12-06

Belgesel FSM ve sayaç araştırması; TUR006 hash 3/3, 188/188 manifest, CRC PASS. Drive canlı ileri tur yok. Mimari B, CB-RISK-002 CRITICAL OPEN; otomasyon ve üretim sayacı kapalı.

## Resmî kanıtlar
- CB-SRC-016: elapsedRealtime monotonic includes deep sleep; elapsed epoch ends at reboot.
- CB-SRC-036: Handler postDelayed uses uptime; deep sleep delay; queue acceptance not execution.
- CB-SRC-005: Telecom ID API35 not stable across reboots.
- CB-SRC-005: AccountHandle API23 represents current routed account, not proof of SIM identity.
- CB-SRC-037: Full account component, opaque ID and user scope; no raw identifier in archive.
- CB-SRC-013: DISCONNECTED not final callback; onCallDestroyed distinct.
- CB-SRC-001: onCallRemoved removes call from session and UI; incomplete evidence invalidated.
- CB-SRC-016: Time-window proposal uses half-open boundary; not Android requirement.

Kaynaklar: https://developer.android.com/reference/android/os/SystemClock ; https://developer.android.com/reference/android/os/Handler ; https://developer.android.com/reference/android/telecom/Call.Details ; https://developer.android.com/reference/android/telecom/Call.Callback ; https://developer.android.com/reference/android/telecom/InCallService ; https://developer.android.com/reference/android/telecom/PhoneAccountHandle . Ham web snapshot yok.

## Şartname
- status: DOCUMENTARY_ONLY_LOCKED
- default_enabled: False
- runtime_enabled: False
- production_counter_enabled: False
- risk: CB-RISK-002 CRITICAL OPEN
- proposed_threshold: 3
- proposed_window_ms: 300000
- proposed_warning_min_ms: 5000
- window_definition: Öneri: ilk gerçek cevapsızlığın sonlandırma gözleminden üçüncü çalma gözlemine; yarı açık [0,300000); uyarı bitişinde de süre dolmuşsa reddet. Zaman damgası geç gelirse eski olay yetki üretmez.
- clock: elapsedRealtime; reboot/process death/session loss clears all ephemeral evidence; wall clock never authorizes
- key: local contact token + authorized number token (normalization TUR008) + full PhoneAccountHandle scope + consent revision + session epoch; no real numbers in archive
- counter: Production counter remains 0; fictional fixture only prior distinct completed qualifying misses, never count current ring or historical log retrospectively. No cross-number/account merging.
- ordering: One logical event ordering domain; safety events dominate model conflicts; actual cross-thread/Telecom atomicity unproven. Unknown/out of order resets affected sequence; duplicate and definitively stale epoch ignore.
- manual: All Telecom UI preserved. Manual answer any call clears all sequences; deliberate reject clears affected sequence; cancel is automation cancel only, not disconnect.
- reset_global: ['manual answer any call', 'reboot/process/session loss', 'role/required permission loss', 'owner withdrawal or disable', 'settings revision', 'overlapping or unknown global inventory']
- reset_scoped: ['contact removed/disabled', 'manual reject', 'automation cancel', 'expired window', 'contradictory or uncertain evidence', 'number/account change', 'candidate consumed or success in future validated design']
- future_only: ['two distinct prior confirmed misses', 'third still ringing', 'independent validated outcome and identity evidence', 'explicit owner consent', 'audible and visible warning with continuous accessible cancel', 'safe device and audio route', 'no implementation or activation allowed until gates pass']
- references: ['CB-SRC-001', 'CB-SRC-005', 'CB-SRC-013', 'CB-SRC-016', 'CB-SRC-036', 'CB-SRC-037']

## Statik model
6 durum × 18 olay = 108 deterministik hücre. 20 el ile beklenti tanımlanmış olay izi, 12 soyut kimlik/zaman sınır senaryosu; 8 üç-değerli kapı için 6561 kombinasyon. 1 tümü doğru soyut araştırma adayı, 0 üretim izni. Hücre kontrolleri iç tutarlılık, bağımsız oracle değil. Fiziksel/emülatör NOT_RUN. CALL03 ve CALL05 yalnız bu belgesel kilitli model kapsamında PASS; CALL04 gerçek normalizasyon TUR008/009 açık. Önceki geleceğe yönelik FSM tarihsel; pozitif yol uygulama değildir. İptal önceliği tasarım şartıdır, Android atomiklik kanıtı değildir.

## Kabul
9/50 PASS, 41 OPEN, %28,0 ağırlıklı belgesel teslimat. 12 açık risk/5 kritik, 42 tarihsel + 67 ek ürün QA NOT_RUN. Türkiye STIR, gerçek cevapsızlık, kilit ekranı, iptal yarışı, cihaz ve ses güvenliği açık. GitHub/üretim/APK/AAB yok.

## Arşiv
212 dosya; 211/211 manifest; 32/32 statik kontrol; 189/189 önceki baytlar korunur; ZIP CRC PASS. Kaynak {'VERIFIED': 26, 'PARTIALLY_VERIFIED': 11}; API {'VERIFIED': 115, 'PARTIALLY_VERIFIED': 2}. ZIP SHA256 adc362a54b42d3aacc7a4b6289eab3971c7130613f512d8da043423cf4906012, boyut 349729. Drive kapanışı dış sürümlü durum kaydıyla.

TUR008: güvenilir numara ve normalizasyon; CALL04 açık.
