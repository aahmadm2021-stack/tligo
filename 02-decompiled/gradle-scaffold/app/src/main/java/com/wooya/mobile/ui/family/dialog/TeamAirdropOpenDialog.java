package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.j;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.ui.family.dialog.TeamAirdropOpenDialog;
import com.wooya.mobile.ui.family.viewmodel.d;
import defpackage.ebc;
import defpackage.g2c;
import defpackage.gs7;
import defpackage.iw;
import defpackage.pyc;
import defpackage.z0d;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class TeamAirdropOpenDialog extends BaseComposeDialogFragment {
    public final ta7 b;
    public final ta7 c;
    public final ta7 d;
    public final ta7 e;

    public TeamAirdropOpenDialog() {
        final int i = 0;
        this.b = kotlin.a.b(new Function0(this) { // from class: y0d
            public final /* synthetic */ TeamAirdropOpenDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                TeamAirdropOpenDialog teamAirdropOpenDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = teamAirdropOpenDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("airdropId") : 0L);
                    case 1:
                        Bundle arguments2 = teamAirdropOpenDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("airdropType") : 0);
                    case 2:
                        Bundle arguments3 = teamAirdropOpenDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("avatar");
                        }
                        return null;
                    default:
                        Bundle arguments4 = teamAirdropOpenDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("nick");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.c = kotlin.a.b(new Function0(this) { // from class: y0d
            public final /* synthetic */ TeamAirdropOpenDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                TeamAirdropOpenDialog teamAirdropOpenDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = teamAirdropOpenDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("airdropId") : 0L);
                    case 1:
                        Bundle arguments2 = teamAirdropOpenDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("airdropType") : 0);
                    case 2:
                        Bundle arguments3 = teamAirdropOpenDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("avatar");
                        }
                        return null;
                    default:
                        Bundle arguments4 = teamAirdropOpenDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("nick");
                        }
                        return null;
                }
            }
        });
        final int i3 = 2;
        this.d = kotlin.a.b(new Function0(this) { // from class: y0d
            public final /* synthetic */ TeamAirdropOpenDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                TeamAirdropOpenDialog teamAirdropOpenDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = teamAirdropOpenDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("airdropId") : 0L);
                    case 1:
                        Bundle arguments2 = teamAirdropOpenDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("airdropType") : 0);
                    case 2:
                        Bundle arguments3 = teamAirdropOpenDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("avatar");
                        }
                        return null;
                    default:
                        Bundle arguments4 = teamAirdropOpenDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("nick");
                        }
                        return null;
                }
            }
        });
        final int i4 = 3;
        this.e = kotlin.a.b(new Function0(this) { // from class: y0d
            public final /* synthetic */ TeamAirdropOpenDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                TeamAirdropOpenDialog teamAirdropOpenDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = teamAirdropOpenDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("airdropId") : 0L);
                    case 1:
                        Bundle arguments2 = teamAirdropOpenDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("airdropType") : 0);
                    case 2:
                        Bundle arguments3 = teamAirdropOpenDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("avatar");
                        }
                        return null;
                    default:
                        Bundle arguments4 = teamAirdropOpenDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("nick");
                        }
                        return null;
                }
            }
        });
    }

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1955347775);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, 2106467433);
            boolean z = (i2 & 14) == 4;
            Object objO = um5Var.O();
            int i3 = 8;
            if (z || objO == id2.a) {
                objO = new g2c(this, i3);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, d.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            X6((d) dl6.W(hkaVar.b(d.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var), um5Var, ((i2 << 3) & 112) | 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0515  */
    /* JADX WARN: Code duplicated, block: B:77:0x051e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0524 A[PHI: r6
      0x0524: PHI (r6v40 com.wooya.mobile.ui.family.viewmodel.d) = (r6v35 com.wooya.mobile.ui.family.viewmodel.d), (r6v41 com.wooya.mobile.ui.family.viewmodel.d) binds: [B:79:0x0522, B:75:0x051b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x0526  */
    /* JADX WARN: Code duplicated, block: B:84:0x0530 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0532  */
    /* JADX WARN: Code duplicated, block: B:88:0x064e  */
    /* JADX WARN: Code duplicated, block: B:90:0x065c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0670  */
    public final void X6(d dVar, kd2 kd2Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        char c;
        int i5;
        TeamAirdropOpenDialog teamAirdropOpenDialog;
        boolean z2;
        d dVar2;
        boolean z3;
        boolean z4;
        Object objO;
        Object obj;
        Object objO2;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(930222976);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? um5Var.f(dVar) : um5Var.h(dVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? um5Var.f(this) : um5Var.h(this) ? 32 : 16;
        }
        int i6 = i2;
        if (um5Var.R(i6 & 1, (i6 & 19) != 18)) {
            um5Var.W();
            if ((i & 1) != 0 && !um5Var.A()) {
                um5Var.U();
            }
            um5Var.q();
            mw8 mw8VarA = j.a(dVar.d, um5Var);
            p68 p68VarC = ka1.c(kd6.g, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            bl8 bl8Var = bl8.a;
            el8 el8VarA = rja.A(um5Var, bl8Var);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z5 = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z5) {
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
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 352) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0(f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 494) / 375.0f));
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
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            String resourceOnlinePathById = appGlobalVariable.getResourceOnlinePathById(R.string.ic_airdrop_open_type_bg);
            ux4 ux4Var = bzb.c;
            ic4 ic4Var = km2.g;
            and.b(resourceOnlinePathById, (String) null, ux4Var, ic4Var, (r52) null, um5Var, 1573296, 1976);
            String str = (String) this.d.getValue();
            el8 el8VarD0 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 45) / 375.0f), 0.0f, 0.0f, 13);
            o11 o11Var = kd6.d;
            wa1 wa1Var = wa1.a;
            el8 el8VarM2 = bzb.m(wa1Var.a(el8VarD0, o11Var), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 67) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 67) / 375.0f));
            h4b h4bVar = i4b.a;
            and.b(str, (String) null, l06.j(n0f.f(el8VarM2, h4bVar), ((ee3) um5Var.j(d84Var2)).n0(((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels / 375.0f), n10.d(4294700746L), h4bVar), (lm2) null, (r52) null, um5Var, 48, 2040);
            String str2 = (String) this.e.getValue();
            if (str2 == null) {
                str2 = UiStateKt.toastDefault;
            }
            ta7 ta7Var = this.c;
            int iIntValue = ((Number) ta7Var.getValue()).intValue();
            if (iIntValue == 1) {
                z = false;
                i3 = -698510990;
                i4 = R.string.airdrop_type1;
            } else if (iIntValue != 2) {
                i3 = -698506286;
                i4 = R.string.airdrop_type3;
                z = false;
            } else {
                z = false;
                i3 = -698508686;
                i4 = R.string.airdrop_type2;
            }
            c6d.a(rja.G(R.string.airdop_open_title, new Object[]{str2, gs7.l(um5Var, i3, i4, um5Var, z)}, um5Var), wa1Var.a(wt6.g(bzb.e(n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 128) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 2), 1.0f)), o11Var), n10.d(4294288931L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            and.b(appGlobalVariable.getResourceOnlinePathById(R.string.ic_airdrop_open_light), (String) null, bzb.l(wt6.h(um5Var, n10.d0(wa1Var.a(bl8Var, o11Var), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 93) / 375.0f), 0.0f, 0.0f, 13)), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH) / 375.0f)), ic4Var, (r52) null, um5Var, 1572912, 1976);
            int iIntValue2 = ((Number) ta7Var.getValue()).intValue();
            if (iIntValue2 != 1) {
                c = 2;
                i5 = iIntValue2 != 2 ? R.string.ic_airdrop_open_type_bg3 : R.string.ic_airdrop_open_type_bg2;
            } else {
                c = 2;
                i5 = R.string.ic_airdrop_open_type_bg1;
            }
            and.b(appGlobalVariable.getResourceOnlinePathById(i5), (String) null, bzb.l(n10.d0(wa1Var.a(bl8Var, o11Var), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 93) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH) / 375.0f)), ic4Var, (r52) null, um5Var, 1572912, 1976);
            String strH = rja.H(um5Var, R.string.message_gift_notify_open);
            el8 el8VarD = gs7.d((ee3) um5Var.j(d84Var2), (float) ((((double) ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), zk3.d((ee3) um5Var.j(d84Var2), (float) ((((double) ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), bzb.m(n10.d0(wa1Var.a(bl8Var, o11Var), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSEROOT) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 5), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_EYEINNERCORNER) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), rs7.b(y42.h(new k52[]{new k52(n10.d(4294922040L)), new k52(n10.d(4294950992L))})), 4);
            if ((i6 & 112) != 32) {
                if ((i6 & 64) != 0) {
                    teamAirdropOpenDialog = this;
                    if (um5Var.h(teamAirdropOpenDialog)) {
                    }
                    if (((i6 & 14) ^ 6) > 4) {
                        dVar2 = dVar;
                        if (um5Var.h(dVar2)) {
                            z3 = true;
                        }
                        z4 = z2 | z3;
                        objO = um5Var.O();
                        obj = id2.a;
                        if (z4 || objO == obj) {
                            objO = new b(teamAirdropOpenDialog, dVar2, 1);
                            um5Var.k0(objO);
                        }
                        c6d.a(strH, bzb.q(ml2.m(el8VarD, false, (String) null, (Function0) objO, 15), 3), k52.c, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
                        n10.f(n10.e0(R.mipmap.ic_airdrop_open_hand, um5Var, 0), (String) null, wt6.f(um5Var, bzb.m(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 226) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 326) / 375.0f), 0.0f, 0.0f, 12), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 67) / 375.0f))), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
                        um5Var = um5Var;
                        um5Var.p(true);
                        if (((z0d) mw8VarA.getValue()).a) {
                            um5Var.a0(612182306);
                            objO2 = um5Var.O();
                            if (objO2 == obj) {
                                objO2 = new pyc(2);
                                um5Var.k0(objO2);
                            }
                            a10.h(6, 0, um5Var, (Function0) objO2);
                            um5Var.p(false);
                        } else {
                            um5Var.a0(612268796);
                            um5Var.p(false);
                        }
                        um5Var.p(true);
                    } else {
                        dVar2 = dVar;
                    }
                    if ((i6 & 6) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO = um5Var.O();
                    obj = id2.a;
                    if (z4) {
                        objO = new b(teamAirdropOpenDialog, dVar2, 1);
                        um5Var.k0(objO);
                    } else {
                        objO = new b(teamAirdropOpenDialog, dVar2, 1);
                        um5Var.k0(objO);
                    }
                    c6d.a(strH, bzb.q(ml2.m(el8VarD, false, (String) null, (Function0) objO, 15), 3), k52.c, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
                    n10.f(n10.e0(R.mipmap.ic_airdrop_open_hand, um5Var, 0), (String) null, wt6.f(um5Var, bzb.m(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 226) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 326) / 375.0f), 0.0f, 0.0f, 12), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 67) / 375.0f))), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
                    um5Var = um5Var;
                    um5Var.p(true);
                    if (((z0d) mw8VarA.getValue()).a) {
                        um5Var.a0(612182306);
                        objO2 = um5Var.O();
                        if (objO2 == obj) {
                            objO2 = new pyc(2);
                            um5Var.k0(objO2);
                        }
                        a10.h(6, 0, um5Var, (Function0) objO2);
                        um5Var.p(false);
                    } else {
                        um5Var.a0(612268796);
                        um5Var.p(false);
                    }
                    um5Var.p(true);
                } else {
                    teamAirdropOpenDialog = this;
                }
                z2 = false;
                if (((i6 & 14) ^ 6) > 4) {
                    dVar2 = dVar;
                    if (um5Var.h(dVar2)) {
                        z3 = true;
                    }
                    z4 = z2 | z3;
                    objO = um5Var.O();
                    obj = id2.a;
                    if (z4) {
                        objO = new b(teamAirdropOpenDialog, dVar2, 1);
                        um5Var.k0(objO);
                    } else {
                        objO = new b(teamAirdropOpenDialog, dVar2, 1);
                        um5Var.k0(objO);
                    }
                    c6d.a(strH, bzb.q(ml2.m(el8VarD, false, (String) null, (Function0) objO, 15), 3), k52.c, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
                    n10.f(n10.e0(R.mipmap.ic_airdrop_open_hand, um5Var, 0), (String) null, wt6.f(um5Var, bzb.m(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 226) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 326) / 375.0f), 0.0f, 0.0f, 12), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 67) / 375.0f))), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
                    um5Var = um5Var;
                    um5Var.p(true);
                    if (((z0d) mw8VarA.getValue()).a) {
                        um5Var.a0(612182306);
                        objO2 = um5Var.O();
                        if (objO2 == obj) {
                            objO2 = new pyc(2);
                            um5Var.k0(objO2);
                        }
                        a10.h(6, 0, um5Var, (Function0) objO2);
                        um5Var.p(false);
                    } else {
                        um5Var.a0(612268796);
                        um5Var.p(false);
                    }
                    um5Var.p(true);
                } else {
                    dVar2 = dVar;
                }
                if ((i6 & 6) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                objO = um5Var.O();
                obj = id2.a;
                if (z4) {
                    objO = new b(teamAirdropOpenDialog, dVar2, 1);
                    um5Var.k0(objO);
                } else {
                    objO = new b(teamAirdropOpenDialog, dVar2, 1);
                    um5Var.k0(objO);
                }
                c6d.a(strH, bzb.q(ml2.m(el8VarD, false, (String) null, (Function0) objO, 15), 3), k52.c, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
                n10.f(n10.e0(R.mipmap.ic_airdrop_open_hand, um5Var, 0), (String) null, wt6.f(um5Var, bzb.m(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 226) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 326) / 375.0f), 0.0f, 0.0f, 12), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 67) / 375.0f))), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
                um5Var = um5Var;
                um5Var.p(true);
                if (((z0d) mw8VarA.getValue()).a) {
                    um5Var.a0(612182306);
                    objO2 = um5Var.O();
                    if (objO2 == obj) {
                        objO2 = new pyc(2);
                        um5Var.k0(objO2);
                    }
                    a10.h(6, 0, um5Var, (Function0) objO2);
                    um5Var.p(false);
                } else {
                    um5Var.a0(612268796);
                    um5Var.p(false);
                }
                um5Var.p(true);
            } else {
                teamAirdropOpenDialog = this;
            }
            z2 = true;
            if (((i6 & 14) ^ 6) > 4) {
                dVar2 = dVar;
                if (um5Var.h(dVar2)) {
                    z3 = true;
                }
                z4 = z2 | z3;
                objO = um5Var.O();
                obj = id2.a;
                if (z4) {
                    objO = new b(teamAirdropOpenDialog, dVar2, 1);
                    um5Var.k0(objO);
                } else {
                    objO = new b(teamAirdropOpenDialog, dVar2, 1);
                    um5Var.k0(objO);
                }
                c6d.a(strH, bzb.q(ml2.m(el8VarD, false, (String) null, (Function0) objO, 15), 3), k52.c, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
                n10.f(n10.e0(R.mipmap.ic_airdrop_open_hand, um5Var, 0), (String) null, wt6.f(um5Var, bzb.m(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 226) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 326) / 375.0f), 0.0f, 0.0f, 12), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 67) / 375.0f))), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
                um5Var = um5Var;
                um5Var.p(true);
                if (((z0d) mw8VarA.getValue()).a) {
                    um5Var.a0(612182306);
                    objO2 = um5Var.O();
                    if (objO2 == obj) {
                        objO2 = new pyc(2);
                        um5Var.k0(objO2);
                    }
                    a10.h(6, 0, um5Var, (Function0) objO2);
                    um5Var.p(false);
                } else {
                    um5Var.a0(612268796);
                    um5Var.p(false);
                }
                um5Var.p(true);
            } else {
                dVar2 = dVar;
            }
            if ((i6 & 6) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3;
            objO = um5Var.O();
            obj = id2.a;
            if (z4) {
                objO = new b(teamAirdropOpenDialog, dVar2, 1);
                um5Var.k0(objO);
            } else {
                objO = new b(teamAirdropOpenDialog, dVar2, 1);
                um5Var.k0(objO);
            }
            c6d.a(strH, bzb.q(ml2.m(el8VarD, false, (String) null, (Function0) objO, 15), 3), k52.c, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
            n10.f(n10.e0(R.mipmap.ic_airdrop_open_hand, um5Var, 0), (String) null, wt6.f(um5Var, bzb.m(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 226) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 326) / 375.0f), 0.0f, 0.0f, 12), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 67) / 375.0f))), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            um5Var = um5Var;
            um5Var.p(true);
            if (((z0d) mw8VarA.getValue()).a) {
                um5Var.a0(612182306);
                objO2 = um5Var.O();
                if (objO2 == obj) {
                    objO2 = new pyc(2);
                    um5Var.k0(objO2);
                }
                a10.h(6, 0, um5Var, (Function0) objO2);
                um5Var.p(false);
            } else {
                um5Var.a0(612268796);
                um5Var.p(false);
            }
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new iw(this, dVar, i, 22);
        }
    }

    public final long Y6() {
        return ((Number) this.b.getValue()).longValue();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        setCancelable(true);
    }
}