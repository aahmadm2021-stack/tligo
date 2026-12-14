package com.wooya.mobile.ui.home.fragment.rank.rank;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.common.widget.BottomBarView;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.rank.RankItemInfo;
import com.tongdaxing.xchat_core.view.DynamicView;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.ui.home.adpater.RankListItemAdapter;
import com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import com.wooya.mobile.ui.home.widget.CustomSwipeRefreshLayout;
import com.wooya.mobile.ui.home.widget.RankListAgentTopInfoView;
import com.wooya.mobile.ui.home.widget.RankListAgentView;
import com.wooya.mobile.ui.widget.view.CircleImageView;
import defpackage.oe5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class AgentLazyItemFragment extends LazyRankItemFragment<RankListItemAdapter> {
    public oe5 i;

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final View W6(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = oe5.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        oe5 oe5Var = (oe5) hbe.inflateInternal(layoutInflater, R.layout.fragment_rank_contribute_list_item_agent, viewGroup, false, (Object) null);
        oe5Var.getClass();
        this.i = oe5Var;
        View root = oe5Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final BaseQuickAdapter Y6() {
        return new RankListItemAdapter(g7().a);
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final RecyclerView Z6() {
        oe5 oe5Var = this.i;
        if (oe5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = oe5Var.b;
        recyclerView.getClass();
        return recyclerView;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final SSPullToRefreshLayout a7() {
        oe5 oe5Var = this.i;
        if (oe5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CustomSwipeRefreshLayout customSwipeRefreshLayout = oe5Var.c;
        customSwipeRefreshLayout.getClass();
        return customSwipeRefreshLayout;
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

    /* JADX WARN: Code duplicated, block: B:18:0x0129  */
    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final void c7(List list, long j, long j2) {
        oe5 oe5Var = this.i;
        if (oe5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RankListAgentView rankListAgentView = oe5Var.a;
        p97 p97Var = rankListAgentView.a;
        if (list == null) {
            CommonViewExtKt.setInvisible(p97Var.d);
            CommonViewExtKt.setInvisible(p97Var.e);
            CommonViewExtKt.setInvisible(p97Var.f);
        } else {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                int size = list.size();
                if (size == 1) {
                    CommonViewExtKt.setVisible(p97Var.d);
                    CommonViewExtKt.setInvisible(p97Var.e);
                    CommonViewExtKt.setInvisible(p97Var.f);
                    RankItemInfo rankItemInfo = (RankItemInfo) list.get(0);
                    CircleImageView circleImageView = p97Var.g;
                    circleImageView.getClass();
                    DynamicView dynamicView = p97Var.a;
                    dynamicView.getClass();
                    RankListAgentTopInfoView rankListAgentTopInfoView = p97Var.t;
                    rankListAgentTopInfoView.getClass();
                    SVGAImageView sVGAImageView = p97Var.p;
                    sVGAImageView.getClass();
                    SVGAImageView sVGAImageView2 = p97Var.m;
                    sVGAImageView2.getClass();
                    RankListAgentView.I(true, rankItemInfo, circleImageView, dynamicView, rankListAgentTopInfoView, sVGAImageView, sVGAImageView2);
                } else if (size != 2) {
                    CommonViewExtKt.setVisible(p97Var.d);
                    CommonViewExtKt.setVisible(p97Var.e);
                    CommonViewExtKt.setVisible(p97Var.f);
                    RankItemInfo rankItemInfo2 = (RankItemInfo) list.get(0);
                    CircleImageView circleImageView2 = p97Var.g;
                    circleImageView2.getClass();
                    DynamicView dynamicView2 = p97Var.a;
                    dynamicView2.getClass();
                    RankListAgentTopInfoView rankListAgentTopInfoView2 = p97Var.t;
                    rankListAgentTopInfoView2.getClass();
                    SVGAImageView sVGAImageView3 = p97Var.p;
                    sVGAImageView3.getClass();
                    SVGAImageView sVGAImageView4 = p97Var.m;
                    sVGAImageView4.getClass();
                    RankListAgentView.I(true, rankItemInfo2, circleImageView2, dynamicView2, rankListAgentTopInfoView2, sVGAImageView3, sVGAImageView4);
                    RankItemInfo rankItemInfo3 = (RankItemInfo) list.get(1);
                    CircleImageView circleImageView3 = p97Var.i;
                    circleImageView3.getClass();
                    DynamicView dynamicView3 = p97Var.b;
                    dynamicView3.getClass();
                    RankListAgentTopInfoView rankListAgentTopInfoView3 = p97Var.u;
                    rankListAgentTopInfoView3.getClass();
                    SVGAImageView sVGAImageView5 = p97Var.q;
                    sVGAImageView5.getClass();
                    SVGAImageView sVGAImageView6 = p97Var.n;
                    sVGAImageView6.getClass();
                    RankListAgentView.I(false, rankItemInfo3, circleImageView3, dynamicView3, rankListAgentTopInfoView3, sVGAImageView5, sVGAImageView6);
                    RankItemInfo rankItemInfo4 = (RankItemInfo) list.get(2);
                    CircleImageView circleImageView4 = p97Var.k;
                    circleImageView4.getClass();
                    DynamicView dynamicView4 = p97Var.c;
                    dynamicView4.getClass();
                    RankListAgentTopInfoView rankListAgentTopInfoView4 = p97Var.v;
                    rankListAgentTopInfoView4.getClass();
                    SVGAImageView sVGAImageView7 = p97Var.r;
                    sVGAImageView7.getClass();
                    SVGAImageView sVGAImageView8 = p97Var.o;
                    sVGAImageView8.getClass();
                    RankListAgentView.I(false, rankItemInfo4, circleImageView4, dynamicView4, rankListAgentTopInfoView4, sVGAImageView7, sVGAImageView8);
                } else {
                    CommonViewExtKt.setVisible(p97Var.d);
                    CommonViewExtKt.setVisible(p97Var.e);
                    CommonViewExtKt.setInvisible(p97Var.f);
                    RankItemInfo rankItemInfo5 = (RankItemInfo) list.get(0);
                    CircleImageView circleImageView5 = p97Var.g;
                    circleImageView5.getClass();
                    DynamicView dynamicView5 = p97Var.a;
                    dynamicView5.getClass();
                    RankListAgentTopInfoView rankListAgentTopInfoView5 = p97Var.t;
                    rankListAgentTopInfoView5.getClass();
                    SVGAImageView sVGAImageView9 = p97Var.p;
                    sVGAImageView9.getClass();
                    SVGAImageView sVGAImageView10 = p97Var.m;
                    sVGAImageView10.getClass();
                    RankListAgentView.I(true, rankItemInfo5, circleImageView5, dynamicView5, rankListAgentTopInfoView5, sVGAImageView9, sVGAImageView10);
                    RankItemInfo rankItemInfo6 = (RankItemInfo) list.get(1);
                    CircleImageView circleImageView6 = p97Var.i;
                    circleImageView6.getClass();
                    DynamicView dynamicView6 = p97Var.b;
                    dynamicView6.getClass();
                    RankListAgentTopInfoView rankListAgentTopInfoView6 = p97Var.u;
                    rankListAgentTopInfoView6.getClass();
                    SVGAImageView sVGAImageView11 = p97Var.q;
                    sVGAImageView11.getClass();
                    SVGAImageView sVGAImageView12 = p97Var.n;
                    sVGAImageView12.getClass();
                    RankListAgentView.I(false, rankItemInfo6, circleImageView6, dynamicView6, rankListAgentTopInfoView6, sVGAImageView11, sVGAImageView12);
                }
            } else {
                CommonViewExtKt.setInvisible(p97Var.d);
                CommonViewExtKt.setInvisible(p97Var.e);
                CommonViewExtKt.setInvisible(p97Var.f);
            }
        }
        rankListAgentView.b = j;
        rankListAgentView.c = j2;
        p97Var.s.setText(rankListAgentView.getContext().getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(rankListAgentView.b)}));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment, defpackage.kc9
    public final void r2(long j) {
        oe5 oe5Var = this.i;
        if (oe5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RankListAgentView rankListAgentView = oe5Var.a;
        long j2 = rankListAgentView.b;
        if (j2 < 0 || rankListAgentView.c < 0) {
            return;
        }
        rankListAgentView.b = j2 - 1000;
        rankListAgentView.a.s.setText(rankListAgentView.getContext().getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(rankListAgentView.b)}));
    }
}