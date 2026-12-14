package com.wooya.mobile.ui.sud.domino.dialog;

import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.eu3;
import defpackage.fu3;
import defpackage.lzb;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class DominoStartHelpDialog extends BaseComposeDialogFragment {
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1321779313);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 0;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new eu3(this, i3);
                um5Var.k0(objO);
            }
            lzb.e((Function0) objO, new nn3(3), t23.A(1537988951, new fu3(this), um5Var), um5Var, 432, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new fu3(this, i);
        }
    }
}