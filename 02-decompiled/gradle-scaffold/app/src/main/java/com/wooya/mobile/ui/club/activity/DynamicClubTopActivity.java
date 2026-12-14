package com.wooya.mobile.ui.club.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.transition.Explode;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubListBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.club.activity.DynamicClubTopActivity;
import com.wooya.mobile.ui.club.adapter.DynamicClubTopListAdapter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.j56;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

@ev2(DynamicPresenter.class)
public final class DynamicClubTopActivity extends BaseMvpListActivity<DynamicClubTopListAdapter, j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int i = 0;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        DynamicClubTopListAdapter dynamicClubTopListAdapter = new DynamicClubTopListAdapter();
        dynamicClubTopListAdapter.setOnItemClickListener(this);
        dynamicClubTopListAdapter.setOnItemChildClickListener(this);
        return dynamicClubTopListAdapter;
    }

    @Override // defpackage.j56
    public final void J0(DynamicClubListBean dynamicClubListBean) {
        d1(dynamicClubListBean != null ? dynamicClubListBean.getList() : null);
    }

    @Override // defpackage.j56
    public final void O1(long j) {
        DynamicClubTopListAdapter dynamicClubTopListAdapter = (DynamicClubTopListAdapter) this.c;
        if (dynamicClubTopListAdapter != null) {
            List data = dynamicClubTopListAdapter.getData();
            data.getClass();
            int i2 = 0;
            for (Object obj : data) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    y42.n();
                    throw null;
                }
                DynamicClubBean dynamicClubBean = (DynamicClubBean) obj;
                if (dynamicClubBean.getClubId() == j) {
                    dynamicClubBean.setRoleType(0);
                    dynamicClubTopListAdapter.notifyItemChanged(i2);
                }
                i2 = i3;
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        DynamicPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        mvpPresenter.p(this.e);
    }

    @Override // defpackage.j56
    public final void getDynamicClubJoinSuccess(long j) {
        DynamicClubTopListAdapter dynamicClubTopListAdapter = (DynamicClubTopListAdapter) this.c;
        if (dynamicClubTopListAdapter != null) {
            List data = dynamicClubTopListAdapter.getData();
            data.getClass();
            int i2 = 0;
            for (Object obj : data) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    y42.n();
                    throw null;
                }
                DynamicClubBean dynamicClubBean = (DynamicClubBean) obj;
                if (dynamicClubBean.getClubId() == j) {
                    dynamicClubBean.setRoleType(3);
                    dynamicClubTopListAdapter.notifyItemChanged(i2);
                }
                i2 = i3;
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        DynamicPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        mvpPresenter.p(this.e);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        getWindow().setExitTransition(new Explode());
        super.onCreate(bundle);
        final int i2 = 0;
        CommonViewExtKt.setOneClickListener(findViewById(R.id.iv_back), new Function1(this) { // from class: c24
            public final /* synthetic */ DynamicClubTopActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i2;
                DynamicClubTopActivity dynamicClubTopActivity = this.b;
                View view = (View) obj;
                switch (i3) {
                    case 0:
                        int i4 = DynamicClubTopActivity.i;
                        view.getClass();
                        dynamicClubTopActivity.finish();
                        break;
                    default:
                        int i5 = DynamicClubTopActivity.i;
                        view.getClass();
                        dynamicClubTopActivity.getDialogManager().o(dynamicClubTopActivity.getString(R.string.club_top_tip_title), dynamicClubTopActivity.getString(R.string.club_top_tip_content), dynamicClubTopActivity.getString(R.string.confirm), true, new d63(25));
                        break;
                }
                return Unit.a;
            }
        });
        final int i3 = 1;
        CommonViewExtKt.setOneClickListener(findViewById(R.id.ivHelp), new Function1(this) { // from class: c24
            public final /* synthetic */ DynamicClubTopActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i4 = i3;
                DynamicClubTopActivity dynamicClubTopActivity = this.b;
                View view = (View) obj;
                switch (i4) {
                    case 0:
                        int i5 = DynamicClubTopActivity.i;
                        view.getClass();
                        dynamicClubTopActivity.finish();
                        break;
                    default:
                        int i6 = DynamicClubTopActivity.i;
                        view.getClass();
                        dynamicClubTopActivity.getDialogManager().o(dynamicClubTopActivity.getString(R.string.club_top_tip_title), dynamicClubTopActivity.getString(R.string.club_top_tip_content), dynamicClubTopActivity.getString(R.string.confirm), true, new d63(25));
                        break;
                }
                return Unit.a;
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        DynamicClubTopListAdapter dynamicClubTopListAdapter;
        List data;
        DynamicClubBean dynamicClubBean;
        if (X0() || (dynamicClubTopListAdapter = (DynamicClubTopListAdapter) this.c) == null || (data = dynamicClubTopListAdapter.getData()) == null || (dynamicClubBean = (DynamicClubBean) CollectionsKt.N(i2, data)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.ivJoin) {
            if (dynamicClubBean.getRoleType() == 0) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Popular_Circle_List_Join_Club_1700);
                jm3 dialogManager = getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                getMvpPresenter().A(dynamicClubBean);
                return;
            }
            if (dynamicClubBean.getRoleType() == 3) {
                jm3 dialogManager2 = getDialogManager();
                if (dialogManager2 != null) {
                    dialogManager2.p();
                }
                getMvpPresenter().k(dynamicClubBean);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Popular_Circle_List_Exit_Circle_1700);
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        DynamicClubTopListAdapter dynamicClubTopListAdapter;
        List data;
        DynamicClubBean dynamicClubBean;
        if (X0() || (dynamicClubTopListAdapter = (DynamicClubTopListAdapter) this.c) == null || (data = dynamicClubTopListAdapter.getData()) == null || (dynamicClubBean = (DynamicClubBean) CollectionsKt.N(i2, data)) == null) {
            return;
        }
        View viewFindViewById = view != null ? view.findViewById(R.id.ivAvatar) : null;
        View viewFindViewById2 = view != null ? view.findViewById(R.id.tvTitle) : null;
        if (viewFindViewById != null) {
            int i3 = DynamicClubDetailActivity.n;
            viewFindViewById.setTransitionName("CLUB_AVATAR_SHARE_VIEW_NAME");
        }
        if (viewFindViewById2 != null) {
            int i4 = DynamicClubDetailActivity.n;
            viewFindViewById2.setTransitionName("CLUB_NAME_SHARE_VIEW_NAME");
        }
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Popular_Club_Club_Homepage_1700);
        int i5 = DynamicClubDetailActivity.n;
        ArrayList arrayList = com.wooya.mobile.ui.dynamic.utils.a.c;
        Object obj = arrayList.get(i2 % arrayList.size());
        obj.getClass();
        c42.D(this, dynamicClubBean, ((int[]) obj)[1], new View[]{viewFindViewById, viewFindViewById2});
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_dynamic_club_top;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}