package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.u01;
import kotlin.Metadata;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: BecomeCoupleDialog
 */

public final class BecomeCoupleDialog extends BaseCustomDialogFragment {
    public AppCompatImageView d;
    public AppCompatImageView e;

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        AppCompatImageView appCompatImageViewFindViewById = view.findViewById(R.id.iv_title_bg);
        AppCompatImageView appCompatImageView = null;
        if (appCompatImageViewFindViewById != null) {
            com.tongdaxing.erban.libcommon.glide.a.v(appCompatImageViewFindViewById, R.mipmap.ic_couple_title_bg);
        } else {
            appCompatImageViewFindViewById = null;
        }
        this.d = appCompatImageViewFindViewById;
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(R.id.iv_couple_gift);
        if (appCompatImageView2 != null) {
            com.tongdaxing.erban.libcommon.glide.a.v(appCompatImageView2, R.mipmap.ic_couple_gift);
            appCompatImageView = appCompatImageView2;
        }
        this.e = appCompatImageView;
        DrawableTextView drawableTextViewFindViewById = view.findViewById(R.id.tv_confirm);
        if (drawableTextViewFindViewById != null) {
            CommonViewExtKt.setThrottleClickListener(drawableTextViewFindViewById, new u01(this, 0));
        }
    }

    public final void onDestroyView() {
        ImgExtKt.release(this.e);
        ImgExtKt.release(this.d);
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_become_couple;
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