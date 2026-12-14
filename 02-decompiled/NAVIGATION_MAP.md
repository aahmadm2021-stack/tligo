# خريطة المانيفست والشاشات وإعداداتها الكاملة والتنقل — com.wooya.mobile

- **شاشة البداية (Launcher Activity)**: `com.wooya.mobile.ui.launch.activity.SplashActivity`
- **Application Class**: `com.wooya.mobile.LigoLiveApplication`
- **App Theme الافتراضي**: `@style/MyMaterialTheme`

## 1. الصلاحيات (67)
- `android.permission.INTERNET`
- `android.permission.CHANGE_NETWORK_STATE`
- `android.permission.ACCESS_NETWORK_STATE`
- `android.permission.ACCESS_WIFI_STATE`
- `android.permission.NFC`
- `android.permission.MANAGE_ACCOUNTS`
- `android.permission.GET_ACCOUNTS`
- `android.permission.SYSTEM_ALERT_WINDOW`
- `android.permission.CHANGE_WIFI_STATE`
- `android.permission.WAKE_LOCK`
- `android.permission.RECEIVE_BOOT_COMPLETED`
- `android.permission.FLASHLIGHT`
- `android.permission.VIBRATE`
- `android.permission.READ_EXTERNAL_STORAGE`
- `android.permission.WRITE_EXTERNAL_STORAGE`
- `android.permission.CAMERA`
- `android.permission.RECORD_AUDIO`
- `android.permission.READ_PHONE_STATE`
- `com.google.android.gms.permission.AD_ID`
- `android.permission.BLUETOOTH`
- `android.permission.BLUETOOTH_ADMIN`
- `android.permission.BLUETOOTH_SCAN`
- `android.permission.BLUETOOTH_ADVERTISE`
- `android.permission.MODIFY_AUDIO_SETTINGS`
- `android.permission.BROADCAST_STICKY`
- `android.permission.FOREGROUND_SERVICE`
- `android.permission.READ_MEDIA_VISUAL_USER_SELECTED`
- `android.permission.READ_MEDIA_AUDIO`
- `android.permission.POST_NOTIFICATIONS`
- `android.permission.DOWNLOAD_WITHOUT_NOTIFICATION`
- `android.permission.ACCESS_COARSE_LOCATION`
- `android.permission.ACCESS_FINE_LOCATION`
- `android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK`
- `android.permission.DETECT_SCREEN_CAPTURE`
- `android.permission.DETECT_SCREEN_RECORDING`
- `android.permission.GET_TASKS`
- `com.google.android.c2dm.permission.RECEIVE`
- `android.permission.ACCESS_ADSERVICES_ATTRIBUTION`
- `android.permission.ACCESS_ADSERVICES_AD_ID`
- `com.android.vending.BILLING`
- `android.permission.USE_BIOMETRIC`
- `android.permission.USE_FINGERPRINT`
- `android.permission.FOREGROUND_SERVICE_DATA_SYNC`
- `com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE`
- `android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE`
- `android.permission.ACCESS_ADSERVICES_TOPICS`
- `com.google.android.providers.gsf.permission.READ_GSERVICES`
- `com.samsung.android.mapsagent.permission.READ_APP_INFO`
- `com.huawei.appmarket.service.commondata.permission.GET_COMMON_DATA`
- `com.wooya.mobile.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.sec.android.provider.badge.permission.READ`
- `com.sec.android.provider.badge.permission.WRITE`
- `com.htc.launcher.permission.READ_SETTINGS`
- `com.htc.launcher.permission.UPDATE_SHORTCUT`
- `com.sonyericsson.home.permission.BROADCAST_BADGE`
- `com.sonymobile.home.permission.PROVIDER_INSERT_BADGE`
- `com.anddoes.launcher.permission.UPDATE_COUNT`
- `com.majeur.launcher.permission.UPDATE_BADGE`
- `com.huawei.android.launcher.permission.CHANGE_BADGE`
- `com.huawei.android.launcher.permission.READ_SETTINGS`
- `com.huawei.android.launcher.permission.WRITE_SETTINGS`
- `android.permission.READ_APP_BADGE`
- `com.oppo.launcher.permission.READ_SETTINGS`
- `com.oppo.launcher.permission.WRITE_SETTINGS`
- `me.everything.badger.permission.BADGE_COUNT_READ`
- `me.everything.badger.permission.BADGE_COUNT_WRITE`
- `freemme.permission.msa`

