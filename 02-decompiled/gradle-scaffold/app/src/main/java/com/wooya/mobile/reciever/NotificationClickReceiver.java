package com.wooya.mobile.reciever;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.wooya.mobile.room.activity.RoomFrameActivity;
import com.wooya.mobile.ui.RoomNotificationActivity;
import kotlin.Metadata;

public final class NotificationClickReceiver extends BroadcastReceiver {
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            if (currentRoomInfo.getRoomType() != 3) {
                currentRoomInfo = null;
            }
            if (currentRoomInfo != null) {
                if (UIUtils.isTopActivity(RoomFrameActivity.class)) {
                    wt6.Y("NotificationClickReceiver", "isTopActivity true", new long[]{715});
                    return;
                }
                wt6.Y("NotificationClickReceiver", "isTopActivity false", new long[]{715});
                int i = RoomNotificationActivity.h;
                long uid = currentRoomInfo.getUid();
                int type = currentRoomInfo.getType();
                String avatar = currentRoomInfo.getAvatar();
                Intent intent2 = new Intent(context, RoomNotificationActivity.class);
                intent2.addFlags(268435456);
                intent2.putExtra("TYPE", 1);
                intent2.putExtra("ROOM_UID", uid);
                intent2.putExtra("ROOM_TYPE", type);
                intent2.putExtra("ROOM_COVER", avatar);
                context.startActivity(intent2);
            }
        }
    }
}