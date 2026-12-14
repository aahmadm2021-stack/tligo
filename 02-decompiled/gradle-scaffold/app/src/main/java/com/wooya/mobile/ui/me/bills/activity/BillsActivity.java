package com.wooya.mobile.ui.me.bills.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.bills.fragment.BillDressMvpFragment;
import com.wooya.mobile.ui.me.bills.fragment.BillExpenseMvpFragment;
import com.wooya.mobile.ui.me.bills.fragment.BillGameMvpFragment;
import com.wooya.mobile.ui.me.bills.fragment.BillRechargeMvpFragment;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter;
import defpackage.ha;
import defpackage.iee;
import defpackage.ja;
import defpackage.lv0;
import defpackage.n82;
import defpackage.o82;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

@ev2(ChargePresenter.class)
public final class BillsActivity extends BaseMvpActivity<v46, ChargePresenter> implements v46, n82 {
    public static final /* synthetic */ int e = 0;
    public ja c;
    public final ta7 d = a.a(LazyThreadSafetyMode.NONE, new ha(this, 25));

    @Override // defpackage.n82
    public final void c(int i) {
        ja jaVar = this.c;
        if (jaVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jaVar.c.setCurrentItem(i);
        if (i == 3) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_mall_payout_v1480);
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ja jaVarInflate = ja.inflate(getLayoutInflater());
        jaVarInflate.getClass();
        this.c = jaVarInflate;
        setContentView(jaVarInflate.getRoot());
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new BillExpenseMvpFragment());
        arrayList.add(new BillRechargeMvpFragment());
        arrayList.add(new BillGameMvpFragment());
        arrayList.add(new BillDressMvpFragment());
        ArrayList arrayList2 = new ArrayList(4);
        arrayList2.add(new TabInfo(1, getString(R.string.bill_expenses_gift)));
        arrayList2.add(new TabInfo(2, getString(R.string.bill_charge_record)));
        arrayList2.add(new TabInfo(3, getString(R.string.bill_game_record)));
        arrayList2.add(new TabInfo(4, getString(R.string.bill_dress_other)));
        o82 o82Var = new o82((List) arrayList2);
        o82Var.l = this;
        o82Var.e = R.color.color_FA5D70;
        o82Var.j = 16;
        r82 r82Var = new r82(this);
        r82Var.setAdapter(o82Var);
        ja jaVar = this.c;
        if (jaVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jaVar.a.setNavigator(r82Var);
        r82Var.getTitleContainer().setShowDividers(2);
        ja jaVar2 = this.c;
        if (jaVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jaVar2.c.setAdapter(new lv0(getSupportFragmentManager(), (List) arrayList));
        ja jaVar3 = this.c;
        if (jaVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jaVar3.c.setOffscreenPageLimit(arrayList2.size());
        ja jaVar4 = this.c;
        if (jaVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        iee.a(jaVar4.a, jaVar4.c);
        ja jaVar5 = this.c;
        if (jaVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = jaVar5.b;
        appToolBar.getClass();
        back(appToolBar);
        ja jaVar6 = this.c;
        if (jaVar6 != null) {
            jaVar6.c.setCurrentItem(((Number) this.d.getValue()).intValue());
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}