package com.wooya.mobile.room.dialog.pk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.imageview.ShapeableImageView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.fu9;
import defpackage.lt0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkInvitedInfoDialog
 */

public final class PkInvitedInfoDialog extends BaseCustomDialogFragment {
    public ShapeableImageView d;
    public AppCompatTextView e;
    public DrawableTextView f;
    public DrawableTextView g;
    public HomeRoom h;
    public int i = 20;
    public final WeakReferenceDelegate j = new WeakReferenceDelegate();
    public final lt0 k = new lt0(this);
    public static final /* synthetic */ kx6[] m = {new MutablePropertyReference1Impl(PkInvitedInfoDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0)};
    public static final gna l = new gna();

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        this.d = view.findViewById(R.id.iv_avatar);
        this.e = view.findViewById(R.id.tv_nick);
        this.f = view.findViewById(R.id.tv_reject);
        this.g = view.findViewById(R.id.tv_connect);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        DrawableTextView drawableTextView = this.f;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new fu9(this, 0));
        }
        DrawableTextView drawableTextView2 = this.g;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new fu9(this, 1));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("INVITE_USER") : null;
        this.h = serializable instanceof HomeRoom ? (HomeRoom) serializable : null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        this.i = 20;
        lt0 lt0Var = this.k;
        if (lt0Var != null) {
            lt0Var.removeCallbacksAndMessages((Object) null);
        }
        HomeRoom homeRoom = this.h;
        if (homeRoom != null) {
            AppCompatTextView appCompatTextView = this.e;
            if (appCompatTextView != null) {
                appCompatTextView.setText(homeRoom.getNick());
            }
            a.g(this.d, homeRoom.getAvatar(), false, 0, 6);
        }
        if (lt0Var != null) {
            lt0Var.sendEmptyMessageDelayed(0, 1000L);
        }
        DrawableTextView drawableTextView = this.f;
        if (drawableTextView != null) {
            drawableTextView.setText(StringUtils.INSTANCE.toRichText(R.string.invite_up_micro_reject, String.valueOf(this.i), -37807));
        }
    }

    public final void onDestroyView() {
        lt0 lt0Var = this.k;
        if (lt0Var != null) {
            lt0Var.removeCallbacksAndMessages((Object) null);
        }
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_pk_invited_info;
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