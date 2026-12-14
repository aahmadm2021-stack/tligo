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
import com.tongdaxing.xchat_core.ext.InputFilterExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.wooya.mobile.ui.login.activity.SelectCountryActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.setting.activity.ResetBindPhoneActivity;
import defpackage.fh0;
import defpackage.ma;
import defpackage.sh0;
import defpackage.xpa;
import io.agora.rtc2.internal.RtcEngineEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View, Authenticated / Verified / Phone-Bound vs Guest
 * Self / Owner View Signals: getCurrentUserId
 * Domain Role Signals: bindPhoneNumberInputFilter
 */
public final class ResetBindPhoneActivity extends Hilt_ResetBindPhoneActivity<c66, MinePresenter> implements c66, sh0 {
    public static final /* synthetic */ int i = 0;
    public CountryInfo f;
    public fh0 g;
    public ma h;

    public final void H2(String str) {
        DemoCache.saveSelectCountryInfo(b1());
    }

    @Override // defpackage.sh0
    public final void I5(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        getMvpPresenter().d(str, str2, str3, true, getMvpPresenter().getCurrentUserId());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    public final void R0() {
        boolean z;
        ma maVar = this.h;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatButton appCompatButton = maVar.a;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text = maVar.f.getText();
        if (text == null || text.length() == 0) {
            z = false;
        } else {
            ma maVar2 = this.h;
            if (maVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            Editable text2 = maVar2.b.getText();
            if (text2 == null || text2.length() == 0) {
                z = false;
            } else {
                z = true;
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
        MinePresenter mvpPresenter = getMvpPresenter();
        FirebaseAuthManager firebaseAuthManager = FirebaseAuthManager.INSTANCE;
        mvpPresenter.c(firebaseAuthManager.getPhoneNumber(), vr9Var.getSmsCode(), firebaseAuthManager.getAreaCode(), str, str2, true, getMvpPresenter().getCurrentUserId());
    }

    public final CountryInfo b1() {
        CountryInfo countryInfo = this.f;
        if (countryInfo != null) {
            return countryInfo;
        }
        Intrinsics.h("countryInfo");
        throw null;
    }

    public final void d1() {
        ma maVar = this.h;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = maVar.h;
        String countryNameStr = b1().getCountryNameStr(this);
        if (countryNameStr == null) {
            countryNameStr = " Pakistan";
        }
        appCompatTextView.setText(countryNameStr);
        ma maVar2 = this.h;
        if (maVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        maVar2.i.setText("+" + b1().getCountryCode());
        ma maVar3 = this.h;
        if (maVar3 != null) {
            com.tongdaxing.erban.libcommon.glide.a.q(maVar3.e, b1().getCountryIcon());
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onActivityResult(int i2, int i3, Intent intent) {
        CountryInfo parcelableExtra;
        if (i2 == 10001 && i3 == -1 && intent != null && (parcelableExtra = intent.getParcelableExtra("selectedCountry")) != null) {
            this.f = parcelableExtra;
            d1();
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // com.wooya.mobile.ui.me.setting.activity.Hilt_ResetBindPhoneActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ma maVarInflate = ma.inflate(getLayoutInflater());
        maVarInflate.getClass();
        this.h = maVarInflate;
        setContentView(maVarInflate.getRoot());
        ma maVar = this.h;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = maVar.g;
        appToolBar.getClass();
        back(appToolBar);
        ma maVar2 = this.h;
        if (maVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = maVar2.f;
        appCompatEditText.getClass();
        int i2 = 1;
        InputFilterExtKt.bindPhoneNumberInputFilter$default(appCompatEditText, 0, 1, null);
        appCompatEditText.addTextChangedListener(new xpa(this, 0));
        ma maVar3 = this.h;
        if (maVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = maVar3.b;
        appCompatEditText2.getClass();
        InputFilterExtKt.bindVerifyCodeInputFilter$default(appCompatEditText2, 0, 1, null);
        appCompatEditText2.addTextChangedListener(new xpa(this, i2));
        ma maVar4 = this.h;
        if (maVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        maVar4.d.setOnClickListener(new View.OnClickListener() { // from class: upa
            public final void onClick(View view) {
                int i3 = ResetBindPhoneActivity.i;
                ResetBindPhoneActivity resetBindPhoneActivity = this.a;
                resetBindPhoneActivity.startActivityForResult(new Intent(resetBindPhoneActivity, SelectCountryActivity.class), RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS);
            }
        });
        ma maVar5 = this.h;
        if (maVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        maVar5.a.setOnClickListener(new View.OnClickListener() { // from class: vpa
            public final void onClick(View view) {
                int i3 = ResetBindPhoneActivity.i;
                ResetBindPhoneActivity resetBindPhoneActivity = this.a;
                ma maVar6 = resetBindPhoneActivity.h;
                if (maVar6 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                Editable text = maVar6.f.getText();
                ma maVar7 = resetBindPhoneActivity.h;
                if (maVar7 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                Editable text2 = maVar7.b.getText();
                if (text == null || text.length() == 0 || text2 == null || text2.length() == 0) {
                    resetBindPhoneActivity.toast(resetBindPhoneActivity.getString(R.string.message_not_empty));
                } else {
                    resetBindPhoneActivity.X0().c(text2.toString());
                }
            }
        });
        ma maVar6 = this.h;
        if (maVar6 != null) {
            maVar6.c.setOnClickListener(new View.OnClickListener() { // from class: wpa
                public final void onClick(View view) {
                    int i3 = ResetBindPhoneActivity.i;
                    ResetBindPhoneActivity resetBindPhoneActivity = this.a;
                    ma maVar7 = resetBindPhoneActivity.h;
                    if (maVar7 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    Editable text = maVar7.f.getText();
                    CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
                    if (charSequenceB0 == null || charSequenceB0.length() == 0) {
                        resetBindPhoneActivity.toast(R.string.phone_is_not_empty);
                        return;
                    }
                    SmsFilterInfo smsFilterInfo = resetBindPhoneActivity.X0().a;
                    if (smsFilterInfo != null) {
                        resetBindPhoneActivity.onFilterSmsSuccess(smsFilterInfo);
                    } else {
                        resetBindPhoneActivity.getDialogManager().p();
                        resetBindPhoneActivity.getMvpPresenter().filterSms(resetBindPhoneActivity.b1().getCountryShort(), resetBindPhoneActivity.b1().getCountryCode(), charSequenceB0.toString(), 4);
                    }
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.ui.me.setting.activity.Hilt_ResetBindPhoneActivity
    public final void onDestroy() {
        X0().a = null;
        super.onDestroy();
    }

    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        fh0 fh0VarX0 = X0();
        zg7 lifecycle = getLifecycle();
        ma maVar = this.h;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fh0VarX0.a(this, lifecycle, maVar.c, getDialogManager(), smsFilterInfo);
        fh0 fh0VarX1 = X0();
        String countryCode = b1().getCountryCode();
        countryCode.getClass();
        ma maVar2 = this.h;
        if (maVar2 != null) {
            fh0VarX1.b(this, countryCode, StringsKt.b0(String.valueOf(maVar2.f.getText())).toString());
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onResume() {
        super.onResume();
        d1();
    }

    @Override // com.wooya.mobile.ui.me.setting.activity.Hilt_ResetBindPhoneActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}