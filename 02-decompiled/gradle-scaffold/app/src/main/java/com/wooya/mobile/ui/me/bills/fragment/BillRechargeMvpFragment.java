package com.wooya.mobile.ui.me.bills.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.bills.ExpendInfo;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.me.bills.adapter.ChargeBillsAdapter;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter;
import defpackage.c21;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@ev2(ChargePresenter.class)
public final class BillRechargeMvpFragment extends BillBaseMvpFragment<ExpendInfo, ChargeBillsAdapter> {
    public int n;

    public final BaseQuickAdapter W6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new ChargeBillsAdapter(context);
    }

    public final void c7() {
        getMvpPresenter().d(((BaseMvpListFragment) this).e, this.n, this.i);
    }

    public final void d7() {
        getMvpPresenter().d(((BaseMvpListFragment) this).e, this.n, this.i);
    }

    public final void e6(List list) {
        S6(getString(R.string.bill_no_data_text), 0, list);
    }

    @Override // com.wooya.mobile.ui.me.bills.fragment.BillBaseMvpFragment
    public final List f7() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c21(0, R.string.bill_type_all, 0));
        arrayList.add(new c21(1, R.string.bill_type_official, 0));
        arrayList.add(new c21(2, R.string.bill_type_recharge, 0));
        arrayList.add(new c21(3, R.string.bill_type_agent_recharge, 0));
        arrayList.add(new c21(4, R.string.bill_type_agent_lucky_gift, 0));
        arrayList.add(new c21(5, R.string.bill_type_rebate, 0));
        arrayList.add(new c21(6, R.string.bill_type_pk, 0));
        arrayList.add(new c21(8, R.string.blessing_gift, 0));
        arrayList.add(new c21(9, R.string.activity_recharge, 0));
        return arrayList;
    }

    @Override // com.wooya.mobile.ui.me.bills.fragment.BillBaseMvpFragment
    public final void g7(int i) {
        this.n = i;
        onReloadData();
    }

    public final void onLazyLoadData() {
        getMvpPresenter().d(((BaseMvpListFragment) this).e, this.n, this.i);
    }
}