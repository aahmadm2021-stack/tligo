package com.wooya.mobile.ui.home.fragment.rank.rank;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.wooya.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.eea;
import defpackage.fea;
import defpackage.me5;
import defpackage.mv0;
import defpackage.n5b;
import defpackage.n82;
import defpackage.o82;
import defpackage.qu9;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

public final class RankListFragment extends BaseLazyFragment implements n82 {
    public fea c;
    public me5 d;
    public final ta7 e = a.a(LazyThreadSafetyMode.NONE, new qu9(this, 6));
    public ArrayList f;

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment, cc.taylorzhang.fragmentvisibility.VisibilityFragment
    public final void U6() {
        super.U6();
        ArrayList arrayListA7 = a7();
        me5 me5Var = this.d;
        if (me5Var != null) {
            ((LazyRankItemFragment) arrayListA7.get(me5Var.c.getCurrentItem())).U6();
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final View W6(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = me5.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        me5 me5Var = (me5) hbe.inflateInternal(layoutInflater, R.layout.fragment_rank_contribute_list, viewGroup, false, (Object) null);
        me5Var.getClass();
        this.d = me5Var;
        View root = me5Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final void X6() {
        me5 me5Var = this.d;
        if (me5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MagicIndicator magicIndicator = me5Var.b;
        r82 r82Var = new r82(requireContext());
        o82 o82Var = new o82((List) this.e.getValue());
        o82Var.h = n10.I(requireContext(), 1.0f);
        o82Var.g = n10.I(requireContext(), 3.0f);
        o82Var.l = this;
        o82Var.d = R.color.white_alpha_60;
        o82Var.f = R.color.white;
        o82Var.e = R.color.white;
        o82Var.j = 14;
        r82Var.setAdapter(o82Var);
        magicIndicator.setNavigator(r82Var);
        me5 me5Var2 = this.d;
        if (me5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ViewPager2 viewPager2 = me5Var2.c;
        viewPager2.registerOnPageChangeCallback(new eea(this));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        ArrayList arrayListA7 = a7();
        mv0 mv0Var = new mv0(fragmentActivityRequireActivity);
        mv0Var.k = arrayListA7;
        viewPager2.setAdapter(mv0Var);
        ArrayList arrayList = this.f;
        viewPager2.setOffscreenPageLimit(arrayList != null ? arrayList.size() : 0);
    }

    public final int Y6() {
        me5 me5Var = this.d;
        if (me5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int currentItem = me5Var.c.getCurrentItem();
        if (currentItem == 0) {
            return 1;
        }
        if (currentItem != 1) {
            return currentItem != 2 ? 1 : 3;
        }
        return 2;
    }

    public final int Z6() {
        me5 me5Var = this.d;
        if (me5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int currentItem = me5Var.c.getCurrentItem();
        if (currentItem == 0) {
            return 7;
        }
        int i = 1;
        if (currentItem != 1) {
            i = 2;
            if (currentItem != 2) {
                i = 3;
                if (currentItem != 3) {
                    return 7;
                }
            }
        }
        return i;
    }

    public final ArrayList a7() {
        ArrayList arrayList = this.f;
        if (arrayList == null || arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int i = b7().a;
            if (i == 2) {
                arrayList2.add(n5b.G(b7().a, 1));
                arrayList2.add(n5b.G(b7().a, 2));
                arrayList2.add(n5b.G(b7().a, 3));
            } else if (i == 3) {
                arrayList2.add(n09.s0(b7().a, 1));
                arrayList2.add(n09.s0(b7().a, 2));
                arrayList2.add(n09.s0(b7().a, 3));
            } else if (i != 4) {
                arrayList2.add(n5b.G(b7().a, 7));
                arrayList2.add(n5b.G(b7().a, 1));
                arrayList2.add(n5b.G(b7().a, 2));
                arrayList2.add(n5b.G(b7().a, 3));
            } else {
                arrayList2.add(l06.F(b7().a, 1));
                arrayList2.add(l06.F(b7().a, 2));
                arrayList2.add(l06.F(b7().a, 3));
            }
            this.f = arrayList2;
        }
        ArrayList arrayList3 = this.f;
        arrayList3.getClass();
        return arrayList3;
    }

    public final fea b7() {
        fea feaVar = this.c;
        if (feaVar != null) {
            return feaVar;
        }
        Intrinsics.h("_uiModel");
        throw null;
    }

    @Override // defpackage.n82
    public final void c(int i) {
        me5 me5Var = this.d;
        if (me5Var != null) {
            me5Var.c.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.c = new fea(arguments != null ? arguments.getInt("BUNDLE_RANK_TYPE", 7) : 7);
    }

    public final void onDestroyView() {
        me5 me5Var = this.d;
        if (me5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        me5Var.getRoot().setBackgroundResource(0);
        super.onDestroyView();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        view.getClass();
        super.onViewCreated(view, bundle);
        int i2 = b7().a;
        if (i2 == 1) {
            me5 me5Var = this.d;
            if (me5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppGlobalVariableKt.loadResourceByOnlineId(me5Var.a, R.string.ic_rank_contribute_charm);
        } else if (i2 != 2) {
            me5 me5Var2 = this.d;
            if (i2 != 3) {
                if (i2 != 4) {
                    if (me5Var2 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    AppGlobalVariableKt.loadResourceByOnlineId(me5Var2.a, R.string.ic_rank_contribute_agent);
                } else {
                    if (me5Var2 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    AppGlobalVariableKt.loadResourceByOnlineId(me5Var2.a, R.string.ic_rank_contribute_agent);
                }
            } else {
                if (me5Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                AppGlobalVariableKt.loadResourceByOnlineId(me5Var2.a, R.string.ic_rank_contribute_room);
            }
        } else {
            me5 me5Var3 = this.d;
            if (me5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppGlobalVariableKt.loadResourceByOnlineId(me5Var3.a, R.string.ic_rank_contribute_wealth);
        }
        me5 me5Var4 = this.d;
        if (me5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        View root = me5Var4.getRoot();
        int i3 = b7().a;
        if (i3 == 1) {
            i = -9038014;
        } else if (i3 != 2) {
            i = i3 != 3 ? -14984903 : -15383920;
        } else {
            i = -10399710;
        }
        root.setBackgroundColor(i);
    }
}