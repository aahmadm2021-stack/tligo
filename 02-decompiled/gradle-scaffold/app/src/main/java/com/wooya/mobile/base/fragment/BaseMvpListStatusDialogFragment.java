package com.wooya.mobile.base.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.wooya.mobile.room.avroom.dialog.naming.NamingGiftWallDialog;
import com.wooya.mobile.room.dialog.pk.PkPreparedStartSearchDialog;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.room.youtube.VideoSearchDialog;
import h66;
import java.util.List;
import t3;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartSearchDialog
 */

public abstract class BaseMvpListStatusDialogFragment<T extends BaseQuickAdapter, V extends h66, P extends t3> extends BaseMvpStatusDialogFragment<V, P> implements BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener, l6b, BaseQuickAdapter.RequestLoadMoreListener {
    public SSPullToRefreshLayout a;
    public RecyclerView b;
    public BaseQuickAdapter c;
    public final int d = 1;
    public int e = 1;

    public void R1() {
        this.e = this.d;
        d7();
    }

    public final void S6(String str, int i, List list) {
        hideStatus();
        boolean zF = sxe.F(list);
        int i2 = this.e;
        int i3 = this.d;
        if (zF) {
            if (i2 != i3) {
                this.c.addData(list);
                this.c.loadMoreComplete();
                return;
            } else {
                this.a.setRefreshing(false);
                this.c.setNewData(list);
                this.c.disableLoadMoreIfNotFullPage(this.b);
                return;
            }
        }
        if (i2 == i3) {
            this.c.setNewData((List) null);
            this.a.setRefreshing(false);
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                showNoData(i, str);
                return;
            }
            return;
        }
        if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
            this.c.loadMoreEnd(true);
        } else {
            this.e--;
            this.c.loadMoreFail();
        }
    }

    public final void T6(List list) {
        S6(UiStateKt.toastDefault, 0, list);
    }

    public boolean U6() {
        return !(this instanceof NamingGiftWallDialog);
    }

    public boolean V6() {
        return !(this instanceof PkPreparedStartSearchDialog);
    }

    public abstract BaseQuickAdapter W6();

    public RecyclerView.LayoutManager Y6() {
        return new NoBugLinearLayoutManager(this.mContext);
    }

    public void a5(List list) {
        T6(list);
    }

    public final boolean b7() {
        BaseQuickAdapter baseQuickAdapter = this.c;
        return baseQuickAdapter == null || sxe.E(baseQuickAdapter.getData());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        this.e = this.d;
        this.a = view.findViewById(R.id.srl_base_refresh);
        this.b = view.findViewById(R.id.rv_base_list);
        a7(view);
        this.b.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManagerY6 = Y6();
        linearLayoutManagerY6.setRecycleChildrenOnDetach(true);
        this.b.setLayoutManager(linearLayoutManagerY6);
        if (this.b.getItemAnimator() != null) {
            this.b.getItemAnimator().setSupportsChangeAnimations(false);
        }
        BaseQuickAdapter baseQuickAdapterW6 = W6();
        this.c = baseQuickAdapterW6;
        baseQuickAdapterW6.setHasStableIds(true);
        this.b.setAdapter(this.c);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        SSPullToRefreshLayout sSPullToRefreshLayout = this.a;
        if (sSPullToRefreshLayout != null) {
            sSPullToRefreshLayout.setOnRefreshListener((l6b) null);
            this.a.clearAnimation();
            this.a = null;
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
            this.b.setLayoutManager((RecyclerView.LayoutManager) null);
            this.b = null;
        }
        BaseQuickAdapter baseQuickAdapter = this.c;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.getData().clear();
            this.c.setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
            this.c.setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
            this.c = null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onLoadData() {
        if (this instanceof VideoSearchDialog) {
            showLoading();
        } else {
            this.a.setRefreshing(true);
        }
        X6();
    }

    public final void onLoadMoreRequested() {
        this.e++;
        d7();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onReloadData() {
        this.e = this.d;
        if (this instanceof VideoSearchDialog) {
            showLoading();
        } else {
            this.a.setRefreshing(true);
        }
        c7();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public int setContentLayout() {
        return R.layout.layout_base_list;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setOnClickListener() {
        Z6();
        SSPullToRefreshLayout sSPullToRefreshLayout = this.a;
        if (sSPullToRefreshLayout != null) {
            sSPullToRefreshLayout.setOnRefreshListener(this);
            this.a.setEnabled(V6());
        }
        if (this.c != null) {
            boolean zU6 = U6();
            this.c.setEnableLoadMore(zU6);
            if (zU6) {
                this.c.setOnLoadMoreListener(this, this.b);
            }
        }
    }

    public void X6() {
    }

    public void Z6() {
    }

    public void c7() {
    }

    public void d7() {
    }

    public void a7(View view) {
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}