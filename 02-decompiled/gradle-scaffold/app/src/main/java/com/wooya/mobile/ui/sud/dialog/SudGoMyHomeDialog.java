package com.wooya.mobile.ui.sud.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.ui.sud.domino.dialog.DominoStartHelpDialog;
import defpackage.chc;
import defpackage.hq3;
import defpackage.y8b;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;

public final class SudGoMyHomeDialog extends SudBaseBottomSheetDialogFragment {
    public final ta7 d = a.b(new y8b(21));

    /* JADX WARN: Code duplicated, block: B:50:0x0289  */
    /* JADX WARN: Code duplicated, block: B:52:0x028d  */
    @Override // com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment
    public final void W6(kd2 kd2Var, int i) {
        int i2;
        boolean z;
        Object objO;
        SudGoMyHomeDialog sudGoMyHomeDialog = this;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(669294371);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? um5Var.f(sudGoMyHomeDialog) : um5Var.h(sudGoMyHomeDialog) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarE);
            uc2.r0.getClass();
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(d67.T);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, e08.i);
            ep.P(um5Var, oq9VarL, e08.h);
            ep.P(um5Var, Integer.valueOf(iHashCode), e08.j);
            ep.N(um5Var);
            ep.P(um5Var, el8VarA, e08.g);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 86) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarM = bzb.m(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0(f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 191) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 126) / 375.0f));
            String strX6 = sudGoMyHomeDialog.X6();
            GameConfigBean.Companion companion = GameConfigBean.Companion;
            n10.f(n10.e0(strX6.equals(companion.getGAME_MARK_LUDO()) ? R.mipmap.ic_sud_ludu_game_open_dialog_title3 : R.mipmap.ic_sud_domino_game_open_dialog_title3, um5Var, 0), UiStateKt.toastDefault, el8VarM, (wl) null, km2.g, 0.0f, (m52) null, um5Var, 24632, 104);
            c6d.a(rja.H(um5Var, R.string.sud_game_none), n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 2), sudGoMyHomeDialog.X6().equals(companion.getGAME_MARK_LUDO()) ? n10.d(4282691151L) : n10.d(4289889008L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 0, 0, 261096);
            um5Var = um5Var;
            el8 el8VarN = bzb.n(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 52) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 230) / 375.0f));
            int i3 = X6().equals(companion.getGAME_MARK_LUDO()) ? R.mipmap.ic_sud_ludu_game_open_dialog_confim1 : R.mipmap.ic_sud_domino_game_open_dialog_confim1;
            String strH = rja.H(um5Var, R.string.go_to_my_room_open);
            if ((i2 & 14) != 4) {
                if ((i2 & 8) != 0) {
                    sudGoMyHomeDialog = this;
                    if (um5Var.h(sudGoMyHomeDialog)) {
                    }
                    objO = um5Var.O();
                    if (z || objO == id2.a) {
                        objO = new h3b(sudGoMyHomeDialog, 18);
                        um5Var.k0(objO);
                    }
                    chc.c(el8VarN, i3, strH, (Function0) objO, um5Var, 0);
                    um5Var.p(true);
                } else {
                    sudGoMyHomeDialog = this;
                }
                z = false;
                objO = um5Var.O();
                if (z) {
                    objO = new h3b(sudGoMyHomeDialog, 18);
                    um5Var.k0(objO);
                } else {
                    objO = new h3b(sudGoMyHomeDialog, 18);
                    um5Var.k0(objO);
                }
                chc.c(el8VarN, i3, strH, (Function0) objO, um5Var, 0);
                um5Var.p(true);
            } else {
                sudGoMyHomeDialog = this;
            }
            z = true;
            objO = um5Var.O();
            if (z) {
                objO = new h3b(sudGoMyHomeDialog, 18);
                um5Var.k0(objO);
            } else {
                objO = new h3b(sudGoMyHomeDialog, 18);
                um5Var.k0(objO);
            }
            chc.c(el8VarN, i3, strH, (Function0) objO, um5Var, 0);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new hq3(sudGoMyHomeDialog, i, 13);
        }
    }

    @Override // com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment
    public final String X6() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("gameMark")) == null) ? UiStateKt.toastDefault : string;
    }

    @Override // com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment
    public final void Y6() {
        new DominoStartHelpDialog().show(getParentFragmentManager(), "DominoStartHelpDialog");
    }
}