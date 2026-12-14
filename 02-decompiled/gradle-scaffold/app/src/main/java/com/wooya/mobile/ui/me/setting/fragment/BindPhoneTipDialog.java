package com.wooya.mobile.ui.me.setting.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import androidx.compose.ui.res.ResourceResolutionException;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.ui.me.setting.fragment.BindPhoneTipDialog;
import defpackage.bl8;
import defpackage.bzb;
import defpackage.c6d;
import defpackage.c7d;
import defpackage.d67;
import defpackage.d84;
import defpackage.e08;
import defpackage.ee3;
import defpackage.el8;
import defpackage.ep;
import defpackage.fo2;
import defpackage.fp;
import defpackage.i62;
import defpackage.id2;
import defpackage.k52;
import defpackage.k62;
import defpackage.ka1;
import defpackage.kd2;
import defpackage.kd6;
import defpackage.kw3;
import defpackage.ml2;
import defpackage.mw8;
import defpackage.n10;
import defpackage.n43;
import defpackage.n4b;
import defpackage.o4b;
import defpackage.oq9;
import defpackage.p4b;
import defpackage.p68;
import defpackage.q31;
import defpackage.q62;
import defpackage.qi2;
import defpackage.r31;
import defpackage.rja;
import defpackage.rs7;
import defpackage.t30;
import defpackage.ta7;
import defpackage.te2;
import defpackage.uc2;
import defpackage.um5;
import defpackage.ux4;
import defpackage.wga;
import defpackage.wt6;
import defpackage.y00;
import defpackage.y42;
import defpackage.z8;
import defpackage.zk3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Self / Owner View Signals: Settings_NoRemind_1730, Settings_ClickNotBind_1730
 * Domain Role Signals: BindPhoneTipDialog, bindPhoneTipDialog, bindPhoneTipDialog2
 */

