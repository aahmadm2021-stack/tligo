package com.wooya.mobile.ui.family;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.ui.family.viewmodel.FamilyCreateViewModel;
import defpackage.or4;
import defpackage.rr4;
import defpackage.sd0;
import kotlin.Metadata;
import kotlinx.coroutines.flow.h0;

@ev2(BaseMvpPresenter.class)
public final class FamilyCreateActivity extends BaseActivity<h66, BaseMvpPresenter<h66>> implements h66, wva {
    public static final /* synthetic */ int e = 0;
    public final h42 d = new h42(dka.a.b(FamilyCreateViewModel.class), new or4(this, 1), new or4(this, 0), new or4(this, 2));

    public final void F3(CountryInfo countryInfo) {
        FamilyCreateViewModel familyCreateViewModelS1 = s1();
        String countryShort = countryInfo.getCountryShort();
        String countryIcon = countryInfo.getCountryIcon();
        String countryName = countryInfo.getCountryName();
        h0 h0Var = familyCreateViewModelS1.b;
        h0Var.l((Object) null, rr4.a((rr4) h0Var.getValue(), null, null, null, countryShort, null, null, null, 503));
        while (true) {
            Object value = h0Var.getValue();
            rr4 rr4Var = (rr4) value;
            q2c q2cVar = rr4Var.h;
            q2cVar.remove(1);
            String str = countryName;
            String str2 = countryIcon;
            if (h0Var.j(value, rr4.a(rr4Var, null, str2, str, countryShort, null, null, q2cVar, 369))) {
                return;
            }
            countryIcon = str2;
            countryName = str;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public final void X0(String str, String str2) {
        str.getClass();
        s1().c(str);
    }

    public final void onCreate(Bundle bundle) {
        Object value;
        super.onCreate(bundle);
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        int i = cacheLoginUserInfo != null ? cacheLoginUserInfo.charmLevel : 0;
        UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        boolean z = i >= 15 || (cacheLoginUserInfo2 != null ? cacheLoginUserInfo2.videoRoomExperLevel : 0) >= 15;
        if (z) {
            h0 h0Var = s1().b;
            do {
                value = h0Var.getValue();
            } while (!h0Var.j(value, rr4.a((rr4) value, null, null, null, null, null, null, null, 447)));
        }
        kb2.a(this, new androidx.compose.runtime.internal.a(-132751212, true, new sd0(this, z)));
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.o(getString(R.string.family_create_tip_title), getString(R.string.family_create_tip_content), getString(R.string.family_create_tip_ok), false, new cd4(5));
        }
    }

    public final FamilyCreateViewModel s1() {
        return (FamilyCreateViewModel) this.d.getValue();
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}