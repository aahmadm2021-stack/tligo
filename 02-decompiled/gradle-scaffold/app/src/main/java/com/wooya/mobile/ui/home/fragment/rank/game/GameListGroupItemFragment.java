package com.wooya.mobile.ui.home.fragment.rank.game;

import com.wooya.mobile.R;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.common.widget.BottomBarView;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.rank.RankInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.ui.home.adpater.RankListItemGameAdapter;
import com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment;
import defpackage.ge5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class GameListGroupItemFragment extends LazyGameItemFragment<RankListItemGameAdapter> {
    public long g = -1;
    public long h = -1;
    public ge5 i;

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final View W6(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = ge5.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ge5 ge5Var = (ge5) hbe.inflateInternal(layoutInflater, R.layout.fragment_rank_contribute_game_list_group_item, viewGroup, false, (Object) null);
        ge5Var.getClass();
        this.i = ge5Var;
        View root = ge5Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public final BaseQuickAdapter Y6() {
        return new RankListItemGameAdapter();
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public final RecyclerView Z6() {
        ge5 ge5Var = this.i;
        if (ge5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = ge5Var.a;
        recyclerView.getClass();
        return recyclerView;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public final SSPullToRefreshLayout a7() {
        ge5 ge5Var = this.i;
        if (ge5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SSPullToRefreshLayout sSPullToRefreshLayout = ge5Var.b;
        sSPullToRefreshLayout.getClass();
        return sSPullToRefreshLayout;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public final void b7(RankInfo rankInfo) {
        super.b7(rankInfo);
        if (rankInfo == null) {
            this.g = 0L;
            this.h = 0L;
        } else {
            this.g = rankInfo.getCountdown();
            this.h = rankInfo.getNow();
        }
        ge5 ge5Var = this.i;
        if (ge5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ge5Var.c.setText(getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(this.g)}));
        ((RankListItemGameAdapter) d7()).removeAllFooterView();
        ((RankListItemGameAdapter) d7()).setNewData(rankInfo != null ? rankInfo.getRankVoList() : null);
        RankListItemGameAdapter rankListItemGameAdapter = (RankListItemGameAdapter) d7();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        rankListItemGameAdapter.addFooterView(new BottomBarView(contextRequireContext, (AttributeSet) null, 6));
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment, defpackage.kc9
    public final void r2(long j) {
        long j2 = this.g;
        if (j2 < 0 || this.h < 0) {
            return;
        }
        long j3 = j2 - 1000;
        this.g = j3;
        ge5 ge5Var = this.i;
        if (ge5Var != null) {
            ge5Var.c.setText(getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(j3)}));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}