package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.runtime.j;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.family.FamilyAirdropGiftInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import com.wooya.mobile.ui.family.viewmodel.TeamAirdropViewModel;
import defpackage.a1d;
import defpackage.bs2;
import defpackage.ebc;
import defpackage.gs7;
import defpackage.n0d;
import defpackage.o0d;
import defpackage.pyc;
import defpackage.up;
import defpackage.vvb;
import io.agora.rtc2.internal.AudioRoutingController;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.h0;

public final class TeamAirdropDialog extends BaseComposeBottomSheetDialogFragment {
    public TeamAirdropDialog() {
        kotlin.a.b(new n0d(this, 0));
    }

    public static final a1d X6(mw8 mw8Var) {
        return (a1d) mw8Var.getValue();
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-208242943);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new n0d(this, i3);
                um5Var.k0(objO);
            }
            W6(null, (Function0) objO, um5Var, (i2 << 6) & 896);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x053b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x0540  */
    /* JADX WARN: Code duplicated, block: B:109:0x0613  */
    /* JADX WARN: Code duplicated, block: B:110:0x0617  */
    /* JADX WARN: Code duplicated, block: B:113:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:116:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:117:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:121:0x0729  */
    /* JADX WARN: Code duplicated, block: B:122:0x072d  */
    /* JADX WARN: Code duplicated, block: B:125:0x079a  */
    /* JADX WARN: Code duplicated, block: B:126:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:129:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:130:0x0849  */
    /* JADX WARN: Code duplicated, block: B:133:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:134:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:138:0x09de  */
    /* JADX WARN: Code duplicated, block: B:140:0x09e6 A[LOOP:1: B:136:0x09d8->B:140:0x09e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0b1e  */
    /* JADX WARN: Code duplicated, block: B:150:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:152:0x0b3f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0b43  */
    /* JADX WARN: Code duplicated, block: B:157:0x0b54 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x0b56  */
    /* JADX WARN: Code duplicated, block: B:162:0x0c73  */
    /* JADX WARN: Code duplicated, block: B:168:0x0c80  */
    /* JADX WARN: Code duplicated, block: B:171:0x0c8c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0c8e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0c96 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x0c9c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0cf0  */
    /* JADX WARN: Code duplicated, block: B:183:0x0cfc  */
    /* JADX WARN: Code duplicated, block: B:185:0x0d10  */
    /* JADX WARN: Code duplicated, block: B:198:0x09f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0230 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0236  */
    /* JADX WARN: Code duplicated, block: B:73:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:79:0x0308  */
    /* JADX WARN: Code duplicated, block: B:82:0x030f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x0311  */
    /* JADX WARN: Code duplicated, block: B:86:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:87:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:90:0x0500  */
    /* JADX WARN: Code duplicated, block: B:91:0x0504  */
    /* JADX WARN: Code duplicated, block: B:95:0x051d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0525  */
    /* JADX WARN: Code duplicated, block: B:99:0x0529  */
    public final void W6(TeamAirdropViewModel teamAirdropViewModel, Function0 function0, kd2 kd2Var, int i) {
        TeamAirdropViewModel teamAirdropViewModel2;
        TeamAirdropViewModel teamAirdropViewModel3;
        int i2;
        TeamAirdropDialog teamAirdropDialog;
        boolean z;
        Object objO;
        Object obj;
        boolean z2;
        Object objO2;
        final int i3;
        kw3 kw3Var;
        int i4;
        Object obj2;
        d84 d84Var;
        d84 d84Var2;
        boolean zH;
        Object objO3;
        Object obj3;
        int i5;
        TeamAirdropViewModel teamAirdropViewModel4;
        ze6 ze6VarP;
        float fFloatValue;
        el8 el8Var;
        int i6;
        int i7;
        final int i8;
        Object obj4;
        final TeamAirdropViewModel teamAirdropViewModel5;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objO4;
        Object objO5;
        boolean z6;
        final TeamAirdropViewModel teamAirdropViewModel6;
        boolean zH2;
        Object objO6;
        int i9;
        boolean z7;
        final TeamAirdropViewModel teamAirdropViewModel7;
        boolean zH3;
        Object objO7;
        final Function0 function1 = function0;
        n11 n11Var = kd6.l;
        t30 t30Var = y00.a;
        m11 m11Var = kd6.p;
        q62 q62Var = e08.g;
        q62 q62Var2 = e08.j;
        q62 q62Var3 = e08.h;
        q62 q62Var4 = e08.i;
        n11 n11Var2 = kd6.m;
        kd2 kd2Var2 = (um5) kd2Var;
        kd2Var2.c0(-529913248);
        int i10 = (i & 6) == 0 ? i | 2 : i;
        if ((i & 48) == 0) {
            i10 |= kd2Var2.h(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i10 |= (i & AudioRoutingController.DEVICE_OUT_BLUETOOTH_A2DP_SPEAKER) == 0 ? kd2Var2.f(this) : kd2Var2.h(this) ? 256 : 128;
        }
        if (kd2Var2.R(i10 & 1, (i10 & 147) != 146)) {
            kd2Var2.W();
            if ((i & 1) == 0 || kd2Var2.A()) {
                qde qdeVarA = or7.a(kd2Var2);
                if (qdeVarA == null) {
                    l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    int i11 = i10;
                    teamAirdropViewModel3 = (TeamAirdropViewModel) dl6.W(dka.a(TeamAirdropViewModel.class), qdeVarA, (lde) null, lff.u(qdeVarA), kd2Var2);
                    i2 = i11 & (-15);
                }
            } else {
                kd2Var2.U();
                i2 = i10 & (-15);
                teamAirdropViewModel3 = teamAirdropViewModel;
            }
            kd2Var2.q();
            mw8 mw8VarA = j.a(teamAirdropViewModel3.c, kd2Var2);
            Object objO8 = kd2Var2.O();
            Object obj5 = id2.a;
            if (objO8 == obj5) {
                objO8 = y00.s(CoroutineThread.INSTANCE.getViewDispatcher(), kd2Var2);
                kd2Var2.k0(objO8);
            }
            np2 np2Var = (np2) objO8;
            el8 el8Var2 = bl8.a;
            el8 el8VarF = bzb.f(el8Var2);
            d84 d84Var3 = fp.b;
            TeamAirdropViewModel teamAirdropViewModel8 = teamAirdropViewModel3;
            float f = (((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 566) / 375.0f;
            d84 d84Var4 = te2.h;
            el8 el8VarG = bzb.g(el8VarF, ((ee3) kd2Var2.j(d84Var4)).n0(f));
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY = kd2Var2.y();
            el8 el8VarA = rja.A(kd2Var2, el8VarG);
            int i12 = i2;
            boolean zB = gs7.B(uc2.r0, kd2Var2);
            kw3 kw3Var2 = d67.T;
            if (zB) {
                kd2Var2.k(kw3Var2);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, p68VarC, q62Var4);
            ep.P(kd2Var2, oq9VarY, q62Var3);
            z8.v(iHashCode, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA, q62Var);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_airdrop_bg, kd2Var2, 0);
            el8 el8VarD = bzb.d(el8Var2);
            ic4 ic4Var = km2.g;
            n10.f(aVarE0, (String) null, el8VarD, (wl) null, ic4Var, 0.0f, (m52) null, kd2Var2, 25016, 104);
            el8 el8VarF2 = bzb.f(el8Var2);
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, kd2Var2, 48);
            int iHashCode2 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY2 = kd2Var2.y();
            el8 el8VarA2 = rja.A(kd2Var2, el8VarF2);
            kd2Var2.e0();
            if (kd2Var2.C()) {
                kd2Var2.k(kw3Var2);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, k62VarA, q62Var4);
            ep.P(kd2Var2, oq9VarY2, q62Var3);
            z8.v(iHashCode2, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA2, q62Var);
            el8 el8VarF3 = bzb.f(el8Var2);
            o4b o4bVarA = n4b.a(t30Var, n11Var2, kd2Var2, 48);
            int iHashCode3 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY3 = kd2Var2.y();
            el8 el8VarA3 = rja.A(kd2Var2, el8VarF3);
            kd2Var2.e0();
            if (kd2Var2.C()) {
                kd2Var2.k(kw3Var2);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, o4bVarA, q62Var4);
            ep.P(kd2Var2, oq9VarY3, q62Var3);
            z8.v(iHashCode3, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA3, q62Var);
            androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(R.mipmap.ic_family_card_help, kd2Var2, 0);
            el8 el8VarZ = n10.Z(bzb.l(el8Var2, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 56) / 375.0f)), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f));
            int i13 = i12 & 896;
            if (i13 != 256) {
                if ((i12 & AudioRoutingController.DEVICE_OUT_BLUETOOTH_A2DP_SPEAKER) != 0) {
                    teamAirdropDialog = this;
                    if (kd2Var2.h(teamAirdropDialog)) {
                    }
                    objO = kd2Var2.O();
                    obj = obj5;
                    if (z || objO == obj) {
                        objO = new n0d(teamAirdropDialog, 2);
                        kd2Var2.k0(objO);
                    }
                    n10.f(aVarE1, (String) null, ml2.m(el8VarZ, false, (String) null, (Function0) objO, 15), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var2, 24632, 104);
                    kd2Var2 = kd2Var2;
                    c6d.a(rja.H(kd2Var2, R.string.airdrop_send), new x77(1.0f, true), k52.c, (rk0) null, n43.B(kd2Var2, 20), (c95) null, g95.g, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 1573248, 0, 261032);
                    androidx.compose.ui.graphics.painter.a aVarE2 = n10.e0(R.mipmap.ic_room_lucky_bag_receive_close, kd2Var2, 0);
                    el8 el8VarZ2 = n10.Z(bzb.l(el8Var2, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 56) / 375.0f)), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f));
                    if (i13 != 256 || ((i12 & AudioRoutingController.DEVICE_OUT_BLUETOOTH_A2DP_SPEAKER) != 0 && kd2Var2.h(teamAirdropDialog))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO2 = kd2Var2.O();
                    if (z2 || objO2 == obj) {
                        objO2 = new n0d(teamAirdropDialog, 3);
                        kd2Var2.k0(objO2);
                    }
                    n10.f(aVarE2, (String) null, ml2.m(el8VarZ2, false, (String) null, (Function0) objO2, 15), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var2, 24632, 104);
                    kd2Var2.r();
                    el8 el8VarD2 = t52.d((ee3) kd2Var2.j(d84Var4), (((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.m(el8Var2, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 359) / 375.0f), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 490) / 375.0f)), n10.d(3875536895L));
                    k62 k62VarA2 = i62.a(s30Var, kd6.o, kd2Var2, 0);
                    int iHashCode4 = Long.hashCode(t23.p(kd2Var2));
                    oq9 oq9VarY4 = kd2Var2.y();
                    el8 el8VarA4 = rja.A(kd2Var2, el8VarD2);
                    kd2Var2.e0();
                    if (kd2Var2.C()) {
                        kd2Var2.k(kw3Var2);
                    } else {
                        kd2Var2.n0();
                    }
                    ep.P(kd2Var2, k62VarA2, q62Var4);
                    ep.P(kd2Var2, oq9VarY4, q62Var3);
                    z8.v(iHashCode4, kd2Var2, q62Var2, kd2Var2);
                    ep.P(kd2Var2, el8VarA4, q62Var);
                    c6d.a(rja.H(kd2Var2, R.string.airdrop_type), n10.d0(bzb.f(el8Var2), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 0.0f, 12), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                    el8 el8VarD0 = n10.d0(bzb.f(el8Var2), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 12);
                    o4b o4bVarA2 = n4b.a(new v30(((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), new kn(25)), n11Var, kd2Var2, 0);
                    int iHashCode5 = Long.hashCode(t23.p(kd2Var2));
                    oq9 oq9VarY5 = kd2Var2.y();
                    el8 el8VarA5 = rja.A(kd2Var2, el8VarD0);
                    kd2Var2.e0();
                    if (kd2Var2.C()) {
                        kd2Var2.k(kw3Var2);
                    } else {
                        kd2Var2.n0();
                    }
                    ep.P(kd2Var2, o4bVarA2, q62Var4);
                    ep.P(kd2Var2, oq9VarY5, q62Var3);
                    z8.v(iHashCode5, kd2Var2, q62Var2, kd2Var2);
                    ep.P(kd2Var2, el8VarA5, q62Var);
                    kd2Var2.a0(1544024126);
                    i3 = 0;
                    while (i3 < 3) {
                        if (i3 == X6(mw8VarA).a) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        teamAirdropViewModel7 = teamAirdropViewModel8;
                        zH3 = kd2Var2.h(teamAirdropViewModel7) | kd2Var2.d(i3);
                        objO7 = kd2Var2.O();
                        if (zH3 || objO7 == obj) {
                            final int i14 = 0;
                            objO7 = new Function0() { // from class: p0d
                                public final Object invoke() {
                                    int i15 = i14;
                                    TeamAirdropViewModel teamAirdropViewModel9 = teamAirdropViewModel7;
                                    switch (i15) {
                                        case 0:
                                            teamAirdropViewModel9.b(i3);
                                            break;
                                        default:
                                            h0 h0Var = teamAirdropViewModel9.b;
                                            h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i3, null, false, false, 29));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            kd2Var2.k0(objO7);
                        }
                        a7(i3, z7, (Function0) objO7, kd2Var2, (i12 << 3) & 7168);
                        i3++;
                        kw3Var2 = kw3Var2;
                        teamAirdropViewModel8 = teamAirdropViewModel7;
                        i13 = i13;
                        obj = obj;
                    }
                    kw3Var = kw3Var2;
                    i4 = i13;
                    obj2 = obj;
                    TeamAirdropViewModel teamAirdropViewModel9 = teamAirdropViewModel8;
                    kd2Var2.s();
                    kd2Var2.r();
                    el8 el8VarF4 = bzb.f(el8Var2);
                    d84Var = fp.b;
                    float f2 = (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f;
                    d84Var2 = te2.h;
                    el8 el8VarD1 = n10.d0(el8VarF4, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0(f2), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 8);
                    o4b o4bVarA3 = n4b.a(t30Var, n11Var2, kd2Var2, 48);
                    int iHashCode6 = Long.hashCode(t23.p(kd2Var2));
                    oq9 oq9VarY6 = kd2Var2.y();
                    el8 el8VarA6 = rja.A(kd2Var2, el8VarD1);
                    if (gs7.B(uc2.r0, kd2Var2)) {
                        kd2Var2.k(kw3Var);
                    } else {
                        kd2Var2.n0();
                    }
                    ep.P(kd2Var2, o4bVarA3, q62Var4);
                    ep.P(kd2Var2, oq9VarY6, q62Var3);
                    z8.v(iHashCode6, kd2Var2, q62Var2, kd2Var2);
                    ep.P(kd2Var2, el8VarA6, q62Var);
                    c6d.a(rja.H(kd2Var2, R.string.airdrop_content), new x77(1.0f, true), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                    el8 el8VarE = od6.e(n10.b0(t52.d((ee3) kd2Var2.j(d84Var2), (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.g(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f)), n10.b(871744637)), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 2), (rid) null, 3);
                    zH = kd2Var2.h(np2Var) | kd2Var2.h(teamAirdropViewModel9);
                    objO3 = kd2Var2.O();
                    if (zH) {
                        obj3 = obj2;
                    } else {
                        obj3 = obj2;
                        if (objO3 != obj3) {
                            i5 = 0;
                        }
                        el8 el8VarH0 = wt6.h0(el8VarE, (Function0) objO3, kd2Var2, i5);
                        o4b o4bVarA4 = n4b.a(t30Var, n11Var2, kd2Var2, 48);
                        int iHashCode7 = Long.hashCode(t23.p(kd2Var2));
                        oq9 oq9VarY7 = kd2Var2.y();
                        el8 el8VarA7 = rja.A(kd2Var2, el8VarH0);
                        kd2Var2.e0();
                        if (kd2Var2.C()) {
                            kd2Var2.k(kw3Var);
                        } else {
                            kd2Var2.n0();
                        }
                        ep.P(kd2Var2, o4bVarA4, q62Var4);
                        ep.P(kd2Var2, oq9VarY7, q62Var3);
                        z8.v(iHashCode7, kd2Var2, q62Var2, kd2Var2);
                        ep.P(kd2Var2, el8VarA7, q62Var);
                        teamAirdropViewModel4 = teamAirdropViewModel9;
                        ze6VarP = a10.p(a10.M0("refresh animation", kd2Var2, 0), 0.0f, 360.0f, wr0.x(wr0.V(1000, 0, nb4.d, 2), RepeatMode.Restart, 0L, 4), "rotation", kd2Var2, 29112, 0);
                        androidx.compose.ui.graphics.painter.a aVarE3 = n10.e0(R.mipmap.ic_mini_refresh, kd2Var2, 0);
                        el8 el8VarL = bzb.l(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f));
                        if (X6(mw8VarA).d) {
                            fFloatValue = ((Number) ze6VarP.d.getValue()).floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        n10.f(aVarE3, (String) null, l06.L(el8VarL, fFloatValue), (wl) null, ic4Var, 0.0f, new c51(n10.d(4294429061L), 5), kd2Var2, 1597496, 40);
                        if (X6(mw8VarA).d) {
                            el8Var = el8Var2;
                            i6 = 12;
                            kd2Var2.a0(41959249);
                            kd2Var2.s();
                        } else {
                            kd2Var2.a0(41572958);
                            String strH = rja.H(kd2Var2, R.string.airdrop_content_refresh);
                            el8 el8VarD3 = n10.d0(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                            el8Var = el8Var2;
                            i6 = 12;
                            c6d.a(strH, el8VarD3, n10.d(4294429061L), (rk0) null, n43.B(kd2Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                            kd2Var2.s();
                        }
                        kd2Var2.r();
                        kd2Var2.r();
                        el8 el8VarD4 = n10.d0(gs7.d((ee3) kd2Var2.j(d84Var2), (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.m(n10.d0(el8Var, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * i6) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 12), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 335) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 110) / 375.0f)), rs7.l(y42.h(new k52[]{k52.a(n10.d(4294632842L)), k52.a(n10.d(4294967295L))})), 4), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 8);
                        o4b o4bVarA5 = n4b.a(y00.f, n11Var, kd2Var2, 6);
                        int iHashCode8 = Long.hashCode(t23.p(kd2Var2));
                        oq9 oq9VarY8 = kd2Var2.y();
                        el8 el8VarA8 = rja.A(kd2Var2, el8VarD4);
                        kd2Var2.e0();
                        if (kd2Var2.C()) {
                            kd2Var2.k(kw3Var);
                        } else {
                            kd2Var2.n0();
                        }
                        ep.P(kd2Var2, o4bVarA5, q62Var4);
                        ep.P(kd2Var2, oq9VarY8, q62Var3);
                        z8.v(iHashCode8, kd2Var2, q62Var2, kd2Var2);
                        ep.P(kd2Var2, el8VarA8, q62Var);
                        kd2Var2.a0(964368464);
                        i7 = 0;
                        for (Object obj6 : X6(mw8VarA).c) {
                            i9 = i7 + 1;
                            if (i7 >= 0) {
                                y42.n();
                                throw null;
                            }
                            Y6(i7, (FamilyAirdropGiftInfo) obj6, kd2Var2, i4);
                            i7 = i9;
                        }
                        kd2Var2.s();
                        kd2Var2.r();
                        String strH2 = rja.H(kd2Var2, R.string.airdrop_join_filter);
                        el8 el8VarF5 = bzb.f(el8Var);
                        d84 d84Var5 = fp.b;
                        float f3 = (((Context) kd2Var2.j(d84Var5)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f;
                        d84 d84Var6 = te2.h;
                        c6d.a(strH2, n10.d0(el8VarF5, ((ee3) kd2Var2.j(d84Var6)).n0((((Context) kd2Var2.j(d84Var5)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var6)).n0(f3), 0.0f, 0.0f, 12), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                        el8 el8VarD5 = n10.d0(bzb.f(el8Var), ((ee3) kd2Var2.j(d84Var6)).n0((((Context) kd2Var2.j(d84Var5)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) kd2Var2.j(d84Var6)).n0((((Context) kd2Var2.j(d84Var5)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 12);
                        o4b o4bVarA6 = n4b.a(new v30(((ee3) kd2Var2.j(d84Var6)).n0((((Context) kd2Var2.j(d84Var5)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), new kn(25)), n11Var2, kd2Var2, 48);
                        int iHashCode9 = Long.hashCode(t23.p(kd2Var2));
                        oq9 oq9VarY9 = kd2Var2.y();
                        el8 el8VarA9 = rja.A(kd2Var2, el8VarD5);
                        if (gs7.B(uc2.r0, kd2Var2)) {
                            kd2Var2.k(kw3Var);
                        } else {
                            kd2Var2.n0();
                        }
                        ep.P(kd2Var2, o4bVarA6, q62Var4);
                        ep.P(kd2Var2, oq9VarY9, q62Var3);
                        z8.v(iHashCode9, kd2Var2, q62Var2, kd2Var2);
                        ep.P(kd2Var2, el8VarA9, q62Var);
                        kd2Var2.a0(-1170042700);
                        i8 = 0;
                        while (i8 < 3) {
                            if (i8 == X6(mw8VarA).b) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            teamAirdropViewModel6 = teamAirdropViewModel4;
                            zH2 = kd2Var2.h(teamAirdropViewModel6) | kd2Var2.d(i8);
                            objO6 = kd2Var2.O();
                            if (zH2 || objO6 == obj3) {
                                final int i15 = 1;
                                objO6 = new Function0() { // from class: p0d
                                    public final Object invoke() {
                                        int i16 = i15;
                                        TeamAirdropViewModel teamAirdropViewModel10 = teamAirdropViewModel6;
                                        switch (i16) {
                                            case 0:
                                                teamAirdropViewModel10.b(i8);
                                                break;
                                            default:
                                                h0 h0Var = teamAirdropViewModel10.b;
                                                h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                kd2Var2.k0(objO6);
                            }
                            Z6(i8, z6, (Function0) objO6, kd2Var2, (i12 << 3) & 7168);
                            i8++;
                            obj3 = obj3;
                            teamAirdropViewModel4 = teamAirdropViewModel6;
                        }
                        obj4 = obj3;
                        teamAirdropViewModel5 = teamAirdropViewModel4;
                        kd2Var2.s();
                        kd2Var2.r();
                        String strH3 = rja.H(kd2Var2, R.string.send);
                        y16 y16Var = new y16(m11Var);
                        d84 d84Var7 = fp.b;
                        float f4 = (((Context) kd2Var2.j(d84Var7)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f;
                        d84 d84Var8 = te2.h;
                        el8 el8VarD6 = gs7.d((ee3) kd2Var2.j(d84Var8), (float) ((((double) ((Context) kd2Var2.j(d84Var7)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), zk3.d((ee3) kd2Var2.j(d84Var8), (float) ((((double) ((Context) kd2Var2.j(d84Var7)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), bzb.m(n10.d0(y16Var, 0.0f, ((ee3) kd2Var2.j(d84Var8)).n0(f4), 0.0f, 0.0f, 13), ((ee3) kd2Var2.j(d84Var8)).n0((((Context) kd2Var2.j(d84Var7)).getResources().getDisplayMetrics().widthPixels * 323) / 375.0f), ((ee3) kd2Var2.j(d84Var8)).n0((((Context) kd2Var2.j(d84Var7)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), rs7.b(y42.h(new k52[]{k52.a(n10.d(4294922040L)), k52.a(n10.d(4294950992L))})), 4);
                        if (i4 != 256 || ((i12 & AudioRoutingController.DEVICE_OUT_BLUETOOTH_A2DP_SPEAKER) != 0 && kd2Var2.h(this))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean zH4 = kd2Var2.h(teamAirdropViewModel5) | z3;
                        if ((i12 & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = zH4 | z4;
                        objO4 = kd2Var2.O();
                        if (!z5 || objO4 == obj4) {
                            function1 = function0;
                            objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                                public final Object invoke() {
                                    TeamAirdropDialog teamAirdropDialog2 = this.a;
                                    CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                                    return Unit.a;
                                }
                            };
                            kd2Var2.k0(objO4);
                        } else {
                            function1 = function0;
                        }
                        c6d.a(strH3, bzb.q(ml2.m(el8VarD6, false, (String) null, (Function0) objO4, 15), 3), k52.c, (rk0) null, n43.B(kd2Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 261096);
                        kd2Var2.r();
                        kd2Var2.r();
                        if (X6(mw8VarA).e) {
                            kd2Var2.a0(2133626882);
                            objO5 = kd2Var2.O();
                            if (objO5 == obj4) {
                                objO5 = new pyc(1);
                                kd2Var2.k0(objO5);
                            }
                            a10.h(6, 0, kd2Var2, (Function0) objO5);
                            kd2Var2.s();
                        } else {
                            kd2Var2.a0(2133713372);
                            kd2Var2.s();
                        }
                        kd2Var2.r();
                        teamAirdropViewModel2 = teamAirdropViewModel5;
                    }
                    i5 = 0;
                    objO3 = new b(np2Var, teamAirdropViewModel9, i5);
                    kd2Var2.k0(objO3);
                    el8 el8VarH1 = wt6.h0(el8VarE, (Function0) objO3, kd2Var2, i5);
                    o4b o4bVarA7 = n4b.a(t30Var, n11Var2, kd2Var2, 48);
                    int iHashCode10 = Long.hashCode(t23.p(kd2Var2));
                    oq9 oq9VarY10 = kd2Var2.y();
                    el8 el8VarA10 = rja.A(kd2Var2, el8VarH1);
                    kd2Var2.e0();
                    if (kd2Var2.C()) {
                        kd2Var2.k(kw3Var);
                    } else {
                        kd2Var2.n0();
                    }
                    ep.P(kd2Var2, o4bVarA7, q62Var4);
                    ep.P(kd2Var2, oq9VarY10, q62Var3);
                    z8.v(iHashCode10, kd2Var2, q62Var2, kd2Var2);
                    ep.P(kd2Var2, el8VarA10, q62Var);
                    teamAirdropViewModel4 = teamAirdropViewModel9;
                    ze6VarP = a10.p(a10.M0("refresh animation", kd2Var2, 0), 0.0f, 360.0f, wr0.x(wr0.V(1000, 0, nb4.d, 2), RepeatMode.Restart, 0L, 4), "rotation", kd2Var2, 29112, 0);
                    androidx.compose.ui.graphics.painter.a aVarE4 = n10.e0(R.mipmap.ic_mini_refresh, kd2Var2, 0);
                    el8 el8VarL2 = bzb.l(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f));
                    if (X6(mw8VarA).d) {
                        fFloatValue = ((Number) ze6VarP.d.getValue()).floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    n10.f(aVarE4, (String) null, l06.L(el8VarL2, fFloatValue), (wl) null, ic4Var, 0.0f, new c51(n10.d(4294429061L), 5), kd2Var2, 1597496, 40);
                    if (X6(mw8VarA).d) {
                        kd2Var2.a0(41572958);
                        String strH4 = rja.H(kd2Var2, R.string.airdrop_content_refresh);
                        el8 el8VarD7 = n10.d0(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                        el8Var = el8Var2;
                        i6 = 12;
                        c6d.a(strH4, el8VarD7, n10.d(4294429061L), (rk0) null, n43.B(kd2Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                        kd2Var2.s();
                    } else {
                        el8Var = el8Var2;
                        i6 = 12;
                        kd2Var2.a0(41959249);
                        kd2Var2.s();
                    }
                    kd2Var2.r();
                    kd2Var2.r();
                    el8 el8VarD8 = n10.d0(gs7.d((ee3) kd2Var2.j(d84Var2), (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.m(n10.d0(el8Var, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * i6) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 12), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 335) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 110) / 375.0f)), rs7.l(y42.h(new k52[]{k52.a(n10.d(4294632842L)), k52.a(n10.d(4294967295L))})), 4), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 8);
                    o4b o4bVarA8 = n4b.a(y00.f, n11Var, kd2Var2, 6);
                    int iHashCode11 = Long.hashCode(t23.p(kd2Var2));
                    oq9 oq9VarY11 = kd2Var2.y();
                    el8 el8VarA11 = rja.A(kd2Var2, el8VarD8);
                    kd2Var2.e0();
                    if (kd2Var2.C()) {
                        kd2Var2.k(kw3Var);
                    } else {
                        kd2Var2.n0();
                    }
                    ep.P(kd2Var2, o4bVarA8, q62Var4);
                    ep.P(kd2Var2, oq9VarY11, q62Var3);
                    z8.v(iHashCode11, kd2Var2, q62Var2, kd2Var2);
                    ep.P(kd2Var2, el8VarA11, q62Var);
                    kd2Var2.a0(964368464);
                    i7 = 0;
                    while (r0.hasNext()) {
                        i9 = i7 + 1;
                        if (i7 >= 0) {
                            y42.n();
                            throw null;
                        }
                        Y6(i7, (FamilyAirdropGiftInfo) obj6, kd2Var2, i4);
                        i7 = i9;
                    }
                    kd2Var2.s();
                    kd2Var2.r();
                    String strH5 = rja.H(kd2Var2, R.string.airdrop_join_filter);
                    el8 el8VarF6 = bzb.f(el8Var);
                    d84 d84Var9 = fp.b;
                    float f5 = (((Context) kd2Var2.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f;
                    d84 d84Var10 = te2.h;
                    c6d.a(strH5, n10.d0(el8VarF6, ((ee3) kd2Var2.j(d84Var10)).n0((((Context) kd2Var2.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var10)).n0(f5), 0.0f, 0.0f, 12), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                    el8 el8VarD9 = n10.d0(bzb.f(el8Var), ((ee3) kd2Var2.j(d84Var10)).n0((((Context) kd2Var2.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) kd2Var2.j(d84Var10)).n0((((Context) kd2Var2.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 12);
                    o4b o4bVarA9 = n4b.a(new v30(((ee3) kd2Var2.j(d84Var10)).n0((((Context) kd2Var2.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), new kn(25)), n11Var2, kd2Var2, 48);
                    int iHashCode12 = Long.hashCode(t23.p(kd2Var2));
                    oq9 oq9VarY12 = kd2Var2.y();
                    el8 el8VarA12 = rja.A(kd2Var2, el8VarD9);
                    if (gs7.B(uc2.r0, kd2Var2)) {
                        kd2Var2.k(kw3Var);
                    } else {
                        kd2Var2.n0();
                    }
                    ep.P(kd2Var2, o4bVarA9, q62Var4);
                    ep.P(kd2Var2, oq9VarY12, q62Var3);
                    z8.v(iHashCode12, kd2Var2, q62Var2, kd2Var2);
                    ep.P(kd2Var2, el8VarA12, q62Var);
                    kd2Var2.a0(-1170042700);
                    i8 = 0;
                    while (i8 < 3) {
                        if (i8 == X6(mw8VarA).b) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        teamAirdropViewModel6 = teamAirdropViewModel4;
                        zH2 = kd2Var2.h(teamAirdropViewModel6) | kd2Var2.d(i8);
                        objO6 = kd2Var2.O();
                        if (zH2) {
                            final int i16 = 1;
                            objO6 = new Function0() { // from class: p0d
                                public final Object invoke() {
                                    int i17 = i16;
                                    TeamAirdropViewModel teamAirdropViewModel10 = teamAirdropViewModel6;
                                    switch (i17) {
                                        case 0:
                                            teamAirdropViewModel10.b(i8);
                                            break;
                                        default:
                                            h0 h0Var = teamAirdropViewModel10.b;
                                            h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            kd2Var2.k0(objO6);
                        } else {
                            final int i17 = 1;
                            objO6 = new Function0() { // from class: p0d
                                public final Object invoke() {
                                    int i18 = i17;
                                    TeamAirdropViewModel teamAirdropViewModel10 = teamAirdropViewModel6;
                                    switch (i18) {
                                        case 0:
                                            teamAirdropViewModel10.b(i8);
                                            break;
                                        default:
                                            h0 h0Var = teamAirdropViewModel10.b;
                                            h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            kd2Var2.k0(objO6);
                        }
                        Z6(i8, z6, (Function0) objO6, kd2Var2, (i12 << 3) & 7168);
                        i8++;
                        obj3 = obj3;
                        teamAirdropViewModel4 = teamAirdropViewModel6;
                    }
                    obj4 = obj3;
                    teamAirdropViewModel5 = teamAirdropViewModel4;
                    kd2Var2.s();
                    kd2Var2.r();
                    String strH6 = rja.H(kd2Var2, R.string.send);
                    y16 y16Var2 = new y16(m11Var);
                    d84 d84Var11 = fp.b;
                    float f6 = (((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f;
                    d84 d84Var12 = te2.h;
                    el8 el8VarD10 = gs7.d((ee3) kd2Var2.j(d84Var12), (float) ((((double) ((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), zk3.d((ee3) kd2Var2.j(d84Var12), (float) ((((double) ((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), bzb.m(n10.d0(y16Var2, 0.0f, ((ee3) kd2Var2.j(d84Var12)).n0(f6), 0.0f, 0.0f, 13), ((ee3) kd2Var2.j(d84Var12)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 323) / 375.0f), ((ee3) kd2Var2.j(d84Var12)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), rs7.b(y42.h(new k52[]{k52.a(n10.d(4294922040L)), k52.a(n10.d(4294950992L))})), 4);
                    if (i4 != 256) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    boolean zH5 = kd2Var2.h(teamAirdropViewModel5) | z3;
                    if ((i12 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = zH5 | z4;
                    objO4 = kd2Var2.O();
                    if (z5) {
                        function1 = function0;
                        objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                            public final Object invoke() {
                                TeamAirdropDialog teamAirdropDialog2 = this.a;
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                                return Unit.a;
                            }
                        };
                        kd2Var2.k0(objO4);
                    } else {
                        function1 = function0;
                        objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                            public final Object invoke() {
                                TeamAirdropDialog teamAirdropDialog2 = this.a;
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                                return Unit.a;
                            }
                        };
                        kd2Var2.k0(objO4);
                    }
                    c6d.a(strH6, bzb.q(ml2.m(el8VarD10, false, (String) null, (Function0) objO4, 15), 3), k52.c, (rk0) null, n43.B(kd2Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 261096);
                    kd2Var2.r();
                    kd2Var2.r();
                    if (X6(mw8VarA).e) {
                        kd2Var2.a0(2133626882);
                        objO5 = kd2Var2.O();
                        if (objO5 == obj4) {
                            objO5 = new pyc(1);
                            kd2Var2.k0(objO5);
                        }
                        a10.h(6, 0, kd2Var2, (Function0) objO5);
                        kd2Var2.s();
                    } else {
                        kd2Var2.a0(2133713372);
                        kd2Var2.s();
                    }
                    kd2Var2.r();
                    teamAirdropViewModel2 = teamAirdropViewModel5;
                } else {
                    teamAirdropDialog = this;
                }
                z = false;
                objO = kd2Var2.O();
                obj = obj5;
                if (z) {
                    objO = new n0d(teamAirdropDialog, 2);
                    kd2Var2.k0(objO);
                } else {
                    objO = new n0d(teamAirdropDialog, 2);
                    kd2Var2.k0(objO);
                }
                n10.f(aVarE1, (String) null, ml2.m(el8VarZ, false, (String) null, (Function0) objO, 15), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var2, 24632, 104);
                kd2Var2 = kd2Var2;
                c6d.a(rja.H(kd2Var2, R.string.airdrop_send), new x77(1.0f, true), k52.c, (rk0) null, n43.B(kd2Var2, 20), (c95) null, g95.g, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 1573248, 0, 261032);
                androidx.compose.ui.graphics.painter.a aVarE5 = n10.e0(R.mipmap.ic_room_lucky_bag_receive_close, kd2Var2, 0);
                el8 el8VarZ3 = n10.Z(bzb.l(el8Var2, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 56) / 375.0f)), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f));
                if (i13 != 256) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                objO2 = kd2Var2.O();
                if (z2) {
                    objO2 = new n0d(teamAirdropDialog, 3);
                    kd2Var2.k0(objO2);
                } else {
                    objO2 = new n0d(teamAirdropDialog, 3);
                    kd2Var2.k0(objO2);
                }
                n10.f(aVarE5, (String) null, ml2.m(el8VarZ3, false, (String) null, (Function0) objO2, 15), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var2, 24632, 104);
                kd2Var2.r();
                el8 el8VarD11 = t52.d((ee3) kd2Var2.j(d84Var4), (((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.m(el8Var2, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 359) / 375.0f), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 490) / 375.0f)), n10.d(3875536895L));
                k62 k62VarA3 = i62.a(s30Var, kd6.o, kd2Var2, 0);
                int iHashCode13 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY13 = kd2Var2.y();
                el8 el8VarA13 = rja.A(kd2Var2, el8VarD11);
                kd2Var2.e0();
                if (kd2Var2.C()) {
                    kd2Var2.k(kw3Var2);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, k62VarA3, q62Var4);
                ep.P(kd2Var2, oq9VarY13, q62Var3);
                z8.v(iHashCode13, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA13, q62Var);
                c6d.a(rja.H(kd2Var2, R.string.airdrop_type), n10.d0(bzb.f(el8Var2), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 0.0f, 12), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                el8 el8VarD12 = n10.d0(bzb.f(el8Var2), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 12);
                o4b o4bVarA10 = n4b.a(new v30(((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), new kn(25)), n11Var, kd2Var2, 0);
                int iHashCode14 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY14 = kd2Var2.y();
                el8 el8VarA14 = rja.A(kd2Var2, el8VarD12);
                kd2Var2.e0();
                if (kd2Var2.C()) {
                    kd2Var2.k(kw3Var2);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, o4bVarA10, q62Var4);
                ep.P(kd2Var2, oq9VarY14, q62Var3);
                z8.v(iHashCode14, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA14, q62Var);
                kd2Var2.a0(1544024126);
                i3 = 0;
                while (i3 < 3) {
                    if (i3 == X6(mw8VarA).a) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    teamAirdropViewModel7 = teamAirdropViewModel8;
                    zH3 = kd2Var2.h(teamAirdropViewModel7) | kd2Var2.d(i3);
                    objO7 = kd2Var2.O();
                    if (zH3) {
                        final int i18 = 0;
                        objO7 = new Function0() { // from class: p0d
                            public final Object invoke() {
                                int i19 = i18;
                                TeamAirdropViewModel teamAirdropViewModel10 = teamAirdropViewModel7;
                                switch (i19) {
                                    case 0:
                                        teamAirdropViewModel10.b(i3);
                                        break;
                                    default:
                                        h0 h0Var = teamAirdropViewModel10.b;
                                        h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i3, null, false, false, 29));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        kd2Var2.k0(objO7);
                    } else {
                        final int i19 = 0;
                        objO7 = new Function0() { // from class: p0d
                            public final Object invoke() {
                                int i110 = i19;
                                TeamAirdropViewModel teamAirdropViewModel10 = teamAirdropViewModel7;
                                switch (i110) {
                                    case 0:
                                        teamAirdropViewModel10.b(i3);
                                        break;
                                    default:
                                        h0 h0Var = teamAirdropViewModel10.b;
                                        h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i3, null, false, false, 29));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        kd2Var2.k0(objO7);
                    }
                    a7(i3, z7, (Function0) objO7, kd2Var2, (i12 << 3) & 7168);
                    i3++;
                    kw3Var2 = kw3Var2;
                    teamAirdropViewModel8 = teamAirdropViewModel7;
                    i13 = i13;
                    obj = obj;
                }
                kw3Var = kw3Var2;
                i4 = i13;
                obj2 = obj;
                TeamAirdropViewModel teamAirdropViewModel10 = teamAirdropViewModel8;
                kd2Var2.s();
                kd2Var2.r();
                el8 el8VarF7 = bzb.f(el8Var2);
                d84Var = fp.b;
                float f7 = (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f;
                d84Var2 = te2.h;
                el8 el8VarD13 = n10.d0(el8VarF7, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0(f7), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 8);
                o4b o4bVarA11 = n4b.a(t30Var, n11Var2, kd2Var2, 48);
                int iHashCode15 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY15 = kd2Var2.y();
                el8 el8VarA15 = rja.A(kd2Var2, el8VarD13);
                if (gs7.B(uc2.r0, kd2Var2)) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, o4bVarA11, q62Var4);
                ep.P(kd2Var2, oq9VarY15, q62Var3);
                z8.v(iHashCode15, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA15, q62Var);
                c6d.a(rja.H(kd2Var2, R.string.airdrop_content), new x77(1.0f, true), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                el8 el8VarE2 = od6.e(n10.b0(t52.d((ee3) kd2Var2.j(d84Var2), (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.g(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f)), n10.b(871744637)), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 2), (rid) null, 3);
                zH = kd2Var2.h(np2Var) | kd2Var2.h(teamAirdropViewModel10);
                objO3 = kd2Var2.O();
                if (zH) {
                    obj3 = obj2;
                    if (objO3 != obj3) {
                        i5 = 0;
                    }
                    el8 el8VarH2 = wt6.h0(el8VarE2, (Function0) objO3, kd2Var2, i5);
                    o4b o4bVarA12 = n4b.a(t30Var, n11Var2, kd2Var2, 48);
                    int iHashCode16 = Long.hashCode(t23.p(kd2Var2));
                    oq9 oq9VarY16 = kd2Var2.y();
                    el8 el8VarA16 = rja.A(kd2Var2, el8VarH2);
                    kd2Var2.e0();
                    if (kd2Var2.C()) {
                        kd2Var2.k(kw3Var);
                    } else {
                        kd2Var2.n0();
                    }
                    ep.P(kd2Var2, o4bVarA12, q62Var4);
                    ep.P(kd2Var2, oq9VarY16, q62Var3);
                    z8.v(iHashCode16, kd2Var2, q62Var2, kd2Var2);
                    ep.P(kd2Var2, el8VarA16, q62Var);
                    teamAirdropViewModel4 = teamAirdropViewModel10;
                    ze6VarP = a10.p(a10.M0("refresh animation", kd2Var2, 0), 0.0f, 360.0f, wr0.x(wr0.V(1000, 0, nb4.d, 2), RepeatMode.Restart, 0L, 4), "rotation", kd2Var2, 29112, 0);
                    androidx.compose.ui.graphics.painter.a aVarE6 = n10.e0(R.mipmap.ic_mini_refresh, kd2Var2, 0);
                    el8 el8VarL3 = bzb.l(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f));
                    if (X6(mw8VarA).d) {
                        fFloatValue = ((Number) ze6VarP.d.getValue()).floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    n10.f(aVarE6, (String) null, l06.L(el8VarL3, fFloatValue), (wl) null, ic4Var, 0.0f, new c51(n10.d(4294429061L), 5), kd2Var2, 1597496, 40);
                    if (X6(mw8VarA).d) {
                        kd2Var2.a0(41572958);
                        String strH7 = rja.H(kd2Var2, R.string.airdrop_content_refresh);
                        el8 el8VarD14 = n10.d0(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                        el8Var = el8Var2;
                        i6 = 12;
                        c6d.a(strH7, el8VarD14, n10.d(4294429061L), (rk0) null, n43.B(kd2Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                        kd2Var2.s();
                    } else {
                        el8Var = el8Var2;
                        i6 = 12;
                        kd2Var2.a0(41959249);
                        kd2Var2.s();
                    }
                    kd2Var2.r();
                    kd2Var2.r();
                    el8 el8VarD15 = n10.d0(gs7.d((ee3) kd2Var2.j(d84Var2), (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.m(n10.d0(el8Var, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * i6) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 12), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 335) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 110) / 375.0f)), rs7.l(y42.h(new k52[]{k52.a(n10.d(4294632842L)), k52.a(n10.d(4294967295L))})), 4), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 8);
                    o4b o4bVarA13 = n4b.a(y00.f, n11Var, kd2Var2, 6);
                    int iHashCode17 = Long.hashCode(t23.p(kd2Var2));
                    oq9 oq9VarY17 = kd2Var2.y();
                    el8 el8VarA17 = rja.A(kd2Var2, el8VarD15);
                    kd2Var2.e0();
                    if (kd2Var2.C()) {
                        kd2Var2.k(kw3Var);
                    } else {
                        kd2Var2.n0();
                    }
                    ep.P(kd2Var2, o4bVarA13, q62Var4);
                    ep.P(kd2Var2, oq9VarY17, q62Var3);
                    z8.v(iHashCode17, kd2Var2, q62Var2, kd2Var2);
                    ep.P(kd2Var2, el8VarA17, q62Var);
                    kd2Var2.a0(964368464);
                    i7 = 0;
                    while (r0.hasNext()) {
                        i9 = i7 + 1;
                        if (i7 >= 0) {
                            y42.n();
                            throw null;
                        }
                        Y6(i7, (FamilyAirdropGiftInfo) obj6, kd2Var2, i4);
                        i7 = i9;
                    }
                    kd2Var2.s();
                    kd2Var2.r();
                    String strH8 = rja.H(kd2Var2, R.string.airdrop_join_filter);
                    el8 el8VarF8 = bzb.f(el8Var);
                    d84 d84Var13 = fp.b;
                    float f8 = (((Context) kd2Var2.j(d84Var13)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f;
                    d84 d84Var14 = te2.h;
                    c6d.a(strH8, n10.d0(el8VarF8, ((ee3) kd2Var2.j(d84Var14)).n0((((Context) kd2Var2.j(d84Var13)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var14)).n0(f8), 0.0f, 0.0f, 12), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                    el8 el8VarD16 = n10.d0(bzb.f(el8Var), ((ee3) kd2Var2.j(d84Var14)).n0((((Context) kd2Var2.j(d84Var13)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) kd2Var2.j(d84Var14)).n0((((Context) kd2Var2.j(d84Var13)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 12);
                    o4b o4bVarA14 = n4b.a(new v30(((ee3) kd2Var2.j(d84Var14)).n0((((Context) kd2Var2.j(d84Var13)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), new kn(25)), n11Var2, kd2Var2, 48);
                    int iHashCode18 = Long.hashCode(t23.p(kd2Var2));
                    oq9 oq9VarY18 = kd2Var2.y();
                    el8 el8VarA18 = rja.A(kd2Var2, el8VarD16);
                    if (gs7.B(uc2.r0, kd2Var2)) {
                        kd2Var2.k(kw3Var);
                    } else {
                        kd2Var2.n0();
                    }
                    ep.P(kd2Var2, o4bVarA14, q62Var4);
                    ep.P(kd2Var2, oq9VarY18, q62Var3);
                    z8.v(iHashCode18, kd2Var2, q62Var2, kd2Var2);
                    ep.P(kd2Var2, el8VarA18, q62Var);
                    kd2Var2.a0(-1170042700);
                    i8 = 0;
                    while (i8 < 3) {
                        if (i8 == X6(mw8VarA).b) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        teamAirdropViewModel6 = teamAirdropViewModel4;
                        zH2 = kd2Var2.h(teamAirdropViewModel6) | kd2Var2.d(i8);
                        objO6 = kd2Var2.O();
                        if (zH2) {
                            final int i110 = 1;
                            objO6 = new Function0() { // from class: p0d
                                public final Object invoke() {
                                    int i111 = i110;
                                    TeamAirdropViewModel teamAirdropViewModel11 = teamAirdropViewModel6;
                                    switch (i111) {
                                        case 0:
                                            teamAirdropViewModel11.b(i8);
                                            break;
                                        default:
                                            h0 h0Var = teamAirdropViewModel11.b;
                                            h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            kd2Var2.k0(objO6);
                        } else {
                            final int i111 = 1;
                            objO6 = new Function0() { // from class: p0d
                                public final Object invoke() {
                                    int i112 = i111;
                                    TeamAirdropViewModel teamAirdropViewModel11 = teamAirdropViewModel6;
                                    switch (i112) {
                                        case 0:
                                            teamAirdropViewModel11.b(i8);
                                            break;
                                        default:
                                            h0 h0Var = teamAirdropViewModel11.b;
                                            h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            kd2Var2.k0(objO6);
                        }
                        Z6(i8, z6, (Function0) objO6, kd2Var2, (i12 << 3) & 7168);
                        i8++;
                        obj3 = obj3;
                        teamAirdropViewModel4 = teamAirdropViewModel6;
                    }
                    obj4 = obj3;
                    teamAirdropViewModel5 = teamAirdropViewModel4;
                    kd2Var2.s();
                    kd2Var2.r();
                    String strH9 = rja.H(kd2Var2, R.string.send);
                    y16 y16Var3 = new y16(m11Var);
                    d84 d84Var15 = fp.b;
                    float f9 = (((Context) kd2Var2.j(d84Var15)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f;
                    d84 d84Var16 = te2.h;
                    el8 el8VarD17 = gs7.d((ee3) kd2Var2.j(d84Var16), (float) ((((double) ((Context) kd2Var2.j(d84Var15)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), zk3.d((ee3) kd2Var2.j(d84Var16), (float) ((((double) ((Context) kd2Var2.j(d84Var15)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), bzb.m(n10.d0(y16Var3, 0.0f, ((ee3) kd2Var2.j(d84Var16)).n0(f9), 0.0f, 0.0f, 13), ((ee3) kd2Var2.j(d84Var16)).n0((((Context) kd2Var2.j(d84Var15)).getResources().getDisplayMetrics().widthPixels * 323) / 375.0f), ((ee3) kd2Var2.j(d84Var16)).n0((((Context) kd2Var2.j(d84Var15)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), rs7.b(y42.h(new k52[]{k52.a(n10.d(4294922040L)), k52.a(n10.d(4294950992L))})), 4);
                    if (i4 != 256) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    boolean zH6 = kd2Var2.h(teamAirdropViewModel5) | z3;
                    if ((i12 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = zH6 | z4;
                    objO4 = kd2Var2.O();
                    if (z5) {
                        function1 = function0;
                        objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                            public final Object invoke() {
                                TeamAirdropDialog teamAirdropDialog2 = this.a;
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                                return Unit.a;
                            }
                        };
                        kd2Var2.k0(objO4);
                    } else {
                        function1 = function0;
                        objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                            public final Object invoke() {
                                TeamAirdropDialog teamAirdropDialog2 = this.a;
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                                return Unit.a;
                            }
                        };
                        kd2Var2.k0(objO4);
                    }
                    c6d.a(strH9, bzb.q(ml2.m(el8VarD17, false, (String) null, (Function0) objO4, 15), 3), k52.c, (rk0) null, n43.B(kd2Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 261096);
                    kd2Var2.r();
                    kd2Var2.r();
                    if (X6(mw8VarA).e) {
                        kd2Var2.a0(2133626882);
                        objO5 = kd2Var2.O();
                        if (objO5 == obj4) {
                            objO5 = new pyc(1);
                            kd2Var2.k0(objO5);
                        }
                        a10.h(6, 0, kd2Var2, (Function0) objO5);
                        kd2Var2.s();
                    } else {
                        kd2Var2.a0(2133713372);
                        kd2Var2.s();
                    }
                    kd2Var2.r();
                    teamAirdropViewModel2 = teamAirdropViewModel5;
                } else {
                    obj3 = obj2;
                }
                i5 = 0;
                objO3 = new b(np2Var, teamAirdropViewModel10, i5);
                kd2Var2.k0(objO3);
                el8 el8VarH3 = wt6.h0(el8VarE2, (Function0) objO3, kd2Var2, i5);
                o4b o4bVarA15 = n4b.a(t30Var, n11Var2, kd2Var2, 48);
                int iHashCode19 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY19 = kd2Var2.y();
                el8 el8VarA19 = rja.A(kd2Var2, el8VarH3);
                kd2Var2.e0();
                if (kd2Var2.C()) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, o4bVarA15, q62Var4);
                ep.P(kd2Var2, oq9VarY19, q62Var3);
                z8.v(iHashCode19, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA19, q62Var);
                teamAirdropViewModel4 = teamAirdropViewModel10;
                ze6VarP = a10.p(a10.M0("refresh animation", kd2Var2, 0), 0.0f, 360.0f, wr0.x(wr0.V(1000, 0, nb4.d, 2), RepeatMode.Restart, 0L, 4), "rotation", kd2Var2, 29112, 0);
                androidx.compose.ui.graphics.painter.a aVarE7 = n10.e0(R.mipmap.ic_mini_refresh, kd2Var2, 0);
                el8 el8VarL4 = bzb.l(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f));
                if (X6(mw8VarA).d) {
                    fFloatValue = ((Number) ze6VarP.d.getValue()).floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                n10.f(aVarE7, (String) null, l06.L(el8VarL4, fFloatValue), (wl) null, ic4Var, 0.0f, new c51(n10.d(4294429061L), 5), kd2Var2, 1597496, 40);
                if (X6(mw8VarA).d) {
                    kd2Var2.a0(41572958);
                    String strH10 = rja.H(kd2Var2, R.string.airdrop_content_refresh);
                    el8 el8VarD18 = n10.d0(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                    el8Var = el8Var2;
                    i6 = 12;
                    c6d.a(strH10, el8VarD18, n10.d(4294429061L), (rk0) null, n43.B(kd2Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                    kd2Var2.s();
                } else {
                    el8Var = el8Var2;
                    i6 = 12;
                    kd2Var2.a0(41959249);
                    kd2Var2.s();
                }
                kd2Var2.r();
                kd2Var2.r();
                el8 el8VarD19 = n10.d0(gs7.d((ee3) kd2Var2.j(d84Var2), (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.m(n10.d0(el8Var, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * i6) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 12), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 335) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 110) / 375.0f)), rs7.l(y42.h(new k52[]{k52.a(n10.d(4294632842L)), k52.a(n10.d(4294967295L))})), 4), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 8);
                o4b o4bVarA16 = n4b.a(y00.f, n11Var, kd2Var2, 6);
                int iHashCode110 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY110 = kd2Var2.y();
                el8 el8VarA110 = rja.A(kd2Var2, el8VarD19);
                kd2Var2.e0();
                if (kd2Var2.C()) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, o4bVarA16, q62Var4);
                ep.P(kd2Var2, oq9VarY110, q62Var3);
                z8.v(iHashCode110, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA110, q62Var);
                kd2Var2.a0(964368464);
                i7 = 0;
                while (r0.hasNext()) {
                    i9 = i7 + 1;
                    if (i7 >= 0) {
                        y42.n();
                        throw null;
                    }
                    Y6(i7, (FamilyAirdropGiftInfo) obj6, kd2Var2, i4);
                    i7 = i9;
                }
                kd2Var2.s();
                kd2Var2.r();
                String strH11 = rja.H(kd2Var2, R.string.airdrop_join_filter);
                el8 el8VarF9 = bzb.f(el8Var);
                d84 d84Var17 = fp.b;
                float f10 = (((Context) kd2Var2.j(d84Var17)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f;
                d84 d84Var18 = te2.h;
                c6d.a(strH11, n10.d0(el8VarF9, ((ee3) kd2Var2.j(d84Var18)).n0((((Context) kd2Var2.j(d84Var17)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var18)).n0(f10), 0.0f, 0.0f, 12), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                el8 el8VarD110 = n10.d0(bzb.f(el8Var), ((ee3) kd2Var2.j(d84Var18)).n0((((Context) kd2Var2.j(d84Var17)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) kd2Var2.j(d84Var18)).n0((((Context) kd2Var2.j(d84Var17)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 12);
                o4b o4bVarA17 = n4b.a(new v30(((ee3) kd2Var2.j(d84Var18)).n0((((Context) kd2Var2.j(d84Var17)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), new kn(25)), n11Var2, kd2Var2, 48);
                int iHashCode111 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY111 = kd2Var2.y();
                el8 el8VarA111 = rja.A(kd2Var2, el8VarD110);
                if (gs7.B(uc2.r0, kd2Var2)) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, o4bVarA17, q62Var4);
                ep.P(kd2Var2, oq9VarY111, q62Var3);
                z8.v(iHashCode111, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA111, q62Var);
                kd2Var2.a0(-1170042700);
                i8 = 0;
                while (i8 < 3) {
                    if (i8 == X6(mw8VarA).b) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    teamAirdropViewModel6 = teamAirdropViewModel4;
                    zH2 = kd2Var2.h(teamAirdropViewModel6) | kd2Var2.d(i8);
                    objO6 = kd2Var2.O();
                    if (zH2) {
                        final int i112 = 1;
                        objO6 = new Function0() { // from class: p0d
                            public final Object invoke() {
                                int i113 = i112;
                                TeamAirdropViewModel teamAirdropViewModel11 = teamAirdropViewModel6;
                                switch (i113) {
                                    case 0:
                                        teamAirdropViewModel11.b(i8);
                                        break;
                                    default:
                                        h0 h0Var = teamAirdropViewModel11.b;
                                        h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        kd2Var2.k0(objO6);
                    } else {
                        final int i113 = 1;
                        objO6 = new Function0() { // from class: p0d
                            public final Object invoke() {
                                int i114 = i113;
                                TeamAirdropViewModel teamAirdropViewModel11 = teamAirdropViewModel6;
                                switch (i114) {
                                    case 0:
                                        teamAirdropViewModel11.b(i8);
                                        break;
                                    default:
                                        h0 h0Var = teamAirdropViewModel11.b;
                                        h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        kd2Var2.k0(objO6);
                    }
                    Z6(i8, z6, (Function0) objO6, kd2Var2, (i12 << 3) & 7168);
                    i8++;
                    obj3 = obj3;
                    teamAirdropViewModel4 = teamAirdropViewModel6;
                }
                obj4 = obj3;
                teamAirdropViewModel5 = teamAirdropViewModel4;
                kd2Var2.s();
                kd2Var2.r();
                String strH12 = rja.H(kd2Var2, R.string.send);
                y16 y16Var4 = new y16(m11Var);
                d84 d84Var19 = fp.b;
                float f11 = (((Context) kd2Var2.j(d84Var19)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f;
                d84 d84Var110 = te2.h;
                el8 el8VarD111 = gs7.d((ee3) kd2Var2.j(d84Var110), (float) ((((double) ((Context) kd2Var2.j(d84Var19)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), zk3.d((ee3) kd2Var2.j(d84Var110), (float) ((((double) ((Context) kd2Var2.j(d84Var19)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), bzb.m(n10.d0(y16Var4, 0.0f, ((ee3) kd2Var2.j(d84Var110)).n0(f11), 0.0f, 0.0f, 13), ((ee3) kd2Var2.j(d84Var110)).n0((((Context) kd2Var2.j(d84Var19)).getResources().getDisplayMetrics().widthPixels * 323) / 375.0f), ((ee3) kd2Var2.j(d84Var110)).n0((((Context) kd2Var2.j(d84Var19)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), rs7.b(y42.h(new k52[]{k52.a(n10.d(4294922040L)), k52.a(n10.d(4294950992L))})), 4);
                if (i4 != 256) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                boolean zH7 = kd2Var2.h(teamAirdropViewModel5) | z3;
                if ((i12 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zH7 | z4;
                objO4 = kd2Var2.O();
                if (z5) {
                    function1 = function0;
                    objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                        public final Object invoke() {
                            TeamAirdropDialog teamAirdropDialog2 = this.a;
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                            return Unit.a;
                        }
                    };
                    kd2Var2.k0(objO4);
                } else {
                    function1 = function0;
                    objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                        public final Object invoke() {
                            TeamAirdropDialog teamAirdropDialog2 = this.a;
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                            return Unit.a;
                        }
                    };
                    kd2Var2.k0(objO4);
                }
                c6d.a(strH12, bzb.q(ml2.m(el8VarD111, false, (String) null, (Function0) objO4, 15), 3), k52.c, (rk0) null, n43.B(kd2Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 261096);
                kd2Var2.r();
                kd2Var2.r();
                if (X6(mw8VarA).e) {
                    kd2Var2.a0(2133626882);
                    objO5 = kd2Var2.O();
                    if (objO5 == obj4) {
                        objO5 = new pyc(1);
                        kd2Var2.k0(objO5);
                    }
                    a10.h(6, 0, kd2Var2, (Function0) objO5);
                    kd2Var2.s();
                } else {
                    kd2Var2.a0(2133713372);
                    kd2Var2.s();
                }
                kd2Var2.r();
                teamAirdropViewModel2 = teamAirdropViewModel5;
            } else {
                teamAirdropDialog = this;
            }
            z = true;
            objO = kd2Var2.O();
            obj = obj5;
            if (z) {
                objO = new n0d(teamAirdropDialog, 2);
                kd2Var2.k0(objO);
            } else {
                objO = new n0d(teamAirdropDialog, 2);
                kd2Var2.k0(objO);
            }
            n10.f(aVarE1, (String) null, ml2.m(el8VarZ, false, (String) null, (Function0) objO, 15), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var2, 24632, 104);
            kd2Var2 = kd2Var2;
            c6d.a(rja.H(kd2Var2, R.string.airdrop_send), new x77(1.0f, true), k52.c, (rk0) null, n43.B(kd2Var2, 20), (c95) null, g95.g, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 1573248, 0, 261032);
            androidx.compose.ui.graphics.painter.a aVarE8 = n10.e0(R.mipmap.ic_room_lucky_bag_receive_close, kd2Var2, 0);
            el8 el8VarZ4 = n10.Z(bzb.l(el8Var2, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 56) / 375.0f)), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f));
            if (i13 != 256) {
                z2 = true;
            } else {
                z2 = true;
            }
            objO2 = kd2Var2.O();
            if (z2) {
                objO2 = new n0d(teamAirdropDialog, 3);
                kd2Var2.k0(objO2);
            } else {
                objO2 = new n0d(teamAirdropDialog, 3);
                kd2Var2.k0(objO2);
            }
            n10.f(aVarE8, (String) null, ml2.m(el8VarZ4, false, (String) null, (Function0) objO2, 15), (wl) null, ic4Var, 0.0f, (m52) null, kd2Var2, 24632, 104);
            kd2Var2.r();
            el8 el8VarD112 = t52.d((ee3) kd2Var2.j(d84Var4), (((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.m(el8Var2, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 359) / 375.0f), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 490) / 375.0f)), n10.d(3875536895L));
            k62 k62VarA4 = i62.a(s30Var, kd6.o, kd2Var2, 0);
            int iHashCode112 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY112 = kd2Var2.y();
            el8 el8VarA112 = rja.A(kd2Var2, el8VarD112);
            kd2Var2.e0();
            if (kd2Var2.C()) {
                kd2Var2.k(kw3Var2);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, k62VarA4, q62Var4);
            ep.P(kd2Var2, oq9VarY112, q62Var3);
            z8.v(iHashCode112, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA112, q62Var);
            c6d.a(rja.H(kd2Var2, R.string.airdrop_type), n10.d0(bzb.f(el8Var2), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 0.0f, 12), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
            el8 el8VarD113 = n10.d0(bzb.f(el8Var2), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 12);
            o4b o4bVarA18 = n4b.a(new v30(((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), new kn(25)), n11Var, kd2Var2, 0);
            int iHashCode113 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY113 = kd2Var2.y();
            el8 el8VarA113 = rja.A(kd2Var2, el8VarD113);
            kd2Var2.e0();
            if (kd2Var2.C()) {
                kd2Var2.k(kw3Var2);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, o4bVarA18, q62Var4);
            ep.P(kd2Var2, oq9VarY113, q62Var3);
            z8.v(iHashCode113, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA113, q62Var);
            kd2Var2.a0(1544024126);
            i3 = 0;
            while (i3 < 3) {
                if (i3 == X6(mw8VarA).a) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                teamAirdropViewModel7 = teamAirdropViewModel8;
                zH3 = kd2Var2.h(teamAirdropViewModel7) | kd2Var2.d(i3);
                objO7 = kd2Var2.O();
                if (zH3) {
                    final int i114 = 0;
                    objO7 = new Function0() { // from class: p0d
                        public final Object invoke() {
                            int i115 = i114;
                            TeamAirdropViewModel teamAirdropViewModel11 = teamAirdropViewModel7;
                            switch (i115) {
                                case 0:
                                    teamAirdropViewModel11.b(i3);
                                    break;
                                default:
                                    h0 h0Var = teamAirdropViewModel11.b;
                                    h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i3, null, false, false, 29));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    kd2Var2.k0(objO7);
                } else {
                    final int i115 = 0;
                    objO7 = new Function0() { // from class: p0d
                        public final Object invoke() {
                            int i116 = i115;
                            TeamAirdropViewModel teamAirdropViewModel11 = teamAirdropViewModel7;
                            switch (i116) {
                                case 0:
                                    teamAirdropViewModel11.b(i3);
                                    break;
                                default:
                                    h0 h0Var = teamAirdropViewModel11.b;
                                    h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i3, null, false, false, 29));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    kd2Var2.k0(objO7);
                }
                a7(i3, z7, (Function0) objO7, kd2Var2, (i12 << 3) & 7168);
                i3++;
                kw3Var2 = kw3Var2;
                teamAirdropViewModel8 = teamAirdropViewModel7;
                i13 = i13;
                obj = obj;
            }
            kw3Var = kw3Var2;
            i4 = i13;
            obj2 = obj;
            TeamAirdropViewModel teamAirdropViewModel11 = teamAirdropViewModel8;
            kd2Var2.s();
            kd2Var2.r();
            el8 el8VarF10 = bzb.f(el8Var2);
            d84Var = fp.b;
            float f12 = (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f;
            d84Var2 = te2.h;
            el8 el8VarD114 = n10.d0(el8VarF10, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0(f12), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 8);
            o4b o4bVarA19 = n4b.a(t30Var, n11Var2, kd2Var2, 48);
            int iHashCode114 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY114 = kd2Var2.y();
            el8 el8VarA114 = rja.A(kd2Var2, el8VarD114);
            if (gs7.B(uc2.r0, kd2Var2)) {
                kd2Var2.k(kw3Var);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, o4bVarA19, q62Var4);
            ep.P(kd2Var2, oq9VarY114, q62Var3);
            z8.v(iHashCode114, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA114, q62Var);
            c6d.a(rja.H(kd2Var2, R.string.airdrop_content), new x77(1.0f, true), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
            el8 el8VarE3 = od6.e(n10.b0(t52.d((ee3) kd2Var2.j(d84Var2), (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.g(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f)), n10.b(871744637)), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 2), (rid) null, 3);
            zH = kd2Var2.h(np2Var) | kd2Var2.h(teamAirdropViewModel11);
            objO3 = kd2Var2.O();
            if (zH) {
                obj3 = obj2;
                if (objO3 != obj3) {
                    i5 = 0;
                }
                el8 el8VarH4 = wt6.h0(el8VarE3, (Function0) objO3, kd2Var2, i5);
                o4b o4bVarA110 = n4b.a(t30Var, n11Var2, kd2Var2, 48);
                int iHashCode115 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY115 = kd2Var2.y();
                el8 el8VarA115 = rja.A(kd2Var2, el8VarH4);
                kd2Var2.e0();
                if (kd2Var2.C()) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, o4bVarA110, q62Var4);
                ep.P(kd2Var2, oq9VarY115, q62Var3);
                z8.v(iHashCode115, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA115, q62Var);
                teamAirdropViewModel4 = teamAirdropViewModel11;
                ze6VarP = a10.p(a10.M0("refresh animation", kd2Var2, 0), 0.0f, 360.0f, wr0.x(wr0.V(1000, 0, nb4.d, 2), RepeatMode.Restart, 0L, 4), "rotation", kd2Var2, 29112, 0);
                androidx.compose.ui.graphics.painter.a aVarE9 = n10.e0(R.mipmap.ic_mini_refresh, kd2Var2, 0);
                el8 el8VarL5 = bzb.l(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f));
                if (X6(mw8VarA).d) {
                    fFloatValue = ((Number) ze6VarP.d.getValue()).floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                n10.f(aVarE9, (String) null, l06.L(el8VarL5, fFloatValue), (wl) null, ic4Var, 0.0f, new c51(n10.d(4294429061L), 5), kd2Var2, 1597496, 40);
                if (X6(mw8VarA).d) {
                    kd2Var2.a0(41572958);
                    String strH13 = rja.H(kd2Var2, R.string.airdrop_content_refresh);
                    el8 el8VarD115 = n10.d0(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                    el8Var = el8Var2;
                    i6 = 12;
                    c6d.a(strH13, el8VarD115, n10.d(4294429061L), (rk0) null, n43.B(kd2Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                    kd2Var2.s();
                } else {
                    el8Var = el8Var2;
                    i6 = 12;
                    kd2Var2.a0(41959249);
                    kd2Var2.s();
                }
                kd2Var2.r();
                kd2Var2.r();
                el8 el8VarD116 = n10.d0(gs7.d((ee3) kd2Var2.j(d84Var2), (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.m(n10.d0(el8Var, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * i6) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 12), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 335) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 110) / 375.0f)), rs7.l(y42.h(new k52[]{k52.a(n10.d(4294632842L)), k52.a(n10.d(4294967295L))})), 4), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 8);
                o4b o4bVarA111 = n4b.a(y00.f, n11Var, kd2Var2, 6);
                int iHashCode116 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY116 = kd2Var2.y();
                el8 el8VarA116 = rja.A(kd2Var2, el8VarD116);
                kd2Var2.e0();
                if (kd2Var2.C()) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, o4bVarA111, q62Var4);
                ep.P(kd2Var2, oq9VarY116, q62Var3);
                z8.v(iHashCode116, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA116, q62Var);
                kd2Var2.a0(964368464);
                i7 = 0;
                while (r0.hasNext()) {
                    i9 = i7 + 1;
                    if (i7 >= 0) {
                        y42.n();
                        throw null;
                    }
                    Y6(i7, (FamilyAirdropGiftInfo) obj6, kd2Var2, i4);
                    i7 = i9;
                }
                kd2Var2.s();
                kd2Var2.r();
                String strH14 = rja.H(kd2Var2, R.string.airdrop_join_filter);
                el8 el8VarF11 = bzb.f(el8Var);
                d84 d84Var111 = fp.b;
                float f13 = (((Context) kd2Var2.j(d84Var111)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f;
                d84 d84Var112 = te2.h;
                c6d.a(strH14, n10.d0(el8VarF11, ((ee3) kd2Var2.j(d84Var112)).n0((((Context) kd2Var2.j(d84Var111)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var112)).n0(f13), 0.0f, 0.0f, 12), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                el8 el8VarD117 = n10.d0(bzb.f(el8Var), ((ee3) kd2Var2.j(d84Var112)).n0((((Context) kd2Var2.j(d84Var111)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) kd2Var2.j(d84Var112)).n0((((Context) kd2Var2.j(d84Var111)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 12);
                o4b o4bVarA112 = n4b.a(new v30(((ee3) kd2Var2.j(d84Var112)).n0((((Context) kd2Var2.j(d84Var111)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), new kn(25)), n11Var2, kd2Var2, 48);
                int iHashCode117 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY117 = kd2Var2.y();
                el8 el8VarA117 = rja.A(kd2Var2, el8VarD117);
                if (gs7.B(uc2.r0, kd2Var2)) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, o4bVarA112, q62Var4);
                ep.P(kd2Var2, oq9VarY117, q62Var3);
                z8.v(iHashCode117, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA117, q62Var);
                kd2Var2.a0(-1170042700);
                i8 = 0;
                while (i8 < 3) {
                    if (i8 == X6(mw8VarA).b) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    teamAirdropViewModel6 = teamAirdropViewModel4;
                    zH2 = kd2Var2.h(teamAirdropViewModel6) | kd2Var2.d(i8);
                    objO6 = kd2Var2.O();
                    if (zH2) {
                        final int i116 = 1;
                        objO6 = new Function0() { // from class: p0d
                            public final Object invoke() {
                                int i117 = i116;
                                TeamAirdropViewModel teamAirdropViewModel12 = teamAirdropViewModel6;
                                switch (i117) {
                                    case 0:
                                        teamAirdropViewModel12.b(i8);
                                        break;
                                    default:
                                        h0 h0Var = teamAirdropViewModel12.b;
                                        h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        kd2Var2.k0(objO6);
                    } else {
                        final int i117 = 1;
                        objO6 = new Function0() { // from class: p0d
                            public final Object invoke() {
                                int i118 = i117;
                                TeamAirdropViewModel teamAirdropViewModel12 = teamAirdropViewModel6;
                                switch (i118) {
                                    case 0:
                                        teamAirdropViewModel12.b(i8);
                                        break;
                                    default:
                                        h0 h0Var = teamAirdropViewModel12.b;
                                        h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        kd2Var2.k0(objO6);
                    }
                    Z6(i8, z6, (Function0) objO6, kd2Var2, (i12 << 3) & 7168);
                    i8++;
                    obj3 = obj3;
                    teamAirdropViewModel4 = teamAirdropViewModel6;
                }
                obj4 = obj3;
                teamAirdropViewModel5 = teamAirdropViewModel4;
                kd2Var2.s();
                kd2Var2.r();
                String strH15 = rja.H(kd2Var2, R.string.send);
                y16 y16Var5 = new y16(m11Var);
                d84 d84Var113 = fp.b;
                float f14 = (((Context) kd2Var2.j(d84Var113)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f;
                d84 d84Var114 = te2.h;
                el8 el8VarD118 = gs7.d((ee3) kd2Var2.j(d84Var114), (float) ((((double) ((Context) kd2Var2.j(d84Var113)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), zk3.d((ee3) kd2Var2.j(d84Var114), (float) ((((double) ((Context) kd2Var2.j(d84Var113)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), bzb.m(n10.d0(y16Var5, 0.0f, ((ee3) kd2Var2.j(d84Var114)).n0(f14), 0.0f, 0.0f, 13), ((ee3) kd2Var2.j(d84Var114)).n0((((Context) kd2Var2.j(d84Var113)).getResources().getDisplayMetrics().widthPixels * 323) / 375.0f), ((ee3) kd2Var2.j(d84Var114)).n0((((Context) kd2Var2.j(d84Var113)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), rs7.b(y42.h(new k52[]{k52.a(n10.d(4294922040L)), k52.a(n10.d(4294950992L))})), 4);
                if (i4 != 256) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                boolean zH8 = kd2Var2.h(teamAirdropViewModel5) | z3;
                if ((i12 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zH8 | z4;
                objO4 = kd2Var2.O();
                if (z5) {
                    function1 = function0;
                    objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                        public final Object invoke() {
                            TeamAirdropDialog teamAirdropDialog2 = this.a;
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                            return Unit.a;
                        }
                    };
                    kd2Var2.k0(objO4);
                } else {
                    function1 = function0;
                    objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                        public final Object invoke() {
                            TeamAirdropDialog teamAirdropDialog2 = this.a;
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                            return Unit.a;
                        }
                    };
                    kd2Var2.k0(objO4);
                }
                c6d.a(strH15, bzb.q(ml2.m(el8VarD118, false, (String) null, (Function0) objO4, 15), 3), k52.c, (rk0) null, n43.B(kd2Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 261096);
                kd2Var2.r();
                kd2Var2.r();
                if (X6(mw8VarA).e) {
                    kd2Var2.a0(2133626882);
                    objO5 = kd2Var2.O();
                    if (objO5 == obj4) {
                        objO5 = new pyc(1);
                        kd2Var2.k0(objO5);
                    }
                    a10.h(6, 0, kd2Var2, (Function0) objO5);
                    kd2Var2.s();
                } else {
                    kd2Var2.a0(2133713372);
                    kd2Var2.s();
                }
                kd2Var2.r();
                teamAirdropViewModel2 = teamAirdropViewModel5;
            } else {
                obj3 = obj2;
            }
            i5 = 0;
            objO3 = new b(np2Var, teamAirdropViewModel11, i5);
            kd2Var2.k0(objO3);
            el8 el8VarH5 = wt6.h0(el8VarE3, (Function0) objO3, kd2Var2, i5);
            o4b o4bVarA113 = n4b.a(t30Var, n11Var2, kd2Var2, 48);
            int iHashCode118 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY118 = kd2Var2.y();
            el8 el8VarA118 = rja.A(kd2Var2, el8VarH5);
            kd2Var2.e0();
            if (kd2Var2.C()) {
                kd2Var2.k(kw3Var);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, o4bVarA113, q62Var4);
            ep.P(kd2Var2, oq9VarY118, q62Var3);
            z8.v(iHashCode118, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA118, q62Var);
            teamAirdropViewModel4 = teamAirdropViewModel11;
            ze6VarP = a10.p(a10.M0("refresh animation", kd2Var2, 0), 0.0f, 360.0f, wr0.x(wr0.V(1000, 0, nb4.d, 2), RepeatMode.Restart, 0L, 4), "rotation", kd2Var2, 29112, 0);
            androidx.compose.ui.graphics.painter.a aVarE10 = n10.e0(R.mipmap.ic_mini_refresh, kd2Var2, 0);
            el8 el8VarL6 = bzb.l(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f));
            if (X6(mw8VarA).d) {
                fFloatValue = ((Number) ze6VarP.d.getValue()).floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            n10.f(aVarE10, (String) null, l06.L(el8VarL6, fFloatValue), (wl) null, ic4Var, 0.0f, new c51(n10.d(4294429061L), 5), kd2Var2, 1597496, 40);
            if (X6(mw8VarA).d) {
                kd2Var2.a0(41572958);
                String strH16 = rja.H(kd2Var2, R.string.airdrop_content_refresh);
                el8 el8VarD119 = n10.d0(el8Var2, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                el8Var = el8Var2;
                i6 = 12;
                c6d.a(strH16, el8VarD119, n10.d(4294429061L), (rk0) null, n43.B(kd2Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
                kd2Var2.s();
            } else {
                el8Var = el8Var2;
                i6 = 12;
                kd2Var2.a0(41959249);
                kd2Var2.s();
            }
            kd2Var2.r();
            kd2Var2.r();
            el8 el8VarD1110 = n10.d0(gs7.d((ee3) kd2Var2.j(d84Var2), (((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.m(n10.d0(el8Var, ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * i6) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 12), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 335) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 110) / 375.0f)), rs7.l(y42.h(new k52[]{k52.a(n10.d(4294632842L)), k52.a(n10.d(4294967295L))})), 4), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) kd2Var2.j(d84Var2)).n0((((Context) kd2Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 8);
            o4b o4bVarA114 = n4b.a(y00.f, n11Var, kd2Var2, 6);
            int iHashCode119 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY119 = kd2Var2.y();
            el8 el8VarA119 = rja.A(kd2Var2, el8VarD1110);
            kd2Var2.e0();
            if (kd2Var2.C()) {
                kd2Var2.k(kw3Var);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, o4bVarA114, q62Var4);
            ep.P(kd2Var2, oq9VarY119, q62Var3);
            z8.v(iHashCode119, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA119, q62Var);
            kd2Var2.a0(964368464);
            i7 = 0;
            while (r0.hasNext()) {
                i9 = i7 + 1;
                if (i7 >= 0) {
                    y42.n();
                    throw null;
                }
                Y6(i7, (FamilyAirdropGiftInfo) obj6, kd2Var2, i4);
                i7 = i9;
            }
            kd2Var2.s();
            kd2Var2.r();
            String strH17 = rja.H(kd2Var2, R.string.airdrop_join_filter);
            el8 el8VarF12 = bzb.f(el8Var);
            d84 d84Var115 = fp.b;
            float f15 = (((Context) kd2Var2.j(d84Var115)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f;
            d84 d84Var116 = te2.h;
            c6d.a(strH17, n10.d0(el8VarF12, ((ee3) kd2Var2.j(d84Var116)).n0((((Context) kd2Var2.j(d84Var115)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) kd2Var2.j(d84Var116)).n0(f15), 0.0f, 0.0f, 12), n10.d(4287114815L), (rk0) null, n43.B(kd2Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 262120);
            el8 el8VarD1111 = n10.d0(bzb.f(el8Var), ((ee3) kd2Var2.j(d84Var116)).n0((((Context) kd2Var2.j(d84Var115)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) kd2Var2.j(d84Var116)).n0((((Context) kd2Var2.j(d84Var115)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 12);
            o4b o4bVarA115 = n4b.a(new v30(((ee3) kd2Var2.j(d84Var116)).n0((((Context) kd2Var2.j(d84Var115)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), new kn(25)), n11Var2, kd2Var2, 48);
            int iHashCode1110 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY1110 = kd2Var2.y();
            el8 el8VarA1110 = rja.A(kd2Var2, el8VarD1111);
            if (gs7.B(uc2.r0, kd2Var2)) {
                kd2Var2.k(kw3Var);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, o4bVarA115, q62Var4);
            ep.P(kd2Var2, oq9VarY1110, q62Var3);
            z8.v(iHashCode1110, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA1110, q62Var);
            kd2Var2.a0(-1170042700);
            i8 = 0;
            while (i8 < 3) {
                if (i8 == X6(mw8VarA).b) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                teamAirdropViewModel6 = teamAirdropViewModel4;
                zH2 = kd2Var2.h(teamAirdropViewModel6) | kd2Var2.d(i8);
                objO6 = kd2Var2.O();
                if (zH2) {
                    final int i118 = 1;
                    objO6 = new Function0() { // from class: p0d
                        public final Object invoke() {
                            int i119 = i118;
                            TeamAirdropViewModel teamAirdropViewModel12 = teamAirdropViewModel6;
                            switch (i119) {
                                case 0:
                                    teamAirdropViewModel12.b(i8);
                                    break;
                                default:
                                    h0 h0Var = teamAirdropViewModel12.b;
                                    h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    kd2Var2.k0(objO6);
                } else {
                    final int i119 = 1;
                    objO6 = new Function0() { // from class: p0d
                        public final Object invoke() {
                            int i1110 = i119;
                            TeamAirdropViewModel teamAirdropViewModel12 = teamAirdropViewModel6;
                            switch (i1110) {
                                case 0:
                                    teamAirdropViewModel12.b(i8);
                                    break;
                                default:
                                    h0 h0Var = teamAirdropViewModel12.b;
                                    h0Var.l((Object) null, a1d.a((a1d) h0Var.getValue(), 0, i8, null, false, false, 29));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    kd2Var2.k0(objO6);
                }
                Z6(i8, z6, (Function0) objO6, kd2Var2, (i12 << 3) & 7168);
                i8++;
                obj3 = obj3;
                teamAirdropViewModel4 = teamAirdropViewModel6;
            }
            obj4 = obj3;
            teamAirdropViewModel5 = teamAirdropViewModel4;
            kd2Var2.s();
            kd2Var2.r();
            String strH18 = rja.H(kd2Var2, R.string.send);
            y16 y16Var6 = new y16(m11Var);
            d84 d84Var117 = fp.b;
            float f16 = (((Context) kd2Var2.j(d84Var117)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f;
            d84 d84Var118 = te2.h;
            el8 el8VarD1112 = gs7.d((ee3) kd2Var2.j(d84Var118), (float) ((((double) ((Context) kd2Var2.j(d84Var117)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), zk3.d((ee3) kd2Var2.j(d84Var118), (float) ((((double) ((Context) kd2Var2.j(d84Var117)).getResources().getDisplayMetrics().widthPixels) * 26.5d) / 375.0d), bzb.m(n10.d0(y16Var6, 0.0f, ((ee3) kd2Var2.j(d84Var118)).n0(f16), 0.0f, 0.0f, 13), ((ee3) kd2Var2.j(d84Var118)).n0((((Context) kd2Var2.j(d84Var117)).getResources().getDisplayMetrics().widthPixels * 323) / 375.0f), ((ee3) kd2Var2.j(d84Var118)).n0((((Context) kd2Var2.j(d84Var117)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), rs7.b(y42.h(new k52[]{k52.a(n10.d(4294922040L)), k52.a(n10.d(4294950992L))})), 4);
            if (i4 != 256) {
                z3 = true;
            } else {
                z3 = true;
            }
            boolean zH9 = kd2Var2.h(teamAirdropViewModel5) | z3;
            if ((i12 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zH9 | z4;
            objO4 = kd2Var2.O();
            if (z5) {
                function1 = function0;
                objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                    public final Object invoke() {
                        TeamAirdropDialog teamAirdropDialog2 = this.a;
                        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                        return Unit.a;
                    }
                };
                kd2Var2.k0(objO4);
            } else {
                function1 = function0;
                objO4 = new Function0() { // from class: com.wooya.mobile.ui.family.dialog.c
                    public final Object invoke() {
                        TeamAirdropDialog teamAirdropDialog2 = this.a;
                        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(teamAirdropDialog2), (dp2) null, new TeamAirdropDialog$TeamAirdropDialogScreen$2$1$2$5$1$1(teamAirdropViewModel5, teamAirdropDialog2, function1, null), 1, (Object) null);
                        return Unit.a;
                    }
                };
                kd2Var2.k0(objO4);
            }
            c6d.a(strH18, bzb.q(ml2.m(el8VarD1112, false, (String) null, (Function0) objO4, 15), 3), k52.c, (rk0) null, n43.B(kd2Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, h2d.a(3), 0L, 0, false, 0, 0, (c7d) null, kd2Var2, 384, 0, 261096);
            kd2Var2.r();
            kd2Var2.r();
            if (X6(mw8VarA).e) {
                kd2Var2.a0(2133626882);
                objO5 = kd2Var2.O();
                if (objO5 == obj4) {
                    objO5 = new pyc(1);
                    kd2Var2.k0(objO5);
                }
                a10.h(6, 0, kd2Var2, (Function0) objO5);
                kd2Var2.s();
            } else {
                kd2Var2.a0(2133713372);
                kd2Var2.s();
            }
            kd2Var2.r();
            teamAirdropViewModel2 = teamAirdropViewModel5;
        } else {
            kd2Var2.U();
            teamAirdropViewModel2 = teamAirdropViewModel;
        }
        wga wgaVarT = kd2Var2.t();
        if (wgaVarT != null) {
            wgaVarT.e(new up(this, teamAirdropViewModel2, function1, i, 17));
        }
    }

    public final void Y6(int i, FamilyAirdropGiftInfo familyAirdropGiftInfo, kd2 kd2Var, int i2) {
        int i3;
        familyAirdropGiftInfo.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1325687271);
        if ((i2 & 6) == 0) {
            i3 = i2 | (um5Var.d(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= um5Var.h(familyAirdropGiftInfo) ? 32 : 16;
        }
        if (um5Var.R(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new zn(i, 12);
                um5Var.k0(objO);
            }
            androidx.compose.animation.a.b(familyAirdropGiftInfo, (el8) null, (Function1) objO, (wl) null, "giftListAnimation", (Function1) null, j6f.c, um5Var, ((i3 >> 3) & 14) | 1597440, 42);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new bs2(this, i, familyAirdropGiftInfo, i2, 6);
        }
    }

    public final void Z6(int i, boolean z, Function0 function0, kd2 kd2Var, int i2) {
        int i3;
        int i4;
        int i5;
        Function2 function2;
        Function2 function3;
        el8 el8Var;
        Function0 function1;
        int i6;
        int i7;
        function0.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1951890804);
        if ((i2 & 6) == 0) {
            i3 = (um5Var.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= um5Var.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= um5Var.h(function0) ? 256 : 128;
        }
        if (um5Var.R(i3 & 1, (i3 & 147) != 146)) {
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 87) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f);
            float fN1 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 34) / 375.0f);
            el8 el8Var2 = bl8.a;
            el8 el8VarM = bzb.m(el8Var2, fN0, fN1);
            boolean z2 = (i3 & 896) == 256;
            Object objO = um5Var.O();
            if (z2 || objO == id2.a) {
                objO = new vvb(19, function0);
                um5Var.k0(objO);
            }
            el8 el8VarS = bzb.s(ml2.m(el8VarM, false, (String) null, (Function0) objO, 15));
            p68 p68VarC = ka1.c(kd6.g, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarS);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z3 = um5Var.S;
            Function0 function4 = d67.T;
            if (z3) {
                um5Var.k(function4);
            } else {
                um5Var.n0();
            }
            Function2 function5 = e08.i;
            ep.P(um5Var, p68VarC, function5);
            Function2 function6 = e08.h;
            ep.P(um5Var, oq9VarL, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var = e08.j;
            ep.P(um5Var, numValueOf, q62Var);
            ep.N(um5Var);
            q62 q62Var2 = e08.g;
            ep.P(um5Var, el8VarA, q62Var2);
            ux4 ux4Var = bzb.c;
            ka1.a(n10.r(ux4Var, rs7.l(y42.h(new k52[]{new k52(n10.d(4294632842L)), new k52(n10.d(4294967295L))})), i4b.a(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f)), 4), um5Var, 0);
            ic4 ic4Var = km2.g;
            if (z) {
                um5Var.a0(-2140979989);
                i5 = 0;
                el8Var = el8Var2;
                function1 = function4;
                function2 = function6;
                function3 = function5;
                n10.f(n10.e0(R.mipmap.ic_airdrop_check2, um5Var, 0), (String) null, ux4Var, (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 25016, 104);
                um5Var.p(false);
            } else {
                i5 = 0;
                function2 = function6;
                function3 = function5;
                el8Var = el8Var2;
                function1 = function4;
                um5Var.a0(-2140675352);
                um5Var.p(false);
            }
            o4b o4bVarA = n4b.a(y00.a, kd6.m, um5Var, 48);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8Var);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function1);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, function3);
            ep.P(um5Var, oq9VarL2, function2);
            z8.v(iHashCode2, um5Var, q62Var, um5Var);
            ep.P(um5Var, el8VarA2, q62Var2);
            if (i != 0) {
                i4 = i;
                i6 = i4 != 1 ? R.mipmap.ic_airdrop_sex_wuman : R.mipmap.ic_airdrop_sex_man;
            } else {
                i4 = i;
                i6 = R.mipmap.ic_airdrop_sex_all;
            }
            n10.f(n10.e0(i6, um5Var, i5), UiStateKt.toastDefault, bzb.l(el8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f)), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            el8 el8VarG = wt6.g(n10.d0(el8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14));
            if (i4 != 0) {
                i7 = i4 != 1 ? R.string.female : R.string.male;
            } else {
                i7 = R.string.no_restrictions;
            }
            c6d.a(rja.H(um5Var, i7), el8VarG, n10.d(z ? 4293930056L : 4293958716L), (rk0) null, n10.Q(12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 24576, 0, 262120);
            um5Var = um5Var;
            um5Var.p(true);
            um5Var.p(true);
        } else {
            i4 = i;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new o0d(this, i4, z, function0, i2, 1);
        }
    }

    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v17 */
    public final void a7(int i, boolean z, Function0 function0, kd2 kd2Var, int i2) {
        int i3;
        ?? r4;
        q9a q9aVar;
        q9a q9aVar2;
        Function2 function2;
        Function0 function1;
        kd2 kd2Var2;
        String strL;
        String str;
        int i4;
        int i5;
        function0.getClass();
        kd2 kd2Var3 = (um5) kd2Var;
        kd2Var3.c0(1406305756);
        if ((i2 & 6) == 0) {
            i3 = (kd2Var3.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= kd2Var3.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= kd2Var3.h(function0) ? 256 : 128;
        }
        if (kd2Var3.R(i3 & 1, (i3 & 147) != 146)) {
            u7c u7cVarA = androidx.compose.animation.core.c.a(z ? 1.05f : 1.0f, wr0.V(FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH, 0, (lb4) null, 6), "scaleAnimation", kd2Var3, 3120, 20);
            u7c u7cVarA2 = androidx.compose.animation.core.c.a(z ? 1.0f : 0.8f, wr0.V(FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH, 0, (lb4) null, 6), "checkScaleAnimation", kd2Var3, 3120, 20);
            float fFloatValue = ((Number) u7cVarA.getValue()).floatValue();
            bl8 bl8Var = bl8.a;
            el8 el8VarT = f0g.T(bl8Var, fFloatValue, fFloatValue);
            q9a q9aVar3 = fp.b;
            float f = (((Context) kd2Var3.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 104) / 375.0f;
            q9a q9aVar4 = te2.h;
            el8 el8VarM = bzb.m(el8VarT, ((ee3) kd2Var3.j(q9aVar4)).n0(f), ((ee3) kd2Var3.j(q9aVar4)).n0((((Context) kd2Var3.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 115) / 375.0f));
            boolean z2 = (i3 & 896) == 256;
            Object objO = kd2Var3.O();
            if (z2 || objO == id2.a) {
                objO = new vvb(18, function0);
                kd2Var3.k0(objO);
            }
            el8 el8VarM2 = ml2.m(el8VarM, false, (String) null, (Function0) objO, 15);
            o11 o11Var = kd6.d;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode = Long.hashCode(((um5) kd2Var3).T);
            oq9 oq9VarL = kd2Var3.l();
            el8 el8VarA = rja.A(kd2Var3, el8VarM2);
            uc2.r0.getClass();
            kd2Var3.e0();
            boolean z3 = ((um5) kd2Var3).S;
            Function0 function3 = d67.T;
            if (z3) {
                kd2Var3.k(function3);
            } else {
                kd2Var3.n0();
            }
            q62 q62Var = e08.i;
            ep.P(kd2Var3, p68VarC, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(kd2Var3, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(kd2Var3, numValueOf, q62Var3);
            ep.N(kd2Var3);
            Function2 function4 = e08.g;
            ep.P(kd2Var3, el8VarA, function4);
            el8 el8VarM3 = bzb.m(n10.d0(bl8Var, 0.0f, ((ee3) kd2Var3.j(q9aVar4)).n0((((Context) kd2Var3.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 0.0f, 13), ((ee3) kd2Var3.j(q9aVar4)).n0((((Context) kd2Var3.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 103) / 375.0f), ((ee3) kd2Var3.j(q9aVar4)).n0((((Context) kd2Var3.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 83) / 375.0f));
            p68 p68VarC2 = ka1.c(o11Var, false);
            int iHashCode2 = Long.hashCode(((um5) kd2Var3).T);
            oq9 oq9VarL2 = kd2Var3.l();
            el8 el8VarA2 = rja.A(kd2Var3, el8VarM3);
            kd2Var3.e0();
            if (((um5) kd2Var3).S) {
                kd2Var3.k(function3);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, p68VarC2, q62Var);
            ep.P(kd2Var3, oq9VarL2, q62Var2);
            z8.v(iHashCode2, kd2Var3, q62Var3, kd2Var3);
            ep.P(kd2Var3, el8VarA2, function4);
            ux4 ux4Var = bzb.c;
            ka1.a(n10.r(ux4Var, rs7.l(y42.h(new k52[]{new k52(n10.d(4294632842L)), new k52(n10.d(4294967295L))})), i4b.a(((ee3) kd2Var3.j(q9aVar4)).n0((((Context) kd2Var3.j(q9aVar3)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f)), 4), kd2Var3, 0);
            ic4 ic4Var = km2.g;
            if (z) {
                kd2Var3.a0(299111677);
                androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_airdrop_check1, kd2Var3, 0);
                float fFloatValue2 = ((Number) u7cVarA2.getValue()).floatValue();
                el8 el8VarV = f0g.T(bl8Var, fFloatValue2, fFloatValue2).v(ux4Var);
                q9aVar = q9aVar3;
                function1 = function3;
                q9aVar2 = q9aVar4;
                function2 = function4;
                r4 = 0;
                n10.f(aVarE0, (String) null, el8VarV, (wl) null, ic4Var, 0.0f, (m52) null, kd2Var2, 24632, 104);
                kd2Var2.p(false);
            } else {
                r4 = 0;
                q9aVar = q9aVar3;
                q9aVar2 = q9aVar4;
                function2 = function4;
                function1 = function3;
                kd2Var2.a0(299500882);
                kd2Var2.p(false);
            }
            if (i != 0) {
                kd2Var2 = kd2Var3;
                if (i != 1) {
                    kd2Var2 = kd2Var3;
                    strL = gs7.l(kd2Var2, 1395142134, R.string.airdrop_type3, kd2Var2, r4);
                } else {
                    kd2Var2 = kd2Var3;
                    strL = gs7.l(kd2Var2, 1395139862, R.string.airdrop_type2, kd2Var2, r4);
                }
            } else {
                kd2Var2 = kd2Var3;
                kd2Var2 = kd2Var3;
                strL = gs7.l(kd2Var2, 1395137686, R.string.airdrop_type1, kd2Var2, r4);
            }
            kd2 kd2Var4 = kd2Var2;
            c6d.a(strL, bzb.e(wt6.g(n10.d0((el8) 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0362: INVOKE 
                  (r6v23 'strL' java.lang.String)
                  (wrap el8:0x032b: INVOKE 
                  (wrap el8:0x0325: INVOKE 
                  (wrap el8:0x031f: INVOKE 
                  (wrap el8:?: CAST (el8) (r1v5 ?? I:??[OBJECT, ARRAY]))
                  (0.0f float)
                  (wrap float:0x0313: INVOKE 
                  (wrap ee3:0x0311: CHECK_CAST (ee3) (wrap java.lang.Object:0x030d: INVOKE (r13v10 'kd2Var2' kd2), (r3v8 'q9aVar2' q9a) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:782)))
                  (wrap float:0x030b: ARITH (wrap int:0x0308: ARITH (wrap int:0x0306: IGET 
                  (wrap android.util.DisplayMetrics:0x0302: INVOKE 
                  (wrap android.content.res.Resources:0x02fe: INVOKE 
                  (wrap android.content.Context:0x02fc: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x02f8: INVOKE (r13v10 'kd2Var2' kd2), (r0v27 'q9aVar' q9a) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:761)))
                 VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:767))
                 VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:771))
                 A[WRAPPED] (LINE:775) android.util.DisplayMetrics.widthPixels int) * (45 int) A[WRAPPED] (LINE:777)) / (375.0f float) A[WRAPPED] (LINE:780))
                 INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:788))
                  (0.0f float)
                  (0.0f float)
                  (13 int)
                 STATIC call: n10.d0(el8, float, float, float, float, int):el8 A[WRAPPED] (LINE:800))
                 STATIC call: wt6.g(el8):el8 A[WRAPPED] (LINE:806))
                  (1.0f float)
                 STATIC call: bzb.e(el8, float):el8 A[WRAPPED] (LINE:812))
                  (wrap long:0x033a: INVOKE (4293958716L long) STATIC call: n10.d(long):long A[WRAPPED] (LINE:827))
                  (wrap rk0:?: CAST (rk0) (null rk0))
                  (wrap long:0x0331: INVOKE (r13v10 'kd2Var2' kd2), (12 int) STATIC call: n43.B(kd2, int):long A[WRAPPED] (LINE:818))
                  (wrap c95:?: CAST (c95) (null c95))
                  (wrap g95:?: CAST (g95) (null g95))
                  (0 long)
                  (wrap n3d:?: CAST (n3d) (null n3d))
                  (wrap h2d:0x0341: CONSTRUCTOR (3 int) A[WRAPPED] (LINE:834) call: h2d.<init>(int):void type: CONSTRUCTOR)
                  (0 long)
                  (0 int)
                  false
                  (0 int)
                  (0 int)
                  (wrap c7d:?: CAST (c7d) (null c7d))
                  (r26v1 'kd2Var4' kd2)
                  (384 int)
                  (0 int)
                  (261096 int)
                 STATIC call: c6d.a(java.lang.String, el8, long, rk0, long, c95, g95, long, n3d, h2d, long, int, boolean, int, int, c7d, kd2, int, int, int):void (LINE:867) in method: com.wooya.mobile.ui.family.dialog.TeamAirdropDialog.a7(int, boolean, kotlin.jvm.functions.Function0, kd2, int):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes5.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v5 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1343
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.family.dialog.TeamAirdropDialog.a7(int, boolean, kotlin.jvm.functions.Function0, kd2, int):void");
        }
    }