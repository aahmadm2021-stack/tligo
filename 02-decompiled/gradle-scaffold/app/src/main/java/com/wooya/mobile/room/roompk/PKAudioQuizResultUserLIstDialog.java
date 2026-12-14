package com.wooya.mobile.room.roompk;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.dz7;
import defpackage.vi9;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class PKAudioQuizResultUserLIstDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new vi9(this, 0));
    public final ta7 c = kotlin.a.b(new vi9(this, 1));
    public final ta7 d = kotlin.a.b(new vi9(this, 2));

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(2083588150);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 8;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, 873456273);
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (z || objO == obj) {
                objO = new be8(this, 19);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, com.wooya.mobile.room.roompk.viewmodel.a.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            com.wooya.mobile.room.roompk.viewmodel.a aVar = (com.wooya.mobile.room.roompk.viewmodel.a) dl6.W(hkaVar.b(com.wooya.mobile.room.roompk.viewmodel.a.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            boolean zBooleanValue = ((Boolean) this.c.getValue()).booleanValue();
            boolean z2 = i4 == 4;
            Object objO2 = um5Var.O();
            if (z2 || objO2 == obj) {
                objO2 = new vi9(this, 3);
                um5Var.k0(objO2);
            }
            pia.h(aVar, zBooleanValue, (Function0) objO2, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(this, i, i3);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.d.getValue()).longValue();
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new PKAudioQuizResultUserLIstDialog$onCreate$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        setCancelable(false);
    }
}