package com.wooya.mobile.ui.me.user.activity;

import android.os.Bundle;
import android.view.View;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.dz7;
import kotlin.Metadata;

@ev2(MinePresenter.class)
public final class MedalRankListActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int c = 0;

    public final boolean blackStatusBar() {
        return false;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kb2.a(this, new androidx.compose.runtime.internal.a(1800715436, true, new dz7(this, 1)));
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}