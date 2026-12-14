package com.wooya.mobile.ui.me.shopping.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.user.bean.attention.AttentionInfo;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity;
import com.wooya.mobile.ui.me.shopping.adapter.AttentionGiveGoodsAdapter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.dr4;
import defpackage.i56;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

@ev2(DressUpPresenter.class)
public final class GiveGoodsFriendsFragment extends BaseGiveGoodsFragment<AttentionGiveGoodsAdapter, i56, DressUpPresenter> implements i56, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public dr4 g;

    public final BaseQuickAdapter W6() {
        Bundle arguments = getArguments();
        return new AttentionGiveGoodsAdapter(arguments != null ? arguments.getBoolean("isWrite") : false);
    }

    public final void X6() {
        ((AttentionGiveGoodsAdapter) ((BaseMvpListFragment) this).c).setOnItemClickListener(this);
        ((AttentionGiveGoodsAdapter) ((BaseMvpListFragment) this).c).setOnItemChildClickListener(this);
    }

    public final void c7() {
        getMvpPresenter().getFriendsList(((BaseMvpListFragment) this).e - 1, this.f);
    }

    public final void d7() {
        getMvpPresenter().getFriendsList(((BaseMvpListFragment) this).e - 1, this.f);
    }

    @Override // defpackage.i56
    public final void o2(List list) {
        S6(getString(TextUtils.isEmpty(this.f) ? R.string.no_frenids_text : R.string.search_no_data), 0, list);
    }

    public final void onDestroyView() {
        this.g = null;
        super.onDestroyView();
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AttentionInfo attentionInfo;
        List data = ((AttentionGiveGoodsAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (attentionInfo = (AttentionInfo) data.get(i)) == null) {
            return;
        }
        dr4 dr4Var = this.g;
        if (dr4Var != null) {
            String strValueOf = String.valueOf(attentionInfo.uid);
            String str = attentionInfo.nick;
            str.getClass();
            dr4Var.k(strValueOf, str);
        }
        int i2 = GiveAwayGoodsActivity.h;
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("uid", Long.valueOf(attentionInfo.uid)), new Pair("name", attentionInfo.nick)}), "USER_RESULT");
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AttentionInfo attentionInfo;
        List data = ((AttentionGiveGoodsAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (attentionInfo = (AttentionInfo) data.get(i)) == null) {
            return;
        }
        int i2 = UserInfoActivity.x;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        rv1.K(context, attentionInfo.uid);
    }

    public final void onLazyLoadData() {
        getMvpPresenter().getFriendsList(((BaseMvpListFragment) this).e - 1, this.f);
    }
}