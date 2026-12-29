// SPDX-License-Identifier: AGPL-3.0-or-later
// SPDX-FileCopyrightText: 2026 Jareer Abdullah

package app.concat.editor.ui.settings

import android.content.Context
import android.content.res.Configuration
import android.os.LocaleList
import java.util.Locale

/** Forces Simplified Chinese on every context, regardless of the system language. */
object AppLanguage {
    private val chinese = LocaleList.forLanguageTags("zh-Hans")

    fun wrap(base: Context): Context {
        val config = Configuration(base.resources.configuration).apply { setLocales(chinese) }
        return base.createConfigurationContext(config)
    }

    @Suppress("DEPRECATION")
    fun apply(app: Context) {
        Locale.setDefault(Locale.SIMPLIFIED_CHINESE)
        val config = Configuration(app.resources.configuration).apply { setLocales(chinese) }
        app.resources.updateConfiguration(config, app.resources.displayMetrics)
    }
}
