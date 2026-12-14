# Flat Upload Pack — Project Config & Manifest (com.wooya.mobile)

## 1. Entry Points Summary
- **Package ID**: `com.wooya.mobile`
- **Launcher Activity**: `com.wooya.mobile.ui.launch.activity.SplashActivity`
- **App Theme**: `@style/MyMaterialTheme`
- **Activities (189)**: `com.wooya.mobile.ui.launch.activity.SplashActivity`, `com.wooya.mobile.base.activity.BaseFragmentPageActivity`, `com.wooya.mobile.reciever.FcmJumpActivity`, `com.wooya.mobile.room.activity.ADBTestActivity`, `com.wooya.mobile.room.activity.RoomFrameActivity`, `com.wooya.mobile.room.activity.RoomFrameLoopActivity`, `com.wooya.mobile.room.audio.activity.MusicPlayerListActivity`, `com.wooya.mobile.room.audio.activity.ScanLocalMusicListActivity`, `com.wooya.mobile.room.avroom.activity.AudioRoomBlackListActivity`, `com.wooya.mobile.room.avroom.activity.CustomRoomBackgroundActivity`, `com.wooya.mobile.room.avroom.activity.MainPersonalChatActivity`, `com.wooya.mobile.room.avroom.activity.RoomCardSettingsActivity`, `com.wooya.mobile.room.avroom.activity.RoomFinishedActivity`, `com.wooya.mobile.room.avroom.activity.RoomInviteActivity`, `com.wooya.mobile.room.avroom.activity.RoomManagerListActivity`, `com.wooya.mobile.room.avroom.activity.RoomPersonalChatDialog`, `com.wooya.mobile.room.avroom.activity.RoomPlayTipActivity`, `com.wooya.mobile.room.avroom.activity.RoomSelectBackgroundActivity`, `com.wooya.mobile.room.avroom.activity.RoomSelectMicBgActivity`, `com.wooya.mobile.room.avroom.activity.RoomSettingsActivity`, `com.wooya.mobile.room.avroom.activity.RoomTopicActivity`, `com.wooya.mobile.room.avroom.activity.TeamChatActivity`, `com.wooya.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity`, `com.wooya.mobile.room.avroom.activity.VideoRoomSettingActivity`, `com.wooya.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity`

