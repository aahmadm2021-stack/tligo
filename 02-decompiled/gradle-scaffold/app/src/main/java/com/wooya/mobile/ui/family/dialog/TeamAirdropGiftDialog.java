package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.family.FamilyAirdropReceivedGiftBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.gs7;
import defpackage.u0d;
import defpackage.v0d;
import io.agora.rtc2.Constants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class TeamAirdropGiftDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new u0d(this, 0));

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-627470847);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 0;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            X6(um5Var, i2 & 14);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new v0d(this, i, i3);
        }
    }

    public final void X6(kd2 kd2Var, int i) {
        um5 um5Var;
        int i2;
        Function0 function0;
        String giftName;
        TeamAirdropGiftDialog teamAirdropGiftDialog;
        TeamAirdropGiftDialog teamAirdropGiftDialog2 = this;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(-725552860);
        int i3 = i | (um5Var2.f(teamAirdropGiftDialog2) ? 4 : 2);
        if (um5Var2.R(i3 & 1, (i3 & 3) != 2)) {
            p68 p68VarC = ka1.c(kd6.g, false);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            bl8 bl8Var = bl8.a;
            el8 el8VarA = rja.A(um5Var2, bl8Var);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean z = um5Var2.S;
            Function0 function1 = d67.T;
            if (z) {
                um5Var2.k(function1);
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
            d84 d84Var = fp.b;
            float f = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 315) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarK = l06.k(gs7.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.p(bzb.n(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0(f)), 3), rs7.l(y42.h(new k52[]{new k52(n10.d(4293892922L)), new k52(n10.d(4294496916L))})), 4), ((ee3) um5Var2.j(d84Var2)).n0((float) ((((double) ((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 1.5d) / 375.0d)), rs7.l(y42.h(new k52[]{new k52(n10.d(4293642358L)), new k52(n10.d(4292054308L)), new k52(n10.d(4294897866L)), new k52(n10.d(4294957685L))})), i4b.a(((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f)));
            o11 o11Var = kd6.c;
            p68 p68VarC2 = ka1.c(o11Var, false);
            int iHashCode2 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL2 = um5Var2.l();
            el8 el8VarA2 = rja.A(um5Var2, el8VarK);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(function1);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC2, q62Var);
            ep.P(um5Var2, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA2, q62Var4);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_room_lucky_bag_receive_close, um5Var2, 0);
            o11 o11Var2 = kd6.e;
            wa1 wa1Var = wa1.a;
            el8 el8VarZ = n10.Z(bzb.l(n10.d0(wa1Var.a(bl8Var, o11Var2), 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 11), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 13) / 375.0f));
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objO = um5Var2.O();
            Object obj = id2.a;
            if (z2 || objO == obj) {
                objO = new u0d(this, 1);
                um5Var2.k0(objO);
            }
            el8 el8VarM = ml2.m(el8VarZ, false, (String) null, (Function0) objO, 15);
            ic4 ic4Var = km2.g;
            n10.f(aVarE0, (String) null, el8VarM, (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 24632, 104);
            el8 el8VarP = bzb.p(bzb.e(bl8Var, 1.0f), 3);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var2, 48);
            int iHashCode3 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL3 = um5Var2.l();
            el8 el8VarA3 = rja.A(um5Var2, el8VarP);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(function1);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, k62VarA, q62Var);
            ep.P(um5Var2, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA3, q62Var4);
            String strH = rja.H(um5Var2, R.string.congratulations_you);
            el8 el8VarD0 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13);
            long jB = n43.B(um5Var2, 20);
            long jD = n10.d(4294765432L);
            g95 g95Var = g95.g;
            c6d.a(strH, el8VarD0, jD, (rk0) null, jB, (c95) null, g95Var, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var2, 1573248, 0, 261032);
            el8 el8VarD1 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 13);
            p68 p68VarC3 = ka1.c(o11Var, false);
            int iHashCode4 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL4 = um5Var2.l();
            el8 el8VarA4 = rja.A(um5Var2, el8VarD1);
            um5Var2.e0();
            if (um5Var2.S) {
                function0 = function1;
                um5Var2.k(function0);
            } else {
                function0 = function1;
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC3, q62Var);
            ep.P(um5Var2, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA4, q62Var4);
            and.b(AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_airdrop_open_light), (String) null, bzb.l(wt6.h(um5Var2, bl8Var), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 200) / 375.0f)), ic4Var, (r52) null, um5Var2, 1572912, 1976);
            ta7 ta7Var = this.b;
            FamilyAirdropReceivedGiftBean familyAirdropReceivedGiftBean = (FamilyAirdropReceivedGiftBean) ta7Var.getValue();
            and.b(familyAirdropReceivedGiftBean != null ? familyAirdropReceivedGiftBean.getPicUrl() : null, (String) null, bzb.l(wa1Var.a(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f), 0.0f, 0.0f, 13), kd6.d), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * Constants.VIDEO_ORIENTATION_180) / 375.0f)), km2.b, (r52) null, um5Var2, 1572912, 1976);
            um5Var2.p(true);
            FamilyAirdropReceivedGiftBean familyAirdropReceivedGiftBean2 = (FamilyAirdropReceivedGiftBean) ta7Var.getValue();
            if (familyAirdropReceivedGiftBean2 == null || (giftName = familyAirdropReceivedGiftBean2.getGiftName()) == null) {
                giftName = UiStateKt.toastDefault;
            }
            Function0 function2 = function0;
            c6d.a(giftName, (el8) null, k52.c, (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 261098);
            el8 el8VarD2 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13);
            o4b o4bVarA = n4b.a(y00.a, kd6.m, um5Var2, 48);
            int iHashCode5 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL5 = um5Var2.l();
            el8 el8VarA5 = rja.A(um5Var2, el8VarD2);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(function2);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA, q62Var);
            ep.P(um5Var2, oq9VarL5, q62Var2);
            z8.v(iHashCode5, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA5, q62Var4);
            n10.f(n10.e0(R.mipmap.ic_bomb_coin, um5Var2, 0), UiStateKt.toastDefault, bzb.l(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f)), (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 24632, 104);
            FamilyAirdropReceivedGiftBean familyAirdropReceivedGiftBean3 = (FamilyAirdropReceivedGiftBean) ta7Var.getValue();
            c6d.a(String.valueOf(familyAirdropReceivedGiftBean3 != null ? Integer.valueOf(familyAirdropReceivedGiftBean3.getGoldPrice()) : null), bl8Var, n10.d(4287114815L), (rk0) null, n10.Q(18), (c95) null, g95Var, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 1597872, 0, 262056);
            um5Var2.p(true);
            el8 el8VarD3 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f), 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 5);
            boolean z3 = i4 == 4;
            Object objO2 = um5Var2.O();
            if (z3 || objO2 == obj) {
                teamAirdropGiftDialog = this;
                objO2 = new u0d(teamAirdropGiftDialog, 2);
                um5Var2.k0(objO2);
            } else {
                teamAirdropGiftDialog = this;
            }
            el8 el8VarM2 = ml2.m(el8VarD3, false, (String) null, (Function0) objO2, 15);
            teamAirdropGiftDialog2 = teamAirdropGiftDialog;
            i2 = 1;
            c6d.a(rja.H(um5Var2, R.string.airdrop_go_list), el8VarM2, n10.d(4287114815L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 261096);
            um5Var = um5Var2;
            z8.x(um5Var, true, true, true);
        } else {
            um5Var = um5Var2;
            i2 = 1;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new v0d(teamAirdropGiftDialog2, i, i2);
        }
    }
}