package com.wooya.mobile.room.avroom.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.presenter.IPersonalChatView;
import com.netease.nim.uikit.presenter.PersonalChatPresenter;
import com.netease.nim.uikit.router.Router;
import com.netease.nim.uikit.session.activity.BaseMvpMessageActivity;
import com.netease.nim.uikit.session.activity.PersonalChatDelegate;
import com.netease.nim.uikit.session.fragment.MessageFragment;
import com.netease.nim.uikit.session.module.MsgRevokeFilter;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.team.TeamService;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.v2.team.V2NIMTeamService;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.dynamic.DynamicConfig;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.family.FamilyInfoBean;
import com.tongdaxing.xchat_core.family.FamilyMemberBean;
import com.tongdaxing.xchat_core.family.FamilyTopMessageBean;
import com.tongdaxing.xchat_core.family.NimFamilyInvitedMemberBean;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.nim.bean.MessageSettingBean;
import com.tongdaxing.xchat_core.room.face.NewFaceInfo;
import com.tongdaxing.xchat_core.room.queue.bean.MicMemberInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.room.avroom.activity.TeamChatActivity;
import com.wooya.mobile.room.gift.adapter.GiftFamilyAvatarAdapter;
import com.wooya.mobile.room.gift.fragment.SendGiftDialog;
import com.wooya.mobile.room.gift.widget.GiftFamilyAvatarView;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.family.dialog.FamilyBanDialog;
import com.wooya.mobile.ui.family.dialog.FamilyWarringDialog;
import com.wooya.mobile.ui.family.dialog.TeamAirdropDialog;
import com.wooya.mobile.ui.family.view.FamilyTopMessageView;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.wooya.mobile.ui.message.activity.MessageSettingActivity;
import com.wooya.mobile.ui.message.dialog.ChatThanksMessageFragment;
import com.wooya.mobile.ui.widget.dialog.d;
import defpackage.bu4;
import defpackage.c1d;
import defpackage.d1d;
import defpackage.du4;
import defpackage.g1d;
import defpackage.h1d;
import defpackage.nr4;
import defpackage.qc0;
import defpackage.r29;
import defpackage.un3;
import defpackage.x34;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ev2(PersonalChatPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Family / Club Hierarchy (Leader vs Admin vs Member)
 * Self / Owner View Signals: currentUid
 * Other-User / Visitor Signals: SendGiftDialog, sendGiftDialogE, sendGiftDialog, SendGiftDialog_RESULT
 * Domain Role Signals: FamilyMemberBean, familyMemberBean
 * Key Role Branches:
 *   - L333 [Self vs Other]: if (currentUid != familyMemberBean.getUid()) {
 */
public class TeamChatActivity extends BaseMvpMessageActivity<IPersonalChatView, PersonalChatPresenter> implements IPersonalChatView, PersonalChatDelegate, arb {
    public static final /* synthetic */ int p = 0;
    public ug c;
    public r29 d;
    public Team e;
    public FamilyInfoBean f;
    public final ta7 g;
    public FamilyWarringDialog h;
    public FamilyBanDialog i;
    public d j;
    public MessageSettingBean k;
    public final ArrayList l;
    public final ug m;
    public final i1d n;
    public boolean o;

    public TeamChatActivity() {
        final int i = 0;
        this.g = kotlin.a.b(new Function0(this) { // from class: b1d
            public final /* synthetic */ TeamChatActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                boolean z = false;
                TeamChatActivity teamChatActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = TeamChatActivity.p;
                        Intent intent = teamChatActivity.getIntent();
                        return Boolean.valueOf(intent != null && intent.getBooleanExtra("showReport", false));
                    default:
                        int i4 = TeamChatActivity.p;
                        Intent intent2 = teamChatActivity.getIntent();
                        if (intent2 != null && !intent2.getBooleanExtra("showInput", true)) {
                            z = true;
                        }
                        return Boolean.valueOf(!z);
                }
            }
        });
        final int i2 = 1;
        kotlin.a.b(new Function0(this) { // from class: b1d
            public final /* synthetic */ TeamChatActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                boolean z = false;
                TeamChatActivity teamChatActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = TeamChatActivity.p;
                        Intent intent = teamChatActivity.getIntent();
                        return Boolean.valueOf(intent != null && intent.getBooleanExtra("showReport", false));
                    default:
                        int i5 = TeamChatActivity.p;
                        Intent intent2 = teamChatActivity.getIntent();
                        if (intent2 != null && !intent2.getBooleanExtra("showInput", true)) {
                            z = true;
                        }
                        return Boolean.valueOf(!z);
                }
            }
        });
        this.l = new ArrayList();
        this.m = registerForActivityResult(new tg(1), new d1d(this, i2));
        this.n = new i1d(this);
    }

    public static final void d1(TeamChatActivity teamChatActivity, String str, Bundle bundle) {
        String string = bundle.getString("ChatThanksMessageFragment_TYPE");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != 56914665) {
                if (iHashCode == 833118982 && string.equals("ChatThanksMessageFragment_TYPE_SET")) {
                    teamChatActivity.m.a(new Intent(teamChatActivity, MessageSettingActivity.class));
                    return;
                }
                return;
            }
            if (string.equals("ChatThanksMessageFragment_TYPE_TEXT")) {
                String string2 = bundle.getString("text");
                String string3 = bundle.getString("messageId");
                PersonalChatPresenter mvpPresenter = teamChatActivity.getMvpPresenter();
                String str2 = ((BaseMvpMessageActivity) teamChatActivity).sessionId;
                str2.getClass();
                mvpPresenter.teamGiftThank(str2, string3, string2);
            }
        }
    }

    public static final void o1(TeamChatActivity teamChatActivity, jg jgVar) {
        jgVar.getClass();
        Intent data = jgVar.getData();
        MessageSettingBean messageSettingBean = data != null ? (MessageSettingBean) data.getParcelableExtra("data") : null;
        MessageSettingBean messageSettingBean2 = messageSettingBean != null ? messageSettingBean : null;
        teamChatActivity.k = messageSettingBean2;
        ((BaseMvpMessageActivity) teamChatActivity).messageFragment.updateMessageSetting(messageSettingBean2);
    }

    public final void B3() {
        FamilyInfoBean familyInfoBean = this.f;
        if (familyInfoBean != null) {
            Intent intentPutExtra = new Intent(this, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_FAMILY_SHARE()).putExtra("dataJson", JsonParser.toJson(familyInfoBean)).putExtra("eventId", FirebaseEventId.Chat_Click_share_recent);
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    public final void E3() {
        FamilyInfoBean familyInfoBean = this.f;
        if (familyInfoBean != null) {
            Intent intentPutExtra = new Intent(this, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_FAMILY_SHARE()).putExtra("dataJson", JsonParser.toJson(familyInfoBean)).putExtra("eventId", FirebaseEventId.Chat_share_followers_Send);
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    public final void H5() {
        FamilyInfoBean familyInfoBean = this.f;
        if (familyInfoBean != null) {
            Intent intentPutExtra = new Intent(this, ShareToFriendsActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_FAMILY_SHARE()).putExtra("dataJson", JsonParser.toJson(familyInfoBean)).putExtra("eventId", FirebaseEventId.Chat_share_friends_Send);
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    public final void W0() {
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        if (!appGlobalVariable.canDynamicPost()) {
            DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
            int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
            SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
        } else {
            FamilyInfoBean familyInfoBean = this.f;
            if (familyInfoBean != null) {
                int i = DynamicCreateActivity.J;
                x34.c(this, familyInfoBean, FirebaseEventId.Chat_share_status_updates_Send);
            }
        }
    }

    public final void agreeFamily(NimFamilyInvitedMemberBean nimFamilyInvitedMemberBean, String str, boolean z) {
        nimFamilyInvitedMemberBean.getClass();
        str.getClass();
    }

    public final void cancelTopTeamMessageSuccess(Long l) {
        ((BaseMvpMessageActivity) this).messageFragment.cancelTopMessage(l.longValue());
    }

    public final void checkTeamOperationAnySuccess(Object obj) {
        if (obj != null && (obj instanceof NewFaceInfo)) {
            ((BaseMvpMessageActivity) this).messageFragment.sendFace((NewFaceInfo) obj);
        }
    }

    public final void dealClubManagerInvite(String str, long j, boolean z, String str2) {
        str.getClass();
        str2.getClass();
    }

    public final void familyOperatorFail() {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
    }

    public final void familyOperatorSuccess(long j, int i) {
        TakePhotoFragmentDialog takePhotoFragmentDialog;
        FamilyInfoBean familyInfoBean;
        if (i == du4.f) {
            TakePhotoFragmentDialog takePhotoFragmentDialog2 = this.i;
            if (takePhotoFragmentDialog2 != null) {
                takePhotoFragmentDialog2.dismiss();
            }
        } else if (i == du4.g && (takePhotoFragmentDialog = this.h) != null) {
            takePhotoFragmentDialog.dismiss();
        }
        if (this.o || (familyInfoBean = this.f) == null) {
            return;
        }
        this.o = true;
        getMvpPresenter().getFamilyInfo(familyInfoBean.getFamilyTeamId());
    }

    public final void getAirdropListSuccess(List list) {
        if (list != null) {
            ((BaseMvpMessageActivity) this).messageFragment.updateAirdropList(list);
        }
    }

    public final void getFamilyInfoSuccess(FamilyInfoBean familyInfoBean) {
        this.o = false;
        if (familyInfoBean == null) {
            return;
        }
        this.f = familyInfoBean;
        ((BaseMvpMessageActivity) this).messageFragment.setFamilyState(familyInfoBean);
        r29 r29Var = this.d;
        if (r29Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        r29Var.h.setText(familyInfoBean.getFamilyName());
        getMvpPresenter().getTeamTopMsgList(familyInfoBean.getFamilyTeamId());
    }

    public final void getFamilyMembersSuccess(List list, boolean z) {
        Object next;
        Object next2;
        if (list != null) {
            ArrayList arrayList = this.l;
            arrayList.clear();
            arrayList.addAll(list);
            if (z) {
                ((BaseMvpMessageActivity) this).messageFragment.updateFamilyMembers(arrayList);
            }
            SendGiftDialog sendGiftDialogE = getSupportFragmentManager().E("SendGiftDialog");
            if (sendGiftDialogE instanceof SendGiftDialog) {
                SendGiftDialog sendGiftDialog = sendGiftDialogE;
                ArrayList arrayList2 = sendGiftDialog.f;
                if (sendGiftDialog.isAdded()) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    un3 un3Var = sendGiftDialog.c;
                    if (un3Var == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    GiftFamilyAvatarView giftFamilyAvatarView = un3Var.a;
                    j87 j87Var = giftFamilyAvatarView.a;
                    ArrayList arrayList3 = giftFamilyAvatarView.e;
                    ArrayList arrayList4 = new ArrayList();
                    long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        FamilyMemberBean familyMemberBean = (FamilyMemberBean) it.next();
                        if (currentUid != familyMemberBean.getUid()) { // [ROLE: Self vs Other]
                            MicMemberInfo micMemberInfo = new MicMemberInfo();
                            micMemberInfo.setUid(familyMemberBean.getUid());
                            micMemberInfo.setAvatar(familyMemberBean.getAvatar());
                            micMemberInfo.setNick(familyMemberBean.getNick());
                            micMemberInfo.setErbanNo(familyMemberBean.getErbanNo());
                            micMemberInfo.setOnLine(familyMemberBean.getOnlineStatus() == 1);
                            Iterator it2 = arrayList3.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((MicMemberInfo) next).getUid() != familyMemberBean.getUid());
                            MicMemberInfo micMemberInfo2 = (MicMemberInfo) next;
                            micMemberInfo.setSelect(micMemberInfo2 != null && micMemberInfo2.isSelect());
                            micMemberInfo.setRoomOwner(familyMemberBean.getRoleStatus() == 1);
                            micMemberInfo.setTime(familyMemberBean.getJoinTime());
                            Iterator it3 = arrayList3.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it3.next();
                            } while (((MicMemberInfo) next2).getUid() != familyMemberBean.getUid());
                            MicMemberInfo micMemberInfo3 = (MicMemberInfo) next2;
                            micMemberInfo.setSelectTime(micMemberInfo3 != null ? micMemberInfo3.getSelectTime() : 0L);
                            arrayList4.add(micMemberInfo);
                        }
                    }
                    arrayList3.clear();
                    arrayList3.addAll(arrayList4);
                    giftFamilyAvatarView.K();
                    if (arrayList3.isEmpty()) {
                        j87Var.b.setVisibility(8);
                        CommonViewExtKt.setGone(giftFamilyAvatarView);
                    } else {
                        if (arrayList3.size() == 1) {
                            j87Var.b.setVisibility(8);
                        } else {
                            j87Var.b.setVisibility(0);
                        }
                        GiftFamilyAvatarAdapter giftFamilyAvatarAdapter = giftFamilyAvatarView.b;
                        if (giftFamilyAvatarAdapter != null) {
                            giftFamilyAvatarAdapter.setNewData(arrayList3);
                        }
                        CommonViewExtKt.setVisible(giftFamilyAvatarView);
                    }
                }
            }
            AppGlobalVariable.INSTANCE.updateTeamMemberInfo(list);
        }
    }

    public final void getMessageSettingSuccess(MessageSettingBean messageSettingBean) {
        ((BaseMvpMessageActivity) this).messageFragment.updateMessageSetting(messageSettingBean);
        this.k = messageSettingBean;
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

    public final void getTeamTopMsgListSuccess(List list) {
        FamilyInfoBean familyInfoBean;
        Pair pair;
        List<FamilyTopMessageBean> listJ0 = list != null ? CollectionsKt.j0(list, new ho6(22)) : null;
        FamilyInfoBean familyInfoBean2 = this.f;
        boolean z = true;
        if ((familyInfoBean2 == null || familyInfoBean2.getRoleStatus() != 1) && ((familyInfoBean = this.f) == null || familyInfoBean.getRoleStatus() != 2)) {
            z = false;
        }
        r29 r29Var = this.d;
        if (r29Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        FamilyTopMessageView familyTopMessageView = r29Var.a;
        q2c q2cVar = familyTopMessageView.a;
        if (listJ0 != null) {
            q2cVar.clear();
            ArrayList arrayList = new ArrayList(z42.o(listJ0, 10));
            for (FamilyTopMessageBean familyTopMessageBean : listJ0) {
                int msgType = familyTopMessageBean.getMsgType();
                if (msgType == FamilyTopMessageBean.TYPE_TEXT) {
                    pair = new Pair(familyTopMessageView.getContext().getString(R.string.string22, new Object[]{ric.h("[", familyTopMessageBean.getNick(), "]"), familyTopMessageBean.getContent()}), R.mipmap.ic_family_top_msg_text);
                } else if (msgType == FamilyTopMessageBean.TYPE_IMAGE) {
                    pair = new Pair(familyTopMessageView.getContext().getString(R.string.string22, new Object[]{ric.h("[", familyTopMessageBean.getNick(), "]"), ric.h("[", familyTopMessageView.getContext().getString(R.string.msg_type_image), "]")}), R.mipmap.ic_family_top_msg_image);
                } else if (msgType == FamilyTopMessageBean.TYPE_LINK) {
                    pair = new Pair(familyTopMessageView.getContext().getString(R.string.string22, new Object[]{ric.h("[", familyTopMessageBean.getNick(), "]"), ric.h("[", familyTopMessageView.getContext().getString(R.string.dynamic_link), "]")}), R.mipmap.ic_family_top_msg_link);
                } else if (msgType == FamilyTopMessageBean.TYPE_LIVE) {
                    pair = new Pair(familyTopMessageView.getContext().getString(R.string.string22, new Object[]{ric.h("[", familyTopMessageBean.getNick(), "]"), ric.h("[", familyTopMessageView.getContext().getString(R.string.family_message_top_live), "]")}), R.mipmap.ic_family_top_msg_live);
                } else if (msgType == FamilyTopMessageBean.TYPE_GIFT) {
                    pair = new Pair(familyTopMessageView.getContext().getString(R.string.string22, new Object[]{ric.h("[", familyTopMessageBean.getNick(), "]"), ric.h("[", familyTopMessageView.getContext().getString(R.string.gift), "]")}), R.mipmap.ic_family_top_msg_gift);
                } else {
                    pair = msgType == FamilyTopMessageBean.TYPE_FACE ? new Pair(familyTopMessageView.getContext().getString(R.string.string22, new Object[]{ric.h("[", familyTopMessageBean.getNick(), "]"), ric.h("[", familyTopMessageView.getContext().getString(R.string.dynamic_sort_face), "]")}), R.mipmap.ic_family_top_msg_face) : new Pair(familyTopMessageView.getContext().getString(R.string.string22, new Object[]{ric.h("[", familyTopMessageBean.getNick(), "]"), ric.h("[", familyTopMessageBean.getContent(), "]")}), R.mipmap.ic_family_top_msg_text);
                }
                arrayList.add(new bu4((String) pair.getFirst(), ((Number) pair.getSecond()).intValue(), familyTopMessageBean.getMessageServerId()));
            }
            q2cVar.addAll(arrayList);
            familyTopMessageView.b.setValue(Boolean.valueOf(z));
        }
        ((BaseMvpMessageActivity) this).messageFragment.updateTopMsgList(listJ0);
    }

    public final SessionTypeEnum initSessionType() {
        return SessionTypeEnum.Team;
    }

    public final void initiate() {
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        int i = 1;
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new TeamChatActivity$initiate$$inlined$observeRoomEvent$1(-2L, null, this), 1, (Object) null);
        int i2 = 2;
        getSupportFragmentManager().g0("TeamAirdropOpenDialog_RESULT", this, new d1d(this, i2));
        getSupportFragmentManager().g0("SendGiftDialog_RESULT", this, new d1d(this, 3));
        int i3 = 4;
        getSupportFragmentManager().g0("MessageFragment_RESULT", this, new d1d(this, i3));
        BaseApplication.INSTANCE.getViewModel(AppViewModel.class).getDotList().e(this, new qc0(24, new c1d(this, i3)));
        this.c = registerForActivityResult(new tg(1), new d1d(this, 5));
        r29 r29Var = this.d;
        if (r29Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        r29Var.f.setOnBackBtnListener(new View.OnClickListener() { // from class: f1d
            public final void onClick(View view) {
                int i4 = TeamChatActivity.p;
                this.a.finish();
            }
        });
        r29 r29Var2 = this.d;
        if (r29Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = r29Var2.b;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new g1d(appCompatImageView, this));
        }
        r29 r29Var3 = this.d;
        if (r29Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView2 = r29Var3.e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new h1d(appCompatImageView2, this));
        }
        r29 r29Var4 = this.d;
        if (r29Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(r29Var4.c, ((Boolean) this.g.getValue()).booleanValue());
        r29 r29Var5 = this.d;
        if (r29Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int i4 = 0;
        CommonViewExtKt.setOneClickListener(r29Var5.c, new c1d(this, i4));
        r29 r29Var6 = this.d;
        if (r29Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(r29Var6.d, new c1d(this, i));
        ((TeamService) NIMClient.getService(TeamService.class)).queryTeam(((BaseMvpMessageActivity) this).sessionId).setCallback(new nr4(this, i));
        NimUIKit.INSTANCE.set_delegate(this);
        NimUIKit.setMsgRevokeFilter(new d5a(7));
        CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new TeamChatActivity$initInitTip$1(this, null), 1, (Object) null);
        getSupportFragmentManager().g0("ChatThanksMessageFragment_RESULT", this, new d1d(this, i4));
        getMvpPresenter().getMessageSetting();
        ((V2NIMTeamService) NIMClient.getService(V2NIMTeamService.class)).addTeamListener(this.n);
        r29 r29Var7 = this.d;
        if (r29Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        r29Var7.a.setCancelTopClickCallBack(new c1d(this, i2));
        r29 r29Var8 = this.d;
        if (r29Var8 != null) {
            r29Var8.a.setGoTopClickCallBack(new Function1() { // from class: com.wooya.mobile.room.avroom.activity.a
                public final Object invoke(Object obj) {
                    long jLongValue = ((Long) obj).longValue();
                    int i5 = TeamChatActivity.p;
                    TeamChatActivity teamChatActivity = this.a;
                    CoroutineScopeExtKt.launchIo$default(c.a(teamChatActivity), (dp2) null, new TeamChatActivity$initiate$16$1(jLongValue, teamChatActivity, null), 1, (Object) null);
                    return Unit.a;
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void joinClub(long j, String str) {
        str.getClass();
    }

    public final void onDestroy() {
        r29 r29Var = this.d;
        if (r29Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        r29Var.a.setCancelTopClickCallBack(null);
        r29 r29Var2 = this.d;
        if (r29Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        r29Var2.a.setGoTopClickCallBack(null);
        ((V2NIMTeamService) NIMClient.getService(V2NIMTeamService.class)).removeTeamListener(this.n);
        NimUIKit.setMsgRevokeFilter((MsgRevokeFilter) null);
        ug ugVar = this.c;
        if (ugVar != null) {
            ugVar.b();
        }
        super.onDestroy();
    }

    public final void onPause() {
        NimUIKit.INSTANCE.set_delegate((PersonalChatDelegate) null);
        super/*com.netease.nim.uikit.base.BaseNimMvpActivity*/.onPause();
    }

    public final void onResume() {
        super/*com.netease.nim.uikit.base.BaseNimMvpActivity*/.onResume();
        NimUIKit.INSTANCE.set_delegate(this);
    }

    public final void personalChatDelegateCheckSendImage(int i) {
        PersonalChatPresenter mvpPresenter = getMvpPresenter();
        FamilyInfoBean familyInfoBean = this.f;
        mvpPresenter.checkTeamImagePermission(i, familyInfoBean != null ? String.valueOf(familyInfoBean.getFamilyTeamId()) : null);
    }

    public void personalChatDelegateCheckVoice(View view) {
        view.getClass();
        if (!uhf.w(this, new String[]{"android.permission.RECORD_AUDIO"})) {
            uhf.M(this, getString(R.string.ask_again), 999, new String[]{"android.permission.RECORD_AUDIO"});
            return;
        }
        PersonalChatPresenter mvpPresenter = getMvpPresenter();
        FamilyInfoBean familyInfoBean = this.f;
        mvpPresenter.checkTeamOperationVoice(view, familyInfoBean != null ? String.valueOf(familyInfoBean.getFamilyTeamId()) : null);
    }

    public final void personalChatDelegateEnterAgency(long j) {
        Router.startCommonWebViewActivity(this, BaseUrl.ANCHOR_AUTHENTICATION);
    }

    public final void personalChatDelegateInputPanel(View view, String str) {
        getMvpPresenter().getCheckBlacklist(view, str);
    }

    public final void personalChatDelegateInviteAgencySelected(long j, long j2, IMMessage iMMessage) {
        iMMessage.getClass();
        getDialogManager().m(getString(R.string.join_guild_tips), true, new hg2(this, j, iMMessage, 8));
    }

    public final void personalChatDelegateTextOperation(View view, String str, String str2) {
        PersonalChatPresenter mvpPresenter = getMvpPresenter();
        FamilyInfoBean familyInfoBean = this.f;
        mvpPresenter.checkTeamOperation(view, familyInfoBean != null ? String.valueOf(familyInfoBean.getFamilyTeamId()) : null, str2, "send_text");
    }

    public final void refreshLocalMessageList() {
        MessageFragment messageFragment = ((BaseMvpMessageActivity) this).messageFragment;
        if (messageFragment != null) {
            messageFragment.refreshMessageList();
        }
    }

    public final View setContentView() {
        r29 r29VarInflate = r29.inflate(getLayoutInflater());
        r29VarInflate.getClass();
        this.d = r29VarInflate;
        View root = r29VarInflate.getRoot();
        root.getClass();
        return root;
    }

    public final void showGiftDialog(String str, int i) {
        str.getClass();
        FamilyInfoBean familyInfoBean = this.f;
        if (familyInfoBean != null) {
            long familyTeamId = familyInfoBean.getFamilyTeamId();
            ArrayList arrayList = this.l;
            arrayList.getClass();
            SendGiftDialog sendGiftDialog = new SendGiftDialog();
            Bundle bundleD = pze.d(0L, "uid");
            bundleD.putLong("familyTeamId", familyTeamId);
            bundleD.putInt("showGift", i);
            bundleD.putInt("showType", 3);
            bundleD.putParcelableArrayList("members", new ArrayList(arrayList));
            sendGiftDialog.setArguments(bundleD);
            a0 supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            sendGiftDialog.show(supportFragmentManager, "SendGiftDialog");
        }
    }

    public final void showGiftThanks(String str) {
        String thankReplyContent;
        str.getClass();
        MessageSettingBean messageSettingBean = this.k;
        if (messageSettingBean == null || (thankReplyContent = messageSettingBean.getThankReplyContent()) == null) {
            thankReplyContent = UiStateKt.toastDefault;
        }
        List jsonList = JsonParser.parseJsonList(thankReplyContent, String.class);
        MessageSettingBean messageSettingBean2 = this.k;
        if (messageSettingBean2 == null || messageSettingBean2.getThankReplyStatus() != 1) {
            jsonList = null;
        }
        Bundle bundleE = zk3.e("text", UiStateKt.toastDefault, "messageId", str);
        bundleE.putStringArrayList("quickTextList", jsonList instanceof ArrayList ? (ArrayList) jsonList : null);
        ChatThanksMessageFragment chatThanksMessageFragment = new ChatThanksMessageFragment();
        chatThanksMessageFragment.setArguments(bundleE);
        chatThanksMessageFragment.show(getSupportFragmentManager(), "ChatThanksMessageFragment");
    }

    public final void showTeamAirdropDialog() {
        FamilyInfoBean familyInfoBean = this.f;
        if (familyInfoBean != null) {
            Bundle bundleD = pze.d(familyInfoBean.getFamilyTeamId(), "teamId");
            TeamAirdropDialog teamAirdropDialog = new TeamAirdropDialog();
            teamAirdropDialog.setArguments(bundleD);
            teamAirdropDialog.show(getSupportFragmentManager(), "TeamAirdropDialog");
        }
    }

    public final void N2() {
    }

    public final void showVipDialog() {
    }

    public final void checkUserOperationResult(boolean z, String str) {
    }
}