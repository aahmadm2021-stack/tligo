package com.wooya.mobile.ui.dynamic.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.dynamic.dialog.DynamicTopicHelpDialog;
import defpackage.a82;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class DynamicTopicHelpDialog extends BaseComposeBottomSheetDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1628309044);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        final int i3 = 0;
        final int i4 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            Bundle arguments = getArguments();
            int i5 = arguments != null ? arguments.getInt("color", -1) : -1;
            Bundle arguments2 = getArguments();
            boolean z = arguments2 != null ? arguments2.getBoolean("showCreate") : false;
            int i6 = i2 & 14;
            boolean z2 = i6 == 4;
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (z2 || objO == rs7Var) {
                objO = new Function0(this) { // from class: q94
                    public final /* synthetic */ DynamicTopicHelpDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i7 = i3;
                        DynamicTopicHelpDialog dynamicTopicHelpDialog = this.b;
                        switch (i7) {
                            case 0:
                                dynamicTopicHelpDialog.dismiss();
                                break;
                            default:
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.not_established_publish_dynamics_1660);
                                int i8 = DynamicCreateActivity.J;
                                Context contextRequireContext = dynamicTopicHelpDialog.requireContext();
                                contextRequireContext.getClass();
                                contextRequireContext.startActivity(new Intent(contextRequireContext, DynamicCreateActivity.class));
                                dynamicTopicHelpDialog.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO);
            }
            Function0 function0 = (Function0) objO;
            i3 = i6 == 4 ? 1 : 0;
            Object objO2 = um5Var.O();
            if (i3 != 0 || objO2 == rs7Var) {
                objO2 = new Function0(this) { // from class: q94
                    public final /* synthetic */ DynamicTopicHelpDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i7 = i4;
                        DynamicTopicHelpDialog dynamicTopicHelpDialog = this.b;
                        switch (i7) {
                            case 0:
                                dynamicTopicHelpDialog.dismiss();
                                break;
                            default:
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.not_established_publish_dynamics_1660);
                                int i8 = DynamicCreateActivity.J;
                                Context contextRequireContext = dynamicTopicHelpDialog.requireContext();
                                contextRequireContext.getClass();
                                contextRequireContext.startActivity(new Intent(contextRequireContext, DynamicCreateActivity.class));
                                dynamicTopicHelpDialog.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            br.b(i5, z, function0, (Function0) objO2, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new a82(this, i, 24);
        }
    }
}