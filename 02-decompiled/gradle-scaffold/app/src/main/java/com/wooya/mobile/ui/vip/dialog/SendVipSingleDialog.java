package com.wooya.mobile.ui.vip.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.bean.vip.VipDetailInfo;
import com.tongdaxing.xchat_core.user.bean.vip.VipProdBean;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.ui.vip.dialog.SendVipRecordDialog;
import com.wooya.mobile.ui.vip.dialog.SendVipSingleDialog;
import com.wooya.mobile.ui.vip.dialog.SendVipSingleDialog$vipDayPopup$2$1$3;
import com.wooya.mobile.ui.vip.dialog.SendVipSingleDialog$vipLevelPopup$2$1$3;
import com.wooya.mobile.ui.vip.presenter.SendVipPresenter;
import com.wooya.mobile.ui.wallet.activity.WalletActivity;
import defpackage.wn3;
import defpackage.z66;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(SendVipPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Self / Owner View Signals: WalletInfo, wallet, WalletActivity, walletInfo
 * Domain Role Signals: SendVipRecordDialog, SendVipSingleDialog, SendVipPresenter, sendVipSingleDialog, vipGrade, sendVipRecordDialog
 */
public final class SendVipSingleDialog extends BaseMvpDialogFragment<z66, SendVipPresenter> implements z66 {
    public wn3 j;
    public VipDetailInfo m;
    public final ta7 n;
    public final ta7 o;
    public final ta7 p;
    public final SparseArray i = new SparseArray();
    public int k = 1;
    public int l = 1;

    public SendVipSingleDialog() {
        final int i = 1;
        final int i2 = 0;
        this.n = a.b(new Function0(this) { // from class: skb
            public final /* synthetic */ SendVipSingleDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                SendVipSingleDialog sendVipSingleDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = sendVipSingleDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("sendUid") : 0L);
                    case 1:
                        Context context = sendVipSingleDialog.getContext();
                        final tb4 tb4Var = new tb4(context);
                        tb4Var.h(R.layout.dialog_gift_number3);
                        tb4Var.j = true;
                        tb4Var.f = Dimens.dp2px(209.0f);
                        tb4Var.c();
                        tb4Var.e().setOnClickListener(new View.OnClickListener() { // from class: tkb
                            public final void onClick(View view) {
                                tb4Var.d();
                            }
                        });
                        RecyclerView recyclerViewF = tb4Var.f(R.id.rv);
                        recyclerViewF.setLayoutManager(new LinearLayoutManager(context));
                        recyclerViewF.addItemDecoration(new ukb(n10.I(context, 0.5f), n10.I(context, 0.0f)));
                        SendVipSingleDialog$vipDayPopup$2$1$3 sendVipSingleDialog$vipDayPopup$2$1$3 = new SendVipSingleDialog$vipDayPopup$2$1$3(R.layout.dialog_gift_number_item2, y42.d(new Integer[]{1, 2, 3, 4, 5, 6, 7}));
                        sendVipSingleDialog$vipDayPopup$2$1$3.setOnItemClickListener(new rx0(sendVipSingleDialog, 19, sendVipSingleDialog$vipDayPopup$2$1$3, tb4Var));
                        recyclerViewF.setAdapter(sendVipSingleDialog$vipDayPopup$2$1$3);
                        return tb4Var;
                    default:
                        Context context2 = sendVipSingleDialog.getContext();
                        final tb4 tb4Var2 = new tb4(context2);
                        tb4Var2.h(R.layout.dialog_gift_number3);
                        tb4Var2.j = true;
                        tb4Var2.f = Dimens.dp2px(150.0f);
                        tb4Var2.c();
                        tb4Var2.e().setOnClickListener(new View.OnClickListener() { // from class: mkb
                            public final void onClick(View view) {
                                tb4Var2.d();
                            }
                        });
                        RecyclerView recyclerViewF2 = tb4Var2.f(R.id.rv);
                        recyclerViewF2.setLayoutManager(new LinearLayoutManager(context2));
                        recyclerViewF2.addItemDecoration(new vkb(n10.I(context2, 0.5f), n10.I(context2, 0.0f)));
                        SendVipSingleDialog$vipLevelPopup$2$1$3 sendVipSingleDialog$vipLevelPopup$2$1$3 = new SendVipSingleDialog$vipLevelPopup$2$1$3(R.layout.dialog_gift_number_item2, y42.d(new Integer[]{1, 2, 3, 4, 5}));
                        sendVipSingleDialog$vipLevelPopup$2$1$3.setOnItemClickListener(new rx0(sendVipSingleDialog, 20, sendVipSingleDialog$vipLevelPopup$2$1$3, tb4Var2));
                        recyclerViewF2.setAdapter(sendVipSingleDialog$vipLevelPopup$2$1$3);
                        return tb4Var2;
                }
            }
        });
        Function0 function0 = new Function0(this) { // from class: skb
            public final /* synthetic */ SendVipSingleDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i;
                SendVipSingleDialog sendVipSingleDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = sendVipSingleDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("sendUid") : 0L);
                    case 1:
                        Context context = sendVipSingleDialog.getContext();
                        final tb4 tb4Var = new tb4(context);
                        tb4Var.h(R.layout.dialog_gift_number3);
                        tb4Var.j = true;
                        tb4Var.f = Dimens.dp2px(209.0f);
                        tb4Var.c();
                        tb4Var.e().setOnClickListener(new View.OnClickListener() { // from class: tkb
                            public final void onClick(View view) {
                                tb4Var.d();
                            }
                        });
                        RecyclerView recyclerViewF = tb4Var.f(R.id.rv);
                        recyclerViewF.setLayoutManager(new LinearLayoutManager(context));
                        recyclerViewF.addItemDecoration(new ukb(n10.I(context, 0.5f), n10.I(context, 0.0f)));
                        SendVipSingleDialog$vipDayPopup$2$1$3 sendVipSingleDialog$vipDayPopup$2$1$3 = new SendVipSingleDialog$vipDayPopup$2$1$3(R.layout.dialog_gift_number_item2, y42.d(new Integer[]{1, 2, 3, 4, 5, 6, 7}));
                        sendVipSingleDialog$vipDayPopup$2$1$3.setOnItemClickListener(new rx0(sendVipSingleDialog, 19, sendVipSingleDialog$vipDayPopup$2$1$3, tb4Var));
                        recyclerViewF.setAdapter(sendVipSingleDialog$vipDayPopup$2$1$3);
                        return tb4Var;
                    default:
                        Context context2 = sendVipSingleDialog.getContext();
                        final tb4 tb4Var2 = new tb4(context2);
                        tb4Var2.h(R.layout.dialog_gift_number3);
                        tb4Var2.j = true;
                        tb4Var2.f = Dimens.dp2px(150.0f);
                        tb4Var2.c();
                        tb4Var2.e().setOnClickListener(new View.OnClickListener() { // from class: mkb
                            public final void onClick(View view) {
                                tb4Var2.d();
                            }
                        });
                        RecyclerView recyclerViewF2 = tb4Var2.f(R.id.rv);
                        recyclerViewF2.setLayoutManager(new LinearLayoutManager(context2));
                        recyclerViewF2.addItemDecoration(new vkb(n10.I(context2, 0.5f), n10.I(context2, 0.0f)));
                        SendVipSingleDialog$vipLevelPopup$2$1$3 sendVipSingleDialog$vipLevelPopup$2$1$3 = new SendVipSingleDialog$vipLevelPopup$2$1$3(R.layout.dialog_gift_number_item2, y42.d(new Integer[]{1, 2, 3, 4, 5}));
                        sendVipSingleDialog$vipLevelPopup$2$1$3.setOnItemClickListener(new rx0(sendVipSingleDialog, 20, sendVipSingleDialog$vipLevelPopup$2$1$3, tb4Var2));
                        recyclerViewF2.setAdapter(sendVipSingleDialog$vipLevelPopup$2$1$3);
                        return tb4Var2;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.o = a.a(lazyThreadSafetyMode, function0);
        final int i3 = 2;
        this.p = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: skb
            public final /* synthetic */ SendVipSingleDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                SendVipSingleDialog sendVipSingleDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = sendVipSingleDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("sendUid") : 0L);
                    case 1:
                        Context context = sendVipSingleDialog.getContext();
                        final tb4 tb4Var = new tb4(context);
                        tb4Var.h(R.layout.dialog_gift_number3);
                        tb4Var.j = true;
                        tb4Var.f = Dimens.dp2px(209.0f);
                        tb4Var.c();
                        tb4Var.e().setOnClickListener(new View.OnClickListener() { // from class: tkb
                            public final void onClick(View view) {
                                tb4Var.d();
                            }
                        });
                        RecyclerView recyclerViewF = tb4Var.f(R.id.rv);
                        recyclerViewF.setLayoutManager(new LinearLayoutManager(context));
                        recyclerViewF.addItemDecoration(new ukb(n10.I(context, 0.5f), n10.I(context, 0.0f)));
                        SendVipSingleDialog$vipDayPopup$2$1$3 sendVipSingleDialog$vipDayPopup$2$1$3 = new SendVipSingleDialog$vipDayPopup$2$1$3(R.layout.dialog_gift_number_item2, y42.d(new Integer[]{1, 2, 3, 4, 5, 6, 7}));
                        sendVipSingleDialog$vipDayPopup$2$1$3.setOnItemClickListener(new rx0(sendVipSingleDialog, 19, sendVipSingleDialog$vipDayPopup$2$1$3, tb4Var));
                        recyclerViewF.setAdapter(sendVipSingleDialog$vipDayPopup$2$1$3);
                        return tb4Var;
                    default:
                        Context context2 = sendVipSingleDialog.getContext();
                        final tb4 tb4Var2 = new tb4(context2);
                        tb4Var2.h(R.layout.dialog_gift_number3);
                        tb4Var2.j = true;
                        tb4Var2.f = Dimens.dp2px(150.0f);
                        tb4Var2.c();
                        tb4Var2.e().setOnClickListener(new View.OnClickListener() { // from class: mkb
                            public final void onClick(View view) {
                                tb4Var2.d();
                            }
                        });
                        RecyclerView recyclerViewF2 = tb4Var2.f(R.id.rv);
                        recyclerViewF2.setLayoutManager(new LinearLayoutManager(context2));
                        recyclerViewF2.addItemDecoration(new vkb(n10.I(context2, 0.5f), n10.I(context2, 0.0f)));
                        SendVipSingleDialog$vipLevelPopup$2$1$3 sendVipSingleDialog$vipLevelPopup$2$1$3 = new SendVipSingleDialog$vipLevelPopup$2$1$3(R.layout.dialog_gift_number_item2, y42.d(new Integer[]{1, 2, 3, 4, 5}));
                        sendVipSingleDialog$vipLevelPopup$2$1$3.setOnItemClickListener(new rx0(sendVipSingleDialog, 20, sendVipSingleDialog$vipLevelPopup$2$1$3, tb4Var2));
                        recyclerViewF2.setAdapter(sendVipSingleDialog$vipLevelPopup$2$1$3);
                        return tb4Var2;
                }
            }
        });
    }

    @Override // defpackage.z66
    public final void F1(List list) {
        SparseArray sparseArray = this.i;
        sparseArray.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VipProdBean vipProdBean = (VipProdBean) it.next();
            sparseArray.put(vipProdBean.getVipGrade(), vipProdBean);
        }
        U6();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int S6() {
        return 17;
    }

    public final void U6() {
        VipDetailInfo vipDetailInfo = this.m;
        if (vipDetailInfo != null) {
            if (vipDetailInfo.getFreeGiveCount() != 0) {
                wn3 wn3Var = this.j;
                if (wn3Var != null) {
                    wn3Var.d.setText(getResources().getString(R.string.vip_send_tip3, new Object[]{String.valueOf(vipDetailInfo.getGiveVipDays()), ric.b(vipDetailInfo.getGiveVipGrade(), "VIP")}));
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            VipProdBean vipProdBean = (VipProdBean) this.i.get(this.l);
            if (vipProdBean == null) {
                return;
            }
            wn3 wn3Var2 = this.j;
            if (wn3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            wn3Var2.d.setText(getResources().getString(R.string.vip_send_tip6, new Object[]{String.valueOf((vipDetailInfo.getDiscountPercent() * (vipProdBean.getMoney() * this.k)) / 100), String.valueOf(this.k), ric.b(this.l, "VIP")}));
        }
    }

    public final void V6(VipDetailInfo vipDetailInfo) {
        this.m = vipDetailInfo;
        wn3 wn3Var = this.j;
        if (wn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wn3Var.n.setText(StringUtils.INSTANCE.toRichText(R.string.vip_send_tip2, y42.d(new String[]{ric.b(vipDetailInfo.getVipGrade(), "VIP"), String.valueOf(vipDetailInfo.getFreeGiveCount()), ric.b(vipDetailInfo.getGiveVipGrade(), "VIP")}), y42.d(new Integer[]{-158705, -158705, -158705})));
        int freeGiveCount = vipDetailInfo.getFreeGiveCount();
        wn3 wn3Var2 = this.j;
        if (freeGiveCount > 0) {
            if (wn3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            wn3Var2.f.setImageResource(R.mipmap.ic_send_vip_min_bg);
            wn3 wn3Var3 = this.j;
            if (wn3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            wn3Var3.m.setText(R.string.vip_send_tip4);
            wn3 wn3Var4 = this.j;
            if (wn3Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            wn3Var4.d.setText(getResources().getString(R.string.vip_send_tip3, new Object[]{String.valueOf(vipDetailInfo.getGiveVipDays()), ric.b(vipDetailInfo.getGiveVipGrade(), "VIP")}));
            wn3 wn3Var5 = this.j;
            if (wn3Var5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(wn3Var5.h);
            wn3 wn3Var6 = this.j;
            if (wn3Var6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(wn3Var6.b);
            wn3 wn3Var7 = this.j;
            if (wn3Var7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(wn3Var7.e);
            wn3 wn3Var8 = this.j;
            if (wn3Var8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(wn3Var8.c);
            wn3 wn3Var9 = this.j;
            if (wn3Var9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(wn3Var9.j);
            wn3 wn3Var10 = this.j;
            if (wn3Var10 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(wn3Var10.k);
            wn3 wn3Var11 = this.j;
            if (wn3Var11 != null) {
                wn3Var11.i.setImageResource(0);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (wn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wn3Var2.f.setImageResource(R.mipmap.ic_send_vip_big_bg);
        wn3 wn3Var12 = this.j;
        if (wn3Var12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wn3Var12.m.setText(R.string.vip_send_tip5);
        wn3 wn3Var13 = this.j;
        if (wn3Var13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(wn3Var13.h);
        wn3 wn3Var14 = this.j;
        if (wn3Var14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(wn3Var14.b);
        wn3 wn3Var15 = this.j;
        if (wn3Var15 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(wn3Var15.e);
        wn3 wn3Var16 = this.j;
        if (wn3Var16 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(wn3Var16.c);
        wn3 wn3Var17 = this.j;
        if (wn3Var17 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(wn3Var17.j);
        wn3 wn3Var18 = this.j;
        if (wn3Var18 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(wn3Var18.k);
        int discountPercent = vipDetailInfo.getDiscountPercent();
        if (discountPercent == 50) {
            wn3 wn3Var19 = this.j;
            if (wn3Var19 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            wn3Var19.i.setImageResource(R.mipmap.ic_send_vip_off_50);
        } else if (discountPercent == 60) {
            wn3 wn3Var20 = this.j;
            if (wn3Var20 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            wn3Var20.i.setImageResource(R.mipmap.ic_send_vip_off_60);
        } else if (discountPercent != 70) {
            wn3 wn3Var21 = this.j;
            if (discountPercent != 80) {
                if (discountPercent != 90) {
                    if (wn3Var21 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    wn3Var21.i.setImageResource(0);
                } else {
                    if (wn3Var21 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    wn3Var21.i.setImageResource(R.mipmap.ic_send_vip_off_90);
                }
            } else {
                if (wn3Var21 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                wn3Var21.i.setImageResource(R.mipmap.ic_send_vip_off_80);
            }
        } else {
            wn3 wn3Var22 = this.j;
            if (wn3Var22 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            wn3Var22.i.setImageResource(R.mipmap.ic_send_vip_off_70);
        }
        U6();
    }

    @Override // defpackage.z66
    public final void b() {
        pia.R(this, 6);
    }

    @Override // defpackage.z66
    public final void c5() {
        fo2.c(IUserCore.class).updateCurrentUserInfo();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        wn3 wn3VarBind = wn3.bind(layoutInflater.inflate(R.layout.dialog_send_single_vip, viewGroup, false));
        wn3VarBind.getClass();
        this.j = wn3VarBind;
        FrameLayout frameLayout = wn3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        VipDetailInfo vip;
        if (userInfo == null || (vip = userInfo.getVip()) == null) {
            return;
        }
        if (vip.getVipGrade() < 6) {
            dismiss();
        } else {
            V6(vip);
        }
    }

    @co2(coreClientClass = IPayCoreClient.class)
    public final void onGetWalletInfo(WalletInfo walletInfo) {
        if (walletInfo != null) {
            wn3 wn3Var = this.j;
            if (wn3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            TextView textView = wn3Var.j;
            Locale locale = Locale.US;
            String string = requireContext().getResources().getString(R.string.gold_num_text_mantissa_0);
            string.getClass();
            textView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Double.valueOf(walletInfo.goldNum)}, 1)));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        VipDetailInfo vip;
        view.getClass();
        super.onViewCreated(view, bundle);
        wn3 wn3Var = this.j;
        if (wn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wn3Var.b.setOnClickListener(new View.OnClickListener() { // from class: lkb
            public final void onClick(View view2) {
                SendVipSingleDialog sendVipSingleDialog = this.a;
                tb4 tb4Var = (tb4) sendVipSingleDialog.o.getValue();
                wn3 wn3Var2 = sendVipSingleDialog.j;
                if (wn3Var2 != null) {
                    tb4Var.i(1, wn3Var2.b);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        wn3 wn3Var2 = this.j;
        if (wn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wn3Var2.e.setOnClickListener(new View.OnClickListener() { // from class: nkb
            public final void onClick(View view2) {
                SendVipSingleDialog sendVipSingleDialog = this.a;
                tb4 tb4Var = (tb4) sendVipSingleDialog.p.getValue();
                wn3 wn3Var3 = sendVipSingleDialog.j;
                if (wn3Var3 != null) {
                    tb4Var.i(1, wn3Var3.e);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        fo2.c(IPayCore.class).getWalletInfo();
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null && (vip = cacheLoginUserInfo.getVip()) != null) {
            V6(vip);
            SendVipPresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.a(vip.getDiscountPercent());
            }
        }
        wn3 wn3Var3 = this.j;
        if (wn3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wn3Var3.d.setOnClickListener(new View.OnClickListener() { // from class: okb
            public final void onClick(View view2) {
                String vipProdId;
                SendVipSingleDialog sendVipSingleDialog = this.a;
                ta7 ta7Var = sendVipSingleDialog.n;
                VipDetailInfo vipDetailInfo = sendVipSingleDialog.m;
                if (vipDetailInfo != null) {
                    jm3 dialogManager = sendVipSingleDialog.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.p();
                    }
                    if (vipDetailInfo.getFreeGiveCount() > 0) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_send_VIP_button_1660);
                        SendVipPresenter mvpPresenter2 = sendVipSingleDialog.getMvpPresenter();
                        if (mvpPresenter2 != null) {
                            mvpPresenter2.b(vipDetailInfo.getVipGrade(), y42.d(new Long[]{Long.valueOf(((Number) ta7Var.getValue()).longValue())}), true, vipDetailInfo.getGiveVipGrade(), vipDetailInfo.getGiveVipDays(), UiStateKt.toastDefault);
                            return;
                        }
                        return;
                    }
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_paid_VIP_1660);
                    SendVipPresenter mvpPresenter3 = sendVipSingleDialog.getMvpPresenter();
                    if (mvpPresenter3 != null) {
                        int vipGrade = vipDetailInfo.getVipGrade();
                        ArrayList arrayListD = y42.d(new Long[]{Long.valueOf(((Number) ta7Var.getValue()).longValue())});
                        int i = sendVipSingleDialog.l;
                        int i2 = sendVipSingleDialog.k;
                        VipProdBean vipProdBean = (VipProdBean) sendVipSingleDialog.i.get(i);
                        if (vipProdBean == null || (vipProdId = vipProdBean.getVipProdId()) == null) {
                            vipProdId = UiStateKt.toastDefault;
                        }
                        mvpPresenter3.b(vipGrade, arrayListD, false, i, i2, vipProdId);
                    }
                }
            }
        });
        wn3 wn3Var4 = this.j;
        if (wn3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wn3Var4.g.setOnClickListener(new View.OnClickListener() { // from class: pkb
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        wn3 wn3Var5 = this.j;
        if (wn3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wn3Var5.l.setOnClickListener(new View.OnClickListener() { // from class: qkb
            public final void onClick(View view2) {
                SendVipRecordDialog sendVipRecordDialog = new SendVipRecordDialog();
                a0 childFragmentManager = this.a.getChildFragmentManager();
                childFragmentManager.getClass();
                sendVipRecordDialog.show(childFragmentManager, "SendVipRecordDialog");
            }
        });
        wn3 wn3Var6 = this.j;
        if (wn3Var6 != null) {
            wn3Var6.c.setOnClickListener(new View.OnClickListener() { // from class: rkb
                public final void onClick(View view2) {
                    int i = WalletActivity.u;
                    Context contextRequireContext = this.a.requireContext();
                    contextRequireContext.getClass();
                    hda.S(contextRequireContext);
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @co2(coreClientClass = IPayCoreClient.class)
    public final void onWalletInfoUpdate(WalletInfo walletInfo) {
        if (walletInfo != null) {
            wn3 wn3Var = this.j;
            if (wn3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            TextView textView = wn3Var.j;
            Locale locale = Locale.US;
            String string = requireContext().getResources().getString(R.string.gold_num_text_mantissa_0);
            string.getClass();
            textView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Double.valueOf(walletInfo.goldNum)}, 1)));
        }
    }

    @Override // defpackage.z66
    public final void q5(VipDetailInfo vipDetailInfo) {
        SingleToastUtil.showToast(R.string.send_success);
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            cacheLoginUserInfo.setVip(vipDetailInfo);
        }
        V6(vipDetailInfo);
        fo2.c(IPayCore.class).getWalletInfo();
        dismiss();
    }
}