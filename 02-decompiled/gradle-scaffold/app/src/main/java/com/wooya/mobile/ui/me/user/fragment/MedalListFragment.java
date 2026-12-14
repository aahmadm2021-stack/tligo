package com.wooya.mobile.ui.me.user.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.user.bean.medal.MedalInfo;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.adapter.MedalListAdapter;
import com.wooya.mobile.ui.me.user.dialog.MedalInfoDetailDialog;
import defpackage.j78;
import defpackage.s78;
import defpackage.u;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class MedalListFragment extends BaseMvpListFragment<MedalListAdapter, c66, MinePresenter> implements c66, BaseQuickAdapter.OnItemClickListener {
    public int f;
    public long g;
    public final h42 h;

    public MedalListFragment() {
        final Function0 function0 = null;
        this.h = new h42(dka.a.b(s78.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.me.user.fragment.MedalListFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.me.user.fragment.MedalListFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final lde invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.me.user.fragment.MedalListFragment$special$$inlined$activityViewModels$default$2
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

    public final boolean U6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        return new MedalListAdapter();
    }

    public final void X6() {
        ((MedalListAdapter) ((BaseMvpListFragment) this).c).setOnItemClickListener(this);
    }

    public final void Y6() {
        getMvpPresenter().k(this.f, this.g);
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugGridLayoutManager(context, 2);
    }

    public final void a7() {
        int I = n10.I(((BaseMvpFragment) this).mContext, 9.0f);
        ((BaseMvpListFragment) this).b.setPadding(I, 0, I, 0);
        h42 h42Var = this.h;
        int i = 13;
        ((s78) h42Var.getValue()).n.e(this, new u(i, new j78(this, 0)));
        ((s78) h42Var.getValue()).i.e(this, new u(i, new j78(this, 1)));
    }

    public final void c7() {
        Y6();
    }

    public final void d7() {
        Y6();
    }

    public final void f3(List list) {
        S6(getString(this.f == 1 ? R.string.medal_no_data2 : R.string.medal_no_data), 0, list);
    }

    public final void onInitArguments(Bundle bundle) {
        this.f = bundle != null ? bundle.getInt("TYPE", 0) : 0;
        this.g = bundle != null ? bundle.getLong("UID", 0L) : 0L;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Object next;
        if (b7()) {
            return;
        }
        MedalInfo medalInfo = (MedalInfo) ((MedalListAdapter) ((BaseMvpListFragment) this).c).getData().get(i);
        h42 h42Var = this.h;
        if (!Intrinsics.b(((s78) h42Var.getValue()).n.d(), Boolean.TRUE)) {
            Bundle bundleD = pze.d(this.g, "UID");
            bundleD.putInt("medalId", medalInfo != null ? medalInfo.getId() : 0);
            bundleD.putInt("grade", medalInfo != null ? medalInfo.getGrade() : 0);
            MedalInfoDetailDialog medalInfoDetailDialog = new MedalInfoDetailDialog();
            medalInfoDetailDialog.setArguments(bundleD);
            showDialogFragment(medalInfoDetailDialog);
            return;
        }
        s78 s78Var = (s78) h42Var.getValue();
        sv8 sv8Var = s78Var.h;
        lpd lpdVar = s78Var.d;
        if (medalInfo == null) {
            return;
        }
        if (!medalInfo.isHave()) {
            lpdVar.k(s78Var.a().toast(R.string.wear_medal_have_error));
            return;
        }
        List list = (List) sv8Var.d();
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((MedalInfo) next).getId() != medalInfo.getId());
            MedalInfo medalInfo2 = (MedalInfo) next;
            if (medalInfo2 != null) {
                List list2 = (List) sv8Var.d();
                if (list2 != null) {
                    list2.remove(medalInfo2);
                }
                sv8Var.k(sv8Var.d());
                return;
            }
            List list3 = (List) sv8Var.d();
            if (list3 != null && list3.size() == s78Var.o) {
                lpdVar.k(s78Var.a().toast(R.string.wear_medal_error));
                return;
            }
            List list4 = (List) sv8Var.d();
            if (list4 != null) {
                list4.add(medalInfo);
            }
            sv8Var.k(sv8Var.d());
        }
    }
}