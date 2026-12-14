package com.wooya.mobile.room.gift.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.GiftTabBean;
import com.tongdaxing.xchat_core.gift.IGiftCore;
import com.tongdaxing.xchat_core.pools.GiftTrackPools;
import com.tongdaxing.xchat_core.user.bean.user.GiftPagerSelectorInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.view.PageIndicatorView;
import com.wooya.mobile.room.gift.fragment.GiftRvPagerFragment;
import defpackage.fr5;
import defpackage.iq5;
import defpackage.ir5;
import defpackage.jq2;
import defpackage.jr5;
import defpackage.qf5;
import defpackage.ws5;
import defpackage.yq5;
import defpackage.zp5;
import defpackage.zq5;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: currentUid
 */

public final class GiftRvPagerFragment extends BaseGiftFragment implements zq5 {
    public static final /* synthetic */ int v = 0;
    public PagerGridLayoutManager e;
    public final ta7 f;
    public final ta7 g;
    public GiftInfo h;
    public ArrayList i;
    public int j;
    public int k;
    public int l;
    public qf5 m;
    public RecyclerView.RecycledViewPool n;
    public yq5 o;
    public boolean p;
    public ir5 q;
    public SparseArray r;
    public final ta7 s;
    public String t;
    public GiftPagerSelectorInfo u;

