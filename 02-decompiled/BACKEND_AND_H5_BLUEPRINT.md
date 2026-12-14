# المخطط الشامل للخادم الخلفي وصفحات H5 وإعادة البناء — com.wooya.mobile

> يجمع هذا الدليل **كل مسارات الـ APIs** (بما فيها دوال `UriProvider.concat` و`Retrofit` و`WebSocket`)، **الحقول البرمجية للـ DTOs حتى بدون `@SerializedName`**، **جداول حالات `switch` ومفاتيح `JSONObject` المستعادة من البايت-كود (`dexlib2`)**، **بروتوكول الزمن الحقيقي (WebSocket / IM Attachments)**، و**خريطة صفحات H5 وجسر `JavascriptInterface`** بالإضافة إلى توليد نواة خادم حقيقي جاهز في `05-real-backend-starter/`.

- **إجمالي المسارات ونقاط الاتصال المكتشفة**: 581 (بما فيها دوال `UriProvider` و`Retrofit` و`WS`)
- **نطاقات الخادم الأساسية (Server Hosts)**: 14
- **نماذج البيانات المستخرجة (`DTOs / Beans / JSONObject`)**: 561
- **كلاسات أحداث السوكيت والزمن الحقيقي**: 143 | **جداول `switch` المستعادة من البايت-كود**: 141
- **روابط وصفحات H5 / دوال JSBridge**: 9 رابط H5 · 95 دالة جسر (`WebView`)

---

## 1. خوادم التطبيق الأساسية والنطاقات المكتشفة (Base Servers & Hosts)
- **`HULE_SERVER_URL`** = `https://game-res.ligoliveapp.com`
- **`JAVA_WEB_CDN_URL`** = `https://cdnligo.vchat-onlie.com`
- **`JAVA_WEB_URL`** = `https://ligo.vchat-onlie.com`
- **`LODO_SERVER_URL`** = `https://d2vu5cbnzmqthq.cloudfront.net/games`
- **`DEFAULT_FLAG_URL`** = `https://pic.vchat-onlie.com/country/flag/ic_pakistan.png`
- **`ACCESS_URL`** = `https://picwooyalive.vchat-onlie.com`
- **`rechargeCampaignUrl`** = `https://pic.vchat-onlie.com/build_v/index.html#/longRecharge?entryType=1`

- **النطاقات غير التابعة للـ SDKs (14)**: `beta.games.shijianline.cn`, `beta.ligo.wooyavip.com`, `cdnligo.vchat-onlie.com`, `d2vu5cbnzmqthq.cloudfront.net`, `game-res.ligoliveapp.com`, `game-res.vchat-onlie.com`, `ligo.im.vchat-onlie.com`, `ligo.im.wooyavip.com`, `ligo.res.wooyavip.com`, `ligo.vchat-onlie.com`, `pic.vchat-onlie.com`, `picwooyalive.vchat-onlie.com`, `wooya-9fe6a.firebaseio.com`, `www.youtube.com`
- **ترويسات الأمان والتوقيع (`Headers / Auth / Sign`)**: `encrypt (CocosResManager$unzipCocosZipFile$1)`, `token (a)`, `ticket (AppGlobalVariable)`, `sign (UriProvider)`, `ticket (UriProvider)`, `token (UriProvider)`, `ticket (AuthCoreImpl)`, `Ticket (AuthCoreImpl)`, `token (FirebaseAuthManager)`, `sign (FirebaseAuthManager)`, `timestamp (IMChatRoomMember)`, `token (BaseUrl)`, `signature (ActivityExtKt$observeUiState$1)`, `signature (FragmentExtKt)`, `sign (FamilyTaskInfo)`, `ticket (FileStorageCoreImpl)`, `Token (FileStorageCoreImpl)`, `token (FileStorageCoreImpl)`, `timestamp (MemberExitActionStrategy)`, `timestamp (MemberInActionStrategy)`, `ticket (QueueChangedActionStrategy)`, `timestamp (AvRoomDataManager)`, `ticket (IMNetEaseManager)`, `ticket (ReUsedWebSocketManager$imLogin$imPreloadCallback$1)`, `ticket (ReUsedWebSocketManager)`

---

## 2. كامل مسارات الـ APIs مقسمة حسب النظام (581)
### 2) Voice/Audio Room, Mic & PK (118)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/invite/agree` | `UriProvider.agreeAudioPk()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/handle/retain` | `UriProvider.agreeKeepAudioPk()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/connectMic/agree` | `UriProvider.agreeMicroApply()` |
| `POST` | `https://ligo.vchat-onlie.com/room/connectMic/apply` | `UriProvider.applyLianMicro() -> VideoRoomDetailPresenter` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/audio/delAudio` | `UriProvider.audioDelete()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/invite/agency/list` | `UriProvider.audioPkAgencyList()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/cancel` | `UriProvider.audioPkCancel()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/finish` | `UriProvider.audioPkFinish()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/invite/follow/list` | `UriProvider.audioPkFollowList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/history` | `UriProvider.audioPkHistory()` |
| `HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/invite/retain` | `UriProvider.audioPkKeep()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/invite/recommend/list` | `UriProvider.audioPkRecommend()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/start` | `UriProvider.audioPkStart()` |
| `HTTP` | `https://ligo.vchat-onlie.com/audio/replace` | `UriProvider.audioReplace()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/invite/search` | `UriProvider.audioRoomPkInviteSearch()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/senders/rank` | `UriProvider.audioRoomPkSendersList()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/audio/upload` | `UriProvider.audioUpload()` |
| `HTTP` | `https://ligo.vchat-onlie.com/dynamic/manage/limit` | `UriProvider.banDynamic()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/voice/pk/invite/cancel` | `UriProvider.cancelInviteRoomPk()` |
| `POST` | `https://ligo.vchat-onlie.com/room/connectMic/cancel` | `UriProvider.cancelLianMicroApply() -> VideoRoomDetailPresenter` |
| `HTTP` | `https://ligo.vchat-onlie.com/room/mic/change/media` | `UriProvider.changedMicroMedia()` |
| `HTTP` | `https://ligo.vchat-onlie.com/club/changeViewDynamic` | `UriProvider.clubChangeViewDynamic()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/dynamic/manage/delByClub` | `UriProvider.clubDeleteDynamic()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getSelfDynamic` | `UriProvider.clubSelfDynamic()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/dynamic/delete` | `UriProvider.deleteDynamic()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/dynamic/comment/del` | `UriProvider.deleteDynamicComment()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/check/pics` | `UriProvider.dynamicCheckPics()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/check/video` | `UriProvider.dynamicCheckVideos()` |
| `HTTP` | `https://ligo.vchat-onlie.com/dynamic/message/clear` | `UriProvider.dynamicCleanNotify()` |
| `HTTP` | `https://ligo.vchat-onlie.com/dynamic/comment/comment` | `UriProvider.dynamicCommentComment()` |
| `HTTP` | `https://ligo.vchat-onlie.com/dynamic/comment/dynamic` | `UriProvider.dynamicCommentDynamic()` |
| `HTTP` | `https://ligo.vchat-onlie.com/dynamic/comment/page` | `UriProvider.dynamicCommentPage()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/detail` | `UriProvider.dynamicDetail()` |
| `HTTP` | `https://ligo.vchat-onlie.com/dynamic/first/chat` | `UriProvider.dynamicFirstChat()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/level/dynamic/get` | `UriProvider.dynamicLevelInfo()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/list` | `UriProvider.dynamicList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/list/del` | `UriProvider.dynamicListDel()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/list/relevant` | `UriProvider.dynamicListRelevant()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/list/target` | `UriProvider.dynamicListTarget()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/list/topic/recently` | `UriProvider.dynamicListTopicRecently()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/topHot/getDiscussCount` | `UriProvider.dynamicListTopicRecentlySize()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/message/list` | `UriProvider.dynamicNotifyList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/dynamic/publish` | `UriProvider.dynamicPublish()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/topHotList` | `UriProvider.dynamicTopHotList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/topicInfo` | `UriProvider.dynamicTopicInfo()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/video/list` | `UriProvider.dynamicVideoList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/stat/user/voice/rank` | `UriProvider.getAudioRoomContributeList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/first/pic` | `UriProvider.getDynamicFirstPic()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/list/gift/record` | `UriProvider.getDynamicGiftUserList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/dynamic/list/liker` | `UriProvider.getDynamicLikeUserList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/home/pk/list` | `UriProvider.getHomePkList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/pk/invite/agency/list` | `UriProvider.getInviteAgencyList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/pk/invite/follow/list` | `UriProvider.getInviteFollowList()` |
| `GET` | `https://ligo.vchat-onlie.com/room/connectMic/getMyMicStatus` | `UriProvider.getLianMicroStatus() -> VideoRoomDetailPresenter (DTO: RoomMicroApplyInfo)` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/connectMic/list` | `UriProvider.getMicApplyList()` |

### 3) Live Rooms & Moderation (109)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `https://ligo.vchat-onlie.com/imroom/v1/markChatRoomBlackList` | `UriProvider.addRoomBlackList() -> IMNetEaseManager` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/anchor/mission/get/missionIcon` | `UriProvider.anchorMissionGetMissionIcon()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/bg/purchase` | `UriProvider.buyRoomBg()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/mode/purchase` | `UriProvider.buyRoomMode()` |
| `HTTP` | `https://ligo.vchat-onlie.com/room/honor/throne/changeHonorThrone` | `UriProvider.changeRoomHonorThrone()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/attention/checkAttentions` | `UriProvider.checkAttention()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/black/report` | `UriProvider.checkLiveWarnState()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/lucky/bag/create` | `UriProvider.createRoomLuckyBag()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/room/attention/delAttentions` | `UriProvider.deleteAttention()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/wish/target/config/remove` | `UriProvider.deleteRoomWishGiftTarget()` |
| `HTTP` | `https://ligo.vchat-onlie.com/room/rocket/draw` | `UriProvider.dutyRocketBlast()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/explore/getLikedAnchor` | `UriProvider.exploreGetLikedAnchor()` |
| `HTTP` | `https://ligo.vchat-onlie.com/explore/recommendedAnchor` | `UriProvider.exploreRecommendedAnchor()` |
| `HTTP` | `https://ligo.vchat-onlie.com/fee/room/change/status` | `UriProvider.feeRoomChangeStatus()` |
| `HTTP` | `https://ligo.vchat-onlie.com/fee/room/enter/record` | `UriProvider.feeRoomEnterRecord()` |
| `HTTP` | `https://ligo.vchat-onlie.com/fee/room/gifts` | `UriProvider.feeRoomGifts()` |
| `HTTP` | `https://ligo.vchat-onlie.com/fee/room/have/record` | `UriProvider.feeRoomHaveRecord()` |
| `POST` | `https://ligo.vchat-onlie.com/imroom/v1/fetchChatRoomMuteList` | `UriProvider.fetchChatRoomMuteList() -> IMNetEaseManager` |
| `POST` | `https://ligo.vchat-onlie.com/imroom/v1/fetchRoomBlackList` | `UriProvider.fetchRoomBlackList() -> RoomBaseModel (DTO: RoomCardEditInfoBean)` |
| `HTTP` | `https://ligo.vchat-onlie.com/imroom/v1/fetchRoomManagers` | `UriProvider.fetchRoomManagers()` |
| `POST` | `https://ligo.vchat-onlie.com/imroom/v1/fetchRoomMembers` | `UriProvider.fetchRoomMembers() -> RoomBaseModel` |
| `HTTP` | `https://ligo.vchat-onlie.com/imroom/v1/fetchRoomMembersWithVip` | `UriProvider.fetchRoomMembersWithVip()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/imroom/v1/barrage/send` | `UriProvider.getBarrageSend()` |
| `GET` | `https://ligo.vchat-onlie.com/room/getClosedInfo` | `UriProvider.getClosedInfo() -> RoomFinishFragment` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/cp/room/config` | `UriProvider.getCpConfig()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/bg/custom/information` | `UriProvider.getCustomInfo()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/enter/fail/report` | `UriProvider.getEnterRoomFailReport()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/beauty/sticker/getBeautySetting` | `UriProvider.getFaceConfig()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/mode/blessedInfo` | `UriProvider.getFreeWish()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/home/room/tag/list` | `UriProvider.getHomeRoomTagList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/laborUnion/center/anchor/info` | `UriProvider.getLaborCenterInfo()` |
| `POST` | `https://ligo.vchat-onlie.com/room/endLive` | `UriProvider.getLiveRoomFinish() -> VideoRoomMasterFinishedActivity` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/im/room/sendText` | `UriProvider.getMessageSend()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/attention/v3/getRoomAttentionByUid` | `UriProvider.getRoomAttentionById()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/bg/list` | `UriProvider.getRoomBackList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/beauty/sticker/list` | `UriProvider.getRoomBeautyStickerList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/queryIllegal` | `UriProvider.getRoomIllegal()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/lucky/bag/detail` | `UriProvider.getRoomLuckyDetailList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/userroom/get` | `UriProvider.getUserRoomInfo()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/video/channel/list` | `UriProvider.getVideoChannel()` |
| `HTTP` | `https://ligo.vchat-onlie.com/room/lucky/bag/grab` | `UriProvider.grabRoomLuckyBag()` |
| `HTTP` | `https://ligo.vchat-onlie.com/im/room/enterRoom` | `UriProvider.imRoomEnterRoom()` |
| `HTTP` | `https://ligo.vchat-onlie.com/im/room/exitRoom` | `UriProvider.imRoomExitRoom()` |
| `HTTP` | `https://ligo.vchat-onlie.com/im/room/pollQueue` | `UriProvider.imRoomPollQueue()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/im/room/sendMessage` | `UriProvider.imRoomSendMessage()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/im/room/updateQueue` | `UriProvider.imRoomUpdateQueue()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/room/lucky/bag/get` | `UriProvider.initRoomLuckyBag()` |
| `POST` | `https://ligo.vchat-onlie.com/imroom/v1/kickMember` | `UriProvider.kickMember() -> IMNetEaseManager` |
| `POST` | `https://ligo.vchat-onlie.com/imroom/v1/markChatRoomManager` | `UriProvider.markChatRoomManager() -> IMNetEaseManager` |
| `POST` | `https://ligo.vchat-onlie.com/imroom/v1/markChatRoomMute` | `UriProvider.markChatRoomMute() -> IMNetEaseManager` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/multiple/room/senders/rank` | `UriProvider.multiContributeList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/room/userRole` | `UriProvider.myRoomState()` |
| `HTTP` | `https://ligo.vchat-onlie.com/official/app/blockAnchor` | `UriProvider.officialBlockAnchor()` |
| `HTTP` | `https://ligo.vchat-onlie.com/official/app/kickAnchor` | `UriProvider.officialKickAnchor()` |
| `HTTP` | `https://ligo.vchat-onlie.com/room/attention/attentions` | `UriProvider.roomAttention()` |

