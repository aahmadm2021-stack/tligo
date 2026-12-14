package com.wooya.mobile.ui.login.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.presenter.login.ILoginMvpView;
import com.wooya.mobile.presenter.login.LoginPresenter;
import com.wooya.mobile.ui.login.activity.PasswordLoginActivity;
import defpackage.gs7;
import defpackage.hh8;
import defpackage.iy1;
import defpackage.qn9;
import defpackage.rn9;
import defpackage.sn9;
import defpackage.wf;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(LoginPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: BaseCertMvpActivity
 */
public final class PasswordLoginActivity extends Hilt_PasswordLoginActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView {
    public static final /* synthetic */ int i = 0;
    public wf h;

    public final int L0() {
        return 3;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    public final void X0() {
        boolean z;
        wf wfVar = this.h;
        if (wfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatButton appCompatButton = wfVar.d;
        if (wfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        if (StringUtils.isNotEmpty(StringsKt.b0(String.valueOf(wfVar.e.getText())).toString())) {
            wf wfVar2 = this.h;
            if (wfVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (StringUtils.isNotEmpty(StringsKt.b0(String.valueOf(wfVar2.f.getText())).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        appCompatButton.setEnabled(z);
    }

    public final void b1() {
        wf wfVar = this.h;
        if (wfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        String strM = gs7.m(wfVar.e);
        wf wfVar2 = this.h;
        if (wfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        String strM2 = gs7.m(wfVar2.f);
        if (strM.length() > 12) {
            toast(getString(R.string.account_number_must_than_12_byte));
            return;
        }
        if (strM2.length() < 6) {
            toast(getString(R.string.pwd_number_must_than_6_byte));
            return;
        }
        showKeyboard(false);
        getDialogManager().q(getString(R.string.logging_in), true);
        DemoCache.saveLoginPhone(strM);
        IAuthCore iAuthCoreC = fo2.c(IAuthCore.class);
        CountryInfo countryInfo = ((BaseCertMvpActivity) this).d;
        iAuthCoreC.login(strM, strM2, countryInfo != null ? countryInfo.getCountryCode() : null, 3);
    }

    public final void d1(String str, String str2, String str3) {
        wf wfVar = this.h;
        if (wfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wfVar.h.setText(str);
        wf wfVar2 = this.h;
        if (wfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wfVar2.i.setText("+" + str3);
        wf wfVar3 = this.h;
        if (wfVar3 != null) {
            ImgExtKt.loadNationalFlag(wfVar3.c, str2);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onActivityResult(int i2, int i3, Intent intent) {
        CountryInfo parcelableExtra;
        if (i2 == 10001 && i3 == -1 && intent != null && (parcelableExtra = intent.getParcelableExtra("selectedCountry")) != null) {
            ((BaseCertMvpActivity) this).d = parcelableExtra;
            d1(parcelableExtra.getCountryNameStr(this), parcelableExtra.getCountryIcon(), parcelableExtra.getCountryCode());
        }
        super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.onActivityResult(i2, i3, intent);
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_PasswordLoginActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        wf wfVarInflate = wf.inflate(getLayoutInflater());
        wfVarInflate.getClass();
        this.h = wfVarInflate;
        setContentView(wfVarInflate.getRoot());
        wf wfVar = this.h;
        if (wfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = wfVar.g;
        appToolBar.setOnRightTitleClickListener(new hh8(this, 14));
        back(appToolBar);
        wf wfVar2 = this.h;
        if (wfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wfVar2.e.setText(DemoCache.readLoginPhone());
        wf wfVar3 = this.h;
        if (wfVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = wfVar3.e;
        appCompatEditText.getClass();
        appCompatEditText.addTextChangedListener(new sn9(this, 0));
        wf wfVar4 = this.h;
        if (wfVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wfVar4.f.setOnEditorActionListener(new iy1(this, 6));
        wf wfVar5 = this.h;
        if (wfVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = wfVar5.f;
        appCompatEditText2.getClass();
        appCompatEditText2.addTextChangedListener(new sn9(this, 1));
        wf wfVar6 = this.h;
        if (wfVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = wfVar6.b;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new qn9(appCompatTextView, this));
        }
        wf wfVar7 = this.h;
        if (wfVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        DrawableTextView drawableTextView = wfVar7.a;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new rn9(drawableTextView, this));
        }
        wf wfVar8 = this.h;
        if (wfVar8 != null) {
            wfVar8.d.setOnClickListener(new View.OnClickListener() { // from class: pn9
                public final void onClick(View view) {
                    int i2 = PasswordLoginActivity.i;
                    this.a.b1();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onResume() {
        super.onResume();
        CountryInfo countryInfo = ((BaseCertMvpActivity) this).d;
        if (countryInfo != null) {
            d1(countryInfo.getCountryNameStr(this), countryInfo.getCountryIcon(), countryInfo.getCountryCode());
        }
        showKeyboard(false);
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_PasswordLoginActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}