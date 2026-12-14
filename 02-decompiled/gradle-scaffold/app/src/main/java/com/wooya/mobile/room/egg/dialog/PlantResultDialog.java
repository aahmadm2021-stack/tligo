package com.wooya.mobile.room.egg.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseTransparentDialogFragment;
import com.wooya.mobile.presenter.egg.PlantBeanPresenter;
import com.wooya.mobile.room.egg.PlantBeansDialog;
import com.wooya.mobile.room.egg.adapter.PlantRewardRecordAdapter;
import com.wooya.mobile.room.egg.dialog.PlantResultDialog;
import defpackage.ln3;
import defpackage.wv9;
import defpackage.yv9;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class PlantResultDialog extends BaseTransparentDialogFragment {
    public final ta7 c;
    public final ta7 d;
    public cu8 e;
    public final ta7 f;
    public ln3 g;

    public PlantResultDialog() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i = 0;
        this.c = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: bw9
            public final /* synthetic */ PlantResultDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                PlantResultDialog plantResultDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = plantResultDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("KEY_TYPE", 1) : 1);
                    default:
                        Bundle arguments2 = plantResultDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelableArrayList("KEY_LIST");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.d = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: bw9
            public final /* synthetic */ PlantResultDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                PlantResultDialog plantResultDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = plantResultDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("KEY_TYPE", 1) : 1);
                    default:
                        Bundle arguments2 = plantResultDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelableArrayList("KEY_LIST");
                        }
                        return null;
                }
            }
        });
        this.f = a.a(lazyThreadSafetyMode, new yv9(i2));
    }

    @Override // com.wooya.mobile.base.fragment.BaseTransparentDialogFragment
    public final int S6() {
        return R.layout.dialog_plant_result_list;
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
        int i = ln3.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ln3 ln3Var = (ln3) hbe.inflateInternal(layoutInflater, R.layout.dialog_plant_result_list, viewGroup, false, (Object) null);
        ln3Var.getClass();
        this.g = ln3Var;
        View root = ln3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new wv9(this, 1));
        return dialogOnCreateDialog;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        cu8 cu8Var = this.e;
        if (cu8Var != null) {
            ((PlantBeansDialog) cu8Var.b).n = null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ln3 ln3Var = this.g;
        if (ln3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = ln3Var.c;
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setHasFixedSize(true);
        ta7 ta7Var = this.f;
        recyclerView.setAdapter((PlantRewardRecordAdapter) ta7Var.getValue());
        ((PlantRewardRecordAdapter) ta7Var.getValue()).setNewData((List) this.d.getValue());
        int iIntValue = ((Number) this.c.getValue()).intValue();
        int i = R.drawable.bg_plant_bean_nutrition_once;
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                i = R.drawable.bg_plant_bean_10_times_normal;
            } else if (iIntValue == 4) {
                i = R.drawable.bg_plant_bean_50_times_normal;
            } else if (iIntValue == 5) {
                i = R.drawable.bg_plant_bean_100_times_normal;
            }
        }
        ln3 ln3Var2 = this.g;
        if (ln3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ln3Var2.b.setImageResource(i);
        ln3 ln3Var3 = this.g;
        if (ln3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ln3Var3.a.setOnClickListener(new View.OnClickListener() { // from class: zv9
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        ln3 ln3Var4 = this.g;
        if (ln3Var4 != null) {
            ln3Var4.b.setOnClickListener(new View.OnClickListener() { // from class: aw9
                public final void onClick(View view2) {
                    cu8 cu8Var = this.a.e;
                    if (cu8Var != null) {
                        PlantBeansDialog plantBeansDialog = (PlantBeansDialog) cu8Var.b;
                        if (plantBeansDialog.m) {
                            SingleToastUtil.showToast(R.string.waiting, 0);
                            return;
                        }
                        plantBeansDialog.m = true;
                        PlantBeanPresenter mvpPresenter = plantBeansDialog.getMvpPresenter();
                        if (mvpPresenter != null) {
                            mvpPresenter.getPoundEggFreeReward(plantBeansDialog.l, plantBeansDialog.k, false);
                        }
                    }
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}