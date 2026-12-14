package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.user.bean.history.WatchHistoryInfo;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.adapter.WatchLiveAdapter;
import defpackage.b2a;
import defpackage.fxd;
import defpackage.gs7;
import defpackage.mxa;
import defpackage.uje;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;

@ev2(MinePresenter.class)
public final class WatchLiveListActivity extends BaseMvpListActivity<WatchLiveAdapter, c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int i = 0;

    public final void A0() {
        this.e = 1;
        this.g.setRightTitleBtnVisibility(8);
        b1(getString(R.string.empty_watch_history_list_tip), 0, EmptyList.INSTANCE);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new WatchLiveAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L0() {
        RecyclerView recyclerView = this.h;
        b2a b2aVar = new b2a(new rkc(this, 24));
        b2aVar.b = n10.I(this, 50.0f);
        b2aVar.c = !iff.Q(this);
        recyclerView.addItemDecoration(b2aVar);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        this.c.setOnItemClickListener(this);
        this.c.setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void R0(AppToolBar appToolBar) {
        appToolBar.getClass();
        appToolBar.setRightBtnTitle(getString(R.string.clear_watch_live_history));
        appToolBar.setRightBtnTitleColor(getColor(R.color.color_ffff5e54));
        appToolBar.setOnRightTitleClickListener(new uje(this));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().o(this.e);
    }

    public final void f4(WatchHistoryInfo watchHistoryInfo, int i2) {
        WatchHistoryInfo watchHistoryInfo2;
        WatchLiveAdapter watchLiveAdapter = this.c;
        watchLiveAdapter.getClass();
        List data = watchLiveAdapter.getData();
        if (i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (watchHistoryInfo2 = (WatchHistoryInfo) data.get(i2)) == null) {
            return;
        }
        WatchHistoryInfo watchHistoryInfo3 = watchHistoryInfo.getUid() == watchHistoryInfo2.getUid() ? watchHistoryInfo2 : null;
        if (watchHistoryInfo3 != null) {
            watchHistoryInfo3.setFollow(watchHistoryInfo.isFollow());
            Unit unit = Unit.a;
            watchLiveAdapter.setData(i2, watchHistoryInfo3);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().o(this.e);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, final int i2) {
        final WatchHistoryInfo watchHistoryInfo;
        if (X0()) {
            return;
        }
        List data = this.c.getData();
        if (i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (watchHistoryInfo = (WatchHistoryInfo) data.get(i2)) == null) {
            return;
        }
        getDialogManager().p();
        final MinePresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        fxd fxdVar = mvpPresenter.a;
        long uid = watchHistoryInfo.getUid();
        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$praise$1
            public final void onFailure(int i3, String str) {
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    c66 mvpView = minePresenter.getMvpView();
                    mvpView.getClass();
                    gs7.c(mvpView, minePresenter).toast(str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                BranchTrackManager.createSubscribeEvent();
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    c66 mvpView = minePresenter.getMvpView();
                    mvpView.getClass();
                    mvpView.dismissDialog();
                    WatchHistoryInfo watchHistoryInfo2 = watchHistoryInfo;
                    watchHistoryInfo2.setFollow(!watchHistoryInfo2.isFollow());
                    c66 mvpView2 = minePresenter.getMvpView();
                    mvpView2.getClass();
                    mvpView2.f4(watchHistoryInfo2, i2);
                }
            }
        };
        Map defaultParams = fxdVar.getDefaultParams();
        defaultParams.put("type", String.valueOf(1));
        defaultParams.put("likedUid", String.valueOf(uid));
        fxdVar.postRequest(UriProvider.praise(), defaultParams, httpRequestCallBack);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        WatchHistoryInfo watchHistoryInfo;
        if (X0()) {
            return;
        }
        List data = this.c.getData();
        RoomInfo roomInfo = null;
        if (i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (watchHistoryInfo = (WatchHistoryInfo) data.get(i2)) == null) {
            return;
        }
        if (watchHistoryInfo.getItemType() != 0) {
            watchHistoryInfo = null;
        }
        if (watchHistoryInfo != null) {
            RoomInfo livingRoom = watchHistoryInfo.getLivingRoom();
            if (livingRoom != null) {
                if (livingRoom.getUid() > 0 && AvRoomDataManager.get().roomTypeValid(livingRoom.getType())) {
                    roomInfo = livingRoom;
                }
                if (roomInfo != null) {
                    mxa.o(this, roomInfo.getUid(), roomInfo.getType(), watchHistoryInfo.getAvatar(), 0, 112);
                    return;
                }
            }
            long uid = watchHistoryInfo.getUid();
            Intent intent = new Intent(this, UserInfoActivity.class);
            intent.putExtra("USER_ID", uid);
            startActivity(intent);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onReloadData() {
        getMvpPresenter().o(this.e);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.me_menu_history);
        string.getClass();
        return string;
    }

    public final void u(List list) {
        b1(getString(R.string.empty_watch_history_list_tip), 0, list);
        this.g.setRightTitleBtnVisibility(sxe.F(list) ? 0 : 8);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}