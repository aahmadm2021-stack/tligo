package com.wooya.mobile.room.wishgift;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.wishgift.WishGiftGiftBean;
import com.tongdaxing.xchat_core.room.bean.wishgift.WishGiftListConfigBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.MinUserInfo;
import com.wooya.mobile.room.wishgift.WishGiftGiftMainUserDialog;
import com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.wallet.activity.WalletActivity;
import defpackage.ebc;
import defpackage.jpe;
import defpackage.kpe;
import defpackage.uwd;
import defpackage.v00;
import defpackage.y4e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.h0;

public final class WishGiftGiftMainUserDialog extends BaseWishGiftDialog {
    public com.wooya.mobile.room.wishgift.viewmodel.a d;

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        String nick;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1516844613);
        int i2 = (um5Var.h(this) ? 4 : 2) | i;
        final int i3 = 0;
        final int i4 = 1;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, -1693757482);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (objO == obj) {
                objO = new y4e(7);
                um5Var.k0(objO);
            }
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, com.wooya.mobile.room.wishgift.viewmodel.a.class, jz1VarF, (Function1) objO);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            this.d = (com.wooya.mobile.room.wishgift.viewmodel.a) dl6.W(hkaVar.b(com.wooya.mobile.room.wishgift.viewmodel.a.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            if (currentRoomInfo == null || (nick = currentRoomInfo.getNick()) == null) {
                nick = UiStateKt.toastDefault;
            }
            com.wooya.mobile.room.wishgift.viewmodel.a aVar = this.d;
            aVar.getClass();
            boolean zH = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH || objO2 == obj) {
                objO2 = new Function0(this) { // from class: hpe
                    public final /* synthetic */ WishGiftGiftMainUserDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i5 = i3;
                        WishGiftGiftMainUserDialog wishGiftGiftMainUserDialog = this.b;
                        switch (i5) {
                            case 0:
                                wishGiftGiftMainUserDialog.dismiss();
                                break;
                            default:
                                int i6 = WalletActivity.u;
                                Context contextRequireContext = wishGiftGiftMainUserDialog.requireContext();
                                contextRequireContext.getClass();
                                hda.S(contextRequireContext);
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zH2 = um5Var.h(this);
            Object objO3 = um5Var.O();
            if (zH2 || objO3 == obj) {
                objO3 = new Function1(this) { // from class: ipe
                    public final /* synthetic */ WishGiftGiftMainUserDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj2) {
                        int i5 = i3;
                        WishGiftGiftMainUserDialog wishGiftGiftMainUserDialog = this.b;
                        switch (i5) {
                            case 0:
                                long jLongValue = ((Long) obj2).longValue();
                                int i6 = UserInfoActivity.x;
                                Context contextRequireContext = wishGiftGiftMainUserDialog.requireContext();
                                contextRequireContext.getClass();
                                rv1.K(contextRequireContext, jLongValue);
                                break;
                            default:
                                Integer num = (Integer) obj2;
                                num.getClass();
                                wishGiftGiftMainUserDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("giftId", num)}), "WishGiftGiftMainUserDialog_RESULT");
                                wishGiftGiftMainUserDialog.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO3);
            }
            Function1 function1 = (Function1) objO3;
            boolean zH3 = um5Var.h(this);
            Object objO4 = um5Var.O();
            if (zH3 || objO4 == obj) {
                objO4 = new Function1(this) { // from class: ipe
                    public final /* synthetic */ WishGiftGiftMainUserDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj2) {
                        int i5 = i4;
                        WishGiftGiftMainUserDialog wishGiftGiftMainUserDialog = this.b;
                        switch (i5) {
                            case 0:
                                long jLongValue = ((Long) obj2).longValue();
                                int i6 = UserInfoActivity.x;
                                Context contextRequireContext = wishGiftGiftMainUserDialog.requireContext();
                                contextRequireContext.getClass();
                                rv1.K(contextRequireContext, jLongValue);
                                break;
                            default:
                                Integer num = (Integer) obj2;
                                num.getClass();
                                wishGiftGiftMainUserDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("giftId", num)}), "WishGiftGiftMainUserDialog_RESULT");
                                wishGiftGiftMainUserDialog.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO4);
            }
            Function1 function2 = (Function1) objO4;
            boolean zH4 = um5Var.h(this);
            Object objO5 = um5Var.O();
            if (zH4 || objO5 == obj) {
                objO5 = new Function0(this) { // from class: hpe
                    public final /* synthetic */ WishGiftGiftMainUserDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i5 = i4;
                        WishGiftGiftMainUserDialog wishGiftGiftMainUserDialog = this.b;
                        switch (i5) {
                            case 0:
                                wishGiftGiftMainUserDialog.dismiss();
                                break;
                            default:
                                int i6 = WalletActivity.u;
                                Context contextRequireContext = wishGiftGiftMainUserDialog.requireContext();
                                contextRequireContext.getClass();
                                hda.S(contextRequireContext);
                                break;
                        }
                        return Unit.a;
                    }
                };
                um5Var.k0(objO5);
            }
            v00.c(aVar, nick, function0, function1, function2, (Function0) objO5, um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 29);
        }
    }

    @Override // com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog
    public final void W6() {
        Object value;
        kpe kpeVar;
        q2c q2cVar;
        String text;
        List<WishGiftGiftBean> items;
        List listB;
        com.wooya.mobile.room.wishgift.viewmodel.a aVar = this.d;
        if (aVar != null) {
            h0 h0Var = aVar.c;
            do {
                value = h0Var.getValue();
                kpeVar = (kpe) value;
                q2cVar = kpeVar.e;
                q2cVar.clear();
                WishGiftListConfigBean wishGiftListConfigBean = AvRoomDataManager.get().getWishGiftListConfigBean();
                if (wishGiftListConfigBean != null && (items = wishGiftListConfigBean.getItems()) != null) {
                    ArrayList<WishGiftGiftBean> arrayList = new ArrayList();
                    for (Object obj : items) {
                        if (((WishGiftGiftBean) obj).getGiftId() > 0) {
                            arrayList.add(obj);
                        }
                    }
                    for (WishGiftGiftBean wishGiftGiftBean : arrayList) {
                        int giftId = wishGiftGiftBean.getGiftId();
                        String giftUrl = wishGiftGiftBean.getGiftUrl();
                        int giftPrice = wishGiftGiftBean.getGiftPrice();
                        int num = wishGiftGiftBean.getNum();
                        int totalNum = wishGiftGiftBean.getTotalNum();
                        if (wishGiftGiftBean.getUserId() == 0) {
                            listB = null;
                        } else {
                            MinUserInfo minUserInfo = new MinUserInfo();
                            minUserInfo.setUid(wishGiftGiftBean.getUserId());
                            minUserInfo.setAvatar(wishGiftGiftBean.getUserHead());
                            Unit unit = Unit.a;
                            listB = kotlin.collections.a.b(minUserInfo);
                        }
                        q2cVar.add(new jpe(giftId, giftUrl, giftPrice, num, totalNum, listB, wishGiftGiftBean.getUserId()));
                    }
                }
                WishGiftListConfigBean wishGiftListConfigBean2 = AvRoomDataManager.get().getWishGiftListConfigBean();
                if (TextUtils.isEmpty(wishGiftListConfigBean2 != null ? wishGiftListConfigBean2.getText() : null)) {
                    text = kpeVar.a;
                } else {
                    WishGiftListConfigBean wishGiftListConfigBean3 = AvRoomDataManager.get().getWishGiftListConfigBean();
                    if (wishGiftListConfigBean3 == null || (text = wishGiftListConfigBean3.getText()) == null) {
                        text = UiStateKt.toastDefault;
                    }
                }
            } while (!h0Var.j(value, kpe.a(kpeVar, text, 0, false, q2cVar, 14)));
        }
    }

    @Override // com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("WishGiftConfirmDialog_RESULT", this, new uwd(this, 22));
    }

    @co2(coreClientClass = IPayCoreClient.class)
    public final void onGetWalletInfo(WalletInfo walletInfo) {
        com.wooya.mobile.room.wishgift.viewmodel.a aVar;
        Object value;
        if (walletInfo == null || (aVar = this.d) == null) {
            return;
        }
        int i = (int) walletInfo.goldNum;
        h0 h0Var = aVar.c;
        do {
            value = h0Var.getValue();
        } while (!h0Var.j(value, kpe.a((kpe) value, null, i, false, null, 29)));
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        fo2.c(IPayCore.class).getWalletInfo();
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        View viewFindViewById = dialog != null ? dialog.findViewById(R.id.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout == null) {
            return;
        }
        BottomSheetBehavior.C(frameLayout).L = false;
    }

    @co2(coreClientClass = IPayCoreClient.class)
    public final void onWalletInfoUpdate(WalletInfo walletInfo) {
        com.wooya.mobile.room.wishgift.viewmodel.a aVar;
        Object value;
        if (walletInfo == null || (aVar = this.d) == null) {
            return;
        }
        int i = (int) walletInfo.goldNum;
        h0 h0Var = aVar.c;
        do {
            value = h0Var.getValue();
        } while (!h0Var.j(value, kpe.a((kpe) value, null, i, false, null, 29)));
    }
}