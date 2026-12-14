# QUALITY/QA_MASTER_PLAN.md

Durum: DRAFT / araştırma tamamlanmadı. Şartname kapsamı; doğrulanmış uygulama davranışı değildir.

## Şartname §31
KALİTE GÜVENCE VE KABUL TESTLERİ

CallBasic için uygulama üretiminden önce kapsamlı bir QA Master Plan oluşturulmalıdır.

Başlangıç kabul senaryoları:

CB-QA-001 — İzinli numaranın ilk araması otomatik cevaplanmaz.

CB-QA-002 — İzinli numaranın ikinci araması otomatik cevaplanmaz.

CB-QA-003 — İlk iki gerçek cevapsız aramadan sonra üçüncü arama doğru değerlendirilir.

CB-QA-004 — Yetkisiz numaranın tekrarlanan aramaları otomatik cevaplanmaz.

CB-QA-005 — Gizli numara otomatik cevaplanmaz.

CB-QA-006 — Bilinmeyen veya şüpheli numara otomatik cevaplanmaz.

CB-QA-007 — Farklı kişilerin arama sayaçları birbirine karışmaz.

CB-QA-008 — Manuel cevaplama sayacı sıfırlar.

CB-QA-009 — Manuel reddetme otomatik cevaplamayı engeller.

CB-QA-010 — Tekrar arama süresi dolduğunda eski sayaç kullanılamaz.

CB-QA-011 — İptal düğmesi otomatik cevaplamayı durdurur.

CB-QA-012 — İzinli numaranın kaldırılması anında etkili olur.

CB-QA-013 — Gerekli Android izni kaldırıldığında otomatik cevaplama yapılmaz.

CB-QA-014 — Varsayılan telefon rolü kaybedildiğinde güvenli davranış korunur.

CB-QA-015 — Sesli ve görsel uyarılar sunulmadan otomatik cevaplama yapılmaz.

CB-QA-016 — Hoparlör yönlendirme doğrulanır.

CB-QA-017 — Güvenli görüşme ses seviyesi uygulanır.

CB-QA-018 — Ses yönlendirme başarısızlığında kontrolsüz ses artışı yapılmaz.

CB-QA-019 — Görüşme sonunda geçici ses ayarları güvenli biçimde geri yüklenir.

CB-QA-020 — Mevcut görüşme kesintiye uğratılmaz.

CB-QA-021 — Bluetooth kulaklık bağlıyken güvenli davranış korunur.

CB-QA-022 — Kablolu kulaklık bağlıyken güvenli davranış korunur.

CB-QA-023 — Ekran kapalıyken davranış fiziksel cihazda doğrulanır.

CB-QA-024 — Kilit ekranında davranış fiziksel cihazda doğrulanır.

CB-QA-025 — Pil tasarrufu altında davranış doğrulanır.

CB-QA-026 — Uygulama çökmesi yanlış otomatik cevaplamaya yol açmaz.

CB-QA-027 — Telefon yeniden başlatıldığında eski sayaçlar yanlış çağrı oluşturmaz.

CB-QA-028 — Çift SIM senaryosu doğrulanır.

CB-QA-029 — VoLTE senaryosu doğrulanır.

CB-QA-030 — Wi-Fi Calling senaryosu doğrulanır.

CB-QA-031 — Arayan numara taklidi ve belirsiz kimlik senaryolarında güvenlik korunur.

CB-QA-032 — Uygulama görüşme sesi kaydetmez veya dışarı aktarmaz.

CB-QA-033 — TalkBack ile temel işlemler gerçekleştirilebilir.

CB-QA-034 — Büyük yazı boyutlarında kritik düğmeler erişilebilir kalır.

CB-QA-035 — Acil arama işlevleri bozulmaz.

CB-QA-036 — Özellik kapatıldığında hiçbir otomatik cevaplama gerçekleşmez.

