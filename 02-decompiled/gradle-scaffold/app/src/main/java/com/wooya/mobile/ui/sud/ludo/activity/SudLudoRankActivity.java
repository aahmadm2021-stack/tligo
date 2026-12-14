package com.wooya.mobile.ui.sud.ludo.activity;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.j;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.sud.bean.SudGameLevelInfoBean;
import com.tongdaxing.xchat_core.sud.bean.SudGameRankListBean;
import com.tongdaxing.xchat_core.sud.bean.SudGameRankUserBean;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.ui.sud.ludo.activity.SudLudoRankActivity;
import com.wooya.mobile.ui.sud.ludo.viewmodel.SudLudoRankViewModel;
import defpackage.e81;
import defpackage.ebc;
import defpackage.eu;
import defpackage.gs7;
import defpackage.iw;
import defpackage.js5;
import defpackage.kc;
import defpackage.kgc;
import defpackage.lzb;
import defpackage.mb;
import defpackage.qgc;
import defpackage.rb;
import defpackage.s14;
import defpackage.sgc;
import defpackage.v71;
import defpackage.vvb;
import io.agora.rtc2.internal.AudioRoutingController;
import io.agora.rtc2.internal.Marshallable;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
public final class SudLudoRankActivity extends BaseActivity<h66, BaseMvpPresenter<h66>> implements h66 {
    public static final /* synthetic */ int e = 0;
    public final ta7 d = kotlin.a.b(new qgc(this, 0));

