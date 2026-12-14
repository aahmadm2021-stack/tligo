package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.UriProvider;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.presenter.MinePresenter$medalRecordList$1;
import com.wooya.mobile.ui.me.user.adapter.MedalRecordListAdapter;
import defpackage.fxd;
import java.util.List;
import kotlin.Unit;

@ev2(MinePresenter.class)
public class MedalRecordListActivity extends BaseMvpListActivity<MedalRecordListAdapter, c66, MinePresenter> implements c66 {
    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new MedalRecordListAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((MedalRecordListAdapter) this.c).setOnItemClickListener(this);
        ((MedalRecordListAdapter) this.c).setOnItemChildClickListener(this);
    }

    public final void P(List list) {
        d1(list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void R0(AppToolBar appToolBar) {
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        MinePresenter mvpPresenter = getMvpPresenter();
        fxd fxdVar = mvpPresenter.a;
        MinePresenter$medalRecordList$1 minePresenter$medalRecordList$1 = new MinePresenter$medalRecordList$1(mvpPresenter);
        fxdVar.getRequest(UriProvider.getMedalRecordList(), fxdVar.getDefaultParams(), minePresenter$medalRecordList$1);
        Unit unit = Unit.a;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        MinePresenter mvpPresenter = getMvpPresenter();
        fxd fxdVar = mvpPresenter.a;
        MinePresenter$medalRecordList$1 minePresenter$medalRecordList$1 = new MinePresenter$medalRecordList$1(mvpPresenter);
        fxdVar.getRequest(UriProvider.getMedalRecordList(), fxdVar.getDefaultParams(), minePresenter$medalRecordList$1);
        Unit unit = Unit.a;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        X0();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        return getString(R.string.medal_record);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}