# تقرير فصل كود التطبيق عن مكتبات الطرف الثالث — com.wooya.mobile

- **إجمالي الكلاسات المحللة عبر JADX/DEX**: 38315
- **ملفات Java النظيفة داخل `gradle-scaffold/app/src/main/java/`**: 3523
- **كلاسات R8 المعزولة في `r8-obfuscated-bundles/`**: 6064
- **المكتبات المكتشفة في `build.gradle.kts`**: agora-rtc, appcompat, appsflyer, coil, compose, constraintlayout, core-ktx, coroutines, databinding, firebase-auth, firebase-core, gson, hilt, lifecycle, material, mmkv, okhttp, recyclerview, retrofit, room, viewpager2, work

## 1. حزم التطبيق الأساسية (First-Party)
| الحزمة | عدد الكلاسات |
| --- | ---: |
| First-Party (com.wooya.mobile) | 3296 |

## 2. مكتبات الطرف الثالث والتعتيم (Third-Party & R8)
| المكتبة / المزود | عدد الكلاسات |
| --- | ---: |
| R8 / ProGuard Obfuscated Packages | 16259 |
| Other / Partner Packages | 4506 |
| NetEase IM (NIM) | 3935 |
| AndroidX / Jetpack | 3541 |
| Google / Firebase / Play Services | 3065 |
| Agora RTC / Voice / Video | 922 |
| Kotlin / Coroutines | 878 |
| Networking (OkHttp / Retrofit / Gson) | 589 |
| Sud Gaming / MiniGames | 540 |
| AppsFlyer / Analytics | 439 |
| Media / UI Libraries | 341 |
| Storage (MMKV / Realm / SQLCipher) | 4 |

## 3. إصدارات المكتبات من `META-INF/*.version`
- `androidx.activity:activity` -> `1.13.0`
- `androidx.activity:activity-compose` -> `1.13.0`
- `androidx.activity:activity-ktx` -> `1.13.0`
- `androidx.annotation:annotation-experimental` -> `1.5.0`
- `androidx.appcompat:appcompat` -> `1.7.1`
- `androidx.appcompat:appcompat-resources` -> `1.7.1`
- `androidx.asynclayoutinflater:asynclayoutinflater` -> `1.0.0`
- `androidx.autofill:autofill` -> `1.0.0`
- `androidx.biometric:biometric` -> `1.1.0`
- `androidx.browser:browser` -> `1.4.0`
- `androidx.camera.featurecombinationquery:featurecombinationquery` -> `1.6.1`
- `androidx.camera.viewfinder:viewfinder-core` -> `1.5.1`
- `androidx.camera:camera-camera2` -> `1.6.1`
- `androidx.camera:camera-camera2-pipe` -> `1.6.1`
- `androidx.camera:camera-core` -> `1.6.1`
- `androidx.camera:camera-extensions` -> `1.6.1`
- `androidx.camera:camera-lifecycle` -> `1.6.1`
- `androidx.camera:camera-video` -> `1.6.1`
- `androidx.camera:camera-view` -> `1.6.1`
- `androidx.cardview:cardview` -> `1.0.0`
- `androidx.compose.animation:animation` -> `1.12.0`
- `androidx.compose.animation:animation-core` -> `1.12.0`
- `androidx.compose.foundation:foundation` -> `1.12.0`
- `androidx.compose.foundation:foundation-layout` -> `1.12.0`
- `androidx.compose.material3:material3` -> `1.4.0`
- `androidx.compose.material:material` -> `1.12.0`
- `androidx.compose.material:material-ripple` -> `1.12.0`
- `androidx.compose.runtime:runtime` -> `1.12.0`
- `androidx.compose.runtime:runtime-annotation` -> `1.12.0`
- `androidx.compose.runtime:runtime-retain` -> `1.12.0`
- `androidx.compose.runtime:runtime-saveable` -> `1.12.0`
- `androidx.compose.ui:ui` -> `1.12.0`
- `androidx.compose.ui:ui-geometry` -> `1.12.0`
- `androidx.compose.ui:ui-graphics` -> `1.12.0`
- `androidx.compose.ui:ui-text` -> `1.12.0`
- `androidx.compose.ui:ui-tooling-preview` -> `1.12.0`
- `androidx.compose.ui:ui-unit` -> `1.12.0`
- `androidx.compose.ui:ui-util` -> `1.12.0`
- `androidx.constraintlayout:constraintlayout` -> `2.2.1`
- `androidx.constraintlayout:constraintlayout-compose` -> `1.1.1`
- `androidx.coordinatorlayout:coordinatorlayout` -> `1.1.0`
- `androidx.core:core` -> `1.19.0`
- `androidx.core:core-backported-fixes` -> `1.0.0`
- `androidx.core:core-ktx` -> `1.19.0`
- `androidx.core:core-splashscreen` -> `1.2.0`
- `androidx.core:core-viewtree` -> `1.0.0`
- `androidx.credentials:credentials` -> `1.6.0`
- `androidx.credentials:credentials-play-services-auth` -> `1.6.0`
- `androidx.cursoradapter:cursoradapter` -> `1.0.0`
- `androidx.customview:customview` -> `1.2.0`
- `androidx.customview:customview-poolingcontainer` -> `1.0.0`
- `androidx.databinding:baseAdapters` -> `9.3.2`
- `androidx.databinding:databindingKtx` -> `9.3.2`
- `androidx.databinding:library` -> `9.3.2`
- `androidx.databinding:viewbinding` -> `9.3.2`
- `androidx.datastore:datastore` -> `1.1.7`
- `androidx.datastore:datastore-core` -> `1.1.7`
- `androidx.datastore:datastore-preferences` -> `1.1.7`
- `androidx.datastore:datastore-preferences-core` -> `1.1.7`
- `androidx.documentfile:documentfile` -> `1.0.0`