CB-QA-037 — Cihaz sahibinin onayı geri çekildiğinde sistem derhal durur.

CB-QA-038 — Aynı çağrı olayı sayacı birden fazla artırmaz.

CB-QA-039 — Belirsiz çağrı sonlandırma nedeni yanlış cevapsız arama sayılmaz.

CB-QA-040 — Gerçek telefon numaraları rapor ve arşivlere sızmaz.

CB-QA-041 — Uygulama kaldırılıp yeniden kurulduğunda izinsiz etkinleşmez.

CB-QA-042 — Saat veya saat dilimi değişikliği tekrar arama süresini yanlış etkilemez.

Bu 42 senaryo başlangıç QA havuzudur. Araştırmalar sonucunda genişletilmelidir.

Test durumları:

PASS

FAIL

BLOCKED

NOT_RUN

NOT_APPLICABLE

Araştırma aşamasında yalnızca gerçekten yürütülen belge, şema, karar tablosu veya geçici simülasyon testleri PASS olabilir.

Gerçek Android uygulaması henüz üretilmemişse fiziksel cihaz, SIM, hoparlör, kilit ekranı, APK ve AAB testleri NOT_RUN olarak işaretlenmelidir.


## Şartname §39
DEVİR VE YAYIN KABUL KAPILARI

Google AI Studio'ya geçişten önce:

- Temel ürün gereksinimleri tanımlanmış olmalı.
- Android API araştırması tamamlanmış olmalı.
- Mimari seçimi gerekçelendirilmiş olmalı.
- Otomatik cevaplama için desteklenen yöntem belirlenmiş olmalı.
- Güvenilir numara politikası tamamlanmış olmalı.
- Arama durum makinesi doğrulanmış olmalı.
- Güvenlik ve açık onay politikaları tamamlanmış olmalı.
- Hoparlör ve ses kontrolü şartnamesi hazırlanmış olmalı.
- Cihaz uyumluluk araştırması yapılmış olmalı.
- UI/UX ve erişilebilirlik gereksinimleri hazırlanmış olmalı.
- QA ve fiziksel cihaz test planları oluşturulmuş olmalı.
- Google AI Studio yetenekleri değerlendirilmiş olmalı.
- Drive arşivi doğrulanmış olmalı.
- Kritik güvenlik ve teknik belirsizlikler kayda alınmış olmalı.

Teknik yapılabilirliği henüz kanıtlanmamış bir çekirdek özellik için yalnızca kontrollü prototip ve doğrulama devri yapılabilir.

Bu durum tam ürün geliştirme onayı veya yayın onayı sayılmaz.

Proje durum kodları:

RESEARCH_IN_PROGRESS

CANON_IN_PROGRESS

CANON_REVIEW

FEASIBILITY_BLOCKED

PROTOTYPE_HANDOFF_READY

HANDOFF_BLOCKED

WAITING_FOR_USER_APPROVAL

HANDOFF_READY

HANDOFF_COMPLETED

BUILD_IN_PROGRESS

DEVICE_ACCEPTANCE_PENDING

RELEASE_BLOCKED

RELEASE_READY

Fiziksel cihaz kabulü tamamlanmadan CallBasic güvenilir nihai sürüm olarak kabul edilmemelidir.

Özellikle proje sahibinin annesinin kullandığı gerçek telefonda çekirdek senaryonun doğrulanması kişisel kullanım kabulünün temel koşullarından biridir.


## TUR022 supplementary documentary plan
See TUR022_INVENTORY_AUDIT.json, TUR022_PRODUCT_INVENTORY.json, TUR022_HISTORICAL_INVENTORY.json, TUR022_QA_ALIASES.json, TUR022_EVIDENCE_CONTRACT.json, TUR022_REGRESSION_GATES.json and COMPATIBILITY/TUR022_PRIMARY_DEVICE_PROTOCOL.json. QA01 remains OPEN. Physical NOT_RUN.
