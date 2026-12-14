package com.wooya.mobile.ui.home.dialog;

import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.ui.home.dialog.viewmodel.b;
import defpackage.dka;
import defpackage.ep;
import defpackage.hka;
import defpackage.id2;
import defpackage.kd2;
import defpackage.l10;
import defpackage.lff;
import defpackage.qde;
import defpackage.rs7;
import defpackage.ta7;
import defpackage.um5;
import defpackage.wga;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class SignInAwardsDialog extends BaseComposeDialogFragment {
    public final ta7 b = a.b(new tvb(this, 0));

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void S6(kd2 kd2Var, int i) throws IllegalStateException {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1481547400);
        int i2 = (um5Var.h(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, 2132878830);
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (zH || objO == rs7Var) {
                objO = new uvb(this, 0);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, b.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            b bVarV = zk6.V(hkaVar.b(b.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == rs7Var) {
                objO2 = new tvb(this, 1);
                um5Var.k0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zH3 = um5Var.h(this);
            Object objO3 = um5Var.O();
            if (zH3 || objO3 == rs7Var) {
                objO3 = new tvb(this, 2);
                um5Var.k0(objO3);
            }
            Function0 function1 = (Function0) objO3;
            boolean zH4 = um5Var.h(this);
            Object objO4 = um5Var.O();
            if (zH4 || objO4 == rs7Var) {
                objO4 = new uvb(this, 1);
                um5Var.k0(objO4);
            }
            f.t(bVarV, function0, function1, (Function1) objO4, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(this, i, 28);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        if (((Boolean) this.b.getValue()).booleanValue()) {
            rv1.J(ep.g(), this, "SignInAwardsDialog_RESULT");
        }
        super.onDestroyView();
    }
}