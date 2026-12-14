package com.wooya.mobile.ui.home.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.c;
import androidx.compose.foundation.gestures.snapping.b;
import androidx.compose.ui.graphics.painter.a;
import androidx.compose.ui.res.ResourceResolutionException;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.home.BannerInfo;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.bl8;
import defpackage.bzb;
import defpackage.d67;
import defpackage.d84;
import defpackage.e08;
import defpackage.ee3;
import defpackage.el8;
import defpackage.ep;
import defpackage.fp;
import defpackage.i62;
import defpackage.id2;
import defpackage.k62;
import defpackage.ka1;
import defpackage.kd2;
import defpackage.kd6;
import defpackage.km2;
import defpackage.kw3;
import defpackage.lff;
import defpackage.ml2;
import defpackage.n10;
import defpackage.n11;
import defpackage.n43;
import defpackage.n4b;
import defpackage.np2;
import defpackage.o4b;
import defpackage.oq9;
import defpackage.p68;
import defpackage.q62;
import defpackage.rja;
import defpackage.rs7;
import defpackage.t23;
import defpackage.te2;
import defpackage.uc2;
import defpackage.um5;
import defpackage.ux4;
import defpackage.wa1;
import defpackage.wga;
import defpackage.wt6;
import defpackage.y00;
import defpackage.z8;
import defpackage.zk3;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class ActivityBannerDialog extends BaseComposeDialogFragment {
    public final ArrayList b = new ArrayList();

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void S6(kd2 kd2Var, int i) throws ResourceResolutionException, IllegalArgumentException {
        int i2;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1674035646);
        int i3 = i | (um5Var.h(this) ? 4 : 2);
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            boolean zH = um5Var.h(this);
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (zH || objO == rs7Var) {
                objO = new ba(this, 0);
                um5Var.k0(objO);
            }
            q93 q93VarB = rk9.b(0, (Function0) objO, um5Var, 6, 2);
            f0 f0Var = new f0(3);
            Object objO2 = um5Var.O();
            if (objO2 == rs7Var) {
                objO2 = y00.s((CoroutineContext) f0Var.invoke(), um5Var);
                um5Var.k0(objO2);
            }
            np2 np2Var = (np2) objO2;
            ux4 ux4Var = bzb.c;
            p68 p68VarC = ka1.c(kd6.g, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, ux4Var);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var, p68VarC, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var, 48);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarE);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            el8 el8VarE2 = bzb.e(bl8Var, 1.0f);
            Object objO3 = um5Var.O();
            if (objO3 == rs7Var) {
                objO3 = new f0(4);
                um5Var.k0(objO3);
            }
            el8 el8VarH0 = wt6.h0(el8VarE2, (Function0) objO3, um5Var, 54);
            qy8 qy8Var = qy8.h;
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f;
            d84 d84Var2 = te2.h;
            rn2.d(q93VarB, el8VarH0, n10.g(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 59) / 375.0f), 2), qy8Var, 3, ((ee3) um5Var.j(d84Var2)).n0(f), (n11) null, (b) null, false, (mz8) null, (q1c) null, (c) null, t23.A(-1591324737, new pq3(this, 4, q93VarB, np2Var), um5Var), um5Var, 27648, 16320);
            um5Var = um5Var;
            ArrayList arrayList = this.b;
            Y6(arrayList.size(), q93VarB.k() % arrayList.size(), n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 0.0f, 13), um5Var, (i3 << 9) & 7168);
            a aVarE0 = n10.e0(R.mipmap.ic_dialog_bottom_close, um5Var, 0);
            el8 el8VarL = bzb.l(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 48) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 40) / 375.0f));
            boolean zH2 = um5Var.h(this);
            Object objO4 = um5Var.O();
            if (zH2 || objO4 == rs7Var) {
                objO4 = new ba(this, 1);
                um5Var.k0(objO4);
            }
            i2 = 9;
            n10.f(aVarE0, null, ml2.m(el8VarL, false, null, (Function0) objO4, 15), null, null, 0.0f, null, um5Var, 56, RoomEvent.ROOM_EVENT_BEAN_BANNER);
            um5Var.p(true);
            um5Var.p(true);
        } else {
            i2 = 9;
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new bl(this, i, i2);
        }
    }

    public final void X6(BannerInfo bannerInfo, el8 el8Var, kd2 kd2Var, int i) {
        String vapUrl;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1016464479);
        int i2 = (um5Var.h(bannerInfo) ? 4 : 2) | i | (um5Var.f(el8Var) ? 32 : 16);
        if (um5Var.R(i2 & 1, (i2 & 19) != 18)) {
            bannerInfo.getClass();
            if (bannerInfo.getPopupType() != 2 || (vapUrl = bannerInfo.getVapUrl()) == null || vapUrl.length() == 0) {
                um5Var.a0(1974699206);
                and.b(bannerInfo.getBannerPic(), "", el8Var, km2.b, (r52) null, um5Var, ((i2 << 3) & 896) | 1572912, 1976);
                um5Var = um5Var;
                um5Var.p(false);
            } else {
                um5Var.a0(1974042533);
                boolean zH = um5Var.h(bannerInfo);
                Object objO = um5Var.O();
                rs7 rs7Var = id2.a;
                if (zH || objO == rs7Var) {
                    objO = new ca(bannerInfo, 0);
                    um5Var.k0(objO);
                }
                Function1 function1 = (Function1) objO;
                boolean zH2 = um5Var.h(bannerInfo);
                Object objO2 = um5Var.O();
                if (zH2 || objO2 == rs7Var) {
                    objO2 = new ca(bannerInfo, 1);
                    um5Var.k0(objO2);
                }
                cj3.a(function1, el8Var, (Function1) objO2, um5Var, i2 & RoomEvent.ROOM_COUPLE_UP_MICRO, 0);
                um5Var.p(false);
            }
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new da(i, 0, this, bannerInfo, el8Var);
        }
    }

    public final void Y6(int i, int i2, el8 el8Var, kd2 kd2Var, int i3) {
        int i4;
        float fN0;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(2125181916);
        if ((i3 & 6) == 0) {
            i4 = (um5Var.d(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= um5Var.d(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= um5Var.f(el8Var) ? 256 : RoomEvent.ROOM_EVENT_LEVEL_UP_BANNER;
        }
        if (um5Var.R(i4 & 1, (i4 & RoomEvent.ROOM_EVENT_AUDIO_ROOM_PK_CANCEL) != 146)) {
            bl8 bl8Var = bl8.a;
            el8 el8VarQ = bzb.q(bl8Var, 3);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarQ);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var, p68VarC, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            el8 el8VarA2 = wa1.a.a(bzb.e(bzb.p(bl8Var, 3), 1.0f), kd6.j);
            o4b o4bVarA = n4b.a(y00.d, kd6.l, um5Var, 6);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarA2);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            um5Var.a0(299179870);
            int i5 = 0;
            while (i5 < i) {
                long jD = n10.d(i2 == i5 ? 4294967295L : 2164260863L);
                el8 el8VarE = od6.e(el8Var, (rid) null, 3);
                d84 d84Var = fp.b;
                float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f;
                d84 d84Var2 = te2.h;
                el8 el8VarG = bzb.g(n10.s(zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f, n10.b0(el8VarE, ((ee3) um5Var.j(d84Var2)).n0(f), 0.0f, 2)), jD, n43.h), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f));
                if (i2 == i5) {
                    um5Var.a0(173620069);
                    fN0 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f);
                } else {
                    um5Var.a0(173620421);
                    fN0 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f);
                }
                um5Var.p(false);
                ka1.a(bzb.n(el8VarG, fN0), um5Var, 0);
                i5++;
            }
            z8.x(um5Var, false, true, true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new fa(this, i, i2, el8Var, i3);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ArrayList arrayListS;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (arrayListS = lff.s(arguments, "list", BannerInfo.class)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = arrayListS.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(arrayListS.get(i % arrayListS.size()));
        }
        this.b.addAll(arrayList);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        rv1.J(ep.g(), this, "ActivityBannerDialog_RESULT");
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        DemoCache.updateActivityBannerCount();
    }
}