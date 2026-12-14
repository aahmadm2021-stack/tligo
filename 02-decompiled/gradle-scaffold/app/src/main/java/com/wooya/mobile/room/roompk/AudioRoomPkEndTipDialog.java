package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.InvitePkUserInfo;
import com.wooya.mobile.room.roompk.AudioRoomPkEndTipDialog;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.hj3;
import defpackage.kc9;
import defpackage.o46;
import defpackage.wp2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkEndTipDialog extends AudioRoomPkOperationBaseDialog implements kc9 {
    public wp2 c;
    public hj3 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;

    public AudioRoomPkEndTipDialog() {
        final int i = 0;
        this.e = kotlin.a.b(new Function0(this) { // from class: ad0
            public final /* synthetic */ AudioRoomPkEndTipDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkEndTipDialog audioRoomPkEndTipDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkEndTipDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("endTime") : 0L);
                    case 1:
                        Bundle arguments2 = audioRoomPkEndTipDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isPunish") : false);
                    default:
                        Bundle arguments3 = audioRoomPkEndTipDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("otherRoomId") : 0L);
                }
            }
        });
        final int i2 = 1;
        this.f = kotlin.a.b(new Function0(this) { // from class: ad0
            public final /* synthetic */ AudioRoomPkEndTipDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkEndTipDialog audioRoomPkEndTipDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkEndTipDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("endTime") : 0L);
                    case 1:
                        Bundle arguments2 = audioRoomPkEndTipDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isPunish") : false);
                    default:
                        Bundle arguments3 = audioRoomPkEndTipDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("otherRoomId") : 0L);
                }
            }
        });
        final int i3 = 2;
        this.g = kotlin.a.b(new Function0(this) { // from class: ad0
            public final /* synthetic */ AudioRoomPkEndTipDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                AudioRoomPkEndTipDialog audioRoomPkEndTipDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = audioRoomPkEndTipDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("endTime") : 0L);
                    case 1:
                        Bundle arguments2 = audioRoomPkEndTipDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isPunish") : false);
                    default:
                        Bundle arguments3 = audioRoomPkEndTipDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("otherRoomId") : 0L);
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

    @Override // com.wooya.mobile.room.roompk.AudioRoomPkOperationBaseDialog
    public final void T6() {
        dismiss();
    }

    @Override // defpackage.o46
    public final void e4(String str) {
        AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog2 = new AudioRoomPkOkCancelDialog2();
        audioRoomPkOkCancelDialog2.g = null;
        audioRoomPkOkCancelDialog2.f = null;
        Bundle bundle = new Bundle();
        bundle.putString("title", (String) null);
        bundle.putString("tip", str);
        audioRoomPkOkCancelDialog2.setArguments(bundle);
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        audioRoomPkOkCancelDialog2.show(childFragmentManager, "AudioRoomPkOkCancelDialog");
    }

    @Override // defpackage.o46
    public final void i6(InvitePkUserInfo invitePkUserInfo, long j) {
        RoomInfo currentRoomInfo;
        dismiss();
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        long roomId = (avRoomDataManager == null || (currentRoomInfo = avRoomDataManager.getCurrentRoomInfo()) == null) ? 0L : currentRoomInfo.getRoomId();
        String avatar = invitePkUserInfo.getAvatar();
        long jLongValue = ((Number) this.e.getValue()).longValue() - System.currentTimeMillis();
        Bundle bundleD = pze.d(roomId, "roomId");
        bundleD.putLong("inviteRoomId", j);
        bundleD.putLong("countDown", jLongValue);
        bundleD.putString("head", avatar);
        AudioRoomPkInvateWaitTimeDialog audioRoomPkInvateWaitTimeDialog = new AudioRoomPkInvateWaitTimeDialog();
        audioRoomPkInvateWaitTimeDialog.setArguments(bundleD);
        audioRoomPkInvateWaitTimeDialog.show(getParentFragmentManager(), "AudioRoomPkInvateWaitTimeDialog");
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        long jLongValue = ((Number) this.e.getValue()).longValue() - System.currentTimeMillis();
        if (jLongValue <= 0) {
            jLongValue = 60000;
        }
        wp2 wp2Var = new wp2(jLongValue);
        wp2Var.a(this);
        wp2Var.b();
        this.c = wp2Var;
        boolean zBooleanValue = ((Boolean) this.f.getValue()).booleanValue();
        hj3 hj3Var = this.d;
        if (zBooleanValue) {
            if (hj3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            hj3Var.e.setText(R.string.room_audio_pk_end_tip_title1);
        } else {
            if (hj3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            hj3Var.e.setText(R.string.room_audio_pk_end_tip_title2);
        }
        hj3 hj3Var2 = this.d;
        if (hj3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hj3Var2.a.setOnClickListener(new View.OnClickListener() { // from class: bd0
            public final void onClick(View view2) {
                AudioRoomPkEndTipDialog audioRoomPkEndTipDialog = this.a;
                final AudioRoomPkPresenter mvpPresenter = audioRoomPkEndTipDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                    long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
                    od0 od0Var = mvpPresenter.a;
                    HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter$closeAudioPk$1
                        public final void onFailure(int i, String str) {
                            o46 o46Var = (o46) mvpPresenter.getMvpView();
                            if (o46Var != null) {
                                o46Var.dismissDialog();
                                o46Var.toast(str);
                            }
                        }

                        public final void onSuccess(String str, Object obj) {
                            obj.getClass();
                            o46 o46Var = (o46) mvpPresenter.getMvpView();
                            if (o46Var != null) {
                                o46Var.dismissDialog();
                            }
                        }
                    };
                    Map defaultParams = od0Var.getDefaultParams();
                    defaultParams.put("roomId", String.valueOf(roomId));
                    od0Var.postRequest(UriProvider.audioPkFinish(), defaultParams, httpRequestCallBack);
                }
                audioRoomPkEndTipDialog.dismiss();
            }
        });
        hj3 hj3Var3 = this.d;
        if (hj3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hj3Var3.b.setOnClickListener(new View.OnClickListener() { // from class: cd0
            public final void onClick(View view2) {
                AudioRoomPkEndTipDialog audioRoomPkEndTipDialog = this.a;
                jm3 dialogManager = audioRoomPkEndTipDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                final AudioRoomPkPresenter mvpPresenter = audioRoomPkEndTipDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                    long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
                    long jLongValue2 = ((Number) audioRoomPkEndTipDialog.g.getValue()).longValue();
                    od0 od0Var = mvpPresenter.a;
                    HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter$keepAudioPk$1
                        public final void onFailure(int i, String str) {
                            o46 o46Var = (o46) mvpPresenter.getMvpView();
                            if (o46Var != null) {
                                o46Var.dismissDialog();
                                o46Var.toast(str);
                            }
                        }

                        public final void onSuccess(String str, Object obj) {
                            obj.getClass();
                            o46 o46Var = (o46) mvpPresenter.getMvpView();
                            if (o46Var != null) {
                                o46Var.toast(R.string.room_audio_pk_keep_tip);
                                o46Var.dismissDialog();
                                o46Var.G5();
                            }
                        }
                    };
                    Map defaultParams = od0Var.getDefaultParams();
                    defaultParams.put("roomId", String.valueOf(roomId));
                    defaultParams.put("otherRoomId", String.valueOf(jLongValue2));
                    od0Var.postRequest(UriProvider.audioPkKeep(), defaultParams, httpRequestCallBack);
                }
            }
        });
        hj3 hj3Var4 = this.d;
        if (hj3Var4 != null) {
            hj3Var4.c.setOnClickListener(new View.OnClickListener() { // from class: dd0
                public final void onClick(View view2) {
                    AudioRoomPkEndTipDialog audioRoomPkEndTipDialog = this.a;
                    jm3 dialogManager = audioRoomPkEndTipDialog.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.p();
                    }
                    AudioRoomPkPresenter mvpPresenter = audioRoomPkEndTipDialog.getMvpPresenter();
                    if (mvpPresenter != null) {
                        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                        long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
                        long jLongValue2 = ((Number) audioRoomPkEndTipDialog.g.getValue()).longValue();
                        InvitePkUserInfo invitePkUserInfo = new InvitePkUserInfo();
                        IMChatRoomMember audioPkRoomUser = AvRoomDataManager.get().getAudioPkRoomUser();
                        if (audioPkRoomUser != null) {
                            invitePkUserInfo.setUid(audioPkRoomUser.getLongAccount());
                            invitePkUserInfo.setNick(audioPkRoomUser.getNick());
                            invitePkUserInfo.setAvatar(audioPkRoomUser.getAvatar());
                        }
                        Unit unit = Unit.a;
                        mvpPresenter.f(roomId, jLongValue2, 2, invitePkUserInfo);
                    }
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = hj3.f;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        hj3 hj3Var = (hj3) hbe.inflateInternal(layoutInflater, R.layout.dialog_audio_room_pk_end_tip, viewGroup, false, (Object) null);
        hj3Var.getClass();
        this.d = hj3Var;
        View root = hj3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.room.roompk.AudioRoomPkOperationBaseDialog, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        wp2 wp2Var = this.c;
        if (wp2Var != null) {
            wp2Var.d(true);
        }
        super.onDestroyView();
    }

    @Override // defpackage.kc9
    public final void r2(long j) {
        if (isAdded()) {
            hj3 hj3Var = this.d;
            if (hj3Var != null) {
                hj3Var.d.setText(getString(R.string.room_audio_pk_end_tip_text, new Object[]{Long.valueOf(j / 1000)}));
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return false;
    }

    @Override // defpackage.kc9
    public final void onCancel() {
    }
}