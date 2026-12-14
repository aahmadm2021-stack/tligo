package com.wooya.mobile.ui.dynamic.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.DataBinderMapperImpl;
import com.wooya.mobile.base.fragment.BaseDialogFragment;
import com.wooya.mobile.ui.dynamic.dialog.DynamicSketchSaveDialog;
import defpackage.rk3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class DynamicSketchSaveDialog extends BaseDialogFragment {
    public rk3 c;

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = rk3.c;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        rk3 rk3Var = (rk3) hbe.inflateInternal(layoutInflater, R.layout.dialog_dynamic_sketch_save, viewGroup, false, (Object) null);
        rk3Var.getClass();
        this.c = rk3Var;
        return rk3Var.getRoot();
    }

    public final void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        dialog.getClass();
        Window window = dialog.getWindow();
        window.getClass();
        window.setLayout(-2, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        rk3 rk3Var = this.c;
        if (rk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rk3Var.b.setOnClickListener(new View.OnClickListener() { // from class: v84
            public final void onClick(View view2) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("DynamicSketchSaveDialog_SAVE", true);
                DynamicSketchSaveDialog dynamicSketchSaveDialog = this.a;
                dynamicSketchSaveDialog.getParentFragmentManager().f0(bundle2, "DynamicSketchSaveDialog_RESULT");
                dynamicSketchSaveDialog.dismiss();
            }
        });
        rk3 rk3Var2 = this.c;
        if (rk3Var2 != null) {
            rk3Var2.a.setOnClickListener(new View.OnClickListener() { // from class: w84
                public final void onClick(View view2) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("DynamicSketchSaveDialog_SAVE", false);
                    DynamicSketchSaveDialog dynamicSketchSaveDialog = this.a;
                    dynamicSketchSaveDialog.getParentFragmentManager().f0(bundle2, "DynamicSketchSaveDialog_RESULT");
                    dynamicSketchSaveDialog.dismiss();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}