package com.wooya.mobile.ui.family;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.family.FamilyMemberBean;
import com.tongdaxing.xchat_core.family.FamilyPhotoBean;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.ui.family.FamilyModifyActivity;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter;
import defpackage.at4;
import defpackage.cu4;
import defpackage.da;
import defpackage.et4;
import defpackage.eu;
import defpackage.gs7;
import defpackage.gt4;
import defpackage.l56;
import defpackage.nt4;
import defpackage.ot4;
import defpackage.up;
import defpackage.xs1;
import defpackage.zs4;
import io.agora.rtc2.internal.AudioRoutingController;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.h0;

@ev2(FamilyPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 * Domain Role Signals: FamilyMemberBean, familyMemberBean, familyMemberBean2
 * Key Role Branches:
 *   - L259 [Family / Club Role]: if (familyMemberBean.getRoleStatus() == 1) {
 *   - L512 [Family / Club Role]: if (((FamilyMemberBean) obj).getUid() != j) {
 */
public final class FamilyModifyActivity extends BaseActivity<l56, FamilyPresenter> implements l56, wva {
    public static final /* synthetic */ int h = 0;
    public final ta7 d;
    public final h42 e;
    public boolean f;
    public int g = -1;

    public FamilyModifyActivity() {
        int i = 0;
        this.d = kotlin.a.b(new zs4(this, i));
        this.e = new h42(dka.a.b(com.wooya.mobile.ui.family.viewmodel.a.class), new nt4(this, i), new zs4(this, 4), new nt4(this, 1));
    }

    public static final ot4 B1(mw8 mw8Var) {
        return (ot4) mw8Var.getValue();
    }

    public static final int G1(mw8 mw8Var) {
        return ((Number) mw8Var.getValue()).intValue();
    }

    public static final boolean L1(mw8 mw8Var) {
        return ((Boolean) mw8Var.getValue()).booleanValue();
    }

    public static final boolean M1(mw8 mw8Var) {
        return ((Boolean) mw8Var.getValue()).booleanValue();
    }

    public final void F3(CountryInfo countryInfo) {
        p2().k(countryInfo.getCountryShort(), countryInfo.getCountryIcon(), countryInfo.getCountryName());
        AppViewModel.Companion.get().updateFamily(1);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    public final void P1(int i, int i2, kd2 kd2Var, el8 el8Var, String str) {
        int i3;
        el8 el8Var2;
        boolean z;
        kd2 kd2Var2;
        el8 el8Var3;
        wga wgaVarT;
        el8 el8Var4;
        str.getClass();
        kd2 kd2Var3 = (um5) kd2Var;
        kd2Var3.c0(872608725);
        if ((i & 6) == 0) {
            i3 = i | (kd2Var3.f(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                el8Var2 = el8Var;
                i3 |= kd2Var3.f(el8Var2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (kd2Var3.R(i3 & 1, z)) {
                if (i4 != 0) {
                    el8Var4 = bl8.a;
                } else {
                    el8Var4 = el8Var2;
                }
                int i5 = i3;
                kd2Var2 = kd2Var3;
                c6d.a(str, el8Var4, n10.d(4281545523L), (rk0) null, n43.B(kd2Var3, 12), (c95) null, g95.j, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, (i5 & 14) | 1573248 | (i5 & 112), 0, 262056);
                el8Var3 = el8Var4;
            } else {
                kd2Var2 = kd2Var3;
                kd2Var2.U();
                el8Var3 = el8Var2;
            }
            wgaVarT = kd2Var2.t();
            if (wgaVarT != null) {
                wgaVarT.d = new eu(this, str, el8Var3, i, i2, 2);
            }
        }
        i3 |= 48;
        el8Var2 = el8Var;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (kd2Var3.R(i3 & 1, z)) {
            if (i4 != 0) {
                el8Var4 = bl8.a;
            } else {
                el8Var4 = el8Var2;
            }
            int i6 = i3;
            kd2Var2 = kd2Var3;
            c6d.a(str, el8Var4, n10.d(4281545523L), (rk0) null, n43.B(kd2Var3, 12), (c95) null, g95.j, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, (i6 & 14) | 1573248 | (i6 & 112), 0, 262056);
            el8Var3 = el8Var4;
        } else {
            kd2Var2 = kd2Var3;
            kd2Var2.U();
            el8Var3 = el8Var2;
        }
        wgaVarT = kd2Var2.t();
        if (wgaVarT != null) {
            wgaVarT.d = new eu(this, str, el8Var3, i, i2, 2);
        }
    }

    public final void Q1(final FamilyMemberBean familyMemberBean, final Function1 function1, kd2 kd2Var, int i) {
        int i2;
        int i3;
        Function0 function0;
        um5 um5Var;
        o11 o11Var = kd6.g;
        familyMemberBean.getClass();
        function1.getClass();
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(708263755);
        if ((i & 6) == 0) {
            i2 = i | (um5Var2.h(familyMemberBean) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= um5Var2.h(function1) ? 32 : 16;
        }
        if (um5Var2.R(i2 & 1, (i2 & 19) != 18)) {
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 48) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarG = bzb.g(el8VarE, ((ee3) um5Var2.j(d84Var2)).n0(f));
            o4b o4bVarA = n4b.a(y00.a, kd6.l, um5Var2, 0);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            el8 el8VarA = rja.A(um5Var2, el8VarG);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean z = um5Var2.S;
            Function0 function2 = d67.T;
            if (z) {
                um5Var2.k(function2);
            } else {
                um5Var2.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var2, o4bVarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var2, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var2, numValueOf, q62Var3);
            ep.N(um5Var2);
            q62 q62Var4 = e08.g;
            ep.P(um5Var2, el8VarA, q62Var4);
            el8 el8VarL = bzb.l(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 48) / 375.0f));
            n11 n11Var = kd6.m;
            el8 el8VarV = el8VarL.v(new l2e(n11Var));
            int i4 = i2;
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL2 = um5Var2.l();
            el8 el8VarA2 = rja.A(um5Var2, el8VarV);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(function2);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC, q62Var);
            ep.P(um5Var2, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA2, q62Var4);
            boolean z2 = true;
            and.c(familyMemberBean.getAvatar(), (String) null, n0f.f(bzb.l(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 48) / 375.0f)), i4b.a), n10.e0(R.drawable.nim_avatar_default, um5Var2, 0), n10.e0(R.drawable.nim_avatar_default, um5Var2, 0), (lm2) null, um5Var2, 36912, 0, 32736);
            int roleStatus = familyMemberBean.getRoleStatus();
            if (roleStatus != 1) {
                i3 = roleStatus != 2 ? R.mipmap.ic_family_role_normal : R.mipmap.ic_family_role_manager;
            } else {
                i3 = R.mipmap.ic_family_role_main;
            }
            final int i5 = 0;
            n10.f(n10.e0(i3, um5Var2, 0), (String) null, wa1.a.a(bzb.l(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f)), kd6.k), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var2, 56, 120);
            um5Var2.p(true);
            el8 el8VarA3 = p4b.a(n10.d0(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 10), 1.0f);
            k62 k62VarA = i62.a(y00.d, kd6.o, um5Var2, 6);
            int iHashCode3 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL3 = um5Var2.l();
            el8 el8VarA4 = rja.A(um5Var2, el8VarA3);
            um5Var2.e0();
            if (um5Var2.S) {
                function0 = function2;
                um5Var2.k(function0);
            } else {
                function0 = function2;
                um5Var2.n0();
            }
            ep.P(um5Var2, k62VarA, q62Var);
            ep.P(um5Var2, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA4, q62Var4);
            el8 el8VarD = d60.d(bl8Var, 62);
            String nick = familyMemberBean.getNick();
            if (nick == null) {
                nick = UiStateKt.toastDefault;
            }
            Function0 function3 = function0;
            c6d.a(nick, el8VarD, n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, (c7d) null, um5Var2, 384, 24576, 245736);
            if (familyMemberBean.getRoleStatus() == 1) { // [ROLE: Family / Club Role]
                um5Var2.a0(-649730346);
                c6d.a(rja.G(R.string.me_user_id2, new Object[]{String.valueOf(familyMemberBean.getErbanNo())}, um5Var2), wt6.g(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13)), n10.d(4289572269L), (rk0) null, n43.B(um5Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, (c7d) null, um5Var2, 384, 24576, 245736);
                um5Var = um5Var2;
                um5Var.p(false);
            } else {
                um5Var2.a0(-649293432);
                c6d.a(rja.G(R.string.family_join_day, new Object[]{String.valueOf(TimeUtils.getDayOfNow(familyMemberBean.getJoinTime()))}, um5Var2), wt6.g(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13)), n10.d(4289572269L), (rk0) null, n43.B(um5Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, (c7d) null, um5Var2, 384, 24576, 245736);
                um5Var = um5Var2;
                um5Var.p(false);
            }
            um5Var.p(true);
            int roleStatus2 = familyMemberBean.getRoleStatus();
            rs7 rs7Var = id2.a;
            if (roleStatus2 == 1) {
                um5Var.a0(-953245059);
                el8 el8VarV2 = l06.j(bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 80) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 31) / 375.0f)), ((ee3) um5Var.j(d84Var2)).n0(((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels / 375.0f), n10.d(4294932084L), i4b.a(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f))).v(new l2e(n11Var));
                boolean zH = ((i4 & 112) == 32) | um5Var.h(familyMemberBean);
                Object objO = um5Var.O();
                if (zH || objO == rs7Var) {
                    objO = new Function0() { // from class: kt4
                        public final Object invoke() {
                            int i6 = i5;
                            FamilyMemberBean familyMemberBean2 = familyMemberBean;
                            Function1 function4 = function1;
                            switch (i6) {
                                case 0:
                                    int i7 = FamilyModifyActivity.h;
                                    function4.invoke(Long.valueOf(familyMemberBean2.getUid()));
                                    break;
                                default:
                                    int i8 = FamilyModifyActivity.h;
                                    function4.invoke(Long.valueOf(familyMemberBean2.getUid()));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    um5Var.k0(objO);
                }
                el8 el8VarM = ml2.m(el8VarV2, false, (String) null, (Function0) objO, 15);
                p68 p68VarC2 = ka1.c(o11Var, false);
                int iHashCode4 = Long.hashCode(um5Var.T);
                oq9 oq9VarL4 = um5Var.l();
                el8 el8VarA5 = rja.A(um5Var, el8VarM);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(function3);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, p68VarC2, q62Var);
                ep.P(um5Var, oq9VarL4, q62Var2);
                z8.v(iHashCode4, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA5, q62Var4);
                um5 um5Var3 = um5Var;
                c6d.a(rja.H(um5Var, R.string.family_leader_change), d60.d(bl8Var, 62), n10.d(4294932084L), (rk0) null, n43.B(um5Var3, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, (c7d) null, um5Var3, 384, 24576, 245736);
                um5Var2 = um5Var3;
                um5Var2.p(true);
                um5Var2.p(false);
            } else {
                um5Var.a0(-952446220);
                el8 el8VarV3 = gs7.e(new k52[]{new k52(n10.d(4278223464L)), new k52(n10.d(4278212699L))}, zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f, bzb.m((el8) 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x05f0: INVOKE (r0v12 'el8VarV3' el8) = 
                      (wrap el8:0x05e7: INVOKE 
                      (wrap k52[]:0x05e2: FILLED_NEW_ARRAY 
                      (wrap k52:0x05d1: CONSTRUCTOR (wrap long:0x05cb: INVOKE (4278223464L long) STATIC call: n10.d(long):long A[WRAPPED] (LINE:1484)) A[WRAPPED] (LINE:1490) call: k52.<init>(long):void type: CONSTRUCTOR)
                      (wrap k52:0x05df: CONSTRUCTOR (wrap long:0x05d9: INVOKE (4278212699L long) STATIC call: n10.d(long):long A[WRAPPED] (LINE:1498)) A[WRAPPED] (LINE:1504) call: k52.<init>(long):void type: CONSTRUCTOR)
                     A[WRAPPED] (LINE:1507) elemType: k52)
                      (wrap el8:0x05c2: INVOKE 
                      (wrap ee3:0x05c0: CHECK_CAST (ee3) (wrap java.lang.Object:0x05bc: INVOKE (r12v7 'um5Var' um5), (r2v1 'd84Var2' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1469)))
                      (wrap float:0x05ba: ARITH (wrap int:0x05b7: ARITH (wrap int:0x05b5: IGET 
                      (wrap android.util.DisplayMetrics:0x05b1: INVOKE 
                      (wrap android.content.res.Resources:0x05ad: INVOKE 
                      (wrap android.content.Context:0x05ab: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x05a7: INVOKE (r12v7 'um5Var' um5), (r15v0 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1448)))
                     VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:1454))
                     VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:1458))
                     A[WRAPPED] (LINE:1462) android.util.DisplayMetrics.widthPixels int) * (15 int) A[WRAPPED] (LINE:1464)) / (375.0f float) A[WRAPPED] (LINE:1467))
                      (wrap el8:0x05a3: INVOKE 
                      (wrap el8:?: CAST (el8) (r39v2 ?? I:el8))
                      (wrap float:0x057e: INVOKE 
                      (wrap ee3:0x057c: CHECK_CAST (ee3) (wrap java.lang.Object:0x0574: INVOKE (r12v7 'um5Var' um5), (r2v1 'd84Var2' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1397)))
                      (wrap float:0x0572: ARITH (wrap int:0x056f: ARITH (wrap int:0x056d: IGET 
                      (wrap android.util.DisplayMetrics:0x0569: INVOKE 
                      (wrap android.content.res.Resources:0x0565: INVOKE 
                      (wrap android.content.Context:0x0563: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x055f: INVOKE (r12v7 'um5Var' um5), (r15v0 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1376)))
                     VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:1382))
                     VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:1386))
                     A[WRAPPED] (LINE:1390) android.util.DisplayMetrics.widthPixels int) * (80 int) A[WRAPPED] (LINE:1392)) / (375.0f float) A[WRAPPED] (LINE:1395))
                     INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:1407))
                      (wrap float:0x059f: INVOKE 
                      (wrap ee3:0x059d: CHECK_CAST (ee3) (wrap java.lang.Object:0x0597: INVOKE (r12v7 'um5Var' um5), (r2v1 'd84Var2' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1432)))
                      (wrap float:0x0595: ARITH (wrap int:0x0592: ARITH (wrap int:0x0590: IGET 
                      (wrap android.util.DisplayMetrics:0x058c: INVOKE 
                      (wrap android.content.res.Resources:0x0588: INVOKE 
                      (wrap android.content.Context:0x0586: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x0582: INVOKE (r12v7 'um5Var' um5), (r15v0 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1411)))
                     VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:1417))
                     VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:1421))
                     A[WRAPPED] (LINE:1425) android.util.DisplayMetrics.widthPixels int) * (31 int) A[WRAPPED] (LINE:1427)) / (375.0f float) A[WRAPPED] (LINE:1430))
                     INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:1440))
                     STATIC call: bzb.m(el8, float, float):el8 A[WRAPPED] (LINE:1444))
                     STATIC call: zk3.d(ee3, float, el8):el8 A[WRAPPED] (LINE:1475))
                      (null h4b)
                      (6 int)
                     STATIC call: gs7.e(k52[], el8, h4b, int):el8 A[MD:(k52[], el8, h4b, int):el8 (m), WRAPPED] (LINE:1512))
                      (wrap l2e:0x05ed: CONSTRUCTOR (r14v4 'n11Var' n11) A[WRAPPED] (LINE:1518) call: l2e.<init>(n11):void type: CONSTRUCTOR)
                     INTERFACE call: el8.v(el8):el8 A[DECLARE_VAR] (LINE:1521) in method: com.wooya.mobile.ui.family.FamilyModifyActivity.Q1(com.tongdaxing.xchat_core.family.FamilyMemberBean, kotlin.jvm.functions.Function1, kd2, int):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes5.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r39v2 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 1707
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.family.FamilyModifyActivity.Q1(com.tongdaxing.xchat_core.family.FamilyMemberBean, kotlin.jvm.functions.Function1, kd2, int):void");
            }

            public final void S1(FamilyPhotoBean familyPhotoBean, Function0 function0, Function1 function1, Function1 function2, kd2 kd2Var, int i) {
                int i2;
                um5 um5Var = (um5) kd2Var;
                um5Var.c0(-414598890);
                int i3 = 4;
                if ((i & 6) == 0) {
                    i2 = (um5Var.h(familyPhotoBean) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= um5Var.h(function0) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= um5Var.h(function1) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i2 |= um5Var.h(function2) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL;
                }
                if (um5Var.R(i2 & 1, (i2 & 1171) != 1170)) {
                    boolean z = (i2 & 112) == 32;
                    Object objO = um5Var.O();
                    if (z || objO == id2.a) {
                        objO = new et4(i3, function0);
                        um5Var.k0(objO);
                    }
                    hme.c((Function0) objO, new nn3(3), t23.A(1279268653, new da(familyPhotoBean, 7, function1, function2), um5Var), um5Var, 432);
                } else {
                    um5Var.U();
                }
                wga wgaVarT = um5Var.t();
                if (wgaVarT != null) {
                    wgaVarT.d = new xs1(this, familyPhotoBean, function0, function1, function2, i, 5);
                }
            }

            @Override // com.wooya.mobile.base.activity.BaseActivity
            public final void X0(String str, String str2) {
                str.getClass();
                if (this.f) {
                    p2().j(str);
                    return;
                }
                if (this.g > 0) {
                    p2().e(this.g, str);
                } else {
                    p2().a(str);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Family_Upload_background);
            }

            @Override // defpackage.l56
            public final void Y0() {
                AppViewModel.Companion.get().updateFamily(-1);
                finish();
            }

            public final long m2() {
                return ((Number) this.d.getValue()).longValue();
            }

            public final void onCreate(Bundle bundle) {
                super.onCreate(bundle);
                getLifecycle().a(new cu4(new at4(this, 1)));
                kb2.a(this, new androidx.compose.runtime.internal.a(-968900908, true, new gt4(this, 0)));
            }

            public final com.wooya.mobile.ui.family.viewmodel.a p2() {
                return (com.wooya.mobile.ui.family.viewmodel.a) this.e.getValue();
            }

            @Override // defpackage.l56
            public final void r(long j) {
                Object value;
                ot4 ot4Var;
                q2c q2cVar;
                h0 h0Var = p2().d;
                do {
                    value = h0Var.getValue();
                    ot4Var = (ot4) value;
                    q2cVar = new q2c();
                    q2c q2cVar2 = ot4Var.j;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : q2cVar2) {
                        if (((FamilyMemberBean) obj).getUid() != j) { // [ROLE: Family / Club Role]
                            arrayList.add(obj);
                        }
                    }
                    q2cVar.addAll(arrayList);
                    Unit unit = Unit.a;
                } while (!h0Var.j(value, ot4.a(ot4Var, null, null, null, null, null, null, null, null, null, q2cVar, null, 0, 15359)));
                AppViewModel.Companion.get().updateFamily(1);
            }

            public final void s1(Function0 function0, Function0 function1, kd2 kd2Var, int i) {
                int i2;
                um5 um5Var = (um5) kd2Var;
                um5Var.c0(-349293845);
                if ((i & 6) == 0) {
                    i2 = (um5Var.h(function0) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= um5Var.h(function1) ? 32 : 16;
                }
                if (um5Var.R(i2 & 1, (i2 & 19) != 18)) {
                    boolean z = (i2 & 14) == 4;
                    Object objO = um5Var.O();
                    if (z || objO == id2.a) {
                        objO = new et4(5, function0);
                        um5Var.k0(objO);
                    }
                    hme.c((Function0) objO, new nn3(3), t23.A(-984645388, new jt4(function0, function1), um5Var), um5Var, 432);
                } else {
                    um5Var.U();
                }
                wga wgaVarT = um5Var.t();
                if (wgaVarT != null) {
                    wgaVarT.d = new up((Object) this, function0, function1, i, 7);
                }
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v22 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
                	at jadx.core.dex.visitors.ModVisitor.$r8$lambda$bQfgqLlPsaTl--Cf1Gj6CnjoEeg(ModVisitor.java:0)
                	at jadx.core.dex.visitors.ModVisitor$$ExternalSyntheticLambda0.accept(D8$$SyntheticClass:0)
                	at java.util.ArrayList.forEach(ArrayList.java:1621)
                	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            public final void u1(final com.wooya.mobile.ui.family.viewmodel.a r110, final kotlin.jvm.functions.Function0 r111, final kotlin.jvm.functions.Function0 r112, final kotlin.jvm.functions.Function0 r113, final kotlin.jvm.functions.Function0 r114, kotlin.jvm.functions.Function1 r115, final kotlin.jvm.functions.Function0 r116, kotlin.jvm.functions.Function0 r117, final kotlin.jvm.functions.Function0 r118, final kotlin.jvm.functions.Function0 r119, final kotlin.jvm.functions.Function1 r120, kd2 r121, final int r122) {
                /*
                    Method dump skipped, instruction units count: 8161
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.family.FamilyModifyActivity.u1(com.wooya.mobile.ui.family.viewmodel.a, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kd2, int):void");
            }

            @Override // com.wooya.mobile.base.activity.BaseActivity
            public /* bridge */ /* synthetic */ void showLoading(View view) {
            }
        }