package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.DataBinderMapperImpl;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.roompk.AudioRoomPkInvateWaitTimeDialog;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter$cancelInviteRoomPk$1;
import defpackage.dn3;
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
public final class AudioRoomPkInvateWaitTimeDialog extends BaseMvpDialogFragment<o46, AudioRoomPkPresenter> implements o46, kc9 {
    public wp2 i;
    public dn3 j;
    public final ta7 k;
    public final ta7 l;
    public final ta7 m;
    public final ta7 n;

    public AudioRoomPkInvateWaitTimeDialog() {
        final int i = 0;
        this.k = kotlin.a.b(new Function0(this) { // from class: ed0
            public final /* synthetic */ AudioRoomPkInvateWaitTimeDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkInvateWaitTimeDialog audioRoomPkInvateWaitTimeDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("countDown") : 60000L);
                    case 2:
                        Bundle arguments3 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("inviteRoomId") : 0L);
                    default:
                        Bundle arguments4 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("head");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.l = kotlin.a.b(new Function0(this) { // from class: ed0
            public final /* synthetic */ AudioRoomPkInvateWaitTimeDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkInvateWaitTimeDialog audioRoomPkInvateWaitTimeDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("countDown") : 60000L);
                    case 2:
                        Bundle arguments3 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("inviteRoomId") : 0L);
                    default:
                        Bundle arguments4 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("head");
                        }
                        return null;
                }
            }
        });
        final int i3 = 2;
        this.m = kotlin.a.b(new Function0(this) { // from class: ed0
            public final /* synthetic */ AudioRoomPkInvateWaitTimeDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                AudioRoomPkInvateWaitTimeDialog audioRoomPkInvateWaitTimeDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("countDown") : 60000L);
                    case 2:
                        Bundle arguments3 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("inviteRoomId") : 0L);
                    default:
                        Bundle arguments4 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("head");
                        }
                        return null;
                }
            }
        });
        final int i4 = 3;
        this.n = kotlin.a.b(new Function0(this) { // from class: ed0
            public final /* synthetic */ AudioRoomPkInvateWaitTimeDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                AudioRoomPkInvateWaitTimeDialog audioRoomPkInvateWaitTimeDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("countDown") : 60000L);
                    case 2:
                        Bundle arguments3 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("inviteRoomId") : 0L);
                    default:
                        Bundle arguments4 = audioRoomPkInvateWaitTimeDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("head");
                        }
                        return null;
                }
            }
        });
    }

    @Override // defpackage.o46
    public final void E1() {
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = dn3.g;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        dn3 dn3Var = (dn3) hbe.inflateInternal(layoutInflater, R.layout.dialog_party_room_pk_start_match, viewGroup, false, (Object) null);
        dn3Var.getClass();
        this.j = dn3Var;
        View root = dn3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        Window window;
        Window window2;
        Window window3;
        Window window4;
        super.onCreate(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window4 = dialog.getWindow()) != null) {
            window4.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            window3.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window = dialog4.getWindow()) != null) {
            window.setGravity(80);
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.k.getValue()).longValue();
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new AudioRoomPkInvateWaitTimeDialog$onCreate$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        wp2 wp2Var = this.i;
        if (wp2Var != null) {
            wp2Var.d(true);
        }
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ta7 ta7Var = this.l;
        wp2 wp2Var = new wp2(((Number) ta7Var.getValue()).longValue() > 120000 ? 60000L : ((Number) ta7Var.getValue()).longValue());
        wp2Var.a(this);
        wp2Var.b();
        this.i = wp2Var;
        dn3 dn3Var = this.j;
        if (dn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dn3Var.b.setOnClickListener(new View.OnClickListener() { // from class: fd0
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        dn3 dn3Var2 = this.j;
        if (dn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dn3Var2.c.findViewById(R.id.iv_cancel).setOnClickListener(new View.OnClickListener() { // from class: gd0
            public final void onClick(View view2) {
                AppViewModel.Companion.get().cancelAudioRoomPkMatchState();
                AudioRoomPkInvateWaitTimeDialog audioRoomPkInvateWaitTimeDialog = this.a;
                jm3 dialogManager = audioRoomPkInvateWaitTimeDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                AudioRoomPkPresenter mvpPresenter = audioRoomPkInvateWaitTimeDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.a.a(((Number) audioRoomPkInvateWaitTimeDialog.k.getValue()).longValue(), ((Number) audioRoomPkInvateWaitTimeDialog.m.getValue()).longValue(), new AudioRoomPkPresenter$cancelInviteRoomPk$1(mvpPresenter));
                }
            }
        });
        dn3 dn3Var3 = this.j;
        if (dn3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.g(dn3Var3.a, (String) this.n.getValue(), true, 0, 4);
        dn3 dn3Var4 = this.j;
        if (dn3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        SVGAImageView sVGAImageView = dn3Var4.d;
        sVGAImageView.getClass();
        a9b.e(sVGAImageView, "roomAudioPk/ic_room_pk_match.svga", SvgaLoading.SourceType.ASSET, false, 12);
        dn3 dn3Var5 = this.j;
        if (dn3Var5 != null) {
            dn3Var5.f.setText(R.string.room_audio_pk_invite_wait_tip);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.kc9
    public final void r2(long j) {
        dn3 dn3Var = this.j;
        if (dn3Var != null) {
            dn3Var.e.setText(TimeUtils.getDateTimeString(j, "mm:ss"));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.kc9
    public final void v() {
        AppViewModel.Companion.get().cancelAudioRoomPkMatchState();
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.a.a(((Number) this.k.getValue()).longValue(), ((Number) this.m.getValue()).longValue(), new AudioRoomPkPresenter$cancelInviteRoomPk$1(mvpPresenter));
        }
        dismiss();
    }

    @Override // defpackage.kc9
    public final void onCancel() {
    }
}