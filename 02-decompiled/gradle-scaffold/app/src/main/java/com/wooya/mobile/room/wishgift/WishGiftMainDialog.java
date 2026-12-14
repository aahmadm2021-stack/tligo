package com.wooya.mobile.room.wishgift;

import android.os.Bundle;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.room.wishgift.WishGiftGiftMainDialog;
import com.wooya.mobile.room.wishgift.WishGiftMainDialog;
import com.wooya.mobile.room.wishgift.WishGiftRuleDialog;
import com.wooya.mobile.room.wishgift.WishGiftTargetEditDialog;
import com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog;
import defpackage.lpe;
import defpackage.uwd;
import defpackage.y4e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class WishGiftMainDialog extends BaseWishGiftDialog {
    public com.wooya.mobile.room.wishgift.viewmodel.b d;

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-818828325);
        final int i2 = 2;
        int i3 = (um5Var.h(this) ? 4 : 2) | i;
        final int i4 = 0;
        final int i5 = 1;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, -915002925);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (objO == obj) {
                objO = new y4e(8);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, com.wooya.mobile.room.wishgift.viewmodel.b.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            com.wooya.mobile.room.wishgift.viewmodel.b bVar = (com.wooya.mobile.room.wishgift.viewmodel.b) dl6.W(hkaVar.b(com.wooya.mobile.room.wishgift.viewmodel.b.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            this.d = bVar;
            boolean zH = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH || objO2 == obj) {
                objO2 = new Function0(this) { // from class: spe
                    public final /* synthetic */ WishGiftMainDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i6 = i4;
                        WishGiftMainDialog wishGiftMainDialog = this.b;
                        switch (i6) {
                            case 0:
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_wish_gift_v1_5_8_0);
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("isEdit", true);
                                WishGiftGiftMainDialog wishGiftGiftMainDialog = new WishGiftGiftMainDialog();
                                wishGiftGiftMainDialog.setArguments(bundle);
                                wishGiftGiftMainDialog.show(wishGiftMainDialog.getChildFragmentManager(), "WishGiftGiftMainDialog");
                                break;
                            case 1:
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_your_wish_goal_v1_5_8_0);
                                Bundle bundle2 = new Bundle();
                                bundle2.putBoolean("isMiniEnter", false);
                                WishGiftTargetEditDialog wishGiftTargetEditDialog = new WishGiftTargetEditDialog();
                                wishGiftTargetEditDialog.setArguments(bundle2);
                                wishGiftTargetEditDialog.show(wishGiftMainDialog.getChildFragmentManager(), "WishGiftTargetEditDialog");
                                break;
                            default:
                                new WishGiftRuleDialog().show(wishGiftMainDialog.getChildFragmentManager(), "WishGiftRuleDialog");
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zH2 = um5Var.h(this);
            Object objO3 = um5Var.O();
            if (zH2 || objO3 == obj) {
                objO3 = new Function0(this) { // from class: spe
                    public final /* synthetic */ WishGiftMainDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i6 = i5;
                        WishGiftMainDialog wishGiftMainDialog = this.b;
                        switch (i6) {
                            case 0:
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_wish_gift_v1_5_8_0);
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("isEdit", true);
                                WishGiftGiftMainDialog wishGiftGiftMainDialog = new WishGiftGiftMainDialog();
                                wishGiftGiftMainDialog.setArguments(bundle);
                                wishGiftGiftMainDialog.show(wishGiftMainDialog.getChildFragmentManager(), "WishGiftGiftMainDialog");
                                break;
                            case 1:
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_your_wish_goal_v1_5_8_0);
                                Bundle bundle2 = new Bundle();
                                bundle2.putBoolean("isMiniEnter", false);
                                WishGiftTargetEditDialog wishGiftTargetEditDialog = new WishGiftTargetEditDialog();
                                wishGiftTargetEditDialog.setArguments(bundle2);
                                wishGiftTargetEditDialog.show(wishGiftMainDialog.getChildFragmentManager(), "WishGiftTargetEditDialog");
                                break;
                            default:
                                new WishGiftRuleDialog().show(wishGiftMainDialog.getChildFragmentManager(), "WishGiftRuleDialog");
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO3);
            }
            Function0 function1 = (Function0) objO3;
            boolean zH3 = um5Var.h(this);
            Object objO4 = um5Var.O();
            if (zH3 || objO4 == obj) {
                objO4 = new Function0(this) { // from class: spe
                    public final /* synthetic */ WishGiftMainDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i6 = i2;
                        WishGiftMainDialog wishGiftMainDialog = this.b;
                        switch (i6) {
                            case 0:
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_wish_gift_v1_5_8_0);
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("isEdit", true);
                                WishGiftGiftMainDialog wishGiftGiftMainDialog = new WishGiftGiftMainDialog();
                                wishGiftGiftMainDialog.setArguments(bundle);
                                wishGiftGiftMainDialog.show(wishGiftMainDialog.getChildFragmentManager(), "WishGiftGiftMainDialog");
                                break;
                            case 1:
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_your_wish_goal_v1_5_8_0);
                                Bundle bundle2 = new Bundle();
                                bundle2.putBoolean("isMiniEnter", false);
                                WishGiftTargetEditDialog wishGiftTargetEditDialog = new WishGiftTargetEditDialog();
                                wishGiftTargetEditDialog.setArguments(bundle2);
                                wishGiftTargetEditDialog.show(wishGiftMainDialog.getChildFragmentManager(), "WishGiftTargetEditDialog");
                                break;
                            default:
                                new WishGiftRuleDialog().show(wishGiftMainDialog.getChildFragmentManager(), "WishGiftRuleDialog");
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO4);
            }
            r10.d(bVar, function0, function1, (Function0) objO4, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new lpe(this, i, i2);
        }
    }

    @Override // com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog
    public final void W6() {
        com.wooya.mobile.room.wishgift.viewmodel.b bVar = this.d;
        if (bVar != null) {
            bVar.b();
        }
    }

    @Override // com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("WishGiftGiftMainDialog.RESULT", this, new uwd(this, 24));
    }
}