package com.wooya.mobile.ui.home.fragment.live;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.wooya.mobile.ui.sud.ludo.fragment.LivePagerGameLudoListFragment;
import defpackage.u56;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class LivePagerGameTabFragment extends Fragment implements u56 {
    public yc5 a;
    public boolean c;
    public Function2 e;
    public final ArrayList b = new ArrayList();
    public final ArrayList d = new ArrayList();

    @Override // defpackage.u56
    public final void N4() {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return;
        }
        yc5 yc5Var = this.a;
        if (yc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Object obj = arrayList.get(yc5Var.c.getCurrentItem());
        u56 u56Var = obj instanceof u56 ? (u56) obj : null;
        if (u56Var != null) {
            u56Var.N4();
        }
    }

    public final void R6() throws IllegalStateException, IllegalArgumentException {
        int currentItem;
        ArrayList<String> arrayList = this.d;
        List listQ0 = CollectionsKt.q0(arrayList);
        ArrayList arrayList2 = this.b;
        Map mapK = b.k(CollectionsKt.x0(listQ0, arrayList2));
        if (this.c) {
            yc5 yc5Var = this.a;
            if (yc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            currentItem = yc5Var.c.getCurrentItem();
        } else {
            currentItem = 0;
        }
        String str = (String) CollectionsKt.N(currentItem, listQ0);
        arrayList.clear();
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        GameConfigBean.Companion companion = GameConfigBean.Companion;
        if (appGlobalVariable.showGameMarkEnter(companion.getGAME_MARK_DOMINO())) {
            arrayList.add(companion.getGAME_MARK_DOMINO());
        }
        if (appGlobalVariable.showGameMarkEnter(companion.getGAME_MARK_LUDO())) {
            arrayList.add(companion.getGAME_MARK_LUDO());
        }
        arrayList.add("");
        if (isAdded() && this.c) {
            if (!listQ0.equals(arrayList) || arrayList2.isEmpty()) {
                yc5 yc5Var2 = this.a;
                if (yc5Var2 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                yc5Var2.b.c(CollectionsKt.q0(arrayList));
                arrayList2.clear();
                for (String str2 : arrayList) {
                    Fragment fragment = (Fragment) mapK.get(str2);
                    if (fragment == null) {
                        Long lA0 = StringsKt.a0(str2);
                        fragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f" + (lA0 != null ? lA0.longValue() : 0L));
                    }
                    if (fragment != null) {
                        arrayList2.add(fragment);
                    } else if (TextUtils.isEmpty(str2)) {
                        LivePagerGameRoomFragment livePagerGameRoomFragment = new LivePagerGameRoomFragment();
                        livePagerGameRoomFragment.f7(new js5(7, livePagerGameRoomFragment, this));
                        arrayList2.add(livePagerGameRoomFragment);
                    } else {
                        LivePagerGameLudoListFragment livePagerGameLudoListFragmentK = pia.K(str2);
                        livePagerGameLudoListFragmentK.g7(new js5(8, livePagerGameLudoListFragmentK, this));
                        arrayList2.add(livePagerGameLudoListFragmentK);
                    }
                }
                yc5 yc5Var3 = this.a;
                if (yc5Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                yc5Var3.c.setOffscreenPageLimit(arrayList2.size());
                yc5 yc5Var4 = this.a;
                if (yc5Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                RecyclerView.Adapter adapter = yc5Var4.c.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                int iIndexOf = arrayList.indexOf(str);
                Integer numValueOf = Integer.valueOf(iIndexOf);
                if (iIndexOf < 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : listQ0.isEmpty() ? 0 : arrayList.size() - 1;
                yc5 yc5Var5 = this.a;
                if (yc5Var5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                yc5Var5.c.setCurrentItem(iIntValue, false);
                yc5 yc5Var6 = this.a;
                if (yc5Var6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                yc5Var6.b.d((String) arrayList.get(iIntValue));
            }
        }
    }

    @Override // defpackage.u56
    public final boolean m2() {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return true;
        }
        yc5 yc5Var = this.a;
        if (yc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Object obj = arrayList.get(yc5Var.c.getCurrentItem());
        u56 u56Var = obj instanceof u56 ? (u56) obj : null;
        if (u56Var != null) {
            return u56Var.m2();
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        yc5 yc5VarB = yc5.b(layoutInflater, viewGroup);
        yc5VarB.getClass();
        this.a = yc5VarB;
        return yc5VarB.a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws IllegalStateException, RuntimeException, IllegalArgumentException {
        yc5 yc5Var = this.a;
        if (yc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yc5Var.b.setClickCallBack((Function1) null);
        for (LivePagerPKListFragment livePagerPKListFragment : this.b) {
            LivePagerPKListFragment livePagerPKListFragment2 = livePagerPKListFragment instanceof LivePagerPKListFragment ? livePagerPKListFragment : null;
            if (livePagerPKListFragment2 != null) {
                livePagerPKListFragment2.g7((Function2) null);
            }
        }
        yc5 yc5Var2 = this.a;
        if (yc5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yc5Var2.c.setAdapter(null);
        this.c = false;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws IllegalStateException, RuntimeException, IllegalArgumentException {
        super.onResume();
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.clear();
        yc5 yc5Var = this.a;
        if (yc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yc5Var.c.setAdapter(new te(this, getChildFragmentManager(), getLifecycle(), 22));
        R6();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        yc5 yc5Var = this.a;
        if (yc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yc5Var.b.setClickCallBack(new zv4(this, 21));
        yc5 yc5Var2 = this.a;
        if (yc5Var2 != null) {
            yc5Var2.c.registerOnPageChangeCallback(new yn7(this));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.u56
    public final void y6() {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return;
        }
        yc5 yc5Var = this.a;
        if (yc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Object obj = arrayList.get(yc5Var.c.getCurrentItem());
        u56 u56Var = obj instanceof u56 ? (u56) obj : null;
        if (u56Var != null) {
            u56Var.y6();
        }
    }
}