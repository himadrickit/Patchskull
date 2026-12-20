group = "com.messengram"

patches {
    about {
        name = "Patch Skeleton"
        description = "Empty Morphe patches skeleton extracted from Messengram. Add your own patches under patches/src/main/kotlin/com/messengram/patches/."
        source = "https://github.com/himadrickit/Messengram"
        author = "Patch Skeleton"
        contact = "na"
        website = "na"
        license = "GPLv3"
    }
}

dependencies {
    // Provides app.morphe.util.* helpers (DOM, bytecode, references) used by the patches.
    implementation(libs.morphe.patches.library)
}

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xcontext-parameters")
    }
}
