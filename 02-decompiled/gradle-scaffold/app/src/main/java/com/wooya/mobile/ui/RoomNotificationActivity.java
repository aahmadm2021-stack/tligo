package com.wooya.mobile.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.juxiao.library_utils.SystemUtil;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import com.wooya.mobile.LigoLiveApplication;
import com.wooya.mobile.ui.launch.activity.SplashActivity;
import defpackage.mxa;
import defpackage.sv0;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: isLogin
 * Key Role Branches:
 *   - L87 [Auth / Verified / Guest]: if (!fo2.c(IAuthCore.class).isLogin() || !z) {
 */

public final class RoomNotificationActivity extends BaseMvvmActivity {
    public static final /* synthetic */ int h = 0;
    public int c;
    public int d = 3;
    public long e;
    public String f;
    public q77 g;

    public final void initiate() {
        Bundle extras;
        q77 q77Var = this.g;
        if (q77Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        q77Var.a.setOnTouchListener(new sv0(this, 6));
        boolean z = false;
        this.c = getIntent().getIntExtra("TYPE", 0);
        this.d = getIntent().getIntExtra("ROOM_TYPE", 3);
        this.e = getIntent().getLongExtra("ROOM_UID", 0L);
        this.f = getIntent().getStringExtra("ROOM_COVER");
        if (this.e == 0 && (extras = getIntent().getExtras()) != null) {
            String string = extras.getString("JMessageExtra");
            wt6.Y("EmptyActivity", z8.l("JMessageExtra: ", string), new long[]{715});
            try {
                Json jsonJson_ok = Json.Companion.parse(string).json_ok("n_extras");
                this.d = Json.num$default(jsonJson_ok, "roomType", 0, 2, (Object) null);
                long jNum$default = Json.num$default(jsonJson_ok, "roomUid", 0, 2, (Object) null);
                if (jNum$default < 0) {
                    jNum$default = 0;
                }
                this.e = jNum$default;
                this.c = 1;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.e == 0) {
            try {
                wt6.Y("EmptyActivity", "huaweiDispose: " + getIntent().getData(), new long[]{715});
                Json jsonJson_ok2 = Json.Companion.parse(String.valueOf(getIntent().getData())).json_ok("n_extras");
                this.d = Json.num$default(jsonJson_ok2, "roomType", 0, 2, (Object) null);
                this.e = Json.num$default(jsonJson_ok2, "roomUid", 0, 2, (Object) null);
                this.c = 1;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        String packageName = getPackageName();
        packageName.getClass();
        int appAliveStatus = SystemUtil.getAppAliveStatus(this, packageName);
        wt6.Y("EmptyActivity", "appStatus: " + appAliveStatus + "\t" + fo2.c(IAuthCore.class).isLogin(), new long[]{715});
        if (appAliveStatus == 0) {
            Intent intent = new Intent(this, SplashActivity.class);
            intent.setFlags(268468224);
            startActivity(intent);
            return;
        }
        if (appAliveStatus == 1 || appAliveStatus == 2) {
            Iterator it = LigoLiveApplication.i.iterator();
            it.getClass();
            while (it.hasNext()) {
                if (((Activity) it.next()) instanceof MainActivity) {
                    z = true;
                    break;
                }
            }
            if (!fo2.c(IAuthCore.class).isLogin() || !z) { // [ROLE: Auth / Verified / Guest]
                Intent intent2 = new Intent(this, SplashActivity.class);
                intent2.setFlags(268468224);
                startActivity(intent2);
            } else if (this.c == 1) {
                mxa.o(this, this.e, this.d, this.f, 0, 112);
            } else {
                Set set = MainActivity.q;
                iff.X(this);
            }
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        finish();
    }

    public final View setContentView() {
        q77 q77VarInflate = q77.inflate(getLayoutInflater());
        q77VarInflate.getClass();
        this.g = q77VarInflate;
        View root = q77VarInflate.getRoot();
        root.getClass();
        return root;
    }
}