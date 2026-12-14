package com.wooya.mobile.ui.club.activity;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import defpackage.a82;
import defpackage.b63;
import defpackage.q14;
import defpackage.qc0;
import java.util.LinkedHashMap;
import kotlin.Metadata;

@ev2(BaseMvpPresenter.class)
public final class DynamicClubModifyActivity extends Hilt_DynamicClubModifyActivity<h66, BaseMvpPresenter<h66>> implements h66 {
    public static final /* synthetic */ int j = 0;
    public com.wooya.mobile.ui.club.viewmodel.a g;
    public final ta7 h = kotlin.a.b(new q14(this, 0));
    public final LinkedHashMap i = new LinkedHashMap();

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public final void X0(String str, String str2) {
        str.getClass();
        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new DynamicClubModifyActivity$onUpLoadSuccess$1(this, str, null), 1, (Object) null);
    }

    @Override // com.wooya.mobile.ui.club.activity.Hilt_DynamicClubModifyActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppViewModel.Companion.get().getDynamicClubUserRoleState().e(this, new qc0(9, new b(this, 1)));
        getSupportFragmentManager().g0("ShareUserSelectTabDialog_RESULT", this, new b63(this, 6));
        kb2.a(this, new androidx.compose.runtime.internal.a(1309629513, true, new a82(this, 19)));
    }

    public final DynamicClubBean u1() {
        return (DynamicClubBean) this.h.getValue();
    }

    @Override // com.wooya.mobile.ui.club.activity.Hilt_DynamicClubModifyActivity, com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}