package com.wooya.mobile.ui.wallet.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.ui.me.bills.dialog.RechargeHelpTipDialog;
import com.wooya.mobile.ui.me.bills.dialog.RechargeWaitTipDialog;
import com.wooya.mobile.ui.me.wallet.activity.BaseMvpBillingActivity;
import com.wooya.mobile.ui.me.wallet.adapter.ChargeListAdapter;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter$getChargeAgentBanner$1;
import com.wooya.mobile.ui.me.wallet.presenter.PayPresenter;
import com.wooya.mobile.ui.me.wallet.presenter.PayPresenter$refreshWalletInfo$1;
import com.wooya.mobile.ui.wallet.activity.WalletActivity;
import defpackage.gs7;
import defpackage.ij;
import defpackage.lp9;
import defpackage.uwd;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(ChargePresenter.class)
public final class WalletActivity extends BaseMvpBillingActivity<v46, ChargePresenter> implements BaseQuickAdapter.OnItemChildClickListener {
    public static final /* synthetic */ int u = 0;
    public nq6 p;
    public ij q;
    public final ta7 r = a.a(LazyThreadSafetyMode.NONE, new c6e(13));
    public boolean s;
    public boolean t;

        @m43(c = "com.wooya.mobile.ui.wallet.activity.WalletActivity$onCreate$5", f = "WalletActivity.kt", l = {84}, m = "invokeSuspend", v = 2)
    final class AnonymousClass5 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

