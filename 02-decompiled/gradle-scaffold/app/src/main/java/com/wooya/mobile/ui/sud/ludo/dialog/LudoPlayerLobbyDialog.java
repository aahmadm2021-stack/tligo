package com.wooya.mobile.ui.sud.ludo.dialog;

import android.os.Bundle;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.sud.bean.SudGameInfoBean;
import com.tongdaxing.xchat_core.sud.bean.SudUserInfoBean;
import com.tongdaxing.xchat_core.sud.ludo.LudoGameConfigBean;
import com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment;
import com.wooya.mobile.ui.sud.dialog.SudGameInviteUserTabDialog;
import com.wooya.mobile.ui.sud.domino.dialog.DominoStartHelpDialog;
import com.wooya.mobile.ui.sud.ludo.dialog.LudoPlayerLobbyDialog;
import com.wooya.mobile.ui.sud.ludo.viewmodel.a;
import defpackage.ez7;
import defpackage.hq3;
import defpackage.iy7;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 */

public final class LudoPlayerLobbyDialog extends SudBaseBottomSheetDialogFragment {
    public final ta7 d = kotlin.a.b(new ez7(this, 0));
    public final ta7 e = kotlin.a.b(new ez7(this, 1));
    public final ta7 f = kotlin.a.b(new ez7(this, 2));
    public com.wooya.mobile.ui.sud.ludo.viewmodel.a g;

    public LudoPlayerLobbyDialog() {
        kotlin.a.b(new iy7(8));
    }

