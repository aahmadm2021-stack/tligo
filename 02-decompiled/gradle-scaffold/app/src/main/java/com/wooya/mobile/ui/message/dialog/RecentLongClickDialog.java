package com.wooya.mobile.ui.message.dialog;

import android.os.Bundle;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.ui.message.dialog.RecentLongClickDialog;
import defpackage.bf8;
import defpackage.dz7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class RecentLongClickDialog extends BaseComposeDialogFragment {
    public bf8 b;
    public bf8 c;
    public bf8 d;

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1557938400);
        final int i2 = 2;
        int i3 = (um5Var.h(this) ? 4 : 2) | i;
        final int i4 = 1;
        final int i5 = 0;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("nick") : null;
            Bundle arguments2 = getArguments();
            boolean z = arguments2 != null ? arguments2.getBoolean("isTop") : false;
            Bundle arguments3 = getArguments();
            boolean z2 = arguments3 != null ? arguments3.getBoolean("showDeleteChat") : false;
            Bundle arguments4 = getArguments();
            boolean z3 = arguments4 != null ? arguments4.getBoolean("showDeleteMessage") : false;
            Bundle arguments5 = getArguments();
            boolean z4 = arguments5 != null ? arguments5.getBoolean("showTop") : false;
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (zH || objO == rs7Var) {
                objO = new Function0(this) { // from class: mga
                    public final /* synthetic */ RecentLongClickDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i6 = i5;
                        RecentLongClickDialog recentLongClickDialog = this.b;
                        switch (i6) {
                            case 0:
                                bf8 bf8Var = recentLongClickDialog.b;
                                if (bf8Var != null) {
                                    bf8Var.invoke();
                                }
                                recentLongClickDialog.dismiss();
                                break;
                            case 1:
                                bf8 bf8Var2 = recentLongClickDialog.c;
                                if (bf8Var2 != null) {
                                    bf8Var2.invoke();
                                }
                                recentLongClickDialog.dismiss();
                                break;
                            default:
                                bf8 bf8Var3 = recentLongClickDialog.d;
                                if (bf8Var3 != null) {
                                    bf8Var3.invoke();
                                }
                                recentLongClickDialog.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == rs7Var) {
                objO2 = new Function0(this) { // from class: mga
                    public final /* synthetic */ RecentLongClickDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i6 = i4;
                        RecentLongClickDialog recentLongClickDialog = this.b;
                        switch (i6) {
                            case 0:
                                bf8 bf8Var = recentLongClickDialog.b;
                                if (bf8Var != null) {
                                    bf8Var.invoke();
                                }
                                recentLongClickDialog.dismiss();
                                break;
                            case 1:
                                bf8 bf8Var2 = recentLongClickDialog.c;
                                if (bf8Var2 != null) {
                                    bf8Var2.invoke();
                                }
                                recentLongClickDialog.dismiss();
                                break;
                            default:
                                bf8 bf8Var3 = recentLongClickDialog.d;
                                if (bf8Var3 != null) {
                                    bf8Var3.invoke();
                                }
                                recentLongClickDialog.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            Function0 function1 = (Function0) objO2;
            boolean zH3 = um5Var.h(this);
            Object objO3 = um5Var.O();
            if (zH3 || objO3 == rs7Var) {
                objO3 = new Function0(this) { // from class: mga
                    public final /* synthetic */ RecentLongClickDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i6 = i2;
                        RecentLongClickDialog recentLongClickDialog = this.b;
                        switch (i6) {
                            case 0:
                                bf8 bf8Var = recentLongClickDialog.b;
                                if (bf8Var != null) {
                                    bf8Var.invoke();
                                }
                                recentLongClickDialog.dismiss();
                                break;
                            case 1:
                                bf8 bf8Var2 = recentLongClickDialog.c;
                                if (bf8Var2 != null) {
                                    bf8Var2.invoke();
                                }
                                recentLongClickDialog.dismiss();
                                break;
                            default:
                                bf8 bf8Var3 = recentLongClickDialog.d;
                                if (bf8Var3 != null) {
                                    bf8Var3.invoke();
                                }
                                recentLongClickDialog.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO3);
            }
            String str = string;
            n3a.d(str, z, z2, z3, z4, function0, function1, (Function0) objO3, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(this, i, 13);
        }
    }

    public final void onDestroy() {
        this.b = null;
        this.c = null;
        this.d = null;
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }
}