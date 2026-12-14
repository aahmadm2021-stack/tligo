package com.wooya.mobile.room.avroom.fragment.video;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.screen.ConstraintRootView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.RxUtilsKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.im.bean.NotifyInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.SpEvent;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.activity.VideoRoomSettingActivity;
import com.wooya.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog;
import com.wooya.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog;
import com.wooya.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog;
import com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailsFragment;
import com.wooya.mobile.room.avroom.widget.anim.RightEnterLeftOutAnimLayout;
import com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.wooya.mobile.room.avroom.widget.enter.ClearScreenPointView;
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
import com.wooya.mobile.room.avroom.widget.tip.RoomNotifyTipLayout;
import com.wooya.mobile.room.blindbox.FloatBlindBoxView;
import com.wooya.mobile.room.gift.widget.GiftComboMissionTipBannerLayout;
import com.wooya.mobile.room.gift.widget.GiftPagerSelector;
import com.wooya.mobile.room.gift.widget.GiftSendComboMissionView;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyView;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyViewPager;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.wooya.mobile.ui.widget.drag.DragView;
import defpackage.b12;
import defpackage.c7e;
import defpackage.d7e;
import defpackage.e7e;
import defpackage.f7e;
import defpackage.ih5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;

@ev2(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Co-Host / Slave
 * Detected Roles: Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: MultiMicroApplyListDialog, RoomMasterBackgroundDialog, roomMasterBackgroundDialog, roomMasterBackgroundDialog2, multiMicroApplyListDialog, isAnchor
 * Key Role Branches:
 *   - L426 [Host / Master / Slave]: if (roomMasterBackgroundDialog != null) {
 *   - L556 [Self vs Other]: if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
 *   - L564 [Self vs Other]: if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
 *   - L571 [Host / Master / Slave]: if ((currentUserInfo == null ? false : currentUserInfo.isAnchor()) || (dialogManager = getDialog
 *   - L736 [Host / Master / Slave]: if (multiMicroApplyListDialog != null) {
 */
public final class VideoRoomSlaveMultiDetailsFragment extends Hilt_VideoRoomSlaveMultiDetailsFragment<ih5> implements w46 {
    public boolean V0;
    public MultiMicroApplyListDialog k1;
    public RoomMasterBackgroundDialog v1;
    public static final /* synthetic */ kx6[] y1 = {new MutablePropertyReference1Impl(VideoRoomSlaveMultiDetailsFragment.class, "_clearScreenHelper", "get_clearScreenHelper()Lcom/juxiao/screen/ClearScreenHelper;", 0)};
    public static final px9 x1 = new px9(9);
    public final String k0 = "VideoRoomSlaveMultiDetailsFragment";
    public final WeakReferenceDelegate a1 = new WeakReferenceDelegate();

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyBagFloatView A7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).s;
    }

    public final void B5() {
        AvRoomDataManager.get().setNotClearScreen(true);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyCountDownView B7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).u;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub C7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).R;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub D7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).S;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub E7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).T;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyPoundView F7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).t;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageGiftNotifyView G7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).v;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment, defpackage.wya
    public final void H3(int i, boolean z) {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        kj2 layoutParams = ((ih5) y9eVar).x.getLayoutParams();
        kj2 kj2Var = layoutParams instanceof kj2 ? layoutParams : null;
        if (kj2Var != null) {
            if (z) {
                y9e y9eVar2 = this.i;
                y9eVar2.getClass();
                kj2Var.i = ((ih5) y9eVar2).y.getId();
                kj2Var.l = 0;
                kj2Var.j = -1;
                kj2Var.k = -1;
                ((ViewGroup.MarginLayoutParams) kj2Var).bottomMargin = getResources().getDimensionPixelOffset(R.dimen.dp_16) + i;
            } else {
                kj2Var.i = -1;
                kj2Var.l = -1;
                y9e y9eVar3 = this.i;
                y9eVar3.getClass();
                kj2Var.j = ((ih5) y9eVar3).y.getId();
                y9e y9eVar4 = this.i;
                y9eVar4.getClass();
                kj2Var.k = ((ih5) y9eVar4).c.getId();
                ((ViewGroup.MarginLayoutParams) kj2Var).bottomMargin = 0;
            }
            y9e y9eVar5 = this.i;
            y9eVar5.getClass();
            ((ih5) y9eVar5).x.setLayoutParams(kj2Var);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, defpackage.vc9
    public final void H4(long j, int i, IMChatRoomMember iMChatRoomMember) {
        int i2;
        IMChatRoomMember roomOwnerDefaultMemberInfo = iMChatRoomMember;
        if (getMvpPresenter().i() == null) {
            return;
        }
        getMvpPresenter().getClass();
        RoomQueueInfo roomQueueInfoK = BaseRoomDetailPresenter.k(i);
        RoomMicInfo roomMicInfo = roomQueueInfoK != null ? roomQueueInfoK.mRoomMicInfo : null;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = roomOwnerDefaultMemberInfo;
        final int i3 = 1;
        if (roomOwnerDefaultMemberInfo == null) {
            i2 = i;
            if (i2 == -1) {
                getMvpPresenter().getClass();
                roomOwnerDefaultMemberInfo = AvRoomDataManager.get().getRoomOwnerDefaultMemberInfo();
                if (roomOwnerDefaultMemberInfo != null) {
                    roomOwnerDefaultMemberInfo.setDefaultInfo(true);
                } else {
                    roomOwnerDefaultMemberInfo = null;
                }
                objectRef.element = roomOwnerDefaultMemberInfo;
            }
        } else {
            i2 = i;
        }
        if (roomOwnerDefaultMemberInfo == null || roomMicInfo == null) {
            return;
        }
        if (getMvpPresenter().isMyself(((IMChatRoomMember) objectRef.element).getAccount())) {
            B8();
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!getMvpPresenter().o()) {
            D8(((IMChatRoomMember) objectRef.element).getLongAccount());
            return;
        }
        final int i4 = 0;
        arrayList.add(new te1(getString(R.string.gift_action), new se1(this) { // from class: h7e
            public final /* synthetic */ VideoRoomSlaveMultiDetailsFragment b;

            {
                this.b = this;
            }

            public final void onClick() {
                int i5 = i4;
                Ref.ObjectRef objectRef2 = objectRef;
                VideoRoomSlaveMultiDetailsFragment videoRoomSlaveMultiDetailsFragment = this.b;
                switch (i5) {
                    case 0:
                        px9 px9Var = VideoRoomSlaveMultiDetailsFragment.x1;
                        BaseRoomDetailsFragment.p8(videoRoomSlaveMultiDetailsFragment, ((IMChatRoomMember) objectRef2.element).getLongAccount(), 0, 6);
                        break;
                    default:
                        px9 px9Var2 = VideoRoomSlaveMultiDetailsFragment.x1;
                        videoRoomSlaveMultiDetailsFragment.D8(((IMChatRoomMember) objectRef2.element).getLongAccount());
                        break;
                }
            }
        }));
        arrayList.add(new te1(getString(R.string.see_data), new se1(this) { // from class: h7e
            public final /* synthetic */ VideoRoomSlaveMultiDetailsFragment b;

            {
                this.b = this;
            }

            public final void onClick() {
                int i5 = i3;
                Ref.ObjectRef objectRef2 = objectRef;
                VideoRoomSlaveMultiDetailsFragment videoRoomSlaveMultiDetailsFragment = this.b;
                switch (i5) {
                    case 0:
                        px9 px9Var = VideoRoomSlaveMultiDetailsFragment.x1;
                        BaseRoomDetailsFragment.p8(videoRoomSlaveMultiDetailsFragment, ((IMChatRoomMember) objectRef2.element).getLongAccount(), 0, 6);
                        break;
                    default:
                        px9 px9Var2 = VideoRoomSlaveMultiDetailsFragment.x1;
                        videoRoomSlaveMultiDetailsFragment.D8(((IMChatRoomMember) objectRef2.element).getLongAccount());
                        break;
                }
            }
        }));
        addDisposable(RxUtilsKt.observeOnMainThread$default(getMvpPresenter().n(((IMChatRoomMember) objectRef.element).getLongAccount(), j), (Function1) new yd9(this, objectRef, arrayList, roomMicInfo, i2), (Function1) null, (Function0) null, false, 14, (Object) null));
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageGiftNotifyViewPager H7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).w;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageView I7() {
        ih5 ih5Var = (ih5) this.i;
        if (ih5Var != null) {
            return ih5Var.x;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.micro.a J7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).y;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final RoomNotifyTipLayout M7() {
        ih5 ih5Var = (ih5) this.i;
        if (ih5Var != null) {
            return ih5Var.z;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final DrawableTextView M8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).G;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final TextView N7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).I;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub N8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).U;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ShareResultView O7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).D;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final VideoOnlineMembersView O8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).A;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final View P7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).E;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final DrawableTextView Q8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).F;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final RecycledImageView R8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).q;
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
        return ((ih5) y9eVar).V;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final RecycledImageView T8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).r;
    }

    @Override // defpackage.vc9
    public final void X0(int i) {
        RoomMicInfo roomMicInfo;
        getMvpPresenter().getClass();
        RoomQueueInfo roomQueueInfoK = BaseRoomDetailPresenter.k(i);
        if (roomQueueInfoK == null || (roomMicInfo = roomQueueInfoK.mRoomMicInfo) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!getMvpPresenter().o()) {
            toast(AvRoomDataManager.get().isOwnerOnMic() ? R.string.can_not_up_lock_mic : R.string.mic_has_locked);
            return;
        }
        arrayList.add(new te1(getString(roomMicInfo.isMicLock() ? R.string.unlock_mic : R.string.lock_mic), new f7e(this, i, roomMicInfo, 0)));
        arrayList.add(new te1(getString(R.string.move_to_mic), new e7e(this, i, 4)));
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.g(getString(R.string.cancel), arrayList);
        }
    }

    @Override // defpackage.h76
    public final void X1() {
        if (getMvpPresenter().i() == null) {
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((ih5) y9eVar).d.O();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void X6() {
        super.X6();
        this.V0 = true;
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((ih5) y9eVar).y.q();
        RoomMasterBackgroundDialog roomMasterBackgroundDialog = this.v1;
        if (roomMasterBackgroundDialog != null) { // [ROLE: Host / Master / Slave]
            roomMasterBackgroundDialog.dismiss();
        }
        this.v1 = null;
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
            return;
        }
        RoomMasterBackgroundDialog roomMasterBackgroundDialog2 = new RoomMasterBackgroundDialog();
        this.v1 = roomMasterBackgroundDialog2;
        showDialogFragment(roomMasterBackgroundDialog2);
        getMvpPresenter().Y(roomQueueMemberInfoMyself.mRoomMicInfo.getPosition(), false);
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
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
            return;
        }
        getMvpPresenter().Y(roomQueueMemberInfoMyself.mRoomMicInfo.getPosition(), true);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Y7(GiftReceiveInfo giftReceiveInfo) {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        AudioRoomPropLayout audioRoomPropLayout = ((ih5) y9eVar).b;
        ih5 ih5Var = (ih5) this.i;
        audioRoomPropLayout.f(giftReceiveInfo, ih5Var != null ? ih5Var.y : null);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Z6(long j) {
        super.Z6(j);
        y9e y9eVar = this.i;
        y9eVar.getClass();
        VideoMultiMicroView videoMultiMicroView = ((ih5) y9eVar).y;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        np2 np2VarD = ep.D(videoMultiMicroView);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD, (dp2) null, new VideoMultiMicroView$bindRoom$$inlined$observeRoomEvent$1(j, null, videoMultiMicroView), 1, (Object) null);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Z7(GiftReceiveInfo giftReceiveInfo) {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        AudioRoomPropLayout audioRoomPropLayout = ((ih5) y9eVar).b;
        ih5 ih5Var = (ih5) this.i;
        audioRoomPropLayout.f(giftReceiveInfo, ih5Var != null ? ih5Var.y : null);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void c8(RoomInfo roomInfo, boolean z) {
        super.c8(roomInfo, false);
        if (this.g) {
            return;
        }
        b12 b12VarY8 = Y8();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        b12VarY8.a(((ih5) y9eVar).O);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        ((ih5) y9eVar2).y.n(roomInfo.getSeats(), AvRoomDataManager.get().getMainAareUid());
        X1();
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        TextView textView = ((ih5) y9eVar3).H;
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
        a9b.e(((ih5) y9eVar).p, "roomGift/ic_room_gift.svga", SvgaLoading.SourceType.ASSET, false, 12);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final void d9() {
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null) {
            return;
        }
        if (roomInfo.isFreeMicroState()) {
            if (AvRoomDataManager.get().findMultiMicroFreePosition() == Integer.MIN_VALUE) {
                toast(getString(R.string.no_empty_mic));
                return;
            } else {
                toast(getString(R.string.current_free_mic_mode));
                return;
            }
        }
        k9();
        MultiMicroApplyListDialog.j.getClass();
        MultiMicroApplyListDialog multiMicroApplyListDialog = new MultiMicroApplyListDialog();
        multiMicroApplyListDialog.i.setValue(multiMicroApplyListDialog, MultiMicroApplyListDialog.k[0], this);
        this.k1 = multiMicroApplyListDialog;
        showDialogFragment(multiMicroApplyListDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void f8(RoomEvent roomEvent) {
        jm3 dialogManager;
        super.f8(roomEvent);
        if (roomEvent == null || getMvpPresenter() == null) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 4 || event == 6) {
            if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(false);
                l9();
                return;
            }
            return;
        }
        if (event == 9) {
            if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                k9();
            }
            if (((Boolean) ml2.t(Boolean.FALSE, SpEvent.multiRoomGuestTip)).booleanValue() || !getMvpPresenter().isMyself(roomEvent.getAccount()) || roomEvent.getSwitchMicroPosState()) {
                return;
            }
            UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
            if ((currentUserInfo == null ? false : currentUserInfo.isAnchor()) || (dialogManager = getDialogManager()) == null) { // [ROLE: Host / Master / Slave]
                return;
            }
            dialogManager.j(getString(R.string.tip_tips), getString(R.string.multi_guest_up_micro_tips), false, new qvd(7));
            return;
        }
        if (event == 41) {
            RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
            if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
                AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(false);
                return;
            }
            return;
        }
        if (event == 54) {
            boolean zIsLianMicroAgree = roomEvent.isLianMicroAgree();
            String reason_msg = roomEvent.getReason_msg();
            AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(zIsLianMicroAgree);
            if (!zIsLianMicroAgree) {
                l9();
            }
            X1();
            toast(reason_msg);
            return;
        }
        if (event != 99) {
            if (event == 101) {
                k9();
                return;
            } else {
                if (event != 102) {
                    return;
                }
                toast(R.string.room_owner_forbid_user_mic_tip);
                return;
            }
        }
        NotifyInfo notifyInfo = roomEvent.getNotifyInfo();
        dj6 dj6Var = InviteUpMicroWaitingDialog.j;
        notifyInfo.getClass();
        dj6Var.getClass();
        InviteUpMicroWaitingDialog inviteUpMicroWaitingDialog = new InviteUpMicroWaitingDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("NOTIFY_INFO", notifyInfo);
        inviteUpMicroWaitingDialog.setArguments(bundle);
        inviteUpMicroWaitingDialog.h.setValue(inviteUpMicroWaitingDialog, InviteUpMicroWaitingDialog.k[0], this);
        showDialogFragment(inviteUpMicroWaitingDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub g7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).C;
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_video_slave_multi_room_detail;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub h7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).K;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void initiate() {
        super.initiate();
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        dnd dndVar = new dnd(context, ((ih5) y9eVar).B);
        ConstraintRootView constraintRootView = (ConstraintRootView) dndVar.b;
        if (constraintRootView != null) {
            constraintRootView.setClearSide(1);
        }
        View viewO7 = o7();
        View viewO8 = O8();
        View viewQ8 = Q8();
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        dndVar.c((View[]) Arrays.copyOf(new View[]{viewO7, viewO8, viewQ8, ((ih5) y9eVar2).x, M8(), T8()}, 6));
        dndVar.d = this;
        this.a1.setValue(this, y1[0], dndVar);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final FloatBlindBoxView j7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).e;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub k7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).L;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void k8(int i) {
        RoomMicInfo roomMicInfo;
        RoomQueueInfo roomQueueMemberInfoMyself;
        RoomMicInfo roomMicInfo2;
        super.k8(i);
        if (isAdded()) {
            if (i == 3) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_room_setting);
                startActivity(new Intent(requireContext(), VideoRoomSettingActivity.class));
                return;
            }
            if (i == 5) {
                wt6.Y(this.k0, "exit room -- ROOM_QUIT", new long[]{400, 701});
                getMvpPresenter().h("ROOM_QUIT");
                return;
            }
            if (i == 10) {
                RoomQueueInfo roomQueueMemberInfoMyself2 = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
                if ((roomQueueMemberInfoMyself2 != null ? roomQueueMemberInfoMyself2.mChatRoomMember : null) == null || (roomMicInfo = roomQueueMemberInfoMyself2.mRoomMicInfo) == null || !roomMicInfo.isVideoMedia()) {
                    return;
                }
                y9e y9eVar = this.i;
                y9eVar.getClass();
                com.tongdaxing.erban.lib_stream.a.a.x();
                return;
            }
            if (i == 11) {
                if (AvRoomDataManager.get().getRoomQueueMemberInfoMyself() != null && (roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself()) != null && (roomMicInfo2 = roomQueueMemberInfoMyself.mRoomMicInfo) != null && roomMicInfo2.isMicMute()) {
                    toast(R.string.room_owner_forbid_user_mic_tip);
                    return;
                }
                getMvpPresenter().getClass();
                BaseRoomDetailPresenter.y();
                y9e y9eVar2 = this.i;
                y9eVar2.getClass();
                ((ih5) y9eVar2).y.t();
                return;
            }
            switch (i) {
                case 15:
                    checkPermission(new d7e(this, 0), R.string.ask_again, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"});
                    break;
                case 16:
                    RoomQueueInfo roomQueueMemberInfoMyself3 = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
                    if ((roomQueueMemberInfoMyself3 != null ? roomQueueMemberInfoMyself3.mRoomMicInfo : null) != null && roomQueueMemberInfoMyself3.mChatRoomMember != null) {
                        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
                        int position = roomQueueMemberInfoMyself3.mRoomMicInfo.getPosition();
                        mvpPresenter.getClass();
                        IMNetEaseManager.get().downMicroPhoneBySdk(position, (mi1) null);
                        break;
                    }
                    break;
                case 17:
                    showDialogFragment(new LiveRoomFaceUnityDialog());
                    break;
            }
        }
    }

    public final void k9() {
        MultiMicroApplyListDialog multiMicroApplyListDialog = this.k1;
        if (multiMicroApplyListDialog != null) { // [ROLE: Host / Master / Slave]
            multiMicroApplyListDialog.i.setValue(multiMicroApplyListDialog, MultiMicroApplyListDialog.k[0], (Object) null);
            multiMicroApplyListDialog.dismiss();
        }
        this.k1 = null;
    }

    @Override // defpackage.vc9
    public final void l6(int i) {
        RoomMicInfo roomMicInfo;
        getMvpPresenter().getClass();
        RoomQueueInfo roomQueueInfoK = BaseRoomDetailPresenter.k(i);
        if (roomQueueInfoK == null || (roomMicInfo = roomQueueInfoK.mRoomMicInfo) == null) {
            return;
        }
        if (getMvpPresenter().o()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new te1(getString(R.string.invite_text), new e7e(this, i, 5)));
            arrayList.add(new te1(getString(roomMicInfo.isMicLock() ? R.string.unlock_mic : R.string.lock_mic), new f7e(this, i, roomMicInfo, 1)));
            arrayList.add(new te1(getString(R.string.move_to_mic), new e7e(this, i, 6)));
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.g(getString(R.string.cancel), arrayList);
                return;
            }
            return;
        }
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI == null ? false : roomInfoI.isFreeMicroState()) {
            checkPermission(new e7e(this, i, 7), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"});
            return;
        }
        if (AvRoomDataManager.get().isOwnerOnMic()) {
            toast(getString(R.string.non_free_can_not_move_mic));
            return;
        }
        k9();
        MultiMicroApplyListDialog.j.getClass();
        MultiMicroApplyListDialog multiMicroApplyListDialog = new MultiMicroApplyListDialog();
        multiMicroApplyListDialog.i.setValue(multiMicroApplyListDialog, MultiMicroApplyListDialog.k[0], this);
        this.k1 = multiMicroApplyListDialog;
        showDialogFragment(multiMicroApplyListDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub l7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).M;
    }

    public final void l9() {
        MultiMicroApplyListDialog multiMicroApplyListDialog = this.k1;
        if (multiMicroApplyListDialog != null) { // [ROLE: Host / Master / Slave]
            if (!multiMicroApplyListDialog.isVisible()) { // [ROLE: Host / Master / Slave]
                multiMicroApplyListDialog = null;
            }
            if (multiMicroApplyListDialog != null) { // [ROLE: Host / Master / Slave]
                multiMicroApplyListDialog.e = 1;
                Group group = multiMicroApplyListDialog.h;
                if (group != null) {
                    group.setVisibility(0);
                }
                VideoRoomDetailPresenter mvpPresenter = multiMicroApplyListDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.O(multiMicroApplyListDialog.e);
                }
            }
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final BlessingBigView m7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).J;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub n7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).N;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void n8() {
        ArrayList arrayList = new ArrayList();
        if (getMvpPresenter().hasOfficialUserRole(6)) {
            arrayList.add(new te1(((BaseMvpFragment) this).mContext.getColor(R.color.color_D8281F), getString(R.string.warn_anchor), new d7e(this, 1)));
        }
        if (getMvpPresenter().hasOfficialUserRole(5)) {
            arrayList.add(new te1(((BaseMvpFragment) this).mContext.getColor(R.color.color_D8281F), getString(R.string.kick_out_room), new d7e(this, 2)));
        }
        int i = 4;
        if (getMvpPresenter().hasOfficialUserRole(4)) {
            arrayList.add(new te1(((BaseMvpFragment) this).mContext.getColor(R.color.color_D8281F), getString(R.string.user_block), new d7e(this, 3)));
        }
        arrayList.add(new te1(getString(R.string.exit_the_room), new d7e(this, i)));
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.i(getString(R.string.cancel), arrayList);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.bottom.a o7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).d;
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
        ih5 ih5VarBind = ih5.bind(layoutInflater.inflate(R.layout.fragment_video_slave_multi_room_detail, viewGroup, false));
        this.i = ih5VarBind;
        ConstraintRootView constraintRootView = ih5VarBind.a;
        constraintRootView.getClass();
        return constraintRootView;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onDestroyView() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((ih5) y9eVar).i.a = null;
        k9();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        super.onDestroyView();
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
        ((ih5) y9eVar).y.r();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onSetListener() {
        super.onSetListener();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        CommonViewExtKt.setThrottleClickListener(((ih5) y9eVar).p, new c7e(this, 0));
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
        CommonViewExtKt.visible(((ih5) y9eVar).d.f.a, true);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        VideoEmojiClickLayout videoEmojiClickLayout = ((ih5) y9eVar2).i;
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        videoEmojiClickLayout.a = ((ih5) y9eVar3).j;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ComingMsgView p7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).g;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final DragView q7() {
        ih5 ih5Var = (ih5) this.i;
        if (ih5Var != null) {
            return ih5Var.f;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final VideoEmojiShowLayout r7() {
        ih5 ih5Var = (ih5) this.i;
        if (ih5Var != null) {
            return ih5Var.j;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final RightEnterLeftOutAnimLayout s7() {
        ih5 ih5Var = (ih5) this.i;
        if (ih5Var != null) {
            return ih5Var.k;
        }
        return null;
    }

    public final boolean t4() {
        return Q7().d();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub t7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).l;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub u7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).P;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftComboMissionTipBannerLayout v7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).m;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub w7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).n;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftSendComboMissionView x7() {
        ih5 ih5Var = (ih5) this.i;
        if (ih5Var != null) {
            return ih5Var.h;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftLazyView y7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).o;
    }

    @Override // defpackage.vc9
    public final void z3(IMChatRoomMember iMChatRoomMember) {
        g9(iMChatRoomMember);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub z7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((ih5) y9eVar).Q;
    }
}