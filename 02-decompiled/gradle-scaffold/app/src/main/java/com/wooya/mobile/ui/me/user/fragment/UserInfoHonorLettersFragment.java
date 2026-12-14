package com.wooya.mobile.ui.me.user.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.pager.e;
import androidx.compose.runtime.j;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.letter.OfficialLetterBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.fragment.UserInfoHonorLettersFragment;
import com.wooya.mobile.ui.widget.dialog.d;
import defpackage.bwd;
import defpackage.ch5;
import defpackage.cwd;
import defpackage.ed2;
import defpackage.vxa;
import io.agora.rtc2.internal.AudioRoutingController;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h0;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 */
public final class UserInfoHonorLettersFragment extends BaseMvpFragment<c66, MinePresenter> implements c66, arb {
    public ch5 a;
    public boolean b;
    public final ta7 c;
    public List d;
    public UserInfo e;
    public UserInfo f;
    public cwd g;
    public final ta7 h;

    public UserInfoHonorLettersFragment() {
        final int i = 0;
        this.c = kotlin.a.b(new Function0(this) { // from class: xvd
            public final /* synthetic */ UserInfoHonorLettersFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                UserInfoHonorLettersFragment userInfoHonorLettersFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = userInfoHonorLettersFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("userId") : 0L);
                    default:
                        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        boolean z = (cacheLoginUserInfo != null ? cacheLoginUserInfo.getFamilyTeamId() : 0L) > 0;
                        Context contextRequireContext = userInfoHonorLettersFragment.requireContext();
                        contextRequireContext.getClass();
                        return new d(contextRequireContext, true, false, false, true, true, !z, false);
                }
            }
        });
        final int i2 = 1;
        this.h = kotlin.a.b(new Function0(this) { // from class: xvd
            public final /* synthetic */ UserInfoHonorLettersFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                UserInfoHonorLettersFragment userInfoHonorLettersFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = userInfoHonorLettersFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("userId") : 0L);
                    default:
                        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        boolean z = (cacheLoginUserInfo != null ? cacheLoginUserInfo.getFamilyTeamId() : 0L) > 0;
                        Context contextRequireContext = userInfoHonorLettersFragment.requireContext();
                        contextRequireContext.getClass();
                        return new d(contextRequireContext, true, false, false, true, true, !z, false);
                }
            }
        });
    }

    public final void N2() {
        cwd cwdVar = this.g;
        if (cwdVar == null || cwdVar.a() == null) {
            return;
        }
        String absolutePath = BaseApplication.INSTANCE.getApp().getCacheDir().getAbsolutePath();
        String str = File.separator;
        File file = new File(absolutePath + str + "letter" + str + "share.png");
        if (file.exists()) {
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new UserInfoHonorLettersFragment$shareDialogDelegateShareToPlatform$1$1(file, this, null), 1, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x067a  */
    /* JADX WARN: Code duplicated, block: B:101:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:104:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x070c  */
    /* JADX WARN: Code duplicated, block: B:107:0x070e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0726  */
    /* JADX WARN: Code duplicated, block: B:111:0x0728  */
    /* JADX WARN: Code duplicated, block: B:113:0x072b  */
    /* JADX WARN: Code duplicated, block: B:123:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:126:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:127:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:130:0x0849  */
    /* JADX WARN: Code duplicated, block: B:132:0x0864  */
    /* JADX WARN: Code duplicated, block: B:134:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:137:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:140:0x0904 A[PHI: r1
      0x0904: PHI (r1v38 cwd) = (r1v34 cwd), (r1v39 cwd) binds: [B:139:0x0902, B:135:0x08fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:141:0x0906  */
    /* JADX WARN: Code duplicated, block: B:144:0x091c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0922  */
    /* JADX WARN: Code duplicated, block: B:148:0x0930  */
    /* JADX WARN: Code duplicated, block: B:151:0x0970  */
    /* JADX WARN: Code duplicated, block: B:154:0x0983  */
    /* JADX WARN: Code duplicated, block: B:96:0x0657  */
    /* JADX WARN: Code duplicated, block: B:97:0x065d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    public final void R6(final cwd cwdVar, kd2 kd2Var, int i) {
        Function2 function2;
        bl8 bl8Var;
        q62 q62Var;
        q93 q93Var;
        int i2;
        np2 np2Var;
        ?? r5;
        q9a q9aVar;
        q9a q9aVar2;
        rs7 rs7Var;
        rs7 rs7Var2;
        boolean z;
        q93 q93Var2;
        np2 np2Var2;
        Object xqVar;
        rs7 rs7Var3;
        np2 np2Var3;
        int i3;
        boolean z2;
        q9a q9aVar3;
        q93 q93Var3;
        cwd cwdVar2;
        bl8 bl8Var2;
        u7c u7cVar;
        q93 q93Var4;
        final u7c u7cVar2;
        rs7 rs7Var4;
        wa1 wa1Var;
        boolean z3;
        boolean z4;
        final boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        q93 q93Var5;
        int i4;
        rs7 rs7Var5;
        int i5;
        boolean z9;
        boolean z10;
        int i6;
        cwd cwdVar3;
        boolean z11;
        boolean z12;
        Object objO;
        rs7 rs7Var6;
        boolean z13;
        String str;
        int i7;
        Object obj;
        boolean zG;
        Object objO2;
        rs7 rs7Var7;
        rs7 rs7Var8;
        boolean z14;
        final q93 q93Var6;
        final np2 np2Var4;
        ?? r6;
        boolean z15;
        Object obj2;
        h0 h0Var = cwdVar.d;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1862657445);
        int i8 = i | (um5Var.h(cwdVar) ? 4 : 2) | (um5Var.h(this) ? 32 : 16);
        int i9 = 5;
        if (um5Var.R(i8 & 1, (i8 & 19) != 18)) {
            um5Var.W();
            if ((i & 1) != 0 && !um5Var.A()) {
                um5Var.U();
            }
            um5Var.q();
            u7c u7cVarA = j.a(cwdVar.e, um5Var);
            Object objO3 = um5Var.O();
            rs7 rs7Var9 = id2.a;
            Object obj3 = objO3;
            if (objO3 == rs7Var9) {
                np2 np2VarS = y00.s(EmptyCoroutineContext.INSTANCE, um5Var);
                um5Var.k0(np2VarS);
                obj3 = np2VarS;
            }
            np2 np2Var5 = (np2) obj3;
            androidx.compose.foundation.lazy.b bVarA = we7.a(0, 0, 3, um5Var);
            boolean zF = um5Var.f(u7cVarA);
            Object objO4 = um5Var.O();
            Object obj4 = objO4;
            if (zF || objO4 == rs7Var9) {
                vxa vxaVar = new vxa(u7cVarA, i9);
                um5Var.k0(vxaVar);
                obj4 = vxaVar;
            }
            q93 q93VarB = rk9.b(0, (Function0) obj4, um5Var, 0, 3);
            Integer numValueOf = Integer.valueOf(((bwd) u7cVarA.getValue()).c);
            Integer numValueOf2 = Integer.valueOf(((bwd) u7cVarA.getValue()).b.size());
            Integer numValueOf3 = Integer.valueOf(bVarA.j().o);
            boolean zF2 = um5Var.f(u7cVarA) | um5Var.f(q93VarB) | um5Var.f(bVarA);
            Object objO5 = um5Var.O();
            Object obj5 = objO5;
            if (zF2 || objO5 == rs7Var9) {
                UserInfoHonorLettersFragment$UserInfoHonorLettersScreen$1$1 userInfoHonorLettersFragment$UserInfoHonorLettersScreen$1$1 = new UserInfoHonorLettersFragment$UserInfoHonorLettersScreen$1$1(q93VarB, bVarA, u7cVarA, null);
                um5Var.k0(userInfoHonorLettersFragment$UserInfoHonorLettersScreen$1$1);
                obj5 = userInfoHonorLettersFragment$UserInfoHonorLettersScreen$1$1;
            }
            y00.f(numValueOf, numValueOf2, numValueOf3, (Function2) obj5, um5Var);
            Integer numValueOf4 = Integer.valueOf(q93VarB.k());
            Boolean boolValueOf = Boolean.valueOf(((e) q93VarB).k.b());
            Integer numValueOf5 = Integer.valueOf(((bwd) u7cVarA.getValue()).b.size());
            int i10 = (i8 & 14) ^ 6;
            boolean zF3 = um5Var.f(u7cVarA) | um5Var.f(q93VarB) | ((i10 > 4 && um5Var.h(cwdVar)) || (i8 & 6) == 4);
            Object objO6 = um5Var.O();
            Object obj6 = objO6;
            if (zF3 || objO6 == rs7Var9) {
                UserInfoHonorLettersFragment$UserInfoHonorLettersScreen$2$1 userInfoHonorLettersFragment$UserInfoHonorLettersScreen$2$1 = new UserInfoHonorLettersFragment$UserInfoHonorLettersScreen$2$1(q93VarB, cwdVar, u7cVarA, null);
                um5Var.k0(userInfoHonorLettersFragment$UserInfoHonorLettersScreen$2$1);
                obj6 = userInfoHonorLettersFragment$UserInfoHonorLettersScreen$2$1;
            }
            y00.f(numValueOf4, boolValueOf, numValueOf5, (Function2) obj6, um5Var);
            ux4 ux4Var = bzb.c;
            o11 o11Var = kd6.c;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, ux4Var);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z16 = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z16) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            q62 q62Var2 = e08.i;
            ep.P(um5Var, p68VarC, q62Var2);
            Function2 function3 = e08.h;
            ep.P(um5Var, oq9VarL, function3);
            Integer numValueOf6 = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf6, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            boolean zIsEmpty = ((bwd) h0Var.getValue()).b.isEmpty();
            ic4 ic4Var = km2.g;
            bl8 bl8Var3 = bl8.a;
            if (zIsEmpty) {
                um5Var.a0(1178712898);
                androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_userhome_wear_letter_bg2, um5Var, 0);
                q9a q9aVar4 = fp.b;
                float f = (((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 343) / 375.0f;
                q9a q9aVar5 = te2.h;
                el8 el8VarE = yo2.e((ee3) um5Var.j(q9aVar5), (((Context) um5Var.j(q9aVar4)).getResources().getDisplayMetrics().widthPixels * 274) / 375.0f, bl8Var3, ((ee3) um5Var.j(q9aVar5)).n0(f), um5Var);
                r5 = 0;
                np2Var = np2Var5;
                function2 = function3;
                bl8Var = bl8Var3;
                q62Var = q62Var3;
                q93Var = q93VarB;
                i2 = i10;
                n10.f(aVarE0, (String) null, el8VarE, (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
                um5Var.p(false);
                q9aVar = q9aVar4;
                q9aVar2 = q9aVar5;
            } else {
                function2 = function3;
                bl8Var = bl8Var3;
                q62Var = q62Var3;
                q93Var = q93VarB;
                i2 = i10;
                np2Var = np2Var5;
                r5 = 0;
                um5Var.a0(1179171605);
                androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(R.mipmap.ic_userhome_wear_letter_bg, um5Var, 0);
                q9a q9aVar6 = fp.b;
                float f2 = (((Context) um5Var.j(q9aVar6)).getResources().getDisplayMetrics().widthPixels * 343) / 375.0f;
                q9a q9aVar7 = te2.h;
                n10.f(aVarE1, (String) null, yo2.e((ee3) um5Var.j(q9aVar7), (((Context) um5Var.j(q9aVar6)).getResources().getDisplayMetrics().widthPixels * 568) / 375.0f, bl8Var, ((ee3) um5Var.j(q9aVar7)).n0(f2), um5Var), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
                um5Var.p(false);
                q9aVar = q9aVar6;
                q9aVar2 = q9aVar7;
            }
            bl8 bl8Var4 = bl8Var;
            el8 el8VarD0 = n10.d0(bl8Var4, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(q9aVar)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 12);
            int i11 = (um5Var.f(u7cVarA) ? 1 : 0) | (((i2 <= 4 || !um5Var.h(cwdVar)) && (i8 & 6) != 4) ? r5 : 1) | (um5Var.h(this) ? 1 : 0);
            Object objO7 = um5Var.O();
            Object obj7 = objO7;
            if (i11 != 0 || objO7 == 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v1 java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 2727
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.me.user.fragment.UserInfoHonorLettersFragment.R6(cwd, kd2, int):void");
        }

        public final void S6(el8 el8Var, OfficialLetterBean officialLetterBean, boolean z, kd2 kd2Var, int i) {
            int i2;
            wa1 wa1Var;
            wa1 wa1Var2;
            el8 el8Var2;
            officialLetterBean.getClass();
            um5 um5Var = (um5) kd2Var;
            um5Var.c0(-1189578377);
            int i3 = i | (um5Var.f(el8Var) ? 4 : 2) | (um5Var.h(officialLetterBean) ? 32 : 16) | (um5Var.g(z) ? 256 : 128) | (um5Var.h(this) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL);
            if (um5Var.R(i3 & 1, (i3 & 1171) != 1170)) {
                p68 p68VarC = ka1.c(kd6.c, false);
                int iHashCode = Long.hashCode(um5Var.T);
                oq9 oq9VarL = um5Var.l();
                el8 el8VarA = rja.A(um5Var, el8Var);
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
                if (z) {
                    int type = officialLetterBean.getType();
                    OfficialLetterBean.Companion companion = OfficialLetterBean.Companion;
                    if (type == companion.getTYPE_GH()) {
                        i2 = R.mipmap.ic_letter_mini_1_open;
                    } else if (type == companion.getTYPE_JD()) {
                        i2 = R.mipmap.ic_letter_mini_2_open;
                    } else if (type == companion.getTYPE_ZB()) {
                        i2 = R.mipmap.ic_letter_mini_3_open;
                    } else if (type == companion.getTYPE_WG()) {
                        i2 = R.mipmap.ic_letter_mini_4_open;
                    } else {
                        i2 = type == companion.getTYPE_SR() ? R.mipmap.ic_letter_mini_5_open : R.mipmap.ic_letter_mini_6_open;
                    }
                } else {
                    int type2 = officialLetterBean.getType();
                    OfficialLetterBean.Companion companion2 = OfficialLetterBean.Companion;
                    if (type2 == companion2.getTYPE_GH()) {
                        i2 = R.mipmap.ic_letter_mini_1_close;
                    } else if (type2 == companion2.getTYPE_JD()) {
                        i2 = R.mipmap.ic_letter_mini_2_close;
                    } else if (type2 == companion2.getTYPE_ZB()) {
                        i2 = R.mipmap.ic_letter_mini_3_close;
                    } else if (type2 == companion2.getTYPE_WG()) {
                        i2 = R.mipmap.ic_letter_mini_4_close;
                    } else {
                        i2 = type2 == companion2.getTYPE_SR() ? R.mipmap.ic_letter_mini_5_close : R.mipmap.ic_letter_mini_6_close;
                    }
                }
                n10.f(n10.e0(i2, um5Var, 0), (String) null, wt6.V(bzb.c, officialLetterBean.getShowStatus() == 0), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                int showStatus = officialLetterBean.getShowStatus();
                wa1 wa1Var3 = wa1.a;
                el8 el8Var3 = bl8.a;
                if (showStatus == 0) {
                    um5Var.a0(-324685064);
                    androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_letter_mini_lock, um5Var, 0);
                    d84 d84Var = fp.b;
                    float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 21) / 375.0f;
                    d84 d84Var2 = te2.h;
                    wa1Var = wa1Var3;
                    n10.f(aVarE0, (String) null, bzb.l(wa1Var3.a(n10.d0(el8Var3, 0.0f, ((ee3) um5Var.j(d84Var2)).n0(f), 0.0f, 0.0f, 13), kd6.d), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                    um5Var.p(false);
                } else {
                    wa1Var = wa1Var3;
                    um5Var.a0(-324322767);
                    um5Var.p(false);
                }
                if (officialLetterBean.getRedRemind() == 1 && this.b) {
                    um5Var.a0(-324263402);
                    wa1Var2 = wa1Var;
                    el8Var2 = el8Var3;
                    el8 el8VarA2 = wa1Var2.a(el8Var2, kd6.e);
                    d84 d84Var3 = fp.b;
                    float f2 = (((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f;
                    d84 d84Var4 = te2.h;
                    ka1.a(n10.s(bzb.l(n10.d0(el8VarA2, 0.0f, ((ee3) um5Var.j(d84Var4)).n0(f2), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var4)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f)), n10.d(4294926948L), i4b.a), um5Var, 0);
                    um5Var.p(false);
                } else {
                    wa1Var2 = wa1Var;
                    el8Var2 = el8Var3;
                    um5Var.a0(-323960687);
                    um5Var.p(false);
                }
                if (z) {
                    um5Var.a0(-323927548);
                    ka1.a(n10.s(wa1Var2.b(el8Var2), n10.b(872415231), i4b.a), um5Var, 0);
                    um5Var.p(false);
                } else {
                    um5Var.a0(-323730543);
                    um5Var.p(false);
                }
                um5Var.p(true);
            } else {
                um5Var.U();
            }
            wga wgaVarT = um5Var.t();
            if (wgaVarT != null) {
                wgaVarT.d = new ed2(this, el8Var, officialLetterBean, z, i);
            }
        }

        public final void W0() {
            cwd cwdVar = this.g;
            if (cwdVar == null || cwdVar.a() == null) {
                return;
            }
            String absolutePath = BaseApplication.INSTANCE.getApp().getCacheDir().getAbsolutePath();
            String str = File.separator;
            File file = new File(absolutePath + str + "letter" + str + "share.png");
            if (file.exists()) {
                int i = DynamicCreateActivity.J;
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                String absolutePath2 = file.getAbsolutePath();
                absolutePath2.getClass();
                Intent intentPutExtra = new Intent(contextRequireContext, DynamicCreateActivity.class).putExtra("initImageUrl", new String[]{absolutePath2}).putExtra("initContent", getString(R.string.letter_share_content)).putExtra("isShare", true).putExtra("isSketch", false).putExtra("postEventId", FirebaseEventId.Letter_Share_dynamic_1780);
                intentPutExtra.getClass();
                startActivity(intentPutExtra);
            }
        }

        public final int getRootLayoutId() {
            return 0;
        }

        public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            layoutInflater.getClass();
            ch5 ch5VarBind = ch5.bind(layoutInflater.inflate(R.layout.fragment_userpage_honor_letters, viewGroup, false));
            ch5VarBind.getClass();
            this.a = ch5VarBind;
            return ch5VarBind.a;
        }

        public final void onViewCreated(View view, Bundle bundle) {
            view.getClass();
            super.onViewCreated(view, bundle);
            this.b = getMvpPresenter().isMyself(((Number) this.c.getValue()).longValue());
            this.f = this.e;
            List list = this.d;
            ArrayList arrayListJ = list != null ? CollectionsKt.J(list) : null;
            this.e = null;
            this.d = null;
            ch5 ch5Var = this.a;
            if (ch5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ch5Var.b.setContent(new androidx.compose.runtime.internal.a(-2121463568, true, new k1d(6, this, arrayListJ)));
            getChildFragmentManager().g0("UserInfoLetterSetDialog_RESULT", this, new m0d(this, 28));
        }
    }