package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.gs7;
import defpackage.q0d;
import defpackage.r0d;
import io.agora.rtc2.Constants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class TeamAirdropFlyDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new q0d(this, 0));
    public final ta7 c = kotlin.a.b(new q0d(this, 1));

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(905520207);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 0;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            X6(um5Var, i2 & 14);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new r0d(this, i, i3);
        }
    }

    public final void X6(kd2 kd2Var, int i) {
        int i2;
        int i3;
        TeamAirdropFlyDialog teamAirdropFlyDialog;
        TeamAirdropFlyDialog teamAirdropFlyDialog2 = this;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(936703026);
        int i4 = 2;
        int i5 = i | (um5Var.f(teamAirdropFlyDialog2) ? 4 : 2);
        if (um5Var.R(i5 & 1, (i5 & 3) != 2)) {
            o11 o11Var = kd6.g;
            p68 p68VarC = ka1.c(o11Var, false);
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
            el8 el8VarK = l06.k(gs7.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.p(bzb.n(bl8Var, ((ee3) um5Var.j(d84Var2)).n0(f)), 3), rs7.l(y42.h(new k52[]{new k52(n10.d(4293892922L)), new k52(n10.d(4294496916L))})), 4), ((ee3) um5Var.j(d84Var2)).n0((float) ((((double) ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 1.5d) / 375.0d)), rs7.l(y42.h(new k52[]{new k52(n10.d(4293642358L)), new k52(n10.d(4292054308L)), new k52(n10.d(4294897866L)), new k52(n10.d(4294957685L))})), i4b.a(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f)));
            p68 p68VarC2 = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarK);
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
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_room_lucky_bag_receive_close, um5Var, 0);
            el8 el8VarZ = n10.Z(bzb.l(n10.d0(wa1.a.a(bl8Var, kd6.e), 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 11), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 13) / 375.0f));
            int i6 = i5 & 14;
            boolean z2 = i6 == 4;
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (z2 || objO == obj) {
                objO = new q0d(this, i4);
                um5Var.k0(objO);
            }
            el8 el8VarM = ml2.m(el8VarZ, false, (String) null, (Function0) objO, 15);
            ic4 ic4Var = km2.g;
            n10.f(aVarE0, (String) null, el8VarM, (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            el8 el8VarP = bzb.p(bzb.e(bl8Var, 1.0f), 3);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var, 48);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarP);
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
            c6d.a(UiStateKt.toastDefault, n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13), n10.d(4294765432L), (rk0) null, n43.B(um5Var, 20), (c95) null, g95.g, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573254, 0, 261032);
            el8 el8VarD0 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 0.0f, 13);
            p68 p68VarC3 = ka1.c(o11Var, false);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarD0);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC3, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA4, q62Var4);
            and.b(AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_airdrop_open_light), (String) null, bzb.l(wt6.h(um5Var, bl8Var), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 200) / 375.0f)), ic4Var, (r52) null, um5Var, 1572912, 1976);
            int iIntValue = ((Number) this.c.getValue()).intValue();
            if (iIntValue != 1) {
                i3 = iIntValue != 2 ? R.mipmap.ic_airdrop_open_fly3 : R.mipmap.ic_airdrop_open_fly2;
            } else {
                i3 = R.mipmap.ic_airdrop_open_fly1;
            }
            n10.f(n10.e0(i3, um5Var, 0), (String) null, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * Constants.VIDEO_ORIENTATION_180) / 375.0f)), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            um5Var.p(true);
            String strH = rja.H(um5Var, R.string.airdrop_fly1);
            long jB = n43.B(um5Var, 20);
            long jD = n10.d(4294765432L);
            g95 g95Var = g95.h;
            c6d.a(strH, (el8) null, jD, (rk0) null, jB, (c95) null, g95Var, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261034);
            int i7 = 3;
            c6d.a(rja.H(um5Var, R.string.airdrop_fly2), (el8) null, n10.d(4294765432L), (rk0) null, n43.B(um5Var, 20), (c95) null, g95Var, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261034);
            el8 el8VarD1 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 5);
            boolean z3 = i6 == 4;
            Object objO2 = um5Var.O();
            if (z3 || objO2 == obj) {
                teamAirdropFlyDialog = this;
                objO2 = new q0d(teamAirdropFlyDialog, i7);
                um5Var.k0(objO2);
            } else {
                teamAirdropFlyDialog = this;
            }
            teamAirdropFlyDialog2 = teamAirdropFlyDialog;
            c6d.a(rja.H(um5Var, R.string.airdrop_go_list), ml2.m(el8VarD1, false, (String) null, (Function0) objO2, 15), n10.d(4287114815L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
            um5Var = um5Var;
            i2 = 1;
            z8.x(um5Var, true, true, true);
        } else {
            i2 = 1;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new r0d(teamAirdropFlyDialog2, i, i2);
        }
    }
}