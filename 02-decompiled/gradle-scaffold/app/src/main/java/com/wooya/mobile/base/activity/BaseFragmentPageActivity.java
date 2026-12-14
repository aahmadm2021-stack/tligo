package com.wooya.mobile.base.activity;

import com.wooya.mobile.R;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import androidx.fragment.app.v;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.view.IEdgeToEdge;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import kotlin.Metadata;

public final class BaseFragmentPageActivity extends FragmentActivity implements bg4, IEdgeToEdge {
    public static final /* synthetic */ int c = 0;

    public final boolean isTranslucentOrFloating() {
        Exception e;
        boolean zBooleanValue;
        try {
            Object obj = Class.forName("com.android.internal.R$styleable").getField("Window").get((Object) null);
            obj.getClass();
            TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes((int[]) obj);
            typedArrayObtainStyledAttributes.getClass();
            Method method = ActivityInfo.class.getMethod("isTranslucentOrFloating", new Class[]{TypedArray.class});
            method.setAccessible(true);
            Object objInvoke = method.invoke((Object) null, new Object[]{typedArrayObtainStyledAttributes});
            objInvoke.getClass();
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
            try {
                method.setAccessible(false);
                return zBooleanValue;
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                return zBooleanValue;
            }
        } catch (Exception e3) {
            e = e3;
            zBooleanValue = false;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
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
        ac4.a(this);
        setContentView(R.layout.activity_fragment);
        View decorView = getWindow().getDecorView();
        vg0 vg0Var = new vg0(this, 5);
        WeakHashMap weakHashMap = sae.a;
        jae.c(decorView, vg0Var);
        n43.H(this);
        if (getIntent().getBooleanExtra("bundle_full_screen", false)) {
            CommonViewExtKt.setGone(findViewById(R.id.sbv));
        }
        Class serializableExtra = getIntent().getSerializableExtra("class");
        Class cls = serializableExtra instanceof Class ? serializableExtra : null;
        if (cls == null) {
            finish();
            return;
        }
        Fragment fragmentE = getSupportFragmentManager().E(cls.getName());
        if (fragmentE == null) {
            v vVarJ = getSupportFragmentManager().J();
            getClassLoader();
            fragmentE = vVarJ.a(cls.getName());
            fragmentE.setArguments(getIntent().getBundleExtra("bundle"));
        }
        a0 supportFragmentManager = getSupportFragmentManager();
        a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
        aVarF.e(R.id.nav_host_fragment, fragmentE, cls.getName());
        aVarF.i(true, true);
    }

    public final void onStart() {
        boe zneVar;
        super.onStart();
        Window window = getWindow();
        e3c e3cVar = new e3c(getWindow().getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        zneVar.M(true);
    }

    public final void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            return;
        }
        super/*android.app.Activity*/.setRequestedOrientation(i);
    }
}