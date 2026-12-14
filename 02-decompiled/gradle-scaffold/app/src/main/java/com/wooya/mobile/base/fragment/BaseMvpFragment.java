package com.wooya.mobile.base.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import com.hule.core.mvp.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NetworkErrorFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.xchat_core.callback.IActivityBase;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import defpackage.c56;
import defpackage.fo2;
import defpackage.h66;
import defpackage.jm3;
import defpackage.os3;
import defpackage.rb4;
import defpackage.rd2;
import defpackage.t3;
import defpackage.wt6;
import defpackage.zk3;
import io.reactivex.exceptions.CompositeException;
import java.util.List;
import java.util.Stack;

public abstract class BaseMvpFragment<V extends h66, P extends t3> extends AbstractMvpFragment<V, P> implements KeyEvent.Callback, c56, IActivityBase, rb4 {
    protected static final int RC_PERM = 123;
    private static final String STATUS_TAG = "STATUS_TAG";
    protected rd2 mCompositeDisposable;
    protected Context mContext;
    private boolean mIsInitView;
    private boolean mIsLoaded;
    private iq9 mListener;
    protected View mView;
    protected boolean isLazyLoaded = false;
    private boolean isClickReload = true;
    protected boolean isCreateView = false;
    private boolean mIsDestroyView = true;
    public Stack<Integer> activityForResult = new Stack<>();
    protected jm3 mDialogManager = null;

    public void C0() {
        finish();
    }

    public void addDisposable(os3 os3Var) {
        rd2 rd2Var = this.mCompositeDisposable;
        if (rd2Var == null || os3Var == null) {
            return;
        }
        rd2Var.b(os3Var);
    }

    public boolean checkActivityValid() {
        return UIUtils.checkActivityValid(getActivity());
    }

    public void checkPermission(iq9 iq9Var, int i, String... strArr) {
        if (getContext() == null) {
            return;
        }
        this.mListener = iq9Var;
        if (!uhf.w(getContext(), strArr)) {
            uhf.M(this, getString(i), 123, strArr);
            return;
        }
        iq9 iq9Var2 = this.mListener;
        if (iq9Var2 != null) {
            iq9Var2.e();
        }
    }

    public int dialogBgImageId() {
        return AvRoomDataManager.get().getCurrentRoomInfo() == null ? R.mipmap.ic_dialog_common_confim_bg : R.mipmap.ic_dialog_common_confim_bg2;
    }

    public void dismissDialog() {
        if (UIUtils.checkActivityValid(getActivity()) && getDialogManager() != null) {
            getDialogManager().b();
        }
    }

    public void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public Fragment getCustomNoDataFragment() {
        return null;
    }

    public jm3 getDialogManager() {
        if (getActivity() == null) {
            return null;
        }
        if (getActivity() instanceof BaseMvpActivity) {
            return ((BaseMvpActivity) getActivity()).getDialogManager();
        }
        if (this.mDialogManager == null) {
            jm3 jm3Var = new jm3(getActivity());
            this.mDialogManager = jm3Var;
            jm3Var.d = false;
            jm3Var.e = dialogBgImageId();
        }
        return this.mDialogManager;
    }

    public Fragment getFragmentInParent() {
        Fragment parentFragment = getParentFragment();
        List listF = (parentFragment != null ? parentFragment.getChildFragmentManager() : getFragmentManager()).c.f();
        if (listF != null) {
            int iIndexOf = listF.indexOf(this);
            if (parentFragment != null && (parentFragment instanceof BaseMvpFragment)) {
                ((BaseMvpFragment) parentFragment).activityForResult.push(Integer.valueOf(iIndexOf));
            }
        }
        return parentFragment;
    }

    public View.OnClickListener getLoadListener() {
        return new lw0(this);
    }

    public int getNoDataLayoutId() {
        return R.layout.fragment_no_data;
    }

    public abstract int getRootLayoutId();

