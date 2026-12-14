package com.wooya.mobile.room.pks.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKMemberInfoBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKResultBean;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.b9d;
import defpackage.ebc;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 */

public final class VideoTeamPKResultDialog extends BaseComposeDialogFragment {
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1950238006);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("data") : null;
            IMRoomVideoPKResultBean iMRoomVideoPKResultBean = serializable instanceof IMRoomVideoPKResultBean ? (IMRoomVideoPKResultBean) serializable : null;
            if (iMRoomVideoPKResultBean == null) {
                um5Var.a0(-1517708991);
                um5Var.p(false);
            } else {
                um5Var.a0(-1517708990);
                List jsonList = JsonParser.parseJsonList(iMRoomVideoPKResultBean.redTeamReceive, IMRoomVideoPKMemberInfoBean.class);
                List jsonList2 = JsonParser.parseJsonList(iMRoomVideoPKResultBean.blueTeamReceive, IMRoomVideoPKMemberInfoBean.class);
                boolean z = (i2 & 14) == 4;
                Object objO = um5Var.O();
                if (z || objO == id2.a) {
                    objO = new b9d(this, 28);
                    um5Var.k0(objO);
                }
                a.a(iMRoomVideoPKResultBean, jsonList, jsonList2, (Function0) objO, um5Var, 0);
                um5Var.p(false);
            }
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 26);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
    }

    public final void show(a0 a0Var, String str) {
        androidx.fragment.app.a aVarF = zk3.f(a0Var, a0Var);
        ((kg5) aVarF).p = true;
        aVarF.d(0, this, str, 1);
        aVarF.i(true, true);
    }
}