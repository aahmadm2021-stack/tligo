package com.wooya.mobile.room.avroom.fragment.video;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.c;
import com.juxiao.androidx.widget.DrawableTextView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.gift.IGiftCore;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomVideoTeamPkData;
import com.tongdaxing.xchat_core.manager.sticker.StickerGiftManager;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.room.bean.RoomTicketInfo;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKDetailInfoBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKInviteLeaderBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKMemberInfoBean;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.SpEvent;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.room.avroom.activity.VideoRoomSettingActivity;
import com.wooya.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog;
import com.wooya.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog;
import com.wooya.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog;
import com.wooya.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog;
import com.wooya.mobile.room.avroom.dialog.room.RoomVideoQualityDialog;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment;
import com.wooya.mobile.room.avroom.widget.anim.RightEnterLeftOutAnimLayout;
import com.wooya.mobile.room.avroom.widget.bottom.VideoMasterBottomView;
import com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.wooya.mobile.room.avroom.widget.enter.ComingMsgView;
import com.wooya.mobile.room.avroom.widget.gift.GiftLazyView;
import com.wooya.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.wooya.mobile.room.avroom.widget.lucky.BlessingBigView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyCountDownView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.wooya.mobile.room.avroom.widget.micro.NewVideoMicroView;
import com.wooya.mobile.room.avroom.widget.micro.NewVideoMicroView$bindRoom$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.widget.micro.TeamPkDetailView;
import com.wooya.mobile.room.avroom.widget.micro.d;
import com.wooya.mobile.room.avroom.widget.micro.view.AudioRoomPropLayout;
import com.wooya.mobile.room.avroom.widget.msg.MessageView;
import com.wooya.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.wooya.mobile.room.avroom.widget.pk.PkConnectWaitView;
import com.wooya.mobile.room.avroom.widget.pk.PkPageDetailView;
import com.wooya.mobile.room.avroom.widget.pk.PkResultView;
import com.wooya.mobile.room.avroom.widget.pk.PkResultView$bindRoom$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.wooya.mobile.room.avroom.widget.room.RoomTicketsDetailView;
import com.wooya.mobile.room.avroom.widget.room.ShareResultView;
import com.wooya.mobile.room.avroom.widget.room.VideoEmojiClickLayout;
import com.wooya.mobile.room.avroom.widget.room.VideoEmojiShowLayout;
import com.wooya.mobile.room.avroom.widget.wishgift.WishGiftListRoomView;
import com.wooya.mobile.room.avroom.widget.wishgift.WishGiftTargetRoomView;
import com.wooya.mobile.room.dialog.pk.PkInviteWaitDialog;
import com.wooya.mobile.room.dialog.pk.PkInvitedInfoDialog;
import com.wooya.mobile.room.dialog.pk.PkMatchingDialog;
import com.wooya.mobile.room.dialog.pk.PkPrepareConnectDialog;
import com.wooya.mobile.room.dialog.pk.PkPrepareRuleDialog;
import com.wooya.mobile.room.dialog.pk.PkPreparedStartDialog;
import com.wooya.mobile.room.dialog.pk.PkPreparedStartFriendDialog;
import com.wooya.mobile.room.dialog.pk.PkPreparedStartSearchDialog;
import com.wooya.mobile.room.gift.widget.GiftComboMissionTipBannerLayout;
import com.wooya.mobile.room.gift.widget.GiftSendComboMissionView;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyView;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyViewPager;
import com.wooya.mobile.room.pks.dialog.VideoPkEnterDialog;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkFightDialog;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkLeaderInviteDialog;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkTeamDialog;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkUserInviteDialog;
import com.wooya.mobile.room.pks.dialog.VideoTeamUserStateDialog;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.wooya.mobile.room.sticker.VideoStickerSelectDialog;
import com.wooya.mobile.room.sticker.view.VideoStickerLayout;
import com.wooya.mobile.room.wishgift.WishGiftMainDialog;
import com.wooya.mobile.ui.widget.dialog.MicroApplyListDialog;
import com.wooya.mobile.ui.widget.drag.DragView;
import defpackage.dl9;
import defpackage.du9;
import defpackage.e5e;
import defpackage.eu9;
import defpackage.f6e;
import defpackage.fh5;
import defpackage.g6e;
import defpackage.h6e;
import defpackage.hd9;
import defpackage.m6e;
import defpackage.pa7;
import defpackage.sfc;
import defpackage.vk9;
import defpackage.vt9;
import defpackage.zk9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective, Family / Club Hierarchy (Leader vs Admin vs Member), PK Team Leader vs Challenger, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: RoomMasterBackgroundDialog, PaidLiveDetailDialog, PaidLivePrepareDialog, roomMasterBackgroundDialog, roomMasterBackgroundDialog2, paidLiveDetailDialog, isLeader, TeamPkDetailView
 * Key Role Branches:
 *   - L422 [Host / Master / Slave]: if (roomMasterBackgroundDialog != null) {
 *   - L699 [PK Role]: if (pkPreparedStartDialog != null) {
 *   - L733 [Family / Club Role]: if (!iMRoomVideoPKInviteLeaderBean.isLeader) {
 *   - L1022 [PK Role]: if (pkInviteWaitDialog != null) {
 *   - L1124 [PK Role]: if (pkPreparedStartDialog != null) {
 */
public final class VideoRoomMasterDetailsFragment extends Hilt_VideoRoomMasterDetailsFragment<fh5> implements vt9, du9, hd9, eu9, e5e, m6e, vk9, zk9, dl9 {
    public static final /* synthetic */ int J1 = 0;
    public PkPreparedStartDialog C1;
    public RoomMasterBackgroundDialog V0;
    public PkPrepareConnectDialog a1;
    public boolean k1;
    public VideoTeamPkFightDialog v1;
    public PkInviteWaitDialog y1;
    public final String k0 = "VideoRoomMasterDetailsFragment";
    public final HashMap x1 = new HashMap();
    public final sfc I1 = new sfc(this, 27);

    @Override // defpackage.h76
    public final void A1() {
        PkPrepareConnectDialog pkPrepareConnectDialog = this.a1;
        if (pkPrepareConnectDialog != null) {
            pkPrepareConnectDialog.dismiss();
        }
        this.a1 = null;
        y9e y9eVar = this.i;
        y9eVar.getClass();
        PkConnectWaitView pkConnectWaitView = ((fh5) y9eVar).A;
        kx6[] kx6VarArr = PkConnectWaitView.g;
        pkConnectWaitView.setupPkConnectWaitView(0);
    }

    @Override // defpackage.hd9
    public final void A4() {
        PkPreparedStartDialog.j.getClass();
        PkPreparedStartDialog pkPreparedStartDialog = new PkPreparedStartDialog();
        pkPreparedStartDialog.i.setValue(pkPreparedStartDialog, PkPreparedStartDialog.k[0], this);
        this.C1 = pkPreparedStartDialog;
        showDialogFragment(pkPreparedStartDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyBagFloatView A7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).q;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyCountDownView B7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).s;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub C7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).R;
    }

    @Override // defpackage.hd9
    public final void D4(HomeRoom homeRoom) {
        homeRoom.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().f0(homeRoom);
    }

    @Override // defpackage.h76
    public final void E2(HomeRoom homeRoom) {
        AvRoomDataManager.get().setStaredPkInviteInfo(homeRoom);
        AvRoomDataManager.get().getDelayHandler().postDelayed(this.I1, 20000L);
        o9(homeRoom);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub E7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).S;
    }

    @Override // defpackage.m6e
    public final void F5() {
        if (!AvRoomDataManager.get().isStaredPkState()) {
            wt6.Y(this.k0, "exit room -- 用户主动退出房间。", new long[]{400, 701});
            K8();
        } else {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.m(getString(R.string.pk_during_quit_room_tip), true, new g6e(this, 3));
            }
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyPoundView F7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).r;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageGiftNotifyView G7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).t;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageGiftNotifyViewPager H7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).u;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageView I7() {
        fh5 fh5Var = (fh5) this.i;
        if (fh5Var != null) {
            return fh5Var.v;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.micro.a J7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).x;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub K7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).y;
    }

    @Override // defpackage.hd9
    public final void L0() {
        PkPreparedStartSearchDialog.j.getClass();
        PkPreparedStartSearchDialog pkPreparedStartSearchDialog = new PkPreparedStartSearchDialog();
        pkPreparedStartSearchDialog.h.setValue(pkPreparedStartSearchDialog, PkPreparedStartSearchDialog.k[0], this);
        showDialogFragment(pkPreparedStartSearchDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewGroup L8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).k;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final DrawableTextView M8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).I;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final TextView N7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).K;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub N8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).T;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ShareResultView O7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).E;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final VideoOnlineMembersView O8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).z;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final View P7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).F;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub P8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).U;
    }

    @Override // defpackage.hd9
    public final void Q3() {
        PkPrepareRuleDialog.e.getClass();
        PkPrepareRuleDialog pkPrepareRuleDialog = new PkPrepareRuleDialog();
        pkPrepareRuleDialog.d.setValue(pkPrepareRuleDialog, PkPrepareRuleDialog.f[0], this);
        showDialogFragment(pkPrepareRuleDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final DrawableTextView Q8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).H;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub S8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).V;
    }

    @Override // defpackage.h76
    public final void T0() {
        PkPrepareConnectDialog.l.getClass();
        PkPrepareConnectDialog pkPrepareConnectDialog = new PkPrepareConnectDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("initTime", 60);
        pkPrepareConnectDialog.setArguments(bundle);
        pkPrepareConnectDialog.g.setValue(pkPrepareConnectDialog, PkPrepareConnectDialog.m[0], this);
        this.a1 = pkPrepareConnectDialog;
        showDialogFragment(pkPrepareConnectDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final RecycledImageView T8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).p;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final TeamPkDetailView U8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).G;
    }

    @Override // defpackage.h76
    public final void V0(RoomTicketInfo roomTicketInfo) {
        if (roomTicketInfo == null) {
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        RoomTicketsDetailView roomTicketsDetailView = ((fh5) y9eVar).D;
        int totalCount = roomTicketInfo.getTotalCount();
        RoomInfo roomInfoI = getMvpPresenter().i();
        roomTicketsDetailView.I(totalCount, roomInfoI == null ? false : roomInfoI.isOpenFeeRoom());
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final VideoStickerLayout V8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).W;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final WishGiftListRoomView W8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).X;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void X6() {
        super.X6();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        SparseArray sparseArray = ((fh5) y9eVar).x.e;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            if (((d) sparseArray.valueAt(i)) != null) {
                com.tongdaxing.erban.lib_stream.a aVar = com.tongdaxing.erban.lib_stream.a.a;
                com.tongdaxing.erban.lib_stream.a.N(false);
                wt6.F("VideoOwnerMicroView", "stopCapture", new long[]{701, 1002});
            }
        }
        this.k1 = true;
        RoomMasterBackgroundDialog roomMasterBackgroundDialog = this.V0;
        if (roomMasterBackgroundDialog != null) { // [ROLE: Host / Master / Slave]
            roomMasterBackgroundDialog.dismiss();
        }
        this.V0 = null;
        RoomMasterBackgroundDialog roomMasterBackgroundDialog2 = new RoomMasterBackgroundDialog();
        this.V0 = roomMasterBackgroundDialog2;
        showDialogFragment(roomMasterBackgroundDialog2);
        getMvpPresenter().Y(-1, false);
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
        return ((fh5) y9eVar).Y;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Y6() {
        super.Y6();
        getMvpPresenter().Y(-1, true);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Y7(GiftReceiveInfo giftReceiveInfo) {
        if (!AvRoomVideoTeamPkData.INSTANCE.isInPK()) {
            MicroUserInfoView microUserInfoViewA = Z8().a();
            View avatarView = microUserInfoViewA != null ? microUserInfoViewA.getAvatarView() : null;
            if (avatarView != null) {
                y9e y9eVar = this.i;
                y9eVar.getClass();
                ((fh5) y9eVar).b.b(giftReceiveInfo.getGiftInfo(), null, avatarView);
                return;
            }
            return;
        }
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        View viewO = ((fh5) y9eVar2).x.o(giftReceiveInfo.getTargetUid());
        if (viewO != null) {
            y9e y9eVar3 = this.i;
            y9eVar3.getClass();
            AudioRoomPropLayout audioRoomPropLayout = ((fh5) y9eVar3).b;
            GiftInfo giftInfo = giftReceiveInfo.getGiftInfo();
            y9e y9eVar4 = this.i;
            y9eVar4.getClass();
            audioRoomPropLayout.b(giftInfo, ((fh5) y9eVar4).x.o(giftReceiveInfo.getUid()), viewO);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Z6(long j) {
        super.Z6(j);
        y9e y9eVar = this.i;
        y9eVar.getClass();
        NewVideoMicroView newVideoMicroView = ((fh5) y9eVar).x;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        np2 np2VarD = ep.D(newVideoMicroView);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD, (dp2) null, new NewVideoMicroView$bindRoom$$inlined$observeRoomEvent$1(j, null, newVideoMicroView, j), 1, (Object) null);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        PkResultView pkResultView = ((fh5) y9eVar2).B;
        np2 np2VarD2 = ep.D(pkResultView);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD2, (dp2) null, new PkResultView$bindRoom$$inlined$observeRoomEvent$1(j, null, pkResultView), 1, (Object) null);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Z7(GiftReceiveInfo giftReceiveInfo) {
        if (!AvRoomVideoTeamPkData.INSTANCE.isInPK()) {
            MicroUserInfoView microUserInfoViewA = Z8().a();
            View avatarView = microUserInfoViewA != null ? microUserInfoViewA.getAvatarView() : null;
            if (avatarView != null) {
                y9e y9eVar = this.i;
                y9eVar.getClass();
                ((fh5) y9eVar).b.b(giftReceiveInfo.getGiftInfo(), null, avatarView);
                return;
            }
            return;
        }
        List<Long> targetUids = giftReceiveInfo.getTargetUids();
        if (targetUids != null) {
            for (Long l : targetUids) {
                y9e y9eVar2 = this.i;
                y9eVar2.getClass();
                NewVideoMicroView newVideoMicroView = ((fh5) y9eVar2).x;
                l.getClass();
                View view = (View) newVideoMicroView.g.get(l);
                if (view != null) {
                    y9e y9eVar3 = this.i;
                    y9eVar3.getClass();
                    AudioRoomPropLayout audioRoomPropLayout = ((fh5) y9eVar3).b;
                    GiftInfo giftInfo = giftReceiveInfo.getGiftInfo();
                    y9e y9eVar4 = this.i;
                    y9eVar4.getClass();
                    audioRoomPropLayout.b(giftInfo, ((fh5) y9eVar4).x.o(giftReceiveInfo.getUid()), view);
                }
            }
        }
    }

    @Override // defpackage.hd9
    public final void b0(HomeRoom homeRoom) {
        homeRoom.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().d0(homeRoom);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void c8(RoomInfo roomInfo, boolean z) {
        super.c8(roomInfo, false);
        if (this.g) {
            return;
        }
        t3 mvpPresenter = getMvpPresenter();
        if (!roomInfo.isOpenFeeRoom()) {
            mvpPresenter = null;
        }
        VideoRoomDetailPresenter videoRoomDetailPresenter = (VideoRoomDetailPresenter) mvpPresenter;
        if (videoRoomDetailPresenter != null) {
            videoRoomDetailPresenter.R(roomInfo);
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((fh5) y9eVar).c.O();
        getMvpPresenter().M();
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        TextView textView = ((fh5) y9eVar2).J;
        Locale locale = Locale.US;
        String string = getResources().getString(R.string.me_user_id);
        string.getClass();
        textView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Long.valueOf(roomInfo.getErbanNo())}, 1)));
        this.g = true;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final void d9() {
        if (AvRoomDataManager.get().isVideoLiveRoom() && (AvRoomVideoTeamPkData.INSTANCE.isInPK() || AvRoomDataManager.get().isStaredPkState())) {
            toast(R.string.current_in_pk_during_can_not_open_link);
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        if (((fh5) y9eVar).A.e) {
            toast(R.string.current_in_pk_during_can_not_open_link);
            return;
        }
        long j = this.b;
        MicroApplyListDialog microApplyListDialog = new MicroApplyListDialog();
        Bundle bundle = new Bundle();
        bundle.putLong("roomId", j);
        microApplyListDialog.setArguments(bundle);
        showDialogFragment(microApplyListDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void f8(RoomEvent roomEvent) {
        IMChatRoomMember iMChatRoomMember;
        GiftInfo giftInfoFindGiftInfoById;
        UserInfo userInfo;
        ArrayList arrayList;
        ArrayList arrayList2;
        super.f8(roomEvent);
        if (roomEvent == null || getMvpPresenter() == null) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 6) {
            getMvpPresenter().M();
            l9();
            return;
        }
        boolean z = false;
        if (event != 9) {
            if (event == 41) {
                getMvpPresenter().M();
                l9();
                return;
            }
            if (event != 94) {
                int i = 2;
                String str = this.k0;
                if (event == 109) {
                    wt6.Y(str, "exit room --SOLO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过两分钟导致的退房处理。", new long[]{500, 701});
                    K8();
                    return;
                }
                HashMap map = this.x1;
                if (event == 169) {
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        ((nq6) ((Map.Entry) it.next()).getValue()).cancel((CancellationException) null);
                    }
                    map.clear();
                    return;
                }
                if (event == 66) {
                    Bundle renderBundle = roomEvent.getRenderBundle();
                    renderBundle.getClass();
                    int i2 = renderBundle.getInt("KEY_FRAME_TYPE", 1);
                    int i3 = renderBundle.getInt("KEY_RENDER_RESOURCE", 1);
                    wt6.Y(str, ric.f("parseFirstFrameEvent START --> frameType : ", i2, i3, " ; renderResource : "), new long[]{701});
                    if (i2 == 2 && i3 == 2) {
                        long j = renderBundle.getLong("KEY_UID", 0L);
                        wt6.Y(str, zk3.k(j, "parseFirstFrameEvent --> remoteUid : "), new long[]{701});
                        RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(1);
                        if (roomQueueMemberInfoByMicPosition == null || (iMChatRoomMember = roomQueueMemberInfoByMicPosition.mChatRoomMember) == null || iMChatRoomMember.getLongAccount() != j) {
                            return;
                        }
                        wt6.Y(str, "parseFirstFrameEvent --> roomPkMatchReady : roomPkMatchReady", new long[]{701});
                        getMvpPresenter().h0();
                        return;
                    }
                    return;
                }
                if (event == 67) {
                    Long roomId = roomEvent.getRoomId();
                    String clientType = roomEvent.getClientType();
                    RoomInfo roomInfoI = getMvpPresenter().i();
                    if (roomInfoI != null && roomId.longValue() == roomInfoI.getRoomId() && Intrinsics.b(clientType, LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE)) {
                        wt6.Y(str, z8.l("exit room -- CODE_FORCE_ON_LIVE clientType : ", clientType), new long[]{200, 701});
                        getMvpPresenter().h("CODE_FORCE_ON_LIVE");
                        return;
                    }
                    return;
                }
                if (event == 76) {
                    RoomInfo roomInfoI2 = getMvpPresenter().i();
                    if (roomInfoI2 == null || (giftInfoFindGiftInfoById = fo2.c(IGiftCore.class).findGiftInfoById(roomEvent.getGiftId())) == null) {
                        return;
                    }
                    roomInfoI2.setEnterRoomGift(giftInfoFindGiftInfoById);
                    roomInfoI2.setFeeRoomStatus(roomEvent.getStatus());
                    y9e y9eVar = this.i;
                    y9eVar.getClass();
                    ((fh5) y9eVar).D.I(0, roomInfoI2.isOpenFeeRoom());
                    return;
                }
                if (event == 77) {
                    y9e y9eVar2 = this.i;
                    y9eVar2.getClass();
                    RoomTicketsDetailView roomTicketsDetailView = ((fh5) y9eVar2).D;
                    int feeRoomReceiveSum = roomEvent.getFeeRoomReceiveSum();
                    RoomInfo roomInfoI3 = getMvpPresenter().i();
                    roomTicketsDetailView.I(feeRoomReceiveSum, roomInfoI3 != null ? roomInfoI3.isOpenFeeRoom() : false);
                    return;
                }
                if (event == 103) {
                    gna gnaVar = PkInvitedInfoDialog.l;
                    HomeRoom homeRoom = roomEvent.getHomeRoom();
                    homeRoom.getClass();
                    gnaVar.getClass();
                    PkInvitedInfoDialog pkInvitedInfoDialog = new PkInvitedInfoDialog();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("INVITE_USER", homeRoom);
                    pkInvitedInfoDialog.setArguments(bundle);
                    pkInvitedInfoDialog.j.setValue(pkInvitedInfoDialog, PkInvitedInfoDialog.m[0], this);
                    showDialogFragment(pkInvitedInfoDialog);
                    PkPreparedStartDialog pkPreparedStartDialog = this.C1;
                    if (pkPreparedStartDialog != null) { // [ROLE: PK Role]
                        pkPreparedStartDialog.dismiss();
                    }
                    this.C1 = null;
                    return;
                }
                if (event == 104) {
                    m9(roomEvent.getHomeRoom());
                    return;
                }
                switch (event) {
                    case 55:
                        RoomMicroApplyInfo roomMicroApplyInfo = roomEvent.getRoomMicroApplyInfo();
                        if (roomMicroApplyInfo != null && (userInfo = roomMicroApplyInfo.getUserInfo()) != null) {
                            y9e y9eVar3 = this.i;
                            y9eVar3.getClass();
                            CommonViewExtKt.setThrottleClickListener(((fh5) y9eVar3).w, new f6e(this, i));
                            y9e y9eVar4 = this.i;
                            y9eVar4.getClass();
                            ((fh5) y9eVar4).w.setupMicContainerView(userInfo.avatar);
                            q3(roomMicroApplyInfo);
                            break;
                        }
                        break;
                    case 56:
                    case 57:
                        q3(roomEvent.getRoomMicroApplyInfo());
                        break;
                    default:
                        switch (event) {
                            case 163:
                                Object extData = roomEvent.getExtData();
                                IMRoomVideoPKInviteLeaderBean iMRoomVideoPKInviteLeaderBean = extData instanceof IMRoomVideoPKInviteLeaderBean ? (IMRoomVideoPKInviteLeaderBean) extData : null;
                                if (iMRoomVideoPKInviteLeaderBean != null) {
                                    if (!iMRoomVideoPKInviteLeaderBean.isLeader) { // [ROLE: Family / Club Role]
                                        List<IMRoomVideoPKMemberInfoBean> list = iMRoomVideoPKInviteLeaderBean.redTeamMembers;
                                        if (list != null) {
                                            Iterator it2 = list.iterator();
                                            while (it2.hasNext()) {
                                                if (((IMRoomVideoPKMemberInfoBean) it2.next()).uid == iMRoomVideoPKInviteLeaderBean.uid) {
                                                    z = true;
                                                }
                                            }
                                        }
                                        long j2 = iMRoomVideoPKInviteLeaderBean.inviteId;
                                        long j3 = iMRoomVideoPKInviteLeaderBean.pkDuration;
                                        long j4 = iMRoomVideoPKInviteLeaderBean.inviteLimitTime;
                                        String str2 = iMRoomVideoPKInviteLeaderBean.nick;
                                        List<IMRoomVideoPKMemberInfoBean> list2 = iMRoomVideoPKInviteLeaderBean.redTeamMembers;
                                        if (list2 != null) {
                                            arrayList = new ArrayList(z42.o(list2, 10));
                                            Iterator it3 = list2.iterator();
                                            while (it3.hasNext()) {
                                                arrayList.add(((IMRoomVideoPKMemberInfoBean) it3.next()).avatar);
                                            }
                                        } else {
                                            arrayList = null;
                                        }
                                        List<IMRoomVideoPKMemberInfoBean> list3 = iMRoomVideoPKInviteLeaderBean.blueTeamMembers;
                                        if (list3 != null) {
                                            arrayList2 = new ArrayList(z42.o(list3, 10));
                                            Iterator it4 = list3.iterator();
                                            while (it4.hasNext()) {
                                                arrayList2.add(((IMRoomVideoPKMemberInfoBean) it4.next()).avatar);
                                            }
                                        } else {
                                            arrayList2 = null;
                                        }
                                        Bundle bundleD = pze.d(j2, "pkId");
                                        bundleD.putLong("time", j3);
                                        bundleD.putLong("countDown", j4);
                                        if (arrayList == null) {
                                            arrayList = null;
                                        }
                                        bundleD.putStringArrayList("redAvatar", arrayList);
                                        bundleD.putStringArrayList("blueAvatar", arrayList2 != null ? arrayList2 : null);
                                        bundleD.putString("nick", str2);
                                        bundleD.putBoolean("isRed", z);
                                        VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = new VideoTeamPkUserInviteDialog();
                                        videoTeamPkUserInviteDialog.setArguments(bundleD);
                                        showDialogFragment(videoTeamPkUserInviteDialog);
                                    } else {
                                        long j5 = iMRoomVideoPKInviteLeaderBean.inviteId;
                                        long j6 = iMRoomVideoPKInviteLeaderBean.pkDuration;
                                        long j7 = iMRoomVideoPKInviteLeaderBean.inviteLimitTime;
                                        String str3 = iMRoomVideoPKInviteLeaderBean.nick;
                                        String str4 = iMRoomVideoPKInviteLeaderBean.avatar;
                                        Bundle bundleD2 = pze.d(j5, "pkId");
                                        bundleD2.putLong("time", j6);
                                        bundleD2.putLong("countdown", j7);
                                        bundleD2.putString("nick", str3);
                                        bundleD2.putString("avatar", str4);
                                        VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog = new VideoTeamPkLeaderInviteDialog();
                                        videoTeamPkLeaderInviteDialog.setArguments(bundleD2);
                                        showDialogFragment(videoTeamPkLeaderInviteDialog);
                                    }
                                }
                                break;
                            case 164:
                                Object extData2 = roomEvent.getExtData();
                                IMRoomVideoPKDetailInfoBean iMRoomVideoPKDetailInfoBean = extData2 instanceof IMRoomVideoPKDetailInfoBean ? (IMRoomVideoPKDetailInfoBean) extData2 : null;
                                if (iMRoomVideoPKDetailInfoBean != null) {
                                    if (iMRoomVideoPKDetailInfoBean.isMatchStart()) {
                                        Iterator it5 = map.entrySet().iterator();
                                        while (it5.hasNext()) {
                                            ((nq6) ((Map.Entry) it5.next()).getValue()).cancel((CancellationException) null);
                                        }
                                        map.clear();
                                    }
                                    y9e y9eVar5 = this.i;
                                    y9eVar5.getClass();
                                    CommonViewExtKt.setVisible(((fh5) y9eVar5).d);
                                    List<IMRoomVideoPKMemberInfoBean> redTeamMembers = iMRoomVideoPKDetailInfoBean.getRedTeamMembers();
                                    if (redTeamMembers != null) {
                                        Iterator it6 = redTeamMembers.iterator();
                                        while (it6.hasNext()) {
                                            nq6 nq6Var = (nq6) map.remove(Long.valueOf(((IMRoomVideoPKMemberInfoBean) it6.next()).uid));
                                            if (nq6Var != null) {
                                                nq6Var.cancel((CancellationException) null);
                                            }
                                        }
                                    }
                                    List<IMRoomVideoPKMemberInfoBean> blueTeamMembers = iMRoomVideoPKDetailInfoBean.getBlueTeamMembers();
                                    if (blueTeamMembers != null) {
                                        Iterator it7 = blueTeamMembers.iterator();
                                        while (it7.hasNext()) {
                                            nq6 nq6Var2 = (nq6) map.remove(Long.valueOf(((IMRoomVideoPKMemberInfoBean) it7.next()).uid));
                                            if (nq6Var2 != null) {
                                                nq6Var2.cancel((CancellationException) null);
                                            }
                                        }
                                    }
                                }
                                break;
                            case 165:
                                Object extData3 = roomEvent.getExtData();
                                IMRoomVideoPKInviteLeaderBean iMRoomVideoPKInviteLeaderBean2 = extData3 instanceof IMRoomVideoPKInviteLeaderBean ? (IMRoomVideoPKInviteLeaderBean) extData3 : null;
                                if (iMRoomVideoPKInviteLeaderBean2 != null) {
                                    long j8 = this.b;
                                    String string = getString(R.string.pks_reject_tip, new Object[]{iMRoomVideoPKInviteLeaderBean2.nick});
                                    string.getClass();
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("VideoTeamPkCommonOpDialog_RESULT_TYPE", "VideoTeamPkCommonOpDialog_RESULT_LEADER_REJECT");
                                    bundle2.putString("tip", string);
                                    bundle2.putLong("roomId", j8);
                                    VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = new VideoTeamPkCommonOpDialog();
                                    videoTeamPkCommonOpDialog.setArguments(bundle2);
                                    showDialogFragment(videoTeamPkCommonOpDialog);
                                    nq6 nq6Var3 = (nq6) map.remove(Long.valueOf(iMRoomVideoPKInviteLeaderBean2.uid));
                                    if (nq6Var3 != null) {
                                        nq6Var3.cancel((CancellationException) null);
                                    }
                                }
                                break;
                            case 166:
                                y9e y9eVar6 = this.i;
                                y9eVar6.getClass();
                                CommonViewExtKt.setGone(((fh5) y9eVar6).d);
                                break;
                            case 167:
                                long j9 = this.b;
                                String string2 = getString(R.string.pks_ready_time_out);
                                string2.getClass();
                                Bundle bundle3 = new Bundle();
                                bundle3.putString("VideoTeamPkCommonOpDialog_RESULT_TYPE", "VideoTeamPkCommonOpDialog_RESULT_READY_TIME_OUT");
                                bundle3.putString("tip", string2);
                                bundle3.putLong("roomId", j9);
                                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog2 = new VideoTeamPkCommonOpDialog();
                                videoTeamPkCommonOpDialog2.setArguments(bundle3);
                                showDialogFragment(videoTeamPkCommonOpDialog2);
                                break;
                        }
                        break;
                }
                return;
            }
        }
        l9();
        if (AvRoomDataManager.get().isStaredPkState()) {
            PkPrepareConnectDialog pkPrepareConnectDialog = this.a1;
            if (pkPrepareConnectDialog != null) {
                pkPrepareConnectDialog.dismiss();
            }
            this.a1 = null;
            y9e y9eVar7 = this.i;
            y9eVar7.getClass();
            PkConnectWaitView pkConnectWaitView = ((fh5) y9eVar7).A;
            kx6[] kx6VarArr = PkConnectWaitView.g;
            pkConnectWaitView.setupPkConnectWaitView(0);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub g7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).C;
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_video_master_room_detail;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub h7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).M;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub k7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).N;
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
            getMvpPresenter().h("exit room -- 用户主动退出房间。");
            return;
        }
        if (i == 8) {
            this.k1 = false;
            return;
        }
        if (i == 14) {
            RoomInfo roomInfoI = getMvpPresenter().i();
            if (roomInfoI == null) {
                return;
            }
            y9e y9eVar = this.i;
            y9eVar.getClass();
            if (((fh5) y9eVar).A.e || AvRoomDataManager.get().isStaredPkState()) {
                toast(R.string.current_in_pk_during_can_not_open_ticket);
                return;
            }
            if (roomInfoI.isOpenFeeRoom()) {
                PaidLiveDetailDialog.m.getClass();
                PaidLiveDetailDialog paidLiveDetailDialog = new PaidLiveDetailDialog();
                paidLiveDetailDialog.i.setValue(paidLiveDetailDialog, PaidLiveDetailDialog.n[0], this);
                showDialogFragment(paidLiveDetailDialog);
                return;
            }
            PaidLivePrepareDialog.i.getClass();
            PaidLivePrepareDialog paidLivePrepareDialog = new PaidLivePrepareDialog();
            paidLivePrepareDialog.h.setValue(paidLivePrepareDialog, PaidLivePrepareDialog.j[0], this);
            showDialogFragment(paidLivePrepareDialog);
            return;
        }
        if (i == 17) {
            showDialogFragment(new LiveRoomFaceUnityDialog());
            return;
        }
        if (i == 10) {
            y9e y9eVar2 = this.i;
            y9eVar2.getClass();
            com.tongdaxing.erban.lib_stream.a.a.x();
            return;
        }
        if (i == 11) {
            getMvpPresenter().getClass();
            BaseRoomDetailPresenter.y();
            return;
        }
        switch (i) {
            case 27:
                showDialogFragment(new RoomVideoQualityDialog());
                break;
            case 28:
                WishGiftMainDialog wishGiftMainDialog = new WishGiftMainDialog();
                wishGiftMainDialog.setArguments(new Bundle());
                showDialogFragment(wishGiftMainDialog);
                break;
            case 29:
                Bundle bundle = new Bundle();
                VideoStickerSelectDialog videoStickerSelectDialog = new VideoStickerSelectDialog();
                videoStickerSelectDialog.setArguments(bundle);
                showDialogFragment(videoStickerSelectDialog);
                break;
        }
    }

    public final void k9() {
        boolean zIsRoomTicketMode = AvRoomDataManager.get().isRoomTicketMode();
        if (zIsRoomTicketMode) {
            toast(getString(R.string.current_in_ticket_during_can_not_open_pk));
        }
        if (zIsRoomTicketMode) {
            return;
        }
        if (!AvRoomDataManager.get().isStaredPkState()) {
            HomeRoom staredPkInviteInfo = AvRoomDataManager.get().getStaredPkInviteInfo();
            if (staredPkInviteInfo != null) {
                o9(staredPkInviteInfo);
                return;
            } else {
                p9();
                return;
            }
        }
        ina inaVar = PkMatchingDialog.h;
        long j = this.b;
        inaVar.getClass();
        PkMatchingDialog pkMatchingDialog = new PkMatchingDialog();
        Bundle bundle = new Bundle();
        bundle.putLong("roomId", j);
        pkMatchingDialog.setArguments(bundle);
        pkMatchingDialog.g.setValue(pkMatchingDialog, PkMatchingDialog.i[0], this);
        showDialogFragment(pkMatchingDialog);
    }

    public final void l9() {
        AvRoomDataManager.get().setStaredPkInviteInfo((HomeRoom) null);
        AvRoomDataManager.get().getDelayHandler().removeCallbacks(this.I1);
        PkInviteWaitDialog pkInviteWaitDialog = this.y1;
        if (pkInviteWaitDialog != null) { // [ROLE: PK Role]
            pkInviteWaitDialog.f.setValue(pkInviteWaitDialog, PkInviteWaitDialog.i[0], (Object) null);
            pkInviteWaitDialog.dismiss();
        }
        this.y1 = null;
    }

    @Override // defpackage.hd9
    public final void m4() {
        this.C1 = null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final BlessingBigView m7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).L;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void m8() {
        if (!AvRoomDataManager.get().isInLianMicro()) {
            k9();
            return;
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.m(getString(R.string.pks_start_close_1v1), true, new g6e(this, 2));
        }
    }

    public final void m9(HomeRoom homeRoom) {
        jm3 dialogManager;
        l9();
        if (homeRoom == null || (dialogManager = getDialogManager()) == null) {
            return;
        }
        dialogManager.j((String) null, StringUtils.INSTANCE.toRichText(R.string.pk_invite_reject_tip, homeRoom.getNick(), -1595481), true, new qvd(6));
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub n7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).O;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void n8() {
        VideoRoomMasterExitDialog.f.getClass();
        VideoRoomMasterExitDialog videoRoomMasterExitDialog = new VideoRoomMasterExitDialog();
        videoRoomMasterExitDialog.d.setValue(videoRoomMasterExitDialog, VideoRoomMasterExitDialog.g[0], this);
        showDialogFragment(videoRoomMasterExitDialog);
    }

    public final void n9() {
        VideoTeamPkFightDialog videoTeamPkFightDialog = this.v1;
        if (videoTeamPkFightDialog == null || !videoTeamPkFightDialog.isAdded()) {
            Bundle bundleD = pze.d(this.b, "roomId");
            VideoTeamPkFightDialog videoTeamPkFightDialog2 = new VideoTeamPkFightDialog();
            videoTeamPkFightDialog2.setArguments(bundleD);
            this.v1 = videoTeamPkFightDialog2;
            showDialogFragment(videoTeamPkFightDialog2);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.bottom.a o7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).c;
    }

    public final void o9(HomeRoom homeRoom) {
        PkInviteWaitDialog.h.getClass();
        PkInviteWaitDialog pkInviteWaitDialog = new PkInviteWaitDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("INVITE_USER", homeRoom);
        pkInviteWaitDialog.setArguments(bundle);
        pkInviteWaitDialog.f.setValue(pkInviteWaitDialog, PkInviteWaitDialog.i[0], this);
        this.y1 = pkInviteWaitDialog;
        showDialogFragment(pkInviteWaitDialog);
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        fh5 fh5VarBind = fh5.bind(layoutInflater.inflate(R.layout.fragment_video_master_room_detail, viewGroup, false));
        this.i = fh5VarBind;
        ConstraintLayout constraintLayout = fh5VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onDestroyView() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((fh5) y9eVar).h.a = null;
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        ((fh5) y9eVar2).W.setClickCallBack(null);
        PkPreparedStartDialog pkPreparedStartDialog = this.C1;
        if (pkPreparedStartDialog != null) { // [ROLE: PK Role]
            pkPreparedStartDialog.dismiss();
        }
        this.C1 = null;
        l9();
        StickerGiftManager.clearStickerGiftQueue();
        AvRoomDataManager.get().getDelayHandler().removeCallbacks(this.I1);
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onResume() {
        super.onResume();
        if (!this.k1) {
            this.k1 = true;
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        NewVideoMicroView newVideoMicroView = ((fh5) y9eVar).x;
        SparseArray sparseArray = newVideoMicroView.e;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            d dVar = (d) sparseArray.valueAt(i);
            if (dVar != null) {
                dVar.b(newVideoMicroView.i);
            }
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onSetListener() {
        super.onSetListener();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        CommonViewExtKt.setThrottleClickListener(((fh5) y9eVar).D, new f6e(this, 5));
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        ((fh5) y9eVar2).A.I(this);
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        ((fh5) y9eVar3).x.l(this);
        PkPageDetailView pkPageDetailViewA = a9().a(P8());
        if (pkPageDetailViewA != null) {
            pkPageDetailViewA.c.e.J(this);
        }
    }

    public final void onStart() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onStart();
        getChildFragmentManager().g0("VideoTeamPkCommonOpDialog_RESULT", this, new g6e(this, 6));
        getChildFragmentManager().g0("VideoStickerSelectDialog_result", this, new g6e(this, 7));
        getChildFragmentManager().g0("InputMessageFragment_RESULT", this, new g6e(this, 0));
        getChildFragmentManager().g0("VideoPkEnterDialog_RESULT", this, new g6e(this, 1));
        getChildFragmentManager().g0("VideoTeamPkFightDialog_RESULT", this, new cf5() { // from class: com.wooya.mobile.room.avroom.fragment.video.a
            public final void h(Bundle bundle, String str) {
                int i = VideoRoomMasterDetailsFragment.J1;
                long j = bundle.getLong("VideoTeamPkFightDialog_RESULT_ID");
                long j2 = bundle.getLong("VideoTeamPkFightDialog_RESULT_UID");
                bundle.getBoolean("VideoTeamPkFightDialog_RESULT_IS_LEADER");
                VideoRoomMasterDetailsFragment videoRoomMasterDetailsFragment = this.a;
                videoRoomMasterDetailsFragment.x1.put(Long.valueOf(j2), CoroutineScopeExtKt.launchIo$default(c.a(videoRoomMasterDetailsFragment), (dp2) null, new VideoRoomMasterDetailsFragment$onStart$5$job$1(videoRoomMasterDetailsFragment, j, j2, null), 1, (Object) null));
            }
        });
        getChildFragmentManager().g0("VideoTeamPkLeaderInviteDialog_RESULT_OK", this, new qvd(5));
        getChildFragmentManager().g0("VideoTeamPkUserInviteDialog_RESULT_OK", this, new qvd(5));
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onViewCreated(View view, Bundle bundle) {
        RoomInfo currentRoomInfo;
        view.getClass();
        super.onViewCreated(view, bundle);
        int i = 0;
        if (AvRoomDataManager.get().checkMicInfo(this.L).booleanValue() && (currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo()) != null) {
            c8(currentRoomInfo, false);
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((fh5) y9eVar).W.setClickCallBack(new f6e(this, i));
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        VideoEmojiClickLayout videoEmojiClickLayout = ((fh5) y9eVar2).h;
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        videoEmojiClickLayout.a = ((fh5) y9eVar3).i;
        U8().setStartClickCallBack(new h6e(this, 1));
        int i2 = 4;
        U8().setTeamClickCallBack(new h6e(this, i2));
        y9e y9eVar4 = this.i;
        y9eVar4.getClass();
        CommonViewExtKt.setOneClickListener(((fh5) y9eVar4).d, new f6e(this, i2));
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ComingMsgView p7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).f;
    }

    public final void p9() {
        AvRoomVideoTeamPkData avRoomVideoTeamPkData = AvRoomVideoTeamPkData.INSTANCE;
        if (avRoomVideoTeamPkData.isInPK()) {
            boolean zIsMyLeader = avRoomVideoTeamPkData.isMyLeader();
            long j = this.b;
            if (!zIsMyLeader) {
                Bundle bundleD = pze.d(j, "roomId");
                VideoTeamUserStateDialog videoTeamUserStateDialog = new VideoTeamUserStateDialog();
                videoTeamUserStateDialog.setArguments(bundleD);
                showDialogFragment(videoTeamUserStateDialog);
                return;
            }
            VideoTeamPkTeamDialog videoTeamPkTeamDialog = new VideoTeamPkTeamDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("roomId", j);
            videoTeamPkTeamDialog.setArguments(bundle);
            showDialogFragment(videoTeamPkTeamDialog);
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_PK_entrance_1670);
        y9e y9eVar = this.i;
        y9eVar.getClass();
        boolean z = ((fh5) y9eVar).A.e;
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        int countDown = ((fh5) y9eVar2).A.getCountDown();
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("is1v1Pk", z);
        bundle2.putInt("countDown", countDown);
        VideoPkEnterDialog videoPkEnterDialog = new VideoPkEnterDialog();
        videoPkEnterDialog.setArguments(bundle2);
        showDialogFragment(videoPkEnterDialog);
    }

    @Override // defpackage.h76
    public final void q3(RoomMicroApplyInfo roomMicroApplyInfo) {
        if (roomMicroApplyInfo == null) {
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        final VideoMasterBottomView videoMasterBottomView = ((fh5) y9eVar).c;
        getMvpPresenter().getClass();
        boolean z = !((Boolean) ml2.t(Boolean.FALSE, SpEvent.isLianMicroUsed)).booleanValue();
        boolean z2 = roomMicroApplyInfo.getApplyTotal() > 0;
        pa7 pa7Var = videoMasterBottomView.f;
        CommonViewExtKt.visible(pa7Var.f, z);
        pa7Var.e.setSelected(z2);
        SVGAImageView sVGAImageView = pa7Var.k;
        if (z2) {
            sVGAImageView.i();
        } else {
            sVGAImageView.m();
        }
        sVGAImageView.setOnClickListener(new View.OnClickListener() { // from class: r4e
            public final void onClick(View view) {
                int i = VideoMasterBottomView.g;
                t2e t2eVar = videoMasterBottomView.get_connectMicroDelegate();
                if (t2eVar != null) {
                    ((VideoRoomDetailsFragment) t2eVar).h9();
                }
            }
        });
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final DragView q7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).e;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final VideoEmojiShowLayout r7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).i;
    }

    @Override // defpackage.hd9
    public final void s0() {
        PkPreparedStartFriendDialog.j.getClass();
        PkPreparedStartFriendDialog pkPreparedStartFriendDialog = new PkPreparedStartFriendDialog();
        pkPreparedStartFriendDialog.g.setValue(pkPreparedStartFriendDialog, PkPreparedStartFriendDialog.k[0], this);
        showDialogFragment(pkPreparedStartFriendDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final RightEnterLeftOutAnimLayout s7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).j;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub t7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).l;
    }

    @Override // defpackage.hd9
    public final void u3() {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().m0();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub u7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).P;
    }

    @Override // defpackage.e5e
    public final void v0(int i) {
        wt6.Y(this.k0, ric.c(i, "videoOwnerMicroViewDelegateRtcRenderError --> microPosition : ", " ; stopCurrentPk : false."), new long[]{701, 500});
        toast(getString(R.string.pk_render_video_error));
        getMvpPresenter().n0(false);
    }

    @Override // defpackage.hd9
    public final void v6(HomeRoom homeRoom) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().e0(homeRoom);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftComboMissionTipBannerLayout v7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).m;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub w7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).n;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftSendComboMissionView x7() {
        fh5 fh5Var = (fh5) this.i;
        if (fh5Var != null) {
            return fh5Var.g;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftLazyView y7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).o;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub z7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((fh5) y9eVar).Q;
    }
}