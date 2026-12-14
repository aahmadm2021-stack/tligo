package com.wooya.mobile.ui.me.user.dialog;

import android.os.Bundle;
import android.view.Window;
import androidx.compose.runtime.j;
import androidx.fragment.app.Fragment;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.ebc;
import defpackage.g2c;
import defpackage.uxd;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 */

public final class UserRelationYearSetDialog extends BaseComposeDialogFragment {
    public final h42 b;

    public UserRelationYearSetDialog() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.wooya.mobile.ui.me.user.dialog.UserRelationYearSetDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Fragment m٢٢٤invoke() {
                return this;
            }
        };
        final ta7 ta7VarA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<qde>() { // from class: com.wooya.mobile.ui.me.user.dialog.UserRelationYearSetDialog$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.b = new h42(dka.a.b(com.wooya.mobile.ui.me.user.viewmodel.d.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.me.user.dialog.UserRelationYearSetDialog$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.me.user.dialog.UserRelationYearSetDialog$special$$inlined$viewModels$default$5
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
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.me.user.dialog.UserRelationYearSetDialog$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final mv2 invoke() {
                mv2 mv2Var;
                Function0 function2 = function1;
                if (function2 != null && (mv2Var = (mv2) function2.invoke()) != null) {
                    return mv2Var;
                }
                az5 az5Var = (qde) ta7VarA.getValue();
                az5 az5Var2 = az5Var instanceof az5 ? az5Var : null;
                return az5Var2 != null ? az5Var2.getDefaultViewModelCreationExtras() : lv2.b;
            }
        });
    }

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(581129836);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            mw8 mw8VarA = j.a(X6().c, um5Var);
            Boolean boolValueOf = Boolean.valueOf(((uxd) mw8VarA.getValue()).d);
            Boolean boolValueOf2 = Boolean.valueOf(((uxd) mw8VarA.getValue()).e);
            int i3 = i2 & 14;
            boolean zF = um5Var.f(mw8VarA) | (i3 == 4);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (zF || objO == obj) {
                objO = new UserRelationYearSetDialog$GetComposeContent$1$1(this, mw8VarA, null);
                um5Var.k0(objO);
            }
            y00.g(boolValueOf, boolValueOf2, (Function2) objO, um5Var);
            String str = ((uxd) mw8VarA.getValue()).g;
            boolean zF2 = um5Var.f(mw8VarA) | (i3 == 4);
            Object objO2 = um5Var.O();
            if (zF2 || objO2 == obj) {
                objO2 = new UserRelationYearSetDialog$GetComposeContent$2$1(mw8VarA, this, null);
                um5Var.k0(objO2);
            }
            y00.e(um5Var, str, (Function2) objO2);
            Boolean boolValueOf3 = Boolean.valueOf(((uxd) mw8VarA.getValue()).f);
            boolean zF3 = um5Var.f(mw8VarA) | (i3 == 4);
            Object objO3 = um5Var.O();
            if (zF3 || objO3 == obj) {
                objO3 = new UserRelationYearSetDialog$GetComposeContent$3$1(this, mw8VarA, null);
                um5Var.k0(objO3);
            }
            y00.e(um5Var, boolValueOf3, (Function2) objO3);
            uxd uxdVar = (uxd) mw8VarA.getValue();
            boolean z = i3 == 4;
            Object objO4 = um5Var.O();
            if (z || objO4 == obj) {
                objO4 = new g2c(this, 28);
                um5Var.k0(objO4);
            }
            Function1 function1 = (Function1) objO4;
            com.wooya.mobile.ui.me.user.viewmodel.d dVarX6 = X6();
            boolean zH = um5Var.h(dVarX6);
            Object objO5 = um5Var.O();
            if (zH || objO5 == obj) {
                objO5 = new UserRelationYearSetDialog$GetComposeContent$5$1(dVarX6);
                um5Var.k0(objO5);
            }
            Function1 function2 = (kw6) objO5;
            com.wooya.mobile.ui.me.user.viewmodel.d dVarX7 = X6();
            boolean zH2 = um5Var.h(dVarX7);
            Object objO6 = um5Var.O();
            if (zH2 || objO6 == obj) {
                objO6 = new UserRelationYearSetDialog$GetComposeContent$6$1(dVarX7);
                um5Var.k0(objO6);
            }
            Function1 function3 = (kw6) objO6;
            com.wooya.mobile.ui.me.user.viewmodel.d dVarX8 = X6();
            boolean zH3 = um5Var.h(dVarX8);
            Object objO7 = um5Var.O();
            if (zH3 || objO7 == obj) {
                objO7 = new UserRelationYearSetDialog$GetComposeContent$7$1(dVarX8);
                um5Var.k0(objO7);
            }
            zk6.l(uxdVar, function1, function2, function3, (kw6) objO7, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 18);
        }
    }

    public final void V6(Window window) {
        super.V6(window);
        window.setLayout(-1, -2);
        window.setGravity(80);
    }

    public final com.wooya.mobile.ui.me.user.viewmodel.d X6() {
        return (com.wooya.mobile.ui.me.user.viewmodel.d) this.b.getValue();
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        X6().b();
    }
}