## 2. الشاشات وإعدادات المانيفست الكاملة (Activities — 189)
| الشاشة (Activity) | Theme | LaunchMode | Orientation | SoftInput | ConfigChanges | Exported | DeepLinks |
| --- | --- | --- | --- | --- | --- | --- | --- |
| `com.wooya.mobile.ui.launch.activity.SplashActivity` **(LAUNCHER)** | `@style/SplashTheme` | standard | portrait | - | - | true | juxiao://, https://ligolive.app, https://, https://beta.wooyalive.vchat-onlie.com/front/share/share.html, https://ligo.vchat-onlie.com/front/share/share.html |
| `com.wooya.mobile.base.activity.BaseFragmentPageActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.reciever.FcmJumpActivity` | `@style/Transparent` | standard | portrait | - | - | true | - |
| `com.wooya.mobile.room.activity.ADBTestActivity` | `@style/RoomFrameMaterialTheme` | standard | portrait | - | - | true | - |
| `com.wooya.mobile.room.activity.RoomFrameActivity` | `@style/RoomFrameMaterialTheme` | singleTask | portrait | stateHidden|adjustResize | orientation|screenLayout|screenSize|smallestScreenSize | default | - |
| `com.wooya.mobile.room.activity.RoomFrameLoopActivity` | `@style/RoomFrameMaterialTheme` | singleTask | portrait | stateHidden|adjustResize | orientation|screenLayout|screenSize|smallestScreenSize | default | - |
| `com.wooya.mobile.room.audio.activity.MusicPlayerListActivity` | `@style/MyBlackMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.audio.activity.ScanLocalMusicListActivity` | `@style/MyBlackMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.AudioRoomBlackListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.CustomRoomBackgroundActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.MainPersonalChatActivity` | `@style/AppTheme.NewNoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.wooya.mobile.room.avroom.activity.RoomCardSettingsActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.RoomFinishedActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.RoomInviteActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.RoomManagerListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.RoomPersonalChatDialog` | `@style/RoomChatDialog` | singleTask | portrait | adjustPan | - | default | - |
| `com.wooya.mobile.room.avroom.activity.RoomPlayTipActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.RoomSelectBackgroundActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.RoomSelectMicBgActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.RoomSettingsActivity` | `@style/MyDefaultMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.RoomTopicActivity` | `@style/MyWhiteMaterialTheme` | singleTop | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.TeamChatActivity` | `@style/AppTheme.NewNoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.wooya.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.VideoRoomSettingActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.bomb.CrystalRuleActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.roomlevel.activity.RoomContributionActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.room.roomlevel.activity.RoomSignUserActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.EmptyActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.MainActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | adjustPan | keyboardHidden|orientation|screenSize | default | - |
| `com.wooya.mobile.ui.RoomNotificationActivity` | `@style/AppTheme.NoActionBar.Transparent` | standard | unspecified | - | keyboardHidden|orientation|screenSize | true | - |
| `com.wooya.mobile.ui.ThemePreViewActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.active.activity.ActivityCreateActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.active.activity.ActivityDetailActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.active.activity.ActivityListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.active.activity.ActivityListUserActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.active.activity.ActivityRuleActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.broadcast.activity.BroadCastActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.celebritygift.CelebrityGiftActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.celebritygift.CelebrityGiftEditActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.celebritygift.CelebrityGiftImageStyleActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.celebritygift.MusicPickerActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.club.activity.DynamicClubCreateActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.club.activity.DynamicClubDetailActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.club.activity.DynamicClubManagerActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.club.activity.DynamicClubMembersActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.club.activity.DynamicClubModifyActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.club.activity.DynamicClubMyDynamicActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.club.activity.DynamicClubTopActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.club.activity.DynamicClubUserBlackListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.CommentDetailActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicAtListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicDeleteActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicDetailActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicLevelHelpActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicLoopVideoActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicMyActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicNotifyActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicSeeSelectActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicSketchActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicTopicActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicTopicListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicUserActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.DynamicVideoDetailActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.dynamic.activity.RecordDynamicVideoActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.family.FamilyActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.family.FamilyAdminManagerActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.family.FamilyCreateActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustPan | - | default | - |
| `com.wooya.mobile.ui.family.FamilyHelpActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.family.FamilyHomePageActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.family.FamilyInvateMemberActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.family.FamilyLeaderChangeActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.family.FamilyManageActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.family.FamilyMemberManagerActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.family.FamilyModifyActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.home.activity.AttentionRoomActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.home.activity.GameActivity` | `@style/MyTransparentMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.home.activity.QuickGameActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.home.activity.RankListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.launch.activity.NimMiddleProcessActivity` | `@style/MyMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.letter.CommonLetterActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.letter.NewUserLetterActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.login.activity.FacebookBindListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.login.activity.ForgetPasswordActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.login.activity.LoginActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | - | - | default | - |
| `com.wooya.mobile.ui.login.activity.PasswordLoginActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | - | - | default | - |
| `com.wooya.mobile.ui.login.activity.SelectCountryActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.login.activity.UserCompleteActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | - | - | default | - |
| `com.wooya.mobile.ui.login.activity.VerificationLoginAuthActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.login.activity.VerificationLoginAuthDebugActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.bills.activity.BillsActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.setting.activity.AboutActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.setting.activity.BindPhoneOrResetPswActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.setting.activity.DebugActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.setting.activity.FeedbackActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.setting.activity.LanguageActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.setting.activity.ResetBindPhoneActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.setting.activity.ResetPwdActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.setting.activity.SettingActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.shopping.activity.RoomBgBackpackActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.shopping.activity.RoomBgStoreActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.shopping.activity.StoreActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.shopping.activity.StoreBackpackActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.shopping.activity.ThemeBackpackActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.shopping.activity.ThemeDetailActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.shopping.activity.ThemeStoreActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.CpRelationBindActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.CpSpaceActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.GiftWallStateEditActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.InvitationDivisionActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.InvitationPeopleActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.MedalListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.MedalRankListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.MedalRankListRuleActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.MedalRecordListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.MedalWallActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.ModifyUserInfoActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.RecordUserVideoActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.RecordVoiceActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.ShareToFansActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.ShareToUserActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.UserBlackTabActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.UserInfoActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.UserInfoModifyActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.UserInvitationActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.UserWearGalleryActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.user.activity.WatchLiveListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.me.wallet.activity.BinderPhoneActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.message.activity.AttentionListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.message.activity.ChatSelectBackgroundActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.message.activity.ChatSettingActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.message.activity.FansListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.message.activity.FriendListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.message.activity.MessageSettingActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.netcheck.NetCheckActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.rank.activity.HourRankActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.rank.activity.RankingChatListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.rank.activity.VideoRankListActivity` | `@style/MyVideoRankMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.recharge.AgentRechargeListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.search.SearchActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustResize | - | default | - |
| `com.wooya.mobile.ui.sud.ludo.activity.SudLudoGameHistoryActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.sud.ludo.activity.SudLudoGameInviteDialog` | `@style/MyTransparentMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.sud.ludo.activity.SudLudoRankActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.wallet.activity.WalletActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.web.activity.AgencyMediaDetailActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.wooya.mobile.ui.web.activity.CommonWebViewActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.android.billingclient.api.ProxyBillingActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.android.billingclient.api.ProxyBillingActivityV2` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.blankj.utilcode.util.UtilsTransActivity` | `@style/ActivityTranslucent` | standard | unspecified | stateAlwaysHidden | keyboardHidden|orientation|screenSize | false | - |
| `com.blankj.utilcode.util.UtilsTransActivity4MainProcess` | `@style/ActivityTranslucent` | standard | unspecified | stateAlwaysHidden | keyboardHidden|orientation|screenSize | false | - |
| `com.hl.cocos.container.CocosRemoteActivity` | `@style/Theme.CocosRemote.Transparent` | standard | unspecified | - | - | false | - |
| `com.jakewharton.processphoenix.PhoenixActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.netease.nim.uikit.ait.selector.AitContactSelectorActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.CropImageActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PickImageActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PickerAlbumActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PickerAlbumPreviewActivity` | `@style/MyBlackMaterialTheme` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromCameraActivity` | `@style/MyBlackMaterialTheme` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromLocalActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.contact_selector.activity.ContactSelectActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustPan | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.session.activity.CaptureVideoActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.session.activity.PersonalChatActivity` | `@style/AppTheme.NewNoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.session.activity.WatchMessagePictureActivity` | `@style/MyBlackMaterialTheme` | standard | unspecified | - | keyboardHidden | default | - |
| `com.netease.nim.uikit.session.activity.WatchVideoActivity` | `@style/DarkTheme` | standard | unspecified | - | keyboardHidden|orientation|screenSize | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamAnnounceActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamCreateAnnounceActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamInfoActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamMemberActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamMemberInfoActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamNicknameActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.NormalTeamInfoActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.TeamPropertySettingActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.soundcloud.android.crop.CropImageActivity` | `@style/MyBlackMaterialTheme` | standard | portrait | - | - | default | - |
| `net.mikaelzero.mojito.ui.ImageMojitoActivity` | `@style/Transparent` | standard | unspecified | - | keyboardHidden|orientation|screenSize | default | - |
| `androidx.credentials.playservices.controllers.identityauth.HiddenActivity` | `@style/Theme.Hidden` | standard | unspecified | - | keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity` | `@style/Theme.Hidden` | standard | unspecified | - | keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.facebook.CustomTabActivity` | `@style/MyMaterialTheme` | standard | unspecified | - | - | true | @string/fb_login_protocol_scheme://, fbconnect://cct.com.wooya.mobile |
| `com.facebook.CustomTabMainActivity` | `@style/MyMaterialTheme` | standard | unspecified | - | - | default | - |
| `com.facebook.FacebookActivity` | `@style/com_facebook_activity_theme` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | default | - |
| `com.facebook.accountkit.ui.AccountKitActivity` | `@style/Theme.AccountKit` | singleTop | unspecified | adjustResize | - | default | - |
| `com.facebook.accountkit.ui.AccountKitEmailRedirectActivity` | `@style/MyMaterialTheme` | standard | unspecified | - | - | true | - |
| `com.google.android.gms.auth.api.signin.internal.SignInHubActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.google.android.gms.common.api.GoogleApiActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `@style/Theme.PlayCore.Transparent` | standard | unspecified | - | - | false | - |
| `com.google.firebase.auth.internal.GenericIdpActivity` | `@android:style/Theme.Translucent.NoTitleBar` | singleTask | unspecified | - | - | true | genericidp://firebase.auth/ |
| `com.google.firebase.auth.internal.RecaptchaActivity` | `@android:style/Theme.Translucent.NoTitleBar` | singleTask | unspecified | - | - | true | recaptcha://firebase.auth/ |

