package com.wooya.mobile.ui.family;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.family.FamilyMemberBean;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.family.FamilyMemberManagerActivity;
import com.wooya.mobile.ui.family.adapter.FamilyMembersOpAdapter;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.cu4;
import defpackage.l56;
import defpackage.sq2;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

@ev2(FamilyPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 * Domain Role Signals: FamilyMemberBean, FamilyMemberManagerActivity, FamilyMembersOpAdapter, familyMemberManagerActivity, familyMembersOpAdapter, familyMemberBean
 * Key Role Branches:
 *   - L114 [Family / Club Role]: if (familyMemberBean == null) {
 *   - L268 [Family / Club Role]: if (familyMemberBean == null) {
 */
public final class FamilyMemberManagerActivity extends BaseMvpListActivity<FamilyMembersOpAdapter, l56, FamilyPresenter> implements l56 {
    public static final /* synthetic */ int k = 0;
    public final ta7 i;
    public final ta7 j;

    public FamilyMemberManagerActivity() {
        final int i = 0;
        this.i = kotlin.a.b(new Function0(this) { // from class: ys4
            public final /* synthetic */ FamilyMemberManagerActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                FamilyMemberManagerActivity familyMemberManagerActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = FamilyMemberManagerActivity.k;
                        return Long.valueOf(familyMemberManagerActivity.getIntent().getLongExtra("fId", 0L));
                    default:
                        int i4 = FamilyMemberManagerActivity.k;
                        return Integer.valueOf(familyMemberManagerActivity.getIntent().getIntExtra("myRole", 0));
                }
            }
        });
        final int i2 = 1;
        this.j = kotlin.a.b(new Function0(this) { // from class: ys4
            public final /* synthetic */ FamilyMemberManagerActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                FamilyMemberManagerActivity familyMemberManagerActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = FamilyMemberManagerActivity.k;
                        return Long.valueOf(familyMemberManagerActivity.getIntent().getLongExtra("fId", 0L));
                    default:
                        int i5 = FamilyMemberManagerActivity.k;
                        return Integer.valueOf(familyMemberManagerActivity.getIntent().getIntExtra("myRole", 0));
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        FamilyMembersOpAdapter familyMembersOpAdapter = new FamilyMembersOpAdapter(0, ((Number) this.j.getValue()).intValue());
        familyMembersOpAdapter.setOnItemClickListener(this);
        familyMembersOpAdapter.setOnItemChildClickListener(this);
        return familyMembersOpAdapter;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().j(this.e, v2());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        showLoading(0, 0);
        getMvpPresenter().j(this.e, v2());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getLifecycle().a(new cu4(new sq2(this, 24)));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        baseQuickAdapter.getClass();
        List data = baseQuickAdapter.getData();
        data.getClass();
        Object objN = CollectionsKt.N(i, data);
        final FamilyMemberBean familyMemberBean = objN instanceof FamilyMemberBean ? (FamilyMemberBean) objN : null;
        if (familyMemberBean == null) { // [ROLE: Family / Club Role]
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        final int i2 = 1;
        if (numValueOf != null && numValueOf.intValue() == R.id.btManagerRemove) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                final int i3 = 0;
                dialogManager.m(getString(R.string.family_manager_change_tip), true, new hm3(this) { // from class: xs4
                    public final /* synthetic */ FamilyMemberManagerActivity b;

                    {
                        this.b = this;
                    }

                    public final void onOk() {
                        int i4 = i3;
                        FamilyMemberBean familyMemberBean2 = familyMemberBean;
                        FamilyMemberManagerActivity familyMemberManagerActivity = this.b;
                        switch (i4) {
                            case 0:
                                int i5 = FamilyMemberManagerActivity.k;
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_on_remove_member_1680);
                                jm3 dialogManager2 = familyMemberManagerActivity.getDialogManager();
                                if (dialogManager2 != null) {
                                    dialogManager2.p();
                                }
                                familyMemberManagerActivity.getMvpPresenter().m(familyMemberManagerActivity.v2(), familyMemberBean2.getUid());
                                break;
                            default:
                                int i6 = FamilyMemberManagerActivity.k;
                                jm3 dialogManager3 = familyMemberManagerActivity.getDialogManager();
                                if (dialogManager3 != null) {
                                    dialogManager3.p();
                                }
                                final FamilyPresenter mvpPresenter = familyMemberManagerActivity.getMvpPresenter();
                                long jV2 = familyMemberManagerActivity.v2();
                                final long uid = familyMemberBean2.getUid();
                                rt4 rt4VarK = mvpPresenter.k();
                                HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.family.presenter.FamilyPresenter$kickOutFamily$1
                                    public final void onFailure(int i7, String str) {
                                        SingleToastUtil.showToast(str);
                                    }

                                    public final void onFinish() {
                                        l56 l56Var = (l56) mvpPresenter.getMvpView();
                                        if (l56Var != null) {
                                            l56Var.dismissDialog();
                                        }
                                    }

                                    public final void onSuccess(String str, Object obj) {
                                        l56 l56Var = (l56) mvpPresenter.getMvpView();
                                        if (l56Var != null) {
                                            l56Var.x(uid);
                                        }
                                        SingleToastUtil.showToast(R.string.op_success);
                                    }
                                };
                                rt4VarK.getClass();
                                Map defaultParams = rt4VarK.getDefaultParams();
                                defaultParams.put("familyTeamId", String.valueOf(jV2));
                                defaultParams.put("kickOutUid", String.valueOf(uid));
                                rt4VarK.postRequest(UriProvider.kickOutFamily(), defaultParams, httpRequestCallBack);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btRemove) {
            jm3 dialogManager2 = getDialogManager();
            if (dialogManager2 != null) {
                dialogManager2.m(getString(R.string.family_member_remove_tip), true, new hm3(this) { // from class: xs4
                    public final /* synthetic */ FamilyMemberManagerActivity b;

                    {
                        this.b = this;
                    }

                    public final void onOk() {
                        int i4 = i2;
                        FamilyMemberBean familyMemberBean2 = familyMemberBean;
                        FamilyMemberManagerActivity familyMemberManagerActivity = this.b;
                        switch (i4) {
                            case 0:
                                int i5 = FamilyMemberManagerActivity.k;
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_on_remove_member_1680);
                                jm3 dialogManager3 = familyMemberManagerActivity.getDialogManager();
                                if (dialogManager3 != null) {
                                    dialogManager3.p();
                                }
                                familyMemberManagerActivity.getMvpPresenter().m(familyMemberManagerActivity.v2(), familyMemberBean2.getUid());
                                break;
                            default:
                                int i6 = FamilyMemberManagerActivity.k;
                                jm3 dialogManager4 = familyMemberManagerActivity.getDialogManager();
                                if (dialogManager4 != null) {
                                    dialogManager4.p();
                                }
                                final FamilyPresenter mvpPresenter = familyMemberManagerActivity.getMvpPresenter();
                                long jV2 = familyMemberManagerActivity.v2();
                                final long uid = familyMemberBean2.getUid();
                                rt4 rt4VarK = mvpPresenter.k();
                                HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.family.presenter.FamilyPresenter$kickOutFamily$1
                                    public final void onFailure(int i7, String str) {
                                        SingleToastUtil.showToast(str);
                                    }

                                    public final void onFinish() {
                                        l56 l56Var = (l56) mvpPresenter.getMvpView();
                                        if (l56Var != null) {
                                            l56Var.dismissDialog();
                                        }
                                    }

                                    public final void onSuccess(String str, Object obj) {
                                        l56 l56Var = (l56) mvpPresenter.getMvpView();
                                        if (l56Var != null) {
                                            l56Var.x(uid);
                                        }
                                        SingleToastUtil.showToast(R.string.op_success);
                                    }
                                };
                                rt4VarK.getClass();
                                Map defaultParams = rt4VarK.getDefaultParams();
                                defaultParams.put("familyTeamId", String.valueOf(jV2));
                                defaultParams.put("kickOutUid", String.valueOf(uid));
                                rt4VarK.postRequest(UriProvider.kickOutFamily(), defaultParams, httpRequestCallBack);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btLeaderChange) {
            Intent intentPutExtra = new Intent(this, FamilyLeaderChangeActivity.class).putExtra("fId", v2());
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        baseQuickAdapter.getClass();
        List data = baseQuickAdapter.getData();
        data.getClass();
        Object objN = CollectionsKt.N(i, data);
        FamilyMemberBean familyMemberBean = objN instanceof FamilyMemberBean ? (FamilyMemberBean) objN : null;
        if (familyMemberBean == null) { // [ROLE: Family / Club Role]
            return;
        }
        long uid = familyMemberBean.getUid();
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", uid);
        startActivity(intent);
    }

    @Override // defpackage.l56
    public final void q6(List list) {
        d1(list);
    }

    @Override // defpackage.l56
    public final void r(long j) {
        ((FamilyMembersOpAdapter) this.c).f(j);
        AppViewModel.Companion.get().updateFamily(((Number) this.j.getValue()).intValue());
        if (j == fo2.c(IAuthCore.class).getCurrentUid()) {
            finish();
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.family_more_member_manager);
        string.getClass();
        return string;
    }

    public final long v2() {
        return ((Number) this.i.getValue()).longValue();
    }

    @Override // defpackage.l56
    public final void x(long j) {
        ((FamilyMembersOpAdapter) this.c).e(j);
        AppViewModel.Companion.get().updateFamily(((Number) this.j.getValue()).intValue());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}