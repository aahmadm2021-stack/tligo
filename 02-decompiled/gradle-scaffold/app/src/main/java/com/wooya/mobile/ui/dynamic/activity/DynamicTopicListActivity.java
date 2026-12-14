package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.dynamic.DynamicRecentTopicBean;
import com.tongdaxing.xchat_core.dynamic.DynamicRecentTopicListBean;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicTopicListActivity;
import com.wooya.mobile.ui.dynamic.adapter.DynamicHotTopicAdapter2;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicListTopicRecentlyAll$1;
import defpackage.j56;
import kotlin.Metadata;

@ev2(DynamicPresenter.class)
public final class DynamicTopicListActivity extends BaseMvpListActivity<DynamicHotTopicAdapter2, j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int j = 0;
    public long i;

    @Override // defpackage.j56
    public final void B(DynamicRecentTopicListBean dynamicRecentTopicListBean) {
        this.i = dynamicRecentTopicListBean.getLastId();
        d1(dynamicRecentTopicListBean.getTopicInfoDTOList());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        DynamicHotTopicAdapter2 dynamicHotTopicAdapter2 = new DynamicHotTopicAdapter2();
        dynamicHotTopicAdapter2.setOnItemClickListener(this);
        return dynamicHotTopicAdapter2;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void R1() {
        this.i = 0L;
        super.R1();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        DynamicPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.a.g(this.i, 3, new DynamicPresenter$getDynamicListTopicRecentlyAll$1(mvpPresenter));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        DynamicPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.a.g(this.i, 3, new DynamicPresenter$getDynamicListTopicRecentlyAll$1(mvpPresenter));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: s94
            public final void onClick(View view) {
                int i = DynamicTopicListActivity.j;
                this.a.finish();
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Object item = baseQuickAdapter != null ? baseQuickAdapter.getItem(i) : null;
        item.getClass();
        DynamicRecentTopicBean dynamicRecentTopicBean = (DynamicRecentTopicBean) item;
        long id = dynamicRecentTopicBean.getId();
        String name = dynamicRecentTopicBean.getName();
        Intent intent = new Intent(this, DynamicTopicActivity.class);
        intent.putExtra("id", id);
        intent.putExtra("topic", name);
        startActivity(intent);
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.ClickListTopics_1730);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_dynamic_topic_list;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}