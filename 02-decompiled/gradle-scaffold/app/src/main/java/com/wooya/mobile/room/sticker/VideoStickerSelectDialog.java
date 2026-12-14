package com.wooya.mobile.room.sticker;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import com.wooya.mobile.room.sticker.viewmodel.VideoStickerSelectDialogViewModel;
import defpackage.b9d;
import defpackage.ebc;
import defpackage.n3e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class VideoStickerSelectDialog extends BaseComposeBottomSheetDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1004048143);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (z || objO == obj) {
                objO = new b9d(this, 27);
                um5Var.k0(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean z2 = i3 == 4;
            Object objO2 = um5Var.O();
            if (z2 || objO2 == obj) {
                objO2 = new n3e(this, 6);
                um5Var.k0(objO2);
            }
            hvf.h((VideoStickerSelectDialogViewModel) null, function0, (Function1) objO2, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 25);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        View viewFindViewById = dialog != null ? dialog.findViewById(R.id.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout == null) {
            return;
        }
        BottomSheetBehavior.C(frameLayout).L = false;
    }
}