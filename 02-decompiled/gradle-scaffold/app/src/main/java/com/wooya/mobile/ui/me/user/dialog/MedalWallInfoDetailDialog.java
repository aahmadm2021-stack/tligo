package com.wooya.mobile.ui.me.user.dialog;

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
import androidx.compose.ui.platform.ComposeView;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.dz7;
import kotlin.Metadata;

@ev2(MinePresenter.class)
public final class MedalWallInfoDetailDialog extends BaseMvpStatusDialogFragment<c66, MinePresenter> implements c66 {
    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        composeView.setBackgroundColor(0);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(569504832, true, new dz7(this, 2)));
        return composeView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        dialog.getClass();
        Window window = dialog.getWindow();
        window.getClass();
        View viewOnBindView = onBindView(layoutInflater, (ViewGroup) window.findViewById(R.id.content));
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(17);
        return viewOnBindView;
    }

    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setDimAmount(0.85f);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        Window window2;
        Dialog dialog = getDialog();
        if (dialog == null || (window2 = dialog.getWindow()) == null) {
            return;
        }
        window2.setDimAmount(0.85f);
    }
}