### General / Other (69)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `https://ligo.vchat-onlie.com/photo/upload` | `UriProvider.addPhoto() -> UserCoreImpl` |
| `HTTP` | `https://ligo.vchat-onlie.com/external/admin/resetRoom` | `UriProvider.adminResetRoom()` |
| `HTTP` | `https://ligo.vchat-onlie.com/external/admin/resetUser` | `UriProvider.adminResetUser()` |
| `HTTP` | `https://ligo.vchat-onlie.com/official/letter/changeRedRemind` | `UriProvider.changeOfficialLetterRedRemind()` |
| `HTTP` | `https://ligo.vchat-onlie.com/official/letter/changeShowStatus` | `UriProvider.changeOfficialLetterShowStatus()` |
| `GET` | `https://ligo.vchat-onlie.com/version/get` | `UriProvider.checkUpdata() -> VersionsCoreImpl (DTO: CheckUpdataBean)` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/version/introduction` | `UriProvider.checkUpdateHelp()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/stat/watch/history/clean` | `UriProvider.clearWatchHistoryList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/client/feceInfo` | `UriProvider.clientFaceInfo()` |
| `HTTP` | `https://ligo.vchat-onlie.com/client/game/all/config` | `UriProvider.clientGameConfig()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/client/log/query` | `UriProvider.clientLogQuery()` |
| `HTTP` | `https://ligo.vchat-onlie.com/client/resource/preDownload` | `UriProvider.clientResourcePreDownload()` |
| `HTTP` | `https://ligo.vchat-onlie.com/feedback` | `UriProvider.commitFeedback()` |
| `POST` | `https://ligo.vchat-onlie.com/photo/delPhoto` | `UriProvider.deletePhoto() -> UserCoreImpl` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/explore/gameInfo` | `UriProvider.exploreGameInfo()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/explore/info` | `UriProvider.exploreGetInfo()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/game/sud/addRobot` | `UriProvider.gameSudAddRobot()` |
| `HTTP` | `https://ligo.vchat-onlie.com/game/sud/changeIndex` | `UriProvider.gameSudChangeIndex()` |
| `HTTP` | `https://ligo.vchat-onlie.com/game/sud/changeLeader` | `UriProvider.gameSudChangeLeader()` |
| `HTTP` | `https://ligo.vchat-onlie.com/game/sud/close` | `UriProvider.gameSudClose()` |
| `HTTP` | `https://ligo.vchat-onlie.com/game/sud/end` | `UriProvider.gameSudEnd()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/game/sud/history/list` | `UriProvider.gameSudGameHistoryList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/game/sud/info` | `UriProvider.gameSudInfo()` |
| `HTTP` | `https://ligo.vchat-onlie.com/game/sud/invite` | `UriProvider.gameSudInvite()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/game/sud/invite/agree` | `UriProvider.gameSudInviteAgree()` |
| `HTTP` | `https://ligo.vchat-onlie.com/game/sud/invite/reject` | `UriProvider.gameSudInviteReject()` |
| `HTTP` | `https://ligo.vchat-onlie.com/game/sud/join` | `UriProvider.gameSudJoin()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/game/sud/playingInfo` | `UriProvider.gameSudPlayingInfo()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/game/sud/running/list` | `UriProvider.gameSudRunningList()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/game/sud/start` | `UriProvider.gameSudStart()` |
| `HTTP` | `https://ligo.vchat-onlie.com/game/sud/watch` | `UriProvider.gameSudWatch()` |
| `GET` | `https://ligo.vchat-onlie.com/banned/checkBanned` | `UriProvider.getBannedType() -> AppInfoImpl` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/billrecord/getV2` | `UriProvider.getBillsRecordV2()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/invitation/bonus/list` | `UriProvider.getBonusLists()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/client/configure` | `UriProvider.getConfigUrl()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/client/country` | `UriProvider.getCountryList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/getFeedbackOfficialRoom` | `UriProvider.getFeedbackOfficialRoom()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/barrage/getFreeBarrage` | `UriProvider.getFreeBarrages()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/client/init` | `UriProvider.getInit()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/invitation/invitation/list` | `UriProvider.getInvitationLists()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/laborUnion/center/get` | `UriProvider.getLaborUnionCount()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/official/letter/getOfficialLetter` | `UriProvider.getOfficialLetter()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/official/letter/getOfficialLetterAchievement` | `UriProvider.getOfficialLetterAchievement()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/client/resource/all` | `UriProvider.getResourceAll()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/getRoomOline` | `UriProvider.getRoomOline()` |
| `GET` | `https://ligo.vchat-onlie.com/sensitiveWord/regex` | `UriProvider.getSensitiveWord() -> VersionsCoreImpl` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/stat/watch/history/get` | `UriProvider.getWatchHistoryList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/home/mascot/info` | `UriProvider.homeMascotInfo()` |
| `HTTP` | `https://ligo.vchat-onlie.com/client/test/err` | `UriProvider.httpTest()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/invitation/check/code` | `UriProvider.invitationCheckCode()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/modularization/game/list` | `UriProvider.modularGames()` |
| `HTTP` | `https://ligo.vchat-onlie.com/official/app/block` | `UriProvider.officialBlockUser()` |
| `HTTP` | `https://ligo.vchat-onlie.com/official/violationRoom` | `UriProvider.officialViolationRoom()` |
| `HTTP` | `https://ligo.vchat-onlie.com/official/app/warn` | `UriProvider.officialWarn()` |
| `HTTP` | `https://ligo.vchat-onlie.com/official/letter/receiveOfficialLetterReward` | `UriProvider.receiveOfficialLetterReward()` |

### 10) Family, Club & Moments (Dynamic) (67)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/appointmentDeputyPatriarch` | `UriProvider.appointmentDeputyPatriarch()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getInfo` | `UriProvider.clubDetail()` |
| `HTTP` | `https://ligo.vchat-onlie.com/club/exit` | `UriProvider.clubExit()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getChangeMemberList` | `UriProvider.clubGetChangeMemberList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getHotList` | `UriProvider.clubGetHotList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getJoinList` | `UriProvider.clubGetJoinList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getManagerList` | `UriProvider.clubGetManagerList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getManagerUserList` | `UriProvider.clubGetManagerUserList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getMemberList` | `UriProvider.clubGetMemberList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getRecentTop` | `UriProvider.clubGetRecentTop()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getHotTopList` | `UriProvider.clubGetTopList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/club/handleInvite` | `UriProvider.clubHandleInvite()` |
| `HTTP` | `https://ligo.vchat-onlie.com/club/join` | `UriProvider.clubJoin()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/query` | `UriProvider.clubQuery()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getRecommendList` | `UriProvider.clubRecommendList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/club/reset` | `UriProvider.clubReset()` |
| `HTTP` | `https://ligo.vchat-onlie.com/club/resignAdmin` | `UriProvider.clubResignAdmin()` |
| `HTTP` | `https://ligo.vchat-onlie.com/club/save` | `UriProvider.clubSave()` |
| `HTTP` | `https://ligo.vchat-onlie.com/club/warn` | `UriProvider.clubWarn()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/family/v2/background/del` | `UriProvider.deleteFamilyBackGround()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/family/v2/add/recent/contacts` | `UriProvider.familyAddRecentContacts()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/getAirdropByFamilyTeamId` | `UriProvider.familyAirdropList()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/family/v2/applyJoinFamilyTeam` | `UriProvider.familyApplyJoinFamilyTeam()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/family/v2/createFamilyTeam` | `UriProvider.familyCreate()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/disbandFamily` | `UriProvider.familyDisband()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/exitFamily` | `UriProvider.familyExit()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/getAirdrop` | `UriProvider.familyGetAirdrop()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/getFamilyTopMsg` | `UriProvider.familyGetTopMessageList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/invite/list` | `UriProvider.familyInviteList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/invite/process` | `UriProvider.familyInviteProcess()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/invite` | `UriProvider.familyInviteUser()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/familyMembers` | `UriProvider.familyMembers()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/familyMembersNoAdmin` | `UriProvider.familyMembersNoAdmin()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/familyMembersNoLeader` | `UriProvider.familyMembersNoLeader()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/getFamilyAdminInfo` | `UriProvider.familyMyInfo()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/official/country` | `UriProvider.familyOfficialCountry()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/official/enter` | `UriProvider.familyOfficialEnter()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/operator` | `UriProvider.familyOperator()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/power/taskInfo` | `UriProvider.familyPowerTaskInfo()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/receiveAirdrop` | `UriProvider.familyReceiveAirdrop()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/getAirdropReceiveRecords` | `UriProvider.familyReceiveAirdropList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/familyRecommend` | `UriProvider.familyRecommends()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/search` | `UriProvider.familySearch()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/family/v2/sendAirdrop` | `UriProvider.familySendAirdrop()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/doTopFamilyMsg` | `UriProvider.familySetTopMessage()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/power/sign` | `UriProvider.familySign()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/getFamilyTeamIndexInfo` | `UriProvider.familyTeamIndexInfo()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/transferPatriarch` | `UriProvider.familyTransferPatriarch()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/family/v2/cancelTopFamilyMsg` | `UriProvider.familyUnSetTopMessage()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/family/v2/updateFamilyTeam` | `UriProvider.familyUpdate()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/warningStatement` | `UriProvider.familyWarningStatement()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/home/country/videoRoom` | `UriProvider.getCountryVideoRoom()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/getFamilyTeamApplyJoinList` | `UriProvider.getFamilyApplyMembers()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/family/v2/backgrounds/get` | `UriProvider.getFamilyBackGround()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/home/v4/videoRoom` | `UriProvider.getHomeVideoRoom()` |

