package com.wooya.mobile.ui.me.setting.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.Editable;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.FirebaseAuthManager;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.ext.InputFilterExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.setting.fragment.ResetPasswordFragment;
import defpackage.af5;
import defpackage.fh0;
import defpackage.fqa;
import defpackage.u;
import defpackage.yv9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(MinePresenter.class)
public final class ResetPasswordFragment extends Hilt_ResetPasswordFragment {
    public af5 p;
    public final ta7 q = a.b(new yv9(21));
    public boolean r;
    public boolean s;

    public final void H2(String str) {
        SingleToastUtil.showToast(R.string.reset_password_success);
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.q(getString(R.string.setting_logout), true);
        }
        String access_token = fo2.c(IAuthCore.class).getCurrentAccount().getAccess_token();
        if (StringUtils.isNotEmpty(access_token)) {
            fo2.c(IAuthCore.class).accLogout(access_token, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.setting.fragment.ResetPasswordFragment$exitAccount$1
                public final void onFailure(int i, String str2) {
                    str2.getClass();
                }

                public final void onFinish() {
                    RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                    ResetPasswordFragment resetPasswordFragment = this.a;
                    if (currentRoomInfo != null) {
                        ((com.wooya.mobile.room.model.a) resetPasswordFragment.q.getValue()).g((mi1) null);
                    }
                    DemoCache.setShowNewUser(false);
                    ku5 ku5Var = ju5.b;
                    if (ku5Var != null) {
                        ku5Var.a();
                    }
                    fo2.c(IAuthCore.class).logout();
                    ReUsedSocketFactory.destroy();
                    jm3 dialogManager2 = resetPasswordFragment.getDialogManager();
                    if (dialogManager2 != null) {
                        dialogManager2.b();
                    }
                    BranchTrackManager.logout();
                    resetPasswordFragment.finish();
                }

                public final void onSuccess(String str2, Object obj) {
                    str2.getClass();
                }
            });
        }
    }

    @Override // defpackage.sh0
    public final void I5(String str, String str2, String str3) {
        z6d.r(str, str2, str3);
        af5 af5Var = this.p;
        if (af5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Editable text = af5Var.f.getText();
        CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
        af5 af5Var2 = this.p;
        if (af5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Editable text2 = af5Var2.g.getText();
        CharSequence charSequenceB1 = text2 != null ? StringsKt.b0(text2) : null;
        if (charSequenceB0 == null || charSequenceB0.length() == 0 || charSequenceB1 == null || charSequenceB1.length() == 0 || !Intrinsics.b(charSequenceB0.toString(), charSequenceB1.toString())) {
            toast(R.string.two_passwords_are_different);
        } else {
            getMvpPresenter().x(str, str3, charSequenceB0.toString(), charSequenceB1.toString(), str2);
        }
    }

    @Override // defpackage.sh0
    public final void X3(vr9 vr9Var, String str, String str2) {
        str.getClass();
        str2.getClass();
        af5 af5Var = this.p;
        if (af5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Editable text = af5Var.f.getText();
        CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
        af5 af5Var2 = this.p;
        if (af5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Editable text2 = af5Var2.g.getText();
        CharSequence charSequenceB1 = text2 != null ? StringsKt.b0(text2) : null;
        if (charSequenceB0 == null || charSequenceB0.length() == 0 || charSequenceB1 == null || charSequenceB1.length() == 0 || !Intrinsics.b(charSequenceB0.toString(), charSequenceB1.toString())) {
            toast(R.string.two_passwords_are_different);
            return;
        }
        MinePresenter mvpPresenter = getMvpPresenter();
        FirebaseAuthManager firebaseAuthManager = FirebaseAuthManager.INSTANCE;
        mvpPresenter.w(firebaseAuthManager.getPhoneNumber(), firebaseAuthManager.getAreaCode(), charSequenceB0.toString(), charSequenceB1.toString(), vr9Var.getSmsCode(), str, str2);
    }

    public final void Y6() {
        af5 af5Var = this.p;
        if (af5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        boolean z = false;
        CommonViewExtKt.visible(af5Var.i, StringsKt.b0(String.valueOf(af5Var.f.getText())).toString().length() > 0);
        af5 af5Var2 = this.p;
        if (af5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(af5Var2.j, StringsKt.b0(String.valueOf(af5Var2.g.getText())).toString().length() > 0);
        af5 af5Var3 = this.p;
        if (af5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatButton appCompatButton = af5Var3.e;
        Editable text = af5Var3.m.getText();
        if (text != null && text.length() != 0) {
            af5 af5Var4 = this.p;
            if (af5Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            Editable text2 = af5Var4.c.getText();
            if (text2 != null && text2.length() != 0) {
                af5 af5Var5 = this.p;
                if (af5Var5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                Editable text3 = af5Var5.f.getText();
                if (text3 != null && text3.length() != 0) {
                    af5 af5Var6 = this.p;
                    if (af5Var6 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    Editable text4 = af5Var6.g.getText();
                    if (text4 != null && text4.length() != 0) {
                        z = true;
                    }
                }
            }
        }
        appCompatButton.setEnabled(z);
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        af5 af5VarBind = af5.bind(layoutInflater.inflate(R.layout.fragment_reset_password, viewGroup, false));
        af5VarBind.getClass();
        this.p = af5VarBind;
        return af5VarBind.a;
    }

    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        fh0 fh0VarT6 = T6();
        zg7 lifecycle = getLifecycle();
        lifecycle.getClass();
        af5 af5Var = this.p;
        if (af5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fh0VarT6.a(this, lifecycle, af5Var.d, getDialogManager(), smsFilterInfo);
        fh0 fh0VarT7 = T6();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) fragmentActivityRequireActivity;
        String countryCode = U6().getCountryCode();
        countryCode.getClass();
        af5 af5Var2 = this.p;
        if (af5Var2 != null) {
            fh0VarT7.b(appCompatActivity, countryCode, StringsKt.b0(String.valueOf(af5Var2.m.getText())).toString());
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        final int i = 0;
        int i2 = 15;
        V6().b.e(getViewLifecycleOwner(), new u(i2, new Function1(this) { // from class: zpa
            public final /* synthetic */ ResetPasswordFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                String str;
                int i3 = i;
                ResetPasswordFragment resetPasswordFragment = this.b;
                switch (i3) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        af5 af5Var = resetPasswordFragment.p;
                        if (af5Var == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(af5Var.k, true ^ bool.booleanValue());
                        af5 af5Var2 = resetPasswordFragment.p;
                        if (af5Var2 != null) {
                            CommonViewExtKt.visible(af5Var2.l, bool.booleanValue());
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                    case 1:
                        UserInfo userInfo = (UserInfo) resetPasswordFragment.g.getValue();
                        if (userInfo == null || (str = userInfo.phone) == null) {
                            str = UiStateKt.toastDefault;
                        }
                        if (StringsKt.D(str, "-", false)) {
                            str = ((String[]) StringsKt.T(str, new String[]{"-"}, 0, 6).toArray(new String[0]))[1];
                        }
                        af5 af5Var3 = resetPasswordFragment.p;
                        if (af5Var3 != null) {
                            af5Var3.m.setText(str);
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                    default:
                        CountryInfo countryInfo = (CountryInfo) obj;
                        countryInfo.getClass();
                        resetPasswordFragment.f = countryInfo;
                        af5 af5Var4 = resetPasswordFragment.p;
                        if (af5Var4 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        af5Var4.n.setText(countryInfo.getCountryNameStr(resetPasswordFragment.requireContext()));
                        af5 af5Var5 = resetPasswordFragment.p;
                        if (af5Var5 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        af5Var5.o.setText("+" + countryInfo.getCountryCode());
                        af5 af5Var6 = resetPasswordFragment.p;
                        if (af5Var6 != null) {
                            ImgExtKt.loadNationalFlag(af5Var6.h, countryInfo.getCountryIcon());
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                }
            }
        }));
        final int i3 = 1;
        V6().g.e(getViewLifecycleOwner(), new u(i2, new Function1(this) { // from class: zpa
            public final /* synthetic */ ResetPasswordFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                String str;
                int i4 = i3;
                ResetPasswordFragment resetPasswordFragment = this.b;
                switch (i4) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        af5 af5Var = resetPasswordFragment.p;
                        if (af5Var == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(af5Var.k, true ^ bool.booleanValue());
                        af5 af5Var2 = resetPasswordFragment.p;
                        if (af5Var2 != null) {
                            CommonViewExtKt.visible(af5Var2.l, bool.booleanValue());
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                    case 1:
                        UserInfo userInfo = (UserInfo) resetPasswordFragment.g.getValue();
                        if (userInfo == null || (str = userInfo.phone) == null) {
                            str = UiStateKt.toastDefault;
                        }
                        if (StringsKt.D(str, "-", false)) {
                            str = ((String[]) StringsKt.T(str, new String[]{"-"}, 0, 6).toArray(new String[0]))[1];
                        }
                        af5 af5Var3 = resetPasswordFragment.p;
                        if (af5Var3 != null) {
                            af5Var3.m.setText(str);
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                    default:
                        CountryInfo countryInfo = (CountryInfo) obj;
                        countryInfo.getClass();
                        resetPasswordFragment.f = countryInfo;
                        af5 af5Var4 = resetPasswordFragment.p;
                        if (af5Var4 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        af5Var4.n.setText(countryInfo.getCountryNameStr(resetPasswordFragment.requireContext()));
                        af5 af5Var5 = resetPasswordFragment.p;
                        if (af5Var5 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        af5Var5.o.setText("+" + countryInfo.getCountryCode());
                        af5 af5Var6 = resetPasswordFragment.p;
                        if (af5Var6 != null) {
                            ImgExtKt.loadNationalFlag(af5Var6.h, countryInfo.getCountryIcon());
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                }
            }
        }));
        final int i4 = 2;
        V6().i.e(getViewLifecycleOwner(), new u(i2, new Function1(this) { // from class: zpa
            public final /* synthetic */ ResetPasswordFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                String str;
                int i5 = i4;
                ResetPasswordFragment resetPasswordFragment = this.b;
                switch (i5) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        af5 af5Var = resetPasswordFragment.p;
                        if (af5Var == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(af5Var.k, true ^ bool.booleanValue());
                        af5 af5Var2 = resetPasswordFragment.p;
                        if (af5Var2 != null) {
                            CommonViewExtKt.visible(af5Var2.l, bool.booleanValue());
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                    case 1:
                        UserInfo userInfo = (UserInfo) resetPasswordFragment.g.getValue();
                        if (userInfo == null || (str = userInfo.phone) == null) {
                            str = UiStateKt.toastDefault;
                        }
                        if (StringsKt.D(str, "-", false)) {
                            str = ((String[]) StringsKt.T(str, new String[]{"-"}, 0, 6).toArray(new String[0]))[1];
                        }
                        af5 af5Var3 = resetPasswordFragment.p;
                        if (af5Var3 != null) {
                            af5Var3.m.setText(str);
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                    default:
                        CountryInfo countryInfo = (CountryInfo) obj;
                        countryInfo.getClass();
                        resetPasswordFragment.f = countryInfo;
                        af5 af5Var4 = resetPasswordFragment.p;
                        if (af5Var4 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        af5Var4.n.setText(countryInfo.getCountryNameStr(resetPasswordFragment.requireContext()));
                        af5 af5Var5 = resetPasswordFragment.p;
                        if (af5Var5 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        af5Var5.o.setText("+" + countryInfo.getCountryCode());
                        af5 af5Var6 = resetPasswordFragment.p;
                        if (af5Var6 != null) {
                            ImgExtKt.loadNationalFlag(af5Var6.h, countryInfo.getCountryIcon());
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                }
            }
        }));
        af5 af5Var = this.p;
        if (af5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        af5Var.b.setOnClickListener(new View.OnClickListener() { // from class: aqa
            public final void onClick(View view2) {
                this.a.V6().c.k(0);
            }
        });
        af5 af5Var2 = this.p;
        if (af5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        af5Var2.m.setFocusable(false);
        af5 af5Var3 = this.p;
        if (af5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        af5Var3.m.setFocusableInTouchMode(false);
        af5 af5Var4 = this.p;
        if (af5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = af5Var4.c;
        InputFilterExtKt.bindVerifyCodeInputFilter$default(appCompatEditText, 0, 1, null);
        appCompatEditText.addTextChangedListener(new fqa(this, i4));
        af5 af5Var5 = this.p;
        if (af5Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        af5Var5.d.setClickable(true);
        af5 af5Var6 = this.p;
        if (af5Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        af5Var6.f.addTextChangedListener(new fqa(this, i));
        af5 af5Var7 = this.p;
        if (af5Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        af5Var7.g.addTextChangedListener(new fqa(this, i3));
        af5 af5Var8 = this.p;
        if (af5Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        af5Var8.d.setOnClickListener(new View.OnClickListener() { // from class: bqa
            public final void onClick(View view2) {
                ResetPasswordFragment resetPasswordFragment = this.a;
                af5 af5Var9 = resetPasswordFragment.p;
                if (af5Var9 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                Editable text = af5Var9.m.getText();
                CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
                if (charSequenceB0 == null || charSequenceB0.length() == 0) {
                    resetPasswordFragment.toast(R.string.phone_is_not_empty);
                    return;
                }
                SmsFilterInfo smsFilterInfo = resetPasswordFragment.T6().a;
                if (smsFilterInfo != null) {
                    resetPasswordFragment.onFilterSmsSuccess(smsFilterInfo);
                    return;
                }
                CountryInfo countryInfo = (CountryInfo) resetPasswordFragment.V6().i.d();
                if (countryInfo == null) {
                    return;
                }
                jm3 dialogManager = resetPasswordFragment.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                resetPasswordFragment.getMvpPresenter().filterSms(countryInfo.getCountryShort(), countryInfo.getCountryCode(), charSequenceB0.toString(), 5);
            }
        });
        af5 af5Var9 = this.p;
        if (af5Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        af5Var9.e.setOnClickListener(new View.OnClickListener() { // from class: cqa
            public final void onClick(View view2) {
                ResetPasswordFragment resetPasswordFragment = this.a;
                af5 af5Var10 = resetPasswordFragment.p;
                if (af5Var10 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                Editable text = af5Var10.m.getText();
                CharSequence charSequenceB0 = text != null ? StringsKt.b0(text) : null;
                if (charSequenceB0 == null || charSequenceB0.length() == 0) {
                    resetPasswordFragment.toast(R.string.phone_is_not_empty);
                    return;
                }
                af5 af5Var11 = resetPasswordFragment.p;
                if (af5Var11 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                Editable text2 = af5Var11.c.getText();
                CharSequence charSequenceB1 = text2 != null ? StringsKt.b0(text2) : null;
                if (charSequenceB1 == null || charSequenceB1.length() == 0) {
                    resetPasswordFragment.toast(R.string.input_verify_code);
                    return;
                }
                af5 af5Var12 = resetPasswordFragment.p;
                if (af5Var12 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                Editable text3 = af5Var12.f.getText();
                CharSequence charSequenceB2 = text3 != null ? StringsKt.b0(text3) : null;
                af5 af5Var13 = resetPasswordFragment.p;
                if (af5Var13 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                Editable text4 = af5Var13.g.getText();
                CharSequence charSequenceB3 = text4 != null ? StringsKt.b0(text4) : null;
                if (charSequenceB2 == null || charSequenceB2.length() == 0 || charSequenceB3 == null || charSequenceB3.length() == 0 || !Intrinsics.b(charSequenceB2.toString(), charSequenceB3.toString())) {
                    resetPasswordFragment.toast(R.string.two_passwords_are_different);
                } else {
                    resetPasswordFragment.T6().c(charSequenceB1.toString());
                }
            }
        });
        af5 af5Var10 = this.p;
        if (af5Var10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        af5Var10.i.setOnClickListener(new View.OnClickListener() { // from class: dqa
            public final void onClick(View view2) {
                ResetPasswordFragment resetPasswordFragment = this.a;
                boolean z = resetPasswordFragment.r;
                resetPasswordFragment.r = !z;
                af5 af5Var11 = resetPasswordFragment.p;
                if (z) {
                    if (af5Var11 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    af5Var11.i.setImageResource(R.mipmap.ic_input_password_hide);
                    af5 af5Var12 = resetPasswordFragment.p;
                    if (af5Var12 != null) {
                        af5Var12.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        return;
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
                if (af5Var11 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                af5Var11.i.setImageResource(R.mipmap.ic_input_password_show);
                af5 af5Var13 = resetPasswordFragment.p;
                if (af5Var13 != null) {
                    af5Var13.f.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        af5 af5Var11 = this.p;
        if (af5Var11 != null) {
            af5Var11.j.setOnClickListener(new View.OnClickListener() { // from class: eqa
                public final void onClick(View view2) {
                    ResetPasswordFragment resetPasswordFragment = this.a;
                    boolean z = resetPasswordFragment.s;
                    resetPasswordFragment.s = !z;
                    af5 af5Var12 = resetPasswordFragment.p;
                    if (z) {
                        if (af5Var12 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        af5Var12.j.setImageResource(R.mipmap.ic_input_password_hide);
                        af5 af5Var13 = resetPasswordFragment.p;
                        if (af5Var13 != null) {
                            af5Var13.g.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            return;
                        } else {
                            Intrinsics.h("binding");
                            throw null;
                        }
                    }
                    if (af5Var12 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    af5Var12.j.setImageResource(R.mipmap.ic_input_password_show);
                    af5 af5Var14 = resetPasswordFragment.p;
                    if (af5Var14 != null) {
                        af5Var14.g.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}