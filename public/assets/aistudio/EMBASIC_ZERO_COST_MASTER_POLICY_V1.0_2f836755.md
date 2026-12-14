# EMBASIC ZERO COST & SERVERLESS MASTER POLICY V1.0
## Bütün EMBASIC ve EMBASIC GAMES projeleri için bağlayıcı mimari talimat

### 1. Temel hedef

Uygulamanın zorunlu aylık ve yıllık işletme maliyeti sıfır olmalıdır.

Uygulama özel bir sunucuya, VPS/VDS hizmetine, ücretli API'ye, haricî veri tabanına veya bulut altyapısına bağımlı olmamalıdır.

### 2. Offline First ve Local First

- Temel işlevlerin tamamı cihaz üzerinde çalışmalıdır.
- Bütün hesaplama ve karar algoritmaları yerel olarak yürütülmelidir.
- Kullanıcı verileri varsayılan olarak cihaz üzerinde saklanmalıdır.
- Bilgi kanonları ve gerekli referans veri setleri uygulamayla birlikte dağıtılabilmelidir.
- Kullanıcı hesabı oluşturulması zorunlu olmamalıdır.
- İnternet bağlantısının kesilmesi temel özellikleri engellememelidir.

### 3. Yapay zekâ bağımsızlığı

Yapay zekâ uygulamanın araştırılması, tasarlanması, geliştirilmesi ve test edilmesi için kullanılacaktır.

Uygulamanın normal çalışması için Gemini, OpenAI, Claude, DeepSeek veya başka bir ücretli yapay zekâ API'sine ihtiyaç duyulmamalıdır.

Mümkün olan bütün işlevler deterministik algoritmalarla gerçekleştirilmelidir.

### 4. Yerel teknik altyapı

Öncelikli teknoloji adayları:

- Kotlin ve Native Android
- Jetpack Compose
- Room / SQLite
- DataStore
- Yerel JSON ve binary veri setleri
- Android Keystore
- Android Canvas
- AGSL ve RuntimeShader
- Yerel algoritma motorları
- Cihaz üzerinde çalışan ses ve VFX motorları

Ücretsiz, açık kaynaklı ve ticari kullanıma uygun bağımlılıklar tercih edilmelidir. Lisans koşulları doğrulanmalıdır.

### 5. Yasak zorunlu bağımlılıklar

Aşağıdaki hizmetler uygulamanın temel çalışması için zorunlu hale getirilemez:

- Ücretli sunucu
- Ücretli bulut depolama
- Ücretli veri tabanı
- Ücretli yapay zekâ API'si
- Ücretli kullanıcı doğrulama sistemi
- Ücretli analiz servisi
- Ücretli CDN
- Sürekli ücret gerektiren lisans
- Haricî sunucuda yürütülen temel oyun veya uygulama algoritmaları

Ücretsiz kullanım kotası sunan bulut servisleri de gelecekte ücretli hale gelme ihtimali nedeniyle zorunlu altyapı olarak seçilmemelidir.

### 6. Reklam istisnası

Kullanıcı tarafından reklam gösterimi onaylanan projelerde AdMob veya uygun reklam sağlayıcıları kullanılabilir.

Reklam motoru uygulamanın temel işlevlerinden bağımsız olmalıdır.

- İnternet yoksa reklam gösterilmez.
- Reklam yüklenemezse kullanıcı bekletilmez.
- Reklam ağı kapatılırsa uygulama çalışmaya devam eder.
- Reklam SDK'sı bağımsız olarak devre dışı bırakılabilir.
- Reklam izlemek temel özellikler için zorunlu değildir.
- Kullanıcının hassas verileri reklam hedeflemesinde kullanılmaz.

### 7. Veri yedekleme ve eşitleme

Öncelikli seçenekler:

- Yerel şifreli yedekleme
- Dosya dışa aktarma ve içe aktarma
- Bluetooth
- Wi-Fi Direct
- Yerel ağ üzerinden yetkilendirilmiş eşitleme
- Kullanıcı tarafından yönetilen isteğe bağlı dosya paylaşımı

Ücretli sunucu gerektiren gerçek zamanlı uzaktan eşitleme temel ürün kapsamına dahil edilmemelidir.

### 8. Araştırma ve geliştirme altyapısı

ChatGPT, Google AI Studio, Google Drive ve GitHub geliştirme ve araştırma ortamları olarak kullanılabilir.

Ancak yayımlanan uygulamanın çalışması bu platformlara bağımlı olmamalıdır.

Mevcut abonelikler dışında ek ücret gerektiren geliştirme hizmetleri kullanıcı onayı olmadan kullanılmamalıdır.

### 9. Maliyet denetimi

Her araştırma ve geliştirme turunda aşağıdaki maliyetler ayrı ayrı değerlendirilecektir:

- Aylık sunucu maliyeti
- Yıllık sunucu maliyeti
- API maliyeti
- Veri tabanı maliyeti
- Depolama maliyeti
- Lisans maliyeti
- CI/CD maliyeti
- Dağıtım maliyeti

Tek seferlik ve isteğe bağlı maliyetler, zorunlu işletme maliyetlerinden ayrı gösterilecektir.

### 10. ZERO COST ACCEPTANCE GATE

Nihai ürün aşağıdaki kabul koşullarına tabi olacaktır:

- Zorunlu özel sunucu sayısı: 0
- Zorunlu ücretli API sayısı: 0
- Zorunlu bulut veri tabanı sayısı: 0
- Zorunlu kullanıcı aboneliği: 0
- Zorunlu aylık altyapı maliyeti: 0 TL
- Zorunlu yıllık altyapı maliyeti: 0 TL
- Temel çevrimdışı işlevlerin kabul oranı: %100

Bu koşullar gerçek test ve bağımlılık denetimleriyle doğrulanmadan ZERO_COST_VERIFIED statüsü verilmemelidir.

İstisna gerektiren özellikler açıkça raporlanmalı ve kullanıcı onayı alınmadan zorunlu ürün kapsamına eklenmemelidir.

Bu politika mevcut ve gelecekteki bütün EMBASIC ve EMBASIC GAMES projeleri için geçerlidir.
