package com.wooya.mobile.room.custommic;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.dress.DressTabBean;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.room.custommic.CustomMicSelectDialog;
import com.wooya.mobile.room.custommic.RoomCustomMicRenewDialog;
import com.wooya.mobile.room.custommic.adapter.RoomCustomMicPricesAdapter;
import defpackage.gs7;
import defpackage.hb;
import defpackage.i56;
import defpackage.iee;
import defpackage.mod;
import defpackage.n82;
import defpackage.ny2;
import defpackage.o82;
import defpackage.ok3;
import defpackage.oy2;
import defpackage.qc0;
import defpackage.sq2;
import defpackage.te;
import defpackage.xy0;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(DressUpPresenter.class)
public final class CustomMicSelectDialog extends BaseMvpDialogFragment<i56, DressUpPresenter> implements i56, n82 {
    public ok3 i;
    public final h42 j;
    public final ArrayList k;
    public final ta7 l;
    public final RoomCustomMicPricesAdapter m;

    public CustomMicSelectDialog() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.wooya.mobile.room.custommic.CustomMicSelectDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Fragment m١٦٩invoke() {
                return this;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final ta7 ta7VarA = a.a(lazyThreadSafetyMode, new Function0<qde>() { // from class: com.wooya.mobile.room.custommic.CustomMicSelectDialog$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.j = new h42(dka.a.b(oy2.class), new Function0<pde>() { // from class: com.wooya.mobile.room.custommic.CustomMicSelectDialog$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.room.custommic.CustomMicSelectDialog$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final lde invoke() {
                lde defaultViewModelProviderFactory;
                az5 az5Var = (qde) ta7VarA.getValue();
                az5 az5Var2 = az5Var instanceof az5 ? az5Var : null;
                return (az5Var2 == null || (defaultViewModelProviderFactory = az5Var2.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new Function0<mv2>() { // from class: com.wooya.mobile.room.custommic.CustomMicSelectDialog$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final mv2 invoke() {
                mv2 mv2Var;
                Function0 function2 = function1;
                if (function2 != null && (mv2Var = (mv2) function2.invoke()) != null) {
                    return mv2Var;
                }
                az5 az5Var = (qde) ta7VarA.getValue();
                az5 az5Var2 = az5Var instanceof az5 ? az5Var : null;
                return az5Var2 != null ? az5Var2.getDefaultViewModelCreationExtras() : lv2.b;
            }
        });
        this.k = new ArrayList(2);
        this.l = a.a(lazyThreadSafetyMode, new p81(this, 24));
        this.m = new RoomCustomMicPricesAdapter(false);
    }

    @Override // defpackage.i56
    public final void M2(int i, boolean z) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        V6();
    }

    public final oy2 U6() {
        return (oy2) this.j.getValue();
    }

    public final void V6() {
        if (isAdded()) {
            ok3 ok3Var = this.i;
            if (ok3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CustomMicListFragment customMicListFragment = (CustomMicListFragment) this.k.get(ok3Var.h.getCurrentItem());
            ((BaseMvpListFragment) customMicListFragment).e = 1;
            customMicListFragment.getMvpPresenter().getStoreProductData(DressTabBean.Companion.getTAB_ROOM_MIC(), ((Number) customMicListFragment.h.getValue()).intValue(), ((BaseMvpListFragment) customMicListFragment).e);
        }
    }

    @Override // defpackage.i56
    public final void Y4() {
        pia.R(this, 6);
    }

    @Override // defpackage.i56
    public final void Z1(mod modVar) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        V6();
    }

    @Override // defpackage.n82
    public final void c(int i) {
        ok3 ok3Var = this.i;
        if (ok3Var != null) {
            ok3Var.h.setCurrentItem(i);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        ok3 ok3VarBind = ok3.bind(layoutInflater.inflate(R.layout.dialog_custom_mic_select, viewGroup, false));
        ok3VarBind.getClass();
        this.i = ok3VarBind;
        FrameLayout frameLayout = ok3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        U6().b.e(this, new qc0(6, new sq2(this, 7)));
        getChildFragmentManager().g0("RoomCustomMicRenewDialog_UPDATE", this, new xy0(this, 26));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle bundleF = gs7.f(1, "tabType");
        CustomMicListFragment customMicListFragment = new CustomMicListFragment();
        customMicListFragment.setArguments(bundleF);
        ArrayList arrayList = this.k;
        arrayList.add(customMicListFragment);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("tabType", 2);
        CustomMicListFragment customMicListFragment2 = new CustomMicListFragment();
        customMicListFragment2.setArguments(bundle2);
        arrayList.add(customMicListFragment2);
        ok3 ok3Var = this.i;
        if (ok3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ok3Var.h.setAdapter(new te((Fragment) this, 10));
        ArrayList arrayList2 = new ArrayList(2);
        arrayList2.add(new TabInfo(1, getString(R.string.store_tab_sell)));
        arrayList2.add(new TabInfo(2, getString(R.string.store_tab_show)));
        o82 o82Var = new o82(arrayList2);
        o82Var.j = 20;
        o82Var.e = R.color.color_white;
        o82Var.d = R.color.white_alpha_50;
        o82Var.f = R.color.color_white;
        o82Var.h = 4.0f;
        o82Var.g = 10.0f;
        o82Var.l = this;
        r82 r82Var = new r82(requireContext());
        r82Var.setAdapter(o82Var);
        r82Var.setAdjustMode(true);
        ok3 ok3Var2 = this.i;
        if (ok3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ok3Var2.f.setNavigator(r82Var);
        ok3 ok3Var3 = this.i;
        if (ok3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        iee.b(ok3Var3.f, ok3Var3.h);
        ok3 ok3Var4 = this.i;
        if (ok3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ok3Var4.h.registerOnPageChangeCallback(new ny2(this));
        ok3 ok3Var5 = this.i;
        if (ok3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ok3Var5.e.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        ok3 ok3Var6 = this.i;
        if (ok3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = ok3Var6.e;
        RoomCustomMicPricesAdapter roomCustomMicPricesAdapter = this.m;
        roomCustomMicPricesAdapter.setOnItemClickListener(new hb(22, roomCustomMicPricesAdapter, this));
        recyclerView.setAdapter(roomCustomMicPricesAdapter);
        ok3 ok3Var7 = this.i;
        if (ok3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ok3Var7.d.setOnClickListener(new View.OnClickListener() { // from class: ky2
            public final void onClick(View view2) {
                CustomMicSelectDialog customMicSelectDialog = this.a;
                mod modVar = (mod) customMicSelectDialog.U6().b.d();
                if (modVar == null) {
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_use_1550);
                jm3 dialogManager = customMicSelectDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                DressUpPresenter mvpPresenter = customMicSelectDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.useDress(modVar, ((Number) customMicSelectDialog.l.getValue()).longValue());
                }
            }
        });
        ok3 ok3Var8 = this.i;
        if (ok3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ok3Var8.c.setOnClickListener(new View.OnClickListener() { // from class: ly2
            public final void onClick(View view2) {
                CustomMicSelectDialog customMicSelectDialog = this.a;
                mod modVar = (mod) customMicSelectDialog.U6().b.d();
                if (modVar == null) {
                    return;
                }
                RoomCustomMicRenewDialog roomCustomMicRenewDialog = new RoomCustomMicRenewDialog();
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable("data", modVar);
                roomCustomMicRenewDialog.setArguments(bundle3);
                roomCustomMicRenewDialog.show(customMicSelectDialog.getChildFragmentManager(), "RoomCustomMicRenewDialog");
            }
        });
        ok3 ok3Var9 = this.i;
        if (ok3Var9 != null) {
            ok3Var9.b.setOnClickListener(new View.OnClickListener() { // from class: my2
                public final void onClick(View view2) {
                    RoomInfo currentRoomInfo;
                    CustomMicSelectDialog customMicSelectDialog = this.a;
                    mod modVar = (mod) customMicSelectDialog.U6().b.d();
                    if (modVar == null) {
                        return;
                    }
                    jm3 dialogManager = customMicSelectDialog.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.p();
                    }
                    long roomId = -1;
                    if (AvRoomDataManager.get().isOwnerOnMic() && (currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo()) != null) {
                        roomId = currentRoomInfo.getRoomId();
                    }
                    DressUpPresenter mvpPresenter = customMicSelectDialog.getMvpPresenter();
                    if (mvpPresenter != null) {
                        mvpPresenter.useDress(modVar, roomId);
                    }
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}