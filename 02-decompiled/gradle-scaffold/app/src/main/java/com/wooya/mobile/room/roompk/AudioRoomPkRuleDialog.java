package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkRuleDialog extends AudioRoomPkOperationBaseDialog {
    public tj3 c;

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        tj3 tj3Var = this.c;
        if (tj3Var != null) {
            tj3Var.a.setOnClickListener(new View.OnClickListener() { // from class: hf0
                public final void onClick(View view2) {
                    this.a.dismiss();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = tj3.b;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        tj3 tj3VarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.dialog_audio_room_pk_rule, viewGroup, false, (Object) null);
        tj3VarInflateInternal.getClass();
        this.c = tj3VarInflateInternal;
        View root = tj3VarInflateInternal.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }
}