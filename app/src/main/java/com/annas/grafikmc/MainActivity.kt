package com.annas.grafikmc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.annas.grafikmc.engine.GrafikEngine
import com.annas.grafikmc.model.ShizukuStatus
import com.annas.grafikmc.ui.screens.GrafikMCScreen
import com.annas.grafikmc.ui.theme.GrafikMCTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GrafikMCTheme {
                val context = this@MainActivity
                val scope = rememberCoroutineScope()
                var state by remember { mutableStateOf(GrafikEngine.loadState(context)) }
                GrafikMCScreen(
                    state = state,
                    onSelectPreset = { preset -> state = GrafikEngine.selectPresetNonDestructive(state, preset) },
                    onSelectFps = { fps -> state = state.copy(fpsTarget = fps) },
                    onToggleOption = { id, enabled ->
                        val nextMap = state.toggles.toMutableMap().apply { put(id, enabled) }
                        state = state.copy(toggles = nextMap, lastStatus = "Diubah manual (belum disimpan ke disk)")
                    },
                    onShaderSplitChange = { split -> state = state.copy(shaderSplit = split) },
                    onConnectShizuku = {
                        scope.launch {
                            state = state.copy(shizukuStatus = ShizukuStatus.CONNECTING, lastStatus = "Menghubungkan Shizuku...")
                            delay(650)
                            state = GrafikEngine.saveState(context, state.copy(shizukuStatus = ShizukuStatus.CONNECTED))
                        }
                    },
                    onSave = { state = GrafikEngine.saveState(context, state) },
                    onReset = { state = GrafikEngine.resetAllOff(context) }
                )
            }
        }
    }
}
