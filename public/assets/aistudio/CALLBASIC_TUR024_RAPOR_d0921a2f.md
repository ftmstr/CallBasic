# CALLBASIC TUR024 — Google AI Studio devir taslağı
12.12.2026 | v0.24.0 | DOCUMENTARY ONLY / HARD NO-GO

## Zincir
Canlı TUR024/v0.24/RECHECK sorgusu boş; 7/7 ham SHA256, 634 ZIP üyesi, CRC, 633/633 manifest ve iki özgün politika eşleşti. Atomik kilit doğrulanmadı. TUR023 35/35 statik QA, 47 belgesel expected, 71 öneri risk bağlantısı, 95 overlay, 60/288 açık korunur.

## Resmî kanıt
CB-SRC-233 https://developer.android.com/build/building-cmdline (turn233702view2): Android Gradle wrapper exposes project tasks; real tasks must be discovered in authorized actual project. No build executed.
CB-SRC-234 https://developer.android.com/studio/test/command-line (turn233702view5): Local and instrumented test tasks can be run in terminal/CI; existence and output of CallBasic tasks NOT_RUN.
CB-SRC-202 https://ai.google.dev/gemini-api/docs/aistudio-build-mode (turn233702view0) native Kotlin/Compose desteği, gerçek hesap ve özel Telecom NOT_RUN. CB-SRC-223 https://developer.android.com/studio/publish/app-signing (turn233702view1) APK sertifikası ve AAB upload key/Play signing ayrımı. CB-SRC-214 https://developer.android.com/build/dependency-verification (turn233702view3) checksum ve imza doğrulaması; CB-SRC-215 https://docs.gradle.org/current/userguide/dependency_locking.html (turn233702view4) çözülmüş sürüm kilidi. Bunlar gelecekte yetkili çalışma için belgesel şartlar; hiçbir derleme/test/imzalama yapılmadı. Kaynak toplamı 234/233 URL, 170 VERIFIED/64 PARTIALLY_VERIFIED; ham web snapshot yok.

## Devir
8 gerçek, ayrı manifestli belgesel ZIP (ana ZIP içinde), her birinde ortak AGENTS, prompt ve iki politika. Ana ZIP tam tarih ve öncelikli PROJECT_STATE içerir. Modül içerikleri:
- M01 Ürün ve mimari: 18 üye, 17 manifest; SHA256 80bbdc91754fd9631a2ef14592f952aa5a0ca390b4431ebf1cb7e648dd0c95c8
- M02 Telecom ve çağrı: 51 üye, 50 manifest; SHA256 9dd4264167d5f068c90c2492188a8ff08aa9764a5c8c02a39fa422afe86bf828
- M03 Onay ve güvenlik: 36 üye, 35 manifest; SHA256 06cc3aebae4e8254171ccb1f342d619c74915109c80573527e4a5d2d6352ec2e
- M04 Ses ve cihaz: 53 üye, 52 manifest; SHA256 6d3833c242595ba1edf175fafa753353d210e23ae321d079661fd524504b7f77
- M05 Senior UI: 41 üye, 40 manifest; SHA256 3676e8515f8db7be76017b7ab0008ff19a01941950b35739e9a19cc8b2e4fb7b
- M06 QA ve kabul: 77 üye, 76 manifest; SHA256 bf6c769093a61d171848a3689176ed2abdb381ab6c44eeda0a1ed3b9aea3397d
- M07 Kaynak, pazar ve maliyet: 52 üye, 51 manifest; SHA256 4baa1e42d287b70053869c4ffbb39188306b8d094f0f9bb238b29a97068e0ec9
- M08 Devir, CI ve imzalama: 18 üye, 17 manifest; SHA256 d258e668fb658b3eb06e33db50a0d13cb040abb7158cae05f7ff97630561201b

CI/imzalama 11 aşamalı sözleşme; tümü NOT_RUN. Kanıt şablonları boş, gerçek sonuç uydurulmadı. 10 RECHECK iş paketi; RECHECK-01 QA izlenebilirliği öncelik önerisi. HANDOFF03/04 özgün tanımları belge teslimatıyla PASS; HANDOFF05 OPEN: yetkili devir, bağımsız kabul, gerçek AI Studio dosya erişimi yok. HANDOFF01/02 OPEN. ARCH05/SEC05/QA05 bağımsız inceleme yok OPEN. 36/50, %73.4; 24/24 taslak, nihai kabul %0.

## Güvenlik
Mimari B, native Android; PWA eşdeğer değildir. minSdk34, targetSdk36, compileSdk37 yalnız aday; gerçek sürüm çözümü, lisans ve API kabulü açık. Otomasyon varsayılan kapalı. 3/300/5 yalnız öneri; 5 saniye tek başına yeterli değil: tam sesli uyarının bitişi ve görsel/iptal erişiminin hazır olduğu en geç andan itibaren kesintisiz, kişiye özgü doğrulanmış erişim süresi şart; uyarı sırasında da iptal erişilebilir. Numara eşleşmesi kimlik kanıtı değil; belirsiz sonuç sayaç üretmez. Cihaz sahibi onayı ayrı, numara/hat/kapsam bazlı; iptal her zaman erişilebilir, reddetme veya görüşmeyi bitirmeyle karıştırılmaz; geç iptalde zorla bağlantı kesme yok. Normal manuel telefon arayüzü ve sistem acil çağrı yolu korunur. Fail-closed; no retry/no blind restore/no global ring write/no parallel playback. Otomatik cevap, sayaç, rota, gain, zil ve restore yetkisi yok. Gerçek acil numara testi yok. No bypass, no AccessibilityService automation, no microphone recording, no external TTS, no mandatory INTERNET/AI/cloud/account/ads. Yerel CE/RAM; restore/reboot/process/role loss yeni yetki üretmez. İki özgün Zero Cost politikası bağlayıcı; sekiz kalem gerçek NOT_VERIFIED. İnsan görseli kullanılmaz.
860 ürün QA adayı ve 42 tarihsel ayrı NOT_RUN, 902 kayıt; 720 fiziksel profil UNKNOWN, 12 risk/5 kritik; 23 ekran/17 kritik/24 SVG/36 kontrast; 12 OEM ailesi/16 model/244 hücre; 19683/1/0 tarihsel model; birincil cihaz UNKNOWN. MARK_CLEARANCE_NOT_VERIFIED. Üretim ve yayın HARD NO-GO.

## Zero Cost
Aylık sunucu/yıllık sunucu/API/DB/storage/lisans/CI-CD/dağıtım: sekiz gerçek NOT_VERIFIED, hedef 0 zorunlu işletme; yerel veri. Tek seferlik ücret, cihaz, hat ve geliştirme ayrı. No purchase, no new runtime dependency. ZERO_COST_NOT_VERIFIED/BLOCKED. GitHub/Codex/Work, üretim kodu, APK/AAB yok.

## Paket ve statik QA
669 dosya, 668/668 manifest, CRC PASS, 634/634 eski dosya korunmuş (618 aynı yol, 16 tarihsel). 39/39 gerçek statik belge kontrolü. Bağımsız ikinci ortam yok; ham geri okuma ayrı makbuz.
