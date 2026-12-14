package com.wooya.mobile.room.gift.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.a82;
import defpackage.gs7;
import defpackage.mq2;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;

public final class CpGiftHelpDialog extends BaseComposeDialogFragment {
    public final ta7 b = a.b(new mq2(0));

    public final void S6(kd2 kd2Var, int i) {
        CpGiftHelpDialog cpGiftHelpDialog;
        um5 um5Var;
        String giftName;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(671059878);
        int i2 = i | (um5Var2.f(this) ? 4 : 2);
        if (um5Var2.R(i2 & 1, (i2 & 3) != 2)) {
            bl8 bl8Var = bl8.a;
            el8 el8VarQ = bzb.q(bl8Var, 3);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 344) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarD0 = n10.d0(el8VarQ, 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0(f), 7);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            el8 el8VarA = rja.A(um5Var2, el8VarD0);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean z = um5Var2.S;
            kw3 kw3Var = d67.T;
            if (z) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var2, p68VarC, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var2, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var2, numValueOf, q62Var3);
            ep.N(um5Var2);
            q62 q62Var4 = e08.g;
            ep.P(um5Var2, el8VarA, q62Var4);
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 298) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 368) / 375.0f));
            p68 p68VarC2 = ka1.c(kd6.d, false);
            int iHashCode2 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL2 = um5Var2.l();
            el8 el8VarA2 = rja.A(um5Var2, el8VarM);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC2, q62Var);
            ep.P(um5Var2, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA2, q62Var4);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_cp_gift_tip, um5Var2, 0);
            ux4 ux4Var = bzb.c;
            ic4 ic4Var = km2.g;
            n10.f(aVarE0, (String) null, ux4Var, (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 25016, 104);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var2, 48);
            int iHashCode3 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL3 = um5Var2.l();
            el8 el8VarA3 = rja.A(um5Var2, bl8Var);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, k62VarA, q62Var);
            ep.P(um5Var2, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA3, q62Var4);
            and.b(AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_cp_gift_tip2), (String) null, bzb.m(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 80) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 272) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 170) / 375.0f)), ic4Var, (r52) null, um5Var2, 1572912, 1976);
            GiftInfo giftInfo = (GiftInfo) this.b.getValue();
            if (giftInfo == null || (giftName = giftInfo.getGiftName()) == null) {
                giftName = UiStateKt.toastDefault;
            }
            c6d.a(rja.G(R.string.cp_gift_tip, new Object[]{giftName}, um5Var2), n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 2), n10.d(4293880557L), (rk0) null, 0L, (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262136);
            um5Var2.p(true);
            el8 el8VarD = gs7.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f, n10.b0(bzb.o(bzb.g(wa1.a.a(n10.d0(bl8Var, 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 7), kd6.j), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f)), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 167) / 375.0f), 0.0f, 2), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2), rs7.l(y42.h(new k52[]{new k52(n10.b(-879105)), new k52(n10.b(-6990081))})), 4);
            boolean z2 = (i2 & 14) == 4;
            Object objO = um5Var2.O();
            if (z2 || objO == id2.a) {
                objO = new p81(this, 18);
                um5Var2.k0(objO);
            }
            el8 el8VarM2 = ml2.m(el8VarD, false, (String) null, (Function0) objO, 15);
            p68 p68VarC3 = ka1.c(kd6.g, false);
            int iHashCode4 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL4 = um5Var2.l();
            el8 el8VarA4 = rja.A(um5Var2, el8VarM2);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC3, q62Var);
            ep.P(um5Var2, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA4, q62Var4);
            cpGiftHelpDialog = this;
            c6d.a(rja.H(um5Var2, R.string.i_know), (el8) null, k52.c, (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
            um5Var = um5Var2;
            z8.x(um5Var, true, true, true);
        } else {
            cpGiftHelpDialog = this;
            um5Var = um5Var2;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new a82(cpGiftHelpDialog, i, 3);
        }
    }

    public final int T6() {
        return 80;
    }
}