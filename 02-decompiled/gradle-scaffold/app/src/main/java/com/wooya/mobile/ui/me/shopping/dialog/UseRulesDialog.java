package com.wooya.mobile.ui.me.shopping.dialog;

import com.wooya.mobile.R;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;

public class UseRulesDialog extends BaseCustomDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -2);
        }
        setCancelable(true);
        return layoutInflater.inflate(R.layout.dialog_shop_use_rules, viewGroup, false);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(R.id.dialog_true_tv).setOnClickListener(new View.OnClickListener() { // from class: ktd
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }
}