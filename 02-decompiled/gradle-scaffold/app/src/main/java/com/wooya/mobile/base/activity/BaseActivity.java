package com.wooya.mobile.base.activity;

import com.wooya.mobile.R;

import android.net.Uri;
import android.view.View;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.activity.BaseActivity;
import h66;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.text.d;

public class BaseActivity<V extends h66, P extends BaseMvpPresenter<V>> extends TakePhotoMvpActivity<V, P> {
    public static final /* synthetic */ int c = 0;

    public void X0(String str, String str2) {
        str.getClass();
    }

    public final void b1() {
        ArrayList arrayList = new ArrayList(2);
        final int i = 0;
        arrayList.add(new te1(getString(R.string.take_pic_upload), new se1(this) { // from class: yt0
            public final /* synthetic */ BaseActivity b;

            {
                this.b = this;
            }

            public final void onClick() {
                int i2 = i;
                BaseActivity baseActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = BaseActivity.c;
                        baseActivity.checkPermissionAndStartCamera(new xt0(baseActivity, 1));
                        break;
                    default:
                        int i4 = BaseActivity.c;
                        baseActivity.checkPermissionAndStartTakePhoto(new xt0(baseActivity, 2));
                        break;
                }
            }
        }));
        final int i2 = 1;
        arrayList.add(new te1(getString(R.string.local_album), new se1(this) { // from class: yt0
            public final /* synthetic */ BaseActivity b;

            {
                this.b = this;
            }

            public final void onClick() {
                int i3 = i2;
                BaseActivity baseActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = BaseActivity.c;
                        baseActivity.checkPermissionAndStartCamera(new xt0(baseActivity, 1));
                        break;
                    default:
                        int i5 = BaseActivity.c;
                        baseActivity.checkPermissionAndStartTakePhoto(new xt0(baseActivity, 2));
                        break;
                }
            }
        }));
        getDialogManager().h(arrayList, new te1(getString(R.string.cancel), new vg0(4)));
    }

    public final void d1(boolean z) {
        Uri uriFromFile = Uri.fromFile(getTakePhotoTempFile());
        getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), z);
        if (z) {
            getTakePhotoImpl().onPickFromGalleryWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(true).setAspectX(750).setAspectY(750).create());
        } else {
            getTakePhotoImpl().onPickFromCaptureWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(true).setAspectX(750).setAspectY(750).create());
        }
    }

    public String o1() {
        return null;
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2) {
        str.getClass();
        getDialogManager().b();
        X0(str, str2);
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str) {
        toast(getString(R.string.upload_failed));
        getDialogManager().b();
    }

    public void takeSuccess(TResult tResult) {
        if (tResult != null) {
            if (tResult.getImage() == null || !StringUtils.isNotEmpty(tResult.getImage().getCompressPath())) {
                tResult = null;
            }
            if (tResult != null) {
                String compressPath = tResult.getImage().getCompressPath();
                compressPath.getClass();
                if (d.k(compressPath, "gif", false)) {
                    AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
                    if (!appGlobalVariable.enableUploadGif()) {
                        SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.upload_avatar_gif_level_tip, new Object[]{String.valueOf(appGlobalVariable.enableUpLoadLevel())}));
                        return;
                    } else if (tResult.getImage().getSize() > 2097152) {
                        SingleToastUtil.showToast(R.string.upload_avatar_gif_big_tip);
                        return;
                    }
                }
                getDialogManager().p();
                IFileCore iFileCoreC = fo2.c(IFileCore.class);
                if (iFileCoreC != null) {
                    iFileCoreC.upload(new File(tResult.getImage().getCompressPath()), o1());
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}