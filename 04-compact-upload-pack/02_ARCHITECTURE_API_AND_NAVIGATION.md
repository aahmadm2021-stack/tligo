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

---

## خريطة الأدوار الكاملة ومنظور العرض (Roles & Perspectives Matrix)
- **إجمالي الكلاسات**: 402 | **مزدوج (Self/Other)**: 15 | **Master/Slave/Host**: 75 | **مشرفون/حظر**: 42 | **عائلة/نادي**: 56 | **وكالة/مشاهير**: 21 | **PK**: 25 | **VIP/CP**: 42

### فصل شارات المستخدم السبع (Gender/Age ≠ UserLevel ≠ RoomLevel ≠ VIP ≠ Medals)
| نوع الشارة | القاعدة | الإشارات في الكود |
| --- | --- | --- |
| **1) شارة النوع والعمر (Gender & Age Pill)** | كبسولة صغيرة بجانب الاسم للذكر/الأنثى + العمر — لا تدمجها مع المستوى أو VIP | gender (AppGlobalVariable), age (IMChatRoomMember), gender (IMChatRoomMember), gender (RankingItemInfo), gender (DynamicDetailBean), gender (DynamicUserInfo), gender (activity_user_info_modify.xml), birthday (activity_user_info_modify.xml) |
| **2) شارة مستوى الحساب / الثروة / الجاذبية (User / Wealth / Charm Level)** | مستوى إنفاق أو جاذبية الحساب الشخصي (`createLevelUrl` / `Wealth` / `Charm` / `Exper`) — منفصل تماماً عن النوع ومستوى الغرفة | wealthLevel (GameListInfo), charmLevel (AppGlobalVariable), charmLevel (RankingItemInfo), experLevel (RankingItemInfo), experLevel (RoomMemberComeInfo), createLevelUrl (BaseUrl) |
| **3) شارة مستوى الغرفة (Room Level)** | مستوى الغرفة نفسه من هدايا الحضور — لا يُخلط بمستوى حساب المستخدم | RoomLevelConfigBean (AppGlobalVariable), roomLevelUpConfig (AppGlobalVariable), RoomLevelConfigBean (DemoCache), roomLevelAddValue (UriProvider), roomLevelInfo (UriProvider), roomLevelMedalPics (UriProvider), roomlevel (layout_widget_multi_audio_micro.xml), roomlevel (view_stub_room_card_red_pack.xml) |
| **4) شارة مستوى المنشورات/اللحظات (Dynamic Level)** | مستوى تفاعل المنشورات فقط (`DynamicLevelHelpActivity`) | dynamicLevelInfo (UriProvider), DynamicLevelInfoBean (DynamicLevelInfoBean), DynamicLevelHelpActivity (DynamicDetailActivity), DynamicLevelInfoBean (DynamicLevelHelpActivity), DynamicLevelHelpActivity (DynamicLevelHelpActivity), dynamicLevelInfoBean (DynamicLevelHelpActivity) |
| **5) شارة الـ VIP والنبلاء (VIP / Noble)** | اشتراك مدفوع بامتيازات (`vipGrade`, `nobleLevel`, `loadNobleIcon`) — منفصل عن مستوى الثروة المجاني | VipDetailInfo (AppGlobalVariable), VipDetailInfo (IMChatRoomMember), vipDetailInfo (IMChatRoomMember), VipDetailInfo (RoomMemberComeInfo), vipDetailInfo (RoomMemberComeInfo), loadNobleIcon (ImgExtKt) |
| **6) شارة الوكالة / المشاهير / الرسمية (Agency / Celebrity / Official)** | اعتماد وكيل شحن أو مضيف وكالة أو شخصية مشهورة (`isAgent`, `isGuildManager`, `svga_user_info_agent`) | celebritygift (CelebrityGiftDetailBean), celebritygift (CelebrityGiftInfoBean), isAgent (BaseUrl), isOfficial (IMMessageCoreImpl), isAgent (UserInfo), isGuildManager (UserInfo) |
| **7) الميداليات وشارات الإهداء (Medals & WearBadges)** | ميداليات إنجاز أو هدايا قابلة للارتداء (`WearBadgeView`, `UserBadgeView2`, `MedalWall`, `setupGiftBadgeView`) | medalList (MedalRankUserInfo), MedalWallInfoBean (MedalWallInfoBean), MedalWallListBean (MedalWallListBean), MedalWallInfoBean (MedalWallListBean), medalList (MedalWallListBean), UserBadgeView2 (UserInfoDialog), MedalWallMedalsLayout (activity_medal_wall.xml), user_medals_view (dialog_user_info.xml) |

### أزواج الشاشات المتقابلة حسب الدور (لا تخلط بينها!)
| المجال | الدور 1 | الدور 2 |
| --- | --- | --- |
| البث المدفوع (Ticket Flow) | Host Setup (Prepare): `PaidLivePrepareAdapter` | Viewer / Ticket Purchase: `PaidLiveDetailAdapter` |
| البث المدفوع (Ticket Flow) | Host Setup (Prepare): `PaidLivePrepareDialog` | Viewer / Ticket Purchase: `PaidLiveDetailDialog` |
| غرفة البث (Host vs Co-Host) | Master / Host: `VideoRoomMasterDetailsFragment` | Slave / Co-Host: `VideoRoomSlaveDetailsFragment` |
| غرفة البث (Host vs Co-Host) | Master / Host: `VideoRoomMasterMultiDetailsFragment` | Slave / Co-Host: `VideoRoomSlaveMultiDetailsFragment` |
| تحدي الفريق (PK) | Team PK Leader: `VideoTeamPkLeaderInviteDialog` | Invited User / Challenger: `VideoTeamPkUserInviteDialog` |
| الملف الشخصي (Self vs Visitor) | للمستخدم نفسه (Owner): `MineCenterFragment / ModifyUserInfoActivity` | لمستخدم آخر (Visitor): `UserInfoActivity / ModifyUserInfoActivity` |
| العائلة / القبيلة (Family Hierarchy) | القائد / المشرف / الطلبات: `FamilyAdminManagerActivity, FamilyLeaderChangeActivity, FamilyHomeApplysAdapter` | الأعضاء العاديون: `FamilyMemberBean, FamilyMemberInvitedAttachment` |
| النادي (Club Hierarchy) | إدارة / حظر النادي: `DynamicClubCreateActivity, DynamicClubManagerActivity, DynamicClubUserBlackListActivity` | أعضاء النادي: `DynamicClubMembersActivity, DynamicClubMembersAdapter` |
| رقابة الغرفة (Moderation) | المشرفون والتحذير: `RoomManagers, RoomManagerChangedActionStrategy` | المحظورون / القائمة السوداء: `RoomBlackPresenter, IRoomBlackView` |

### شاشات العرض المزدوج (Self vs Visitor)
| الشاشة | للمستخدم نفسه (Self) | لمستخدم آخر (Other) |
| --- | --- | --- |
| `FamilyTipAttachment` | currentUid | targetUser |
| `RoomManagerChangedActionStrategy` | isOwner | Blacklist |
| `MsgViewHolderFamilyTip` | currentUid | targetUser |
| `DressUpPresenter` | getCurrentUserId, WalletInfo, walletInfo | targetUid |
| `TeamChatActivity` | currentUid | SendGiftDialog, sendGiftDialogE, sendGiftDialog |
| `VideoRoomDetailsFragment` | getCurrentUserId | Blacklist |
| `VideoMultiMicroView` | isOwner | targetUid |
| `SendGiftDialog` | currentUid, wallet, WalletActivity | targetUid, SendGiftAttachment, SendGiftDialog |
| `DynamicDetailActivity` | getCurrentUserId | SendGiftDialog, sendGiftDialog, SendGiftDialog_RESULT |
| `DynamicMyActivity` | currentUid | targetUid |
| `DynamicListFragment` | currentUid, getCurrentUserId | SendGiftDialog, sendGiftDialog, SendGiftDialog_RESULT |
| `DynamicMyPostFragment` | currentUid | targetUid |
| `MineCenterFragment` | getCurrentUserId | UserBlackTabActivity, followNum |
| `MinePresenter` | getCurrentUserId | targetUid |
| `ModifyUserInfoActivity` | - | - |

### ملفات XML التي تحوي عناصر أدوار
| `res/layout/activity_cp_space.xml` | Domain Role Layout | cp_space |
| `res/layout/activity_dynamic_club_manager.xml` | Domain Role Layout | club_manager |
| `res/layout/activity_family_set_leader.xml` | Domain Role Layout | family_leader |
| `res/layout/activity_room_card_setting.xml` | Domain Role Layout | room_manager |
| `res/layout/activity_room_setting.xml` | Domain Role Layout | room_manager |
| `res/layout/activity_user_info.xml` | Other-User/Visitor UI controls | tv_follow |
| `res/layout/activity_video_room_master_finished.xml` | Domain Role Layout | master |
| `res/layout/activity_wallet_normal.xml` | Self/Owner UI controls | my_wallet |
| `res/layout/dialog_layout_naming_gift_wall_rank.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/dialog_layout_room_master_background.xml` | Domain Role Layout | master |
| `res/layout/dialog_send_gift.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/dialog_user_info.xml` | Other-User/Visitor UI controls | tv_follow, send_gift |
| `res/layout/dialog_video_room_master_exit.xml` | Domain Role Layout | master |
| `res/layout/dialog_video_team_pk_leader_invite.xml` | Domain Role Layout | pk_leader |
| `res/layout/fragment_audio_room_detail.xml` | Domain Role Layout | master |

---

## أنظمة الغرف (صوت/فيديو)، الـ VIP، القنابل، متجر الإطارات والدخوليات، والهدايا/SVGA
- **الغرف**: صوتية (`71` كلاس) مقابل فيديو مباشر (`42` كلاس)
- **VIP/Noble**: `31` كلاس، `60` مورد | **القنابل/صناديق الحظ**: `63` كلاس | **متجر الإطارات والدخوليات**: `55` كلاس، `46` مورد | **الهدايا وSVGA**: `282` كلاس، `128` ملف/مرجع `.svga`

### فصل الغرف الصوتية عن الفيديو (قاعدة منع الخلط)
- **صوتية (Audio/Mic Grid)**: `IMChatRoomMember`, `AudioRoomPKMsgAttachment`, `AudioRoomPkMsgActionStrategy`, `QueueChangedActionStrategy`, `VoiceRoomConfigMainAreaNoticeStrategy`, `ChatRoomMessage`, `GameRoomMusicPlayer`, `AvRoomDataManager`
- **فيديو (Camera/Master-Slave/PK)**: `VideoRoomTagInfo`, `FaceUnityBeautyAPI`, `FaceUnityBeautyAPIImpl`, `FaceBeautySource`, `VideoRoomPkPredictedDoingNoticeStrategy`, `VideoRoomPkPredictedResNoticeStrategy`, `VideoRoomPkPropUseNoticeStrategy`, `AvRoomVideoTeamPkData`

### VIP (الأدوار والموارد)
- `SendVipAttachment` -> VIP Buyer / Gifter (شراء/إهداء VIP)
- `SendVipStateAttachment` -> VIP Buyer / Gifter (شراء/إهداء VIP)
- `CustomAttachParser` -> VIP Model / Controller
- `RankItemInfo` -> VIP Tiers & Privileges Showcase
- `NIMSendVipBean` -> VIP Buyer / Gifter (شراء/إهداء VIP)
- `VipDetailInfo` -> VIP Tiers & Privileges Showcase
- `VipProdBean` -> VIP Gating / Badge / Entrance Effect
- `VipProdListBean` -> VIP Model / Controller

### القنابل وصناديق الحظ (آلية العمل)
- `BlindBoxConfig` -> 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State)
- `BlindBoxGiftAttachment` -> 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State)
- `BlindBoxGiftItem` -> 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State)
- `BlindBoxNewest` -> 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State)
- `BlindBoxRankItem` -> 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State)
- `BlindBoxRecordItem` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `BombCarouseBean` -> 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State)
- `BombLevelReward` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)

### متجر الإطارات والدخوليات (الأدوار والآلية)
- `IMChatRoomMember` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `RankingItemInfo` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `RoomMemberComeInfo` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `DressInfo` -> متجر الزينة والمظهر (Cosmetic Store / Model)
- `ComboGiftUIModel` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `GiftReceiveInfo` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `HourRankBean` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `RankItemInfo` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `RoomRankInfo` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `CpHeadWear` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)

### أبرز ملفات ومراجع `.svga` ومكانها
| المرجع / المسار | الدور | المكان |
| --- | --- | --- |
| `assets/giftBanner/gift_full_banner_level1.svga` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/giftBanner/gift_full_banner_level2.svga` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/giftBanner/gift_full_banner_level3.svga` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/giftBanner/gift_full_banner_level4.svga` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/home/home_room_running.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home/main_tab1.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home/main_tab2.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home/main_tab3.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home/main_tab4.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/linkMic/audiolianmicro.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/linkMic/inlianmicro.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/linkMic/inlianmicroleft.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/linkMic/inlianmicroright.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/local_resource.json` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/luckyPound/1.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/10.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/2.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/3.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/4.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/5.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |

