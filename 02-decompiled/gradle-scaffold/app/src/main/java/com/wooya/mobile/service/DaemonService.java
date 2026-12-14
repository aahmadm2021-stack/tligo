package com.wooya.mobile.service;

import com.wooya.mobile.R;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.wooya.mobile.reciever.NotificationClickReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class DaemonService extends Service {
    public static final long[] b = {0};
    public static boolean c;
    public Notification a;

    public final void a() {
        String string;
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || (string = currentRoomInfo.getTitle()) == null) {
            string = getString(R.string.app_name);
            string.getClass();
        }
        k49 k49Var = new k49(this, getPackageName());
        Object systemService = getSystemService("notification");
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        int i = Build.VERSION.SDK_INT;
        long[] jArr = b;
        if (i >= 26 && notificationManager != null) {
            gx.f();
            NotificationChannel notificationChannel = new NotificationChannel(getPackageName(), getResources().getString(R.string.app_name), 2);
            notificationChannel.canShowBadge();
            notificationChannel.enableLights(false);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(jArr);
            notificationChannel.setSound((Uri) null, (AudioAttributes) null);
            notificationChannel.setLockscreenVisibility(-1);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        k49Var.i(8);
        Notification notification = k49Var.t;
        notification.vibrate = jArr;
        k49Var.n((Uri) null);
        notification.icon = R.mipmap.ic_launcher;
        k49Var.h(string);
        k49Var.g(getString(R.string.click_back_room));
        k49Var.d(true);
        k49Var.g = PendingIntent.getBroadcast(getApplicationContext(), (int) System.currentTimeMillis(), new Intent(this, NotificationClickReceiver.class), i >= 31 ? 33554432 : 134217728);
        Notification notificationB = k49Var.b();
        this.a = notificationB;
        if (i < 29) {
            startForeground(100, notificationB);
            return;
        }
        try {
            notificationB.getClass();
            if (i >= 34) {
                ln.N(this, notificationB);
            } else if (i >= 29) {
                ln.M(this, notificationB);
            } else {
                startForeground(100, notificationB);
            }
        } catch (Exception e) {
            wt6.F("DaemonService", ric.e(e, "startForeground error "), new long[]{724});
            try {
                stopSelf();
            } catch (Exception unused) {
            }
        }
    }

    public final IBinder onBind(Intent intent) {
        return null;
    }

    public final void onCreate() {
        super.onCreate();
        a();
        c = true;
    }

    public final void onDestroy() {
        super.onDestroy();
        c = false;
        stopForeground(true);
    }

    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean zB = Intrinsics.b(intent != null ? intent.getAction() : null, "ACTION_STOP_SERVICE");
        Notification notification = this.a;
        if (zB) {
            if (notification == null) {
                a();
            }
            stopSelf();
            return 2;
        }
        if (notification != null) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                try {
                    if (i3 >= 34) {
                        ln.N(this, notification);
                    } else if (i3 >= 29) {
                        ln.M(this, notification);
                    } else {
                        startForeground(100, notification);
                    }
                } catch (Exception e) {
                    wt6.F("DaemonService", ric.e(e, "startForeground error "), new long[]{724});
                    try {
                        stopSelf();
                    } catch (Exception unused) {
                    }
                }
            } else {
                startForeground(100, notification);
            }
        }
        return 1;
    }

    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        try {
            wt6.Y("DaemonService", "onTaskRemoved", new long[]{724});
        } catch (Exception unused) {
        }
        e90.e0(this);
        ReUsedSocketFactory.destroy();
        AvRoomDataManager.get().release();
    }
}