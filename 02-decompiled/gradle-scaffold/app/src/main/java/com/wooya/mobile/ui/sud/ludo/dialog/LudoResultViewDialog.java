package com.wooya.mobile.ui.sud.ludo.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.sud.SudNetWorkDepository;
import com.tongdaxing.xchat_core.sud.bean.SudGameInfoBean;
import com.tongdaxing.xchat_core.sud.bean.SudGameResultBean;
import com.tongdaxing.xchat_core.sud.bean.SudUserInfoBean;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.ui.sud.ludo.dialog.LudoResultViewDialog;
import defpackage.hz7;
import defpackage.iy7;
import defpackage.lz7;
import defpackage.mb;
import defpackage.rz7;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

public final class LudoResultViewDialog extends LudoBaseCenterDialog {
    public hm9 e;
    public long i;
    public final ta7 b = kotlin.a.b(new rz7(this, 0));
    public final ta7 c = kotlin.a.b(new rz7(this, 2));
    public final ta7 d = kotlin.a.b(new rz7(this, 3));
    public final ta7 f = kotlin.a.b(new rz7(this, 4));
    public final ta7 g = kotlin.a.b(new rz7(this, 5));
    public final ta7 h = kotlin.a.b(new rz7(this, 6));
    public final ta7 j = kotlin.a.b(new iy7(15));

