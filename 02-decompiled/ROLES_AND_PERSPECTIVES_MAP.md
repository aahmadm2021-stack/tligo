# خريطة الأدوار وطرق الظهور حسب المستخدم — com.wooya.mobile

> يوضح هذا التقرير كل شاشة أو كلاس يتغير سلوكه أو مظهره حسب **دور المستخدم** (المالك مقابل الزائر، المضيف `Master` مقابل المساعد `Slave` والجمهور، المشرف والمحظور، هرم العائلة والنادي، الوكالة والمشاهير، قائد PK مقابل المتحدي، VIP/CP، وتوثيق الهاتف)، ويفصل بين **الشارات السبع لهوية المستخدم**.
> كما تمت إضافة تعليقات توضيحية `[ROLE: ...]` و`[ROLE-UI: ...]` مباشرة داخل ملفات `.java` النظيفة في `gradle-scaffold/app/src/main/java/`.

- **إجمالي الكلاسات ذات الأدوار المكتشفة**: 402 (+ 36 في R8)
- **شاشات العرض المزدوج (المالك مقابل مستخدم آخر)**: 15
- **شاشات المضيف `Master` / المساعد `Slave` / الجمهور**: 75
- **شاشات المشرفين والحظر والرقابة**: 42
- **شاشات العائلة / النادي (القائد، المشرف، العضو، المتقدم)**: 56
- **شاشات الوكالة / الوكلاء / المشاهير**: 21
- **شاشات تحدي PK (القائد مقابل المتحدي)**: 25
- **شاشات VIP / CP / البث المدفوع**: 42
- **شاشات التحقق وتوثيق الحساب مقابل الزائر**: 27

## 0. مصفوفة فصل شارات هوية المستخدم (7 Independent Badge Types — DO NOT MERGE!)
> **قاعدة حاسمة**: لا تدمج شارة **النوع/العمر** مع **مستوى الحساب/الثروة** أو **مستوى الغرفة** أو **الـ VIP** أو **الميداليات**؛ كل واحدة لها مصدر بيانات وأيقونة مستقلة:

| نوع الشارة | القاعدة البصرية ومنع الخلط | المعرفات والملفات المكتشفة في الكود |
| --- | --- | --- |
| **1) شارة النوع والعمر (Gender & Age Pill)** | كبسولة صغيرة بجانب الاسم للذكر/الأنثى + العمر — لا تدمجها مع المستوى أو VIP | gender (AppGlobalVariable), age (IMChatRoomMember), gender (IMChatRoomMember), gender (RankingItemInfo), gender (DynamicDetailBean), gender (DynamicUserInfo), gender (activity_user_info_modify.xml), birthday (activity_user_info_modify.xml) |
| **2) شارة مستوى الحساب / الثروة / الجاذبية (User / Wealth / Charm Level)** | مستوى إنفاق أو جاذبية الحساب الشخصي (`createLevelUrl` / `Wealth` / `Charm` / `Exper`) — منفصل تماماً عن النوع ومستوى الغرفة | wealthLevel (GameListInfo), charmLevel (AppGlobalVariable), charmLevel (RankingItemInfo), experLevel (RankingItemInfo), experLevel (RoomMemberComeInfo), createLevelUrl (BaseUrl) |
| **3) شارة مستوى الغرفة (Room Level)** | مستوى الغرفة نفسه من هدايا الحضور — لا يُخلط بمستوى حساب المستخدم | RoomLevelConfigBean (AppGlobalVariable), roomLevelUpConfig (AppGlobalVariable), RoomLevelConfigBean (DemoCache), roomLevelAddValue (UriProvider), roomLevelInfo (UriProvider), roomLevelMedalPics (UriProvider), roomlevel (layout_widget_multi_audio_micro.xml), roomlevel (view_stub_room_card_red_pack.xml) |
| **4) شارة مستوى المنشورات/اللحظات (Dynamic Level)** | مستوى تفاعل المنشورات فقط (`DynamicLevelHelpActivity`) | dynamicLevelInfo (UriProvider), DynamicLevelInfoBean (DynamicLevelInfoBean), DynamicLevelHelpActivity (DynamicDetailActivity), DynamicLevelInfoBean (DynamicLevelHelpActivity), DynamicLevelHelpActivity (DynamicLevelHelpActivity), dynamicLevelInfoBean (DynamicLevelHelpActivity) |
| **5) شارة الـ VIP والنبلاء (VIP / Noble)** | اشتراك مدفوع بامتيازات (`vipGrade`, `nobleLevel`, `loadNobleIcon`) — منفصل عن مستوى الثروة المجاني | VipDetailInfo (AppGlobalVariable), VipDetailInfo (IMChatRoomMember), vipDetailInfo (IMChatRoomMember), VipDetailInfo (RoomMemberComeInfo), vipDetailInfo (RoomMemberComeInfo), loadNobleIcon (ImgExtKt) |
| **6) شارة الوكالة / المشاهير / الرسمية (Agency / Celebrity / Official)** | اعتماد وكيل شحن أو مضيف وكالة أو شخصية مشهورة (`isAgent`, `isGuildManager`, `svga_user_info_agent`) | celebritygift (CelebrityGiftDetailBean), celebritygift (CelebrityGiftInfoBean), isAgent (BaseUrl), isOfficial (IMMessageCoreImpl), isAgent (UserInfo), isGuildManager (UserInfo) |
| **7) الميداليات وشارات الإهداء (Medals & WearBadges)** | ميداليات إنجاز أو هدايا قابلة للارتداء (`WearBadgeView`, `UserBadgeView2`, `MedalWall`, `setupGiftBadgeView`) | medalList (MedalRankUserInfo), MedalWallInfoBean (MedalWallInfoBean), MedalWallListBean (MedalWallListBean), MedalWallInfoBean (MedalWallListBean), medalList (MedalWallListBean), UserBadgeView2 (UserInfoDialog), MedalWallMedalsLayout (activity_medal_wall.xml), user_medals_view (dialog_user_info.xml) |