---

## المخطط الدقيق للغرفة الصوتية: الشاشات، الإعدادات، والأيقونات (`02-decompiled/AUDIO_VOICE_ROOM_BLUEPRINT.md`)
- **الإحصاء**: `134` شاشة/حوار غرفة صوتية | `104` ملف XML | `254` أيقونة/Drawable | `29` عنصر إعدادات وتحكم
- **شبكة المايكات**: Layout `fragment_room_error_finish.xml` -> Grid columns `spanCount = 3` ; Class `PartyModeSelectDialog` -> `GridLayoutManager(span = 3)` ; Class `RoomFinishFragment` -> `GridLayoutManager(span = 3)`

| شاشة / حوار الغرفة الصوتية | المنطقة | الدور | الـ XML المرتبط |
| --- | --- | --- | --- |
| `AppViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomDetailPresenter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomDetailsFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Dual Role (Host/Admin vs On-Mic vs Listener) | `res/layout/layout_ok_cancel_dialog.xml` |
| `AudioRoomPKMsgAttachment` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomPkContributeDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomPkEndTipDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_end_tip.xml` |
| `AudioRoomPkInvateWaitTimeDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_party_room_pk_start_match.xml` |
| `AudioRoomPkInviteDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_invite.xml` |
| `AudioRoomPkKeepCountDownDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_invite.xml` |
| `AudioRoomPkModeSelectDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomPkMsgActionStrategy` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` |
| `AudioRoomPkMvpDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomPkOkCancelDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_ok_cancel.xml` |
| `AudioRoomPkOkCancelDialog2` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_ok_cancel2.xml` |
| `AudioRoomPkOperationBaseDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomPkPiazzaDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_party_room_pk_piazza.xml` |
| `AudioRoomPkPresenter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomPkProgressBarView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/layout_audio_pk_progress_bar.xml` |
| `AudioRoomPkPropHelpDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomPkPropLayout` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomPkPropSelectDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomPkQuizRankListFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/fragment_audio_pk_quiz_no_data.xml` |

### إعدادات الغرفة الصوتية المكتشفة
- `tv_tip` (XML <TextView>) — `输入密码啊啊啊啊啊 ` in `fragment_room_error_password.xml`
- `et_password` (XML <EditText>) — `-` in `fragment_room_error_password.xml`
- `tv_title` (XML <TextView>) — `Personal effects` in `activity_room_settings_by_audience.xml`
- `tv_price` (XML <TextView>) — `-` in `item_view_store_theme.xml`
- `tv_expiry_time` (XML <TextView>) — `-` in `item_view_store_theme.xml`
- `tv_price` (XML <TextView>) — `-` in `item_view_store_room_bg.xml`
- `tv_expiry_time` (XML <TextView>) — `-` in `item_view_store_room_bg.xml`
- `tvChangeAvatar` (XML <TextView>) — `Room Cover Display` in `activity_room_setting.xml`
- `tv_title` (XML <TextView>) — `Sound Effects` in `activity_room_settings_audio_effect.xml`
- `tv_room_lian_micro_online_num` (XML <TextView>) — `-` in `dialog_lian_micro_apply.xml`
- `btn_room_lian_micro_video` (XML <TextView>) — `Video Living` in `dialog_lian_micro_apply.xml`
- `btn_room_lian_micro_audio` (XML <TextView>) — `Voice Living` in `dialog_lian_micro_apply.xml`
- `switch_micro` (XML <SwitchCompat>) — `-` in `dialog_micro_apply_list.xml`
- `music_voice_seek` (XML <SeekBar>) — `-` in `dialog_voice_seek.xml`
- `music_voice_number` (XML <TextView>) — `100%` in `dialog_voice_seek.xml`
- `voice_seek` (XML <SeekBar>) — `-` in `dialog_voice_seek.xml`
- `voice_number` (XML <TextView>) — `50%` in `dialog_voice_seek.xml`
- `tv_quiz_time` (XML <TextView>) — `60s` in `layout_audio_mic_pk.xml`
- `tv_room_video_micro_guest_name` (XML <TextView>) — `-` in `layout_video_micro_guest.xml`
- `tv_room_video_micro_guest_name_tips` (XML <TextView>) — `-` in `layout_video_micro_guest.xml`

### أيقونات الغرفة الصوتية حسب المكان
- **1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) (105)**: `@drawable/bg_33000000_c15`, `@drawable/bg_audio_mic_charm`, `@mipmap/bg_lian_micro_dialog_apply`, `@mipmap/bg_lian_micro_dialog_close`, `@mipmap/bg_lian_micro_dialog_wait`, `@drawable/bg_micro_apply_list`, `@drawable/bg_micro_apply_list_header`, `@drawable/bg_micro_connecting_tips`, `@mipmap/bg_movie_fullscreen_mic_position`, `@drawable/bg_movie_fullscreen_mic_ring`, `@drawable/bg_room_audio_default`, `@drawable/bg_room_audio_owner_head`, `@mipmap/bg_video_micro_guest_disable_mic`, `@mipmap/bg_video_micro_guest_down_mic`, `@drawable/bitmap_ic_room_video_contribute`
- **2) الشريط العلوي (Top Bar / Minimize / Close / Rank) (60)**: `@drawable/bg_rank_tv_diamond_count`, `@drawable/bitmap_ic_online_become_vip_end`, `@drawable/bitmap_online_vip_member1`, `@drawable/bitmap_online_vip_member10`, `@drawable/bitmap_online_vip_member2`, `@drawable/bitmap_online_vip_member3`, `@drawable/bitmap_online_vip_member4`, `@drawable/bitmap_online_vip_member5`, `@drawable/bitmap_online_vip_member6`, `@drawable/bitmap_online_vip_member7`, `@drawable/bitmap_online_vip_member8`, `@drawable/bitmap_online_vip_member9`, `@drawable/content_empty`, `@drawable/dialog_background`, `@mipmap/ic_audio_manager_flag`
- **3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) (50)**: `@drawable/bg_live_msg_default`, `@drawable/bitmap_ic_room_custom_info`, `@mipmap/ic_audio_pk_quiz_result_bg1`, `@mipmap/ic_audio_pk_quiz_result_bg2`, `@mipmap/ic_audio_pk_quiz_result_item_bg1`, `@mipmap/ic_audio_pk_result_has_settled`, `@mipmap/ic_audio_pk_room_bg`, `@mipmap/ic_audio_pk_room_progress_bg`, `@mipmap/ic_audio_pk_room_progress_center`, `@mipmap/ic_audio_pk_sender_tab_green_normal`, `@mipmap/ic_audio_pk_sender_tab_red_select`, `@mipmap/ic_audo_room_dialog_bg1`, `@mipmap/ic_audo_room_dialog_bg2`, `@mipmap/ic_audo_room_dialog_bg3`, `@mipmap/ic_audo_room_dialog_bt1`
- **4) الإعدادات والمؤثرات الصوتية (Settings / BG / Mixer) (18)**: `@drawable/arrow_left_black`, `@drawable/arrow_right`, `@drawable/bg_b_ff7252_r_21`, `@mipmap/bg_room_video_default`, `@drawable/bg_room_video_finish_btn`, `@mipmap/ic_dialog_bg_switch_movie`, `@mipmap/ic_dialog_common_confim_bg`, `@mipmap/ic_dialog_disco_bg`, `@mipmap/ic_room_set_avatar_edit`, `@mipmap/ic_search_clear`, `@mipmap/ic_store_dialog_bg`, `@mipmap/ic_store_dialog_bg3`, `@mipmap/ic_store_item_bg`, `@mipmap/ic_store_item_mark`, `@mipmap/ic_store_item_play`
- **5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) (21)**: `@mipmap/ic_arrow_down`, `@mipmap/ic_dialog_disco_select_1`, `@mipmap/ic_dialog_disco_select_2`, `@mipmap/ic_dialog_disco_select_3`, `@mipmap/ic_movie_collection`, `@mipmap/ic_movie_favorite_button_filled`, `@mipmap/ic_movie_favorite_button_outline`, `@mipmap/ic_room_video_finish`, `@mipmap/ic_room_video_finsih_home`, `@drawable/ic_room_voice_thumb`, `@mipmap/ic_search_title`, `@mipmap/ic_state_empty`, `@mipmap/icon_fd8534_shape`, `@mipmap/icon_finish_attentions_already`, `@mipmap/icon_little_search`

- **نقاط API الغرفة الصوتية**: `[POST] /room/attention/attentions -> com.tongdaxing.xchat_core.mvi.api.ServerApi.doAttentionRoom() : hxb<ServiceResult<Object>>`, `[GET] /search/roomV2 -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getAllList() : Object`, `[GET] /room/user/list -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getRoomUserList() : Object`

---

## إعادة بناء الخادم الخلفي وصفحات H5 (`02-decompiled/BACKEND_AND_H5_BLUEPRINT.md`)
- **الإجمالي**: `581` مسار API (`UriProvider` + `Retrofit` + `WS`) | `561` نموذج `DTO/Bean/JSONObject` | `143` حدث WebSocket/IM | `141` جدول `switch` | `95` دالة JSBridge
- **خوادم التطبيق الأساسية**: `HULE_SERVER_URL=https://game-res.ligoliveapp.com`, `JAVA_WEB_CDN_URL=https://cdnligo.vchat-onlie.com`, `JAVA_WEB_URL=https://ligo.vchat-onlie.com`, `LODO_SERVER_URL=https://d2vu5cbnzmqthq.cloudfront.net/games`, `DEFAULT_FLAG_URL=https://pic.vchat-onlie.com/country/flag/ic_pakistan.png`, `ACCESS_URL=https://picwooyalive.vchat-onlie.com`, `rechargeCampaignUrl=https://pic.vchat-onlie.com/build_v/index.html#/longRecharge?entryType=1`
- **المصادقة والترويسات**: `encrypt (CocosResManager$unzipCocosZipFile$1)`, `token (a)`, `ticket (AppGlobalVariable)`, `sign (UriProvider)`, `ticket (UriProvider)`, `token (UriProvider)`, `ticket (AuthCoreImpl)`, `Ticket (AuthCoreImpl)`, `token (FirebaseAuthManager)`, `sign (FirebaseAuthManager)`

### توزيع المسارات حسب الأنظمة
- **2) Voice/Audio Room, Mic & PK (118)**: `POST/HTTP room/voice/pk/invite/agree`, `POST/HTTP room/voice/pk/handle/retain`, `POST/HTTP room/connectMic/agree`, `POST room/connectMic/apply`, `POST/HTTP audio/delAudio`, `GET/HTTP room/voice/pk/invite/agency/list`
- **3) Live Rooms & Moderation (109)**: `POST imroom/v1/markChatRoomBlackList`, `GET/HTTP anchor/mission/get/missionIcon`, `POST/HTTP room/bg/purchase`, `POST/HTTP room/mode/purchase`, `HTTP room/honor/throne/changeHonorThrone`, `GET/HTTP room/attention/checkAttentions`
- **General / Other (69)**: `POST photo/upload`, `HTTP external/admin/resetRoom`, `HTTP external/admin/resetUser`, `HTTP official/letter/changeRedRemind`, `HTTP official/letter/changeShowStatus`, `GET version/get`
- **10) Family, Club & Moments (Dynamic) (67)**: `HTTP family/v2/appointmentDeputyPatriarch`, `GET/HTTP club/getInfo`, `HTTP club/exit`, `GET/HTTP club/getChangeMemberList`, `GET/HTTP club/getHotList`, `GET/HTTP club/getJoinList`
- **8) User Profile, Badges, Levels & Social (63)**: `POST user/blacklist/add`, `GET/HTTP user/cp/base/info`, `GET/HTTP user/checkUserOperation`, `GET/HTTP user/checkUserOperationFamily`, `HTTP user/relation/chooseView`, `HTTP club/black`
- **1) Auth, Account & Security (34)**: `HTTP acc/online`, `HTTP acc/appealUnBlock`, `POST/HTTP user/applyBidingPhone`, `POST/HTTP user/phone/auth/replace`, `POST/HTTP user/replace`, `GET/HTTP user/confirm`
- **6) Gifts, Backpack & SVGA (28)**: `GET/HTTP giftCar/list`, `HTTP giftCar/use`, `HTTP family/v2/thankGift`, `POST/HTTP family/v2/updateFamilyGiftMsg`, `GET/HTTP gift/getGamePopConfig`, `GET/HTTP gift/bar/actInlet`
- **7) Store (Frames, Entrances & Themes) (25)**: `HTTP headwear/use`, `HTTP chatPic/user/using`, `GET/HTTP chatPic/list`, `HTTP chatPic/use`, `GET/HTTP user/dress/userHaveDress`, `GET/HTTP client/getGameEntranceLimit`
- **11) Rankings, Events & H5 Pages (23)**: `GET/HTTP allrank/hotRecommend`, `HTTP banner/activity/popup`, `GET/HTTP banner/list`, `HTTP banner/reduceBannerRedRemind`, `GET/HTTP explore/getFullBanner`, `GET/HTTP explore/getMineBanner`
- **5) Bombs, LuckyBoxes & Games (21)**: `HTTP crystal/eden/rocket/carouse`, `GET/HTTP crystal/eden/rocketCrystalInfo`, `HTTP crystal/eden/mark`, `HTTP crystal/eden/rocketRecord`, `HTTP crystal/eden/drawRecord`, `HTTP crystal/eden`
- **9) Wallet, Recharge & Agency (18)**: `HTTP charge/agent/banner`, `GET/HTTP charge/agent/users/list`, `HTTP charge/popo/ban/today/game/pop`, `HTTP charge/popo/isFirstCharge`, `POST/HTTP charge/popo/upload/unPay`, `GET/HTTP google/check/order`
- **4) VIP & Noble System (4)**: `HTTP vip/give`, `HTTP vip/give/receive`, `GET/HTTP vip/prod/list`, `GET/HTTP search/vip/giveRecord`
- **Real-Time Socket / IM (2)**: `WS `, `WS `

