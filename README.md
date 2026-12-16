# compose-paged-list

Jetpack Compose paged list helpers: `PagedColumn`, `PagedGrid`, shared `PagedState`, and load-more scaffolding.

## Modules

| Module | Purpose |
|--------|---------|
| `:paged` | Library (`io.github.suzy.paged`) |
| `:app` | Sample app (column + grid demos) |

## Run sample

```bash
./gradlew :app:installDebug
```

## Local dependency

```kotlin
// settings.gradle.kts
include(":paged")
project(":paged").projectDir = file("../compose-paged-list/paged")

// app/build.gradle.kts
implementation(project(":paged"))
```

## Usage

```kotlin
PagedColumn(
    state = pagedState,
    onLoadMore = { viewModel.loadMore() },
) { item ->
    /* item UI */
}

PagedGrid(
    state = pagedState,
    columns = GridCells.Fixed(2),
    onLoadMore = { viewModel.loadMore() },
) { item ->
    /* item UI */
}
```

## Tests

```bash
./gradlew :paged:connectedDebugAndroidTest
./gradlew :app:connectedDebugAndroidTest
```

## License

Apache License 2.0
