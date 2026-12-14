# SECURITY/PRIVACY_CANON.md

Durum: DRAFT / araştırma tamamlanmadı. Şartname kapsamı; doğrulanmış uygulama davranışı değildir.

## Şartname §25
GÜVENLİK, GİZLİLİK VE YEREL VERİ YÖNETİMİ

CallBasic mümkün olan en az Android izniyle çalışmalıdır.

Temel işlevler için kullanıcı hesabı oluşturma zorunluluğu bulunmamalıdır.

Uygulamanın çalışma mantığı yerel ve deterministik olmalıdır.

Bir yapay zekâ dil modeli aramanın cevaplanıp cevaplanmayacağına karar vermemelidir.

Araştırılacak veri kategorileri:

- İzinli numaralar
- Kişi adları
- Otomatik cevaplama tercihleri
- Arama sayaçları
- Sınırlı tanılama olayları
- İzin durumu
- Uyumluluk ayarları
- Açık onay kayıtları

Veri minimizasyonu temel ilke olacaktır.

Gerçek çağrı içeriği ve mikrofon sesi kaydedilmemelidir.

Kişisel veriler bulut sunucularına, yapay zekâ API'lerine, analitik hizmetlerine veya reklam ağlarına aktarılmamalıdır.

Hassas veriler uygulama loglarında açık olarak bulunmamalıdır.

Yedekleme ve geri yükleme işlemlerinde güvenilir kişi izinlerinin başka bir cihazda kendiliğinden etkinleşmesi engellenmelidir.

Uygulama kaldırılıp yeniden kurulduğunda otomatik cevaplama için yeniden açık onay alınmalıdır.

İlgili KVKK, GDPR ve haberleşme gizliliği konuları güncel resmî kaynaklardan araştırılmalıdır.

## TUR020 ek
DATA_RETENTION_POLICY.json, TUR020_LEGAL_MATRIX.json, TUR020_RECOVERY_MATRIX.json; SEC04 OPEN.
