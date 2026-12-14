package com.wooya.mobile.ui.login.activity;

import com.wooya.mobile.R;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.c;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.internal.CallbackManagerImpl$RequestCodeOffset;
import com.facebook.login.CodeChallengeMethod;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginBehavior;
import com.facebook.login.LoginClient;
import com.facebook.login.q;
import com.facebook.login.r;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.user.bean.update.CheckUpdataBean;
import com.tongdaxing.xchat_core.user.core.update.IAppInfoCore;
import com.tongdaxing.xchat_core.user.core.version.VersionsCore;
import com.tongdaxing.xchat_core.user.core.version.VersionsCoreClient;
import com.tongdaxing.xchat_core.utils.ConfigUitls;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.presenter.login.ILoginMvpView;
import com.wooya.mobile.presenter.login.LoginPresenter;
import com.wooya.mobile.ui.home.dialog.AppUpdateDetailDialog;
import com.wooya.mobile.ui.login.activity.LoginActivity;
import com.wooya.mobile.ui.login.activity.PasswordLoginActivity;
import com.wooya.mobile.ui.login.dialog.FacebookLoginErrorDialog;
import com.wooya.mobile.ui.login.video.AsyncLoginVideoView;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.aoe;
import defpackage.bl2;
import defpackage.boe;
import defpackage.c6;
import defpackage.cf;
import defpackage.ck;
import defpackage.co2;
import defpackage.cv3;
import defpackage.df6;
import defpackage.dp2;
import defpackage.dq4;
import defpackage.dt7;
import defpackage.e3c;
import defpackage.eh0;
import defpackage.ev2;
import defpackage.f6;
import defpackage.fo2;
import defpackage.hof;
import defpackage.in2;
import defpackage.ju5;
import defpackage.jy0;
import defpackage.ku5;
import defpackage.l10;
import defpackage.l2f;
import defpackage.lp7;
import defpackage.m2f;
import defpackage.n0f;
import defpackage.np2;
import defpackage.nt2;
import defpackage.o20;
import defpackage.ou5;
import defpackage.ric;
import defpackage.tg;
import defpackage.ug;
import defpackage.wi1;
import defpackage.wt6;
import defpackage.xi1;
import defpackage.y42;
import defpackage.z8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(LoginPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: BaseCertMvpActivity
 */
public final class LoginActivity extends Hilt_LoginActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView, o20, dq4 {
    public static final /* synthetic */ int k = 0;
    public cf h;
    public ug i;
    public boolean j;

        @m43(c = "com.wooya.mobile.ui.login.activity.LoginActivity$onCreate$5", f = "LoginActivity.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass5 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        int label;

        public AnonymousClass5(in2<? super AnonymousClass5> in2Var) {
            super(2, in2Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            return LoginActivity.this.new AnonymousClass5(in2Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return ((AnonymousClass5) create(np2Var, in2Var)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IllegalStateException {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                l10.k("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            LoginActivity loginActivity = LoginActivity.this;
            int i = LoginActivity.k;
            loginActivity.getClass();
            ((VersionsCore) fo2.c(VersionsCore.class)).checkVersion();
            ConfigUitls.initTuringShield();
            return Unit.a;
        }
    }

    @Override // com.wooya.mobile.ui.login.activity.BaseCertMvpActivity
    public final int L0() {
        return 2;
    }

    @Override // defpackage.o20
    public final void U(String str) throws RuntimeException {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
        finish();
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    public final void X0(View view) {
        String strD;
        Intent intentA;
        if (isFinishing()) {
            return;
        }
        if (view.getId() == R.id.iv_login_google) {
            ku5 ku5Var = ju5.b;
            if (ku5Var == null) {
                ku5 ku5Var2 = new ku5(this, eh0.a, (GoogleSignInOptions) Preconditions.checkNotNull(ju5.a), new ApiExceptionMapper());
                ju5.b = ku5Var2;
                ku5Var = ku5Var2;
            }
            Context applicationContext = ku5Var.getApplicationContext();
            int iB = ku5Var.b();
            int i = iB - 1;
            if (iB == 0) {
                throw null;
            }
            if (i == 2) {
                GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) ku5Var.getApiOptions();
                l2f.a.d("getFallbackSignInIntent()", new Object[0]);
                intentA = l2f.a(applicationContext, googleSignInOptions);
                intentA.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            } else if (i != 3) {
                GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) ku5Var.getApiOptions();
                l2f.a.d("getNoImplementationSignInIntent()", new Object[0]);
                intentA = l2f.a(applicationContext, googleSignInOptions2);
                intentA.setAction("com.google.android.gms.auth.NO_IMPL");
            } else {
                intentA = l2f.a(applicationContext, (GoogleSignInOptions) ku5Var.getApiOptions());
            }
            startActivityForResult(intentA, ju5.d);
            return;
        }
        ck.j().getClass();
        r rVarA = r.e.a();
        List<String> listSingletonList = Collections.singletonList("public_profile");
        if (listSingletonList != null) {
            for (String str : listSingletonList) {
                q qVar = r.e;
                if (q.b(str)) {
                    bl2.j(ric.h("Cannot pass a publish or manage permission (", str, ") to a request for read authorization"));
                    return;
                }
            }
        }
        p86 p86Var = new p86(listSingletonList);
        Log.w(r.g, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
        CodeChallengeMethod codeChallengeMethod = CodeChallengeMethod.S256;
        try {
            strD = hh1.r(p86Var.D(), codeChallengeMethod);
        } catch (FacebookException unused) {
            codeChallengeMethod = CodeChallengeMethod.PLAIN;
            strD = p86Var.D();
        }
        CodeChallengeMethod codeChallengeMethod2 = codeChallengeMethod;
        String str2 = strD;
        LoginBehavior loginBehavior = rVarA.a;
        Set setU0 = CollectionsKt.u0(p86Var.M());
        DefaultAudience defaultAudience = rVarA.b;
        String strB = FacebookSdk.b();
        String string = UUID.randomUUID().toString();
        string.getClass();
        LoginClient.a aVar = new LoginClient.a(loginBehavior, setU0, defaultAudience, "rerequest", strB, string, rVarA.d, p86Var.L(), p86Var.D(), str2, codeChallengeMethod2);
        f6.Companion.getClass();
        aVar.setRerequest(c6.f());
        aVar.setMessengerPageId((String) null);
        aVar.setResetMessengerState(false);
        aVar.setFamilyLogin(false);
        aVar.setShouldSkipAccountDeduplication(false);
        hr5 hr5Var = new hr5(this, 19);
        c42.g.t(hr5Var.d()).b(aVar, aVar.isFamilyLogin() ? "foa_mobile_login_start" : "fb_mobile_login_start");
        xi1.b.g(CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode(), new ut7(rVarA));
        Intent intent = new Intent();
        intent.setClass(FacebookSdk.a(), FacebookActivity.class);
        intent.setAction(aVar.getLoginBehavior().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable("request", aVar);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        if (FacebookSdk.a().getPackageManager().resolveActivity(intent, 0) != null) {
            try {
                LoginClient.Companion.getClass();
                hr5Var.j(intent, ht7.b());
                return;
            } catch (ActivityNotFoundException unused2) {
            }
        }
        FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        r.a(hr5Var.d(), LoginClient.Result.Code.ERROR, null, facebookException, false, aVar);
        throw facebookException;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean handleBack() {
        moveTaskToBack(true);
        return true;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean needMarginBottomBar() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity
    public final void onActivityResult(int i, int i2, Intent intent) {
        ou5 ou5Var;
        GoogleSignInAccount googleSignInAccount;
        super.onActivityResult(i, i2, intent);
        xi1 xi1Var = (xi1) ck.j().b;
        if (xi1Var != null) {
            xi1Var.a(i, i2, intent);
        }
        if (i == ju5.d) {
            Logger logger = l2f.a;
            if (intent == null) {
                ou5Var = new ou5(null, Status.RESULT_INTERNAL_ERROR);
            } else {
                Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
                GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
                if (googleSignInAccount2 == null) {
                    if (status == null) {
                        status = Status.RESULT_INTERNAL_ERROR;
                    }
                    ou5Var = new ou5(null, status);
                } else {
                    ou5Var = new ou5(googleSignInAccount2, Status.RESULT_SUCCESS);
                }
            }
            Status status2 = ou5Var.a;
            Task taskForException = (!status2.isSuccess() || (googleSignInAccount = ou5Var.b) == null) ? Tasks.forException(ApiExceptionUtil.fromStatus(status2)) : Tasks.forResult(googleSignInAccount);
            taskForException.getClass();
            if (taskForException.isSuccessful()) {
                ck ckVar = ju5.c;
                if (ckVar != null) {
                    LoginActivity loginActivity = (LoginActivity) ckVar.b;
                    loginActivity.getDialogManager().b();
                    if (taskForException.getResult() == null) {
                        return;
                    }
                    GoogleSignInAccount googleSignInAccount3 = (GoogleSignInAccount) taskForException.getResult();
                    String idToken = googleSignInAccount3.getIdToken();
                    String id = googleSignInAccount3.getId();
                    loginActivity.getDialogManager().q(loginActivity.getString(R.string.logging_in), true);
                    ((IAuthCore) fo2.c(IAuthCore.class)).thirdLogin(idToken, id, IAppInfoCore.BANNED_ROOM, 2);
                    return;
                }
                return;
            }
            ck ckVar2 = ju5.c;
            if (ckVar2 != null) {
                Exception exception = taskForException.getException();
                LoginActivity loginActivity2 = (LoginActivity) ckVar2.b;
                wt6.Y("third_login", z8.l("google login error, error msg : ", exception == null ? " e == null" : exception.getMessage()), 705);
                if (exception != null) {
                    exception.printStackTrace();
                }
                loginActivity2.getDialogManager().b();
                loginActivity2.toast("google  " + loginActivity2.getString(R.string.third_login_fail));
            }
        }
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_LoginActivity, com.wooya.mobile.ui.login.activity.BaseCertMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) {
        nt2 zneVar;
        super.onCreate(bundle);
        cf cfVarInflate = cf.inflate(getLayoutInflater());
        cfVarInflate.getClass();
        this.h = cfVarInflate;
        setContentView((View) cfVarInflate.a);
        this.i = registerForActivityResult(new tg(2), new df6(7));
        FirebaseStatisticManager.onFirebaseEvent("access_login_page");
        cf cfVar = this.h;
        if (cfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cfVar.c.setOnClickListener(new View.OnClickListener() { // from class: ys7
            public final void onClick(View view) {
                LoginActivity loginActivity = this.a;
                if (!loginActivity.j) {
                    view.getClass();
                    loginActivity.X0(view);
                } else {
                    FacebookLoginErrorDialog.e.getClass();
                    FacebookLoginErrorDialog facebookLoginErrorDialogO = ina.o();
                    facebookLoginErrorDialogO.V6(loginActivity);
                    loginActivity.showDialogFragment(facebookLoginErrorDialogO);
                }
            }
        });
        cfVar.d.setOnClickListener(new View.OnClickListener() { // from class: zs7
            public final void onClick(View view) {
                int i = LoginActivity.k;
                view.getClass();
                this.a.X0(view);
            }
        });
        cfVar.e.setOnClickListener(new View.OnClickListener() { // from class: at7
            public final void onClick(View view) {
                int i = LoginActivity.k;
                int i2 = PasswordLoginActivity.i;
                f18.F0(this.a);
            }
        });
        cfVar.f.setOnClickListener(new View.OnClickListener() { // from class: bt7
            public final void onClick(View view) {
                int i = LoginActivity.k;
                int i2 = CommonWebViewActivity.S;
                f18.H0(this.a, BaseUrl.USER_AGREEMENT);
            }
        });
        cfVar.g.setOnClickListener(new View.OnClickListener() { // from class: ct7
            public final void onClick(View view) {
                int i = LoginActivity.k;
                int i2 = CommonWebViewActivity.S;
                f18.H0(this.a, BaseUrl.USER_AGREEMENT);
            }
        });
        CommonViewExtKt.setOneClickListener(cfVar.b, new dt7(this, 0));
        cf cfVar2 = this.h;
        if (cfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AsyncLoginVideoView asyncLoginVideoView = cfVar2.h;
        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/2131886102");
        uri.getClass();
        asyncLoginVideoView.setVideoURI(uri);
        SpannableString spannableString = new SpannableString(getString(R.string.privacy_policy));
        SpannableString spannableString2 = new SpannableString(getString(R.string.teams_of_service));
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
        spannableString2.setSpan(new UnderlineSpan(), 0, spannableString2.length(), 33);
        cf cfVar3 = this.h;
        if (cfVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cfVar3.f.setText(spannableString2);
        cf cfVar4 = this.h;
        if (cfVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cfVar4.g.setText(spannableString);
        ck ckVarJ = ck.j();
        m2f m2fVar = new m2f(this, 22);
        if (((xi1) ckVarJ.b) == null) {
            ckVarJ.b = new xi1();
        }
        final r rVarA = r.e.a();
        xi1 xi1Var = (xi1) ckVarJ.b;
        final m2f m2fVar2 = new m2f(ckVarJ, m2fVar);
        if (xi1Var == null) {
            bl2.j("Unexpected CallbackManager, please use the provided Factory.");
            return;
        }
        xi1Var.a.put(Integer.valueOf(CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode()), new wi1() { // from class: tt7
            @Override // defpackage.wi1
            public final boolean a(int i, Intent intent) {
                rVarA.b(i, intent, m2fVar2);
                return true;
            }
        });
        ju5.c = new ck(this, 20);
        int i = 1;
        if (Build.VERSION.SDK_INT < 29) {
            ArrayList arrayListD = y42.d(Arrays.copyOf(cj3.f, 1));
            df6 df6Var = new df6(8);
            String[] strArr = (String[]) arrayListD.toArray(new String[0]);
            checkPermission(df6Var, R.string.ask_again, (String[]) Arrays.copyOf(strArr, strArr.length));
        }
        CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass5(null), 1, (Object) null);
        hof hofVarJ = n0f.j(this);
        hofVarJ.getClass();
        Task taskA = hofVarJ.a();
        taskA.getClass();
        taskA.addOnSuccessListener(this, new lp7(new cv3(4, this, hofVarJ), i));
        ClientConfigure clientConfigure = DemoCache.readClientConfigure();
        this.j = clientConfigure != null ? clientConfigure.isFbGuideSwitch() : false;
        AppViewModel.Companion.get().getClientConfig().e(this, new jy0(i, new dt7(this, i)));
        Window window = getWindow();
        e3c e3cVar = new e3c(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i2 >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i2 >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        zneVar.L(false);
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_LoginActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onDestroy() {
        ck ckVarJ = ck.j();
        if (((xi1) ckVarJ.b) != null) {
            r.e.a();
            xi1 xi1Var = (xi1) ckVarJ.b;
            if (xi1Var == null) {
                bl2.j("Unexpected CallbackManager, please use the provided Factory.");
                return;
            } else {
                xi1Var.a.remove(Integer.valueOf(CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode()));
            }
        }
        ju5.c = null;
        cf cfVar = this.h;
        if (cfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cfVar.h.b();
        super.onDestroy();
    }

    @Override // com.wooya.mobile.ui.login.activity.BaseCertMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public final void onResume() {
        super.onResume();
        cf cfVar = this.h;
        if (cfVar != null) {
            cfVar.h.setPlayWhenReady(true);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onStop() {
        super.onStop();
        cf cfVar = this.h;
        if (cfVar != null) {
            cfVar.h.setPlayWhenReady(false);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @co2(coreClientClass = VersionsCoreClient.class)
    public final void onVersionUpdateDialog(CheckUpdataBean checkUpdataBean) {
        AppUpdateDetailDialog.g.getClass();
        AppUpdateDetailDialog appUpdateDetailDialogP = tyd.p(checkUpdataBean);
        if (appUpdateDetailDialogP != null) {
            appUpdateDetailDialogP.V6(this);
            showDialogFragment(appUpdateDetailDialogP);
        }
    }

    @Override // defpackage.o20
    public final void a0() {
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_LoginActivity, com.wooya.mobile.ui.login.activity.BaseCertMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}