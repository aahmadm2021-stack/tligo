package com.wooya.mobile.ui.me.bills.fragment;

import com.wooya.mobile.R;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.bills.DressInfo;
import com.tongdaxing.xchat_core.bills.ExpendListInfo;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.me.bills.adapter.DressExpendAdapter;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter;
import kotlin.Metadata;

@ev2(ChargePresenter.class)
public final class BillDressMvpFragment extends BillBaseMvpFragment<DressInfo, DressExpendAdapter> {
    public final BaseQuickAdapter W6() {
        return new DressExpendAdapter();
    }

    public final void c7() {
        getMvpPresenter().f(((BaseMvpListFragment) this).e, this.i);
    }

    public final void d7() {
        getMvpPresenter().f(((BaseMvpListFragment) this).e, this.i);
    }

    public final void onLazyLoadData() {
        getMvpPresenter().f(((BaseMvpListFragment) this).e, this.i);
    }

    public final void y1(ExpendListInfo expendListInfo) {
        if (((BaseMvpListFragment) this).e == 1) {
            this.k.clear();
        }
        if (expendListInfo != null) {
            h7(expendListInfo.getDatePaySumMap());
            S6(getString(R.string.bill_no_data_text), 0, expendListInfo.getBillList());
        }
    }
}