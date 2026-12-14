package com.wooya.mobile.ui.wallet.activity;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.ui.me.wallet.adapter.ChargeListAdapter2;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter$getChargeAgentBanner$1;
import com.wooya.mobile.ui.me.wallet.presenter.PayPresenter$refreshWalletInfo$1;
import com.wooya.mobile.ui.wallet.activity.WalletRechargeDialogFragment;
import com.wooya.mobile.ui.wallet.activity.WalletRechargeProductAdapter;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import com.wooya.mobile.ui.widget.viewpager.WalletBannerViewPager;
import defpackage.fp3;
import defpackage.gj;
import defpackage.lp9;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;

@ev2(ChargePresenter.class)
public final class WalletRechargeDialogFragment extends BaseMvpBillingDialogFragment<v46, ChargePresenter> {
    public fp3 s;
    public gj t;
    public final ta7 u;
    public final ta7 v;
    public final boolean w;

    public WalletRechargeDialogFragment() {
        c6e c6eVar = new c6e(14);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.u = a.a(lazyThreadSafetyMode, c6eVar);
        this.v = a.a(lazyThreadSafetyMode, new c6e(15));
        this.w = AppGlobalVariable.INSTANCE.isNewChargeUser();
    }

    @Override // com.wooya.mobile.ui.wallet.activity.BaseMvpBillingDialogFragment
    public final void Q4() {
        dismissAllowingStateLoss();
    }

    @Override // com.wooya.mobile.ui.wallet.activity.BaseMvpBillingDialogFragment
    public final void Z6() {
        FirebaseStatisticManager.onFirebaseEvent(this.w ? FirebaseEventId.First_Recharge_Success_1820 : FirebaseEventId.Quick_Recharge_Success_1820);
        AppGlobalVariable.INSTANCE.setNewChargeUser(false);
        ChargePresenter chargePresenterE7 = e7();
        lp9 payModel = chargePresenterE7.getPayModel();
        PayPresenter$refreshWalletInfo$1 payPresenter$refreshWalletInfo$1 = new PayPresenter$refreshWalletInfo$1(chargePresenterE7, true);
        Map defaultParams = payModel.getDefaultParams();
        defaultParams.put("Cache-Control", "no-cache");
        OkHttpManager.Companion.getInstance().getRequest(UriProvider.getWalletInfos(), defaultParams, payPresenter$refreshWalletInfo$1);
        if (this.i != null) {
            dismissAllowingStateLoss();
        }
    }

