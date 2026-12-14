package com.wooya.mobile.ui.home.fragment.live;

import com.wooya.mobile.R;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.home.adpater.LiveStreamRecyclerAdapter;
import defpackage.e08;
import defpackage.e16;
import defpackage.ev2;
import defpackage.jo;
import defpackage.kx6;
import defpackage.n10;
import defpackage.u56;
import defpackage.zn7;
import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(HomePresenter.class)
public final class LivePagerMainStreamFragment extends BaseMvpListFragment<LiveStreamRecyclerAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener, u56 {
    public boolean h;
    public boolean i;
    public Function2 j;
    public static final /* synthetic */ kx6[] m = {new MutablePropertyReference1Impl(LivePagerMainStreamFragment.class, "_delegate", "get_delegate()Lcom/wooya/mobile/ui/home/fragment/live/HomePageLiveStreamFragmentDelegate;", 0)};
    public static final e08 l = new e08(13);
    public final HashSet f = new HashSet();
    public final WeakReferenceDelegate g = new WeakReferenceDelegate();
    public final jo k = new jo(this, 17);

    @Override // defpackage.u56
    public final void N4() {
        if (isAdded() && this.isCreateView && !this.i) {
            R1();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment, defpackage.l6b
    public final void R1() {
        e16 e16Var = (e16) this.g.getValue(this, m[0]);
        if (e16Var != null) {
            ((LivePagerFragment) e16Var).a7();
        }
        super.R1();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment
    public final BaseQuickAdapter W6() {
        return new LiveStreamRecyclerAdapter(getViewLifecycleOwner().getLifecycle());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment
    public final void X6() {
        ((LiveStreamRecyclerAdapter) this.c).setOnItemClickListener(this);
        this.b.addOnScrollListener(new zn7(this));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment
    public final RecyclerView.LayoutManager Z6() {
        Context context = this.mContext;
        context.getClass();
        return new NoBugGridLayoutManager(context, 2);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment
    public final void a7() {
        int I = n10.I(this.mContext, 7.0f);
        this.b.setPadding(I, 0, I, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment
    public final void c7() {
        if (this.e == 1) {
            this.f.clear();
        }
        e16 e16Var = (e16) this.g.getValue(this, m[0]);
        if (e16Var != null) {
            ((LivePagerFragment) e16Var).a7();
        }
        ((HomePresenter) getMvpPresenter()).getHomeVideoRoomList(this.e);
        this.i = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment
    public final void d7() {
        if (this.e == 1) {
            this.f.clear();
        }
        ((HomePresenter) getMvpPresenter()).getHomeVideoRoomList(this.e);
        this.i = true;
    }

    @Override // defpackage.u56
    public final boolean m2() {
        BaseQuickAdapter baseQuickAdapter;
        return !isAdded() || !this.isCreateView || (baseQuickAdapter = this.c) == null || ((LiveStreamRecyclerAdapter) baseQuickAdapter).getData().isEmpty() || this.b.computeVerticalScrollOffset() == 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment, com.wooya.mobile.base.fragment.BaseMvpFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws IllegalStateException, CompositeException, RuntimeException, IllegalArgumentException {
        this.h = false;
        this.i = false;
        AppGlobalVariable.INSTANCE.removeLoadHomeDataCb(this.k);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        LiveStreamRecyclerAdapter liveStreamRecyclerAdapter = (LiveStreamRecyclerAdapter) this.c;
        liveStreamRecyclerAdapter.b = z;
        if (z) {
            liveStreamRecyclerAdapter.f();
        } else {
            liveStreamRecyclerAdapter.k();
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        List data = ((LiveStreamRecyclerAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        HomeRoom homeRoom2 = homeRoom.itemType == 0 ? homeRoom : null;
        if (homeRoom2 != null) {
            FirebaseStatisticManager.onFirebaseEvent("click_popular_access_room");
            int roomType = homeRoom2.getRoomType();
            if (roomType == 3) {
                FirebaseStatisticManager.onFirebaseEvent("Home_hot_enter_voice_room");
            } else if (roomType == 6) {
                FirebaseStatisticManager.onFirebaseEvent("Home_hot_enter_multi_video_room");
            } else if (roomType == 8) {
                FirebaseStatisticManager.onFirebaseEvent("Home_hot_enter_single_video_room");
            }
            Context context = this.mContext;
            context.getClass();
            List<T> data2 = ((LiveStreamRecyclerAdapter) this.c).getData();
            data2.getClass();
            mxa.i(context, data2, homeRoom2.getUid(), RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_MAIN());
        }
    }

    @Override // com.wooya.mobile.presenter.home.IHomeView
    public final void onLiveVideoRoomSucceed(List list) throws IllegalStateException {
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
        this.i = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hule.core.mvp.base.AbstractMvpFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.h) {
            return;
        }
        this.h = true;
        if (this.e == 1) {
            this.f.clear();
        }
        e16 e16Var = (e16) this.g.getValue(this, m[0]);
        if (e16Var != null) {
            ((LivePagerFragment) e16Var).a7();
        }
        FirebaseStatisticManager.onFirebaseEvent("access_homepage");
        if (!AppGlobalVariable.INSTANCE.addLoadHomeDataCb(this.k)) {
            ((HomePresenter) getMvpPresenter()).getHomeVideoRoomList(this.e);
        }
        this.i = true;
    }

    @Override // defpackage.u56
    public final void y6() {
        if (isAdded() && this.isCreateView) {
            this.b.smoothScrollToPosition(0);
        }
    }
}