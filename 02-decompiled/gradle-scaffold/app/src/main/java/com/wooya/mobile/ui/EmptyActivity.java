package com.wooya.mobile.ui;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.home.view.IMainView;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.home.MainPresenter;
import defpackage.bl;
import kotlin.Metadata;

@ev2(MainPresenter.class)
public final class EmptyActivity extends BaseMvpActivity<IMainView, MainPresenter> implements IMainView {
    public static final /* synthetic */ int c = 0;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kb2.a(this, new androidx.compose.runtime.internal.a(-681905872, true, new bl(this, 4)));
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}