package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseTransparentBottomSheetDialogFragment;
import defpackage.a82;
import defpackage.d24;
import defpackage.pk3;
import defpackage.sq2;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class DynamicContentDialog extends BaseTransparentBottomSheetDialogFragment {
    public pk3 c;
    public final ta7 d = kotlin.a.b(new d24(this, 1));

    public final void onAttach(Context context) {
        context.getClass();
        super/*androidx.fragment.app.DialogFragment*/.onAttach(context);
        fo2.b(this);
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        ta7 ta7Var = this.d;
        DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) ta7Var.getValue();
        if (Intrinsics.b(str, dynamicDetailBean != null ? String.valueOf(dynamicDetailBean.getUid()) : null)) {
            DynamicDetailBean dynamicDetailBean2 = (DynamicDetailBean) ta7Var.getValue();
            if (dynamicDetailBean2 != null) {
                dynamicDetailBean2.setFollow(false);
            }
            pk3 pk3Var = this.c;
            if (pk3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            pk3Var.b.setImageResource(R.drawable.ic_message_title_attention);
            SingleToastUtil.showToast(R.string.cancel_attention_success);
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        pk3 pk3VarBind = pk3.bind(layoutInflater.inflate(R.layout.dialog_dynamic_content, viewGroup, false));
        pk3VarBind.getClass();
        this.c = pk3VarBind;
        ConstraintLayout constraintLayout = pk3VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onDestroyView() {
        pk3 pk3Var = this.c;
        if (pk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        pk3Var.c.d();
        super.onDestroyView();
    }

    public final void onDetach() {
        super/*androidx.fragment.app.DialogFragment*/.onDetach();
        fo2.e(this);
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        str.getClass();
        ta7 ta7Var = this.d;
        DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) ta7Var.getValue();
        if (str.equals(dynamicDetailBean != null ? String.valueOf(dynamicDetailBean.getUid()) : null)) {
            SingleToastUtil.showToast(R.string.pay_attention_success);
            DynamicDetailBean dynamicDetailBean2 = (DynamicDetailBean) ta7Var.getValue();
            if (dynamicDetailBean2 != null) {
                dynamicDetailBean2.setFollow(true);
            }
            pk3 pk3Var = this.c;
            if (pk3Var != null) {
                pk3Var.b.setImageResource(R.drawable.ic_message_title__has_attention);
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraiseFaith(String str, String str2) {
        str.getClass();
        str2.getClass();
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        final DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) this.d.getValue();
        if (dynamicDetailBean != null) {
            pk3 pk3Var = this.c;
            if (pk3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            pk3Var.d.setText(dynamicDetailBean.getNick());
            pk3 pk3Var2 = this.c;
            if (pk3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            pk3Var2.c.setText(dynamicDetailBean);
            pk3 pk3Var3 = this.c;
            if (pk3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            pk3Var3.b.setImageResource(dynamicDetailBean.getFollow() ? R.drawable.ic_message_title__has_attention : R.drawable.ic_message_title_attention);
            pk3 pk3Var4 = this.c;
            if (pk3Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            TextView textView = pk3Var4.e;
            LinkedHashMap linkedHashMap = com.wooya.mobile.ui.dynamic.utils.a.a;
            textView.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBean.getCreateTime()));
            if (fo2.c(IAuthCore.class).getCurrentUid() == dynamicDetailBean.getUid()) {
                pk3 pk3Var5 = this.c;
                if (pk3Var5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setGone(pk3Var5.b);
            }
            pk3 pk3Var6 = this.c;
            if (pk3Var6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            pk3Var6.b.setOnClickListener(new View.OnClickListener() { // from class: b34
                public final void onClick(View view2) {
                    DynamicDetailBean dynamicDetailBean2 = dynamicDetailBean;
                    if (dynamicDetailBean2.getFollow()) {
                        IPraiseCore iPraiseCoreC = fo2.c(IPraiseCore.class);
                        if (iPraiseCoreC != null) {
                            iPraiseCoreC.cancelPraise(String.valueOf(dynamicDetailBean2.getUid()), false);
                            return;
                        }
                        return;
                    }
                    IPraiseCore iPraiseCoreC2 = fo2.c(IPraiseCore.class);
                    if (iPraiseCoreC2 != null) {
                        iPraiseCoreC2.praise(String.valueOf(dynamicDetailBean2.getUid()));
                    }
                }
            });
            pk3 pk3Var7 = this.c;
            if (pk3Var7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            pk3Var7.c.setUserClick(new sq2(this, 12));
            pk3 pk3Var8 = this.c;
            if (pk3Var8 != null) {
                pk3Var8.c.setTopicClick(new a82(this, 20));
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }
}