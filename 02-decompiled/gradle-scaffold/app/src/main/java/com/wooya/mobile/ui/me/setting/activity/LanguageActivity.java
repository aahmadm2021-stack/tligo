package com.wooya.mobile.ui.me.setting.activity;

import com.wooya.mobile.R;

import android.content.SharedPreferences;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.setting.ILanguageClient;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.setting.adapter.LanguageAdapter;
import defpackage.fxd;
import defpackage.gs7;
import defpackage.wr6;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;

@ev2(MinePresenter.class)
public final class LanguageActivity extends BaseMvpListActivity<LanguageAdapter, c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int j = 0;
    public final ta7 i = kotlin.a.a(LazyThreadSafetyMode.NONE, new wr6(3));

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new LanguageAdapter();
    }

    public final void I(String str) {
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("internal_share_data", 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("userLanguage", str);
        if (fub.a != null) {
            editorEdit.apply();
        } else {
            editorEdit.commit();
        }
        com.juxiao.androidx.international.utils.a.f(this, com.juxiao.androidx.international.utils.a.b(str));
        fo2.d(ILanguageClient.class, "languageModify", new Object[0]);
        BasicConfig.INSTANCE.skipComponentInitState(true);
        v2();
        this.c.notifyItemRangeChanged(0, ((List) this.i.getValue()).size());
        DemoCache.resetSplashImageCount();
        DemoCache.cleanNextSplash();
        AppGlobalVariable.INSTANCE.cleanHomeData();
        this.h.postDelayed(new bm4(this, 17), 200L);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        this.c.setOnItemClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        v2();
        this.c.setNewData((List) this.i.getValue());
        this.c.disableLoadMoreIfNotFullPage(this.h);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        g37 g37Var;
        if (X0()) {
            return;
        }
        List data = this.c.getData();
        if (i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (g37Var = (g37) data.get(i)) == null) {
            return;
        }
        g37 g37Var2 = StringUtils.isNotEmpty(g37Var.getLanguageCode()) ? g37Var : null;
        if (g37Var2 != null) {
            final String languageCode = g37Var2.getLanguageCode();
            languageCode.getClass();
            getDialogManager().p();
            final MinePresenter mvpPresenter = getMvpPresenter();
            mvpPresenter.getClass();
            fxd fxdVar = mvpPresenter.a;
            HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$updateCurrentLanguage$1
                public final void onFailure(int i2, String str) {
                    MinePresenter minePresenter = mvpPresenter;
                    if (minePresenter.getMvpView() != null) {
                        c66 mvpView = minePresenter.getMvpView();
                        mvpView.getClass();
                        gs7.c(mvpView, minePresenter).toast(str);
                    }
                }

                public final void onSuccess(String str, Object obj) {
                    MinePresenter minePresenter = mvpPresenter;
                    if (minePresenter.getMvpView() != null) {
                        c66 mvpView = minePresenter.getMvpView();
                        mvpView.getClass();
                        gs7.c(mvpView, minePresenter).I(languageCode);
                    }
                }
            };
            Map defaultParams = fxdVar.getDefaultParams();
            defaultParams.put("updateLanguage", languageCode);
            fxdVar.postRequest(UriProvider.updateCurrentLanguage(), defaultParams, httpRequestCallBack);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.menu_language);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean s1() {
        return false;
    }

    public final void v2() {
        String strN = n0f.n(this);
        if (StringUtils.isEmpty(strN)) {
            strN = com.juxiao.androidx.international.utils.a.d();
        }
        for (g37 g37Var : (List) this.i.getValue()) {
            g37Var.setSelect(Objects.equals(g37Var.getLanguageCode(), strN));
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}