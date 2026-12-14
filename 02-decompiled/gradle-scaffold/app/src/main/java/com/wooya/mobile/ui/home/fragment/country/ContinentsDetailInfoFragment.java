package com.wooya.mobile.ui.home.fragment.country;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.home.adpater.ContinentsDetailInfoAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(HomePresenter.class)
public final class ContinentsDetailInfoFragment extends BaseMvpListFragment<ContinentsDetailInfoAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {
    public final WeakReferenceDelegate f = new WeakReferenceDelegate();
    public ArrayList g = new ArrayList();
    public String h;
    public String i;
    public static final /* synthetic */ kx6[] k = {new MutablePropertyReference1Impl(ContinentsDetailInfoFragment.class, "_delegate", "get_delegate()Lcom/wooya/mobile/ui/home/dialog/RoomContinentsListDialogDelegate;", 0)};
    public static final c42 j = new c42(15);

    public final boolean U6() {
        return false;
    }

    public final boolean V6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        return new ContinentsDetailInfoAdapter(R.layout.fragment_continents_detail_list_item);
    }

    public final void X6() {
        ((ContinentsDetailInfoAdapter) ((BaseMvpListFragment) this).c).setOnItemClickListener(this);
    }

    public final void Y6() {
        Object next;
        ArrayList arrayList = this.g;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((CountryInfo) obj).isHot()) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() < 2) {
                CountryInfo countryInfo = (CountryInfo) CollectionsKt.N(1, arrayList);
                if (countryInfo != null) {
                    countryInfo.setHot(true);
                }
                CountryInfo countryInfo2 = (CountryInfo) CollectionsKt.N(2, arrayList);
                if (countryInfo2 != null) {
                    countryInfo2.setHot(true);
                }
            }
            String str = this.i;
            if (str != null && str.length() != 0) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.b(((CountryInfo) next).getCountryName(), this.i));
                CountryInfo countryInfo3 = (CountryInfo) next;
                if (countryInfo3 != null) {
                    String countryIcon = countryInfo3.getCountryIcon();
                    CountryInfo countryInfo4 = countryIcon == null || countryIcon.length() == 0 ? null : countryInfo3;
                    if (countryInfo4 != null) {
                        arrayList.remove(countryInfo4);
                        arrayList.add(1, countryInfo4);
                    }
                }
            }
        }
        T6(this.g);
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugGridLayoutManager(context, 3);
    }

    public final void a7() {
        int I = n10.I(((BaseMvpFragment) this).mContext, 6.0f);
        ((BaseMvpListFragment) this).b.setPadding(I, 0, I, 0);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.i = (String) ml2.t(UiStateKt.toastDefault, "last_click_home_country_" + this.h);
        return super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final void onDestroyView() {
        ArrayList arrayList = this.g;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.g = null;
        super.onDestroyView();
    }

    public final void onInitArguments(Bundle bundle) {
        ArrayList arrayList;
        ArrayList parcelableArrayList = bundle != null ? bundle.getParcelableArrayList("COUNTRY_LIST") : null;
        if (parcelableArrayList != null && (arrayList = this.g) != null) {
            arrayList.addAll(parcelableArrayList);
        }
        this.h = bundle != null ? bundle.getString("CONTINENT_NAME") : null;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CountryInfo countryInfo;
        List data = ((ContinentsDetailInfoAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (countryInfo = (CountryInfo) data.get(i)) == null) {
            return;
        }
        wva wvaVar = (wva) this.f.getValue(this, k[0]);
        if (wvaVar != null) {
            wvaVar.F3(countryInfo);
        }
        String strL = z8.l("last_click_home_country_", this.h);
        String countryName = countryInfo.getCountryName();
        countryName.getClass();
        ml2.F(strL, countryName);
    }
}