### 8) User Profile, Badges, Levels & Social (63)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `https://ligo.vchat-onlie.com/user/blacklist/add` | `UriProvider.addUserBlackList() -> IMNetEaseManager -> MinePresenter` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/cp/base/info` | `UriProvider.baseCoupleInfo()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/checkUserOperation` | `UriProvider.checkUserOperation()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/checkUserOperationFamily` | `UriProvider.checkUserOperationFamily()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/relation/chooseView` | `UriProvider.chooseRelation()` |
| `HTTP` | `https://ligo.vchat-onlie.com/club/black` | `UriProvider.clubBlack()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/club/getBlackList` | `UriProvider.clubBlackList()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/user/cp/del` | `UriProvider.deleteCouple()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/user/relation/delRelation` | `UriProvider.deleteRelation()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/cp/list/info` | `UriProvider.fetchMyCoupleList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/fans/following` | `UriProvider.getAllFans()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/fans/attention/friends` | `UriProvider.getAllFriend()` |
| `GET` | `https://ligo.vchat-onlie.com/user/blacklist/checkBothSides` | `UriProvider.getCheckBlacklist() -> BaseRoomDetailsFragment` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/checkUserFansAndBlack` | `UriProvider.getCheckUserFansAndBlack()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/cp/detail/info` | `UriProvider.getCpDetailInfo()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/fans/fanslist` | `UriProvider.getFansList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/medal/have/list` | `UriProvider.getHaveMedalList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/medal/achievement/details` | `UriProvider.getMedalAchievementDetail()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/medal/details` | `UriProvider.getMedalDetail()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/medal/list` | `UriProvider.getMedalList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/medal/achievement/rank` | `UriProvider.getMedalRankList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/medal/achievement/recordList` | `UriProvider.getMedalRecordList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/medal/list/wall` | `UriProvider.getMedalWallList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/stat/user/rank` | `UriProvider.getRankingList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/stat/user/ctrb/list` | `UriProvider.getRankingXCList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/relation/getDetailInfo` | `UriProvider.getRelationDetailInfo()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/blacklist/list` | `UriProvider.getUserBlacklist()` |
| `GET` | `https://ligo.vchat-onlie.com/user/v3/get` | `UriProvider.getUserInfo() -> UserCoreImpl` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/level/growth/beGet` | `UriProvider.getUserTreeInfo()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/user/relation/delChooseShow` | `UriProvider.hideRelation()` |
| `GET` | `https://ligo.vchat-onlie.com/fans/islike` | `UriProvider.isLike() -> PraiseCoreImpl` |
| `HTTP` | `https://ligo.vchat-onlie.com/medal/achievement/popUp` | `UriProvider.medalAchievementPopUp()` |
| `HTTP` | `https://ligo.vchat-onlie.com/medal/achievement/redDotNum` | `UriProvider.medalAchievementRedDotNum()` |
| `HTTP` | `https://ligo.vchat-onlie.com/medal/achievement/shutDown` | `UriProvider.medalAchievementShutDown()` |
| `POST` | `https://ligo.vchat-onlie.com/fans/like` | `UriProvider.praise() -> PraiseCoreImpl` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/relation/getAnniversaryReminderList` | `UriProvider.relationGetAnniversaryReminderList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/relation/getAnniversaryReminderSetting` | `UriProvider.relationGetAnniversaryReminderSetting()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/relation/saveAnniversaryReminderSetting` | `UriProvider.relationSaveAnniversaryReminderSetting()` |
| `POST` | `https://ligo.vchat-onlie.com/user/blacklist/del` | `UriProvider.removeUserBlacklist() -> IMNetEaseManager -> MinePresenter (DTO: List<GiftWallInfo>) -> hb` |
| `POST` | `https://ligo.vchat-onlie.com/user/report/save` | `UriProvider.reportUserUrl() -> a` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/relation/chooseShow` | `UriProvider.showRelation()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/user/update/current/language` | `UriProvider.updateCurrentLanguage()` |
| `POST` | `https://ligo.vchat-onlie.com/user/update` | `UriProvider.updateUserInfo() -> UserCoreImpl` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/annGet` | `UriProvider.userAnnGet()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/annReceive` | `UriProvider.userAnnReceive()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/msg/restrict/v1` | `UriProvider.userMsgRestrict()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/relation/getChooseShowList` | `UriProvider.userPageRelationList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/relation/completeTask` | `UriProvider.userRelationCompleteTask()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/relation/getRelationList` | `UriProvider.userRelationList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/relation/receiveTaskReward` | `UriProvider.userRelationReceiveTaskReward()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/relation/searchBindingList` | `UriProvider.userRelationSearchList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/sign/doSign` | `UriProvider.userSignDoSign()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/sign/panels/get` | `UriProvider.userSignPanelsGet()` |
| `GET` | `/fans/fanslist` | `ServerApi.getFansList() : Object` |
| `GET` | `/fans/following` | `ServerApi.getFollowersList() : Object` |

### 1) Auth, Account & Security (34)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `HTTP` | `https://ligo.vchat-onlie.com/acc/online` | `UriProvider.accOnline()` |
| `HTTP` | `https://ligo.vchat-onlie.com/acc/appealUnBlock` | `UriProvider.acceptAppealUnBlock()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/user/applyBidingPhone` | `UriProvider.applyBindPhone()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/user/phone/auth/replace` | `UriProvider.binderPhoneByFirebaseAuth()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/user/replace` | `UriProvider.binderPhoneByNetEaseAuth()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/confirm` | `UriProvider.checkPhoneByNetEaseAuth()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/checkPwd` | `UriProvider.checkPwd()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/v2/checkPwd` | `UriProvider.checkPwdV2()` |
| `HTTP` | `https://ligo.vchat-onlie.com/acc/sms/filter` | `UriProvider.filterSmsState()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/game/sud/login` | `UriProvider.gameSudLogin()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/acc/logout` | `UriProvider.getAccLogoutUrl()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/acc/phone/auth/login` | `UriProvider.getAccPhoneLoginByDebugTestAuth()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/acc/auth/check/login` | `UriProvider.getAccPhoneLoginByFirebaseAuth()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/acc/phone/login` | `UriProvider.getAccPhoneLoginUrl()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/oauth/ticket` | `UriProvider.getAuthTicket()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/acc/fb/list` | `UriProvider.getFacebookBindList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/setting/v1/get` | `UriProvider.getFocusMsgSwitch()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/oauth/token` | `UriProvider.getLoginResourceUrl()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/getQNToken` | `UriProvider.getQiNiuRequestToken()` |
| `POST` | `https://ligo.vchat-onlie.com/room/mic/lockpos` | `UriProvider.getlockMicroPhone() -> BaseRoomDetailPresenter` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/user/isBindPhone` | `UriProvider.isPhones()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/acc/auth/pwd/reset` | `UriProvider.modifyPwdByFirebaseAuth()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/acc/pwd/reset` | `UriProvider.modifyPwdByNetEaseAuth()` |
| `POST` | `https://ligo.vchat-onlie.com/room/mic/lockmic` | `UriProvider.operateMicroPhone() -> BaseRoomDetailPresenter` |
| `HTTP` | `https://ligo.vchat-onlie.com/agora/refreshAgoraKey` | `UriProvider.roomShenWangToken()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/setting/v1/save` | `UriProvider.saveFocusMsgSwitch()` |
| `HTTP` | `https://ligo.vchat-onlie.com/share/fetch/token` | `UriProvider.shareFetchToken()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/acc/third/login` | `UriProvider.thirdLogin()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/getPhoneBindingApplyRecord` | `UriProvider.userGetPhoneBindingApplyRecord()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/phone/auth/setPwd` | `UriProvider.userSetPwdByFirebaseAuth()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/v2/setPwd` | `UriProvider.userSetPwdByNetEaseAuth()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/user/smsState/upload` | `UriProvider.userSmsStateUpload()` |
| `GET` | `/acc/sms` | `ServerApi.getAuthLoginSmsCode() : hxb<ServiceResult<Object>>` |
| `POST` | `/user/turingShield` | `ServerApi.getTuringShield() : hxb<ServiceResult<Object>>` |

### 6) Gifts, Backpack & SVGA (28)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/giftCar/list` | `UriProvider.carList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/giftCar/use` | `UriProvider.changeCarState()` |
| `HTTP` | `https://ligo.vchat-onlie.com/family/v2/thankGift` | `UriProvider.familyThankGift()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/family/v2/updateFamilyGiftMsg` | `UriProvider.familyUpdateFamilyGiftMsg()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/gift/getGamePopConfig` | `UriProvider.gameGetGamePopConfig()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/gift/bar/actInlet` | `UriProvider.getGiftBarAct()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/gift/listV3` | `UriProvider.getGiftList()` |
| `GET` | `https://ligo.vchat-onlie.com/user/get/newUserGiftCart` | `UriProvider.getNewUserWelfare() -> MsgViewHolderNewUserWelfare` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/gift/listMystic` | `UriProvider.getPackageGiftList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/giftPurse/ruleDescription` | `UriProvider.getPlantBeanRuleList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/giftPurse/v1/getDrawConf` | `UriProvider.getPoundCfg()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/activity/query` | `UriProvider.getRedBagDialogType()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/relation/getRelationGiftByRelationType` | `UriProvider.getRelationBindGift()` |
| `HTTP` | `https://ligo.vchat-onlie.com/giftCar/give` | `UriProvider.giftCarGive()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/gift/getWishList` | `UriProvider.giftGetWishList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/headwear/give` | `UriProvider.giftHeadWearGive()` |
| `HTTP` | `https://ligo.vchat-onlie.com/gift/showWish` | `UriProvider.giftShowWish()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/giftwall/get` | `UriProvider.giftWall()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/giftwall/rank` | `UriProvider.namingGiftRank()` |
| `HTTP` | `https://ligo.vchat-onlie.com/giftwall/hide` | `UriProvider.postGiftWallHide()` |
| `HTTP` | `https://ligo.vchat-onlie.com/giftCar/purse` | `UriProvider.purseCar()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/customGift/save` | `UriProvider.saveCustomGift()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/gift/sendGiftToFamily` | `UriProvider.sendGiftToFamily()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/gift/sendV4` | `UriProvider.sendGiftV4()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/gift/sendTeamPkGiftToAll` | `UriProvider.sendTeamPkGiftV4()` |
| `HTTP` | `https://ligo.vchat-onlie.com/gift/signWish` | `UriProvider.signGiftWish()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/customGift` | `UriProvider.userCustomGift()` |
| `GET` | `/gift/namingList` | `ServerApi.giftNamingInfo() : hxb<ServiceResult<List<GiftInfo>>>` |

### 7) Store (Frames, Entrances & Themes) (25)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `HTTP` | `https://ligo.vchat-onlie.com/headwear/use` | `UriProvider.changeHeadWearState()` |
| `HTTP` | `https://ligo.vchat-onlie.com/chatPic/user/using` | `UriProvider.chatBg()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/chatPic/list` | `UriProvider.chatBgList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/chatPic/use` | `UriProvider.chatBgUse()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/dress/userHaveDress` | `UriProvider.getCustomBarrages()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/client/getGameEntranceLimit` | `UriProvider.getGameEntranceLimit()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/medal/list/wear/v2` | `UriProvider.getMedalListV2()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/client/theme/config` | `UriProvider.getThemeConfigUrl()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/medal/list/wear` | `UriProvider.getWearMedals()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/headwear/list` | `UriProvider.headWearList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/invitation/invite/card/pop` | `UriProvider.invitationInviteCardPop()` |
| `HTTP` | `https://ligo.vchat-onlie.com/invitation/one/click/wearing` | `UriProvider.invitationOneClickWearing()` |
| `HTTP` | `https://ligo.vchat-onlie.com/headwear/purse` | `UriProvider.purseHeadWear()` |
| `HTTP` | `https://ligo.vchat-onlie.com/medal/wear/v2` | `UriProvider.requestMedalWear()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/cp/card/switch` | `UriProvider.switchCpShow()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/theme/skin/buyTheme` | `UriProvider.themeSkinBuyTheme()` |
| `HTTP` | `https://ligo.vchat-onlie.com/theme/skin/items` | `UriProvider.themeSkinItems()` |
| `HTTP` | `https://ligo.vchat-onlie.com/theme/skin/userHaveTheme` | `UriProvider.themeSkinUserHaveTheme()` |
| `HTTP` | `https://ligo.vchat-onlie.com/theme/skin/using` | `UriProvider.themeSkinUsing()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/dress/usedDress` | `UriProvider.useDress()` |
| `HTTP` | `https://ligo.vchat-onlie.com/theme/skin/usedTheme` | `UriProvider.usedTheme()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/dress/dressTabConfig` | `UriProvider.userDressDressTabConfig()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/dress/items` | `UriProvider.userDressItems()` |
| `HTTP` | `https://ligo.vchat-onlie.com/user/dress/showBar` | `UriProvider.userDressShowBar()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/user/dress/buyDress` | `UriProvider.userMyDress()` |

