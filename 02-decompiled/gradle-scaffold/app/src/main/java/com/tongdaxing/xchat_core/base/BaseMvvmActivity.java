package com.tongdaxing.xchat_core.base;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c;
import com.juxiao.androidx.international.utils.a;
import com.juxiao.androidx.widget.AppToolBar;
import com.netease.nimlib.session.MsgDBHelperConstants;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.R$mipmap;
import com.tongdaxing.xchat_core.ext.ActivityExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.view.IEdgeToEdge;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import defpackage.ac4;
import defpackage.bg4;
import defpackage.dp2;
import defpackage.fo2;
import defpackage.ih7;
import defpackage.in2;
import defpackage.jae;
import defpackage.jm3;
import defpackage.n0f;
import defpackage.n43;
import defpackage.np2;
import defpackage.os3;
import defpackage.rb4;
import defpackage.rd2;
import defpackage.sae;
import defpackage.ta7;
import defpackage.wt6;
import defpackage.xne;
import defpackage.yg6;
import io.reactivex.exceptions.CompositeException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

public abstract class BaseMvvmActivity extends AppCompatActivity implements rb4, bg4, IEdgeToEdge {
    private rd2 mCompositeDisposable;
    private jm3 mDialogManager;
    private iq9 mListener;

    public static final void back$lambda$0(BaseMvvmActivity baseMvvmActivity) {
        ActivityExtKt.hideIME$default(baseMvvmActivity, null, 1, null);
        baseMvvmActivity.finish();
    }

    private final void fixOrientation() {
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
    }

    private final boolean isTranslucentOrFloating() {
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

    public static final xne onCreate$lambda$1(BaseMvvmActivity baseMvvmActivity, View view, xne xneVar) {
        view.getClass();
        xneVar.getClass();
        yg6 yg6VarI = xneVar.a.i(519);
        yg6VarI.getClass();
        view.setPadding(view.getPaddingLeft(), baseMvvmActivity.needMarginTopBar() ? yg6VarI.b : 0, view.getPaddingRight(), baseMvvmActivity.needMarginBottomBar() ? yg6VarI.d : 0);
        return xneVar;
    }

    private final void setStatusBar() {
        n43.H(this);
    }

    private final Configuration updateConfigurationIfSupported(Configuration configuration) {
        if (!configuration.getLocales().isEmpty()) {
            return configuration;
        }
        ta7 ta7Var = a.a;
        configuration.setLocale(a.b(n0f.n(this)));
        return configuration;
    }

    public void addDisposable(os3 os3Var) {
        if (os3Var == null) {
            return;
        }
        rd2 rd2Var = this.mCompositeDisposable;
        if (rd2Var == null) {
            rd2Var = new rd2();
            this.mCompositeDisposable = rd2Var;
        }
        if (rd2Var != null) {
            rd2Var.b(os3Var);
        }
    }

    public void applyOverrideConfiguration(Configuration configuration) {
        configuration.getClass();
        super/*android.view.ContextThemeWrapper*/.applyOverrideConfiguration(updateConfigurationIfSupported(configuration));
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        applyOverrideConfiguration(new Configuration());
    }

    public final void back(AppToolBar appToolBar) {
        appToolBar.getClass();
        appToolBar.setOnLeftImgBtnClickListener(new pw0(this));
    }

    public boolean blackStatusBar() {
        return true;
    }

    public void checkPermission(iq9 iq9Var, int i, String... strArr) {
        iq9Var.getClass();
        strArr.getClass();
        this.mListener = iq9Var;
        if (!uhf.w(this, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            uhf.M(this, getString(i), RoomEvent.ROOM_EVENT_OPEN_GIFT, (String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        iq9 iq9Var2 = this.mListener;
        if (iq9Var2 != null) {
            iq9Var2.e();
        }
    }

    public final void dismissDialog() {
        jm3 jm3Var = this.mDialogManager;
        if (jm3Var != null) {
            jm3Var.b();
        }
    }

    public jm3 getDialogManager() {
        jm3 jm3Var = this.mDialogManager;
        if (jm3Var == null) {
            jm3Var = new jm3(this);
            jm3Var.d = false;
            this.mDialogManager = jm3Var;
        }
        if (jm3Var != null) {
            jm3Var.e = AvRoomDataManager.get().getCurrentRoomInfo() == null ? R$mipmap.ic_dialog_common_confim_bg : R$mipmap.ic_dialog_common_confim_bg2;
        }
        jm3 jm3Var2 = this.mDialogManager;
        jm3Var2.getClass();
        return jm3Var2;
    }

    public boolean handleBack() {
        ActivityExtKt.hideIME$default(this, null, 1, null);
        return false;
    }

    public abstract void initiate();

    public boolean isPortraitOrientation() {
        return true;
    }

    public boolean needMarginBottomBar() {
        return true;
    }

    public boolean needMarginTopBar() {
        return false;
    }

    public boolean needSteepStateBar() {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            fixOrientation();
        } else if (isPortraitOrientation()) {
            setRequestedOrientation(1);
        }
        ac4.a(this);
        super.onCreate(bundle);
        BackNavigationKt.registerBackHandler(this, new pw0(this));
        View decorView = getWindow().getDecorView();
        pw0 pw0Var = new pw0(this);
        WeakHashMap weakHashMap = sae.a;
        jae.c(decorView, pw0Var);
        if (needSteepStateBar()) {
            setStatusBar();
        }
        setContentView(setContentView());
        fo2.b(this);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent(AppFlowBus.BUS_EVENT_ROOM_EVENT);
        CoroutineScopeExtKt.launchIo$default((np2) ih7VarA, (dp2) null, (Function2) new BaseMvvmActivity$onCreate$.inlined.observeRoomEvent.1(-1L, (in2) null, this), 1, (Object) null);
        initiate();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onDestroy() throws CompositeException, RuntimeException {
        fo2.e(this);
        rd2 rd2Var = this.mCompositeDisposable;
        if (rd2Var != null) {
            if (rd2Var.b) {
                rd2Var = null;
            }
            if (rd2Var != null) {
                rd2Var.dispose();
                rd2Var.d();
            }
        }
        jm3 jm3Var = this.mDialogManager;
        if (jm3Var != null) {
            jm3Var.e();
        }
        this.mDialogManager = null;
        wt6.Y(getClass().getName(), "onDestroy", 900, 723);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onPause() {
        super.onPause();
        if (isDestroyed() || isFinishing()) {
            fo2.e(this);
        }
    }

    @Override // defpackage.rb4
    public void onPermissionsAllGranted() {
        iq9 iq9Var = this.mListener;
        if (iq9Var != null) {
            iq9Var.e();
        }
    }

    @Override // defpackage.rb4
    public void onPermissionsDenied(int i, List<String> list) {
        uhf.k(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, list);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        uhf.A(i, strArr, iArr, this);
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        super.onStart();
        n43.I(this, blackStatusBar());
    }

    public abstract View setContentView();

    public void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            return;
        }
        super.setRequestedOrientation(i);
    }

    public void toast(int i) {
        toast(i, 0);
    }

    public void toast(String str) {
        toast(str, 0);
    }

    public void toast(int i, int i2) {
        SingleToastUtil.showToast(i, i2);
    }

    public void toast(String str, int i) {
        SingleToastUtil.showToast(str, i);
    }

    public void onReceiveChatRoomEvent(RoomEvent roomEvent) {
    }

    @Override // defpackage.rb4
    public void onPermissionsGranted(int i, List<String> list) {
    }
}