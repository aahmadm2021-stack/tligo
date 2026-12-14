package com.wooya.mobile.room.gift.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.GiftTabBean;
import com.tongdaxing.xchat_core.user.bean.user.GiftPagerSelectorInfo;
import com.tongdaxing.xchat_core.view.PageIndicatorView;
import defpackage.iq5;
import defpackage.km5;
import defpackage.lp5;
import defpackage.sf5;
import defpackage.te;
import defpackage.vr5;
import defpackage.wr5;
import defpackage.zq5;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class GiftTabPagerFragment extends BaseGiftFragment implements zq5 {
    public static final /* synthetic */ int u = 0;
    public final ta7 e;
    public sf5 f;
    public final ArrayList g;
    public int h;
    public final ArrayList i;
    public int j;
    public int k;
    public int l;
    public String m;
    public GiftInfo n;
    public GiftPagerSelectorInfo o;
    public final ArrayList p;
    public final ArrayList q;
    public wr5 r;
    public vr5 s;
    public int t;

    public GiftTabPagerFragment() {
        hq5 hq5Var = new hq5(11);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        a.a(lazyThreadSafetyMode, hq5Var);
        this.e = a.a(lazyThreadSafetyMode, new lp5(this, 7));
        this.g = new ArrayList();
        this.i = new ArrayList();
        new RecyclerView.RecycledViewPool();
        this.p = y42.d(new Integer[]{13, 22, 23, 24});
        this.q = new ArrayList();
    }

    public static void g7(TextView textView, boolean z) {
        textView.setEllipsize((TextUtils.TruncateAt) null);
        textView.setFocusable(false);
        textView.setFocusableInTouchMode(false);
        textView.setSelected(false);
        textView.setSingleLine(true);
        textView.setHorizontallyScrolling(false);
        textView.setTextColor(z ? -1 : -10921641);
        textView.setBackgroundResource(z ? R.drawable.bg_git_act_tab : R.drawable.bg_git_act_tab2);
    }

    @Override // defpackage.zq5
    public final void K3(int i, GiftInfo giftInfo) {
        giftInfo.getClass();
        this.n = giftInfo;
        zq5 zq5VarX6 = X6();
        if (zq5VarX6 != null) {
            zq5VarX6.K3(i, giftInfo);
        }
    }

    @Override // cc.taylorzhang.fragmentvisibility.VisibilityFragment
    public final void V6() {
        String string;
        zq5 zq5VarX6;
        wr5 wr5Var = new wr5(this);
        sf5 sf5Var = this.f;
        if (sf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sf5Var.c.registerOnPageChangeCallback(wr5Var);
        this.r = wr5Var;
        sf5 sf5Var2 = this.f;
        if (sf5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sf5Var2.b.a(new km5(this, 2));
        ArrayList arrayList = this.i;
        arrayList.clear();
        int i = iq5.a;
        ArrayList arrayList2 = this.p;
        int iIndexOf = i <= 0 ? -1 : arrayList2.indexOf(Integer.valueOf(iq5.b));
        if (iIndexOf < 0) {
            iq5.a();
        }
        if (iIndexOf < 0) {
            GiftInfo giftInfo = this.n;
            iq5.c = giftInfo != null ? giftInfo.getGiftId() : -1;
            GiftInfo giftInfo2 = this.n;
            if (giftInfo2 != null && (zq5VarX6 = X6()) != null) {
                zq5VarX6.K3(1, giftInfo2);
            }
        }
        Iterator it = arrayList2.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            ArrayList arrayList3 = this.q;
            if (!zHasNext) {
                sf5 sf5Var3 = this.f;
                if (sf5Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sf5Var3.c.setAdapter(new te(this, 19));
                vr5 vr5Var = new vr5(this);
                sf5 sf5Var4 = this.f;
                if (sf5Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sf5Var4.c.registerOnPageChangeCallback(vr5Var);
                this.s = vr5Var;
                sf5 sf5Var5 = this.f;
                if (sf5Var5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sf5Var5.c.setOffscreenPageLimit(arrayList3.size());
                sf5 sf5Var6 = this.f;
                if (sf5Var6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                PageIndicatorView pageIndicatorView = sf5Var6.a;
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (((Number) it2.next()).intValue() == 0 && (i2 = i2 + 1) < 0) {
                            y42.m();
                            throw null;
                        }
                    }
                }
                pageIndicatorView.initIndicator(i2);
                if (iIndexOf >= 0) {
                    f7(iIndexOf);
                    return;
                }
                return;
            }
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                y42.n();
                throw null;
            }
            int iIntValue = ((Number) next).intValue();
            sf5 sf5Var7 = this.f;
            if (sf5Var7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            yyc yycVarH = sf5Var7.b.h();
            yycVarH.f = i3;
            bzc bzcVar = yycVarH.e;
            if (bzcVar != null) {
                bzcVar.setId(i3);
            }
            View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.list_item_gift_tab, (ViewGroup) null);
            TextView textViewFindViewById = viewInflate.findViewById(R.id.tv);
            switch (iIntValue) {
                case 22:
                    string = getString(R.string.relation_2);
                    break;
                case 23:
                    string = getString(R.string.relation_3);
                    break;
                case 24:
                    string = getString(R.string.relation_4);
                    break;
                default:
                    string = "CP";
                    break;
            }
            textViewFindViewById.setText(string);
            g7(textViewFindViewById, i3 == 0);
            yycVarH.c = viewInflate;
            bzc bzcVar2 = yycVarH.e;
            if (bzcVar2 != null) {
                bzcVar2.d();
            }
            sf5 sf5Var8 = this.f;
            if (sf5Var8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            TabLayout tabLayout = sf5Var8.b;
            tabLayout.b(yycVarH, tabLayout.b.isEmpty());
            arrayList.add(Integer.valueOf(i3));
            GiftTabBean giftTabBean = new GiftTabBean();
            GiftTabBean giftTabBean2 = (GiftTabBean) this.e.getValue();
            if (giftTabBean2 != null) {
                giftTabBean.setId(giftTabBean2.getId());
                giftTabBean.setSeq(giftTabBean2.getSeq());
                giftTabBean.setStatus(giftTabBean2.getStatus());
                giftTabBean.setTabType(giftTabBean2.getTabType());
                giftTabBean.setSortType(giftTabBean2.getSortType());
                giftTabBean.setShowType(giftTabBean2.getShowType());
                giftTabBean.setGiftTypes(y42.d(new Integer[]{Integer.valueOf(iIntValue)}));
            }
            GiftRvPagerFragment giftRvPagerFragment = new GiftRvPagerFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("GIFT_TYPE", iIntValue);
            bundle.putInt("SEND_TYPE", 0);
            bundle.putSerializable("GIFT_TAB", giftTabBean);
            giftRvPagerFragment.setArguments(bundle);
            giftRvPagerFragment.b7(this);
            giftRvPagerFragment.d7(this.o);
            giftRvPagerFragment.c7(this.k, this.j, this.l);
            arrayList3.add(giftRvPagerFragment);
            i3 = i4;
        }
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final GiftInfo W6() {
        sf5 sf5Var = this.f;
        if (sf5Var == null) {
            return null;
        }
        if (sf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        GiftRvPagerFragment giftRvPagerFragment = (GiftRvPagerFragment) CollectionsKt.N(sf5Var.c.getCurrentItem(), this.q);
        if (giftRvPagerFragment != null) {
            return giftRvPagerFragment.h;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void Y6(boolean z, boolean z2) {
        int iIndexOf;
        if (isAdded()) {
            if (iq5.a <= 0) {
                iIndexOf = -1;
            } else {
                iIndexOf = this.p.indexOf(Integer.valueOf(iq5.b));
            }
            ArrayList arrayList = this.q;
            if (iIndexOf >= 0) {
                f7(iIndexOf);
                GiftRvPagerFragment giftRvPagerFragment = (GiftRvPagerFragment) CollectionsKt.N(iIndexOf, arrayList);
                if (giftRvPagerFragment != null) {
                    giftRvPagerFragment.Y6(z, z2);
                }
                GiftRvPagerFragment giftRvPagerFragment2 = (GiftRvPagerFragment) CollectionsKt.N(iIndexOf, arrayList);
                GiftInfo giftInfo = giftRvPagerFragment2 != null ? giftRvPagerFragment2.h : null;
                this.n = giftInfo;
                if (giftInfo != null) {
                    iq5.c = giftInfo.getGiftId();
                    zq5 zq5VarX6 = X6();
                    if (zq5VarX6 != null) {
                        zq5VarX6.K3(1, giftInfo);
                    }
                }
                sf5 sf5Var = this.f;
                if (sf5Var == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                RecyclerView.Adapter adapter = sf5Var.c.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
            iq5.a();
            Iterator it = arrayList.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                ((GiftRvPagerFragment) next).Y6(z, z2);
            }
            if (z) {
                GiftRvPagerFragment giftRvPagerFragment3 = (GiftRvPagerFragment) CollectionsKt.N(0, arrayList);
                this.n = giftRvPagerFragment3 != null ? giftRvPagerFragment3.h : null;
            }
            wt6.F("GiftTabPagerFragment", "currentGiftInfo notifyDataSetChanged " + this.n, new long[]{701, 1001});
            GiftInfo giftInfo2 = this.n;
            if (giftInfo2 != null) {
                int i = iq5.a;
                iq5.c = giftInfo2.getGiftId();
                zq5 zq5VarX7 = X6();
                if (zq5VarX7 != null) {
                    zq5VarX7.K3(1, giftInfo2);
                }
                if (CollectionsKt.N(0, this.g) != null) {
                    cia.u();
                    return;
                }
            }
            sf5 sf5Var2 = this.f;
            if (sf5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            RecyclerView.Adapter adapter2 = sf5Var2.c.getAdapter();
            if (adapter2 != null) {
                adapter2.notifyDataSetChanged();
            }
        }
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void a7(String str) {
        this.m = str;
        if (this.f == null) {
            return;
        }
        ArrayList arrayList = this.q;
        if (str == null || str.length() == 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((GiftRvPagerFragment) it.next()).a7(str);
            }
        } else {
            sf5 sf5Var = this.f;
            if (sf5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            GiftRvPagerFragment giftRvPagerFragment = (GiftRvPagerFragment) CollectionsKt.N(sf5Var.c.getCurrentItem(), arrayList);
            if (giftRvPagerFragment != null) {
                giftRvPagerFragment.a7(str);
            }
        }
        sf5 sf5Var2 = this.f;
        if (sf5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        GiftRvPagerFragment giftRvPagerFragment2 = (GiftRvPagerFragment) CollectionsKt.N(sf5Var2.c.getCurrentItem(), arrayList);
        this.n = giftRvPagerFragment2 != null ? giftRvPagerFragment2.h : null;
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void c7(int i, int i2, int i3) {
        this.k = i;
        this.j = i2;
        this.l = i3;
        Iterator it = this.q.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            ((GiftRvPagerFragment) next).c7(i, i2, i3);
        }
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void d7(GiftPagerSelectorInfo giftPagerSelectorInfo) {
        this.o = giftPagerSelectorInfo;
        Iterator it = this.q.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            ((GiftRvPagerFragment) next).d7(giftPagerSelectorInfo);
        }
    }

    public final void f7(int i) {
        if (this.f == null || i < 0 || i >= this.q.size()) {
            return;
        }
        ArrayList arrayList = this.i;
        Integer num = (Integer) CollectionsKt.N(i, arrayList);
        int iIntValue = num != null ? num.intValue() : i;
        sf5 sf5Var = this.f;
        if (sf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i2 = 0;
        if (sf5Var.c.getCurrentItem() != i) {
            sf5 sf5Var2 = this.f;
            if (sf5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sf5Var2.c.setCurrentItem(i, false);
        }
        sf5 sf5Var3 = this.f;
        if (sf5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        TabLayout tabLayout = sf5Var3.b;
        if (sf5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        tabLayout.k(tabLayout.g(iIntValue), true);
        this.h = iIntValue;
        this.t = i;
        sf5 sf5Var4 = this.f;
        if (sf5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        PageIndicatorView pageIndicatorView = sf5Var4.a;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() == iIntValue && (i2 = i2 + 1) < 0) {
                    y42.m();
                    throw null;
                }
            }
        }
        pageIndicatorView.initIndicator(i2);
        sf5 sf5Var5 = this.f;
        if (sf5Var5 != null) {
            sf5Var5.a.setSelectedPage(i - arrayList.indexOf(Integer.valueOf(iIntValue)));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = sf5.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        sf5 sf5Var = (sf5) hbe.inflateInternal(layoutInflater, R.layout.fragment_room_gift_tab, viewGroup, false, (Object) null);
        sf5Var.getClass();
        this.f = sf5Var;
        return sf5Var.getRoot();
    }

    @Override // com.wooya.mobile.room.gift.fragment.BaseGiftFragment
    public final void onDestroyView() {
        sf5 sf5Var = this.f;
        if (sf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sf5Var.b.j();
        sf5 sf5Var2 = this.f;
        if (sf5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sf5Var2.b.L.clear();
        wr5 wr5Var = this.r;
        if (wr5Var != null) {
            sf5 sf5Var3 = this.f;
            if (sf5Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sf5Var3.c.unregisterOnPageChangeCallback(wr5Var);
        }
        vr5 vr5Var = this.s;
        if (vr5Var != null) {
            sf5 sf5Var4 = this.f;
            if (sf5Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sf5Var4.c.unregisterOnPageChangeCallback(vr5Var);
        }
        super.onDestroyView();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
    }
}