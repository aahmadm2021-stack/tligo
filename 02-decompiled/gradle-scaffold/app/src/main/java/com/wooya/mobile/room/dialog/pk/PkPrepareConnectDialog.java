package com.wooya.mobile.room.dialog.pk;

import com.wooya.mobile.R;

import android.content.DialogInterface;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomMasterDetailsFragment;
import com.wooya.mobile.ui.widget.view.CircleImageView;
import defpackage.bw7;
import defpackage.fh5;
import defpackage.ls8;
import defpackage.vt9;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class PkPrepareConnectDialog extends BaseCustomDialogFragment {
    public AppCompatTextView d;
    public CircleImageView e;
    public DrawableTextView f;
    public boolean i;
    public static final /* synthetic */ kx6[] m = {new MutablePropertyReference1Impl(PkPrepareConnectDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/dialog/pk/PkConnectWaitViewDelegate;", 0)};
    public static final tyd l = new tyd(29);
    public final WeakReferenceDelegate g = new WeakReferenceDelegate();
    public int h = -1;
    public final ta7 j = a.b(new bw7(this, 29));
    public l70 k = new l70(this, Looper.getMainLooper(), 4);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        this.d = view.findViewById(R.id.tv_countdown);
        this.f = view.findViewById(R.id.dt_cancel);
        this.e = view.findViewById(R.id.iv_avatar_inviter);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        DrawableTextView drawableTextView = this.f;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new ls8(this, 3));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        UserInfo cacheLoginUserInfo;
        IUserCore iUserCoreC = fo2.c(IUserCore.class);
        if (iUserCoreC == null || (cacheLoginUserInfo = iUserCoreC.getCacheLoginUserInfo()) == null) {
            dismiss();
            return;
        }
        com.tongdaxing.erban.libcommon.glide.a.g(this.e, cacheLoginUserInfo.avatar, false, 0, 6);
        this.h = ((Number) this.j.getValue()).intValue();
        this.i = true;
        l70 l70Var = this.k;
        if (l70Var != null) {
            l70Var.sendEmptyMessageDelayed(0, 1000L);
        }
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            appCompatTextView.setText(StringUtils.INSTANCE.toRichText(R.string.pk_connect_countdown, y42.d(new String[]{String.valueOf(this.h)}), y42.d(new Integer[]{-46478})));
        }
    }

    public final void onDestroyView() {
        l70 l70Var = this.k;
        if (l70Var != null) {
            l70Var.removeCallbacksAndMessages((Object) null);
        }
        this.k = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        int i;
        dialogInterface.getClass();
        kx6[] kx6VarArr = m;
        kx6 kx6Var = kx6VarArr[0];
        WeakReferenceDelegate weakReferenceDelegate = this.g;
        vt9 vt9Var = (vt9) weakReferenceDelegate.getValue(this, kx6Var);
        if (vt9Var == null || !this.i || (i = this.h) <= 0) {
            return;
        }
        y9e y9eVar = ((VideoRoomMasterDetailsFragment) vt9Var).i;
        y9eVar.getClass();
        ((fh5) y9eVar).A.setupPkConnectWaitView(i);
        weakReferenceDelegate.setValue(this, kx6VarArr[0], (Object) null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_pk_prepare_connect;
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
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
        window.setLayout(-1, -2);
    }
}