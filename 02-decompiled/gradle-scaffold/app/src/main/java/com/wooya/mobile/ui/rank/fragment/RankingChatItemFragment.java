package com.wooya.mobile.ui.rank.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.bean.RankingItemInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.rankinglist.IRankingListView;
import com.wooya.mobile.presenter.rankinglist.RankingListPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.rank.adapter.RankingAdapter;
import defpackage.kia;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

@ev2(RankingListPresenter.class)
public final class RankingChatItemFragment extends BaseMvpListFragment<RankingAdapter, IRankingListView, RankingListPresenter> implements IRankingListView, BaseQuickAdapter.OnItemClickListener {
    public ae5 f;
    public int g;
    public int h;

    public final boolean U6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        RankingAdapter rankingAdapter = new RankingAdapter(this.g);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        kia kiaVar = new kia(contextRequireContext, null);
        kiaVar.a = getResources().getDimensionPixelOffset(R.dimen.dp_20);
        rankingAdapter.addHeaderView(kiaVar);
        return rankingAdapter;
    }

    public final void X6() {
        ((RankingAdapter) ((BaseMvpListFragment) this).c).setOnItemClickListener(this);
    }

    public final void d7() {
        getMvpPresenter().getRoomRankingList(this.g, this.h);
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = ae5.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ae5 ae5VarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.fragment_rank_audio_room, viewGroup, false, (Object) null);
        ae5VarInflateInternal.getClass();
        this.f = ae5VarInflateInternal;
        View root = ae5VarInflateInternal.getRoot();
        root.getClass();
        return root;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wooya.mobile.presenter.rankinglist.IRankingListView
    public final void onGetAudioRoomRankingListResult(List list) {
        if (list == null) {
            ae5 ae5Var = this.f;
            if (ae5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ae5Var.b.setData(null);
            ae5 ae5Var2 = this.f;
            if (ae5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(ae5Var2.a);
            S6(getString(R.string.have_no_people_send_gift), R.mipmap.icon_gift_top_empty, new ArrayList());
            return;
        }
        List listSubList = list.size() > 3 ? list.subList(0, 3) : list;
        List listSubList2 = list.size() > 3 ? list.subList(3, list.size()) : EmptyList.INSTANCE;
        ae5 ae5Var3 = this.f;
        if (ae5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ae5Var3.b.setData(listSubList);
        boolean zIsEmpty = listSubList2.isEmpty();
        ae5 ae5Var4 = this.f;
        if (zIsEmpty) {
            if (ae5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(ae5Var4.a);
        } else {
            if (ae5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(ae5Var4.a);
        }
        S6(getString(R.string.have_no_people_send_gift), R.mipmap.icon_gift_top_empty, listSubList2);
    }

    public final void onInitArguments(Bundle bundle) {
        this.g = bundle != null ? bundle.getInt("bundle_type", 0) : 0;
        this.h = bundle != null ? bundle.getInt("bundle_data_type", 0) : 0;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RankingItemInfo rankingItemInfo;
        List data = ((RankingAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (rankingItemInfo = (RankingItemInfo) data.get(i)) == null) {
            return;
        }
        int i2 = UserInfoActivity.x;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        rv1.K(context, rankingItemInfo.getCtrbUid());
    }

    public final void onLazyLoadData() {
        getMvpPresenter().getRoomRankingList(this.g, this.h);
    }
}