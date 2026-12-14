package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.a82;
import defpackage.cs2;
import defpackage.ds2;
import defpackage.gt;
import defpackage.q50;
import defpackage.yr2;
import defpackage.zz5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: CpSpaceHelpDialog, CpSpaceHelpTab, cpSpaceHelpTab, cpSpaceHelpTab2, cpSpaceHelpTab3
 * Key Role Branches:
 *   - L46 [VIP / CP / Paid]: if (Intrinsics.b(cpSpaceHelpTab2.name(), string)) {
 *   - L51 [VIP / CP / Paid]: if (cpSpaceHelpTab == null) {
 *   - L76 [VIP / CP / Paid]: if (((CpSpaceHelpTab) mw8Var2.getValue()) == CpSpaceHelpTab.CP) {
 */

public final class CpSpaceHelpDialog extends BaseComposeDialogFragment {
    public CpSpaceHelpDialog(CpSpaceHelpTab cpSpaceHelpTab, boolean z) {
        cpSpaceHelpTab.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("ARG_INITIAL_TAB", cpSpaceHelpTab.name());
        bundle.putBoolean("ARG_SHOW_TAB", z);
        setArguments(bundle);
    }

    public final void S6(kd2 kd2Var, int i) {
        zz5 zz5Var;
        androidx.compose.ui.graphics.painter.a aVarE0;
        mw8 mw8Var;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1610790516);
        int i2 = i | (um5Var.f(this) ? 4 : 2);
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (objO == obj) {
                ds2 ds2Var = CpSpaceHelpTab.Companion;
                Bundle arguments = getArguments();
                CpSpaceHelpTab cpSpaceHelpTab = null;
                String string = arguments != null ? arguments.getString("ARG_INITIAL_TAB") : null;
                ds2Var.getClass();
                for (CpSpaceHelpTab cpSpaceHelpTab2 : CpSpaceHelpTab.values()) {
                    if (Intrinsics.b(cpSpaceHelpTab2.name(), string)) { // [ROLE: VIP / CP / Paid]
                        cpSpaceHelpTab = cpSpaceHelpTab2;
                        break;
                    }
                }
                if (cpSpaceHelpTab == null) { // [ROLE: VIP / CP / Paid]
                    cpSpaceHelpTab = CpSpaceHelpTab.CP;
                }
                objO = qi2.E(cpSpaceHelpTab);
                um5Var.k0(objO);
            }
            mw8 mw8Var2 = (mw8) objO;
            Bundle arguments2 = getArguments();
            boolean z = arguments2 != null ? arguments2.getBoolean("ARG_SHOW_TAB", true) : true;
            int i3 = cs2.a[((CpSpaceHelpTab) mw8Var2.getValue()).ordinal()];
            if (i3 == 1) {
                zz5Var = new zz5(rs7.l(y42.h(new k52[]{new k52(n10.d(4294966013L)), new k52(n10.d(4294765812L)), new k52(n10.d(4294501610L))})), n10.d(4286449260L), n10.d(4294865902L), n10.d(4294833658L), R.mipmap.icon_cp_space_help_cp_selected_tab, R.mipmap.icon_cp_space_help_cp_close, n10.d(4288617872L), n10.d(4294865902L));
            } else {
                if (i3 != 2) {
                    bl2.c();
                    return;
                }
                zz5Var = new zz5(rs7.l(y42.h(new k52[]{new k52(n10.d(4294573311L)), new k52(n10.d(4293982207L)), new k52(n10.d(4293325567L))})), n10.d(4279174782L), n10.d(4278880511L), n10.d(4294309885L), R.mipmap.icon_cp_space_help_other_selected_tab, R.mipmap.icon_cp_space_help_other_close, n10.d(4280100767L), n10.d(4287732214L));
            }
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f);
            bl8 bl8Var = bl8.a;
            el8 el8VarM = bzb.m(n10.b0(bl8Var, fN0, 0.0f, 2), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 316) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 524) / 375.0f));
            if (((CpSpaceHelpTab) mw8Var2.getValue()) == CpSpaceHelpTab.CP) { // [ROLE: VIP / CP / Paid]
                um5Var.a0(1781472873);
                aVarE0 = n10.e0(R.mipmap.ic_relation_help_dialog_bg1, um5Var, 0);
                um5Var.p(false);
            } else {
                um5Var.a0(1781475447);
                aVarE0 = n10.e0(R.mipmap.ic_relation_help_dialog_bg2, um5Var, 0);
                um5Var.p(false);
            }
            el8 el8VarB = d60.B(el8VarM, aVarE0, km2.g, 0.0f, (m52) null, 54);
            p68 p68VarC = ka1.c(kd6.d, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarB);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z2 = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z2) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var, p68VarC, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            boolean z3 = z;
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            el8 el8VarE = bzb.e(n10.b0(n10.d0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 33) / 375.0f), 0.0f, 0.0f, 13), 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f), 7), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 2), 1.0f);
            m11 m11Var = kd6.p;
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarE);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            boolean z4 = (i2 & 14) == 4;
            Object objO2 = um5Var.O();
            if (z4 || objO2 == obj) {
                objO2 = new CpSpaceHelpDialog$GetComposeContent$1$1$1$1(this);
                um5Var.k0(objO2);
            }
            q50.b(zz5Var.b, zz5Var.f, (kw6) objO2, um5Var, 0);
            if (z3) {
                um5Var.a0(555379878);
                j6f.d(um5Var, bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f)));
                CpSpaceHelpTab cpSpaceHelpTab3 = (CpSpaceHelpTab) mw8Var2.getValue();
                Object objO3 = um5Var.O();
                if (objO3 == obj) {
                    mw8Var = mw8Var2;
                    objO3 = new gt(mw8Var, 4);
                    um5Var.k0(objO3);
                } else {
                    mw8Var = mw8Var2;
                }
                q50.e(cpSpaceHelpTab3, zz5Var, (Function1) objO3, um5Var, 384);
                um5Var.p(false);
            } else {
                mw8Var = mw8Var2;
                um5Var.a0(555660490);
                um5Var.p(false);
            }
            el8 el8VarB0 = n10.b0(a10.T0(bzb.e(bl8Var, 1.0f), a10.O0(um5Var), true), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 1);
            k62 k62VarA2 = i62.a(s30Var, m11Var, um5Var, 48);
            mw8 mw8Var3 = mw8Var;
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarB0);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA2, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            j6f.d(um5Var, bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f)));
            int i4 = yr2.a[((CpSpaceHelpTab) mw8Var3.getValue()).ordinal()];
            if (i4 == 1) {
                um5Var.a0(-450021922);
                q50.a(zz5Var, um5Var, 0);
                um5Var.p(false);
                Unit unit = Unit.a;
            } else if (i4 != 2) {
                um5Var.a0(-450023866);
                um5Var.p(false);
                bl2.c();
                return;
            } else {
                um5Var.a0(-450019455);
                q50.f(zz5Var, um5Var, 0);
                um5Var.p(false);
                Unit unit2 = Unit.a;
            }
            z8.x(um5Var, true, true, true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new a82(this, i, 5);
        }
    }

    public final int T6() {
        return 17;
    }

    public CpSpaceHelpDialog() {
        this((CpSpaceHelpTab) null, 3);
    }

    public /* synthetic */ CpSpaceHelpDialog(CpSpaceHelpTab cpSpaceHelpTab, int i) {
        this((i & 1) != 0 ? CpSpaceHelpTab.CP : cpSpaceHelpTab, true);
    }
}