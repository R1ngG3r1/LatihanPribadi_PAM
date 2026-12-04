package id.itera.ac.laporkampus

import platform.UIKit.UIDevice

actual fun getPlatform(): String =
    UIDevice.currentDevice.systemName()