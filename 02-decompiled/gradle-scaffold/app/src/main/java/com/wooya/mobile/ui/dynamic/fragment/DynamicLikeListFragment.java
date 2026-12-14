package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.dynamic.DynamicLikeListResponseBean;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.dynamic.adapter.DynamicLikeAdapter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.d24;
import defpackage.fc5;
import defpackage.j56;
import defpackage.p64;
import defpackage.qc0;
import defpackage.sq2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class DynamicLikeListFragment extends BaseMvpListFragment<DynamicLikeAdapter, j56, DynamicPresenter> implements j56, bg4 {
    public final ta7 f = kotlin.a.b(new d24(this, 9));
    public boolean g;
    public long h;
    public fc5 i;
    public int j;

    @Override // defpackage.j56
    public final void O0(DynamicLikeListResponseBean dynamicLikeListResponseBean) {
        if (((BaseMvpListFragment) this).e == 1 && dynamicLikeListResponseBean != null) {
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("DynamicLikeListFragment_COUNT", Integer.valueOf(dynamicLikeListResponseBean.getTotalCount()))}), "DynamicLikeListFragment_RESULT");
        }
        if (dynamicLikeListResponseBean != null) {
            fc5 fc5Var = this.i;
            if (fc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            fc5Var.b.setText(getString(R.string.dynamic_like_size, new Object[]{String.valueOf(dynamicLikeListResponseBean.getTotalCount())}));
            this.j = dynamicLikeListResponseBean.getTotalCount();
        }
        List list = dynamicLikeListResponseBean != null ? dynamicLikeListResponseBean.getList() : null;
        if (list == null || list.isEmpty()) {
            T6(new ArrayList());
        } else {
            T6(dynamicLikeListResponseBean != null ? dynamicLikeListResponseBean.getList() : null);
            this.h = dynamicLikeListResponseBean != null ? dynamicLikeListResponseBean.getLastId() : 0L;
        }
    }

    public final BaseQuickAdapter W6() {
        DynamicLikeAdapter dynamicLikeAdapter = new DynamicLikeAdapter();
        dynamicLikeAdapter.setOnItemClickListener(new p64(this));
        dynamicLikeAdapter.setOnItemChildClickListener(new p64(this));
        return dynamicLikeAdapter;
    }

    public final void e7(boolean z) {
        super.e7(z);
        if (z) {
            this.h = 0L;
        }
        f7();
    }

    public final void f7() {
        final DynamicPresenter mvpPresenter = getMvpPresenter();
        long jLongValue = ((Number) this.f.getValue()).longValue();
        long j = this.h;
        g74 g74Var = mvpPresenter.a;
        HttpRequestCallBack<DynamicLikeListResponseBean> httpRequestCallBack = new HttpRequestCallBack<DynamicLikeListResponseBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicLikeUserList$1
            public final void onFailure(int i, String str) {
                j56 j56Var = (j56) mvpPresenter.getMvpView();
                if (j56Var != null) {
                    j56Var.O0(null);
                }
            }

            public final void onSuccess(String str, Object obj) {
                DynamicLikeListResponseBean dynamicLikeListResponseBean = (DynamicLikeListResponseBean) obj;
                j56 j56Var = (j56) mvpPresenter.getMvpView();
                if (j56Var != null) {
                    j56Var.O0(dynamicLikeListResponseBean);
                }
            }
        };
        g74Var.getClass();
        Map defaultParams = g74Var.getDefaultParams();
        defaultParams.put("dynamicId", String.valueOf(jLongValue));
        defaultParams.put("pageSize", "10");
        defaultParams.put("lastId", String.valueOf(j));
        g74Var.postRequest(UriProvider.getDynamicLikeUserList(), defaultParams, httpRequestCallBack);
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        fc5 fc5VarBind = fc5.bind(layoutInflater.inflate(R.layout.fragment_dynamic_like_list, viewGroup, false));
        fc5VarBind.getClass();
        this.i = fc5VarBind;
        ConstraintLayout constraintLayout = fc5VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.g) {
            return;
        }
        this.g = true;
        f7();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        AppViewModel.Companion.get().getDynamicLikeUpdate().e(getViewLifecycleOwner(), new qc0(11, new sq2(this, 16)));
    }
}