## 1. الشاشات المتقابلة لنفس الميزة حسب الدور (Paired Role-Screen Contrast)
| الميزة / المجال | منظور الدور الأول | منظور الدور المقابل |
| --- | --- | --- |
| البث المدفوع (Ticket Flow) | **Host Setup (Prepare)**: `PaidLivePrepareAdapter` | **Viewer / Ticket Purchase**: `PaidLiveDetailAdapter` |
| البث المدفوع (Ticket Flow) | **Host Setup (Prepare)**: `PaidLivePrepareDialog` | **Viewer / Ticket Purchase**: `PaidLiveDetailDialog` |
| غرفة البث (Host vs Co-Host) | **Master / Host**: `VideoRoomMasterDetailsFragment` | **Slave / Co-Host**: `VideoRoomSlaveDetailsFragment` |
| غرفة البث (Host vs Co-Host) | **Master / Host**: `VideoRoomMasterMultiDetailsFragment` | **Slave / Co-Host**: `VideoRoomSlaveMultiDetailsFragment` |
| تحدي الفريق (PK) | **Team PK Leader**: `VideoTeamPkLeaderInviteDialog` | **Invited User / Challenger**: `VideoTeamPkUserInviteDialog` |
| الملف الشخصي (Self vs Visitor) | **للمستخدم نفسه (Owner)**: `MineCenterFragment / ModifyUserInfoActivity` | **لمستخدم آخر (Visitor)**: `UserInfoActivity / ModifyUserInfoActivity` |
| العائلة / القبيلة (Family Hierarchy) | **القائد / المشرف / الطلبات**: `FamilyAdminManagerActivity, FamilyLeaderChangeActivity, FamilyHomeApplysAdapter` | **الأعضاء العاديون**: `FamilyMemberBean, FamilyMemberInvitedAttachment` |
| النادي (Club Hierarchy) | **إدارة / حظر النادي**: `DynamicClubCreateActivity, DynamicClubManagerActivity, DynamicClubUserBlackListActivity` | **أعضاء النادي**: `DynamicClubMembersActivity, DynamicClubMembersAdapter` |
| رقابة الغرفة (Moderation) | **المشرفون والتحذير**: `RoomManagers, RoomManagerChangedActionStrategy` | **المحظورون / القائمة السوداء**: `RoomBlackPresenter, IRoomBlackView` |

