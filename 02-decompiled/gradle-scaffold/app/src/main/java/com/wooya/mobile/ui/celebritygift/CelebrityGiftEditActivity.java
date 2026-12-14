package com.wooya.mobile.ui.celebritygift;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.j;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.celebritygift.CelebrityGiftDetailBean;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.activity.BasePActivity;
import com.wooya.mobile.ui.celebritygift.CelebrityGiftEditActivity;
import defpackage.bl;
import defpackage.cv1;
import defpackage.dv1;
import defpackage.ev1;
import defpackage.gs7;
import defpackage.i43;
import defpackage.kb;
import defpackage.kr0;
import defpackage.lzb;
import defpackage.ou1;
import defpackage.pq3;
import defpackage.pu1;
import defpackage.qu1;
import defpackage.ru1;
import defpackage.uu1;
import defpackage.vu1;
import io.agora.rtc2.internal.AudioRoutingController;
import io.agora.rtc2.internal.Marshallable;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.d;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: celebritygift, CelebrityGiftDetailBean, CelebrityGiftEditActivity, celebrityGiftEditActivity
 */

public final class CelebrityGiftEditActivity extends BasePActivity {
    public static final /* synthetic */ int l = 0;
    public String d;
    public com.wooya.mobile.ui.celebritygift.model.a e;
    public int f;
    public final ta7 g = kotlin.a.b(new pu1(this, 3));
    public final ta7 h = kotlin.a.b(new pu1(this, 4));
    public final ta7 i;
    public final ug j;
    public final ug k;

