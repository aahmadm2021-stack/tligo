package com.wooya.mobile.ui.home.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.home.adpater.LivePagerAttentionAdapter;
import defpackage.mxa;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@ev2(HomePresenter.class)
public final class AttentionRoomActivity extends BaseMvpListActivity<LivePagerAttentionAdapter, IHomeView, HomePresenter> implements IHomeView {
    public static final /* synthetic */ int i = 0;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        LivePagerAttentionAdapter livePagerAttentionAdapter = new LivePagerAttentionAdapter();
        livePagerAttentionAdapter.setOnItemClickListener(this);
        return livePagerAttentionAdapter;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final RecyclerView.LayoutManager G1() {
        return new NoBugGridLayoutManager(this, 3);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L0() {
        this.h.addItemDecoration(new SpacingDecoration(getResources().getDimensionPixelOffset(R.dimen.dp_10), getResources().getDimensionPixelOffset(R.dimen.dp_10), false));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().getLiveRoomAttentionByUid(this.e, 20);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        showLoading(0, 0);
        getMvpPresenter().getLiveRoomAttentionByUid(this.e, 20);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.h.setPadding(getResources().getDimensionPixelOffset(R.dimen.dp_14), 0, getResources().getDimensionPixelOffset(R.dimen.dp_14), 0);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        List data;
        wt6.F("AttentionRoomActivity", ric.b(i2, "AttentionRoomActivity onItemClick "), new long[]{703});
        Object objN = (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) ? null : CollectionsKt.N(i2, data);
        HomeRoom homeRoom = objN instanceof HomeRoom ? (HomeRoom) objN : null;
        if (homeRoom == null) {
            return;
        }
        List data2 = baseQuickAdapter.getData();
        data2.getClass();
        mxa.h(this, data2, homeRoom.getUid(), RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_ATTENTION(), null);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.my_follow_anchors);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}