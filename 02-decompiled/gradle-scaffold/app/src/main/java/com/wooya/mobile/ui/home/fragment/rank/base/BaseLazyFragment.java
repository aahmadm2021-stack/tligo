package com.wooya.mobile.ui.home.fragment.rank.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cc.taylorzhang.fragmentvisibility.VisibilityFragment;
import kotlin.Metadata;

public abstract class BaseLazyFragment extends VisibilityFragment {
    public BaseLazyFragment() {
        super(0);
    }

    @Override // cc.taylorzhang.fragmentvisibility.VisibilityFragment
    public final void T6() {
        wt6.F("BaseLazyFragment", "onVisible : ".concat(getClass().getSimpleName()), new long[]{703});
    }

    @Override // cc.taylorzhang.fragmentvisibility.VisibilityFragment
    public void U6() {
        wt6.F("BaseLazyFragment", "onVisibleExceptFirst : ".concat(getClass().getSimpleName()), new long[]{703});
    }

    @Override // cc.taylorzhang.fragmentvisibility.VisibilityFragment
    public final void V6() {
        X6();
        wt6.F("BaseLazyFragment", "onVisibleFirst : ".concat(getClass().getSimpleName()), new long[]{703});
    }

    public abstract View W6(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public abstract void X6();

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return W6(layoutInflater, viewGroup);
    }
}