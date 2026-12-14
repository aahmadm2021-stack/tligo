package com.wooya.mobile.room.wishgift;

import android.os.Bundle;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import com.wooya.mobile.room.wishgift.WishGiftConfirmDialog;
import defpackage.ebc;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class WishGiftConfirmDialog extends BaseComposeBottomSheetDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1985976559);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        final int i3 = 0;
        final int i4 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("title") : null;
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString("tip") : null;
            Bundle arguments3 = getArguments();
            int i5 = arguments3 != null ? arguments3.getInt("WishGiftConfirmDialog_RESULT_CODE") : 0;
            int i6 = i2 & 14;
            boolean z = i6 == 4;
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (z || objO == rs7Var) {
                objO = new Function0(this) { // from class: xoe
                    public final /* synthetic */ WishGiftConfirmDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i7 = i3;
                        WishGiftConfirmDialog wishGiftConfirmDialog = this.b;
                        switch (i7) {
                            case 0:
                                Bundle arguments4 = wishGiftConfirmDialog.getArguments();
                                Pair pair = new Pair("WishGiftConfirmDialog_RESULT_CODE", Integer.valueOf(arguments4 != null ? arguments4.getInt("WishGiftConfirmDialog_RESULT_CODE") : 0));
                                Bundle arguments5 = wishGiftConfirmDialog.getArguments();
                                wishGiftConfirmDialog.getParentFragmentManager().f0(ep.h(new Pair[]{pair, new Pair("RESULT_INDEX", Integer.valueOf(arguments5 != null ? arguments5.getInt("RESULT_INDEX") : 0))}), "WishGiftConfirmDialog_RESULT");
                                wishGiftConfirmDialog.dismiss();
                                break;
                            default:
                                wishGiftConfirmDialog.dismiss();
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
                objO2 = new Function0(this) { // from class: xoe
                    public final /* synthetic */ WishGiftConfirmDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i7 = i4;
                        WishGiftConfirmDialog wishGiftConfirmDialog = this.b;
                        switch (i7) {
                            case 0:
                                Bundle arguments4 = wishGiftConfirmDialog.getArguments();
                                Pair pair = new Pair("WishGiftConfirmDialog_RESULT_CODE", Integer.valueOf(arguments4 != null ? arguments4.getInt("WishGiftConfirmDialog_RESULT_CODE") : 0));
                                Bundle arguments5 = wishGiftConfirmDialog.getArguments();
                                wishGiftConfirmDialog.getParentFragmentManager().f0(ep.h(new Pair[]{pair, new Pair("RESULT_INDEX", Integer.valueOf(arguments5 != null ? arguments5.getInt("RESULT_INDEX") : 0))}), "WishGiftConfirmDialog_RESULT");
                                wishGiftConfirmDialog.dismiss();
                                break;
                            default:
                                wishGiftConfirmDialog.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            and.m(string, string2, i5, function0, (Function0) objO2, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 28);
        }
    }
}