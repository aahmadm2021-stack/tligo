package com.wooya.mobile.room.avroom.dialog.room;

import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.a82;
import defpackage.d24;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class FaceUnityLoadProgressDialog extends BaseComposeDialogFragment {
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1790734105);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new d24(this, 15);
                um5Var.k0(objO);
            }
            a.a((Function0) objO, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new a82(this, i, 26);
        }
    }
}