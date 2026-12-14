package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.InvitePkUserInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.VoicePkInfoBean;
import com.wooya.mobile.room.roompk.AudioRoomPkKeepCountDownDialog;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.jj3;
import defpackage.kc9;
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
public final class AudioRoomPkKeepCountDownDialog extends AudioRoomPkOperationBaseDialog implements kc9 {
    public wp2 c;
    public jj3 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;

    public AudioRoomPkKeepCountDownDialog() {
        final int i = 0;
        this.e = kotlin.a.b(new Function0(this) { // from class: nd0
            public final /* synthetic */ AudioRoomPkKeepCountDownDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkKeepCountDownDialog audioRoomPkKeepCountDownDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkKeepCountDownDialog.getArguments();
                        InvitePkUserInfo invitePkUserInfo = arguments != null ? (InvitePkUserInfo) arguments.getParcelable("user") : null;
                        if (invitePkUserInfo != null) {
                            return invitePkUserInfo;
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = audioRoomPkKeepCountDownDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = audioRoomPkKeepCountDownDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("countDown") : 60000L);
                }
            }
        });
        final int i2 = 1;
        this.f = kotlin.a.b(new Function0(this) { // from class: nd0
            public final /* synthetic */ AudioRoomPkKeepCountDownDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkKeepCountDownDialog audioRoomPkKeepCountDownDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkKeepCountDownDialog.getArguments();
                        InvitePkUserInfo invitePkUserInfo = arguments != null ? (InvitePkUserInfo) arguments.getParcelable("user") : null;
                        if (invitePkUserInfo != null) {
                            return invitePkUserInfo;
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = audioRoomPkKeepCountDownDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = audioRoomPkKeepCountDownDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("countDown") : 60000L);
                }
            }
        });
        final int i3 = 2;
        this.g = kotlin.a.b(new Function0(this) { // from class: nd0
            public final /* synthetic */ AudioRoomPkKeepCountDownDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                AudioRoomPkKeepCountDownDialog audioRoomPkKeepCountDownDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = audioRoomPkKeepCountDownDialog.getArguments();
                        InvitePkUserInfo invitePkUserInfo = arguments != null ? (InvitePkUserInfo) arguments.getParcelable("user") : null;
                        if (invitePkUserInfo != null) {
                            return invitePkUserInfo;
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = audioRoomPkKeepCountDownDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = audioRoomPkKeepCountDownDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("countDown") : 60000L);
                }
            }
        });
    }

    @Override // defpackage.o46
    public final void G5() {
        dismiss();
    }

    @Override // com.wooya.mobile.room.roompk.AudioRoomPkOperationBaseDialog
    public final void S6() {
        dismiss();
    }

    public final jj3 V6() {
        jj3 jj3Var = this.d;
        if (jj3Var != null) {
            return jj3Var;
        }
        Intrinsics.h("binding");
        throw null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        wp2 wp2Var = new wp2(((Number) this.g.getValue()).longValue());
        wp2Var.a(this);
        wp2Var.b();
        this.c = wp2Var;
        V6().g.setText(getResources().getString(R.string.room_audio_pk_keep_tilte));
        V6().e.setText(getResources().getString(R.string.room_audio_pk_keep_tip2));
        CommonViewExtKt.setGone(V6().f);
        V6().a.setOnClickListener(new View.OnClickListener() { // from class: ld0
            public final void onClick(View view2) {
                AudioRoomPkKeepCountDownDialog audioRoomPkKeepCountDownDialog = this.a;
                jm3 dialogManager = audioRoomPkKeepCountDownDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                AudioRoomPkPresenter mvpPresenter = audioRoomPkKeepCountDownDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                    long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
                    VoicePkInfoBean audioPkInfo = AvRoomDataManager.get().getAudioPkInfo();
                    mvpPresenter.b(roomId, audioPkInfo != null ? audioPkInfo.getOtherRoomId() : 0L, false);
                }
                audioRoomPkKeepCountDownDialog.dismiss();
            }
        });
        V6().b.setOnClickListener(new View.OnClickListener() { // from class: md0
            public final void onClick(View view2) {
                AudioRoomPkKeepCountDownDialog audioRoomPkKeepCountDownDialog = this.a;
                jm3 dialogManager = audioRoomPkKeepCountDownDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                AudioRoomPkPresenter mvpPresenter = audioRoomPkKeepCountDownDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                    long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
                    VoicePkInfoBean audioPkInfo = AvRoomDataManager.get().getAudioPkInfo();
                    mvpPresenter.b(roomId, audioPkInfo != null ? audioPkInfo.getOtherRoomId() : 0L, true);
                }
            }
        });
        InvitePkUserInfo invitePkUserInfo = (InvitePkUserInfo) this.e.getValue();
        if (invitePkUserInfo != null) {
            com.tongdaxing.erban.libcommon.glide.a.g(V6().c, invitePkUserInfo.getAvatar(), false, 0, 6);
            V6().d.setText(invitePkUserInfo.getNick());
        }
    }

    @Override // defpackage.o46
    public final void m3() {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        AudioRoomPkEndTipDialog audioRoomPkEndTipDialogE = getParentFragmentManager().E("AudioRoomPkEndTipDialog");
        AudioRoomPkEndTipDialog audioRoomPkEndTipDialog = audioRoomPkEndTipDialogE instanceof AudioRoomPkEndTipDialog ? audioRoomPkEndTipDialogE : null;
        if (audioRoomPkEndTipDialog != null) {
            audioRoomPkEndTipDialog.dismiss();
        }
        dismiss();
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
                InvitePkUserInfo invitePkUserInfo = (InvitePkUserInfo) this.e.getValue();
                mvpPresenter.g(jLongValue, invitePkUserInfo != null ? invitePkUserInfo.getRoomId() : 0L);
            }
            dismiss();
        }
    }

    @Override // defpackage.kc9
    public final void onCancel() {
    }
}