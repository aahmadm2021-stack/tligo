package com.wooya.mobile.room.dialog.pk;

import com.wooya.mobile.R;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.ls8;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class PkPrepareRuleDialog extends BaseCustomDialogFragment {
    public final WeakReferenceDelegate d = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] f = {new MutablePropertyReference1Impl(PkPrepareRuleDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0)};
    public static final i08 e = new i08(29);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        AppCompatImageView appCompatImageViewFindViewById = view.findViewById(R.id.iv_close);
        if (appCompatImageViewFindViewById != null) {
            appCompatImageViewFindViewById.setOnClickListener(new ls8(this, 4));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_pk_prepare_rule;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
        window.setLayout(-1, -2);
    }
}