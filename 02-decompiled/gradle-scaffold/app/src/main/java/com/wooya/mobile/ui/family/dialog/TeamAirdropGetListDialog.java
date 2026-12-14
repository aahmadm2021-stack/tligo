package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import androidx.compose.runtime.j;
import com.tongdaxing.xchat_core.family.FamilyAirdropReceivedGiftBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.ebc;
import defpackage.g2c;
import defpackage.iw;
import defpackage.js5;
import defpackage.s0d;
import defpackage.t0d;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class TeamAirdropGetListDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new s0d(this, 0));

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1326457267);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, 879856977);
            boolean z = (i2 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new g2c(this, 7);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, com.wooya.mobile.ui.family.viewmodel.c.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            X6((com.wooya.mobile.ui.family.viewmodel.c) dl6.W(hkaVar.b(com.wooya.mobile.ui.family.viewmodel.c.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var), um5Var, ((i2 << 3) & 112) | 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0440  */
    public final void X6(com.wooya.mobile.ui.family.viewmodel.c cVar, kd2 kd2Var, int i) {
        int i2;
        TeamAirdropGetListDialog teamAirdropGetListDialog;
        um5 um5Var;
        boolean z;
        boolean z2;
        boolean z3;
        Object objO;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(403413096);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? um5Var2.f(cVar) : um5Var2.h(cVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? um5Var2.f(this) : um5Var2.h(this) ? 32 : 16;
        }
        int i3 = i2;
        if (um5Var2.R(i3 & 1, (i3 & 19) != 18)) {
            um5Var2.W();
            if ((i & 1) != 0 && !um5Var2.A()) {
                um5Var2.U();
            }
            um5Var2.q();
            mw8 mw8VarA = j.a(cVar.d, um5Var2);
            o11 o11Var = kd6.g;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            bl8 bl8Var = bl8.a;
            el8 el8VarA = rja.A(um5Var2, bl8Var);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean z4 = um5Var2.S;
            kw3 kw3Var = d67.T;
            if (z4) {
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
            d84 d84Var = fp.b;
            float f = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 315) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0(f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 360) / 375.0f));
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_airdrop_help_bg, um5Var2, 0);
            ic4 ic4Var = km2.g;
            el8 el8VarB = d60.B(el8VarM, aVarE0, ic4Var, 0.0f, (m52) null, 54);
            p68 p68VarC2 = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL2 = um5Var2.l();
            el8 el8VarA2 = rja.A(um5Var2, el8VarB);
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
            androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(R.mipmap.ic_room_lucky_bag_receive_close, um5Var2, 0);
            el8 el8VarZ = n10.Z(bzb.l(n10.d0(wa1.a.a(bl8Var, kd6.e), 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 11), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 13) / 375.0f));
            int i4 = i3 & 112;
            boolean z5 = i4 == 32 || ((i3 & 64) != 0 && um5Var2.h(this));
            Object objO2 = um5Var2.O();
            Object obj = id2.a;
            if (z5 || objO2 == obj) {
                objO2 = new s0d(this, 1);
                um5Var2.k0(objO2);
            }
            n10.f(aVarE1, (String) null, ml2.m(el8VarZ, false, (String) null, (Function0) objO2, 15), (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 24632, 104);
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
            c6d.a(rja.H(um5Var2, R.string.airdrop_get_title), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13), n10.d(4294765432L), (rk0) null, n43.B(um5Var2, 20), (c95) null, g95.g, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var2, 1573248, 0, 261032);
            if (((t0d) mw8VarA.getValue()).a.isEmpty()) {
                um5Var2.a0(1816471616);
                el8 el8VarE = bzb.e(l62.a(bl8Var), 1.0f);
                p68 p68VarC3 = ka1.c(o11Var, false);
                int iHashCode4 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL4 = um5Var2.l();
                el8 el8VarA4 = rja.A(um5Var2, el8VarE);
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
                c6d.a(rja.H(um5Var2, R.string.airdrop_get_no_people), (el8) null, n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 16), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 261098);
                um5Var = um5Var2;
                z = true;
                um5Var.p(true);
                um5Var.p(false);
                teamAirdropGetListDialog = this;
            } else {
                z = true;
                um5Var2.a0(1817111673);
                el8 el8VarA5 = l62.a(bzb.n(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 13) / 375.0f), 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 13) / 375.0f), 5), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 279) / 375.0f)));
                boolean zF = um5Var2.f(mw8VarA);
                if (i4 != 32) {
                    teamAirdropGetListDialog = this;
                    if ((i3 & 64) == 0 || !um5Var2.h(teamAirdropGetListDialog)) {
                        z2 = false;
                    }
                    z3 = zF | z2;
                    objO = um5Var2.O();
                    if (z3 || objO == obj) {
                        objO = new muc(2, mw8VarA, teamAirdropGetListDialog);
                        um5Var2.k0(objO);
                    }
                    j6f.a(el8VarA5, (androidx.compose.foundation.lazy.b) null, (oj9) null, (w30) null, (m11) null, (b25) null, false, (androidx.compose.foundation.c) null, (Function1) objO, um5Var2, 0, 510);
                    um5Var = um5Var2;
                    um5Var.p(false);
                } else {
                    teamAirdropGetListDialog = this;
                }
                z2 = true;
                z3 = zF | z2;
                objO = um5Var2.O();
                if (z3) {
                    objO = new muc(2, mw8VarA, teamAirdropGetListDialog);
                    um5Var2.k0(objO);
                } else {
                    objO = new muc(2, mw8VarA, teamAirdropGetListDialog);
                    um5Var2.k0(objO);
                }
                j6f.a(el8VarA5, (androidx.compose.foundation.lazy.b) null, (oj9) null, (w30) null, (m11) null, (b25) null, false, (androidx.compose.foundation.c) null, (Function1) objO, um5Var2, 0, 510);
                um5Var = um5Var2;
                um5Var.p(false);
            }
            z8.x(um5Var, z, z, z);
        } else {
            teamAirdropGetListDialog = this;
            um5Var = um5Var2;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new iw(teamAirdropGetListDialog, cVar, i, 21);
        }
    }

    public final void Y6(FamilyAirdropReceivedGiftBean familyAirdropReceivedGiftBean, kd2 kd2Var, int i) {
        Function0 function0;
        familyAirdropReceivedGiftBean.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-828404468);
        int i2 = i | (um5Var.h(familyAirdropReceivedGiftBean) ? 4 : 2);
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 54) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarG = bzb.g(el8VarE, ((ee3) um5Var.j(d84Var2)).n0(f));
            n11 n11Var = kd6.m;
            t30 t30Var = y00.a;
            o4b o4bVarA = n4b.a(t30Var, n11Var, um5Var, 48);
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
            ep.P(um5Var, o4bVarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            String avatar = familyAirdropReceivedGiftBean.getAvatar();
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 42) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 42) / 375.0f));
            h4b h4bVar = i4b.a;
            and.b(avatar, (String) null, l06.j(n0f.f(el8VarM, h4bVar), ((ee3) um5Var.j(d84Var2)).n0(((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels / 375.0f), n10.d(4294700746L), h4bVar), (lm2) null, (r52) null, um5Var, 48, 2040);
            el8 el8VarA2 = p4b.a(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14), 1.0f);
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, kd6.o, um5Var, 0);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarA2);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function1);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            el8 el8VarD = d60.d(bl8Var, 62);
            String nick = familyAirdropReceivedGiftBean.getNick();
            String str = UiStateKt.toastDefault;
            if (nick == null) {
                nick = UiStateKt.toastDefault;
            }
            long jB = n43.B(um5Var, 14);
            long jD = n10.d(4287114815L);
            g95 g95Var = g95.g;
            c6d.a(nick, el8VarD, jD, (rk0) null, jB, (c95) null, g95Var, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 262056);
            c6d.a(rja.G(R.string.me_user_id2, new Object[]{String.valueOf(familyAirdropReceivedGiftBean.getErbanNo())}, um5Var), and.p(bl8Var, 0.5f), n10.d(4287114815L), (rk0) null, n10.Q(12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 25008, 0, 262120);
            um5Var.p(true);
            ka1.a(bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f)), um5Var, 0);
            el8 el8VarA4 = p4b.a(n10.d0(bl8Var, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 11), 1.0f);
            k62 k62VarA2 = i62.a(s30Var, kd6.q, um5Var, 48);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA5 = rja.A(um5Var, el8VarA4);
            um5Var.e0();
            if (um5Var.S) {
                function0 = function1;
                um5Var.k(function0);
            } else {
                function0 = function1;
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA2, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA5, q62Var4);
            el8 el8VarD2 = d60.d(bl8Var, 62);
            String giftName = familyAirdropReceivedGiftBean.getGiftName();
            if (giftName != null) {
                str = giftName;
            }
            Function0 function2 = function0;
            c6d.a(str, el8VarD2, n10.d(4287114815L), (rk0) null, n43.B(um5Var, 14), (c95) null, g95Var, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 262056);
            o4b o4bVarA2 = n4b.a(t30Var, n11Var, um5Var, 48);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA6 = rja.A(um5Var, bl8Var);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function2);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA2, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA6, q62Var4);
            n10.f(n10.e0(R.mipmap.ic_bomb_coin, um5Var, 0), UiStateKt.toastDefault, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f)), (wl) null, km2.g, 0.0f, (m52) null, um5Var, 24632, 104);
            c6d.a(String.valueOf(familyAirdropReceivedGiftBean.getGoldPrice()), and.p(bl8Var, 0.5f), n10.d(4287114815L), (rk0) null, n10.Q(12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 25008, 0, 262120);
            um5Var = um5Var;
            um5Var.p(true);
            um5Var.p(true);
            and.b(familyAirdropReceivedGiftBean.getPicUrl(), (String) null, bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 42) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 42) / 375.0f)), (lm2) null, (r52) null, um5Var, 48, 2040);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new js5(this, familyAirdropReceivedGiftBean, i, 29);
        }
    }
}