package com.wooya.mobile.ui.me.user.dialog;

import android.view.Window;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.b31;
import defpackage.bl;
import defpackage.sq2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class BindNewRelationDialog extends BaseComposeDialogFragment {
    public sq2 b;
    public yt c;
    public final ta7 d = kotlin.a.b(new b31(this, 0));

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-268171286);
        int i2 = 2;
        int i3 = (um5Var.h(this) ? 4 : 2) | i;
        int i4 = 1;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            BindRelationDialogContent bindRelationDialogContent = (BindRelationDialogContent) this.d.getValue();
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (zH || objO == obj) {
                objO = new b31(this, i4);
                um5Var.k0(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new b31(this, i2);
                um5Var.k0(objO2);
            }
            pia.c(bindRelationDialogContent, function0, (Function0) objO2, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new bl(this, i, 19);
        }
    }

    public final void V6(Window window) {
        super.V6(window);
        window.setLayout(-1, -1);
        window.clearFlags(2);
    }
}