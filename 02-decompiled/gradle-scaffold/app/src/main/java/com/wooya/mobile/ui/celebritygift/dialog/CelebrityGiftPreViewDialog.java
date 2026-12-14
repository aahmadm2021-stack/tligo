package com.wooya.mobile.ui.celebritygift.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import defpackage.ibc;
import defpackage.jv1;
import defpackage.mk3;
import defpackage.mv1;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: celebritygift, CelebrityGiftPreViewDialog
 */
public final class CelebrityGiftPreViewDialog extends BaseMvpDialogFragment<h66, BaseMvpPresenter<h66>> {
    public MediaPlayer n;
    public mk3 r;
    public final ta7 i = a.b(new jv1(this, 0));
    public final ta7 j = a.b(new jv1(this, 3));
    public final ta7 k = a.b(new jv1(this, 4));
    public final ta7 l = a.b(new jv1(this, 5));
    public final ta7 m = a.b(new jv1(this, 6));
    public final ta7 o = a.b(new jv1(this, 7));
    public final ta7 p = a.b(new jv1(this, 8));
    public final ta7 q = a.b(new jv1(this, 9));

        @m43(c = "com.wooya.mobile.ui.celebritygift.dialog.CelebrityGiftPreViewDialog$onViewCreated$6", f = "CelebrityGiftPreViewDialog.kt", l = {179}, m = "invokeSuspend", v = 2)
    final class AnonymousClass6 extends SuspendLambda implements nj5 {
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        public AnonymousClass6(in2<? super AnonymousClass6> in2Var) {
            super(3, in2Var);
        }

        public final Object invoke(com.opensource.svgaplayer.coil3.a aVar, svc svcVar, in2<? super Unit> in2Var) {
            AnonymousClass6 anonymousClass6 = CelebrityGiftPreViewDialog.this.new AnonymousClass6(in2Var);
            anonymousClass6.L$0 = aVar;
            return anonymousClass6.invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x004b  */
        /* JADX WARN: Code duplicated, block: B:13:0x0053  */
        /* JADX WARN: Code duplicated, block: B:15:0x005b  */
        /* JADX WARN: Code duplicated, block: B:17:0x006c  */
        /* JADX WARN: Code duplicated, block: B:21:0x0091 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x0092 A[EDGE_INSN: B:22:0x0092->B:23:0x0093 BREAK  A[LOOP:0: B:9:0x0043->B:27:0x00a8]] */
        /* JADX WARN: Code duplicated, block: B:50:0x0072 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0092 -> B:23:0x0093). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 306
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.celebritygift.dialog.CelebrityGiftPreViewDialog.AnonymousClass6.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int S6() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return 80;
        }
        window.setLayout(-1, -1);
        return 80;
    }

    public final void U6(com.opensource.svgaplayer.coil3.a aVar, String str, String str2, String str3) {
        HashMap mapE = b.e(new Pair[]{new Pair("textSize", "16"), new Pair("textColor", str3)});
        double dO = n10.O(getContext());
        TextPaint textPaint = new TextPaint();
        int iO = n10.O(getContext());
        String str4 = (String) mapE.get("textSize");
        float f = iO;
        textPaint.setTextSize((float) (((double) ((((((str4 != null ? Float.parseFloat(str4) : 7.0f) * f) / 375.0f) * f) / n10.O(getContext())) / f)) * dO));
        String str5 = (String) mapE.get("textColor");
        if (str5 == null) {
            str5 = "#ffffffff";
        }
        textPaint.setColor(Color.parseColor(str5));
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setTypeface(Intrinsics.b((String) mapE.get("textStyle"), "bold") ? Typeface.create(Typeface.DEFAULT, 1) : Typeface.DEFAULT);
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str2 == null ? UiStateKt.toastDefault : str2, 0, str2 != null ? str2.length() : 0, textPaint, Integer.MAX_VALUE).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
        staticLayoutBuild.getClass();
        aVar.c(str, staticLayoutBuild);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        mk3 mk3VarBind = mk3.bind(layoutInflater.inflate(R.layout.dialog_celebrity_gift_preview, viewGroup, false));
        mk3VarBind.getClass();
        this.r = mk3VarBind;
        return mk3VarBind.a;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        mk3 mk3Var = this.r;
        if (mk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        a9b.e(mk3Var.c, (String) null, (SvgaLoading.SourceType) null, false, 14);
        mk3 mk3Var2 = this.r;
        if (mk3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        mk3Var2.c.setCallback((n8b) null);
        MediaPlayer mediaPlayer = this.n;
        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener((MediaPlayer.OnCompletionListener) null);
            mediaPlayer.setOnPreparedListener((MediaPlayer.OnPreparedListener) null);
            mediaPlayer.stop();
            mediaPlayer.reset();
        }
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        uhf.g(requireActivity().getOnBackPressedDispatcher(), getViewLifecycleOwner(), new t(this, 26));
        mk3 mk3Var = this.r;
        if (mk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        mk3Var.b.setOnClickListener(new View.OnClickListener() { // from class: lv1
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        mk3 mk3Var2 = this.r;
        if (mk3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        mk3Var2.c.setCallback(new mv1(this));
        int i = 2;
        int i2 = 1;
        if (((Number) this.m.getValue()).intValue() > 1) {
            mk3 mk3Var3 = this.r;
            if (mk3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            mk3Var3.c.setLoops(2);
        }
        mk3 mk3Var4 = this.r;
        if (mk3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        SVGAImageView sVGAImageView = mk3Var4.c;
        ta7 ta7Var = this.j;
        k8g.C(sVGAImageView, ((String) ta7Var.getValue()).length() > 0 ? (String) ta7Var.getValue() : (String) this.i.getValue(), (SvgaLoading.SourceType) null, 0, 0, false, new jv1(this, i2), new jv1(this, i), (ibc) null, new AnonymousClass6(null), 638);
    }
}