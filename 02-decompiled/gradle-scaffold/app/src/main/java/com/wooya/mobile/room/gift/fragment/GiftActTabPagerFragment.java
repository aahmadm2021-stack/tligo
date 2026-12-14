package com.wooya.mobile.room.gift.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.gift.GiftActInfo;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.home.BannerInfo;
import com.tongdaxing.xchat_core.view.PageIndicatorView;
import defpackage.iq5;
import defpackage.km5;
import defpackage.lp5;
import defpackage.of5;
import defpackage.qp5;
import defpackage.tp5;
import defpackage.up5;
import defpackage.zq5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class GiftActTabPagerFragment extends BaseGiftFragment implements zq5 {
    public static final /* synthetic */ int p = 0;
    public of5 f;
    public int h;
    public int k;
    public int l;
    public int m;
    public GiftInfo n;
    public up5 o;
    public final ta7 e = a.a(LazyThreadSafetyMode.NONE, new lp5(this, 1));
    public final ArrayList g = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final RecyclerView.RecycledViewPool j = new RecyclerView.RecycledViewPool();

    public static void f7(yyc yycVar, boolean z) {
        View view;
        TextView textViewFindViewById;
        if (yycVar == null || (view = yycVar.c) == null || (textViewFindViewById = view.findViewById(R.id.tv)) == null) {
            return;
        }
        textViewFindViewById.setTextColor(z ? -1 : -10921641);
        textViewFindViewById.setBackgroundResource(z ? R.drawable.bg_git_act_tab : R.drawable.bg_git_act_tab2);
    }

    @Override // defpackage.zq5
    public final void K3(int i, GiftInfo giftInfo) {
        giftInfo.getClass();
        if (giftInfo.getGiftId() == iq5.c) {
            return;
        }
        iq5.c = giftInfo.getGiftId();
        this.n = giftInfo;
        of5 of5Var = this.f;
        if (of5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView.Adapter adapter = of5Var.d.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        zq5 zq5VarX6 = X6();
        if (zq5VarX6 != null) {
            zq5VarX6.K3(i, giftInfo);
        }
    }

    @Override // cc.taylorzhang.fragmentvisibility.VisibilityFragment
    public final void V6() throws ArrayList {
        int i;
        ArrayList arrayList;
        zq5 zq5VarX6;
        List giftVos;
        up5 up5Var = new up5(this);
        of5 of5Var = this.f;
        ArrayList arrayList2 = null;
        if (of5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        of5Var.d.registerOnPageChangeCallback(up5Var);
        this.o = up5Var;
        of5 of5Var2 = this.f;
        if (of5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i2 = 1;
        of5Var2.b.a(new km5(this, i2));
        List giftAct = DemoCache.readGiftAct();
        if (giftAct == null) {
            of5 of5Var3 = this.f;
            if (of5Var3 != null) {
                CommonViewExtKt.setVisible(of5Var3.c);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        boolean zIsEmpty = giftAct.isEmpty();
        of5 of5Var4 = this.f;
        if (zIsEmpty) {
            if (of5Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(of5Var4.c);
        } else {
            if (of5Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(of5Var4.c);
        }
        ArrayList arrayList3 = this.i;
        arrayList3.clear();
        iq5.a();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : giftAct) {
            if (((GiftActInfo) obj).isActive()) {
                arrayList4.add(obj);
            }
        }
        int i3 = 0;
        GiftActInfo giftActInfo = (GiftActInfo) CollectionsKt.N(0, arrayList4);
        GiftInfo giftInfo = (giftActInfo == null || (giftVos = giftActInfo.getGiftVos()) == null) ? null : (GiftInfo) CollectionsKt.N(0, giftVos);
        this.n = giftInfo;
        int i4 = iq5.a;
        iq5.c = giftInfo != null ? giftInfo.getGiftId() : -1;
        GiftInfo giftInfo2 = this.n;
        if (giftInfo2 != null && (zq5VarX6 = X6()) != null) {
            zq5VarX6.K3(1, giftInfo2);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : giftAct) {
            if (((GiftActInfo) obj2).isActive()) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = new ArrayList(z42.o(arrayList5, 10));
        int i5 = 0;
        for (Object obj3 : arrayList5) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                ArrayList arrayList7 = arrayList2;
                y42.n();
                throw arrayList7;
            }
            GiftActInfo giftActInfo2 = (GiftActInfo) obj3;
            of5 of5Var5 = this.f;
            if (of5Var5 == null) {
                ArrayList arrayList8 = arrayList2;
                Intrinsics.h("binding");
                throw arrayList8;
            }
            yyc yycVarH = of5Var5.b.h();
            yycVarH.f = i5;
            bzc bzcVar = yycVarH.e;
            if (bzcVar != null) {
                bzcVar.setId(i5);
            }
            View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.list_item_gift_act_tab, arrayList2);
            TextView textViewFindViewById = viewInflate.findViewById(R.id.tv);
            textViewFindViewById.setText(giftActInfo2.getActName());
            textViewFindViewById.setTextColor(i5 == 0 ? -1 : -10921641);
            textViewFindViewById.setBackgroundResource(i5 == 0 ? R.drawable.bg_git_act_tab : R.drawable.bg_git_act_tab2);
            yycVarH.c = viewInflate;
            bzc bzcVar2 = yycVarH.e;
            if (bzcVar2 != null) {
                bzcVar2.d();
            }
            of5 of5Var6 = this.f;
            if (of5Var6 == null) {
                ArrayList arrayList9 = arrayList2;
                Intrinsics.h("binding");
                throw arrayList9;
            }
            TabLayout tabLayout = of5Var6.b;
            tabLayout.b(yycVarH, tabLayout.b.isEmpty());
            List giftVos2 = giftActInfo2.getGiftVos();
            ArrayList arrayListJ = giftVos2 != null ? CollectionsKt.J(giftVos2) : arrayList2;
            if (arrayListJ == null) {
                arrayListJ = arrayList2;
            }
            if (arrayListJ != null) {
                arrayList3.add(Integer.valueOf(i5));
                qp5 qp5Var = new qp5();
                BannerInfo bannerInfo = new BannerInfo();
                bannerInfo.setSkipType(giftActInfo2.getSkipType());
                bannerInfo.setBannerPic(giftActInfo2.getBannerPic());
                bannerInfo.setSkipUri(giftActInfo2.getSkipUri());
                qp5Var.a = bannerInfo;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.addAll(arrayListJ.subList(i3, Math.min(arrayListJ.size(), 5)));
                qp5Var.b = arrayList10;
                ArrayList arrayList11 = this.g;
                arrayList11.add(qp5Var);
                if (arrayListJ.size() > 5) {
                    int size = ((arrayListJ.size() - 5) / 8) + i2;
                    int i7 = i3;
                    while (i7 < size) {
                        ArrayList arrayList12 = arrayList2;
                        arrayList3.add(Integer.valueOf(i5));
                        qp5 qp5Var2 = new qp5();
                        ArrayList arrayList13 = new ArrayList();
                        int i8 = (i7 * 8) + 5;
                        i7++;
                        arrayList13.addAll(arrayListJ.subList(i8, Math.min((i7 * 8) + 5, arrayListJ.size())));
                        qp5Var2.b = arrayList13;
                        arrayList11.add(qp5Var2);
                        arrayList2 = arrayList12;
                    }
                }
                arrayList = arrayList2;
                arrayList2 = Unit.a;
            } else {
                arrayList = arrayList2;
            }
            arrayList6.add(arrayList2);
            i5 = i6;
            arrayList2 = arrayList;
            i2 = 1;
            i3 = 0;
        }
        ArrayList arrayList14 = arrayList2;
        of5 of5Var7 = this.f;
        if (of5Var7 == null) {
            Intrinsics.h("binding");
            throw arrayList14;
        }
        of5Var7.d.setAdapter(new tp5(this));
        of5 of5Var8 = this.f;
        if (of5Var8 == null) {
            Intrinsics.h("binding");
            throw arrayList14;
        }
        PageIndicatorView pageIndicatorView = of5Var8.a;
        if (arrayList3.isEmpty()) {
            i = 0;
        } else {
            Iterator it = arrayList3.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() == 0 && (i = i + 1) < 0) {
                    y42.m();
                    throw arrayList14;
                }
            }
        }
        pageIndicatorView.initIndicator(i);
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final GiftInfo W6() {
        return this.n;
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void Y6(boolean z, boolean z2) {
        ArrayList arrayList;
        GiftInfo giftInfo;
        ArrayList arrayList2;
        GiftInfo giftInfo2;
        Object next;
        GiftInfo giftInfo3;
        ArrayList arrayList3;
        if (isAdded()) {
            iq5.a();
            ArrayList arrayList4 = this.g;
            if (z2) {
                if (iq5.c == -1) {
                    qp5 qp5Var = (qp5) CollectionsKt.N(0, arrayList4);
                    if (qp5Var == null || (arrayList3 = qp5Var.b) == null || (giftInfo3 = (GiftInfo) CollectionsKt.N(0, arrayList3)) == null) {
                        giftInfo3 = null;
                    } else {
                        iq5.c = giftInfo3.getGiftId();
                    }
                    this.n = giftInfo3;
                } else {
                    Iterator it = arrayList4.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        next2.getClass();
                        ArrayList arrayList5 = ((qp5) next2).b;
                        if (arrayList5 != null) {
                            Iterator it2 = arrayList5.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((GiftInfo) next).getGiftId() != iq5.c);
                            giftInfo2 = (GiftInfo) next;
                        } else {
                            giftInfo2 = null;
                        }
                        if (giftInfo2 != null) {
                            this.n = giftInfo2;
                            break;
                        }
                    }
                }
            }
            if (z) {
                qp5 qp5Var2 = (qp5) CollectionsKt.N(0, arrayList4);
                this.n = (qp5Var2 == null || (arrayList2 = qp5Var2.b) == null) ? null : (GiftInfo) CollectionsKt.N(0, arrayList2);
            }
            GiftInfo giftInfo4 = this.n;
            if (giftInfo4 != null) {
                int i = iq5.a;
                iq5.c = giftInfo4.getGiftId();
                zq5 zq5VarX6 = X6();
                if (zq5VarX6 != null) {
                    zq5VarX6.K3(1, giftInfo4);
                }
                qp5 qp5Var3 = (qp5) CollectionsKt.N(0, arrayList4);
                if (qp5Var3 != null && (arrayList = qp5Var3.b) != null && (giftInfo = (GiftInfo) CollectionsKt.N(0, arrayList)) != null && giftInfo4.getGiftId() == giftInfo.getGiftId()) {
                    of5 of5Var = this.f;
                    if (of5Var == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    of5Var.d.setCurrentItem(0);
                }
            }
            of5 of5Var2 = this.f;
            if (of5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            RecyclerView.Adapter adapter = of5Var2.d.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void c7(int i, int i2, int i3) {
        this.l = i;
        this.k = i2;
        this.m = i3;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = of5.e;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        of5 of5Var = (of5) hbe.inflateInternal(layoutInflater, R.layout.fragment_room_gift_act_tab, viewGroup, false, (Object) null);
        of5Var.getClass();
        this.f = of5Var;
        return of5Var.getRoot();
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void onDestroyView() {
        of5 of5Var = this.f;
        if (of5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        of5Var.b.j();
        of5 of5Var2 = this.f;
        if (of5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        of5Var2.b.L.clear();
        up5 up5Var = this.o;
        if (up5Var != null) {
            of5 of5Var3 = this.f;
            if (of5Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            of5Var3.d.registerOnPageChangeCallback(up5Var);
        }
        super.onDestroyView();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
    }
}