package com.wooya.mobile.ui.sud.ludo.dialog;

import android.os.Bundle;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.sud.bean.SudGameInfoBean;
import com.tongdaxing.xchat_core.sud.ludo.LudoGameConfigBean;
import com.tongdaxing.xchat_core.sud.ludo.LudoGameParamsBean;
import com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment;
import com.wooya.mobile.ui.sud.ludo.dialog.LudoPlayerLobbyDialog;
import com.wooya.mobile.ui.sud.ludo.dialog.LudoStartConfigDialog;
import com.wooya.mobile.ui.sud.ludo.viewmodel.b;
import defpackage.hq3;
import defpackage.wz7;
import defpackage.yz7;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class LudoStartConfigDialog extends SudBaseBottomSheetDialogFragment {
    public final ta7 d = kotlin.a.b(new wz7(this, 0));
    public final ta7 e = kotlin.a.b(new wz7(this, 1));
    public final ta7 f = kotlin.a.b(new wz7(this, 2));
    public final ta7 g = kotlin.a.b(new wz7(this, 3));
    public com.wooya.mobile.ui.sud.ludo.viewmodel.b h;

    @Override // com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment
    public final void W6(kd2 kd2Var, int i) {
        int i2;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1552103295);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (um5Var.h(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        final int i4 = 0;
        final int i5 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, 1217617008);
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (zH || objO == obj) {
                objO = new Function1(this) { // from class: xz7
                    public final /* synthetic */ LudoStartConfigDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj2) {
                        int i6 = i4;
                        LudoStartConfigDialog ludoStartConfigDialog = this.b;
                        switch (i6) {
                            case 0:
                                ((mv2) obj2).getClass();
                                return new b(((Number) ludoStartConfigDialog.d.getValue()).longValue(), (String) ludoStartConfigDialog.e.getValue(), (LudoGameParamsBean) ludoStartConfigDialog.f.getValue(), (LudoGameConfigBean) ludoStartConfigDialog.g.getValue());
                            default:
                                SudGameInfoBean sudGameInfoBean = (SudGameInfoBean) obj2;
                                sudGameInfoBean.getClass();
                                long jLongValue = ((Number) ludoStartConfigDialog.d.getValue()).longValue();
                                String str = (String) ludoStartConfigDialog.e.getValue();
                                str.getClass();
                                Bundle bundleH = ep.h(new Pair[]{new Pair("roomId", Long.valueOf(jLongValue)), new Pair("gameMark", str), new Pair("gameInfo", sudGameInfoBean)});
                                LudoPlayerLobbyDialog ludoPlayerLobbyDialog = new LudoPlayerLobbyDialog();
                                ludoPlayerLobbyDialog.setArguments(bundleH);
                                ludoPlayerLobbyDialog.show(ludoStartConfigDialog.getParentFragmentManager(), "LudoPlayerLobbyDialog");
                                try {
                                    ludoStartConfigDialog.dismissAllowingStateLoss();
                                    break;
                                } catch (Exception unused) {
                                }
                                return Unit.a;
                        }
                    }
                };
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, com.wooya.mobile.ui.sud.ludo.viewmodel.b.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            com.wooya.mobile.ui.sud.ludo.viewmodel.b bVar = (com.wooya.mobile.ui.sud.ludo.viewmodel.b) dl6.W(hkaVar.b(com.wooya.mobile.ui.sud.ludo.viewmodel.b.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            this.h = bVar;
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new Function1(this) { // from class: xz7
                    public final /* synthetic */ LudoStartConfigDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj2) {
                        int i6 = i5;
                        LudoStartConfigDialog ludoStartConfigDialog = this.b;
                        switch (i6) {
                            case 0:
                                ((mv2) obj2).getClass();
                                return new b(((Number) ludoStartConfigDialog.d.getValue()).longValue(), (String) ludoStartConfigDialog.e.getValue(), (LudoGameParamsBean) ludoStartConfigDialog.f.getValue(), (LudoGameConfigBean) ludoStartConfigDialog.g.getValue());
                            default:
                                SudGameInfoBean sudGameInfoBean = (SudGameInfoBean) obj2;
                                sudGameInfoBean.getClass();
                                long jLongValue = ((Number) ludoStartConfigDialog.d.getValue()).longValue();
                                String str = (String) ludoStartConfigDialog.e.getValue();
                                str.getClass();
                                Bundle bundleH = ep.h(new Pair[]{new Pair("roomId", Long.valueOf(jLongValue)), new Pair("gameMark", str), new Pair("gameInfo", sudGameInfoBean)});
                                LudoPlayerLobbyDialog ludoPlayerLobbyDialog = new LudoPlayerLobbyDialog();
                                ludoPlayerLobbyDialog.setArguments(bundleH);
                                ludoPlayerLobbyDialog.show(ludoStartConfigDialog.getParentFragmentManager(), "LudoPlayerLobbyDialog");
                                try {
                                    ludoStartConfigDialog.dismissAllowingStateLoss();
                                    break;
                                } catch (Exception unused) {
                                }
                                return Unit.a;
                        }
                    }
                };
                um5Var.k0(objO2);
            }
            Function1 function1 = (Function1) objO2;
            boolean zH3 = um5Var.h(this);
            Object objO3 = um5Var.O();
            if (zH3 || objO3 == obj) {
                objO3 = new wz7(this, i3);
                um5Var.k0(objO3);
            }
            Function0 function0 = (Function0) objO3;
            boolean zH4 = um5Var.h(this);
            Object objO4 = um5Var.O();
            if (zH4 || objO4 == obj) {
                objO4 = new wz7(this, 5);
                um5Var.k0(objO4);
            }
            Function0 function2 = (Function0) objO4;
            boolean zH5 = um5Var.h(this);
            Object objO5 = um5Var.O();
            if (zH5 || objO5 == obj) {
                objO5 = new wz7(this, 6);
                um5Var.k0(objO5);
            }
            yz7.a(bVar, function1, function0, function2, (Function0) objO5, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new hq3(this, i, 7);
        }
    }

    @Override // com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment
    public final String X6() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("gameMark")) == null) ? UiStateKt.toastDefault : string;
    }
}