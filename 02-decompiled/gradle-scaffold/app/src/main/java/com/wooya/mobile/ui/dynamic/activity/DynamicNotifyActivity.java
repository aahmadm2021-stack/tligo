package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.dynamic.DynamicNotifyBean;
import com.tongdaxing.xchat_core.dynamic.DynamicNotifyListResponseBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.club.activity.DynamicClubMembersActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicNotifyActivity;
import com.wooya.mobile.ui.dynamic.adapter.DynamicNotifyAdapter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.cq3;
import defpackage.j56;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

@ev2(DynamicPresenter.class)
public final class DynamicNotifyActivity extends BaseMvpListActivity<DynamicNotifyAdapter, j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int j = 0;
    public long i;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        DynamicNotifyAdapter dynamicNotifyAdapter = new DynamicNotifyAdapter();
        dynamicNotifyAdapter.setOnItemClickListener(new cq3(7, dynamicNotifyAdapter, this));
        return dynamicNotifyAdapter;
    }

    @Override // defpackage.j56
    public final void J(DynamicClubBean dynamicClubBean) {
        int i = DynamicClubMembersActivity.i;
        Intent intent = new Intent(this, DynamicClubMembersActivity.class);
        intent.putExtra("clubData", dynamicClubBean);
        startActivity(intent);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void R1() {
        this.i = 0L;
        ((DynamicNotifyAdapter) this.c).removeAllFooterView();
        super.R1();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().z(this.i);
    }

    @Override // defpackage.j56
    public final void U5() {
        this.i = 0L;
        findViewById(R.id.tv_size).setText(getResources().getString(R.string.dynamic_my_count, new Object[]{"0"}));
        m2();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().z(this.i);
    }

    @Override // defpackage.j56
    public final void o5(DynamicNotifyListResponseBean dynamicNotifyListResponseBean) {
        List list;
        int i;
        List list2;
        List list3 = dynamicNotifyListResponseBean != null ? dynamicNotifyListResponseBean.getList() : null;
        if (list3 == null || list3.isEmpty()) {
            d1(new ArrayList());
            findViewById(R.id.tv_size).setText(getResources().getString(R.string.dynamic_my_count, new Object[]{"0"}));
            return;
        }
        if (dynamicNotifyListResponseBean != null && (list2 = dynamicNotifyListResponseBean.getList()) != null) {
            ArrayList arrayList = new ArrayList(z42.o(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((DynamicNotifyBean) it.next()).setReadEd(true);
                arrayList.add(Unit.a);
            }
        }
        if (dynamicNotifyListResponseBean != null && (list = dynamicNotifyListResponseBean.getList()) != null) {
            if (list.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = list.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (!((DynamicNotifyBean) it2.next()).getReadEd() && (i = i + 1) < 0) {
                        y42.m();
                        throw null;
                    }
                }
            }
            if (i <= 0 || i >= list.size()) {
                d1(list);
                this.i = dynamicNotifyListResponseBean.getLastId();
            } else {
                List listSubList = list.subList(0, i);
                d1(listSubList);
                ((DynamicNotifyAdapter) this.c).loadMoreEnd();
                if (((DynamicNotifyAdapter) this.c).getFooterLayoutCount() == 0) {
                    DynamicNotifyAdapter dynamicNotifyAdapter = (DynamicNotifyAdapter) this.c;
                    View viewInflate = View.inflate(this, R.layout.view_dynamic_notify_more, (ViewGroup) null);
                    viewInflate.setOnClickListener(new View.OnClickListener() { // from class: a84
                        public final void onClick(View view) {
                            int i2 = DynamicNotifyActivity.j;
                            DynamicNotifyActivity dynamicNotifyActivity = this.a;
                            ((DynamicNotifyAdapter) dynamicNotifyActivity.c).removeAllFooterView();
                            ((DynamicNotifyAdapter) dynamicNotifyActivity.c).loadMoreComplete();
                        }
                    });
                    dynamicNotifyAdapter.addFooterView(viewInflate);
                }
                this.i = ((DynamicNotifyBean) CollectionsKt.T(listSubList)).getId();
            }
        }
        TextView textViewFindViewById = findViewById(R.id.tv_size);
        Resources resources = getResources();
        dynamicNotifyListResponseBean.getClass();
        textViewFindViewById.setText(resources.getString(R.string.dynamic_my_count, new Object[]{String.valueOf(dynamicNotifyListResponseBean.getTotalCount())}));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: b84
            public final void onClick(View view) {
                int i = DynamicNotifyActivity.j;
                this.a.finish();
            }
        });
        findViewById(R.id.iv_delete).setOnClickListener(new View.OnClickListener() { // from class: c84
            public final void onClick(View view) {
                int i = DynamicNotifyActivity.j;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_notification_click_clear_v1_6_0_0);
                DynamicNotifyActivity dynamicNotifyActivity = this.a;
                dynamicNotifyActivity.getDialogManager().m(dynamicNotifyActivity.getResources().getString(R.string.dynamic_notify_delete_tip), true, new b63(dynamicNotifyActivity, 18));
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_dynamic_notify;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}