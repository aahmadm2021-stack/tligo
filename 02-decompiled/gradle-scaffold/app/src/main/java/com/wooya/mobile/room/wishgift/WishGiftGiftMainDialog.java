package com.wooya.mobile.room.wishgift;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.animation.f;
import androidx.compose.animation.l;
import androidx.compose.runtime.j;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.wishgift.WishGiftGiftBean;
import com.tongdaxing.xchat_core.room.bean.wishgift.WishGiftListConfigBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.MinUserInfo;
import com.wooya.mobile.room.wishgift.WishGiftGiftMainDialog;
import com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog;
import com.wooya.mobile.room.wishgift.viewmodel.a;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.ape;
import defpackage.b9e;
import defpackage.dc;
import defpackage.jpe;
import defpackage.kgc;
import defpackage.kpe;
import defpackage.r71;
import defpackage.v71;
import defpackage.ye2;
import defpackage.yoe;
import defpackage.zoe;
import io.agora.rtc2.Constants;
import io.agora.rtc2.internal.AudioRoutingController;
import io.agora.rtc2.internal.Marshallable;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.h0;

public final class WishGiftGiftMainDialog extends BaseWishGiftDialog {
    public com.wooya.mobile.room.wishgift.viewmodel.a d;
    public final ta7 e = kotlin.a.b(new zoe(this, 0));

