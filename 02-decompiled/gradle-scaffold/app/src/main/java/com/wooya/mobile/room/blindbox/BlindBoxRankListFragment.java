package com.wooya.mobile.room.blindbox;

import com.wooya.mobile.R;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.blindbox.BlindBoxRankItem;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.blindbox.BlindBoxRankListFragment;
import com.wooya.mobile.room.blindbox.adapter.BlindBoxRankItemAdapter;
import defpackage.h61;
import defpackage.r46;
import java.util.HashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@ev2(BlindBoxPresenter.class)
public final class BlindBoxRankListFragment extends BaseMvpListFragment<BlindBoxRankItemAdapter, r46, BlindBoxPresenter> implements r46 {
    public final h42 f;
    public boolean g;
    public final ta7 h;

    public BlindBoxRankListFragment() {
        final int i = 0;
        final Function0 function0 = new Function0(this) { // from class: c61
            public final /* synthetic */ BlindBoxRankListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                BlindBoxRankListFragment blindBoxRankListFragment = this.b;
                switch (i2) {
                    case 0:
                        Fragment parentFragment = blindBoxRankListFragment.getParentFragment();
                        return parentFragment != null ? parentFragment : blindBoxRankListFragment;
                    default:
                        Bundle arguments = blindBoxRankListFragment.getArguments();
                        return new BlindBoxRankItemAdapter(arguments != null ? arguments.getInt("type") : 1);
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final ta7 ta7VarA = kotlin.a.a(lazyThreadSafetyMode, new Function0<qde>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxRankListFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.f = new h42(dka.a.b(h61.class), new Function0<pde>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxRankListFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxRankListFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<mv2>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxRankListFragment$special$$inlined$viewModels$default$3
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
        this.h = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: c61
            public final /* synthetic */ BlindBoxRankListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                BlindBoxRankListFragment blindBoxRankListFragment = this.b;
                switch (i3) {
                    case 0:
                        Fragment parentFragment = blindBoxRankListFragment.getParentFragment();
                        return parentFragment != null ? parentFragment : blindBoxRankListFragment;
                    default:
                        Bundle arguments = blindBoxRankListFragment.getArguments();
                        return new BlindBoxRankItemAdapter(arguments != null ? arguments.getInt("type") : 1);
                }
            }
        });
    }

    @Override // defpackage.r46
    public final void E6(BlindBoxRankItem blindBoxRankItem) {
        S6(getResources().getString(R.string.blindbox_list_empty), R.mipmap.icon_blind_box_list_empty, blindBoxRankItem != null ? blindBoxRankItem.getTopList() : null);
        if (blindBoxRankItem != null) {
            h61 h61Var = (h61) this.f.getValue();
            Bundle arguments = getArguments();
            int i = arguments != null ? arguments.getInt("type") : 1;
            sv8 sv8Var = h61Var.a;
            HashMap map = (HashMap) sv8Var.d();
            if (map != null) {
            }
            sv8Var.k(sv8Var.d());
        }
    }

    public final BaseQuickAdapter W6() {
        return (BlindBoxRankItemAdapter) this.h.getValue();
    }

    public final void c7() {
        BlindBoxPresenter mvpPresenter = getMvpPresenter();
        Bundle arguments = getArguments();
        mvpPresenter.a(arguments != null ? arguments.getInt("type") : 1);
    }

    public final void d7() {
        BlindBoxPresenter mvpPresenter = getMvpPresenter();
        Bundle arguments = getArguments();
        mvpPresenter.a(arguments != null ? arguments.getInt("type") : 1);
    }

    public final int getRootLayoutId() {
        return R.layout.dialog_blind_box_rank_list;
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.g) {
            return;
        }
        BlindBoxPresenter mvpPresenter = getMvpPresenter();
        Bundle arguments = getArguments();
        mvpPresenter.a(arguments != null ? arguments.getInt("type") : 1);
        this.g = true;
    }
}