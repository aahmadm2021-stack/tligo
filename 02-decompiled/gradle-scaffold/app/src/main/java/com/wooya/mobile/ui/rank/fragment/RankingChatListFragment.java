package com.wooya.mobile.ui.rank.fragment;

import com.wooya.mobile.R;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.presenter.rankinglist.IRankingListView;
import com.wooya.mobile.presenter.rankinglist.RankingListPresenter;
import com.wooya.mobile.ui.rank.fragment.RankingChatListFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import com.wooya.mobile.ui.widget.viewpager.RtlViewPagerFixed;
import defpackage.iee;
import defpackage.n82;
import defpackage.o82;
import defpackage.we5;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(RankingListPresenter.class)
public final class RankingChatListFragment extends BaseMvpFragment<IRankingListView, RankingListPresenter> implements IRankingListView, n82 {
    public we5 a;
    public int b;
    public final ta7 c;
    public final ta7 d;

    public RankingChatListFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i = 0;
        this.c = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: mea
            public final /* synthetic */ RankingChatListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                RankingChatListFragment rankingChatListFragment = this.b;
                switch (i2) {
                    case 0:
                        ArrayList arrayList = new ArrayList(3);
                        arrayList.add(cg9.M(rankingChatListFragment.b, 1));
                        arrayList.add(cg9.M(rankingChatListFragment.b, 2));
                        arrayList.add(cg9.M(rankingChatListFragment.b, 3));
                        return arrayList;
                    default:
                        ArrayList arrayList2 = new ArrayList(3);
                        arrayList2.add(new TabInfo(1, rankingChatListFragment.getString(R.string.daily)));
                        arrayList2.add(new TabInfo(2, rankingChatListFragment.getString(R.string.weekly)));
                        arrayList2.add(new TabInfo(3, rankingChatListFragment.getString(R.string.monthly)));
                        return arrayList2;
                }
            }
        });
        final int i2 = 1;
        this.d = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: mea
            public final /* synthetic */ RankingChatListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                RankingChatListFragment rankingChatListFragment = this.b;
                switch (i3) {
                    case 0:
                        ArrayList arrayList = new ArrayList(3);
                        arrayList.add(cg9.M(rankingChatListFragment.b, 1));
                        arrayList.add(cg9.M(rankingChatListFragment.b, 2));
                        arrayList.add(cg9.M(rankingChatListFragment.b, 3));
                        return arrayList;
                    default:
                        ArrayList arrayList2 = new ArrayList(3);
                        arrayList2.add(new TabInfo(1, rankingChatListFragment.getString(R.string.daily)));
                        arrayList2.add(new TabInfo(2, rankingChatListFragment.getString(R.string.weekly)));
                        arrayList2.add(new TabInfo(3, rankingChatListFragment.getString(R.string.monthly)));
                        return arrayList2;
                }
            }
        });
    }

    @Override // defpackage.n82
    public final void c(int i) {
        we5 we5Var = this.a;
        if (we5Var != null) {
            we5Var.b.x(i, true);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_ranking_chat_list;
    }

    public final void initiate() {
        we5 we5Var = this.a;
        if (we5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MagicIndicator magicIndicator = we5Var.a;
        r82 r82Var = new r82(((BaseMvpFragment) this).mContext);
        o82 o82Var = new o82((List) this.d.getValue());
        o82Var.l = this;
        o82Var.d = R.color.white_alpha_60;
        o82Var.f = R.color.white;
        o82Var.e = R.color.white;
        o82Var.k = Typeface.DEFAULT_BOLD;
        r82Var.setAdjustMode(true);
        o82Var.c = 0.0f;
        o82Var.g = 13.0f;
        o82Var.j = 14;
        r82Var.setAdapter(o82Var);
        magicIndicator.setNavigator(r82Var);
        we5 we5Var2 = this.a;
        if (we5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RtlViewPagerFixed rtlViewPagerFixed = we5Var2.b;
        a0 childFragmentManager = getChildFragmentManager();
        ta7 ta7Var = this.c;
        rtlViewPagerFixed.setAdapter(new nv0(childFragmentManager, (List) ta7Var.getValue()));
        rtlViewPagerFixed.setOffscreenPageLimit(((List) ta7Var.getValue()).size());
        we5 we5Var3 = this.a;
        if (we5Var3 != null) {
            iee.a(we5Var3.a, we5Var3.b);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = we5.c;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        we5 we5Var = (we5) hbe.inflateInternal(layoutInflater, R.layout.fragment_ranking_chat_list, viewGroup, false, (Object) null);
        we5Var.getClass();
        this.a = we5Var;
        View root = we5Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onInitArguments(Bundle bundle) {
        this.b = bundle != null ? bundle.getInt("bundle_type", 0) : 0;
    }
}