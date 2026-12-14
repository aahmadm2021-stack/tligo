package com.tongdaxing.xchat_core.base;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import defpackage.iq9;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

public abstract class BaseMvvmFragment extends Fragment implements rb4, bg4 {
    private rd2 mCompositeDisposable;
    private jm3 mDialogManager;
    private iq9 mListener;

    public void addDisposable(os3 os3Var) {
        if (os3Var == null) {
            return;
        }
        rd2 rd2Var = this.mCompositeDisposable;
        if (rd2Var == null) {
            rd2Var = new rd2();
            this.mCompositeDisposable = rd2Var;
        }
        if (rd2Var != null) {
            rd2Var.b(os3Var);
        }
    }

    public boolean blackStatusBar() {
        return true;
    }

    public void checkPermission(iq9 iq9Var, int i, String... strArr) {
        iq9Var.getClass();
        strArr.getClass();
        this.mListener = iq9Var;
        if (!uhf.w(requireContext(), (String[]) Arrays.copyOf(strArr, strArr.length))) {
            uhf.M(this, getString(i), 123, (String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        iq9 iq9Var2 = this.mListener;
        if (iq9Var2 != null) {
            iq9Var2.e();
        }
    }

    public final void dismissDialog() {
        jm3 jm3Var = this.mDialogManager;
        if (jm3Var != null) {
            jm3Var.b();
        }
    }

    public jm3 getDialogManager() {
        jm3 jm3Var = this.mDialogManager;
        if (jm3Var == null) {
            jm3Var = new jm3(getActivity());
            jm3Var.d = false;
            this.mDialogManager = jm3Var;
        }
        if (jm3Var != null) {
            jm3Var.e = AvRoomDataManager.get().getCurrentRoomInfo() == null ? R.mipmap.ic_dialog_common_confim_bg : R.mipmap.ic_dialog_common_confim_bg2;
        }
        jm3 jm3Var2 = this.mDialogManager;
        jm3Var2.getClass();
        return jm3Var2;
    }

    public boolean isPortraitOrientation() {
        return true;
    }

    public boolean needSteepStateBar() {
        return true;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        fo2.b(this);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new BaseMvvmFragment$onCreateView$$inlined$observeRoomEvent$1(-1L, null, this), 1, (Object) null);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public void onDestroyView() {
        rd2 rd2Var = this.mCompositeDisposable;
        if (rd2Var != null) {
            if (rd2Var.b) {
                rd2Var = null;
            }
            if (rd2Var != null) {
                rd2Var.dispose();
                rd2Var.d();
            }
        }
        jm3 jm3Var = this.mDialogManager;
        if (jm3Var != null) {
            jm3Var.e();
        }
        this.mDialogManager = null;
        fo2.e(this);
        wt6.Y(getClass().getName(), "onDestroy", new long[]{900, 723});
        super.onDestroyView();
    }

    public void onPause() {
        super.onPause();
    }

    public void onPermissionsAllGranted() {
        iq9 iq9Var = this.mListener;
        if (iq9Var != null) {
            iq9Var.e();
        }
    }

    public void onPermissionsDenied(int i, List<String> list) {
        uhf.k(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, list);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        uhf.A(i, strArr, iArr, this);
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public void onResume() {
        super.onResume();
    }

    public void toast(int i) {
        toast(i, 0);
    }

    public void toast(String str) {
        toast(str, 0);
    }

    public void toast(int i, int i2) {
        SingleToastUtil.showToast(i, i2);
    }

    public void toast(String str, int i) {
        SingleToastUtil.showToast(str, i);
    }

    public void onReceiveChatRoomEvent(RoomEvent roomEvent) {
    }

    public void onPermissionsGranted(int i, List<String> list) {
    }
}