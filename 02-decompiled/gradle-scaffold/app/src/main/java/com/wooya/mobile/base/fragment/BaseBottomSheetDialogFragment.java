package com.wooya.mobile.base.fragment;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.wooya.mobile.room.face.DynamicFaceDialog;
import com.wooya.mobile.room.gift.fragment.SendGiftDialog;
import defpackage.ha;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;

public class BaseBottomSheetDialogFragment extends BottomSheetDialogFragment {
    public jm3 a;
    public final ta7 b;

    public BaseBottomSheetDialogFragment() {
        ds0 ds0Var = new ds0(2);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        a.a(lazyThreadSafetyMode, ds0Var);
        this.b = a.a(lazyThreadSafetyMode, new ha(this, 18));
    }

    public boolean S6() {
        return this instanceof SendGiftDialog;
    }

    public final void T6(View view) {
        Window window;
        boe zneVar;
        view.getClass();
        view.requestFocus();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        e3c e3cVar = new e3c(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        zneVar.O(8);
    }

    public int bottomBarBgColor() {
        return -1;
    }

    public final jm3 getDialogManager() {
        jm3 jm3Var = this.a;
        if (jm3Var == null) {
            jm3Var = new jm3(requireContext());
            this.a = jm3Var;
            jm3Var.d = false;
        }
        jm3Var.e = AvRoomDataManager.get().getCurrentRoomInfo() == null ? R.mipmap.ic_dialog_common_confim_bg : R.mipmap.ic_dialog_common_confim_bg2;
        jm3 jm3Var2 = this.a;
        jm3Var2.getClass();
        return jm3Var2;
    }

    public void onDestroyView() {
        jm3 jm3Var = this.a;
        if (jm3Var != null) {
            jm3Var.e();
        }
        this.a = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public void onStart() {
        Dialog dialog;
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        if (S6() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(20);
        }
        Dialog dialog2 = getDialog();
        Window window2 = dialog2 != null ? dialog2.getWindow() : null;
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        if (getDialog() != null) {
            Dialog dialog3 = getDialog();
            View viewFindViewById = dialog3 != null ? dialog3.findViewById(R.id.design_bottom_sheet) : null;
            FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
            if (frameLayout == null) {
                return;
            }
            BottomSheetBehavior bottomSheetBehaviorC = BottomSheetBehavior.C(frameLayout);
            bottomSheetBehaviorC.K(true);
            bottomSheetBehaviorC.J(0);
            bottomSheetBehaviorC.N(3);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        da1.b(window, bottomBarBgColor(), !(this instanceof DynamicFaceDialog), true);
    }
}