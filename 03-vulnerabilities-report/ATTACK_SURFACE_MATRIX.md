# Attack Surface & ADB Verification Matrix — com.wooya.mobile

- **Exported Non-Launcher Components**: 17
- **Unprotected (Missing android:permission)**: 11
- **Custom Deep-Link URIs**: 9
- **WebView JS Bridges**: 8

## 1. Exported Component Surface Table
| Risk | Type | Component | Permission | Deep Links / Actions |
| --- | --- | --- | --- | --- |
| HIGH | `service` | `com.netease.nimlib.mixpush.fcm.FCMTokenService` | `(none)` | `com.google.firebase.INSTANCE_ID_EVENT` |
| HIGH | `receiver` | `com.appsflyer.MultipleInstallBroadcastReceiver` | `(none)` | `com.android.vending.INSTALL_REFERRER` |
| HIGH | `activity` | `com.facebook.CustomTabActivity` | `(none)` | `fb603494626859624://*/`, `fbconnect://cct.com.wooya.mobile/` |
| HIGH | `activity` | `com.wooya.mobile.ui.RoomNotificationActivity` | `(none)` | `com.wooya.mobile.ui.EmptyActivity`, `android.intent.action.VIEW` |
| HIGH | `activity` | `com.wooya.mobile.ui.launch.activity.SplashActivity` | `(none)` | `juxiao://*/`, `https://ligolive.app/`, `https://*/`, `https://beta.wooyalive.vchat-onlie.com/front/share/share.html`, `https://ligo.vchat-onlie.com/front/share/share.html` |
| HIGH | `service` | `com.wooya.mobile.service.DaemonService` | `(none)` | - |
| HIGH | `activity` | `com.wooya.mobile.room.activity.ADBTestActivity` | `(none)` | - |
| HIGH | `activity` | `com.wooya.mobile.reciever.FcmJumpActivity` | `(none)` | `ligo_firebase` |
| LOW | `receiver` | `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `com.google.android.c2dm.permission.SEND` | `com.google.android.c2dm.intent.RECEIVE` |
| HIGH | `activity` | `com.google.firebase.auth.internal.GenericIdpActivity` | `(none)` | `genericidp://firebase.auth/` |
| HIGH | `activity` | `com.google.firebase.auth.internal.RecaptchaActivity` | `(none)` | `recaptcha://firebase.auth/` |
| HIGH | `activity` | `com.facebook.accountkit.ui.AccountKitEmailRedirectActivity` | `(none)` | - |
| LOW | `receiver` | `com.google.android.play.core.assetpacks.SessionStateBroadcastReceiver` | `android.permission.INSTALL_PACKAGES` | `com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE` |
| LOW | `service` | `androidx.work.impl.background.systemjob.SystemJobService` | `android.permission.BIND_JOB_SERVICE` | - |
| LOW | `receiver` | `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `android.permission.DUMP` | `androidx.work.diagnostics.REQUEST_DIAGNOSTICS` |
| LOW | `service` | `com.google.android.gms.auth.api.signin.RevocationBoundService` | `com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION` | - |
| LOW | `receiver` | `androidx.profileinstaller.ProfileInstallReceiver` | `android.permission.DUMP` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE` |

## 2. Ready-to-Run ADB Verification Commands
### 1. [HIGH] `service` — `com.netease.nimlib.mixpush.fcm.FCMTokenService`
- **Permission**: `(none)`
```bash
adb shell am startservice -n "com.wooya.mobile/com.netease.nimlib.mixpush.fcm.FCMTokenService" -a "com.google.firebase.INSTANCE_ID_EVENT"
```

### 2. [HIGH] `receiver` — `com.appsflyer.MultipleInstallBroadcastReceiver`
- **Permission**: `(none)`
```bash
adb shell am broadcast -n "com.wooya.mobile/com.appsflyer.MultipleInstallBroadcastReceiver" -a "com.android.vending.INSTALL_REFERRER"
```

