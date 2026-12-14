package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.runtime.j;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.family.FamilyTaskInfo;
import com.tongdaxing.xchat_core.family.FamilyTaskInfoRankBean;
import com.tongdaxing.xchat_core.family.FamilyTaskTopUserInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import defpackage.bs2;
import defpackage.du4;
import defpackage.et4;
import defpackage.eu;
import defpackage.gs7;
import defpackage.gt4;
import defpackage.hc;
import defpackage.is2;
import defpackage.sq2;
import defpackage.st4;
import defpackage.up;
import defpackage.ut4;
import defpackage.vt4;
import defpackage.wt4;
import defpackage.xt4;
import io.agora.rtc2.internal.AudioRoutingController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class FamilyTaskDialog extends BaseComposeBottomSheetDialogFragment {
    public final ta7 d = kotlin.a.b(new st4(this, 0));
    public final List e = y42.h(new Integer[]{2, 3, 5, 7, 12, 16, 20, 45});
    public final List f = y42.h(new Integer[]{1, 2, 5, 7, 10, 15, 20, 28});
    public com.wooya.mobile.ui.family.viewmodel.b g;

    public static final xt4 X6(mw8 mw8Var) {
        return (xt4) mw8Var.getValue();
    }

    public static final boolean Y6(u7c u7cVar) {
        return ((Boolean) u7cVar.getValue()).booleanValue();
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(862538411);
        int i2 = (um5Var.h(this) ? 4 : 2) | i;
        int i3 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            com.wooya.mobile.ui.family.viewmodel.b bVar = (com.wooya.mobile.ui.family.viewmodel.b) dl6.W(dka.a.b(com.wooya.mobile.ui.family.viewmodel.b.class), qdeVarA, (lde) null, lff.u(qdeVarA), um5Var);
            this.g = bVar;
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            if (zH || objO == id2.a) {
                objO = new sq2(this, 25);
                um5Var.k0(objO);
            }
            W6(bVar, (Function1) objO, um5Var, ((i2 << 6) & 896) | 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(this, i, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x0de4  */
    /* JADX WARN: Code duplicated, block: B:173:0x0deb  */
    /* JADX WARN: Code duplicated, block: B:177:0x0e1d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0e79  */
    /* JADX WARN: Code duplicated, block: B:223:0x124e  */
    /* JADX WARN: Code duplicated, block: B:226:0x127f  */
    /* JADX WARN: Code duplicated, block: B:227:0x1283  */
    /* JADX WARN: Code duplicated, block: B:233:0x12a5  */
    public final void W6(com.wooya.mobile.ui.family.viewmodel.b bVar, Function1 function1, kd2 kd2Var, int i) {
        final com.wooya.mobile.ui.family.viewmodel.b bVar2;
        bl8 bl8Var;
        Object obj;
        mw8 mw8Var;
        String strValueOf;
        String strValueOf2;
        final mw8 mw8Var2;
        final np2 np2Var;
        kd2 kd2Var2;
        FamilyTaskDialog familyTaskDialog;
        boolean z;
        boolean z2;
        Object objO;
        FamilyTaskInfo familyTaskInfo;
        int i2;
        Object familyTaskDialog$FamilyTaskDialogScreen$4$3$2$1$3$1;
        com.wooya.mobile.ui.family.viewmodel.b bVar3;
        int i3;
        boolean zH;
        Object objO2;
        String str;
        Object obj2;
        Map<String, Integer> taskInfo;
        Integer num;
        Object obj3;
        FamilyTaskInfoRankBean rank;
        m11 m11Var = kd6.p;
        o11 o11Var = kd6.d;
        s30 s30Var = y00.c;
        q62 q62Var = e08.g;
        q62 q62Var2 = e08.j;
        q62 q62Var3 = e08.h;
        q62 q62Var4 = e08.i;
        kd2 kd2Var3 = (um5) kd2Var;
        kd2Var3.c0(1767294817);
        int i4 = (i & 6) == 0 ? ((i & 8) == 0 ? kd2Var3.f(bVar) : kd2Var3.h(bVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= kd2Var3.h(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= kd2Var3.h(this) ? 256 : 128;
        }
        if (kd2Var3.R(i4 & 1, (i4 & 147) != 146)) {
            kd2Var3.W();
            if ((i & 1) != 0 && !kd2Var3.A()) {
                kd2Var3.U();
            }
            kd2Var3.q();
            Object objO3 = kd2Var3.O();
            Object obj4 = id2.a;
            if (objO3 == obj4) {
                objO3 = y00.s(CoroutineThread.INSTANCE.getViewDispatcher(), kd2Var3);
                kd2Var3.k0(objO3);
            }
            np2 np2Var2 = (np2) objO3;
            mw8 mw8VarA = j.a(bVar.c, kd2Var3);
            final gfb gfbVarO0 = a10.O0(kd2Var3);
            int i5 = i4;
            Object objO4 = kd2Var3.O();
            if (objO4 == obj4) {
                objO4 = n2c.b(new ut4(gfbVarO0, 0));
                kd2Var3.k0(objO4);
            }
            if (Y6((u7c) objO4)) {
                kd2Var3.a0(1771270107);
                Unit unit = Unit.a;
                boolean z3 = (i5 & 112) == 32;
                Object objO5 = kd2Var3.O();
                if (z3 || objO5 == obj4) {
                    objO5 = new FamilyTaskDialog$FamilyTaskDialogScreen$2$1(function1, null);
                    kd2Var3.k0(objO5);
                }
                y00.e(kd2Var3, unit, (Function2) objO5);
                kd2Var3.s();
            } else {
                kd2Var3.a0(1771377274);
                Unit unit2 = Unit.a;
                boolean z4 = (i5 & 112) == 32;
                Object objO6 = kd2Var3.O();
                if (z4 || objO6 == obj4) {
                    objO6 = new FamilyTaskDialog$FamilyTaskDialogScreen$3$1(function1, null);
                    kd2Var3.k0(objO6);
                }
                y00.e(kd2Var3, unit2, (Function2) objO6);
                kd2Var3.s();
            }
            bl8 bl8Var2 = bl8.a;
            el8 el8VarF = bzb.f(bl8Var2);
            d84 d84Var = fp.b;
            float f = (((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 700) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarG = bzb.g(el8VarF, ((ee3) kd2Var3.j(d84Var2)).n0(f));
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY = kd2Var3.y();
            el8 el8VarA = rja.A(kd2Var3, el8VarG);
            boolean zB = gs7.B(uc2.r0, kd2Var3);
            kw3 kw3Var = d67.T;
            if (zB) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, p68VarC, q62Var4);
            ep.P(kd2Var3, oq9VarY, q62Var3);
            z8.v(iHashCode, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA, q62Var);
            el8 el8VarD0 = n10.d0(bzb.f(bl8Var2), 0.0f, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 0.0f, 13);
            m11 m11Var2 = kd6.o;
            k62 k62VarA = i62.a(s30Var, m11Var2, kd2Var3, 0);
            int iHashCode2 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY2 = kd2Var3.y();
            el8 el8VarA2 = rja.A(kd2Var3, el8VarD0);
            kd2Var3.e0();
            if (kd2Var3.C()) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, k62VarA, q62Var4);
            ep.P(kd2Var3, oq9VarY2, q62Var3);
            z8.v(iHashCode2, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA2, q62Var);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_family_task_bg, kd2Var3, 0);
            el8 el8VarL = bzb.l(bl8Var2, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 375) / 375.0f));
            ic4 ic4Var = km2.g;
            n10.f(aVarE0, (String) null, el8VarL, (wl) null, ic4Var, 0.0f, (m52) null, kd2Var3, 24632, 104);
            ka1.a(n10.t(n10.d(4279894272L), l62.a(bzb.f(bl8Var2))), kd2Var3, 0);
            kd2Var3.r();
            androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(R.mipmap.ic_family_task_close, kd2Var3, 0);
            el8 el8VarD1 = n10.d0(bl8Var2, 0.0f, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 9);
            o11 o11Var2 = kd6.e;
            wa1 wa1Var = wa1.a;
            el8 el8VarL2 = bzb.l(wa1Var.a(el8VarD1, o11Var2), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f));
            boolean zH2 = kd2Var3.h(this);
            Object objO7 = kd2Var3.O();
            if (zH2 || objO7 == obj4) {
                objO7 = new st4(this, 1);
                kd2Var3.k0(objO7);
            }
            n10.f(aVarE1, (String) null, ml2.m(el8VarL2, false, (String) null, (Function0) objO7, 15), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var3, 24632, 104);
            n10.f(n10.e0(R.mipmap.ic_family_task_head_bg, kd2Var3, 0), (String) null, bzb.m(wa1Var.a(bl8Var2, o11Var), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 218) / 375.0f), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 64) / 375.0f)), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var3, 24632, 104);
            String strH = rja.H(kd2Var3, R.string.family_fighting_mission);
            el8 el8VarC = t52.c((ee3) kd2Var3.j(d84Var2), (((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 140) / 375.0f, n10.d0(wa1Var.a(bl8Var2, o11Var), 0.0f, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 36) / 375.0f), 0.0f, 0.0f, 13));
            long jB = n43.B(kd2Var3, 16);
            xi7 xi7VarL = rs7.l(y42.h(new k52[]{k52.a(n10.d(4294899846L)), k52.a(n10.d(4294952256L))}));
            g95 g95Var = g95.h;
            c6d.a(strH, el8VarC, 0L, (rk0) null, jB, (c95) null, (g95) null, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 1, 0, new c7d(xi7VarL, 0L, g95Var, (h85) null, (s5d) null, (lpb) null, 0L, (mx9) null, 33554422), kd2Var3, 0, 12607488, 113644);
            el8 el8VarD2 = n10.d0(bzb.f(bl8Var2), 0.0f, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 82) / 375.0f), 0.0f, 0.0f, 13);
            k62 k62VarA2 = i62.a(s30Var, m11Var, kd2Var3, 48);
            int iHashCode3 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY3 = kd2Var3.y();
            el8 el8VarA3 = rja.A(kd2Var3, el8VarD2);
            kd2Var3.e0();
            if (kd2Var3.C()) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, k62VarA2, q62Var4);
            ep.P(kd2Var3, oq9VarY3, q62Var3);
            z8.v(iHashCode3, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA3, q62Var);
            el8 el8VarH = wt6.H(bzb.m(bl8Var2, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 343) / 375.0f), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 131) / 375.0f)), R.mipmap.ic_family_task_info_bg, (Integer) null, kd2Var3, 2);
            k62 k62VarA3 = i62.a(s30Var, m11Var2, kd2Var3, 0);
            int iHashCode4 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY4 = kd2Var3.y();
            el8 el8VarA4 = rja.A(kd2Var3, el8VarH);
            kd2Var3.e0();
            if (kd2Var3.C()) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, k62VarA3, q62Var4);
            ep.P(kd2Var3, oq9VarY4, q62Var3);
            z8.v(iHashCode4, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA4, q62Var);
            c6d.a(rja.H(kd2Var3, R.string.family_fighting_month), n10.d0(bl8Var2, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f), 0.0f, 0.0f, 12), 0L, (rk0) null, n43.B(kd2Var3, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(rs7.l(y42.h(new k52[]{k52.a(n10.d(4294899846L)), k52.a(n10.d(4294952256L))})), 0L, g95Var, (h85) null, (s5d) null, (lpb) null, 0L, (mx9) null, 33554422), kd2Var3, 0, 12582912, 131052);
            FamilyTaskInfo familyTaskInfo2 = X6(mw8VarA).a;
            List<FamilyTaskTopUserInfo> rankVoList = (familyTaskInfo2 == null || (rank = familyTaskInfo2.getRank()) == null) ? null : rank.getRankVoList();
            if (rankVoList == null || rankVoList.isEmpty()) {
                kd2Var3.a0(1513126261);
                bl8Var = bl8Var2;
                obj = obj4;
                el8 el8VarG2 = bzb.g(bzb.f(n10.d0(bl8Var2, 0.0f, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 0.0f, 13)), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 80) / 375.0f));
                p68 p68VarC2 = ka1.c(kd6.g, false);
                int iHashCode5 = Long.hashCode(t23.p(kd2Var3));
                mw8Var = mw8VarA;
                oq9 oq9VarY5 = kd2Var3.y();
                el8 el8VarA5 = rja.A(kd2Var3, el8VarG2);
                kd2Var3.e0();
                if (kd2Var3.C()) {
                    kd2Var3.k(kw3Var);
                } else {
                    kd2Var3.n0();
                }
                ep.P(kd2Var3, p68VarC2, q62Var4);
                ep.P(kd2Var3, oq9VarY5, q62Var3);
                z8.v(iHashCode5, kd2Var3, q62Var2, kd2Var3);
                ep.P(kd2Var3, el8VarA5, q62Var);
                c6d.a(rja.H(kd2Var3, R.string.family_fighting_month_none), (el8) null, n10.d(4292788383L), (rk0) null, n43.B(kd2Var3, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var3, 384, 0, 262122);
                kd2Var3.r();
                kd2Var3.s();
            } else {
                kd2Var3.a0(1513840811);
                el8 el8VarF2 = bzb.f(n10.d0(bl8Var2, 0.0f, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 0.0f, 13));
                v30 v30Var = new v30(((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), new kn(25));
                boolean zF = kd2Var3.f(mw8VarA) | kd2Var3.h(this);
                Object objO8 = kd2Var3.O();
                if (zF) {
                    obj3 = obj4;
                } else {
                    obj3 = obj4;
                    if (objO8 == obj3) {
                    }
                    j6f.b(el8VarF2, (androidx.compose.foundation.lazy.b) null, (oj9) null, v30Var, (n11) null, (b25) null, false, (androidx.compose.foundation.c) null, (Function1) objO8, kd2Var3, 0, 494);
                    kd2Var3.s();
                    mw8Var = mw8VarA;
                    obj = obj3;
                    bl8Var = bl8Var2;
                }
                objO8 = new vt4(mw8VarA, this);
                kd2Var3.k0(objO8);
                j6f.b(el8VarF2, (androidx.compose.foundation.lazy.b) null, (oj9) null, v30Var, (n11) null, (b25) null, false, (androidx.compose.foundation.c) null, (Function1) objO8, kd2Var3, 0, 494);
                kd2Var3.s();
                mw8Var = mw8VarA;
                obj = obj3;
                bl8Var = bl8Var2;
            }
            kd2Var3.r();
            gs7.r((ee3) kd2Var3.j(d84Var2), (((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f, bl8Var, kd2Var3, 0);
            bl8 bl8Var3 = bl8Var;
            el8 el8VarH2 = wt6.H(l62.a(bzb.n(n10.d0(bl8Var3, 0.0f, 0.0f, 0.0f, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f), 7), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 343) / 375.0f))), R.mipmap.ic_family_task_info_bg, (Integer) null, kd2Var3, 2);
            k62 k62VarA4 = i62.a(s30Var, m11Var2, kd2Var3, 0);
            int iHashCode6 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY6 = kd2Var3.y();
            el8 el8VarA6 = rja.A(kd2Var3, el8VarH2);
            kd2Var3.e0();
            if (kd2Var3.C()) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, k62VarA4, q62Var4);
            ep.P(kd2Var3, oq9VarY6, q62Var3);
            z8.v(iHashCode6, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA6, q62Var);
            el8 el8VarD3 = a10.d1(l62.a(bzb.f(bl8Var3)), gfbVarO0);
            k62 k62VarA5 = i62.a(s30Var, m11Var2, kd2Var3, 0);
            int iHashCode7 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY7 = kd2Var3.y();
            el8 el8VarA7 = rja.A(kd2Var3, el8VarD3);
            kd2Var3.e0();
            if (kd2Var3.C()) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, k62VarA5, q62Var4);
            ep.P(kd2Var3, oq9VarY7, q62Var3);
            z8.v(iHashCode7, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA7, q62Var);
            c6d.a(rja.H(kd2Var3, R.string.family_fighting_me), n10.d0(bl8Var3, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f), 0.0f, 0.0f, 12), 0L, (rk0) null, n43.B(kd2Var3, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(rs7.l(y42.h(new k52[]{k52.a(n10.d(4294899846L)), k52.a(n10.d(4294952256L))})), 0L, g95Var, (h85) null, (s5d) null, (lpb) null, 0L, (mx9) null, 33554422), kd2Var3, 0, 12582912, 131052);
            int i6 = 12;
            el8 el8VarD = t52.d((ee3) kd2Var3.j(d84Var2), (((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.m(t52.b(m11Var, n10.d0(bl8Var3, 0.0f, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13)), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 311) / 375.0f), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 72) / 375.0f)), n10.b(855638016));
            k62 k62VarA6 = i62.a(s30Var, m11Var2, kd2Var3, 0);
            int iHashCode8 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY8 = kd2Var3.y();
            el8 el8VarA8 = rja.A(kd2Var3, el8VarD);
            kd2Var3.e0();
            if (kd2Var3.C()) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, k62VarA6, q62Var4);
            ep.P(kd2Var3, oq9VarY8, q62Var3);
            z8.v(iHashCode8, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA8, q62Var);
            el8 el8VarD4 = n10.d0(bl8Var3, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 12);
            n11 n11Var = kd6.m;
            t30 t30Var = y00.a;
            o4b o4bVarA = n4b.a(t30Var, n11Var, kd2Var3, 48);
            int iHashCode9 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY9 = kd2Var3.y();
            el8 el8VarA9 = rja.A(kd2Var3, el8VarD4);
            kd2Var3.e0();
            if (kd2Var3.C()) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, o4bVarA, q62Var4);
            ep.P(kd2Var3, oq9VarY9, q62Var3);
            z8.v(iHashCode9, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA9, q62Var);
            n10.f(n10.e0(R.mipmap.ic_family_task_month_power, kd2Var3, 0), (String) null, bzb.l(bl8Var3, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f)), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var3, 24632, 104);
            el8 el8VarD5 = n10.d0(bl8Var3, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
            FamilyTaskInfo familyTaskInfo3 = X6(mw8Var).a;
            String str2 = UiStateKt.toastDefault;
            if (familyTaskInfo3 == null || (strValueOf = String.valueOf((int) familyTaskInfo3.getMonthPowerValue())) == null) {
                strValueOf = UiStateKt.toastDefault;
            }
            c6d.a(rja.G(R.string.family_fighting_month_now, new Object[]{strValueOf}, kd2Var3), el8VarD5, n10.d(4292788383L), (rk0) null, n43.B(kd2Var3, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var3, 384, 0, 262120);
            kd2Var3.r();
            el8 el8VarD6 = n10.d0(bl8Var3, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 12);
            char c = '0';
            o4b o4bVarA2 = n4b.a(t30Var, n11Var, kd2Var3, 48);
            int iHashCode10 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY10 = kd2Var3.y();
            el8 el8VarA10 = rja.A(kd2Var3, el8VarD6);
            kd2Var3.e0();
            if (kd2Var3.C()) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, o4bVarA2, q62Var4);
            ep.P(kd2Var3, oq9VarY10, q62Var3);
            z8.v(iHashCode10, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA10, q62Var);
            n10.f(n10.e0(R.mipmap.ic_family_task_all_power, kd2Var3, 0), (String) null, bzb.l(bl8Var3, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f)), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var3, 24632, 104);
            el8 el8VarD7 = n10.d0(bl8Var3, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
            FamilyTaskInfo familyTaskInfo4 = X6(mw8Var).a;
            if (familyTaskInfo4 == null || (strValueOf2 = String.valueOf((int) familyTaskInfo4.getPowerValue())) == null) {
                strValueOf2 = UiStateKt.toastDefault;
            }
            c6d.a(rja.G(R.string.family_fighting_all, new Object[]{strValueOf2}, kd2Var3), el8VarD7, n10.d(4292788383L), (rk0) null, n43.B(kd2Var3, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var3, 384, 0, 262120);
            kd2Var3.r();
            kd2Var3.r();
            char c2 = 16;
            c6d.a(rja.H(kd2Var3, R.string.family_fighting_update), n10.d0(bl8Var3, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 12), 0L, (rk0) null, n43.B(kd2Var3, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(rs7.l(y42.h(new k52[]{k52.a(n10.d(4294899846L)), k52.a(n10.d(4294952256L))})), 0L, g95Var, (h85) null, (s5d) null, (lpb) null, 0L, (mx9) null, 33554422), kd2Var3, 0, 12582912, 131052);
            el8 el8VarN = bzb.n(t52.b(m11Var, n10.d0(bl8Var3, 0.0f, ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13)), ((ee3) kd2Var3.j(d84Var2)).n0((((Context) kd2Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 311) / 375.0f));
            int i7 = 0;
            k62 k62VarA7 = i62.a(s30Var, m11Var2, kd2Var3, 0);
            int iHashCode11 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY11 = kd2Var3.y();
            el8 el8VarA11 = rja.A(kd2Var3, el8VarN);
            kd2Var3.e0();
            if (kd2Var3.C()) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, k62VarA7, q62Var4);
            ep.P(kd2Var3, oq9VarY11, q62Var3);
            z8.v(iHashCode11, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA11, q62Var);
            kd2Var3.a0(2131592538);
            int i8 = 0;
            for (int i9 = 4; i8 < i9; i9 = 4) {
                int i10 = i8 + 1;
                String strValueOf3 = String.valueOf(i10);
                FamilyTaskInfo familyTaskInfo5 = X6(mw8Var).a;
                int iIntValue = (familyTaskInfo5 == null || (taskInfo = familyTaskInfo5.getTaskInfo()) == null || (num = (Integer) taskInfo.get(String.valueOf(i10))) == null) ? i7 : num.intValue();
                mw8 mw8Var3 = mw8Var;
                boolean zD = kd2Var3.d(i8) | kd2Var3.f(mw8Var3);
                if (((i5 & 14) ^ 6) > 4) {
                    bVar3 = bVar;
                    if (kd2Var3.h(bVar3)) {
                        i3 = iIntValue;
                    }
                    zH = zD | z | kd2Var3.h(this);
                    objO2 = kd2Var3.O();
                    if (zH) {
                        str = strValueOf3;
                        obj2 = obj;
                    } else {
                        str = strValueOf3;
                        obj2 = obj;
                        if (objO2 == obj2) {
                        }
                        Function0 function0 = (Function0) objO2;
                        mw8Var = mw8Var3;
                        String str3 = str2;
                        q62 q62Var5 = q62Var3;
                        char c3 = c2;
                        np2 np2Var3 = np2Var2;
                        int i11 = i3;
                        q62 q62Var6 = q62Var2;
                        int i12 = i6;
                        Object obj5 = obj2;
                        q62 q62Var7 = q62Var;
                        a7(i11, (i5 << 3) & 7168, kd2Var3, str, function0);
                        if (i8 < 3) {
                            kd2Var3.a0(858889301);
                            d84 d84Var3 = fp.b;
                            float f2 = (((Context) kd2Var3.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 311) / 375.0f;
                            d84 d84Var4 = te2.h;
                            ka1.a(n10.t(n10.b(452984831), bzb.m(bl8Var3, ((ee3) kd2Var3.j(d84Var4)).n0(f2), ((ee3) kd2Var3.j(d84Var4)).n0(((Context) kd2Var3.j(d84Var3)).getResources().getDisplayMetrics().widthPixels / 375.0f))), kd2Var3, 0);
                            kd2Var3.s();
                        } else {
                            kd2Var3.a0(859282350);
                            kd2Var3.s();
                        }
                        np2Var2 = np2Var3;
                        obj = obj5;
                        i7 = 0;
                        i8 = i10;
                        q62Var = q62Var7;
                        q62Var2 = q62Var6;
                        c2 = c3;
                        q62Var3 = q62Var5;
                        str2 = str3;
                        c = '0';
                        i6 = i12;
                    }
                    objO2 = new wt4(i8, bVar3, this, mw8Var3);
                    kd2Var3.k0(objO2);
                    Function0 function2 = (Function0) objO2;
                    mw8Var = mw8Var3;
                    String str4 = str2;
                    q62 q62Var8 = q62Var3;
                    char c4 = c2;
                    np2 np2Var4 = np2Var2;
                    int i13 = i3;
                    q62 q62Var9 = q62Var2;
                    int i14 = i6;
                    Object obj6 = obj2;
                    q62 q62Var10 = q62Var;
                    a7(i13, (i5 << 3) & 7168, kd2Var3, str, function2);
                    if (i8 < 3) {
                        kd2Var3.a0(858889301);
                        d84 d84Var5 = fp.b;
                        float f3 = (((Context) kd2Var3.j(d84Var5)).getResources().getDisplayMetrics().widthPixels * 311) / 375.0f;
                        d84 d84Var6 = te2.h;
                        ka1.a(n10.t(n10.b(452984831), bzb.m(bl8Var3, ((ee3) kd2Var3.j(d84Var6)).n0(f3), ((ee3) kd2Var3.j(d84Var6)).n0(((Context) kd2Var3.j(d84Var5)).getResources().getDisplayMetrics().widthPixels / 375.0f))), kd2Var3, 0);
                        kd2Var3.s();
                    } else {
                        kd2Var3.a0(859282350);
                        kd2Var3.s();
                    }
                    np2Var2 = np2Var4;
                    obj = obj6;
                    i7 = 0;
                    i8 = i10;
                    q62Var = q62Var10;
                    q62Var2 = q62Var9;
                    c2 = c4;
                    q62Var3 = q62Var8;
                    str2 = str4;
                    c = '0';
                    i6 = i14;
                } else {
                    bVar3 = bVar;
                }
                i3 = iIntValue;
                boolean z5 = (i5 & 6) == 4;
                zH = zD | z5 | kd2Var3.h(this);
                objO2 = kd2Var3.O();
                if (zH) {
                    str = strValueOf3;
                    obj2 = obj;
                    if (objO2 == obj2) {
                    }
                    Function0 function3 = (Function0) objO2;
                    mw8Var = mw8Var3;
                    String str5 = str2;
                    q62 q62Var11 = q62Var3;
                    char c5 = c2;
                    np2 np2Var5 = np2Var2;
                    int i15 = i3;
                    q62 q62Var12 = q62Var2;
                    int i16 = i6;
                    Object obj7 = obj2;
                    q62 q62Var13 = q62Var;
                    a7(i15, (i5 << 3) & 7168, kd2Var3, str, function3);
                    if (i8 < 3) {
                        kd2Var3.a0(858889301);
                        d84 d84Var7 = fp.b;
                        float f4 = (((Context) kd2Var3.j(d84Var7)).getResources().getDisplayMetrics().widthPixels * 311) / 375.0f;
                        d84 d84Var8 = te2.h;
                        ka1.a(n10.t(n10.b(452984831), bzb.m(bl8Var3, ((ee3) kd2Var3.j(d84Var8)).n0(f4), ((ee3) kd2Var3.j(d84Var8)).n0(((Context) kd2Var3.j(d84Var7)).getResources().getDisplayMetrics().widthPixels / 375.0f))), kd2Var3, 0);
                        kd2Var3.s();
                    } else {
                        kd2Var3.a0(859282350);
                        kd2Var3.s();
                    }
                    np2Var2 = np2Var5;
                    obj = obj7;
                    i7 = 0;
                    i8 = i10;
                    q62Var = q62Var13;
                    q62Var2 = q62Var12;
                    c2 = c5;
                    q62Var3 = q62Var11;
                    str2 = str5;
                    c = '0';
                    i6 = i16;
                } else {
                    str = strValueOf3;
                    obj2 = obj;
                }
                objO2 = new wt4(i8, bVar3, this, mw8Var3);
                kd2Var3.k0(objO2);
                Function0 function4 = (Function0) objO2;
                mw8Var = mw8Var3;
                String str6 = str2;
                q62 q62Var14 = q62Var3;
                char c6 = c2;
                np2 np2Var6 = np2Var2;
                int i17 = i3;
                q62 q62Var15 = q62Var2;
                int i18 = i6;
                Object obj8 = obj2;
                q62 q62Var16 = q62Var;
                a7(i17, (i5 << 3) & 7168, kd2Var3, str, function4);
                if (i8 < 3) {
                    kd2Var3.a0(858889301);
                    d84 d84Var9 = fp.b;
                    float f5 = (((Context) kd2Var3.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 311) / 375.0f;
                    d84 d84Var10 = te2.h;
                    ka1.a(n10.t(n10.b(452984831), bzb.m(bl8Var3, ((ee3) kd2Var3.j(d84Var10)).n0(f5), ((ee3) kd2Var3.j(d84Var10)).n0(((Context) kd2Var3.j(d84Var9)).getResources().getDisplayMetrics().widthPixels / 375.0f))), kd2Var3, 0);
                    kd2Var3.s();
                } else {
                    kd2Var3.a0(859282350);
                    kd2Var3.s();
                }
                np2Var2 = np2Var6;
                obj = obj8;
                i7 = 0;
                i8 = i10;
                q62Var = q62Var16;
                q62Var2 = q62Var15;
                c2 = c6;
                q62Var3 = q62Var14;
                str2 = str6;
                c = '0';
                i6 = i18;
            }
            String str7 = str2;
            q62 q62Var17 = q62Var3;
            int i19 = i6;
            np2 np2Var7 = np2Var2;
            int i20 = i7;
            q62 q62Var18 = q62Var;
            q62 q62Var19 = q62Var2;
            Object obj9 = obj;
            kd2Var3.s();
            kd2Var3.r();
            String strH2 = rja.H(kd2Var3, R.string.family_fighting_sign);
            d84 d84Var11 = fp.b;
            float f6 = (((Context) kd2Var3.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f;
            q9a q9aVar = te2.h;
            c6d.a(strH2, n10.d0(bl8Var3, ((ee3) kd2Var3.j(q9aVar)).n0((((Context) kd2Var3.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), ((ee3) kd2Var3.j(q9aVar)).n0(f6), 0.0f, 0.0f, 12), 0L, (rk0) null, n43.B(kd2Var3, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(rs7.l(y42.h(new k52[]{k52.a(n10.d(4294899846L)), k52.a(n10.d(4294952256L))})), 0L, g95.h, (h85) null, (s5d) null, (lpb) null, 0L, (mx9) null, 33554422), kd2Var3, 0, 12582912, 131052);
            androidx.compose.foundation.lazy.b bVarA = we7.a(i20, i20, 3, kd2Var3);
            if (X6(mw8Var).a != null) {
                kd2Var3.a0(2091050188);
                FamilyTaskInfo familyTaskInfo6 = X6(mw8Var).a;
                mw8 mw8Var4 = mw8Var;
                boolean zF2 = kd2Var3.f(mw8Var4) | kd2Var3.h(this) | kd2Var3.h(np2Var7) | kd2Var3.f(bVarA);
                Object objO9 = kd2Var3.O();
                if (zF2 || objO9 == obj9) {
                    np2Var = np2Var7;
                    mw8Var2 = mw8Var4;
                    kd2Var2 = kd2Var3;
                    familyTaskDialog = this;
                    familyTaskDialog$FamilyTaskDialogScreen$4$3$2$1$3$1 = new FamilyTaskDialog$FamilyTaskDialogScreen$4$3$2$1$3$1(familyTaskDialog, np2Var, mw8Var2, bVarA, null);
                    kd2Var2.k0(familyTaskDialog$FamilyTaskDialogScreen$4$3$2$1$3$1);
                } else {
                    familyTaskDialog = this;
                    familyTaskDialog$FamilyTaskDialogScreen$4$3$2$1$3$1 = objO9;
                    np2Var = np2Var7;
                    kd2Var2 = kd2Var3;
                    mw8Var2 = mw8Var4;
                }
                y00.e(kd2Var2, familyTaskInfo6, (Function2) familyTaskDialog$FamilyTaskDialogScreen$4$3$2$1$3$1);
                kd2Var2.s();
            } else {
                mw8Var2 = mw8Var;
                q9aVar = q9aVar;
                np2Var = np2Var7;
                kd2Var2 = kd2Var3;
                familyTaskDialog = this;
                kd2Var2.a0(2091695019);
                kd2Var2.s();
            }
            el8 el8VarF3 = bzb.f(n10.d0(bl8Var3, 0.0f, ((ee3) kd2Var2.j(q9aVar)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13));
            v30 v30Var2 = new v30(((ee3) kd2Var2.j(q9aVar)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), new kn(25));
            boolean zH3 = kd2Var2.h(familyTaskDialog) | kd2Var2.f(mw8Var2);
            Object objO10 = kd2Var2.O();
            if (zH3 || objO10 == obj9) {
                objO10 = new vt4(familyTaskDialog, mw8Var2);
                kd2Var2.k0(objO10);
            }
            j6f.b(el8VarF3, bVarA, (oj9) null, v30Var2, (n11) null, (b25) null, false, (androidx.compose.foundation.c) null, (Function1) objO10, kd2Var2, 0, 492);
            ka1.a(bzb.l(bl8Var3, ((ee3) kd2Var2.j(q9aVar)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f)), kd2Var2, 0);
            kd2Var2.r();
            el8 el8VarF4 = bzb.f(n10.d0(bl8Var3, 0.0f, 0.0f, 0.0f, ((ee3) kd2Var2.j(q9aVar)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 7));
            k62 k62VarA8 = i62.a(s30Var, m11Var, kd2Var2, 48);
            int iHashCode12 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY12 = kd2Var2.y();
            el8 el8VarA12 = rja.A(kd2Var2, el8VarF4);
            if (gs7.B(uc2.r0, kd2Var2)) {
                kd2Var2.k(kw3Var);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, k62VarA8, q62Var4);
            ep.P(kd2Var2, oq9VarY12, q62Var17);
            z8.v(iHashCode12, kd2Var2, q62Var19, kd2Var2);
            ep.P(kd2Var2, el8VarA12, q62Var18);
            FamilyTaskInfo familyTaskInfo7 = X6(mw8Var2).a;
            c6d.a(rja.G(R.string.family_fighting_month_sign, new Object[]{(familyTaskInfo7 != null ? Integer.valueOf(familyTaskInfo7.getSignNum()) : str7).toString()}, kd2Var2), n10.d0(new y16(m11Var), 0.0f, ((ee3) kd2Var2.j(q9aVar)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f), 0.0f, 0.0f, 13), n10.d(4292788383L), (rk0) null, n43.B(kd2Var2, i19), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
            el8 el8VarM = bzb.m(n10.d0(bl8Var3, 0.0f, ((ee3) kd2Var2.j(q9aVar)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 13), ((ee3) kd2Var2.j(q9aVar)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 146) / 375.0f), ((ee3) kd2Var2.j(q9aVar)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 42) / 375.0f));
            FamilyTaskInfo familyTaskInfo8 = X6(mw8Var2).a;
            el8 el8VarB = d60.B(el8VarM, n10.e0((familyTaskInfo8 == null || !familyTaskInfo8.getSign()) ? R.mipmap.ic_family_task_bt_bg : R.mipmap.ic_family_task_bt_bg2, kd2Var2, 0), (lm2) null, 0.0f, (m52) null, 62);
            boolean zF3 = kd2Var2.f(mw8Var2) | kd2Var2.h(np2Var) | kd2Var2.f(gfbVarO0);
            if (((i5 & 14) ^ 6) > 4) {
                bVar2 = bVar;
                if (kd2Var2.h(bVar2)) {
                    z = zF3;
                }
                z2 = z | z;
                objO = kd2Var2.O();
                if (z2 || objO == obj9) {
                    objO = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.a
                        public final Object invoke() {
                            FamilyTaskInfo familyTaskInfo9 = ((xt4) mw8Var2.getValue()).a;
                            if (familyTaskInfo9 != null && !familyTaskInfo9.getSign()) {
                                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new FamilyTaskDialog$FamilyTaskDialogScreen$4$3$2$2$1$1$1(gfbVarO0, null), 1, (Object) null);
                                bVar2.a();
                            }
                            return Unit.a;
                        }
                    };
                    kd2Var2.k0(objO);
                }
                el8 el8VarM2 = ml2.m(el8VarB, false, (String) null, (Function0) objO, 15);
                p68 p68VarC3 = ka1.c(o11Var, false);
                int iHashCode13 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY13 = kd2Var2.y();
                el8 el8VarA13 = rja.A(kd2Var2, el8VarM2);
                kd2Var2.e0();
                if (kd2Var2.C()) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, p68VarC3, q62Var4);
                ep.P(kd2Var2, oq9VarY13, q62Var17);
                z8.v(iHashCode13, kd2Var2, q62Var19, kd2Var2);
                ep.P(kd2Var2, el8VarA13, q62Var18);
                familyTaskInfo = X6(mw8Var2).a;
                if (familyTaskInfo == null && familyTaskInfo.getSign()) {
                    i2 = R.string.sign_in_ed;
                } else {
                    i2 = R.string.sign_in;
                }
                kd2 kd2Var4 = kd2Var2;
                c6d.a(rja.H(kd2Var2, i2), n10.d0(bl8Var3, 0.0f, ((ee3) kd2Var2.j(q9aVar)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 0.0f, 13), k52.c, (rk0) null, n43.B(kd2Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var4, 384, 0, 261096);
                kd2Var3 = kd2Var4;
                kd2Var3.r();
                kd2Var3.r();
                kd2Var3.r();
                kd2Var3.r();
                kd2Var3.r();
            } else {
                bVar2 = bVar;
            }
            z = zF3;
            boolean z6 = (i5 & 6) == 4;
            z2 = z | z6;
            objO = kd2Var2.O();
            if (z2) {
                objO = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.a
                    public final Object invoke() {
                        FamilyTaskInfo familyTaskInfo9 = ((xt4) mw8Var2.getValue()).a;
                        if (familyTaskInfo9 != null && !familyTaskInfo9.getSign()) {
                            CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new FamilyTaskDialog$FamilyTaskDialogScreen$4$3$2$2$1$1$1(gfbVarO0, null), 1, (Object) null);
                            bVar2.a();
                        }
                        return Unit.a;
                    }
                };
                kd2Var2.k0(objO);
            } else {
                objO = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.a
                    public final Object invoke() {
                        FamilyTaskInfo familyTaskInfo9 = ((xt4) mw8Var2.getValue()).a;
                        if (familyTaskInfo9 != null && !familyTaskInfo9.getSign()) {
                            CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new FamilyTaskDialog$FamilyTaskDialogScreen$4$3$2$2$1$1$1(gfbVarO0, null), 1, (Object) null);
                            bVar2.a();
                        }
                        return Unit.a;
                    }
                };
                kd2Var2.k0(objO);
            }
            el8 el8VarM3 = ml2.m(el8VarB, false, (String) null, (Function0) objO, 15);
            p68 p68VarC4 = ka1.c(o11Var, false);
            int iHashCode14 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY14 = kd2Var2.y();
            el8 el8VarA14 = rja.A(kd2Var2, el8VarM3);
            kd2Var2.e0();
            if (kd2Var2.C()) {
                kd2Var2.k(kw3Var);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, p68VarC4, q62Var4);
            ep.P(kd2Var2, oq9VarY14, q62Var17);
            z8.v(iHashCode14, kd2Var2, q62Var19, kd2Var2);
            ep.P(kd2Var2, el8VarA14, q62Var18);
            familyTaskInfo = X6(mw8Var2).a;
            if (familyTaskInfo == null) {
                i2 = R.string.sign_in;
            } else {
                i2 = R.string.sign_in;
            }
            kd2 kd2Var5 = kd2Var2;
            c6d.a(rja.H(kd2Var2, i2), n10.d0(bl8Var3, 0.0f, ((ee3) kd2Var2.j(q9aVar)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 0.0f, 13), k52.c, (rk0) null, n43.B(kd2Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var5, 384, 0, 261096);
            kd2Var3 = kd2Var5;
            kd2Var3.r();
            kd2Var3.r();
            kd2Var3.r();
            kd2Var3.r();
            kd2Var3.r();
        } else {
            bVar2 = bVar;
            kd2Var3.U();
        }
        wga wgaVarT = kd2Var3.t();
        if (wgaVarT != null) {
            wgaVarT.e(new up(i, 9, this, bVar2, function1));
        }
    }

    public final void Z6(int i, int i2, boolean z, kd2 kd2Var, int i3) {
        boolean z2;
        el8 el8Var;
        um5 um5Var;
        boolean z3;
        q9a q9aVar;
        q9a q9aVar2;
        String strG;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(111714986);
        int i4 = i3 | (um5Var2.d(i) ? 4 : 2) | (um5Var2.d(i2) ? 32 : 16) | (um5Var2.g(z) ? 256 : 128);
        if (um5Var2.R(i4 & 1, (i4 & 147) != 146)) {
            m11 m11Var = kd6.p;
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var2, 48);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            el8 el8Var2 = bl8.a;
            el8 el8VarA = rja.A(um5Var2, el8Var2);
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
            ep.P(um5Var2, k62VarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var2, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var2, numValueOf, q62Var3);
            ep.N(um5Var2);
            q62 q62Var4 = e08.g;
            ep.P(um5Var2, el8VarA, q62Var4);
            if (z) {
                um5Var2.a0(1424800259);
                q9a q9aVar3 = fp.b;
                float f = (((Context) um5Var2.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 48) / 375.0f;
                q9a q9aVar4 = te2.h;
                el8 el8VarM = bzb.m(el8Var2, ((ee3) um5Var2.j(q9aVar4)).n0(f), ((ee3) um5Var2.j(q9aVar4)).n0((((Context) um5Var2.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 64) / 375.0f));
                androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_family_task_day_bg, um5Var2, 0);
                ic4 ic4Var = km2.g;
                el8 el8VarB = d60.B(el8VarM, aVarE0, ic4Var, 0.0f, (m52) null, 54);
                k62 k62VarA2 = i62.a(s30Var, m11Var, um5Var2, 48);
                int iHashCode2 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL2 = um5Var2.l();
                el8 el8VarA2 = rja.A(um5Var2, el8VarB);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(kw3Var);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, k62VarA2, q62Var);
                ep.P(um5Var2, oq9VarL2, q62Var2);
                z8.v(iHashCode2, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA2, q62Var4);
                z3 = false;
                c6d.a("+" + i, n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(q9aVar4)).n0((((Context) um5Var2.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13), n10.d(4282391055L), (rk0) null, n43.B(um5Var2, 16), (c95) null, g95.i, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 1573248, 0, 262056);
                um5Var = um5Var2;
                n10.f(n10.e0(R.mipmap.ic_family_task_day_bg_check, um5Var, 0), (String) null, bzb.l(el8Var2, ((ee3) um5Var.j(q9aVar4)).n0(((float) (((Context) um5Var.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 28)) / 375.0f)), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
                um5Var.p(true);
                um5Var.p(false);
                q9aVar2 = q9aVar4;
                el8Var = el8Var2;
                z2 = true;
                q9aVar = q9aVar3;
            } else {
                um5Var2.a0(1425874874);
                q9a q9aVar5 = fp.b;
                float f2 = (((Context) um5Var2.j(q9aVar5)).getResources().getDisplayMetrics().widthPixels * 48) / 375.0f;
                q9a q9aVar6 = te2.h;
                el8 el8VarD = t52.d((ee3) um5Var2.j(q9aVar6), (((Context) um5Var2.j(q9aVar5)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.m(el8Var2, ((ee3) um5Var2.j(q9aVar6)).n0(f2), ((ee3) um5Var2.j(q9aVar6)).n0((((Context) um5Var2.j(q9aVar5)).getResources().getDisplayMetrics().widthPixels * 64) / 375.0f)), n10.b(871881635));
                p68 p68VarC = ka1.c(kd6.g, false);
                int iHashCode3 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL3 = um5Var2.l();
                el8 el8VarA3 = rja.A(um5Var2, el8VarD);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(kw3Var);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC, q62Var);
                ep.P(um5Var2, oq9VarL3, q62Var2);
                z8.v(iHashCode3, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA3, q62Var4);
                z2 = true;
                c6d.a("+" + i, el8Var2, 0L, (rk0) null, n43.B(um5Var2, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(rs7.l(y42.h(new k52[]{new k52(n10.d(4294899846L)), new k52(n10.d(4294952256L))})), 0L, g95.i, (h85) null, (s5d) null, (lpb) null, 0L, (mx9) null, 33554422), um5Var2, 48, 12582912, 131052);
                el8Var = el8Var2;
                um5Var = um5Var2;
                um5Var.p(true);
                z3 = false;
                um5Var.p(false);
                q9aVar = q9aVar5;
                q9aVar2 = q9aVar6;
            }
            if (i2 == z2) {
                strG = gs7.l(um5Var, 461663887, R.string.newcomer_one_day, um5Var, z3);
            } else {
                um5Var.a0(461666593);
                strG = rja.G(R.string.family_fighting_sign_day, new Object[]{String.valueOf(i2)}, um5Var);
                um5Var.p(z3);
            }
            um5 um5Var3 = um5Var;
            c6d.a(strG, n10.d0(el8Var, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), n10.d(4292788383L), (rk0) null, n43.B(um5Var, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var3, 384, 0, 262120);
            um5Var2 = um5Var3;
            um5Var2.p(z2);
        } else {
            um5Var2.U();
        }
        wga wgaVarT = um5Var2.t();
        if (wgaVarT != null) {
            wgaVarT.d = new hc(this, i, i2, z, i3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x012f  */
    /* JADX WARN: Code duplicated, block: B:70:0x01bc  */
    public final void a7(int i, int i2, kd2 kd2Var, String str, Function0 function0) {
        int i3;
        int i4;
        int i5;
        xi7 xi7VarB;
        FamilyTaskDialog familyTaskDialog = this;
        Function0 function1 = function0;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1300205624);
        if ((i2 & 6) == 0) {
            i3 = (um5Var.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= um5Var.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= um5Var.h(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= um5Var.h(familyTaskDialog) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL;
        }
        if (um5Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 49) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarG = bzb.g(el8VarE, ((ee3) um5Var.j(d84Var2)).n0(f));
            o4b o4bVarA = n4b.a(y00.a, kd6.m, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarG);
            uc2.r0.getClass();
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(d67.T);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, e08.i);
            ep.P(um5Var, oq9VarL, e08.h);
            ep.P(um5Var, Integer.valueOf(iHashCode), e08.j);
            ep.N(um5Var);
            ep.P(um5Var, el8VarA, e08.g);
            el8 el8VarL = bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f));
            switch (str) {
                case "1":
                    i4 = R.mipmap.ic_family_task_sgin;
                    break;
                case "2":
                    i4 = R.mipmap.ic_family_task_chat;
                    break;
                case "3":
                    i4 = R.mipmap.ic_family_task_gift;
                    break;
                default:
                    i4 = R.mipmap.ic_family_task_air;
                    break;
            }
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(i4, um5Var, 0);
            ic4 ic4Var = km2.g;
            int i6 = i3;
            n10.f(aVarE0, (String) null, el8VarL, (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            el8 el8VarD0 = n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
            switch (str) {
                case "1":
                    i5 = R.string.family_fighting_task1;
                    break;
                case "2":
                    i5 = R.string.family_fighting_task2;
                    break;
                case "3":
                    i5 = R.string.family_fighting_task3;
                    break;
                default:
                    i5 = R.string.family_fighting_task4;
                    break;
            }
            c6d.a(rja.H(um5Var, i5), el8VarD0, n10.d(4292788383L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            el8 el8VarL2 = bzb.l(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f));
            familyTaskDialog = this;
            boolean zH = um5Var.h(familyTaskDialog) | ((i6 & 14) == 4);
            Object objO = um5Var.O();
            int i7 = 15;
            Object obj = id2.a;
            if (zH || objO == obj) {
                objO = new is2(i7, str, familyTaskDialog);
                um5Var.k0(objO);
            }
            n10.f(n10.e0(R.mipmap.ic_family_task_help, um5Var, 0), (String) null, ml2.m(el8VarL2, false, (String) null, (Function0) objO, 15), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            ka1.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f)).v(new x77(1.0f, true)), um5Var, 0);
            String strH = rja.H(um5Var, (i == 1 || i == 2) ? R.string.family_fighting_task_get : R.string.family_fighting_task_go);
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 65) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f));
            if (i != 1) {
                xi7VarB = i != 2 ? rs7.l(y42.h(new k52[]{new k52(n10.d(4294433699L)), new k52(n10.d(4294297200L))})) : rs7.l(y42.h(new k52[]{new k52(n10.d(4284900966L)), new k52(n10.d(4284900966L))}));
            } else {
                xi7VarB = rs7.b(y42.h(new k52[]{new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L))}));
            }
            el8 el8VarD = gs7.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f, el8VarM, xi7VarB, 4);
            boolean z = (i6 & 896) == 256;
            Object objO2 = um5Var.O();
            if (z || objO2 == obj) {
                function1 = function0;
                objO2 = new et4(8, function1);
                um5Var.k0(objO2);
            } else {
                function1 = function0;
            }
            c6d.a(strH, bzb.p(bzb.s(ml2.m(el8VarD, false, (String) null, (Function0) objO2, 15)), 3), i == 2 ? n10.d(4284900966L) : n10.d(4281797635L), (rk0) null, n43.B(um5Var, 12), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 0, 0, 261096);
            um5Var = um5Var;
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new eu(familyTaskDialog, str, i, function1, i2);
        }
    }

    public final void b7(int i, FamilyTaskTopUserInfo familyTaskTopUserInfo, kd2 kd2Var, int i2) {
        int i3;
        int i4;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1534550402);
        if ((i2 & 6) == 0) {
            i3 = i2 | (um5Var.d(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= um5Var.h(familyTaskTopUserInfo) ? 32 : 16;
        }
        if (um5Var.R(i3 & 1, (i3 & 19) != 18)) {
            p68 p68VarC = ka1.c(kd6.d, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            bl8 bl8Var = bl8.a;
            el8 el8VarA = rja.A(um5Var, bl8Var);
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
            String avatar = familyTaskTopUserInfo != null ? familyTaskTopUserInfo.getAvatar() : null;
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 6) / 375.0f;
            d84 d84Var2 = te2.h;
            and.b(avatar, (String) null, n0f.f(bzb.l(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0(f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 48) / 375.0f)), i4b.a), km2.a, (r52) null, um5Var, 1572912, 1976);
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            if (i == 0) {
                i4 = R.string.ic_family_task_top1;
            } else if (i != 1) {
                i4 = i != 2 ? R.string.ic_family_task_top4 : R.string.ic_family_task_top3;
            } else {
                i4 = R.string.ic_family_task_top2;
            }
            n10.f(ile.z(appGlobalVariable.getResourceOnlinePathById(i4), um5Var, 30), (String) null, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 60) / 375.0f)), (wl) null, km2.g, 0.0f, (m52) null, um5Var, 24624, 104);
            ArrayList arrayList = du4.a;
            float totalNum = familyTaskTopUserInfo != null ? familyTaskTopUserInfo.getTotalNum() : 0.0f;
            c6d.a(totalNum >= 1000.0f ? String.format(Locale.US, "%.1fK", Arrays.copyOf(new Object[]{Float.valueOf(((int) ((totalNum / 1000.0f) * 10.0f)) / 10.0f)}, 1)) : String.valueOf((int) totalNum), bzb.s(n10.b0(bzb.o(t52.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 66) / 375.0f), 0.0f, 0.0f, 13), n10.b(855638016)), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 42) / 375.0f), 0.0f, 2), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 2)), n10.d(4292788383L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
            um5Var = um5Var;
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new bs2(this, i, familyTaskTopUserInfo, i2, 1);
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        com.wooya.mobile.ui.family.viewmodel.b bVar = this.g;
        if (bVar == null) {
            Intrinsics.h("viewModel");
            throw null;
        }
        if (bVar.d) {
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("FamilyTaskDialog_RESULT_TYPE", 0)}), "FamilyTaskDialog_RESULT");
        }
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment, com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onStart() {
        super.onStart();
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            View viewFindViewById = dialog != null ? dialog.findViewById(R.id.design_bottom_sheet) : null;
            FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
            if (frameLayout == null) {
                return;
            }
            BottomSheetBehavior.C(frameLayout).M((n10.O(requireContext()) * 700) / 375);
        }
    }
}