### أكواد رسائل Socket المستعادة (`dexlib2 switch`)
- `aia.g`: cases `[0, 1, 2]`
- `c93.g`: cases `[0, 1, 2, 3, 4, 5, 6, 7]`
- `tg.a`: cases `[0, 1, 2]`
- `tg.c`: cases `[0, 1, 2]`
- `ll.handleMessage`: cases `[0, 1]`
- `gy.a`: cases `[0, 1]`
- `qlb.c`: cases `[0, 1]`
- `qlb.execute`: cases `[0, 1]`

### جسر صفحات H5 والـ WebView
- **JS Bridges**: `a.String getAppName()`, `a.String getAppVersion()`, `a.String getLanguage()`, `a.long getRoomId()`, `a.String getTicket()`, `a.String getUid()`, `a.void openChargePage()`, `c.void closeWin()`, `c.String getAppName()`, `c.String getAppVersion()`
- **H5 Endpoints/URLs**: `https://ligo.vchat-onlie.com/mm/luckdraw/index.html`, `https://ligo.vchat-onlie.com/allrank/geth5`, `https://cdnligo.vchat-onlie.com/build_v/index.html#/rankReward?isAgent=`, `https://pic.vchat-onlie.com/build_v/index.html#/longRecharge?entryType=1`, `/allrank/geth5`, `https://www.youtube.com/watch?v=`, `https://www.youtube.com/results?search_query=`, `BaseUrl.createLevelUrl()`, `BaseUrl.getAnchorMissionTask()`

---

## نواة الخادم الخلفي الحقيقي المولّدة تلقائياً (`05-real-backend-starter/`)
- **المكوّنات**: Node.js + Express + `better-sqlite3` (21 SQL tables) + JWT Auth + WebSocket (`/ws`) + Local H5 (1 pages) مع ربط `581` مسار API.

---

# خريطة الـ APIs، نماذج البيانات، وقواعد التخزين — com.wooya.mobile

## 1. الروابط المكتشفة (43)
### أ) روابط الخلفية المحتملة للتطبيق (33)
- `https://wooya-9fe6a.firebaseio.com`
- `https://picwooyalive.vchat-onlie.com/`
- `https://pic.vchat-onlie.com/`
- `https://pic.vchat-onlie.com/video/1729523415473.mp4`
- `https://pic.vchat-onlie.com/video/1729523452516.mp4`
- `https://game-res.ligoliveapp.com`
- `https://cdnligo.vchat-onlie.com`
- `https://ligo.vchat-onlie.com`
- `https://d2vu5cbnzmqthq.cloudfront.net/games`
- `https://pic.vchat-onlie.com`
- `https://game-res.vchat-onlie.com/ligo`
- `https://beta.ligo.wooyavip.com`
- `https://ligo.res.wooyavip.com`
- `https://d2vu5cbnzmqthq.cloudfront.net/tests`
- `https://beta.games.shijianline.cn/ligo`
- `https://pic.vchat-onlie.com/country/flag/ic_pakistan.png`
- `https://pic.vchat-onlie.com/build_v/index.html#/longRecharge?entryType=1`
- `wss://ligo.im.vchat-onlie.com/`
- `wss://ligo.im.wooyavip.com/`
- `https://pic.vchat-onlie.com/video/1722924937896.mp4`
- `https://pic.vchat-onlie.com/video/1722924968860.mp4`
- `https://www.youtube.com/watch?v=`
- `https://www.youtube.com/results?search_query=`
- `https://issuetracker.google.com/issues/new?component=618491&template=1257717`
- `https://firebase.google.com/support/guides/disable-analytics`
- `https://api2.branch.io/`
- `https://aomedia.org/emsg/ID3`
- `https://developer.apple.com/streaming/emsg-id3`
- `https://app-measurement.com/a`
- `https://app-measurement.com/s/d`
- `https://kotl.in/issue`
- `http://ns.adobe.com/xap/1.0/`
- `https://bnc.lt/a/`

### ب) روابط WebSocket (2)
- `wss://ligo.im.vchat-onlie.com/`
- `wss://ligo.im.wooyavip.com/`

### ج) روابط SDKs الخارجية (10)
- `https://www.googleapis.com/youtube/v3/videos`
- `https://www.googleapis.com/youtube/v3/search`
- `https://www.baidu.com/`
- `http://dashif.org/thumbnail_tile`
- `http://dashif.org/guidelines/thumbnail_tile`
- `http://dashif.org/guidelines/trickmode`
- `http://dashif.org/guidelines/last-segment-number`
- `https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread`
- `https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.`
- `https://firebaseappcheck.googleapis.com/v1/projects/`

## 2. واجهات Retrofit / HTTP (279)
- `[GET] /banner/list -> com.tongdaxing.xchat_core.mvi.api.ServerApi.bannerList() : hxb<ServiceResult<List<BannerInfo>>>`
- `[POST] /club/invite -> com.tongdaxing.xchat_core.mvi.api.ServerApi.clubInvite() : Object`
- `[POST] /room/attention/attentions -> com.tongdaxing.xchat_core.mvi.api.ServerApi.doAttentionRoom() : hxb<ServiceResult<Object>>`
- `[GET] /search/roomV2 -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getAllList() : Object`
- `[GET] /acc/sms -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getAuthLoginSmsCode() : hxb<ServiceResult<Object>>`
- `[GET] /fans/fanslist -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getFansList() : Object`
- `[GET] /fans/following -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getFollowersList() : Object`
- `[GET] /allrank/geth5 -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getRankList() : Object`
- `[GET] /user/recent/contacts -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getRecentContactsList() : Object`
- `[GET] /room/user/list -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getRoomUserList() : Object`
- `[GET] /fans/attention/followers -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getShareFansList() : Object`
- `[GET] /fans/attention/friends -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getShareFriendsList() : Object`
- `[POST] /user/turingShield -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getTuringShield() : hxb<ServiceResult<Object>>`
- `[GET] /level/exeperience/get -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getUserExperInfo() : hxb<ServiceResult<UserExperInfo>>`
- `[GET] /user/grade/list -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getUserGradeList() : hxb<ServiceResult<GiftPagerSelectorInfo>>`
- `[GET] /gift/namingList -> com.tongdaxing.xchat_core.mvi.api.ServerApi.giftNamingInfo() : hxb<ServiceResult<List<GiftInfo>>>`
- `[POST] /fans/like -> com.tongdaxing.xchat_core.mvi.api.ServerApi.praised() : Object`
- `[GET] /allrank/geth5 -> com.tongdaxing.xchat_core.mvi.api.ServerApi.requestRankList() : hxb<ServiceResult<RankInfo>>`
- `[GET] /user/v3/get -> com.tongdaxing.xchat_core.mvi.api.ServerApi.requestUserInfo() : Object`
- `[HTTP] https://ligo.vchat-onlie.com/acc/online -> UriProvider.accOnline() (1) Auth, Account & Security)`
- `[HTTP] https://ligo.vchat-onlie.com/acc/appealUnBlock -> UriProvider.acceptAppealUnBlock() (1) Auth, Account & Security)`
- `[POST] https://ligo.vchat-onlie.com/photo/upload -> UriProvider.addPhoto() -> UserCoreImpl (General / Other)`
- `[POST] https://ligo.vchat-onlie.com/imroom/v1/markChatRoomBlackList -> UriProvider.addRoomBlackList() -> IMNetEaseManager (3) Live Rooms & Moderation)`
- `[POST] https://ligo.vchat-onlie.com/user/blacklist/add -> UriProvider.addUserBlackList() -> IMNetEaseManager -> MinePresenter (8) User Profile, Badges, Levels & Social)`
- `[HTTP] https://ligo.vchat-onlie.com/external/admin/resetRoom -> UriProvider.adminResetRoom() (General / Other)`
- `[HTTP] https://ligo.vchat-onlie.com/external/admin/resetUser -> UriProvider.adminResetUser() (General / Other)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/invite/agree -> UriProvider.agreeAudioPk() (2) Voice/Audio Room, Mic & PK)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/handle/retain -> UriProvider.agreeKeepAudioPk() (2) Voice/Audio Room, Mic & PK)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/room/connectMic/agree -> UriProvider.agreeMicroApply() (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/allrank/hotRecommend -> UriProvider.allRankHotRecommend() (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/anchor/mission/get/missionIcon -> UriProvider.anchorMissionGetMissionIcon() (3) Live Rooms & Moderation)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/user/applyBidingPhone -> UriProvider.applyBindPhone() (1) Auth, Account & Security)`
- `[POST] https://ligo.vchat-onlie.com/room/connectMic/apply -> UriProvider.applyLianMicro() -> VideoRoomDetailPresenter (2) Voice/Audio Room, Mic & PK)`
- `[HTTP] https://ligo.vchat-onlie.com/family/v2/appointmentDeputyPatriarch -> UriProvider.appointmentDeputyPatriarch() (10) Family, Club & Moments (Dynamic))`
- `[POST/HTTP] https://ligo.vchat-onlie.com/audio/delAudio -> UriProvider.audioDelete() (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/invite/agency/list -> UriProvider.audioPkAgencyList() (2) Voice/Audio Room, Mic & PK)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/cancel -> UriProvider.audioPkCancel() (2) Voice/Audio Room, Mic & PK)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/finish -> UriProvider.audioPkFinish() (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/invite/follow/list -> UriProvider.audioPkFollowList() (2) Voice/Audio Room, Mic & PK)`
- `[HTTP] https://ligo.vchat-onlie.com/room/voice/pk/history -> UriProvider.audioPkHistory() (2) Voice/Audio Room, Mic & PK)`
- `[HTTP] https://ligo.vchat-onlie.com/room/voice/pk/invite/retain -> UriProvider.audioPkKeep() (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/invite/recommend/list -> UriProvider.audioPkRecommend() (2) Voice/Audio Room, Mic & PK)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/start -> UriProvider.audioPkStart() (2) Voice/Audio Room, Mic & PK)`
- `[HTTP] https://ligo.vchat-onlie.com/audio/replace -> UriProvider.audioReplace() (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/invite/search -> UriProvider.audioRoomPkInviteSearch() (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/senders/rank -> UriProvider.audioRoomPkSendersList() (2) Voice/Audio Room, Mic & PK)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/audio/upload -> UriProvider.audioUpload() (2) Voice/Audio Room, Mic & PK)`
- `[HTTP] https://ligo.vchat-onlie.com/dynamic/manage/limit -> UriProvider.banDynamic() (2) Voice/Audio Room, Mic & PK)`
- `[HTTP] https://ligo.vchat-onlie.com/banner/activity/popup -> UriProvider.bannerActivityPopup() (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/banner/list -> UriProvider.bannerList() (11) Rankings, Events & H5 Pages)`
- `[HTTP] https://ligo.vchat-onlie.com/banner/reduceBannerRedRemind -> UriProvider.bannerReduceBannerRedRemind() (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/user/cp/base/info -> UriProvider.baseCoupleInfo() (8) User Profile, Badges, Levels & Social)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/user/phone/auth/replace -> UriProvider.binderPhoneByFirebaseAuth() (1) Auth, Account & Security)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/user/replace -> UriProvider.binderPhoneByNetEaseAuth() (1) Auth, Account & Security)`
- `[HTTP] https://ligo.vchat-onlie.com/crystal/eden/rocket/carouse -> UriProvider.bombCarouse() (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/crystal/eden/rocketCrystalInfo -> UriProvider.bombCrystalInfo() (5) Bombs, LuckyBoxes & Games)`
- `[HTTP] https://ligo.vchat-onlie.com/crystal/eden/mark -> UriProvider.bombMark() (5) Bombs, LuckyBoxes & Games)`
- `[HTTP] https://ligo.vchat-onlie.com/crystal/eden/rocketRecord -> UriProvider.bombRecord() (5) Bombs, LuckyBoxes & Games)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/room/bg/purchase -> UriProvider.buyRoomBg() (3) Live Rooms & Moderation)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/room/mode/purchase -> UriProvider.buyRoomMode() (3) Live Rooms & Moderation)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/room/voice/pk/invite/cancel -> UriProvider.cancelInviteRoomPk() (2) Voice/Audio Room, Mic & PK)`
- `[POST] https://ligo.vchat-onlie.com/room/connectMic/cancel -> UriProvider.cancelLianMicroApply() -> VideoRoomDetailPresenter (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/giftCar/list -> UriProvider.carList() (6) Gifts, Backpack & SVGA)`
- `[HTTP] https://ligo.vchat-onlie.com/giftCar/use -> UriProvider.changeCarState() (6) Gifts, Backpack & SVGA)`
- `[HTTP] https://ligo.vchat-onlie.com/headwear/use -> UriProvider.changeHeadWearState() (7) Store (Frames, Entrances & Themes))`
- `[HTTP] https://ligo.vchat-onlie.com/official/letter/changeRedRemind -> UriProvider.changeOfficialLetterRedRemind() (General / Other)`
- `[HTTP] https://ligo.vchat-onlie.com/official/letter/changeShowStatus -> UriProvider.changeOfficialLetterShowStatus() (General / Other)`
- `[HTTP] https://ligo.vchat-onlie.com/room/honor/throne/changeHonorThrone -> UriProvider.changeRoomHonorThrone() (3) Live Rooms & Moderation)`
- `[HTTP] https://ligo.vchat-onlie.com/room/mic/change/media -> UriProvider.changedMicroMedia() (2) Voice/Audio Room, Mic & PK)`
- `[HTTP] https://ligo.vchat-onlie.com/charge/agent/banner -> UriProvider.chargeAgentBanner() (9) Wallet, Recharge & Agency)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/charge/agent/users/list -> UriProvider.chargeAgentUserList() (9) Wallet, Recharge & Agency)`
- `[HTTP] https://ligo.vchat-onlie.com/charge/popo/ban/today/game/pop -> UriProvider.chargePopBanTodayGamePop() (9) Wallet, Recharge & Agency)`
- `[HTTP] https://ligo.vchat-onlie.com/charge/popo/isFirstCharge -> UriProvider.chargePopNewUser() (9) Wallet, Recharge & Agency)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/charge/popo/upload/unPay -> UriProvider.chargePopUploadUnPay() (9) Wallet, Recharge & Agency)`
- `[HTTP] https://ligo.vchat-onlie.com/chatPic/user/using -> UriProvider.chatBg() (7) Store (Frames, Entrances & Themes))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/chatPic/list -> UriProvider.chatBgList() (7) Store (Frames, Entrances & Themes))`
- `[HTTP] https://ligo.vchat-onlie.com/chatPic/use -> UriProvider.chatBgUse() (7) Store (Frames, Entrances & Themes))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/room/attention/checkAttentions -> UriProvider.checkAttention() (3) Live Rooms & Moderation)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/room/black/report -> UriProvider.checkLiveWarnState() (3) Live Rooms & Moderation)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/google/check/order -> UriProvider.checkOrder() (9) Wallet, Recharge & Agency)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/user/confirm -> UriProvider.checkPhoneByNetEaseAuth() (1) Auth, Account & Security)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/user/checkPwd -> UriProvider.checkPwd() (1) Auth, Account & Security)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/user/v2/checkPwd -> UriProvider.checkPwdV2() (1) Auth, Account & Security)`
- `[GET] https://ligo.vchat-onlie.com/version/get -> UriProvider.checkUpdata() -> VersionsCoreImpl (DTO: CheckUpdataBean) (General / Other)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/version/introduction -> UriProvider.checkUpdateHelp() (General / Other)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/user/checkUserOperation -> UriProvider.checkUserOperation() (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/user/checkUserOperationFamily -> UriProvider.checkUserOperationFamily() (8) User Profile, Badges, Levels & Social)`
- `[HTTP] https://ligo.vchat-onlie.com/user/relation/chooseView -> UriProvider.chooseRelation() (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/stat/watch/history/clean -> UriProvider.clearWatchHistoryList() (General / Other)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/client/feceInfo -> UriProvider.clientFaceInfo() (General / Other)`
- `[HTTP] https://ligo.vchat-onlie.com/client/game/all/config -> UriProvider.clientGameConfig() (General / Other)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/client/log/query -> UriProvider.clientLogQuery() (General / Other)`
- `[HTTP] https://ligo.vchat-onlie.com/client/resource/preDownload -> UriProvider.clientResourcePreDownload() (General / Other)`
- `[HTTP] https://ligo.vchat-onlie.com/club/black -> UriProvider.clubBlack() (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getBlackList -> UriProvider.clubBlackList() (8) User Profile, Badges, Levels & Social)`
- `[HTTP] https://ligo.vchat-onlie.com/club/changeViewDynamic -> UriProvider.clubChangeViewDynamic() (2) Voice/Audio Room, Mic & PK)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/dynamic/manage/delByClub -> UriProvider.clubDeleteDynamic() (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getInfo -> UriProvider.clubDetail() (10) Family, Club & Moments (Dynamic))`
- `[HTTP] https://ligo.vchat-onlie.com/club/exit -> UriProvider.clubExit() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getChangeMemberList -> UriProvider.clubGetChangeMemberList() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getHotList -> UriProvider.clubGetHotList() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getJoinList -> UriProvider.clubGetJoinList() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getManagerList -> UriProvider.clubGetManagerList() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getManagerUserList -> UriProvider.clubGetManagerUserList() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getMemberList -> UriProvider.clubGetMemberList() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getRecentTop -> UriProvider.clubGetRecentTop() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getHotTopList -> UriProvider.clubGetTopList() (10) Family, Club & Moments (Dynamic))`
- `[HTTP] https://ligo.vchat-onlie.com/club/handleInvite -> UriProvider.clubHandleInvite() (10) Family, Club & Moments (Dynamic))`
- `[HTTP] https://ligo.vchat-onlie.com/club/join -> UriProvider.clubJoin() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/query -> UriProvider.clubQuery() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getRecommendList -> UriProvider.clubRecommendList() (10) Family, Club & Moments (Dynamic))`
- `[HTTP] https://ligo.vchat-onlie.com/club/reset -> UriProvider.clubReset() (10) Family, Club & Moments (Dynamic))`
- `[HTTP] https://ligo.vchat-onlie.com/club/resignAdmin -> UriProvider.clubResignAdmin() (10) Family, Club & Moments (Dynamic))`
- `[HTTP] https://ligo.vchat-onlie.com/club/save -> UriProvider.clubSave() (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] https://ligo.vchat-onlie.com/club/getSelfDynamic -> UriProvider.clubSelfDynamic() (2) Voice/Audio Room, Mic & PK)`
- `[HTTP] https://ligo.vchat-onlie.com/club/warn -> UriProvider.clubWarn() (10) Family, Club & Moments (Dynamic))`
- `[HTTP] https://ligo.vchat-onlie.com/feedback -> UriProvider.commitFeedback() (General / Other)`
- `[POST/HTTP] https://ligo.vchat-onlie.com/room/lucky/bag/create -> UriProvider.createRoomLuckyBag() (3) Live Rooms & Moderation)`
- `[HTTP] https://ligo.vchat-onlie.com/crystal/eden/drawRecord -> UriProvider.crystalDrawRecord() (5) Bombs, LuckyBoxes & Games)`
- `[HTTP] https://ligo.vchat-onlie.com/crystal/eden -> UriProvider.crystalEden() (5) Bombs, LuckyBoxes & Games)`

