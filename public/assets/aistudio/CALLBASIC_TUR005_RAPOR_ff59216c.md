# CALLBASIC TUR005 — 2026-12-06

Kanon 0.4.0 → 0.5.0. Canlı ileri tur yok; 3/3 ham hash, önceki CRC ve 146/146 manifest PASS. 147/147 tarihsel dosya korunur.

# TUR005 — Android izinleri ve rol yönetimi

Belgesel araştırma; Mimari B korunur. Nihai manifest, Android sürüm ve fiziksel kabul açık.

- CB-FIND-005-01 [CB-SRC-001, CB-SRC-010] Rol ve onay: ROLE_DIALER, rol mevcudiyeti/sahipliği ve ürün onayı ayrıdır (VERIFIED)
- CB-FIND-005-02 [CB-SRC-004, CB-SRC-010] Screening: ROLE_CALL_SCREENING çekirdek cevaplama için gerekli değil (VERIFIED)
- CB-FIND-005-03 [CB-SRC-017] Binding: BIND_INCALL_SERVICE ve BIND_SCREENING_SERVICE sistem bağlanma korumasıdır (VERIFIED)
- CB-FIND-005-04 [CB-SRC-002, CB-SRC-003, CB-SRC-017] Legacy: ANSWER_PHONE_CALLS legacy için; otomatik fallback yok (VERIFIED)
- CB-FIND-005-05 [CB-SRC-003, CB-SRC-017] Phone state: READ_PHONE_STATE korunan sorgulara bağlı; toplu talep yok (VERIFIED)
- CB-FIND-005-06 [CB-SRC-017, CB-SRC-023, CB-SRC-031] Call log: READ_CALL_LOG dangerous ve hard restricted; rol ve installer allowlist ayrı (VERIFIED)
- CB-FIND-005-07 [CB-SRC-003, CB-SRC-017] Giden arama: Managed placeCall CALL_PHONE ister; kullanıcı başlatır (VERIFIED)
- CB-FIND-005-08 [CB-SRC-017] Rehber: READ_CONTACTS isteğe bağlı; elle giriş korunur (VERIFIED)
- CB-FIND-005-09 [CB-SRC-007, CB-SRC-017] Ses: MODIFY_AUDIO_SETTINGS normal; güvenli akustik seviyeyi kanıtlamaz (VERIFIED)
- CB-FIND-005-10 [CB-SRC-024] Bildirim: POST_NOTIFICATIONS API33; self-managed istisnası varsayılmaz (VERIFIED)
- CB-FIND-005-11 [CB-SRC-012, CB-SRC-017, CB-SRC-026] FSI: API29 normal izin; API34 özel erişim ayrıca; ret halinde heads-up tek başına kabul değil (VERIFIED)
- CB-FIND-005-12 [CB-SRC-028] CallStyle: API31 çağrı bildirimi; uyarının görüldüğü/duyulduğu kanıtı değil (VERIFIED)
- CB-FIND-005-13 [CB-SRC-029] FGS: API34 hedefi tür ve izin gerektirir; phoneCall ayrıntısı kısmi; ihtiyaç açık (PARTIALLY_VERIFIED)
- CB-FIND-005-14 [CB-SRC-011, CB-SRC-023, CB-SRC-031, CB-SRC-032, CB-SRC-033] Play: Aktif varsayılan rol, gerekçe ve inceleme ayrı; orijinal 10208820 sayfa doğrudan erişilemedi (PARTIALLY_VERIFIED)
- CB-FIND-005-15 [CB-SRC-025, CB-SRC-030] İzin reddi: Gerekli izin işlem öncesi yeniden kontrol; ret halinde bağımlı işlem yok (VERIFIED)
- CB-FIND-005-16 [CB-SRC-001, CB-SRC-017] Kapsam: RECORD_AUDIO, overlay, accessibility otomasyon yolu yok; manuel UI korunur (VERIFIED)

