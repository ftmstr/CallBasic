# CALLBASIC TUR019 — Senior Mode ve erişilebilirlik
11.12.2026 | v0.19.0 | DOCUMENTARY ONLY / HARD NO-GO

## Önceki zincir
Canlı TUR019–024 Drive sorgusu sonuçsuz; atomik kilit yok. 7 özgün dosya SHA eşleşti, 489 üye CRC PASS, 488/488 manifest ve harici eşitlik PASS. TUR018 %56.8/23/50, 175 kaynak, 25 rakip (9 doğrudan,16 kısmi,0 tam alan), MARKET02 OPEN, marka UNKNOWN korunur.

## Araştırma kaynakları
- CB-SRC-176 Android 14 font scaling — https://developer.android.com/about/versions/14/features — VERIFIED; 200% nonlinear font scaling; sp; actual layout test required; turn873991view2
- CB-SRC-177 Compose API defaults / Material — https://developer.android.com/develop/ui/compose/accessibility/api-defaults — VERIFIED; 48dp target and nonoverlap; Material guideline cross-reference; turn873991view3
- CB-SRC-178 Compose semantics — https://developer.android.com/develop/ui/compose/accessibility/semantics — VERIFIED; role/state/error; live regions not for every countdown tick; turn714022view4
- CB-SRC-179 Compose accessibility testing — https://developer.android.com/develop/ui/compose/accessibility/testing — VERIFIED; Automated checks complement manual tests; turn873991view5
- CB-SRC-180 WCAG 2.2 — https://www.w3.org/TR/WCAG22/ — VERIFIED; 4.5:1 text; 3:1 large text/nontext; 7:1 enhanced; web standard adapted not native certification; turn873991view6
- CB-SRC-181 Android design accessibility — https://developer.android.com/design/ui/mobile/guides/foundations/accessibility — VERIFIED; sp, 4.5 text and 3 nontext; Android design guidance; turn714022view2
- CB-SRC-182 Age-friendly design systematic review 2025 — https://link.springer.com/article/10.1007/s40520-025-03157-7 — VERIFIED; 132 studies; qualitative synthesis; no pooled effect; simple navigation, large targets and error tolerance; turn714022view3
- CB-SRC-183 Older adult app guidelines 2023 — https://mhealth.jmir.org/2023/1/e43186/ — PARTIALLY_VERIFIED; 40 studies per index; direct access robot challenge; turn873991search2; turn714022view0 blocked
- CB-SRC-184 Material 3 accessible design — https://m3.material.io/foundations/accessible-design/overview — PARTIALLY_VERIFIED; JS-only direct page; Android Compose cross-reference supports 48dp, not independent M3 full text; turn235119view8
- CB-SRC-064/065 yeniden açıldı (turn235119view0 / turn714022view1); yeni kaynak olarak sayılmadı. 184 kaynak kaydı / 183 benzersiz URL: TUR018 öncesinden CB-SRC-012 ve CB-SRC-085 aynı Android 14 behavior-changes-14 adresini kullanıyor. 175 eski kayıt/174 URL; yeni URL çakışması yok. Tarihsel ID ve referanslar korunur; source_unique statik QA FAILED. İleride alias denetimi gerekir.