## 3. نماذج DTOs (77)
### `ActivityItemBean`
- `actDesc: String`
- `actName: String`
- `actStatus: int`
- `avatar: String`
- `beginTime: long`
- `beingFollowed: int`
- `configId: int`
- `countdown: long`
- `countryPic: String`
- `diamond: int`
- `endTime: long`
- `erbanNo: long`
- `id: int`
- `isFollow: int`
- `isSubscribe: boolean`
- `languageStr: String`
- `nick: String`
- `official: int`
- `picUrl: String`
- `platform: int`
- `roomType: int`
- `status: int`
- `subscribeNum: int`
- `timeZone: int`

### `BlackListInfo`
- `endRow: int`
- `firstPage: int`
- `hasNextPage: boolean`
- `hasPreviousPage: boolean`
- `isFirstPage: boolean`
- `isLastPage: boolean`
- `lastPage: int`
- `list: List<ListBean>`
- `navigateFirstPage: int`
- `navigateLastPage: int`
- `navigatePages: int`
- `navigatepageNums: List<Integer>`
- `nextPage: int`
- `pageNum: int`
- `pageSize: int`
- `pages: int`
- `prePage: int`
- `size: int`
- `startRow: int`
- `total: int`
- `avatar: String`
- `blackId: long`
- `blacklistUid: int`
- `createTime: long`

### `ComboGiftUIModel`
- `avatar: String`
- `blindBoxUrl: String`
- `comboCount: long`
- `comboFrequencyCount: long`
- `comboGiftItemBackgroundResources: int`
- `comboGiftItemNamingHeadWearResources: int`
- `comboId: String`
- `content: CharSequence`
- `currentNum: int`
- `giftAnim: GiftAnim`
- `giftId: long`
- `giftSendTime: long`
- `giftType: int`
- `giftUrl: String`
- `headwearUrl: String`
- `ignoreComboCount: int`
- `isApiRequest: boolean`
- `isBlindBoxGift: boolean`
- `isBlindBoxGiftJackPot: boolean`
- `isMulti: boolean`
- `isNamingGift: boolean`
- `lucyCoins: int`
- `lucyTimes: int`
- `nick: String`

### `DynamicDetailBean`
- `anchorLevePic: String`
- `avatar: String`
- `banComment: boolean`
- `banPublish: boolean`
- `club: DynamicClubBean`
- `clubBlackFlag: int`
- `clubRoleType: int`
- `clubTop: int`
- `comment: DynamicCommentBean`
- `country: String`
- `createTime: long`
- `dynamicLevePic: String`
- `erbanNo: long`
- `featured: int`
- `firstReceiveGiftInfo: DynamicGiftUserBean`
- `follow: boolean`
- `gender: int`
- `hotCount: long`
- `id: long`
- `inRoom: boolean`
- `likeCount: int`
- `likeEd: boolean`
- `linkUrl: String`
- `localExpend: boolean`

### `ExploreFullBanner`
- `avatar: String`
- `countryIcon: String`
- `createTime: long`
- `erbanNo: long`
- `gameType: int`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `inRoom: boolean`
- `nick: String`
- `originalInRoom: boolean`
- `originalRoomType: int`
- `originalRoomUid: long`
- `otherUrl: String`
- `picUrl: String`
- `proportion: int`
- `recordId: int`
- `recordType: int`
- `rewardType: int`
- `roomType: int`
- `roomUid: long`
- `targetAvatar: String`
- `targetCountryIcon: String`
- `targetErbanNo: long`

### `FamilyManageBean`
- `avatar: String`
- `buttonStatus: int`
- `completeMemberNum: int`
- `country: String`
- `countryIcon: String`
- `countryName: String`
- `currentMemberNum: int`
- `deputyPatriarchs: List<FamilyMemberBean>`
- `erbanNo: long`
- `familyId: long`
- `familyLogo: String`
- `familyName: String`
- `familyNotice: String`
- `familyTeamId: long`
- `id: long`
- `patriarch: FamilyMemberBean`
- `powerInfo: FamilyInfoPowerInfoBean`
- `privateBackgrounds: List<FamilyPhotoBean>`
- `roleStatus: int`
- `status: int`
- `tId: String`
- `tid: String`
- `uid: long`
- `warningTimes: int`

### `GiftInfo`
- `blindBoxLevel: int`
- `blindBoxWealthLevel: int`
- `celebrityErbanNo: long`
- `celebrityNick: String`
- `celebrityUid: long`
- `cpGrade: int`
- `displayable: boolean`
- `gifFile: String`
- `gifUrl: String`
- `giftCustomName: String`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `giftType: int`
- `giftUrl: String`
- `goldPrice: int`
- `hasEffect: boolean`
- `hasGifPic: boolean`
- `hasLatest: boolean`
- `hasTimeLimit: boolean`
- `hasVggPic: boolean`
- `isLuckyGift: boolean`
- `isNobleGift: boolean`
- `isVideo: boolean`

### `GiftReceiveInfo`
- `avatar: String`
- `bigGift: int`
- `blessingBackList: List<LuckyGiftBackInfo>`
- `blindBoxBigGiftGoldPrivate: int`
- `blindBoxBigGiftGoldPublic: int`
- `blindBoxDrawGiftIdList: List<Integer>`
- `blindBoxDrawList: List<BlindBoxGiftItem>`
- `blindBoxGiftFlag: boolean`
- `comboCount: long`
- `comboFrequencyCount: long`
- `comboId: long`
- `cpStreamerGrade: int`
- `cyclesNumber: int`
- `erbanNo: String`
- `giftId: int`
- `giftInfo: GiftInfo`
- `giftNum: int`
- `giftSendTime: long`
- `headwearName: String`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `isRelatedToMe: boolean`
- `luckyBackList: List<LuckyGiftBackInfo>`
- `nameGift: int`

