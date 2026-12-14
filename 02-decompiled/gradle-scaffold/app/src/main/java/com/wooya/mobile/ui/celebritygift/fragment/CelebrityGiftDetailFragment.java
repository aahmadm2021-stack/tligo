package com.wooya.mobile.ui.celebritygift.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.j;
import androidx.compose.ui.platform.ComposeView;
import com.tongdaxing.xchat_core.celebritygift.CelebrityGiftDetailBean;
import com.tongdaxing.xchat_core.celebritygift.CelebrityGiftInfoBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.celebritygift.CelebrityGiftEditActivity;
import com.wooya.mobile.ui.celebritygift.dialog.CelebrityGiftPreViewDialog;
import com.wooya.mobile.ui.celebritygift.fragment.CelebrityGiftDetailFragment;
import com.wooya.mobile.ui.celebritygift.presenter.CelebrityPresenter;
import defpackage.bl;
import defpackage.gs7;
import defpackage.i43;
import defpackage.mu1;
import defpackage.nu1;
import defpackage.u46;
import defpackage.xy0;
import io.agora.rtc2.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@ev2(CelebrityPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: celebritygift, CelebrityGiftDetailBean, CelebrityGiftInfoBean, CelebrityGiftEditActivity, CelebrityGiftPreViewDialog, CelebrityGiftDetailFragment
 * Key Role Branches:
 *   - L362 [Agency / Official]: if (celebrityGiftDetailFragment.T6() == 2) {
 *   - L368 [Agency / Official]: if (celebrityGiftDetailBean2 != null) {
 *   - L383 [Agency / Official]: if (celebrityGiftDetailFragment.T6() == 2) {
 *   - L388 [Agency / Official]: if (celebrityGiftDetailBean3 == null || celebrityGiftDetailBean3.getStatus() != 4) {
 *   - L390 [Agency / Official]: if (celebrityGiftDetailBean4 == null || celebrityGiftDetailBean4.getGiftStatus() != 1) {
 */
public final class CelebrityGiftDetailFragment extends BaseMvpFragment<u46, CelebrityPresenter> implements u46 {
    public CelebrityGiftInfoBean a;
    public nu1 b;
    public final ug c;
    public final ta7 d;

    public CelebrityGiftDetailFragment() {
        ug ugVarRegisterForActivityResult = registerForActivityResult(new tg(1), new xy0(this, 18));
        ugVarRegisterForActivityResult.getClass();
        this.c = ugVarRegisterForActivityResult;
        this.d = a.b(new p81(this, 10));
    }

    public static final mu1 S6(mw8 mw8Var) {
        return (mu1) mw8Var.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0878  */
    /* JADX WARN: Code duplicated, block: B:131:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:134:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:135:0x0ae1  */
    /* JADX WARN: Code duplicated, block: B:170:0x0e09  */
    /* JADX WARN: Code duplicated, block: B:201:0x119b  */
    /* JADX WARN: Code duplicated, block: B:206:0x1228  */
    /* JADX WARN: Code duplicated, block: B:209:0x123b  */
    /* JADX WARN: Code duplicated, block: B:211:0x1240  */
    /* JADX WARN: Code duplicated, block: B:216:0x126b  */
    /* JADX WARN: Code duplicated, block: B:219:0x129e  */
    /* JADX WARN: Code duplicated, block: B:220:0x12a2  */
    /* JADX WARN: Code duplicated, block: B:223:0x12bc  */
    /* JADX WARN: Code duplicated, block: B:225:0x12c1  */
    /* JADX WARN: Code duplicated, block: B:228:0x1336  */
    /* JADX WARN: Code duplicated, block: B:229:0x133a  */
    /* JADX WARN: Code duplicated, block: B:231:0x133d  */
    /* JADX WARN: Code duplicated, block: B:232:0x1341  */
    /* JADX WARN: Code duplicated, block: B:234:0x137a  */
    public final void R6(nu1 nu1Var, kd2 kd2Var, int i) {
        long jD;
        Object obj;
        q9a q9aVar;
        q9a q9aVar2;
        lm2 lm2Var;
        w30 w30Var;
        final mw8 mw8Var;
        m11 m11Var;
        q62 q62Var;
        u30 u30Var;
        Function0 function0;
        Function0 function1;
        Function2 function2;
        rs7 rs7Var;
        boolean z;
        Object obj2;
        el8 el8Var;
        rs7 rs7Var2;
        Function2 function3;
        int i2;
        int i3;
        int i4;
        int i5;
        Function0 function4;
        q62 q62Var2;
        n11 n11Var;
        Function2 function5;
        el8 el8Var2;
        String dateTimeString;
        final int i6;
        int i7;
        final mw8 mw8Var2;
        boolean zF;
        Object objO;
        Object obj3;
        int i8;
        int i9;
        int i10;
        this = this;
        t30 t30Var = y00.a;
        n11 n11Var2 = kd6.m;
        u30 u30Var2 = y00.d;
        m11 m11Var2 = kd6.p;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1856335875);
        int i11 = i | (um5Var.h(nu1Var) ? 4 : 2) | (um5Var.h(this) ? 32 : 16);
        if (um5Var.R(i11 & 1, (i11 & 19) != 18)) {
            um5Var.W();
            if ((i & 1) != 0 && !um5Var.A()) {
                um5Var.U();
            }
            um5Var.q();
            mw8 mw8VarA = j.a(nu1Var.c, um5Var);
            um5Var.a0(1527353647);
            q9a q9aVar3 = te2.h;
            ee3 ee3Var = (ee3) um5Var.j(q9aVar3);
            q9a q9aVar4 = fp.b;
            float fV0 = ee3Var.v0(((ee3) um5Var.j(q9aVar3)).n0((((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f));
            um5Var.s();
            float fN0 = ((ee3) um5Var.j(q9aVar3)).n0((((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f);
            el8 el8Var3 = bl8.a;
            el8 el8VarD = bzb.d(n10.b0(n10.d0(el8Var3, 0.0f, fN0, 0.0f, 0.0f, 13), ((ee3) um5Var.j(q9aVar3)).n0((((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2));
            w30 w30Var2 = y00.c;
            m11 m11Var3 = kd6.o;
            k62 k62VarA = i62.a(w30Var2, m11Var3, um5Var, 0);
            int iHashCode = Long.hashCode(t23.p(um5Var));
            oq9 oq9VarY = um5Var.y();
            el8 el8VarA = rja.A(um5Var, el8VarD);
            uc2.r0.getClass();
            um5Var.e0();
            boolean zC = um5Var.C();
            Function0 function6 = d67.T;
            if (zC) {
                um5Var.k(function6);
            } else {
                um5Var.n0();
            }
            q62 q62Var3 = e08.i;
            ep.P(um5Var, k62VarA, q62Var3);
            Function2 function7 = e08.h;
            ep.P(um5Var, oq9VarY, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var4 = e08.j;
            ep.P(um5Var, numValueOf, q62Var4);
            ep.N(um5Var);
            Function2 function8 = e08.g;
            ep.P(um5Var, el8VarA, function8);
            el8 el8VarD2 = zk3.d((ee3) um5Var.j(q9aVar3), (((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.p(bzb.f(el8Var3), 3));
            int i12 = S6(mw8VarA).a;
            if (i12 == 2) {
                jD = n10.b(872401827);
            } else if (i12 == 1) {
                jD = n10.b(871169955);
            } else if (i12 == 4) {
                jD = n10.b(872401827);
            } else if (i12 == 3) {
                jD = n10.b(866379519);
            } else if (i12 == 0) {
                jD = this.T6() == 2 ? n10.d(4294964725L) : n10.b(234771183);
            } else {
                jD = n10.d(this.T6() == 2 ? 4294309365L : 4294964990L);
            }
            el8 el8VarT = n10.t(jD, el8VarD2);
            boolean zF2 = um5Var.f(mw8VarA) | um5Var.h(this) | um5Var.c(fV0);
            Object objO2 = um5Var.O();
            rs7 rs7Var3 = id2.a;
            if (zF2 || objO2 == rs7Var3) {
                np npVar = new np(fV0, this, mw8VarA, 1);
                um5Var.k0(npVar);
                obj = npVar;
            } else {
                obj = objO2;
            }
            el8 el8VarZ = zk6.z(el8VarT, (Function1) obj);
            o11 o11Var = kd6.c;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode2 = Long.hashCode(t23.p(um5Var));
            oq9 oq9VarY2 = um5Var.y();
            el8 el8VarA2 = rja.A(um5Var, el8VarZ);
            um5Var.e0();
            if (um5Var.C()) {
                um5Var.k(function6);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC, q62Var3);
            ep.P(um5Var, oq9VarY2, function7);
            z8.v(iHashCode2, um5Var, q62Var4, um5Var);
            ep.P(um5Var, el8VarA2, function8);
            int i13 = S6(mw8VarA).a;
            lm2 lm2Var2 = km2.g;
            if (i13 == -2) {
                um5Var.a0(1055585347);
                el8 el8VarG = bzb.g(bzb.f(el8Var3), ((ee3) um5Var.j(q9aVar3)).n0((((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * Constants.VIDEO_ORIENTATION_180) / 375.0f));
                k62 k62VarA2 = i62.a(u30Var2, m11Var2, um5Var, 54);
                int iHashCode3 = Long.hashCode(t23.p(um5Var));
                oq9 oq9VarY3 = um5Var.y();
                el8 el8VarA3 = rja.A(um5Var, el8VarG);
                um5Var.e0();
                if (um5Var.C()) {
                    um5Var.k(function6);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, k62VarA2, q62Var3);
                ep.P(um5Var, oq9VarY3, function7);
                z8.v(iHashCode3, um5Var, q62Var4, um5Var);
                ep.P(um5Var, el8VarA3, function8);
                q9aVar = q9aVar4;
                q62Var = q62Var4;
                w30Var = w30Var2;
                mw8Var = mw8VarA;
                m11Var = m11Var3;
                q9aVar2 = q9aVar3;
                n10.f(n10.e0(R.mipmap.ic_cb_gift_create_lock, um5Var, 0), (String) null, bzb.l(el8Var3, ((ee3) um5Var.j(q9aVar3)).n0((((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f)), (wl) null, lm2Var2, 0.0f, new c51(this.T6() == 2 ? n10.d(4293240229L) : n10.d(4293240285L), 5), um5Var, 24632, 40);
                lm2Var = lm2Var2;
                c6d.a(rja.H(um5Var, R.string.room_mode_detail_unlock), n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), T6() == 2 ? n10.d(4293240229L) : n10.d(4293240285L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 0, 0, 262120);
                um5Var = um5Var;
                um5Var.r();
                um5Var.s();
                function3 = function8;
                m11Var2 = m11Var2;
                el8Var = el8Var3;
                function2 = function7;
                rs7Var2 = rs7Var3;
                u30Var = u30Var2;
                function1 = function6;
            } else {
                q9aVar = q9aVar4;
                q9aVar2 = q9aVar3;
                lm2Var = lm2Var2;
                w30Var = w30Var2;
                mw8Var = mw8VarA;
                m11Var = m11Var3;
                q62Var = q62Var4;
                if (i13 == 0) {
                    um5Var.a0(1057078121);
                    el8 el8VarG2 = bzb.g(bzb.f(el8Var3), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * Constants.VIDEO_ORIENTATION_180) / 375.0f));
                    k62 k62VarA3 = i62.a(u30Var2, m11Var2, um5Var, 54);
                    int iHashCode4 = Long.hashCode(t23.p(um5Var));
                    oq9 oq9VarY4 = um5Var.y();
                    el8 el8VarA4 = rja.A(um5Var, el8VarG2);
                    um5Var.e0();
                    if (um5Var.C()) {
                        function4 = function6;
                        um5Var.k(function4);
                    } else {
                        function4 = function6;
                        um5Var.n0();
                    }
                    ep.P(um5Var, k62VarA3, q62Var3);
                    ep.P(um5Var, oq9VarY4, function7);
                    z8.v(iHashCode4, um5Var, q62Var, um5Var);
                    ep.P(um5Var, el8VarA4, function8);
                    u30Var = u30Var2;
                    n10.f(n10.e0(R.mipmap.ic_state_empty, um5Var, 0), (String) null, bzb.l(el8Var3, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 105) / 375.0f)), (wl) null, lm2Var, 0.0f, (m52) null, um5Var, 24632, 104);
                    c6d.a(rja.H(um5Var, R.string.cb_gift_none), el8Var3, n10.d(4288450702L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 432, 0, 262120);
                    um5Var = um5Var;
                    um5Var.r();
                    um5Var.s();
                    function3 = function8;
                    m11Var2 = m11Var2;
                    el8Var = el8Var3;
                    rs7Var2 = rs7Var3;
                    function2 = function7;
                    function1 = function4;
                } else {
                    u30Var = u30Var2;
                    um5Var.a0(1058372681);
                    el8 el8VarG3 = bzb.g(bzb.f(el8Var3), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 375) / 375.0f));
                    p68 p68VarC2 = ka1.c(o11Var, false);
                    int iHashCode5 = Long.hashCode(t23.p(um5Var));
                    oq9 oq9VarY5 = um5Var.y();
                    el8 el8VarA5 = rja.A(um5Var, el8VarG3);
                    um5Var.e0();
                    if (um5Var.C()) {
                        function0 = function6;
                        um5Var.k(function0);
                    } else {
                        function0 = function6;
                        um5Var.n0();
                    }
                    ep.P(um5Var, p68VarC2, q62Var3);
                    ep.P(um5Var, oq9VarY5, function7);
                    z8.v(iHashCode5, um5Var, q62Var, um5Var);
                    ep.P(um5Var, el8VarA5, function8);
                    el8 el8VarQ = bzb.q(n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 0.0f, 13), 3);
                    o11 o11Var2 = kd6.d;
                    wa1 wa1Var = wa1.a;
                    el8 el8VarA6 = wa1Var.a(el8VarQ, o11Var2);
                    p68 p68VarC3 = ka1.c(kd6.g, false);
                    int iHashCode6 = Long.hashCode(t23.p(um5Var));
                    oq9 oq9VarY6 = um5Var.y();
                    el8 el8VarA7 = rja.A(um5Var, el8VarA6);
                    um5Var.e0();
                    if (um5Var.C()) {
                        um5Var.k(function0);
                    } else {
                        um5Var.n0();
                    }
                    ep.P(um5Var, p68VarC3, q62Var3);
                    ep.P(um5Var, oq9VarY6, function7);
                    z8.v(iHashCode6, um5Var, q62Var, um5Var);
                    ep.P(um5Var, el8VarA7, function8);
                    CelebrityGiftDetailBean celebrityGiftDetailBean = S6(mw8Var).c;
                    function1 = function0;
                    function2 = function7;
                    and.b(celebrityGiftDetailBean != null ? celebrityGiftDetailBean.getCoverUrl() : null, (String) null, bzb.m(el8Var3, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 237) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 320) / 375.0f)), lm2Var, (r52) null, um5Var, 1572912, 1976);
                    if (S6(mw8Var).a == 1 || S6(mw8Var).a == 2) {
                        um5Var.a0(1454349974);
                        androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_agency_video_play, um5Var, 0);
                        el8 el8VarM = bzb.m(el8Var3, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 56) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 56) / 375.0f));
                        boolean zH = um5Var.h(this) | um5Var.f(mw8Var);
                        Object objO3 = um5Var.O();
                        if (zH) {
                            rs7Var = rs7Var3;
                        } else {
                            rs7Var = rs7Var3;
                            if (objO3 != rs7Var) {
                                z = false;
                                obj2 = objO3;
                            }
                            mw8Var = mw8Var;
                            el8Var = el8Var3;
                            rs7Var2 = rs7Var;
                            n10.f(aVarE0, (String) null, ml2.m(el8VarM, z, (String) null, (Function0) obj2, 15), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                            um5Var.s();
                        }
                        z = false;
                        final boolean z2 = false ? 1 : 0;
                        Function0 function9 = new Function0(this) { // from class: lu1
                            public final /* synthetic */ CelebrityGiftDetailFragment b;

                            {
                                this.b = this;
                            }

                            public final Object invoke() {
                                int i14 = z2;
                                mw8 mw8Var3 = mw8Var;
                                CelebrityGiftDetailFragment celebrityGiftDetailFragment = this.b;
                                switch (i14) {
                                    case 0:
                                        if (celebrityGiftDetailFragment.T6() == 2) { // [ROLE: Agency / Official]
                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Approved_Click_Play_Preview_1780);
                                        } else {
                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Approved_Click_Preview_1780);
                                        }
                                        CelebrityGiftDetailBean celebrityGiftDetailBean2 = ((mu1) mw8Var3.getValue()).c;
                                        if (celebrityGiftDetailBean2 != null) { // [ROLE: Agency / Official]
                                            String vggUrl = celebrityGiftDetailBean2.getVggUrl();
                                            String voiceUrl = celebrityGiftDetailBean2.getVoiceUrl();
                                            int i15 = celebrityGiftDetailBean2.getCyclesNumber() == 0 ? 1 : 2;
                                            Bundle bundleE = zk3.e("onlineUrl", vggUrl, "onlineVoice", voiceUrl);
                                            bundleE.putInt("repeatCount", i15);
                                            CelebrityGiftPreViewDialog celebrityGiftPreViewDialog = new CelebrityGiftPreViewDialog();
                                            celebrityGiftPreViewDialog.setArguments(bundleE);
                                            celebrityGiftPreViewDialog.show(celebrityGiftDetailFragment.getChildFragmentManager(), "CelebrityGiftPreViewDialog");
                                        }
                                        break;
                                    default:
                                        int i16 = ((mu1) mw8Var3.getValue()).a;
                                        if (i16 == 2 || i16 == 0 || i16 == 4 || i16 == 1) {
                                            if (!((mu1) mw8Var3.getValue()).b) {
                                                if (celebrityGiftDetailFragment.T6() == 2) { // [ROLE: Agency / Official]
                                                    if (((mu1) mw8Var3.getValue()).a == 2) {
                                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Regular_Click_Reup_1780);
                                                    } else {
                                                        CelebrityGiftDetailBean celebrityGiftDetailBean3 = ((mu1) mw8Var3.getValue()).c;
                                                        if (celebrityGiftDetailBean3 == null || celebrityGiftDetailBean3.getStatus() != 4) { // [ROLE: Agency / Official]
                                                            CelebrityGiftDetailBean celebrityGiftDetailBean4 = ((mu1) mw8Var3.getValue()).c;
                                                            if (celebrityGiftDetailBean4 == null || celebrityGiftDetailBean4.getGiftStatus() != 1) { // [ROLE: Agency / Official]
                                                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Regular_Click_Upload_1780);
                                                            } else {
                                                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Click_Edit_1780);
                                                            }
                                                        } else {
                                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Rejected_Click_Reupload__1780);
                                                        }
                                                    }
                                                } else if (((mu1) mw8Var3.getValue()).a == 2) {
                                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Adv_Click_Reupload_1780);
                                                } else {
                                                    CelebrityGiftDetailBean celebrityGiftDetailBean5 = ((mu1) mw8Var3.getValue()).c;
                                                    if (celebrityGiftDetailBean5 == null || celebrityGiftDetailBean5.getStatus() != 4) { // [ROLE: Agency / Official]
                                                        CelebrityGiftDetailBean celebrityGiftDetailBean6 = ((mu1) mw8Var3.getValue()).c;
                                                        if (celebrityGiftDetailBean6 == null || celebrityGiftDetailBean6.getGiftStatus() != 1) { // [ROLE: Agency / Official]
                                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Adv_Click_Upload_1780);
                                                        } else {
                                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Click_Edit_1780);
                                                        }
                                                    } else {
                                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Rejected_Click_Reupload_1780);
                                                    }
                                                }
                                                CelebrityGiftDetailBean celebrityGiftDetailBean7 = ((mu1) mw8Var3.getValue()).c;
                                                if (celebrityGiftDetailBean7 != null) { // [ROLE: Agency / Official]
                                                    ug ugVar = celebrityGiftDetailFragment.c;
                                                    int i17 = CelebrityGiftEditActivity.l;
                                                    Context contextRequireContext = celebrityGiftDetailFragment.requireContext();
                                                    contextRequireContext.getClass();
                                                    int iT6 = celebrityGiftDetailFragment.T6();
                                                    int iT7 = celebrityGiftDetailFragment.T6();
                                                    CelebrityGiftInfoBean celebrityGiftInfoBean = celebrityGiftDetailFragment.a;
                                                    String strValueOf = null;
                                                    if (iT7 != 2) {
                                                        strValueOf = String.valueOf(celebrityGiftInfoBean != null ? Long.valueOf(celebrityGiftInfoBean.getErbanNo()) : null);
                                                    } else if (celebrityGiftInfoBean != null) {
                                                        strValueOf = celebrityGiftInfoBean.getNick();
                                                    }
                                                    Intent intent = new Intent(contextRequireContext, CelebrityGiftEditActivity.class);
                                                    intent.putExtra("type", iT6);
                                                    intent.putExtra("giftInfo", celebrityGiftDetailBean7);
                                                    intent.putExtra("name", strValueOf);
                                                    ugVar.a(intent);
                                                }
                                            }
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        um5Var.k0(function9);
                        obj2 = function9;
                        mw8Var = mw8Var;
                        el8Var = el8Var3;
                        rs7Var2 = rs7Var;
                        n10.f(aVarE0, (String) null, ml2.m(el8VarM, z, (String) null, (Function0) obj2, 15), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                        um5Var.s();
                    } else {
                        um5Var.a0(1455966376);
                        um5Var.s();
                        el8Var = el8Var3;
                        rs7Var2 = rs7Var3;
                    }
                    um5Var.r();
                    el8 el8VarG4 = wt6.g(n10.d0(n10.b0(wa1Var.a(el8Var, kd6.j), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 7));
                    String str = S6(mw8Var).d;
                    if (str == null) {
                        str = UiStateKt.toastDefault;
                    }
                    function3 = function8;
                    c6d.a(str, el8VarG4, n10.d(4281345831L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
                    um5Var = um5Var;
                    int i14 = S6(mw8Var).a;
                    if (i14 == 3) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                        if (i14 != 4) {
                            um5Var.a0(1530532418);
                            um5Var.s();
                        }
                        um5Var.r();
                        if (S6(mw8Var).a == 1) {
                            um5Var.a0(1063279516);
                            i3 = 10;
                            c6d.a(rja.H(um5Var, R.string.has_sell), bzb.p(n10.b0(gs7.e(new k52[]{k52.a(n10.d(4289593230L)), k52.a(n10.d(4280524310L))}, n0f.f(bzb.s(bzb.g(el8Var, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f))), i4b.b(((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 10)), null, 6), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2), 3), n10.d(4294967295L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 0, 131048);
                            um5Var = um5Var;
                            um5Var.s();
                        } else {
                            i3 = 10;
                            um5Var.a0(1064503675);
                            um5Var.s();
                        }
                        if (S6(mw8Var).a == 2) {
                            um5Var.a0(1064664782);
                            um5 um5Var2 = um5Var;
                            c6d.a(rja.H(um5Var, R.string.has_sell_out), bzb.p(n10.b0(gs7.e(new k52[]{k52.a(n10.d(4294931026L)), k52.a(n10.d(4292347398L))}, n0f.f(bzb.s(bzb.g(el8Var, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f))), i4b.b(((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, i3)), null, 6), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2), 3), n10.d(4294967295L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var2, 384, 0, 131048);
                            um5Var = um5Var2;
                            um5Var.s();
                        } else {
                            um5Var.a0(1065840891);
                            um5Var.s();
                        }
                        um5Var.s();
                    }
                    um5Var.a0(1529563730);
                    int i15 = S6(mw8Var).a;
                    if (i15 == 3) {
                        i5 = R.mipmap.ic_cb_gift_state_aply_low;
                    } else {
                        if (i15 == i2) {
                            i5 = R.mipmap.ic_cb_gift_state_reject_low;
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        n10.f(n10.e0(i5, um5Var, i4), (String) null, bzb.m(n10.d0(wa1Var.a(l06.L(el8Var, 30.0f), kd6.k), 0.0f, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f), 3), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 111) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 111) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                        um5Var.s();
                        um5Var.r();
                        if (S6(mw8Var).a == 1) {
                            um5Var.a0(1063279516);
                            i3 = 10;
                            c6d.a(rja.H(um5Var, R.string.has_sell), bzb.p(n10.b0(gs7.e(new k52[]{k52.a(n10.d(4289593230L)), k52.a(n10.d(4280524310L))}, n0f.f(bzb.s(bzb.g(el8Var, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f))), i4b.b(((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 10)), null, 6), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2), 3), n10.d(4294967295L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 0, 131048);
                            um5Var = um5Var;
                            um5Var.s();
                        } else {
                            i3 = 10;
                            um5Var.a0(1064503675);
                            um5Var.s();
                        }
                        if (S6(mw8Var).a == 2) {
                            um5Var.a0(1064664782);
                            um5 um5Var3 = um5Var;
                            c6d.a(rja.H(um5Var, R.string.has_sell_out), bzb.p(n10.b0(gs7.e(new k52[]{k52.a(n10.d(4294931026L)), k52.a(n10.d(4292347398L))}, n0f.f(bzb.s(bzb.g(el8Var, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f))), i4b.b(((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, i3)), null, 6), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2), 3), n10.d(4294967295L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var3, 384, 0, 131048);
                            um5Var = um5Var3;
                            um5Var.s();
                        } else {
                            um5Var.a0(1065840891);
                            um5Var.s();
                        }
                        um5Var.s();
                    }
                    i4 = 0;
                    n10.f(n10.e0(i5, um5Var, i4), (String) null, bzb.m(n10.d0(wa1Var.a(l06.L(el8Var, 30.0f), kd6.k), 0.0f, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f), 3), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 111) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 111) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                    um5Var.s();
                    um5Var.r();
                    if (S6(mw8Var).a == 1) {
                        um5Var.a0(1063279516);
                        i3 = 10;
                        c6d.a(rja.H(um5Var, R.string.has_sell), bzb.p(n10.b0(gs7.e(new k52[]{k52.a(n10.d(4289593230L)), k52.a(n10.d(4280524310L))}, n0f.f(bzb.s(bzb.g(el8Var, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f))), i4b.b(((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 10)), null, 6), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2), 3), n10.d(4294967295L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var, 384, 0, 131048);
                        um5Var = um5Var;
                        um5Var.s();
                    } else {
                        i3 = 10;
                        um5Var.a0(1064503675);
                        um5Var.s();
                    }
                    if (S6(mw8Var).a == 2) {
                        um5Var.a0(1064664782);
                        um5 um5Var4 = um5Var;
                        c6d.a(rja.H(um5Var, R.string.has_sell_out), bzb.p(n10.b0(gs7.e(new k52[]{k52.a(n10.d(4294931026L)), k52.a(n10.d(4292347398L))}, n0f.f(bzb.s(bzb.g(el8Var, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f))), i4b.b(((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, i3)), null, 6), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2), 3), n10.d(4294967295L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744447), um5Var4, 384, 0, 131048);
                        um5Var = um5Var4;
                        um5Var.s();
                    } else {
                        um5Var.a0(1065840891);
                        um5Var.s();
                    }
                    um5Var.s();
                }
            }
            um5Var.r();
            int i16 = S6(mw8Var).a;
            if (i16 == -2) {
                um5Var.a0(-1360736192);
                um5 um5Var5 = um5Var;
                c6d.b(wt6.j(y42.h(new String[]{"≥", T6() == 2 ? "45" : "65"}), y42.h(new k52[]{k52.a(n10.d(4294822473L)), k52.a(n10.d(4294822473L))}), um5Var), n10.d0(el8Var, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), n43.B(um5Var, 15), (g95) null, 0L, (h2d) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (c7d) null, um5Var5, 384, 0, 524264);
                um5Var = um5Var5;
                um5Var.s();
            } else if (i16 == 0) {
                um5Var.a0(-1360081844);
                um5 um5Var6 = um5Var;
                c6d.a(rja.H(um5Var, R.string.cb_gift_upload_tip), n10.d0(el8Var, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var6, 384, 0, 262120);
                um5Var = um5Var6;
                um5Var.s();
            } else if (i16 == 3) {
                um5Var.a0(-1359702652);
                um5 um5Var7 = um5Var;
                c6d.a(rja.H(um5Var, R.string.cb_gift_upload_state_apply), n10.d0(el8Var, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var7, 384, 0, 262120);
                um5Var = um5Var7;
                um5Var.s();
            } else {
                if (i16 == 4) {
                    um5Var.a0(-1359313757);
                    um5 um5Var8 = um5Var;
                    c6d.a(rja.H(um5Var, R.string.cb_gift_upload_state_reject), n10.d0(el8Var, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var8, 384, 0, 262120);
                    um5Var = um5Var8;
                    um5Var.s();
                } else {
                    if (i16 == 2) {
                        um5Var.a0(2034374878);
                        el8 el8Var4 = el8Var;
                        el8 el8VarD0 = n10.d0(el8Var4, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13);
                        o4b o4bVarA = n4b.a(t30Var, n11Var2, um5Var, 48);
                        int iHashCode7 = Long.hashCode(t23.p(um5Var));
                        oq9 oq9VarY7 = um5Var.y();
                        el8 el8VarA8 = rja.A(um5Var, el8VarD0);
                        um5Var.e0();
                        if (um5Var.C()) {
                            um5Var.k(function1);
                        } else {
                            um5Var.n0();
                        }
                        ep.P(um5Var, o4bVarA, q62Var3);
                        Function2 function10 = function2;
                        ep.P(um5Var, oq9VarY7, function10);
                        z8.v(iHashCode7, um5Var, q62Var, um5Var);
                        ep.P(um5Var, el8VarA8, function3);
                        n10.f(n10.e0(R.mipmap.ic_cb_gift_state_time, um5Var, 0), (String) null, bzb.l(el8Var4, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f)), (wl) null, lm2Var, 0.0f, (m52) null, um5Var, 24632, 104);
                        el8 el8VarD1 = n10.d0(el8Var4, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                        CelebrityGiftDetailBean celebrityGiftDetailBean2 = S6(mw8Var).c;
                        if (celebrityGiftDetailBean2 == null || celebrityGiftDetailBean2.getDownTime() != 0) { // [ROLE: Agency / Official]
                            CelebrityGiftDetailBean celebrityGiftDetailBean3 = S6(mw8Var).c;
                            if ((celebrityGiftDetailBean3 != null ? Long.valueOf(celebrityGiftDetailBean3.getDownTime()) : null) == null) { // [ROLE: Agency / Official]
                                dateTimeString = "-";
                            } else {
                                CelebrityGiftDetailBean celebrityGiftDetailBean4 = S6(mw8Var).c;
                                dateTimeString = TimeUtils.getDateTimeString(celebrityGiftDetailBean4 != null ? celebrityGiftDetailBean4.getDownTime() : 0L, "yyyy-MM-dd");
                            }
                        } else {
                            dateTimeString = "-";
                        }
                        dateTimeString.getClass();
                        um5 um5Var9 = um5Var;
                        c6d.a(rja.G(R.string.cb_gift_upload_state_timeout, new Object[]{dateTimeString}, um5Var), el8VarD1, n10.d(4284024069L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var9, 384, 0, 262120);
                        um5Var = um5Var9;
                        um5Var.r();
                        um5Var.s();
                        q62Var2 = q62Var;
                        function5 = function10;
                        el8Var2 = el8Var4;
                        n11Var = n11Var2;
                    } else {
                        el8 el8Var5 = el8Var;
                        Function2 function11 = function3;
                        Function2 function12 = function2;
                        if (i16 == 1) {
                            um5Var.a0(2034425804);
                            k62 k62VarA4 = i62.a(w30Var, m11Var, um5Var, 0);
                            int iHashCode8 = Long.hashCode(t23.p(um5Var));
                            oq9 oq9VarY8 = um5Var.y();
                            el8 el8VarA9 = rja.A(um5Var, el8Var5);
                            um5Var.e0();
                            if (um5Var.C()) {
                                um5Var.k(function1);
                            } else {
                                um5Var.n0();
                            }
                            ep.P(um5Var, k62VarA4, q62Var3);
                            ep.P(um5Var, oq9VarY8, function12);
                            z8.v(iHashCode8, um5Var, q62Var, um5Var);
                            ep.P(um5Var, el8VarA9, function11);
                            el8 el8VarD3 = n10.d0(el8Var5, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13);
                            o4b o4bVarA2 = n4b.a(t30Var, n11Var2, um5Var, 48);
                            int iHashCode9 = Long.hashCode(t23.p(um5Var));
                            oq9 oq9VarY9 = um5Var.y();
                            el8 el8VarA10 = rja.A(um5Var, el8VarD3);
                            um5Var.e0();
                            if (um5Var.C()) {
                                um5Var.k(function1);
                            } else {
                                um5Var.n0();
                            }
                            ep.P(um5Var, o4bVarA2, q62Var3);
                            ep.P(um5Var, oq9VarY9, function12);
                            z8.v(iHashCode9, um5Var, q62Var, um5Var);
                            ep.P(um5Var, el8VarA10, function11);
                            n11Var = n11Var2;
                            q62 q62Var5 = q62Var;
                            n10.f(n10.e0(R.mipmap.ic_cb_gift_state_git, um5Var, 0), (String) null, bzb.l(el8Var5, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f)), (wl) null, lm2Var, 0.0f, (m52) null, um5Var, 24632, 104);
                            el8 el8VarD4 = n10.d0(el8Var5, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                            CelebrityGiftDetailBean celebrityGiftDetailBean5 = S6(mw8Var).c;
                            um5 um5Var10 = um5Var;
                            c6d.a(rja.G(R.string.cb_gift_upload_state_success1, new Object[]{String.valueOf(celebrityGiftDetailBean5 != null ? Integer.valueOf(celebrityGiftDetailBean5.getSendCount()) : null)}, um5Var), el8VarD4, n10.d(4284024069L), (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var10, 384, 0, 262120);
                            um5Var10.r();
                            el8 el8VarD5 = n10.d0(el8Var5, 0.0f, ((ee3) um5Var10.j(q9aVar2)).n0((((Context) um5Var10.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 13) / 375.0f), 0.0f, 0.0f, 13);
                            o4b o4bVarA3 = n4b.a(t30Var, n11Var, um5Var10, 48);
                            int iHashCode10 = Long.hashCode(t23.p(um5Var10));
                            oq9 oq9VarY10 = um5Var10.y();
                            el8 el8VarA11 = rja.A(um5Var10, el8VarD5);
                            um5Var10.e0();
                            if (um5Var10.C()) {
                                um5Var10.k(function1);
                            } else {
                                um5Var10.n0();
                            }
                            ep.P(um5Var10, o4bVarA3, q62Var3);
                            function5 = function12;
                            ep.P(um5Var10, oq9VarY10, function5);
                            z8.v(iHashCode10, um5Var10, q62Var5, um5Var10);
                            ep.P(um5Var10, el8VarA11, function11);
                            function3 = function11;
                            q62Var2 = q62Var5;
                            n10.f(n10.e0(R.mipmap.ic_cb_gift_state_time, um5Var10, 0), (String) null, bzb.l(el8Var5, ((ee3) um5Var10.j(q9aVar2)).n0((((Context) um5Var10.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f)), (wl) null, lm2Var, 0.0f, (m52) null, um5Var10, 24632, 104);
                            el8 el8VarD6 = n10.d0(el8Var5, ((ee3) um5Var10.j(q9aVar2)).n0((((Context) um5Var10.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                            el8Var2 = el8Var5;
                            CelebrityGiftDetailBean celebrityGiftDetailBean6 = S6(mw8Var).c;
                            String dateTimeString2 = TimeUtils.getDateTimeString(celebrityGiftDetailBean6 != null ? celebrityGiftDetailBean6.getUpTime() : 0L, "yyyy-MM-dd");
                            dateTimeString2.getClass();
                            c6d.a(rja.G(R.string.cb_gift_upload_state_success2, new Object[]{dateTimeString2}, um5Var10), el8VarD6, n10.d(4284024069L), (rk0) null, n43.B(um5Var10, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var10, 384, 0, 262120);
                            um5Var10.r();
                            c6d.a(rja.H(um5Var10, R.string.cb_gift_upload_state_success3), n10.d0(el8Var2, 0.0f, ((ee3) um5Var10.j(q9aVar2)).n0((((Context) um5Var10.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13), n10.d(4285092175L), (rk0) null, n43.B(um5Var10, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var10, 384, 0, 262120);
                            um5Var = um5Var10;
                            um5Var.r();
                            um5Var.s();
                        } else {
                            q62Var2 = q62Var;
                            n11Var = n11Var2;
                            function5 = function12;
                            function3 = function11;
                            el8Var2 = el8Var5;
                            um5Var.a0(-1354435659);
                            um5Var.s();
                        }
                    }
                }
                i6 = 1;
                ka1.a(new x77(1.0f, true), um5Var, 0);
                if (S6(mw8Var).a != -2) {
                    um5Var.a0(-1354089389);
                    el8 el8Var6 = el8Var2;
                    el8 el8VarB = t52.b(m11Var2, and.p(bzb.n(bzb.g(n10.d0(el8Var6, 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 7), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 276) / 375.0f)), (S6(mw8Var).a != 3 || S6(mw8Var).b) ? 0.5f : 1.0f));
                    if (T6() == 2) {
                        i7 = R.mipmap.ic_cb_gift_create_normal;
                    } else {
                        i7 = R.mipmap.ic_cb_gift_create_high;
                    }
                    el8 el8VarB2 = d60.B(el8VarB, n10.e0(i7, um5Var, 0), (lm2) null, 0.0f, (m52) null, 62);
                    mw8Var2 = mw8Var;
                    zF = um5Var.f(mw8Var2) | um5Var.h(this);
                    objO = um5Var.O();
                    if (zF || objO == rs7Var2) {
                        obj3 = objO;
                        Function0 function13 = new Function0(this) { // from class: lu1
                            public final /* synthetic */ CelebrityGiftDetailFragment b;

                            {
                                this.b = this;
                            }

                            public final Object invoke() {
                                int i17 = i6;
                                mw8 mw8Var3 = mw8Var2;
                                CelebrityGiftDetailFragment celebrityGiftDetailFragment = this.b;
                                switch (i17) {
                                    case 0:
                                        if (celebrityGiftDetailFragment.T6() == 2) { // [ROLE: Agency / Official]
                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Approved_Click_Play_Preview_1780);
                                        } else {
                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Approved_Click_Preview_1780);
                                        }
                                        CelebrityGiftDetailBean celebrityGiftDetailBean7 = ((mu1) mw8Var3.getValue()).c;
                                        if (celebrityGiftDetailBean7 != null) { // [ROLE: Agency / Official]
                                            String vggUrl = celebrityGiftDetailBean7.getVggUrl();
                                            String voiceUrl = celebrityGiftDetailBean7.getVoiceUrl();
                                            int i18 = celebrityGiftDetailBean7.getCyclesNumber() == 0 ? 1 : 2;
                                            Bundle bundleE = zk3.e("onlineUrl", vggUrl, "onlineVoice", voiceUrl);
                                            bundleE.putInt("repeatCount", i18);
                                            CelebrityGiftPreViewDialog celebrityGiftPreViewDialog = new CelebrityGiftPreViewDialog();
                                            celebrityGiftPreViewDialog.setArguments(bundleE);
                                            celebrityGiftPreViewDialog.show(celebrityGiftDetailFragment.getChildFragmentManager(), "CelebrityGiftPreViewDialog");
                                        }
                                        break;
                                    default:
                                        int i19 = ((mu1) mw8Var3.getValue()).a;
                                        if (i19 == 2 || i19 == 0 || i19 == 4 || i19 == 1) {
                                            if (!((mu1) mw8Var3.getValue()).b) {
                                                if (celebrityGiftDetailFragment.T6() == 2) { // [ROLE: Agency / Official]
                                                    if (((mu1) mw8Var3.getValue()).a == 2) {
                                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Regular_Click_Reup_1780);
                                                    } else {
                                                        CelebrityGiftDetailBean celebrityGiftDetailBean8 = ((mu1) mw8Var3.getValue()).c;
                                                        if (celebrityGiftDetailBean8 == null || celebrityGiftDetailBean8.getStatus() != 4) { // [ROLE: Agency / Official]
                                                            CelebrityGiftDetailBean celebrityGiftDetailBean9 = ((mu1) mw8Var3.getValue()).c;
                                                            if (celebrityGiftDetailBean9 == null || celebrityGiftDetailBean9.getGiftStatus() != 1) { // [ROLE: Agency / Official]
                                                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Regular_Click_Upload_1780);
                                                            } else {
                                                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Click_Edit_1780);
                                                            }
                                                        } else {
                                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Rejected_Click_Reupload__1780);
                                                        }
                                                    }
                                                } else if (((mu1) mw8Var3.getValue()).a == 2) {
                                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Adv_Click_Reupload_1780);
                                                } else {
                                                    CelebrityGiftDetailBean celebrityGiftDetailBean10 = ((mu1) mw8Var3.getValue()).c;
                                                    if (celebrityGiftDetailBean10 == null || celebrityGiftDetailBean10.getStatus() != 4) {
                                                        CelebrityGiftDetailBean celebrityGiftDetailBean11 = ((mu1) mw8Var3.getValue()).c;
                                                        if (celebrityGiftDetailBean11 == null || celebrityGiftDetailBean11.getGiftStatus() != 1) {
                                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Adv_Click_Upload_1780);
                                                        } else {
                                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Click_Edit_1780);
                                                        }
                                                    } else {
                                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Rejected_Click_Reupload_1780);
                                                    }
                                                }
                                                CelebrityGiftDetailBean celebrityGiftDetailBean12 = ((mu1) mw8Var3.getValue()).c;
                                                if (celebrityGiftDetailBean12 != null) {
                                                    ug ugVar = celebrityGiftDetailFragment.c;
                                                    int i110 = CelebrityGiftEditActivity.l;
                                                    Context contextRequireContext = celebrityGiftDetailFragment.requireContext();
                                                    contextRequireContext.getClass();
                                                    int iT6 = celebrityGiftDetailFragment.T6();
                                                    int iT7 = celebrityGiftDetailFragment.T6();
                                                    CelebrityGiftInfoBean celebrityGiftInfoBean = celebrityGiftDetailFragment.a;
                                                    String strValueOf = null;
                                                    if (iT7 != 2) {
                                                        strValueOf = String.valueOf(celebrityGiftInfoBean != null ? Long.valueOf(celebrityGiftInfoBean.getErbanNo()) : null);
                                                    } else if (celebrityGiftInfoBean != null) {
                                                        strValueOf = celebrityGiftInfoBean.getNick();
                                                    }
                                                    Intent intent = new Intent(contextRequireContext, CelebrityGiftEditActivity.class);
                                                    intent.putExtra("type", iT6);
                                                    intent.putExtra("giftInfo", celebrityGiftDetailBean12);
                                                    intent.putExtra("name", strValueOf);
                                                    ugVar.a(intent);
                                                }
                                            }
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        um5Var.k0(function13);
                        obj3 = function13;
                    }
                    obj3 = objO;
                    el8 el8VarM2 = ml2.m(el8VarB2, false, (String) null, (Function0) obj3, 15);
                    o4b o4bVarA4 = n4b.a(u30Var, n11Var, um5Var, 54);
                    int iHashCode11 = Long.hashCode(t23.p(um5Var));
                    oq9 oq9VarY11 = um5Var.y();
                    el8 el8VarA12 = rja.A(um5Var, el8VarM2);
                    um5Var.e0();
                    if (um5Var.C()) {
                        um5Var.k(function1);
                    } else {
                        um5Var.n0();
                    }
                    ep.P(um5Var, o4bVarA4, q62Var3);
                    ep.P(um5Var, oq9VarY11, function5);
                    z8.v(iHashCode11, um5Var, q62Var2, um5Var);
                    ep.P(um5Var, el8VarA12, function3);
                    if (S6(mw8Var2).a == 1) {
                        i8 = R.mipmap.ic_cb_gift_state_edit;
                    } else {
                        i8 = R.mipmap.ic_cb_gift_state_create;
                    }
                    n10.f(n10.e0(i8, um5Var, 0), (String) null, bzb.l(el8Var6, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f)), (wl) null, lm2Var, 0.0f, (m52) null, um5Var, 24632, 104);
                    el8 el8VarD7 = n10.d0(el8Var6, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                    i9 = S6(mw8Var2).a;
                    if (i9 == 1) {
                        i10 = R.string.edit;
                    } else if (i9 == 2) {
                        i10 = R.string.reupload;
                    } else {
                        i10 = R.string.upload;
                    }
                    um5 um5Var11 = um5Var;
                    c6d.a(rja.H(um5Var, i10), el8VarD7, k52.c, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var11, 384, 0, 262120);
                    um5Var = um5Var11;
                    um5Var.r();
                    um5Var.s();
                } else {
                    um5Var.a0(-1349259403);
                    um5Var.s();
                }
                um5Var.r();
            }
            el8Var2 = el8Var;
            n11Var = n11Var2;
            q62Var2 = q62Var;
            function5 = function2;
            i6 = 1;
            ka1.a(new x77(1.0f, true), um5Var, 0);
            if (S6(mw8Var).a != -2) {
                um5Var.a0(-1354089389);
                el8 el8Var7 = el8Var2;
                el8 el8VarB3 = t52.b(m11Var2, and.p(bzb.n(bzb.g(n10.d0(el8Var7, 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 7), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 276) / 375.0f)), (S6(mw8Var).a != 3 || S6(mw8Var).b) ? 0.5f : 1.0f));
                if (T6() == 2) {
                    i7 = R.mipmap.ic_cb_gift_create_normal;
                } else {
                    i7 = R.mipmap.ic_cb_gift_create_high;
                }
                el8 el8VarB4 = d60.B(el8VarB3, n10.e0(i7, um5Var, 0), (lm2) null, 0.0f, (m52) null, 62);
                mw8Var2 = mw8Var;
                zF = um5Var.f(mw8Var2) | um5Var.h(this);
                objO = um5Var.O();
                if (zF) {
                    obj3 = objO;
                    Function0 function14 = new Function0(this) { // from class: lu1
                        public final /* synthetic */ CelebrityGiftDetailFragment b;

                        {
                            this.b = this;
                        }

                        public final Object invoke() {
                            int i17 = i6;
                            mw8 mw8Var3 = mw8Var2;
                            CelebrityGiftDetailFragment celebrityGiftDetailFragment = this.b;
                            switch (i17) {
                                case 0:
                                    if (celebrityGiftDetailFragment.T6() == 2) {
                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Approved_Click_Play_Preview_1780);
                                    } else {
                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Approved_Click_Preview_1780);
                                    }
                                    CelebrityGiftDetailBean celebrityGiftDetailBean7 = ((mu1) mw8Var3.getValue()).c;
                                    if (celebrityGiftDetailBean7 != null) {
                                        String vggUrl = celebrityGiftDetailBean7.getVggUrl();
                                        String voiceUrl = celebrityGiftDetailBean7.getVoiceUrl();
                                        int i18 = celebrityGiftDetailBean7.getCyclesNumber() == 0 ? 1 : 2;
                                        Bundle bundleE = zk3.e("onlineUrl", vggUrl, "onlineVoice", voiceUrl);
                                        bundleE.putInt("repeatCount", i18);
                                        CelebrityGiftPreViewDialog celebrityGiftPreViewDialog = new CelebrityGiftPreViewDialog();
                                        celebrityGiftPreViewDialog.setArguments(bundleE);
                                        celebrityGiftPreViewDialog.show(celebrityGiftDetailFragment.getChildFragmentManager(), "CelebrityGiftPreViewDialog");
                                    }
                                    break;
                                default:
                                    int i19 = ((mu1) mw8Var3.getValue()).a;
                                    if (i19 == 2 || i19 == 0 || i19 == 4 || i19 == 1) {
                                        if (!((mu1) mw8Var3.getValue()).b) {
                                            if (celebrityGiftDetailFragment.T6() == 2) {
                                                if (((mu1) mw8Var3.getValue()).a == 2) {
                                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Regular_Click_Reup_1780);
                                                } else {
                                                    CelebrityGiftDetailBean celebrityGiftDetailBean8 = ((mu1) mw8Var3.getValue()).c;
                                                    if (celebrityGiftDetailBean8 == null || celebrityGiftDetailBean8.getStatus() != 4) {
                                                        CelebrityGiftDetailBean celebrityGiftDetailBean9 = ((mu1) mw8Var3.getValue()).c;
                                                        if (celebrityGiftDetailBean9 == null || celebrityGiftDetailBean9.getGiftStatus() != 1) {
                                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Regular_Click_Upload_1780);
                                                        } else {
                                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Click_Edit_1780);
                                                        }
                                                    } else {
                                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Rejected_Click_Reupload__1780);
                                                    }
                                                }
                                            } else if (((mu1) mw8Var3.getValue()).a == 2) {
                                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Adv_Click_Reupload_1780);
                                            } else {
                                                CelebrityGiftDetailBean celebrityGiftDetailBean10 = ((mu1) mw8Var3.getValue()).c;
                                                if (celebrityGiftDetailBean10 == null || celebrityGiftDetailBean10.getStatus() != 4) {
                                                    CelebrityGiftDetailBean celebrityGiftDetailBean11 = ((mu1) mw8Var3.getValue()).c;
                                                    if (celebrityGiftDetailBean11 == null || celebrityGiftDetailBean11.getGiftStatus() != 1) {
                                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Adv_Click_Upload_1780);
                                                    } else {
                                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Click_Edit_1780);
                                                    }
                                                } else {
                                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Rejected_Click_Reupload_1780);
                                                }
                                            }
                                            CelebrityGiftDetailBean celebrityGiftDetailBean12 = ((mu1) mw8Var3.getValue()).c;
                                            if (celebrityGiftDetailBean12 != null) {
                                                ug ugVar = celebrityGiftDetailFragment.c;
                                                int i110 = CelebrityGiftEditActivity.l;
                                                Context contextRequireContext = celebrityGiftDetailFragment.requireContext();
                                                contextRequireContext.getClass();
                                                int iT6 = celebrityGiftDetailFragment.T6();
                                                int iT7 = celebrityGiftDetailFragment.T6();
                                                CelebrityGiftInfoBean celebrityGiftInfoBean = celebrityGiftDetailFragment.a;
                                                String strValueOf = null;
                                                if (iT7 != 2) {
                                                    strValueOf = String.valueOf(celebrityGiftInfoBean != null ? Long.valueOf(celebrityGiftInfoBean.getErbanNo()) : null);
                                                } else if (celebrityGiftInfoBean != null) {
                                                    strValueOf = celebrityGiftInfoBean.getNick();
                                                }
                                                Intent intent = new Intent(contextRequireContext, CelebrityGiftEditActivity.class);
                                                intent.putExtra("type", iT6);
                                                intent.putExtra("giftInfo", celebrityGiftDetailBean12);
                                                intent.putExtra("name", strValueOf);
                                                ugVar.a(intent);
                                            }
                                        }
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    um5Var.k0(function14);
                    obj3 = function14;
                } else {
                    obj3 = objO;
                    Function0 function15 = new Function0(this) { // from class: lu1
                        public final /* synthetic */ CelebrityGiftDetailFragment b;

                        {
                            this.b = this;
                        }

                        public final Object invoke() {
                            int i17 = i6;
                            mw8 mw8Var3 = mw8Var2;
                            CelebrityGiftDetailFragment celebrityGiftDetailFragment = this.b;
                            switch (i17) {
                                case 0:
                                    if (celebrityGiftDetailFragment.T6() == 2) {
                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Approved_Click_Play_Preview_1780);
                                    } else {
                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Approved_Click_Preview_1780);
                                    }
                                    CelebrityGiftDetailBean celebrityGiftDetailBean7 = ((mu1) mw8Var3.getValue()).c;
                                    if (celebrityGiftDetailBean7 != null) {
                                        String vggUrl = celebrityGiftDetailBean7.getVggUrl();
                                        String voiceUrl = celebrityGiftDetailBean7.getVoiceUrl();
                                        int i18 = celebrityGiftDetailBean7.getCyclesNumber() == 0 ? 1 : 2;
                                        Bundle bundleE = zk3.e("onlineUrl", vggUrl, "onlineVoice", voiceUrl);
                                        bundleE.putInt("repeatCount", i18);
                                        CelebrityGiftPreViewDialog celebrityGiftPreViewDialog = new CelebrityGiftPreViewDialog();
                                        celebrityGiftPreViewDialog.setArguments(bundleE);
                                        celebrityGiftPreViewDialog.show(celebrityGiftDetailFragment.getChildFragmentManager(), "CelebrityGiftPreViewDialog");
                                    }
                                    break;
                                default:
                                    int i19 = ((mu1) mw8Var3.getValue()).a;
                                    if (i19 == 2 || i19 == 0 || i19 == 4 || i19 == 1) {
                                        if (!((mu1) mw8Var3.getValue()).b) {
                                            if (celebrityGiftDetailFragment.T6() == 2) {
                                                if (((mu1) mw8Var3.getValue()).a == 2) {
                                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Regular_Click_Reup_1780);
                                                } else {
                                                    CelebrityGiftDetailBean celebrityGiftDetailBean8 = ((mu1) mw8Var3.getValue()).c;
                                                    if (celebrityGiftDetailBean8 == null || celebrityGiftDetailBean8.getStatus() != 4) {
                                                        CelebrityGiftDetailBean celebrityGiftDetailBean9 = ((mu1) mw8Var3.getValue()).c;
                                                        if (celebrityGiftDetailBean9 == null || celebrityGiftDetailBean9.getGiftStatus() != 1) {
                                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Regular_Click_Upload_1780);
                                                        } else {
                                                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Click_Edit_1780);
                                                        }
                                                    } else {
                                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Rejected_Click_Reupload__1780);
                                                    }
                                                }
                                            } else if (((mu1) mw8Var3.getValue()).a == 2) {
                                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Adv_Click_Reupload_1780);
                                            } else {
                                                CelebrityGiftDetailBean celebrityGiftDetailBean10 = ((mu1) mw8Var3.getValue()).c;
                                                if (celebrityGiftDetailBean10 == null || celebrityGiftDetailBean10.getStatus() != 4) {
                                                    CelebrityGiftDetailBean celebrityGiftDetailBean11 = ((mu1) mw8Var3.getValue()).c;
                                                    if (celebrityGiftDetailBean11 == null || celebrityGiftDetailBean11.getGiftStatus() != 1) {
                                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Adv_Click_Upload_1780);
                                                    } else {
                                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Click_Edit_1780);
                                                    }
                                                } else {
                                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Rejected_Click_Reupload_1780);
                                                }
                                            }
                                            CelebrityGiftDetailBean celebrityGiftDetailBean12 = ((mu1) mw8Var3.getValue()).c;
                                            if (celebrityGiftDetailBean12 != null) {
                                                ug ugVar = celebrityGiftDetailFragment.c;
                                                int i110 = CelebrityGiftEditActivity.l;
                                                Context contextRequireContext = celebrityGiftDetailFragment.requireContext();
                                                contextRequireContext.getClass();
                                                int iT6 = celebrityGiftDetailFragment.T6();
                                                int iT7 = celebrityGiftDetailFragment.T6();
                                                CelebrityGiftInfoBean celebrityGiftInfoBean = celebrityGiftDetailFragment.a;
                                                String strValueOf = null;
                                                if (iT7 != 2) {
                                                    strValueOf = String.valueOf(celebrityGiftInfoBean != null ? Long.valueOf(celebrityGiftInfoBean.getErbanNo()) : null);
                                                } else if (celebrityGiftInfoBean != null) {
                                                    strValueOf = celebrityGiftInfoBean.getNick();
                                                }
                                                Intent intent = new Intent(contextRequireContext, CelebrityGiftEditActivity.class);
                                                intent.putExtra("type", iT6);
                                                intent.putExtra("giftInfo", celebrityGiftDetailBean12);
                                                intent.putExtra("name", strValueOf);
                                                ugVar.a(intent);
                                            }
                                        }
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    um5Var.k0(function15);
                    obj3 = function15;
                }
                obj3 = objO;
                el8 el8VarM3 = ml2.m(el8VarB4, false, (String) null, (Function0) obj3, 15);
                o4b o4bVarA5 = n4b.a(u30Var, n11Var, um5Var, 54);
                int iHashCode12 = Long.hashCode(t23.p(um5Var));
                oq9 oq9VarY12 = um5Var.y();
                el8 el8VarA13 = rja.A(um5Var, el8VarM3);
                um5Var.e0();
                if (um5Var.C()) {
                    um5Var.k(function1);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, o4bVarA5, q62Var3);
                ep.P(um5Var, oq9VarY12, function5);
                z8.v(iHashCode12, um5Var, q62Var2, um5Var);
                ep.P(um5Var, el8VarA13, function3);
                if (S6(mw8Var2).a == 1) {
                    i8 = R.mipmap.ic_cb_gift_state_edit;
                } else {
                    i8 = R.mipmap.ic_cb_gift_state_create;
                }
                n10.f(n10.e0(i8, um5Var, 0), (String) null, bzb.l(el8Var7, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f)), (wl) null, lm2Var, 0.0f, (m52) null, um5Var, 24632, 104);
                el8 el8VarD8 = n10.d0(el8Var7, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                i9 = S6(mw8Var2).a;
                if (i9 == 1) {
                    i10 = R.string.edit;
                } else if (i9 == 2) {
                    i10 = R.string.reupload;
                } else {
                    i10 = R.string.upload;
                }
                um5 um5Var12 = um5Var;
                c6d.a(rja.H(um5Var, i10), el8VarD8, k52.c, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var12, 384, 0, 262120);
                um5Var = um5Var12;
                um5Var.r();
                um5Var.s();
            } else {
                um5Var.a0(-1349259403);
                um5Var.s();
            }
            um5Var.r();
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.e(new i43(this, nu1Var, i, 18));
        }
    }

    public final int T6() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(-470643522, true, new bl(this, 26)));
        return composeView;
    }
}