package com.wooya.mobile.ui.home.fragment.rank.rank;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.common.widget.BottomBarView;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.rank.RankItemInfo;
import com.tongdaxing.xchat_core.view.DynamicView;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.ui.home.adpater.RankListItemAdapter;
import com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import com.wooya.mobile.ui.home.widget.RankListWealthTopInfoView;
import com.wooya.mobile.ui.home.widget.RankListWealthView;
import com.wooya.mobile.ui.widget.view.BlingImageView;
import com.wooya.mobile.ui.widget.view.CircleImageView;
import defpackage.se5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class WealthLazyItemFragment extends LazyRankItemFragment<RankListItemAdapter> {
    public se5 i;

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final View W6(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = se5.f;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        se5 se5Var = (se5) hbe.inflateInternal(layoutInflater, R.layout.fragment_rank_contribute_list_item_wealth, viewGroup, false, (Object) null);
        se5Var.getClass();
        this.i = se5Var;
        View root = se5Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final BaseQuickAdapter Y6() {
        return new RankListItemAdapter(g7().a);
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final RecyclerView Z6() {
        se5 se5Var = this.i;
        if (se5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = se5Var.d;
        recyclerView.getClass();
        return recyclerView;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final SSPullToRefreshLayout a7() {
        se5 se5Var = this.i;
        if (se5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SSPullToRefreshLayout sSPullToRefreshLayout = se5Var.e;
        sSPullToRefreshLayout.getClass();
        return sSPullToRefreshLayout;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final void b7(List list) {
        ((RankListItemAdapter) f7()).removeAllFooterView();
        ((RankListItemAdapter) f7()).setNewData(list);
        RankListItemAdapter rankListItemAdapter = (RankListItemAdapter) f7();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        rankListItemAdapter.addFooterView(new BottomBarView(contextRequireContext, (AttributeSet) null, 6));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x022a  */
    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final void c7(List list, long j, long j2) {
        se5 se5Var = this.i;
        if (se5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RankListWealthView rankListWealthView = se5Var.c;
        int i = g7().a;
        t97 t97Var = rankListWealthView.a;
        if (i == 1) {
            BlingImageView blingImageView = t97Var.k;
            CircleImageView circleImageView = t97Var.n;
            CircleImageView circleImageView2 = t97Var.l;
            CircleImageView circleImageView3 = t97Var.j;
            BlingImageView blingImageView2 = t97Var.o;
            BlingImageView blingImageView3 = t97Var.m;
            blingImageView.setResourceOnlineId(R.string.ic_rank_top_charm_01);
            blingImageView3.setResourceOnlineId(R.string.ic_rank_top_charm_02);
            blingImageView2.setResourceOnlineId(R.string.ic_rank_top_charm_03);
            ViewGroup.LayoutParams layoutParams = blingImageView3.getLayoutParams();
            layoutParams.width = n10.I(rankListWealthView.getContext(), 146.0f);
            layoutParams.height = n10.I(rankListWealthView.getContext(), 126.0f);
            blingImageView3.setLayoutParams(layoutParams);
            ViewGroup.MarginLayoutParams layoutParams2 = blingImageView2.getLayoutParams();
            layoutParams2.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2;
            marginLayoutParams.width = n10.I(rankListWealthView.getContext(), 146.0f);
            marginLayoutParams.height = n10.I(rankListWealthView.getContext(), 126.0f);
            marginLayoutParams.setMarginStart(n10.I(rankListWealthView.getContext(), 72.0f));
            blingImageView2.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams layoutParams3 = circleImageView3.getLayoutParams();
            layoutParams3.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3;
            marginLayoutParams2.topMargin = n10.I(rankListWealthView.getContext(), 38.0f);
            circleImageView3.setLayoutParams(marginLayoutParams2);
            ViewGroup.MarginLayoutParams layoutParams4 = circleImageView2.getLayoutParams();
            layoutParams4.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams4;
            marginLayoutParams3.topMargin = n10.I(rankListWealthView.getContext(), 31.0f);
            circleImageView2.setLayoutParams(marginLayoutParams3);
            ViewGroup.MarginLayoutParams layoutParams5 = circleImageView.getLayoutParams();
            layoutParams5.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams5;
            marginLayoutParams4.topMargin = n10.I(rankListWealthView.getContext(), 31.0f);
            circleImageView.setLayoutParams(marginLayoutParams4);
        }
        if (list == null) {
            CommonViewExtKt.setGone(t97Var.d);
            CommonViewExtKt.setGone(t97Var.e);
            CommonViewExtKt.setGone(t97Var.f);
            CommonViewExtKt.setGone(t97Var.g);
            CommonViewExtKt.setGone(t97Var.h);
            CommonViewExtKt.setGone(t97Var.i);
        } else {
            List list2 = list.isEmpty() ? null : list;
            if (list2 != null) {
                int size = list2.size();
                if (size == 1) {
                    CommonViewExtKt.setVisible(t97Var.d);
                    CommonViewExtKt.setInvisible(t97Var.e);
                    CommonViewExtKt.setInvisible(t97Var.f);
                    CommonViewExtKt.setGone(t97Var.h);
                    CommonViewExtKt.setGone(t97Var.i);
                    RankItemInfo rankItemInfo = (RankItemInfo) list2.get(0);
                    CircleImageView circleImageView4 = t97Var.j;
                    circleImageView4.getClass();
                    DynamicView dynamicView = t97Var.a;
                    dynamicView.getClass();
                    RankListWealthTopInfoView rankListWealthTopInfoView = t97Var.w;
                    rankListWealthTopInfoView.getClass();
                    SVGAImageView sVGAImageView = t97Var.s;
                    sVGAImageView.getClass();
                    SVGAImageView sVGAImageView2 = t97Var.p;
                    sVGAImageView2.getClass();
                    BlingImageView blingImageView4 = t97Var.k;
                    blingImageView4.getClass();
                    AppCompatImageView appCompatImageView = t97Var.g;
                    appCompatImageView.getClass();
                    rankListWealthView.I(true, rankItemInfo, i, circleImageView4, dynamicView, rankListWealthTopInfoView, sVGAImageView, sVGAImageView2, blingImageView4, appCompatImageView);
                } else if (size != 2) {
                    CommonViewExtKt.setVisible(t97Var.d);
                    CommonViewExtKt.setVisible(t97Var.e);
                    CommonViewExtKt.setVisible(t97Var.f);
                    RankItemInfo rankItemInfo2 = (RankItemInfo) list2.get(0);
                    CircleImageView circleImageView5 = t97Var.j;
                    circleImageView5.getClass();
                    DynamicView dynamicView2 = t97Var.a;
                    dynamicView2.getClass();
                    RankListWealthTopInfoView rankListWealthTopInfoView2 = t97Var.w;
                    rankListWealthTopInfoView2.getClass();
                    SVGAImageView sVGAImageView3 = t97Var.s;
                    sVGAImageView3.getClass();
                    SVGAImageView sVGAImageView4 = t97Var.p;
                    sVGAImageView4.getClass();
                    BlingImageView blingImageView5 = t97Var.k;
                    blingImageView5.getClass();
                    AppCompatImageView appCompatImageView2 = t97Var.g;
                    appCompatImageView2.getClass();
                    rankListWealthView.I(true, rankItemInfo2, i, circleImageView5, dynamicView2, rankListWealthTopInfoView2, sVGAImageView3, sVGAImageView4, blingImageView5, appCompatImageView2);
                    RankItemInfo rankItemInfo3 = (RankItemInfo) list2.get(1);
                    CircleImageView circleImageView6 = t97Var.l;
                    circleImageView6.getClass();
                    DynamicView dynamicView3 = t97Var.b;
                    dynamicView3.getClass();
                    RankListWealthTopInfoView rankListWealthTopInfoView3 = t97Var.x;
                    rankListWealthTopInfoView3.getClass();
                    SVGAImageView sVGAImageView5 = t97Var.t;
                    sVGAImageView5.getClass();
                    SVGAImageView sVGAImageView6 = t97Var.q;
                    sVGAImageView6.getClass();
                    BlingImageView blingImageView6 = t97Var.m;
                    blingImageView6.getClass();
                    AppCompatImageView appCompatImageView3 = t97Var.h;
                    appCompatImageView3.getClass();
                    rankListWealthView.I(false, rankItemInfo3, i, circleImageView6, dynamicView3, rankListWealthTopInfoView3, sVGAImageView5, sVGAImageView6, blingImageView6, appCompatImageView3);
                    RankItemInfo rankItemInfo4 = (RankItemInfo) list2.get(2);
                    CircleImageView circleImageView7 = t97Var.n;
                    circleImageView7.getClass();
                    DynamicView dynamicView4 = t97Var.c;
                    dynamicView4.getClass();
                    RankListWealthTopInfoView rankListWealthTopInfoView4 = t97Var.y;
                    rankListWealthTopInfoView4.getClass();
                    SVGAImageView sVGAImageView7 = t97Var.u;
                    sVGAImageView7.getClass();
                    SVGAImageView sVGAImageView8 = t97Var.r;
                    sVGAImageView8.getClass();
                    BlingImageView blingImageView7 = t97Var.o;
                    blingImageView7.getClass();
                    AppCompatImageView appCompatImageView4 = t97Var.i;
                    appCompatImageView4.getClass();
                    rankListWealthView.I(false, rankItemInfo4, i, circleImageView7, dynamicView4, rankListWealthTopInfoView4, sVGAImageView7, sVGAImageView8, blingImageView7, appCompatImageView4);
                } else {
                    CommonViewExtKt.setVisible(t97Var.d);
                    CommonViewExtKt.setVisible(t97Var.e);
                    CommonViewExtKt.setInvisible(t97Var.f);
                    CommonViewExtKt.setGone(t97Var.i);
                    RankItemInfo rankItemInfo5 = (RankItemInfo) list2.get(0);
                    CircleImageView circleImageView8 = t97Var.j;
                    circleImageView8.getClass();
                    DynamicView dynamicView5 = t97Var.a;
                    dynamicView5.getClass();
                    RankListWealthTopInfoView rankListWealthTopInfoView5 = t97Var.w;
                    rankListWealthTopInfoView5.getClass();
                    SVGAImageView sVGAImageView9 = t97Var.s;
                    sVGAImageView9.getClass();
                    SVGAImageView sVGAImageView10 = t97Var.p;
                    sVGAImageView10.getClass();
                    BlingImageView blingImageView8 = t97Var.k;
                    blingImageView8.getClass();
                    AppCompatImageView appCompatImageView5 = t97Var.g;
                    appCompatImageView5.getClass();
                    rankListWealthView.I(true, rankItemInfo5, i, circleImageView8, dynamicView5, rankListWealthTopInfoView5, sVGAImageView9, sVGAImageView10, blingImageView8, appCompatImageView5);
                    RankItemInfo rankItemInfo6 = (RankItemInfo) list2.get(1);
                    CircleImageView circleImageView9 = t97Var.l;
                    circleImageView9.getClass();
                    DynamicView dynamicView6 = t97Var.b;
                    dynamicView6.getClass();
                    RankListWealthTopInfoView rankListWealthTopInfoView6 = t97Var.x;
                    rankListWealthTopInfoView6.getClass();
                    SVGAImageView sVGAImageView11 = t97Var.t;
                    sVGAImageView11.getClass();
                    SVGAImageView sVGAImageView12 = t97Var.q;
                    sVGAImageView12.getClass();
                    BlingImageView blingImageView9 = t97Var.m;
                    blingImageView9.getClass();
                    AppCompatImageView appCompatImageView6 = t97Var.h;
                    appCompatImageView6.getClass();
                    rankListWealthView.I(false, rankItemInfo6, i, circleImageView9, dynamicView6, rankListWealthTopInfoView6, sVGAImageView11, sVGAImageView12, blingImageView9, appCompatImageView6);
                }
            } else {
                CommonViewExtKt.setGone(t97Var.d);
                CommonViewExtKt.setGone(t97Var.e);
                CommonViewExtKt.setGone(t97Var.f);
                CommonViewExtKt.setGone(t97Var.g);
                CommonViewExtKt.setGone(t97Var.h);
                CommonViewExtKt.setGone(t97Var.i);
            }
        }
        CommonViewExtKt.setVisible(t97Var.v);
        rankListWealthView.b = j;
        rankListWealthView.c = j2;
        t97Var.v.setText(rankListWealthView.getContext().getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(rankListWealthView.b)}));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        se5 se5Var = this.i;
        if (se5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(se5Var.b, g7().a == 2);
        se5 se5Var2 = this.i;
        if (se5Var2 != null) {
            CommonViewExtKt.visible(se5Var2.a, g7().a == 1);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment, defpackage.kc9
    public final void r2(long j) {
        se5 se5Var = this.i;
        if (se5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RankListWealthView rankListWealthView = se5Var.c;
        int i = g7().b;
        long j2 = rankListWealthView.b;
        if (j2 < 0 || rankListWealthView.c < 0) {
            return;
        }
        rankListWealthView.b = j2 - 1000;
        t97 t97Var = rankListWealthView.a;
        if (i == 7) {
            t97Var.v.setText(BasicConfig.INSTANCE.getAppContext().getResources().getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToMS(rankListWealthView.b)}));
        } else {
            t97Var.v.setText(BasicConfig.INSTANCE.getAppContext().getResources().getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(rankListWealthView.b)}));
        }
    }
}