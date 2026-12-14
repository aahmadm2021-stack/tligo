package com.wooya.mobile.room.youtube;

import com.wooya.mobile.R;

import android.content.Context;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.b9d;
import defpackage.ebc;
import defpackage.gs7;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class VideoHelpDialog extends BaseComposeDialogFragment {
    public final void S6(kd2 kd2Var, int i) {
        Function0 function0;
        VideoHelpDialog videoHelpDialog;
        VideoHelpDialog videoHelpDialog2 = this;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(193440857);
        int i2 = i | (um5Var.f(videoHelpDialog2) ? 4 : 2);
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f);
            bl8 bl8Var = bl8.a;
            el8 el8VarG = bzb.g(bzb.e(n10.b0(bl8Var, fN0, 0.0f, 2), 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 450) / 375.0f));
            long j = k52.c;
            el8 el8VarD = t52.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, el8VarG, j);
            m11 m11Var = kd6.p;
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarD);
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
            ep.P(um5Var, k62VarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            c6d.a(rja.H(um5Var, R.string.room_video_help_title), wt6.g(n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var, 20), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
            el8 el8VarT0 = a10.T0(bzb.e(n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 2).v(new x77(1.0f, true)), 1.0f), a10.O0(um5Var), true);
            k62 k62VarA2 = i62.a(s30Var, kd6.o, um5Var, 0);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarT0);
            um5Var.e0();
            if (um5Var.S) {
                function0 = function1;
                um5Var.k(function0);
            } else {
                function0 = function1;
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA2, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            int i3 = ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels;
            Function0 function2 = function0;
            c6d.a(rja.H(um5Var, R.string.room_video_help_tip1), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0(0.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            el8 el8VarP = bzb.p(bzb.m(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 251) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 80) / 375.0f)), 3);
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            String resourceOnlinePathById = appGlobalVariable.getResourceOnlinePathById(R.string.ic_room_video_help_tip1);
            mz5 mz5Var = km2.d;
            and.b(resourceOnlinePathById, UiStateKt.toastDefault, el8VarP, mz5Var, (r52) null, um5Var, 1572912, 1976);
            c6d.a(rja.H(um5Var, R.string.room_video_help_tip2), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            and.b(appGlobalVariable.getResourceOnlinePathById(R.string.ic_room_video_help_tip2), UiStateKt.toastDefault, bzb.p(bzb.m(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 251) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 80) / 375.0f)), 3), mz5Var, (r52) null, um5Var, 1572912, 1976);
            c6d.a(rja.H(um5Var, R.string.room_video_help_tip3), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            and.b(appGlobalVariable.getResourceOnlinePathById(R.string.ic_room_video_help_tip3), UiStateKt.toastDefault, bzb.p(bzb.m(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 251) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 80) / 375.0f)), 3), mz5Var, (r52) null, um5Var, 1572912, 1976);
            c6d.a(rja.H(um5Var, R.string.room_video_help_tip4), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            and.b(appGlobalVariable.getResourceOnlinePathById(R.string.ic_room_video_help_tip4), UiStateKt.toastDefault, bzb.p(bzb.m(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 251) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 80) / 375.0f)), 3), mz5Var, (r52) null, um5Var, 1572912, 1976);
            c6d.a(rja.H(um5Var, R.string.room_video_help_tip5), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284900966L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            um5Var.p(true);
            el8 el8VarE = gs7.e(new k52[]{new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L))}, zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 25) / 375.0f, bzb.m(n10.b0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 1), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 210) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), null, 6);
            boolean z2 = (i2 & 14) == 4;
            Object objO = um5Var.O();
            int i4 = 15;
            if (z2 || objO == id2.a) {
                videoHelpDialog = this;
                objO = new b9d(videoHelpDialog, i4);
                um5Var.k0(objO);
            } else {
                videoHelpDialog = this;
            }
            el8 el8VarM = ml2.m(el8VarE, false, (String) null, (Function0) objO, 15);
            p68 p68VarC = ka1.c(kd6.g, false);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarM);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function2);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            videoHelpDialog2 = videoHelpDialog;
            c6d.a(rja.H(um5Var, R.string.ok), bl8Var, j, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 432, 0, 261096);
            um5Var = um5Var;
            um5Var.p(true);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(videoHelpDialog2, i, 20);
        }
    }
}