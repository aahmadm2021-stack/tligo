package com.wooya.mobile.room.honor;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.room.honor.HonorThroneRuleDialog;
import defpackage.gt4;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class HonorThroneRuleDialog extends BaseComposeDialogFragment {
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1018774112);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        final int i3 = 0;
        final int i4 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            int i5 = i2 & 14;
            boolean z = i5 == 4;
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (z || objO == rs7Var) {
                objO = new Function0(this) { // from class: x16
                    public final /* synthetic */ HonorThroneRuleDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i6 = i3;
                        HonorThroneRuleDialog honorThroneRuleDialog = this.b;
                        switch (i6) {
                            case 0:
                                honorThroneRuleDialog.W6();
                                break;
                            default:
                                honorThroneRuleDialog.W6();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean z2 = i5 == 4;
            Object objO2 = um5Var.O();
            if (z2 || objO2 == rs7Var) {
                objO2 = new Function0(this) { // from class: x16
                    public final /* synthetic */ HonorThroneRuleDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i6 = i4;
                        HonorThroneRuleDialog honorThroneRuleDialog = this.b;
                        switch (i6) {
                            case 0:
                                honorThroneRuleDialog.W6();
                                break;
                            default:
                                honorThroneRuleDialog.W6();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            hme.e(function0, (Function0) objO2, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(this, i, 17);
        }
    }

    public final int T6() {
        return 80;
    }

    public final void V6(Window window) {
        super.V6(window);
        window.setLayout(-1, -2);
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        FragmentActivity activity;
        dialogInterface.getClass();
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("showOpen") || !isAdded() || (activity = getActivity()) == null) {
            return;
        }
        a0 parentFragmentManager = getParentFragmentManager();
        parentFragmentManager.getClass();
        if (activity.isFinishing() || activity.isDestroyed() || parentFragmentManager.Q() || parentFragmentManager.E("HonorThroneOpenDialog") != null) {
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
        HonorThroneOpenDialog honorThroneOpenDialog = new HonorThroneOpenDialog();
        honorThroneOpenDialog.setArguments(ep.h(new Pair[]{new Pair("roomId", Long.valueOf(roomId))}));
        honorThroneOpenDialog.show(parentFragmentManager, "HonorThroneOpenDialog");
    }
}