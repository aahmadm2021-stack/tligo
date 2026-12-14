package com.wooya.mobile.room.gift.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.wooya.mobile.base.fragment.BaseTransparentDialogFragment;
import com.wooya.mobile.room.gift.dialog.LackOfCandyDialog;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class LackOfCandyDialog extends BaseTransparentDialogFragment {
    public fl3 c;

    @Override // com.wooya.mobile.base.fragment.BaseTransparentDialogFragment
    public final int S6() {
        return R.layout.dialog_lack_of_candy;
    }

    @Override // com.wooya.mobile.base.fragment.BaseTransparentDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = fl3.c;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        fl3 fl3VarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.dialog_lack_of_candy, viewGroup, false, (Object) null);
        fl3VarInflateInternal.getClass();
        this.c = fl3VarInflateInternal;
        View root = fl3VarInflateInternal.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        fl3 fl3Var = this.c;
        if (fl3Var != null) {
            fl3Var.b.setOnClickListener(new View.OnClickListener() { // from class: e37
                public final void onClick(View view2) {
                    int i = CommonWebViewActivity.S;
                    LackOfCandyDialog lackOfCandyDialog = this.a;
                    Context contextRequireContext = lackOfCandyDialog.requireContext();
                    contextRequireContext.getClass();
                    f18.H0(contextRequireContext, BaseUrl.MISSION_CENTER);
                    lackOfCandyDialog.dismiss();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}