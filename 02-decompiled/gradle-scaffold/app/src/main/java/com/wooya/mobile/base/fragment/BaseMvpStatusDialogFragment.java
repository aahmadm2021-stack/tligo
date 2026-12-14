package com.wooya.mobile.base.fragment;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import com.hule.core.mvp.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.common.fragment.AbsStatusFragment;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import defpackage.au0;
import defpackage.ow0;
import h66;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import t3;

public abstract class BaseMvpStatusDialogFragment<V extends h66, P extends t3> extends AbstractMvpDialogFragment<V, P> implements c56, rb4 {
    public static final int $stable = 8;
    public static final ow0 Companion = new ow0();
    protected static final int RC_PERM = 123;
    private static final String STATUS_TAG = "STATUS_TAG";
    protected Context mContext;
    private jm3 mDialogManager;
    private iq9 mListener;

    public int bottomBarBgColor() {
        return -1;
    }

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

    public final void checkPermission(iq9 iq9Var, int i, String... strArr) {
        strArr.getClass();
        this.mListener = iq9Var;
        if (!uhf.w(getContext(), (String[]) Arrays.copyOf(strArr, strArr.length))) {
            uhf.M(this, getString(i), 123, (String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        iq9 iq9Var2 = this.mListener;
        if (iq9Var2 != null) {
            iq9Var2.getClass();
            iq9Var2.e();
        }
    }

    public void dismiss() {
        try {
            super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void dismissDialog() {
        jm3 dialogManager = getDialogManager();
        dialogManager.getClass();
        dialogManager.b();
    }

    public final void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public Fragment getCustomNoDataFragment() {
        return null;
    }

    public final jm3 getDialogManager() {
        BaseMvpActivity activity = getActivity();
        if (activity instanceof BaseMvpActivity) {
            return activity.getDialogManager();
        }
        if (this.mDialogManager == null) {
            jm3 jm3Var = new jm3(activity);
            this.mDialogManager = jm3Var;
            jm3Var.d = false;
            jm3 jm3Var2 = this.mDialogManager;
            jm3Var2.getClass();
            jm3Var2.e = AvRoomDataManager.get().getCurrentRoomInfo() == null ? R.mipmap.ic_dialog_common_confim_bg : R.mipmap.ic_dialog_common_confim_bg2;
        }
        return this.mDialogManager;
    }

    public View.OnClickListener getLoadListener() {
        return new View.OnClickListener() { // from class: nw0
            public final void onClick(View view) {
                this.a.onReloadData();
            }
        };
    }

    public final void hideIME(View view) {
        view.getClass();
        Context context = this.mContext;
        context.getClass();
        Object systemService = context.getSystemService("input_method");
        systemService.getClass();
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public void hideStatus() {
        try {
            Fragment fragmentE = getChildFragmentManager().E(STATUS_TAG);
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

    public void initArguments(Bundle bundle) {
        bundle.getClass();
    }

    public abstract void initView(View view, Bundle bundle);

    public boolean isBlackBottomBarButton() {
        return true;
    }

    public void onAttach(Context context) {
        context.getClass();
        super/*androidx.fragment.app.DialogFragment*/.onAttach(context);
        fo2.b(this);
        this.mContext = context;
    }

    public View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        return null;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            initArguments(arguments);
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new au0(contextRequireContext);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        dialog.getClass();
        Window window = dialog.getWindow();
        window.getClass();
        ViewGroup viewGroupFindViewById = window.findViewById(R.id.content);
        View viewOnBindView = onBindView(layoutInflater, viewGroupFindViewById);
        if (viewOnBindView == null) {
            viewOnBindView = LayoutInflater.from(getActivity()).inflate(setContentLayout(), viewGroupFindViewById, false);
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(setWindowAnimations());
        window.setGravity(setGravity());
        setWindowLayout(window);
        setCancelable(setOnTouchOutSideCancel());
        return viewOnBindView;
    }

    public void onDestroyView() {
        this.mListener = null;
        jm3 jm3Var = this.mDialogManager;
        if (jm3Var != null) {
            jm3Var.getClass();
            jm3Var.e();
            this.mDialogManager = null;
        }
        fo2.e(this);
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public void onPermissionsAllGranted() {
        iq9 iq9Var = this.mListener;
        if (iq9Var != null) {
            iq9Var.getClass();
            iq9Var.e();
        }
    }

    public void onPermissionsDenied(int i, List<String> list) {
        list.getClass();
        uhf.k(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, list);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
        uhf.A(i, strArr, iArr, this);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        view.getClass();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            da1.b(window, bottomBarBgColor(), isBlackBottomBarButton(), true);
        }
        initView(view, bundle);
        setOnClickListener();
        onLoadData();
        if (getDialog() != null) {
            Dialog dialog2 = getDialog();
            dialog2.getClass();
            dialog2.setCanceledOnTouchOutside(setOnTouchOutSideCancel());
        }
    }

    public abstract int setContentLayout();

    public int setGravity() {
        return 17;
    }

    public boolean setOnTouchOutSideCancel() {
        return false;
    }

    public int setWindowAnimations() {
        return R.style.WindowScaleAnimationStyle;
    }

    public void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public void show(a0 a0Var, String str) {
        a0Var.getClass();
        a0Var.getClass();
        a aVar = new a(a0Var);
        ((kg5) aVar).f = 4097;
        aVar.d(0, this, str, 1);
        aVar.i(true, true);
    }

    public void showLoading(View view, int i, int i2) {
        View viewFindViewById;
        if (!checkActivityValid() || view == null || (viewFindViewById = view.findViewById(R.id.status_layout)) == null) {
            return;
        }
        LoadingFragment loadingFragment = i2 == 0 ? new LoadingFragment() : LoadingFragment.S6(i, i2);
        a0 childFragmentManager = getChildFragmentManager();
        a aVarF = zk3.f(childFragmentManager, childFragmentManager);
        aVarF.e(viewFindViewById.getId(), loadingFragment, STATUS_TAG);
        aVarF.i(true, true);
    }

    public void showNoData(View view, int i, CharSequence charSequence) {
        if (checkActivityValid()) {
            if (view == null) {
                wt6.K(((AbstractMvpDialogFragment) this).TAG, "xuwakao, showNoData view is NULL", new long[]{900, 723});
                return;
            }
            View viewFindViewById = view.findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                wt6.K(((AbstractMvpDialogFragment) this).TAG, "xuwakao, had not set layout id ", new long[]{900, 723});
                return;
            }
            Fragment customNoDataFragment = getCustomNoDataFragment();
            if (customNoDataFragment != null) {
                a0 childFragmentManager = getChildFragmentManager();
                a aVarF = zk3.f(childFragmentManager, childFragmentManager);
                aVarF.e(viewFindViewById.getId(), customNoDataFragment, STATUS_TAG);
                aVarF.i(true, true);
                return;
            }
            NoDataFragment noDataFragmentS6 = NoDataFragment.S6(i, charSequence);
            ((AbsStatusFragment) noDataFragmentS6).a = getLoadListener();
            a0 childFragmentManager2 = getChildFragmentManager();
            a aVarF2 = zk3.f(childFragmentManager2, childFragmentManager2);
            aVarF2.e(viewFindViewById.getId(), noDataFragmentS6, STATUS_TAG);
            aVarF2.i(true, true);
        }
    }

    public final void toast(int i) {
        SingleToastUtil.showToast(getString(i));
    }

    public final void toast(String str) {
        SingleToastUtil.showToast(str);
    }

    public void onLoadData() {
    }

    public void onReloadData() {
    }

    public void setOnClickListener() {
    }

    public void onPermissionsGranted(int i, List<String> list) {
    }

    public void showLoading() {
        showLoading(getView(), 0, 0);
    }

    public void showNoData(CharSequence charSequence) {
        showNoData(0, charSequence);
    }

    public void showNoData(int i, CharSequence charSequence) {
        showNoData(getView(), i, charSequence);
    }

    public void showNoData() {
        showNoData(0, UiStateKt.toastDefault);
    }
}