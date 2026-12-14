package com.wooya.mobile.room.wishgift;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import com.wooya.mobile.room.wishgift.WishGiftGiftProgressEditDialog;
import com.wooya.mobile.room.wishgift.WishGiftSelectGiftListDialog;
import defpackage.bqe;
import defpackage.lpe;
import defpackage.vpe;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class WishGiftSelectGiftListDialog extends BaseComposeBottomSheetDialogFragment {
    public final h42 d;
    public final ta7 e;

    public WishGiftSelectGiftListDialog() {
        final vpe vpeVar = new vpe(this, 0);
        final ta7 ta7VarA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<qde>() { // from class: com.wooya.mobile.room.wishgift.WishGiftSelectGiftListDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) vpeVar.invoke();
            }
        });
        final Function0 function0 = null;
        this.d = new h42(dka.a.b(com.wooya.mobile.room.wishgift.viewmodel.a.class), new Function0<pde>() { // from class: com.wooya.mobile.room.wishgift.WishGiftSelectGiftListDialog$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.room.wishgift.WishGiftSelectGiftListDialog$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final lde invoke() {
                lde defaultViewModelProviderFactory;
                az5 az5Var = (qde) ta7VarA.getValue();
                az5 az5Var2 = az5Var instanceof az5 ? az5Var : null;
                return (az5Var2 == null || (defaultViewModelProviderFactory = az5Var2.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new Function0<mv2>() { // from class: com.wooya.mobile.room.wishgift.WishGiftSelectGiftListDialog$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final mv2 invoke() {
                mv2 mv2Var;
                Function0 function1 = function0;
                if (function1 != null && (mv2Var = (mv2) function1.invoke()) != null) {
                    return mv2Var;
                }
                az5 az5Var = (qde) ta7VarA.getValue();
                az5 az5Var2 = az5Var instanceof az5 ? az5Var : null;
                return az5Var2 != null ? az5Var2.getDefaultViewModelCreationExtras() : lv2.b;
            }
        });
        this.e = kotlin.a.b(new vpe(this, 1));
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-845507013);
        int i2 = 2;
        int i3 = 4;
        int i4 = (um5Var.f(this) ? 4 : 2) | i;
        final int i5 = 0;
        final int i6 = 1;
        if (um5Var.R(i4 & 1, (i4 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, -783416576);
            int i7 = i4 & 14;
            boolean z = i7 == 4;
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (z || objO == obj) {
                objO = new Function1(this) { // from class: wpe
                    public final /* synthetic */ WishGiftSelectGiftListDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj2) {
                        int i8 = i5;
                        WishGiftSelectGiftListDialog wishGiftSelectGiftListDialog = this.b;
                        switch (i8) {
                            case 0:
                                ((mv2) obj2).getClass();
                                return new bqe((int[]) wishGiftSelectGiftListDialog.e.getValue());
                            default:
                                GiftInfo giftInfo = (GiftInfo) obj2;
                                if (giftInfo == null) {
                                    SingleToastUtil.showToast(R.string.wish_gift_select_tip2);
                                    return Unit.a;
                                }
                                Bundle arguments = wishGiftSelectGiftListDialog.getArguments();
                                int i9 = arguments != null ? arguments.getInt("index") : 0;
                                int giftId = giftInfo.getGiftId();
                                String giftUrl = giftInfo.getGiftUrl();
                                int goldPrice = giftInfo.getGoldPrice();
                                Bundle bundle = new Bundle();
                                bundle.putInt("index", i9);
                                bundle.putInt("giftId", giftId);
                                bundle.putString("giftUrl", giftUrl);
                                bundle.putInt("giftCoin", goldPrice);
                                bundle.putInt("progress", 0);
                                bundle.putInt("max", 10);
                                WishGiftGiftProgressEditDialog wishGiftGiftProgressEditDialog = new WishGiftGiftProgressEditDialog();
                                wishGiftGiftProgressEditDialog.setArguments(bundle);
                                wishGiftGiftProgressEditDialog.show(wishGiftSelectGiftListDialog.getChildFragmentManager(), "WishGiftGiftProgressEditDialog");
                                return Unit.a;
                        }
                    }
                };
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, bqe.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            bqe bqeVar = (bqe) dl6.W(hkaVar.b(bqe.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            boolean z2 = i7 == 4;
            Object objO2 = um5Var.O();
            if (z2 || objO2 == obj) {
                objO2 = new Function1(this) { // from class: wpe
                    public final /* synthetic */ WishGiftSelectGiftListDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj2) {
                        int i8 = i6;
                        WishGiftSelectGiftListDialog wishGiftSelectGiftListDialog = this.b;
                        switch (i8) {
                            case 0:
                                ((mv2) obj2).getClass();
                                return new bqe((int[]) wishGiftSelectGiftListDialog.e.getValue());
                            default:
                                GiftInfo giftInfo = (GiftInfo) obj2;
                                if (giftInfo == null) {
                                    SingleToastUtil.showToast(R.string.wish_gift_select_tip2);
                                    return Unit.a;
                                }
                                Bundle arguments = wishGiftSelectGiftListDialog.getArguments();
                                int i9 = arguments != null ? arguments.getInt("index") : 0;
                                int giftId = giftInfo.getGiftId();
                                String giftUrl = giftInfo.getGiftUrl();
                                int goldPrice = giftInfo.getGoldPrice();
                                Bundle bundle = new Bundle();
                                bundle.putInt("index", i9);
                                bundle.putInt("giftId", giftId);
                                bundle.putString("giftUrl", giftUrl);
                                bundle.putInt("giftCoin", goldPrice);
                                bundle.putInt("progress", 0);
                                bundle.putInt("max", 10);
                                WishGiftGiftProgressEditDialog wishGiftGiftProgressEditDialog = new WishGiftGiftProgressEditDialog();
                                wishGiftGiftProgressEditDialog.setArguments(bundle);
                                wishGiftGiftProgressEditDialog.show(wishGiftSelectGiftListDialog.getChildFragmentManager(), "WishGiftGiftProgressEditDialog");
                                return Unit.a;
                        }
                    }
                };
                um5Var.k0(objO2);
            }
            Function1 function1 = (Function1) objO2;
            boolean z3 = i7 == 4;
            Object objO3 = um5Var.O();
            if (z3 || objO3 == obj) {
                objO3 = new vpe(this, i2);
                um5Var.k0(objO3);
            }
            Function0 function0 = (Function0) objO3;
            i5 = i7 == 4 ? 1 : 0;
            Object objO4 = um5Var.O();
            if (i5 != 0 || objO4 == obj) {
                objO4 = new vpe(this, 3);
                um5Var.k0(objO4);
            }
            d.b(bqeVar, function1, function0, (Function0) objO4, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new lpe(this, i, i3);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        final int i = 0;
        getChildFragmentManager().g0("WishGiftGiftProgressEditDialog", this, new cf5(this) { // from class: upe
            public final /* synthetic */ WishGiftSelectGiftListDialog b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                int i2 = i;
                WishGiftSelectGiftListDialog wishGiftSelectGiftListDialog = this.b;
                switch (i2) {
                    case 0:
                        wishGiftSelectGiftListDialog.dismiss();
                        break;
                    default:
                        if (bundle2.getInt("WishGiftConfirmDialog_RESULT_CODE") == 1) {
                            wishGiftSelectGiftListDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("RESULT_CODE", -1)}), "WishGiftSelectGiftListDialog.RESULT");
                            wishGiftSelectGiftListDialog.dismiss();
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        getChildFragmentManager().g0("WishGiftConfirmDialog_RESULT", this, new cf5(this) { // from class: upe
            public final /* synthetic */ WishGiftSelectGiftListDialog b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                int i3 = i2;
                WishGiftSelectGiftListDialog wishGiftSelectGiftListDialog = this.b;
                switch (i3) {
                    case 0:
                        wishGiftSelectGiftListDialog.dismiss();
                        break;
                    default:
                        if (bundle2.getInt("WishGiftConfirmDialog_RESULT_CODE") == 1) {
                            wishGiftSelectGiftListDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("RESULT_CODE", -1)}), "WishGiftSelectGiftListDialog.RESULT");
                            wishGiftSelectGiftListDialog.dismiss();
                        }
                        break;
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        View viewFindViewById = dialog != null ? dialog.findViewById(R.id.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout == null) {
            return;
        }
        BottomSheetBehavior.C(frameLayout).L = false;
    }
}