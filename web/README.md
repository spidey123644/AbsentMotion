# AbsentMotion Web — browser port foundation

This branch adds a Kotlin Multiplatform + Compose WebAssembly target to the AbsentMotion fork. `wasmJsBrowserDistribution` builds the browser bundle.

## Build
From repository root: `./gradlew -p web wasmJsBrowserDistribution`.

## Current status
The WebAssembly target compiles and produces a browser bundle. The current UI is an early editor-shell proof of concept with a password screen and timeline layout. It does NOT yet reuse the original shared editor scene/state or C++/Skia engine; media import, effects, keyframes, audio and export are not implemented. This is not feature parity with the native app.

The password screen is client-side only and is not secure authentication. Preserve upstream NOTICE and LICENSE.