### `RankItemInfo`
- `avatar: String`
- `charmLevel: int`
- `charmLevelPic: String`
- `contributors: List<UserInfo>`
- `countryIcon: String`
- `distance: double`
- `erbanNo: long`
- `experLevel: int`
- `experLevelPic: String`
- `gameDrawable: int`
- `gameType: int`
- `gapAmount: long`
- `gender: int`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `inBanTime: boolean`
- `itemType: int`
- `laborUnionAvatar: String`
- `laborUnionId: int`
- `livingRoomType: int`
- `nick: String`
- `onlineNum: int`
- `recordTime: long`
- `roomOpenFlag: boolean`

### `RoomEvent`
- `IMVideoStickerBeans: List<IMVideoStickerBean>`
- `account: String`
- `account2: String`
- `barrageMsg: IMBarrageBean`
- `chatRoomMember: IMChatRoomMember`
- `clientType: String`
- `code: int`
- `dynamicNotifyCountBean: DynamicNotifyCountBean`
- `eventRoomId: long`
- `extData: Object`
- `feeRoomReceiveSum: int`
- `freeMicroState: boolean`
- `gameId: int`
- `giftId: int`
- `giftType: int`
- `homeRoom: HomeRoom`
- `imAudioRoomPropNotifyBean: IMAudioRoomPropNotifyBean`
- `imAudioRoomQuizResultBean: IMAudioRoomQuizResultBean`
- `imCustomUserLevelUpdataBean: IMCustomUserLevelUpdataBean`
- `imRoomBirthDayBlessBean: IMRoomBirthDayBlessBean`
- `imRoomCustomMicUpdateBean: IMRoomCustomMicUpdateBean`
- `imRoomLevelBannerBean: IMRoomLevelBannerBean`
- `imRoomLevelUpBean: IMRoomLevelUpBean`
- `imRoomMicBgChangeBean: ImRoomMicBgChangeBean`

### `ThemeConfigBean`
- `backgroundUseSvga: boolean`
- `bottomBackground: String`
- `bottomBackgroundSvga: String`
- `bottomDebutIcon: String`
- `bottomFollowClick: String`
- `bottomFollowIcon: String`
- `bottomFollowSvga: String`
- `bottomHomepageClick: String`
- `bottomHomepageIcon: String`
- `bottomHomepageSvga: String`
- `bottomMessageClick: String`
- `bottomMessageIcon: String`
- `bottomMessageSvga: String`
- `bottomPersonClick: String`
- `bottomPersonIcon: String`
- `bottomPersonSvga: String`
- `buttonUseSvga: boolean`
- `colorBean: ThemeConfigJsonBean`
- `colorConfigJson: String`
- `cover: String`
- `daysRemaining: int`
- `effective: int`
- `endTime: long`
- `goldPrice: int`

### `YoutubeVideoDetailBean`
- `contentDetails: YoutubeVideoDetailContentDetailsBean`
- `etag: String`
- `id: String`
- `kind: String`
- `snippet: YoutubeVideoDetailSnippetBean`
- `statistics: YoutubeVideoDetailStatisticsBean`
- `channelId: String`
- `channelTitle: String`
- `description: String`
- `publishTime: String`
- `publishedAt: String`
- `thumbnails: YoutubeVideoDetailThumbnailsBean`
- `title: String`
- `high: YoutubeVideoDetailThumbnailBean`
- `medium: YoutubeVideoDetailThumbnailBean`
- `height: int`
- `url: String`
- `width: int`
- `duration: String`
- `videoId: String`
- `commentCount: String`
- `dislikeCount: String`
- `favoriteCount: String`
- `likeCount: String`

### `wv4`
- `android_sdk_error_categories: JsonKey`
- `name: JsonKey`
- `recovery_message: JsonKey`
- `app_events_feature_bitmask: JsonKey`
- `auto_event_mapping_android: JsonKey`
- `app_events_config: JsonKey`
- `supports_implicit_sdk_logging: JsonKey`
- `gdpv4_nux_content: JsonKey`
- `gdpv4_nux_enabled: JsonKey`
- `app_events_session_timeout: JsonKey`
- `seamless_login: JsonKey`
- `android_dialog_configs: JsonKey`
- `data: JsonKey`
- `smart_login_bookmark_icon_url: JsonKey`
- `smart_login_menu_icon_url: JsonKey`
- `sdk_update_message: JsonKey`
- `aam_rules: JsonKey`
- `suggested_events_setting: JsonKey`
- `restrictive_data_filter_params: JsonKey`
- `protected_mode_rules: JsonKey`
- `iap_manual_and_auto_log_dedup_window_millis: JsonKey`
- `iap_manual_and_auto_log_dedup_keys: JsonKey`
- `key: JsonKey`
- `value: JsonKey`

### `FamilyInfoBean`
- `avatar: String`
- `buttonStatus: int`
- `completeMemberNum: int`
- `country: String`
- `countryIcon: String`
- `countryName: String`
- `currentMemberNum: int`
- `deputyPatriarchs: List<FamilyMemberBean>`
- `erbanNo: long`
- `familyApplyRedNum: int`
- `familyId: long`
- `familyLogo: String`
- `familyName: String`
- `familyNotice: String`
- `familyTeamId: long`
- `patriarch: FamilyMemberBean`
- `powerInfo: FamilyInfoPowerInfoBean`
- `privateBackgrounds: List<FamilyPhotoBean>`
- `roleStatus: int`
- `status: int`
- `tId: String`
- `tid: String`
- `uid: long`

### `kq0`
- `autoRenewing: JsonKey`
- `subscriptionPeriod: JsonKey`
- `freeTrialPeriod: JsonKey`
- `introductoryPriceCycles: JsonKey`
- `introductoryPricePeriod: JsonKey`
- `introductoryPriceAmountMicros: JsonKey`
- `price_amount_micros: JsonKey`
- `price_currency_code: JsonKey`
- `subscriptionOfferDetails: JsonKey`
- `basePlanId: JsonKey`
- `pricingPhases: JsonKey`
- `billingPeriod: JsonKey`
- `recurrenceMode: JsonKey`
- `priceAmountMicros: JsonKey`
- `priceCurrencyCode: JsonKey`
- `oneTimePurchaseOfferDetails: JsonKey`
- `productId: JsonKey`
- `purchaseTime: JsonKey`
- `purchaseToken: JsonKey`
- `packageName: JsonKey`
- `title: JsonKey`
- `description: JsonKey`
- `type: JsonKey`

### `DynamicCreateData`
- `actShareData: DynamicUserActShareBean`
- `commentId: long`
- `dynamicID: long`
- `localId: long`
- `location: String`
- `selectClub: DynamicClubBean`
- `shareClub: DynamicClubBean`
- `shareContent: String`
- `shareContentType: int`
- `shareFamily: FamilyShareDataBean`
- `shareId: long`
- `shareRoom: DynamicShareRoomBean`
- `shareTopic: DynamicRecentTopicBean`
- `shareUserName: String`
- `updateTime: long`
- `video: DynamicLocalVideoData`
- `imgs: ArrayList<DynamicLocalImageData>`
- `topicList: Set<String>`
- `text: String`
- `visible: int`
- `syncSquare: boolean`

### `SignUserBean`
- `avatar: String`
- `continuousSign: int`
- `countryIcon: String`
- `countryInfo: CountryInfo`
- `erbanNo: long`
- `experLevelPic: String`
- `fansNum: long`
- `gender: int`
- `inRoom: boolean`
- `nick: String`
- `operatorStatus: int`
- `roomDto: RoomInfo`
- `title: String`
- `type: int`
- `uid: long`
- `uidList: List<Long>`
- `userInRoom: RoomInfo`
- `userVipGrade: int`
- `valid: boolean`
- `videoRoomExperLevelPic: String`

### `AttentionInfo`
- `avatar: String`
- `countryIcon: String`
- `countryInfo: CountryInfo`
- `erbanNo: long`
- `experLevelPic: String`
- `fansNum: long`
- `gender: int`
- `inRoom: boolean`
- `nick: String`
- `operatorStatus: int`
- `roomDto: RoomInfo`
- `title: String`
- `type: int`
- `uid: long`
- `uidList: List<Long>`
- `userInRoom: RoomInfo`
- `userVipGrade: int`
- `valid: boolean`
- `videoRoomExperLevelPic: String`

### `LuckyPoundBannerInfo`
- `avatar: String`
- `blastRankingFirstAvatar: String`
- `giftName: String`
- `grade: String`
- `nick: String`
- `roomId: long`
- `roomType: int`
- `roomUid: long`
- `showEgg: boolean`
- `time: int`
- `timestamp: long`
- `title: String`
- `type: int`
- `uid: long`
- `url: String`
- `rocketWater: String`
- `rocketTime: String`
- `rocketGrade: String`
- `blastGrade: String`

### `NimDynamicClubBean`
- `clubId: long`
- `clubIntro: String`
- `clubLogo: String`
- `clubName: String`
- `clubNo: long`
- `clubType: int`
- `dynamicCount: int`
- `dynamicId: long`
- `dynamicText: String`
- `fromUid: long`
- `inviteId: String`
- `inviteType: int`
- `memberCount: int`
- `privacyType: int`
- `roleType: int`
- `toUid: long`
- `unreadCount: int`
- `validDays: int`
- `viewDynamic: int`

### `DressItemBean`
- `daysRemaining: int`
- `discountList: List<DressDisCountBean>`
- `dressUpId: int`
- `dressUpName: String`
- `dressUpType: int`
- `effectiveTime: int`
- `expireTime: long`
- `getType: int`
- `goldPrice: int`
- `isPurse: int`
- `leftLevel: int`
- `markPic: String`
- `owned: boolean`
- `picUrl: String`
- `tempBgPicUrl: String`
- `tempHwPicUrl: String`
- `used: int`
- `vggUrl: String`

### `RoomRankInfo`
- `avatar: String`
- `charmLevel: int`
- `charmLevelPic: String`
- `ctrbUid: long`
- `diamondSum: String`
- `experLevel: int`
- `experLevelPic: String`
- `gender: int`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `itemType: int`
- `nick: String`
- `topList: List<RoomRankInfo>`
- `userVipGrade: int`
- `videoRoomExperLevel: int`
- `videoRoomExperLevelPic: String`
- `goldSum: int`
- `sumGold: int`

### `BannerInfo`
- `actType: int`
- `bannerId: int`
- `bannerName: String`
- `bannerPic: String`
- `bannerStatus: int`
- `bannerSvga: BannerSvgaBean`
- `endTime: long`
- `isNew: int`
- `popupShow: int`
- `popupType: int`
- `redRemind: boolean`
- `skipType: int`
- `skipUri: String`
- `splashVo: SplashComponent`
- `startTime: long`
- `timeZone: int`
- `vapUrl: String`

### `CelebrityGiftDetailBean`
- `coverUrl: String`
- `cyclesNumber: int`
- `downTime: long`
- `giftName: String`
- `giftStatus: int`
- `originalCoverUrl: String`
- `originalGiftName: String`
- `originalPicUrlArrays: List<String>`
- `originalVoiceName: String`
- `originalVoiceUrl: String`
- `picUrlArrays: List<String>`
- `sendCount: int`
- `status: int`
- `upTime: long`
- `vggUrl: String`
- `vggUrlArrays: List<String>`
- `voiceUrl: String`

### `DressUpInfo`
- `allowPurse: boolean`
- `carId: int`
- `carName: String`
- `createTime: long`
- `daysRemaining: String`
- `discountList: List<DressDisCountBean>`
- `effectiveTime: String`
- `goldPrice: int`
- `headwearId: int`
- `headwearName: String`
- `isPurse: int`
- `isVideo: boolean`
- `leftLevel: int`
- `markPic: String`
- `picUrl: String`
- `vggUrl: String`
- `videoUrl: String`

### `MedalInfo`
- `customize: CustomizeSvgaBean`
- `details: String`
- `detailsA: String`
- `effectiveTime: String`
- `grade: int`
- `have: boolean`
- `id: int`
- `lockSate: boolean`
- `name: String`
- `nameA: String`
- `pit: int`
- `pitShowLocation: int`
- `state: boolean`
- `type: int`
- `url: String`
- `urlMin: String`
- `vggUrl: String`

### `RankingItemInfo`
- `avatar: String`
- `charmLevel: int`
- `charmLevelPic: String`
- `ctrbUid: long`
- `diamondSum: String`
- `experLevel: int`
- `experLevelPic: String`
- `gender: int`
- `goldSum: int`
- `headwearVggUrl: String`
- `headwear_url: String`
- `nick: String`
- `rankingAvatarId: int`
- `sumGold: int`
- `userVipGrade: int`
- `videoRoomExperLevel: int`
- `videoRoomExperLevelPic: String`

### `DynamicClubBean`
- `banDays: int`
- `clubId: long`
- `clubIntro: String`
- `clubLogo: String`
- `clubName: String`
- `clubNo: long`
- `clubType: int`
- `dynamicCount: int`
- `dynamicId: long`
- `dynamicText: String`
- `memberCount: int`
- `privacyType: int`
- `roleType: int`
- `status: int`
- `unreadCount: int`
- `viewDynamic: int`

