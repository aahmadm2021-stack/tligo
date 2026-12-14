package com.wooya.mobile.room.avroom.fragment.base;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.debug.DebugUtils;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.im.bean.ImRoomInit;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.im.constants.IMError;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import com.wooya.mobile.room.activity.RoomFrameLoopActivity;
import com.wooya.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog;
import com.wooya.mobile.room.avroom.fragment.audio.AudioRoomDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.error.RoomFinishFragment;
import com.wooya.mobile.room.avroom.fragment.error.RoomGiftFragment;
import com.wooya.mobile.room.avroom.fragment.video.RoomGameDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailsFragment;
import com.wooya.mobile.room.dialog.InputPwdDialogFragment;
import com.wooya.mobile.room.gift.dialog.LackOfCandyDialog;
import com.wooya.mobile.room.presenter.frame.RoomFramePresenter;
import com.wooya.mobile.ui.widget.view.RoomConstraintLayout;
import defpackage.df5;
import defpackage.gs7;
import defpackage.hx0;
import defpackage.iua;
import defpackage.jua;
import defpackage.wjb;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;

@ev2(RoomFramePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L194 [Host / Master / Slave]: if (imChatRoomMember == null || (roomInfoF = getMvpPresenter().f()) == null || !AvRoomDataManage
 */
public final class RoomBgFragment extends Hilt_RoomBgFragment<w66, RoomFramePresenter> implements w66, wjb {
    public nq6 f;
    public BaseRoomDetailsFragment g;
    public Fragment h;
    public RoomInfoPreloadModel i;
    public df5 j;
    public boolean l;
    public ih8 m;
    public boolean n;
    public boolean o;
    public int p;
    public int r;
    public long s;
    public boolean t;
    public a7c v;
    public boolean w;
    public long k = -1;
    public final int q = 2;
    public final f u = new f();
    public final px0 x = new px0(this, 3);

    public final void S6() {
        df5 df5Var;
        RoomConstraintLayout roomConstraintLayout;
        ih8 ih8Var = this.m;
        if (ih8Var != null && (df5Var = this.j) != null && (roomConstraintLayout = df5Var.a) != null) {
            roomConstraintLayout.removeCallbacks(ih8Var);
        }
        this.m = null;
    }

    public final RoomInfoPreloadModel T6() {
        return this.i;
    }

    public final int U6() {
        return this.p;
    }

    public final Bundle V6() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (!arguments.getBoolean("resumeInit")) {
                arguments = null;
            }
            if (arguments != null) {
                return arguments.getBundle("params");
            }
        }
        return null;
    }

    public final void W6(long j) {
        S6();
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putBoolean("resumeInit", false);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.remove("restoreRoomEntry");
        }
        df5 df5Var = this.j;
        CommonViewExtKt.setVisible(df5Var != null ? df5Var.b : null);
        RoomInfoPreloadModel roomInfoPreloadModel = this.i;
        if (roomInfoPreloadModel == null || roomInfoPreloadModel.getRoomUid() != j) {
            AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
            RoomInfoPreloadModel roomInfoPreloadModel2 = this.i;
            avRoomDataManager.removeJoiningUserId(roomInfoPreloadModel2 != null ? roomInfoPreloadModel2.getRoomUid() : 0L);
        }
        this.l = false;
        if (this.k > 0) {
            RoomFramePresenter mvpPresenter = getMvpPresenter();
            long j2 = this.k;
            com.wooya.mobile.room.model.a aVarG = mvpPresenter.g();
            Long lValueOf = Long.valueOf(j2);
            aVarG.getClass();
            com.wooya.mobile.room.model.a.h(lValueOf);
            this.k = -1L;
        }
        a7c a7cVar = this.v;
        if (a7cVar != null) {
            a7cVar.cancel((CancellationException) null);
        }
        nq6 nq6Var = this.f;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        this.n = false;
        if (!isAdded() || getActivity() == null) {
            return;
        }
        b7();
        BaseRoomDetailsFragment baseRoomDetailsFragment = this.g;
        if (baseRoomDetailsFragment != null) {
            try {
                a0 childFragmentManager = getChildFragmentManager();
                childFragmentManager.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
                aVar.n(baseRoomDetailsFragment);
                aVar.k();
            } catch (Exception unused) {
            }
        }
        this.g = null;
    }

    public final boolean X6(int i) {
        return this.p == i;
    }

    public final void Y6(RoomEvent roomEvent) {
        RoomInfo roomInfoF;
        Long roomId;
        this.k = (roomEvent == null || (roomId = roomEvent.getRoomId()) == null) ? -1L : roomId.longValue();
        if (!isAdded() || getActivity() == null || !this.l || roomEvent == null) {
            return;
        }
        RoomEvent roomEvent2 = roomEvent.getEvent() != 0 ? roomEvent : null;
        if (roomEvent2 != null) {
            int event = roomEvent2.getEvent();
            if (event != 1) {
                int i = this.q;
                if (event == 33) {
                    int i2 = this.r + 1;
                    this.r = i2;
                    if (i2 > i) {
                        getMvpPresenter().e();
                        SingleToastUtil.showToast(R.string.net_error);
                        finish();
                        return;
                    }
                    return;
                }
                if (event == 35) {
                    IMChatRoomMember imChatRoomMember = roomEvent.getChatRoomMessage().getImChatRoomMember();
                    if (imChatRoomMember == null || (roomInfoF = getMvpPresenter().f()) == null || !AvRoomDataManager.get().isRoomOwner(imChatRoomMember.getLongAccount()) || roomInfoF.isAudioLiveRoom()) {
                        return;
                    }
                    RoomFramePresenter mvpPresenter = getMvpPresenter();
                    long roomId2 = roomInfoF.getRoomId();
                    com.wooya.mobile.room.model.a aVarG = mvpPresenter.g();
                    Long lValueOf = Long.valueOf(roomId2);
                    aVarG.getClass();
                    com.wooya.mobile.room.model.a.h(lValueOf);
                    if (this.w) {
                        finish();
                        return;
                    } else {
                        f7(roomInfoF.getRoomType(), roomInfoF.getUid());
                        return;
                    }
                }
                if (event != 41) {
                    if (event != 83) {
                        if (event == 80) {
                            RoomInfoPreloadModel roomInfoPreloadModel = this.i;
                            if (roomInfoPreloadModel != null) {
                                RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                                if (roomInfo == null || roomInfo.getUid() != roomInfoPreloadModel.getRoomUid()) {
                                    getMvpPresenter().l(roomInfoPreloadModel);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (event != 81) {
                            return;
                        }
                    }
                    int i3 = this.r + 1;
                    this.r = i3;
                    if (i3 > i) {
                        SingleToastUtil.showToast(R.string.net_error);
                        finish();
                        return;
                    }
                    return;
                }
            }
            this.r = 0;
        }
    }

    public final void Z6(Bundle bundle) {
        if (this.l) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            setArguments(arguments);
        }
        arguments.putBoolean("restoreRoomEntry", true);
        arguments.putBoolean("resumeInit", true);
        arguments.putBundle("params", bundle);
        if (isResumed()) {
            c7();
        }
    }

    @Override // defpackage.wjb
    public final void a0(int i) {
        RoomInfoPreloadModel roomInfoPreloadModel = this.i;
        if (roomInfoPreloadModel != null) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            RoomFramePresenter mvpPresenter = getMvpPresenter();
            mvpPresenter.g().s(roomInfoPreloadModel.getRoomId(), roomInfoPreloadModel.getRoomUid(), roomInfoPreloadModel.getRoomType(), i, y42.d(new Long[]{Long.valueOf(roomInfoPreloadModel.getRoomUid())}), 1, System.currentTimeMillis(), 1L, 1L, false, (String) null, UiStateKt.toastDefault, UiStateKt.toastDefault, true, new hx0(mvpPresenter, 2));
        }
    }

    public final void a7(String str) {
        str.getClass();
        this.o = true;
        RoomInfoPreloadModel roomInfoPreloadModel = this.i;
        RoomInfoPreloadModel roomInfoPreloadModelCopy$default = roomInfoPreloadModel != null ? RoomInfoPreloadModel.copy$default(roomInfoPreloadModel, 0L, 0, 0, str, null, null, false, 0, 0L, false, null, 0, 0, null, false, null, false, 131063, null) : null;
        this.i = roomInfoPreloadModelCopy$default;
        if (roomInfoPreloadModelCopy$default != null) {
            AvRoomDataManager.get().bindPreLoadModel(roomInfoPreloadModelCopy$default);
            this.s = System.currentTimeMillis();
            RoomFramePresenter mvpPresenter = getMvpPresenter();
            mvpPresenter.getClass();
            mvpPresenter.c(roomInfoPreloadModelCopy$default, false, false);
        }
    }

    public final void b7() {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        Fragment fragment = this.h;
        if (fragment != null) {
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
            aVar.n(fragment);
            aVar.k();
        }
        this.h = null;
    }

    public final void c7() {
        df5 df5Var;
        RoomConstraintLayout roomConstraintLayout;
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("resumeInit") || (df5Var = this.j) == null || (roomConstraintLayout = df5Var.a) == null) {
            return;
        }
        S6();
        ih8 ih8Var = new ih8(26, this, roomConstraintLayout);
        roomConstraintLayout.post(ih8Var);
        this.m = ih8Var;
    }

    public final void d() {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        showDialogFragment(new LackOfCandyDialog());
    }

    public final void d7() {
        String roomBgUrl;
        String cover;
        RoomInfoPreloadModel roomInfoPreloadModel = this.i;
        String cover2 = roomInfoPreloadModel != null ? roomInfoPreloadModel.getCover() : null;
        if (cover2 == null || cover2.length() == 0) {
            RoomInfoPreloadModel roomInfoPreloadModel2 = this.i;
            String strValueOf = roomInfoPreloadModel2 != null ? Integer.valueOf(roomInfoPreloadModel2.getRoomType()) : null;
            if (strValueOf != null && strValueOf.intValue() == 3) {
                df5 df5Var = this.j;
                if (df5Var != null) {
                    com.tongdaxing.erban.libcommon.glide.a.I(df5Var.b, R.drawable.bg_room_audio_default);
                    return;
                }
                return;
            }
            df5 df5Var2 = this.j;
            if (df5Var2 != null) {
                com.tongdaxing.erban.libcommon.glide.a.I(df5Var2.b, R.mipmap.bg_room_video_default);
                return;
            }
            return;
        }
        RoomInfoPreloadModel roomInfoPreloadModel3 = this.i;
        boolean zIsEmpty = TextUtils.isEmpty(roomInfoPreloadModel3 != null ? roomInfoPreloadModel3.getRoomBgUrl() : null);
        df5 df5Var3 = this.j;
        String str = UiStateKt.toastDefault;
        if (zIsEmpty) {
            if (df5Var3 != null) {
                AppCompatImageView appCompatImageView = df5Var3.b;
                RoomInfoPreloadModel roomInfoPreloadModel4 = this.i;
                if (roomInfoPreloadModel4 != null && (cover = roomInfoPreloadModel4.getCover()) != null) {
                    str = cover;
                }
                com.tongdaxing.erban.libcommon.glide.a.J(appCompatImageView, str);
                return;
            }
            return;
        }
        if (df5Var3 != null) {
            AppCompatImageView appCompatImageView2 = df5Var3.b;
            RoomInfoPreloadModel roomInfoPreloadModel5 = this.i;
            if (roomInfoPreloadModel5 != null && (roomBgUrl = roomInfoPreloadModel5.getRoomBgUrl()) != null) {
                str = roomBgUrl;
            }
            com.tongdaxing.erban.libcommon.glide.a.J(appCompatImageView2, str);
        }
    }

    public final void e() {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        RoomInfoPreloadModel roomInfoPreloadModel = this.i;
        if (roomInfoPreloadModel != null) {
            AvRoomDataManager.get().bindPreLoadModel(roomInfoPreloadModel);
            this.s = System.currentTimeMillis();
            RoomFramePresenter mvpPresenter = getMvpPresenter();
            mvpPresenter.getClass();
            mvpPresenter.c(roomInfoPreloadModel, false, false);
        }
        BaseRoomDetailsFragment baseRoomDetailsFragment = this.g;
        VideoRoomSlaveDetailsFragment videoRoomSlaveDetailsFragment = baseRoomDetailsFragment instanceof VideoRoomSlaveDetailsFragment ? (VideoRoomSlaveDetailsFragment) baseRoomDetailsFragment : null;
        if (videoRoomSlaveDetailsFragment != null) {
            videoRoomSlaveDetailsFragment.e();
        }
    }

    public final void e0(ImRoomInit imRoomInit) {
        RoomInfo currentRoomInfo;
        RoomInfo roomInfo;
        boolean z = this.n;
        if (z || z) {
            return;
        }
        if (!this.t) {
            this.t = true;
            RoomInfoPreloadModel roomInfoPreloadModel = this.i;
            long roomUid = roomInfoPreloadModel != null ? roomInfoPreloadModel.getRoomUid() : 0L;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.s;
            FirebaseAnalytics firebaseAnalytics = FirebaseStatisticManager.getFirebaseAnalytics();
            if (firebaseAnalytics != null) {
                Bundle bundleD = pze.d(roomUid, "room_uid");
                bundleD.putLong("enter_time", ((jCurrentTimeMillis / 100) * 100) + 100);
                Unit unit = Unit.a;
                firebaseAnalytics.a(bundleD, "enter_room_time_v1");
            }
        }
        nq6 nq6Var = this.f;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long roomId = (imRoomInit == null || (roomInfo = imRoomInit.getRoomInfo()) == null) ? 0L : roomInfo.getRoomId();
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        this.f = CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new RoomBgFragment$imEnterRoomSuccess$$inlined$observeRoomEvent$1(roomId, null, this), 1, (Object) null);
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        RoomInfoPreloadModel roomInfoPreloadModel2 = this.i;
        if (avRoomDataManager.checkMicInfo(roomInfoPreloadModel2 != null ? roomInfoPreloadModel2.getRoomUid() : 0L).booleanValue() && (currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo()) != null) {
            Y6(new RoomEvent(currentRoomInfo.getRoomId()).setEvent(1));
        }
        this.n = true;
        RoomInfo roomInfoF = getMvpPresenter().f();
        if (roomInfoF != null) {
            BaseRoomDetailsFragment baseRoomDetailsFragment = this.g;
            if (baseRoomDetailsFragment != null) {
                int i = BaseRoomDetailsFragment.Q;
                baseRoomDetailsFragment.c8(roomInfoF, false);
            }
            if (roomInfoF.getRoomType() == 6 && !getMvpPresenter().isOuterTube() && roomInfoF.isPaidRoomTicketState()) {
                Fragment fragment = this.h;
                if (!(fragment instanceof RoomGiftFragment)) {
                    if (fragment != null) {
                        a0 childFragmentManager = getChildFragmentManager();
                        childFragmentManager.getClass();
                        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
                        aVar.n(fragment);
                        aVar.k();
                    }
                    RoomGiftFragment roomGiftFragment = new RoomGiftFragment();
                    a0 childFragmentManager2 = getChildFragmentManager();
                    androidx.fragment.app.a aVarF = zk3.f(childFragmentManager2, childFragmentManager2);
                    aVarF.d(R.id.fl_room, roomGiftFragment, (String) null, 1);
                    aVarF.k();
                    this.h = roomGiftFragment;
                }
            }
        }
        b7();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    public final void e7(Bundle bundle) {
        boolean z;
        boolean z2;
        BaseRoomDetailsFragment baseRoomDetailsFragmentI;
        RoomInfoPreloadModel roomInfoPreloadModel;
        boolean zIsImRoomConnection;
        S6();
        if (this.l || !isAdded() || getActivity() == null) {
            return;
        }
        Bundle arguments = getArguments();
        boolean z3 = arguments != null && arguments.getBoolean("restoreRoomEntry");
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        RoomInfoPreloadModel roomInfoPreloadModel2 = this.i;
        if (roomInfoPreloadModel2 == null || currentRoomInfo == null || currentRoomInfo.getUid() != roomInfoPreloadModel2.getRoomUid() || currentRoomInfo.getRoomType() != roomInfoPreloadModel2.getRoomType()) {
            z = false;
        } else {
            if (z3) {
                zIsImRoomConnection = IMNetEaseManager.get().isImRoomConnection();
            } else {
                RoomInfoPreloadModel roomInfoPreloadModel3 = this.i;
                zIsImRoomConnection = roomInfoPreloadModel3 != null && roomInfoPreloadModel3.getRoomType() == 3;
            }
            if (zIsImRoomConnection) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z && currentRoomInfo != null && (roomInfoPreloadModel = this.i) != null) {
            roomInfoPreloadModel.setRoomId(currentRoomInfo.getRoomId());
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putBoolean("resumeInit", false);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.remove("restoreRoomEntry");
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            arguments4.remove("params");
        }
        this.r = 0;
        this.o = false;
        RoomInfoPreloadModel roomInfoPreloadModel4 = this.i;
        if (roomInfoPreloadModel4 != null) {
            long roomId = roomInfoPreloadModel4.getRoomId();
            nq6 nq6Var = this.f;
            if (roomId > 0) {
                if (nq6Var != null) {
                    nq6Var.cancel((CancellationException) null);
                }
                AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
                long roomId2 = roomInfoPreloadModel4.getRoomId();
                ih7 ih7VarA = androidx.lifecycle.c.a(this);
                appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
                this.f = CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new RoomBgFragment$show$lambda$1$$inlined$observeRoomEvent$1(roomId2, null, this), 1, (Object) null);
            } else {
                if (nq6Var != null) {
                    nq6Var.cancel((CancellationException) null);
                }
                AppFlowBus appFlowBus2 = AppFlowBus.INSTANCE;
                ih7 ih7VarA2 = androidx.lifecycle.c.a(this);
                appFlowBus2.initEvent("BUS_EVENT_ROOM_EVENT");
                this.f = CoroutineScopeExtKt.launchIo$default(ih7VarA2, (dp2) null, new RoomBgFragment$show$lambda$1$$inlined$observeRoomEvent$2(-1L, null, this), 1, (Object) null);
            }
        }
        Fragment fragmentE = getChildFragmentManager().E("detailsFragment");
        if (fragmentE != null) {
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
            aVar.n(fragmentE);
            aVar.k();
        }
        RoomInfoPreloadModel roomInfoPreloadModel5 = this.i;
        if (roomInfoPreloadModel5 != null) {
            int roomType = roomInfoPreloadModel5.getRoomType();
            if (roomType == 3) {
                int i = AudioRoomDetailsFragment.C1;
                baseRoomDetailsFragmentI = and.I(roomInfoPreloadModel5, bundle);
            } else if (roomType == 6) {
                VideoRoomSlaveDetailsFragment.v1.getClass();
                baseRoomDetailsFragmentI = dw9.m(roomInfoPreloadModel5, bundle);
            } else if (roomType == 7) {
                RoomGameDetailsFragment.k1.getClass();
                baseRoomDetailsFragmentI = mu9.d(roomInfoPreloadModel5);
            } else if (roomType != 8) {
                SingleToastUtil.showToast(R.string.version_old);
                baseRoomDetailsFragmentI = null;
            } else {
                VideoRoomSlaveMultiDetailsFragment.x1.getClass();
                baseRoomDetailsFragmentI = px9.i(roomInfoPreloadModel5, bundle);
            }
            this.g = baseRoomDetailsFragmentI;
        }
        BaseRoomDetailsFragment baseRoomDetailsFragment = this.g;
        if (baseRoomDetailsFragment != null) {
            this.l = true;
            RoomFrameLoopActivity activity = getActivity();
            RoomFrameLoopActivity roomFrameLoopActivity = activity instanceof RoomFrameLoopActivity ? activity : null;
            if (roomFrameLoopActivity != null) {
                wd6 wd6Var = roomFrameLoopActivity.D;
                z2 = wd6Var.b;
                wd6Var.b = true;
            } else {
                z2 = false;
            }
            RoomInfoPreloadModel roomInfoPreloadModel6 = this.i;
            if (roomInfoPreloadModel6 != null) {
                AvRoomDataManager.get().bindPreLoadModel(roomInfoPreloadModel6);
                if (z) {
                    this.t = true;
                    AvRoomDataManager.get().setMiniEnter(roomInfoPreloadModel6.getRoomType() == 3);
                } else {
                    this.s = System.currentTimeMillis();
                    getMvpPresenter().c(roomInfoPreloadModel6, false, z2);
                }
            }
            a0 childFragmentManager2 = getChildFragmentManager();
            androidx.fragment.app.a aVarF = zk3.f(childFragmentManager2, childFragmentManager2);
            aVarF.d(R.id.fl_room, baseRoomDetailsFragment, "detailsFragment", 1);
            aVarF.k();
            if (z && (baseRoomDetailsFragment instanceof RoomGameDetailsFragment) && currentRoomInfo != null) {
                ((RoomGameDetailsFragment) baseRoomDetailsFragment).c8(currentRoomInfo, true);
            }
        }
        if (this.g != null) {
            df5 df5Var = this.j;
            CommonViewExtKt.setGone(df5Var != null ? df5Var.b : null);
        }
    }

    public final void f7(int i, long j) {
        BaseRoomDetailsFragment baseRoomDetailsFragment = this.g;
        if (baseRoomDetailsFragment != null) {
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
            aVar.n(baseRoomDetailsFragment);
            aVar.k();
        }
        Fragment fragment = this.h;
        if (fragment instanceof RoomFinishFragment) {
            return;
        }
        if (fragment != null) {
            a0 childFragmentManager2 = getChildFragmentManager();
            childFragmentManager2.getClass();
            androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(childFragmentManager2);
            aVar2.n(fragment);
            aVar2.k();
        }
        RoomFinishFragment roomFinishFragment = new RoomFinishFragment();
        roomFinishFragment.setArguments(gs7.g(i, "ROOM_UID", "ROOM_TYPE", j));
        a0 childFragmentManager3 = getChildFragmentManager();
        childFragmentManager3.getClass();
        androidx.fragment.app.a aVar3 = new androidx.fragment.app.a(childFragmentManager3);
        aVar3.d(R.id.fl_room, roomFinishFragment, (String) null, 1);
        aVar3.k();
        this.h = roomFinishFragment;
    }

    @co2(coreClientClass = IRoomCoreClient.class)
    public final void feeRoomRecharged(boolean z) {
        RoomInfoPreloadModel roomInfoPreloadModel;
        if (getMvpPresenter().f() == null && (roomInfoPreloadModel = this.i) != null) {
            AvRoomDataManager.get().bindPreLoadModel(roomInfoPreloadModel);
            this.s = System.currentTimeMillis();
            RoomFramePresenter mvpPresenter = getMvpPresenter();
            mvpPresenter.getClass();
            mvpPresenter.c(roomInfoPreloadModel, false, false);
        }
    }

    public final void g7(RoomInfoPreloadModel roomInfoPreloadModel) {
        roomInfoPreloadModel.getClass();
        if (getArguments() == null) {
            setArguments(new Bundle());
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putParcelable("ROOM_PRELOAD_MODEL", roomInfoPreloadModel);
            arguments.putInt("fragmentPosition", this.p);
            arguments.putBoolean("resumeInit", false);
        }
        this.p = this.p;
        this.i = roomInfoPreloadModel;
        if (isAdded()) {
            d7();
        }
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_room_bg;
    }

    public final void h7(int i, RoomInfoPreloadModel roomInfoPreloadModel) {
        roomInfoPreloadModel.getClass();
        if (getArguments() == null) {
            setArguments(new Bundle());
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putParcelable("ROOM_PRELOAD_MODEL", roomInfoPreloadModel);
            arguments.putInt("fragmentPosition", i);
            arguments.putBoolean("resumeInit", false);
        }
        this.p = i;
        this.i = roomInfoPreloadModel;
    }

    public final void i() {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        pia.R(this, 4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:123:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x010a  */
    public final boolean m6(int i, long j, Object obj, String str) {
        int i2;
        String string;
        InputPwdDialogFragment inputPwdDialogFragment;
        RoomInfoPreloadModel roomInfoPreloadModel;
        Dialog dialog;
        RoomInfoPreloadModel roomInfoPreloadModel2 = this.i;
        if (roomInfoPreloadModel2 != null && roomInfoPreloadModel2.getRoomUid() == j && this.l && isAdded() && getActivity() != null) {
            int i3 = this.q;
            if (i != -1102 && i != -1101) {
                if (i != 1501) {
                    if (i == 10086) {
                        nh7 nh7Var = (nh7) getViewLifecycleOwnerLiveData().d();
                        if (nh7Var != null) {
                            ih7 ih7VarA = androidx.lifecycle.c.a(nh7Var);
                            iua iuaVar = new iua(this, 2);
                            iua iuaVar2 = new iua(this, 3);
                            f fVar = this.u;
                            fVar.getClass();
                            this.v = sxe.I(ih7VarA, (CoroutineContext) null, (CoroutineStart) null, new RoomEnterQuickRetryScheduler$schedule$1(fVar, iuaVar, iuaVar2, null), 3);
                            return true;
                        }
                    } else if (i != 100205) {
                        if (i == 100215) {
                            RoomInfoPreloadModel roomInfoPreloadModel3 = this.i;
                            if (roomInfoPreloadModel3 != null) {
                                Json json = obj instanceof Json ? (Json) obj : null;
                                roomInfoPreloadModel3.setRoomId(json != null ? json.getLong("room_id") : 0L);
                            }
                            boolean z = obj instanceof Json;
                            Json json2 = z ? (Json) obj : null;
                            int i4 = json2 != null ? json2.getInt("giftId") : 0;
                            Json json3 = z ? (Json) obj : null;
                            if (json3 == null || (string = json3.getString("picUrl")) == null) {
                                string = UiStateKt.toastDefault;
                            }
                            inputPwdDialogFragment = z ? (Json) obj : null;
                            int i5 = inputPwdDialogFragment != null ? inputPwdDialogFragment.getInt("goldPrice") : 0;
                            SendFeeRoomGiftDialog.o.getClass();
                            SendFeeRoomGiftDialog sendFeeRoomGiftDialogB = mu9.b(99999999L, i4, i5, string);
                            sendFeeRoomGiftDialogB.h.setValue(sendFeeRoomGiftDialogB, SendFeeRoomGiftDialog.p[0], this);
                            showDialogFragment(sendFeeRoomGiftDialogB);
                            return true;
                        }
                        switch (i) {
                            case 100100:
                                i2 = this.r + 1;
                                this.r = i2;
                                if (i2 > i3) {
                                    SingleToastUtil.showToast(str);
                                    finish();
                                }
                                break;
                            case 100101:
                                if (isAdded() && this.l && (roomInfoPreloadModel = this.i) != null) {
                                    getMvpPresenter().b(roomInfoPreloadModel, false, false);
                                }
                                break;
                            default:
                                switch (i) {
                                    case IMError.IM_GET_ROOM_INFO_FAIL /* 100200 */:
                                        if (isAdded()) {
                                            getMvpPresenter().b(roomInfoPreloadModel, false, false);
                                        }
                                        break;
                                    case 100201:
                                        i2 = this.r + 1;
                                        this.r = i2;
                                        if (i2 > i3) {
                                            SingleToastUtil.showToast(str);
                                            finish();
                                        }
                                        break;
                                    case IMError.IM_USER_IN_ROOM_BLACK_LIST /* 100202 */:
                                        SingleToastUtil.showToast(R.string.loop_black_to_next);
                                        InputPwdDialogFragment activity = getActivity();
                                        inputPwdDialogFragment = activity instanceof RoomFrameLoopActivity ? (RoomFrameLoopActivity) activity : null;
                                        if (inputPwdDialogFragment != null) {
                                            ((RoomFrameLoopActivity) inputPwdDialogFragment).y.a();
                                        }
                                        break;
                                    case IMError.IM_ROOM_NOT_EXIST /* 100203 */:
                                        break;
                                    default:
                                        switch (i) {
                                            case IMError.IM_ROOM_PWD /* 100207 */:
                                            case IMError.IM_ROOM_RE_PWS /* 100208 */:
                                                if (this.o) {
                                                    SingleToastUtil.showToast(str);
                                                }
                                                RoomInfoPreloadModel roomInfoPreloadModel4 = this.i;
                                                if (roomInfoPreloadModel4 != null && roomInfoPreloadModel4.showFragmentError()) {
                                                    InputPwdDialogFragment inputPwdDialogFragment2 = this.h;
                                                    inputPwdDialogFragment = inputPwdDialogFragment2 instanceof InputPwdDialogFragment ? inputPwdDialogFragment2 : null;
                                                    if (inputPwdDialogFragment == null || inputPwdDialogFragment.getDialog() == null || (dialog = inputPwdDialogFragment.getDialog()) == null || !dialog.isShowing()) {
                                                        Fragment fragment = this.h;
                                                        if (fragment != null) {
                                                            a0 childFragmentManager = getChildFragmentManager();
                                                            childFragmentManager.getClass();
                                                            androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
                                                            aVar.n(fragment);
                                                            aVar.k();
                                                        }
                                                        InputPwdDialogFragment inputPwdDialogFragmentS6 = InputPwdDialogFragment.S6(getString(R.string.input_pwd), getString(R.string.ok), getString(R.string.cancel));
                                                        inputPwdDialogFragmentS6.show(getChildFragmentManager(), dka.a.b(InputPwdDialogFragment.class).z());
                                                        inputPwdDialogFragmentS6.i = new cu8(this, 18);
                                                        this.h = inputPwdDialogFragmentS6;
                                                    } else {
                                                        inputPwdDialogFragment.T6();
                                                    }
                                                } else {
                                                    InputPwdDialogFragment activity2 = getActivity();
                                                    inputPwdDialogFragment = activity2 instanceof RoomFrameLoopActivity ? (RoomFrameLoopActivity) activity2 : null;
                                                    if (inputPwdDialogFragment != null) {
                                                        ((RoomFrameLoopActivity) inputPwdDialogFragment).y.a();
                                                    }
                                                }
                                                break;
                                            case IMError.IM_ROOM_USE_WEB /* 100209 */:
                                                i2 = this.r + 1;
                                                this.r = i2;
                                                if (i2 > i3) {
                                                    SingleToastUtil.showToast(str);
                                                    finish();
                                                }
                                                break;
                                            case IMError.IM_ROOM_LIVE_OTHER /* 100210 */:
                                            case IMError.IM_ROOM_HAD_LIVE /* 100211 */:
                                                finish();
                                                break;
                                            default:
                                                int i6 = this.r + 1;
                                                this.r = i6;
                                                if (i6 > i3) {
                                                    SingleToastUtil.showToast(str);
                                                    finish();
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        return true;
                    }
                }
                RoomInfoPreloadModel roomInfoPreloadModel5 = this.i;
                long roomUid = roomInfoPreloadModel5 != null ? roomInfoPreloadModel5.getRoomUid() : 0L;
                RoomInfoPreloadModel roomInfoPreloadModel6 = this.i;
                f7(roomInfoPreloadModel6 != null ? roomInfoPreloadModel6.getRoomType() : 0, roomUid);
                return true;
            }
            i2 = this.r + 1;
            this.r = i2;
            if (i2 > i3) {
                SingleToastUtil.showToast(str);
                finish();
            }
        }
        return true;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.i = (RoomInfoPreloadModel) lff.r(arguments, "ROOM_PRELOAD_MODEL", RoomInfoPreloadModel.class);
        }
        Bundle arguments2 = getArguments();
        this.p = arguments2 != null ? arguments2.getInt("fragmentPosition", 0) : 0;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.addOnPictureInPictureModeChangedListener(this.x);
        }
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        String tag_enter_room = debugUtils.getTAG_ENTER_ROOM();
        RoomInfoPreloadModel roomInfoPreloadModel = this.i;
        debugUtils.logTime(tag_enter_room, "bg fragment create " + (roomInfoPreloadModel != null ? Long.valueOf(roomInfoPreloadModel.getRoomUid()) : null));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RoomConstraintLayout roomConstraintLayout;
        layoutInflater.getClass();
        df5 df5Var = this.j;
        if (df5Var != null && (roomConstraintLayout = df5Var.a) != null) {
            return roomConstraintLayout;
        }
        df5 df5VarBind = df5.bind(layoutInflater.inflate(R.layout.fragment_room_bg, viewGroup, false));
        this.j = df5VarBind;
        RoomConstraintLayout roomConstraintLayout2 = df5VarBind.a;
        roomConstraintLayout2.getClass();
        return roomConstraintLayout2;
    }

    public final void onDestroyView() {
        S6();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.removeOnPictureInPictureModeChangedListener(this.x);
        }
        nq6 nq6Var = this.f;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        a7c a7cVar = this.v;
        if (a7cVar != null) {
            a7cVar.cancel((CancellationException) null);
        }
        BaseRoomDetailsFragment baseRoomDetailsFragment = this.g;
        if (baseRoomDetailsFragment != null) {
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
            aVar.n(baseRoomDetailsFragment);
            aVar.k();
        }
        this.g = null;
        this.n = false;
        this.l = false;
        super.onDestroyView();
        this.j = null;
    }

    public final void onPause() {
        S6();
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onPause();
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        c7();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        RoomConstraintLayout roomConstraintLayout;
        view.getClass();
        super.onViewCreated(view, bundle);
        df5 df5Var = this.j;
        if (df5Var != null && (roomConstraintLayout = df5Var.c) != null) {
            roomConstraintLayout.setOnFlingCallBack(new z9a(this, 11));
            roomConstraintLayout.setCanScroll(new iua(this, 0));
            roomConstraintLayout.setTouchStart(new iua(this, 1));
        }
        df5 df5Var2 = this.j;
        if (df5Var2 != null) {
            df5Var2.d.setOnClickListener(new jua());
        }
        RoomFramePresenter mvpPresenter = getMvpPresenter();
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        mvpPresenter.getClass();
        mvpPresenter.e = ih7VarA;
        d7();
    }
}