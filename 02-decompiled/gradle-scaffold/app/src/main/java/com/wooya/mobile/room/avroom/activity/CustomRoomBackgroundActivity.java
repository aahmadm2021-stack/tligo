package com.wooya.mobile.room.avroom.activity;

import android.R;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.TResult;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.room.bean.background.CustomBackgroundInfo;
import com.tongdaxing.xchat_core.room.bean.roommode.RoomModeDetailInfoBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.room.avroom.activity.CustomRoomBackgroundActivity;
import com.wooya.mobile.room.avroom.dialog.background.ImagePreviewDialog;
import com.wooya.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog;
import com.wooya.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import defpackage.t66;
import defpackage.t96;
import defpackage.xb;
import java.io.File;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

@ev2(CustomRoomBackgroundPresenter.class)
public final class CustomRoomBackgroundActivity extends TakePhotoMvpActivity<t66, CustomRoomBackgroundPresenter> implements t66, t96 {
    public static final /* synthetic */ int h = 0;
    public xb c;
    public final ta7 d;
    public File e;
    public CustomBackgroundInfo f;
    public final ta7 g;

    public CustomRoomBackgroundActivity() {
        final int i = 0;
        this.d = kotlin.a.b(new Function0(this) { // from class: fz2
            public final /* synthetic */ CustomRoomBackgroundActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                final CustomRoomBackgroundActivity customRoomBackgroundActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = CustomRoomBackgroundActivity.h;
                        return Long.valueOf(customRoomBackgroundActivity.getIntent().getLongExtra("roomId", 0L));
                    default:
                        int i4 = CustomRoomBackgroundActivity.h;
                        ArrayList arrayList = new ArrayList(2);
                        final int i5 = 0;
                        arrayList.add(new te1(customRoomBackgroundActivity.getString(R.string.take_pic_upload), new se1() { // from class: lz2
                            public final void onClick() {
                                int i6 = i5;
                                final CustomRoomBackgroundActivity customRoomBackgroundActivity2 = customRoomBackgroundActivity;
                                switch (i6) {
                                    case 0:
                                        int i7 = CustomRoomBackgroundActivity.h;
                                        final int i8 = 0;
                                        customRoomBackgroundActivity2.checkPermissionAndStartCamera(new Runnable() { // from class: gz2
                                            public final void run() {
                                                int i9 = i8;
                                                CustomRoomBackgroundActivity customRoomBackgroundActivity3 = customRoomBackgroundActivity2;
                                                switch (i9) {
                                                    case 0:
                                                        int i10 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundActivity3.getTakePhotoTempFile()));
                                                        break;
                                                    default:
                                                        int i11 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        int i9 = CustomRoomBackgroundActivity.h;
                                        final int i10 = 1;
                                        customRoomBackgroundActivity2.checkPermissionAndStartTakePhoto(new Runnable() { // from class: gz2
                                            public final void run() {
                                                int i11 = i10;
                                                CustomRoomBackgroundActivity customRoomBackgroundActivity3 = customRoomBackgroundActivity2;
                                                switch (i11) {
                                                    case 0:
                                                        int i12 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundActivity3.getTakePhotoTempFile()));
                                                        break;
                                                    default:
                                                        int i13 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        }));
                        final int i6 = 1;
                        arrayList.add(new te1(customRoomBackgroundActivity.getString(R.string.local_album), new se1() { // from class: lz2
                            public final void onClick() {
                                int i7 = i6;
                                final CustomRoomBackgroundActivity customRoomBackgroundActivity2 = customRoomBackgroundActivity;
                                switch (i7) {
                                    case 0:
                                        int i8 = CustomRoomBackgroundActivity.h;
                                        final int i9 = 0;
                                        customRoomBackgroundActivity2.checkPermissionAndStartCamera(new Runnable() { // from class: gz2
                                            public final void run() {
                                                int i11 = i9;
                                                CustomRoomBackgroundActivity customRoomBackgroundActivity3 = customRoomBackgroundActivity2;
                                                switch (i11) {
                                                    case 0:
                                                        int i12 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundActivity3.getTakePhotoTempFile()));
                                                        break;
                                                    default:
                                                        int i13 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        int i10 = CustomRoomBackgroundActivity.h;
                                        final int i11 = 1;
                                        customRoomBackgroundActivity2.checkPermissionAndStartTakePhoto(new Runnable() { // from class: gz2
                                            public final void run() {
                                                int i12 = i11;
                                                CustomRoomBackgroundActivity customRoomBackgroundActivity3 = customRoomBackgroundActivity2;
                                                switch (i12) {
                                                    case 0:
                                                        int i13 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundActivity3.getTakePhotoTempFile()));
                                                        break;
                                                    default:
                                                        int i14 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        }));
                        return arrayList;
                }
            }
        });
        final int i2 = 1;
        this.g = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0(this) { // from class: fz2
            public final /* synthetic */ CustomRoomBackgroundActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                final CustomRoomBackgroundActivity customRoomBackgroundActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = CustomRoomBackgroundActivity.h;
                        return Long.valueOf(customRoomBackgroundActivity.getIntent().getLongExtra("roomId", 0L));
                    default:
                        int i5 = CustomRoomBackgroundActivity.h;
                        ArrayList arrayList = new ArrayList(2);
                        final int i6 = 0;
                        arrayList.add(new te1(customRoomBackgroundActivity.getString(R.string.take_pic_upload), new se1() { // from class: lz2
                            public final void onClick() {
                                int i7 = i6;
                                final CustomRoomBackgroundActivity customRoomBackgroundActivity2 = customRoomBackgroundActivity;
                                switch (i7) {
                                    case 0:
                                        int i8 = CustomRoomBackgroundActivity.h;
                                        final int i9 = 0;
                                        customRoomBackgroundActivity2.checkPermissionAndStartCamera(new Runnable() { // from class: gz2
                                            public final void run() {
                                                int i12 = i9;
                                                CustomRoomBackgroundActivity customRoomBackgroundActivity3 = customRoomBackgroundActivity2;
                                                switch (i12) {
                                                    case 0:
                                                        int i13 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundActivity3.getTakePhotoTempFile()));
                                                        break;
                                                    default:
                                                        int i14 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        int i10 = CustomRoomBackgroundActivity.h;
                                        final int i11 = 1;
                                        customRoomBackgroundActivity2.checkPermissionAndStartTakePhoto(new Runnable() { // from class: gz2
                                            public final void run() {
                                                int i12 = i11;
                                                CustomRoomBackgroundActivity customRoomBackgroundActivity3 = customRoomBackgroundActivity2;
                                                switch (i12) {
                                                    case 0:
                                                        int i13 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundActivity3.getTakePhotoTempFile()));
                                                        break;
                                                    default:
                                                        int i14 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        }));
                        final int i7 = 1;
                        arrayList.add(new te1(customRoomBackgroundActivity.getString(R.string.local_album), new se1() { // from class: lz2
                            public final void onClick() {
                                int i8 = i7;
                                final CustomRoomBackgroundActivity customRoomBackgroundActivity2 = customRoomBackgroundActivity;
                                switch (i8) {
                                    case 0:
                                        int i9 = CustomRoomBackgroundActivity.h;
                                        final int i10 = 0;
                                        customRoomBackgroundActivity2.checkPermissionAndStartCamera(new Runnable() { // from class: gz2
                                            public final void run() {
                                                int i12 = i10;
                                                CustomRoomBackgroundActivity customRoomBackgroundActivity3 = customRoomBackgroundActivity2;
                                                switch (i12) {
                                                    case 0:
                                                        int i13 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundActivity3.getTakePhotoTempFile()));
                                                        break;
                                                    default:
                                                        int i14 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        int i11 = CustomRoomBackgroundActivity.h;
                                        final int i12 = 1;
                                        customRoomBackgroundActivity2.checkPermissionAndStartTakePhoto(new Runnable() { // from class: gz2
                                            public final void run() {
                                                int i13 = i12;
                                                CustomRoomBackgroundActivity customRoomBackgroundActivity3 = customRoomBackgroundActivity2;
                                                switch (i13) {
                                                    case 0:
                                                        int i14 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundActivity3.getTakePhotoTempFile()));
                                                        break;
                                                    default:
                                                        int i15 = CustomRoomBackgroundActivity.h;
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
                                                        customRoomBackgroundActivity3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        }));
                        return arrayList;
                }
            }
        });
    }

    @Override // defpackage.t96
    public final File G0() {
        return this.e;
    }

    @Override // defpackage.t96
    public final void P2() {
        xb xbVar = this.c;
        if (xbVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(xbVar.a);
        xb xbVar2 = this.c;
        if (xbVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(xbVar2.c);
        xb xbVar3 = this.c;
        if (xbVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xbVar3.c.setImageDrawable((Drawable) null);
        this.e = null;
    }

    public final void X0() {
        CustomBackgroundInfo customBackgroundInfo = this.f;
        if (customBackgroundInfo != null && customBackgroundInfo.isSign()) {
            getDialogManager().g(getString(R.string.cancel), (ArrayList) this.g.getValue());
        }
    }

    public final void b1() {
        CustomBackgroundInfo customBackgroundInfo = this.f;
        if (customBackgroundInfo == null) {
            return;
        }
        xb xbVar = this.c;
        if (xbVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(xbVar.l);
        boolean zIsSign = customBackgroundInfo.isSign();
        xb xbVar2 = this.c;
        if (zIsSign) {
            if (xbVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            xbVar2.g.setText(getString(R.string.upload_price_day, new Object[]{customBackgroundInfo.getPrice(), customBackgroundInfo.getDay()}));
            xb xbVar3 = this.c;
            if (xbVar3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(xbVar3.g);
            xb xbVar4 = this.c;
            if (xbVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            xbVar4.d.setImageResource(R.mipmap.ic_upload_image2);
            xb xbVar5 = this.c;
            if (xbVar5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            xbVar5.h.setText(getString(R.string.upload_tips));
            xb xbVar6 = this.c;
            if (xbVar6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(xbVar6.a);
            xb xbVar7 = this.c;
            if (xbVar7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(xbVar7.c);
            xb xbVar8 = this.c;
            if (xbVar8 != null) {
                xbVar8.c.setImageDrawable((Drawable) null);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (xbVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(xbVar2.k);
        xb xbVar9 = this.c;
        if (xbVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(xbVar9.b);
        xb xbVar10 = this.c;
        if (xbVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(xbVar10.g);
        xb xbVar11 = this.c;
        if (xbVar11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xbVar11.i.setText(getString(R.string.in_audit));
        xb xbVar12 = this.c;
        if (xbVar12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(xbVar12.g);
        xb xbVar13 = this.c;
        if (xbVar13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xbVar13.d.setImageResource(R.mipmap.ic_custom_status2);
        xb xbVar14 = this.c;
        if (xbVar14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xbVar14.h.setText(getString(R.string.image_in_audit));
        xb xbVar15 = this.c;
        if (xbVar15 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xbVar15.a);
        xb xbVar16 = this.c;
        if (xbVar16 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xbVar16.j);
        xb xbVar17 = this.c;
        if (xbVar17 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.q(xbVar17.c, customBackgroundInfo.getUrl());
        xb xbVar18 = this.c;
        if (xbVar18 != null) {
            CommonViewExtKt.setVisible(xbVar18.c);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.t96
    public final void b5() {
        xb xbVar = this.c;
        if (xbVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kj2 layoutParams = xbVar.c.getLayoutParams();
        layoutParams.getClass();
        kj2 kj2Var = layoutParams;
        View viewFindViewById = findViewById(R.id.content);
        int height = viewFindViewById != null ? viewFindViewById.getHeight() : 0;
        if (height == 0) {
            height = n10.N(this);
        }
        kj2Var.G = n10.O(this) + ":" + height;
        xb xbVar2 = this.c;
        if (xbVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xbVar2.c.setLayoutParams(kj2Var);
        xb xbVar3 = this.c;
        if (xbVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.r(xbVar3.c, this.e);
        xb xbVar4 = this.c;
        if (xbVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xbVar4.c);
        xb xbVar5 = this.c;
        if (xbVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xbVar5.a);
        xb xbVar6 = this.c;
        if (xbVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(xbVar6.k);
        xb xbVar7 = this.c;
        if (xbVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(xbVar7.b);
        xb xbVar8 = this.c;
        if (xbVar8 != null) {
            CommonViewExtKt.setVisible(xbVar8.l);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.t66
    public final void f1(String str) {
        showDialogFragment(new UploadCustomRoomBackgroundDialog());
        CustomBackgroundInfo customBackgroundInfo = this.f;
        if (customBackgroundInfo == null) {
            return;
        }
        customBackgroundInfo.setSign(false);
        customBackgroundInfo.setUrl(str);
        b1();
    }

    @Override // defpackage.t66
    public final void k(RoomModeDetailInfoBean roomModeDetailInfoBean) {
        xb xbVar = this.c;
        if (xbVar != null) {
            xbVar.l.I(roomModeDetailInfoBean);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xb xbVarInflate = xb.inflate(getLayoutInflater());
        xbVarInflate.getClass();
        this.c = xbVarInflate;
        setContentView(xbVarInflate.getRoot());
        getDialogManager().p();
        CustomRoomBackgroundPresenter mvpPresenter = getMvpPresenter();
        ta7 ta7Var = this.d;
        mvpPresenter.a(((Number) ta7Var.getValue()).longValue());
        xb xbVar = this.c;
        if (xbVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = xbVar.e;
        appToolBar.getClass();
        back(appToolBar);
        xb xbVar2 = this.c;
        if (xbVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xbVar2.d.setOnClickListener(new View.OnClickListener() { // from class: hz2
            public final void onClick(View view) {
                int i = CustomRoomBackgroundActivity.h;
                this.a.X0();
            }
        });
        xb xbVar3 = this.c;
        if (xbVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xbVar3.h.setOnClickListener(new View.OnClickListener() { // from class: iz2
            public final void onClick(View view) {
                int i = CustomRoomBackgroundActivity.h;
                this.a.X0();
            }
        });
        xb xbVar4 = this.c;
        if (xbVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xbVar4.c.setOnClickListener(new View.OnClickListener() { // from class: jz2
            public final void onClick(View view) {
                int i = CustomRoomBackgroundActivity.h;
                this.a.X0();
            }
        });
        xb xbVar5 = this.c;
        if (xbVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xbVar5.f.setOnClickListener(new View.OnClickListener() { // from class: kz2
            public final void onClick(View view) {
                int i = CustomRoomBackgroundActivity.h;
                CustomRoomBackgroundActivity customRoomBackgroundActivity = this.a;
                CustomBackgroundInfo customBackgroundInfo = customRoomBackgroundActivity.f;
                if (customBackgroundInfo != null && customBackgroundInfo.isSign()) {
                    File file = customRoomBackgroundActivity.e;
                    if (file == null) {
                        customRoomBackgroundActivity.toast(R.string.please_slelct_image);
                        return;
                    }
                    jm3 dialogManager = customRoomBackgroundActivity.getDialogManager();
                    SpannableStringBuilder richText = StringUtils.INSTANCE.toRichText(R.string.upload_confirm, String.valueOf(customBackgroundInfo.getPrice()), -347323);
                    hb hbVar = new hb(23, customRoomBackgroundActivity, file);
                    dialogManager.getClass();
                    BasicConfig basicConfig = BasicConfig.INSTANCE;
                    dialogManager.k(UiStateKt.toastDefault, richText, basicConfig.getStringFromId(R.string.ensure), basicConfig.getStringFromId(R.string.cancel), (String) null, true, hbVar);
                }
            }
        });
        getMvpPresenter().a(((Number) ta7Var.getValue()).longValue());
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2) {
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                getMvpPresenter().d(str);
                return;
            }
        }
        onUploadFail(null);
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str) {
        getDialogManager().b();
        toast(R.string.upload_failed);
    }

    public final void takeSuccess(TResult tResult) {
        if (tResult != null) {
            if (tResult.getImage() == null || !StringUtils.isNotEmpty(tResult.getImage().getCompressPath())) {
                tResult = null;
            }
            if (tResult != null) {
                if (!TextUtils.isEmpty(tResult.getImage().getOriginalPath())) {
                    String originalPath = tResult.getImage().getOriginalPath();
                    originalPath.getClass();
                    if (d.k(originalPath, "gif", false)) {
                        toast(R.string.gif_not_supported);
                        return;
                    }
                }
                this.e = new File(tResult.getImage().getCompressPath());
                ImagePreviewDialog.g.getClass();
                ImagePreviewDialog imagePreviewDialog = new ImagePreviewDialog();
                imagePreviewDialog.e.setValue(imagePreviewDialog, ImagePreviewDialog.h[0], this);
                showDialogFragment(imagePreviewDialog);
                return;
            }
        }
        toast(R.string.avatar_error);
    }

    @Override // defpackage.t66
    public final void z1(CustomBackgroundInfo customBackgroundInfo) {
        this.f = customBackgroundInfo;
        b1();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}