## 3. هيكل احتواء الشاشات (Parent Activity -> Tabs / Child Fragments -> Dialogs)
- **`MainActivity`** *(Root Tab Shell)*
  - Hosted Tabs / Child Fragments: `LivePagerFragment`
  - Owned Dialogs / BottomSheets: `ActivityBannerDialog`, `OneYearHappyDialog`, `UserBirthdayDialog`, `SignInAwardsDialog`, `BindPhoneTipDialog`, `InviteInputCodeDialog`, `NewUserPackDialog`
- **`BillsActivity`**
  - Hosted Tabs / Child Fragments: `BillExpenseMvpFragment`, `BillRechargeMvpFragment`, `BillGameMvpFragment`, `BillDressMvpFragment`
- **`DynamicDetailActivity`**
  - Hosted Tabs / Child Fragments: `DynamicLikeListFragment`, `DynamicCommentListFragment`, `DynamicGiftListFragment`, `DynamicInputFragment`
  - Owned Dialogs / BottomSheets: `SendGiftDialog`
- **`FamilyHomePageActivity`**
  - Hosted Tabs / Child Fragments: `FamilyHomeProclamationFragment`, `FamilyHomeMembersFragment`, `FamilyHomeApplysFragment`
  - Owned Dialogs / BottomSheets: `FamilyBanDialog`, `FamilyWarringDialog`
