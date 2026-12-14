package com.hl.cocos.bridge;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.f32;
import kotlin.Metadata;

public final class CocosMainProcessBridgeService extends Service {
    public final f32 a = new f32();

    public final IBinder onBind(Intent intent) {
        return this.a;
    }

    public final void onCreate() {
        super.onCreate();
        hh1.g = this;
    }

    public final void onDestroy() {
        if (hh1.g == this) {
            hh1.g = null;
        }
        this.a.a.kill();
        super.onDestroy();
    }
}