package com.tongdaxing.xchat_core;

import android.text.TextUtils;
import com.tongdaxing.xchat_core.constant.UriSetting;
import defpackage.rv0;
import defpackage.wt6;
import java.net.URI;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Room Moderator / Banned / Blacklisted, Family / Club Hierarchy (Leader vs Admin vs Member), PK Team Leader vs Challenger, Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Self / Owner View Signals: logout
 * Other-User / Visitor Signals: blacklist, isLike, islike, sendGiftToFamily, sendGiftV4
 * Domain Role Signals: blacklist, userRole, familyApplyJoinFamilyTeam, familyMembers, familyMembersNoAdmin, familyMembersNoLeader, pkInvite, pkInviteAgree
 */

public class UriProvider {
    public static String HULE_SERVER_URL = "https://game-res.ligoliveapp.com";
    public static String JAVA_WEB_CDN_URL = "https://cdnligo.vchat-onlie.com";
    public static String JAVA_WEB_URL = "https://ligo.vchat-onlie.com";
    public static String LODO_SERVER_URL = "https://d2vu5cbnzmqthq.cloudfront.net/games";

    public static String accOnline() {
        return JAVA_WEB_URL.concat("/acc/online");
    }

    public static String acceptAppealUnBlock() {
        return JAVA_WEB_URL.concat("/acc/appealUnBlock");
    }

    public static String addPhoto() {
        return JAVA_WEB_URL.concat("/photo/upload");
    }

    public static String addRoomBlackList() {
        return JAVA_WEB_URL.concat("/imroom/v1/markChatRoomBlackList");
    }

    public static String addUserBlackList() {
        return JAVA_WEB_URL.concat("/user/blacklist/add");
    }

    public static String adminResetRoom() {
        return JAVA_WEB_URL.concat("/external/admin/resetRoom");
    }

    public static String adminResetUser() {
        return JAVA_WEB_URL.concat("/external/admin/resetUser");
    }

    public static String agreeAudioPk() {
        return JAVA_WEB_URL.concat("/room/voice/pk/invite/agree");
    }

    public static String agreeKeepAudioPk() {
        return JAVA_WEB_URL.concat("/room/voice/pk/handle/retain");
    }

    public static String agreeMicroApply() {
        return JAVA_WEB_URL.concat("/room/connectMic/agree");
    }

    public static String allRankHotRecommend() {
        return JAVA_WEB_URL.concat("/allrank/hotRecommend");
    }

    public static String anchorMissionGetMissionIcon() {
        return JAVA_WEB_URL.concat("/anchor/mission/get/missionIcon");
    }

    public static String applyBindPhone() {
        return JAVA_WEB_URL.concat("/user/applyBidingPhone");
    }

    public static String applyLianMicro() {
        return JAVA_WEB_URL.concat("/room/connectMic/apply");
    }

    public static String appointmentDeputyPatriarch() {
        return JAVA_WEB_URL.concat("/family/v2/appointmentDeputyPatriarch");
    }

    public static String audioDelete() {
        return JAVA_WEB_URL.concat("/audio/delAudio");
    }

    public static String audioPkAgencyList() {
        return JAVA_WEB_URL.concat("/room/voice/pk/invite/agency/list");
    }

    public static String audioPkCancel() {
        return JAVA_WEB_URL.concat("/room/voice/pk/cancel");
    }

    public static String audioPkFinish() {
        return JAVA_WEB_URL.concat("/room/voice/pk/finish");
    }

    public static String audioPkFollowList() {
        return JAVA_WEB_URL.concat("/room/voice/pk/invite/follow/list");
    }

    public static String audioPkHistory() {
        return JAVA_WEB_URL.concat("/room/voice/pk/history");
    }

    public static String audioPkKeep() {
        return JAVA_WEB_URL.concat("/room/voice/pk/invite/retain");
    }

    public static String audioPkRecommend() {
        return JAVA_WEB_URL.concat("/room/voice/pk/invite/recommend/list");
    }

    public static String audioPkStart() {
        return JAVA_WEB_URL.concat("/room/voice/pk/start");
    }

    public static String audioReplace() {
        return JAVA_WEB_URL.concat("/audio/replace");
    }

    public static String audioRoomPkInviteSearch() {
        return JAVA_WEB_URL.concat("/room/voice/pk/invite/search");
    }

    public static String audioRoomPkSendersList() {
        return JAVA_WEB_URL.concat("/room/voice/pk/senders/rank");
    }

    public static String audioUpload() {
        return JAVA_WEB_URL.concat("/audio/upload");
    }

