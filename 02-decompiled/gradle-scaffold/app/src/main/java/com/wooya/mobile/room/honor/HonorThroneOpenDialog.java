package com.wooya.mobile.room.honor;

import com.wooya.mobile.R;

import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.prepare.LivePreviewLastSelectBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.gs7;
import defpackage.gt4;
import defpackage.kr0;
import defpackage.l16;
import defpackage.m16;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: currentUid
 */

public final class HonorThroneOpenDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new m16(this, 0));
    public final ta7 c = kotlin.a.b(new hq5(18));

    public final void S6(kd2 kd2Var, int i) {
        kd2 kd2Var2;
        RoomInfo currentRoomInfo;
        kd2 kd2Var3 = (um5) kd2Var;
        kd2Var3.c0(-972238048);
        int i2 = 2;
        int i3 = (kd2Var3.f(this) ? 4 : 2) | i;
        int i4 = 1;
        if (kd2Var3.R(i3 & 1, (i3 & 3) != 2)) {
            Object objO = kd2Var3.O();
            Object obj = id2.a;
            if (objO == obj) {
                RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
                objO = qi2.E(Boolean.valueOf(currentRoomInfo2 != null && currentRoomInfo2.getRoomMode() == 8));
                kd2Var3.k0(objO);
            }
            mw8 mw8Var = (mw8) objO;
            Object objO2 = kd2Var3.O();
            if (objO2 == obj) {
                RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(0);
                objO2 = qi2.E(Boolean.valueOf(((roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.getChatRoomMember() : null) == null || (currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo()) == null || currentRoomInfo.getRoomMode() != 8) ? false : true));
                kd2Var3.k0(objO2);
            }
            mw8 mw8Var2 = (mw8) objO2;
            Object objO3 = kd2Var3.O();
            if (objO3 == obj) {
                objO3 = qi2.E(Boolean.FALSE);
                kd2Var3.k0(objO3);
            }
            mw8 mw8Var3 = (mw8) objO3;
            boolean zBooleanValue = ((Boolean) mw8Var.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) mw8Var2.getValue()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) mw8Var3.getValue()).booleanValue();
            int i5 = i3 & 14;
            boolean z = i5 == 4;
            Object objO4 = kd2Var3.O();
            if (z || objO4 == obj) {
                objO4 = new m16(this, i4);
                kd2Var3.k0(objO4);
            }
            Function0 function0 = (Function0) objO4;
            boolean z2 = i5 == 4;
            Object objO5 = kd2Var3.O();
            if (z2 || objO5 == obj) {
                objO5 = new m16(this, i2);
                kd2Var3.k0(objO5);
            }
            Function0 function1 = (Function0) objO5;
            boolean z3 = i5 == 4;
            Object objO6 = kd2Var3.O();
            if (z3 || objO6 == obj) {
                objO6 = new kr0(this, 10, mw8Var3, mw8Var);
                kd2Var3.k0(objO6);
            }
            Function0 function2 = (Function0) objO6;
            Object objO7 = kd2Var3.O();
            if (objO7 == obj) {
                objO7 = new hq5(19);
                kd2Var3.k0(objO7);
            }
            Function0 function3 = (Function0) objO7;
            boolean z4 = i5 == 4;
            Object objO8 = kd2Var3.O();
            if (z4 || objO8 == obj) {
                objO8 = new m16(this, 3);
                kd2Var3.k0(objO8);
            }
            Function0 function4 = (Function0) objO8;
            boolean z5 = i5 == 4;
            Object objO9 = kd2Var3.O();
            if (z5 || objO9 == obj) {
                objO9 = new tp(this, mw8Var2, mw8Var3, mw8Var, 4);
                kd2Var3.k0(objO9);
            }
            kd2Var2 = kd2Var3;
            ile.d(zBooleanValue, zBooleanValue2, zBooleanValue3, function0, function1, function2, function3, function4, (Function0) objO9, kd2Var2, 1572864);
        } else {
            kd2Var2 = kd2Var3;
            kd2Var2.U();
        }
        wga wgaVarT = kd2Var2.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(this, i, 15);
        }
    }

    public final int T6() {
        return 80;
    }

    public final void V6(Window window) {
        super.V6(window);
        window.setLayout(-1, -2);
    }

    public final void X6(final int i, final Function0 function0, final Function1 function1) {
        ta7 ta7Var = this.b;
        if (((Number) ta7Var.getValue()).longValue() <= 0) {
            SingleToastUtil.showToast(R.string.load_failed);
            return;
        }
        function1.invoke(Boolean.TRUE);
        l16 l16Var = (l16) this.c.getValue();
        long jLongValue = ((Number) ta7Var.getValue()).longValue();
        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.honor.HonorThroneOpenDialog$changeHonorThrone$1
            public final void onFailure(int i2, String str) {
                HonorThroneOpenDialog honorThroneOpenDialog = this;
                FragmentActivity activity = honorThroneOpenDialog.getActivity();
                if (activity != null) {
                    activity.runOnUiThread(new w0(honorThroneOpenDialog, 25, function1, str));
                }
            }

            public final void onSuccess(String str, Object obj) {
                LivePreviewLastSelectBean lastLivePreviewBean = DemoCache.getLastLivePreviewBean(fo2.c(IAuthCore.class).getCurrentUid());
                if (lastLivePreviewBean == null) {
                    lastLivePreviewBean = new LivePreviewLastSelectBean();
                }
                if (1 == i) {
                    long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
                    lastLivePreviewBean.setAudioMode(8);
                    lastLivePreviewBean.setAudioSeats(12);
                    Unit unit = Unit.a;
                    DemoCache.saveLastLivePreviewBean(currentUid, lastLivePreviewBean);
                    DemoCache.selectAudioRoomMode(8);
                } else {
                    long currentUid2 = fo2.c(IAuthCore.class).getCurrentUid();
                    lastLivePreviewBean.setAudioMode(1);
                    lastLivePreviewBean.setAudioSeats(11);
                    Unit unit2 = Unit.a;
                    DemoCache.saveLastLivePreviewBean(currentUid2, lastLivePreviewBean);
                    DemoCache.selectAudioRoomMode(1);
                }
                HonorThroneOpenDialog honorThroneOpenDialog = this;
                FragmentActivity activity = honorThroneOpenDialog.getActivity();
                if (activity != null) {
                    activity.runOnUiThread(new w0(honorThroneOpenDialog, 26, function1, function0));
                }
            }
        };
        l16Var.getClass();
        Map defaultParams = l16Var.getDefaultParams();
        defaultParams.put("type", gs7.j(jLongValue, defaultParams, "roomId", i));
        l16Var.postRequest(UriProvider.changeRoomHonorThrone(), defaultParams, httpRequestCallBack);
    }

    public final void Y6(String str) {
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("HonorThroneOpenDialog_RESULT_ACTION", str)}), "HonorThroneOpenDialog_RESULT_TAG");
    }
}