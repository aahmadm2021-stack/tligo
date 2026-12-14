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
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseDialogFragment;
import com.wooya.mobile.ui.me.bills.dialog.RechargeWaitTipDialog;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.pn3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class RechargeWaitTipDialog extends BaseDialogFragment {
    public pn3 c;

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        pn3 pn3VarBind = pn3.bind(layoutInflater.inflate(R.layout.dialog_recharge_wait_tip, viewGroup, false));
        pn3VarBind.getClass();
        this.c = pn3VarBind;
        ConstraintLayout constraintLayout = pn3VarBind.a;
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
        pn3 pn3Var = this.c;
        if (pn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        pn3Var.b.setOnClickListener(new View.OnClickListener() { // from class: tga
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        pn3 pn3Var2 = this.c;
        if (pn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        pn3Var2.c.setOnClickListener(new View.OnClickListener() { // from class: uga
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_go_in_the_resident_recharge_activity_pop_up_window_v1621);
                int i = CommonWebViewActivity.S;
                RechargeWaitTipDialog rechargeWaitTipDialog = this.a;
                Context contextRequireContext = rechargeWaitTipDialog.requireContext();
                contextRequireContext.getClass();
                ClientConfigure clientConfig = AppGlobalVariable.INSTANCE.getClientConfig();
                f18.H0(contextRequireContext, clientConfig != null ? clientConfig.getRechargeCampaignUrl() : null);
                rechargeWaitTipDialog.dismiss();
            }
        });
        pn3 pn3Var3 = this.c;
        if (pn3Var3 != null) {
            pn3Var3.d.setOnClickListener(new View.OnClickListener() { // from class: vga
                public final void onClick(View view2) {
                    int i = CommonWebViewActivity.S;
                    RechargeWaitTipDialog rechargeWaitTipDialog = this.a;
                    Context contextRequireContext = rechargeWaitTipDialog.requireContext();
                    contextRequireContext.getClass();
                    ClientConfigure clientConfig = AppGlobalVariable.INSTANCE.getClientConfig();
                    f18.H0(contextRequireContext, clientConfig != null ? clientConfig.getRechargeCampaignUrl() : null);
                    rechargeWaitTipDialog.dismiss();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}