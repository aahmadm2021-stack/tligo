package com.wooya.mobile.ui.home.dialog;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.ui.home.viewmodel.a;
import defpackage.dka;
import defpackage.hka;
import defpackage.id2;
import defpackage.kd2;
import defpackage.l10;
import defpackage.lff;
import defpackage.qde;
import defpackage.rs7;
import defpackage.um5;
import defpackage.wga;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class NewUserPackDialog extends BaseComposeDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void S6(kd2 kd2Var, int i) throws IllegalStateException {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-11616154);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, 1721781047);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (z || objO == rs7Var) {
                objO = new be8(this, 15);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, a.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            a aVarV = zk6.V(hkaVar.b(a.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            boolean z2 = i3 == 4;
            Object objO2 = um5Var.O();
            if (z2 || objO2 == rs7Var) {
                objO2 = new bw7(this, 24);
                um5Var.k0(objO2);
            }
            f.c(aVarV, (Function0) objO2, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(this, i, 6);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final int T6() {
        return 49;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        setCancelable(false);
    }
}