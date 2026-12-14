package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.ui.family.dialog.TeamAirdropHelpDialog;
import defpackage.gs7;
import defpackage.w0d;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class TeamAirdropHelpDialog extends BaseComposeDialogFragment {
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(707143649);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 0;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            X6(um5Var, (i2 & 14) | 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new w0d(this, i, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0659  */
    public final void X6(kd2 kd2Var, int i) {
        final TeamAirdropHelpDialog teamAirdropHelpDialog;
        int i2;
        boolean z;
        Object obj;
        boolean z2;
        Object objO;
        Object obj2;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(423518933);
        int i3 = i | (um5Var.h(this) ? 4 : 2);
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            p68 p68VarC = ka1.c(kd6.g, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            bl8 bl8Var = bl8.a;
            el8 el8VarA = rja.A(um5Var, bl8Var);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z3 = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z3) {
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
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 315) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0(f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 360) / 375.0f));
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_airdrop_help_bg, um5Var, 0);
            ic4 ic4Var = km2.g;
            el8 el8VarB = d60.B(el8VarM, aVarE0, ic4Var, 0.0f, (m52) null, 54);
            p68 p68VarC2 = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarB);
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
            androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(R.mipmap.ic_room_lucky_bag_receive_close, um5Var, 0);
            el8 el8VarZ = n10.Z(bzb.l(n10.d0(wa1.a.a(bl8Var, kd6.e), 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 11), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 13) / 375.0f));
            int i4 = i3 & 14;
            boolean z4 = i4 == 4 || um5Var.h(this);
            Object objO2 = um5Var.O();
            rs7 rs7Var = id2.a;
            if (z4 || objO2 == rs7Var) {
                z = false;
                final boolean z5 = false ? 1 : 0;
                Function0 function0 = new Function0(this) { // from class: x0d
                    public final /* synthetic */ TeamAirdropHelpDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i5 = z5;
                        TeamAirdropHelpDialog teamAirdropHelpDialog2 = this.b;
                        switch (i5) {
                            case 0:
                                teamAirdropHelpDialog2.dismiss();
                                break;
                            default:
                                teamAirdropHelpDialog2.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(function0);
                obj = function0;
            } else {
                z = false;
                obj = objO2;
            }
            n10.f(aVarE1, (String) null, ml2.m(el8VarZ, z, (String) null, (Function0) obj, 15), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            ux4 ux4Var = bzb.c;
            m11 m11Var = kd6.p;
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, ux4Var);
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
            c6d.a(rja.H(um5Var, R.string.airdrop_help), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13), n10.d(4294765432L), (rk0) null, n43.B(um5Var, 20), (c95) null, g95.g, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
            el8 el8VarT0 = a10.T0(z8.d(1.0f, true, bzb.n(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 251) / 375.0f))), a10.O0(um5Var), true);
            k62 k62VarA2 = i62.a(s30Var, kd6.o, um5Var, 0);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarT0);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA2, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA4, q62Var4);
            String strH = rja.H(um5Var, R.string.airdrop_help1);
            int i5 = ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels;
            c6d.a(strH, n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0(0.0f), 0.0f, 0.0f, 13), n10.d(4287114815L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.airdrop_help2), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4287114815L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.airdrop_help3), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4287114815L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.airdrop_help4), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4287114815L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            c6d.a(rja.H(um5Var, R.string.airdrop_help5), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), n10.d(4287114815L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            um5Var.p(true);
            String strH2 = rja.H(um5Var, R.string.ok);
            el8 el8VarD = gs7.d((ee3) um5Var.j(d84Var2), (float) ((((double) ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), zk3.d((ee3) um5Var.j(d84Var2), (float) ((((double) ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), bzb.m(n10.d0(new y16(m11Var), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 5), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_EYEINNERCORNER) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), rs7.b(y42.h(new k52[]{new k52(n10.d(4294922040L)), new k52(n10.d(4294950992L))})), 4);
            if (i4 != 4) {
                teamAirdropHelpDialog = this;
                if (!um5Var.h(teamAirdropHelpDialog)) {
                    z2 = false;
                }
                objO = um5Var.O();
                if (z2 || objO == rs7Var) {
                    obj2 = objO;
                    final int i6 = 1;
                    Function0 function1 = new Function0(teamAirdropHelpDialog) { // from class: x0d
                        public final /* synthetic */ TeamAirdropHelpDialog b;

                        {
                            this.b = teamAirdropHelpDialog;
                        }

                        public final Object invoke() {
                            int i7 = i6;
                            TeamAirdropHelpDialog teamAirdropHelpDialog2 = this.b;
                            switch (i7) {
                                case 0:
                                    teamAirdropHelpDialog2.dismiss();
                                    break;
                                default:
                                    teamAirdropHelpDialog2.dismiss();
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    um5Var.k0(function1);
                    obj2 = function1;
                }
                obj2 = objO;
                c6d.a(strH2, bzb.q(ml2.m(el8VarD, false, (String) null, (Function0) obj2, 15), 3), k52.c, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
                um5Var = um5Var;
                i2 = 1;
                z8.x(um5Var, true, true, true);
            } else {
                teamAirdropHelpDialog = this;
            }
            z2 = true;
            objO = um5Var.O();
            if (z2) {
                obj2 = objO;
                final int i7 = 1;
                Function0 function2 = new Function0(teamAirdropHelpDialog) { // from class: x0d
                    public final /* synthetic */ TeamAirdropHelpDialog b;

                    {
                        this.b = teamAirdropHelpDialog;
                    }

                    public final Object invoke() {
                        int i8 = i7;
                        TeamAirdropHelpDialog teamAirdropHelpDialog2 = this.b;
                        switch (i8) {
                            case 0:
                                teamAirdropHelpDialog2.dismiss();
                                break;
                            default:
                                teamAirdropHelpDialog2.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(function2);
                obj2 = function2;
            } else {
                obj2 = objO;
                final int i8 = 1;
                Function0 function3 = new Function0(teamAirdropHelpDialog) { // from class: x0d
                    public final /* synthetic */ TeamAirdropHelpDialog b;

                    {
                        this.b = teamAirdropHelpDialog;
                    }

                    public final Object invoke() {
                        int i9 = i8;
                        TeamAirdropHelpDialog teamAirdropHelpDialog2 = this.b;
                        switch (i9) {
                            case 0:
                                teamAirdropHelpDialog2.dismiss();
                                break;
                            default:
                                teamAirdropHelpDialog2.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(function3);
                obj2 = function3;
            }
            obj2 = objO;
            c6d.a(strH2, bzb.q(ml2.m(el8VarD, false, (String) null, (Function0) obj2, 15), 3), k52.c, (rk0) null, n43.B(um5Var, 15), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 261096);
            um5Var = um5Var;
            i2 = 1;
            z8.x(um5Var, true, true, true);
        } else {
            teamAirdropHelpDialog = this;
            i2 = 1;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new w0d(teamAirdropHelpDialog, i, i2);
        }
    }
}