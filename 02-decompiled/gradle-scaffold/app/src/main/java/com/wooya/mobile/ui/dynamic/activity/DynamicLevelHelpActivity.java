package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.dynamic.DynamicLevelInfoBean;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicLevelHelpActivity;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.ab;
import defpackage.bl;
import defpackage.j56;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class DynamicLevelHelpActivity extends BaseMvpActivity<j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int e = 0;
    public ab c;
    public hm9 d;

    @Override // defpackage.j56
    public final void N5(DynamicLevelInfoBean dynamicLevelInfoBean) {
        hm9 hm9Var = this.d;
        if (hm9Var != null) {
            hm9Var.setValue(dynamicLevelInfoBean);
        } else {
            Intrinsics.h("dataState");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ab abVarInflate = ab.inflate(getLayoutInflater());
        abVarInflate.getClass();
        this.c = abVarInflate;
        setContentView(abVarInflate.getRoot());
        this.d = qi2.E(new DynamicLevelInfoBean());
        ab abVar = this.c;
        if (abVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar.b.setBackgroundColor(-1);
        ab abVar2 = this.c;
        if (abVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar2.b.setTitle(R.string.dynamic_level);
        ab abVar3 = this.c;
        if (abVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar3.b.setOnBackBtnListener(new View.OnClickListener() { // from class: o64
            public final void onClick(View view) {
                int i = DynamicLevelHelpActivity.e;
                this.a.finish();
            }
        });
        ab abVar4 = this.c;
        if (abVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar4.getRoot().setBackgroundColor(-1);
        final DynamicPresenter mvpPresenter = getMvpPresenter();
        g74 g74Var = mvpPresenter.a;
        HttpRequestCallBack<DynamicLevelInfoBean> httpRequestCallBack = new HttpRequestCallBack<DynamicLevelInfoBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicLevelInfo$1
            public final void onSuccess(String str, Object obj) {
                j56 j56Var;
                DynamicLevelInfoBean dynamicLevelInfoBean = (DynamicLevelInfoBean) obj;
                if (dynamicLevelInfoBean == null || (j56Var = (j56) mvpPresenter.getMvpView()) == null) {
                    return;
                }
                j56Var.N5(dynamicLevelInfoBean);
            }

            public final void onFailure(int i, String str) {
            }
        };
        g74Var.getClass();
        g74Var.getRequest(UriProvider.dynamicLevelInfo(), g74Var.getDefaultParams(), httpRequestCallBack);
        ab abVar5 = this.c;
        if (abVar5 != null) {
            abVar5.a.setContent(new androidx.compose.runtime.internal.a(-474936999, true, new bl(this, 3)));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}