# CALLBASIC TUR008 — 2026-12-06

5 referans Drive metadata SHA, ham geri alım boyutu ve çalışma ortamı hash eşleşti; izole ham bayt karşılaştırması garanti değil. 211/211 önceki manifest, CRC PASS; 212/212 tarihsel baytlar korundu.

# TUR008 — Güvenilir numaralar ve normalizasyon

Belgesel, kilitli kapsam. Mimari B, normal manuel UI, tüm önceki güvenlik kapıları korunur. Eşleşme kimlik kanıtı değildir.

## Bulgular
- CB-FIND-008-01 E164 sürümü: 2026-02-13 onaylı yürürlükte; 15 hane sınırı indeks kanıtı, tam PDF erişilemedi. (PARTIALLY_VERIFIED; CB-SRC-038)
- CB-FIND-008-02 TR numara yapısı: 2018 ICTA bildirimi +90 ve 10 haneli NSN; güncel tahsis kanıtı değil. (VERIFIED; CB-SRC-039)
- CB-FIND-008-03 TR çevirme önekleri: 00 uluslararası, 0 ulusal; tarihsel indeks; ülke bağlamı teyitsizse dönüştürme yok. (PARTIALLY_VERIFIED; CB-SRC-044)
- CB-FIND-008-04 BTK kategori ayrımı: Coğrafi, mobil, MVNO, 850, kısa, erişim, hizmet ve yönlendirme kategorileri; tam tahsis açık. (PARTIALLY_VERIFIED; CB-SRC-040)
- CB-FIND-008-05 Format API: API21 E.164 veya null; yerel ülke bilgisi gerektirir. (VERIFIED; CB-SRC-041)
- CB-FIND-008-06 Normalize tehlikesi: Harfleri tuş rakamına çevirebilir; yetkilendirmede sessiz dönüşüm yok. (VERIFIED; CB-SRC-041)
- CB-FIND-008-07 Compare: API31 eski compare deprecated; areSamePhoneNumber ulusal plan bazlı ancak izinli tam dizge eşitliği ayrı. (VERIFIED; CB-SRC-041)
- CB-FIND-008-08 Sunum: Yalnız ALLOWED aday; gizli/bilinmeyen/ankesör/mevcut değil/bilinmeyen enum dışarıda. (VERIFIED; CB-SRC-003, CB-SRC-005)
- CB-FIND-008-09 URI: tel, SIP ve arama dizisi farklı; uzantı ve bağlam parametreleri yetki kapsamı dışı. (VERIFIED; CB-SRC-043, CB-SRC-005)
- CB-FIND-008-10 Rehber: NORMALIZED_NUMBER sağlayıcı tahmini olabilir, null olabilir; onay değildir. (VERIFIED; CB-SRC-042)
- CB-FIND-008-11 Hesap: Tam PhoneAccountHandle kapsamı; fiziksel SIM ya da arayan kimliği kanıtı değil. (VERIFIED; CB-SRC-037)
- CB-FIND-008-12 Onay: Her numara ayrı onay, yeni numara/hesap/revizyon yeniden onay; eski dizi silinir. (POLICY_PROPOSAL; CB-SRC-005, CB-SRC-042)
- CB-FIND-008-13 Offline: Yerel doğrulama ve sözlük; zorunlu dış API yok, güncel metadata paketi ve lisans kanıtı açık. (POLICY_PROPOSAL; CB-SRC-041, CB-SRC-040)

## Şartname
TR +90 + 10 hane; 0, 00, ulusal çıplak biçim yalnız açık ve güvenilir TR bağlamında. Yabancı numara veya bölge belirsizse otomasyon kapalı. 15 hane yapısal sınır geçerlilik kanıtı değil. Tahsis, numara taşınabilirliği, yeniden tahsis ve kimlik ayrı. Güncel BTK tahsis tablosu eksik. API formatter aday, Android çalıştırılmadı. libphonenumber paket ve lisans değerlendirmesi TUR021; GitHub açılmadı. Unicode girişler otomatik çevrilmez; cihaz sahibine ASCII yeniden giriş ve tam numara onayı önerilir. Normal manuel aramalar kısıtlanmaz.

Kanonik tam eşitlik, tek aktif grant, tam hesap ve oturum; eşleşme yetki vermez. Kişi adı, rehber satırı, son hane, `compare`, `normalizeNumber`, `areSamePhoneNumber` tek başına yetki vermez. Kişi başına tüm numaraları toplu açma yok. Her ekleme/değişiklik onay ister. Silme/revoke anında bekleyen otomasyon ve sayaç geçersiz. SIM/hesap değişimi ve yedek dönüşü otomatik açılmaz. Yerel veri minimizasyonu, şifreleme aday; anahtar/saklama ve fiziksel test açık.

