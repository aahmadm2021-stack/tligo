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
import com.tongdaxing.xchat_core.user.bean.dress.DressDisCountBean;
import com.wooya.mobile.ui.me.shopping.dialog.StoreRenewConfirmDialog;
import com.wooya.mobile.ui.me.shopping.view.StoreDisCountView;
import defpackage.jo3;
import defpackage.mod;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class StoreRenewConfirmDialog extends AppCompatDialogFragment {
    public jo3 a;

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        jo3 jo3VarBind = jo3.bind(layoutInflater.inflate(R.layout.dialog_store_simple_renew_confim, viewGroup, false));
        jo3VarBind.getClass();
        this.a = jo3VarBind;
        FrameLayout frameLayout = jo3VarBind.a;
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
        Integer intOrNull;
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        final mod modVar = arguments != null ? (mod) lff.r(arguments, "data", mod.class) : null;
        if (modVar == null) {
            dismiss();
            return;
        }
        jo3 jo3Var = this.a;
        if (jo3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jo3Var.d.setText(getString(R.string.store_dialog_renew_tip, new Object[]{modVar.getName()}));
        jo3 jo3Var2 = this.a;
        if (jo3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jo3Var2.c.setOnClickListener(new View.OnClickListener() { // from class: lbc
            public final void onClick(View view2) {
                Bundle bundle2 = new Bundle();
                mod modVar2 = modVar;
                bundle2.putParcelable("data", modVar2);
                boolean hasDisCount = modVar2.getHasDisCount();
                StoreRenewConfirmDialog storeRenewConfirmDialog = this.a;
                DressDisCountBean selectData = null;
                if (hasDisCount) {
                    jo3 jo3Var3 = storeRenewConfirmDialog.a;
                    if (jo3Var3 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    selectData = jo3Var3.e.getSelectData();
                }
                bundle2.putParcelable("discount", selectData);
                Unit unit = Unit.a;
                storeRenewConfirmDialog.getParentFragmentManager().f0(bundle2, "StoreRenewConfirmDialog_RESULT");
                storeRenewConfirmDialog.dismiss();
            }
        });
        jo3 jo3Var3 = this.a;
        if (jo3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jo3Var3.b.setOnClickListener(new View.OnClickListener() { // from class: mbc
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        List<DressDisCountBean> discountList = modVar.getDiscountList();
        if (discountList != null && !discountList.isEmpty()) {
            jo3 jo3Var4 = this.a;
            if (jo3Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            StoreDisCountView storeDisCountView = jo3Var4.e;
            List<DressDisCountBean> discountList2 = modVar.getDiscountList();
            discountList2.getClass();
            storeDisCountView.setData(discountList2);
            return;
        }
        jo3 jo3Var5 = this.a;
        if (jo3Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        StoreDisCountView storeDisCountView2 = jo3Var5.e;
        DressDisCountBean dressDisCountBean = new DressDisCountBean(0.0f, 0, 0, 0, 15, null);
        dressDisCountBean.setDiscount(1.0f);
        dressDisCountBean.setGoldPrice(modVar.getGoldPrice());
        int iIntValue = 1;
        dressDisCountBean.setTimeType(1);
        String effectiveTime = modVar.getEffectiveTime();
        if (effectiveTime != null && (intOrNull = StringsKt.toIntOrNull(effectiveTime)) != null) {
            iIntValue = intOrNull.intValue();
        }
        dressDisCountBean.setTimes(iIntValue);
        Unit unit = Unit.a;
        storeDisCountView2.setData(y42.d(new DressDisCountBean[]{dressDisCountBean}));
    }
}