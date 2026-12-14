package com.wooya.mobile.ui.home.fragment;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.home.ThemeConfigBean;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import defpackage.h66;
import defpackage.jo;
import defpackage.jy0;
import defpackage.lff;
import defpackage.t3;
import kotlin.Metadata;

public abstract class BaseThemeFragment<V extends h66, P extends t3> extends BaseMvpFragment<V, P> {
    public boolean a;
    public ThemeConfigBean b;

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment, com.hule.core.mvp.base.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((AppViewModel) BaseApplication.INSTANCE.getViewModel(AppViewModel.class)).getAppTheme().e(this, new jy0(0, new jo(this, 2)));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment
    public void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        this.a = bundle != null ? bundle.getBoolean("preview") : false;
        if (bundle != null) {
            this.b = (ThemeConfigBean) lff.r(bundle, "preTheme", ThemeConfigBean.class);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment, com.hule.core.mvp.base.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ThemeConfigBean themeConfigBean = this.b;
        if (themeConfigBean != null) {
            themeConfigBean.getClass();
            R6(themeConfigBean);
        }
    }

    public void R6(ThemeConfigBean themeConfigBean) {
    }
}