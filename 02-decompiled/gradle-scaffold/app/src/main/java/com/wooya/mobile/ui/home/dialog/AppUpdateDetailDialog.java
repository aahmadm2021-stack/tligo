package com.wooya.mobile.ui.home.dialog;

import com.wooya.mobile.R;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.user.bean.update.CheckUpdataBean;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.ui.home.dialog.AppUpdateDetailDialog;
import defpackage.il3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class AppUpdateDetailDialog extends BaseCustomDialogFragment {
    public CheckUpdataBean d;
    public final WeakReferenceDelegate e = new WeakReferenceDelegate();
    public il3 f;
    public static final /* synthetic */ kx6[] h = {new MutablePropertyReference1Impl(AppUpdateDetailDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/ui/home/dialog/AppUpdateDetailDialogDelegate;", 0)};
    public static final tyd g = new tyd(11);

    public final void V6(o20 o20Var) {
        this.e.setValue(this, h[0], o20Var);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void dismiss() {
        CheckUpdataBean checkUpdataBean = this.d;
        if (checkUpdataBean == null) {
            Intrinsics.h("checkUpdataBean");
            throw null;
        }
        if (checkUpdataBean.isForeUpdate()) {
            o20 o20Var = (o20) this.e.getValue(this, h[0]);
            if (o20Var != null) {
                o20Var.h0();
            }
        } else {
            ml2.F("updataDialogDissTime", Long.valueOf(System.currentTimeMillis()));
        }
        super.dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        CheckUpdataBean checkUpdataBean;
        if (bundle == null || (checkUpdataBean = (CheckUpdataBean) bundle.getParcelable("UPDATE_INFO")) == null) {
            checkUpdataBean = new CheckUpdataBean();
        }
        this.d = checkUpdataBean;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        String versionDesc;
        CheckUpdataBean checkUpdataBean = this.d;
        if (checkUpdataBean == null) {
            Intrinsics.h("checkUpdataBean");
            throw null;
        }
        setCancelable(!checkUpdataBean.isForeUpdate());
        il3 il3Var = this.f;
        if (il3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = il3Var.b;
        CheckUpdataBean checkUpdataBean2 = this.d;
        if (checkUpdataBean2 == null) {
            Intrinsics.h("checkUpdataBean");
            throw null;
        }
        String updateVersionDesc = checkUpdataBean2.getUpdateVersionDesc();
        if (updateVersionDesc == null || updateVersionDesc.length() == 0) {
            CheckUpdataBean checkUpdataBean3 = this.d;
            if (checkUpdataBean3 == null) {
                Intrinsics.h("checkUpdataBean");
                throw null;
            }
            versionDesc = checkUpdataBean3.getVersionDesc();
        } else {
            CheckUpdataBean checkUpdataBean4 = this.d;
            if (checkUpdataBean4 == null) {
                Intrinsics.h("checkUpdataBean");
                throw null;
            }
            versionDesc = checkUpdataBean4.getUpdateVersionDesc();
        }
        appCompatTextView.setText(versionDesc);
        il3 il3Var2 = this.f;
        if (il3Var2 != null) {
            il3Var2.a.setOnClickListener(new View.OnClickListener() { // from class: n20
                public final void onClick(View view) {
                    tyd tydVar = AppUpdateDetailDialog.g;
                    AppUpdateDetailDialog appUpdateDetailDialog = this.a;
                    o20 o20Var = (o20) appUpdateDetailDialog.e.getValue(appUpdateDetailDialog, AppUpdateDetailDialog.h[0]);
                    if (o20Var != null) {
                        CheckUpdataBean checkUpdataBean5 = appUpdateDetailDialog.d;
                        if (checkUpdataBean5 == null) {
                            Intrinsics.h("checkUpdataBean");
                            throw null;
                        }
                        String downloadUrl = checkUpdataBean5.getDownloadUrl();
                        if (downloadUrl == null) {
                            downloadUrl = "https://www.baidu.com/";
                        }
                        o20Var.U(downloadUrl);
                        throw null;
                    }
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = il3.c;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        il3 il3Var = (il3) hbe.inflateInternal(layoutInflater, R.layout.dialog_layout_app_update_detail, viewGroup, false, (Object) null);
        il3Var.getClass();
        this.f = il3Var;
        View root = il3Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        CheckUpdataBean checkUpdataBean = this.d;
        if (checkUpdataBean == null) {
            Intrinsics.h("checkUpdataBean");
            throw null;
        }
        if (checkUpdataBean.isForeUpdate()) {
            return;
        }
        o20 o20Var = (o20) this.e.getValue(this, h[0]);
        if (o20Var != null) {
            o20Var.a0();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_app_update_detail;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        CheckUpdataBean checkUpdataBean = this.d;
        if (checkUpdataBean != null) {
            return !checkUpdataBean.isForeUpdate();
        }
        Intrinsics.h("checkUpdataBean");
        throw null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -2);
        window.setDimAmount(0.5f);
    }
}