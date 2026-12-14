package com.wooya.mobile.ui.me.setting.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.FirebaseAuthManager;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.ext.InputFilterExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.wooya.mobile.ui.login.activity.SelectCountryActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.setting.activity.ResetPwdActivity;
import defpackage.fh0;
import defpackage.gg;
import defpackage.pqa;
import defpackage.qu9;
import defpackage.sh0;
import defpackage.yv9;
import io.agora.rtc2.internal.RtcEngineEvent;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: bindPhoneNumberInputFilter
 */
public final class ResetPwdActivity extends Hilt_ResetPwdActivity<c66, MinePresenter> implements c66, sh0 {
    public static final /* synthetic */ int k = 0;
    public CountryInfo f;
    public fh0 g;
    public gg h;
    public final ta7 i;
    public final ta7 j;

    public ResetPwdActivity() {
        qu9 qu9Var = new qu9(this, 12);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.i = kotlin.a.a(lazyThreadSafetyMode, qu9Var);
        this.j = kotlin.a.a(lazyThreadSafetyMode, new yv9(22));
    }

    public final void H2(String str) {
        DemoCache.saveSelectCountryInfo(b1());
    }

    @Override // defpackage.sh0
    public final void I5(String str, String str2, String str3) {
        z6d.r(str, str2, str3);
        gg ggVar = this.h;
        if (ggVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text = ggVar.e.getText();
        CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
        gg ggVar2 = this.h;
        if (ggVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text2 = ggVar2.f.getText();
        CharSequence charSequenceB1 = text2 != null ? StringsKt.b0(text2) : null;
        if (charSequenceB0 == null || charSequenceB0.length() == 0 || charSequenceB1 == null || charSequenceB1.length() == 0 || !Intrinsics.b(charSequenceB0.toString(), charSequenceB1.toString())) {
            toast(R.string.two_passwords_are_different);
        } else {
            getMvpPresenter().x(str, str3, charSequenceB0.toString(), charSequenceB1.toString(), str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0061  */
    public final void R0() {
        boolean z;
        gg ggVar = this.h;
        if (ggVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatButton appCompatButton = ggVar.c;
        if (ggVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text = ggVar.h.getText();
        if (text == null || text.length() == 0) {
            z = false;
        } else {
            gg ggVar2 = this.h;
            if (ggVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            Editable text2 = ggVar2.a.getText();
            if (text2 == null || text2.length() == 0) {
                z = false;
            } else {
                gg ggVar3 = this.h;
                if (ggVar3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                Editable text3 = ggVar3.e.getText();
                if (text3 == null || text3.length() == 0) {
                    z = false;
                } else {
                    gg ggVar4 = this.h;
                    if (ggVar4 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    Editable text4 = ggVar4.f.getText();
                    if (text4 == null || text4.length() == 0) {
                        z = false;
                    } else {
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
        gg ggVar = this.h;
        if (ggVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text = ggVar.e.getText();
        CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
        gg ggVar2 = this.h;
        if (ggVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text2 = ggVar2.f.getText();
        CharSequence charSequenceB1 = text2 != null ? StringsKt.b0(text2) : null;
        if (charSequenceB0 == null || charSequenceB0.length() == 0 || charSequenceB1 == null || charSequenceB1.length() == 0 || !Intrinsics.b(charSequenceB0.toString(), charSequenceB1.toString())) {
            toast(R.string.two_passwords_are_different);
            return;
        }
        MinePresenter mvpPresenter = getMvpPresenter();
        FirebaseAuthManager firebaseAuthManager = FirebaseAuthManager.INSTANCE;
        mvpPresenter.w(firebaseAuthManager.getPhoneNumber(), firebaseAuthManager.getAreaCode(), charSequenceB0.toString(), charSequenceB1.toString(), vr9Var.getSmsCode(), str, str2);
    }

    public final CountryInfo b1() {
        CountryInfo countryInfo = this.f;
        if (countryInfo != null) {
            return countryInfo;
        }
        Intrinsics.h("_countryInfo");
        throw null;
    }

    public final void d1(CountryInfo countryInfo) {
        gg ggVar = this.h;
        if (ggVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ggVar.k.setText("+" + countryInfo.getCountryCode());
        gg ggVar2 = this.h;
        if (ggVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ImgExtKt.loadNationalFlag(ggVar2.g, countryInfo.getCountryIcon());
        gg ggVar3 = this.h;
        if (ggVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = ggVar3.j;
        String countryNameStr = countryInfo.getCountryNameStr(this);
        if (countryNameStr == null) {
            countryNameStr = " Pakistan";
        }
        appCompatTextView.setText(countryNameStr);
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo countryInfo;
        if (i == 10001 && i2 == -1) {
            if (intent == null || (countryInfo = (CountryInfo) intent.getParcelableExtra("selectedCountry")) == null) {
                return;
            }
            this.f = countryInfo;
            DemoCache.saveSelectCountryInfo(countryInfo);
            d1(countryInfo);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.wooya.mobile.ui.me.setting.activity.Hilt_ResetPwdActivity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        gg ggVarInflate = gg.inflate(getLayoutInflater());
        ggVarInflate.getClass();
        this.h = ggVarInflate;
        setContentView(ggVarInflate.getRoot());
        gg ggVar = this.h;
        if (ggVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = ggVar.i;
        appToolBar.getClass();
        back(appToolBar);
        gg ggVar2 = this.h;
        if (ggVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ggVar2.l.setText(getString(((Boolean) this.i.getValue()).booleanValue() ? R.string.new_pwd_tip : R.string.reset_login_password));
        UserInfo userInfo = (UserInfo) this.j.getValue();
        if (userInfo == null || (str = userInfo.phone) == null) {
            str = UiStateKt.toastDefault;
        }
        int i = 0;
        int i2 = 1;
        if (StringsKt.D(str, "-", false)) {
            str = ((String[]) StringsKt.T(str, new String[]{"-"}, 0, 6).toArray(new String[0]))[1];
        }
        gg ggVar3 = this.h;
        if (ggVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = ggVar3.h;
        appCompatEditText.setText(str);
        appCompatEditText.setFocusable(false);
        appCompatEditText.setFocusableInTouchMode(false);
        InputFilterExtKt.bindPhoneNumberInputFilter$default(appCompatEditText, 0, 1, null);
        appCompatEditText.addTextChangedListener(new pqa(this, 2));
        gg ggVar4 = this.h;
        if (ggVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = ggVar4.a;
        appCompatEditText2.getClass();
        InputFilterExtKt.bindVerifyCodeInputFilter$default(appCompatEditText2, 0, 1, null);
        appCompatEditText2.addTextChangedListener(new pqa(this, 3));
        gg ggVar5 = this.h;
        if (ggVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ggVar5.b.setClickable(true);
        gg ggVar6 = this.h;
        if (ggVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText3 = ggVar6.e;
        appCompatEditText3.getClass();
        appCompatEditText3.addTextChangedListener(new pqa(this, i));
        gg ggVar7 = this.h;
        if (ggVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText4 = ggVar7.f;
        appCompatEditText4.getClass();
        appCompatEditText4.addTextChangedListener(new pqa(this, i2));
        gg ggVar8 = this.h;
        if (ggVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ggVar8.d.setOnClickListener(new View.OnClickListener() { // from class: mqa
            public final void onClick(View view) {
                int i3 = ResetPwdActivity.k;
                ResetPwdActivity resetPwdActivity = this.a;
                resetPwdActivity.startActivityForResult(new Intent(resetPwdActivity, SelectCountryActivity.class), RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS);
            }
        });
        gg ggVar9 = this.h;
        if (ggVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ggVar9.b.setOnClickListener(new View.OnClickListener() { // from class: nqa
            public final void onClick(View view) {
                int i3 = ResetPwdActivity.k;
                ResetPwdActivity resetPwdActivity = this.a;
                gg ggVar10 = resetPwdActivity.h;
                if (ggVar10 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                Editable text = ggVar10.h.getText();
                CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
                if (charSequenceB0 == null || charSequenceB0.length() == 0) {
                    resetPwdActivity.toast(R.string.phone_is_not_empty);
                    return;
                }
                SmsFilterInfo smsFilterInfo = resetPwdActivity.X0().a;
                if (smsFilterInfo != null) {
                    resetPwdActivity.onFilterSmsSuccess(smsFilterInfo);
                } else {
                    resetPwdActivity.getDialogManager().p();
                    resetPwdActivity.getMvpPresenter().filterSms(resetPwdActivity.b1().getCountryShort(), resetPwdActivity.b1().getCountryCode(), charSequenceB0.toString(), 5);
                }
            }
        });
        gg ggVar10 = this.h;
        if (ggVar10 != null) {
            ggVar10.c.setOnClickListener(new View.OnClickListener() { // from class: oqa
                public final void onClick(View view) {
                    int i3 = ResetPwdActivity.k;
                    ResetPwdActivity resetPwdActivity = this.a;
                    gg ggVar11 = resetPwdActivity.h;
                    if (ggVar11 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    Editable text = ggVar11.h.getText();
                    CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
                    if (charSequenceB0 == null || charSequenceB0.length() == 0) {
                        resetPwdActivity.toast(R.string.phone_is_not_empty);
                        return;
                    }
                    gg ggVar12 = resetPwdActivity.h;
                    if (ggVar12 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    Editable text2 = ggVar12.a.getText();
                    CharSequence charSequenceB1 = text2 != null ? StringsKt.b0(text2) : null;
                    if (charSequenceB1 == null || charSequenceB1.length() == 0) {
                        resetPwdActivity.toast(R.string.input_verify_code);
                        return;
                    }
                    gg ggVar13 = resetPwdActivity.h;
                    if (ggVar13 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    Editable text3 = ggVar13.e.getText();
                    CharSequence charSequenceB2 = text3 != null ? StringsKt.b0(text3) : null;
                    gg ggVar14 = resetPwdActivity.h;
                    if (ggVar14 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    Editable text4 = ggVar14.f.getText();
                    CharSequence charSequenceB3 = text4 != null ? StringsKt.b0(text4) : null;
                    if (charSequenceB2 == null || charSequenceB2.length() == 0 || charSequenceB3 == null || charSequenceB3.length() == 0 || !Intrinsics.b(charSequenceB2.toString(), charSequenceB3.toString())) {
                        resetPwdActivity.toast(R.string.two_passwords_are_different);
                    } else {
                        resetPwdActivity.X0().c(charSequenceB1.toString());
                    }
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.ui.me.setting.activity.Hilt_ResetPwdActivity
    public final void onDestroy() {
        X0().a = null;
        super.onDestroy();
    }

    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        fh0 fh0VarX0 = X0();
        zg7 lifecycle = getLifecycle();
        gg ggVar = this.h;
        if (ggVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fh0VarX0.a(this, lifecycle, ggVar.b, getDialogManager(), smsFilterInfo);
        fh0 fh0VarX1 = X0();
        String countryCode = b1().getCountryCode();
        countryCode.getClass();
        gg ggVar2 = this.h;
        if (ggVar2 != null) {
            fh0VarX1.b(this, countryCode, StringsKt.b0(String.valueOf(ggVar2.h.getText())).toString());
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onResume() {
        super.onResume();
        d1(b1());
        showKeyboard(false);
    }

    @Override // com.wooya.mobile.ui.me.setting.activity.Hilt_ResetPwdActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}