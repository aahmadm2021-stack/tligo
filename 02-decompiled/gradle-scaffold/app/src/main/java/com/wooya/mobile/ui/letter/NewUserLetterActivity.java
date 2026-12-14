package com.wooya.mobile.ui.letter;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.b;
import androidx.compose.animation.f;
import androidx.compose.animation.l;
import androidx.compose.runtime.internal.a;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.activity.BasePActivity;
import com.wooya.mobile.ui.letter.NewUserLetterActivity;
import defpackage.bl;
import defpackage.cwa;
import defpackage.e29;
import defpackage.gs7;
import defpackage.iw;
import defpackage.qd0;
import defpackage.ss;
import defpackage.x54;
import defpackage.xy7;
import io.agora.rtc2.internal.AudioRoutingController;
import io.agora.rtc2.internal.Marshallable;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class NewUserLetterActivity extends BasePActivity {
    public static final /* synthetic */ int e = 0;
    public final ta7 d = kotlin.a.b(new e29(this, 0));

    public final void B1(boolean z, int i, el8 el8Var, androidx.compose.ui.graphics.painter.a aVar, kd2 kd2Var, int i2) {
        b bVar;
        aVar.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1448983419);
        int i3 = i2 | (um5Var.g(z) ? 4 : 2) | (um5Var.f(el8Var) ? 256 : 128) | (um5Var.h(aVar) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL);
        if (um5Var.R(i3 & 1, (74899 & i3) != 74898)) {
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (objO == rs7Var) {
                objO = u00.a(0.8f);
                um5Var.k0(objO);
            }
            b bVar2 = (b) objO;
            Object objO2 = um5Var.O();
            if (objO2 == rs7Var) {
                objO2 = u00.a(0.0f);
                um5Var.k0(objO2);
            }
            b bVar3 = (b) objO2;
            Object objO3 = um5Var.O();
            if (objO3 == rs7Var) {
                objO3 = u00.a(-5.0f);
                um5Var.k0(objO3);
            }
            b bVar4 = (b) objO3;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = um5Var.h(bVar2) | ((i3 & 14) == 4) | um5Var.h(bVar3) | um5Var.h(bVar4);
            Object objO4 = um5Var.O();
            if (zH || objO4 == rs7Var) {
                bVar = bVar2;
                NewUserLetterActivity$AnimatedImage$1$1 newUserLetterActivity$AnimatedImage$1$1 = new NewUserLetterActivity$AnimatedImage$1$1(z, i, bVar, bVar3, bVar4, null);
                um5Var.k0(newUserLetterActivity$AnimatedImage$1$1);
                objO4 = newUserLetterActivity$AnimatedImage$1$1;
            } else {
                bVar = bVar2;
            }
            y00.e(um5Var, boolValueOf, (Function2) objO4);
            float fFloatValue = ((Number) bVar.e()).floatValue();
            n10.f(aVar, (String) null, l06.L(and.p(f0g.T(el8Var, fFloatValue, fFloatValue), ((Number) bVar3.e()).floatValue()), ((Number) bVar4.e()).floatValue()), (wl) null, km2.g, 0.0f, (m52) null, um5Var, ((i3 >> 9) & 14) | 24632, 104);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new x54(this, z, i, el8Var, aVar, i2, 7);
        }
    }

    public final void G1(boolean z, final androidx.compose.runtime.internal.a aVar, kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(398582520);
        int i2 = i | (um5Var.g(z) ? 4 : 2);
        final int i3 = 1;
        if (um5Var.R(i2 & 1, (i2 & 147) != 146)) {
            qd0 qd0Var = nb4.d;
            wh4 wh4VarG = l.g(new rid(FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH, 0, qd0Var), 2);
            rid ridVar = new rid(FaceShapeAreaOptions.FACE_SHAPE_AREA_MOUTHSCALE, 0, qd0Var);
            Object objO = um5Var.O();
            if (objO == id2.a) {
                objO = new wi8(5);
                um5Var.k0(objO);
            }
            androidx.compose.animation.a.j(z, (el8) null, wh4VarG.a(l.o(ridVar, (Function1) objO)), l.h(wr0.V(150, 0, (lb4) null, 6), 2), (String) null, t23.A(-1428742368, new nj5() { // from class: gc2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i4 = i3;
                    a aVar2 = aVar;
                    f fVar = (f) obj;
                    um5 um5Var2 = (kd2) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    switch (i4) {
                        case 0:
                            fVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= (iIntValue & 8) == 0 ? um5Var2.f(fVar) : um5Var2.h(fVar) ? 4 : 2;
                            }
                            um5 um5Var3 = um5Var2;
                            if (um5Var3.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                aVar2.invoke(fVar, um5Var3, Integer.valueOf(iIntValue & 14));
                            } else {
                                um5Var3.U();
                            }
                            break;
                        default:
                            int i5 = NewUserLetterActivity.e;
                            fVar.getClass();
                            um5 um5Var4 = um5Var2;
                            if (um5Var4.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                aVar2.invoke(um5Var4, 0);
                            } else {
                                um5Var4.U();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }, um5Var), um5Var, (i2 & 14) | 199680, 18);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new cwa(this, z, aVar, i, 7);
        }
    }

    public final void L1(boolean z, int i, el8 el8Var, androidx.compose.runtime.internal.a aVar, kd2 kd2Var, int i2) {
        androidx.compose.runtime.internal.a aVar2;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(875941383);
        int i3 = i2 | (um5Var.g(z) ? 4 : 2) | (um5Var.f(el8Var) ? 256 : 128);
        if (um5Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (objO == rs7Var) {
                objO = u00.a(0.0f);
                um5Var.k0(objO);
            }
            b bVar = (b) objO;
            Object objO2 = um5Var.O();
            if (objO2 == rs7Var) {
                objO2 = u00.a(-30.0f);
                um5Var.k0(objO2);
            }
            b bVar2 = (b) objO2;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = ((i3 & 14) == 4) | um5Var.h(bVar) | um5Var.h(bVar2);
            Object objO3 = um5Var.O();
            if (zH || objO3 == rs7Var) {
                NewUserLetterActivity$AnimatedRow$1$1 newUserLetterActivity$AnimatedRow$1$1 = new NewUserLetterActivity$AnimatedRow$1$1(z, i, bVar, bVar2, null);
                um5Var.k0(newUserLetterActivity$AnimatedRow$1$1);
                objO3 = newUserLetterActivity$AnimatedRow$1$1;
            }
            y00.e(um5Var, boolValueOf, (Function2) objO3);
            el8 el8VarX0 = n09.x0(and.p(el8Var, ((Number) bVar.e()).floatValue()), ((Number) bVar2.e()).floatValue(), 0.0f, 2);
            o4b o4bVarA = n4b.a(y00.a, kd6.l, um5Var, 0);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarX0);
            uc2.r0.getClass();
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(d67.T);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, e08.i);
            ep.P(um5Var, oq9VarL, e08.h);
            ep.P(um5Var, Integer.valueOf(iHashCode), e08.j);
            ep.N(um5Var);
            ep.P(um5Var, el8VarA, e08.g);
            aVar2 = aVar;
            aVar2.invoke(q4b.a, um5Var, 54);
            um5Var.p(true);
        } else {
            aVar2 = aVar;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new x54(this, z, i, el8Var, aVar2, i2, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x010e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x012d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0172  */
    /* JADX WARN: Code duplicated, block: B:89:0x0177  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public final void M1(final String str, final boolean z, final int i, final el8 el8Var, int i2, final long j, final long j2, g95 g95Var, c7d c7dVar, kd2 kd2Var, final int i3, final int i4) {
        int i5;
        int i6;
        final g95 g95Var2;
        int i7;
        int i8;
        c7d c7dVar2;
        int i9;
        int i10;
        int i11;
        boolean z2;
        kd2 kd2Var2;
        final int i12;
        final c7d c7dVar3;
        wga wgaVarT;
        int i13;
        g95 g95Var3;
        c7d c7dVar4;
        Object objO;
        rs7 rs7Var;
        b bVar;
        Object objO2;
        b bVar2;
        Object objO3;
        b bVar3;
        Boolean boolValueOf;
        boolean zH;
        Object objO4;
        Boolean bool;
        b bVar4;
        int i14;
        c7d c7dVar5;
        int i15;
        str.getClass();
        kd2 kd2Var3 = (um5) kd2Var;
        kd2Var3.c0(811620097);
        int i16 = (kd2Var3.f(str) ? 4 : 2) | i3 | (kd2Var3.g(z) ? 32 : 16) | (kd2Var3.f(el8Var) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL);
        int i17 = i4 & 16;
        if (i17 == 0) {
            if ((i3 & 24576) == 0) {
                i5 = i2;
                i16 |= kd2Var3.d(i5) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE;
            }
            if ((1572864 & i3) != 0) {
                if (kd2Var3.e(j2)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i16 |= i15;
            }
            i6 = i4 & 128;
            if (i6 != 0) {
                if ((12582912 & i3) == 0) {
                    g95Var2 = g95Var;
                    if (kd2Var3.f(g95Var2)) {
                        i7 = AudioRoutingController.DEVICE_OUTPUT_OUT_IP;
                    } else {
                        i7 = 4194304;
                    }
                    i16 |= i7;
                }
                i8 = i4 & 256;
                if (i8 != 0) {
                    i10 = i16 | 100663296;
                    c7dVar2 = c7dVar;
                } else {
                    c7dVar2 = c7dVar;
                    if (kd2Var3.f(c7dVar2)) {
                        i9 = AudioRoutingController.DEVICE_OUT_USB_HEADSET;
                    } else {
                        i9 = 33554432;
                    }
                    i10 = i16 | i9;
                }
                i11 = i10;
                if ((i10 & 38347923) != 38347922) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (kd2Var3.R(i11 & 1, z2)) {
                    if (i17 != 0) {
                        i13 = 1;
                    } else {
                        i13 = i5;
                    }
                    if (i6 != 0) {
                        g95Var3 = null;
                    } else {
                        g95Var3 = g95Var2;
                    }
                    c7dVar4 = i8 == 0 ? c7dVar2 : null;
                    objO = kd2Var3.O();
                    rs7Var = id2.a;
                    if (objO == rs7Var) {
                        objO = u00.a(0.0f);
                        kd2Var3.k0(objO);
                    }
                    bVar = (b) objO;
                    objO2 = kd2Var3.O();
                    if (objO2 == rs7Var) {
                        objO2 = u00.a(20.0f);
                        kd2Var3.k0(objO2);
                    }
                    bVar2 = (b) objO2;
                    objO3 = kd2Var3.O();
                    if (objO3 == rs7Var) {
                        objO3 = u00.a(0.9f);
                        kd2Var3.k0(objO3);
                    }
                    bVar3 = (b) objO3;
                    boolValueOf = Boolean.valueOf(z);
                    zH = ((i11 & 112) == 32) | kd2Var3.h(bVar) | kd2Var3.h(bVar2) | kd2Var3.h(bVar3);
                    objO4 = kd2Var3.O();
                    if (!zH || objO4 == rs7Var) {
                        bool = boolValueOf;
                        bVar4 = bVar;
                        i14 = 1;
                        NewUserLetterActivity$AnimatedText$1$1 newUserLetterActivity$AnimatedText$1$1 = new NewUserLetterActivity$AnimatedText$1$1(z, i, bVar4, bVar2, bVar3, null);
                        kd2Var3.k0(newUserLetterActivity$AnimatedText$1$1);
                        objO4 = newUserLetterActivity$AnimatedText$1$1;
                    } else {
                        bVar4 = bVar;
                        bool = boolValueOf;
                        i14 = 1;
                    }
                    int i18 = i11 >> 3;
                    y00.e(kd2Var3, bool, (Function2) objO4);
                    el8 el8VarX0 = n09.x0(and.p(el8Var, ((Number) bVar4.e()).floatValue()), 0.0f, ((Number) bVar2.e()).floatValue(), i14);
                    float fFloatValue = ((Number) bVar3.e()).floatValue();
                    el8 el8VarT = f0g.T(el8VarX0, fFloatValue, fFloatValue);
                    if (c7dVar4 == null) {
                        c7dVar5 = c7d.d;
                    } else {
                        c7dVar5 = c7dVar4;
                    }
                    kd2Var2 = kd2Var3;
                    c6d.a(str, el8VarT, j, (rk0) null, j2, (c95) null, g95Var3, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, i13, c7dVar5, kd2Var2, (i11 & 14) | 384 | (57344 & (i11 >> 6)) | (i18 & 3670016), (i11 << 3) & 458752, 98216);
                    c7dVar3 = c7dVar4;
                    g95Var2 = g95Var3;
                    i12 = i13;
                } else {
                    kd2Var2 = kd2Var3;
                    kd2Var2.U();
                    i12 = i5;
                    c7dVar3 = c7dVar2;
                }
                wgaVarT = kd2Var2.t();
                if (wgaVarT != null) {
                    wgaVarT.d = new Function2() { // from class: f29
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int i19 = NewUserLetterActivity.e;
                            int iX = hda.X(i3 | 1);
                            this.a.M1(str, z, i, el8Var, i12, j, j2, g95Var2, c7dVar3, (kd2) obj, iX, i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i16 |= 12582912;
            g95Var2 = g95Var;
            i8 = i4 & 256;
            if (i8 != 0) {
                i10 = i16 | 100663296;
                c7dVar2 = c7dVar;
            } else {
                c7dVar2 = c7dVar;
                if (kd2Var3.f(c7dVar2)) {
                    i9 = AudioRoutingController.DEVICE_OUT_USB_HEADSET;
                } else {
                    i9 = 33554432;
                }
                i10 = i16 | i9;
            }
            i11 = i10;
            if ((i10 & 38347923) != 38347922) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (kd2Var3.R(i11 & 1, z2)) {
                if (i17 != 0) {
                    i13 = 1;
                } else {
                    i13 = i5;
                }
                if (i6 != 0) {
                    g95Var3 = null;
                } else {
                    g95Var3 = g95Var2;
                }
                if (i8 == 0) {
                }
                objO = kd2Var3.O();
                rs7Var = id2.a;
                if (objO == rs7Var) {
                    objO = u00.a(0.0f);
                    kd2Var3.k0(objO);
                }
                bVar = (b) objO;
                objO2 = kd2Var3.O();
                if (objO2 == rs7Var) {
                    objO2 = u00.a(20.0f);
                    kd2Var3.k0(objO2);
                }
                bVar2 = (b) objO2;
                objO3 = kd2Var3.O();
                if (objO3 == rs7Var) {
                    objO3 = u00.a(0.9f);
                    kd2Var3.k0(objO3);
                }
                bVar3 = (b) objO3;
                boolValueOf = Boolean.valueOf(z);
                zH = ((i11 & 112) == 32) | kd2Var3.h(bVar) | kd2Var3.h(bVar2) | kd2Var3.h(bVar3);
                objO4 = kd2Var3.O();
                if (zH) {
                    bool = boolValueOf;
                    bVar4 = bVar;
                    i14 = 1;
                    NewUserLetterActivity$AnimatedText$1$1 newUserLetterActivity$AnimatedText$1$2 = new NewUserLetterActivity$AnimatedText$1$1(z, i, bVar4, bVar2, bVar3, null);
                    kd2Var3.k0(newUserLetterActivity$AnimatedText$1$2);
                    objO4 = newUserLetterActivity$AnimatedText$1$2;
                } else {
                    bool = boolValueOf;
                    bVar4 = bVar;
                    i14 = 1;
                    NewUserLetterActivity$AnimatedText$1$1 newUserLetterActivity$AnimatedText$1$3 = new NewUserLetterActivity$AnimatedText$1$1(z, i, bVar4, bVar2, bVar3, null);
                    kd2Var3.k0(newUserLetterActivity$AnimatedText$1$3);
                    objO4 = newUserLetterActivity$AnimatedText$1$3;
                }
                int i19 = i11 >> 3;
                y00.e(kd2Var3, bool, (Function2) objO4);
                el8 el8VarX1 = n09.x0(and.p(el8Var, ((Number) bVar4.e()).floatValue()), 0.0f, ((Number) bVar2.e()).floatValue(), i14);
                float fFloatValue2 = ((Number) bVar3.e()).floatValue();
                el8 el8VarT2 = f0g.T(el8VarX1, fFloatValue2, fFloatValue2);
                if (c7dVar4 == null) {
                    c7dVar5 = c7d.d;
                } else {
                    c7dVar5 = c7dVar4;
                }
                kd2Var2 = kd2Var3;
                c6d.a(str, el8VarT2, j, (rk0) null, j2, (c95) null, g95Var3, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, i13, c7dVar5, kd2Var2, (i11 & 14) | 384 | (57344 & (i11 >> 6)) | (i19 & 3670016), (i11 << 3) & 458752, 98216);
                c7dVar3 = c7dVar4;
                g95Var2 = g95Var3;
                i12 = i13;
            } else {
                kd2Var2 = kd2Var3;
                kd2Var2.U();
                i12 = i5;
                c7dVar3 = c7dVar2;
            }
            wgaVarT = kd2Var2.t();
            if (wgaVarT != null) {
                wgaVarT.d = new Function2() { // from class: f29
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int i110 = NewUserLetterActivity.e;
                        int iX = hda.X(i3 | 1);
                        this.a.M1(str, z, i, el8Var, i12, j, j2, g95Var2, c7dVar3, (kd2) obj, iX, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i16 |= 24576;
        i5 = i2;
        if ((1572864 & i3) != 0) {
            if (kd2Var3.e(j2)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i16 |= i15;
        }
        i6 = i4 & 128;
        if (i6 != 0) {
            if ((12582912 & i3) == 0) {
                g95Var2 = g95Var;
                if (kd2Var3.f(g95Var2)) {
                    i7 = AudioRoutingController.DEVICE_OUTPUT_OUT_IP;
                } else {
                    i7 = 4194304;
                }
                i16 |= i7;
            }
            i8 = i4 & 256;
            if (i8 != 0) {
                i10 = i16 | 100663296;
                c7dVar2 = c7dVar;
            } else {
                c7dVar2 = c7dVar;
                if (kd2Var3.f(c7dVar2)) {
                    i9 = AudioRoutingController.DEVICE_OUT_USB_HEADSET;
                } else {
                    i9 = 33554432;
                }
                i10 = i16 | i9;
            }
            i11 = i10;
            if ((i10 & 38347923) != 38347922) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (kd2Var3.R(i11 & 1, z2)) {
                if (i17 != 0) {
                    i13 = 1;
                } else {
                    i13 = i5;
                }
                if (i6 != 0) {
                    g95Var3 = null;
                } else {
                    g95Var3 = g95Var2;
                }
                if (i8 == 0) {
                }
                objO = kd2Var3.O();
                rs7Var = id2.a;
                if (objO == rs7Var) {
                    objO = u00.a(0.0f);
                    kd2Var3.k0(objO);
                }
                bVar = (b) objO;
                objO2 = kd2Var3.O();
                if (objO2 == rs7Var) {
                    objO2 = u00.a(20.0f);
                    kd2Var3.k0(objO2);
                }
                bVar2 = (b) objO2;
                objO3 = kd2Var3.O();
                if (objO3 == rs7Var) {
                    objO3 = u00.a(0.9f);
                    kd2Var3.k0(objO3);
                }
                bVar3 = (b) objO3;
                boolValueOf = Boolean.valueOf(z);
                zH = ((i11 & 112) == 32) | kd2Var3.h(bVar) | kd2Var3.h(bVar2) | kd2Var3.h(bVar3);
                objO4 = kd2Var3.O();
                if (zH) {
                    bool = boolValueOf;
                    bVar4 = bVar;
                    i14 = 1;
                    NewUserLetterActivity$AnimatedText$1$1 newUserLetterActivity$AnimatedText$1$4 = new NewUserLetterActivity$AnimatedText$1$1(z, i, bVar4, bVar2, bVar3, null);
                    kd2Var3.k0(newUserLetterActivity$AnimatedText$1$4);
                    objO4 = newUserLetterActivity$AnimatedText$1$4;
                } else {
                    bool = boolValueOf;
                    bVar4 = bVar;
                    i14 = 1;
                    NewUserLetterActivity$AnimatedText$1$1 newUserLetterActivity$AnimatedText$1$5 = new NewUserLetterActivity$AnimatedText$1$1(z, i, bVar4, bVar2, bVar3, null);
                    kd2Var3.k0(newUserLetterActivity$AnimatedText$1$5);
                    objO4 = newUserLetterActivity$AnimatedText$1$5;
                }
                int i110 = i11 >> 3;
                y00.e(kd2Var3, bool, (Function2) objO4);
                el8 el8VarX2 = n09.x0(and.p(el8Var, ((Number) bVar4.e()).floatValue()), 0.0f, ((Number) bVar2.e()).floatValue(), i14);
                float fFloatValue3 = ((Number) bVar3.e()).floatValue();
                el8 el8VarT3 = f0g.T(el8VarX2, fFloatValue3, fFloatValue3);
                if (c7dVar4 == null) {
                    c7dVar5 = c7d.d;
                } else {
                    c7dVar5 = c7dVar4;
                }
                kd2Var2 = kd2Var3;
                c6d.a(str, el8VarT3, j, (rk0) null, j2, (c95) null, g95Var3, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, i13, c7dVar5, kd2Var2, (i11 & 14) | 384 | (57344 & (i11 >> 6)) | (i110 & 3670016), (i11 << 3) & 458752, 98216);
                c7dVar3 = c7dVar4;
                g95Var2 = g95Var3;
                i12 = i13;
            } else {
                kd2Var2 = kd2Var3;
                kd2Var2.U();
                i12 = i5;
                c7dVar3 = c7dVar2;
            }
            wgaVarT = kd2Var2.t();
            if (wgaVarT != null) {
                wgaVarT.d = new Function2() { // from class: f29
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int i111 = NewUserLetterActivity.e;
                        int iX = hda.X(i3 | 1);
                        this.a.M1(str, z, i, el8Var, i12, j, j2, g95Var2, c7dVar3, (kd2) obj, iX, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i16 |= 12582912;
        g95Var2 = g95Var;
        i8 = i4 & 256;
        if (i8 != 0) {
            i10 = i16 | 100663296;
            c7dVar2 = c7dVar;
        } else {
            c7dVar2 = c7dVar;
            if (kd2Var3.f(c7dVar2)) {
                i9 = AudioRoutingController.DEVICE_OUT_USB_HEADSET;
            } else {
                i9 = 33554432;
            }
            i10 = i16 | i9;
        }
        i11 = i10;
        if ((i10 & 38347923) != 38347922) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (kd2Var3.R(i11 & 1, z2)) {
            if (i17 != 0) {
                i13 = 1;
            } else {
                i13 = i5;
            }
            if (i6 != 0) {
                g95Var3 = null;
            } else {
                g95Var3 = g95Var2;
            }
            if (i8 == 0) {
            }
            objO = kd2Var3.O();
            rs7Var = id2.a;
            if (objO == rs7Var) {
                objO = u00.a(0.0f);
                kd2Var3.k0(objO);
            }
            bVar = (b) objO;
            objO2 = kd2Var3.O();
            if (objO2 == rs7Var) {
                objO2 = u00.a(20.0f);
                kd2Var3.k0(objO2);
            }
            bVar2 = (b) objO2;
            objO3 = kd2Var3.O();
            if (objO3 == rs7Var) {
                objO3 = u00.a(0.9f);
                kd2Var3.k0(objO3);
            }
            bVar3 = (b) objO3;
            boolValueOf = Boolean.valueOf(z);
            zH = ((i11 & 112) == 32) | kd2Var3.h(bVar) | kd2Var3.h(bVar2) | kd2Var3.h(bVar3);
            objO4 = kd2Var3.O();
            if (zH) {
                bool = boolValueOf;
                bVar4 = bVar;
                i14 = 1;
                NewUserLetterActivity$AnimatedText$1$1 newUserLetterActivity$AnimatedText$1$6 = new NewUserLetterActivity$AnimatedText$1$1(z, i, bVar4, bVar2, bVar3, null);
                kd2Var3.k0(newUserLetterActivity$AnimatedText$1$6);
                objO4 = newUserLetterActivity$AnimatedText$1$6;
            } else {
                bool = boolValueOf;
                bVar4 = bVar;
                i14 = 1;
                NewUserLetterActivity$AnimatedText$1$1 newUserLetterActivity$AnimatedText$1$7 = new NewUserLetterActivity$AnimatedText$1$1(z, i, bVar4, bVar2, bVar3, null);
                kd2Var3.k0(newUserLetterActivity$AnimatedText$1$7);
                objO4 = newUserLetterActivity$AnimatedText$1$7;
            }
            int i111 = i11 >> 3;
            y00.e(kd2Var3, bool, (Function2) objO4);
            el8 el8VarX3 = n09.x0(and.p(el8Var, ((Number) bVar4.e()).floatValue()), 0.0f, ((Number) bVar2.e()).floatValue(), i14);
            float fFloatValue4 = ((Number) bVar3.e()).floatValue();
            el8 el8VarT4 = f0g.T(el8VarX3, fFloatValue4, fFloatValue4);
            if (c7dVar4 == null) {
                c7dVar5 = c7d.d;
            } else {
                c7dVar5 = c7dVar4;
            }
            kd2Var2 = kd2Var3;
            c6d.a(str, el8VarT4, j, (rk0) null, j2, (c95) null, g95Var3, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, i13, c7dVar5, kd2Var2, (i11 & 14) | 384 | (57344 & (i11 >> 6)) | (i111 & 3670016), (i11 << 3) & 458752, 98216);
            c7dVar3 = c7dVar4;
            g95Var2 = g95Var3;
            i12 = i13;
        } else {
            kd2Var2 = kd2Var3;
            kd2Var2.U();
            i12 = i5;
            c7dVar3 = c7dVar2;
        }
        wgaVarT = kd2Var2.t();
        if (wgaVarT != null) {
            wgaVarT.d = new Function2() { // from class: f29
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i112 = NewUserLetterActivity.e;
                    int iX = hda.X(i3 | 1);
                    this.a.M1(str, z, i, el8Var, i12, j, j2, g95Var2, c7dVar3, (kd2) obj, iX, i4);
                    return Unit.a;
                }
            };
        }
    }

    public final void P1(int i, int i2, kd2 kd2Var, Function0 function0) {
        int i3;
        int i4;
        function0.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-341382659);
        int i5 = i2 | (um5Var.d(i) ? 4 : 2) | (um5Var.h(function0) ? 32 : 16) | (um5Var.f(this) ? 256 : 128);
        if (um5Var.R(i5 & 1, (i5 & 147) != 146)) {
            ze6 ze6VarP = a10.p(a10.M0("button_pulse", um5Var, 0), 1.0f, 1.05f, wr0.x(wr0.V(1000, 0, nb4.d, 2), RepeatMode.Reverse, 0L, 4), "scale", um5Var, 29112, 0);
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarD0 = n10.d0(el8VarE, 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0(f), 7);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarD0);
            uc2.r0.getClass();
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(d67.T);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, e08.i);
            ep.P(um5Var, oq9VarL, e08.h);
            ep.P(um5Var, Integer.valueOf(iHashCode), e08.j);
            ep.N(um5Var);
            ep.P(um5Var, el8VarA, e08.g);
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 147) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 62) / 375.0f));
            float fFloatValue = ((Number) ze6VarP.d.getValue()).floatValue();
            el8 el8VarT = f0g.T(el8VarM, fFloatValue, fFloatValue);
            boolean z = (i5 & 112) == 32;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new xy7(17, function0);
                um5Var.k0(objO);
            }
            el8 el8VarQ = bzb.q(d60.B(wt6.h0(el8VarT, (Function0) objO, um5Var, 0), n10.e0(R.mipmap.ic_letter_page_bt, um5Var, 0), km2.g, 0.0f, (m52) null, 54), 3);
            if (i == 3) {
                i3 = -2029087760;
                i4 = R.string.letter_page_open;
            } else {
                i3 = -2029086218;
                i4 = R.string.letter_page_next;
            }
            c6d.a(gs7.l(um5Var, i3, i4, um5Var, false), el8VarQ, n10.d(4284621313L), (rk0) null, n43.B(um5Var, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            long j = 4294967295L;
            c6d.a(rja.H(um5Var, R.string.letter_page_from_ligo), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 0.0f, 13), n10.d((i == 1 || i == 3) ? 4294967295L : 4280224516L), (rk0) null, n43.B(um5Var, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 0, 0, 262120);
            String dateTimeString = TimeUtils.getDateTimeString(((Number) this.d.getValue()).longValue(), "yyyy-MM-dd");
            dateTimeString.getClass();
            String strG = rja.G(R.string.string2, new Object[]{"[GMT+7]", dateTimeString}, um5Var);
            long jB = n43.B(um5Var, 10);
            if (i != 1 && i != 3) {
                j = 4280224516L;
            }
            c6d.a(strG, n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((float) ((((double) ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 1.5d) / 375.0d)), 0.0f, 0.0f, 13), n10.d(j), (rk0) null, jB, (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 0, 0, 262120);
            um5Var = um5Var;
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new iw(this, i, function0, i2, 14);
        }
    }

    public final boolean blackBottomBar() {
        return false;
    }

    public final boolean blackStatusBar() {
        return false;
    }

    public final boolean needMarginBottomBar() {
        return false;
    }

    public final void onCreate(Bundle bundle) {
        boe zneVar;
        super.onCreate(bundle);
        Window window = getWindow();
        e3c e3cVar = new e3c(getWindow().getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        zneVar.v(2);
        kb2.a(this, new androidx.compose.runtime.internal.a(273575670, true, new bl(this, 7)));
    }

    public final void s1(boolean z, int i, String str, kd2 kd2Var, int i2) {
        b bVar;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-53881056);
        int i3 = i2 | (um5Var.g(z) ? 4 : 2) | (um5Var.f(str) ? 256 : 128);
        if (um5Var.R(i3 & 1, (i3 & 147) != 146)) {
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (objO == rs7Var) {
                objO = u00.a(0.0f);
                um5Var.k0(objO);
            }
            b bVar2 = (b) objO;
            Object objO2 = um5Var.O();
            if (objO2 == rs7Var) {
                objO2 = u00.a(0.0f);
                um5Var.k0(objO2);
            }
            b bVar3 = (b) objO2;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = um5Var.h(bVar2) | ((i3 & 14) == 4) | um5Var.h(bVar3);
            Object objO3 = um5Var.O();
            if (zH || objO3 == rs7Var) {
                bVar = bVar2;
                objO3 = new NewUserLetterActivity$AnimatedAvatar$1$1(z, i, bVar, bVar3, null);
                um5Var.k0(objO3);
            } else {
                bVar = bVar2;
            }
            y00.e(um5Var, boolValueOf, (Function2) objO3);
            el8 el8VarL = bzb.l(bl8.a, ((ee3) um5Var.j(te2.h)).n0((((Context) um5Var.j(fp.b)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f));
            float fFloatValue = ((Number) bVar.e()).floatValue();
            and.b(str, "Avatar", n0f.f(and.p(f0g.T(el8VarL, fFloatValue, fFloatValue), ((Number) bVar3.e()).floatValue()), i4b.a), km2.a, (r52) null, um5Var, ((i3 >> 6) & 14) | 1572912, 1976);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ss(this, z, i, str, i2, 4);
        }
    }

    public final void u1(boolean z, int i, androidx.compose.runtime.internal.a aVar, kd2 kd2Var, int i2) {
        b bVar;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1572689429);
        int i3 = i2 | (um5Var.g(z) ? 4 : 2);
        if (um5Var.R(i3 & 1, (i3 & 147) != 146)) {
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (objO == rs7Var) {
                objO = u00.a(0.0f);
                um5Var.k0(objO);
            }
            b bVar2 = (b) objO;
            Object objO2 = um5Var.O();
            if (objO2 == rs7Var) {
                objO2 = u00.a(30.0f);
                um5Var.k0(objO2);
            }
            b bVar3 = (b) objO2;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = ((i3 & 14) == 4) | um5Var.h(bVar2) | um5Var.h(bVar3);
            Object objO3 = um5Var.O();
            if (zH || objO3 == rs7Var) {
                bVar = bVar2;
                objO3 = new NewUserLetterActivity$AnimatedButton$1$1(z, i, bVar, bVar3, null);
                um5Var.k0(objO3);
            } else {
                bVar = bVar2;
            }
            y00.e(um5Var, boolValueOf, (Function2) objO3);
            el8 el8VarX0 = n09.x0(and.p(bl8.a, ((Number) bVar.e()).floatValue()), 0.0f, ((Number) bVar3.e()).floatValue(), 1);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarX0);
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
            aVar.invoke(um5Var, 6);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ss(this, z, i, aVar, i2, 3);
        }
    }

    @Override // com.wooya.mobile.base.activity.BasePActivity, com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}