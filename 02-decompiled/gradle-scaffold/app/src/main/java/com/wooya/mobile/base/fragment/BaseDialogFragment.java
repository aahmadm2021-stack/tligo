package com.wooya.mobile.base.fragment;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import defpackage.au0;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

public class BaseDialogFragment extends AppCompatDialogFragment implements rb4 {
    public boolean a;
    public iq9 b;

    public final void checkPermission(iq9 iq9Var, int i, String... strArr) {
        this.b = iq9Var;
        if (!uhf.w(getContext(), (String[]) Arrays.copyOf(strArr, strArr.length))) {
            uhf.M(this, getString(R.string.ask_again), 123, (String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        iq9 iq9Var2 = this.b;
        if (iq9Var2 != null) {
            iq9Var2.e();
        }
    }

    public void dismiss() {
        try {
            this.a = false;
            super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super/*androidx.fragment.app.DialogFragment*/.onCancel(dialogInterface);
        this.a = false;
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new au0(contextRequireContext);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final void onDestroy() {
        this.a = false;
        this.b = null;
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public final void onHiddenChanged(boolean z) {
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(z);
        this.a = !z;
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        this.a = false;
    }

    public final void onPermissionsAllGranted() {
        iq9 iq9Var = this.b;
        if (iq9Var != null) {
            iq9Var.getClass();
            iq9Var.e();
        }
    }

    public final void onPermissionsDenied(int i, List list) {
        list.getClass();
        uhf.k(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, list);
    }

    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
        uhf.A(i, strArr, iArr, this);
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        this.a = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        view.getClass();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            da1.b(window, setGravity() == 80 ? -1 : 0, true, true);
        }
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
    }

    public int setGravity() {
        return 80;
    }

    public void show(a0 a0Var, String str) {
        a aVarF = zk3.f(a0Var, a0Var);
        ((kg5) aVarF).f = 4097;
        aVarF.d(0, this, str, 1);
        aVarF.c();
        aVarF.i(true, true);
    }

    public final void onPermissionsGranted(int i, List list) {
    }
}