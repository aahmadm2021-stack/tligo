package com.wooya.mobile.ui.home.dialog;

import com.wooya.mobile.R;

import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.uda;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class RankGameListRuleDialog extends BaseCustomDialogFragment {
    public uda d;
    public pl3 e;

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        int i;
        uda udaVar = this.d;
        if (udaVar == null) {
            Intrinsics.h("_uiModel");
            throw null;
        }
        int i2 = udaVar.a;
        if (i2 == 5) {
            i = R.string.game_rank_poker_rule;
        } else if (i2 != 6) {
            i = i2 != 8 ? R.string.game_rank_record_rule : R.string.game_rank_roulette_rule;
        } else {
            i = R.string.game_rank_fruit_rule;
        }
        pl3 pl3Var = this.e;
        if (pl3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = pl3Var.a;
        appCompatTextView.setMovementMethod(ScrollingMovementMethod.getInstance());
        appCompatTextView.setText(getString(i));
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = pl3.b;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        pl3 pl3VarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.dialog_layout_rank_game_list_rule, viewGroup, false, (Object) null);
        pl3VarInflateInternal.getClass();
        this.e = pl3VarInflateInternal;
        View root = pl3VarInflateInternal.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_rank_game_list_rule;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -2);
    }
}