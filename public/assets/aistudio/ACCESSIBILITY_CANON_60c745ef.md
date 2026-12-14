# DESIGN/ACCESSIBILITY_CANON.md

Durum: DRAFT / araştırma tamamlanmadı. Şartname kapsamı; doğrulanmış uygulama davranışı değildir.

## Şartname §22
YAŞLI BİREYLERE ÖZEL UI/UX KANONU

CallBasic modern, sade, yüksek okunabilirlikli ve yaşlı bireylerin kolayca kullanabileceği bir uygulama olmalıdır.

Tasarım ilkeleri:

- Büyük yazılar.
- Büyük dokunma alanları.
- Yüksek kontrast.
- Az sayıda menü.
- Kolay anlaşılır Türkçe ifadeler.
- Gereksiz teknik terimlerden kaçınma.
- Önemli işlemlerde sesli geri bildirim.
- Açık ve anlaşılır durum göstergeleri.
- Yanlışlıkla ayar değiştirmeyi azaltan tasarım.
- Tek dokunuşla özelliği kapatabilme.
- TalkBack uyumluluğu.
- Android yazı boyutu ayarlarına uyumluluk.
- Renk körlüğüne uygun işaretler.
- Azaltılmış hareket desteği.

Araştırılacak ekranlar:

1. Açılış ekranı.
2. İlk kurulum.
3. Açık onay ekranı.
4. Gerekli izinler ekranı.
5. Ana kontrol paneli.
6. Güvenilir kişiler.
7. Yeni güvenilir numara ekleme.
8. Numara bazlı ayarlar.
9. Arama sayısı ve süre ayarları.
10. Hoparlör ve ses ayarları.
11. Otomatik cevaplama uyarı ekranı.
12. Aktif görüşme ekranı.
13. Otomatik cevaplama geçmişi.
14. Sistem sağlık kontrolü.
15. Cihaz uyumluluk kontrolü.
16. Test ve tanılama ekranı.
17. Yardım merkezi.
18. Gizlilik ayarları.
19. Uygulamayı devre dışı bırakma.
20. Uygulama hakkında.

Gerekirse iki arayüz seviyesi araştırılmalıdır:

Senior Mode: Temel işlevlere odaklanan sade arayüz.

Detailed Settings: Cihaz sahibinin onayıyla ayrıntılı yapılandırma yapılabilen arayüz.

Senior Mode, cihaz sahibinin güvenlik ayarlarına veya kapatma düğmesine erişimini engellememelidir.


## Şartname §23
GÖRSEL KİMLİK VE MİKRO ANİMASYONLAR

CALCULASIC ve NUMORIA projelerinden farklı olarak CallBasic bir iletişim ve erişilebilirlik aracıdır.

Bu nedenle görsel efektler güvenlik bildirimlerini ve önemli işlevleri desteklemeli, kullanıcının dikkatini dağıtmamalıdır.

Araştırılacak tasarım bileşenleri:

- Modern uygulama logosu
- Android adaptive icon
- Açık tema
- Koyu tema
- Yüksek kontrast tema
- Büyük yazılı arayüz
- Telefon ve hoparlör ikonları
- İzin durumu göstergeleri
- Üç arama aşamasını gösteren ilerleme animasyonu
- Güvenilir kişi kartları
- Otomatik cevaplama öncesi geri sayım
- Yumuşak tuş etkileşimleri
- Güvenlik durumuna uygun renk ve simgeler

Önemli durumlar yalnızca renkle gösterilmemelidir.

Sistem etkinliği, otomatik cevaplama ve izin sorunları metin ve simgelerle de belirtilmelidir.

Görsel efektler ekran okuyucu kullanımını, dokunma davranışını ve pil tüketimini olumsuz etkilememelidir.


## Şartname §24
EK ÖZELLİKLER KATALOĞU

Aşağıdaki özellikler araştırılacak ancak doğrudan V1.0 kapsamına alınmayacaktır:

- Smart Ring
- Voice Announcement
- Family Favorites
- Büyük aile üyesi arama düğmeleri
- Her kişiye özel arama eşiği
- Her kişiye özel zaman penceresi
- Güvenli ses seviyesi profilleri
- Geçici duraklatma
- Belirli saatlerde etkinleştirme
- Arama hatırlatıcısı
- Cihaz uyumluluk sihirbazı
- İzin sağlık kontrolü
- Yerel tanılama geçmişi
- Ayarların güvenli yedeklenmesi
- Çoklu dil desteği
- Kurulum ve kullanım sihirbazı

Her özellik için:

- Özellik kimliği
- Kullanıcı faydası
- Teknik yapılabilirlik
- Gerekli izinler
- Güvenlik riski
- Android uyumluluğu
- Google Play uyumluluğu
- Tahmini geliştirme karmaşıklığı
- Fiziksel test gereksinimi
- V1.0 önceliği

belirlenmelidir.

WhatsApp, Telegram, Signal, Messenger ve diğer VoIP uygulamalarının otomatik cevaplanması varsayılan V1.0 kapsamı dışındadır.

## TUR019
TUR019_CONTRAST_AUDIT.json; TUR019_PHYSICAL_PLAN.json; TUR019_WARNING_ERROR_MATRIX.json. Belgesel ölçüm native kabul değildir.