- **`BindPhoneOrResetPswActivity`**
  - Hosted Tabs / Child Fragments: `ResetPhoneFragment`, `ResetPasswordFragment`
  - Owned Dialogs / BottomSheets: `BindPhoneDialog`
- **`CpSpaceActivity`**
  - Hosted Tabs / Child Fragments: `CpSpaceFragment`, `RelationSpaceFragment`
  - Owned Dialogs / BottomSheets: `UserRelationYearSetDialog`, `CpSpaceHelpDialog`
- **`DynamicMyActivity`**
  - Hosted Tabs / Child Fragments: `DynamicMyPostFragment`, `DynamicMyRelatedFragment`
- **`GiveAwayGoodsActivity`**
  - Hosted Tabs / Child Fragments: `GiveGoodsFriendsFragment`, `GiveGoodsAttentionFragment`
- **`RoomBgStoreActivity`**
  - Hosted Tabs / Child Fragments: `RoomBgStoreFragment`, `CustomRoomBackgroundFragment`
- **`StoreBackpackActivity`**
  - Hosted Tabs / Child Fragments: `ThemeStoreFragment`, `StoreFragment`
- **`UserBlackTabActivity`**
  - Hosted Tabs / Child Fragments: `BlackListFragment`, `BlackVideoTabFragment`
- **`BaseMvpActivity`**
  - Hosted Tabs / Child Fragments: `NetworkErrorFragment`
- **`CelebrityGiftActivity`**
  - Hosted Tabs / Child Fragments: `CelebrityGiftDetailFragment`
  - Owned Dialogs / BottomSheets: `CelebrityGiftApplyStateDialog`