    @Override // com.wooya.mobile.base.fragment.BaseComposeBottomSheetDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        WishGiftGiftMainDialog wishGiftGiftMainDialog;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1656643621);
        int i2 = 2;
        int i3 = (um5Var.h(this) ? 4 : 2) | i;
        final byte b = 0;
        final int i4 = 1;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, 1398349336);
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            Object obj = id2.a;
            if (zH || objO == obj) {
                objO = new Function1(this) { // from class: gpe
                    public final /* synthetic */ WishGiftGiftMainDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj2) {
                        int i5 = b;
                        WishGiftGiftMainDialog wishGiftGiftMainDialog2 = this.b;
                        switch (i5) {
                            case 0:
                                ((mv2) obj2).getClass();
                                Bundle arguments = wishGiftGiftMainDialog2.getArguments();
                                return new a(arguments != null ? arguments.getBoolean("isEdit") : true);
                            default:
                                long jLongValue = ((Long) obj2).longValue();
                                int i6 = UserInfoActivity.x;
                                Context contextRequireContext = wishGiftGiftMainDialog2.requireContext();
                                contextRequireContext.getClass();
                                rv1.K(contextRequireContext, jLongValue);
                                return Unit.a;
                        }
                    }
                };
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
            com.wooya.mobile.room.wishgift.viewmodel.a aVar = (com.wooya.mobile.room.wishgift.viewmodel.a) dl6.W(hkaVar.b(com.wooya.mobile.room.wishgift.viewmodel.a.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var);
            this.d = aVar;
            boolean zH2 = um5Var.h(this);
            Object objO2 = um5Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new zoe(this, i4);
                um5Var.k0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zH3 = um5Var.h(this);
            Object objO3 = um5Var.O();
            if (zH3 || objO3 == obj) {
                objO3 = new a(this, b);
                um5Var.k0(objO3);
            }
            Function0 function1 = (Function0) objO3;
            boolean zH4 = um5Var.h(this);
            Object objO4 = um5Var.O();
            if (zH4 || objO4 == obj) {
                objO4 = new zoe(this, i2);
                um5Var.k0(objO4);
            }
            Function0 function2 = (Function0) objO4;
            boolean zH5 = um5Var.h(this);
            Object objO5 = um5Var.O();
            if (zH5 || objO5 == obj) {
                objO5 = new ape(this, i4, b);
                um5Var.k0(objO5);
            }
            Function2 function3 = (Function2) objO5;
            boolean zH6 = um5Var.h(this);
            Object objO6 = um5Var.O();
            if (zH6 || objO6 == obj) {
                objO6 = new ape(this, i2, b);
                um5Var.k0(objO6);
            }
            Function2 function4 = (Function2) objO6;
            boolean zH7 = um5Var.h(this);
            Object objO7 = um5Var.O();
            if (zH7 || objO7 == obj) {
                objO7 = new Function1(this) { // from class: gpe
                    public final /* synthetic */ WishGiftGiftMainDialog b;

                    {
                        this.b = this;
                    }

                    public final Object invoke(Object obj2) {
                        int i5 = i4;
                        WishGiftGiftMainDialog wishGiftGiftMainDialog2 = this.b;
                        switch (i5) {
                            case 0:
                                ((mv2) obj2).getClass();
                                Bundle arguments = wishGiftGiftMainDialog2.getArguments();
                                return new a(arguments != null ? arguments.getBoolean("isEdit") : true);
                            default:
                                long jLongValue = ((Long) obj2).longValue();
                                int i6 = UserInfoActivity.x;
                                Context contextRequireContext = wishGiftGiftMainDialog2.requireContext();
                                contextRequireContext.getClass();
                                rv1.K(contextRequireContext, jLongValue);
                                return Unit.a;
                        }
                    }
                };
                um5Var.k0(objO7);
            }
            wishGiftGiftMainDialog = this;
            wishGiftGiftMainDialog.Y6(aVar, function0, function1, function2, function3, function4, (Function1) objO7, um5Var, 8 | ((i3 << 21) & 29360128));
        } else {
            wishGiftGiftMainDialog = this;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ape(wishGiftGiftMainDialog, i);
        }
    }

    @Override // com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog
    public final void W6() {
        ArrayList arrayList;
        Object next;
        List listB;
        List<WishGiftGiftBean> items;
        com.wooya.mobile.room.wishgift.viewmodel.a aVar = this.d;
        if (aVar == null) {
            return;
        }
        WishGiftListConfigBean wishGiftListConfigBean = AvRoomDataManager.get().getWishGiftListConfigBean();
        if (wishGiftListConfigBean == null || (items = wishGiftListConfigBean.getItems()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : items) {
                if (((WishGiftGiftBean) obj).getGiftId() > 0) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        h0 h0Var = aVar.c;
        while (true) {
            Object value = h0Var.getValue();
            kpe kpeVar = (kpe) value;
            q2c q2cVar = kpeVar.e;
            int size = q2cVar.size();
            int i = 0;
            while (i < size) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((WishGiftGiftBean) next).getGiftId() != ((jpe) q2cVar.get(i)).a);
                WishGiftGiftBean wishGiftGiftBean = (WishGiftGiftBean) next;
                if (wishGiftGiftBean != null) {
                    jpe jpeVar = (jpe) q2cVar.get(i);
                    int giftId = wishGiftGiftBean.getGiftId();
                    String giftUrl = wishGiftGiftBean.getGiftUrl();
                    int giftPrice = wishGiftGiftBean.getGiftPrice();
                    int num = wishGiftGiftBean.getNum();
                    if (wishGiftGiftBean.getUserId() == 0) {
                        listB = null;
                    } else {
                        MinUserInfo minUserInfo = new MinUserInfo();
                        minUserInfo.setUid(wishGiftGiftBean.getUserId());
                        minUserInfo.setAvatar(wishGiftGiftBean.getUserHead());
                        Unit unit = Unit.a;
                        listB = kotlin.collections.a.b(minUserInfo);
                    }
                    q2cVar.set(i, jpe.a(jpeVar, giftId, giftUrl, giftPrice, num, 0, listB, wishGiftGiftBean.getUserId(), 16));
                } else {
                    arrayList = arrayList;
                }
                i++;
                arrayList = arrayList;
            }
            ArrayList arrayList2 = arrayList;
            Unit unit2 = Unit.a;
            if (h0Var.j(value, kpe.a(kpeVar, null, 0, false, q2cVar, 15))) {
                return;
            } else {
                arrayList = arrayList2;
            }
        }
    }

    public final void X6(final kpe kpeVar, final Function0 function0, Function0 function1, final Function0 function2, final Function2 function3, final Function2 function4, final Function1 function5, final Function0 function6, Function1 function7, final Function1 function8, final Function1 function9, kd2 kd2Var, final int i, final int i2) {
        int i3;
        int i4;
        final Function0 function10;
        Function1 function11;
        Object obj;
        Function0 function12;
        Function2 function13;
        um5 um5Var;
        int i5;
        androidx.compose.ui.graphics.painter.a aVarE0;
        o11 o11Var = kd6.e;
        kpeVar.getClass();
        q2c q2cVar = kpeVar.e;
        boolean z = kpeVar.d;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(124312448);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? um5Var2.f(kpeVar) : um5Var2.h(kpeVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= um5Var2.h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= um5Var2.h(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= um5Var2.h(function2) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL;
        }
        if ((i & 24576) == 0) {
            i3 |= um5Var2.h(function3) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE;
        }
        if ((i & 196608) == 0) {
            i3 |= um5Var2.h(function4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= um5Var2.h(function5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= um5Var2.h(function6) ? AudioRoutingController.DEVICE_OUTPUT_OUT_IP : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= um5Var2.h(function7) ? AudioRoutingController.DEVICE_OUT_USB_HEADSET : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= um5Var2.h(function8) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (um5Var2.h(function9) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= um5Var2.h(this) ? 32 : 16;
        }
        int i6 = 19;
        if (um5Var2.R(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            Object objO = um5Var2.O();
            rs7 rs7Var = id2.a;
            if (objO == rs7Var) {
                obj = objO;
                rw8 rw8Var = new rw8(Boolean.FALSE);
                rw8Var.a(Boolean.TRUE);
                um5Var2.k0(rw8Var);
                obj = rw8Var;
            }
            obj = objO;
            rw8 rw8Var2 = (rw8) obj;
            Object objO2 = um5Var2.O();
            if (objO2 == rs7Var) {
                objO2 = qi2.E(Boolean.FALSE);
                um5Var2.k0(objO2);
            }
            mw8 mw8Var = (mw8) objO2;
            d84 d84Var = te2.h;
            ee3 ee3Var = (ee3) um5Var2.j(d84Var);
            bl8 bl8Var = bl8.a;
            ee3 ee3Var2 = ee3Var;
            el8 el8VarE = od6.e(bzb.f(bl8Var), (rid) null, 3);
            d84 d84Var2 = fp.b;
            el8 el8VarG = bzb.g(el8VarE, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 507) / 375.0f));
            o11 o11Var2 = kd6.c;
            p68 p68VarC = ka1.c(o11Var2, false);
            int iHashCode = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY = um5Var2.y();
            el8 el8VarA = rja.A(um5Var2, el8VarG);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean zC = um5Var2.C();
            Function0 function14 = d67.T;
            if (zC) {
                um5Var2.k(function14);
            } else {
                um5Var2.n0();
            }
            Function2 function15 = e08.i;
            ep.P(um5Var2, p68VarC, function15);
            Function2 function16 = e08.h;
            ep.P(um5Var2, oq9VarY, function16);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function17 = function16;
            q62 q62Var = e08.j;
            ep.P(um5Var2, numValueOf, q62Var);
            ep.N(um5Var2);
            Function2 function18 = e08.g;
            ep.P(um5Var2, el8VarA, function18);
            n10.f(wt6.o0(um5Var2, R.mipmap.ic_wish_gift_main_bg2), UiStateKt.toastDefault, bzb.d(bl8Var), (wl) null, km2.g, 0.0f, (m52) null, um5Var2, 25016, 104);
            o11 o11Var3 = kd6.d;
            Function2 function19 = function18;
            wa1 wa1Var = wa1.a;
            q62 q62Var2 = q62Var;
            n10.f(n10.e0(R.mipmap.ic_wish_title, um5Var2, 0), UiStateKt.toastDefault, bzb.n(n10.d0(wa1Var.a(bl8Var, o11Var3), 0.0f, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 43) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 176) / 375.0f)), (wl) null, km2.d, 0.0f, (m52) null, um5Var2, 24632, 104);
            int i7 = 8;
            el8 el8VarF = wt6.f(um5Var2, bzb.l(n10.d0(wa1Var.a(bl8Var, o11Var2), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 106) / 375.0f), 0.0f, 0.0f, 12), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f)));
            boolean z2 = (i3 & 112) == 32;
            Object objO3 = um5Var2.O();
            if (z2 || objO3 == rs7Var) {
                objO3 = new yoe(2, function0);
                um5Var2.k0(objO3);
            }
            n10.f(n10.e0(R.mipmap.ic_wish_gift_back, um5Var2, 0), UiStateKt.toastDefault, ml2.m(el8VarF, false, (String) null, (Function0) objO3, 15), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var2, 56, 120);
            int i8 = 10;
            if (z) {
                um5Var2.a0(1223983359);
                el8 el8VarL = bzb.l(n10.d0(wa1Var.a(bl8Var, o11Var), 0.0f, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 106) / 375.0f), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 9), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f));
                boolean z3 = (i3 & 7168) == 2048;
                Object objO4 = um5Var2.O();
                if (z3 || objO4 == rs7Var) {
                    objO4 = new yoe(3, function2);
                    um5Var2.k0(objO4);
                }
                el8 el8VarM = ml2.m(el8VarL, false, (String) null, (Function0) objO4, 15);
                if (((Boolean) this.e.getValue()).booleanValue()) {
                    um5Var2.a0(1009325318);
                    aVarE0 = n10.e0(R.mipmap.ic_wish_gift_close, um5Var2, 0);
                } else {
                    um5Var2.a0(1009326965);
                    aVarE0 = n10.e0(R.mipmap.ic_wish_gift_delete, um5Var2, 0);
                }
                um5Var2.s();
                n10.f(aVarE0, UiStateKt.toastDefault, el8VarM, (wl) null, (lm2) null, 0.0f, (m52) null, um5Var2, 56, 120);
                um5Var2.s();
                function12 = function14;
                function13 = function15;
            } else {
                um5Var2.a0(1224608629);
                if (((Boolean) mw8Var.getValue()).booleanValue()) {
                    um5Var2.a0(1225144402);
                    el8 el8VarB = d60.B(bzb.m(n10.d0(wa1Var.a(bl8Var, o11Var), 0.0f, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 106) / 375.0f), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 9), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 122) / 375.0f)), n10.e0(R.mipmap.ic_wish_gift_menu_bg, um5Var2, 0), (lm2) null, 0.0f, (m52) null, 62);
                    k62 k62VarA = i62.a(y00.c, kd6.o, um5Var2, 0);
                    int iHashCode2 = Long.hashCode(t23.p(um5Var2));
                    oq9 oq9VarY2 = um5Var2.y();
                    el8 el8VarA2 = rja.A(um5Var2, el8VarB);
                    um5Var2.e0();
                    if (um5Var2.C()) {
                        function12 = function14;
                        um5Var2.k(function12);
                    } else {
                        function12 = function14;
                        um5Var2.n0();
                    }
                    function13 = function15;
                    ep.P(um5Var2, k62VarA, function13);
                    ep.P(um5Var2, oq9VarY2, function17);
                    z8.v(iHashCode2, um5Var2, q62Var2, um5Var2);
                    function19 = function19;
                    ep.P(um5Var2, el8VarA2, function19);
                    el8 el8VarL2 = bzb.l(bl8Var, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f));
                    Object objO5 = um5Var2.O();
                    if (objO5 == rs7Var) {
                        objO5 = new kgc(mw8Var, 11);
                        um5Var2.k0(objO5);
                    }
                    function17 = function17;
                    q62Var2 = q62Var2;
                    n10.f(n10.e0(R.mipmap.ic_wish_gift_close, um5Var2, 0), UiStateKt.toastDefault, ml2.m(el8VarL2, false, (String) null, (Function0) objO5, 15), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var2, 56, 120);
                    el8 el8VarL3 = bzb.l(bl8Var, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f));
                    boolean z4 = (29360128 & i3) == 8388608;
                    Object objO6 = um5Var2.O();
                    if (z4 || objO6 == rs7Var) {
                        objO6 = new dc(function6, mw8Var, i7);
                        um5Var2.k0(objO6);
                    }
                    n10.f(n10.e0(R.mipmap.ic_wish_gift_menu_edit, um5Var2, 0), UiStateKt.toastDefault, ml2.m(el8VarL3, false, (String) null, (Function0) objO6, 15), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var2, 56, 120);
                    el8 el8VarL4 = bzb.l(bl8Var, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f));
                    boolean z5 = (i3 & 7168) == 2048;
                    Object objO7 = um5Var2.O();
                    if (z5 || objO7 == rs7Var) {
                        objO7 = new dc(function2, mw8Var, 9);
                        um5Var2.k0(objO7);
                    }
                    n10.f(n10.e0(R.mipmap.ic_wish_gift_menu_delete, um5Var2, 0), UiStateKt.toastDefault, ml2.m(el8VarL4, false, (String) null, (Function0) objO7, 15), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var2, 56, 120);
                    um5Var2.r();
                    um5Var2.s();
                } else {
                    um5Var2.a0(1224604041);
                    el8 el8VarL5 = bzb.l(n10.d0(wa1Var.a(bl8Var, o11Var), 0.0f, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 106) / 375.0f), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 9), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f));
                    Object objO8 = um5Var2.O();
                    if (objO8 == rs7Var) {
                        objO8 = new kgc(mw8Var, i8);
                        um5Var2.k0(objO8);
                    }
                    n10.f(n10.e0(R.mipmap.ic_wish_gift_menu, um5Var2, 0), UiStateKt.toastDefault, ml2.m(el8VarL5, false, (String) null, (Function0) objO8, 15), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var2, 56, 120);
                    um5Var2.s();
                    function12 = function14;
                    function13 = function15;
                }
                um5Var2.s();
            }
            el8 el8VarM2 = bzb.m(d60.B(n10.d0(wa1Var.a(bl8Var, o11Var3), 0.0f, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 147) / 375.0f), 0.0f, 0.0f, 13), n10.e0(R.mipmap.ic_wish_gift_edit_bg, um5Var2, 0), (lm2) null, 0.0f, (m52) null, 62), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 250) / 375.0f), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 38) / 375.0f));
            o11 o11Var4 = kd6.g;
            p68 p68VarC2 = ka1.c(o11Var4, false);
            int iHashCode3 = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY3 = um5Var2.y();
            el8 el8VarA3 = rja.A(um5Var2, el8VarM2);
            um5Var2.e0();
            if (um5Var2.C()) {
                um5Var2.k(function12);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC2, function13);
            Function2 function20 = function17;
            ep.P(um5Var2, oq9VarY3, function20);
            q62 q62Var3 = q62Var2;
            z8.v(iHashCode3, um5Var2, q62Var3, um5Var2);
            Function2 function21 = function19;
            ep.P(um5Var2, el8VarA3, function21);
            l06.c(wt6.g(bl8Var), rja.H(um5Var2, R.string.wish_gift_gift_title), n43.B(um5Var2, 16), n10.d(2153254338L), new c7d(n10.d(4294961422L), 0L, g95.g, 0L, 0L, (lpb) null, 0, 0L, (mx9) null, (ri7) null, 16777210), false, um5Var2, 27648, 32);
            um5Var2.r();
            int i9 = i3;
            el8 el8VarF2 = bzb.f(n10.b0(n10.d0(wa1Var.a(bl8Var, o11Var3), 0.0f, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 201) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 2));
            p68 p68VarC3 = ka1.c(o11Var4, false);
            int iHashCode4 = Long.hashCode(t23.p(um5Var2));
            oq9 oq9VarY4 = um5Var2.y();
            el8 el8VarA4 = rja.A(um5Var2, el8VarF2);
            um5Var2.e0();
            if (um5Var2.C()) {
                um5Var2.k(function12);
            } else {
                um5Var2.n0();
            }
            ep.P(um5Var2, p68VarC3, function13);
            ep.P(um5Var2, oq9VarY4, function20);
            z8.v(iHashCode4, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA4, function21);
            if (z) {
                um5Var2.a0(-1294571697);
                el8 el8VarF3 = bzb.f(bzb.p(n10.b0(bl8Var, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 2), 3));
                String str = kpeVar.a;
                long jB = n43.B(um5Var2, 10);
                long j = k52.c;
                c7d c7dVar = new c7d(j, jB, (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16740348);
                g3c g3cVar = new g3c(j);
                boolean z6 = (i9 & 234881024) == 67108864;
                Object objO9 = um5Var2.O();
                if (z6 || objO9 == rs7Var) {
                    function11 = function7;
                    objO9 = new v71(i6, function11);
                    um5Var2.k0(objO9);
                } else {
                    function11 = function7;
                }
                c01.b(str, (Function1) objO9, el8VarF3, false, c7dVar, (zy6) null, (xy6) null, false, 1, 0, (qvd) null, (Function1) null, (pv8) null, g3cVar, t23.A(1102871621, new rd0(kpeVar, 11), um5Var2), um5Var2, 805306368, 221184, 15832);
                um5Var2.s();
                um5Var = um5Var2;
            } else {
                function11 = function7;
                um5Var2.a0(-1292859350);
                c6d.a(rja.H(um5Var2, R.string.wish_gift_main_tip), bzb.f(wt6.g(bl8Var)), 0L, (rk0) null, 0L, (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(k52.c(0.5f, k52.c), n43.B(um5Var2, 10), (g95) null, 0L, 0L, (lpb) null, 3, 0L, (mx9) null, (ri7) null, 16744444), um5Var2, 0, 24576, 114684);
                um5Var = um5Var2;
                um5Var.s();
            }
            um5Var.r();
            el8 el8VarF4 = bzb.f(n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 238) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f), 0.0f, 2));
            p68 p68VarC4 = ka1.c(o11Var3, false);
            int iHashCode5 = Long.hashCode(t23.p(um5Var));
            oq9 oq9VarY5 = um5Var.y();
            el8 el8VarA5 = rja.A(um5Var, el8VarF4);
            um5Var.e0();
            if (um5Var.C()) {
                um5Var.k(function12);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC4, function13);
            ep.P(um5Var, oq9VarY5, function20);
            z8.v(iHashCode5, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA5, function21);
            el8 el8VarQ = bzb.q(bl8Var, 3);
            if (q2cVar.size() == 3) {
                um5Var.a0(-744296033);
                i5 = ((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 20;
            } else {
                um5Var.a0(-744295649);
                i5 = ((Context) um5Var.j(d84Var2)).getResources().getDisplayMetrics().widthPixels * 50;
            }
            float fN0 = ((ee3) um5Var.j(d84Var)).n0(i5 / 375.0f);
            um5Var.s();
            o4b o4bVarA = n4b.a(new v30(fN0, new kn(25)), kd6.m, um5Var, 48);
            int iHashCode6 = Long.hashCode(t23.p(um5Var));
            oq9 oq9VarY6 = um5Var.y();
            el8 el8VarA6 = rja.A(um5Var, el8VarQ);
            um5Var.e0();
            if (um5Var.C()) {
                um5Var.k(function12);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, function13);
            ep.P(um5Var, oq9VarY6, function20);
            z8.v(iHashCode6, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA6, function21);
            um5Var.a0(2010821304);
            Iterator it = q2cVar.iterator();
            final int i10 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    y42.n();
                    throw null;
                }
                final jpe jpeVar = (jpe) next;
                int i12 = i10 * 150;
                int i13 = 4;
                rid ridVarV = wr0.V(FaceShapeAreaOptions.FACE_SHAPE_AREA_MOUTHSCALE, i12, (lb4) null, 4);
                ee3 ee3Var3 = ee3Var2;
                boolean zF = um5Var.f(ee3Var3);
                Object objO10 = um5Var.O();
                if (zF || objO10 == rs7Var) {
                    objO10 = new r71(ee3Var3, i13);
                    um5Var.k0(objO10);
                }
                androidx.compose.animation.a.h(q4b.a, rw8Var2, bl8Var, l.q(ridVarV, (Function1) objO10).a(l.g(wr0.V(FaceShapeAreaOptions.FACE_SHAPE_AREA_MOUTHSCALE, i12, (lb4) null, 4), 2)), (el4) null, (String) null, t23.A(-769335187, new nj5() { // from class: dpe
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        um5 um5Var3 = (kd2) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        ((f) obj2).getClass();
                        um5 um5Var4 = um5Var3;
                        if (um5Var4.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                            boolean z7 = kpeVar.d;
                            final jpe jpeVar2 = jpeVar;
                            int i14 = jpeVar2.a;
                            String str2 = jpeVar2.b;
                            int i15 = jpeVar2.c;
                            int i16 = jpeVar2.d;
                            int i17 = jpeVar2.e;
                            long j2 = jpeVar2.g;
                            List list = jpeVar2.f;
                            final Function2 function22 = function3;
                            boolean zF2 = um5Var4.f(function22) | um5Var4.h(jpeVar2);
                            final int i18 = i10;
                            boolean zD = zF2 | um5Var4.d(i18);
                            Object objO11 = um5Var4.O();
                            Object obj5 = id2.a;
                            if (zD || objO11 == obj5) {
                                final int i19 = 0;
                                objO11 = new Function0() { // from class: fpe
                                    public final Object invoke() {
                                        int i20 = i19;
                                        int i21 = i18;
                                        jpe jpeVar3 = jpeVar2;
                                        Function2 function23 = function22;
                                        switch (i20) {
                                            case 0:
                                                function23.invoke(jpeVar3, Integer.valueOf(i21));
                                                break;
                                            default:
                                                function23.invoke(jpeVar3, Integer.valueOf(i21));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                um5Var4.k0(objO11);
                            }
                            Function0 function23 = (Function0) objO11;
                            final Function2 function24 = function4;
                            boolean zF3 = um5Var4.f(function24) | um5Var4.h(jpeVar2) | um5Var4.d(i18);
                            Object objO12 = um5Var4.O();
                            if (zF3 || objO12 == obj5) {
                                final int i20 = 1;
                                objO12 = new Function0() { // from class: fpe
                                    public final Object invoke() {
                                        int i21 = i20;
                                        int i22 = i18;
                                        jpe jpeVar3 = jpeVar2;
                                        Function2 function25 = function24;
                                        switch (i21) {
                                            case 0:
                                                function25.invoke(jpeVar3, Integer.valueOf(i22));
                                                break;
                                            default:
                                                function25.invoke(jpeVar3, Integer.valueOf(i22));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                um5Var4.k0(objO12);
                            }
                            Function0 function25 = (Function0) objO12;
                            Function1 function26 = function5;
                            boolean zF4 = um5Var4.f(function26);
                            Object objO13 = um5Var4.O();
                            if (zF4 || objO13 == obj5) {
                                objO13 = new v71(20, function26);
                                um5Var4.k0(objO13);
                            }
                            Function1 function27 = (Function1) objO13;
                            Function1 function28 = function8;
                            boolean zF5 = um5Var4.f(function28) | um5Var4.d(i18);
                            Object objO14 = um5Var4.O();
                            if (zF5 || objO14 == obj5) {
                                objO14 = new gw2(function28, i18, 6);
                                um5Var4.k0(objO14);
                            }
                            Function0 function29 = (Function0) objO14;
                            Function1 function30 = function9;
                            boolean zF6 = um5Var4.f(function30) | um5Var4.d(i18);
                            Object objO15 = um5Var4.O();
                            if (zF6 || objO15 == obj5) {
                                objO15 = new gw2(function30, i18, 7);
                                um5Var4.k0(objO15);
                            }
                            c03.e(true, z7, i18, i14, str2, i15, i16, i17, j2, list, function23, function25, function27, function29, (Function0) objO15, (Function1) null, um5Var4, 6, Constants.EAR_MONITORING_FILTER_REUSE_POST_PROCESSING_FILTER);
                        } else {
                            um5Var4.U();
                        }
                        return Unit.a;
                    }
                }, um5Var), um5Var, 1573254, 24);
                it = it;
                i10 = i11;
                ee3Var2 = ee3Var3;
                rs7Var = rs7Var;
            }
            um5Var2 = um5Var;
            rs7 rs7Var2 = rs7Var;
            um5Var2.s();
            um5Var2.r();
            um5Var2.r();
            if (z) {
                um5Var2.a0(1233581796);
                el8 el8VarD0 = n10.d0(wa1Var.a(bl8Var, kd6.j), 0.0f, 0.0f, 0.0f, ((ee3) um5Var2.j(te2.h)).n0((((Context) um5Var2.j(fp.b)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f), 7);
                String strH = rja.H(um5Var2, R.string.finish);
                boolean z7 = (i9 & 896) == 256;
                Object objO11 = um5Var2.O();
                if (z7 || objO11 == rs7Var2) {
                    function10 = function1;
                    objO11 = new yoe(4, function10);
                    um5Var2.k0(objO11);
                } else {
                    function10 = function1;
                }
                c03.c(0, um5Var2, el8VarD0, strH, (Function0) objO11);
                um5Var2.s();
            } else {
                function10 = function1;
                um5Var2.a0(1233893160);
                um5Var2.s();
            }
            um5Var2.r();
        } else {
            function10 = function1;
            function11 = function7;
            um5Var2.U();
        }
        wga wgaVarT = um5Var2.t();
        if (wgaVarT != null) {
            final Function1 function22 = function11;
            wgaVarT.e(new Function2() { // from class: epe
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iX = hda.X(i | 1);
                    int iX2 = hda.X(i2);
                    this.a.X6(kpeVar, function0, function10, function2, function3, function4, function5, function6, function22, function8, function9, (kd2) obj2, iX, iX2);
                    return Unit.a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0127  */
    /* JADX WARN: Code duplicated, block: B:108:0x013f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0145 A[PHI: r20
      0x0145: PHI (r20v3 kotlin.jvm.functions.Function0) = (r20v0 kotlin.jvm.functions.Function0), (r20v4 kotlin.jvm.functions.Function0) binds: [B:109:0x0143, B:107:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x0147  */
    /* JADX WARN: Code duplicated, block: B:114:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x0153  */
    /* JADX WARN: Code duplicated, block: B:120:0x0161  */
    /* JADX WARN: Code duplicated, block: B:122:0x0167  */
    /* JADX WARN: Code duplicated, block: B:128:0x0176 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x0178  */
    public final void Y6(final com.wooya.mobile.room.wishgift.viewmodel.a aVar, Function0 function0, Function0 function1, Function0 function2, Function2 function3, Function2 function4, Function1 function5, kd2 kd2Var, int i) {
        int i2;
        kd2 kd2Var2;
        int i3;
        boolean z;
        Object objO;
        Function0 function6;
        boolean z2;
        Object objO2;
        boolean z3;
        Object objO3;
        kd2 kd2Var3 = (um5) kd2Var;
        kd2Var3.c0(-2119157651);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? kd2Var3.f(aVar) : kd2Var3.h(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= kd2Var3.h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= kd2Var3.h(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= kd2Var3.h(function2) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL;
        }
        if ((i & 24576) == 0) {
            i2 |= kd2Var3.h(function3) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE;
        }
        if ((196608 & i) == 0) {
            i2 |= kd2Var3.h(function4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= kd2Var3.h(function5) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= kd2Var3.h(this) ? AudioRoutingController.DEVICE_OUTPUT_OUT_IP : 4194304;
        }
        if (kd2Var3.R(i2 & 1, (4793491 & i2) != 4793490)) {
            kd2Var3.W();
            if ((i & 1) != 0 && !kd2Var3.A()) {
                kd2Var3.U();
            }
            kd2Var3.q();
            kpe kpeVar = (kpe) j.a(aVar.d, kd2Var3).getValue();
            int i4 = (i2 & 14) ^ 6;
            boolean z4 = (i4 > 4 && kd2Var3.h(aVar)) || (i2 & 6) == 4;
            Object objO4 = kd2Var3.O();
            Object obj = id2.a;
            if (z4 || objO4 == obj) {
                objO4 = new b9e(aVar, 2);
                kd2Var3.k0(objO4);
            }
            Function0 function7 = (Function0) objO4;
            if (i4 <= 4 || !kd2Var3.h(aVar)) {
                i3 = i2;
                if ((i3 & 6) != 4) {
                    z = false;
                }
                objO = kd2Var3.O();
                if (z || objO == obj) {
                    final int i5 = 0;
                    objO = new Function1() { // from class: bpe
                        public final Object invoke(Object obj2) {
                            Object value;
                            Object value2;
                            kpe kpeVar2;
                            q2c q2cVar;
                            Object value3;
                            kpe kpeVar3;
                            q2c q2cVar2;
                            int i6 = i5;
                            a aVar2 = aVar;
                            switch (i6) {
                                case 0:
                                    String str = (String) obj2;
                                    str.getClass();
                                    if (str.length() <= 50) {
                                        h0 h0Var = aVar2.c;
                                        do {
                                            value = h0Var.getValue();
                                        } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                    }
                                    break;
                                case 1:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    h0 h0Var2 = aVar2.c;
                                    jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                    if (jpeVar != null) {
                                        do {
                                            value2 = h0Var2.getValue();
                                            kpeVar2 = (kpe) value2;
                                            q2cVar = kpeVar2.e;
                                            q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                            Unit unit = Unit.a;
                                        } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                    }
                                    break;
                                default:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    h0 h0Var3 = aVar2.c;
                                    jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                    if (jpeVar2 != null) {
                                        do {
                                            value3 = h0Var3.getValue();
                                            kpeVar3 = (kpe) value3;
                                            q2cVar2 = kpeVar3.e;
                                            q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                            Unit unit2 = Unit.a;
                                        } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    kd2Var3.k0(objO);
                }
                Function1 function8 = (Function1) objO;
                if (i4 > 4 || !kd2Var3.h(aVar)) {
                    function6 = function7;
                    if ((i3 & 6) != 4) {
                        z2 = false;
                    }
                    objO2 = kd2Var3.O();
                    if (z2 || objO2 == obj) {
                        final int i6 = 1;
                        objO2 = new Function1() { // from class: bpe
                            public final Object invoke(Object obj2) {
                                Object value;
                                Object value2;
                                kpe kpeVar2;
                                q2c q2cVar;
                                Object value3;
                                kpe kpeVar3;
                                q2c q2cVar2;
                                int i7 = i6;
                                a aVar2 = aVar;
                                switch (i7) {
                                    case 0:
                                        String str = (String) obj2;
                                        str.getClass();
                                        if (str.length() <= 50) {
                                            h0 h0Var = aVar2.c;
                                            do {
                                                value = h0Var.getValue();
                                            } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                        }
                                        break;
                                    case 1:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        h0 h0Var2 = aVar2.c;
                                        jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                        if (jpeVar != null) {
                                            do {
                                                value2 = h0Var2.getValue();
                                                kpeVar2 = (kpe) value2;
                                                q2cVar = kpeVar2.e;
                                                q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                                Unit unit = Unit.a;
                                            } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                        }
                                        break;
                                    default:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        h0 h0Var3 = aVar2.c;
                                        jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                        if (jpeVar2 != null) {
                                            do {
                                                value3 = h0Var3.getValue();
                                                kpeVar3 = (kpe) value3;
                                                q2cVar2 = kpeVar3.e;
                                                q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                                Unit unit2 = Unit.a;
                                            } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        kd2Var3.k0(objO2);
                    }
                    Function1 function9 = (Function1) objO2;
                    z3 = (i4 <= 4 && kd2Var3.h(aVar)) || (i3 & 6) == 4;
                    objO3 = kd2Var3.O();
                    if (z3 || objO3 == obj) {
                        final int i7 = 2;
                        objO3 = new Function1() { // from class: bpe
                            public final Object invoke(Object obj2) {
                                Object value;
                                Object value2;
                                kpe kpeVar2;
                                q2c q2cVar;
                                Object value3;
                                kpe kpeVar3;
                                q2c q2cVar2;
                                int i8 = i7;
                                a aVar2 = aVar;
                                switch (i8) {
                                    case 0:
                                        String str = (String) obj2;
                                        str.getClass();
                                        if (str.length() <= 50) {
                                            h0 h0Var = aVar2.c;
                                            do {
                                                value = h0Var.getValue();
                                            } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                        }
                                        break;
                                    case 1:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        h0 h0Var2 = aVar2.c;
                                        jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                        if (jpeVar != null) {
                                            do {
                                                value2 = h0Var2.getValue();
                                                kpeVar2 = (kpe) value2;
                                                q2cVar = kpeVar2.e;
                                                q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                                Unit unit = Unit.a;
                                            } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                        }
                                        break;
                                    default:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        h0 h0Var3 = aVar2.c;
                                        jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                        if (jpeVar2 != null) {
                                            do {
                                                value3 = h0Var3.getValue();
                                                kpeVar3 = (kpe) value3;
                                                q2cVar2 = kpeVar3.e;
                                                q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                                Unit unit2 = Unit.a;
                                            } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        kd2Var3.k0(objO3);
                    }
                    kd2Var2 = kd2Var3;
                    X6(kpeVar, function0, function1, function2, function3, function4, function5, function6, function8, function9, (Function1) objO3, kd2Var2, i3 & 4194288, (i3 >> 18) & 112);
                } else {
                    function6 = function7;
                }
                z2 = true;
                objO2 = kd2Var3.O();
                if (z2) {
                    final int i8 = 1;
                    objO2 = new Function1() { // from class: bpe
                        public final Object invoke(Object obj2) {
                            Object value;
                            Object value2;
                            kpe kpeVar2;
                            q2c q2cVar;
                            Object value3;
                            kpe kpeVar3;
                            q2c q2cVar2;
                            int i9 = i8;
                            a aVar2 = aVar;
                            switch (i9) {
                                case 0:
                                    String str = (String) obj2;
                                    str.getClass();
                                    if (str.length() <= 50) {
                                        h0 h0Var = aVar2.c;
                                        do {
                                            value = h0Var.getValue();
                                        } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                    }
                                    break;
                                case 1:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    h0 h0Var2 = aVar2.c;
                                    jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                    if (jpeVar != null) {
                                        do {
                                            value2 = h0Var2.getValue();
                                            kpeVar2 = (kpe) value2;
                                            q2cVar = kpeVar2.e;
                                            q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                            Unit unit = Unit.a;
                                        } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                    }
                                    break;
                                default:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    h0 h0Var3 = aVar2.c;
                                    jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                    if (jpeVar2 != null) {
                                        do {
                                            value3 = h0Var3.getValue();
                                            kpeVar3 = (kpe) value3;
                                            q2cVar2 = kpeVar3.e;
                                            q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                            Unit unit2 = Unit.a;
                                        } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    kd2Var3.k0(objO2);
                } else {
                    final int i9 = 1;
                    objO2 = new Function1() { // from class: bpe
                        public final Object invoke(Object obj2) {
                            Object value;
                            Object value2;
                            kpe kpeVar2;
                            q2c q2cVar;
                            Object value3;
                            kpe kpeVar3;
                            q2c q2cVar2;
                            int i10 = i9;
                            a aVar2 = aVar;
                            switch (i10) {
                                case 0:
                                    String str = (String) obj2;
                                    str.getClass();
                                    if (str.length() <= 50) {
                                        h0 h0Var = aVar2.c;
                                        do {
                                            value = h0Var.getValue();
                                        } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                    }
                                    break;
                                case 1:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    h0 h0Var2 = aVar2.c;
                                    jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                    if (jpeVar != null) {
                                        do {
                                            value2 = h0Var2.getValue();
                                            kpeVar2 = (kpe) value2;
                                            q2cVar = kpeVar2.e;
                                            q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                            Unit unit = Unit.a;
                                        } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                    }
                                    break;
                                default:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    h0 h0Var3 = aVar2.c;
                                    jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                    if (jpeVar2 != null) {
                                        do {
                                            value3 = h0Var3.getValue();
                                            kpeVar3 = (kpe) value3;
                                            q2cVar2 = kpeVar3.e;
                                            q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                            Unit unit2 = Unit.a;
                                        } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    kd2Var3.k0(objO2);
                }
                Function1 function10 = (Function1) objO2;
                if (i4 <= 4) {
                }
                objO3 = kd2Var3.O();
                if (z3) {
                    final int i10 = 2;
                    objO3 = new Function1() { // from class: bpe
                        public final Object invoke(Object obj2) {
                            Object value;
                            Object value2;
                            kpe kpeVar2;
                            q2c q2cVar;
                            Object value3;
                            kpe kpeVar3;
                            q2c q2cVar2;
                            int i11 = i10;
                            a aVar2 = aVar;
                            switch (i11) {
                                case 0:
                                    String str = (String) obj2;
                                    str.getClass();
                                    if (str.length() <= 50) {
                                        h0 h0Var = aVar2.c;
                                        do {
                                            value = h0Var.getValue();
                                        } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                    }
                                    break;
                                case 1:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    h0 h0Var2 = aVar2.c;
                                    jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                    if (jpeVar != null) {
                                        do {
                                            value2 = h0Var2.getValue();
                                            kpeVar2 = (kpe) value2;
                                            q2cVar = kpeVar2.e;
                                            q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                            Unit unit = Unit.a;
                                        } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                    }
                                    break;
                                default:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    h0 h0Var3 = aVar2.c;
                                    jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                    if (jpeVar2 != null) {
                                        do {
                                            value3 = h0Var3.getValue();
                                            kpeVar3 = (kpe) value3;
                                            q2cVar2 = kpeVar3.e;
                                            q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                            Unit unit2 = Unit.a;
                                        } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    kd2Var3.k0(objO3);
                } else {
                    final int i11 = 2;
                    objO3 = new Function1() { // from class: bpe
                        public final Object invoke(Object obj2) {
                            Object value;
                            Object value2;
                            kpe kpeVar2;
                            q2c q2cVar;
                            Object value3;
                            kpe kpeVar3;
                            q2c q2cVar2;
                            int i12 = i11;
                            a aVar2 = aVar;
                            switch (i12) {
                                case 0:
                                    String str = (String) obj2;
                                    str.getClass();
                                    if (str.length() <= 50) {
                                        h0 h0Var = aVar2.c;
                                        do {
                                            value = h0Var.getValue();
                                        } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                    }
                                    break;
                                case 1:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    h0 h0Var2 = aVar2.c;
                                    jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                    if (jpeVar != null) {
                                        do {
                                            value2 = h0Var2.getValue();
                                            kpeVar2 = (kpe) value2;
                                            q2cVar = kpeVar2.e;
                                            q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                            Unit unit = Unit.a;
                                        } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                    }
                                    break;
                                default:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    h0 h0Var3 = aVar2.c;
                                    jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                    if (jpeVar2 != null) {
                                        do {
                                            value3 = h0Var3.getValue();
                                            kpeVar3 = (kpe) value3;
                                            q2cVar2 = kpeVar3.e;
                                            q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                            Unit unit2 = Unit.a;
                                        } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    kd2Var3.k0(objO3);
                }
                kd2Var2 = kd2Var3;
                X6(kpeVar, function0, function1, function2, function3, function4, function5, function6, function8, function10, (Function1) objO3, kd2Var2, i3 & 4194288, (i3 >> 18) & 112);
            } else {
                i3 = i2;
            }
            z = true;
            objO = kd2Var3.O();
            if (z) {
                final int i12 = 0;
                objO = new Function1() { // from class: bpe
                    public final Object invoke(Object obj2) {
                        Object value;
                        Object value2;
                        kpe kpeVar2;
                        q2c q2cVar;
                        Object value3;
                        kpe kpeVar3;
                        q2c q2cVar2;
                        int i13 = i12;
                        a aVar2 = aVar;
                        switch (i13) {
                            case 0:
                                String str = (String) obj2;
                                str.getClass();
                                if (str.length() <= 50) {
                                    h0 h0Var = aVar2.c;
                                    do {
                                        value = h0Var.getValue();
                                    } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                }
                                break;
                            case 1:
                                int iIntValue = ((Integer) obj2).intValue();
                                h0 h0Var2 = aVar2.c;
                                jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                if (jpeVar != null) {
                                    do {
                                        value2 = h0Var2.getValue();
                                        kpeVar2 = (kpe) value2;
                                        q2cVar = kpeVar2.e;
                                        q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                        Unit unit = Unit.a;
                                    } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                }
                                break;
                            default:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                h0 h0Var3 = aVar2.c;
                                jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                if (jpeVar2 != null) {
                                    do {
                                        value3 = h0Var3.getValue();
                                        kpeVar3 = (kpe) value3;
                                        q2cVar2 = kpeVar3.e;
                                        q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                        Unit unit2 = Unit.a;
                                    } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                kd2Var3.k0(objO);
            } else {
                final int i13 = 0;
                objO = new Function1() { // from class: bpe
                    public final Object invoke(Object obj2) {
                        Object value;
                        Object value2;
                        kpe kpeVar2;
                        q2c q2cVar;
                        Object value3;
                        kpe kpeVar3;
                        q2c q2cVar2;
                        int i14 = i13;
                        a aVar2 = aVar;
                        switch (i14) {
                            case 0:
                                String str = (String) obj2;
                                str.getClass();
                                if (str.length() <= 50) {
                                    h0 h0Var = aVar2.c;
                                    do {
                                        value = h0Var.getValue();
                                    } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                }
                                break;
                            case 1:
                                int iIntValue = ((Integer) obj2).intValue();
                                h0 h0Var2 = aVar2.c;
                                jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                if (jpeVar != null) {
                                    do {
                                        value2 = h0Var2.getValue();
                                        kpeVar2 = (kpe) value2;
                                        q2cVar = kpeVar2.e;
                                        q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                        Unit unit = Unit.a;
                                    } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                }
                                break;
                            default:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                h0 h0Var3 = aVar2.c;
                                jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                if (jpeVar2 != null) {
                                    do {
                                        value3 = h0Var3.getValue();
                                        kpeVar3 = (kpe) value3;
                                        q2cVar2 = kpeVar3.e;
                                        q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                        Unit unit2 = Unit.a;
                                    } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                kd2Var3.k0(objO);
            }
            Function1 function11 = (Function1) objO;
            if (i4 > 4) {
                function6 = function7;
                if ((i3 & 6) != 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                function6 = function7;
                if ((i3 & 6) != 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            objO2 = kd2Var3.O();
            if (z2) {
                final int i14 = 1;
                objO2 = new Function1() { // from class: bpe
                    public final Object invoke(Object obj2) {
                        Object value;
                        Object value2;
                        kpe kpeVar2;
                        q2c q2cVar;
                        Object value3;
                        kpe kpeVar3;
                        q2c q2cVar2;
                        int i15 = i14;
                        a aVar2 = aVar;
                        switch (i15) {
                            case 0:
                                String str = (String) obj2;
                                str.getClass();
                                if (str.length() <= 50) {
                                    h0 h0Var = aVar2.c;
                                    do {
                                        value = h0Var.getValue();
                                    } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                }
                                break;
                            case 1:
                                int iIntValue = ((Integer) obj2).intValue();
                                h0 h0Var2 = aVar2.c;
                                jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                if (jpeVar != null) {
                                    do {
                                        value2 = h0Var2.getValue();
                                        kpeVar2 = (kpe) value2;
                                        q2cVar = kpeVar2.e;
                                        q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                        Unit unit = Unit.a;
                                    } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                }
                                break;
                            default:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                h0 h0Var3 = aVar2.c;
                                jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                if (jpeVar2 != null) {
                                    do {
                                        value3 = h0Var3.getValue();
                                        kpeVar3 = (kpe) value3;
                                        q2cVar2 = kpeVar3.e;
                                        q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                        Unit unit2 = Unit.a;
                                    } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                kd2Var3.k0(objO2);
            } else {
                final int i15 = 1;
                objO2 = new Function1() { // from class: bpe
                    public final Object invoke(Object obj2) {
                        Object value;
                        Object value2;
                        kpe kpeVar2;
                        q2c q2cVar;
                        Object value3;
                        kpe kpeVar3;
                        q2c q2cVar2;
                        int i16 = i15;
                        a aVar2 = aVar;
                        switch (i16) {
                            case 0:
                                String str = (String) obj2;
                                str.getClass();
                                if (str.length() <= 50) {
                                    h0 h0Var = aVar2.c;
                                    do {
                                        value = h0Var.getValue();
                                    } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                }
                                break;
                            case 1:
                                int iIntValue = ((Integer) obj2).intValue();
                                h0 h0Var2 = aVar2.c;
                                jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                if (jpeVar != null) {
                                    do {
                                        value2 = h0Var2.getValue();
                                        kpeVar2 = (kpe) value2;
                                        q2cVar = kpeVar2.e;
                                        q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                        Unit unit = Unit.a;
                                    } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                }
                                break;
                            default:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                h0 h0Var3 = aVar2.c;
                                jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                if (jpeVar2 != null) {
                                    do {
                                        value3 = h0Var3.getValue();
                                        kpeVar3 = (kpe) value3;
                                        q2cVar2 = kpeVar3.e;
                                        q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                        Unit unit2 = Unit.a;
                                    } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                kd2Var3.k0(objO2);
            }
            Function1 function12 = (Function1) objO2;
            if (i4 <= 4) {
            }
            objO3 = kd2Var3.O();
            if (z3) {
                final int i16 = 2;
                objO3 = new Function1() { // from class: bpe
                    public final Object invoke(Object obj2) {
                        Object value;
                        Object value2;
                        kpe kpeVar2;
                        q2c q2cVar;
                        Object value3;
                        kpe kpeVar3;
                        q2c q2cVar2;
                        int i17 = i16;
                        a aVar2 = aVar;
                        switch (i17) {
                            case 0:
                                String str = (String) obj2;
                                str.getClass();
                                if (str.length() <= 50) {
                                    h0 h0Var = aVar2.c;
                                    do {
                                        value = h0Var.getValue();
                                    } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                }
                                break;
                            case 1:
                                int iIntValue = ((Integer) obj2).intValue();
                                h0 h0Var2 = aVar2.c;
                                jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                if (jpeVar != null) {
                                    do {
                                        value2 = h0Var2.getValue();
                                        kpeVar2 = (kpe) value2;
                                        q2cVar = kpeVar2.e;
                                        q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                        Unit unit = Unit.a;
                                    } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                }
                                break;
                            default:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                h0 h0Var3 = aVar2.c;
                                jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                if (jpeVar2 != null) {
                                    do {
                                        value3 = h0Var3.getValue();
                                        kpeVar3 = (kpe) value3;
                                        q2cVar2 = kpeVar3.e;
                                        q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                        Unit unit2 = Unit.a;
                                    } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                kd2Var3.k0(objO3);
            } else {
                final int i17 = 2;
                objO3 = new Function1() { // from class: bpe
                    public final Object invoke(Object obj2) {
                        Object value;
                        Object value2;
                        kpe kpeVar2;
                        q2c q2cVar;
                        Object value3;
                        kpe kpeVar3;
                        q2c q2cVar2;
                        int i18 = i17;
                        a aVar2 = aVar;
                        switch (i18) {
                            case 0:
                                String str = (String) obj2;
                                str.getClass();
                                if (str.length() <= 50) {
                                    h0 h0Var = aVar2.c;
                                    do {
                                        value = h0Var.getValue();
                                    } while (!h0Var.j(value, kpe.a((kpe) value, str, 0, false, null, 30)));
                                }
                                break;
                            case 1:
                                int iIntValue = ((Integer) obj2).intValue();
                                h0 h0Var2 = aVar2.c;
                                jpe jpeVar = (jpe) CollectionsKt.N(iIntValue, ((kpe) h0Var2.getValue()).e);
                                if (jpeVar != null) {
                                    do {
                                        value2 = h0Var2.getValue();
                                        kpeVar2 = (kpe) value2;
                                        q2cVar = kpeVar2.e;
                                        q2cVar.set(iIntValue, jpe.a((jpe) q2cVar.get(iIntValue), 0, null, 0, 0, Math.max(jpeVar.e - 1, Math.max(1, jpeVar.d)), null, 0L, 111));
                                        Unit unit = Unit.a;
                                    } while (!h0Var2.j(value2, kpe.a(kpeVar2, null, 0, false, q2cVar, 15)));
                                }
                                break;
                            default:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                h0 h0Var3 = aVar2.c;
                                jpe jpeVar2 = (jpe) CollectionsKt.N(iIntValue2, ((kpe) h0Var3.getValue()).e);
                                if (jpeVar2 != null) {
                                    do {
                                        value3 = h0Var3.getValue();
                                        kpeVar3 = (kpe) value3;
                                        q2cVar2 = kpeVar3.e;
                                        q2cVar2.set(iIntValue2, jpe.a((jpe) q2cVar2.get(iIntValue2), 0, null, 0, 0, jpeVar2.e + 1, null, 0L, 111));
                                        Unit unit2 = Unit.a;
                                    } while (!h0Var3.j(value3, kpe.a(kpeVar3, null, 0, false, q2cVar2, 15)));
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                kd2Var3.k0(objO3);
            }
            kd2Var2 = kd2Var3;
            X6(kpeVar, function0, function1, function2, function3, function4, function5, function6, function11, function12, (Function1) objO3, kd2Var2, i3 & 4194288, (i3 >> 18) & 112);
        } else {
            kd2Var2 = kd2Var3;
            kd2Var2.U();
        }
        wga wgaVarT = kd2Var2.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ye2(this, aVar, function0, function1, function2, function3, function4, function5, i);
        }
    }

    @Override // com.wooya.mobile.room.wishgift.base.BaseWishGiftDialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i = 0;
        getChildFragmentManager().g0("WishGiftConfirmDialog_RESULT", this, new cf5(this) { // from class: cpe
            public final /* synthetic */ WishGiftGiftMainDialog b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                Object value;
                kpe kpeVar;
                q2c q2cVar;
                int i2 = i;
                WishGiftGiftMainDialog wishGiftGiftMainDialog = this.b;
                switch (i2) {
                    case 0:
                        int i3 = bundle2.getInt("WishGiftConfirmDialog_RESULT_CODE");
                        if (i3 == 0) {
                            int i4 = bundle2.getInt("RESULT_INDEX");
                            a aVar = wishGiftGiftMainDialog.d;
                            if (i4 != -1) {
                                if (aVar != null) {
                                    aVar.b(i4);
                                }
                            } else if (aVar != null) {
                                h0 h0Var = aVar.c;
                                do {
                                    value = h0Var.getValue();
                                    kpeVar = (kpe) value;
                                    q2cVar = kpeVar.e;
                                    q2cVar.clear();
                                    q2cVar.add(new jpe());
                                } while (!h0Var.j(value, kpe.a(kpeVar, null, 0, true, q2cVar, 7)));
                            }
                            break;
                        } else if (i3 == 1) {
                            wishGiftGiftMainDialog.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (bundle2.getInt("RESULT_CODE") == -1) {
                            wishGiftGiftMainDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("RESULT_CODE", -1)}), "WishGiftGiftMainDialog.RESULT");
                            wishGiftGiftMainDialog.dismiss();
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        getChildFragmentManager().g0("WishGiftSelectGiftListDialog.RESULT", this, new cf5(this) { // from class: cpe
            public final /* synthetic */ WishGiftGiftMainDialog b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                Object value;
                kpe kpeVar;
                q2c q2cVar;
                int i3 = i2;
                WishGiftGiftMainDialog wishGiftGiftMainDialog = this.b;
                switch (i3) {
                    case 0:
                        int i4 = bundle2.getInt("WishGiftConfirmDialog_RESULT_CODE");
                        if (i4 == 0) {
                            int i5 = bundle2.getInt("RESULT_INDEX");
                            a aVar = wishGiftGiftMainDialog.d;
                            if (i5 != -1) {
                                if (aVar != null) {
                                    aVar.b(i5);
                                }
                            } else if (aVar != null) {
                                h0 h0Var = aVar.c;
                                do {
                                    value = h0Var.getValue();
                                    kpeVar = (kpe) value;
                                    q2cVar = kpeVar.e;
                                    q2cVar.clear();
                                    q2cVar.add(new jpe());
                                } while (!h0Var.j(value, kpe.a(kpeVar, null, 0, true, q2cVar, 7)));
                            }
                            break;
                        } else if (i4 == 1) {
                            wishGiftGiftMainDialog.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (bundle2.getInt("RESULT_CODE") == -1) {
                            wishGiftGiftMainDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("RESULT_CODE", -1)}), "WishGiftGiftMainDialog.RESULT");
                            wishGiftGiftMainDialog.dismiss();
                        }
                        break;
                }
            }
        });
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
}