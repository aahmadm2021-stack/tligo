package com.wooya.mobile.ui.home.dialog;

import android.os.Bundle;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.dz7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class SignInTaskDialog extends BaseComposeDialogFragment {
    public com.wooya.mobile.ui.home.dialog.viewmodel.c b;
    public List c;

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1270901590);
        int i2 = (um5Var.h(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, -1565713593);
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (zH || objO == rs7Var) {
                objO = new z9a(this, 27);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, com.wooya.mobile.ui.home.dialog.viewmodel.c.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            com.wooya.mobile.ui.home.dialog.viewmodel.c cVar = (com.wooya.mobile.ui.home.dialog.viewmodel.c) dl6.W(hkaVar.b(com.wooya.mobile.ui.home.dialog.viewmodel.c.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            this.b = cVar;
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == rs7Var) {
                objO2 = new Function0() { // from class: com.wooya.mobile.ui.home.dialog.g
                    public final Object invoke() {
                        SignInTaskDialog signInTaskDialog = this.a;
                        signInTaskDialog.U6().p();
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_sign_in_V1620);
                        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(signInTaskDialog), (dp2) null, new SignInTaskDialog$GetComposeContent$2$1$1(signInTaskDialog, null), 1, (Object) null);
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            hh1.e(cVar, (Function0) objO2, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(this, i, 29);
        }
    }

    public final void onDestroyView() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = this.c;
        bundle.putParcelableArrayList("SignInTaskDialog_RESULT_DATA", arrayList instanceof ArrayList ? arrayList : null);
        Unit unit = Unit.a;
        getParentFragmentManager().f0(bundle, "SignInTaskDialog_RESULT");
        super.onDestroyView();
    }
}