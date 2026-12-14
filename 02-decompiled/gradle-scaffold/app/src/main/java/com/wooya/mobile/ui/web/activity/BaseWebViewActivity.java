package com.wooya.mobile.ui.web.activity;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.jph.takephoto.model.TImage;
import com.jph.takephoto.model.TResult;
import com.juxiao.androidx.international.utils.a;
import com.juxiao.androidx.widget.AppToolBar;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.tongdaxing.xchat_core.count.IChargeClient;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.redpacket.bean.WebViewInfo;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.ui.me.wallet.activity.BaseMvpBillingActivity;
import com.wooya.mobile.ui.me.wallet.presenter.PayPresenter;
import defpackage.ce9;
import defpackage.co2;
import defpackage.fo2;
import defpackage.ric;
import defpackage.v46;
import defpackage.y42;
import defpackage.yg6;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Bomb / LuckyBox Trigger & Claim
 * Detected Roles: Bomb / LuckyBox / Red-Packet Mechanics
 * Self / Owner View Signals: wallet
 * Domain Role Signals: redpacket
 */

public abstract class BaseWebViewActivity<V extends v46, P extends PayPresenter<V>> extends BaseMvpBillingActivity<V, P> {
    public static final List w = y42.h("http", "https");
    public String p;
    public WebViewInfo r;
    public eo6 s;
    public boolean t;
    public long u;
    public final Handler q = new Handler(Looper.getMainLooper());
    public String v = "openChargePageResult";

    public static void K2(BaseWebViewActivity baseWebViewActivity, String str) {
        baseWebViewActivity.getClass();
        try {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                List listQueryIntentActivities = baseWebViewActivity.getPackageManager().queryIntentActivities(intent, 65536);
                listQueryIntentActivities.getClass();
                Iterator it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.b(((ResolveInfo) it.next()).activityInfo.packageName, "com.android.vending")) {
                        intent.setPackage("com.android.vending");
                        break;
                    }
                }
                intent.addFlags(268435456);
                baseWebViewActivity.startActivity(intent);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            L2(baseWebViewActivity, str);
        }
    }

    public static void L2(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void A2(WebView webView, String str) {
        webView.getClass();
    }

    public final boolean G2(WebView webView, String str) {
        Uri uri;
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null) {
            if ("intent".equals(uri.getScheme())) {
                try {
                    Intent uri2 = Intent.parseUri(uri.toString(), 1);
                    if (uri2 != null) {
                        if (getPackageManager().resolveActivity(uri2, 65536) != null) {
                            startActivity(Intent.parseUri(uri.toString(), 1));
                            return true;
                        }
                        String stringExtra = uri2.getStringExtra("browser_fallback_url");
                        if (stringExtra != null && stringExtra.length() != 0) {
                            if (d.r(stringExtra, "market://", false)) {
                                K2(this, stringExtra);
                                return true;
                            }
                            webView.loadUrl(stringExtra);
                            return true;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (!CollectionsKt.F(uri.getScheme(), w)) {
                L2(this, str);
                return true;
            }
        }
        return false;
    }

    public abstract View S1();

    @Override // com.wooya.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    public final boolean b1() {
        return false;
    }

    @co2(coreClientClass = IChargeClient.class)
    public void chargeAction(String str) {
        try {
            this.q.post(new cz0(this, 1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public abstract void initiate();

    public abstract WebView m2();

    @Override // com.wooya.mobile.ui.me.wallet.activity.BaseMvpBillingActivity, com.jph.takephoto.app.TakePhotoMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) throws NullPointerException {
        a.a(this);
        super.onCreate(bundle);
        setContentView(S1());
        Intent intent = getIntent();
        intent.getClass();
        r2(intent);
        initiate();
        String str = this.p;
        v2();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ce9.a(decorView, new jz0(decorView, 0, this, str));
    }

    @Override // com.jph.takephoto.app.TakePhotoMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onDestroy() {
        a.a(this);
        this.q.removeCallbacksAndMessages((Object) null);
        super.onDestroy();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onStart() {
        super.onStart();
        try {
            this.q.post(new cz0(this, 0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public void onUpload(String str, String str2) {
        getDialogManager().b();
        p2().i(str);
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public void onUploadFail(String str) {
        getDialogManager().b();
        p2().i("");
        toast(getString(R.string.upload_failed));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final void onWindowInsetsCallBack(yg6 yg6Var) {
        yg6Var.getClass();
        WebView webViewM2 = m2();
        if (webViewM2 != null) {
            webViewM2.evaluateJavascript(ric.c(yg6Var.b, "onAppStatusBarHeight(", ")"), new bz0(0));
        }
    }

    public final eo6 p2() {
        eo6 eo6Var = this.s;
        if (eo6Var != null) {
            return eo6Var;
        }
        Intrinsics.h("jsInterface");
        throw null;
    }

    public void r2(Intent intent) {
        intent.getClass();
        this.p = intent.getStringExtra(FileAttachment.KEY_URL);
    }

    public abstract AppToolBar s2();

    @Override // com.jph.takephoto.app.TakePhotoMvpActivity, com.jph.takephoto.app.TakePhoto$TakeResultListener
    public final void takeFail(TResult tResult, String str) {
        toast(str);
        p2().i("");
    }

    @Override // com.jph.takephoto.app.TakePhotoMvpActivity, com.jph.takephoto.app.TakePhoto$TakeResultListener
    public void takeSuccess(TResult tResult) {
        TImage image;
        String compressPath;
        if (tResult == null || (image = tResult.getImage()) == null || (compressPath = image.getCompressPath()) == null || compressPath.length() == 0) {
            return;
        }
        String compressPath2 = tResult.getImage().getCompressPath();
        compressPath2.getClass();
        if (d.k(compressPath2, "gif", false) && tResult.getImage().getSize() > 2097152) {
            SingleToastUtil.showToast(R.string.upload_avatar_gif_big_tip);
        } else {
            getDialogManager().p();
            ((IFileCore) fo2.c(IFileCore.class)).upload(new File(compressPath));
        }
    }

    public void v2() {
        WebView webViewM2 = m2();
        if (webViewM2 != null) {
            webViewM2.getSettings().setCacheMode(-1);
            webViewM2.getSettings().setJavaScriptEnabled(true);
            webViewM2.getSettings().setUseWideViewPort(true);
            webViewM2.getSettings().setTextZoom(100);
            this.s = new eo6(webViewM2, this);
            D2(p2());
            webViewM2.addJavascriptInterface(p2(), "androidJsObj");
            webViewM2.setWebViewClient(new hz0(webViewM2, this));
            webViewM2.setWebChromeClient(new iz0(this, 0));
            webViewM2.getSettings().setUserAgentString(webViewM2.getSettings().getUserAgentString() + "yumengAppAndroid");
        }
    }

    public void x2(WebView webView) {
        webView.getClass();
    }

    @Override // com.wooya.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    public final void M1() {
    }

    public void D2(eo6 eo6Var) {
    }

    @Override // com.wooya.mobile.ui.me.wallet.activity.BaseMvpBillingActivity, com.jph.takephoto.app.TakePhotoMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}