package com.wooya.mobile.ui.active.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.active.adapter.ActivityUserListAdapter;
import com.wooya.mobile.ui.active.presenter.ActivityPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.j46;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@ev2(ActivityPresenter.class)
public final class ActivityListUserActivity extends BaseMvpListActivity<ActivityUserListAdapter, j46, ActivityPresenter> implements j46 {
    public static final /* synthetic */ int k = 0;
    public int i;
    public int j;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        ActivityUserListAdapter activityUserListAdapter = new ActivityUserListAdapter();
        activityUserListAdapter.setOnItemClickListener(this);
        return activityUserListAdapter;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final RecyclerView.LayoutManager G1() {
        return new NoBugGridLayoutManager(this, 2);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void Q1(Intent intent) {
        this.i = intent != null ? intent.getIntExtra("type", 0) : 0;
        this.j = intent != null ? intent.getIntExtra("id", 0) : 0;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        if (this.i == 0) {
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new ActivityListUserActivity$onLoadData$1(this, null), 1, (Object) null);
        } else {
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new ActivityListUserActivity$onLoadData$2(this, null), 1, (Object) null);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        showLoading(0, 0);
        if (this.i == 0) {
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new ActivityListUserActivity$refreshOrLoadMore$1(this, null), 1, (Object) null);
        } else {
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new ActivityListUserActivity$refreshOrLoadMore$2(this, null), 1, (Object) null);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.h.setPadding(getResources().getDimensionPixelOffset(R.dimen.dp_7), 0, getResources().getDimensionPixelOffset(R.dimen.dp_7), 0);
        this.g.setTitle(this.i == 0 ? getString(R.string.activity_detail_sub_num, new Object[]{"0"}) : getString(R.string.activity_detail_join_num, new Object[]{"0"}));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data;
        Object objN = (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) ? null : CollectionsKt.N(i, data);
        UserInfo userInfo = objN instanceof UserInfo ? (UserInfo) objN : null;
        if (userInfo == null) {
            return;
        }
        long j = userInfo.uid;
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", j);
        startActivity(intent);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L0() {
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}