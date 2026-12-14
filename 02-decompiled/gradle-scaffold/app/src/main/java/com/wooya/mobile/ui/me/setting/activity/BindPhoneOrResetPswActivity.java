package com.wooya.mobile.ui.me.setting.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.user.bean.phone.ApplyBindPhoneRecordBean;
import com.tongdaxing.xchat_core.user.bean.phone.ApplyBindPhoneState;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.presenter.MinePresenter$getUserBindPhoneApplyRecord$1;
import com.wooya.mobile.ui.me.setting.activity.BindPhoneOrResetPswActivity;
import com.wooya.mobile.ui.me.setting.dialog.BindPhoneDialog;
import com.wooya.mobile.ui.me.setting.fragment.ResetPasswordFragment;
import com.wooya.mobile.ui.me.setting.fragment.ResetPhoneFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.fxd;
import defpackage.h82;
import defpackage.ha;
import defpackage.hb;
import defpackage.iee;
import defpackage.la;
import defpackage.n31;
import defpackage.p31;
import defpackage.te;
import defpackage.u;
import defpackage.xy0;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: BindPhoneOrResetPswActivity, BindPhoneDialog, bindPhoneOrResetPswActivity, BindPhoneDialog_RESULT, bindPhoneDialog
 */
public final class BindPhoneOrResetPswActivity extends Hilt_BindPhoneOrResetPswActivity<c66, MinePresenter> implements c66, f82 {
    public static final /* synthetic */ int k = 0;
    public final h42 f = new h42(dka.a.b(p31.class), new n31(this, 1), new n31(this, 0), new n31(this, 2));
    public final ta7 g = kotlin.a.a(LazyThreadSafetyMode.NONE, new ha(this, 26));
    public final ArrayList h = new ArrayList();
    public la i;
    public ApplyBindPhoneRecordBean j;

