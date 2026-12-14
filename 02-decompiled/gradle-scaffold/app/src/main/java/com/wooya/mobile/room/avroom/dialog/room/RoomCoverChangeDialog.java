package com.wooya.mobile.room.avroom.dialog.room;

import com.wooya.mobile.R;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.StringExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.dress.DressItemBean;
import com.tongdaxing.xchat_core.user.bean.dress.DressTabBean;
import com.wooya.mobile.base.fragment.BaseComposePhotoDialogFragment;
import com.wooya.mobile.room.avroom.dialog.room.RoomCoverChangeDialog;
import defpackage.cva;
import defpackage.dz7;
import defpackage.gs7;
import defpackage.gwa;
import defpackage.jy3;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class RoomCoverChangeDialog extends BaseComposePhotoDialogFragment {
    public static final /* synthetic */ int g = 0;
    public final ta7 b = kotlin.a.a(LazyThreadSafetyMode.NONE, new cva(4));
    public final ta7 c = kotlin.a.b(new gwa(this, 0));
    public final ta7 d = kotlin.a.b(new cva(5));
    public final ta7 e = kotlin.a.b(new gwa(this, 1));
    public final ta7 f = kotlin.a.b(new gwa(this, 2));

    /* JADX WARN: Code duplicated, block: B:101:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:104:0x0918  */
    /* JADX WARN: Code duplicated, block: B:106:0x0920  */
    /* JADX WARN: Code duplicated, block: B:89:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:90:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:93:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:94:0x08d9  */
    @Override // com.wooya.mobile.base.fragment.BaseComposePhotoDialogFragment
    public final void U6(kd2 kd2Var, int i) {
        boolean z;
        Object obj;
        Object obj2;
        Function0 function0;
        Function0 function1;
        rs7 rs7Var;
        Object obj3;
        Function0 function2;
        boolean z2;
        Object obj4;
        RoomCoverChangeDialog roomCoverChangeDialog = this;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(204092951);
        int i2 = i | (um5Var.f(roomCoverChangeDialog) ? 4 : 2);
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            mw8 mw8Var = (mw8) roomCoverChangeDialog.c.getValue();
            mw8 mw8Var2 = (mw8) roomCoverChangeDialog.d.getValue();
            m11 m11Var = kd6.p;
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            bl8 bl8Var = bl8.a;
            el8 el8VarA = rja.A(um5Var, bl8Var);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z3 = um5Var.S;
            Function0 function3 = d67.T;
            if (z3) {
                um5Var.k(function3);
            } else {
                um5Var.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var, k62VarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            d84 d84Var = fp.b;
            double d = (((double) ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 341.5d) / 375.0d;
            d84 d84Var2 = te2.h;
            el8 el8VarM = bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((float) d), ((ee3) um5Var.j(d84Var2)).n0((float) ((((double) ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels) * 450.5d) / 375.0d)));
            o11 o11Var = kd6.g;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarM);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function3);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            el8 el8VarM2 = bzb.m(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 315) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 424) / 375.0f));
            p68 p68VarC2 = ka1.c(kd6.c, false);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarM2);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function3);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC2, q62Var);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA3, q62Var4);
            String str = (String) mw8Var.getValue();
            ux4 ux4Var = bzb.c;
            and.b(str, (String) null, l06.j(n0f.f(ux4Var, i4b.a(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f))), ((ee3) um5Var.j(d84Var2)).n0(((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels / 375.0f), n10.d(4294967295L), i4b.a(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f))), km2.a, (r52) null, um5Var, 1572912, 1976);
            el8 el8VarD0 = n10.d0(wa1.a.a(bl8Var, kd6.i), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f), 6);
            k62 k62VarA2 = i62.a(s30Var, kd6.o, um5Var, 0);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarD0);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function3);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA2, q62Var);
            ep.P(um5Var, oq9VarL4, q62Var2);
            z8.v(iHashCode4, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA4, q62Var4);
            String str2 = (String) this.e.getValue();
            String str3 = UiStateKt.toastDefault;
            if (str2 == null) {
                str2 = UiStateKt.toastDefault;
            }
            c6d.a(str2, (el8) null, n10.d(4294967295L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262122);
            el8 el8VarD1 = n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13);
            String str4 = (String) this.f.getValue();
            if (str4 != null) {
                str3 = str4;
            }
            c6d.a(str3, el8VarD1, n10.d(4294967295L), (rk0) null, n43.B(um5Var, 14), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
            um5 um5Var2 = um5Var;
            um5Var2.p(true);
            um5Var2.p(true);
            final DressItemBean dressItemBean = (DressItemBean) mw8Var2.getValue();
            rs7 rs7Var2 = id2.a;
            if (dressItemBean == null) {
                um5Var2.a0(-957553421);
                z = false;
                um5Var2.p(false);
            } else {
                z = false;
                boolean z4 = false;
                um5Var2.a0(-957553420);
                if (!TextUtils.isEmpty(dressItemBean.getVggUrl())) {
                    um5Var2.a0(1168328284);
                    boolean zH = um5Var2.h(dressItemBean);
                    Object objO = um5Var2.O();
                    if (zH || objO == rs7Var2) {
                        obj = objO;
                        final boolean z5 = z4 ? 1 : 0;
                        Function1 function4 = new Function1() { // from class: hwa
                            public final Object invoke(Object obj5) {
                                int i3 = z5;
                                DressItemBean dressItemBean2 = dressItemBean;
                                switch (i3) {
                                    case 0:
                                        Context context = (Context) obj5;
                                        int i4 = RoomCoverChangeDialog.g;
                                        context.getClass();
                                        SVGAImageView sVGAImageView = new SVGAImageView(context, (AttributeSet) null, 6, 0);
                                        sVGAImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                                        a9b.e(sVGAImageView, StringExtKt.toDecrypt(dressItemBean2.getVggUrl()), (SvgaLoading.SourceType) null, false, 14);
                                        return sVGAImageView;
                                    default:
                                        SVGAImageView sVGAImageView2 = (SVGAImageView) obj5;
                                        int i5 = RoomCoverChangeDialog.g;
                                        sVGAImageView2.getClass();
                                        a9b.e(sVGAImageView2, StringExtKt.toDecrypt(dressItemBean2.getVggUrl()), (SvgaLoading.SourceType) null, false, 14);
                                        return Unit.a;
                                }
                            }
                        };
                        um5Var2.k0(function4);
                        obj = function4;
                    }
                    Function1 function5 = (Function1) obj;
                    boolean zH2 = um5Var2.h(dressItemBean);
                    Object objO2 = um5Var2.O();
                    Object obj5 = objO2;
                    if (zH2 || objO2 == rs7Var2) {
                        final int i3 = 1;
                        Function1 function6 = new Function1() { // from class: hwa
                            public final Object invoke(Object obj6) {
                                int i4 = i3;
                                DressItemBean dressItemBean2 = dressItemBean;
                                switch (i4) {
                                    case 0:
                                        Context context = (Context) obj6;
                                        int i5 = RoomCoverChangeDialog.g;
                                        context.getClass();
                                        SVGAImageView sVGAImageView = new SVGAImageView(context, (AttributeSet) null, 6, 0);
                                        sVGAImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                                        a9b.e(sVGAImageView, StringExtKt.toDecrypt(dressItemBean2.getVggUrl()), (SvgaLoading.SourceType) null, false, 14);
                                        return sVGAImageView;
                                    default:
                                        SVGAImageView sVGAImageView2 = (SVGAImageView) obj6;
                                        int i6 = RoomCoverChangeDialog.g;
                                        sVGAImageView2.getClass();
                                        a9b.e(sVGAImageView2, StringExtKt.toDecrypt(dressItemBean2.getVggUrl()), (SvgaLoading.SourceType) null, false, 14);
                                        return Unit.a;
                                }
                            }
                        };
                        um5Var2.k0(function6);
                        obj5 = function6;
                    }
                    cj3.a(function5, ux4Var, (Function1) obj5, um5Var2, 48, 0);
                    um5Var2 = um5Var2;
                    um5Var2.p(false);
                } else if (TextUtils.isEmpty(dressItemBean.getPicUrl())) {
                    um5Var2.a0(1169355004);
                    um5Var2.p(false);
                } else {
                    um5Var2.a0(1168989824);
                    and.b(dressItemBean.getPicUrl(), (String) null, ux4Var, km2.g, (r52) null, um5Var2, 1573296, 1976);
                    um5Var2.p(false);
                }
                Unit unit = Unit.a;
                um5Var2.p(false);
            }
            um5Var2.p(true);
            int i4 = 3;
            el8 el8VarD = zk3.d((ee3) um5Var2.j(d84Var2), (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f, bzb.g(bzb.e(n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 38) / 375.0f), 0.0f, 2), 1.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 26) / 375.0f)));
            long jB = n10.b(450418904);
            gia giaVar = n43.h;
            el8 el8VarG = wt6.g(n10.s(el8VarD, jB, giaVar));
            int i5 = i2 & 14;
            boolean z6 = i5 != 4 ? z : true;
            Object objO3 = um5Var2.O();
            if (z6 || objO3 == rs7Var2) {
                gwa gwaVar = new gwa(this, i4);
                um5Var2.k0(gwaVar);
                obj2 = gwaVar;
            } else {
                obj2 = objO3;
            }
            el8 el8VarM3 = ml2.m(el8VarG, z, (String) null, (Function0) obj2, 15);
            o4b o4bVarA = n4b.a(y00.d, kd6.m, um5Var2, 54);
            int iHashCode5 = Long.hashCode(um5Var2.T);
            oq9 oq9VarL5 = um5Var2.l();
            el8 el8VarA5 = rja.A(um5Var2, el8VarM3);
            um5Var2.e0();
            if (um5Var2.S) {
                function0 = function3;
                um5Var2.k(function0);
            } else {
                function0 = function3;
                um5Var2.n0();
            }
            ep.P(um5Var2, o4bVarA, q62Var);
            ep.P(um5Var2, oq9VarL5, q62Var2);
            z8.v(iHashCode5, um5Var2, q62Var3, um5Var2);
            ep.P(um5Var2, el8VarA5, q62Var4);
            um5 um5Var3 = um5Var2;
            boolean z7 = z;
            Function0 function7 = function0;
            int i6 = 4;
            c6d.a(rja.H(um5Var2, R.string.room_set_avatar_tip), (el8) null, n10.d(4294967295L), (rk0) null, n43.B(um5Var3, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var3, 384, 0, 262122);
            n10.f(n10.e0(R.mipmap.ic_room_set_tip_mall, um5Var3, z7 ? 1 : 0), (String) null, bzb.l(n10.d0(bl8Var, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var3, 56, 120);
            n10.f(n10.e0(R.mipmap.ic_room_set_tip_mall_arrow, um5Var3, z7 ? 1 : 0), (String) null, bzb.l(n10.d0(bl8Var, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var3, 56, 120);
            um5Var3.p(true);
            el8 el8VarS = bzb.s(n10.d0(bl8Var, 0.0f, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 0.0f, 13));
            o4b o4bVarA2 = n4b.a(new v30(((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 19) / 375.0f), true, new kn(z7)), kd6.l, um5Var3, z7 ? 1 : 0);
            int iHashCode6 = Long.hashCode(um5Var3.T);
            oq9 oq9VarL6 = um5Var3.l();
            el8 el8VarA6 = rja.A(um5Var3, el8VarS);
            um5Var3.e0();
            if (um5Var3.S) {
                function1 = function7;
                um5Var3.k(function1);
            } else {
                function1 = function7;
                um5Var3.n0();
            }
            ep.P(um5Var3, o4bVarA2, q62Var);
            ep.P(um5Var3, oq9VarL6, q62Var2);
            z8.v(iHashCode6, um5Var3, q62Var3, um5Var3);
            ep.P(um5Var3, el8VarA6, q62Var4);
            el8 el8VarS2 = n10.s(zk3.d((ee3) um5Var3.j(d84Var2), (((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, bzb.g(bzb.n(bl8Var, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 128) / 375.0f)), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), n10.d(4294309365L), giaVar);
            boolean z8 = i5 != 4 ? z7 ? 1 : 0 : true;
            Object objO4 = um5Var3.O();
            if (z8) {
                rs7Var = rs7Var2;
            } else {
                rs7Var = rs7Var2;
                if (objO4 != rs7Var) {
                    obj3 = objO4;
                }
                el8 el8VarM4 = ml2.m(el8VarS2, z7, (String) null, (Function0) obj3, 15);
                p68 p68VarC3 = ka1.c(o11Var, z7);
                int iHashCode7 = Long.hashCode(um5Var3.T);
                oq9 oq9VarL7 = um5Var3.l();
                el8 el8VarA7 = rja.A(um5Var3, el8VarM4);
                um5Var3.e0();
                if (um5Var3.S) {
                    um5Var3.k(function1);
                } else {
                    um5Var3.n0();
                }
                ep.P(um5Var3, p68VarC3, q62Var);
                ep.P(um5Var3, oq9VarL7, q62Var2);
                z8.v(iHashCode7, um5Var3, q62Var3, um5Var3);
                ep.P(um5Var3, el8VarA7, q62Var4);
                rs7 rs7Var3 = rs7Var;
                function2 = function1;
                c6d.a(rja.H(um5Var3, R.string.cancel), d60.d(bl8Var, 62), n10.d(4289967027L), (rk0) null, n43.B(um5Var3, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var3, 384, 0, 262120);
                um5Var3.p(true);
                el8 el8VarE = gs7.e(new k52[]{new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L))}, zk3.d((ee3) um5Var3.j(d84Var2), (((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, bzb.g(bzb.n(bl8Var, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 128) / 375.0f)), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), null, 6);
                if (i5 != 4) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                Object objO5 = um5Var3.O();
                if (!z2 || objO5 == rs7Var3) {
                    gwa gwaVar2 = new gwa(this, 5);
                    um5Var3.k0(gwaVar2);
                    obj4 = gwaVar2;
                } else {
                    obj4 = objO5;
                }
                el8 el8VarM5 = ml2.m(el8VarE, false, (String) null, (Function0) obj4, 15);
                p68 p68VarC4 = ka1.c(o11Var, false);
                int iHashCode8 = Long.hashCode(um5Var3.T);
                oq9 oq9VarL8 = um5Var3.l();
                el8 el8VarA8 = rja.A(um5Var3, el8VarM5);
                um5Var3.e0();
                if (um5Var3.S) {
                    um5Var3.k(function2);
                } else {
                    um5Var3.n0();
                }
                ep.P(um5Var3, p68VarC4, q62Var);
                ep.P(um5Var3, oq9VarL8, q62Var2);
                z8.v(iHashCode8, um5Var3, q62Var3, um5Var3);
                ep.P(um5Var3, el8VarA8, q62Var4);
                roomCoverChangeDialog = this;
                c6d.a(rja.H(um5Var3, R.string.change), d60.d(bl8Var, 62), k52.c, (rk0) null, n43.B(um5Var3, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var3, 384, 0, 262120);
                um5Var = um5Var3;
                z8.x(um5Var, true, true, true);
            }
            gwa gwaVar3 = new gwa(this, i6);
            um5Var3.k0(gwaVar3);
            obj3 = gwaVar3;
            el8 el8VarM6 = ml2.m(el8VarS2, z7, (String) null, (Function0) obj3, 15);
            p68 p68VarC5 = ka1.c(o11Var, z7);
            int iHashCode9 = Long.hashCode(um5Var3.T);
            oq9 oq9VarL9 = um5Var3.l();
            el8 el8VarA9 = rja.A(um5Var3, el8VarM6);
            um5Var3.e0();
            if (um5Var3.S) {
                um5Var3.k(function1);
            } else {
                um5Var3.n0();
            }
            ep.P(um5Var3, p68VarC5, q62Var);
            ep.P(um5Var3, oq9VarL9, q62Var2);
            z8.v(iHashCode9, um5Var3, q62Var3, um5Var3);
            ep.P(um5Var3, el8VarA9, q62Var4);
            rs7 rs7Var4 = rs7Var;
            function2 = function1;
            c6d.a(rja.H(um5Var3, R.string.cancel), d60.d(bl8Var, 62), n10.d(4289967027L), (rk0) null, n43.B(um5Var3, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var3, 384, 0, 262120);
            um5Var3.p(true);
            el8 el8VarE2 = gs7.e(new k52[]{new k52(n10.d(4294931026L)), new k52(n10.d(4294857310L))}, zk3.d((ee3) um5Var3.j(d84Var2), (((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 23) / 375.0f, bzb.g(bzb.n(bl8Var, ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 128) / 375.0f)), ((ee3) um5Var3.j(d84Var2)).n0((((Context) um5Var3.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 46) / 375.0f))), null, 6);
            if (i5 != 4) {
                z2 = false;
            } else {
                z2 = true;
            }
            Object objO6 = um5Var3.O();
            if (z2) {
                gwa gwaVar4 = new gwa(this, 5);
                um5Var3.k0(gwaVar4);
                obj4 = gwaVar4;
            } else {
                gwa gwaVar5 = new gwa(this, 5);
                um5Var3.k0(gwaVar5);
                obj4 = gwaVar5;
            }
            el8 el8VarM7 = ml2.m(el8VarE2, false, (String) null, (Function0) obj4, 15);
            p68 p68VarC6 = ka1.c(o11Var, false);
            int iHashCode10 = Long.hashCode(um5Var3.T);
            oq9 oq9VarL10 = um5Var3.l();
            el8 el8VarA10 = rja.A(um5Var3, el8VarM7);
            um5Var3.e0();
            if (um5Var3.S) {
                um5Var3.k(function2);
            } else {
                um5Var3.n0();
            }
            ep.P(um5Var3, p68VarC6, q62Var);
            ep.P(um5Var3, oq9VarL10, q62Var2);
            z8.v(iHashCode10, um5Var3, q62Var3, um5Var3);
            ep.P(um5Var3, el8VarA10, q62Var4);
            roomCoverChangeDialog = this;
            c6d.a(rja.H(um5Var3, R.string.change), d60.d(bl8Var, 62), k52.c, (rk0) null, n43.B(um5Var3, 15), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var3, 384, 0, 262120);
            um5Var = um5Var3;
            z8.x(um5Var, true, true, true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new dz7(roomCoverChangeDialog, i, 20);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposePhotoDialogFragment
    public final void V6(String str) {
        ((mw8) this.c.getValue()).setValue(str);
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("RoomCoverChangeDialog_RESULT_AVATAR", str)}), "RoomCoverChangeDialog_RESULT");
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpDialogFragment*/.onResume();
        jy3 jy3Var = (jy3) this.b.getValue();
        int tab_room_borader = DressTabBean.Companion.getTAB_ROOM_BORADER();
        HttpRequestCallBack<List<? extends DressItemBean>> httpRequestCallBack = new HttpRequestCallBack<List<? extends DressItemBean>>() { // from class: com.wooya.mobile.room.avroom.dialog.room.RoomCoverChangeDialog.onResume.1
            public final void onSuccess(String str, Object obj) {
                List list = (List) obj;
                RoomCoverChangeDialog roomCoverChangeDialog = RoomCoverChangeDialog.this;
                if (roomCoverChangeDialog.isAdded()) {
                    mw8 mw8Var = (mw8) roomCoverChangeDialog.d.getValue();
                    Object obj2 = null;
                    if (list != null) {
                        for (Object obj3 : list) {
                            if (((DressItemBean) obj3).getUsed() == 1) {
                                obj2 = obj3;
                                break;
                            }
                        }
                        obj2 = (DressItemBean) obj2;
                    }
                    mw8Var.setValue(obj2);
                }
            }

            public final void onFailure(int i, String str) {
            }
        };
        Map defaultParams = jy3Var.getDefaultParams();
        defaultParams.put("dressUpType", String.valueOf(tab_room_borader));
        jy3Var.getRequest(UriProvider.userHaveDress(), defaultParams, httpRequestCallBack);
    }
}