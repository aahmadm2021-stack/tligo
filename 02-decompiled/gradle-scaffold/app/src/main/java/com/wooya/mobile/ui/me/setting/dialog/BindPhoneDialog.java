package com.wooya.mobile.ui.me.setting.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.user.bean.phone.ApplyBindPhoneRecordBean;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.ui.login.activity.SelectCountryActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.setting.dialog.BindPhoneDialog;
import defpackage.j31;
import defpackage.xy0;
import defpackage.yj3;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: BindPhoneDialog, bindPhoneDialog, BindPhoneDialog_RESULT
 */
public final class BindPhoneDialog extends BaseMvpDialogFragment<c66, MinePresenter> implements c66 {
    public final ta7 i;
    public final ta7 j;
    public boolean k;
    public CountryInfo l = new CountryInfo();
    public final ug m;
    public yj3 n;

    public BindPhoneDialog() {
        final int i = 0;
        this.i = kotlin.a.b(new Function0(this) { // from class: e31
            public final /* synthetic */ BindPhoneDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                BindPhoneDialog bindPhoneDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = bindPhoneDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isApplying") : false);
                    default:
                        Bundle arguments2 = bindPhoneDialog.getArguments();
                        if (arguments2 != null) {
                            return (ApplyBindPhoneRecordBean) arguments2.getParcelable("data");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.j = kotlin.a.b(new Function0(this) { // from class: e31
            public final /* synthetic */ BindPhoneDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                BindPhoneDialog bindPhoneDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = bindPhoneDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isApplying") : false);
                    default:
                        Bundle arguments2 = bindPhoneDialog.getArguments();
                        if (arguments2 != null) {
                            return (ApplyBindPhoneRecordBean) arguments2.getParcelable("data");
                        }
                        return null;
                }
            }
        });
        ug ugVarRegisterForActivityResult = registerForActivityResult(new tg(1), new xy0(this, 11));
        ugVarRegisterForActivityResult.getClass();
        this.m = ugVarRegisterForActivityResult;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int S6() {
        return 17;
    }

    public final void U6() {
        yj3 yj3Var = this.n;
        if (yj3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        boolean z = false;
        CommonViewExtKt.visible(yj3Var.g, StringsKt.b0(String.valueOf(yj3Var.d.getText())).toString().length() > 0);
        yj3 yj3Var2 = this.n;
        if (yj3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Editable text = yj3Var2.h.getText();
        if (text != null && text.length() != 0) {
            yj3 yj3Var3 = this.n;
            if (yj3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            Editable text2 = yj3Var3.d.getText();
            if (text2 != null && text2.length() != 0) {
                yj3 yj3Var4 = this.n;
                if (yj3Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                Editable text3 = yj3Var4.d.getText();
                text3.getClass();
                if (text3.length() >= 6 && !V6()) {
                    z = true;
                }
            }
        }
        yj3 yj3Var5 = this.n;
        if (yj3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var5.b.setAlpha(z ? 1.0f : 0.5f);
        yj3 yj3Var6 = this.n;
        if (yj3Var6 != null) {
            yj3Var6.b.setEnabled(z);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final boolean V6() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final void W6(String str, String str2, String str3) {
        yj3 yj3Var = this.n;
        if (yj3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var.i.setText(str);
        yj3 yj3Var2 = this.n;
        if (yj3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var2.j.setText("+" + str3);
        yj3 yj3Var3 = this.n;
        if (yj3Var3 != null) {
            ImgExtKt.loadNationalFlag(yj3Var3.f, str2);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        yj3 yj3VarBind = yj3.bind(layoutInflater.inflate(R.layout.dialog_bind_phone, viewGroup, false));
        yj3VarBind.getClass();
        this.n = yj3VarBind;
        return yj3VarBind.a;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        Object next;
        Window window;
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        yj3 yj3Var = this.n;
        if (yj3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var.e.setOnClickListener(new View.OnClickListener() { // from class: f31
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        yj3 yj3Var2 = this.n;
        if (yj3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var2.d.addTextChangedListener(new j31(this, 0));
        yj3 yj3Var3 = this.n;
        if (yj3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var3.h.addTextChangedListener(new j31(this, 1));
        yj3 yj3Var4 = this.n;
        if (yj3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var4.d.setEnabled(!V6());
        yj3 yj3Var5 = this.n;
        if (yj3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var5.d.setFocusable(!V6());
        yj3 yj3Var6 = this.n;
        if (yj3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var6.d.setFocusableInTouchMode(!V6());
        yj3 yj3Var7 = this.n;
        if (yj3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var7.h.setEnabled(!V6());
        yj3 yj3Var8 = this.n;
        if (yj3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var8.h.setFocusable(!V6());
        yj3 yj3Var9 = this.n;
        if (yj3Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var9.h.setFocusableInTouchMode(!V6());
        yj3 yj3Var10 = this.n;
        if (yj3Var10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yj3Var10.g.setOnClickListener(new View.OnClickListener() { // from class: g31
            public final void onClick(View view2) {
                BindPhoneDialog bindPhoneDialog = this.a;
                boolean z = bindPhoneDialog.k;
                bindPhoneDialog.k = !z;
                yj3 yj3Var11 = bindPhoneDialog.n;
                if (z) {
                    if (yj3Var11 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    yj3Var11.g.setImageResource(R.mipmap.ic_input_password_hide);
                    yj3 yj3Var12 = bindPhoneDialog.n;
                    if (yj3Var12 != null) {
                        yj3Var12.d.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        return;
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
                if (yj3Var11 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                yj3Var11.g.setImageResource(R.mipmap.ic_input_password_show);
                yj3 yj3Var13 = bindPhoneDialog.n;
                if (yj3Var13 != null) {
                    yj3Var13.d.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        boolean zV6 = V6();
        yj3 yj3Var11 = this.n;
        if (zV6) {
            if (yj3Var11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            yj3Var11.b.changeGradientColor(new int[]{-527630, -527630});
            yj3 yj3Var12 = this.n;
            if (yj3Var12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            yj3Var12.b.setTextColor(-5197648);
            yj3 yj3Var13 = this.n;
            if (yj3Var13 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            yj3Var13.b.setText(R.string.bing_phone_applying);
            ApplyBindPhoneRecordBean applyBindPhoneRecordBean = (ApplyBindPhoneRecordBean) this.j.getValue();
            if (applyBindPhoneRecordBean != null) {
                String phone = applyBindPhoneRecordBean.getPhone();
                List listT = phone != null ? StringsKt.T(phone, new String[]{"-"}, 0, 6) : null;
                if (listT != null && listT.size() == 2) {
                    String str = (String) listT.get(0);
                    List countryInfo = DemoCache.readCountryInfo();
                    if (countryInfo != null) {
                        Iterator it = countryInfo.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.b(((CountryInfo) next).getCountryCode(), str));
                        CountryInfo countryInfo2 = (CountryInfo) next;
                        if (countryInfo2 != null) {
                            this.l = countryInfo2;
                            W6(countryInfo2.getCountryNameStr(requireContext()), countryInfo2.getCountryIcon(), countryInfo2.getCountryCode());
                        }
                    }
                    String str2 = (String) listT.get(1);
                    yj3 yj3Var14 = this.n;
                    if (yj3Var14 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    yj3Var14.h.setText(str2);
                }
                yj3 yj3Var15 = this.n;
                if (yj3Var15 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                yj3Var15.d.setText(applyBindPhoneRecordBean.getPassword());
            }
        } else {
            if (yj3Var11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            yj3Var11.c.setOnClickListener(new View.OnClickListener() { // from class: h31
                public final void onClick(View view2) {
                    BindPhoneDialog bindPhoneDialog = this.a;
                    bindPhoneDialog.m.a(new Intent(bindPhoneDialog.requireContext(), SelectCountryActivity.class));
                }
            });
            yj3 yj3Var16 = this.n;
            if (yj3Var16 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            yj3Var16.b.setOnClickListener(new View.OnClickListener() { // from class: i31
                public final void onClick(View view2) {
                    BindPhoneDialog bindPhoneDialog = this.a;
                    jm3 dialogManager = bindPhoneDialog.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.p();
                    }
                    final MinePresenter mvpPresenter = bindPhoneDialog.getMvpPresenter();
                    if (mvpPresenter != null) {
                        String countryCode = bindPhoneDialog.l.getCountryCode();
                        yj3 yj3Var17 = bindPhoneDialog.n;
                        if (yj3Var17 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        String str3 = countryCode + "-" + yj3Var17.h.getText();
                        yj3 yj3Var18 = bindPhoneDialog.n;
                        if (yj3Var18 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        String strValueOf = String.valueOf(yj3Var18.d.getText());
                        fxd fxdVar = mvpPresenter.a;
                        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$applyBindPhone$1
                            public final void onFailure(int i, String str4) {
                                SingleToastUtil.showToast(str4);
                            }

                            public final void onFinish() {
                                MinePresenter minePresenter = mvpPresenter;
                                if (minePresenter.getMvpView() != null) {
                                    c66 mvpView = minePresenter.getMvpView();
                                    mvpView.getClass();
                                    mvpView.dismissDialog();
                                }
                            }

                            public final void onSuccess(String str4, Object obj) {
                                SingleToastUtil.showToast(R.string.bing_phone_apply_success);
                                c66 mvpView = mvpPresenter.getMvpView();
                                if (mvpView != null) {
                                    mvpView.z();
                                }
                            }
                        };
                        Map defaultParams = fxdVar.getDefaultParams();
                        defaultParams.put("phone", str3);
                        defaultParams.put("pwd", strValueOf);
                        fxdVar.postRequest(UriProvider.applyBindPhone(), defaultParams, httpRequestCallBack);
                    }
                }
            });
            yj3 yj3Var17 = this.n;
            if (yj3Var17 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            yj3Var17.b.changeGradientColor(new int[]{-36270, -109986});
            yj3 yj3Var18 = this.n;
            if (yj3Var18 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            yj3Var18.b.setTextColor(-1);
            yj3 yj3Var19 = this.n;
            if (yj3Var19 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            yj3Var19.b.setText(R.string.bing_phone_apply);
        }
        CountryInfo countryInfo3 = new CountryInfo();
        countryInfo3.setCountryName(" Pakistan");
        countryInfo3.setCountryNameAr("باكستان");
        countryInfo3.setCountryNameCn("巴基斯坦");
        countryInfo3.setCountryNameVi("Pakistan");
        countryInfo3.setCountryIcon("https://pic.vchat-onlie.com/country/flag/ic_pakistan.png");
        countryInfo3.setCountryShort("PK");
        countryInfo3.setCountryCode("92");
        this.l = countryInfo3;
        if (V6()) {
            return;
        }
        W6(this.l.getCountryNameStr(requireContext()), this.l.getCountryIcon(), this.l.getCountryCode());
        yj3 yj3Var20 = this.n;
        if (yj3Var20 != null) {
            yj3Var20.b.setAlpha(0.5f);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void z() {
        getParentFragmentManager().f0(ep.g(), "BindPhoneDialog_RESULT");
        dismiss();
    }
}