- **`CommentDetailActivity`**
  - Hosted Tabs / Child Fragments: `DynamicInputFragment`
- **`DynamicClubDetailActivity`**
  - Hosted Tabs / Child Fragments: `DynamicListFragment`
- **`DynamicClubManagerActivity`**
  - Hosted Tabs / Child Fragments: `DynamicClubListFragment`
  - Owned Dialogs / BottomSheets: `DynamicClubHelpDialog`
- **`DynamicClubMembersActivity`**
  - Hosted Tabs / Child Fragments: `DynamicClubMembersFragment`
- **`DynamicClubMyDynamicActivity`**
  - Hosted Tabs / Child Fragments: `DynamicListFragment`
- **`DynamicDeleteActivity`**
  - Hosted Tabs / Child Fragments: `DynamicListFragment`
- **`DynamicLoopVideoActivity`**
  - Hosted Tabs / Child Fragments: `DynamicVideoLoopFragment`
- **`DynamicTopicActivity`**
  - Hosted Tabs / Child Fragments: `DynamicListFragment`
  - Owned Dialogs / BottomSheets: `DynamicTopicHelpDialog`
- **`DynamicUserActivity`**
  - Hosted Tabs / Child Fragments: `DynamicMyPostFragment`
- **`DynamicVideoDetailActivity`**
  - Hosted Tabs / Child Fragments: `DynamicVideoDetailFragment`
- **`FamilyInvateMemberActivity`**
  - Hosted Tabs / Child Fragments: `FamilyInvateMemberListFragment`
- **`HourRankActivity`**
  - Hosted Tabs / Child Fragments: `HourRankTabFragment`
- **`MainPersonalChatActivity`**
  - Hosted Tabs / Child Fragments: `ChatThanksMessageFragment`
  - Owned Dialogs / BottomSheets: `SendGiftDialog`, `CpChatTipDialog`, `SendVipSingleDialog`
- **`MedalListActivity`**
  - Hosted Tabs / Child Fragments: `MedalListFragment`
- **`MedalWallActivity`**
  - Hosted Tabs / Child Fragments: `MedalWallListFragment`
  - Owned Dialogs / BottomSheets: `MedalInfoTipDialog`
- **`MessageSettingActivity`**
  - Hosted Tabs / Child Fragments: `InputMessageFragment`
- **`MusicPlayerListActivity`**
  - Hosted Tabs / Child Fragments: `MusicPlayerListEmptyFragment`
- **`RankListActivity`**
  - Hosted Tabs / Child Fragments: `RankListFragment`
- **`RankingChatListActivity`**
  - Hosted Tabs / Child Fragments: `RankingChatListFragment`
- **`RoomBgBackpackActivity`**
  - Hosted Tabs / Child Fragments: `RoomBgStoreFragment`
- **`RoomFinishedActivity`**
  - Hosted Tabs / Child Fragments: `RoomFinishFragment`
- **`SearchActivity`**
  - Hosted Tabs / Child Fragments: `SearchHotPagerFragment`
- **`StoreActivity`**
  - Hosted Tabs / Child Fragments: `StoreTabFragment`
  - Owned Dialogs / BottomSheets: `StoreGiveSelectDialog`, `StoreGradleSelectDialog`, `UseRulesDialog`
- **`TeamChatActivity`**
  - Hosted Tabs / Child Fragments: `ChatThanksMessageFragment`
  - Owned Dialogs / BottomSheets: `SendGiftDialog`, `TeamAirdropDialog`
- **`ThemeBackpackActivity`**
  - Hosted Tabs / Child Fragments: `ThemeStoreFragment`
- **`ThemeDetailActivity`**
  - Hosted Tabs / Child Fragments: `ThemeStoreFragment`
- **`ThemeStoreActivity`**
  - Hosted Tabs / Child Fragments: `ThemeStoreFragment`
- **`CommonWebViewActivity`**
  - Owned Dialogs / BottomSheets: `SignInAwardsDialog`
- **`CpRelationBindActivity`**
  - Owned Dialogs / BottomSheets: `BindRelationDialogContent`, `BindNewRelationDialog`, `CpSpaceHelpDialog`
- **`CustomRoomBackgroundActivity`**
  - Owned Dialogs / BottomSheets: `UploadCustomRoomBackgroundDialog`, `ImagePreviewDialog`
- **`DynamicCreateActivity`**
  - Owned Dialogs / BottomSheets: `DynamicSketchSaveDialog`
- **`FamilyManageActivity`**
  - Owned Dialogs / BottomSheets: `FamilyBanDialog`, `RoomCountryListDialog`, `FamilyWarringDialog`