        @m43(c = "com.wooya.mobile.ui.celebritygift.CelebrityGiftEditActivity$onCreate$2", f = "CelebrityGiftEditActivity.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        int label;

        public AnonymousClass2(in2<? super AnonymousClass2> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            return CelebrityGiftEditActivity.this.new AnonymousClass2(in2Var);
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            File[] fileArrListFiles;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                l10.k("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            File file = new File(CelebrityGiftEditActivity.this.d);
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        file2.delete();
                    }
                }
            }
            file.mkdirs();
            return Unit.a;
        }
    }

    public CelebrityGiftEditActivity() {
        int i = 5;
        this.i = kotlin.a.b(new pu1(this, i));
        final int i2 = 1;
        this.j = registerForActivityResult(new tg(1), new qu1(this, i));
        final int i3 = 0;
        this.k = registerForActivityResult(new tg(1), new kg(this) { // from class: com.wooya.mobile.ui.celebritygift.b
            public final /* synthetic */ CelebrityGiftEditActivity b;

            {
                this.b = this;
            }

            public final void b(Object obj) {
                Intent data;
                Uri data2;
                int i4 = i3;
                CelebrityGiftEditActivity celebrityGiftEditActivity = this.b;
                jg jgVar = (jg) obj;
                switch (i4) {
                    case 0:
                        int i5 = CelebrityGiftEditActivity.l;
                        jgVar.getClass();
                        if (jgVar.getResultCode() == -1) {
                            Intent data3 = jgVar.getData();
                            Serializable serializableExtra = data3 != null ? data3.getSerializableExtra("data") : null;
                            LocalMusicInfo localMusicInfo = serializableExtra instanceof LocalMusicInfo ? (LocalMusicInfo) serializableExtra : null;
                            if (localMusicInfo != null) {
                                celebrityGiftEditActivity.getDialogManager().p();
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$checkVoice$1(localMusicInfo, celebrityGiftEditActivity, null), 1, (Object) null);
                            }
                        }
                        break;
                    default:
                        int i6 = CelebrityGiftEditActivity.l;
                        jgVar.getClass();
                        if (jgVar.getResultCode() == -1 && (data = jgVar.getData()) != null && (data2 = data.getData()) != null) {
                            celebrityGiftEditActivity.getDialogManager().p();
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$checkVoice$2(celebrityGiftEditActivity, data2, null), 1, (Object) null);
                            break;
                        }
                        break;
                }
            }
        });
        registerForActivityResult(new tg(1), new kg(this) { // from class: com.wooya.mobile.ui.celebritygift.b
            public final /* synthetic */ CelebrityGiftEditActivity b;

            {
                this.b = this;
            }

            public final void b(Object obj) {
                Intent data;
                Uri data2;
                int i4 = i2;
                CelebrityGiftEditActivity celebrityGiftEditActivity = this.b;
                jg jgVar = (jg) obj;
                switch (i4) {
                    case 0:
                        int i5 = CelebrityGiftEditActivity.l;
                        jgVar.getClass();
                        if (jgVar.getResultCode() == -1) {
                            Intent data3 = jgVar.getData();
                            Serializable serializableExtra = data3 != null ? data3.getSerializableExtra("data") : null;
                            LocalMusicInfo localMusicInfo = serializableExtra instanceof LocalMusicInfo ? (LocalMusicInfo) serializableExtra : null;
                            if (localMusicInfo != null) {
                                celebrityGiftEditActivity.getDialogManager().p();
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$checkVoice$1(localMusicInfo, celebrityGiftEditActivity, null), 1, (Object) null);
                            }
                        }
                        break;
                    default:
                        int i6 = CelebrityGiftEditActivity.l;
                        jgVar.getClass();
                        if (jgVar.getResultCode() == -1 && (data = jgVar.getData()) != null && (data2 = data.getData()) != null) {
                            celebrityGiftEditActivity.getDialogManager().p();
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$checkVoice$2(celebrityGiftEditActivity, data2, null), 1, (Object) null);
                            break;
                        }
                        break;
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    public final void B1(dv1 dv1Var, ev1 ev1Var, boolean z, Function0 function0, Function0 function1, Function0 function2, kd2 kd2Var, int i) {
        int i2;
        boolean z2;
        Function0 function3;
        kd2 kd2Var2;
        boolean z3;
        kd2 kd2Var3 = (um5) kd2Var;
        kd2Var3.c0(-1982388294);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? kd2Var3.f(dv1Var) : kd2Var3.h(dv1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? kd2Var3.f(ev1Var) : kd2Var3.h(ev1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z2 = z;
            i2 |= kd2Var3.g(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i & 3072) == 0) {
            i2 |= kd2Var3.h(function0) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL;
        }
        if ((i & 24576) == 0) {
            i2 |= kd2Var3.h(function1) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE;
        }
        if ((196608 & i) == 0) {
            function3 = function2;
            i2 |= kd2Var3.h(function3) ? 131072 : 65536;
        } else {
            function3 = function2;
        }
        if (kd2Var3.R(i2 & 1, (74899 & i2) != 74898)) {
            if ((dv1Var != null ? dv1Var.getLocalUrl() : null) == null) {
                z3 = (dv1Var != null ? dv1Var.getLastOnlieUrl() : null) != null;
            }
            kd2Var2 = kd2Var3;
            androidx.compose.animation.a.b(Boolean.valueOf(z3), (el8) null, (Function1) null, (wl) null, "image content", (Function1) null, t23.A(1002670359, new uu1(z2, function3, dv1Var, ev1Var, function1, function0), kd2Var3), kd2Var2, 1597440, 46);
        } else {
            kd2Var2 = kd2Var3;
            kd2Var2.U();
        }
        wga wgaVarT = kd2Var2.t();
        if (wgaVarT != null) {
            wgaVarT.d = new vu1(this, dv1Var, ev1Var, z, function0, function1, function2, i);
        }
    }

    public final void G1(final boolean z, final Function0 function0, Function0 function1, final String str, final long j, final long j2, kd2 kd2Var, final int i) {
        um5 um5Var;
        Function0 function2;
        String strL;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(-404224922);
        int i2 = i | (um5Var2.g(z) ? 4 : 2) | (um5Var2.h(function0) ? 32 : 16) | (um5Var2.h(function1) ? 256 : 128) | (um5Var2.f(str) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL) | (um5Var2.e(j) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE) | (um5Var2.e(j2) ? 131072 : 65536) | (um5Var2.h(this) ? 1048576 : 524288);
        if (um5Var2.R(i2 & 1, (599187 & i2) != 599186)) {
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 51) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarS = n10.s(zk3.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.g(el8VarE, ((ee3) um5Var2.j(d84Var2)).n0(f))), n10.d(4294506744L), n43.h);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            el8 el8VarA = rja.A(um5Var2, el8VarS);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean z2 = um5Var2.S;
            kw3 kw3Var = d67.T;
            if (z2) {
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
            el8 el8VarE2 = bzb.e(bl8Var, 1.0f);
            t30 t30Var = y00.a;
            n11 n11Var = kd6.l;
            o4b o4bVarA = n4b.a(t30Var, n11Var, um5Var2, 0);
            int iHashCode2 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL2 = um5Var2.l();
            el8 el8VarA2 = rja.A(um5Var2, el8VarE2);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA, q62Var);
            ep.P(um5Var2, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA2, q62Var4);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(z ? R.mipmap.ic_cb_gift_create_voice_pause : R.mipmap.ic_cb_gift_create_voice_play, um5Var2, 0);
            el8 el8VarV = bzb.l(n10.d0(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 0.0f, 14), 32.0f).v(new l2e(kd6.m));
            boolean z3 = (i2 & 112) == 32;
            Object objO = um5Var2.O();
            Object obj = id2.a;
            if (z3 || objO == obj) {
                objO = new kb(20, function0);
                um5Var2.k0(objO);
            }
            el8 el8VarM = ml2.m(el8VarV, false, (String) null, (Function0) objO, 15);
            ic4 ic4Var = km2.g;
            n10.f(aVarE0, "Play", el8VarM, (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 24632, 104);
            el8 el8VarB0 = n10.b0(p4b.a(bzb.b(bl8Var, 1.0f), 1.0f), 14.0f, 0.0f, 2);
            k62 k62VarA = i62.a(y00.c, kd6.o, um5Var2, 0);
            int iHashCode3 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL3 = um5Var2.l();
            el8 el8VarA3 = rja.A(um5Var2, el8VarB0);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, k62VarA, q62Var);
            ep.P(um5Var2, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA3, q62Var4);
            if (str == null) {
                strL = gs7.l(um5Var2, -1183875516, R.string.music, um5Var2, false);
            } else {
                um5Var2.a0(-1183875764);
                um5Var2.p(false);
                strL = str;
            }
            c6d.a(strL, n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13), n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            j6f.d(um5Var2, bzb.g(bl8Var, 4.0f));
            u1(j > 0 ? j2 / j : 0.0f, um5Var2, (i2 >> 15) & 112);
            j6f.d(um5Var2, bzb.g(bl8Var, 2.0f));
            el8 el8VarE3 = bzb.e(bl8Var, 1.0f);
            o4b o4bVarA2 = n4b.a(y00.f, n11Var, um5Var2, 6);
            int iHashCode4 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL4 = um5Var2.l();
            el8 el8VarA4 = rja.A(um5Var2, el8VarE3);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(kw3Var);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA2, q62Var);
            ep.P(um5Var2, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA4, q62Var4);
            String strSecToTime = TimeUtils.secToTime((int) (j2 / 1000));
            strSecToTime.getClass();
            c6d.a(strSecToTime, (el8) null, n10.d(4285022529L), (rk0) null, n43.B(um5Var2, 8), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
            String strSecToTime2 = TimeUtils.secToTime((int) (j / 1000));
            strSecToTime2.getClass();
            c6d.a(strSecToTime2, (el8) null, n10.d(4285022529L), (rk0) null, n43.B(um5Var2, 8), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
            z8.x(um5Var2, true, true, true);
            androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(R.mipmap.ic_cb_gift_create_image_delete, um5Var2, 0);
            el8 el8VarA5 = wa1.a.a(bzb.l(bl8Var, 22.0f), kd6.e);
            boolean z4 = (i2 & 896) == 256;
            Object objO2 = um5Var2.O();
            if (z4 || objO2 == obj) {
                function2 = function1;
                objO2 = new kb(21, function2);
                um5Var2.k0(objO2);
            } else {
                function2 = function1;
            }
            n10.f(aVarE1, "Play", ml2.m(el8VarA5, false, (String) null, (Function0) objO2, 15), (wl) null, ic4Var, 0.0f, (m52) null, um5Var2, 24632, 104);
            um5Var = um5Var2;
            um5Var.p(true);
        } else {
            um5Var = um5Var2;
            function2 = function1;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            final Function0 function3 = function2;
            wgaVarT.d = new Function2(z, function0, function3, str, j, j2, i) { // from class: su1
                public final /* synthetic */ boolean b;
                public final /* synthetic */ Function0 c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ String e;
                public final /* synthetic */ long f;
                public final /* synthetic */ long g;

                public final Object invoke(Object obj2, Object obj3) {
                    kd2 kd2Var2 = (kd2) obj2;
                    ((Integer) obj3).getClass();
                    int i3 = CelebrityGiftEditActivity.l;
                    this.a.G1(this.b, this.c, this.d, this.e, this.f, this.g, kd2Var2, hda.X(1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public final void L1(String str, el8 el8Var, boolean z, kd2 kd2Var, int i, int i2) {
        int i3;
        el8 el8Var2;
        boolean z2;
        boolean z3;
        kd2 kd2Var2;
        boolean z4;
        wga wgaVarT;
        ew ewVar;
        int iF;
        kd2 kd2Var3 = (um5) kd2Var;
        kd2Var3.c0(-943649986);
        if ((i & 6) == 0) {
            i3 = (kd2Var3.f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            el8Var2 = el8Var;
            i3 |= kd2Var3.f(el8Var2) ? 32 : 16;
        } else {
            el8Var2 = el8Var;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= kd2Var3.g(z2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (kd2Var3.R(i3 & 1, z3)) {
                if (i4 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                ewVar = new ew();
                ewVar.b(str);
                if (z4) {
                    iF = ewVar.f(new h4c(n10.d(4294789182L), 0L, (g95) null, (c95) null, (d95) null, (h85) null, (String) null, 0L, (mz0) null, (s5d) null, (qr7) null, 0L, (n3d) null, (lpb) null, 65534));
                    try {
                        ewVar.b("*");
                        Unit unit = Unit.a;
                        ewVar.e(iF);
                    } catch (Throwable th) {
                        ewVar.e(iF);
                        throw th;
                    }
                }
                kd2Var2 = kd2Var3;
                c6d.b(ewVar.g(), el8Var2, n10.d(4282987786L), n43.B(kd2Var3, 14), g95.g, 0L, (h2d) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (c7d) null, kd2Var2, (i3 & 112) | 1573248, 0, 524200);
            } else {
                kd2Var2 = kd2Var3;
                kd2Var2.U();
                z4 = z2;
            }
            wgaVarT = kd2Var2.t();
            if (wgaVarT != null) {
                wgaVarT.d = new ru1(this, str, el8Var, z4, i, i2);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i3 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (kd2Var3.R(i3 & 1, z3)) {
            if (i4 != 0) {
                z4 = true;
            } else {
                z4 = z2;
            }
            ewVar = new ew();
            ewVar.b(str);
            if (z4) {
                iF = ewVar.f(new h4c(n10.d(4294789182L), 0L, (g95) null, (c95) null, (d95) null, (h85) null, (String) null, 0L, (mz0) null, (s5d) null, (qr7) null, 0L, (n3d) null, (lpb) null, 65534));
                ewVar.b("*");
                Unit unit2 = Unit.a;
                ewVar.e(iF);
            }
            kd2Var2 = kd2Var3;
            c6d.b(ewVar.g(), el8Var2, n10.d(4282987786L), n43.B(kd2Var3, 14), g95.g, 0L, (h2d) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (c7d) null, kd2Var2, (i3 & 112) | 1573248, 0, 524200);
        } else {
            kd2Var2 = kd2Var3;
            kd2Var2.U();
            z4 = z2;
        }
        wgaVarT = kd2Var2.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ru1(this, str, el8Var, z4, i, i2);
        }
    }

    public final CelebrityGiftDetailBean M1() {
        return (CelebrityGiftDetailBean) this.h.getValue();
    }

    public final int P1() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final void Q1(int i) {
        cv1 cv1Var;
        q2c q2cVar;
        if (P1() == 2) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Click_Add_Image_1780);
        } else {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Click_Add_Image_1780);
        }
        if (i >= 0) {
            this.f = i;
        } else {
            com.wooya.mobile.ui.celebritygift.model.a aVar = this.e;
            this.f = (aVar == null || (cv1Var = (cv1) aVar.b.a.getValue()) == null || (q2cVar = cv1Var.a) == null) ? 0 : q2cVar.size();
        }
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new te1(getString(R.string.take_pic_upload), new qu1(this, 3)));
        arrayList.add(new te1(getString(R.string.local_album), new qu1(this, 4)));
        getDialogManager().h(arrayList, new te1(getString(R.string.cancel), new rt1(1)));
    }

    public final void S1(boolean z) {
        Uri uriFromFile = Uri.fromFile(getTakePhotoTempFile());
        getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
        if (z) {
            getTakePhotoImpl().onPickFromGalleryWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(false).create());
        } else {
            getTakePhotoImpl().onPickFromCapture(uriFromFile);
        }
        getDialogManager().p();
    }

    public final boolean handleBack() {
        com.wooya.mobile.ui.celebritygift.model.a aVar = this.e;
        if (aVar == null || !aVar.c()) {
            return super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.handleBack();
        }
        getDialogManager().m(getString(R.string.back_will_not_save), true, new qu1(this, 0));
        return true;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kb2.a(this, new androidx.compose.runtime.internal.a(562649301, true, new bl(this, 27)));
        this.d = ric.D(BaseApplication.INSTANCE.getApp().getCacheDir().getAbsolutePath(), File.separator, "celebrity_gift");
        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new AnonymousClass2(null), 1, (Object) null);
        List vggUrlArrays = M1().getVggUrlArrays();
        if (vggUrlArrays != null) {
            int i = 0;
            for (Object obj : vggUrlArrays) {
                int i2 = i + 1;
                if (i < 0) {
                    y42.n();
                    throw null;
                }
                String str = (String) obj;
                if (str != null && str.length() != 0) {
                    CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new CelebrityGiftEditActivity$initSvgaInfo$1$1(str, this, i, null), 1, (Object) null);
                }
                i = i2;
            }
        }
        String originalVoiceUrl = M1().getOriginalVoiceUrl();
        if (originalVoiceUrl == null || originalVoiceUrl.length() == 0 || M1().getStatus() == 4) {
            return;
        }
        com.tongdaxing.download.core.a aVar = com.tongdaxing.download.core.a.a;
        n22 n22VarV = d60.v(AppViewModel.Companion.get());
        String originalVoiceUrl2 = M1().getOriginalVoiceUrl();
        String str2 = originalVoiceUrl2 == null ? UiStateKt.toastDefault : originalVoiceUrl2;
        String str3 = this.d;
        com.tongdaxing.download.core.a.b(n22VarV, 1, str2, str3 == null ? UiStateKt.toastDefault : str3, (String) null, new c(this));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0984  */
    /* JADX WARN: Code duplicated, block: B:103:0x0a93  */
    /* JADX WARN: Code duplicated, block: B:105:0x0a99  */
    /* JADX WARN: Code duplicated, block: B:111:0x0aab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:115:0x0ad8  */
    /* JADX WARN: Code duplicated, block: B:116:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:45:0x0195  */
    /* JADX WARN: Code duplicated, block: B:51:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:54:0x0383  */
    /* JADX WARN: Code duplicated, block: B:56:0x0389  */
    /* JADX WARN: Code duplicated, block: B:59:0x0490  */
    /* JADX WARN: Code duplicated, block: B:60:0x0494  */
    /* JADX WARN: Code duplicated, block: B:72:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:75:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x089b  */
    /* JADX WARN: Code duplicated, block: B:80:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x0942  */
    /* JADX WARN: Code duplicated, block: B:94:0x0947  */
    /* JADX WARN: Code duplicated, block: B:95:0x094a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0980  */
    public final void s1(com.wooya.mobile.ui.celebritygift.model.a aVar, kd2 kd2Var, int i) {
        um5 um5Var;
        final com.wooya.mobile.ui.celebritygift.model.a aVar2;
        int i2;
        boolean z;
        boolean zH;
        Object objO;
        Object obj;
        int i3;
        boolean zH2;
        Object objO2;
        int i4;
        boolean zF;
        Object objO3;
        boolean z2;
        Function0 function0;
        boolean zH3;
        Object objO4;
        Object obj2;
        Function0 function1;
        boolean zH4;
        Object objO5;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(-105846986);
        int i5 = i | (um5Var2.h(aVar) ? 4 : 2) | (um5Var2.h(this) ? 32 : 16);
        if (um5Var2.R(i5 & 1, (i5 & 19) != 18)) {
            um5Var2.W();
            if ((i & 1) != 0 && !um5Var2.A()) {
                um5Var2.U();
            }
            um5Var2.q();
            mw8 mw8VarA = j.a(aVar.b, um5Var2);
            ux4 ux4Var = bzb.c;
            s30 s30Var = y00.c;
            m11 m11Var = kd6.o;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var2, 0);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            el8 el8VarA = rja.A(um5Var2, ux4Var);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean z3 = um5Var2.S;
            Function0 function2 = d67.T;
            if (z3) {
                um5Var2.k(function2);
            } else {
                um5Var2.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var2, k62VarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var2, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var2, numValueOf, q62Var3);
            ep.N(um5Var2);
            q62 q62Var4 = e08.g;
            ep.P(um5Var2, el8VarA, q62Var4);
            lzb.h(um5Var2, 0);
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL2 = um5Var2.l();
            el8 el8VarA2 = rja.A(um5Var2, el8VarE);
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
            o11 o11Var = kd6.f;
            wa1 wa1Var = wa1.a;
            el8 el8VarA3 = wa1Var.a(bl8Var, o11Var);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarF = yo2.f((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.l(n10.d0(el8VarA3, ((ee3) um5Var2.j(d84Var2)).n0(f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f)), um5Var2);
            int i6 = (i5 & 14) ^ 6;
            if (i6 <= 4 || !um5Var2.h(aVar)) {
                i2 = i6;
                if ((i5 & 6) != 4) {
                    z = false;
                }
                zH = z | um5Var2.h(this);
                objO = um5Var2.O();
                obj = id2.a;
                if (!zH || objO == obj) {
                    i3 = 0;
                    objO = new ou1(aVar, this, i3);
                    um5Var2.k0(objO);
                } else {
                    i3 = 0;
                }
                el8 el8VarH0 = wt6.h0(el8VarF, (Function0) objO, um5Var2, i3);
                androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_title_back_arrow_white, um5Var2, i3);
                c51 c51Var = new c51(n10.d(4281545523L), 5);
                kh8 kh8Var = km2.a;
                int i7 = i2;
                n10.f(aVarE0, UiStateKt.toastDefault, el8VarH0, (wl) null, kh8Var, 0.0f, c51Var, um5Var2, 1597496, 40);
                o11 o11Var2 = kd6.g;
                c6d.a(rja.H(um5Var2, R.string.cb_gift), wa1Var.a(bl8Var, o11Var2), n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 18), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
                el8 el8VarF2 = yo2.f((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.l(n10.d0(wa1Var.a(bl8Var, kd6.h), 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 6) / 375.0f), 0.0f, 11), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f)), um5Var2);
                zH2 = um5Var2.h(this);
                objO2 = um5Var2.O();
                if (!zH2 || objO2 == obj) {
                    i4 = 0;
                    objO2 = new pu1(this, i4);
                    um5Var2.k0(objO2);
                } else {
                    i4 = 0;
                }
                n10.f(n10.e0(R.mipmap.ic_room_mode_video_help, um5Var2, i4), UiStateKt.toastDefault, wt6.h0(el8VarF2, (Function0) objO2, um5Var2, i4), (wl) null, kh8Var, 0.0f, new c51(n10.d(4281545523L), 5), um5Var2, 1597496, 40);
                um5Var2.p(true);
                el8 el8VarT0 = a10.T0(n10.b0(n10.d0(z8.d(1.0f, true, bzb.e(bl8Var, 1.0f)), 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 7), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2), a10.O0(um5Var2), true);
                k62 k62VarA2 = i62.a(s30Var, m11Var, um5Var2, 0);
                int iHashCode3 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL3 = um5Var2.l();
                el8 el8VarA4 = rja.A(um5Var2, el8VarT0);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(function2);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, k62VarA2, q62Var);
                ep.P(um5Var2, oq9VarL3, q62Var2);
                z8.v(iHashCode3, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA4, q62Var4);
                int i8 = (i5 << 6) & 7168;
                L1(rja.H(um5Var2, R.string.cb_gift_edit_title1), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f), 0.0f, 0.0f, 13), false, um5Var2, i8, 4);
                el8 el8VarS = n10.s(zk3.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.e(bzb.g(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 51) / 375.0f)), 1.0f)), n10.d(4294178038L), n43.h);
                o4b o4bVarA = n4b.a(y00.a, kd6.m, um5Var2, 48);
                int iHashCode4 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL4 = um5Var2.l();
                el8 el8VarA5 = rja.A(um5Var2, el8VarS);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(function2);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, o4bVarA, q62Var);
                ep.P(um5Var2, oq9VarL4, q62Var2);
                z8.v(iHashCode4, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA5, q62Var4);
                c6d.a(String.valueOf((String) this.i.getValue()), wt6.g(n10.b0(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
                um5Var2.p(true);
                L1(rja.H(um5Var2, R.string.cb_gift_edit_title2), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), false, um5Var2, i8, 4);
                c6d.a(rja.H(um5Var2, R.string.cb_gift_edit_title2_tip), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), n10.d(4289967027L), (rk0) null, n43.B(um5Var2, 11), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
                el8 el8VarG = e18.g(bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13), 1.0f), 1.0f);
                ow5 ow5Var = new ow5(2);
                v30 v30Var = new v30(((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), true, new kn(false));
                v30 v30Var2 = new v30(((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), true, new kn(false));
                zF = um5Var2.f(mw8VarA) | um5Var2.h(this) | ((i7 <= 4 && um5Var2.h(aVar)) || (i5 & 6) == 4);
                objO3 = um5Var2.O();
                if (zF || objO3 == obj) {
                    objO3 = new yt(this, 3, aVar, mw8VarA);
                    um5Var2.k0(objO3);
                }
                uhf.d(ow5Var, el8VarG, (androidx.compose.foundation.lazy.grid.b) null, (oj9) null, v30Var, v30Var2, (b25) null, false, (androidx.compose.foundation.c) null, (Function1) objO3, um5Var2, 0, 924);
                L1(rja.H(um5Var2, R.string.cb_gift_edit_title3), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), false, um5Var2, i8 | 384, 0);
                el8 el8VarD0 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13);
                aVar2 = aVar;
                c6d.a(rja.G(R.string.cb_gift_edit_title3_tip, new Object[]{String.valueOf(((cv1) mw8VarA.getValue()).f / 1000)}, um5Var2), el8VarD0, n10.d(4289967027L), (rk0) null, n43.B(um5Var2, 11), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
                el8 el8VarD1 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13);
                if (((cv1) mw8VarA.getValue()).c == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                androidx.compose.animation.a.b(Boolean.valueOf(z2), el8VarD1, (Function1) null, (wl) null, "voice content", (Function1) null, t23.A(1142198181, new pq3(this, 5, aVar2, mw8VarA), um5Var2), um5Var2, 1597440, 44);
                um5Var2.p(true);
                el8 el8VarD2 = n10.d0(n10.b0(bzb.e(bl8Var, 1.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 7);
                o4b o4bVarA2 = n4b.a(new v30(((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), true, new kn(false)), kd6.l, um5Var2, 0);
                int iHashCode5 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL5 = um5Var2.l();
                el8 el8VarA6 = rja.A(um5Var2, el8VarD2);
                um5Var2.e0();
                if (um5Var2.S) {
                    function0 = function2;
                    um5Var2.k(function0);
                } else {
                    function0 = function2;
                    um5Var2.n0();
                }
                ep.P(um5Var2, o4bVarA2, q62Var);
                ep.P(um5Var2, oq9VarL5, q62Var2);
                z8.v(iHashCode5, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA6, q62Var4);
                el8 el8VarD = gs7.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 25) / 375.0f, p4b.a(bzb.g(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 120.0f), rs7.b(y42.h(new k52[]{new k52(n10.b(-789258)), new k52(n10.b(-789258))})), 4);
                zH3 = ((i7 <= 4 && um5Var2.h(aVar2)) || (i5 & 6) == 4) | um5Var2.h(this) | um5Var2.f(mw8VarA);
                objO4 = um5Var2.O();
                if (zH3) {
                    obj2 = obj;
                } else {
                    if (objO4 == obj2) {
                        obj2 = obj;
                    }
                    el8 el8VarM = ml2.m(el8VarD, false, (String) null, (Function0) objO4, 15);
                    p68 p68VarC2 = ka1.c(o11Var2, false);
                    int iHashCode6 = Long.hashCode(um5Var2.T);
                    oq9 oq9VarL6 = um5Var2.l();
                    el8 el8VarA7 = rja.A(um5Var2, el8VarM);
                    um5Var2.e0();
                    if (um5Var2.S) {
                        um5Var2.k(function0);
                    } else {
                        um5Var2.n0();
                    }
                    ep.P(um5Var2, p68VarC2, q62Var);
                    ep.P(um5Var2, oq9VarL6, q62Var2);
                    z8.v(iHashCode6, um5Var2, q62Var3, um5Var2);
                    ep.P(um5Var2, el8VarA7, q62Var4);
                    function1 = function0;
                    Object obj3 = obj2;
                    c6d.a(rja.H(um5Var2, R.string.cb_gift_edit_preview), (el8) null, n10.d(4283127139L), (rk0) null, n43.B(um5Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
                    um5Var2.p(true);
                    el8 el8VarD3 = gs7.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 25) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var, 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 7), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 210.0f), rs7.b(y42.h(new k52[]{new k52(n10.b(-36270)), new k52(n10.b(-109986))})), 4);
                    zH4 = um5Var2.h(this) | ((i7 <= 4 && um5Var2.h(aVar2)) || (i5 & 6) == 4);
                    objO5 = um5Var2.O();
                    if (zH4 || objO5 == obj3) {
                        objO5 = new Function0() { // from class: com.wooya.mobile.ui.celebritygift.a
                            public final Object invoke() {
                                int i9 = CelebrityGiftEditActivity.l;
                                if (aVar2.b() == 0) {
                                    SingleToastUtil.showToast(R.string.please_set_photo);
                                    return Unit.a;
                                }
                                CelebrityGiftEditActivity celebrityGiftEditActivity = this;
                                com.wooya.mobile.ui.celebritygift.model.a aVar3 = celebrityGiftEditActivity.e;
                                if (aVar3 != null) {
                                    celebrityGiftEditActivity.getDialogManager().p();
                                    CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$upLoadGift$1(aVar3, celebrityGiftEditActivity, null), 1, (Object) null);
                                }
                                return Unit.a;
                            }
                        };
                        um5Var2.k0(objO5);
                    }
                    el8 el8VarM2 = ml2.m(el8VarD3, false, (String) null, (Function0) objO5, 15);
                    p68 p68VarC3 = ka1.c(o11Var2, false);
                    int iHashCode7 = Long.hashCode(um5Var2.T);
                    oq9 oq9VarL7 = um5Var2.l();
                    el8 el8VarA8 = rja.A(um5Var2, el8VarM2);
                    um5Var2.e0();
                    if (um5Var2.S) {
                        um5Var2.k(function1);
                    } else {
                        um5Var2.n0();
                    }
                    ep.P(um5Var2, p68VarC3, q62Var);
                    ep.P(um5Var2, oq9VarL7, q62Var2);
                    z8.v(iHashCode7, um5Var2, q62Var3, um5Var2);
                    ep.P(um5Var2, el8VarA8, q62Var4);
                    c6d.a(rja.H(um5Var2, R.string.cb_gift_edit_apply_upload), (el8) null, k52.c, (rk0) null, n43.B(um5Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
                    um5Var = um5Var2;
                    z8.x(um5Var, true, true, true);
                }
                obj2 = obj;
                objO4 = new kr0(aVar2, 2, this, mw8VarA);
                um5Var2.k0(objO4);
                el8 el8VarM3 = ml2.m(el8VarD, false, (String) null, (Function0) objO4, 15);
                p68 p68VarC4 = ka1.c(o11Var2, false);
                int iHashCode8 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL8 = um5Var2.l();
                el8 el8VarA9 = rja.A(um5Var2, el8VarM3);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(function0);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC4, q62Var);
                ep.P(um5Var2, oq9VarL8, q62Var2);
                z8.v(iHashCode8, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA9, q62Var4);
                function1 = function0;
                Object obj4 = obj2;
                c6d.a(rja.H(um5Var2, R.string.cb_gift_edit_preview), (el8) null, n10.d(4283127139L), (rk0) null, n43.B(um5Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
                um5Var2.p(true);
                el8 el8VarD4 = gs7.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 25) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var, 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 7), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 210.0f), rs7.b(y42.h(new k52[]{new k52(n10.b(-36270)), new k52(n10.b(-109986))})), 4);
                zH4 = um5Var2.h(this) | ((i7 <= 4 && um5Var2.h(aVar2)) || (i5 & 6) == 4);
                objO5 = um5Var2.O();
                if (zH4) {
                    objO5 = new Function0() { // from class: com.wooya.mobile.ui.celebritygift.a
                        public final Object invoke() {
                            int i9 = CelebrityGiftEditActivity.l;
                            if (aVar2.b() == 0) {
                                SingleToastUtil.showToast(R.string.please_set_photo);
                                return Unit.a;
                            }
                            CelebrityGiftEditActivity celebrityGiftEditActivity = this;
                            com.wooya.mobile.ui.celebritygift.model.a aVar3 = celebrityGiftEditActivity.e;
                            if (aVar3 != null) {
                                celebrityGiftEditActivity.getDialogManager().p();
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$upLoadGift$1(aVar3, celebrityGiftEditActivity, null), 1, (Object) null);
                            }
                            return Unit.a;
                        }
                    };
                    um5Var2.k0(objO5);
                } else {
                    objO5 = new Function0() { // from class: com.wooya.mobile.ui.celebritygift.a
                        public final Object invoke() {
                            int i9 = CelebrityGiftEditActivity.l;
                            if (aVar2.b() == 0) {
                                SingleToastUtil.showToast(R.string.please_set_photo);
                                return Unit.a;
                            }
                            CelebrityGiftEditActivity celebrityGiftEditActivity = this;
                            com.wooya.mobile.ui.celebritygift.model.a aVar3 = celebrityGiftEditActivity.e;
                            if (aVar3 != null) {
                                celebrityGiftEditActivity.getDialogManager().p();
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$upLoadGift$1(aVar3, celebrityGiftEditActivity, null), 1, (Object) null);
                            }
                            return Unit.a;
                        }
                    };
                    um5Var2.k0(objO5);
                }
                el8 el8VarM4 = ml2.m(el8VarD4, false, (String) null, (Function0) objO5, 15);
                p68 p68VarC5 = ka1.c(o11Var2, false);
                int iHashCode9 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL9 = um5Var2.l();
                el8 el8VarA10 = rja.A(um5Var2, el8VarM4);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(function1);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC5, q62Var);
                ep.P(um5Var2, oq9VarL9, q62Var2);
                z8.v(iHashCode9, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA10, q62Var4);
                c6d.a(rja.H(um5Var2, R.string.cb_gift_edit_apply_upload), (el8) null, k52.c, (rk0) null, n43.B(um5Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
                um5Var = um5Var2;
                z8.x(um5Var, true, true, true);
            } else {
                i2 = i6;
            }
            z = true;
            zH = z | um5Var2.h(this);
            objO = um5Var2.O();
            obj = id2.a;
            if (zH) {
                i3 = 0;
                objO = new ou1(aVar, this, i3);
                um5Var2.k0(objO);
            } else {
                i3 = 0;
                objO = new ou1(aVar, this, i3);
                um5Var2.k0(objO);
            }
            el8 el8VarH1 = wt6.h0(el8VarF, (Function0) objO, um5Var2, i3);
            androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(R.mipmap.ic_title_back_arrow_white, um5Var2, i3);
            c51 c51Var2 = new c51(n10.d(4281545523L), 5);
            kh8 kh8Var2 = km2.a;
            int i9 = i2;
            n10.f(aVarE1, UiStateKt.toastDefault, el8VarH1, (wl) null, kh8Var2, 0.0f, c51Var2, um5Var2, 1597496, 40);
            o11 o11Var3 = kd6.g;
            c6d.a(rja.H(um5Var2, R.string.cb_gift), wa1Var.a(bl8Var, o11Var3), n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 18), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            el8 el8VarF3 = yo2.f((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.l(n10.d0(wa1Var.a(bl8Var, kd6.h), 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 6) / 375.0f), 0.0f, 11), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f)), um5Var2);
            zH2 = um5Var2.h(this);
            objO2 = um5Var2.O();
            if (zH2) {
                i4 = 0;
                objO2 = new pu1(this, i4);
                um5Var2.k0(objO2);
            } else {
                i4 = 0;
                objO2 = new pu1(this, i4);
                um5Var2.k0(objO2);
            }
            n10.f(n10.e0(R.mipmap.ic_room_mode_video_help, um5Var2, i4), UiStateKt.toastDefault, wt6.h0(el8VarF3, (Function0) objO2, um5Var2, i4), (wl) null, kh8Var2, 0.0f, new c51(n10.d(4281545523L), 5), um5Var2, 1597496, 40);
            um5Var2.p(true);
            el8 el8VarT1 = a10.T0(n10.b0(n10.d0(z8.d(1.0f, true, bzb.e(bl8Var, 1.0f)), 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 7), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2), a10.O0(um5Var2), true);
            k62 k62VarA3 = i62.a(s30Var, m11Var, um5Var2, 0);
            int iHashCode10 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL10 = um5Var2.l();
            el8 el8VarA11 = rja.A(um5Var2, el8VarT1);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(function2);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, k62VarA3, q62Var);
            ep.P(um5Var2, oq9VarL10, q62Var2);
            z8.v(iHashCode10, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA11, q62Var4);
            int i10 = (i5 << 6) & 7168;
            L1(rja.H(um5Var2, R.string.cb_gift_edit_title1), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f), 0.0f, 0.0f, 13), false, um5Var2, i10, 4);
            el8 el8VarS2 = n10.s(zk3.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.e(bzb.g(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 51) / 375.0f)), 1.0f)), n10.d(4294178038L), n43.h);
            o4b o4bVarA3 = n4b.a(y00.a, kd6.m, um5Var2, 48);
            int iHashCode11 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL11 = um5Var2.l();
            el8 el8VarA12 = rja.A(um5Var2, el8VarS2);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(function2);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA3, q62Var);
            ep.P(um5Var2, oq9VarL11, q62Var2);
            z8.v(iHashCode11, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA12, q62Var4);
            c6d.a(String.valueOf((String) this.i.getValue()), wt6.g(n10.b0(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            um5Var2.p(true);
            L1(rja.H(um5Var2, R.string.cb_gift_edit_title2), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), false, um5Var2, i10, 4);
            c6d.a(rja.H(um5Var2, R.string.cb_gift_edit_title2_tip), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13), n10.d(4289967027L), (rk0) null, n43.B(um5Var2, 11), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            el8 el8VarG2 = e18.g(bzb.e(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13), 1.0f), 1.0f);
            ow5 ow5Var2 = new ow5(2);
            v30 v30Var3 = new v30(((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), true, new kn(false));
            v30 v30Var4 = new v30(((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), true, new kn(false));
            zF = um5Var2.f(mw8VarA) | um5Var2.h(this) | ((i9 <= 4 && um5Var2.h(aVar)) || (i5 & 6) == 4);
            objO3 = um5Var2.O();
            if (zF) {
                objO3 = new yt(this, 3, aVar, mw8VarA);
                um5Var2.k0(objO3);
            } else {
                objO3 = new yt(this, 3, aVar, mw8VarA);
                um5Var2.k0(objO3);
            }
            uhf.d(ow5Var2, el8VarG2, (androidx.compose.foundation.lazy.grid.b) null, (oj9) null, v30Var3, v30Var4, (b25) null, false, (androidx.compose.foundation.c) null, (Function1) objO3, um5Var2, 0, 924);
            L1(rja.H(um5Var2, R.string.cb_gift_edit_title3), n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), false, um5Var2, i10 | 384, 0);
            el8 el8VarD5 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13);
            aVar2 = aVar;
            c6d.a(rja.G(R.string.cb_gift_edit_title3_tip, new Object[]{String.valueOf(((cv1) mw8VarA.getValue()).f / 1000)}, um5Var2), el8VarD5, n10.d(4289967027L), (rk0) null, n43.B(um5Var2, 11), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262120);
            el8 el8VarD6 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13);
            if (((cv1) mw8VarA.getValue()).c == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            androidx.compose.animation.a.b(Boolean.valueOf(z2), el8VarD6, (Function1) null, (wl) null, "voice content", (Function1) null, t23.A(1142198181, new pq3(this, 5, aVar2, mw8VarA), um5Var2), um5Var2, 1597440, 44);
            um5Var2.p(true);
            el8 el8VarD7 = n10.d0(n10.b0(bzb.e(bl8Var, 1.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 7);
            o4b o4bVarA4 = n4b.a(new v30(((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), true, new kn(false)), kd6.l, um5Var2, 0);
            int iHashCode12 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL12 = um5Var2.l();
            el8 el8VarA13 = rja.A(um5Var2, el8VarD7);
            um5Var2.e0();
            if (um5Var2.S) {
                function0 = function2;
                um5Var2.k(function0);
            } else {
                function0 = function2;
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA4, q62Var);
            ep.P(um5Var2, oq9VarL12, q62Var2);
            z8.v(iHashCode12, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA13, q62Var4);
            el8 el8VarD8 = gs7.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 25) / 375.0f, p4b.a(bzb.g(bl8Var, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 120.0f), rs7.b(y42.h(new k52[]{new k52(n10.b(-789258)), new k52(n10.b(-789258))})), 4);
            zH3 = ((i9 <= 4 && um5Var2.h(aVar2)) || (i5 & 6) == 4) | um5Var2.h(this) | um5Var2.f(mw8VarA);
            objO4 = um5Var2.O();
            if (zH3) {
                if (objO4 == obj2) {
                    obj2 = obj;
                }
                el8 el8VarM5 = ml2.m(el8VarD8, false, (String) null, (Function0) objO4, 15);
                p68 p68VarC6 = ka1.c(o11Var3, false);
                int iHashCode13 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL13 = um5Var2.l();
                el8 el8VarA14 = rja.A(um5Var2, el8VarM5);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(function0);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC6, q62Var);
                ep.P(um5Var2, oq9VarL13, q62Var2);
                z8.v(iHashCode13, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA14, q62Var4);
                function1 = function0;
                Object obj5 = obj2;
                c6d.a(rja.H(um5Var2, R.string.cb_gift_edit_preview), (el8) null, n10.d(4283127139L), (rk0) null, n43.B(um5Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
                um5Var2.p(true);
                el8 el8VarD9 = gs7.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 25) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var, 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 7), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 210.0f), rs7.b(y42.h(new k52[]{new k52(n10.b(-36270)), new k52(n10.b(-109986))})), 4);
                zH4 = um5Var2.h(this) | ((i9 <= 4 && um5Var2.h(aVar2)) || (i5 & 6) == 4);
                objO5 = um5Var2.O();
                if (zH4) {
                    objO5 = new Function0() { // from class: com.wooya.mobile.ui.celebritygift.a
                        public final Object invoke() {
                            int i11 = CelebrityGiftEditActivity.l;
                            if (aVar2.b() == 0) {
                                SingleToastUtil.showToast(R.string.please_set_photo);
                                return Unit.a;
                            }
                            CelebrityGiftEditActivity celebrityGiftEditActivity = this;
                            com.wooya.mobile.ui.celebritygift.model.a aVar3 = celebrityGiftEditActivity.e;
                            if (aVar3 != null) {
                                celebrityGiftEditActivity.getDialogManager().p();
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$upLoadGift$1(aVar3, celebrityGiftEditActivity, null), 1, (Object) null);
                            }
                            return Unit.a;
                        }
                    };
                    um5Var2.k0(objO5);
                } else {
                    objO5 = new Function0() { // from class: com.wooya.mobile.ui.celebritygift.a
                        public final Object invoke() {
                            int i11 = CelebrityGiftEditActivity.l;
                            if (aVar2.b() == 0) {
                                SingleToastUtil.showToast(R.string.please_set_photo);
                                return Unit.a;
                            }
                            CelebrityGiftEditActivity celebrityGiftEditActivity = this;
                            com.wooya.mobile.ui.celebritygift.model.a aVar3 = celebrityGiftEditActivity.e;
                            if (aVar3 != null) {
                                celebrityGiftEditActivity.getDialogManager().p();
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$upLoadGift$1(aVar3, celebrityGiftEditActivity, null), 1, (Object) null);
                            }
                            return Unit.a;
                        }
                    };
                    um5Var2.k0(objO5);
                }
                el8 el8VarM6 = ml2.m(el8VarD9, false, (String) null, (Function0) objO5, 15);
                p68 p68VarC7 = ka1.c(o11Var3, false);
                int iHashCode14 = Long.hashCode(um5Var2.T);
                oq9 oq9VarL14 = um5Var2.l();
                el8 el8VarA15 = rja.A(um5Var2, el8VarM6);
                um5Var2.e0();
                if (um5Var2.S) {
                    um5Var2.k(function1);
                } else {
                    um5Var2.n0();
                }
                ep.P(um5Var2, p68VarC7, q62Var);
                ep.P(um5Var2, oq9VarL14, q62Var2);
                z8.v(iHashCode14, um5Var2, q62Var3, um5Var2);
                ep.P(um5Var2, el8VarA15, q62Var4);
                c6d.a(rja.H(um5Var2, R.string.cb_gift_edit_apply_upload), (el8) null, k52.c, (rk0) null, n43.B(um5Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
                um5Var = um5Var2;
                z8.x(um5Var, true, true, true);
            } else {
                obj2 = obj;
            }
            obj2 = obj;
            objO4 = new kr0(aVar2, 2, this, mw8VarA);
            um5Var2.k0(objO4);
            el8 el8VarM7 = ml2.m(el8VarD8, false, (String) null, (Function0) objO4, 15);
            p68 p68VarC8 = ka1.c(o11Var3, false);
            int iHashCode15 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL15 = um5Var2.l();
            el8 el8VarA16 = rja.A(um5Var2, el8VarM7);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(function0);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC8, q62Var);
            ep.P(um5Var2, oq9VarL15, q62Var2);
            z8.v(iHashCode15, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA16, q62Var4);
            function1 = function0;
            Object obj6 = obj2;
            c6d.a(rja.H(um5Var2, R.string.cb_gift_edit_preview), (el8) null, n10.d(4283127139L), (rk0) null, n43.B(um5Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
            um5Var2.p(true);
            el8 el8VarD10 = gs7.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 25) / 375.0f, p4b.a(bzb.g(n10.d0(bl8Var, 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 7), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), 210.0f), rs7.b(y42.h(new k52[]{new k52(n10.b(-36270)), new k52(n10.b(-109986))})), 4);
            zH4 = um5Var2.h(this) | ((i9 <= 4 && um5Var2.h(aVar2)) || (i5 & 6) == 4);
            objO5 = um5Var2.O();
            if (zH4) {
                objO5 = new Function0() { // from class: com.wooya.mobile.ui.celebritygift.a
                    public final Object invoke() {
                        int i11 = CelebrityGiftEditActivity.l;
                        if (aVar2.b() == 0) {
                            SingleToastUtil.showToast(R.string.please_set_photo);
                            return Unit.a;
                        }
                        CelebrityGiftEditActivity celebrityGiftEditActivity = this;
                        com.wooya.mobile.ui.celebritygift.model.a aVar3 = celebrityGiftEditActivity.e;
                        if (aVar3 != null) {
                            celebrityGiftEditActivity.getDialogManager().p();
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$upLoadGift$1(aVar3, celebrityGiftEditActivity, null), 1, (Object) null);
                        }
                        return Unit.a;
                    }
                };
                um5Var2.k0(objO5);
            } else {
                objO5 = new Function0() { // from class: com.wooya.mobile.ui.celebritygift.a
                    public final Object invoke() {
                        int i11 = CelebrityGiftEditActivity.l;
                        if (aVar2.b() == 0) {
                            SingleToastUtil.showToast(R.string.please_set_photo);
                            return Unit.a;
                        }
                        CelebrityGiftEditActivity celebrityGiftEditActivity = this;
                        com.wooya.mobile.ui.celebritygift.model.a aVar3 = celebrityGiftEditActivity.e;
                        if (aVar3 != null) {
                            celebrityGiftEditActivity.getDialogManager().p();
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(celebrityGiftEditActivity), (dp2) null, new CelebrityGiftEditActivity$upLoadGift$1(aVar3, celebrityGiftEditActivity, null), 1, (Object) null);
                        }
                        return Unit.a;
                    }
                };
                um5Var2.k0(objO5);
            }
            el8 el8VarM8 = ml2.m(el8VarD10, false, (String) null, (Function0) objO5, 15);
            p68 p68VarC9 = ka1.c(o11Var3, false);
            int iHashCode16 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL16 = um5Var2.l();
            el8 el8VarA17 = rja.A(um5Var2, el8VarM8);
            um5Var2.e0();
            if (um5Var2.S) {
                um5Var2.k(function1);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC9, q62Var);
            ep.P(um5Var2, oq9VarL16, q62Var2);
            z8.v(iHashCode16, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA17, q62Var4);
            c6d.a(rja.H(um5Var2, R.string.cb_gift_edit_apply_upload), (el8) null, k52.c, (rk0) null, n43.B(um5Var2, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var2, 384, 0, 262122);
            um5Var = um5Var2;
            z8.x(um5Var, true, true, true);
        } else {
            um5Var = um5Var2;
            aVar2 = aVar;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new i43(this, aVar2, i, 19);
        }
    }

    public final void takeCancel() {
        getDialogManager().b();
    }

    public final void takeFail(TResult tResult, String str) {
        getDialogManager().b();
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public final void takeSuccess(TResult tResult) {
        if (tResult != null) {
            if (tResult.getImage() == null || !StringUtils.isNotEmpty(tResult.getImage().getCompressPath())) {
                tResult = null;
            }
            if (tResult != null) {
                String compressPath = tResult.getImage().getCompressPath();
                compressPath.getClass();
                if (d.k(compressPath, "gif", false)) {
                    SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.gif_not_supported));
                    getDialogManager().b();
                    return;
                }
                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new CelebrityGiftEditActivity$takeSuccess$2$1(tResult, new File(this.d + File.separator + "image_" + System.currentTimeMillis() + ".jpg"), this, null), 1, (Object) null);
            }
        }
    }

    public final void u1(final float f, kd2 kd2Var, final int i) {
        int i2;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(865983904);
        if ((i & 6) == 0) {
            i2 = (um5Var.c(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            um5Var.a0(-1013121749);
            d84 d84Var = te2.h;
            ee3 ee3Var = (ee3) um5Var.j(d84Var);
            d84 d84Var2 = fp.b;
            float fA = gs7.a((ee3) um5Var.j(d84Var), ((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels / 375.0f, ee3Var, um5Var, false);
            el8 el8VarG = bzb.g(bzb.e(bl8.a, 1.0f), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f));
            boolean zC = um5Var.c(fA) | ((i2 & 14) == 4);
            Object objO = um5Var.O();
            if (zC || objO == id2.a) {
                objO = new wu1(fA, f);
                um5Var.k0(objO);
            }
            n09.g(el8VarG, (Function1) objO, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new Function2() { // from class: xu1
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i3 = CelebrityGiftEditActivity.l;
                    int iX = hda.X(i | 1);
                    this.a.u1(f, (kd2) obj, iX);
                    return Unit.a;
                }
            };
        }
    }

    @Override // com.wooya.mobile.base.activity.BasePActivity, com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}