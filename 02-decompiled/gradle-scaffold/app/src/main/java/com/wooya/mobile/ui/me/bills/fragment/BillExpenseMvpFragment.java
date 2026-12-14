package com.wooya.mobile.ui.me.bills.fragment;

import com.wooya.mobile.R;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.bills.ExpendInfo;
import com.tongdaxing.xchat_core.bills.ExpendListInfo;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.me.bills.adapter.GiftExpendAdapter;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter;
import kotlin.Metadata;

@ev2(ChargePresenter.class)
public final class BillExpenseMvpFragment extends BillBaseMvpFragment<ExpendInfo, GiftExpendAdapter> {
    public final BaseQuickAdapter W6() {
        return new GiftExpendAdapter();
    }

    public final void Y(ExpendListInfo expendListInfo) {
        if (((BaseMvpListFragment) this).e == 1) {
            this.k.clear();
        }
        if (expendListInfo != null) {
            h7(expendListInfo.getDatePaySumMap());
            S6(getString(R.string.bill_no_data_text), 0, expendListInfo.getBillList());
        }
    }

    public final void c7() {
        getMvpPresenter().h(((BaseMvpListFragment) this).e, this.i);
    }

    public final void d7() {
        getMvpPresenter().h(((BaseMvpListFragment) this).e, this.i);
    }

    public final void onLazyLoadData() {
        getMvpPresenter().h(((BaseMvpListFragment) this).e, this.i);
    }
}