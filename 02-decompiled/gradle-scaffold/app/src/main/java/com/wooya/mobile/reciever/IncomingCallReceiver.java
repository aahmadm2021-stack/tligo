package com.wooya.mobile.reciever;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tongdaxing.xchat_core.im.state.IPhoneCallStateCore;
import kotlin.Metadata;

public final class IncomingCallReceiver extends BroadcastReceiver {
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.PHONE_STATE".equals(intent != null ? intent.getAction() : null)) {
            String stringExtra = intent.getStringExtra("state");
            if (fo2.c(IPhoneCallStateCore.class) == null) {
                return;
            }
            fo2.c(IPhoneCallStateCore.class).callStateChanged(stringExtra);
        }
    }
}