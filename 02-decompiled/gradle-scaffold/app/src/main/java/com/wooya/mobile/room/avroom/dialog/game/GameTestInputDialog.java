package com.wooya.mobile.room.avroom.dialog.game;

import com.wooya.mobile.R;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.material3.g;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.d24;
import defpackage.gt;
import defpackage.kr0;
import defpackage.lzb;
import defpackage.om5;
import defpackage.wx0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class GameTestInputDialog extends BaseComposeDialogFragment {
    public wx0 b;

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(2060160890);
        int i2 = (um5Var.h(this) ? 4 : 2) | i;
        int i3 = 0;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            X6(um5Var, i2 & 14);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new om5(this, i, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x083d  */
    public final void X6(kd2 kd2Var, int i) {
        GameTestInputDialog gameTestInputDialog;
        int i2;
        Function0 function0;
        mw8 mw8Var;
        Function0 function1;
        mw8 mw8Var2;
        Object obj;
        boolean zH;
        Object objO;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-2002221027);
        int i3 = i | (um5Var.h(this) ? 4 : 2);
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            Object objO2 = um5Var.O();
            Object obj2 = id2.a;
            if (objO2 == obj2) {
                objO2 = qi2.E(DemoCache.getGameTestUrl());
                um5Var.k0(objO2);
            }
            mw8 mw8Var3 = (mw8) objO2;
            Object objO3 = um5Var.O();
            if (objO3 == obj2) {
                objO3 = qi2.E(TextUtils.isEmpty(DemoCache.getGameTestRatio()) ? "1:1" : DemoCache.getGameTestRatio());
                um5Var.k0(objO3);
            }
            mw8 mw8Var4 = (mw8) objO3;
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f);
            float fN1 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f);
            bl8 bl8Var = bl8.a;
            el8 el8VarD = t52.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.p(bzb.e(n10.d0(bl8Var, fN0, 0.0f, fN1, 0.0f, 10), 1.0f), 3), k52.c);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarD);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z = um5Var.S;
            Function0 function2 = d67.T;
            if (z) {
                um5Var.k(function2);
            } else {
                um5Var.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var, p68VarC, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            el8 el8VarP = bzb.p(bzb.e(bl8Var, 1.0f), 3);
            k62 k62VarA = i62.a(y00.c, kd6.o, um5Var, 0);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarP);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function2);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            c6d.a("游戏测试", wt6.g(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 8)), n10.d(4278222335L), (rk0) null, n43.B(um5Var, 28), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 390, 0, 262120);
            ka1.a(n10.Z(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f)), um5Var, 0);
            el8 el8VarE = bzb.e(bzb.p(n10.d0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 12), 3), 1.0f);
            n11 n11Var = kd6.m;
            t30 t30Var = y00.a;
            o4b o4bVarA = n4b.a(t30Var, n11Var, um5Var, 48);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarE);
            um5Var.e0();
            if (um5Var.S) {
                function0 = function2;
                um5Var.k(function0);
            } else {
                function0 = function2;
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            Function0 function3 = function0;
            c6d.a("链接:", (el8) null, n10.d(4281545523L), (rk0) null, n43.B(um5Var, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 390, 0, 262122);
            el8 el8VarP2 = bzb.p(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14), 3);
            long j = k52.f;
            y3d y3dVarC = g.c(j, j, 0L, n10.d(4294931026L), j, j, 0L, um5Var, 2147477199);
            String str = (String) mw8Var3.getValue();
            str.getClass();
            c7d c7dVar = new c7d(n10.d(4281545523L), n43.B(um5Var, 16), (g95) null, 0L, 0L, (lpb) null, 0, 0L, (mx9) null, (ri7) null, 16777212);
            Object objO4 = um5Var.O();
            if (objO4 == obj2) {
                mw8Var = mw8Var3;
                objO4 = new gt(mw8Var, 10);
                um5Var.k0(objO4);
            } else {
                mw8Var = mw8Var3;
            }
            mw8 mw8Var5 = mw8Var;
            lzb.g(str, (Function1) objO4, el8VarP2, false, c7dVar, null, null, null, true, 0, null, zk6.b, null, null, y3dVarC, null, um5Var, 48, 24624, 374744);
            um5Var.p(true);
            el8 el8VarE2 = bzb.e(bzb.p(n10.d0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 12), 3), 1.0f);
            o4b o4bVarA2 = n4b.a(t30Var, n11Var, um5Var, 48);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarE2);
            um5Var.e0();
            if (um5Var.S) {
                function1 = function3;
                um5Var.k(function1);
            } else {
                function1 = function3;
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA2, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA4, q62Var4);
            Function0 function4 = function1;
            c6d.a("游戏显示宽高比例:", (el8) null, n10.d(4281545523L), (rk0) null, n43.B(um5Var, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 390, 0, 262122);
            el8 el8VarP3 = bzb.p(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14), 3);
            String str2 = (String) mw8Var4.getValue();
            str2.getClass();
            y3d y3dVarC2 = g.c(j, j, 0L, n10.d(4294931026L), j, j, 0L, um5Var, 2147477199);
            c7d c7dVar2 = new c7d(n10.d(4281545523L), n43.B(um5Var, 16), (g95) null, 0L, 0L, (lpb) null, 0, 0L, (mx9) null, (ri7) null, 16777212);
            Object objO5 = um5Var.O();
            if (objO5 == obj2) {
                mw8Var2 = mw8Var4;
                objO5 = new gt(mw8Var2, 11);
                um5Var.k0(objO5);
            } else {
                mw8Var2 = mw8Var4;
            }
            mw8 mw8Var6 = mw8Var2;
            lzb.g(str2, (Function1) objO5, el8VarP3, false, c7dVar2, null, null, null, true, 1, null, zk6.c, null, null, y3dVarC2, null, um5Var, 48, 25008, 370648);
            um5Var.p(true);
            o4b o4bVarA3 = n4b.a(t30Var, kd6.l, um5Var, 0);
            int iHashCode5 = Long.hashCode(um5Var.T);
            oq9 oq9VarL5 = um5Var.l();
            el8 el8VarA5 = rja.A(um5Var, bl8Var);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function4);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA3, q62Var);
            ep.P(um5Var, oq9VarL5, q62Var2);
            z8.v(iHashCode5, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA5, q62Var4);
            ka1.a(p4b.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0(((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels / 375.0f)), 1.0f), um5Var, 0);
            el8 el8VarV = n10.c0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f)).v(new l2e(n11Var));
            boolean zH2 = um5Var.h(this);
            Object objO6 = um5Var.O();
            if (zH2) {
                obj = obj2;
            } else {
                obj = obj2;
                if (objO6 == obj) {
                }
                Object obj3 = obj;
                c6d.a(rja.H(um5Var, R.string.cancel), ml2.m(el8VarV, false, (String) null, (Function0) objO6, 15), n10.d(4288256409L), (rk0) null, n43.B(um5Var, 24), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
                el8 el8VarV2 = n10.c0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f)).v(new l2e(n11Var));
                gameTestInputDialog = this;
                zH = um5Var.h(gameTestInputDialog);
                objO = um5Var.O();
                if (zH || objO == obj3) {
                    objO = new kr0(gameTestInputDialog, 8, mw8Var5, mw8Var6);
                    um5Var.k0(objO);
                }
                c6d.a(rja.H(um5Var, R.string.confirm), ml2.m(el8VarV2, false, (String) null, (Function0) objO, 15), n10.d(4278222335L), (rk0) null, n43.B(um5Var, 24), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
                um5Var = um5Var;
                i2 = 1;
                z8.x(um5Var, true, true, true);
            }
            objO6 = new d24(this, 29);
            um5Var.k0(objO6);
            Object obj4 = obj;
            c6d.a(rja.H(um5Var, R.string.cancel), ml2.m(el8VarV, false, (String) null, (Function0) objO6, 15), n10.d(4288256409L), (rk0) null, n43.B(um5Var, 24), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            el8 el8VarV3 = n10.c0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f)).v(new l2e(n11Var));
            gameTestInputDialog = this;
            zH = um5Var.h(gameTestInputDialog);
            objO = um5Var.O();
            if (zH) {
                objO = new kr0(gameTestInputDialog, 8, mw8Var5, mw8Var6);
                um5Var.k0(objO);
            } else {
                objO = new kr0(gameTestInputDialog, 8, mw8Var5, mw8Var6);
                um5Var.k0(objO);
            }
            c6d.a(rja.H(um5Var, R.string.confirm), ml2.m(el8VarV3, false, (String) null, (Function0) objO, 15), n10.d(4278222335L), (rk0) null, n43.B(um5Var, 24), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            um5Var = um5Var;
            i2 = 1;
            z8.x(um5Var, true, true, true);
        } else {
            gameTestInputDialog = this;
            i2 = 1;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new om5(gameTestInputDialog, i, i2);
        }
    }

    public final void onDestroyView() {
        this.b = null;
        super.onDestroyView();
    }
}