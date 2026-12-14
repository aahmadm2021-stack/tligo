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
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.home.adpater.LiveStreamByTagAdapter;
import defpackage.gs7;
import defpackage.ho7;
import defpackage.mxa;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

@ev2(HomePresenter.class)
public final class LivePagerTagStreamFragment extends BaseMvpListFragment<LiveStreamByTagAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener, u56 {
    public final HashSet f = new HashSet();
    public int g;
    public boolean h;
    public Function2 i;
    public boolean j;

    public final void N4() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView && !this.j) {
            R1();
        }
    }

    public final BaseQuickAdapter W6() {
        return new LiveStreamByTagAdapter();
    }

    public final void X6() {
        ((BaseMvpListFragment) this).c.setOnItemClickListener(this);
        ((BaseMvpListFragment) this).b.addOnScrollListener(new ho7(this));
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugGridLayoutManager(context, 2);
    }

    public final void a7() {
        int I = n10.I(((BaseMvpFragment) this).mContext, 7.0f);
        ((BaseMvpListFragment) this).b.setPadding(I, 0, I, 0);
    }

    public final void c7() {
        if (((BaseMvpListFragment) this).e == 1) {
            this.f.clear();
        }
        getMvpPresenter().getTagVideoRoomList(this.g, ((BaseMvpListFragment) this).e);
        this.j = true;
    }

    public final void d7() {
        if (((BaseMvpListFragment) this).e == 1) {
            this.f.clear();
        }
        getMvpPresenter().getTagVideoRoomList(this.g, ((BaseMvpListFragment) this).e);
        this.j = true;
    }

    public final void f7(Function2 function2) {
        this.i = function2;
    }

    public final boolean m2() {
        LiveStreamByTagAdapter liveStreamByTagAdapter;
        return !((BaseMvpFragment) this).isCreateView || (liveStreamByTagAdapter = ((BaseMvpListFragment) this).c) == null || liveStreamByTagAdapter.getData().isEmpty() || ((BaseMvpListFragment) this).b.computeVerticalScrollOffset() == 0;
    }

    public final void onDestroyView() {
        this.h = false;
        this.j = false;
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
        S6(getString(R.string.has_no_room), R.mipmap.icon_yu_chat_list_empty2, arrayList);
        this.j = false;
    }

    public final void onInitArguments(Bundle bundle) {
        this.g = bundle != null ? bundle.getInt("TAG_ID", 0) : 0;
        if (bundle != null) {
            bundle.getString("tagName");
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        String str;
        if (b7() || (homeRoom = (HomeRoom) ((BaseMvpListFragment) this).c.getData().get(i)) == null) {
            return;
        }
        int roomType = homeRoom.getRoomType();
        int i2 = this.g;
        if (i2 == 10) {
            str = FirebaseEventId.click_stream_access_room;
        } else if (i2 == 13) {
            str = FirebaseEventId.click_new_access_room;
        } else if (i2 != 20) {
            str = UiStateKt.toastDefault;
            if (i2 == 22 && roomType == 3) {
                str = FirebaseEventId.Home_click_Party_tab_enter_voice_room;
            }
        } else {
            str = FirebaseEventId.click_game_access_room;
        }
        if (str.length() > 0) {
            FirebaseStatisticManager.onFirebaseEvent(str);
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        List data = ((BaseMvpListFragment) this).c.getData();
        data.getClass();
        long uid = homeRoom.getUid();
        int i3 = ((RoomInfo) homeRoom).tagId;
        String resources_type_tag = RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_TAG();
        Bundle bundleF = gs7.f(i3, "tagId");
        Unit unit = Unit.a;
        mxa.h(contextRequireContext, data, uid, resources_type_tag, bundleF);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.h) {
            return;
        }
        this.h = true;
        if (((BaseMvpListFragment) this).e == 1) {
            this.f.clear();
        }
        getMvpPresenter().getTagVideoRoomList(this.g, ((BaseMvpListFragment) this).e);
        this.j = true;
    }

    public final void y6() {
        ((BaseMvpListFragment) this).b.smoothScrollToPosition(0);
    }
}