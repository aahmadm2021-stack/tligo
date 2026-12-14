package com.wooya.mobile.ui.wallet.activity;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.common.GoogleApiAvailability;
import com.hule.core.billing.manager.a;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.ui.me.wallet.presenter.PayPresenter;
import defpackage.gs7;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import v46;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId, wallet, wallet_on_purchases, wallet_on_purchases_error
 */

public abstract class BaseMvpBillingDialogFragment<V extends v46, P extends PayPresenter<V>> extends BaseMvpDialogFragment<V, P> implements v46, r21, l37 {
    public ChargeItemInfo i;
    public boolean j;
    public final Stack k = new Stack();
    public final HashSet l = new HashSet();
    public final HashMap m = new HashMap();
    public a n;
    public int o;
    public kp9 p;
    public boolean q;
    public boolean r;

    public final void D1(s21 s21Var) {
        s21Var.getClass();
        wt6.Y("BillingLoggerImpl", zk3.i(s21Var.a, "billingManagerDelegateClientSetupFinishedState --> responseCode : ", " ; error msg : ", s21Var.c), new long[]{706});
    }

    public final void J6(int i, String str) {
        c7();
        wt6.Y("BillingLoggerImpl", "payError --> errorCode : " + i + " ; errorMsg : " + str + ".", new long[]{706});
        SingleToastUtil.showToast(R.string.pay_exception, 0);
    }

    public final void M0(String str, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        this.j = false;
        wt6.K("BillingLoggerImpl", "generateOrderResultSuccess --> 后台下单成功 订单 = " + str + " rechargeType = " + this.o, new long[]{706});
        if (str == null || str.length() == 0) {
            c7();
            wt6.Y("BillingLoggerImpl", "generateOrderResultSuccess --> orderNum is null or empty.", new long[]{706});
            SingleToastUtil.showToast(R.string.pay_exception, 0);
        } else {
            if (getContext() == null) {
                wt6.Y("BillingLoggerImpl", "generateOrderResultSuccess ignored because fragment is detached.", new long[]{706});
                return;
            }
            a aVar = this.n;
            if (aVar != null) {
                aVar.i(str3, str2, str, this);
            }
        }
    }

    public final void O2(String str, s21 s21Var, Purchase purchase) {
        s21Var.getClass();
        purchase.getClass();
        StringBuilder sbR = z8.r("billingManagerDelegateOnConsumeFinished >> ResponseCode : ", s21Var.a, " ; token : ", str, " ; Purchase : ");
        sbR.append(purchase);
        sbR.append(".");
        wt6.Y("BillingLoggerImpl", sbR.toString(), new long[]{706});
        if (s21Var.a == 0) {
            X6(str, purchase);
        } else {
            W6();
        }
    }

    public final void Q2(sg9 sg9Var, String str) {
        sg9Var.getClass();
        d7(sg9Var, str);
    }

    public final void U6(sg9 sg9Var) {
        wt6.Y("BillingLoggerImpl", gs7.i(sg9Var.a, "addCheckErrorOrder --> orderId : ", sg9Var.c.a(), " ; checkCount : ", "."), new long[]{706});
        int i = sg9Var.a - 1;
        sg9Var.a = i;
        Purchase purchase = sg9Var.c;
        if (i <= 0) {
            wt6.Y("BillingLoggerImpl", ric.h("addCheckErrorOrder --> order check error, orderID : ", purchase.a(), "."), new long[]{706});
        } else {
            wt6.Y("BillingLoggerImpl", gs7.i(sg9Var.a, "addCheckErrorOrder --> changed orderId : ", purchase.a(), " ; checkCount : ", "."), new long[]{706});
            this.k.add(sg9Var);
        }
    }

