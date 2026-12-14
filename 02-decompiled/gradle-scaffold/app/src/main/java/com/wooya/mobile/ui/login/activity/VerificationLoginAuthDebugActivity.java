package com.wooya.mobile.ui.login.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.presenter.login.ILoginMvpView;
import com.wooya.mobile.presenter.login.LoginPresenter;
import com.wooya.mobile.ui.login.activity.BaseCertMvpActivity;
import com.wooya.mobile.ui.login.activity.PasswordLoginActivity;
import com.wooya.mobile.ui.login.activity.SelectCountryActivity;
import com.wooya.mobile.ui.login.activity.VerificationLoginAuthDebugActivity;
import defpackage.aj;
import defpackage.w1e;
import io.agora.rtc2.internal.RtcEngineEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(LoginPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: BaseCertMvpActivity, VerificationLoginAuthDebugActivity, verificationLoginAuthDebugActivity
 */
public final class VerificationLoginAuthDebugActivity extends Hilt_VerificationLoginAuthDebugActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView {
    public static final /* synthetic */ int k = 0;
    public aj i;
    public String h = UiStateKt.toastDefault;
    public final dx0 j = new dx0(2);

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

    public final void b1(String str, String str2, String str3) {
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
            b1(parcelableExtra.getCountryNameStr(this), parcelableExtra.getCountryIcon(), parcelableExtra.getCountryCode());
        }
        super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.onActivityResult(i, i2, intent);
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_VerificationLoginAuthDebugActivity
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
        int i = 0;
        appCompatEditText.setFilters(new InputFilter[]{this.j});
        appCompatEditText.addTextChangedListener(new w1e(this, 1));
        aj ajVar2 = this.i;
        if (ajVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = ajVar2.a;
        appCompatEditText2.getClass();
        appCompatEditText2.addTextChangedListener(new w1e(this, i));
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
        ajVar4.e.setOnClickListener(new View.OnClickListener() { // from class: s1e
            public final void onClick(View view) {
                int i2 = VerificationLoginAuthDebugActivity.k;
                VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity = this.a;
                verificationLoginAuthDebugActivity.getDialogManager().p();
                aj ajVar5 = verificationLoginAuthDebugActivity.i;
                if (ajVar5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strM = gs7.m(ajVar5.f);
                IAuthCore iAuthCoreC = fo2.c(IAuthCore.class);
                String str = verificationLoginAuthDebugActivity.h;
                CountryInfo countryInfo = ((BaseCertMvpActivity) verificationLoginAuthDebugActivity).d;
                iAuthCoreC.phoneLoginByFirebaseDebugAuth(strM, str, countryInfo != null ? countryInfo.getCountryCode() : null);
            }
        });
        aj ajVar5 = this.i;
        if (ajVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ajVar5.b.setOnClickListener(new View.OnClickListener() { // from class: t1e
            public final void onClick(View view) {
                int i2 = VerificationLoginAuthDebugActivity.k;
                String strValueOf = String.valueOf(((Math.random() * 9.0d) + 1.0d) * 100000.0d);
                VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity = this.a;
                verificationLoginAuthDebugActivity.h = strValueOf;
                aj ajVar6 = verificationLoginAuthDebugActivity.i;
                if (ajVar6 != null) {
                    ajVar6.a.setText(strValueOf);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        aj ajVar6 = this.i;
        if (ajVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ajVar6.c.setOnClickListener(new View.OnClickListener() { // from class: u1e
            public final void onClick(View view) {
                int i2 = VerificationLoginAuthDebugActivity.k;
                VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity = this.a;
                verificationLoginAuthDebugActivity.startActivityForResult(new Intent(verificationLoginAuthDebugActivity, SelectCountryActivity.class), RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS);
            }
        });
        aj ajVar7 = this.i;
        if (ajVar7 != null) {
            ajVar7.g.setOnClickListener(new View.OnClickListener() { // from class: v1e
                public final void onClick(View view) {
                    int i2 = VerificationLoginAuthDebugActivity.k;
                    VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity = this.a;
                    verificationLoginAuthDebugActivity.startActivity(new Intent(verificationLoginAuthDebugActivity, PasswordLoginActivity.class));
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
        String countryNameStr = countryInfo != null ? countryInfo.getCountryNameStr(this) : null;
        CountryInfo countryInfo2 = ((BaseCertMvpActivity) this).d;
        String countryIcon = countryInfo2 != null ? countryInfo2.getCountryIcon() : null;
        CountryInfo countryInfo3 = ((BaseCertMvpActivity) this).d;
        b1(countryNameStr, countryIcon, countryInfo3 != null ? countryInfo3.getCountryCode() : null);
        showKeyboard(false);
    }

    @Override // com.wooya.mobile.ui.login.activity.Hilt_VerificationLoginAuthDebugActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}