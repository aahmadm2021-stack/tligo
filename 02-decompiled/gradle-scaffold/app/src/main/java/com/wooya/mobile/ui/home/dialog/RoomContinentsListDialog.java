package com.wooya.mobile.ui.home.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import androidx.viewpager.widget.ViewPager;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.ContinentsInfo;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.ui.home.dialog.RoomContinentsListDialog;
import com.wooya.mobile.ui.home.fragment.country.ContinentsDetailInfoFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import com.wooya.mobile.ui.widget.viewpager.RtlViewPagerFixed;
import defpackage.cva;
import defpackage.hn2;
import defpackage.iee;
import defpackage.n82;
import defpackage.o47;
import defpackage.o82;
import defpackage.uva;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(HomePresenter.class)
public final class RoomContinentsListDialog extends BaseMvpStatusDialogFragment<IHomeView, HomePresenter> implements IHomeView, n82, wva {
    public final ta7 a;
    public final ta7 b;
    public final WeakReferenceDelegate c;
    public o47 d;
    public final ta7 e;
    public final ta7 f;
    public static final /* synthetic */ kx6[] h = {new MutablePropertyReference1Impl(RoomContinentsListDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/ui/home/dialog/RoomContinentsListDialogDelegate;", 0)};
    public static final r6a g = new r6a(2);

    public RoomContinentsListDialog() {
        cva cvaVar = new cva(2);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = kotlin.a.a(lazyThreadSafetyMode, cvaVar);
        this.b = kotlin.a.a(lazyThreadSafetyMode, new cva(3));
        this.c = new WeakReferenceDelegate();
        final int i = 0;
        this.e = kotlin.a.b(new Function0(this) { // from class: tva
            public final /* synthetic */ RoomContinentsListDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                RoomContinentsListDialog roomContinentsListDialog = this.b;
                switch (i2) {
                    case 0:
                        r6a r6aVar = RoomContinentsListDialog.g;
                        Bundle arguments = roomContinentsListDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("showGlobal") : false);
                    default:
                        r6a r6aVar2 = RoomContinentsListDialog.g;
                        Bundle arguments2 = roomContinentsListDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("showArea") : true);
                }
            }
        });
        final int i2 = 1;
        this.f = kotlin.a.b(new Function0(this) { // from class: tva
            public final /* synthetic */ RoomContinentsListDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                RoomContinentsListDialog roomContinentsListDialog = this.b;
                switch (i3) {
                    case 0:
                        r6a r6aVar = RoomContinentsListDialog.g;
                        Bundle arguments = roomContinentsListDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("showGlobal") : false);
                    default:
                        r6a r6aVar2 = RoomContinentsListDialog.g;
                        Bundle arguments2 = roomContinentsListDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("showArea") : true);
                }
            }
        });
    }

    public final void F3(CountryInfo countryInfo) {
        wva wvaVar = (wva) this.c.getValue(this, h[0]);
        if (wvaVar != null) {
            wvaVar.F3(countryInfo);
        }
        dismiss();
    }

    public final List S6() {
        return (List) this.b.getValue();
    }

    public final List T6() {
        return (List) this.a.getValue();
    }

    public final void U6(wva wvaVar) {
        this.c.setValue(this, h[0], wvaVar);
    }

    @Override // defpackage.n82
    public final void c(int i) {
        String name;
        TabInfo tabInfo = (TabInfo) CollectionsKt.N(i, T6());
        if (tabInfo != null && (name = tabInfo.getName()) != null) {
            FirebaseStatisticManager.onFirebaseEvent("Home_click_country_tab_choose_".concat(name));
        }
        o47 o47Var = this.d;
        if (o47Var != null) {
            o47Var.e.x(i, true);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        o47 o47VarBind = o47.bind(layoutInflater.inflate(R.layout.layout_dialog_room_continents, viewGroup, false));
        o47VarBind.getClass();
        this.d = o47VarBind;
        SSPullToRefreshLayout sSPullToRefreshLayout = o47VarBind.a;
        sSPullToRefreshLayout.getClass();
        return sSPullToRefreshLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        o47 o47Var = this.d;
        if (o47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RtlViewPagerFixed rtlViewPagerFixed = o47Var.e;
        ArrayList arrayList = ((ViewPager) rtlViewPagerFixed).R;
        if (arrayList != null) {
            arrayList.clear();
        }
        ((f5b) rtlViewPagerFixed).d0.clear();
        o47 o47Var2 = this.d;
        if (o47Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        o47Var2.d.setRefreshing(false);
        try {
            try {
                if (sxe.F(S6()) && (this.mContext instanceof FragmentActivity)) {
                    FragmentActivity context = getContext();
                    context.getClass();
                    a0 supportFragmentManager = context.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    for (ContinentsDetailInfoFragment continentsDetailInfoFragment : S6()) {
                        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                        aVar.n(continentsDetailInfoFragment);
                        aVar.i(true, true);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            S6().clear();
            T6().clear();
            super.onDestroyView();
        } catch (Throwable th) {
            S6().clear();
            throw th;
        }
    }

    public final void onGetVideoRoomContinentsResult(List list) {
        ArrayList countryList;
        T6().clear();
        S6().clear();
        o47 o47Var = this.d;
        if (o47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        o47Var.d.setRefreshing(false);
        if (list != null) {
            if ((!list.isEmpty() ? list : null) != null) {
                o47 o47Var2 = this.d;
                if (o47Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                o47Var2.d.setEnabled(false);
                Iterator it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    ContinentsInfo continentsInfo = (ContinentsInfo) it.next();
                    T6().add(new TabInfo(i, continentsInfo.getContinentName()));
                    List listS6 = S6();
                    c42 c42Var = ContinentsDetailInfoFragment.j;
                    String continentName = continentsInfo.getContinentName();
                    continentName.getClass();
                    if (((Boolean) this.f.getValue()).booleanValue()) {
                        countryList = continentsInfo.getCountryList();
                    } else {
                        ArrayList countryList2 = continentsInfo.getCountryList();
                        countryList2.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : countryList2) {
                            if (!TextUtils.isEmpty(((CountryInfo) obj).getCountryIcon())) {
                                arrayList.add(obj);
                            }
                        }
                        countryList = arrayList;
                    }
                    countryList.getClass();
                    c42Var.getClass();
                    ContinentsDetailInfoFragment continentsDetailInfoFragmentC = c42.C(continentName, countryList);
                    continentsDetailInfoFragmentC.f.setValue(continentsDetailInfoFragmentC, ContinentsDetailInfoFragment.k[0], this);
                    listS6.add(continentsDetailInfoFragmentC);
                    i = i2;
                }
                o47 o47Var3 = this.d;
                if (o47Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                MagicIndicator magicIndicator = o47Var3.c;
                r82 r82Var = new r82(getContext());
                o82 o82Var = new o82(T6());
                o82Var.l = this;
                o82Var.d = R.color.color_7c7d7f;
                o82Var.e = R.color.color_theme;
                o82Var.c = 20.0f;
                o82Var.g = 13.0f;
                r82Var.setAdapter(o82Var);
                magicIndicator.setNavigator(r82Var);
                o47 o47Var4 = this.d;
                if (o47Var4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                RtlViewPagerFixed rtlViewPagerFixed = o47Var4.e;
                a0 childFragmentManager = getChildFragmentManager();
                childFragmentManager.getClass();
                rtlViewPagerFixed.setAdapter(new hn2(childFragmentManager, S6()));
                rtlViewPagerFixed.setOffscreenPageLimit(T6().size());
                o47 o47Var5 = this.d;
                if (o47Var5 != null) {
                    iee.a(o47Var5.c, o47Var5.e);
                    return;
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        }
        toast(getString(R.string.return_data_error));
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onLoadData() {
        o47 o47Var = this.d;
        if (o47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        o47Var.d.setRefreshing(true);
        HomePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.getVideoRoomContinents();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_room_continents;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setOnClickListener() {
        o47 o47Var = this.d;
        if (o47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        o47Var.d.setOnRefreshListener(new uva());
        if (((Boolean) this.e.getValue()).booleanValue()) {
            o47 o47Var2 = this.d;
            if (o47Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(o47Var2.b);
            o47 o47Var3 = this.d;
            if (o47Var3 != null) {
                o47Var3.b.setOnClickListener(new View.OnClickListener() { // from class: vva
                    public final void onClick(View view) {
                        r6a r6aVar = RoomContinentsListDialog.g;
                        RoomContinentsListDialog roomContinentsListDialog = this.a;
                        wva wvaVar = (wva) roomContinentsListDialog.c.getValue(roomContinentsListDialog, RoomContinentsListDialog.h[0]);
                        if (wvaVar != null) {
                            CountryInfo countryInfo = new CountryInfo();
                            countryInfo.setCountryId(-1);
                            countryInfo.setCountryName(roomContinentsListDialog.getString(R.string.dynamic_global));
                            wvaVar.F3(countryInfo);
                        }
                        roomContinentsListDialog.dismiss();
                    }
                });
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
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
}