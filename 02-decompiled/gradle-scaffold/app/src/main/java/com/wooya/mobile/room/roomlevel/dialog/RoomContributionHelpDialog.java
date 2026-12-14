package com.wooya.mobile.room.roomlevel.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import com.wooya.mobile.base.fragment.BaseDialogFragment;
import defpackage.dz7;
import kotlin.Metadata;

public final class RoomContributionHelpDialog extends BaseDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -2);
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        composeView.setBackgroundColor(16777215);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(7475750, true, new dz7(this, 19)));
        return composeView;
    }

    public final void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-2, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
        }
    }
}