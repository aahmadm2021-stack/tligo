package com.wooya.mobile.room.wishgift.base;

import android.os.Bundle;
import androidx.lifecycle.c;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment;
import kotlin.Metadata;

public abstract class BaseWishGiftDialog extends BaseComposeBottomSheetDialogFragment {
    public void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new BaseWishGiftDialog$onCreate$$inlined$observeRoomEvent$1(roomId, null, this), 1, (Object) null);
    }

    public void W6() {
    }
}