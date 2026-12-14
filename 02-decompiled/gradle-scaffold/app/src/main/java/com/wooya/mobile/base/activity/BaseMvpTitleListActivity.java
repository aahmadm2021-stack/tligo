package com.wooya.mobile.base.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import h66;

public abstract class BaseMvpTitleListActivity<T extends BaseQuickAdapter, V extends h66, P extends BaseMvpPresenter<V>> extends BaseMvpActivity<V, P> implements BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener, l6b, BaseQuickAdapter.RequestLoadMoreListener {
    public BaseQuickAdapter c;
    public SSPullToRefreshLayout d;
    public AppToolBar e;
    public RecyclerView f;

    public abstract BaseQuickAdapter L0();

    public final void R1() {
        this.d.setRefreshing(false);
        this.d.setRefreshing(true);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_layout_base_list);
        getIntent();
        this.d = findViewById(R.id.srl_base_refresh);
        this.e = findViewById(R.id.toolbar);
        this.f = findViewById(R.id.rv_base_list);
        AppToolBar appToolBar = this.e;
        if (appToolBar != null) {
            appToolBar.setTitle(getString(R.string.app_name));
        }
        NoBugLinearLayoutManager noBugLinearLayoutManager = new NoBugLinearLayoutManager(this, 1);
        noBugLinearLayoutManager.setRecycleChildrenOnDetach(true);
        this.f.setLayoutManager(noBugLinearLayoutManager);
        if (this.f.getItemAnimator() != null) {
            this.f.getItemAnimator().setSupportsChangeAnimations(false);
        }
        BaseQuickAdapter baseQuickAdapterL0 = L0();
        this.c = baseQuickAdapterL0;
        baseQuickAdapterL0.setHasStableIds(true);
        this.f.setAdapter(this.c);
        this.d.setRefreshing(true);
        AppToolBar appToolBar2 = this.e;
        if (appToolBar2 != null) {
            back(appToolBar2);
        }
        SSPullToRefreshLayout sSPullToRefreshLayout = this.d;
        if (sSPullToRefreshLayout != null) {
            sSPullToRefreshLayout.setOnRefreshListener(this);
            this.d.setEnabled(true);
        }
        BaseQuickAdapter baseQuickAdapter = this.c;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setEnableLoadMore(true);
            this.c.setOnLoadMoreListener(this, this.f);
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        SSPullToRefreshLayout sSPullToRefreshLayout = this.d;
        if (sSPullToRefreshLayout != null) {
            sSPullToRefreshLayout.setOnRefreshListener((l6b) null);
            this.d.clearAnimation();
            this.d = null;
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
            this.f.setLayoutManager((RecyclerView.LayoutManager) null);
            this.f = null;
        }
        BaseQuickAdapter baseQuickAdapter = this.c;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.getData().clear();
            this.c.setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
            this.c.setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
            this.c = null;
        }
    }

    public final void onReloadData() {
        this.d.setRefreshing(true);
    }

    public final void onLoadMoreRequested() {
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}