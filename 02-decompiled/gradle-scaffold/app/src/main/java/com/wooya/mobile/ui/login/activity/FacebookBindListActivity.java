package com.wooya.mobile.ui.login.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.initial.FbBindInfo;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.presenter.login.ILoginMvpView;
import com.wooya.mobile.presenter.login.LoginPresenter;
import com.wooya.mobile.ui.login.adapter.FacebookBindListAdapter;
import com.wooya.mobile.ui.me.wallet.activity.BinderPhoneActivity;
import java.util.List;
import kotlin.Metadata;

@ev2(LoginPresenter.class)
public final class FacebookBindListActivity extends BaseMvpListActivity<FacebookBindListAdapter, ILoginMvpView, LoginPresenter> implements ILoginMvpView {
    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new FacebookBindListAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        this.c.setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void R0(AppToolBar appToolBar) {
        appToolBar.getClass();
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().requestFacebookBindList();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().requestFacebookBindList();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    public final void onGetFacebookBindInfoResult(List list) {
        d1(list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        FbBindInfo fbBindInfo;
        List data = this.c.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (fbBindInfo = (FbBindInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.login_text_view) {
            startActivity(new Intent(this, PasswordLoginActivity.class));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.bind_phone_text_view) {
            long uid = fbBindInfo.getUid();
            Intent intent = new Intent(this, BinderPhoneActivity.class);
            intent.putExtra("CHECK_LOGIN_STATE", false);
            intent.putExtra("MODIFY_UID", uid);
            startActivity(intent);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.facebook_account);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_facebook_bind_list;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}