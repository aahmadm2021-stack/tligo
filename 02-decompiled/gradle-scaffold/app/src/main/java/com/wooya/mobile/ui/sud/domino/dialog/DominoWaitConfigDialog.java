package com.wooya.mobile.ui.sud.domino.dialog;

import android.os.Bundle;
import androidx.lifecycle.c;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.sud.bean.SudGameInfoBean;
import com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment;
import defpackage.d08;
import defpackage.gu3;
import defpackage.hq3;
import defpackage.iu3;
import defpackage.sq2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class DominoWaitConfigDialog extends SudBaseBottomSheetDialogFragment {
    public final ta7 d = kotlin.a.b(new gu3(this, 0));
    public final ta7 e = kotlin.a.b(new gu3(this, 1));
    public SudGameInfoBean f;
    public d08 g;

    @Override // com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment
    public final void W6(kd2 kd2Var, int i) {
        int i2;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(737419785);
        int i3 = 4;
        int i4 = 2;
        if ((i & 6) == 0) {
            i2 = (um5Var.h(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, -9187965);
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (zH || objO == obj) {
                objO = new sq2(this, 8);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, d08.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            d08 d08Var = (d08) dl6.W(hkaVar.b(d08.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            this.g = d08Var;
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new gu3(this, i4);
                um5Var.k0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zH3 = um5Var.h(this);
            Object objO3 = um5Var.O();
            if (zH3 || objO3 == obj) {
                objO3 = new gu3(this, 3);
                um5Var.k0(objO3);
            }
            Function0 function1 = (Function0) objO3;
            boolean zH4 = um5Var.h(this);
            Object objO4 = um5Var.O();
            if (zH4 || objO4 == obj) {
                objO4 = new gu3(this, i3);
                um5Var.k0(objO4);
            }
            iu3.a(d08Var, function0, function1, (Function0) objO4, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new hq3(this, i, i4);
        }
    }

    @Override // com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment
    public final String X6() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("gameMark")) == null) ? UiStateKt.toastDefault : string;
    }

    @Override // com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment
    public final void Y6() {
        new DominoStartHelpDialog().show(getParentFragmentManager(), "DominoStartHelpDialog");
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f = arguments != null ? (SudGameInfoBean) arguments.getParcelable("gameInfo") : null;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.d.getValue()).longValue();
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new DominoWaitConfigDialog$onCreate$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
    }
}