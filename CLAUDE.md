# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build Commands

```bash
# Android
./gradlew :androidApp:assembleDebug
./gradlew :composeApp:assembleDebug

# Desktop
./gradlew :composeApp:run

# Tests (all modules)
./gradlew test

# Single module test
./gradlew :feat:auth:domain:test
./gradlew :core:domain:test

# Build all
./gradlew build
```

`local.properties` must contain `API_KEY=...` — used by BuildKonfig to generate `BuildConfig` in `core:data`.

## Architecture

**Kotlin Multiplatform** targeting Android, iOS, Desktop (JVM). UI via Compose Multiplatform.

### Module Graph

```
androidApp  ──┐
              ├──> composeApp ──> feat:auth:presenter ──> feat:auth:domain
iosApp     ──┘               └──> feat:chat:presenter ──> feat:chat:domain
                                                      └──> feat:chat:db
                                                      └──> feat:chat:data ──> feat:chat:domain

composeApp, feat:*:presenter, core:design, core:presenter  →  core:domain, core:data
```

Core modules:
- **core:domain** — pure Kotlin, no framework deps: `Result<D,E>`, `DataError`, interfaces
- **core:data** — Ktor HTTP client factory, DataStore, Room setup; requires `API_KEY`
- **core:presenter** — `UiText`, `DeviceConfiguration`, `ObserveAsEvents`
- **core:design** — Compose design system: `ShineTheme`, reusable components

Feature modules split into `domain` (interfaces + models) / `data` (impl) / `db` (Room) / `presenter` (UI + ViewModels).

### Convention Plugins (`build-logic/convention`)

Every module uses exactly one plugin as its base:

| Plugin alias | Use case |
|---|---|
| `convention-kmp-library` | Pure KMP (no Compose) — e.g. `core:domain`, `feat:*:domain` |
| `convention-cmp-library` | KMP + Compose — e.g. `core:design`, `core:presenter` |
| `convention-cmp-feature` | Feature UI modules — adds Koin, Navigation, Lifecycle on top of cmp-library |
| `convention-cmp-application` | `composeApp` |
| `convention-android-application` + `convention-android-application-compose` | `androidApp` |
| `convention-buildkonfig` | Adds BuildKonfig (API_KEY) to a module |
| `convention-room` | Adds Room + KSP to a module |

### Namespace / Package Naming

Namespaces and package names are **auto-derived from the Gradle module path** by `PathUtil.kt`:
- Module `:feat:auth:presenter` → package `ru.nb.feat.auth.presenter`
- Do not set `namespace` manually in `build.gradle.kts` for library modules.

### Source Set Hierarchy

Custom hierarchy (defined in `HierarchyTemplate.kt`):
```
common
├── mobile (Android + iOS)
│   └── ios
└── native → apple → ios / macos
```

**`jvmCommon` is intentionally absent** (AGP 9.0 conflict). Modules that need Android + Desktop JVM code sharing must explicitly call `androidMain.dependsOn(jvmCommonMain)` — do not add `jvmCommon` to the global hierarchy.

### Error Handling

Use `Result<D, E : Error>` from `core:domain` everywhere — no exceptions for business logic. Map errors to `DataError.Remote` / `DataError.Local` in the data layer; map to `UiText` in presenters.

### Dependency Injection

Koin throughout. Feature modules register their own Koin modules; `composeApp` aggregates them via `initKoin()`. Use `koinViewModel()` in Composables.
