package com.wooya.mobile.ui.search;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.c;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.j;
import androidx.compose.ui.graphics.painter.a;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import com.wooya.mobile.ui.search.viewmodel.SearchHotPagerViewModel;
import defpackage.dz7;
import defpackage.fu;
import defpackage.gs7;
import defpackage.gw2;
import defpackage.js5;
import defpackage.nga;
import defpackage.ogb;
import defpackage.s16;
import io.agora.rtc2.RtcEngineConfig;
import io.agora.rtc2.internal.AudioRoutingController;
import io.agora.rtc2.internal.Marshallable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

public final class SearchHotPagerFragment extends Fragment {
    /* JADX WARN: Code duplicated, block: B:108:0x0542  */
    /* JADX WARN: Code duplicated, block: B:111:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:113:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:116:0x061c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0620  */
    /* JADX WARN: Code duplicated, block: B:120:0x065a  */
    /* JADX WARN: Code duplicated, block: B:123:0x069d  */
    /* JADX WARN: Code duplicated, block: B:125:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:127:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:128:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:130:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:131:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:133:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:135:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:138:0x077b  */
    /* JADX WARN: Code duplicated, block: B:139:0x077f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0791  */
    /* JADX WARN: Code duplicated, block: B:144:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:146:0x0802  */
    /* JADX WARN: Code duplicated, block: B:147:0x0861  */
    /* JADX WARN: Code duplicated, block: B:150:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:152:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:154:0x091d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0921  */
    /* JADX WARN: Code duplicated, block: B:157:0x093a  */
    /* JADX WARN: Code duplicated, block: B:160:0x095a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0966  */
    /* JADX WARN: Code duplicated, block: B:164:0x0969  */
    /* JADX WARN: Code duplicated, block: B:165:0x0973  */
    /* JADX WARN: Code duplicated, block: B:167:0x0976  */
    /* JADX WARN: Code duplicated, block: B:168:0x0980  */
    /* JADX WARN: Code duplicated, block: B:170:0x0983  */
    /* JADX WARN: Code duplicated, block: B:171:0x098d  */
    /* JADX WARN: Code duplicated, block: B:174:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:177:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0a23  */
    /* JADX WARN: Code duplicated, block: B:181:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:183:0x0a38  */
    /* JADX WARN: Code duplicated, block: B:205:0x0b2a  */
    /* JADX WARN: Code duplicated, block: B:207:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:224:0x0c3b  */
    /* JADX WARN: Code duplicated, block: B:229:0x0c4a  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x028d  */
    /* JADX WARN: Code duplicated, block: B:90:0x037b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0381  */
    /* JADX WARN: Code duplicated, block: B:95:0x039e  */
    public final void R6(int i, final int i2, ogb ogbVar, final a aVar, final a aVar2, final Function0 function0, kd2 kd2Var, final int i3) {
        int i4;
        float f;
        lm2 lm2Var;
        wa1 wa1Var;
        wa1 wa1Var2;
        Function0 function1;
        Function2 function2;
        el8 el8VarK;
        long j;
        String str;
        int i5;
        long jD;
        long j2;
        long jD2;
        lm2 lm2Var2;
        bl8 bl8Var;
        boolean z;
        String strG;
        long jD3;
        final ogb ogbVar2 = ogbVar;
        o11 o11Var = kd6.f;
        ogbVar2.getClass();
        List list = ogbVar2.j;
        aVar.getClass();
        function0.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-98907606);
        int i6 = (i3 & 6) == 0 ? (um5Var.d(i) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i6 |= um5Var.d(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= (i3 & AudioRoutingController.DEVICE_OUT_BLUETOOTH_A2DP_SPEAKER) == 0 ? um5Var.f(ogbVar2) : um5Var.h(ogbVar2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= (i3 & RtcEngineConfig.AreaCode.AREA_CODE_RU) == 0 ? um5Var.f(aVar) : um5Var.h(aVar) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL;
        }
        if ((i3 & 24576) == 0) {
            i6 |= (32768 & i3) == 0 ? um5Var.f(aVar2) : um5Var.h(aVar2) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE;
        }
        if ((196608 & i3) == 0) {
            i6 |= um5Var.h(function0) ? 131072 : 65536;
        }
        int i7 = i6;
        if (um5Var.R(i7 & 1, (i7 & 74899) != 74898)) {
            bl8 bl8Var2 = bl8.a;
            el8 el8VarE = bzb.e(bl8Var2, 1.0f);
            d84 d84Var = fp.b;
            float f2 = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 58) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarG = bzb.g(el8VarE, ((ee3) um5Var.j(d84Var2)).n0(f2));
            boolean z2 = (i7 & 458752) == 131072;
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (z2 || objO == obj) {
                objO = new nga(29, function0);
                um5Var.k0(objO);
            }
            el8 el8VarM = ml2.m(el8VarG, false, (String) null, (Function0) objO, 15);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarM);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z3 = um5Var.S;
            Function0 function3 = d67.T;
            if (z3) {
                um5Var.k(function3);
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
            Function2 function4 = e08.g;
            ep.P(um5Var, el8VarA, function4);
            el8 el8VarG2 = bzb.g(bzb.e(bl8Var2, 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 58) / 375.0f));
            if (i2 != 0) {
                if (i2 == 1) {
                    f = 0.75f;
                } else if (i2 == 2) {
                    f = 0.5f;
                }
                lm2Var = km2.g;
                n10.f(aVar, (String) null, el8VarG2, (wl) null, lm2Var, f, (m52) null, um5Var, 24632 | ((i7 >> 9) & 14), 72);
                wa1Var = wa1.a;
                if (aVar2 != null) {
                    um5Var.a0(1948262255);
                    wa1Var2 = wa1Var;
                    n10.f(aVar2, (String) null, wa1Var.a(bzb.m(n10.d0(bl8Var2, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f)), o11Var), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56 | ((i7 >> 12) & 14), 120);
                    um5Var.p(false);
                } else {
                    wa1Var2 = wa1Var;
                    um5Var.a0(1948605239);
                    c6d.a(String.valueOf(i2 + 1), wa1Var2.a(n10.d0(bl8Var2, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 0.0f, 14), o11Var), n10.d(4290025881L), (rk0) null, n43.B(um5Var, 14), new c95(1), g95.h, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 262024);
                    um5Var.p(false);
                }
                el8 el8VarA2 = wa1Var2.a(bzb.l(n10.d0((el8) 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x035b: INVOKE (r1v7 'el8VarA2' el8) = 
                      (r1v6 'wa1Var2' wa1)
                      (wrap el8:0x0357: INVOKE 
                      (wrap el8:0x0334: INVOKE 
                      (wrap el8:?: CAST (el8) (r18v1 ?? I:el8))
                      (wrap float:0x0326: INVOKE 
                      (wrap ee3:0x0324: CHECK_CAST (ee3) (wrap java.lang.Object:0x0320: INVOKE (r12v1 'um5Var' um5), (r11v9 'd84Var2' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:93)))
                      (wrap float:0x031e: ARITH (wrap int:0x031b: ARITH (wrap int:0x0319: IGET 
                      (wrap android.util.DisplayMetrics:0x0315: INVOKE 
                      (wrap android.content.res.Resources:0x0311: INVOKE 
                      (wrap android.content.Context:0x030f: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x030b: INVOKE (r12v1 'um5Var' um5), (r10v1 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:89)))
                     VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:91))
                     VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:91))
                     A[WRAPPED] (LINE:92) android.util.DisplayMetrics.widthPixels int) * (32 int) A[WRAPPED] (LINE:92)) / (375.0f float) A[WRAPPED] (LINE:92))
                     INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:94))
                      (0.0f float)
                      (0.0f float)
                      (0.0f float)
                      (14 int)
                     STATIC call: n10.d0(el8, float, float, float, float, int):el8 A[WRAPPED] (LINE:95))
                      (wrap float:0x0353: INVOKE 
                      (wrap ee3:0x0351: CHECK_CAST (ee3) (wrap java.lang.Object:0x034d: INVOKE (r12v1 'um5Var' um5), (r11v9 'd84Var2' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:100)))
                      (wrap float:0x034b: ARITH (wrap int:0x0348: ARITH (wrap int:0x0346: IGET 
                      (wrap android.util.DisplayMetrics:0x0342: INVOKE 
                      (wrap android.content.res.Resources:0x033e: INVOKE 
                      (wrap android.content.Context:0x033c: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x0338: INVOKE (r12v1 'um5Var' um5), (r10v1 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:96)))
                     VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:98))
                     VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:98))
                     A[WRAPPED] (LINE:99) android.util.DisplayMetrics.widthPixels int) * (52 int) A[WRAPPED] (LINE:99)) / (375.0f float) A[WRAPPED] (LINE:99))
                     INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:101))
                     STATIC call: bzb.l(el8, float):el8 A[WRAPPED] (LINE:102))
                      (r6v0 'o11Var' o11)
                     VIRTUAL call: wa1.a(el8, wl):el8 A[DECLARE_VAR] (LINE:103) in method: com.wooya.mobile.ui.search.SearchHotPagerFragment.R6(int, int, ogb, androidx.compose.ui.graphics.painter.a, androidx.compose.ui.graphics.painter.a, kotlin.jvm.functions.Function0, kd2, int):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes5.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r18v1 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 3228
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.search.SearchHotPagerFragment.R6(int, int, ogb, androidx.compose.ui.graphics.painter.a, androidx.compose.ui.graphics.painter.a, kotlin.jvm.functions.Function0, kd2, int):void");
            }

            /* JADX WARN: Code duplicated, block: B:102:0x047b  */
            /* JADX WARN: Code duplicated, block: B:104:0x0481  */
            /* JADX WARN: Code duplicated, block: B:119:0x0648  */
            /* JADX WARN: Code duplicated, block: B:120:0x064e  */
            /* JADX WARN: Code duplicated, block: B:73:0x02cc  */
            /* JADX WARN: Code duplicated, block: B:75:0x02d9  */
            /* JADX WARN: Code duplicated, block: B:77:0x02dc  */
            /* JADX WARN: Code duplicated, block: B:78:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:80:0x02ea  */
            /* JADX WARN: Code duplicated, block: B:81:0x02f5  */
            /* JADX WARN: Code duplicated, block: B:83:0x02f8  */
            /* JADX WARN: Code duplicated, block: B:84:0x0303  */
            /* JADX WARN: Code duplicated, block: B:87:0x0342  */
            /* JADX WARN: Code duplicated, block: B:89:0x0345  */
            /* JADX WARN: Code duplicated, block: B:90:0x036b  */
            /* JADX WARN: Code duplicated, block: B:92:0x036e  */
            /* JADX WARN: Code duplicated, block: B:93:0x0393 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:94:0x0395  */
            /* JADX WARN: Code duplicated, block: B:95:0x03ba  */
            /* JADX WARN: Code duplicated, block: B:97:0x03bd  */
            /* JADX WARN: Code duplicated, block: B:98:0x03e2  */
            public final void S6(int i, List list, b bVar, Function1 function1, kd2 kd2Var, int i2) {
                int i3;
                Function0 function0;
                char c;
                int i4;
                int i5;
                Function0 function2;
                int i6;
                String strL;
                String strL2;
                Object objO;
                boolean z;
                Object s16Var;
                List listH;
                bVar.getClass();
                function1.getClass();
                um5 um5Var = (um5) kd2Var;
                um5Var.c0(-1143741054);
                int i7 = i2 | (um5Var.f(list) ? 32 : 16) | (um5Var.f(bVar) ? 256 : 128) | (um5Var.h(function1) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL) | (um5Var.h(this) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE);
                if (um5Var.R(i7 & 1, (i7 & 9363) != 9362)) {
                    d84 d84Var = fp.b;
                    float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f;
                    d84 d84Var2 = te2.h;
                    float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f);
                    bl8 bl8Var = bl8.a;
                    el8 el8VarD = t52.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.b(bzb.n(n10.d0(bl8Var, fN0, 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 264) / 375.0f)), 1.0f), k52.c);
                    boolean z2 = (i7 & 7168) == 2048;
                    Object objO2 = um5Var.O();
                    Object obj = id2.a;
                    int i8 = 3;
                    if (z2 || objO2 == obj) {
                        objO2 = new gw2(function1, i, i8);
                        um5Var.k0(objO2);
                    }
                    el8 el8VarU = fb9.U(el8VarD, (Function0) objO2, 5);
                    p68 p68VarC = ka1.c(kd6.c, false);
                    int iHashCode = Long.hashCode(um5Var.T);
                    oq9 oq9VarL = um5Var.l();
                    el8 el8VarA = rja.A(um5Var, el8VarU);
                    uc2.r0.getClass();
                    um5Var.e0();
                    boolean z3 = um5Var.S;
                    Function0 function3 = d67.T;
                    if (z3) {
                        um5Var.k(function3);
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
                    el8 el8VarG = bzb.g(bzb.e(bl8Var, 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 120) / 375.0f));
                    if (i == 1) {
                        i3 = R.mipmap.ic_search_hot_anchor_bg;
                    } else if (i == 2) {
                        i3 = R.mipmap.ic_search_ext_guild_bg;
                    } else if (i == 3) {
                        i3 = R.mipmap.ic_search_ext_user_bg;
                    } else {
                        i3 = i == 4 ? R.mipmap.ic_search_ext_anchor_bg : R.mipmap.ic_search_hot_room_bg;
                    }
                    n10.f(n10.e0(i3, um5Var, 0), (String) null, el8VarG, (wl) null, km2.g, 0.0f, (m52) null, um5Var, 24632, 104);
                    el8 el8VarD0 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13);
                    k62 k62VarA = i62.a(y00.c, kd6.o, um5Var, 0);
                    int iHashCode2 = Long.hashCode(um5Var.T);
                    oq9 oq9VarL2 = um5Var.l();
                    el8 el8VarA2 = rja.A(um5Var, el8VarD0);
                    um5Var.e0();
                    if (um5Var.S) {
                        function0 = function3;
                        um5Var.k(function0);
                    } else {
                        function0 = function3;
                        um5Var.n0();
                    }
                    ep.P(um5Var, k62VarA, q62Var);
                    ep.P(um5Var, oq9VarL2, q62Var2);
                    z8.v(iHashCode2, um5Var, q62Var3, um5Var);
                    ep.P(um5Var, el8VarA2, q62Var4);
                    el8 el8VarE = bzb.e(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 0.0f, 14), 1.0f);
                    o4b o4bVarA = n4b.a(y00.a, kd6.m, um5Var, 48);
                    int iHashCode3 = Long.hashCode(um5Var.T);
                    oq9 oq9VarL3 = um5Var.l();
                    el8 el8VarA3 = rja.A(um5Var, el8VarE);
                    um5Var.e0();
                    if (um5Var.S) {
                        um5Var.k(function0);
                    } else {
                        um5Var.n0();
                    }
                    ep.P(um5Var, o4bVarA, q62Var);
                    ep.P(um5Var, oq9VarL3, q62Var2);
                    z8.v(iHashCode3, um5Var, q62Var3, um5Var);
                    ep.P(um5Var, el8VarA3, q62Var4);
                    if (i == 1) {
                        i5 = R.mipmap.ic_search_hot_anchor;
                    } else {
                        if (i == 2) {
                            i5 = R.mipmap.ic_search_ext_guild;
                        } else {
                            c = 3;
                            if (i == 3) {
                                i4 = R.mipmap.ic_search_ext_user;
                            } else {
                                i4 = i == 4 ? R.mipmap.ic_search_ext_anchor : R.mipmap.ic_search_hot_room;
                            }
                        }
                        function2 = function0;
                        n10.f(n10.e0(i4, um5Var, 0), (String) null, (el8) null, (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 124);
                        if (i == 1) {
                            strL2 = gs7.l(um5Var, -1520526418, R.string.discover_hot_anchor, um5Var, false);
                        } else {
                            if (i == 2) {
                                strL2 = gs7.l(um5Var, -1520523632, R.string.search_rank_ext_guild, um5Var, false);
                            } else {
                                i6 = 3;
                                if (i == 3) {
                                    strL = gs7.l(um5Var, -1520520817, R.string.search_rank_ext_user, um5Var, false);
                                } else if (i == 4) {
                                    strL = gs7.l(um5Var, -1520517647, R.string.search_rank_ext_anchor, um5Var, false);
                                } else {
                                    strL = gs7.l(um5Var, -1520514961, R.string.search_rank_ext_room, um5Var, false);
                                }
                            }
                            el8 el8VarD1 = n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                            objO = um5Var.O();
                            if (objO == obj) {
                                if (i == 1) {
                                    listH = y42.h(new k52[]{new k52(n10.d(4294857310L)), new k52(n10.d(4294931026L))});
                                } else if (i == 2) {
                                    listH = y42.h(new k52[]{new k52(n10.d(4281710911L)), new k52(n10.d(4282631475L))});
                                } else if (i == i6) {
                                    listH = y42.h(new k52[]{new k52(n10.d(4294417950L)), new k52(n10.d(4294424592L))});
                                } else if (i == 4) {
                                    listH = y42.h(new k52[]{new k52(n10.d(4293868192L)), new k52(n10.d(4294206624L))});
                                } else {
                                    listH = y42.h(new k52[]{new k52(n10.d(4280689629L)), new k52(n10.d(4278883319L))});
                                }
                                objO = rs7.b(listH);
                                um5Var.k0(objO);
                            }
                            c6d.a(strL, el8VarD1, 0L, (rk0) null, n43.B(um5Var, 20), (c95) null, g95.j, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d((sc1) objO, 0L, (g95) null, (h85) null, (s5d) null, (lpb) null, 0L, (mx9) null, 33554430), um5Var, 1572864, 0, 130988);
                            um5Var.p(true);
                            if (list != null || list.isEmpty()) {
                                z = true;
                                um5Var.a0(907350611);
                                el8 el8VarE2 = bzb.e(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 4), 1.0f);
                                p68 p68VarC2 = ka1.c(kd6.g, false);
                                int iHashCode4 = Long.hashCode(um5Var.T);
                                oq9 oq9VarL4 = um5Var.l();
                                el8 el8VarA4 = rja.A(um5Var, el8VarE2);
                                um5Var.e0();
                                if (um5Var.S) {
                                    um5Var.k(function2);
                                } else {
                                    um5Var.n0();
                                }
                                ep.P(um5Var, p68VarC2, q62Var);
                                ep.P(um5Var, oq9VarL4, q62Var2);
                                z8.v(iHashCode4, um5Var, q62Var3, um5Var);
                                ep.P(um5Var, el8VarA4, q62Var4);
                                c6d.a(rja.H(um5Var, R.string.no_list_data), (el8) null, n10.d(4288256409L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
                                um5Var = um5Var;
                                um5Var.p(true);
                                um5Var.p(false);
                            } else {
                                um5Var.a0(908012616);
                                a aVarE0 = n10.e0(wr0.J(i, true), um5Var, 0);
                                a aVarE1 = n10.e0(wr0.J(i, false), um5Var, 0);
                                List listH2 = y42.h(new a[]{n10.e0(R.mipmap.ic_search_hot_ran1, um5Var, 0), n10.e0(R.mipmap.ic_search_hot_ran2, um5Var, 0), n10.e0(R.mipmap.ic_search_hot_ran3, um5Var, 0)});
                                el8 el8VarD2 = z8.d(1.0f, true, bzb.e(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 4), 1.0f));
                                v30 v30Var = new v30(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 6) / 375.0f), true, new kn(false));
                                boolean zH = um5Var.h(this) | ((i7 & 112) == 32) | um5Var.h(aVarE0) | um5Var.h(aVarE1) | um5Var.h(listH2);
                                Object objO3 = um5Var.O();
                                if (zH || objO3 == obj) {
                                    s16Var = new s16(i, aVarE0, aVarE1, this, list, listH2);
                                    um5Var.k0(s16Var);
                                } else {
                                    s16Var = objO3;
                                }
                                j6f.a(el8VarD2, bVar, (oj9) null, v30Var, (m11) null, (b25) null, false, (c) null, (Function1) s16Var, um5Var, (i7 >> 3) & 112, 492);
                                um5Var = um5Var;
                                um5Var.p(false);
                                z = true;
                            }
                            um5Var.p(z);
                            um5Var.p(z);
                        }
                        strL = strL2;
                        i6 = 3;
                        el8 el8VarD3 = n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                        objO = um5Var.O();
                        if (objO == obj) {
                            if (i == 1) {
                                listH = y42.h(new k52[]{new k52(n10.d(4294857310L)), new k52(n10.d(4294931026L))});
                            } else if (i == 2) {
                                listH = y42.h(new k52[]{new k52(n10.d(4281710911L)), new k52(n10.d(4282631475L))});
                            } else if (i == i6) {
                                listH = y42.h(new k52[]{new k52(n10.d(4294417950L)), new k52(n10.d(4294424592L))});
                            } else if (i == 4) {
                                listH = y42.h(new k52[]{new k52(n10.d(4293868192L)), new k52(n10.d(4294206624L))});
                            } else {
                                listH = y42.h(new k52[]{new k52(n10.d(4280689629L)), new k52(n10.d(4278883319L))});
                            }
                            objO = rs7.b(listH);
                            um5Var.k0(objO);
                        }
                        c6d.a(strL, el8VarD3, 0L, (rk0) null, n43.B(um5Var, 20), (c95) null, g95.j, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d((sc1) objO, 0L, (g95) null, (h85) null, (s5d) null, (lpb) null, 0L, (mx9) null, 33554430), um5Var, 1572864, 0, 130988);
                        um5Var.p(true);
                        if (list != null) {
                            z = true;
                            um5Var.a0(907350611);
                            el8 el8VarE3 = bzb.e(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 4), 1.0f);
                            p68 p68VarC3 = ka1.c(kd6.g, false);
                            int iHashCode5 = Long.hashCode(um5Var.T);
                            oq9 oq9VarL5 = um5Var.l();
                            el8 el8VarA5 = rja.A(um5Var, el8VarE3);
                            um5Var.e0();
                            if (um5Var.S) {
                                um5Var.k(function2);
                            } else {
                                um5Var.n0();
                            }
                            ep.P(um5Var, p68VarC3, q62Var);
                            ep.P(um5Var, oq9VarL5, q62Var2);
                            z8.v(iHashCode5, um5Var, q62Var3, um5Var);
                            ep.P(um5Var, el8VarA5, q62Var4);
                            c6d.a(rja.H(um5Var, R.string.no_list_data), (el8) null, n10.d(4288256409L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
                            um5Var = um5Var;
                            um5Var.p(true);
                            um5Var.p(false);
                        } else {
                            z = true;
                            um5Var.a0(907350611);
                            el8 el8VarE4 = bzb.e(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 4), 1.0f);
                            p68 p68VarC4 = ka1.c(kd6.g, false);
                            int iHashCode6 = Long.hashCode(um5Var.T);
                            oq9 oq9VarL6 = um5Var.l();
                            el8 el8VarA6 = rja.A(um5Var, el8VarE4);
                            um5Var.e0();
                            if (um5Var.S) {
                                um5Var.k(function2);
                            } else {
                                um5Var.n0();
                            }
                            ep.P(um5Var, p68VarC4, q62Var);
                            ep.P(um5Var, oq9VarL6, q62Var2);
                            z8.v(iHashCode6, um5Var, q62Var3, um5Var);
                            ep.P(um5Var, el8VarA6, q62Var4);
                            c6d.a(rja.H(um5Var, R.string.no_list_data), (el8) null, n10.d(4288256409L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
                            um5Var = um5Var;
                            um5Var.p(true);
                            um5Var.p(false);
                        }
                        um5Var.p(z);
                        um5Var.p(z);
                    }
                    i4 = i5;
                    c = 3;
                    function2 = function0;
                    n10.f(n10.e0(i4, um5Var, 0), (String) null, (el8) null, (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 124);
                    if (i == 1) {
                        strL2 = gs7.l(um5Var, -1520526418, R.string.discover_hot_anchor, um5Var, false);
                    } else {
                        if (i == 2) {
                            strL2 = gs7.l(um5Var, -1520523632, R.string.search_rank_ext_guild, um5Var, false);
                        } else {
                            i6 = 3;
                            if (i == 3) {
                                strL = gs7.l(um5Var, -1520520817, R.string.search_rank_ext_user, um5Var, false);
                            } else if (i == 4) {
                                strL = gs7.l(um5Var, -1520517647, R.string.search_rank_ext_anchor, um5Var, false);
                            } else {
                                strL = gs7.l(um5Var, -1520514961, R.string.search_rank_ext_room, um5Var, false);
                            }
                        }
                        el8 el8VarD4 = n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                        objO = um5Var.O();
                        if (objO == obj) {
                            if (i == 1) {
                                listH = y42.h(new k52[]{new k52(n10.d(4294857310L)), new k52(n10.d(4294931026L))});
                            } else if (i == 2) {
                                listH = y42.h(new k52[]{new k52(n10.d(4281710911L)), new k52(n10.d(4282631475L))});
                            } else if (i == i6) {
                                listH = y42.h(new k52[]{new k52(n10.d(4294417950L)), new k52(n10.d(4294424592L))});
                            } else if (i == 4) {
                                listH = y42.h(new k52[]{new k52(n10.d(4293868192L)), new k52(n10.d(4294206624L))});
                            } else {
                                listH = y42.h(new k52[]{new k52(n10.d(4280689629L)), new k52(n10.d(4278883319L))});
                            }
                            objO = rs7.b(listH);
                            um5Var.k0(objO);
                        }
                        c6d.a(strL, el8VarD4, 0L, (rk0) null, n43.B(um5Var, 20), (c95) null, g95.j, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d((sc1) objO, 0L, (g95) null, (h85) null, (s5d) null, (lpb) null, 0L, (mx9) null, 33554430), um5Var, 1572864, 0, 130988);
                        um5Var.p(true);
                        if (list != null) {
                            z = true;
                            um5Var.a0(907350611);
                            el8 el8VarE5 = bzb.e(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 4), 1.0f);
                            p68 p68VarC5 = ka1.c(kd6.g, false);
                            int iHashCode7 = Long.hashCode(um5Var.T);
                            oq9 oq9VarL7 = um5Var.l();
                            el8 el8VarA7 = rja.A(um5Var, el8VarE5);
                            um5Var.e0();
                            if (um5Var.S) {
                                um5Var.k(function2);
                            } else {
                                um5Var.n0();
                            }
                            ep.P(um5Var, p68VarC5, q62Var);
                            ep.P(um5Var, oq9VarL7, q62Var2);
                            z8.v(iHashCode7, um5Var, q62Var3, um5Var);
                            ep.P(um5Var, el8VarA7, q62Var4);
                            c6d.a(rja.H(um5Var, R.string.no_list_data), (el8) null, n10.d(4288256409L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
                            um5Var = um5Var;
                            um5Var.p(true);
                            um5Var.p(false);
                        } else {
                            z = true;
                            um5Var.a0(907350611);
                            el8 el8VarE6 = bzb.e(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 4), 1.0f);
                            p68 p68VarC6 = ka1.c(kd6.g, false);
                            int iHashCode8 = Long.hashCode(um5Var.T);
                            oq9 oq9VarL8 = um5Var.l();
                            el8 el8VarA8 = rja.A(um5Var, el8VarE6);
                            um5Var.e0();
                            if (um5Var.S) {
                                um5Var.k(function2);
                            } else {
                                um5Var.n0();
                            }
                            ep.P(um5Var, p68VarC6, q62Var);
                            ep.P(um5Var, oq9VarL8, q62Var2);
                            z8.v(iHashCode8, um5Var, q62Var3, um5Var);
                            ep.P(um5Var, el8VarA8, q62Var4);
                            c6d.a(rja.H(um5Var, R.string.no_list_data), (el8) null, n10.d(4288256409L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
                            um5Var = um5Var;
                            um5Var.p(true);
                            um5Var.p(false);
                        }
                        um5Var.p(z);
                        um5Var.p(z);
                    }
                    strL = strL2;
                    i6 = 3;
                    el8 el8VarD5 = n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                    objO = um5Var.O();
                    if (objO == obj) {
                        if (i == 1) {
                            listH = y42.h(new k52[]{new k52(n10.d(4294857310L)), new k52(n10.d(4294931026L))});
                        } else if (i == 2) {
                            listH = y42.h(new k52[]{new k52(n10.d(4281710911L)), new k52(n10.d(4282631475L))});
                        } else if (i == i6) {
                            listH = y42.h(new k52[]{new k52(n10.d(4294417950L)), new k52(n10.d(4294424592L))});
                        } else if (i == 4) {
                            listH = y42.h(new k52[]{new k52(n10.d(4293868192L)), new k52(n10.d(4294206624L))});
                        } else {
                            listH = y42.h(new k52[]{new k52(n10.d(4280689629L)), new k52(n10.d(4278883319L))});
                        }
                        objO = rs7.b(listH);
                        um5Var.k0(objO);
                    }
                    c6d.a(strL, el8VarD5, 0L, (rk0) null, n43.B(um5Var, 20), (c95) null, g95.j, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d((sc1) objO, 0L, (g95) null, (h85) null, (s5d) null, (lpb) null, 0L, (mx9) null, 33554430), um5Var, 1572864, 0, 130988);
                    um5Var.p(true);
                    if (list != null) {
                        z = true;
                        um5Var.a0(907350611);
                        el8 el8VarE7 = bzb.e(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 4), 1.0f);
                        p68 p68VarC7 = ka1.c(kd6.g, false);
                        int iHashCode9 = Long.hashCode(um5Var.T);
                        oq9 oq9VarL9 = um5Var.l();
                        el8 el8VarA9 = rja.A(um5Var, el8VarE7);
                        um5Var.e0();
                        if (um5Var.S) {
                            um5Var.k(function2);
                        } else {
                            um5Var.n0();
                        }
                        ep.P(um5Var, p68VarC7, q62Var);
                        ep.P(um5Var, oq9VarL9, q62Var2);
                        z8.v(iHashCode9, um5Var, q62Var3, um5Var);
                        ep.P(um5Var, el8VarA9, q62Var4);
                        c6d.a(rja.H(um5Var, R.string.no_list_data), (el8) null, n10.d(4288256409L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
                        um5Var = um5Var;
                        um5Var.p(true);
                        um5Var.p(false);
                    } else {
                        z = true;
                        um5Var.a0(907350611);
                        el8 el8VarE8 = bzb.e(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 4), 1.0f);
                        p68 p68VarC8 = ka1.c(kd6.g, false);
                        int iHashCode10 = Long.hashCode(um5Var.T);
                        oq9 oq9VarL10 = um5Var.l();
                        el8 el8VarA10 = rja.A(um5Var, el8VarE8);
                        um5Var.e0();
                        if (um5Var.S) {
                            um5Var.k(function2);
                        } else {
                            um5Var.n0();
                        }
                        ep.P(um5Var, p68VarC8, q62Var);
                        ep.P(um5Var, oq9VarL10, q62Var2);
                        z8.v(iHashCode10, um5Var, q62Var3, um5Var);
                        ep.P(um5Var, el8VarA10, q62Var4);
                        c6d.a(rja.H(um5Var, R.string.no_list_data), (el8) null, n10.d(4288256409L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
                        um5Var = um5Var;
                        um5Var.p(true);
                        um5Var.p(false);
                    }
                    um5Var.p(z);
                    um5Var.p(z);
                } else {
                    um5Var.U();
                }
                wga wgaVarT = um5Var.t();
                if (wgaVarT != null) {
                    wgaVarT.d = new fu(this, i, list, bVar, function1, i2);
                }
            }

            public final void T6(SearchHotPagerViewModel searchHotPagerViewModel, kd2 kd2Var, int i) {
                um5 um5Var = (um5) kd2Var;
                um5Var.c0(935323781);
                int i2 = i | 2 | (um5Var.h(this) ? 32 : 16);
                if (um5Var.R(i2 & 1, (i2 & 19) != 18)) {
                    um5Var.W();
                    if ((i & 1) == 0 || um5Var.A()) {
                        qde qdeVarA = or7.a(um5Var);
                        if (qdeVarA == null) {
                            l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        }
                        searchHotPagerViewModel = (SearchHotPagerViewModel) dl6.W(dka.a.b(SearchHotPagerViewModel.class), qdeVarA, (lde) null, lff.u(qdeVarA), um5Var);
                    } else {
                        um5Var.U();
                    }
                    um5Var.q();
                    mw8 mw8VarA = j.a(searchHotPagerViewModel.b, um5Var);
                    b bVarA = we7.a(0, 0, 3, um5Var);
                    um5Var.a0(1198000152);
                    IntRange intRange = new IntRange(1, 5, 1);
                    ArrayList arrayList = new ArrayList(z42.o(intRange, 10));
                    pi6 pi6VarB = intRange.b();
                    while (pi6VarB.c) {
                        pi6VarB.nextInt();
                        arrayList.add(we7.a(0, 0, 3, um5Var));
                    }
                    um5Var.p(false);
                    zg7 lifecycle = getViewLifecycleOwner().getLifecycle();
                    boolean zH = um5Var.h(lifecycle) | um5Var.f(bVarA) | um5Var.h(arrayList);
                    Object objO = um5Var.O();
                    rs7 rs7Var = id2.a;
                    if (zH || objO == rs7Var) {
                        objO = new SearchHotPagerFragment$SearchHotPagerViewScreen$1$1(lifecycle, bVarA, arrayList, null);
                        um5Var.k0(objO);
                    }
                    y00.g(bVarA, lifecycle, (Function2) objO, um5Var);
                    el8 el8VarB = bzb.b(bzb.e(bl8.a, 1.0f), 1.0f);
                    boolean zH2 = um5Var.h(this) | um5Var.f(mw8VarA) | um5Var.h(arrayList) | um5Var.h(searchHotPagerViewModel);
                    Object objO2 = um5Var.O();
                    if (zH2 || objO2 == rs7Var) {
                        objO2 = new ac0(this, arrayList, searchHotPagerViewModel, mw8VarA);
                        um5Var.k0(objO2);
                    }
                    j6f.b(el8VarB, bVarA, (oj9) null, (u30) null, (n11) null, (b25) null, false, (c) null, (Function1) objO2, um5Var, 6, 508);
                } else {
                    um5Var.U();
                }
                wga wgaVarT = um5Var.t();
                if (wgaVarT != null) {
                    wgaVarT.d = new js5(this, searchHotPagerViewModel, i, 23);
                }
            }

            public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
                layoutInflater.getClass();
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
                composeView.setViewCompositionStrategy(qy8.k);
                composeView.setContent(new androidx.compose.runtime.internal.a(2052689252, true, new dz7(this, 26)));
                return composeView;
            }
        }