### `DynamicCommentBean`
- `banComment: boolean`
- `banPublish: boolean`
- `commentId: long`
- `createTime: long`
- `dynamicId: long`
- `id: long`
- `likeCount: int`
- `likeEd: boolean`
- `media: DynamicDetailMediaBean`
- `picUrl: String`
- `replayCount: int`
- `replayType: int`
- `replayUserInfo: DynamicUserInfo`
- `subComment: DynamicCommentBean`
- `text: String`
- `userInfo: DynamicUserInfo`

### `IMRoomVideoPKDetailInfoBean`
- `blueTeamId: Long`
- `blueTeamMembers: List<IMRoomVideoPKMemberInfoBean>`
- `blueTeamReadyStatus: int`
- `blueTeamScore: Float`
- `blueTeamSenders: List<IMRoomVideoPKMemberInfoBean>`
- `matchId: String`
- `matchStart: boolean`
- `pkCountDown: long`
- `pkDuration: long`
- `pkRecordId: String`
- `redTeamId: Long`
- `redTeamMembers: List<IMRoomVideoPKMemberInfoBean>`
- `redTeamReadyStatus: int`
- `redTeamScore: Float`
- `redTeamSenders: List<IMRoomVideoPKMemberInfoBean>`
- `status: Integer`

### `LuckyBagInfo`
- `avatar: String`
- `bagNum: int`
- `bagStatus: int`
- `bagType: String`
- `gold: int`
- `grabBagNum: int`
- `hadGrab: boolean`
- `itemType: int`
- `luckyBagsId: long`
- `nick: String`
- `recordTime: long`
- `remainSecond: int`
- `roomType: int`
- `roomUid: long`
- `totalGold: long`
- `uid: long`

### `BlindBoxFullBannerAttachment`
- `avatar: String`
- `erbanNo: long`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `nick: String`
- `otherUrl: String`
- `picUrl: String`
- `roomType: int`
- `roomUid: long`
- `targetAvatar: String`
- `targetErbanNo: long`
- `targetNick: String`
- `targetUid: long`
- `uid: long`

### `GameFullBannerAttachment`
- `avatar: String`
- `count: int`
- `erbanNo: Long`
- `gameType: int`
- `giftName: String`
- `giftNum: int`
- `gold: int`
- `isFull: boolean`
- `nick: String`
- `picUrl: String`
- `rewardType: int`
- `roomType: int`
- `roomUid: long`
- `totalGold: int`
- `uid: long`

### `GiftTabBean`
- `enableLevel: int`
- `endTime: long`
- `giftIds: List<Integer>`
- `giftTypes: List<Integer>`
- `icon: String`
- `id: int`
- `seq: int`
- `showRoomIds: List<Long>`
- `showType: List<Integer>`
- `showUids: List<Long>`
- `sortType: int`
- `startTime: long`
- `status: int`
- `tabType: int`
- `version: int`

### `IMRoomVideoPKResultBean`
- `blueTeamId: long`
- `blueTeamMembers: List<IMRoomVideoPKMemberInfoBean>`
- `blueTeamReceive: String`
- `blueTeamScore: float`
- `createTime: long`
- `finishType: int`
- `loseTeamId: long`
- `pkRecordId: String`
- `punishmentDuration: long`
- `redTeamId: long`
- `redTeamMembers: List<IMRoomVideoPKMemberInfoBean>`
- `redTeamReceive: String`
- `redTeamScore: float`
- `result: int`
- `winTeamId: long`

### `SearchRankBean`
- `avatar: String`
- `charmLevelPic: String`
- `contributors: List<MinUserInfo>`
- `countryIcon: String`
- `distance: float`
- `erbanNo: long`
- `laborUnionAvatar: String`
- `laborUnionId: long`
- `livingRoomType: int`
- `nick: String`
- `roomId: long`
- `roomOpenFlag: boolean`
- `totalNum: long`
- `uid: long`
- `videoRoomExperLevelPic: String`

### `VideoRoomTagInfo`
- `children: String`
- `createTime: long`
- `defPic: String`
- `description: String`
- `id: int`
- `isHot: int`
- `istop: boolean`
- `name: String`
- `optPic: String`
- `pict: String`
- `seq: int`
- `status: boolean`
- `tmpint: int`
- `tmpstr: String`
- `type: int`

### `DynamicGiftUserBean`
- `charmLevelPic: String`
- `countryIcon: String`
- `createTime: long`
- `giftCoin: int`
- `giftName: String`
- `giftNum: int`
- `giftPict: String`
- `id: long`
- `sendErbanNo: long`
- `sendUid: long`
- `sendUserAvatar: String`
- `sendUserNick: String`
- `totalGoldNum: int`
- `wealthLevelPic: String`

### `FamilyRecommendBean`
- `avatar: String`
- `buttonStatus: int`
- `completeMemberNum: int`
- `country: String`
- `countryIcon: String`
- `currentMemberNum: int`
- `erbanNo: long`
- `familyId: long`
- `familyLogo: String`
- `familyName: String`
- `familyNotice: String`
- `familyTeamId: long`
- `roleStatus: int`
- `uid: long`

### `FansInfo`
- `avatar: String`
- `countryIcon: String`
- `countryInfo: CountryInfo`
- `erbanNo: long`
- `gender: int`
- `inRoom: boolean`
- `isMyFriend: boolean`
- `isSelect: boolean`
- `nick: String`
- `uid: long`
- `userInRoom: RoomInfo`
- `userVipGrade: int`
- `valid: boolean`
- `videoRoomExperLevelPic: String`

### `ImRoomInit`
- `agoraKey: AgoraKey`
- `hadFeeRecord: int`
- `member: IMChatRoomMember`
- `micInfo: String`
- `pullHlsList: List<String>`
- `pullRtmpList: List<String>`
- `pushCdn: int`
- `pushRtmpList: List<String>`
- `queueList: List<QueueInfo>`
- `roomConfig: ImRoomConfig`
- `roomInfo: RoomInfo`
- `roomInfoExtend: RoomInfoExtend`
- `roomModeMusicUids: List<String>`
- `roomUser: IMChatRoomMember`

### `RoomVideoPkUserBean`
- `avatar: String`
- `charmLevelPic: String`
- `erbanNo: long`
- `experLevelPic: String`
- `gender: int`
- `nick: String`
- `onlineFlag: boolean`
- `refuseTime: long`
- `roomId: long`
- `score: float`
- `status: int`
- `type: int`
- `uid: long`
- `wealthLevePic: String`

### `UserHomeDressUpInfo`
- `allowPurse: boolean`
- `carId: int`
- `carName: String`
- `createTime: long`
- `daysRemaining: String`
- `effectiveTime: long`
- `goldPrice: int`
- `headwearId: int`
- `headwearName: String`
- `isPurse: int`
- `leftLevel: int`
- `markPic: String`
- `picUrl: String`
- `vggUrl: String`

### `UserRelationTaskRewardBean`
- `days: int`
- `drawName: String`
- `drawUrl: String`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `giftType: String`
- `name: String`
- `numOrDays: int`
- `pic: String`
- `rewardType: int`
- `showName: String`
- `url: String`
- `validDays: int`

### `VideoStickerBean`
- `bottom: float`
- `id: int`
- `left: float`
- `leftPosition: String`
- `pasterUrl: String`
- `right: float`
- `text: String`
- `top: float`
- `topPosition: String`
- `type: int`
- `xIndex: String`
- `xindex: String`
- `yIndex: String`
- `yindex: String`

### `DynamicClubDetailListBean`
- `clubId: long`
- `clubLogo: String`
- `clubName: String`
- `clubNo: long`
- `clubType: int`
- `dynamicId: long`
- `dynamicText: String`
- `lastId: long`
- `list: List<DynamicDetailBean>`
- `memberCount: int`
- `roleType: int`
- `status: int`
- `unreadCount: int`

### `DynamicDetailMediaBean`
- `actShareData: DynamicUserActShareBean`
- `atList: List<DynamicMediaBean>`
- `dynamicGiftRecord: DynamicGiftUserBean`
- `familyShareData: FamilyShareDataBean`
- `iconList: List<DynamicMediaBean>`
- `mediaType: int`
- `picList: List<DynamicMediaBean>`
- `shareClub: DynamicClubBean`
- `shareRoom: DynamicShareRoomBean`
- `shareTopic: DynamicRecentTopicBean`
- `topicList: List<DynamicMediaBean>`
- `videoList: List<DynamicMediaBean>`
- `voiceList: List<DynamicMediaBean>`

### `DynamicLocalVideoData`
- `compressHeight: int`
- `compressVideoUri: String`
- `compressWidth: int`
- `duration: int`
- `height: int`
- `localLogoUri: String`
- `localVideoUri: String`
- `mediaType: String`
- `remoteLogoUri: String`
- `remoteVideoUri: String`
- `rotate: int`
- `state: int`
- `width: int`

### `DynamicNotifyBean`
- `club: DynamicClubBean`
- `createTime: long`
- `del: int`
- `dynamicId: long`
- `dynamicText: String`
- `id: long`
- `media: DynamicDetailMediaBean`
- `messageMedia: DynamicDetailMediaBean`
- `readEd: boolean`
- `replayUserInfo: DynamicUserInfo`
- `text: String`
- `type: int`
- `userInfo: DynamicUserInfo`

### `HourRankBean`
- `anchorLevelPic: String`
- `gender: int`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `inRoom: boolean`
- `levelPic: String`
- `prevScoreGap: long`
- `rank: int`
- `roomType: int`
- `score: long`
- `uid: long`
- `userHead: String`
- `userName: String`

### `IMAudioRoomPropNotifyBean`
- `formRoomId: long`
- `formUserName: String`
- `fromUid: long`
- `price: long`
- `propIcon: String`
- `propId: int`
- `propName: String`
- `propUrl: String`
- `resUrl: String`
- `score: long`
- `toRoomId: long`
- `toUid: List<Long>`
- `toUserNames: List<String>`

### `MedalWallInfoBean`
- `completeNum: float`
- `configTaskId: String`
- `creatTime: long`
- `currentNum: float`
- `desc: String`
- `expirationTime: long`
- `have: boolean`
- `medalId: int`
- `medalName: String`
- `minNum: float`
- `status: boolean`
- `url: String`
- `vggUrl: String`

### `VipDetailInfo`
- `discountPercent: int`
- `freeGiveCount: int`
- `giveVipDays: int`
- `giveVipGrade: int`
- `hasAntiKick: boolean`
- `hasAntiMute: boolean`
- `hasEntranceEffect: boolean`
- `hasVipGift: boolean`
- `hasVipSeat: boolean`
- `vggUrl: String`
- `vipGrade: int`
- `vipName: String`
- `vipPic: String`

### `BurstGiftAttachment`
- `avatar: String`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `giftType: int`
- `nick: String`
- `picUrl: String`
- `sendAvatar: String`
- `sendNick: String`
- `sendUid: long`
- `uid: long`
- `vggUrl: String`

### `FamilyApplyBean`
- `anchorLevePic: String`
- `applyId: long`
- `avatar: String`
- `countryIcon: String`
- `createTime: long`
- `erbanNo: long`
- `gender: int`
- `nick: String`
- `role: int`
- `status: int`
- `uid: long`
- `userLevePic: String`

### `GiftWallInfo`
- `avatar: String`
- `giftId: int`
- `giftName: String`
- `giftStatus: int`
- `goldPrice: long`
- `hide: int`
- `itemType: int`
- `nameUid: long`
- `nick: String`
- `picUrl: String`
- `receiveCount: int`
- `uid: long`

### `IMRoomLevelUpBean`
- `getBadgeUids: List<Long>`
- `publicity: String`
- `receiveList: List<MinUserInfo>`
- `roomOwner: MinUserInfo`
- `sendList: List<MinUserInfo>`
- `userRoomLevelBadges: List<String>`
- `usingMicStyle: RoomMicStyleBean`
- `prizeMs: int`
- `roomLv: int`
- `currentTriggerLv: int`
- `roomMangerCountLimit: int`
- `curMangerCount: int`

### `IMVideoStickerBean`
- `id: int`
- `leftPosition: String`
- `pasterUrl: String`
- `text: String`
- `topPosition: String`
- `type: int`
- `xindex: String`
- `yindex: String`
- `left: float`
- `right: float`
- `top: float`
- `bottom: float`

### `IMYoutubeVideoInfoBean`
- `duration: long`
- `finishedPlay: boolean`
- `isPlaying: boolean`
- `pausedTime: long`
- `playEndTime: long`
- `startTime: long`
- `status: Integer`
- `thumbnailStandard: String`
- `title: String`
- `totalPlayTime: long`
- `videoId: String`
- `videoRecordId: long`

### `MicMemberInfo`
- `avatar: String`
- `erbanNo: long`
- `isRoomOwner: boolean`
- `isSelect: boolean`
- `micPosition: int`
- `nick: String`
- `onLine: boolean`
- `roomId: long`
- `selectTime: long`
- `time: long`
- `type: int`
- `uid: long`

## 4. قواعد البيانات (Room & SQLite)


- `CREATE TABLE lookupDB (host TEXT PRIMARY KEY,result TEXT)`
- `CREATE TABLE IF NOT EXISTS okdownloadResponseFilename( url VARCHAR NOT NULL PRIMARY KEY, filename VARCHAR NOT NULL)`
- `CREATE TABLE IF NOT EXISTS taskFileDirty( id INTEGER PRIMARY KEY)`
- `DROP TABLE IF EXISTS lookupDB`

