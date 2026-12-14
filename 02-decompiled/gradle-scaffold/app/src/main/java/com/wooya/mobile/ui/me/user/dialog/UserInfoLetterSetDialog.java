package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import androidx.compose.runtime.j;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.letter.OfficialLetterBean;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import defpackage.da;
import defpackage.dwd;
import defpackage.ebc;
import defpackage.ewd;
import defpackage.g2c;
import defpackage.iw;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class UserInfoLetterSetDialog extends BaseComposeBottomSheetDialogFragment {
    public final ta7 d = kotlin.a.b(new dwd(this, 0));

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1351643234);
        int i2 = (um5Var.h(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, 1849026711);
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            if (zH || objO == id2.a) {
                objO = new g2c(this, 25);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, ewd.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            X6((ewd) dl6.W(hkaVar.b(ewd.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var), um5Var, ((i2 << 3) & 112) | 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 15);
        }
    }

    public final void W6(el8 el8Var, OfficialLetterBean officialLetterBean, kd2 kd2Var, int i) {
        int i2;
        int i3;
        q9a q9aVar;
        el8 el8Var2;
        q9a q9aVar2;
        boolean z;
        int i4;
        q9a q9aVar3;
        officialLetterBean.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(754264015);
        int i5 = i | (um5Var.f(el8Var) ? 4 : 2) | (um5Var.h(officialLetterBean) ? 32 : 16);
        if (um5Var.R(i5 & 1, (i5 & 19) != 18)) {
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8Var);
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
            ep.P(um5Var, k62VarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            el8 el8Var3 = bl8.a;
            el8 el8VarV = wt6.V(e18.g(bzb.e(el8Var3, 1.0f), 1.0f), officialLetterBean.getStatus() == 2);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarV);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            int type = officialLetterBean.getType();
            OfficialLetterBean.Companion companion = OfficialLetterBean.Companion;
            if (type == companion.getTYPE_GH()) {
                i2 = R.mipmap.ic_letter_mini_1_open;
            } else if (type == companion.getTYPE_JD()) {
                i2 = R.mipmap.ic_letter_mini_2_open;
            } else if (type == companion.getTYPE_ZB()) {
                i2 = R.mipmap.ic_letter_mini_3_open;
            } else if (type == companion.getTYPE_WG()) {
                i2 = R.mipmap.ic_letter_mini_4_open;
            } else {
                i2 = type == companion.getTYPE_SR() ? R.mipmap.ic_letter_mini_5_open : R.mipmap.ic_letter_mini_6_open;
            }
            n10.f(n10.e0(i2, um5Var, 0), (String) null, bzb.c, (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 440, 120);
            int year = officialLetterBean.getYear();
            if (year == 0 || year == 1) {
                i3 = R.mipmap.ic_letter_mini_year_num1;
            } else if (year == 2) {
                i3 = R.mipmap.ic_letter_mini_year_num2;
            } else if (year == 3) {
                i3 = R.mipmap.ic_letter_mini_year_num3;
            } else if (year != 4) {
                int type2 = officialLetterBean.getType();
                if (type2 == companion.getTYPE_GH()) {
                    i3 = R.mipmap.ic_letter_mini_year_1;
                } else if (type2 == companion.getTYPE_JD()) {
                    i3 = R.mipmap.ic_letter_mini_year_2;
                } else if (type2 == companion.getTYPE_ZB()) {
                    i3 = R.mipmap.ic_letter_mini_year_3;
                } else if (type2 == companion.getTYPE_WG()) {
                    i3 = R.mipmap.ic_letter_mini_year_4;
                } else {
                    i3 = type2 == companion.getTYPE_SR() ? R.mipmap.ic_letter_mini_year_5 : R.mipmap.ic_letter_mini_year_6;
                }
            } else {
                i3 = R.mipmap.ic_letter_mini_year_num4;
            }
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(i3, um5Var, 0);
            o11 o11Var = kd6.d;
            wa1 wa1Var = wa1.a;
            el8 el8VarA3 = wa1Var.a(el8Var3, o11Var);
            q9a q9aVar4 = fp.b;
            float f = (((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f;
            q9a q9aVar5 = te2.h;
            n10.f(aVarE0, (String) null, bzb.l(n10.d0(el8VarA3, 0.0f, ((ee3) um5Var.j(q9aVar5)).n0(f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(q9aVar5)).n0((((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 33) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            if (officialLetterBean.getStatus() != 2) {
                um5Var.a0(-369703709);
                n10.f(n10.e0(officialLetterBean.getShowStatus() == 1 ? R.mipmap.ic_letter_mini_select1 : R.mipmap.ic_letter_mini_select2, um5Var, 0), (String) null, bzb.l(n10.d0(wa1Var.a(el8Var3, kd6.e), 0.0f, ((ee3) um5Var.j(q9aVar5)).n0((((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), ((ee3) um5Var.j(q9aVar5)).n0((((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 9), ((ee3) um5Var.j(q9aVar5)).n0((((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                if (officialLetterBean.getShowStatus() != 1) {
                    um5Var.a0(-369010425);
                    q9aVar = q9aVar4;
                    q9aVar3 = q9aVar5;
                    n10.f(n10.e0(R.mipmap.ic_user_letter_show_lock, um5Var, 0), (String) null, bzb.l(n10.d0(wa1Var.a(el8Var3, o11Var), 0.0f, ((ee3) um5Var.j(q9aVar5)).n0((float) ((((double) ((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels) * 42.5d) / 375.0d)), 0.0f, 0.0f, 13), ((ee3) um5Var.j(q9aVar5)).n0((float) ((((double) ((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels) * 33.5d) / 375.0d))), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                    um5Var.p(false);
                } else {
                    q9aVar = q9aVar4;
                    q9aVar3 = q9aVar5;
                    um5Var.a0(-368510705);
                    um5Var.p(false);
                }
                um5Var.p(false);
                q9aVar2 = q9aVar3;
                el8Var2 = el8Var3;
                z = true;
            } else {
                q9aVar = q9aVar4;
                um5Var.a0(-368462531);
                el8Var2 = el8Var3;
                q9aVar2 = q9aVar5;
                z = true;
                c6d.a(rja.H(um5Var, R.string.expired), wt6.g(n10.d0(t52.d((ee3) um5Var.j(q9aVar5), (((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 13) / 375.0f, bzb.g(n10.b0(n10.d0(wa1Var.a(el8Var3, o11Var), 0.0f, ((ee3) um5Var.j(q9aVar5)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 48) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(q9aVar5)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f), 0.0f, 2), ((ee3) um5Var.j(q9aVar5)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 25) / 375.0f)), n10.d(2147483648L)), ((ee3) um5Var.j(q9aVar5)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, ((ee3) um5Var.j(q9aVar5)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 10)), n10.d(4294967295L), (rk0) null, n43.B(um5Var, 16), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
                um5Var = um5Var;
                um5Var.p(false);
            }
            um5Var.p(z);
            int type3 = officialLetterBean.getType();
            if (type3 == companion.getTYPE_GH()) {
                i4 = R.string.letter_page_title_year1;
            } else if (type3 == companion.getTYPE_JD()) {
                i4 = R.string.letter_page_title_year2;
            } else if (type3 == companion.getTYPE_ZB()) {
                i4 = R.string.letter_page_title_year3;
            } else if (type3 == companion.getTYPE_WG()) {
                i4 = R.string.letter_page_title_year4;
            } else {
                i4 = type3 == companion.getTYPE_SR() ? R.string.letter_page_title_year5 : R.string.letter_page_title_year6;
            }
            q9a q9aVar6 = q9aVar2;
            um5 um5Var2 = um5Var;
            c6d.a(rja.G(i4, new Object[]{String.valueOf(officialLetterBean.getYear())}, um5Var), wt6.g(n10.b0(n10.d0(el8Var2, 0.0f, ((ee3) um5Var.j(q9aVar6)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(q9aVar6)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 2)), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            um5Var = um5Var2;
            um5Var.p(z);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new da(this, el8Var, officialLetterBean, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:65:0x035d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0365  */
    /* JADX WARN: Code duplicated, block: B:79:0x0586  */
    public final void X6(ewd ewdVar, kd2 kd2Var, int i) {
        int i2;
        um5 um5Var;
        Object obj;
        boolean zH;
        Object objO;
        boolean zF;
        Object objO2;
        final UserInfoLetterSetDialog userInfoLetterSetDialog = this;
        final ewd ewdVar2 = ewdVar;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(-396452471);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? um5Var2.f(ewdVar2) : um5Var2.h(ewdVar2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= um5Var2.h(userInfoLetterSetDialog) ? 32 : 16;
        }
        int i3 = i2;
        if (um5Var2.R(i3 & 1, (i3 & 19) != 18)) {
            um5Var2.W();
            if ((i & 1) != 0 && !um5Var2.A()) {
                um5Var2.U();
            }
            um5Var2.q();
            final mw8 mw8VarA = j.a(ewdVar2.e, um5Var2);
            Object objO3 = um5Var2.O();
            Object obj2 = id2.a;
            if (objO3 == obj2) {
                objO3 = y00.s(EmptyCoroutineContext.INSTANCE, um5Var2);
                um5Var2.k0(objO3);
            }
            final np2 np2Var = (np2) objO3;
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 600) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarS = n10.s(bzb.g(el8VarE, ((ee3) um5Var2.j(d84Var2)).n0(f)), k52.c, i4b.b(((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 12));
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            el8 el8VarA = rja.A(um5Var2, el8VarS);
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
            el8 el8VarE2 = bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 0.0f, 13), 1.0f);
            o4b o4bVarA = n4b.a(y00.f, kd6.m, um5Var2, 54);
            int iHashCode2 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL2 = um5Var2.l();
            el8 el8VarA2 = rja.A(um5Var2, el8VarE2);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA, q62Var);
            ep.P(um5Var2, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA2, q62Var4);
            el8 el8VarF = yo2.f((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.l(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f)), um5Var2);
            boolean zH2 = um5Var2.h(userInfoLetterSetDialog);
            Object objO4 = um5Var2.O();
            if (zH2) {
                obj = obj2;
            } else {
                obj = obj2;
                if (objO4 == obj) {
                }
                Object obj3 = obj;
                n10.f(n10.e0(R.mipmap.ic_title_back_arrow_white, um5Var2, 0), UiStateKt.toastDefault, wt6.h0(el8VarF, (Function0) objO4, um5Var2, 0), (wl) null, km2.a, 0.0f, new c51(n10.d(4278190080L), 5), um5Var2, 1597496, 40);
                String strH = rja.H(um5Var2, R.string.save);
                el8 el8VarD0 = n10.d0(bl8Var, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 11);
                int i4 = (i3 & 14) ^ 6;
                zH = um5Var2.h(userInfoLetterSetDialog) | um5Var2.h(np2Var) | ((i4 <= 4 && um5Var2.h(ewdVar2)) || (i3 & 6) == 4) | um5Var2.f(mw8VarA);
                objO = um5Var2.O();
                if (zH || objO == obj3) {
                    objO = new Function0() { // from class: com.wooya.mobile.ui.me.user.dialog.h
                        public final Object invoke() {
                            UserInfoLetterSetDialog userInfoLetterSetDialog2 = this.a;
                            userInfoLetterSetDialog2.getDialogManager().p();
                            CoroutineScopeExtKt.launchIo$default(np2Var, (dp2) null, new UserInfoLetterSetDialog$UserInfoLetterSetDialogScreen$1$1$2$1$1(ewdVar2, mw8VarA, userInfoLetterSetDialog2, null), 1, (Object) null);
                            return Unit.a;
                        }
                    };
                    um5Var2.k0(objO);
                }
                c6d.a(strH, wt6.h0(el8VarD0, (Function0) objO, um5Var2, 0), n10.d(4294925908L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
                um5Var2.p(true);
                ux4 ux4Var = bzb.c;
                k62 k62VarA = i62.a(y00.c, kd6.p, um5Var2, 48);
                int iHashCode3 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL3 = um5Var2.l();
                el8 el8VarA3 = rja.A(um5Var2, ux4Var);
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
                c6d.a(rja.H(um5Var2, R.string.user_home_letter_set_title), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
                c6d.a(rja.H(um5Var2, R.string.user_home_letter_set_title2), n10.d0(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 8), n10.d(4284900966L), (rk0) null, n43.B(um5Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var2, 384, 0, 131048);
                el8 el8VarV = n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 2).v(ux4Var);
                ow5 ow5Var = new ow5(3);
                int i5 = ((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels;
                v30 v30Var = new v30(((ee3) um5Var2.j(d84Var2)).n0(0.0f), true, new kn(false));
                v30 v30Var2 = new v30(((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f), true, new kn(false));
                zF = um5Var2.f(mw8VarA) | um5Var2.h(this) | ((i4 <= 4 && um5Var2.h(ewdVar)) || (i3 & 6) == 4);
                objO2 = um5Var2.O();
                if (zF || objO2 == obj3) {
                    objO2 = new yt(mw8VarA, 27, this, ewdVar);
                    um5Var2.k0(objO2);
                }
                ewdVar2 = ewdVar;
                userInfoLetterSetDialog = this;
                uhf.d(ow5Var, el8VarV, (androidx.compose.foundation.lazy.grid.b) null, (oj9) null, v30Var, v30Var2, (b25) null, false, (androidx.compose.foundation.c) null, (Function1) objO2, um5Var2, 0, 924);
                um5Var = um5Var2;
                um5Var.p(true);
                um5Var.p(true);
            }
            objO4 = new dwd(userInfoLetterSetDialog, 1);
            um5Var2.k0(objO4);
            Object obj4 = obj;
            n10.f(n10.e0(R.mipmap.ic_title_back_arrow_white, um5Var2, 0), UiStateKt.toastDefault, wt6.h0(el8VarF, (Function0) objO4, um5Var2, 0), (wl) null, km2.a, 0.0f, new c51(n10.d(4278190080L), 5), um5Var2, 1597496, 40);
            String strH2 = rja.H(um5Var2, R.string.save);
            el8 el8VarD1 = n10.d0(bl8Var, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 11);
            int i6 = (i3 & 14) ^ 6;
            zH = um5Var2.h(userInfoLetterSetDialog) | um5Var2.h(np2Var) | ((i6 <= 4 && um5Var2.h(ewdVar2)) || (i3 & 6) == 4) | um5Var2.f(mw8VarA);
            objO = um5Var2.O();
            if (zH) {
                objO = new Function0() { // from class: com.wooya.mobile.ui.me.user.dialog.h
                    public final Object invoke() {
                        UserInfoLetterSetDialog userInfoLetterSetDialog2 = this.a;
                        userInfoLetterSetDialog2.getDialogManager().p();
                        CoroutineScopeExtKt.launchIo$default(np2Var, (dp2) null, new UserInfoLetterSetDialog$UserInfoLetterSetDialogScreen$1$1$2$1$1(ewdVar2, mw8VarA, userInfoLetterSetDialog2, null), 1, (Object) null);
                        return Unit.a;
                    }
                };
                um5Var2.k0(objO);
            } else {
                objO = new Function0() { // from class: com.wooya.mobile.ui.me.user.dialog.h
                    public final Object invoke() {
                        UserInfoLetterSetDialog userInfoLetterSetDialog2 = this.a;
                        userInfoLetterSetDialog2.getDialogManager().p();
                        CoroutineScopeExtKt.launchIo$default(np2Var, (dp2) null, new UserInfoLetterSetDialog$UserInfoLetterSetDialogScreen$1$1$2$1$1(ewdVar2, mw8VarA, userInfoLetterSetDialog2, null), 1, (Object) null);
                        return Unit.a;
                    }
                };
                um5Var2.k0(objO);
            }
            c6d.a(strH2, wt6.h0(el8VarD1, (Function0) objO, um5Var2, 0), n10.d(4294925908L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            um5Var2.p(true);
            ux4 ux4Var2 = bzb.c;
            k62 k62VarA2 = i62.a(y00.c, kd6.p, um5Var2, 48);
            int iHashCode4 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL4 = um5Var2.l();
            el8 el8VarA4 = rja.A(um5Var2, ux4Var2);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, k62VarA2, q62Var);
            ep.P(um5Var2, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA4, q62Var4);
            c6d.a(rja.H(um5Var2, R.string.user_home_letter_set_title), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            c6d.a(rja.H(um5Var2, R.string.user_home_letter_set_title2), n10.d0(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 8), n10.d(4284900966L), (rk0) null, n43.B(um5Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var2, 384, 0, 131048);
            el8 el8VarV2 = n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 2).v(ux4Var2);
            ow5 ow5Var2 = new ow5(3);
            int i7 = ((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels;
            v30 v30Var3 = new v30(((ee3) um5Var2.j(d84Var2)).n0(0.0f), true, new kn(false));
            v30 v30Var4 = new v30(((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f), true, new kn(false));
            zF = um5Var2.f(mw8VarA) | um5Var2.h(this) | ((i6 <= 4 && um5Var2.h(ewdVar)) || (i3 & 6) == 4);
            objO2 = um5Var2.O();
            if (zF) {
                objO2 = new yt(mw8VarA, 27, this, ewdVar);
                um5Var2.k0(objO2);
            } else {
                objO2 = new yt(mw8VarA, 27, this, ewdVar);
                um5Var2.k0(objO2);
            }
            ewdVar2 = ewdVar;
            userInfoLetterSetDialog = this;
            uhf.d(ow5Var2, el8VarV2, (androidx.compose.foundation.lazy.grid.b) null, (oj9) null, v30Var3, v30Var4, (b25) null, false, (androidx.compose.foundation.c) null, (Function1) objO2, um5Var2, 0, 924);
            um5Var = um5Var2;
            um5Var.p(true);
            um5Var.p(true);
        } else {
            um5Var = um5Var2;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new iw(userInfoLetterSetDialog, ewdVar2, i, 24);
        }
    }
}