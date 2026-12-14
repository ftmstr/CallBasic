# CALLBASIC TUR020 — Güvenlik, gizlilik, veri yönetimi ve performans
11.12.2026 | v0.20.0 | DOCUMENTARY ONLY / HARD NO-GO

## Zincir
7/7 özgün SHA256, 540 ZIP üyesi, CRC ve 539/539 manifest; harici manifest eşit; iki özgün politika ZIP içi eşit. Canlı ileri sorgu boş, atomik kilit yok. TUR019 35/36 tarihsel QA değişmez. Önceki 791 ürün adayı ve 42 tarihsel QA NOT_RUN. Ham web snapshot yok.

## Kaynaklar ve bulgular
- CB-SRC-185 [Android Keystore](https://developer.android.com/privacy-and-security/keystore) — VERIFIED; Anahtar çıkarılamaz; ele geçirilmiş süreç anahtarı kullanabilir; donanım düzeyi cihaz bazında doğrulanmalı. (turn510285view7)
- CB-SRC-186 [Auto Backup](https://developer.android.com/identity/data/autobackup) — VERIFIED; allowBackup=false bazı OEM cihazlar arası aktarımı engellemez; bulut/D2D/çapraz platform ayrı, geri yükleme yetki üretmez. (turn510285view5)
- CB-SRC-187 [DataStore](https://developer.android.com/topic/libraries/architecture/datastore) — VERIFIED; Küçük tercihler; kısmi güncelleme/referans bütünlüğü yok; karmaşık veri için Room. (turn103104view4)
- CB-SRC-188 [Room](https://developer.android.com/training/data-storage/room) — VERIFIED; Yerel SQLite soyutlaması; otomatik şifreleme veya çapraz Telecom atomikliği kanıtı değildir. (turn334336view4)
- CB-SRC-189 [Log information disclosure](https://developer.android.com/privacy-and-security/risks/log-info-disclosure?hl=en) — VERIFIED; Loglarda kişisel bilgi sızıntısı; hassas içeriği baştan dışla. (turn334336view5)
- CB-SRC-190 [Macrobenchmark metrics](https://developer.android.com/topic/performance/benchmarking/macrobenchmark-metrics) — VERIFIED; Startup/frame/trace ölçümü; PowerMetric deneysel, sistem geneli ve cihaz sınırlı. (turn334336view6)
- CB-SRC-191 [OWASP MASVS](https://mas.owasp.org/MASVS/03-Using_the_MASVS/) — VERIFIED; STORAGE/CRYPTO/AUTH/NETWORK/PLATFORM/CODE/RESILIENCE/PRIVACY grupları; sertifika değil. (turn334336view7)
- CB-SRC-192 [KVKK silme yönetmeliği](https://www.kvkk.gov.tr/Icerik/5441/KISISEL-VERILERIN-SILINMESI-YOK-EDILMESI-VEYA-ANONIM-HALE-GETIRILMESI-HAKKINDA-YONETMELIK) — VERIFIED; Veri sorumlusu envanteri, azami süre, silme/yok etme ayrımı; kapsam ayrı değerlendirilmeli. (turn334336view8)
- CB-SRC-193 [KVKK 6698 Kurum İngilizce metin](https://www.kvkk.gov.tr/Icerik/6649/Personal-Data-Protection-Law) — VERIFIED; m4/5/7/10/11/12/28; kişisel/aile istisnası sınırlı, güvenlik ve üçüncü kişilere vermeme koşulu. (turn334336view9; turn510285view6)
- CB-SRC-194 [GDPR EUR-Lex](https://eur-lex.europa.eu/eli/reg/2016/679/oj/eng/) — PARTIALLY_VERIFIED; Resmî indeks m5/6; özgün HTML/PDF robot engeli; m2/3/17/25/32 tam madde doğrulaması açık. (turn417634search3; turn334336view10; turn908883view0)
- CB-SRC-195 [ANR](https://developer.android.com/topic/performance/anrs/diagnose-and-fix-anrs) — VERIFIED; Ana thread bloklanmamalı; OEM timeout farkı; sistem sınırı ürün hedefi değil. (turn510285view2)
- CB-SRC-196 [Battery Historian](https://developer.android.com/topic/performance/power/battery-historian) — VERIFIED; Bakımı aktif değil; sistem trace, Macrobenchmark ve Power Profiler tercih. (turn510285view3)
- CB-SRC-197 [Play Data safety](https://support.google.com/googleplay/android-developer/answer/10787469) — VERIFIED; Yalnız yerel işleme toplama açıklamasından muaf olabilir; uygulamalar arası paylaşım ve SDK ayrı denetlenir. (turn103104view5)
- CB-SRC-198 [BTK haberleşme gizliliği](https://tuketici.btk.gov.tr/kisisel-verilerin-korunmasi) — VERIFIED; İşletmeci yükümlülükleri ve haberleşme gizliliği açıklaması; uygulama işletmeci statüsü ve güncel yönetmelik özgün metni ayrıca açık. (turn103104view1)
- CB-SRC-199 [App-specific storage](https://developer.android.com/training/data-storage/app-specific) — VERIFIED; Dahili özel dosyalar ve uninstall; dışa aktarım ve yedek kopyaları ayrı. (turn908883view1)
- CB-SRC-200 [Android cryptography](https://developer.android.com/privacy-and-security/cryptography) — VERIFIED; Platform kripto adayları; şifreli alanlar ve anahtar yaşam döngüsü tasarımı, gerçek test ayrı. (turn908883view2)
- CB-SRC-201 [SQLite secure_delete](https://www.sqlite.org/pragma.html) — VERIFIED; Normal tablolarda silinen içerik üzerine yazılabilir; shadow tables ve diğer kopyalar kapsam dışı; fiziksel yok etme garantisi yok. (turn908883view3)

Direct Boot CB-SRC-079 yeniden okundu: CE ilk unlock öncesi erişilmez (turn334336view2). CB-SRC-012/085 aynı URL; FSI ve BAL ayrı iddialar (turn103104view2/3), tek belge kimliği altında iki tarihsel referans korunur. Ham URL tekilliği hâlâ false; alias-aware index benzersiz.

## Veri modeli ve yaşam döngüsü
- CB-DATA-01 trusted_number: İzinli normalize numara ve hat bağlamı; CE; şifreli alan; Room adayı; İzin kaldırma/silme; Aktif kayıt süresi; backup NO.
- CB-DATA-02 display_name: İsteğe bağlı kullanıcı etiketi; rehber kopyası yok; CE; şifreli alan; Kişi kaldırma; Aktif kayıt süresi; backup NO.
- CB-DATA-03 consent: Onay revizyonu, yerel kurulum bağlamı, kapsam; CE; aynı transaction alanı; İptal anında geçersiz; kanuni gerekçe ayrıca; Aktif onay süresi; kanuni kayıt gereği ayrı; backup NO.
- CB-DATA-04 preferences: Tema/yazı; önerilen süreler; yetki olmayan tercihler; CE; DataStore adayı; Kullanıcı sıfırlama; Kurulum süresi; backup NO.
- CB-DATA-05 call_counter: Geçici olay/hat bağlamı; kişisel geçmiş yok; RAM; disk yok; Pencere bitişi/rol/onay/hat/boot/process değişimi; En çok 300s öneri; daha erken iptal; backup NO.
- CB-DATA-06 diagnostics: Enum olay türü; kaba süre bucket; ham numara veya hash yok; CE; isteğe bağlı yerel sınırlı ring buffer; Kullanıcı silme/limit; 7 gün veya 200 olay; hangisi önce (öneri); backup NO.
- CB-DATA-07 permission_state: Anlık rol/izin/uyumluluk; persist edilmiş yetki değil; RAM; gerekirse kişisel olmayan sürüm bilgisi CE; Her bağlam değişimi; Oturum; backup NO.
- CB-DATA-08 compatibility: Model/API/ROM sınıfı; IMEI/seri yok; CE; kişisel olmayan kapsam; Sürüm/hat değişimi; Geçerli test profili süresi; backup NO.
- CB-DATA-09 history: Varsayılan kapalı; yalnız sonuç enum, kaba zaman; kişisel kayıt gerekçesi yoksa yok; CE; opsiyonel tasarım, açık onay gerekli; Silme/limit; 7 gün/100 olay öneri, kabul edilmedi; backup NO.
- CB-DATA-10 call_audio: Ses/görüşme içeriği/mikrofon kaydı; YASAK; Toplanmaz; 0; backup NO.

Room/SQLite ilişkili izin ve onay kayıtları için aday; DataStore sadece yetki üretmeyen tercihler. Tek transaction sınırı; dış Telecom etkisi ile atomiklik kanıtı yok. CE özel dahili saklama; Keystore aday, donanım düzeyi ve anahtar geçersizleşmesi test edilmeli; şifreli alanların bütünlüğü, anahtar ömrü ve sürüm uyumu doğrulanmadan kabul yok. Şifreleme hiçbir zaman onay yerine geçmez. Cihaz sahibi açık onayı, üçüncü kişi verisi için otomatik hukuki sebep değildir. Sayaç RAM, reboot/process/rol/hat/onay değişiminde geçersiz. Direct Boot veya veri okunamıyorsa normal sistem telefonu; yeni yetki yok. Yedekleme varsayılan kapalı; allowBackup tek başına yeterli değil; cloud/D2D/cross-platform kuralları ve restore sonrası yeniden onay. İçe aktarım özelliği bu turda onaylanmadı. Silme önce yetkiyi iptal eder; ardından uygulama verisini temizler. WAL, cache, export ve sistem geçmişi ayrı; flash üzerinde fiziksel yok etme iddiası yok. Log enum/limit; numara, ad, hash, IMEI, ses, çağrı içeriği, hassas stack mesajı yok. 7g/200 tanılama, 7g/100 opsiyonel geçmiş tasarım önerisi, hukuki süre değil. Veri sorumlusuna uygulanırsa imha işlem kayıtları yönetmelik m7(3) en az 3 yıl, tanılama süresinden ayrı.

## Kurtarma senaryoları (12; NOT_RUN)
- CB-REC-020-01 Yeni kurulum: Yeni açık onay gerekir; sayaç/onay geri gelmez.
- CB-REC-020-02 Bulut geri yükleme: Tüm eski izinler geçersiz; sayaç/onay geri gelmez.
- CB-REC-020-03 Cihazdan cihaza aktarım: Tüm eski izinler geçersiz; sayaç/onay geri gelmez.
- CB-REC-020-04 Çapraz platform aktarımı: Tüm eski izinler geçersiz; sayaç/onay geri gelmez.
- CB-REC-020-05 Kaldır/kur: Yeni açık onay gerekir; sayaç/onay geri gelmez.
- CB-REC-020-06 İlk kilit açılmadan: CE okunamaz; normal sistem telefon; sayaç/onay geri gelmez.
- CB-REC-020-07 Anahtar eksik: Karantina; plaintext fallback yok; sayaç/onay geri gelmez.
- CB-REC-020-08 Anahtar geçersiz: Karantina; yeniden onay; sayaç/onay geri gelmez.
- CB-REC-020-09 DB bütünlük hatası: Karantina; sessiz reset yok; sayaç/onay geri gelmez.
- CB-REC-020-10 Disk dolu / commit başarısız: Yetki yok; manuel çağrı; sayaç/onay geri gelmez.
- CB-REC-020-11 Süreç kaybı: Geçici sayaç ve token geçersiz; sayaç/onay geri gelmez.
- CB-REC-020-12 İptal/restore yarışı: İptal kazanır; yeni yetki yok; sayaç/onay geri gelmez.

## Hukuk ve mağaza
- KVKK m4/5: Amaç ve hukuki sebep alan bazlı; cihaz sahibinin otomasyon onayı üçüncü kişi verisi için otomatik hukuki sebep değil (CB-SRC-193) — ROLE_AND_BASIS_OPEN
- KVKK m7/10/11/12: Silme, aydınlatma, haklar ve teknik/idari tedbir; sorumlu rolü belirlenmeden uyum ilanı yok (CB-SRC-192;193) — ROLE_AND_BASIS_OPEN
- KVKK m28(1)(a): Kişisel/aile istisnası üçüncü kişiye vermeme ve güvenlik koşullu; geliştiriciye otomatik uygulanmaz (CB-SRC-193) — APPLICABILITY_OPEN
- GDPR m2/3/5/6/17/25/32: Kişisel kullanım istisnası, kapsam ve hukuki sebep ayrı; minimizasyon ve güvenlik tasarım hedefi. Özgün metin robot engeli; tam hüküm teyidi bekleniyor (CB-SRC-194) — PARTIALLY_VERIFIED
- BTK: İşletmeci düzenlemesi; uygulama ile şebeke sağlayıcısını eşitleme; güncel özgün mevzuat ayrıca okunmalı (CB-SRC-198) — PARTIAL_SCOPE
- Play: Yerel işleme ile off-device collection ayrı; on-device third party share/SDK beyanı ayrı (CB-SRC-197) — IMPLEMENTATION_NOT_RUN

SEC04 OPEN: EUR-Lex tam metin erişimi robot engeli; Türkçe yürürlük metni ve güncel haberleşme yönetmeliği ayrıca teyit edilmeli. KVKK Kurum İngilizce metni doğrudan okundu; kesin veri sorumlusu/işleyen rolü, hukuki sebep ve pazar kapsamı açık. No-data-collected beyanı uygulama ve SDK testi olmadan verilmez. MASVS 8 alanı eşlendi; sertifikasyon/ürün testi yok.

## Performans bütçeleri (12 proje önerisi; gerçek ölçüm yok)
- CB-PERF-020-01 event_detection (ms): p95 <= 150; p99 <= 300; Kontrollü Telecom callback gözleminden karar kuyruğuna; ağ gecikmesi ayrı.
- CB-PERF-020-02 manual_ui (ms): p95 <= 500; p99 <= 1000; Callback gözleminden kullanılabilir manuel UI; sistem FSI engeli ayrı kayıt, başarısız örnek dışlanmaz.
- CB-PERF-020-03 guardian_eval (ms): p95 <= 50; p99 <= 100; Karar girişinden sonuca; tüm koşullar ve I/O dahil.
- CB-PERF-020-04 warning_start (ms): p95 <= 250; p99 <= 500; Uygun adaydan gerçek uyarı başlangıcına; süre azaltılmaz.
- CB-PERF-020-05 cancel (ms): p95 <= 100; p99 <= 200; Kullanıcı eyleminden otomasyon iptal kaydına; gecikme halinde otomasyon kapalı.
- CB-PERF-020-06 ram (MiB PSS): idle p95 <= 80; active p95 <= 150; Aynı cihaz ve OS; native/managed dahil PSS; sistem servisleri ayrı.
- CB-PERF-020-07 cpu (% single core equivalent): idle mean <= 0.5; active mean <= 5; CPU time / wall time *100; 30min idle ve 5min sentetik aktif; cihaz sıcaklığı sabit.
- CB-PERF-020-08 battery (percentage points/24h): paired median delta <= 1.0; 3 eşlenik 24h A/B koşusu; aynı cihaz, şebeke, ekran ve çağrı düzeni; belirsizlik raporla.
- CB-PERF-020-09 io (KiB/24h): idle writes <= 256; Uygulama mantıksal yazma; OS fiziksel flash ayrı; no polling.
- CB-PERF-020-10 startup (ms): cold p95 <= 1000; warm p95 <= 500; Macrobenchmark; 30 tekrar her profil, TTID ve TTFD ayrı.
- CB-PERF-020-11 reliability (count): 0 unauthorized answers; 0 crash/ANR; 0 duplicate action; Her test örneği ve süresi raporlanır; sıfır gözlem gerçek sıfır oranı kanıtı değil.
- CB-PERF-020-12 call_correctness (count): 0 mismatch in test cohort; Çağrı sonucu/sayaç/rota/ses teyidi; üretim otomasyonu kapalı, gelecekte kontrollü yetkili test.

Gecikme için her profil en az 100 olay; p50/p95/p99/max ve başarısız denemeler; paired 24h pil 3 tekrar. OEM, cihaz, güç, sıcaklık ve şebeke koşulları sabitlenir. PowerMetric sistem geneli; Battery Historian aktif bakımlı değil. Guardian tam uyarı ve kişiye özgü erişim süresi asla performans için kısaltılmaz.

## Kabul
ARCH03/04 belge teslimi PASS, SEC04 OPEN; SEC01/05 OPEN, SEC02/03 önceki belge PASS. 30/50, %67.2, 20/24 belge turu. MARK_CLEARANCE_NOT_VERIFIED, MARKET02,CALL04,OEM05,API05 OPEN. OEM04 plan PASS, AUDIO01–05/UX01–05 belge PASS. 12 risk/5 kritik, birincil cihaz UNKNOWN, fiziksel NOT_RUN. TUR007–019 modelleri,12 OEM ailesi/16 model/244 hücre,19683/1/0 tarihsel model, Guardian 3/300/5, Mimari B, varsayılan kapalı, normal manuel UI, fail-closed/no retry/no blind restore/no global ring write/no parallel playback; sıfır üretim yetkisi.

## Zero Cost
8 kalem: monthly_server, annual_server, api, database, storage, license, CI_CD, distribution — tümü NOT_VERIFIED. 0 TL hedef; yerel DB/depolama aday; dağıtım ve geliştirme ayrı; hat/cihaz/marka ayrı. Reklam SDK yok, zorunlu harici hizmet yok, GitHub/Codex/Work/üretim kodu/APK/AAB yok. ZERO_COST_NOT_VERIFIED/BLOCKED.

## QA ve sonraki tur
28/28 statik kontrol; 34 yeni ürün QA adayı NOT_RUN; 791 + 34 = 825. 201 kaynak kaydı / 200 benzersiz URL; {'VERIFIED': 149, 'PARTIALLY_VERIFIED': 52}. Önceki 35/36 tarihsel QA korunur. TUR021 nihai teknik mimari ve Google AI Studio uygunluğu; SEC04 ve kaynak kısmi doğrulamaları takip.
