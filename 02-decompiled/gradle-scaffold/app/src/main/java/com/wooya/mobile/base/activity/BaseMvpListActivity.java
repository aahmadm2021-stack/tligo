package com.wooya.mobile.base.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.wooya.mobile.room.audio.activity.MusicPlayerListActivity;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import h66;
import java.util.List;

public abstract class BaseMvpListActivity<T extends BaseQuickAdapter, V extends h66, P extends BaseMvpPresenter<V>> extends BaseMvpActivity<V, P> implements BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener, l6b, BaseQuickAdapter.RequestLoadMoreListener {
    public BaseQuickAdapter c;
    public int d = 1;
    public int e = 1;
    public SSPullToRefreshLayout f;
    public AppToolBar g;
    public RecyclerView h;

    public abstract BaseQuickAdapter B1();

    public RecyclerView.LayoutManager G1() {
        return new NoBugLinearLayoutManager(this, 1);
    }

    public void P1() {
        this.f.setRefreshing(true);
        S1();
    }

    public void R1() {
        this.e = this.d;
        m2();
        p2(true);
    }

    public final boolean X0() {
        BaseQuickAdapter baseQuickAdapter = this.c;
        return baseQuickAdapter == null || sxe.E(baseQuickAdapter.getData());
    }

    public final void b1(String str, int i, List list) {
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
                this.f.setRefreshing(false);
                this.c.setNewData(list);
                this.c.disableLoadMoreIfNotFullPage(this.h);
                return;
            }
        }
        if (i2 != i3) {
            if (NetworkUtils.isNetworkStrictlyAvailable(this)) {
                this.c.loadMoreEnd();
                return;
            } else {
                this.e--;
                this.c.loadMoreFail();
                return;
            }
        }
        this.c.setNewData((List) null);
        this.f.setRefreshing(false);
        if (NetworkUtils.isNetworkStrictlyAvailable(this)) {
            showNoData(i, str);
        } else {
            showNetworkErr();
        }
    }

    public final void d1(List list) {
        b1(UiStateKt.toastDefault, 0, list);
    }

    public boolean o1() {
        return !(this instanceof MusicPlayerListActivity);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u1());
        Q1(getIntent());
        this.f = findViewById(R.id.srl_base_refresh);
        this.g = findViewById(R.id.toolbar);
        this.h = findViewById(R.id.rv_base_list);
        M1();
        R0(this.g);
        AppToolBar appToolBar = this.g;
        if (appToolBar != null) {
            appToolBar.setTitle(r2());
        }
        this.e = this.d;
        L0();
        LinearLayoutManager linearLayoutManagerG1 = G1();
        linearLayoutManagerG1.setRecycleChildrenOnDetach(true);
        this.h.setLayoutManager(linearLayoutManagerG1);
        if (this.h.getItemAnimator() != null) {
            this.h.getItemAnimator().setSupportsChangeAnimations(false);
        }
        BaseQuickAdapter baseQuickAdapterB1 = B1();
        this.c = baseQuickAdapterB1;
        baseQuickAdapterB1.setHasStableIds(true);
        this.h.setAdapter(this.c);
        P1();
        s2();
    }

    public void onDestroy() {
        super.onDestroy();
        SSPullToRefreshLayout sSPullToRefreshLayout = this.f;
        if (sSPullToRefreshLayout != null) {
            sSPullToRefreshLayout.setOnRefreshListener((l6b) null);
            this.f.clearAnimation();
            this.f = null;
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
            this.h.setLayoutManager((RecyclerView.LayoutManager) null);
            this.h = null;
        }
        BaseQuickAdapter baseQuickAdapter = this.c;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.getData().clear();
            this.c.setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
            this.c.setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
            this.c = null;
        }
    }

    public void onGetLiveRoomAttentionByUidSuccess(List list) {
        d1(list);
    }

    public final void onLoadMoreRequested() {
        this.e++;
        m2();
        p2(false);
    }

    public void onReloadData() {
        this.f.setRefreshing(true);
        S1();
    }

    public void p2(boolean z) {
        if (z) {
            this.f.setRefreshing(false);
            this.f.setRefreshing(true);
        }
    }

    public String r2() {
        return getString(R.string.app_name);
    }

    public boolean s1() {
        return !(this instanceof MusicPlayerListActivity);
    }

    public void s2() {
        AppToolBar appToolBar = this.g;
        if (appToolBar != null) {
            back(appToolBar);
        }
        L1();
        SSPullToRefreshLayout sSPullToRefreshLayout = this.f;
        if (sSPullToRefreshLayout != null) {
            sSPullToRefreshLayout.setOnRefreshListener(this);
            this.f.setEnabled(s1());
        }
        if (this.c != null) {
            boolean zO1 = o1();
            this.c.setEnableLoadMore(zO1);
            if (zO1) {
                this.c.setOnLoadMoreListener(this, this.h);
            }
        }
    }

    public int u1() {
        return R.layout.activity_layout_base_list;
    }

    public void y(List list) {
        d1(list);
    }

    public void L0() {
    }

    public void L1() {
    }

    public void M1() {
    }

    public void S1() {
    }

    public void m2() {
    }

    public void Q1(Intent intent) {
    }

    public void R0(AppToolBar appToolBar) {
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}