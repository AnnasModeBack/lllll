package com.annas.grafikmc.model

enum class GrafikSection(val title: String, val badge: String) {
    TOUCH_ANTI_LAG("Bagian 1: Kontrol Layar Licin & Anti-Berat", "4 PRIORITAS"),
    MC_GRAPHICS("Bagian 2: Grafik Minecraft Enteng & Burik Pas", "6 OPSI MC"),
    ANGLE_ENGINE("Bagian 3: Engine Render ANGLE Full & GPU", "3 ENGINE")
}

enum class PresetLevel(val label: String) {
    LOW("Low"),
    SEDANG("Sedang"),
    MAX("Max")
}

enum class ShizukuStatus(val label: String, val detail: String) {
    DISCONNECTED("Shizuku Standby", "Tap Hubungkan untuk sinkronisasi status elemen"),
    CONNECTING("Menghubungkan...", "Memindai binder layanan non-root"),
    CONNECTED("Shizuku Terhubung", "Binder aktif • Profil FF licin siap diterapkan")
}

data class GrafikOption(
    val id: String,
    val number: Int,
    val title: String,
    val description: String,
    val section: GrafikSection,
    val warningTag: String? = null
)

data class McGraphicsProfile(
    val renderScale: Float,
    val textureFilter: String,
    val lodBias: Float,
    val particleBudget: Int,
    val shadowQuality: String,
    val angleMode: String,
    val msaaEnabled: Boolean,
    val hwAaEnabled: Boolean,
    val touchBoostActive: Boolean,
    val lowLatencyQueue: Boolean,
    val dragStabilizer: Boolean,
    val fpsLockActive: Boolean,
    val healthScore: Int
)

data class GrafikState(
    val activePreset: PresetLevel? = null,
    val fpsTarget: Int = 60,
    val shaderSplit: Float = 0.5f,
    val shizukuStatus: ShizukuStatus = ShizukuStatus.DISCONNECTED,
    val toggles: Map<String, Boolean> = defaultOffToggles(),
    val lastStatus: String = "Semua opsi OFF (siap diaktifkan manual)"
) {
    companion object {
        fun defaultOffToggles(): Map<String, Boolean> = allOptions.associate { it.id to false }

        val allOptions: List<GrafikOption> = listOf(
            GrafikOption("touch_boost", 1, "Pelicin Layar (Touch Response Boost)", "Meningkatkan sensitivitas sentuhan & mempercepat respons geser layar tanpa jeda", GrafikSection.TOUCH_ANTI_LAG),
            GrafikOption("low_latency_frame", 2, "Anti-Berat Geser Kamera (Low-Latency Frame)", "Memangkas antrean frame GPU agar gerakan layar mengikuti jari secara instan", GrafikSection.TOUCH_ANTI_LAG),
            GrafikOption("headshot_stabilizer", 3, "Headshot (Aim & Drag Stabilizer)", "Menjaga frame pacing tetap rata saat menarik tombol tembak agar aim tidak tersendat", GrafikSection.TOUCH_ANTI_LAG),
            GrafikOption("fps_lock", 4, "Kunci Performa & Anti-Drop FPS", "Menahan kecepatan CPU/GPU tetap stabil agar layar tidak mendadak berat saat war", GrafikSection.TOUCH_ANTI_LAG),
            GrafikOption("sharp_pixels", 5, "Sharp pixels", "Mematikan blur tekstur agar kotak piksel terlihat tajam, bersih, dan enteng", GrafikSection.MC_GRAPHICS),
            GrafikOption("pixel_angle", 6, "Pixel angle", "Menurunkan skala resolusi render lewat ANGLE agar karakter & map berbentuk piksel burik pas", GrafikSection.MC_GRAPHICS),
            GrafikOption("flat_block", 7, "Tekstur Datar (Flat Block)", "Menyederhanakan detail baju karakter & rumput menjadi blok warna datar ala MC", GrafikSection.MC_GRAPHICS),
            GrafikOption("low_mipmap", 8, "Mipmap Kotak Rendah (Low Mip)", "Memaksa GPU memuat tekstur ukuran terkecil agar beban memori grafis jauh lebih ringan", GrafikSection.MC_GRAPHICS),
            GrafikOption("lod_bias", 9, "Batas jarak tegas (LOD Bias)", "Memangkas detail objek dan vegetasi jarak jauh agar GPU tidak kerja berat", GrafikSection.MC_GRAPHICS),
            GrafikOption("trim_particles", 10, "Pangkas Bayangan & Partikel", "Mengurangi efek bayangan dan ledakan berat supaya layar tetap licin saat ramai efek", GrafikSection.MC_GRAPHICS),
            GrafikOption("angle_full", 11, "ANGLE Graphics Driver (Full)", "Mengalihkan render OpenGL ES ke Vulkan via ANGLE agar lebih stabil & suhu adem", GrafikSection.ANGLE_ENGINE),
            GrafikOption("force_4x_msaa", 12, "Force 4x MSAA", "Penghalus tepi objek (WAJIB matikan agar layar tidak berat & hasil kotak MC maksimal)", GrafikSection.ANGLE_ENGINE, "MATIKAN"),
            GrafikOption("hw_aa", 13, "Penghalus tepi hardware", "Filter penghalus garis GPU (matikan agar render lebih cepat dan geser layar makin enteng)", GrafikSection.ANGLE_ENGINE, "MATIKAN")
        )
    }
}
