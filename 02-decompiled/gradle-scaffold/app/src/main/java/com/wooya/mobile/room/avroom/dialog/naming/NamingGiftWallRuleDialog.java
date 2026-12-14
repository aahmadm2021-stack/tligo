package com.wooya.mobile.room.avroom.dialog.naming;

import com.wooya.mobile.R;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.dy8;
import kotlin.Metadata;

public final class NamingGiftWallRuleDialog extends BaseCustomDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        CommonViewExtKt.setThrottleClickListener(view.findViewById(R.id.naming_gift_wall_exit), new dy8(this, 0));
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_naming_gift_wall_rule;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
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