### 11) Rankings, Events & H5 Pages (23)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/allrank/hotRecommend` | `UriProvider.allRankHotRecommend()` |
| `HTTP` | `https://ligo.vchat-onlie.com/banner/activity/popup` | `UriProvider.bannerActivityPopup()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/banner/list` | `UriProvider.bannerList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/banner/reduceBannerRedRemind` | `UriProvider.bannerReduceBannerRedRemind()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/explore/getFullBanner` | `UriProvider.exploreGetFullBanner()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/explore/getMineBanner` | `UriProvider.exploreGetMineBanner()` |
| `HTTP` | `https://ligo.vchat-onlie.com/findActivity/config` | `UriProvider.findActivityConfig()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/findActivity/createOrUpdate` | `UriProvider.findActivityCreateOrUpdate()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/findActivity/detail` | `UriProvider.findActivityDetail()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/findActivity/list` | `UriProvider.findActivityList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/findActivity/pitchInUsers` | `UriProvider.findActivityPitchInUsers()` |
| `HTTP` | `https://ligo.vchat-onlie.com/findActivity/subscribe` | `UriProvider.findActivitySubscribe()` |
| `HTTP` | `https://ligo.vchat-onlie.com/findActivity/subscribeUsers` | `UriProvider.findActivitySubscribeUsers()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/game/sud/rank/list` | `UriProvider.gameSudGameRankList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/mm/luckdraw/index.html` | `UriProvider.getLotteryActivityPage()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/home/getRank` | `UriProvider.getRank()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/allrank/region/list` | `UriProvider.getRankAreaList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/allrank/geth5` | `UriProvider.getRankList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/hour/rank/listHourRank` | `UriProvider.hourRankList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/hour/rank/listRecommendedRoom` | `UriProvider.hourRankListRecommendedRoom()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/allrank/search/rank` | `UriProvider.searchRank()` |
| `GET` | `/banner/list` | `ServerApi.bannerList() : hxb<ServiceResult<List<BannerInfo>>>` |
| `GET` | `/allrank/geth5` | `ServerApi.getRankList() : Object` |

### 5) Bombs, LuckyBoxes & Games (21)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `HTTP` | `https://ligo.vchat-onlie.com/crystal/eden/rocket/carouse` | `UriProvider.bombCarouse()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/crystal/eden/rocketCrystalInfo` | `UriProvider.bombCrystalInfo()` |
| `HTTP` | `https://ligo.vchat-onlie.com/crystal/eden/mark` | `UriProvider.bombMark()` |
| `HTTP` | `https://ligo.vchat-onlie.com/crystal/eden/rocketRecord` | `UriProvider.bombRecord()` |
| `HTTP` | `https://ligo.vchat-onlie.com/crystal/eden/drawRecord` | `UriProvider.crystalDrawRecord()` |
| `HTTP` | `https://ligo.vchat-onlie.com/crystal/eden` | `UriProvider.crystalEden()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/crystal/eden/markRank` | `UriProvider.crystalMarkRank()` |
| `HTTP` | `https://ligo.vchat-onlie.com/crystal/eden/draw` | `UriProvider.crystalPlay()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/billrecord/blindbox/giftList` | `UriProvider.getBlindBoxGiftList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/billrecord/blindbox/getNewestDrawRecord` | `UriProvider.getBlindBoxNewestDrawRecord()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/billrecord/blindbox/getRank` | `UriProvider.getBlindBoxRank()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/billrecord/blindbox/userRecord` | `UriProvider.getBlindBoxRecord()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/newcomer/box/get` | `UriProvider.getNewUserPackList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/giftPurse/v2/freeDrawTimes` | `UriProvider.getPoundEggFreeTimes()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/giftPurse/getRank` | `UriProvider.getPoundEggRank()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/giftPurse/record` | `UriProvider.getPoundEggRewordRecord()` |
| `GET` | `https://ligo.vchat-onlie.com/user/giftPurse/drawGiftList` | `UriProvider.getPoundEggRewords() -> PlantRewardListPresenter` |
| `POST` | `https://ligo.vchat-onlie.com/usershare/save` | `UriProvider.getShareRedPacket() -> ShareCoreImpl (DTO: ShareRedBagInfo)` |
| `POST` | `https://ligo.vchat-onlie.com/user/giftPurse/v2/draw` | `UriProvider.poundEgg() -> PlantBeanPresenter` |
| `POST` | `https://ligo.vchat-onlie.com/user/giftPurse/v2/doFreeDraw` | `UriProvider.poundEggFree() -> PlantBeanPresenter` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/user/newcomer/box/use` | `UriProvider.useNewUserPackList()` |

### 9) Wallet, Recharge & Agency (18)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `HTTP` | `https://ligo.vchat-onlie.com/charge/agent/banner` | `UriProvider.chargeAgentBanner()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/charge/agent/users/list` | `UriProvider.chargeAgentUserList()` |
| `HTTP` | `https://ligo.vchat-onlie.com/charge/popo/ban/today/game/pop` | `UriProvider.chargePopBanTodayGamePop()` |
| `HTTP` | `https://ligo.vchat-onlie.com/charge/popo/isFirstCharge` | `UriProvider.chargePopNewUser()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/charge/popo/upload/unPay` | `UriProvider.chargePopUploadUnPay()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/google/check/order` | `UriProvider.checkOrder()` |
| `POST/HTTP` | `https://ligo.vchat-onlie.com/game/sud/createOrder` | `UriProvider.gameSudCreateOrder()` |
| `HTTP` | `https://ligo.vchat-onlie.com/google/generate/order` | `UriProvider.generateOrder()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/chargeprod/list` | `UriProvider.getChargeList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/chargeLoop/loopList` | `UriProvider.getChargeUserList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/invitation/my/list` | `UriProvider.getRechargeShareInfo()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/mcoin/v1/getCheckInMissions` | `UriProvider.getSignInMissions()` |
| `GET` | `https://ligo.vchat-onlie.com/purse/query` | `UriProvider.getWalletInfos() -> PayCoreImpl (DTO: WalletInfo)` |
| `HTTP` | `https://ligo.vchat-onlie.com/google/order/status` | `UriProvider.googleOrderStatus()` |
| `HTTP` | `https://ligo.vchat-onlie.com/laborUnion/center/join` | `UriProvider.joinAgency()` |
| `HTTP` | `https://ligo.vchat-onlie.com/mcoin/v1/gainDailyMcoin` | `UriProvider.postSignInMission()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/huawei/confirm` | `UriProvider.uploadHuaWeiOrderInfo()` |
| `GET/HTTP` | `https://cdnligo.vchat-onlie.com/build_v/index.html#/rankReward?isAgent=` | `BaseUrl.buildRankListRule()` |

### 4) VIP & Noble System (4)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `HTTP` | `https://ligo.vchat-onlie.com/vip/give` | `UriProvider.vipGive()` |
| `HTTP` | `https://ligo.vchat-onlie.com/vip/give/receive` | `UriProvider.vipGiveReceive()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/vip/prod/list` | `UriProvider.vipProdList()` |
| `GET/HTTP` | `https://ligo.vchat-onlie.com/search/vip/giveRecord` | `UriProvider.vipSendRecordList()` |

### Real-Time Socket / IM (2)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `WS` | `wss://ligo.im.vchat-onlie.com/` | `SocketAddress` |
| `WS` | `wss://ligo.im.wooyavip.com/` | `SocketAddress` |

---

## 3. أحداث الزمن الحقيقي والغرف (WebSocket / IM Attachments & Switch Dispatchers)
| الكلاس / الحدث | الدور في الخلفية | الحقول / المعرفات |
| --- | --- | --- |
| `MsgAttachment` | IM / Socket Payload | - |
| `BlindBoxGiftAttachment` | Gift / Barrage Broadcast | avatar: String, blindBoxGiftNum: int, blindBoxGiftPic: String, giftId: int, giftNum: int |
| `AudioRoomPKMsgAttachment` | Room PK Battle Sync | erbanNo: long, roomId: long, roomType: int, roomUid: long |
| `BlindBoxFullBannerAttachment` | Bomb / RedPacket / LuckyBox | avatar: String, erbanNo: long, giftId: int, giftName: String, giftNum: int |
| `BurstGiftAttachment` | Gift / Barrage Broadcast | avatar: String, giftId: int, giftName: String, giftNum: int, giftType: int |
| `CustomFullServiceAttachment` | IM / Socket Payload | uid: String, url: String |
| `FaceAttachment` | IM / Socket Payload | faceReceiveInfos: List<FaceReceiveInfo>, uid: long |
| `GameFullBannerAttachment` | IM / Socket Payload | avatar: String, count: int, erbanNo: Long, gameType: int, giftName: String |
| `GiftAttachment` | Gift / Barrage Broadcast | giftReceiveInfo: GiftReceiveInfo |
| `IMCustomAttachment` | IM / Socket Payload | CUSTOM_AUDIO_ROOM_PK_FIRST: int, CUSTOM_HTML_FIRST: int, CUSTOM_HTML_SECOND_PUB_OFF: int, CUSTOM_HTML_SECOND_PUB_ON: int, CUSTOM_MSG_BEAN_FULL_BANNER_FIRST: int |
| `InputFaceAttachment` | IM / Socket Payload | - |
| `InputImageAttachment` | IM / Socket Payload | - |
| `LotteryBoxAttachment` | IM / Socket Payload | count: int, giftName: String, giftNum: int, goldPrice: int, isFull: boolean |
| `LotteryBoxFullBannerAttachment` | IM / Socket Payload | avatar: String, count: int, erbanNo: Long, giftName: String, giftNum: int |
| `LuckyGiftAttachment` | Gift / Barrage Broadcast | PROPORTION_1000: int, PROPORTION_20: int, PROPORTION_500: int, avatar: String, giftId: int |
| `LuckyRainAttachment` | IM / Socket Payload | dropSeconds: int, level: int, readySeconds: int |
| `MicInListAttachment` | Mic Seat Queue & Lock/Mute | params: String |
| `RoomCoupleUpMicroAttachment` | Mic Seat Queue & Lock/Mute | cpGradle: int, cpGradles: List<Integer>, ownerAvatar: String, ownerNick: String, ownerUid: String |
| `RoomHtmlTextAttachment` | Room Join / Exit / Settings | html: String |
| `RoomMatchAttachment` | Room Join / Exit / Settings | isShowd: boolean, nick: String, uid: long |
| `RoomQueueMsgAttachment` | Mic Seat Queue & Lock/Mute | invite_uid: String, micPosition: int, roomAdmin: boolean, roomQueueInfo: RoomQueueInfo, uid: String |
| `RoomRuleAttachment` | Room Join / Exit / Settings | rule: String |
| `RoomTipAttachment` | Room Join / Exit / Settings | nick: String, targetNick: String, targetUid: long, uid: long |
| `ShotGameFullBannerAttachment` | IM / Socket Payload | avatar: String, count: int, erbanNo: Long, giftName: String, giftNum: int |
| `TipMsgGoAttentionAttachment` | IM / Socket Payload | isAttention: boolean, stayTime: int, uid: long |
| `AgencyInviteAttachment` | IM / Socket Payload | laborUnionAvatar: String, laborUnionId: long, laborUnionName: String, presidentUid: long |
| `AirdropTeamTipAttachment` | IM / Socket Payload | dataBean: FamilyAirdropBean |
| `ClubManagerInviteAttachment$Companion` | IM / Socket Payload | - |
| `ClubManagerInviteAttachment` | IM / Socket Payload | Companion: Companion, LOCAL_STATE_KEY: String, data: NimDynamicClubBean |
| `ClubManagerInviteStateAttachment` | IM / Socket Payload | clubBean: NimDynamicClubBean, messageId: String, status: int |
| `ClubNotifyMsgAttachment` | IM / Socket Payload | clubBean: NimDynamicClubNotifyBean |
| `ClubShareMsgAttachment$Companion` | IM / Socket Payload | - |
| `ClubShareMsgAttachment` | IM / Socket Payload | Companion: Companion, LOCAL_STATE_KEY: String, clubBean: DynamicClubBean |
| `ContentJumpAttachment` | IM / Socket Payload | jsonData: Json |
| `CustomAttachment` | IM / Socket Payload | CUSTOM_MSG_FIRST_CB_GIFT_TIP: int, CUSTOM_MSG_FIRST_LETTER: int, CUSTOM_MSG_FIRST_TYPE_ACTIVITY_INVITE_FIRST: int, CUSTOM_MSG_FIRST_TYPE_ACTIVITY_INVITE_SECOND: int, CUSTOM_MSG_FIRST_TYPE_ACTIVITY_SUB_NOTIFY_FIRST: int |
| `DynamicShareImAttachment` | Mic Seat Queue & Lock/Mute | dynamicData: DynamicDetailBean, nick: String |
| `DynamicTopicShareImAttachment` | Mic Seat Queue & Lock/Mute | dynamicData: DynamicRecentTopicBean, nick: String |
| `FamilyBanAttachment` | IM / Socket Payload | desc: String, picUrl: String |
| `FamilyCommentTipAttachment` | IM / Socket Payload | data: NimFamilyCommentTipBean |
| `FamilyMemberInvitedAttachment` | Room Join / Exit / Settings | data: NimFamilyInvitedMemberBean |
| `FamilyMemberInvitedStateAttachment` | Room Join / Exit / Settings | data: NimFamilyInvitedMemberBean |
| `FamilyRemoteTipAttachment` | IM / Socket Payload | data: NimFamilyRemoteTipBean |
| `FamilyShareMsgAttachment$Companion` | IM / Socket Payload | - |
| `FamilyShareMsgAttachment` | IM / Socket Payload | Companion: Companion, LOCAL_STATE_KEY: String, bean: BaseAttachDataBean<FamilyInfoBean> |
| `FamilyTipAttachment` | IM / Socket Payload | data: NimFamilyTipBean |
| `GiftRelationAttachment` | Gift / Barrage Broadcast | giftUrl: String, medalUrl: String, relationType: int |
| `LetterAttachment` | IM / Socket Payload | desc: String, picUrl: String, skipToAppParams: String, skipToAppType: int, title: String |
| `NewUserWelfareAttachment` | IM / Socket Payload | giftCarName: String, isGet: boolean, message: String |
| `NimFaceAttachment` | IM / Socket Payload | id: int, name: String, result: String, type: int, url: String |
| `NimGiftAttachment` | Gift / Barrage Broadcast | charmLevel: int, experLevel: int, giftRecieveInfo: GiftReceiveInfo, uid: String |