## 4. خرائط التنقل (`res/navigation/*.xml` و Jetpack Compose)
_لا توجد ملفات Navigation Graph (`res/navigation/*.xml`)_


## 5. قوائم التنقل (`res/menu/*.xml` — 1)
- `res/menu/contacts_search_menu.xml`: @string/search

## 6. الخدمات والمستقبلات والمزودات
- **Services (28)**: `com.netease.nimlib.mixpush.fcm.FCMTokenService`, `com.netease.nimlib.service.NimServiceV2`, `com.wooya.mobile.service.FirebaseMessageService`, `com.google.android.gms.metadata.ModuleDependencies`, `com.wooya.mobile.service.DaemonService`, `com.google.firebase.components.ComponentDiscoveryService`, `com.google.firebase.sessions.SessionLifecycleService`, `com.google.firebase.messaging.FirebaseMessagingService`, `com.hl.cocos.bridge.CocosMainProcessBridgeService`, `androidx.camera.core.impl.MetadataHolderService`, `androidx.credentials.playservices.CredentialProviderMetadataHolder`, `com.blankj.utilcode.util.MessengerUtils$ServerService`, `com.google.android.play.core.assetpacks.AssetPackExtractionService`, `com.google.android.play.core.assetpacks.ExtractionForegroundService`, `androidx.work.impl.background.systemalarm.SystemAlarmService`, `androidx.work.impl.background.systemjob.SystemJobService`, `androidx.work.impl.foreground.SystemForegroundService`, `com.google.android.gms.auth.api.signin.RevocationBoundService`, `com.google.android.gms.measurement.AppMeasurementService`, `com.google.android.gms.measurement.AppMeasurementJobService`, `androidx.room.MultiInstanceInvalidationService`, `com.netease.nimlib.service.NimService`, `com.netease.nimlib.push.net.HeartbeatService`, `com.netease.nimlib.job.NIMJobService`, `com.netease.nimlib.service.ResponseService`, `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery`, `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService`, `com.jakewharton.processphoenix.PhoenixService`
- **Receivers (20)**: `com.appsflyer.MultipleInstallBroadcastReceiver`, `com.wooya.mobile.reciever.IncomingCallReceiver`, `com.wooya.mobile.reciever.NotificationClickReceiver`, `com.google.firebase.iid.FirebaseInstanceIdReceiver`, `com.google.android.play.core.assetpacks.SessionStateBroadcastReceiver`, `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver`, `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy`, `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy`, `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy`, `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy`, `androidx.work.impl.background.systemalarm.RescheduleReceiver`, `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver`, `androidx.work.impl.diagnostics.DiagnosticsReceiver`, `com.google.android.gms.measurement.AppMeasurementReceiver`, `com.facebook.CurrentAccessTokenExpirationBroadcastReceiver`, `com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver`, `com.netease.nimlib.service.NimReceiver`, `com.netease.nimlib.service.ResponseReceiver`, `androidx.profileinstaller.ProfileInstallReceiver`, `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver`
- **Providers (11)**: `androidx.startup.InitializationProvider`, `androidx.core.content.FileProvider`, `com.netease.nimlib.ipc.NIMContentProviderV2`, `com.netease.nim.uikit.common.media.picker.model.GenericFileProvider`, `com.google.firebase.provider.FirebaseInitProvider`, `com.facebook.accountkit.internal.AccountKitInitProvider`, `com.blankj.utilcode.util.UtilsFileProvider`, `com.facebook.internal.FacebookInitProvider`, `com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider`, `com.netease.nimlib.ipc.NIMContentProvider`, `me.jessyan.autosize.InitProvider`

