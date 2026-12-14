package com.wooya.mobile.ui.broadcast.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.discover.ExploreFullBanner;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.view.OnlineImageView;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.broadcast.adapter.BroadCaseItemAdapter;
import com.wooya.mobile.ui.broadcast.presenter.BroadCastPresenter;
import com.wooya.mobile.ui.widget.view.GradientBgView;
import defpackage.hb;
import defpackage.jc1;
import defpackage.t46;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@ev2(BroadCastPresenter.class)
public final class BroadCastBaseFragment extends BaseMvpListFragment<BroadCaseItemAdapter, t46, BroadCastPresenter> implements t46 {
    public boolean g;
    public boolean h;
    public boolean i;
    public long j;
    public int f = ExploreFullBanner.Companion.getTYPE_ALL();
    public final long k = 120000;
    public final i6 l = new i6(this, 25);

    public final void R6() {
        ((BaseMvpListFragment) this).b.addItemDecoration(new jc1(getResources().getDimensionPixelOffset(R.dimen.dp_14)));
    }

    public final BaseQuickAdapter W6() {
        BroadCaseItemAdapter broadCaseItemAdapter = new BroadCaseItemAdapter(false, false);
        broadCaseItemAdapter.setOnItemChildClickListener(new hb(9, broadCaseItemAdapter, this));
        return broadCaseItemAdapter;
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugLinearLayoutManager(context, 1);
    }

    public final void c7() {
        if (this.g) {
            getMvpPresenter().b(this.f, 0, 0);
        } else {
            getMvpPresenter().a(this.f, 0, 0);
        }
    }

    public final void e7(boolean z) {
        List data;
        ExploreFullBanner exploreFullBanner;
        int recordId = 0;
        if (z) {
            if (this.g) {
                getMvpPresenter().b(this.f, 0, 0);
                return;
            } else {
                getMvpPresenter().a(this.f, 0, 0);
                return;
            }
        }
        BroadCaseItemAdapter broadCaseItemAdapter = ((BaseMvpListFragment) this).c;
        if (broadCaseItemAdapter != null && (data = broadCaseItemAdapter.getData()) != null && (exploreFullBanner = (ExploreFullBanner) CollectionsKt.U(data)) != null) {
            recordId = exploreFullBanner.getRecordId();
        }
        if (this.g) {
            getMvpPresenter().b(this.f, ((BaseMvpListFragment) this).e, recordId);
        } else {
            getMvpPresenter().a(this.f, ((BaseMvpListFragment) this).e, recordId);
        }
    }

    public final void f7() {
        if (isAdded() && this.i && this.h && this.j != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.j;
            long j = this.k;
            if (jCurrentTimeMillis < j) {
                return;
            }
            this.j = System.currentTimeMillis();
            onReloadData();
            View view = getView();
            if (view != null) {
                view.postDelayed(this.l, j);
            }
        }
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_broadcast_list;
    }

    public final void onCreate(Bundle bundle) {
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f = arguments != null ? arguments.getInt("type") : ExploreFullBanner.Companion.getTYPE_ALL();
        Bundle arguments2 = getArguments();
        this.g = arguments2 != null ? arguments2.getBoolean("BUNDLE_IS_BACKPACK") : false;
    }

    public final void onDestroyView() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.l);
        }
        super.onDestroyView();
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.h) {
            return;
        }
        this.j = System.currentTimeMillis();
        this.h = true;
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        onReloadData();
        View view = getView();
        i6 i6Var = this.l;
        if (view != null) {
            view.removeCallbacks(i6Var);
        }
        View view2 = getView();
        if (view2 != null) {
            view2.postDelayed(i6Var, this.k);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        OnlineImageView onlineImageViewFindViewById = view.findViewById(R.id.iv_bg);
        GradientBgView gradientBgView = (GradientBgView) view.findViewById(R.id.gbv);
        if (this.g) {
            CommonViewExtKt.setGone(gradientBgView);
            return;
        }
        int i = this.f;
        ExploreFullBanner.Companion companion = ExploreFullBanner.Companion;
        if (i == companion.getTYPE_ALL()) {
            onlineImageViewFindViewById.setResourceOnlineId(R.string.ic_broadcast_all_bg);
            gradientBgView.b("#46098B", "#22085D");
            return;
        }
        if (i == companion.getTYPE_BIG_GIFT()) {
            onlineImageViewFindViewById.setResourceOnlineId(R.string.ic_broadcast_big_gift_bg);
            gradientBgView.b("#6E293C", "#561422");
            return;
        }
        if (i == companion.getTYPE_LUCKY_GIFT()) {
            onlineImageViewFindViewById.setResourceOnlineId(R.string.ic_broadcast_lucky_bg);
            gradientBgView.b("#76521C", "#491F08");
            return;
        }
        if (i == companion.getTYPE_BOMB()) {
            onlineImageViewFindViewById.setResourceOnlineId(R.string.ic_broadcast_bomb_bg);
            gradientBgView.b("#082043", "#03192D");
            return;
        }
        if (i == companion.getTYPE_BEANS()) {
            onlineImageViewFindViewById.setResourceOnlineId(R.string.ic_broadcast_beans_bg);
            gradientBgView.b("#033531", "#042A29");
            return;
        }
        if (i == companion.getTYPE_BLIND_BOX()) {
            onlineImageViewFindViewById.setResourceOnlineId(R.string.ic_broadcast_blind_bg);
            gradientBgView.b("#370658", "#2D0434");
            return;
        }
        if (i == companion.getTYPE_GAME()) {
            onlineImageViewFindViewById.setResourceOnlineId(R.string.ic_broadcast_game_bg);
            gradientBgView.b("#131284", "#090A4C");
        } else if (i == companion.getTYPE_RED_PACKET()) {
            onlineImageViewFindViewById.setResourceOnlineId(R.string.ic_broadcast_redpag_bg);
            gradientBgView.b("#A73958", "#851741");
        } else if (i == companion.getTYPE_BLESSING()) {
            onlineImageViewFindViewById.setResourceOnlineId(R.string.ic_broadcast_blessing_bg);
            gradientBgView.b("#0C2C04", "#4C761C");
        }
    }

    public final void Y6() {
    }
}