## 2. `AndroidManifest.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:versionCode="1080403"
    android:versionName="1.8.4.3"
    android:installLocation="0"
    android:compileSdkVersion="37"
    android:compileSdkVersionCodename="17"
    android:requiredSplitTypes="base__abi,base__density"
    android:splitTypes=""
    package="com.wooya.mobile"
    platformBuildVersionCode="37"
    platformBuildVersionName="17">
  <uses-sdk android:minSdkVersion="29" android:targetSdkVersion="36" />
  <queries>
    <intent>
      <action android:name="android.media.action.IMAGE_CAPTURE" />
    </intent>
    <intent>
      <action android:name="android.intent.action.GET_CONTENT" />
      <data android:mimeType="image/*" />
    </intent>
    <intent>
      <action android:name="android.intent.action.PICK" />
      <data android:mimeType="image/*" />
    </intent>
    <provider android:authorities="com.facebook.katana.provider.PlatformProvider" />
    <intent>
      <action android:name="androidx.camera.extensions.action.VENDOR_ACTION" />
    </intent>
    <intent>
      <action android:name="android.intent.action.MAIN" />
    </intent>
    <intent>
      <action android:name="android.intent.action.VIEW" />
    </intent>
    <package android:name="com.facebook.katana" />
    <intent>
      <action android:name="com.android.vending.billing.InAppBillingService.BIND" />
    </intent>
    <intent>
      <action android:name="com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND" />
    </intent>
    <intent>
      <action android:name="com.appsflyer.referrer.INSTALL_PROVIDER" />
    </intent>
    <package android:name="com.instagram.android" />
    <package android:name="com.facebook.lite" />
    <package android:name="com.samsung.android.mapsagent" />
  </queries>
  <uses-permission android:name="android.permission.INTERNET" />
  <uses-permission android:name="android.permission.CHANGE_NETWORK_STATE" />
  <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
  <uses-permission android:name="android.permission.ACCESS_WIFI_STATE" />
  <uses-permission android:name="android.permission.NFC" />
  <uses-permission android:name="android.permission.MANAGE_ACCOUNTS" />
  <uses-permission android:name="android.permission.GET_ACCOUNTS" />
  <uses-permission android:name="android.permission.SYSTEM_ALERT_WINDOW" />
  <uses-permission android:name="android.permission.CHANGE_WIFI_STATE" />
  <uses-permission android:name="android.permission.WAKE_LOCK" />
  <uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED" />
  <uses-permission android:name="android.permission.FLASHLIGHT" />
  <uses-permission android:name="android.permission.VIBRATE" />
  <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" android:maxSdkVersion="32" />
  <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" android:maxSdkVersion="32" />
  <uses-permission android:name="android.permission.CAMERA" />
  <uses-permission android:name="android.permission.RECORD_AUDIO" />
  <uses-permission android:name="android.permission.READ_PHONE_STATE" android:maxSdkVersion="28" />
  <uses-permission android:name="com.google.android.gms.permission.AD_ID" />
  <uses-permission android:name="android.permission.BLUETOOTH" android:maxSdkVersion="30" />
  <uses-permission android:name="android.permission.BLUETOOTH_ADMIN" android:maxSdkVersion="30" />
  <uses-permission android:name="android.permission.BLUETOOTH_SCAN" />
  <uses-permission android:name="android.permission.BLUETOOTH_ADVERTISE" />
  <uses-permission android:name="android.permission.MODIFY_AUDIO_SETTINGS" />
  <uses-permission android:name="android.permission.BROADCAST_STICKY" />
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
  <uses-permission android:name="android.permission.READ_MEDIA_VISUAL_USER_SELECTED" />
  <uses-permission android:name="android.permission.READ_MEDIA_AUDIO" />
  <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
  <uses-permission android:name="android.permission.DOWNLOAD_WITHOUT_NOTIFICATION" />
  <uses-feature android:name="android.hardware.camera" />
  <uses-feature android:name="android.hardware.camera.front" />
  <uses-feature android:name="android.hardware.camera.autofocus" />
  <uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
  <uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK" />
  <uses-permission android:name="android.permission.DETECT_SCREEN_CAPTURE" />
  <uses-permission android:name="android.permission.DETECT_SCREEN_RECORDING" />
  <uses-feature android:glEsVersion="0x20000" android:required="true" />
  <uses-permission android:name="android.permission.GET_TASKS" />
  <uses-permission android:name="com.google.android.c2dm.permission.RECEIVE" />
  <uses-permission android:name="android.permission.ACCESS_ADSERVICES_ATTRIBUTION" />
  <uses-permission android:name="android.permission.ACCESS_ADSERVICES_AD_ID" />
  <uses-permission android:name="com.android.vending.BILLING" />
  <uses-permission android:name="android.permission.USE_BIOMETRIC" />
  <uses-permission android:name="android.permission.USE_FINGERPRINT" />
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE_DATA_SYNC" />
  <uses-permission android:name="com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE" />
  <uses-permission android:name="android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE" />
  <uses-permission android:name="android.permission.ACCESS_ADSERVICES_TOPICS" />
  <uses-permission android:name="com.google.android.providers.gsf.permission.READ_GSERVICES" />
  <uses-permission android:name="com.samsung.android.mapsagent.permission.READ_APP_INFO" />
  <uses-permission android:name="com.huawei.appmarket.service.commondata.permission.GET_COMMON_DATA" />
  <permission android:name="com.wooya.mobile.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION" android:protectionLevel="0x2" />
  <uses-permission android:name="com.wooya.mobile.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION" />
  <uses-permission android:name="com.sec.android.provider.badge.permission.READ" />
  <uses-permission android:name="com.sec.android.provider.badge.permission.WRITE" />
  <uses-permission android:name="com.htc.launcher.permission.READ_SETTINGS" />
  <uses-permission android:name="com.htc.launcher.permission.UPDATE_SHORTCUT" />
  <uses-permission android:name="com.sonyericsson.home.permission.BROADCAST_BADGE" />
  <uses-permission android:name="com.sonymobile.home.permission.PROVIDER_INSERT_BADGE" />
  <uses-permission android:name="com.anddoes.launcher.permission.UPDATE_COUNT" />
  <uses-permission android:name="com.majeur.launcher.permission.UPDATE_BADGE" />
  <uses-permission android:name="com.huawei.android.launcher.permission.CHANGE_BADGE" />
  <uses-permission android:name="com.huawei.android.launcher.permission.READ_SETTINGS" />
  <uses-permission android:name="com.huawei.android.launcher.permission.WRITE_SETTINGS" />
  <uses-permission android:name="android.permission.READ_APP_BADGE" />
  <uses-permission android:name="com.oppo.launcher.permission.READ_SETTINGS" />
  <uses-permission android:name="com.oppo.launcher.permission.WRITE_SETTINGS" />
  <uses-permission android:name="me.everything.badger.permission.BADGE_COUNT_READ" />
  <uses-permission android:name="me.everything.badger.permission.BADGE_COUNT_WRITE" />
  <meta-data android:name="com.juxiao.jni.test" android:value="ca-app-pub-3940256099942544~3347511713" />
  <uses-permission android:name="freemme.permission.msa" />
  <application
      android:name="com.wooya.mobile.LigoLiveApplication"
      android:theme="@style/MyMaterialTheme"
      android:label="@string/app_name"
      android:icon="@mipmap/ic_launcher_5th"
      android:allowBackup="true"
      android:largeHeap="true"
      android:supportsRtl="true"
      android:extractNativeLibs="true"
      android:fullBackupContent="@xml/appsflyer_backup_rules"
      android:usesCleartextTraffic="true"
      android:networkSecurityConfig="@xml/network_security_config"
      android:appComponentFactory="androidx.core.app.CoreComponentFactory"
      android:requestLegacyExternalStorage="true"
      android:dataExtractionRules="@xml/appsflyer_data_extraction_rules">
    <property android:name="android.window.PROPERTY_COMPAT_ALLOW_RESTRICTED_RESIZABILITY" android:value="true" />
    <meta-data android:name="com.facebook.sdk.AutoLogAppEventsEnabled" android:value="false" />
    <meta-data android:name="design_width_in_dp" android:value="375" />
    <meta-data android:name="design_height_in_dp" android:value="750" />
    <uses-library android:name="org.apache.http.legacy" android:required="false" />
    <service android:name="com.netease.nimlib.mixpush.fcm.FCMTokenService" android:exported="true">
      <intent-filter>
        <action android:name="com.google.firebase.INSTANCE_ID_EVENT" />
      </intent-filter>
    </service>
    <service android:name="com.netease.nimlib.service.NimServiceV2" android:exported="false" />
    <meta-data android:name="com.google.firebase.messaging.default_notification_color" android:resource="@color/black" />
    <meta-data android:name="com.google.firebase.messaging.default_notification_icon" android:resource="@mipmap/ic_launcher" />
    <receiver android:name="com.appsflyer.MultipleInstallBroadcastReceiver" android:exported="true">
      <intent-filter>
        <action android:name="com.android.vending.INSTALL_REFERRER" />
      </intent-filter>
    </receiver>
    <meta-data android:name="io.branch.sdk.BranchKey" android:value="key_live_pf3sFf2wGM4LyGg1Jcsy7ocmBqo3vsRx" />
    <meta-data android:name="io.branch.sdk.BranchKey.test" android:value="key_test_ebZqtj6tPJ9GvJoZPlJzDpmdEra9ryLP" />
    <meta-data android:name="com.facebook.sdk.ApplicationId" android:value="@string/facebook_app_id" />
    <meta-data android:name="com.facebook.sdk.ApplicationName" android:value="@string/app_name" />
    <meta-data android:name="com.facebook.accountkit.ApplicationName" android:value="@string/app_name" />
    <meta-data android:name="com.facebook.sdk.ClientToken" android:value="@string/facebook_app_secret" />
    <meta-data android:name="com.facebook.accountkit.ClientToken" android:value="@string/facebook_app_secret" />
    <activity
        android:name="com.facebook.accountkit.ui.AccountKitActivity"
        android:theme="@style/Theme.AccountKit"
        android:label="@string/com_accountkit_button_log_in"
        android:launchMode="singleTop"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.facebook.FacebookActivity"
        android:theme="@style/com_facebook_activity_theme"
        android:label="@string/app_name"
        android:configChanges="keyboard|keyboardHidden|orientation|screenLayout|screenSize" />
    <activity android:name="com.facebook.CustomTabActivity" android:exported="true">
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="@string/fb_login_protocol_scheme" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="fbconnect" android:host="cct.com.wooya.mobile" />
      </intent-filter>
    </activity>
    <service android:name="com.wooya.mobile.service.FirebaseMessageService" android:exported="false">
      <intent-filter>
        <action android:name="com.google.firebase.MESSAGING_EVENT" />
      </intent-filter>
    </service>
    <receiver android:name="com.wooya.mobile.reciever.IncomingCallReceiver" android:exported="false">
      <intent-filter>
        <action android:name="android.intent.action.PHONE_STATE" />
      </intent-filter>
    </receiver>
    <receiver android:name="com.wooya.mobile.reciever.NotificationClickReceiver" />
    <activity
        android:name="com.wooya.mobile.ui.RoomNotificationActivity"
        android:theme="@style/AppTheme.NoActionBar.Transparent"
        android:exported="true"
        android:launchMode="standard"
        android:configChanges="keyboardHidden|orientation|screenSize">
      <intent-filter>
        <action android:name="com.wooya.mobile.ui.EmptyActivity" />
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.wooya.mobile.ui.launch.activity.SplashActivity"
        android:theme="@style/SplashTheme"
        android:label="@string/app_name"
        android:exported="true"
        android:screenOrientation="portrait">
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="juxiao" />
        <data android:host="ligolive.app" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="juxiao" />
        <data android:host="17zkc.app.link" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="juxiao" />
        <data android:host="17zkc-alternate.app.link" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="https" android:host="ligolive.app" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="https" />
        <data android:host="17zkc.app.link" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="https" />
        <data android:host="17zkc-alternate.app.link" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data
            android:scheme="https"
            android:host="beta.wooyalive.vchat-onlie.com"
            android:pathPrefix="/front/share/share.html" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data
            android:scheme="https"
            android:host="ligo.vchat-onlie.com"
            android:pathPrefix="/front/share/share.html" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.soundcloud.android.crop.CropImageActivity"
        android:theme="@style/MyBlackMaterialTheme"
        android:screenOrientation="portrait" />
    <service
        android:name="com.google.android.gms.metadata.ModuleDependencies"
        android:enabled="false"
        android:exported="false">
      <intent-filter>
        <action android:name="com.google.android.gms.metadata.MODULE_DEPENDENCIES" />
      </intent-filter>
      <meta-data android:name="photopicker_activity:0:required" android:value="" />
    </service>
    <provider
        android:name="androidx.startup.InitializationProvider"
        android:exported="false"
        android:authorities="com.wooya.mobile.androidx-startup">
      <meta-data android:name="com.tongdaxing.download.LigoDownloadInitializer" android:value="androidx.startup" />
      <meta-data android:name="androidx.work.WorkManagerInitializer" android:value="androidx.startup" />
      <meta-data android:name="androidx.emoji2.text.EmojiCompatInitializer" android:value="androidx.startup" />
      <meta-data android:name="androidx.lifecycle.ProcessLifecycleInitializer" android:value="androidx.startup" />
    </provider>
    <provider
        android:name="androidx.core.content.FileProvider"
        android:exported="false"
        android:authorities="com.wooya.mobile.fileprovider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/file_paths" />
    </provider>
    <provider
        android:name="com.netease.nimlib.ipc.NIMContentProviderV2"
        android:exported="false"
        android:authorities="com.wooya.mobile.ipc.provider.v2" />
    <service
        android:name="com.wooya.mobile.service.DaemonService"
        android:enabled="true"
        android:exported="true"
        android:foregroundServiceType="0x2" />
    <activity
        android:name="com.wooya.mobile.ui.login.activity.VerificationLoginAuthActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.login.activity.VerificationLoginAuthDebugActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.login.activity.PasswordLoginActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.search.SearchActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.MainActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation|screenSize"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.wooya.mobile.ui.launch.activity.NimMiddleProcessActivity"
        android:screenOrientation="portrait"
        android:noHistory="true" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.RoomSettingsActivity"
        android:theme="@style/MyDefaultMaterialTheme"
        android:label="房间设置"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.RoomManagerListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="管理员"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.AudioRoomBlackListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="黑名单"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.audio.activity.MusicPlayerListActivity"
        android:theme="@style/MyBlackMaterialTheme"
        android:label="我的播放器"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.audio.activity.ScanLocalMusicListActivity"
        android:theme="@style/MyBlackMaterialTheme"
        android:label="本地音乐"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.login.activity.ForgetPasswordActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="找回密码"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.ModifyUserInfoActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="修改界面"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.wallet.activity.WalletActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="兑换金币"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.setting.activity.SettingActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.setting.activity.ResetBindPhoneActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.setting.activity.ResetPwdActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.message.activity.AttentionListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.setting.activity.AboutActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.wallet.activity.BinderPhoneActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.setting.activity.FeedbackActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.web.activity.CommonWebViewActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.RoomInviteActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="抱人上麦用户列表"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.RoomTopicActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTop"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.bills.activity.BillsActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.RoomPlayTipActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.rank.activity.RankingChatListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="用户礼物排行"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.RoomPersonalChatDialog"
        android:theme="@style/RoomChatDialog"
        android:label=""
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.wooya.mobile.ui.login.activity.LoginActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.activity.RoomFrameActivity"
        android:theme="@style/RoomFrameMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:configChanges="orientation|screenLayout|screenSize|smallestScreenSize"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.wooya.mobile.room.activity.RoomFrameLoopActivity"
        android:theme="@style/RoomFrameMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:configChanges="orientation|screenLayout|screenSize|smallestScreenSize"
        android:windowSoftInputMode="stateHidden|adjustResize"
        android:supportsPictureInPicture="true" />
    <activity
        android:name="com.wooya.mobile.room.activity.ADBTestActivity"
        android:theme="@style/RoomFrameMaterialTheme"
        android:exported="true"
        android:excludeFromRecents="true"
        android:screenOrientation="portrait"
        android:noHistory="true" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.RoomFinishedActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.login.activity.UserCompleteActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.login.activity.SelectCountryActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.MedalListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.UserInvitationActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.InvitationDivisionActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.InvitationPeopleActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.UserInfoActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.UserInfoModifyActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.RoomSelectBackgroundActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.rank.activity.VideoRankListActivity"
        android:theme="@style/MyVideoRankMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.home.activity.RankListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.setting.activity.LanguageActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.WatchLiveListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.CustomRoomBackgroundActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.ShareToFansActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.message.activity.FansListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.message.activity.FriendListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.GiftWallStateEditActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.message.activity.MessageSettingActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.message.activity.ChatSettingActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.login.activity.FacebookBindListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.CpSpaceActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.recharge.AgentRechargeListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.UserWearGalleryActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.message.activity.ChatSelectBackgroundActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.bomb.CrystalRuleActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.broadcast.activity.BroadCastActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.home.activity.AttentionRoomActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.home.activity.QuickGameActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.active.activity.ActivityListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.active.activity.ActivityCreateActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.active.activity.ActivityDetailActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.active.activity.ActivityListUserActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.active.activity.ActivityRuleActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.shopping.activity.StoreActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.shopping.activity.StoreBackpackActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.RoomCardSettingsActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.roomlevel.activity.RoomContributionActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.roomlevel.activity.RoomSignUserActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.RoomSelectMicBgActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.ThemePreViewActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.shopping.activity.ThemeStoreActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.shopping.activity.ThemeBackpackActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.shopping.activity.ThemeDetailActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.base.activity.BaseFragmentPageActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.MedalWallActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.MedalRecordListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.MedalRankListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.MedalRankListRuleActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.shopping.activity.RoomBgStoreActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.shopping.activity.RoomBgBackpackActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.me.setting.activity.DebugActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicSeeSelectActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicAtListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicDetailActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicMyActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicDeleteActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicSketchActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicNotifyActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicUserActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.CommentDetailActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.rank.activity.HourRankActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.reciever.FcmJumpActivity"
        android:theme="@style/Transparent"
        android:exported="true"
        android:screenOrientation="portrait">
      <intent-filter>
        <action android:name="ligo_firebase" />
        <category android:name="android.intent.category.DEFAULT" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.RecordDynamicVideoActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicVideoDetailActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicTopicActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.home.activity.GameActivity"
        android:theme="@style/MyTransparentMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.MainPersonalChatActivity"
        android:theme="@style/AppTheme.NewNoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicLevelHelpActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.family.FamilyCreateActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.wooya.mobile.ui.family.FamilyHelpActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.family.FamilyHomePageActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.family.FamilyActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.family.FamilyInvateMemberActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.family.FamilyModifyActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.family.FamilyMemberManagerActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.family.FamilyAdminManagerActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.family.FamilyLeaderChangeActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.family.FamilyManageActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.room.avroom.activity.TeamChatActivity"
        android:theme="@style/AppTheme.NewNoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.me.user.activity.UserBlackTabActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.dynamic.activity.DynamicLoopVideoActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.netcheck.NetCheckActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.wooya.mobile.ui.club.activity.DynamicClubCreateActi