## 7. Fragments & Dialogs
- **Fragments (60)**: `com/tongdaxing/erban/libcommon/common/fragment/AbsStatusFragment.java`, `com/tongdaxing/erban/libcommon/common/fragment/LoadingFragment.java`, `com/tongdaxing/erban/libcommon/common/fragment/NetworkErrorFragment.java`, `com/tongdaxing/erban/libcommon/common/fragment/NoDataFragment.java`, `com/tongdaxing/erban/libcommon/common/fragment/ReloadFragment.java`, `com/tongdaxing/xchat_core/base/BaseMvvmFragment.java`, `com/tongdaxing/xchat_core/ext/FragmentExtKt$sam$i$androidx_lifecycle_Observer$0.java`, `com/tongdaxing/xchat_core/ext/FragmentExtKt.java`, `com/wooya/mobile/base/activity/BaseFragmentPageActivity.java`, `com/wooya/mobile/base/fragment/BaseBottomFragmentPageDialog.java`, `com/wooya/mobile/base/fragment/BaseBottomSheetDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseComposeBottomSheetDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseComposeDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseComposePhotoDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseCustomDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseFragment.java`, `com/wooya/mobile/base/fragment/BaseMvpDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseMvpFragment.java`, `com/wooya/mobile/base/fragment/BaseMvpListFragment.java`, `com/wooya/mobile/base/fragment/BaseMvpListStatusDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseMvpStatusDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseStatusDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseTransparentBottomSheetDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseTransparentDialogFragment.java`
- **Dialogs (40)**: `com/hl/cocos/container/CocosWebViewGameDialog$Companion$startGame$1.java`, `com/hl/cocos/container/CocosWebViewGameDialog.java`, `com/tongdaxing/erban/libcommon/widget/dialog/CommonSelectPopupDialog.java`, `com/tongdaxing/xchat_core/redpacket/bean/ActionDialogInfo.java`, `com/tongdaxing/xchat_core/room/face/DynamicFaceDialogDelegate.java`, `com/wooya/mobile/activity/rain/LuckyRainDialog$onCreate$1$1$1$1.java`, `com/wooya/mobile/activity/rain/LuckyRainDialog$onCreate$1$1$4$1.java`, `com/wooya/mobile/activity/rain/LuckyRainDialogKt$Countdown$1$1.java`, `com/wooya/mobile/activity/rain/LuckyRainDialogKt$FallingItems$1$1.java`, `com/wooya/mobile/activity/rain/LuckyRainDialogKt$Play$2$1$1.java`, `com/wooya/mobile/activity/rain/LuckyRainDialogKt$Play$click$1.java`, `com/wooya/mobile/activity/rain/LuckyRainDialogKt$RainContent$8$1.java`, `com/wooya/mobile/activity/rain/LuckyRainDialogKt$showLuckyRainFontTest$composeView$1$1$1$1$1$1.java`, `com/wooya/mobile/activity/rain/LuckyRainDialogKt$stageEntrance$1$1.java`, `com/wooya/mobile/base/fragment/BaseBottomFragmentPageDialog.java`, `com/wooya/mobile/base/fragment/BaseBottomSheetDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseComposeBottomSheetDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseComposeDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseComposePhotoDialogFragment.java`, `com/wooya/mobile/base/fragment/BaseCustomDialogFragment.java`

