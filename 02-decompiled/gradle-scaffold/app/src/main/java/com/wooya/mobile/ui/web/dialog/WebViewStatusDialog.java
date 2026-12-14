package com.wooya.mobile.ui.web.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.databinding.DataBinderMapperImpl;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.game.DomiModularInfo;
import com.tongdaxing.xchat_core.game.GameCoinBackBean;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.util.codec.Md5Utils;
import com.wooya.mobile.base.fragment.BaseStatusDialogFragment;
import com.wooya.mobile.room.avroom.dialog.game.RoomGameCoinBackDialog;
import com.wooya.mobile.room.avroom.widget.game.LigoGameJsInterface;
import com.wooya.mobile.ui.web.js.ActiveJSInterface;
import defpackage.bz0;
import defpackage.fle;
import defpackage.ub5;
import defpackage.uwd;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import okhttp3.HttpUrl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L85 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() && AvRoomDataManager.get().micUserSize() == 1) {
 */

public final class WebViewStatusDialog extends BaseStatusDialogFragment {
    public boolean e;
    public float g;
    public boolean j;
    public boolean k;
    public v77 m;
    public RoomGameCoinBackDialog n;
    public LigoGameJsInterface o;
    public long p;
    public String c = UiStateKt.toastDefault;
    public String d = UiStateKt.toastDefault;
    public long f = -1;
    public boolean h = true;
    public String i = UiStateKt.toastDefault;
    public String l = UiStateKt.toastDefault;

    public final void S6(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        v77 v77Var = this.m;
        if (v77Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kj2 layoutParams = v77Var.c.getLayoutParams();
        layoutParams.getClass();
        layoutParams.G = str;
        v77 v77Var2 = this.m;
        if (v77Var2 != null) {
            v77Var2.c.requestLayout();
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void T6(boolean z, int i, int i2) {
        if (isAdded() && z && i2 > 0 && this.j && !AvRoomDataManager.get().isEmptyMicUser()) {
            if (AvRoomDataManager.get().isRoomOwner() && AvRoomDataManager.get().micUserSize() == 1) { // [ROLE: Host / Master / Slave]
                return;
            }
            ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
            defaultParam.getClass();
            defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket());
            defaultParam.put("game", this.i);
            defaultParam.put("price", String.valueOf(i2));
            OkHttpManager.Companion.getInstance().doPostRequest(UriProvider.gameGetGamePopConfig(), defaultParam, new HttpRequestCallBack<GameCoinBackBean>() { // from class: com.wooya.mobile.ui.web.dialog.WebViewStatusDialog$gameResultAnimEnd$1
                public final void onSuccess(String str, Object obj) {
                    List giftItems;
                    RoomGameCoinBackDialog roomGameCoinBackDialog;
                    GameCoinBackBean gameCoinBackBean = (GameCoinBackBean) obj;
                    WebViewStatusDialog webViewStatusDialog = this.a;
                    if (!webViewStatusDialog.isAdded() || gameCoinBackBean == null || (giftItems = gameCoinBackBean.getGiftItems()) == null || giftItems.isEmpty()) {
                        return;
                    }
                    RoomGameCoinBackDialog roomGameCoinBackDialog2 = webViewStatusDialog.n;
                    if (roomGameCoinBackDialog2 != null && roomGameCoinBackDialog2.isAdded() && (roomGameCoinBackDialog = webViewStatusDialog.n) != null) {
                        roomGameCoinBackDialog.dismissAllowingStateLoss();
                    }
                    RoomGameCoinBackDialog roomGameCoinBackDialog3 = new RoomGameCoinBackDialog();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("extData", gameCoinBackBean);
                    roomGameCoinBackDialog3.setArguments(bundle);
                    webViewStatusDialog.n = roomGameCoinBackDialog3;
                    roomGameCoinBackDialog3.show(webViewStatusDialog.getChildFragmentManager(), "RoomGameCoinBackDialog");
                }

                public final void onFailure(int i3, String str) {
                }
            });
        }
    }

    public final void U6(String str, String str2, boolean z, boolean z2) {
        if (str.length() == 0) {
            return;
        }
        this.c = str;
        v77 v77Var = this.m;
        if (v77Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        WebView webview = v77Var.c.getWebview();
        if (webview != null) {
            webview.getSettings().setCacheMode(-1);
            webview.getSettings().setDomStorageEnabled(true);
            webview.getSettings().setDatabaseEnabled(true);
            webview.getSettings().setAllowFileAccess(z2 || z);
            webview.getSettings().setAllowFileAccessFromFileURLs(z);
            webview.getSettings().setAllowUniversalAccessFromFileURLs(z);
            if (z2 && !d.r(str, "http", false)) {
                webview.getSettings().setCacheMode(2);
                webview.getSettings().setDomStorageEnabled(false);
            }
            webview.getSettings().setJavaScriptEnabled(true);
            webview.getSettings().setUseWideViewPort(true);
            webview.getSettings().setTextZoom(100);
            if (z2) {
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                LigoGameJsInterface ligoGameJsInterface = new LigoGameJsInterface(contextRequireContext, new WeakReference(this));
                this.o = ligoGameJsInterface;
                ((com.hl.cocos.container.c) ligoGameJsInterface).b = webview;
                ((com.hl.cocos.container.c) ligoGameJsInterface).c = str2;
                ((com.hl.cocos.container.c) ligoGameJsInterface).d = new Function0() { // from class: com.wooya.mobile.ui.web.dialog.b
                    public final Object invoke() {
                        WebViewStatusDialog webViewStatusDialog = this.a;
                        CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(webViewStatusDialog), (dp2) null, new WebViewStatusDialog$loadWebUrl$1$1$1(webViewStatusDialog, null), 1, (Object) null);
                        return Unit.a;
                    }
                };
                webview.addJavascriptInterface(ligoGameJsInterface, "androidJsObj");
                webview.addJavascriptInterface(ligoGameJsInterface, "LigoLiveAndroid");
            } else if (this.h) {
                ActiveJSInterface activeJSInterface = new ActiveJSInterface(new WeakReference(this));
                activeJSInterface.c = this.f;
                webview.addJavascriptInterface(activeJSInterface, "androidJsObj");
                webview.addJavascriptInterface(activeJSInterface, "LigoLiveAndroid");
            } else {
                WeakReference weakReference = new WeakReference(this);
                ub5 ub5Var = new ub5(webview);
                ub5Var.d = weakReference;
                webview.addJavascriptInterface(ub5Var, "androidJsObj");
                getLifecycle().a(ub5Var);
            }
            webview.setWebChromeClient(new WebChromeClient());
            webview.setWebViewClient(new m32(this, 6));
            webview.getSettings().setUserAgentString(webview.getSettings().getUserAgentString() + "yumengAppAndroid");
            webview.loadUrl(str);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        String string = bundle.getString("webUrl", UiStateKt.toastDefault);
        string.getClass();
        this.c = string;
        String string2 = bundle.getString("ratio", UiStateKt.toastDefault);
        string2.getClass();
        this.d = string2;
        this.e = bundle.getBoolean("showLoading", false);
        this.f = bundle.getLong("roomId", -1L);
        this.g = bundle.getFloat("dimAmount", 0.0f);
        this.h = bundle.getBoolean("isGame");
        this.j = bundle.getBoolean("enableGameBackDialog");
        String string3 = bundle.getString("gameId", UiStateKt.toastDefault);
        string3.getClass();
        this.i = string3;
        this.k = bundle.getBoolean("useLocalGameRes", false);
        String string4 = bundle.getString("localGameMark", UiStateKt.toastDefault);
        string4.getClass();
        this.l = string4;
        if (this.i.length() == 0) {
            this.i = this.l;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e7  */
    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment
    public final void initiate() {
        String stringMd5;
        String skipUrl;
        String skipUrl2;
        HttpUrl httpUrlC;
        getViewLifecycleOwner().getLifecycle().a(new fle(this));
        v77 v77Var = this.m;
        if (v77Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        WebView webview = v77Var.c.getWebview();
        if (webview != null) {
            webview.setBackgroundColor(0);
        }
        S6(this.d);
        v77 v77Var2 = this.m;
        if (v77Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        v77Var2.b.setOnClickListener(new View.OnClickListener() { // from class: ele
            public final void onClick(View view) {
                this.a.dismiss();
            }
        });
        getChildFragmentManager().g0("RoomGameCoinBackDialog_RESULT", this, new uwd(this, 21));
        if (!this.k) {
            U6(this.c, null, false, false);
            return;
        }
        String str = this.l;
        if (str.length() == 0) {
            str = this.i;
        }
        DomiModularInfo modularGameConfigByMark = AppGlobalVariable.INSTANCE.getModularGameConfigByMark(str);
        if (modularGameConfigByMark == null) {
            U6(this.c, null, false, false);
            return;
        }
        String strValueOf = String.valueOf(fo2.c(IAuthCore.class).getCurrentUid());
        long j = this.f;
        if (modularGameConfigByMark.isSplice()) {
            stringMd5 = Md5Utils.getStringMd5(strValueOf + this.f);
        } else {
            stringMd5 = UiStateKt.toastDefault;
        }
        String str2 = n0f.h;
        strValueOf.getClass();
        stringMd5.getClass();
        if (modularGameConfigByMark.isSplice() && (skipUrl = modularGameConfigByMark.getSkipUrl()) != null) {
            HttpUrl.k.getClass();
            try {
                httpUrlC = HttpUrl.Companion.c(skipUrl);
            } catch (IllegalArgumentException unused) {
                httpUrlC = null;
            }
            if (httpUrlC != null) {
                HttpUrl.Builder builderF = httpUrlC.f();
                builderF.d("uid");
                builderF.a("uid", strValueOf);
                String strValueOf2 = String.valueOf(j);
                builderF.d("roomId");
                builderF.a("roomId", strValueOf2);
                builderF.d("token");
                builderF.a("token", stringMd5);
                builderF.d("lang");
                builderF.a("lang", str2);
                skipUrl2 = builderF.b().i;
            } else {
                skipUrl2 = modularGameConfigByMark.getSkipUrl();
            }
        } else {
            skipUrl2 = modularGameConfigByMark.getSkipUrl();
        }
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(viewLifecycleOwner), (dp2) null, new WebViewStatusDialog$startLocalGame$1(modularGameConfigByMark, this, skipUrl2, null), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        com.juxiao.androidx.international.utils.a.a(contextRequireContext);
        int i = v77.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        v77 v77VarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.layout_webview_bottom_sheet_local, viewGroup, false, (Object) null);
        v77VarInflateInternal.getClass();
        this.m = v77VarInflateInternal;
        View root = v77VarInflateInternal.getRoot();
        root.getClass();
        return root;
    }

    public final void onDestroyView() {
        if (!TextUtils.isEmpty(this.i) && this.p > 0) {
            AppViewModel.Companion.get().updateRoomGamePlayTime(this.i.toString(), System.currentTimeMillis() - this.p);
        }
        getParentFragmentManager().f0(ep.g(), "WebViewStatusDialog_RESULT");
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        com.juxiao.androidx.international.utils.a.a(contextRequireContext);
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        v77 v77Var = this.m;
        if (v77Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        WebView webview = v77Var.c.getWebview();
        if (webview != null) {
            webview.evaluateJavascript("refreshUserData()", new bz0(4));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -1);
        window.getAttributes().dimAmount = this.g;
    }
}