package com.wooya.mobile.ui.message.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.user.bean.attention.AttentionInfo;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.presenter.message.MainMessagePresenter;
import com.wooya.mobile.presenter.message.MainMessageView;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.message.adapter.FriendListAdapter;
import defpackage.mxa;
import java.util.List;

@ev2(MainMessagePresenter.class)
public class FriendListActivity extends BaseMvpListActivity<FriendListAdapter, MainMessageView, MainMessagePresenter> implements MainMessageView {
    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new FriendListAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((FriendListAdapter) this.c).setOnItemClickListener(this);
        ((FriendListAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void R0(AppToolBar appToolBar) {
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().getFriendList(this.e - 1);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().getFriendList(this.e - 1);
    }

    @Override // com.wooya.mobile.presenter.message.MainMessageView
    public final void onGetAttentionListResult(List list) {
        d1(list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (X0()) {
            return;
        }
        AttentionInfo attentionInfo = (AttentionInfo) ((FriendListAdapter) this.c).getData().get(i);
        if (90000000 == attentionInfo.getUid() || attentionInfo.getRoomDto() == null) {
            return;
        }
        RoomInfo roomDto = attentionInfo.getRoomDto();
        mxa.o(this, roomDto.getUid(), roomDto.getType(), roomDto.getAvatar(), 0, 112);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (X0()) {
            return;
        }
        long uid = ((AttentionInfo) ((FriendListAdapter) this.c).getData().get(i)).getUid();
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", uid);
        startActivity(intent);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        return getString(R.string.friend);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}