## Bilgi mimarisi
Senior Mode: Telefon, güvenilir kişiler, durum ve tek işlemle kapatma. Detailed Settings: onay, numara, süre, ses, izin, cihaz, tanılama, gizlilik. Güvenlik kontrolü saklanmaz; kapatma onaysız ve geri alınabilir ancak yeniden etkinleştirme ayrı açık onay ister. Kullanıcı adına yakının onayı geçerli değildir. İlave üç manuel çağrı ekranı araştırma önerisi; acil arama sistem yolunu korur.
- CB-UX-01 Açılış — Durumu oku; çıkış: Ana ekrana geç; hata: Güvenlik durumu okunamıyor; otomatik cevaplama kapalı; erişilebilirlik: Başlık ve durum birlikte okunur
- CB-UX-02 İlk kurulum — Kurulumu incele; çıkış: Şimdilik geç; hata: Kurulum tamamlanmadı; manuel telefon; erişilebilirlik: Adım adı ve toplam adım; geri erişilebilir
- CB-UX-03 Açık onay — Koşulları oku; ayrı onay; çıkış: Onay vermeden çık; hata: Onay eksik; otomasyon kapalı; erişilebilirlik: İşaretlenmemiş onay; özet ve tekrar deneme demosu
- CB-UX-04 Gerekli izinler — Sistem ayarlarını aç; çıkış: Geri; hata: İzin yok; normal telefon; erişilebilirlik: İzin amacı, mevcut durum, geri dönüşte yeniden kontrol
- CB-UX-05 Ana kontrol paneli — Telefon / Kişiler / Ayarlar; çıkış: Otomatik cevaplamayı kapat; hata: Durum doğrulanamadı; otomasyon kapalı; erişilebilirlik: Durum metni ve simge; kapatma tek işlem
- CB-UX-06 Güvenilir kişiler — Kişileri incele; çıkış: Ana ekrana dön; hata: Liste okunamadı; hiçbir otomasyon izni yok; erişilebilirlik: Kişi adı ve yetki durumu ayrı okunur
- CB-UX-07 Yeni güvenilir numara ekleme — Numarayı gir; incele; çıkış: Vazgeç; hata: Numara geçersiz veya belirsiz; erişilebilirlik: Alan etiketi ve metin hata; numara kaydı ayrı onay
- CB-UX-08 Numara bazlı ayarlar — İzinleri incele; çıkış: Bu numaranın iznini kaldır; hata: Hat veya numara değişti; izin geçersiz; erişilebilirlik: Numara maskesi; ayrı hat ve onay durumu
- CB-UX-09 Arama sayısı ve süre ayarları — Önerileri incele; çıkış: Geri; hata: Değer doğrulanmadı; otomasyon kapalı; erişilebilirlik: 3/300/5 öneri; birim ve sınırlar açık
- CB-UX-10 Hoparlör ve ses ayarları — Mevcut rotayı oku; çıkış: Geri; hata: Ses rotası doğrulanamadı; erişilebilirlik: Mevcut ve istenen rota ayrımı; manuel kontrol
- CB-UX-11 Otomatik cevaplama uyarı ekranı — Otomatik cevaplamayı iptal et; çıkış: Normal arama; hata: Uyarı tamamlanamadı; yalnız manuel; erişilebilirlik: İptal, Cevapla ve Reddet ayrı; tek uyarı duyurusu
- CB-UX-12 Aktif görüşme ekranı — Sesi kapat / Tuş takımı / Ses çıkışı; çıkış: Görüşmeyi bitir; hata: Ses çıkışı doğrulanamadı; manuel kontrol; erişilebilirlik: Aktif durum yalnız Telecom doğrulanınca; süre duyurusu spam yok
- CB-UX-13 Otomatik cevaplama geçmişi — Yerel geçmişi incele; çıkış: Geri; hata: Geçmiş okunamadı; çağrı durumu çıkarılmaz; erişilebilirlik: Zaman, sonuç ve belirsizlik metin; gizli numara
- CB-UX-14 Sistem sağlık kontrolü — Durumu yeniden kontrol et; çıkış: Geri; hata: Yetki kaybı; otomasyon kapalı; erişilebilirlik: Her durum adı ve çözüm; yeşil simge tek başına yeterli değil
- CB-UX-15 Cihaz uyumluluk kontrolü — Cihaz kapsamını incele; çıkış: Geri; hata: Cihaz uyumluluğu doğrulanmadı; erişilebilirlik: UNKNOWN açık Türkçe; destek garantisi yok
- CB-UX-16 Test ve tanılama ekranı — Arama yapmadan uyarı provası; çıkış: Provayı bitir; hata: Prova tamamlanmadı; gerçek çağrı yok; erişilebilirlik: Demo etiketi; sentetik örnek; gerçek izin vermez
- CB-UX-17 Yardım merkezi — Yardım konusunu aç; çıkış: Geri; hata: Yardım çevrimdışı okunamıyor; erişilebilirlik: Başlıklarla gezinme; sade dil; yerel içerik hedefi
- CB-UX-18 Gizlilik ayarları — Yerel veriyi incele; çıkış: Geri; hata: Veri işlemi tamamlanmadı; erişilebilirlik: Silme kapsamı ve sonuç; kayıt yok; hassas içerik okunmaz
- CB-UX-19 Uygulamayı devre dışı bırakma — Otomatik cevaplamayı kapat; çıkış: Normal telefona dön; hata: Durum belirsiz; otomasyon kilitli; erişilebilirlik: Kapatma onay engeli yok; rol değişimi ayrı sistem işlemi
- CB-UX-20 Uygulama hakkında — Sürüm ve sınırları oku; çıkış: Geri; hata: Bilgi bulunamadı; erişilebilirlik: Sürüm ve destek durumu metin
- CB-UX-21 Gelen normal arama — Cevapla / Reddet; çıkış: Otomasyon yok; hata: Arayan kimliği doğrulanmadı; erişilebilirlik: İki ayrı 64dp hedef; kimlik iddiası yok
- CB-UX-22 Telefon tuş takımı — Numarayı gir / Ara; çıkış: Geri; hata: Numara veya hat belirsiz; seçim gerekli; erişilebilirlik: 0–9, yıldız, kare, sil; açık etiket; acil çağrı sistem yolu
- CB-UX-23 Giden arama — Bağlantı durumunu oku; çıkış: Aramayı sonlandır; hata: Bağlantı kurulamadı; erişilebilirlik: Bağlanıyor / aktif ayrımı; çağrı durumu gerçek olaydan

