package com.wooya.mobile.room.roomlevel.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.room.bean.SignUserBean;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.presenter.message.MainMessagePresenter;
import com.wooya.mobile.presenter.message.MainMessageView;
import com.wooya.mobile.room.roomlevel.adapter.RoomSignUserListAdapter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import java.util.List;

@ev2(MainMessagePresenter.class)
public class RoomSignUserActivity extends BaseMvpListActivity<RoomSignUserListAdapter, MainMessageView, MainMessagePresenter> implements MainMessageView {
    public static final /* synthetic */ int j = 0;
    public long i;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new RoomSignUserListAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((RoomSignUserListAdapter) this.c).setOnItemClickListener(this);
        ((RoomSignUserListAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void Q1(Intent intent) {
        this.i = getIntent().getLongExtra("roomId", 0L);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void R0(AppToolBar appToolBar) {
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().getRoomSignList(this.i, this.e);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().getRoomSignList(this.i, this.e);
    }

    @Override // com.wooya.mobile.presenter.message.MainMessageView
    public final void onGetRoomSignUserResult(List list) {
        d1(list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (X0()) {
            return;
        }
        long uid = ((SignUserBean) ((RoomSignUserListAdapter) this.c).getData().get(i)).getUid();
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", uid);
        startActivity(intent);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        return getString(R.string.room_card_has_sign_list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}