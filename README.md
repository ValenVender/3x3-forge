# x_supertools (Forge port)

Versi Forge dari mod `x_supertools` (awalnya NeoForge, hasil MCreator).
Tools di sini **langsung kuat begitu di-craft** — tidak perlu di-enchant dulu.

## Isi mod
5 tool: Pickaxe, Axe, Shovel, Hoe, Sword — semua pakai tier custom
`SUPER_TOOLS` (di `SuperToolsTier.java`) dengan stat di atas Netherite:
- Mining level 6 (bisa mining semua block termasuk yang butuh Netherite tool)
- Durability 3000
- Mining speed 12.0
- Attack damage bonus 5.0 (base)
- Enchantability 20
- Bahan reparasi: Netherite Ingot

Resep crafting **sama seperti mod asli** (Crying Obsidian + Stick), tidak diubah.

## Kenapa saya tidak bisa compile-kan langsung jadi .jar
Environment saya tidak punya akses internet, jadi tidak bisa mengunduh
library Forge/Minecraft (~200-300MB) yang dibutuhkan Gradle untuk build.
Jadi yang saya kirim adalah **source project lengkap**, tinggal kamu build sendiri.

## Cara build (butuh internet & JDK 21)

1. Install **JDK 21** kalau belum ada.
2. Buka folder project ini di **IntelliJ IDEA** (disarankan) atau **Eclipse**.
   - Kalau pakai IntelliJ: File → Open → pilih folder ini → biarkan Gradle sync
     (ini akan otomatis download Gradle wrapper + Forge 1.21.1-52.1.0).
   - Kalau lewat command line dan sudah punya Gradle terinstall global:
     ```
     gradle wrapper --gradle-version 8.8
     ./gradlew build
     ```
3. Setelah build selesai, file jar ada di:
   ```
   build/libs/x_supertools-2.0-forge.jar
   ```
4. Taruh jar itu di folder `mods` instance Minecraft Forge 1.21.1 (Forge 52.1.0+) kamu.

## Kalau mau uji coba cepat tanpa build jar
Jalankan `./gradlew runClient` dari root project — ini akan langsung
membuka Minecraft dengan mod ini ter-load, tanpa perlu install manual.

## File penting
- `src/main/java/net/racxus/xsupertools/XSupertoolsMod.java` — entry point mod
- `src/main/java/net/racxus/xsupertools/SuperToolsTier.java` — stat tool (ubah di sini kalau mau lebih/kurang kuat)
- `src/main/java/net/racxus/xsupertools/XSupertoolsModItems.java` — registrasi 5 item tool
- `src/main/java/net/racxus/xsupertools/XSupertoolsModTabs.java` — creative tab
- `src/main/resources/META-INF/mods.toml` — metadata mod
- `src/main/resources/assets/x_supertools/` — texture, model, lang (dipakai ulang dari mod asli)
- `src/main/resources/data/x_supertools/recipe/` — resep crafting (dipakai ulang dari mod asli)
