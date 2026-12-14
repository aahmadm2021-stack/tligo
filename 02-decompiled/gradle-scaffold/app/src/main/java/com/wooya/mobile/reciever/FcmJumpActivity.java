package com.wooya.mobile.reciever;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.LigoLiveApplication;
import com.wooya.mobile.reciever.FcmJumpActivity;
import com.wooya.mobile.ui.MainActivity;
import com.wooya.mobile.ui.active.activity.ActivityDetailActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicDetailActivity;
import com.wooya.mobile.ui.launch.activity.SplashActivity;
import com.wooya.mobile.ui.me.shopping.activity.StoreActivity;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.mxa;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

public final class FcmJumpActivity extends AppCompatActivity {
    public static final /* synthetic */ int h = 0;
    public final ta7 c;
    public final ta7 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;

    public FcmJumpActivity() {
        final int i = 0;
        this.c = a.b(new Function0(this) { // from class: su4
            public final /* synthetic */ FcmJumpActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                FcmJumpActivity fcmJumpActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("action");
                    case 1:
                        int i4 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("id");
                    case 2:
                        int i5 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("uid");
                    case 3:
                        int i6 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("url");
                    default:
                        int i7 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("type");
                }
            }
        });
        final int i2 = 1;
        this.d = a.b(new Function0(this) { // from class: su4
            public final /* synthetic */ FcmJumpActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                FcmJumpActivity fcmJumpActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("action");
                    case 1:
                        int i5 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("id");
                    case 2:
                        int i6 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("uid");
                    case 3:
                        int i7 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("url");
                    default:
                        int i8 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("type");
                }
            }
        });
        final int i3 = 2;
        this.e = a.b(new Function0(this) { // from class: su4
            public final /* synthetic */ FcmJumpActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                FcmJumpActivity fcmJumpActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("action");
                    case 1:
                        int i6 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("id");
                    case 2:
                        int i7 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("uid");
                    case 3:
                        int i8 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("url");
                    default:
                        int i9 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("type");
                }
            }
        });
        final int i4 = 3;
        this.f = a.b(new Function0(this) { // from class: su4
            public final /* synthetic */ FcmJumpActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                FcmJumpActivity fcmJumpActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("action");
                    case 1:
                        int i7 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("id");
                    case 2:
                        int i8 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("uid");
                    case 3:
                        int i9 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("url");
                    default:
                        int i10 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("type");
                }
            }
        });
        final int i5 = 4;
        this.g = a.b(new Function0(this) { // from class: su4
            public final /* synthetic */ FcmJumpActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                FcmJumpActivity fcmJumpActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("action");
                    case 1:
                        int i8 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("id");
                    case 2:
                        int i9 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("uid");
                    case 3:
                        int i10 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("url");
                    default:
                        int i11 = FcmJumpActivity.h;
                        return fcmJumpActivity.getIntent().getStringExtra("type");
                }
            }
        });
    }

    public final void onCreate(Bundle bundle) {
        FcmJumpActivity fcmJumpActivity;
        Integer intOrNull;
        Long lA0;
        Long lA1;
        int iIntValue = 0;
        if (Build.VERSION.SDK_INT == 26) {
            try {
                Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                obj.getClass();
                ((ActivityInfo) obj).screenOrientation = -1;
                declaredField.setAccessible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setRequestedOrientation(1);
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        Stack stack = LigoLiveApplication.i;
        if (stack == null || !stack.isEmpty()) {
            Iterator it = stack.iterator();
            while (it.hasNext()) {
                if (((Activity) it.next()) instanceof MainActivity) {
                    String str = (String) this.c.getValue();
                    if (str != null) {
                        int iHashCode = str.hashCode();
                        ta7 ta7Var = this.d;
                        long jLongValue = 0;
                        switch (iHashCode) {
                            case -1655966961:
                                fcmJumpActivity = this;
                                if (str.equals("activity")) {
                                    String str2 = (String) ta7Var.getValue();
                                    Intent intentPutExtra = new Intent(fcmJumpActivity, ActivityDetailActivity.class).putExtra("id", str2 != null ? Integer.parseInt(str2) : 0);
                                    intentPutExtra.getClass();
                                    fcmJumpActivity.startActivity(intentPutExtra);
                                    break;
                                }
                                break;
                            case 117588:
                                fcmJumpActivity = this;
                                if (str.equals("web")) {
                                    int i = CommonWebViewActivity.S;
                                    f18.H0(fcmJumpActivity, (String) fcmJumpActivity.f.getValue());
                                    break;
                                }
                                break;
                            case 3052376:
                                fcmJumpActivity = this;
                                if (str.equals("chat")) {
                                    dl6.R(fcmJumpActivity, (String) ta7Var.getValue());
                                    break;
                                }
                                break;
                            case 3165170:
                                fcmJumpActivity = this;
                                if (str.equals("game")) {
                                    String str3 = (String) ta7Var.getValue();
                                    if (str3 != null) {
                                        StringsKt.a0(str3);
                                    }
                                    Set set = MainActivity.q;
                                    iff.X(fcmJumpActivity);
                                    break;
                                }
                                break;
                            case 3343801:
                                fcmJumpActivity = this;
                                if (str.equals("main")) {
                                    Set set2 = MainActivity.q;
                                    iff.X(fcmJumpActivity);
                                    break;
                                }
                                break;
                            case 3506395:
                                if (!str.equals("room")) {
                                    fcmJumpActivity = this;
                                } else {
                                    String str4 = (String) this.e.getValue();
                                    if (str4 != null && (lA0 = StringsKt.a0(str4)) != null) {
                                        jLongValue = lA0.longValue();
                                    }
                                    long j = jLongValue;
                                    String str5 = (String) this.g.getValue();
                                    if (str5 != null && (intOrNull = StringsKt.toIntOrNull(str5)) != null) {
                                        iIntValue = intOrNull.intValue();
                                    }
                                    fcmJumpActivity = this;
                                    mxa.o(fcmJumpActivity, j, iIntValue, UiStateKt.toastDefault, 0, 112);
                                }
                                break;
                            case 109770977:
                                if (!str.equals("store")) {
                                    fcmJumpActivity = this;
                                } else {
                                    Intent intent = new Intent(this, StoreActivity.class);
                                    intent.putExtra("tabId", -1);
                                    startActivity(intent);
                                    fcmJumpActivity = this;
                                }
                                break;
                            case 2124767295:
                                if (!str.equals("dynamic")) {
                                    fcmJumpActivity = this;
                                } else {
                                    String str6 = (String) ta7Var.getValue();
                                    if (str6 != null && (lA1 = StringsKt.a0(str6)) != null) {
                                        jLongValue = lA1.longValue();
                                    }
                                    Intent intent2 = new Intent(this, DynamicDetailActivity.class);
                                    intent2.putExtra("dynamicId", jLongValue);
                                    intent2.putExtra("clubBean", (Parcelable) null);
                                    startActivity(intent2);
                                    fcmJumpActivity = this;
                                }
                                break;
                            default:
                                fcmJumpActivity = this;
                                break;
                        }
                        fcmJumpActivity.finish();
                        return;
                    }
                    fcmJumpActivity = this;
                    Set set3 = MainActivity.q;
                    iff.X(fcmJumpActivity);
                    fcmJumpActivity.finish();
                    return;
                }
            }
        }
        Intent intent3 = getIntent();
        intent3.getClass();
        Intent intent4 = new Intent(this, SplashActivity.class);
        intent4.setFlags(268468224);
        intent4.putExtra("action", intent3.getStringExtra("action"));
        intent4.putExtra("uid", intent3.getStringExtra("uid"));
        intent4.putExtra("type", intent3.getStringExtra("type"));
        intent4.putExtra("id", intent3.getStringExtra("id"));
        intent4.putExtra("url", intent3.getStringExtra("url"));
        startActivity(intent4);
        finish();
    }
}