package com.wooya.mobile.ui.me.shopping.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hule.core.mvp.base.AbstractMvpFragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.user.bean.dress.DressUpInfo;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity;
import com.wooya.mobile.ui.me.shopping.adapter.DressUpMallItemAdapter;
import com.wooya.mobile.ui.me.shopping.fragment.DressUpMallItemFragment;
import defpackage.gs7;
import defpackage.hy3;
import defpackage.i56;
import defpackage.iy3;
import defpackage.jq2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(DressUpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: headwearId
 * Key Role Branches:
 *   - L280 [Store / Equip / Wear]: if (headwearId == -2 || !f7().b) {
 */
public final class DressUpMallItemFragment extends BaseMvpListFragment<DressUpMallItemAdapter, i56, DressUpPresenter> implements i56, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public static final /* synthetic */ kx6[] m = {new MutablePropertyReference1Impl(DressUpMallItemFragment.class, "_delegate", "get_delegate()Lcom/wooya/mobile/ui/me/shopping/fragment/DressUpMallItemFragmentDelegate;", 0)};
    public DressUpInfo f;
    public iy3 g;
    public final WeakReferenceDelegate h = new WeakReferenceDelegate();
    public DrawableTextView i;
    public AppCompatTextView j;
    public AppCompatTextView k;
    public LinearLayout l;

    public static final void g7(DressUpMallItemFragment dressUpMallItemFragment) {
        DressUpInfo dressUpInfo = dressUpMallItemFragment.f;
        if (dressUpInfo != null) {
            int i = GiveAwayGoodsActivity.h;
            Context context = ((BaseMvpFragment) dressUpMallItemFragment).mContext;
            context.getClass();
            int i2 = dressUpMallItemFragment.f7().a;
            Intent intent = new Intent(context, GiveAwayGoodsActivity.class);
            intent.putExtra("DATA", dressUpInfo);
            intent.putExtra("DRESS_TYPE", i2);
            context.startActivity(intent);
        }
    }

    @Override // defpackage.i56
    public final void T4(List list, boolean z) {
        DressUpInfo dressUpInfo;
        if (list == null || list.isEmpty()) {
            return;
        }
        int i = 0;
        if (!f7().b) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DressUpInfo) obj).isAllowPurse()) {
                    arrayList.add(obj);
                }
            }
            T6(arrayList);
            if (this.f == null) {
                h7((DressUpInfo) arrayList.get(0), false);
                return;
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((DressUpInfo) obj2).getIsPurse() != 0) {
                arrayList2.add(obj2);
            }
        }
        List listJ0 = CollectionsKt.j0(arrayList2, new jq2(18));
        Iterator it = listJ0.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                dressUpInfo = null;
                break;
            }
            int i3 = i2 + 1;
            dressUpInfo = (DressUpInfo) it.next();
            if (dressUpInfo.isPurchasedAndWear()) {
                i = i2;
                break;
            }
            i2 = i3;
        }
        if (dressUpInfo != null) {
            DressUpMallItemAdapter dressUpMallItemAdapter = (DressUpMallItemAdapter) ((BaseMvpListFragment) this).c;
            dressUpMallItemAdapter.getClass();
            if (dressUpInfo.isPurchasedAndWear()) {
                if (z) {
                    dressUpMallItemAdapter.d = i;
                    dressUpMallItemAdapter.e = dressUpInfo;
                } else {
                    if (dressUpMallItemAdapter.c == -1) {
                        dressUpMallItemAdapter.c = i;
                    }
                    if (dressUpMallItemAdapter.d == -2) {
                        dressUpMallItemAdapter.d = i;
                        dressUpMallItemAdapter.e = dressUpInfo;
                    }
                }
            }
            h7(dressUpInfo, z);
        }
        T6(listJ0);
    }

    public final boolean U6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        return new DressUpMallItemAdapter(f7().a, f7().b);
    }

    public final void X6() {
        DrawableTextView drawableTextView = this.i;
        if (drawableTextView == null) {
            Intrinsics.h("give");
            throw null;
        }
        drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: gy3
            public final void onClick(View view) {
                DressUpMallItemFragment.g7(this.a);
            }
        });
        AppCompatTextView appCompatTextView = this.j;
        if (appCompatTextView == null) {
            Intrinsics.h("buy");
            throw null;
        }
        appCompatTextView.setOnClickListener(new hy3());
        ((DressUpMallItemAdapter) ((BaseMvpListFragment) this).c).setOnItemClickListener(this);
        ((DressUpMallItemAdapter) ((BaseMvpListFragment) this).c).setOnItemChildClickListener(this);
        LinearLayout linearLayout = this.l;
        if (linearLayout != null) {
            CommonViewExtKt.visible(linearLayout, !f7().b);
        } else {
            Intrinsics.h("llBottom");
            throw null;
        }
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugGridLayoutManager(context, 2);
    }

    public final void a7() {
        int I = n10.I(((BaseMvpFragment) this).mContext, 6.0f);
        ((BaseMvpListFragment) this).b.setPadding(I, 0, I, 0);
        DrawableTextView drawableTextViewFindViewById = ((BaseMvpFragment) this).mView.findViewById(R.id.give);
        drawableTextViewFindViewById.getClass();
        this.i = drawableTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = ((BaseMvpFragment) this).mView.findViewById(R.id.buy);
        appCompatTextViewFindViewById.getClass();
        this.j = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = ((BaseMvpFragment) this).mView.findViewById(R.id.tv_car_price);
        appCompatTextViewFindViewById2.getClass();
        this.k = appCompatTextViewFindViewById2;
        LinearLayout linearLayoutFindViewById = ((BaseMvpFragment) this).mView.findViewById(R.id.ll_bottom);
        linearLayoutFindViewById.getClass();
        this.l = linearLayoutFindViewById;
    }

    public final void c7() {
        DressUpPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        DressUpPresenter.getDressUpData$default(mvpPresenter, f7().a, false, 2, null);
    }

    public final void d7() {
        DressUpPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        DressUpPresenter.getDressUpData$default(mvpPresenter, f7().a, false, 2, null);
    }

    public final iy3 f7() {
        iy3 iy3Var = this.g;
        if (iy3Var != null) {
            return iy3Var;
        }
        Intrinsics.h("_uiModel");
        throw null;
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_dress_up_mall;
    }

    public final void h7(DressUpInfo dressUpInfo, boolean z) {
        if (z) {
            return;
        }
        this.f = dressUpInfo;
        AppCompatTextView appCompatTextView = this.k;
        if (appCompatTextView == null) {
            Intrinsics.h("tvCarPrice");
            throw null;
        }
        Locale locale = Locale.ENGLISH;
        String string = getString(R.string.valid_period);
        string.getClass();
        gs7.A(new Object[]{Integer.valueOf(dressUpInfo.getGoldPrice()), dressUpInfo.getEffectiveTime()}, 2, locale, string, appCompatTextView);
        AppCompatTextView appCompatTextView2 = this.j;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(getString((dressUpInfo.isPurchased() || dressUpInfo.isPurchasedAndWear()) ? R.string.txt_renewal_fee : R.string.buy_for_myself));
        } else {
            Intrinsics.h("buy");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    public final void onDestroyView() {
        int headwearId;
        int i;
        DressUpMallItemAdapter dressUpMallItemAdapter = (DressUpMallItemAdapter) ((BaseMvpListFragment) this).c;
        int i2 = dressUpMallItemAdapter.d;
        if (i2 == -2) {
            headwearId = -2;
        } else {
            headwearId = -1;
            if (i2 != -1) {
                List data = dressUpMallItemAdapter.getData();
                data.getClass();
                if (data.isEmpty() || (i = dressUpMallItemAdapter.d) < 0 || i >= data.size()) {
                    data = null;
                }
                DressUpInfo dressUpInfo = data != null ? (DressUpInfo) data.get(dressUpMallItemAdapter.d) : null;
                DressUpInfo dressUpInfo2 = dressUpMallItemAdapter.e;
                int i3 = dressUpMallItemAdapter.a;
                if (dressUpInfo2 == null) {
                    if (i3 == 1) {
                        if (dressUpInfo != null) {
                            headwearId = dressUpInfo.getCarId();
                        }
                    } else if (dressUpInfo != null) {
                        headwearId = dressUpInfo.getHeadwearId();
                    }
                } else if (i3 == 1) {
                    if (Integer.valueOf(dressUpInfo2.getCarId()).equals(dressUpInfo != null ? Integer.valueOf(dressUpInfo.getCarId()) : null)) {
                        headwearId = -2;
                    } else if (dressUpInfo != null) {
                        headwearId = dressUpInfo.getCarId();
                    }
                } else {
                    if (Integer.valueOf(dressUpInfo2.getHeadwearId()).equals(dressUpInfo != null ? Integer.valueOf(dressUpInfo.getHeadwearId()) : null)) {
                        headwearId = -2;
                    } else if (dressUpInfo != null) {
                        headwearId = dressUpInfo.getHeadwearId();
                    }
                }
            } else if (dressUpMallItemAdapter.e == null) {
                headwearId = -2;
            }
        }
        if (headwearId == -2 || !f7().b) { // [ROLE: Store / Equip / Wear]
            wt6.F(((AbstractMvpFragment) this).TAG, ric.b(headwearId, "onDestroyView -- selectDressUpId : "), new long[]{720});
        } else {
            getMvpPresenter().onChangeDressUpState(f7().a, true, headwearId);
        }
        super.onDestroyView();
    }

    public final void onInitArguments(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.g = new iy3(arguments.getInt("DATA_DRESS_TYPE", 0), arguments.getBoolean("DATA_IS_BACK_PACK", false));
        }
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        DressUpInfo dressUpInfo;
        List data = ((DressUpMallItemAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (dressUpInfo = (DressUpInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        kx6[] kx6VarArr = m;
        WeakReferenceDelegate weakReferenceDelegate = this.h;
        if (numValueOf != null && numValueOf.intValue() == R.id.play) {
            if (weakReferenceDelegate.getValue(this, kx6VarArr[0]) == null) {
                return;
            }
            cia.u();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_car_type) {
            h7(dressUpInfo, false);
            ((DressUpMallItemAdapter) ((BaseMvpListFragment) this).c).l(dressUpInfo, i);
            if (weakReferenceDelegate.getValue(this, kx6VarArr[0]) == null) {
                return;
            }
            cia.u();
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        DressUpInfo dressUpInfo;
        List data = ((DressUpMallItemAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (dressUpInfo = (DressUpInfo) data.get(i)) == null) {
            return;
        }
        this.f = dressUpInfo;
        if (((DressUpMallItemAdapter) ((BaseMvpListFragment) this).c).c == i) {
            wt6.F(((AbstractMvpFragment) this).TAG, "click the same item.", new long[]{720});
            return;
        }
        h7(dressUpInfo, false);
        ((DressUpMallItemAdapter) ((BaseMvpListFragment) this).c).k(dressUpInfo, i);
        if (this.h.getValue(this, m[0]) == null) {
            return;
        }
        cia.u();
    }

    public final void onLazyLoadData() {
        DressUpPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        DressUpPresenter.getDressUpData$default(mvpPresenter, f7().a, false, 2, null);
    }
}