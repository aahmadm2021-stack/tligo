package com.wooya.mobile.room.avroom.dialog.background;

import com.wooya.mobile.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.DataBinderMapperImpl;
import com.github.chrisbanes.photoview.PhotoView;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.dialog.background.ImagePreviewDialog;
import defpackage.ll3;
import defpackage.t96;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class ImagePreviewDialog extends BaseCustomDialogFragment {
    public boolean d = true;
    public final WeakReferenceDelegate e = new WeakReferenceDelegate();
    public ll3 f;
    public static final /* synthetic */ kx6[] h = {new MutablePropertyReference1Impl(ImagePreviewDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/background/ImagePreviewDialogDelegate;", 0)};
    public static final i08 g = new i08(23);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        ll3 ll3Var = this.f;
        if (ll3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ll3Var.a.setOnClickListener(new View.OnClickListener() { // from class: q96
            public final void onClick(View view2) {
                i08 i08Var = ImagePreviewDialog.g;
                ImagePreviewDialog imagePreviewDialog = this.a;
                boolean z = !imagePreviewDialog.d;
                imagePreviewDialog.d = z;
                ll3 ll3Var2 = imagePreviewDialog.f;
                if (ll3Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.visible(ll3Var2.d, z);
                ll3 ll3Var3 = imagePreviewDialog.f;
                if (ll3Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.visible(ll3Var3.b, imagePreviewDialog.d);
                ll3 ll3Var4 = imagePreviewDialog.f;
                if (ll3Var4 != null) {
                    CommonViewExtKt.visible(ll3Var4.c, imagePreviewDialog.d);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        ll3 ll3Var2 = this.f;
        if (ll3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ll3Var2.c.setOnClickListener(new View.OnClickListener() { // from class: r96
            public final void onClick(View view2) {
                i08 i08Var = ImagePreviewDialog.g;
                ImagePreviewDialog imagePreviewDialog = this.a;
                t96 t96Var = (t96) imagePreviewDialog.e.getValue(imagePreviewDialog, ImagePreviewDialog.h[0]);
                if (t96Var != null) {
                    t96Var.b5();
                }
                imagePreviewDialog.dismiss();
            }
        });
        ll3 ll3Var3 = this.f;
        if (ll3Var3 != null) {
            ll3Var3.b.setOnClickListener(new View.OnClickListener() { // from class: s96
                public final void onClick(View view2) {
                    i08 i08Var = ImagePreviewDialog.g;
                    ImagePreviewDialog imagePreviewDialog = this.a;
                    t96 t96Var = (t96) imagePreviewDialog.e.getValue(imagePreviewDialog, ImagePreviewDialog.h[0]);
                    if (t96Var != null) {
                        t96Var.P2();
                    }
                    imagePreviewDialog.dismiss();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int T6() {
        return -16777216;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        ll3 ll3Var = this.f;
        if (ll3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        PhotoView photoView = ll3Var.a;
        t96 t96Var = (t96) this.e.getValue(this, h[0]);
        a.r(photoView, t96Var != null ? t96Var.G0() : null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = ll3.e;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ll3 ll3Var = (ll3) hbe.inflateInternal(layoutInflater, R.layout.dialog_layout_image_preview, viewGroup, false, (Object) null);
        ll3Var.getClass();
        this.f = ll3Var;
        View root = ll3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_image_preview;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -1);
    }
}