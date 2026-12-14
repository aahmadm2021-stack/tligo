package com.wooya.mobile.base.fragment;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.wooya.mobile.ui.me.user.dialog.UserInfoLetterSetDialog;
import defpackage.bl;
import defpackage.ha;
import kotlin.Metadata;
import kotlin.a;

public abstract class BaseComposeBottomSheetDialogFragment extends BaseBottomSheetDialogFragment {
    public final ta7 c = a.b(new ha(this, 19));

    public abstract void U6(kd2 kd2Var, int i);

    public final jm3 V6() {
        return (jm3) this.c.getValue();
    }

    public final int getTheme() {
        return R.style.TransparentBottomSheetDialogTheme;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        composeView.setBackgroundColor(0);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(-838801127, true, new bl(this, 17)));
        return composeView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onDestroyView() {
        fo2.e(this);
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        fo2.b(this);
        if (!(this instanceof UserInfoLetterSetDialog) || getDialog() == null) {
            return;
        }
        Dialog dialog2 = getDialog();
        View viewFindViewById = dialog2 != null ? dialog2.findViewById(R.id.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout == null) {
            return;
        }
        BottomSheetBehavior.C(frameLayout).L = false;
    }
}