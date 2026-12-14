package com.wooya.mobile.ui.me.shopping.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.user.bean.dress.DressTabBean;
import defpackage.dg5;
import defpackage.pbc;
import defpackage.yac;
import java.util.ArrayList;
import kotlin.Metadata;

public final class StoreTabFragment extends Fragment {
    public dg5 a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public int d;

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Bundle arguments = getArguments();
        this.d = arguments != null ? arguments.getInt("type") : 0;
        int i = dg5.e;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        dg5 dg5Var = (dg5) hbe.inflateInternal(layoutInflater, R.layout.fragment_store_tab, viewGroup, false, (Object) null);
        this.a = dg5Var;
        return dg5Var.getRoot();
    }

    public final void onResume() {
        super.onResume();
        if (this.c) {
            return;
        }
        int i = 1;
        this.c = true;
        int i2 = this.d;
        int tab_type_theme = DressTabBean.Companion.getTAB_TYPE_THEME();
        ArrayList arrayList = this.b;
        if (i2 == tab_type_theme) {
            ThemeStoreFragment themeStoreFragment = new ThemeStoreFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", 2);
            themeStoreFragment.setArguments(bundle);
            arrayList.add(themeStoreFragment);
            ThemeStoreFragment themeStoreFragment2 = new ThemeStoreFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("type", 1);
            themeStoreFragment2.setArguments(bundle2);
            arrayList.add(themeStoreFragment2);
            dg5 dg5Var = this.a;
            if (dg5Var != null) {
                dg5Var.b.setText(getString(R.string.theme_store_tab1));
                dg5Var.c.setText(getString(R.string.theme_store_tab2));
            }
        } else {
            int i3 = this.d;
            StoreFragment storeFragment = new StoreFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putInt("type", i3);
            bundle3.putInt("tabType", 1);
            storeFragment.setArguments(bundle3);
            arrayList.add(storeFragment);
            int i4 = this.d;
            StoreFragment storeFragment2 = new StoreFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putInt("type", i4);
            bundle4.putInt("tabType", 2);
            storeFragment2.setArguments(bundle4);
            arrayList.add(storeFragment2);
        }
        final dg5 dg5Var2 = this.a;
        if (dg5Var2 != null) {
            ViewPager2 viewPager2 = dg5Var2.d;
            viewPager2.setOffscreenPageLimit(arrayList.size());
            viewPager2.setAdapter(new yac(this, i));
            viewPager2.registerOnPageChangeCallback(new pbc(this));
            dg5Var2.b.setOnClickListener(new View.OnClickListener() { // from class: nbc
                public final void onClick(View view) {
                    dg5Var2.d.setCurrentItem(0);
                }
            });
            dg5Var2.c.setOnClickListener(new View.OnClickListener() { // from class: obc
                public final void onClick(View view) {
                    dg5Var2.d.setCurrentItem(1);
                }
            });
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
    }
}