    public void hideStatus() throws IllegalStateException {
        Fragment fragmentE = getChildFragmentManager().E(STATUS_TAG);
        if (fragmentE == null) {
            wt6.F(this.TAG, "xuwakao, status fragment is NULL", 900, 723);
            return;
        }
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        a aVar = new a(childFragmentManager);
        aVar.n(fragmentE);
        aVar.i(true, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        restoreState(bundle);
        initiate();
        this.mIsInitView = true;
        if (getUserVisibleHint() && !this.mIsLoaded && this.mIsDestroyView) {
            this.mIsDestroyView = false;
            onLazyLoadData();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws IllegalStateException {
        while (!this.activityForResult.isEmpty()) {
            Integer num = (Integer) this.activityForResult.pop();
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
                wt6.F(this.TAG, "嵌套fragment出现问题", 900, 723);
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        fo2.b(this);
    }

    public View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void onCheckBlacklistFailed(String str) {
        toast(str);
    }

    @Override // com.hule.core.mvp.base.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mCompositeDisposable = new rd2();
        this.mContext = getContext();
        onInitArguments(getArguments());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnBindView = onBindView(layoutInflater, viewGroup);
        if (viewOnBindView == null) {
            this.mView = layoutInflater.inflate(getRootLayoutId(), viewGroup, false);
        } else {
            this.mView = viewOnBindView;
        }
        onFindViews();
        return this.mView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() throws CompositeException, RuntimeException {
        this.isCreateView = false;
        rd2 rd2Var = this.mCompositeDisposable;
        if (rd2Var != null) {
            rd2Var.dispose();
            this.mCompositeDisposable = null;
        }
        jm3 jm3Var = this.mDialogManager;
        if (jm3Var != null) {
            jm3Var.e();
            this.mDialogManager = null;
        }
        this.mIsDestroyView = true;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        fo2.e(this);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 82) {
            showOptionsMenu();
        }
        if (i == 25) {
            ((AudioManager) requireContext().getApplicationContext().getSystemService("audio")).adjustStreamVolume(0, -1, 5);
            return true;
        }
        if (i != 24) {
            return false;
        }
        ((AudioManager) requireContext().getApplicationContext().getSystemService("audio")).adjustStreamVolume(0, 1, 5);
        return true;
    }

    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return false;
    }

    public boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        return false;
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return false;
    }

    public void onLazyLoadData() {
        this.isLazyLoaded = true;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // defpackage.rb4
    public void onPermissionsAllGranted() {
        iq9 iq9Var = this.mListener;
        if (iq9Var != null) {
            iq9Var.e();
        }
    }

    @Override // defpackage.rb4
    public void onPermissionsDenied(int i, List<String> list) {
        if (isAdded()) {
            uhf.k(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, list);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        uhf.A(i, strArr, iArr, this);
    }

    @Override // com.hule.core.mvp.base.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.isCreateView = true;
        onSetListener();
    }

    public void setClickReload(boolean z) {
        this.isClickReload = z;
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            this.mIsLoaded = false;
            return;
        }
        if (this.mIsInitView && !this.mIsLoaded && this.mIsDestroyView) {
            this.mIsDestroyView = false;
            this.mIsLoaded = true;
            onLazyLoadData();
        }
    }

    public void showDialog(BaseDialogFragment baseDialogFragment) {
        if (!UIUtils.checkActivityValid(getActivity()) || baseDialogFragment == null) {
            return;
        }
        baseDialogFragment.show(getChildFragmentManager(), getClass().getSimpleName());
    }

    public void showDialogFragment(DialogFragment dialogFragment) {
        if (!UIUtils.checkActivityValid(getActivity()) || dialogFragment == null) {
            return;
        }
        dialogFragment.show(getChildFragmentManager(), dialogFragment.getClass().getSimpleName());
    }

    public void showLoading(View view, int i, int i2, int i3) throws IllegalStateException {
        View viewFindViewById;
        if (!checkActivityValid() || view == null || (viewFindViewById = view.findViewById(R.id.status_layout)) == null || viewFindViewById.getId() == -1) {
            return;
        }
        LoadingFragment loadingFragmentS6 = i3 == 0 ? LoadingFragment.S6(i, i2) : LoadingFragment.T6(i, i2, i3);
        a0 childFragmentManager = getChildFragmentManager();
        a aVarF = zk3.f(childFragmentManager, childFragmentManager);
        aVarF.e(viewFindViewById.getId(), loadingFragmentS6, STATUS_TAG);
        aVarF.i(true, true);
    }

    public void showNetworkErr() throws IllegalStateException {
        if (checkActivityValid()) {
            if (getView() == null) {
                wt6.F(this.TAG, "xuwakao, showNetworkErr view is NULL", 900, 723);
                return;
            }
            View viewFindViewById = getView().findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                wt6.F(this.TAG, "xuwakao, had not set layout id ", 900, 723);
                return;
            }
            Fragment fragmentS6 = NetworkErrorFragment.S6(this.isClickReload);
            fragmentS6.R6(getLoadListener());
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            a aVar = new a(childFragmentManager);
            aVar.e(viewFindViewById.getId(), fragmentS6, STATUS_TAG);
            aVar.i(true, true);
        }
    }

