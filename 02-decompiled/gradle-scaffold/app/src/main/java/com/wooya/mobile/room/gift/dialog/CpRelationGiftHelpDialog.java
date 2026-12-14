package com.wooya.mobile.room.gift.dialog;

import android.os.Bundle;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.a82;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: CpRelationGiftHelpDialog
 */

public final class CpRelationGiftHelpDialog extends BaseComposeDialogFragment {
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1717943662);
        int i2 = 4;
        int i3 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            Bundle arguments = getArguments();
            int i4 = arguments != null ? arguments.getInt("relation_type") : 22;
            Bundle arguments2 = getArguments();
            String string = arguments2 != null ? arguments2.getString("gift_name") : null;
            if (string == null) {
                string = UiStateKt.toastDefault;
            }
            boolean z = (i3 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new p81(this, 19);
                um5Var.k0(objO);
            }
            r10.a(i4, 0, um5Var, string, (Function0) objO);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new a82(this, i, i2);
        }
    }
}