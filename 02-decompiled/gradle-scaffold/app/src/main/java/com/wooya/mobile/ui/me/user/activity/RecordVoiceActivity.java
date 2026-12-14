package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.content.Context;
import android.media.AudioRecord;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import androidx.compose.animation.l;
import androidx.compose.runtime.j;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.dz7;
import defpackage.gs7;
import defpackage.hv1;
import defpackage.lzb;
import defpackage.nc;
import defpackage.nga;
import defpackage.oha;
import defpackage.pha;
import defpackage.qha;
import defpackage.qu9;
import io.agora.rtc2.internal.AudioRoutingController;
import io.agora.rtc2.internal.Marshallable;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

@ev2(MinePresenter.class)
public final class RecordVoiceActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int e = 0;
    public final ta7 c;
    public final h42 d;

    public RecordVoiceActivity() {
        int i = 1;
        this.c = kotlin.a.b(new oha(this, i));
        this.d = new h42(dka.a.b(com.wooya.mobile.ui.me.user.viewmodel.b.class), new pha(this, i), new pha(this, 0), new pha(this, 2));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x07df  */
    /* JADX WARN: Code duplicated, block: B:106:0x0840  */
    /* JADX WARN: Code duplicated, block: B:109:0x0855  */
    /* JADX WARN: Code duplicated, block: B:110:0x0857  */
    /* JADX WARN: Code duplicated, block: B:116:0x0864  */
    /* JADX WARN: Code duplicated, block: B:119:0x088f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0895  */
    /* JADX WARN: Code duplicated, block: B:124:0x08bd  */
    /* JADX WARN: Code duplicated, block: B:136:0x095a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0976  */
    /* JADX WARN: Code duplicated, block: B:141:0x097b  */
    /* JADX WARN: Code duplicated, block: B:143:0x097e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0982  */
    /* JADX WARN: Code duplicated, block: B:146:0x0985  */
    /* JADX WARN: Code duplicated, block: B:147:0x0989  */
    /* JADX WARN: Code duplicated, block: B:149:0x098c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0990  */
    /* JADX WARN: Code duplicated, block: B:72:0x0565  */
    /* JADX WARN: Code duplicated, block: B:73:0x056a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0622  */
    /* JADX WARN: Code duplicated, block: B:77:0x0624  */
    /* JADX WARN: Code duplicated, block: B:80:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:81:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:85:0x0700  */
    /* JADX WARN: Code duplicated, block: B:92:0x0727  */
    /* JADX WARN: Code duplicated, block: B:95:0x0735  */
    public final void L0(com.wooya.mobile.ui.me.user.viewmodel.b bVar, Function0 function0, Function0 function1, Function0 function2, kd2 kd2Var, int i) {
        int i2;
        Object obj;
        Object obj2;
        String str;
        int length;
        boolean z;
        boolean z2;
        Object objO;
        boolean z3;
        boolean zC;
        Object objO2;
        boolean z4;
        Object objO3;
        Object objO4;
        boolean z5;
        Object objO5;
        int i3;
        int i4;
        int i5;
        com.wooya.mobile.ui.me.user.viewmodel.b bVar2 = bVar;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(443210808);
        int i6 = i | (um5Var.h(bVar2) ? 4 : 2) | (um5Var.h(function0) ? 32 : 16) | (um5Var.h(function1) ? 256 : 128) | (um5Var.h(function2) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL) | (um5Var.f(this) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE);
        if (um5Var.R(i6 & 1, (i6 & 9363) != 9362)) {
            um5Var.W();
            if ((i & 1) != 0 && !um5Var.A()) {
                um5Var.U();
            }
            um5Var.q();
            mw8 mw8VarA = j.a(bVar2.f, um5Var);
            um5Var.a0(723833475);
            d84 d84Var = te2.h;
            ee3 ee3Var = (ee3) um5Var.j(d84Var);
            d84 d84Var2 = fp.b;
            float fA = gs7.a((ee3) um5Var.j(d84Var), ((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels / 375.0f, ee3Var, um5Var, false);
            ux4 ux4Var = bzb.c;
            long jD = n10.d(4294965495L);
            gia giaVar = n43.h;
            el8 el8VarS = n10.s(ux4Var, jD, giaVar);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarS);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z6 = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z6) {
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
            lzb.h(um5Var, 0);
            float fN0 = ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f);
            bl8 bl8Var = bl8.a;
            el8 el8VarF = wt6.f(um5Var, t52.b(kd6.o, n10.Z(bzb.l(n10.d0(bl8Var, fN0, 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f)), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f))));
            boolean z7 = (i6 & 57344) == 16384;
            Object objO6 = um5Var.O();
            Object obj3 = id2.a;
            if (z7 || objO6 == obj3) {
                i2 = 0;
                objO6 = new oha(this, i2);
                um5Var.k0(objO6);
            } else {
                i2 = 0;
            }
            n10.f(n10.e0(R.mipmap.ic_title_back_arrow_white, um5Var, i2), UiStateKt.toastDefault, wt6.h0(el8VarF, (Function0) objO6, um5Var, i2), (wl) null, km2.a, 0.0f, new c51(n10.d(4281545523L), 5), um5Var, 1597496, 40);
            el8 el8VarG = bzb.g(bzb.e(bl8Var, 1.0f), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 348) / 375.0f));
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarG);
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
            n10.f(n10.e0(R.mipmap.ic_record_voice_text_bg, um5Var, 0), UiStateKt.toastDefault, wt6.f(um5Var, ux4Var), (wl) null, km2.g, 0.0f, (m52) null, um5Var, 24632, 104);
            c6d.a(rja.H(um5Var, R.string.audio_record_text), n10.d0(bl8Var, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 38) / 375.0f), 0.0f, 0.0f, 12), 0L, (rk0) null, 0L, (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(n10.d(4294931026L), n43.B(um5Var, 24), g95.j, 0L, 0L, (lpb) null, 0, 0L, (mx9) null, (ri7) null, 16777208), um5Var, 0, 0, 131068);
            el8 el8VarV = n10.c0(bl8Var, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 50) / 375.0f), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 95) / 375.0f), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 50) / 375.0f), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 70) / 375.0f)).v(ux4Var);
            o11 o11Var = kd6.d;
            wa1 wa1Var = wa1.a;
            el8 el8VarA3 = wa1Var.a(el8VarV, o11Var);
            String str2 = ((qha) mw8VarA.getValue()).a;
            if (str2 == null) {
                str2 = UiStateKt.toastDefault;
            }
            String str3 = str2;
            long j = k52.f;
            y3d y3dVarC = androidx.compose.material3.g.c(j, j, 0L, n10.d(4294931026L), j, j, 0L, um5Var, 2147477199);
            long jD2 = n10.d(4281545523L);
            long jB = n43.B(um5Var, 14);
            g95 g95Var = g95.e;
            c7d c7dVar = new c7d(jD2, jB, g95Var, 0L, 0L, (lpb) null, 5, 0L, (mx9) null, (ri7) null, 16744440);
            int i7 = (i6 & 14) ^ 6;
            boolean z8 = (i7 > 4 && um5Var.h(bVar)) || (i6 & 6) == 4;
            Object objO7 = um5Var.O();
            if (z8) {
                obj = obj3;
            } else {
                obj = obj3;
                if (objO7 == obj) {
                }
                obj2 = obj;
                lzb.g(str3, (Function1) objO7, el8VarA3, false, c7dVar, null, null, null, false, 0, null, lzb.f, null, null, y3dVarC, null, um5Var, 0, 24576, 376792);
                el8 el8VarA4 = wa1Var.a(n10.b0(bzb.p(bzb.s(bzb.g(n10.s(zk3.d((ee3) um5Var.j(d84Var), (((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f, n10.d0(bl8Var, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 43) / 375.0f), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 50) / 375.0f), 3)), n10.b(452948562), giaVar), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f))), 3), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 2), kd6.k);
                str = ((qha) mw8VarA.getValue()).a;
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                c6d.a(z8.j(length, "/300"), el8VarA4, n10.d(4294931026L), (rk0) null, 0L, (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262136);
                um5Var.p(true);
                ka1.a(l62.a(bzb.e(bl8Var, 1.0f)), um5Var, 0);
                el8 el8VarD0 = n10.d0(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f), 7);
                if (((qha) mw8VarA.getValue()).b != 0) {
                    z = true;
                } else {
                    z = false;
                }
                androidx.compose.animation.a.f(m62.a, z, el8VarD0, l.g((ky4) null, 3).a(l.r((rid) null, (Function1) null, 3)), (el4) null, (String) null, t23.A(1178275626, new hv1(mw8VarA, 6), um5Var), um5Var, 1575942, 24);
                el8 el8VarG2 = bzb.g(n10.d0(bl8Var, 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 7), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 99) / 375.0f));
                o11 o11Var2 = kd6.g;
                p68 p68VarC2 = ka1.c(o11Var2, false);
                int iHashCode3 = Long.hashCode(um5Var.T);
                oq9 oq9VarL3 = um5Var.l();
                el8 el8VarA5 = rja.A(um5Var, el8VarG2);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(kw3Var);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, p68VarC2, q62Var);
                ep.P(um5Var, oq9VarL3, q62Var2);
                z8.v(iHashCode3, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA5, q62Var4);
                o4b o4bVarA = n4b.a(y00.a, kd6.l, um5Var, 0);
                int iHashCode4 = Long.hashCode(um5Var.T);
                oq9 oq9VarL4 = um5Var.l();
                el8 el8VarA6 = rja.A(um5Var, bl8Var);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(kw3Var);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, o4bVarA, q62Var);
                ep.P(um5Var, oq9VarL4, q62Var2);
                z8.v(iHashCode4, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA6, q62Var4);
                if (((qha) mw8VarA.getValue()).b != 0 || ((qha) mw8VarA.getValue()).b == 1) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                wh4 wh4VarG = l.g((ky4) null, 3);
                objO = um5Var.O();
                if (objO == obj2) {
                    objO = new haa(4);
                    um5Var.k0(objO);
                }
                wh4 wh4VarA = wh4VarG.a(l.p(1, (Function1) objO));
                androidx.compose.runtime.internal.a aVarA = t23.A(896052616, new l5e(1, function1), um5Var);
                q4b q4bVar = q4b.a;
                androidx.compose.animation.a.i(q4bVar, z2, (el8) null, wh4VarA, (el4) null, (String) null, aVarA, um5Var, 1575942, 26);
                ka1.a(bzb.g(bzb.n(bl8Var, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 168) / 375.0f)), ((ee3) um5Var.j(d84Var)).n0(((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels / 375.0f)), um5Var, 0);
                if (((qha) mw8VarA.getValue()).b != 0 || ((qha) mw8VarA.getValue()).b == 1) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                androidx.compose.animation.a.i(q4bVar, z3, (el8) null, l.g((ky4) null, 3).a(l.p(3, (Function1) null)), (el4) null, (String) null, t23.A(929718065, new l5e(2, function2), um5Var), um5Var, 1575942, 26);
                um5Var.p(true);
                el8 el8VarL = bzb.l(bl8Var, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 100) / 375.0f));
                zC = um5Var.c(fA) | um5Var.f(mw8VarA);
                objO2 = um5Var.O();
                if (zC || objO2 == obj2) {
                    objO2 = new ku1(fA, 2, mw8VarA);
                    um5Var.k0(objO2);
                }
                el8 el8VarB = zk6.B(el8VarL, (Function1) objO2);
                if ((i6 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO3 = um5Var.O();
                if (z4 || objO3 == obj2) {
                    objO3 = new nga(3, function0);
                    um5Var.k0(objO3);
                }
                el8 el8VarH0 = wt6.h0(el8VarB, (Function0) objO3, um5Var, 0);
                p68 p68VarC3 = ka1.c(o11Var2, false);
                int iHashCode5 = Long.hashCode(um5Var.T);
                oq9 oq9VarL5 = um5Var.l();
                el8 el8VarA7 = rja.A(um5Var, el8VarH0);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(kw3Var);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, p68VarC3, q62Var);
                ep.P(um5Var, oq9VarL5, q62Var2);
                z8.v(iHashCode5, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA7, q62Var4);
                Integer numValueOf2 = Integer.valueOf(((qha) mw8VarA.getValue()).b);
                objO4 = um5Var.O();
                if (objO4 == obj2) {
                    objO4 = new haa(5);
                    um5Var.k0(objO4);
                }
                androidx.compose.animation.a.b(numValueOf2, (el8) null, (Function1) objO4, (wl) null, "animated content", (Function1) null, lzb.g, um5Var, 1597824, 42);
                um5Var.p(true);
                um5Var.p(true);
                el8 el8VarP = bzb.p(bzb.e(n10.d0(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 112) / 375.0f), 7), 1.0f), 3);
                bVar2 = bVar;
                z5 = (i7 <= 4 && um5Var.h(bVar2)) || (i6 & 6) == 4;
                objO5 = um5Var.O();
                if (z5 || objO5 == obj2) {
                    objO5 = new qu9(bVar2, 9);
                    um5Var.k0(objO5);
                }
                el8 el8VarH1 = wt6.h0(el8VarP, (Function0) objO5, um5Var, 0);
                i3 = ((qha) mw8VarA.getValue()).b;
                if (i3 == 1) {
                    i5 = R.string.record_voice_state2;
                } else if (i3 == 2) {
                    i5 = R.string.record_voice_state3;
                } else {
                    if (i3 == 4) {
                        i5 = R.string.record_voice_state4;
                    } else {
                        i4 = 3;
                        if (i3 == 3) {
                            i5 = R.string.record_voice_state5;
                        } else {
                            i5 = R.string.record_voice_state1;
                        }
                    }
                    c6d.a(rja.H(um5Var, i5), el8VarH1, n10.d(4291471271L), (rk0) null, n43.B(um5Var, 14), (c95) null, g95Var, 0L, (n3d) null, new h2d(i4), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
                    um5Var = um5Var;
                    um5Var.p(true);
                }
                i4 = 3;
                c6d.a(rja.H(um5Var, i5), el8VarH1, n10.d(4291471271L), (rk0) null, n43.B(um5Var, 14), (c95) null, g95Var, 0L, (n3d) null, new h2d(i4), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
                um5Var = um5Var;
                um5Var.p(true);
            }
            objO7 = new z9a(bVar, 6);
            um5Var.k0(objO7);
            obj2 = obj;
            lzb.g(str3, (Function1) objO7, el8VarA3, false, c7dVar, null, null, null, false, 0, null, lzb.f, null, null, y3dVarC, null, um5Var, 0, 24576, 376792);
            el8 el8VarA8 = wa1Var.a(n10.b0(bzb.p(bzb.s(bzb.g(n10.s(zk3.d((ee3) um5Var.j(d84Var), (((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f, n10.d0(bl8Var, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 43) / 375.0f), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 50) / 375.0f), 3)), n10.b(452948562), giaVar), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f))), 3), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 2), kd6.k);
            str = ((qha) mw8VarA.getValue()).a;
            if (str != null) {
                length = str.length();
            } else {
                length = 0;
            }
            c6d.a(z8.j(length, "/300"), el8VarA8, n10.d(4294931026L), (rk0) null, 0L, (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262136);
            um5Var.p(true);
            ka1.a(l62.a(bzb.e(bl8Var, 1.0f)), um5Var, 0);
            el8 el8VarD1 = n10.d0(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f), 7);
            if (((qha) mw8VarA.getValue()).b != 0) {
                z = true;
            } else {
                z = false;
            }
            androidx.compose.animation.a.f(m62.a, z, el8VarD1, l.g((ky4) null, 3).a(l.r((rid) null, (Function1) null, 3)), (el4) null, (String) null, t23.A(1178275626, new hv1(mw8VarA, 6), um5Var), um5Var, 1575942, 24);
            el8 el8VarG3 = bzb.g(n10.d0(bl8Var, 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 7), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 99) / 375.0f));
            o11 o11Var3 = kd6.g;
            p68 p68VarC4 = ka1.c(o11Var3, false);
            int iHashCode6 = Long.hashCode(um5Var.T);
            oq9 oq9VarL6 = um5Var.l();
            el8 el8VarA9 = rja.A(um5Var, el8VarG3);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC4, q62Var);
            ep.P(um5Var, oq9VarL6, q62Var2);
            z8.v(iHashCode6, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA9, q62Var4);
            o4b o4bVarA2 = n4b.a(y00.a, kd6.l, um5Var, 0);
            int iHashCode7 = Long.hashCode(um5Var.T);
            oq9 oq9VarL7 = um5Var.l();
            el8 el8VarA10 = rja.A(um5Var, bl8Var);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA2, q62Var);
            ep.P(um5Var, oq9VarL7, q62Var2);
            z8.v(iHashCode7, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA10, q62Var4);
            if (((qha) mw8VarA.getValue()).b != 0) {
                z2 = false;
            } else {
                z2 = false;
            }
            wh4 wh4VarG2 = l.g((ky4) null, 3);
            objO = um5Var.O();
            if (objO == obj2) {
                objO = new haa(4);
                um5Var.k0(objO);
            }
            wh4 wh4VarA2 = wh4VarG2.a(l.p(1, (Function1) objO));
            androidx.compose.runtime.internal.a aVarA2 = t23.A(896052616, new l5e(1, function1), um5Var);
            q4b q4bVar2 = q4b.a;
            androidx.compose.animation.a.i(q4bVar2, z2, (el8) null, wh4VarA2, (el4) null, (String) null, aVarA2, um5Var, 1575942, 26);
            ka1.a(bzb.g(bzb.n(bl8Var, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 168) / 375.0f)), ((ee3) um5Var.j(d84Var)).n0(((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels / 375.0f)), um5Var, 0);
            if (((qha) mw8VarA.getValue()).b != 0) {
                z3 = false;
            } else {
                z3 = false;
            }
            androidx.compose.animation.a.i(q4bVar2, z3, (el8) null, l.g((ky4) null, 3).a(l.p(3, (Function1) null)), (el4) null, (String) null, t23.A(929718065, new l5e(2, function2), um5Var), um5Var, 1575942, 26);
            um5Var.p(true);
            el8 el8VarL2 = bzb.l(bl8Var, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 100) / 375.0f));
            zC = um5Var.c(fA) | um5Var.f(mw8VarA);
            objO2 = um5Var.O();
            if (zC) {
                objO2 = new ku1(fA, 2, mw8VarA);
                um5Var.k0(objO2);
            } else {
                objO2 = new ku1(fA, 2, mw8VarA);
                um5Var.k0(objO2);
            }
            el8 el8VarB2 = zk6.B(el8VarL2, (Function1) objO2);
            if ((i6 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objO3 = um5Var.O();
            if (z4) {
                objO3 = new nga(3, function0);
                um5Var.k0(objO3);
            } else {
                objO3 = new nga(3, function0);
                um5Var.k0(objO3);
            }
            el8 el8VarH2 = wt6.h0(el8VarB2, (Function0) objO3, um5Var, 0);
            p68 p68VarC5 = ka1.c(o11Var3, false);
            int iHashCode8 = Long.hashCode(um5Var.T);
            oq9 oq9VarL8 = um5Var.l();
            el8 el8VarA11 = rja.A(um5Var, el8VarH2);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC5, q62Var);
            ep.P(um5Var, oq9VarL8, q62Var2);
            z8.v(iHashCode8, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA11, q62Var4);
            Integer numValueOf3 = Integer.valueOf(((qha) mw8VarA.getValue()).b);
            objO4 = um5Var.O();
            if (objO4 == obj2) {
                objO4 = new haa(5);
                um5Var.k0(objO4);
            }
            androidx.compose.animation.a.b(numValueOf3, (el8) null, (Function1) objO4, (wl) null, "animated content", (Function1) null, lzb.g, um5Var, 1597824, 42);
            um5Var.p(true);
            um5Var.p(true);
            el8 el8VarP2 = bzb.p(bzb.e(n10.d0(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 112) / 375.0f), 7), 1.0f), 3);
            bVar2 = bVar;
            if (i7 <= 4) {
            }
            objO5 = um5Var.O();
            if (z5) {
                objO5 = new qu9(bVar2, 9);
                um5Var.k0(objO5);
            } else {
                objO5 = new qu9(bVar2, 9);
                um5Var.k0(objO5);
            }
            el8 el8VarH3 = wt6.h0(el8VarP2, (Function0) objO5, um5Var, 0);
            i3 = ((qha) mw8VarA.getValue()).b;
            if (i3 == 1) {
                i5 = R.string.record_voice_state2;
            } else if (i3 == 2) {
                i5 = R.string.record_voice_state3;
            } else {
                if (i3 == 4) {
                    i5 = R.string.record_voice_state4;
                } else {
                    i4 = 3;
                    if (i3 == 3) {
                        i5 = R.string.record_voice_state5;
                    } else {
                        i5 = R.string.record_voice_state1;
                    }
                }
                c6d.a(rja.H(um5Var, i5), el8VarH3, n10.d(4291471271L), (rk0) null, n43.B(um5Var, 14), (c95) null, g95Var, 0L, (n3d) null, new h2d(i4), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
                um5Var = um5Var;
                um5Var.p(true);
            }
            i4 = 3;
            c6d.a(rja.H(um5Var, i5), el8VarH3, n10.d(4291471271L), (rk0) null, n43.B(um5Var, 14), (c95) null, g95Var, 0L, (n3d) null, new h2d(i4), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
            um5Var = um5Var;
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new nc(this, bVar2, function0, function1, function2, i);
        }
    }

    public final com.wooya.mobile.ui.me.user.viewmodel.b R0() {
        return (com.wooya.mobile.ui.me.user.viewmodel.b) this.d.getValue();
    }

    public final boolean X0() {
        if (((qha) R0().f.a.getValue()).b == 0) {
            return false;
        }
        com.wooya.mobile.ui.me.user.viewmodel.b bVarR0 = R0();
        if (((qha) bVarR0.e.getValue()).b == 1) {
            try {
                wp9 wp9Var = bVarR0.c;
                AudioRecord audioRecord = (AudioRecord) wp9Var.c;
                if (audioRecord != null) {
                    audioRecord.stop();
                }
                AudioRecord audioRecord2 = (AudioRecord) wp9Var.c;
                if (audioRecord2 != null) {
                    audioRecord2.release();
                }
                bVarR0.i = (System.currentTimeMillis() - bVarR0.j) + bVarR0.i;
                bVarR0.j = System.currentTimeMillis();
                nq6 nq6Var = bVarR0.g;
                if (nq6Var != null) {
                    nq6Var.cancel((CancellationException) null);
                }
            } catch (Exception unused) {
            }
        }
        getDialogManager().k(UiStateKt.toastDefault, getString(R.string.record_voice_tip4), getString(R.string.confirm), getString(R.string.cancel), (String) null, false, new cu8(this, 14));
        return true;
    }

    public final void d4() {
        setResult(-1);
        finish();
    }

    public final boolean handleBack() {
        if (X0()) {
            return true;
        }
        return super.handleBack();
    }

    public final boolean needMarginBottomBar() {
        return false;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kb2.a(this, new androidx.compose.runtime.internal.a(468843628, true, new dz7(this, 14)));
    }

    public final void onDestroy() {
        com.wooya.mobile.ui.me.user.viewmodel.b bVarR0 = R0();
        try {
            MediaPlayer mediaPlayer = bVarR0.b;
            if (mediaPlayer != null) {
                mediaPlayer.release();
                Unit unit = Unit.a;
            }
        } catch (Exception unused) {
            Unit unit2 = Unit.a;
        }
        try {
            wp9 wp9Var = bVarR0.c;
            AudioRecord audioRecord = (AudioRecord) wp9Var.c;
            if (audioRecord != null) {
                wp9Var.b = false;
                audioRecord.stop();
                audioRecord.release();
                wp9Var.c = null;
            }
        } catch (Exception unused2) {
        }
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}