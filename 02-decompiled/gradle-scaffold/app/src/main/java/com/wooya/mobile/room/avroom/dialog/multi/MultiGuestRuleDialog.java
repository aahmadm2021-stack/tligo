package com.wooya.mobile.room.avroom.dialog.multi;

import com.wooya.mobile.R;

import android.text.Html;
import android.view.View;
import android.view.Window;
import com.juxiao.androidx.widget.DrawableTextView;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import kotlin.Metadata;

public final class MultiGuestRuleDialog extends BaseCustomDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        DrawableTextView drawableTextViewFindViewById = view.findViewById(R.id.tv_multi_rule);
        if (drawableTextViewFindViewById != null) {
            drawableTextViewFindViewById.setText(Html.fromHtml(getString(R.string.multi_guest_rule_tips)));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_multi_guest_rule;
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
        window.setLayout(-1, -2);
    }
}