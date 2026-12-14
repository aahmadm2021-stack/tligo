package com.wooya.mobile.ui.celebritygift.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.bl;
import defpackage.fv1;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: celebritygift, CelebrityGiftHelpdialog, celebrityGiftHelpdialog, celebrityGiftHelpdialog2
 */

public final class CelebrityGiftHelpdialog extends BaseComposeDialogFragment {
    public final ta7 b = a.b(new fv1(this, 0));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v32 */
    public final void S6(kd2 kd2Var, int i) {
        ta7 ta7Var;
        float f;
        Function2 function2;
        int i2;
        el8 el8Var;
        Function2 function3;
        Function0 function0;
        ?? r8;
        int i3;
        el8 el8VarR;
        CelebrityGiftHelpdialog celebrityGiftHelpdialog;
        CelebrityGiftHelpdialog celebrityGiftHelpdialog2 = this;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1230660814);
        int i4 = i | (um5Var.f(celebrityGiftHelpdialog2) ? 4 : 2);
        if (um5Var.R(i4 & 1, (i4 & 3) != 2)) {
            d84 d84Var = fp.b;
            float f2 = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f2);
            el8 el8Var2 = bl8.a;
            el8 el8VarG = bzb.g(n10.b0(el8Var2, fN0, 0.0f, 2), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 450) / 375.0f));
            long j = k52.c;
            el8 el8VarG2 = bzb.g(bzb.e(t52.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, el8VarG, j), 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 150) / 375.0f));
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarG2);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z = um5Var.S;
            Function0 function1 = d67.T;
            if (z) {
                um5Var.k(function1);
            } else {
                um5Var.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var, p68VarC, q62Var);
            Function2 function4 = e08.h;
            ep.P(um5Var, oq9VarL, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var2 = e08.j;
            ep.P(um5Var, numValueOf, q62Var2);
            ep.N(um5Var);
            Function2 function5 = e08.g;
            ep.P(um5Var, el8VarA, function5);
            ta7 ta7Var2 = celebrityGiftHelpdialog2.b;
            boolean zBooleanValue = ((Boolean) ta7Var2.getValue()).booleanValue();
            ic4 ic4Var = km2.g;
            if (zBooleanValue) {
                um5Var.a0(-1174162760);
                el8 el8VarG3 = bzb.g(bzb.e(el8Var2, 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_EYEOUTERCORNER) / 375.0f));
                ta7Var = ta7Var2;
                function2 = function5;
                el8Var = el8Var2;
                function3 = function4;
                f = 1.0f;
                and.b(AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_cb_gift_help_bg), (String) null, el8VarG3, ic4Var, (r52) null, um5Var, 1572912, 1976);
                i2 = 0;
                um5Var.p(false);
            } else {
                ta7Var = ta7Var2;
                f = 1.0f;
                function2 = function5;
                i2 = 0;
                el8Var = el8Var2;
                function3 = function4;
                um5Var.a0(-1173777926);
                um5Var.p(false);
            }
            el8 el8VarB = bzb.b(bzb.e(el8Var, f), f);
            s30 s30Var = y00.c;
            m11 m11Var = kd6.o;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var, i2);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarB);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function1);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, function3);
            z8.v(iHashCode2, um5Var, q62Var2, um5Var);
            ep.P(um5Var, el8VarA2, function2);
            String strH = rja.H(um5Var, R.string.cb_gift_rule1);
            long jB = n43.B(um5Var, 20);
            el8 el8VarE = bzb.e(el8Var, f);
            m11 m11Var2 = kd6.p;
            Function2 function6 = function3;
            el8 el8Var3 = el8Var;
            Function2 function7 = function2;
            c6d.a(strH, n10.d0(t52.b(m11Var2, el8VarE), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13), n10.d(4281545523L), (rk0) null, jB, (c95) null, g95.h, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 1573248, 0, 130984);
            el8 el8VarT = t23.t(bzb.b(bzb.e(n10.b0(n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 43) / 375.0f), 5), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 2), 1.0f), 1.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (ppb) null, false, 0L, 0L, 1, 983039);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (objO == obj) {
                objO = new ih0(29);
                um5Var.k0(objO);
            }
            el8 el8VarT0 = a10.T0(zk6.B(el8VarT, (Function1) objO), a10.O0(um5Var), true);
            k62 k62VarA2 = i62.a(s30Var, m11Var, um5Var, 0);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarT0);
            um5Var.e0();
            if (um5Var.S) {
                function0 = function1;
                um5Var.k(function0);
            } else {
                function0 = function1;
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA2, q62Var);
            ep.P(um5Var, oq9VarL3, function6);
            z8.v(iHashCode3, um5Var, q62Var2, um5Var);
            ep.P(um5Var, el8VarA3, function7);
            Function0 function8 = function0;
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule2), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule3), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), n10.d(4289967027L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule4), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule5), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), n10.d(4289967027L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule6), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), n10.d(4289967027L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule7), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            el8 el8VarB2 = t52.b(m11Var2, bzb.g(bzb.e(n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 60) / 375.0f)));
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            and.b(appGlobalVariable.getResourceOnlinePathById(R.string.ic_cb_gift_rule1), (String) null, el8VarB2, ic4Var, (r52) null, um5Var, 1572912, 1976);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule8), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), n10.d(4289967027L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            and.b(appGlobalVariable.getResourceOnlinePathById(R.string.ic_cb_gift_rule2), (String) null, t52.b(m11Var2, bzb.g(bzb.e(n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 60) / 375.0f))), ic4Var, (r52) null, um5Var, 1572912, 1976);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule9), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), n10.d(4289967027L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule10), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), n10.d(4289967027L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            and.b(appGlobalVariable.getResourceOnlinePathById(R.string.ic_cb_gift_rule3), (String) null, t52.b(m11Var2, bzb.g(bzb.e(n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 60) / 375.0f))), ic4Var, (r52) null, um5Var, 1572912, 1976);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule11), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), n10.d(4289967027L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule12), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.cb_gift_rule13), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 60) / 375.0f), 5), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            um5Var.p(true);
            um5Var.p(true);
            el8 el8VarN = bzb.n(bzb.g(wa1.a.a(n10.d0(el8Var3, 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 7), kd6.j), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 210) / 375.0f));
            if (((Boolean) ta7Var.getValue()).booleanValue()) {
                um5Var.a0(-1166801903);
                r8 = 0;
                el8VarR = d60.B(el8Var3, n10.e0(R.mipmap.ic_cb_gift_help_bt, um5Var, 0), ic4Var, 0.0f, (m52) null, 54);
                um5Var.p(false);
                i3 = 4;
            } else {
                r8 = 0;
                um5Var.a0(-1166525073);
                i3 = 4;
                el8VarR = n10.r(el8Var3, rs7.b(y42.h(new k52[]{new k52(n10.b(-36270)), new k52(n10.b(-109986))})), i4b.a(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 25) / 375.0f)), 4);
                um5Var.p(false);
            }
            el8 el8VarV = el8VarN.v(el8VarR);
            ?? r12 = (i4 & 14) != i3 ? r8 : 1;
            Object objO2 = um5Var.O();
            if (r12 != 0 || objO2 == obj) {
                celebrityGiftHelpdialog = this;
                objO2 = new fv1(celebrityGiftHelpdialog, 1);
                um5Var.k0(objO2);
            } else {
                celebrityGiftHelpdialog = this;
            }
            el8 el8VarH0 = wt6.h0(el8VarV, (Function0) objO2, um5Var, (int) r8);
            p68 p68VarC2 = ka1.c(kd6.g, (boolean) r8);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarH0);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function8);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC2, q62Var);
            ep.P(um5Var, oq9VarL4, function6);
            z8.v(iHashCode4, um5Var, q62Var2, um5Var);
            ep.P(um5Var, el8VarA4, function7);
            celebrityGiftHelpdialog2 = celebrityGiftHelpdialog;
            c6d.a(rja.H(um5Var, R.string.ok), (el8) null, j, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
            um5Var = um5Var;
            um5Var.p(true);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new bl(celebrityGiftHelpdialog2, i, 28);
        }
    }
}