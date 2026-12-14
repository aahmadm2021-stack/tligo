package com.wooya.mobile.ui.me.bills.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.netease.nim.uikit.common.util.sys.ClipboardUtil;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseDialogFragment;
import com.wooya.mobile.ui.me.bills.dialog.RechargeHelpTipDialog;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.on3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class RechargeHelpTipDialog extends BaseDialogFragment {
    public on3 c;

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        on3 on3VarBind = on3.bind(layoutInflater.inflate(R.layout.dialog_recharge_help_tip, viewGroup, false));
        on3VarBind.getClass();
        this.c = on3VarBind;
        ConstraintLayout constraintLayout = on3VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    public final void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-2, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        setCancelable(false);
        on3 on3Var = this.c;
        if (on3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        on3Var.e.setOnClickListener(new View.OnClickListener() { // from class: pga
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        on3 on3Var2 = this.c;
        if (on3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        on3Var2.b.setOnClickListener(new View.OnClickListener() { // from class: qga
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Recharge_and_retention_pop_up_window_Click_to_copy_the_link_v1621);
                Context contextRequireContext = this.a.requireContext();
                ClientConfigure clientConfig = AppGlobalVariable.INSTANCE.getClientConfig();
                ClipboardUtil.clipboardCopyText(contextRequireContext, clientConfig != null ? clientConfig.getPayerMaxUrl() : null);
                SingleToastUtil.showToast(R.string.message_view_copy_success);
            }
        });
        on3 on3Var3 = this.c;
        if (on3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        on3Var3.c.setOnClickListener(new View.OnClickListener() { // from class: rga
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_open_the_recharge_and_retention_pop_up_window_directly_v1621);
                int i = CommonWebViewActivity.S;
                RechargeHelpTipDialog rechargeHelpTipDialog = this.a;
                Context contextRequireContext = rechargeHelpTipDialog.requireContext();
                contextRequireContext.getClass();
                ClientConfigure clientConfig = AppGlobalVariable.INSTANCE.getClientConfig();
                f18.H0(contextRequireContext, clientConfig != null ? clientConfig.getPayerMaxUrl() : null);
                rechargeHelpTipDialog.dismiss();
            }
        });
        on3 on3Var4 = this.c;
        if (on3Var4 != null) {
            on3Var4.d.setOnClickListener(new View.OnClickListener() { // from class: sga
                public final void onClick(View view2) {
                    int i = CommonWebViewActivity.S;
                    RechargeHelpTipDialog rechargeHelpTipDialog = this.a;
                    Context contextRequireContext = rechargeHelpTipDialog.requireContext();
                    contextRequireContext.getClass();
                    ClientConfigure clientConfig = AppGlobalVariable.INSTANCE.getClientConfig();
                    f18.H0(contextRequireContext, clientConfig != null ? clientConfig.getPayerMaxUrl() : null);
                    rechargeHelpTipDialog.dismiss();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}