38 sentetik biçim testi + 10 grant testi PASS; test numaraları hayalî 000/001 alanı (gerçek TR tahsis doğrulayıcısı değildir). 0 üretim izni. 16 ürün QA adayı NOT_RUN. CALL04/SEC01 OPEN; puan verilmedi.

## Kaynak sınırlamaları
ITU 2026 E.164 sürüm sayfası doğrudan, PDF erişimi başarısız; 15 hane indeks kanıtı. ITU TR 2018 sayfa 1 metin/görsel incelendi. BTK güncel tam tahsis tablosu okunamadı. 2010 önek özeti yalnız indeks. Android API belgeleri fiziksel davranış değil. Ham web snapshot yok. Haricî çalışma API'si, GitHub, üretim kodu, APK/AAB yok.

## Zero Cost
İki bağlayıcı dosya özgün baytlarla POLICY dizinine eklendi. Sekiz maliyet hedefi ayrı; gerçek işletme maliyeti, lisans ve çevrimdışı kabul doğrulanmadı. ZERO_COST_ACCEPTANCE_GATE BLOCKED; kullanıcı onayı olmayan reklam yok.

## Kaynak kayıtları
- CB-SRC-038 https://www.itu.int/rec/T-REC-E.164-202602-I — PARTIALLY_VERIFIED — Yürürlükteki sürüm ve onay tarihi doğrudan; 15 hane arama indeksinde görüldü, tam PDF erişilemedi.
- CB-SRC-039 https://www.itu.int/dms_pub/itu-t/oth/02/02/T02020000D60002PDFE.pdf — VERIFIED — Sayfa 1 metin ve görüntü: +90, ulusal anlamlı numara 10 hane. Tarihsel belge, güncel tahsis listesi değil.
- CB-SRC-040 https://www.btk.gov.tr/ulusal-numaralandirma-plani — PARTIALLY_VERIFIED — Resmî arama özeti kategori ayrımı; genel ve mobil sayfalar yönlendirildi, tam güncel tahsis verisi okunamadı.
- CB-SRC-041 https://developer.android.com/reference/android/telephony/PhoneNumberUtils — VERIFIED — formatNumberToE164, normalizeNumber, compare ve areSamePhoneNumber imza/davranış belgeleri.
- CB-SRC-042 https://developer.android.com/reference/android/provider/ContactsContract.CommonDataKinds.Phone — VERIFIED — NUMBER ve NORMALIZED_NUMBER; ikinci alan null olabilir veya sağlayıcı tarafından çıkarılabilir.
- CB-SRC-043 https://www.rfc-editor.org/rfc/rfc3966 — VERIFIED — URI adresi fiziksel cihaz kimliği değildir; yerel bağlam, arama dizisi ve uzantı ayrımı.
- CB-SRC-044 https://www.itu.int/dms_pub/itu-t/opb/sp/T-SP-OB.951-2010-OAS-PDF-E.pdf — PARTIALLY_VERIFIED — Arama indeksi: TR 90/00/0/10; tarihsel özet, tam PDF bu tur incelenmedi.

## Sekiz maliyet kalemi
- monthly_server: hedef 0 TL; actual NOT_VERIFIED
- annual_server: hedef 0 TL; actual NOT_VERIFIED
- api: hedef 0 TL; actual NOT_VERIFIED
- database: hedef 0 TL external; actual NOT_VERIFIED
- storage: hedef 0 TL external; actual NOT_VERIFIED
- license: hedef 0 TL recurring; actual NOT_VERIFIED
- CI_CD: hedef development separate; actual unknown; actual NOT_VERIFIED
- distribution: hedef one-time/optional separate; actual unknown; actual NOT_VERIFIED

## Paket ve QA
{"files": 241, "manifest": 240, "checks": 24, "sources": {"VERIFIED": 30, "PARTIALLY_VERIFIED": 14}, "apis": {"VERIFIED": 129, "PARTIALLY_VERIFIED": 2}, "qa_candidates": 83, "zip_size": 417100, "zip_sha": "ebc94f5706afa87ca9f7b835150b1113da0be90d84cc8ba28a06b3ebf01280ca"}
42 tarihsel + 83 aday NOT_RUN; 12 risk/5 kritik açık; 9/50 PASS, %28,0; TUR008/24; TUR009 sonraki. CRC ve yeni manifest paketten tekrar kontrol edildi. Drive kapanışı dış durum kaydıyla.
