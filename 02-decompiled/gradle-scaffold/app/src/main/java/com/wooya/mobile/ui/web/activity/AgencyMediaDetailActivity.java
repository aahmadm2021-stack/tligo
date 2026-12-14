package com.wooya.mobile.ui.web.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.jph.takephoto.model.TImage;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.util.FileUtils;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.activity.BasePActivity;
import defpackage.bl;
import defpackage.cl;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: AgencyMediaDetailActivity, agencyMediaDetailActivity
 */

public final class AgencyMediaDetailActivity extends BasePActivity {
    public static final /* synthetic */ int k = 0;
    public final ta7 f;
    public boolean h;
    public ug i;
    public final ta7 j;
    public int d = 10485760;
    public int e = 7000;
    public final hm9 g = qi2.E((Object) null);

    public AgencyMediaDetailActivity() {
        final int i = 0;
        this.f = kotlin.a.b(new cl(this, i));
        this.j = kotlin.a.b(new Function0() { // from class: com.wooya.mobile.ui.web.activity.b
            public final Object invoke() {
                int i2 = i;
                CommonWebViewActivity commonWebViewActivity = this;
                switch (i2) {
                    case 0:
                        int i3 = AgencyMediaDetailActivity.k;
                        String strD = ric.D(BaseApplication.INSTANCE.getApp().getCacheDir().getAbsolutePath(), File.separator, "web_file_pick");
                        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a((AgencyMediaDetailActivity) commonWebViewActivity), (dp2) null, new AgencyMediaDetailActivity$cacheDir$2$1(strD, null), 1, (Object) null);
                        return strD;
                    default:
                        int i4 = CommonWebViewActivity.S;
                        String strD2 = ric.D(BaseApplication.INSTANCE.getApp().getCacheDir().getAbsolutePath(), File.separator, "web_file_pick");
                        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(commonWebViewActivity), (dp2) null, new CommonWebViewActivity$cacheDir$2$1(strD2, null), 1, (Object) null);
                        return strD2;
                }
            }
        });
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.d = getIntent().getIntExtra("videoMaxSize", 10485760);
        this.e = getIntent().getIntExtra("videoMaxDuration", 7000);
        this.g.setValue(getIntent().getStringExtra("url"));
        this.h = getIntent().getBooleanExtra("isPreView", false);
        final int i = 3;
        this.i = registerForActivityResult(new sg(false), new kg() { // from class: com.wooya.mobile.ui.web.activity.c
            public final void b(Object obj) {
                Intent data;
                Uri data2;
                int i2 = i;
                CommonWebViewActivity commonWebViewActivity = this;
                switch (i2) {
                    case 0:
                        CommonWebViewActivity commonWebViewActivity2 = commonWebViewActivity;
                        Uri uri = (Uri) obj;
                        int i3 = CommonWebViewActivity.S;
                        if (uri != null) {
                            commonWebViewActivity2.getDialogManager().p();
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(commonWebViewActivity2), (dp2) null, new CommonWebViewActivity$initiate$6$1(commonWebViewActivity2, uri, null), 1, (Object) null);
                            break;
                        }
                        break;
                    case 1:
                        CommonWebViewActivity commonWebViewActivity3 = commonWebViewActivity;
                        jg jgVar = (jg) obj;
                        int i4 = CommonWebViewActivity.S;
                        jgVar.getClass();
                        if (jgVar.getResultCode() == -1 && (data = jgVar.getData()) != null && (data2 = data.getData()) != null) {
                            commonWebViewActivity3.getDialogManager().p();
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(commonWebViewActivity3), (dp2) null, new CommonWebViewActivity$voiceActivityResultLauncher$1$1$1(commonWebViewActivity3, data2, null), 1, (Object) null);
                            break;
                        }
                        break;
                    case 2:
                        CommonWebViewActivity commonWebViewActivity4 = commonWebViewActivity;
                        jg jgVar2 = (jg) obj;
                        int i5 = CommonWebViewActivity.S;
                        jgVar2.getClass();
                        if (jgVar2.getResultCode() == -1) {
                            Intent data3 = jgVar2.getData();
                            Serializable serializableExtra = data3 != null ? data3.getSerializableExtra("data") : null;
                            LocalMusicInfo localMusicInfo = serializableExtra instanceof LocalMusicInfo ? (LocalMusicInfo) serializableExtra : null;
                            if (localMusicInfo != null) {
                                commonWebViewActivity4.getDialogManager().p();
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(commonWebViewActivity4), (dp2) null, new CommonWebViewActivity$voiceActivityResultLauncher2$1$1$1(localMusicInfo, commonWebViewActivity4, null), 1, (Object) null);
                            }
                        }
                        break;
                    default:
                        AgencyMediaDetailActivity agencyMediaDetailActivity = (AgencyMediaDetailActivity) commonWebViewActivity;
                        Uri uri2 = (Uri) obj;
                        int i6 = AgencyMediaDetailActivity.k;
                        if (uri2 != null) {
                            agencyMediaDetailActivity.getDialogManager().p();
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(agencyMediaDetailActivity), (dp2) null, new AgencyMediaDetailActivity$onCreate$1$1(agencyMediaDetailActivity, uri2, null), 1, (Object) null);
                            break;
                        }
                        break;
                }
            }
        });
        kb2.a(this, new androidx.compose.runtime.internal.a(-1275355397, true, new bl(this, 0)));
    }

    public final boolean s1() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public final void takeSuccess(TResult tResult) throws IOException {
        TImage image;
        String compressPath;
        super.takeSuccess(tResult);
        if (tResult == null || (image = tResult.getImage()) == null || (compressPath = image.getCompressPath()) == null) {
            return;
        }
        if (compressPath.length() == 0) {
            SingleToastUtil.showToast(R.string.data_error);
            return;
        }
        String compressPath2 = tResult.getImage().getCompressPath();
        compressPath2.getClass();
        if (kotlin.text.d.k(compressPath2, "gif", false)) {
            SingleToastUtil.showToast(R.string.gif_not_supported);
            return;
        }
        String str = ((String) this.j.getValue()) + File.separator + System.currentTimeMillis() + ".jpg";
        FileUtils.INSTANCE.copyFile(compressPath, str);
        this.g.setValue(str);
        this.h = false;
    }

    @Override // com.wooya.mobile.base.activity.BasePActivity, com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}