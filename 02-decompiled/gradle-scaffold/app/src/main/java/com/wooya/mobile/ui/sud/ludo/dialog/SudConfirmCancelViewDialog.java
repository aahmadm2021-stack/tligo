package com.wooya.mobile.ui.sud.ludo.dialog;

import com.tongdaxing.xchat_core.state.UiStateKt;
import defpackage.chc;
import defpackage.ebc;
import defpackage.mb;
import defpackage.rfc;
import defpackage.y8b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class SudConfirmCancelViewDialog extends LudoBaseCenterDialog {
    public static final /* synthetic */ int d = 0;
    public Function1 b;
    public final ta7 c = kotlin.a.b(new rfc(this, 0));

    @Override // com.wooya.mobile.ui.sud.ludo.dialog.LudoBaseCenterDialog
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(760305887);
        int i2 = (um5Var.h(this) ? 4 : 2) | i;
        int i3 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (objO == obj) {
                objO = qi2.E(Boolean.FALSE);
                um5Var.k0(objO);
            }
            mw8 mw8Var = (mw8) objO;
            ta7 ta7Var = this.c;
            wt6.F("SudConfirmCancelViewDialog", z8.l("SudConfirmCancelViewDialog gameMark ", (String) ta7Var.getValue()), new long[]{804, 721});
            String str = (String) ta7Var.getValue();
            el8 el8VarE = bzb.e(bl8.a, 1.0f);
            Object objO2 = um5Var.O();
            int i4 = 19;
            if (objO2 == obj) {
                objO2 = new y8b(i4);
                um5Var.k0(objO2);
            }
            chc.b(28080, um5Var, el8VarE, t23.A(-924391685, new mb(i4, this, mw8Var), um5Var), str, (Function0) objO2, false);
            if (((Boolean) mw8Var.getValue()).booleanValue()) {
                um5Var.a0(-1383187371);
                Object objO3 = um5Var.O();
                if (objO3 == obj) {
                    objO3 = new y8b(20);
                    um5Var.k0(objO3);
                }
                a10.h(6, 0, um5Var, (Function0) objO3);
                um5Var.p(false);
            } else {
                um5Var.a0(-1383112413);
                um5Var.p(false);
            }
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, i3);
        }
    }
}