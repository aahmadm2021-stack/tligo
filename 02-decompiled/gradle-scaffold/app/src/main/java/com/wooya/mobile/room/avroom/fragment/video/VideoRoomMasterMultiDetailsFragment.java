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
import com.juxiao.androidx.widget.DrawableTextView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.SpEvent;
import com.wooya.mobile.room.avroom.activity.VideoRoomSettingActivity;
import com.wooya.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog;
import com.wooya.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog;
import com.wooya.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog;
import com.wooya.mobile.room.avroom.dialog.multi.MultiUserInfoDialog;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment;
import com.wooya.mobile.room.avroom.widget.anim.RightEnterLeftOutAnimLayout;
import com.wooya.mobile.room.avroom.widget.bottom.VideoMultiMasterBottomView;
import com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.wooya.mobile.room.avroom.widget.enter.ComingMsgView;
import com.wooya.mobile.room.avroom.widget.gift.GiftLazyView;
import com.wooya.mobile.room.avroom.widget.lucky.BlessingBigView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyCountDownView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.wooya.mobile.room.avroom.widget.micro.VideoMultiMicroView;
import com.wooya.mobile.room.avroom.widget.micro.VideoMultiMicroView$bindRoom$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.widget.micro.view.AudioRoomPropLayout;
import com.wooya.mobile.room.avroom.widget.msg.MessageView;
import com.wooya.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.wooya.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.wooya.mobile.room.avroom.widget.room.ShareResultView;
import com.wooya.mobile.room.avroom.widget.room.VideoEmojiClickLayout;
import com.wooya.mobile.room.avroom.widget.room.VideoEmojiShowLayout;
import com.wooya.mobile.room.gift.widget.GiftComboMissionTipBannerLayout;
import com.wooya.mobile.room.gift.widget.GiftPagerSelector;
import com.wooya.mobile.room.gift.widget.GiftSendComboMissionView;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyView;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyViewPager;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.wooya.mobile.ui.widget.drag.DragView;
import defpackage.eh5;
import defpackage.it8;
import defpackage.m6e;
import defpackage.ra7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective
 * Domain Role Signals: MultiMicroApplyMasterDialog, RoomMasterBackgroundDialog, roomMasterBackgroundDialog, roomMasterBackgroundDialog2, multiMicroApplyMasterDialogH
 * Key Role Branches:
 *   - L347 [Host / Master / Slave]: if (roomMasterBackgroundDialog != null) {
 */
public final class VideoRoomMasterMultiDetailsFragment extends Hilt_VideoRoomMasterMultiDetailsFragment<eh5> implements it8, m6e {
    public static final /* synthetic */ int v1 = 0;
    public boolean V0;
    public RoomMasterBackgroundDialog k1;
    public final String k0 = "VideoRoomMasterMultiDetailsFragment";
    public int a1 = 4;

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyBagFloatView A7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).p;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyCountDownView B7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).r;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub C7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).M;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub D7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).N;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub E7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).O;
    }

    @Override // defpackage.m6e
    public final void F5() {
        wt6.Y(this.k0, "exit room -- 用户主动退出房间。", new long[]{400, 701});
        K8();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyPoundView F7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).q;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageGiftNotifyView G7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).s;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment, defpackage.wya
    public final void H3(int i, boolean z) {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        kj2 layoutParams = ((eh5) y9eVar).u.getLayoutParams();
        kj2 kj2Var = layoutParams instanceof kj2 ? layoutParams : null;
        if (kj2Var != null) {
            if (z) {
                y9e y9eVar2 = this.i;
                y9eVar2.getClass();
                kj2Var.i = ((eh5) y9eVar2).v.getId();
                kj2Var.l = 0;
                kj2Var.j = -1;
                kj2Var.k = -1;
                ((ViewGroup.MarginLayoutParams) kj2Var).bottomMargin = getResources().getDimensionPixelOffset(R.dimen.dp_16) + i;
            } else {
                kj2Var.i = -1;
                kj2Var.l = -1;
                y9e y9eVar3 = this.i;
                y9eVar3.getClass();
                kj2Var.j = ((eh5) y9eVar3).v.getId();
                y9e y9eVar4 = this.i;
                y9eVar4.getClass();
                kj2Var.k = ((eh5) y9eVar4).c.getId();
                ((ViewGroup.MarginLayoutParams) kj2Var).bottomMargin = 0;
            }
            y9e y9eVar5 = this.i;
            y9eVar5.getClass();
            ((eh5) y9eVar5).u.setLayoutParams(kj2Var);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, defpackage.vc9
    public final void H4(long j, int i, IMChatRoomMember iMChatRoomMember) {
        if (getMvpPresenter().i() == null) {
            return;
        }
        getMvpPresenter().getClass();
        RoomQueueInfo roomQueueInfoK = BaseRoomDetailPresenter.k(i);
        RoomMicInfo roomMicInfo = roomQueueInfoK != null ? roomQueueInfoK.mRoomMicInfo : null;
        if (iMChatRoomMember == null && i == -1) {
            getMvpPresenter().getClass();
            iMChatRoomMember = AvRoomDataManager.get().getRoomOwnerDefaultMemberInfo();
            if (iMChatRoomMember != null) {
                iMChatRoomMember.setDefaultInfo(true);
            } else {
                iMChatRoomMember = null;
            }
        }
        if (iMChatRoomMember == null || roomMicInfo == null) {
            return;
        }
        if (getMvpPresenter().isMyself(iMChatRoomMember.getAccount())) {
            B8();
            return;
        }
        MultiUserInfoDialog.g.getClass();
        MultiUserInfoDialog multiUserInfoDialogU = vu4.u(i, iMChatRoomMember, false, true);
        multiUserInfoDialogU.c.setValue(multiUserInfoDialogU, MultiUserInfoDialog.h[0], this);
        showDialogFragment(multiUserInfoDialogU);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageGiftNotifyViewPager H7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).t;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageView I7() {
        eh5 eh5Var = (eh5) this.i;
        if (eh5Var != null) {
            return eh5Var.u;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.micro.a J7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).v;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub K7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).w;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final DrawableTextView M8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).C;
    }

    @Override // defpackage.h76
    public final void N0(RoomMicroApplyInfo roomMicroApplyInfo) {
        if (roomMicroApplyInfo == null) {
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        final VideoMultiMasterBottomView videoMultiMasterBottomView = ((eh5) y9eVar).d;
        getMvpPresenter().getClass();
        boolean z = !((Boolean) ml2.t(Boolean.FALSE, SpEvent.isLianMicroUsed)).booleanValue();
        boolean z2 = roomMicroApplyInfo.getTotal() > 0;
        ra7 ra7Var = videoMultiMasterBottomView.f;
        CommonViewExtKt.visible(ra7Var.f, z);
        ra7Var.e.setSelected(z2);
        SVGAImageView sVGAImageView = ra7Var.k;
        if (z2) {
            sVGAImageView.i();
        } else {
            sVGAImageView.m();
        }
        sVGAImageView.setOnClickListener(new View.OnClickListener() { // from class: w4e
            public final void onClick(View view) {
                int i = VideoMultiMasterBottomView.g;
                t2e t2eVar = videoMultiMasterBottomView.get_connectMicroDelegate();
                if (t2eVar != null) {
                    ((VideoRoomDetailsFragment) t2eVar).h9();
                }
            }
        });
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final TextView N7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).E;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub N8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).P;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ShareResultView O7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).z;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final VideoOnlineMembersView O8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).x;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final View P7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).A;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final DrawableTextView Q8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).B;
    }

    @Override // defpackage.it8
    public final void R(IMChatRoomMember iMChatRoomMember) {
        iMChatRoomMember.getClass();
        GiftPagerSelector giftPagerSelectorA = Q7().a(w7());
        giftPagerSelectorA.setupView(iMChatRoomMember);
        giftPagerSelectorA.set_delegate(this);
        giftPagerSelectorA.d0();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub S8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).Q;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final RecycledImageView T8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).o;
    }

    @Override // defpackage.vc9
    public final void X0(int i) {
        k9(i, false);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void X6() {
        super.X6();
        this.V0 = true;
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((eh5) y9eVar).v.q();
        RoomMasterBackgroundDialog roomMasterBackgroundDialog = this.k1;
        if (roomMasterBackgroundDialog != null) { // [ROLE: Host / Master / Slave]
            roomMasterBackgroundDialog.dismiss();
        }
        this.k1 = null;
        RoomMasterBackgroundDialog roomMasterBackgroundDialog2 = new RoomMasterBackgroundDialog();
        this.k1 = roomMasterBackgroundDialog2;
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

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Y6() {
        super.Y6();
        getMvpPresenter().Y(-1, true);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Y7(GiftReceiveInfo giftReceiveInfo) {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        AudioRoomPropLayout audioRoomPropLayout = ((eh5) y9eVar).b;
        eh5 eh5Var = (eh5) this.i;
        audioRoomPropLayout.f(giftReceiveInfo, eh5Var != null ? eh5Var.v : null);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Z6(long j) {
        super.Z6(j);
        y9e y9eVar = this.i;
        y9eVar.getClass();
        VideoMultiMicroView videoMultiMicroView = ((eh5) y9eVar).v;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        np2 np2VarD = ep.D(videoMultiMicroView);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD, (dp2) null, new VideoMultiMicroView$bindRoom$$inlined$observeRoomEvent$1(j, null, videoMultiMicroView), 1, (Object) null);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Z7(GiftReceiveInfo giftReceiveInfo) {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        AudioRoomPropLayout audioRoomPropLayout = ((eh5) y9eVar).b;
        eh5 eh5Var = (eh5) this.i;
        audioRoomPropLayout.f(giftReceiveInfo, eh5Var != null ? eh5Var.v : null);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void c8(RoomInfo roomInfo, boolean z) {
        super.c8(roomInfo, false);
        if (this.g) {
            return;
        }
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        if (roomInfo.isOpenFeeRoom()) {
            mvpPresenter.R(roomInfo);
        }
        getMvpPresenter().P();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        TextView textView = ((eh5) y9eVar).D;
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
        SVGAImageView sVGAImageView = ((eh5) y9eVar).d.f.b;
        sVGAImageView.getClass();
        a9b.e(sVGAImageView, "roomGift/ic_room_gift.svga", SvgaLoading.SourceType.ASSET, false, 12);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final void d9() {
        getMvpPresenter().P();
        jkf jkfVar = MultiMicroApplyMasterDialog.j;
        long j = this.b;
        jkfVar.getClass();
        MultiMicroApplyMasterDialog multiMicroApplyMasterDialogH = jkf.h(0, -2, j);
        multiMicroApplyMasterDialogH.f.setValue(multiMicroApplyMasterDialogH, MultiMicroApplyMasterDialog.k[0], this);
        showDialogFragment(multiMicroApplyMasterDialogH);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void f8(RoomEvent roomEvent) {
        super.f8(roomEvent);
        if (roomEvent == null || getMvpPresenter() == null) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 6) {
            getMvpPresenter().P();
            if (Intrinsics.b(String.valueOf(AvRoomDataManager.get().getMainAareUid()), roomEvent.getAccount())) {
                AvRoomDataManager.get().setMainAareUid(0L);
                getMvpPresenter().l0(this.b, 0L);
                return;
            }
            return;
        }
        if (event == 41) {
            getMvpPresenter().P();
            return;
        }
        if (event != 67) {
            switch (event) {
                case 55:
                case 56:
                case 57:
                    N0(roomEvent.getRoomMicroApplyInfo());
                    break;
            }
            return;
        }
        Long roomId = roomEvent.getRoomId();
        String clientType = roomEvent.getClientType();
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI != null && roomId.longValue() == roomInfoI.getRoomId() && Intrinsics.b(clientType, LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE)) {
            getMvpPresenter().h("exit room -- CODE_FORCE_ON_LIVE clientType : " + clientType);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub g7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).y;
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_video_master_multi_room_detail;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub h7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).G;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub k7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).H;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void k8(int i) {
        RoomMicInfo roomMicInfo;
        RoomMicInfo roomMicInfo2;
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
            this.V0 = false;
            return;
        }
        if (i == 15) {
            if (getMvpPresenter().i() != null && IMNetEaseManager.get().isImRoomConnection()) {
                RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
                if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mChatRoomMember : null) == null || (roomMicInfo = roomQueueMemberInfoMyself.mRoomMicInfo) == null) {
                    return;
                }
                getMvpPresenter().G(-1, !roomMicInfo.isVideoMedia());
                return;
            }
            return;
        }
        if (i == 17) {
            showDialogFragment(new LiveRoomFaceUnityDialog());
            return;
        }
        if (i == 32) {
            if (AvRoomDataManager.get().getMainAareUid() == this.L) {
                getMvpPresenter().l0(this.b, 0L);
                return;
            } else {
                getMvpPresenter().l0(this.b, this.L);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Multi_person_room_click_to_enlarge_the_screen_v1_5_9_0);
                return;
            }
        }
        if (i != 10) {
            if (i != 11) {
                return;
            }
            getMvpPresenter().getClass();
            BaseRoomDetailPresenter.y();
            y9e y9eVar = this.i;
            y9eVar.getClass();
            ((eh5) y9eVar).v.t();
            return;
        }
        RoomQueueInfo roomQueueMemberInfoMyself2 = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself2 != null ? roomQueueMemberInfoMyself2.mChatRoomMember : null) == null || (roomMicInfo2 = roomQueueMemberInfoMyself2.mRoomMicInfo) == null || !roomMicInfo2.isVideoMedia()) {
            return;
        }
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        com.tongdaxing.erban.lib_stream.a.a.x();
    }

    public final void k9(int i, boolean z) {
        getMvpPresenter().getClass();
        RoomQueueInfo roomQueueInfoK = BaseRoomDetailPresenter.k(i);
        if (roomQueueInfoK == null || i == -1) {
            return;
        }
        ArrayList arrayList = new ArrayList(z ? 2 : 1);
        if (z) {
            arrayList.add(new te1(getString(R.string.invite_text), new v73(this, i, 5)));
        }
        arrayList.add(new te1(getString(roomQueueInfoK.mRoomMicInfo.isMicLock() ? R.string.unlock_mic : R.string.lock_mic), new g32(this, i, roomQueueInfoK, 8)));
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.g(getString(R.string.cancel), arrayList);
        }
    }

    @Override // defpackage.vc9
    public final void l6(int i) {
        k9(i, true);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub l7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).I;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final BlessingBigView m7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).F;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub n7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).J;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void n8() {
        VideoRoomMasterExitDialog.f.getClass();
        VideoRoomMasterExitDialog videoRoomMasterExitDialog = new VideoRoomMasterExitDialog();
        videoRoomMasterExitDialog.d.setValue(videoRoomMasterExitDialog, VideoRoomMasterExitDialog.g[0], this);
        showDialogFragment(videoRoomMasterExitDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.bottom.a o7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void o8(int i, int i2, long j) {
        if (this.i == null) {
            return;
        }
        GiftPagerSelector giftPagerSelectorA = Q7().a(w7());
        getMvpPresenter().getClass();
        if (BaseRoomDetailPresenter.p(j)) {
            SparseArray sparseArray = AvRoomDataManager.get().mMicQueueMemberMap;
            sparseArray.getClass();
            SparseArray sparseArray2 = AvRoomDataManager.get().mPkMicQueueMemberMap;
            sparseArray2.getClass();
            giftPagerSelectorA.l0(sparseArray, sparseArray2, j, i);
        } else {
            getMvpPresenter().getClass();
            if (AvRoomDataManager.get().isOnMic(j)) {
                SparseArray sparseArray3 = AvRoomDataManager.get().mMicQueueMemberMap;
                sparseArray3.getClass();
                SparseArray sparseArray4 = AvRoomDataManager.get().mPkMicQueueMemberMap;
                sparseArray4.getClass();
                giftPagerSelectorA.l0(sparseArray3, sparseArray4, j, i);
            } else {
                giftPagerSelectorA.k0(i, j);
            }
        }
        giftPagerSelectorA.l = i2;
        giftPagerSelectorA.set_delegate(this);
        giftPagerSelectorA.d0();
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        eh5 eh5VarBind = eh5.bind(layoutInflater.inflate(R.layout.fragment_video_master_multi_room_detail, viewGroup, false));
        this.i = eh5VarBind;
        ConstraintLayout constraintLayout = eh5VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onDestroyView() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((eh5) y9eVar).h.a = null;
        super.onDestroyView();
    }

    public final void onFindViews() {
        super/*com.tongdaxing.xchat_core.callback.IActivityBase*/.onFindViews();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((eh5) y9eVar).v.n(this.a1, 0L);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        this.a1 = bundle != null ? bundle.getInt("ROOM_SEAT_COUNT", 4) : 4;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onResume() {
        super.onResume();
        if (!this.V0) {
            this.V0 = true;
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((eh5) y9eVar).v.r();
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
        CommonViewExtKt.visible(((eh5) y9eVar).d.f.a, true);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        VideoEmojiClickLayout videoEmojiClickLayout = ((eh5) y9eVar2).h;
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        videoEmojiClickLayout.a = ((eh5) y9eVar3).i;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ComingMsgView p7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).f;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final DragView q7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).e;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final VideoEmojiShowLayout r7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).i;
    }

    @Override // defpackage.it8
    public final void s1(IMChatRoomMember iMChatRoomMember) {
        iMChatRoomMember.getClass();
        long longAccount = iMChatRoomMember.getLongAccount();
        UserInfo userInfo = iMChatRoomMember.toUserInfo();
        userInfo.getClass();
        E8(longAccount, userInfo);
    }

    @Override // defpackage.it8
    public final void s4(IMChatRoomMember iMChatRoomMember, int i) {
        iMChatRoomMember.getClass();
        getMvpPresenter().getClass();
        RoomQueueInfo roomQueueInfoK = BaseRoomDetailPresenter.k(i);
        if (roomQueueInfoK == null) {
            return;
        }
        IMChatRoomMember iMChatRoomMember2 = roomQueueInfoK.mChatRoomMember;
        RoomMicInfo roomMicInfo = roomQueueInfoK.mRoomMicInfo;
        if (iMChatRoomMember2 == null || roomMicInfo == null) {
            wt6.F(this.k0, ric.c(i, "operatorMicroMuteState : microPosition : ", " ; roomQueueInfo == null"), new long[]{701});
            return;
        }
        BaseRoomDetailPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        mvpPresenter.s(i, roomMicInfo.isMicMute(), null);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final RightEnterLeftOutAnimLayout s7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).j;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub t7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).k;
    }

    @Override // defpackage.it8
    public final void u1(IMChatRoomMember iMChatRoomMember, int i) {
        iMChatRoomMember.getClass();
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI != null && AvRoomDataManager.get().isOnMic(iMChatRoomMember.getLongAccount())) {
            IMNetEaseManager.get().kickMicroPhoneBySdk(i, iMChatRoomMember.getLongAccount(), roomInfoI.getRoomId());
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub u7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).K;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftComboMissionTipBannerLayout v7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).l;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub w7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).m;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftSendComboMissionView x7() {
        eh5 eh5Var = (eh5) this.i;
        if (eh5Var != null) {
            return eh5Var.g;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftLazyView y7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).n;
    }

    @Override // defpackage.vc9
    public final void z3(IMChatRoomMember iMChatRoomMember) {
        g9(iMChatRoomMember);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub z7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((eh5) y9eVar).L;
    }
}