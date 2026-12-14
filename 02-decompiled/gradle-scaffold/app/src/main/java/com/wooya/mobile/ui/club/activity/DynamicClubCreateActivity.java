package com.wooya.mobile.ui.club.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.ui.club.viewmodel.DynamicClubCreateViewModel;
import defpackage.a82;
import defpackage.s04;
import kotlin.Metadata;

@ev2(BaseMvpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 */
public final class DynamicClubCreateActivity extends BaseActivity<h66, BaseMvpPresenter<h66>> implements h66 {
    public static final /* synthetic */ int e = 0;
    public final h42 d = new h42(dka.a.b(DynamicClubCreateViewModel.class), new s04(this, 1), new s04(this, 0), new s04(this, 2));

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public final void X0(String str, String str2) {
        str.getClass();
        s1().e(str);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kb2.a(this, new androidx.compose.runtime.internal.a(137046793, true, new a82(this, 17)));
        final jm3 dialogManager = getDialogManager();
        String string = getString(R.string.family_create_tip_title);
        String string2 = getString(R.string.club_create_tip_content);
        String string3 = getString(R.string.family_create_tip_ok);
        final g92 g92Var = new g92(this, 16);
        if (!dialogManager.a()) {
            wt6.F("DialogManager", "showOkCancelDialog ActivityInvalid....", new long[]{900, 723});
            return;
        }
        dialogManager.d();
        ul ulVarCreate = dialogManager.c.create();
        dialogManager.a = ulVarCreate;
        ulVarCreate.setCancelable(false);
        dialogManager.a.setCanceledOnTouchOutside(false);
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(dialogManager.a.getWindow().getAttributes());
            layoutParams.width = -1;
            layoutParams.height = -2;
            layoutParams.dimAmount = 0.5f;
            uwa.a(dialogManager.a);
            dialogManager.a.show();
            dialogManager.a.getWindow().setAttributes(layoutParams);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        Window window = dialogManager.a.getWindow();
        window.addFlags(2);
        jm3.f(window, R.layout.layout_ok_cancel_dialog);
        AppCompatTextView appCompatTextViewFindViewById = window.findViewById(R.id.tv_title);
        appCompatTextViewFindViewById.setVisibility(StringUtils.isNotEmpty(string) ? 0 : 8);
        appCompatTextViewFindViewById.setText(string);
        window.findViewById(R.id.ivBg).setImageResource(dialogManager.e);
        window.findViewById(R.id.message).setText(string2);
        DrawableTextView drawableTextViewFindViewById = window.findViewById(R.id.btn_ok);
        drawableTextViewFindViewById.setText(string3);
        drawableTextViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: yl3
            public final void onClick(View view) {
                dialogManager.c();
                g92Var.onOk();
            }
        });
        window.findViewById(R.id.btn_cancel).setVisibility(8);
        View viewFindViewById = window.findViewById(R.id.ivClose);
        viewFindViewById.setVisibility(0);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: zl3
            public final void onClick(View view) {
                dialogManager.c();
                g92Var.onCancel();
            }
        });
    }

    public final DynamicClubCreateViewModel s1() {
        return (DynamicClubCreateViewModel) this.d.getValue();
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}