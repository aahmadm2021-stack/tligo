package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.wooya.mobile.room.roompk.AudioRoomPkQuizResultDialog;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.rj3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkQuizResultDialog extends AudioRoomPkOperationBaseDialog {
    public rj3 c;
    public final ta7 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;

    public AudioRoomPkQuizResultDialog() {
        final int i = 0;
        this.d = kotlin.a.b(new Function0(this) { // from class: we0
            public final /* synthetic */ AudioRoomPkQuizResultDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkQuizResultDialog audioRoomPkQuizResultDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("inputPrice") : 0);
                    case 1:
                        Bundle arguments2 = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("outputPrice") : 0);
                    case 2:
                        Bundle arguments3 = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("type") : 0);
                    default:
                        Bundle arguments4 = audioRoomPkQuizResultDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("price") : 0L);
                }
            }
        });
        final int i2 = 1;
        this.e = kotlin.a.b(new Function0(this) { // from class: we0
            public final /* synthetic */ AudioRoomPkQuizResultDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkQuizResultDialog audioRoomPkQuizResultDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("inputPrice") : 0);
                    case 1:
                        Bundle arguments2 = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("outputPrice") : 0);
                    case 2:
                        Bundle arguments3 = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("type") : 0);
                    default:
                        Bundle arguments4 = audioRoomPkQuizResultDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("price") : 0L);
                }
            }
        });
        final int i3 = 2;
        this.f = kotlin.a.b(new Function0(this) { // from class: we0
            public final /* synthetic */ AudioRoomPkQuizResultDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                AudioRoomPkQuizResultDialog audioRoomPkQuizResultDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("inputPrice") : 0);
                    case 1:
                        Bundle arguments2 = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("outputPrice") : 0);
                    case 2:
                        Bundle arguments3 = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("type") : 0);
                    default:
                        Bundle arguments4 = audioRoomPkQuizResultDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("price") : 0L);
                }
            }
        });
        final int i4 = 3;
        this.g = kotlin.a.b(new Function0(this) { // from class: we0
            public final /* synthetic */ AudioRoomPkQuizResultDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                AudioRoomPkQuizResultDialog audioRoomPkQuizResultDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("inputPrice") : 0);
                    case 1:
                        Bundle arguments2 = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("outputPrice") : 0);
                    case 2:
                        Bundle arguments3 = audioRoomPkQuizResultDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("type") : 0);
                    default:
                        Bundle arguments4 = audioRoomPkQuizResultDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("price") : 0L);
                }
            }
        });
    }

    @Override // com.wooya.mobile.room.roompk.AudioRoomPkOperationBaseDialog
    public final void T6() {
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        rj3 rj3Var = this.c;
        if (rj3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rj3Var.a.setOnClickListener(new View.OnClickListener() { // from class: ve0
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        int iIntValue = ((Number) this.f.getValue()).intValue();
        ta7 ta7Var = this.g;
        ta7 ta7Var2 = this.d;
        if (iIntValue != 0) {
            ta7 ta7Var3 = this.e;
            if (iIntValue == 1) {
                rj3 rj3Var2 = this.c;
                if (rj3Var2 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var2.b.setImageResource(R.mipmap.ic_audio_pk_quiz_result_bg1);
                rj3 rj3Var3 = this.c;
                if (rj3Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var3.d.setBackgroundColor(-1713683968);
                rj3 rj3Var4 = this.c;
                if (rj3Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var4.e.setBackgroundColor(-1713683968);
                rj3 rj3Var5 = this.c;
                if (rj3Var5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var5.f.setImageResource(R.mipmap.ic_audio_pk_quiz_result_item_bg1);
                rj3 rj3Var6 = this.c;
                if (rj3Var6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var6.k.setText(R.string.audio_pk_quiz_result_tip1);
                rj3 rj3Var7 = this.c;
                if (rj3Var7 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var7.g.setText(getString(R.string.audio_pk_quiz_result_item1, new Object[]{String.valueOf(((Number) ta7Var.getValue()).longValue())}));
                rj3 rj3Var8 = this.c;
                if (rj3Var8 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var8.h.setText(getString(R.string.audio_pk_quiz_result_item2, new Object[]{String.valueOf(((Number) ta7Var2.getValue()).intValue())}));
                rj3 rj3Var9 = this.c;
                if (rj3Var9 != null) {
                    rj3Var9.i.setText(getString(R.string.audio_pk_quiz_result_item3, new Object[]{String.valueOf(((Number) ta7Var3.getValue()).intValue())}));
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            if (iIntValue == 2) {
                rj3 rj3Var10 = this.c;
                if (rj3Var10 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var10.b.setImageResource(R.mipmap.ic_audio_pk_quiz_result_bg2);
                rj3 rj3Var11 = this.c;
                if (rj3Var11 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var11.d.setBackgroundColor(872415231);
                rj3 rj3Var12 = this.c;
                if (rj3Var12 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var12.e.setBackgroundColor(872415231);
                rj3 rj3Var13 = this.c;
                if (rj3Var13 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var13.f.setBackgroundColor(872415231);
                rj3 rj3Var14 = this.c;
                if (rj3Var14 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var14.k.setText(R.string.audio_pk_quiz_result_tip2);
                rj3 rj3Var15 = this.c;
                if (rj3Var15 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var15.g.setText(getString(R.string.audio_pk_quiz_result_item1, new Object[]{String.valueOf(((Number) ta7Var.getValue()).longValue())}));
                rj3 rj3Var16 = this.c;
                if (rj3Var16 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rj3Var16.h.setText(getString(R.string.audio_pk_quiz_result_item2, new Object[]{String.valueOf(((Number) ta7Var2.getValue()).intValue())}));
                rj3 rj3Var17 = this.c;
                if (rj3Var17 != null) {
                    rj3Var17.i.setText(getString(R.string.audio_pk_quiz_result_item3, new Object[]{String.valueOf(-((Number) ta7Var3.getValue()).intValue())}));
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            if (iIntValue != 3) {
                return;
            }
        }
        rj3 rj3Var18 = this.c;
        if (rj3Var18 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rj3Var18.b.setImageResource(R.mipmap.ic_audio_pk_quiz_result_bg1);
        rj3 rj3Var19 = this.c;
        if (rj3Var19 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rj3Var19.d.setBackgroundColor(-1713683968);
        rj3 rj3Var20 = this.c;
        if (rj3Var20 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rj3Var20.e.setBackgroundColor(-1713683968);
        rj3 rj3Var21 = this.c;
        if (rj3Var21 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rj3Var21.f.setVisibility(8);
        rj3 rj3Var22 = this.c;
        if (rj3Var22 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rj3Var22.k.setText(R.string.audio_pk_quiz_result_tip3);
        rj3 rj3Var23 = this.c;
        if (rj3Var23 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(rj3Var23.c);
        rj3 rj3Var24 = this.c;
        if (rj3Var24 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rj3Var24.g.setText(getString(R.string.audio_pk_quiz_result_item1, new Object[]{String.valueOf(((Number) ta7Var.getValue()).longValue())}));
        rj3 rj3Var25 = this.c;
        if (rj3Var25 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rj3Var25.h.setText(getString(R.string.audio_pk_quiz_result_item2, new Object[]{String.valueOf(((Number) ta7Var2.getValue()).intValue())}));
        rj3 rj3Var26 = this.c;
        if (rj3Var26 != null) {
            rj3Var26.j.setText(getString(R.string.audio_pk_quiz_result_tip33, new Object[]{String.valueOf(((Number) ta7Var2.getValue()).intValue())}));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = rj3.l;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        rj3 rj3Var = (rj3) hbe.inflateInternal(layoutInflater, R.layout.dialog_audio_room_pk_quiz_result, viewGroup, false, (Object) null);
        rj3Var.getClass();
        this.c = rj3Var;
        View root = rj3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }
}