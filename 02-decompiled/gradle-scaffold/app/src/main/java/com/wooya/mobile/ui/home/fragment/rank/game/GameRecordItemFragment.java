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
import com.tongdaxing.xchat_core.rank.RankItemInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.ui.home.adpater.RankListItemRecordAdapter;
import com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class GameRecordItemFragment extends LazyGameItemFragment<RankListItemRecordAdapter> {
    public ie5 g;

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final View W6(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = ie5.c;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ie5 ie5VarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.fragment_rank_contribute_game_list_group_record, viewGroup, false, (Object) null);
        ie5VarInflateInternal.getClass();
        this.g = ie5VarInflateInternal;
        View root = ie5VarInflateInternal.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public final BaseQuickAdapter Y6() {
        return new RankListItemRecordAdapter();
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public final RecyclerView Z6() {
        ie5 ie5Var = this.g;
        if (ie5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = ie5Var.a;
        recyclerView.getClass();
        return recyclerView;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public final SSPullToRefreshLayout a7() {
        ie5 ie5Var = this.g;
        if (ie5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SSPullToRefreshLayout sSPullToRefreshLayout = ie5Var.b;
        sSPullToRefreshLayout.getClass();
        return sSPullToRefreshLayout;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public final void b7(RankInfo rankInfo) {
        String gameBreakTypePicUrl;
        super.b7(rankInfo);
        List<RankItemInfo> rankVoList = rankInfo != null ? rankInfo.getRankVoList() : null;
        if (rankVoList != null && !rankVoList.isEmpty()) {
            ((RankItemInfo) CollectionsKt.L(rankVoList)).setItemType(1);
        }
        RankListItemRecordAdapter rankListItemRecordAdapterD7 = d7();
        if (rankInfo == null || (gameBreakTypePicUrl = rankInfo.getGameBreakTypePicUrl()) == null) {
            gameBreakTypePicUrl = UiStateKt.toastDefault;
        }
        rankListItemRecordAdapterD7.a = gameBreakTypePicUrl;
        d7().removeAllFooterView();
        d7().setNewData(rankVoList);
        RankListItemRecordAdapter rankListItemRecordAdapterD8 = d7();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        rankListItemRecordAdapterD8.addFooterView(new BottomBarView(contextRequireContext, (AttributeSet) null, 6));
    }
}