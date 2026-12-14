package com.wooya.mobile.room.avroom.dialog.apply;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.im.bean.NotifyInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.lt0;
import defpackage.pl6;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class InviteUpMicroWaitingDialog extends BaseCustomDialogFragment {
    public NotifyInfo d;
    public DrawableTextView e;
    public DrawableTextView f;
    public int g = 20;
    public final WeakReferenceDelegate h = new WeakReferenceDelegate();
    public final lt0 i = new lt0(this);
    public static final /* synthetic */ kx6[] k = {new MutablePropertyReference1Impl(InviteUpMicroWaitingDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/apply/InviteUpMicroWaitingDialogDelegate;", 0)};
    public static final dj6 j = new dj6(24);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        this.e = view.findViewById(R.id.tv_reject);
        this.f = view.findViewById(R.id.tv_confirm);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        DrawableTextView drawableTextView = this.e;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new pl6(this, 0));
        }
        DrawableTextView drawableTextView2 = this.f;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new pl6(this, 1));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        this.d = bundle != null ? (NotifyInfo) bundle.getParcelable("NOTIFY_INFO") : null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        this.g = 20;
        DrawableTextView drawableTextView = this.e;
        if (drawableTextView != null) {
            drawableTextView.setText(StringUtils.INSTANCE.toRichText(R.string.invite_up_micro_reject, String.valueOf(20), -37807));
        }
        lt0 lt0Var = this.i;
        if (lt0Var != null) {
            lt0Var.removeCallbacksAndMessages((Object) null);
        }
        if (lt0Var != null) {
            lt0Var.sendEmptyMessageDelayed(0, 1000L);
        }
    }

    public final void onDestroyView() {
        this.i.removeCallbacksAndMessages((Object) null);
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_invite_up_micro_waiting;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -2);
    }
}