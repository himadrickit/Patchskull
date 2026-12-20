package com.messengram.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

/**
 * Skeleton constants — edit these for your own patches.
 *
 * This file is the ONLY shared file kept from Messengram.
 * All real patch implementations were removed; see
 * `example/ExamplePatch.kt` for a template to copy.
 */
object Constants {
    /** Root descriptor of the compiled extension classes. */
    const val EXTENSION_PACKAGE = "Lcom/messengram/extension"

    /** Path to the compiled extension bundle, shared by every patch. */
    const val EXTENSION = "extensions/extension.mpe"

    // TODO: point this at the app you are patching.
    // Kept as Instagram so the skeleton builds against the same target
    // Messengram used. Change name/packageName/appIconColor as needed.
    val COMPATIBILITY_INSTAGRAM = Compatibility(
        name = "Instagram",
        packageName = "com.instagram.android",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFC483C,
        // version = null targets the latest known build and every future one.
        targets = listOf(
            AppTarget(version = null),
        ),
    )
}
