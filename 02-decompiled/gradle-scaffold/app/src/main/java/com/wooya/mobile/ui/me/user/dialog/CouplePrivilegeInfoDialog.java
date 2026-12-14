package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.view.OnlineImageView;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.iq2;
import kotlin.Metadata;

public final class CouplePrivilegeInfoDialog extends BaseCustomDialogFragment {
    public OnlineImageView d;

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        OnlineImageView onlineImageViewFindViewById = view.findViewById(R.id.iv_couple_gift);
        int i = 0;
        if (onlineImageViewFindViewById != null) {
            Bundle arguments = getArguments();
            onlineImageViewFindViewById.setResourceOnlineId(arguments != null ? arguments.getInt("imgId") : 0);
        } else {
            onlineImageViewFindViewById = null;
        }
        this.d = onlineImageViewFindViewById;
        TextView textViewFindViewById = view.findViewById(R.id.tv_rule_content);
        if (textViewFindViewById != null) {
            Bundle arguments2 = getArguments();
            textViewFindViewById.setText(arguments2 != null ? arguments2.getInt("textId") : 0);
        }
        DrawableTextView drawableTextViewFindViewById = view.findViewById(R.id.tv_confirm);
        if (drawableTextViewFindViewById != null) {
            CommonViewExtKt.setThrottleClickListener(drawableTextViewFindViewById, new iq2(this, i));
        }
    }

    public final void onDestroyView() {
        ImgExtKt.release(this.d);
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_couple_privilege;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-2, -2);
    }
}