## 5. مفاتيح التخزين المحلي (SharedPreferences / MMKV — 95)
- `KEY_ACTIVITY_BANNER_COUNT`
- `KEY_ACT_GIFT`
- `KEY_API_URL`
- `KEY_APP_MODULAR_GAME_CONFIG`
- `KEY_APP_THEME`
- `KEY_APP_UPDATE_DOT`
- `KEY_BAN_APPLY_TEXT`
- `KEY_BIND_PHONE_TIP_COUNT`
- `KEY_BOMB_REWARD`
- `KEY_BOMB_TIP1`
- `KEY_BOMB_TIP2`
- `KEY_CP_CHAT_SHOW`
- `KEY_CP_CONFIG`
- `KEY_CP_GIFT_HELP_SHOW`
- `KEY_CP_RELATION_GIFT_HELP_SHOW`
- `KEY_CP_USER_SHOW`
- `KEY_DEBUG_CONFIG`
- `KEY_DEBUG_ENV`
- `KEY_DISCOVER_ACTIVITY_TIP`
- `KEY_DISCOVER_GAME_TIP`
- `KEY_DISCOVER_RANK_TIP`
- `KEY_DYNAMIC_GIFT_EFFECT`
- `KEY_DYNAMIC_SELECT_COUNTRY`
- `KEY_FACEUNITY_MODEL`
- `KEY_FACE_FILE_SIZE`
- `KEY_FCM_TOKEN`
- `KEY_FIRST_RECHARE_TIP`
- `KEY_GAME_TEST_RATIO`
- `KEY_GAME_TEST_URL`
- `KEY_GOOGLE_UPDATE_SELECT_TIME`
- `KEY_H5_URL`
- `KEY_INIT_TURING`
- `KEY_INVITE_CLICK_COUNT`
- `KEY_INVITE_DIALOG_SHOW_COUNT`
- `KEY_INVITE_DIALOG_SHOW_TIME`
- `KEY_INVITE_USR_TIP`
- `KEY_IS_NEW_USER`
- `KEY_LAST_BANNER_ID_SET`
- `KEY_LAST_PREVIEW_BEAN`
- `KEY_LOGIN_PHONE`
- `KEY_NEW_AUDIO_ROOM_MODE_TIP`
- `KEY_NEW_FACE_ANIM`
- `KEY_ONLINE_ASSETS_JSON`
- `KEY_RECOMMEND_ROOM_NEXT_TIP_TIME`
- `KEY_RELATION_YEAR_DIALOG`
- `KEY_RELOAD_COUNTRY_1`
- `KEY_REQUEST_MAIN_PERMISSION`
- `KEY_ROOM_LEVEL_CONFIG`
- `KEY_ROOM_LEVEL_UP_DOT`
- `KEY_ROOM_MODE`
- `KEY_ROOM_MODE_MUSIC`
- `KEY_ROOM_VOICE_CONFIG`
- `KEY_ROOM_WATER_MARK`
- `KEY_SHOW_FAMILY_INIT`
- `KEY_SHOW_FAMILY_MANAGE_NEW`
- `KEY_SHOW_FAMILY_NEW`
- `KEY_SHOW_HONOR_ROOM_MODE_TIP`
- `KEY_SHOW_MINI_BACKGROUND_TIP`
- `KEY_SHOW_ROOM_MOVIE_TIP`
- `KEY_SIGN`
- `KEY_SOCKET_URL`
- `KEY_SPLASH_COUNT`
- `KEY_SPLASH_LIST`
- `KEY_SPLASH_NEXT`
- `KEY_SUD_GAME_MUSIC`
- `KEY_SUD_GAME_TICKET_TIP`
- `KEY_THEME`
- `KEY_URL`
- `KEY_USER_DO`
- `KEY_USER_ROOM_VIDEO_ENTER`
- `KEY_USER_FCM_TIME`
- `KEY_USER_ROOM_FUNC`
- `KEY_USER_ROOM_MUSIC_CONFIG`
- `KEY_USER_TREE_NEXT_TIME`
- `KEY_VOICE_CONFIG_TIP`
- `KEY_YOUTUBE_CONFIG`
- `USER_MMKV`
- `device_id.xml`
- `device_id`
- `internal_share_data`
- `userLanguage`
- `models`
- `model_request_timestamp`
- `BuglySdkInfos`
- `b218ad913b`
- `proxy_notification_initialized`
- `topic_operation_queue`
- `dma_consent_settings`
- `has_been_opened`
- `gmp_app_id`
- `bnc_is_full_app_conversion`
- `HTTPDNSFile`
- `httpdnsIps_timestamp`
- `httpdnsIps`
- `httpType`

## 6. Manifest `<meta-data>` و `BuildConfig`
- `com.juxiao.jni.test` = `ca-app-pub-3940256099942544~3347511713`
- `com.facebook.sdk.AutoLogAppEventsEnabled` = `false`
- `design_width_in_dp` = `375`
- `design_height_in_dp` = `750`
- `com.google.firebase.messaging.default_notification_color` = `@color/black`
- `com.google.firebase.messaging.default_notification_icon` = `@mipmap/ic_launcher`
- `io.branch.sdk.BranchKey` = `key_live_pf3sFf2wGM4LyGg1Jcsy7ocmBqo3vsRx`
- `io.branch.sdk.BranchKey.test` = `key_test_ebZqtj6tPJ9GvJoZPlJzDpmdEra9ryLP`
- `com.facebook.sdk.ApplicationId` = `@string/facebook_app_id`
- `com.facebook.sdk.ApplicationName` = `@string/app_name`
- `com.facebook.accountkit.ApplicationName` = `@string/app_name`
- `com.facebook.sdk.ClientToken` = `@string/facebook_app_secret`
- `com.facebook.accountkit.ClientToken` = `@string/facebook_app_secret`
- `com.tongdaxing.download.LigoDownloadInitializer` = `androidx.startup`
- `androidx.work.WorkManagerInitializer` = `androidx.startup`
- `androidx.emoji2.text.EmojiCompatInitializer` = `androidx.startup`
- `androidx.lifecycle.ProcessLifecycleInitializer` = `androidx.startup`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/file_paths`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/provider_paths`
- `com.huawei.hms.client.appid` = `appid=106785379`
- `com.huawei.hms.client.cpid` = `cpid=30086000596310428`
- `com.google.firebase.components:com.google.firebase.crashlytics.FirebaseCrashlyticsKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.crashlytics.CrashlyticsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.perf.FirebasePerfKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.perf.FirebasePerfRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.sessions.FirebaseSessionsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.playintegrity.FirebaseAppCheckPlayIntegrityRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.auth.FirebaseAuthRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.remoteconfig.FirebaseRemoteConfigKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.remoteconfig.RemoteConfigRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.FirebaseCommonKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.abt.component.AbtRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.datatransport.TransportRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.juxiao.library_utils.BuildConfig.BUILD_TYPE`
- `com.juxiao.library_utils.BuildConfig.DEBUG`
- `com.juxiao.library_utils.BuildConfig.LIBRARY_PACKAGE_NAME`
- `com.tongdaxing.xchat_core.BuildConfig.BUILD_TYPE`
- `com.tongdaxing.xchat_core.BuildConfig.DEBUG`
- `com.tongdaxing.xchat_core.BuildConfig.LIBRARY_PACKAGE_NAME`
- `com.tongdaxing.xchat_framework.BuildConfig.BUILD_TYPE`
- `com.tongdaxing.xchat_framework.BuildConfig.DEBUG`
- `com.tongdaxing.xchat_framework.BuildConfig.IS_DEBUG`
- `com.tongdaxing.xchat_framework.BuildConfig.IS_RELEASE`
- `com.tongdaxing.xchat_framework.BuildConfig.LIBRARY_PACKAGE_NAME`

## 7. تفكيك التطبيقات الهجينة (React Native / Flutter / Capacitor / Unity)
- **الأطر الهجينة المكتشفة**: _Native Java/Kotlin only_
- **ملفات الأصول الهجينة المفحوصة**: 0
- **مسارات API الهجينة المستخرجة (0)**:
- None

---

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

---

# تقرير المكتبات الأصلية وواجهات JNI وفحص الحماية الثنائية ELF — com.wooya.mobile

- **عدد ملفات `.so`**: 30
- **استدعاءات `System.loadLibrary`**: 3
- **دوال `native` المصرح بها في JADX**: 20

## 1. جدول الحماية الثنائية لمكتبات `.so` (NX / RELRO / PIE / Stack Canary)
| المكتبة | المعمارية | NX | RELRO | PIE | Stack Canary | الحجم |
| --- | --- | --- | --- | --- | --- | ---: |
| `lib/arm64-v8a/libBugly.so` | ELF64 | Yes | FULL | Yes | Yes | 186 KB |
| `lib/arm64-v8a/libBugly_Native.so` | ELF64 | Yes | FULL | Yes | Yes | 194 KB |
| `lib/arm64-v8a/libCNamaSDK.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 9212 KB |
| `lib/arm64-v8a/libagora-fdkaac.so` | ELF64 | Yes | FULL | Yes | Yes | 705 KB |
| `lib/arm64-v8a/libagora-ffmpeg.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 6793 KB |
| `lib/arm64-v8a/libagora-rtc-sdk.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 28749 KB |
| `lib/arm64-v8a/libagora-soundtouch.so` | ELF64 | Yes | FULL | Yes | Yes | 193 KB |
| `lib/arm64-v8a/libagora_ai_noise_suppression_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 2982 KB |
| `lib/arm64-v8a/libagora_audio_beauty_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 2040 KB |
| `lib/arm64-v8a/libagora_content_inspect_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 1675 KB |
| `lib/arm64-v8a/libagora_video_encoder_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 578 KB |
| `lib/arm64-v8a/libandroidx.graphics.path.so` | ELF64 | Yes | FULL | Yes | Yes | 9 KB |
| `lib/arm64-v8a/libaosl.so` | ELF64 | Yes | FULL | Yes | Yes | 580 KB |
| `lib/arm64-v8a/libc++_shared.so` | ELF64 | Yes | FULL | Yes | Yes | 914 KB |
| `lib/arm64-v8a/libdatastore_shared_counter.so` | ELF64 | Yes | FULL | Yes | Yes | 6 KB |
| `lib/arm64-v8a/libfuai.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 7886 KB |
| `lib/arm64-v8a/libhigh_available_android.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 11342 KB |
| `lib/arm64-v8a/libhttpdns.so` | ELF64 | Yes | FULL | Yes | Yes | 255 KB |
| `lib/arm64-v8a/libimage_processing_util_jni.so` | ELF64 | Yes | FULL | Yes | Yes | 31 KB |
| `lib/arm64-v8a/libligoandroid.so` | ELF64 | Yes | FULL | Yes | Yes | 98 KB |
| `lib/arm64-v8a/libmarsxlog.so` | ELF64 | Yes | FULL | Yes | Yes | 658 KB |
| `lib/arm64-v8a/libmmkv.so` | ELF64 | Yes | FULL | Yes | Yes | 583 KB |
| `lib/arm64-v8a/libndklib-common.so` | ELF64 | Yes | FULL | Yes | No | 9 KB |
| `lib/arm64-v8a/libne_audio.so` | ELF64 | Yes | FULL | Yes | Yes | 1570 KB |
| `lib/arm64-v8a/libsud.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 21544 KB |
| `lib/arm64-v8a/libsurface_util_jni.so` | ELF64 | Yes | FULL | Yes | Yes | 4 KB |
| `lib/arm64-v8a/libtraceroute.so` | ELF64 | Yes | FULL | Yes | Yes | 91 KB |
| `lib/arm64-v8a/libturingpri_mini.so` | ELF64 | Yes | FULL | Yes | Yes | 302 KB |
| `lib/arm64-v8a/libvideo_dec.so` | ELF64 | Yes | FULL | Yes | Yes | 1183 KB |
| `lib/arm64-v8a/libvideo_enc.so` | ELF64 | Yes | FULL | Yes | Yes | 1366 KB |

## 2. تفاصيل مكتبات `.so` ورموز JNI
### `lib/arm64-v8a/libBugly.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libBugly_Native.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libCNamaSDK.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_com_faceunity_wrapper_faceunity_00024AvatarInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024RotatedImage_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024SplitViewInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_fuAuthCountWithAPIName`, `Java_com_faceunity_wrapper_faceunity_fuAvatarBindItems`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToCurrentFBO`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTextureWithTrans`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarUnbindItems`, `Java_com_faceunity_wrapper_faceunity_fuBeautifyImage`, `Java_com_faceunity_wrapper_faceunity_fuBindItems`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToInstance`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToScene`, `Java_com_faceunity_wrapper_faceunity_fuCheckDebugItem`, `Java_com_faceunity_wrapper_faceunity_fuCheckGLError`, `Java_com_faceunity_wrapper_faceunity_fuClearCacheResource`, `Java_com_faceunity_wrapper_faceunity_fuClearItemTriggerListener`, `Java_com_faceunity_wrapper_faceunity_fuClearReadbackRelated`, `Java_com_faceunity_wrapper_faceunity_fuCreateEGLContext`, `Java_com_faceunity_wrapper_faceunity_fuCreateInstance`, `Java_com_faceunity_wrapper_faceunity_fuCreateItemFromPackage`, `Java_com_faceunity_wrapper_faceunity_fuCreateScene`