## Asgari yetki matrisi
- CB-PERM-001 ROLE_DIALER: ROLE; REQUIRED_BASELINE; Varsayılan telefon UI ve yetkili Telecom oturumu; ret/kayıp: Rol reddi/kaybı: otomasyon kapalı; sistem telefon seçimi ve normal çağrı korunur.
- CB-PERM-002 ROLE_CALL_SCREENING: ROLE; EXCLUDE_BASELINE; Filtreleme rolü; cevaplama yetkisi değil; ret/kayıp: İstenmez; ayrı araştırma gerekirse onay.
- CB-PERM-003 BIND_INCALL_SERVICE: SIGNATURE_PRIVILEGED; SERVICE_PROTECTION; Servis bağlanma koruması; uses-permission olarak isteme; ret/kayıp: Bağlantı yoksa otomasyon yok; sistem fallback kasıtlı kullanılmaz.
- CB-PERM-004 BIND_SCREENING_SERVICE: SIGNATURE_PRIVILEGED; EXCLUDE_BASELINE; Yalnız screening servisi bağlanma koruması; ret/kayıp: Screening kullanılmaz.
- CB-PERM-005 ANSWER_PHONE_CALLS: DANGEROUS; EXCLUDE_BASELINE; Legacy cevaplama yetkisi; Call.answer yetkili servis yolu ayrı; ret/kayıp: Legacy fallback yok; rol atamasıyla sistemin verdiği izin kullanıma gerekçe değil.
- CB-PERM-006 MODIFY_PHONE_STATE: SYSTEM_ONLY; PROHIBITED; Normal üçüncü taraf için değil; ret/kayıp: İstenmez; yetki aşımı yok.
- CB-PERM-007 READ_PHONE_STATE: DANGEROUS; CONDITIONAL; Korunan telefon hesabı/çağrı durumu sorgusu gerekirse; InCallService olayları öncelikli; ret/kayıp: İzin yoksa bağımlı sorgular yok; mevcut çağrı güvenliği belirsizse otomasyon yok.
- CB-PERM-008 READ_CALL_LOG: DANGEROUS_HARD_RESTRICTED; CONDITIONAL; Manuel geçmiş ve TUR006 sınıflandırma ihtiyacı ayrı; veri minimizasyonu; ret/kayıp: Rol ve izin/allowlist yoksa okumayı durdur; belirsiz sonuç sayılmaz.
- CB-PERM-009 WRITE_CALL_LOG: DANGEROUS_HARD_RESTRICTED; EXCLUDE_BASELINE; Geçmiş değiştirme gerekçesi yok; ret/kayıp: Sistem geçmişine yazılmaz.
- CB-PERM-010 CALL_PHONE: DANGEROUS; REQUIRED_FOR_FEATURE; Managed placeCall ile kullanıcının başlattığı giden arama; ret/kayıp: Ret halinde doğrudan arama işlemi yok; resmî sistem UI yolunun erişilebilirliği test edilmeli.
- CB-PERM-011 READ_CONTACTS: DANGEROUS; OPTIONAL; Kişi seçimi/rehber adı; elle numara girişi alternatif; ret/kayıp: Rehber okunmaz; elle giriş korunur; toplu yetkilendirme yok.
- CB-PERM-012 MODIFY_AUDIO_SETTINGS: NORMAL; CONDITIONAL; Kullanıcı onaylı ses seviyesi; Telecom endpoint ayrı; ret/kayıp: Ses değişikliği başarısızsa artırma yok; normal kullanıcı kontrolü.
- CB-PERM-013 POST_NOTIFICATIONS: DANGEROUS; REQUIRED_FOR_FEATURE; Bildirim tabanlı normal çağrı ve uyarı; self-managed istisnası varsayılmaz; ret/kayıp: Bildirim/kanal görünürlüğü yetersizse otomasyon yok; manuel UI korunmalı.
- CB-PERM-014 USE_FULL_SCREEN_INTENT: NORMAL_PLUS_SPECIAL_ACCESS; CONDITIONAL; API34+ gerçek FSI erişimi ayrıca kontrol edilir; gelen arama UI; ret/kayıp: Ret halinde sistem heads-up olasılığı; iki uyarı ve iptal kanıtlanmadıkça otomasyon yok.
- CB-PERM-015 FOREGROUND_SERVICE: NORMAL; CONDITIONAL; Yalnız belgelenmiş bağımsız FGS gereksinimi çıkarsa; bağlı InCallService ile aynı değil; ret/kayıp: Gereksiz sürekli servis yok; ilgili özellik devre dışı.
- CB-PERM-016 FOREGROUND_SERVICE_PHONE_CALL: NORMAL; CONDITIONAL; phoneCall FGS gerekirse rol/uygulama koşulları ayrı incelenecek; alt bölüm kısmi; ret/kayıp: Yetki/tür eksikse servis başlatma yok; otomasyon kapalı.
- CB-PERM-017 MANAGE_OWN_CALLS: NORMAL; EXCLUDE_BASELINE; Self-managed çağrı mimarisi değil; ret/kayıp: Self-managed bildirim muafiyeti varsayılmaz.
- CB-PERM-018 RECORD_AUDIO: DANGEROUS; PROHIBITED_CORE; Normal Telecom mikrofonu için uygulama kaydı gerekmez; ret/kayıp: Mikrofon kaydı/ortam dinleme yok.
- CB-PERM-019 CAMERA: DANGEROUS; EXCLUDE_BASELINE; Otomatik video yok; manuel video Telecom yetenekleri ayrı; ret/kayıp: Manuel video yeteneği ayrıca doğrulanır; otomatik kamera yok.
- CB-PERM-020 SYSTEM_ALERT_WINDOW: SPECIAL_ACCESS; EXCLUDE_BASELINE; Sistem çağrı UI yerine overlay kullanılmaz (özel erişim API23; izin daha eski); ret/kayıp: Kilit ekranı ve iptal için güvenlik aşımı yok.
- CB-PERM-021 BIND_ACCESSIBILITY_SERVICE: SIGNATURE; EXCLUDE_BASELINE; Erişilebilir UI ile otomasyon amaçlı erişilebilirlik servisi ayrı; ret/kayıp: Yetki aşımı yok; TalkBack uyumu korunur.
- CB-PERM-022 ACCESS_NOTIFICATION_POLICY: NORMAL_PLUS_SPECIAL_ACCESS; EXCLUDE_BASELINE; DND değiştirme çekirdek gereksinim değil; ret/kayıp: Sessiz/DND tercihine saygı; uyarı yoksa otomasyon yok.
- CB-PERM-023 INTERNET: NORMAL; EXCLUDE_BASELINE; Temel işlevler yerel; ağ aktarımı yok; ret/kayıp: Çekirdek çalışma çevrimdışı.
- CB-PERM-024 READ_PHONE_NUMBERS: DANGEROUS; EXCLUDE_BASELINE; Cihaz sahibinin kendi hat numarası gerekli değil; ret/kayıp: SIM tanımı için yalnız gerekçelendirilmiş veri.
- CB-PERM-025 READ_SMS: DANGEROUS_HARD_RESTRICTED; PROHIBITED_CORE; SMS işlevi yok; ret/kayıp: İstenmez.
- CB-PERM-026 REQUEST_IGNORE_BATTERY_OPTIMIZATIONS: NORMAL_PLUS_SPECIAL_ACCESS; EXCLUDE_BASELINE; Pil muafiyeti otomatik talep edilmez; ret/kayıp: OEM araştırması TUR014/015; belirsizlikte otomasyon yok.
- CB-PERM-027 DEVICE_OWNER_CONSENT: PRODUCT_CONSENT; REQUIRED_BASELINE; Cihaz sahibinin kişi bazında bilgilendirilmiş onayı; OS rolünden ayrı; ret/kayıp: Geri çekildiğinde yeni otomatik işlem yok; sayaç ve bekleyen karar geçersiz.

