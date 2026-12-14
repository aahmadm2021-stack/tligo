package com.wooya.mobile.ui.club.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.basebean.ResponseListBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBlackMemberBean;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.club.adapter.DynamicClubUserBlackListAdapter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.cq3;
import defpackage.d24;
import defpackage.j56;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Room Moderator / Banned / Blacklisted, Family / Club Hierarchy (Leader vs Admin vs Member)
 */
public final class DynamicClubUserBlackListActivity extends BaseMvpListActivity<DynamicClubUserBlackListAdapter, j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int j = 0;
    public final ta7 i = kotlin.a.b(new d24(this, 0));

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        DynamicClubUserBlackListAdapter dynamicClubUserBlackListAdapter = new DynamicClubUserBlackListAdapter();
        dynamicClubUserBlackListAdapter.setOnItemChildClickListener(this);
        return dynamicClubUserBlackListAdapter;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        DynamicPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        mvpPresenter.l(this.e, ((Number) this.i.getValue()).longValue());
    }

    @Override // defpackage.j56
    public final void S4(long j2) {
        getDialogManager().b();
        DynamicClubUserBlackListAdapter dynamicClubUserBlackListAdapter = (DynamicClubUserBlackListAdapter) this.c;
        List data = dynamicClubUserBlackListAdapter.getData();
        data.getClass();
        Iterator it = data.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((DynamicClubBlackMemberBean) it.next()).getUid() == j2) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            dynamicClubUserBlackListAdapter.getData().remove(i);
            dynamicClubUserBlackListAdapter.notifyItemRemoved(i);
        }
        if (((DynamicClubUserBlackListAdapter) this.c).getData().isEmpty()) {
            d1(EmptyList.INSTANCE);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        DynamicPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        mvpPresenter.l(this.e, ((Number) this.i.getValue()).longValue());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data;
        DynamicClubBlackMemberBean dynamicClubBlackMemberBean;
        DynamicClubUserBlackListAdapter dynamicClubUserBlackListAdapter = (DynamicClubUserBlackListAdapter) this.c;
        if (dynamicClubUserBlackListAdapter == null || (data = dynamicClubUserBlackListAdapter.getData()) == null || (dynamicClubBlackMemberBean = (DynamicClubBlackMemberBean) CollectionsKt.N(i, data)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.ivAvatar) {
            long uid = dynamicClubBlackMemberBean.getUid();
            Intent intent = new Intent(this, UserInfoActivity.class);
            intent.putExtra("USER_ID", uid);
            startActivity(intent);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btRemove) {
            getDialogManager().m(getString(R.string.club_move_out_black_tip), true, new cq3(1, this, dynamicClubBlackMemberBean));
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        return getString(R.string.club_managers_black_item);
    }

    @Override // defpackage.j56
    public final void w(ResponseListBean responseListBean) {
        d1(responseListBean != null ? responseListBean.getList() : null);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}