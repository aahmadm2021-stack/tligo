package com.wooya.mobile.base.fragment;

import android.R;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

public abstract class BaseTransparentDialogFragment extends BaseDialogFragment {
    public abstract int S6();

    public int T6() {
        return 0;
    }

    public int U6() {
        return 17;
    }

    public View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) getDialog().getWindow().findViewById(R.id.content);
        View viewOnBindView = onBindView(layoutInflater, viewGroup2);
        return viewOnBindView == null ? layoutInflater.inflate(S6(), viewGroup2, false) : viewOnBindView;
    }

    public void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Window window = getDialog().getWindow();
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(T6());
        window.setGravity(U6());
    }
}