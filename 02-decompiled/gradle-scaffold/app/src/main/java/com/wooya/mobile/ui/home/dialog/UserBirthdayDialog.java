package com.wooya.mobile.ui.home.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.ep;
import defpackage.id2;
import defpackage.kd2;
import defpackage.ta7;
import defpackage.um5;
import defpackage.wga;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function1;

public final class UserBirthdayDialog extends BaseComposeDialogFragment {
    public final ta7 b = a.b(new b9d(this, 2));

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-22766616);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            otd otdVar = (otd) this.b.getValue();
            boolean z = (i2 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new g2c(this, 21);
                um5Var.k0(objO);
            }
            f.u(otdVar, (Function1) objO, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 13);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void V6(Window window) {
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(17);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final boolean isCancelable() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        rv1.J(ep.g(), this, "UserBirthdayDialog_RESULT");
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }
}