## Rol ve güvenlik
Rol edinimi, gerçek sahiplik ve ürün onayı ayrı. Hassas veri erişimi her kullanım öncesi kontrol; rol kaybında durdur. Otomatik cevap öncesinde uyarı ve iptal kanıtı zorunlu. API34+ araştırma adayı; API05 açık. Normal manuel UI korunur; acil arama fiziksel kabulü açık. Play onayı yok; 10208820 doğrudan erişim başarısız, resmi arama özetleri var. Ham web snapshot yok. FGS phoneCall alt ayrıntısı açık.

## Özellik/izin kapsamı
- CB-FEAT-PERM-01: Manuel telefon UI — ROLE_DIALER; BIND_INCALL_SERVICE; ret: Rol yoksa sistem varsayılan telefon uygulaması; CallBasic otomasyonu yok
- CB-FEAT-PERM-02: Giden arama — CALL_PHONE; ROLE_DIALER; ret: Doğrudan arama yok; sistem yolu doğrulanacak
- CB-FEAT-PERM-03: Çağrı durumu / sayaç — ROLE_DIALER; koşullu READ_PHONE_STATE/READ_CALL_LOG; ret: Belirsiz sonuç sayılmaz
- CB-FEAT-PERM-04: Güvenilir numara — DEVICE_OWNER_CONSENT; isteğe bağlı READ_CONTACTS; ret: Elle giriş; izin listesi toplu değil
- CB-FEAT-PERM-05: Uyarı / iptal — POST_NOTIFICATIONS API33+; koşullu USE_FULL_SCREEN_INTENT; ret: Uyarılar ve iptal erişimi teyit edilemezse otomasyon yok
- CB-FEAT-PERM-06: Otomatik cevap — ROLE_DIALER; DEVICE_OWNER_CONSENT; tüm Guardian şartları; ret: Belirsizlik/ret: normal çağrı; legacy yok
- CB-FEAT-PERM-07: Hoparlör ve ses — Telecom endpoint; koşullu MODIFY_AUDIO_SETTINGS; ret: Rota doğrulanmadan artırma yok
- CB-FEAT-PERM-08: Geçmiş / tanılama — Koşullu READ_CALL_LOG; yerel minimizasyon; ret: Rol kaybında erişim sonu; yeni kayıt yok
- CB-FEAT-PERM-09: Arka plan — Sistem bağlı servis; koşullu FGS türü; ret: Destek yoksa otomasyon yok
- CB-FEAT-PERM-10: Manuel video/RTT/VoIP — Telecom UI; ek yetki ihtiyacı açık; ret: Otomatik kapsam dışı; manuel UI engellenmez
- CB-FEAT-PERM-11: Smart Ring — Koşullu MODIFY_AUDIO_SETTINGS; DND erişimi baseline dışı; ret: Sessiz tercih korunur
- CB-FEAT-PERM-12: Gizlilik — Yerel veri; INTERNET/RECORD_AUDIO kapsam dışı; ret: Aktarım/kayıt yok