    public GiftRvPagerFragment() {
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: gr5
            public final /* synthetic */ GiftRvPagerFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                GiftRvPagerFragment giftRvPagerFragment = this.b;
                switch (i2) {
                    case 0:
                        int i3 = GiftRvPagerFragment.v;
                        Bundle arguments = giftRvPagerFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("GIFT_TYPE", 1) : 1);
                    case 1:
                        int i4 = GiftRvPagerFragment.v;
                        Bundle arguments2 = giftRvPagerFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("SEND_TYPE", 0) : 0);
                    default:
                        int i5 = GiftRvPagerFragment.v;
                        Bundle arguments3 = giftRvPagerFragment.getArguments();
                        Serializable serializable = arguments3 != null ? arguments3.getSerializable("GIFT_TAB") : null;
                        if (serializable instanceof GiftTabBean) {
                            return (GiftTabBean) serializable;
                        }
                        return null;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = a.a(lazyThreadSafetyMode, function0);
        final int i2 = 1;
        a.a(lazyThreadSafetyMode, new Function0(this) { // from class: gr5
            public final /* synthetic */ GiftRvPagerFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                GiftRvPagerFragment giftRvPagerFragment = this.b;
                switch (i3) {
                    case 0:
                        int i4 = GiftRvPagerFragment.v;
                        Bundle arguments = giftRvPagerFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("GIFT_TYPE", 1) : 1);
                    case 1:
                        int i5 = GiftRvPagerFragment.v;
                        Bundle arguments2 = giftRvPagerFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("SEND_TYPE", 0) : 0);
                    default:
                        int i6 = GiftRvPagerFragment.v;
                        Bundle arguments3 = giftRvPagerFragment.getArguments();
                        Serializable serializable = arguments3 != null ? arguments3.getSerializable("GIFT_TAB") : null;
                        if (serializable instanceof GiftTabBean) {
                            return (GiftTabBean) serializable;
                        }
                        return null;
                }
            }
        });
        final int i3 = 2;
        this.g = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: gr5
            public final /* synthetic */ GiftRvPagerFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                GiftRvPagerFragment giftRvPagerFragment = this.b;
                switch (i4) {
                    case 0:
                        int i5 = GiftRvPagerFragment.v;
                        Bundle arguments = giftRvPagerFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("GIFT_TYPE", 1) : 1);
                    case 1:
                        int i6 = GiftRvPagerFragment.v;
                        Bundle arguments2 = giftRvPagerFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("SEND_TYPE", 0) : 0);
                    default:
                        int i7 = GiftRvPagerFragment.v;
                        Bundle arguments3 = giftRvPagerFragment.getArguments();
                        Serializable serializable = arguments3 != null ? arguments3.getSerializable("GIFT_TAB") : null;
                        if (serializable instanceof GiftTabBean) {
                            return (GiftTabBean) serializable;
                        }
                        return null;
                }
            }
        });
        this.s = a.a(lazyThreadSafetyMode, new hq5(8));
    }

    @Override // defpackage.zq5
    public final void K3(int i, GiftInfo giftInfo) {
        giftInfo.getClass();
        if (giftInfo.getGiftId() == iq5.c) {
            return;
        }
        iq5.c = giftInfo.getGiftId();
        this.h = giftInfo;
        yq5 yq5Var = this.o;
        if (yq5Var != null) {
            yq5Var.notifyItemRangeChanged(0, yq5Var.getItemCount());
        }
        zq5 zq5VarX6 = X6();
        if (zq5VarX6 != null) {
            zq5VarX6.K3(i, giftInfo);
        }
    }

    @Override // cc.taylorzhang.fragmentvisibility.VisibilityFragment
    public final void V6() {
        PagerGridLayoutManager pagerGridLayoutManager = new PagerGridLayoutManager(2, 4);
        this.e = pagerGridLayoutManager;
        pagerGridLayoutManager.v = true;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        GiftTabBean giftTabBean = (GiftTabBean) this.g.getValue();
        if (giftTabBean == null) {
            giftTabBean = new GiftTabBean();
        }
        yq5 yq5Var = new yq5(contextRequireContext, giftTabBean);
        yq5Var.i.setValue(yq5Var, yq5.o[0], this);
        yq5Var.setHasStableIds(true);
        yq5Var.h = this.r;
        yq5Var.e(this.u);
        int i = this.k;
        int i2 = this.j;
        int i3 = this.l;
        yq5Var.d = i;
        yq5Var.c = i2;
        yq5Var.e = i3;
        yq5Var.notifyItemRangeChanged(0, yq5Var.getItemCount());
        this.o = yq5Var;
        qf5 qf5Var = this.m;
        if (qf5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = qf5Var.b;
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setLayoutManager(this.e);
        wt6.F("GiftRvPagerFragment--", zk3.r("_recycledViewPool is null : ", this.n == null), new long[]{701, 1001});
        recyclerView.setRecycledViewPool(this.n);
        recyclerView.setAdapter(this.o);
        recyclerView.setHasFixedSize(true);
        PagerGridLayoutManager pagerGridLayoutManager2 = this.e;
        if (pagerGridLayoutManager2 != null) {
            pagerGridLayoutManager2.s = new hr5(this, 0);
        }
        Z6(false);
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final GiftInfo W6() {
        return this.h;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void Y6(boolean z, boolean z2) {
        Iterable iterable;
        Pair pair;
        zq5 zq5VarX6;
        GiftInfo giftInfo;
        zq5 zq5VarX7;
        Object next;
        if (this.p && (iterable = this.i) != null) {
            if (iterable.isEmpty()) {
                iterable = null;
            }
            if (iterable != null) {
                Iterator it = iterable.iterator();
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        pair = null;
                        break;
                    }
                    int i3 = i2 + 1;
                    Object next2 = it.next();
                    try {
                        GiftInfo giftInfo2 = (GiftInfo) next2;
                        if (giftInfo2.getGiftId() == iq5.a && giftInfo2.getGiftType() == iq5.b) {
                            pair = new Pair(Integer.valueOf(i2), next2);
                            break;
                        }
                    } catch (Exception unused) {
                    }
                    i2 = i3;
                }
                if (pair != null) {
                    iq5.a();
                    this.h = (GiftInfo) pair.getSecond();
                    iq5.c = ((GiftInfo) pair.getSecond()).getGiftId();
                    yq5 yq5Var = this.o;
                    if (yq5Var != null) {
                        yq5Var.notifyItemRangeChanged(0, iterable.size());
                    }
                    qf5 qf5Var = this.m;
                    if (qf5Var == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    qf5Var.a.setSelectedPage(((Number) pair.getFirst()).intValue() / 8);
                    qf5 qf5Var2 = this.m;
                    if (qf5Var2 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    qf5Var2.b.post(new fr5(this, pair, i));
                    GiftInfo giftInfo3 = this.h;
                    if (giftInfo3 == null || (zq5VarX6 = X6()) == null) {
                        return;
                    }
                    zq5VarX6.K3(((Number) pair.getFirst()).intValue(), giftInfo3);
                    return;
                }
                yq5 yq5Var2 = this.o;
                if (yq5Var2 != null) {
                    yq5Var2.notifyItemRangeChanged(0, iterable.size());
                }
                if (!z2) {
                    giftInfo = null;
                } else if (iq5.c == -1) {
                    giftInfo = (GiftInfo) CollectionsKt.N(0, iterable);
                    if (giftInfo != null) {
                        iq5.c = giftInfo.getGiftId();
                    } else {
                        giftInfo = null;
                    }
                } else {
                    Iterator it2 = iterable.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((GiftInfo) next).getGiftId() != iq5.c);
                    giftInfo = (GiftInfo) next;
                }
                this.h = giftInfo;
                if (z) {
                    GiftInfo giftInfo4 = (GiftInfo) iterable.get(0);
                    this.h = giftInfo4;
                    if (giftInfo4 != null) {
                        int i4 = iq5.a;
                        iq5.c = giftInfo4.getGiftId();
                    }
                    qf5 qf5Var3 = this.m;
                    if (qf5Var3 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    qf5Var3.a.setSelectedPage(0);
                    qf5 qf5Var4 = this.m;
                    if (qf5Var4 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    RecyclerView.LayoutManager layoutManager = qf5Var4.b.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.scrollToPosition(0);
                    }
                    GiftInfo giftInfo5 = this.h;
                    if (giftInfo5 == null || (zq5VarX7 = X6()) == null) {
                        return;
                    }
                    zq5VarX7.K3(1, giftInfo5);
                }
            }
        }
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void Z6(boolean z) {
        Pair pair;
        zq5 zq5VarX6;
        ArrayList arrayList;
        yq5 yq5Var;
        if (isAdded()) {
            int iIntValue = ((Number) this.f.getValue()).intValue();
            int id_package = GiftTabBean.Companion.getID_PACKAGE();
            ta7 ta7Var = this.s;
            int i = 1;
            int i2 = 0;
            if (iIntValue == id_package) {
                List packageGiftList = ((IGiftCore) ta7Var.getValue()).getPackageGiftList();
                this.i = packageGiftList != null ? new ArrayList(packageGiftList) : null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                GiftTabBean giftTabBean = (GiftTabBean) this.g.getValue();
                if (giftTabBean != null) {
                    List giftTypes = giftTabBean.getGiftTypes();
                    if (giftTypes != null) {
                        ArrayList arrayList3 = new ArrayList(z42.o(giftTypes, 10));
                        Iterator it = giftTypes.iterator();
                        while (it.hasNext()) {
                            EmptyList giftInfosByType = ((IGiftCore) ta7Var.getValue()).getGiftInfosByType(((Number) it.next()).intValue());
                            if (giftInfosByType == null) {
                                giftInfosByType = EmptyList.INSTANCE;
                            }
                            arrayList3.add(Boolean.valueOf(arrayList2.addAll(giftInfosByType)));
                        }
                    }
                    List giftIds = giftTabBean.getGiftIds();
                    if (giftIds != null) {
                        ArrayList arrayList4 = new ArrayList(z42.o(giftIds, 10));
                        Iterator it2 = giftIds.iterator();
                        while (it2.hasNext()) {
                            GiftInfo giftInfoFindGiftInfoById = ((IGiftCore) ta7Var.getValue()).findGiftInfoById(((Number) it2.next()).intValue());
                            arrayList4.add(giftInfoFindGiftInfoById != null ? Boolean.valueOf(arrayList2.add(giftInfoFindGiftInfoById)) : null);
                        }
                    }
                    int sortType = giftTabBean.getSortType();
                    GiftTabBean.Companion companion = GiftTabBean.Companion;
                    if (sortType == companion.getSORT_TYPE_COIN_MIN()) {
                        if (arrayList2.size() > 1) {
                            d52.r(arrayList2, new jq2(26));
                        }
                    } else if (sortType == companion.getSORT_TYPE_COIN_MAX()) {
                        if (arrayList2.size() > 1) {
                            d52.r(arrayList2, new jq2(28));
                        }
                    } else if (sortType == companion.getSORT_TYPE_COIN_CUSTOM()) {
                        long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
                        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        List cpList = cacheLoginUserInfo != null ? cacheLoginUserInfo.getCpList() : null;
                        if (arrayList2.size() > 1) {
                            d52.r(arrayList2, new jr5(cpList, i2, currentUid));
                        }
                    } else if (sortType == companion.getSORT_TYPE_SEQ() && arrayList2.size() > 1) {
                        d52.r(arrayList2, new jq2(27));
                    }
                    this.i = arrayList2;
                }
            }
            if (!this.p && (arrayList = this.i) != null && !arrayList.isEmpty()) {
                if (this.q == null && (yq5Var = this.o) != null) {
                    qf5 qf5Var = this.m;
                    if (qf5Var == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    RecyclerView recyclerView = qf5Var.b;
                    recyclerView.getClass();
                    RecyclerView.RecycledViewPool recycledViewPool = recyclerView.getRecycledViewPool();
                    recycledViewPool.getClass();
                    ArrayList arrayList5 = this.i;
                    int iMin = Math.min(8, arrayList5 != null ? arrayList5.size() : 0);
                    recycledViewPool.setMaxRecycledViews(1, 8);
                    ir5 ir5Var = new ir5(recycledViewPool, iMin, yq5Var, recyclerView, this, z);
                    this.q = ir5Var;
                    recyclerView.postOnAnimation(ir5Var);
                    return;
                }
                return;
            }
            if (!TextUtils.isEmpty(this.t)) {
                a7(this.t);
                return;
            }
            ArrayList arrayList6 = this.i;
            if (arrayList6 == null || arrayList6.isEmpty()) {
                qf5 qf5Var2 = this.m;
                if (qf5Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(qf5Var2.c);
                qf5 qf5Var3 = this.m;
                if (qf5Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(qf5Var3.a);
                qf5 qf5Var4 = this.m;
                if (qf5Var4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(qf5Var4.b);
                yq5 yq5Var2 = this.o;
                if (yq5Var2 != null) {
                    ArrayList arrayList7 = this.i;
                    kx6[] kx6VarArr = yq5.o;
                    yq5Var2.d(arrayList7, null);
                }
                qf5 qf5Var5 = this.m;
                if (qf5Var5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                qf5Var5.a.initIndicator(0);
                qf5 qf5Var6 = this.m;
                if (qf5Var6 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                qf5Var6.a.removeAllViews();
                try {
                    ArrayList arrayList8 = this.i;
                    if (arrayList8 != null) {
                        arrayList8.clear();
                        Unit unit = Unit.a;
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    Unit unit2 = Unit.a;
                    return;
                }
            }
            qf5 qf5Var7 = this.m;
            if (qf5Var7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(qf5Var7.a);
            qf5 qf5Var8 = this.m;
            if (qf5Var8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(qf5Var8.b);
            qf5 qf5Var9 = this.m;
            if (qf5Var9 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(qf5Var9.c);
            yq5 yq5Var3 = this.o;
            if (yq5Var3 != null) {
                ArrayList arrayList9 = this.i;
                kx6[] kx6VarArr2 = yq5.o;
                yq5Var3.d(arrayList9, null);
            }
            ArrayList arrayList10 = this.i;
            if (arrayList10 != null) {
                qf5 qf5Var10 = this.m;
                if (qf5Var10 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                qf5Var10.a.initIndicator((int) Math.ceil(((double) arrayList10.size()) / 8.0d));
            }
            qf5 qf5Var11 = this.m;
            if (qf5Var11 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            PageIndicatorView pageIndicatorView = qf5Var11.a;
            PagerGridLayoutManager pagerGridLayoutManager = this.e;
            pageIndicatorView.setSelectedPage(pagerGridLayoutManager != null ? pagerGridLayoutManager.g : 0);
            ArrayList arrayList11 = this.i;
            if (arrayList11 == null) {
                pair = null;
                break;
            }
            Iterator it3 = arrayList11.iterator();
            int i3 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    pair = null;
                    break;
                }
                int i4 = i3 + 1;
                Object next = it3.next();
                try {
                    GiftInfo giftInfo = (GiftInfo) next;
                    if (giftInfo.getGiftId() == iq5.a && giftInfo.getGiftType() == iq5.b) {
                        pair = new Pair(Integer.valueOf(i3), next);
                        break;
                    }
                } catch (Exception unused2) {
                }
                i3 = i4;
            }
            if (pair != null) {
                this.h = (GiftInfo) pair.getSecond();
                int i5 = iq5.a;
                iq5.c = ((GiftInfo) pair.getSecond()).getGiftId();
                yq5 yq5Var4 = this.o;
                if (yq5Var4 != null) {
                    ArrayList arrayList12 = this.i;
                    yq5Var4.notifyItemRangeChanged(0, arrayList12 != null ? arrayList12.size() : 0);
                }
                qf5 qf5Var12 = this.m;
                if (qf5Var12 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                qf5Var12.a.setSelectedPage(((Number) pair.getFirst()).intValue() / 8);
                qf5 qf5Var13 = this.m;
                if (qf5Var13 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                qf5Var13.b.post(new fr5(this, pair, i));
                iq5.a();
            } else {
                ArrayList arrayList13 = this.i;
                if (z) {
                    GiftInfo giftInfo2 = arrayList13 != null ? (GiftInfo) arrayList13.get(0) : null;
                    this.h = giftInfo2;
                    if (giftInfo2 != null) {
                        int i6 = iq5.a;
                        iq5.c = giftInfo2.getGiftId();
                    }
                    qf5 qf5Var14 = this.m;
                    if (qf5Var14 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    qf5Var14.a.setSelectedPage(0);
                    qf5 qf5Var15 = this.m;
                    if (qf5Var15 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    RecyclerView.LayoutManager layoutManager = qf5Var15.b.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.scrollToPosition(0);
                    }
                } else {
                    GiftInfo giftInfo3 = arrayList13 != null ? (GiftInfo) arrayList13.get(0) : null;
                    this.h = giftInfo3;
                    if (giftInfo3 != null) {
                        int i7 = iq5.a;
                        iq5.c = giftInfo3.getGiftId();
                    }
                }
            }
            GiftInfo giftInfo4 = this.h;
            if (giftInfo4 == null || (zq5VarX6 = X6()) == null) {
                return;
            }
            zq5VarX6.K3(0, giftInfo4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void a7(String str) {
        zq5 zq5VarX6;
        List list;
        ArrayList arrayList;
        if (!isAdded() || getContext() == null) {
            return;
        }
        this.t = str;
        if (this.p) {
            GiftInfo giftInfo = null;
            if (str == null || str.length() == 0) {
                yq5 yq5Var = this.o;
                Integer numValueOf = yq5Var != null ? Integer.valueOf(yq5Var.getItemCount()) : null;
                ArrayList arrayList2 = this.i;
                if (Intrinsics.b(numValueOf, arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null)) {
                    qf5 qf5Var = this.m;
                    if (qf5Var == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(qf5Var.a);
                    qf5 qf5Var2 = this.m;
                    if (qf5Var2 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(qf5Var2.b);
                    qf5 qf5Var3 = this.m;
                    if (qf5Var3 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(qf5Var3.c);
                    yq5 yq5Var2 = this.o;
                    if (yq5Var2 != null) {
                        ArrayList arrayList3 = this.i;
                        kx6[] kx6VarArr = yq5.o;
                        yq5Var2.d(arrayList3, null);
                    }
                    ArrayList arrayList4 = this.i;
                    if (arrayList4 != null) {
                        qf5 qf5Var4 = this.m;
                        if (qf5Var4 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        qf5Var4.a.initIndicator((int) Math.ceil(((double) arrayList4.size()) / 8.0d));
                    }
                    qf5 qf5Var5 = this.m;
                    if (qf5Var5 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    PageIndicatorView pageIndicatorView = qf5Var5.a;
                    PagerGridLayoutManager pagerGridLayoutManager = this.e;
                    pageIndicatorView.setSelectedPage(pagerGridLayoutManager != null ? pagerGridLayoutManager.g : 0);
                } else {
                    Z6(true);
                }
            } else {
                ArrayList arrayList5 = this.i;
                if (arrayList5 != null) {
                    arrayList = new ArrayList();
                    for (Object obj : arrayList5) {
                        GiftInfo giftInfo2 = (GiftInfo) obj;
                        String giftName = giftInfo2.getGiftName();
                        if (giftName != null) {
                            Locale locale = Locale.ROOT;
                            String lowerCase = giftName.toLowerCase(locale);
                            lowerCase.getClass();
                            String lowerCase2 = str.toLowerCase(locale);
                            lowerCase2.getClass();
                            if (!StringsKt.D(lowerCase, lowerCase2, false)) {
                                if (giftInfo2.getCelebrityErbanNo() > 0 || !StringsKt.D(String.valueOf(giftInfo2.getCelebrityErbanNo()), str, false)) {
                                }
                            }
                            arrayList.add(obj);
                        } else if (giftInfo2.getCelebrityErbanNo() > 0) {
                        }
                    }
                } else {
                    arrayList = null;
                }
                GiftInfo giftInfo3 = arrayList != null ? (GiftInfo) CollectionsKt.N(0, arrayList) : null;
                this.h = giftInfo3;
                int i = iq5.a;
                iq5.c = giftInfo3 != null ? giftInfo3.getGiftId() : -1;
                if (arrayList == null || arrayList.isEmpty()) {
                    qf5 qf5Var6 = this.m;
                    if (qf5Var6 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(qf5Var6.c);
                    qf5 qf5Var7 = this.m;
                    if (qf5Var7 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(qf5Var7.a);
                    qf5 qf5Var8 = this.m;
                    if (qf5Var8 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(qf5Var8.b);
                    yq5 yq5Var3 = this.o;
                    if (yq5Var3 != null) {
                        if (!skd.g(arrayList)) {
                            arrayList = null;
                        }
                        kx6[] kx6VarArr2 = yq5.o;
                        yq5Var3.d(arrayList, null);
                    }
                    qf5 qf5Var9 = this.m;
                    if (qf5Var9 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    qf5Var9.a.initIndicator(0);
                    qf5 qf5Var10 = this.m;
                    if (qf5Var10 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    qf5Var10.a.removeAllViews();
                } else {
                    qf5 qf5Var11 = this.m;
                    if (qf5Var11 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(qf5Var11.a);
                    qf5 qf5Var12 = this.m;
                    if (qf5Var12 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(qf5Var12.b);
                    qf5 qf5Var13 = this.m;
                    if (qf5Var13 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(qf5Var13.c);
                    qf5 qf5Var14 = this.m;
                    if (qf5Var14 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    qf5Var14.a.initIndicator((int) Math.ceil(((double) arrayList.size()) / 8.0d));
                    yq5 yq5Var4 = this.o;
                    if (yq5Var4 != null) {
                        if (!skd.g(arrayList)) {
                            arrayList = null;
                        }
                        kx6[] kx6VarArr3 = yq5.o;
                        yq5Var4.d(arrayList, null);
                    }
                    qf5 qf5Var15 = this.m;
                    if (qf5Var15 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    RecyclerView.LayoutManager layoutManager = qf5Var15.b.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.scrollToPosition(0);
                    }
                }
            }
            yq5 yq5Var5 = this.o;
            if (yq5Var5 != null) {
                if (!sxe.E(yq5Var5.f) && (list = yq5Var5.f) != null) {
                    giftInfo = (GiftInfo) list.get(0);
                }
                if (giftInfo == null || (zq5VarX6 = X6()) == null) {
                    return;
                }
                zq5VarX6.K3(0, giftInfo);
            }
        }
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void c7(int i, int i2, int i3) {
        this.j = i2;
        this.k = i;
        this.l = i3;
        yq5 yq5Var = this.o;
        if (yq5Var != null) {
            yq5Var.d = i;
            yq5Var.c = i2;
            yq5Var.e = i3;
            yq5Var.notifyItemRangeChanged(0, yq5Var.getItemCount());
        }
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void d7(GiftPagerSelectorInfo giftPagerSelectorInfo) {
        this.u = giftPagerSelectorInfo;
        yq5 yq5Var = this.o;
        if (yq5Var != null) {
            yq5Var.e(giftPagerSelectorInfo);
        }
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void e7(SparseArray sparseArray) {
        this.r = sparseArray;
        yq5 yq5Var = this.o;
        if (yq5Var != null) {
            yq5Var.h = sparseArray;
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = qf5.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        qf5 qf5Var = (qf5) hbe.inflateInternal(layoutInflater, R.layout.fragment_room_gift_list, viewGroup, false, (Object) null);
        qf5Var.getClass();
        this.m = qf5Var;
        View root = qf5Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void onDestroyView() {
        ir5 ir5Var = this.q;
        if (ir5Var != null) {
            qf5 qf5Var = this.m;
            if (qf5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            qf5Var.b.removeCallbacks(ir5Var);
        }
        this.q = null;
        this.p = false;
        wt6.F("GiftRvPagerFragment--", zk3.i(((Number) this.f.getValue()).intValue(), "giftTypeInt : ", " ; onDestroyView : ", GiftRvPagerFragment.class.getName()), new long[]{701, 1001});
        PagerGridLayoutManager pagerGridLayoutManager = this.e;
        if (pagerGridLayoutManager != null) {
            pagerGridLayoutManager.s = null;
        }
        qf5 qf5Var2 = this.m;
        if (qf5Var2 != null) {
            qf5Var2.a.removeAllViews();
            qf5 qf5Var3 = this.m;
            if (qf5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            qf5Var3.b.setAdapter((RecyclerView.Adapter) null);
        }
        yq5 yq5Var = this.o;
        if (yq5Var != null) {
            ws5 ws5Var = yq5Var.m;
            if (ws5Var != null) {
                ws5Var.a.J();
            }
            yq5Var.m = null;
            ((GiftTrackPools) zp5.a.getValue()).clear();
            yq5Var.f = null;
        }
        this.o = null;
        try {
            ArrayList arrayList = this.i;
            if (arrayList != null) {
                arrayList.clear();
            }
        } catch (Exception unused) {
        }
        this.h = null;
        RecyclerView.RecycledViewPool recycledViewPool = this.n;
        if (recycledViewPool != null) {
            recycledViewPool.clear();
        }
        this.n = null;
        super.onDestroyView();
    }
}