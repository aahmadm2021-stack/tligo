package com.wooya.mobile.ui.sud.ludo.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.sud.bean.SudRoomInfoBean;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.room.activity.RoomFrameLoopActivity;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.sud.ludo.adapter.LivePagerGameLudoListAdapter;
import com.wooya.mobile.ui.sud.ludo.fragment.LivePagerGameLudoListFragment;
import defpackage.js5;
import defpackage.mxa;
import defpackage.vn7;
import defpackage.wn7;
import defpackage.wr6;
import java.util.List;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(HomePresenter.class)
public final class LivePagerGameLudoListFragment extends BaseMvpListFragment<LivePagerGameLudoListAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener, u56 {
    public final ta7 f;
    public boolean g;
    public boolean h;
    public final ta7 i;
    public js5 j;
    public final ta7 k = a.b(new wr6(11));

    public LivePagerGameLudoListFragment() {
        final int i = 0;
        this.f = a.b(new Function0(this) { // from class: un7
            public final /* synthetic */ LivePagerGameLudoListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i2 = i;
                LivePagerGameLudoListFragment livePagerGameLudoListFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = livePagerGameLudoListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("type") : 1);
                    default:
                        Bundle arguments2 = livePagerGameLudoListFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("gameMark")) == null) ? UiStateKt.toastDefault : string;
                }
            }
        });
        final int i2 = 1;
        this.i = a.b(new Function0(this) { // from class: un7
            public final /* synthetic */ LivePagerGameLudoListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i3 = i2;
                LivePagerGameLudoListFragment livePagerGameLudoListFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = livePagerGameLudoListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("type") : 1);
                    default:
                        Bundle arguments2 = livePagerGameLudoListFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("gameMark")) == null) ? UiStateKt.toastDefault : string;
                }
            }
        });
    }

    public final void N4() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView && !this.h) {
            R1();
        }
    }

    public final BaseQuickAdapter W6() {
        LivePagerGameLudoListAdapter livePagerGameLudoListAdapter = new LivePagerGameLudoListAdapter(f7());
        livePagerGameLudoListAdapter.setOnItemChildClickListener(this);
        livePagerGameLudoListAdapter.setOnItemClickListener(this);
        return livePagerGameLudoListAdapter;
    }

    public final void X6() {
        ((BaseMvpListFragment) this).b.addOnScrollListener(new wn7(this));
    }

    public final RecyclerView.LayoutManager Z6() {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new NoBugLinearLayoutManager(contextRequireContext, 1);
    }

    public final void c7() {
        this.h = true;
        getMvpPresenter().getHomeGameLudoList(f7(), ((BaseMvpListFragment) this).e);
    }

    public final void d7() {
        this.h = true;
        getMvpPresenter().getHomeGameLudoList(f7(), ((BaseMvpListFragment) this).e);
    }

    public final String f7() {
        return (String) this.i.getValue();
    }

    public final void g7(Function2 function2) {
        this.j = (js5) function2;
    }

    public final Fragment getCustomNoDataFragment() {
        String strF7 = f7();
        LivePagerGameLudoListEmptyFragment livePagerGameLudoListEmptyFragment = new LivePagerGameLudoListEmptyFragment();
        Bundle bundle = new Bundle();
        bundle.putString("gameMark", strF7);
        livePagerGameLudoListEmptyFragment.setArguments(bundle);
        return livePagerGameLudoListEmptyFragment;
    }

    public final void getHomeGameLudoListSuccess(List list) {
        S6(UiStateKt.toastDefault, R.mipmap.icon_yu_chat_list_empty2, list);
        this.h = false;
    }

    public final boolean m2() {
        BaseQuickAdapter baseQuickAdapter;
        return !isAdded() || !((BaseMvpFragment) this).isCreateView || (baseQuickAdapter = ((BaseMvpListFragment) this).c) == null || ((LivePagerGameLudoListAdapter) baseQuickAdapter).getData().isEmpty() || ((BaseMvpListFragment) this).b.computeVerticalScrollOffset() == 0;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        SudRoomInfoBean sudRoomInfoBean = (SudRoomInfoBean) ((LivePagerGameLudoListAdapter) ((BaseMvpListFragment) this).c).getData().get(i);
        if (sudRoomInfoBean == null) {
            return;
        }
        String strF7 = f7();
        GameConfigBean.Companion companion = GameConfigBean.Companion;
        boolean zB = Intrinsics.b(strF7, companion.getGAME_MARK_LUDO());
        ta7 ta7Var = this.f;
        if (zB) {
            if (((Number) ta7Var.getValue()).intValue() == 1) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.ludo_list_Waiting_watch_1710);
            } else {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.ludo_list_In_progress_watch_1710);
            }
        } else if (Intrinsics.b(strF7, companion.getGAME_MARK_DOMINO())) {
            if (((Number) ta7Var.getValue()).intValue() == 1) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Domi_list_Waiting_watch_1760);
            } else {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Domi_list_In_progress_watch_1760);
            }
        }
        long roomUid = sudRoomInfoBean.getRoomUid();
        String strF8 = f7();
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || currentRoomInfo.getUid() != roomUid) {
            ((com.wooya.mobile.room.model.a) this.k.getValue()).g(new vn7(0));
        }
        Bundle bundle = new Bundle();
        int i2 = RoomFrameLoopActivity.H;
        bundle.putString("ACTION_OPEN_END", "ACTION_OPEN_SUD");
        bundle.putString("ACTION_OPEN_GAME_MARK", strF8);
        if (roomUid == fo2.c(IAuthCore.class).getCurrentUid()) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            mxa.d(contextRequireContext, roomUid, 3, UiStateKt.toastDefault, false, UiStateKt.toastDefault, UiStateKt.toastDefault, false, 0, 0, 0, null, null, false, bundle, 32256);
        } else {
            Context contextRequireContext2 = requireContext();
            contextRequireContext2.getClass();
            mxa.g(contextRequireContext2, roomUid, 3, UiStateKt.toastDefault, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_USERPAGER(), bundle);
        }
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.g) {
            return;
        }
        this.g = true;
        R1();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
    }

    public final void y6() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView) {
            ((BaseMvpListFragment) this).b.smoothScrollToPosition(0);
        }
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}