### 3. [HIGH] `activity` — `com.facebook.CustomTabActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "fb603494626859624://test/" "com.wooya.mobile"
```

### 4. [HIGH] `activity` — `com.wooya.mobile.ui.RoomNotificationActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.wooya.mobile/com.wooya.mobile.ui.RoomNotificationActivity"
```

### 5. [HIGH] `activity` — `com.wooya.mobile.ui.launch.activity.SplashActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "juxiao://test/" "com.wooya.mobile"
```

### 6. [HIGH] `service` — `com.wooya.mobile.service.DaemonService`
- **Permission**: `(none)`
```bash
adb shell am startservice -n "com.wooya.mobile/com.wooya.mobile.service.DaemonService"
```

### 7. [HIGH] `activity` — `com.wooya.mobile.room.activity.ADBTestActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.wooya.mobile/com.wooya.mobile.room.activity.ADBTestActivity"
```

### 8. [HIGH] `activity` — `com.wooya.mobile.reciever.FcmJumpActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.wooya.mobile/com.wooya.mobile.reciever.FcmJumpActivity"
```

### 9. [LOW] `receiver` — `com.google.firebase.iid.FirebaseInstanceIdReceiver`
- **Permission**: `com.google.android.c2dm.permission.SEND`
```bash
adb shell am broadcast -n "com.wooya.mobile/com.google.firebase.iid.FirebaseInstanceIdReceiver" -a "com.google.android.c2dm.intent.RECEIVE"
```

### 10. [HIGH] `activity` — `com.google.firebase.auth.internal.GenericIdpActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "genericidp://firebase.auth/" "com.wooya.mobile"
```

### 11. [HIGH] `activity` — `com.google.firebase.auth.internal.RecaptchaActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "recaptcha://firebase.auth/" "com.wooya.mobile"
```

### 12. [HIGH] `activity` — `com.facebook.accountkit.ui.AccountKitEmailRedirectActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.wooya.mobile/com.facebook.accountkit.ui.AccountKitEmailRedirectActivity"
```

### 13. [LOW] `receiver` — `com.google.android.play.core.assetpacks.SessionStateBroadcastReceiver`
- **Permission**: `android.permission.INSTALL_PACKAGES`
```bash
adb shell am broadcast -n "com.wooya.mobile/com.google.android.play.core.assetpacks.SessionStateBroadcastReceiver" -a "com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE"
```

### 14. [LOW] `service` — `androidx.work.impl.background.systemjob.SystemJobService`
- **Permission**: `android.permission.BIND_JOB_SERVICE`
```bash
adb shell am startservice -n "com.wooya.mobile/androidx.work.impl.background.systemjob.SystemJobService"
```

### 15. [LOW] `receiver` — `androidx.work.impl.diagnostics.DiagnosticsReceiver`
- **Permission**: `android.permission.DUMP`
```bash
adb shell am broadcast -n "com.wooya.mobile/androidx.work.impl.diagnostics.DiagnosticsReceiver" -a "androidx.work.diagnostics.REQUEST_DIAGNOSTICS"
```

### 16. [LOW] `service` — `com.google.android.gms.auth.api.signin.RevocationBoundService`
- **Permission**: `com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION`
```bash
adb shell am startservice -n "com.wooya.mobile/com.google.android.gms.auth.api.signin.RevocationBoundService"
```

### 17. [LOW] `receiver` — `androidx.profileinstaller.ProfileInstallReceiver`
- **Permission**: `android.permission.DUMP`
```bash
adb shell am broadcast -n "com.wooya.mobile/androidx.profileinstaller.ProfileInstallReceiver" -a "androidx.profileinstaller.action.INSTALL_PROFILE"
```

## 3. Exposed WebView `@JavascriptInterface` Bridges
- `com/wooya/mobile/room/dialog/RoomActivityDialog.java`: `window.androidJsObj` -> `activeJSInterface`
- `com/wooya/mobile/room/dialog/RoomActivityDialog.java`: `window.LigoLiveAndroid` -> `activeJSInterface`
- `com/wooya/mobile/ui/web/activity/BaseWebViewActivity.java`: `window.androidJsObj` -> `p2()`
- `com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`: `window.androidJsObj` -> `ligoGameJsInterface`
- `com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`: `window.LigoLiveAndroid` -> `ligoGameJsInterface`
- `com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`: `window.androidJsObj` -> `activeJSInterface`
- `com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`: `window.LigoLiveAndroid` -> `activeJSInterface`
- `com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`: `window.androidJsObj` -> `ub5Var`
