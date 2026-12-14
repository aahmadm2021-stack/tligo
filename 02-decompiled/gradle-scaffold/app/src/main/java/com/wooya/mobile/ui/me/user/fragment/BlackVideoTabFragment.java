package com.wooya.mobile.ui.me.user.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.wooya.mobile.ui.me.user.fragment.BlackVideoTabFragment;
import defpackage.gs7;
import defpackage.kb5;
import defpackage.te;
import defpackage.x41;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class BlackVideoTabFragment extends Fragment {
    public kb5 a;
    public final ArrayList b = new ArrayList();

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        kb5 kb5VarBind = kb5.bind(layoutInflater.inflate(R.layout.fragment_black_video_tab, viewGroup, false));
        kb5VarBind.getClass();
        this.a = kb5VarBind;
        return kb5VarBind.a;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Fragment fragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f0");
        if (fragment == null) {
            Bundle bundleF = gs7.f(2, "type");
            Fragment blackListFragment = new BlackListFragment();
            blackListFragment.setArguments(bundleF);
            fragment = blackListFragment;
        }
        ArrayList arrayList = this.b;
        arrayList.add(fragment);
        Fragment fragment2 = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f1");
        if (fragment2 == null) {
            Bundle bundleF2 = gs7.f(3, "type");
            Fragment blackListFragment2 = new BlackListFragment();
            blackListFragment2.setArguments(bundleF2);
            fragment2 = blackListFragment2;
        }
        arrayList.add(fragment2);
        kb5 kb5Var = this.a;
        if (kb5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kb5Var.d.setAdapter(new te(this, 5));
        kb5 kb5Var2 = this.a;
        if (kb5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kb5Var2.d.registerOnPageChangeCallback(new x41(this));
        kb5 kb5Var3 = this.a;
        if (kb5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i = 0;
        CommonViewExtKt.setOneClickListener(kb5Var3.b, new Function1(this) { // from class: w41
            public final /* synthetic */ BlackVideoTabFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i2 = i;
                BlackVideoTabFragment blackVideoTabFragment = this.b;
                View view2 = (View) obj;
                switch (i2) {
                    case 0:
                        view2.getClass();
                        kb5 kb5Var4 = blackVideoTabFragment.a;
                        if (kb5Var4 != null) {
                            kb5Var4.d.setCurrentItem(0);
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                    default:
                        view2.getClass();
                        kb5 kb5Var5 = blackVideoTabFragment.a;
                        if (kb5Var5 != null) {
                            kb5Var5.d.setCurrentItem(1);
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                }
            }
        });
        kb5 kb5Var4 = this.a;
        if (kb5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i2 = 1;
        CommonViewExtKt.setOneClickListener(kb5Var4.c, new Function1(this) { // from class: w41
            public final /* synthetic */ BlackVideoTabFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i2;
                BlackVideoTabFragment blackVideoTabFragment = this.b;
                View view2 = (View) obj;
                switch (i3) {
                    case 0:
                        view2.getClass();
                        kb5 kb5Var5 = blackVideoTabFragment.a;
                        if (kb5Var5 != null) {
                            kb5Var5.d.setCurrentItem(0);
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                    default:
                        view2.getClass();
                        kb5 kb5Var6 = blackVideoTabFragment.a;
                        if (kb5Var6 != null) {
                            kb5Var6.d.setCurrentItem(1);
                            return Unit.a;
                        }
                        Intrinsics.h("binding");
                        throw null;
                }
            }
        });
    }
}