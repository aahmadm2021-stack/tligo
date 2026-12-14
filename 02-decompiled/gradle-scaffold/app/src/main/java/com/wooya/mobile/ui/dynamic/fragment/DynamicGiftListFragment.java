package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.dynamic.DynamicGiftListResponseBean;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.dynamic.adapter.DynamicGiftAdapter;
import com.wooya.mobile.ui.dynamic.fragment.DynamicGiftListFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.b63;
import defpackage.bc5;
import defpackage.d24;
import defpackage.j56;
import defpackage.qc0;
import defpackage.sq2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class DynamicGiftListFragment extends BaseMvpListFragment<DynamicGiftAdapter, j56, DynamicPresenter> implements j56, bg4 {
    public long f;
    public boolean g;
    public final ta7 h = kotlin.a.b(new d24(this, 4));
    public int i = 1;
    public bc5 j;
    public int k;

    public final void R1() {
        this.f = 0L;
        super.R1();
    }

    public final BaseQuickAdapter W6() {
        DynamicGiftAdapter dynamicGiftAdapter = new DynamicGiftAdapter();
        dynamicGiftAdapter.setOnItemClickListener(new b63(this, 10));
        return dynamicGiftAdapter;
    }

    public final void e7(boolean z) {
        super.e7(z);
        if (z) {
            this.f = 0L;
        }
        getMvpPresenter().v(((Number) this.h.getValue()).longValue(), this.f, true, this.i);
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        bc5 bc5VarBind = bc5.bind(layoutInflater.inflate(R.layout.fragment_dynamic_gift_list, viewGroup, false));
        bc5VarBind.getClass();
        this.j = bc5VarBind;
        ConstraintLayout constraintLayout = bc5VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.g) {
            return;
        }
        this.g = true;
        getMvpPresenter().v(((Number) this.h.getValue()).longValue(), this.f, true, this.i);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        AppViewModel.Companion.get().getDynamicGiftUpdate().e(getViewLifecycleOwner(), new qc0(10, new sq2(this, 14)));
        bc5 bc5Var = this.j;
        if (bc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bc5Var.d.setOnClickListener(new View.OnClickListener() { // from class: r54
            public final void onClick(View view2) {
                DynamicGiftListFragment dynamicGiftListFragment = this.a;
                if (dynamicGiftListFragment.i != 1) {
                    dynamicGiftListFragment.f = 0L;
                    bc5 bc5Var2 = dynamicGiftListFragment.j;
                    if (bc5Var2 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    bc5Var2.d.setTextColor(dynamicGiftListFragment.getResources().getColor(R.color.color_007AFF));
                    bc5 bc5Var3 = dynamicGiftListFragment.j;
                    if (bc5Var3 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    bc5Var3.c.setTextColor(dynamicGiftListFragment.getResources().getColor(R.color.color_CCCCCC));
                    dynamicGiftListFragment.i = 1;
                    ((BaseMvpListFragment) dynamicGiftListFragment).a.setRefreshing(true);
                    dynamicGiftListFragment.e7(true);
                }
            }
        });
        bc5 bc5Var2 = this.j;
        if (bc5Var2 != null) {
            bc5Var2.c.setOnClickListener(new View.OnClickListener() { // from class: s54
                public final void onClick(View view2) {
                    DynamicGiftListFragment dynamicGiftListFragment = this.a;
                    if (dynamicGiftListFragment.i != 2) {
                        dynamicGiftListFragment.f = 0L;
                        bc5 bc5Var3 = dynamicGiftListFragment.j;
                        if (bc5Var3 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        bc5Var3.d.setTextColor(dynamicGiftListFragment.getResources().getColor(R.color.color_CCCCCC));
                        bc5 bc5Var4 = dynamicGiftListFragment.j;
                        if (bc5Var4 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        bc5Var4.c.setTextColor(dynamicGiftListFragment.getResources().getColor(R.color.color_007AFF));
                        dynamicGiftListFragment.i = 2;
                        ((BaseMvpListFragment) dynamicGiftListFragment).a.setRefreshing(true);
                        dynamicGiftListFragment.e7(true);
                    }
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.j56
    public final void x1(DynamicGiftListResponseBean dynamicGiftListResponseBean) {
        if (dynamicGiftListResponseBean != null) {
            this.f = dynamicGiftListResponseBean.getLastId();
            bc5 bc5Var = this.j;
            if (bc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            bc5Var.b.setText(getString(R.string.dynamic_gift_size, new Object[]{String.valueOf(dynamicGiftListResponseBean.getTotalCount())}));
            this.k = dynamicGiftListResponseBean.getTotalCount();
        }
        T6(dynamicGiftListResponseBean != null ? dynamicGiftListResponseBean.getList() : null);
    }
}