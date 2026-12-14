package com.wooya.mobile.ui.web.activity;

import com.wooya.mobile.R;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.jph.takephoto.model.TImage;
import com.jph.takephoto.model.TResult;
import com.juxiao.androidx.widget.AppToolBar;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.dynamic.DynamicH5ShareData;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.game.DomiModularInfo;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.home.signin.SignInAwardsResultBean;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.IShareCoreClient;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.ui.home.dialog.SignInAwardsDialog;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.wooya.mobile.ui.web.dialog.WebViewStatusDialog;
import com.wooya.mobile.ui.widget.view.DynamicWebview;
import defpackage.arb;
import defpackage.co2;
import defpackage.dp2;
import defpackage.ev2;
import defpackage.fo2;
import defpackage.gu0;
import defpackage.in2;
import defpackage.np2;
import defpackage.ric;
import defpackage.ta7;
import defpackage.tg;
import defpackage.ug;
import defpackage.v46;
import defpackage.wt6;
import defpackage.z8;
import defpackage.zg7;
import defpackage.zk3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.d;

@ev2(ChargePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: currentUid, getCurrentUserId, wallet
 * Key Role Branches:
 *   - L210 [Self vs Other]: if (currentRoomInfo == null || currentRoomInfo.getUid() != currentUid) {
 */
public final class CommonWebViewActivity extends BaseWebViewActivity<v46, ChargePresenter> implements arb {
    public static final /* synthetic */ int S = 0;
    public va A;
    public String C;
    public boolean E;
    public ug L;
    public final ug N;
    public final ug O;
    public final ta7 P;
    public final ta7 Q;
    public final long R;
    public int x;
    public int y;
    public long z;
    public final int B = 5000;
    public long D = -1;
    public int F = gu0.MAX_VALUE;
    public int G = 2097152;
    public int H = 10485760;
    public int I = 7000;
    public boolean J = true;
    public final j8 K = new j8(this, 11);
    public final ta7 M = a.b(new b(this, 1));

    public CommonWebViewActivity() {
        int i = 1;
        this.N = registerForActivityResult(new tg(i), new ez0(this, 6));
        registerForActivityResult(new tg(i), new c(this, 1));
        this.O = registerForActivityResult(new tg(i), new c(this, 2));
        this.P = a.b(new t92(this, 0));
        this.Q = a.b(new t92(this, 1));
        this.R = System.currentTimeMillis();
    }

    public static void b3(Bundle bundle) {
        String string;
        if (bundle != null) {
            oxa.a();
            string = bundle.getString("ACTION_OPEN_END");
        } else {
            string = null;
        }
        oxa.d();
        if (Intrinsics.b(string, "ACTION_OPEN_GAME_PANEL")) {
            RoomEvent event = new RoomEvent(-2L).setEvent(RoomEvent.ROOM_EVENT_OPEN_GAME_DIALOG);
            event.getClass();
            AppFlowBus.postRoomEvent(event);
        }
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity
    public final void A2(WebView webView, String str) {
        webView.getClass();
        va vaVar = this.A;
        if (vaVar != null) {
            vaVar.b.setTitle(str);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity
    public final void D2(eo6 eo6Var) {
        eo6Var.k(this.x);
    }

    @Override // defpackage.v46
    public final void I0(List list) {
        Integer showType;
        ArrayList arrayListX = zk3.x(list);
        for (Object obj : list) {
            DomiModularInfo domiModularInfo = (DomiModularInfo) obj;
            Integer showType2 = domiModularInfo.getShowType();
            if ((showType2 != null && showType2.intValue() == 1) || ((showType = domiModularInfo.getShowType()) != null && showType.intValue() == 3)) {
                arrayListX.add(obj);
            }
        }
        Random.Default r9 = Random.Default;
        r9.getClass();
        Object obj2 = null;
        DomiModularInfo domiModularInfo2 = (DomiModularInfo) (arrayListX.isEmpty() ? null : CollectionsKt.I(r9.nextInt(arrayListX.size()), arrayListX));
        if (domiModularInfo2 != null) {
            String gameMarkStr = domiModularInfo2.getGameMarkStr();
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : this.z;
            List<DomiModularInfo> staticEnableGameConfig = AppGlobalVariable.INSTANCE.getStaticEnableGameConfig();
            if (staticEnableGameConfig == null) {
                return;
            }
            for (Object obj3 : staticEnableGameConfig) {
                if (Intrinsics.b(((DomiModularInfo) obj3).getGameMarkStr(), gameMarkStr)) {
                    obj2 = obj3;
                    break;
                }
            }
            DomiModularInfo domiModularInfo3 = (DomiModularInfo) obj2;
            if (domiModularInfo3 == null) {
                return;
            }
            Integer showType3 = domiModularInfo3.getShowType();
            if ((showType3 != null && showType3.intValue() == 1) || (showType3 != null && showType3.intValue() == 3)) {
                WebViewStatusDialog webViewStatusDialogQ = a6a.q(roomId, domiModularInfo3.getSkipUrl(), domiModularInfo3.getGameMarkStr(), 0.5f);
                a0 supportFragmentManager = getSupportFragmentManager();
                supportFragmentManager.getClass();
                webViewStatusDialogQ.show(supportFragmentManager, "WebViewStatusDialog" + gameMarkStr);
            }
        }
    }

    @Override // defpackage.arb
    public final void N2() {
        if (this.r == null) {
            return;
        }
        ((IShareCore) fo2.c(IShareCore.class)).shareH5(this, this.r);
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity
    public final View S1() {
        va vaVarInflate = va.inflate(getLayoutInflater());
        vaVarInflate.getClass();
        this.A = vaVarInflate;
        View root = vaVarInflate.getRoot();
        root.getClass();
        return root;
    }

    public final void Y2(DynamicH5ShareData dynamicH5ShareData) {
        CoroutineScopeExtKt.launchMain$default((np2) c.a(this), (dp2) null, (Function2) new postDynamic.1(this, dynamicH5ShareData, (in2) null), 1, (Object) null);
    }

    public final void d3(Bundle bundle) {
        CommonWebViewActivity commonWebViewActivity;
        Bundle bundle2;
        long currentUid = ((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid();
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || currentRoomInfo.getUid() != currentUid) { // [ROLE: Self vs Other]
            commonWebViewActivity = this;
            bundle2 = bundle;
        } else {
            RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
            Integer numValueOf = currentRoomInfo2 != null ? Integer.valueOf(currentRoomInfo2.getType()) : null;
            if (numValueOf != null && numValueOf.intValue() == 3) {
                mxa.q(this, ((ChargePresenter) getMvpPresenter()).getCurrentUserId(), 3, (String) null, bundle, 56);
                b3(bundle);
                return;
            }
            commonWebViewActivity = this;
            bundle2 = bundle;
            if (numValueOf != null && numValueOf.intValue() == 8) {
                if (mxa.b()) {
                    mxa.l(commonWebViewActivity);
                    b3(bundle2);
                    return;
                }
            } else if (numValueOf != null && numValueOf.intValue() == 6 && mxa.b()) {
                mxa.l(commonWebViewActivity);
                b3(bundle2);
                return;
            }
        }
        if (uhf.w(commonWebViewActivity, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"})) {
            commonWebViewActivity.l3(bundle2);
        } else {
            commonWebViewActivity.checkPermission(new hb(15, commonWebViewActivity, bundle2), R.string.ask_again, "android.permission.CAMERA", "android.permission.RECORD_AUDIO");
        }
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity
    public final void initiate() {
        zg7 lifecycle = getLifecycle();
        va vaVar = this.A;
        if (vaVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        DynamicWebview dynamicWebview = vaVar.c;
        dynamicWebview.getClass();
        lifecycle.a(dynamicWebview);
        va vaVar2 = this.A;
        if (vaVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        WebView webview = vaVar2.c.getWebview();
        if (webview != null) {
            webview.getSettings().setDomStorageEnabled(true);
            webview.getSettings().setAllowFileAccess(true);
        }
        if (getIntent().getIntExtra("titleType", 0) == 1) {
            va vaVar3 = this.A;
            if (vaVar3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppToolBar appToolBar = vaVar3.b;
            appToolBar.setBackgroundColor(-8435720);
            appToolBar.setLeftImgRes(R.drawable.arrow_left_white);
            appToolBar.setTitleColor(getColor(R.color.white));
            appToolBar.setRightBtnImage(R.drawable.ic_share_white);
            appToolBar.setLineBackgroundColor(-8435720);
        }
        va vaVar4 = this.A;
        if (vaVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        vaVar4.b.setOnBackBtnListener(new u92(this));
        va vaVar5 = this.A;
        if (vaVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        vaVar5.b.setOnRightBtnClickListener(new v92(this));
        IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
        try {
            int i = Build.VERSION.SDK_INT;
            ta7 ta7Var = this.P;
            if (i >= 33) {
                registerReceiver((BroadcastReceiver) ta7Var.getValue(), intentFilter, 2);
            } else {
                registerReceiver((BroadcastReceiver) ta7Var.getValue(), intentFilter);
            }
            this.E = true;
        } catch (Exception unused) {
            this.E = false;
        }
        getSupportFragmentManager().g0("WebViewStatusDialog_RESULT", this, new ez0(this, 7));
        this.L = registerForActivityResult(new sg(0), new c(this, 0));
    }

    @Override // defpackage.v46
    public final void l1(long j) {
        this.z = j;
    }

    public final void l3(Bundle bundle) {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            ReUsedSocketFactory.exitRoom(currentRoomInfo.getRoomId());
            AvRoomDataManager.get().release();
        }
        UserInfo cacheLoginUserInfo = ((IUserCore) fo2.c(IUserCore.class)).getCacheLoginUserInfo();
        if (cacheLoginUserInfo == null || !cacheLoginUserInfo.isRoomOpenFlag()) {
            mxa.q(this, ((ChargePresenter) getMvpPresenter()).getCurrentUserId(), 6, (String) null, bundle, 56);
        } else {
            mxa.q(this, ((ChargePresenter) getMvpPresenter()).getCurrentUserId(), 3, (String) null, bundle, 56);
        }
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity
    public final WebView m2() {
        va vaVar = this.A;
        if (vaVar != null) {
            return vaVar.c.getWebview();
        }
        Intrinsics.h("_binding");
        throw null;
    }

    @Override // com.wooya.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    public final void o1(String str) {
        runOnUiThread(new bw0(this, str, 1));
    }

    @Override // com.jph.takephoto.app.TakePhotoMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity
    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo countryInfo;
        WebView webViewM2;
        if (i == 10001 && i2 == -1 && intent != null && (countryInfo = (CountryInfo) intent.getParcelableExtra("selectedCountry")) != null && (webViewM2 = m2()) != null) {
            webViewM2.evaluateJavascript(ric.h("appFunSelectCountry('", JsonParser.toJson(countryInfo), "')"), new bz0(2));
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity, com.jph.takephoto.app.TakePhotoMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onDestroy() {
        long j = this.R;
        if (j > 0) {
            ta7 ta7Var = this.Q;
            if (!TextUtils.isEmpty((String) ta7Var.getValue())) {
                AppViewModel.Companion.get().updateRoomGamePlayTime(String.valueOf((String) ta7Var.getValue()), System.currentTimeMillis() - j);
            }
        }
        if (Intrinsics.b(BaseUrl.VIP_PRIVILEGE, this.p)) {
            ((IUserCore) fo2.c(IUserCore.class)).updateCurrentUserInfo();
        }
        if (this.E) {
            try {
                unregisterReceiver((BroadcastReceiver) this.P.getValue());
            } catch (Exception e) {
                wt6.F("CommonWebViewActivity", z8.l("unregisterReceiver error: ", e.getMessage()), 707);
            }
            this.E = false;
        }
        va vaVar = this.A;
        if (vaVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        vaVar.c.a();
        super.onDestroy();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public final void onResume() {
        super.onResume();
        if (m2() != null) {
            p2().j();
            if (!this.t || System.currentTimeMillis() - this.u <= this.B) {
                return;
            }
            WebView webViewM2 = m2();
            if (webViewM2 != null) {
                webViewM2.evaluateJavascript(ric.h("onShareCallback(1,'", this.C, "')"), new bz0(2));
            }
            this.t = false;
        }
    }

    @co2(coreClientClass = IShareCoreClient.class)
    public final void onShareH5(String str) {
        this.C = str;
        wt6.F("CommonWebViewActivity", "onShareH5 success", 707);
    }

    @co2(coreClientClass = IShareCoreClient.class)
    public final void onShareH5Cancel(String str) {
        this.C = str;
        this.t = false;
        WebView webViewM2 = m2();
        if (webViewM2 != null) {
            webViewM2.evaluateJavascript(ric.h("onShareCallback(3,'", str, "')"), new bz0(2));
        }
        wt6.F("CommonWebViewActivity", "onShareH5 cancel", 707);
    }

    @co2(coreClientClass = IShareCoreClient.class)
    public final void onShareH5Fail(String str) {
        this.C = str;
        this.t = false;
        WebView webViewM2 = m2();
        if (webViewM2 != null) {
            webViewM2.evaluateJavascript(ric.h("onShareCallback(2,'", str, "')"), new bz0(2));
        }
        wt6.F("CommonWebViewActivity", "onShareH5 fail", 707);
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity
    public final void r2(Intent intent) {
        intent.getClass();
        super.r2(intent);
        this.x = intent.getIntExtra("position", 0) + 1;
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity
    public final AppToolBar s2() {
        va vaVar = this.A;
        if (vaVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = vaVar.b;
        appToolBar.getClass();
        return appToolBar;
    }

    @Override // defpackage.v46
    public final void signInSuccess(SignInAwardsResultBean signInAwardsResultBean) throws IllegalStateException {
        ArrayList awards;
        if (signInAwardsResultBean != null && (awards = signInAwardsResultBean.getAwards()) != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("list", awards instanceof ArrayList ? awards : null);
            bundle.putBoolean("setResult", false);
            SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
            signInAwardsDialog.setArguments(bundle);
            showDialogFragment(signInAwardsDialog);
        }
        WebView webViewM2 = m2();
        if (webViewM2 != null) {
            webViewM2.evaluateJavascript("refreshUserTask()", new bz0(2));
        }
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity, com.jph.takephoto.app.TakePhotoMvpActivity, com.jph.takephoto.app.TakePhoto$TakeResultListener
    public final void takeSuccess(TResult tResult) {
        TImage image;
        String compressPath;
        if (this.J) {
            super.takeSuccess(tResult);
            return;
        }
        if (tResult == null || (image = tResult.getImage()) == null || (compressPath = image.getCompressPath()) == null || compressPath.length() == 0) {
            return;
        }
        String compressPath2 = tResult.getImage().getCompressPath();
        compressPath2.getClass();
        if (d.k(compressPath2, "gif", false)) {
            SingleToastUtil.showToast(R.string.gif_not_supported);
        } else {
            this.N.a(lzb.i0(this, true, compressPath, false, this.H, this.I));
        }
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity
    public final void v2() {
        this.q.post(this.K);
        super.v2();
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity
    public final void x2(WebView webView) {
        webView.getClass();
        va vaVar = this.A;
        if (vaVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        vaVar.a.setProgress(100);
        va vaVar2 = this.A;
        if (vaVar2 != null) {
            CommonViewExtKt.setGone(vaVar2.a);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.ui.web.activity.BaseWebViewActivity, com.wooya.mobile.ui.me.wallet.activity.BaseMvpBillingActivity, com.jph.takephoto.app.TakePhotoMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}