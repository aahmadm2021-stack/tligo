package com.wooya.mobile.ui.me.setting.activity;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.messaging.FirebaseMessaging;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.debug.DebugConfig;
import com.tongdaxing.xchat_core.state.UiStateKt;
import defpackage.i43;
import defpackage.xy0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DebugActivity extends AppCompatActivity {
    public static final /* synthetic */ int d = 0;
    public hm9 c;

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        DebugConfig debugConfig = DemoCache.getDebugConfig();
        int i = 0;
        if (debugConfig == null) {
            debugConfig = new DebugConfig(false, false, 3, (DefaultConstructorMarker) null);
        }
        FirebaseMessaging.c().f().addOnCompleteListener(new xy0(this, 27));
        this.c = qi2.E(UiStateKt.toastDefault);
        kb2.a(this, new androidx.compose.runtime.internal.a(-454685627, true, new i43(i, this, debugConfig)));
    }
}