package com.hl.cocos.container;

import com.wooya.mobile.R;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.hl.cocos.bean.ModularInfo;
import defpackage.h32;
import defpackage.lt1;
import defpackage.y46;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;

public final class CocosRemoteActivity extends Activity {
    public static final /* synthetic */ int k = 0;
    public WebView a;
    public ProgressBar b;
    public com.hl.cocos.bridge.a c;
    public a d;
    public boolean e;
    public String f;
    public Double g;
    public Integer h;
    public int i;
    public final dn2 j = n43.g();

    public final void a(String str, boolean z) {
        if (str == null || StringsKt.K(str)) {
            b(false);
            Log.w("CocosRemoteActivity", "loadUrl skipped, url is blank");
            return;
        }
        WebView webView = this.a;
        if (webView != null) {
            b(true);
            webView.getSettings().setAllowFileAccessFromFileURLs(z);
            webView.getSettings().setAllowUniversalAccessFromFileURLs(z);
            webView.loadUrl(str);
        }
    }

    public final void b(boolean z) {
        ProgressBar progressBar;
        if (isFinishing() || isDestroyed() || (progressBar = this.b) == null) {
            return;
        }
        progressBar.setVisibility(z ? 0 : 8);
    }

    public final void c(FrameLayout frameLayout, WebView webView) {
        Double d = this.g;
        if (d != null) {
            int height = frameLayout.getHeight() - this.i;
            Number numberValueOf = Integer.valueOf(height);
            Number numberValueOf2 = null;
            if (height <= 0) {
                numberValueOf = null;
            }
            int width = webView.getWidth();
            double dDoubleValue = d.doubleValue();
            if (width > 0 && dDoubleValue > 0.0d) {
                int iA = o58.a(((double) width) * dDoubleValue);
                if (numberValueOf != null) {
                    numberValueOf2 = numberValueOf.intValue() > 0 ? numberValueOf : null;
                    if (numberValueOf2 != null) {
                        iA = Math.min(iA, numberValueOf2.intValue());
                    }
                }
                numberValueOf2 = Integer.valueOf(iA);
            }
            if (numberValueOf2 != null) {
                int iIntValue = numberValueOf2.intValue();
                if (webView.getLayoutParams().height != iIntValue) {
                    webView.setLayoutParams(new FrameLayout.LayoutParams(-1, iIntValue, 80));
                }
                this.h = numberValueOf2;
                int iIntValue2 = numberValueOf2.intValue();
                getWindow().setGravity(80);
                getWindow().setLayout(-1, iIntValue2 + this.i);
            }
        }
    }

