package com.wooya.mobile.ui.launch.activity;

import android.content.Intent;
import android.view.View;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.im.attachment.nim.OpenRoomNotiAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import defpackage.ric;
import defpackage.skd;
import defpackage.sxe;
import defpackage.wt6;
import defpackage.z8;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

public final class NimMiddleProcessActivity extends BaseMvvmActivity {
    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final void initiate() {
        Intent intent = getIntent();
        OpenRoomNotiAttachment openRoomNotiAttachment = null;
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("com.netease.nim.EXTRA.NOTIFY_CONTENT") : null;
        List list = skd.g(serializableExtra) ? (List) serializableExtra : null;
        if (list != null && !sxe.E(list)) {
            IMMessage iMMessage = (IMMessage) z8.f(1, list);
            if (iMMessage.getMsgType() != MsgTypeEnum.custom) {
                SessionTypeEnum sessionType = iMMessage.getSessionType();
                int i = sessionType == null ? -1 : q29.a[sessionType.ordinal()];
                if (i == 1) {
                    NimUIKit.startP2PSession(this, iMMessage.getSessionId());
                } else if (i != 2) {
                    wt6.F("NimMiddleProcessActivity", "parseNormalSession >> sessionType : " + iMMessage.getSessionType(), 702);
                } else {
                    NimUIKit.startTeamSession(this, iMMessage.getSessionId());
                }
            } else if (iMMessage.getAttachment() != null && (iMMessage.getAttachment() instanceof CustomAttachment)) {
                MsgAttachment attachment = iMMessage.getAttachment();
                attachment.getClass();
                CustomAttachment customAttachment = (CustomAttachment) attachment;
                if (customAttachment.getFirst() == 6) {
                    OpenRoomNotiAttachment openRoomNotiAttachment2 = customAttachment instanceof OpenRoomNotiAttachment ? (OpenRoomNotiAttachment) customAttachment : null;
                    if (openRoomNotiAttachment2 != null) {
                        if (openRoomNotiAttachment2.getUid() > 0 && openRoomNotiAttachment2.getRoomType() > 0) {
                            openRoomNotiAttachment = openRoomNotiAttachment2;
                        }
                        if (openRoomNotiAttachment != null) {
                            mxa.o(this, openRoomNotiAttachment.getUid(), openRoomNotiAttachment.getRoomType(), openRoomNotiAttachment.getAvatar(), 0, RoomEvent.ROOM_COUPLE_UP_MICRO);
                        }
                    }
                } else {
                    wt6.F("NimMiddleProcessActivity", ric.b(customAttachment.getFirst(), "parseCustomAttachment >> first : "), 702);
                }
            }
        }
        finish();
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final View setContentView() {
        q77 q77VarInflate = q77.inflate(getLayoutInflater());
        q77VarInflate.getClass();
        View root = q77VarInflate.getRoot();
        root.getClass();
        return root;
    }
}