    @Override // com.wooya.mobile.ui.sud.dialog.SudBaseBottomSheetDialogFragment
    public final void W6(kd2 kd2Var, int i) {
        int i2;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1877013791);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (um5Var.h(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        final int i4 = 0;
        final int i5 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, -76008745);
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (zH || objO == obj) {
                objO = new Function1(this) { // from class: fz7
                    public final /* synthetic */ LudoPlayerLobbyDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj2) {
                        LudoGameConfigBean ludoGameConfigBean;
                        List<SudUserInfoBean> userList;
                        int i6 = i4;
                        LudoPlayerLobbyDialog ludoPlayerLobbyDialog = this.b;
                        switch (i6) {
                            case 0:
                                ((mv2) obj2).getClass();
                                ta7 ta7Var = ludoPlayerLobbyDialog.f;
                                SudGameInfoBean sudGameInfoBean = (SudGameInfoBean) ta7Var.getValue();
                                if (sudGameInfoBean == null || (ludoGameConfigBean = sudGameInfoBean.getBaseConf()) == null) {
                                    ludoGameConfigBean = new LudoGameConfigBean(0, 0, null, 0, 0, 0, 63, null);
                                }
                                SudGameInfoBean sudGameInfoBean2 = (SudGameInfoBean) ta7Var.getValue();
                                if (sudGameInfoBean2 == null || (userList = sudGameInfoBean2.getUserList()) == null) {
                                    userList = EmptyList.INSTANCE;
                                }
                                return new a(ludoGameConfigBean, userList, (SudGameInfoBean) ta7Var.getValue(), fo2.c(IAuthCore.class).getCurrentUid(), (String) ludoPlayerLobbyDialog.e.getValue(), DemoCache.isSudGameMusicOpen(), 64);
                            default:
                                ((Integer) obj2).getClass();
                                long jLongValue = ((Number) ludoPlayerLobbyDialog.d.getValue()).longValue();
                                String str = (String) ludoPlayerLobbyDialog.e.getValue();
                                Bundle bundle = new Bundle();
                                bundle.putLong("roomId", jLongValue);
                                bundle.putString("gameMark", str);
                                SudGameInviteUserTabDialog sudGameInviteUserTabDialog = new SudGameInviteUserTabDialog();
                                sudGameInviteUserTabDialog.setArguments(bundle);
                                sudGameInviteUserTabDialog.show(ludoPlayerLobbyDialog.getParentFragmentManager(), "SudGameInviteUserTabDialog");
                                return Unit.a;
                        }
                    }
                };
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, com.wooya.mobile.ui.sud.ludo.viewmodel.a.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            this.g = (com.wooya.mobile.ui.sud.ludo.viewmodel.a) dl6.W(hkaVar.b(com.wooya.mobile.ui.sud.ludo.viewmodel.a.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            boolean z = AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin();
            com.wooya.mobile.ui.sud.ludo.viewmodel.a aVar = this.g;
            if (aVar == null) {
                Intrinsics.h("viewModel");
                throw null;
            }
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new ez7(this, 3);
                um5Var.k0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zH3 = um5Var.h(this);
            Object objO3 = um5Var.O();
            if (zH3 || objO3 == obj) {
                objO3 = new Function1(this) { // from class: fz7
                    public final /* synthetic */ LudoPlayerLobbyDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj2) {
                        LudoGameConfigBean ludoGameConfigBean;
                        List<SudUserInfoBean> userList;
                        int i6 = i5;
                        LudoPlayerLobbyDialog ludoPlayerLobbyDialog = this.b;
                        switch (i6) {
                            case 0:
                                ((mv2) obj2).getClass();
                                ta7 ta7Var = ludoPlayerLobbyDialog.f;
                                SudGameInfoBean sudGameInfoBean = (SudGameInfoBean) ta7Var.getValue();
                                if (sudGameInfoBean == null || (ludoGameConfigBean = sudGameInfoBean.getBaseConf()) == null) {
                                    ludoGameConfigBean = new LudoGameConfigBean(0, 0, null, 0, 0, 0, 63, null);
                                }
                                SudGameInfoBean sudGameInfoBean2 = (SudGameInfoBean) ta7Var.getValue();
                                if (sudGameInfoBean2 == null || (userList = sudGameInfoBean2.getUserList()) == null) {
                                    userList = EmptyList.INSTANCE;
                                }
                                return new a(ludoGameConfigBean, userList, (SudGameInfoBean) ta7Var.getValue(), fo2.c(IAuthCore.class).getCurrentUid(), (String) ludoPlayerLobbyDialog.e.getValue(), DemoCache.isSudGameMusicOpen(), 64);
                            default:
                                ((Integer) obj2).getClass();
                                long jLongValue = ((Number) ludoPlayerLobbyDialog.d.getValue()).longValue();
                                String str = (String) ludoPlayerLobbyDialog.e.getValue();
                                Bundle bundle = new Bundle();
                                bundle.putLong("roomId", jLongValue);
                                bundle.putString("gameMark", str);
                                SudGameInviteUserTabDialog sudGameInviteUserTabDialog = new SudGameInviteUserTabDialog();
                                sudGameInviteUserTabDialog.setArguments(bundle);
                                sudGameInviteUserTabDialog.show(ludoPlayerLobbyDialog.getParentFragmentManager(), "SudGameInviteUserTabDialog");
                                return Unit.a;
                        }
                    }
                };
                um5Var.k0(objO3);
            }
            Function1 function1 = (Function1) objO3;
            boolean zH4 = um5Var.h(this);
            Object objO4 = um5Var.O();
            if (zH4 || objO4 == obj) {
                objO4 = new ez7(this, i3);
                um5Var.k0(objO4);
            }
            Function0 function2 = (Function0) objO4;
            boolean zH5 = um5Var.h(this);
            Object objO5 = um5Var.O();
            if (zH5 || objO5 == obj) {
                objO5 = new ez7(this, 5);
                um5Var.k0(objO5);
            }
            Function0 function3 = (Function0) objO5;
            Object objO6 = um5Var.O();
            if (objO6 == obj) {
                objO6 = new hp7(22);
                um5Var.k0(objO6);
            }
            g.c(aVar, z, function0, function1, function2, function3, (Function1) objO6, um5Var, 1572872);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new hq3(this, i, 6);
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

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.d.getValue()).longValue();
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new LudoPlayerLobbyDialog$onCreate$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
    }
}