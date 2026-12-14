package com.wooya.mobile.ui.letter;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import androidx.compose.animation.core.c;
import androidx.compose.ui.res.ResourceResolutionException;
import androidx.recyclerview.widget.RecyclerView;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.user.bean.letter.OfficialLetterBean;
import com.tongdaxing.xchat_core.user.bean.letter.OfficialLetterRewardBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import defpackage.bl8;
import defpackage.bzb;
import defpackage.c6d;
import defpackage.c7d;
import defpackage.d60;
import defpackage.d67;
import defpackage.d84;
import defpackage.dka;
import defpackage.e08;
import defpackage.ee3;
import defpackage.el8;
import defpackage.ep;
import defpackage.fo2;
import defpackage.fp;
import defpackage.g95;
import defpackage.i4b;
import defpackage.i62;
import defpackage.ic4;
import defpackage.id2;
import defpackage.in2;
import defpackage.k52;
import defpackage.k62;
import defpackage.ka1;
import defpackage.kd2;
import defpackage.kd6;
import defpackage.km2;
import defpackage.kw3;
import defpackage.ky4;
import defpackage.l10;
import defpackage.lff;
import defpackage.lm2;
import defpackage.ml2;
import defpackage.mw8;
import defpackage.n0f;
import defpackage.n10;
import defpackage.n11;
import defpackage.n43;
import defpackage.n4b;
import defpackage.nq;
import defpackage.o11;
import defpackage.o4b;
import defpackage.oq9;
import defpackage.p68;
import defpackage.q62;
import defpackage.qde;
import defpackage.qi2;
import defpackage.ric;
import defpackage.rja;
import defpackage.rs7;
import defpackage.t23;
import defpackage.ta7;
import defpackage.te2;
import defpackage.u7c;
import defpackage.uc2;
import defpackage.um5;
import defpackage.ux4;
import defpackage.wa1;
import defpackage.wga;
import defpackage.wt6;
import defpackage.xi7;
import defpackage.y00;
import defpackage.y42;
import defpackage.yed;
import defpackage.z8;
import defpackage.zk3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class LetterDetailDialog extends BaseComposeDialogFragment {
    public final ta7 b = a.b(new mg7(this, 0));
    public final ta7 c = a.b(new mg7(this, 1));

    public static final boolean Y6(mw8 mw8Var) {
        return ((Boolean) mw8Var.getValue()).booleanValue();
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void S6(kd2 kd2Var, int i) throws IllegalStateException, ResourceResolutionException, IllegalArgumentException {
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1639968581);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            X6(null, um5Var, (i2 << 3) & RoomEvent.ROOM_COUPLE_UP_MICRO);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(this, i, 22);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseComposeDialogFragment
    public final void V6(Window window) {
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(17);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:145:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:154:0x0486  */
    /* JADX WARN: Code duplicated, block: B:160:0x0499  */
    /* JADX WARN: Code duplicated, block: B:163:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:164:0x04db  */
    public final void X6(og7 og7Var, kd2 kd2Var, int i) throws IllegalStateException, ResourceResolutionException, IllegalArgumentException {
        og7 og7Var2;
        og7 og7Var3;
        int i2;
        og7 og7Var4;
        char c;
        ky4 ky4VarV;
        char c2;
        rid ridVarV;
        kw3 kw3Var;
        q62 q62Var;
        kw3 kw3Var2;
        bl8 bl8Var;
        OfficialLetterBean officialLetterBean;
        mw8 mw8Var;
        float f;
        boolean z;
        boolean z2;
        mw8 mw8Var2;
        OfficialLetterBean officialLetterBean2;
        String resourceOnlinePathById;
        Object objO;
        boolean z3;
        boolean z4;
        Object objO2;
        um5 um5Var;
        o11 o11Var = kd6.d;
        o11 o11Var2 = kd6.j;
        o11 o11Var3 = kd6.g;
        um5 um5Var2 = (um5) kd2Var;
        um5Var2.c0(-98268094);
        int i3 = (i & 6) == 0 ? i | 2 : i;
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? um5Var2.f(this) : um5Var2.h(this) ? 32 : 16;
        }
        if (um5Var2.R(i3 & 1, (i3 & 19) != 18)) {
            um5Var2.W();
            if ((i & 1) == 0 || um5Var2.A()) {
                qde qdeVarA = or7.a(um5Var2);
                if (qdeVarA == null) {
                    l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    og7Var3 = (og7) zk6.V(dka.a.b(og7.class), qdeVarA, (mt4) null, lff.u(qdeVarA), um5Var2);
                    i2 = i3 & (-15);
                }
            } else {
                um5Var2.U();
                i2 = i3 & (-15);
                og7Var3 = og7Var;
            }
            int i4 = i2;
            um5Var2.q();
            ux4 ux4Var = bzb.c;
            o11 o11Var4 = kd6.c;
            p68 p68VarC = ka1.c(o11Var4, false);
            int iHashCode = Long.hashCode(um5Var2.T);
            oq9 oq9VarL = um5Var2.l();
            el8 el8VarA = rja.A(um5Var2, ux4Var);
            uc2.r0.getClass();
            um5Var2.e0();
            boolean z5 = um5Var2.S;
            kw3 kw3Var3 = d67.T;
            if (z5) {
                um5Var2.k(kw3Var3);
            } else {
                um5Var2.n0();
            }
            q62 q62Var2 = e08.i;
            ep.P(um5Var2, p68VarC, q62Var2);
            q62 q62Var3 = e08.h;
            ep.P(um5Var2, oq9VarL, q62Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var4 = e08.j;
            ep.P(um5Var2, numValueOf, q62Var4);
            ep.N(um5Var2);
            q62 q62Var5 = e08.g;
            ep.P(um5Var2, el8VarA, q62Var5);
            Object objO3 = um5Var2.O();
            rs7 rs7Var = id2.a;
            if (objO3 == rs7Var) {
                objO3 = qi2.E(((ArrayList) this.b.getValue()).get(((Number) this.c.getValue()).intValue()));
                um5Var2.k0(objO3);
            }
            mw8 mw8Var3 = (mw8) objO3;
            Object objO4 = um5Var2.O();
            if (objO4 == rs7Var) {
                objO4 = qi2.E(new w2c());
                um5Var2.k0(objO4);
            }
            mw8 mw8Var4 = (mw8) objO4;
            Object objO5 = um5Var2.O();
            if (objO5 == rs7Var) {
                objO5 = qi2.E(Boolean.TRUE);
                um5Var2.k0(objO5);
            }
            mw8 mw8Var5 = (mw8) objO5;
            og7 og7Var5 = og7Var3;
            Object objO6 = um5Var2.O();
            if (objO6 == rs7Var) {
                objO6 = qi2.E(0);
                um5Var2.k0(objO6);
            }
            mw8 mw8Var6 = (mw8) objO6;
            Object objO7 = um5Var2.O();
            if (objO7 == rs7Var) {
                objO7 = qi2.E(Boolean.FALSE);
                um5Var2.k0(objO7);
            }
            mw8 mw8Var7 = (mw8) objO7;
            Object objO8 = um5Var2.O();
            if (objO8 == rs7Var) {
                objO8 = qi2.E(Boolean.FALSE);
                um5Var2.k0(objO8);
            }
            mw8 mw8Var8 = (mw8) objO8;
            OfficialLetterBean officialLetterBean3 = (OfficialLetterBean) mw8Var3.getValue();
            Integer numValueOf2 = officialLetterBean3 != null ? Integer.valueOf(officialLetterBean3.getType()) : null;
            Object objO9 = um5Var2.O();
            if (objO9 == rs7Var) {
                objO9 = new LetterDetailDialogScreen.1.1.1(mw8Var3, mw8Var4, mw8Var8, (in2) null);
                um5Var2.k0(objO9);
            }
            y00.e(um5Var2, numValueOf2, (Function2) objO9);
            OfficialLetterBean officialLetterBean4 = (OfficialLetterBean) mw8Var3.getValue();
            if (officialLetterBean4 == null) {
                um5Var2.a0(223374531);
                um5Var2.p(false);
                og7Var4 = og7Var5;
                z = true;
            } else {
                um5Var2.a0(223374532);
                boolean zContains = ((w2c) mw8Var4.getValue()).contains(Integer.valueOf(officialLetterBean4.getType()));
                ic4 ic4Var = km2.g;
                bl8 bl8Var2 = bl8.a;
                wa1 wa1Var = wa1.a;
                if (zContains) {
                    um5Var2.a0(1820871844);
                    d84 d84Var = fp.b;
                    float f2 = (((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 375) / 375.0f;
                    d84 d84Var2 = te2.h;
                    el8 el8VarA2 = wa1Var.a(bzb.m(bl8Var2, ((ee3) um5Var2.j(d84Var2)).n0(f2), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 585) / 375.0f)), o11Var3);
                    p68 p68VarC2 = ka1.c(o11Var4, false);
                    int iHashCode2 = Long.hashCode(um5Var2.T);
                    oq9 oq9VarL2 = um5Var2.l();
                    el8 el8VarA3 = rja.A(um5Var2, el8VarA2);
                    um5Var2.e0();
                    if (um5Var2.S) {
                        um5Var2.k(kw3Var3);
                    } else {
                        um5Var2.n0();
                    }
                    ep.P(um5Var2, p68VarC2, q62Var2);
                    ep.P(um5Var2, oq9VarL2, q62Var3);
                    z8.v(iHashCode2, um5Var2, q62Var4, um5Var2);
                    ep.P(um5Var2, el8VarA3, q62Var5);
                    int type = officialLetterBean4.getType();
                    OfficialLetterBean.Companion companion = OfficialLetterBean.Companion;
                    if (type == companion.getTYPE_GH()) {
                        int year = officialLetterBean4.getYear();
                        if (year == 1) {
                            resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_gh1);
                        } else if (year == 2) {
                            resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_gh2);
                        } else if (year == 3) {
                            resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_gh3);
                        } else if (year != 4) {
                            resourceOnlinePathById = year != 5 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_gh5) : AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_gh5);
                        } else {
                            resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_gh4);
                        }
                    } else if (type == companion.getTYPE_JD()) {
                        int year2 = officialLetterBean4.getYear();
                        if (year2 == 1) {
                            resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_jd1);
                        } else if (year2 == 2) {
                            resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_jd2);
                        } else if (year2 == 3) {
                            resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_jd3);
                        } else if (year2 != 4) {
                            resourceOnlinePathById = year2 != 5 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_jd5) : AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_jd5);
                        } else {
                            resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_jd4);
                        }
                    } else {
                        if (type == companion.getTYPE_ZB()) {
                            int year3 = officialLetterBean4.getYear();
                            if (year3 == 1) {
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_zb1);
                            } else if (year3 == 2) {
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_zb2);
                            } else if (year3 == 3) {
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_zb3);
                            } else if (year3 != 4) {
                                resourceOnlinePathById = year3 != 5 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_zb5) : AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_zb5);
                            } else {
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_zb4);
                            }
                        } else if (type == companion.getTYPE_WG()) {
                            int year4 = officialLetterBean4.getYear();
                            if (year4 == 1) {
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_wg1);
                            } else if (year4 == 2) {
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_wg2);
                            } else if (year4 == 3) {
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_wg3);
                            } else if (year4 != 4) {
                                resourceOnlinePathById = year4 != 5 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_wg5) : AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_wg5);
                            } else {
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_wg4);
                            }
                        } else {
                            resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_letter_bg_gh5);
                        }
                        and.b(resourceOnlinePathById, (String) null, wt6.f(um5Var2, ux4Var), ic4Var, (r52) null, um5Var2, 1572912, 1976);
                        boolean zBooleanValue = ((Boolean) mw8Var5.getValue()).booleanValue();
                        objO = um5Var2.O();
                        if (objO == rs7Var) {
                            objO = new gt(mw8Var5, 16);
                            um5Var2.k0(objO);
                        }
                        Z6(officialLetterBean4, zBooleanValue, (Function1) objO, um5Var2, ((i4 << 6) & 7168) | 384);
                        el8 el8VarB = d60.B(bzb.m(wa1Var.a(bl8Var2, o11Var2), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * RoomEvent.ROOM_EVENT_AUDIO_ROOM_PK_CANCEL) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 62) / 375.0f)), n10.e0(R.mipmap.ic_letter_bt_receive, um5Var2, 0), ic4Var, 0.0f, null, 54);
                        boolean zH = um5Var2.h(og7Var5) | um5Var2.h(officialLetterBean4);
                        if ((i4 & RoomEvent.ROOM_COUPLE_UP_MICRO) != 32 || ((i4 & 64) != 0 && um5Var2.h(this))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zH | z3;
                        objO2 = um5Var2.O();
                        if (!z4 || objO2 == rs7Var) {
                            um5Var = um5Var2;
                            yr yrVar = new yr(og7Var5, officialLetterBean4, this, mw8Var5, mw8Var3, 2);
                            og7Var4 = og7Var5;
                            um5Var.k0(yrVar);
                            objO2 = yrVar;
                        } else {
                            og7Var4 = og7Var5;
                            um5Var = um5Var2;
                        }
                        el8 el8VarM = ml2.m(el8VarB, false, null, (Function0) objO2, 15);
                        p68 p68VarC3 = ka1.c(o11Var, false);
                        int iHashCode3 = Long.hashCode(um5Var.T);
                        oq9 oq9VarL3 = um5Var.l();
                        el8 el8VarA4 = rja.A(um5Var, el8VarM);
                        um5Var.e0();
                        if (um5Var.S) {
                            um5Var.k(kw3Var3);
                        } else {
                            um5Var.n0();
                        }
                        ep.P(um5Var, p68VarC3, q62Var2);
                        ep.P(um5Var, oq9VarL3, q62Var3);
                        z8.v(iHashCode3, um5Var, q62Var4, um5Var);
                        ep.P(um5Var, el8VarA4, q62Var5);
                        um5 um5Var3 = um5Var;
                        c6d.a(rja.H(um5Var, R.string.receive), n10.d0(bl8Var2, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284621313L), null, n43.B(um5Var, 16), null, null, 0L, null, null, 0L, 0, false, 0, 0, new c7d(0L, 0L, null, 0L, 0L, null, 0, 0L, new mx9(false), null, 16252927), um5Var3, 384, 0, 131048);
                        z8.x(um5Var3, true, true, false);
                        z2 = false;
                        um5Var2 = um5Var3;
                        z = true;
                    }
                    and.b(resourceOnlinePathById, (String) null, wt6.f(um5Var2, ux4Var), ic4Var, (r52) null, um5Var2, 1572912, 1976);
                    boolean zBooleanValue2 = ((Boolean) mw8Var5.getValue()).booleanValue();
                    objO = um5Var2.O();
                    if (objO == rs7Var) {
                        objO = new gt(mw8Var5, 16);
                        um5Var2.k0(objO);
                    }
                    Z6(officialLetterBean4, zBooleanValue2, (Function1) objO, um5Var2, ((i4 << 6) & 7168) | 384);
                    el8 el8VarB2 = d60.B(bzb.m(wa1Var.a(bl8Var2, o11Var2), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * RoomEvent.ROOM_EVENT_AUDIO_ROOM_PK_CANCEL) / 375.0f), ((ee3) um5Var2.j(d84Var2)).n0((((Context) um5Var2.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 62) / 375.0f)), n10.e0(R.mipmap.ic_letter_bt_receive, um5Var2, 0), ic4Var, 0.0f, null, 54);
                    boolean zH2 = um5Var2.h(og7Var5) | um5Var2.h(officialLetterBean4);
                    if ((i4 & RoomEvent.ROOM_COUPLE_UP_MICRO) != 32) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    z4 = zH2 | z3;
                    objO2 = um5Var2.O();
                    if (z4) {
                        um5Var = um5Var2;
                        yr yrVar2 = new yr(og7Var5, officialLetterBean4, this, mw8Var5, mw8Var3, 2);
                        og7Var4 = og7Var5;
                        um5Var.k0(yrVar2);
                        objO2 = yrVar2;
                    } else {
                        um5Var = um5Var2;
                        yr yrVar3 = new yr(og7Var5, officialLetterBean4, this, mw8Var5, mw8Var3, 2);
                        og7Var4 = og7Var5;
                        um5Var.k0(yrVar3);
                        objO2 = yrVar3;
                    }
                    el8 el8VarM2 = ml2.m(el8VarB2, false, null, (Function0) objO2, 15);
                    p68 p68VarC4 = ka1.c(o11Var, false);
                    int iHashCode4 = Long.hashCode(um5Var.T);
                    oq9 oq9VarL4 = um5Var.l();
                    el8 el8VarA5 = rja.A(um5Var, el8VarM2);
                    um5Var.e0();
                    if (um5Var.S) {
                        um5Var.k(kw3Var3);
                    } else {
                        um5Var.n0();
                    }
                    ep.P(um5Var, p68VarC4, q62Var2);
                    ep.P(um5Var, oq9VarL4, q62Var3);
                    z8.v(iHashCode4, um5Var, q62Var4, um5Var);
                    ep.P(um5Var, el8VarA5, q62Var5);
                    um5 um5Var4 = um5Var;
                    c6d.a(rja.H(um5Var, R.string.receive), n10.d0(bl8Var2, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284621313L), null, n43.B(um5Var, 16), null, null, 0L, null, null, 0L, 0, false, 0, 0, new c7d(0L, 0L, null, 0L, 0L, null, 0, 0L, new mx9(false), null, 16252927), um5Var4, 384, 0, 131048);
                    z8.x(um5Var4, true, true, false);
                    z2 = false;
                    um5Var2 = um5Var4;
                    z = true;
                } else {
                    og7Var4 = og7Var5;
                    um5Var2.a0(1826846753);
                    d84 d84Var3 = te2.h;
                    ee3 ee3Var = (ee3) um5Var2.j(d84Var3);
                    um5Var2.a0(751663346);
                    float f3 = (-n10.O(requireContext())) / 2.0f;
                    d84 d84Var4 = fp.b;
                    float fV0 = f3 - ee3Var.v0(((ee3) um5Var2.j(d84Var3)).n0((((Context) um5Var2.j(d84Var4)).getResources().getDisplayMetrics().widthPixels * 300) / 375.0f));
                    um5Var2.p(false);
                    float f4 = -n10.O(requireContext());
                    float f5 = 0.5f * fV0;
                    float fO = n10.O(requireContext());
                    float f6 = Y6(mw8Var8) ? 1.0f : 0.0f;
                    if (((Boolean) mw8Var8.getValue()).booleanValue()) {
                        c = 2;
                        ky4VarV = wr0.V(1200, 0, mb4.b(), 2);
                    } else {
                        c = 2;
                        ky4VarV = wr0.V(0, 0, (lb4) null, 6);
                    }
                    um5 um5Var5 = um5Var2;
                    u7c u7cVarA = c.a(f6, ky4VarV, "bezier_progress", um5Var5, 3072, 20);
                    float fO2 = ((Boolean) mw8Var8.getValue()).booleanValue() ? n09.o(((Number) u7cVarA.getValue()).floatValue(), 0.0f, f4, fO) : 0.0f;
                    if (((Boolean) mw8Var8.getValue()).booleanValue()) {
                        fV0 = n09.o(((Number) u7cVarA.getValue()).floatValue(), fV0, f5, f5);
                    }
                    float f7 = fV0;
                    float f8 = ((Boolean) mw8Var8.getValue()).booleanValue() ? 0.0f : -25.0f;
                    Object objO10 = um5Var5.O();
                    if (objO10 == rs7Var) {
                        objO10 = new jf7(4);
                        um5Var5.k0(objO10);
                    }
                    u7c u7cVarA2 = c.a(f8, wr0.z((Function1) objO10), "envelope_rotationz", um5Var5, 3120, 20);
                    float f9 = ((Boolean) mw8Var8.getValue()).booleanValue() ? 0.0f : -25.0f;
                    Object objO11 = um5Var5.O();
                    if (objO11 == rs7Var) {
                        objO11 = new jf7(5);
                        um5Var5.k0(objO11);
                    }
                    u7c u7cVarA3 = c.a(f9, wr0.z((Function1) objO11), "envelope_rotationx", um5Var5, 3120, 20);
                    float f10 = ((Boolean) mw8Var8.getValue()).booleanValue() ? 0.82f : 0.2f;
                    if (((Boolean) mw8Var8.getValue()).booleanValue()) {
                        um5Var5.a0(1830516502);
                        Object objO12 = um5Var5.O();
                        if (objO12 == rs7Var) {
                            c2 = 6;
                            objO12 = new jf7(6);
                            um5Var5.k0(objO12);
                        } else {
                            c2 = 6;
                        }
                        rid ridVarZ = wr0.z((Function1) objO12);
                        um5Var5.p(false);
                        ridVarV = ridVarZ;
                    } else {
                        c2 = 6;
                        um5Var5.a0(1830834407);
                        um5Var5.p(false);
                        ridVarV = wr0.V(0, 0, (lb4) null, 6);
                    }
                    u7c u7cVarA4 = c.a(f10, ridVarV, "envelope_scale", um5Var5, 3072, 20);
                    u7c u7cVarA5 = c.a(((Boolean) mw8Var8.getValue()).booleanValue() ? 1.0f : 0.0f, wr0.U(200, 0, mb4.a()), "envelope_alpha", um5Var5, 3072, 20);
                    p68 p68VarC5 = ka1.c(o11Var4, false);
                    int iHashCode5 = Long.hashCode(um5Var5.T);
                    oq9 oq9VarL5 = um5Var5.l();
                    el8 el8VarA6 = rja.A(um5Var5, ux4Var);
                    um5Var5.e0();
                    if (um5Var5.S) {
                        kw3Var = kw3Var3;
                        um5Var5.k(kw3Var);
                    } else {
                        kw3Var = kw3Var3;
                        um5Var5.n0();
                    }
                    ep.P(um5Var5, p68VarC5, q62Var2);
                    ep.P(um5Var5, oq9VarL5, q62Var3);
                    z8.v(iHashCode5, um5Var5, q62Var4, um5Var5);
                    ep.P(um5Var5, el8VarA6, q62Var5);
                    if (((Boolean) mw8Var7.getValue()).booleanValue()) {
                        q62Var = q62Var4;
                        kw3Var2 = kw3Var;
                        bl8Var = bl8Var2;
                        um5Var5.a0(-1142205106);
                        um5Var5.p(false);
                    } else {
                        um5Var5.a0(-1143645645);
                        int type2 = officialLetterBean4.getType();
                        OfficialLetterBean.Companion companion2 = OfficialLetterBean.Companion;
                        int i5 = R.mipmap.ic_letter_mini_1;
                        if (type2 != companion2.getTYPE_GH()) {
                            if (type2 == companion2.getTYPE_JD()) {
                                i5 = R.mipmap.ic_letter_mini_2;
                            } else if (type2 == companion2.getTYPE_ZB()) {
                                i5 = R.mipmap.ic_letter_mini_3;
                            } else if (type2 == companion2.getTYPE_WG()) {
                                i5 = R.mipmap.ic_letter_mini_4;
                            }
                        }
                        Integer numValueOf3 = Integer.valueOf(i5);
                        el8 el8VarT = t23.t(wa1Var.a(e18.h(bzb.e(bl8Var2, 1.0f), 1.0f), o11Var3), ((Number) u7cVarA4.getValue()).floatValue(), ((Number) u7cVarA4.getValue()).floatValue(), ((Number) u7cVarA5.getValue()).floatValue(), fO2, f7, 0.0f, ((Number) u7cVarA3.getValue()).floatValue(), ((Number) u7cVarA2.getValue()).floatValue(), yed.b, null, false, 0L, 0L, 0, 1047200);
                        bl8Var = bl8Var2;
                        q62Var = q62Var4;
                        kw3Var2 = kw3Var;
                        and.b(numValueOf3, (String) null, el8VarT, (lm2) null, (r52) null, um5Var5, 48, 2040);
                        um5Var5 = um5Var5;
                        um5Var5.p(false);
                    }
                    if (((Number) mw8Var6.getValue()).intValue() != 0) {
                        um5Var5.a0(-1142087182);
                        el8 el8VarA7 = wa1Var.a(e18.h(bzb.e(bl8Var, 1.0f), 0.46182266f), o11Var3);
                        boolean zH3 = um5Var5.h(officialLetterBean4);
                        Object objO13 = um5Var5.O();
                        if (zH3 || objO13 == rs7Var) {
                            officialLetterBean2 = officialLetterBean4;
                            objO13 = new ac0(mw8Var7, officialLetterBean2, mw8Var6, mw8Var4, 4);
                            um5Var5.k0(objO13);
                        } else {
                            officialLetterBean2 = officialLetterBean4;
                        }
                        Function1 function1 = (Function1) objO13;
                        Object objO14 = um5Var5.O();
                        if (objO14 == rs7Var) {
                            objO14 = new gt(mw8Var6, 17);
                            um5Var5.k0(objO14);
                        }
                        officialLetterBean = officialLetterBean2;
                        cj3.a(function1, el8VarA7, (Function1) objO14, um5Var5, 384, 0);
                        um5Var5.p(false);
                    } else {
                        officialLetterBean = officialLetterBean4;
                        mw8Var6 = mw8Var6;
                        um5Var5.a0(-1140865906);
                        um5Var5.p(false);
                    }
                    if (((Number) mw8Var6.getValue()).intValue() == 0) {
                        um5Var5.a0(-1140722159);
                        Object objO15 = um5Var5.O();
                        if (objO15 == rs7Var) {
                            objO15 = qi2.E(Boolean.FALSE);
                            um5Var5.k0(objO15);
                        }
                        mw8 mw8Var9 = (mw8) objO15;
                        Boolean bool = (Boolean) mw8Var8.getValue();
                        bool.getClass();
                        Object objO16 = um5Var5.O();
                        if (objO16 == rs7Var) {
                            mw8Var2 = mw8Var8;
                            objO16 = new LetterDetailDialogScreen.1.2.2.3.1(mw8Var2, mw8Var9, (in2) null);
                            um5Var5.k0(objO16);
                        } else {
                            mw8Var2 = mw8Var8;
                        }
                        y00.e(um5Var5, bool, (Function2) objO16);
                        mw8Var = mw8Var2;
                        bl8 bl8Var3 = bl8Var;
                        el8 el8VarB3 = d60.B(and.p(bzb.m(n10.d0(wa1Var.a(bl8Var, o11Var2), 0.0f, 0.0f, 0.0f, ((ee3) um5Var5.j(d84Var3)).n0((((Context) um5Var5.j(d84Var4)).getResources().getDisplayMetrics().widthPixels * 100) / 375.0f), 7), ((ee3) um5Var5.j(d84Var3)).n0((((Context) um5Var5.j(d84Var4)).getResources().getDisplayMetrics().widthPixels * RoomEvent.ROOM_EVENT_AUDIO_ROOM_PK_CANCEL) / 375.0f), ((ee3) um5Var5.j(d84Var3)).n0((((Context) um5Var5.j(d84Var4)).getResources().getDisplayMetrics().widthPixels * 62) / 375.0f)), ((Number) c.a(((Boolean) mw8Var9.getValue()).booleanValue() ? 1.0f : 0.0f, wr0.V(300, 0, mb4.a(), 2), "button_alpha", um5Var5, 3072, 20).getValue()).floatValue()), n10.e0(R.mipmap.ic_letter_bt_receive, um5Var5, 0), ic4Var, 0.0f, null, 54);
                        boolean zH4 = um5Var5.h(officialLetterBean);
                        Object objO17 = um5Var5.O();
                        if (zH4 || objO17 == rs7Var) {
                            objO17 = new u16(6, officialLetterBean, mw8Var6);
                            um5Var5.k0(objO17);
                        }
                        el8 el8VarM3 = ml2.m(el8VarB3, false, null, (Function0) objO17, 15);
                        p68 p68VarC6 = ka1.c(o11Var, false);
                        int iHashCode6 = Long.hashCode(um5Var5.T);
                        oq9 oq9VarL6 = um5Var5.l();
                        el8 el8VarA8 = rja.A(um5Var5, el8VarM3);
                        um5Var5.e0();
                        if (um5Var5.S) {
                            um5Var5.k(kw3Var2);
                        } else {
                            um5Var5.n0();
                        }
                        ep.P(um5Var5, p68VarC6, q62Var2);
                        ep.P(um5Var5, oq9VarL6, q62Var3);
                        z8.v(iHashCode6, um5Var5, q62Var, um5Var5);
                        ep.P(um5Var5, el8VarA8, q62Var5);
                        um5 um5Var6 = um5Var5;
                        f = 1.0f;
                        c6d.a(rja.H(um5Var5, R.string.open), n10.d0(bl8Var3, 0.0f, ((ee3) um5Var5.j(d84Var3)).n0((((Context) um5Var5.j(d84Var4)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f), 0.0f, 0.0f, 13), n10.d(4284621313L), null, n43.B(um5Var5, 16), null, null, 0L, null, null, 0L, 0, false, 0, 0, new c7d(0L, 0L, null, 0L, 0L, null, 0, 0L, new mx9(false), null, 16252927), um5Var6, 384, 0, 131048);
                        um5Var5 = um5Var6;
                        z = true;
                        um5Var5.p(true);
                        um5Var5.p(false);
                    } else {
                        mw8Var = mw8Var8;
                        f = 1.0f;
                        z = true;
                        um5Var5.a0(-1137803602);
                        um5Var5.p(false);
                    }
                    Object objO18 = um5Var5.O();
                    if (objO18 == rs7Var) {
                        objO18 = qi2.E(Boolean.FALSE);
                        um5Var5.k0(objO18);
                    }
                    mw8 mw8Var10 = (mw8) objO18;
                    Boolean bool2 = (Boolean) mw8Var.getValue();
                    bool2.getClass();
                    Object objO19 = um5Var5.O();
                    if (objO19 == rs7Var) {
                        objO19 = new LetterDetailDialogScreen.1.2.2.6.1(mw8Var, mw8Var10, (in2) null);
                        um5Var5.k0(objO19);
                    }
                    y00.e(um5Var5, bool2, (Function2) objO19);
                    um5 um5Var7 = um5Var5;
                    and.b(R.mipmap.ic_letter_light, (String) null, and.p(ux4Var, ((Number) c.a(((Boolean) mw8Var10.getValue()).booleanValue() ? f : 0.0f, wr0.V(400, 0, mb4.a(), 2), "light_alpha", um5Var5, 3072, 20).getValue()).floatValue()), km2.a, (r52) null, um5Var7, 1572912, 1976);
                    um5Var2 = um5Var7;
                    um5Var2.p(z);
                    z2 = false;
                    um5Var2.p(false);
                }
                Unit unit = Unit.a;
                um5Var2.p(z2);
            }
            um5Var2.p(z);
            og7Var2 = og7Var4;
        } else {
            um5Var2.U();
            og7Var2 = og7Var;
        }
        wga wgaVarT = um5Var2.t();
        if (wgaVarT != null) {
            wgaVarT.d = new iw(this, og7Var2, i, 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r47v0, types: [com.wooya.mobile.ui.letter.LetterDetailDialog, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v49 */
    public final void Z6(OfficialLetterBean officialLetterBean, boolean z, Function1 function1, kd2 kd2Var, int i) throws ResourceResolutionException, IllegalArgumentException {
        OfficialLetterBean officialLetterBean2;
        int i2;
        long jD;
        long jD2;
        String strValueOf;
        int i3;
        kw3 kw3Var;
        ?? r14;
        q62 q62Var = e08.g;
        q62 q62Var2 = e08.j;
        q62 q62Var3 = e08.h;
        q62 q62Var4 = e08.i;
        function1.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-2134707187);
        if ((i & 6) == 0) {
            officialLetterBean2 = officialLetterBean;
            i2 = (um5Var.h(officialLetterBean2) ? 4 : 2) | i;
        } else {
            officialLetterBean2 = officialLetterBean;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= um5Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= um5Var.h(function1) ? 256 : RoomEvent.ROOM_EVENT_LEVEL_UP_BANNER;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & RecyclerView.ItemAnimator.FLAG_APPEARED_IN_PRE_LAYOUT) == 0 ? um5Var.f(this) : um5Var.h(this) ? RecyclerView.ItemAnimator.FLAG_MOVED : 1024;
        }
        if (um5Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (objO == rs7Var) {
                UserInfo cacheLoginUserInfo = ((IUserCore) fo2.c(IUserCore.class)).getCacheLoginUserInfo();
                objO = qi2.E(cacheLoginUserInfo != null ? cacheLoginUserInfo.avatar : null);
                um5Var.k0(objO);
            }
            mw8 mw8Var = (mw8) objO;
            Object objO2 = um5Var.O();
            if (objO2 == rs7Var) {
                UserInfo cacheLoginUserInfo2 = ((IUserCore) fo2.c(IUserCore.class)).getCacheLoginUserInfo();
                objO2 = qi2.E(cacheLoginUserInfo2 != null ? cacheLoginUserInfo2.nick : null);
                um5Var.k0(objO2);
            }
            mw8 mw8Var2 = (mw8) objO2;
            Object objO3 = um5Var.O();
            if (objO3 == rs7Var) {
                UserInfo cacheLoginUserInfo3 = ((IUserCore) fo2.c(IUserCore.class)).getCacheLoginUserInfo();
                objO3 = qi2.E(cacheLoginUserInfo3 != null ? Long.valueOf(cacheLoginUserInfo3.erbanNo) : null);
                um5Var.k0(objO3);
            }
            mw8 mw8Var3 = (mw8) objO3;
            int year = officialLetterBean2.getYear();
            if (year == 2) {
                jD = n10.d(4286611584L);
            } else if (year == 3) {
                jD = n10.d(4289489167L);
            } else if (year != 4) {
                jD = year != 5 ? n10.d(4289489167L) : n10.d(4287762348L);
            } else {
                jD = n10.d(4279190444L);
            }
            int year2 = officialLetterBean2.getYear();
            if (year2 == 2) {
                jD2 = n10.d(4288256409L);
            } else if (year2 == 3) {
                jD2 = n10.d(4290745435L);
            } else if (year2 != 4) {
                jD2 = year2 != 5 ? n10.d(4290745435L) : n10.d(4289616831L);
            } else {
                jD2 = n10.d(4284185791L);
            }
            long j = jD2;
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 87) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f);
            float fN1 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f);
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(n10.d0(bl8Var, fN0, 0.0f, fN1, 0.0f, 10), 1.0f);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarE);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z2 = um5Var.S;
            kw3 kw3Var2 = d67.T;
            if (z2) {
                um5Var.k(kw3Var2);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var4);
            ep.P(um5Var, oq9VarL, q62Var3);
            z8.v(iHashCode, um5Var, q62Var2, um5Var);
            ep.P(um5Var, el8VarA, q62Var);
            el8 el8VarF = n0f.f(bzb.l(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * RoomEvent.ROOM_EVENT_MIC_BG_UPDATE) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 60) / 375.0f)), i4b.a);
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarF);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var2);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC, q62Var4);
            ep.P(um5Var, oq9VarL2, q62Var3);
            z8.v(iHashCode2, um5Var, q62Var2, um5Var);
            ep.P(um5Var, el8VarA2, q62Var);
            int i4 = i2;
            and.b((String) mw8Var.getValue(), (String) null, bzb.c, km2.a, (r52) null, um5Var, 1573296, 1976);
            um5Var.p(true);
            String str = (String) mw8Var2.getValue();
            if (str == null) {
                str = "";
            }
            c6d.a(str, wt6.g(n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 2)), jD, null, n43.B(um5Var, 12), null, g95.h, 0L, null, null, 0L, 0, false, 0, 0, null, um5Var, 1572864, 0, 262056);
            Long l = (Long) mw8Var3.getValue();
            if (l == null || (strValueOf = String.valueOf(l.longValue())) == null) {
                strValueOf = "";
            }
            c6d.a(rja.G(R.string.me_user_id2, new Object[]{strValueOf}, um5Var), null, j, null, n43.B(um5Var, 12), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, um5Var, 0, 0, 262122);
            j6f.d(um5Var, bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f)));
            int type = officialLetterBean.getType();
            OfficialLetterBean.Companion companion = OfficialLetterBean.Companion;
            if (type == companion.getTYPE_GH()) {
                i3 = R.string.letter_text_gh;
            } else if (type == companion.getTYPE_JD()) {
                i3 = R.string.letter_text_jd;
            } else if (type == companion.getTYPE_ZB()) {
                i3 = R.string.letter_text_zb;
            } else {
                i3 = type == companion.getTYPE_WG() ? R.string.letter_text_wg : R.string.no_list_data;
            }
            String str2 = (String) mw8Var2.getValue();
            if (str2 == null) {
                str2 = "";
            }
            c6d.a(ric.D(rja.G(i3, new Object[]{str2, String.valueOf(officialLetterBean.getYear())}, um5Var), "\n\n", rja.H(um5Var, R.string.letter_text_thanks)), a10.d1(bzb.g(bzb.e(bl8Var, 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * RoomEvent.ROOM_EVENT_AUDIO_ROOM_PK_SCROE_UPDATE) / 375.0f)), a10.O0(um5Var)), j, null, n43.B(um5Var, 10), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, um5Var, 0, 0, 262120);
            gs7.q((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bl8Var, um5Var);
            el8 el8VarE2 = bzb.e(bl8Var, 1.0f);
            o4b o4bVarA = n4b.a(y00.f, kd6.l, um5Var, 6);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarE2);
            um5Var.e0();
            if (um5Var.S) {
                kw3Var = kw3Var2;
                um5Var.k(kw3Var);
            } else {
                kw3Var = kw3Var2;
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA, q62Var4);
            ep.P(um5Var, oq9VarL3, q62Var3);
            z8.v(iHashCode3, um5Var, q62Var2, um5Var);
            ep.P(um5Var, el8VarA3, q62Var);
            List<OfficialLetterRewardBean> rewards = officialLetterBean.getRewards();
            if (rewards == null) {
                um5Var.a0(-585989693);
                r14 = 0;
                um5Var.p(false);
            } else {
                r14 = 0;
                um5Var.a0(-585989692);
                Iterator it = rewards.iterator();
                while (it.hasNext()) {
                    a7((OfficialLetterRewardBean) it.next(), officialLetterBean.getYear(), um5Var, (i4 >> 3) & 896);
                }
                um5Var.p(false);
                Unit unit = Unit.a;
            }
            um5Var.p(true);
            d84 d84Var3 = fp.b;
            float f2 = (((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f;
            d84 d84Var4 = te2.h;
            gs7.q((ee3) um5Var.j(d84Var4), f2, bl8Var, um5Var);
            n11 n11Var = kd6.m;
            int i5 = ((i4 & RoomEvent.ROOM_COUPLE_UP_MICRO) == 32 ? 1 : r14) | ((i4 & 896) == 256 ? 1 : r14);
            Object objO4 = um5Var.O();
            if (i5 != 0 || objO4 == rs7Var) {
                objO4 = new ng7((int) r14, function1, z);
                um5Var.k0(objO4);
            }
            el8 el8VarM = ml2.m(bl8Var, r14, null, (Function0) objO4, 15);
            o4b o4bVarA2 = n4b.a(y00.a, n11Var, um5Var, 48);
            int iHashCode4 = Long.hashCode(um5Var.T);
            oq9 oq9VarL4 = um5Var.l();
            el8 el8VarA4 = rja.A(um5Var, el8VarM);
            uc2.r0.getClass();
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, o4bVarA2, q62Var4);
            ep.P(um5Var, oq9VarL4, q62Var3);
            z8.v(iHashCode4, um5Var, q62Var2, um5Var);
            ep.P(um5Var, el8VarA4, q62Var);
            n10.f(wt6.o0(um5Var, z ? R.mipmap.ic_birthday_reward_check2 : R.mipmap.ic_birthday_reward_check1), "", bzb.l(n10.d0(bl8Var, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var4)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 11), ((ee3) um5Var.j(d84Var4)).n0((((Context) um5Var.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f)), null, km2.g, 0.0f, i08.n(j), um5Var, 24632, 40);
            c6d.a(rja.H(um5Var, R.string.get_auto_wear), null, j, null, n43.B(um5Var, 8), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, um5Var, 0, 0, 262122);
            um5Var = um5Var;
            um5Var.p(true);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new x54((Object) this, officialLetterBean, z, function1, i, 3);
        }
    }

    public final void a7(OfficialLetterRewardBean officialLetterRewardBean, int i, kd2 kd2Var, int i2) throws ResourceResolutionException, IllegalArgumentException {
        int i3;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(606577015);
        if ((i2 & 6) == 0) {
            i3 = (um5Var.h(officialLetterRewardBean) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= um5Var.d(i) ? 32 : 16;
        }
        if (um5Var.R(i3 & 1, (i3 & 19) != 18)) {
            xi7 xi7VarL = rs7.l((i == 2 || i == 4) ? y42.h(new k52(n10.d(4289507509L)), new k52(n10.d(4293849322L))) : y42.h(new k52(n10.d(4292381274L)), new k52(n10.d(4294692765L))));
            xi7 xi7VarL2 = rs7.l((i == 2 || i == 4) ? y42.h(new k52(n10.d(4292927712L)), new k52(n10.d(4288391106L))) : y42.h(new k52(n10.d(4294966233L)), new k52(n10.d(4294953984L))));
            int i4 = (i == 1 || i == 3 || i == 5) ? R.mipmap.ic_letter_item_bg_light1 : R.mipmap.ic_letter_item_bg_light2;
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 54) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f);
            bl8 bl8Var = bl8.a;
            el8 el8VarK = l06.k(gs7.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, zk3.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f, bzb.l(bl8Var, fN0)), xi7VarL, 4), ((ee3) um5Var.j(d84Var2)).n0(((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels / 375.0f), xi7VarL2, i4b.a(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f)));
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarK);
            uc2.r0.getClass();
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(d67.T);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC, e08.i);
            ep.P(um5Var, oq9VarL, e08.h);
            ep.P(um5Var, Integer.valueOf(iHashCode), e08.j);
            ep.N(um5Var);
            ep.P(um5Var, el8VarA, e08.g);
            androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(i4, um5Var, 0);
            el8 el8VarL = bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 54) / 375.0f));
            o11 o11Var = kd6.g;
            wa1 wa1Var = wa1.a;
            n10.f(aVarE0, null, wt6.h(um5Var, wa1Var.a(el8VarL, o11Var)), null, km2.g, 0.0f, null, um5Var, 24632, RoomEvent.ROOM_VIDEO_PK_INVITE_AGREE_NOTIFY);
            and.b(officialLetterRewardBean.getDrawUrl(), (String) null, wa1Var.a(bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 48) / 375.0f)), o11Var), km2.b, (r52) null, um5Var, 1572912, 1976);
            c6d.a(String.valueOf(officialLetterRewardBean.getShowName()), wt6.g(wa1Var.a(n10.s(bzb.g(bzb.e(bl8Var, 1.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 15) / 375.0f)), n10.d(2151682567L), n43.h), kd6.j)), k52.c, null, n43.B(um5Var, 10), null, null, 0L, null, null, 0L, 0, false, 1, 0, new c7d(0L, 0L, null, 0L, 0L, null, 3, 0L, null, null, 16744447), um5Var, 384, 24576, 114664);
            um5Var = um5Var;
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new bs2(this, officialLetterRewardBean, i, i2);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final boolean isCancelable() {
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            nq.d(window);
            window.getDecorView().setSystemUiVisibility(1284);
            nq.s(window, false);
        }
        setStyle(1, R.style.FullScreenStatusBarDialogStyle);
    }
}