## 8. مسارات الانتقال (Intent / NavController Transitions — 197)
- `a -> CocosMainProcessBridgeService`
- `MsgViewHolderFamilyTip -> FamilyHelpActivity`
- `FcmJumpActivity -> ActivityDetailActivity`
- `FcmJumpActivity -> StoreActivity`
- `FcmJumpActivity -> DynamicDetailActivity`
- `FcmJumpActivity -> SplashActivity`
- `NotificationClickReceiver -> RoomNotificationActivity`
- `ADBTestActivity$launchBusinessWhenDependenciesReady$1 -> UserInfoActivity`
- `ADBTestActivity$launchBusinessWhenDependenciesReady$1 -> RoomFrameLoopActivity`
- `MusicPlayerListActivity -> ScanLocalMusicListActivity`
- `MainPersonalChatActivity -> MessageSettingActivity`
- `MainPersonalChatActivity -> UserInfoActivity`
- `RoomCardSettingsActivity -> RoomManagerListActivity`
- `RoomManagerListActivity -> UserInfoActivity`
- `RoomSettingsActivity -> RoomPlayTipActivity`
- `RoomSettingsActivity -> RoomManagerListActivity`
- `RoomSettingsActivity -> AudioRoomBlackListActivity`
- `RoomSettingsActivity -> RoomBgStoreActivity`
- `RoomSettingsActivity -> RoomSelectMicBgActivity`
- `TeamChatActivity -> MessageSettingActivity`
- `TeamChatActivity -> ShareToFansActivity`
- `TeamChatActivity -> ShareToFriendsActivity`
- `RoomLuckyBagRecordActivity -> UserInfoActivity`
- `RoomShareScreenShotDialog -> DynamicCreateActivity`
- `AudioRoomDetailsFragment -> BaseFragmentPageActivity`
- `AudioRoomDetailsFragment -> RoomSettingsActivity`
- `BaseRoomDetailsFragment -> HourRankActivity`
- `BaseRoomDetailsFragment -> ShareToFansActivity`
- `BaseRoomDetailsFragment -> ShareToFriendsActivity`
- `BaseRoomDetailsFragment -> FeedbackActivity`
- `BaseRoomDetailsFragment -> RoomPersonalChatDialog`
- `BaseRoomDetailsFragment -> AudioRoomBlackListActivity`
- `BaseRoomDetailsFragment -> RoomManagerListActivity`
- `BaseRoomDetailsFragment -> RankingChatListActivity`
- `RoomGameDetailsFragment -> BaseFragmentPageActivity`
- `VideoRoomMasterDetailsFragment -> VideoRoomSettingActivity`
- `VideoRoomMasterMultiDetailsFragment -> VideoRoomSettingActivity`
- `VideoRoomSlaveDetailsFragment -> VideoRoomSettingActivity`
- `VideoRoomSlaveMultiDetailsFragment -> VideoRoomSettingActivity`
- `UserInfoDialog -> DynamicUserActivity`
- `UserInfoDialog -> DynamicMyActivity`
- `GiftTipLayout -> BillsActivity`
- `RoomSignUserActivity -> UserInfoActivity`
- `DaemonService -> NotificationClickReceiver`
- `FirebaseMessageService -> FcmJumpActivity`
- `MainActivity -> LoginActivity`
- `RoomNotificationActivity -> SplashActivity`
- `ActivityDetailActivity -> ShareToFansActivity`
- `ActivityDetailActivity -> ShareToFriendsActivity`
- `ActivityListActivity -> ActivityRuleActivity`
- `ActivityListUserActivity -> UserInfoActivity`
- `g -> ActivityListUserActivity`
- `CelebrityGiftEditActivity$takeSuccess$2$1 -> CelebrityGiftImageStyleActivity`
- `CelebrityGiftDetailFragment -> CelebrityGiftEditActivity`
- `DynamicClubDetailActivity -> ShareToFansActivity`
- `DynamicClubDetailActivity -> ShareToFriendsActivity`
- `DynamicClubDetailActivity -> DynamicCreateActivity`
- `DynamicClubManagerActivity -> DynamicClubCreateActivity`
- `DynamicClubUserBlackListActivity -> UserInfoActivity`
- `DynamicClubHelpDialog -> DynamicCreateActivity`
- `DynamicClubUserEmptyFragment -> DynamicCreateActivity`
- `CommentDetailActivity -> DynamicTopicActivity`
- `DynamicCreateActivity -> RecordDynamicVideoActivity`
- `DynamicCreateActivity -> DynamicSeeSelectActivity`
- `DynamicCreateActivity -> DynamicAtListActivity`
- `DynamicCreateActivity -> DynamicClubDetailActivity`
- `DynamicDetailActivity -> ShareToFansActivity`
- `DynamicDetailActivity -> ShareToFriendsActivity`
- `DynamicDetailActivity -> DynamicVideoDetailActivity`
- `DynamicDetailActivity -> DynamicTopicActivity`
- `DynamicDetailActivity -> UserInfoActivity`
- `DynamicDetailActivity -> DynamicLevelHelpActivity`
- `DynamicMyActivity -> DynamicDeleteActivity`
- `DynamicMyActivity -> DynamicSketchActivity`
- `DynamicNotifyActivity -> DynamicClubMembersActivity`
- `DynamicTopicActivity -> ShareToFansActivity`
- `DynamicTopicActivity -> ShareToFriendsActivity`
- `DynamicTopicActivity -> DynamicCreateActivity`
- `DynamicTopicListActivity -> DynamicTopicActivity`
- `DynamicTopicHelpDialog -> DynamicCreateActivity`
- `DynamicContentEditDialog -> DynamicAtListActivity`
- `DynamicInputFragment -> DynamicAtListActivity`
- `DynamicListFragment -> DynamicLoopVideoActivity`
- `DynamicMyPostFragment -> DynamicCreateActivity`
- `DynamicSquareFragment -> DynamicNotifyActivity`
- `DynamicVideoDetailFragment -> ShareToFansActivity`
- `DynamicVideoDetailFragment -> ShareToFriendsActivity`
- `FamilyActivity -> FamilyHelpActivity`
- `FamilyActivity -> FamilyCreateActivity`
- `FamilyActivity -> FamilyHomePageActivity`
- `FamilyAdminManagerActivity -> UserInfoActivity`
- `FamilyHomePageActivity -> ShareToFansActivity`
- `FamilyHomePageActivity -> ShareToFriendsActivity`
- `FamilyLeaderChangeActivity -> UserInfoActivity`
- `FamilyMemberManagerActivity -> FamilyLeaderChangeActivity`
- `FamilyMemberManagerActivity -> UserInfoActivity`
- `DiscoverMainFragment -> DynamicNotifyActivity`
- `LivePagerAttentionStreamsFragment -> AttentionListActivity`
- `SplashActivity -> LoginActivity`
- `SplashActivity -> MainActivity`
