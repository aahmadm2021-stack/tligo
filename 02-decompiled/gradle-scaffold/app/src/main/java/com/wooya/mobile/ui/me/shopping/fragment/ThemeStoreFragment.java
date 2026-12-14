package com.wooya.mobile.ui.me.shopping.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.home.ThemeConfigBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.dress.DressTabBean;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.me.shopping.activity.ThemeDetailActivity;
import com.wooya.mobile.ui.me.shopping.adapter.StoreItemAdapter;
import defpackage.i56;
import defpackage.i8d;
import defpackage.mod;
import defpackage.sbc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

@ev2(DressUpPresenter.class)
public final class ThemeStoreFragment extends BaseMvpListFragment<StoreItemAdapter, i56, DressUpPresenter> implements i56, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public final h42 f;
    public int g;
    public boolean h;
    public boolean i;
    public int j = -1;

    public ThemeStoreFragment() {
        final Function0 function0 = null;
        this.f = new h42(dka.a.b(sbc.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.me.shopping.fragment.ThemeStoreFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.me.shopping.fragment.ThemeStoreFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final lde invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.me.shopping.fragment.ThemeStoreFragment$special$$inlined$activityViewModels$default$2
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
        Object next;
        List<mod> data = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        for (mod modVar : data) {
            if (z) {
                modVar.setUse(i == modVar.getId());
            } else {
                modVar.setUse(false);
            }
        }
        AppViewModel viewModel = BaseApplication.INSTANCE.getViewModel(AppViewModel.class);
        if (viewModel != null) {
            ThemeConfigBean theme = null;
            if (z) {
                List data2 = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
                data2.getClass();
                Iterator it = data2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((mod) next).getId() != i);
                mod modVar2 = (mod) next;
                if (modVar2 != null) {
                    theme = modVar2.getTheme();
                }
            }
            viewModel.updateAppTheme(theme);
        }
        BaseQuickAdapter baseQuickAdapter = ((BaseMvpListFragment) this).c;
        if (z) {
            ((StoreItemAdapter) baseQuickAdapter).k(i);
        } else {
            ((StoreItemAdapter) baseQuickAdapter).k(-1);
        }
    }

    public final void R6() {
        ((BaseMvpListFragment) this).b.addItemDecoration(new i8d(this, n10.I(requireContext(), 112.0f)));
    }

    public final boolean U6() {
        return this.g != 0;
    }

    public final boolean V6() {
        return this.g != -1;
    }

    public final BaseQuickAdapter W6() {
        StoreItemAdapter storeItemAdapter = new StoreItemAdapter(this.h, 1);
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
        if (i == -1) {
            i = 1;
        }
        getMvpPresenter().getThemeStoreData(i, ((BaseMvpListFragment) this).e);
    }

    public final void d7() {
        int i = this.g;
        if (i == -1) {
            i = 1;
        }
        getMvpPresenter().getThemeStoreData(i, ((BaseMvpListFragment) this).e);
    }

    public final void f7(mod modVar) {
        ((sbc) this.f.getValue()).a.k(modVar);
    }

    public final void onInitArguments(Bundle bundle) {
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onInitArguments(bundle);
        this.g = bundle != null ? bundle.getInt("type") : 0;
        this.j = bundle != null ? bundle.getInt("extendId") : -1;
        this.h = this.g == 0;
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        mod modVar = (mod) CollectionsKt.N(i, data);
        if (modVar == null) {
            return;
        }
        if (this.g == -1) {
            int i2 = ThemeDetailActivity.i;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            uhf.O(contextRequireContext, modVar.getTheme());
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.bt_renew) {
            String string = getString(R.string.buy_mail_item, new Object[]{String.valueOf(modVar.getGoldPrice()), modVar.getName(), modVar.getEffectiveTime()});
            string.getClass();
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.m(string, true, new sq8(28, this, modVar));
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_play) {
            List data2 = ((StoreItemAdapter) ((BaseMvpListFragment) this).c).getData();
            data2.getClass();
            if (((mod) CollectionsKt.N(i, data2)) != null) {
                int i3 = ThemeDetailActivity.i;
                Context contextRequireContext2 = requireContext();
                contextRequireContext2.getClass();
                uhf.O(contextRequireContext2, modVar.getTheme());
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
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Shop_Click_try_any_theme_1810);
        int i2 = this.g;
        if (i2 == 2) {
            int i3 = ThemeDetailActivity.i;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            uhf.O(contextRequireContext, modVar.getTheme());
            return;
        }
        if (i2 != -1) {
            if (!this.h) {
                ((StoreItemAdapter) ((BaseMvpListFragment) this).c).k(modVar.getId());
                f7(modVar);
                return;
            } else {
                DressUpPresenter mvpPresenter = getMvpPresenter();
                mvpPresenter.getClass();
                DressUpPresenter.useDress$default(mvpPresenter, modVar, 0L, 2, null);
                return;
            }
        }
        int i4 = ThemeDetailActivity.i;
        Context contextRequireContext2 = requireContext();
        contextRequireContext2.getClass();
        uhf.O(contextRequireContext2, modVar.getTheme());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (!this.i) {
            this.i = true;
            c7();
        } else if (this.h) {
            getMvpPresenter().getThemeStoreData(this.g, ((BaseMvpListFragment) this).e);
        }
        f7(((StoreItemAdapter) ((BaseMvpListFragment) this).c).f());
    }

    @Override // defpackage.i56
    public final void v1(ArrayList arrayList) {
        ArrayList arrayList2;
        Object obj = null;
        if (arrayList != null) {
            arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((mod) obj2).getId() != this.j) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            arrayList2 = null;
        }
        int id = -1;
        if (this.g == 0) {
            StoreItemAdapter storeItemAdapter = (StoreItemAdapter) ((BaseMvpListFragment) this).c;
            if (arrayList2 != null) {
                for (Object obj3 : arrayList2) {
                    if (((mod) obj3).getUse()) {
                        obj = obj3;
                        break;
                    }
                }
                mod modVar = (mod) obj;
                if (modVar != null) {
                    id = modVar.getId();
                }
            }
            storeItemAdapter.b = id;
        } else if (((BaseMvpListFragment) this).e == 1) {
            if (arrayList2 == null || arrayList2.isEmpty()) {
                f7(null);
            } else if (this.g == 2) {
                mod.Companion.getClass();
                mod modVar2 = new mod(0, 0, 0, null, null, 0, null, null, null, null, null, false, false, false, false, false, null, null, null, null, false, 0, 0L, 8388607, null);
                modVar2.setStoreType(DressTabBean.Companion.getTAB_TYPE_THEME());
                modVar2.setId(-1);
                modVar2.setGoldPrice(0);
                BasicConfig basicConfig = BasicConfig.INSTANCE;
                modVar2.setName(basicConfig.getStringFromId(R.string.theme_default));
                modVar2.setImageResId(R.mipmap.ic_default_theme_cover);
                modVar2.setEffectiveTime(UiStateKt.toastDefault);
                modVar2.setDaysRemaining(UiStateKt.toastDefault);
                modVar2.setFree(true);
                modVar2.setUse(false);
                modVar2.setTheme(new ThemeConfigBean(-1, basicConfig.getStringFromId(R.string.theme_default), basicConfig.getStringFromId(R.string.theme_default), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, (String) null, (String) null, 0, 0, (String) null, 0L, 0L, 0, 0, 0, 2, 0, (String) null, true, -8, 111, (DefaultConstructorMarker) null));
                modVar2.setHave(true);
                arrayList2.add(0, modVar2);
                ((StoreItemAdapter) ((BaseMvpListFragment) this).c).b = -1111;
                f7(null);
            } else {
                ((StoreItemAdapter) ((BaseMvpListFragment) this).c).b = ((mod) arrayList2.get(0)).getId();
                f7((mod) arrayList2.get(0));
            }
        }
        T6(arrayList2);
    }
}