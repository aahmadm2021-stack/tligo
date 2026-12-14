package com.wooya.mobile.ui.sud.ludo.dialog;

import com.tongdaxing.xchat_core.state.UiStateKt;
import defpackage.chc;
import defpackage.gt4;
import defpackage.iy7;
import defpackage.mb;
import defpackage.sy7;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class LudoConfirmTipViewDialog extends LudoBaseCenterDialog {
    public static final /* synthetic */ int c = 0;
    public final ta7 b = kotlin.a.b(new sy7(this));

    @Override // com.wooya.mobile.ui.sud.ludo.dialog.LudoBaseCenterDialog
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1964533553);
        int i2 = 4;
        int i3 = (um5Var.h(this) ? 4 : 2) | i;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (objO == obj) {
                objO = qi2.E(Boolean.FALSE);
                um5Var.k0(objO);
            }
            mw8 mw8Var = (mw8) objO;
            String str = (String) this.b.getValue();
            el8 el8VarE = bzb.e(bl8.a, 1.0f);
            Object objO2 = um5Var.O();
            if (objO2 == obj) {
                objO2 = new iy7(i2);
                um5Var.k0(objO2);
            }
            chc.b(28080, um5Var, el8VarE, t23.A(-469671091, new mb(9, this, mw8Var), um5Var), str, (Function0) objO2, false);
            if (((Boolean) mw8Var.getValue()).booleanValue()) {
                um5Var.a0(-2099015805);
                Object objO3 = um5Var.O();
                if (objO3 == obj) {
                    objO3 = new iy7(5);
                    um5Var.k0(objO3);
                }
                a10.h(6, 0, um5Var, (Function0) objO3);
                um5Var.p(false);
            } else {
                um5Var.a0(-2098940847);
                um5Var.p(false);
            }
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(this, i, 28);
        }
    }
}