<!-- remaining SDK tags truncated; see gradle-scaffold/app/src/main/AndroidManifest.xml -->
</manifest>
```

## 3. Gradle `app/build.gradle.kts` & `libs.versions.toml`
```kotlin
            plugins {
                id("com.android.application")
                id("org.jetbrains.kotlin.android")
                id("org.jetbrains.kotlin.plugin.compose")
}

            android {
                namespace = "com.wooya.mobile"
                compileSdk = 36

                defaultConfig {
                    applicationId = "com.wooya.mobile"
                    minSdk = 29
                    targetSdk = 36
                    versionCode = 1080403
                    versionName = "1.8.4.3"
                    multiDexEnabled = true
                }

                buildFeatures {
                    viewBinding = true
                    dataBinding = true
                    compose = true
                }

                packaging {
                    resources {
                        excludes += listOf("/META-INF/{AL2.0,LGPL2.1}")
                    }
                }

                sourceSets {
                    getByName("main") {
                        jniLibs.srcDirs("src/main/jniLibs")
                    }
                }

                compileOptions {
                    sourceCompatibility = JavaVersion.VERSION_17
                    targetCompatibility = JavaVersion.VERSION_17
                }
                kotlinOptions {
                    jvmTarget = "17"
                }
            }

            dependencies {
                implementation("androidx.core:core-ktx:1.19.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.14.0")
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.1")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("androidx.viewpager2:viewpager2:1.1.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.11.0")
    implementation("androidx.room:room-runtime:2.8.4")
    implementation("androidx.work:work-runtime-ktx:2.9.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("io.coil-kt:coil:2.7.0")
    implementation("com.tencent:mmkv:1.3.9")
    implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
    implementation("com.google.firebase:firebase-analytics")
    implementation("androidx.multidex:multidex:2.0.1")
            }

            tasks.register("unpackFullResourcesIfPresent") {
                val archive = file("src/main/full-resources-archive.zip")
                if (archive.exists()) {
                    doLast {
                        copy {
                            from(zipTree(archive))
                            into(file("src/main"))
                        }
                    }
                }
            }
            tasks.named("preBuild") { dependsOn("unpackFullResourcesIfPresent") }

```
```toml
# Auto-generated Gradle Version Catalog (recovered from META-INF/*.version & JADX)
# Kotlin bytecode / @Metadata detected
# Detected META-INF library versions:
# androidx.activity:activity = 1.13.0
# androidx.activity:activity-compose = 1.13.0
# androidx.activity:activity-ktx = 1.13.0
# androidx.annotation:annotation-experimental = 1.5.0
# androidx.appcompat:appcompat = 1.7.1
# androidx.appcompat:appcompat-resources = 1.7.1
# androidx.asynclayoutinflater:asynclayoutinflater = 1.0.0
# androidx.autofill:autofill = 1.0.0
# androidx.biometric:biometric = 1.1.0
# androidx.browser:browser = 1.4.0
# androidx.camera.featurecombinationquery:featurecombinationquery = 1.6.1
# androidx.camera.viewfinder:viewfinder-core = 1.5.1
# androidx.camera:camera-camera2 = 1.6.1
# androidx.camera:camera-camera2-pipe = 1.6.1
# androidx.camera:camera-core = 1.6.1
# androidx.camera:camera-extensions = 1.6.1
# androidx.camera:camera-lifecycle = 1.6.1
# androidx.camera:camera-video = 1.6.1
# androidx.camera:camera-view = 1.6.1
# androidx.cardview:cardview = 1.0.0
# androidx.compose.animation:animation = 1.12.0
# androidx.compose.animation:animation-core = 1.12.0
# androidx.compose.foundation:foundation = 1.12.0
# androidx.compose.foundation:foundation-layout = 1.12.0
# androidx.compose.material3:material3 = 1.4.0
# androidx.compose.material:material = 1.12.0
# androidx.compose.material:material-ripple = 1.12.0
# androidx.compose.runtime:runtime = 1.12.0
# androidx.compose.runtime:runtime-annotation = 1.12.0
# androidx.compose.runtime:runtime-retain = 1.12.0
# androidx.compose.runtime:runtime-saveable = 1.12.0
# androidx.compose.ui:ui = 1.12.0
# androidx.compose.ui:ui-geometry = 1.12.0
# androidx.compose.ui:ui-graphics = 1.12.0
# androidx.compose.ui:ui-text = 1.12.0
# androidx.compose.ui:ui-tooling-preview = 1.12.0
# androidx.compose.ui:ui-unit = 1.12.0
# androidx.compose.ui:ui-util = 1.12.0
# androidx.constraintlayout:constraintlayout = 2.2.1
# androidx.constraintlayout:constraintlayout-compose = 1.1.1
# androidx.coordinatorlayout:coordinatorlayout = 1.1.0
# androidx.core:core = 1.19.0
# androidx.core:core-backported-fixes = 1.0.0
# androidx.core:core-ktx = 1.19.0
# androidx.core:core-splashscreen = 1.2.0
# androidx.core:core-viewtree = 1.0.0
# androidx.credentials:credentials = 1.6.0
# androidx.credentials:credentials-play-services-auth = 1.6.0
# androidx.cursoradapter:cursoradapter = 1.0.0
# androidx.customview:customview = 1.2.0

[versions]
agp = "8.7.3"
kotlin = "2.0.21"
coreKtx = "1.19.0"
appcompat = "1.7.1"
material = "1.14.0"
constraintlayout = "2.2.1"
recyclerview = "1.4.0"
viewpager2 = "1.1.0"
composeBom = "2024.12.01"
activityCompose = "1.13.0"
lifecycle = "2.11.0"
room = "2.8.4"
work = "2.9.1"
coroutines = "1.9.0"
okhttp = "4.12.0"
retrofit = "2.11.0"
gson = "2.11.0"
coil = "2.7.0"
agora = "4.4.1"
appsflyer = "6.15.2"
mmkv = "1.3.9"

[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
androidx-appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
constraintlayout = { group = "androidx.constraintlayout", name = "constraintlayout", version.ref = "constraintlayout" }
recyclerview = { group = "androidx.recyclerview", name = "recyclerview", version.ref = "recyclerview" }
viewpager2 = { group = "androidx.viewpager2", name = "viewpager2", version.ref = "viewpager2" }
androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
androidx-compose-ui = { group = "androidx.compose.ui", name = "ui" }
androidx-compose-material3 = { group = "androidx.compose.material3", name = "material3" }
androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
lifecycle = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycle" }
room = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
work = { group = "androidx.work", name = "work-runtime-ktx", version.ref = "work" }
coroutines = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "coroutines" }
okhttp = { group = "com.squareup.okhttp3", name = "okhttp", version.ref = "okhttp" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
gson = { group = "com.google.code.gson", name = "gson", version.ref = "gson" }
coil = { group = "io.coil-kt", name = "coil", version.ref = "coil" }
agora-rtc = { group = "io.agora.rtc", name = "full-sdk", version.ref = "agora" }
appsflyer = { group = "com.appsflyer", name = "af-android-sdk", version.ref = "appsflyer" }
mmkv = { group = "com.tencent", name = "mmkv", version.ref = "mmkv" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-android = { id = "org.jetbrains.kotlin.android", version.ref = "kotlin" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }

```