    public final ChargePresenter e7() {
        ChargePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            return mvpPresenter;
        }
        l10.n("Required value was null.");
        return null;
    }

    public final ChargeListAdapter2 f7() {
        return (ChargeListAdapter2) this.v.getValue();
    }

    public final WalletRechargeProductAdapter g7() {
        return (WalletRechargeProductAdapter) this.u.getValue();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    public final void n5(List list) {
        fp3 fp3Var = this.s;
        if (fp3Var == null) {
            return;
        }
        WalletBannerViewPager walletBannerViewPager = fp3Var.c;
        if (list.isEmpty()) {
            return;
        }
        CommonViewExtKt.setVisible(walletBannerViewPager);
        walletBannerViewPager.a(list);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        if (this.w) {
            int i = gj.f;
            DataBinderMapperImpl dataBinderMapperImpl = r23.a;
            gj gjVar = (gj) hbe.inflateInternal(layoutInflater, R.layout.activity_wallet_dialog, viewGroup, false, (Object) null);
            this.t = gjVar;
            View root = gjVar.getRoot();
            root.getClass();
            return root;
        }
        int i2 = fp3.f;
        DataBinderMapperImpl dataBinderMapperImpl2 = r23.a;
        fp3 fp3Var = (fp3) hbe.inflateInternal(layoutInflater, R.layout.dialog_wallet_recharge, viewGroup, false, (Object) null);
        this.s = fp3Var;
        View root2 = fp3Var.getRoot();
        root2.getClass();
        return root2;
    }

    public final void onDestroy() {
        Bundle bundleG;
        Bundle arguments = getArguments();
        if (arguments == null || (bundleG = arguments.getBundle("RECHARGE_FINISH_PARAM")) == null) {
            bundleG = ep.g();
        }
        bundleG.putBoolean("WalletRechargeDialogFragment_RESULT_IS_RECHARGED", this.q);
        getParentFragmentManager().f0(bundleG, "WalletRechargeDialogFragment_RESULT");
        if (this.r) {
            fo2.d(IRoomCoreClient.class, IRoomCoreClient.METHOD_ON_RECHARGED_REFRESH, new Object[]{Boolean.valueOf(this.q)});
        }
        super.onDestroy();
    }

    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(17);
        window.addFlags(2);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.5f;
        window.setAttributes(attributes);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        final int i = 0;
        final int i2 = 1;
        boolean z = this.w;
        if (z) {
            gj gjVar = this.t;
            if (gjVar == null) {
                l10.n("Required value was null.");
                return;
            }
            gjVar.c.setOnClickListener(new View.OnClickListener() { // from class: pje
                public final void onClick(View view2) {
                    this.a.dismissAllowingStateLoss();
                }
            });
            RecyclerView recyclerView = gjVar.e;
            recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
            recyclerView.setAdapter(f7());
            recyclerView.setHasFixedSize(true);
            f7().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: mje
                public final /* synthetic */ WalletRechargeDialogFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Code duplicated, block: B:8:0x002a  */
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i3) {
                    int i4 = i2;
                    WalletRechargeDialogFragment walletRechargeDialogFragment = this.b;
                    switch (i4) {
                        case 0:
                            WalletRechargeProductAdapter walletRechargeProductAdapterG7 = walletRechargeDialogFragment.g7();
                            int size = walletRechargeProductAdapterG7.getData().size();
                            if (size <= 0) {
                                i3 = -1;
                            } else if (i3 < 0 || i3 >= size) {
                                if (size > 0) {
                                    i3 = 0;
                                } else {
                                    i3 = -1;
                                }
                            }
                            walletRechargeProductAdapterG7.a = i3;
                            walletRechargeProductAdapterG7.notifyDataSetChanged();
                            WalletRechargeProductAdapter walletRechargeProductAdapterG8 = walletRechargeDialogFragment.g7();
                            List data = walletRechargeProductAdapterG8.getData();
                            data.getClass();
                            walletRechargeDialogFragment.i = (ChargeItemInfo) CollectionsKt.N(walletRechargeProductAdapterG8.a, data);
                            break;
                        default:
                            ChargeListAdapter2 chargeListAdapter2F7 = walletRechargeDialogFragment.f7();
                            chargeListAdapter2F7.a = i3;
                            chargeListAdapter2F7.notifyDataSetChanged();
                            walletRechargeDialogFragment.i = walletRechargeDialogFragment.f7().e();
                            break;
                    }
                }
            });
            gjVar.b.setOnClickListener(new View.OnClickListener() { // from class: qje
                public final void onClick(View view2) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.First_Recharge_Popup_click_1820);
                    WalletRechargeDialogFragment walletRechargeDialogFragment = this.a;
                    walletRechargeDialogFragment.i = walletRechargeDialogFragment.f7().e();
                    walletRechargeDialogFragment.b7();
                }
            });
            gjVar.d.setOnClickListener(new View.OnClickListener() { // from class: rje
                public final void onClick(View view2) {
                    this.a.dismissAllowingStateLoss();
                }
            });
            ClientConfigure clientConfigure = DemoCache.readClientConfigure();
            final String rechargeCampaignUrl = clientConfigure != null ? clientConfigure.getRechargeCampaignUrl() : null;
            if (rechargeCampaignUrl != null && rechargeCampaignUrl.length() != 0) {
                gjVar.a.setOnClickListener(new View.OnClickListener() { // from class: sje
                    public final void onClick(View view2) {
                        WalletRechargeDialogFragment walletRechargeDialogFragment = this.a;
                        Context context = walletRechargeDialogFragment.getContext();
                        if (context == null) {
                            return;
                        }
                        int i3 = CommonWebViewActivity.S;
                        f18.H0(context, rechargeCampaignUrl);
                        walletRechargeDialogFragment.dismissAllowingStateLoss();
                    }
                });
            }
        } else {
            fp3 fp3Var = this.s;
            if (fp3Var == null) {
                l10.n("Required value was null.");
                return;
            }
            RecyclerView recyclerView2 = fp3Var.e;
            recyclerView2.setLayoutManager(new GridLayoutManager(requireContext(), 2));
            recyclerView2.setAdapter(g7());
            recyclerView2.setHasFixedSize(true);
            fp3Var.c.setupRechargeAgentBanner(getViewLifecycleOwner().getLifecycle());
            g7().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: mje
                public final /* synthetic */ WalletRechargeDialogFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Code duplicated, block: B:8:0x002a  */
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i3) {
                    int i4 = i;
                    WalletRechargeDialogFragment walletRechargeDialogFragment = this.b;
                    switch (i4) {
                        case 0:
                            WalletRechargeProductAdapter walletRechargeProductAdapterG7 = walletRechargeDialogFragment.g7();
                            int size = walletRechargeProductAdapterG7.getData().size();
                            if (size <= 0) {
                                i3 = -1;
                            } else if (i3 < 0 || i3 >= size) {
                                if (size > 0) {
                                    i3 = 0;
                                } else {
                                    i3 = -1;
                                }
                            }
                            walletRechargeProductAdapterG7.a = i3;
                            walletRechargeProductAdapterG7.notifyDataSetChanged();
                            WalletRechargeProductAdapter walletRechargeProductAdapterG8 = walletRechargeDialogFragment.g7();
                            List data = walletRechargeProductAdapterG8.getData();
                            data.getClass();
                            walletRechargeDialogFragment.i = (ChargeItemInfo) CollectionsKt.N(walletRechargeProductAdapterG8.a, data);
                            break;
                        default:
                            ChargeListAdapter2 chargeListAdapter2F7 = walletRechargeDialogFragment.f7();
                            chargeListAdapter2F7.a = i3;
                            chargeListAdapter2F7.notifyDataSetChanged();
                            walletRechargeDialogFragment.i = walletRechargeDialogFragment.f7().e();
                            break;
                    }
                }
            });
            fp3Var.a.setOnClickListener(new View.OnClickListener() { // from class: nje
                public final void onClick(View view2) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Quick_Recharge_Popup_1820);
                    this.a.b7();
                }
            });
            fp3Var.b.setOnClickListener(new View.OnClickListener() { // from class: oje
                public final void onClick(View view2) {
                    this.a.dismissAllowingStateLoss();
                }
            });
        }
        ChargePresenter chargePresenterE7 = e7();
        lp9 payModel = chargePresenterE7.getPayModel();
        PayPresenter$refreshWalletInfo$1 payPresenter$refreshWalletInfo$1 = new PayPresenter$refreshWalletInfo$1(chargePresenterE7, false);
        Map defaultParams = payModel.getDefaultParams();
        defaultParams.put("Cache-Control", "no-cache");
        OkHttpManager.Companion.getInstance().getRequest(UriProvider.getWalletInfos(), defaultParams, payPresenter$refreshWalletInfo$1);
        e7().i();
        if (z) {
            ChargePresenter chargePresenterE8 = e7();
            lp9 payModel2 = chargePresenterE8.getPayModel();
            ChargePresenter$getChargeAgentBanner$1 chargePresenter$getChargeAgentBanner$1 = new ChargePresenter$getChargeAgentBanner$1(chargePresenterE8);
            payModel2.getClass();
            payModel2.getRequest(UriProvider.chargeAgentBanner(), payModel2.getDefaultParams(), chargePresenter$getChargeAgentBanner$1);
        }
    }

    public final void p3(WalletInfo walletInfo, boolean z) {
        this.q = z;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    public final void y0(List list) {
        if (this.w) {
            f7().setNewData(list);
            this.i = f7().e();
            return;
        }
        WalletRechargeProductAdapter walletRechargeProductAdapterG7 = g7();
        walletRechargeProductAdapterG7.setNewData(list);
        int i = walletRechargeProductAdapterG7.a;
        int size = walletRechargeProductAdapterG7.getData().size();
        if (size <= 0) {
            i = -1;
        } else if (i < 0 || i >= size) {
            if (size > 0) {
                i = 0;
            } else {
                i = -1;
            }
        }
        walletRechargeProductAdapterG7.a = i;
        walletRechargeProductAdapterG7.notifyDataSetChanged();
        WalletRechargeProductAdapter walletRechargeProductAdapterG8 = g7();
        List data = walletRechargeProductAdapterG8.getData();
        data.getClass();
        this.i = (ChargeItemInfo) CollectionsKt.N(walletRechargeProductAdapterG8.a, data);
    }
}