### جداول أكواد الرسائل (`switch` Cases المستعادة من `dexlib2` / الكود)
| الموزّع (`Dispatcher`) | أرقام الحالات (`case`) | المعالجات أو مفاتيح JSON |
| --- | --- | --- |
| `aia.g()` | `0, 1, 2` | - |
| `c93.g()` | `0, 1, 2, 3, 4, 5, 6, 7` | - |
| `tg.a()` | `0, 1, 2` | - |
| `tg.c()` | `0, 1, 2` | - |
| `ll.handleMessage()` | `0, 1` | RoomEvent.setEvent, AppFlowBus.postRoomEvent, RoomEvent.setExtData, AppFlowBus.postDebugRoomMsg, AvRoomDataManager.get, AvRoomDataManager.getCurrentRoomInfo, RoomInfo.getRoomId, AvRoomDataManager.isOwnerOnMic |
| `gy.a()` | `0, 1` | Hilt_MainActivity.v3, Hilt_LoginActivity.v3 |
| `qlb.c()` | `0, 1` | - |
| `qlb.execute()` | `0, 1` | - |
| `up3.execute()` | `0, 1, 2` | - |
| `zy.onCreateView()` | `-1946472170, -1455429095, -1346021293, -938935918, -937446323, -658531749, -339785223, 776382189, 799298502, 1125864064, 1413872058, 1601505219, 1666676343, 2001146706, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9` | - |
| `oo.run()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12` | - |
| `m2f.<init>()` | `4, 5, 11, 13, 14, 19, 27` | - |
| `ck.<init>()` | `3, 6, 14, 18, 19, 23, 27, 28` | - |
| `ck.i()` | `0, 1` | - |
| `ck.toString()` | `0, 14` | - |
| `ux3.c()` | `14, 15, 16` | - |
| `wqe.<init>()` | `13, 15, 19, 25, 28` | - |
| `wt6.R()` | `-1325958191, 104431, 3039496, 3052374, 3327612, 3625364, 64711720, 97526364, 109413500` | - |
| `wt6.S()` | `-2056817302, -527879800, -515992664, 155276373, 344809556, 398507100, 398795216, 399092968, 761287205` | - |
| `e08.r()` | `-1729128927, -1179774633, -1039699439, -969266188, -966353971, -665609109, -567445985, -327990090, -159812115, -92753547, 60, 61, 62, 1084, 1921, 1952, 1983, 3244, 3294, 3309, 3365, 3449, 3464, 3511` | - |
| `e08.toString()` | `16, 19` | - |
| `ic4.l()` | `-1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9` | - |
| `ja1.c()` | `0, 1` | - |
| `df6.d()` | `1, 2` | - |
| `wy4.toString()` | `3, 4, 5` | - |
| `mz5.toString()` | `5, 11` | - |
| `rs7.toString()` | `3, 4, 5, 6, 7` | - |
| `kd6.toString()` | `6, 8, 12, 19` | - |
| `t23.y()` | `1, 2, 3, 4, 5, 6, 7` | - |
| `hre.<init>()` | `6, 12` | - |

---

## 4. نماذج البيانات وجداول قاعدة البيانات المستنتجة (DTOs & DB Schema — 561)
> كل نموذج هنا يمثل عقد JSON متوقع بين التطبيق والخادم الخلفي وجدولاً مكافئاً في قاعدة البيانات.

### `ActivityItemBean` (11) Rankings, Events & H5 Pages)
- `actDesc`: `String`
- `actName`: `String`
- `actStatus`: `int`
- `avatar`: `String`
- `beginTime`: `long`
- `beingFollowed`: `int`
- `configId`: `int`
- `countdown`: `long`
- `countryPic`: `String`
- `diamond`: `int`
- `endTime`: `long`
- `erbanNo`: `long`
- `id`: `int`
- `isFollow`: `int`
- `isSubscribe`: `boolean`
- `languageStr`: `String`
- `nick`: `String`
- `official`: `int`
- `picUrl`: `String`
- `platform`: `int`
- `roomType`: `int`
- `status`: `int`
- `subscribeNum`: `int`
- `timeZone`: `int`

### `BlackListInfo` (8) User Profile, Badges, Levels & Social)
- `endRow`: `int`
- `firstPage`: `int`
- `hasNextPage`: `boolean`
- `hasPreviousPage`: `boolean`
- `isFirstPage`: `boolean`
- `isLastPage`: `boolean`
- `lastPage`: `int`
- `list`: `List<ListBean>`
- `navigateFirstPage`: `int`
- `navigateLastPage`: `int`
- `navigatePages`: `int`
- `navigatepageNums`: `List<Integer>`
- `nextPage`: `int`
- `pageNum`: `int`
- `pageSize`: `int`
- `pages`: `int`
- `prePage`: `int`
- `size`: `int`
- `startRow`: `int`
- `total`: `int`
- `avatar`: `String`
- `blackId`: `long`
- `blacklistUid`: `int`
- `createTime`: `long`

### `ComboGiftUIModel` (6) Gifts, Backpack & SVGA)
- `avatar`: `String`
- `blindBoxUrl`: `String`
- `comboCount`: `long`
- `comboFrequencyCount`: `long`
- `comboGiftItemBackgroundResources`: `int`
- `comboGiftItemNamingHeadWearResources`: `int`
- `comboId`: `String`
- `content`: `CharSequence`
- `currentNum`: `int`
- `giftAnim`: `GiftAnim`
- `giftId`: `long`
- `giftSendTime`: `long`
- `giftType`: `int`
- `giftUrl`: `String`
- `headwearUrl`: `String`
- `ignoreComboCount`: `int`
- `isApiRequest`: `boolean`
- `isBlindBoxGift`: `boolean`
- `isBlindBoxGiftJackPot`: `boolean`
- `isMulti`: `boolean`
- `isNamingGift`: `boolean`
- `lucyCoins`: `int`
- `lucyTimes`: `int`
- `nick`: `String`

### `DynamicDetailBean` (2) Voice/Audio Room, Mic & PK)
- `anchorLevePic`: `String`
- `avatar`: `String`
- `banComment`: `boolean`
- `banPublish`: `boolean`
- `club`: `DynamicClubBean`
- `clubBlackFlag`: `int`
- `clubRoleType`: `int`
- `clubTop`: `int`
- `comment`: `DynamicCommentBean`
- `country`: `String`
- `createTime`: `long`
- `dynamicLevePic`: `String`
- `erbanNo`: `long`
- `featured`: `int`
- `firstReceiveGiftInfo`: `DynamicGiftUserBean`
- `follow`: `boolean`
- `gender`: `int`
- `hotCount`: `long`
- `id`: `long`
- `inRoom`: `boolean`
- `likeCount`: `int`
- `likeEd`: `boolean`
- `linkUrl`: `String`
- `localExpend`: `boolean`

### `ExploreFullBanner` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `countryIcon`: `String`
- `createTime`: `long`
- `erbanNo`: `long`
- `gameType`: `int`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `inRoom`: `boolean`
- `nick`: `String`
- `originalInRoom`: `boolean`
- `originalRoomType`: `int`
- `originalRoomUid`: `long`
- `otherUrl`: `String`
- `picUrl`: `String`
- `proportion`: `int`
- `recordId`: `int`
- `recordType`: `int`
- `rewardType`: `int`
- `roomType`: `int`
- `roomUid`: `long`
- `targetAvatar`: `String`
- `targetCountryIcon`: `String`
- `targetErbanNo`: `long`

### `FamilyManageBean` (10) Family, Club & Moments (Dynamic))
- `avatar`: `String`
- `buttonStatus`: `int`
- `completeMemberNum`: `int`
- `country`: `String`
- `countryIcon`: `String`
- `countryName`: `String`
- `currentMemberNum`: `int`
- `deputyPatriarchs`: `List<FamilyMemberBean>`
- `erbanNo`: `long`
- `familyId`: `long`
- `familyLogo`: `String`
- `familyName`: `String`
- `familyNotice`: `String`
- `familyTeamId`: `long`
- `id`: `long`
- `patriarch`: `FamilyMemberBean`
- `powerInfo`: `FamilyInfoPowerInfoBean`
- `privateBackgrounds`: `List<FamilyPhotoBean>`
- `roleStatus`: `int`
- `status`: `int`
- `tId`: `String`
- `tid`: `String`
- `uid`: `long`
- `warningTimes`: `int`

### `GiftInfo` (6) Gifts, Backpack & SVGA)
- `blindBoxLevel`: `int`
- `blindBoxWealthLevel`: `int`
- `celebrityErbanNo`: `long`
- `celebrityNick`: `String`
- `celebrityUid`: `long`
- `cpGrade`: `int`
- `displayable`: `boolean`
- `gifFile`: `String`
- `gifUrl`: `String`
- `giftCustomName`: `String`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `giftType`: `int`
- `giftUrl`: `String`
- `goldPrice`: `int`
- `hasEffect`: `boolean`
- `hasGifPic`: `boolean`
- `hasLatest`: `boolean`
- `hasTimeLimit`: `boolean`
- `hasVggPic`: `boolean`
- `isLuckyGift`: `boolean`
- `isNobleGift`: `boolean`
- `isVideo`: `boolean`

### `GiftReceiveInfo` (6) Gifts, Backpack & SVGA)
- `avatar`: `String`
- `bigGift`: `int`
- `blessingBackList`: `List<LuckyGiftBackInfo>`
- `blindBoxBigGiftGoldPrivate`: `int`
- `blindBoxBigGiftGoldPublic`: `int`
- `blindBoxDrawGiftIdList`: `List<Integer>`
- `blindBoxDrawList`: `List<BlindBoxGiftItem>`
- `blindBoxGiftFlag`: `boolean`
- `comboCount`: `long`
- `comboFrequencyCount`: `long`
- `comboId`: `long`
- `cpStreamerGrade`: `int`
- `cyclesNumber`: `int`
- `erbanNo`: `String`
- `giftId`: `int`
- `giftInfo`: `GiftInfo`
- `giftNum`: `int`
- `giftSendTime`: `long`
- `headwearName`: `String`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `isRelatedToMe`: `boolean`
- `luckyBackList`: `List<LuckyGiftBackInfo>`
- `nameGift`: `int`

### `RankItemInfo` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `charmLevel`: `int`
- `charmLevelPic`: `String`
- `contributors`: `List<UserInfo>`
- `countryIcon`: `String`
- `distance`: `double`
- `erbanNo`: `long`
- `experLevel`: `int`
- `experLevelPic`: `String`
- `gameDrawable`: `int`
- `gameType`: `int`
- `gapAmount`: `long`
- `gender`: `int`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `inBanTime`: `boolean`
- `itemType`: `int`
- `laborUnionAvatar`: `String`
- `laborUnionId`: `int`
- `livingRoomType`: `int`
- `nick`: `String`
- `onlineNum`: `int`
- `recordTime`: `long`
- `roomOpenFlag`: `boolean`

