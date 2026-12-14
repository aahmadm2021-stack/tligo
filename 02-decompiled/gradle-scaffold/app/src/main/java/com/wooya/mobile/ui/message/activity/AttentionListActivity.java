package com.wooya.mobile.ui.message.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.user.bean.attention.AttentionInfo;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.presenter.message.MainMessagePresenter;
import com.wooya.mobile.presenter.message.MainMessageView;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.message.adapter.AttentionListAdapter;
import defpackage.mxa;
import java.util.List;

@ev2(MainMessagePresenter.class)
public class AttentionListActivity extends BaseMvpListActivity<AttentionListAdapter, MainMessageView, MainMessagePresenter> implements MainMessageView {
    public static final /* synthetic */ int i = 0;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new AttentionListAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((AttentionListAdapter) this.c).setOnItemClickListener(this);
        ((AttentionListAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void R0(AppToolBar appToolBar) {
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().getAttentionList(this.e);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().getAttentionList(this.e);
    }

    @Override // com.wooya.mobile.presenter.message.MainMessageView
    public final void onGetAttentionListResult(List list) {
        d1(list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        if (X0()) {
            return;
        }
        AttentionInfo attentionInfo = (AttentionInfo) ((AttentionListAdapter) this.c).getData().get(i2);
        if (90000000 == attentionInfo.getUid() || attentionInfo.getUserInRoom() == null) {
            return;
        }
        RoomInfo userInRoom = attentionInfo.getUserInRoom();
        mxa.f(this, userInRoom.getUid(), userInRoom.getType(), userInRoom.getAvatar(), RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_ATTENTION());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        if (X0()) {
            return;
        }
        long uid = ((AttentionInfo) ((AttentionListAdapter) this.c).getData().get(i2)).getUid();
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", uid);
        startActivity(intent);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        return getString(R.string.my_attention);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}