## Kaynaklar
- CB-SRC-001: https://developer.android.com/reference/android/telecom/InCallService — VERIFIED
- CB-SRC-002: https://developer.android.com/reference/android/telecom/Call — VERIFIED
- CB-SRC-003: https://developer.android.com/reference/android/telecom/TelecomManager — VERIFIED
- CB-SRC-004: https://developer.android.com/reference/android/telecom/CallScreeningService — VERIFIED
- CB-SRC-005: https://developer.android.com/reference/android/telecom/Call.Details — VERIFIED
- CB-SRC-006: https://developer.android.com/reference/android/telecom/DisconnectCause — VERIFIED
- CB-SRC-007: https://developer.android.com/reference/android/media/AudioManager — VERIFIED
- CB-SRC-008: https://developer.android.com/reference/android/telecom/CallEndpoint — PARTIALLY_VERIFIED
- CB-SRC-009: https://developer.android.com/develop/connectivity/telecom/dialer-app — VERIFIED
- CB-SRC-010: https://developer.android.com/reference/android/app/role/RoleManager — PARTIALLY_VERIFIED
- CB-SRC-011: https://support.google.com/googleplay/android-developer/answer/10208820 — PARTIALLY_VERIFIED
- CB-SRC-012: https://developer.android.com/about/versions/14/behavior-changes-14 — PARTIALLY_VERIFIED
- CB-SRC-013: https://developer.android.com/reference/android/telecom/Call.Callback — VERIFIED
- CB-SRC-014: https://developer.android.com/reference/android/telecom/CallAudioState — VERIFIED
- CB-SRC-015: https://developer.android.com/reference/android/provider/CallLog.Calls — VERIFIED
- CB-SRC-016: https://developer.android.com/reference/android/os/SystemClock — VERIFIED
- CB-SRC-017: https://developer.android.com/reference/android/Manifest.permission — VERIFIED
- CB-SRC-018: https://developer.android.com/reference/android/telecom/CallEndpointException — PARTIALLY_VERIFIED
- CB-SRC-019: https://developer.android.com/reference/android/telecom/VideoProfile — VERIFIED
- CB-SRC-020: https://developer.android.com/reference/android/telecom/CallControl — VERIFIED
- CB-SRC-021: https://developer.android.com/reference/android/content/pm/PackageManager — VERIFIED
- CB-SRC-022: https://developer.android.com/develop/connectivity/telecom — VERIFIED
- CB-SRC-023: https://developer.android.com/guide/topics/permissions/default-handlers — VERIFIED
- CB-SRC-024: https://developer.android.com/develop/ui/compose/notifications/notification-permission — VERIFIED
- CB-SRC-025: https://developer.android.com/training/permissions/requesting — VERIFIED
- CB-SRC-026: https://developer.android.com/reference/android/app/NotificationManager — VERIFIED
- CB-SRC-027: https://developer.android.com/reference/android/provider/Settings — VERIFIED
- CB-SRC-028: https://developer.android.com/develop/ui/compose/notifications/call-style — VERIFIED
- CB-SRC-029: https://developer.android.com/develop/background-work/services/fgs/service-types — PARTIALLY_VERIFIED
- CB-SRC-030: https://developer.android.com/guide/topics/permissions/overview — VERIFIED
- CB-SRC-031: https://support.google.com/googleplay/android-developer/answer/18265346 — PARTIALLY_VERIFIED
- CB-SRC-032: https://support.google.com/googleplay/android-developer/answer/16558241?hl=en&rd=1 — PARTIALLY_VERIFIED
- CB-SRC-033: https://support.google.com/googleplay/android-developer/answer/9214102?hl=en — PARTIALLY_VERIFIED

## QA ve ilerleme
26/26 statik PASS; CRC PASS; 168/168 manifest, 169 dosya. 33 kaynak ({'VERIFIED': 24, 'PARTIALLY_VERIFIED': 9}), 65 API ({'VERIFIED': 63, 'PARTIALLY_VERIFIED': 2}). 42 tarihsel QA + 32 aday NOT_RUN. 12 risk/5 kritik açık. 6/50 PASS, 44 OPEN, %19,6 belge teslimatı; API03 belgesel PASS, API05 OPEN. B araştırma tabanı, üretim/devir/yayın kapalı.

## Arşiv
CALLBASIC_MASTER_CANON_v0.5.0.zip; 229312 bayt; SHA256 838b7ab16eda3ea112d616cff8c3e4e3c33fca8267b1e47401540149dbf157cd. Drive kapanışı dış sürümlü durum kaydına yazılacak.

## Devam
TUR006: Call/Call.Details/DisconnectCause/MISSED_REASON; gerçek cevapsız, erken kapatma, ret, sistem/operatör belirsizliği; güvenli sayaç. GitHub, üretim kodu, APK/AAB yasak.
