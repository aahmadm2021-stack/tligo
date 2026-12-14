package com.wooya.mobile.ui.me.shopping.dialog;

import com.wooya.mobile.R;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.c;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.tongdaxing.xchat_core.barrage.BarrageInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.StringExtKt;
import com.tongdaxing.xchat_core.ninepatch.NinePatchBitmapLoader;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.dress.DressTabBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.widget.micro.SvgaMicroWaveView;
import com.wooya.mobile.ui.me.shopping.dialog.StoreProductDetailDialog;
import com.wooya.mobile.ui.widget.view.AutoPrintAnimTextView;
import defpackage.go3;
import defpackage.ibc;
import defpackage.jbc;
import defpackage.kbc;
import defpackage.mod;
import defpackage.sv0;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class StoreProductDetailDialog extends BaseCustomDialogFragment {
    public os3 d;
    public mod e;
    public go3 f;
    public ValueAnimator g;
    public ValueAnimator h;

    public final void V6() {
        go3 go3Var = this.f;
        if (go3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        go3Var.f.setOnTouchListener(new sv0(this, 7));
        go3 go3Var2 = this.f;
        if (go3Var2 != null) {
            go3Var2.f.setOnImageEventListener(new kbc(this));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.e = (mod) lff.r(bundle, "data", mod.class);
    }

    /* JADX WARN: Type inference failed for: r5v24, types: [ibc] */
    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        String string;
        go3 go3Var = this.f;
        if (go3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        go3Var.o.setLoop(9999);
        go3 go3Var2 = this.f;
        if (go3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        go3Var2.g.setOnClickListener(new View.OnClickListener() { // from class: fbc
            public final void onClick(View view) {
                this.a.dismiss();
            }
        });
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        String str = cacheLoginUserInfo != null ? cacheLoginUserInfo.avatar : null;
        UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo2 == null || (string = cacheLoginUserInfo2.nick) == null) {
            string = getString(R.string.app_name);
            string.getClass();
        }
        UserInfo cacheLoginUserInfo3 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        long j = cacheLoginUserInfo3 != null ? cacheLoginUserInfo3.erbanNo : 0L;
        mod modVar = this.e;
        if (modVar != null) {
            int storeType = modVar.getStoreType();
            DressTabBean.Companion companion = DressTabBean.Companion;
            if (storeType == companion.getTAB_USER_FLOAT()) {
                go3 go3Var3 = this.f;
                if (go3Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                AppGlobalVariableKt.loadResourceByOnlineId(go3Var3.e, R.string.ic_store_dialog_bg2);
            } else if (storeType == companion.getTAB_TYPE_ROOM_BG() || storeType == companion.getTAB_USER_CENTER_BG() || storeType == companion.getTAB_GUILD()) {
                go3 go3Var4 = this.f;
                if (go3Var4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                go3Var4.e.setImageResource(R.mipmap.ic_store_dialog_bg3);
            } else {
                go3 go3Var5 = this.f;
                if (go3Var5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                go3Var5.e.setImageResource(R.mipmap.ic_store_dialog_bg);
            }
            int storeType2 = modVar.getStoreType();
            int tab_type_car = companion.getTAB_TYPE_CAR();
            final int i = 1;
            String str2 = UiStateKt.toastDefault;
            final int i2 = 0;
            if (storeType2 == tab_type_car) {
                go3 go3Var6 = this.f;
                if (go3Var6 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                SVGAImageView sVGAImageView = go3Var6.k;
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                sVGAImageView.setScaleType(scaleType);
                go3 go3Var7 = this.f;
                if (go3Var7 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                go3Var7.c.setScaleType(scaleType);
                if (TextUtils.isEmpty(modVar.getSvgaUrl())) {
                    go3 go3Var8 = this.f;
                    if (go3Var8 != null) {
                        com.tongdaxing.erban.libcommon.glide.a.q(go3Var8.c, modVar.getImageUrl());
                        return;
                    } else {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                }
                int effectType = modVar.getEffectType();
                mod.Companion.getClass();
                if (effectType == mod.EFFECT_TYPE_SVGA) {
                    wt6.F("StoreProductDetailDialog", z8.l("EFFECT_TYPE_SVGA ", StringExtKt.toDecrypt(modVar.getSvgaUrl())), new long[]{720});
                    go3 go3Var9 = this.f;
                    if (go3Var9 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    SVGAImageView sVGAImageView2 = go3Var9.k;
                    sVGAImageView2.getClass();
                    k8g.C(sVGAImageView2, StringExtKt.toDecrypt(modVar.getSvgaUrl()), (SvgaLoading.SourceType) null, 0, 0, false, new Function0(this) { // from class: hbc
                        public final /* synthetic */ StoreProductDetailDialog b;

                        {
                            this.b = this;
                        }

                        public final Object invoke() {
                            int i3 = i2;
                            StoreProductDetailDialog storeProductDetailDialog = this.b;
                            switch (i3) {
                                case 0:
                                    go3 go3Var10 = storeProductDetailDialog.f;
                                    if (go3Var10 != null) {
                                        CommonViewExtKt.setGone(go3Var10.m);
                                        return Unit.a;
                                    }
                                    Intrinsics.h("_binding");
                                    throw null;
                                default:
                                    go3 go3Var11 = storeProductDetailDialog.f;
                                    if (go3Var11 != null) {
                                        CommonViewExtKt.setGone(go3Var11.m);
                                        return Unit.a;
                                    }
                                    Intrinsics.h("_binding");
                                    throw null;
                            }
                        }
                    }, new Function0(this) { // from class: hbc
                        public final /* synthetic */ StoreProductDetailDialog b;

                        {
                            this.b = this;
                        }

                        public final Object invoke() {
                            int i3 = i;
                            StoreProductDetailDialog storeProductDetailDialog = this.b;
                            switch (i3) {
                                case 0:
                                    go3 go3Var10 = storeProductDetailDialog.f;
                                    if (go3Var10 != null) {
                                        CommonViewExtKt.setGone(go3Var10.m);
                                        return Unit.a;
                                    }
                                    Intrinsics.h("_binding");
                                    throw null;
                                default:
                                    go3 go3Var11 = storeProductDetailDialog.f;
                                    if (go3Var11 != null) {
                                        CommonViewExtKt.setGone(go3Var11.m);
                                        return Unit.a;
                                    }
                                    Intrinsics.h("_binding");
                                    throw null;
                            }
                        }
                    }, (ibc) new Function1(this) { // from class: ibc
                        public final /* synthetic */ StoreProductDetailDialog b;

                        {
                            this.b = this;
                        }

                        public final Object invoke(Object obj) {
                            int i3 = i2;
                            final StoreProductDetailDialog storeProductDetailDialog = this.b;
                            switch (i3) {
                                case 0:
                                    float fFloatValue = ((Float) obj).floatValue();
                                    go3 go3Var10 = storeProductDetailDialog.f;
                                    if (go3Var10 == null) {
                                        Intrinsics.h("_binding");
                                        throw null;
                                    }
                                    CommonViewExtKt.setVisible(go3Var10.m);
                                    go3 go3Var11 = storeProductDetailDialog.f;
                                    if (go3Var11 == null) {
                                        Intrinsics.h("_binding");
                                        throw null;
                                    }
                                    go3Var11.m.setText(((int) (fFloatValue * 100.0f)) + "%");
                                    return Unit.a;
                                case 1:
                                    final File file = (File) obj;
                                    file.getClass();
                                    if (!storeProductDetailDialog.isAdded()) {
                                        return Unit.a;
                                    }
                                    final int i4 = 1;
                                    ThreadUtil.runOnUiThread(new Runnable() { // from class: gbc
                                        public final void run() {
                                            int i5 = i4;
                                            File file2 = file;
                                            StoreProductDetailDialog storeProductDetailDialog2 = storeProductDetailDialog;
                                            switch (i5) {
                                                case 0:
                                                    go3 go3Var12 = storeProductDetailDialog2.f;
                                                    if (go3Var12 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var12.f.setImage(ImageSource.uri(file2.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                                default:
                                                    go3 go3Var13 = storeProductDetailDialog2.f;
                                                    if (go3Var13 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var13.f.setImage(ImageSource.uri(file2.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                            }
                                        }
                                    });
                                    return Unit.a;
                                default:
                                    final File file2 = (File) obj;
                                    file2.getClass();
                                    if (!storeProductDetailDialog.isAdded()) {
                                        return Unit.a;
                                    }
                                    final int i5 = 0;
                                    ThreadUtil.runOnUiThread(new Runnable() { // from class: gbc
                                        public final void run() {
                                            int i6 = i5;
                                            File file3 = file2;
                                            StoreProductDetailDialog storeProductDetailDialog2 = storeProductDetailDialog;
                                            switch (i6) {
                                                case 0:
                                                    go3 go3Var12 = storeProductDetailDialog2.f;
                                                    if (go3Var12 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var12.f.setImage(ImageSource.uri(file3.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                                default:
                                                    go3 go3Var13 = storeProductDetailDialog2.f;
                                                    if (go3Var13 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var13.f.setImage(ImageSource.uri(file3.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                            }
                                        }
                                    });
                                    return Unit.a;
                            }
                        }
                    }, new StoreProductDetailDialog$initiate$2$4(str, null), 126);
                    return;
                }
                if (effectType == mod.EFFECT_TYPE_VAP) {
                    com.tongdaxing.download.core.a aVar = com.tongdaxing.download.core.a.a;
                    ih7 ih7VarA = c.a(this);
                    String decrypt = StringExtKt.toDecrypt(modVar.getSvgaUrl());
                    if (decrypt != null) {
                        str2 = decrypt;
                    }
                    com.tongdaxing.download.core.a.c(ih7VarA, 1, str2, BaseApplication.INSTANCE.getGiftDownloadPath(), new a(this, i2));
                    return;
                }
                return;
            }
            if (storeType2 == companion.getTAB_USER_BG()) {
                go3 go3Var10 = this.f;
                if (go3Var10 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                go3Var10.f.setMinimumScaleType(4);
                go3 go3Var11 = this.f;
                if (go3Var11 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                go3Var11.f.setZoomEnabled(false);
                String imageUrl = modVar.getImageUrl();
                if (imageUrl != null) {
                    Context contextRequireContext = requireContext();
                    contextRequireContext.getClass();
                    zg7 lifecycle = getLifecycle();
                    lifecycle.getClass();
                    com.tongdaxing.erban.libcommon.glide.a.b(contextRequireContext, lifecycle, imageUrl, new Function1(this) { // from class: ibc
                        public final /* synthetic */ StoreProductDetailDialog b;

                        {
                            this.b = this;
                        }

                        public final Object invoke(Object obj) {
                            int i3 = i;
                            final StoreProductDetailDialog storeProductDetailDialog = this.b;
                            switch (i3) {
                                case 0:
                                    float fFloatValue = ((Float) obj).floatValue();
                                    go3 go3Var12 = storeProductDetailDialog.f;
                                    if (go3Var12 == null) {
                                        Intrinsics.h("_binding");
                                        throw null;
                                    }
                                    CommonViewExtKt.setVisible(go3Var12.m);
                                    go3 go3Var13 = storeProductDetailDialog.f;
                                    if (go3Var13 == null) {
                                        Intrinsics.h("_binding");
                                        throw null;
                                    }
                                    go3Var13.m.setText(((int) (fFloatValue * 100.0f)) + "%");
                                    return Unit.a;
                                case 1:
                                    final File file = (File) obj;
                                    file.getClass();
                                    if (!storeProductDetailDialog.isAdded()) {
                                        return Unit.a;
                                    }
                                    final int i4 = 1;
                                    ThreadUtil.runOnUiThread(new Runnable() { // from class: gbc
                                        public final void run() {
                                            int i6 = i4;
                                            File file3 = file;
                                            StoreProductDetailDialog storeProductDetailDialog2 = storeProductDetailDialog;
                                            switch (i6) {
                                                case 0:
                                                    go3 go3Var14 = storeProductDetailDialog2.f;
                                                    if (go3Var14 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var14.f.setImage(ImageSource.uri(file3.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                                default:
                                                    go3 go3Var15 = storeProductDetailDialog2.f;
                                                    if (go3Var15 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var15.f.setImage(ImageSource.uri(file3.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                            }
                                        }
                                    });
                                    return Unit.a;
                                default:
                                    final File file2 = (File) obj;
                                    file2.getClass();
                                    if (!storeProductDetailDialog.isAdded()) {
                                        return Unit.a;
                                    }
                                    final int i5 = 0;
                                    ThreadUtil.runOnUiThread(new Runnable() { // from class: gbc
                                        public final void run() {
                                            int i6 = i5;
                                            File file3 = file2;
                                            StoreProductDetailDialog storeProductDetailDialog2 = storeProductDetailDialog;
                                            switch (i6) {
                                                case 0:
                                                    go3 go3Var14 = storeProductDetailDialog2.f;
                                                    if (go3Var14 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var14.f.setImage(ImageSource.uri(file3.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                                default:
                                                    go3 go3Var15 = storeProductDetailDialog2.f;
                                                    if (go3Var15 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var15.f.setImage(ImageSource.uri(file3.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                            }
                                        }
                                    });
                                    return Unit.a;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            final int i3 = 2;
            if (storeType2 == companion.getTAB_TYPE_ROOM_BG()) {
                if (!TextUtils.isEmpty(modVar.getSvgaUrl())) {
                    com.tongdaxing.download.core.a aVar2 = com.tongdaxing.download.core.a.a;
                    ih7 ih7VarA2 = c.a(this);
                    String decrypt2 = StringExtKt.toDecrypt(modVar.getSvgaUrl());
                    if (decrypt2 != null) {
                        str2 = decrypt2;
                    }
                    com.tongdaxing.download.core.a.c(ih7VarA2, 1, str2, BaseApplication.INSTANCE.getGiftDownloadPath(), new a(this, i));
                    return;
                }
                go3 go3Var12 = this.f;
                if (go3Var12 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                go3Var12.f.setMinimumScaleType(4);
                go3 go3Var13 = this.f;
                if (go3Var13 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                go3Var13.f.setZoomEnabled(false);
                String imageUrl2 = modVar.getImageUrl();
                if (imageUrl2 != null) {
                    Context contextRequireContext2 = requireContext();
                    contextRequireContext2.getClass();
                    zg7 lifecycle2 = getLifecycle();
                    lifecycle2.getClass();
                    com.tongdaxing.erban.libcommon.glide.a.b(contextRequireContext2, lifecycle2, imageUrl2, new Function1(this) { // from class: ibc
                        public final /* synthetic */ StoreProductDetailDialog b;

                        {
                            this.b = this;
                        }

                        public final Object invoke(Object obj) {
                            int i4 = i3;
                            final StoreProductDetailDialog storeProductDetailDialog = this.b;
                            switch (i4) {
                                case 0:
                                    float fFloatValue = ((Float) obj).floatValue();
                                    go3 go3Var14 = storeProductDetailDialog.f;
                                    if (go3Var14 == null) {
                                        Intrinsics.h("_binding");
                                        throw null;
                                    }
                                    CommonViewExtKt.setVisible(go3Var14.m);
                                    go3 go3Var15 = storeProductDetailDialog.f;
                                    if (go3Var15 == null) {
                                        Intrinsics.h("_binding");
                                        throw null;
                                    }
                                    go3Var15.m.setText(((int) (fFloatValue * 100.0f)) + "%");
                                    return Unit.a;
                                case 1:
                                    final File file = (File) obj;
                                    file.getClass();
                                    if (!storeProductDetailDialog.isAdded()) {
                                        return Unit.a;
                                    }
                                    final int i5 = 1;
                                    ThreadUtil.runOnUiThread(new Runnable() { // from class: gbc
                                        public final void run() {
                                            int i6 = i5;
                                            File file3 = file;
                                            StoreProductDetailDialog storeProductDetailDialog2 = storeProductDetailDialog;
                                            switch (i6) {
                                                case 0:
                                                    go3 go3Var16 = storeProductDetailDialog2.f;
                                                    if (go3Var16 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var16.f.setImage(ImageSource.uri(file3.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                                default:
                                                    go3 go3Var17 = storeProductDetailDialog2.f;
                                                    if (go3Var17 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var17.f.setImage(ImageSource.uri(file3.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                            }
                                        }
                                    });
                                    return Unit.a;
                                default:
                                    final File file2 = (File) obj;
                                    file2.getClass();
                                    if (!storeProductDetailDialog.isAdded()) {
                                        return Unit.a;
                                    }
                                    final int i6 = 0;
                                    ThreadUtil.runOnUiThread(new Runnable() { // from class: gbc
                                        public final void run() {
                                            int i7 = i6;
                                            File file3 = file2;
                                            StoreProductDetailDialog storeProductDetailDialog2 = storeProductDetailDialog;
                                            switch (i7) {
                                                case 0:
                                                    go3 go3Var16 = storeProductDetailDialog2.f;
                                                    if (go3Var16 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var16.f.setImage(ImageSource.uri(file3.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                                default:
                                                    go3 go3Var17 = storeProductDetailDialog2.f;
                                                    if (go3Var17 == null) {
                                                        Intrinsics.h("_binding");
                                                        throw null;
                                                    }
                                                    go3Var17.f.setImage(ImageSource.uri(file3.getPath()));
                                                    storeProductDetailDialog2.V6();
                                                    return;
                                            }
                                        }
                                    });
                                    return Unit.a;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            if (storeType2 == companion.getTAB_TYPE_HEADWEAR()) {
                go3 go3Var14 = this.f;
                if (go3Var14 != null) {
                    go3Var14.n.I(str, modVar.getImageUrl(), modVar.getSvgaUrl(), null);
                    return;
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
            if (storeType2 == companion.getTAB_USER_FLOAT() || storeType2 == companion.getTAB_ROOM_FLOAT()) {
                String imageUrl3 = modVar.getImageUrl();
                if (imageUrl3 != null) {
                    go3 go3Var15 = this.f;
                    if (go3Var15 != null) {
                        go3Var15.h.b(imageUrl3);
                        return;
                    } else {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                }
                return;
            }
            if (storeType2 == companion.getTAB_ROOM_ENTER()) {
                go3 go3Var16 = this.f;
                if (go3Var16 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(go3Var16.b);
                go3 go3Var17 = this.f;
                if (go3Var17 != null) {
                    go3Var17.b.h(string, modVar.getImageUrl());
                    return;
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
            if (storeType2 == companion.getTAB_ROOM_MSG()) {
                NinePatchBitmapLoader companion2 = NinePatchBitmapLoader.Companion.getInstance();
                go3 go3Var18 = this.f;
                if (go3Var18 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                companion2.doLoadNinePatch(go3Var18.l, modVar.getImageUrl(), R.drawable.bg_live_msg_default);
                go3 go3Var19 = this.f;
                if (go3Var19 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                go3Var19.l.setMDelay(100L);
                go3 go3Var20 = this.f;
                if (go3Var20 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                AutoPrintAnimTextView autoPrintAnimTextView = go3Var20.l;
                String string2 = getResources().getString(R.string.shop_msg_show);
                string2.getClass();
                autoPrintAnimTextView.d(string2, false);
                return;
            }
            if (storeType2 == companion.getTAB_ROOM_MIC()) {
                go3 go3Var21 = this.f;
                if (go3Var21 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.g(go3Var21.d, str, false, 0, 6);
                go3 go3Var22 = this.f;
                if (go3Var22 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(go3Var22.i);
                go3 go3Var23 = this.f;
                if (go3Var23 != null) {
                    com.tongdaxing.erban.libcommon.glide.a.q(go3Var23.i, modVar.getImageUrl());
                    return;
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
            if (storeType2 == companion.getTAB_ID()) {
                go3 go3Var24 = this.f;
                if (go3Var24 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(go3Var24.p);
                go3 go3Var25 = this.f;
                if (go3Var25 != null) {
                    go3Var25.p.I(j, R.dimen.dp_12, 0, modVar.getImageUrl());
                    return;
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
            if (storeType2 != companion.getTAB_ROOM_MIC_WAVE()) {
                if (storeType2 == companion.getTAB_ROOM_BULLET()) {
                    go3 go3Var26 = this.f;
                    if (go3Var26 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(go3Var26.a);
                    BarrageInfo barrageInfo = new BarrageInfo();
                    barrageInfo.setMessage(getString(R.string.app_name), modVar.getImageUrl());
                    barrageInfo.setAvatar(str);
                    barrageInfo.setName(string);
                    barrageInfo.setErban(Long.valueOf(j));
                    this.d = f69.interval(0L, 1000L, TimeUnit.MILLISECONDS).subscribe(new ptb(new ie6(28, this, barrageInfo), 23), new sqb(new qtb(6), 6));
                    return;
                }
                boolean zIsEmpty = TextUtils.isEmpty(modVar.getSvgaUrl());
                go3 go3Var27 = this.f;
                if (zIsEmpty) {
                    if (go3Var27 != null) {
                        com.tongdaxing.erban.libcommon.glide.a.q(go3Var27.c, modVar.getImageUrl());
                        return;
                    } else {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                }
                if (go3Var27 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                SVGAImageView sVGAImageView3 = go3Var27.k;
                sVGAImageView3.getClass();
                a9b.e(sVGAImageView3, StringExtKt.toDecrypt(modVar.getSvgaUrl()), (SvgaLoading.SourceType) null, false, 14);
                return;
            }
            go3 go3Var28 = this.f;
            if (go3Var28 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(go3Var28.d, str, false, 0, 6);
            go3 go3Var29 = this.f;
            if (go3Var29 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(go3Var29.j);
            go3 go3Var30 = this.f;
            if (go3Var30 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            go3Var30.j.setAlpha(1.0f);
            go3 go3Var31 = this.f;
            if (go3Var31 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            SvgaMicroWaveView svgaMicroWaveView = go3Var31.j;
            svgaMicroWaveView.getClass();
            a9b.e(svgaMicroWaveView, StringExtKt.toDecrypt(modVar.getSvgaUrl()), (SvgaLoading.SourceType) null, false, 14);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(new int[]{0, 0, 50, 100, 150});
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            valueAnimatorOfInt.setRepeatMode(2);
            valueAnimatorOfInt.setRepeatCount(-1);
            valueAnimatorOfInt.setDuration(3000L);
            valueAnimatorOfInt.addUpdateListener(new jbc(this, i2));
            valueAnimatorOfInt.start();
            this.g = valueAnimatorOfInt;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = go3.q;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        go3 go3Var = (go3) hbe.inflateInternal(layoutInflater, R.layout.dialog_store_product_detail, viewGroup, false, (Object) null);
        go3Var.getClass();
        this.f = go3Var;
        View root = go3Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        os3 os3Var = this.d;
        if (os3Var != null) {
            os3Var.dispose();
        }
        go3 go3Var = this.f;
        if (go3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        go3Var.o.e();
        go3 go3Var2 = this.f;
        if (go3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        go3Var2.f.recycle();
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -2);
        window.setDimAmount(0.5f);
    }
}