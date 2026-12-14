package com.wooya.mobile.base.fragment;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import com.wooya.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog;
import kotlin.Metadata;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplyMasterDialog
 */

public abstract class BaseCustomDialogFragment extends BaseDialogFragment {
    public Context c;

    public int T6() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public void dismiss() {
        try {
            super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void onAttach(Context context) {
        context.getClass();
        super/*androidx.fragment.app.DialogFragment*/.onAttach(context);
        this.c = context;
    }

    public View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        return null;
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        if (getArguments() != null) {
            initArguments(getArguments());
        }
        setStyle(1, R.style.FullScreenDialog);
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewOnBindView = onBindView(layoutInflater, viewGroup);
        if (viewOnBindView == null) {
            viewOnBindView = LayoutInflater.from(getActivity()).inflate(setContentLayout(), viewGroup, false);
        }
        setCancelable(setOnTouchOutSideCancel());
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(setOnTouchOutSideCancel());
        }
        return viewOnBindView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setWindowAnimations(R.style.WindowScaleAnimationStyle);
            window.setBackgroundDrawable(new ColorDrawable(T6()));
            window.setGravity(setGravity());
            setWindowLayout(window);
        }
        S6(view);
        U6();
        initiate();
    }

    public int setContentLayout() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public int setGravity() {
        return 17;
    }

    public boolean setOnTouchOutSideCancel() {
        return this instanceof MultiMicroApplyMasterDialog;
    }

    public void setWindowLayout(Window window) {
        window.setLayout(-2, -2);
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void show(a0 a0Var, String str) {
        a aVarF = zk3.f(a0Var, a0Var);
        ((kg5) aVarF).f = 4097;
        aVarF.d(0, this, str, 1);
        aVarF.i(true, true);
    }

    public void U6() {
    }

    public void initiate() {
    }

    public void S6(View view) {
    }

    public void initArguments(Bundle bundle) {
    }
}