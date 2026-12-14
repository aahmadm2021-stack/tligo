package com.wooya.mobile.room.avroom.dialog.check;

import com.wooya.mobile.R;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.dialog.check.LiveCheckWarnDialog;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment;
import defpackage.kc9;
import defpackage.rm7;
import defpackage.wp2;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: LiveCheckWarnDialog, LiveCheckWarnDialogDelegate
 */

public final class LiveCheckWarnDialog extends BaseCustomDialogFragment implements kc9 {
    public wp2 d;
    public final WeakReferenceDelegate e = new WeakReferenceDelegate();
    public AppCompatTextView f;
    public AppCompatTextView g;
    public static final /* synthetic */ kx6[] i = {new MutablePropertyReference1Impl(LiveCheckWarnDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/check/LiveCheckWarnDialogDelegate;", 0)};
    public static final ina h = new ina(25);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        this.f = view.findViewById(R.id.tv_countdown);
        this.g = view.findViewById(R.id.tv_content);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        AppCompatTextView appCompatTextView = this.f;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: qm7
                public final void onClick(View view) {
                    ina inaVar = LiveCheckWarnDialog.h;
                    this.a.dismiss();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        wp2 wp2Var = new wp2(300000L);
        wp2Var.a(this);
        wp2Var.b();
        this.d = wp2Var;
    }

    public final void onDestroyView() {
        wp2 wp2Var = this.d;
        if (wp2Var != null) {
            wp2Var.d(true);
            wp2Var.a(null);
        }
        rm7 rm7Var = (rm7) this.e.getValue(this, i[0]);
        if (rm7Var != null) {
            ((VideoRoomDetailsFragment) rm7Var).a0 = null;
        }
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // defpackage.kc9
    public final void r2(long j) {
        String strSecToTime = TimeUtils.secToTime((int) (j / 1000));
        AppCompatTextView appCompatTextView = this.g;
        if (appCompatTextView != null) {
            appCompatTextView.setText(StringUtils.INSTANCE.toRichText(R.string.live_check_notice_tips, ric.h("(", strSecToTime, ")"), -47290));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_live_check_warn;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -2);
    }

    @Override // defpackage.kc9
    public final void v() {
        rm7 rm7Var = (rm7) this.e.getValue(this, i[0]);
        if (rm7Var != null) {
            VideoRoomDetailsFragment videoRoomDetailsFragment = (VideoRoomDetailsFragment) rm7Var;
            videoRoomDetailsFragment.getMvpPresenter().c0();
            videoRoomDetailsFragment.K8();
        }
        dismiss();
    }

    @Override // defpackage.kc9
    public final void onCancel() {
    }
}