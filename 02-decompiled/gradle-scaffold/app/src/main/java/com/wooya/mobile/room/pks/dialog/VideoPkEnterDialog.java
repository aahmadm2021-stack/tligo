package com.wooya.mobile.room.pks.dialog;

import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import defpackage.ebc;
import defpackage.k5e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class VideoPkEnterDialog extends BaseComposeBottomSheetDialogFragment {
    public final ta7 d = kotlin.a.b(new k5e(this, 0));

    public VideoPkEnterDialog() {
        kotlin.a.b(new k5e(this, 1));
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1212574412);
        int i2 = 2;
        int i3 = 4;
        int i4 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i4 & 1, (i4 & 3) != 2)) {
            boolean zIsShowTeamPk = AppGlobalVariable.INSTANCE.isShowTeamPk();
            int i5 = i4 & 14;
            boolean z = i5 == 4;
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (z || objO == obj) {
                objO = new k5e(this, i2);
                um5Var.k0(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean z2 = i5 == 4;
            Object objO2 = um5Var.O();
            if (z2 || objO2 == obj) {
                objO2 = new k5e(this, 3);
                um5Var.k0(objO2);
            }
            Function0 function1 = (Function0) objO2;
            boolean z3 = i5 == 4;
            Object objO3 = um5Var.O();
            if (z3 || objO3 == obj) {
                objO3 = new k5e(this, i3);
                um5Var.k0(objO3);
            }
            c03.b(zIsShowTeamPk, function0, function1, (Function0) objO3, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 22);
        }
    }
}