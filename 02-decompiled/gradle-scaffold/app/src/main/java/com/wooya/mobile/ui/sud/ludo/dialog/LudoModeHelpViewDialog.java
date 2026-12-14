package com.wooya.mobile.ui.sud.ludo.dialog;

import com.wooya.mobile.R;

import defpackage.bz7;
import defpackage.gt4;
import defpackage.mb;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

public final class LudoModeHelpViewDialog extends LudoBaseCenterDialog {
    public final ta7 b = kotlin.a.b(new bz7(this, 0));

    @Override // com.wooya.mobile.ui.sud.ludo.dialog.LudoBaseCenterDialog
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1661473569);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (objO == obj) {
                objO = y42.d(new az7[]{new az7(R.mipmap.ic_sud_ludu_game_mode_select_bt1, R.string.sud_ludo_select_mode1, 0, y42.d(new az7[]{new az7(R.mipmap.ic_sud_ludu_game_help_item1, 0, R.string.sud_ludo_mode_help1, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item2, 0, R.string.sud_ludo_mode_help2, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item3, 0, R.string.sud_ludo_mode_help3, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item4, 0, R.string.sud_ludo_mode_help41, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item5, 0, R.string.sud_ludo_mode_help5, (ArrayList) null, 10)}), 4), new az7(R.mipmap.ic_sud_ludu_game_mode_select_bt2, R.string.sud_ludo_select_mode2, 0, y42.d(new az7[]{new az7(R.mipmap.ic_sud_ludu_game_help_item1, 0, R.string.sud_ludo_mode_help1, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item2, 0, R.string.sud_ludo_mode_help2, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item3, 0, R.string.sud_ludo_mode_help3, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item4, 0, R.string.sud_ludo_mode_help42, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item5, 0, R.string.sud_ludo_mode_help5, (ArrayList) null, 10)}), 4), new az7(R.mipmap.ic_sud_ludu_game_mode_select_bt3, R.string.sud_ludo_select_mode3, 0, y42.d(new az7[]{new az7(R.mipmap.ic_sud_ludu_game_help_item1, 0, R.string.sud_ludo_mode_help1, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item2, 0, R.string.sud_ludo_mode_help2, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item3, 0, R.string.sud_ludo_mode_help3, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item4, 0, R.string.sud_ludo_mode_help43, (ArrayList) null, 10), new az7(R.mipmap.ic_sud_ludu_game_help_item5, 0, R.string.sud_ludo_mode_help5, (ArrayList) null, 10)}), 4)});
                um5Var.k0(objO);
            }
            ArrayList arrayList = (ArrayList) objO;
            el8 el8VarE = bzb.e(bl8.a, 1.0f);
            boolean z = (i2 & 14) == 4;
            Object objO2 = um5Var.O();
            if (z || objO2 == obj) {
                objO2 = new bz7(this, i3);
                um5Var.k0(objO2);
            }
            a10.b(el8VarE, true, (Function0) objO2, t23.A(1971862716, new mb(12, this, arrayList), um5Var), um5Var, 3126);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(this, i, 29);
        }
    }
}