                @m43(c = "com.wooya.mobile.ui.wallet.activity.WalletActivity$onCreate$5$1", f = "WalletActivity.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ WalletActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(WalletActivity walletActivity, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = walletActivity;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass1(this.this$0, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                if (!this.this$0.isDestroyed()) {
                    RechargeWaitTipDialog rechargeWaitTipDialog = new RechargeWaitTipDialog();
                    a0 supportFragmentManager = this.this$0.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    rechargeWaitTipDialog.show(supportFragmentManager, "RechargeWaitTipDialog");
                }
                return Unit.a;
            }
        }

        public AnonymousClass5(in2<? super AnonymousClass5> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass5 anonymousClass5 = WalletActivity.this.new AnonymousClass5(in2Var);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            np2 np2Var = (np2) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                b.b(obj);
                this.L$0 = np2Var;
                this.label = 1;
                if (kotlinx.coroutines.a.c(120000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass1(WalletActivity.this, null), 1, (Object) null);
            return Unit.a;
        }
    }

    public final void G1() {
        this.t = false;
    }

    public final void M1() {
        AppGlobalVariable.INSTANCE.setNewChargeUser(false);
        ChargePresenter mvpPresenter = getMvpPresenter();
        lp9 payModel = mvpPresenter.getPayModel();
        PayPresenter$refreshWalletInfo$1 payPresenter$refreshWalletInfo$1 = new PayPresenter$refreshWalletInfo$1(mvpPresenter, true);
        Map defaultParams = payModel.getDefaultParams();
        defaultParams.put("Cache-Control", "no-cache");
        OkHttpManager.Companion.getInstance().getRequest(UriProvider.getWalletInfos(), defaultParams, payPresenter$refreshWalletInfo$1);
    }

    public final void Q4() {
        if (this.s) {
            final ChargePresenter mvpPresenter = getMvpPresenter();
            lp9 payModel = mvpPresenter.getPayModel();
            HttpRequestCallBack<Boolean> httpRequestCallBack = new HttpRequestCallBack<Boolean>() { // from class: com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter$chargePopUploadUnPay$1
                public final void onSuccess(String str, Object obj) {
                    Boolean bool = (Boolean) obj;
                    v46 mvpView = mvpPresenter.getMvpView();
                    if (mvpView != null) {
                        mvpView.q0(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
                    }
                }

                public final void onFailure(int i, String str) {
                }
            };
            payModel.getClass();
            payModel.postRequest(UriProvider.chargePopUploadUnPay(), payModel.getDefaultParams(), httpRequestCallBack);
        }
    }

    public final boolean handleBack() {
        if (!this.t) {
            return super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.handleBack();
        }
        this.t = false;
        RechargeHelpTipDialog rechargeHelpTipDialog = new RechargeHelpTipDialog();
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        rechargeHelpTipDialog.show(supportFragmentManager, "RechargeHelpTipDialog");
        return true;
    }

    public final void n5(List list) {
        if (list.isEmpty()) {
            return;
        }
        ij ijVar = this.q;
        if (ijVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(ijVar.b);
        ij ijVar2 = this.q;
        if (ijVar2 != null) {
            ijVar2.a.a(list);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ij ijVarInflate = ij.inflate(getLayoutInflater());
        ijVarInflate.getClass();
        this.q = ijVarInflate;
        setContentView(ijVarInflate.getRoot());
        ij ijVar = this.q;
        if (ijVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = ijVar.c;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ta7 ta7Var = this.r;
        recyclerView.setAdapter((ChargeListAdapter) ta7Var.getValue());
        recyclerView.setHasFixedSize(true);
        ((ChargeListAdapter) ta7Var.getValue()).setOnItemChildClickListener(this);
        PayPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        PayPresenter payPresenter = mvpPresenter;
        lp9 payModel = payPresenter.getPayModel();
        PayPresenter$refreshWalletInfo$1 payPresenter$refreshWalletInfo$1 = new PayPresenter$refreshWalletInfo$1(payPresenter, false);
        Map defaultParams = payModel.getDefaultParams();
        defaultParams.put("Cache-Control", "no-cache");
        OkHttpManager.Companion.getInstance().getRequest(UriProvider.getWalletInfos(), defaultParams, payPresenter$refreshWalletInfo$1);
        getMvpPresenter().i();
        ij ijVar2 = this.q;
        if (ijVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ijVar2.d.setOnBackBtnListener(new View.OnClickListener() { // from class: kje
            public final void onClick(View view) {
                WalletActivity walletActivity = this.a;
                if (!walletActivity.t) {
                    walletActivity.finish();
                    return;
                }
                walletActivity.t = false;
                RechargeHelpTipDialog rechargeHelpTipDialog = new RechargeHelpTipDialog();
                a0 supportFragmentManager = walletActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                rechargeHelpTipDialog.show(supportFragmentManager, "RechargeHelpTipDialog");
            }
        });
        ij ijVar3 = this.q;
        if (ijVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ijVar3.d.setOnRightTitleClickListener(new uwd(this, 19));
        ij ijVar4 = this.q;
        if (ijVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ijVar4.a.setupRechargeAgentBanner(getLifecycle());
        ChargePresenter mvpPresenter2 = getMvpPresenter();
        lp9 payModel2 = mvpPresenter2.getPayModel();
        ChargePresenter$getChargeAgentBanner$1 chargePresenter$getChargeAgentBanner$1 = new ChargePresenter$getChargeAgentBanner$1(mvpPresenter2);
        payModel2.getClass();
        payModel2.getRequest(UriProvider.chargeAgentBanner(), payModel2.getDefaultParams(), chargePresenter$getChargeAgentBanner$1);
        ClientConfigure clientConfig = AppGlobalVariable.INSTANCE.getClientConfig();
        if (!TextUtils.isEmpty(clientConfig != null ? clientConfig.getRechargeCampaignUrl() : null)) {
            this.p = CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass5(null), 1, (Object) null);
        }
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        this.s = (cacheLoginUserInfo != null ? cacheLoginUserInfo.videoRoomExperLevel : 0) >= 1;
    }

    public final void onDestroy() {
        nq6 nq6Var = this.p;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        if (((BaseMvpBillingActivity) this).n) {
            fo2.d(IRoomCoreClient.class, IRoomCoreClient.METHOD_ON_RECHARGED_REFRESH, new Object[]{Boolean.valueOf(((BaseMvpBillingActivity) this).m)});
        }
        super/*com.jph.takephoto.app.TakePhotoMvpActivity*/.onDestroy();
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChargeItemInfo chargeItemInfo;
        List data = ((ChargeListAdapter) this.r.getValue()).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (chargeItemInfo = (ChargeItemInfo) data.get(i)) == null) {
            return;
        }
        ((BaseMvpBillingActivity) this).c = chargeItemInfo;
        P1();
    }

    public final void p3(WalletInfo walletInfo, boolean z) {
        ((BaseMvpBillingActivity) this).m = z;
        ij ijVar = this.q;
        if (ijVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = ijVar.e;
        Locale locale = Locale.US;
        String string = getString(R.string.gold_number_format);
        string.getClass();
        gs7.A(new Object[]{Double.valueOf(walletInfo.getGoldNum())}, 1, locale, string, appCompatTextView);
    }

    public final void q0(Boolean bool) {
        if (bool.equals(Boolean.TRUE)) {
            this.t = true;
        }
    }

    public final void y0(List list) {
        ((ChargeListAdapter) this.r.getValue()).setNewData(list);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}