package com.wooya.mobile.room.honor;

import android.view.Window;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.gt4;
import defpackage.h16;
import defpackage.is2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class HonorThroneActionDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new h16(this, 0));
    public final ta7 c = kotlin.a.b(new h16(this, 2));
    public final ta7 d = kotlin.a.b(new hq5(17));

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-671444896);
        int i2 = 4;
        int i3 = (um5Var.f(this) ? 4 : 2) | i;
        int i4 = 14;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (objO == obj) {
                objO = qi2.E(Boolean.FALSE);
                um5Var.k0(objO);
            }
            mw8 mw8Var = (mw8) objO;
            int iIntValue = ((Number) this.b.getValue()).intValue();
            boolean zBooleanValue = ((Boolean) mw8Var.getValue()).booleanValue();
            int i5 = i3 & 14;
            boolean z = i5 == 4;
            Object objO2 = um5Var.O();
            if (z || objO2 == obj) {
                objO2 = new h16(this, 3);
                um5Var.k0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean z2 = i5 == 4;
            Object objO3 = um5Var.O();
            if (z2 || objO3 == obj) {
                objO3 = new h16(this, i2);
                um5Var.k0(objO3);
            }
            Function0 function1 = (Function0) objO3;
            boolean z3 = i5 == 4;
            Object objO4 = um5Var.O();
            if (z3 || objO4 == obj) {
                objO4 = new h16(this, 5);
                um5Var.k0(objO4);
            }
            Function0 function2 = (Function0) objO4;
            boolean z4 = i5 == 4;
            Object objO5 = um5Var.O();
            if (z4 || objO5 == obj) {
                objO5 = new is2(29, this, mw8Var);
                um5Var.k0(objO5);
            }
            Function0 function3 = (Function0) objO5;
            boolean z5 = i5 == 4;
            Object objO6 = um5Var.O();
            if (z5 || objO6 == obj) {
                objO6 = new h16(this, 6);
                um5Var.k0(objO6);
            }
            and.g(iIntValue, zBooleanValue, function0, function1, function2, function3, (Function0) objO6, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(this, i, i4);
        }
    }

    public final void V6(Window window) {
        super.V6(window);
        window.setLayout(-1, -2);
        window.setDimAmount(0.3f);
    }
}