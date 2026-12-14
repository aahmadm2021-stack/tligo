package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.ha;
import defpackage.o46;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public abstract class AudioRoomPkOperationBaseDialog extends BaseMvpStatusDialogFragment<o46, AudioRoomPkPresenter> implements o46 {
    public final ta7 a = kotlin.a.b(new ha(this, 13));
    public Function0 b;

    public void U6(RoomEvent roomEvent) {
        Integer numValueOf = roomEvent != null ? Integer.valueOf(roomEvent.getEvent()) : null;
        if (numValueOf != null && numValueOf.intValue() == 137) {
            S6();
        } else if (numValueOf != null && numValueOf.intValue() == 136) {
            T6();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.a.getValue()).longValue();
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new AudioRoomPkOperationBaseDialog$onCreate$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        Function0 function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
        this.b = null;
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (window != null) {
            window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        }
        if (window != null) {
            window.setGravity(17);
        }
    }

    public void S6() {
    }

    public void T6() {
    }
}