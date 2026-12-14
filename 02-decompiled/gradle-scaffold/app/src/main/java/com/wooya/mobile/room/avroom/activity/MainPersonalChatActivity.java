package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.netease.nim.uikit.presenter.PersonalChatPresenter;
import com.netease.nim.uikit.session.activity.BaseMvpMessageActivity;
import com.netease.nim.uikit.session.activity.PersonalChatActivity;
import com.netease.nim.uikit.session.fragment.MessageFragment;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.dynamic.DynamicAboutMeBean;
import com.tongdaxing.xchat_core.dynamic.DynamicCommentBean;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailMediaBean;
import com.tongdaxing.xchat_core.dynamic.DynamicGiftUserBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.nim.bean.MessageSettingBean;
import com.tongdaxing.xchat_core.room.face.NewFaceInfo;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.room.avroom.activity.MainPersonalChatActivity;
import com.wooya.mobile.room.gift.fragment.SendGiftDialog;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.me.user.dialog.CpChatTipDialog;
import com.wooya.mobile.ui.message.activity.MessageSettingActivity;
import com.wooya.mobile.ui.message.dialog.ChatThanksMessageFragment;
import com.wooya.mobile.ui.vip.dialog.SendVipSingleDialog;
import defpackage.bw7;
import defpackage.c18;
import defpackage.gs7;
import defpackage.y54;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(PersonalChatPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: Other User / Visitor View, VIP / Noble / CP Couple / Paid Access
 * Other-User / Visitor Signals: targetUid, SendGiftDialog, SendGiftDialog_DATA, sendGiftDialog, SendGiftDialog_RESULT, SendGiftDialog_RESULT_IM
 * Domain Role Signals: SendVipSingleDialog, sendVipSingleDialog
 */
public final class MainPersonalChatActivity extends PersonalChatActivity {
    public static final /* synthetic */ int h = 0;
    public MessageSettingBean d;
    public FrameLayout f;
    public final ug c = registerForActivityResult(new tg(1), new c18(this, 5));
    public final ArrayList e = y42.d(new String[]{"你是猪", "我爱你", "我喜欢你", "I love you", "I like you", "Aku mencintaimu", "Aku menyukaimu", "أحبك", "أنا معجب بك", "Eu te amo", "Eu gosto de você", "Te quiero", "Me gustas", "Seni seviyorum", "Senden hoşlanıyorum", "Я люблю тебя", "Ты мне нравишься", "ฉันรักคุณ", "ฉันชอบคุณ", "Tôi yêu bạn", "Tôi thích bạn", "دوستت دارم", "ازت خوشم میاد", "Je t'aime", "Je t'aime bien", "আমি তোমাকে ভালোবাসি", "আমি তোমাকে পছন্দ করি"});
    public final ta7 g = kotlin.a.b(new bw7(this, 4));

    public static final void D2(MainPersonalChatActivity mainPersonalChatActivity, String str, Bundle bundle) {
        MessageFragment messageFragment;
        IMMessage serializable = bundle.getSerializable("SendGiftDialog_DATA");
        IMMessage iMMessage = serializable instanceof IMMessage ? serializable : null;
        if (iMMessage == null || (messageFragment = ((BaseMvpMessageActivity) mainPersonalChatActivity).messageFragment) == null) {
            return;
        }
        messageFragment.insertMessage(iMMessage);
    }

    public static final void G2(MainPersonalChatActivity mainPersonalChatActivity, String str, Bundle bundle) {
        ClientConfigure clientConfig = AppGlobalVariable.INSTANCE.getClientConfig();
        int becomeCpGiftId = clientConfig != null ? clientConfig.getBecomeCpGiftId() : -1;
        String str2 = ((BaseMvpMessageActivity) mainPersonalChatActivity).sessionId;
        str2.getClass();
        Long lA0 = StringsKt.a0(str2);
        long jLongValue = lA0 != null ? lA0.longValue() : 0L;
        SendGiftDialog sendGiftDialog = new SendGiftDialog();
        Bundle bundleG = gs7.g(becomeCpGiftId, "uid", "showGift", jLongValue);
        bundleG.putInt("showType", 2);
        sendGiftDialog.setArguments(bundleG);
        a0 supportFragmentManager = mainPersonalChatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        sendGiftDialog.show(supportFragmentManager, "SendGiftDialog");
    }

    public static final void K2(MainPersonalChatActivity mainPersonalChatActivity, String str, Bundle bundle) {
        String string = bundle.getString("MessageFragment_TYPE");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode == -179634212) {
                if (string.equals("RESULT_TYPE_GO_SETTING")) {
                    mainPersonalChatActivity.c.a(new Intent(mainPersonalChatActivity, MessageSettingActivity.class));
                    return;
                }
                return;
            }
            if (iHashCode == 1821972970) {
                if (string.equals("RESULT_TYPE_QUICK")) {
                    mainPersonalChatActivity.getMvpPresenter().checkUserOperationText(((BaseMvpMessageActivity) mainPersonalChatActivity).sessionId, bundle.getString("RESULT_DATA_QUICK"));
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.PrivateChat_ClickQuickMsg_1730);
                    return;
                }
                return;
            }
            if (iHashCode == 1998088864 && string.equals("RESULT_TYPE_FACE")) {
                NewFaceInfo serializable = bundle.getSerializable("RESULT_DATA_FACE");
                NewFaceInfo newFaceInfo = serializable instanceof NewFaceInfo ? serializable : null;
                bundle.getString("RESULT_DATA_FACE_TAB_NAME");
                if (newFaceInfo != null) {
                    mainPersonalChatActivity.getMvpPresenter().checkUserOperationObject(((BaseMvpMessageActivity) mainPersonalChatActivity).sessionId, newFaceInfo);
                }
            }
        }
    }

    public static final void L2(MainPersonalChatActivity mainPersonalChatActivity, String str, Bundle bundle) {
        String string = bundle.getString("ChatThanksMessageFragment_TYPE");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode == 56914665) {
                if (string.equals("ChatThanksMessageFragment_TYPE_TEXT")) {
                    mainPersonalChatActivity.getMvpPresenter().checkUserOperationText(((BaseMvpMessageActivity) mainPersonalChatActivity).sessionId, bundle.getString("text"));
                    return;
                }
                return;
            }
            if (iHashCode == 833118982 && string.equals("ChatThanksMessageFragment_TYPE_SET")) {
                mainPersonalChatActivity.c.a(new Intent(mainPersonalChatActivity, MessageSettingActivity.class));
            }
        }
    }

    public static final void Y2(MainPersonalChatActivity mainPersonalChatActivity, jg jgVar) {
        jgVar.getClass();
        Intent data = jgVar.getData();
        MessageSettingBean messageSettingBean = data != null ? (MessageSettingBean) data.getParcelableExtra("data") : null;
        MessageSettingBean messageSettingBean2 = messageSettingBean != null ? messageSettingBean : null;
        mainPersonalChatActivity.d = messageSettingBean2;
        ((BaseMvpMessageActivity) mainPersonalChatActivity).messageFragment.updateMessageSetting(messageSettingBean2);
    }

    public final void b3(final DynamicDetailBean dynamicDetailBean) {
        FrameLayout frameLayout = this.f;
        if (frameLayout == null) {
            Intrinsics.h("flDynamic");
            throw null;
        }
        frameLayout.removeAllViews();
        y54 y54Var = new y54(this, dynamicDetailBean);
        FrameLayout frameLayout2 = this.f;
        if (frameLayout2 == null) {
            Intrinsics.h("flDynamic");
            throw null;
        }
        frameLayout2.addView(y54Var, new FrameLayout.LayoutParams(-1, -2));
        y54Var.setOnClickListener(new View.OnClickListener() { // from class: d18
            public final void onClick(View view) {
                int i = MainPersonalChatActivity.h;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_introduction_1660);
                long uid = dynamicDetailBean.getUid();
                MainPersonalChatActivity mainPersonalChatActivity = this.a;
                Intent intent = new Intent(mainPersonalChatActivity, UserInfoActivity.class);
                intent.putExtra("USER_ID", uid);
                mainPersonalChatActivity.startActivity(intent);
            }
        });
        CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new MainPersonalChatActivity$showDynamicView$2(this, null), 1, (Object) null);
    }

    public final void checkUserOperationObjectSuccess(Object obj) {
        if (obj != null && (obj instanceof NewFaceInfo)) {
            ((BaseMvpMessageActivity) this).messageFragment.sendFace((NewFaceInfo) obj);
        }
    }

    public final void checkUserOperationTextSuccess(String str) {
        ((BaseMvpMessageActivity) this).messageFragment.sendText(str);
    }

    public final void dealClubManagerInvite(String str, long j, boolean z, String str2) {
        str.getClass();
        str2.getClass();
        getDialogManager().p();
        getMvpPresenter().dealClubManagerInvite(str, j, z, str2);
    }

    public final void getMessageSettingSuccess(MessageSettingBean messageSettingBean) {
        ((BaseMvpMessageActivity) this).messageFragment.updateMessageSetting(messageSettingBean);
        this.d = messageSettingBean;
    }

    public final void joinClub(long j, String str) {
        str.getClass();
        getDialogManager().p();
        getMvpPresenter().joinClub(j, str);
    }

    public final void onCreate(Bundle bundle) {
        super/*com.netease.nim.uikit.session.activity.BaseMvpMessageActivity*/.onCreate(bundle);
        FrameLayout frameLayoutFindViewById = findViewById(R.id.flDynamic);
        frameLayoutFindViewById.getClass();
        this.f = frameLayoutFindViewById;
        getSupportFragmentManager().g0("SendGiftDialog_RESULT", this, new c18(this, 0));
        getSupportFragmentManager().g0("SendGiftDialog_RESULT_IM", this, new c18(this, 1));
        getSupportFragmentManager().g0("CpChatTipDialog_RESULT", this, new c18(this, 2));
        getSupportFragmentManager().g0("MessageFragment_RESULT", this, new c18(this, 3));
        getSupportFragmentManager().g0("ChatThanksMessageFragment_RESULT", this, new c18(this, 4));
        ta7 ta7Var = this.g;
        if (((Number) ta7Var.getValue()).intValue() > 0) {
            String str = ((BaseMvpMessageActivity) this).sessionId;
            str.getClass();
            Long lA0 = StringsKt.a0(str);
            long jLongValue = lA0 != null ? lA0.longValue() : 0L;
            int iIntValue = ((Number) ta7Var.getValue()).intValue();
            SendGiftDialog sendGiftDialog = new SendGiftDialog();
            Bundle bundleG = gs7.g(iIntValue, "uid", "showGift", jLongValue);
            bundleG.putInt("showType", 2);
            sendGiftDialog.setArguments(bundleG);
            a0 supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            sendGiftDialog.show(supportFragmentManager, "SendGiftDialog");
        }
        if (isRobotUid()) {
            return;
        }
        getMvpPresenter().getMessageSetting();
    }

    public final void requestUserInfoResult(final UserInfo userInfo) {
        super.requestUserInfoResult(userInfo);
        if (isRobotUid()) {
            return;
        }
        ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
        defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket());
        defaultParam.put("targetUid", getIntent().getStringExtra("account"));
        OkHttpManager.Companion.getInstance().doPostRequest(UriProvider.dynamicFirstChat(), defaultParam, new HttpRequestCallBack<DynamicDetailBean>() { // from class: com.wooya.mobile.room.avroom.activity.MainPersonalChatActivity$fetchDynamicData$1
            public final void onSuccess(String str, Object obj) {
                CountryInfo countryInfo;
                DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) obj;
                if (dynamicDetailBean == null) {
                    return;
                }
                MainPersonalChatActivity mainPersonalChatActivity = this.a;
                if (mainPersonalChatActivity.isDestroyed() || mainPersonalChatActivity.isFinishing()) {
                    return;
                }
                if (dynamicDetailBean.getId() > 0) {
                    mainPersonalChatActivity.b3(dynamicDetailBean);
                    return;
                }
                DynamicDetailBean dynamicDetailBean2 = new DynamicDetailBean(0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (DefaultConstructorMarker) null);
                UserInfo userInfo2 = userInfo;
                dynamicDetailBean2.setNick(userInfo2 != null ? userInfo2.nick : null);
                dynamicDetailBean2.setUid(userInfo2 != null ? userInfo2.uid : 0L);
                dynamicDetailBean2.setAvatar(userInfo2 != null ? userInfo2.avatar : null);
                dynamicDetailBean2.setGender(userInfo2 != null ? userInfo2.gender : 0);
                dynamicDetailBean2.setCountry((userInfo2 == null || (countryInfo = userInfo2.countryInfo) == null) ? null : countryInfo.getCountryIcon());
                dynamicDetailBean2.setUserLevePic(userInfo2 != null ? userInfo2.videoRoomExperLevelPic : null);
                dynamicDetailBean2.setAnchorLevePic(userInfo2 != null ? userInfo2.charmLevelPic : null);
                dynamicDetailBean2.setMedia(dynamicDetailBean.getMedia());
                mainPersonalChatActivity.b3(dynamicDetailBean2);
            }

            public final void onFailure(int i, String str) {
            }
        });
    }

    public final void sendTextMessageSuccess(String str) {
        UserInfo cacheLoginUserInfo;
        if (TextUtils.isEmpty(str) || (cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo()) == null || DemoCache.hasShowCpChatTip(cacheLoginUserInfo.uid)) {
            return;
        }
        List cpList = cacheLoginUserInfo.getCpList();
        if (cpList == null || !cpList.contains(((BaseMvpMessageActivity) this).sessionId)) {
            for (String str2 : this.e) {
                if (str != null && StringsKt.D(str, str2, false)) {
                    new CpChatTipDialog().show(getSupportFragmentManager(), "CpChatTipDialog");
                    return;
                }
            }
        }
    }

    public final void showGiftDialog(String str, int i) {
        str.getClass();
        if (i == 0) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_private_message_send_gifts_1660);
        }
        Long lA0 = StringsKt.a0(str);
        if (lA0 != null) {
            long jLongValue = lA0.longValue();
            SendGiftDialog sendGiftDialog = new SendGiftDialog();
            Bundle bundleG = gs7.g(i, "uid", "showGift", jLongValue);
            bundleG.putInt("showType", 2);
            sendGiftDialog.setArguments(bundleG);
            a0 supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            sendGiftDialog.show(supportFragmentManager, "SendGiftDialog");
        }
    }

    public final void showGiftThanks(String str) {
        String thankReplyContent;
        str.getClass();
        MessageSettingBean messageSettingBean = this.d;
        if (messageSettingBean == null || (thankReplyContent = messageSettingBean.getThankReplyContent()) == null) {
            thankReplyContent = UiStateKt.toastDefault;
        }
        List jsonList = JsonParser.parseJsonList(thankReplyContent, String.class);
        MessageSettingBean messageSettingBean2 = this.d;
        if (messageSettingBean2 == null || messageSettingBean2.getThankReplyStatus() != 1) {
            jsonList = null;
        }
        Bundle bundleE = zk3.e("text", UiStateKt.toastDefault, "messageId", (String) null);
        bundleE.putStringArrayList("quickTextList", jsonList instanceof ArrayList ? (ArrayList) jsonList : null);
        ChatThanksMessageFragment chatThanksMessageFragment = new ChatThanksMessageFragment();
        chatThanksMessageFragment.setArguments(bundleE);
        chatThanksMessageFragment.show(getSupportFragmentManager(), "ChatThanksMessageFragment");
    }

    public final void showVipDialog() {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_message_page_send_VIP_1660);
        String str = ((BaseMvpMessageActivity) this).sessionId;
        str.getClass();
        Long lA0 = StringsKt.a0(str);
        Bundle bundleD = pze.d(lA0 != null ? lA0.longValue() : 0L, "sendUid");
        SendVipSingleDialog sendVipSingleDialog = new SendVipSingleDialog();
        sendVipSingleDialog.setArguments(bundleD);
        sendVipSingleDialog.show(getSupportFragmentManager(), "SendVipSingleDialog");
    }

    public final void showTeamAirdropDialog() {
    }
}