## 2. شاشات العرض المزدوج داخل نفس الشاشة (Self / Owner vs. Other-User / Visitor)
| الشاشة / الكلاس | عناصر ظهورها للمستخدم نفسه (Self) | عناصر ظهورها لمستخدم آخر (Visitor) | أبرز شرط في الكود |
| --- | --- | --- | --- |
| `FamilyTipAttachment` | currentUid | targetUser | L61 [Self vs Other]: if (nimFamilyTipBean != null && (targetUser6 = ni |
| `RoomManagerChangedActionStrategy` | isOwner | Blacklist | L36 [Self vs Other]: if (AvRoomDataManager.get().isOwner(iMChatRoomMem |
| `MsgViewHolderFamilyTip` | currentUid | targetUser | L222 [Self vs Other]: if (data3 != null && (targetUser6 = data3.getTar |
| `DressUpPresenter` | getCurrentUserId, WalletInfo, walletInfo | targetUid | - |
| `TeamChatActivity` | currentUid | SendGiftDialog, sendGiftDialogE, sendGiftDialog, SendGiftDialog_RESULT | L343 [Self vs Other]: if (currentUid != familyMemberBean.getUid()) { / |
| `VideoRoomDetailsFragment` | getCurrentUserId | Blacklist | L453 [VIP / CP / Paid]: if ((vipGrade <= 5 || vipGrade > 10) && ((idFr |
| `VideoMultiMicroView` | isOwner | targetUid | L296 [Host / Master / Slave]: if (micPosition > 100) { // [ROLE: Host  |
| `SendGiftDialog` | currentUid, wallet, WalletActivity | targetUid, SendGiftAttachment, SendGiftDialog, sendGiftDialog | L659 [Self vs Other]: if (familyMemberBean == null || currentUid == fa |
| `DynamicDetailActivity` | getCurrentUserId | SendGiftDialog, sendGiftDialog, SendGiftDialog_RESULT | - |
| `DynamicMyActivity` | currentUid | targetUid | - |
| `DynamicListFragment` | currentUid, getCurrentUserId | SendGiftDialog, sendGiftDialog, SendGiftDialog_RESULT | L407 [Self vs Other]: if (dynamicDetailBean.getVisible() == DynamicCre |
| `DynamicMyPostFragment` | currentUid | targetUid | - |
| `MineCenterFragment` | getCurrentUserId | UserBlackTabActivity, followNum | L1189 [Store / Equip / Wear]: if (StringUtils.isNotEmpty(userInfo.head |
| `MinePresenter` | getCurrentUserId | targetUid | - |
| `ModifyUserInfoActivity` | - | - | - |

## 3. تصنيف الأدوار المتخصصة داخل الحزمة

### أ) المضيف (Master) مقابل المساعد (Slave) والجمهور (75)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `RoomQueueMsgAttachment` | Host vs Audience | micPosition |
| `AudioRoomPkMsgActionStrategy` | Audio/Voice Room (Mic Seat System) | isRoomOwner |
| `MicQueueActionStrategy` | Host vs Audience | micPosition, currentUid |
| `CCQueueChangedActionStrategy` | Host vs Audience | micPosition |
| `MemberExitActionStrategy` | Host vs Audience | isRoomOwner, micPosition |
| `MemberInActionStrategy` | Host vs Audience | isRoomOwner, isOwner |
| `QueueChangedActionStrategy` | Host vs Audience | isRoomOwner, downMic, micPosition, isOwner |
| `RoomAudioPkActionStrategy` | Host vs Audience | isRoomOwner |
| `RoomMatchPkActionStrategy` | Host vs Audience | isRoomOwner |
| `NotifyInfo` | Host vs Audience | micPosition |
| `AudienceConfigManager` | Co-Host / Slave / Audience View | isRoomOwner, settings |
| `RoomEvent` | Host vs Audience | micPosition |
| `AvRoomAudioPkData` | Host vs Audience | isRoomOwner |
| `AvRoomDataManager` | Host vs Audience | isRoomOwner, downMic, micPosition, currentUid, isOwner |
| `IMNetEaseManager` | Host vs Audience | isRoomOwner, micPosition, currentUid, logout |
| `ReUsedSocketFactory` | Host vs Audience | isRoomOwner |
| `ReUsedWebSocketManager` | Host vs Audience | micPosition, currentUid |
| `DelayHandle` | Host vs Audience | isRoomOwner |
| `StickerGiftManager` | Host vs Audience | isRoomOwner |
| `RoomSettingsModel` | Host vs Audience | isRoomOwner |
| `MicMemberInfo` | Host vs Audience | isRoomOwner, micPosition |
| `UserInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isAnchor, isAgent, carUrl, headwearName, headwearUrl |
| `BaseCustomDialogFragment` | Host vs Audience | MultiMicroApplyMasterDialog |
| `BaseRoomFrameActivity` | Host vs Audience | isRoomOwner |
| `RoomFrameLoopActivity` | Host vs Audience | isRoomOwner |
| `RoomInviteActivity` | Host vs Audience | micPosition, isOwner |
| `RoomSelectBackgroundActivity` | Host vs Audience | isRoomOwner |
| `RoomSettingsActivity` | Moderator / Ban / Blacklist Control | isRoomOwner, RoomManagerListActivity, Blacklist |
| `VideoRoomMasterFinishedActivity` | Video Live Room — Host / Master | Video Live Room — Host / Master |
| `MessageAdapter` | Host vs Audience | isRoomOwner, vipGrade, isOwner |


### ب) مشرفو الغرف والمحظورون (Moderator & Blacklist) (42)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `IMChatRoomMember` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isManager, headwear_name, headwear_url, headwear_vgg_url |
| `RoomManagers` | Moderator / Ban / Blacklist Control | Blacklist, RoomManagers, roomManagerVersion |
| `BaseUrl` | Moderator / Ban / Blacklist Control | Blacklist, roleType, isAgent |
| `DynamicClubBean` | Moderator / Ban / Blacklist Control | Blacklist, roleType |
| `DynamicClubDetailListBean` | Moderator / Ban / Blacklist Control | Blacklist, roleType |
| `DynamicClubMemberBean` | Moderator / Ban / Blacklist Control | Blacklist, roleType |
| `NimDynamicClubBean` | Moderator / Ban / Blacklist Control | Blacklist, roleType, toUid |
| `StrategyProviders` | Moderator / Ban / Blacklist Control | RoomManagerChangedActionStrategy, Blacklist |
| `RoomManagerChangedActionStrategy` | Dual-Mode (Self/Owner vs Other-User/Visitor) | RoomManagerChangedActionStrategy, Blacklist, isOwner |
| `FriendDataCache` | Moderator / Ban / Blacklist Control | Blacklist, blackList |
| `RoomUserRoleBean` | Moderator / Ban / Blacklist Control | Blacklist, roleType |
| `RoomBlackPresenter` | Moderator / Ban / Blacklist Control | Blacklist, RoomBlackPresenter, roomBlackPresenter |
| `RoomManagerPresenter` | Moderator / Ban / Blacklist Control | Blacklist, RoomManagerPresenter, roomManagerPresenter |
| `IRoomBlackView` | Moderator / Ban / Blacklist Control | Blacklist |
| `IRoomManagerView` | Moderator / Ban / Blacklist Control | Blacklist |
| `SudGameInfoBean` | Moderator / Ban / Blacklist Control | Blacklist, kickUser |
| `YoutubeControllerConfigBean` | Moderator / Ban / Blacklist Control | Blacklist, isMuted |
| `IMKey` | Moderator / Ban / Blacklist Control | Blacklist, roomManagerVersion |
| `AudioRoomBlackListActivity` | Audio/Voice Room (Mic Seat System) | RoomBlackPresenter |
| `RoomCardSettingsActivity` | Moderator / Ban / Blacklist Control | RoomManagerListActivity, Blacklist |
| `RoomManagerListActivity` | Moderator / Ban / Blacklist Control | RoomManagerPresenter, RoomManagerListAdapter, Blacklist, RoomManagerListActivity |
| `RoomSettingsActivity` | Moderator / Ban / Blacklist Control | isRoomOwner, RoomManagerListActivity, Blacklist |
| `RoomManagerListAdapter` | Moderator / Ban / Blacklist Control | Blacklist, RoomManagerListAdapter |
| `VideoRoomOnlineUserAdapter` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isManager, headwearVggUrl, headwearUrl, headwearUrl2, Equip |
| `LiveCheckWarnDialog` | Moderator / Ban / Blacklist Control | LiveCheckWarnDialog, Blacklist, LiveCheckWarnDialogDelegate |
| `RoomExceptionUserDialog` | Moderator / Ban / Blacklist Control | Blacklist |
| `RoomFunctionDialog` | Moderator / Ban / Blacklist Control | onMic, isRoomOwner, Blacklist, isManager |
| `AudioRoomDetailsFragment` | Audio/Voice Room (Mic Seat System) | isRoomOwner, micPosition, kickUser, isLeader, currentUid |
| `BaseRoomDetailsFragment` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isRoomOwner, onMic, RoomManagerListActivity, isManager, headwear |
| `RoomBlackFragment` | Moderator / Ban / Blacklist Control | Blacklist, RoomBlackFragment |


### ج) العائلة والنادي (Leader / Admin / Member / Applicant) (56)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `AppGlobalVariable` | Family / Club Role Hierarchy | FamilyMemberBean, familyMemberBean, logOut |
| `FamilyApplyBean` | Family / Club Role Hierarchy | FamilyApplyBean |
| `FamilyApplyListBean` | Family / Club Role Hierarchy | FamilyApplyListBean, FamilyApplyBean, familyApplyJoinRecords |
| `FamilyInfoBean` | Family / Club Role Hierarchy | FamilyMemberBean, familyApplyRedNum, patriarch |
| `FamilyManageBean` | Family / Club Role Hierarchy | FamilyMemberBean, patriarch |
| `FamilyMemberBean` | Family / Club Role Hierarchy | FamilyMemberBean |
| `AppDotTipBean` | Family / Club Role Hierarchy | familyApplyRedNum |
| `ClubManagerInviteAttachment` | Family / Club Role Hierarchy | ClubManagerInviteAttachment |
| `ClubManagerInviteStateAttachment` | Family / Club Role Hierarchy | ClubManagerInviteStateAttachment |
| `FamilyMemberInvitedAttachment` | Family / Club Role Hierarchy | FamilyMemberInvitedAttachment |
| `FamilyMemberInvitedStateAttachment` | Family / Club Role Hierarchy | FamilyMemberInvitedStateAttachment |
| `CustomAttachParser` | Family / Club Role Hierarchy | ClubManagerInviteAttachment, ClubManagerInviteStateAttachment, FamilyMemberInvitedAttachment, FamilyMemberInvitedStateAttachment, SendVipAttachment |
| `RoomVideoPKInviteLeaderStrategy` | Family / Club Role Hierarchy | isLeader |
| `RoomVideoPKInviteMemberStrategy` | Family / Club Role Hierarchy | isLeader |
| `IMMessageCoreImpl` | Family / Club Role Hierarchy | ClubManagerInviteStateAttachment, clubManagerInviteStateAttachment, isOfficial |
| `IMRoomVideoPKInviteLeaderBean` | Family / Club Role Hierarchy | isLeader |
| `TeamGiftThanksAdapter` | Family / Club Role Hierarchy | FamilyMemberBean, familyMemberInfo |
| `MsgViewHolderClubManagerInvite` | Family / Club Role Hierarchy | ClubManagerInviteAttachment, clubManagerInviteAttachment |
| `MsgViewHolderClubManagerInviteState` | Family / Club Role Hierarchy | ClubManagerInviteStateAttachment, clubManagerInviteStateAttachment, clubManagerInviteStateAttachment2 |
| `MsgViewHolderFamilyMemberInvited` | Family / Club Role Hierarchy | FamilyMemberInvitedAttachment, familyMemberInvitedAttachment |
| `MsgViewHolderFamilyMemberInvitedState` | Family / Club Role Hierarchy | FamilyMemberInvitedStateAttachment, familyMemberInvitedStateAttachment, familyMemberInvitedStateAttachment2 |
| `MsgViewHolderFamilyShare` | Family / Club Role Hierarchy | FamilyHomePageActivity |
| `TeamGiftGetUserListView` | Family / Club Role Hierarchy | FamilyMemberBean, familyMemberInfo |
| `TeamChatActivity` | Dual-Mode (Self/Owner vs Other-User/Visitor) | FamilyMemberBean, familyMemberBean, currentUid, SendGiftDialog, sendGiftDialogE |
| `AudioRoomDetailsFragment` | Audio/Voice Room (Mic Seat System) | isRoomOwner, micPosition, kickUser, isLeader, currentUid |
| `VideoRoomMasterDetailsFragment` | Video Live Room — Host / Master | RoomMasterBackgroundDialog, PaidLiveDetailDialog, PaidLivePrepareDialog, roomMasterBackgroundDialog, roomMasterBackgroundDialog2 |
| `SendGiftDialog` | Dual-Mode (Self/Owner vs Other-User/Visitor) | FamilyMemberBean, familyMemberBean, CpRelationGiftHelpDialog, cpRelationGiftHelpDialog, currentUid |
| `DynamicClubCreateActivity` | Family / Club Role Hierarchy | Family / Club Role Hierarchy |
| `DynamicClubManagerActivity` | Family / Club Role Hierarchy | Family / Club Role Hierarchy |
| `DynamicClubMembersActivity` | Family / Club Role Hierarchy | Family / Club Role Hierarchy |


### د) الوكالة والوكلاء والمشاهير (Agency / Agent / Celebrity) (21)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `CelebrityGiftDetailBean` | Agency / Agent / Celebrity Role | celebritygift, CelebrityGiftDetailBean |
| `CelebrityGiftInfoBean` | Agency / Agent / Celebrity Role | celebritygift, CelebrityGiftInfoBean, CelebrityGiftDetailBean, celebrityGiftDetailBean |
| `BaseUrl` | Moderator / Ban / Blacklist Control | Blacklist, roleType, isAgent |
| `IMMessageCoreImpl` | Family / Club Role Hierarchy | ClubManagerInviteStateAttachment, clubManagerInviteStateAttachment, isOfficial |
| `UserInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isAnchor, isAgent, carUrl, headwearName, headwearUrl |
| `MsgViewHolderContentJump` | Agency / Agent / Celebrity Role | celebritygift, CelebrityGiftActivity |
| `CelebrityGiftActivity` | Agency / Agent / Celebrity Role | celebritygift, CelebrityGiftDetailBean, CelebrityGiftInfoBean, CelebrityGiftActivity, CelebrityGiftApplyStateDialog |
| `CelebrityGiftEditActivity` | Agency / Agent / Celebrity Role | celebritygift, CelebrityGiftDetailBean, CelebrityGiftEditActivity, celebrityGiftEditActivity |
| `CelebrityGiftImageStyleActivity` | Agency / Agent / Celebrity Role | celebritygift, CelebrityGiftImageStyleActivity |
| `MusicPickerActivity` | Agency / Agent / Celebrity Role | celebritygift |
| `MusicListAdapter` | Agency / Agent / Celebrity Role | celebritygift |
| `CelebrityGiftApplyStateDialog` | Agency / Agent / Celebrity Role | celebritygift, CelebrityGiftApplyStateDialog, celebrityGiftApplyStateDialog |
| `CelebrityGiftHelpdialog` | Agency / Agent / Celebrity Role | celebritygift, CelebrityGiftHelpdialog, celebrityGiftHelpdialog, celebrityGiftHelpdialog2 |
| `CelebrityGiftPreViewDialog` | Agency / Agent / Celebrity Role | celebritygift, CelebrityGiftPreViewDialog |
| `CelebrityGiftDetailFragment` | Agency / Agent / Celebrity Role | celebritygift, CelebrityGiftDetailBean, CelebrityGiftInfoBean, CelebrityGiftEditActivity, CelebrityGiftPreViewDialog |
| `CelebrityPresenter` | Agency / Agent / Celebrity Role | celebritygift |
| `MineCenterFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | UserBlackTabActivity, FamilyHomePageActivity, celebritygift, CelebrityGiftActivity, headwearVggUrl |
| `UserInfoBaseFragment` | Agency / Agent / Celebrity Role | isAnchor, isAgent |
| `AgentRechargeAdapter` | Agency / Agent / Celebrity Role | AgentRechargeAdapter |
| `AgentRechargeListActivity` | Agency / Agent / Celebrity Role | AgentRechargeListActivity, AgentRechargeAdapter, agentRechargeAdapter, wallet |
| `AgencyMediaDetailActivity` | Agency / Agent / Celebrity Role | AgencyMediaDetailActivity, agencyMediaDetailActivity |


### هـ) تحدي PK (Leader vs Challenger) (25)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `AvRoomVideoTeamPkData` | PK Leader vs Competitor | Challenger, currentUid |
| `BaseMvpListStatusDialogFragment` | PK Leader vs Competitor | PkPreparedStartSearchDialog, Challenger |
| `PkPreparedStartFriendItemFragment` | PK Leader vs Competitor | Challenger, PkPreparedStartFriendItemFragment |
| `VideoRoomDetailsFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | micPosition, isRoomOwner, LiveCheckWarnDialog, Blacklist, liveCheckWarnDialog |
| `VideoRoomMasterDetailsFragment` | Video Live Room — Host / Master | RoomMasterBackgroundDialog, PaidLiveDetailDialog, PaidLivePrepareDialog, roomMasterBackgroundDialog, roomMasterBackgroundDialog2 |
| `VideoRoomSlaveDetailsFragment` | Video Live Room — Co-Host / Slave | isRoomOwner, micPosition, TeamPkDetailView, Challenger |
| `TeamPkDetailView` | PK Leader vs Competitor | TeamPkDetailView, Challenger, teamPkDetailView, teamPkDetailView2 |
| `PkInviteRejectDialog` | PK Leader vs Competitor | Challenger, PkInviteRejectDialog |
| `PkInviteWaitDialog` | PK Leader vs Competitor | Challenger, PkInviteWaitDialog, PkInviteWaitDialogDelegate, pkInviteWaitDialog |
| `PkInvitedInfoDialog` | PK Leader vs Competitor | Challenger, PkInvitedInfoDialog |
| `PkPreparedStartDialog` | PK Leader vs Competitor | Challenger, PkPreparedStartDialog |
| `PkPreparedStartFriendDialog` | PK Leader vs Competitor | PkPreparedStartFriendItemFragment, PkPreparedStartFriendDialog, Challenger, pkPreparedStartFriendDialog, pkPreparedStartFriendItemFragment |
| `PkPreparedStartSearchDialog` | PK Leader vs Competitor | Challenger, PkPreparedStartSearchDialog |
| `VideoTeamPKResultDialog` | PK Leader vs Competitor | Challenger |
| `VideoTeamPkCommonOpDialog` | PK Leader vs Competitor | Challenger |
| `VideoTeamPkFightDialog` | PK Leader vs Competitor | Challenger |
| `VideoTeamPkLeaderInviteDialog` | PK Leader vs Competitor | Challenger |
| `VideoTeamPkSearchDialog` | PK Leader vs Competitor | Challenger |
| `VideoTeamPkSenderDialog` | PK Leader vs Competitor | Challenger |
| `VideoTeamPkTeamDialog` | PK Leader vs Competitor | Challenger |
| `VideoTeamPkUserInviteDialog` | PK Leader vs Competitor | Challenger |
| `VideoRoomDetailPresenter` | PK Leader vs Competitor | isRoomOwner, Challenger, pkInviteAgree, pkInvite, targetUid |
| `AudioRoomPkUserListFragment` | Audio/Voice Room (Mic Seat System) | Challenger |
| `AudioRoomPkUserListTabDialog` | Audio/Voice Room (Mic Seat System) | Challenger |
| `AudioRoomPkUserSearchDialog` | Audio/Voice Room (Mic Seat System) | Challenger |


### و) VIP و CP والغرف المدفوعة (42)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `SendVipAttachment` | VIP / CP / Paid Tier | SendVipAttachment |
| `SendVipStateAttachment` | VIP / CP / Paid Tier | SendVipStateAttachment |
| `CustomAttachParser` | Family / Club Role Hierarchy | ClubManagerInviteAttachment, ClubManagerInviteStateAttachment, FamilyMemberInvitedAttachment, FamilyMemberInvitedStateAttachment, SendVipAttachment |
| `RankItemInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | headwearUrl, headwearVggUrl, vipGrade |
| `NIMSendVipBean` | VIP / CP / Paid Tier | vipGrade |
| `VipDetailInfo` | VIP / CP / Paid Tier | vipGrade |
| `VipProdBean` | VIP / CP / Paid Tier | vipGrade |
| `VipSendRecordBean` | VIP / CP / Paid Tier | vipGrade |
| `MsgViewHolderSendVip` | VIP / CP / Paid Tier | SendVipAttachment, sendVipAttachment |
| `MsgViewHolderSendVipState` | VIP / CP / Paid Tier | SendVipStateAttachment, sendVipStateAttachment, sendVipStateAttachment2 |
| `MainPersonalChatActivity` | VIP / CP / Paid Tier | SendVipSingleDialog, sendVipSingleDialog, targetUid, SendGiftDialog, SendGiftDialog_DATA |
| `MessageAdapter` | Host vs Audience | isRoomOwner, vipGrade, isOwner |
| `PaidLiveDetailAdapter` | Video Live Room — Co-Host / Slave | PaidLiveDetailAdapter |
| `PaidLiveListDetailAdapter` | Host vs Audience | PaidLiveListDetailAdapter, isFollow |
| `PaidLivePrepareAdapter` | Video Live Room — Host / Master | PaidLivePrepareAdapter |
| `PaidLiveDetailDialog` | Video Live Room — Co-Host / Slave | PaidLiveDetailAdapter, PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLiveDetailDialogDelegate, paidLiveDetailDialog |
| `PaidLiveListDetailDialog` | Host vs Audience | PaidLiveListDetailAdapter, PaidLiveListDetailDialog, paidLiveListDetailAdapter, isFollow |
| `PaidLivePrepareDialog` | Video Live Room — Host / Master | PaidLivePrepareAdapter, PaidLivePrepareDialog, PaidLivePrepareDialogDelegate, paidLivePrepareDialog, paidLivePrepareAdapter |
| `BaseRoomDetailsFragment` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isRoomOwner, onMic, RoomManagerListActivity, isManager, headwear |
| `VideoRoomDetailsFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | micPosition, isRoomOwner, LiveCheckWarnDialog, Blacklist, liveCheckWarnDialog |
| `VideoRoomMasterDetailsFragment` | Video Live Room — Host / Master | RoomMasterBackgroundDialog, PaidLiveDetailDialog, PaidLivePrepareDialog, roomMasterBackgroundDialog, roomMasterBackgroundDialog2 |
| `AudioMicView` | VIP / CP / Paid Tier | vipGrade, getMyUid |
| `PersonalChatFragment` | VIP / CP / Paid Tier | SendVipSingleDialog, sendVipSingleDialog, SendGiftDialog, isLike, sendGiftDialog |
| `CpRelationGiftHelpDialog` | VIP / CP / Paid Tier | CpRelationGiftHelpDialog |
| `SendGiftDialog` | Dual-Mode (Self/Owner vs Other-User/Visitor) | FamilyMemberBean, familyMemberBean, CpRelationGiftHelpDialog, cpRelationGiftHelpDialog, currentUid |
| `GiftTipLayout` | VIP / CP / Paid Tier | CpSpaceActivity, currentUid |
| `MineCenterFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | UserBlackTabActivity, FamilyHomePageActivity, celebritygift, CelebrityGiftActivity, headwearVggUrl |
| `CpRelationBindActivity` | VIP / CP / Paid Tier | CpRelationBindActivity, CpRelationBindAdapter, CpSpaceHelpDialog, CpSpaceHelpTab, cpRelationBindActivity |
| `CpSpaceActivity` | VIP / CP / Paid Tier | CpSpaceActivity, CpSpaceHelpDialog, CpSpaceHelpTab, CpSpaceFragment, cpSpaceActivity |
| `UserInfoActivity` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | headwearUrl, headwearVggUrl, carUrl, vipGrade, beuid |


### ز) التحقق وتوثيق الهاتف والحساب (27)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `DemoCache` | Self / Owner Perspective | bindPhoneTipCount, currentUid, settings |
| `AuthCoreImpl` | Self / Owner Perspective | isLogin, logout, logOut |
| `IAuthCore` | Self / Owner Perspective | isLogin, logout |
| `InputFilterExtKt` | Auth / Verified / Guest Gated | bindPhoneNumberInputFilter |
| `FbBindInfo` | Auth / Verified / Guest Gated | bindPhone |
| `InitPresenter` | Auth / Verified / Guest Gated | BaseCertMvpPresenter |
| `BaseCertMvpPresenter` | Auth / Verified / Guest Gated | BaseCertMvpPresenter |
| `IBaseCertMvpView` | Auth / Verified / Guest Gated | Auth / Verified / Guest Gated |
| `LoginPresenter` | Auth / Verified / Guest Gated | BaseCertMvpPresenter |
| `ADBTestActivity` | Auth / Verified / Guest Gated | isLogin |
| `MainActivity` | Self / Owner Perspective | BindPhoneTipDialog, bindPhoneTipCount, getCurrentUserId, logout |
| `RoomNotificationActivity` | Auth / Verified / Guest Gated | isLogin |
| `BaseCertMvpActivity` | Self / Owner Perspective | BaseCertMvpPresenter, BaseCertMvpActivity, baseCertMvpActivity, logout |
| `ForgetPasswordActivity` | Auth / Verified / Guest Gated | bindPhoneNumberInputFilter |
| `LoginActivity` | Auth / Verified / Guest Gated | BaseCertMvpActivity |
| `PasswordLoginActivity` | Auth / Verified / Guest Gated | BaseCertMvpActivity |
| `VerificationLoginAuthActivity` | Auth / Verified / Guest Gated | BaseCertMvpActivity, VerificationLoginAuthActivity, bindPhoneNumberInputFilter, verificationLoginAuthActivity |
| `VerificationLoginAuthDebugActivity` | Auth / Verified / Guest Gated | BaseCertMvpActivity, VerificationLoginAuthDebugActivity, verificationLoginAuthDebugActivity |
| `FacebookLoginErrorDialog` | Auth / Verified / Guest Gated | VerificationLoginAuthActivity |
| `BindPhoneOrResetPswActivity` | Auth / Verified / Guest Gated | BindPhoneOrResetPswActivity, BindPhoneDialog, bindPhoneOrResetPswActivity, BindPhoneDialog_RESULT, bindPhoneDialog |
| `ResetBindPhoneActivity` | Self / Owner Perspective | bindPhoneNumberInputFilter, getCurrentUserId |
| `ResetPwdActivity` | Auth / Verified / Guest Gated | bindPhoneNumberInputFilter |
| `SettingActivity` | Self / Owner Perspective | BindPhoneOrResetPswActivity, BindPhoneTipDialog, bindPhoneTipCount, bindPhoneTipDialog, logout |
| `BindPhoneDialog` | Auth / Verified / Guest Gated | BindPhoneDialog, bindPhoneDialog, BindPhoneDialog_RESULT |
| `BindPhoneTipDialog` | Self / Owner Perspective | BindPhoneTipDialog, bindPhoneTipDialog, bindPhoneTipDialog2, Settings_NoRemind_1730, Settings_ClickNotBind_1730 |
| `ResetPhoneFragment` | Auth / Verified / Guest Gated | bindPhoneNumberInputFilter |
| `BinderPhoneActivity` | Self / Owner Perspective | bindPhoneNumberInputFilter, wallet |


## 4. ملفات Layout المرتبطة بأدوار المشاهد (Role UI IDs)
| ملف الـ XML | نمط العرض | المعرفات المكتشفة |
| --- | --- | --- |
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
| `res/layout/fragment_game_room_detail.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/fragment_live_pager_attention_streams.xml` | Other-User/Visitor UI controls | tv_follow |
| `res/layout/fragment_relation_cp.xml` | Domain Role Layout | cp_space |
| `res/layout/fragment_video_master_multi_room_detail.xml` | Domain Role Layout | master, Master |
| `res/layout/fragment_video_master_room_detail.xml` | Domain Role Layout | master, Master |
| `res/layout/fragment_video_slave_multi_room_detail.xml` | Other-User/Visitor UI controls | send_gift, slave, Slave |
| `res/layout/fragment_video_slave_room_detail.xml` | Other-User/Visitor UI controls | send_gift, slave, Slave |
| `res/layout/item_cp_space_pet.xml` | Domain Role Layout | cp_space |
| `res/layout/item_cp_space_pet_bg.xml` | Domain Role Layout | cp_space |
| `res/layout/item_cp_space_privilege.xml` | Domain Role Layout | cp_space |
| `res/layout/item_cp_space_reward.xml` | Domain Role Layout | cp_space |
| `res/layout/item_dialog_cp_space_privilege.xml` | Domain Role Layout | cp_space |
| `res/layout/item_dynamic_master_banner.xml` | Domain Role Layout | master |
| `res/layout/item_family_member_op.xml` | Domain Role Layout | family_leader |
| `res/layout/item_gift_tab_reward.xml` | Domain Role Layout | cp_space |
| `res/layout/item_home_live_master_banner.xml` | Domain Role Layout | master |
| `res/layout/item_room_notify_tip_follow_view.xml` | Other-User/Visitor UI controls | tv_follow |
| `res/layout/item_room_notify_tip_gift_view.xml` | Other-User/Visitor UI controls | tv_follow |
| `res/layout/layout_msg_view_holder_club_manager_invite.xml` | Domain Role Layout | club_manager |
| `res/layout/layout_msg_view_holder_room_send_gift.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/layout_msg_view_holder_team_gift.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/layout_room_audio_bottom_view.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/layout_room_video_slave_bottom_view.xml` | Other-User/Visitor UI controls | send_gift, slave |
| `res/layout/layout_widget_couple_detail.xml` | Domain Role Layout | cp_space |
| `res/layout/layout_widget_gift_avatar.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/layout_widget_load_transition.xml` | Domain Role Layout | slave |
| `res/layout/layout_widget_pk_micro_item.xml` | Domain Role Layout | slave |
| `res/layout/layout_widget_video_multi_bottom.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/list_item_agent_recharge_user.xml` | Domain Role Layout | agent_recharge |
| `res/layout/list_item_gift_avatar.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/list_item_gift_familty_avatar.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/multi_normal_micro_item.xml` | Domain Role Layout | slave |
| `res/layout/pupup_game_ludo_user_more.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/view_gift_cp_level.xml` | Domain Role Layout | cp_space |
| `res/layout/view_user_home_cp.xml` | Domain Role Layout | cp_space |

## 5. الفهرس الكامل للأدوار والصلاحيات في الكود (438)
| المسار | نمط الظهور | الأدوار المكتشفة |
| --- | --- | --- |
| `com/tongdaxing/xchat_core/AppGlobalVariable.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/BaseMvpPresenter.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/DemoCache.java` | Self / Owner Perspective | Self / Owner View, Authenticated / Verified / Phone-Bound vs Guest |
| `com/tongdaxing/xchat_core/auth/AuthCoreImpl.java` | Self / Owner Perspective | Authenticated / Verified / Phone-Bound vs Guest |
| `com/tongdaxing/xchat_core/auth/IAuthCore.java` | Self / Owner Perspective | Authenticated / Verified / Phone-Bound vs Guest |
| `com/tongdaxing/xchat_core/bean/IMChatRoomMember.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Room Moderator / Banned / Blacklisted, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/bean/RankingItemInfo.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/bean/RoomManagers.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/blindbox/BlindBoxGiftAttachment.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/celebritygift/CelebrityGiftDetailBean.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/tongdaxing/xchat_core/celebritygift/CelebrityGiftInfoBean.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/tongdaxing/xchat_core/constant/BaseUrl.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted, Agency / Agent / Celebrity / Official |
| `com/tongdaxing/xchat_core/discover/ExploreFullBanner.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/dynamic/club/DynamicClubBean.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/dynamic/club/DynamicClubDetailListBean.java` | Moderator / Ban / Blacklist Control | Other User / Visitor View, Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/dynamic/club/DynamicClubMemberBean.java` | Moderator / Ban / Blacklist Control | Other User / Visitor View, Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/dynamic/club/NimDynamicClubBean.java` | Moderator / Ban / Blacklist Control | Other User / Visitor View, Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/ext/InputFilterExtKt.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/tongdaxing/xchat_core/family/FamilyApplyBean.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/family/FamilyApplyListBean.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/family/FamilyInfoBean.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/family/FamilyManageBean.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/family/FamilyMemberBean.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/family/NimFamilyTipBean.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/gift/ComboGiftUIModel.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/gift/GiftReceiveInfo.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Other User / Visitor View, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/gift/GiftTabBean.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/gift/LuckyGiftBackInfo.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/home/AppDotTipBean.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/im/attachment/im/BlindBoxFullBannerAttachment.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/im/attachment/im/RoomCoupleUpMicroAttachment.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/im/attachment/im/RoomQueueMsgAttachment.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/im/attachment/im/RoomTipAttachment.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/im/attachment/nim/ClubManagerInviteAttachment.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/im/attachment/nim/ClubManagerInviteStateAttachment.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/im/attachment/nim/FamilyMemberInvitedAttachment.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/im/attachment/nim/FamilyMemberInvitedStateAttachment.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/im/attachment/nim/FamilyTipAttachment.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor) |
| `com/tongdaxing/xchat_core/im/attachment/nim/NimGiftAttachment.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/im/attachment/nim/RedPacketAttachment.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/tongdaxing/xchat_core/im/attachment/nim/SendVipAttachment.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/tongdaxing/xchat_core/im/attachment/nim/SendVipStateAttachment.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/tongdaxing/xchat_core/im/attachment/parse/CustomAttachParser.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member), VIP / Noble / CP Couple / Paid Access |
| `com/tongdaxing/xchat_core/im/attachment/strategy/StrategyProviders.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/im/attachment/strategy/custom/AudioRoomPkMsgActionStrategy.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/im/attachment/strategy/custom/MicQueueActionStrategy.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/im/attachment/strategy/custom/RoomTipActionStrategy.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/CCQueueChangedActionStrategy.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/MemberBlackAddActionStrategy.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/MemberExitActionStrategy.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/MemberInActionStrategy.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/MemberKickedActionStrategy.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/MultiVideoInviteUserActionStrategy.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/QueueChangedActionStrategy.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/QueueMicUpdateActionStrategy.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/RoomAudioPkActionStrategy.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/RoomManagerChangedActionStrategy.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/RoomMatchPkActionStrategy.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/RoomVideoPKInviteLeaderStrategy.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/im/attachment/strategy/route/RoomVideoPKInviteMemberStrategy.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/im/bean/NotifyInfo.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/im/message/IMMessageCoreImpl.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member), Agency / Agent / Celebrity / Official |
| `com/tongdaxing/xchat_core/initial/FbBindInfo.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/tongdaxing/xchat_core/manager/config/AudienceConfigManager.java` | Co-Host / Slave / Audience View | Room Slave / Co-Host / Audience Perspective |
| `com/tongdaxing/xchat_core/manager/log/RoomEvent.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/manager/room/AvRoomAudioPkData.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/manager/room/AvRoomDataManager.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/manager/room/AvRoomVideoTeamPkData.java` | PK Leader vs Competitor | Self / Owner View, PK Team Leader vs Challenger |
| `com/tongdaxing/xchat_core/manager/room/IMNetEaseManager.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/manager/socket/ReUsedSocketFactory.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/manager/socket/ReUsedWebSocketManager.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/manager/sticker/DelayHandle.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/manager/sticker/StickerGiftManager.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/model/BaseMvpModel.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/mvi/base/BaseViewModel.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/mvi/repository/ShareRepository.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/mvi/viewmodels/ShareViewModel.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/nim/cache/FriendDataCache.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/player/PlayerCoreImpl.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/rank/HourRankBean.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/rank/RankItemInfo.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access |
| `com/tongdaxing/xchat_core/rank/RankItemPreloadModel.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/rank/RankPreloadModel.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/rank/RankTypePreloadModel.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/rank/RoomRankInfo.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/redpacket/bean/ActionDialogInfo.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/tongdaxing/xchat_core/redpacket/bean/RedPacketInfoV2.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/tongdaxing/xchat_core/redpacket/bean/ShareRedBagInfo.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/tongdaxing/xchat_core/redpacket/bean/WebViewInfo.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/tongdaxing/xchat_core/room/bean/RoomUserRoleBean.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/room/bean/roompk/IMAudioRoomPropNotifyBean.java` | Audio/Voice Room (Mic Seat System) | Other User / Visitor View, Audio / Voice Room (Mic Seats) |
| `com/tongdaxing/xchat_core/room/face/FaceCoreImpl.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/room/im/IMRoomModeCpGradeBean.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/room/im/pks/IMRoomVideoPKInviteLeaderBean.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/tongdaxing/xchat_core/room/model/RoomInviteModel.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/room/model/RoomSettingsModel.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/room/presenter/RoomBlackPresenter.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/room/presenter/RoomManagerPresenter.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/room/presenter/RoomSettingsPresenter.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/room/queue/bean/MicMemberInfo.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/tongdaxing/xchat_core/room/view/IRoomBlackView.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/room/view/IRoomManagerView.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/share/IShareCore.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/tongdaxing/xchat_core/share/ShareCoreImpl.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/tongdaxing/xchat_core/sud/SudNetWorkDepository.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/tongdaxing/xchat_core/sud/bean/SudGameInfoBean.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_core/user/bean/dress/DressUpInfo.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/user/bean/dress/UserHomeDressUpInfo.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/user/bean/naming/NamingGiftItemUIModel.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/user/bean/user/UserHomeWearGalleryBean.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/user/bean/user/UserInfo.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Other User / Visitor View, Host / Room Owner vs Audience, Agency / Agent / Celebrity / Official, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/user/bean/vip/NIMSendVipBean.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/tongdaxing/xchat_core/user/bean/vip/VipDetailInfo.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/tongdaxing/xchat_core/user/bean/vip/VipProdBean.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/tongdaxing/xchat_core/user/bean/vip/VipSendRecordBean.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/tongdaxing/xchat_core/user/core/user/UserCoreImpl.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/utils/BeanUtils.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/tongdaxing/xchat_core/wrapper/ItemListViewWrapper.java` | Self / Owner Perspective | Self / Owner View |
| `com/tongdaxing/xchat_core/youtube/YoutubeControllerConfigBean.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/tongdaxing/xchat_framework/im/constants/IMKey.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
