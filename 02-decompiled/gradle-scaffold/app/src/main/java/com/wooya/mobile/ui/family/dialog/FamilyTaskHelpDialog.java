package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.gt4;
import defpackage.lzb;
import defpackage.yt4;
import io.agora.rtc2.Constants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class FamilyTaskHelpDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new yt4(this, 0));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x0207  */
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var;
        int i2;
        FamilyTaskHelpDialog familyTaskHelpDialog = this;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(-1082168151);
        int i3 = i | (um5Var2.f(familyTaskHelpDialog) ? 4 : 2);
        if (um5Var2.R(i3 & 1, (i3 & 3) != 2)) {
            d84 d84Var = fp.b;
            float f = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 38) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var2.j(d84Var2)).n0(f);
            bl8 bl8Var = bl8.a;
            el8 el8VarP = bzb.p(bzb.e(n10.b0(bl8Var, fN0, 0.0f, 2), 1.0f), 3);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            el8 el8VarA = rja.A(um5Var2, el8VarP);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean z = um5Var2.S;
            kw3 kw3Var = d67.T;
            if (z) {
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
            lzb.d(R.mipmap.ic_family_help_dialog_bg, wa1.a.b(bl8Var), 0.2f, 0.2f, 0, 0, 0, 0, false, um5Var2, 1797168);
            el8 el8VarB0 = n10.b0(bzb.p(bzb.e(bl8Var, 1.0f), 3), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 2);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var2, 48);
            int iHashCode2 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL2 = um5Var2.l();
            el8 el8VarA2 = rja.A(um5Var2, el8VarB0);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, k62VarA, q62Var);
            ep.P(um5Var2, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA2, q62Var4);
            el8 el8VarP2 = bzb.p(bzb.m(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 251) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 102) / 375.0f)), 3);
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            ta7 ta7Var = this.b;
            String str = (String) ta7Var.getValue();
            if (str != null) {
                switch (str.hashCode()) {
                    case Constants.VIDEO_PROFILE_480P_10 /* 49 */:
                        str.equals(LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE);
                        i2 = R.string.ic_family_task_help1;
                        break;
                    case 50:
                        if (!str.equals("2")) {
                            i2 = R.string.ic_family_task_help1;
                        } else {
                            i2 = R.string.ic_family_task_help2;
                        }
                        break;
                    case 51:
                        if (!str.equals("3")) {
                            i2 = R.string.ic_family_task_help1;
                        } else {
                            i2 = R.string.ic_family_task_help3;
                        }
                        break;
                    case 52:
                        if (!str.equals("4")) {
                            i2 = R.string.ic_family_task_help1;
                        } else {
                            i2 = R.string.ic_family_task_help4;
                        }
                        break;
                    default:
                        i2 = R.string.ic_family_task_help1;
                        break;
                }
            } else {
                i2 = R.string.ic_family_task_help1;
            }
            and.b(appGlobalVariable.getResourceOnlinePathById(i2), UiStateKt.toastDefault, el8VarP2, km2.d, (r52) null, um5Var2, 1572912, 1976);
            el8 el8VarD0 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f), 0.0f, 0.0f, 13);
            String str2 = (String) ta7Var.getValue();
            int i4 = R.string.family_task_help1;
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case Constants.VIDEO_PROFILE_480P_10 /* 49 */:
                        str2.equals(LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE);
                        break;
                    case 50:
                        if (str2.equals("2")) {
                            i4 = R.string.family_task_help2;
                        }
                        break;
                    case 51:
                        if (str2.equals("3")) {
                            i4 = R.string.family_task_help3;
                        }
                        break;
                    case 52:
                        if (str2.equals("4")) {
                            i4 = R.string.family_task_help4;
                        }
                        break;
                }
            }
            c6d.a(rja.H(um5Var2, i4), el8VarD0, n10.d(4292788383L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 261096);
            el8 el8VarB = d60.B(bzb.m(n10.b0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 1), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 146) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 42) / 375.0f)), n10.e0(R.mipmap.ic_family_task_bt_bg, um5Var2, 0), (lm2) null, 0.0f, (m52) null, 62);
            boolean z2 = (i3 & 14) == 4;
            Object objO = um5Var2.O();
            if (z2 || objO == id2.a) {
                objO = new yt4(this, 1);
                um5Var2.k0(objO);
            }
            el8 el8VarM = ml2.m(el8VarB, false, (String) null, (Function0) objO, 15);
            p68 p68VarC2 = ka1.c(kd6.d, false);
            int iHashCode3 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL3 = um5Var2.l();
            el8 el8VarA3 = rja.A(um5Var2, el8VarM);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC2, q62Var);
            ep.P(um5Var2, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA3, q62Var4);
            familyTaskHelpDialog = this;
            c6d.a(rja.H(um5Var2, R.string.ok), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 0.0f, 13), k52.c, (rk0) null, n43.B(um5Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 261096);
            um5Var = um5Var2;
            z8.x(um5Var, true, true, true);
        } else {
            um5Var = um5Var2;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(familyTaskHelpDialog, i, 2);
        }
    }
}