    public static String banDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/manage/limit");
    }

    public static String bannerActivityPopup() {
        return JAVA_WEB_URL.concat("/banner/activity/popup");
    }

    public static String bannerList() {
        return JAVA_WEB_URL.concat("/banner/list");
    }

    public static String bannerReduceBannerRedRemind() {
        return JAVA_WEB_URL.concat("/banner/reduceBannerRedRemind");
    }

    public static String baseCoupleInfo() {
        return JAVA_WEB_URL.concat("/user/cp/base/info");
    }

    public static String binderPhoneByFirebaseAuth() {
        return JAVA_WEB_URL.concat("/user/phone/auth/replace");
    }

    public static String binderPhoneByNetEaseAuth() {
        return JAVA_WEB_URL.concat("/user/replace");
    }

    public static String bombCarouse() {
        return JAVA_WEB_URL.concat("/crystal/eden/rocket/carouse");
    }

    public static String bombCrystalInfo() {
        return JAVA_WEB_URL.concat("/crystal/eden/rocketCrystalInfo");
    }

    public static String bombMark() {
        return JAVA_WEB_URL.concat("/crystal/eden/mark");
    }

    public static String bombRecord() {
        return JAVA_WEB_URL.concat("/crystal/eden/rocketRecord");
    }

    public static String buyRoomBg() {
        return JAVA_WEB_URL.concat("/room/bg/purchase");
    }

    public static String buyRoomMode() {
        return JAVA_WEB_URL.concat("/room/mode/purchase");
    }

    public static String cancelInviteRoomPk() {
        return JAVA_WEB_URL.concat("/room/voice/pk/invite/cancel");
    }

    public static String cancelLianMicroApply() {
        return JAVA_WEB_URL.concat("/room/connectMic/cancel");
    }

    public static String carList() {
        return JAVA_WEB_URL.concat("/giftCar/list");
    }

    public static String changeCarState() {
        return JAVA_WEB_URL.concat("/giftCar/use");
    }

    public static String changeHeadWearState() {
        return JAVA_WEB_URL.concat("/headwear/use");
    }

    public static String changeOfficialLetterRedRemind() {
        return JAVA_WEB_URL.concat("/official/letter/changeRedRemind");
    }

    public static String changeOfficialLetterShowStatus() {
        return JAVA_WEB_URL.concat("/official/letter/changeShowStatus");
    }

    public static String changeRoomHonorThrone() {
        return JAVA_WEB_URL.concat("/room/honor/throne/changeHonorThrone");
    }

    public static String changedMicroMedia() {
        return JAVA_WEB_URL.concat("/room/mic/change/media");
    }

    public static String chargeAgentBanner() {
        return JAVA_WEB_URL.concat("/charge/agent/banner");
    }

    public static String chargeAgentUserList() {
        return JAVA_WEB_URL.concat("/charge/agent/users/list");
    }

    public static String chargePopBanTodayGamePop() {
        return JAVA_WEB_URL.concat("/charge/popo/ban/today/game/pop");
    }

    public static String chargePopNewUser() {
        return JAVA_WEB_URL.concat("/charge/popo/isFirstCharge");
    }

    public static String chargePopUploadUnPay() {
        return JAVA_WEB_URL.concat("/charge/popo/upload/unPay");
    }

    public static String chatBg() {
        return JAVA_WEB_URL.concat("/chatPic/user/using");
    }

    public static String chatBgList() {
        return JAVA_WEB_URL.concat("/chatPic/list");
    }

    public static String chatBgUse() {
        return JAVA_WEB_URL.concat("/chatPic/use");
    }

    public static String checkAttention() {
        return JAVA_WEB_URL.concat("/room/attention/checkAttentions");
    }

    public static String checkLiveWarnState() {
        return JAVA_WEB_URL.concat("/room/black/report");
    }

    public static String checkOrder() {
        return JAVA_WEB_URL.concat("/google/check/order");
    }

    public static String checkPhoneByNetEaseAuth() {
        return JAVA_WEB_URL.concat("/user/confirm");
    }

    public static String checkPwd() {
        return JAVA_WEB_URL.concat("/user/checkPwd");
    }

    public static String checkPwdV2() {
        return JAVA_WEB_URL.concat("/user/v2/checkPwd");
    }

    public static String checkUpdata() {
        return JAVA_WEB_URL.concat("/version/get");
    }

    public static String checkUpdateHelp() {
        return JAVA_WEB_URL.concat("/version/introduction");
    }

    public static String checkUserOperation() {
        return JAVA_WEB_URL.concat("/user/checkUserOperation");
    }

    public static String checkUserOperationFamily() {
        return JAVA_WEB_URL.concat("/user/checkUserOperationFamily");
    }

    public static String chooseRelation() {
        return JAVA_WEB_URL.concat("/user/relation/chooseView");
    }

    public static String clearWatchHistoryList() {
        return JAVA_WEB_URL.concat("/stat/watch/history/clean");
    }

    public static String clientFaceInfo() {
        return JAVA_WEB_URL.concat("/client/feceInfo");
    }

    public static String clientGameConfig() {
        return JAVA_WEB_URL.concat("/client/game/all/config");
    }

    public static String clientLogQuery() {
        return JAVA_WEB_URL.concat("/client/log/query");
    }

    public static String clientResourcePreDownload() {
        return JAVA_WEB_URL.concat("/client/resource/preDownload");
    }

    public static String clubBlack() {
        return JAVA_WEB_URL.concat("/club/black");
    }

    public static String clubBlackList() {
        return JAVA_WEB_URL.concat("/club/getBlackList");
    }

    public static String clubChangeViewDynamic() {
        return JAVA_WEB_URL.concat("/club/changeViewDynamic");
    }

    public static String clubDeleteDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/manage/delByClub");
    }

    public static String clubDetail() {
        return JAVA_WEB_URL.concat("/club/getInfo");
    }

    public static String clubDynamicList() {
        return JAVA_WEB_URL.concat("/club/getInfo");
    }

    public static String clubExit() {
        return JAVA_WEB_URL.concat("/club/exit");
    }

    public static String clubGetChangeMemberList() {
        return JAVA_WEB_URL.concat("/club/getChangeMemberList");
    }

    public static String clubGetHotList() {
        return JAVA_WEB_URL.concat("/club/getHotList");
    }

    public static String clubGetInfo() {
        return JAVA_WEB_URL.concat("/club/getInfo");
    }

    public static String clubGetJoinList() {
        return JAVA_WEB_URL.concat("/club/getJoinList");
    }

    public static String clubGetManagerList() {
        return JAVA_WEB_URL.concat("/club/getManagerList");
    }

    public static String clubGetManagerUserList() {
        return JAVA_WEB_URL.concat("/club/getManagerUserList");
    }

    public static String clubGetMemberList() {
        return JAVA_WEB_URL.concat("/club/getMemberList");
    }

    public static String clubGetRecentTop() {
        return JAVA_WEB_URL.concat("/club/getRecentTop");
    }

    public static String clubGetTopList() {
        return JAVA_WEB_URL.concat("/club/getHotTopList");
    }

    public static String clubHandleInvite() {
        return JAVA_WEB_URL.concat("/club/handleInvite");
    }

    public static String clubJoin() {
        return JAVA_WEB_URL.concat("/club/join");
    }

    public static String clubQuery() {
        return JAVA_WEB_URL.concat("/club/query");
    }

    public static String clubRecommendList() {
        return JAVA_WEB_URL.concat("/club/getRecommendList");
    }

    public static String clubReset() {
        return JAVA_WEB_URL.concat("/club/reset");
    }

    public static String clubResignAdmin() {
        return JAVA_WEB_URL.concat("/club/resignAdmin");
    }

    public static String clubSave() {
        return JAVA_WEB_URL.concat("/club/save");
    }

    public static String clubSelfDynamic() {
        return JAVA_WEB_URL.concat("/club/getSelfDynamic");
    }

    public static String clubWarn() {
        return JAVA_WEB_URL.concat("/club/warn");
    }

    public static String commitFeedback() {
        return JAVA_WEB_URL.concat("/feedback");
    }

    public static String createRoomLuckyBag() {
        return JAVA_WEB_URL.concat("/room/lucky/bag/create");
    }

    public static String crystalDrawRecord() {
        return JAVA_WEB_URL.concat("/crystal/eden/drawRecord");
    }

    public static String crystalEden() {
        return JAVA_WEB_URL.concat("/crystal/eden");
    }

    public static String crystalMarkRank() {
        return JAVA_WEB_URL.concat("/crystal/eden/markRank");
    }

    public static String crystalPlay() {
        return JAVA_WEB_URL.concat("/crystal/eden/draw");
    }

    public static String deleteAttention() {
        return JAVA_WEB_URL.concat("/room/attention/delAttentions");
    }

    public static String deleteCouple() {
        return JAVA_WEB_URL.concat("/user/cp/del");
    }

    public static String deleteDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/delete");
    }

    public static String deleteDynamicComment() {
        return JAVA_WEB_URL.concat("/dynamic/comment/del");
    }

    public static String deleteFamilyBackGround() {
        return JAVA_WEB_URL.concat("/family/v2/background/del");
    }

    public static String deletePhoto() {
        return JAVA_WEB_URL.concat("/photo/delPhoto");
    }

    public static String deleteRelation() {
        return JAVA_WEB_URL.concat("/user/relation/delRelation");
    }

    public static String deleteRoomWishGiftTarget() {
        return JAVA_WEB_URL.concat("/room/wish/target/config/remove");
    }

    public static String dutyRocketBlast() {
        return JAVA_WEB_URL.concat("/room/rocket/draw");
    }

    public static String dynamicCheckPics() {
        return JAVA_WEB_URL.concat("/dynamic/check/pics");
    }

    public static String dynamicCheckVideos() {
        return JAVA_WEB_URL.concat("/dynamic/check/video");
    }

    public static String dynamicCleanNotify() {
        return JAVA_WEB_URL.concat("/dynamic/message/clear");
    }

    public static String dynamicCommentComment() {
        return JAVA_WEB_URL.concat("/dynamic/comment/comment");
    }

    public static String dynamicCommentDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/comment/dynamic");
    }

    public static String dynamicCommentPage() {
        return JAVA_WEB_URL.concat("/dynamic/comment/page");
    }

    public static String dynamicDetail() {
        return JAVA_WEB_URL.concat("/dynamic/detail");
    }

    public static String dynamicFirstChat() {
        return JAVA_WEB_URL.concat("/dynamic/first/chat");
    }

    public static String dynamicLevelInfo() {
        return JAVA_WEB_URL.concat("/level/dynamic/get");
    }

    public static String dynamicList() {
        return JAVA_WEB_URL.concat("/dynamic/list");
    }

    public static String dynamicListDel() {
        return JAVA_WEB_URL.concat("/dynamic/list/del");
    }

    public static String dynamicListRelevant() {
        return JAVA_WEB_URL.concat("/dynamic/list/relevant");
    }

    public static String dynamicListTarget() {
        return JAVA_WEB_URL.concat("/dynamic/list/target");
    }

    public static String dynamicListTopicRecently() {
        return JAVA_WEB_URL.concat("/dynamic/list/topic/recently");
    }

    public static String dynamicListTopicRecentlySize() {
        return JAVA_WEB_URL.concat("/dynamic/topHot/getDiscussCount");
    }

    public static String dynamicNotifyList() {
        return JAVA_WEB_URL.concat("/dynamic/message/list");
    }

    public static String dynamicPublish() {
        return JAVA_WEB_URL.concat("/dynamic/publish");
    }

    public static String dynamicTopHotList() {
        return JAVA_WEB_URL.concat("/dynamic/topHotList");
    }

    public static String dynamicTopicInfo() {
        return JAVA_WEB_URL.concat("/dynamic/topicInfo");
    }

    public static String dynamicVideoList() {
        return JAVA_WEB_URL.concat("/dynamic/video/list");
    }

    public static String exploreGameInfo() {
        return JAVA_WEB_URL.concat("/explore/gameInfo");
    }

    public static String exploreGetFullBanner() {
        return JAVA_WEB_URL.concat("/explore/getFullBanner");
    }

    public static String exploreGetInfo() {
        return JAVA_WEB_URL.concat("/explore/info");
    }

    public static String exploreGetLikedAnchor() {
        return JAVA_WEB_URL.concat("/explore/getLikedAnchor");
    }

    public static String exploreGetMineBanner() {
        return JAVA_WEB_URL.concat("/explore/getMineBanner");
    }

    public static String exploreRecommendedAnchor() {
        return JAVA_WEB_URL.concat("/explore/recommendedAnchor");
    }

    public static String familyAddRecentContacts() {
        return JAVA_WEB_URL.concat("/family/v2/add/recent/contacts");
    }

    public static String familyAirdropList() {
        return JAVA_WEB_URL.concat("/family/v2/getAirdropByFamilyTeamId");
    }

    public static String familyApplyJoinFamilyTeam() {
        return JAVA_WEB_URL.concat("/family/v2/applyJoinFamilyTeam");
    }

    public static String familyCreate() {
        return JAVA_WEB_URL.concat("/family/v2/createFamilyTeam");
    }

    public static String familyDisband() {
        return JAVA_WEB_URL.concat("/family/v2/disbandFamily");
    }

    public static String familyExit() {
        return JAVA_WEB_URL.concat("/family/v2/exitFamily");
    }

    public static String familyGetAirdrop() {
        return JAVA_WEB_URL.concat("/family/v2/getAirdrop");
    }

    public static String familyGetTopMessageList() {
        return JAVA_WEB_URL.concat("/family/v2/getFamilyTopMsg");
    }

    public static String familyInviteList() {
        return JAVA_WEB_URL.concat("/family/v2/invite/list");
    }

    public static String familyInviteProcess() {
        return JAVA_WEB_URL.concat("/family/v2/invite/process");
    }

    public static String familyInviteUser() {
        return JAVA_WEB_URL.concat("/family/v2/invite");
    }

    public static String familyMembers() {
        return JAVA_WEB_URL.concat("/family/v2/familyMembers");
    }

    public static String familyMembersNoAdmin() {
        return JAVA_WEB_URL.concat("/family/v2/familyMembersNoAdmin");
    }

    public static String familyMembersNoLeader() {
        return JAVA_WEB_URL.concat("/family/v2/familyMembersNoLeader");
    }

    public static String familyMyInfo() {
        return JAVA_WEB_URL.concat("/family/v2/getFamilyAdminInfo");
    }

    public static String familyOfficialCountry() {
        return JAVA_WEB_URL.concat("/family/v2/official/country");
    }

    public static String familyOfficialEnter() {
        return JAVA_WEB_URL.concat("/family/v2/official/enter");
    }

    public static String familyOfficialOut() {
        return JAVA_WEB_URL.concat("/family/v2/official/enter");
    }

    public static String familyOperator() {
        return JAVA_WEB_URL.concat("/family/v2/operator");
    }

    public static String familyPowerTaskInfo() {
        return JAVA_WEB_URL.concat("/family/v2/power/taskInfo");
    }

    public static String familyReceiveAirdrop() {
        return JAVA_WEB_URL.concat("/family/v2/receiveAirdrop");
    }

    public static String familyReceiveAirdropList() {
        return JAVA_WEB_URL.concat("/family/v2/getAirdropReceiveRecords");
    }

    public static String familyRecommends() {
        return JAVA_WEB_URL.concat("/family/v2/familyRecommend");
    }

    public static String familySearch() {
        return JAVA_WEB_URL.concat("/family/v2/search");
    }

    public static String familySendAirdrop() {
        return JAVA_WEB_URL.concat("/family/v2/sendAirdrop");
    }

    public static String familySetTopMessage() {
        return JAVA_WEB_URL.concat("/family/v2/doTopFamilyMsg");
    }

    public static String familySign() {
        return JAVA_WEB_URL.concat("/family/v2/power/sign");
    }

    public static String familyTeamIndexInfo() {
        return JAVA_WEB_URL.concat("/family/v2/getFamilyTeamIndexInfo");
    }

    public static String familyThankGift() {
        return JAVA_WEB_URL.concat("/family/v2/thankGift");
    }

    public static String familyTransferPatriarch() {
        return JAVA_WEB_URL.concat("/family/v2/transferPatriarch");
    }

    public static String familyUnSetTopMessage() {
        return JAVA_WEB_URL.concat("/family/v2/cancelTopFamilyMsg");
    }

    public static String familyUpdate() {
        return JAVA_WEB_URL.concat("/family/v2/updateFamilyTeam");
    }

    public static String familyUpdateFamilyGiftMsg() {
        return JAVA_WEB_URL.concat("/family/v2/updateFamilyGiftMsg");
    }

    public static String familyWarningStatement() {
        return JAVA_WEB_URL.concat("/family/v2/warningStatement");
    }

    public static String feeRoomChangeStatus() {
        return JAVA_WEB_URL.concat("/fee/room/change/status");
    }

    public static String feeRoomEnterRecord() {
        return JAVA_WEB_URL.concat("/fee/room/enter/record");
    }

    public static String feeRoomGifts() {
        return JAVA_WEB_URL.concat("/fee/room/gifts");
    }

    public static String feeRoomHaveRecord() {
        return JAVA_WEB_URL.concat("/fee/room/have/record");
    }

    public static String fetchChatRoomMuteList() {
        return JAVA_WEB_URL.concat("/imroom/v1/fetchChatRoomMuteList");
    }

    public static String fetchMyCoupleList() {
        return JAVA_WEB_URL.concat("/user/cp/list/info");
    }

    public static String fetchRoomBlackList() {
        return JAVA_WEB_URL.concat("/imroom/v1/fetchRoomBlackList");
    }

    public static String fetchRoomManagers() {
        return JAVA_WEB_URL.concat("/imroom/v1/fetchRoomManagers");
    }

    public static String fetchRoomMembers() {
        return JAVA_WEB_URL.concat("/imroom/v1/fetchRoomMembers");
    }

    public static String fetchRoomMembersWithVip() {
        return JAVA_WEB_URL.concat("/imroom/v1/fetchRoomMembersWithVip");
    }

    public static String filterSmsState() {
        return JAVA_WEB_URL.concat("/acc/sms/filter");
    }

    public static String findActivityConfig() {
        return JAVA_WEB_URL.concat("/findActivity/config");
    }

    public static String findActivityCreateOrUpdate() {
        return JAVA_WEB_URL.concat("/findActivity/createOrUpdate");
    }

    public static String findActivityDetail() {
        return JAVA_WEB_URL.concat("/findActivity/detail");
    }

    public static String findActivityList() {
        return JAVA_WEB_URL.concat("/findActivity/list");
    }

    public static String findActivityPitchInUsers() {
        return JAVA_WEB_URL.concat("/findActivity/pitchInUsers");
    }

    public static String findActivitySubscribe() {
        return JAVA_WEB_URL.concat("/findActivity/subscribe");
    }

    public static String findActivitySubscribeUsers() {
        return JAVA_WEB_URL.concat("/findActivity/subscribeUsers");
    }

    public static String gameGetGamePopConfig() {
        return JAVA_WEB_URL.concat("/gift/getGamePopConfig");
    }

    public static String gameSudAddRobot() {
        return JAVA_WEB_URL.concat("/game/sud/addRobot");
    }

    public static String gameSudChangeIndex() {
        return JAVA_WEB_URL.concat("/game/sud/changeIndex");
    }

    public static String gameSudChangeLeader() {
        return JAVA_WEB_URL.concat("/game/sud/changeLeader");
    }

    public static String gameSudClose() {
        return JAVA_WEB_URL.concat("/game/sud/close");
    }

    public static String gameSudCreateOrder() {
        return JAVA_WEB_URL.concat("/game/sud/createOrder");
    }

    public static String gameSudEnd() {
        return JAVA_WEB_URL.concat("/game/sud/end");
    }

    public static String gameSudGameHistoryList() {
        return JAVA_WEB_URL.concat("/game/sud/history/list");
    }

    public static String gameSudGameRankList() {
        return JAVA_WEB_URL.concat("/game/sud/rank/list");
    }

    public static String gameSudInfo() {
        return JAVA_WEB_URL.concat("/game/sud/info");
    }

    public static String gameSudInvite() {
        return JAVA_WEB_URL.concat("/game/sud/invite");
    }

    public static String gameSudInviteAgree() {
        return JAVA_WEB_URL.concat("/game/sud/invite/agree");
    }

    public static String gameSudInviteReject() {
        return JAVA_WEB_URL.concat("/game/sud/invite/reject");
    }

    public static String gameSudJoin() {
        return JAVA_WEB_URL.concat("/game/sud/join");
    }

    public static String gameSudLogin() {
        return JAVA_WEB_URL.concat("/game/sud/login");
    }

    public static String gameSudPlayingInfo() {
        return JAVA_WEB_URL.concat("/game/sud/playingInfo");
    }

    public static String gameSudRunningList() {
        return JAVA_WEB_URL.concat("/game/sud/running/list");
    }

    public static String gameSudStart() {
        return JAVA_WEB_URL.concat("/game/sud/start");
    }

    public static String gameSudWatch() {
        return JAVA_WEB_URL.concat("/game/sud/watch");
    }

    public static String generateOrder() {
        return JAVA_WEB_URL.concat("/google/generate/order");
    }

    public static String getAccLogoutUrl() {
        return JAVA_WEB_URL.concat("/acc/logout");
    }

    public static String getAccPhoneLoginByDebugTestAuth() {
        return JAVA_WEB_URL.concat("/acc/phone/auth/login");
    }

    public static String getAccPhoneLoginByFirebaseAuth() {
        return JAVA_WEB_URL.concat("/acc/auth/check/login");
    }

    public static String getAccPhoneLoginUrl() {
        return JAVA_WEB_URL.concat("/acc/phone/login");
    }

    public static String getAllFans() {
        return JAVA_WEB_URL.concat("/fans/following");
    }

    public static String getAllFriend() {
        return JAVA_WEB_URL.concat("/fans/attention/friends");
    }

    public static String getAudioRoomContributeList() {
        return JAVA_WEB_URL.concat("/stat/user/voice/rank");
    }

    public static String getAuthTicket() {
        return JAVA_WEB_URL.concat("/oauth/ticket");
    }

    public static String getBannedType() {
        return JAVA_WEB_URL.concat("/banned/checkBanned");
    }

    public static String getBarrageSend() {
        return JAVA_WEB_URL.concat("/imroom/v1/barrage/send");
    }

    public static String getBillsRecordV2() {
        return JAVA_WEB_URL.concat("/billrecord/getV2");
    }

    public static String getBlindBoxGiftList() {
        return JAVA_WEB_URL.concat("/billrecord/blindbox/giftList");
    }

    public static String getBlindBoxNewestDrawRecord() {
        return JAVA_WEB_URL.concat("/billrecord/blindbox/getNewestDrawRecord");
    }

    public static String getBlindBoxRank() {
        return JAVA_WEB_URL.concat("/billrecord/blindbox/getRank");
    }

    public static String getBlindBoxRecord() {
        return JAVA_WEB_URL.concat("/billrecord/blindbox/userRecord");
    }

    public static String getBonusLists() {
        return JAVA_WEB_URL.concat("/invitation/bonus/list");
    }

    public static String getChargeList() {
        return JAVA_WEB_URL.concat("/chargeprod/list");
    }

    public static String getChargeUserList() {
        return JAVA_WEB_URL.concat("/chargeLoop/loopList");
    }

    public static String getCheckBlacklist() {
        return JAVA_WEB_URL.concat("/user/blacklist/checkBothSides");
    }

    public static String getCheckUserFansAndBlack() {
        return JAVA_WEB_URL.concat("/user/checkUserFansAndBlack");
    }

    public static String getClosedInfo() {
        return JAVA_WEB_URL.concat("/room/getClosedInfo");
    }

    public static String getConfigUrl() {
        return JAVA_WEB_URL.concat("/client/configure");
    }

    public static String getCountryList() {
        return JAVA_WEB_URL.concat("/client/country");
    }

    public static String getCountryVideoRoom() {
        return JAVA_WEB_URL.concat("/home/country/videoRoom");
    }

    public static String getCpConfig() {
        return JAVA_WEB_URL.concat("/user/cp/room/config");
    }

    public static String getCpDetailInfo() {
        return JAVA_WEB_URL.concat("/user/cp/detail/info");
    }

    public static String getCustomBarrages() {
        return JAVA_WEB_URL.concat("/user/dress/userHaveDress");
    }

    public static String getCustomInfo() {
        return JAVA_WEB_URL.concat("/room/bg/custom/information");
    }

    public static String getDynamicFirstPic() {
        return JAVA_WEB_URL.concat("/dynamic/first/pic");
    }

    public static String getDynamicGiftUserList() {
        return JAVA_WEB_URL.concat("/dynamic/list/gift/record");
    }

    public static String getDynamicLikeUserList() {
        return JAVA_WEB_URL.concat("/dynamic/list/liker");
    }

    public static String getEnterRoomFailReport() {
        return JAVA_WEB_URL.concat("/room/enter/fail/report");
    }

    public static String getFaceConfig() {
        return JAVA_WEB_URL.concat("/room/beauty/sticker/getBeautySetting");
    }

    public static String getFacebookBindList() {
        return JAVA_WEB_URL.concat("/acc/fb/list");
    }

    public static String getFamilyApplyMembers() {
        return JAVA_WEB_URL.concat("/family/v2/getFamilyTeamApplyJoinList");
    }

    public static String getFamilyBackGround() {
        return JAVA_WEB_URL.concat("/family/v2/backgrounds/get");
    }

    public static String getFansList() {
        return JAVA_WEB_URL.concat("/fans/fanslist");
    }

    public static String getFeedbackOfficialRoom() {
        return JAVA_WEB_URL.concat("/getFeedbackOfficialRoom");
    }

    public static String getFocusMsgSwitch() {
        return JAVA_WEB_URL.concat("/user/setting/v1/get");
    }

    public static String getFreeBarrages() {
        return JAVA_WEB_URL.concat("/barrage/getFreeBarrage");
    }

    public static String getFreeWish() {
        return JAVA_WEB_URL.concat("/room/mode/blessedInfo");
    }

    public static String getGameEntranceLimit() {
        return JAVA_WEB_URL.concat("/client/getGameEntranceLimit");
    }

    public static String getGiftBarAct() {
        return JAVA_WEB_URL.concat("/gift/bar/actInlet");
    }

    public static String getGiftList() {
        return JAVA_WEB_URL.concat("/gift/listV3");
    }

    public static String getHaveMedalList() {
        return JAVA_WEB_URL.concat("/medal/have/list");
    }

    public static String getHomePkList() {
        return JAVA_WEB_URL.concat("/home/pk/list");
    }

    public static String getHomeRoomTagList() {
        return JAVA_WEB_URL.concat("/home/room/tag/list");
    }

    public static String getHomeVideoRoom() {
        return JAVA_WEB_URL.concat("/home/v4/videoRoom");
    }

    public static String getInit() {
        return JAVA_WEB_URL.concat("/client/init");
    }

    public static String getInvitationLists() {
        return JAVA_WEB_URL.concat("/invitation/invitation/list");
    }

    public static String getInviteAgencyList() {
        return JAVA_WEB_URL.concat("/room/pk/invite/agency/list");
    }

    public static String getInviteFollowList() {
        return JAVA_WEB_URL.concat("/room/pk/invite/follow/list");
    }

    public static String getLaborCenterInfo() {
        return JAVA_WEB_URL.concat("/laborUnion/center/anchor/info");
    }

    public static String getLaborUnionCount() {
        return JAVA_WEB_URL.concat("/laborUnion/center/get");
    }

    public static String getLianMicroStatus() {
        return JAVA_WEB_URL.concat("/room/connectMic/getMyMicStatus");
    }

    public static String getLiveRoomFinish() {
        return JAVA_WEB_URL.concat("/room/endLive");
    }

    public static String getLoginResourceUrl() {
        return JAVA_WEB_URL.concat("/oauth/token");
    }

    public static String getLotteryActivityPage() {
        return JAVA_WEB_URL.concat("/mm/luckdraw/index.html");
    }

    public static String getMedalAchievementDetail() {
        return JAVA_WEB_URL.concat("/medal/achievement/details");
    }

    public static String getMedalDetail() {
        return JAVA_WEB_URL.concat("/medal/details");
    }

    public static String getMedalList() {
        return JAVA_WEB_URL.concat("/medal/list");
    }

    public static String getMedalListV2() {
        return JAVA_WEB_URL.concat("/medal/list/wear/v2");
    }

    public static String getMedalRankList() {
        return JAVA_WEB_URL.concat("/medal/achievement/rank");
    }

    public static String getMedalRecordList() {
        return JAVA_WEB_URL.concat("/medal/achievement/recordList");
    }

    public static String getMedalWallList() {
        return JAVA_WEB_URL.concat("/medal/list/wall");
    }

    public static String getMessageSend() {
        return JAVA_WEB_URL.concat("/im/room/sendText");
    }

    public static String getMicApplyList() {
        return JAVA_WEB_URL.concat("/room/connectMic/list");
    }

    public static String getMicBgList() {
        return JAVA_WEB_URL.concat("/room/level/micStyle");
    }

    public static String getMultiConnectMicroApplyList() {
        return JAVA_WEB_URL.concat("/multiple/room/mic/apply/list");
    }

    public static String getNewUserPackList() {
        return JAVA_WEB_URL.concat("/user/newcomer/box/get");
    }

    public static String getNewUserWelfare() {
        return JAVA_WEB_URL.concat("/user/get/newUserGiftCart");
    }

    public static String getNotify() {
        return JAVA_WEB_URL.concat("/dynamic/message/notice");
    }

    public static String getOfficialLetter() {
        return JAVA_WEB_URL.concat("/official/letter/getOfficialLetter");
    }

    public static String getOfficialLetterAchievement() {
        return JAVA_WEB_URL.concat("/official/letter/getOfficialLetterAchievement");
    }

    public static String getPackageGiftList() {
        return JAVA_WEB_URL.concat("/gift/listMystic");
    }

    public static String getPkRecommendList() {
        return JAVA_WEB_URL.concat("/room/pk/invite/recommend/list");
    }

    public static String getPlantBeanRuleList() {
        return JAVA_WEB_URL.concat("/user/giftPurse/ruleDescription");
    }

    public static String getPoundCfg() {
        return JAVA_WEB_URL.concat("/user/giftPurse/v1/getDrawConf");
    }

    public static String getPoundEggFreeTimes() {
        return JAVA_WEB_URL.concat("/user/giftPurse/v2/freeDrawTimes");
    }

    public static String getPoundEggRank() {
        return JAVA_WEB_URL.concat("/user/giftPurse/getRank");
    }

    public static String getPoundEggRewordRecord() {
        return JAVA_WEB_URL.concat("/user/giftPurse/record");
    }

    public static String getPoundEggRewords() {
        return JAVA_WEB_URL.concat("/user/giftPurse/drawGiftList");
    }

    public static String getQiNiuRequestToken() {
        return JAVA_WEB_URL.concat("/user/getQNToken");
    }

    public static String getRank() {
        return JAVA_WEB_URL.concat("/home/getRank");
    }

    public static String getRankAreaList() {
        return JAVA_WEB_URL.concat("/allrank/region/list");
    }

    public static String getRankList() {
        return JAVA_WEB_URL.concat("/allrank/geth5");
    }

    public static String getRankingList() {
        return JAVA_WEB_URL.concat("/stat/user/rank");
    }

    public static String getRankingXCList() {
        return JAVA_WEB_URL.concat("/stat/user/ctrb/list");
    }

    public static String getRechargeShareInfo() {
        return JAVA_WEB_URL.concat("/invitation/my/list");
    }

    public static String getRedBagDialogType() {
        return JAVA_WEB_URL.concat("/activity/query");
    }

    public static String getRelationBindGift() {
        return JAVA_WEB_URL.concat("/user/relation/getRelationGiftByRelationType");
    }

    public static String getRelationDetailInfo() {
        return JAVA_WEB_URL.concat("/user/relation/getDetailInfo");
    }

    public static String getResourceAll() {
        return JAVA_WEB_URL.concat("/client/resource/all");
    }

    public static String getRoomAttentionById() {
        return JAVA_WEB_URL.concat("/room/attention/v3/getRoomAttentionByUid");
    }

    public static String getRoomBackList() {
        return JAVA_WEB_URL.concat("/room/bg/list");
    }

    public static String getRoomBeautyStickerList() {
        return JAVA_WEB_URL.concat("/room/beauty/sticker/list");
    }

    public static String getRoomIllegal() {
        return JAVA_WEB_URL.concat("/room/queryIllegal");
    }

    public static String getRoomLuckyDetailList() {
        return JAVA_WEB_URL.concat("/room/lucky/bag/detail");
    }

    public static String getRoomOline() {
        return JAVA_WEB_URL.concat("/getRoomOline");
    }

    public static String getSearchList() {
        return JAVA_WEB_URL.concat("/room/pk/invite/search");
    }

    public static String getSensitiveWord() {
        return JAVA_WEB_URL.concat("/sensitiveWord/regex");
    }

    public static String getShareRedPacket() {
        return JAVA_WEB_URL.concat("/usershare/save");
    }

    public static String getSignInMissions() {
        return JAVA_WEB_URL.concat("/mcoin/v1/getCheckInMissions");
    }

    public static String getTagVideoRoom() {
        return JAVA_WEB_URL.concat("/home/tagVideoRoom");
    }

    public static String getTeamPKFriendList() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/online/friends");
    }

    public static String getTeamPkRecommendList() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/sys/recommends");
    }

    public static String getTeamPkSearchList() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/searchUser");
    }

    public static String getThemeConfigUrl() {
        return JAVA_WEB_URL.concat("/client/theme/config");
    }

    public static String getUserBlacklist() {
        return JAVA_WEB_URL.concat("/user/blacklist/list");
    }

    public static String getUserInfo() {
        return JAVA_WEB_URL.concat("/user/v3/get");
    }

    public static String getUserRoomInfo() {
        return JAVA_WEB_URL.concat("/userroom/get");
    }

    public static String getUserTreeInfo() {
        return JAVA_WEB_URL.concat("/level/growth/beGet");
    }

    public static String getVideoChannel() {
        return JAVA_WEB_URL.concat("/room/video/channel/list");
    }

    public static String getVideoRoomContinents() {
        return JAVA_WEB_URL.concat("/home/get/continents");
    }

    public static String getWalletInfos() {
        return JAVA_WEB_URL.concat("/purse/query");
    }

    public static String getWatchHistoryList() {
        return JAVA_WEB_URL.concat("/stat/watch/history/get");
    }

    public static String getWearMedals() {
        return JAVA_WEB_URL.concat("/medal/list/wear");
    }

    public static String getlockMicroPhone() {
        return JAVA_WEB_URL.concat("/room/mic/lockpos");
    }

    public static String giftCarGive() {
        return JAVA_WEB_URL.concat("/giftCar/give");
    }

    public static String giftGetWishList() {
        return JAVA_WEB_URL.concat("/gift/getWishList");
    }

    public static String giftHeadWearGive() {
        return JAVA_WEB_URL.concat("/headwear/give");
    }

    public static String giftShowWish() {
        return JAVA_WEB_URL.concat("/gift/showWish");
    }

    public static String giftWall() {
        return JAVA_WEB_URL.concat("/giftwall/get");
    }

    public static String googleOrderStatus() {
        return JAVA_WEB_URL.concat("/google/order/status");
    }

    public static String grabRoomLuckyBag() {
        return JAVA_WEB_URL.concat("/room/lucky/bag/grab");
    }

    public static String headWearList() {
        return JAVA_WEB_URL.concat("/headwear/list");
    }

    public static String hideRelation() {
        return JAVA_WEB_URL.concat("/user/relation/delChooseShow");
    }

    public static String homeMascotInfo() {
        return JAVA_WEB_URL.concat("/home/mascot/info");
    }

    public static String hourRankList() {
        return JAVA_WEB_URL.concat("/hour/rank/listHourRank");
    }

    public static String hourRankListRecommendedRoom() {
        return JAVA_WEB_URL.concat("/hour/rank/listRecommendedRoom");
    }

    public static String httpTest() {
        return JAVA_WEB_URL.concat("/client/test/err");
    }

    public static String imRoomEnterRoom() {
        return JAVA_WEB_URL.concat("/im/room/enterRoom");
    }

    public static String imRoomExitRoom() {
        return JAVA_WEB_URL.concat("/im/room/exitRoom");
    }

    public static String imRoomPollQueue() {
        return JAVA_WEB_URL.concat("/im/room/pollQueue");
    }

    public static String imRoomSendMessage() {
        return JAVA_WEB_URL.concat("/im/room/sendMessage");
    }

    public static String imRoomUpdateQueue() {
        return JAVA_WEB_URL.concat("/im/room/updateQueue");
    }

    public static void init(UriSetting uriSetting) {
        if (uriSetting == UriSetting.Release) {
            initWebReleaseUri();
        } else if (uriSetting == UriSetting.Test) {
            initWebTestUri();
        }
    }

    public static String initRoomLuckyBag() {
        return JAVA_WEB_URL.concat("/room/lucky/bag/get");
    }

    public static void initWebReleaseUri() {
        String apiUrl = DemoCache.getApiUrl();
        if (TextUtils.isEmpty(apiUrl)) {
            JAVA_WEB_URL = "https://ligo.vchat-onlie.com";
        } else {
            try {
                String host = new URI(apiUrl).getHost();
                host.getClass();
                rv0.a = host;
            } catch (Exception unused) {
            }
            JAVA_WEB_URL = apiUrl;
        }
        String h5Url = DemoCache.getH5Url();
        if (TextUtils.isEmpty(h5Url)) {
            JAVA_WEB_CDN_URL = "https://pic.vchat-onlie.com";
        } else {
            JAVA_WEB_CDN_URL = h5Url;
        }
        LODO_SERVER_URL = "https://d2vu5cbnzmqthq.cloudfront.net/games";
        HULE_SERVER_URL = "https://game-res.vchat-onlie.com/ligo";
        wt6.Y("UriProvider", "init domain " + JAVA_WEB_URL + "," + JAVA_WEB_CDN_URL, 100, 702);
    }

    private static void initWebTestUri() {
        JAVA_WEB_URL = "https://beta.ligo.wooyavip.com";
        JAVA_WEB_CDN_URL = "https://ligo.res.wooyavip.com";
        LODO_SERVER_URL = "https://d2vu5cbnzmqthq.cloudfront.net/tests";
        HULE_SERVER_URL = "https://beta.games.shijianline.cn/ligo";
    }

    public static String invitationCheckCode() {
        return JAVA_WEB_URL.concat("/invitation/check/code");
    }

    public static String invitationCode() {
        return JAVA_WEB_URL.concat("/invitation/my/list");
    }

    public static String invitationCodeCheck() {
        return JAVA_WEB_URL.concat("/invitation/check/code");
    }

    public static String invitationInviteCardPop() {
        return JAVA_WEB_URL.concat("/invitation/invite/card/pop");
    }

    public static String invitationOneClickWearing() {
        return JAVA_WEB_URL.concat("/invitation/one/click/wearing");
    }

    public static String inviteRoomPk() {
        return JAVA_WEB_URL.concat("/room/voice/pk/invite");
    }

    public static String inviteUpMicroNotifyUser() {
        return JAVA_WEB_URL.concat("/im/notify/user");
    }

    public static String isLike() {
        return JAVA_WEB_URL.concat("/fans/islike");
    }

    public static String isPhones() {
        return JAVA_WEB_URL.concat("/user/isBindPhone");
    }

    public static String joinAgency() {
        return JAVA_WEB_URL.concat("/laborUnion/center/join");
    }

    public static String joinAudioPk() {
        return JAVA_WEB_URL.concat("/room/voice/pk/recommend/join");
    }

    public static String kickMember() {
        return JAVA_WEB_URL.concat("/imroom/v1/kickMember");
    }

    public static String kickOutFamily() {
        return JAVA_WEB_URL.concat("/family/v2/kickOutFamily");
    }

    public static String likeComment() {
        return JAVA_WEB_URL.concat("/dynamic/comment/like");
    }

    public static String likeDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/like");
    }

    public static String managerDeleteDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/manage/del");
    }

    public static String markChatRoomManager() {
        return JAVA_WEB_URL.concat("/imroom/v1/markChatRoomManager");
    }

    public static String markChatRoomMute() {
        return JAVA_WEB_URL.concat("/imroom/v1/markChatRoomMute");
    }

    public static String medalAchievementPopUp() {
        return JAVA_WEB_URL.concat("/medal/achievement/popUp");
    }

    public static String medalAchievementRedDotNum() {
        return JAVA_WEB_URL.concat("/medal/achievement/redDotNum");
    }

    public static String medalAchievementShutDown() {
        return JAVA_WEB_URL.concat("/medal/achievement/shutDown");
    }

    public static String modifyPwdByFirebaseAuth() {
        return JAVA_WEB_URL.concat("/acc/auth/pwd/reset");
    }

    public static String modifyPwdByNetEaseAuth() {
        return JAVA_WEB_URL.concat("/acc/pwd/reset");
    }

    public static String modularGames() {
        return JAVA_WEB_URL.concat("/modularization/game/list");
    }

    public static String multiContributeList() {
        return JAVA_WEB_URL.concat("/multiple/room/senders/rank");
    }

    public static String multiVideoAgreeUpMic() {
        return JAVA_WEB_URL.concat("/multiple/room/mic/agree");
    }

    public static String multiVideoApplyUpMic() {
        return JAVA_WEB_URL.concat("/multiple/room/mic/apply");
    }

    public static String multiVideoCancelUpMic() {
        return JAVA_WEB_URL.concat("/multiple/room/mic/cancel");
    }

    public static String multiVideoRejectUpMic() {
        return JAVA_WEB_URL.concat("/multiple/room/mic/reject");
    }

    public static String multiVideoSwitchForegroundState() {
        return JAVA_WEB_URL.concat("/room/mic/change/background/status");
    }

    public static String myRoomState() {
        return JAVA_WEB_URL.concat("/room/userRole");
    }

    public static String namingGiftRank() {
        return JAVA_WEB_URL.concat("/giftwall/rank");
    }

    public static String officialBlockAnchor() {
        return JAVA_WEB_URL.concat("/official/app/blockAnchor");
    }

    public static String officialBlockUser() {
        return JAVA_WEB_URL.concat("/official/app/block");
    }

    public static String officialKickAnchor() {
        return JAVA_WEB_URL.concat("/official/app/kickAnchor");
    }

    public static String officialViolationRoom() {
        return JAVA_WEB_URL.concat("/official/violationRoom");
    }

    public static String officialViolationVideo() {
        return JAVA_WEB_URL.concat("/official/violationVideo");
    }

    public static String officialWarn() {
        return JAVA_WEB_URL.concat("/official/app/warn");
    }

    public static String operateMicroPhone() {
        return JAVA_WEB_URL.concat("/room/mic/lockmic");
    }

    public static String pkContributeList() {
        return JAVA_WEB_URL.concat("/room/pk/senders/rank");
    }

    public static String pkInvite() {
        return JAVA_WEB_URL.concat("/room/pk/invite");
    }

    public static String pkInviteAgree() {
        return JAVA_WEB_URL.concat("/room/pk/invite/agree");
    }

    public static String pkReject() {
        return JAVA_WEB_URL.concat("/room/pk/invite/reject");
    }

    public static String postGiftWallHide() {
        return JAVA_WEB_URL.concat("/giftwall/hide");
    }

    public static String postSignInMission() {
        return JAVA_WEB_URL.concat("/mcoin/v1/gainDailyMcoin");
    }

    public static String poundEgg() {
        return JAVA_WEB_URL.concat("/user/giftPurse/v2/draw");
    }

    public static String poundEggFree() {
        return JAVA_WEB_URL.concat("/user/giftPurse/v2/doFreeDraw");
    }

    public static String praise() {
        return JAVA_WEB_URL.concat("/fans/like");
    }

    public static String purseCar() {
        return JAVA_WEB_URL.concat("/giftCar/purse");
    }

    public static String purseHeadWear() {
        return JAVA_WEB_URL.concat("/headwear/purse");
    }

    public static String quitDeputyPatriarch() {
        return JAVA_WEB_URL.concat("/family/v2/quitDeputyPatriarch");
    }

    public static String receiveOfficialLetterReward() {
        return JAVA_WEB_URL.concat("/official/letter/receiveOfficialLetterReward");
    }

    public static String redRemindGetAllRedRemind() {
        return JAVA_WEB_URL.concat("/redRemind/getAllRedRemind");
    }

    public static String rejectAudioPk() {
        return JAVA_WEB_URL.concat("/room/voice/pk/invite/reject");
    }

    public static String rejectMicroApply() {
        return JAVA_WEB_URL.concat("/room/connectMic/reject");
    }

    public static String relationGetAnniversaryReminderList() {
        return JAVA_WEB_URL.concat("/user/relation/getAnniversaryReminderList");
    }

    public static String relationGetAnniversaryReminderSetting() {
        return JAVA_WEB_URL.concat("/user/relation/getAnniversaryReminderSetting");
    }

    public static String relationSaveAnniversaryReminderSetting() {
        return JAVA_WEB_URL.concat("/user/relation/saveAnniversaryReminderSetting");
    }

    public static String removeUserBlacklist() {
        return JAVA_WEB_URL.concat("/user/blacklist/del");
    }

    public static String replaceFamilyBackGround() {
        return JAVA_WEB_URL.concat("/family/v2/background/replace");
    }

    public static String replacePhoto() {
        return JAVA_WEB_URL.concat("/photo/replace");
    }

    public static String reportDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/manage/report");
    }

    public static String reportSafetyCheckResult() {
        return JAVA_WEB_URL.concat("/client/security/saveInfo");
    }

    public static String reportUserUrl() {
        return JAVA_WEB_URL.concat("/user/report/save");
    }

    public static String requestMedalWear() {
        return JAVA_WEB_URL.concat("/medal/wear/v2");
    }

    public static void reset(UriSetting uriSetting) {
        if (uriSetting == UriSetting.Release) {
            JAVA_WEB_URL = "https://ligo.vchat-onlie.com";
            JAVA_WEB_CDN_URL = "https://pic.vchat-onlie.com";
        } else if (uriSetting == UriSetting.Test) {
            JAVA_WEB_URL = "https://beta.ligo.wooyavip.com";
            JAVA_WEB_CDN_URL = "https://ligo.res.wooyavip.com";
        }
    }

    public static String reviewApplyFamily() {
        return JAVA_WEB_URL.concat("/family/v2/reviewApplyFamily");
    }

    public static String roomAttention() {
        return JAVA_WEB_URL.concat("/room/attention/attentions");
    }

    public static String roomBgList() {
        return JAVA_WEB_URL.concat("/room/bg");
    }

    public static String roomBusinessCard() {
        return JAVA_WEB_URL.concat("/room/businessCard");
    }

    public static String roomCardInfoSave() {
        return JAVA_WEB_URL.concat("/room/edit/businessCard");
    }

    public static String roomConfigAreaSet() {
        return JAVA_WEB_URL.concat("/room/config/area/set");
    }

    public static String roomEnterLevelInfo() {
        return JAVA_WEB_URL.concat("/room/level/running/info");
    }

    public static String roomFrontCheck() {
        return JAVA_WEB_URL.concat("/room/front/check");
    }

    public static String roomHonorThroneRecords() {
        return JAVA_WEB_URL.concat("/room/honor/throne/getRoomHonorThroneRecords");
    }

    public static String roomLevelAddValue() {
        return JAVA_WEB_URL.concat("/room/level/testAddVal");
    }

    public static String roomLevelInfo() {
        return JAVA_WEB_URL.concat("/room/level/info");
    }

    public static String roomLevelMedalPics() {
        return JAVA_WEB_URL.concat("/room/level/medalPics");
    }

    public static String roomLevelRandomDraw() {
        return JAVA_WEB_URL.concat("/room/level/random/draw");
    }

    public static String roomLevelShareRoomCallback() {
        return JAVA_WEB_URL.concat("/room/level/shareRoomCallback");
    }

    public static String roomLevelSignRecords() {
        return JAVA_WEB_URL.concat("/room/level/signRecords");
    }

    public static String roomLevelSsign() {
        return JAVA_WEB_URL.concat("/room/level/sign");
    }

    public static String roomLevelUseMicStyle() {
        return JAVA_WEB_URL.concat("/room/level/useMicStyle");
    }

    public static String roomLevelUserTops() {
        return JAVA_WEB_URL.concat("/room/level/userTops");
    }

    public static String roomLikeRoom() {
        return JAVA_WEB_URL.concat("/room/like/room");
    }

    public static String roomMicBeforeAddQueue() {
        return JAVA_WEB_URL.concat("/room/mic/before/add/queue");
    }

    public static String roomMicCharmDel() {
        return JAVA_WEB_URL.concat("/room/mic/charm/del");
    }

    public static String roomModeCPMicQueue() {
        return JAVA_WEB_URL.concat("/room/mode/cpMicQueue");
    }

    public static String roomModeCpUpMic() {
        return JAVA_WEB_URL.concat("/room/mode/cpUpperMic");
    }

    public static String roomModeDetail() {
        return JAVA_WEB_URL.concat("/room/mode/detail");
    }

    public static String roomModeInfo() {
        return JAVA_WEB_URL.concat("/room/mode/info");
    }

    public static String roomModeMusicList() {
        return JAVA_WEB_URL.concat("/room/mode/musicList");
    }

    public static String roomModePlayMusic() {
        return JAVA_WEB_URL.concat("/room/mode/playMusic");
    }

    public static String roomModeReplace() {
        return JAVA_WEB_URL.concat("/room/mode/replace");
    }

    public static String roomModeThemes() {
        return JAVA_WEB_URL.concat("/room/mode/themes");
    }

    public static String roomMovieFavoriteList() {
        return JAVA_WEB_URL.concat("/room/movie/get/my/like");
    }

    public static String roomMovieFavoriteRank() {
        return JAVA_WEB_URL.concat("/room/movie/get/like/rank");
    }

    public static String roomMovieGetPlayerInfo() {
        return JAVA_WEB_URL.concat("/room/movie/get/player/info");
    }

    public static String roomMovieIsFavorite() {
        return JAVA_WEB_URL.concat("/room/movie/isLikeMovie");
    }

    public static String roomMovieToggleFavorite() {
        return JAVA_WEB_URL.concat("/room/movie/like");
    }

    public static String roomPasterConfigGet() {
        return JAVA_WEB_URL.concat("/room/paster/configs/get");
    }

    public static String roomPasterPasterGet() {
        return JAVA_WEB_URL.concat("/room/paster/paster/get");
    }

    public static String roomPasterPasterSet() {
        return JAVA_WEB_URL.concat("/room/paster/configs/set");
    }

    public static String roomPkInitiativeStop() {
        return JAVA_WEB_URL.concat("/room/pk/finish");
    }

    public static String roomPkMatchCancel() {
        return JAVA_WEB_URL.concat("/room/pk/cancel");
    }

    public static String roomPkMatchReady() {
        return JAVA_WEB_URL.concat("/room/pk/ready");
    }

    public static String roomPkMatchStart() {
        return JAVA_WEB_URL.concat("/room/pk/start");
    }

    public static String roomPkPredictedConfig() {
        return JAVA_WEB_URL.concat("/room/pk/predicted/play/config");
    }

    public static String roomPkPredictedInfo() {
        return JAVA_WEB_URL.concat("/room/pk/predicted/info");
    }

    public static String roomPkPredictedPlay() {
        return JAVA_WEB_URL.concat("/room/pk/predicted/play");
    }

    public static String roomPkPredictedPlayRank() {
        return JAVA_WEB_URL.concat("/room/pk/predicted/play/rank");
    }

    public static String roomPkPredictedPlayResult() {
        return JAVA_WEB_URL.concat("/room/pk/predicted/play/result");
    }

    public static String roomPkPropGet() {
        return JAVA_WEB_URL.concat("/pk/prop/get");
    }

    public static String roomPkPropUse() {
        return JAVA_WEB_URL.concat("/pk/prop/use");
    }

    public static String roomRocketReEnter() {
        return JAVA_WEB_URL.concat("/room/rocket/reEnter");
    }

    public static String roomSearch() {
        return JAVA_WEB_URL.concat("/search/roomV2");
    }

    public static String roomShenWangToken() {
        return JAVA_WEB_URL.concat("/agora/refreshAgoraKey");
    }

    public static String roomVideoPkPagePkRecord() {
        return JAVA_WEB_URL.concat("/room/pk/pagePkRecord");
    }

    public static String roomVideoTeamPkConfirmJoin() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/confirm/join");
    }

    public static String roomVideoTeamPkExit() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/exit");
    }

    public static String roomVideoTeamPkGetPKInfoByMatchId() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/getPKInfoByMatchId");
    }

    public static String roomVideoTeamPkHistory() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/history");
    }

    public static String roomVideoTeamPkLeaderHandleInvite() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/leader/handleInvite");
    }

    public static String roomVideoTeamPkLeaderInvite() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/leader/invite");
    }

    public static String roomVideoTeamPkLeaderKick() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/leader/kick");
    }

    public static String roomVideoTeamPkPage() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/index/teamPk/page");
    }

    public static String roomVideoTeamPkReadyPk() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/readyPk");
    }

    public static String roomVideoTeamPkTeamPkContributionPage() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/teamPk/contributionPage");
    }

    public static String roomVideoTeamPkTransfer() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/transfer");
    }

    public static String roomVideoTeamPkUserHandleInvite() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/member/handleInvite");
    }

    public static String roomVideoTeamPkUserInvite() {
        return JAVA_WEB_URL.concat("/room/video/team/pk/member/invite");
    }

    public static String roomWishGiftList() {
        return JAVA_WEB_URL.concat("/room/wish/gift/config/get");
    }

    public static String roomWishGiftTarget() {
        return JAVA_WEB_URL.concat("/room/wish/target/config/get");
    }

    public static String saveCustomGift() {
        return JAVA_WEB_URL.concat("/user/customGift/save");
    }

    public static String saveFaceConfig() {
        return JAVA_WEB_URL.concat("/room/beauty/sticker/saveBeautySetting");
    }

    public static String saveFocusMsgSwitch() {
        return JAVA_WEB_URL.concat("/user/setting/v1/save");
    }

    public static String saveRoomWishGiftList() {
        return JAVA_WEB_URL.concat("/room/wish/gift/config");
    }

    public static String saveRoomWishGiftTarget() {
        return JAVA_WEB_URL.concat("/room/wish/target/config");
    }

    public static String searchRank() {
        return JAVA_WEB_URL.concat("/allrank/search/rank");
    }

    public static String sendGiftToFamily() {
        return JAVA_WEB_URL.concat("/gift/sendGiftToFamily");
    }

    public static String sendGiftV4() {
        return JAVA_WEB_URL.concat("/gift/sendV4");
    }

    public static String sendRoomSuspend() {
        return JAVA_WEB_URL.concat("/room/mode/suspend");
    }

    public static String sendRoomWish() {
        return JAVA_WEB_URL.concat("/room/mode/blessing");
    }

    public static String sendTeamPkGiftV4() {
        return JAVA_WEB_URL.concat("/gift/sendTeamPkGiftToAll");
    }

    public static String sendWholeGiftV4() {
        return JAVA_WEB_URL.concat("/gift/sendWholeMicroV4");
    }

    public static String setFamilyBackGround() {
        return JAVA_WEB_URL.concat("/family/v2/background/upload");
    }

    public static String setRoomConnectMic() {
        return JAVA_WEB_URL.concat("/room/setRoomConnectMic");
    }

    public static String shareCallback() {
        return JAVA_WEB_URL.concat("/share/callback");
    }

    public static String shareFetchToken() {
        return JAVA_WEB_URL.concat("/share/fetch/token");
    }

    public static String showRelation() {
        return JAVA_WEB_URL.concat("/user/relation/chooseShow");
    }

    public static String shutUpUser() {
        return JAVA_WEB_URL.concat("/imroom/v1/banUserBarrage");
    }

    public static String signGiftWish() {
        return JAVA_WEB_URL.concat("/gift/signWish");
    }

    public static String sortPhoto() {
        return JAVA_WEB_URL.concat("/photo/update/sort");
    }

    public static String sudSudChangeConfig() {
        return JAVA_WEB_URL.concat("/game/sud/update");
    }

    public static String sudSudCreateRoom() {
        return JAVA_WEB_URL.concat("/game/sud/create");
    }

    public static String switchCouple() {
        return JAVA_WEB_URL.concat("/user/cp/room/switch");
    }

    public static String switchCpPet() {
        return JAVA_WEB_URL.concat("/user/cp/room/pet/choose");
    }

    public static String switchCpShow() {
        return JAVA_WEB_URL.concat("/user/cp/card/switch");
    }

    public static String themeSkinBuyTheme() {
        return JAVA_WEB_URL.concat("/theme/skin/buyTheme");
    }

    public static String themeSkinItems() {
        return JAVA_WEB_URL.concat("/theme/skin/items");
    }

    public static String themeSkinUserHaveTheme() {
        return JAVA_WEB_URL.concat("/theme/skin/userHaveTheme");
    }

    public static String themeSkinUsing() {
        return JAVA_WEB_URL.concat("/theme/skin/using");
    }

    public static String thirdLogin() {
        return JAVA_WEB_URL.concat("/acc/third/login");
    }

    public static String topClubDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/club/top");
    }

    public static String topDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/top");
    }

    public static String unbanDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/manage/cancel/limit");
    }

    public static String unionInfoGet() {
        return JAVA_WEB_URL.concat("/union/info/get");
    }

    public static String unionUpdateName() {
        return JAVA_WEB_URL.concat("/union/update/name");
    }

    public static String upLoadExceptionUser() {
        return JAVA_WEB_URL.concat("/room/kickIllegal");
    }

    public static String updateByAdimin() {
        return JAVA_WEB_URL.concat("/room/updateByAdmin");
    }

    public static String updateCurrentLanguage() {
        return JAVA_WEB_URL.concat("/user/update/current/language");
    }

    public static String updateRoomInfo() {
        return JAVA_WEB_URL.concat("/room/update");
    }

    public static String updateUserInfo() {
        return JAVA_WEB_URL.concat("/user/update");
    }

    public static String uploadCustom() {
        return JAVA_WEB_URL.concat("/room/bg/custom");
    }

    public static String uploadHuaWeiOrderInfo() {
        return JAVA_WEB_URL.concat("/huawei/confirm");
    }

    public static String uploadLogFile() {
        return JAVA_WEB_URL.concat("/client/log/upload");
    }

    public static String useDress() {
        return JAVA_WEB_URL.concat("/user/dress/usedDress");
    }

    public static String useNewUserPackList() {
        return JAVA_WEB_URL.concat("/user/newcomer/box/use");
    }

    public static String usedTheme() {
        return JAVA_WEB_URL.concat("/theme/skin/usedTheme");
    }

    public static String userAnnGet() {
        return JAVA_WEB_URL.concat("/user/annGet");
    }

    public static String userAnnReceive() {
        return JAVA_WEB_URL.concat("/user/annReceive");
    }

    public static String userCustomGift() {
        return JAVA_WEB_URL.concat("/user/customGift");
    }

    public static String userDressDressTabConfig() {
        return JAVA_WEB_URL.concat("/user/dress/dressTabConfig");
    }

    public static String userDressItems() {
        return JAVA_WEB_URL.concat("/user/dress/items");
    }

    public static String userDressShowBar() {
        return JAVA_WEB_URL.concat("/user/dress/showBar");
    }

    public static String userGetPhoneBindingApplyRecord() {
        return JAVA_WEB_URL.concat("/user/getPhoneBindingApplyRecord");
    }

    public static String userHaveDress() {
        return JAVA_WEB_URL.concat("/user/dress/userHaveDress");
    }

    public static String userMsgRestrict() {
        return JAVA_WEB_URL.concat("/user/msg/restrict/v1");
    }

    public static String userMyDress() {
        return JAVA_WEB_URL.concat("/user/dress/buyDress");
    }

    public static String userPageRelationList() {
        return JAVA_WEB_URL.concat("/user/relation/getChooseShowList");
    }

    public static String userRelationCompleteTask() {
        return JAVA_WEB_URL.concat("/user/relation/completeTask");
    }

    public static String userRelationList() {
        return JAVA_WEB_URL.concat("/user/relation/getRelationList");
    }

    public static String userRelationReceiveTaskReward() {
        return JAVA_WEB_URL.concat("/user/relation/receiveTaskReward");
    }

    public static String userRelationSearchList() {
        return JAVA_WEB_URL.concat("/user/relation/searchBindingList");
    }

    public static String userRoomOut() {
        return JAVA_WEB_URL.concat("/userroom/out");
    }

    public static String userSetPwdByFirebaseAuth() {
        return JAVA_WEB_URL.concat("/user/phone/auth/setPwd");
    }

    public static String userSetPwdByNetEaseAuth() {
        return JAVA_WEB_URL.concat("/user/v2/setPwd");
    }

    public static String userSignDoSign() {
        return JAVA_WEB_URL.concat("/user/sign/doSign");
    }

    public static String userSignPanelsGet() {
        return JAVA_WEB_URL.concat("/user/sign/panels/get");
    }

    public static String userSmsStateUpload() {
        return JAVA_WEB_URL.concat("/user/smsState/upload");
    }

    public static String videoDelete() {
        return JAVA_WEB_URL.concat("/video/delVideo");
    }

    public static String videoReplace() {
        return JAVA_WEB_URL.concat("/video/replace");
    }

    public static String videoUpload() {
        return JAVA_WEB_URL.concat("/video/upload");
    }

    public static String viewDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/view");
    }

    public static String vipGive() {
        return JAVA_WEB_URL.concat("/vip/give");
    }

    public static String vipGiveReceive() {
        return JAVA_WEB_URL.concat("/vip/give/receive");
    }

    public static String vipProdList() {
        return JAVA_WEB_URL.concat("/vip/prod/list");
    }

    public static String vipSendRecordList() {
        return JAVA_WEB_URL.concat("/search/vip/giveRecord");
    }

    public static String visibleDynamic() {
        return JAVA_WEB_URL.concat("/dynamic/visible");
    }

    public static String youtubeDetail() {
        return JAVA_WEB_URL.concat("/room/movie/ytb/detail");
    }

    public static String youtubeDetailDebug() {
        return "https://www.googleapis.com/youtube/v3/videos";
    }

    public static String youtubeSearch() {
        return JAVA_WEB_URL.concat("/room/movie/ytb/search");
    }

    public static String youtubeSearchDebug() {
        return "https://www.googleapis.com/youtube/v3/search";
    }

    public static String youtubeVideoProcess() {
        return JAVA_WEB_URL.concat("/room/movie/process");
    }

    public static String youtubeVideoSeekTo() {
        return JAVA_WEB_URL.concat("/room/movie/seek/to");
    }

    public static String youtubeVideoUpload() {
        return JAVA_WEB_URL.concat("/room/movie/upload");
    }
}