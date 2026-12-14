package com.wooya.mobile.room.avroom.fragment.redpackage;

import com.wooya.mobile.R;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.presenter.redpackage.IRedPackageView;
import com.wooya.mobile.presenter.redpackage.RedPackagePresenter;
import com.wooya.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment;
import com.wooya.mobile.room.avroom.widget.redpackage.LuckyBagCountView;
import com.wooya.mobile.room.avroom.widget.redpackage.LuckyBagTypeView;
import defpackage.gs7;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(RedPackagePresenter.class)
public final class RoomLuckyBagFragment extends BaseMvpFragment<IRedPackageView, RedPackagePresenter> implements IRedPackageView {
    public LuckyBagTypeView a;
    public LuckyBagCountView b;
    public AppCompatTextView c;
    public AppCompatTextView d;
    public final WeakReferenceDelegate e = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] g = {new MutablePropertyReference1Impl(RoomLuckyBagFragment.class, "_roomDelegate", "get_roomDelegate()Lcom/wooya/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0)};
    public static final px9 f = new px9(3);

    public final int getRootLayoutId() {
        return R.layout.fragment_room_lucky_bag;
    }

    public final void initiate() {
        LuckyBagCountView luckyBagCountView = this.b;
        if (luckyBagCountView != null) {
            luckyBagCountView.setupLuckyBagTypeView(getMvpPresenter().getLuckyBagNum());
        }
        List<String> roomLuckyBagGolds = getMvpPresenter().getRoomLuckyBagGolds();
        LuckyBagTypeView luckyBagTypeView = this.a;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setupLuckyBagTypeView(roomLuckyBagGolds);
        }
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            Locale locale = Locale.US;
            String string = getString(R.string.tv_send_redpackage_handing_fee_tips);
            string.getClass();
            gs7.A(new Object[]{Integer.valueOf(getMvpPresenter().doCalculateHandingFee((String) roomLuckyBagGolds.get(0)))}, 1, locale, string, appCompatTextView);
        }
    }

    public final void onFindViews() {
        this.a = ((BaseMvpFragment) this).mView.findViewById(R.id.lucky_type_coins);
        this.b = ((BaseMvpFragment) this).mView.findViewById(R.id.lucky_type_quantity);
        this.d = ((BaseMvpFragment) this).mView.findViewById(R.id.tv_handing_fee);
        this.c = ((BaseMvpFragment) this).mView.findViewById(R.id.tv_send);
    }

    public final void onSetListener() {
        AppCompatTextView appCompatTextView = this.c;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: sza
                public final void onClick(View view) {
                    RoomLuckyBagFragment roomLuckyBagFragment = this.a;
                    WeakReferenceDelegate weakReferenceDelegate = roomLuckyBagFragment.e;
                    LuckyBagTypeView luckyBagTypeView = roomLuckyBagFragment.a;
                    String selectData = luckyBagTypeView != null ? luckyBagTypeView.getSelectData() : null;
                    LuckyBagCountView luckyBagCountView = roomLuckyBagFragment.b;
                    String selectData2 = luckyBagCountView != null ? luckyBagCountView.getSelectData() : null;
                    if (!StringUtils.isEmpty(selectData) && !StringUtils.isEmpty(selectData2)) {
                        rza rzaVar = (rza) weakReferenceDelegate.getValue(roomLuckyBagFragment, RoomLuckyBagFragment.g[0]);
                        if (rzaVar != null) {
                            rzaVar.t5(selectData, selectData2);
                            return;
                        }
                        return;
                    }
                    roomLuckyBagFragment.toast("Select Data Error, Please try again later !");
                    rza rzaVar2 = (rza) weakReferenceDelegate.getValue(roomLuckyBagFragment, RoomLuckyBagFragment.g[0]);
                    if (rzaVar2 != null) {
                        rzaVar2.t5(UiStateKt.toastDefault, UiStateKt.toastDefault);
                    }
                }
            });
        }
        LuckyBagTypeView luckyBagTypeView = this.a;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setOnItemSelectListener(new cu8(this, 20));
        }
    }
}