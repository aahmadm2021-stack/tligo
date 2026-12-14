package com.wooya.mobile.room.activity;

import com.wooya.mobile.R;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.debug.DebugUtils;
import com.tongdaxing.xchat_core.faceunity.repo.FaceBeautySource;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import defpackage.aoe;
import defpackage.boe;
import defpackage.e3c;
import defpackage.fo2;
import defpackage.h66;
import defpackage.nq;
import defpackage.nt2;
import defpackage.sae;
import defpackage.ta7;
import defpackage.ux2;
import defpackage.yg6;
import io.reactivex.exceptions.CompositeException;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.a;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 */

public class BaseRoomFrameActivity<V extends h66, P extends BaseMvpPresenter<V>> extends BaseMvpActivity<V, P> implements ux2 {
    public static final /* synthetic */ int k = 0;
    public boolean c;
    public ey0 d;
    public boolean e;
    public boolean f;
    public Integer g;
    public final px0 h = new px0(this, 1);
    public final ta7 i = a.b(new ha(this, 21));
    public final dy0 j = new dy0(this, 0);

    public final void L0(boolean z) {
        b1(null);
        AppViewModel.Companion.get().getScreenRecordingState().i(Boolean.valueOf(z));
        if (z && this.e) {
            SingleToastUtil.showToast(R.string.room_screen_recording_protected_tip);
        }
    }

    public final void R0(boolean z) {
        Integer numB;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ey0 ey0Var = this.d;
        if (z) {
            if (ey0Var != null) {
                return;
            }
            Drawable background = decorView.getBackground();
            Rect rect = new Rect(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
            int i = Build.VERSION.SDK_INT;
            this.d = new ey0(background, rect, i >= 28 ? Integer.valueOf(qvd.c(getWindow().getAttributes())) : null);
            nq.s(getWindow(), false);
            if (i >= 28) {
                Window window = getWindow();
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = i >= 30 ? 3 : 1;
                window.setAttributes(attributes);
            }
            getWindow().setBackgroundDrawable(new ColorDrawable(-16777216));
            decorView.setPadding(0, 0, 0, 0);
        } else {
            if (ey0Var == null) {
                return;
            }
            this.d = null;
            if (Build.VERSION.SDK_INT >= 28 && (numB = ey0Var.b()) != null) {
                int iIntValue = numB.intValue();
                Window window2 = getWindow();
                WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
                attributes2.layoutInDisplayCutoutMode = iIntValue;
                window2.setAttributes(attributes2);
            }
            getWindow().setBackgroundDrawable(ey0Var.a());
            Rect rectC = ey0Var.c();
            decorView.setPadding(rectC.left, rectC.top, rectC.right, rectC.bottom);
        }
        WeakHashMap weakHashMap = sae.a;
        decorView.requestApplyInsets();
    }

    public final void X0(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        if (z) {
            if ((getWindow().getAttributes().flags & 8192) == 0) {
                getWindow().addFlags(8192);
                this.f = true;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                AudioManager audioManager = (AudioManager) getSystemService(AudioManager.class);
                if (this.g == null) {
                    this.g = Integer.valueOf(audioManager.getAllowedCapturePolicy());
                }
                audioManager.setAllowedCapturePolicy(3);
                return;
            }
            return;
        }
        if (this.f) {
            getWindow().clearFlags(8192);
            this.f = false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Integer num = this.g;
            if (num != null) {
                ((AudioManager) getSystemService(AudioManager.class)).setAllowedCapturePolicy(num.intValue());
            }
            this.g = null;
        }
    }

    public final void b1(RoomInfo roomInfo) {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (roomInfo == null || currentRoomInfo == null || currentRoomInfo.getRoomId() == roomInfo.getRoomId()) {
            if (roomInfo == null) {
                roomInfo = currentRoomInfo;
            }
            if (roomInfo == null) {
                X0(false);
            } else {
                UserInfo cacheLoginUserInfo = ((IUserCore) fo2.c(IUserCore.class)).getCacheLoginUserInfo();
                X0(n5b.J(roomInfo.isScreenRecordingEnabled(), AvRoomDataManager.get().isRoomOwner(), AvRoomDataManager.get().isRoomAdmin(), cacheLoginUserInfo != null && cacheLoginUserInfo.isOuterTube(), cacheLoginUserInfo != null && cacheLoginUserInfo.isSuperRoomManger(), cacheLoginUserInfo != null && cacheLoginUserInfo.isOfficialUser()));
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean needMarginBottomBar() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle bundle) {
        nt2 zneVar;
        super.onCreate(bundle);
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
        zneVar.L(false);
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        debugUtils.logTime(debugUtils.getTAG_ENTER_ROOM(), "activity create");
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onDestroy() throws CompositeException, RuntimeException {
        X0(false);
        super.onDestroy();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public void onPause() {
        super.onPause();
        if (isDestroyed() || isFinishing()) {
            this.c = false;
            FaceBeautySource.releaseFaceUnity();
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onStart() {
        super.onStart();
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            registerScreenCaptureCallback(getMainExecutor(), (b) this.i.getValue());
        }
        addOnPictureInPictureModeChangedListener(this.h);
        if (i >= 35) {
            WindowManager windowManager = getWindowManager();
            Executor mainExecutor = getMainExecutor();
            dy0 dy0Var = this.j;
            dy0Var.accept(Integer.valueOf(windowManager.addScreenRecordingCallback(mainExecutor, dy0Var)));
        }
        b1(null);
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        super.onStop();
        removeOnPictureInPictureModeChangedListener(this.h);
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            unregisterScreenCaptureCallback((b) this.i.getValue());
        }
        if (i >= 35) {
            getWindowManager().removeScreenRecordingCallback(this.j);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final void onWindowInsetsCallBack(yg6 yg6Var) {
        yg6Var.getClass();
        super.onWindowInsetsCallBack(yg6Var);
        if (this.d != null) {
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}