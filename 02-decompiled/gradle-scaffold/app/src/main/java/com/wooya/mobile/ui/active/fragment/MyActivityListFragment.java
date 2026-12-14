package com.wooya.mobile.ui.active.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.active.presenter.ActivityPresenter;
import defpackage.iee;
import defpackage.j46;
import defpackage.o82;
import defpackage.t46;
import defpackage.td5;
import defpackage.te;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(ActivityPresenter.class)
public final class MyActivityListFragment extends BaseMvpFragment<j46, ActivityPresenter> implements t46 {
    public td5 a;
    public final SparseArray b = new SparseArray();

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        td5 td5VarInflate = td5.inflate(getLayoutInflater());
        td5VarInflate.getClass();
        this.a = td5VarInflate;
        View root = td5VarInflate.getRoot();
        root.getClass();
        return root;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        td5 td5Var = this.a;
        if (td5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        td5Var.b.setOffscreenPageLimit(2);
        td5 td5Var2 = this.a;
        if (td5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        td5Var2.b.setAdapter(new te((Fragment) this, 25));
        o82 o82Var = new o82(y42.d(new TabInfo[]{new TabInfo(0, getString(R.string.activity_state_has_sub)), new TabInfo(1, getString(R.string.activity_my_create_tab))}));
        o82Var.g = 10.0f;
        o82Var.c = 16.0f;
        o82Var.e = R.color.color_333333;
        o82Var.f = R.color.color_333333;
        o82Var.l = new cu8(this, 1);
        r82 r82Var = new r82(requireContext());
        r82Var.setAdapter(o82Var);
        td5 td5Var3 = this.a;
        if (td5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        td5Var3.a.setNavigator(r82Var);
        td5 td5Var4 = this.a;
        if (td5Var4 != null) {
            iee.b(td5Var4.a, td5Var4.b);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}