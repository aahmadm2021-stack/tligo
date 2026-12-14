package com.wooya.mobile.ui.me.bills.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.international.utils.a;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.bills.GameBillInfo;
import com.tongdaxing.xchat_core.game.DomiModularInfo;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.me.bills.adapter.RoomGameBillsAdapter;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter;
import defpackage.c21;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@ev2(ChargePresenter.class)
public final class BillGameMvpFragment extends BillBaseMvpFragment<GameBillInfo, RoomGameBillsAdapter> {
    public int n;

    public final BaseQuickAdapter W6() {
        return new RoomGameBillsAdapter();
    }

    public final void c7() {
        getMvpPresenter().g(((BaseMvpListFragment) this).e, this.n, this.i);
    }

    public final void d7() {
        getMvpPresenter().g(((BaseMvpListFragment) this).e, this.n, this.i);
    }

    @Override // com.wooya.mobile.ui.me.bills.fragment.BillBaseMvpFragment
    public final List f7() {
        Context appContext = BasicConfig.INSTANCE.getAppContext();
        appContext.getClass();
        if (StringUtils.isEmpty(n0f.n(appContext))) {
            a.d();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c21(0, R.string.bill_type_all, 0));
        List<DomiModularInfo> enableGameConfig = AppGlobalVariable.INSTANCE.getEnableGameConfig();
        if (enableGameConfig != null) {
            ArrayList arrayList2 = new ArrayList(z42.o(enableGameConfig, 10));
            for (DomiModularInfo domiModularInfo : enableGameConfig) {
                Integer gameMark = domiModularInfo.getGameMark();
                int iIntValue = gameMark != null ? gameMark.intValue() : 0;
                String gameName = domiModularInfo.getGameName();
                String iconUrl = domiModularInfo.getIconUrl();
                c21 c21Var = new c21();
                c21Var.a = iIntValue;
                c21Var.d = iconUrl;
                c21Var.e = gameName;
                arrayList2.add(Boolean.valueOf(arrayList.add(c21Var)));
            }
        }
        arrayList.add(new c21(-1, R.string.activity_title, R.mipmap.iv_bill_activity));
        arrayList.add(new c21(25, R.string.audio_pk_quiz, R.mipmap.iv_bill_pk_quiz));
        return arrayList;
    }

    @Override // com.wooya.mobile.ui.me.bills.fragment.BillBaseMvpFragment
    public final void g7(int i) {
        this.n = i;
        onReloadData();
    }

    public final void onLazyLoadData() {
        getMvpPresenter().g(((BaseMvpListFragment) this).e, this.n, this.i);
    }

    public final void x5(List list) {
        S6(getString(R.string.bill_no_data_text), 0, list);
    }
}