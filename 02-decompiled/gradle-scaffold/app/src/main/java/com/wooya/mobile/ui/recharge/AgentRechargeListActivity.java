package com.wooya.mobile.ui.recharge;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter;
import defpackage.gl;
import kotlin.Metadata;

@ev2(ChargePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Self / Owner View Signals: wallet
 * Domain Role Signals: AgentRechargeListActivity, AgentRechargeAdapter, agentRechargeAdapter
 */
public final class AgentRechargeListActivity extends BaseMvpListActivity<AgentRechargeAdapter, v46, ChargePresenter> implements v46 {
    public static final /* synthetic */ int j = 0;
    public String i = UiStateKt.toastDefault;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        AgentRechargeAdapter agentRechargeAdapter = new AgentRechargeAdapter();
        agentRechargeAdapter.setOnItemClickListener(new gl(this, agentRechargeAdapter));
        agentRechargeAdapter.setOnItemChildClickListener(new gl(this, agentRechargeAdapter));
        return agentRechargeAdapter;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void Q1(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("groupId")) == null) {
            stringExtra = UiStateKt.toastDefault;
        }
        this.i = stringExtra;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().e(this.e, this.i);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().e(this.e, this.i);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        return getString(R.string.agent_recharge_title);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}