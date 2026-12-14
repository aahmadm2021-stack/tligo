package com.wooya.mobile.room.custommic;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.user.bean.dress.DressTabBean;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.room.custommic.CustomMicListFragment;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import defpackage.hb;
import defpackage.i56;
import defpackage.mod;
import defpackage.oy2;
import defpackage.qc0;
import defpackage.sq2;
import defpackage.wq0;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;

@ev2(DressUpPresenter.class)
public final class CustomMicListFragment extends BaseMvpListFragment<CustomMicListAdapter, i56, DressUpPresenter> implements i56, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public final h42 f;
    public boolean g;
    public final ta7 h;

    public CustomMicListFragment() {
        final int i = 0;
        final Function0 function0 = new Function0(this) { // from class: jy2
            public final /* synthetic */ CustomMicListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                CustomMicListFragment customMicListFragment = this.b;
                switch (i2) {
                    case 0:
                        Fragment parentFragment = customMicListFragment.getParentFragment();
                        return parentFragment != null ? parentFragment : customMicListFragment;
                    default:
                        Bundle arguments = customMicListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("tabType") : 0);
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final ta7 ta7VarA = a.a(lazyThreadSafetyMode, new Function0<qde>() { // from class: com.wooya.mobile.room.custommic.CustomMicListFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.f = new h42(dka.a.b(oy2.class), new Function0<pde>() { // from class: com.wooya.mobile.room.custommic.CustomMicListFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.room.custommic.CustomMicListFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<mv2>() { // from class: com.wooya.mobile.room.custommic.CustomMicListFragment$special$$inlined$viewModels$default$3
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
        final int i2 = 1;
        this.h = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: jy2
            public final /* synthetic */ CustomMicListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                CustomMicListFragment customMicListFragment = this.b;
                switch (i3) {
                    case 0:
                        Fragment parentFragment = customMicListFragment.getParentFragment();
                        return parentFragment != null ? parentFragment : customMicListFragment;
                    default:
                        Bundle arguments = customMicListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("tabType") : 0);
                }
            }
        });
    }

    public final void R6() {
        ((BaseMvpListFragment) this).b.addItemDecoration(new wq0((int) (n10.O(getContext()) - requireContext().getResources().getDimension(R.dimen.dp_64)), getResources().getDimension(R.dimen.dp_84), 0.0f));
    }

    public final BaseQuickAdapter W6() {
        CustomMicListAdapter customMicListAdapter = new CustomMicListAdapter();
        customMicListAdapter.setOnItemClickListener(new hb(21, this, customMicListAdapter));
        return customMicListAdapter;
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugGridLayoutManager(context, 3);
    }

    public final void c7() {
        getMvpPresenter().getStoreProductData(DressTabBean.Companion.getTAB_ROOM_MIC(), ((Number) this.h.getValue()).intValue(), ((BaseMvpListFragment) this).e);
    }

    public final void d7() {
        getMvpPresenter().getStoreProductData(DressTabBean.Companion.getTAB_ROOM_MIC(), ((Number) this.h.getValue()).intValue(), ((BaseMvpListFragment) this).e);
    }

    public final oy2 f7() {
        return (oy2) this.f.getValue();
    }

    @Override // defpackage.i56
    public final void n0(ArrayList arrayList) {
        Object obj = null;
        if (f7().b.d() == null) {
            if (arrayList != null) {
                for (Object obj2 : arrayList) {
                    if (((mod) obj2).getUse()) {
                        obj = obj2;
                        break;
                    }
                }
                mod modVar = (mod) obj;
                if (modVar != null) {
                    f7().a.k(modVar);
                }
            }
        } else if (arrayList != null) {
            for (Object obj3 : arrayList) {
                mod modVar2 = (mod) obj3;
                mod modVar3 = (mod) f7().b.d();
                if (modVar3 != null && modVar2.getId() == modVar3.getId()) {
                    obj = obj3;
                    break;
                }
            }
            mod modVar4 = (mod) obj;
            if (modVar4 != null) {
                f7().a.k(modVar4);
            }
        }
        T6(arrayList);
    }

    public final void onCreate(Bundle bundle) {
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onCreate(bundle);
        f7().b.e(this, new qc0(5, new sq2(this, 6)));
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.g) {
            return;
        }
        this.g = true;
        c7();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        ((BaseMvpListFragment) this).b.setPadding(getResources().getDimensionPixelSize(R.dimen.dp_32), 0, getResources().getDimensionPixelSize(R.dimen.dp_32), 0);
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}