    public final void onCreate(Bundle bundle) {
        int i;
        WindowManager.LayoutParams attributes;
        CharSequence charSequenceSubstring;
        Application application = getApplication();
        synchronized (ile.class) {
            try {
                i = 1;
                if (!ile.a && application != null) {
                    ile.a = true;
                    if (Build.VERSION.SDK_INT >= 28) {
                        Context applicationContext = application.getApplicationContext();
                        String packageName = applicationContext.getPackageName();
                        int iMyPid = Process.myPid();
                        List runningAppProcesses = ((ActivityManager) applicationContext.getSystemService("activity")).getRunningAppProcesses();
                        if (runningAppProcesses != null) {
                            Iterator it = runningAppProcesses.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    charSequenceSubstring = null;
                                    break;
                                }
                                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) it.next();
                                if (runningAppProcessInfo.pid == iMyPid) {
                                    charSequenceSubstring = runningAppProcessInfo.processName;
                                    break;
                                }
                            }
                        } else {
                            charSequenceSubstring = null;
                            break;
                        }
                        if (!TextUtils.isEmpty(charSequenceSubstring) && !packageName.equals(charSequenceSubstring)) {
                            if (charSequenceSubstring.startsWith(packageName + ":")) {
                                charSequenceSubstring = charSequenceSubstring.substring(packageName.length() + 1);
                            }
                            String lowerCase = charSequenceSubstring.replaceAll("[^A-Za-z0-9_]", "_").toLowerCase(Locale.US);
                            if (TextUtils.isEmpty(lowerCase)) {
                                lowerCase = "remote_web";
                            }
                            WebView.setDataDirectorySuffix(lowerCase);
                            Log.i("WebViewProcessInit", "setDataDirectorySuffix: " + lowerCase);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().getDecorView().setBackgroundColor(0);
        setFinishOnTouchOutside(true);
        Intent intent = getIntent();
        intent.getClass();
        int intExtra = intent.getIntExtra("game_mark", 0);
        ModularInfo modularInfo = new ModularInfo(intExtra != 0 ? Integer.valueOf(intExtra) : null, intent.getStringExtra("game_name"), intent.getStringExtra("icon_url"), intent.getStringExtra("skip_url"), intent.getStringExtra("zip_url"), intent.getStringExtra("zip_md5"), intent.hasExtra("package_size") ? Long.valueOf(intent.getLongExtra("package_size", 0L)) : null, intent.hasExtra("aspect_ratio") ? Double.valueOf(intent.getDoubleExtra("aspect_ratio", 0.0d)) : null, intent.hasExtra("show_type") ? Integer.valueOf(intent.getIntExtra("show_type", 0)) : null, intent.hasExtra("gold_type") ? Integer.valueOf(intent.getIntExtra("gold_type", 0)) : null, intent.getStringExtra("conf"));
        this.f = getIntent().getStringExtra("user_agent");
        this.g = modularInfo.getAspectRatio();
        String gameName = modularInfo.getGameName();
        if (gameName == null) {
            gameName = "Cocos";
        }
        setTitle(gameName.concat(" - remote"));
        this.c = new com.hl.cocos.bridge.a(this);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(0);
        setContentView(frameLayout);
        WebView webView = new WebView(this);
        this.a = webView;
        frameLayout.addView(webView, new FrameLayout.LayoutParams(-1, -1, 80));
        int i2 = (int) (48.0f * getResources().getDisplayMetrics().density);
        ProgressBar progressBar = new ProgressBar(this);
        progressBar.setIndeterminate(true);
        progressBar.setContentDescription(getString(R.string.cocos_loading_game));
        progressBar.setVisibility(8);
        frameLayout.addView(progressBar, new FrameLayout.LayoutParams(i2, i2, 17));
        this.b = progressBar;
        if (Build.VERSION.SDK_INT >= 30 && (attributes = getWindow().getAttributes()) != null) {
            attributes.setFitInsetsTypes(0);
        }
        yvf.h(getWindow(), (Integer) null);
        g32 g32Var = new g32(this, frameLayout, frameLayout.getPaddingBottom(), 0);
        WeakHashMap weakHashMap = sae.a;
        jae.c(frameLayout, g32Var);
        if (frameLayout.isAttachedToWindow()) {
            frameLayout.requestApplyInsets();
        } else {
            frameLayout.addOnAttachStateChangeListener(new lt1(frameLayout, i));
        }
        Double aspectRatio = modularInfo.getAspectRatio();
        webView.setBackgroundColor(0);
        if ((aspectRatio != null ? aspectRatio.doubleValue() : 0.0d) > 0.0d) {
            if (!webView.isLaidOut() || webView.isLayoutRequested()) {
                webView.addOnLayoutChangeListener(new h32(this, frameLayout, webView));
            } else {
                c(frameLayout, webView);
            }
        }
        String conf = modularInfo.getConf();
        com.hl.cocos.bridge.a aVar = this.c;
        if (aVar != null) {
            this.d = new a(this, aVar);
        }
        ls1.U(webView, new n32(this.f, false, this.d, conf, new Function0<Unit>() { // from class: com.hl.cocos.container.CocosRemoteActivity$initWebView$2
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m٣٧١invoke();
                return Unit.a;
            }

            public final void m٣٧١invoke() {
                this.this$0.finish();
            }
        }, new Function0<Boolean>() { // from class: com.hl.cocos.container.CocosRemoteActivity$initWebView$3
            {
                super(0);
            }

            public final Boolean m٣٧٢invoke() {
                return Boolean.valueOf(this.this$0.e);
            }
        }, new Function0<Unit>() { // from class: com.hl.cocos.container.CocosRemoteActivity$initWebView$4
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m٣٧٣invoke();
                return Unit.a;
            }

            public final void m٣٧٣invoke() {
                this.this$0.e = true;
            }
        }, "CocosRemoteActivity", new CocosRemoteActivity$initWebView$5(this), 128));
        sxe.I(this.j, (CoroutineContext) null, (CoroutineStart) null, new CocosRemoteActivity$loadGame$1(modularInfo, this, null), 3);
    }

    public final void onDestroy() {
        WebView webView;
        this.e = true;
        this.b = null;
        WebView webView2 = this.a;
        if (webView2 != null) {
            a aVar = this.d;
            if (aVar != null && (webView = aVar.b) != null) {
                webView.evaluateJavascript("closeCocosWin()", (ValueCallback) null);
            }
            webView2.stopLoading();
            webView2.setWebChromeClient((WebChromeClient) null);
            webView2.setWebViewClient(new WebViewClient());
            ViewGroup parent = webView2.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(webView2);
            }
            webView2.removeAllViews();
            webView2.destroy();
        }
        com.hl.cocos.bridge.a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.d = null;
            try {
                y46 y46Var = aVar2.c;
                if (y46Var != null) {
                    y46Var.z(aVar2.e);
                }
            } catch (RemoteException e) {
                Log.w("CocosRemoteBridge", "unregisterCallback ignored", e);
            }
            try {
                aVar2.a.unbindService(aVar2.f);
            } catch (IllegalArgumentException e2) {
                Log.w("CocosRemoteBridge", "unbind CocosMainProcessBridgeService ignored", e2);
            }
        }
        this.c = null;
        this.d = null;
        n43.o(this.j, (CancellationException) null);
        this.a = null;
        super.onDestroy();
    }

    public final void onPause() {
        WebView webView = this.a;
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
    }

    public final void onResume() {
        super.onResume();
        WebView webView = this.a;
        if (webView != null) {
            webView.onResume();
        }
    }
}