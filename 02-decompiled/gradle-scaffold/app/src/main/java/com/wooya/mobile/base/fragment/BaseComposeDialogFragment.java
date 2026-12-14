package com.wooya.mobile.base.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.DialogFragment;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import defpackage.e3c;
import defpackage.fo2;
import defpackage.i1;
import defpackage.jm3;
import defpackage.kd2;
import defpackage.ku0;
import defpackage.nh7;
import defpackage.ta7;
import kotlin.Metadata;
import kotlin.a;

public abstract class BaseComposeDialogFragment extends DialogFragment {
    public final ta7 a = a.b(new ku0(this, 0));

    public abstract void S6(kd2 kd2Var, int i);

    public int T6() {
        return 17;
    }

    public final jm3 U6() {
        return (jm3) this.a.getValue();
    }

    public void V6(Window window) {
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(T6());
    }

    public final void W6() throws IllegalArgumentException {
        try {
            dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws IllegalStateException {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6);
        composeView.setBackgroundColor(0);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(-350870011, true, new i1(this, 1)));
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        fo2.e(this);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            V6(window);
        }
        fo2.b(this);
    }
}