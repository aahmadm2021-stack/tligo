package com.wooya.mobile.room.avroom.fragment.video;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.screen.ConstraintRootView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.gift.IGiftCore;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomVideoTeamPkData;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.room.bean.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseDialogFragment;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.activity.VideoRoomSettingActivity;
import com.wooya.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog;
import com.wooya.mobile.room.avroom.widget.anim.RightEnterLeftOutAnimLayout;
import com.wooya.mobile.room.avroom.widget.enter.ClearScreenPointView;
import com.wooya.mobile.room.avroom.widget.enter.ComingMsgView;
import com.wooya.mobile.room.avroom.widget.enter.LoadTransitionView;
import com.wooya.mobile.room.avroom.widget.enter.LoadTransitionView$bindRoom$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.widget.gift.GiftLazyView;
import com.wooya.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.wooya.mobile.room.avroom.widget.lucky.BlessingBigView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyCountDownView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.wooya.mobile.room.avroom.widget.micro.NewVideoMicroView;
import com.wooya.mobile.room.avroom.widget.micro.NewVideoMicroView$bindRoom$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.widget.micro.TeamPkDetailView;
import com.wooya.mobile.room.avroom.widget.micro.view.AudioRoomPropLayout;
import com.wooya.mobile.room.avroom.widget.msg.MessageView;
import com.wooya.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.wooya.mobile.room.avroom.widget.pk.PkDetailInfoView;
import com.wooya.mobile.room.avroom.widget.pk.PkPageDetailView;
import com.wooya.mobile.room.avroom.widget.pk.PkResultView;
import com.wooya.mobile.room.avroom.widget.pk.PkResultView$bindRoom$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.wooya.mobile.room.avroom.widget.room.ShareResultView;
import com.wooya.mobile.room.avroom.widget.room.VideoEmojiClickLayout;
import com.wooya.mobile.room.avroom.widget.room.VideoEmojiShowLayout;
import com.wooya.mobile.room.avroom.widget.tip.RoomNotifyTipLayout;
import com.wooya.mobile.room.avroom.widget.wishgift.WishGiftListRoomView;
import com.wooya.mobile.room.avroom.widget.wishgift.WishGiftTargetRoomView;
import com.wooya.mobile.room.blindbox.FloatBlindBoxView;
import com.wooya.mobile.room.dialog.LianMicroApplyDialog;
import com.wooya.mobile.room.dialog.LianMicroCloseDialog;
import com.wooya.mobile.room.dialog.LianMicroWaitDialog;
import com.wooya.mobile.room.gift.widget.GiftComboMissionTipBannerLayout;
import com.wooya.mobile.room.gift.widget.GiftSendComboMissionView;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyView;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyViewPager;
import com.wooya.mobile.room.model.EnterFailCode;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.wooya.mobile.room.sticker.view.VideoStickerLayout;
import com.wooya.mobile.ui.widget.drag.DragView;
import defpackage.b12;
import defpackage.e5e;
import defpackage.gs7;
import defpackage.hx0;
import defpackage.jh5;
import defpackage.wjb;
import defpackage.y6e;
import defpackage.z6e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Co-Host / Slave
 * Detected Roles: Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, PK Team Leader vs Challenger
 * Domain Role Signals: isRoomOwner, micPosition, TeamPkDetailView
 * Key Role Branches:
 *   - L660 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner(j) && i == 2 && i2 == 2) {
 *   - L930 [Host / Master / Slave]: if (!AvRoomDataManager.get().isRoomOwner() && Build.VERSION.SDK_INT >= 26 && (activity = getActi
 */
public final class VideoRoomSlaveDetailsFragment extends Hilt_VideoRoomSlaveDetailsFragment<jh5> implements e5e, wjb, w46 {
    public String V0;
    public BaseDialogFragment a1;
    public final String k0 = "VideoRoomSlaveDetailsFragment";
    public final WeakReferenceDelegate k1 = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] x1 = {new MutablePropertyReference1Impl(VideoRoomSlaveDetailsFragment.class, "_clearScreenHelper", "get_clearScreenHelper()Lcom/juxiao/screen/ClearScreenHelper;", 0)};
    public static final dw9 v1 = new dw9(9);

    @Override // defpackage.e5e
    public final void A6() {
        RoomQueueInfo roomQueueMemberInfoByAccount;
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jh5) y9eVar).k.setupEnterTransitionView(false);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        LoadTransitionView loadTransitionView = ((jh5) y9eVar2).t;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        LoadTransitionView.K(loadTransitionView, context, false, 4);
        PkPageDetailView pkPageDetailViewA = a9().a(P8());
        if (pkPageDetailViewA == null || AvRoomDataManager.get().hasNoMemberInPk() || (roomQueueMemberInfoByAccount = AvRoomDataManager.get().getRoomQueueMemberInfoByAccount("0")) == null) {
            return;
        }
        RoomMicInfo roomMicInfo = roomQueueMemberInfoByAccount.mRoomMicInfo;
        if (roomMicInfo == null || ((roomMicInfo.getPosition() != -1 && roomQueueMemberInfoByAccount.mRoomMicInfo.getPosition() != 1) || roomQueueMemberInfoByAccount.mChatRoomMember == null)) {
            roomQueueMemberInfoByAccount = null;
        }
        if (roomQueueMemberInfoByAccount != null) {
            IMChatRoomMember iMChatRoomMember = roomQueueMemberInfoByAccount.mChatRoomMember;
            iMChatRoomMember.getClass();
            int position = roomQueueMemberInfoByAccount.mRoomMicInfo.getPosition();
            j97 j97Var = pkPageDetailViewA.c;
            if (position == -1) {
                PkDetailInfoView pkDetailInfoView = j97Var.f;
                String account = iMChatRoomMember.getAccount();
                account.getClass();
                pkDetailInfoView.O(2, account, iMChatRoomMember.getAvatar(), iMChatRoomMember.getNick());
                return;
            }
            PkDetailInfoView pkDetailInfoView2 = j97Var.e;
            String account2 = iMChatRoomMember.getAccount();
            account2.getClass();
            pkDetailInfoView2.O(2, account2, iMChatRoomMember.getAvatar(), iMChatRoomMember.getNick());
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyBagFloatView A7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).u;
    }

    public final void B5() {
        AvRoomDataManager.get().setNotClearScreen(true);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyCountDownView B7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).w;
    }

    @Override // defpackage.wjb
    public final void C0() {
        getMvpPresenter().h("exit room -- feeRoomRecharged onExitRoom");
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub C7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).V;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub D7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).W;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub E7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).X;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyPoundView F7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).v;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageGiftNotifyView G7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).x;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageGiftNotifyViewPager H7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).y;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageView I7() {
        jh5 jh5Var = (jh5) this.i;
        if (jh5Var != null) {
            return jh5Var.z;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.micro.a J7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).A;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewGroup L8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).l;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final RoomNotifyTipLayout M7() {
        jh5 jh5Var = (jh5) this.i;
        if (jh5Var != null) {
            return jh5Var.B;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final DrawableTextView M8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).K;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final TextView N7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).M;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub N8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).Y;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ShareResultView O7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).G;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final VideoOnlineMembersView O8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).C;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final View P7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).H;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub P8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).Z;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final DrawableTextView Q8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).J;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final RecycledImageView R8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).r;
    }

    public final void S3() {
        if (this.i == null) {
            return;
        }
        b12 b12VarY8 = Y8();
        ClearScreenPointView clearScreenPointView = (ClearScreenPointView) b12VarY8.a.getValue(b12VarY8, b12.b[0]);
        if (clearScreenPointView != null) {
            clearScreenPointView.I();
        }
        AvRoomDataManager.get().setNotClearScreen(false);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub S8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).a0;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final RecycledImageView T8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).s;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final TeamPkDetailView U8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).I;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final VideoStickerLayout V8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).b0;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final WishGiftListRoomView W8() {
        jh5 jh5Var = (jh5) this.i;
        if (jh5Var != null) {
            return jh5Var.c0;
        }
        return null;
    }

    @Override // defpackage.h76
    public final void X1() {
        if (getMvpPresenter().i() == null) {
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jh5) y9eVar).c.O();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final boolean X7() {
        if (!isResumed()) {
            return false;
        }
        if (Q7().d()) {
            Q7().c();
            return true;
        }
        n8();
        return true;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final WishGiftTargetRoomView X8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).d0;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Y7(GiftReceiveInfo giftReceiveInfo) {
        if (!AvRoomVideoTeamPkData.INSTANCE.isInPK()) {
            MicroUserInfoView microUserInfoViewA = Z8().a();
            View avatarView = microUserInfoViewA != null ? microUserInfoViewA.getAvatarView() : null;
            if (avatarView != null) {
                y9e y9eVar = this.i;
                y9eVar.getClass();
                ((jh5) y9eVar).b.b(giftReceiveInfo.getGiftInfo(), null, avatarView);
                return;
            }
            return;
        }
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        View viewO = ((jh5) y9eVar2).A.o(giftReceiveInfo.getTargetUid());
        if (viewO != null) {
            y9e y9eVar3 = this.i;
            y9eVar3.getClass();
            AudioRoomPropLayout audioRoomPropLayout = ((jh5) y9eVar3).b;
            GiftInfo giftInfo = giftReceiveInfo.getGiftInfo();
            y9e y9eVar4 = this.i;
            y9eVar4.getClass();
            audioRoomPropLayout.b(giftInfo, ((jh5) y9eVar4).A.o(giftReceiveInfo.getUid()), viewO);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Z6(long j) {
        super.Z6(j);
        y9e y9eVar = this.i;
        y9eVar.getClass();
        LoadTransitionView loadTransitionView = ((jh5) y9eVar).t;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        np2 np2VarD = ep.D(loadTransitionView);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD, (dp2) null, new LoadTransitionView$bindRoom$$inlined$observeRoomEvent$1(j, null, loadTransitionView), 1, (Object) null);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        NewVideoMicroView newVideoMicroView = ((jh5) y9eVar2).A;
        np2 np2VarD2 = ep.D(newVideoMicroView);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD2, (dp2) null, new NewVideoMicroView$bindRoom$$inlined$observeRoomEvent$1(j, null, newVideoMicroView, j), 1, (Object) null);
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        PkResultView pkResultView = ((jh5) y9eVar3).D;
        np2 np2VarD3 = ep.D(pkResultView);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD3, (dp2) null, new PkResultView$bindRoom$$inlined$observeRoomEvent$1(j, null, pkResultView), 1, (Object) null);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Z7(GiftReceiveInfo giftReceiveInfo) {
        if (!AvRoomVideoTeamPkData.INSTANCE.isInPK()) {
            MicroUserInfoView microUserInfoViewA = Z8().a();
            View avatarView = microUserInfoViewA != null ? microUserInfoViewA.getAvatarView() : null;
            if (avatarView != null) {
                y9e y9eVar = this.i;
                y9eVar.getClass();
                ((jh5) y9eVar).b.b(giftReceiveInfo.getGiftInfo(), null, avatarView);
                return;
            }
            return;
        }
        List<Long> targetUids = giftReceiveInfo.getTargetUids();
        if (targetUids != null) {
            for (Long l : targetUids) {
                y9e y9eVar2 = this.i;
                y9eVar2.getClass();
                NewVideoMicroView newVideoMicroView = ((jh5) y9eVar2).A;
                l.getClass();
                View view = (View) newVideoMicroView.g.get(l);
                if (view != null) {
                    y9e y9eVar3 = this.i;
                    y9eVar3.getClass();
                    AudioRoomPropLayout audioRoomPropLayout = ((jh5) y9eVar3).b;
                    GiftInfo giftInfo = giftReceiveInfo.getGiftInfo();
                    y9e y9eVar4 = this.i;
                    y9eVar4.getClass();
                    audioRoomPropLayout.b(giftInfo, ((jh5) y9eVar4).A.o(giftReceiveInfo.getUid()), view);
                }
            }
        }
    }

    @Override // defpackage.wjb
    public final void a0(int i) {
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI != null && roomInfoI.isOpenFeeRoom()) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
            long j = this.L;
            com.wooya.mobile.room.model.a aVarL = mvpPresenter.l();
            ArrayList arrayListD = y42.d(new Long[]{Long.valueOf(j)});
            long jCurrentTimeMillis = System.currentTimeMillis();
            hx0 hx0Var = new hx0(mvpPresenter, 0);
            RoomInfo roomInfoI2 = com.wooya.mobile.room.model.a.i();
            if (roomInfoI2 != null) {
                aVarL.s(roomInfoI2.getRoomId(), roomInfoI2.getUid(), roomInfoI2.getType(), i, arrayListD, 1, jCurrentTimeMillis, 1L, 1L, false, (String) null, UiStateKt.toastDefault, UiStateKt.toastDefault, true, hx0Var);
            }
        }
    }

    @Override // defpackage.h76
    public final void a4(GiftInfo giftInfo) {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        LoadTransitionView loadTransitionView = ((jh5) y9eVar).t;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        loadTransitionView.L(context, true);
        com.tongdaxing.erban.lib_stream.a.a.w(true);
        mu9 mu9Var = SendFeeRoomGiftDialog.o;
        long j = this.b;
        int giftId = giftInfo.getGiftId();
        String giftUrl = giftInfo.getGiftUrl();
        giftUrl.getClass();
        int goldPrice = giftInfo.getGoldPrice();
        mu9Var.getClass();
        SendFeeRoomGiftDialog sendFeeRoomGiftDialogB = mu9.b(j, giftId, goldPrice, giftUrl);
        sendFeeRoomGiftDialogB.h.setValue(sendFeeRoomGiftDialogB, SendFeeRoomGiftDialog.p[0], this);
        showDialogFragment(sendFeeRoomGiftDialogB);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void b8(boolean z) {
        super.b8(z);
        y9e y9eVar = this.i;
        if (z) {
            y9eVar.getClass();
            CommonViewExtKt.setGone(((jh5) y9eVar).E);
        } else {
            y9eVar.getClass();
            CommonViewExtKt.setVisible(((jh5) y9eVar).E);
        }
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void c8(RoomInfo roomInfo, boolean z) {
        super.c8(roomInfo, false);
        if (this.g) {
            return;
        }
        boolean zIsOuterTube = getMvpPresenter().isOuterTube();
        boolean zIsOpenFeeRoom = roomInfo.isOpenFeeRoom();
        boolean z2 = roomInfo.getEnterRoomGift() != null;
        boolean paidRoomTicketsState = AvRoomDataManager.get().getPaidRoomTicketsState();
        boolean z3 = zIsOuterTube || !roomInfo.isPaidRoomTicketState();
        StringBuilder sbW = zk3.w(zIsOuterTube, zIsOpenFeeRoom, "checkFeeRoomStatus --> outerTube : ", ",isOpenFeeRoom：", ", has enterRoomGiftInfo:");
        gs7.z(sbW, z2, ",getPaidRoomTicketsState:", paidRoomTicketsState, ",showDialog:");
        sbW.append(z3);
        wt6.Y(this.k0, sbW.toString(), new long[]{200, 701});
        if (!zIsOuterTube && roomInfo.isPaidRoomTicketState()) {
            y9e y9eVar = this.i;
            y9eVar.getClass();
            LoadTransitionView loadTransitionView = ((jh5) y9eVar).t;
            Context context = ((BaseMvpFragment) this).mContext;
            context.getClass();
            loadTransitionView.L(context, true);
            com.tongdaxing.erban.lib_stream.a.a.w(true);
            GiftInfo enterRoomGift = roomInfo.getEnterRoomGift();
            mu9 mu9Var = SendFeeRoomGiftDialog.o;
            long j = this.b;
            int giftId = enterRoomGift.getGiftId();
            String giftUrl = enterRoomGift.getGiftUrl();
            giftUrl.getClass();
            int goldPrice = enterRoomGift.getGoldPrice();
            mu9Var.getClass();
            SendFeeRoomGiftDialog sendFeeRoomGiftDialogB = mu9.b(j, giftId, goldPrice, giftUrl);
            sendFeeRoomGiftDialogB.h.setValue(sendFeeRoomGiftDialogB, SendFeeRoomGiftDialog.p[0], this);
            showDialogFragment(sendFeeRoomGiftDialogB);
        }
        b12 b12VarY8 = Y8();
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        b12VarY8.a(((jh5) y9eVar2).S);
        X1();
        if (AvRoomDataManager.get().isRoomOwnerBackground()) {
            y9e y9eVar3 = this.i;
            y9eVar3.getClass();
            ((jh5) y9eVar3).k.setupEnterTransitionView(false);
        }
        y9e y9eVar4 = this.i;
        y9eVar4.getClass();
        TextView textView = ((jh5) y9eVar4).L;
        Locale locale = Locale.US;
        String string = getResources().getString(R.string.me_user_id);
        string.getClass();
        textView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Long.valueOf(roomInfo.getErbanNo())}, 1)));
        this.g = true;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void d7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        a9b.e(((jh5) y9eVar).q, "roomGift/ic_room_gift.svga", SvgaLoading.SourceType.ASSET, false, 12);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final void d9() {
        if (!AvRoomDataManager.get().isVideoLiveRoom() || (!AvRoomVideoTeamPkData.INSTANCE.isInPK() && !AvRoomDataManager.get().isStaredPkState())) {
            getMvpPresenter().L(true);
            return;
        }
        String string = getString(R.string.anchor_reject_connect_line);
        LianMicroCloseDialog lianMicroCloseDialog = new LianMicroCloseDialog();
        Bundle bundle = new Bundle();
        bundle.putString("MESSAGE", string);
        lianMicroCloseDialog.setArguments(bundle);
        showDialogFragment(lianMicroCloseDialog);
    }

    @Override // defpackage.u66
    public final void e() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        LoadTransitionView loadTransitionView = ((jh5) y9eVar).t;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        loadTransitionView.L(context, false);
        com.tongdaxing.erban.lib_stream.a.a.w(false);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void f8(RoomEvent roomEvent) {
        super.f8(roomEvent);
        if (roomEvent == null || getMvpPresenter() == null) {
            return;
        }
        int event = roomEvent.getEvent();
        boolean z = false;
        if (event == 4 || event == 6) {
            getMvpPresenter().getClass();
            VideoRoomDetailPresenter.k0(false);
            return;
        }
        if (event == 41) {
            VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
            BaseDialogFragment baseDialogFragment = this.a1;
            if (baseDialogFragment != null && baseDialogFragment.a) {
                z = true;
            }
            mvpPresenter.L(z);
            return;
        }
        if (event == 54) {
            roomEvent.isLianMicroAgree();
            String reason_msg = roomEvent.getReason_msg();
            getMvpPresenter().getClass();
            VideoRoomDetailPresenter.k0(false);
            getMvpPresenter().getClass();
            n4();
            X1();
            toast(reason_msg);
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Apply_living_success_v1470);
            return;
        }
        if (event == 66) {
            Bundle renderBundle = roomEvent.getRenderBundle();
            renderBundle.getClass();
            long j = renderBundle.getLong("KEY_UID", 0L);
            int i = renderBundle.getInt("KEY_FRAME_TYPE", 1);
            int i2 = renderBundle.getInt("KEY_RENDER_RESOURCE", 1);
            if (AvRoomDataManager.get().isRoomOwner(j) && i == 2 && i2 == 2) { // [ROLE: Host / Master / Slave]
                y9e y9eVar = this.i;
                y9eVar.getClass();
                ((jh5) y9eVar).k.setupEnterTransitionView(false);
                y9e y9eVar2 = this.i;
                y9eVar2.getClass();
                LoadTransitionView loadTransitionView = ((jh5) y9eVar2).t;
                Context context = ((BaseMvpFragment) this).mContext;
                context.getClass();
                LoadTransitionView.K(loadTransitionView, context, false, 4);
                return;
            }
            return;
        }
        if (event != 76) {
            if (event == 91) {
                toast(getString(R.string.loading_failed));
                getMvpPresenter().h("exit room -- AGORA_VIDEO_RENDER_ERROR");
                return;
            }
            if (event != 187) {
                return;
            }
            int giftId = roomEvent.getGiftId();
            UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
            if (currentUserInfo != null ? currentUserInfo.isOuterTube() : true) {
                return;
            }
            RoomInfo roomInfoI = getMvpPresenter().i();
            GiftInfo giftInfoFindGiftInfoById = fo2.c(IGiftCore.class).findGiftInfoById(giftId);
            if (giftInfoFindGiftInfoById == null || roomInfoI == null) {
                return;
            }
            roomInfoI.setEnterRoomGift(giftInfoFindGiftInfoById);
            roomInfoI.setFeeRoomStatus(1);
            getMvpPresenter().I(roomInfoI, giftInfoFindGiftInfoById);
            return;
        }
        UserInfo currentUserInfo2 = getMvpPresenter().getCurrentUserInfo();
        if (currentUserInfo2 != null ? currentUserInfo2.isOuterTube() : true) {
            return;
        }
        RoomInfo roomInfoI2 = getMvpPresenter().i();
        GiftInfo giftInfoFindGiftInfoById2 = fo2.c(IGiftCore.class).findGiftInfoById(roomEvent.getGiftId());
        if (giftInfoFindGiftInfoById2 == null || roomInfoI2 == null) {
            return;
        }
        roomInfoI2.setEnterRoomGift(giftInfoFindGiftInfoById2);
        roomInfoI2.setFeeRoomStatus(roomEvent.getStatus());
        if (roomInfoI2.isOpenFeeRoom()) {
            getMvpPresenter().I(roomInfoI2, giftInfoFindGiftInfoById2);
            return;
        }
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        LoadTransitionView loadTransitionView2 = ((jh5) y9eVar3).t;
        Context context2 = ((BaseMvpFragment) this).mContext;
        context2.getClass();
        loadTransitionView2.L(context2, false);
        com.tongdaxing.erban.lib_stream.a.a.w(false);
    }

    @co2(coreClientClass = IRoomCoreClient.class)
    public final void feeRoomRecharged(boolean z) {
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI == null || !roomInfoI.isOpenFeeRoom() || roomInfoI.getEnterRoomGift() == null) {
            return;
        }
        GiftInfo enterRoomGift = roomInfoI.getEnterRoomGift();
        if (!z) {
            i();
            return;
        }
        mu9 mu9Var = SendFeeRoomGiftDialog.o;
        long j = this.b;
        int giftId = enterRoomGift.getGiftId();
        String giftUrl = enterRoomGift.getGiftUrl();
        giftUrl.getClass();
        int goldPrice = enterRoomGift.getGoldPrice();
        mu9Var.getClass();
        SendFeeRoomGiftDialog sendFeeRoomGiftDialogB = mu9.b(j, giftId, goldPrice, giftUrl);
        sendFeeRoomGiftDialogB.h.setValue(sendFeeRoomGiftDialogB, SendFeeRoomGiftDialog.p[0], this);
        showDialogFragment(sendFeeRoomGiftDialogB);
    }

    @Override // defpackage.h76
    public final void g0(LianMicroStatusInfo lianMicroStatusInfo) {
        BaseDialogFragment baseDialogFragment;
        lianMicroStatusInfo.getClass();
        n4();
        int status = lianMicroStatusInfo.getStatus();
        if (status == 1) {
            LianMicroApplyDialog lianMicroApplyDialog = new LianMicroApplyDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("status_info", lianMicroStatusInfo);
            lianMicroApplyDialog.setArguments(bundle);
            lianMicroApplyDialog.d = this;
            baseDialogFragment = lianMicroApplyDialog;
        } else if (status != 2) {
            String message = lianMicroStatusInfo.getMessage();
            LianMicroCloseDialog lianMicroCloseDialog = new LianMicroCloseDialog();
            Bundle bundle2 = new Bundle();
            bundle2.putString("MESSAGE", message);
            lianMicroCloseDialog.setArguments(bundle2);
            baseDialogFragment = lianMicroCloseDialog;
        } else {
            LianMicroWaitDialog lianMicroWaitDialog = new LianMicroWaitDialog();
            Bundle bundle3 = new Bundle();
            bundle3.putSerializable("status_info", lianMicroStatusInfo);
            lianMicroWaitDialog.setArguments(bundle3);
            lianMicroWaitDialog.d = this;
            baseDialogFragment = lianMicroWaitDialog;
        }
        this.a1 = baseDialogFragment;
        showDialog(baseDialogFragment);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub g7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).F;
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_video_slave_room_detail;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub h7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).O;
    }

    @Override // defpackage.u66
    public final void i() {
        Bundle bundleH = ep.h(new Pair[]{new Pair("cancelToFinish", Boolean.TRUE)});
        if (isAdded()) {
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            pia.Q(childFragmentManager, true, bundleH);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void initiate() {
        super.initiate();
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        dnd dndVar = new dnd(context, ((jh5) y9eVar).E);
        ConstraintRootView constraintRootView = (ConstraintRootView) dndVar.b;
        if (constraintRootView != null) {
            constraintRootView.setClearSide(1);
        }
        View viewO7 = o7();
        View viewO8 = O8();
        View viewQ8 = Q8();
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        dndVar.c((View[]) Arrays.copyOf(new View[]{viewO7, viewO8, viewQ8, ((jh5) y9eVar2).z, M8(), T8()}, 6));
        dndVar.d = this;
        this.k1.setValue(this, x1[0], dndVar);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final FloatBlindBoxView j7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).d;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub k7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).P;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void k8(int i) {
        super.k8(i);
        if (i == 3) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_room_setting);
            startActivity(new Intent(requireContext(), VideoRoomSettingActivity.class));
            return;
        }
        if (i == 5) {
            getMvpPresenter().h("exit room -- VideoRoomSlaveDetailFragment ROOM_QUIT");
            return;
        }
        if (i == 16) {
            RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
            if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
                return;
            }
            VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
            int position = roomQueueMemberInfoMyself.mRoomMicInfo.getPosition();
            mvpPresenter.getClass();
            IMNetEaseManager.get().downMicroPhoneBySdk(position, (mi1) null);
            return;
        }
        if (i == 10) {
            com.tongdaxing.erban.lib_stream.a.a.o();
            return;
        }
        if (i != 11) {
            return;
        }
        RoomQueueInfo roomQueueMemberInfoMyself2 = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself2 != null ? roomQueueMemberInfoMyself2.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself2.mChatRoomMember == null) {
            return;
        }
        if (roomQueueMemberInfoMyself2.mRoomMicInfo.isMicMute()) {
            SingleToastUtil.showToast(R.string.mic_anchor_muted_tip);
        } else {
            getMvpPresenter().getClass();
            BaseRoomDetailPresenter.y();
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub l7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).Q;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final BlessingBigView m7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).N;
    }

    @Override // defpackage.h76
    public final void n4() {
        BaseDialogFragment baseDialogFragment = this.a1;
        if (baseDialogFragment != null) {
            baseDialogFragment.dismiss();
        }
        this.a1 = null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub n7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).R;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void n8() {
        FragmentActivity activity;
        PackageManager packageManager;
        ArrayList arrayList = new ArrayList();
        int i = 1;
        if (getMvpPresenter().hasOfficialUserRole(6)) {
            arrayList.add(new te1(((BaseMvpFragment) this).mContext.getColor(R.color.color_D8281F), getString(R.string.warn_anchor), new z6e(this, i)));
        }
        int i2 = 5;
        if (getMvpPresenter().hasOfficialUserRole(5)) {
            arrayList.add(new te1(((BaseMvpFragment) this).mContext.getColor(R.color.color_D8281F), getString(R.string.kick_out_room), new z6e(this, 2)));
        }
        int i3 = 4;
        if (getMvpPresenter().hasOfficialUserRole(4)) {
            arrayList.add(new te1(((BaseMvpFragment) this).mContext.getColor(R.color.color_D8281F), getString(R.string.user_block), new z6e(this, 3)));
        }
        if (!AvRoomDataManager.get().isRoomOwner() && Build.VERSION.SDK_INT >= 26 && (activity = getActivity()) != null && (packageManager = activity.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.picture_in_picture")) {
            arrayList.add(new te1(getString(R.string.minimize_text), new z6e(this, i3)));
        }
        arrayList.add(new te1(getString(R.string.exit_the_room), new z6e(this, i2)));
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.i(getString(R.string.cancel), arrayList);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.bottom.a o7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).c;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        jh5 jh5VarBind = jh5.bind(layoutInflater.inflate(R.layout.fragment_video_slave_room_detail, viewGroup, false));
        this.i = jh5VarBind;
        FrameLayout frameLayout = jh5VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onDestroyView() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jh5) y9eVar).h.a = null;
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        n4();
        super.onDestroyView();
    }

    public final void onFindViews() {
        super/*com.tongdaxing.xchat_core.callback.IActivityBase*/.onFindViews();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jh5) y9eVar).k.setupEnterTransitionView(true);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        LoadTransitionView loadTransitionView = ((jh5) y9eVar2).t;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        loadTransitionView.J(context, this.V0, true);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        this.V0 = bundle != null ? bundle.getString("ROOM_COVER") : null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onSetListener() {
        super.onSetListener();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jh5) y9eVar).A.l(this);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        CommonViewExtKt.setThrottleClickListener(((jh5) y9eVar2).q, new y6e(this, 0));
    }

    @co2(coreClientClass = IRoomCoreClient.class)
    public final void onShowGiftSelector() {
        r8();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onViewCreated(View view, Bundle bundle) {
        RoomInfo currentRoomInfo;
        view.getClass();
        super.onViewCreated(view, bundle);
        if (AvRoomDataManager.get().checkMicInfo(this.L).booleanValue() && (currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo()) != null) {
            c8(currentRoomInfo, false);
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        VideoEmojiClickLayout videoEmojiClickLayout = ((jh5) y9eVar).h;
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        videoEmojiClickLayout.a = ((jh5) y9eVar2).i;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ComingMsgView p7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).f;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final DragView q7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).e;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final VideoEmojiShowLayout r7() {
        jh5 jh5Var = (jh5) this.i;
        if (jh5Var != null) {
            return jh5Var.i;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final RightEnterLeftOutAnimLayout s7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).j;
    }

    public final boolean t4() {
        return Q7().d();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub t7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).m;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub u7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).T;
    }

    @Override // defpackage.e5e
    public final void v0(int i) {
        IMChatRoomMember chatRoomMember;
        String strConcat;
        if (AvRoomDataManager.get().isRoomOwnerBackground()) {
            return;
        }
        boolean zHasMemberInPk = AvRoomDataManager.get().hasMemberInPk();
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        RoomInfo roomInfoI = mvpPresenter.i();
        if (roomInfoI != null) {
            String str = "chatRoomMember is null.";
            if (zHasMemberInPk) {
                RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(1);
                chatRoomMember = roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.getChatRoomMember() : null;
                if (chatRoomMember != null) {
                    str = " micPosition is " + chatRoomMember.getAccount() + " ; nick is " + chatRoomMember.getNick();
                }
                strConcat = "render pk customer is error, ".concat(str);
            } else {
                RoomQueueInfo roomQueueMemberInfoByMicPosition2 = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(-1);
                chatRoomMember = roomQueueMemberInfoByMicPosition2 != null ? roomQueueMemberInfoByMicPosition2.getChatRoomMember() : null;
                if (chatRoomMember != null) {
                    str = " micPosition is " + chatRoomMember.getAccount() + " ; nick is " + chatRoomMember.getNick();
                }
                strConcat = "render roomOwner is error, ".concat(str);
            }
            mvpPresenter.b.f(roomInfoI.getUid(), roomInfoI.getType(), EnterFailCode.RenderError, strConcat);
        }
        toast(getString(R.string.loading_failed));
        if (!zHasMemberInPk) {
            getMvpPresenter().h("exit room -- onRtcRenderError。");
        } else if (i == -1) {
            getMvpPresenter().h("exit room -- onRtcRenderError。");
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftComboMissionTipBannerLayout v7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).n;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub w7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).o;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftSendComboMissionView x7() {
        jh5 jh5Var = (jh5) this.i;
        if (jh5Var != null) {
            return jh5Var.g;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftLazyView y7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).p;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub z7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jh5) y9eVar).U;
    }
}