    public static final void X6(mw8 mw8Var, boolean z) {
        mw8Var.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    @Override // com.wooya.mobile.ui.sud.ludo.dialog.LudoBaseCenterDialog
    public final void S6(kd2 kd2Var, final int i) {
        final ?? r11;
        Function2 function2;
        wga wgaVarT;
        List<SudUserInfoBean> userList;
        Object obj;
        np2 np2Var;
        boolean z;
        Object obj2;
        boolean z2;
        Object obj3;
        Object obj4;
        Object obj5;
        final LudoResultViewDialog ludoResultViewDialog = this;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1241098349);
        int i2 = (um5Var.h(ludoResultViewDialog) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            SudGameResultBean sudGameResultBean = (SudGameResultBean) ludoResultViewDialog.b.getValue();
            if (sudGameResultBean == null || (userList = sudGameResultBean.getUserList()) == null) {
                wgaVarT = um5Var.t();
                if (wgaVarT == null) {
                    return;
                }
                final int i3 = 1;
                function2 = new Function2(ludoResultViewDialog, i, i3) { // from class: sz7
                    public final /* synthetic */ int a;
                    public final /* synthetic */ LudoResultViewDialog b;

                    {
                        this.a = i3;
                        this.b = ludoResultViewDialog;
                    }

                    public final Object invoke(Object obj6, Object obj7) {
                        int i4 = this.a;
                        LudoResultViewDialog ludoResultViewDialog2 = this.b;
                        kd2 kd2Var2 = (kd2) obj6;
                        ((Integer) obj7).getClass();
                        switch (i4) {
                            case 0:
                                ludoResultViewDialog2.S6(kd2Var2, hda.X(1));
                                break;
                            default:
                                ludoResultViewDialog2.S6(kd2Var2, hda.X(1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                Object objO = um5Var.O();
                ta7 ta7Var = ludoResultViewDialog.h;
                rs7 rs7Var = id2.a;
                if (objO == rs7Var) {
                    obj = objO;
                    Boolean bool = (Boolean) ta7Var.getValue();
                    bool.getClass();
                    hm9 hm9VarE = qi2.E(bool);
                    um5Var.k0(hm9VarE);
                    obj = hm9VarE;
                }
                obj = objO;
                mw8 mw8Var = (mw8) obj;
                Object objO2 = um5Var.O();
                Object obj6 = objO2;
                if (objO2 == rs7Var) {
                    hm9 hm9VarE2 = qi2.E(new SudNetWorkDepository());
                    um5Var.k0(hm9VarE2);
                    obj6 = hm9VarE2;
                }
                final mw8 mw8Var2 = (mw8) obj6;
                Object objO3 = um5Var.O();
                Object obj7 = objO3;
                if (objO3 == rs7Var) {
                    np2 np2VarS = y00.s(CoroutineThread.INSTANCE.getViewDispatcher(), um5Var);
                    um5Var.k0(np2VarS);
                    obj7 = np2VarS;
                }
                np2 np2Var2 = (np2) obj7;
                Object objO4 = um5Var.O();
                Object obj8 = objO4;
                if (objO4 == rs7Var) {
                    hm9 hm9VarE3 = qi2.E(Boolean.FALSE);
                    um5Var.k0(hm9VarE3);
                    obj8 = hm9VarE3;
                }
                final mw8 mw8Var3 = (mw8) obj8;
                Object objO5 = um5Var.O();
                Object obj9 = objO5;
                if (objO5 == rs7Var) {
                    mw8 mw8Var4 = (mw8) ludoResultViewDialog.d.getValue();
                    um5Var.k0(mw8Var4);
                    obj9 = mw8Var4;
                }
                final mw8 mw8Var5 = (mw8) obj9;
                Object objO6 = um5Var.O();
                Object obj10 = objO6;
                if (objO6 == rs7Var) {
                    hm9 hm9Var = ludoResultViewDialog.e;
                    if (hm9Var == null) {
                        Intrinsics.h("showPlayAgainState");
                        throw null;
                    }
                    um5Var.k0(hm9Var);
                    obj10 = hm9Var;
                }
                mw8 mw8Var6 = (mw8) obj10;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Object objO7 = um5Var.O();
                Object obj11 = objO7;
                if (objO7 == rs7Var) {
                    hm9 hm9VarE4 = qi2.E(Boolean.FALSE);
                    um5Var.k0(hm9VarE4);
                    obj11 = hm9VarE4;
                }
                objectRef.element = (mw8) obj11;
                el8 el8VarE = bzb.e(bl8.a, 1.0f);
                p68 p68VarC = ka1.c(kd6.c, false);
                int iHashCode = Long.hashCode(um5Var.T);
                oq9 oq9VarL = um5Var.l();
                el8 el8VarA = rja.A(um5Var, el8VarE);
                uc2.r0.getClass();
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(d67.T);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, p68VarC, e08.i);
                ep.P(um5Var, oq9VarL, e08.h);
                ep.P(um5Var, Integer.valueOf(iHashCode), e08.j);
                ep.N(um5Var);
                ep.P(um5Var, el8VarA, e08.g);
                if (((Boolean) mw8Var.getValue()).booleanValue()) {
                    um5Var.a0(583485557);
                    String strZ6 = ludoResultViewDialog.Z6();
                    boolean zBooleanValue = ((Boolean) mw8Var5.getValue()).booleanValue();
                    long jA7 = ludoResultViewDialog.a7();
                    int iCurrentTimeMillis = (int) ((ludoResultViewDialog.i - System.currentTimeMillis()) / 1000);
                    boolean zBooleanValue2 = ((Boolean) ta7Var.getValue()).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) mw8Var6.getValue()).booleanValue();
                    np2Var = np2Var2;
                    i iVar = new i(np2Var, ludoResultViewDialog, objectRef, mw8Var3, mw8Var2);
                    boolean zH = um5Var.h(ludoResultViewDialog);
                    Object objO8 = um5Var.O();
                    if (zH || objO8 == rs7Var) {
                        z = true;
                        rz7 rz7Var = new rz7(ludoResultViewDialog, true ? 1 : 0);
                        um5Var.k0(rz7Var);
                        obj2 = rz7Var;
                    } else {
                        z = true;
                        obj2 = objO8;
                    }
                    j.a(strZ6, zBooleanValue, jA7, iCurrentTimeMillis, userList, zBooleanValue2, zBooleanValue3, iVar, (Function0) obj2, um5Var, 0);
                    um5Var = um5Var;
                    um5Var.p(false);
                } else {
                    um5Var.a0(583187027);
                    long jA8 = ludoResultViewDialog.a7();
                    Object objO9 = um5Var.O();
                    if (objO9 == rs7Var) {
                        obj5 = objO9;
                        lz7 lz7Var = new lz7(mw8Var, 5);
                        um5Var.k0(lz7Var);
                        obj5 = lz7Var;
                    }
                    obj5 = objO9;
                    j.c(jA8, userList, (Function0) obj5, um5Var, 384);
                    um5Var.p(false);
                    np2Var = np2Var2;
                    z = true;
                }
                um5Var.p(z);
                int i4 = 14;
                if (((Boolean) mw8Var3.getValue()).booleanValue()) {
                    um5Var.a0(-1806183001);
                    Object objO10 = um5Var.O();
                    if (objO10 == rs7Var) {
                        obj4 = objO10;
                        iy7 iy7Var = new iy7(i4);
                        um5Var.k0(iy7Var);
                        obj4 = iy7Var;
                    }
                    obj4 = objO10;
                    z2 = false;
                    a10.h(6, 0, um5Var, (Function0) obj4);
                    um5Var.p(false);
                } else {
                    z2 = false;
                    um5Var.a0(-1806108043);
                    um5Var.p(false);
                }
                if (((Boolean) ((mw8) objectRef.element).getValue()).booleanValue()) {
                    um5Var.a0(-1805954872);
                    Object objO11 = um5Var.O();
                    if (objO11 == rs7Var) {
                        obj3 = objO11;
                        hm9 hm9VarE5 = qi2.E(Boolean.FALSE);
                        um5Var.k0(hm9VarE5);
                        obj3 = hm9VarE5;
                    }
                    obj3 = objO11;
                    final mw8 mw8Var7 = (mw8) obj3;
                    hz7 hz7Var = new hz7(objectRef, 1);
                    boolean z3 = z2;
                    final np2 np2Var3 = np2Var;
                    Function0 function0 = new Function0() { // from class: com.wooya.mobile.ui.sud.ludo.dialog.h
                        public final Object invoke() {
                            CoroutineScopeExtKt.launchIo$default(np2Var3, (dp2) null, new LudoResultViewDialog$GetComposeContent$4$1(objectRef, ludoResultViewDialog, mw8Var7, mw8Var3, mw8Var2, mw8Var5, null), 1, (Object) null);
                            return Unit.a;
                        }
                    };
                    ludoResultViewDialog = ludoResultViewDialog;
                    a10.f(hz7Var, function0, t23.A(-672866165, new mb(i4, ludoResultViewDialog, mw8Var7), um5Var), um5Var, 384);
                    um5Var.p(z3);
                    r11 = z3;
                } else {
                    boolean z4 = z2;
                    um5Var.a0(-1802559659);
                    um5Var.p(z4);
                    r11 = z4;
                }
            }
            wgaVarT.d = function2;
        }
        r11 = 0;
        um5Var.U();
        wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            function2 = new Function2(ludoResultViewDialog, i, r11) { // from class: sz7
                public final /* synthetic */ int a;
                public final /* synthetic */ LudoResultViewDialog b;

                {
                    this.a = r11;
                    this.b = ludoResultViewDialog;
                }

                public final Object invoke(Object obj12, Object obj13) {
                    int i5 = this.a;
                    LudoResultViewDialog ludoResultViewDialog2 = this.b;
                    kd2 kd2Var2 = (kd2) obj12;
                    ((Integer) obj13).getClass();
                    switch (i5) {
                        case 0:
                            ludoResultViewDialog2.S6(kd2Var2, hda.X(1));
                            break;
                        default:
                            ludoResultViewDialog2.S6(kd2Var2, hda.X(1));
                            break;
                    }
                    return Unit.a;
                }
            };
            wgaVarT.d = function2;
        }
    }

    public final SudGameInfoBean Y6() {
        return (SudGameInfoBean) this.c.getValue();
    }

    public final String Z6() {
        return (String) this.g.getValue();
    }

    public final long a7() {
        return ((Number) this.j.getValue()).longValue();
    }

    public final long b7() {
        return ((Number) this.f.getValue()).longValue();
    }

    public final void c7() {
        String strZ6 = Z6();
        long jB7 = b7();
        Bundle bundleD = pze.d(this.i, "endTime");
        bundleD.putLong("roomId", jB7);
        bundleD.putString("gameMark", strZ6);
        LudoPlayAgainWaitViewDialog ludoPlayAgainWaitViewDialog = new LudoPlayAgainWaitViewDialog();
        ludoPlayAgainWaitViewDialog.setArguments(bundleD);
        ludoPlayAgainWaitViewDialog.show(getParentFragmentManager(), "LudoPlayAgainWaitViewDialog");
    }

    @Override // com.wooya.mobile.ui.sud.ludo.dialog.LudoBaseCenterDialog
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        SudGameInfoBean sudGameInfoBeanY6 = Y6();
        this.i = jCurrentTimeMillis + ((long) ((sudGameInfoBeanY6 != null ? sudGameInfoBeanY6.getSurplusSecond() : 13) * 1000));
        this.e = qi2.E(Boolean.TRUE);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        SudGameResultBean sudGameResultBean = (SudGameResultBean) this.b.getValue();
        List<SudUserInfoBean> userList = sudGameResultBean != null ? sudGameResultBean.getUserList() : null;
        if (userList == null || userList.isEmpty()) {
            W6();
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jB7 = b7();
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new LudoResultViewDialog$onViewCreated$$inlined$observeRoomEvent$1(jB7, null, this), 1, (Object) null);
    }
}