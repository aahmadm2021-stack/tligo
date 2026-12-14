package com.wooya.mobile.ui.home.fragment.rank.base;

import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.RxUtilsKt;
import com.tongdaxing.xchat_core.rank.RankInfo;
import com.tongdaxing.xchat_core.rank.RankItemInfo;
import com.tongdaxing.xchat_core.rank.RankRegionInfo;
import com.tongdaxing.xchat_core.rxnet.RxNet;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.home.activity.RankListActivity;
import com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import defpackage.bf7;
import defpackage.cq3;
import defpackage.db7;
import defpackage.kc9;
import defpackage.lp5;
import defpackage.wr6;
import defpackage.yp2;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public abstract class LazyRankItemFragment<T extends BaseQuickAdapter<RankItemInfo, BaseViewHolder>> extends BaseLazyFragment implements kc9 {
    public bf7 c;
    public RankRegionInfo e;
    public boolean f;
    public BaseQuickAdapter g;
    public final ta7 d = a.a(LazyThreadSafetyMode.NONE, new wr6(6));
    public final lp5 h = new lp5(this, 22);

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment, cc.taylorzhang.fragmentvisibility.VisibilityFragment
    public final void U6() {
        if (this.f) {
            this.f = false;
            e7();
        }
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final void X6() {
        yp2.b.add(this);
        BaseQuickAdapter baseQuickAdapterY6 = Y6();
        baseQuickAdapterY6.setHasStableIds(true);
        baseQuickAdapterY6.setOnItemClickListener(new cq3(24, baseQuickAdapterY6, this));
        this.g = baseQuickAdapterY6;
        RecyclerView recyclerViewZ6 = Z6();
        recyclerViewZ6.setHasFixedSize(true);
        DefaultItemAnimator itemAnimator = recyclerViewZ6.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        NoBugLinearLayoutManager noBugLinearLayoutManager = new NoBugLinearLayoutManager(contextRequireContext, 1);
        noBugLinearLayoutManager.setRecycleChildrenOnDetach(true);
        recyclerViewZ6.setLayoutManager(noBugLinearLayoutManager);
        recyclerViewZ6.setAdapter(f7());
        a7().setOnRefreshListener(new db7(this.h, (byte) 0));
        this.f = false;
        e7();
    }

    public abstract BaseQuickAdapter Y6();

    public abstract RecyclerView Z6();

    public abstract SSPullToRefreshLayout a7();

    public abstract void b7(List list);

    public abstract void c7(List list, long j, long j2);

    public final void d7(RankInfo rankInfo) {
        a7().setRefreshing(false);
        if (rankInfo == null) {
            c7(null, 0L, 0L);
            b7(null);
            return;
        }
        List<RankItemInfo> rankVoList = rankInfo.getRankVoList();
        if (rankVoList == null || rankVoList.isEmpty()) {
            c7(null, rankInfo.getCountdown(), rankInfo.getNow());
            b7(null);
        } else if (rankVoList.size() <= 3) {
            c7(rankVoList, rankInfo.getCountdown(), rankInfo.getNow());
            b7(null);
        } else {
            List listK0 = CollectionsKt.k0(3, rankVoList);
            List listL0 = CollectionsKt.l0(rankVoList.size() - 3, rankVoList);
            c7(listK0, rankInfo.getCountdown(), rankInfo.getNow());
            b7(listL0);
        }
    }

    public final void e7() {
        final int i = 1;
        a7().setRefreshing(true);
        ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
        defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket());
        defaultParam.put("type", String.valueOf(g7().a));
        defaultParam.put("datetype", String.valueOf(g7().b));
        RankRegionInfo rankRegionInfo = this.e;
        defaultParam.put("rankRegion", String.valueOf(rankRegionInfo != null ? rankRegionInfo.getRankRegion() : -1));
        final int i2 = 0;
        RxUtilsKt.addTo(RxUtilsKt.observeOnMainThread$default(RxUtilsKt.unwrap$default(RxNet.Companion.get().getServerApi().requestRankList(defaultParam), false, 1, (Object) null), new Function1(this) { // from class: af7
            public final /* synthetic */ LazyRankItemFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i2;
                LazyRankItemFragment lazyRankItemFragment = this.b;
                switch (i3) {
                    case 0:
                        lazyRankItemFragment.d7((RankInfo) obj);
                        break;
                    default:
                        ((Throwable) obj).getClass();
                        lazyRankItemFragment.d7(null);
                        break;
                }
                return Unit.a;
            }
        }, new Function1(this) { // from class: af7
            public final /* synthetic */ LazyRankItemFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i;
                LazyRankItemFragment lazyRankItemFragment = this.b;
                switch (i3) {
                    case 0:
                        lazyRankItemFragment.d7((RankInfo) obj);
                        break;
                    default:
                        ((Throwable) obj).getClass();
                        lazyRankItemFragment.d7(null);
                        break;
                }
                return Unit.a;
            }
        }, (Function0) null, false, 12, (Object) null), (rd2) this.d.getValue());
    }

    public final BaseQuickAdapter f7() {
        BaseQuickAdapter baseQuickAdapter = this.g;
        if (baseQuickAdapter != null) {
            return baseQuickAdapter;
        }
        Intrinsics.h("_adapter");
        throw null;
    }

    public final bf7 g7() {
        bf7 bf7Var = this.c;
        if (bf7Var != null) {
            return bf7Var;
        }
        Intrinsics.h("_listUIModel");
        throw null;
    }

    public final void h7(RankRegionInfo rankRegionInfo, int i, int i2) {
        this.e = rankRegionInfo;
        if (g7().a == i && g7().b == i2) {
            e7();
        } else {
            this.f = true;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt("BUNDLE_RANK_TYPE") : 4;
        Bundle arguments2 = getArguments();
        this.c = new bf7(i, arguments2 != null ? arguments2.getInt("BUNDLE_DAY_TYPE") : 7);
        if (getActivity() instanceof RankListActivity) {
            RankListActivity activity = getActivity();
            activity.getClass();
            this.e = activity.g;
        }
    }

    public final void onDestroyView() {
        SSPullToRefreshLayout sSPullToRefreshLayoutA7 = a7();
        sSPullToRefreshLayoutA7.setOnRefreshListener((l6b) null);
        sSPullToRefreshLayoutA7.clearAnimation();
        if (this.g != null) {
            f7().setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
        }
        RecyclerView recyclerViewZ6 = Z6();
        recyclerViewZ6.setAdapter((RecyclerView.Adapter) null);
        recyclerViewZ6.setLayoutManager((RecyclerView.LayoutManager) null);
        yp2.b.remove(this);
        rd2 rd2Var = (rd2) this.d.getValue();
        rd2 rd2Var2 = rd2Var.b ? null : rd2Var;
        if (rd2Var2 != null) {
            rd2Var2.d();
        }
        super.onDestroyView();
    }

    @Override // defpackage.kc9
    public final void onCancel() {
    }

    @Override // defpackage.kc9
    public final void v() {
    }

    @Override // defpackage.kc9
    public void r2(long j) {
    }
}