package com.messengram.patches.example

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.resourcePatch
import com.messengram.patches.shared.Constants.COMPATIBILITY_INSTAGRAM

/**
 * EXAMPLE PATCH — template only, does nothing.
 *
 * Copy this file to `patches/src/main/kotlin/com/messengram/patches/<yourpatch>/YourPatch.kt`,
 * rename the val, and fill in your fingerprint / execute block.
 * Delete this file when you no longer need it.
 *
 * Docs: https://github.com/MorpheApp/morphe-patcher
 * Library helpers: `app.morphe.util.*` (DOM, bytecode, references).
 */

// ---------------------------------------------------------------------------
// 1) Bytecode patch (most common) — find a method by fingerprint, hook it.
// ---------------------------------------------------------------------------

/*
import app.morphe.patcher.fingerprint
import app.morphe.patcher.patch.Fingerprint
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import com.android.tools.smali.dexlib2.Opcode

// A fingerprint locates the target method in the APK's dex.
// Fill in strings / opcodes / accessFlags after inspecting the APK
// (e.g. with jadx or apktool) for the version you target.
private val exampleFingerprint = fingerprint {
    strings = listOf("some_unique_string_in_target_method")
    // opcodes = listOf(Opcode.CONST_STRING, Opcode.INVOKE_VIRTUAL)
    // accessFlags = listOf(AccessFlags.PUBLIC)
}

@Suppress("unused")
val exampleBytecodePatch = bytecodePatch(
    name = "Example bytecode patch",
    description = "Template — replace with your own patch. Disabled by default.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_INSTAGRAM)

    execute {
        // exampleFingerprint.methodOrThrow
        //     .addInstruction(0, "invoke-static { p0 }, Lcom/messengram/extension/Entry;->yourHook()V")
        // Or use addInstructions(...) for multi-line smali.
        // See Messengram's git history for real examples of addInstruction usage.
    }
}
*/

// ---------------------------------------------------------------------------
// 2) Resource patch — edit AndroidManifest.xml / res/values/strings.xml etc.
// ---------------------------------------------------------------------------

@Suppress("unused")
val exampleResourcePatch = resourcePatch(
    name = "Example resource patch",
    description = "Template — replace with your own patch. Disabled by default.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_INSTAGRAM)

    execute {
        // Example: rename the app label in strings.xml
        // document("res/values/strings.xml").use { document ->
        //     // walk DOM, find <string name="app_name">, set textContent
        // }
        // Example: edit AndroidManifest.xml
        // document("AndroidManifest.xml").use { document ->
        //     document.documentElement.setAttribute("package", "com.example.newpkg")
        // }
    }
}
