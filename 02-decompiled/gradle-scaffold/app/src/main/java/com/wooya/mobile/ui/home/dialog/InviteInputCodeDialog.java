package com.wooya.mobile.ui.home.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.material3.g;
import androidx.compose.ui.graphics.painter.a;
import androidx.compose.ui.res.ResourceResolutionException;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.bl8;
import defpackage.bzb;
import defpackage.c6d;
import defpackage.c7d;
import defpackage.d67;
import defpackage.d84;
import defpackage.dka;
import defpackage.e08;
import defpackage.ee3;
import defpackage.el8;
import defpackage.ep;
import defpackage.fp;
import defpackage.gia;
import defpackage.i62;
import defpackage.ic4;
import defpackage.id2;
import defpackage.k52;
import defpackage.k62;
import defpackage.ka1;
import defpackage.kd2;
import defpackage.kd6;
import defpackage.km2;
import defpackage.kw3;
import defpackage.l10;
import defpackage.lff;
import defpackage.m11;
import defpackage.ml2;
import defpackage.mw8;
import defpackage.n10;
import defpackage.n11;
import defpackage.n43;
import defpackage.n4b;
import defpackage.o4b;
import defpackage.oq9;
import defpackage.p4b;
import defpackage.p68;
import defpackage.ppb;
import defpackage.pv8;
import defpackage.q62;
import defpackage.qde;
import defpackage.qi2;
import defpackage.rja;
import defpackage.rs7;
import defpackage.sc1;
import defpackage.t30;
import defpackage.te2;
import defpackage.uc2;
import defpackage.um5;
import defpackage.ux4;
import defpackage.wga;
import defpackage.wl;
import defpackage.y00;
import defpackage.z8;
import defpackage.zk3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class InviteInputCodeDialog extends BaseComposeDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void S6(kd2 kd2Var, int i) throws IllegalStateException, ResourceResolutionException, IllegalArgumentException {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(512037926);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            X6(null, um5Var, ((i2 << 3) & RoomEvent.ROOM_COUPLE_UP_MICRO) | 64);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(this, i, 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0710  */
    /* JADX WARN: Code duplicated, block: B:102:0x0714  */
    /* JADX WARN: Code duplicated, block: B:105:0x071d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0721  */
    /* JADX WARN: Code duplicated, block: B:111:0x072a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0731  */
    /* JADX WARN: Code duplicated, block: B:75:0x0524  */
    /* JADX WARN: Code duplicated, block: B:78:0x052b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0536  */
    /* JADX WARN: Code duplicated, block: B:83:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:89:0x060a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0611 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0613  */
    /* JADX WARN: Code duplicated, block: B:96:0x0699  */
    /* JADX WARN: Code duplicated, block: B:97:0x069f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [um5] */
    /* JADX WARN: Type inference failed for: r12v20, types: [kd2, um5] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r14v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r17v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void X6(jl6 jl6Var, kd2 kd2Var, int i) throws IllegalStateException, ResourceResolutionException, IllegalArgumentException {
        InviteInputCodeDialog inviteInputCodeDialog;
        int i2;
        jl6 jl6Var2;
        ?? r12;
        jl6 jl6Var3;
        int i3;
        mw8 mw8Var;
        InviteInputCodeDialog inviteInputCodeDialog2;
        boolean z;
        boolean zH;
        Object objO;
        rs7 rs7Var;
        gia giaVar;
        ?? r14;
        d84 d84Var;
        boolean z2;
        Object cVar;
        ?? r3;
        Object objO2;
        ?? r20;
        InviteInputCodeDialog inviteInputCodeDialog3;
        boolean z3;
        Object objO3;
        int i4;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1674718807);
        int i5 = (i & 6) == 0 ? i | 2 : i;
        if ((i & 48) == 0) {
            i5 |= (i & 64) == 0 ? um5Var.f(this) : um5Var.h(this) ? 32 : 16;
        }
        if (um5Var.R(i5 & 1, (i5 & 19) != 18)) {
            um5Var.W();
            if ((i & 1) == 0 || um5Var.A()) {
                qde qdeVarA = or7.a(um5Var);
                if (qdeVarA == null) {
                    l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    jl6Var3 = (jl6) zk6.V(dka.a.b(jl6.class), qdeVarA, (mt4) null, lff.u(qdeVarA), um5Var);
                    i3 = i5 & (-15);
                }
            } else {
                um5Var.U();
                i3 = i5 & (-15);
                jl6Var3 = jl6Var;
            }
            int i6 = i3;
            um5Var.q();
            Object objO4 = um5Var.O();
            rs7 rs7Var2 = id2.a;
            if (objO4 == rs7Var2) {
                objO4 = qi2.E("");
                um5Var.k0(objO4);
            }
            mw8 mw8Var2 = (mw8) objO4;
            Object objO5 = um5Var.O();
            if (objO5 == rs7Var2) {
                objO5 = qi2.E(Boolean.FALSE);
                um5Var.k0(objO5);
            }
            mw8 mw8Var3 = (mw8) objO5;
            Object objO6 = um5Var.O();
            if (objO6 == rs7Var2) {
                objO6 = qi2.E(Boolean.FALSE);
                um5Var.k0(objO6);
            }
            mw8 mw8Var4 = (mw8) objO6;
            p68 p68VarC = ka1.c(kd6.g, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            bl8 bl8Var = bl8.a;
            el8 el8VarA = rja.A(um5Var, bl8Var);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z4 = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z4) {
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
            d84 d84Var2 = fp.b;
            float f = (((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * DrawableTextView.ANGLE_315_DEGREE) / 375.0f;
            d84 d84Var3 = te2.h;
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var.j(d84Var3)).n0(f), ((ee3) um5Var.j(d84Var3)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 455) / 375.0f));
            p68 p68VarC2 = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarM);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC2, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            a aVarE0 = n10.e0(R.mipmap.ic_invite_code_bg, um5Var, 0);
            ux4 ux4Var = bzb.c;
            ic4 ic4Var = km2.g;
            jl6 jl6Var4 = jl6Var3;
            n10.f(aVarE0, null, ux4Var, null, ic4Var, 0.0f, null, um5Var, 25016, RoomEvent.ROOM_VIDEO_PK_INVITE_AGREE_NOTIFY);
            el8 el8VarV = n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var3)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * RoomEvent.ROOM_EVENT_AUDIO_ROOM_PK_AWARD) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var3)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2).v(ux4Var);
            k62 k62VarA = i62.a(y00.c, kd6.o, um5Var, 0);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarV);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            String strH = rja.H(um5Var, R.string.invite_main_tip);
            m11 m11Var = kd6.p;
            c6d.a(strH, new y16(m11Var), n10.d(4290804321L), null, n43.B(um5Var, 16), null, null, 0L, null, null, 0L, 0, false, 2, 0, new c7d(0L, 0L, null, 0L, 0L, null, 3, 0L, null, null, 16744447), um5Var, 384, 24576, 114664);
            el8 el8VarE = bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var3)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13), 1.0f);
            n11 n11Var = kd6.m;
            t30 t30Var = y00.a;
            o4b o4bVarA = n4b.a(t30Var, n11Var, um5Var, 48);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarE);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA4, q62Var4);
            el8 el8VarD = zk3.d((ee3) um5Var.j(d84Var3), (((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 9) / 375.0f, bzb.g(p4b.a(bl8Var, 1.0f), ((ee3) um5Var.j(d84Var3)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)));
            long jD = n10.d(4294967295L);
            gia giaVar2 = n43.h;
            el8 el8VarB0 = n10.b0(n10.s(el8VarD, jD, giaVar2), ((ee3) um5Var.j(d84Var3)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 2);
            String str = (String) mw8Var2.getValue();
            long j = k52.f;
            y3d y3dVarC = g.c(j, j, 0L, n10.d(4290804321L), j, j, 0L, um5Var, 2147477199);
            c7d c7dVar = new c7d(n10.d(4290804321L), n43.B(um5Var, 20), null, 0L, 0L, null, 3, 0L, null, null, 16744444);
            Object objO7 = um5Var.O();
            if (objO7 == rs7Var2) {
                mw8Var = mw8Var2;
                objO7 = new gt(mw8Var, 15);
                um5Var.k0(objO7);
            } else {
                mw8Var = mw8Var2;
            }
            mw8 mw8Var5 = mw8Var;
            lzb.g(str, (Function1) objO7, el8VarB0, false, c7dVar, (qvd) null, (zy6) null, (xy6) null, true, 1, (pv8) null, (Function2) null, (Function1) null, (sc1) null, y3dVarC, (ppb) null, um5Var, 48, 432, 387032);
            boolean zBooleanValue = ((Boolean) mw8Var3.getValue()).booleanValue();
            el8 el8VarS = n10.s(zk3.d((ee3) um5Var.j(d84Var3), (((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 9) / 375.0f, bzb.o(bzb.g(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var3)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var3)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), ((ee3) um5Var.j(d84Var3)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 98) / 375.0f), 0.0f, 2)), n10.d(4294956239L), giaVar2);
            int i7 = i6 & RoomEvent.ROOM_COUPLE_UP_MICRO;
            if (i7 != 32) {
                if ((i6 & 64) != 0) {
                    inviteInputCodeDialog2 = this;
                    if (um5Var.h(inviteInputCodeDialog2)) {
                    }
                    zH = z | um5Var.h(jl6Var4);
                    objO = um5Var.O();
                    if (zH) {
                        rs7Var = rs7Var2;
                    } else {
                        rs7Var = rs7Var2;
                        if (objO != rs7Var) {
                            d84Var = d84Var3;
                            giaVar = giaVar2;
                            cVar = objO;
                            z2 = true;
                            r14 = 0;
                        }
                        lzb.b(ml2.m(el8VarS, r14, null, (Function0) cVar, 15), (wl) null, zBooleanValue, f18.c, um5Var, 3072);
                        um5Var.p(z2);
                        String resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_invite_code_banner);
                        el8 el8VarD2 = zk3.d((ee3) um5Var.j(d84Var), (((Context) um5Var.j(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x05f5: INVOKE (r1v18 'el8VarD2' el8) = 
                              (wrap ee3:0x05f3: CHECK_CAST (ee3) (wrap java.lang.Object:0x05ef: INVOKE (r4v1 'um5Var' um5), (r13v26 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[MD:(q9a):java.lang.Object (m), WRAPPED] (LINE:1520)))
                              (wrap float:0x05ed: ARITH (wrap int:0x05ea: ARITH (wrap int:0x05e8: IGET 
                              (wrap android.util.DisplayMetrics:0x05e4: INVOKE 
                              (wrap android.content.res.Resources:0x05e0: INVOKE 
                              (wrap android.content.Context:0x05de: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x05da: INVOKE (r4v1 'um5Var' um5), (r1v2 q9a) VIRTUAL call: um5.j(q9a):java.lang.Object A[MD:(q9a):java.lang.Object (m), WRAPPED] (LINE:1499)))
                             VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:1505))
                             VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:1509))
                             A[WRAPPED] (LINE:1513) android.util.DisplayMetrics.widthPixels int) * (9 int) A[WRAPPED] (LINE:1515)) / (375.0f float) A[WRAPPED] (LINE:1518))
                              (wrap el8:0x05d6: INVOKE 
                              (wrap el8:0x05b3: INVOKE 
                              (wrap el8:0x05ad: INVOKE 
                              (wrap el8:0x05a2: INVOKE 
                              (r5v0 'bl8Var' bl8)
                              (0.0f float)
                              (wrap float:0x0596: INVOKE 
                              (wrap ee3:0x0594: CHECK_CAST (ee3) (wrap java.lang.Object:0x0590: INVOKE (r4v1 'um5Var' um5), (r13v26 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[MD:(q9a):java.lang.Object (m), WRAPPED] (LINE:1425)))
                              (wrap float:0x058e: ARITH (wrap int:0x058b: ARITH (wrap int:0x0589: IGET 
                              (wrap android.util.DisplayMetrics:0x0585: INVOKE 
                              (wrap android.content.res.Resources:0x0581: INVOKE 
                              (wrap android.content.Context:0x057f: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x057b: INVOKE (r4v1 'um5Var' um5), (r1v2 q9a) VIRTUAL call: um5.j(q9a):java.lang.Object A[MD:(q9a):java.lang.Object (m), WRAPPED] (LINE:1404)))
                             VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:1410))
                             VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:1414))
                             A[WRAPPED] (LINE:1418) android.util.DisplayMetrics.widthPixels int) * (25 int) A[WRAPPED] (LINE:1420)) / (375.0f float) A[WRAPPED] (LINE:1423))
                             INTERFACE call: ee3.n0(float):float A[MD:(float):float (m), WRAPPED] (LINE:1431))
                              (0.0f float)
                              (0.0f float)
                              (13 int)
                             STATIC call: n10.d0(el8, float, float, float, float, int):el8 A[MD:(el8, float, float, float, float, int):el8 (m), WRAPPED] (LINE:1443))
                              (wrap y16:0x05aa: CONSTRUCTOR (r9v9 'm11Var' m11) A[WRAPPED] (LINE:1451) call: y16.<init>(m11):void type: CONSTRUCTOR)
                             INTERFACE call: el8.v(el8):el8 A[MD:(el8):el8 (m), WRAPPED] (LINE:1454))
                              (1.0f float)
                             STATIC call: bzb.e(el8, float):el8 A[MD:(el8, float):el8 (m), WRAPPED] (LINE:1460))
                              (wrap float:0x05d2: INVOKE 
                              (wrap ee3:0x05d0: CHECK_CAST (ee3) (wrap java.lang.Object:0x05cc: INVOKE (r4v1 'um5Var' um5), (r13v26 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[MD:(q9a):java.lang.Object (m), WRAPPED] (LINE:1485)))
                              (wrap float:0x05ca: ARITH (wrap int:0x05c7: ARITH (wrap int:0x05c5: IGET 
                              (wrap android.util.DisplayMetrics:0x05c1: INVOKE 
                              (wrap android.content.res.Resources:0x05bd: INVOKE 
                              (wrap android.content.Context:0x05bb: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x05b7: INVOKE (r4v1 'um5Var' um5), (r1v2 q9a) VIRTUAL call: um5.j(q9a):java.lang.Object A[MD:(q9a):java.lang.Object (m), WRAPPED] (LINE:1464)))
                             VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:1470))
                             VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:1474))
                             A[WRAPPED] (LINE:1478) android.util.DisplayMetrics.widthPixels int) * (83 int) A[WRAPPED] (LINE:1480)) / (375.0f float) A[WRAPPED] (LINE:1483))
                             INTERFACE call: ee3.n0(float):float A[MD:(float):float (m), WRAPPED] (LINE:1491))
                             STATIC call: bzb.g(el8, float):el8 A[MD:(el8, float):el8 (m), WRAPPED] (LINE:1495))
                             STATIC call: zk3.d(ee3, float, el8):el8 A[DECLARE_VAR, MD:(ee3, float, el8):el8 (m)] (LINE:1526) in method: com.wooya.mobile.ui.home.dialog.InviteInputCodeDialog.X6(jl6, kd2, int):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes.dex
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
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v2 q9a
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 2192
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.home.dialog.InviteInputCodeDialog.X6(jl6, kd2, int):void");
                    }

                    @Override // androidx.fragment.app.Fragment
                    public final void onViewCreated(View view, Bundle bundle) {
                        view.getClass();
                        super.onViewCreated(view, bundle);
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