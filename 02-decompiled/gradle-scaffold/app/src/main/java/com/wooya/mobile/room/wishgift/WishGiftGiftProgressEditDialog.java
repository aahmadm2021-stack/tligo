package com.wooya.mobile.room.wishgift;

import com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog;
import defpackage.lpe;
import defpackage.mpe;
import defpackage.n3e;
import defpackage.uwd;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class WishGiftGiftProgressEditDialog extends BaseWishGiftDialog {
    public final h42 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;
    public final ta7 h;
    public final ta7 i;
    public final ta7 j;

    public WishGiftGiftProgressEditDialog() {
        final mpe mpeVar = new mpe(this, 0);
        final ta7 ta7VarA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<qde>() { // from class: com.wooya.mobile.room.wishgift.WishGiftGiftProgressEditDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) mpeVar.invoke();
            }
        });
        final Function0 function0 = null;
        this.d = new h42(dka.a.b(com.wooya.mobile.room.wishgift.viewmodel.a.class), new Function0<pde>() { // from class: com.wooya.mobile.room.wishgift.WishGiftGiftProgressEditDialog$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.room.wishgift.WishGiftGiftProgressEditDialog$special$$inlined$viewModels$default$4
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
        }, new Function0<mv2>() { // from class: com.wooya.mobile.room.wishgift.WishGiftGiftProgressEditDialog$special$$inlined$viewModels$default$3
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
        this.e = kotlin.a.b(new mpe(this, 1));
        this.f = kotlin.a.b(new mpe(this, 2));
        this.g = kotlin.a.b(new mpe(this, 3));
        this.h = kotlin.a.b(new mpe(this, 4));
        this.i = kotlin.a.b(new mpe(this, 5));
        this.j = kotlin.a.b(new mpe(this, 6));
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1518582171);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        int i3 = 0;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            int iIntValue = ((Number) this.e.getValue()).intValue();
            String str = (String) this.g.getValue();
            int iIntValue2 = ((Number) this.h.getValue()).intValue();
            int iIntValue3 = ((Number) this.i.getValue()).intValue();
            int iIntValue4 = ((Number) this.j.getValue()).intValue();
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (z || objO == obj) {
                objO = new mpe(this, 7);
                um5Var.k0(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean z2 = i4 == 4;
            Object objO2 = um5Var.O();
            if (z2 || objO2 == obj) {
                objO2 = new mpe(this, 8);
                um5Var.k0(objO2);
            }
            Function0 function1 = (Function0) objO2;
            boolean z3 = i4 == 4;
            Object objO3 = um5Var.O();
            if (z3 || objO3 == obj) {
                objO3 = new n3e(this, 11);
                um5Var.k0(objO3);
            }
            a10.l(iIntValue, str, iIntValue2, iIntValue3, iIntValue4, function0, function1, (Function1) objO3, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new lpe(this, i, i3);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment, com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onStart() {
        super.onStart();
        getChildFragmentManager().g0("WishGiftConfirmDialog_RESULT", this, new uwd(this, 23));
    }
}