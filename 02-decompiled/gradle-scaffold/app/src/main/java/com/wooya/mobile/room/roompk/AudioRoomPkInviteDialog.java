package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.prepare.LivePreviewLastSelectBean;
import com.tongdaxing.xchat_core.room.bean.roompk.InvitePkUserInfo;
import com.wooya.mobile.room.roompk.AudioRoomPkEndTipDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkInviteDialog;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.jj3;
import defpackage.kc0;
import defpackage.kc9;
import defpackage.o46;
import defpackage.wp2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkInviteDialog extends AudioRoomPkOperationBaseDialog implements kc9 {
    public wp2 c;
    public jj3 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;

    public AudioRoomPkInviteDialog() {
        final int i = 0;
        this.e = kotlin.a.b(new Function0(this) { // from class: id0
            public final /* synthetic */ AudioRoomPkInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkInviteDialog audioRoomPkInviteDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkInviteDialog.getArguments();
                        InvitePkUserInfo invitePkUserInfo = arguments != null ? (InvitePkUserInfo) arguments.getParcelable("user") : null;
                        if (invitePkUserInfo != null) {
                            return invitePkUserInfo;
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = audioRoomPkInviteDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = audioRoomPkInviteDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("endTime") : 0L);
                }
            }
        });
        final int i2 = 1;
        this.f = kotlin.a.b(new Function0(this) { // from class: id0
            public final /* synthetic */ AudioRoomPkInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkInviteDialog audioRoomPkInviteDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkInviteDialog.getArguments();
                        InvitePkUserInfo invitePkUserInfo = arguments != null ? (InvitePkUserInfo) arguments.getParcelable("user") : null;
                        if (invitePkUserInfo != null) {
                            return invitePkUserInfo;
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = audioRoomPkInviteDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = audioRoomPkInviteDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("endTime") : 0L);
                }
            }
        });
        final int i3 = 2;
        this.g = kotlin.a.b(new Function0(this) { // from class: id0
            public final /* synthetic */ AudioRoomPkInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                AudioRoomPkInviteDialog audioRoomPkInviteDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = audioRoomPkInviteDialog.getArguments();
                        InvitePkUserInfo invitePkUserInfo = arguments != null ? (InvitePkUserInfo) arguments.getParcelable("user") : null;
                        if (invitePkUserInfo != null) {
                            return invitePkUserInfo;
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = audioRoomPkInviteDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = audioRoomPkInviteDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("endTime") : 0L);
                }
            }
        });
    }

    @Override // defpackage.o46
    public final void G5() {
        dismiss();
    }

    @Override // defpackage.o46
    public final void U3() {
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            long jLongValue = ((Number) this.f.getValue()).longValue();
            InvitePkUserInfo invitePkUserInfoW6 = W6();
            mvpPresenter.a(jLongValue, invitePkUserInfoW6 != null ? invitePkUserInfoW6.getRoomId() : 0L);
        }
    }

    @Override // com.wooya.mobile.room.roompk.AudioRoomPkOperationBaseDialog
    public final void U6(RoomEvent roomEvent) {
        super.U6(roomEvent);
        Integer numValueOf = roomEvent != null ? Integer.valueOf(roomEvent.getEvent()) : null;
        if (numValueOf == null || numValueOf.intValue() != 147) {
            if (numValueOf != null && numValueOf.intValue() == 136) {
                dismiss();
                return;
            }
            return;
        }
        InvitePkUserInfo invitePkUserInfo = roomEvent.getInvitePkUserInfo();
        Long lValueOf = invitePkUserInfo != null ? Long.valueOf(invitePkUserInfo.getRoomId()) : null;
        InvitePkUserInfo invitePkUserInfoW6 = W6();
        if (Intrinsics.b(lValueOf, invitePkUserInfoW6 != null ? Long.valueOf(invitePkUserInfoW6.getRoomId()) : null)) {
            InvitePkUserInfo invitePkUserInfoW7 = W6();
            String string = getString(R.string.room_audio_pk_user_cancel, new Object[]{invitePkUserInfoW7 != null ? invitePkUserInfoW7.getNick() : null});
            kc0 kc0Var = new kc0(getString(R.string.confirm), 9);
            AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog2 = new AudioRoomPkOkCancelDialog2();
            audioRoomPkOkCancelDialog2.g = null;
            audioRoomPkOkCancelDialog2.f = kc0Var;
            Bundle bundle = new Bundle();
            bundle.putString("title", string);
            bundle.putString("tip", (String) null);
            audioRoomPkOkCancelDialog2.setArguments(bundle);
            a0 parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            audioRoomPkOkCancelDialog2.show(parentFragmentManager, "AudioRoomPkOkCancelDialog");
            dismiss();
        }
    }

    public final jj3 V6() {
        jj3 jj3Var = this.d;
        if (jj3Var != null) {
            return jj3Var;
        }
        Intrinsics.h("binding");
        throw null;
    }

    public final InvitePkUserInfo W6() {
        return (InvitePkUserInfo) this.e.getValue();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        long jLongValue = ((Number) this.g.getValue()).longValue() - System.currentTimeMillis();
        if (jLongValue <= 0 || jLongValue > 120000) {
            jLongValue = 60000;
        }
        wp2 wp2Var = new wp2(jLongValue);
        wp2Var.a(this);
        wp2Var.b();
        this.c = wp2Var;
        V6().a.setOnClickListener(new View.OnClickListener() { // from class: jd0
            public final void onClick(View view2) {
                AudioRoomPkInviteDialog audioRoomPkInviteDialog = this.a;
                AudioRoomPkPresenter mvpPresenter = audioRoomPkInviteDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    long jLongValue2 = ((Number) audioRoomPkInviteDialog.f.getValue()).longValue();
                    InvitePkUserInfo invitePkUserInfoW6 = audioRoomPkInviteDialog.W6();
                    mvpPresenter.g(jLongValue2, invitePkUserInfoW6 != null ? invitePkUserInfoW6.getRoomId() : 0L);
                }
            }
        });
        V6().b.setOnClickListener(new View.OnClickListener() { // from class: kd0
            public final void onClick(View view2) {
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                boolean zIsDefaultMode = RoomInfo.isDefaultMode(currentRoomInfo != null ? currentRoomInfo.getRoomMode() : 0);
                AudioRoomPkInviteDialog audioRoomPkInviteDialog = this.a;
                if (zIsDefaultMode) {
                    AudioRoomPkPresenter mvpPresenter = audioRoomPkInviteDialog.getMvpPresenter();
                    if (mvpPresenter != null) {
                        long jLongValue2 = ((Number) audioRoomPkInviteDialog.f.getValue()).longValue();
                        InvitePkUserInfo invitePkUserInfoW6 = audioRoomPkInviteDialog.W6();
                        mvpPresenter.a(jLongValue2, invitePkUserInfoW6 != null ? invitePkUserInfoW6.getRoomId() : 0L);
                    }
                } else {
                    final AudioRoomPkPresenter mvpPresenter2 = audioRoomPkInviteDialog.getMvpPresenter();
                    if (mvpPresenter2 != null) {
                        mvpPresenter2.b.r(1, 1, 11, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter$saveDefaultPartyMode$1
                            public final void onFailure(int i, String str) {
                                AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter2;
                                o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                                if (o46Var != null) {
                                    o46Var.dismissDialog();
                                }
                                o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                                if (o46Var2 != null) {
                                    o46Var2.toast(str);
                                }
                            }

                            public final void onSuccess(String str, Object obj) {
                                AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter2;
                                o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                                if (o46Var != null) {
                                    o46Var.dismissDialog();
                                }
                                o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                                if (o46Var2 != null) {
                                    o46Var2.U3();
                                }
                                LivePreviewLastSelectBean lastLivePreviewBean = DemoCache.getLastLivePreviewBean(fo2.c(IAuthCore.class).getCurrentUid());
                                if (lastLivePreviewBean != null) {
                                    lastLivePreviewBean.setAudioSeats(11);
                                    lastLivePreviewBean.setAudioMode(1);
                                    DemoCache.saveLastLivePreviewBean(fo2.c(IAuthCore.class).getCurrentUid(), lastLivePreviewBean);
                                }
                            }
                        });
                    }
                }
                AudioRoomPkEndTipDialog audioRoomPkEndTipDialogE = audioRoomPkInviteDialog.getParentFragmentManager().E("AudioRoomPkEndTipDialog");
                AudioRoomPkEndTipDialog audioRoomPkEndTipDialog = audioRoomPkEndTipDialogE instanceof AudioRoomPkEndTipDialog ? audioRoomPkEndTipDialogE : null;
                if (audioRoomPkEndTipDialog != null) {
                    audioRoomPkEndTipDialog.dismiss();
                }
            }
        });
        InvitePkUserInfo invitePkUserInfoW6 = W6();
        if (invitePkUserInfoW6 != null) {
            com.tongdaxing.erban.libcommon.glide.a.g(V6().c, invitePkUserInfoW6.getAvatar(), false, 0, 6);
            V6().d.setText(invitePkUserInfoW6.getNick());
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = jj3.h;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        jj3 jj3Var = (jj3) hbe.inflateInternal(layoutInflater, R.layout.dialog_audio_room_pk_invite, viewGroup, false, (Object) null);
        jj3Var.getClass();
        this.d = jj3Var;
        View root = jj3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.room.roompk.AudioRoomPkOperationBaseDialog, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        wp2 wp2Var = this.c;
        if (wp2Var != null) {
            wp2Var.d(true);
        }
        super.onDestroyView();
    }

    @Override // defpackage.kc9
    public final void r2(long j) {
        if (isAdded()) {
            V6().a.setText(getString(R.string.room_audio_pk_rejected, new Object[]{String.valueOf(j / 1000)}));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // defpackage.kc9
    public final void v() {
        if (isAdded()) {
            AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                long jLongValue = ((Number) this.f.getValue()).longValue();
                InvitePkUserInfo invitePkUserInfoW6 = W6();
                mvpPresenter.g(jLongValue, invitePkUserInfoW6 != null ? invitePkUserInfoW6.getRoomId() : 0L);
            }
            dismiss();
        }
    }

    @Override // defpackage.kc9
    public final void onCancel() {
    }
}