public final class BindPhoneTipDialog extends BaseComposeDialogFragment {
    public final ta7 b = a.b(new q31(this, 0));
    public final ta7 c = a.b(new q31(this, 1));

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void S6(kd2 kd2Var, int i) throws ResourceResolutionException, IllegalArgumentException {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1922526665);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 0;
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
            wgaVarT.d = new r31(this, i, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0282  */
    /* JADX WARN: Code duplicated, block: B:41:0x028c  */
    /* JADX WARN: Code duplicated, block: B:44:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:45:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:48:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:50:0x02fb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r58v0 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean, int] */
    public final void X6(kd2 kd2Var, int i) throws ResourceResolutionException, IllegalArgumentException {
        BindPhoneTipDialog bindPhoneTipDialog;
        int i2;
        t30 t30Var;
        mw8 mw8Var;
        rs7 rs7Var;
        q62 q62Var;
        q62 q62Var2;
        q62 q62Var3;
        final int i3;
        ?? r4;
        kw3 kw3Var;
        rs7 rs7Var2;
        final mw8 mw8Var2;
        ?? r9;
        kw3 kw3Var2;
        int i4;
        long jD;
        t30 t30Var2 = y00.a;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1165956342);
        int i5 = i | (um5Var.f(this) ? 4 : 2);
        if (um5Var.R(i5 & 1, (i5 & 3) != 2)) {
            Object objO = um5Var.O();
            rs7 rs7Var3 = id2.a;
            if (objO == rs7Var3) {
                objO = qi2.E(Boolean.FALSE);
                um5Var.k0(objO);
            }
            mw8 mw8Var3 = (mw8) objO;
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 316) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f);
            bl8 bl8Var = bl8.a;
            el8 el8VarL = bzb.l(bl8Var, fN0);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarL);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z = um5Var.S;
            kw3 kw3Var3 = d67.T;
            if (z) {
                um5Var.k(kw3Var3);
            } else {
                um5Var.n0();
            }
            q62 q62Var4 = e08.i;
            ep.P(um5Var, p68VarC, q62Var4);
            q62 q62Var5 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var6 = e08.j;
            ep.P(um5Var, numValueOf, q62Var6);
            ep.N(um5Var);
            q62 q62Var7 = e08.g;
            ep.P(um5Var, el8VarA, q62Var7);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_bind_phone_tip_bg, um5Var, 0);
            ux4 ux4Var = bzb.c;
            n10.f(aVarE0, null, ux4Var, null, null, 0.0f, null, um5Var, CustomAttachment.CUSTOM_MSG_FIRST_TYPE_ACTIVITY_SUB_NOTIFY_SECOND, RoomEvent.ROOM_EVENT_BEAN_BANNER);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var, 48);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, ux4Var);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var3);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var4);
            ep.P(um5Var, oq9VarL2, q62Var5);
            z8.v(iHashCode2, um5Var, q62Var6, um5Var);
            ep.P(um5Var, el8VarA2, q62Var7);
            bl8 bl8Var2 = bl8Var;
            q62 q62Var8 = q62Var4;
            c6d.a(rja.H(um5Var, R.string.bind_phone_tip4), z8.d(1.0f, true, n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * RoomEvent.ROOM_EVENT_ROOM_MODE_CHANGE) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 2)), n10.d(4294932084L), null, n43.B(um5Var, 16), null, null, 0L, null, null, 0L, 0, false, 0, 0, new c7d(0L, 0L, null, 0L, 0L, null, 3, 0L, null, null, 16744447), um5Var, 384, 0, 131048);
            um5 um5Var2 = um5Var;
            if (((Number) this.c.getValue()).intValue() > 0) {
                um5Var2.a0(789452531);
                el8 el8VarD0 = n10.d0(bl8Var2, 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 7);
                boolean z2 = (i5 & 14) == 4;
                Object objO2 = um5Var2.O();
                if (z2) {
                    rs7Var2 = rs7Var3;
                } else {
                    rs7Var2 = rs7Var3;
                    if (objO2 != rs7Var2) {
                        mw8Var2 = mw8Var3;
                        r9 = 0;
                    }
                    el8 el8VarM = ml2.m(el8VarD0, r9, null, (Function0) objO2, 15);
                    o4b o4bVarA = n4b.a(t30Var2, kd6.m, um5Var2, 48);
                    int iHashCode3 = Long.hashCode(um5Var2.T);
                    oq9 oq9VarL3 = um5Var2.l();
                    el8 el8VarA3 = rja.A(um5Var2, el8VarM);
                    um5Var2.e0();
                    if (um5Var2.S) {
                        kw3Var2 = kw3Var3;
                        um5Var2.k(kw3Var2);
                    } else {
                        kw3Var2 = kw3Var3;
                        um5Var2.n0();
                    }
                    ep.P(um5Var2, o4bVarA, q62Var8);
                    ep.P(um5Var2, oq9VarL3, q62Var5);
                    z8.v(iHashCode3, um5Var2, q62Var6, um5Var2);
                    ep.P(um5Var2, el8VarA3, q62Var7);
                    el8 el8VarL2 = bzb.l(bl8Var2, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f));
                    if (((Boolean) mw8Var2.getValue()).booleanValue()) {
                        i4 = R.mipmap.ic_invite_check2;
                    } else {
                        i4 = R.mipmap.ic_invite_check1;
                    }
                    androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(i4, um5Var2, r9);
                    if (((Boolean) mw8Var2.getValue()).booleanValue()) {
                        jD = n10.d(4294932084L);
                    } else {
                        jD = n10.d(4288256409L);
                    }
                    bl8Var2 = bl8Var2;
                    t30Var = t30Var2;
                    mw8Var = mw8Var2;
                    rs7Var = rs7Var2;
                    q62Var = q62Var7;
                    q62Var2 = q62Var5;
                    n10.f(aVarE1, "", el8VarL2, null, null, 0.0f, i08.n(jD), um5Var2, 56, 56);
                    q62Var8 = q62Var8;
                    kw3Var = kw3Var2;
                    q62Var3 = q62Var6;
                    c6d.a(rja.H(um5Var2, R.string.not_tip_again), n10.d0(bl8Var2, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14), n10.d(4288256409L), null, n43.B(um5Var2, 14), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, um5Var2, 384, 0, 262120);
                    um5Var2 = um5Var2;
                    i3 = 1;
                    um5Var2.p(true);
                    r4 = 0;
                    um5Var2.p(false);
                }
                mw8Var2 = mw8Var3;
                r9 = 0;
                final ?? r10 = 0 == true ? 1 : 0;
                objO2 = new Function0(this) { // from class: s31
                    public final /* synthetic */ BindPhoneTipDialog b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() throws IllegalArgumentException {
                        int i6 = r10;
                        mw8 mw8Var4 = mw8Var2;
                        BindPhoneTipDialog bindPhoneTipDialog2 = this.b;
                        switch (i6) {
                            case 0:
                                mw8Var4.setValue(Boolean.valueOf(!((Boolean) mw8Var4.getValue()).booleanValue()));
                                if (((Boolean) mw8Var4.getValue()).booleanValue()) {
                                    int iY6 = bindPhoneTipDialog2.Y6();
                                    if (iY6 == 0) {
                                        FirebaseStatisticManager.onFirebaseEvent("Home_OptNoRemind_1730");
                                    } else if (iY6 == 1) {
                                        FirebaseStatisticManager.onFirebaseEvent("Settings_NoRemind_1730");
                                    }
                                }
                                break;
                            default:
                                if (((Boolean) mw8Var4.getValue()).booleanValue()) {
                                    DemoCache.saveBindPhoneTipOver(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid(), bindPhoneTipDialog2.Y6());
                                }
                                int iY7 = bindPhoneTipDialog2.Y6();
                                if (iY7 == 0) {
                                    FirebaseStatisticManager.onFirebaseEvent("Home_NotBind_1730");
                                } else if (iY7 == 1) {
                                    FirebaseStatisticManager.onFirebaseEvent("Settings_ClickNotBind_1730");
                                }
                                bindPhoneTipDialog2.W6();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var2.k0(objO2);
                el8 el8VarM2 = ml2.m(el8VarD0, r9, null, (Function0) objO2, 15);
                o4b o4bVarA2 = n4b.a(t30Var2, kd6.m, um5Var2, 48);
                int iHashCode4 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL4 = um5Var2.l();
                el8 el8VarA4 = rja.A(um5Var2, el8VarM2);
                um5Var2.e0();
                if (um5Var2.S) {
                    kw3Var2 = kw3Var3;
                    um5Var2.k(kw3Var2);
                } else {
                    kw3Var2 = kw3Var3;
                    um5Var2.n0();
                }
                ep.P(um5Var2, o4bVarA2, q62Var8);
                ep.P(um5Var2, oq9VarL4, q62Var5);
                z8.v(iHashCode4, um5Var2, q62Var6, um5Var2);
                ep.P(um5Var2, el8VarA4, q62Var7);
                el8 el8VarL3 = bzb.l(bl8Var2, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f));
                if (((Boolean) mw8Var2.getValue()).booleanValue()) {
                    i4 = R.mipmap.ic_invite_check2;
                } else {
                    i4 = R.mipmap.ic_invite_check1;
                }
                androidx.compose.ui.graphics.painter.a aVarE2 = n10.e0(i4, um5Var2, r9);
                if (((Boolean) mw8Var2.getValue()).booleanValue()) {
                    jD = n10.d(4294932084L);
                } else {
                    jD = n10.d(4288256409L);
                }
                bl8Var2 = bl8Var2;
                t30Var = t30Var2;
                mw8Var = mw8Var2;
                rs7Var = rs7Var2;
                q62Var = q62Var7;
                q62Var2 = q62Var5;
                n10.f(aVarE2, "", el8VarL3, null, null, 0.0f, i08.n(jD), um5Var2, 56, 56);
                q62Var8 = q62Var8;
                kw3Var = kw3Var2;
                q62Var3 = q62Var6;
                c6d.a(rja.H(um5Var2, R.string.not_tip_again), n10.d0(bl8Var2, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14), n10.d(4288256409L), null, n43.B(um5Var2, 14), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, um5Var2, 384, 0, 262120);
                um5Var2 = um5Var2;
                i3 = 1;
                um5Var2.p(true);
                r4 = 0;
                um5Var2.p(false);
            } else {
                t30Var = t30Var2;
                mw8Var = mw8Var3;
                rs7Var = rs7Var3;
                q62Var = q62Var7;
                q62Var2 = q62Var5;
                q62Var3 = q62Var6;
                i3 = 1;
                r4 = 0;
                kw3Var = kw3Var3;
                um5Var2.a0(791360116);
                um5Var2.p(false);
            }
            bl8 bl8Var3 = bl8Var2;
            el8 el8VarE = bzb.e(n10.b0(n10.d0(bl8Var3, 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 7), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2), 1.0f);
            o4b o4bVarA3 = n4b.a(t30Var, kd6.l, um5Var2, r4);
            int iHashCode5 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL5 = um5Var2.l();
            el8 el8VarA5 = rja.A(um5Var2, el8VarE);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA3, q62Var8);
            ep.P(um5Var2, oq9VarL5, q62Var2);
            z8.v(iHashCode5, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA5, q62Var);
            String strH = rja.H(um5Var2, R.string.bind_phone_not);
            el8 el8VarS = n10.s(zk3.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(bl8Var3, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), n10.d(4294439666L), n43.h);
            int i6 = i5 & 14;
            ?? r15 = i6 != 4 ? r4 : i3;
            Object objO3 = um5Var2.O();
            rs7 rs7Var4 = rs7Var;
            if (r15 != 0 || objO3 == rs7Var4) {
                final mw8 mw8Var4 = mw8Var;
                objO3 = new Function0(this) { // from class: s31
                    public final /* synthetic */ BindPhoneTipDialog b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() throws IllegalArgumentException {
                        int i7 = i3;
                        mw8 mw8Var5 = mw8Var4;
                        BindPhoneTipDialog bindPhoneTipDialog2 = this.b;
                        switch (i7) {
                            case 0:
                                mw8Var5.setValue(Boolean.valueOf(!((Boolean) mw8Var5.getValue()).booleanValue()));
                                if (((Boolean) mw8Var5.getValue()).booleanValue()) {
                                    int iY6 = bindPhoneTipDialog2.Y6();
                                    if (iY6 == 0) {
                                        FirebaseStatisticManager.onFirebaseEvent("Home_OptNoRemind_1730");
                                    } else if (iY6 == 1) {
                                        FirebaseStatisticManager.onFirebaseEvent("Settings_NoRemind_1730");
                                    }
                                }
                                break;
                            default:
                                if (((Boolean) mw8Var5.getValue()).booleanValue()) {
                                    DemoCache.saveBindPhoneTipOver(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid(), bindPhoneTipDialog2.Y6());
                                }
                                int iY7 = bindPhoneTipDialog2.Y6();
                                if (iY7 == 0) {
                                    FirebaseStatisticManager.onFirebaseEvent("Home_NotBind_1730");
                                } else if (iY7 == 1) {
                                    FirebaseStatisticManager.onFirebaseEvent("Settings_ClickNotBind_1730");
                                }
                                bindPhoneTipDialog2.W6();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var2.k0(objO3);
            }
            um5 um5Var3 = um5Var2;
            c6d.a(strH, bzb.q(bzb.s(ml2.m(el8VarS, r4, null, (Function0) objO3, 15)), 3), n10.d(4289769648L), null, n43.B(um5Var2, 15), null, null, 0L, null, null, 0L, 0, false, 1, 0, new c7d(0L, 0L, null, 0L, 0L, null, 3, 0L, null, null, 16744447), um5Var3, 384, 24576, 114664);
            String strH2 = rja.H(um5Var3, R.string.bind_phone_go);
            el8 el8VarG = wt6.g(n10.r(zk3.d((ee3) um5Var3.j(d84Var2), (((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var3, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 19) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 1.0f)), rs7.b(y42.h(new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L)))), null, 6));
            boolean z3 = i6 == 4;
            Object objO4 = um5Var3.O();
            if (z3 || objO4 == rs7Var4) {
                bindPhoneTipDialog = this;
                objO4 = new q31(bindPhoneTipDialog, 2);
                um5Var3.k0(objO4);
            } else {
                bindPhoneTipDialog = this;
            }
            c6d.a(strH2, bzb.q(bzb.s(ml2.m(el8VarG, false, null, (Function0) objO4, 15)), 3), n10.d(4294967295L), null, n43.B(um5Var3, 15), null, null, 0L, null, null, 0L, 0, false, 1, 0, new c7d(0L, 0L, null, 0L, 0L, null, 3, 0L, null, null, 16744447), um5Var3, 384, 24576, 114664);
            um5Var = um5Var3;
            i2 = 1;
            z8.x(um5Var, true, true, true);
        } else {
            bindPhoneTipDialog = this;
            i2 = 1;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new r31(bindPhoneTipDialog, i, i2);
        }
    }

    public final int Y6() {
        return ((Number) this.b.getValue()).intValue();
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        DemoCache.addBindPhoneTipCount(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid(), Y6());
        super.onDestroyView();
    }
}