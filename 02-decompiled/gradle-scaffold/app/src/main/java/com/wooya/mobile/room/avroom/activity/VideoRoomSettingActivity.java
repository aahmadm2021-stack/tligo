package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.material3.g;
import androidx.compose.runtime.j;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.activity.BasePActivity;
import com.wooya.mobile.room.avroom.activity.VideoRoomSettingActivity;
import com.wooya.mobile.room.avroom.activity.viewmodel.a;
import com.wooya.mobile.room.avroom.dialog.room.RoomCoverChangeDialog;
import defpackage.ab;
import defpackage.da;
import defpackage.ebc;
import defpackage.gs7;
import defpackage.q50;
import defpackage.uwd;
import defpackage.vvb;
import defpackage.x6e;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h0;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Video Live Room (Camera / Stream)
 */

public final class VideoRoomSettingActivity extends BasePActivity {
    public static final /* synthetic */ int f = 0;
    public ab d;
    public com.wooya.mobile.room.avroom.activity.viewmodel.a e;

    public static final x6e u1(mw8 mw8Var) {
        return (x6e) mw8Var.getValue();
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public final void X0(String str, String str2) {
        str.getClass();
        com.wooya.mobile.room.avroom.activity.viewmodel.a aVar = this.e;
        if (aVar != null) {
            aVar.c(str);
        } else {
            Intrinsics.h("viewModel");
            throw null;
        }
    }

    public final boolean handleBack() {
        com.wooya.mobile.room.avroom.activity.viewmodel.a aVar = this.e;
        if (aVar == null) {
            Intrinsics.h("viewModel");
            throw null;
        }
        if (!aVar.a()) {
            return super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.handleBack();
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager == null) {
            return true;
        }
        dialogManager.l(getString(R.string.not_save_sure_exit), getString(R.string.confirm), getString(R.string.cancel), true, new rkc(this, 21));
        return true;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ab abVarInflate = ab.inflate(getLayoutInflater());
        abVarInflate.getClass();
        this.d = abVarInflate;
        setContentView(abVarInflate.getRoot());
        ab abVar = this.d;
        if (abVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar.b.setBackgroundColor(-1);
        ab abVar2 = this.d;
        if (abVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar2.b.setTitle(R.string.room_setting);
        ab abVar3 = this.d;
        if (abVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar3.b.setOnBackBtnListener(new View.OnClickListener() { // from class: w6e
            public final void onClick(View view) {
                VideoRoomSettingActivity videoRoomSettingActivity = this.a;
                a aVar = videoRoomSettingActivity.e;
                if (aVar == null) {
                    Intrinsics.h("viewModel");
                    throw null;
                }
                if (!aVar.a()) {
                    videoRoomSettingActivity.getOnBackPressedDispatcher().c();
                    return;
                }
                jm3 dialogManager = videoRoomSettingActivity.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.l(videoRoomSettingActivity.getString(R.string.not_save_sure_exit), videoRoomSettingActivity.getString(R.string.confirm), videoRoomSettingActivity.getString(R.string.cancel), true, new rkc(videoRoomSettingActivity, 21));
                }
            }
        });
        ab abVar4 = this.d;
        if (abVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar4.getRoot().setBackgroundColor(-1);
        ab abVar5 = this.d;
        if (abVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar5.a.setContent(new androidx.compose.runtime.internal.a(-1799291507, true, new ebc(this, 23)));
        a0 supportFragmentManager = getSupportFragmentManager();
        int i = RoomCoverChangeDialog.g;
        supportFragmentManager.g0("RoomCoverChangeDialog_RESULT", this, new uwd(this, 14));
    }

    public final void s1(final com.wooya.mobile.room.avroom.activity.viewmodel.a aVar, Function0 function0, kd2 kd2Var, int i) {
        final VideoRoomSettingActivity videoRoomSettingActivity;
        um5 um5Var;
        final int i2;
        Object obj;
        el8 el8Var;
        Function2 function2;
        q62 q62Var;
        Function2 function3;
        int i3;
        rs7 rs7Var;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(-411526192);
        int i4 = i | (um5Var2.h(aVar) ? 4 : 2) | (um5Var2.h(function0) ? 32 : 16) | (um5Var2.h(this) ? 256 : 128);
        if (um5Var2.R(i4 & 1, (i4 & 147) != 146)) {
            um5Var2.W();
            if ((i & 1) != 0 && !um5Var2.A()) {
                um5Var2.U();
            }
            um5Var2.q();
            mw8 mw8VarA = j.a(aVar.i, um5Var2);
            Object objO = um5Var2.O();
            rs7 rs7Var2 = id2.a;
            Object obj2 = objO;
            if (objO == rs7Var2) {
                np2 np2VarS = y00.s(EmptyCoroutineContext.INSTANCE, um5Var2);
                um5Var2.k0(np2VarS);
                obj2 = np2VarS;
            }
            final np2 np2Var = (np2) obj2;
            el8 el8Var2 = bl8.a;
            el8 el8VarD1 = a10.d1(bzb.d(el8Var2), a10.O0(um5Var2));
            s30 s30Var = y00.c;
            m11 m11Var = kd6.o;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var2, 0);
            int iHashCode = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY = um5Var2.y();
            el8 el8VarA = rja.A(um5Var2, el8VarD1);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean zC = um5Var2.C();
            kw3 kw3Var = d67.T;
            if (zC) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            q62 q62Var2 = e08.i;
            ep.P(um5Var2, k62VarA, q62Var2);
            Function2 function4 = e08.h;
            ep.P(um5Var2, oq9VarY, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var2, numValueOf, q62Var3);
            ep.N(um5Var2);
            Function2 function5 = e08.g;
            ep.P(um5Var2, el8VarA, function5);
            m11 m11Var2 = kd6.p;
            y16 y16Var = new y16(m11Var2);
            d84 d84Var = fp.b;
            float f2 = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarL = bzb.l(n10.d0(y16Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0(f2), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 103) / 375.0f));
            o11 o11Var = kd6.c;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode2 = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY2 = um5Var2.y();
            el8 el8VarA2 = rja.A(um5Var2, el8VarL);
            um5Var2.e0();
            if (um5Var2.C()) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC, q62Var2);
            ep.P(um5Var2, oq9VarY2, function4);
            z8.v(iHashCode2, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA2, function5);
            el8 el8VarD = zk3.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f, bzb.d(el8Var2));
            boolean zF = um5Var2.f(mw8VarA) | um5Var2.h(this);
            Object objO2 = um5Var2.O();
            Object obj3 = objO2;
            if (zF || objO2 == rs7Var2) {
                nka nkaVar = new nka(29, this, mw8VarA);
                um5Var2.k0(nkaVar);
                obj3 = nkaVar;
            }
            el8 el8VarM = ml2.m(el8VarD, false, (String) null, (Function0) obj3, 15);
            String str = u1(mw8VarA).a;
            kh8 kh8Var = km2.a;
            and.b(str, (String) null, el8VarM, kh8Var, (r52) null, um5Var2, 1572912, 1976);
            o11 o11Var2 = kd6.k;
            wa1 wa1Var = wa1.a;
            el8 el8VarL2 = bzb.l(wa1Var.a(el8Var2, o11Var2), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 29) / 375.0f));
            boolean z = (i4 & 112) == 32;
            Object objO3 = um5Var2.O();
            int i5 = 26;
            Object obj4 = objO3;
            if (z || objO3 == rs7Var2) {
                vvb vvbVar = new vvb(i5, function0);
                um5Var2.k0(vvbVar);
                obj4 = vvbVar;
            }
            n10.f(n10.e0(R.mipmap.ic_room_set_avatar_edit, um5Var2, 0), (String) null, ml2.m(el8VarL2, false, (String) null, (Function0) obj4, 15), (wl) null, kh8Var, 0.0f, (m52) null, um5Var2, 24632, 104);
            um5Var2.r();
            String strH = rja.H(um5Var2, R.string.room_set_title);
            el8 el8VarB0 = n10.b0(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 37) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2);
            long jD = n10.d(4282987786L);
            long jB = n43.B(um5Var2, 14);
            g95 g95Var = g95.g;
            c6d.a(strH, el8VarB0, jD, (rk0) null, jB, (c95) null, g95Var, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 1573248, 0, 262056);
            el8 el8VarT = n10.t(n10.d(4294111986L), zk3.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.f(n10.b0(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2))));
            n11 n11Var = kd6.m;
            t30 t30Var = y00.a;
            o4b o4bVarA = n4b.a(t30Var, n11Var, um5Var2, 48);
            int iHashCode3 = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY3 = um5Var2.y();
            el8 el8VarA3 = rja.A(um5Var2, el8VarT);
            um5Var2.e0();
            if (um5Var2.C()) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA, q62Var2);
            ep.P(um5Var2, oq9VarY3, function4);
            z8.v(iHashCode3, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA3, function5);
            el8 el8VarA4 = p4b.a(el8Var2, 1.0f);
            String str2 = u1(mw8VarA).b;
            String str3 = UiStateKt.toastDefault;
            String str4 = str2 == null ? UiStateKt.toastDefault : str2;
            long j = k52.f;
            y3d y3dVarC = g.c(j, j, 0L, n10.d(4294789182L), j, j, 0L, um5Var2, 2147477199);
            c7d c7dVar = new c7d(n10.d(4281545523L), n43.B(um5Var2, 12), (g95) null, 0L, 0L, (lpb) null, 0, 0L, (mx9) null, (ri7) null, 16777212);
            int i6 = (i4 & 14) ^ 6;
            final int i7 = 4;
            boolean z2 = (i6 > 4 && um5Var2.h(aVar)) || (i4 & 6) == 4;
            Object objO4 = um5Var2.O();
            Object obj5 = objO4;
            if (z2 || objO4 == rs7Var2) {
                Function1 function1 = new Function1() { // from class: v6e
                    public final Object invoke(Object obj6) {
                        int i8 = i7;
                        a aVar2 = aVar;
                        switch (i8) {
                            case 0:
                                String str5 = (String) obj6;
                                int i9 = VideoRoomSettingActivity.f;
                                str5.getClass();
                                if (str5.length() <= 200) {
                                    h0 h0Var = aVar2.h;
                                    h0Var.l((Object) null, x6e.a((x6e) h0Var.getValue(), null, null, str5, false, false, false, 251));
                                }
                                break;
                            case 1:
                                boolean zBooleanValue = ((Boolean) obj6).booleanValue();
                                int i10 = VideoRoomSettingActivity.f;
                                h0 h0Var2 = aVar2.h;
                                h0Var2.l((Object) null, x6e.a((x6e) h0Var2.getValue(), null, null, null, zBooleanValue, zBooleanValue, false, 207));
                                break;
                            case 2:
                                boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                                int i11 = VideoRoomSettingActivity.f;
                                h0 h0Var3 = aVar2.h;
                                if (((x6e) h0Var3.getValue()).d) {
                                    h0Var3.l((Object) null, x6e.a((x6e) h0Var3.getValue(), null, null, null, false, zBooleanValue2, false, 223));
                                } else {
                                    SingleToastUtil.showToast(R.string.room_open_screen_image_tip2);
                                }
                                break;
                            case 3:
                                boolean zBooleanValue3 = ((Boolean) obj6).booleanValue();
                                int i12 = VideoRoomSettingActivity.f;
                                h0 h0Var4 = aVar2.h;
                                h0Var4.l((Object) null, x6e.a((x6e) h0Var4.getValue(), null, null, null, false, false, zBooleanValue3, 191));
                                break;
                            default:
                                String str6 = (String) obj6;
                                int i13 = VideoRoomSettingActivity.f;
                                str6.getClass();
                                if (str6.length() <= 30) {
                                    h0 h0Var5 = aVar2.h;
                                    h0Var5.l((Object) null, x6e.a((x6e) h0Var5.getValue(), null, str6, null, false, false, false, 253));
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var2.k0(function1);
                obj5 = function1;
            }
            n09.l(str4, (Function1) obj5, el8VarA4, false, c7dVar, c03.e, (qvd) null, (zy6) null, (xy6) null, true, 1, 0, (ppb) null, y3dVarC, um5Var2, 12582912, 113246208, 3800920);
            String str5 = u1(mw8VarA).b;
            String strJ = z8.j(str5 != null ? str5.length() : 0, "/30");
            el8 el8VarD0 = n10.d0(el8Var2, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 11);
            long jB2 = n43.B(um5Var2, 12);
            String str6 = u1(mw8VarA).b;
            c6d.a(strJ, el8VarD0, (str6 == null || str6.length() != 30) ? n10.d(4288256409L) : n10.d(4294789182L), (rk0) null, jB2, (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 0, 0, 262120);
            um5Var2.r();
            c6d.a(rja.H(um5Var2, R.string.enter_room_tips), n10.b0(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2), n10.d(4282987786L), (rk0) null, n43.B(um5Var2, 14), (c95) null, g95Var, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 1573248, 0, 262056);
            el8 el8VarT2 = n10.t(n10.d(4294111986L), zk3.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, bzb.f(n10.b0(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2))));
            p68 p68VarC2 = ka1.c(o11Var, false);
            int iHashCode4 = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY4 = um5Var2.y();
            el8 el8VarA5 = rja.A(um5Var2, el8VarT2);
            um5Var2.e0();
            if (um5Var2.C()) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC2, q62Var2);
            ep.P(um5Var2, oq9VarY4, function4);
            z8.v(iHashCode4, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA5, function5);
            el8 el8VarD2 = n10.d0(bzb.f(bzb.h(el8Var2, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_CHIN) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 250) / 375.0f))), 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f), 7);
            String str7 = u1(mw8VarA).c;
            if (str7 != null) {
                str3 = str7;
            }
            y3d y3dVarC2 = g.c(j, j, 0L, n10.d(4294789182L), j, j, 0L, um5Var2, 2147477199);
            c7d c7dVar2 = new c7d(n10.d(4281545523L), n43.B(um5Var2, 12), (g95) null, 0L, 0L, (lpb) null, 5, 0L, (mx9) null, (ri7) null, 16744444);
            boolean z3 = (i6 > 4 && um5Var2.h(aVar)) || (i4 & 6) == 4;
            Object objO5 = um5Var2.O();
            Object obj6 = objO5;
            if (z3 || objO5 == rs7Var2) {
                final int i8 = 0;
                Function1 function6 = new Function1() { // from class: v6e
                    public final Object invoke(Object obj7) {
                        int i9 = i8;
                        a aVar2 = aVar;
                        switch (i9) {
                            case 0:
                                String str8 = (String) obj7;
                                int i10 = VideoRoomSettingActivity.f;
                                str8.getClass();
                                if (str8.length() <= 200) {
                                    h0 h0Var = aVar2.h;
                                    h0Var.l((Object) null, x6e.a((x6e) h0Var.getValue(), null, null, str8, false, false, false, 251));
                                }
                                break;
                            case 1:
                                boolean zBooleanValue = ((Boolean) obj7).booleanValue();
                                int i11 = VideoRoomSettingActivity.f;
                                h0 h0Var2 = aVar2.h;
                                h0Var2.l((Object) null, x6e.a((x6e) h0Var2.getValue(), null, null, null, zBooleanValue, zBooleanValue, false, 207));
                                break;
                            case 2:
                                boolean zBooleanValue2 = ((Boolean) obj7).booleanValue();
                                int i12 = VideoRoomSettingActivity.f;
                                h0 h0Var3 = aVar2.h;
                                if (((x6e) h0Var3.getValue()).d) {
                                    h0Var3.l((Object) null, x6e.a((x6e) h0Var3.getValue(), null, null, null, false, zBooleanValue2, false, 223));
                                } else {
                                    SingleToastUtil.showToast(R.string.room_open_screen_image_tip2);
                                }
                                break;
                            case 3:
                                boolean zBooleanValue3 = ((Boolean) obj7).booleanValue();
                                int i13 = VideoRoomSettingActivity.f;
                                h0 h0Var4 = aVar2.h;
                                h0Var4.l((Object) null, x6e.a((x6e) h0Var4.getValue(), null, null, null, false, false, zBooleanValue3, 191));
                                break;
                            default:
                                String str9 = (String) obj7;
                                int i14 = VideoRoomSettingActivity.f;
                                str9.getClass();
                                if (str9.length() <= 30) {
                                    h0 h0Var5 = aVar2.h;
                                    h0Var5.l((Object) null, x6e.a((x6e) h0Var5.getValue(), null, str9, null, false, false, false, 253));
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var2.k0(function6);
                obj6 = function6;
            }
            n09.l(str3, (Function1) obj6, el8VarD2, false, c7dVar2, c03.f, (qvd) null, (zy6) null, (xy6) null, false, 0, 0, (ppb) null, y3dVarC2, um5Var2, 12582912, 0, 4194136);
            String str8 = u1(mw8VarA).c;
            String strJ2 = z8.j(str8 != null ? str8.length() : 0, "/200");
            el8 el8VarD3 = n10.d0(wa1Var.a(el8Var2, o11Var2), 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 3);
            long jB3 = n43.B(um5Var2, 12);
            String str9 = u1(mw8VarA).c;
            c6d.a(strJ2, el8VarD3, (str9 == null || str9.length() != 200) ? n10.d(4288256409L) : n10.d(4294789182L), (rk0) null, jB3, (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 0, 0, 262120);
            um5Var2.r();
            el8 el8VarF = bzb.f(n10.b0(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2));
            o4b o4bVarA2 = n4b.a(t30Var, n11Var, um5Var2, 48);
            int iHashCode5 = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY5 = um5Var2.y();
            el8 el8VarA6 = rja.A(um5Var2, el8VarF);
            um5Var2.e0();
            if (um5Var2.C()) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA2, q62Var2);
            ep.P(um5Var2, oq9VarY5, function4);
            z8.v(iHashCode5, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA6, function5);
            c6d.a(rja.H(um5Var2, R.string.room_open_screen), p4b.a(el8Var2, 1.0f), n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            boolean z4 = u1(mw8VarA).d;
            boolean z5 = (i6 > 4 && um5Var2.h(aVar)) || (i4 & 6) == 4;
            Object objO6 = um5Var2.O();
            if (z5 || objO6 == rs7Var2) {
                i2 = 1;
                Function1 function7 = new Function1() { // from class: v6e
                    public final Object invoke(Object obj7) {
                        int i9 = i2;
                        a aVar2 = aVar;
                        switch (i9) {
                            case 0:
                                String str10 = (String) obj7;
                                int i10 = VideoRoomSettingActivity.f;
                                str10.getClass();
                                if (str10.length() <= 200) {
                                    h0 h0Var = aVar2.h;
                                    h0Var.l((Object) null, x6e.a((x6e) h0Var.getValue(), null, null, str10, false, false, false, 251));
                                }
                                break;
                            case 1:
                                boolean zBooleanValue = ((Boolean) obj7).booleanValue();
                                int i11 = VideoRoomSettingActivity.f;
                                h0 h0Var2 = aVar2.h;
                                h0Var2.l((Object) null, x6e.a((x6e) h0Var2.getValue(), null, null, null, zBooleanValue, zBooleanValue, false, 207));
                                break;
                            case 2:
                                boolean zBooleanValue2 = ((Boolean) obj7).booleanValue();
                                int i12 = VideoRoomSettingActivity.f;
                                h0 h0Var3 = aVar2.h;
                                if (((x6e) h0Var3.getValue()).d) {
                                    h0Var3.l((Object) null, x6e.a((x6e) h0Var3.getValue(), null, null, null, false, zBooleanValue2, false, 223));
                                } else {
                                    SingleToastUtil.showToast(R.string.room_open_screen_image_tip2);
                                }
                                break;
                            case 3:
                                boolean zBooleanValue3 = ((Boolean) obj7).booleanValue();
                                int i13 = VideoRoomSettingActivity.f;
                                h0 h0Var4 = aVar2.h;
                                h0Var4.l((Object) null, x6e.a((x6e) h0Var4.getValue(), null, null, null, false, false, zBooleanValue3, 191));
                                break;
                            default:
                                String str11 = (String) obj7;
                                int i14 = VideoRoomSettingActivity.f;
                                str11.getClass();
                                if (str11.length() <= 30) {
                                    h0 h0Var5 = aVar2.h;
                                    h0Var5.l((Object) null, x6e.a((x6e) h0Var5.getValue(), null, str11, null, false, false, false, 253));
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var2.k0(function7);
                obj = function7;
            } else {
                i2 = 1;
                obj = objO6;
            }
            int i9 = i2;
            q50.j(z4, (Function1) obj, null, false, 0.0f, 0.0f, 0L, 0L, 0L, 0.0f, 0.0f, rja.H(um5Var2, R.string.open_room_effect), rja.H(um5Var2, R.string.close_room_effect), null, 0L, 0.0f, 0.0f, 0, um5Var2, 0, 0, 255996);
            um5Var2.r();
            ka1.a(n10.t(n10.d(4293848814L), bzb.g(bzb.f(n10.b0(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2)), ((ee3) um5Var2.j(d84Var2)).n0((float) ((((double) ((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 0.5d) / 375.0d)))), um5Var2, 0);
            el8 el8VarF2 = bzb.f(n10.b0(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2));
            o4b o4bVarA3 = n4b.a(t30Var, n11Var, um5Var2, 48);
            int iHashCode6 = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY6 = um5Var2.y();
            el8 el8VarA7 = rja.A(um5Var2, el8VarF2);
            um5Var2.e0();
            if (um5Var2.C()) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA3, q62Var2);
            ep.P(um5Var2, oq9VarY6, function4);
            z8.v(iHashCode6, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA7, function5);
            el8 el8VarD4 = n10.d0(p4b.a(el8Var2, 1.0f), 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 11);
            k62 k62VarA2 = i62.a(s30Var, m11Var, um5Var2, 0);
            int iHashCode7 = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY7 = um5Var2.y();
            el8 el8VarA8 = rja.A(um5Var2, el8VarD4);
            um5Var2.e0();
            if (um5Var2.C()) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, k62VarA2, q62Var2);
            ep.P(um5Var2, oq9VarY7, function4);
            z8.v(iHashCode7, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA8, function5);
            c6d.a(rja.H(um5Var2, R.string.room_open_screen_image), (el8) null, n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
            c6d.a(rja.H(um5Var2, R.string.room_open_screen_image_tip1), n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), n10.d(4291611852L), (rk0) null, n43.B(um5Var2, 11), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            um5Var2.r();
            boolean z6 = u1(mw8VarA).e;
            int i10 = ((i6 <= 4 || !um5Var2.h(aVar)) && (i4 & 6) != 4) ? 0 : i9;
            Object objO7 = um5Var2.O();
            Object obj7 = objO7;
            if (i10 != 0 || objO7 == rs7Var2) {
                final int i11 = 2;
                Function1 function8 = new Function1() { // from class: v6e
                    public final Object invoke(Object obj8) {
                        int i12 = i11;
                        a aVar2 = aVar;
                        switch (i12) {
                            case 0:
                                String str10 = (String) obj8;
                                int i13 = VideoRoomSettingActivity.f;
                                str10.getClass();
                                if (str10.length() <= 200) {
                                    h0 h0Var = aVar2.h;
                                    h0Var.l((Object) null, x6e.a((x6e) h0Var.getValue(), null, null, str10, false, false, false, 251));
                                }
                                break;
                            case 1:
                                boolean zBooleanValue = ((Boolean) obj8).booleanValue();
                                int i14 = VideoRoomSettingActivity.f;
                                h0 h0Var2 = aVar2.h;
                                h0Var2.l((Object) null, x6e.a((x6e) h0Var2.getValue(), null, null, null, zBooleanValue, zBooleanValue, false, 207));
                                break;
                            case 2:
                                boolean zBooleanValue2 = ((Boolean) obj8).booleanValue();
                                int i15 = VideoRoomSettingActivity.f;
                                h0 h0Var3 = aVar2.h;
                                if (((x6e) h0Var3.getValue()).d) {
                                    h0Var3.l((Object) null, x6e.a((x6e) h0Var3.getValue(), null, null, null, false, zBooleanValue2, false, 223));
                                } else {
                                    SingleToastUtil.showToast(R.string.room_open_screen_image_tip2);
                                }
                                break;
                            case 3:
                                boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                                int i16 = VideoRoomSettingActivity.f;
                                h0 h0Var4 = aVar2.h;
                                h0Var4.l((Object) null, x6e.a((x6e) h0Var4.getValue(), null, null, null, false, false, zBooleanValue3, 191));
                                break;
                            default:
                                String str11 = (String) obj8;
                                int i17 = VideoRoomSettingActivity.f;
                                str11.getClass();
                                if (str11.length() <= 30) {
                                    h0 h0Var5 = aVar2.h;
                                    h0Var5.l((Object) null, x6e.a((x6e) h0Var5.getValue(), null, str11, null, false, false, false, 253));
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var2.k0(function8);
                obj7 = function8;
            }
            q50.j(z6, (Function1) obj7, null, false, 0.0f, 0.0f, 0L, 0L, 0L, 0.0f, 0.0f, rja.H(um5Var2, R.string.open_room_effect), rja.H(um5Var2, R.string.close_room_effect), null, 0L, 0.0f, 0.0f, 0, um5Var2, 0, 0, 255996);
            um5 um5Var3 = um5Var2;
            um5Var3.r();
            if (u1(mw8VarA).g) {
                um5Var3.a0(-930133968);
                ka1.a(n10.t(n10.d(4293848814L), bzb.g(bzb.f(n10.b0(n10.d0(el8Var2, 0.0f, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2)), ((ee3) um5Var3.j(d84Var2)).n0((float) ((((double) ((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 0.5d) / 375.0d)))), um5Var3, 0);
                el8 el8VarF3 = bzb.f(n10.b0(n10.d0(el8Var2, 0.0f, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2));
                o4b o4bVarA4 = n4b.a(t30Var, n11Var, um5Var3, 48);
                int iHashCode8 = Long.hashCode(t23.p(um5Var3));
                oq9 oq9VarY8 = um5Var3.y();
                el8 el8VarA9 = rja.A(um5Var3, el8VarF3);
                um5Var3.e0();
                if (um5Var3.C()) {
                    um5Var3.k(kw3Var);
                } else {
                    um5Var3.n0();
                }
                ep.P(um5Var3, o4bVarA4, q62Var2);
                ep.P(um5Var3, oq9VarY8, function4);
                z8.v(iHashCode8, um5Var3, q62Var3, um5Var3);
                ep.P(um5Var3, el8VarA9, function5);
                el8 el8VarD5 = n10.d0(p4b.a(el8Var2, 1.0f), 0.0f, 0.0f, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 11);
                k62 k62VarA3 = i62.a(s30Var, m11Var, um5Var3, 0);
                int iHashCode9 = Long.hashCode(t23.p(um5Var3));
                oq9 oq9VarY9 = um5Var3.y();
                el8 el8VarA10 = rja.A(um5Var3, el8VarD5);
                um5Var3.e0();
                if (um5Var3.C()) {
                    um5Var3.k(kw3Var);
                } else {
                    um5Var3.n0();
                }
                ep.P(um5Var3, k62VarA3, q62Var2);
                ep.P(um5Var3, oq9VarY9, function4);
                z8.v(iHashCode9, um5Var3, q62Var3, um5Var3);
                ep.P(um5Var3, el8VarA10, function5);
                function3 = function5;
                c6d.a(rja.H(um5Var3, R.string.room_screen_recording), (el8) null, n10.d(4281545523L), (rk0) null, n43.B(um5Var3, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var3, 384, 0, 262122);
                q62Var = q62Var3;
                el8Var = el8Var2;
                c6d.a(rja.H(um5Var3, R.string.room_screen_recording_tip), n10.d0(el8Var2, 0.0f, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), n10.d(4291611852L), (rk0) null, n43.B(um5Var3, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var3, 384, 0, 262120);
                um5Var3.r();
                boolean z7 = u1(mw8VarA).f;
                int i12 = ((i6 <= 4 || !um5Var3.h(aVar)) && (i4 & 6) != 4) ? 0 : i9;
                Object objO8 = um5Var3.O();
                Object obj8 = objO8;
                if (i12 != 0 || objO8 == rs7Var2) {
                    final int i13 = 3;
                    Function1 function9 = new Function1() { // from class: v6e
                        public final Object invoke(Object obj9) {
                            int i14 = i13;
                            a aVar2 = aVar;
                            switch (i14) {
                                case 0:
                                    String str10 = (String) obj9;
                                    int i15 = VideoRoomSettingActivity.f;
                                    str10.getClass();
                                    if (str10.length() <= 200) {
                                        h0 h0Var = aVar2.h;
                                        h0Var.l((Object) null, x6e.a((x6e) h0Var.getValue(), null, null, str10, false, false, false, 251));
                                    }
                                    break;
                                case 1:
                                    boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                                    int i16 = VideoRoomSettingActivity.f;
                                    h0 h0Var2 = aVar2.h;
                                    h0Var2.l((Object) null, x6e.a((x6e) h0Var2.getValue(), null, null, null, zBooleanValue, zBooleanValue, false, 207));
                                    break;
                                case 2:
                                    boolean zBooleanValue2 = ((Boolean) obj9).booleanValue();
                                    int i17 = VideoRoomSettingActivity.f;
                                    h0 h0Var3 = aVar2.h;
                                    if (((x6e) h0Var3.getValue()).d) {
                                        h0Var3.l((Object) null, x6e.a((x6e) h0Var3.getValue(), null, null, null, false, zBooleanValue2, false, 223));
                                    } else {
                                        SingleToastUtil.showToast(R.string.room_open_screen_image_tip2);
                                    }
                                    break;
                                case 3:
                                    boolean zBooleanValue3 = ((Boolean) obj9).booleanValue();
                                    int i18 = VideoRoomSettingActivity.f;
                                    h0 h0Var4 = aVar2.h;
                                    h0Var4.l((Object) null, x6e.a((x6e) h0Var4.getValue(), null, null, null, false, false, zBooleanValue3, 191));
                                    break;
                                default:
                                    String str11 = (String) obj9;
                                    int i19 = VideoRoomSettingActivity.f;
                                    str11.getClass();
                                    if (str11.length() <= 30) {
                                        h0 h0Var5 = aVar2.h;
                                        h0Var5.l((Object) null, x6e.a((x6e) h0Var5.getValue(), null, str11, null, false, false, false, 253));
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    um5Var3.k0(function9);
                    obj8 = function9;
                }
                function2 = function4;
                i3 = i6;
                rs7Var = rs7Var2;
                q50.j(z7, (Function1) obj8, null, false, 0.0f, 0.0f, 0L, 0L, 0L, 0.0f, 0.0f, rja.H(um5Var3, R.string.open_room_effect), rja.H(um5Var3, R.string.close_room_effect), null, 0L, 0.0f, 0.0f, 0, um5Var3, 0, 0, 255996);
                um5Var3 = um5Var3;
                um5Var3.r();
                um5Var3.s();
            } else {
                el8Var = el8Var2;
                function2 = function4;
                q62Var = q62Var3;
                function3 = function5;
                i3 = i6;
                rs7Var = rs7Var2;
                um5Var3.a0(-928431076);
                um5Var3.s();
            }
            j6f.d(um5Var3, l62.a(bzb.g(el8Var, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f))));
            el8 el8VarB1 = n10.b0(gs7.e(new k52[]{k52.a(n10.d(4294931026L)), k52.a(n10.d(4294857310L))}, zk3.d((ee3) um5Var3.j(d84Var2), (((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, bzb.g(bzb.f(n10.d0(new y16(m11Var2), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f), 0.0f, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 41) / 375.0f), 2)), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), null, 6), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f), 0.0f, 2);
            boolean zH = um5Var3.h(np2Var);
            int i14 = ((i3 <= 4 || !um5Var3.h(aVar)) && (i4 & 6) != 4) ? 0 : i9;
            videoRoomSettingActivity = this;
            int i15 = (zH ? 1 : 0) | i14 | (um5Var3.h(videoRoomSettingActivity) ? 1 : 0);
            Object objO9 = um5Var3.O();
            Object obj9 = objO9;
            if (i15 != 0 || objO9 == rs7Var) {
                Function0 function10 = new Function0() { // from class: com.wooya.mobile.room.avroom.activity.b
                    public final Object invoke() {
                        int i16 = VideoRoomSettingActivity.f;
                        CoroutineScopeExtKt.launchIo$default(np2Var, (dp2) null, new VideoRoomSettingActivity$VideoRoomSettingScreen$2$7$1$1(aVar, videoRoomSettingActivity, null), 1, (Object) null);
                        return Unit.a;
                    }
                };
                um5Var3.k0(function10);
                obj9 = function10;
            }
            el8 el8VarM2 = ml2.m(el8VarB1, false, (String) null, (Function0) obj9, 15);
            p68 p68VarC3 = ka1.c(kd6.g, false);
            int iHashCode10 = Long.hashCode(t23.p(um5Var3));
            oq9 oq9VarY10 = um5Var3.y();
            el8 el8VarA11 = rja.A(um5Var3, el8VarM2);
            um5Var3.e0();
            if (um5Var3.C()) {
                um5Var3.k(kw3Var);
            } else {
                um5Var3.n0();
            }
            ep.P(um5Var3, p68VarC3, q62Var2);
            ep.P(um5Var3, oq9VarY10, function2);
            z8.v(iHashCode10, um5Var3, q62Var, um5Var3);
            ep.P(um5Var3, el8VarA11, function3);
            um5Var = um5Var3;
            c6d.a(rja.H(um5Var3, R.string.save), wt6.g(el8Var), k52.c, (rk0) null, n43.B(um5Var3, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            um5Var.r();
            um5Var.r();
        } else {
            videoRoomSettingActivity = this;
            um5Var = um5Var2;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.e(new da(i, 19, videoRoomSettingActivity, aVar, function0));
        }
    }

    @Override // com.wooya.mobile.base.activity.BasePActivity, com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}