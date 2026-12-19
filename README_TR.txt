CleanTooltip - Minecraft 1.21.11 / Fabric

Bu klasör hazır mod .jar dosyası değil, modun kaynak projesidir.

Ne yapar?
- "When in Main Hand", "Attack Damage" ve "Attack Speed" satırlarını gizler.
- Item ID, Rarity, Durability, Source ve Minecraft teknik satırlarını gizler.
- Diğer açıklama/lore satırlarını (ör. sunucu fiyatı) korumaya çalışır.
- İstemci taraflıdır; sunucuya kurulum gerekmez.

Derlemek için:
1. Java 21 ve Gradle 9.x kurulu olmalı.
2. Bu klasörde terminal aç.
3. `gradle build` komutunu çalıştır.
4. Oluşan jar: build/libs/CleanTooltip-1.0.0.jar
5. Jar dosyasını Minecraft 1.21.11 Fabric profilinin mods klasörüne koy.
6. Fabric API'nin de mods klasöründe kurulu olması gerekir.

Not: İlk derlemede Gradle, Minecraft/Fabric bağımlılıklarını internetten indirir.
Bu proje bu ortamda derlenip test edilemedi; gerçek sunucu tooltip'leri farklı metinler
kullanıyorsa filtreyi güncellemek gerekebilir.