    public void showNoData(View view, int i, CharSequence charSequence) throws IllegalStateException {
        if (checkActivityValid()) {
            if (view == null) {
                wt6.F(this.TAG, "xuwakao, showNoData view is NULL", 900, 723);
                return;
            }
            View viewFindViewById = view.findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                wt6.F(this.TAG, "xuwakao, had not set layout id ", 900, 723);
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
            Fragment fragmentT6 = NoDataFragment.T6(i, charSequence, this.isClickReload, getNoDataLayoutId());
            fragmentT6.R6(getLoadListener());
            a0 childFragmentManager2 = getChildFragmentManager();
            childFragmentManager2.getClass();
            a aVar = new a(childFragmentManager2);
            aVar.e(viewFindViewById.getId(), fragmentT6, STATUS_TAG);
            aVar.i(true, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void startActivityForResult(Intent intent, int i) {
        Fragment fragmentInParent = getFragmentInParent();
        if (fragmentInParent == null) {
            super.startActivityForResult(intent, i);
        } else {
            fragmentInParent.startActivityForResult(intent, i);
        }
    }

    public void toast(int i) {
        toast(i, 0);
    }

    public void toast(String str) {
        toast(str, 0);
    }

    public void toast(int i, int i2) {
        SingleToastUtil.showToast(i);
    }

    public void toast(String str, int i) {
        SingleToastUtil.showToast(str, i);
    }

    public void onReloadData() {
    }

    public void showOptionsMenu() {
    }

    public void onInitArguments(Bundle bundle) {
    }

    public void restoreState(Bundle bundle) {
    }

    public void showDialogFragment(BaseStatusDialogFragment baseStatusDialogFragment) {
        if (!UIUtils.checkActivityValid(getActivity()) || baseStatusDialogFragment == null) {
            return;
        }
        baseStatusDialogFragment.show(getChildFragmentManager(), baseStatusDialogFragment.getClass().getSimpleName());
    }

    @Override // defpackage.rb4
    public void onPermissionsGranted(int i, List<String> list) {
    }

    @Override // defpackage.c56
    public void showLoading(int i, int i2) throws IllegalStateException {
        showLoading(getView(), i, i2);
    }

    public void showLoading(View view, int i, int i2) throws IllegalStateException {
        showLoading(view, i, i2, 0);
    }

    public void showLoading(View view) throws IllegalStateException {
        showLoading(view, 0, 0);
    }

    public void showNoData(CharSequence charSequence) throws IllegalStateException {
        showNoData(0, charSequence);
    }

    @Override // defpackage.c56
    public void showNoData(int i, CharSequence charSequence) throws IllegalStateException {
        showNoData(getView(), i, charSequence);
    }

    public void showNoData() throws IllegalStateException {
        showNoData(0, "");
    }
}