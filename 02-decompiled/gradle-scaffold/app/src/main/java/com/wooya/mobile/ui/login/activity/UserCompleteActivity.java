package com.wooya.mobile.ui.login.activity;

import com.wooya.mobile.R;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.compose.material3.g;
import androidx.lifecycle.c;
import cn.leo.bgdemo.e;
import com.android.installreferrer.api.InstallReferrerClient;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.model.ApiFailThrowable;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.presenter.login.ILoginMvpView;
import com.wooya.mobile.presenter.login.LoginPresenter;
import com.wooya.mobile.ui.MainActivity;
import com.wooya.mobile.ui.login.activity.UserCompleteActivity;
import defpackage.ebc;
import defpackage.kgc;
import defpackage.lzb;
import defpackage.ptd;
import defpackage.vgc;
import io.agora.rtc2.internal.AudioRoutingController;
import io.agora.rtc2.internal.Marshallable;
import java.io.File;
import java.util.Calendar;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

@ev2(LoginPresenter.class)
public final class UserCompleteActivity extends TakePhotoMvpActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView {
    public static final /* synthetic */ int m = 0;
    public InstallReferrerClient g;
    public Calendar i;
    public List j;
    public boolean k;
    public String l;
    public final ta7 c = kotlin.a.b(new ptd(this, 0));
    public final String d = "UserCompleteActivity";
    public final hm9 e = qi2.E(UiStateKt.toastDefault);
    public final hm9 f = qi2.E(UiStateKt.toastDefault);
    public String h = UiStateKt.toastDefault;

