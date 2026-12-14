package com.wooya.mobile.ui.me.setting.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.fh0;
import defpackage.p31;
import defpackage.sh0;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(MinePresenter.class)
public abstract class BaseResetFragment extends Hilt_BaseResetFragment<c66, MinePresenter> implements c66, sh0 {
    public CountryInfo f;
    public fh0 h;
    public final h42 j;
    public final ug l;
    public final ta7 g = a.a(LazyThreadSafetyMode.NONE, new ds0(6));
    public final dx0 i = new dx0(0);
    public final ta7 k = a.b(new ds0(7));

    public BaseResetFragment() {
        final Function0 function0 = null;
        this.j = new h42(dka.a.b(p31.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.me.setting.fragment.BaseResetFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.me.setting.fragment.BaseResetFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final lde invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.me.setting.fragment.BaseResetFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final mv2 invoke() {
                mv2 mv2Var;
                Function0 function1 = function0;
                return (function1 == null || (mv2Var = (mv2) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : mv2Var;
            }
        });
        ug ugVarRegisterForActivityResult = registerForActivityResult(new tg(1), new nh0(this, 12));
        ugVarRegisterForActivityResult.getClass();
        this.l = ugVarRegisterForActivityResult;
    }

    public final fh0 T6() {
        fh0 fh0Var = this.h;
        if (fh0Var != null) {
            return fh0Var;
        }
        Intrinsics.h("authCodeWrapperFactory");
        throw null;
    }

    public final CountryInfo U6() {
        CountryInfo countryInfo = this.f;
        if (countryInfo != null) {
            return countryInfo;
        }
        Intrinsics.h("_countryInfo");
        throw null;
    }

    public final p31 V6() {
        return (p31) this.j.getValue();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        CountryInfo countryInfo;
        String str;
        UserInfo userInfo;
        String str2;
        List listT;
        layoutInflater.getClass();
        ta7 ta7Var = this.g;
        UserInfo userInfo2 = (UserInfo) ta7Var.getValue();
        if (TextUtils.isEmpty((userInfo2 == null || (str = userInfo2.phone) == null || !StringsKt.D(str, "-", false) || (userInfo = (UserInfo) ta7Var.getValue()) == null || (str2 = userInfo.phone) == null || (listT = StringsKt.T(str2, new String[]{"-"}, 0, 6)) == null) ? null : ((String[]) listT.toArray(new String[0]))[1])) {
            countryInfo = new CountryInfo();
            countryInfo.setCountryName(" Pakistan");
            countryInfo.setCountryNameAr("باكستان");
            countryInfo.setCountryNameCn("巴基斯坦");
            countryInfo.setCountryNameVi("Pakistan");
            countryInfo.setCountryIcon("https://pic.vchat-onlie.com/country/flag/ic_pakistan.png");
            countryInfo.setCountryShort("PK");
            countryInfo.setCountryCode("92");
        } else {
            Object objD = V6().i.d();
            if (objD == null) {
                l10.n("Required value was null.");
                return null;
            }
            countryInfo = (CountryInfo) objD;
        }
        this.f = countryInfo;
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final void onDestroyView() {
        T6().a = null;
        super.onDestroyView();
    }

    public void W6(String str, String str2, String str3) {
    }
}