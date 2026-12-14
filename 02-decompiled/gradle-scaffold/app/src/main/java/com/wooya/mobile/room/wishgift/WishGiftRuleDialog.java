package com.wooya.mobile.room.wishgift;

import com.wooya.mobile.R;

import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import defpackage.b9e;
import defpackage.lpe;
import defpackage.q50;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class WishGiftRuleDialog extends BaseComposeBottomSheetDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1285720645);
        int i2 = 4;
        int i3 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            int[] iArr = {R.string.wish_gift_rule_tip1, R.string.wish_gift_rule_tip2, R.string.wish_gift_rule_tip3, R.string.wish_gift_rule_tip4, R.string.wish_gift_rule_tip5};
            boolean z = (i3 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new b9e(this, i2);
                um5Var.k0(objO);
            }
            q50.n(iArr, (Function0) objO, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new lpe(this, i, 3);
        }
    }
}