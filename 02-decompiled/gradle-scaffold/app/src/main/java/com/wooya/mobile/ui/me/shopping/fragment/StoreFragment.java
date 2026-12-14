package com.wooya.mobile.ui.me.shopping.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.user.bean.dress.DressTabBean;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.room.dialog.UserInfoDialog;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.me.shopping.adapter.StoreItemAdapter;
import com.wooya.mobile.ui.me.shopping.dialog.StoreProductDetailDialog;
import com.wooya.mobile.ui.me.shopping.dialog.StoreRenewConfirmDialog;
import defpackage.i56;
import defpackage.mod;
import defpackage.sbc;
import defpackage.vac;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

@ev2(DressUpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: currentUid
 */
public final class StoreFragment extends BaseMvpListFragment<StoreItemAdapter, i56, DressUpPresenter> implements i56, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public final h42 f;
    public int g;
    public int h = 1;
    public boolean i;
    public boolean j;

    public StoreFragment() {
        final Function0 function0 = null;
        this.f = new h42(dka.a.b(sbc.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.me.shopping.fragment.StoreFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.me.shopping.fragment.StoreFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final lde invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.me.shopping.fragment.StoreFragment$special$$inlined$activityViewModels$default$2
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
        ((BaseMvpListFragment) this).b.addItemDecoration(new vac(this, n10.I(requireContext(), 112.0f)));
    }

    public final boolean U6() {
        int i = this.g;
        DressTabBean.Companion companion = DressTabBean.Companion;
        return (i == companion.getTAB_TYPE_HEADWEAR() || this.g == companion.getTAB_TYPE_CAR() || this.h == 0) ? false : true;
    }

    public final BaseQuickAdapter W6() {
        StoreItemAdapter storeItemAdapter = new StoreItemAdapter(this.i, 0);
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
        int i = this.g;
        DressTabBean.Companion companion = DressTabBean.Companion;
        if (i == companion.getTAB_TYPE_HEADWEAR()) {
            getMvpPresenter().getDressUpToStoreData(0, this.h);
        } else if (this.g == companion.getTAB_TYPE_CAR()) {
            getMvpPresenter().getDressUpToStoreData(1, this.h);
        } else {
            getMvpPresenter().getStoreProductData(this.g, this.h, ((BaseMvpListFragment) this).e);
        }
    }

    public final void d7() {
        int i = this.g;
        DressTabBean.Companion companion = DressTabBean.Companion;
        if (i == companion.getTAB_TYPE_HEADWEAR()) {
            getMvpPresenter().getDressUpToStoreData(0, this.h);
        } else if (this.g == companion.getTAB_TYPE_CAR()) {
            getMvpPresenter().getDressUpToStoreData(1, this.h);
        } else {
            getMvpPresenter().getStoreProductData(this.g, this.h, ((BaseMvpListFragment) this).e);
        }
    }

    public final void f7(mod modVar) {
        ((sbc) this.f.getValue()).a.k(modVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    @Override // defpackage.i56
    public final void n0(ArrayList arrayList) {
        int id;
        Object obj = null;
        if (this.h == 0) {
            StoreItemAdapter storeItemAdapter = (StoreItemAdapter) ((BaseMvpListFragment) this).c;
            if (arrayList != null) {
                for (Object obj2 : arrayList) {
                    if (((mod) obj2).getUse()) {
                        obj = obj2;
                        break;
                    }
                }
                mod modVar = (mod) obj;
                if (modVar != null) {
                    id = modVar.getId();
                } else {
                    id = -1;
                }
            } else {
                id = -1;
            }
            storeItemAdapter.b = id;
        } else if (((BaseMvpListFragment) this).e == 1) {
            if (arrayList == null || arrayList.isEmpty()) {
                f7(null);
            } else {
                ((StoreItemAdapter) ((BaseMvpListFragment) this).c).b = ((mod) arrayList.get(0)).getId();
                f7((mod) arrayList.get(0));
            }
        }
        T6(arrayList);
    }

    public final void onCreate(Bundle bundle) {
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onCreate(bundle);
        getChildFragmentManager().g0("StoreRenewConfirmDialog_RESULT", this, new ptb(this, 20));
    }

    public final void onInitArguments(Bundle bundle) {
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onInitArguments(bundle);
        this.g = bundle != null ? bundle.getInt("type") : 0;
        int i = bundle != null ? bundle.getInt("tabType") : 1;
        this.h = i;
        this.i = i == 0;
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.bt_renew) {
            List data = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
            data.getClass();
            mod modVar = (mod) CollectionsKt.N(i, data);
            if (modVar != null) {
                StoreRenewConfirmDialog storeRenewConfirmDialog = new StoreRenewConfirmDialog();
                Bundle bundle = new Bundle();
                bundle.putParcelable("data", modVar);
                storeRenewConfirmDialog.setArguments(bundle);
                showDialogFragment(storeRenewConfirmDialog);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_play) {
            List data2 = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
            data2.getClass();
            mod modVar2 = (mod) CollectionsKt.N(i, data2);
            if (modVar2 != null) {
                if (modVar2.getStoreType() != DressTabBean.Companion.getTAB_ROOM_USER_CARD()) {
                    StoreProductDetailDialog storeProductDetailDialog = new StoreProductDetailDialog();
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("data", modVar2);
                    storeProductDetailDialog.setArguments(bundle2);
                    a0 parentFragmentManager = getParentFragmentManager();
                    parentFragmentManager.getClass();
                    storeProductDetailDialog.show(parentFragmentManager, "StoreProductDetailDialog");
                    return;
                }
                long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
                UserInfoDialog.s.getClass();
                UserInfoDialog userInfoDialog = new UserInfoDialog();
                Bundle bundle3 = new Bundle();
                bundle3.putLong("USER_ID", currentUid);
                bundle3.putBoolean("FORCE_HIDE_GIFT", true);
                bundle3.putBoolean("PREVIEW", true);
                bundle3.putParcelable("STORE_DATA", modVar2);
                userInfoDialog.setArguments(bundle3);
                a0 parentFragmentManager2 = getParentFragmentManager();
                parentFragmentManager2.getClass();
                userInfoDialog.show(parentFragmentManager2, "UserInfoDialog");
            }
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        long roomId;
        List data = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        mod modVar = (mod) CollectionsKt.N(i, data);
        if (modVar == null) {
            return;
        }
        if (!this.i) {
            ((StoreItemAdapter) ((BaseMvpListFragment) this).c).k(modVar.getId());
            f7(modVar);
            return;
        }
        if (AvRoomDataManager.get().isOwnerOnMic()) {
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : -1L;
        } else {
            roomId = 0;
        }
        getMvpPresenter().useDress(modVar, roomId);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (!this.j) {
            this.j = true;
            c7();
        }
        f7(((StoreItemAdapter) ((BaseMvpListFragment) this).c).f());
    }
}