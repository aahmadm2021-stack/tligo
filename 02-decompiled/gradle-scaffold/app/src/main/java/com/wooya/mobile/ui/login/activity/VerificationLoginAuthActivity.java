package com.wooya.mobile.ui.login.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.auth.FirebaseAuthManager;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.ext.InputFilterExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.presenter.login.ILoginMvpView;
import com.wooya.mobile.presenter.login.LoginPresenter;
import com.wooya.mobile.ui.login.activity.BaseCertMvpActivity;
import com.wooya.mobile.ui.login.activity.PasswordLoginActivity;
import com.wooya.mobile.ui.login.activity.SelectCountryActivity;
import com.wooya.mobile.ui.login.activity.VerificationLoginAuthActivity;
import defpackage.aj;
import defpackage.fh0;
import defpackage.q1e;
import defpackage.sh0;
import io.agora.rtc2.internal.RtcEngineEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(LoginPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: BaseCertMvpActivity, VerificationLoginAuthActivity, bindPhoneNumberInputFilter, verificationLoginAuthActivity
 */
public final class VerificationLoginAuthActivity extends Hilt_VerificationLoginAuthActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView, sh0 {
    public static final /* synthetic */ int j = 0;
    public fh0 h;
    public aj i;

    @Override // defpackage.sh0
    public final void I5(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        fo2.c(IAuthCore.class).phoneLoginByNetEaseAuth(str, str2, str3);
    }

    public final int L0() {
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    public final void X0() {
        boolean z;
        aj ajVar = this.i;
        if (ajVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatButton appCompatButton = ajVar.e;
        if (ajVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        if (StringUtils.isNotEmpty(StringsKt.b0(String.valueOf(ajVar.f.getText())).toString())) {
            aj ajVar2 = this.i;
            if (ajVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (StringUtils.isNotEmpty(StringsKt.b0(String.valueOf(ajVar2.a.getText())).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        appCompatButton.setEnabled(z);
    }

    @Override // defpackage.sh0
    public final void X3(vr9 vr9Var, String str, String str2) {
        str.getClass();
        str2.getClass();
        IAuthCore iAuthCoreC = fo2.c(IAuthCore.class);
        FirebaseAuthManager firebaseAuthManager = FirebaseAuthManager.INSTANCE;
        iAuthCoreC.phoneLoginByFirebaseAuth(firebaseAuthManager.getPhoneNumber(), vr9Var.getSmsCode(), firebaseAuthManager.getAreaCode(), str, str2);
    }

    public final fh0 b1() {
        fh0 fh0Var = this.h;
        if (fh0Var != null) {
            return fh0Var;
        }
        Intrinsics.h("authCodeWrapperFactory");
        throw null;
    }

    public final void d1(String str, String str2, String str3) {
        aj ajVar = this.i;
        if (ajVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ajVar.i.setText(str);
        aj ajVar2 = this.i;
        if (ajVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ajVar2.j.setText("+" + str3);
        aj ajVar3 = this.i;
        if (ajVar3 != null) {
            ImgExtKt.loadNationalFlag(ajVar3.d, str2);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo parcelableExtra;
        if (i == 10001 && i2 == -1 && intent != null && (parcelableExtra = intent.getParcelableExtra("selectedCountry")) != null) {
            ((BaseCertMvpActivity) this).d = parcelableExtra;
            d1(parcelableExtra.getCountryNameStr(this), parcelableExtra.getCountryIcon(), parcelableExtra.getCountryCode());
        }
        super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.onActivityResult(i, i2, intent);
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_VerificationLoginAuthActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        aj ajVarInflate = aj.inflate(getLayoutInflater());
        ajVarInflate.getClass();
        this.i = ajVarInflate;
        setContentView(ajVarInflate.getRoot());
        aj ajVar = this.i;
        if (ajVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = ajVar.f;
        appCompatEditText.getClass();
        int i = 1;
        InputFilterExtKt.bindPhoneNumberInputFilter$default(appCompatEditText, 0, 1, null);
        appCompatEditText.addTextChangedListener(new q1e(this, 0));
        aj ajVar2 = this.i;
        if (ajVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = ajVar2.a;
        appCompatEditText2.getClass();
        InputFilterExtKt.bindVerifyCodeInputFilter$default(appCompatEditText2, 0, 1, null);
        appCompatEditText2.addTextChangedListener(new q1e(this, i));
        aj ajVar3 = this.i;
        if (ajVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = ajVar3.h;
        appToolBar.getClass();
        back(appToolBar);
        aj ajVar4 = this.i;
        if (ajVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ajVar4.e.setOnClickListener(new View.OnClickListener() { // from class: m1e
            public final void onClick(View view) {
                int i2 = VerificationLoginAuthActivity.j;
                VerificationLoginAuthActivity verificationLoginAuthActivity = this.a;
                fh0 fh0VarB1 = verificationLoginAuthActivity.b1();
                aj ajVar5 = verificationLoginAuthActivity.i;
                if (ajVar5 != null) {
                    fh0VarB1.c(StringsKt.b0(String.valueOf(ajVar5.a.getText())).toString());
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        aj ajVar5 = this.i;
        if (ajVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ajVar5.b.setOnClickListener(new View.OnClickListener() { // from class: n1e
            public final void onClick(View view) {
                VerificationLoginAuthActivity verificationLoginAuthActivity = this.a;
                aj ajVar6 = verificationLoginAuthActivity.i;
                if (ajVar6 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                Editable text = ajVar6.f.getText();
                String string = text != null ? text.toString() : null;
                if (string == null || string.length() == 0) {
                    verificationLoginAuthActivity.toast(verificationLoginAuthActivity.getString(R.string.input_correct_phone));
                    return;
                }
                if (StringsKt.D(string, " ", false)) {
                    verificationLoginAuthActivity.toast(verificationLoginAuthActivity.getString(R.string.input_correct_phone));
                    return;
                }
                SmsFilterInfo smsFilterInfo = verificationLoginAuthActivity.b1().a;
                if (smsFilterInfo != null) {
                    verificationLoginAuthActivity.onFilterSmsSuccess(smsFilterInfo);
                    return;
                }
                verificationLoginAuthActivity.getDialogManager().p();
                LoginPresenter mvpPresenter = verificationLoginAuthActivity.getMvpPresenter();
                CountryInfo countryInfo = ((BaseCertMvpActivity) verificationLoginAuthActivity).d;
                String countryShort = countryInfo != null ? countryInfo.getCountryShort() : null;
                CountryInfo countryInfo2 = ((BaseCertMvpActivity) verificationLoginAuthActivity).d;
                mvpPresenter.filterSms(countryShort, countryInfo2 != null ? countryInfo2.getCountryCode() : null, string, 1);
            }
        });
        aj ajVar6 = this.i;
        if (ajVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ajVar6.c.setOnClickListener(new View.OnClickListener() { // from class: o1e
            public final void onClick(View view) {
                int i2 = VerificationLoginAuthActivity.j;
                VerificationLoginAuthActivity verificationLoginAuthActivity = this.a;
                verificationLoginAuthActivity.startActivityForResult(new Intent(verificationLoginAuthActivity, SelectCountryActivity.class), RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS);
            }
        });
        aj ajVar7 = this.i;
        if (ajVar7 != null) {
            ajVar7.g.setOnClickListener(new View.OnClickListener() { // from class: p1e
                public final void onClick(View view) {
                    int i2 = VerificationLoginAuthActivity.j;
                    VerificationLoginAuthActivity verificationLoginAuthActivity = this.a;
                    verificationLoginAuthActivity.startActivity(new Intent(verificationLoginAuthActivity, PasswordLoginActivity.class));
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_VerificationLoginAuthActivity
    public final void onDestroy() {
        b1().a = null;
        super.onDestroy();
    }

    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        String countryCode;
        fh0 fh0VarB1 = b1();
        zg7 lifecycle = getLifecycle();
        aj ajVar = this.i;
        if (ajVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fh0VarB1.a(this, lifecycle, ajVar.b, getDialogManager(), smsFilterInfo);
        fh0 fh0VarB2 = b1();
        CountryInfo countryInfo = ((BaseCertMvpActivity) this).d;
        if (countryInfo == null || (countryCode = countryInfo.getCountryCode()) == null) {
            countryCode = UiStateKt.toastDefault;
        }
        aj ajVar2 = this.i;
        if (ajVar2 != null) {
            fh0VarB2.b(this, countryCode, StringsKt.b0(String.valueOf(ajVar2.f.getText())).toString());
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onResume() {
        super.onResume();
        CountryInfo countryInfo = ((BaseCertMvpActivity) this).d;
        String countryNameStr = countryInfo != null ? countryInfo.getCountryNameStr(this) : null;
        CountryInfo countryInfo2 = ((BaseCertMvpActivity) this).d;
        String countryIcon = countryInfo2 != null ? countryInfo2.getCountryIcon() : null;
        CountryInfo countryInfo3 = ((BaseCertMvpActivity) this).d;
        d1(countryNameStr, countryIcon, countryInfo3 != null ? countryInfo3.getCountryCode() : null);
        showKeyboard(false);
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_VerificationLoginAuthActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}