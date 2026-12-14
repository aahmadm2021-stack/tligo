package com.wooya.mobile.ui.me.shopping.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.wooya.mobile.ui.me.shopping.dialog.StoreBuyConfirmDialog;
import defpackage.io3;
import defpackage.kr0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class StoreBuyConfirmDialog extends AppCompatDialogFragment {
    public final String a;
    public final kr0 b;
    public io3 c;

    public StoreBuyConfirmDialog(String str, kr0 kr0Var) {
        str.getClass();
        this.a = str;
        this.b = kr0Var;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        io3 io3VarBind = io3.bind(layoutInflater.inflate(R.layout.dialog_store_simple_buy_confim, viewGroup, false));
        io3VarBind.getClass();
        this.c = io3VarBind;
        FrameLayout frameLayout = io3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        io3 io3Var = this.c;
        if (io3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        io3Var.d.setText(this.a);
        io3 io3Var2 = this.c;
        if (io3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        io3Var2.c.setOnClickListener(new View.OnClickListener() { // from class: sac
            public final void onClick(View view2) {
                StoreBuyConfirmDialog storeBuyConfirmDialog = this.a;
                kr0 kr0Var = storeBuyConfirmDialog.b;
                if (kr0Var != null) {
                    kr0Var.invoke();
                }
                storeBuyConfirmDialog.dismiss();
            }
        });
        io3 io3Var3 = this.c;
        if (io3Var3 != null) {
            io3Var3.b.setOnClickListener(new View.OnClickListener() { // from class: tac
                public final void onClick(View view2) {
                    this.a.dismiss();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}