    public final void Z(ApplyBindPhoneState applyBindPhoneState) {
        ApplyBindPhoneRecordBean recordDTO;
        Integer status;
        this.j = applyBindPhoneState.getRecordDTO();
        boolean zIsShowApplyButton = applyBindPhoneState.isShowApplyButton();
        la laVar = this.i;
        if (!zIsShowApplyButton) {
            if (laVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(laVar.c);
            la laVar2 = this.i;
            if (laVar2 != null) {
                CommonViewExtKt.setGone(laVar2.e);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (laVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(laVar.c);
        if (applyBindPhoneState.getRecordDTO() == null || (recordDTO = applyBindPhoneState.getRecordDTO()) == null || (status = recordDTO.getStatus()) == null || status.intValue() != 0) {
            la laVar3 = this.i;
            if (laVar3 != null) {
                CommonViewExtKt.setGone(laVar3.e);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        la laVar4 = this.i;
        if (laVar4 != null) {
            CommonViewExtKt.setVisible(laVar4.e);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void c(int i) {
        ((p31) this.f.getValue()).c.k(Integer.valueOf(i));
    }

    @Override // com.wooya.mobile.ui.me.setting.activity.Hilt_BindPhoneOrResetPswActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        la laVarInflate = la.inflate(getLayoutInflater());
        laVarInflate.getClass();
        this.i = laVarInflate;
        setContentView(laVarInflate.a);
        la laVar = this.i;
        if (laVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i = 0;
        CommonViewExtKt.setOneClickListener(laVar.b, new Function1(this) { // from class: k31
            public final /* synthetic */ BindPhoneOrResetPswActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i2 = i;
                BindPhoneOrResetPswActivity bindPhoneOrResetPswActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = BindPhoneOrResetPswActivity.k;
                        ((View) obj).getClass();
                        bindPhoneOrResetPswActivity.finish();
                        return Unit.a;
                    default:
                        Integer num = (Integer) obj;
                        la laVar2 = bindPhoneOrResetPswActivity.i;
                        if (laVar2 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        ViewPager2 viewPager2 = laVar2.f;
                        num.getClass();
                        viewPager2.setCurrentItem(num.intValue());
                        return Unit.a;
                }
            }
        });
        ResetPhoneFragment resetPhoneFragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f0");
        if (resetPhoneFragment == null) {
            resetPhoneFragment = new ResetPhoneFragment();
        }
        ArrayList arrayList = this.h;
        arrayList.add(resetPhoneFragment);
        ResetPasswordFragment resetPasswordFragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f1");
        if (resetPasswordFragment == null) {
            resetPasswordFragment = new ResetPasswordFragment();
        }
        arrayList.add(resetPasswordFragment);
        h42 h42Var = this.f;
        int i2 = 2;
        ((p31) h42Var.getValue()).b.e(this, new u(i2, new ih0(this)));
        UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
        ta7 ta7Var = this.g;
        final int i3 = 1;
        if (currentUserInfo != null) {
            String str = currentUserInfo.phone;
            str.getClass();
            if (StringsKt.D(str, "-", false)) {
                String str2 = currentUserInfo.phone;
                str2.getClass();
                if (!TextUtils.isEmpty((String) StringsKt.T(str2, new String[]{"-"}, 0, 6).get(1))) {
                    ((ArrayList) ta7Var.getValue()).remove(0);
                    ((ArrayList) ta7Var.getValue()).add(0, new TabInfo(0, getString(R.string.account_tip)));
                }
            }
        }
        h82 h82Var = new h82((ArrayList) ta7Var.getValue());
        h82Var.i = 6.0f;
        h82Var.h = 16.0f;
        h82Var.l = this;
        h82Var.d = R.color.mm_theme;
        la laVar2 = this.i;
        if (laVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator = laVar2.d;
        r82 r82Var = new r82(this);
        r82Var.setAdapter(h82Var);
        r82Var.setAdjustMode(true);
        magicIndicator.setNavigator(r82Var);
        la laVar3 = this.i;
        if (laVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i4 = 4;
        laVar3.f.setAdapter(new te((AppCompatActivity) this, i4));
        la laVar4 = this.i;
        if (laVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        laVar4.f.setOffscreenPageLimit(arrayList.size());
        la laVar5 = this.i;
        if (laVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        iee.b(laVar5.d, laVar5.f);
        ((p31) h42Var.getValue()).d.e(this, new u(i2, new Function1(this) { // from class: k31
            public final /* synthetic */ BindPhoneOrResetPswActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i5 = i3;
                BindPhoneOrResetPswActivity bindPhoneOrResetPswActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = BindPhoneOrResetPswActivity.k;
                        ((View) obj).getClass();
                        bindPhoneOrResetPswActivity.finish();
                        return Unit.a;
                    default:
                        Integer num = (Integer) obj;
                        la laVar6 = bindPhoneOrResetPswActivity.i;
                        if (laVar6 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        ViewPager2 viewPager2 = laVar6.f;
                        num.getClass();
                        viewPager2.setCurrentItem(num.intValue());
                        return Unit.a;
                }
            }
        }));
        getSupportFragmentManager().g0("ResetPhoneFragment_RESULT", this, new hb(i4, h82Var, this));
        getSupportFragmentManager().g0("BindPhoneDialog_RESULT", this, new xy0(this, 12));
        la laVar6 = this.i;
        if (laVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        laVar6.c.setOnClickListener(new View.OnClickListener() { // from class: l31
            public final void onClick(View view) {
                Integer status;
                BindPhoneOrResetPswActivity bindPhoneOrResetPswActivity = this.a;
                ApplyBindPhoneRecordBean applyBindPhoneRecordBean = bindPhoneOrResetPswActivity.j;
                Bundle bundle2 = new Bundle();
                if (applyBindPhoneRecordBean != null && (status = applyBindPhoneRecordBean.getStatus()) != null && status.intValue() == 0) {
                    bundle2.putBoolean("isApplying", true);
                    bundle2.putParcelable("data", applyBindPhoneRecordBean);
                }
                BindPhoneDialog bindPhoneDialog = new BindPhoneDialog();
                bindPhoneDialog.setArguments(bundle2);
                bindPhoneDialog.show(bindPhoneOrResetPswActivity.getSupportFragmentManager(), "BindPhoneDialog");
            }
        });
        la laVar7 = this.i;
        if (laVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        laVar7.e.setOnClickListener(new View.OnClickListener() { // from class: m31
            public final void onClick(View view) {
                Integer status;
                BindPhoneOrResetPswActivity bindPhoneOrResetPswActivity = this.a;
                ApplyBindPhoneRecordBean applyBindPhoneRecordBean = bindPhoneOrResetPswActivity.j;
                Bundle bundle2 = new Bundle();
                if (applyBindPhoneRecordBean != null && (status = applyBindPhoneRecordBean.getStatus()) != null && status.intValue() == 0) {
                    bundle2.putBoolean("isApplying", true);
                    bundle2.putParcelable("data", applyBindPhoneRecordBean);
                }
                BindPhoneDialog bindPhoneDialog = new BindPhoneDialog();
                bindPhoneDialog.setArguments(bundle2);
                bindPhoneDialog.show(bindPhoneOrResetPswActivity.getSupportFragmentManager(), "BindPhoneDialog");
            }
        });
        MinePresenter mvpPresenter = getMvpPresenter();
        fxd fxdVar = mvpPresenter.a;
        MinePresenter$getUserBindPhoneApplyRecord$1 minePresenter$getUserBindPhoneApplyRecord$1 = new MinePresenter$getUserBindPhoneApplyRecord$1(mvpPresenter);
        fxdVar.getRequest(UriProvider.userGetPhoneBindingApplyRecord(), fxdVar.getDefaultParams(), minePresenter$getUserBindPhoneApplyRecord$1);
    }

    @Override // com.wooya.mobile.ui.me.setting.activity.Hilt_BindPhoneOrResetPswActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}