        @m43(c = "com.wooya.mobile.ui.login.activity.UserCompleteActivity$onRequestUserInfoUpdate$1", f = "UserCompleteActivity.kt", l = {356}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        final /* synthetic */ UserInfo $userInfo;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ UserCompleteActivity this$0;

                @m43(c = "com.wooya.mobile.ui.login.activity.UserCompleteActivity$onRequestUserInfoUpdate$1$1", f = "UserCompleteActivity.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C٠٠٠٦1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            final /* synthetic */ ApiFailThrowable $e;
            int label;
            final /* synthetic */ UserCompleteActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C٠٠٠٦1(UserCompleteActivity userCompleteActivity, ApiFailThrowable apiFailThrowable, in2<? super C٠٠٠٦1> in2Var) {
                super(2, in2Var);
                this.this$0 = userCompleteActivity;
                this.$e = apiFailThrowable;
            }

            public static final void invokeSuspend$lambda$0(UserCompleteActivity userCompleteActivity) {
                Set set = MainActivity.q;
                iff.Y(userCompleteActivity, userCompleteActivity.j);
                userCompleteActivity.dismissDialog();
                userCompleteActivity.finish();
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new C٠٠٠٦1(this.this$0, this.$e, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                this.this$0.dismissDialog();
                UserCompleteActivity userCompleteActivity = this.this$0;
                int i = UserCompleteActivity.m;
                jm3 mDialogManager = userCompleteActivity.getMDialogManager();
                if (mDialogManager != null) {
                    String message = this.$e.getMessage();
                    String string = this.this$0.getString(R.string.jump_go);
                    String string2 = this.this$0.getString(R.string.cancel);
                    final UserCompleteActivity userCompleteActivity2 = this.this$0;
                    mDialogManager.k(UiStateKt.toastDefault, message, string, string2, (String) null, true, new hm3() { // from class: com.wooya.mobile.ui.login.activity.b
                        public final void onOk() {
                            UserCompleteActivity.AnonymousClass1.C٠٠٠٦1.invokeSuspend$lambda$0(userCompleteActivity2);
                        }
                    });
                }
                return Unit.a;
            }
        }

                @m43(c = "com.wooya.mobile.ui.login.activity.UserCompleteActivity$onRequestUserInfoUpdate$1$2", f = "UserCompleteActivity.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ UserCompleteActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(UserCompleteActivity userCompleteActivity, in2<? super AnonymousClass2> in2Var) {
                super(2, in2Var);
                this.this$0 = userCompleteActivity;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass2(this.this$0, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                Set set = MainActivity.q;
                UserCompleteActivity userCompleteActivity = this.this$0;
                iff.Y(userCompleteActivity, userCompleteActivity.j);
                this.this$0.dismissDialog();
                this.this$0.finish();
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserInfo userInfo, UserCompleteActivity userCompleteActivity, in2<? super AnonymousClass1> in2Var) {
            super(2, in2Var);
            this.$userInfo = userInfo;
            this.this$0 = userCompleteActivity;
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$userInfo, this.this$0, in2Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            UserCompleteActivity userCompleteActivity;
            np2 np2Var = (np2) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    kotlin.b.b(obj);
                    DemoCache.setShowNewUser(false);
                    UserInfo userInfo = this.$userInfo;
                    FirebaseStatisticManager.onFirebaseEvent((userInfo == null || userInfo.gender != 1) ? FirebaseEventId.choose_gender_female : FirebaseEventId.choose_gender_male);
                    BranchTrackManager.completeRegistration(this.$userInfo);
                    String str = this.this$0.l;
                    if (!TextUtils.isEmpty(str != null ? StringsKt.b0(str).toString() : null)) {
                        UserCompleteActivity userCompleteActivity2 = this.this$0;
                        LoginPresenter mvpPresenter = userCompleteActivity2.getMvpPresenter();
                        String str2 = this.this$0.l;
                        this.L$0 = np2Var;
                        this.L$1 = userCompleteActivity2;
                        this.label = 1;
                        Object objInvitationCheckCode = mvpPresenter.invitationCheckCode(str2, this);
                        if (objInvitationCheckCode == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        userCompleteActivity = userCompleteActivity2;
                        obj = objInvitationCheckCode;
                    }
                    CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass2(this.this$0, null), 1, (Object) null);
                    return Unit.a;
                }
                if (i != 1) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                userCompleteActivity = (UserCompleteActivity) this.L$1;
                kotlin.b.b(obj);
                userCompleteActivity.j = (List) obj;
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass2(this.this$0, null), 1, (Object) null);
                return Unit.a;
            } catch (ApiFailThrowable e) {
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new C٠٠٠٦1(this.this$0, e, null), 1, (Object) null);
                return Unit.a;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0cc1  */
    /* JADX WARN: Code duplicated, block: B:132:0x0cd9  */
    /* JADX WARN: Code duplicated, block: B:135:0x0d18  */
    /* JADX WARN: Code duplicated, block: B:136:0x0d1e  */
    public final void X0(String str, String str2, String str3, String str4, kd2 kd2Var, int i) {
        Object obj;
        Function0 function0;
        mw8 mw8Var;
        int i2;
        Object obj2;
        Function0 function1;
        Object obj3;
        Function0 function2;
        mw8 mw8Var2;
        int i3;
        Object obj4;
        mw8 mw8Var3;
        Object obj5;
        Function0 function3;
        Function0 function4;
        rs7 rs7Var;
        final int i4;
        Object obj6;
        int i5;
        int i6;
        Object objO;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-435669660);
        int i7 = i | (um5Var.f(str) ? 4 : 2) | (um5Var.f(str2) ? 32 : 16) | (um5Var.f(str3) ? 256 : 128) | (um5Var.f(str4) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL) | (um5Var.h(this) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE);
        if (um5Var.R(i7 & 1, (i7 & 9363) != 9362)) {
            Object objO2 = um5Var.O();
            rs7 rs7Var2 = id2.a;
            if (objO2 == rs7Var2) {
                obj = objO2;
                hm9 hm9VarE = qi2.E(str3);
                um5Var.k0(hm9VarE);
                obj = hm9VarE;
            }
            obj = objO2;
            mw8 mw8Var4 = (mw8) obj;
            Object objO3 = um5Var.O();
            Object obj7 = objO3;
            if (objO3 == rs7Var2) {
                hm9 hm9VarE2 = qi2.E(1);
                um5Var.k0(hm9VarE2);
                obj7 = hm9VarE2;
            }
            mw8 mw8Var5 = (mw8) obj7;
            d84 d84Var = fp.b;
            Context context = (Context) um5Var.j(d84Var);
            boolean zF = um5Var.f(context);
            Object objO4 = um5Var.O();
            Object obj8 = objO4;
            if (zF || objO4 == rs7Var2) {
                ba6 ba6Var = new ba6(context);
                ba6Var.c = R.mipmap.ic_user_complete_bg;
                ha6.a(ba6Var, false);
                ba6Var.b().a(ia6.h, Boolean.FALSE);
                fa6 fa6VarA = ba6Var.a();
                um5Var.k0(fa6VarA);
                obj8 = fa6VarA;
            }
            fa6 fa6Var = (fa6) obj8;
            ux4 ux4Var = bzb.c;
            long j = k52.c;
            gia giaVar = n43.h;
            el8 el8VarS = n10.s(ux4Var, j, giaVar);
            o11 o11Var = kd6.c;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarS);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z = um5Var.S;
            Function0 function5 = d67.T;
            if (z) {
                um5Var.k(function5);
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
            ic4 ic4Var = km2.g;
            and.b(fa6Var, (String) null, ux4Var, ic4Var, (r52) null, um5Var, 1573296, 1976);
            el8 el8VarT0 = a10.T0(ux4Var, a10.O0(um5Var), true);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var, 48);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarT0);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function5);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            lzb.h(um5Var, 0);
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 44) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f);
            bl8 bl8Var = bl8.a;
            el8 el8VarP = bzb.p(bzb.g(bl8Var, fN0), 3);
            String strH = rja.H(um5Var, R.string.user_complete_info);
            long jD = n10.d(4281545523L);
            long jB = n43.B(um5Var, 18);
            g95 g95Var = g95.g;
            c6d.a(strH, el8VarP, jD, (rk0) null, jB, (c95) null, g95Var, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 262056);
            el8 el8VarL = bzb.l(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 33) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 92) / 375.0f));
            boolean zH = um5Var.h(this);
            Object objO5 = um5Var.O();
            Object obj9 = objO5;
            if (zH || objO5 == rs7Var2) {
                ptd ptdVar = new ptd(this, 1);
                um5Var.k0(ptdVar);
                obj9 = ptdVar;
            }
            el8 el8VarM = ml2.m(el8VarL, false, (String) null, (Function0) obj9, 15);
            p68 p68VarC2 = ka1.c(o11Var, false);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarM);
            um5Var.e0();
            if (um5Var.S) {
                function0 = function5;
                um5Var.k(function0);
            } else {
                function0 = function5;
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC2, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            h4b h4bVar = i4b.a;
            Function0 function6 = function0;
            and.b(TextUtils.isEmpty(str) ? str4 : str, (String) null, n0f.f(n10.Z(l06.j(n0f.f(ux4Var, h4bVar), ((ee3) um5Var.j(d84Var2)).n0(((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels / 375.0f), n10.d(4294345491L), h4bVar), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 5) / 375.0f)), h4bVar), km2.d, (r52) null, um5Var, 1572912, 1976);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_user_complete_avatar_select, um5Var, 0);
            o11 o11Var2 = kd6.k;
            wa1 wa1Var = wa1.a;
            n10.f(aVarE0, (String) null, bzb.l(n10.d0(wa1Var.a(bl8Var, o11Var2), 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 9) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 5) / 375.0f), 3), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f)), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            um5Var.p(true);
            el8 el8VarE = bzb.e(n10.d0(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 47) / 375.0f), 0.0f, 2), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13), 1.0f);
            String str5 = (String) mw8Var4.getValue();
            c7d c7dVar = new c7d(n10.d(4283253057L), n43.B(um5Var, 16), g95Var, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744440);
            long j2 = k52.f;
            y3d y3dVarC = g.c(j2, j2, 0L, n10.d(4294597490L), j2, j2, 0L, um5Var, 2147477199);
            Object objO6 = um5Var.O();
            if (objO6 == rs7Var2) {
                mw8Var = mw8Var4;
                i2 = 3;
                vgc vgcVar = new vgc(mw8Var, i2);
                um5Var.k0(vgcVar);
                obj2 = vgcVar;
            } else {
                mw8Var = mw8Var4;
                i2 = 3;
                obj2 = objO6;
            }
            mw8 mw8Var6 = mw8Var;
            n09.l(str5, (Function1) obj2, el8VarE, false, c7dVar, (Function2) null, (qvd) null, (zy6) null, (xy6) null, true, 1, 0, (ppb) null, y3dVarC, um5Var, 48, 113246208, 3801048);
            el8 el8VarS2 = n10.s(bzb.g(bzb.e(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 47) / 375.0f), 0.0f, 2), 1.0f), ((ee3) um5Var.j(d84Var2)).n0(((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels / 375.0f)), n10.d(4294234285L), giaVar);
            final int i8 = 0;
            ka1.a(el8VarS2, um5Var, 0);
            el8 el8VarG = bzb.g(bzb.e(n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 47) / 375.0f), 0.0f, 2), 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 138) / 375.0f));
            p68 p68VarC3 = ka1.c(o11Var, false);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarG);
            um5Var.e0();
            if (um5Var.S) {
                function1 = function6;
                um5Var.k(function1);
            } else {
                function1 = function6;
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC3, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA4, q62Var4);
            Calendar calendar = this.i;
            if (calendar == null) {
                Intrinsics.h("birthDayCalendar");
                throw null;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.getClass();
            Calendar calendarG = e.g(calendar2);
            calendarG.add(1, -18);
            boolean zH2 = um5Var.h(this);
            Object objO7 = um5Var.O();
            if (zH2 || objO7 == rs7Var2) {
                obj3 = objO7;
                Function1 function7 = new Function1(this) { // from class: std
                    public final /* synthetic */ UserCompleteActivity b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj10) {
                        int i9 = i8;
                        UserCompleteActivity userCompleteActivity = this.b;
                        switch (i9) {
                            case 0:
                                Calendar calendar3 = (Calendar) obj10;
                                int i10 = UserCompleteActivity.m;
                                calendar3.getClass();
                                userCompleteActivity.i = calendar3;
                                userCompleteActivity.k = true;
                                calendar3.get(1);
                                calendar3.get(2);
                                calendar3.get(5);
                                break;
                            default:
                                String str6 = (String) obj10;
                                int i11 = UserCompleteActivity.m;
                                str6.getClass();
                                userCompleteActivity.f.setValue(str6);
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(function7);
                obj3 = function7;
            }
            Function0 function8 = function1;
            e.b((Calendar) null, calendarG, calendar, (Function1) obj3, um5Var, 0);
            o11 o11Var3 = kd6.g;
            ka1.a(n10.t(n10.d(4294234285L), and.p(n0f.f(bzb.g(bzb.f(wa1Var.a(bl8Var, o11Var3)), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f)), i4b.a(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f))), 0.2f)), um5Var, 0);
            um5Var.r();
            el8 el8VarP2 = bzb.p(bzb.f(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13)), 3);
            p68 p68VarC4 = ka1.c(o11Var, false);
            int iHashCode5 = Long.hashCode(t23.p(um5Var));
            oq9 oq9VarL5 = um5Var.l();
            el8 el8VarA5 = rja.A(um5Var, el8VarP2);
            um5Var.e0();
            if (um5Var.C()) {
                function2 = function8;
                um5Var.k(function2);
            } else {
                function2 = function8;
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC4, q62Var);
            ep.P(um5Var, oq9VarL5, q62Var2);
            z8.v(iHashCode5, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA5, q62Var4);
            el8 el8VarA6 = wa1Var.a(bl8Var, o11Var3);
            wy4 wy4Var = y00.d;
            n11 n11Var = kd6.m;
            o4b o4bVarA = n4b.a(wy4Var, n11Var, um5Var, 54);
            int iHashCode6 = Long.hashCode(t23.p(um5Var));
            oq9 oq9VarY = um5Var.y();
            el8 el8VarA7 = rja.A(um5Var, el8VarA6);
            um5Var.e0();
            if (um5Var.C()) {
                um5Var.k(function2);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, q62Var);
            ep.P(um5Var, oq9VarY, q62Var2);
            z8.v(iHashCode6, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA7, q62Var4);
            androidx.compose.ui.graphics.painter.a aVarE1 = n10.e0(((Number) mw8Var5.getValue()).intValue() == 1 ? R.mipmap.ic_user_complete_sex_boy2 : R.mipmap.ic_user_complete_sex_boy1, um5Var, 0);
            el8 el8VarL2 = bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 68) / 375.0f));
            Object objO8 = um5Var.O();
            if (objO8 == rs7Var2) {
                mw8Var2 = mw8Var5;
                i3 = 8;
                kgc kgcVar = new kgc(mw8Var2, i3);
                um5Var.k0(kgcVar);
                obj4 = kgcVar;
            } else {
                mw8Var2 = mw8Var5;
                i3 = 8;
                obj4 = objO8;
            }
            mw8 mw8Var7 = mw8Var2;
            n10.f(aVarE1, (String) null, ml2.m(el8VarL2, false, (String) null, (Function0) obj4, 15), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            Function0 function9 = function2;
            c6d.a(rja.H(um5Var, R.string.user_complete_sex_or), n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f), 0.0f, 2), n10.d(4288256409L), (rk0) null, n43.B(um5Var, 16), (c95) null, g95Var, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 262056);
            androidx.compose.ui.graphics.painter.a aVarE2 = n10.e0(((Number) mw8Var7.getValue()).intValue() == 2 ? R.mipmap.ic_user_complete_sex_girl2 : R.mipmap.ic_user_complete_sex_girl1, um5Var, 0);
            el8 el8VarL3 = bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 68) / 375.0f));
            Object objO9 = um5Var.O();
            if (objO9 == rs7Var2) {
                mw8Var3 = mw8Var7;
                kgc kgcVar2 = new kgc(mw8Var3, 9);
                um5Var.k0(kgcVar2);
                obj5 = kgcVar2;
            } else {
                mw8Var3 = mw8Var7;
                obj5 = objO9;
            }
            n10.f(aVarE2, (String) null, ml2.m(el8VarL3, false, (String) null, (Function0) obj5, 15), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            um5Var.r();
            um5Var.r();
            el8 el8VarD0 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13);
            o4b o4bVarA2 = n4b.a(wy4Var, n11Var, um5Var, 54);
            int iHashCode7 = Long.hashCode(t23.p(um5Var));
            oq9 oq9VarY2 = um5Var.y();
            el8 el8VarA8 = rja.A(um5Var, el8VarD0);
            um5Var.e0();
            if (um5Var.C()) {
                function3 = function9;
                um5Var.k(function3);
            } else {
                function3 = function9;
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA2, q62Var);
            ep.P(um5Var, oq9VarY2, q62Var2);
            z8.v(iHashCode7, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA8, q62Var4);
            Function0 function10 = function3;
            n10.f(n10.e0(R.mipmap.ic_user_complete_sex_tip, um5Var, 0), (String) null, bzb.l(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 2), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f)), (wl) null, ic4Var, 0.0f, (m52) null, um5Var, 24632, 104);
            String strH2 = rja.H(um5Var, R.string.user_complete_sex_tip);
            long jD2 = n10.d(4291611852L);
            long jB2 = n43.B(um5Var, 12);
            g95 g95Var2 = g95.e;
            mw8 mw8Var8 = mw8Var3;
            c6d.a(strH2, bl8Var, jD2, (rk0) null, jB2, (c95) null, g95Var2, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573296, 0, 262056);
            um5Var.r();
            el8 el8VarT = n10.t(n10.b(871682221), zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.g(bzb.f(n10.d0(n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 47) / 375.0f), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 170) / 375.0f), 7)), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))));
            p68 p68VarC5 = ka1.c(o11Var3, false);
            int iHashCode8 = Long.hashCode(t23.p(um5Var));
            oq9 oq9VarY3 = um5Var.y();
            el8 el8VarA9 = rja.A(um5Var, el8VarT);
            um5Var.e0();
            if (um5Var.C()) {
                function4 = function10;
                um5Var.k(function4);
            } else {
                function4 = function10;
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC5, q62Var);
            ep.P(um5Var, oq9VarY3, q62Var2);
            z8.v(iHashCode8, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA9, q62Var4);
            el8 el8VarA10 = wa1Var.a(bzb.p(bzb.c(bl8Var), 3), o11Var3);
            String str6 = str2 == null ? UiStateKt.toastDefault : str2;
            Function0 function11 = function4;
            y3d y3dVarC2 = g.c(j2, j2, 0L, n10.d(4294345491L), j2, j2, 0L, um5Var, 2147477199);
            c7d c7dVar2 = new c7d(n10.d(4294345491L), n43.B(um5Var, 16), g95Var2, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744440);
            boolean zH3 = um5Var.h(this);
            Object objO10 = um5Var.O();
            if (zH3) {
                rs7Var = rs7Var2;
            } else {
                if (objO10 != rs7Var) {
                    rs7Var = rs7Var2;
                    i4 = 1;
                    obj6 = objO10;
                }
                rs7 rs7Var3 = rs7Var;
                i5 = i4;
                lzb.g(str6, (Function1) obj6, el8VarA10, false, c7dVar2, null, null, null, true, 1, null, hvf.d, null, null, y3dVarC2, null, um5Var, 0, 25008, 370648);
                um5Var.r();
                um5Var.r();
                el8 el8VarG2 = bzb.g(bzb.f(n10.r(zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, n10.d0(n10.b0(wa1Var.a(bl8Var, kd6.j), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 47) / 375.0f), 0.0f, 2), 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 56) / 375.0f), 7)), rs7.b(y42.h(new k52[]{k52.a(n10.d(4294931026L)), k52.a(n10.d(4294857310L))})), (h4b) null, 6)), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f));
                boolean zH4 = um5Var.h(this);
                if ((i7 & 112) != 32) {
                    i5 = 0;
                }
                i6 = (zH4 ? 1 : 0) | i5;
                objO = um5Var.O();
                if (i6 == 0 || objO == rs7Var3) {
                    tp tpVar = new tp(this, str2, mw8Var6, mw8Var8, 11);
                    um5Var.k0(tpVar);
                    objO = tpVar;
                }
                el8 el8VarM2 = ml2.m(el8VarG2, (boolean) 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0cf7: INVOKE (r0v22 'el8VarM2' el8) = 
                      (r6v78 'el8VarG2' el8)
                      (wrap boolean:?: CAST (boolean) (r47v3 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]))
                      (wrap java.lang.String:?: CAST (java.lang.String) (null java.lang.String))
                      (wrap kotlin.jvm.functions.Function0:0x0cf3: CHECK_CAST (kotlin.jvm.functions.Function0) (r4v200 'objO' java.lang.Object))
                      (15 int)
                     STATIC call: ml2.m(el8, boolean, java.lang.String, kotlin.jvm.functions.Function0, int):el8 A[DECLARE_VAR] (LINE:3320) in method: com.wooya.mobile.ui.login.activity.UserCompleteActivity.X0(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kd2, int):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes5.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r47v3 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 3479
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.login.activity.UserCompleteActivity.X0(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kd2, int):void");
            }

            public final void b1(boolean z) {
                Uri uriFromFile = Uri.fromFile(getTakePhotoTempFile());
                getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), z);
                if (z) {
                    getTakePhotoImpl().onPickFromGalleryWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(true).create());
                } else {
                    getTakePhotoImpl().onPickFromCaptureWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(true).create());
                }
            }

            public final boolean handleBack() {
                return true;
            }

            public final void onCreate(Bundle bundle) {
                super.onCreate(bundle);
                Calendar calendar = Calendar.getInstance();
                calendar.getClass();
                this.i = calendar;
                calendar.set(1, 1996);
                Calendar calendar2 = this.i;
                if (calendar2 == null) {
                    Intrinsics.h("birthDayCalendar");
                    throw null;
                }
                calendar2.set(2, 0);
                Calendar calendar3 = this.i;
                if (calendar3 == null) {
                    Intrinsics.h("birthDayCalendar");
                    throw null;
                }
                calendar3.set(5, 1);
                kb2.a(this, new androidx.compose.runtime.internal.a(-1272532092, true, new ebc(this, 14)));
                InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(this).build();
                installReferrerClientBuild.getClass();
                this.g = installReferrerClientBuild;
                installReferrerClientBuild.startConnection(new a(this));
            }

            public final void onDestroy() {
                InstallReferrerClient installReferrerClient = this.g;
                if (installReferrerClient == null) {
                    Intrinsics.h("referrerClient");
                    throw null;
                }
                installReferrerClient.endConnection();
                super.onDestroy();
            }

            @co2(coreClientClass = IUserClient.class)
            public final void onRequestUserInfoUpdate(UserInfo userInfo) {
                CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass1(userInfo, this, null), 1, (Object) null);
            }

            @co2(coreClientClass = IUserClient.class)
            public final void onRequestUserInfoUpdateError(int i, String str, UserInfo userInfo) {
                userInfo.getClass();
                dismissDialog();
                toast(str);
            }

            @co2(coreClientClass = IFileCoreClient.class)
            public final void onUpload(String str, String str2) {
                str.getClass();
                getDialogManager().b();
                this.h = str;
                toast(getString(R.string.upload_success));
            }

            @co2(coreClientClass = IFileCoreClient.class)
            public final void onUploadFail(String str) {
                getDialogManager().b();
                toast(getString(R.string.upload_failed));
                this.e.setValue(UiStateKt.toastDefault);
            }

            public final void takeFail(TResult tResult, String str) {
                toast(str);
            }

            public final void takeSuccess(TResult tResult) {
                if (tResult != null) {
                    if (tResult.getImage() == null || !StringUtils.isNotEmpty(tResult.getImage().getCompressPath())) {
                        tResult = null;
                    }
                    if (tResult != null) {
                        String compressPath = tResult.getImage().getCompressPath();
                        compressPath.getClass();
                        if (d.k(compressPath, "gif", false)) {
                            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
                            if (!appGlobalVariable.enableUploadGif()) {
                                SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.upload_avatar_gif_level_tip, new Object[]{String.valueOf(appGlobalVariable.enableUpLoadLevel())}));
                                return;
                            } else if (tResult.getImage().getSize() > 2097152) {
                                SingleToastUtil.showToast(R.string.upload_avatar_gif_big_tip);
                                return;
                            }
                        }
                        getDialogManager().p();
                        IFileCore iFileCoreC = fo2.c(IFileCore.class);
                        if (iFileCoreC != null) {
                            iFileCoreC.upload(new File(tResult.getImage().getCompressPath()));
                        }
                        String compressPath2 = tResult.getImage().getCompressPath();
                        compressPath2.getClass();
                        this.e.setValue(compressPath2);
                    }
                }
            }

            public /* bridge */ /* synthetic */ void showLoading(View view) {
            }
        }