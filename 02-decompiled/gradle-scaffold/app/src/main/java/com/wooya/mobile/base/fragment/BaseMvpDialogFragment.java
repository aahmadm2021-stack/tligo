package com.wooya.mobile.base.fragment;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import com.hule.core.mvp.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.common.fragment.AbsStatusFragment;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.xchat_core.callback.IActivityBase;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.room.avroom.dialog.exit.ExitRecommendRoomDialog;
import defpackage.au0;
import defpackage.kw0;
import h66;
import java.util.List;
import java.util.Stack;
import kotlin.Metadata;
import t3;

public abstract class BaseMvpDialogFragment<V extends h66, P extends t3> extends AbstractMvpDialogFragment<V, P> implements KeyEvent.Callback, c56, IActivityBase, h66 {
    public Context a;
    public rd2 b;
    public boolean d;
    public boolean e;
    public jm3 h;
    public final boolean c = true;
    public boolean f = true;
    public final Stack g = new Stack();

    public int S6() {
        return 80;
    }

    public boolean T6() {
        return !(this instanceof ExitRecommendRoomDialog);
    }

    public final void dismiss() {
        try {
            super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismissDialog() {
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

    public final jm3 getDialogManager() {
        if (getActivity() == null) {
            return null;
        }
        if (getActivity() instanceof BaseMvpActivity) {
            BaseMvpActivity activity = getActivity();
            activity.getClass();
            return activity.getDialogManager();
        }
        if (this.h == null) {
            jm3 jm3Var = new jm3(getActivity());
            this.h = jm3Var;
            jm3Var.d = false;
            jm3 jm3Var2 = this.h;
            jm3Var2.getClass();
            jm3Var2.e = AvRoomDataManager.get().getCurrentRoomInfo() == null ? R.mipmap.ic_dialog_common_confim_bg : R.mipmap.ic_dialog_common_confim_bg2;
        }
        return this.h;
    }

    public abstract int getRootLayoutId();

    public final void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onActivityCreated(bundle);
        initiate();
        this.d = true;
        if (getUserVisibleHint() && !this.e && this.f) {
            this.f = false;
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        while (true) {
            Stack stack = this.g;
            if (stack.isEmpty()) {
                super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
                return;
            }
            Integer num = (Integer) stack.pop();
            a0 childFragmentManager = getChildFragmentManager();
            if (childFragmentManager == null) {
                childFragmentManager = getFragmentManager();
            }
            if (childFragmentManager != null) {
                List listF = childFragmentManager.c.f();
                listF.getClass();
                if (listF.size() > num.intValue()) {
                    Object obj = listF.get(num.intValue());
                    obj.getClass();
                    ((Fragment) obj).onActivityResult(i, i2, intent);
                }
            } else {
                wt6.K(((AbstractMvpDialogFragment) this).TAG, "嵌套fragment出现问题", new long[]{900, 723});
            }
        }
    }

    public final void onAttach(Context context) {
        context.getClass();
        super/*androidx.fragment.app.DialogFragment*/.onAttach(context);
        fo2.b(this);
    }

    public View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        return null;
    }

    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && S6() == 80 && T6()) {
            da1.b(window, -1, true, true);
        }
        this.b = new rd2();
        this.a = getContext();
        onInitArguments(getArguments());
    }

    public final Dialog onCreateDialog(Bundle bundle) {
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
        View viewOnBindView = onBindView(layoutInflater, viewGroup);
        if (viewOnBindView == null) {
            viewOnBindView = layoutInflater.inflate(getRootLayoutId(), viewGroupFindViewById, false);
        }
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        window.setGravity(S6());
        return viewOnBindView;
    }

