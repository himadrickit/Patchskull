# patch — Messengram skeleton (patches stripped)

An empty Morphe patcher project extracted from
[Messengram](https://github.com/himadrickit/Messengram). The extension runtime
and build pipeline are intact; **all real patches were removed** so you can
write your own from scratch.

## What's here

```
patch/
├── build.sh               # patch pipeline: Gradle → .mpp → apply to APK → Messengram.apk
├── check.sh               # skeleton integrity check
├── fetch-tools.sh         # downloads Morphe CLI + APKEditor into tools/
├── settings.gradle.kts    # applies the app.morphe.patches Gradle plugin
├── gradle/                # wrapper + version catalog (morphe-patches-library)
├── extensions/            # injected runtime (Java) — kept as-is from Messengram
│   └── extension/         #   Entry, Block, ResponseFilter, Hiders, Config, …
├── patches/               # ← where YOUR patches go
│   ├── build.gradle.kts   #   patches { about { … } } metadata
│   └── src/main/kotlin/com/messengram/patches/
│       ├── shared/Constants.kt        # extension paths + Compatibility target
│       └── example/ExamplePatch.kt    # commented bytecode/resource templates
├── scripts/               # dex compression / png optimization helpers
└── tests/                 # extension-only regression tests (python)
```

## What was removed

Everything under `patches/src/main/kotlin/**` except `shared/Constants.kt`
(kept: `EXTENSION`, `EXTENSION_PACKAGE`, `COMPATIBILITY_INSTAGRAM`) plus a
commented template in `example/ExamplePatch.kt`. Removed patches included
Clone, AppLock, DebugBridge, Branding, NetworkBlock, Animations,
RemovePermissions, BackHistory/Background/SettingsEntryPoint/ThemePicker,
SignatureCheckBypass, NotesTray and PopupHiding — recover any of them from
Messengram's git history if you need one.

Also dropped: `Readme.md`, `CHANGELOG.md`, `check.sh`'s old per-patch assertions,
and the three tests that asserted on deleted patch sources
(`test_rename_compat`, `test_messaging_restore`, `test_release_version`).

## Writing a patch

1. Copy `patches/src/main/kotlin/com/messengram/patches/example/ExamplePatch.kt`
   to e.g. `patches/src/main/kotlin/com/messengram/patches/mypatch/MyPatch.kt`.
2. Uncomment the `bytecodePatch { … }` (or `resourcePatch { … }`) block and
   fill in your fingerprint — inspect the target APK with jadx/apktool to find
   anchor strings/opcodes.
3. Runtime helpers live in `extensions/extension/` (Java). Your patch can hook
   into them, e.g. `invoke-static { … }, Lcom/messengram/extension/Entry;->…`.
4. Bump compatibility in `shared/Constants.kt` if you target a different app.

## Building

```bash
./fetch-tools.sh                 # Morphe CLI + APKEditor → tools/
mise run exdeps                  # Android SDK + deps (or install manually)
./build.sh <instagram.apk|.apkm> # → Messengram.apk
```

Requires JDK 21, Android SDK, and GitHub Packages credentials for the Morphe
Gradle plugin (`GITHUB_TOKEN` / `gpr.user`+`gpr.key`, see `.env.example`).

Convenience tasks (with [mise](https://mise.jdx.dev)): `mise run build`,
`mise run release`, `mise run check`, `mise run clean`.

## Tests

```bash
python3 -m unittest discover -s tests
```

Only `test_response_filter.py` was kept — it compiles and exercises the
extension's `ResponseFilter`/`JsonContentFilter` and doesn't depend on patches.
