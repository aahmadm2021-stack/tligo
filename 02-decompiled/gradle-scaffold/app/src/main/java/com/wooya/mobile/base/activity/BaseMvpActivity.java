package com.wooya.mobile.base.activity;

import com.wooya.mobile.R;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.hule.core.mvp.base.AbstractMvpActivity;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NetworkErrorFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.xchat_core.base.BackNavigationKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.view.IEdgeToEdge;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.wooya.mobile.base.fragment.BaseFragment;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import defpackage.ac4;
import defpackage.aoe;
import defpackage.bg4;
import defpackage.boe;
import defpackage.c56;
import defpackage.dp2;
import defpackage.e3c;
import defpackage.fo2;
import defpackage.h66;
import defpackage.hw0;
import defpackage.in2;
import defpackage.iw0;
import defpackage.jae;
import defpackage.jm3;
import defpackage.l10;
import defpackage.n0f;
import defpackage.n43;
import defpackage.np2;
import defpackage.nt2;
import defpackage.os3;
import defpackage.rb4;
import defpackage.rd2;
import defpackage.sae;
import defpackage.t3;
import defpackage.ta7;
import defpackage.wt6;
import defpackage.yg6;
import defpackage.zk3;
import io.reactivex.exceptions.CompositeException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public class BaseMvpActivity<V extends h66, P extends t3> extends AbstractMvpActivity<V, P> implements c56, rb4, View.OnClickListener, bg4, IEdgeToEdge {
    public static final int $stable = 8;
    public static final iw0 Companion = new iw0();
    protected static final int RC_PERM = 123;
    private static final String STATUS_TAG = "STATUS_TAG";
    private rd2 mCompositeDisposable;
    private jm3 mDialogManager;
    private iq9 mListener;

    public static /* synthetic */ void toast$default(BaseMvpActivity baseMvpActivity, int i, int i2, int i3, Object obj) throws UnsupportedOperationException {
        if (obj != null) {
            l10.o("Super calls with default arguments not supported in this target, function: toast");
            return;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        baseMvpActivity.toast(i, i2);
    }

    public final boolean K0() {
        Exception e;
        boolean zBooleanValue;
        try {
            int[] iArr = (int[]) Class.forName("com.android.internal.R$styleable").getField("Window").get((Object) null);
            iArr.getClass();
            TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes(iArr);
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

    public void addDisposable(os3 os3Var) {
        rd2 rd2Var = this.mCompositeDisposable;
        if (rd2Var == null || os3Var == null) {
            return;
        }
        rd2Var.getClass();
        rd2Var.b(os3Var);
    }

    public final void back(AppToolBar appToolBar) {
        appToolBar.getClass();
        appToolBar.setOnBackBtnListener(new fw0(this));
    }

    public boolean blackBottomBar() {
        return true;
    }

    public boolean blackStatusBar() {
        return true;
    }

    public final boolean checkActivityValid() {
        return UIUtils.checkActivityValid(this);
    }

    public final void checkPermission(iq9 iq9Var, int i, String... strArr) {
        strArr.getClass();
        this.mListener = iq9Var;
        if (!uhf.w(this, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            uhf.M(this, getString(i), 123, (String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        iq9 iq9Var2 = this.mListener;
        if (iq9Var2 != null) {
            iq9Var2.getClass();
            iq9Var2.e();
        }
    }

    public final void clearCompositeDisposable() throws CompositeException, RuntimeException {
        rd2 rd2Var = this.mCompositeDisposable;
        if (rd2Var != null) {
            rd2Var.getClass();
            rd2Var.dispose();
            this.mCompositeDisposable = null;
        }
    }

    public int dialogBgImageId() {
        return AvRoomDataManager.get().getCurrentRoomInfo() == null ? R.mipmap.ic_dialog_common_confim_bg : R.mipmap.ic_dialog_common_confim_bg2;
    }

    public void dismissDialog() {
        getDialogManager().b();
    }

    public Fragment getCustomNoDataFragment() {
        return null;
    }

    public final jm3 getDialogManager() {
        if (this.mDialogManager == null) {
            jm3 jm3Var = new jm3(this);
            this.mDialogManager = jm3Var;
            jm3Var.d = false;
        }
        jm3 jm3Var2 = this.mDialogManager;
        jm3Var2.getClass();
        jm3Var2.e = dialogBgImageId();
        jm3 jm3Var3 = this.mDialogManager;
        jm3Var3.getClass();
        return jm3Var3;
    }

    public View.OnClickListener getLoadListener() {
        return new gw0(this);
    }

    public final rd2 getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final jm3 getMDialogManager() {
        return this.mDialogManager;
    }

    public int getNoDataLayoutId() {
        return R.layout.fragment_no_data;
    }

    public final Fragment getTopFragment() {
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        List<Fragment> listF = supportFragmentManager.c.f();
        listF.getClass();
        for (Fragment fragment : listF) {
            if (fragment != null && fragment.isVisible()) {
                return fragment;
            }
        }
        return null;
    }

    public boolean handleBack() {
        hideIME();
        return false;
    }

    public final void hideIME(View view) {
        view.getClass();
        Object systemService = getSystemService("input_method");
        systemService.getClass();
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public void hideStatus() {
        Fragment fragmentE = getSupportFragmentManager().E(STATUS_TAG);
        if (fragmentE != null) {
            a0 supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            aVar.n(fragmentE);
            aVar.i(true, true);
        }
    }

    public final boolean isPortraitOrientation() {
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

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        Fragment topFragment = getTopFragment();
        if (topFragment != null && ((topFragment instanceof BaseFragment) || (topFragment instanceof BaseMvpFragment))) {
            topFragment.onActivityResult(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT == 26 && K0()) {
            try {
                Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
                declaredField.setAccessible(true);
                ActivityInfo activityInfo = (ActivityInfo) declaredField.get(this);
                activityInfo.getClass();
                activityInfo.screenOrientation = -1;
                declaredField.setAccessible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (isPortraitOrientation()) {
            setRequestedOrientation(1);
        }
        ac4.a(this);
        super.onCreate(bundle);
        BackNavigationKt.registerBackHandler(this, new hw0(this));
        View decorView = getWindow().getDecorView();
        hw0 hw0Var = new hw0(this);
        WeakHashMap weakHashMap = sae.a;
        jae.c(decorView, hw0Var);
        if (translucentBottomBar()) {
            getWindow().setNavigationBarColor(0);
            if (Build.VERSION.SDK_INT >= 29) {
                getWindow().setNavigationBarContrastEnforced(false);
            }
        }
        if (needSteepStateBar()) {
            n43.H(this);
        }
        this.mCompositeDisposable = new rd2();
        fo2.b(this);
        wt6.Y(getClass().getName(), "onCreate", 900);
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onDestroy() throws CompositeException, RuntimeException {
        fo2.e(this);
        clearCompositeDisposable();
        jm3 jm3Var = this.mDialogManager;
        if (jm3Var != null) {
            jm3Var.e();
        }
        this.mDialogManager = null;
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        BaseFragment topFragment = getTopFragment();
        if (topFragment == null || (topFragment instanceof BaseFragment)) {
        }
        return super.onKeyDown(i, keyEvent);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        BaseFragment topFragment = getTopFragment();
        if (topFragment != null && (topFragment instanceof BaseFragment) && topFragment.onOptionsItemSelected(menuItem)) {
            return true;
        }
        getOnBackPressedDispatcher().c();
        return true;
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public void onPause() {
        super.onPause();
        if (isDestroyed() || isFinishing()) {
            fo2.e(this);
            wt6.Y(getClass().getName(), "onDestroy", 900);
        }
    }

    @Override // defpackage.rb4
    public void onPermissionsAllGranted() {
        iq9 iq9Var = this.mListener;
        if (iq9Var != null) {
            iq9Var.getClass();
            iq9Var.e();
        }
    }

    @Override // defpackage.rb4
    public void onPermissionsDenied(int i, List<String> list) {
        list.getClass();
        uhf.k(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, list);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i, strArr, iArr);
        uhf.A(i, strArr, iArr, this);
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        nt2 zneVar;
        nt2 zneVar2;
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
        zneVar.M(blackStatusBar());
        Window window2 = getWindow();
        e3c e3cVar2 = new e3c(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            zneVar2 = new boe(window2, e3cVar2);
        } else if (i2 >= 30) {
            zneVar2 = new aoe(window2, e3cVar2);
        } else {
            zneVar2 = i2 >= 26 ? new zne(window2, e3cVar2) : new yne(window2, e3cVar2);
        }
        zneVar2.L(blackBottomBar());
    }

    public void onWindowInsetsCallBack(yg6 yg6Var) {
        yg6Var.getClass();
    }

    public final void setMCompositeDisposable(rd2 rd2Var) {
        this.mCompositeDisposable = rd2Var;
    }

    public final void setMDialogManager(jm3 jm3Var) {
        this.mDialogManager = jm3Var;
    }

    public void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26 && K0()) {
            return;
        }
        super.setRequestedOrientation(i);
    }

    public final void showAutoCloseLoading(Function1<? super in2<? super Unit>, ? extends Object> function1) {
        function1.getClass();
        getDialogManager().p();
        CoroutineScopeExtKt.launchIo$default((np2) c.a(this), (dp2) null, (Function2) new showAutoCloseLoading.1(function1, this, (in2) null), 1, (Object) null);
    }

    public final void showDialogFragment(DialogFragment dialogFragment) {
        if (!UIUtils.checkActivityValid(this) || dialogFragment == null) {
            return;
        }
        dialogFragment.show(getSupportFragmentManager(), dialogFragment.getClass().getSimpleName());
    }

    public final void showKeyboard(boolean z) {
        Object systemService = getSystemService("input_method");
        systemService.getClass();
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (z) {
            if (getCurrentFocus() == null) {
                inputMethodManager.toggleSoftInput(2, 0);
                return;
            } else {
                inputMethodManager.showSoftInput(getCurrentFocus(), 0);
                return;
            }
        }
        if (getCurrentFocus() != null) {
            View currentFocus = getCurrentFocus();
            currentFocus.getClass();
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    @Override // defpackage.c56
    public void showLoading(int i, int i2) {
        if (checkActivityValid()) {
            View viewFindViewById = findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                wt6.F(this.TAG, "xuwakao, had not set layout id ", 900, 723);
                return;
            }
            Fragment fragmentS6 = LoadingFragment.S6(i, i2);
            a0 supportFragmentManager = getSupportFragmentManager();
            a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
            aVarF.e(viewFindViewById.getId(), fragmentS6, STATUS_TAG);
            aVarF.i(true, true);
        }
    }

    public void showNetworkErr() {
        if (checkActivityValid()) {
            View viewFindViewById = findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                wt6.F(this.TAG, "xuwakao, had not set layout id ", 900, 723);
                return;
            }
            Fragment networkErrorFragment = new NetworkErrorFragment();
            networkErrorFragment.R6(getLoadListener());
            a0 supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            aVar.e(viewFindViewById.getId(), networkErrorFragment, STATUS_TAG);
            aVar.i(true, true);
        }
    }

    @Override // defpackage.c56
    public void showNoData(int i, CharSequence charSequence) {
        if (checkActivityValid()) {
            View viewFindViewById = findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                wt6.F(this.TAG, "xuwakao, had not set layout id ", 900, 723);
                return;
            }
            Fragment customNoDataFragment = getCustomNoDataFragment();
            if (customNoDataFragment != null) {
                a0 supportFragmentManager = getSupportFragmentManager();
                a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
                aVarF.e(viewFindViewById.getId(), customNoDataFragment, STATUS_TAG);
                aVarF.i(true, true);
                return;
            }
            Fragment fragmentT6 = NoDataFragment.T6(i, charSequence, false, getNoDataLayoutId());
            fragmentT6.R6(getLoadListener());
            a0 supportFragmentManager2 = getSupportFragmentManager();
            supportFragmentManager2.getClass();
            a aVar = new a(supportFragmentManager2);
            aVar.e(viewFindViewById.getId(), fragmentT6, STATUS_TAG);
            aVar.i(true, true);
        }
    }

    public final void toast(int i) {
        toast(i, 0);
    }

    public boolean translucentBottomBar() {
        return true;
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity
    public Locale updateLocale() {
        ta7 ta7Var = com.juxiao.androidx.international.utils.a.a;
        return com.juxiao.androidx.international.utils.a.b(n0f.n(this));
    }

    public final void toast(String str, int i) {
        SingleToastUtil.showToast(str, i);
    }

    public final void toast(int i, int i2) {
        SingleToastUtil.showToast(i, i2);
    }

    public final void toast(String str) {
        toast(str, 0);
    }

    public void back(View view) {
        finish();
    }

    public static /* synthetic */ void toast$default(BaseMvpActivity baseMvpActivity, String str, int i, int i2, Object obj) throws UnsupportedOperationException {
        if (obj != null) {
            l10.o("Super calls with default arguments not supported in this target, function: toast");
            return;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        baseMvpActivity.toast(str, i);
    }

    public void onReloadData() {
    }

    public final void hideIME() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            hideIME(currentFocus);
        }
    }

    public void onClick(View view) {
    }

    @Override // defpackage.rb4
    public void onPermissionsGranted(int i, List<String> list) {
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    public void showNoData(CharSequence charSequence) {
        showNoData(0, charSequence);
    }

    public void showNoData() {
        showNoData(0, "");
    }
}