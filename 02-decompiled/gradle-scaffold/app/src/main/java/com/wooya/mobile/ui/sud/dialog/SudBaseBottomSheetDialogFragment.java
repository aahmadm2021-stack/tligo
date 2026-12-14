package com.wooya.mobile.ui.sud.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment;
import com.wooya.mobile.ui.sud.ludo.activity.SudLudoGameHistoryActivity;
import com.wooya.mobile.ui.sud.ludo.activity.SudLudoRankActivity;
import defpackage.y8b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;

public abstract class SudBaseBottomSheetDialogFragment extends BaseComposeBottomSheetDialogFragment {
    public SudBaseBottomSheetDialogFragment() {
        a.b(new y8b(18));
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        boolean z;
        um5 um5Var = (um5) kd2Var;
        um5Var.a0(978472503);
        bl8 bl8Var = bl8.a;
        el8 el8VarE = bzb.e(bl8Var, 1.0f);
        d84 d84Var = fp.b;
        float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 590) / 375.0f;
        d84 d84Var2 = te2.h;
        el8 el8VarG = bzb.g(el8VarE, ((ee3) um5Var.j(d84Var2)).n0(f));
        final int i2 = 0;
        p68 p68VarC = ka1.c(kd6.c, false);
        int iHashCode = Long.hashCode(um5Var.T);
        oq9 oq9VarL = um5Var.l();
        el8 el8VarA = rja.A(um5Var, el8VarG);
        uc2.r0.getClass();
        um5Var.e0();
        boolean z2 = um5Var.S;
        kw3 kw3Var = d67.T;
        if (z2) {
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
        el8 el8VarD0 = n10.d0(bzb.c, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 89) / 375.0f), 0.0f, 0.0f, 13);
        String strX6 = X6();
        GameConfigBean.Companion companion = GameConfigBean.Companion;
        androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(strX6.equals(companion.getGAME_MARK_LUDO()) ? R.mipmap.ic_sud_ludu_game_open_dialog_bg : R.mipmap.ic_sud_domino_game_open_dialog_bg, um5Var, 0);
        ic4 ic4Var = km2.g;
        el8 el8VarB = d60.B(el8VarD0, aVarE0, ic4Var, 0.0f, (m52) null, 54);
        k62 k62VarA = i62.a(y00.c, kd6.o, um5Var, 0);
        int iHashCode2 = Long.hashCode(um5Var.T);
        oq9 oq9VarL2 = um5Var.l();
        el8 el8VarA2 = rja.A(um5Var, el8VarB);
        um5Var.e0();
        if (um5Var.S) {
            um5Var.k(kw3Var);
        } else {
            um5Var.n0();
        }
        ep.P(um5Var, k62VarA, q62Var);
        ep.P(um5Var, oq9VarL2, q62Var2);
        z8.v(iHashCode2, um5Var, q62Var3, um5Var);
        ep.P(um5Var, el8VarA2, q62Var4);
        el8 el8VarD1 = n10.d0(bzb.e(bl8Var, 1.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 6) / 375.0f), 0.0f, 0.0f, 13);
        o4b o4bVarA = n4b.a(y00.a, kd6.l, um5Var, 0);
        int iHashCode3 = Long.hashCode(um5Var.T);
        oq9 oq9VarL3 = um5Var.l();
        el8 el8VarA3 = rja.A(um5Var, el8VarD1);
        um5Var.e0();
        if (um5Var.S) {
            um5Var.k(kw3Var);
        } else {
            um5Var.n0();
        }
        ep.P(um5Var, o4bVarA, q62Var);
        ep.P(um5Var, oq9VarL3, q62Var2);
        z8.v(iHashCode3, um5Var, q62Var3, um5Var);
        ep.P(um5Var, el8VarA3, q62Var4);
        androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(R.mipmap.ic_sud_ludu_game_open_dialog_bt_record_bt_back, um5Var, 0);
        el8 el8VarF = wt6.f(um5Var, bzb.m(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 34) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 34) / 375.0f)));
        boolean zH = um5Var.h(this);
        Object objO = um5Var.O();
        rs7 rs7Var = id2.a;
        if (zH || objO == rs7Var) {
            objO = new Function0(this) { // from class: qfc
                public final /* synthetic */ SudBaseBottomSheetDialogFragment b;

                {
                    this.b = this;
                }

                public final Object invoke() {
                    int i3 = i2;
                    SudBaseBottomSheetDialogFragment sudBaseBottomSheetDialogFragment = this.b;
                    switch (i3) {
                        case 0:
                            try {
                                sudBaseBottomSheetDialogFragment.dismissAllowingStateLoss();
                                break;
                            } catch (Exception unused) {
                            }
                            break;
                        case 1:
                            sudBaseBottomSheetDialogFragment.Y6();
                            break;
                        case 2:
                            if (sudBaseBottomSheetDialogFragment.X6().equals(GameConfigBean.Companion.getGAME_MARK_DOMINO())) {
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_the_history_entry_icon_1760);
                            }
                            int i4 = SudLudoGameHistoryActivity.j;
                            Context contextRequireContext = sudBaseBottomSheetDialogFragment.requireContext();
                            contextRequireContext.getClass();
                            String strX7 = sudBaseBottomSheetDialogFragment.X6();
                            Intent intent = new Intent(contextRequireContext, SudLudoGameHistoryActivity.class);
                            intent.putExtra("gameMark", strX7);
                            contextRequireContext.startActivity(intent);
                            break;
                        default:
                            if (sudBaseBottomSheetDialogFragment.X6().equals(GameConfigBean.Companion.getGAME_MARK_DOMINO())) {
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_the_rank_1760);
                            }
                            int i5 = SudLudoRankActivity.e;
                            Context contextRequireContext2 = sudBaseBottomSheetDialogFragment.requireContext();
                            contextRequireContext2.getClass();
                            tgc.a(contextRequireContext2, sudBaseBottomSheetDialogFragment.X6());
                            break;
                    }
                    return Unit.a;
                }
            };
            um5Var.k0(objO);
        }
        n10.f(aVarE1, (String) null, ml2.m(el8VarF, false, (String) null, (Function0) objO, 15), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
        final int i3 = 1;
        if (X6().equals(companion.getGAME_MARK_DOMINO())) {
            um5Var.a0(1805849596);
            androidx.compose.ui.graphics.painter.a aVarE2 = n10.e0(R.mipmap.ic_sud_domino_game_open_dialog_bt_help, um5Var, 0);
            el8 el8VarM = bzb.m(n10.d0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 34) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 34) / 375.0f));
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == rs7Var) {
                objO2 = new Function0(this) { // from class: qfc
                    public final /* synthetic */ SudBaseBottomSheetDialogFragment b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i4 = i3;
                        SudBaseBottomSheetDialogFragment sudBaseBottomSheetDialogFragment = this.b;
                        switch (i4) {
                            case 0:
                                try {
                                    sudBaseBottomSheetDialogFragment.dismissAllowingStateLoss();
                                    break;
                                } catch (Exception unused) {
                                }
                                break;
                            case 1:
                                sudBaseBottomSheetDialogFragment.Y6();
                                break;
                            case 2:
                                if (sudBaseBottomSheetDialogFragment.X6().equals(GameConfigBean.Companion.getGAME_MARK_DOMINO())) {
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_the_history_entry_icon_1760);
                                }
                                int i5 = SudLudoGameHistoryActivity.j;
                                Context contextRequireContext = sudBaseBottomSheetDialogFragment.requireContext();
                                contextRequireContext.getClass();
                                String strX7 = sudBaseBottomSheetDialogFragment.X6();
                                Intent intent = new Intent(contextRequireContext, SudLudoGameHistoryActivity.class);
                                intent.putExtra("gameMark", strX7);
                                contextRequireContext.startActivity(intent);
                                break;
                            default:
                                if (sudBaseBottomSheetDialogFragment.X6().equals(GameConfigBean.Companion.getGAME_MARK_DOMINO())) {
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_the_rank_1760);
                                }
                                int i6 = SudLudoRankActivity.e;
                                Context contextRequireContext2 = sudBaseBottomSheetDialogFragment.requireContext();
                                contextRequireContext2.getClass();
                                tgc.a(contextRequireContext2, sudBaseBottomSheetDialogFragment.X6());
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            z = true;
            n10.f(aVarE2, (String) null, ml2.m(el8VarM, false, (String) null, (Function0) objO2, 15), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            um5Var.p(false);
        } else {
            z = true;
            um5Var.a0(1806448299);
            um5Var.p(false);
        }
        x77 x77Var = new x77(1.0f, z);
        int i4 = ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels;
        ka1.a(bzb.g(x77Var, ((ee3) um5Var.j(d84Var2)).n0(0.0f)), um5Var, 0);
        androidx.compose.ui.graphics.painter.a aVarE3 = n10.e0(R.mipmap.ic_sud_ludu_game_open_dialog_bt_record, um5Var, 0);
        el8 el8VarF2 = wt6.f(um5Var, bzb.m(n10.d0((el8) 
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x037a: INVOKE (r2v43 'el8VarF2' el8) = 
              (r8v1 'um5Var' um5)
              (wrap el8:0x0376: INVOKE 
              (wrap el8:0x0334: INVOKE 
              (wrap el8:?: CAST (el8) (r11v3 ?? I:el8))
              (0.0f float)
              (0.0f float)
              (wrap float:0x0329: INVOKE 
              (wrap ee3:0x0327: CHECK_CAST (ee3) (wrap java.lang.Object:0x0323: INVOKE (r8v1 'um5Var' um5), (r14v0 'd84Var2' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:804)))
              (wrap float:0x0321: ARITH (wrap int:0x031e: ARITH (wrap int:0x031c: IGET 
              (wrap android.util.DisplayMetrics:0x0318: INVOKE 
              (wrap android.content.res.Resources:0x0314: INVOKE 
              (wrap android.content.Context:0x0312: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x030e: INVOKE (r8v1 'um5Var' um5), (r12v0 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:783)))
             VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:789))
             VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:793))
             A[WRAPPED] (LINE:797) android.util.DisplayMetrics.widthPixels int) * (10 int) A[WRAPPED] (LINE:799)) / (375.0f float) A[WRAPPED] (LINE:802))
             INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:810))
              (0.0f float)
              (11 int)
             STATIC call: n10.d0(el8, float, float, float, float, int):el8 A[WRAPPED] (LINE:821))
              (wrap float:0x0353: INVOKE 
              (wrap ee3:0x0351: CHECK_CAST (ee3) (wrap java.lang.Object:0x034d: INVOKE (r8v1 'um5Var' um5), (r14v0 'd84Var2' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:846)))
              (wrap float:0x034b: ARITH (wrap int:0x0348: ARITH (wrap int:0x0346: IGET 
              (wrap android.util.DisplayMetrics:0x0342: INVOKE 
              (wrap android.content.res.Resources:0x033e: INVOKE 
              (wrap android.content.Context:0x033c: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x0338: INVOKE (r8v1 'um5Var' um5), (r12v0 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:825)))
             VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:831))
             VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:835))
             A[WRAPPED] (LINE:839) android.util.DisplayMetrics.widthPixels int) * (34 int) A[WRAPPED] (LINE:841)) / (375.0f float) A[WRAPPED] (LINE:844))
             INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:852))
              (wrap float:0x0372: INVOKE 
              (wrap ee3:0x0370: CHECK_CAST (ee3) (wrap java.lang.Object:0x036c: INVOKE (r8v1 'um5Var' um5), (r14v0 'd84Var2' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:877)))
              (wrap float:0x036a: ARITH (wrap int:0x0367: ARITH (wrap int:0x0365: IGET 
              (wrap android.util.DisplayMetrics:0x0361: INVOKE 
              (wrap android.content.res.Resources:0x035d: INVOKE 
              (wrap android.content.Context:0x035b: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x0357: INVOKE (r8v1 'um5Var' um5), (r12v0 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:856)))
             VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:862))
             VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:866))
             A[WRAPPED] (LINE:870) android.util.DisplayMetrics.widthPixels int) * (34 int) A[WRAPPED] (LINE:872)) / (375.0f float) A[WRAPPED] (LINE:875))
             INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:883))
             STATIC call: bzb.m(el8, float, float):el8 A[WRAPPED] (LINE:887))
             STATIC call: wt6.f(kd2, el8):el8 A[DECLARE_VAR] (LINE:891) in method: com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment.U6(kd2, int):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes5.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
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
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v3 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            */
        /*
            Method dump skipped, instruction units count: 1230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment.U6(kd2, int):void");
    }

    public void W6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.a0(1279328477);
        um5Var.p(false);
    }

    public abstract String X6();

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment, com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onStart() {
        FrameLayout frameLayoutFindViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (frameLayoutFindViewById = dialog.findViewById(R.id.design_bottom_sheet)) == null) {
            return;
        }
        BottomSheetBehavior bottomSheetBehaviorC = BottomSheetBehavior.C(frameLayoutFindViewById);
        bottomSheetBehaviorC.M(n10.I(requireContext(), 590.0f));
        bottomSheetBehaviorC.N(3);
    }

    public void Y6() {
    }
}