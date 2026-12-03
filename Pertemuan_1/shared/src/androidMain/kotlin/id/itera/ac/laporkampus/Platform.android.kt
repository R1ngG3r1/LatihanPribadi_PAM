package id.itera.ac.laporkampus

import android.os.Build

actual fun getPlatform(): String = "Android ${Build.VERSION.SDK_INT}"