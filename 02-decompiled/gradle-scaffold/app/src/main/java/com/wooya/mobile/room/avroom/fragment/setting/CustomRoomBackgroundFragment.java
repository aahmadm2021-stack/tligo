package com.wooya.mobile.room.avroom.fragment.setting;

import android.R;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import com.jph.takephoto.app.TakePhotoMvpFragment;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.room.bean.background.CustomBackgroundInfo;
import com.tongdaxing.xchat_core.room.bean.roommode.RoomModeDetailInfoBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.room.avroom.dialog.background.ImagePreviewDialog;
import com.wooya.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog;
import com.wooya.mobile.room.avroom.fragment.setting.CustomRoomBackgroundFragment;
import com.wooya.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import defpackage.sb5;
import defpackage.t66;
import defpackage.t96;
import java.io.File;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

@ev2(CustomRoomBackgroundPresenter.class)
public final class CustomRoomBackgroundFragment extends TakePhotoMvpFragment<t66, CustomRoomBackgroundPresenter> implements t66, t96 {
    public static final /* synthetic */ int g = 0;
    public sb5 a;
    public final ta7 b;
    public File c;
    public CustomBackgroundInfo d;
    public boolean e;
    public final ta7 f;

    public CustomRoomBackgroundFragment() {
        final int i = 0;
        this.b = a.b(new Function0(this) { // from class: mz2
            public final /* synthetic */ CustomRoomBackgroundFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                final CustomRoomBackgroundFragment customRoomBackgroundFragment = this.b;
                switch (i2) {
                    case 0:
                        int i3 = CustomRoomBackgroundFragment.g;
                        Bundle arguments = customRoomBackgroundFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId", 0L) : 0L);
                    default:
                        int i4 = CustomRoomBackgroundFragment.g;
                        ArrayList arrayList = new ArrayList(2);
                        final int i5 = 0;
                        arrayList.add(new te1(customRoomBackgroundFragment.getString(R.string.take_pic_upload), new se1() { // from class: sz2
                            public final void onClick() {
                                int i6 = i5;
                                final CustomRoomBackgroundFragment customRoomBackgroundFragment2 = customRoomBackgroundFragment;
                                switch (i6) {
                                    case 0:
                                        int i7 = CustomRoomBackgroundFragment.g;
                                        final int i8 = 1;
                                        customRoomBackgroundFragment2.checkPermissionAndStartCamera(new Runnable() { // from class: nz2
                                            public final void run() {
                                                int i9 = i8;
                                                CustomRoomBackgroundFragment customRoomBackgroundFragment3 = customRoomBackgroundFragment2;
                                                switch (i9) {
                                                    case 0:
                                                        int i10 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                    default:
                                                        int i11 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundFragment3.getTakePhotoTempFile()));
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        int i9 = CustomRoomBackgroundFragment.g;
                                        final int i10 = 0;
                                        customRoomBackgroundFragment2.checkPermissionAndStartTakePhoto(new Runnable() { // from class: nz2
                                            public final void run() {
                                                int i11 = i10;
                                                CustomRoomBackgroundFragment customRoomBackgroundFragment3 = customRoomBackgroundFragment2;
                                                switch (i11) {
                                                    case 0:
                                                        int i12 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                    default:
                                                        int i13 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundFragment3.getTakePhotoTempFile()));
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        }));
                        final int i6 = 1;
                        arrayList.add(new te1(customRoomBackgroundFragment.getString(R.string.local_album), new se1() { // from class: sz2
                            public final void onClick() {
                                int i7 = i6;
                                final CustomRoomBackgroundFragment customRoomBackgroundFragment2 = customRoomBackgroundFragment;
                                switch (i7) {
                                    case 0:
                                        int i8 = CustomRoomBackgroundFragment.g;
                                        final int i9 = 1;
                                        customRoomBackgroundFragment2.checkPermissionAndStartCamera(new Runnable() { // from class: nz2
                                            public final void run() {
                                                int i11 = i9;
                                                CustomRoomBackgroundFragment customRoomBackgroundFragment3 = customRoomBackgroundFragment2;
                                                switch (i11) {
                                                    case 0:
                                                        int i12 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                    default:
                                                        int i13 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundFragment3.getTakePhotoTempFile()));
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        int i10 = CustomRoomBackgroundFragment.g;
                                        final int i11 = 0;
                                        customRoomBackgroundFragment2.checkPermissionAndStartTakePhoto(new Runnable() { // from class: nz2
                                            public final void run() {
                                                int i12 = i11;
                                                CustomRoomBackgroundFragment customRoomBackgroundFragment3 = customRoomBackgroundFragment2;
                                                switch (i12) {
                                                    case 0:
                                                        int i13 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                    default:
                                                        int i14 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundFragment3.getTakePhotoTempFile()));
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
        this.f = a.a(LazyThreadSafetyMode.NONE, new Function0(this) { // from class: mz2
            public final /* synthetic */ CustomRoomBackgroundFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                final CustomRoomBackgroundFragment customRoomBackgroundFragment = this.b;
                switch (i3) {
                    case 0:
                        int i4 = CustomRoomBackgroundFragment.g;
                        Bundle arguments = customRoomBackgroundFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId", 0L) : 0L);
                    default:
                        int i5 = CustomRoomBackgroundFragment.g;
                        ArrayList arrayList = new ArrayList(2);
                        final int i6 = 0;
                        arrayList.add(new te1(customRoomBackgroundFragment.getString(R.string.take_pic_upload), new se1() { // from class: sz2
                            public final void onClick() {
                                int i7 = i6;
                                final CustomRoomBackgroundFragment customRoomBackgroundFragment2 = customRoomBackgroundFragment;
                                switch (i7) {
                                    case 0:
                                        int i8 = CustomRoomBackgroundFragment.g;
                                        final int i9 = 1;
                                        customRoomBackgroundFragment2.checkPermissionAndStartCamera(new Runnable() { // from class: nz2
                                            public final void run() {
                                                int i12 = i9;
                                                CustomRoomBackgroundFragment customRoomBackgroundFragment3 = customRoomBackgroundFragment2;
                                                switch (i12) {
                                                    case 0:
                                                        int i13 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                    default:
                                                        int i14 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundFragment3.getTakePhotoTempFile()));
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        int i10 = CustomRoomBackgroundFragment.g;
                                        final int i11 = 0;
                                        customRoomBackgroundFragment2.checkPermissionAndStartTakePhoto(new Runnable() { // from class: nz2
                                            public final void run() {
                                                int i12 = i11;
                                                CustomRoomBackgroundFragment customRoomBackgroundFragment3 = customRoomBackgroundFragment2;
                                                switch (i12) {
                                                    case 0:
                                                        int i13 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                    default:
                                                        int i14 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundFragment3.getTakePhotoTempFile()));
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        }));
                        final int i7 = 1;
                        arrayList.add(new te1(customRoomBackgroundFragment.getString(R.string.local_album), new se1() { // from class: sz2
                            public final void onClick() {
                                int i8 = i7;
                                final CustomRoomBackgroundFragment customRoomBackgroundFragment2 = customRoomBackgroundFragment;
                                switch (i8) {
                                    case 0:
                                        int i9 = CustomRoomBackgroundFragment.g;
                                        final int i10 = 1;
                                        customRoomBackgroundFragment2.checkPermissionAndStartCamera(new Runnable() { // from class: nz2
                                            public final void run() {
                                                int i12 = i10;
                                                CustomRoomBackgroundFragment customRoomBackgroundFragment3 = customRoomBackgroundFragment2;
                                                switch (i12) {
                                                    case 0:
                                                        int i13 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                    default:
                                                        int i14 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundFragment3.getTakePhotoTempFile()));
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        int i11 = CustomRoomBackgroundFragment.g;
                                        final int i12 = 0;
                                        customRoomBackgroundFragment2.checkPermissionAndStartTakePhoto(new Runnable() { // from class: nz2
                                            public final void run() {
                                                int i13 = i12;
                                                CustomRoomBackgroundFragment customRoomBackgroundFragment3 = customRoomBackgroundFragment2;
                                                switch (i13) {
                                                    case 0:
                                                        int i14 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromGallery();
                                                        break;
                                                    default:
                                                        int i15 = CustomRoomBackgroundFragment.g;
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().setMaxPixel(Dimens.INSTANCE.getScreenHeight()).setMaxSize(2097152).create(), true);
                                                        customRoomBackgroundFragment3.getTakePhotoImpl().onPickFromCapture(Uri.fromFile(customRoomBackgroundFragment3.getTakePhotoTempFile()));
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
        return this.c;
    }

    @Override // defpackage.t96
    public final void P2() {
        sb5 sb5Var = this.a;
        if (sb5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(sb5Var.a);
        sb5 sb5Var2 = this.a;
        if (sb5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(sb5Var2.c);
        sb5 sb5Var3 = this.a;
        if (sb5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sb5Var3.c.setImageDrawable((Drawable) null);
        this.c = null;
    }

    public final void U6() {
        jm3 dialogManager;
        CustomBackgroundInfo customBackgroundInfo = this.d;
        if (customBackgroundInfo == null || !customBackgroundInfo.isSign() || (dialogManager = getDialogManager()) == null) {
            return;
        }
        dialogManager.g(getString(R.string.cancel), (ArrayList) this.f.getValue());
    }

    public final void V6() {
        CustomBackgroundInfo customBackgroundInfo = this.d;
        if (customBackgroundInfo == null) {
            return;
        }
        sb5 sb5Var = this.a;
        if (sb5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(sb5Var.k);
        boolean zIsSign = customBackgroundInfo.isSign();
        sb5 sb5Var2 = this.a;
        if (zIsSign) {
            if (sb5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            sb5Var2.f.setText(getString(R.string.upload_price_day, new Object[]{customBackgroundInfo.getPrice(), customBackgroundInfo.getDay()}));
            sb5 sb5Var3 = this.a;
            if (sb5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sb5Var3.f);
            sb5 sb5Var4 = this.a;
            if (sb5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            sb5Var4.d.setImageResource(R.mipmap.ic_upload_image2);
            sb5 sb5Var5 = this.a;
            if (sb5Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            sb5Var5.g.setText(getString(R.string.upload_tips));
            sb5 sb5Var6 = this.a;
            if (sb5Var6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(sb5Var6.a);
            sb5 sb5Var7 = this.a;
            if (sb5Var7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(sb5Var7.c);
            sb5 sb5Var8 = this.a;
            if (sb5Var8 != null) {
                sb5Var8.c.setImageDrawable((Drawable) null);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (sb5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(sb5Var2.j);
        sb5 sb5Var9 = this.a;
        if (sb5Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(sb5Var9.b);
        sb5 sb5Var10 = this.a;
        if (sb5Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(sb5Var10.f);
        sb5 sb5Var11 = this.a;
        if (sb5Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sb5Var11.h.setText(getString(R.string.in_audit));
        sb5 sb5Var12 = this.a;
        if (sb5Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(sb5Var12.f);
        sb5 sb5Var13 = this.a;
        if (sb5Var13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sb5Var13.d.setImageResource(R.mipmap.ic_custom_status2);
        sb5 sb5Var14 = this.a;
        if (sb5Var14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sb5Var14.g.setText(getString(R.string.image_in_audit));
        sb5 sb5Var15 = this.a;
        if (sb5Var15 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(sb5Var15.a);
        sb5 sb5Var16 = this.a;
        if (sb5Var16 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(sb5Var16.i);
        sb5 sb5Var17 = this.a;
        if (sb5Var17 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.q(sb5Var17.c, customBackgroundInfo.getUrl());
        sb5 sb5Var18 = this.a;
        if (sb5Var18 != null) {
            CommonViewExtKt.setVisible(sb5Var18.c);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.t66
    public final void b() {
        pia.R(this, 6);
    }

    @Override // defpackage.t96
    public final void b5() {
        View viewFindViewById;
        sb5 sb5Var = this.a;
        if (sb5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kj2 layoutParams = sb5Var.c.getLayoutParams();
        layoutParams.getClass();
        kj2 kj2Var = layoutParams;
        FragmentActivity activity = getActivity();
        int height = (activity == null || (viewFindViewById = activity.findViewById(R.id.content)) == null) ? 0 : viewFindViewById.getHeight();
        if (height == 0) {
            height = n10.N(getContext());
        }
        kj2Var.G = n10.O(getContext()) + ":" + height;
        sb5 sb5Var2 = this.a;
        if (sb5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sb5Var2.c.setLayoutParams(kj2Var);
        sb5 sb5Var3 = this.a;
        if (sb5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.r(sb5Var3.c, this.c);
        sb5 sb5Var4 = this.a;
        if (sb5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(sb5Var4.c);
        sb5 sb5Var5 = this.a;
        if (sb5Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(sb5Var5.a);
        sb5 sb5Var6 = this.a;
        if (sb5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(sb5Var6.j);
        sb5 sb5Var7 = this.a;
        if (sb5Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(sb5Var7.b);
        sb5 sb5Var8 = this.a;
        if (sb5Var8 != null) {
            CommonViewExtKt.setVisible(sb5Var8.k);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.t66
    public final void f1(String str) {
        showDialogFragment(new UploadCustomRoomBackgroundDialog());
        CustomBackgroundInfo customBackgroundInfo = this.d;
        if (customBackgroundInfo == null) {
            return;
        }
        customBackgroundInfo.setSign(false);
        customBackgroundInfo.setUrl(str);
        V6();
    }

    public final int getRootLayoutId() {
        return 0;
    }

    @Override // defpackage.t66
    public final void k(RoomModeDetailInfoBean roomModeDetailInfoBean) {
        sb5 sb5Var = this.a;
        if (sb5Var != null) {
            sb5Var.k.I(roomModeDetailInfoBean);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = sb5.l;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        sb5 sb5Var = (sb5) hbe.inflateInternal(layoutInflater, R.layout.fragment_custom_room_background, viewGroup, false, (Object) null);
        sb5Var.getClass();
        this.a = sb5Var;
        View root = sb5Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.e) {
            return;
        }
        this.e = true;
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().a(((Number) this.b.getValue()).longValue());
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
        onUploadFail(str2);
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        toast(R.string.upload_failed);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        sb5 sb5Var = this.a;
        if (sb5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sb5Var.d.setOnClickListener(new View.OnClickListener() { // from class: oz2
            public final void onClick(View view2) {
                int i = CustomRoomBackgroundFragment.g;
                this.a.U6();
            }
        });
        sb5 sb5Var2 = this.a;
        if (sb5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sb5Var2.g.setOnClickListener(new View.OnClickListener() { // from class: pz2
            public final void onClick(View view2) {
                int i = CustomRoomBackgroundFragment.g;
                this.a.U6();
            }
        });
        sb5 sb5Var3 = this.a;
        if (sb5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sb5Var3.c.setOnClickListener(new View.OnClickListener() { // from class: qz2
            public final void onClick(View view2) {
                int i = CustomRoomBackgroundFragment.g;
                this.a.U6();
            }
        });
        sb5 sb5Var4 = this.a;
        if (sb5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sb5Var4.e.setOnClickListener(new View.OnClickListener() { // from class: rz2
            public final void onClick(View view2) {
                int i = CustomRoomBackgroundFragment.g;
                CustomRoomBackgroundFragment customRoomBackgroundFragment = this.a;
                CustomBackgroundInfo customBackgroundInfo = customRoomBackgroundFragment.d;
                if (customBackgroundInfo != null && customBackgroundInfo.isSign()) {
                    File file = customRoomBackgroundFragment.c;
                    if (file == null) {
                        customRoomBackgroundFragment.toast(R.string.please_slelct_image);
                        return;
                    }
                    jm3 dialogManager = customRoomBackgroundFragment.getDialogManager();
                    if (dialogManager != null) {
                        SpannableStringBuilder richText = StringUtils.INSTANCE.toRichText(R.string.upload_confirm, String.valueOf(customBackgroundInfo.getPrice()), -347323);
                        hb hbVar = new hb(24, customRoomBackgroundFragment, file);
                        BasicConfig basicConfig = BasicConfig.INSTANCE;
                        dialogManager.k(UiStateKt.toastDefault, richText, basicConfig.getStringFromId(R.string.ensure), basicConfig.getStringFromId(R.string.cancel), (String) null, true, hbVar);
                    }
                }
            }
        });
        final CustomRoomBackgroundPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.c.q(1, new HttpRequestCallBack<RoomModeDetailInfoBean>() { // from class: com.wooya.mobile.room.presenter.audio.CustomRoomBackgroundPresenter$getModeDetail$1
                public final void onSuccess(String str, Object obj) {
                    t66 t66Var;
                    RoomModeDetailInfoBean roomModeDetailInfoBean = (RoomModeDetailInfoBean) obj;
                    if (roomModeDetailInfoBean == null || (t66Var = (t66) mvpPresenter.getMvpView()) == null) {
                        return;
                    }
                    t66Var.k(roomModeDetailInfoBean);
                }

                public final void onFailure(int i, String str) {
                }
            });
        }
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
                        SingleToastUtil.showToast(R.string.gif_not_supported);
                        return;
                    }
                }
                this.c = new File(tResult.getImage().getCompressPath());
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
        this.d = customBackgroundInfo;
        V6();
    }
}