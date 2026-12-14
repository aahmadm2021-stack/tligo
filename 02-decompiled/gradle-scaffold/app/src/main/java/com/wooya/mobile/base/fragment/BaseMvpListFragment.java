package com.wooya.mobile.base.fragment;

import com.wooya.mobile.R;

import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.wooya.mobile.room.blindbox.BlindBoxRankListFragment;
import com.wooya.mobile.room.egg.fragment.MyPlantRewordFragment;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.rank.fragment.VideoRankListItemFragment;
import defpackage.h66;
import defpackage.l6b;
import defpackage.sxe;
import defpackage.t3;
import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class BaseMvpListFragment<T extends BaseQuickAdapter, V extends h66, P extends t3> extends BaseMvpFragment<V, P> implements l6b, BaseQuickAdapter.RequestLoadMoreListener {
    public SSPullToRefreshLayout a;
    public RecyclerView b;
    public BaseQuickAdapter c;
    public final int d = 1;
    public int e = 1;

    public void N3(List list) throws IllegalStateException {
        T6(list);
    }

    @Override // defpackage.l6b
    public void R1() {
        if (isAdded()) {
            this.e = this.d;
            this.b.stopNestedScroll();
            this.b.stopScroll();
            d7();
            e7(true);
        }
    }

    public final void S6(String str, int i, List list) throws IllegalStateException {
        hideStatus();
        boolean zF = sxe.F(list);
        int i2 = this.e;
        int i3 = this.d;
        if (zF) {
            SSPullToRefreshLayout sSPullToRefreshLayout = this.a;
            if (i2 != i3) {
                sSPullToRefreshLayout.setRefreshing(false);
                this.c.addData((Collection) list);
                this.c.loadMoreComplete();
                return;
            } else {
                sSPullToRefreshLayout.setRefreshing(false);
                this.c.setNewData(list);
                this.c.disableLoadMoreIfNotFullPage(this.b);
                this.b.setVisibility(0);
                this.b.requestLayout();
                this.b.scrollTo(0, 0);
                return;
            }
        }
        if (i2 != i3) {
            this.a.setRefreshing(false);
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                this.c.loadMoreEnd(true);
                return;
            } else {
                this.e--;
                this.c.loadMoreFail();
                return;
            }
        }
        this.c.setNewData(new ArrayList());
        this.a.setRefreshing(false);
        this.b.smoothScrollToPosition(0);
        if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
            showNoData(i, str);
        } else {
            showNetworkErr();
        }
    }

    public final void T6(List list) throws IllegalStateException {
        S6("", 0, list);
    }

    public boolean U6() {
        return !(this instanceof BlindBoxRankListFragment);
    }

    public boolean V6() {
        return !(this instanceof MyPlantRewordFragment);
    }

    public abstract BaseQuickAdapter W6();

    public RecyclerView.LayoutManager Z6() {
        return new NoBugLinearLayoutManager(this.mContext);
    }

    public final boolean b7() {
        BaseQuickAdapter baseQuickAdapter = this.c;
        return baseQuickAdapter == null || sxe.E(baseQuickAdapter.getData());
    }

    public void e7(boolean z) {
        if (z) {
            this.a.setRefreshing(false);
            this.a.setRefreshing(true);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.layout_base_list;
    }

    @Override // com.tongdaxing.xchat_core.callback.IActivityBase
    public final void initiate() {
        this.a.setRefreshing(true);
        Y6();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment, androidx.fragment.app.Fragment
    public void onDestroyView() throws IllegalStateException, CompositeException, RuntimeException, IllegalArgumentException {
        SSPullToRefreshLayout sSPullToRefreshLayout = this.a;
        if (sSPullToRefreshLayout != null) {
            sSPullToRefreshLayout.setOnRefreshListener(null);
            this.a.clearAnimation();
            this.a = null;
        }
        BaseQuickAdapter baseQuickAdapter = this.c;
        if (baseQuickAdapter != null) {
            try {
                baseQuickAdapter.getData().clear();
            } catch (Exception unused) {
            }
            this.c.setOnItemClickListener(null);
            this.c.setOnItemChildClickListener(null);
            this.c = null;
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
            this.b.setLayoutManager(null);
            this.b.setRecyclerListener(null);
            this.b.clearOnScrollListeners();
            this.b = null;
        }
        super.onDestroyView();
    }

    @Override // com.tongdaxing.xchat_core.callback.IActivityBase
    public final void onFindViews() throws IllegalStateException, RuntimeException, IllegalArgumentException {
        this.e = this.d;
        this.a = ((BaseMvpFragment) this).mView.findViewById(R.id.srl_base_refresh);
        this.b = ((BaseMvpFragment) this).mView.findViewById(R.id.rv_base_list);
        a7();
        this.b.setHasFixedSize(true);
        RecyclerView.LayoutManager layoutManagerZ6 = Z6();
        ((LinearLayoutManager) layoutManagerZ6).setRecycleChildrenOnDetach(true);
        this.b.setLayoutManager(layoutManagerZ6);
        if (this.b.getItemAnimator() != null) {
            ((DefaultItemAnimator) this.b.getItemAnimator()).setSupportsChangeAnimations(false);
        }
        BaseQuickAdapter baseQuickAdapterW6 = W6();
        this.c = baseQuickAdapterW6;
        baseQuickAdapterW6.setHasStableIds(true ^ (this instanceof VideoRankListItemFragment));
        try {
            this.c.bindToRecyclerView(this.b);
        } catch (Exception unused) {
        }
        R6();
    }

    public void onGetBlacklistResult(List list) throws IllegalStateException {
        T6(list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.RequestLoadMoreListener
    public final void onLoadMoreRequested() {
        this.e++;
        d7();
        e7(false);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment
    public final void onReloadData() {
        this.e = this.d;
        this.a.setRefreshing(true);
        c7();
    }

    @Override // com.tongdaxing.xchat_core.callback.IActivityBase
    public final void onSetListener() {
        X6();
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

    public void showRuleList(List list) throws IllegalStateException {
        T6(list);
    }

    public void R6() {
    }

    public void X6() {
    }

    public void Y6() {
    }

    public void a7() {
    }

    public void c7() {
    }

    public void d7() {
    }
}