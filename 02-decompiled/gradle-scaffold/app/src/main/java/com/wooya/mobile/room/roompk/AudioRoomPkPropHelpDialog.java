package com.wooya.mobile.room.roompk;

import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.bl;
import defpackage.ha;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */

public final class AudioRoomPkPropHelpDialog extends BaseComposeDialogFragment {
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1137313214);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 14;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                objO = new ha(this, i3);
                um5Var.k0(objO);
            }
            fb9.g((Function0) objO, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new bl(this, i, i3);
        }
    }
}