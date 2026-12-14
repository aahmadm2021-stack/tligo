package com.wooya.mobile.ui.login.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c;
import com.netease.nim.uikit.NimUIKit;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.AccountBanInfo;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.update.IAppInfoCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.login.BaseCertMvpPresenter;
import com.wooya.mobile.presenter.login.IBaseCertMvpView;
import com.wooya.mobile.ui.MainActivity;
import defpackage.co2;
import defpackage.d60;
import defpackage.dp2;
import defpackage.fo2;
import defpackage.in2;
import defpackage.l10;
import defpackage.np2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Self / Owner View Signals: logout
 * Domain Role Signals: BaseCertMvpPresenter, BaseCertMvpActivity, baseCertMvpActivity
 */

public abstract class BaseCertMvpActivity<V extends IBaseCertMvpView, P extends BaseCertMvpPresenter<V>> extends BaseMvpActivity<V, P> implements IBaseCertMvpView {
    public boolean c;
    public CountryInfo d;

        @m43(c = "com.wooya.mobile.ui.login.activity.BaseCertMvpActivity$onCreate$1", f = "BaseCertMvpActivity.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseCertMvpActivity<IBaseCertMvpView, BaseCertMvpPresenter<Object>> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseCertMvpActivity<IBaseCertMvpView, BaseCertMvpPresenter<Object>> baseCertMvpActivity, in2<? super AnonymousClass1> in2Var) {
            super(2, in2Var);
            this.this$0 = baseCertMvpActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            return new AnonymousClass1(this.this$0, in2Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return ((AnonymousClass1) create(np2Var, in2Var)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IllegalStateException {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                l10.k("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            BaseCertMvpActivity<IBaseCertMvpView, BaseCertMvpPresenter<Object>> baseCertMvpActivity = this.this$0;
            CountryInfo selectCountryInfo = DemoCache.readSelectCountryInfo();
            if (selectCountryInfo == null) {
                selectCountryInfo = new CountryInfo();
                selectCountryInfo.setCountryName(" Pakistan");
                selectCountryInfo.setCountryNameAr("باكستان");
                selectCountryInfo.setCountryNameCn("巴基斯坦");
                selectCountryInfo.setCountryNameVi("Pakistan");
                selectCountryInfo.setCountryIcon("https://pic.vchat-onlie.com/country/flag/ic_pakistan.png");
                selectCountryInfo.setCountryShort("PK");
                selectCountryInfo.setCountryCode("92");
                DemoCache.saveSelectCountryInfo(selectCountryInfo);
            }
            baseCertMvpActivity.d = selectCountryInfo;
            return Unit.a;
        }
    }

    public abstract int L0();

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass1(this, null), 1, (Object) null);
    }

    @Override // com.wooya.mobile.presenter.login.IBaseCertMvpView
    public final void onInitCheckUserInfoFail(String str) {
        dismissDialog();
        if (L0() == 1) {
            startActivity(new Intent(this, LoginActivity.class));
            return;
        }
        if (L0() == 2) {
            ((IAuthCore) fo2.c(IAuthCore.class)).logout();
        }
        toast(str);
    }

    @Override // com.wooya.mobile.presenter.login.IBaseCertMvpView
    public final void onInitCheckUserInfoSuccess(UserInfo userInfo) {
        userInfo.getClass();
        dismissDialog();
        DemoCache.setShowNewUser(userInfo.isNewRegister);
        if (userInfo.isNewRegister) {
            int i = UserCompleteActivity.m;
            ls1.s0(this, userInfo);
        } else {
            startActivity(new Intent(this, MainActivity.class));
            if (L0() == 2) {
                finish();
            }
        }
        if (L0() != 2) {
            finish();
        }
    }

    @co2(coreClientClass = IAuthClient.class)
    public final void onLogin(AccountInfo accountInfo) {
        String newRegisterTip;
        long uid = accountInfo != null ? accountInfo.getUid() : 0L;
        ((IAppInfoCore) fo2.c(IAppInfoCore.class)).checkBanned(true);
        BranchTrackManager.setIdentity(uid);
        FirebaseStatisticManager.setUserId(String.valueOf(uid));
        NimUIKit.setAccount(String.valueOf(uid));
        if (accountInfo == null || accountInfo.getPageType() != L0()) {
            if (accountInfo != null && accountInfo.getPageType() == 1) {
                getDialogManager().b();
                return;
            } else {
                getDialogManager().b();
                finish();
                return;
            }
        }
        String loginType = accountInfo.getLoginType();
        loginType.getClass();
        FirebaseStatisticManager.onFirebaseEvent(loginType);
        if (accountInfo.getPageType() == 4 && (newRegisterTip = accountInfo.getNewRegisterTip()) != null && newRegisterTip.length() != 0) {
            toast(accountInfo.getNewRegisterTip());
        }
        getMvpPresenter().checkUserInfoValid(accountInfo);
        CountryInfo countryInfo = this.d;
        if (countryInfo != null) {
            CoroutineScopeExtKt.launchIo$default(d60.v(AppViewModel.Companion.get()), (dp2) null, new BaseCertMvpActivity$onLogin$1$1(countryInfo, null), 1, (Object) null);
        }
    }

    @co2(coreClientClass = IAuthClient.class)
    public final void onLoginFail(String str, AccountBanInfo accountBanInfo) {
        if (L0() == 1) {
            startActivity(new Intent(this, LoginActivity.class));
            return;
        }
        dismissDialog();
        if (this.c) {
            if (accountBanInfo != null) {
                showDialogFragment(alb.r(accountBanInfo));
            } else {
                toast(str);
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public final void onPause() {
        super.onPause();
        this.c = false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
        this.c = true;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}