### `RoomEvent` (11) Rankings, Events & H5 Pages)
- `IMVideoStickerBeans`: `List<IMVideoStickerBean>`
- `account`: `String`
- `account2`: `String`
- `barrageMsg`: `IMBarrageBean`
- `chatRoomMember`: `IMChatRoomMember`
- `clientType`: `String`
- `code`: `int`
- `dynamicNotifyCountBean`: `DynamicNotifyCountBean`
- `eventRoomId`: `long`
- `extData`: `Object`
- `feeRoomReceiveSum`: `int`
- `freeMicroState`: `boolean`
- `gameId`: `int`
- `giftId`: `int`
- `giftType`: `int`
- `homeRoom`: `HomeRoom`
- `imAudioRoomPropNotifyBean`: `IMAudioRoomPropNotifyBean`
- `imAudioRoomQuizResultBean`: `IMAudioRoomQuizResultBean`
- `imCustomUserLevelUpdataBean`: `IMCustomUserLevelUpdataBean`
- `imRoomBirthDayBlessBean`: `IMRoomBirthDayBlessBean`
- `imRoomCustomMicUpdateBean`: `IMRoomCustomMicUpdateBean`
- `imRoomLevelBannerBean`: `IMRoomLevelBannerBean`
- `imRoomLevelUpBean`: `IMRoomLevelUpBean`
- `imRoomMicBgChangeBean`: `ImRoomMicBgChangeBean`

### `ThemeConfigBean` (7) Store (Frames, Entrances & Themes))
- `backgroundUseSvga`: `boolean`
- `bottomBackground`: `String`
- `bottomBackgroundSvga`: `String`
- `bottomDebutIcon`: `String`
- `bottomFollowClick`: `String`
- `bottomFollowIcon`: `String`
- `bottomFollowSvga`: `String`
- `bottomHomepageClick`: `String`
- `bottomHomepageIcon`: `String`
- `bottomHomepageSvga`: `String`
- `bottomMessageClick`: `String`
- `bottomMessageIcon`: `String`
- `bottomMessageSvga`: `String`
- `bottomPersonClick`: `String`
- `bottomPersonIcon`: `String`
- `bottomPersonSvga`: `String`
- `buttonUseSvga`: `boolean`
- `colorBean`: `ThemeConfigJsonBean`
- `colorConfigJson`: `String`
- `cover`: `String`
- `daysRemaining`: `int`
- `effective`: `int`
- `endTime`: `long`
- `goldPrice`: `int`

### `YoutubeVideoDetailBean` (10) Family, Club & Moments (Dynamic))
- `contentDetails`: `YoutubeVideoDetailContentDetailsBean`
- `etag`: `String`
- `id`: `String`
- `kind`: `String`
- `snippet`: `YoutubeVideoDetailSnippetBean`
- `statistics`: `YoutubeVideoDetailStatisticsBean`
- `channelId`: `String`
- `channelTitle`: `String`
- `description`: `String`
- `publishTime`: `String`
- `publishedAt`: `String`
- `thumbnails`: `YoutubeVideoDetailThumbnailsBean`
- `title`: `String`
- `high`: `YoutubeVideoDetailThumbnailBean`
- `medium`: `YoutubeVideoDetailThumbnailBean`
- `height`: `int`
- `url`: `String`
- `width`: `int`
- `duration`: `String`
- `videoId`: `String`
- `commentCount`: `String`
- `dislikeCount`: `String`
- `favoriteCount`: `String`
- `likeCount`: `String`

### `wv4` (1) Auth, Account & Security (JSONObject Recovered))
- `android_sdk_error_categories`: `JsonKey`
- `name`: `JsonKey`
- `recovery_message`: `JsonKey`
- `app_events_feature_bitmask`: `JsonKey`
- `auto_event_mapping_android`: `JsonKey`
- `app_events_config`: `JsonKey`
- `supports_implicit_sdk_logging`: `JsonKey`
- `gdpv4_nux_content`: `JsonKey`
- `gdpv4_nux_enabled`: `JsonKey`
- `app_events_session_timeout`: `JsonKey`
- `seamless_login`: `JsonKey`
- `android_dialog_configs`: `JsonKey`
- `data`: `JsonKey`
- `smart_login_bookmark_icon_url`: `JsonKey`
- `smart_login_menu_icon_url`: `JsonKey`
- `sdk_update_message`: `JsonKey`
- `aam_rules`: `JsonKey`
- `suggested_events_setting`: `JsonKey`
- `restrictive_data_filter_params`: `JsonKey`
- `protected_mode_rules`: `JsonKey`
- `iap_manual_and_auto_log_dedup_window_millis`: `JsonKey`
- `iap_manual_and_auto_log_dedup_keys`: `JsonKey`
- `key`: `JsonKey`
- `value`: `JsonKey`

### `FamilyInfoBean` (10) Family, Club & Moments (Dynamic))
- `avatar`: `String`
- `buttonStatus`: `int`
- `completeMemberNum`: `int`
- `country`: `String`
- `countryIcon`: `String`
- `countryName`: `String`
- `currentMemberNum`: `int`
- `deputyPatriarchs`: `List<FamilyMemberBean>`
- `erbanNo`: `long`
- `familyApplyRedNum`: `int`
- `familyId`: `long`
- `familyLogo`: `String`
- `familyName`: `String`
- `familyNotice`: `String`
- `familyTeamId`: `long`
- `patriarch`: `FamilyMemberBean`
- `powerInfo`: `FamilyInfoPowerInfoBean`
- `privateBackgrounds`: `List<FamilyPhotoBean>`
- `roleStatus`: `int`
- `status`: `int`
- `tId`: `String`
- `tid`: `String`
- `uid`: `long`

### `kq0` (1) Auth, Account & Security (JSONObject Recovered))
- `autoRenewing`: `JsonKey`
- `subscriptionPeriod`: `JsonKey`
- `freeTrialPeriod`: `JsonKey`
- `introductoryPriceCycles`: `JsonKey`
- `introductoryPricePeriod`: `JsonKey`
- `introductoryPriceAmountMicros`: `JsonKey`
- `price_amount_micros`: `JsonKey`
- `price_currency_code`: `JsonKey`
- `subscriptionOfferDetails`: `JsonKey`
- `basePlanId`: `JsonKey`
- `pricingPhases`: `JsonKey`
- `billingPeriod`: `JsonKey`
- `recurrenceMode`: `JsonKey`
- `priceAmountMicros`: `JsonKey`
- `priceCurrencyCode`: `JsonKey`
- `oneTimePurchaseOfferDetails`: `JsonKey`
- `productId`: `JsonKey`
- `purchaseTime`: `JsonKey`
- `purchaseToken`: `JsonKey`
- `packageName`: `JsonKey`
- `title`: `JsonKey`
- `description`: `JsonKey`
- `type`: `JsonKey`

### `DynamicCreateData` (2) Voice/Audio Room, Mic & PK)
- `actShareData`: `DynamicUserActShareBean`
- `commentId`: `long`
- `dynamicID`: `long`
- `localId`: `long`
- `location`: `String`
- `selectClub`: `DynamicClubBean`
- `shareClub`: `DynamicClubBean`
- `shareContent`: `String`
- `shareContentType`: `int`
- `shareFamily`: `FamilyShareDataBean`
- `shareId`: `long`
- `shareRoom`: `DynamicShareRoomBean`
- `shareTopic`: `DynamicRecentTopicBean`
- `shareUserName`: `String`
- `updateTime`: `long`
- `video`: `DynamicLocalVideoData`
- `imgs`: `ArrayList<DynamicLocalImageData>`
- `topicList`: `Set<String>`
- `text`: `String`
- `visible`: `int`
- `syncSquare`: `boolean`

### `SignUserBean` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `continuousSign`: `int`
- `countryIcon`: `String`
- `countryInfo`: `CountryInfo`
- `erbanNo`: `long`
- `experLevelPic`: `String`
- `fansNum`: `long`
- `gender`: `int`
- `inRoom`: `boolean`
- `nick`: `String`
- `operatorStatus`: `int`
- `roomDto`: `RoomInfo`
- `title`: `String`
- `type`: `int`
- `uid`: `long`
- `uidList`: `List<Long>`
- `userInRoom`: `RoomInfo`
- `userVipGrade`: `int`
- `valid`: `boolean`
- `videoRoomExperLevelPic`: `String`

### `AttentionInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `countryIcon`: `String`
- `countryInfo`: `CountryInfo`
- `erbanNo`: `long`
- `experLevelPic`: `String`
- `fansNum`: `long`
- `gender`: `int`
- `inRoom`: `boolean`
- `nick`: `String`
- `operatorStatus`: `int`
- `roomDto`: `RoomInfo`
- `title`: `String`
- `type`: `int`
- `uid`: `long`
- `uidList`: `List<Long>`
- `userInRoom`: `RoomInfo`
- `userVipGrade`: `int`
- `valid`: `boolean`
- `videoRoomExperLevelPic`: `String`

### `LuckyPoundBannerInfo` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `blastRankingFirstAvatar`: `String`
- `giftName`: `String`
- `grade`: `String`
- `nick`: `String`
- `roomId`: `long`
- `roomType`: `int`
- `roomUid`: `long`
- `showEgg`: `boolean`
- `time`: `int`
- `timestamp`: `long`
- `title`: `String`
- `type`: `int`
- `uid`: `long`
- `url`: `String`
- `rocketWater`: `String`
- `rocketTime`: `String`
- `rocketGrade`: `String`
- `blastGrade`: `String`

### `NimDynamicClubBean` (2) Voice/Audio Room, Mic & PK)
- `clubId`: `long`
- `clubIntro`: `String`
- `clubLogo`: `String`
- `clubName`: `String`
- `clubNo`: `long`
- `clubType`: `int`
- `dynamicCount`: `int`
- `dynamicId`: `long`
- `dynamicText`: `String`
- `fromUid`: `long`
- `inviteId`: `String`
- `inviteType`: `int`
- `memberCount`: `int`
- `privacyType`: `int`
- `roleType`: `int`
- `toUid`: `long`
- `unreadCount`: `int`
- `validDays`: `int`
- `viewDynamic`: `int`

### `DressItemBean` (7) Store (Frames, Entrances & Themes))
- `daysRemaining`: `int`
- `discountList`: `List<DressDisCountBean>`
- `dressUpId`: `int`
- `dressUpName`: `String`
- `dressUpType`: `int`
- `effectiveTime`: `int`
- `expireTime`: `long`
- `getType`: `int`
- `goldPrice`: `int`
- `isPurse`: `int`
- `leftLevel`: `int`
- `markPic`: `String`
- `owned`: `boolean`
- `picUrl`: `String`
- `tempBgPicUrl`: `String`
- `tempHwPicUrl`: `String`
- `used`: `int`
- `vggUrl`: `String`

### `RoomRankInfo` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `charmLevel`: `int`
- `charmLevelPic`: `String`
- `ctrbUid`: `long`
- `diamondSum`: `String`
- `experLevel`: `int`
- `experLevelPic`: `String`
- `gender`: `int`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `itemType`: `int`
- `nick`: `String`
- `topList`: `List<RoomRankInfo>`
- `userVipGrade`: `int`
- `videoRoomExperLevel`: `int`
- `videoRoomExperLevelPic`: `String`
- `goldSum`: `int`
- `sumGold`: `int`

### `BannerInfo` (11) Rankings, Events & H5 Pages)
- `actType`: `int`
- `bannerId`: `int`
- `bannerName`: `String`
- `bannerPic`: `String`
- `bannerStatus`: `int`
- `bannerSvga`: `BannerSvgaBean`
- `endTime`: `long`
- `isNew`: `int`
- `popupShow`: `int`
- `popupType`: `int`
- `redRemind`: `boolean`
- `skipType`: `int`
- `skipUri`: `String`
- `splashVo`: `SplashComponent`
- `startTime`: `long`
- `timeZone`: `int`
- `vapUrl`: `String`

### `CelebrityGiftDetailBean` (6) Gifts, Backpack & SVGA)
- `coverUrl`: `String`
- `cyclesNumber`: `int`
- `downTime`: `long`
- `giftName`: `String`
- `giftStatus`: `int`
- `originalCoverUrl`: `String`
- `originalGiftName`: `String`
- `originalPicUrlArrays`: `List<String>`
- `originalVoiceName`: `String`
- `originalVoiceUrl`: `String`
- `picUrlArrays`: `List<String>`
- `sendCount`: `int`
- `status`: `int`
- `upTime`: `long`
- `vggUrl`: `String`
- `vggUrlArrays`: `List<String>`
- `voiceUrl`: `String`

### `DressUpInfo` (7) Store (Frames, Entrances & Themes))
- `allowPurse`: `boolean`
- `carId`: `int`
- `carName`: `String`
- `createTime`: `long`
- `daysRemaining`: `String`
- `discountList`: `List<DressDisCountBean>`
- `effectiveTime`: `String`
- `goldPrice`: `int`
- `headwearId`: `int`
- `headwearName`: `String`
- `isPurse`: `int`
- `isVideo`: `boolean`
- `leftLevel`: `int`
- `markPic`: `String`
- `picUrl`: `String`
- `vggUrl`: `String`
- `videoUrl`: `String`

