package com.wooya.mobile.room.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.presenter.IPersonalChatView;
import com.netease.nim.uikit.presenter.PersonalChatPresenter;
import com.netease.nim.uikit.router.Router;
import com.netease.nim.uikit.session.SessionCustomization;
import com.netease.nim.uikit.session.actions.ImageAction;
import com.netease.nim.uikit.session.activity.PersonalChatDelegate;
import com.netease.nim.uikit.session.fragment.MessageFragment;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.coil3.g;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.family.NimFamilyInvitedMemberBean;
import com.tongdaxing.xchat_core.nim.bean.MessageSettingBean;
import com.tongdaxing.xchat_core.nim.bean.NimAttentionInfo;
import com.tongdaxing.xchat_core.nim.cache.NimUserInfoCache;
import com.tongdaxing.xchat_core.nim.uinfo.RobotChecker;
import com.tongdaxing.xchat_core.room.face.NewFaceInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.relation.UserRelationBindBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.bean.vip.VipDetailInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.wooya.mobile.room.dialog.PersonalChatFragment;
import com.wooya.mobile.room.gift.fragment.SendGiftDialog;
import com.wooya.mobile.ui.message.dialog.ChatThanksMessageFragment;
import com.wooya.mobile.ui.vip.dialog.SendVipSingleDialog;
import defpackage.gs7;
import defpackage.hh8;
import defpackage.iu9;
import defpackage.qr9;
import defpackage.u16;
import defpackage.yd5;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.e;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(PersonalChatPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: Other User / Visitor View, VIP / Noble / CP Couple / Paid Access
 * Other-User / Visitor Signals: SendGiftDialog, isLike, sendGiftDialog
 * Domain Role Signals: SendVipSingleDialog, sendVipSingleDialog
 */
public final class PersonalChatFragment extends BaseMvpFragment<IPersonalChatView, PersonalChatPresenter> implements IPersonalChatView, PersonalChatDelegate {
    public ConsumerSingleObserver a;
    public MessageFragment b;
    public SessionCustomization c;
    public String d = UiStateKt.toastDefault;
    public int e;
    public boolean f;
    public MessageSettingBean g;
    public final ug h;
    public yd5 i;

    public PersonalChatFragment() {
        ug ugVarRegisterForActivityResult = registerForActivityResult(new tg(1), new qr9(this, 0));
        ugVarRegisterForActivityResult.getClass();
        this.h = ugVarRegisterForActivityResult;
    }

    public static final Unit R6(PersonalChatFragment personalChatFragment, UserInfo userInfo) {
        RoomPersonalChatDialog roomPersonalChatDialog = ((BaseMvpFragment) personalChatFragment).mContext;
        RoomPersonalChatDialog roomPersonalChatDialog2 = roomPersonalChatDialog instanceof RoomPersonalChatDialog ? roomPersonalChatDialog : null;
        if (roomPersonalChatDialog2 != null) {
            String string = userInfo.nick;
            if (string == null) {
                string = personalChatFragment.getString(R.string.app_name);
                string.getClass();
            }
            mh mhVar = roomPersonalChatDialog2.d;
            if (mhVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            mhVar.c.setTitle(string);
        }
        return Unit.a;
    }

    public final void agreeFamily(NimFamilyInvitedMemberBean nimFamilyInvitedMemberBean, String str, boolean z) {
        nimFamilyInvitedMemberBean.getClass();
        str.getClass();
        jm3 jm3Var = ((BaseMvpFragment) this).mDialogManager;
        if (jm3Var != null) {
            jm3Var.p();
        }
        PersonalChatPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.familyInviteProcess(nimFamilyInvitedMemberBean, str, z);
        }
    }

    public final void checkUserOperationObjectSuccess(Object obj) {
        MessageFragment messageFragment;
        if (obj == null || !(obj instanceof NewFaceInfo) || (messageFragment = this.b) == null) {
            return;
        }
        messageFragment.sendFace((NewFaceInfo) obj);
    }

    public final void checkUserOperationResult(boolean z, String str) {
        MessageFragment messageFragment = this.b;
        if (messageFragment != null) {
            messageFragment.setDisableSend(z, str);
        }
    }

    public final void checkUserOperationTextSuccess(String str) {
        MessageFragment messageFragment = this.b;
        if (messageFragment != null) {
            messageFragment.sendText(str);
        }
    }

    public final void dealClubManagerInvite(String str, long j, boolean z, String str2) {
        str.getClass();
        str2.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().dealClubManagerInvite(str, j, z, str2);
    }

    public final void familyInviteProcessSuccess(IMMessage iMMessage) {
        iMMessage.getClass();
        MessageFragment messageFragment = this.b;
        if (messageFragment != null) {
            messageFragment.insertMessage(iMMessage);
        }
    }

    public final void getMessageSettingSuccess(MessageSettingBean messageSettingBean) {
        MessageFragment messageFragment = this.b;
        if (messageFragment != null) {
            messageFragment.updateMessageSetting(messageSettingBean);
        }
        this.g = messageSettingBean;
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_private_chat;
    }

    public final void getSendVip(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().vipGiveReceive(i, str, str2);
    }

    public final void initiate() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        this.f = NimUIKit.isSystemUser(this.d);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new ImageAction());
        SessionCustomization sessionCustomization = new SessionCustomization();
        sessionCustomization.actions = arrayList;
        sessionCustomization.withSticker = true;
        this.c = sessionCustomization;
        arguments.putSerializable("customization", sessionCustomization);
        SessionTypeEnum sessionTypeEnum = SessionTypeEnum.P2P;
        arguments.putSerializable("type", sessionTypeEnum);
        MessageFragment messageFragment = new MessageFragment();
        messageFragment.setArguments(arguments);
        messageFragment.setContainerId(R.id.fl_room_msg_container);
        this.b = messageFragment;
        a0 childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.a aVarF = zk3.f(childFragmentManager, childFragmentManager);
        MessageFragment messageFragment2 = this.b;
        messageFragment2.getClass();
        aVarF.e(R.id.fl_room_msg_container, messageFragment2, (String) null);
        aVarF.i(true, true);
        String userDisplayName = NimUserInfoCache.getInstance().getUserDisplayName(this.d);
        String str = this.d;
        userDisplayName.getClass();
        if (RobotChecker.isSystemName(str, userDisplayName)) {
            RoomPersonalChatDialog roomPersonalChatDialog = ((BaseMvpFragment) this).mContext;
            RoomPersonalChatDialog roomPersonalChatDialog2 = roomPersonalChatDialog instanceof RoomPersonalChatDialog ? roomPersonalChatDialog : null;
            if (roomPersonalChatDialog2 != null) {
                String stringFromId = BasicConfig.INSTANCE.getStringFromId(R.string.system_session_name);
                mh mhVar = roomPersonalChatDialog2.d;
                if (mhVar == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                mhVar.c.setTitle(stringFromId);
            }
        } else {
            IUserCore iUserCoreC = fo2.c(IUserCore.class);
            Long lA0 = StringsKt.a0(this.d);
            e eVarF = iUserCoreC.getCacheUserInfoByUid(lA0 != null ? lA0.longValue() : -1L).b(ls.a()).f(CoroutineThread.getRxJavaIo());
            ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new hh8(new be8(this, 22), 22), new i67(new wi8(18), 22));
            eVarF.d(consumerSingleObserver);
            this.a = consumerSingleObserver;
        }
        if (NimUIKit.isSystemUser(this.d) || this.e != sessionTypeEnum.getValue()) {
            yd5 yd5Var = this.i;
            if (yd5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            yd5Var.a.setVisibility(8);
            yd5 yd5Var2 = this.i;
            if (yd5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            yd5Var2.d.setVisibility(8);
        } else {
            getMvpPresenter().checkAttentionByUid(this.d);
        }
        NimUIKit.INSTANCE.set_delegate(this);
        getMvpPresenter().getCpBaseInfo(this.d);
        if (this.f) {
            return;
        }
        getMvpPresenter().getMessageSetting();
    }

    public final void joinClub(long j, String str) {
        str.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().joinClub(j, str);
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        MessageFragment messageFragment = this.b;
        if (messageFragment != null) {
            messageFragment.onActivityResult(i, i2, intent);
        }
        SessionCustomization sessionCustomization = this.c;
        if (sessionCustomization != null) {
            sessionCustomization.onActivityResult(getActivity(), i, i2, intent);
        }
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = yd5.e;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        yd5 yd5Var = (yd5) hbe.inflateInternal(layoutInflater, R.layout.fragment_private_chat, viewGroup, false, (Object) null);
        yd5Var.getClass();
        this.i = yd5Var;
        View root = yd5Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onCpGradleBaseInfo(Json json) {
        MessageFragment messageFragment = this.b;
        if (messageFragment != null) {
            messageFragment.setCpGradle(json != null ? json.getInt("cpGrade") : 0);
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("MessageFragment_RESULT", this, new qr9(this, 1));
        getChildFragmentManager().g0("ChatThanksMessageFragment_RESULT", this, new qr9(this, 2));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final void onDestroyView() {
        ConsumerSingleObserver consumerSingleObserver = this.a;
        if (consumerSingleObserver != null) {
            consumerSingleObserver.dispose();
        }
        super.onDestroyView();
    }

    public final void onGetAttentionByUidState(NimAttentionInfo nimAttentionInfo) {
        nimAttentionInfo.getClass();
        yd5 yd5Var = this.i;
        if (yd5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yd5Var.b.setVisibility(nimAttentionInfo.isLike() ? 8 : 0); // [ROLE-UI: Other-User/Visitor UI]
        yd5 yd5Var2 = this.i;
        if (yd5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView = yd5Var2.c;
        sVGAImageView.getClass();
        a9b.h(sVGAImageView, "onlineState/microredwave.svga", SvgaLoading.SourceType.ASSET, 0, 0, (iu9) null, new u16(27, this, nimAttentionInfo), 44);
    }

    public final void onGetRelationDetailInfoSuccess(UserRelationBindBean userRelationBindBean) {
        MessageFragment messageFragment = this.b;
        if (messageFragment != null) {
            messageFragment.updateGetRelationData(userRelationBindBean);
        }
    }

    public final void onInitArguments(Bundle bundle) {
        String string;
        String str = UiStateKt.toastDefault;
        if (bundle != null && (string = bundle.getString("account", UiStateKt.toastDefault)) != null) {
            str = string;
        }
        this.d = str;
        this.e = bundle != null ? bundle.getInt("type") : SessionTypeEnum.P2P.getValue();
    }

    public final void onPraiseByUidResult() {
        yd5 yd5Var = this.i;
        if (yd5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yd5Var.b.setVisibility(8);
        yd5 yd5Var2 = this.i;
        if (yd5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView = yd5Var2.c;
        sVGAImageView.getClass();
        g.a(sVGAImageView);
        sVGAImageView.clearAnimation();
        getMvpPresenter().checkUserOperation(this.d);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        getMvpPresenter().checkUserOperation(this.d);
    }

    public final void onSetListener() {
        yd5 yd5Var = this.i;
        if (yd5Var != null) {
            yd5Var.a.setOnClickListener(new View.OnClickListener() { // from class: pr9
                public final void onClick(View view) {
                    PersonalChatFragment personalChatFragment = this.a;
                    personalChatFragment.getMvpPresenter().praiseByUid(personalChatFragment.d);
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        VipDetailInfo vip = cacheLoginUserInfo != null ? cacheLoginUserInfo.getVip() : null;
        if (vip == null) {
            return;
        }
        int freeGiveCount = vip.getFreeGiveCount();
        MessageFragment messageFragment = this.b;
        if (freeGiveCount > 0) {
            if (messageFragment != null) {
                messageFragment.showMessageDot(true);
            }
        } else if (messageFragment != null) {
            messageFragment.showMessageDot(false);
        }
    }

    public final void personalChatDelegateCheckSendImage(int i) {
        getMvpPresenter().checkMessageImagePermission(i, this.d);
    }

    public final void personalChatDelegateCheckVoice(View view) {
        view.getClass();
        checkPermission(new or9(view), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
    }

    public final void personalChatDelegateEnterAgency(long j) {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        Router.startCommonWebViewActivity(context, BaseUrl.ANCHOR_AUTHENTICATION);
    }

    public final void personalChatDelegateInputPanel(View view, String str) {
        getMvpPresenter().getCheckBlacklist(view, str);
    }

    public final void personalChatDelegateInviteAgencySelected(long j, long j2, IMMessage iMMessage) {
        iMMessage.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.m(getString(R.string.join_guild_tips), true, new hg2(this, j, iMMessage, 5));
        }
    }

    public final void personalChatDelegateTextOperation(View view, String str, String str2) {
        getMvpPresenter().checkUserOperation(view, str, str2, "send_text");
    }

    public final void refreshLocalMessageList() {
        MessageFragment messageFragment = this.b;
        if (messageFragment != null) {
            messageFragment.refreshMessageList();
        }
    }

    public final void showGiftDialog(String str, int i) {
        str.getClass();
        Long lA0 = StringsKt.a0(str);
        if (lA0 != null) {
            long jLongValue = lA0.longValue();
            SendGiftDialog sendGiftDialog = new SendGiftDialog();
            Bundle bundleG = gs7.g(i, "uid", "showGift", jLongValue);
            bundleG.putInt("showType", 2);
            sendGiftDialog.setArguments(bundleG);
            a0 parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            sendGiftDialog.show(parentFragmentManager, "SendGiftDialog");
        }
    }

    public final void showGiftThanks(String str) {
        String thankReplyContent;
        str.getClass();
        MessageSettingBean messageSettingBean = this.g;
        if (messageSettingBean == null || (thankReplyContent = messageSettingBean.getThankReplyContent()) == null) {
            thankReplyContent = UiStateKt.toastDefault;
        }
        ArrayList jsonList = JsonParser.parseJsonList(thankReplyContent, String.class);
        Bundle bundleE = zk3.e("text", UiStateKt.toastDefault, "messageId", (String) null);
        bundleE.putStringArrayList("quickTextList", jsonList instanceof ArrayList ? jsonList : null);
        ChatThanksMessageFragment chatThanksMessageFragment = new ChatThanksMessageFragment();
        chatThanksMessageFragment.setArguments(bundleE);
        chatThanksMessageFragment.show(getChildFragmentManager(), "ChatThanksMessageFragment");
    }

    public final void showVipDialog() {
        Long lA0 = StringsKt.a0(this.d);
        Bundle bundleD = pze.d(lA0 != null ? lA0.longValue() : 0L, "sendUid");
        SendVipSingleDialog sendVipSingleDialog = new SendVipSingleDialog();
        sendVipSingleDialog.setArguments(bundleD);
        sendVipSingleDialog.show(getChildFragmentManager(), "SendVipSingleDialog");
    }

    public final void vipGiveReceiveSuccess(int i, String str) {
        str.getClass();
        if (i == 0) {
            SingleToastUtil.showToast(R.string.vip_send_state3);
        } else if (i == 1) {
            SingleToastUtil.showToast(R.string.vip_send_state2);
        } else if (i == 2) {
            SingleToastUtil.showToast(R.string.received_success);
        }
        MessageFragment messageFragment = this.b;
        if (messageFragment != null) {
            messageFragment.updateSendVipState(str, i);
        }
    }

    public final void showTeamAirdropDialog() {
    }
}