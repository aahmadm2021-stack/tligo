package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.a82;
import defpackage.d24;
import defpackage.lzb;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class FamilyCardHelpDialog extends BaseComposeDialogFragment {
    public final void S6(kd2 kd2Var, int i) {
        Function0 function0;
        FamilyCardHelpDialog familyCardHelpDialog = this;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1057680723);
        int i2 = i | (um5Var.f(familyCardHelpDialog) ? 4 : 2);
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            bl8 bl8Var = bl8.a;
            el8 el8VarQ = bzb.q(bl8Var, 3);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 352) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarG = bzb.g(el8VarQ, ((ee3) um5Var.j(d84Var2)).n0(f));
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarG);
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
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            lzb.d(R.mipmap.ic_family_help_dialog_bg, wa1.a.b(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 38) / 375.0f), 0.0f, 2)), 0.2f, 0.2f, 0, 0, 0, 0, false, um5Var, 1797168);
            el8 el8VarB0 = n10.b0(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 38) / 375.0f), 0.0f, 2).v(bzb.c), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 2);
            m11 m11Var = kd6.p;
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarB0);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function1);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            el8 el8VarP = bzb.p(bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 0.0f, 13), 1.0f), 3);
            o4b o4bVarA = n4b.a(y00.d, kd6.m, um5Var, 54);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarP);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function1);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            el8 el8VarF = wt6.f(um5Var, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f)));
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_family_card_help_title1, um5Var, 0);
            ic4 ic4Var = km2.g;
            n10.f(aVarE0, (String) null, el8VarF, (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            c6d.a(rja.H(um5Var, R.string.family_level_help), wt6.g(bzb.o(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 5) / 375.0f), 0.0f, 2), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 166) / 375.0f), 1)), n10.d(4292788383L), (rk0) null, n43.B(um5Var, 16), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 1, 0, new c7d(rs7.l(y42.h(new k52[]{new k52(n10.d(4294899846L)), new k52(n10.d(4294952256L))})), 0L, g95.h, (h85) null, (s5d) null, new lpb(n10.b(-2130706433), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L), 3.0f), 0L, (mx9) null, 33538038), um5Var, 384, 24576, 113640);
            n10.f(n10.e0(R.mipmap.ic_family_card_help_title2, um5Var, 0), (String) null, wt6.f(um5Var, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f))), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            um5Var.p(true);
            el8 el8VarT0 = a10.T0(z8.d(1.0f, true, bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), 1.0f)), a10.O0(um5Var), true);
            k62 k62VarA2 = i62.a(s30Var, kd6.o, um5Var, 0);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarT0);
            um5Var.e0();
            if (um5Var.S) {
                function0 = function1;
                um5Var.k(function0);
            } else {
                function0 = function1;
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA2, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA4, q62Var4);
            Function0 function2 = function0;
            c6d.a(rja.H(um5Var, R.string.family_level_help1), bl8Var, n10.d(4292788383L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 432, 0, 261096);
            el8 el8VarG2 = bzb.g(bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 101) / 375.0f));
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            String resourceOnlinePathById = appGlobalVariable.getResourceOnlinePathById(R.string.ic_family_card_help1);
            mz5 mz5Var = km2.d;
            and.b(resourceOnlinePathById, UiStateKt.toastDefault, el8VarG2, mz5Var, (r52) null, um5Var, 1572912, 1976);
            c6d.a(rja.H(um5Var, R.string.family_level_help2), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4292788383L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
            and.b(appGlobalVariable.getResourceOnlinePathById(R.string.ic_family_card_help2), UiStateKt.toastDefault, bzb.g(bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 246) / 375.0f)), mz5Var, (r52) null, um5Var, 1572912, 1976);
            um5Var.p(true);
            el8 el8VarB = d60.B(bzb.m(n10.b0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 1), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 146) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 42) / 375.0f)), n10.e0(R.mipmap.ic_family_task_bt_bg, um5Var, 0), ic4Var, 0.0f, (m52) null, 54);
            boolean z2 = (i2 & 14) == 4;
            Object objO = um5Var.O();
            if (z2 || objO == id2.a) {
                objO = new d24(this, 17);
                um5Var.k0(objO);
            }
            el8 el8VarM = ml2.m(el8VarB, false, (String) null, (Function0) objO, 15);
            p68 p68VarC2 = ka1.c(kd6.d, false);
            int iHashCode5 = Long.hashCode(um5Var.T);
            oq9 oq9VarL5 = um5Var.l();
            el8 el8VarA5 = rja.A(um5Var, el8VarM);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function2);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC2, q62Var);
            ep.P(um5Var, oq9VarL5, q62Var2);
            z8.v(iHashCode5, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA5, q62Var4);
            familyCardHelpDialog = this;
            c6d.a(rja.H(um5Var, R.string.ok), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 0.0f, 13), k52.c, (rk0) null, n43.B(um5Var, 12), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
            um5Var = um5Var;
            z8.x(um5Var, true, true, true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new a82(familyCardHelpDialog, i, 27);
        }
    }
}