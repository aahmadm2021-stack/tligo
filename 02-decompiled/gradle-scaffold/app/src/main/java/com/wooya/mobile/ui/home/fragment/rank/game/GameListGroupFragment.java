package com.wooya.mobile.ui.home.fragment.rank.game;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.wooya.mobile.ui.home.fragment.rank.game.GameListGroupFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.ee5;
import defpackage.iee;
import defpackage.mv0;
import defpackage.n82;
import defpackage.o82;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class GameListGroupFragment extends BaseLazyFragment implements n82 {
    public ee5 c;
    public final ta7 d;
    public final ta7 e;

    public GameListGroupFragment() {
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: jm5
            public final /* synthetic */ GameListGroupFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                GameListGroupFragment gameListGroupFragment = this.b;
                switch (i2) {
                    case 0:
                        ArrayList arrayList = new ArrayList(3);
                        arrayList.add(new TabInfo(0, gameListGroupFragment.getString(R.string.daily)));
                        arrayList.add(new TabInfo(1, gameListGroupFragment.getString(R.string.weekly)));
                        arrayList.add(new TabInfo(2, gameListGroupFragment.getString(R.string.monthly)));
                        return arrayList;
                    default:
                        ArrayList arrayList2 = new ArrayList(3);
                        Bundle arguments = gameListGroupFragment.getArguments();
                        arrayList2.add(zk6.N(arguments != null ? arguments.getInt("rankGameType") : 0, 1));
                        Bundle arguments2 = gameListGroupFragment.getArguments();
                        arrayList2.add(zk6.N(arguments2 != null ? arguments2.getInt("rankGameType") : 0, 2));
                        Bundle arguments3 = gameListGroupFragment.getArguments();
                        arrayList2.add(zk6.N(arguments3 != null ? arguments3.getInt("rankGameType") : 0, 3));
                        return arrayList2;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = a.a(lazyThreadSafetyMode, function0);
        final int i2 = 1;
        this.e = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: jm5
            public final /* synthetic */ GameListGroupFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                GameListGroupFragment gameListGroupFragment = this.b;
                switch (i3) {
                    case 0:
                        ArrayList arrayList = new ArrayList(3);
                        arrayList.add(new TabInfo(0, gameListGroupFragment.getString(R.string.daily)));
                        arrayList.add(new TabInfo(1, gameListGroupFragment.getString(R.string.weekly)));
                        arrayList.add(new TabInfo(2, gameListGroupFragment.getString(R.string.monthly)));
                        return arrayList;
                    default:
                        ArrayList arrayList2 = new ArrayList(3);
                        Bundle arguments = gameListGroupFragment.getArguments();
                        arrayList2.add(zk6.N(arguments != null ? arguments.getInt("rankGameType") : 0, 1));
                        Bundle arguments2 = gameListGroupFragment.getArguments();
                        arrayList2.add(zk6.N(arguments2 != null ? arguments2.getInt("rankGameType") : 0, 2));
                        Bundle arguments3 = gameListGroupFragment.getArguments();
                        arrayList2.add(zk6.N(arguments3 != null ? arguments3.getInt("rankGameType") : 0, 3));
                        return arrayList2;
                }
            }
        });
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final View W6(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        ee5 ee5VarInflate = ee5.inflate(layoutInflater);
        ee5VarInflate.getClass();
        this.c = ee5VarInflate;
        View root = ee5VarInflate.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final void X6() {
        ee5 ee5Var = this.c;
        if (ee5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MagicIndicator magicIndicator = ee5Var.a;
        r82 r82Var = new r82(requireContext());
        ta7 ta7Var = this.d;
        o82 o82Var = new o82((List) ta7Var.getValue());
        o82Var.h = n10.I(requireContext(), 1.0f);
        o82Var.g = n10.I(requireContext(), 3.0f);
        o82Var.l = this;
        o82Var.d = R.color.white_alpha_60;
        o82Var.f = R.color.white;
        o82Var.e = R.color.white;
        o82Var.j = 14;
        r82Var.setAdapter(o82Var);
        magicIndicator.setNavigator(r82Var);
        ee5 ee5Var2 = this.c;
        if (ee5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ViewPager2 viewPager2 = ee5Var2.b;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        viewPager2.setAdapter(new mv0(fragmentActivityRequireActivity, (ArrayList) this.e.getValue()));
        viewPager2.setOffscreenPageLimit(((ArrayList) ta7Var.getValue()).size());
        ee5 ee5Var3 = this.c;
        if (ee5Var3 != null) {
            iee.b(ee5Var3.a, ee5Var3.b);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.n82
    public final void c(int i) {
        ee5 ee5Var = this.c;
        if (ee5Var != null) {
            ee5Var.b.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}