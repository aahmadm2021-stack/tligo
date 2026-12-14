package com.wooya.mobile.ui.me.shopping.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.me.shopping.adapter.StoreItemAdapter;
import com.wooya.mobile.ui.me.shopping.dialog.StoreProductDetailDialog;
import defpackage.i56;
import defpackage.mod;
import defpackage.qc0;
import defpackage.sbc;
import defpackage.wua;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

@ev2(DressUpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */
public final class RoomBgStoreFragment extends BaseMvpListFragment<StoreItemAdapter, i56, DressUpPresenter> implements i56, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public final h42 f;
    public int g;
    public boolean h;
    public boolean i;
    public long j = -1;

    public RoomBgStoreFragment() {
        final Function0 function0 = null;
        this.f = new h42(dka.a.b(sbc.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.me.shopping.fragment.RoomBgStoreFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.me.shopping.fragment.RoomBgStoreFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final lde invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.me.shopping.fragment.RoomBgStoreFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final mv2 invoke() {
                mv2 mv2Var;
                Function0 function1 = function0;
                return (function1 == null || (mv2Var = (mv2) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : mv2Var;
            }
        });
    }

    @Override // defpackage.i56
    public final void M2(int i, boolean z) {
        List<mod> data = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        for (mod modVar : data) {
            if (z) {
                modVar.setUse(i == modVar.getId());
            } else {
                modVar.setUse(false);
            }
        }
        BaseQuickAdapter baseQuickAdapter = ((BaseMvpListFragment) this).c;
        if (z) {
            ((StoreItemAdapter) baseQuickAdapter).k(i);
        } else {
            ((StoreItemAdapter) baseQuickAdapter).k(-1);
        }
    }

    public final void R6() {
        ((BaseMvpListFragment) this).b.addItemDecoration(new wua(this, n10.I(requireContext(), 112.0f)));
    }

    public final boolean U6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        StoreItemAdapter storeItemAdapter = new StoreItemAdapter(this.h, 3);
        storeItemAdapter.setOnItemClickListener(this);
        storeItemAdapter.setOnItemChildClickListener(this);
        return storeItemAdapter;
    }

    @Override // defpackage.i56
    public final void Y4() {
        pia.R(this, 6);
    }

    @Override // defpackage.i56
    public final void Z1(mod modVar) {
        onReloadData();
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugGridLayoutManager(context, 2);
    }

    public final void c7() {
        getMvpPresenter().getRoomBgStoreData(this.g, this.j, ((BaseMvpListFragment) this).e);
    }

    public final void d7() {
        getMvpPresenter().getRoomBgStoreData(this.g, this.j, ((BaseMvpListFragment) this).e);
    }

    public final void onCreate(Bundle bundle) {
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onCreate(bundle);
        ((sbc) this.f.getValue()).f.e(this, new qc0(20, new z9a(this, 12)));
    }

    public final void onInitArguments(Bundle bundle) {
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onInitArguments(bundle);
        this.g = bundle != null ? bundle.getInt("type") : 0;
        this.j = bundle != null ? bundle.getLong("targetUid") : 0L;
        if (bundle != null) {
            bundle.getInt("extendId");
        }
        this.h = this.g == 4;
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        mod modVar = (mod) CollectionsKt.N(i, data);
        if (modVar == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.bt_renew) {
            String string = getString(R.string.buy_mail_item, new Object[]{String.valueOf(modVar.getGoldPrice()), modVar.getName(), modVar.getEffectiveTime()});
            string.getClass();
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.m(string, true, new sq8(12, this, modVar));
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_play) {
            List data2 = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
            data2.getClass();
            if (((mod) CollectionsKt.N(i, data2)) != null) {
                StoreProductDetailDialog storeProductDetailDialog = new StoreProductDetailDialog();
                Bundle bundle = new Bundle();
                bundle.putParcelable("data", modVar);
                storeProductDetailDialog.setArguments(bundle);
                showDialogFragment(storeProductDetailDialog);
            }
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        mod modVar = (mod) CollectionsKt.N(i, data);
        if (modVar == null) {
            return;
        }
        boolean z = this.h;
        h42 h42Var = this.f;
        if (!z && this.g != 1) {
            int id = modVar.getId();
            StoreItemAdapter storeItemAdapter = (StoreItemAdapter) ((BaseMvpListFragment) this).c;
            if (id == storeItemAdapter.b) {
                storeItemAdapter.k(-1);
                ((sbc) h42Var.getValue()).a.k((Object) null);
                return;
            } else {
                storeItemAdapter.k(modVar.getId());
                ((sbc) h42Var.getValue()).a.k(modVar);
                return;
            }
        }
        int id2 = modVar.getId();
        StoreItemAdapter storeItemAdapter2 = (StoreItemAdapter) ((BaseMvpListFragment) this).c;
        if (id2 == storeItemAdapter2.b) {
            storeItemAdapter2.k(-1);
            sbc sbcVar = (sbc) h42Var.getValue();
            sv8 sv8Var = sbcVar.c;
            mod modVar2 = new mod(0, 0, 0, null, null, 0, null, null, null, null, null, false, false, false, false, false, null, null, null, null, false, 0, 0L, 8388607, null);
            modVar2.setId(-1);
            sv8Var.k(modVar2);
            sbcVar.e.k(-1);
        } else {
            storeItemAdapter2.k(modVar.getId());
            sbc sbcVar2 = (sbc) h42Var.getValue();
            sbcVar2.c.k(modVar);
            sbcVar2.e.k(Integer.valueOf(modVar.getId()));
        }
        ((sbc) h42Var.getValue()).a.k((Object) null);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (!this.i) {
            this.i = true;
            c7();
        } else if (this.h) {
            getMvpPresenter().getRoomBgStoreData(this.g, this.j, ((BaseMvpListFragment) this).e);
        }
        mod modVarF = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).f();
        if (modVarF != null) {
            ((sbc) this.f.getValue()).a.k(modVarF);
        }
    }

    @Override // defpackage.i56
    public final void v1(ArrayList arrayList) {
        if (((BaseMvpListFragment) this).e == 1) {
            StoreItemAdapter storeItemAdapter = (StoreItemAdapter) ((BaseMvpListFragment) this).c;
            Integer num = (Integer) ((sbc) this.f.getValue()).f.d();
            storeItemAdapter.b = num != null ? num.intValue() : -1;
        }
        T6(arrayList);
    }
}