package com.wooya.mobile.ui.active.activity;

import com.wooya.mobile.R;

import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import defpackage.gb;
import defpackage.i43;
import defpackage.ub;
import java.io.File;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.h0;

@ev2(BaseMvpPresenter.class)
public final class ActivityCreateActivity extends TakePhotoMvpActivity<h66, BaseMvpPresenter<h66>> implements h66, lc9 {
    public static final /* synthetic */ int f = 0;
    public com.wooya.mobile.ui.active.viewmodel.a c;
    public boolean d;
    public final ta7 e = kotlin.a.a(LazyThreadSafetyMode.NONE, new gb(this, 0));

    public final void X0(boolean z) {
        Uri uriFromFile = Uri.fromFile(getTakePhotoTempFile());
        getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), z);
        if (z) {
            getTakePhotoImpl().onPickFromGalleryWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(true).setAspectX(750).setAspectY(228).create());
        } else {
            getTakePhotoImpl().onPickFromCaptureWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(true).setAspectX(750).setAspectY(228).create());
        }
    }

    public final boolean handleBack() {
        qfa qfaVar;
        ub ubVar;
        com.wooya.mobile.ui.active.viewmodel.a aVar = this.c;
        if (aVar == null || (qfaVar = aVar.f) == null || (ubVar = (ub) qfaVar.a.getValue()) == null || !ubVar.h) {
            return super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.handleBack();
        }
        return true;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ComposeView composeView = new ComposeView(this, (AttributeSet) null, 6);
        composeView.setContent(new androidx.compose.runtime.internal.a(635668016, true, new i43(4, this, composeView)));
        setContentView(composeView);
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2) {
        str.getClass();
        getDialogManager().b();
        com.wooya.mobile.ui.active.viewmodel.a aVar = this.c;
        if (aVar == null) {
            return;
        }
        h0 h0Var = aVar.e;
        while (true) {
            Object value = h0Var.getValue();
            ub ubVar = (ub) value;
            q2c q2cVar = ubVar.g;
            q2cVar.remove(0);
            Unit unit = Unit.a;
            String str3 = str;
            if (h0Var.j(value, ub.a(ubVar, null, null, str3, 0, null, null, q2cVar, false, 187))) {
                return;
            } else {
                str = str3;
            }
        }
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str) {
        toast(getString(R.string.upload_failed));
        getDialogManager().b();
    }

    public final void q4(long j) {
        Object value;
        ub ubVar;
        String dateTimeString;
        q2c q2cVar;
        com.wooya.mobile.ui.active.viewmodel.a aVar = this.c;
        if (aVar != null) {
            aVar.c = j;
            h0 h0Var = aVar.e;
            do {
                value = h0Var.getValue();
                ubVar = (ub) value;
                dateTimeString = TimeUtils.getDateTimeString(aVar.c, "yyyy-MM-dd HH:mm:ss");
                q2cVar = ubVar.g;
                q2cVar.remove(3);
                Unit unit = Unit.a;
            } while (!h0Var.j(value, ub.a(ubVar, null, null, null, 0, null, dateTimeString, q2cVar, false, 159)));
        }
    }

    public final void takeSuccess(TResult tResult) {
        if (tResult != null) {
            if (tResult.getImage() == null || !StringUtils.isNotEmpty(tResult.getImage().getCompressPath())) {
                tResult = null;
            }
            if (tResult != null) {
                getDialogManager().p();
                IFileCore iFileCoreC = fo2.c(IFileCore.class);
                if (iFileCoreC != null) {
                    iFileCoreC.upload(new File(tResult.getImage().getCompressPath()));
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}