package com.wooya.mobile.ui.dynamic.fragment;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.dynamic.DynamicGiftListResponseBean;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.dynamic.adapter.DynamicVideoGiftAdapter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.b63;
import defpackage.d24;
import defpackage.j56;
import kotlin.Metadata;
import kotlin.Pair;

@ev2(DynamicPresenter.class)
public final class DynamicGiftVideoListFragment extends BaseMvpListFragment<DynamicVideoGiftAdapter, j56, DynamicPresenter> implements j56, bg4 {
    public long f;
    public boolean g;
    public final ta7 h = kotlin.a.b(new d24(this, 5));

    public final void R1() {
        this.f = 0L;
        super.R1();
    }

    public final boolean V6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        DynamicVideoGiftAdapter dynamicVideoGiftAdapter = new DynamicVideoGiftAdapter();
        dynamicVideoGiftAdapter.setOnItemClickListener(new b63(this, 11));
        return dynamicVideoGiftAdapter;
    }

    public final void e7(boolean z) {
        super.e7(z);
        if (z) {
            this.f = 0L;
        }
        f7();
    }

    public final void f7() {
        DynamicPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        mvpPresenter.v(((Number) this.h.getValue()).longValue(), this.f, true, 1);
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
    }

    @Override // defpackage.j56
    public final void x1(DynamicGiftListResponseBean dynamicGiftListResponseBean) {
        if (dynamicGiftListResponseBean != null) {
            this.f = dynamicGiftListResponseBean.getLastId();
        }
        if (((BaseMvpListFragment) this).e == 1 && dynamicGiftListResponseBean != null) {
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("DynamicGiftVideoListFragment_COUNT", Integer.valueOf(dynamicGiftListResponseBean.getTotalCount()))}), "DynamicGiftVideoListFragment_RESULT");
        }
        T6(dynamicGiftListResponseBean != null ? dynamicGiftListResponseBean.getList() : null);
    }
}