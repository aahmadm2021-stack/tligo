package com.wooya.mobile.ui.login.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.FirebaseAuthManager;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.ext.InputFilterExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.presenter.login.ILoginMvpView;
import com.wooya.mobile.presenter.login.LoginPresenter;
import com.wooya.mobile.ui.login.activity.ForgetPasswordActivity;
import com.wooya.mobile.ui.login.activity.SelectCountryActivity;
import defpackage.fh0;
import defpackage.s95;
import defpackage.sh0;
import defpackage.yd;
import io.agora.rtc2.internal.RtcEngineEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(LoginPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: bindPhoneNumberInputFilter
 */
public final class ForgetPasswordActivity extends Hilt_ForgetPasswordActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView, sh0 {
    public static final /* synthetic */ int k = 0;
    public CountryInfo f;
    public fh0 g;
    public yd h;
    public boolean i;
    public boolean j;

    @Override // defpackage.sh0
    public final void I5(String str, String str2, String str3) {
        z6d.r(str, str2, str3);
        yd ydVar = this.h;
        if (ydVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text = ydVar.e.getText();
        CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
        if (charSequenceB0 != null && charSequenceB0.length() != 0) {
            getMvpPresenter().requestResetPwdByNetEaseAuth(str, str2, charSequenceB0.toString(), str3);
        } else {
            toast(R.string.register_check_password);
            dismissDialog();
        }
    }

    public final void R0() {
        yd ydVar = this.h;
        if (ydVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = ydVar.i;
        if (ydVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text = ydVar.e.getText();
        boolean z = false;
        CommonViewExtKt.visible(appCompatImageView, !(text == null || text.length() == 0));
        yd ydVar2 = this.h;
        if (ydVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView2 = ydVar2.h;
        if (ydVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text2 = ydVar2.f.getText();
        CommonViewExtKt.visible(appCompatImageView2, !(text2 == null || text2.length() == 0));
        yd ydVar3 = this.h;
        if (ydVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatButton appCompatButton = ydVar3.a;
        if (ydVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text3 = ydVar3.j.getText();
        if (text3 != null && text3.length() != 0) {
            yd ydVar4 = this.h;
            if (ydVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            Editable text4 = ydVar4.b.getText();
            if (text4 != null && text4.length() != 0) {
                yd ydVar5 = this.h;
                if (ydVar5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                Editable text5 = ydVar5.e.getText();
                if (text5 != null && text5.length() != 0) {
                    yd ydVar6 = this.h;
                    if (ydVar6 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    Editable text6 = ydVar6.f.getText();
                    if (text6 != null && text6.length() != 0) {
                        z = true;
                    }
                }
            }
        }
        appCompatButton.setEnabled(z);
    }

    public final fh0 X0() {
        fh0 fh0Var = this.g;
        if (fh0Var != null) {
            return fh0Var;
        }
        Intrinsics.h("authCodeWrapperFactory");
        throw null;
    }

    @Override // defpackage.sh0
    public final void X3(vr9 vr9Var, String str, String str2) {
        str.getClass();
        str2.getClass();
        yd ydVar = this.h;
        if (ydVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text = ydVar.e.getText();
        CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
        if (charSequenceB0 == null || charSequenceB0.length() == 0) {
            toast(R.string.register_check_password);
            dismissDialog();
        } else {
            LoginPresenter mvpPresenter = getMvpPresenter();
            FirebaseAuthManager firebaseAuthManager = FirebaseAuthManager.INSTANCE;
            mvpPresenter.requestResetPwdByFirebaseAuth(firebaseAuthManager.getPhoneNumber(), vr9Var.getSmsCode(), charSequenceB0.toString(), firebaseAuthManager.getAreaCode(), str, str2);
        }
    }

    public final CountryInfo b1() {
        CountryInfo countryInfo = this.f;
        if (countryInfo != null) {
            return countryInfo;
        }
        Intrinsics.h("countryInfo");
        throw null;
    }

    public final void d1(String str, String str2, String str3) {
        yd ydVar = this.h;
        if (ydVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ydVar.l.setText(str);
        yd ydVar2 = this.h;
        if (ydVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ydVar2.m.setText("+" + str3);
        yd ydVar3 = this.h;
        if (ydVar3 != null) {
            ImgExtKt.loadNationalFlag(ydVar3.g, str2);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo parcelableExtra;
        if (i == 10001 && i2 == -1 && intent != null && (parcelableExtra = intent.getParcelableExtra("selectedCountry")) != null) {
            this.f = parcelableExtra;
            d1(parcelableExtra.getCountryNameStr(this), parcelableExtra.getCountryIcon(), parcelableExtra.getCountryCode());
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_ForgetPasswordActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yd ydVarInflate = yd.inflate(getLayoutInflater());
        ydVarInflate.getClass();
        this.h = ydVarInflate;
        setContentView(ydVarInflate.getRoot());
        yd ydVar = this.h;
        if (ydVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ydVar.i.setOnClickListener(new View.OnClickListener() { // from class: n95
            public final void onClick(View view) {
                ForgetPasswordActivity forgetPasswordActivity = this.a;
                boolean z = forgetPasswordActivity.i;
                forgetPasswordActivity.i = !z;
                yd ydVar2 = forgetPasswordActivity.h;
                if (ydVar2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ydVar2.i.setImageResource(!z ? R.mipmap.ic_password_show : R.mipmap.ic_password_hide);
                yd ydVar3 = forgetPasswordActivity.h;
                if (ydVar3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ydVar3.e.setInputType(forgetPasswordActivity.i ? 145 : 129);
                try {
                    yd ydVar4 = forgetPasswordActivity.h;
                    if (ydVar4 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    AppCompatEditText appCompatEditText = ydVar4.e;
                    appCompatEditText.setSelection(String.valueOf(appCompatEditText.getText()).length());
                } catch (Exception unused) {
                }
            }
        });
        yd ydVar2 = this.h;
        if (ydVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ydVar2.h.setOnClickListener(new View.OnClickListener() { // from class: o95
            public final void onClick(View view) {
                ForgetPasswordActivity forgetPasswordActivity = this.a;
                boolean z = forgetPasswordActivity.j;
                forgetPasswordActivity.j = !z;
                yd ydVar3 = forgetPasswordActivity.h;
                if (ydVar3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ydVar3.h.setImageResource(!z ? R.mipmap.ic_password_show : R.mipmap.ic_password_hide);
                yd ydVar4 = forgetPasswordActivity.h;
                if (ydVar4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ydVar4.f.setInputType(forgetPasswordActivity.j ? 145 : 129);
                try {
                    yd ydVar5 = forgetPasswordActivity.h;
                    if (ydVar5 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    AppCompatEditText appCompatEditText = ydVar5.f;
                    appCompatEditText.setSelection(String.valueOf(appCompatEditText.getText()).length());
                } catch (Exception unused) {
                }
            }
        });
        yd ydVar3 = this.h;
        if (ydVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = ydVar3.b;
        appCompatEditText.getClass();
        int i = 0;
        int i2 = 1;
        InputFilterExtKt.bindVerifyCodeInputFilter$default(appCompatEditText, 0, 1, null);
        appCompatEditText.addTextChangedListener(new s95(this, 2));
        yd ydVar4 = this.h;
        if (ydVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = ydVar4.j;
        appCompatEditText2.getClass();
        InputFilterExtKt.bindPhoneNumberInputFilter$default(appCompatEditText2, 0, 1, null);
        appCompatEditText2.addTextChangedListener(new s95(this, 3));
        yd ydVar5 = this.h;
        if (ydVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText3 = ydVar5.e;
        appCompatEditText3.getClass();
        appCompatEditText3.addTextChangedListener(new s95(this, i));
        yd ydVar6 = this.h;
        if (ydVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText4 = ydVar6.f;
        appCompatEditText4.getClass();
        appCompatEditText4.addTextChangedListener(new s95(this, i2));
        yd ydVar7 = this.h;
        if (ydVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ydVar7.c.setOnClickListener(new View.OnClickListener() { // from class: p95
            public final void onClick(View view) {
                ForgetPasswordActivity forgetPasswordActivity = this.a;
                yd ydVar8 = forgetPasswordActivity.h;
                if (ydVar8 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strM = gs7.m(ydVar8.j);
                String str = strM.length() > 0 ? strM : null;
                if (str == null) {
                    forgetPasswordActivity.toast(forgetPasswordActivity.getString(R.string.input_correct_phone));
                    return;
                }
                SmsFilterInfo smsFilterInfo = forgetPasswordActivity.X0().a;
                if (smsFilterInfo != null) {
                    forgetPasswordActivity.onFilterSmsSuccess(smsFilterInfo);
                } else {
                    forgetPasswordActivity.getDialogManager().p();
                    forgetPasswordActivity.getMvpPresenter().filterSms(forgetPasswordActivity.b1().getCountryShort(), forgetPasswordActivity.b1().getCountryCode(), str, 2);
                }
            }
        });
        yd ydVar8 = this.h;
        if (ydVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ydVar8.d.setOnClickListener(new View.OnClickListener() { // from class: q95
            public final void onClick(View view) {
                int i3 = ForgetPasswordActivity.k;
                ForgetPasswordActivity forgetPasswordActivity = this.a;
                forgetPasswordActivity.startActivityForResult(new Intent(forgetPasswordActivity, SelectCountryActivity.class), RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS);
            }
        });
        yd ydVar9 = this.h;
        if (ydVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ydVar9.a.setOnClickListener(new View.OnClickListener() { // from class: r95
            public final void onClick(View view) {
                String string;
                int i3 = ForgetPasswordActivity.k;
                ForgetPasswordActivity forgetPasswordActivity = this.a;
                yd ydVar10 = forgetPasswordActivity.h;
                if (ydVar10 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strM = gs7.m(ydVar10.j);
                yd ydVar11 = forgetPasswordActivity.h;
                if (ydVar11 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strM2 = gs7.m(ydVar11.e);
                yd ydVar12 = forgetPasswordActivity.h;
                if (ydVar12 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strM3 = gs7.m(ydVar12.f);
                yd ydVar13 = forgetPasswordActivity.h;
                if (ydVar13 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strM4 = gs7.m(ydVar13.b);
                if (!StringUtils.isNotEmpty(strM4)) {
                    forgetPasswordActivity.toast(forgetPasswordActivity.getString(R.string.register_code_empty));
                    return;
                }
                if (StringUtils.isEmpty(strM2) || strM2.length() < 6) {
                    string = forgetPasswordActivity.getString(R.string.register_check_password);
                    string.getClass();
                } else if (!strM2.equals(strM3)) {
                    string = forgetPasswordActivity.getString(R.string.two_passwords_are_different);
                    string.getClass();
                } else if (StringUtils.isEmpty(strM)) {
                    string = forgetPasswordActivity.getString(R.string.register_fill_phone);
                    string.getClass();
                } else {
                    string = UiStateKt.toastDefault;
                }
                if (string.length() == 0) {
                    forgetPasswordActivity.X0().c(strM4);
                } else {
                    forgetPasswordActivity.toast(string);
                }
            }
        });
        yd ydVar10 = this.h;
        if (ydVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = ydVar10.k;
        appToolBar.getClass();
        back(appToolBar);
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_ForgetPasswordActivity
    public final void onDestroy() {
        X0().a = null;
        super.onDestroy();
    }

    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        fh0 fh0VarX0 = X0();
        zg7 lifecycle = getLifecycle();
        yd ydVar = this.h;
        if (ydVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fh0VarX0.a(this, lifecycle, ydVar.c, getDialogManager(), smsFilterInfo);
        fh0 fh0VarX1 = X0();
        String countryCode = b1().getCountryCode();
        countryCode.getClass();
        yd ydVar2 = this.h;
        if (ydVar2 != null) {
            fh0VarX1.b(this, countryCode, StringsKt.b0(String.valueOf(ydVar2.j.getText())).toString());
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onForgetPwdModifySuccessResult() {
        DemoCache.saveSelectCountryInfo(b1());
    }

    public final void onResume() {
        super.onResume();
        d1(b1().getCountryNameStr(this), b1().getCountryIcon(), b1().getCountryCode());
        showKeyboard(false);
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_ForgetPasswordActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}