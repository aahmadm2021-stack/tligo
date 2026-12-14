package com.wooya.mobile.ui.login.dialog;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import android.view.Window;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.ui.login.activity.FacebookBindListActivity;
import com.wooya.mobile.ui.login.activity.LoginActivity;
import com.wooya.mobile.ui.login.activity.VerificationLoginAuthActivity;
import com.wooya.mobile.ui.login.dialog.FacebookLoginErrorDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: VerificationLoginAuthActivity
 */

public final class FacebookLoginErrorDialog extends BaseCustomDialogFragment {
    public final WeakReferenceDelegate d = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] f = {new MutablePropertyReference1Impl(FacebookLoginErrorDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/ui/login/dialog/FacebookLoginErrorDialogDelegate;", 0)};
    public static final ina e = new ina(21);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        DrawableTextView drawableTextViewFindViewById = view.findViewById(R.id.registered_phone_text_view);
        if (drawableTextViewFindViewById != null) {
            drawableTextViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: aq4
                public final void onClick(View view2) {
                    ina inaVar = FacebookLoginErrorDialog.e;
                    FacebookLoginErrorDialog facebookLoginErrorDialog = this.a;
                    LoginActivity loginActivity = (dq4) facebookLoginErrorDialog.d.getValue(facebookLoginErrorDialog, FacebookLoginErrorDialog.f[0]);
                    if (loginActivity != null) {
                        LoginActivity loginActivity2 = loginActivity;
                        loginActivity2.startActivity(new Intent(loginActivity2, FacebookBindListActivity.class));
                    }
                    facebookLoginErrorDialog.dismiss();
                }
            });
        }
        DrawableTextView drawableTextViewFindViewById2 = view.findViewById(R.id.google_register_text_view);
        if (drawableTextViewFindViewById2 != null) {
            drawableTextViewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: bq4
                public final void onClick(View view2) {
                    ina inaVar = FacebookLoginErrorDialog.e;
                    FacebookLoginErrorDialog facebookLoginErrorDialog = this.a;
                    LoginActivity loginActivity = (dq4) facebookLoginErrorDialog.d.getValue(facebookLoginErrorDialog, FacebookLoginErrorDialog.f[0]);
                    if (loginActivity != null) {
                        LoginActivity loginActivity2 = loginActivity;
                        cf cfVar = loginActivity2.h;
                        if (cfVar == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        loginActivity2.X0(cfVar.d);
                    }
                    facebookLoginErrorDialog.dismiss();
                }
            });
        }
        DrawableTextView drawableTextViewFindViewById3 = view.findViewById(R.id.phone_register_text_view);
        if (drawableTextViewFindViewById3 != null) {
            drawableTextViewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: cq4
                public final void onClick(View view2) {
                    ina inaVar = FacebookLoginErrorDialog.e;
                    FacebookLoginErrorDialog facebookLoginErrorDialog = this.a;
                    LoginActivity loginActivity = (dq4) facebookLoginErrorDialog.d.getValue(facebookLoginErrorDialog, FacebookLoginErrorDialog.f[0]);
                    if (loginActivity != null) {
                        LoginActivity loginActivity2 = loginActivity;
                        loginActivity2.startActivity(new Intent(loginActivity2, VerificationLoginAuthActivity.class));
                    }
                    facebookLoginErrorDialog.dismiss();
                }
            });
        }
    }

    public final void V6(dq4 dq4Var) {
        this.d.setValue(this, f[0], dq4Var);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_facebook_login_error;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -2);
    }
}