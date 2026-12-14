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
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.room.dialog.RoomActivityDialog;
import kotlin.Metadata;

public abstract class BaseStatusDialogFragment extends BaseDialogFragment implements c56 {
    public final boolean checkActivityValid() {
        try {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return false;
            }
            if (activity.isFinishing()) {
                wt6.E0("BaseStatusDialogFragment", "activity is finishing", new long[]{900, 723});
                return false;
            }
            if (!activity.isDestroyed()) {
                return true;
            }
            wt6.E0("BaseStatusDialogFragment", "activity is isDestroyed", new long[]{900, 723});
            return false;
        } catch (Exception e) {
            String string = e.toString();
            if (string == null) {
                string = UiStateKt.toastDefault;
            }
            wt6.E0("BaseStatusDialogFragment", string, new long[]{900, 723});
            return true;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void dismiss() {
        try {
            super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void hideStatus() {
        try {
            Fragment fragmentE = getChildFragmentManager().E("STATUS_TAG");
            if (fragmentE == null) {
                wt6.F("BaseStatusDialogFragment", "xuwakao, status fragment is NULL", new long[]{900, 723});
                return;
            }
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            a aVar = new a(childFragmentManager);
            aVar.n(fragmentE);
            aVar.i(true, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public abstract void initiate();

    public abstract View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            initArguments(arguments);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R.id.content);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.WindowScaleAnimationStyle);
        window.setGravity(setGravity());
        setWindowLayout(window);
        Dialog dialog2 = getDialog();
        dialog2.getClass();
        dialog2.setCanceledOnTouchOutside(setOnTouchOutSideCancel());
        return onBindView(layoutInflater, viewGroup2);
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        initiate();
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public int setGravity() {
        return 17;
    }

    public boolean setOnTouchOutSideCancel() {
        return this instanceof RoomActivityDialog;
    }

    public void setWindowLayout(Window window) {
        window.setLayout(-1, -1);
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void show(a0 a0Var, String str) {
        a aVarF = zk3.f(a0Var, a0Var);
        ((kg5) aVarF).f = 4097;
        aVarF.d(0, this, str, 1);
        aVarF.i(true, true);
    }

    public final void showLoading() {
        View viewFindViewById;
        View view = getView();
        if (!checkActivityValid() || view == null || (viewFindViewById = view.findViewById(R.id.status_layout)) == null || viewFindViewById.getId() == -1) {
            return;
        }
        LoadingFragment loadingFragmentS6 = LoadingFragment.S6(0, 0);
        a0 childFragmentManager = getChildFragmentManager();
        a aVarF = zk3.f(childFragmentManager, childFragmentManager);
        aVarF.e(viewFindViewById.getId(), loadingFragmentS6, "STATUS_TAG");
        aVarF.i(true, true);
    }

    public void initArguments(Bundle bundle) {
    }
}