package com.wooya.mobile.ui.home.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.ui.home.fragment.country.ContinentsDetailInfoFragment;
import defpackage.p47;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(HomePresenter.class)
public final class RoomCountryListDialog extends BaseMvpStatusDialogFragment<IHomeView, HomePresenter> implements IHomeView, wva {
    public final WeakReferenceDelegate a = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] c = {new MutablePropertyReference1Impl(RoomCountryListDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/ui/home/dialog/RoomContinentsListDialogDelegate;", 0)};
    public static final s6a b = new s6a(2);

    public final void F3(CountryInfo countryInfo) {
        wva wvaVar = (wva) this.a.getValue(this, c[0]);
        if (wvaVar != null) {
            wvaVar.F3(countryInfo);
        }
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        ArrayList arrayList;
        view.getClass();
        Bundle arguments = getArguments();
        if (arguments == null || (arrayList = arguments.getParcelableArrayList("data")) == null) {
            arrayList = new ArrayList();
        }
        ContinentsDetailInfoFragment.j.getClass();
        ContinentsDetailInfoFragment continentsDetailInfoFragmentC = c42.C(UiStateKt.toastDefault, arrayList);
        continentsDetailInfoFragmentC.f.setValue(continentsDetailInfoFragmentC, ContinentsDetailInfoFragment.k[0], this);
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        aVar.e(R.id.flBody, continentsDetailInfoFragmentC, (String) null);
        aVar.i(true, true);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        p47 p47VarBind = p47.bind(layoutInflater.inflate(R.layout.layout_dialog_room_country, viewGroup, false));
        p47VarBind.getClass();
        FrameLayout frameLayout = p47VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_room_country;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        WindowManager.LayoutParams attributes;
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.dimAmount = 0.3f;
        }
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onLoadData() {
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setOnClickListener() {
    }
}