### `MedalInfo` (8) User Profile, Badges, Levels & Social)
- `customize`: `CustomizeSvgaBean`
- `details`: `String`
- `detailsA`: `String`
- `effectiveTime`: `String`
- `grade`: `int`
- `have`: `boolean`
- `id`: `int`
- `lockSate`: `boolean`
- `name`: `String`
- `nameA`: `String`
- `pit`: `int`
- `pitShowLocation`: `int`
- `state`: `boolean`
- `type`: `int`
- `url`: `String`
- `urlMin`: `String`
- `vggUrl`: `String`

### `RankingItemInfo` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `charmLevel`: `int`
- `charmLevelPic`: `String`
- `ctrbUid`: `long`
- `diamondSum`: `String`
- `experLevel`: `int`
- `experLevelPic`: `String`
- `gender`: `int`
- `goldSum`: `int`
- `headwearVggUrl`: `String`
- `headwear_url`: `String`
- `nick`: `String`
- `rankingAvatarId`: `int`
- `sumGold`: `int`
- `userVipGrade`: `int`
- `videoRoomExperLevel`: `int`
- `videoRoomExperLevelPic`: `String`

### `DynamicClubBean` (2) Voice/Audio Room, Mic & PK)
- `banDays`: `int`
- `clubId`: `long`
- `clubIntro`: `String`
- `clubLogo`: `String`
- `clubName`: `String`
- `clubNo`: `long`
- `clubType`: `int`
- `dynamicCount`: `int`
- `dynamicId`: `long`
- `dynamicText`: `String`
- `memberCount`: `int`
- `privacyType`: `int`
- `roleType`: `int`
- `status`: `int`
- `unreadCount`: `int`
- `viewDynamic`: `int`

### `DynamicCommentBean` (2) Voice/Audio Room, Mic & PK)
- `banComment`: `boolean`
- `banPublish`: `boolean`
- `commentId`: `long`
- `createTime`: `long`
- `dynamicId`: `long`
- `id`: `long`
- `likeCount`: `int`
- `likeEd`: `boolean`
- `media`: `DynamicDetailMediaBean`
- `picUrl`: `String`
- `replayCount`: `int`
- `replayType`: `int`
- `replayUserInfo`: `DynamicUserInfo`
- `subComment`: `DynamicCommentBean`
- `text`: `String`
- `userInfo`: `DynamicUserInfo`

### `IMRoomVideoPKDetailInfoBean` (3) Live Rooms & Moderation)
- `blueTeamId`: `Long`
- `blueTeamMembers`: `List<IMRoomVideoPKMemberInfoBean>`
- `blueTeamReadyStatus`: `int`
- `blueTeamScore`: `Float`
- `blueTeamSenders`: `List<IMRoomVideoPKMemberInfoBean>`
- `matchId`: `String`
- `matchStart`: `boolean`
- `pkCountDown`: `long`
- `pkDuration`: `long`
- `pkRecordId`: `String`
- `redTeamId`: `Long`
- `redTeamMembers`: `List<IMRoomVideoPKMemberInfoBean>`
- `redTeamReadyStatus`: `int`
- `redTeamScore`: `Float`
- `redTeamSenders`: `List<IMRoomVideoPKMemberInfoBean>`
- `status`: `Integer`

### `LuckyBagInfo` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `bagNum`: `int`
- `bagStatus`: `int`
- `bagType`: `String`
- `gold`: `int`
- `grabBagNum`: `int`
- `hadGrab`: `boolean`
- `itemType`: `int`
- `luckyBagsId`: `long`
- `nick`: `String`
- `recordTime`: `long`
- `remainSecond`: `int`
- `roomType`: `int`
- `roomUid`: `long`
- `totalGold`: `long`
- `uid`: `long`

### `AsyncTaskScanMusicFile` (11) Rankings, Events & H5 Pages)
- `AUDIO_SUFFIX_MP3`: `String`
- `audioUri`: `Uri`
- `countDowns`: `Set<CountDownLatch>`
- `donwloadPaths`: `List<String>`
- `lastScannedSongs`: `List<LocalMusicInfo>`
- `localSongs`: `List<LocalMusicInfo>`
- `mCallback`: `ScanMediaCallback`
- `minAudioDuration`: `int`
- `minPercentInterval`: `float`
- `percent`: `float`
- `previousNotifyPercent`: `float`
- `projections`: `String[]`
- `message`: `String`
- `total`: `int`
- `countDownLatch`: `CountDownLatch`

### `BlindBoxFullBannerAttachment` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `erbanNo`: `long`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `nick`: `String`
- `otherUrl`: `String`
- `picUrl`: `String`
- `roomType`: `int`
- `roomUid`: `long`
- `targetAvatar`: `String`
- `targetErbanNo`: `long`
- `targetNick`: `String`
- `targetUid`: `long`
- `uid`: `long`

### `GameFullBannerAttachment` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `count`: `int`
- `erbanNo`: `Long`
- `gameType`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `gold`: `int`
- `isFull`: `boolean`
- `nick`: `String`
- `picUrl`: `String`
- `rewardType`: `int`
- `roomType`: `int`
- `roomUid`: `long`
- `totalGold`: `int`
- `uid`: `long`

### `GiftTabBean` (6) Gifts, Backpack & SVGA)
- `enableLevel`: `int`
- `endTime`: `long`
- `giftIds`: `List<Integer>`
- `giftTypes`: `List<Integer>`
- `icon`: `String`
- `id`: `int`
- `seq`: `int`
- `showRoomIds`: `List<Long>`
- `showType`: `List<Integer>`
- `showUids`: `List<Long>`
- `sortType`: `int`
- `startTime`: `long`
- `status`: `int`
- `tabType`: `int`
- `version`: `int`

### `IMRoomVideoPKResultBean` (3) Live Rooms & Moderation)
- `blueTeamId`: `long`
- `blueTeamMembers`: `List<IMRoomVideoPKMemberInfoBean>`
- `blueTeamReceive`: `String`
- `blueTeamScore`: `float`
- `createTime`: `long`
- `finishType`: `int`
- `loseTeamId`: `long`
- `pkRecordId`: `String`
- `punishmentDuration`: `long`
- `redTeamId`: `long`
- `redTeamMembers`: `List<IMRoomVideoPKMemberInfoBean>`
- `redTeamReceive`: `String`
- `redTeamScore`: `float`
- `result`: `int`
- `winTeamId`: `long`

### `SearchRankBean` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `charmLevelPic`: `String`
- `contributors`: `List<MinUserInfo>`
- `countryIcon`: `String`
- `distance`: `float`
- `erbanNo`: `long`
- `laborUnionAvatar`: `String`
- `laborUnionId`: `long`
- `livingRoomType`: `int`
- `nick`: `String`
- `roomId`: `long`
- `roomOpenFlag`: `boolean`
- `totalNum`: `long`
- `uid`: `long`
- `videoRoomExperLevelPic`: `String`

### `VideoRoomTagInfo` (10) Family, Club & Moments (Dynamic))
- `children`: `String`
- `createTime`: `long`
- `defPic`: `String`
- `description`: `String`
- `id`: `int`
- `isHot`: `int`
- `istop`: `boolean`
- `name`: `String`
- `optPic`: `String`
- `pict`: `String`
- `seq`: `int`
- `status`: `boolean`
- `tmpint`: `int`
- `tmpstr`: `String`
- `type`: `int`

### `DynamicGiftUserBean` (2) Voice/Audio Room, Mic & PK)
- `charmLevelPic`: `String`
- `countryIcon`: `String`
- `createTime`: `long`
- `giftCoin`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `giftPict`: `String`
- `id`: `long`
- `sendErbanNo`: `long`
- `sendUid`: `long`
- `sendUserAvatar`: `String`
- `sendUserNick`: `String`
- `totalGoldNum`: `int`
- `wealthLevelPic`: `String`

### `FamilyRecommendBean` (10) Family, Club & Moments (Dynamic))
- `avatar`: `String`
- `buttonStatus`: `int`
- `completeMemberNum`: `int`
- `country`: `String`
- `countryIcon`: `String`
- `currentMemberNum`: `int`
- `erbanNo`: `long`
- `familyId`: `long`
- `familyLogo`: `String`
- `familyName`: `String`
- `familyNotice`: `String`
- `familyTeamId`: `long`
- `roleStatus`: `int`
- `uid`: `long`

### `FansInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `countryIcon`: `String`
- `countryInfo`: `CountryInfo`
- `erbanNo`: `long`
- `gender`: `int`
- `inRoom`: `boolean`
- `isMyFriend`: `boolean`
- `isSelect`: `boolean`
- `nick`: `String`
- `uid`: `long`
- `userInRoom`: `RoomInfo`
- `userVipGrade`: `int`
- `valid`: `boolean`
- `videoRoomExperLevelPic`: `String`

### `ImRoomInit` (3) Live Rooms & Moderation)
- `agoraKey`: `AgoraKey`
- `hadFeeRecord`: `int`
- `member`: `IMChatRoomMember`
- `micInfo`: `String`
- `pullHlsList`: `List<String>`
- `pullRtmpList`: `List<String>`
- `pushCdn`: `int`
- `pushRtmpList`: `List<String>`
- `queueList`: `List<QueueInfo>`
- `roomConfig`: `ImRoomConfig`
- `roomInfo`: `RoomInfo`
- `roomInfoExtend`: `RoomInfoExtend`
- `roomModeMusicUids`: `List<String>`
- `roomUser`: `IMChatRoomMember`

### `RoomVideoPkUserBean` (10) Family, Club & Moments (Dynamic))
- `avatar`: `String`
- `charmLevelPic`: `String`
- `erbanNo`: `long`
- `experLevelPic`: `String`
- `gender`: `int`
- `nick`: `String`
- `onlineFlag`: `boolean`
- `refuseTime`: `long`
- `roomId`: `long`
- `score`: `float`
- `status`: `int`
- `type`: `int`
- `uid`: `long`
- `wealthLevePic`: `String`

### `UserHomeDressUpInfo` (7) Store (Frames, Entrances & Themes))
- `allowPurse`: `boolean`
- `carId`: `int`
- `carName`: `String`
- `createTime`: `long`
- `daysRemaining`: `String`
- `effectiveTime`: `long`
- `goldPrice`: `int`
- `headwearId`: `int`
- `headwearName`: `String`
- `isPurse`: `int`
- `leftLevel`: `int`
- `markPic`: `String`
- `picUrl`: `String`
- `vggUrl`: `String`

### `UserRelationTaskRewardBean` (11) Rankings, Events & H5 Pages)
- `days`: `int`
- `drawName`: `String`
- `drawUrl`: `String`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `giftType`: `String`
- `name`: `String`
- `numOrDays`: `int`
- `pic`: `String`
- `rewardType`: `int`
- `showName`: `String`
- `url`: `String`
- `validDays`: `int`

### `VideoStickerBean` (10) Family, Club & Moments (Dynamic))
- `bottom`: `float`
- `id`: `int`
- `left`: `float`
- `leftPosition`: `String`
- `pasterUrl`: `String`
- `right`: `float`
- `text`: `String`
- `top`: `float`
- `topPosition`: `String`
- `type`: `int`
- `xIndex`: `String`
- `xindex`: `String`
- `yIndex`: `String`
- `yindex`: `String`

### `DynamicClubDetailListBean` (2) Voice/Audio Room, Mic & PK)
- `clubId`: `long`
- `clubLogo`: `String`
- `clubName`: `String`
- `clubNo`: `long`
- `clubType`: `int`
- `dynamicId`: `long`
- `dynamicText`: `String`
- `lastId`: `long`
- `list`: `List<DynamicDetailBean>`
- `memberCount`: `int`
- `roleType`: `int`
- `status`: `int`
- `unreadCount`: `int`

### `DynamicDetailMediaBean` (2) Voice/Audio Room, Mic & PK)
- `actShareData`: `DynamicUserActShareBean`
- `atList`: `List<DynamicMediaBean>`
- `dynamicGiftRecord`: `DynamicGiftUserBean`
- `familyShareData`: `FamilyShareDataBean`
- `iconList`: `List<DynamicMediaBean>`
- `mediaType`: `int`
- `picList`: `List<DynamicMediaBean>`
- `shareClub`: `DynamicClubBean`
- `shareRoom`: `DynamicShareRoomBean`
- `shareTopic`: `DynamicRecentTopicBean`
- `topicList`: `List<DynamicMediaBean>`
- `videoList`: `List<DynamicMediaBean>`
- `voiceList`: `List<DynamicMediaBean>`

