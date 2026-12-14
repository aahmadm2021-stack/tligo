package com.wooya.mobile.ui.me.wallet.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.common.GoogleApiAvailability;
import com.hule.core.billing.manager.a;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.ui.me.wallet.presenter.PayPresenter;
import defpackage.bz;
import defpackage.dp2;
import defpackage.in2;
import defpackage.jm3;
import defpackage.l37;
import defpackage.n0f;
import defpackage.np2;
import defpackage.r21;
import defpackage.ric;
import defpackage.v46;
import defpackage.wt6;
import defpackage.z8;
import defpackage.zk3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONObject;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId, wallet, wallet_on_purchases_error, wallet_on_purchases
 */

public abstract class BaseMvpBillingActivity<V extends v46, P extends PayPresenter<V>> extends TakePhotoMvpActivity<V, P> implements v46, r21, l37 {
    public static final /* synthetic */ int o = 0;
    public ChargeItemInfo c;
    public boolean d;
    public final Stack e = new Stack();
    public final HashSet f = new HashSet();
    public final HashMap g = new HashMap();
    public a h;
    public Object i;
    public String j;
    public int k;
    public kp9 l;
    public boolean m;
    public boolean n;

    public BaseMvpBillingActivity() {
        new jw0();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    public static String d1(BaseMvpBillingActivity baseMvpBillingActivity, boolean z, Object obj, String str, String str2, int i) {
        String json;
        if ((i & 2) != 0) {
            obj = null;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str3 = null;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            str4 = null;
        }
        baseMvpBillingActivity.getClass();
        if (obj != null) {
            if (obj instanceof String) {
                json = (String) obj;
                String string = StringsKt.b0(json).toString();
                if (!d.r(string, "{", false) && !d.r(string, "[", false)) {
                    json = JsonParser.toJson(obj);
                }
            } else {
                json = JsonParser.toJson(obj);
            }
            if (json != null && !StringsKt.K(json) && !json.equals("null")) {
                return json;
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("success", z);
        Object obj2 = str3;
        if (str3 == null) {
            obj2 = JSONObject.NULL;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("message", obj2);
        Object obj3 = str4;
        if (str4 == null) {
            obj3 = JSONObject.NULL;
        }
        String string2 = jSONObjectPut2.put("error", obj3).toString();
        string2.getClass();
        return string2;
    }

    public final void B1(String str, Purchase purchase) {
        String str2 = (String) (this.h != null ? purchase.b() : purchase.d()).get(0);
        String strA = purchase.a();
        if (strA != null && strA.length() > 0) {
            DemoCache.removeOrderNum(getMvpPresenter().getCurrentUserId(), str2);
            this.g.remove(str2);
        }
        HashSet hashSet = this.f;
        if (hashSet.contains(str2)) {
            hashSet.remove(str2);
        } else {
            G1();
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            appGlobalVariable.addUserTag(appGlobalVariable.getEVENT_TAG_RECHARGE());
            toast(getString(R.string.pay_success));
        }
        u1();
        if (str == null || str.length() == 0) {
            n0f.v(this, "wallet_on_purchases_error");
            FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
            o1(d1(this, false, null, null, "purchases error, onAcknowledge token is empty", 6));
            wt6.Y("BillingLoggerImpl", "onConsumeOrAcknowledgeFinished --> pay error.", 706);
            toast(getString(R.string.pay_exception));
            return;
        }
        n0f.v(this, "wallet_on_purchases");
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases");
        kp9 kp9Var = this.l;
        if (kp9Var != null) {
            ChargeItemInfo chargeItemInfo = this.c;
            n0f.w(this, String.valueOf(chargeItemInfo != null ? chargeItemInfo.getMoney() : 0.0d), kp9Var.d(), kp9Var.f());
        }
        BranchTrackManager.completePurchase(this.l, this.c);
        wt6.Y("BillingLoggerImpl", "onConsumeOrAcknowledgeFinished --> SUCCESS.", 706);
        o1(d1(this, true, this.i, this.j, null, 8));
        this.i = null;
        this.j = null;
        M1();
    }

    @Override // defpackage.r21
    public final void D1(s21 s21Var) {
        s21Var.getClass();
        wt6.Y("BillingLoggerImpl", zk3.i(s21Var.b(), "billingManagerDelegateClientSetupFinishedState --> responseCode : ", " ; error msg : ", s21Var.a()), 706);
    }

    @Override // defpackage.l37
    public final void J6(int i, String str) {
        n0f.v(this, "wallet_on_purchases_error");
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
        StringBuilder sb = new StringBuilder("payError --> errorCode : ");
        sb.append(i);
        wt6.Y("BillingLoggerImpl", ric.n(sb, " ; errorMsg : ", str, FileAttachment.KEY_DOT), 706);
        o1(d1(this, false, null, null, str, 6));
        toast(R.string.pay_exception);
    }

    public final void L1(sg9 sg9Var) {
        String str = this.h != null ? (String) sg9Var.b().d().get(0) : (String) sg9Var.b().b().get(0);
        HashMap map = this.g;
        CharSequence charSequence = (CharSequence) map.get(str);
        if (charSequence != null && charSequence.length() != 0) {
            Q1(sg9Var, (String) map.get(str));
            return;
        }
        wt6.Y("BillingLoggerImpl", z8.l("checkNoConsumeGoogleOrder --> ", sg9Var.b().a()), 706);
        P mvpPresenter = getMvpPresenter();
        String strA = sg9Var.b().a();
        long currentUserId = getMvpPresenter().getCurrentUserId();
        str.getClass();
        mvpPresenter.a(sg9Var, strA, currentUserId, str, this.k, "inapp");
    }

    @Override // defpackage.v46
    public final void M0(String str, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        this.d = false;
        wt6.K("BillingLoggerImpl", "generateOrderResultSuccess --> 后台下单成功 订单 = " + str + " rechargeType = " + this.k, 706);
        if (str != null && str.length() != 0) {
            a aVar = this.h;
            if (aVar != null) {
                aVar.i(str3, str2, str, this);
                return;
            }
            return;
        }
        n0f.v(this, "wallet_on_purchases_error");
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
        o1(d1(this, false, null, null, "generator order error, orderNum is empty", 6));
        wt6.Y("BillingLoggerImpl", "generateOrderResultSuccess --> orderNum is null or empty.", 706);
        toast(getString(R.string.pay_exception));
    }

    @Override // defpackage.r21
    public final void O2(String str, s21 s21Var, Purchase purchase) {
        s21Var.getClass();
        purchase.getClass();
        StringBuilder sbR = z8.r("billingManagerDelegateOnConsumeFinished >> ResponseCode : ", s21Var.b(), " ; token : ", str, " ; Purchase : ");
        sbR.append(purchase);
        sbR.append(FileAttachment.KEY_DOT);
        wt6.Y("BillingLoggerImpl", sbR.toString(), 706);
        if (s21Var.b() == 0) {
            B1(str, purchase);
        } else {
            u1();
        }
    }

    public final void P1() {
        wt6.Y("BillingLoggerImpl", "开始调用谷歌充值", 706);
        int iIsGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this);
        if (iIsGooglePlayServicesAvailable == 0) {
            if (this.c == null) {
                wt6.Y("BillingLoggerImpl", "startGooglePay --> launch google service, but current rechargeItem is null or empty.", 706);
                return;
            }
            a aVar = this.h;
            if (aVar != null) {
                aVar.h("inapp", false);
                return;
            }
            return;
        }
        if (iIsGooglePlayServicesAvailable == 9) {
            toast(R.string.google_play_service_not_available);
            return;
        }
        n0f.v(this, "wallet_on_purchases_error");
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
        o1(d1(this, false, null, null, "start google play error, isGooglePlayServicesAvailable error", 6));
        wt6.Y("BillingLoggerImpl", "startGooglePay --> servicesAvailable : " + iIsGooglePlayServicesAvailable + FileAttachment.KEY_DOT, 706);
        toast(R.string.pay_exception);
    }

    public final void Q1(sg9 sg9Var, String str) {
        String str2 = (str == null || str.length() == 0) ? "" : str;
        int iC = sg9Var.b().c();
        jm3 dialogManager = getDialogManager();
        bz bzVar = dialogManager.a;
        if (bzVar != null ? bzVar.isShowing() : false) {
            dialogManager = null;
        }
        if (dialogManager != null) {
            dialogManager.q(getString(R.string.order_check), false);
        }
        int i = this.k;
        String strA = sg9Var.b().a();
        StringBuilder sbR = z8.r("订单校验 rechargeType = ", i, " orderNum = ", str, " googleOrderId = ");
        sbR.append(strA);
        sbR.append(" purchaseState : ");
        sbR.append(iC);
        sbR.append(FileAttachment.KEY_DOT);
        wt6.Y("BillingLoggerImpl", sbR.toString(), 706);
        if (iC != 0) {
            if (iC == 1) {
                wt6.Y("BillingLoggerImpl", "verifyOrder --> PURCHASED.", 706);
                getMvpPresenter().b(str2, sg9Var, this.k);
                return;
            } else if (iC != 2) {
                return;
            }
        }
        wt6.Y("BillingLoggerImpl", ric.h("verifyOrder --> ", iC == 0 ? "UNSPECIFIED_STATE" : "PENDING", FileAttachment.KEY_DOT), 706);
        CoroutineScopeExtKt.launchMain$default((AppCompatActivity) this, (dp2) null, (Function2) new processOrderPurchaseState.1(this, sg9Var, (in2) null), 1, (Object) null);
    }

    @Override // defpackage.v46
    public final void Q2(sg9 sg9Var, String str) {
        sg9Var.getClass();
        Q1(sg9Var, str);
    }

    @Override // defpackage.l37
    public final void W5() {
        o1(d1(this, false, null, null, getString(R.string.consume_failue), 6));
        toast(R.string.consume_failue);
    }

    public final void X0(sg9 sg9Var) {
        wt6.Y("BillingLoggerImpl", gs7.i(sg9Var.a(), "addCheckErrorOrder --> orderId : ", sg9Var.b().a(), " ; checkCount : ", FileAttachment.KEY_DOT), 706);
        sg9Var.d(sg9Var.a() - 1);
        if (sg9Var.a() <= 0) {
            wt6.Y("BillingLoggerImpl", ric.h("addCheckErrorOrder --> order check error, orderID : ", sg9Var.b().a(), FileAttachment.KEY_DOT), 706);
        } else {
            wt6.Y("BillingLoggerImpl", gs7.i(sg9Var.a(), "addCheckErrorOrder --> changed orderId : ", sg9Var.b().a(), " ; checkCount : ", FileAttachment.KEY_DOT), 706);
            this.e.add(sg9Var);
        }
    }

    public boolean b1() {
        return true;
    }

    @Override // defpackage.r21
    public final void f0(String str, s21 s21Var, Purchase purchase) {
        s21Var.getClass();
        purchase.getClass();
        StringBuilder sbR = z8.r("billingManagerDelegateOnAcknowledgeFinished >> ResponseCode : ", s21Var.b(), " ; token : ", str, " ; Purchase : ");
        sbR.append(purchase);
        sbR.append(FileAttachment.KEY_DOT);
        wt6.Y("BillingLoggerImpl", sbR.toString(), 706);
        B1(str, purchase);
    }

    @Override // defpackage.v46
    public final void f2(sg9 sg9Var, String str) {
        BaseMvpBillingActivity<V, P> baseMvpBillingActivity;
        sg9Var.getClass();
        if (NetworkUtils.isNetworkAvailable(this)) {
            toast(str);
            wt6.F("BillingLoggerImpl", "checkOrderResultFail " + str, 706);
            baseMvpBillingActivity = this;
            baseMvpBillingActivity.o1(d1(baseMvpBillingActivity, false, null, null, str, 6));
        } else {
            baseMvpBillingActivity = this;
            baseMvpBillingActivity.X0(sg9Var);
        }
        baseMvpBillingActivity.u1();
    }

    @Override // defpackage.l37
    public final void h3() {
        o1(d1(this, false, null, null, getString(R.string.google_play_service_not_available), 6));
        toast(R.string.google_play_service_not_available);
    }

    @Override // defpackage.v46
    public final void i3(sg9 sg9Var, String str, Object obj) {
        sg9Var.getClass();
        this.i = obj;
        this.j = str;
        Purchase purchaseB = sg9Var.b();
        String str2 = (String) (this.h != null ? purchaseB.b() : purchaseB.d()).get(0);
        String strA = purchaseB.a();
        if (strA != null && strA.length() > 0) {
            DemoCache.removeOrderNum(getMvpPresenter().getCurrentUserId(), str2);
            this.g.remove(str2);
        }
        boolean zEquals = "inapp".equals(sg9Var.c());
        a aVar = this.h;
        if (zEquals) {
            if (aVar != null) {
                Purchase purchaseB2 = sg9Var.b();
                purchaseB2.getClass();
                aVar.b(purchaseB2);
                return;
            }
            return;
        }
        if (aVar != null) {
            Purchase purchaseB3 = sg9Var.b();
            purchaseB3.getClass();
            aVar.a(purchaseB3);
        }
    }

    @Override // defpackage.v46
    public final void j1(String str) {
        this.d = false;
        o1(d1(this, false, null, null, str, 6));
        SingleToastUtil.showToast(str);
    }

    @Override // defpackage.r21
    public final void j2(List list, boolean z) {
        Stack stack;
        list.getClass();
        wt6.Y("BillingLoggerImpl", "billingManagerDelegateOnPurchasesUpdated --> 购买成功后回调", 706);
        wt6.Y("BillingLoggerImpl", "onPurchasesInAppUpdated --> checkOrderCache : " + z + " ; purchases : " + list.size(), 706);
        if (!z) {
            ChargeItemInfo chargeItemInfo = this.c;
            String chargeProdId = chargeItemInfo != null ? chargeItemInfo.getChargeProdId() : null;
            if (chargeProdId == null || chargeProdId.length() == 0) {
                n0f.v(this, "wallet_on_purchases_error");
                FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
                o1(d1(this, false, null, null, "purchases error, product info error!", 6));
                wt6.Y("BillingLoggerImpl", "onPurchasesInAppUpdated --> pay error.", 706);
                toast(R.string.pay_exception);
                return;
            }
            if (this.d) {
                wt6.Y("BillingLoggerImpl", "generateOrder --> _isRecharging : true.", 706);
                return;
            }
            try {
                this.d = true;
                jm3 dialogManager = getDialogManager();
                bz bzVar = dialogManager.a;
                jm3 jm3Var = bzVar != null ? bzVar.isShowing() : false ? null : dialogManager;
                if (jm3Var != null) {
                    jm3Var.q(getString(R.string.waiting_text), false);
                }
                getMvpPresenter().c(this.k, chargeProdId, "inapp");
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            stack = this.e;
            if (!zHasNext) {
                break;
            }
            Purchase purchase = (Purchase) it.next();
            wt6.Y("BillingLoggerImpl", "add order cache.", 706);
            Iterator it2 = stack.iterator();
            it2.getClass();
            while (true) {
                if (!it2.hasNext()) {
                    sg9 sg9Var = new sg9(purchase);
                    String str = this.h != null ? (String) sg9Var.b().d().get(0) : (String) sg9Var.b().b().get(0);
                    sg9Var.e("inapp");
                    stack.add(sg9Var);
                    ChargeItemInfo chargeItemInfo2 = this.c;
                    if (chargeItemInfo2 != null && Intrinsics.b(chargeItemInfo2.getChargeProdId(), str)) {
                        break;
                    }
                    this.f.add(str);
                    break;
                }
                if (Intrinsics.b(((sg9) it2.next()).b().a(), purchase.a())) {
                    wt6.Y("BillingLoggerImpl", "addOrderCache --> isAdd state is true.", 706);
                    break;
                }
            }
        }
        if (stack.isEmpty()) {
            getDialogManager().b();
            return;
        }
        Object objPop = stack.pop();
        objPop.getClass();
        L1((sg9) objPop);
    }

    @Override // com.jph.takephoto.app.TakePhotoMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.k = intent.getIntExtra("RECHARGE_TYPE", 0);
        this.n = intent.getBooleanExtra("RECHARGE_REFRESH", false);
        if (b1()) {
            s1();
        }
    }

    @Override // defpackage.l37
    public final void p1(String str, kp9 kp9Var) {
        this.l = kp9Var;
        if (str == null || str.length() == 0) {
            wt6.Y("BillingLoggerImpl", "paySuccess --> orderId is null or empty.", 706);
            return;
        }
        wt6.Y("BillingLoggerImpl", z8.m("paySuccess --> orderId is valid, save order number. ", kp9Var.d(), StringUtils.SPACE, str), 706);
        DemoCache.saveOrderNumber(getMvpPresenter().getCurrentUserId(), kp9Var.d(), str);
        this.g.put(kp9Var.d(), str);
    }

    public final void s1() {
        CoroutineScopeExtKt.launchMain$default((np2) c.a(this), (dp2) null, (Function2) new initBillingManager.1(this, (in2) null), 1, (Object) null);
    }

    public final void u1() {
        Stack stack = this.e;
        if (stack.isEmpty()) {
            runOnUiThread(new i6(this, 20));
            return;
        }
        Object objPop = stack.pop();
        objPop.getClass();
        L1((sg9) objPop);
    }

    @Override // defpackage.v46
    public final void y5(sg9 sg9Var) {
        if (sg9Var == null) {
            return;
        }
        boolean zEquals = "inapp".equals(sg9Var.c());
        a aVar = this.h;
        if (zEquals) {
            if (aVar != null) {
                Purchase purchaseB = sg9Var.b();
                purchaseB.getClass();
                aVar.b(purchaseB);
                return;
            }
            return;
        }
        if (aVar != null) {
            Purchase purchaseB2 = sg9Var.b();
            purchaseB2.getClass();
            aVar.a(purchaseB2);
        }
    }

    public void G1() {
    }

    public void M1() {
    }

    @Override // defpackage.r21
    public /* bridge */ void Q4() {
    }

    @Override // defpackage.r21
    public final /* bridge */ void a6(String str) {
    }

    public void o1(String str) {
    }

    @Override // com.jph.takephoto.app.TakePhotoMvpActivity, com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}