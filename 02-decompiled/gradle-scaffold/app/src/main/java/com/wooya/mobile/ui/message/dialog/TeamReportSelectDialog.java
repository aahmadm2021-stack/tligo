package com.wooya.mobile.ui.message.dialog;

import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.ebc;
import defpackage.g2c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

public final class TeamReportSelectDialog extends BaseComposeDialogFragment {
    public ArrayList b;
    public Function1 c = new qtb(24);

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-918304388);
        int i2 = (um5Var.h(this) ? 4 : 2) | i;
        int i3 = 9;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            ArrayList arrayList = this.b;
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            if (zH || objO == id2.a) {
                objO = new g2c(this, i3);
                um5Var.k0(objO);
            }
            cj3.e(arrayList, (Function1) objO, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, i3);
        }
    }

    public final int T6() {
        return 80;
    }
}