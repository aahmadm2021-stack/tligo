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
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.ui.home.adpater.RankListItemAdapter;
import com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import com.wooya.mobile.ui.home.widget.RankListRoomTopInfoView;
import com.wooya.mobile.ui.home.widget.RankListRoomView;
import com.wooya.mobile.ui.widget.view.BlingImageView;
import com.wooya.mobile.ui.widget.view.CircleImageView;
import defpackage.qe5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class RoomLazyItemFragment extends LazyRankItemFragment<RankListItemAdapter> {
    public qe5 i;

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final View W6(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = qe5.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        qe5 qe5Var = (qe5) hbe.inflateInternal(layoutInflater, R.layout.fragment_rank_contribute_list_item_room, viewGroup, false, (Object) null);
        qe5Var.getClass();
        this.i = qe5Var;
        View root = qe5Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final BaseQuickAdapter Y6() {
        return new RankListItemAdapter(g7().a);
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final RecyclerView Z6() {
        qe5 qe5Var = this.i;
        if (qe5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = qe5Var.b;
        recyclerView.getClass();
        return recyclerView;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final SSPullToRefreshLayout a7() {
        qe5 qe5Var = this.i;
        if (qe5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SSPullToRefreshLayout sSPullToRefreshLayout = qe5Var.c;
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

    /* JADX WARN: Code duplicated, block: B:17:0x0196  */
    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public final void c7(List list, long j, long j2) {
        qe5 qe5Var = this.i;
        if (qe5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RankListRoomView rankListRoomView = qe5Var.a;
        g7();
        r97 r97Var = rankListRoomView.a;
        if (list == null) {
            CommonViewExtKt.setGone(r97Var.d);
            CommonViewExtKt.setGone(r97Var.e);
            CommonViewExtKt.setGone(r97Var.f);
            CommonViewExtKt.setGone(r97Var.j);
            CommonViewExtKt.setGone(r97Var.k);
            CommonViewExtKt.setGone(r97Var.l);
        } else {
            List list2 = list.isEmpty() ? null : list;
            if (list2 != null) {
                int size = list2.size();
                if (size == 1) {
                    CommonViewExtKt.setVisible(r97Var.d);
                    CommonViewExtKt.setInvisible(r97Var.e);
                    CommonViewExtKt.setInvisible(r97Var.f);
                    CommonViewExtKt.setGone(r97Var.k);
                    CommonViewExtKt.setGone(r97Var.l);
                    RankItemInfo rankItemInfo = (RankItemInfo) list2.get(0);
                    CircleImageView circleImageView = r97Var.m;
                    circleImageView.getClass();
                    DynamicView dynamicView = r97Var.a;
                    dynamicView.getClass();
                    SVGAImageView sVGAImageView = r97Var.y;
                    sVGAImageView.getClass();
                    RankListRoomTopInfoView rankListRoomTopInfoView = r97Var.g;
                    rankListRoomTopInfoView.getClass();
                    SVGAImageView sVGAImageView2 = r97Var.v;
                    sVGAImageView2.getClass();
                    BlingImageView blingImageView = r97Var.n;
                    blingImageView.getClass();
                    AppCompatImageView appCompatImageView = r97Var.o;
                    appCompatImageView.getClass();
                    AppCompatImageView appCompatImageView2 = r97Var.j;
                    appCompatImageView2.getClass();
                    rankListRoomView.I(true, rankItemInfo, circleImageView, dynamicView, sVGAImageView, rankListRoomTopInfoView, sVGAImageView2, blingImageView, appCompatImageView, appCompatImageView2);
                } else if (size != 2) {
                    CommonViewExtKt.setVisible(r97Var.d);
                    CommonViewExtKt.setVisible(r97Var.e);
                    CommonViewExtKt.setVisible(r97Var.f);
                    RankItemInfo rankItemInfo2 = (RankItemInfo) list2.get(0);
                    CircleImageView circleImageView2 = r97Var.m;
                    circleImageView2.getClass();
                    DynamicView dynamicView2 = r97Var.a;
                    dynamicView2.getClass();
                    SVGAImageView sVGAImageView3 = r97Var.y;
                    sVGAImageView3.getClass();
                    RankListRoomTopInfoView rankListRoomTopInfoView2 = r97Var.g;
                    rankListRoomTopInfoView2.getClass();
                    SVGAImageView sVGAImageView4 = r97Var.v;
                    sVGAImageView4.getClass();
                    BlingImageView blingImageView2 = r97Var.n;
                    blingImageView2.getClass();
                    AppCompatImageView appCompatImageView3 = r97Var.o;
                    appCompatImageView3.getClass();
                    AppCompatImageView appCompatImageView4 = r97Var.j;
                    appCompatImageView4.getClass();
                    rankListRoomView.I(true, rankItemInfo2, circleImageView2, dynamicView2, sVGAImageView3, rankListRoomTopInfoView2, sVGAImageView4, blingImageView2, appCompatImageView3, appCompatImageView4);
                    RankItemInfo rankItemInfo3 = (RankItemInfo) list2.get(1);
                    CircleImageView circleImageView3 = r97Var.p;
                    circleImageView3.getClass();
                    DynamicView dynamicView3 = r97Var.b;
                    dynamicView3.getClass();
                    SVGAImageView sVGAImageView5 = r97Var.z;
                    sVGAImageView5.getClass();
                    RankListRoomTopInfoView rankListRoomTopInfoView3 = r97Var.h;
                    rankListRoomTopInfoView3.getClass();
                    SVGAImageView sVGAImageView6 = r97Var.w;
                    sVGAImageView6.getClass();
                    BlingImageView blingImageView3 = r97Var.q;
                    blingImageView3.getClass();
                    AppCompatImageView appCompatImageView5 = r97Var.r;
                    appCompatImageView5.getClass();
                    AppCompatImageView appCompatImageView6 = r97Var.k;
                    appCompatImageView6.getClass();
                    rankListRoomView.I(false, rankItemInfo3, circleImageView3, dynamicView3, sVGAImageView5, rankListRoomTopInfoView3, sVGAImageView6, blingImageView3, appCompatImageView5, appCompatImageView6);
                    RankItemInfo rankItemInfo4 = (RankItemInfo) list2.get(2);
                    CircleImageView circleImageView4 = r97Var.s;
                    circleImageView4.getClass();
                    DynamicView dynamicView4 = r97Var.c;
                    dynamicView4.getClass();
                    SVGAImageView sVGAImageView7 = r97Var.A;
                    sVGAImageView7.getClass();
                    RankListRoomTopInfoView rankListRoomTopInfoView4 = r97Var.i;
                    rankListRoomTopInfoView4.getClass();
                    SVGAImageView sVGAImageView8 = r97Var.x;
                    sVGAImageView8.getClass();
                    BlingImageView blingImageView4 = r97Var.t;
                    blingImageView4.getClass();
                    AppCompatImageView appCompatImageView7 = r97Var.u;
                    appCompatImageView7.getClass();
                    AppCompatImageView appCompatImageView8 = r97Var.l;
                    appCompatImageView8.getClass();
                    rankListRoomView.I(false, rankItemInfo4, circleImageView4, dynamicView4, sVGAImageView7, rankListRoomTopInfoView4, sVGAImageView8, blingImageView4, appCompatImageView7, appCompatImageView8);
                } else {
                    CommonViewExtKt.setVisible(r97Var.d);
                    CommonViewExtKt.setVisible(r97Var.e);
                    CommonViewExtKt.setInvisible(r97Var.f);
                    CommonViewExtKt.setGone(r97Var.l);
                    RankItemInfo rankItemInfo5 = (RankItemInfo) list2.get(0);
                    CircleImageView circleImageView5 = r97Var.m;
                    circleImageView5.getClass();
                    DynamicView dynamicView5 = r97Var.a;
                    dynamicView5.getClass();
                    SVGAImageView sVGAImageView9 = r97Var.y;
                    sVGAImageView9.getClass();
                    RankListRoomTopInfoView rankListRoomTopInfoView5 = r97Var.g;
                    rankListRoomTopInfoView5.getClass();
                    SVGAImageView sVGAImageView10 = r97Var.v;
                    sVGAImageView10.getClass();
                    BlingImageView blingImageView5 = r97Var.n;
                    blingImageView5.getClass();
                    AppCompatImageView appCompatImageView9 = r97Var.o;
                    appCompatImageView9.getClass();
                    AppCompatImageView appCompatImageView10 = r97Var.j;
                    appCompatImageView10.getClass();
                    rankListRoomView.I(true, rankItemInfo5, circleImageView5, dynamicView5, sVGAImageView9, rankListRoomTopInfoView5, sVGAImageView10, blingImageView5, appCompatImageView9, appCompatImageView10);
                    RankItemInfo rankItemInfo6 = (RankItemInfo) list2.get(1);
                    CircleImageView circleImageView6 = r97Var.p;
                    circleImageView6.getClass();
                    DynamicView dynamicView6 = r97Var.b;
                    dynamicView6.getClass();
                    SVGAImageView sVGAImageView11 = r97Var.z;
                    sVGAImageView11.getClass();
                    RankListRoomTopInfoView rankListRoomTopInfoView6 = r97Var.h;
                    rankListRoomTopInfoView6.getClass();
                    SVGAImageView sVGAImageView12 = r97Var.w;
                    sVGAImageView12.getClass();
                    BlingImageView blingImageView6 = r97Var.q;
                    blingImageView6.getClass();
                    AppCompatImageView appCompatImageView11 = r97Var.r;
                    appCompatImageView11.getClass();
                    AppCompatImageView appCompatImageView12 = r97Var.k;
                    appCompatImageView12.getClass();
                    rankListRoomView.I(false, rankItemInfo6, circleImageView6, dynamicView6, sVGAImageView11, rankListRoomTopInfoView6, sVGAImageView12, blingImageView6, appCompatImageView11, appCompatImageView12);
                }
            } else {
                CommonViewExtKt.setGone(r97Var.d);
                CommonViewExtKt.setGone(r97Var.e);
                CommonViewExtKt.setGone(r97Var.f);
                CommonViewExtKt.setGone(r97Var.j);
                CommonViewExtKt.setGone(r97Var.k);
                CommonViewExtKt.setGone(r97Var.l);
            }
        }
        CommonViewExtKt.setVisible(r97Var.B);
        rankListRoomView.b = j;
        rankListRoomView.c = j2;
        r97Var.B.setText(rankListRoomView.getContext().getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(rankListRoomView.b)}));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment, defpackage.kc9
    public final void r2(long j) {
        qe5 qe5Var = this.i;
        if (qe5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RankListRoomView rankListRoomView = qe5Var.a;
        long j2 = rankListRoomView.b;
        if (j2 < 0 || rankListRoomView.c < 0) {
            return;
        }
        rankListRoomView.b = j2 - 1000;
        rankListRoomView.a.B.setText(rankListRoomView.getContext().getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(rankListRoomView.b)}));
    }
}