# Grafik MC v3.3.0-mc

Upgrade penuh dari v3.2 tanpa menghapus satu pun file atau aset lama:
- Mempertahankan `live_shader_preview.png`, ikon HD, `AndroidManifest.xml` (di `app/src/main/` dan `app/src/main/res/`), 13 toggle (default OFF), preset non-destruktif, radar Shizuku, dan telemetri live.
- Memperbaiki error sintaks YAML di `.github/workflows/android-ci.yml` dengan memisahkan `Print Failure Summary` (`if: failure()`) dan menghapus ekspresi shell `PIPESTATUS` yang bermasalah di blok `run:`.
- Menambahkan `GrafikEngine.verifyCiWorkflowReady()` dan bump ke `versionCode = 33` (`grafik_mc_prefs_v33`).