    public void onDestroyView() {
        rd2 rd2Var = this.b;
        if (rd2Var != null) {
            rd2Var.getClass();
            rd2Var.dispose();
            this.b = null;
        }
        jm3 jm3Var = this.h;
        if (jm3Var != null) {
            jm3Var.getClass();
            jm3Var.e();
            this.h = null;
        }
        this.f = true;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public final void onDetach() {
        super/*androidx.fragment.app.DialogFragment*/.onDetach();
        fo2.e(this);
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        AudioManager audioManager;
        if (i == 24) {
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("audio") : null;
            audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                audioManager.adjustStreamVolume(0, 1, 5);
            }
            return true;
        }
        if (i != 25) {
            return false;
        }
        Context context2 = getContext();
        Object systemService2 = context2 != null ? context2.getSystemService("audio") : null;
        audioManager = systemService2 instanceof AudioManager ? (AudioManager) systemService2 : null;
        if (audioManager != null) {
            audioManager.adjustStreamVolume(0, -1, 5);
        }
        return true;
    }

    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return false;
    }

    public final boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        return false;
    }

    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        return false;
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        return super/*androidx.fragment.app.Fragment*/.onOptionsItemSelected(menuItem);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && T6()) {
            da1.b(window, -1, true, true);
        }
        onFindViews();
        onSetListener();
    }

    public final void setUserVisibleHint(boolean z) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(z);
        if (!z) {
            this.e = false;
        } else if (this.d && !this.e && this.f) {
            this.f = false;
            this.e = true;
        }
    }

    public final void showLoading(int i, int i2) {
        View viewFindViewById;
        View view = getView();
        if (!UIUtils.checkActivityValid(getActivity()) || view == null || (viewFindViewById = view.findViewById(R.id.status_layout)) == null || viewFindViewById.getId() == -1) {
            return;
        }
        LoadingFragment loadingFragmentS6 = LoadingFragment.S6(0, 0);
        a0 childFragmentManager = getChildFragmentManager();
        a aVarF = zk3.f(childFragmentManager, childFragmentManager);
        aVarF.e(viewFindViewById.getId(), loadingFragmentS6, "STATUS_TAG");
        aVarF.i(true, true);
    }

    public final void showNoData(int i, CharSequence charSequence) {
        View view = getView();
        if (UIUtils.checkActivityValid(getActivity())) {
            if (view == null) {
                wt6.F(((AbstractMvpDialogFragment) this).TAG, "xuwakao, showNoData view is NULL", new long[]{900, 723});
                return;
            }
            View viewFindViewById = view.findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                wt6.F(((AbstractMvpDialogFragment) this).TAG, "xuwakao, had not set layout id ", new long[]{900, 723});
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putCharSequence("TIP_PARAM", UiStateKt.toastDefault);
            bundle.putInt("DRAWABLE_PARAM", 0);
            bundle.putBoolean("isClickReload", this.c);
            NoDataFragment noDataFragment = new NoDataFragment();
            noDataFragment.setArguments(bundle);
            ((AbsStatusFragment) noDataFragment).a = new kw0();
            a0 childFragmentManager = getChildFragmentManager();
            a aVarF = zk3.f(childFragmentManager, childFragmentManager);
            aVarF.e(viewFindViewById.getId(), noDataFragment, "STATUS_TAG");
            aVarF.i(true, true);
        }
    }

    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        BaseMvpFragment parentFragment = getParentFragment();
        a0 childFragmentManager = parentFragment != null ? parentFragment.getChildFragmentManager() : getFragmentManager();
        childFragmentManager.getClass();
        List listF = childFragmentManager.c.f();
        listF.getClass();
        int iIndexOf = listF.indexOf(this);
        if (parentFragment != null && (parentFragment instanceof BaseMvpFragment)) {
            parentFragment.activityForResult.push(Integer.valueOf(iIndexOf));
        }
        if (parentFragment == null) {
            super/*androidx.fragment.app.Fragment*/.startActivityForResult(intent, i);
        } else {
            parentFragment.startActivityForResult(intent, i);
        }
    }

    public final void toast(int i) {
        SingleToastUtil.showToast(i, 0);
    }

    public final void toast(String str) {
        SingleToastUtil.showToast(str, 0);
    }

    public void onInitArguments(Bundle bundle) {
    }
}