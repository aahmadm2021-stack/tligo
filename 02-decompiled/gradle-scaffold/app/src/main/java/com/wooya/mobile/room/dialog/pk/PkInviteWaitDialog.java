package com.wooya.mobile.room.dialog.pk;

import com.wooya.mobile.R;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.google.android.material.imageview.ShapeableImageView;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomMasterDetailsFragment;
import defpackage.eu9;
import defpackage.ph8;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkInviteWaitDialog, PkInviteWaitDialogDelegate, pkInviteWaitDialog
 * Key Role Branches:
 *   - L63 [PK Role]: if (pkInviteWaitDialog != null) {
 */

public final class PkInviteWaitDialog extends BaseCustomDialogFragment {
    public ShapeableImageView d;
    public ShapeableImageView e;
    public final WeakReferenceDelegate f = new WeakReferenceDelegate();
    public HomeRoom g;
    public static final /* synthetic */ kx6[] i = {new MutablePropertyReference1Impl(PkInviteWaitDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/dialog/pk/PkInviteWaitDialogDelegate;", 0)};
    public static final ph8 h = new ph8(29);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        this.d = view.findViewById(R.id.iv_avatar_inviter);
        this.e = view.findViewById(R.id.iv_avatar_invitee);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("INVITE_USER") : null;
        this.g = serializable instanceof HomeRoom ? (HomeRoom) serializable : null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            a.g(this.d, cacheLoginUserInfo.avatar, false, 0, 6);
        }
        HomeRoom homeRoom = this.g;
        if (homeRoom != null) {
            a.g(this.e, homeRoom.getAvatar(), false, 0, 6);
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        kx6[] kx6VarArr = i;
        eu9 eu9Var = (eu9) this.f.getValue(this, kx6VarArr[0]);
        if (eu9Var != null) {
            VideoRoomMasterDetailsFragment videoRoomMasterDetailsFragment = (VideoRoomMasterDetailsFragment) eu9Var;
            PkInviteWaitDialog pkInviteWaitDialog = videoRoomMasterDetailsFragment.y1;
            if (pkInviteWaitDialog != null) { // [ROLE: PK Role]
                pkInviteWaitDialog.f.setValue(pkInviteWaitDialog, kx6VarArr[0], (Object) null);
                pkInviteWaitDialog.dismiss();
            }
            videoRoomMasterDetailsFragment.y1 = null;
        }
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_pk_invite_wait;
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