package com.wooya.mobile.ui.home.fragment.live;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.home.adpater.LiveGameRoomListAdapter;
import defpackage.gs7;
import defpackage.js5;
import defpackage.mxa;
import defpackage.xn7;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

@ev2(HomePresenter.class)
public final class LivePagerGameRoomFragment extends BaseMvpListFragment<LiveGameRoomListAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener, u56 {
    public final HashSet f = new HashSet();
    public boolean g;
    public js5 h;
    public boolean i;

    public final void N4() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView && !this.i) {
            R1();
        }
    }

    public final BaseQuickAdapter W6() {
        return new LiveGameRoomListAdapter();
    }

    public final void X6() {
        ((LiveGameRoomListAdapter) ((BaseMvpListFragment) this).c).setOnItemClickListener(this);
        ((BaseMvpListFragment) this).b.addOnScrollListener(new xn7(this));
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugLinearLayoutManager(context, 1);
    }

    public final void a7() {
        int I = n10.I(((BaseMvpFragment) this).mContext, 7.0f);
        ((BaseMvpListFragment) this).b.setPadding(I, 0, I, 0);
    }

    public final void c7() {
        if (((BaseMvpListFragment) this).e == 1) {
            this.f.clear();
        }
        getMvpPresenter().getTagVideoRoomList(20, ((BaseMvpListFragment) this).e);
        this.i = true;
    }

    public final void d7() {
        if (((BaseMvpListFragment) this).e == 1) {
            this.f.clear();
        }
        getMvpPresenter().getTagVideoRoomList(20, ((BaseMvpListFragment) this).e);
        this.i = true;
    }

    public final void f7(Function2 function2) {
        this.h = (js5) function2;
    }

    public final boolean m2() {
        BaseQuickAdapter baseQuickAdapter = ((BaseMvpListFragment) this).c;
        return baseQuickAdapter == null || !((BaseMvpFragment) this).isCreateView || ((LiveGameRoomListAdapter) baseQuickAdapter).getData().isEmpty() || ((BaseMvpListFragment) this).b.computeVerticalScrollOffset() == 0;
    }

    public final void onDestroyView() {
        this.g = false;
        this.i = false;
        super.onDestroyView();
    }

    public final void onGetTagVideoRoomListResult(List list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                HomeRoom homeRoom = (HomeRoom) obj;
                Long lValueOf = Long.valueOf(homeRoom.getUid());
                HashSet hashSet = this.f;
                if (!hashSet.contains(lValueOf)) {
                    hashSet.add(Long.valueOf(homeRoom.getUid()));
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        S6(getString(R.string.has_no_room), 0, arrayList);
        this.i = false;
    }

    public final void onInitArguments(Bundle bundle) {
        if (bundle != null) {
            bundle.getString("tagName");
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        if (b7() || (homeRoom = (HomeRoom) ((LiveGameRoomListAdapter) ((BaseMvpListFragment) this).c).getData().get(i)) == null) {
            return;
        }
        homeRoom.getRoomType();
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_game_access_room);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        List data = ((LiveGameRoomListAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        long uid = homeRoom.getUid();
        int i2 = ((RoomInfo) homeRoom).tagId;
        String resources_type_tag = RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_TAG();
        Bundle bundleF = gs7.f(i2, "tagId");
        Unit unit = Unit.a;
        mxa.h(contextRequireContext, data, uid, resources_type_tag, bundleF);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.g) {
            return;
        }
        this.g = true;
        if (((BaseMvpListFragment) this).e == 1) {
            this.f.clear();
        }
        getMvpPresenter().getTagVideoRoomList(20, ((BaseMvpListFragment) this).e);
        this.i = true;
    }

    public final void y6() {
        if (((BaseMvpFragment) this).isCreateView) {
            ((BaseMvpListFragment) this).b.smoothScrollToPosition(0);
        }
    }
}