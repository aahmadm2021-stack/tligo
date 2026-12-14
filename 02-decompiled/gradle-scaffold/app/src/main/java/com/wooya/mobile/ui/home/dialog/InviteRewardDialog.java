package com.wooya.mobile.ui.home.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.home.UserInviteRewardBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.ft;
import defpackage.gs7;
import defpackage.gt4;
import defpackage.iw;
import defpackage.jl6;
import defpackage.ll6;
import defpackage.lzb;
import defpackage.ml6;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class InviteRewardDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new ll6(this, 0));

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1998921848);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            X6(null, um5Var, (i2 << 3) & 112);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(this, i, 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0719  */
    /* JADX WARN: Code duplicated, block: B:107:0x0726  */
    /* JADX WARN: Code duplicated, block: B:111:0x072f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0617  */
    /* JADX WARN: Code duplicated, block: B:89:0x061c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0691  */
    /* JADX WARN: Code duplicated, block: B:94:0x0695  */
    /* JADX WARN: Code duplicated, block: B:97:0x070a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void X6(jl6 jl6Var, kd2 kd2Var, int i) {
        InviteRewardDialog inviteRewardDialog;
        int i2;
        jl6 jl6Var2;
        jl6 jl6Var3;
        int i3;
        mw8 mw8Var;
        InviteRewardDialog inviteRewardDialog2;
        boolean z;
        Object objO;
        Object obj;
        boolean z2;
        boolean zH;
        Object objO2;
        mw8 mw8Var2;
        int i4;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(735031929);
        int i5 = (i & 6) == 0 ? i | 2 : i;
        if ((i & 48) == 0) {
            i5 |= (i & 64) == 0 ? um5Var.f(this) : um5Var.h(this) ? 32 : 16;
        }
        if (um5Var.R(i5 & 1, (i5 & 19) != 18)) {
            um5Var.W();
            if ((i & 1) == 0 || um5Var.A()) {
                qde qdeVarA = or7.a(um5Var);
                if (qdeVarA == null) {
                    l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    jl6Var3 = (jl6) dl6.W(dka.a.b(jl6.class), qdeVarA, (lde) null, lff.u(qdeVarA), um5Var);
                    i3 = i5 & (-15);
                }
            } else {
                um5Var.U();
                i3 = i5 & (-15);
                jl6Var3 = jl6Var;
            }
            um5Var.q();
            Object objO3 = um5Var.O();
            Object obj2 = id2.a;
            if (objO3 == obj2) {
                objO3 = qi2.E(Boolean.FALSE);
                um5Var.k0(objO3);
            }
            mw8 mw8Var3 = (mw8) objO3;
            Object objO4 = um5Var.O();
            if (objO4 == obj2) {
                objO4 = qi2.E(Boolean.TRUE);
                um5Var.k0(objO4);
            }
            mw8 mw8Var4 = (mw8) objO4;
            p68 p68VarC = ka1.c(kd6.g, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            bl8 bl8Var = bl8.a;
            el8 el8VarA = rja.A(um5Var, bl8Var);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z3 = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z3) {
                um5Var.k(kw3Var);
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
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 315) / 375.0f;
            d84 d84Var2 = te2.h;
            int i6 = i3;
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0(f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_EYEBROWTHICKNESS) / 375.0f));
            p68 p68VarC2 = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarM);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC2, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_invite_reward_bg, um5Var, 0);
            ux4 ux4Var = bzb.c;
            ic4 ic4Var = km2.g;
            jl6 jl6Var4 = jl6Var3;
            n10.f(aVarE0, (String) null, ux4Var, (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 25016, 104);
            el8 el8VarV = n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 148) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2).v(ux4Var);
            m11 m11Var = kd6.p;
            k62 k62VarA = i62.a(y00.c, m11Var, um5Var, 48);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarV);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            c6d.a(rja.H(um5Var, R.string.invite_friend_reward_tip1), d60.d(new y16(m11Var), 62), n10.d(4290804321L), (rk0) null, n43.B(um5Var, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 0, 131048);
            c6d.a(rja.H(um5Var, R.string.invite_friend_reward_tip2), d60.d(new y16(m11Var), 62), n10.d(4290804321L), (rk0) null, n43.B(um5Var, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 0, 131048);
            UserInviteRewardBean userInviteRewardBeanY6 = Y6();
            String url = userInviteRewardBeanY6 != null ? userInviteRewardBeanY6.getUrl() : null;
            el8 el8VarD = zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.l(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 66) / 375.0f)));
            long j = k52.c;
            gia giaVar = n43.h;
            and.b(url, (String) null, n10.s(el8VarD, j, giaVar), km2.a, (r52) null, um5Var, 1572912, 1976);
            UserInviteRewardBean userInviteRewardBeanY7 = Y6();
            String giftName = userInviteRewardBeanY7 != null ? userInviteRewardBeanY7.getGiftName() : null;
            UserInviteRewardBean userInviteRewardBeanY8 = Y6();
            c6d.a("[" + giftName + "]*" + (userInviteRewardBeanY8 != null ? Integer.valueOf(userInviteRewardBeanY8.getGiftNum()) : null), d60.d(new y16(m11Var), 62), n10.d(4290804321L), (rk0) null, n43.B(um5Var, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 0, 131048);
            el8 el8VarD0 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0(((float) (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 6)) / 375.0f), 0.0f, 0.0f, 13);
            Object objO5 = um5Var.O();
            int i7 = 9;
            if (objO5 == obj2) {
                mw8Var = mw8Var4;
                objO5 = new ft(mw8Var, i7);
                um5Var.k0(objO5);
            } else {
                mw8Var = mw8Var4;
            }
            el8 el8VarM2 = ml2.m(el8VarD0, false, (String) null, (Function0) objO5, 15);
            n11 n11Var = kd6.m;
            t30 t30Var = y00.a;
            o4b o4bVarA = n4b.a(t30Var, n11Var, um5Var, 48);
            mw8 mw8Var5 = mw8Var;
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarM2);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA4, q62Var4);
            n10.f(n10.e0(((Boolean) mw8Var5.getValue()).booleanValue() ? R.mipmap.ic_invite_check2 : R.mipmap.ic_invite_check1, um5Var, 0), UiStateKt.toastDefault, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            c6d.a(rja.H(um5Var, R.string.wear_now), n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14), n10.d(4292720552L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            um5Var.p(true);
            String resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_invite_code_banner);
            el8 el8VarD2 = zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 9) / 375.0f, bzb.g(bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 9) / 375.0f), 0.0f, 0.0f, 13).v(new y16(m11Var)), 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 83) / 375.0f)));
            int i8 = i6 & 112;
            if (i8 != 32) {
                if ((i6 & 64) != 0) {
                    inviteRewardDialog2 = this;
                    if (um5Var.h(inviteRewardDialog2)) {
                    }
                    objO = um5Var.O();
                    if (z) {
                        obj = obj2;
                    } else {
                        obj = obj2;
                        if (objO == obj) {
                        }
                        Object obj3 = obj;
                        and.b(resourceOnlinePathById, (String) null, ml2.m(el8VarD2, false, (String) null, (Function0) objO, 15), ic4Var, (r52) null, um5Var, 1572912, 1976);
                        el8 el8VarE = bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), 1.0f);
                        o4b o4bVarA2 = n4b.a(t30Var, kd6.l, um5Var, 0);
                        int iHashCode5 = Long.hashCode(um5Var.T);
                        oq9 oq9VarL5 = um5Var.l();
                        el8 el8VarA5 = rja.A(um5Var, el8VarE);
                        um5Var.e0();
                        if (um5Var.S) {
                            um5Var.k(kw3Var);
                        } else {
                            um5Var.n0();
                        }
                        ep.P(um5Var, o4bVarA2, q62Var);
                        ep.P(um5Var, oq9VarL5, q62Var2);
                        z8.v(iHashCode5, um5Var, q62Var3, um5Var);
                        ep.P(um5Var, el8VarA5, q62Var4);
                        String strH = rja.H(um5Var, R.string.confirm);
                        el8 el8VarS = n10.s(zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), n10.d(4294439666L), giaVar);
                        if (i8 != 32 || ((i6 & 64) != 0 && um5Var.h(this))) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zH = z2 | um5Var.h(jl6Var4);
                        objO2 = um5Var.O();
                        if (!zH || objO2 == obj3) {
                            mw8Var2 = mw8Var5;
                            i4 = 1;
                            objO2 = new d(this, mw8Var2, jl6Var4, i4);
                            um5Var.k0(objO2);
                        } else {
                            mw8Var2 = mw8Var5;
                            i4 = 1;
                        }
                        boolean z4 = i4;
                        c6d.a(strH, bzb.q(bzb.s(ml2.m(el8VarS, false, (String) null, (Function0) objO2, 15)), 3), n10.d(4289769648L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 24576, 114664);
                        um5Var = um5Var;
                        i2 = 7;
                        inviteRewardDialog = this;
                        lzb.b(gs7.e(new k52[]{new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L))}, zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 19) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), null, 6), null, ((Boolean) mw8Var3.getValue()).booleanValue(), t23.A(-1347421522, new ml6((Object) jl6Var4, (Object) this, (Object) mw8Var3, (Object) mw8Var2, 0), um5Var), um5Var, 3072);
                        um5Var.p(z4);
                        um5Var.p(z4);
                        um5Var.p(z4);
                        um5Var.p(z4);
                        jl6Var2 = jl6Var4;
                    }
                    objO = new ll6(inviteRewardDialog2, 1);
                    um5Var.k0(objO);
                    Object obj4 = obj;
                    and.b(resourceOnlinePathById, (String) null, ml2.m(el8VarD2, false, (String) null, (Function0) objO, 15), ic4Var, (r52) null, um5Var, 1572912, 1976);
                    el8 el8VarE2 = bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), 1.0f);
                    o4b o4bVarA3 = n4b.a(t30Var, kd6.l, um5Var, 0);
                    int iHashCode6 = Long.hashCode(um5Var.T);
                    oq9 oq9VarL6 = um5Var.l();
                    el8 el8VarA6 = rja.A(um5Var, el8VarE2);
                    um5Var.e0();
                    if (um5Var.S) {
                        um5Var.k(kw3Var);
                    } else {
                        um5Var.n0();
                    }
                    ep.P(um5Var, o4bVarA3, q62Var);
                    ep.P(um5Var, oq9VarL6, q62Var2);
                    z8.v(iHashCode6, um5Var, q62Var3, um5Var);
                    ep.P(um5Var, el8VarA6, q62Var4);
                    String strH2 = rja.H(um5Var, R.string.confirm);
                    el8 el8VarS2 = n10.s(zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), n10.d(4294439666L), giaVar);
                    if (i8 != 32) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    zH = z2 | um5Var.h(jl6Var4);
                    objO2 = um5Var.O();
                    if (zH) {
                        mw8Var2 = mw8Var5;
                        i4 = 1;
                        objO2 = new d(this, mw8Var2, jl6Var4, i4);
                        um5Var.k0(objO2);
                    } else {
                        mw8Var2 = mw8Var5;
                        i4 = 1;
                        objO2 = new d(this, mw8Var2, jl6Var4, i4);
                        um5Var.k0(objO2);
                    }
                    boolean z5 = i4;
                    c6d.a(strH2, bzb.q(bzb.s(ml2.m(el8VarS2, false, (String) null, (Function0) objO2, 15)), 3), n10.d(4289769648L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 24576, 114664);
                    um5Var = um5Var;
                    i2 = 7;
                    inviteRewardDialog = this;
                    lzb.b(gs7.e(new k52[]{new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L))}, zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 19) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), null, 6), null, ((Boolean) mw8Var3.getValue()).booleanValue(), t23.A(-1347421522, new ml6((Object) jl6Var4, (Object) this, (Object) mw8Var3, (Object) mw8Var2, 0), um5Var), um5Var, 3072);
                    um5Var.p(z5);
                    um5Var.p(z5);
                    um5Var.p(z5);
                    um5Var.p(z5);
                    jl6Var2 = jl6Var4;
                } else {
                    inviteRewardDialog2 = this;
                }
                z = false;
                objO = um5Var.O();
                if (z) {
                    obj = obj2;
                    if (objO == obj) {
                    }
                    Object obj5 = obj;
                    and.b(resourceOnlinePathById, (String) null, ml2.m(el8VarD2, false, (String) null, (Function0) objO, 15), ic4Var, (r52) null, um5Var, 1572912, 1976);
                    el8 el8VarE3 = bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), 1.0f);
                    o4b o4bVarA4 = n4b.a(t30Var, kd6.l, um5Var, 0);
                    int iHashCode7 = Long.hashCode(um5Var.T);
                    oq9 oq9VarL7 = um5Var.l();
                    el8 el8VarA7 = rja.A(um5Var, el8VarE3);
                    um5Var.e0();
                    if (um5Var.S) {
                        um5Var.k(kw3Var);
                    } else {
                        um5Var.n0();
                    }
                    ep.P(um5Var, o4bVarA4, q62Var);
                    ep.P(um5Var, oq9VarL7, q62Var2);
                    z8.v(iHashCode7, um5Var, q62Var3, um5Var);
                    ep.P(um5Var, el8VarA7, q62Var4);
                    String strH3 = rja.H(um5Var, R.string.confirm);
                    el8 el8VarS3 = n10.s(zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), n10.d(4294439666L), giaVar);
                    if (i8 != 32) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    zH = z2 | um5Var.h(jl6Var4);
                    objO2 = um5Var.O();
                    if (zH) {
                        mw8Var2 = mw8Var5;
                        i4 = 1;
                        objO2 = new d(this, mw8Var2, jl6Var4, i4);
                        um5Var.k0(objO2);
                    } else {
                        mw8Var2 = mw8Var5;
                        i4 = 1;
                        objO2 = new d(this, mw8Var2, jl6Var4, i4);
                        um5Var.k0(objO2);
                    }
                    boolean z6 = i4;
                    c6d.a(strH3, bzb.q(bzb.s(ml2.m(el8VarS3, false, (String) null, (Function0) objO2, 15)), 3), n10.d(4289769648L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 24576, 114664);
                    um5Var = um5Var;
                    i2 = 7;
                    inviteRewardDialog = this;
                    lzb.b(gs7.e(new k52[]{new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L))}, zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 19) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), null, 6), null, ((Boolean) mw8Var3.getValue()).booleanValue(), t23.A(-1347421522, new ml6((Object) jl6Var4, (Object) this, (Object) mw8Var3, (Object) mw8Var2, 0), um5Var), um5Var, 3072);
                    um5Var.p(z6);
                    um5Var.p(z6);
                    um5Var.p(z6);
                    um5Var.p(z6);
                    jl6Var2 = jl6Var4;
                } else {
                    obj = obj2;
                }
                objO = new ll6(inviteRewardDialog2, 1);
                um5Var.k0(objO);
                Object obj6 = obj;
                and.b(resourceOnlinePathById, (String) null, ml2.m(el8VarD2, false, (String) null, (Function0) objO, 15), ic4Var, (r52) null, um5Var, 1572912, 1976);
                el8 el8VarE4 = bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), 1.0f);
                o4b o4bVarA5 = n4b.a(t30Var, kd6.l, um5Var, 0);
                int iHashCode8 = Long.hashCode(um5Var.T);
                oq9 oq9VarL8 = um5Var.l();
                el8 el8VarA8 = rja.A(um5Var, el8VarE4);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(kw3Var);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, o4bVarA5, q62Var);
                ep.P(um5Var, oq9VarL8, q62Var2);
                z8.v(iHashCode8, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA8, q62Var4);
                String strH4 = rja.H(um5Var, R.string.confirm);
                el8 el8VarS4 = n10.s(zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), n10.d(4294439666L), giaVar);
                if (i8 != 32) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                zH = z2 | um5Var.h(jl6Var4);
                objO2 = um5Var.O();
                if (zH) {
                    mw8Var2 = mw8Var5;
                    i4 = 1;
                    objO2 = new d(this, mw8Var2, jl6Var4, i4);
                    um5Var.k0(objO2);
                } else {
                    mw8Var2 = mw8Var5;
                    i4 = 1;
                    objO2 = new d(this, mw8Var2, jl6Var4, i4);
                    um5Var.k0(objO2);
                }
                boolean z7 = i4;
                c6d.a(strH4, bzb.q(bzb.s(ml2.m(el8VarS4, false, (String) null, (Function0) objO2, 15)), 3), n10.d(4289769648L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 24576, 114664);
                um5Var = um5Var;
                i2 = 7;
                inviteRewardDialog = this;
                lzb.b(gs7.e(new k52[]{new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L))}, zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 19) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), null, 6), null, ((Boolean) mw8Var3.getValue()).booleanValue(), t23.A(-1347421522, new ml6((Object) jl6Var4, (Object) this, (Object) mw8Var3, (Object) mw8Var2, 0), um5Var), um5Var, 3072);
                um5Var.p(z7);
                um5Var.p(z7);
                um5Var.p(z7);
                um5Var.p(z7);
                jl6Var2 = jl6Var4;
            } else {
                inviteRewardDialog2 = this;
            }
            z = true;
            objO = um5Var.O();
            if (z) {
                obj = obj2;
                if (objO == obj) {
                }
                Object obj7 = obj;
                and.b(resourceOnlinePathById, (String) null, ml2.m(el8VarD2, false, (String) null, (Function0) objO, 15), ic4Var, (r52) null, um5Var, 1572912, 1976);
                el8 el8VarE5 = bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), 1.0f);
                o4b o4bVarA6 = n4b.a(t30Var, kd6.l, um5Var, 0);
                int iHashCode9 = Long.hashCode(um5Var.T);
                oq9 oq9VarL9 = um5Var.l();
                el8 el8VarA9 = rja.A(um5Var, el8VarE5);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(kw3Var);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, o4bVarA6, q62Var);
                ep.P(um5Var, oq9VarL9, q62Var2);
                z8.v(iHashCode9, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA9, q62Var4);
                String strH5 = rja.H(um5Var, R.string.confirm);
                el8 el8VarS5 = n10.s(zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), n10.d(4294439666L), giaVar);
                if (i8 != 32) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                zH = z2 | um5Var.h(jl6Var4);
                objO2 = um5Var.O();
                if (zH) {
                    mw8Var2 = mw8Var5;
                    i4 = 1;
                    objO2 = new d(this, mw8Var2, jl6Var4, i4);
                    um5Var.k0(objO2);
                } else {
                    mw8Var2 = mw8Var5;
                    i4 = 1;
                    objO2 = new d(this, mw8Var2, jl6Var4, i4);
                    um5Var.k0(objO2);
                }
                boolean z8 = i4;
                c6d.a(strH5, bzb.q(bzb.s(ml2.m(el8VarS5, false, (String) null, (Function0) objO2, 15)), 3), n10.d(4289769648L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 24576, 114664);
                um5Var = um5Var;
                i2 = 7;
                inviteRewardDialog = this;
                lzb.b(gs7.e(new k52[]{new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L))}, zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 19) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), null, 6), null, ((Boolean) mw8Var3.getValue()).booleanValue(), t23.A(-1347421522, new ml6((Object) jl6Var4, (Object) this, (Object) mw8Var3, (Object) mw8Var2, 0), um5Var), um5Var, 3072);
                um5Var.p(z8);
                um5Var.p(z8);
                um5Var.p(z8);
                um5Var.p(z8);
                jl6Var2 = jl6Var4;
            } else {
                obj = obj2;
            }
            objO = new ll6(inviteRewardDialog2, 1);
            um5Var.k0(objO);
            Object obj8 = obj;
            and.b(resourceOnlinePathById, (String) null, ml2.m(el8VarD2, false, (String) null, (Function0) objO, 15), ic4Var, (r52) null, um5Var, 1572912, 1976);
            el8 el8VarE6 = bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), 1.0f);
            o4b o4bVarA7 = n4b.a(t30Var, kd6.l, um5Var, 0);
            int iHashCode10 = Long.hashCode(um5Var.T);
            oq9 oq9VarL10 = um5Var.l();
            el8 el8VarA10 = rja.A(um5Var, el8VarE6);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA7, q62Var);
            ep.P(um5Var, oq9VarL10, q62Var2);
            z8.v(iHashCode10, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA10, q62Var4);
            String strH6 = rja.H(um5Var, R.string.confirm);
            el8 el8VarS6 = n10.s(zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), n10.d(4294439666L), giaVar);
            if (i8 != 32) {
                z2 = true;
            } else {
                z2 = true;
            }
            zH = z2 | um5Var.h(jl6Var4);
            objO2 = um5Var.O();
            if (zH) {
                mw8Var2 = mw8Var5;
                i4 = 1;
                objO2 = new d(this, mw8Var2, jl6Var4, i4);
                um5Var.k0(objO2);
            } else {
                mw8Var2 = mw8Var5;
                i4 = 1;
                objO2 = new d(this, mw8Var2, jl6Var4, i4);
                um5Var.k0(objO2);
            }
            boolean z9 = i4;
            c6d.a(strH6, bzb.q(bzb.s(ml2.m(el8VarS6, false, (String) null, (Function0) objO2, 15)), 3), n10.d(4289769648L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 24576, 114664);
            um5Var = um5Var;
            i2 = 7;
            inviteRewardDialog = this;
            lzb.b(gs7.e(new k52[]{new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L))}, zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 19) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), null, 6), null, ((Boolean) mw8Var3.getValue()).booleanValue(), t23.A(-1347421522, new ml6((Object) jl6Var4, (Object) this, (Object) mw8Var3, (Object) mw8Var2, 0), um5Var), um5Var, 3072);
            um5Var.p(z9);
            um5Var.p(z9);
            um5Var.p(z9);
            um5Var.p(z9);
            jl6Var2 = jl6Var4;
        } else {
            inviteRewardDialog = this;
            i2 = 7;
            um5Var.U();
            jl6Var2 = jl6Var;
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new iw(inviteRewardDialog, jl6Var2, i, i2);
        }
    }

    public final UserInviteRewardBean Y6() {
        return (UserInviteRewardBean) this.b.getValue();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
    }
}