## Tasarım tokenları ve SVG
3 tema, 36 palet çifti; 36/36 PASS; min 5.5923:1 (nontext dahil). 48dp Android alt önerisi; 56dp Senior,64dp kritik,12dp boşluk proje önerisi. Body20sp, başlık28sp, düğme20sp; 200% sistem nonlinear ölçek; SVG doğrusal 2x stres modeli. 24 statik SVG, 4 ekran × 3 tema × 2 ölçek. 24/24 font/target şema kontrolü; başarısız: []. SVG font ölçümü gerçek Android yerleşimi değildir; uzun 200% sayfa kaydırma gerektirir; sabit kritik kontrol görünürlüğü, viewport, TalkBack, sistem inset ve gerçek çağrı NOT_RUN. Yüksek kontrast 7:1 metin hedefi; WCAG native sertifikasyon değil. İnsan görseli yok. Logo/adaptive icon ve §24 katalog kesinleştirilmedi; sonraki tasarım takip kaydı.

## Guardian ve hata
22 senaryo; hepsi NOT_RUN. TUR010 aynen geçerli: tam sesli mesaj tamamlanması ve görsel/iptal hazır olmasının en geç anından itibaren kesintisiz >=5s önerisi VE kişiye özgü doğrulanmış erişim süresi; 5s tek başına yeterli değil. Uyarı ve iptal ses sırasında da erişilebilir; süre canlı çalma ve özgün pencereyi aşamaz. TalkBack her saniye duyuru yok, çakışma belirsizse manuel. İptal ayrı, reddetme değil; geç iptalde zorla kapatma yok, ses otomasyonu yok. Onay/rol/hat değişimi token iptali; retry yok. Önerilen 3/300/5 değişmedi. Hiçbir pozitif üretim yetkisi yok.

## Test planı
23 ekran × 8 profil = 184 yeni ürün QA adayı, tümü NOT_RUN. Fiziksel cihaz UNKNOWN, 42 tarihsel QA ve 607 eski aday korunur. TalkBack/Switch Access/200%/130–150%/az hareket/kontrast/klavye/yatay ve temsili yaşlı kullanıcı testi. Sistem 320/360/480dp gerçek cihaz testi planlanır. Hiçbir fiziksel/emülatör testi yürütülmedi.

## Kabul
UX01–05 sadece belgesel teslimi PASS. 28/50, %64.8, 19/24 belge turu. 12 risk/5 kritik; API05,CALL04,OEM05,MARKET02 OPEN; OEM04 plan PASS; AUDIO01–05 belgesel PASS. 12 OEM aile/16 model kapsamı/244 hücre; 19683/1/0 tarihsel model; Mimari B, varsayılan kapalı, normal manuel UI, fail-closed/no retry/no blind restore/no global ring write/no parallel playback; native HarmonyOS kapsam dışı; hiçbir yeni izin, harici API veya runtime kodu yok. MARK_CLEARANCE_NOT_VERIFIED.

## Zero Cost
- monthly_server: 0 TL; gerçek NOT_VERIFIED
- annual_server: 0 TL; gerçek NOT_VERIFIED
- api: 0 TL; gerçek NOT_VERIFIED
- database: yerel; gerçek NOT_VERIFIED
- storage: yerel; gerçek NOT_VERIFIED
- license: 0 TL sürekli hedef; font/asset lisansları ayrıca; gerçek NOT_VERIFIED
- CI_CD: geliştirme ayrı; gerçek NOT_VERIFIED
- distribution: tek seferlik/isteğe bağlı ayrı; gerçek NOT_VERIFIED
ZERO_COST_NOT_VERIFIED/BLOCKED; reklam SDK yok, ücretli satın alma yok. Operatör/cihaz/tescil ayrı. GitHub,Codex,Work,üretim kodu,APK/AAB kullanılmadı.

## Sırada
TUR020 güvenlik, gizlilik, veri yönetimi ve performans. Marka/MARKET02, fiziksel erişilebilirlik ve SVG stres açıkları takip edilmeli.

## Yerel QA ve paket
35/36 gerçek statik kontrol; başarısız: ['source_unique']; CRC PASS, 539/539 manifest, 489/489 önceki içerik korunmuş.
