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
import com.tongdaxing.xchat_core.rxnet.RxNet;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment;
import defpackage.cq3;
import defpackage.db7;
import defpackage.eb7;
import defpackage.kc9;
import defpackage.lp5;
import defpackage.wr6;
import defpackage.yp2;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public abstract class LazyGameItemFragment<T extends BaseQuickAdapter<RankItemInfo, BaseViewHolder>> extends BaseLazyFragment implements kc9 {
    public eb7 c;
    public BaseQuickAdapter e;
    public final ta7 d = a.a(LazyThreadSafetyMode.NONE, new wr6(4));
    public final lp5 f = new lp5(this, 20);

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final void X6() {
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt("rankGameType") : 0;
        Bundle arguments2 = getArguments();
        this.c = new eb7(i, arguments2 != null ? arguments2.getInt("rankDayType") : 0);
        yp2.b.add(this);
        BaseQuickAdapter baseQuickAdapterY6 = Y6();
        baseQuickAdapterY6.setHasStableIds(true);
        baseQuickAdapterY6.setOnItemClickListener(new cq3(23, baseQuickAdapterY6, this));
        this.e = baseQuickAdapterY6;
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
        recyclerViewZ6.setAdapter(d7());
        a7().setOnRefreshListener(new db7(this.f));
        c7();
    }

    public abstract BaseQuickAdapter Y6();

    public abstract RecyclerView Z6();

    public abstract SSPullToRefreshLayout a7();

    public void b7(RankInfo rankInfo) {
        a7().setRefreshing(false);
    }

    public final void c7() {
        final int i = 1;
        a7().setRefreshing(true);
        ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
        defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket());
        eb7 eb7Var = this.c;
        if (eb7Var == null) {
            Intrinsics.h("_listUIModel");
            throw null;
        }
        defaultParam.put("type", String.valueOf(eb7Var.a));
        eb7 eb7Var2 = this.c;
        if (eb7Var2 == null) {
            Intrinsics.h("_listUIModel");
            throw null;
        }
        defaultParam.put("datetype", String.valueOf(eb7Var2.b));
        defaultParam.put("rankRegion", "-1");
        final int i2 = 0;
        RxUtilsKt.addTo(RxUtilsKt.observeOnMainThread$default(RxUtilsKt.unwrap$default(RxNet.Companion.get().getServerApi().requestRankList(defaultParam), false, 1, (Object) null), new Function1(this) { // from class: cb7
            public final /* synthetic */ LazyGameItemFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i2;
                LazyGameItemFragment lazyGameItemFragment = this.b;
                switch (i3) {
                    case 0:
                        lazyGameItemFragment.b7((RankInfo) obj);
                        break;
                    default:
                        ((Throwable) obj).getClass();
                        lazyGameItemFragment.b7(null);
                        break;
                }
                return Unit.a;
            }
        }, new Function1(this) { // from class: cb7
            public final /* synthetic */ LazyGameItemFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i;
                LazyGameItemFragment lazyGameItemFragment = this.b;
                switch (i3) {
                    case 0:
                        lazyGameItemFragment.b7((RankInfo) obj);
                        break;
                    default:
                        ((Throwable) obj).getClass();
                        lazyGameItemFragment.b7(null);
                        break;
                }
                return Unit.a;
            }
        }, (Function0) null, false, 12, (Object) null), (rd2) this.d.getValue());
    }

    public final BaseQuickAdapter d7() {
        BaseQuickAdapter baseQuickAdapter = this.e;
        if (baseQuickAdapter != null) {
            return baseQuickAdapter;
        }
        Intrinsics.h("_adapter");
        throw null;
    }

    public final void onDestroyView() {
        SSPullToRefreshLayout sSPullToRefreshLayoutA7 = a7();
        sSPullToRefreshLayoutA7.setOnRefreshListener((l6b) null);
        sSPullToRefreshLayoutA7.clearAnimation();
        if (this.e != null) {
            d7().setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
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

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment, cc.taylorzhang.fragmentvisibility.VisibilityFragment
    public final void U6() {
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