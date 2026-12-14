package com.wooya.mobile.room.egg.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseTransparentDialogFragment;
import com.wooya.mobile.room.egg.fragment.MyPlantRewordFragment;
import com.wooya.mobile.room.egg.fragment.PlantRankListFragment;
import com.wooya.mobile.room.egg.fragment.PlantRewardListFragment;
import com.wooya.mobile.room.egg.fragment.PlantRuleListFragment;
import defpackage.jn3;
import defpackage.qu9;
import defpackage.wv9;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

public final class PlantCommonListDialog extends BaseTransparentDialogFragment {
    public final ta7 c = a.a(LazyThreadSafetyMode.NONE, new qu9(this, 2));
    public jn3 d;
    public BaseMvpFragment e;

    @Override // com.wooya.mobile.base.fragment.BaseTransparentDialogFragment
    public final int S6() {
        return R.layout.dialog_plant_common_list;
    }

    @Override // com.wooya.mobile.base.fragment.BaseTransparentDialogFragment
    public final int T6() {
        return R.style.WindowBottomAnimationStyle;
    }

    @Override // com.wooya.mobile.base.fragment.BaseTransparentDialogFragment
    public final int U6() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseTransparentDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = jn3.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        jn3 jn3Var = (jn3) hbe.inflateInternal(layoutInflater, R.layout.dialog_plant_common_list, viewGroup, false, (Object) null);
        jn3Var.getClass();
        this.d = jn3Var;
        View root = jn3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new wv9(this, 0));
        return dialogOnCreateDialog;
    }

    public final void onDestroyView() {
        if (this.e != null) {
            a0 childFragmentManager = getChildFragmentManager();
            androidx.fragment.app.a aVarF = zk3.f(childFragmentManager, childFragmentManager);
            BaseMvpFragment baseMvpFragment = this.e;
            baseMvpFragment.getClass();
            aVarF.n(baseMvpFragment);
            aVarF.i(true, true);
            this.e = null;
        }
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        view.getClass();
        super.onViewCreated(view, bundle);
        int iIntValue = ((Number) this.c.getValue()).intValue();
        int i2 = 420;
        if (iIntValue == 0) {
            this.e = new PlantRewardListFragment();
            i = R.drawable.bg_egg_reward_list_title;
        } else if (iIntValue == 1) {
            this.e = new PlantRankListFragment();
            i = R.drawable.bg_plant_rank_list_title;
        } else if (iIntValue == 2) {
            this.e = new MyPlantRewordFragment();
            i = R.drawable.bg_plant_bean_record_title;
        } else if (iIntValue != 3) {
            i = -1;
        } else {
            this.e = new PlantRuleListFragment();
            i = R.drawable.bg_plant_bean_rule_title;
            i2 = 225;
        }
        BaseMvpFragment baseMvpFragment = this.e;
        if (baseMvpFragment != null) {
            jn3 jn3Var = this.d;
            if (jn3Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            jn3Var.a.getLayoutParams().height = n10.I(getContext(), i2);
            jn3 jn3Var2 = this.d;
            if (jn3Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            jn3Var2.c.setImageResource(i);
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
            jn3 jn3Var3 = this.d;
            if (jn3Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            aVar.e(jn3Var3.a.getId(), baseMvpFragment, (String) null);
            aVar.i(true, true);
        }
        jn3 jn3Var4 = this.d;
        if (jn3Var4 != null) {
            jn3Var4.b.setOnClickListener(new View.OnClickListener() { // from class: xv9
                public final void onClick(View view2) {
                    this.a.dismiss();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}