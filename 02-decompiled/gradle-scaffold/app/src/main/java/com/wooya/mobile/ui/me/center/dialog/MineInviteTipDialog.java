package com.wooya.mobile.ui.me.center.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.animation.core.c;
import androidx.compose.animation.l;
import androidx.compose.ui.unit.LayoutDirection;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.am9;
import defpackage.bzb;
import defpackage.d84;
import defpackage.ee3;
import defpackage.em9;
import defpackage.fp;
import defpackage.id2;
import defpackage.in2;
import defpackage.jv8;
import defpackage.kd2;
import defpackage.ky4;
import defpackage.rs7;
import defpackage.t23;
import defpackage.ta7;
import defpackage.te2;
import defpackage.u7c;
import defpackage.um5;
import defpackage.wga;
import defpackage.wv8;
import defpackage.y00;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

public final class MineInviteTipDialog extends BaseComposeDialogFragment {
    public final ta7 b = a.b(new cj8(this, 0));

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void S6(kd2 kd2Var, int i) {
        um5 um5Var;
        int i2;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(1915998560);
        int i3 = (um5Var2.f(this) ? 4 : 2) | i;
        if (um5Var2.R(i3 & 1, (i3 & 3) != 2)) {
            d84 d84Var = te2.h;
            ee3 ee3Var = (ee3) um5Var2.j(d84Var);
            um5Var2.j(te2.n);
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            Object objO = um5Var2.O();
            rs7 rs7Var = id2.a;
            if (objO == rs7Var) {
                objO = new em9(0L);
                um5Var2.k0(objO);
            }
            wv8 wv8Var = (wv8) objO;
            Unit unit = Unit.a;
            boolean z = (i3 & 14) == 4;
            Object objO2 = um5Var2.O();
            if (z || objO2 == rs7Var) {
                objO2 = new GetComposeContent.1.1(wv8Var, this, (in2) null);
                um5Var2.k0(objO2);
            }
            y00.e(um5Var2, unit, (Function2) objO2);
            Ref.FloatRef floatRef = new Ref.FloatRef();
            um5Var2.a0(-1266334209);
            d84 d84Var2 = fp.b;
            floatRef.element = gs7.a((ee3) um5Var2.j(d84Var), (((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 84) / 375.0f, ee3Var, um5Var2, false);
            Object objO3 = um5Var2.O();
            if (objO3 == rs7Var) {
                objO3 = new am9(0.0f);
                um5Var2.k0(objO3);
            }
            jv8 jv8Var = (jv8) objO3;
            Object objO4 = um5Var2.O();
            Object obj = objO4;
            if (objO4 == rs7Var) {
                rw8 rw8Var = new rw8(Boolean.FALSE);
                rw8Var.a(Boolean.TRUE);
                um5Var2.k0(rw8Var);
                obj = rw8Var;
            }
            rw8 rw8Var2 = (rw8) obj;
            u7c u7cVarA = c.a(jv8Var.getValue().floatValue(), (ky4) null, (String) null, um5Var2, 0, 30);
            um5Var2.a0(-1266323391);
            if (((Boolean) this.b.getValue()).booleanValue()) {
                um5Var2.a0(888333654);
                i2 = ((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 243;
            } else {
                um5Var2.a0(888334294);
                i2 = ((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * RoomEvent.ROOM_MULTI_AUDIO_HONOR_CHANGED;
            }
            float fA = gs7.a((ee3) um5Var2.j(d84Var), i2 / 375.0f, ee3Var, um5Var2, false);
            um5Var2.p(false);
            um5Var2.a0(-1266319489);
            float fA2 = gs7.a((ee3) um5Var2.j(d84Var), (((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f, ee3Var, um5Var2, false);
            um5Var2.a0(-1266317922);
            um5 um5Var3 = um5Var2;
            androidx.compose.animation.a.g(rw8Var2, bzb.c, l.g((ky4) null, 3), l.h((rid) null, 3), (String) null, t23.A(-1180176504, new dj8(rw8Var2, jv8Var, ee3Var, fA, floatRef, (((long) Float.floatToRawIntBits(fA2)) << 32) | (((long) Float.floatToRawIntBits(gs7.a((ee3) um5Var2.j(d84Var), (((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 6) / 375.0f, ee3Var, um5Var2, false))) & 4294967295L), u7cVarA, this, wv8Var), um5Var3), um5Var3, 200112, 16);
            um5Var = um5Var3;
        } else {
            um5 um5Var4 = um5Var2;
            um5Var4.U();
            um5Var = um5Var4;
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(this, i, 4);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void V6(Window window) {
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setDimAmount(0.0f);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        WindowManager.LayoutParams attributes;
        view.getClass();
        super.onViewCreated(view, bundle);
        if (Build.VERSION.SDK_INT < 30 || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.setFitInsetsTypes(0);
    }
}