package com.wooya.mobile.room.roompk;

import android.os.Bundle;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomAudioPkData;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.f0;
import defpackage.je0;
import defpackage.ke0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */

public final class AudioRoomPkPropSelectDialog extends BaseComposeDialogFragment {
    public boolean g;
    public final ta7 b = kotlin.a.b(new je0(this, 0));
    public final ta7 c = kotlin.a.b(new je0(this, 1));
    public final ta7 d = kotlin.a.b(new je0(this, 2));
    public final ta7 e = kotlin.a.b(new je0(this, 3));
    public final ArrayList f = new ArrayList();
    public final ta7 h = kotlin.a.b(new f0(26));
    public final ArrayList i = new ArrayList();

    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-457165556);
        int i2 = 4;
        int i3 = (um5Var.h(this) ? 4 : 2) | i;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            int iIntValue = ((Number) this.c.getValue()).intValue();
            long[] jArrR0 = CollectionsKt.r0(this.i);
            boolean z = this.g;
            List list = (List) this.b.getValue();
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (zH || objO == obj) {
                objO = new je0(this, i2);
                um5Var.k0(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new ke0(this);
                um5Var.k0(objO2);
            }
            hme.a(iIntValue, jArrR0, z, this.f, list, function0, (Function2) objO2, um5Var, 0);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ke0(this, i);
        }
    }

    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        ArrayList arrayList2;
        IMChatRoomMember pkRoomUser;
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        this.g = !AvRoomDataManager.get().isInPkLeft();
        int i = -1;
        while (true) {
            arrayList = this.i;
            arrayList2 = this.f;
            if (i >= 10) {
                break;
            }
            RoomQueueInfo roomPkQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomPkQueueMemberInfoByMicPosition(i);
            IMChatRoomMember iMChatRoomMember = roomPkQueueMemberInfoByMicPosition != null ? roomPkQueueMemberInfoByMicPosition.mChatRoomMember : null;
            ta7 ta7Var = this.d;
            if (iMChatRoomMember != null) {
                IMChatRoomMember iMChatRoomMember2 = roomPkQueueMemberInfoByMicPosition.mChatRoomMember;
                iMChatRoomMember2.getClass();
                long longAccount = iMChatRoomMember2.getLongAccount();
                IMChatRoomMember iMChatRoomMember3 = roomPkQueueMemberInfoByMicPosition.mChatRoomMember;
                iMChatRoomMember3.getClass();
                arrayList2.add(new ne0(longAccount, iMChatRoomMember3.getAvatar(), i + 1));
                long[] jArr = (long[]) ta7Var.getValue();
                IMChatRoomMember iMChatRoomMember4 = roomPkQueueMemberInfoByMicPosition.mChatRoomMember;
                iMChatRoomMember4.getClass();
                if (n50.r(jArr, iMChatRoomMember4.getLongAccount())) {
                    IMChatRoomMember iMChatRoomMember5 = roomPkQueueMemberInfoByMicPosition.mChatRoomMember;
                    iMChatRoomMember5.getClass();
                    arrayList.add(Long.valueOf(iMChatRoomMember5.getLongAccount()));
                }
            } else if (i == -1 && (pkRoomUser = AvRoomAudioPkData.INSTANCE.getPkRoomUser()) != null) {
                arrayList2.add(new ne0(pkRoomUser.getLongAccount(), pkRoomUser.getAvatar(), 0));
                if (n50.r((long[]) ta7Var.getValue(), pkRoomUser.getLongAccount())) {
                    arrayList.add(Long.valueOf(pkRoomUser.getLongAccount()));
                }
            }
            i++;
        }
        if (arrayList.isEmpty() && !arrayList2.isEmpty()) {
            arrayList.add(Long.valueOf(((ne0) arrayList2.get(0)).a));
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.e.getValue()).longValue();
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new AudioRoomPkPropSelectDialog$onCreate$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
    }
}