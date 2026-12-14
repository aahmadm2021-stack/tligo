package com.wooya.mobile.ui.home.fragment.discover;

import com.wooya.mobile.R;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.home.BannerInfo;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.home.fragment.discover.adapter.DiscoverActivityBannerAdapter;
import com.wooya.mobile.ui.home.fragment.discover.presenter.DiscoverMainPresenter;
import com.wooya.mobile.ui.home.fragment.discover.presenter.DiscoverMainPresenter$getActivityBannerList$1;
import defpackage.bq3;
import defpackage.d56;
import defpackage.hb;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

@ev2(DiscoverMainPresenter.class)
public final class DiscoverActivityListFragment extends BaseMvpListFragment<DiscoverActivityBannerAdapter, d56, DiscoverMainPresenter> implements d56 {
    public boolean f;

    public final void R6() {
        ((BaseMvpListFragment) this).b.addItemDecoration(new bq3(getResources().getDimensionPixelOffset(R.dimen.dp_8)));
    }

    public final boolean U6() {
        return false;
    }

    public final boolean V6() {
        return true;
    }

    public final BaseQuickAdapter W6() {
        DiscoverActivityBannerAdapter discoverActivityBannerAdapter = new DiscoverActivityBannerAdapter();
        discoverActivityBannerAdapter.setOnItemClickListener(new hb(29, discoverActivityBannerAdapter, this));
        return discoverActivityBannerAdapter;
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugLinearLayoutManager(context, 1);
    }

    public final void c7() {
        DiscoverMainPresenter mvpPresenter = getMvpPresenter();
        g74 g74Var = mvpPresenter.a;
        DiscoverMainPresenter$getActivityBannerList$1 discoverMainPresenter$getActivityBannerList$1 = new DiscoverMainPresenter$getActivityBannerList$1(mvpPresenter);
        Map defaultParams = g74Var.getDefaultParams();
        defaultParams.put("type", "13");
        g74Var.getRequest(UriProvider.bannerList(), defaultParams, discoverMainPresenter$getActivityBannerList$1);
    }

    public final void e7(boolean z) {
        if (z) {
            DiscoverMainPresenter mvpPresenter = getMvpPresenter();
            g74 g74Var = mvpPresenter.a;
            DiscoverMainPresenter$getActivityBannerList$1 discoverMainPresenter$getActivityBannerList$1 = new DiscoverMainPresenter$getActivityBannerList$1(mvpPresenter);
            Map defaultParams = g74Var.getDefaultParams();
            defaultParams.put("type", "13");
            g74Var.getRequest(UriProvider.bannerList(), defaultParams, discoverMainPresenter$getActivityBannerList$1);
            return;
        }
        DiscoverMainPresenter mvpPresenter2 = getMvpPresenter();
        g74 g74Var2 = mvpPresenter2.a;
        DiscoverMainPresenter$getActivityBannerList$1 discoverMainPresenter$getActivityBannerList$2 = new DiscoverMainPresenter$getActivityBannerList$1(mvpPresenter2);
        Map defaultParams2 = g74Var2.getDefaultParams();
        defaultParams2.put("type", "13");
        g74Var2.getRequest(UriProvider.bannerList(), defaultParams2, discoverMainPresenter$getActivityBannerList$2);
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_dyanmic_activity_list;
    }

    public final void onDestroyView() {
        this.f = false;
        super.onDestroyView();
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.f) {
            return;
        }
        this.f = true;
        onReloadData();
    }

    @Override // defpackage.d56
    public final void z0(List list) {
        S6(getString(R.string.activty_list_empty), R.mipmap.ic_list_data_empty, list);
        if (list != null) {
            int i = 0;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((BannerInfo) it.next()).isRedRemind() && (i = i + 1) < 0) {
                        y42.m();
                        throw null;
                    }
                }
            }
            AppViewModel.Companion.get().updateDiscoverActivityDot(i);
        }
    }

    public final void Y6() {
    }
}