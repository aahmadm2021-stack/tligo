package com.wooya.mobile.room.roompk;

import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.dz7;
import defpackage.n5b;
import defpackage.ou9;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class PkQuizSelectDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new ou9(this, 0));
    public final ta7 c = kotlin.a.b(new ou9(this, 1));
    public com.wooya.mobile.room.roompk.viewmodel.b d;

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-26291076);
        int i2 = 2;
        int i3 = (um5Var.h(this) ? 4 : 2) | i;
        int i4 = 1;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, 504081982);
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (zH || objO == obj) {
                objO = new be8(this, 23);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, com.wooya.mobile.room.roompk.viewmodel.b.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            com.wooya.mobile.room.roompk.viewmodel.b bVar = (com.wooya.mobile.room.roompk.viewmodel.b) dl6.W(hkaVar.b(com.wooya.mobile.room.roompk.viewmodel.b.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            this.d = bVar;
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new ou9(this, i2);
                um5Var.k0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zH3 = um5Var.h(this);
            Object objO3 = um5Var.O();
            if (zH3 || objO3 == obj) {
                objO3 = new a(this, i4);
                um5Var.k0(objO3);
            }
            n5b.e(bVar, function0, (Function2) objO3, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(this, i, 9);
        }
    }
}