package com.wooya.mobile.ui.home.fragment.live;

import com.wooya.mobile.R;

import android.animation.ArgbEvaluator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import defpackage.bd5;
import defpackage.fo7;
import defpackage.gs7;
import defpackage.gt4;
import defpackage.te;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class LivePagerPKTabFragment extends Fragment implements u56 {
    public bd5 a;
    public boolean c;
    public Function2 f;
    public final ArrayList b = new ArrayList();
    public final ArrayList d = y42.d(new int[][]{new int[]{-12194692, -15251474}, new int[]{-1497051, -14796570}, new int[]{-1497051, -14945783}});
    public final ArgbEvaluator e = new ArgbEvaluator();

    public final void N4() {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return;
        }
        bd5 bd5Var = this.a;
        if (bd5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Object obj = arrayList.get(bd5Var.g.getCurrentItem());
        LivePagerPKListFragment livePagerPKListFragment = obj instanceof LivePagerPKListFragment ? (LivePagerPKListFragment) obj : null;
        if (livePagerPKListFragment != null) {
            livePagerPKListFragment.N4();
        }
    }

    public final void R6(Function2 function2) {
        this.f = function2;
    }

    public final boolean m2() {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return true;
        }
        bd5 bd5Var = this.a;
        if (bd5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Object obj = arrayList.get(bd5Var.g.getCurrentItem());
        LivePagerPKListFragment livePagerPKListFragment = obj instanceof LivePagerPKListFragment ? (LivePagerPKListFragment) obj : null;
        if (livePagerPKListFragment != null) {
            return livePagerPKListFragment.m2();
        }
        return true;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        bd5 bd5VarBind = bd5.bind(layoutInflater.inflate(R.layout.fragment_live_pager_pk_tab, viewGroup, false));
        bd5VarBind.getClass();
        this.a = bd5VarBind;
        return bd5VarBind.a;
    }

    public final void onDestroyView() {
        for (LivePagerPKListFragment livePagerPKListFragment : this.b) {
            LivePagerPKListFragment livePagerPKListFragment2 = livePagerPKListFragment instanceof LivePagerPKListFragment ? livePagerPKListFragment : null;
            if (livePagerPKListFragment2 != null) {
                livePagerPKListFragment2.i = null;
            }
        }
        bd5 bd5Var = this.a;
        if (bd5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bd5Var.g.setAdapter((RecyclerView.Adapter) null);
        this.c = false;
        super.onDestroyView();
    }

    public final void onResume() {
        super.onResume();
        if (this.c) {
            return;
        }
        this.c = true;
        ArrayList arrayList = this.b;
        arrayList.clear();
        LivePagerPKListFragment livePagerPKListFragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f0");
        if (livePagerPKListFragment == null) {
            Bundle bundleF = gs7.f(1, "type");
            livePagerPKListFragment = new LivePagerPKListFragment();
            livePagerPKListFragment.setArguments(bundleF);
        }
        arrayList.add(livePagerPKListFragment);
        LivePagerPKTeamListFragment livePagerPKTeamListFragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f1");
        if (livePagerPKTeamListFragment == null) {
            livePagerPKTeamListFragment = new LivePagerPKTeamListFragment();
        }
        arrayList.add(livePagerPKTeamListFragment);
        Fragment fragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f2");
        if (fragment == null) {
            Bundle bundleF2 = gs7.f(2, "type");
            Fragment livePagerPKListFragment2 = new LivePagerPKListFragment();
            livePagerPKListFragment2.setArguments(bundleF2);
            fragment = livePagerPKListFragment2;
        }
        arrayList.add(fragment);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Fragment fragment2 = (Fragment) it.next();
            LivePagerPKListFragment livePagerPKListFragment3 = fragment2 instanceof LivePagerPKListFragment ? (LivePagerPKListFragment) fragment2 : null;
            if (livePagerPKListFragment3 != null) {
                livePagerPKListFragment3.i = new gt4(this, 26);
            }
        }
        bd5 bd5Var = this.a;
        if (bd5Var != null) {
            bd5Var.g.setAdapter(new te(this, getChildFragmentManager(), getLifecycle(), 23));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        bd5 bd5Var = this.a;
        if (bd5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bd5Var.d.setOnClickListener(new View.OnClickListener() { // from class: co7
            public final void onClick(View view2) {
                bd5 bd5Var2 = this.a.a;
                if (bd5Var2 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                bd5Var2.g.setCurrentItem(0);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_1v1_tab_1670);
            }
        });
        bd5 bd5Var2 = this.a;
        if (bd5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bd5Var2.e.setOnClickListener(new View.OnClickListener() { // from class: do7
            public final void onClick(View view2) {
                bd5 bd5Var3 = this.a.a;
                if (bd5Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                bd5Var3.g.setCurrentItem(1);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Teamfight_tab_1670);
            }
        });
        bd5 bd5Var3 = this.a;
        if (bd5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bd5Var3.f.setOnClickListener(new View.OnClickListener() { // from class: eo7
            public final void onClick(View view2) {
                bd5 bd5Var4 = this.a.a;
                if (bd5Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                bd5Var4.g.setCurrentItem(2);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Voice_room_PK_tab_1670);
            }
        });
        bd5 bd5Var4 = this.a;
        if (bd5Var4 != null) {
            bd5Var4.g.registerOnPageChangeCallback(new fo7(this));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void y6() {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return;
        }
        bd5 bd5Var = this.a;
        if (bd5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Object obj = arrayList.get(bd5Var.g.getCurrentItem());
        LivePagerPKListFragment livePagerPKListFragment = obj instanceof LivePagerPKListFragment ? (LivePagerPKListFragment) obj : null;
        if (livePagerPKListFragment != null) {
            livePagerPKListFragment.y6();
        }
    }
}