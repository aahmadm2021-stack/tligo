package com.wooya.mobile.room.wishgift;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.user.core.version.VersionsCore;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog;
import defpackage.cqe;
import defpackage.dqe;
import defpackage.i34;
import defpackage.lpe;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;

public final class WishGiftTargetEditDialog extends BaseWishGiftDialog {
    public final h42 d;

    public WishGiftTargetEditDialog() {
        final cqe cqeVar = new cqe(this, 0);
        final ta7 ta7VarA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<qde>() { // from class: com.wooya.mobile.room.wishgift.WishGiftTargetEditDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) cqeVar.invoke();
            }
        });
        final Function0 function0 = null;
        this.d = new h42(dka.a.b(com.wooya.mobile.room.wishgift.viewmodel.b.class), new Function0<pde>() { // from class: com.wooya.mobile.room.wishgift.WishGiftTargetEditDialog$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.room.wishgift.WishGiftTargetEditDialog$special$$inlined$viewModels$default$4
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
        }, new Function0<mv2>() { // from class: com.wooya.mobile.room.wishgift.WishGiftTargetEditDialog$special$$inlined$viewModels$default$3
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
    }

    public static final void Y6(View view, View view2, WindowInsets windowInsets) {
        view2.getClass();
        windowInsets.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            view.setPadding(0, 0, 0, windowInsets.getInsets(WindowInsets.Type.ime()).bottom);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-927051109);
        int i2 = 2;
        int i3 = (um5Var.f(this) ? 4 : 2) | i;
        int i4 = 1;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            com.wooya.mobile.room.wishgift.viewmodel.b bVarX6 = X6();
            Bundle arguments = getArguments();
            boolean z = arguments != null ? arguments.getBoolean("isMiniEnter") : false;
            int i5 = i3 & 14;
            boolean z2 = i5 == 4;
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (z2 || objO == obj) {
                objO = new cqe(this, i4);
                um5Var.k0(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean z3 = i5 == 4;
            Object objO2 = um5Var.O();
            if (z3 || objO2 == obj) {
                objO2 = new Function1() { // from class: com.wooya.mobile.room.wishgift.f
                    public final Object invoke(Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        WishGiftTargetEditDialog wishGiftTargetEditDialog = this.a;
                        if (((dqe) wishGiftTargetEditDialog.X6().c.a.getValue()).a.length() == 0) {
                            SingleToastUtil.showToast(R.string.wish_gift_target_edit_tip2);
                            return Unit.a;
                        }
                        String sensitiveWordData = fo2.c(VersionsCore.class).getSensitiveWordData();
                        String str = ((dqe) wishGiftTargetEditDialog.X6().c.a.getValue()).a;
                        sensitiveWordData.getClass();
                        if (new Regex(sensitiveWordData).matches(str)) {
                            SingleToastUtil.showToast(R.string.sensitive_word_data);
                            return Unit.a;
                        }
                        Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = iIntValue;
                        if (iIntValue < ((dqe) wishGiftTargetEditDialog.X6().c.a.getValue()).b) {
                            intRef.element = ((dqe) wishGiftTargetEditDialog.X6().c.a.getValue()).b;
                        }
                        wishGiftTargetEditDialog.V6().p();
                        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(wishGiftTargetEditDialog), (dp2) null, new WishGiftTargetEditDialog$GetComposeContent$2$1$1(wishGiftTargetEditDialog, intRef, null), 1, (Object) null);
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            Function1 function1 = (Function1) objO2;
            boolean z4 = i5 == 4;
            Object objO3 = um5Var.O();
            if (z4 || objO3 == obj) {
                objO3 = new cqe(this, i2);
                um5Var.k0(objO3);
            }
            ile.h(bVarX6, z, function0, function1, (Function0) objO3, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new lpe(this, i, 6);
        }
    }

    @Override // com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog
    public final void W6() {
        X6().b();
    }

    public final com.wooya.mobile.room.wishgift.viewmodel.b X6() {
        return (com.wooya.mobile.room.wishgift.viewmodel.b) this.d.getValue();
    }

    @Override // com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("WishGiftConfirmDialog_RESULT", this, new cf5() { // from class: com.wooya.mobile.room.wishgift.e
            public final void h(Bundle bundle2, String str) {
                int i = bundle2.getInt("WishGiftConfirmDialog_RESULT_CODE");
                WishGiftTargetEditDialog wishGiftTargetEditDialog = this.a;
                if (i == 0) {
                    wishGiftTargetEditDialog.V6().p();
                    CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(wishGiftTargetEditDialog), (dp2) null, new WishGiftTargetEditDialog$onCreate$1$1(wishGiftTargetEditDialog, null), 1, (Object) null);
                } else {
                    if (i != 1) {
                        return;
                    }
                    wishGiftTargetEditDialog.dismiss();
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
        view.setOnApplyWindowInsetsListener(new i34(view, 2));
    }
}