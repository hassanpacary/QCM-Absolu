<div style="text-align: center;">
	<h1>JPC APP NAME</h1>
</div>

## I. Introduction

Kotlin base project for JPC app.

- Complete this section with a description of the App ;
- research `wbz.jpc.appname` and replace each iteration with the new package name

- Research and replace `wbz.jpc.appname` in all the project:
    - `namespace` in `androidApp/build.gradle.kts` and `shared/build.gradle.kts` (`.shared` suffix);
    - `applicationId` in `androidApp/build.gradle.kts`;
    - `packageOfResClass` in `shared/build.gradle.kts`;
    - Kotlin packages (Refactor > Rename on the package);
    - `PRODUCT_BUNDLE_IDENTIFIER` in `iosApp/Configuration/Config.xcconfig`.
- Replace the app name `JPC`:
    - `rootProject.name` in `settings.gradle.kts`;
    - `app_name` in `androidApp/src/main/res/values/strings.xml`;
    - `PRODUCT_NAME` in `iosApp/Configuration/Config.xcconfig`.
- Set `TEAM_ID` in `Config.xcconfig` once an Apple developer team is available.
- Run `.\gradlew.bat clean` after renaming or moving the project folder.

## II. Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar.
You can also use these commands and options:

- `./gradlew :androidApp:assembleDebug` run Android App ;
- For iOS app, open the [/iosApp](./iosApp) directory in Xcode and run it from there.

## III. Dev commands & tests

- `.\gradlew.bat ktlintFormat --continue` Rewrite all files in the right format ;
- `.\gradlew.bat ktlintCheck --continue` Check all files format without rewrite them.

- `./gradlew :shared:testAndroidHostTest` run Android tests ;
- `./gradlew :shared:iosSimulatorArm64Test` run IOS tests ;
- `.\gradlew.bat :shared:compileKotlinIosSimulatorArm64` for run IOS compilation tests.

- `.\gradlew.bat ktlintCheck :shared:testAndroidHostTest :shared:compileKotlinIosSimulatorArm64 :androidApp:assembleDebug` Check all files format and test compilation for Android and IOS

## IV. Version guide

Versions follow the `x.y.z` format.

- **x** — major version, breaking changes or full rework ;
- **y** — new feature added ;
- **z** — bug fix or patch.

## V. Commit guideline

### Structure

```
<type>: <50 char max summary>

<75 char max description or list>
```

### Types

- **feat** ;
- **fix** ;
- **chore** ;
- **docs** ;
- **refactor**.
