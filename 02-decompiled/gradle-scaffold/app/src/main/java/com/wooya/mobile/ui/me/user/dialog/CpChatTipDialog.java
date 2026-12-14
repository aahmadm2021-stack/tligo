package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.ui.me.user.dialog.CpChatTipDialog;
import defpackage.gs7;
import defpackage.kq2;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class CpChatTipDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new ds0(29));

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1727873988);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 0;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            X6(um5Var, i2 & 14);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new kq2(this, i, i3);
        }
    }

    public final void X6(kd2 kd2Var, int i) {
        CpChatTipDialog cpChatTipDialog;
        final int i2;
        String giftName;
        String giftName2;
        Function0 function0;
        Function0 function1;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1600751888);
        int i3 = i | (um5Var.f(this) ? 4 : 2);
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            bl8 bl8Var = bl8.a;
            el8 el8VarQ = bzb.q(bl8Var, 3);
            o11 o11Var = kd6.c;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarQ);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z = um5Var.S;
            Function0 function2 = d67.T;
            if (z) {
                um5Var.k(function2);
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
            el8 el8VarQ2 = bzb.q(bl8Var, 3);
            m11 m11Var = kd6.p;
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarQ2);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function2);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSETIP) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0(f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 268) / 375.0f));
            p68 p68VarC2 = ka1.c(o11Var, false);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarM);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function2);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC2, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            n10.f(n10.e0(R.mipmap.ic_cp_chat_tip_bg, um5Var, 0), (String) null, bzb.c, (wl) null, km2.g, 0.0f, (m52) null, um5Var, 25016, 104);
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            k62 k62VarA2 = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarE);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function2);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA2, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA4, q62Var4);
            c6d.a(rja.H(um5Var, R.string.cp_chat_tip1), wt6.g(n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 45) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2)), n10.d(4293872050L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            ta7 ta7Var = this.b;
            GiftInfo giftInfo = (GiftInfo) ta7Var.getValue();
            if (giftInfo == null || (giftName = giftInfo.getGiftName()) == null) {
                giftName = UiStateKt.toastDefault;
            }
            c6d.a(rja.G(R.string.cp_chat_tip2, new Object[]{giftName}, um5Var), wt6.g(bzb.q(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2), 3)), n10.d(4293872050L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            GiftInfo giftInfo2 = (GiftInfo) ta7Var.getValue();
            and.b(giftInfo2 != null ? giftInfo2.getGiftUrl() : null, (String) null, t52.b(m11Var, bzb.l(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 21) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 52) / 375.0f))), (lm2) null, (r52) null, um5Var, 48, 2040);
            GiftInfo giftInfo3 = (GiftInfo) ta7Var.getValue();
            if (giftInfo3 == null || (giftName2 = giftInfo3.getGiftName()) == null) {
                giftName2 = UiStateKt.toastDefault;
            }
            c6d.a(giftName2, bl8Var, n10.d(4293872050L), (rk0) null, n43.B(um5Var, 10), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 432, 0, 262120);
            o4b o4bVarA = n4b.a(y00.d, kd6.m, um5Var, 54);
            int iHashCode5 = Long.hashCode(um5Var.T);
            oq9 oq9VarL5 = um5Var.l();
            el8 el8VarA5 = rja.A(um5Var, bl8Var);
            um5Var.e0();
            if (um5Var.S) {
                function0 = function2;
                um5Var.k(function0);
            } else {
                function0 = function2;
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, q62Var);
            ep.P(um5Var, oq9VarL5, q62Var2);
            z8.v(iHashCode5, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA5, q62Var4);
            n10.f(n10.e0(R.mipmap.ic_wallet_gold, um5Var, 0), UiStateKt.toastDefault, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            el8 el8VarD0 = n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
            GiftInfo giftInfo4 = (GiftInfo) ta7Var.getValue();
            Function0 function3 = function0;
            c6d.a(String.valueOf(giftInfo4 != null ? Integer.valueOf(giftInfo4.getGoldPrice()) : null), el8VarD0, n10.d(4294886400L), (rk0) null, n43.B(um5Var, 11), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            um5Var.p(true);
            um5Var.p(true);
            um5Var.p(true);
            el8 el8VarD1 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13);
            final int i4 = 0;
            o4b o4bVarA2 = n4b.a(new v30(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), true, new kn(false)), kd6.l, um5Var, 0);
            int iHashCode6 = Long.hashCode(um5Var.T);
            oq9 oq9VarL6 = um5Var.l();
            el8 el8VarA6 = rja.A(um5Var, el8VarD1);
            um5Var.e0();
            if (um5Var.S) {
                function1 = function3;
                um5Var.k(function1);
            } else {
                function1 = function3;
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA2, q62Var);
            ep.P(um5Var, oq9VarL6, q62Var2);
            z8.v(iHashCode6, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA6, q62Var4);
            el8 el8VarD = gs7.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f, bzb.n(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f)), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 112) / 375.0f)), rs7.l(y42.h(new k52[]{new k52(n10.b(-486661)), new k52(n10.b(-163379))})), 4);
            int i5 = i3 & 14;
            boolean z2 = i5 == 4;
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (z2 || objO == rs7Var) {
                objO = new Function0(this) { // from class: lq2
                    public final /* synthetic */ CpChatTipDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i6 = i4;
                        CpChatTipDialog cpChatTipDialog2 = this.b;
                        switch (i6) {
                            case 0:
                                UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                                if (cacheLoginUserInfo != null) {
                                    DemoCache.saveShowCpChatTip(cacheLoginUserInfo.uid);
                                }
                                try {
                                    cpChatTipDialog2.dismiss();
                                    break;
                                } catch (Exception unused) {
                                }
                                break;
                            default:
                                try {
                                    UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                                    if (cacheLoginUserInfo2 != null) {
                                        DemoCache.saveShowCpChatTip(cacheLoginUserInfo2.uid);
                                    }
                                    cpChatTipDialog2.getParentFragmentManager().f0(ep.g(), "CpChatTipDialog_RESULT");
                                    cpChatTipDialog2.dismiss();
                                    break;
                                } catch (Exception unused2) {
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO);
            }
            el8 el8VarM2 = ml2.m(el8VarD, false, (String) null, (Function0) objO, 15);
            o11 o11Var2 = kd6.g;
            p68 p68VarC3 = ka1.c(o11Var2, false);
            int iHashCode7 = Long.hashCode(um5Var.T);
            oq9 oq9VarL7 = um5Var.l();
            el8 el8VarA7 = rja.A(um5Var, el8VarM2);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function1);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC3, q62Var);
            ep.P(um5Var, oq9VarL7, q62Var2);
            z8.v(iHashCode7, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA7, q62Var4);
            String strH = rja.H(um5Var, R.string.close);
            long j = k52.c;
            Function0 function4 = function1;
            i2 = 1;
            c6d.a(strH, (el8) null, j, (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
            um5Var.p(true);
            el8 el8VarD2 = gs7.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f, bzb.n(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f)), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 112) / 375.0f)), rs7.l(y42.h(new k52[]{new k52(n10.b(-879105)), new k52(n10.b(-6990081))})), 4);
            boolean z3 = i5 == 4;
            Object objO2 = um5Var.O();
            if (z3 || objO2 == rs7Var) {
                objO2 = new Function0(this) { // from class: lq2
                    public final /* synthetic */ CpChatTipDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i6 = i2;
                        CpChatTipDialog cpChatTipDialog2 = this.b;
                        switch (i6) {
                            case 0:
                                UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                                if (cacheLoginUserInfo != null) {
                                    DemoCache.saveShowCpChatTip(cacheLoginUserInfo.uid);
                                }
                                try {
                                    cpChatTipDialog2.dismiss();
                                    break;
                                } catch (Exception unused) {
                                }
                                break;
                            default:
                                try {
                                    UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                                    if (cacheLoginUserInfo2 != null) {
                                        DemoCache.saveShowCpChatTip(cacheLoginUserInfo2.uid);
                                    }
                                    cpChatTipDialog2.getParentFragmentManager().f0(ep.g(), "CpChatTipDialog_RESULT");
                                    cpChatTipDialog2.dismiss();
                                    break;
                                } catch (Exception unused2) {
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            el8 el8VarM3 = ml2.m(el8VarD2, false, (String) null, (Function0) objO2, 15);
            p68 p68VarC4 = ka1.c(o11Var2, false);
            int iHashCode8 = Long.hashCode(um5Var.T);
            oq9 oq9VarL8 = um5Var.l();
            el8 el8VarA8 = rja.A(um5Var, el8VarM3);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function4);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC4, q62Var);
            ep.P(um5Var, oq9VarL8, q62Var2);
            z8.v(iHashCode8, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA8, q62Var4);
            cpChatTipDialog = this;
            c6d.a(rja.H(um5Var, R.string.cp_chat_go), (el8) null, j, (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
            um5Var = um5Var;
            um5Var.p(true);
            um5Var.p(true);
            um5Var.p(true);
            um5Var.p(true);
        } else {
            cpChatTipDialog = this;
            i2 = 1;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new kq2(cpChatTipDialog, i, i2);
        }
    }
}