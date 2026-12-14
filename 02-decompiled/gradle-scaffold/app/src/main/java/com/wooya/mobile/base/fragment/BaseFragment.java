package com.wooya.mobile.base.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import com.tongdaxing.erban.libcommon.common.fragment.AbsStatusFragment;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.xchat_core.callback.IActivityBase;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import defpackage.wu0;
import java.util.List;
import java.util.Stack;

public abstract class BaseFragment extends Fragment implements KeyEvent.Callback, c56, rb4, IActivityBase, View.OnClickListener {
    public rd2 a;
    public View b;
    public Context c;
    public final Stack d = new Stack();
    public jm3 e = null;

    public final jm3 getDialogManager() {
        BaseMvpActivity activity = getActivity();
        if (activity instanceof BaseMvpActivity) {
            return activity.getDialogManager();
        }
        if (this.e == null) {
            jm3 jm3Var = new jm3(getActivity());
            this.e = jm3Var;
            jm3Var.d = false;
            jm3Var.e = AvRoomDataManager.get().getCurrentRoomInfo() == null ? R.mipmap.ic_dialog_common_confim_bg : R.mipmap.ic_dialog_common_confim_bg2;
        }
        return this.e;
    }

    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initiate();
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        while (true) {
            Stack stack = this.d;
            if (stack.isEmpty()) {
                super.onActivityResult(i, i2, intent);
                return;
            }
            Integer num = (Integer) stack.pop();
            a0 childFragmentManager = getChildFragmentManager();
            if (childFragmentManager == null) {
                childFragmentManager = getFragmentManager();
            }
            if (childFragmentManager != null) {
                List listF = childFragmentManager.c.f();
                if (listF != null && listF.size() > num.intValue()) {
                    ((Fragment) listF.get(num.intValue())).onActivityResult(i, i2, intent);
                }
            } else {
                wt6.K("BaseFragment", "嵌套fragment出现问题", new long[]{900, 723});
            }
        }
    }

    public final void onAttach(Context context) {
        super.onAttach(context);
        this.a = new rd2();
        fo2.b(this);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = getContext();
        getArguments();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_recent_list, viewGroup, false);
        this.b = viewInflate;
        return viewInflate;
    }

    public final void onDetach() {
        super.onDetach();
        rd2 rd2Var = this.a;
        if (rd2Var != null) {
            rd2Var.dispose();
            this.a = null;
        }
        fo2.e(this);
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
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

    public final void onPermissionsDenied(int i, List list) {
        uhf.k(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, list);
    }

    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        uhf.A(i, strArr, iArr, this);
    }

    public final void onStart() {
        super.onStart();
        getFragmentManager().o.add(this);
    }

    public final void onStop() {
        super.onStop();
        getFragmentManager().o.remove(this);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        onFindViews();
        onSetListener();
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
                wt6.F("BaseFragment", "xuwakao, showNoData view is NULL", new long[]{900, 723});
                return;
            }
            View viewFindViewById = view.findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                wt6.F("BaseFragment", "xuwakao, had not set layout id ", new long[]{900, 723});
                return;
            }
            NoDataFragment noDataFragmentS6 = NoDataFragment.S6(0, UiStateKt.toastDefault);
            ((AbsStatusFragment) noDataFragmentS6).a = new wu0();
            a0 childFragmentManager = getChildFragmentManager();
            a aVarF = zk3.f(childFragmentManager, childFragmentManager);
            aVarF.e(viewFindViewById.getId(), noDataFragmentS6, "STATUS_TAG");
            aVarF.i(true, true);
        }
    }

    public final void startActivityForResult(Intent intent, int i) {
        Fragment parentFragment = getParentFragment();
        List listF = (parentFragment != null ? parentFragment.getChildFragmentManager() : getFragmentManager()).c.f();
        if (listF != null) {
            int iIndexOf = listF.indexOf(this);
            if (parentFragment != null && (parentFragment instanceof BaseFragment)) {
                ((BaseFragment) parentFragment).d.push(Integer.valueOf(iIndexOf));
            }
        }
        if (parentFragment == null) {
            super.startActivityForResult(intent, i);
        } else {
            parentFragment.startActivityForResult(intent, i);
        }
    }

    public final void onPermissionsAllGranted() {
    }

    public void onClick(View view) {
    }

    public final void onPermissionsGranted(int i, List list) {
    }
}