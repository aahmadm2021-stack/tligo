package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.wooya.mobile.room.roompk.AudioRoomPkOkCancelDialog;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.nj3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkOkCancelDialog extends AudioRoomPkOperationBaseDialog {
    public nj3 c;
    public final ta7 d;
    public final ta7 e;
    public wd0 f;
    public wd0 g;

    public AudioRoomPkOkCancelDialog() {
        final int i = 0;
        this.d = kotlin.a.b(new Function0(this) { // from class: td0
            public final /* synthetic */ AudioRoomPkOkCancelDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkOkCancelDialog audioRoomPkOkCancelDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkOkCancelDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("title");
                        }
                        return null;
                    default:
                        Bundle arguments2 = audioRoomPkOkCancelDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("tip");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.e = kotlin.a.b(new Function0(this) { // from class: td0
            public final /* synthetic */ AudioRoomPkOkCancelDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkOkCancelDialog audioRoomPkOkCancelDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkOkCancelDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("title");
                        }
                        return null;
                    default:
                        Bundle arguments2 = audioRoomPkOkCancelDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("tip");
                        }
                        return null;
                }
            }
        });
    }

    public final nj3 V6() {
        nj3 nj3Var = this.c;
        if (nj3Var != null) {
            return nj3Var;
        }
        Intrinsics.h("binding");
        throw null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        String str;
        String str2;
        view.getClass();
        CommonViewExtKt.visible(V6().a, this.g != null);
        V6().a.setOnClickListener(new View.OnClickListener() { // from class: ud0
            public final void onClick(View view2) {
                AudioRoomPkOkCancelDialog audioRoomPkOkCancelDialog = this.a;
                wd0 wd0Var = audioRoomPkOkCancelDialog.g;
                if (wd0Var != null) {
                    wd0Var.a();
                }
                audioRoomPkOkCancelDialog.dismiss();
            }
        });
        wd0 wd0Var = this.f;
        if (wd0Var != null && (str2 = wd0Var.a) != null) {
            V6().b.setText(str2);
        }
        wd0 wd0Var2 = this.g;
        if (wd0Var2 != null && (str = wd0Var2.a) != null) {
            V6().a.setText(str);
        }
        V6().b.setOnClickListener(new View.OnClickListener() { // from class: vd0
            public final void onClick(View view2) {
                AudioRoomPkOkCancelDialog audioRoomPkOkCancelDialog = this.a;
                wd0 wd0Var3 = audioRoomPkOkCancelDialog.f;
                if (wd0Var3 != null) {
                    wd0Var3.a();
                }
                audioRoomPkOkCancelDialog.dismiss();
            }
        });
        V6().d.setText((String) this.d.getValue());
        V6().c.setText((String) this.e.getValue());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = nj3.e;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        nj3 nj3Var = (nj3) hbe.inflateInternal(layoutInflater, R.layout.dialog_audio_room_pk_ok_cancel, viewGroup, false, (Object) null);
        nj3Var.getClass();
        this.c = nj3Var;
        View root = nj3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.room.roompk.AudioRoomPkOperationBaseDialog, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        this.g = null;
        this.f = null;
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return this.g == null || this.f == null;
    }
}