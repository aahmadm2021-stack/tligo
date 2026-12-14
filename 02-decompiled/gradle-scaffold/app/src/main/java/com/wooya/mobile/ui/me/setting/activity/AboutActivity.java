package com.wooya.mobile.ui.me.setting.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.user.bean.update.AppAboutUpdateBean;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.setting.activity.AboutActivity;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.gs7;
import defpackage.u;
import defpackage.z9;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class AboutActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int e = 0;
    public z9 c;
    public String d;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z9 z9VarInflate = z9.inflate(getLayoutInflater());
        z9VarInflate.getClass();
        this.c = z9VarInflate;
        setContentView(z9VarInflate.getRoot());
        z9 z9Var = this.c;
        if (z9Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = z9Var.c;
        appToolBar.getClass();
        back(appToolBar);
        String localVersionName = BasicConfig.getLocalVersionName(this);
        z9 z9Var2 = this.c;
        if (z9Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = z9Var2.d;
        Locale locale = Locale.getDefault();
        String string = getString(R.string.about_version_name);
        string.getClass();
        gs7.A(new Object[]{localVersionName}, 1, locale, string, appCompatTextView);
        z9 z9Var3 = this.c;
        if (z9Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        z9Var3.b.setOnClickListener(new View.OnClickListener() { // from class: r
            public final void onClick(View view) {
                int i = AboutActivity.e;
                int i2 = CommonWebViewActivity.S;
                AboutActivity aboutActivity = this.a;
                f18.H0(aboutActivity, aboutActivity.d);
            }
        });
        z9 z9Var4 = this.c;
        if (z9Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        z9Var4.a.setOnClickListener(new View.OnClickListener() { // from class: s
            public final void onClick(View view) {
                AboutActivity aboutActivity = this.a;
                int i = AboutActivity.e;
                try {
                    String str = "market://details?id=" + aboutActivity.getPackageName();
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    intent.addFlags(268435456);
                    intent.setPackage("com.android.vending");
                    aboutActivity.startActivity(intent);
                } catch (Exception unused) {
                }
            }
        });
        AppViewModel viewModel = BaseApplication.INSTANCE.getViewModel(AppViewModel.class);
        int i = 0;
        viewModel.getDotList().e(this, new u(i, new t(viewModel, 0)));
        sv8 hasUpdateVersion = viewModel.getHasUpdateVersion();
        if (hasUpdateVersion != null) {
            hasUpdateVersion.e(this, new u(i, new t(this, 1)));
        }
        OkHttpManager companion = OkHttpManager.Companion.getInstance();
        String strCheckUpdateHelp = UriProvider.checkUpdateHelp();
        ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
        defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket());
        Unit unit = Unit.a;
        companion.getRequest(strCheckUpdateHelp, defaultParam, new HttpRequestCallBack<AppAboutUpdateBean>() { // from class: com.wooya.mobile.ui.me.setting.activity.AboutActivity$fetchUpdate$2
            public final void onSuccess(String str, Object obj) {
                String introductionUrl;
                AppAboutUpdateBean appAboutUpdateBean = (AppAboutUpdateBean) obj;
                AboutActivity aboutActivity = this.a;
                if (aboutActivity.isDestroyed() || aboutActivity.isFinishing() || appAboutUpdateBean == null || !appAboutUpdateBean.getDisplay() || (introductionUrl = appAboutUpdateBean.getIntroductionUrl()) == null || introductionUrl.length() <= 0) {
                    return;
                }
                z9 z9Var5 = aboutActivity.c;
                if (z9Var5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(z9Var5.b);
                aboutActivity.d = appAboutUpdateBean.getIntroductionUrl();
            }

            public final void onFailure(int i2, String str) {
            }
        });
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}