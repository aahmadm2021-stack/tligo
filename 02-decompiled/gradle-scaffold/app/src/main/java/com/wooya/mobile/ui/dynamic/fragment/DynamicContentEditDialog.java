package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.tongdaxing.xchat_core.dynamic.DynamicCreateData;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.wooya.mobile.base.fragment.BaseTransparentBottomSheetDialogFragment;
import com.wooya.mobile.ui.dynamic.activity.DynamicAtListActivity;
import com.wooya.mobile.ui.dynamic.d;
import com.wooya.mobile.ui.dynamic.fragment.DynamicContentEditDialog;
import com.wooya.mobile.ui.dynamic.fragment.a;
import com.wooya.mobile.ui.dynamic.view.DynamicEditView;
import defpackage.b63;
import defpackage.d24;
import defpackage.qk3;
import defpackage.tf0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class DynamicContentEditDialog extends BaseTransparentBottomSheetDialogFragment {
    public DynamicCreateData c;
    public qk3 d;
    public final ta7 e = kotlin.a.b(new d24(this, 2));
    public final ug f;

    public DynamicContentEditDialog() {
        ug ugVarRegisterForActivityResult = registerForActivityResult(new tg(1), new b63(this, 7));
        ugVarRegisterForActivityResult.getClass();
        this.f = ugVarRegisterForActivityResult;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final boolean S6() {
        return true;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        qk3 qk3VarBind = qk3.bind(layoutInflater.inflate(R.layout.dialog_dynamic_content_edit, viewGroup, false));
        qk3VarBind.getClass();
        this.d = qk3VarBind;
        return qk3VarBind.a;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onDestroyView() {
        qk3 qk3Var = this.d;
        if (qk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qk3Var.d.clearFocus();
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        qk3 qk3Var = this.d;
        if (qk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = qk3Var.f;
        ta7 ta7Var = this.e;
        DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) ta7Var.getValue();
        CommonViewExtKt.visible(appCompatImageView, (dynamicDetailBean != null ? dynamicDetailBean.getClub() : null) == null);
        qk3 qk3Var2 = this.d;
        if (qk3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qk3Var2.b.setOnClickListener(new View.OnClickListener() { // from class: c34
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        qk3 qk3Var3 = this.d;
        if (qk3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qk3Var3.c.setOnClickListener(new View.OnClickListener() { // from class: d34
            public final void onClick(View view2) {
                DynamicCreateData dynamicCreateData;
                DynamicContentEditDialog dynamicContentEditDialog = this.a;
                qk3 qk3Var4 = dynamicContentEditDialog.d;
                if (qk3Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                if (TextUtils.isEmpty(StringsKt.b0(String.valueOf(qk3Var4.d.getText())).toString()) || (dynamicCreateData = dynamicContentEditDialog.c) == null) {
                    return;
                }
                qk3 qk3Var5 = dynamicContentEditDialog.d;
                if (qk3Var5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                dynamicCreateData.setText(String.valueOf(qk3Var5.d.getText()));
                qk3 qk3Var6 = dynamicContentEditDialog.d;
                if (qk3Var6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                dynamicCreateData.setTopic(qk3Var6.d.getTopicList());
                dynamicContentEditDialog.getDialogManager().p();
                p40 p40Var = d.a;
                zg7 lifecycle = dynamicContentEditDialog.getLifecycle();
                lifecycle.getClass();
                d.d(lifecycle, dynamicCreateData, new a(dynamicContentEditDialog));
            }
        });
        qk3 qk3Var4 = this.d;
        if (qk3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qk3Var4.e.setOnClickListener(new View.OnClickListener() { // from class: e34
            public final void onClick(View view2) {
                DynamicContentEditDialog dynamicContentEditDialog = this.a;
                dynamicContentEditDialog.f.a(new Intent(dynamicContentEditDialog.requireContext(), DynamicAtListActivity.class));
            }
        });
        qk3 qk3Var5 = this.d;
        if (qk3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qk3Var5.d.addTextChangedListener(new tf0(this, 4));
        qk3 qk3Var6 = this.d;
        if (qk3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qk3Var6.f.setOnClickListener(new View.OnClickListener() { // from class: f34
            public final void onClick(View view2) {
                qk3 qk3Var7 = this.a.d;
                if (qk3Var7 != null) {
                    qk3Var7.d.f();
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        DynamicDetailBean dynamicDetailBean2 = (DynamicDetailBean) ta7Var.getValue();
        if (dynamicDetailBean2 != null) {
            DynamicCreateData dynamicCreateDataCreate = DynamicCreateData.Companion.create(dynamicDetailBean2);
            this.c = dynamicCreateDataCreate;
            qk3 qk3Var7 = this.d;
            if (qk3Var7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicEditView dynamicEditView = qk3Var7.d;
            dynamicCreateDataCreate.getClass();
            dynamicEditView.i(dynamicCreateDataCreate, true);
        }
        qk3 qk3Var8 = this.d;
        if (qk3Var8 != null) {
            T6(qk3Var8.d);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}