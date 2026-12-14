package com.wooya.mobile.ui.me.setting.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import androidx.compose.foundation.pager.e;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.iv4;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;

public final class FeedBackUserRoomDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new iv4(this, 0));

    /* JADX WARN: Multi-variable type inference failed */
    public final void S6(kd2 kd2Var, int i) {
        Function0 function0;
        Function2 function2;
        e eVar;
        np2 np2Var;
        rs7 rs7Var;
        int i2;
        q9a q9aVar;
        el8 el8Var;
        rs7 rs7Var2;
        FeedBackUserRoomDialog feedBackUserRoomDialog;
        Object obj;
        rs7 rs7Var3;
        rs7 rs7Var4;
        FeedBackUserRoomDialog feedBackUserRoomDialog2 = this;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1038346877);
        int i3 = i | (um5Var.f(feedBackUserRoomDialog2) ? 4 : 2);
        int i4 = 1;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            int i5 = feedBackUserRoomDialog2.X6().size() == 1 ? 1 : 10000;
            int i6 = i3 & 14;
            boolean z = i6 == 4;
            Object objO = um5Var.O();
            rs7 rs7Var5 = id2.a;
            Object obj2 = objO;
            if (z || objO == rs7Var5) {
                iv4 iv4Var = new iv4(feedBackUserRoomDialog2, i4);
                um5Var.k0(iv4Var);
                obj2 = iv4Var;
            }
            final e eVarB = rk9.b(i5, (Function0) obj2, um5Var, 0, 2);
            Object objO2 = um5Var.O();
            Object obj3 = objO2;
            if (objO2 == rs7Var5) {
                np2 np2VarS = y00.s(EmptyCoroutineContext.INSTANCE, um5Var);
                um5Var.k0(np2VarS);
                obj3 = np2VarS;
            }
            final np2 np2Var2 = (np2) obj3;
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f;
            q9a q9aVar2 = te2.h;
            float fN0 = ((ee3) um5Var.j(q9aVar2)).n0(f);
            el8 el8Var2 = bl8.a;
            el8 el8VarM = bzb.m(n10.b0(el8Var2, fN0, 0.0f, 2), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 315) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH) / 375.0f));
            long j = k52.c;
            el8 el8VarD = t52.d((ee3) um5Var.j(q9aVar2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f, el8VarM, j);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarD);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z2 = um5Var.S;
            Function0 function1 = d67.T;
            if (z2) {
                um5Var.k(function1);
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
            Function2 function3 = e08.g;
            ep.P(um5Var, el8VarA, function3);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_dialog_close_mini, um5Var, 0);
            el8 el8VarZ = n10.Z(bzb.l(wa1.a.a(el8Var2, kd6.e), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 45) / 375.0f)), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f));
            boolean z3 = i6 == 4;
            Object objO3 = um5Var.O();
            Object obj4 = objO3;
            if (z3 || objO3 == rs7Var5) {
                iv4 iv4Var2 = new iv4(feedBackUserRoomDialog2, 2);
                um5Var.k0(iv4Var2);
                obj4 = iv4Var2;
            }
            n10.f(aVarE0, (String) null, ml2.m(el8VarZ, false, (String) null, (Function0) obj4, 15), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            m11 m11Var = kd6.p;
            ux4 ux4Var = bzb.c;
            k62 k62VarA = i62.a(y00.c, m11Var, um5Var, 48);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, ux4Var);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function1);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, function3);
            c6d.a(rja.H(um5Var, R.string.feedback_official_room), wt6.g(n10.b0(bzb.e(n10.d0(el8Var2, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), 1.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, g95.h, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744443), um5Var, 384, 24576, 114664);
            el8 el8VarB0 = n10.b0(bzb.e(n10.d0(el8Var2, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 42) / 375.0f), 0.0f, 0.0f, 13), 1.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 2);
            o4b o4bVarA = n4b.a(y00.d, kd6.m, um5Var, 54);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarB0);
            um5Var.e0();
            if (um5Var.S) {
                function0 = function1;
                um5Var.k(function0);
            } else {
                function0 = function1;
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, function3);
            if (X6().size() > 1) {
                um5Var.a0(550048376);
                final int i7 = 0;
                androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(R.mipmap.ic_dialog_arrow1, um5Var, 0);
                el8 el8VarF = yo2.f((ee3) um5Var.j(q9aVar2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f, bzb.l(n10.d0(el8Var2, 0.0f, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f), 0.0f, 11), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 48) / 375.0f)), um5Var);
                boolean zH = um5Var.h(np2Var2) | um5Var.f(eVarB);
                Object objO4 = um5Var.O();
                if (zH) {
                    rs7Var4 = rs7Var5;
                } else {
                    rs7Var4 = rs7Var5;
                    if (objO4 == rs7Var4) {
                    }
                    obj = objO4;
                    i2 = 0;
                    function2 = function3;
                    np2Var = np2Var2;
                    rs7Var = rs7Var4;
                    eVar = eVarB;
                    n10.f(aVarE1, (String) null, wt6.h0(el8VarF, (Function0) obj, um5Var, 0), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                    um5Var.p(false);
                }
                obj = objO4;
                Function0 function4 = new Function0() { // from class: com.wooya.mobile.ui.me.setting.dialog.a
                    public final Object invoke() {
                        switch (i7) {
                            case 0:
                                sxe.I(np2Var2, (CoroutineContext) null, (CoroutineStart) null, new FeedBackUserRoomDialog$GetComposeContent$1$2$1$1$1$1(eVarB, null), 3);
                                break;
                            default:
                                sxe.I(np2Var2, (CoroutineContext) null, (CoroutineStart) null, new FeedBackUserRoomDialog$GetComposeContent$1$2$1$3$1$1(eVarB, null), 3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(function4);
                Object obj5 = function4;
                obj5 = objO4;
                i2 = 0;
                function2 = function3;
                np2Var = np2Var2;
                rs7Var = rs7Var4;
                eVar = eVarB;
                n10.f(aVarE1, (String) null, wt6.h0(el8VarF, (Function0) obj5, um5Var, 0), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                um5Var.p(false);
            } else {
                function2 = function3;
                eVar = eVarB;
                np2Var = np2Var2;
                rs7Var = rs7Var5;
                i2 = 0;
                um5Var.a0(550768165);
                um5Var.p(false);
            }
            final e eVar2 = eVar;
            boolean z4 = i2;
            Function0 function5 = function0;
            rn2.d(eVar2, zk3.d((ee3) um5Var.j(q9aVar2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.l((el8) 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0516: INVOKE 
                  (r33v1 'eVar2' androidx.compose.foundation.pager.e)
                  (wrap el8:0x04dd: INVOKE 
                  (wrap ee3:0x04db: CHECK_CAST (ee3) (wrap java.lang.Object:0x04d7: INVOKE (r9v1 'um5Var' um5), (r8v0 'q9aVar2' q9a) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1240)))
                  (wrap float:0x04d5: ARITH (wrap int:0x04d2: ARITH (wrap int:0x04d0: IGET 
                  (wrap android.util.DisplayMetrics:0x04cc: INVOKE 
                  (wrap android.content.res.Resources:0x04c8: INVOKE 
                  (wrap android.content.Context:0x04c6: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x04c2: INVOKE (r9v1 'um5Var' um5), (r5v4 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1219)))
                 VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:1225))
                 VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:1229))
                 A[WRAPPED] (LINE:1233) android.util.DisplayMetrics.widthPixels int) * (8 int) A[WRAPPED] (LINE:1235)) / (375.0f float) A[WRAPPED] (LINE:1238))
                  (wrap el8:0x04be: INVOKE 
                  (wrap el8:?: CAST (el8) (r16v8 ?? I:??[OBJECT, ARRAY]))
                  (wrap float:0x04ba: INVOKE 
                  (wrap ee3:0x04b8: CHECK_CAST (ee3) (wrap java.lang.Object:0x04b4: INVOKE (r9v1 'um5Var' um5), (r8v0 'q9aVar2' q9a) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1205)))
                  (wrap float:0x04b2: ARITH (wrap int:0x04af: ARITH (wrap int:0x04ad: IGET 
                  (wrap android.util.DisplayMetrics:0x04a9: INVOKE 
                  (wrap android.content.res.Resources:0x04a5: INVOKE 
                  (wrap android.content.Context:0x04a3: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x049f: INVOKE (r9v1 'um5Var' um5), (r5v4 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1184)))
                 VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:1190))
                 VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:1194))
                 A[WRAPPED] (LINE:1198) android.util.DisplayMetrics.widthPixels int) * (100 int) A[WRAPPED] (LINE:1200)) / (375.0f float) A[WRAPPED] (LINE:1203))
                 INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:1211))
                 STATIC call: bzb.l(el8, float):el8 A[WRAPPED] (LINE:1215))
                 STATIC call: zk3.d(ee3, float, el8):el8 A[WRAPPED] (LINE:1246))
                  (wrap oj9:?: CAST (oj9) (null oj9))
                  (wrap tj9:?: CAST (tj9) (null tj9))
                  (0 int)
                  (0.0f float)
                  (wrap n11:?: CAST (n11) (null n11))
                  (wrap androidx.compose.foundation.gestures.snapping.b:?: CAST (androidx.compose.foundation.gestures.snapping.b) (null androidx.compose.foundation.gestures.snapping.b))
                  false
                  (wrap mz8:?: CAST (mz8) (null mz8))
                  (wrap q1c:?: CAST (q1c) (null q1c))
                  (wrap androidx.compose.foundation.c:?: CAST (androidx.compose.foundation.c) (null androidx.compose.foundation.c))
                  (wrap androidx.compose.runtime.internal.a:0x04eb: INVOKE 
                  (1594922334 int)
                  (wrap jv4:0x04e5: CONSTRUCTOR (r67v0 'this' com.wooya.mobile.ui.me.setting.dialog.FeedBackUserRoomDialog A[IMMUTABLE_TYPE, THIS]), (r12v7 'i2' int) A[MD:(java.lang.Object, int):void (m), WRAPPED] (LINE:1254) call: jv4.<init>(java.lang.Object, int):void type: CONSTRUCTOR)
                  (r9v1 'um5Var' um5)
                 STATIC call: t23.A(int, yi5, kd2):androidx.compose.runtime.internal.a A[WRAPPED] (LINE:1260))
                  (r9v1 'um5Var' um5)
                  (0 int)
                  (16380 int)
                 STATIC call: rn2.d(androidx.compose.foundation.pager.e, el8, oj9, tj9, int, float, n11, androidx.compose.foundation.gestures.snapping.b, boolean, mz8, q1c, androidx.compose.foundation.c, androidx.compose.runtime.internal.a, kd2, int, int):void (LINE:1303) in method: com.wooya.mobile.ui.me.setting.dialog.FeedBackUserRoomDialog.S6(kd2, int):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes5.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v8 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1882
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.me.setting.dialog.FeedBackUserRoomDialog.S6(kd2, int):void");
        }

        public final List X6() {
            return (List) this.b.getValue();
        }
    }