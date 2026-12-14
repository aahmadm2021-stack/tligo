package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.attention.AttentionInfo;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.presenter.message.MainMessagePresenter;
import com.wooya.mobile.presenter.message.MainMessageView;
import com.wooya.mobile.ui.dynamic.activity.DynamicAtListActivity;
import com.wooya.mobile.ui.message.adapter.AttentionListAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

@ev2(MainMessagePresenter.class)
public final class DynamicAtListActivity extends BaseMvpListActivity<AttentionListAdapter, MainMessageView, MainMessagePresenter> implements MainMessageView {
    public static final /* synthetic */ int j = 0;
    public String i = UiStateKt.toastDefault;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new AttentionListAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        BaseQuickAdapter baseQuickAdapter = this.c;
        baseQuickAdapter.getClass();
        ((AttentionListAdapter) baseQuickAdapter).setOnItemClickListener(this);
        BaseQuickAdapter baseQuickAdapter2 = this.c;
        baseQuickAdapter2.getClass();
        ((AttentionListAdapter) baseQuickAdapter2).setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void R0(AppToolBar appToolBar) {
        appToolBar.getClass();
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        MainMessagePresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        mvpPresenter.getAttentionList(this.e, this.i);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        MainMessagePresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        mvpPresenter.getAttentionList(this.e, this.i);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        findViewById(R.id.tv_search).setOnClickListener(new View.OnClickListener() { // from class: n04
            public final void onClick(View view) {
                int i = DynamicAtListActivity.j;
                DynamicAtListActivity dynamicAtListActivity = this.a;
                dynamicAtListActivity.i = StringsKt.b0(dynamicAtListActivity.findViewById(R.id.et_search_input).getText().toString()).toString();
                dynamicAtListActivity.m2();
            }
        });
    }

    @Override // com.wooya.mobile.presenter.message.MainMessageView
    public final void onGetAttentionListResult(List list) {
        d1(list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AttentionListAdapter attentionListAdapter;
        List data;
        AttentionInfo attentionInfo;
        if (X0() || (attentionListAdapter = (AttentionListAdapter) this.c) == null || (data = attentionListAdapter.getData()) == null || (attentionInfo = (AttentionInfo) CollectionsKt.N(i, data)) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("RESULT_USER_NAME", attentionInfo.nick);
        intent.putExtra("RESULT_USER_ID", attentionInfo.uid);
        Unit unit = Unit.a;
        setResult(-1, intent);
        finish();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AttentionListAdapter attentionListAdapter;
        List data;
        AttentionInfo attentionInfo;
        if (X0() || (attentionListAdapter = (AttentionListAdapter) this.c) == null || (data = attentionListAdapter.getData()) == null || (attentionInfo = (AttentionInfo) CollectionsKt.N(i, data)) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("RESULT_USER_NAME", attentionInfo.nick);
        intent.putExtra("RESULT_USER_ID", attentionInfo.uid);
        Unit unit = Unit.a;
        setResult(-1, intent);
        finish();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.my_attention);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_dynamic_at;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}