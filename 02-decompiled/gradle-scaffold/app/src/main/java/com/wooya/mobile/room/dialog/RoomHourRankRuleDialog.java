package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.ls8;
import kotlin.Metadata;

public final class RoomHourRankRuleDialog extends BaseCustomDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.cl);
        if (constraintLayoutFindViewById != null) {
            Bundle arguments = getArguments();
            constraintLayoutFindViewById.setBackgroundColor((arguments == null || !arguments.getBoolean("isVoice")) ? -12121331 : -13952895);
        }
        AppCompatImageView appCompatImageViewFindViewById = view.findViewById(R.id.iv_close);
        if (appCompatImageViewFindViewById != null) {
            appCompatImageViewFindViewById.setOnClickListener(new ls8(this, 7));
        }
        setCancelable(true);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_room_hour_rank_rule;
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