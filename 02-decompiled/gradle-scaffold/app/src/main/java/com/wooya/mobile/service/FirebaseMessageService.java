package com.wooya.mobile.service;

import com.wooya.mobile.R;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.wooya.mobile.reciever.FcmJumpActivity;
import defpackage.fo2;
import java.util.Map;
import kotlin.Metadata;

public final class FirebaseMessageService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(fna fnaVar) {
        fnaVar.getClass();
        Log.d("MyFirebase", "RemoteMessage = " + fnaVar.getData() + " Notification " + fnaVar.getNotification());
        String str = (String) fnaVar.getData().get("action");
        ena notification = fnaVar.getNotification();
        notification.getClass();
        String strB = notification.b();
        ena notification2 = fnaVar.getNotification();
        notification2.getClass();
        String strA = notification2.a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IAuthCore iAuthCore = (IAuthCore) fo2.c(IAuthCore.class);
        if ((iAuthCore != null ? iAuthCore.getCurrentUid() : 0L) == 0) {
            return;
        }
        Map data = fnaVar.getData();
        data.getClass();
        Intent intent = new Intent(this, FcmJumpActivity.class);
        for (Map.Entry entry : data.entrySet()) {
            intent.putExtra((String) entry.getKey(), (String) entry.getValue());
        }
        Uri defaultUri = RingtoneManager.getDefaultUri(2);
        try {
            k49 k49Var = new k49(this, "notify_channel_fire");
            k49Var.m(R.mipmap.ic_launcher);
            if (TextUtils.isEmpty(strB)) {
                strB = "Ligo Live";
            }
            k49Var.h(strB);
            if (TextUtils.isEmpty(strA)) {
                strA = "Ligo Live";
            }
            k49Var.g(strA);
            k49Var.d(true);
            k49Var.n(defaultUri);
            intent.addFlags(67108864);
            k49Var.f(PendingIntent.getActivity(this, (int) (System.currentTimeMillis() / 1000), intent, 67108864));
            Object systemService = getSystemService("notification");
            systemService.getClass();
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (Build.VERSION.SDK_INT >= 26) {
                gx.f();
                notificationManager.createNotificationChannel(gx.a());
            }
            notificationManager.notify((int) (System.currentTimeMillis() / 1000), k49Var.b());
        } catch (Exception e) {
            CrashReport.postCatchedException(e);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(String str) {
        str.getClass();
        Log.d("MyFirebase", "Token = " + str);
    }
}