### `DynamicLocalVideoData` (2) Voice/Audio Room, Mic & PK)
- `compressHeight`: `int`
- `compressVideoUri`: `String`
- `compressWidth`: `int`
- `duration`: `int`
- `height`: `int`
- `localLogoUri`: `String`
- `localVideoUri`: `String`
- `mediaType`: `String`
- `remoteLogoUri`: `String`
- `remoteVideoUri`: `String`
- `rotate`: `int`
- `state`: `int`
- `width`: `int`

### `DynamicNotifyBean` (2) Voice/Audio Room, Mic & PK)
- `club`: `DynamicClubBean`
- `createTime`: `long`
- `del`: `int`
- `dynamicId`: `long`
- `dynamicText`: `String`
- `id`: `long`
- `media`: `DynamicDetailMediaBean`
- `messageMedia`: `DynamicDetailMediaBean`
- `readEd`: `boolean`
- `replayUserInfo`: `DynamicUserInfo`
- `text`: `String`
- `type`: `int`
- `userInfo`: `DynamicUserInfo`

### `HourRankBean` (11) Rankings, Events & H5 Pages)
- `anchorLevelPic`: `String`
- `gender`: `int`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `inRoom`: `boolean`
- `levelPic`: `String`
- `prevScoreGap`: `long`
- `rank`: `int`
- `roomType`: `int`
- `score`: `long`
- `uid`: `long`
- `userHead`: `String`
- `userName`: `String`

### `IMAudioRoomPropNotifyBean` (2) Voice/Audio Room, Mic & PK)
- `formRoomId`: `long`
- `formUserName`: `String`
- `fromUid`: `long`
- `price`: `long`
- `propIcon`: `String`
- `propId`: `int`
- `propName`: `String`
- `propUrl`: `String`
- `resUrl`: `String`
- `score`: `long`
- `toRoomId`: `long`
- `toUid`: `List<Long>`
- `toUserNames`: `List<String>`

### `MedalWallInfoBean` (8) User Profile, Badges, Levels & Social)
- `completeNum`: `float`
- `configTaskId`: `String`
- `creatTime`: `long`
- `currentNum`: `float`
- `desc`: `String`
- `expirationTime`: `long`
- `have`: `boolean`
- `medalId`: `int`
- `medalName`: `String`
- `minNum`: `float`
- `status`: `boolean`
- `url`: `String`
- `vggUrl`: `String`

### `VipDetailInfo` (4) VIP & Noble System)
- `discountPercent`: `int`
- `freeGiveCount`: `int`
- `giveVipDays`: `int`
- `giveVipGrade`: `int`
- `hasAntiKick`: `boolean`
- `hasAntiMute`: `boolean`
- `hasEntranceEffect`: `boolean`
- `hasVipGift`: `boolean`
- `hasVipSeat`: `boolean`
- `vggUrl`: `String`
- `vipGrade`: `int`
- `vipName`: `String`
- `vipPic`: `String`

### `BurstGiftAttachment` (6) Gifts, Backpack & SVGA)
- `avatar`: `String`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `giftType`: `int`
- `nick`: `String`
- `picUrl`: `String`
- `sendAvatar`: `String`
- `sendNick`: `String`
- `sendUid`: `long`
- `uid`: `long`
- `vggUrl`: `String`

### `FamilyApplyBean` (10) Family, Club & Moments (Dynamic))
- `anchorLevePic`: `String`
- `applyId`: `long`
- `avatar`: `String`
- `countryIcon`: `String`
- `createTime`: `long`
- `erbanNo`: `long`
- `gender`: `int`
- `nick`: `String`
- `role`: `int`
- `status`: `int`
- `uid`: `long`
- `userLevePic`: `String`

### `GiftWallInfo` (6) Gifts, Backpack & SVGA)
- `avatar`: `String`
- `giftId`: `int`
- `giftName`: `String`
- `giftStatus`: `int`
- `goldPrice`: `long`
- `hide`: `int`
- `itemType`: `int`
- `nameUid`: `long`
- `nick`: `String`
- `picUrl`: `String`
- `receiveCount`: `int`
- `uid`: `long`

### `IMRoomLevelUpBean` (3) Live Rooms & Moderation)
- `getBadgeUids`: `List<Long>`
- `publicity`: `String`
- `receiveList`: `List<MinUserInfo>`
- `roomOwner`: `MinUserInfo`
- `sendList`: `List<MinUserInfo>`
- `userRoomLevelBadges`: `List<String>`
- `usingMicStyle`: `RoomMicStyleBean`
- `prizeMs`: `int`
- `roomLv`: `int`
- `currentTriggerLv`: `int`
- `roomMangerCountLimit`: `int`
- `curMangerCount`: `int`

### `IMVideoStickerBean` (10) Family, Club & Moments (Dynamic))
- `id`: `int`
- `leftPosition`: `String`
- `pasterUrl`: `String`
- `text`: `String`
- `topPosition`: `String`
- `type`: `int`
- `xindex`: `String`
- `yindex`: `String`
- `left`: `float`
- `right`: `float`
- `top`: `float`
- `bottom`: `float`

### `IMYoutubeVideoInfoBean` (10) Family, Club & Moments (Dynamic))
- `duration`: `long`
- `finishedPlay`: `boolean`
- `isPlaying`: `boolean`
- `pausedTime`: `long`
- `playEndTime`: `long`
- `startTime`: `long`
- `status`: `Integer`
- `thumbnailStandard`: `String`
- `title`: `String`
- `totalPlayTime`: `long`
- `videoId`: `String`
- `videoRecordId`: `long`

### `MicMemberInfo` (2) Voice/Audio Room, Mic & PK)
- `avatar`: `String`
- `erbanNo`: `long`
- `isRoomOwner`: `boolean`
- `isSelect`: `boolean`
- `micPosition`: `int`
- `nick`: `String`
- `onLine`: `boolean`
- `roomId`: `long`
- `selectTime`: `long`
- `time`: `long`
- `type`: `int`
- `uid`: `long`

### `ThemeConfigJsonBean` (7) Store (Frames, Entrances & Themes))
- `bottomBar`: `int`
- `fansColor`: `String`
- `fansTitle`: `String`
- `followColor`: `String`
- `friendsColor`: `String`
- `friendsTitle`: `String`
- `homePageSel`: `String`
- `homePageUnSel`: `String`
- `idColor`: `String`
- `messageColor`: `String`
- `nickColor`: `String`
- `statusBar`: `int`

### `c6` (1) Auth, Account & Security (JSONObject Recovered))
- `version`: `JsonKey`
- `token`: `JsonKey`
- `expires_at`: `JsonKey`
- `permissions`: `JsonKey`
- `declined_permissions`: `JsonKey`
- `expired_permissions`: `JsonKey`
- `last_refresh`: `JsonKey`
- `source`: `JsonKey`
- `application_id`: `JsonKey`
- `user_id`: `JsonKey`
- `data_access_expiration_time`: `JsonKey`
- `graph_domain`: `JsonKey`

### `f6` (1) Auth, Account & Security (JSONObject Recovered))
- `version`: `JsonKey`
- `token`: `JsonKey`
- `expires_at`: `JsonKey`
- `permissions`: `JsonKey`
- `declined_permissions`: `JsonKey`
- `expired_permissions`: `JsonKey`
- `last_refresh`: `JsonKey`
- `source`: `JsonKey`
- `application_id`: `JsonKey`
- `user_id`: `JsonKey`
- `data_access_expiration_time`: `JsonKey`
- `graph_domain`: `JsonKey`

### `v9b` (General / Other (JSONObject Recovered))
- `imageKey`: `JsonKey`
- `matteKey`: `JsonKey`
- `frames`: `JsonKey`
- `alpha`: `JsonKey`
- `layout`: `JsonKey`
- `width`: `JsonKey`
- `height`: `JsonKey`
- `transform`: `JsonKey`
- `tx`: `JsonKey`
- `ty`: `JsonKey`
- `clipPath`: `JsonKey`
- `shapes`: `JsonKey`

---

## 5. خريطة صفحات H5 وجسر JavaScript (`WebView` + `@JavascriptInterface`)
> **لماذا لا توجد ملفات XML لصفحات VIP/المستويات/الفعاليات؟** لأن التطبيق يعرضها كصفحات ويب H5 عبر `WebView` تتخاطب مع التطبيق عبر دوال `@JavascriptInterface` أدناه. لإعادة بنائها 100%: حوّل كل رابط H5 إلى شاشة Native تستقبل نفس الـ DTOs أو أنشئ صفحة HTML محلية في `assets/h5/` تنادي نفس دوال الجسر.

- **شاشات WebView المكتشفة (48)**: `CocosRemoteActivity$initWebView$5`, `CocosRemoteActivity`, `CocosWebViewGameDialog$Companion$startGame$1`, `CocosWebViewGameDialog`, `FcmJumpActivity`, `TeamChatActivity`, `BaseRoomDetailsFragment`, `LivePreviewFragment`, `RoomGameDetailsFragment`, `LigoGameJsInterface$withDialog$1`, `LigoGameJsInterface`, `BlindBoxDialog`, `PersonalChatFragment`, `RoomActivityDialog`, `VideoRoomOnlineDialog`, `LackOfCandyDialog`, `AudioRoomPkPiazzaDialog`, `VideoDetailWebFragment`, `VideoSearchWebDialog`, `DynamicDetailActivity`
- **ملفات HTML المحلية داخل `assets/` (1)**: `assets/JSConsole/index.html`
- **روابط ومسارات H5 المكتشفة (9)**:
- `https://ligo.vchat-onlie.com/mm/luckdraw/index.html`
- `https://ligo.vchat-onlie.com/allrank/geth5`
- `https://cdnligo.vchat-onlie.com/build_v/index.html#/rankReward?isAgent=`
- `https://pic.vchat-onlie.com/build_v/index.html#/longRecharge?entryType=1`
- `/allrank/geth5`
- `https://www.youtube.com/watch?v=`
- `https://www.youtube.com/results?search_query=`
- `BaseUrl.createLevelUrl()`
- `BaseUrl.getAnchorMissionTask()`

### دوال جسر JavaScript (`@JavascriptInterface`)
| اسم الجسر في JS (`window.<name>`) | كلاس Android | الدالة المتاحة لصفحة H5 |
| --- | --- | --- |
| `a` | `a` | `String getAppName()` |
| `a` | `a` | `String getAppVersion()` |
| `a` | `a` | `String getLanguage()` |
| `a` | `a` | `long getRoomId()` |
| `a` | `a` | `String getTicket()` |
| `a` | `a` | `String getUid()` |
| `a` | `a` | `void openChargePage()` |
| `c` | `c` | `void closeWin()` |
| `c` | `c` | `String getAppName()` |
| `c` | `c` | `String getAppVersion()` |
| `c` | `c` | `String getGameConfig()` |
| `c` | `c` | `String getLanguage()` |
| `c` | `c` | `long getRoomId()` |
| `c` | `c` | `String getTicket()` |
| `c` | `c` | `String getUid()` |
| `c` | `c` | `void openChargePage()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String canClose()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void closeLoadingView()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void closeLudoGamePage()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void gameResultAnimEnd(String str)` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String getAppName()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String getAppVersion()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String getArea()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String getDeviceId()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String getDeviceIsSimulator()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String getLanguage()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String getPosition()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `long getRoomId()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String getTicket()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String getUid()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `String getUserPhoneNumber()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void h5Log(int i, String str, String str2, String str3, boolean z)` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void openChargePage()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void openCharmPage()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void openDiscoveryPage()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void openInvitePage()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void openPaymentPage()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void openWealthPage()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void showFullScreenWebView(String str)` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void showGiftDialog()` |
| `LigoGameJsInterface` | `LigoGameJsInterface` | `void showLoadingView()` |
| `androidJsObj` | `RoomActivityDialog` | `(inspect @JavascriptInterface / WebView bridge class)` |
| `androidJsObj` | `BaseWebViewActivity` | `(inspect @JavascriptInterface / WebView bridge class)` |
| `androidJsObj` | `WebViewStatusDialog` | `(inspect @JavascriptInterface / WebView bridge class)` |
| `ActiveJSInterface` | `ActiveJSInterface` | `String canClose()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `void closeLoadingView()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `Unit closeLudoGamePage()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `void closeWin()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `void gameResultAnimEnd(String str)` |
| `ActiveJSInterface` | `ActiveJSInterface` | `String getAppVersion()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `String getArea()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `String getDeviceId()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `String getDeviceIsSimulator()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `String getLanguage()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `String getPosition()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `long getRoomId()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `String getTicket()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `String getUid()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `String getUserPhoneNumber()` |
| `ActiveJSInterface` | `ActiveJSInterface` | `void h5Log(int i, String str, String str2, String str3, boolean z)` |


