package com.wooya.mobile.base.fragment;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import androidx.fragment.app.v;
import defpackage.hu0;
import java.io.Serializable;
import kotlin.Metadata;

public final class BaseBottomFragmentPageDialog extends BaseBottomSheetDialogFragment {
    public final int getTheme() {
        return R.style.TransparentBottomSheetDialogTheme;
    }

    public final void onCreate(Bundle bundle) {
        cc9 onBackPressedDispatcher;
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.a(this, new hu0(this, 0));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return LayoutInflater.from(getContext()).inflate(R.layout.dialog_fragment_page, viewGroup, false);
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("class") : null;
        Class cls = serializable instanceof Class ? (Class) serializable : null;
        if (cls == null) {
            dismiss();
            return;
        }
        Fragment fragmentE = getChildFragmentManager().E(cls.getName());
        if (fragmentE == null) {
            v vVarJ = getChildFragmentManager().J();
            requireContext().getClassLoader();
            fragmentE = vVarJ.a(cls.getName());
            Bundle arguments2 = getArguments();
            fragmentE.setArguments(arguments2 != null ? arguments2.getBundle("bundle") : null);
        }
        a0 childFragmentManager = getChildFragmentManager();
        a aVarF = zk3.f(childFragmentManager, childFragmentManager);
        aVarF.e(R.id.nav_host_fragment, fragmentE, cls.getName());
        aVarF.i(true, true);
    }
}