    public final void B1(final int i, final SudGameRankUserBean sudGameRankUserBean, final boolean z, final Function1 function1, kd2 kd2Var, final int i2) {
        int i3;
        wga wgaVarT;
        Function2 function2;
        int i4;
        boolean z2;
        Object obj;
        Function0 function0;
        Function0 function3;
        el8 el8Var;
        q9a q9aVar;
        float fN0;
        Object obj2;
        gia giaVar = n43.h;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-2066716113);
        if ((i2 & 6) == 0) {
            i3 = (um5Var.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= um5Var.h(sudGameRankUserBean) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= um5Var.g(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= um5Var.h(function1) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? um5Var.f(this) : um5Var.h(this) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE;
        }
        int i5 = i3;
        if (um5Var.R(i5 & 1, (i5 & 9363) != 9362)) {
            if (sudGameRankUserBean == null) {
                wgaVarT = um5Var.t();
                if (wgaVarT == null) {
                    return;
                }
                final int i6 = 0;
                function2 = new Function2(this) { // from class: rgc
                    public final /* synthetic */ SudLudoRankActivity b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj3, Object obj4) {
                        int i7 = i6;
                        int i8 = i2;
                        switch (i7) {
                            case 0:
                                kd2 kd2Var2 = (kd2) obj3;
                                ((Integer) obj4).getClass();
                                int i9 = SudLudoRankActivity.e;
                                this.b.B1(i, sudGameRankUserBean, z, function1, kd2Var2, hda.X(i8 | 1));
                                break;
                            default:
                                kd2 kd2Var3 = (kd2) obj3;
                                ((Integer) obj4).getClass();
                                int i10 = SudLudoRankActivity.e;
                                this.b.B1(i, sudGameRankUserBean, z, function1, kd2Var3, hda.X(i8 | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                el8 el8Var2 = bl8.a;
                el8 el8VarE = bzb.e(el8Var2, 1.0f);
                d84 d84Var = fp.b;
                float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 64) / 375.0f;
                q9a q9aVar2 = te2.h;
                el8 el8VarG = bzb.g(el8VarE, ((ee3) um5Var.j(q9aVar2)).n0(f));
                o11 o11Var = kd6.c;
                p68 p68VarC = ka1.c(o11Var, false);
                int iHashCode = Long.hashCode(um5Var.T);
                oq9 oq9VarL = um5Var.l();
                el8 el8VarA = rja.A(um5Var, el8VarG);
                uc2.r0.getClass();
                um5Var.e0();
                boolean z3 = um5Var.S;
                Function0 function4 = d67.T;
                if (z3) {
                    um5Var.k(function4);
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
                ux4 ux4Var = bzb.c;
                if (z) {
                    i4 = Intrinsics.b(L1(), GameConfigBean.Companion.getGAME_MARK_LUDO()) ? R.mipmap.ic_sud_ludu_game_rank_user_bg2 : R.mipmap.ic_sud_domino_game_rank_user_bg2;
                } else {
                    i4 = R.mipmap.ic_sud_ludu_game_rank_user_bg1;
                }
                androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(i4, um5Var, 0);
                ic4 ic4Var = km2.g;
                n10.f(aVarE0, UiStateKt.toastDefault, ux4Var, (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 25016, 104);
                el8 el8VarD0 = n10.d0(bzb.e(n10.d0(el8Var2, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 13), 1.0f), 0.0f, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 11);
                n11 n11Var = kd6.m;
                t30 t30Var = y00.a;
                o4b o4bVarA = n4b.a(t30Var, n11Var, um5Var, 48);
                int iHashCode2 = Long.hashCode(um5Var.T);
                oq9 oq9VarL2 = um5Var.l();
                el8 el8VarA2 = rja.A(um5Var, el8VarD0);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(function4);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, o4bVarA, q62Var);
                ep.P(um5Var, oq9VarL2, q62Var2);
                z8.v(iHashCode2, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA2, q62Var4);
                el8 el8VarN = bzb.n(el8Var2, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 71) / 375.0f));
                o11 o11Var2 = kd6.g;
                p68 p68VarC2 = ka1.c(o11Var2, false);
                int iHashCode3 = Long.hashCode(um5Var.T);
                oq9 oq9VarL3 = um5Var.l();
                el8 el8VarA3 = rja.A(um5Var, el8VarN);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(function4);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, p68VarC2, q62Var);
                ep.P(um5Var, oq9VarL3, q62Var2);
                z8.v(iHashCode3, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA3, q62Var4);
                String strValueOf = i <= 0 ? "50+" : String.valueOf(i);
                long jD = n10.d(4294762358L);
                long jB = n43.B(um5Var, 18);
                g95 g95Var = g95.h;
                c6d.a(strValueOf, el8Var2, jD, (rk0) null, jB, (c95) null, g95Var, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573296, 0, 262056);
                um5Var.p(true);
                el8 el8VarL = bzb.l(el8Var2, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f));
                h4b h4bVar = i4b.a;
                el8 el8VarJ = l06.j(n0f.f(el8VarL, h4bVar), ((ee3) um5Var.j(q9aVar2)).n0(((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels / 375.0f), n10.b(-143232), h4bVar);
                int i7 = i5 & 7168;
                boolean zH = (i7 == 2048) | um5Var.h(sudGameRankUserBean);
                Object objO = um5Var.O();
                rs7 rs7Var = id2.a;
                if (zH || objO == rs7Var) {
                    z2 = false;
                    sgc sgcVar = new sgc(function1, sudGameRankUserBean, false ? 1 : 0);
                    um5Var.k0(sgcVar);
                    obj = sgcVar;
                } else {
                    z2 = false;
                    obj = objO;
                }
                and.b(com.tongdaxing.erban.libcommon.glide.a.U(sudGameRankUserBean.getAvatar()), UiStateKt.toastDefault, ml2.m(el8VarJ, z2, (String) null, (Function0) obj, 15), km2.a, (r52) null, um5Var, 1572912, 1976);
                el8 el8VarB = bzb.b(n10.d0(el8Var2, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 10).v(new x77(1.0f, true)), 1.0f);
                k62 k62VarA = i62.a(y00.d, kd6.o, um5Var, 6);
                int iHashCode4 = Long.hashCode(um5Var.T);
                oq9 oq9VarL4 = um5Var.l();
                el8 el8VarA4 = rja.A(um5Var, el8VarB);
                um5Var.e0();
                if (um5Var.S) {
                    function0 = function4;
                    um5Var.k(function0);
                } else {
                    function0 = function4;
                    um5Var.n0();
                }
                ep.P(um5Var, k62VarA, q62Var);
                ep.P(um5Var, oq9VarL4, q62Var2);
                z8.v(iHashCode4, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA4, q62Var4);
                o4b o4bVarA2 = n4b.a(t30Var, n11Var, um5Var, 48);
                int iHashCode5 = Long.hashCode(um5Var.T);
                oq9 oq9VarL5 = um5Var.l();
                el8 el8VarA5 = rja.A(um5Var, el8Var2);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(function0);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, o4bVarA2, q62Var);
                ep.P(um5Var, oq9VarL5, q62Var2);
                z8.v(iHashCode5, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA5, q62Var4);
                el8 el8VarG2 = wt6.g(bzb.o(el8Var2, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 130) / 375.0f), 1));
                String nick = sudGameRankUserBean.getNick();
                if (nick == null) {
                    nick = UiStateKt.toastDefault;
                }
                Function0 function5 = function0;
                c6d.a(nick, el8VarG2, n10.d(4294967295L), (rk0) null, n43.B(um5Var, 16), (c95) null, g95Var, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 262056);
                and.b(sudGameRankUserBean.getCountryIcon(), UiStateKt.toastDefault, bzb.m(n10.d0(el8Var2, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 21) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f)), km2.b, (r52) null, um5Var, 1572912, 1976);
                um5Var.p(true);
                c6d.a(rja.G(R.string.me_user_id2, new Object[]{String.valueOf(sudGameRankUserBean.getErbanNo())}, um5Var), el8Var2, n10.d(2147483648L), (rk0) null, n43.B(um5Var, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 432, 0, 262120);
                um5Var.p(true);
                p68 p68VarC3 = ka1.c(o11Var, false);
                int iHashCode6 = Long.hashCode(um5Var.T);
                oq9 oq9VarL6 = um5Var.l();
                el8 el8VarA6 = rja.A(um5Var, el8Var2);
                um5Var.e0();
                if (um5Var.S) {
                    function3 = function5;
                    um5Var.k(function3);
                } else {
                    function3 = function5;
                    um5Var.n0();
                }
                ep.P(um5Var, p68VarC3, q62Var);
                ep.P(um5Var, oq9VarL6, q62Var2);
                z8.v(iHashCode6, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA6, q62Var4);
                el8 el8VarF = wt6.f(um5Var, bzb.l(n10.d0(el8Var2, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 29) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f)));
                SudGameLevelInfoBean levelVO = sudGameRankUserBean.getLevelVO();
                and.b(levelVO != null ? levelVO.getLevelUrl() : null, UiStateKt.toastDefault, el8VarF, ic4Var, (r52) null, um5Var, 1572912, 1976);
                if (z) {
                    um5Var.a0(1772497157);
                    el8 el8VarS = n10.s(zk3.d((ee3) um5Var.j(q9aVar2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f, bzb.m(n10.d0(el8Var2, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 9) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 12), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 68) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f))), n10.d(4294744336L), giaVar);
                    boolean z4 = i7 == 2048;
                    Object objO2 = um5Var.O();
                    if (z4 || objO2 == rs7Var) {
                        kc kcVar = new kc(8, function1);
                        um5Var.k0(kcVar);
                        obj2 = kcVar;
                    } else {
                        obj2 = objO2;
                    }
                    el8 el8VarM = ml2.m(el8VarS, false, (String) null, (Function0) obj2, 15);
                    p68 p68VarC4 = ka1.c(o11Var2, false);
                    int iHashCode7 = Long.hashCode(um5Var.T);
                    oq9 oq9VarL7 = um5Var.l();
                    el8 el8VarA7 = rja.A(um5Var, el8VarM);
                    um5Var.e0();
                    if (um5Var.S) {
                        um5Var.k(function3);
                    } else {
                        um5Var.n0();
                    }
                    ep.P(um5Var, p68VarC4, q62Var);
                    ep.P(um5Var, oq9VarL7, q62Var2);
                    z8.v(iHashCode7, um5Var, q62Var3, um5Var);
                    ep.P(um5Var, el8VarA7, q62Var4);
                    el8Var = el8Var2;
                    el8 el8VarG3 = wt6.g(n10.d0(el8Var2, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 0.0f, 0.0f, 14));
                    String strH = rja.H(um5Var, R.string.go_upgradle);
                    long jD2 = n10.d(4294893138L);
                    long jB2 = n43.B(um5Var, 10);
                    g95 g95Var2 = g95.j;
                    c7d c7dVar = new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927);
                    um5Var.a0(527640306);
                    l06.b(strH, el8VarG3, jD2, jB2, (c95) null, g95Var2, new h2d(3), 0L, 0, false, 1, 0, gs7.a((ee3) um5Var.j(q9aVar2), ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels / 375.0f, (ee3) um5Var.j(q9aVar2), um5Var, false), n10.b(-7126521), false, c7dVar, (sc1) null, (wl) null, um5Var, 196992, 48, 431952);
                    um5Var = um5Var;
                    um5Var.p(true);
                    um5Var.p(false);
                    q9aVar = q9aVar2;
                } else {
                    um5Var.a0(1774127323);
                    Integer numValueOf2 = null;
                    el8 el8VarS2 = n10.s(zk3.d((ee3) um5Var.j(q9aVar2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f, bzb.m(n10.d0(el8Var2, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 12), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 56) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f))), n10.b(855638016), giaVar);
                    p68 p68VarC5 = ka1.c(o11Var2, false);
                    int iHashCode8 = Long.hashCode(um5Var.T);
                    oq9 oq9VarL8 = um5Var.l();
                    el8 el8VarA8 = rja.A(um5Var, el8VarS2);
                    um5Var.e0();
                    if (um5Var.S) {
                        um5Var.k(function3);
                    } else {
                        um5Var.n0();
                    }
                    ep.P(um5Var, p68VarC5, q62Var);
                    ep.P(um5Var, oq9VarL8, q62Var2);
                    z8.v(iHashCode8, um5Var, q62Var3, um5Var);
                    ep.P(um5Var, el8VarA8, q62Var4);
                    SudGameLevelInfoBean levelVO2 = sudGameRankUserBean.getLevelVO();
                    if (levelVO2 != null) {
                        numValueOf2 = Integer.valueOf(levelVO2.getStar());
                    }
                    el8Var = el8Var2;
                    q9aVar = q9aVar2;
                    c6d.a(String.valueOf(numValueOf2), wa1.a.a(el8Var2, o11Var2), n10.b(-204938), (rk0) null, n43.B(um5Var, 12), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), um5Var, 0, 0, 130024);
                    um5Var = um5Var;
                    um5Var.p(true);
                    um5Var.p(false);
                }
                q9a q9aVar3 = q9aVar;
                el8 el8VarD1 = n10.d0(el8Var, 0.0f, ((ee3) um5Var.j(q9aVar3)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 21) / 375.0f), 0.0f, 0.0f, 13);
                if (z) {
                    um5Var.a0(1581291755);
                    fN0 = ((ee3) um5Var.j(q9aVar3)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f);
                } else {
                    um5Var.a0(1581292139);
                    fN0 = ((ee3) um5Var.j(q9aVar3)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f);
                }
                um5Var.p(false);
                n10.f(n10.e0(R.mipmap.ic_sud_ludu_game_rank_star, um5Var, 0), UiStateKt.toastDefault, wt6.f(um5Var, bzb.l(el8VarD1, fN0)), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
                z8.x(um5Var, true, true, true);
            }
            wgaVarT.d = function2;
        }
        um5Var.U();
        wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            final int i8 = 1;
            function2 = new Function2(this) { // from class: rgc
                public final /* synthetic */ SudLudoRankActivity b;

                {
                    this.b = this;
                }

                public final Object invoke(Object obj3, Object obj4) {
                    int i9 = i8;
                    int i10 = i2;
                    switch (i9) {
                        case 0:
                            kd2 kd2Var2 = (kd2) obj3;
                            ((Integer) obj4).getClass();
                            int i11 = SudLudoRankActivity.e;
                            this.b.B1(i, sudGameRankUserBean, z, function1, kd2Var2, hda.X(i10 | 1));
                            break;
                        default:
                            kd2 kd2Var3 = (kd2) obj3;
                            ((Integer) obj4).getClass();
                            int i12 = SudLudoRankActivity.e;
                            this.b.B1(i, sudGameRankUserBean, z, function1, kd2Var3, hda.X(i10 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            wgaVarT.d = function2;
        }
    }

    public final void G1(int i, SudGameRankUserBean sudGameRankUserBean, Function1 function1, kd2 kd2Var, int i2) {
        int i3;
        int i4;
        d84 d84Var;
        int i5;
        float fN0;
        float fN1;
        float fN2;
        int i6;
        float fN3;
        float fN4;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1428470590);
        if ((i2 & 6) == 0) {
            i3 = (um5Var.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= um5Var.h(sudGameRankUserBean) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= um5Var.h(function1) ? 256 : 128;
        }
        if (!um5Var.R(i3 & 1, (i3 & 147) != 146)) {
            i4 = i;
            um5Var.U();
        } else if (sudGameRankUserBean == null) {
            um5Var.a0(-1031008897);
            um5Var.p(false);
            i4 = i;
        } else {
            um5Var.a0(-1031008896);
            if (i == 1) {
                um5Var.a0(535040155);
                d84Var = fp.b;
                i5 = ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 138;
            } else {
                um5Var.a0(535040571);
                d84Var = fp.b;
                i5 = ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 116;
            }
            d84 d84Var2 = te2.h;
            float fN5 = ((ee3) um5Var.j(d84Var2)).n0(i5 / 375.0f);
            um5Var.p(false);
            bl8 bl8Var = bl8.a;
            el8 el8VarN = bzb.n(bl8Var, fN5);
            o11 o11Var = kd6.c;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarN);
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
            String avatar = sudGameRankUserBean.getAvatar();
            o11 o11Var2 = kd6.d;
            wa1 wa1Var = wa1.a;
            el8 el8VarA2 = wa1Var.a(bl8Var, o11Var2);
            if (i == 1) {
                um5Var.a0(-333839007);
                fN0 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 21) / 375.0f);
            } else {
                um5Var.a0(-333838623);
                fN0 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f);
            }
            um5Var.p(false);
            el8 el8VarD0 = n10.d0(el8VarA2, 0.0f, fN0, 0.0f, 0.0f, 13);
            if (i == 1) {
                um5Var.a0(-333836927);
                fN1 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 86) / 375.0f);
            } else {
                um5Var.a0(-333836543);
                fN1 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 72) / 375.0f);
            }
            um5Var.p(false);
            el8 el8VarF = n0f.f(bzb.l(el8VarD0, fN1), i4b.a);
            boolean zH = ((i3 & 896) == 256) | um5Var.h(sudGameRankUserBean);
            Object objO = um5Var.O();
            if (zH || objO == id2.a) {
                objO = new sgc(function1, sudGameRankUserBean, 1);
                um5Var.k0(objO);
            }
            d84 d84Var3 = d84Var;
            and.b(avatar, UiStateKt.toastDefault, ml2.m(el8VarF, false, (String) null, (Function0) objO, 15), km2.a, (r52) null, um5Var, 1572912, 1976);
            if (i == 1) {
                um5Var.a0(-333827007);
                fN2 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 138) / 375.0f);
            } else {
                um5Var.a0(-333826591);
                fN2 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 116) / 375.0f);
            }
            um5Var.p(false);
            el8 el8VarL = bzb.l(bl8Var, fN2);
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            if (i != 1) {
                i6 = i != 2 ? R.string.ic_sud_ludu_game_rank_wear3 : R.string.ic_sud_ludu_game_rank_wear2;
            } else {
                i6 = R.string.ic_sud_ludu_game_rank_wear1;
            }
            coil3.compose.a aVarZ = ile.z(appGlobalVariable.getResourceOnlinePathById(i6), um5Var, 30);
            ic4 ic4Var = km2.g;
            i4 = i;
            n10.f(aVarZ, UiStateKt.toastDefault, el8VarL, (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24624, 104);
            if (i4 == 1) {
                um5Var.a0(-333803455);
                fN3 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 138) / 375.0f);
            } else {
                um5Var.a0(-333803039);
                fN3 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 112) / 375.0f);
            }
            um5Var.p(false);
            el8 el8VarE = bzb.e(n10.d0(bl8Var, 0.0f, fN3, 0.0f, 0.0f, 13), 1.0f);
            k62 k62VarA = i62.a(y00.c, kd6.o, um5Var, 0);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarE);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            el8 el8VarB0 = n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 2);
            m11 m11Var = kd6.p;
            el8 el8VarE2 = bzb.e(el8VarB0.v(new y16(m11Var)), 1.0f);
            o4b o4bVarA = n4b.a(y00.d, kd6.m, um5Var, 54);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarE2);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA4, q62Var4);
            el8 el8VarG = wt6.g(bzb.o(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 75) / 375.0f), 1));
            String nick = sudGameRankUserBean.getNick();
            if (nick == null) {
                nick = UiStateKt.toastDefault;
            }
            long j = k52.c;
            long jB = n43.B(um5Var, 16);
            g95 g95Var = g95.j;
            c7d c7dVar = new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927);
            um5Var.a0(1362211589);
            l06.b(nick, el8VarG, j, jB, (c95) null, g95Var, new h2d(3), 0L, 0, false, 0, 0, gs7.a((ee3) um5Var.j(d84Var2), (float) ((((double) ((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels) * 1.5d) / 375.0d), (ee3) um5Var.j(d84Var2), um5Var, false), n10.b(-8375552), false, c7dVar, (sc1) null, (wl) null, um5Var, 196992, 0, 434000);
            and.b(sudGameRankUserBean.getCountryIcon(), UiStateKt.toastDefault, bzb.m(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 21) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f)), km2.b, (r52) null, um5Var, 1572912, 1976);
            um5Var.p(true);
            c6d.a(rja.G(R.string.me_user_id2, new Object[]{Long.valueOf(sudGameRankUserBean.getErbanNo())}, um5Var), new y16(m11Var), n10.d(4279191086L), (rk0) null, n43.B(um5Var, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            el8 el8VarF2 = wt6.f(um5Var, bzb.l(n10.d0(new y16(m11Var), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f)));
            SudGameLevelInfoBean levelVO = sudGameRankUserBean.getLevelVO();
            and.b(levelVO != null ? levelVO.getLevelUrl() : null, UiStateKt.toastDefault, el8VarF2, ic4Var, (r52) null, um5Var, 1572912, 1976);
            if (i4 == 1) {
                um5Var.a0(73910999);
                fN4 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f);
            } else {
                um5Var.a0(73911383);
                fN4 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 21) / 375.0f);
            }
            um5Var.p(false);
            el8 el8VarD1 = n10.d0(bl8Var, fN4, 0.0f, 0.0f, 0.0f, 14);
            p68 p68VarC2 = ka1.c(o11Var, false);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA5 = rja.A(um5Var, el8VarD1);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC2, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA5, q62Var4);
            el8 el8VarS = n10.s(zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f, bzb.m(wa1Var.a(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 0.0f, 14), kd6.f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 68) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f))), n10.d(4294738704L), n43.h);
            p68 p68VarC3 = ka1.c(kd6.g, false);
            int iHashCode5 = Long.hashCode(um5Var.T);
            oq9 oq9VarL5 = um5Var.l();
            el8 el8VarA6 = rja.A(um5Var, el8VarS);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC3, q62Var);
            ep.P(um5Var, oq9VarL5, q62Var2);
            z8.v(iHashCode5, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA6, q62Var4);
            SudGameLevelInfoBean levelVO2 = sudGameRankUserBean.getLevelVO();
            String strValueOf = String.valueOf(levelVO2 != null ? Integer.valueOf(levelVO2.getStar()) : null);
            long jD = n10.d(4294893138L);
            long jB2 = n43.B(um5Var, 16);
            g95 g95Var2 = g95.h;
            c7d c7dVar2 = new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927);
            um5Var.a0(-1920133557);
            l06.b(strValueOf, bl8Var, jD, jB2, (c95) null, g95Var2, new h2d(3), 0L, 0, false, 0, 0, gs7.a((ee3) um5Var.j(d84Var2), ((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels / 375.0f, (ee3) um5Var.j(d84Var2), um5Var, false), n10.b(-7126521), false, c7dVar2, (sc1) null, (wl) null, um5Var, 197040, 0, 434000);
            um5Var.p(true);
            n10.f(n10.e0(R.mipmap.ic_sud_ludu_game_rank_star, um5Var, 0), UiStateKt.toastDefault, wt6.f(um5Var, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f))), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            um5Var = um5Var;
            z8.x(um5Var, true, true, true);
            Unit unit = Unit.a;
            um5Var.p(false);
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new eu(this, i4, sudGameRankUserBean, function1, i2);
        }
    }

    public final String L1() {
        return (String) this.d.getValue();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kb2.a(this, new androidx.compose.runtime.internal.a(-1101332769, true, new ebc(this, 3)));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:103:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:106:0x0652  */
    /* JADX WARN: Code duplicated, block: B:107:0x0656  */
    /* JADX WARN: Code duplicated, block: B:113:0x067d  */
    /* JADX WARN: Code duplicated, block: B:116:0x068a  */
    /* JADX WARN: Code duplicated, block: B:117:0x068c  */
    /* JADX WARN: Code duplicated, block: B:123:0x069b  */
    /* JADX WARN: Code duplicated, block: B:126:0x073e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0742  */
    /* JADX WARN: Code duplicated, block: B:134:0x0769  */
    /* JADX WARN: Code duplicated, block: B:136:0x076e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0770  */
    /* JADX WARN: Code duplicated, block: B:143:0x077d  */
    /* JADX WARN: Code duplicated, block: B:146:0x080e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0812  */
    /* JADX WARN: Code duplicated, block: B:154:0x083a  */
    /* JADX WARN: Code duplicated, block: B:156:0x083f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0841  */
    /* JADX WARN: Code duplicated, block: B:163:0x084e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0889  */
    /* JADX WARN: Code duplicated, block: B:167:0x088d  */
    /* JADX WARN: Code duplicated, block: B:175:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:185:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:186:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:189:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:191:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:193:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:194:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:200:0x0910  */
    /* JADX WARN: Code duplicated, block: B:203:0x0941  */
    /* JADX WARN: Code duplicated, block: B:205:0x094d  */
    /* JADX WARN: Code duplicated, block: B:207:0x0968  */
    /* JADX WARN: Code duplicated, block: B:73:0x0379  */
    /* JADX WARN: Code duplicated, block: B:74:0x037d  */
    /* JADX WARN: Code duplicated, block: B:77:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:78:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:81:0x0450  */
    /* JADX WARN: Code duplicated, block: B:82:0x0452  */
    /* JADX WARN: Code duplicated, block: B:88:0x0464  */
    /* JADX WARN: Code duplicated, block: B:91:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:92:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:94:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:95:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:98:0x0591  */
    /* JADX WARN: Code duplicated, block: B:99:0x059c  */
    public final void s1(SudLudoRankViewModel sudLudoRankViewModel, String str, Function0 function0, Function0 function1, Function1 function2, kd2 kd2Var, int i) {
        um5 um5Var;
        SudLudoRankViewModel sudLudoRankViewModel2;
        int i2;
        SudLudoRankViewModel sudLudoRankViewModel3;
        rs7 rs7Var;
        Object obj;
        rs7 rs7Var2;
        boolean z;
        boolean z2;
        int i3;
        Object obj2;
        String string;
        Object objO;
        int i4;
        mw8 mw8Var;
        Object obj3;
        mw8 mw8Var2;
        SudGameRankListBean sudGameRankListBean;
        boolean z3;
        SudGameRankUserBean sudGameRankUserBean;
        int i5;
        boolean z4;
        Object obj4;
        SudGameRankListBean sudGameRankListBean2;
        SudGameRankUserBean sudGameRankUserBean2;
        boolean z5;
        Object obj5;
        SudGameRankListBean sudGameRankListBean3;
        SudGameRankUserBean sudGameRankUserBean3;
        boolean z6;
        Object obj6;
        SudGameRankListBean sudGameRankListBean4;
        SudGameRankListBean sudGameRankListBean5;
        SudGameRankUserBean userInfo;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Object obj7;
        Object objO2;
        Object obj8;
        List<SudGameRankUserBean> rank;
        int i6;
        SudGameRankListBean sudGameRankListBean6;
        SudGameRankUserBean userInfo2;
        List<SudGameRankUserBean> rank2;
        List<SudGameRankUserBean> rank3;
        List<SudGameRankUserBean> rank4;
        Function0 function3 = function1;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(996743533);
        int i7 = i | 2 | (um5Var2.f(str) ? 32 : 16) | (um5Var2.h(function0) ? 256 : 128) | (um5Var2.h(function3) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL) | (um5Var2.h(function2) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE) | (um5Var2.f(this) ? 131072 : 65536);
        if (um5Var2.R(i7 & 1, (74899 & i7) != 74898)) {
            um5Var2.W();
            if ((i & 1) == 0 || um5Var2.A()) {
                qde qdeVarA = or7.a(um5Var2);
                if (qdeVarA == null) {
                    l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    SudLudoRankViewModel sudLudoRankViewModel4 = (SudLudoRankViewModel) dl6.W(dka.a.b(SudLudoRankViewModel.class), qdeVarA, (lde) null, lff.u(qdeVarA), um5Var2);
                    i2 = i7 & (-15);
                    sudLudoRankViewModel3 = sudLudoRankViewModel4;
                }
            } else {
                um5Var2.U();
                i2 = i7 & (-15);
                sudLudoRankViewModel3 = sudLudoRankViewModel;
            }
            um5Var2.q();
            mw8 mw8VarA = j.a(sudLudoRankViewModel3.c, um5Var2);
            mw8 mw8VarA2 = j.a(sudLudoRankViewModel3.e, um5Var2);
            Object objO3 = um5Var2.O();
            rs7 rs7Var3 = id2.a;
            Object obj9 = objO3;
            if (objO3 == rs7Var3) {
                hm9 hm9VarE = qi2.E(Boolean.FALSE);
                um5Var2.k0(hm9VarE);
                obj9 = hm9VarE;
            }
            mw8 mw8Var3 = (mw8) obj9;
            ux4 ux4Var = bzb.c;
            el8 el8VarS = n10.s(ux4Var, n10.d(4280846953L), n43.h);
            o11 o11Var = kd6.c;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            el8 el8VarA = rja.A(um5Var2, el8VarS);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean z11 = um5Var2.S;
            kw3 kw3Var = d67.T;
            if (z11) {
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
            GameConfigBean.Companion companion = GameConfigBean.Companion;
            n10.f(n10.e0(Intrinsics.b(str, companion.getGAME_MARK_LUDO()) ? R.mipmap.ic_sud_ludu_game_rank_bg3 : R.mipmap.ic_sud_domino_game_rank_bg3, um5Var2, 0), UiStateKt.toastDefault, ux4Var, (wl) null, km2.a, 0.0f, (m52) null, um5Var2, 25016, 104);
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            p68 p68VarC2 = ka1.c(o11Var, false);
            int iHashCode2 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL2 = um5Var2.l();
            el8 el8VarA2 = rja.A(um5Var2, el8VarE);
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
            el8 el8VarE2 = bzb.e(bl8Var, 1.0f);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 406) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarG = bzb.g(el8VarE2, ((ee3) um5Var2.j(d84Var2)).n0(f));
            String resourceOnlinePathById = Intrinsics.b(str, companion.getGAME_MARK_LUDO()) ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_sud_ludu_game_rank_bg) : AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_sud_domino_game_rank_bg);
            ic4 ic4Var = km2.g;
            int i8 = i2;
            and.b(resourceOnlinePathById, UiStateKt.toastDefault, el8VarG, ic4Var, (r52) null, um5Var2, 1572912, 1976);
            s30 s30Var = y00.c;
            m11 m11Var = kd6.o;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var2, 0);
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
            lzb.h(um5Var2, 0);
            n10.f(n10.e0(R.mipmap.ic_sud_ludu_game_rank_bg2, um5Var2, 0), UiStateKt.toastDefault, bzb.g(bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 334) / 375.0f), 0.0f, 0.0f, 13), 1.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 62) / 375.0f)), (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 24632, 104);
            bba bbaVarO = e18.O(um5Var2);
            boolean zBooleanValue = ((Boolean) mw8VarA2.getValue()).booleanValue();
            boolean zH = um5Var2.h(sudLudoRankViewModel3);
            Object objO4 = um5Var2.O();
            if (zH) {
                rs7Var = rs7Var3;
            } else {
                rs7Var = rs7Var3;
                if (objO4 != rs7Var) {
                    obj = objO4;
                }
                SudLudoRankViewModel sudLudoRankViewModel5 = sudLudoRankViewModel3;
                rs7Var2 = rs7Var;
                e18.b(zBooleanValue, (Function0) obj, ux4Var, bbaVarO, (wl) null, t23.A(1223991090, new mb(21, bbaVarO, mw8VarA2), um5Var2), t23.A(519130769, new e81(mw8VarA, function2, this), um5Var2), um5Var2, 1769856);
                um5Var2.p(true);
                um5Var2.p(true);
                k62 k62VarA2 = i62.a(s30Var, m11Var, um5Var2, 0);
                int iHashCode4 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL4 = um5Var2.l();
                el8 el8VarA4 = rja.A(um5Var2, ux4Var);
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
                lzb.h(um5Var2, 0);
                el8 el8VarE3 = bzb.e(bl8Var, 1.0f);
                p68 p68VarC3 = ka1.c(o11Var, false);
                int iHashCode5 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL5 = um5Var2.l();
                el8 el8VarA5 = rja.A(um5Var2, el8VarE3);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(kw3Var);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC3, q62Var);
                ep.P(um5Var2, oq9VarL5, q62Var2);
                z8.v(iHashCode5, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA5, q62Var4);
                o11 o11Var2 = kd6.f;
                wa1 wa1Var = wa1.a;
                el8 el8VarF = yo2.f((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.l(n10.d0(wa1Var.a(bl8Var, o11Var2), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f)), um5Var2);
                if ((i8 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                Object objO5 = um5Var2.O();
                z2 = z;
                i3 = 6;
                if (!z2 || objO5 == rs7Var2) {
                    vvb vvbVar = new vvb(i3, function0);
                    um5Var2.k0(vvbVar);
                    obj2 = vvbVar;
                } else {
                    obj2 = objO5;
                }
                n10.f(n10.e0(R.mipmap.ic_title_back_arrow_white, um5Var2, 0), UiStateKt.toastDefault, wt6.h0(el8VarF, (Function0) obj2, um5Var2, 0), (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 24632, 104);
                el8 el8VarA6 = wa1Var.a(bl8Var, kd6.g);
                if (Intrinsics.b(str, companion.getGAME_MARK_LUDO())) {
                    string = getString(R.string.ludo);
                } else if (Intrinsics.b(str, companion.getGAME_MARK_DOMINO())) {
                    string = getString(R.string.sud_domino);
                } else {
                    string = UiStateKt.toastDefault;
                }
                string.getClass();
                c6d.a(rja.G(R.string.sud_game_rank_title, new Object[]{string}, um5Var2), el8VarA6, n10.d(4294967295L), (rk0) null, n43.B(um5Var2, 18), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
                el8 el8VarF2 = yo2.f((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f, bzb.l(n10.d0(wa1Var.a(bl8Var, kd6.h), 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 11), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f)), um5Var2);
                objO = um5Var2.O();
                i4 = 4;
                if (objO == rs7Var2) {
                    mw8Var = mw8Var3;
                    kgc kgcVar = new kgc(mw8Var, i4);
                    um5Var2.k0(kgcVar);
                    obj3 = kgcVar;
                } else {
                    mw8Var = mw8Var3;
                    obj3 = objO;
                }
                mw8Var2 = mw8Var;
                n10.f(n10.e0(R.mipmap.ic_sud_ludu_game_dialog_help, um5Var2, 0), UiStateKt.toastDefault, wt6.h0(el8VarF2, (Function0) obj3, um5Var2, 48), (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 24632, 104);
                um5Var2.p(true);
                el8 el8VarE4 = bzb.e(bl8Var, 1.0f);
                p68 p68VarC4 = ka1.c(o11Var, false);
                int iHashCode6 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL6 = um5Var2.l();
                el8 el8VarA7 = rja.A(um5Var2, el8VarE4);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(kw3Var);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC4, q62Var);
                ep.P(um5Var2, oq9VarL6, q62Var2);
                z8.v(iHashCode6, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA7, q62Var4);
                el8 el8VarD0 = n10.d0(wa1Var.a(bl8Var, kd6.d), 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 63) / 375.0f), 0.0f, 0.0f, 13);
                p68 p68VarC5 = ka1.c(o11Var, false);
                int iHashCode7 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL7 = um5Var2.l();
                el8 el8VarA8 = rja.A(um5Var2, el8VarD0);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(kw3Var);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC5, q62Var);
                ep.P(um5Var2, oq9VarL7, q62Var2);
                z8.v(iHashCode7, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA8, q62Var4);
                sudGameRankListBean = (SudGameRankListBean) mw8VarA.getValue();
                if (sudGameRankListBean != null || (rank4 = sudGameRankListBean.getRank()) == null) {
                    z3 = false;
                    sudGameRankUserBean = null;
                } else {
                    z3 = false;
                    sudGameRankUserBean = (SudGameRankUserBean) CollectionsKt.N(0, rank4);
                }
                i5 = i8 & 57344;
                if (i5 == 16384) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                Object objO6 = um5Var2.O();
                if (!z4 || objO6 == rs7Var2) {
                    v71 v71Var = new v71(12, function2);
                    um5Var2.k0(v71Var);
                    obj4 = v71Var;
                } else {
                    obj4 = objO6;
                }
                int i9 = ((i8 >> 6) & 7168) | 6;
                G1(1, sudGameRankUserBean, (Function1) obj4, um5Var2, i9);
                um5Var2.p(true);
                el8 el8VarD1 = n10.d0(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_CHIN) / 375.0f), 0.0f, 0.0f, 12);
                p68 p68VarC6 = ka1.c(o11Var, false);
                int iHashCode8 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL8 = um5Var2.l();
                el8 el8VarA9 = rja.A(um5Var2, el8VarD1);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(kw3Var);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC6, q62Var);
                ep.P(um5Var2, oq9VarL8, q62Var2);
                z8.v(iHashCode8, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA9, q62Var4);
                sudGameRankListBean2 = (SudGameRankListBean) mw8VarA.getValue();
                if (sudGameRankListBean2 != null || (rank3 = sudGameRankListBean2.getRank()) == null) {
                    sudGameRankUserBean2 = null;
                } else {
                    sudGameRankUserBean2 = (SudGameRankUserBean) CollectionsKt.N(1, rank3);
                }
                if (i5 == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Object objO7 = um5Var2.O();
                if (!z5 || objO7 == rs7Var2) {
                    v71 v71Var2 = new v71(13, function2);
                    um5Var2.k0(v71Var2);
                    obj5 = v71Var2;
                } else {
                    obj5 = objO7;
                }
                G1(2, sudGameRankUserBean2, (Function1) obj5, um5Var2, i9);
                um5Var2.p(true);
                el8 el8VarD2 = n10.d0(wa1Var.a(bl8Var, kd6.e), 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_CHIN) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 9);
                p68 p68VarC7 = ka1.c(o11Var, false);
                int iHashCode9 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL9 = um5Var2.l();
                el8 el8VarA10 = rja.A(um5Var2, el8VarD2);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(kw3Var);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC7, q62Var);
                ep.P(um5Var2, oq9VarL9, q62Var2);
                z8.v(iHashCode9, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA10, q62Var4);
                sudGameRankListBean3 = (SudGameRankListBean) mw8VarA.getValue();
                if (sudGameRankListBean3 != null || (rank2 = sudGameRankListBean3.getRank()) == null) {
                    sudGameRankUserBean3 = null;
                } else {
                    sudGameRankUserBean3 = (SudGameRankUserBean) CollectionsKt.N(2, rank2);
                }
                if (i5 == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Object objO8 = um5Var2.O();
                if (!z6 || objO8 == rs7Var2) {
                    v71 v71Var3 = new v71(14, function2);
                    um5Var2.k0(v71Var3);
                    obj6 = v71Var3;
                } else {
                    obj6 = objO8;
                }
                G1(3, sudGameRankUserBean3, (Function1) obj6, um5Var2, i9);
                z8.x(um5Var2, true, true, true);
                el8 el8VarA11 = wa1Var.a(bl8Var, kd6.j);
                p68 p68VarC8 = ka1.c(o11Var, false);
                int iHashCode10 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL10 = um5Var2.l();
                el8 el8VarA12 = rja.A(um5Var2, el8VarA11);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(kw3Var);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC8, q62Var);
                ep.P(um5Var2, oq9VarL10, q62Var2);
                z8.v(iHashCode10, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA12, q62Var4);
                sudGameRankListBean4 = (SudGameRankListBean) mw8VarA.getValue();
                int i10 = -1;
                if (sudGameRankListBean4 != null && (rank = sudGameRankListBean4.getRank()) != null) {
                    i6 = 0;
                    for (SudGameRankUserBean sudGameRankUserBean4 : rank) {
                        sudGameRankListBean6 = (SudGameRankListBean) mw8VarA.getValue();
                        if (sudGameRankListBean6 == null && (userInfo2 = sudGameRankListBean6.getUserInfo()) != null && sudGameRankUserBean4.getUid() == userInfo2.getUid()) {
                            i10 = i6;
                            break;
                        }
                        i6++;
                    }
                }
                int i11 = i10 + 1;
                sudGameRankListBean5 = (SudGameRankListBean) mw8VarA.getValue();
                if (sudGameRankListBean5 != null) {
                    userInfo = sudGameRankListBean5.getUserInfo();
                } else {
                    userInfo = null;
                }
                if ((i8 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (i5 == 16384) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | z7;
                Object objO9 = um5Var2.O();
                if (!z9 || objO9 == rs7Var2) {
                    function3 = function1;
                    z10 = true;
                    s14 s14Var = new s14(true ? 1 : 0, function3, function2);
                    um5Var2.k0(s14Var);
                    obj7 = s14Var;
                } else {
                    function3 = function1;
                    z10 = true;
                    obj7 = objO9;
                }
                um5Var = um5Var2;
                B1(i11, userInfo, true, (Function1) obj7, um5Var, ((i8 >> 3) & 57344) | 384);
                um5Var.p(z10);
                um5Var.p(z10);
                if (((Boolean) mw8Var2.getValue()).booleanValue()) {
                    um5Var.a0(-1408719765);
                    objO2 = um5Var.O();
                    if (objO2 == rs7Var2) {
                        obj8 = objO2;
                        kgc kgcVar2 = new kgc(mw8Var2, 5);
                        um5Var.k0(kgcVar2);
                        obj8 = kgcVar2;
                    }
                    obj8 = objO2;
                    u1((Function0) obj8, um5Var, ((i8 >> 12) & 112) | 6);
                    um5Var.p(false);
                } else {
                    um5Var.a0(-1408617899);
                    um5Var.p(false);
                }
                sudLudoRankViewModel2 = sudLudoRankViewModel5;
            }
            h3b h3bVar = new h3b(sudLudoRankViewModel3, 20);
            um5Var2.k0(h3bVar);
            obj = h3bVar;
            SudLudoRankViewModel sudLudoRankViewModel6 = sudLudoRankViewModel3;
            rs7Var2 = rs7Var;
            e18.b(zBooleanValue, (Function0) obj, ux4Var, bbaVarO, (wl) null, t23.A(1223991090, new mb(21, bbaVarO, mw8VarA2), um5Var2), t23.A(519130769, new e81(mw8VarA, function2, this), um5Var2), um5Var2, 1769856);
            um5Var2.p(true);
            um5Var2.p(true);
            k62 k62VarA3 = i62.a(s30Var, m11Var, um5Var2, 0);
            int iHashCode11 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL11 = um5Var2.l();
            el8 el8VarA13 = rja.A(um5Var2, ux4Var);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, k62VarA3, q62Var);
            ep.P(um5Var2, oq9VarL11, q62Var2);
            z8.v(iHashCode11, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA13, q62Var4);
            lzb.h(um5Var2, 0);
            el8 el8VarE5 = bzb.e(bl8Var, 1.0f);
            p68 p68VarC9 = ka1.c(o11Var, false);
            int iHashCode12 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL12 = um5Var2.l();
            el8 el8VarA14 = rja.A(um5Var2, el8VarE5);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC9, q62Var);
            ep.P(um5Var2, oq9VarL12, q62Var2);
            z8.v(iHashCode12, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA14, q62Var4);
            o11 o11Var3 = kd6.f;
            wa1 wa1Var2 = wa1.a;
            el8 el8VarF3 = yo2.f((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.l(n10.d0(wa1Var2.a(bl8Var, o11Var3), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f)), um5Var2);
            if ((i8 & 896) == 256) {
                z = true;
            } else {
                z = false;
            }
            Object objO10 = um5Var2.O();
            z2 = z;
            i3 = 6;
            if (z2) {
                vvb vvbVar2 = new vvb(i3, function0);
                um5Var2.k0(vvbVar2);
                obj2 = vvbVar2;
            } else {
                vvb vvbVar3 = new vvb(i3, function0);
                um5Var2.k0(vvbVar3);
                obj2 = vvbVar3;
            }
            n10.f(n10.e0(R.mipmap.ic_title_back_arrow_white, um5Var2, 0), UiStateKt.toastDefault, wt6.h0(el8VarF3, (Function0) obj2, um5Var2, 0), (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 24632, 104);
            el8 el8VarA15 = wa1Var2.a(bl8Var, kd6.g);
            if (Intrinsics.b(str, companion.getGAME_MARK_LUDO())) {
                string = getString(R.string.ludo);
            } else if (Intrinsics.b(str, companion.getGAME_MARK_DOMINO())) {
                string = getString(R.string.sud_domino);
            } else {
                string = UiStateKt.toastDefault;
            }
            string.getClass();
            c6d.a(rja.G(R.string.sud_game_rank_title, new Object[]{string}, um5Var2), el8VarA15, n10.d(4294967295L), (rk0) null, n43.B(um5Var2, 18), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            el8 el8VarF4 = yo2.f((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f, bzb.l(n10.d0(wa1Var2.a(bl8Var, kd6.h), 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 11), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f)), um5Var2);
            objO = um5Var2.O();
            i4 = 4;
            if (objO == rs7Var2) {
                mw8Var = mw8Var3;
                kgc kgcVar3 = new kgc(mw8Var, i4);
                um5Var2.k0(kgcVar3);
                obj3 = kgcVar3;
            } else {
                mw8Var = mw8Var3;
                obj3 = objO;
            }
            mw8Var2 = mw8Var;
            n10.f(n10.e0(R.mipmap.ic_sud_ludu_game_dialog_help, um5Var2, 0), UiStateKt.toastDefault, wt6.h0(el8VarF4, (Function0) obj3, um5Var2, 48), (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 24632, 104);
            um5Var2.p(true);
            el8 el8VarE6 = bzb.e(bl8Var, 1.0f);
            p68 p68VarC10 = ka1.c(o11Var, false);
            int iHashCode13 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL13 = um5Var2.l();
            el8 el8VarA16 = rja.A(um5Var2, el8VarE6);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC10, q62Var);
            ep.P(um5Var2, oq9VarL13, q62Var2);
            z8.v(iHashCode13, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA16, q62Var4);
            el8 el8VarD3 = n10.d0(wa1Var2.a(bl8Var, kd6.d), 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 63) / 375.0f), 0.0f, 0.0f, 13);
            p68 p68VarC11 = ka1.c(o11Var, false);
            int iHashCode14 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL14 = um5Var2.l();
            el8 el8VarA17 = rja.A(um5Var2, el8VarD3);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC11, q62Var);
            ep.P(um5Var2, oq9VarL14, q62Var2);
            z8.v(iHashCode14, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA17, q62Var4);
            sudGameRankListBean = (SudGameRankListBean) mw8VarA.getValue();
            if (sudGameRankListBean != null) {
                z3 = false;
                sudGameRankUserBean = null;
            } else {
                z3 = false;
                sudGameRankUserBean = null;
            }
            i5 = i8 & 57344;
            if (i5 == 16384) {
                z4 = true;
            } else {
                z4 = z3;
            }
            Object objO11 = um5Var2.O();
            if (z4) {
                v71 v71Var4 = new v71(12, function2);
                um5Var2.k0(v71Var4);
                obj4 = v71Var4;
            } else {
                v71 v71Var5 = new v71(12, function2);
                um5Var2.k0(v71Var5);
                obj4 = v71Var5;
            }
            int i12 = ((i8 >> 6) & 7168) | 6;
            G1(1, sudGameRankUserBean, (Function1) obj4, um5Var2, i12);
            um5Var2.p(true);
            el8 el8VarD4 = n10.d0(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_CHIN) / 375.0f), 0.0f, 0.0f, 12);
            p68 p68VarC12 = ka1.c(o11Var, false);
            int iHashCode15 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL15 = um5Var2.l();
            el8 el8VarA18 = rja.A(um5Var2, el8VarD4);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC12, q62Var);
            ep.P(um5Var2, oq9VarL15, q62Var2);
            z8.v(iHashCode15, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA18, q62Var4);
            sudGameRankListBean2 = (SudGameRankListBean) mw8VarA.getValue();
            if (sudGameRankListBean2 != null) {
                sudGameRankUserBean2 = null;
            } else {
                sudGameRankUserBean2 = null;
            }
            if (i5 == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            Object objO12 = um5Var2.O();
            if (z5) {
                v71 v71Var6 = new v71(13, function2);
                um5Var2.k0(v71Var6);
                obj5 = v71Var6;
            } else {
                v71 v71Var7 = new v71(13, function2);
                um5Var2.k0(v71Var7);
                obj5 = v71Var7;
            }
            G1(2, sudGameRankUserBean2, (Function1) obj5, um5Var2, i12);
            um5Var2.p(true);
            el8 el8VarD5 = n10.d0(wa1Var2.a(bl8Var, kd6.e), 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_CHIN) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 9);
            p68 p68VarC13 = ka1.c(o11Var, false);
            int iHashCode16 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL16 = um5Var2.l();
            el8 el8VarA19 = rja.A(um5Var2, el8VarD5);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC13, q62Var);
            ep.P(um5Var2, oq9VarL16, q62Var2);
            z8.v(iHashCode16, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA19, q62Var4);
            sudGameRankListBean3 = (SudGameRankListBean) mw8VarA.getValue();
            if (sudGameRankListBean3 != null) {
                sudGameRankUserBean3 = null;
            } else {
                sudGameRankUserBean3 = null;
            }
            if (i5 == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            Object objO13 = um5Var2.O();
            if (z6) {
                v71 v71Var8 = new v71(14, function2);
                um5Var2.k0(v71Var8);
                obj6 = v71Var8;
            } else {
                v71 v71Var9 = new v71(14, function2);
                um5Var2.k0(v71Var9);
                obj6 = v71Var9;
            }
            G1(3, sudGameRankUserBean3, (Function1) obj6, um5Var2, i12);
            z8.x(um5Var2, true, true, true);
            el8 el8VarA110 = wa1Var2.a(bl8Var, kd6.j);
            p68 p68VarC14 = ka1.c(o11Var, false);
            int iHashCode17 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL17 = um5Var2.l();
            el8 el8VarA111 = rja.A(um5Var2, el8VarA110);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC14, q62Var);
            ep.P(um5Var2, oq9VarL17, q62Var2);
            z8.v(iHashCode17, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA111, q62Var4);
            sudGameRankListBean4 = (SudGameRankListBean) mw8VarA.getValue();
            int i13 = -1;
            if (sudGameRankListBean4 != null) {
                i6 = 0;
                while (r0.hasNext()) {
                    sudGameRankListBean6 = (SudGameRankListBean) mw8VarA.getValue();
                    if (sudGameRankListBean6 == null) {
                    }
                    i6++;
                }
            }
            int i14 = i13 + 1;
            sudGameRankListBean5 = (SudGameRankListBean) mw8VarA.getValue();
            if (sudGameRankListBean5 != null) {
                userInfo = sudGameRankListBean5.getUserInfo();
            } else {
                userInfo = null;
            }
            if ((i8 & 7168) == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (i5 == 16384) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z8 | z7;
            Object objO14 = um5Var2.O();
            if (z9) {
                function3 = function1;
                z10 = true;
                s14 s14Var2 = new s14(true ? 1 : 0, function3, function2);
                um5Var2.k0(s14Var2);
                obj7 = s14Var2;
            } else {
                function3 = function1;
                z10 = true;
                s14 s14Var3 = new s14(true ? 1 : 0, function3, function2);
                um5Var2.k0(s14Var3);
                obj7 = s14Var3;
            }
            um5Var = um5Var2;
            B1(i14, userInfo, true, (Function1) obj7, um5Var, ((i8 >> 3) & 57344) | 384);
            um5Var.p(z10);
            um5Var.p(z10);
            if (((Boolean) mw8Var2.getValue()).booleanValue()) {
                um5Var.a0(-1408719765);
                objO2 = um5Var.O();
                if (objO2 == rs7Var2) {
                    obj8 = objO2;
                    kgc kgcVar4 = new kgc(mw8Var2, 5);
                    um5Var.k0(kgcVar4);
                    obj8 = kgcVar4;
                }
                obj8 = objO2;
                u1((Function0) obj8, um5Var, ((i8 >> 12) & 112) | 6);
                um5Var.p(false);
            } else {
                um5Var.a0(-1408617899);
                um5Var.p(false);
            }
            sudLudoRankViewModel2 = sudLudoRankViewModel6;
        } else {
            um5Var = um5Var2;
            um5Var.U();
            sudLudoRankViewModel2 = sudLudoRankViewModel;
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new rb(this, sudLudoRankViewModel2, str, function0, function3, function2, i);
        }
    }

    public final void u1(Function0 function0, kd2 kd2Var, int i) {
        int i2;
        Function0 function1;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1309623116);
        if ((i & 6) == 0) {
            i2 = (um5Var.h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? um5Var.f(this) : um5Var.h(this) ? 32 : 16;
        }
        if (um5Var.R(i2 & 1, (i2 & 19) != 18)) {
            function1 = function0;
            lzb.e(function1, new nn3(3), t23.A(-727285338, new js5(28, this, function0), um5Var), um5Var, (i2 & 14) | 432, 0);
        } else {
            function1 = function0;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new iw(this, function1, i, 20);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}