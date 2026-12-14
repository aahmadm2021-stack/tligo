package com.wooya.mobile.ui.club.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import com.wooya.mobile.ui.club.dialog.DynamicClubHelpDialog;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import defpackage.a82;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class DynamicClubHelpDialog extends BaseComposeBottomSheetDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1406013368);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        final int i3 = 0;
        final int i4 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            Bundle arguments = getArguments();
            int i5 = arguments != null ? arguments.getInt("color", -1) : -1;
            int i6 = i2 & 14;
            boolean z = i6 == 4;
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (z || objO == rs7Var) {
                objO = new Function0(this) { // from class: e14
                    public final /* synthetic */ DynamicClubHelpDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i7 = i3;
                        DynamicClubHelpDialog dynamicClubHelpDialog = this.b;
                        switch (i7) {
                            case 0:
                                dynamicClubHelpDialog.dismiss();
                                break;
                            default:
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.not_established_publish_dynamics_1660);
                                int i8 = DynamicCreateActivity.J;
                                Context contextRequireContext = dynamicClubHelpDialog.requireContext();
                                contextRequireContext.getClass();
                                contextRequireContext.startActivity(new Intent(contextRequireContext, DynamicCreateActivity.class));
                                dynamicClubHelpDialog.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean z2 = i6 == 4;
            Object objO2 = um5Var.O();
            if (z2 || objO2 == rs7Var) {
                objO2 = new Function0(this) { // from class: e14
                    public final /* synthetic */ DynamicClubHelpDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i7 = i4;
                        DynamicClubHelpDialog dynamicClubHelpDialog = this.b;
                        switch (i7) {
                            case 0:
                                dynamicClubHelpDialog.dismiss();
                                break;
                            default:
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.not_established_publish_dynamics_1660);
                                int i8 = DynamicCreateActivity.J;
                                Context contextRequireContext = dynamicClubHelpDialog.requireContext();
                                contextRequireContext.getClass();
                                contextRequireContext.startActivity(new Intent(contextRequireContext, DynamicCreateActivity.class));
                                dynamicClubHelpDialog.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            l3f.a(i5, function0, (Function0) objO2, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new a82(this, i, 18);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment, com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onStart() {
        super.onStart();
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            View viewFindViewById = dialog != null ? dialog.findViewById(R.id.design_bottom_sheet) : null;
            FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
            if (frameLayout == null) {
                return;
            }
            BottomSheetBehavior.C(frameLayout).L = false;
        }
    }
}