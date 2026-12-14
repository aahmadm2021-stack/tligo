package com.wooya.mobile.room.dialog.pk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.c;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.ui.widget.view.CircleImageView;
import defpackage.ls8;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class PkMatchingDialog extends BaseCustomDialogFragment {
    public CircleImageView d;
    public CircleImageView e;
    public DrawableTextView f;
    public final WeakReferenceDelegate g = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] i = {new MutablePropertyReference1Impl(PkMatchingDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/dialog/pk/PkConnectWaitViewDelegate;", 0)};
    public static final ina h = new ina(29);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        this.f = view.findViewById(R.id.dt_cancel);
        this.d = view.findViewById(R.id.iv_avatar_inviter);
        this.e = view.findViewById(R.id.iv_avatar_invitee);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        DrawableTextView drawableTextView = this.f;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new ls8(this, 2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(-1);
        if (roomQueueMemberInfoByMicPosition == null) {
            dismiss();
        } else {
            if (roomQueueMemberInfoByMicPosition.mChatRoomMember == null) {
                roomQueueMemberInfoByMicPosition = null;
            }
            if (roomQueueMemberInfoByMicPosition != null) {
                CircleImageView circleImageView = this.d;
                IMChatRoomMember iMChatRoomMember = roomQueueMemberInfoByMicPosition.mChatRoomMember;
                iMChatRoomMember.getClass();
                if (a.g(circleImageView, iMChatRoomMember.getAvatar(), false, 0, 6) == null) {
                    dismiss();
                }
            } else {
                dismiss();
            }
        }
        RoomQueueInfo roomQueueMemberInfoByMicPosition2 = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(1);
        if (roomQueueMemberInfoByMicPosition2 != null) {
            RoomQueueInfo roomQueueInfo = roomQueueMemberInfoByMicPosition2.mChatRoomMember != null ? roomQueueMemberInfoByMicPosition2 : null;
            if (roomQueueInfo != null) {
                CircleImageView circleImageView2 = this.e;
                IMChatRoomMember iMChatRoomMember2 = roomQueueInfo.mChatRoomMember;
                iMChatRoomMember2.getClass();
                if (a.g(circleImageView2, iMChatRoomMember2.getAvatar(), false, 0, 6) != null) {
                    return;
                }
            }
        }
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        Bundle arguments = getArguments();
        long j = arguments != null ? arguments.getLong("roomId") : 0L;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new PkMatchingDialog$onCreateView$$inlined$observeRoomEvent$1(j, null, this), 1, (Object) null);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_pk_matching;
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