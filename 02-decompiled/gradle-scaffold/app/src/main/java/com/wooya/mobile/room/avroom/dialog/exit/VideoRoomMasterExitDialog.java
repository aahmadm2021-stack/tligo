package com.wooya.mobile.room.avroom.dialog.exit;

import com.wooya.mobile.R;

import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog;
import defpackage.j6e;
import defpackage.to3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective
 */

public final class VideoRoomMasterExitDialog extends BaseCustomDialogFragment {
    public final WeakReferenceDelegate d = new WeakReferenceDelegate();
    public to3 e;
    public static final /* synthetic */ kx6[] g = {new MutablePropertyReference1Impl(VideoRoomMasterExitDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/exit/VideoRoomMasterExitDialogDelegate;", 0)};
    public static final mu9 f = new mu9(9);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - AvRoomDataManager.get().getElapsedRealtime();
        to3 to3Var = this.e;
        if (to3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        to3Var.b.setBase(SystemClock.elapsedRealtime() - jElapsedRealtime);
        to3 to3Var2 = this.e;
        if (to3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        to3Var2.b.start();
        to3 to3Var3 = this.e;
        if (to3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        to3Var3.b.setOnChronometerTickListener(new j6e());
        to3 to3Var4 = this.e;
        if (to3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        to3Var4.d.setOnClickListener(new View.OnClickListener() { // from class: k6e
            public final void onClick(View view) {
                VideoRoomMasterExitDialog videoRoomMasterExitDialog = this.a;
                m6e m6eVar = (m6e) videoRoomMasterExitDialog.d.getValue(videoRoomMasterExitDialog, VideoRoomMasterExitDialog.g[0]);
                if (m6eVar != null) {
                    m6eVar.F5();
                }
                videoRoomMasterExitDialog.dismiss();
            }
        });
        to3 to3Var5 = this.e;
        if (to3Var5 != null) {
            to3Var5.c.setOnClickListener(new View.OnClickListener() { // from class: l6e
                public final void onClick(View view) {
                    mu9 mu9Var = VideoRoomMasterExitDialog.f;
                    this.a.dismiss();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        to3 to3VarBind = to3.bind(layoutInflater.inflate(R.layout.dialog_video_room_master_exit, viewGroup, false));
        to3VarBind.getClass();
        this.e = to3VarBind;
        FrameLayout frameLayout = to3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    public final void onDestroyView() {
        to3 to3Var = this.e;
        if (to3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        to3Var.b.setOnChronometerTickListener((Chronometer.OnChronometerTickListener) null);
        to3 to3Var2 = this.e;
        if (to3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        to3Var2.b.stop();
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_video_room_master_exit;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.getAttributes().dimAmount = 0.0f;
        window.setLayout(-1, -2);
    }
}