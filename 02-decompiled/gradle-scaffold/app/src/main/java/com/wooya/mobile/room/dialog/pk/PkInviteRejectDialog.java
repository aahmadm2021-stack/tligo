package com.wooya.mobile.room.dialog.pk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.ls8;
import java.io.Serializable;
import kotlin.Metadata;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkInviteRejectDialog
 */

public final class PkInviteRejectDialog extends BaseCustomDialogFragment {
    public HomeRoom d;
    public AppCompatTextView e;
    public DrawableTextView f;

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        this.e = view.findViewById(R.id.tv_content);
        this.f = view.findViewById(R.id.tv_ok);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        DrawableTextView drawableTextView = this.f;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new ls8(this, 1));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("INVITE_USER") : null;
        this.d = serializable instanceof HomeRoom ? (HomeRoom) serializable : null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        String string;
        HomeRoom homeRoom = this.d;
        if (homeRoom == null || (string = homeRoom.getNick()) == null) {
            string = getString(R.string.app_name);
            string.getClass();
        }
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView != null) {
            appCompatTextView.setText(StringUtils.INSTANCE.toRichText(R.string.pk_invite_reject_tip, y42.d(new String[]{string}), y42.d(new Integer[]{-1595481})));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_pk_invited_reject;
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