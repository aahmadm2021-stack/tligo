package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.dz7;
import defpackage.gs7;
import defpackage.qu9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class RelationSpaceHelpDialog extends BaseComposeDialogFragment {
    public final HelpType b;
    public final int c;

        public enum HelpType {
        BIND,
        PROGRESS,
        LEVEL;

        private static final /* synthetic */ ai4 $ENTRIES = kotlin.enums.a.a(values());

        public static ai4 getEntries() {
            return $ENTRIES;
        }
    }

    public RelationSpaceHelpDialog(HelpType helpType, int i) {
        this.b = helpType;
        this.c = i;
    }

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(568686418);
        int i2 = i | (um5Var.f(this) ? 4 : 2);
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            m11 m11Var = kd6.p;
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            bl8 bl8Var = bl8.a;
            el8 el8VarA = rja.A(um5Var, bl8Var);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var, k62VarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarA0 = n10.a0(a10.T0(bzb.i(gs7.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.e(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0(f), 0.0f, 2), 1.0f), rs7.l(y42.h(new k52[]{new k52(n10.d(4294967295L)), new k52(n10.d(4294964474L))})), 4), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 560) / 375.0f), 1), a10.O0(um5Var), true), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f));
            k62 k62VarA2 = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarA0);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA2, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            int i3 = f.a[this.b.ordinal()];
            if (i3 == 1) {
                um5Var.a0(1519839666);
                g.a(this.c, um5Var, 0);
                um5Var.p(false);
                Unit unit = Unit.a;
            } else if (i3 == 2) {
                um5Var.a0(1519842395);
                g.e(um5Var, 0);
                um5Var.p(false);
                Unit unit2 = Unit.a;
            } else if (i3 != 3) {
                um5Var.a0(1519838099);
                um5Var.p(false);
                bl2.c();
                return;
            } else {
                um5Var.a0(1519844312);
                g.d(um5Var, 0);
                um5Var.p(false);
                Unit unit3 = Unit.a;
            }
            um5Var.p(true);
            gs7.q((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f, bl8Var, um5Var);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_dialog_bottom_close, um5Var, 0);
            el8 el8VarL = bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f));
            boolean z2 = (i2 & 14) == 4;
            Object objO = um5Var.O();
            if (z2 || objO == id2.a) {
                objO = new qu9(this, 11);
                um5Var.k0(objO);
            }
            n10.f(aVarE0, (String) null, ml2.m(el8VarL, false, (String) null, (Function0) objO, 15), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(this, i, 15);
        }
    }

    public final int T6() {
        return 17;
    }
}