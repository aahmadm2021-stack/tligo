package com.wooya.mobile.ui.vip.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.dialog.ShareRoomUserFragment;
import com.wooya.mobile.ui.vip.dialog.SendVipDialog;
import com.wooya.mobile.ui.vip.dialog.SendVipDialog$vipDayPopup$2$1$3;
import com.wooya.mobile.ui.vip.dialog.SendVipDialog$vipLevelPopup$2$1$3;
import com.wooya.mobile.ui.vip.dialog.SendVipRecordDialog;
import com.wooya.mobile.ui.vip.presenter.SendVipPresenter;
import com.wooya.mobile.ui.wallet.activity.WalletActivity;
import defpackage.vda;
import defpackage.xn3;
import defpackage.z66;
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
 * Domain Role Signals: SendVipDialog, SendVipRecordDialog, SendVipPresenter, sendVipDialog, vipGrade, sendVipRecordDialog
 */
public final class SendVipDialog extends BaseMvpDialogFragment<z66, SendVipPresenter> implements z66 {
    public ShareRoomUserFragment i;
    public xn3 k;
    public VipDetailInfo n;
    public final ta7 o;
    public final ta7 p;
    public final SparseArray j = new SparseArray();
    public int l = 1;
    public int m = 1;

    public SendVipDialog() {
        final int i = 1;
        final int i2 = 0;
        Function0 function0 = new Function0(this) { // from class: zjb
            public final /* synthetic */ SendVipDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                SendVipDialog sendVipDialog = this.b;
                switch (i3) {
                    case 0:
                        Context context = sendVipDialog.getContext();
                        final tb4 tb4Var = new tb4(context);
                        tb4Var.h(R.layout.dialog_gift_number3);
                        tb4Var.j = true;
                        tb4Var.f = Dimens.dp2px(209.0f);
                        tb4Var.c();
                        tb4Var.e().setOnClickListener(new View.OnClickListener() { // from class: akb
                            public final void onClick(View view) {
                                tb4Var.d();
                            }
                        });
                        RecyclerView recyclerViewF = tb4Var.f(R.id.rv);
                        recyclerViewF.setLayoutManager(new LinearLayoutManager(context));
                        recyclerViewF.addItemDecoration(new ikb(n10.I(context, 0.5f), n10.I(context, 0.0f)));
                        SendVipDialog$vipDayPopup$2$1$3 sendVipDialog$vipDayPopup$2$1$3 = new SendVipDialog$vipDayPopup$2$1$3(R.layout.dialog_gift_number_item2, y42.d(new Integer[]{1, 2, 3, 4, 5, 6, 7}));
                        sendVipDialog$vipDayPopup$2$1$3.setOnItemClickListener(new rx0(sendVipDialog, 18, sendVipDialog$vipDayPopup$2$1$3, tb4Var));
                        recyclerViewF.setAdapter(sendVipDialog$vipDayPopup$2$1$3);
                        return tb4Var;
                    default:
                        Context context2 = sendVipDialog.getContext();
                        final tb4 tb4Var2 = new tb4(context2);
                        tb4Var2.h(R.layout.dialog_gift_number3);
                        tb4Var2.j = true;
                        tb4Var2.f = Dimens.dp2px(150.0f);
                        tb4Var2.c();
                        tb4Var2.e().setOnClickListener(new View.OnClickListener() { // from class: hkb
                            public final void onClick(View view) {
                                tb4Var2.d();
                            }
                        });
                        RecyclerView recyclerViewF2 = tb4Var2.f(R.id.rv);
                        recyclerViewF2.setLayoutManager(new LinearLayoutManager(context2));
                        recyclerViewF2.addItemDecoration(new jkb(n10.I(context2, 0.5f), n10.I(context2, 0.0f)));
                        SendVipDialog$vipLevelPopup$2$1$3 sendVipDialog$vipLevelPopup$2$1$3 = new SendVipDialog$vipLevelPopup$2$1$3(R.layout.dialog_gift_number_item2, y42.d(new Integer[]{1, 2, 3, 4, 5}));
                        sendVipDialog$vipLevelPopup$2$1$3.setOnItemClickListener(new rx0(sendVipDialog, 17, sendVipDialog$vipLevelPopup$2$1$3, tb4Var2));
                        recyclerViewF2.setAdapter(sendVipDialog$vipLevelPopup$2$1$3);
                        return tb4Var2;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.o = a.a(lazyThreadSafetyMode, function0);
        this.p = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: zjb
            public final /* synthetic */ SendVipDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i;
                SendVipDialog sendVipDialog = this.b;
                switch (i3) {
                    case 0:
                        Context context = sendVipDialog.getContext();
                        final tb4 tb4Var = new tb4(context);
                        tb4Var.h(R.layout.dialog_gift_number3);
                        tb4Var.j = true;
                        tb4Var.f = Dimens.dp2px(209.0f);
                        tb4Var.c();
                        tb4Var.e().setOnClickListener(new View.OnClickListener() { // from class: akb
                            public final void onClick(View view) {
                                tb4Var.d();
                            }
                        });
                        RecyclerView recyclerViewF = tb4Var.f(R.id.rv);
                        recyclerViewF.setLayoutManager(new LinearLayoutManager(context));
                        recyclerViewF.addItemDecoration(new ikb(n10.I(context, 0.5f), n10.I(context, 0.0f)));
                        SendVipDialog$vipDayPopup$2$1$3 sendVipDialog$vipDayPopup$2$1$3 = new SendVipDialog$vipDayPopup$2$1$3(R.layout.dialog_gift_number_item2, y42.d(new Integer[]{1, 2, 3, 4, 5, 6, 7}));
                        sendVipDialog$vipDayPopup$2$1$3.setOnItemClickListener(new rx0(sendVipDialog, 18, sendVipDialog$vipDayPopup$2$1$3, tb4Var));
                        recyclerViewF.setAdapter(sendVipDialog$vipDayPopup$2$1$3);
                        return tb4Var;
                    default:
                        Context context2 = sendVipDialog.getContext();
                        final tb4 tb4Var2 = new tb4(context2);
                        tb4Var2.h(R.layout.dialog_gift_number3);
                        tb4Var2.j = true;
                        tb4Var2.f = Dimens.dp2px(150.0f);
                        tb4Var2.c();
                        tb4Var2.e().setOnClickListener(new View.OnClickListener() { // from class: hkb
                            public final void onClick(View view) {
                                tb4Var2.d();
                            }
                        });
                        RecyclerView recyclerViewF2 = tb4Var2.f(R.id.rv);
                        recyclerViewF2.setLayoutManager(new LinearLayoutManager(context2));
                        recyclerViewF2.addItemDecoration(new jkb(n10.I(context2, 0.5f), n10.I(context2, 0.0f)));
                        SendVipDialog$vipLevelPopup$2$1$3 sendVipDialog$vipLevelPopup$2$1$3 = new SendVipDialog$vipLevelPopup$2$1$3(R.layout.dialog_gift_number_item2, y42.d(new Integer[]{1, 2, 3, 4, 5}));
                        sendVipDialog$vipLevelPopup$2$1$3.setOnItemClickListener(new rx0(sendVipDialog, 17, sendVipDialog$vipLevelPopup$2$1$3, tb4Var2));
                        recyclerViewF2.setAdapter(sendVipDialog$vipLevelPopup$2$1$3);
                        return tb4Var2;
                }
            }
        });
    }

    @Override // defpackage.z66
    public final void F1(List list) {
        SparseArray sparseArray = this.j;
        sparseArray.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VipProdBean vipProdBean = (VipProdBean) it.next();
            sparseArray.put(vipProdBean.getVipGrade(), vipProdBean);
        }
        U6();
    }

    public final void U6() {
        VipDetailInfo vipDetailInfo = this.n;
        if (vipDetailInfo != null) {
            if (vipDetailInfo.getFreeGiveCount() != 0) {
                xn3 xn3Var = this.k;
                if (xn3Var != null) {
                    xn3Var.d.setText(getResources().getString(R.string.vip_send_tip3, new Object[]{String.valueOf(vipDetailInfo.getGiveVipDays()), ric.b(vipDetailInfo.getGiveVipGrade(), "VIP")}));
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            ShareRoomUserFragment shareRoomUserFragment = this.i;
            if (shareRoomUserFragment == null) {
                Intrinsics.h("shareUserFragment");
                throw null;
            }
            int iMax = Math.max(1, shareRoomUserFragment.S6().size());
            VipProdBean vipProdBean = (VipProdBean) this.j.get(this.m);
            if (vipProdBean == null) {
                return;
            }
            xn3 xn3Var2 = this.k;
            if (xn3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            xn3Var2.d.setText(getResources().getString(R.string.vip_send_tip6, new Object[]{String.valueOf((vipDetailInfo.getDiscountPercent() * ((vipProdBean.getMoney() * this.l) * iMax)) / 100), String.valueOf(this.l), ric.b(this.m, "VIP")}));
        }
    }

    public final void V6(VipDetailInfo vipDetailInfo) {
        this.n = vipDetailInfo;
        xn3 xn3Var = this.k;
        if (xn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xn3Var.n.setText(StringUtils.INSTANCE.toRichText(R.string.vip_send_tip2, y42.d(new String[]{ric.b(vipDetailInfo.getVipGrade(), "VIP"), String.valueOf(vipDetailInfo.getFreeGiveCount()), ric.b(vipDetailInfo.getGiveVipGrade(), "VIP")}), y42.d(new Integer[]{-158705, -158705, -158705})));
        int freeGiveCount = vipDetailInfo.getFreeGiveCount();
        xn3 xn3Var2 = this.k;
        if (freeGiveCount > 0) {
            if (xn3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            xn3Var2.m.setText(R.string.vip_send_tip4);
            xn3 xn3Var3 = this.k;
            if (xn3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            xn3Var3.d.setText(getResources().getString(R.string.vip_send_tip3, new Object[]{String.valueOf(vipDetailInfo.getGiveVipDays()), ric.b(vipDetailInfo.getGiveVipGrade(), "VIP")}));
            xn3 xn3Var4 = this.k;
            if (xn3Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(xn3Var4.h);
            xn3 xn3Var5 = this.k;
            if (xn3Var5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(xn3Var5.b);
            xn3 xn3Var6 = this.k;
            if (xn3Var6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(xn3Var6.e);
            xn3 xn3Var7 = this.k;
            if (xn3Var7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(xn3Var7.c);
            xn3 xn3Var8 = this.k;
            if (xn3Var8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(xn3Var8.j);
            xn3 xn3Var9 = this.k;
            if (xn3Var9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(xn3Var9.k);
            xn3 xn3Var10 = this.k;
            if (xn3Var10 != null) {
                xn3Var10.i.setImageResource(0);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (xn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xn3Var2.m.setText(R.string.vip_send_tip5);
        xn3 xn3Var11 = this.k;
        if (xn3Var11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xn3Var11.h);
        xn3 xn3Var12 = this.k;
        if (xn3Var12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xn3Var12.b);
        xn3 xn3Var13 = this.k;
        if (xn3Var13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xn3Var13.e);
        xn3 xn3Var14 = this.k;
        if (xn3Var14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xn3Var14.c);
        xn3 xn3Var15 = this.k;
        if (xn3Var15 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xn3Var15.j);
        xn3 xn3Var16 = this.k;
        if (xn3Var16 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xn3Var16.k);
        int discountPercent = vipDetailInfo.getDiscountPercent();
        if (discountPercent == 50) {
            xn3 xn3Var17 = this.k;
            if (xn3Var17 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            xn3Var17.i.setImageResource(R.mipmap.ic_send_vip_off_50);
        } else if (discountPercent == 60) {
            xn3 xn3Var18 = this.k;
            if (xn3Var18 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            xn3Var18.i.setImageResource(R.mipmap.ic_send_vip_off_60);
        } else if (discountPercent != 70) {
            xn3 xn3Var19 = this.k;
            if (discountPercent != 80) {
                if (discountPercent != 90) {
                    if (xn3Var19 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    xn3Var19.i.setImageResource(0);
                } else {
                    if (xn3Var19 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    xn3Var19.i.setImageResource(R.mipmap.ic_send_vip_off_90);
                }
            } else {
                if (xn3Var19 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                xn3Var19.i.setImageResource(R.mipmap.ic_send_vip_off_80);
            }
        } else {
            xn3 xn3Var20 = this.k;
            if (xn3Var20 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            xn3Var20.i.setImageResource(R.mipmap.ic_send_vip_off_70);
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
        xn3 xn3VarBind = xn3.bind(layoutInflater.inflate(R.layout.dialog_send_vip, viewGroup, false));
        xn3VarBind.getClass();
        this.k = xn3VarBind;
        ConstraintLayout constraintLayout = xn3VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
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
            xn3 xn3Var = this.k;
            if (xn3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            TextView textView = xn3Var.j;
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
        xn3 xn3Var = this.k;
        if (xn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xn3Var.b.setText(BasicConfig.INSTANCE.getStringUsFromId(R.string.store_discount_day, new Object[]{1}));
        xn3 xn3Var2 = this.k;
        if (xn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xn3Var2.b.setOnClickListener(new View.OnClickListener() { // from class: bkb
            public final void onClick(View view2) {
                SendVipDialog sendVipDialog = this.a;
                tb4 tb4Var = (tb4) sendVipDialog.o.getValue();
                xn3 xn3Var3 = sendVipDialog.k;
                if (xn3Var3 != null) {
                    tb4Var.i(1, xn3Var3.b);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        xn3 xn3Var3 = this.k;
        if (xn3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xn3Var3.e.setOnClickListener(new View.OnClickListener() { // from class: ckb
            public final void onClick(View view2) {
                SendVipDialog sendVipDialog = this.a;
                tb4 tb4Var = (tb4) sendVipDialog.p.getValue();
                xn3 xn3Var4 = sendVipDialog.k;
                if (xn3Var4 != null) {
                    tb4Var.i(1, xn3Var4.e);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        ShareRoomUserFragment shareRoomUserFragment = new ShareRoomUserFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("type", 3);
        shareRoomUserFragment.setArguments(bundle2);
        this.i = shareRoomUserFragment;
        fo2.c(IPayCore.class).getWalletInfo();
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null && (vip = cacheLoginUserInfo.getVip()) != null) {
            V6(vip);
            SendVipPresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.a(vip.getDiscountPercent());
            }
        }
        a0 childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.a aVarF = zk3.f(childFragmentManager, childFragmentManager);
        xn3 xn3Var4 = this.k;
        if (xn3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int id = xn3Var4.f.getId();
        ShareRoomUserFragment shareRoomUserFragment2 = this.i;
        if (shareRoomUserFragment2 == null) {
            Intrinsics.h("shareUserFragment");
            throw null;
        }
        aVarF.e(id, shareRoomUserFragment2, "shareUserFragment");
        aVarF.i(true, true);
        getChildFragmentManager().g0("ShareRoomUserFragment_RESULT", this, new vda(this, 23));
        xn3 xn3Var5 = this.k;
        if (xn3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xn3Var5.d.setOnClickListener(new View.OnClickListener() { // from class: dkb
            public final void onClick(View view2) {
                String vipProdId;
                SendVipDialog sendVipDialog = this.a;
                ShareRoomUserFragment shareRoomUserFragment3 = sendVipDialog.i;
                if (shareRoomUserFragment3 == null) {
                    Intrinsics.h("shareUserFragment");
                    throw null;
                }
                List listS6 = shareRoomUserFragment3.S6();
                if (listS6.isEmpty()) {
                    SingleToastUtil.showToast(R.string.no_select_send_gift_people);
                    return;
                }
                VipDetailInfo vipDetailInfo = sendVipDialog.n;
                if (vipDetailInfo != null) {
                    jm3 dialogManager = sendVipDialog.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.p();
                    }
                    if (vipDetailInfo.getFreeGiveCount() > 0) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_send_VIP_button_1660);
                        SendVipPresenter mvpPresenter2 = sendVipDialog.getMvpPresenter();
                        if (mvpPresenter2 != null) {
                            mvpPresenter2.b(vipDetailInfo.getVipGrade(), listS6, true, vipDetailInfo.getGiveVipGrade(), vipDetailInfo.getGiveVipDays(), UiStateKt.toastDefault);
                            return;
                        }
                        return;
                    }
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_paid_VIP_1660);
                    int i = sendVipDialog.m;
                    if (i == 1) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Paid_VIP1_1660);
                    } else if (i == 2) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Paid_VIP2_1660);
                    } else if (i == 3) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Paid_VIP3_1660);
                    } else if (i == 4) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Paid_VIP4_1660);
                    } else if (i == 5) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Paid_VIP5_1660);
                    }
                    SendVipPresenter mvpPresenter3 = sendVipDialog.getMvpPresenter();
                    if (mvpPresenter3 != null) {
                        int vipGrade = vipDetailInfo.getVipGrade();
                        int i2 = sendVipDialog.m;
                        int i3 = sendVipDialog.l;
                        VipProdBean vipProdBean = (VipProdBean) sendVipDialog.j.get(i2);
                        if (vipProdBean == null || (vipProdId = vipProdBean.getVipProdId()) == null) {
                            vipProdId = UiStateKt.toastDefault;
                        }
                        mvpPresenter3.b(vipGrade, listS6, false, i2, i3, vipProdId);
                    }
                }
            }
        });
        xn3 xn3Var6 = this.k;
        if (xn3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xn3Var6.g.setOnClickListener(new View.OnClickListener() { // from class: ekb
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        xn3 xn3Var7 = this.k;
        if (xn3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xn3Var7.l.setOnClickListener(new View.OnClickListener() { // from class: fkb
            public final void onClick(View view2) {
                SendVipRecordDialog sendVipRecordDialog = new SendVipRecordDialog();
                a0 childFragmentManager2 = this.a.getChildFragmentManager();
                childFragmentManager2.getClass();
                sendVipRecordDialog.show(childFragmentManager2, "SendVipRecordDialog");
            }
        });
        xn3 xn3Var8 = this.k;
        if (xn3Var8 != null) {
            xn3Var8.c.setOnClickListener(new View.OnClickListener() { // from class: gkb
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
            xn3 xn3Var = this.k;
            if (xn3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            TextView textView = xn3Var.j;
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
        dismiss();
    }
}