### `lib/arm64-v8a/libagora-fdkaac.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-ffmpeg.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-rtc-sdk.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `JNI_OnLoad`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyRecordingStateChanged`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyPlayoutVolumeChange`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeDataIsRecorded`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeGetPlayoutData`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpen`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpenWithUrl`

### `lib/arm64-v8a/libagora-soundtouch.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_ai_noise_suppression_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_audio_beauty_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_content_inspect_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_video_encoder_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (17)**: `JNI_OnLoad`, `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`

### `lib/arm64-v8a/libandroidx.graphics.path.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libaosl.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_aosl_lib_aosllog_setlogmethod`

### `lib/arm64-v8a/libc++_shared.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libdatastore_shared_counter.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (4)**: `Java_androidx_datastore_core_NativeSharedCounter_nativeTruncateFile`, `Java_androidx_datastore_core_NativeSharedCounter_nativeCreateSharedCounter`, `Java_androidx_datastore_core_NativeSharedCounter_nativeGetCounterValue`, `Java_androidx_datastore_core_NativeSharedCounter_nativeIncrementAndGetCounterValue`

### `lib/arm64-v8a/libfuai.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libhigh_available_android.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (49)**: `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetDesc`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLBSResponse`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCount`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCountEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDL`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDLList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetName`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeInit`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeNotifyAddressSucceed`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeRegisterCallback`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdate`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdateEx`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeNotifyConnectionTypeChanged`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeSetConnectionTypeQuery`, `JNI_OnLoad`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeCreateHAvailableObject`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeExitHAvailableEnvironment`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetBusinessService`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableNetworkCommunicator`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableObject`

### `lib/arm64-v8a/libhttpdns.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `Java_com_tencent_msdk_dns_base_jni_Jni_getNetworkStack`, `Java_com_tencent_msdk_dns_base_jni_Jni_sendToUnity`

### `lib/arm64-v8a/libimage_processing_util_jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (8)**: `Java_androidx_camera_core_ImageProcessingUtil_nativeCopyBetweenByteBufferAndBitmap`, `Java_androidx_camera_core_ImageProcessingUtil_nativeShiftPixel`, `Java_androidx_camera_core_ImageProcessingUtil_nativeWriteJpegToSurface`, `Java_androidx_camera_core_ImageProcessingUtil_nativeConvertAndroid420ToABGR`, `Java_androidx_camera_core_ImageProcessingUtil_nativeConvertAndroid420ToBitmap`, `Java_androidx_camera_core_ImageProcessingUtil_nativeRotateYUV`, `Java_androidx_camera_core_ImageProcessingUtil_nativeGetYUVImageVUOff`, `Java_androidx_camera_core_ImageProcessingUtil_nativeNewDirectByteBuffer`

### `lib/arm64-v8a/libligoandroid.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libmarsxlog.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (15)**: `JNI_OnLoad`, `Java_com_tencent_mars_xlog_Xlog_appenderClose`, `Java_com_tencent_mars_xlog_Xlog_appenderFlush`, `Java_com_tencent_mars_xlog_Xlog_appenderOpen`, `Java_com_tencent_mars_xlog_Xlog_getLogLevel`, `Java_com_tencent_mars_xlog_Xlog_getXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_logWrite`, `Java_com_tencent_mars_xlog_Xlog_logWrite2`, `Java_com_tencent_mars_xlog_Xlog_newXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_releaseXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_setAppenderMode`, `Java_com_tencent_mars_xlog_Xlog_setConsoleLogOpen`, `Java_com_tencent_mars_xlog_Xlog_setLogLevel`, `Java_com_tencent_mars_xlog_Xlog_setMaxAliveTime`, `Java_com_tencent_mars_xlog_Xlog_setMaxFileSize`

### `lib/arm64-v8a/libmmkv.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libndklib-common.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=false)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libne_audio.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (3)**: `Java_com_netease_share_media_internal_audio_AudioProcessModule_Create`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Free`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Process`

### `lib/arm64-v8a/libsud.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (25)**: `JNI_OnLoad`, `Java_tech_sud_runtime_component_websocket_WebSocket_onopen`, `Java_tech_sud_runtime_component_websocket_WebSocket_ontextmessage`, `Java_tech_sud_runtime_component_websocket_WebSocket_onbinarymessage`, `Java_tech_sud_runtime_component_websocket_WebSocket_onclose`, `Java_tech_sud_runtime_component_websocket_WebSocket_onerror`, `Java_tech_sud_runtime_core_JNIShell_create`, `Java_tech_sud_runtime_core_JNIShell_destroy`, `Java_tech_sud_runtime_core_JNIShell_setScreenSize`, `Java_tech_sud_runtime_core_JNIShell_setNotchInfo`, `Java_tech_sud_runtime_core_JNIShell_call`, `Java_tech_sud_runtime_core_JNIShell_onTouch`, `Java_tech_sud_runtime_core_JNIShell_setOption`, `Java_tech_sud_runtime_core_JNIShell_setJNIContext`, `Java_tech_sud_runtime_core_JNIShell_profileStart`, `Java_tech_sud_runtime_core_JNIShell_profileEnd`, `Java_tech_sud_runtime_core_JNIShell_deviceIs64Bit`, `Java_tech_sud_runtime_core_JNIShell_version`, `Java_tech_sud_runtime_core_JNIShell_gInitOrResize`, `Java_tech_sud_runtime_core_JNIShell_gRender`, `Java_tech_sud_runtime_core_JNIShell_gPause`, `Java_tech_sud_runtime_core_JNIShell_gResume`, `Java_tech_sud_runtime_core_JNIShell_gDestroy`, `Java_tech_sud_runtime_core_JNIShell_gTextBitmap`, `Java_tech_sud_runtime_core_JNIShell_setLogCallback`

### `lib/arm64-v8a/libsurface_util_jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `Java_androidx_camera_core_impl_utils_SurfaceUtil_nativeGetSurfaceInfo`

### `lib/arm64-v8a/libtraceroute.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_com_netease_nimlib_net_trace_TraceRoute_execute`

### `lib/arm64-v8a/libturingpri_mini.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libvideo_dec.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libvideo_enc.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

## 3. نقاط التحميل (`System.loadLibrary`)
- `com.juxiao.jni.JniUtils calls System.loadLibrary("ligoandroid")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("c++_shared")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("marsxlog")`

## 4. الدوال الأصلية (`native`)
- `com.juxiao.jni.JniUtils -> native String getAk(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getAkIv(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getDk(Object obj)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> a209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Map<Integer, String> map2, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> b209201_D0143CA805D77A12(SparseArray<Object> sparseArray, byte[] bArr, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> c209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> d209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> e209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> f209201_D0143CA805D77A12(SparseArray<Object> sparseArray, byte[] bArr, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> g209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> h209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> i209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Object obj, Object obj2, Object obj3)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native String j209201_D0143CA805D77A12()`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native byte[] k209201_D0143CA805D77A12(byte[] bArr)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void l209201_D0143CA805D77A12(InvocationHandler invocationHandler, AtomicReference<Object> atomicReference, ClassLoader classLoader)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> m209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> n209201_D0143CA805D77A12(SparseArray<Object> sparseArray, byte[] bArr, int i, String str, long j)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void onServiceConnected(ComponentName componentName, IBinder iBinder)`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m1()`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m2()`

---

# Smart R8 / ProGuard Behavior Map — com.wooya.mobile

- **Total Quarantined R8 Classes**: 6064
- **High-Signal Functional Classes Identified**: 112

## 1. Behavioral Category Breakdown
| Functional Role | R8 Classes |
| --- | ---: |
| Helper / Model | 2388 |
| Networking / API | 44 |
| UI / Navigation | 25 |
| Storage / Prefs / MMKV | 23 |
| WebView / JS Bridge | 21 |
| Crypto / TLS | 12 |
| SQL / Room DB | 5 |

## 2. Obfuscated Class Role Index
| R8 Class Path | Detected Role(s) | Key Signals / URLs |
| --- | --- | --- |
| `defpackage/lh5.java` | WebView / JS Bridge | WebView API usage |
| `defpackage/mh5.java` | WebView / JS Bridge | WebView API usage |
| `defpackage/d.java` | UI / Navigation | - |
| `defpackage/i.java` | Storage / Prefs / MMKV | - |
| `defpackage/x.java` | Networking / API | - |
| `defpackage/y.java` | Networking / API | - |
| `defpackage/bf.java` | Networking / API | - |
| `defpackage/bz.java` | UI / Navigation | - |
| `defpackage/ck.java` | Networking / API, Storage / Prefs / MMKV | - |
| `defpackage/cy.java` | Networking / API | - |
| `defpackage/cz.java` | Crypto / TLS | - |
| `defpackage/f1.java` | WebView / JS Bridge | WebView API usage |
| `defpackage/gl.java` | UI / Navigation | - |
| `defpackage/h6.java` | Storage / Prefs / MMKV | - |
| `defpackage/hb.java` | Networking / API, WebView / JS Bridge, UI / Navigation | WebView API usage |
| `defpackage/ho.java` | Networking / API, Storage / Prefs / MMKV | - |
| `defpackage/hp.java` | Networking / API | - |
| `defpackage/hs.java` | Networking / API | - |
| `defpackage/j8.java` | WebView / JS Bridge, Storage / Prefs / MMKV | WebView API usage; Key/Pref: BuglySdkInfos |
| `defpackage/jo.java` | SQL / Room DB | SQLite / Room access |
| `defpackage/ke.java` | Storage / Prefs / MMKV | - |
| `defpackage/kl.java` | Networking / API | - |
| `defpackage/l8.java` | Networking / API | - |
| `defpackage/ll.java` | Networking / API | - |
| `defpackage/my.java` | UI / Navigation | - |
| `defpackage/ng.java` | Networking / API | URL: https://issuetracker.google.com/issues/new?component=618491&template=125 |
| `defpackage/nq.java` | Storage / Prefs / MMKV | Key/Pref: proxy_notification_initialized |
| `defpackage/nt.java` | WebView / JS Bridge | WebView API usage |
| `defpackage/o6.java` | Networking / API, Storage / Prefs / MMKV | Key/Pref: branch_referral_shared_pref |
| `defpackage/oo.java` | Storage / Prefs / MMKV, SQL / Room DB | SQLite / Room access |
| `defpackage/qm.java` | Storage / Prefs / MMKV | - |
| `defpackage/sx.java` | Networking / API | - |
| `defpackage/tp.java` | WebView / JS Bridge | WebView API usage |
| `defpackage/ul.java` | UI / Navigation | - |
| `defpackage/va.java` | WebView / JS Bridge | WebView API usage |
| `defpackage/w0.java` | WebView / JS Bridge | WebView API usage |
| `defpackage/wa.java` | WebView / JS Bridge | WebView API usage |
| `defpackage/wk.java` | Networking / API, Crypto / TLS | Crypto: Cipher.getInstance("AES/CBC/PKCS7Padding" |
| `defpackage/xk.java` | Networking / API | - |
| `defpackage/yr.java` | Networking / API | - |
| `defpackage/zy.java` | UI / Navigation | - |
| `defpackage/a09.java` | Crypto / TLS | - |
| `defpackage/a10.java` | Storage / Prefs / MMKV | - |
| `defpackage/a23.java` | Networking / API | URL: http://dashif.org/thumbnail_tile |
| `defpackage/a3f.java` | SQL / Room DB | SQLite / Room access |
| `defpackage/a59.java` | Crypto / TLS | - |
| `defpackage/a6a.java` | WebView / JS Bridge | WebView API usage |
| `defpackage/a78.java` | UI / Navigation | - |
| `defpackage/a82.java` | UI / Navigation | - |
| `defpackage/aea.java` | UI / Navigation | - |
| `defpackage/ai6.java` | Networking / API | - |
| `defpackage/ai7.java` | WebView / JS Bridge | WebView API usage |
| `defpackage/ajf.java` | Crypto / TLS | - |
| `defpackage/alb.java` | Networking / API, Storage / Prefs / MMKV, UI / Navigation | Key/Pref: hasBan |
| `defpackage/am4.java` | Networking / API | URL: https://developer.android.com/guide/topics/media/issues/player-accessed- |
| `defpackage/ana.java` | Storage / Prefs / MMKV | Key/Pref: frc_ |
| `defpackage/as0.java` | Storage / Prefs / MMKV | - |
| `defpackage/asa.java` | Networking / API | - |
| `defpackage/au7.java` | Networking / API | - |
| `defpackage/au8.java` | Storage / Prefs / MMKV | Key/Pref: topic_operation_queue |
| `defpackage/av3.java` | Networking / API | URL: https://pic.vchat-onlie.com |
| `defpackage/avd.java` | UI / Navigation | - |
| `defpackage/aw0.java` | Networking 