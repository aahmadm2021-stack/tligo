package com.wooya.mobile.ui.me.wallet.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.FirebaseAuthManager;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.ext.InputFilterExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.ui.login.activity.SelectCountryActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.wallet.activity.BinderPhoneActivity;
import defpackage.du0;
import defpackage.fh0;
import defpackage.ma;
import defpackage.p32;
import defpackage.sh0;
import defpackage.y31;
import io.agora.rtc2.internal.RtcEngineEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Self / Owner View Signals: wallet
 * Domain Role Signals: bindPhoneNumberInputFilter
 */
public final class BinderPhoneActivity extends Hilt_BinderPhoneActivity<c66, MinePresenter> implements c66, sh0 {
    public static final /* synthetic */ int n = 0;
    public CountryInfo f;
    public fh0 g;
    public boolean h;
    public int i;
    public ma l;
    public boolean j = true;
    public long k = fo2.c(IAuthCore.class).getCurrentUid();
    public final dx0 m = new dx0(1);

    public final void H2(String str) {
        str.getClass();
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            cacheLoginUserInfo.phone = str;
        }
        toast(getString(R.string.un_bind_phone_success));
        DemoCache.saveSelectCountryInfo(b1());
        finish();
    }

    @Override // defpackage.sh0
    public final void I5(String str, String str2, String str3) {
        z6d.r(str, str2, str3);
        if (this.i == 1 && this.h) {
            d1();
        } else {
            getMvpPresenter().d(str, str2, str3, this.j, this.k);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    public final void R0() {
        boolean z;
        ma maVar = this.l;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatButton appCompatButton = maVar.a;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        if (StringUtils.isNotEmpty(StringsKt.b0(String.valueOf(maVar.f.getText())).toString())) {
            ma maVar2 = this.l;
            if (maVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (StringUtils.isNotEmpty(StringsKt.b0(String.valueOf(maVar2.b.getText())).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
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
        if (this.i == 1 && this.h) {
            d1();
            return;
        }
        MinePresenter mvpPresenter = getMvpPresenter();
        FirebaseAuthManager firebaseAuthManager = FirebaseAuthManager.INSTANCE;
        mvpPresenter.c(firebaseAuthManager.getPhoneNumber(), vr9Var.getSmsCode(), firebaseAuthManager.getAreaCode(), str, str2, this.j, this.k);
    }

    public final CountryInfo b1() {
        CountryInfo countryInfo = this.f;
        if (countryInfo != null) {
            return countryInfo;
        }
        Intrinsics.h("_countryInfo");
        throw null;
    }

    public final void d1() {
        dismissDialog();
        this.h = false;
        s1(false);
        ma maVar = this.l;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        maVar.b.setText(UiStateKt.toastDefault);
        ma maVar2 = this.l;
        if (maVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = maVar2.f;
        appCompatEditText.setText(UiStateKt.toastDefault);
        appCompatEditText.setFocusable(true);
        appCompatEditText.setFocusableInTouchMode(true);
        du0 du0VarD = X0().d();
        if (du0VarD != null) {
            p32 p32Var = du0VarD.a;
            if (p32Var != null) {
                p32Var.cancel();
                p32Var.onFinish();
            }
            du0VarD.a = null;
        }
    }

    public final void o1(String str, String str2, String str3) {
        ma maVar = this.l;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        maVar.h.setText(str);
        ma maVar2 = this.l;
        if (maVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        maVar2.i.setText("+" + str3);
        ma maVar3 = this.l;
        if (maVar3 != null) {
            ImgExtKt.loadNationalFlag(maVar3.e, str2);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo parcelableExtra;
        if (i == 10001 && i2 == -1 && intent != null && (parcelableExtra = intent.getParcelableExtra("selectedCountry")) != null) {
            this.f = parcelableExtra;
            o1(parcelableExtra.getCountryNameStr(this), parcelableExtra.getCountryIcon(), parcelableExtra.getCountryCode());
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.wooya.mobile.ui.me.wallet.activity.Hilt_BinderPhoneActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ma maVarInflate = ma.inflate(getLayoutInflater());
        maVarInflate.getClass();
        this.l = maVarInflate;
        setContentView(maVarInflate.getRoot());
        int i = 1;
        this.j = getIntent().getBooleanExtra("CHECK_LOGIN_STATE", true);
        this.k = getIntent().getLongExtra("MODIFY_UID", fo2.c(IAuthCore.class).getCurrentUid());
        int i2 = 0;
        this.i = getIntent().getIntExtra("hasBand", 0);
        getIntent().getBooleanExtra("isSetPassword", false);
        if (this.i == 1) {
            this.h = true;
        }
        s1(this.h);
        try {
            UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
            if (currentUserInfo != null) {
                String str = currentUserInfo.phone;
                str.getClass();
                if (StringsKt.D(str, "-", false)) {
                    String str2 = currentUserInfo.phone;
                    str2.getClass();
                    str = (String) StringsKt.T(str2, new String[]{"-"}, 0, 6).get(1);
                }
                ma maVar = this.l;
                if (maVar == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                maVar.f.setText(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        ma maVar2 = this.l;
        if (maVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = maVar2.f;
        appCompatEditText.setFilters(new InputFilter[]{this.m});
        appCompatEditText.setFocusable(!this.h);
        appCompatEditText.setFocusableInTouchMode(!this.h);
        InputFilterExtKt.bindPhoneNumberInputFilter$default(appCompatEditText, 0, 1, null);
        appCompatEditText.addTextChangedListener(new y31(this, i2));
        ma maVar3 = this.l;
        if (maVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = maVar3.b;
        appCompatEditText2.getClass();
        InputFilterExtKt.bindVerifyCodeInputFilter$default(appCompatEditText2, 0, 1, null);
        appCompatEditText2.addTextChangedListener(new y31(this, i));
        ma maVar4 = this.l;
        if (maVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        maVar4.c.setOnClickListener(new View.OnClickListener() { // from class: v31
            public final void onClick(View view) {
                BinderPhoneActivity binderPhoneActivity = this.a;
                ma maVar5 = binderPhoneActivity.l;
                String str3 = null;
                if (maVar5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strM = gs7.m(maVar5.f);
                if (strM.length() > 0 && TextUtils.isDigitsOnly(strM)) {
                    str3 = strM;
                }
                if (str3 == null) {
                    binderPhoneActivity.toast(binderPhoneActivity.getString(R.string.input_correct_phone));
                    return;
                }
                SmsFilterInfo smsFilterInfo = binderPhoneActivity.X0().a;
                if (smsFilterInfo != null) {
                    binderPhoneActivity.onFilterSmsSuccess(smsFilterInfo);
                } else {
                    binderPhoneActivity.getDialogManager().p();
                    binderPhoneActivity.getMvpPresenter().filterSms(binderPhoneActivity.b1().getCountryShort(), binderPhoneActivity.b1().getCountryCode(), str3, 3);
                }
            }
        });
        ma maVar5 = this.l;
        if (maVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        maVar5.a.setOnClickListener(new View.OnClickListener() { // from class: w31
            public final void onClick(View view) {
                int i3 = BinderPhoneActivity.n;
                BinderPhoneActivity binderPhoneActivity = this.a;
                ma maVar6 = binderPhoneActivity.l;
                if (maVar6 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strM = gs7.m(maVar6.f);
                ma maVar7 = binderPhoneActivity.l;
                if (maVar7 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strM2 = gs7.m(maVar7.b);
                wt6.F("BinderPhoneActivity", z8.m("doVerifyInputValid -- phone : ", strM, " ; smsCode : ", strM2), new long[]{706, 705});
                binderPhoneActivity.X0().c(strM2);
            }
        });
        ma maVar6 = this.l;
        if (maVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        maVar6.d.setOnClickListener(new View.OnClickListener() { // from class: x31
            public final void onClick(View view) {
                int i3 = BinderPhoneActivity.n;
                BinderPhoneActivity binderPhoneActivity = this.a;
                binderPhoneActivity.startActivityForResult(new Intent(binderPhoneActivity, SelectCountryActivity.class), RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS);
            }
        });
        ma maVar7 = this.l;
        if (maVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = maVar7.g;
        appToolBar.getClass();
        back(appToolBar);
    }

    @Override // com.wooya.mobile.ui.me.wallet.activity.Hilt_BinderPhoneActivity
    public final void onDestroy() {
        X0().a = null;
        super.onDestroy();
    }

    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        fh0 fh0VarX0 = X0();
        zg7 lifecycle = getLifecycle();
        ma maVar = this.l;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fh0VarX0.a(this, lifecycle, maVar.c, getDialogManager(), smsFilterInfo);
        fh0 fh0VarX1 = X0();
        String countryCode = b1().getCountryCode();
        countryCode.getClass();
        ma maVar2 = this.l;
        if (maVar2 != null) {
            fh0VarX1.b(this, countryCode, StringsKt.b0(String.valueOf(maVar2.f.getText())).toString());
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onResume() {
        super.onResume();
        o1(b1().getCountryNameStr(this), b1().getCountryIcon(), b1().getCountryCode());
        showKeyboard(false);
    }

    public final void s1(boolean z) {
        ma maVar = this.l;
        if (maVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        maVar.g.setTitle(getString(z ? R.string.change_bind_phone : R.string.bind_phone));
        ma maVar2 = this.l;
        if (maVar2 != null) {
            maVar2.a.setText(getString(z ? R.string.ensure_change : R.string.ensure_bind));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.ui.me.wallet.activity.Hilt_BinderPhoneActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}