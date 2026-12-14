package com.wooya.mobile.ui.home.fragment.live;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.home.adpater.LiveStreamByTagAdapter;
import defpackage.ao7;
import defpackage.ev2;
import defpackage.n10;
import defpackage.u56;
import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

@ev2(HomePresenter.class)
public final class LivePagerNationStreamFragment extends BaseMvpListFragment<LiveStreamByTagAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener, u56 {
    public final HashSet f = new HashSet();
    public CountryInfo g;
    public boolean h;
    public Function2 i;
    public boolean j;

    @Override // defpackage.u56
    public final void N4() {
        if (isAdded() && this.isCreateView && !this.j) {
            R1();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment
    public final BaseQuickAdapter W6() {
        return new LiveStreamByTagAdapter();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment
    public final void X6() {
        ((LiveStreamByTagAdapter) this.c).setOnItemClickListener(this);
        this.b.addOnScrollListener(new ao7(this));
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

    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment
    public final void c7() {
        d7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment
    public final void d7() {
        String countryShort;
        if (this.e == 1) {
            this.f.clear();
        }
        HomePresenter homePresenter = (HomePresenter) getMvpPresenter();
        int i = this.e;
        CountryInfo countryInfo = this.g;
        if (countryInfo == null || (countryShort = countryInfo.getCountryShort()) == null) {
            countryShort = "";
        }
        homePresenter.getCountryVideoRoom(i, countryShort);
        this.j = true;
    }

    @Override // defpackage.u56
    public final boolean m2() {
        BaseQuickAdapter baseQuickAdapter;
        return !isAdded() || !this.isCreateView || (baseQuickAdapter = this.c) == null || ((LiveStreamByTagAdapter) baseQuickAdapter).getData().isEmpty() || this.b.computeVerticalScrollOffset() == 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListFragment, com.wooya.mobile.base.fragment.BaseMvpFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws IllegalStateException, CompositeException, RuntimeException, IllegalArgumentException {
        this.h = false;
        this.j = false;
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.presenter.home.IHomeView
    public final void onGetCountryVideoRoomListResult(List list) throws IllegalStateException {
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
        S6(getString(R.string.no_user_living), R.mipmap.icon_yu_chat_list_empty2, arrayList);
        this.j = false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment
    public final void onInitArguments(Bundle bundle) {
        this.g = bundle != null ? (CountryInfo) bundle.getParcelable("NATION_COUNTRY") : null;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        String countryShort;
        if (b7() || (homeRoom = (HomeRoom) ((LiveStreamByTagAdapter) this.c).getData().get(i)) == null) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("click_nation_access_room");
        int roomType = homeRoom.getRoomType();
        if (roomType == 3) {
            FirebaseStatisticManager.onFirebaseEvent("Home_hot_enter_voice_room");
        } else if (roomType == 6) {
            FirebaseStatisticManager.onFirebaseEvent("Home_hot_enter_multi_video_room");
        } else if (roomType == 8) {
            FirebaseStatisticManager.onFirebaseEvent("Home_hot_enter_single_video_room");
        }
        Context context = this.mContext;
        context.getClass();
        List<HomeRoom> data = ((LiveStreamByTagAdapter) this.c).getData();
        data.getClass();
        long uid = homeRoom.getUid();
        CountryInfo countryInfo = homeRoom.getCountryInfo();
        if (countryInfo == null || (countryShort = countryInfo.getCountryShort()) == null) {
            countryShort = "";
        }
        mxa.j(context, data, uid, countryShort);
    }

    @Override // com.hule.core.mvp.base.AbstractMvpFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.h) {
            return;
        }
        this.h = true;
        d7();
    }

    @Override // defpackage.u56
    public final void y6() {
        if (isAdded() && this.isCreateView) {
            this.b.smoothScrollToPosition(0);
        }
    }
}