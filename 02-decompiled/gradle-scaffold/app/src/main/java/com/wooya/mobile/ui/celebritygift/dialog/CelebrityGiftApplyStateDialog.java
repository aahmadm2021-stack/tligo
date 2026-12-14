package com.wooya.mobile.ui.celebritygift.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.bl;
import defpackage.gs7;
import defpackage.ju1;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: celebritygift, CelebrityGiftApplyStateDialog, celebrityGiftApplyStateDialog
 */

public final class CelebrityGiftApplyStateDialog extends BaseComposeDialogFragment {
    public final ta7 b = a.b(new ju1(this, 0));
    public final ta7 c = a.b(new ju1(this, 1));
    public final ta7 d = a.b(new ju1(this, 2));
    public final ta7 e = a.b(new ju1(this, 3));

    public final void S6(kd2 kd2Var, int i) {
        CelebrityGiftApplyStateDialog celebrityGiftApplyStateDialog;
        kd2 kd2Var2;
        boolean z;
        Object obj;
        int i2;
        el8 el8Var;
        kd2 kd2Var3;
        q9a q9aVar;
        q9a q9aVar2;
        char c;
        wa1 wa1Var;
        int i3;
        float fN0;
        float fN1;
        boolean z2;
        int i4;
        int i5;
        Object obj2;
        kd2 kd2Var4 = (um5) kd2Var;
        kd2Var4.c0(-1809007030);
        int i6 = i | (kd2Var4.f(this) ? 4 : 2);
        if (kd2Var4.R(i6 & 1, (i6 & 3) != 2)) {
            q9a q9aVar3 = fp.b;
            float f = (((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f;
            q9a q9aVar4 = te2.h;
            float fN2 = ((ee3) kd2Var4.j(q9aVar4)).n0(f);
            el8 el8Var2 = bl8.a;
            el8 el8VarE = bzb.e(n10.b0(el8Var2, fN2, 0.0f, 2), 1.0f);
            m11 m11Var = kd6.p;
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, kd2Var4, 48);
            int iHashCode = Long.hashCode(((um5) kd2Var4).T);
            oq9 oq9VarL = kd2Var4.l();
            el8 el8VarA = rja.A(kd2Var4, el8VarE);
            uc2.r0.getClass();
            kd2Var4.e0();
            boolean z3 = ((um5) kd2Var4).S;
            kw3 kw3Var = d67.T;
            if (z3) {
                kd2Var4.k(kw3Var);
            } else {
                kd2Var4.n0();
            }
            q62 q62Var = e08.i;
            ep.P(kd2Var4, k62VarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(kd2Var4, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(kd2Var4, numValueOf, q62Var3);
            ep.N(kd2Var4);
            q62 q62Var4 = e08.g;
            ep.P(kd2Var4, el8VarA, q62Var4);
            kd2Var4.a0(1249831904);
            float fA = gs7.a((ee3) kd2Var4.j(q9aVar4), (((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, (ee3) kd2Var4.j(q9aVar4), kd2Var4, false);
            el8 el8VarC0 = n10.c0(t52.d((ee3) kd2Var4.j(q9aVar4), (((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.p(bzb.e(el8Var2, 1.0f), 3), n10.d(4294967295L)), ((ee3) kd2Var4.j(q9aVar4)).n0((((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) kd2Var4.j(q9aVar4)).n0((((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) kd2Var4.j(q9aVar4)).n0((((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) kd2Var4.j(q9aVar4)).n0((((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f));
            k62 k62VarA2 = i62.a(s30Var, kd6.o, kd2Var4, 0);
            int iHashCode2 = Long.hashCode(((um5) kd2Var4).T);
            oq9 oq9VarL2 = kd2Var4.l();
            el8 el8VarA2 = rja.A(kd2Var4, el8VarC0);
            kd2Var4.e0();
            if (((um5) kd2Var4).S) {
                kd2Var4.k(kw3Var);
            } else {
                kd2Var4.n0();
            }
            ep.P(kd2Var4, k62VarA2, q62Var);
            ep.P(kd2Var4, oq9VarL2, q62Var2);
            z8.v(iHashCode2, kd2Var4, q62Var3, kd2Var4);
            ep.P(kd2Var4, el8VarA2, q62Var4);
            el8 el8VarD = zk3.d((ee3) kd2Var4.j(q9aVar4), (((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.p(bzb.e(el8Var2, 1.0f), 3));
            ta7 ta7Var = this.e;
            el8 el8VarS = n10.s(el8VarD, n10.d(((Boolean) ta7Var.getValue()).booleanValue() ? 4294965236L : 4294245119L), n43.h);
            int i7 = i6 & 14;
            boolean zC = (i7 == 4) | kd2Var4.c(fA);
            Object objO = kd2Var4.O();
            rs7 rs7Var = id2.a;
            if (zC || objO == rs7Var) {
                z = false;
                ku1 ku1Var = new ku1(fA, 0, this);
                kd2Var4.k0(ku1Var);
                obj = ku1Var;
            } else {
                z = false;
                obj = objO;
            }
            el8 el8VarZ = zk6.z(el8VarS, (Function1) obj);
            o11 o11Var = kd6.c;
            p68 p68VarC = ka1.c(o11Var, z);
            int iHashCode3 = Long.hashCode(((um5) kd2Var4).T);
            oq9 oq9VarL3 = kd2Var4.l();
            el8 el8VarA3 = rja.A(kd2Var4, el8VarZ);
            kd2Var4.e0();
            if (((um5) kd2Var4).S) {
                kd2Var4.k(kw3Var);
            } else {
                kd2Var4.n0();
            }
            ep.P(kd2Var4, p68VarC, q62Var);
            ep.P(kd2Var4, oq9VarL3, q62Var2);
            z8.v(iHashCode3, kd2Var4, q62Var3, kd2Var4);
            ep.P(kd2Var4, el8VarA3, q62Var4);
            el8 el8VarG = bzb.g(bzb.e(el8Var2, 1.0f), ((ee3) kd2Var4.j(q9aVar4)).n0((((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_MOUTHSCALE) / 375.0f));
            p68 p68VarC2 = ka1.c(o11Var, false);
            int iHashCode4 = Long.hashCode(((um5) kd2Var4).T);
            oq9 oq9VarL4 = kd2Var4.l();
            el8 el8VarA4 = rja.A(kd2Var4, el8VarG);
            kd2Var4.e0();
            if (((um5) kd2Var4).S) {
                kd2Var4.k(kw3Var);
            } else {
                kd2Var4.n0();
            }
            ep.P(kd2Var4, p68VarC2, q62Var);
            ep.P(kd2Var4, oq9VarL4, q62Var2);
            z8.v(iHashCode4, kd2Var4, q62Var3, kd2Var4);
            ep.P(kd2Var4, el8VarA4, q62Var4);
            if (X6() == 2) {
                kd2Var4.a0(603042613);
                i2 = ((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 40;
            } else {
                kd2Var4.a0(603042997);
                i2 = ((Context) kd2Var4.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 62;
            }
            float fN3 = ((ee3) kd2Var4.j(q9aVar4)).n0(i2 / 375.0f);
            kd2Var4.p(false);
            el8 el8VarQ = bzb.q(n10.d0(el8Var2, 0.0f, fN3, 0.0f, 0.0f, 13), 3);
            o11 o11Var2 = kd6.d;
            wa1 wa1Var2 = wa1.a;
            el8 el8VarA5 = wa1Var2.a(el8VarQ, o11Var2);
            p68 p68VarC3 = ka1.c(kd6.g, false);
            int iHashCode5 = Long.hashCode(((um5) kd2Var4).T);
            oq9 oq9VarL5 = kd2Var4.l();
            el8 el8VarA6 = rja.A(kd2Var4, el8VarA5);
            kd2Var4.e0();
            if (((um5) kd2Var4).S) {
                kd2Var4.k(kw3Var);
            } else {
                kd2Var4.n0();
            }
            ep.P(kd2Var4, p68VarC3, q62Var);
            ep.P(kd2Var4, oq9VarL5, q62Var2);
            z8.v(iHashCode5, kd2Var4, q62Var3, kd2Var4);
            ep.P(kd2Var4, el8VarA6, q62Var4);
            int iX6 = X6();
            ta7 ta7Var2 = this.c;
            rs7 rs7Var2 = km2.b;
            if (iX6 == 2) {
                kd2Var4.a0(1442139386);
                q9aVar = q9aVar3;
                q9aVar2 = q9aVar4;
                kd2Var3 = kd2Var4;
                el8Var = el8Var2;
                c = 0;
                wa1Var = wa1Var2;
                and.b((String) ta7Var2.getValue(), (String) null, bzb.m(el8Var2, ((ee3) kd2Var4.j(q9aVar2)).n0((((Context) kd2Var4.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 176) / 375.0f), ((ee3) kd2Var4.j(q9aVar2)).n0((((Context) kd2Var4.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 268) / 375.0f)), rs7Var2, (r52) null, kd2Var3, 1572912, 1976);
                i3 = 0;
                kd2Var3.p(false);
            } else {
                el8Var = el8Var2;
                kd2Var3 = kd2Var4;
                q9aVar = q9aVar3;
                q9aVar2 = q9aVar4;
                c = 0;
                wa1Var = wa1Var2;
                kd2Var3.a0(1442554042);
                and.b((String) ta7Var2.getValue(), (String) null, bzb.m(el8Var, ((ee3) kd2Var3.j(q9aVar2)).n0((((Context) kd2Var3.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 176) / 375.0f), ((ee3) kd2Var3.j(q9aVar2)).n0((((Context) kd2Var3.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 268) / 375.0f)), rs7Var2, (r52) null, kd2Var3, 1572912, 1976);
                i3 = 0;
                kd2Var3.p(false);
            }
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(X6() == 2 ? R.mipmap.ic_cb_gift_frame_low : R.mipmap.ic_cb_gift_frame_high, kd2Var3, i3);
            if (X6() == 2) {
                kd2Var3.a0(-1338913393);
                fN0 = ((ee3) kd2Var3.j(q9aVar2)).n0((((Context) kd2Var3.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 237) / 375.0f);
            } else {
                kd2Var3.a0(-1338912977);
                fN0 = ((ee3) kd2Var3.j(q9aVar2)).n0((((Context) kd2Var3.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 184) / 375.0f);
            }
            kd2Var3.p(false);
            if (X6() == 2) {
                kd2Var3.a0(-1338910609);
                fN1 = ((ee3) kd2Var3.j(q9aVar2)).n0((((Context) kd2Var3.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 320) / 375.0f);
                kd2Var3.p(false);
                z2 = false;
            } else {
                kd2Var3.a0(-1338910193);
                fN1 = ((ee3) kd2Var3.j(q9aVar2)).n0((((Context) kd2Var3.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 276) / 375.0f);
                z2 = false;
                kd2Var3.p(false);
            }
            el8 el8VarM = bzb.m(el8Var, fN0, fN1);
            q9a q9aVar5 = q9aVar2;
            boolean z4 = z2;
            ic4 ic4Var = km2.g;
            kd2 kd2Var5 = kd2Var3;
            q9a q9aVar6 = q9aVar;
            n10.f(aVarE0, (String) null, el8VarM, (wl) null, ic4Var, 0.0f, (m52) null, kd2Var5, 24632, 104);
            kd2Var5.p(true);
            el8 el8VarG2 = wt6.g(n10.d0(n10.b0(wa1Var.a(el8Var, kd6.j), ((ee3) kd2Var5.j(q9aVar5)).n0((((Context) kd2Var5.j(q9aVar6)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((ee3) kd2Var5.j(q9aVar5)).n0((((Context) kd2Var5.j(q9aVar6)).getResources().getDisplayMetrics().widthPixels * 21) / 375.0f), 7));
            String str = (String) this.d.getValue();
            if (str == null) {
                str = UiStateKt.toastDefault;
            }
            el8 el8Var3 = el8Var;
            wa1 wa1Var3 = wa1Var;
            c6d.a(str, el8VarG2, n10.d(4281345831L), (rk0) null, n43.B(kd2Var5, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var5, 384, 0, 262120);
            n10.f(n10.e0(((Boolean) ta7Var.getValue()).booleanValue() ? R.mipmap.ic_cb_gift_state_reject_low : R.mipmap.ic_cb_gift_state_aply_low, kd2Var5, z4 ? 1 : 0), (String) null, bzb.m(wa1Var3.a(l06.L(el8Var3, 30.0f), kd6.e), ((ee3) kd2Var5.j(q9aVar5)).n0((((Context) kd2Var5.j(q9aVar6)).getResources().getDisplayMetrics().widthPixels * 111) / 375.0f), ((ee3) kd2Var5.j(q9aVar5)).n0((((Context) kd2Var5.j(q9aVar6)).getResources().getDisplayMetrics().widthPixels * 111) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, kd2Var5, 56, 120);
            kd2Var5.p(true);
            kd2Var5.p(true);
            el8 el8VarD0 = n10.d0(bzb.e(el8Var3, 1.0f), 0.0f, ((ee3) kd2Var5.j(q9aVar5)).n0((((Context) kd2Var5.j(q9aVar6)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 0.0f, 13);
            if (((Boolean) ta7Var.getValue()).booleanValue()) {
                i4 = 66580530;
                i5 = R.string.cb_gift_upload_state_reject;
            } else {
                i4 = 66582431;
                i5 = R.string.cb_gift_upload_state_apply;
            }
            c6d.a(gs7.l(kd2Var5, i4, i5, kd2Var5, z4), el8VarD0, n10.d(4288256409L), (rk0) null, n43.B(kd2Var5, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var5, 384, 0, 262120);
            kd2Var5.p(true);
            androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(R.mipmap.ic_room_lucky_bag_receive_close, kd2Var5, z4 ? 1 : 0);
            el8 el8VarD1 = n10.d0(el8Var3, 0.0f, ((ee3) kd2Var5.j(q9aVar5)).n0((((Context) kd2Var5.j(q9aVar6)).getResources().getDisplayMetrics().widthPixels * 50) / 375.0f), 0.0f, 0.0f, 13);
            int i8 = 4;
            boolean z5 = i7 != 4 ? z4 ? 1 : 0 : true;
            Object objO2 = kd2Var5.O();
            if (z5 || objO2 == rs7Var) {
                celebrityGiftApplyStateDialog = this;
                ju1 ju1Var = new ju1(celebrityGiftApplyStateDialog, i8);
                kd2Var5.k0(ju1Var);
                obj2 = ju1Var;
            } else {
                celebrityGiftApplyStateDialog = this;
                obj2 = objO2;
            }
            n10.f(aVarE1, (String) null, ml2.m(el8VarD1, z4, (String) null, (Function0) obj2, 15), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var5, 24632, 104);
            kd2Var2 = kd2Var5;
            kd2Var2.p(true);
        } else {
            celebrityGiftApplyStateDialog = this;
            kd2Var2 = kd2Var4;
            kd2Var2.U();
        }
        wga wgaVarT = kd2Var2.t();
        if (wgaVarT != null) {
            wgaVarT.d = new bl(celebrityGiftApplyStateDialog, i, 25);
        }
    }

    public final int X6() {
        return ((Number) this.b.getValue()).intValue();
    }
}