    public final PayPresenter V6() {
        PayPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            return mvpPresenter;
        }
        l10.n("Required value was null.");
        return null;
    }

    public final void W5() {
        SingleToastUtil.showToast(R.string.consume_failue, 0);
    }

    public final void W6() {
        Stack stack = this.k;
        if (!stack.isEmpty()) {
            Object objPop = stack.pop();
            objPop.getClass();
            Y6((sg9) objPop);
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.runOnUiThread(new i6(this, 21));
            }
        }
    }

    public final void X6(String str, Purchase purchase) {
        String str2 = (String) (this.n != null ? purchase.e() : purchase.e()).get(0);
        String strA = purchase.a();
        if (strA != null && strA.length() > 0) {
            DemoCache.removeOrderNum(V6().getCurrentUserId(), str2);
            this.m.remove(str2);
        }
        HashSet hashSet = this.l;
        if (hashSet.contains(str2)) {
            hashSet.remove(str2);
        } else {
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            appGlobalVariable.addUserTag(appGlobalVariable.getEVENT_TAG_RECHARGE());
            SingleToastUtil.showToast(R.string.pay_success, 0);
        }
        W6();
        if (str == null || str.length() == 0) {
            c7();
            wt6.Y("BillingLoggerImpl", "onConsumeOrAcknowledgeFinished --> pay error.", new long[]{706});
            SingleToastUtil.showToast(R.string.pay_exception, 0);
            return;
        }
        Context context = getContext();
        if (context == null) {
            context = this.a;
        }
        if (context != null) {
            n0f.v(context, "wallet_on_purchases");
        }
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases");
        Context context2 = getContext();
        if (context2 == null) {
            context2 = this.a;
        }
        kp9 kp9Var = this.p;
        if (kp9Var != null && context2 != null) {
            ChargeItemInfo chargeItemInfo = this.i;
            n0f.w(context2, String.valueOf(chargeItemInfo != null ? chargeItemInfo.getMoney() : 0.0d), kp9Var.b, kp9Var.f);
        }
        BranchTrackManager.completePurchase(this.p, this.i);
        wt6.Y("BillingLoggerImpl", "onConsumeOrAcknowledgeFinished --> SUCCESS.", new long[]{706});
        Z6();
    }

    public final void Y6(sg9 sg9Var) {
        String str = this.n != null ? (String) sg9Var.c.e().get(0) : (String) sg9Var.c.e().get(0);
        HashMap map = this.m;
        CharSequence charSequence = (CharSequence) map.get(str);
        if (charSequence != null && charSequence.length() != 0) {
            d7(sg9Var, (String) map.get(str));
            return;
        }
        wt6.Y("BillingLoggerImpl", z8.l("checkNoConsumeGoogleOrder --> ", sg9Var.c.a()), new long[]{706});
        PayPresenter payPresenterV6 = V6();
        String strA = sg9Var.c.a();
        long currentUserId = V6().getCurrentUserId();
        str.getClass();
        payPresenterV6.a(sg9Var, strA, currentUserId, str, this.o, "inapp");
    }

    public final void a7(int i) {
        String string;
        jm3 dialogManager;
        Context context = getContext();
        if (context == null) {
            context = this.a;
        }
        if (context == null || (string = context.getString(i)) == null || (dialogManager = getDialogManager()) == null) {
            return;
        }
        bz bzVar = dialogManager.a;
        if (bzVar != null ? bzVar.isShowing() : false) {
            dialogManager = null;
        }
        if (dialogManager != null) {
            dialogManager.q(string, false);
        }
    }

    public final void b7() {
        Context context = getContext();
        if (context == null) {
            wt6.Y("BillingLoggerImpl", "startGooglePay ignored because fragment is detached.", new long[]{706});
            return;
        }
        wt6.Y("BillingLoggerImpl", "开始调用谷歌充值", new long[]{706});
        int iIsGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context);
        if (iIsGooglePlayServicesAvailable == 0) {
            if (this.i == null) {
                wt6.Y("BillingLoggerImpl", "startGooglePay --> launch google service, but current rechargeItem is null or empty.", new long[]{706});
                return;
            }
            a aVar = this.n;
            if (aVar != null) {
                aVar.h("inapp", false);
                return;
            }
            return;
        }
        if (iIsGooglePlayServicesAvailable == 9) {
            SingleToastUtil.showToast(R.string.google_play_service_not_available, 0);
            return;
        }
        c7();
        wt6.Y("BillingLoggerImpl", "startGooglePay --> servicesAvailable : " + iIsGooglePlayServicesAvailable + ".", new long[]{706});
        SingleToastUtil.showToast(R.string.pay_exception, 0);
    }

    public final void c1(sg9 sg9Var) {
        sg9Var.getClass();
        Purchase purchase = sg9Var.c;
        String str = (String) (this.n != null ? purchase.e() : purchase.e()).get(0);
        String strA = purchase.a();
        if (strA != null && strA.length() > 0) {
            DemoCache.removeOrderNum(V6().getCurrentUserId(), str);
            this.m.remove(str);
        }
        boolean zEquals = "inapp".equals(sg9Var.b);
        a aVar = this.n;
        if (zEquals) {
            if (aVar != null) {
                purchase.getClass();
                aVar.j(purchase, true);
                return;
            }
            return;
        }
        if (aVar != null) {
            purchase.getClass();
            aVar.j(purchase, false);
        }
    }

    public final void c7() {
        Context context = getContext();
        if (context == null) {
            context = this.a;
        }
        if (context != null) {
            n0f.v(context, "wallet_on_purchases_error");
        }
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
    }

    public final void d7(sg9 sg9Var, String str) {
        String str2 = (str == null || str.length() == 0) ? UiStateKt.toastDefault : str;
        int iC = sg9Var.c.c();
        a7(R.string.order_check);
        int i = this.o;
        String strA = sg9Var.c.a();
        StringBuilder sbR = z8.r("订单校验 rechargeType = ", i, " orderNum = ", str, " googleOrderId = ");
        sbR.append(strA);
        sbR.append(" purchaseState : ");
        sbR.append(iC);
        sbR.append(".");
        wt6.Y("BillingLoggerImpl", sbR.toString(), new long[]{706});
        if (iC != 0) {
            if (iC == 1) {
                wt6.Y("BillingLoggerImpl", "verifyOrder --> PURCHASED.", new long[]{706});
                V6().b(str2, sg9Var, this.o);
                return;
            } else if (iC != 2) {
                return;
            }
        }
        wt6.Y("BillingLoggerImpl", ric.h("verifyOrder --> ", iC == 0 ? "UNSPECIFIED_STATE" : "PENDING", "."), new long[]{706});
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        sxe.I(c.a(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new BaseMvpBillingDialogFragment$processOrderPurchaseState$1(this, sg9Var, null), 3);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void dismissDialog() {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
    }

    public final void f0(String str, s21 s21Var, Purchase purchase) {
        s21Var.getClass();
        purchase.getClass();
        StringBuilder sbR = z8.r("billingManagerDelegateOnAcknowledgeFinished >> ResponseCode : ", s21Var.a, " ; token : ", str, " ; Purchase : ");
        sbR.append(purchase);
        sbR.append(".");
        wt6.Y("BillingLoggerImpl", sbR.toString(), new long[]{706});
        X6(str, purchase);
    }

    public final void f2(sg9 sg9Var, String str) {
        sg9Var.getClass();
        Context context = getContext();
        if (context == null) {
            context = this.a;
        }
        if (context == null || !NetworkUtils.isNetworkAvailable(context)) {
            U6(sg9Var);
        } else {
            SingleToastUtil.showToast(str, 0);
            wt6.F("BillingLoggerImpl", "checkOrderResultFail " + str, new long[]{706});
        }
        W6();
    }

    public final void h3() {
        SingleToastUtil.showToast(R.string.google_play_service_not_available, 0);
    }

    public final void j1(String str) {
        this.j = false;
        SingleToastUtil.showToast(str);
    }

    public final void j2(List list, boolean z) {
        Stack stack;
        list.getClass();
        wt6.Y("BillingLoggerImpl", "billingManagerDelegateOnPurchasesUpdated --> 购买成功后回调", new long[]{706});
        wt6.Y("BillingLoggerImpl", "onPurchasesInAppUpdated --> checkOrderCache : " + z + " ; purchases : " + list.size(), new long[]{706});
        if (!z) {
            ChargeItemInfo chargeItemInfo = this.i;
            String chargeProdId = chargeItemInfo != null ? chargeItemInfo.getChargeProdId() : null;
            if (chargeProdId == null || chargeProdId.length() == 0) {
                c7();
                wt6.Y("BillingLoggerImpl", "onPurchasesInAppUpdated --> pay error.", new long[]{706});
                SingleToastUtil.showToast(R.string.pay_exception, 0);
                return;
            } else {
                if (this.j) {
                    wt6.Y("BillingLoggerImpl", "generateOrder --> _isRecharging : true.", new long[]{706});
                    return;
                }
                try {
                    this.j = true;
                    a7(R.string.waiting_text);
                    V6().c(this.o, chargeProdId, "inapp");
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            stack = this.k;
            if (!zHasNext) {
                break;
            }
            Purchase purchase = (Purchase) it.next();
            wt6.Y("BillingLoggerImpl", "add order cache.", new long[]{706});
            Iterator it2 = stack.iterator();
            it2.getClass();
            while (true) {
                if (!it2.hasNext()) {
                    sg9 sg9Var = new sg9(purchase);
                    String str = this.n != null ? (String) purchase.e().get(0) : (String) purchase.e().get(0);
                    sg9Var.b = "inapp";
                    stack.add(sg9Var);
                    ChargeItemInfo chargeItemInfo2 = this.i;
                    if (chargeItemInfo2 != null && Intrinsics.b(chargeItemInfo2.getChargeProdId(), str)) {
                        break;
                    }
                    this.l.add(str);
                    break;
                }
                if (Intrinsics.b(((sg9) it2.next()).c.a(), purchase.a())) {
                    wt6.Y("BillingLoggerImpl", "addOrderCache --> isAdd state is true.", new long[]{706});
                    break;
                }
            }
        }
        if (!stack.isEmpty()) {
            Object objPop = stack.pop();
            objPop.getClass();
            Y6((sg9) objPop);
        } else {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.b();
            }
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.o = arguments.getInt("RECHARGE_TYPE", 0);
            this.r = arguments.getBoolean("RECHARGE_REFRESH", false);
        }
        if (this.n == null) {
            WeakReference weakReference = new WeakReference(requireActivity());
            zg7 lifecycle = getLifecycle();
            lifecycle.getClass();
            this.n = new a(weakReference, lifecycle, this);
        }
    }

    public final void p1(String str, kp9 kp9Var) {
        this.p = kp9Var;
        if (str == null || str.length() == 0) {
            wt6.Y("BillingLoggerImpl", "paySuccess --> orderId is null or empty.", new long[]{706});
            return;
        }
        String str2 = kp9Var.b;
        wt6.Y("BillingLoggerImpl", z8.m("paySuccess --> orderId is valid, save order number. ", str2, " ", str), new long[]{706});
        DemoCache.saveOrderNumber(V6().getCurrentUserId(), str2, str);
        this.m.put(str2, str);
    }

    public final void y5(sg9 sg9Var) {
        if (sg9Var == null) {
            return;
        }
        Purchase purchase = sg9Var.c;
        boolean zEquals = "inapp".equals(sg9Var.b);
        a aVar = this.n;
        if (zEquals) {
            if (aVar != null) {
                purchase.getClass();
                aVar.b(purchase);
                return;
            }
            return;
        }
        if (aVar != null) {
            purchase.getClass();
            aVar.a(purchase);
        }
    }

    public void Q4() {
    }

    public void Z6() {
    }

    public final void a6(String str) {
    }
}