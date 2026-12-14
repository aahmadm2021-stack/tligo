package com.wooya.mobile.ui.home.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.tongdaxing.xchat_core.home.BirthDayRewardAllBean;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.ep;
import defpackage.id2;
import defpackage.kd2;
import defpackage.ta7;
import defpackage.um5;
import defpackage.wga;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.functions.Function0;

public final class OneYearHappyDialog extends BaseComposeDialogFragment {
    public final ta7 b = a.b(new ee9(this, 0));

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(594617790);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            ge9 ge9Var = (ge9) this.b.getValue();
            boolean z = (i2 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new ee9(this, 1);
                um5Var.k0(objO);
            }
            f.e(ge9Var, (Function0) objO, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(this, i, 7);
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
        Bundle arguments = getArguments();
        rv1.J(ep.h(new Pair("OneYearHappyDialog_DATA", arguments != null ? (BirthDayRewardAllBean) arguments.getParcelable("next") : null)), this, "OneYearHappyDialog_RESULT");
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