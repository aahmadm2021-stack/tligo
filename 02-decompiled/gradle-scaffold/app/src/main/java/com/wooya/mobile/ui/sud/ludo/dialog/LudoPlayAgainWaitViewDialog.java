package com.wooya.mobile.ui.sud.ludo.dialog;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.state.UiStateKt;
import defpackage.cz7;
import defpackage.dz7;
import defpackage.iy7;
import defpackage.mb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

public final class LudoPlayAgainWaitViewDialog extends LudoBaseCenterDialog {
    public final ta7 b = kotlin.a.b(new cz7(this, 0));
    public final ta7 c = kotlin.a.b(new cz7(this, 1));
    public final ta7 d = kotlin.a.b(new cz7(this, 2));

    @Override // com.wooya.mobile.ui.sud.ludo.dialog.LudoBaseCenterDialog
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-20646875);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 0;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (objO == obj) {
                objO = qi2.E(Long.valueOf((((Number) this.b.getValue()).longValue() - System.currentTimeMillis()) / 1000));
                um5Var.k0(objO);
            }
            mw8 mw8Var = (mw8) objO;
            Unit unit = Unit.a;
            boolean z = (i2 & 14) == 4;
            Object objO2 = um5Var.O();
            if (z || objO2 == obj) {
                objO2 = new LudoPlayAgainWaitViewDialog$GetComposeContent$1$1(this, mw8Var, null);
                um5Var.k0(objO2);
            }
            y00.e(um5Var, unit, (Function2) objO2);
            el8 el8VarE = bzb.e(bl8.a, 1.0f);
            Object objO3 = um5Var.O();
            if (objO3 == obj) {
                objO3 = new iy7(7);
                um5Var.k0(objO3);
            }
            a10.b(el8VarE, false, (Function0) objO3, t23.A(2146227138, new mb(13, this, mw8Var), um5Var), um5Var, 3510);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(this, i, i3);
        }
    }

    @Override // com.wooya.mobile.ui.sud.ludo.dialog.LudoBaseCenterDialog
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.c.getValue()).longValue();
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new LudoPlayAgainWaitViewDialog$onViewCreated$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
    }
}