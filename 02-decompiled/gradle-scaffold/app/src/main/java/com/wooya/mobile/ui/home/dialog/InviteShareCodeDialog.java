package com.wooya.mobile.ui.home.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.juxiao.androidx.international.share.PlatformName;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.redpacket.bean.WebViewInfo;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.gs7;
import defpackage.nl6;
import defpackage.ol6;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Bomb / LuckyBox Trigger & Claim
 * Detected Roles: Bomb / LuckyBox / Red-Packet Mechanics
 * Domain Role Signals: redpacket
 */

public final class InviteShareCodeDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new nl6(this, 0));
    public final ta7 c = kotlin.a.b(new nl6(this, 1));
    public final ta7 d = kotlin.a.b(new nl6(this, 2));
    public final ta7 e = kotlin.a.b(new hq5(25));

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(900071110);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            p68 p68VarC = ka1.c(kd6.g, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, bl8.a);
            uc2.r0.getClass();
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(d67.T);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC, e08.i);
            ep.P(um5Var, oq9VarL, e08.h);
            ep.P(um5Var, Integer.valueOf(iHashCode), e08.j);
            ep.N(um5Var);
            ep.P(um5Var, el8VarA, e08.g);
            X6(um5Var, i2 & 14);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ol6(this, i, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0bf2  */
    /* JADX WARN: Code duplicated, block: B:108:0x0cd3  */
    /* JADX WARN: Code duplicated, block: B:110:0x0cdb  */
    /* JADX WARN: Code duplicated, block: B:113:0x0d21  */
    /* JADX WARN: Code duplicated, block: B:114:0x0d24  */
    /* JADX WARN: Code duplicated, block: B:120:0x0d37  */
    /* JADX WARN: Code duplicated, block: B:123:0x0e02  */
    /* JADX WARN: Code duplicated, block: B:125:0x0e0a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0e4e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0e50  */
    /* JADX WARN: Code duplicated, block: B:135:0x0e60  */
    /* JADX WARN: Code duplicated, block: B:138:0x0f94  */
    /* JADX WARN: Code duplicated, block: B:139:0x0f96  */
    /* JADX WARN: Code duplicated, block: B:144:0x0fa2  */
    /* JADX WARN: Code duplicated, block: B:89:0x0b53  */
    /* JADX WARN: Code duplicated, block: B:91:0x0b5b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:95:0x0b9c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0bdb  */
    /* JADX WARN: Code duplicated, block: B:99:0x0bde  */
    public final void X6(kd2 kd2Var, int i) {
        InviteShareCodeDialog inviteShareCodeDialog;
        um5 um5Var;
        float f;
        ee3 ee3Var;
        u30 u30Var;
        q62 q62Var;
        char c;
        Function2 function2;
        ta7 ta7Var;
        Function2 function3;
        Object obj;
        Function2 function4;
        Function0 function0;
        q9a q9aVar;
        q9a q9aVar2;
        w30 w30Var;
        el8 el8Var;
        Function0 function1;
        Object obj2;
        Function0 function5;
        boolean z;
        Object objO;
        Function0 function6;
        Function0 function7;
        boolean z2;
        Object objO2;
        Function0 function8;
        boolean z3;
        Object objO3;
        boolean z4;
        Object objO4;
        Function0 function9;
        Function0 function10;
        u30 u30Var2 = y00.a;
        m11 m11Var = kd6.p;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(1687449689);
        int i2 = i | (um5Var2.f(this) ? 4 : 2);
        if (um5Var2.R(i2 & 1, (i2 & 3) != 2)) {
            Object objO5 = um5Var2.O();
            ta7 ta7Var2 = this.e;
            Object obj3 = id2.a;
            if (objO5 == obj3) {
                ew ewVar = new ew();
                int iF = ewVar.f(new h4c(n10.d(4282795775L), 0L, (g95) null, (c95) null, (d95) null, (h85) null, (String) null, 0L, (mz0) null, (s5d) null, (qr7) null, 0L, (n3d) null, (lpb) null, 65534));
                try {
                    UserInfo userInfo = (UserInfo) ta7Var2.getValue();
                    String str = userInfo != null ? userInfo.nick : null;
                    UserInfo userInfo2 = (UserInfo) ta7Var2.getValue();
                    ewVar.b(str + "(ID:" + (userInfo2 != null ? Long.valueOf(userInfo2.erbanNo) : null) + ")");
                    Unit unit = Unit.a;
                    ewVar.e(iF);
                    String string = getString(R.string.invite_share_text);
                    string.getClass();
                    ewVar.b(string);
                    int iF2 = ewVar.f(new h4c(n10.d(4290804321L), 0L, (g95) null, (c95) null, (d95) null, (h85) null, (String) null, 0L, (mz0) null, (s5d) null, (qr7) null, 0L, (n3d) null, (lpb) null, 65534));
                    try {
                        ewVar.b("[" + ((String) this.c.getValue()) + "]");
                        ewVar.e(iF2);
                        objO5 = ewVar.g();
                        um5Var2.k0(objO5);
                    } catch (Throwable th) {
                        ewVar.e(iF2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    ewVar.e(iF);
                    throw th2;
                }
            }
            gw gwVar = (gw) objO5;
            Object objO6 = um5Var2.O();
            if (objO6 == obj3) {
                objO6 = BaseUrl.USER_INVITE_SHARE + ((String) this.b.getValue());
                um5Var2.k0(objO6);
            }
            String str2 = (String) objO6;
            q9a q9aVar3 = fp.b;
            float f2 = (((Context) um5Var2.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 315) / 375.0f;
            q9a q9aVar4 = te2.h;
            float fN0 = ((ee3) um5Var2.j(q9aVar4)).n0(f2);
            el8 el8Var2 = bl8.a;
            el8 el8VarR = n10.r(zk3.d((ee3) um5Var2.j(q9aVar4), (((Context) um5Var2.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.p(bzb.n(el8Var2, fN0), 3)), rs7.l(y42.h(new k52[]{k52.a(n10.d(4294105801L)), k52.a(n10.d(4294967295L))})), (h4b) null, 6);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY = um5Var2.y();
            el8 el8VarA = rja.A(um5Var2, el8VarR);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean zC = um5Var2.C();
            Function0 function11 = d67.T;
            if (zC) {
                um5Var2.k(function11);
            } else {
                um5Var2.n0();
            }
            Function2 function12 = e08.i;
            ep.P(um5Var2, p68VarC, function12);
            Function2 function13 = e08.h;
            ep.P(um5Var2, oq9VarY, function13);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var2 = e08.j;
            ep.P(um5Var2, numValueOf, q62Var2);
            ep.N(um5Var2);
            Function2 function14 = e08.g;
            ep.P(um5Var2, el8VarA, function14);
            ta7 ta7Var3 = this.d;
            if (((Boolean) ta7Var3.getValue()).booleanValue()) {
                um5Var2.a0(-1449970442);
                f = (((Context) um5Var2.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f;
                ee3Var = (ee3) um5Var2.j(q9aVar4);
            } else {
                um5Var2.a0(-1449970058);
                f = (((Context) um5Var2.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f;
                ee3Var = (ee3) um5Var2.j(q9aVar4);
            }
            float fN1 = ee3Var.n0(f);
            um5Var2.s();
            el8 el8VarF = bzb.f(n10.b0(n10.d0(el8Var2, 0.0f, fN1, 0.0f, 0.0f, 13), ((ee3) um5Var2.j(q9aVar4)).n0((((Context) um5Var2.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2));
            w30 w30Var2 = y00.c;
            m11 m11Var2 = kd6.o;
            k62 k62VarA = i62.a(w30Var2, m11Var2, um5Var2, 0);
            int iHashCode2 = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY2 = um5Var2.y();
            el8 el8VarA2 = rja.A(um5Var2, el8VarF);
            um5Var2.e0();
            if (um5Var2.C()) {
                um5Var2.k(function11);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, k62VarA, function12);
            ep.P(um5Var2, oq9VarY2, function13);
            z8.v(iHashCode2, um5Var2, q62Var2, um5Var2);
            ep.P(um5Var2, el8VarA2, function14);
            if (((Boolean) ta7Var3.getValue()).booleanValue()) {
                um5Var2.a0(-1226176763);
                ta7Var = ta7Var2;
                obj = obj3;
                q9aVar2 = q9aVar3;
                q9aVar = q9aVar4;
                w30Var = w30Var2;
                c6d.a(rja.H(um5Var2, R.string.invite_friend), t52.b(m11Var, bzb.s(el8Var2)), n10.d(4285678643L), (rk0) null, n43.B(um5Var2, 20), (c95) null, g95.g, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, (c7d) null, um5Var2, 1573248, 24576, 245672);
                el8 el8VarB0 = n10.b0(bzb.f(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13)), ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 2);
                n11 n11Var = kd6.l;
                o4b o4bVarA = n4b.a(u30Var2, n11Var, um5Var2, 0);
                int iHashCode3 = Long.hashCode(t23.p(um5Var2));
                oq9 oq9VarY3 = um5Var2.y();
                el8 el8VarA3 = rja.A(um5Var2, el8VarB0);
                um5Var2.e0();
                if (um5Var2.C()) {
                    function9 = function11;
                    um5Var2.k(function9);
                } else {
                    function9 = function11;
                    um5Var2.n0();
                }
                ep.P(um5Var2, o4bVarA, function12);
                ep.P(um5Var2, oq9VarY3, function13);
                z8.v(iHashCode3, um5Var2, q62Var2, um5Var2);
                ep.P(um5Var2, el8VarA3, function14);
                Function0 function15 = function9;
                long jB = n43.B(um5Var2, 14);
                long jD = n10.d(4294919750L);
                el8 el8VarL = bzb.l(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f));
                h4b h4bVar = i4b.a;
                function4 = function13;
                c = 14;
                function2 = function12;
                c6d.a(LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE, bzb.p(n10.t(n10.d(4294956239L), n0f.f(el8VarL, h4bVar)), 3), jD, (rk0) null, jB, (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var2, 390, 0, 131048);
                c6d.a(rja.H(um5Var2, R.string.invite_friend_tip1), bzb.s(n10.d0(el8Var2, ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14)), n10.d(4290804321L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
                um5Var2.r();
                el8 el8VarB1 = n10.b0(bzb.f(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 5)), ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 2);
                o4b o4bVarA2 = n4b.a(u30Var2, n11Var, um5Var2, 0);
                int iHashCode4 = Long.hashCode(t23.p(um5Var2));
                oq9 oq9VarY4 = um5Var2.y();
                el8 el8VarA4 = rja.A(um5Var2, el8VarB1);
                um5Var2.e0();
                if (um5Var2.C()) {
                    function10 = function15;
                    um5Var2.k(function10);
                } else {
                    function10 = function15;
                    um5Var2.n0();
                }
                ep.P(um5Var2, o4bVarA2, function2);
                ep.P(um5Var2, oq9VarY4, function4);
                z8.v(iHashCode4, um5Var2, q62Var2, um5Var2);
                ep.P(um5Var2, el8VarA4, function14);
                q62Var = q62Var2;
                u30Var = u30Var2;
                function0 = function10;
                function3 = function14;
                c6d.a("2", bzb.p(n10.t(n10.d(4294956239L), n0f.f(bzb.l(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f)), h4bVar)), 3), n10.d(4294919750L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var2, 390, 0, 131048);
                el8Var = el8Var2;
                c6d.a(rja.H(um5Var2, R.string.invite_friend_tip2), bzb.s(n10.d0(el8Var2, ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14)), n10.d(4290804321L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
                um5Var2 = um5Var2;
                um5Var2.r();
                um5Var2.s();
            } else {
                u30Var = u30Var2;
                q62Var = q62Var2;
                c = 14;
                function2 = function12;
                ta7Var = ta7Var2;
                function3 = function14;
                obj = obj3;
                function4 = function13;
                function0 = function11;
                q9aVar = q9aVar4;
                q9aVar2 = q9aVar3;
                w30Var = w30Var2;
                el8Var = el8Var2;
                um5Var2.a0(-1223163067);
                um5Var2.s();
            }
            el8 el8VarB2 = n10.b0(n10.b0(n10.t(k52.c, zk3.d((ee3) um5Var2.j(q9aVar), (((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.p(bzb.f(el8Var), 3))), ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 2), 0.0f, ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 1);
            n11 n11Var2 = kd6.m;
            o4b o4bVarA3 = n4b.a(u30Var, n11Var2, um5Var2, 48);
            int iHashCode5 = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY5 = um5Var2.y();
            el8 el8VarA5 = rja.A(um5Var2, el8VarB2);
            um5Var2.e0();
            if (um5Var2.C()) {
                function1 = function0;
                um5Var2.k(function1);
            } else {
                function1 = function0;
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA3, function2);
            ep.P(um5Var2, oq9VarY5, function4);
            q62 q62Var3 = q62Var;
            z8.v(iHashCode5, um5Var2, q62Var3, um5Var2);
            Function2 function16 = function3;
            ep.P(um5Var2, el8VarA5, function16);
            UserInfo userInfo3 = (UserInfo) ta7Var.getValue();
            el8 el8Var3 = el8Var;
            um5 um5Var3 = um5Var2;
            Function0 function17 = function1;
            and.b(userInfo3 != null ? userInfo3.avatar : null, (String) null, zk3.d((ee3) um5Var2.j(q9aVar), (((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.l(el8Var3, ((ee3) um5Var2.j(q9aVar)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f))), km2.g, (r52) null, um5Var3, 1572912, 1976);
            int i3 = 6;
            el8 el8VarD = z8.d(1.0f, true, n10.b0(el8Var3, ((ee3) um5Var3.j(q9aVar)).n0((((Context) um5Var3.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 6) / 375.0f), 0.0f, 2));
            k62 k62VarA2 = i62.a(w30Var, m11Var2, um5Var3, 0);
            int iHashCode6 = Long.hashCode(t23.p(um5Var3));
            oq9 oq9VarY6 = um5Var3.y();
            el8 el8VarA6 = rja.A(um5Var3, el8VarD);
            um5Var3.e0();
            if (um5Var3.C()) {
                um5Var3.k(function17);
            } else {
                um5Var3.n0();
            }
            ep.P(um5Var3, k62VarA2, function2);
            ep.P(um5Var3, oq9VarY6, function4);
            z8.v(iHashCode6, um5Var3, q62Var3, um5Var3);
            ep.P(um5Var3, el8VarA6, function16);
            Function2 function18 = function2;
            Function2 function19 = function4;
            c6d.b(gwVar, bzb.s(el8Var3), n10.d(4278190080L), n43.B(um5Var3, 10), (g95) null, 0L, (h2d) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (c7d) null, um5Var3, 438, 0, 524264);
            c6d.a(str2, bzb.s(el8Var3), n10.d(4288256409L), (rk0) null, n43.B(um5Var3, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 2, 0, (c7d) null, um5Var3, 438, 24576, 245736);
            um5Var3.r();
            String strH = rja.H(um5Var3, R.string.copy);
            el8 el8VarE = gs7.e(new k52[]{k52.a(n10.d(4294931026L)), k52.a(n10.d(4294857310L))}, zk3.d((ee3) um5Var3.j(q9aVar), (((Context) um5Var3.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, n10.b0(bzb.n(bzb.g(el8Var3, ((ee3) um5Var3.j(q9aVar)).n0((((Context) um5Var3.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f)), ((ee3) um5Var3.j(q9aVar)).n0((((Context) um5Var3.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 54) / 375.0f)), ((ee3) um5Var3.j(q9aVar)).n0((((Context) um5Var3.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 6) / 375.0f), 0.0f, 2)), null, 6);
            int i4 = i2 & 14;
            boolean z5 = i4 == 4;
            Object objO7 = um5Var3.O();
            if (z5) {
                obj2 = obj;
            } else {
                obj2 = obj;
                if (objO7 == obj2) {
                }
                Object obj4 = obj2;
                c6d.a(strH, wt6.g(bzb.q(bzb.s(ml2.m(el8VarE, false, (String) null, (Function0) objO7, 15)), 3)), n10.d(4294967295L), (rk0) null, n43.B(um5Var3, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var3, 384, 24576, 114664);
                um5Var3.r();
                el8 el8VarB3 = n10.b0(n10.b0(bzb.f(el8Var3), ((ee3) um5Var3.j(q9aVar)).n0((((Context) um5Var3.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 29) / 375.0f), 0.0f, 2), 0.0f, ((ee3) um5Var3.j(q9aVar)).n0((((Context) um5Var3.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 1);
                o4b o4bVarA4 = n4b.a(y00.f, n11Var2, um5Var3, 54);
                int iHashCode7 = Long.hashCode(t23.p(um5Var3));
                oq9 oq9VarY7 = um5Var3.y();
                el8 el8VarA7 = rja.A(um5Var3, el8VarB3);
                um5Var3.e0();
                if (um5Var3.C()) {
                    function5 = function17;
                    um5Var3.k(function5);
                } else {
                    function5 = function17;
                    um5Var3.n0();
                }
                ep.P(um5Var3, o4bVarA4, function18);
                ep.P(um5Var3, oq9VarY7, function19);
                z8.v(iHashCode7, um5Var3, q62Var3, um5Var3);
                ep.P(um5Var3, el8VarA7, function16);
                el8 el8VarS = bzb.s(el8Var3);
                wy4 wy4Var = y00.d;
                k62 k62VarA3 = i62.a(wy4Var, m11Var, um5Var3, 54);
                int iHashCode8 = Long.hashCode(t23.p(um5Var3));
                oq9 oq9VarY8 = um5Var3.y();
                el8 el8VarA8 = rja.A(um5Var3, el8VarS);
                um5Var3.e0();
                if (um5Var3.C()) {
                    um5Var3.k(function5);
                } else {
                    um5Var3.n0();
                }
                ep.P(um5Var3, k62VarA3, function18);
                ep.P(um5Var3, oq9VarY8, function19);
                z8.v(iHashCode8, um5Var3, q62Var3, um5Var3);
                ep.P(um5Var3, el8VarA8, function16);
                androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_overseas_fb, um5Var3, 0);
                el8 el8VarL2 = bzb.l(el8Var3, ((ee3) um5Var3.j(q9aVar)).n0((((Context) um5Var3.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f));
                if (i4 != 4) {
                    z = false;
                } else {
                    z = true;
                }
                objO = um5Var3.O();
                if (z || objO == obj4) {
                    objO = new nl6(this, 3);
                    um5Var3.k0(objO);
                }
                function6 = function5;
                n10.f(aVarE0, (String) null, ml2.m(el8VarL2, false, (String) null, (Function0) objO, 15), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var3, 56, 120);
                c6d.a(rja.H(um5Var3, R.string.app_facebook), n10.d0(bzb.s((el8) 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0ca4: INVOKE 
                      (wrap java.lang.String:0x0c36: INVOKE (r25v2 'um5Var3' um5), (2131951803 int) STATIC call: rja.H(kd2, int):java.lang.String A[WRAPPED] (LINE:3127))
                      (wrap el8:0x0c61: INVOKE 
                      (wrap el8:0x0c3a: INVOKE (wrap el8:?: CAST (el8) (r15v21 ?? I:??[OBJECT, ARRAY])) STATIC call: bzb.s(el8):el8 A[WRAPPED] (LINE:3131))
                      (0.0f float)
                      (wrap float:0x0c59: INVOKE 
                      (wrap ee3:0x0c57: CHECK_CAST (ee3) (wrap java.lang.Object:0x0c53: INVOKE (r25v2 'um5Var3' um5), (r0v3 'q9aVar' q9a) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:3156)))
                      (wrap float:0x0c51: ARITH (wrap int:0x0c4e: ARITH (wrap int:0x0c4c: IGET 
                      (wrap android.util.DisplayMetrics:0x0c48: INVOKE 
                      (wrap android.content.res.Resources:0x0c44: INVOKE 
                      (wrap android.content.Context:0x0c42: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x0c3e: INVOKE (r25v2 'um5Var3' um5), (r3v3 'q9aVar2' q9a) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:3135)))
                     VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:3141))
                     VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:3145))
                     A[WRAPPED] (LINE:3149) android.util.DisplayMetrics.widthPixels int) * (6 int) A[WRAPPED] (LINE:3151)) / (375.0f float) A[WRAPPED] (LINE:3154))
                     INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:3162))
                      (0.0f float)
                      (0.0f float)
                      (13 int)
                     STATIC call: n10.d0(el8, float, float, float, float, int):el8 A[WRAPPED] (LINE:3170))
                      (wrap long:0x0c70: INVOKE (4283782485L long) STATIC call: n10.d(long):long A[WRAPPED] (LINE:3185))
                      (wrap rk0:?: CAST (rk0) (null rk0))
                      (wrap long:0x0c67: INVOKE (r25v2 'um5Var3' um5), (12 int) STATIC call: n43.B(kd2, int):long A[WRAPPED] (LINE:3176))
                      (wrap c95:?: CAST (c95) (null c95))
                      (wrap g95:?: CAST (g95) (null g95))
                      (0 long)
                      (wrap n3d:?: CAST (n3d) (null n3d))
                      (wrap h2d:?: CAST (h2d) (null h2d))
                      (0 long)
                      (0 int)
                      false
                      (1 int)
                      (0 int)
                      (wrap c7d:?: CAST (c7d) (null c7d))
                      (r25v2 'um5Var3' um5)
                      (384 int)
                      (24576 int)
                      (245736 int)
                     STATIC call: c6d.a(java.lang.String, el8, long, rk0, long, c95, g95, long, n3d, h2d, long, int, boolean, int, int, c7d, kd2, int, int, int):void (LINE:3237) in method: com.wooya.mobile.ui.home.dialog.InviteShareCodeDialog.X6(kd2, int):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes5.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3$jadx-core-codegen-ClassGen(ClassGen.java:299)
                    	at jadx.core.codegen.ClassGen$$ExternalSyntheticLambda2.accept(D8$$SyntheticClass:0)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                    	at java.util.stream.SortedOps$RefSortingSink$$ExternalSyntheticLambda0.accept(D8$$SyntheticClass:0)
                    	at java.util.ArrayList.forEach(ArrayList.java:1621)
                    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.util.stream.Sink$ChainedReference.end(Sink.java:263)
                    	at java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:301)
                    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:575)
                    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:564)
                    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:135)
                    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:267)
                    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:657)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen$$ExternalSyntheticLambda1.call(D8$$SyntheticClass:0)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v21 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 4128
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.home.dialog.InviteShareCodeDialog.X6(kd2, int):void");
            }

            public final void Y6(PlatformName platformName) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.SharePopup_AppEntrance_1730);
                com.juxiao.androidx.international.share.a.e.getClass();
                dw9.l().c(platformName);
                WebViewInfo webViewInfo = new WebViewInfo();
                webViewInfo.setShowUrl(BaseUrl.USER_INVITE_SHARE + ((String) this.b.getValue()));
                ta7 ta7Var = this.e;
                UserInfo userInfo = (UserInfo) ta7Var.getValue();
                String str = userInfo != null ? userInfo.nick : null;
                UserInfo userInfo2 = (UserInfo) ta7Var.getValue();
                Long lValueOf = userInfo2 != null ? Long.valueOf(userInfo2.erbanNo) : null;
                webViewInfo.setTitle(str + "(ID:" + lValueOf + ")" + getString(R.string.invite_share_text));
                fo2.c(IShareCore.class).shareH5(requireActivity(), webViewInfo);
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