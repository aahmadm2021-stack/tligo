package com.hl.cocos.container;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

public final class CocosWebViewGameDialog extends AppCompatDialogFragment {
    public static final b i = new b();
    public String a = "";
    public c b;
    public WebView c;
    public String d;
    public String e;
    public boolean f;
    public String g;
    public boolean h;

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        View viewInflate = window != null ? layoutInflater.inflate(R.layout.layout_webview_bottom_sheet, window.findViewById(R.id.content), false) : layoutInflater.inflate(R.layout.layout_webview_bottom_sheet, viewGroup, false);
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.getAttributes().dimAmount = 0.0f;
            window.setLayout(-1, -1);
        }
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        return viewInflate;
    }

    public final void onDestroyView() {
        WebView webView;
        super.onDestroyView();
        this.h = true;
        WebView webView2 = this.c;
        if (webView2 != null) {
            c cVar = this.b;
            if (cVar != null && (webView = cVar.b) != null) {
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
        this.c = null;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
    }

    public final void onStart() {
        Window window;
        WindowManager.LayoutParams attributes;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30 && (attributes = window.getAttributes()) != null) {
            attributes.setFitInsetsTypes(0);
        }
        yvf.h(window, (Integer) null);
        FrameLayout decorView = window.getDecorView();
        FrameLayout frameLayout = decorView instanceof FrameLayout ? decorView : null;
        if (frameLayout != null) {
            xy0 xy0Var = new xy0(frameLayout, 21);
            WeakHashMap weakHashMap = sae.a;
            jae.c(frameLayout, xy0Var);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        WebView webViewFindViewById = view.findViewById(R.id.webview);
        this.c = webViewFindViewById;
        webViewFindViewById.getClass();
        webViewFindViewById.setBackgroundColor(0);
        view.findViewById(R.id.cl_bg_web).setOnClickListener(new View.OnClickListener() { // from class: l32
            public final void onClick(View view2) {
                this.a.dismissAllowingStateLoss();
            }
        });
        String str = this.d;
        WebView webView = this.c;
        webView.getClass();
        webView.setBackgroundColor(0);
        Log.d("CocosWebViewGameDialog", "setRatio: ratio=" + str);
        if (str == null || StringsKt.K(str)) {
            kj2 layoutParams = webView.getLayoutParams();
            layoutParams.getClass();
            kj2 kj2Var = layoutParams;
            ((ViewGroup.MarginLayoutParams) kj2Var).height = -1;
            ((ViewGroup.MarginLayoutParams) kj2Var).width = -1;
            webView.setLayoutParams(kj2Var);
        } else {
            kj2 layoutParams2 = webView.getLayoutParams();
            layoutParams2.getClass();
            kj2 kj2Var2 = layoutParams2;
            kj2Var2.G = str;
            webView.setLayoutParams(kj2Var2);
        }
        WebView webView2 = this.c;
        webView2.getClass();
        c cVar = this.b;
        this.b = cVar;
        ls1.U(webView2, new n32(this.a, this.f, cVar, this.g, new Function0<Unit>() { // from class: com.hl.cocos.container.CocosWebViewGameDialog$initWebView$1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m٣٧٤invoke();
                return Unit.a;
            }

            public final void m٣٧٤invoke() {
                this.this$0.dismissAllowingStateLoss();
            }
        }, new Function0<Boolean>() { // from class: com.hl.cocos.container.CocosWebViewGameDialog$initWebView$2
            {
                super(0);
            }

            public final Boolean m٣٧٥invoke() {
                return Boolean.valueOf(this.this$0.h);
            }
        }, new Function0<Unit>() { // from class: com.hl.cocos.container.CocosWebViewGameDialog$initWebView$3
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m٣٧٦invoke();
                return Unit.a;
            }

            public final void m٣٧٦invoke() {
                this.this$0.h = true;
            }
        }, "CocosWebViewGameDialog", (Function1) null, 640));
        WebView webView3 = this.c;
        if (webView3 != null) {
            String str2 = this.e;
            if (str2 == null) {
                str2 = "";
            }
            webView3.loadUrl(str2);
        }
    }
}