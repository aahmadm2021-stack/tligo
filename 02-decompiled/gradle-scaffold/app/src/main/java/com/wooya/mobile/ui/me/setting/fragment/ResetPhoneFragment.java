package com.wooya.mobile.ui.me.setting.fragment;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.FirebaseAuthManager;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.ext.InputFilterExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.ui.login.activity.SelectCountryActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.setting.fragment.ResetPhoneFragment;
import defpackage.bf5;
import defpackage.du0;
import defpackage.fh0;
import defpackage.fxd;
import defpackage.gs7;
import defpackage.kqa;
import defpackage.p31;
import defpackage.p32;
import defpackage.qc0;
import java.util.Map;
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
public final class ResetPhoneFragment extends Hilt_ResetPhoneFragment {
    public boolean p;
    public bf5 q;

    public final void H2(String str) {
        str.getClass();
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            cacheLoginUserInfo.phone = str;
        }
        if (this.p) {
            this.p = false;
            toast(getString(R.string.un_bind_phone_success));
            finish();
        } else {
            toast(getString(R.string.bind_phone_new_tip));
        }
        DemoCache.saveSelectCountryInfo(U6());
        p31 p31VarV6 = V6();
        p31VarV6.h.k(U6());
        p31VarV6.f.k(str);
        p31VarV6.a.k(Boolean.TRUE);
    }

    @Override // defpackage.sh0
    public final void I5(String str, String str2, String str3) {
        z6d.r(str, str2, str3);
        boolean z = this.p;
        ta7 ta7Var = this.k;
        if (z) {
            getMvpPresenter().d(str, str2, str3, true, ((Number) ta7Var.getValue()).longValue());
            return;
        }
        final MinePresenter mvpPresenter = getMvpPresenter();
        ((Number) ta7Var.getValue()).longValue();
        fxd fxdVar = mvpPresenter.a;
        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$checkPhoneCodeEaseAuth$1
            public final void onFailure(int i, String str4) {
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    c66 mvpView = minePresenter.getMvpView();
                    mvpView.getClass();
                    gs7.c(mvpView, minePresenter).toast(str4);
                }
            }

            public final void onSuccess(String str4, Object obj) {
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    c66 mvpView = minePresenter.getMvpView();
                    mvpView.getClass();
                    gs7.c(mvpView, minePresenter).b2();
                }
            }
        };
        Map defaultParams = fxdVar.getDefaultParams();
        defaultParams.put("phone", str3 + "-" + str);
        defaultParams.put("smsCode", str2);
        fxdVar.postRequest(UriProvider.checkPhoneByNetEaseAuth(), defaultParams, httpRequestCallBack);
    }

    @Override // com.wooya.mobile.ui.me.setting.fragment.BaseResetFragment
    public final void W6(String str, String str2, String str3) {
        bf5 bf5Var = this.q;
        if (bf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bf5Var.j.setText(str);
        bf5 bf5Var2 = this.q;
        if (bf5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bf5Var2.k.setText("+" + str3);
        bf5 bf5Var3 = this.q;
        if (bf5Var3 != null) {
            ImgExtKt.loadNationalFlag(bf5Var3.f, str2);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.sh0
    public final void X3(vr9 vr9Var, String str, String str2) {
        str.getClass();
        str2.getClass();
        boolean z = this.p;
        ta7 ta7Var = this.k;
        if (z) {
            MinePresenter mvpPresenter = getMvpPresenter();
            FirebaseAuthManager firebaseAuthManager = FirebaseAuthManager.INSTANCE;
            mvpPresenter.c(firebaseAuthManager.getPhoneNumber(), vr9Var.getSmsCode(), firebaseAuthManager.getAreaCode(), str, str2, true, ((Number) ta7Var.getValue()).longValue());
            return;
        }
        Z6();
        MinePresenter mvpPresenter2 = getMvpPresenter();
        FirebaseAuthManager firebaseAuthManager2 = FirebaseAuthManager.INSTANCE;
        firebaseAuthManager2.getPhoneNumber();
        vr9Var.getSmsCode();
        firebaseAuthManager2.getAreaCode();
        ((Number) ta7Var.getValue()).longValue();
        mvpPresenter2.f();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    public final void Y6() {
        boolean z;
        bf5 bf5Var = this.q;
        if (bf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatButton appCompatButton = bf5Var.b;
        if (StringUtils.isNotEmpty(StringsKt.b0(String.valueOf(bf5Var.g.getText())).toString())) {
            bf5 bf5Var2 = this.q;
            if (bf5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            if (StringUtils.isNotEmpty(StringsKt.b0(String.valueOf(bf5Var2.c.getText())).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        appCompatButton.setEnabled(z);
    }

    public final void Z6() {
        dismissDialog();
        this.p = true;
        bf5 bf5Var = this.q;
        if (bf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bf5Var.c.setText(UiStateKt.toastDefault);
        bf5 bf5Var2 = this.q;
        if (bf5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(bf5Var2.i);
        bf5 bf5Var3 = this.q;
        if (bf5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(bf5Var3.h);
        bf5 bf5Var4 = this.q;
        if (bf5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bf5Var4.h.setText((CharSequence) getString(R.string.bind_phone_new_tip));
        bf5 bf5Var5 = this.q;
        if (bf5Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bf5Var5.b.setText(getString(R.string.replace2));
        bf5 bf5Var6 = this.q;
        if (bf5Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = bf5Var6.g;
        appCompatEditText.setText(UiStateKt.toastDefault);
        appCompatEditText.setFocusable(true);
        appCompatEditText.setFocusableInTouchMode(true);
        du0 du0VarD = T6().d();
        if (du0VarD != null) {
            p32 p32Var = du0VarD.a;
            if (p32Var != null) {
                p32Var.cancel();
                p32Var.onFinish();
            }
            du0VarD.a = null;
        }
        getParentFragmentManager().f0(ep.g(), "ResetPhoneFragment_RESULT");
    }

    public final void b2() {
        Z6();
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        bf5 bf5VarBind = bf5.bind(layoutInflater.inflate(R.layout.fragment_reset_phone, viewGroup, false));
        bf5VarBind.getClass();
        this.q = bf5VarBind;
        return bf5VarBind.a;
    }

    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        fh0 fh0VarT6 = T6();
        zg7 lifecycle = getLifecycle();
        lifecycle.getClass();
        bf5 bf5Var = this.q;
        if (bf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fh0VarT6.a(this, lifecycle, bf5Var.d, getDialogManager(), smsFilterInfo);
        fh0 fh0VarT7 = T6();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) fragmentActivityRequireActivity;
        String countryCode = U6().getCountryCode();
        countryCode.getClass();
        bf5 bf5Var2 = this.q;
        if (bf5Var2 != null) {
            fh0VarT7.b(appCompatActivity, countryCode, StringsKt.b0(String.valueOf(bf5Var2.g.getText())).toString());
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        V6().b.e(getViewLifecycleOwner(), new qc0(19, new z9a(this, 8)));
        int i = 0;
        int i2 = 1;
        try {
            UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
            if (currentUserInfo != null) {
                String str = currentUserInfo.phone;
                str.getClass();
                if (StringsKt.D(str, "-", false)) {
                    String str2 = currentUserInfo.phone;
                    str2.getClass();
                    String str3 = (String) StringsKt.T(str2, new String[]{"-"}, 0, 6).get(1);
                    bf5 bf5Var = this.q;
                    if (bf5Var == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    bf5Var.g.setText(str3);
                } else {
                    this.p = true;
                }
            }
        } catch (Exception unused) {
        }
        bf5 bf5Var2 = this.q;
        if (bf5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = bf5Var2.g;
        appCompatEditText.setFilters(new InputFilter[]{this.i});
        InputFilterExtKt.bindPhoneNumberInputFilter$default(appCompatEditText, 0, 1, null);
        appCompatEditText.addTextChangedListener(new kqa(this, i));
        bf5 bf5Var3 = this.q;
        if (bf5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = bf5Var3.c;
        InputFilterExtKt.bindVerifyCodeInputFilter$default(appCompatEditText2, 0, 1, null);
        appCompatEditText2.addTextChangedListener(new kqa(this, i2));
        bf5 bf5Var4 = this.q;
        if (bf5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bf5Var4.d.setOnClickListener(new View.OnClickListener() { // from class: hqa
            public final void onClick(View view2) {
                ResetPhoneFragment resetPhoneFragment = this.a;
                bf5 bf5Var5 = resetPhoneFragment.q;
                String str4 = null;
                if (bf5Var5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                String strM = gs7.m(bf5Var5.g);
                if (strM.length() > 0 && TextUtils.isDigitsOnly(strM)) {
                    str4 = strM;
                }
                if (str4 == null) {
                    resetPhoneFragment.toast(resetPhoneFragment.getString(R.string.input_correct_phone));
                    return;
                }
                SmsFilterInfo smsFilterInfo = resetPhoneFragment.T6().a;
                if (smsFilterInfo != null) {
                    resetPhoneFragment.onFilterSmsSuccess(smsFilterInfo);
                    return;
                }
                jm3 dialogManager = resetPhoneFragment.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                resetPhoneFragment.getMvpPresenter().filterSms(resetPhoneFragment.U6().getCountryShort(), resetPhoneFragment.U6().getCountryCode(), str4, 3);
            }
        });
        bf5 bf5Var5 = this.q;
        if (bf5Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bf5Var5.b.setOnClickListener(new View.OnClickListener() { // from class: iqa
            public final void onClick(View view2) {
                Bundle bundleG = ep.g();
                ResetPhoneFragment resetPhoneFragment = this.a;
                resetPhoneFragment.getParentFragmentManager().f0(bundleG, "ResetPhoneFragment_RESULT");
                bf5 bf5Var6 = resetPhoneFragment.q;
                if (bf5Var6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                StringsKt.b0(String.valueOf(bf5Var6.g.getText())).toString();
                bf5 bf5Var7 = resetPhoneFragment.q;
                if (bf5Var7 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                resetPhoneFragment.T6().c(gs7.m(bf5Var7.c));
            }
        });
        bf5 bf5Var6 = this.q;
        if (bf5Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bf5Var6.e.setOnClickListener(new View.OnClickListener() { // from class: jqa
            public final void onClick(View view2) {
                ResetPhoneFragment resetPhoneFragment = this.a;
                if (resetPhoneFragment.p) {
                    resetPhoneFragment.l.a(new Intent(resetPhoneFragment.requireContext(), SelectCountryActivity.class));
                }
            }
        });
        W6(U6().getCountryNameStr(requireContext()), U6().getCountryIcon(), U6().getCountryCode());
    }
}